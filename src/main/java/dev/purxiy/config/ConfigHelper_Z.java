package dev.purxiy.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.Nullable;

public final class ConfigHelper_Z {
   static final String KEY = "@key";

   private ConfigHelper_Z() {
   }

   static boolean carries(dev.purxiy.core.module.SettingGroup module) {
      dev.purxiy.core.module.ModuleCategory category = module.category();
      return module != dev.purxiy.core.module.ModuleRegistry.PROFILE && category != dev.purxiy.core.module.ModuleCategory.PROFILE && category != dev.purxiy.core.module.ModuleCategory.CONFIGS;
   }

   private static boolean carries(dev.purxiy.core.module.SettingGroup module, dev.purxiy.core.setting.Setting<?> setting) {
      return setting != dev.purxiy.core.module.ModuleRegistry.INTERFACE.language && setting != dev.purxiy.core.module.ModuleRegistry.HOME.forest;
   }

   private static boolean personal(dev.purxiy.core.module.SettingGroup module, dev.purxiy.core.setting.Setting<?> setting) {
      return setting instanceof dev.purxiy.core.setting.IntSetting
         ? true
         : (setting instanceof dev.purxiy.core.setting.StringSetting || setting instanceof dev.purxiy.core.setting.SettingFrom || setting instanceof dev.purxiy.core.setting.StringListSetting) && module != dev.purxiy.core.module.ModuleRegistry.HUD;
   }

