package dev.purxiy.config;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class ConfigMyConfig {
   public static final int SHARE_SLOTS = 5;
   static final String CODE = "purxiy-config:";
   private static final int MAX_NAME = 32;
   private static final int MAX_DESCRIPTION = 140;
   static final Pattern ONLINE_CODE = Pattern.compile("(?i)^\\s*(PRX-[0-9A-Z]{4}-[0-9A-Z]{4})\\s*$");
   private static final long UNDO_MS = 7000L;
   private static final List<ConfigHelper_L> MINE = new ArrayList<>();
   private static final List<ConfigHelper_L> SHARED = new ArrayList<>();
   private static final List<String> UNPUBLISH = new ArrayList<>();
   private static final Map<String, Long> UNPUBLISH_AT = new HashMap<>();
   private static final Set<String> GONE = new HashSet<>();
   @Nullable
   private static ConfigHelper_L active;
   private static boolean loaded;
   static boolean dry;
   private static String dryClipboard = "";
   private static int unsaved;
   private static long changedCheckedAt;

   private ConfigMyConfig() {
   }

   private static void load() {
      if (!loaded && !dev.purxiy.core.module.ModuleRegistry.all().isEmpty()) {
         loaded = true;
         ConfigLibrary.q saved = ConfigLibrary.load();
         MINE.addAll(saved.configs());

         for (String id : saved.shared()) {
            ConfigHelper_L entry = find(id);
            if (entry != null && !SHARED.contains(entry) && SHARED.size() < 5) {
               SHARED.add(entry);
            }
         }

         for (ConfigHelper_L entry : MINE) {
            if (entry.code != null && !SHARED.contains(entry)) {
               UNPUBLISH.add(entry.code);
               entry.code = null;
            }
         }

         for (String code : saved.unpublish()) {
            if (!UNPUBLISH.contains(code)) {
               UNPUBLISH.add(code);
            }
         }

         active = find(saved.active());
         ConfigJpeg.tidy(MINE);
         ConfigPurxiyConfigs.kick();
      }
   }

   @Nullable
   private static ConfigHelper_L find(@Nullable String id) {
      if (id == null) {
         return null;
      } else {
         for (ConfigHelper_L entry : MINE) {
            if (entry.id.equals(id)) {
               return entry;
            }
         }

         return null;
      }
   }

   static void persist() {
      if (loaded) {
         ConfigLibrary.save(MINE, SHARED, active, UNPUBLISH);
      }
   }

   static String you() {
      try {
         String name = dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName().strip();
         if (!name.isEmpty()) {
            return name.length() > 24 ? name.substring(0, 24) : name;
         }
      } catch (RuntimeException var1) {
      }

      return class_310.method_1551().method_1548().method_1676();
   }

   static List<String> liveModules() {
      return ConfigHelper_Z.liveModules();
   }

   public static List<ConfigHelper_L> mine() {
      load();
      return Collections.unmodifiableList(MINE);
   }

   public static List<ConfigHelper_L> shared() {
      load();
      return Collections.unmodifiableList(SHARED);
   }

   public static List<ConfigHelper_L> community() {
      return ConfigPurxiyConfigs.community();
   }

   public static boolean isShared(ConfigHelper_L entry) {
      return SHARED.contains(entry);
   }

   @Nullable
   public static ConfigHelper_L active() {
      load();
      return active;
   }

   public static boolean isActive(ConfigHelper_L entry) {
      return active == entry;
   }

   public static void liveSaved() {
      changedCheckedAt = 0L;
   }

   static boolean changedSinceSaved() {
      return unsavedChanges() > 0;
   }

   static int unsavedChanges() {
      load();
      if (active == null) {
         return 0;
      } else {
         long now = System.currentTimeMillis();
         if (now - changedCheckedAt > 400L) {
            changedCheckedAt = now;
            unsaved = ConfigHelper_Z.differences(active, ConfigHelper_Z.capture());
         }

         return unsaved;
      }
   }

   static void update(ConfigHelper_L entry) {
      load();
      take(entry, ConfigHelper_Z.capture());
      active = entry;
      changedCheckedAt = 0L;
      changed(entry);
   }

   @Nullable
   static ConfigMyConfig.k revert() {
      load();
      return active == null ? null : apply(active);
   }

   private static void take(ConfigHelper_L entry, ConfigHelper_Z.u now) {
      if (!entry.modules.equals(now.modules())) {
         entry.modules.clear();
         entry.modules.addAll(now.modules());
         entry.modulesChanged();
      }

      entry.settings = now.settings();
   }

   static String newName() {
      load();
      return unique(dev.purxiy.core.i18n.I18n.tr("My config"));
   }

   static ConfigMyConfig.c create(String name, boolean blank) {
      load();
      ConfigMyConfig.k undo = new ConfigMyConfig.k(ConfigHelper_Z.capture(), active);
      if (blank) {
         ConfigHelper_Z.blank();
      }

      ConfigHelper_Z.u now = ConfigHelper_Z.capture();
      String clean = clean(name);
      ConfigHelper_L entry = ConfigHelper_L.create(unique(clean.isEmpty() ? dev.purxiy.core.i18n.I18n.tr("My config") : clean), you(), "", now.modules(), ConfigHelper_L.t.SAVED);
      entry.settings = now.settings();
      MINE.addFirst(entry);
      active = entry;
      changedCheckedAt = 0L;
      persist();
      return new ConfigMyConfig.c(entry, undo);
   }

   static void uncreate(ConfigMyConfig.c created) {
      MINE.remove(created.entry());
      undo(created.undo());
   }

   static ConfigMyConfig.k apply(ConfigHelper_L entry) {
      load();
      ConfigMyConfig.k undo = new ConfigMyConfig.k(ConfigHelper_Z.capture(), active);
      ConfigHelper_Z.apply(entry.modules, entry.settings);
      active = entry;
      changedCheckedAt = 0L;
      persist();
      return undo;
   }

   static void undo(ConfigMyConfig.k undo) {
      ConfigHelper_Z.apply(undo.before().modules(), undo.before().settings());
      active = undo.active() != null && MINE.contains(undo.active()) ? undo.active() : null;
      changedCheckedAt = 0L;
      persist();
   }

   static void rename(ConfigHelper_L entry, String name) {
      String clean = clean(name);
      if (!clean.isEmpty() && !clean.equals(entry.name)) {
         entry.name = clean;
         changed(entry);
      }
   }

   static void changed(ConfigHelper_L entry) {
      entry.edited = System.currentTimeMillis();
      persist();
      ConfigPurxiyConfigs.kick();
   }

   static ConfigHelper_L duplicate(ConfigHelper_L entry) {
      ConfigHelper_L copy = new ConfigHelper_L(
         UUID.randomUUID().toString(),
         unique(entry.name + " copy"),
         entry.author,
         entry.description,
         entry.modules,
         entry.tags,
         ConfigHelper_L.t.SAVED,
         System.currentTimeMillis(),
         entry.hue
      );
      copy.settings = entry.settings == null ? null : entry.settings.deepCopy();
      copy.photo = entry.photo;
      int at = MINE.indexOf(entry);
      MINE.add(at < 0 ? 0 : at + 1, copy);
      persist();
      return copy;
   }

   static ConfigMyConfig.x delete(ConfigHelper_L entry) {
      ConfigMyConfig.x removed = new ConfigMyConfig.x(entry, MINE.indexOf(entry), SHARED.indexOf(entry), active == entry);
      MINE.remove(entry);
      if (SHARED.remove(entry)) {
         offline(entry);
      }

      if (active == entry) {
         active = null;
      }

      persist();
      return removed;
   }

   static void restore(ConfigMyConfig.x removed) {
      ConfigHelper_L entry = removed.entry();
      if (!MINE.contains(entry)) {
         MINE.add(Math.max(0, Math.min(MINE.size(), removed.index())), entry);
         if (removed.slot() >= 0 && SHARED.size() < 5) {
            SHARED.add(Math.min(SHARED.size(), removed.slot()), entry);
            online(entry);
         }

         if (removed.wasActive()) {
            active = entry;
         }

         persist();
         ConfigPurxiyConfigs.kick();
      }
   }

   static boolean share(ConfigHelper_L entry) {
      if (SHARED.contains(entry)) {
         return true;
      } else if (SHARED.size() >= 5) {
         return false;
      } else {
         SHARED.add(entry);
         online(entry);
         persist();
         ConfigPurxiyConfigs.kick();
         return true;
      }
   }

   static void unshare(ConfigHelper_L entry) {
      if (SHARED.remove(entry)) {
         offline(entry);
         persist();
         ConfigPurxiyConfigs.kick();
      }
   }

   private static void offline(ConfigHelper_L entry) {
      if (entry.code != null && !UNPUBLISH.contains(entry.code)) {
         UNPUBLISH.add(entry.code);
         UNPUBLISH_AT.put(entry.code, System.currentTimeMillis() + 7000L);
      }
   }

   private static void online(ConfigHelper_L entry) {
      if (entry.code != null && UNPUBLISH.remove(entry.code)) {
         UNPUBLISH_AT.remove(entry.code);
      } else {
         if (entry.code != null && GONE.contains(entry.code)) {
            entry.code = null;
         }
      }
   }

   static void forget(String code) {
      if (!UNPUBLISH.contains(code)) {
         UNPUBLISH.add(code);
         persist();
      }
   }

   @Nullable
   static String nextUnpublish() {
      long now = System.currentTimeMillis();

      for (String code : UNPUBLISH) {
         if (UNPUBLISH_AT.getOrDefault(code, 0L) <= now) {
            return code;
         }
      }

      return null;
   }

   static long unpublishDue() {
      long due = Long.MAX_VALUE;

      for (String code : UNPUBLISH) {
         due = Math.min(due, UNPUBLISH_AT.getOrDefault(code, 0L));
      }

      return due;
   }

   static void unpublished(String code) {
      UNPUBLISH.remove(code);
      UNPUBLISH_AT.remove(code);
      GONE.add(code);

      for (ConfigHelper_L entry : MINE) {
         if (code.equals(entry.code) && !SHARED.contains(entry)) {
            entry.code = null;
         }
      }

      persist();
   }

   static void lost(ConfigHelper_L entry) {
      SHARED.remove(entry);
      entry.code = null;
      entry.synced = 0L;
      entry.syncedPhoto = null;
      persist();
   }

   static ConfigHelper_L adopt(ConfigHelper_L online, ConfigHelper_L.t source) {
      load();
      ConfigHelper_L copy = new ConfigHelper_L(
         UUID.randomUUID().toString(),
         unique(online.name),
         online.author,
         online.description,
         online.modules,
         online.tags,
         source,
         System.currentTimeMillis(),
         online.hue
      );
      copy.settings = ConfigHelper_Z.shareable(online.settings);
      copy.origin = online.code;
      MINE.addFirst(copy);
      persist();
      if (online.photo != null) {
         ConfigJpeg.adopt(online, copy);
      }

      return copy;
   }

   static boolean addedFrom(String code) {
      for (ConfigHelper_L entry : MINE) {
         if (code.equals(entry.origin)) {
            return true;
         }
      }

      return false;
   }

   static boolean matches(ConfigHelper_L entry, String query) {
      if (query.isBlank()) {
         return true;
      } else {
         String q = query.trim().toLowerCase(Locale.ROOT);
         if (!entry.name.toLowerCase(Locale.ROOT).contains(q) && !entry.author.toLowerCase(Locale.ROOT).contains(q)) {
            if (entry.code != null && entry.code.toLowerCase(Locale.ROOT).contains(q)) {
               return true;
            } else {
               for (String tag : entry.tags) {
                  if (tag.toLowerCase(Locale.ROOT).contains(q)) {
                     return true;
                  }
               }

               return false;
            }
         } else {
            return true;
         }
      }
   }

   static void photo(ConfigHelper_L entry, @Nullable String file) {
      if (!Objects.equals(entry.photo, file)) {
         entry.photo = file;
         changed(entry);
      }
   }

   static void copy(ConfigHelper_L entry) {
      toClipboard(encode(entry));
   }

   static void toClipboard(String text) {
      if (dry) {
         dryClipboard = text;
      } else {
         class_310.method_1551().field_1774.method_1455(text);
      }
   }

   static String clipboard() {
      return dry ? dryClipboard : class_310.method_1551().field_1774.method_1460();
   }

   @Nullable
   static ConfigHelper_L read(@Nullable String text) {
      load();
      return decode(text, ConfigHelper_L.t.PASTED, dev.purxiy.core.i18n.I18n.tr("Imported config"));
   }

   static ConfigHelper_L add(ConfigHelper_L entry) {
      load();
      if (!MINE.contains(entry)) {
         entry.name = unique(entry.name);
         MINE.addFirst(entry);
         persist();
      }

      return entry;
   }

   @Nullable
   static ConfigHelper_L paste(String text) {
      ConfigHelper_L entry = read(text);
      return entry == null ? null : add(entry);
   }

   @Nullable
   static String onlineCode(@Nullable String text) {
      if (text == null) {
         return null;
      } else {
         Matcher m = ONLINE_CODE.matcher(text);
         return m.matches() ? m.group(1).toUpperCase(Locale.ROOT) : null;
      }
   }

   static void dryClipboard(String text) {
      dry = true;
      dryClipboard = text;
   }

   @Nullable
   static Path export(ConfigHelper_L entry) {
      try {
         Path dir = folder();
         Files.createDirectories(dir);
         String base = entry.name.replaceAll("[\\\\/:*?\"<>|]", "").strip();
         Path file = dir.resolve((base.isEmpty() ? "config" : base) + ".json");
         JsonObject json = body(entry);
         byte[] photo = ConfigJpeg.read(entry);
         if (photo != null) {
            json.addProperty("photo", Base64.getEncoder().encodeToString(photo));
         }

         json.addProperty("code", encode(entry));
         Files.writeString(file, new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(json), StandardCharsets.UTF_8);
         return file;
      } catch (Exception var6) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not export config {}", entry.name, var6);
         return null;
      }
   }

   static JsonObject body(ConfigHelper_L entry) {
      JsonObject json = new JsonObject();
      json.addProperty("v", 2);
      json.addProperty("name", entry.name);
      json.addProperty("author", entry.author);
      json.addProperty("description", entry.description);
      json.addProperty("hue", entry.hue);
      JsonArray modules = new JsonArray();
      entry.modules.forEach(modules::add);
      json.add("modules", modules);
      if (entry.settings != null) {
         json.add("settings", ConfigHelper_Z.shareable(entry.settings));
      }

      return json;
   }

   static String encode(ConfigHelper_L entry) {
      byte[] raw = body(entry).toString().getBytes(StandardCharsets.UTF_8);
      Deflater deflater = new Deflater(9);
      deflater.setInput(raw);
      deflater.finish();
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buffer = new byte[1024];

      while (!deflater.finished()) {
         out.write(buffer, 0, deflater.deflate(buffer));
      }

      deflater.end();
      return "purxiy-config:" + Base64.getUrlEncoder().withoutPadding().encodeToString(out.toByteArray());
   }

   @Nullable
   static ConfigHelper_L decode(@Nullable String text, ConfigHelper_L.t source, String fallbackName) {
      if (text == null) {
         return null;
      } else {
         text = text.strip();

         try {
            JsonObject json;
            if (text.startsWith("purxiy-config:")) {
               byte[] packed = Base64.getUrlDecoder().decode(text.substring("purxiy-config:".length()).strip());
               Inflater inflater = new Inflater();
               inflater.setInput(packed);
               ByteArrayOutputStream out = new ByteArrayOutputStream();
               byte[] buffer = new byte[4096];

               while (!inflater.finished() && out.size() < 4194304) {
                  int n = inflater.inflate(buffer);
                  if (n == 0 && (inflater.needsInput() || inflater.needsDictionary())) {
                     break;
                  }

                  out.write(buffer, 0, n);
               }

               inflater.end();
               json = JsonParser.parseString(out.toString(StandardCharsets.UTF_8)).getAsJsonObject();
            } else {
               if (!text.startsWith("{")) {
                  return null;
               }

               json = JsonParser.parseString(text).getAsJsonObject();
            }

            List<String> modules = new ArrayList<>();
            JsonObject settings = json.get("settings") instanceof JsonObject s ? s : null;
            JsonElement listed = json.get("modules");
            if (listed != null && listed.isJsonArray()) {
               for (JsonElement id : listed.getAsJsonArray()) {
                  modules.add(id.getAsString());
               }
            } else {
               if (listed == null || !listed.isJsonObject()) {
                  return null;
               }

               settings = new JsonObject();

               for (Entry<String, JsonElement> module : listed.getAsJsonObject().entrySet()) {
                  if (module.getValue().isJsonObject()) {
                     JsonObject m = module.getValue().getAsJsonObject();
                     if (m.has("enabled") && m.get("enabled").getAsBoolean()) {
                        modules.add(module.getKey());
                     }

                     if (m.get("settings") instanceof JsonObject values) {
                        settings.add(module.getKey(), values);
                     }
                  }
               }

               settings = ConfigHelper_Z.carried(settings);
            }

            modules = ConfigHelper_Z.carriedModules(modules);
            String name = clean(json.has("name") ? json.get("name").getAsString() : fallbackName);
            String author = json.has("author") ? clean(json.get("author").getAsString()) : you();
            String description = json.has("description") ? json.get("description").getAsString().strip() : "";
            ConfigHelper_L entry = ConfigHelper_L.create(
               name.isEmpty() ? clean(fallbackName) : name,
               author.isEmpty() ? you() : author,
               description.length() > 140 ? description.substring(0, 140) : description,
               modules,
               source
            );
            if (json.has("hue")) {
               entry.hue = Math.max(0.0F, Math.min(1.0F, json.get("hue").getAsFloat()));
            }

            entry.settings = ConfigHelper_Z.shareable(settings);
            return entry;
         } catch (DataFormatException | RuntimeException var12) {
            return null;
         }
      }
   }

   static List<ConfigHelper_L> importFiles(List<Path> paths) {
      load();
      List<ConfigHelper_L> added = new ArrayList<>();

      for (Path path : paths) {
         try {
            if (Files.isRegularFile(path) && Files.size(path) <= 8388608L) {
               String file = path.getFileName().toString();
               String name = file.contains(".") ? file.substring(0, file.lastIndexOf(46)) : file;
               if (name.equalsIgnoreCase("purxiy")) {
                  name = dev.purxiy.core.i18n.I18n.tr("Imported setup");
               }

               String text = Files.readString(path, StandardCharsets.UTF_8);
               ConfigHelper_L entry = decode(text, ConfigHelper_L.t.FILE, name);
               if (entry != null) {
                  entry.name = unique(entry.name.isEmpty() ? clean(name) : entry.name);
                  MINE.addFirst(entry);
                  added.add(entry);
                  if (text.startsWith("{")) {
                     JsonElement var9 = JsonParser.parseString(text).getAsJsonObject().get("photo");
                     if (var9 instanceof JsonElement && var9.isJsonPrimitive()) {
                        ConfigJpeg.importBytes(entry, Base64.getDecoder().decode(var9.getAsString()), (made, problem) -> {
                           if (made != null) {
                              entry.photo = made;
                              persist();
                           }
                        });
                     }
                  }
               }
            }
         } catch (Exception var10) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not read dropped config {}", path, var10);
         }
      }

      if (!added.isEmpty()) {
         persist();
      }

      return added;
   }

   static Path folder() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy").resolve("configs");
   }

   static String clean(String name) {
      String clean = name.replaceAll("[\\p{Cntrl}]", "").strip();
      return clean.length() > 32 ? clean.substring(0, 32).strip() : clean;
   }

   private static String unique(String name) {
      String base = clean(name);
      if (!taken(base)) {
         return base;
      } else {
         Matcher numbered = Pattern.compile("^(.*\\S) (\\d{1,4})$").matcher(base);
         int n = 2;
         if (numbered.matches()) {
            base = numbered.group(1);
            n = Integer.parseInt(numbered.group(2)) + 1;
         }

         while (taken(base + " " + n)) {
            n++;
         }

         return base + " " + n;
      }
   }

   private static boolean taken(String name) {
      for (ConfigHelper_L entry : MINE) {
         if (entry.name.equalsIgnoreCase(name)) {
            return true;
         }
      }

      return false;
   }

   static void clear() {
      load();

      for (ConfigHelper_L entry : new ArrayList<>(SHARED)) {
         unshare(entry);
      }

      MINE.clear();
      active = null;
      persist();
   }

   static record c(ConfigHelper_L entry, ConfigMyConfig.k undo) {
   }

   static record k(ConfigHelper_Z.u before, @Nullable ConfigHelper_L active) {
   }

   static record x(ConfigHelper_L entry, int index, int slot, boolean wasActive) {
   }
}
