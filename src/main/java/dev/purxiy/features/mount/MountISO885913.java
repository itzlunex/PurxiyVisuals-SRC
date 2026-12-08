package dev.purxiy.features.mount;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_12137;
import net.minecraft.class_12206;
import net.minecraft.class_1664;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class MountISO885913 {
   private static final float[] E;
   private static final int T;
   private static final float[][] X;
   private static final float[][] A;
   private static final int[] c;
   private static float J;
   private static final long[] a;
   private static final Integer[] b;

   private MountISO885913() {
   }

   static void render(WorldRenderContext var0, MountVehicles.w var1, MountISO88591 var2, float var3, Matrix4f var4) {
      long var5 = 115876448186847L;
      long var7 = var5 ^ 50201756271529L;
      long var9 = var5 ^ 92832433825266L;
      class_310 var11 = class_310.method_1551();
      if (var11.field_1724 != null && var11.field_1687 != null && !var11.field_1724.method_5767() && !MountPerformance.capturing()) {
         float var12 = Math.clamp((MountSounds2.boarding(var3) - 0.66F) / 0.34F, 0.0F, 1.0F);
         if (!(var12 <= 0.0F)) {
            var12 = var12 * var12 * (3.0F - 2.0F * var12);
            class_8685 var13 = var11.field_1724.method_52814();
            GpuTextureView var14 = var11.method_1531().method_4619(var13.comp_1626().comp_3627()).method_71659();
            if (var14 != null) {
               boolean var15 = var14.getHeight(0) * 2 == var14.getWidth(0);
               J = var15 ? 32.0F : 64.0F;
               boolean var16 = var13.comp_1629() == class_7920.field_41122;
               Arrays.fill(c, 0);
               H(var11, var1, var2, 1, var12, var15, var9, var16);
               H(var11, var1, var2, -1, var12, var15, var9, var16);
               float var17 = J(var11, var3, var7);
               class_12137 var18 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);

               for (int var19 = 0; var19 < 3; var19++) {
                  if (c[var19] != 0) {
                     MountPipeline2.drawTriangles(var0, var14, var18, var4, Arrays.copyOf(X[var19], c[var19] * 3), Arrays.copyOf(A[var19], c[var19] * 2), var17 * E[var19]);
                  }
               }
            }
         }
      }
   }

   private static void H(class_310 var0, MountVehicles.w var1, MountISO88591 var2, int var3, float var4, boolean var5, long var6, boolean var8) {
      int var31 = 0;
      int var34 = 0;
      long var9 = var6 ^ 24509192283526L;
      long var11 = var6 ^ 44222370472124L;
      long var13 = var6 ^ 98038167107802L;
      boolean var15 = false;
      Vector3f var16 = var1.kind() == MountVehicles.k.M ? e(var1, var2, var11, var3) : v(var1, var9, var2, var3);
      if (var16 != null) {
         boolean var17 = var1.kind() == MountVehicles.k.M;
         Vector3f var18 = var1.eye();
         Vector3f var19 = new Vector3f(var18.x + (float)var3 * (var17 ? 0.2F : 0.24F), var18.y - (var17 ? 0.36F : 0.3F), var18.z + (var17 ? -0.02F : 0.02F));
         Vector3f var20 = new Vector3f(var19).lerp(var16, var4);
         Vector3f var10000 = new Vector3f(var19).lerp(var20, 0.5F);
         float var10001 = (float)var3;
         if (var6 >= 1L) {
            var10001 *= 0.05F;
         }

         Vector3f var21;
         Vector3f var23;
         Vector3f var24;
         int var25;
         label119: {
            label129: {
               var21 = var10000.add(var10001, var17 ? -0.13F : -0.1F, 0.0F);
               Vector3f var22 = new Vector3f(var20).sub(var21).normalize();
               var23 = new Vector3f(var20).sub(new Vector3f(var22).mul(0.055F));
               var24 = new Vector3f(var20).add(new Vector3f(var22).mul(0.03F));
               var25 = var8 ? 3 : 4;
               var31 = var3;
               boolean var43 = false;
               if (var6 >= 0L) {
                  if (true) {
                     if (var3 <= 0) {
                        break label129;
                     }

                     var31 = ((var5) ? 1 : 0);
                  }

                  var43 = false;
               }

               if (var43) {
                  break label119;
               }

               if (var31 == 0) {
                  short var32 = 18236;
                  long var44 = 1611022674487806937L ^ var6;
                  var31 = 32;
                  break label119;
               }
            }

            short var33 = 6671;
            long var45 = 50859056906393316L ^ var6;
            var31 = 40;
         }

         int var26;
         label106: {
            label130: {
               var26 = var31;
               var34 = var3;
               boolean var46 = false;
               if (var6 > 1L) {
                  if (true) {
                     if (var3 <= 0) {
                        break label130;
                     }

                     var34 = ((var5) ? 1 : 0);
                  }

                  var46 = false;
               }

               if (var46) {
                  break label106;
               }

               if (var34 == 0) {
                  short var35 = 16895;
                  long var47 = 492478929067085073L ^ var6;
                  var34 = 48;
                  break label106;
               }
            }

            short var36 = 1255;
            long var48 = 8535515630573307909L ^ var6;
            var34 = 16;
         }

         int var27 = var34;
         float var28 = 0.03F;
         G(var13, var19, var21, var28 * 1.15F, var26, var27, var25, 0, 5, var3);
         short var10008 = 9618;
         long var10009 = 3404603224221346162L ^ var6;
         G(var13, var21, var23, var28, var26, var27, var25, 5, 10, var3);
         float var10003 = var28 * 1.3F;
         short var10007 = 32720;
         long var55 = 3280181426173063985L ^ var6;
         var10008 = 9435;
         var10009 = 8185561207489095734L ^ var6;
         G(var13, var23, var24, var10003, var26, var27, var25, 10, 12, var3);
         if (!var5) {
            int var37 = ((var0.field_1724.method_74091(var3 > 0 ? class_1664.field_7568 : class_1664.field_7570)) ? 1 : 0);
            boolean var49 = false;
            if (var6 >= 1L) {
               if (true) {
                  if (var37 == 0) {
                     return;
                  }

                  var37 = var3;
               }

               var49 = false;
            }

            if (!var49) {
               if (var37 > 0) {
                  short var38 = 24085;
                  long var50 = 5519371526151344895L ^ var6;
                  var37 = 48;
               } else {
                  short var39 = 2658;
                  long var51 = 7652997698934523534L ^ var6;
                  var37 = 40;
               }
            }

            int var29 = var37;
            byte var41;
            if (var3 > 0) {
               short var40 = 24085;
               long var52 = 5519371526151344895L ^ var6;
               var41 = 48;
            } else {
               short var42 = 19197;
               long var53 = 9097684021714454046L ^ var6;
               var41 = 32;
            }

            byte var30 = var41;
            G(var13, var19, var21, var28 * 1.15F + 0.004F, var29, var30, var25, 0, 5, var3);
            var10003 = var28 + 0.004F;
            var10008 = 32720;
            var10009 = 3280181426173063985L ^ var6;
            G(var13, var21, var23, var10003, var29, var30, var25, 5, 10, var3);
         }
      }
   }

   private static Vector3f e(MountVehicles.w var0, MountISO88591 var1, long var2, int var4) {
      MountVehicles.e var5 = var0.steer();
      if (var5 == null) {
         return null;
      } else {
         Vector3f var6 = new Vector3f(var5.axis()).normalize();
         Vector3f var7 = new Vector3f(0.0F, 1.0F, 0.0F).sub(new Vector3f(var6).mul(var6.y)).normalize();
         Vector3f var8 = new Vector3f(var6).cross(var7);
         float var9 = (float)var4 * 1.42F + Math.clamp(var1.v * var5.ratio(), -0.9F, 0.9F);
         float var10 = class_3532.method_15362((double)var9) * var0.rimRadius();
         float var11 = class_3532.method_15374((double)var9) * var0.rimRadius();
         return new Vector3f(var5.pivot()).add(var7.x * var10 + var8.x * var11, var7.y * var10 + var8.y * var11, var7.z * var10 + var8.z * var11);
      }
   }

   private static Vector3f v(MountVehicles.w var0, long var1, MountISO88591 var3, int var4) {
      Vector3f var5 = var4 > 0 ? var0.gripLeft() : var0.gripRight();
      if (var5 == null) {
         return null;
      } else {
         MountVehicles.e var6 = var0.steer();
         if (var6 == null) {
            return new Vector3f(var5);
         } else {
            float var7 = (var0.bike() ? var3.G : var3.v) * var6.ratio();
            Vector3f var8 = var6.pivot();
            Vector3f var9 = var6.axis();
            return new Matrix4f()
               .translate(var8)
               .rotate(var7, var9.x, var9.y, var9.z)
               .translate(-var8.x, -var8.y, -var8.z)
               .transformPosition(new Vector3f(var5));
         }
      }
   }

   private static void G(long var0, Vector3f var2, Vector3f var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      long var10001 = var0 ^ 47079449661065L;
      int var11 = (int)((var0 ^ 47079449661065L) >>> 48);
      int var12 = (int)((var0 ^ 47079449661065L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      Vector3f var21 = new Vector3f(var3).sub(var2).normalize();
      boolean var20 = false;
      Vector3f var22 = new Vector3f(var21).cross(0.0F, 1.0F, 0.0F);
      if (!var20 && var0 > 0L) {
         if (var22.lengthSquared() < 1.0E-6F) {
            var22.set(1.0F, 0.0F, 0.0F);
         }

         var22.normalize();
      }

      Vector3f var23 = new Vector3f(var22).cross(var21).normalize();
      Vector3f var24 = C(var2, var22, var23, -var4, var4);
      Vector3f var25 = C(var2, var22, var23, var4, var4);
      Vector3f var26 = C(var2, var22, var23, var4, -var4);
      Vector3f var27 = C(var2, var22, var23, -var4, -var4);
      Vector3f var28 = C(var3, var22, var23, -var4, var4);
      Vector3f var29 = C(var3, var22, var23, var4, var4);
      Vector3f var30 = C(var3, var22, var23, var4, -var4);
      Vector3f var31 = C(var3, var22, var23, -var4, -var4);
      float var32 = (float)(var6 + 4 + var8);
      float var33 = (float)(var6 + 4 + var9);
      float var34 = (float)var5;
      float var35 = (float)(var5 + 4);
      float var36 = (float)(var5 + 4 + var7);
      short var41 = 18072;
      long var10002 = 869631837337219757L ^ var0;
      float var37 = (float)(var5 + 8 + var7);
      byte var10000 = 0;
      Vector3f var42 = var24;
      Vector3f var43 = var25;
      Vector3f var10003 = var29;
      Vector3f var10004 = var28;
      float var10005 = var37;
      if (!var20) {
         float var15 = var37 + (float)var7;
         F(0, var24, var25, (short)var11, var29, var28, (short)var12, var37, var13, var32, var15, var33);
         F(2, var27, var26, (short)var11, var30, var31, (short)var12, var35, var13, var32, var35 + (float)var7, var33);
         var10000 = 1;
         var42 = var25;
         var43 = var26;
         var10003 = var30;
         var10004 = var29;
         var10005 = var10 > 0 ? var36 : var34;
      }

      float var38 = (var10 > 0 ? var36 : var34) + 4.0F;
      float var17 = var10005;
      Vector3f var18 = var10004;
      Vector3f var19 = var10003;
      F(var10000, var42, var43, (short)var11, var19, var18, (short)var12, var17, var13, var32, var38, var33);
      var38 = (var10 > 0 ? var34 : var36) + 4.0F;
      var17 = var10 > 0 ? var34 : var36;
      F(1, var24, var27, (short)var11, var31, var28, (short)var12, var17, var13, var32, var38, var33);
      F(1, var24, var25, (short)var11, var26, var27, (short)var12, (float)(var5 + 4), var13, (float)var6, (float)(var5 + 4 + var7), (float)(var6 + 4));
      F(
         1,
         var28,
         var29,
         (short)var11,
         var30,
         var31,
         (short)var12,
         (float)(var5 + 4 + var7),
         var13,
         (float)var6,
         (float)(var5 + 4 + 2 * var7),
         (float)(var6 + 4)
      );
   }

   private static Vector3f C(Vector3f var0, Vector3f var1, Vector3f var2, float var3, float var4) {
      return new Vector3f(var0.x + var1.x * var3 + var2.x * var4, var0.y + var1.y * var3 + var2.y * var4, var0.z + var1.z * var3 + var2.z * var4);
   }

   private static void F(
      int var0, Vector3f var1, Vector3f var2, short var3, Vector3f var4, Vector3f var5, short var6, float var7, int var8, float var9, float var10, float var11
   ) {
      long var12 = (long)var3 << 48 | (long)var6 << 48 >>> 16 | (long)var8 << 32 >>> 32;
      long var10001 = var12 ^ 13869253149843L;
      int var14 = (int)((var12 ^ 13869253149843L) >>> 32);
      int var15 = (int)((var12 ^ 13869253149843L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      d(var0, var14, var1, (char)var15, (char)var16, var7, var9);
      d(var0, var14, var2, (char)var15, (char)var16, var10, var9);
      d(var0, var14, var4, (char)var15, (char)var16, var10, var11);
      d(var0, var14, var1, (char)var15, (char)var16, var7, var9);
      d(var0, var14, var4, (char)var15, (char)var16, var10, var11);
      d(var0, var14, var5, (char)var15, (char)var16, var7, var11);
   }

   private static void d(int var0, int var1, Vector3f var2, char var3, char var4, float var5, float var6) {
      long var7 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      boolean var9 = false;
      int var10 = c[var0];
      if (true) {
         if (var10 >= a(24795, 5665300407269433075L ^ var7)) {
            return;
         }

         X[var0][var10 * 3] = var2.x;
         X[var0][var10 * 3 + 1] = var2.y;
         X[var0][var10 * 3 + 2] = var2.z;
         A[var0][var10 * 2] = var5 / 64.0F;
         A[var0][var10 * 2 + 1] = var6 / J;
         c[var0] = var10 + 1;
      }
   }

   private static float J(class_310 var0, float var1, long var2) {
      class_2338 var4 = class_2338.method_49638(MountSounds2.renderPosition(var1).method_1031(0.0, 1.0, 0.0));
      float var5 = (float)var0.field_1687.method_8314(class_1944.field_9284, var4) / 15.0F;
      float var6 = (float)var0.field_1687.method_8314(class_1944.field_9282, var4) / 15.0F;
      float var7 = (Float)var0.field_1773.method_19418().method_75756().method_75689(class_12206.field_64340, var1) * (float) (Math.PI / 180.0);
      float var8 = var0.field_1687.method_8597().comp_642() ? Math.clamp(class_3532.method_15362((double)var7) * 3.0F + 0.25F, 0.0F, 1.0F) : 0.0F;
      return Math.clamp(0.3F + var5 * (0.13F + 0.58F * var8) + var6 * 0.65F, 0.3F, 1.0F);
   }

   static {
      long var0 = 62840278886944L;
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "'\u0083ØÖ\u007f\\Ù\u0016¦mÏ\u007f36SV\u0088¿Ã\u0019z±¨Á,\u008aq\u0084q\u009dìÂÌû\u0017.\u0015¯\u00167\u0098åc\t\u0091ê8«ïóHa©ðôr:\u0080_Ý\u0084]s,]ZþyOÔÍ6\u0098WÛã\u009aé\u0017u\u0002\u000bß/\u0007<x3";
      int var5 = "'\u0083ØÖ\u007f\\Ù\u0016¦mÏ\u007f36SV\u0088¿Ã\u0019z±¨Á,\u008aq\u0084q\u009dìÂÌû\u0017.\u0015¯\u00167\u0098åc\t\u0091ê8«ïóHa©ðôr:\u0080_Ý\u0084]s,]ZþyOÔÍ6\u0098WÛã\u009aé\u0017u\u0002\u000bß/\u0007<x3"
         .length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var15 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var15;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[13];
                     short var9 = 27290;
                     T = 360;
                     E = new float[]{1.0F, 0.8F, 0.6F};
                     X = new float[3][1080];
                     A = new float[3][720];
                     c = new int[3];
                     J = 64.0F;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var15;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "S,¾$¡(6\u0018.æX ³Çõô";
                  var5 = "S,¾$¡(6\u0018.æX ³Çõô".length();
                  var2 = 0;
            }

            int var11 = var2;
            var2 += 8;
            var7 = var4.substring(var11, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6340;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }
}
