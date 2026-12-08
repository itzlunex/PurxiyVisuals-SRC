package dev.purxiy.features.mount;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class MountHelper_QN {
   private static final MountHelper_K C = new MountHelper_K();
   private static final MountHelper_K M = new MountHelper_K();
   private static float[] O;
   private static long D;
   private static final Matrix4f T = new Matrix4f();
   private static boolean x;

   private MountHelper_QN() {
   }

   public static void render(WorldRenderContext var0, Matrix4f var1) {
      long var2 = 17984879999397L;
      long var4 = (var2 ^ 44329393677536L) >>> 8;
      int var6 = (int)((var2 ^ 44329393677536L) << 56 >>> 56);
      if (!MountPerformance.capturing()) {
         T.set(var1);
         x = true;
         MountVehicles.Inner_d var7 = MountSounds2.spec().screen();
         if (MountPipeline.cockpitActive() && var7 != null) {
            Matrix4f var8 = new Matrix4f(MountPipeline.modelView()).mul(var1).invert();
            Vector3f var9 = var8.transformPosition(new Vector3f());
            Vector3f var10 = var8.transformDirection(new Vector3f(0.0F, 0.0F, -1.0F)).normalize();
            O = o(var7, var4, (byte)var6, var9, var10);
            MountSpotify.hover(O);
         } else {
            O = null;
            MountSpotify.hover(null);
         }
      }
   }

   static Matrix4f bodyMatrix() {
      return T;
   }

   static boolean framed() {
      return x;
   }

   private static float[] o(MountVehicles.Inner_d var0, long var1, byte var3, Vector3f var4, Vector3f var5) {
      long var6 = var1 << 8 | (long)var3 << 56 >>> 56;
      Vector3f var9 = var0.normal();
      boolean var8 = false;
      float var10 = var5.dot(var9);
      if (Math.abs(var10) < 1.0E-5F) {
         return null;
      } else {
         Vector3f var11 = var0.topLeft();
         float var12 = new Vector3f(var11).sub(var4).dot(var9) / var10;
         float var10000 = var12;
         if (!var8) {
            if (var12 <= 0.0F) {
               return null;
            }

            var10000 = var12;
         }

         if (!(var10000 > 2.5F)) {
            float var14;
            float var15;
            label60: {
               Vector3f var13 = new Vector3f(var4).add(new Vector3f(var5).mul(var12)).sub(var11);
               var14 = var13.dot(var0.right()) / var0.width();
               var15 = var13.dot(var0.down()) / var0.height();
               var10000 = var14;
               float var10001 = 0.0F;
               if (!var8) {
                  if (!(var14 >= 0.0F)) {
                     return null;
                  }

                  var10000 = var14;
                  if (var8) {
                     break label60;
                  }

                  var10001 = 1.0F;
               }

               if (!(var10000 <= var10001)) {
                  return null;
               }

               var10000 = var15;
            }

            float var19 = 0.0F;
            if (!var8) {
               if (!(var10000 >= 0.0F)) {
                  return null;
               }

               var10000 = var15;
               var19 = 1.0F;
            }

            float var20;
            int var17 = (var20 = var10000 - var19) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
            if (!var8) {
               if (var17 > 0) {
                  return null;
               }

               var17 = 2;
            }

            float[] var18 = new float[var17];
            var18[0] = var14;
            var18[1] = var15;
            return var18;
         } else {
            return null;
         }
      }
   }

   public static void keyState(class_304 var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2 != null && var2.field_1690 != null) {
         MountHelper_K var3 = var0 == var2.field_1690.field_1886 ? C : (var0 == var2.field_1690.field_1904 ? M : null);
         if (var3 != null) {
            var3.key(var1);
            if (!MountPipeline.cockpitActive() || !MountSounds2.controlsAvailable(var2)) {
               var3.discard();
            }
         }
      }
   }

   public static boolean aimedAtScreen() {
      return O != null && MountPipeline.cockpitActive() && MountSounds2.controlsAvailable(class_310.method_1551());
   }

   public static float[] hoverUv() {
      return aimedAtScreen() ? (float[])O.clone() : null;
   }

   public static long touches() {
      return D;
   }

   public static boolean attack() {
      long var0 = 120811201947229L;
      long var2 = var0 ^ 35604531615367L;
      return l(var2, C);
   }

   public static boolean use() {
      long var0 = 122127233873639L;
      long var2 = var0 ^ 38017604978237L;
      return l(var2, M);
   }

   public static boolean blockAttackHold() {
      long var0 = 50967759596628L;
      int var2 = (int)((var0 ^ 103555023541796L) >>> 56);
      long var3 = (var0 ^ 103555023541796L) << 8 >>> 8;
      if (!aimedAtScreen()) {
         return false;
      } else {
         B((byte)var2, var3);
         return true;
      }
   }

   private static boolean l(long var0, MountHelper_K var2) {
      int var3 = (int)((var0 ^ 68123766246058L) >>> 56);
      long var4 = (var0 ^ 68123766246058L) << 8 >>> 8;
      boolean var7 = var2.take();
      boolean var6 = false;
      boolean var10000 = aimedAtScreen();
      if (!var6) {
         if (!var10000) {
            return false;
         }

         var10000 = var7;
      }

      if (!var6) {
         if (var10000) {
            MountSpotify.click(O[0], O[1]);
            D++;
         }

         B((byte)var3, var4);
         var10000 = true;
      }

      return var10000;
   }

   private static void B(byte var0, long var1) {
      class_636 var6 = class_310.method_1551().field_1761;
      boolean var5 = false;
      class_636 var10000 = var6;
      if (!var5) {
         if (var6 == null) {
            return;
         }

         var10000 = var6;
      }

      if (!var5) {
         if (!var10000.method_2923()) {
            return;
         }

         var10000 = var6;
      }

      var10000.method_2925();
   }

   static void tick(class_310 var0) {
      if (!MountPipeline.cockpitActive()) {
         O = null;
      }

      if (!MountSounds2.controlsAvailable(var0) || !MountPipeline.cockpitActive() || var0.field_1724 == null || var0.field_1724.method_6115()) {
         C.discard();
         M.discard();
      }
   }

   static void closeOwned() {
      O = null;
      x = false;
      C.discard();
      M.discard();
   }
}
