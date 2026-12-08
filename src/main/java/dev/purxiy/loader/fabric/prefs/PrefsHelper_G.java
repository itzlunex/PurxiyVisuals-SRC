package dev.purxiy.loader.fabric.prefs;

import com.google.gson.JsonPrimitive;
import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.api.ModuleEntrypoint;
import java.util.ArrayList;
import java.util.List;

public abstract class PrefsHelper_G implements ModuleEntrypoint {
   private final List<Setting<?>> settings = new ArrayList<>();

   protected PrefsHelper_G(String id, String name, String description, String icon) {
   }

   @Override
   public final AutoCloseable start(ModuleContext context) throws Exception {
      for (Setting<?> setting : this.settings) {
         String value = context.settings().get(setting.id());
         if (value != null) {
            if (setting instanceof BooleanSetting) {
               if (!value.equals("true") && !value.equals("false")) {
                  throw new IllegalArgumentException("Invalid preference boolean");
               }

               setting.load(new JsonPrimitive(Boolean.parseBoolean(value)));
            } else if (setting instanceof NumberSetting) {
               double number = Double.parseDouble(value);
               if (!Double.isFinite(number)) {
                  throw new IllegalArgumentException("Invalid preference number");
               }

               setting.load(new JsonPrimitive(number));
            } else {
               setting.load(new JsonPrimitive(value));
            }
         }
      }

      return this.apply(context);
   }

   protected abstract AutoCloseable apply(ModuleContext var1) throws Exception;

   protected <S extends Setting<?>> S add(S setting) {
      this.settings.add(setting);
      return setting;
   }

   protected BooleanSetting bool(String id, String name, String description, boolean value) {
      return this.add(new BooleanSetting(id, name, description, value));
   }

   protected NumberSetting number(String id, String name, String description, double value, double min, double max, double step, NumberSetting.a format) {
      return this.add(new NumberSetting(id, name, description, value, min, max, step, format));
   }
}