   static ConfigHelper_Z.u capture() {
      dev.purxiy.loader.fabric.FabricProfile.flush();
      dev.purxiy.loader.fabric.FabricProfile.refresh();
      Set<String> on = new LinkedHashSet<>();
      JsonObject settings = new JsonObject();

      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (carries(module)) {
            if (module.switchedOn()) {
               on.add(module.id());
            }

            JsonObject values = new JsonObject();
            if (module.toggleable()) {
               values.addProperty("@key", module.key());
            }

            for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
               if (carries(module, setting)) {
                  try {
                     values.add(setting.id(), setting.save());
                  } catch (RuntimeException var8) {
                     dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not keep {}.{} in a config", new Object[]{module.id(), setting.id(), var8});
                  }
               }
            }

            if (!values.isEmpty()) {
               settings.add(module.id(), values);
            }
         }
      }

      return new ConfigHelper_Z.u(on, settings);
   }

   static List<String> liveModules() {
      List<String> on = new ArrayList<>();

      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (module.switchedOn() && carries(module)) {
            on.add(module.id());
         }
      }

      return on;
   }

   static JsonObject carried(JsonObject settings) {
      JsonObject kept = new JsonObject();

      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (carries(module)) {
            JsonElement out = settings.get(module.id());
            if (out instanceof JsonObject) {
               JsonObject values = (JsonObject)out;
               JsonObject outx = new JsonObject();
               if (module.toggleable() && values.get("@key") instanceof JsonPrimitive key) {
                  outx.add("@key", key);
               }

               for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
                  JsonElement value = values.get(setting.id());
                  if (value != null && carries(module, setting)) {
                     outx.add(setting.id(), value);
                  }
               }

               if (!outx.isEmpty()) {
                  kept.add(module.id(), outx);
               }
            }
         }
      }

      return kept;
   }

   @Nullable
   static JsonObject shareable(@Nullable JsonObject settings) {
      if (settings == null) {
         return null;
      } else {
         JsonObject out = new JsonObject();

         for (Entry<String, JsonElement> entry : settings.entrySet()) {
            JsonElement elem = entry.getValue();
            if (elem instanceof JsonObject values) {
               dev.purxiy.core.module.SettingGroup module = dev.purxiy.core.module.ModuleRegistry.byId(entry.getKey());
               JsonObject kept = new JsonObject();

               for (Entry<String, JsonElement> value : values.entrySet()) {
                  if (!value.getKey().equals("@key")) {
                     dev.purxiy.core.setting.Setting<?> setting = module == null ? null : module.setting(value.getKey());
                     if (setting == null || !personal(module, setting)) {
                        kept.add(value.getKey(), value.getValue().deepCopy());
                     }
                  }
               }

               if (!kept.isEmpty()) {
                  out.add(entry.getKey(), kept);
               }
            }
         }

         return out;
      }
   }

   static List<String> carriedModules(List<String> ids) {
      List<String> kept = new ArrayList<>();

      for (String id : ids) {
         dev.purxiy.core.module.SettingGroup module = dev.purxiy.core.module.ModuleRegistry.byId(id);
         if (module == null || carries(module)) {
            kept.add(id);
         }
      }

      return kept;
   }

   static boolean matches(ConfigHelper_L entry, ConfigHelper_Z.u now) {
      return differences(entry, now, true) == 0;
   }

   static int differences(ConfigHelper_L entry, ConfigHelper_Z.u now) {
      return differences(entry, now, false);
   }

   private static int differences(ConfigHelper_L entry, ConfigHelper_Z.u now, boolean any) {
      int count = 0;

      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (module.toggleable() && carries(module) && entry.modules.contains(module.id()) != now.modules().contains(module.id())) {
            if (any) {
               return 1;
            }

            count++;
         }
      }

      if (entry.settings == null) {
         return count;
      } else {
         for (Entry<String, JsonElement> modulex : entry.settings.entrySet()) {
            if (modulex.getValue() instanceof JsonObject values) {
               JsonElement var13 = now.settings().get(modulex.getKey());
               if (var13 instanceof JsonObject) {
                  JsonObject current = (JsonObject)var13;

                  for (Entry<String, JsonElement> value : values.entrySet()) {
                     JsonElement is = current.get(value.getKey());
                     if (is != null && !dev.purxiy.loader.fabric.FabricProfile.equivalent(modulex.getKey(), value.getKey(), value.getValue(), is)) {
                        if (any) {
                           return 1;
                        }

                        count++;
                     }
                  }
               }
            }
         }

         return count;
      }
   }

   static void blank() {
      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (carries(module)) {
            boolean client = module.category() == dev.purxiy.core.module.ModuleCategory.CLIENT;

            for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
               if (carries(module, setting) && !personal(module, setting) && (!client || dev.purxiy.hud.HudHUDAlreadyOwned.layout(setting))) {
                  setting.reset();
               }
            }

            if (!client && module.toggleable()) {
               try {
                  module.setEnabled(module.onByDefault());
               } catch (RuntimeException var5) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not switch {} for a blank config", module.id(), var5);
               }
            }
         }
      }

      dev.purxiy.core.math.MathHelper_L.save();
   }

   static ConfigHelper_Z.d changes(@Nullable JsonObject settings, ConfigHelper_Z.u now) {
      if (settings == null) {
         return ConfigHelper_Z.d.NONE;
      } else {
         int count = 0;
         boolean hud = false;
         boolean menuSize = false;
         boolean keys = false;

         for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
            if (carries(module)) {
               JsonElement key = settings.get(module.id());
               if (key instanceof JsonObject) {
                  JsonObject values = (JsonObject)key;
                  key = now.settings().get(module.id());
                  if (key instanceof JsonObject) {
                     JsonObject current = (JsonObject)key;
                     key = values.get("@key");
                     if (module.toggleable() && key != null && !key.equals(current.get("@key"))) {
                        keys = true;
                     }

                     for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
                        JsonElement value = values.get(setting.id());
                        if (value != null && carries(module, setting) && !value.equals(current.get(setting.id()))) {
                           if (setting instanceof dev.purxiy.core.setting.IntSetting) {
                              keys = true;
                           } else if (dev.purxiy.hud.HudHUDAlreadyOwned.layout(setting)) {
                              hud = true;
                           } else if (setting == dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale) {
                              menuSize = true;
                           } else {
                              count++;
                           }
                        }
                     }
                  }
               }
            }
         }

         return new ConfigHelper_Z.d(count, hud, menuSize, keys);
      }
   }

   static void apply(Set<String> modules, @Nullable JsonObject settings) {
      for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.all()) {
         if (carries(module)) {
            JsonObject values = settings != null && settings.get(module.id()) instanceof JsonObject o ? o : null;
            if (values != null) {
               for (dev.purxiy.core.setting.Setting<?> setting : module.settings()) {
                  JsonElement value = values.get(setting.id());
                  if (value != null && carries(module, setting)) {
                     try {
                        dev.purxiy.loader.fabric.FabricProfile.loadConfigValue(module, setting, value);
                     } catch (RuntimeException var10) {
                        dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Ignoring {}.{} = {} from a config", new Object[]{module.id(), setting.id(), value});
                     }
                  }
               }

               if (module.toggleable() && values.get("@key") instanceof JsonPrimitive key && key.isNumber()) {
                  module.setKey(key.getAsInt());
               }
            }

            if (module.toggleable()) {
               try {
                  module.setEnabled(modules.contains(module.id()));
               } catch (RuntimeException var9) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not switch {} for a config", module.id(), var9);
               }
            }
         }
      }

      dev.purxiy.core.math.MathHelper_L.save();
   }

   static record d(int settings, boolean hud, boolean menuSize, boolean keys) {
      static final ConfigHelper_Z.d NONE = new ConfigHelper_Z.d(0, false, false, false);

      boolean any() {
         return this.settings > 0 || this.hud || this.menuSize || this.keys;
      }
   }

   public static record u(Set<String> modules, JsonObject settings) {
   }
}
