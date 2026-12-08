package dev.purxiy.features.halo;

import net.minecraft.class_10055;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_591;
import net.minecraft.class_9334;

final class HaloHelper_K {
   static final int X;
   private static final float J = 0.5F;
   private static final float Y = 1.0F;
   static int v;

   private HaloHelper_K() {
   }

   static void bounds(class_591 var0, class_10055 var1, float[] var2) {
      long var3 = 97881500983965L;
      long var5 = var3 ^ 5134965156440L;
      long var7 = var3 ^ 77358849032757L;
      M(var2, -4.0F, -8.0F, -4.0F, 4.0F, 0.0F, 4.0F);
      var2[6] = 4.0F;
      byte var9 = 0;
      float[] var10 = dev.purxiy.loader.fabric.bridge.MixinListener_P.bounds(var0.field_3398);
      if (var10 != null && var10 != null) {
         M(var2, var10[0], var10[1], var10[2], var10[3], var10[4], var10[5]);
         var2[6] = var10[7];
         var9 |= 1;
      }

      if (var0.field_3394.field_3665) {
         float[] var11 = dev.purxiy.loader.fabric.bridge.MixinListener_P.bounds(var0.field_3394);
         if (var11 != null) {
            if (var11 != null) {
               k(var2, var11[0], var11[1], var11[2], var11[3], var11[4], var11[5]);
               var2[6] = Math.max(var2[6], var11[7]);
               var9 |= 2;
            }
         } else if (var10 == null) {
            k(var2, -4.5F, -8.5F, -4.5F, 4.5F, 0.5F, 4.5F);
            var2[6] = 4.5F;
            var9 |= 4;
         }
      }

      if (V(var1.field_55309, var7)) {
         k(var2, -5.0F, -9.0F, -5.0F, 5.0F, 1.0F, 5.0F);
         var9 |= 8;
      }

      if (var1.field_55315 != null) {
         k(var2, -4.85F, -9.85F, -4.85F, 4.85F, 0.0F, 4.85F);
         var9 |= 16;
      }

      if (!var1.field_53467.method_65606()) {
         x(var5, var1.field_53467.method_72173(), var2);
         var9 |= 32;
      }

      if (var1.field_62758) {
         k(var2, -9.0F, -14.0F, -1.0F, 9.0F, -5.0F, 1.0F);
         var9 |= 64;
      }

      v = var9;
   }

   private static boolean V(class_1799 var0, long var1) {
      boolean var3 = false;
      boolean var10000 = var0.method_7960();
      if (var1 >= 0L) {
         if (!var10000) {
            class_10192 var4 = (class_10192)var0.method_58694(class_9334.field_54196);
            class_10192 var5 = var4;
            boolean var10001 = false;
            if (var1 >= 1L) {
               if (true) {
                  if (var4 == null) {
                     return false;
                  }

                  var5 = var4;
               }

               var10001 = false;
            }

            if (!var10001) {
               if (var5.comp_3174() != class_1304.field_6169) {
                  return false;
               }

               var5 = var4;
            }

            if (var5.comp_3176().isPresent()) {
               return true;
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   private static void x(long var0, class_238 var2, float[] var3) {
      label30: {
         boolean var4 = false;
         class_238 var10000 = var2;
         boolean var10001 = false;
         if (var0 > 1L) {
            if (true) {
               if (var2 == null) {
                  break label30;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         label26: {
            if (!var10001) {
               if (!(var10000.method_17939() <= 0.0)) {
                  break label26;
               }

               var10000 = var2;
            }

            if (var10000.method_17940() <= 0.0) {
               break label30;
            }
         }

         float var5 = 10.0F;
         float var6 = (float)(-var2.field_1320) * var5;
         float var7 = (float)(-var2.field_1323) * var5;
         float var8 = -4.0F - (float)var2.field_1325 * var5;
         float var9 = -4.0F - (float)var2.field_1322 * var5;
         float var10 = (float)var2.field_1321 * var5;
         float var11 = (float)var2.field_1324 * var5;
         k(var3, var6, var8, var10, var7, var9, var11);
         return;
      }

      k(var3, -5.0F, -9.0F, -5.0F, 5.0F, 1.0F, 5.0F);
   }

   private static void M(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0[0] = var1;
      var0[1] = var2;
      var0[2] = var3;
      var0[3] = var4;
      var0[4] = var5;
      var0[5] = var6;
   }

   private static void k(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0[0] = Math.min(var0[0], var1);
      var0[1] = Math.min(var0[1], var2);
      var0[2] = Math.min(var0[2], var3);
      var0[3] = Math.max(var0[3], var4);
      var0[4] = Math.max(var0[4], var5);
      var0[5] = Math.max(var0[5], var6);
   }

   static void bounds(dev.purxiy.loader.fabric.bridge.MixinListener_P.e var0, float[] var1) {
      M(var1, -4.0F, -8.0F, -4.0F, 4.0F, 0.0F, 4.0F);
      float[] var2 = var0 == null ? null : var0.headBounds();
      if (var2 != null && var0.fullModel()) {
         M(var1, var2[0], var2[1], var2[2], var2[3], var2[4], var2[5]);
         var1[6] = var2[7];
      } else if (var2 != null) {
         k(var1, var2[0], var2[1], var2[2], var2[3], var2[4], var2[5]);
         var1[6] = Math.max(4.0F, var2[7]);
      } else {
         k(var1, -4.5F, -8.5F, -4.5F, 4.5F, 0.5F, 4.5F);
         var1[6] = 4.5F;
      }
   }

   static {
      long var2 = 59752855324279L;
      long var10002 = 4140751973906859632L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      X = (int)var0;
   }
}
