package dev.purxiy.loader.fabric;

import com.google.gson.JsonObject;
import dev.purxiy.loader.fabric.bridge.MixinListener_H;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_11908;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_3675.class_307;

final class FabricScreen3 extends class_437 {
   private final class_437 parent;
   private final JsonObject entry;
   private final List<JsonObject> settings;
   private final Map<String, String> draft;
   private final List<String> labels = new ArrayList<>();
   private String error = "";
   private int page;
   private String keyBeingEdited;
   private class_4185 keyButton;

   FabricScreen3(class_437 parent, JsonObject entry) {
      super(class_2561.method_43470(FabricScreen5.name(entry)));
      this.parent = parent;
      this.entry = entry;
      this.settings = entry.getAsJsonArray("settingDefinitions").asList().stream().map(item -> item.getAsJsonObject()).filter(FabricSettingDefinitions::editable).toList();
      this.draft = FabricSettingDefinitions.read(entry);
   }

   protected void method_25426() {
      this.keyBeingEdited = null;
      this.keyButton = null;
      this.labels.clear();
      int panelWidth = Math.min(this.field_22789 - 24, 360);
      int left = (this.field_22789 - panelWidth) / 2;
      int editorWidth = Math.min(140, panelWidth / 2);
      int editorLeft = left + panelWidth - editorWidth;
      int perPage = Math.max(1, (this.field_22790 - 108) / 24);
      this.page = Math.clamp((long)this.page, 0, Math.max(0, (this.settings.size() - 1) / perPage));
      int top = 48;

      for (int index = this.page * perPage; index < Math.min(this.settings.size(), (this.page + 1) * perPage); index++) {
         JsonObject setting = this.settings.get(index);
         String name = setting.get("name").getAsString();
         String id = setting.get("id").getAsString();
         this.labels.add(this.field_22793.method_27523(name, panelWidth - editorWidth - 10));
         String var11 = setting.get("kind").getAsString();
         switch (var11) {
            case "BooleanSetting":
               this.method_37063(FabricCLICK.builder(toggleLabel(this.draft.get(id)), button -> {
                  String value = Boolean.toString(!Boolean.parseBoolean(this.draft.get(id)));
                  this.draft.put(id, value);
                  button.method_25355(toggleLabel(value));
               }).method_46434(editorLeft, top, editorWidth, 20).method_46431());
               break;
            case "ModeSetting":
               List<String> choices = setting.getAsJsonArray("choices").asList().stream().map(choice -> choice.getAsString()).toList();
               this.method_37063(FabricCLICK.builder(class_2561.method_43470(this.draft.get(id)), button -> {
                  String value = choices.get((choices.indexOf(this.draft.get(id)) + 1) % choices.size());
                  this.draft.put(id, value);
                  button.method_25355(class_2561.method_43470(value));
               }).method_46434(editorLeft, top, editorWidth, 20).method_46431());
               break;
            case "KeySetting":
               this.method_37063(FabricCLICK.builder(keyLabel(this.draft.get(id)), button -> {
                  this.keyBeingEdited = id;
                  this.keyButton = button;
                  button.method_25355(class_2561.method_43470("Druk op een toets…"));
               }).method_46434(editorLeft, top, editorWidth, 20).method_46431());
               break;
            case "PlayerListSetting":
            case "NameListSetting":
            case "SelectionSetting":
               this.method_37063(
                  FabricCLICK.builder(class_2561.method_43470("Bewerken…"), button -> this.field_22787.method_1507(new FabricScreen2(this, setting, this.draft)))
                     .method_46434(editorLeft, top, editorWidth, 20)
                     .method_46431()
               );
               break;
            case "NumberSetting":
            case "ColorSetting":
            case "TextSetting":
               boolean text = setting.get("kind").getAsString().equals("TextSetting");
               boolean masked = text && setting.has("masked") && setting.get("masked").getAsBoolean();
               class_342 field = (class_342)(masked
                  ? new FabricScreen3.l(
                     this.field_22793, editorLeft, top, editorWidth, class_2561.method_43470(name), this.draft.get(id), value -> this.draft.put(id, value)
                  )
                  : new class_342(this.field_22793, editorLeft, top, editorWidth, 20, class_2561.method_43470(name)));
               field.method_1880(text ? (setting.has("maxLength") ? setting.get("maxLength").getAsInt() : 1024) : 32);
               if (!masked) {
                  field.method_1852(this.draft.get(id));
                  field.method_1863(value -> this.draft.put(id, value));
               }

               this.method_37063(field);
               break;
            default:
               throw new IllegalStateException("Unknown editable setting");
         }

         top += 24;
      }

      int buttonWidth = Math.max(35, (panelWidth - 12) / 4);
      int buttonTop = this.field_22790 - 28;
      ((class_4185)this.method_37063(
            FabricCLICK.builder(class_2561.method_43470("Vorige"), button -> this.changePage(-1)).method_46434(left, buttonTop, buttonWidth, 20).method_46431()
         ))
         .field_22763 = this.page > 0;
      ((class_4185)this.method_37063(
            FabricCLICK.builder(class_2561.method_43470("Volgende"), button -> this.changePage(1))
               .method_46434(left + buttonWidth + 4, buttonTop, buttonWidth, 20)
               .method_46431()
         ))
         .field_22763 = (this.page + 1) * perPage < this.settings.size();
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Terug"), button -> this.method_25419())
            .method_46434(left + 2 * (buttonWidth + 4), buttonTop, buttonWidth, 20)
            .method_46431()
      );
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Opslaan"), button -> this.save())
            .method_46434(left + 3 * (buttonWidth + 4), buttonTop, buttonWidth, 20)
            .method_46431()
      );
   }

   private void changePage(int delta) {
      this.keyBeingEdited = null;
      this.keyButton = null;
      this.page += delta;
      this.method_37067();
      this.method_25426();
   }

   private void save() {
      try {
         FabricSettingDefinitions.save(this.entry, this.draft);
         ModuleCatalog.reconfigure(this.entry);
         this.method_25419();
      } catch (IllegalArgumentException var2) {
         this.error = "Ongeldige waarde voor " + var2.getMessage();
      } catch (IOException var3) {
         this.error = "Opslaan is niet gelukt.";
      }
   }

   private static class_2561 toggleLabel(String value) {
      return class_2561.method_43470(Boolean.parseBoolean(value) ? "Aan" : "Uit");
   }

   private static class_2561 keyLabel(String value) {
      int key = Integer.parseInt(value);
      return (class_2561)(key == -1 ? class_2561.method_43470("Niet ingesteld") : class_307.field_1668.method_1447(key).method_27445());
   }

   public boolean method_25404(class_11908 event) {
      if (this.keyBeingEdited == null) {
         return super.method_25404(event);
      } else {
         int key = event.comp_4795();
         if (key != 256) {
            this.draft.put(this.keyBeingEdited, Integer.toString(key != 259 && key != 261 ? key : -1));
         }

         this.keyButton.method_25355(keyLabel(this.draft.get(this.keyBeingEdited)));
         this.keyBeingEdited = null;
         this.keyButton = null;
         return true;
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return dev.purxiy.loader.fabric.bridge.RenderBridge.interfaceLook().pause();
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float delta) {
      MixinListener_H.render(mouseX, mouseY);
      super.method_25394(graphics, mouseX, mouseY, delta);
      int left = (this.field_22789 - Math.min(this.field_22789 - 24, 360)) / 2;
      graphics.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 14, -1);
      if (!this.error.isEmpty()) {
         graphics.method_27534(this.field_22793, class_2561.method_43470(this.error), this.field_22789 / 2, 30, -34953);
      }

      for (int row = 0; row < this.labels.size(); row++) {
         graphics.method_25303(this.field_22793, this.labels.get(row), left, 54 + row * 24, -2236963);
      }
   }

   private static final class l extends class_342 {
      private String raw;
      private boolean rewriting;

      l(class_327 font, int x, int y, int width, class_2561 label, String value, Consumer<String> changed) {
         super(font, x, y, width, 20, label);
         this.raw = value;
         this.method_1880(Math.max(1024, value.length()));
         this.method_1852("•".repeat(value.length()));
         this.method_1863(text -> {
            if (!this.rewriting) {
               this.raw = text;
               changed.accept(text);
            }
         });
      }

      public void method_25365(boolean focused) {
         super.method_25365(focused);
         if (this.raw != null) {
            this.rewriting = true;

            try {
               this.method_1852(focused ? this.raw : "•".repeat(this.raw.length()));
            } finally {
               this.rewriting = false;
            }
         }
      }
   }
}
