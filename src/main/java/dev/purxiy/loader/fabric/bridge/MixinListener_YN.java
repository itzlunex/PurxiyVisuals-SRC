package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;

public final class MixinListener_YN {
   private static final MixinListener_Y1.x<MixinListener_YN.w> controllers = MixinListener_Y1.x.create();

   private MixinListener_YN() {
   }

   public static AutoCloseable install(MixinListener_YN.w handler) {
      return controllers.subscribe(0, handler);
   }

   public static void resetAll() {
      controllers.invoke(handler -> {
         handler.reset();
         return null;
      }, null);
   }

   public static boolean active() {
      boolean[] found = new boolean[]{false};
      return controllers.invoke(handler -> found[0] |= handler.active(), false);
   }

   public static float fov(float original) {
      float[] value = new float[]{original};
      return controllers.invoke(handler -> {
         if (handler.active()) {
            value[0] = handler.fov(value[0]);
         }

         return value[0];
      }, original);
   }

   public static boolean hides(class_1297 entity) {
      boolean[] found = new boolean[]{false};
      return controllers.invoke(handler -> found[0] |= handler.hides(entity), false);
   }

   public static boolean place(class_4184 camera, class_1937 level, class_1297 entity, float delta, double[] at, float[] rotation) {
      boolean[] found = new boolean[]{false};
      return controllers.invoke(handler -> {
         if (!handler.active()) {
            return found[0];
         } else if (found[0]) {
            throw new IllegalStateException("Two preview cameras acquired one frame");
         } else {
            found[0] = handler.place(camera, level, entity, delta, at, rotation);
            return found[0];
         }
      }, false);
   }

   public static void pose(class_11890 avatar, class_10055 state) {
      controllers.invoke(handler -> {
         handler.pose(avatar, state);
         return null;
      }, null);
   }

   public interface w {
      boolean active();

      float fov(float var1);

      boolean hides(class_1297 var1);

      boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6);

      void pose(class_11890 var1, class_10055 var2);

      void reset();
   }
}
