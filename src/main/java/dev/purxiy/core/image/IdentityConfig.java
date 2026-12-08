package dev.purxiy.core.image;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.fabricmc.loader.api.FabricLoader;

public final class IdentityConfig {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public static final int WELCOME_VERSION = 1;
   static volatile int welcome;
   static volatile String photo = "";
   static float zoom = 1.0F;
   static float centreX = 0.5F;
   static float centreY = 0.5F;
   static boolean framed;
   private static boolean loaded;

   private IdentityConfig() {
   }

   private static Path file() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy").resolve("identity.json");
   }

   public static boolean welcomeDone() {
      load();
      return welcome >= 1;
   }

   public static void setWelcomeDone(boolean done) {
      load();
      welcome = done ? 1 : 0;
      save();
   }

   static synchronized void load() {
      if (!loaded) {
         loaded = true;
         Path file = file();
         if (Files.isRegularFile(file)) {
            try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
               JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
               if (root.has("welcome")) {
                  welcome = root.get("welcome").getAsInt();
               }

               if (root.has("photo") && root.get("photo").isJsonObject()) {
                  JsonObject p = root.getAsJsonObject("photo");
                  photo = p.has("file") ? p.get("file").getAsString() : "";
                  zoom = p.has("zoom") ? p.get("zoom").getAsFloat() : 1.0F;
                  centreX = p.has("x") ? p.get("x").getAsFloat() : 0.5F;
                  centreY = p.has("y") ? p.get("y").getAsFloat() : 0.5F;
                  framed = p.has("framed") && p.get("framed").getAsBoolean();
               }
            } catch (Exception var6) {
               RenderBridge.LOGGER.warn("Could not read {}, starting over", file, var6);
            }
         }
      }
   }

   static synchronized void save() {
      JsonObject root = new JsonObject();
      root.addProperty("welcome", welcome);
      JsonObject p = new JsonObject();
      p.addProperty("file", photo);
      p.addProperty("zoom", (double)Math.round(zoom * 1000.0F) / 1000.0);
      p.addProperty("x", (double)Math.round(centreX * 1000.0F) / 1000.0);
      p.addProperty("y", (double)Math.round(centreY * 1000.0F) / 1000.0);
      p.addProperty("framed", framed);
      root.add("photo", p);
      Path file = file();

      try {
         Files.createDirectories(file.getParent());
         Path temp = file.resolveSibling("identity.json.tmp");

         try (Writer writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            GSON.toJson(root, writer);
         }

         try {
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (JsonIOException | IOException var10) {
         RenderBridge.LOGGER.error("Could not save {}", file, var10);
      }
   }
}
