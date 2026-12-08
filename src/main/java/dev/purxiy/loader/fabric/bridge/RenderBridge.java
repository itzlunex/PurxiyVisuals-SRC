package dev.purxiy.loader.fabric.bridge;

import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.time.Duration;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RenderBridge {
   public static final String MOD_ID = "purxiy";
   public static final Logger LOGGER = LoggerFactory.getLogger("PurxiyGraphics");
   private static int accent = -4944641;
   private static int logo = -4944641;
   private static final Set<String> users = new HashSet<>();
   private static class_332 vanilla;
   private static boolean frameOpen;
   private static float globalMotion = 1.0F;
   private static boolean reducedMotion;
   private static final float[] motionChannels = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F};
   private static long motionGeneration;
   private static boolean motionLeased;
   private static final RenderBridge.h DEFAULT_INTERFACE = new RenderBridge.h(-4944641, -4944641, "Auto", 1.0F, true, 0.45F, true, false);
   private static final RenderBridge.i DEFAULT_HUD = new RenderBridge.i(1.0F, true, true, true, true);
   private static RenderBridge.h interfaceLook = DEFAULT_INTERFACE;
   private static RenderBridge.i hudLook = DEFAULT_HUD;

   private RenderBridge() {
   }

   public static class_2960 id(String path) {
      return class_2960.method_60655("purxiy", path);
   }

   public static Supplier<String> label(Supplier<String> source) {
      String text = Objects.requireNonNull(source.get());
      return () -> text;
   }

   public static Thread visualWorker(Runnable task, String name) {
      Thread thread = AccessController.doPrivileged((PrivilegedAction<Thread>)(() -> new Thread(null, task, name, 0L, false)));
      thread.setContextClassLoader(RenderBridge.class.getClassLoader());
      thread.setDaemon(true);
      return thread;
   }

   public static ExecutorService visualExecutor(String name) {
      return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>(), task -> visualWorker(task, name));
   }

   public static HttpClient visualHttpClient(Executor executor) {
      return AccessController.doPrivileged(
         (PrivilegedAction<HttpClient>)(() -> HttpClient.newBuilder()
               .executor(executor)
               .connectTimeout(Duration.ofSeconds(3L))
               .followRedirects(Redirect.NORMAL)
               .build())
      );
   }

   public static int accent() {
      return accent;
   }

   public static int logo() {
      return logo;
   }

   public static void colors(int accentColor, int logoColor) {
      accent = accentColor | 0xFF000000;
      logo = logoColor | 0xFF000000;
   }

   public static RenderBridge.h interfaceLook() {
      return interfaceLook;
   }

   public static RenderBridge.i hudLook() {
      return hudLook;
   }

   public static AutoCloseable leaseInterface(int accent, int logo, String language, float scale, boolean blur, float dim, boolean stars, boolean pause) {
      checkThread();
      if (interfaceLook != DEFAULT_INTERFACE) {
         throw new IllegalStateException("Interface settings already owned");
      } else if (Float.isFinite(scale) && !(scale < 0.8F) && !(scale > 1.25F) && Float.isFinite(dim) && !(dim < 0.2F) && !(dim > 0.85F)) {
         RenderBridge.h owner = new RenderBridge.h(accent, logo, language, scale, blur, dim, stars, pause);
         interfaceLook = owner;
         colors(accent, logo);
         dev.purxiy.core.i18n.I18n.bind(() -> interfaceLook.language());
         return () -> {
            checkThread();
            if (interfaceLook == owner) {
               interfaceLook = DEFAULT_INTERFACE;
               colors(DEFAULT_INTERFACE.accent(), DEFAULT_INTERFACE.logo());
            }
         };
      } else {
         throw new IllegalArgumentException("Interface settings out of range");
      }
   }

   public static AutoCloseable leaseHud(float scale, boolean glass, boolean noOverlap, boolean chatEditor, boolean snap) {
      checkThread();
      if (hudLook != DEFAULT_HUD) {
         throw new IllegalStateException("HUD settings already owned");
      } else if (Float.isFinite(scale) && !(scale < 0.75F) && !(scale > 1.5F)) {
         RenderBridge.i owner = new RenderBridge.i(scale, glass, noOverlap, chatEditor, snap);
         hudLook = owner;
         return () -> {
            checkThread();
            if (hudLook == owner) {
               hudLook = DEFAULT_HUD;
            }
         };
      } else {
         throw new IllegalArgumentException("HUD scale out of range");
      }
   }

   public static boolean reducedMotion() {
      return reducedMotion;
   }

   public static float motion(String channel) {
      int index = switch (channel) {
         case "MENU" -> 0;
         case "ORBIT" -> 1;
         case "HOVER" -> 2;
         case "TOGGLE" -> 3;
         case "PANEL" -> 4;
         case "CASCADE" -> 5;
         default -> throw new IllegalArgumentException("Motion channel");
      };
      return globalMotion * motionChannels[index] * (reducedMotion && index != 2 ? 1.35F : 1.0F);
   }

   public static void motionPreferences(float global, boolean reduced, float... channels) {
      checkThread();
      if (channels.length == motionChannels.length && Float.isFinite(global) && !(global < 0.05F) && !(global > 20.0F)) {
         for (float value : channels) {
            if (!Float.isFinite(value) || value < 0.05F || value > 20.0F) {
               throw new IllegalArgumentException("Motion preference");
            }
         }

         globalMotion = global;
         reducedMotion = reduced;
         System.arraycopy(channels, 0, motionChannels, 0, channels.length);
      } else {
         throw new IllegalArgumentException("Motion preferences");
      }
   }

   public static AutoCloseable leaseMotion(float global, boolean reduced, float... channels) {
      checkThread();
      if (motionLeased) {
         throw new IllegalStateException("Motion preferences already have an owner");
      } else {
         float previousGlobal = globalMotion;
         boolean previousReduced = reducedMotion;
         float[] previousChannels = (float[])motionChannels.clone();
         motionPreferences(global, reduced, channels);
         motionLeased = true;
         long generation = ++motionGeneration;
         return () -> {
            checkThread();
            if (generation == motionGeneration) {
               motionPreferences(previousGlobal, previousReduced, previousChannels);
               motionLeased = false;
               motionGeneration++;
            }
         };
      }
   }

   public static AutoCloseable acquire(String id) {
      checkThread();
      if (!users.add(id)) {
         throw new IllegalStateException("HUD renderer already acquired for module");
      } else {
         try {
            dev.purxiy.gfx.font.FontInterRegular.load();
         } catch (LinkageError | RuntimeException var2) {
            users.remove(id);
            throw var2;
         }

         return () -> {
            checkThread();
            users.remove(id);
         };
      }
   }

   public static void beginFrame() {
      dev.purxiy.hud.HudHelper_P.syncScreen();
      frameOpen = !users.isEmpty();
      if (frameOpen) {
         dev.purxiy.gfx.GfxPurxiyHUD.get().setUserScale(interfaceLook.scale());
         dev.purxiy.gfx.GfxPurxiyHUD.get().setHudScale(hudLook.scale());
         dev.purxiy.gfx.GfxPurxiyHUD.get().beginFrame();
         dev.purxiy.hud.HudHelper_C.frame(dev.purxiy.gfx.GfxPurxiyHUD.get().delta());
      }
   }

   public static void flushHud() {
      if (frameOpen) {
         dev.purxiy.gfx.GfxPurxiyHUD.get().flushMenu();
         dev.purxiy.gfx.GfxPurxiyHUD.get().flushHud();
      }
   }

   public static void endFrame() {
      try {
         if (frameOpen) {
            dev.purxiy.gfx.GfxPurxiyHUD.get().endFrame();
         }
      } finally {
         frameOpen = false;
         MixinListener_Y1.frameEnded();
      }
   }

   public static void borrowVanilla(class_332 graphics, Runnable draw) {
      checkThread();
      if (vanilla != null) {
         throw new IllegalStateException("Nested HUD drawing");
      } else {
         vanilla = graphics;

         try {
            draw.run();
         } finally {
            vanilla = null;
         }
      }
   }

   public static class_332 vanilla() {
      checkThread();
      if (vanilla == null) {
         throw new IllegalStateException("Vanilla HUD outside its callback");
      } else {
         return vanilla;
      }
   }

   public static boolean drawing() {
      return frameOpen;
   }

   private static void checkThread() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Graphics owner thread required");
      }
   }

   public static record h(int accent, int logo, String language, float scale, boolean blur, float dim, boolean stars, boolean pause) {
   }

   public static record i(float scale, boolean glass, boolean noOverlap, boolean chatEditor, boolean snap) {
   }
}
