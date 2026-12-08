package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

final class ModulePrefs {
   private static final Map<String, ModulePrefs.c> saved = new HashMap<>();

   private ModulePrefs() {
   }

   static boolean toggleable(JsonObject entry) {
      return !entry.has("toggleable") || entry.get("toggleable").getAsBoolean();
   }

   static boolean enabled(JsonObject entry) {
      if (!toggleable(entry)) {
         return true;
      } else {
         Boolean value = read(entry).enabled;
         return value != null
            ? value
            : (entry.has("startup") ? entry.get("startup").getAsBoolean() : entry.has("onByDefault") && entry.get("onByDefault").getAsBoolean());
      }
   }

   static int key(JsonObject entry) {
      Integer value = read(entry).key;
      Integer fallback = keyValue(entry.get("defaultKey"));
      return value != null ? value : (fallback == null ? -1 : fallback);
   }

   static boolean keyToggles(JsonObject entry) {
      return toggleable(entry) && (!entry.has("keybindToggles") || entry.get("keybindToggles").getAsBoolean());
   }

   static void enabled(JsonObject entry, boolean value) throws IOException {
      write(entry, new ModulePrefs.c(value, read(entry).key));
   }

   static void key(JsonObject entry, int value) throws IOException {
      if (value == -1 || value >= 32 && value <= 348) {
         write(entry, new ModulePrefs.c(read(entry).enabled, value));
      } else {
         throw new IllegalArgumentException("Invalid keyboard binding");
      }
   }

   private static ModulePrefs.c read(JsonObject entry) {
      String id = id(entry);
      return saved.computeIfAbsent(id, ignored -> {
         Path file = file(entry);
         JsonObject object;
         if (Files.isRegularFile(file)) {
            object = readObject(file, 4096);
         } else {
            JsonObject old = readObject(FabricLoader.getInstance().getConfigDir().resolve("purxiy/purxiy.json"), 2097152);
            JsonObject modules = member(old, "modules");
            object = member(modules, id);
            if (!object.has("settings") && entry.has("settingDefinitions") && !entry.getAsJsonArray("settingDefinitions").isEmpty()) {
               object = object.deepCopy();
               if (Boolean.FALSE.equals(booleanValue(object.get("enabled")))) {
                  object.remove("enabled");
               }

               if (Integer.valueOf(-1).equals(keyValue(object.get("key")))) {
                  object.remove("key");
               }
            }
         }

         return new ModulePrefs.c(booleanValue(object.get("enabled")), keyValue(object.get("key")));
      });
   }

   private static Boolean booleanValue(JsonElement value) {
      return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean() ? value.getAsBoolean() : null;
   }

   private static Integer keyValue(JsonElement value) {
      if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
         try {
            int key = value.getAsBigDecimal().intValueExact();
            return key != -1 && (key < 32 || key > 348) ? null : key;
         } catch (NumberFormatException | ArithmeticException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static JsonObject member(JsonObject parent, String name) {
      return parent.has(name) && parent.get(name).isJsonObject() ? parent.getAsJsonObject(name) : new JsonObject();
   }

   private static JsonObject readObject(Path file, int limit) {
      try {
         JsonObject var5;
         try (InputStream input = Files.newInputStream(file)) {
            byte[] bytes = input.readNBytes(limit + 1);
            if (bytes.length > limit) {
               return new JsonObject();
            }

            JsonElement value = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8));
            var5 = value.isJsonObject() ? value.getAsJsonObject() : new JsonObject();
         }

         return var5;
      } catch (JsonParseException | IOException var8) {
         return new JsonObject();
      }
   }

   private static void write(JsonObject entry, ModulePrefs.c state) throws IOException {
      JsonObject object = new JsonObject();
      object.addProperty("format", 1);
      if (state.enabled != null) {
         object.addProperty("enabled", state.enabled);
      }

      if (state.key != null) {
         object.addProperty("key", state.key);
      }

      Path target = file(entry);
      Files.createDirectories(target.getParent());
      Path temporary = Files.createTempFile(target.getParent(), "state-", ".tmp");

      try {
         Files.writeString(temporary, object.toString(), StandardCharsets.UTF_8);
         Files.move(temporary, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         saved.put(id(entry), state);
      } finally {
         Files.deleteIfExists(temporary);
      }
   }

   private static String id(JsonObject entry) {
      String id = entry.get("id").getAsString();
      if (!id.matches("[a-z][a-z0-9_-]{0,63}")) {
         throw new IllegalArgumentException("Invalid module identity");
      } else {
         return id;
      }
   }

   private static Path file(JsonObject entry) {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy/loader/state").resolve(id(entry) + ".json");
   }

   private static record c(Boolean enabled, Integer key) {
   }
}
