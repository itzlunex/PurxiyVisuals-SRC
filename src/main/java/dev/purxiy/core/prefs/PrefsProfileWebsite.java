package dev.purxiy.core.prefs;

import com.google.gson.JsonObject;
import dev.purxiy.loader.fabric.FabricInterface;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_156;

public final class PrefsProfileWebsite {
   private static boolean profileShown;
   private static boolean profileLoaded;

   private PrefsProfileWebsite() {
   }

   public static boolean linked() {
      return FabricInterface.authorized();
   }

   public static PrefsProfileWebsite.t link() {
      return null;
   }

   public static void reopenLink() {
      openSite("/dashboard/account");
   }

   public static void startLink() {
      openSite("/dashboard/account");
   }

   public static void cancelLink() {
   }

   private static Path profileFile() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy/loader/profile-website.json");
   }

   public static synchronized boolean profileShown() {
      if (!profileLoaded) {
         profileLoaded = true;
         Path file = profileFile();
         if (Files.exists(file)) {
            profileShown = true;

            try (InputStream input = Files.newInputStream(file)) {
               byte[] bytes = input.readNBytes(17);
               String value = new String(bytes, StandardCharsets.UTF_8).trim();
               if (bytes.length > 16 || !value.equals("true") && !value.equals("false")) {
                  throw new IOException("Invalid profile sync marker");
               }

               profileShown = Boolean.parseBoolean(value);
            } catch (IOException var6) {
               RenderBridge.LOGGER.warn("Could not read website profile marker; pending opt-out will be retried", var6);
            }
         }
      }

      return profileShown;
   }

   public static synchronized void profileShown(boolean value) {
      if (profileShown() != value) {
         profileShown = value;
         Path file = profileFile();
         Path temporary = null;

         try {
            Files.createDirectories(file.getParent());
            temporary = Files.createTempFile(file.getParent(), "profile-website-", ".tmp");
            Files.writeString(temporary, Boolean.toString(value) + "\n", StandardCharsets.UTF_8);

            try {
               Files.move(temporary, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var13) {
               Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var14) {
            RenderBridge.LOGGER.warn("Could not save website profile marker", var14);
         } finally {
            if (temporary != null) {
               try {
                  Files.deleteIfExists(temporary);
               } catch (IOException var12) {
               }
            }
         }
      }
   }

   public static JsonObject machine() {
      return FabricInterface.machine();
   }

   public static void openSite(String path) {
      if (path.startsWith("/") && !path.startsWith("//")) {
         class_156.method_668().method_673(FabricInterface.origin().resolve(path));
      } else {
         throw new IllegalArgumentException("Website path");
      }
   }

   public static record t(String code, long expiresAt) {
   }
}
