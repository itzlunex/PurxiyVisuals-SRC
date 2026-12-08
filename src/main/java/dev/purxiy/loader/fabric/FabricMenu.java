package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_11908;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675.class_307;

public final class FabricMenu {
   private static class_304 menu;

   private FabricMenu() {
   }

   static void menu(class_304 value) {
      menu = Objects.requireNonNull(value);
   }

   public static boolean menuMatches(class_11908 event) {
      return menu != null && menu.method_1417(event);
   }

   public static int menuKey() {
      return menu == null ? 344 : KeyBindingHelper.getBoundKeyOf(menu).method_1444();
   }

   public static void setMenuKey(int key) {
      try {
         set("menu", key);
      } catch (IOException var2) {
         throw new IllegalStateException("Menu key could not be saved", var2);
      }
   }

   public static int moduleKey(String id, int fallback) {
      check();

      for (JsonElement item : ModuleCatalog.catalog) {
         JsonObject entry = item.getAsJsonObject();
         if (entry.get("id").getAsString().equals(id)) {
            return dev.purxiy.loader.fabric.ModulePrefs.key(entry);
         }
      }

      return fallback;
   }

   public static List<FabricMenu.v> bound() {
      check();
      ArrayList<FabricMenu.v> result = new ArrayList<>();
      if (menu != null) {
         result.add(new FabricMenu.v("menu", "Purxiy menu", "Opens Purxiy anywhere", KeyBindingHelper.getBoundKeyOf(menu).method_1444(), false));
      }

      for (JsonElement item : ModuleCatalog.catalog) {
         JsonObject entry = item.getAsJsonObject();
         String id = entry.get("id").getAsString();
         boolean on = LoaderHost.active != null && LoaderHost.active.runtime.isActive(id);
         int key = dev.purxiy.loader.fabric.ModulePrefs.key(entry);
         if (dev.purxiy.loader.fabric.ModulePrefs.toggleable(entry) && key != -1 && (dev.purxiy.loader.fabric.ModulePrefs.keyToggles(entry) || on)) {
            result.add(new FabricMenu.v(id, FabricScreen5.name(entry), dev.purxiy.loader.fabric.ModulePrefs.keyToggles(entry) ? "Turns it on and off" : "Its action", key, true));
         }

         if (on && entry.has("settingDefinitions")) {
            Map<String, String> settings = FabricSettingDefinitions.read(entry);

            for (JsonElement definition : entry.getAsJsonArray("settingDefinitions")) {
               JsonObject setting = definition.getAsJsonObject();
               if (setting.get("kind").getAsString().equals("KeySetting")) {
                  int action = Integer.parseInt(settings.get(setting.get("id").getAsString()));
                  if (action != -1) {
                     result.add(new FabricMenu.v(id + "/" + setting.get("id").getAsString(), FabricScreen5.name(entry), setting.get("name").getAsString(), action, true));
                  }
               }
            }
         }
      }

      return List.copyOf(result);
   }

   public static void set(String binding, int key) throws IOException {
      check();
      if (key == -1 || key >= 32 && key <= 348) {
         if (!binding.equals("menu")) {
            String[] parts = binding.split("/", -1);
            if (parts.length > 2) {
               throw new IllegalArgumentException("Invalid binding identity");
            } else {
               JsonObject entry = ModuleCatalog.catalog
                  .asList()
                  .stream()
                  .map(value -> value.getAsJsonObject())
                  .filter(value -> value.get("id").getAsString().equals(parts[0]))
                  .findFirst()
                  .orElseThrow(() -> new IllegalArgumentException("Unknown module"));
               if (parts.length == 1) {
                  if (!dev.purxiy.loader.fabric.ModulePrefs.toggleable(entry)) {
                     throw new IllegalArgumentException("This module has no toggle key");
                  } else {
                     dev.purxiy.loader.fabric.ModulePrefs.key(entry, key);
                  }
               } else if (entry.has("settingDefinitions")
                  && !entry.getAsJsonArray("settingDefinitions")
                     .asList()
                     .stream()
                     .map(value -> value.getAsJsonObject())
                     .noneMatch(setting -> setting.get("id").getAsString().equals(parts[1]) && setting.get("kind").getAsString().equals("KeySetting"))) {
                  Map<String, String> values = FabricSettingDefinitions.read(entry);
                  values.put(parts[1], Integer.toString(key));
                  FabricSettingDefinitions.save(entry, values);
                  ModuleCatalog.reconfigure(entry);
               } else {
                  throw new IllegalArgumentException("Unknown action key");
               }
            }
         } else if (menu != null && key != -1) {
            menu.method_1422(class_307.field_1668.method_1447(key));
            class_304.method_1426();
            class_310.method_1551().field_1690.method_1640();
         } else {
            throw new IllegalArgumentException("The menu must keep a key");
         }
      } else {
         throw new IllegalArgumentException("Invalid keyboard binding");
      }
   }

   public static String keyName(int key) {
      return key == -1 ? "None" : class_307.field_1668.method_1447(key).method_27445().getString();
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Bindings require owner thread");
      }
   }

   public static record v(String id, String title, String action, int key, boolean removable) {
   }
}
