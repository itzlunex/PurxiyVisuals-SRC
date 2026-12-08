package dev.purxiy.loader.fabric;

import dev.purxiy.loader.api.HudCanvas;
import dev.purxiy.loader.api.WorldView;
import dev.purxiy.loader.runtime.FrameRouter;
import dev.purxiy.loader.runtime.LazyModules;
import dev.purxiy.loader.runtime.ModuleRuntime;
import dev.purxiy.loader.runtime.ModuleSource;
import dev.purxiy.loader.security.ModuleVerifier;
import java.time.Clock;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.slf4j.LoggerFactory;

public final class LoaderHost implements AutoCloseable {
   static LoaderHost active;
   final FrameRouter router = new FrameRouter();
   final ModuleRuntime runtime;
   final LazyModules modules;
   final Map<String, Double> metrics = new HashMap<>();
   private long lastFrame;
   private class_638 previousWorld;
   private long worldIdentity;

   public LoaderHost(ModuleVerifier verifier, ModuleSource source) {
      this.runtime = new ModuleRuntime(verifier, this.router, this.metrics::put);
      this.modules = new LazyModules(this.runtime, source, Clock.systemUTC(), ModuleCatalog::denied);
   }

   public static boolean moduleActive(String id) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Module state requires owner thread");
      } else {
         return active != null && active.runtime.isActive(id);
      }
   }

   public static double fov(double vanilla) {
      LoaderHost hooks = active;
      if (hooks == null) {
         return vanilla;
      } else {
         double factor = hooks.runtime.isActive("zoom") ? hooks.metrics.getOrDefault("zoom.factor", 1.0) : 1.0;
         return Math.toDegrees(2.0 * Math.atan(Math.tan(Math.toRadians(vanilla) * 0.5) / Math.max(1.0, Math.min(64.0, factor))));
      }
   }

   public static void frame() {
      LoaderHost hooks = active;
      if (hooks != null) {
         try {
            hooks.modules.pump();
            if (hooks.runtime.activeCount() == 0) {
               hooks.metrics.clear();
            }

            long now = System.nanoTime();
            hooks.router.frame(hooks.lastFrame == 0L ? 0.0 : Math.min(0.25, (double)(now - hooks.lastFrame) / 1.0E9));
            LoaderHost.t view = hooks.new t(class_310.method_1551().field_1687);

            try {
               hooks.router.world(view);
            } finally {
               view.level = null;
               view.valid = false;
            }

            hooks.lastFrame = now;
         } catch (LinkageError | AssertionError | Exception var8) {
            fault(hooks, var8);
         }
      }
   }

   public static long worldTime(class_638 level, long vanilla) {
      LoaderHost hooks = active;
      if (hooks != null && class_310.method_1551().method_18854()) {
         try {
            return hooks.router.worldTime(vanilla, level.method_8597().comp_642(), level.method_8597().comp_5219());
         } catch (LinkageError | AssertionError | Exception var5) {
            fault(hooks, var5);
            return vanilla;
         }
      } else {
         return vanilla;
      }
   }

   private static void refreshLighting(class_638 level) {
      if (level != null) {
         class_310 mc = class_310.method_1551();
         level.method_75728().method_76405();
         level.method_8533();
         class_4184 camera = mc.field_1773.method_19418();
         if (camera.method_19332()) {
            camera.method_75756().method_75686();
            camera.method_75756().method_75690(level, camera.method_71156());
         }

         mc.field_1773.method_22974().method_3314();
      }
   }

   public static void hud(class_332 graphics) {
      LoaderHost hooks = active;
      if (hooks != null) {
         LoaderHost.r canvas = new LoaderHost.r(graphics);

         try {
            dev.purxiy.loader.fabric.bridge.RenderBridge.borrowVanilla(graphics, () -> hooks.router.hud(canvas));
            dev.purxiy.hud.HudHUDAlreadyOwned.extract(graphics, class_310.method_1551().method_61966());
         } catch (LinkageError | AssertionError | Exception var7) {
            fault(hooks, var7);
         } finally {
            canvas.graphics = null;
         }
      }
   }

   public static void callbackFailed() {
      LoggerFactory.getLogger("PurxiyLoader").error("Module callback failed (ignored to keep host active).");
   }

   public static void callbackFailed(Throwable failure) {
      try {
         LoggerFactory.getLogger("PurxiyLoader").error("Module callback fault metadata: {}", dev.purxiy.loader.fabric.FabricUnknown.capture(failure));
      } catch (LinkageError | RuntimeException var3) {
         LoggerFactory.getLogger("PurxiyLoader").error("Module callback fault metadata unavailable");
      }
   }

   private static void fault(LoaderHost hooks, Throwable failure) {
      try {
         LoggerFactory.getLogger("PurxiyLoader").error("Module callback fault metadata: {}", dev.purxiy.loader.fabric.FabricUnknown.capture(failure));
      } catch (LinkageError | RuntimeException var3) {
         LoggerFactory.getLogger("PurxiyLoader").error("Module callback fault metadata unavailable");
      }
   }

   private static void fault(LoaderHost hooks) {
      try {
         hooks.close();
      } catch (LinkageError | AssertionError | Exception var2) {
      }

      ModuleCatalog.status = "Modules gestopt vanwege een fout. Herstart de client.";
      LoggerFactory.getLogger("PurxiyLoader").error("Module callback failed; module host stopped and hooks detached.");
   }

   @Override
   public void close() throws Exception {
      try {
         this.modules.close();
      } finally {
         this.metrics.clear();
         this.previousWorld = null;
         if (active == this) {
            active = null;
         }

         refreshLighting(class_310.method_1551().field_1687);
      }
   }

   private static final class r implements HudCanvas {
      private class_332 graphics;

      private r(class_332 value) {
         this.graphics = value;
      }

      private void check() {
         if (this.graphics == null || !class_310.method_1551().method_18854()) {
            throw new IllegalStateException("HUD canvas outside its frame");
         }
      }

      @Override
      public int width() {
         this.check();
         return this.graphics.method_51421();
      }

      @Override
      public int height() {
         this.check();
         return this.graphics.method_51443();
      }

      @Override
      public void fill(int left, int top, int right, int bottom, int argb) {
         this.check();
         this.graphics.method_25294(left, top, right, bottom, argb);
      }
   }

   private final class t implements WorldView {
      private class_638 level;
      private final long identity;
      private boolean valid = true;

      t(class_638 current) {
         this.level = current;
         if (current != LoaderHost.this.previousWorld) {
            LoaderHost.this.previousWorld = current;
            LoaderHost.this.worldIdentity++;
         }

         this.identity = LoaderHost.this.worldIdentity;
      }

      private void check() {
         if (!this.valid || !class_310.method_1551().method_18854()) {
            throw new IllegalStateException("World view outside its frame");
         }
      }

      @Override
      public boolean present() {
         this.check();
         return this.level != null;
      }

      @Override
      public long identity() {
         this.check();
         return this.identity;
      }

      @Override
      public boolean hasSkyLight() {
         this.check();
         return this.level != null && this.level.method_8597().comp_642();
      }

      @Override
      public boolean hasFixedTime() {
         this.check();
         return this.level != null && this.level.method_8597().comp_5219();
      }

      @Override
      public void refreshLighting() {
         this.check();
         LoaderHost.refreshLighting(this.level);
      }
   }
}
