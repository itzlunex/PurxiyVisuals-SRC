package dev.purxiy.loader.fabric;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.purxiy.loader.runtime.SettingValues;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

final class FabricSettingDefinitions {
   private static final int MAX_BYTES = 524288;
   private static final int MAX_LEGACY_BYTES = 2097152;

   private FabricSettingDefinitions() {
   }

   static Map<String, String> read(JsonObject module) {
      LinkedHashMap<String, String> values = new LinkedHashMap<>();
      if (module.has("settingDefinitions")) {
         for (JsonElement item : module.getAsJsonArray("settingDefinitions")) {
            JsonObject setting = item.getAsJsonObject();
            JsonElement value = setting.get("default");
            if (value != null && !value.isJsonNull()) {
               String encoded = value.isJsonPrimitive() ? value.getAsString() : value.toString();
               values.put(setting.get("id").getAsString(), SettingValues.normalize(setting, encoded));
            }
         }
      }

      if (module.has("settings")) {
         module.getAsJsonObject("settings")
            .entrySet()
            .forEach(
               valuex -> values.put(
                     (String)valuex.getKey(),
                     ((JsonElement)valuex.getValue()).isJsonPrimitive()
                        ? ((JsonElement)valuex.getValue()).getAsString()
                        : ((JsonElement)valuex.getValue()).toString()
                  )
            );
      }

      if (!module.has("settingDefinitions")) {
         return values;
      } else {
         Path target = file(module);
         JsonObject saved = Files.isRegularFile(target) ? readObject(target, 524288) : legacySettings(module);

         for (JsonElement itemx : module.getAsJsonArray("settingDefinitions")) {
            JsonObject setting = itemx.getAsJsonObject();
            String id = setting.get("id").getAsString();
            values.put(id, SettingValues.normalize(setting, values.get(id)));
            JsonElement value = saved.get(id);
            if (value != null && !value.isJsonNull()) {
               String encoded = value.isJsonPrimitive() ? value.getAsString() : value.toString();
               if (accepts(setting, encoded)) {
                  values.put(id, SettingValues.normalize(setting, encoded));
               }
            }
         }

         return values;
      }
   }

   private static JsonObject legacySettings(JsonObject module) {
      JsonObject old = readObject(FabricLoader.getInstance().getConfigDir().resolve("purxiy/purxiy.json"), 2097152);
      JsonObject modules = objectMember(old, "modules");
      return objectMember(objectMember(modules, module.get("id").getAsString()), "settings");
   }

   private static JsonObject objectMember(JsonObject parent, String name) {
      JsonElement value = parent.get(name);
      return value != null && value.isJsonObject() ? value.getAsJsonObject() : new JsonObject();
   }

   private static JsonObject readObject(Path file, int limit) {
      if (!Files.isRegularFile(file)) {
         return new JsonObject();
      } else {
         try (InputStream stream = Files.newInputStream(file)) {
            byte[] bytes = stream.readNBytes(limit + 1);
            if (bytes.length <= limit) {
               JsonElement object = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8));
               if (object.isJsonObject()) {
                  return object.getAsJsonObject();
               }
            }

            return new JsonObject();
         } catch (JsonParseException | IOException var8) {
            return new JsonObject();
         }
      }
   }

   static boolean editable(JsonObject setting) {
      return SettingValues.supported(setting);
   }

   static boolean accepts(JsonObject setting, String value) {
      return SettingValues.accepts(setting, value);
   }

   static void save(JsonObject module, Map<String, String> values) throws IOException {
      LinkedHashMap<String, String> changes = new LinkedHashMap<>();

      for (JsonElement item : module.getAsJsonArray("settingDefinitions")) {
         JsonObject setting = item.getAsJsonObject();
         String id = setting.get("id").getAsString();
         if (!SettingValues.supported(setting)) {
            throw new IllegalArgumentException(setting.get("name").getAsString());
         }

         String value = values.get(id);
         if (!accepts(setting, value)) {
            throw new IllegalArgumentException(setting.get("name").getAsString());
         }

         changes.put(id, SettingValues.normalize(setting, value));
      }

      byte[] encoded = new Gson().toJson(changes).getBytes(StandardCharsets.UTF_8);
      if (encoded.length > 524288) {
         throw new IOException("Module settings too large");
      } else {
         Path target = file(module);
         Files.createDirectories(target.getParent());
         Path temporary = Files.createTempFile(target.getParent(), "settings-", ".tmp");

         try {
            Files.write(temporary, encoded);
            Files.move(temporary, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } finally {
            Files.deleteIfExists(temporary);
         }
      }
   }

   private static Path file(JsonObject module) {
      String id = module.get("id").getAsString();
      if (!id.matches("[a-z][a-z0-9_-]{0,63}")) {
         throw new IllegalArgumentException("Invalid module id");
      } else {
         return FabricLoader.getInstance().getConfigDir().resolve("purxiy/loader/settings").resolve(id + ".json");
      }
   }
}
