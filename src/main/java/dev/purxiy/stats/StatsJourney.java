package dev.purxiy.stats;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;

public final class StatsJourney {
   private static final long EVERY = 180000L;
   private static final long BACK_OFF = 60000L;
   private static long nextAt;
   private static long lastUpload;
   private static boolean busy;
   private static boolean wanted;
   private static boolean inWorld;
   private static int ticks;

   private StatsJourney() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(StatsJourney::tick);
      ClientLifecycleEvents.CLIENT_STOPPING.register(StatsJourney::stopping);
   }

   static void soon() {
      nextAt = Math.min(nextAt, System.currentTimeMillis() + 5000L);
   }

   private static void tick(class_310 mc) {
      if (++ticks % 20 == 0) {
         long now = System.currentTimeMillis();
         boolean on = dev.purxiy.core.module.ModuleRegistry.PROFILE.sync.enabled();
         if (wanted != on) {
            wanted = on;
            nextAt = 0L;
         }

         if (inWorld && mc.field_1687 == null && now - lastUpload >= 15000L) {
            soon();
         }

         inWorld = mc.field_1687 != null;
         if (!busy) {
            if (!on) {
               if (dev.purxiy.core.prefs.PrefsProfileWebsite.profileShown() && now >= nextAt) {
                  forget(mc, now);
               }
            } else if (dev.purxiy.core.prefs.PrefsProfileWebsite.linked() && dev.purxiy.core.prefs.PrefsHelper_K.allows() && StatsLive.available() && !StatsLive.demo() && now >= nextAt) {
               send(mc, now);
            }
         }
      }
   }

   private static void send(class_310 mc, long now) {
      String token = token();
      if (token != null) {
         busy = true;
         nextAt = now + 180000L;
         lastUpload = now;
         upload(token).whenComplete((json, error) -> mc.execute(() -> {
               busy = false;
               if (error == null) {
                  dev.purxiy.core.prefs.PrefsProfileWebsite.profileShown(true);
               } else {
                  if (wanted) {
                     nextAt = System.currentTimeMillis() + 60000L;
                  }

                  RenderBridge.LOGGER.info("Profile: not shown on the website yet ({})", String.valueOf(dev.purxiy.config.ConfigUnknown.refusal(error)));
               }
            }));
      }
   }

   private static CompletableFuture<JsonObject> upload(String token) {
      JsonObject profile = StatsLive.data().save();
      profile.remove("journey");
      profile.remove("live");
      CompletableFuture<String> portrait = dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait() ? dev.purxiy.core.image.ImageLoader.websitePortrait() : CompletableFuture.completedFuture("");
      return portrait.<JsonObject, JsonObject>thenCombine(CompletableFuture.supplyAsync(dev.purxiy.core.prefs.PrefsProfileWebsite::machine), (photo, body) -> {
         if (photo != null) {
            if (photo.isEmpty()) {
               profile.add("portrait", JsonNull.INSTANCE);
            } else {
               profile.addProperty("portrait", photo);
            }
         }

         body.add("profile", profile);
         return (JsonObject)body;
      }).thenCompose(body -> dev.purxiy.config.ConfigUnknown.call("PUT", "/api/client/profile", body, token));
   }

   private static void stopping(class_310 mc) {
      if (!busy
         && dev.purxiy.core.module.ModuleRegistry.PROFILE.sync.enabled()
         && dev.purxiy.core.prefs.PrefsProfileWebsite.linked()
         && dev.purxiy.core.prefs.PrefsHelper_K.allows()
         && StatsLive.available()
         && !StatsLive.demo()
         && System.currentTimeMillis() - lastUpload >= 15000L) {
         String token = token();
         if (token != null) {
            try {
               upload(token).get(2L, TimeUnit.SECONDS);
               dev.purxiy.core.prefs.PrefsProfileWebsite.profileShown(true);
            } catch (InterruptedException var3) {
               Thread.currentThread().interrupt();
            } catch (ExecutionException | TimeoutException var4) {
               RenderBridge.LOGGER.debug("Profile: final update deferred until next start");
            }
         }
      }
   }

   private static void forget(class_310 mc, long now) {
      String token = token();
      if (token != null) {
         busy = true;
         nextAt = now + 60000L;
         dev.purxiy.config.ConfigUnknown.call("DELETE", "/api/client/profile", null, token).whenComplete((json, error) -> mc.execute(() -> {
               busy = false;
               if (error == null) {
                  dev.purxiy.core.prefs.PrefsProfileWebsite.profileShown(false);
                  nextAt = 0L;
               }
            }));
      }
   }

   private static String token() {
      try {
         return dev.purxiy.friends.FriendsFriends2.secret();
      } catch (IOException var1) {
         return null;
      }
   }
}
