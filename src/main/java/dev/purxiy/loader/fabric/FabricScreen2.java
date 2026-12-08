package dev.purxiy.loader.fabric;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.runtime.SettingValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;

final class FabricScreen2 extends class_437 {
   private final class_437 parent;
   private final JsonObject setting;
   private final Map<String, String> draft;
   private final String kind;
   private final List<FabricScreen2.p> rows = new ArrayList<>();
   private final Set<String> selected = new TreeSet<>();
   private final Map<String, String> colors = new TreeMap<>();
   private final Map<String, String> choices = new TreeMap<>();
   private String filter = "";
   private String error = "";
   private int page;

   FabricScreen2(class_437 parent, JsonObject setting, Map<String, String> draft) {
      super(class_2561.method_43470(setting.get("name").getAsString()));
      this.parent = parent;
      this.setting = setting;
      this.draft = draft;
      this.kind = setting.get("kind").getAsString();
      JsonElement value = JsonParser.parseString(SettingValues.normalize(setting, draft.get(setting.get("id").getAsString())));
      if (this.kind.equals("SelectionSetting")) {
         JsonObject object = value.getAsJsonObject();
         object.getAsJsonArray("ids").forEach(id -> this.selected.add(id.getAsString()));
         object.getAsJsonObject("colors").entrySet().forEach(entry -> this.colors.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString()));
         if (setting.has("catalog")) {
            for (JsonElement item : setting.getAsJsonArray("catalog")) {
               JsonObject choice = item.getAsJsonObject();
               this.choices.put(choice.get("id").getAsString(), choice.get("name").getAsString());
            }
         }

         this.selected.forEach(id -> this.choices.putIfAbsent(id, id));
      } else {
         for (JsonElement item : value.getAsJsonArray()) {
            if (this.kind.equals("NameListSetting")) {
               JsonObject object = item.getAsJsonObject();
               this.rows.add(new FabricScreen2.p(object.get("from").getAsString(), object.get("to").getAsString()));
            } else {
               this.rows.add(new FabricScreen2.p(item.getAsString(), ""));
            }
         }
      }
   }

   protected void method_25426() {
      int panel = Math.min(this.field_22789 - 24, 460);
      int left = (this.field_22789 - panel) / 2;
      int top = 52;
      int perPage = Math.max(1, (this.field_22790 - 124) / 24);
      boolean selection = this.kind.equals("SelectionSetting");
      List<Entry<String, String>> visible = this.choices
         .entrySet()
         .stream()
         .filter(entry -> (entry.getKey() + " " + entry.getValue()).toLowerCase(Locale.ROOT).contains(this.filter.toLowerCase(Locale.ROOT)))
         .toList();
      int size = selection ? visible.size() : this.rows.size();
      this.page = Math.clamp((long)this.page, 0, Math.max(0, (size - 1) / perPage));
      if (selection) {
         class_342 search = new class_342(this.field_22793, left, 28, panel - 68, 20, class_2561.method_43470("Zoeken"));
         search.method_1880(128);
         search.method_1852(this.filter);
         search.method_1863(value -> this.filter = value);
         this.method_37063(search);
         this.method_37063(FabricCLICK.builder(class_2561.method_43470("Zoeken"), button -> {
            this.page = 0;
            this.refresh();
         }).method_46434(left + panel - 64, 28, 64, 20).method_46431());
      }

      for (int index = this.page * perPage; index < Math.min(size, (this.page + 1) * perPage); index++) {
         if (selection) {
            Entry<String, String> choice = visible.get(index);
            String id = choice.getKey();
            class_4185 button = FabricCLICK.builder(this.selectionLabel(id, choice.getValue(), panel - 112), clicked -> {
               if (!this.selected.remove(id)) {
                  this.selected.add(id);
               }

               clicked.method_25355(this.selectionLabel(id, choice.getValue(), panel - 112));
            }).method_46434(left, top, panel - 104, 20).method_46431();
            this.method_37063(button);
            class_342 color = new class_342(this.field_22793, left + panel - 100, top, 100, 20, class_2561.method_43470("Eigen kleur"));
            color.method_1880(9);
            color.method_1852(this.colors.getOrDefault(id, ""));
            color.method_47404(class_2561.method_43470("Standaard"));
            color.method_1863(value -> {
               if (value.isBlank()) {
                  this.colors.remove(id);
               } else {
                  this.colors.put(id, value);
               }
            });
            this.method_37063(color);
         } else {
            FabricScreen2.p row = this.rows.get(index);
            boolean names = this.kind.equals("NameListSetting");
            int fieldWidth = names ? (panel - 40) / 2 : panel - 32;
            class_342 from = new class_342(this.field_22793, left, top, fieldWidth, 20, class_2561.method_43470(names ? "Huidige naam" : "Speler"));
            from.method_1880(names ? 64 : 16);
            from.method_1852(row.from);
            from.method_1863(value -> row.from = value);
            this.method_37063(from);
            from.method_47404(class_2561.method_43470(names ? "Huidige naam" : "Speler"));
            if (names) {
               class_342 to = new class_342(this.field_22793, left + fieldWidth + 4, top, fieldWidth, 20, class_2561.method_43470("Toon als"));
               to.method_1880(64);
               to.method_1852(row.to);
               to.method_47404(class_2561.method_43470("Toon als"));
               to.method_1863(value -> row.to = value);
               this.method_37063(to);
            }

            this.method_37063(FabricCLICK.builder(class_2561.method_43470("×"), button -> {
               this.rows.remove(row);
               this.refresh();
            }).method_46434(left + panel - 28, top, 28, 20).method_46431());
         }

         top += 24;
      }

      if (!selection) {
         ((class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Naam toevoegen"), button -> {
            this.rows.add(new FabricScreen2.p("", ""));
            this.page = (this.rows.size() - 1) / perPage;
            this.refresh();
         }).method_46434(left, this.field_22790 - 54, panel, 20).method_46431())).field_22763 = this.rows.size() < 2048;
      }

      int buttonWidth = (panel - 12) / 4;
      ((class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Vorige"), button -> {
         this.page--;
         this.refresh();
      }).method_46434(left, this.field_22790 - 28, buttonWidth, 20).method_46431())).field_22763 = this.page > 0;
      ((class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Volgende"), button -> {
         this.page++;
         this.refresh();
      }).method_46434(left + buttonWidth + 4, this.field_22790 - 28, buttonWidth, 20).method_46431())).field_22763 = (this.page + 1) * perPage < size;
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Terug"), button -> this.method_25419())
            .method_46434(left + 2 * (buttonWidth + 4), this.field_22790 - 28, buttonWidth, 20)
            .method_46431()
      );
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Klaar"), button -> this.apply())
            .method_46434(left + 3 * (buttonWidth + 4), this.field_22790 - 28, buttonWidth, 20)
            .method_46431()
      );
   }

   private class_2561 selectionLabel(String id, String name, int maxWidth) {
      return class_2561.method_43470((this.selected.contains(id) ? "✓ " : "  ") + this.field_22793.method_27523(name, maxWidth - 16));
   }

   private void refresh() {
      this.method_37067();
      this.method_25426();
   }

   private void apply() {
      try {
         JsonElement value;
         if (this.kind.equals("SelectionSetting")) {
            JsonObject object = new JsonObject();
            JsonArray ids = new JsonArray();
            this.selected.forEach(ids::add);
            JsonObject tones = new JsonObject();
            this.colors.forEach(tones::addProperty);
            object.add("ids", ids);
            object.add("colors", tones);
            value = object;
         } else {
            JsonArray array = new JsonArray();

            for (FabricScreen2.p row : this.rows) {
               if (this.kind.equals("NameListSetting")) {
                  JsonObject pair = new JsonObject();
                  pair.addProperty("from", row.from);
                  pair.addProperty("to", row.to);
                  array.add(pair);
               } else {
                  array.add(row.from);
               }
            }

            value = array;
         }

         this.draft.put(this.setting.get("id").getAsString(), SettingValues.normalize(this.setting, value.toString()));
         this.method_25419();
      } catch (RuntimeException var6) {
         this.error = "Controleer de namen en kleuren. Gebruik voor een kleur bijvoorbeeld #B48CFF.";
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float delta) {
      super.method_25394(graphics, mouseX, mouseY, delta);
      graphics.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 10, -1);
      if (!this.error.isEmpty()) {
         graphics.method_27534(this.field_22793, class_2561.method_43470(this.error), this.field_22789 / 2, this.field_22790 - 66, -34953);
      }
   }

   private static final class p {
      String from;
      String to;

      p(String from, String to) {
         this.from = from;
         this.to = to;
      }
   }
}
