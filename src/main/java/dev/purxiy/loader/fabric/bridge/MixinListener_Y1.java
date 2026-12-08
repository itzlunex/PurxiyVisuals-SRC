package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import net.minecraft.class_12074;
import net.minecraft.class_12076;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_8110;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class MixinListener_Y1 {
   public static final MixinListener_Y1.x<MixinListener_Y1.j> SKY = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.h> PARTICLES = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.w> VIEW = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Consumer<Boolean>> DEPTH = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Runnable> AFTER_WORLD = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.m> HAND_MASK = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.k> LAND = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.p> BLAST = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Consumer<class_1297>> STEP = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Consumer<class_1309>> JUMP = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<ToDoubleFunction<Object>> BODY_HEIGHT = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.i> OUTLINE = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.d> DAMAGE = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.q> ENTITY_EVENT = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<MixinListener_Y1.e> BLOCK_BOUNDS = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Runnable> HAND_COMPOSITE = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Consumer<class_1297>> ENTITY_LOAD = new MixinListener_Y1.x<>();
   public static final MixinListener_Y1.x<Runnable> FRAME_END = new MixinListener_Y1.x<>();
   private static final List<MixinListener_Y1.x<?>> channels = new ArrayList<>(
      List.of(
         SKY,
         PARTICLES,
         VIEW,
         DEPTH,
         AFTER_WORLD,
         HAND_MASK,
         LAND,
         BLAST,
         STEP,
         JUMP,
         BODY_HEIGHT,
         OUTLINE,
         DAMAGE,
         ENTITY_EVENT,
         BLOCK_BOUNDS,
         HAND_COMPOSITE,
         ENTITY_LOAD,
         FRAME_END
      )
   );
   private static int depth;
   private static long sequence;

   private MixinListener_Y1() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Visual hooks require owner thread");
      }
   }

   private static <T> T dispatch(Supplier<T> call, T fallback) {
      if (!class_310.method_1551().method_18854()) {
         return fallback;
      }
      depth++;

      Object var3;
      try {
         return call.get();
      } catch (LinkageError | AssertionError | Exception var7) {
         if (depth > 1) {
            throw var7;
         }

         depth--;
         dev.purxiy.loader.fabric.LoaderHost.callbackFailed(var7);
         depth++;
         var3 = fallback;
      } finally {
         depth--;
      }

      return (T)var3;
   }

   public static int subscribers() {
      owner();
      return channels.stream().mapToInt(channel -> channel.rows.size()).sum();
   }

   public static void extract(class_638 level, class_12076 state) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            row.listener().extract(level, state);
         }

         return null;
      }, null);
   }

   public static void projection(Matrix4f matrix) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            row.listener().projection(matrix);
         }

         return null;
      }, null);
   }

   public static void steady(Matrix4f projection, Matrix4f pose) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            row.listener().steady(projection, pose);
         }

         return null;
      }, null);
   }

   public static boolean replaceSky() {
      return dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            if (row.listener().replace()) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static void skyOverlay() {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            row.listener().overlay();
         }

         return null;
      }, null);
   }

   public static boolean hideClouds() {
      return dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            if (row.listener().cloudsHidden()) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static int fogColor(class_638 level, int original) {
      return dispatch(() -> {
         int color = original;

         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            color = row.listener().fog(level, color);
         }

         return color;
      }, original);
   }

   public static int cloudColor(int original) {
      return dispatch(() -> {
         int color = original;

         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            color = row.listener().clouds(color);
         }

         return color;
      }, original);
   }

   public static float skyPresence() {
      return dispatch(() -> {
         float value = 0.0F;

         for (MixinListener_Y1.f<MixinListener_Y1.j> row : SKY.rows) {
            value = Math.max(value, row.listener().presence());
         }

         if (Float.isFinite(value) && !(value < 0.0F) && !(value > 1.0F)) {
            return value;
         } else {
            throw new IllegalStateException("Invalid sky presence");
         }
      }, 0.0F);
   }

   public static void particles(class_9909 graph, class_9960 targets, GpuBufferSlice fog) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.h> row : PARTICLES.rows) {
            row.listener().render(graph, targets, fog);
         }

         return null;
      }, null);
   }

   public static void view(class_4184 camera, Matrix4fc view, Matrix4fc projection, GpuBufferSlice fog) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.w> row : VIEW.rows) {
            row.listener().frame(camera, view, projection, fog);
         }

         return null;
      }, null);
   }

   public static void keepDepth(boolean opaque) {
      dispatch(() -> {
         for (MixinListener_Y1.f<Consumer<Boolean>> row : DEPTH.rows) {
            row.listener().accept(opaque);
         }

         return null;
      }, null);
   }

   public static void afterWorld() {
      dispatch(() -> {
         for (MixinListener_Y1.f<Runnable> row : AFTER_WORLD.rows) {
            row.listener().run();
         }

         return null;
      }, null);
   }

   public static void wantHandMask() {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.m> row : HAND_MASK.rows) {
            row.listener().want();
         }

         return null;
      }, null);
   }

   public static GpuTextureView handMask() {
      return dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.m> row : HAND_MASK.rows) {
            GpuTextureView result = row.listener().draw();
            if (result != null) {
               return result;
            }
         }

         return null;
      }, null);
   }

   public static void land(class_1297 entity, double distance) {
      if (class_310.method_1551().method_18854()) {
         dispatch(() -> {
            for (MixinListener_Y1.f<MixinListener_Y1.k> row : LAND.rows) {
               row.listener().land(entity, distance);
            }

            return null;
         }, null);
      }
   }

   public static void step(class_1297 entity) {
      if (class_310.method_1551().method_18854()) {
         dispatch(() -> {
            for (MixinListener_Y1.f<Consumer<class_1297>> row : STEP.rows) {
               row.listener().accept(entity);
            }

            return null;
         }, null);
      }
   }

   public static void jump(class_1309 entity) {
      if (class_310.method_1551().method_18854()) {
         dispatch(() -> {
            for (MixinListener_Y1.f<Consumer<class_1309>> row : JUMP.rows) {
               row.listener().accept(entity);
            }

            return null;
         }, null);
      }
   }

   public static void blast(class_243 center, float radius) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.p> row : BLAST.rows) {
            row.listener().blast(center, radius);
         }

         return null;
      }, null);
   }

   public static float bodyHeight(Object entity) {
      return dispatch(() -> {
         double scale = 1.0;

         for (MixinListener_Y1.f<ToDoubleFunction<Object>> row : BODY_HEIGHT.rows) {
            scale *= row.listener().applyAsDouble(entity);
         }

         if (Double.isFinite(scale) && !(scale <= 0.0) && !(scale > 100.0)) {
            return (float)scale;
         } else {
            throw new IllegalStateException("Invalid body scale");
         }
      }, 1.0F);
   }

   public static void extractOutline(class_12074 state) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            row.listener().extract(state);
         }

         return null;
      }, null);
   }

   public static boolean renderOutline(boolean translucent, class_243 camera) {
      return dispatch(() -> {
         boolean replaced = false;

         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            replaced |= row.listener().render(translucent, camera);
         }

         return replaced;
      }, false);
   }

   public static void beforeBreak(class_2338 pos) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            row.listener().beforeBreak(pos);
         }

         return null;
      }, null);
   }

   public static void afterBreak(class_2338 pos, boolean broken) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            row.listener().afterBreak(pos, broken);
         }

         return null;
      }, null);
   }

   public static void beforeUse(class_3965 hit) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            row.listener().beforeUse(hit);
         }

         return null;
      }, null);
   }

   public static void afterUse(class_3965 hit, class_1269 result) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.i> row : OUTLINE.rows) {
            row.listener().afterUse(hit, result);
         }

         return null;
      }, null);
   }

   public static void damage(class_1297 victim, class_6880<class_8110> type, int cause, int direct, Optional<class_243> source) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.d> row : DAMAGE.rows) {
            row.listener().damage(victim, type, cause, direct, source);
         }

         return null;
      }, null);
   }

   public static void entityEvent(class_1297 entity, byte event) {
      dispatch(() -> {
         for (MixinListener_Y1.f<MixinListener_Y1.q> row : ENTITY_EVENT.rows) {
            row.listener().event(entity, event);
         }

         return null;
      }, null);
   }

   public static boolean blockBounds(class_2338 pos, double[] bounds) {
      return dispatch(() -> {
         boolean followed = false;

         for (MixinListener_Y1.f<MixinListener_Y1.e> row : BLOCK_BOUNDS.rows) {
            followed |= row.listener().follow(pos, bounds);
         }

         return followed;
      }, false);
   }

   public static void handComposite() {
      dispatch(() -> {
         for (MixinListener_Y1.f<Runnable> row : HAND_COMPOSITE.rows) {
            row.listener().run();
         }

         return null;
      }, null);
   }

   public static void entityLoaded(class_1297 entity) {
      dispatch(() -> {
         for (MixinListener_Y1.f<Consumer<class_1297>> row : ENTITY_LOAD.rows) {
            row.listener().accept(entity);
         }

         return null;
      }, null);
   }

   public static void frameEnded() {
      dispatch(() -> {
         for (MixinListener_Y1.f<Runnable> row : FRAME_END.rows) {
            row.listener().run();
         }

         return null;
      }, null);
   }

   @FunctionalInterface
   public interface d {
      void damage(class_1297 var1, class_6880<class_8110> var2, int var3, int var4, Optional<class_243> var5);
   }

   @FunctionalInterface
   public interface e {
      boolean follow(class_2338 var1, double[] var2);
   }

   private static record f<T>(long identity, int priority, T listener) {
   }

   @FunctionalInterface
   public interface h {
      void render(class_9909 var1, class_9960 var2, GpuBufferSlice var3);
   }

   public interface i {
      void extract(class_12074 var1);

      boolean render(boolean var1, class_243 var2);

      void beforeBreak(class_2338 var1);

      void afterBreak(class_2338 var1, boolean var2);

      void beforeUse(class_3965 var1);

      void afterUse(class_3965 var1, class_1269 var2);
   }

   public interface j {
      void extract(class_638 var1, class_12076 var2);

      void projection(Matrix4f var1);

      void steady(Matrix4f var1, Matrix4f var2);

      boolean replace();

      void overlay();

      boolean cloudsHidden();

      int fog(class_638 var1, int var2);

      int clouds(int var1);

      float presence();
   }

   @FunctionalInterface
   public interface k {
      void land(class_1297 var1, double var2);
   }

   public interface m {
      void want();

      GpuTextureView draw();
   }

   @FunctionalInterface
   public interface p {
      void blast(class_243 var1, float var2);
   }

   @FunctionalInterface
   public interface q {
      void event(class_1297 var1, byte var2);
   }

   @FunctionalInterface
   public interface w {
      void frame(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);
   }

   public static final class x<T> {
      private volatile List<MixinListener_Y1.f<T>> rows = List.of();
      private final ReentrantReadWriteLock readOnlyLock = new ReentrantReadWriteLock();

      private x() {
      }

      public static <T> MixinListener_Y1.x<T> create() {
         MixinListener_Y1.x<T> channel = new MixinListener_Y1.x<>();
         MixinListener_Y1.channels.add(channel);
         return channel;
      }

      public int subscribers() {
         MixinListener_Y1.owner();
         return this.rows.size();
      }

      public <R> R invoke(Function<T, R> call, R fallback) {
         return MixinListener_Y1.dispatch(() -> {
            R result = fallback;

            for (MixinListener_Y1.f<T> row : this.rows) {
               result = call.apply(row.listener());
            }

            return result;
         }, fallback);
      }

      public <R> R invokeReadOnly(Function<T, R> call, R fallback) {
         ReadLock lock = this.readOnlyLock.readLock();
         lock.lock();

         Object var12;
         try {
            R result = fallback;

            for (MixinListener_Y1.f<T> row : this.rows) {
               result = call.apply(row.listener());
            }

            var12 = result;
         } catch (LinkageError | AssertionError | Exception var10) {
            return fallback;
         } finally {
            lock.unlock();
         }

         return (R)var12;
      }

      public AutoCloseable subscribe(int priority, T listener) {
         MixinListener_Y1.owner();
         if (MixinListener_Y1.depth != 0) {
            throw new IllegalStateException("Visual hook mutation during dispatch");
         } else if (this.rows.size() >= 128) {
            throw new IllegalStateException("Visual hook limit");
         } else {
            WriteLock write = this.readOnlyLock.writeLock();
            write.lock();

            AutoCloseable var7;
            try {
               long identity = ++MixinListener_Y1.sequence;
               ArrayList<MixinListener_Y1.f<T>> next = new ArrayList<>(this.rows);
               next.add(new MixinListener_Y1.f<>(identity, priority, Objects.requireNonNull(listener)));
               next.sort(Comparator.<MixinListener_Y1.f<T>>comparingInt(MixinListener_Y1.f::priority).thenComparingLong(MixinListener_Y1.f::identity));
               this.rows = List.copyOf(next);
               var7 = () -> {
                  MixinListener_Y1.owner();
                  if (MixinListener_Y1.depth != 0) {
                     throw new IllegalStateException("Visual hook mutation during dispatch");
                  } else {
                     WriteLock exclusive = this.readOnlyLock.writeLock();
                     exclusive.lock();

                     try {
                        this.rows = this.rows.stream().filter(row -> row.identity() != identity).toList();
                     } finally {
                        exclusive.unlock();
                     }
                  }
               };
            } finally {
               write.unlock();
            }

            return var7;
         }
      }
   }
}
