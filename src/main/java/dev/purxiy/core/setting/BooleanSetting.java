package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import javax.annotation.Nullable;

public final class BooleanSetting extends Setting<Boolean> {
   public BooleanSetting(String id, String name, @Nullable String description, boolean defaultValue) {
      super(id, name, description, defaultValue);
   }

   public boolean enabled() {
      return this.value;
   }

   public void toggle() {
      this.value = !this.value;
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isBoolean()) {
         this.value = json.getAsBoolean();
      }
   }
}
