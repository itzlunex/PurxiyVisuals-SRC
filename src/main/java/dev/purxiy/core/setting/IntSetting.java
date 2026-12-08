package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import javax.annotation.Nullable;

public final class IntSetting extends Setting<Integer> {
   public IntSetting(String id, String name, @Nullable String description) {
      this(id, name, description, -1);
   }

   public IntSetting(String id, String name, @Nullable String description, int defaultKey) {
      super(id, name, description, defaultKey);
   }

   public int key() {
      return this.value;
   }

   public boolean matches(int key) {
      return this.value != -1 && this.value == key;
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
         this.set(Integer.valueOf(json.getAsInt()));
      }
   }
}
