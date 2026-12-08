package dev.purxiy.features.roles;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.gfx.GfxAlphaDepth;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;

final class RolesISO885916 {
   private static final float h = 2.0F;
   private static final long[] a;
   private static final Integer[] b;

   static void figure(GfxAlphaDepth var0, class_2960 var1, float var2, float var3) {
      long var4 = 95776523028069L;
      long var10001 = var4 ^ 23313953798678L;
      int var6 = (int)((var4 ^ 23313953798678L) >>> 48);
      int var7 = (int)((var4 ^ 23313953798678L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      float var9 = 2.0F;

      GpuTextureView var10;
      try {
         class_1044 var11 = class_310.method_1551().method_1531().method_4619(var1);
         var10 = var11.method_71659();
      } catch (IllegalStateException var15) {
         return;
      }

      boolean var16 = var10.getHeight(0) * 2 == var10.getWidth(0);
      class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      float var13 = var2 - 8.0F * var9;
      float var14 = var3 - 32.0F * var9;
      var0.shadow(var2 - 7.0F * var9, var3 - 1.0F, 14.0F * var9, 3.0F, 1.5F, 4.0F, 1711276032);
      n((short)var6, var0, var10, var12, var7, var16, var13 + 4.0F * var9, var14 + 20.0F * var9, 4, 12, 4, 20, 4, 36, var9, (short)var8);
      n((short)var6, var0, var10, var12, var7, var16, var13 + 8.0F * var9, var14 + 20.0F * var9, 4, 12, 20, 52, 4, 52, var9, (short)var8);
      n((short)var6, var0, var10, var12, var7, var16, var13 + 4.0F * var9, var14 + 8.0F * var9, 8, 12, 20, 20, 20, 36, var9, (short)var8);
      n((short)var6, var0, var10, var12, var7, var16, var13, var14 + 8.0F * var9, 4, 12, 44, 20, 44, 36, var9, (short)var8);
      n((short)var6, var0, var10, var12, var7, var16, var13 + 12.0F * var9, var14 + 8.0F * var9, 4, 12, 36, 52, 52, 52, var9, (short)var8);
      n((short)var6, var0, var10, var12, var7, var16, var13 + 4.0F * var9, var14, 8, 8, 8, 8, 40, 8, var9, (short)var8);
   }

   private static void n(
      short var0,
      GfxAlphaDepth var1,
      GpuTextureView var2,
      class_12137 var3,
      int var4,
      boolean var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      float var14,
      short var15
   ) {
      GfxAlphaDepth var22 = null;
      GpuTextureView var24 = null;
      long var16;
      float var19;
      int var23;
      int var10000;
      label89: {
         class_12137 var10002;
         boolean var10003;
         float var10004;
         float var10005;
         float var10006;
         float var10007;
         float var10008;
         label79: {
            label71: {
               label80: {
                  var16 = (long)var0 << 48 | (long)var4 << 32 >>> 16 | (long)var15 << 48 >>> 48;
                  boolean var18 = false;
                  var19 = var5 ? 32.0F : 64.0F;
                  var10000 = 0;
                  if (var15 >= 0) {
                     if (false) {
                        break label80;
                     }

                     var10000 = ((var5) ? 1 : 0);
                  }

                  label81: {
                     if (var15 > 0) {
                        if (var10000 == 0) {
                           break label81;
                        }

                        var10000 = var11;
                     }

                     var23 = 0;
                     if (var4 >= 0) {
                        if (false) {
                           break label71;
                        }

                        var23 = 6589;
                        if (var0 < 0) {
                           break label89;
                        }

                        var23 = a(6589, 1030848083532986088L ^ var16);
                     }

                     if (var10000 >= var23) {
                        var10000 = var10;
                        var23 = 0;
                        break label89;
                     }
                  }

                  var22 = var1;
                  var24 = var2;
                  var10002 = var3;
                  var10003 = false;
                  var10004 = var6;
                  var10005 = var7;
                  var10006 = (float)var8 * var14;
                  var10007 = (float)var9;
                  var10008 = var14;
                  if (var15 <= 0) {
                     break label79;
                  }

                  var1.image(
                     var2,
                     var3,
                     false,
                     var6,
                     var7,
                     var10006,
                     var10007 * var14,
                     (float)var10 / 64.0F,
                     (float)var11 / var19,
                     (float)(var10 + var8) / 64.0F,
                     (float)(var11 + var9) / var19,
                     0.0F,
                     -1
                  );
               }

               var10000 = ((var5) ? 1 : 0);
            }

            if (var10000 != 0 && var13 >= a(24519, 3321619290170454161L ^ var16)) {
               return;
            }

            var22 = var1;
            var24 = var2;
            var10002 = var3;
            var10003 = false;
            var10004 = var6;
            var10005 = var7;
            var10006 = (float)var8 * var14;
            var10007 = (float)var9 * var14;
            var10008 = (float)var12 / 64.0F;
         }

         var22.image(
            var24,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            var10007,
            var10008,
            (float)var13 / var19,
            (float)(var12 + var8) / 64.0F,
            (float)(var13 + var9) / var19,
            0.0F,
            -1
         );
         return;
      }

      label41: {
         if (var15 > 0) {
            if (var23 != 0) {
               break label41;
            }

            var23 = a(14535, 1295434910291924887L ^ var16);
         }

         var10000 = var10000 == var23 ? 4 : a(19908, 3055395432170513043L ^ var16);
      }

      var10 = var10000;
      var11 = a(30462, 4424265098792655274L ^ var16);
      var1.image(
         var2,
         var3,
         false,
         var6,
         var7,
         (float)var8 * var14,
         (float)var9 * var14,
         (float)(var10 + var8) / 64.0F,
         (float)var11 / var19,
         (float)var10 / 64.0F,
         (float)(var11 + var9) / var19,
         0.0F,
         -1
      );
   }

   static {
      long var0 = 50986009445621L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "\u009c\u008fçE9\u0007¡8\u0099Ê!\u0016PÖNNö\u00828áÑ\u0007\u00887";
      int var5 = "\u009c\u008fçE9\u0007¡8\u0099Ê!\u0016PÖNNö\u00828áÑ\u0007\u00887".length();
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[5];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "¨W)'\u008ai\u009a96ê\u0084Åe!o\u0005";
                  var5 = "¨W)'\u008ai\u009a96ê\u0084Åe!o\u0005".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4903;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }
}
