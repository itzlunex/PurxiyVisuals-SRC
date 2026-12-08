package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_2558;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_2558.class_11506;

public final class FabricRoles {
   private static final ArrayDeque<FabricRoles.u> pending = new ArrayDeque<>();

   private FabricRoles() {
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Local command owner thread");
      }
   }

   private static JsonObject roles() {
      for (JsonElement item : ModuleCatalog.catalog) {
         JsonObject entry = item.getAsJsonObject();
         if (entry.get("id").getAsString().equals("roles")) {
            return entry;
         }
      }

      return null;
   }

   public static boolean chat(String text) {
      check();
      String stripped = text.strip();
      if (stripped.regionMatches(true, 0, ".fr", 0, 3) && (stripped.length() == 3 || stripped.length() > 3 && stripped.charAt(3) == ' ')) {
         if (text.length() > 1024) {
            return true;
         } else if (LoaderHost.moduleActive("roles")) {
            dev.purxiy.loader.fabric.bridge.MixinListener_S.chat(text);
            return true;
         } else {
            queue(new FabricRoles.u(text, null, System.nanoTime() + TimeUnit.SECONDS.toNanos(60L)));
            return true;
         }
      } else {
         return dev.purxiy.loader.fabric.bridge.MixinListener_S.chat(text);
      }
   }

   public static boolean click(class_2558 event) {
      check();
      if (!(event instanceof class_11506 custom) || !custom.comp_4378().equals(class_2960.method_60655("purxiy", "roles"))) {
         return dev.purxiy.loader.fabric.bridge.MixinListener_S.click(event);
      }

      if (custom.comp_4379().flatMap(tag -> tag.method_68658()).orElse("").length() > 1024) {
         return true;
      } else if (LoaderHost.moduleActive("roles")) {
         dev.purxiy.loader.fabric.bridge.MixinListener_S.click(event);
         return true;
      } else {
         queue(new FabricRoles.u(null, event, System.nanoTime() + TimeUnit.SECONDS.toNanos(60L)));
         return true;
      }
   }

   private static void queue(FabricRoles.u command) {
      JsonObject entry = roles();
      if (entry != null && ModuleCatalog.authorized && ModuleCatalog.menuAllowed()) {
         if (pending.size() >= 16) {
            ModuleCatalog.status = "Wacht tot de module is geladen.";
         } else {
            pending.addLast(command);
            if (!ModuleCatalog.requested("roles")) {
               ModuleCatalog.toggle(entry);
            }
         }
      } else {
         ModuleCatalog.status = "Deze lokale opdracht is nog niet beschikbaar.";
      }
   }

   static void tick() {
      check();
      if (ModuleCatalog.authorized && ModuleCatalog.menuAllowed()) {
         while (!pending.isEmpty()) {
            FabricRoles.u next = pending.peekFirst();
            if (System.nanoTime() <= next.deadline && ModuleCatalog.requested("roles")) {
               if (!LoaderHost.moduleActive("roles")) {
                  return;
               }

               pending.removeFirst();
               if (next.chat != null) {
                  dev.purxiy.loader.fabric.bridge.MixinListener_S.chat(next.chat);
               } else {
                  dev.purxiy.loader.fabric.bridge.MixinListener_S.click(next.click);
               }
            } else {
               pending.removeFirst();
            }
         }
      } else {
         pending.clear();
      }
   }

   private static record u(String chat, class_2558 click, long deadline) {
   }
}
