package dev.purxiy.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public final class SettingFrom extends Setting<List<SettingFrom.c>> {
   public static final int MAX_LENGTH = 64;

   public SettingFrom(String id, String name, @Nullable String description) {
      super(id, name, description, List.of());
   }

   protected List<SettingFrom.c> sanitize(List<SettingFrom.c> value) {
      List<SettingFrom.c> clean = new ArrayList<>(value.size());

      for (SettingFrom.c entry : value) {
         if (entry != null) {
            clean.add(new SettingFrom.c(cut(entry.from()), cut(entry.to())));
         }
      }

      return List.copyOf(clean);
   }

   private static String cut(@Nullable String text) {
      if (text == null) {
         return "";
      } else {
         String line = text.replace('\n', ' ').replace('\r', ' ');
         return line.length() > 64 ? line.substring(0, 64) : line;
      }
   }

   @Override
   public JsonElement save() {
      JsonArray array = new JsonArray();

      for (SettingFrom.c entry : this.value) {
         JsonObject object = new JsonObject();
         object.addProperty("from", entry.from());
         object.addProperty("to", entry.to());
         array.add(object);
      }

      return array;
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonArray()) {
         List<SettingFrom.c> entries = new ArrayList<>();

         for (JsonElement element : json.getAsJsonArray()) {
            if (element.isJsonObject()) {
               JsonObject object = element.getAsJsonObject();
               String from = object.has("from") && object.get("from").isJsonPrimitive() ? object.get("from").getAsString() : "";
               String to = object.has("to") && object.get("to").isJsonPrimitive() ? object.get("to").getAsString() : "";
               if (!from.isBlank() || !to.isBlank()) {
                  entries.add(new SettingFrom.c(from, to));
               }
            }
         }

         this.set(entries);
      }
   }

   public static record c(String from, String to) {
      public boolean complete() {
         return !this.from.isBlank() && !this.to.isBlank();
      }
   }
}
