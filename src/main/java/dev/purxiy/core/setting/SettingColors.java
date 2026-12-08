package dev.purxiy.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.class_1799;
import javax.annotation.Nullable;

public final class SettingColors extends Setting<SettingColors.m> {
   private final String singular;
   private final String plural;
   private final String icon;
   private Supplier<List<SettingColors.r>> catalog = List::of;
   @Nullable
   private List<SettingColors.r> choices;
   private int generation;

   public SettingColors(String id, String name, @Nullable String description, String singular, String plural, String icon, Collection<String> defaults) {
      super(id, name, description, new SettingColors.m(List.copyOf(defaults), Map.of()));
      this.singular = singular;
      this.plural = plural;
      this.icon = icon;
   }

   public SettingColors catalog(Supplier<List<SettingColors.r>> catalog) {
      this.catalog = catalog;
      this.choices = null;
      return this;
   }

   public List<SettingColors.r> choices() {
      if (this.choices == null) {
         this.choices = List.copyOf(this.catalog.get());
      }

      return this.choices;
   }

   @Nullable
   public SettingColors.r choice(String id) {
      for (SettingColors.r choice : this.choices()) {
         if (choice.id().equals(id)) {
            return choice;
         }
      }

      return null;
   }

   public String singular() {
      return this.singular;
   }

   public String plural() {
      return this.plural;
   }

   public String icon() {
      return this.icon;
   }

   public int generation() {
      return this.generation;
   }

   public void set(SettingColors.m value) {
      SettingColors.m before = this.value;
      super.set(value);
      if (!this.value.equals(before)) {
         this.generation++;
      }
   }

   @Override
   public void reset() {
      this.set(this.defaultValue());
   }

   public boolean has(String id) {
      return this.value.has(id);
   }

   public int count() {
      return this.value.ids().size();
   }

   public void choose(String id, boolean chosen) {
      if (this.has(id) != chosen) {
         Set<String> ids = new TreeSet<>(this.value.ids());
         if (chosen) {
            ids.add(id);
         } else {
            ids.remove(id);
         }

         this.set(new SettingColors.m(List.copyOf(ids), this.value.colors()));
      }
   }

   public void toggle(String id) {
      this.choose(id, !this.has(id));
   }

   public void chooseAll(Collection<String> ids, boolean chosen) {
      Set<String> next = new TreeSet<>(this.value.ids());
      if (chosen) {
         next.addAll(ids);
      } else {
         next.removeAll(ids);
      }

      this.set(new SettingColors.m(List.copyOf(next), this.value.colors()));
   }

   public int customColor(String id) {
      Integer color = this.value.colors().get(id);
      return color == null ? -1 : color | 0xFF000000;
   }

   public int colorOf(String id, int fallback) {
      Integer color = this.value.colors().get(id);
      return (color == null ? fallback : color) | 0xFF000000;
   }

   public void color(String id, int rgb) {
      Map<String, Integer> colors = new TreeMap<>(this.value.colors());
      if (rgb == -1) {
         colors.remove(id);
      } else {
         colors.put(id, rgb | 0xFF000000);
      }

      this.set(new SettingColors.m(this.value.ids(), colors));
   }

   @Override
   public JsonElement save() {
      JsonObject object = new JsonObject();
      JsonArray ids = new JsonArray();

      for (String id : this.value.ids()) {
         ids.add(id);
      }

      object.add("ids", ids);
      JsonObject colors = new JsonObject();

      for (Entry<String, Integer> color : this.value.colors().entrySet()) {
         colors.add(color.getKey(), new JsonPrimitive(String.format(Locale.ROOT, "#%06X", color.getValue() & 16777215)));
      }

      object.add("colors", colors);
      return object;
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonObject()) {
         JsonObject object = json.getAsJsonObject();
         List<String> ids = new ArrayList<>();
         JsonElement saved = object.get("ids");
         if (saved instanceof JsonArray) {
            for (JsonElement element : (JsonArray)saved) {
               if (element.isJsonPrimitive()) {
                  ids.add(element.getAsString());
               }
            }
         }

         Map<String, Integer> colors = new TreeMap<>();
         if (object.get("colors") instanceof JsonObject savedx) {
            for (Entry<String, JsonElement> entry : savedx.entrySet()) {
               try {
                  colors.put(entry.getKey(), Integer.parseUnsignedInt(entry.getValue().getAsString().replace("#", ""), 16) | 0xFF000000);
               } catch (RuntimeException var9) {
               }
            }
         }

         this.set(new SettingColors.m(ids, colors));
      }
   }

   public static record m(List<String> ids, Map<String, Integer> colors) {
      public m(List<String> ids, Map<String, Integer> colors) {
         ids = List.copyOf(new TreeSet<>(ids));
         colors = Collections.unmodifiableMap(new TreeMap<>(colors));
         this.ids = ids;
         this.colors = colors;
      }

      public boolean has(String id) {
         return Collections.binarySearch(this.ids, id) >= 0;
      }
   }

   public static record r(String id, String name, Supplier<class_1799> icon, String group, int color, @Nullable String note, boolean literal) {
   }
}
