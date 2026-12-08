package dev.purxiy.loader.fabric.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.IntSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.api.ModuleEntrypoint;
import dev.purxiy.loader.fabric.FabricMenu;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.ModuleBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class FeatureModule extends SettingGroup implements ModuleEntrypoint {
   public static final int NO_KEY = -1;
   private final String id;
   private final String name;
   private final List<Setting<?>> settings = new ArrayList<>();
   private boolean running;
   private int defaultKey = -1;

   protected FeatureModule(String id, String name, String description, String icon) {
      super(id, name, description, icon, ModuleCategory.RENDER);
      this.id = id;
      this.name = name;
   }

   @Override
   public final String id() {
      return this.id;
   }

   @Override
   public final String name() {
      return this.name;
   }

   @Override
   public final List<Setting<?>> settings() {
      return List.copyOf(this.settings);
   }

   @Override
   public final Setting<?> setting(String id) {
      return this.settings.stream().filter(setting -> setting.id().equals(id)).findFirst().orElse(null);
   }

   @Override
   public final boolean enabled() {
      return this.running;
   }

   @Override
   public final boolean switchedOn() {
      return ModuleBridge.enabled(this.id);
   }

   @Override
   public final void setEnabled(boolean value) {
      ModuleBridge.requestEnabled(this.id, value);
   }

   public final Map<String, String> values() {
      LinkedHashMap<String, String> values = new LinkedHashMap<>();

      for (Setting<?> setting : this.settings) {
         JsonElement encoded = setting.save();
         values.put(setting.id(), encoded.isJsonPrimitive() ? encoded.getAsString() : encoded.toString());
      }

      return Map.copyOf(values);
   }

   @Override
   public final int key() {
      return FabricMenu.moduleKey(this.id, this.defaultKey);
   }

   @Override
   public final void setKey(int key) {
      this.defaultKey = key;
   }

   @Override
   protected final void enabledByDefault() {
   }

   protected final FeatureModule section(String title) {
      return this;
   }

   @Override
   public boolean keybindToggles() {
      return true;
   }

   @Override
   public dev.purxiy.ui.screen.ScreenListener_T studio() {
      return null;
   }

   @Override
   public final AutoCloseable start(ModuleContext context) throws Exception {
      if (this.running) {
         throw new IllegalStateException("Module already started");
      } else {
         for (Setting<?> setting : this.settings) {
            String value = context.settings().get(setting.id());
            if (value != null) {
               if (!(setting instanceof BooleanSetting)) {
                  if (setting instanceof dev.purxiy.core.setting.NumberSetting) {
                     double number = Double.parseDouble(value);
                     if (!Double.isFinite(number)) {
                        throw new IllegalArgumentException("Invalid game setting number");
                     }

                     setting.load(new JsonPrimitive(number));
                  } else if (!(setting instanceof IntSetting)) {
                     if (setting instanceof dev.purxiy.core.setting.SettingFrom) {
                        if (value.length() > 32768) {
                           throw new IllegalArgumentException("Game name list is too long");
                        }

                        JsonElement names = JsonParser.parseString(value);
                        if (!names.isJsonArray() || names.getAsJsonArray().size() > 256) {
                           throw new IllegalArgumentException("Invalid game name list");
                        }

                        setting.load(names);
                     } else {
                        setting.load(new JsonPrimitive(value));
                     }
                  } else {
                     int key = Integer.parseInt(value);
                     if (key != -1 && (key < 32 || key > 348)) {
                        throw new IllegalArgumentException("Invalid game key setting");
                     }

                     setting.load(new JsonPrimitive(key));
                  }
               } else {
                  if (!value.equals("true") && !value.equals("false")) {
                     throw new IllegalArgumentException("Invalid game setting boolean");
                  }

                  setting.load(new JsonPrimitive(Boolean.parseBoolean(value)));
               }
            }
         }

         this.running = true;

         try {
            this.onEnable();
            this.attach(context);
            context.own(FabricListener_C.install(this, this.createPreview()));
         } catch (LinkageError | AssertionError | Exception var8) {
            this.running = false;

            try {
               this.onDisable();
            } catch (LinkageError | AssertionError | Exception var7) {
               var8.addSuppressed(var7);
            }

            throw var8;
         }

         return () -> {
            if (this.running) {
               this.running = false;
               this.onDisable();
            }
         };
      }
   }

   protected abstract void attach(ModuleContext var1) throws Exception;

   protected FabricListener_C.p createPreview() {
      return null;
   }

   @Override
   protected void onEnable() {
   }

   @Override
   protected void onDisable() {
   }

   @Override
   protected <S extends Setting<?>> S add(S setting) {
      this.settings.add(setting);
      return setting;
   }

   public final <S extends Setting<?>> S registerSetting(S setting) {
      return this.add(setting);
   }

   @Override
   public final BooleanSetting bool(String id, String name, String description, boolean value) {
      return this.add(new BooleanSetting(id, name, description, value));
   }

   @Override
   public final dev.purxiy.core.setting.NumberSetting number(
      String id, String name, String description, double value, double min, double max, double step, dev.purxiy.core.setting.NumberSetting.a format
   ) {
      return this.add(new dev.purxiy.core.setting.NumberSetting(id, name, description, value, min, max, step, format));
   }

   @Override
   public final dev.purxiy.core.setting.ModeSetting mode(String id, String name, String description, String value, String... choices) {
      return this.add(new dev.purxiy.core.setting.ModeSetting(id, name, description, value, List.of(choices)));
   }

   @Override
   public final ColorSetting color(String id, String name, String description, int value, boolean alpha) {
      return this.add(new ColorSetting(id, name, description, value, alpha));
   }

   @Override
   public final IntSetting keybind(String id, String name, String description) {
      return this.add(new IntSetting(id, name, description));
   }
}
