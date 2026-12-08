package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class ModeSetting extends Setting<String> {
   private final List<String> modes;
   private Map<String, String> renamed = Map.of();

   public ModeSetting(String id, String name, @Nullable String description, String defaultValue, List<String> modes) {
      super(id, name, description, defaultValue);
      if (!modes.contains(defaultValue)) {
         throw new IllegalArgumentException("Default mode " + defaultValue + " is not one of " + modes);
      } else {
         this.modes = List.copyOf(modes);
      }
   }

   public ModeSetting renamed(Map<String, String> renamed) {
      this.renamed = Map.copyOf(renamed);
      return this;
   }

   public List<String> modes() {
      return this.modes;
   }

   public int index() {
      return Math.max(0, this.modes.indexOf(this.value));
   }

   public void select(int index) {
      this.value = this.modes.get(Math.floorMod(index, this.modes.size()));
   }

   public boolean is(String mode) {
      return this.value.equals(mode);
   }

   protected String sanitize(String value) {
      String now = this.renamed.getOrDefault(value, value);
      return this.modes.contains(now) ? now : this.value;
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive()) {
         this.set(json.getAsString());
      }
   }
}
