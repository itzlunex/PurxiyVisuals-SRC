package dev.purxiy.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;

final class ConfigLibrary {
   private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();
   private static final int VERSION = 1;
   @Nullable
   private static String token;

   private ConfigLibrary() {
   }

   static Path folder() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy").resolve("library");
   }

   static Path photos() {
      return folder().resolve("photos");
   }

   static Path discover() {
      return folder().resolve("discover");
   }

   static ConfigLibrary.q load() {
      Path file = folder().resolve("library.json");
      List<ConfigHelper_L> configs = new ArrayList<>();
      List<String> shared = new ArrayList<>();
      List<String> unpublish = new ArrayList<>();
      String active = null;
      if (!Files.isRegularFile(file)) {
         return new ConfigLibrary.q(configs, shared, null, unpublish);
      } else {
         try {
            JsonObject root = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();

            for (JsonElement element : array(root, "configs")) {
               try {
                  configs.add(read(element.getAsJsonObject()));
               } catch (RuntimeException var10) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Skipping a config of the library that could not be read: {}", var10.toString());
               }
            }

            for (JsonElement id : array(root, "shared")) {
               shared.add(id.getAsString());
            }

            for (JsonElement code : array(root, "unpublish")) {
               unpublish.add(code.getAsString());
            }

            active = root.has("active") && !root.get("active").isJsonNull() ? root.get("active").getAsString() : null;
         } catch (RuntimeException | IOException var11) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not read the config library {}", file, var11);

            try {
               Files.copy(file, file.resolveSibling("library.unreadable.json"), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var9) {
            }
         }

         return new ConfigLibrary.q(configs, shared, active, unpublish);
      }
   }

   static void save(List<ConfigHelper_L> configs, List<ConfigHelper_L> shared, @Nullable ConfigHelper_L active, List<String> unpublish) {
      JsonObject root = new JsonObject();
      root.addProperty("version", 1);
      root.addProperty("active", active == null ? null : active.id);
      JsonArray slots = new JsonArray();
      shared.forEach(entry -> slots.add(entry.id));
      root.add("shared", slots);
      JsonArray offline = new JsonArray();
      unpublish.forEach(offline::add);
      root.add("unpublish", offline);
      JsonArray list = new JsonArray();
      configs.forEach(entry -> list.add(write(entry)));
      root.add("configs", list);
      write(folder().resolve("library.json"), GSON.toJson(root));
   }

   private static JsonObject write(ConfigHelper_L e) {
      JsonObject json = new JsonObject();
      json.addProperty("id", e.id);
      json.addProperty("name", e.name);
      json.addProperty("author", e.author);
      json.addProperty("description", e.description);
      json.addProperty("hue", e.hue);
      json.addProperty("source", e.source.name());
      json.addProperty("created", e.created);
      json.addProperty("edited", e.edited);
      JsonArray modules = new JsonArray();
      e.modules.forEach(modules::add);
      json.add("modules", modules);
      if (e.settings != null) {
         json.add("settings", e.settings);
      }

      if (e.photo != null) {
         json.addProperty("photo", e.photo);
      }

      if (e.code != null) {
         json.addProperty("code", e.code);
         json.addProperty("synced", e.synced);
         if (e.syncedPhoto != null) {
            json.addProperty("syncedPhoto", e.syncedPhoto);
         }

         json.addProperty("likes", e.likes);
         json.addProperty("downloads", e.downloads);
      }

      if (e.origin != null) {
         json.addProperty("origin", e.origin);
      }

      return json;
   }

   private static ConfigHelper_L read(JsonObject json) {
      List<String> modules = new ArrayList<>();

      for (JsonElement id : array(json, "modules")) {
         modules.add(id.getAsString());
      }

      ConfigHelper_L.t source;
      try {
         source = ConfigHelper_L.t.valueOf(string(json, "source", "SAVED"));
      } catch (IllegalArgumentException var8) {
         source = ConfigHelper_L.t.SAVED;
      }

      if (source == ConfigHelper_L.t.COMMUNITY) {
         source = ConfigHelper_L.t.ADDED;
      }

      long created = json.has("created") ? json.get("created").getAsLong() : System.currentTimeMillis();
      ConfigHelper_L e = new ConfigHelper_L(
         json.get("id").getAsString(),
         string(json, "name", "Config"),
         string(json, "author", ""),
         string(json, "description", ""),
         modules,
         new String[0],
         source,
         created,
         json.has("hue") ? json.get("hue").getAsFloat() : 0.5F
      );
      e.edited = json.has("edited") ? json.get("edited").getAsLong() : created;
      e.settings = json.get("settings") instanceof JsonObject settings ? settings : null;
      e.photo = json.has("photo") ? json.get("photo").getAsString() : null;
      e.code = json.has("code") ? json.get("code").getAsString() : null;
      e.synced = json.has("synced") ? json.get("synced").getAsLong() : 0L;
      e.syncedPhoto = json.has("syncedPhoto") ? json.get("syncedPhoto").getAsString() : null;
      e.likes = json.has("likes") ? json.get("likes").getAsInt() : 0;
      e.downloads = json.has("downloads") ? json.get("downloads").getAsInt() : 0;
      e.origin = json.has("origin") ? json.get("origin").getAsString() : null;
      return e;
   }

   private static JsonArray array(JsonObject json, String key) {
      return json.get(key) instanceof JsonArray array ? array : new JsonArray();
   }

   private static String string(JsonObject json, String key, String fallback) {
      JsonElement value = json.get(key);
      return value != null && value.isJsonPrimitive() ? value.getAsString() : fallback;
   }

   static String token() {
      if (token != null) {
         return token;
      } else {
         Path file = folder().resolve("publisher.key");

         try {
            if (Files.isRegularFile(file)) {
               String stored = Files.readString(file, StandardCharsets.US_ASCII).strip();
               if (stored.matches("[\\w-]{32,128}")) {
                  token = stored;
                  return stored;
               }
            }
         } catch (IOException var2) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not read {}: {}", file, var2.getMessage());
         }

         byte[] bytes = new byte[32];
         new SecureRandom().nextBytes(bytes);
         token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
         write(file, token);
         return token;
      }
   }

   static void write(Path file, String text) {
      try {
         Files.createDirectories(file.getParent());
         Path temp = file.resolveSibling(file.getFileName() + ".tmp");
         Files.writeString(temp, text, StandardCharsets.UTF_8);

         try {
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var4) {
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (IOException var5) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not save {}", file, var5);
      }
   }

   static record q(List<ConfigHelper_L> configs, List<String> shared, @Nullable String active, List<String> unpublish) {
   }
}
