package dev.purxiy.loader.fabric;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;

public final class FabricProfile {
   private static final Map<String, FabricProfile.p> views = new LinkedHashMap<>();
   private static JsonArray source;
   private static boolean flushing;
   private static String savedGroups;

   private FabricProfile() {
   }

   public static boolean allowed() {
      return ModuleCatalog.authorized && ModuleCatalog.menuAllowed();
   }

   private static void ensure() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Menu requires owner thread");
      } else if (source != ModuleCatalog.catalog) {
         LinkedHashMap<String, FabricProfile.p> next = new LinkedHashMap<>();

         for (JsonElement item : ModuleCatalog.catalog) {
            JsonObject data = item.getAsJsonObject();
            String id = data.get("id").getAsString();

            next.put(id, (FabricProfile.p)(switch (id) {
               case "hud" -> new FabricProfile.v(data);
               case "profile" -> new FabricProfile.j(data);
               case "interface" -> new FabricProfile.g(data);
               case "sound" -> new FabricProfile.x(data);
               case "motion" -> new FabricProfile.t(data);
               case "main_menu" -> new FabricProfile.d(data);
               default -> new FabricProfile.p(data);
            }));
         }

         views.clear();
         views.putAll(next);
         source = ModuleCatalog.catalog;
      }
   }

   public static List<dev.purxiy.core.module.SettingGroup> all() {
      ensure();
      return List.copyOf(views.values());
   }

   public static void refresh() {
      ensure();

      for (FabricProfile.p view : views.values()) {
         view.refreshUnchanged();
      }
   }

   public static dev.purxiy.core.module.SettingGroup byId(String id) {
      ensure();
      return views.get(id);
   }

   public static FabricProfile.v hud() {
      ensure();
      return (FabricProfile.v) Objects.requireNonNull(views.get("hud"), "HUD metadata unavailable");
   }

   public static List<dev.purxiy.core.module.ModuleCategory> categories() {
      ensure();
      return Arrays.stream(dev.purxiy.core.module.ModuleCategory.values())
         .filter(c -> c == dev.purxiy.core.module.ModuleCategory.PROFILE || c == dev.purxiy.core.module.ModuleCategory.CONFIGS || views.values().stream().anyMatch(m -> m.category() == c))
         .toList();
   }

   public static void loadValue(dev.purxiy.core.setting.Setting<?> setting, String value) {
      if (setting instanceof dev.purxiy.core.setting.BooleanSetting) {
         if (!value.equals("true") && !value.equals("false")) {
            throw new IllegalArgumentException("Boolean format");
         }

         setting.load(new JsonPrimitive(Boolean.parseBoolean(value)));
      } else if (setting instanceof dev.purxiy.core.setting.NumberSetting) {
         double n = Double.parseDouble(value);
         if (!Double.isFinite(n)) {
            throw new IllegalArgumentException("Number format");
         }

         setting.load(new JsonPrimitive(n));
      } else if (setting instanceof dev.purxiy.core.setting.IntSetting) {
         setting.load(new JsonPrimitive(Integer.parseInt(value)));
      } else if (!(setting instanceof dev.purxiy.core.setting.SettingFrom) && !(setting instanceof dev.purxiy.core.setting.StringListSetting) && !(setting instanceof dev.purxiy.core.setting.SettingColors)) {
         setting.load(new JsonPrimitive(value));
      } else {
         setting.load(JsonParser.parseString(value));
      }
   }

   private static String value(dev.purxiy.core.setting.Setting<?> setting) {
      JsonElement json = setting.save();
      return json.isJsonPrimitive() ? json.getAsString() : json.toString();
   }

   private static String configMode(dev.purxiy.core.setting.ModeSetting setting, String value) {
      if (setting.modes().contains(value)) {
         return value;
      } else {
         return (value.equals("Lilac") || value.equals("Purxiy")) && setting.modes().contains("Accent") ? "Accent" : null;
      }
   }

   public static void loadConfigValue(dev.purxiy.core.module.SettingGroup module, dev.purxiy.core.setting.Setting<?> setting, JsonElement value) {
      if (setting instanceof dev.purxiy.core.setting.ModeSetting mode) {
         String mapped = configMode(mode, value.getAsString());
         if (mapped != null) {
            mode.load(new JsonPrimitive(mapped));
         }
      } else {
         setting.load(value);
      }
   }

   public static boolean equivalent(String module, String id, JsonElement expected, JsonElement actual) {
      if (Objects.equals(expected, actual)) {
         return true;
      } else if (expected != null && actual != null) {
         FabricProfile.p view = (FabricProfile.p)byId(module);
         if (view == null) {
            return false;
         } else {
            dev.purxiy.core.setting.Setting<?> setting = view.setting(id);
            if (setting == null) {
               return false;
            } else {
               try {
                  if (setting instanceof dev.purxiy.core.setting.ModeSetting mode) {
                     String mapped = configMode(mode, expected.getAsString());
                     return mapped == null || mapped.equals(actual.getAsString());
                  } else if (setting instanceof dev.purxiy.core.setting.NumberSetting number) {
                     double raw = expected.getAsDouble();
                     if (!Double.isFinite(raw)) {
                        return false;
                     } else {
                        dev.purxiy.core.setting.NumberSetting temporary = new dev.purxiy.core.setting.NumberSetting(
                           id, number.name(), number.description(), raw, number.min(), number.max(), number.step(), dev.purxiy.core.setting.NumberSetting.a.DECIMAL
                        );
                        return Math.abs(temporary.get() - actual.getAsDouble()) < 1.0E-6;
                     }
                  } else if (setting instanceof dev.purxiy.core.setting.ColorSetting color) {
                     dev.purxiy.core.setting.ColorSetting temporary = new dev.purxiy.core.setting.ColorSetting(id, color.name(), color.description(), color.get(), true).followsAccent();
                     temporary.load(expected);
                     return temporary.save().getAsString().equalsIgnoreCase(actual.getAsString());
                  } else {
                     return false;
                  }
               } catch (RuntimeException var10) {
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   private static dev.purxiy.core.setting.ColorSetting color(JsonObject d, String id, String name, String description) {
      String design = d.has("designColor") ? d.get("designColor").getAsString() : d.get("default").getAsString();
      int argb = (int)Long.parseLong(design.replace("#", ""), 16);
      dev.purxiy.core.setting.ColorSetting c = new dev.purxiy.core.setting.ColorSetting(id, name, description, argb, d.has("alpha") && d.get("alpha").getAsBoolean());
      return d.has("themed") && d.get("themed").getAsBoolean() ? c.followsAccent() : c;
   }

   public static void flush() {
      if (!flushing && allowed()) {
         flushing = true;

         try {
            ensure();

            for (FabricProfile.p view : views.values()) {
               view.persist();
            }

            dev.purxiy.hud.HudHUDAlreadyOwned.persist();
         } catch (IOException var5) {
            ModuleCatalog.status = "Instellingen opslaan is niet gelukt.";
         } finally {
            flushing = false;
         }
      }
   }

   public static void persistHud(dev.purxiy.hud.HudElement element) {
      ensure();
      String id = element.settingsModule().id();
      FabricProfile.p view = views.get(id);
      if (view != null) {
         LinkedHashMap<String, String> values = new LinkedHashMap<>();

         for (dev.purxiy.core.setting.Setting<?> setting : element.settingsModule().settings()) {
            if (view.declared.contains(setting.id())) {
               values.put(setting.id(), value(setting));
            }
         }

         if (!values.entrySet().stream().allMatch(e -> Objects.equals(view.saved.get(e.getKey()), e.getValue()))) {
            try {
               ModuleBridge.mergeSettings(id, values, false);
               view.refreshUnchanged();
            } catch (IOException var6) {
               throw new IllegalStateException("HUD settings could not be saved");
            }
         }
      }
   }

   private static Path groupFile() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy/loader/hud-groups.json");
   }

   public static void loadGroups() {
      try {
         Path file = groupFile();
         if (Files.isRegularFile(file) && Files.size(file) < 65536L) {
            JsonObject json = JsonParser.parseString(Files.readString(file)).getAsJsonObject();

            for (dev.purxiy.core.setting.Setting<?> setting : hud().settings()) {
               if (setting.id().matches("group[1-8]_(?:size|background|opacity|x|y|placed|members|axis)") && json.has(setting.id())) {
                  setting.load(json.get(setting.id()));
               }
            }
         }
      } catch (JsonParseException | IllegalArgumentException | IOException var4) {
      }
   }

   public static void saveGroups(List<? extends dev.purxiy.hud.HudElement> groups) {
      if (!groups.isEmpty()) {
         JsonObject data = new JsonObject();

         for (dev.purxiy.core.setting.Setting<?> setting : hud().settings()) {
            if (setting.id().matches("group[1-8]_(?:size|background|opacity|x|y|placed|members|axis)")) {
               data.add(setting.id(), setting.save());
            }
         }

         String encoded = data.toString();
         if (!encoded.equals(savedGroups)) {
            try {
               Path file = groupFile();
               Files.createDirectories(file.getParent());
               Path temp = Files.createTempFile(file.getParent(), "groups-", ".tmp");

               try {
                  Files.writeString(temp, encoded);
                  Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                  savedGroups = encoded;
               } finally {
                  Files.deleteIfExists(temp);
               }
            } catch (IOException var9) {
               throw new IllegalStateException("HUD groups could not be saved");
            }
         }
      }
   }

   public static final class d extends FabricProfile.p {
      public final dev.purxiy.core.setting.Setting<?> forest = this.setting("forest");

      d(JsonObject d) {
         super(d);
      }
   }

   public static final class g extends FabricProfile.p {
      public final dev.purxiy.core.setting.NumberSetting scale = (dev.purxiy.core.setting.NumberSetting)this.setting("scale");
      public final dev.purxiy.core.setting.NumberSetting dim = (dev.purxiy.core.setting.NumberSetting)this.setting("dim");
      public final dev.purxiy.core.setting.ModeSetting language = (dev.purxiy.core.setting.ModeSetting)this.setting("language");
      public final dev.purxiy.core.setting.BooleanSetting blur = (dev.purxiy.core.setting.BooleanSetting)this.setting("blur");
      public final dev.purxiy.core.setting.BooleanSetting stars = (dev.purxiy.core.setting.BooleanSetting)this.setting("stars");

      g(JsonObject d) {
         super(d);
      }
   }

   public static final class j extends FabricProfile.p {
      public static final String PHOTO = "Photo";
      public static final String SKIN = "Skin";
      public final dev.purxiy.core.setting.StringSetting name = (dev.purxiy.core.setting.StringSetting)this.setting("name");
      public final dev.purxiy.core.setting.ModeSetting portrait = (dev.purxiy.core.setting.ModeSetting)this.setting("portrait");
      public final dev.purxiy.core.setting.BooleanSetting track = (dev.purxiy.core.setting.BooleanSetting)this.setting("track");
      public final dev.purxiy.core.setting.BooleanSetting journey = (dev.purxiy.core.setting.BooleanSetting)this.setting("journey");
      public final dev.purxiy.core.setting.BooleanSetting idle = (dev.purxiy.core.setting.BooleanSetting)this.setting("idle");
      public final dev.purxiy.core.setting.BooleanSetting middleClick = (dev.purxiy.core.setting.BooleanSetting)this.setting("middle_click");
      public final dev.purxiy.core.setting.BooleanSetting sync = (dev.purxiy.core.setting.BooleanSetting)this.setting("sync");

      j(JsonObject d) {
         super(d);
      }

      public String displayName() {
         String chosen = this.name.get().strip();
         return chosen.isEmpty() ? dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(class_310.method_1551().method_1548().method_1676()) : chosen;
      }

      public boolean photoPortrait() {
         return this.portrait.is("Photo");
      }
   }

   public static class p extends dev.purxiy.core.module.SettingGroup {
      final JsonObject metadata;
      final Set<String> declared = new HashSet<>();
      final Map<String, String> saved = new LinkedHashMap<>();

      p(JsonObject data) {
         super(
            data.get("id").getAsString(),
            data.get("name").getAsString(),
            data.has("description") ? data.get("description").getAsString() : "",
            data.has("icon") ? data.get("icon").getAsString() : "sparkles",
            dev.purxiy.core.module.ModuleCategory.valueOf(data.get("category").getAsString()),
            data.get("toggleable").getAsBoolean()
         );
         this.metadata = data;
         Map<String, String> values = FabricSettingDefinitions.read(data);

         for (JsonElement definition : data.getAsJsonArray("settingDefinitions")) {
            JsonObject d = definition.getAsJsonObject();
            String id = d.get("id").getAsString();
            String name = d.get("name").getAsString();
            String description = d.has("description") ? d.get("description").getAsString() : null;
            JsonElement initial = d.get("default");
            String var11 = d.get("kind").getAsString();

            dev.purxiy.core.setting.Setting<?> setting = (dev.purxiy.core.setting.Setting<?>)(switch (var11) {
               case "BooleanSetting" -> new dev.purxiy.core.setting.BooleanSetting(id, name, description, initial.getAsBoolean());
               case "NumberSetting" -> new dev.purxiy.core.setting.NumberSetting(
               id,
               name,
               description,
               initial.getAsDouble(),
               d.get("min").getAsDouble(),
               d.get("max").getAsDouble(),
               d.get("step").getAsDouble(),
               id.matches(".*(?:size|opacity|scale).*")
                  ? dev.purxiy.core.setting.NumberSetting.a.PERCENT
                  : (d.get("step").getAsDouble() == 1.0 ? dev.purxiy.core.setting.NumberSetting.a.INTEGER : dev.purxiy.core.setting.NumberSetting.a.DECIMAL)
            );
               case "ModeSetting" -> new dev.purxiy.core.setting.ModeSetting(
               id, name, description, initial.getAsString(), d.getAsJsonArray("choices").asList().stream().<String>map(JsonElement::getAsString).toList()
            );
               case "ColorSetting" -> FabricProfile.color(d, id, name, description);
               case "TextSetting" -> new dev.purxiy.core.setting.StringSetting(
               id, name, description, initial.getAsString(), d.has("maxLength") ? d.get("maxLength").getAsInt() : 256
            );
               case "KeySetting" -> new dev.purxiy.core.setting.IntSetting(id, name, description);
               case "NameListSetting" -> new dev.purxiy.core.setting.SettingFrom(id, name, description);
               case "PlayerListSetting" -> new dev.purxiy.core.setting.StringListSetting(id, name, description, "Player name");
               case "SelectionSetting" -> new dev.purxiy.core.setting.SettingColors(id, name, description, "item", "items", "list", List.of());
               default -> throw new IllegalArgumentException("Unsupported signed setting type");
            });
            this.add(setting);
            this.declared.add(id);
            if (values.containsKey(id)) {
               FabricProfile.loadValue(setting, values.get(id));
            }

            this.saved.put(id, FabricProfile.value(setting));
            setting.visibleWhen(() -> FabricListener_C.settingVisible(this.id(), id));
            if (id.equals("x") || id.equals("y") || id.equals("placed") || id.matches(".*_(?:x|y|placed)") || id.matches("group[1-8]_.*")) {
               setting.visibleWhen(() -> false);
            }
         }

         if (this.setting("opacity") != null && this.setting("background") instanceof dev.purxiy.core.setting.BooleanSetting background) {
            this.setting("opacity").visibleWhen(background::enabled);
         }
      }

      @Override
      public boolean enabled() {
         return FabricProfile.allowed() && LoaderHost.moduleActive(this.id());
      }

      @Override
      public boolean switchedOn() {
         return ModuleBridge.enabled(this.id());
      }

      @Override
      public void setEnabled(boolean on) {
         if (FabricProfile.allowed()) {
            ModuleBridge.requestEnabled(this.id(), on);
         }
      }

      @Override
      public void toggle() {
         this.setEnabled(!this.switchedOn());
      }

      @Override
      public int key() {
         return dev.purxiy.loader.fabric.ModulePrefs.key(this.metadata);
      }

      @Override
      public void setKey(int key) {
         try {
            dev.purxiy.loader.fabric.ModulePrefs.key(this.metadata, key);
         } catch (IOException var3) {
            throw new IllegalStateException("Key could not be saved");
         }
      }

      @Override
      public boolean keybindToggles() {
         return dev.purxiy.loader.fabric.ModulePrefs.keyToggles(this.metadata);
      }

      @Override
      public boolean onByDefault() {
         return this.metadata.has("onByDefault") && this.metadata.get("onByDefault").getAsBoolean();
      }

      void refreshUnchanged() {
         Map<String, String> current = FabricSettingDefinitions.read(this.metadata);

         for (dev.purxiy.core.setting.Setting<?> setting : this.settings()) {
            if (this.declared.contains(setting.id()) && Objects.equals(this.saved.get(setting.id()), FabricProfile.value(setting))) {
               String now = current.get(setting.id());
               if (now != null) {
                  FabricProfile.loadValue(setting, now);
                  this.saved.put(setting.id(), FabricProfile.value(setting));
               }
            }
         }
      }

      void persist() throws IOException {
         LinkedHashMap<String, String> changed = new LinkedHashMap<>();

         for (dev.purxiy.core.setting.Setting<?> setting : this.settings()) {
            if (this.declared.contains(setting.id()) && !Objects.equals(this.saved.get(setting.id()), FabricProfile.value(setting))) {
               changed.put(setting.id(), FabricProfile.value(setting));
            }
         }

         if (!changed.isEmpty()) {
            boolean hud = dev.purxiy.hud.HudHUDAlreadyOwned.applyValues(this.id(), changed);
            boolean groupsOnly = this.id().equals("hud") && changed.keySet().stream().allMatch(key -> key.matches("group[1-8]_.*"));
            ModuleBridge.mergeSettings(this.id(), changed, !hud && !groupsOnly);
            this.saved.putAll(changed);
         }
      }
   }

   public static final class t extends FabricProfile.p {
      public final dev.purxiy.core.setting.BooleanSetting reduce = (dev.purxiy.core.setting.BooleanSetting)this.setting("reduce");

      t(JsonObject d) {
         super(d);
      }
   }

   public static final class v extends FabricProfile.p {
      public final dev.purxiy.core.setting.NumberSetting scale = (dev.purxiy.core.setting.NumberSetting)this.setting("scale");
      public final dev.purxiy.core.setting.BooleanSetting glass = (dev.purxiy.core.setting.BooleanSetting)this.setting("glass");
      public final dev.purxiy.core.setting.BooleanSetting chatEditor = (dev.purxiy.core.setting.BooleanSetting)this.setting("chat_editor");
      public final dev.purxiy.core.setting.BooleanSetting snap = (dev.purxiy.core.setting.BooleanSetting)this.setting("snap");
      public final dev.purxiy.core.setting.BooleanSetting noOverlap = (dev.purxiy.core.setting.BooleanSetting)this.setting("no_overlap");

      v(JsonObject data) {
         super(data);
      }

      @Override
      protected <S extends dev.purxiy.core.setting.Setting<?>> S add(S value) {
         dev.purxiy.core.setting.Setting<?> existing = this.setting(value.id());
         if (existing != null) {
            if (existing.getClass() != value.getClass()) {
               throw new IllegalArgumentException("HUD setting type differs");
            } else {
               return (S)existing;
            }
         } else {
            return super.add(value);
         }
      }

      public <S extends dev.purxiy.core.setting.Setting<?>> S internal(S setting) {
         S owned = this.add(setting);
         owned.visibleWhen(() -> false);
         return owned;
      }
   }

   public static final class x extends FabricProfile.p {
      public final dev.purxiy.core.setting.BooleanSetting enabled = (dev.purxiy.core.setting.BooleanSetting)this.setting("enabled");
      public final dev.purxiy.core.setting.NumberSetting volume = (dev.purxiy.core.setting.NumberSetting)this.setting("volume");

      x(JsonObject d) {
         super(d);
      }
   }
}
