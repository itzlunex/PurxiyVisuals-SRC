package dev.purxiy.features.skins3d;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_10055;
import net.minecraft.class_10186;
import net.minecraft.class_10192;
import net.minecraft.class_10201;
import net.minecraft.class_1060;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import net.minecraft.class_5321;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_9334;
import net.minecraft.class_10186.class_10190;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class Skins3dDrawn {
   static final double t = 20.0;
   private static final float O = 0.02F;
   private static final Vector3f A;
   private static final Vector3f i;
   private static final int[] n;
   private static final float[] r;
   @Nullable
   private static class_10201 W;
   private static final int z = 0;
   private static final int j = 1;
   private static final int V;
   private static final int e;
   private static final int b;
   private static final int N;
   private static final int E;
   private static final int R;
   private static final float[] x;
   private static final float[] X;
   private static long o;
   @Nullable
   private static SkinPreset.Inner_b H;
   private static boolean C;
   private static boolean G;
   private static long c;
   private static long Y;
   private static long p;
   private static long L;
   private static final int[] w;
   private static final Map<class_630, Skins3dISO885912.Inner_o> T;
   private static final Map<Skins3dISO885912.Inner_o, float[]> U;
   static Skins3DModule h;
   private static ModuleContext a;
   private static int K;
   private static int v;
   private static final String[] d;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] k;

   private Skins3dDrawn() {
   }

   private static Skins3DModule X() {
      return h;
   }

   public static void pose(class_591 var0, class_10055 var1) {
      long var2 = 82130353501644L;
      long var4 = var2 ^ 37624786460548L;
      long var6 = var2 ^ 41715429018657L;
      long var8 = var2 ^ 100093810389967L;
      dev.purxiy.core.contract.ContractListener_H var10 = (dev.purxiy.core.contract.ContractListener_H)var0;
      if (var10.purxiy$body()) {
         Skins3dISO885912.Inner_r var11 = T(var1, var10.purxiy$slim(), var6);
         y(var0, var8, var11 != null && var11.C ? var11 : null);
         if (var11 == null) {
            D(var0);
         } else if (var11.C) {
            boolean var15 = dev.purxiy.features.skins3d.Skins3dISO885913.moves(var1);
            if (var15 && var1.field_53410) {
               dev.purxiy.features.skins3d.Skins3dISO885913.uncrouch(var0);
            }

            rig(var0, var11);
            if (var1.field_53410 && !var15) {
               var0.field_3398.field_3656 -= 2.0F;
               var0.field_3391.field_3656 -= 2.0F;
               var0.field_3401.field_3656 -= 2.0F;
               var0.field_27433.field_3656 -= 2.0F;
               var0.field_3392.field_3656 -= 2.0F;
               var0.field_3397.field_3656 -= 2.0F;
            }

            D(var0);
            dev.purxiy.features.skins3d.Skins3dISO885913.pose(var0, var1, var11);
         } else {
            boolean var12 = !v(var1.field_55309, var4, class_1304.field_6169);
            boolean var13 = !v(var1.field_53418, var4, class_1304.field_6174);
            boolean var14 = !v(var1.field_53419, var4, class_1304.field_6172);
            set(var0.field_3394, var12 ? var11.R[0] : null);
            set(var0.field_3483, var13 && var14 ? var11.R[1] : null);
            set(var0.field_3486, var13 ? var11.R[2] : null);
            set(var0.field_3484, var13 ? var11.R[3] : null);
            set(var0.field_3479, var14 ? var11.R[4] : null);
            set(var0.field_3482, var14 ? var11.R[5] : null);
         }
      }
   }

   public static void hand(class_591 var0, class_2960 var1, class_630 var2) {
      dev.purxiy.core.contract.ContractListener_H var3 = (dev.purxiy.core.contract.ContractListener_H)var0;
      boolean var4 = var2 == var0.field_27433;
      class_630 var5 = var4 ? var0.field_3484 : var0.field_3486;
      Skins3dISO885912.Inner_r var6 = var3.purxiy$body() && X().enabled() && X().g.enabled() ? dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var1, var3.purxiy$slim()) : null;
      set(var5, var6 == null ? null : var6.R[var4 ? 3 : 2]);
      if (SkinPreset.voxelModel(var1) != null) {
         Skins3dISO885912.Inner_r var7 = dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var1, var3.purxiy$slim());
         set(var2, var7 == null ? null : var7.R[var4 ? 3 : 2]);
         set(var5, null);
      } else {
         set(var2, null);
      }
   }

   public static void handPose(class_630 var0) {
      Skins3dISO885912.Inner_o var1 = T.get(var0);
      if (var1 != null) {
         var0.field_3656 = var0.field_3656 + Math.max(0.0F, 10.0F - var1.r);
      }

      if (var1 != null && var1.d == 2) {
         dev.purxiy.features.skins3d.Skins3dSounds.handPose(var0);
      }
   }

   @Nullable
   private static Skins3dISO885912.Inner_r T(class_10055 var0, boolean var1, long var2) {
      boolean var4 = false;
      if (X().enabled() && var0.field_53520 != null) {
         int var10000;
         label49: {
            class_746 var5 = class_310.method_1551().field_1724;
            if (var5 != null) {
               var10000 = var0.field_53528;
               int var10001 = 0;
               if (var2 >= 1L) {
                  if (false) {
                     break label49;
                  }

                  var10001 = var5.method_5628();
               }

               if (var0.field_53528 == var10001) {
                  var10000 = 1;
                  break label49;
               }
            }

            var10000 = 0;
         }

         int var6 = var10000;
         var10000 = var6;
         boolean var8 = false;
         if (var2 >= 1L) {
            if (true) {
               if (var6 != 0) {
                  return dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var0.field_53520.comp_1626().comp_3627(), var1);
               }

               var10000 = ((X().v.enabled()) ? 1 : 0);
            }

            var8 = false;
         }

         if (!var8) {
            if (var10000 == 0) {
               return null;
            }

            double var9;
            var10000 = (var9 = var0.field_53332 - 400.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         }

         return var10000 > 0 ? null : dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var0.field_53520.comp_1626().comp_3627(), var1);
      } else {
         return null;
      }
   }

   private static void D(class_591 var0) {
      set(var0.field_3394, null);
      set(var0.field_3483, null);
      set(var0.field_3486, null);
      set(var0.field_3484, null);
      set(var0.field_3479, null);
      set(var0.field_3482, null);
   }

   private static void y(class_591 var0, @Nullable long var1, Skins3dISO885912.Inner_r var3) {
      boolean var4 = false;
      set(var0.field_3398, var3 == null ? null : var3.R[0]);
      set(var0.field_3391, var3 == null ? null : var3.R[1]);
      set(var0.field_3401, var3 == null ? null : var3.R[2]);
      set(var0.field_27433, var3 == null ? null : var3.R[3]);
      set(var0.field_3392, var3 == null ? null : var3.R[4]);
      set(var0.field_3397, var3 == null ? null : var3.R[5]);
   }

   private static void F(int var0, long var1, class_630 var3, Skins3dISO885912.Inner_r var4, int var5) {
      float[] var9;
      float[] var10;
      label21: {
         var9 = dev.purxiy.features.skins3d.Skins3dISO885912.U[var5];
         boolean var8 = false;
         var10 = var4.y[var5];
         float var11 = var10[0] / var9[0];
         class_630 var10000 = var3;
         if (!var8) {
            label18: {
               var3.field_3657 *= var11;
               int var12 = var5;
               if (var0 >= 0) {
                  if (var5 == 2) {
                     break label18;
                  }

                  var12 = var5;
               }

               if (var12 != 3) {
                  break label21;
               }
            }

            var10000 = var3;
         }

         var10000.field_3655 *= var11;
      }

      var3.field_3656 = var3.field_3656 + (var10[1] - var9[1]);
      var3.field_3655 = var3.field_3655 + (var10[2] - var9[2]);
   }

   public static void rig(class_591 var0, Skins3dISO885912.Inner_r var1) {
      long var2 = 69902917143081L;
      int var4 = (int)((var2 ^ 79007183966683L) >>> 32);
      long var5 = (var2 ^ 79007183966683L) << 32 >>> 32;
      F(var4, var5, var0.field_3401, var1, 2);
      F(var4, var5, var0.field_27433, var1, 3);
      F(var4, var5, var0.field_3392, var1, 4);
      F(var4, var5, var0.field_3397, var1, 5);
      float[] var7 = var1.y[0];
      float var8 = (float)Math.sin((double)var0.field_3391.field_3654);
      float var9 = (float)Math.cos((double)var0.field_3391.field_3654);
      var0.field_3398.field_3657 = var0.field_3391.field_3657 + var7[0];
      var0.field_3398.field_3656 = var0.field_3391.field_3656 + var9 * var7[1] - var8 * var7[2];
      var0.field_3398.field_3655 = var0.field_3391.field_3655 + var8 * var7[1] + var9 * var7[2];
      if (var1.n) {
         var0.field_3398.field_3654 = var0.field_3391.field_3654;
         var0.field_3398.field_3675 = var0.field_3391.field_3675;
         var0.field_3398.field_3674 = var0.field_3391.field_3674;
      } else {
         var0.field_3398.field_3654 = Math.clamp(var0.field_3398.field_3654, -0.35F, 0.4F);
         var0.field_3398.field_3675 = Math.clamp(var0.field_3398.field_3675, -0.7F, 0.7F);
      }
   }

   static void set(class_630 var0, @Nullable Skins3dISO885912.Inner_o var1) {
      if (var1 == null) {
         T.remove(var0);
      } else {
         T.put(var0, var1);
      }
   }

   private static boolean v(class_1799 var0, long var1, class_1304 var3) {
      long var10001 = var1 ^ 23681728181392L;
      int var4 = (int)((var1 ^ 23681728181392L) >>> 48);
      int var5 = (int)((var1 ^ 23681728181392L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      boolean var7 = false;
      return var0.method_7960() ? false : var3 == class_1304.field_6169 || n(var0, (char)var4, var3, (char)var5, var6);
   }

   private static boolean n(class_1799 var0, char var1, class_1304 var2, char var3, int var4) {
      boolean var7 = false;
      boolean var10000 = var0.method_7960();
      if (var3 > 0) {
         if (!var10000) {
            class_10192 var8 = (class_10192)var0.method_58694(class_9334.field_54196);
            class_10192 var11 = var8;
            boolean var10001 = false;
            if (var1 >= 0) {
               if (true) {
                  if (var8 == null) {
                     return false;
                  }

                  var11 = var8;
               }

               var10001 = false;
            }

            if (!var10001) {
               if (var11.comp_3174() != var2) {
                  return false;
               }

               var11 = var8;
            }

            if (!var11.comp_3176().isEmpty()) {
               class_10201 var9 = W;
               if (var9 == null) {
                  return true;
               }

               class_10186 var10 = var9.method_64087((class_5321)var8.comp_3176().get());
               return !var10.method_63996(var2 == class_1304.field_6172 ? class_10190.field_54126 : class_10190.field_54125).isEmpty();
            }

            return false;
         }

         var10000 = false;
      }

      return var10000;
   }

   public static void hideArmor(Object var0, class_10055 var1) {
      long var2 = 6751909022958L;
      long var10001 = var2 ^ 135410040623670L;
      int var4 = (int)((var2 ^ 135410040623670L) >>> 48);
      int var5 = (int)((var2 ^ 135410040623670L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      class_310 var7 = class_310.method_1551();
      if (var0 == var7.field_1724 && X().enabled() && X().C.enabled() && !var7.field_1690.method_31044().method_31034()) {
         if (n(var1.field_55309, (char)var4, class_1304.field_6169, (char)var5, var6)) {
            var1.field_55309 = class_1799.field_8037;
         }

         if (n(var1.field_53418, (char)var4, class_1304.field_6174, (char)var5, var6)) {
            var1.field_53418 = class_1799.field_8037;
         }

         if (n(var1.field_53419, (char)var4, class_1304.field_6172, (char)var5, var6)) {
            var1.field_53419 = class_1799.field_8037;
         }

         if (n(var1.field_53420, (char)var4, class_1304.field_6166, (char)var5, var6)) {
            var1.field_53420 = class_1799.field_8037;
         }
      }
   }

   public static void equipment(class_10201 var0) {
      W = var0;
   }

   public static void paint(Skins3dISO885912.Inner_o var0, class_4665 var1, class_4588 var2, int var3, int var4, int var5) {
      long var6 = 74501651973357L;
      long var8 = var6 ^ 78438708496251L;
      float var12 = dev.purxiy.features.skins3d.Skins3dISO885912.I[var0.d] * X().b.floatValue();
      Matrix4f var13 = var1.method_23761();
      int var14 = var5 >>> 24;
      int var15 = var5 >>> 16 & 0xFF;
      int var16 = var5 >>> 8 & 0xFF;
      int var17 = var5 & 0xFF;

      for (int var18 = 0; var18 < 4; var18++) {
         float var19 = dev.purxiy.features.skins3d.Skins3dISO885912.H[var18];
         n[var18] = var14 << 24 | Math.round((float)var15 * var19) << 16 | Math.round((float)var16 * var19) << 8 | Math.round((float)var17 * var19);
      }

      int[] var42 = var0.V;
      int[] var43 = var0.F;
      float var20 = (float)var43[0];
      float var21 = (float)var43[1];
      float var22 = (float)var43[2];
      float var23 = var0.h;
      boolean var24 = dev.purxiy.core.input.InputHelper_B.active();
      int var25 = 0;

      for (int var26 = 0; var25 < var0.p; var26 += 5) {
         int var27 = var42[var26];
         int[] var28 = dev.purxiy.features.skins3d.Skins3dISO885912.C[var27 & 7];
         if (var24 && dev.purxiy.core.input.InputHelper_B.lower(var21 + var23 * (float)((var42[var26 + 1] >>> 8 & 0xFF) + (var42[var26 + 3] >>> 8 & 0xFF)) / 2.0F)) {
            dev.purxiy.core.input.InputHelper_B.turnNormal((float)var28[0], (float)var28[1], (float)var28[2], r);
            var1.method_56820(r[0], r[1], r[2], A);
         } else {
            var1.method_56820((float)var28[0], (float)var28[1], (float)var28[2], A);
         }

         float var29 = A.x;
         float var30 = A.y;
         float var31 = A.z;
         float var32 = (float)(var27 >>> 3 & 63);
         float var33 = (float)(var27 >>> 9 & 63);

         for (int var34 = 0; var34 < 4; var34++) {
            int var35 = var42[var26 + 1 + var34];
            float var36 = var20 + (float)(var35 & 0xFF) * var23 + N(var35 >>> 24, var8, var12);
            float var37 = var21 + (float)(var35 >>> 8 & 0xFF) * var23 + N(var35 >>> 26, var8, var12);
            float var38 = var22 + (float)(var35 >>> 16 & 0xFF) * var23 + N(var35 >>> 28, var8, var12);
            if (var24) {
               dev.purxiy.core.input.InputHelper_B.map(var36, var37, var38, r);
               var36 = r[0];
               var37 = r[1];
               var38 = r[2];
            }

            var13.transformPosition(var36 / 16.0F, var37 / 16.0F, var38 / 16.0F, i);
            int var39 = var27 >>> 23 + 2 * var34 & 3;
            float var40 = (var32 + ((var39 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F;
            float var41 = (var33 + ((var39 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F;
            var2.method_23919(i.x, i.y, i.z, n[var27 >>> 15 + 2 * var34 & 3], var40, var41, var4, var3, var29, var30, var31);
         }

         var25++;
      }
   }

   private static float N(int var0, long var1, float var3) {
      boolean var4 = false;
      int var10000 = var0;
      if (var1 >= 1L) {
         var10000 = var0 & 3;
         if (var1 <= 0L) {
            return var10000 == 2 ? var3 : 0.0F;
         }

         var0 = var10000;
         var10000 = var0;
      }

      if (var10000 == 1) {
         return -var3;
      } else {
         return var0 == 2 ? var3 : 0.0F;
      }
   }

   @Nullable
   public static Skins3dISO885912.Inner_r voxelsOf(class_2960 var0, boolean var1) {
      return dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var0, var1);
   }

   @Nullable
   public static Skins3dISO885912.Inner_r layers(class_8685 var0) {
      return X().enabled() ? dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var0.comp_1626().comp_3627(), var0.comp_1629() == class_7920.field_41122) : null;
   }

   public static int triangles(ByteBuffer var0, Skins3dISO885912.Inner_o var1, Matrix4f var2) {
      float var3 = dev.purxiy.features.skins3d.Skins3dISO885912.I[var1.d] * X().b.floatValue();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.p && var0.remaining() >= 168; var5++) {
         int[] var6 = dev.purxiy.features.skins3d.Skins3dISO885912.C[var1.normal(var5)];
         var2.transformDirection(A.set((float)var6[0], (float)var6[1], (float)var6[2])).normalize();
         byte var7 = (byte)Math.round(A.x * 127.0F);
         byte var8 = (byte)Math.round(A.y * 127.0F);
         byte var9 = (byte)Math.round(A.z * 127.0F);
         float var10 = (float)var1.texelU(var5);
         float var11 = (float)var1.texelV(var5);

         for (int var15 : w) {
            var2.transformPosition(i.set(var1.coordinate(var5, var15, 0, var3), var1.coordinate(var5, var15, 1, var3), var1.coordinate(var5, var15, 2, var3)));
            int var16 = var1.uvCorner(var5, var15);
            var0.putFloat(i.x).putFloat(i.y).putFloat(i.z);
            var0.putFloat((var10 + ((var16 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F).putFloat((var11 + ((var16 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F);
            byte var17 = (byte)Math.round(dev.purxiy.features.skins3d.Skins3dISO885912.H[var1.shade(var5, var15)] * 255.0F);
            var0.put(var17).put(var17).put(var17).put((byte)-1);
            var0.put(var7).put(var8).put(var9).put((byte)0);
            var4++;
         }
      }

      return var4;
   }

   public static class_8685 wear(class_742 var0, class_8685 var1) {
      if (!C && var0 == class_310.method_1551().field_1724) {
         return X().enabled() ? X().preset().dress(var1) : var1;
      } else {
         return var1;
      }
   }

   public static void size(Object var0, class_10055 var1) {
      if (var0 == class_310.method_1551().field_1724) {
         float var2 = x[0];
         float var3 = var2 * (24.0F + 8.0F * x[2]) / 32.0F;
         if (var2 != 1.0F || var3 != 1.0F) {
            var1.field_53453 *= var2;
            var1.field_53331 *= var3;
            if (var1.field_53338 != null) {
               var1.field_53338 = var1.field_53338.method_1021((double)var3);
            }
         }

         var1.field_61822 = var1.field_61822 * var2 * (0.5F + 0.5F * x[4]);
      }
   }

   public static void shape(class_591 var0, class_10055 var1) {
      long var2 = 79096146228307L;
      long var4 = var2 ^ 93325512336504L;
      class_746 var6 = class_310.method_1551().field_1724;
      if (var6 != null && var1.field_53528 == var6.method_5628()) {
         if (!E(var4)) {
            var0.field_3398.field_37938 = var0.field_3398.field_37938 * x[1];
            var0.field_3398.field_37939 = var0.field_3398.field_37939 * x[2];
            var0.field_3398.field_37940 = var0.field_3398.field_37940 * x[3];
            var0.field_3391.field_37938 = var0.field_3391.field_37938 * x[4];
            var0.field_3391.field_37940 = var0.field_3391.field_37940 * x[5];
            float var7 = (4.0F * x[4] + 1.0F) / 5.0F;
            var0.field_3401.field_3657 *= var7;
            var0.field_3401.field_3655 *= var7;
            var0.field_27433.field_3657 *= var7;
            var0.field_27433.field_3655 *= var7;
            var0.field_3392.field_3657 = var0.field_3392.field_3657 * x[4];
            var0.field_3397.field_3657 = var0.field_3397.field_3657 * x[4];
            var0.field_3392.field_37938 = var0.field_3392.field_37938 * x[6];
            var0.field_3392.field_37940 = var0.field_3392.field_37940 * x[7];
            var0.field_3397.field_37938 = var0.field_3397.field_37938 * x[6];
            var0.field_3397.field_37940 = var0.field_3397.field_37940 * x[7];
         }
      }
   }

   private static boolean E(long var0) {
      float[] var3 = x;
      int var4 = var3.length;
      boolean var2 = false;
      int var5 = 0;

      int var7;
      while (true) {
         if (var5 < var4) {
            float var6 = var3[var5];
            boolean var10000 = var2;
            if (var0 > 0L) {
               if (!var2) {
                  float var8;
                  var7 = (var8 = var6 - 1.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
                  if (var2) {
                     break;
                  }

                  if ((var7) != 0) {
                     return false;
                  }

                  var5++;
               }

               var10000 = var2;
            }

            if (!var10000) {
               continue;
            }
         }

         var7 = 1;
         break;
      }

      return var7 != 0;
   }

   public static float yourHeight() {
      return x[0];
   }

   public static float bodyWidth() {
      return x[4];
   }

   public static float armSpread() {
      return (4.0F * x[4] + 1.0F) / 5.0F;
   }

   public static void build(Matrix4f var0, int var1) {
      switch (var1) {
         case 0:
            var0.scale(x[1], x[2], x[3]);
            break;
         case 1:
            var0.scale(x[4], 1.0F, x[5]);
         case 2:
         case 3:
         default:
            break;
         case 4:
         case 5:
            var0.scale(x[6], 1.0F, x[7]);
      }
   }

   public static float drawnHeight(Object var0) {
      return var0 == class_310.method_1551().field_1724 ? x[0] : 1.0F;
   }
   private static void H(long var0) {
      Skins3DModule var10000 = null;
      SkinPreset var11;
      label95: {
         label94: {
            label98: {
               boolean var2 = false;
               var10000 = X();
               boolean var10001 = false;
               if (var0 > 1L) {
                  if (true) {
                     if (!var10000.enabled()) {
                        break label98;
                     }

                     var10000 = X();
                  }

                  var10001 = false;
               }

               if (var10001) {
                  break label94;
               }

               if (var10000.M.enabled()) {
                  var10000 = X();
                  break label94;
               }
            }

            var11 = SkinPreset.n;
            break label95;
         }

         var11 = var10000.preset();
      }

      SkinPreset var3 = var11;
      SkinPreset.Inner_b var4 = H != null && var3 != SkinPreset.n ? H : var3.h;
      float var5 = var3.t;
      X[0] = var4.scale(var5);
      X[1] = var4.headWidth();
      X[2] = var4.headHeight();
      X[3] = var4.headDepth();
      X[4] = var4.bodyWidth();
      X[5] = var4.bodyDepth();
      short var12 = 27929;
      long var10002 = 1869836572773291535L ^ var0;
      X[6] = var4.legWidth();
      var12 = 238;
      var10002 = 8464638274060352505L ^ var0;
      X[7] = var4.legDepth();
      long var6 = System.nanoTime();
      float var8 = o == 0L ? 1.0F : Math.min(0.25F, (float)(var6 - o) / 1.0E9F);
      o = var6;
      float var9 = 1.0F - (float)Math.exp((double)(-var8 * 9.0F));
      int var10 = 0;

      label75:
      while (true) {
         if (var10 < x.length) {
            x[var10] = x[var10] + (X[var10] - x[var10]) * var9;
         } else if (var0 >= 0L) {
            return;
         }

         do {
            if (var0 > 1L) {
               if (true) {
                  if (var0 > 1L) {
                     if (Math.abs(X[var10] - x[var10]) < 0.001F) {
                        x[var10] = X[var10];
                        var10++;
                        if (true) {
                           continue label75;
                        }
                     } else {
                        var10++;
                        if (true) {
                           continue label75;
                        }
                     }
                  } else {
                     X[var10] = X[var10];
                     var10++;
                     if (true) {
                        continue label75;
                     }
                  }
               } else if (true) {
                  continue label75;
               }
            } else if (true) {
               continue label75;
            }
         } while (var0 < 0L);

         return;
      }
   }

   @Nullable
   public static class_8685 own() {
      C = true;

      class_8685 var0;
      try {
         var0 = MixinListener_YR.dress(dev.purxiy.loader.fabric.bridge.MixinListener_P.ownSkin());
      } finally {
         C = false;
      }

      return var0;
   }

   static void release() {
   }

   public static void frame() {
      long var0 = 44963591759209L;
      long var2 = var0 ^ 44027905624216L;
      H(var2);
   }

   public static void reloaded() {
      Skins3dPipeline2.close();
      dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.clear();
   }

   static void releasePresetTextures() {
      class_1060 var0 = class_310.method_1551().method_1531();

      for (SkinPreset var4 : SkinPreset.values()) {
         class_2960 var5 = var4.texture();
         if (var5 != null) {
            var0.method_4615(var5);
         }
      }

      var0.method_4615(SkinPreset.T);
   }

   static float[] bounds(class_630 var0) {
      Skins3dISO885912.Inner_o var1 = T.get(var0);
      float[] var2 = var1 == null ? null : layer(var1);
      return var2 == null ? null : (float[])var2.clone();
   }

   static boolean paintPart(class_630 var0, class_4665 var1, class_4588 var2, int var3, int var4, int var5) {
      Skins3dISO885912.Inner_o var8 = T.get(var0);
      if (var8 == null) {
         return false;
      } else {
         if (!Float.isNaN(var8.t)) {
            dev.purxiy.core.input.InputHelper_B.retarget(var8.t);
         }

         paint(var8, var1, var2, var3, var4, var5);
         metric("drawn");
         return true;
      }
   }

   @Nullable
   static float[] layer(Skins3dISO885912.Inner_o var0) {
      float var1 = dev.purxiy.features.skins3d.Skins3dISO885912.I[var0.d] * Skins3dWardrobe.B;
      float[] var2 = U.get(var0);
      if (var2 != null && var2[6] == var1) {
         return var2;
      } else if (var0.p == 0) {
         return null;
      } else {
         float[] var3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, var1, 0.0F};

         for (int var4 = 0; var4 < var0.p; var4++) {
            for (int var5 = 0; var5 < 4; var5++) {
               for (int var6 = 0; var6 < 3; var6++) {
                  float var7 = var0.coordinate(var4, var5, var6, var1);
                  var3[var6] = Math.min(var3[var6], var7);
                  var3[var6 + 3] = Math.max(var3[var6 + 3], var7);
               }
            }
         }

         float var12 = var3[1] + (var3[4] - var3[1]) * 0.4F;
         float var13 = var3[1] + (var3[4] - var3[1]) * 0.6F;
         float var14 = Float.MAX_VALUE;
         float var15 = -Float.MAX_VALUE;

         for (int var8 = 0; var8 < var0.p; var8++) {
            for (int var9 = 0; var9 < 4; var9++) {
               float var10 = var0.coordinate(var8, var9, 1, var1);
               if (var10 >= var12 && var10 <= var13) {
                  float var11 = var0.coordinate(var8, var9, 0, var1);
                  var14 = Math.min(var14, var11);
                  var15 = Math.max(var15, var11);
               }
            }
         }

         var3[7] = var15 > var14 ? (var15 - var14) / 2.0F : (var3[3] - var3[0]) / 2.0F;
         U.put(var0, var3);
         return var3;
      }
   }

   public static void install(Skins3DModule var0, ModuleContext var1) {
      h = var0;
      a = var1;
   }

   public static void metric(String var0) {
      if (a != null) {
         a.metric(var0, var0.equals("drawn") ? (double)(++K) : (double)(++v));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      dev.purxiy.features.skins3d.Skins3dSounds.leave();

      try {
         Skins3dPipeline2.close();
      } finally {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Skins3dPipeline2.q);
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Skins3dPipeline2.D);
         dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.shutdown();
         dev.purxiy.features.skins3d.Skins3dISO885913.clear();
         T.clear();
         U.clear();
         releasePresetTextures();
         W = null;
      }

      h = null;
      a = null;
   }
   static {
      String[] var13 = new String[5];
      int var11 = 0;
      String var10 = "1¦~~V\u001fð°\u0000\u0019âmÅ\u0099¤Ó\twÃOuÄ\u0005åRYÍõV¼Ð5ÐbBº\u001c7é\u0016\u0099¼ÆH·G¸\u0004ðc¥È\u009cðýÁÍËô)Êgáb\f\u001c\u0018(ÖÏ6½\u0090æ%«\u0017(§ëÊó¼+{!9uC\u008d´,@";
      int var12 = "1¦~~V\u001fð°\u0000\u0019âmÅ\u0099¤Ó\twÃOuÄ\u0005åRYÍõV¼Ð5ÐbBº\u001c7é\u0016\u0099¼ÆH·G¸\u0004ðc¥È\u009cðýÁÍËô)Êgáb\f\u001c\u0018(ÖÏ6½\u0090æ%«\u0017(§ëÊó¼+{!9uC\u008d´,@"
         .length();
      char var9 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var14 = 0;
               var45 = var27;
               int _vf_len_1 = var10003;
               char[] var55;
               int var10004;
               if (var10003 <= 1) {
                  var55 = var27;
                  var10004 = var14;
               } else {
                  var45 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var55 = var27;
                  var10004 = var14;
               }

               while (true) {
                  var55[var10004] = (char)(var55[var10004] ^ switch (var14 % 7) {
                     case 0 -> 52;
                     case 1 -> 118;
                     case 2 -> 87;
                     case 3 -> 47;
                     case 4 -> 80;
                     case 5 -> 106;
                     default -> 13;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var55 = var45;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var55 = var45;
                     var10004 = var14;
                  }
               }
            }

            String var62 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var62;
                  if ((var17 += var9) >= var12) {
                     d = var13;
                     f = new String[5];
                     long var0 = 104076856091493L;
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "N§L×0©\u001c»ô)¢¤Ä\r\".f\u008fóI\u0099\bï}oT;ô\u001fu~^\u0088Wæw\u0091\u009e§\u0007ý¯Æ\\þ}ß]";
                     int var5 = "N§L×0©\u001c»ô)¢¤Ä\r\".f\u008fóI\u0099\bï}oT;ô\u001fu~^\u0088Wæw\u0091\u009e§\u0007ý¯Æ\\þ}ß]".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var34 = var3++;
                        long var51 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var66 = var51 ^ var0;
                           switch (var63) {
                              case 0:
                                 var19[var34] = var66;
                                 if (var2 >= var5) {
                                    g = var6;
                                    k = new Integer[8];
                                    short var20 = 22440;
                                    e = 3;
                                    short var21 = 10970;
                                    E = 6;
                                    short var22 = 21123;
                                    b = 4;
                                    short var23 = 6910;
                                    N = 5;
                                    short var24 = 3035;
                                    V = 2;
                                    short var25 = 26936;
                                    R = 7;
                                    A = new Vector3f();
                                    i = new Vector3f();
                                    n = new int[4];
                                    r = new float[3];
                                    x = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F};
                                    X = new float[8];
                                    w = new int[]{0, 1, 2, 0, 2, 3};
                                    T = new WeakHashMap<>();
                                    U = new WeakHashMap<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var34] = var66;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "p\u0005\u000ffa`\u0018\u009d\"Z\u009fü\u0000Åuj";
                                 var5 = "p\u0005\u000ffa`\u0018\u009d\"Z\u009fü\u0000Åuj".length();
                                 var2 = 0;
                           }

                           int var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var34 = var3++;
                           var51 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var62;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "8¤dø\u0005\u008b\u0019)\u0089¼";
                  var12 = "8¤dø\u0005\u008b\u0019)\u0089¼".length();
                  var9 = 4;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
