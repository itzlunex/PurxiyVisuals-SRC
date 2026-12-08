package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_310;

public final class FabricListener_C {
   private static final Map<String, FabricListener_C.u> owned = new HashMap<>();
   private static final Set<String> supported = Set.of(
      "mounts",
      "skins_3d",
      "cape",
      "wings",
      "halo",
      "knives",
      "spotify_player",
      "custom_crosshair",
      "creamy_keys",
      "name_tags",
      "shockwave",
      "place_animation",
      "chroma",
      "sky",
      "trail",
      "roles",
      "bokeh",
      "glass",
      "mist",
      "haze",
      "hand_movement",
      "target_hud"
   );

   private FabricListener_C() {
   }

   public static AutoCloseable install(dev.purxiy.core.module.SettingGroup module, FabricListener_C.p widget) {
      check();
      FabricListener_C.u value = new FabricListener_C.u(module, widget);
      if (owned.putIfAbsent(module.id(), value) != null) {
         throw new IllegalStateException("Preview already owned");
      } else {
         return () -> {
            check();
            if (owned.remove(module.id(), value) && value.widget != null) {
               value.widget.close();
            }
         };
      }
   }

   public static boolean available(String id) {
      check();
      FabricListener_C.u entry = owned.get(id);
      return entry != null && entry.widget != null;
   }

   public static boolean settingVisible(String id, String setting) {
      check();
      FabricListener_C.u entry = owned.get(id);
      if (entry == null) {
         return true;
      } else {
         dev.purxiy.core.setting.Setting<?> declared = entry.module.setting(setting);
         return declared == null || declared.visible();
      }
   }

   public static boolean supports(String id) {
      return supported.contains(id);
   }

   public static float height(String id) {
      check();
      FabricListener_C.u entry = owned.get(id);
      return entry != null && entry.widget != null ? entry.widget.height() : 0.0F;
   }

   public static void render(String id, dev.purxiy.ui.canvas.UiCanvas frame, float x, float y, float width, boolean interactive) {
      check();
      FabricListener_C.u entry = owned.get(id);
      if (entry != null && entry.widget != null) {
         entry.widget.render(frame, x, y, width, interactive);
      }
   }

   public static boolean mouseDown(String id, float x, float y, int button) {
      check();
      FabricListener_C.u entry = owned.get(id);
      if (entry != null && entry.widget != null) {
         Map<String, String> before = values(entry);
         boolean taken = entry.widget.mouseDown(x, y, button);
         persistChanges(entry, before);
         return taken;
      } else {
         return false;
      }
   }

   public static void mouseDrag(String id, float x, float y) {
      check();
      FabricListener_C.u entry = owned.get(id);
      if (entry != null && entry.widget != null) {
         Map<String, String> before = values(entry);
         entry.widget.mouseDrag(x, y);
         persistChanges(entry, before);
      }
   }

   public static void mouseUp(String id) {
      check();
      FabricListener_C.u entry = owned.get(id);
      if (entry != null && entry.widget != null) {
         Map<String, String> before = values(entry);
         entry.widget.mouseUp();
         persistChanges(entry, before);
      }
   }

   private static Map<String, String> values(FabricListener_C.u entry) {
      LinkedHashMap<String, String> values = new LinkedHashMap<>();

      for (dev.purxiy.core.setting.Setting<?> setting : entry.module.settings()) {
         JsonElement value = setting.save();
         values.put(setting.id(), value.isJsonPrimitive() ? value.getAsString() : value.toString());
      }

      return values;
   }

   private static void persistChanges(FabricListener_C.u entry, Map<String, String> before) {
      Map<String, String> changed = values(entry);
      changed.entrySet().removeIf(value -> Objects.equals(before.get(value.getKey()), value.getValue()));
      if (!changed.isEmpty()) {
         try {
            ModuleBridge.mergeSettings(entry.module.id(), changed, false);
            FabricProfile.refresh();
         } catch (IOException var4) {
            throw new IllegalStateException("Could not save preview selection", var4);
         }
      }
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Preview requires owner thread");
      }
   }

   public interface p {
      float height();

      void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5);

      default boolean mouseDown(float x, float y, int button) {
         return false;
      }

      default void mouseDrag(float x, float y) {
      }

      default void mouseUp() {
      }

      default void close() {
         this.mouseUp();
      }
   }

   private static record u(dev.purxiy.core.module.SettingGroup module, FabricListener_C.p widget) {
   }
}
