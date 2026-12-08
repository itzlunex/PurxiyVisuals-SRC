package dev.purxiy.features.targethud;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;

final class TargethudISO885913 {
   private static final float I = 2.0F;
   private static final long[] a;
   private static final Integer[] b;

   static void figure(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, float var3) {
      long var4 = 57545142677754L;
      long var6 = var4 ^ 29298344321248L;
      float var8 = 2.0F;

      GpuTextureView var9;
      try {
         class_1044 var10 = class_310.method_1551().method_1531().method_4619(var1);
         var9 = var10.method_71659();
      } catch (IllegalStateException var14) {
         return;
      }

      boolean var15 = var9.getHeight(0) * 2 == var9.getWidth(0);
      class_12137 var11 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      float var12 = var2 - 8.0F * var8;
      float var13 = var3 - 32.0F * var8;
      var0.shadow(var2 - 7.0F * var8, var3 - 1.0F, 14.0F * var8, 3.0F, 1.5F, 4.0F, 1711276032);
      k(var0, var9, var11, var15, var12 + 4.0F * var8, var13 + 20.0F * var8, 4, 12, 4, var6, 20, 4, 36, var8);
      k(var0, var9, var11, var15, var12 + 8.0F * var8, var13 + 20.0F * var8, 4, 12, 20, var6, 52, 4, 52, var8);
      k(var0, var9, var11, var15, var12 + 4.0F * var8, var13 + 8.0F * var8, 8, 12, 20, var6, 20, 20, 36, var8);
      k(var0, var9, var11, var15, var12, var13 + 8.0F * var8, 4, 12, 44, var6, 20, 44, 36, var8);
      k(var0, var9, var11, var15, var12 + 12.0F * var8, var13 + 8.0F * var8, 4, 12, 36, var6, 52, 52, 52, var8);
      k(var0, var9, var11, var15, var12 + 4.0F * var8, var13, 8, 8, 8, var6, 8, 40, 8, var8);
   }

   private static void k(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      GpuTextureView var1,
      class_12137 var2,
      boolean var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      long var9,
      int var11,
      int var12,
      int var13,
      float var14
   ) {
      dev.purxiy.gfx.GfxAlphaDepth var21 = null;
      GpuTextureView var26 = null;
      float var16;
      short var22;
      int var10000;
      label94: {
         class_12137 var29;
         boolean var10003;
         float var10004;
         float var10005;
         float var10006;
         float var10007;
         float var10008;
         float var10009;
         int var10010;
         label78: {
            label85: {
               label76: {
                  label86: {
                     boolean var15 = false;
                     var16 = var3 ? 32.0F : 64.0F;
                     var10000 = 0;
                     if (var9 > 0L) {
                        if (false) {
                           break label86;
                        }

                        var10000 = ((var3) ? 1 : 0);
                     }

                     label87: {
                        if (var9 >= 0L) {
                           if (var10000 == 0) {
                              break label87;
                           }

                           var10000 = var11;
                        }

                        byte var10001 = 0;
                        if (var9 > 0L) {
                           if (false) {
                              break label76;
                           }

                           var22 = 25123;
                           if (var9 <= 0L) {
                              break label94;
                           }

                           long var10002 = 7167368974060466551L ^ var9;
                           var10001 = 32;
                        }

                        if (var10000 >= var10001) {
                           var10000 = var8;
                           var22 = 0;
                           break label94;
                        }
                     }

                     var21 = var0;
                     var26 = var1;
                     var29 = var2;
                     var10003 = false;
                     var10004 = var4;
                     var10005 = var5;
                     var10006 = (float)var6 * var14;
                     var10007 = (float)var7 * var14;
                     var10008 = (float)var8 / 64.0F;
                     var10009 = (float)var11;
                     var10010 = 0;
                     if (var9 <= 0L) {
                        break label78;
                     }

                     if (false) {
                        break label85;
                     }

                     var0.image(
                        var1,
                        var2,
                        false,
                        var4,
                        var5,
                        var10006,
                        var10007,
                        var10008,
                        var10009 / var16,
                        (float)(var8 + var6) / 64.0F,
                        (float)(var11 + var7) / var16,
                        0.0F,
                        -1
                     );
                  }

                  var10000 = ((var3) ? 1 : 0);
               }

               if (var10000 != 0) {
                  var22 = 9030;
                  long var30 = 2183783345062440977L ^ var9;
                  if (var13 >= 32) {
                     return;
                  }
               }

               var21 = var0;
               var26 = var1;
               var29 = var2;
               var10003 = false;
               var10004 = var4;
               var10005 = var5;
               var10006 = (float)var6 * var14;
               var10007 = (float)var7 * var14;
               var10008 = (float)var12 / 64.0F;
               var10009 = (float)var13 / var16;
            }

            var10010 = var12 + var6;
         }

         var21.image(
            var26,
            var29,
            var10003,
            var10004,
            var10005,
            var10006,
            var10007,
            var10008,
            var10009,
            (float)var10010 / 64.0F,
            (float)(var13 + var7) / var16,
            0.0F,
            -1
         );
         return;
      }

      label43: {
         if (var9 > 0L) {
            if (var22 != 0) {
               break label43;
            }

            var22 = 31679;
            long var28 = 2806180406769232108L ^ var9;
            var22 = 20;
         }

         if (var10000 == var22) {
            var10000 = 4;
         } else {
            short var19 = 15607;
            long var24 = 1815556668514103202L ^ var9;
            var10000 = 44;
         }
      }

      var8 = var10000;
      short var20 = 11609;
      long var25 = 9062411321733119503L ^ var9;
      byte var18 = 20;
      var0.image(
         var1,
         var2,
         false,
         var4,
         var5,
         (float)var6 * var14,
         (float)var7 * var14,
         (float)(var8 + var6) / 64.0F,
         (float)var18 / var16,
         (float)var8 / 64.0F,
         (float)(var18 + var7) / var16,
         0.0F,
         -1
      );
   }

   static {
      long var0 = 25304515028135L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "\u0002§|.¶Ó\u0004\u008c0+\u0098\u0098zn\n¦F\u0097¨\u001cÚP\u009b3";
      int var5 = "\u0002§|.¶Ó\u0004\u008c0+\u0098\u0098zn\n¦F\u0097¨\u001cÚP\u009b3".length();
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

                  var4 = "ºõ\u008aÒë\bÅê;HHû3+\\E";
                  var5 = "ºõ\u008aÒë\bÅê;HHû3+\\E".length();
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

}
