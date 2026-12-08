package dev.purxiy.loader.fabric.bridge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.joml.Vector3fc;

public final class MixinListener_Y2 {
   private static List<MixinListener_Y2.f> controllers = List.of();
   private static long sequence;
   private static int depth;

   private MixinListener_Y2() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Camera owner thread");
      }
   }

   public static int subscribers() {
      owner();
      return controllers.size();
   }

   public static AutoCloseable install(MixinListener_Y2.u controller) {
      owner();
      if (depth == 0 && controllers.size() < 8) {
         long identity = ++sequence;
         ArrayList<MixinListener_Y2.f> next = new ArrayList<>(controllers);
         next.add(new MixinListener_Y2.f(identity, Objects.requireNonNull(controller)));
         controllers = List.copyOf(next);
         return () -> {
            owner();
            if (depth != 0) {
               throw new IllegalStateException("Camera mutation during dispatch");
            } else {
               controllers = controllers.stream().filter(entry -> entry.identity() != identity).toList();
            }
         };
      } else {
         throw new IllegalStateException("Camera mutation or capacity");
      }
   }

   private static <T> T dispatch(Supplier<T> call, T fallback) {
      owner();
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

   public static boolean turn(double yaw, double pitch) {
      return dispatch(() -> {
         for (MixinListener_Y2.f entry : controllers) {
            if (entry.controller().turn(yaw, pitch)) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static MixinListener_Y2.k position(class_1937 level, class_1297 entity, class_243 pivot, class_243 home, float yaw, float pitch, Vector3fc forwards) {
      return dispatch(
         () -> {
            MixinListener_Y2.k chosen = null;

            for (MixinListener_Y2.f entry : controllers) {
               MixinListener_Y2.k value = entry.controller().position(level, entity, pivot, home, yaw, pitch, forwards);
               if (value != null) {
                  if (!Float.isFinite(value.yaw())
                     || !Float.isFinite(value.pitch())
                     || value.position() == null
                     || !Double.isFinite(value.position().field_1352)
                     || !Double.isFinite(value.position().field_1351)
                     || !Double.isFinite(value.position().field_1350)) {
                     throw new IllegalStateException("Invalid camera output");
                  }

                  if (chosen != null) {
                     throw new IllegalStateException("Two camera controllers acquired one frame");
                  }

                  chosen = value;
               }
            }

            return chosen;
         },
         null
      );
   }

   public static boolean inHead() {
      return dispatch(() -> controllers.stream().anyMatch(entry -> entry.controller().inHead()), false);
   }

   public static boolean passesWalls() {
      return dispatch(() -> controllers.stream().anyMatch(entry -> entry.controller().passesWalls()), false);
   }

   public static boolean active() {
      return dispatch(() -> controllers.stream().anyMatch(entry -> entry.controller().active()), false);
   }

   public static float handsDown() {
      return dispatch(() -> {
         float value = 0.0F;

         for (MixinListener_Y2.f entry : controllers) {
            if (entry.controller().active()) {
               value = Math.max(value, entry.controller().handsDown());
            }
         }

         if (Float.isFinite(value) && !(value < 0.0F) && !(value > 1.0F)) {
            return value;
         } else {
            throw new IllegalStateException("Invalid camera hand blend");
         }
      }, 0.0F);
   }

   private static record f(long identity, MixinListener_Y2.u controller) {
   }

   public static record k(float yaw, float pitch, class_243 position, boolean hideBody) {
   }

   public interface u {
      boolean active();

      boolean turn(double var1, double var3);

      MixinListener_Y2.k position(class_1937 var1, class_1297 var2, class_243 var3, class_243 var4, float var5, float var6, Vector3fc var7);

      boolean inHead();

      boolean passesWalls();

      float handsDown();
   }
}
