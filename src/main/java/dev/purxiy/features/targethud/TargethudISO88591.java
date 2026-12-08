package dev.purxiy.features.targethud;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.gfx.font.FontMode2;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class TargethudISO88591 {
   public static final float Q = 9.0F;
   public static final float Y = 7.0F;
   public static final float J = 8.0F;
   public static int f;
   public static final float E = 118.0F;
   private static final float i = 17.0F;
   private static final float w = 6.0F;
   private static final float W = 27.0F;
   private static final float U = 8.0F;
   private static final float P = 3.0F;
   private static final float s = 7.0F;
   private static final float C = 2.0F;
   private static final float u = 7.5F;
   private static final float q = 15.0F;
   private static final float o = 5.5F;
   private static final float O = 12.0F;
   private static final float j = 7.5F;
   private static final float Z = 13.5F;
   private static int H;
   private static int h;
   private static int l;
   private static int g;
   private static String a;
   private static long[] b;
   private static Integer[] c;

   private TargethudISO88591() {
   }

   public static float measure(TargethudISO88591.Inner_c var0) {
      long var1 = 139825324827855L;
      long var10001 = var1 ^ 31230932487897L;
      int var3 = (int)((var1 ^ 31230932487897L) >>> 32);
      int var4 = (int)((var1 ^ 31230932487897L) << 32 >>> 56);
      int var5 = (int)(var10001 << 40 >>> 40);
      long var6 = var1 ^ 69414686679573L;
      boolean var8 = var0.m != null;
      float var9 = var8 ? 27.0F : 17.0F;
      float var10 = Y(var6, var0, var9);
      float var11 = var0.h.u + f(var3, var0, (byte)var4, var5);
      if (var8) {
         var11 = Math.max(var11, var0.m.u);
      }

      var0.y = var9;
      var0.F = Math.max(var9, var10 + var11 + 7.0F);
      return var0.F;
   }

   public static float height(TargethudISO88591.Inner_c var0) {
      return var0.y;
   }

   public static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, TargethudISO88591.Inner_c var1, TargethudISO88591.Inner_g var2, float var3) {
      long var4 = 40162803268805L;
      long var6 = var4 ^ 37199514127786L;
      long var10001 = var4 ^ 111645693159509L;
      int var8 = (int)((var4 ^ 111645693159509L) >>> 56);
      int var9 = (int)((var4 ^ 111645693159509L) << 8 >>> 32);
      int var10 = (int)(var10001 << 40 >>> 40);
      long var11 = var4 ^ 99899619290991L;
      long var13 = var4 ^ 12807712376442L;
      long var15 = var4 ^ 99357980100384L;
      long var17 = var4 ^ 110558413322783L;
      long var19 = (var4 ^ 71595431167505L) >>> 32;
      int var21 = (int)((var4 ^ 71595431167505L) << 32 >>> 32);
      boolean var22 = var1.m != null;
      float var23 = var1.F;
      float var24 = var1.y;
      float var25 = var22 ? 8.0F : 6.0F;
      boolean var26 = var2 == TargethudISO88591.Inner_g.F;
      boolean var27 = var1.R == 1;
      var0.push();
      var0.translate(-var23 / 2.0F, -var24);
      if (!var26) {
         Z(var0, var23, var24, var25, var2, var15, var3);
      }

      if (var1.d > 0.01F) {
         float var28 = var1.d * var1.d;
         if (var26) {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.16F * var28));
         } else {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.2F * var28));
            var0.roundRectOutline(0.0F, 0.0F, var23, var24, var25, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-41852, 0.7F * var28));
         }
      }

      float var32 = Y(var17, var1, var24);
      float var29 = var22 ? 9.5F : var24 / 2.0F - (var27 && !var26 ? 0.75F : 0.0F);
      if (var1.P != null || var1.X != null) {
         float var30 = var24 - 6.0F;
         float var31 = (var22 ? 8.0F : 6.0F) - 3.0F;
         if (var1.P != null) {
            g(var0, var1.P, 3.0F, var19, 3.0F, var30, var31, var21, var26);
         } else {
            I(var0, var1.X, 3.0F, 3.0F, var30, var31, var11, var26);
         }
      }

      if (var26) {
         var1.h.drawShadow(var0, var32, var29, 1.0F);
      }

      var1.h.draw(var0, var32, var29);
      if (var22) {
         float var33 = 19.0F;
         if (var26) {
            var1.m.drawShadow(var0, var32, var33, 1.0F);
         }

         var1.m.draw(var0, var32, var33);
      }

      if (var1.R == 2) {
         n(var0, (byte)var8, var1, var9, var32 + var1.h.u + 6.0F, var29, var26, var10);
      } else if (var27) {
         if (var26) {
            z(var6, var0, var1, var32, var29 + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.capHeight * 9.0F / 2.0F + 3.0F, var1.h.u);
         } else {
            I(var0, var13, var1, var23, var24, var25);
         }
      }

      var0.pop();
   }

   private static float Y(long var0, TargethudISO88591.Inner_c var2, float var3) {
      boolean var4 = false;
      if (var2.P == null && var2.X == null) {
         return 7.0F;
      } else {
         boolean var5 = var2.m != null;
         float var10000 = 3.0F + (var3 - 6.0F);
         byte var6;
         if (var5) {
            var6 = (byte)(5627);
            long var10002 = 3866855182228850445L ^ var0;
            var6 = 6;
         } else {
            var6 = 5;
         }

         return var10000 + (float)var6;
      }
   }

   private static float f(int var0, TargethudISO88591.Inner_c var1, byte var2, int var3) {
      return var1.R != 2
         ? 0.0F
         : 6.0F
            + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(dev.purxiy.features.targethud.TargethudHelper_Q.hearts(var1.D), 7.5F, 0.0F)
            + 2.0F
            + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width("♥", 7.5F, 0.0F);
   }

   private static void n(dev.purxiy.gfx.GfxAlphaDepth var0, byte var1, TargethudISO88591.Inner_c var2, int var3, float var4, float var5, boolean var6, int var7) {
      long var8;
      boolean var10;
      String var11;
      float var12;
      int var14;
      label38: {
         var8 = (long)var1 << 56 | (long)var3 << 32 >>> 8 | (long)var7 << 40 >>> 40;
         var11 = dev.purxiy.features.targethud.TargethudHelper_Q.hearts(var2.D);
         var12 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(var11, 7.5F, 0.0F);
         var10 = false;
         TargethudISO88591.Inner_c var10000 = var2;
         if (!var10) {
            var14 = ((var2.Z) ? 1 : 0);
            if (var7 < 0) {
               break label38;
            }

            if (var2.Z) {
               var14 = a(28441, 4323994400391442351L ^ var8);
               break label38;
            }

            var10000 = var2;
         }

         var14 = ((var10000.e) ? 1 : 0);
         if (!var10) {
            var14 = var10000.e ? a(10406, 3252692567160481794L ^ var8) : dev.purxiy.ui.theme.ThemePalette.PINK;
         }
      }

      int var13 = var14;
      boolean var15 = var10;
      if (var3 >= 0) {
         if (var10) {
            return;
         }

         var15 = var6;
      }

      if (var15) {
         var0.textGlow(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var11 + a,
            var4,
            var5 + 0.5F,
            7.5F,
            a(28747, 4931093763083251963L ^ var8),
            FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.0F,
            0.6F,
            1.6F
         );
      }

      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var11, var4, var5, 7.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "♥", var4 + var12 + 2.0F, var5, 7.5F, var13, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static void I(dev.purxiy.gfx.GfxAlphaDepth var0, long var1, TargethudISO88591.Inner_c var3, float var4, float var5, float var6) {
      long var7 = var1 ^ 18842304826295L;
      float var9 = var5 - 2.0F;
      var0.pushClip(0.0F, 0.0F, var4, var5, var6);
      short var10005 = 3025;
      long var10006 = 7946177650584315228L ^ var1;
      var0.rect(0.0F, var9, var4, 2.0F, 452984831);
      Z(var7, var0, var3, 0.0F, var9, var4, 2.0F, 0.0F);
      var0.popClip();
   }

   private static void z(long var0, dev.purxiy.gfx.GfxAlphaDepth var2, TargethudISO88591.Inner_c var3, float var4, float var5, float var6) {
      long var7 = var0 ^ 65215724257383L;
      float var9 = 1.6F;
      float var10005 = var9 / 2.0F;
      short var10010 = 23991;
      long var10011 = 6525866918393313511L ^ var0;
      var2.shadow(var4, var5, var6, var9, var10005, 3.0F, 0.0F, 0.0F, 0.5F, 1711276032);
      var10005 = var9 / 2.0F;
      short var10006 = 23188;
      long var10007 = 7462171122274205637L ^ var0;
      var2.roundRect(var4, var5, var6, var9, var10005, 1090519039);
      Z(var7, var2, var3, var4, var5, var6, var9, var9 / 2.0F);
   }

   private static void Z(long var0, dev.purxiy.gfx.GfxAlphaDepth var2, TargethudISO88591.Inner_c var3, float var4, float var5, float var6, float var7, float var8) {
      boolean var9;
      float var10;
      float var10000;
      label54: {
         var10 = dev.purxiy.features.targethud.TargethudHelper_Q.clamp01(var3.G);
         float var11 = dev.purxiy.features.targethud.TargethudHelper_Q.clamp01(var3.t);
         var9 = false;
         var10000 = var11;
         float var10001 = var10 + 0.003F;
         if (!var9) {
            if (var11 > var10001) {
               float var10003 = var6 * var11;
               short var10006 = 6117;
               long var10007 = 6501883088573936347L ^ var0;
               var2.roundRect(var4, var5, var10003, var7, var8, dev.purxiy.ui.theme.ThemeUniforms.tint(-1711290648));
            }

            var10000 = var10;
            if (var9) {
               break label54;
            }

            var10001 = 0.002F;
         }

         if (var10000 > var10001) {
            float var12 = Math.max(var7, var6 * var10);
            int var20 = ((var3.e) ? 1 : 0);
            if (!var9) {
               var20 = var3.e ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.INDIGO;
            }

            int var10008 = ((var3.e) ? 1 : 0);
            if (!var9) {
               if (var3.e) {
                  short var24 = 3780;
                  long var10009 = 1131849759650196464L ^ var0;
                  var10008 = -30116;
               } else {
                  var10008 = dev.purxiy.ui.theme.ThemePalette.MAGENTA;
               }
            }

            var2.roundRectGradient(var4, var5, var12, var7, var8, 0.0F, var20, var10008);
            short var18 = 4049;
            long var21 = 27732531746351863L ^ var0;
            short var22 = 474;
            long var25 = 3777001489197671651L ^ var0;
            short var26 = 7507;
            long var27 = 6581177337460111478L ^ var0;
            short var28 = 7507;
            long var10010 = 6581177337460111478L ^ var0;
            var2.roundRectCorners(var4, var5, var12, var7, var8, 956301311, 956301311, 16777215, 16777215);
         }

         var10000 = dev.purxiy.features.targethud.TargethudHelper_Q.clamp01(var3.z);
      }

      float var14 = var10000;
      var10000 = var14;
      if (!var9) {
         float var16 = 0.003F;
         if (var0 > 0L) {
            if (!(var14 > 0.003F)) {
               return;
            }

            var10000 = var4;
            var16 = var6 * Math.min(var10, 1.0F - var14);
         }

         var10000 += var16;
      }

      float var13 = var10000;
      float var17 = var6 * var14;
      short var19 = 24810;
      long var23 = 4329001379030910424L ^ var0;
      var2.roundRect(var13, var5, var17, var7, var8, -11654);
   }

   private static void g(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, long var3, float var5, float var6, float var7, int var8, boolean var9) {
      long var10;
      dev.purxiy.gfx.GfxAlphaDepth var13;
      label36: {
         var10 = var3 << 32 | (long)var8 << 32 >>> 32;
         boolean var12 = false;
         var0.shadow(
            var2,
            var5,
            var6,
            var6,
            var7,
            var9 ? 6.0F : 4.0F,
            0.0F,
            0.0F,
            1.0F,
            var9 ? a(16026, 3468818827661922407L ^ var10) : a(29983, 3029081331309288398L ^ var10)
         );
         boolean var10000 = false;
         if (var8 < 0) {
            if (false) {
               return;
            }

            var13 = var0;
            if (var3 < 0L) {
               break label36;
            }

            var10000 = k(var0, var1, var2, var5, var6, var7);
         }

         if (!var10000) {
            var0.roundRectGradient(
               var2,
               var5,
               var6,
               var6,
               var7,
               135.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.6F),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
            );
         }

         var13 = var0;
      }

      var13.roundRectOutline(var2, var5, var6, var6, var7, 1.0F, a(20128, 527355416885076080L ^ var10));
   }

   private static void I(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, float var2, float var3, float var4, float var5, long var6, boolean var8) {
      if (var8) {
         short var10010 = 23384;
         long var10011 = 8822341103742131415L ^ var6;
         var0.shadow(var2, var3, var4, var4, var5, 6.0F, 0.0F, 0.0F, 1.0F, 1426063360);
      }

      var0.roundRectGradient(
         var2, var3, var4, var4, var5, 135.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.62F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
      );
      short var10007 = 597;
      long var10008 = 3199037179270514135L ^ var6;
      var0.roundRectOutline(var2, var3, var4, var4, var5, 1.0F, 788529151);
      var0.icon(var1, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.62F, dev.purxiy.ui.theme.ThemePalette.TEXT);
   }

   private static boolean k(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, float var3, float var4, float var5) {
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
         GpuTextureView var7 = var6.method_71659();
         class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
         return true;
      } catch (IllegalStateException var9) {
         return false;
      }
   }

   public static float measure(TargethudISO88591.z var0) {
      long var1 = 56160491156215L;
      long var3 = var1 ^ 58700903683551L;
      if (W(var0, var3)) {
         TargethudISO88591.z.i var9 = var0.v.getFirst();
         float var10 = var9.F.isEmpty() ? 0.0F : 4.5F + var9.amountWidth();
         var0.i = 15.0F;
         var0.a = 13.5F + var9.C.u + var10 + 7.0F;
         return var0.a;
      } else {
         float var5 = 0.0F;

         for (TargethudISO88591.z.i var7 : var0.v) {
            float var8 = var7.F.isEmpty() ? 0.0F : 10.0F + var7.amountWidth();
            var5 = Math.max(var5, var7.C.u + var8);
         }

         if (var0.k > 0) {
            var5 = Math.max(var5, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var0.moreText(), 7.0F, 0.0F));
         }

         var0.i = 9.0F + (float)var0.v.size() * 12.0F + (var0.k > 0 ? 11.0F : 0.0F);
         var0.a = Math.max(64.0F, 13.5F + var5 + 7.0F);
         return var0.a;
      }
   }

   public static float height(TargethudISO88591.z var0) {
      return var0.i;
   }

   public static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, TargethudISO88591.z var1, TargethudISO88591.Inner_g var2, float var3, float var4) {
      boolean var24 = false;
      long var5 = 53189077471804L;
      long var10001 = var5 ^ 77607374025858L;
      int var7 = (int)((var5 ^ 77607374025858L) >>> 32);
      int var8 = (int)((var5 ^ 77607374025858L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var5 ^ 59445311878420L;
      long var12 = var5 ^ 86563867503065L;
      long var14 = var5 ^ 52241754402928L;
      boolean var16 = var2 == TargethudISO88591.Inner_g.F;
      boolean var17 = W(var1, var10);
      float var18 = var1.a;
      float var19 = var1.i;
      float var20 = var17 ? 5.5F : 7.0F;
      boolean var21 = false;

      for (TargethudISO88591.z.i var23 : var1.v) {
         var21 |= var23.v;
      }

      var0.push();
      var0.translate(-var18 / 2.0F, -var19);
      if (!var16) {
         Z(var0, var18, var19, var20, var2, var12, var3);
         if (var21) {
            t(var0, var18, var19, var20, var14, var4);
         }
      }

      float var28 = var17 ? var19 / 2.0F : 10.5F;

      for (TargethudISO88591.z.i _f_var24 : var1.v) {
         d(var0, var7, (char)var8, var9, 7.5F, var28, _f_var24, var16, var4);
         if (var16) {
            _f_var24.C.drawShadow(var0, 13.5F, var28, 1.0F);
         }

         _f_var24.C.draw(var0, 13.5F, var28);
         if (!_f_var24.F.isEmpty()) {
            float var25 = 7.5F;
            float var26 = var17 ? 13.5F + _f_var24.C.u + 4.5F : var18 - 7.0F;
            FontMode2 var27 = var17 ? FontMode2.LEFT : FontMode2.RIGHT;
            if (var16) {
               var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var24.F, var26, var28 + 0.5F, var25, -1090519040, var27, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
            }

            var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var24.F, var26, var28, var25, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var27, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         var28 += 12.0F;
      }

      if (var1.k > 0) {
         float var31 = 7.0F;
         var28 -= 0.5F;
         if (var16) {
            var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var1.moreText(), 13.5F, var28 + 0.5F, var31, -1090519040, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
         }

         var0.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var1.moreText(), 13.5F, var28, var31, dev.purxiy.ui.theme.ThemePalette.TEXT_3, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }

      var0.pop();
   }

   private static boolean W(TargethudISO88591.z var0, long var1) {
      boolean var3 = false;
      return var0.v.size() == 1 && var0.k == 0;
   }

   private static void d(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, char var2, int var3, float var4, float var5, TargethudISO88591.z.i var6, boolean var7, float var8) {
      long var9 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      boolean var11 = false;
      if (var7) {
         var0.softCircle(var4, var5, 2.5F, 4.0F, a(20643, 4871762043803689512L ^ var9));
      }

      if (var6.v) {
         float var12 = 0.5F + 0.5F * (float)Math.sin((double)(var8 * 2.2F));
         var0.glowCircle(var4, var5, 2.2F, 5.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.35F + 0.25F * var12));
      }

      var0.circle(var4, var5, 2.1F, var6.o);
      var0.circle(var4 - 0.6F, var5 - 0.6F, 0.8F, a(5197, 7005554870891947720L ^ var9));
   }

   private static void t(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, long var4, float var6) {
      var0.roundRectOutlineGradient(
         0.0F, 0.0F, var1, var2, var3, 1.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.55F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.3F)
      );
      float var8 = var6 % 3.2F / 1.2F;
      boolean var7 = false;
      float var10000 = var8;
      if (!var7) {
         float var10001 = 1.0F;
         if (var4 > 0L) {
            if (!(var8 < 1.0F)) {
               return;
            }

            var10000 = -16.0F;
            var10001 = (var1 + 32.0F) * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(var8);
         }

         var10000 += var10001;
      }

      float var9 = var10000;
      var0.pushClip(0.0F, 0.0F, var1, var2, var3);
      var0.push();
      var0.translate(var9, var2 / 2.0F);
      var0.rotate(0.35F);
      float var10002 = -var2;
      float var10004 = var2 * 2.0F;
      short var10007 = 6955;
      long var10008 = 6346878122716458316L ^ var4;
      var0.glow(
         -5.0F,
         var10002,
         10.0F,
         var10004,
         5.0F,
         12.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1451777), 0.16F * (float)Math.sin(Math.PI * (double)var8))
      );
      var0.pop();
      var0.popClip();
   }

   private static void Z(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, TargethudISO88591.Inner_g var4, long var5, float var7) {
      boolean var8 = false;
      if (!(var7 <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth var10000;
         float var10001;
         float var10002;
         float var10003;
         float var10004;
         float var10005;
         short var10006;
         long var10007;
         label23: {
            label27: {
               var10000 = var0;
               var10001 = 0.0F;
               var10002 = 0.0F;
               var10003 = var1;
               var10004 = var2;
               var10005 = var3;
               if (var5 > 0L) {
                  short var10010 = 27843;
                  long var10011 = 4228103428978279198L ^ var5;
                  var0.shadow(0.0F, 0.0F, var1, var2, var3, 9.0F, 0.0F, 0.0F, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.24F * var7));
                  if (var4 != TargethudISO88591.Inner_g.O) {
                     var10006 = (short)12151;
                     var10007 = 323076155538489533L ^ var5;
                     var0.roundRect(0.0F, 0.0F, var1, var2, var3, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995), 0.86F * var7));
                     break label27;
                  }

                  var10000 = var0;
                  var10001 = 0.0F;
                  var10002 = 0.0F;
                  var10003 = var1;
                  var10004 = var2;
                  var10005 = var3;
               }

               var10006 = 18025;
               var10007 = 676652146030848447L ^ var5;
               if (var5 < 1L) {
                  break label23;
               }

               var10000.glass(
                  var10001, var10002, var10003, var10004, var10005, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16119788), 0.62F), var7, 1.15F, 0.012F
               );
            }

            var10000 = var0;
            var10001 = 0.0F;
            var10002 = 0.0F;
            var10003 = var1;
            var10004 = var2;
            var10005 = var3;
            var10006 = 5306;
            var10007 = 4886671007854197628L ^ var5;
         }

         var10006 = (short)dev.purxiy.gfx.GfxHelper_L.fade(a(var10006, var10007), var7);
         short var12 = 12542;
         long var10008 = 5603392206333075238L ^ var5;
         int var13 = dev.purxiy.gfx.GfxHelper_L.fade(184549375, var7);
         short var14 = 19990;
         long var10009 = 5867792097123574233L ^ var5;
         short var17 = 7507;
         long var20 = 6581246918057423515L ^ var5;
         var10000.roundRectCorners(var10001, var10002, var10003, var10004, var10005, var10006, var13, 16777215, 16777215);
         short var15 = 18467;
         var10009 = 3094380893311444982L ^ var5;
         int var16 = dev.purxiy.gfx.GfxHelper_L.fade(654311423, var7);
         short var19 = 16091;
         var20 = 5301751917952913689L ^ var5;
         var0.roundRectOutlineGradient(0.0F, 0.0F, var1, var2, var3, 1.0F, 90.0F, var16, dev.purxiy.gfx.GfxHelper_L.fade(150994943, var7));
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "[☬".toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var54 = var10001;
      int var31 = var10003;
      char[] var64;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var64 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 123;
               break;
            case 1:
               var10006 = 73;
               break;
            case 2:
               var10006 = 13;
               break;
            case 3:
               var10006 = 32;
               break;
            case 4:
               var10006 = 123;
               break;
            case 5:
               var10006 = 121;
               break;
            default:
               var10006 = 6;
         }
      } else {
         var54 = var10001;
         var31 = var10003;
         if (var10003 <= var8) {
            String var74 = new String(var10001).intern();
            byte var44 = -1;
            a = var74;
            long var9 = 78315210775005L;
            long[] var14 = new long[34];
            int var11 = 0;
            String var12 = "\u0090ª¿éÌÕÅ5Ì\u0013\u008bí\\|\u0016 \nç¬ê\u001fÌð\u0098\u009fs¼\u001f\u001eù\fÞ5[fjÿ\u0097½¶MQu^\u0015\u0081eé\u0097'<Ð\"ËÎZê´k¨\u009bt&»¯\nªq\u0093\u009cX\f\u0007£21cß/\\\u00adX\u0080Û\u0017\u0080½ÝF-äÿ[\u009cë\u0090\u0084f\u009cø\u0015Ì°_ZÐåe©\tsn\u0083kÇWVÈ|\u001eM ù\u009b'©\u000e\"ÊÐô\u0089|÷9Ë\u0004î\u0003\u0019\u009e\u0093\u009dK\u009a]×\u00adøg\u009cæ¾FG=,ôîâoÂ\fó¥¸ú17\u0007¬ÆïI³É\u0019\u0005ö\u000eë-9Á+ËVlÕt\u0003\u0093\u009bf5<èùÉy+\u000fn\u000f\u009b\u0081\u0082á\u0007ö'-\u0014¶è\u0088Û¦2PDS\u0090U´ÏÎI¨\u000e!&\u0090Ç\u001c6·Ûh4l\u009f\u00180\u0092¦\u007fwQ·\u0004¬\u009aO¦T";
            int var13 = "\u0090ª¿éÌÕÅ5Ì\u0013\u008bí\\|\u0016 \nç¬ê\u001fÌð\u0098\u009fs¼\u001f\u001eù\fÞ5[fjÿ\u0097½¶MQu^\u0015\u0081eé\u0097'<Ð\"ËÎZê´k¨\u009bt&»¯\nªq\u0093\u009cX\f\u0007£21cß/\\\u00adX\u0080Û\u0017\u0080½ÝF-äÿ[\u009cë\u0090\u0084f\u009cø\u0015Ì°_ZÐåe©\tsn\u0083kÇWVÈ|\u001eM ù\u009b'©\u000e\"ÊÐô\u0089|÷9Ë\u0004î\u0003\u0019\u009e\u0093\u009dK\u009a]×\u00adøg\u009cæ¾FG=,ôîâoÂ\fó¥¸ú17\u0007¬ÆïI³É\u0019\u0005ö\u000eë-9Á+ËVlÕt\u0003\u0093\u009bf5<èùÉy+\u000fn\u000f\u009b\u0081\u0082á\u0007ö'-\u0014¶è\u0088Û¦2PDS\u0090U´ÏÎI¨\u000e!&\u0090Ç\u001c6·Ûh4l\u009f\u00180\u0092¦\u007fwQ·\u0004¬\u009aO¦T"
               .length();
            int var10 = 0;

            label71:
            while (true) {
               int var45 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var45, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var23 = var14;
               int var46 = var11++;
               long var60 = ((long)var16[0] & 255L) << 56
                  | ((long)var16[1] & 255L) << 48
                  | ((long)var16[2] & 255L) << 40
                  | ((long)var16[3] & 255L) << 32
                  | ((long)var16[4] & 255L) << 24
                  | ((long)var16[5] & 255L) << 16
                  | ((long)var16[6] & 255L) << 8
                  | (long)var16[7] & 255L;
               byte var75 = -1;

               while (true) {
                  long var80 = var60 ^ var9;
                  switch (var75) {
                     case 0:
                        var23[var46] = var80;
                        if (var10 >= var13) {
                           b = var14;
                           c = new Integer[34];
                           short var24 = 10580;
                           l = -30116;
                           short var25 = 21576;
                           h = -41852;
                           short var26 = 20959;
                           H = -11654;
                           short var27 = 25400;
                           g = -1711290648;
                           short var28 = 10257;
                           f = 4;
                           break label71;
                        }
                        break;
                     default:
                        var23[var46] = var80;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "BÔÌ\u0095\u0098ß|\u0086.Ø§\u009dß\u0085¸Ç";
                        var13 = "BÔÌ\u0095\u0098ß|\u0086.Ø§\u009dß\u0085¸Ç".length();
                        var10 = 0;
                  }

                  int var47 = var10;
                  var10 += 8;
                  var16 = var12.substring(var47, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var23 = var14;
                  var46 = var11++;
                  var60 = ((long)var16[0] & 255L) << 56
                     | ((long)var16[1] & 255L) << 48
                     | ((long)var16[2] & 255L) << 40
                     | ((long)var16[3] & 255L) << 32
                     | ((long)var16[4] & 255L) << 24
                     | ((long)var16[5] & 255L) << 16
                     | ((long)var16[6] & 255L) << 8
                     | (long)var16[7] & 255L;
                  var75 = 0;
               }
            }
         }

         var64 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 123;
               break;
            case 1:
               var10006 = 73;
               break;
            case 2:
               var10006 = 13;
               break;
            case 3:
               var10006 = 32;
               break;
            case 4:
               var10006 = 123;
               break;
            case 5:
               var10006 = 121;
               break;
            default:
               var10006 = 6;
         }
      }

      while (true) {
         var64[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var31 == 0) {
            var10004 = var31;
            var64 = var54;
            var10005 = var54[var31];
            switch (var8 % 7) {
               case 0:
                  var10006 = 123;
                  break;
               case 1:
                  var10006 = 73;
                  break;
               case 2:
                  var10006 = 13;
                  break;
               case 3:
                  var10006 = 32;
                  break;
               case 4:
                  var10006 = 123;
                  break;
               case 5:
                  var10006 = 121;
                  break;
               default:
                  var10006 = 6;
            }
         } else {
            if (var31 <= var8) {
               String var71 = new String(var54).intern();
               byte var35 = -1;
               a = var71;
               long var0 = 78315210775005L;
               long[] var6 = new long[34];
               int var3 = 0;
               String var4 = "\u0090ª¿éÌÕÅ5Ì\u0013\u008bí\\|\u0016 \nç¬ê\u001fÌð\u0098\u009fs¼\u001f\u001eù\fÞ5[fjÿ\u0097½¶MQu^\u0015\u0081eé\u0097'<Ð\"ËÎZê´k¨\u009bt&»¯\nªq\u0093\u009cX\f\u0007£21cß/\\\u00adX\u0080Û\u0017\u0080½ÝF-äÿ[\u009cë\u0090\u0084f\u009cø\u0015Ì°_ZÐåe©\tsn\u0083kÇWVÈ|\u001eM ù\u009b'©\u000e\"ÊÐô\u0089|÷9Ë\u0004î\u0003\u0019\u009e\u0093\u009dK\u009a]×\u00adøg\u009cæ¾FG=,ôîâoÂ\fó¥¸ú17\u0007¬ÆïI³É\u0019\u0005ö\u000eë-9Á+ËVlÕt\u0003\u0093\u009bf5<èùÉy+\u000fn\u000f\u009b\u0081\u0082á\u0007ö'-\u0014¶è\u0088Û¦2PDS\u0090U´ÏÎI¨\u000e!&\u0090Ç\u001c6·Ûh4l\u009f\u00180\u0092¦\u007fwQ·\u0004¬\u009aO¦T";
               int var5 = "\u0090ª¿éÌÕÅ5Ì\u0013\u008bí\\|\u0016 \nç¬ê\u001fÌð\u0098\u009fs¼\u001f\u001eù\fÞ5[fjÿ\u0097½¶MQu^\u0015\u0081eé\u0097'<Ð\"ËÎZê´k¨\u009bt&»¯\nªq\u0093\u009cX\f\u0007£21cß/\\\u00adX\u0080Û\u0017\u0080½ÝF-äÿ[\u009cë\u0090\u0084f\u009cø\u0015Ì°_ZÐåe©\tsn\u0083kÇWVÈ|\u001eM ù\u009b'©\u000e\"ÊÐô\u0089|÷9Ë\u0004î\u0003\u0019\u009e\u0093\u009dK\u009a]×\u00adøg\u009cæ¾FG=,ôîâoÂ\fó¥¸ú17\u0007¬ÆïI³É\u0019\u0005ö\u000eë-9Á+ËVlÕt\u0003\u0093\u009bf5<èùÉy+\u000fn\u000f\u009b\u0081\u0082á\u0007ö'-\u0014¶è\u0088Û¦2PDS\u0090U´ÏÎI¨\u000e!&\u0090Ç\u001c6·Ûh4l\u009f\u00180\u0092¦\u007fwQ·\u0004¬\u009aO¦T"
                  .length();
               int var2 = 0;

               label37:
               while (true) {
                  int var36 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  int var37 = var3++;
                  long var58 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var72 = -1;

                  while (true) {
                     long var78 = var58 ^ var0;
                     switch (var72) {
                        case 0:
                           var10000[var37] = var78;
                           if (var2 >= var5) {
                              b = var6;
                              c = new Integer[34];
                              short var18 = 10580;
                              l = -30116;
                              short var19 = 21576;
                              h = -41852;
                              short var20 = 20959;
                              H = -11654;
                              short var21 = 25400;
                              g = -1711290648;
                              short var22 = 10257;
                              f = 4;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var37] = var78;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "BÔÌ\u0095\u0098ß|\u0086.Ø§\u009dß\u0085¸Ç";
                           var5 = "BÔÌ\u0095\u0098ß|\u0086.Ø§\u009dß\u0085¸Ç".length();
                           var2 = 0;
                     }

                     int var38 = var2;
                     var2 += 8;
                     var7 = var4.substring(var38, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var37 = var3++;
                     var58 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var72 = 0;
                  }
               }
            }

            var64 = var54;
            var10004 = var8;
            var10005 = var54[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 123;
                  break;
               case 1:
                  var10006 = 73;
                  break;
               case 2:
                  var10006 = 13;
                  break;
               case 3:
                  var10006 = 32;
                  break;
               case 4:
                  var10006 = 123;
                  break;
               case 5:
                  var10006 = 121;
                  break;
               default:
                  var10006 = 6;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21540;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static final class Inner_c {
      public dev.purxiy.features.targethud.TargethudISO885912 h;
      @Nullable
      public dev.purxiy.features.targethud.TargethudISO885912 m;
      @Nullable
      public class_2960 P;
      @Nullable
      public String X;
      public int R;
      public float G;
      public float t;
      public float z;
      public float D;
      public boolean Z;
      public float d;
      public boolean e;
      float F;
      float y;

      public float width() {
         return this.F;
      }
   }

   public static enum Inner_g {
      O(),
      w(),
      F;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "@\u001fZ_\u0003qW\u0005^\u0019X_\n\u0005J\u001aUE\u001d";
         int var5 = "@\u001fZ_\u0003qW\u0005^\u0019X_\n\u0005J\u001aUE\u001d".length();
         char var2 = 7;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 13;
                     case 1 -> 86;
                     case 2 -> 20;
                     case 3 -> 22;
                     case 4 -> 78;
                     case 5 -> 48;
                     default -> 27;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   public static final class z {
      public final List<TargethudISO88591.z.i> v = new ArrayList<>(4);
      public int k;
      float a;
      float i;
      private int z = -1;
      private String M = "";
      private static final String b;

      String moreText() {
         if (this.z != this.k) {
            this.z = this.k;
            this.M = "+" + this.k + b;
         }

         return this.M;
      }
      static {
         _vf_static: {
         char[] var10001 = ":7@~O".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               b = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 26;
               case 1 -> 90;
               case 2 -> 47;
               case 3 -> 12;
               case 4 -> 42;
               case 5 -> 71;
               default -> 47;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  b = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }

      public static final class i {
         public dev.purxiy.features.targethud.TargethudISO885912 C;
         public String F = "";
         public int o = -4936494;
         public boolean v;
         private float J = -1.0F;

         float amountWidth() {
            if (this.J < 0.0F) {
               this.J = this.F.isEmpty() ? 0.0F : dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(this.F, 7.5F, 0.0F);
            }

            return this.J;
         }
      }
   }
}
