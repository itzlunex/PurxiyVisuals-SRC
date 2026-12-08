package dev.purxiy.hud;

import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public final class HudHelper_Q {
   public static final float DEFAULT_FOCAL = 1.428148F;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Vector4f clip = new Vector4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float rightX = 1.0F;
   private static float rightZ;
   private static float focal = 1.428148F;
   private static float partialTick;
   private static long frame = -4611686018427387904L;

   private HudHelper_Q() {
   }

   public static void beginFrame(class_4184 camera, Matrix4fc view, Matrix4fc projection) {
      viewProj.set(projection).mul(view);
      focal = Math.abs(projection.m11());
      class_243 position = camera.method_71156();
      camX = position.field_1352;
      camY = position.field_1351;
      camZ = position.field_1350;
      Vector3fc left = camera.method_35689();
      float length = (float)Math.sqrt((double)(left.x() * left.x() + left.z() * left.z()));
      if (length > 1.0E-4F) {
         rightX = -left.x() / length;
         rightZ = -left.z() / length;
      }

      partialTick = camera.method_55437();
      frame = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
   }

   public static boolean fresh() {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().frame() - frame <= 1L;
   }

   public static boolean project(double x, double y, double z, float width, float height, float[] out) {
      clip.set((float)(x - camX), (float)(y - camY), (float)(z - camZ), 1.0F);
      viewProj.transform(clip);
      if (clip.w <= 0.05F) {
         return false;
      } else {
         out[0] = (clip.x / clip.w * 0.5F + 0.5F) * width;
         out[1] = (0.5F - clip.y / clip.w * 0.5F) * height;
         return true;
      }
   }

   public static float distance(double x, double y, double z) {
      double dx = x - camX;
      double dy = y - camY;
      double dz = z - camZ;
      return (float)Math.sqrt(dx * dx + dy * dy + dz * dz);
   }

   public static void across(double x, double z, float[] out) {
      float dx = (float)(x - camX);
      float dz = (float)(z - camZ);
      float length = (float)Math.sqrt((double)(dx * dx + dz * dz));
      if (length < 0.001F) {
         out[0] = rightX;
         out[1] = rightZ;
      } else {
         float ax = -dz / length;
         float az = dx / length;
         boolean flipped = ax * rightX + az * rightZ < 0.0F;
         out[0] = flipped ? -ax : ax;
         out[1] = flipped ? -az : az;
      }
   }

   public static float focal() {
      return focal;
   }

   public static float partialTick() {
      return partialTick;
   }
}
