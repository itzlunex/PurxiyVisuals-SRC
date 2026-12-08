package dev.purxiy.loader.fabric;

import com.google.gson.JsonObject;
import dev.purxiy.loader.fabric.bridge.MixinListener_H;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11908;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_3675.class_307;

final class FabricScreen5 extends class_437 {
   private static final int ROW_HEIGHT = 24;
   private final List<class_4185> rows = new ArrayList<>();
   private final Map<class_4185, JsonObject> toggles = new LinkedHashMap<>();
   private String query = "";
   private int page;
   private class_4185 previous;
   private class_4185 next;
   private JsonObject binding;
   private class_4185 bindingButton;
   private long pageRevision;

   FabricScreen5() {
      super(class_2561.method_43470("Purxiy"));
   }

   protected void method_25426() {
      this.rows.clear();
      this.binding = null;
      this.bindingButton = null;
      int panelWidth = Math.min(360, this.field_22789 - 24);
      int left = (this.field_22789 - panelWidth) / 2;
      int accountWidth = Math.min(118, panelWidth / 2);
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Account koppelen"), button -> ModuleCatalog.link())
            .method_46434(left + panelWidth - accountWidth, 62, accountWidth, 20)
            .method_46431()
      );
      class_342 search = new class_342(this.field_22793, left, 62, panelWidth - accountWidth - 8, 20, class_2561.method_43470("Modules zoeken"));
      search.method_47404(class_2561.method_43470("Modules zoeken"));
      search.method_1880(80);
      search.method_1852(this.query);
      search.method_1863(value -> {
         this.query = value;
         this.page = 0;
         this.refresh();
      });
      this.method_37063(search);
      this.previous = (class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Vorige"), button -> {
         this.page--;
         this.refresh();
      }).method_46434(left, this.field_22790 - 28, 75, 20).method_46431());
      this.next = (class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Volgende"), button -> {
         this.page++;
         this.refresh();
      }).method_46434(left + panelWidth - 75, this.field_22790 - 28, 75, 20).method_46431());
      this.refresh();
   }

   private void refresh() {
      this.pageRevision = ModuleBridge.revision();
      this.binding = null;
      this.bindingButton = null;
      this.rows.forEach(x$0 -> this.method_37066(x$0));
      this.rows.clear();
      this.toggles.clear();
      int panelWidth = Math.min(360, this.field_22789 - 24);
      int left = (this.field_22789 - panelWidth) / 2;
      int perPage = Math.max(1, (this.field_22790 - 130) / 24);
      List<JsonObject> entries = ModuleCatalog.catalog
         .asList()
         .stream()
         .map(value -> value.getAsJsonObject())
         .filter(
            entryx -> (name(entryx) + " " + entryx.get("id").getAsString() + " " + (entryx.has("category") ? entryx.get("category").getAsString() : ""))
                  .toLowerCase(Locale.ROOT)
                  .contains(this.query.strip().toLowerCase(Locale.ROOT))
         )
         .toList();
      this.page = Math.clamp((long)this.page, 0, Math.max(0, (entries.size() - 1) / perPage));
      this.previous.field_22763 = this.page > 0;
      this.next.field_22763 = (this.page + 1) * perPage < entries.size();
      int top = 94;

      for (int index = this.page * perPage; index < Math.min(entries.size(), (this.page + 1) * perPage); index++) {
         JsonObject entry = entries.get(index);
         boolean ownPage = ModuleBridge.available(entry.get("id").getAsString());
         boolean configurable = ownPage
            || entry.has("settingDefinitions")
               && entry.getAsJsonArray("settingDefinitions").asList().stream().anyMatch(value -> FabricSettingDefinitions.editable(value.getAsJsonObject()));
         int settingsWidth = configurable ? 96 : 0;
         int keyWidth = ModulePrefs.keyToggles(entry) ? 52 : 0;
         class_4185 toggle = (class_4185)this.method_37063(
            FabricCLICK.builder(rowLabel(entry), button -> ModuleCatalog.toggle(entry)).method_46434(left, top, panelWidth - settingsWidth - keyWidth, 20).method_46431()
         );
         toggle.field_22763 = ModulePrefs.toggleable(entry);
         this.rows.add(toggle);
         this.toggles.put(toggle, entry);
         if (keyWidth > 0) {
            this.rows.add((class_4185)this.method_37063(FabricCLICK.builder(bindingLabel(entry), button -> {
               this.binding = entry;
               this.bindingButton = button;
               button.method_25355(class_2561.method_43470("…"));
            }).method_46434(left + panelWidth - settingsWidth - keyWidth + 4, top, keyWidth - 4, 20).method_46431()));
         }

         if (configurable) {
            this.rows.add((class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470(ownPage ? "Openen" : "Instellingen"), button -> {
               if (ModuleBridge.available(entry.get("id").getAsString())) {
                  ModuleBridge.open(entry.get("id").getAsString());
               } else {
                  this.field_22787.method_1507(new FabricScreen3(this, entry));
               }
            }).method_46434(left + panelWidth - settingsWidth + 4, top, settingsWidth - 4, 20).method_46431()));
         }

         top += 24;
      }
   }

   private static class_2561 bindingLabel(JsonObject entry) {
      int key = ModulePrefs.key(entry);
      return (class_2561)(key == -1 ? class_2561.method_43470("Toets") : class_307.field_1668.method_1447(key).method_27445());
   }

   public boolean method_25404(class_11908 event) {
      if (this.binding == null) {
         return super.method_25404(event);
      } else {
         int key = event.comp_4795();
         if (key != 256) {
            try {
               ModulePrefs.key(this.binding, key != 261 && key != 259 ? key : -1);
            } catch (IllegalArgumentException | IOException var4) {
               ModuleCatalog.status = "Toets opslaan is niet gelukt.";
            }
         }

         this.bindingButton.method_25355(bindingLabel(this.binding));
         this.binding = null;
         this.bindingButton = null;
         return true;
      }
   }

   public void method_25393() {
      if (this.pageRevision != ModuleBridge.revision()) {
         this.refresh();
      }

      this.toggles.forEach((button, entry) -> button.method_25355(rowLabel(entry)));
   }

   static String name(JsonObject entry) {
      return entry.has("name") ? entry.get("name").getAsString() : entry.get("id").getAsString();
   }

   private static class_2561 rowLabel(JsonObject entry) {
      LoaderHost hooks = LoaderHost.active;
      String id = entry.get("id").getAsString();
      String state = "Uit";
      if (hooks != null && hooks.runtime.isActive(id)) {
         state = "Aan";
      } else if (ModuleCatalog.requested(id)) {
         state = "Laden…";
      }

      return class_2561.method_43470(name(entry) + " · " + state);
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      MixinListener_H.render(mouseX, mouseY);
      super.method_25394(graphics, mouseX, mouseY, partialTick);
      graphics.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 15, -1);
      graphics.method_27534(
         this.field_22793, class_2561.method_43470(this.field_22793.method_27523(ModuleCatalog.status, this.field_22789 - 24)), this.field_22789 / 2, 40, -2236963
      );
   }

   public boolean method_25421() {
      return dev.purxiy.loader.fabric.bridge.RenderBridge.interfaceLook().pause();
   }
}
