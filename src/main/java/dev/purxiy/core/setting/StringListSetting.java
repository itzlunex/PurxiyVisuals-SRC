package dev.purxiy.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public final class StringListSetting extends Setting<List<String>> {
   public static final int MAX_LENGTH = 16;
   private final String placeholder;

   public StringListSetting(String id, String name, @Nullable String description, String placeholder) {
      super(id, name, description, List.of());
      this.placeholder = placeholder;
   }

   public String placeholder() {
      return this.placeholder;
   }

   public List<String> names() {
      List<String> names = new ArrayList<>(this.value.size());

      for (String line : this.value) {
         String name = line.strip();
         if (!name.isEmpty() && names.stream().noneMatch(name::equalsIgnoreCase)) {
            names.add(name);
         }
      }

      return names;
   }

   protected List<String> sanitize(List<String> value) {
      List<String> clean = new ArrayList<>(value.size());

      for (String line : value) {
         if (line != null) {
            String one = line.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ');
            clean.add(one.length() > 16 ? one.substring(0, 16) : one);
         }
      }

      return List.copyOf(clean);
   }

   @Override
   public JsonElement save() {
      JsonArray array = new JsonArray();

      for (String name : this.names()) {
         array.add(name);
      }

      return array;
   }

   @Override
   public void load(JsonElement json) {
      List<String> names = new ArrayList<>();
      if (json.isJsonArray()) {
         for (JsonElement element : json.getAsJsonArray()) {
            if (element.isJsonPrimitive() && !element.getAsString().isBlank()) {
               names.add(element.getAsString().strip());
            }
         }
      } else {
         if (!json.isJsonPrimitive()) {
            return;
         }

         for (String name : json.getAsString().split("[,;\\s]+")) {
            if (!name.isBlank()) {
               names.add(name);
            }
         }
      }

      this.set(names);
   }
}
