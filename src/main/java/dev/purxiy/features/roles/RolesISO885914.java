package dev.purxiy.features.roles;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class RolesISO885914 {
   public static final float e = 9.0F;
   public static final float Z = 7.0F;
   public static final float N = 8.0F;
   public static int n;
   public static final float z = 118.0F;
   private static final float t = 17.0F;
   private static final float i = 6.0F;
   private static final float V = 27.0F;
   private static final float U = 8.0F;
   private static final float Q = 3.0F;
   private static final float M = 7.0F;
   private static final float O = 2.0F;
   private static final float x = 7.5F;
   private static final float d = 15.0F;
   private static final float X = 5.5F;
   private static final float L = 12.0F;
   private static final float B = 7.5F;
   private static final float S = 13.5F;
   private static int j;
   private static int K;
   private static int r;
   private static int P;
   private static String a;
   private static long[] b;
   private static Integer[] c;

   private RolesISO885914() {
   }

   public static float measure(RolesISO885914.l var0) {
      long var1 = 72499763833084L;
      long var3 = var1 ^ 130539072854176L;
      long var5 = var1 ^ 73838115093405L;
      boolean var7 = var0.s != null;
      float var8 = var7 ? 27.0F : 17.0F;
      float var9 = I(var5, var0, var8);
      float var10 = var0.t.U + j(var3, var0);
      if (var7) {
         var10 = Math.max(var10, var0.s.U);
      }

      var0.r = var8;
      var0.d = Math.max(var8, var9 + var10 + 7.0F);
      return var0.d;
   }

   public static float height(RolesISO885914.l var0) {
      return var0.r;
   }

   public static void draw(GfxAlphaDepth var0, RolesISO885914.l var1, RolesISO885914.Inner_e var2, float var3) {
      long var4 = 114954045414311L;
      long var6 = var4 ^ 104582158208137L;
      long var8 = var4 ^ 18210339840013L;
      long var10 = var4 ^ 57214083387728L;
      long var12 = var4 ^ 116940135680198L;
      long var14 = var4 ^ 119952293977954L;
      long var10001 = var4 ^ 108372017073547L;
      int var16 = (int)((var4 ^ 108372017073547L) >>> 48);
      int var17 = (int)((var4 ^ 108372017073547L) << 16 >>> 32);
      int var18 = (int)(var10001 << 48 >>> 48);
      var10001 = var4 ^ 69184349593628L;
      int var19 = (int)((var4 ^ 69184349593628L) >>> 48);
      int var20 = (int)((var4 ^ 69184349593628L) << 16 >>> 32);
      int var21 = (int)(var10001 << 48 >>> 48);
      boolean var22 = var1.s != null;
      float var23 = var1.d;
      float var24 = var1.r;
      float var25 = var22 ? 8.0F : 6.0F;
      boolean var26 = var2 == RolesISO885914.Inner_e.o;
      boolean var27 = var1.J == 1;
      var0.push();
      var0.translate(-var23 / 2.0F, -var24);
      if (!var26) {
         S(var0, var23, var24, var25, var6, var2, var3);
      }

      if (var1.U > 0.01F) {
         float var28 = var1.U * var1.U;
         if (var26) {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.16F * var28));
         } else {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.2F * var28));
            var0.roundRectOutline(0.0F, 0.0F, var23, var24, var25, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-41852, 0.7F * var28));
         }
      }

      float var32 = I(var12, var1, var24);
      float var29 = var22 ? 9.5F : var24 / 2.0F - (var27 && !var26 ? 0.75F : 0.0F);
      if (var1.j != null || var1.B != null) {
         float var30 = var24 - 6.0F;
         float var31 = (var22 ? 8.0F : 6.0F) - 3.0F;
         if (var1.j != null) {
            B(var0, var1.j, 3.0F, 3.0F, var30, var31, var26, var14);
         } else {
            v(var0, var1.B, 3.0F, 3.0F, var30, var31, var10, var26);
         }
      }

      if (var26) {
         var1.t.drawShadow(var0, var32, var29, 1.0F);
      }

      var1.t.draw(var0, var32, var29);
      if (var22) {
         float var33 = 19.0F;
         if (var26) {
            var1.s.drawShadow(var0, var32, var33, 1.0F);
         }

         var1.s.draw(var0, var32, var33);
      }

      if (var1.J == 2) {
         n(var0, var1, var32 + var1.t.U + 6.0F, (char)var16, var29, var26, var17, (short)var18);
      } else if (var27) {
         if (var26) {
            P(var0, var1, var32, var29 + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.capHeight * 9.0F / 2.0F + 3.0F, var1.t.U, var8);
         } else {
            e(var0, var1, (short)var19, var23, var20, var24, var25, (char)var21);
         }
      }

      var0.pop();
   }

   private static float I(long var0, RolesISO885914.l var2, float var3) {
      boolean var4 = false;
      if (var2.j == null && var2.B == null) {
         return 7.0F;
      } else {
         boolean var5 = var2.s != null;
         float var10000 = 3.0F + (var3 - 6.0F);
         byte var6;
         if (var5) {
            var6 = (byte)(27635);
            long var10002 = 2503726238854183216L ^ var0;
            var6 = 6;
         } else {
            var6 = 5;
         }

         return var10000 + (float)var6;
      }
   }

   private static float j(long var0, RolesISO885914.l var2) {
      return var2.J != 2
         ? 0.0F
         : 6.0F + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(RolesHelper_G.hearts(var2.O), 7.5F, 0.0F) + 2.0F + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width("♥", 7.5F, 0.0F);
   }

   private static void n(GfxAlphaDepth var0, RolesISO885914.l var1, float var2, char var3, float var4, boolean var5, int var6, short var7) {
      long var8;
      boolean var10;
      String var11;
      float var12;
      int var14;
      label38: {
         var8 = (long)var3 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48;
         var11 = RolesHelper_G.hearts(var1.O);
         var12 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(var11, 7.5F, 0.0F);
         var10 = false;
         RolesISO885914.l var10000 = var1;
         if (!var10) {
            var14 = ((var1.m) ? 1 : 0);
            if (var7 < 0) {
               break label38;
            }

            if (var1.m) {
               var14 = a(7730, 4055339465885026727L ^ var8);
               break label38;
            }

            var10000 = var1;
         }

         var14 = ((var10000.W) ? 1 : 0);
         if (!var10) {
            var14 = var10000.W ? a(337, 5873406449216165578L ^ var8) : dev.purxiy.ui.theme.ThemePalette.PINK;
         }
      }

      int var13 = var14;
      boolean var15 = var10;
      if (var3 >= 0) {
         if (var10) {
            return;
         }

         var15 = var5;
      }

      if (var15) {
         var0.textGlow(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var11 + a,
            var2,
            var4 + 0.5F,
            7.5F,
            a(19136, 8706477009628355924L ^ var8),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.0F,
            0.6F,
            1.6F
         );
      }

      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var11, var2, var4, 7.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "♥", var2 + var12 + 2.0F, var4, 7.5F, var13, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static void e(GfxAlphaDepth var0, RolesISO885914.l var1, short var2, float var3, int var4, float var5, float var6, char var7) {
      long var8 = (long)var2 << 48 | (long)var4 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      long var10001 = var8 ^ 106284969932145L;
      int var10 = (int)((var8 ^ 106284969932145L) >>> 48);
      int var11 = (int)((var8 ^ 106284969932145L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      float var13 = var5 - 2.0F;
      var0.pushClip(0.0F, 0.0F, var3, var5, var6);
      var0.rect(0.0F, var13, var3, 2.0F, a(32502, 1833631417563661518L ^ var8));
      x(var0, var1, 0.0F, (char)var10, var13, var3, (short)var11, var12, 2.0F, 0.0F);
      var0.popClip();
   }

   private static void P(GfxAlphaDepth var0, RolesISO885914.l var1, float var2, float var3, float var4, long var5) {
      long var10001 = var5 ^ 86628242699616L;
      int var7 = (int)((var5 ^ 86628242699616L) >>> 48);
      int var8 = (int)((var5 ^ 86628242699616L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      float var10 = 1.6F;
      float var10005 = var10 / 2.0F;
      short var10010 = 28166;
      long var10011 = 2497664851037541391L ^ var5;
      var0.shadow(var2, var3, var4, var10, var10005, 3.0F, 0.0F, 0.0F, 0.5F, 1711276032);
      var10005 = var10 / 2.0F;
      short var10006 = 29162;
      long var10007 = 5967626068743900141L ^ var5;
      var0.roundRect(var2, var3, var4, var10, var10005, 1090519039);
      x(var0, var1, var2, (char)var7, var3, var4, (short)var8, var9, var10, var10 / 2.0F);
   }

   private static void x(GfxAlphaDepth var0, RolesISO885914.l var1, float var2, char var3, float var4, float var5, short var6, int var7, float var8, float var9) {
      long var10;
      boolean var12;
      float var13;
      float var10000;
      label54: {
         var10 = (long)var3 << 48 | (long)var6 << 48 >>> 16 | (long)var7 << 32 >>> 32;
         var13 = RolesHelper_G.clamp01(var1.T);
         float var14 = RolesHelper_G.clamp01(var1.a);
         var12 = false;
         var10000 = var14;
         float var10001 = var13;
         if (!var12) {
            if (var14 > var13 + 0.003F) {
               var0.roundRect(var2, var4, var5 * var14, var8, var9, dev.purxiy.ui.theme.ThemeUniforms.tint(a(4407, 5425952009080643144L ^ var10)));
            }

            var10000 = var13;
            if (var12) {
               break label54;
            }

            var10001 = 0.002F;
         }

         if (var10000 > var10001) {
            float var15 = Math.max(var8, var5 * var13);
            int var10007 = ((var1.W) ? 1 : 0);
            if (!var12) {
               var10007 = var1.W ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.INDIGO;
            }

            int var10008 = ((var1.W) ? 1 : 0);
            if (!var12) {
               var10008 = var1.W ? a(20045, 3201728352366969146L ^ var10) : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
            }

            var0.roundRectGradient(var2, var4, var15, var8, var9, 0.0F, var10007, var10008);
            var0.roundRectCorners(
               var2,
               var4,
               var15,
               var8,
               var9,
               a(30377, 6077669630498634183L ^ var10),
               a(31, 2374065025701121919L ^ var10),
               a(7533, 2563760374621442574L ^ var10),
               a(20713, 418850764262236056L ^ var10)
            );
         }

         var10000 = RolesHelper_G.clamp01(var1.i);
      }

      float var17 = var10000;
      var10000 = var17;
      if (!var12) {
         float var19 = 0.003F;
         if (var3 >= 0) {
            if (!(var17 > 0.003F)) {
               return;
            }

            var10000 = var2;
            var19 = var5 * Math.min(var13, 1.0F - var17);
         }

         var10000 += var19;
      }

      float var16 = var10000;
      var0.roundRect(var16, var4, var5 * var17, var8, var9, a(26966, 2062922683741890098L ^ var10));
   }

   private static void B(GfxAlphaDepth var0, class_2960 var1, float var2, float var3, float var4, float var5, boolean var6, long var7) {
      boolean var9 = false;
      float var10006 = var6 ? 6.0F : 4.0F;
      int var11;
      if (var6) {
         short var10010 = 30338;
         long var10011 = 3294808706414113775L ^ var7;
         var11 = 1711276032;
      } else {
         short var12 = 12866;
         long var13 = 6851181862474954528L ^ var7;
         var11 = 1073741824;
      }

      GfxAlphaDepth var10;
      label36: {
         var0.shadow(var2, var3, var4, var4, var5, var10006, 0.0F, 0.0F, 1.0F, var11);
         boolean var10000 = false;
         if (var7 >= 1L) {
            if (false) {
               return;
            }

            var10 = var0;
            if (var7 < 1L) {
               break label36;
            }

            var10000 = A(var0, var1, var2, var3, var4, var5);
         }

         if (!var10000) {
            var0.roundRectGradient(
               var2,
               var3,
               var4,
               var4,
               var5,
               135.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.6F),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
            );
         }

         var10 = var0;
      }

      short var10007 = 3520;
      long var10008 = 329821669239392443L ^ var7;
      var10.roundRectOutline(var2, var3, var4, var4, var5, 1.0F, 788529151);
   }

   private static void v(GfxAlphaDepth var0, String var1, float var2, float var3, float var4, float var5, long var6, boolean var8) {
      if (var8) {
         short var10010 = 15360;
         long var10011 = 4089071505350276946L ^ var6;
         var0.shadow(var2, var3, var4, var4, var5, 6.0F, 0.0F, 0.0F, 1.0F, 1426063360);
      }

      var0.roundRectGradient(
         var2, var3, var4, var4, var5, 135.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.62F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
      );
      short var10007 = 4297;
      long var10008 = 4386398766482398084L ^ var6;
      var0.roundRectOutline(var2, var3, var4, var4, var5, 1.0F, 788529151);
      var0.icon(var1, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.62F, dev.purxiy.ui.theme.ThemePalette.TEXT);
   }

   private static boolean A(GfxAlphaDepth var0, class_2960 var1, float var2, float var3, float var4, float var5) {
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

   public static float measure(RolesISO885914.Inner_d var0) {
      long var1 = 133701674991992L;
      long var10001 = var1 ^ 43131960756391L;
      int var3 = (int)((var1 ^ 43131960756391L) >>> 32);
      int var4 = (int)((var1 ^ 43131960756391L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      if (g(var3, var4, var5, var0)) {
         RolesISO885914.Inner_d.a var10 = var0.r.getFirst();
         float var11 = var10.d.isEmpty() ? 0.0F : 4.5F + var10.amountWidth();
         var0.F = 15.0F;
         var0.k = 13.5F + var10.k.U + var11 + 7.0F;
         return var0.k;
      } else {
         float var6 = 0.0F;

         for (RolesISO885914.Inner_d.a var8 : var0.r) {
            float var9 = var8.d.isEmpty() ? 0.0F : 10.0F + var8.amountWidth();
            var6 = Math.max(var6, var8.k.U + var9);
         }

         if (var0.R > 0) {
            var6 = Math.max(var6, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var0.moreText(), 7.0F, 0.0F));
         }

         var0.F = 9.0F + (float)var0.r.size() * 12.0F + (var0.R > 0 ? 11.0F : 0.0F);
         var0.k = Math.max(64.0F, 13.5F + var6 + 7.0F);
         return var0.k;
      }
   }

   public static float height(RolesISO885914.Inner_d var0) {
      return var0.F;
   }

   public static void draw(GfxAlphaDepth var0, RolesISO885914.Inner_d var1, RolesISO885914.Inner_e var2, float var3, float var4) {
      boolean var25 = false;
      long var5 = 70894432780844L;
      long var10001 = var5 ^ 33920788761587L;
      int var7 = (int)((var5 ^ 33920788761587L) >>> 32);
      int var8 = (int)((var5 ^ 33920788761587L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var5 ^ 131852678632706L;
      long var12 = var5 ^ 3912480728311L;
      var10001 = var5 ^ 139404553605442L;
      int var14 = (int)((var5 ^ 139404553605442L) >>> 32);
      int var15 = (int)((var5 ^ 139404553605442L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      boolean var17 = var2 == RolesISO885914.Inner_e.o;
      boolean var18 = g(var7, var8, var9, var1);
      float var19 = var1.k;
      float var20 = var1.F;
      float var21 = var18 ? 5.5F : 7.0F;
      boolean var22 = false;

      for (RolesISO885914.Inner_d.a var24 : var1.r) {
         var22 |= var24.n;
      }

      var0.push();
      var0.translate(-var19 / 2.0F, -var20);
      if (!var17) {
         S(var0, var19, var20, var21, var10, var2, var3);
         if (var22) {
            A(var0, var14, (char)var15, var19, var20, var21, var4, var16);
         }
      }

      float var29 = var18 ? var20 / 2.0F : 10.5F;

      for (RolesISO885914.Inner_d.a _f_var25 : var1.r) {
         o(var0, 7.5F, var29, _f_var25, var12, var17, var4);
         if (var17) {
            _f_var25.k.drawShadow(var0, 13.5F, var29, 1.0F);
         }

         _f_var25.k.draw(var0, 13.5F, var29);
         if (!_f_var25.d.isEmpty()) {
            float var26 = 7.5F;
            float var27 = var18 ? 13.5F + _f_var25.k.U + 4.5F : var19 - 7.0F;
            dev.purxiy.gfx.font.FontMode2 var28 = var18 ? dev.purxiy.gfx.font.FontMode2.LEFT : dev.purxiy.gfx.font.FontMode2.RIGHT;
            if (var17) {
               var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var25.d, var27, var29 + 0.5F, var26, -1090519040, var28, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
            }

            var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var25.d, var27, var29, var26, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var28, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         var29 += 12.0F;
      }

      if (var1.R > 0) {
         float var32 = 7.0F;
         var29 -= 0.5F;
         if (var17) {
            var0.textGlow(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               var1.moreText(),
               13.5F,
               var29 + 0.5F,
               var32,
               -1090519040,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.0F,
               0.6F,
               1.6F
            );
         }

         var0.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var1.moreText(), 13.5F, var29, var32, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }

      var0.pop();
   }

   private static boolean g(int var0, int var1, int var2, RolesISO885914.Inner_d var3) {
      boolean var6 = false;
      return var3.r.size() == 1 && var3.R == 0;
   }

   private static void o(GfxAlphaDepth var0, float var1, float var2, RolesISO885914.Inner_d.a var3, long var4, boolean var6, float var7) {
      boolean var8 = false;
      if (var6) {
         short var10005 = 23594;
         long var10006 = 8539767929271515982L ^ var4;
         var0.softCircle(var1, var2, 2.5F, 4.0F, Integer.MIN_VALUE);
      }

      if (var3.n) {
         float var9 = 0.5F + 0.5F * (float)Math.sin((double)(var7 * 2.2F));
         var0.glowCircle(var1, var2, 2.2F, 5.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.35F + 0.25F * var9));
      }

      var0.circle(var1, var2, 2.1F, var3.c);
      float var10001 = var1 - 0.6F;
      float var10002 = var2 - 0.6F;
      short var10004 = 11086;
      long var10 = 8596196187148454953L ^ var4;
      var0.circle(var10001, var10002, 0.8F, 1509949439);
   }

   private static void A(GfxAlphaDepth var0, int var1, char var2, float var3, float var4, float var5, float var6, int var7) {
      long var8 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var7 << 48 >>> 48;
      var0.roundRectOutlineGradient(
         0.0F, 0.0F, var3, var4, var5, 1.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.55F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.3F)
      );
      boolean var10 = false;
      float var11 = var6 % 3.2F / 1.2F;
      float var10000 = var11;
      if (!var10) {
         float var10001 = 1.0F;
         if (var7 >= 0) {
            if (!(var11 < 1.0F)) {
               return;
            }

            var10000 = -16.0F;
            var10001 = (var3 + 32.0F) * AssetListener_U.SINE_IN_OUT.apply(var11);
         }

         var10000 += var10001;
      }

      float var12 = var10000;
      var0.pushClip(0.0F, 0.0F, var3, var4, var5);
      var0.push();
      var0.translate(var12, var4 / 2.0F);
      var0.rotate(0.35F);
      var0.glow(
         -5.0F,
         -var4,
         10.0F,
         var4 * 2.0F,
         5.0F,
         12.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(13268, 1554490882380554508L ^ var8)), 0.16F * (float)Math.sin(Math.PI * (double)var11))
      );
      var0.pop();
      var0.popClip();
   }

   private static void S(GfxAlphaDepth var0, float var1, float var2, float var3, long var4, RolesISO885914.Inner_e var6, float var7) {
      boolean var8 = false;
      if (!(var7 <= 0.01F)) {
         int var9;
         GfxAlphaDepth var10000;
         float var10001;
         float var10002;
         float var10003;
         float var10004;
         float var10005;
         label23: {
            label27: {
               var10000 = var0;
               var10001 = 0.0F;
               var10002 = 0.0F;
               var10003 = var1;
               var10004 = var2;
               if (var4 >= 1L) {
                  short var10010 = 20047;
                  long var10011 = 4871809659262949586L ^ var4;
                  var0.shadow(0.0F, 0.0F, var1, var2, var3, 9.0F, 0.0F, 0.0F, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.24F * var7));
                  if (var6 != RolesISO885914.Inner_e.G) {
                     short var10 = 6762;
                     long var12 = 2032890751764008181L ^ var4;
                     var0.roundRect(0.0F, 0.0F, var1, var2, var3, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995), 0.86F * var7));
                     break label27;
                  }

                  var10000 = var0;
                  var10001 = 0.0F;
                  var10002 = 0.0F;
                  var10003 = var1;
                  var10004 = var2;
               }

               var10005 = var3;
               short var10006 = 29631;
               long var10007 = 6033120391285237025L ^ var4;
               var9 = dev.purxiy.ui.theme.ThemeUniforms.tint(-16119788);
               if (var4 < 0L) {
                  break label23;
               }

               var10000.glass(var10001, var10002, var10003, var10004, var3, dev.purxiy.gfx.GfxHelper_L.withAlpha(var9, 0.62F), var7, 1.15F, 0.012F);
            }

            var10000 = var0;
            var10001 = 0.0F;
            var10002 = 0.0F;
            var10003 = var1;
            var10004 = var2;
            var10005 = var3;
            short var11 = 15669;
            long var13 = 1437370556299062169L ^ var4;
            var9 = dev.purxiy.gfx.GfxHelper_L.fade(352321535, var7);
         }

         int var14 = 17866;
         long var10008 = 6317433577365394256L ^ var4;
         var14 = dev.purxiy.gfx.GfxHelper_L.fade(184549375, var7);
         short var16 = 20713;
         long var10009 = 418852180344686204L ^ var4;
         short var19 = 20713;
         long var22 = 418852180344686204L ^ var4;
         var10000.roundRectCorners(var10001, var10002, var10003, var10004, var10005, var9, var14, 16777215, 16777215);
         short var17 = 22365;
         var10009 = 738876757620900309L ^ var4;
         int var18 = dev.purxiy.gfx.GfxHelper_L.fade(654311423, var7);
         short var21 = 30901;
         var22 = 6776482763446709815L ^ var4;
         var0.roundRectOutlineGradient(0.0F, 0.0F, var1, var2, var3, 1.0F, 90.0F, var18, dev.purxiy.gfx.GfxHelper_L.fade(150994943, var7));
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "\u0017♵".toCharArray();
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
               var10006 = 55;
               break;
            case 1:
               var10006 = 16;
               break;
            case 2:
               var10006 = 47;
               break;
            case 3:
               var10006 = 66;
               break;
            case 4:
               var10006 = 114;
               break;
            case 5:
               var10006 = 77;
               break;
            default:
               var10006 = 47;
         }
      } else {
         var54 = var10001;
         var31 = var10003;
         if (var10003 <= var8) {
            String var74 = new String(var10001).intern();
            byte var44 = -1;
            a = var74;
            long var9 = 42894817155284L;
            long[] var14 = new long[34];
            int var11 = 0;
            String var12 = "w\u0014w×oÙ2\u0083ò\u008b\u009bÁ\u0085\u00987qüÌ\u007fMbÃ\u0007CMOAü\u008f¯Ó#\u0003¦cÞ/\tqÐeÍVUìèk1³µè/tÛP&\u0087-\u001c\u0099\u0004Òåq!ÆcÉ\u008aO¦\u009es|#°ð5\u000b7ÍlàmÊ./þÕ#J\u0000\u0082_;ï7ä×Q\fPbV°Z·;\u001bÿ·!Æ¸¬O\u008a\f^2Þ&y'î¢×lj\u0003\nÁÜÓ±0:øp;A\u0090\u0097((øÓÂ\t\u008d\"Ï[¥ÂfÎ&Ê\u001a®Æ{\u0097´Á2I\u0092%\u0014_F3\u0004¶$\u0083Mé\u0003=cU4X\u0092¼\u009cF\u000e¾\u0085\u007flRéÛ6X.!k\u000f¹\u0017öyª\u0083\u009c\u0096\u0019È\u0013¬Ï\u009895V\u0084\u0015%\u0093òøùÜA+UâÑ \u0088\u008d«\u0005Ale³¡ÎY\u008dÙ\u00ad\u000eí\u0096Yö\u009dx";
            int var13 = "w\u0014w×oÙ2\u0083ò\u008b\u009bÁ\u0085\u00987qüÌ\u007fMbÃ\u0007CMOAü\u008f¯Ó#\u0003¦cÞ/\tqÐeÍVUìèk1³µè/tÛP&\u0087-\u001c\u0099\u0004Òåq!ÆcÉ\u008aO¦\u009es|#°ð5\u000b7ÍlàmÊ./þÕ#J\u0000\u0082_;ï7ä×Q\fPbV°Z·;\u001bÿ·!Æ¸¬O\u008a\f^2Þ&y'î¢×lj\u0003\nÁÜÓ±0:øp;A\u0090\u0097((øÓÂ\t\u008d\"Ï[¥ÂfÎ&Ê\u001a®Æ{\u0097´Á2I\u0092%\u0014_F3\u0004¶$\u0083Mé\u0003=cU4X\u0092¼\u009cF\u000e¾\u0085\u007flRéÛ6X.!k\u000f¹\u0017öyª\u0083\u009c\u0096\u0019È\u0013¬Ï\u009895V\u0084\u0015%\u0093òøùÜA+UâÑ \u0088\u008d«\u0005Ale³¡ÎY\u008dÙ\u00ad\u000eí\u0096Yö\u009dx"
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
                           short var24 = 13522;
                           K = -41852;
                           byte var25 = 10;
                           r = -30116;
                           short var26 = 5280;
                           P = -1711290648;
                           short var27 = 15392;
                           j = -11654;
                           short var28 = 24115;
                           n = 4;
                           break label71;
                        }
                        break;
                     default:
                        var23[var46] = var80;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "Ü£@ÜÙ\u000f\u009b\u009cK;\u0090Pã×Ø^";
                        var13 = "Ü£@ÜÙ\u000f\u009b\u009cK;\u0090Pã×Ø^".length();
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
               var10006 = 55;
               break;
            case 1:
               var10006 = 16;
               break;
            case 2:
               var10006 = 47;
               break;
            case 3:
               var10006 = 66;
               break;
            case 4:
               var10006 = 114;
               break;
            case 5:
               var10006 = 77;
               break;
            default:
               var10006 = 47;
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
                  var10006 = 55;
                  break;
               case 1:
                  var10006 = 16;
                  break;
               case 2:
                  var10006 = 47;
                  break;
               case 3:
                  var10006 = 66;
                  break;
               case 4:
                  var10006 = 114;
                  break;
               case 5:
                  var10006 = 77;
                  break;
               default:
                  var10006 = 47;
            }
         } else {
            if (var31 <= var8) {
               String var71 = new String(var54).intern();
               byte var35 = -1;
               a = var71;
               long var0 = 42894817155284L;
               long[] var6 = new long[34];
               int var3 = 0;
               String var4 = "w\u0014w×oÙ2\u0083ò\u008b\u009bÁ\u0085\u00987qüÌ\u007fMbÃ\u0007CMOAü\u008f¯Ó#\u0003¦cÞ/\tqÐeÍVUìèk1³µè/tÛP&\u0087-\u001c\u0099\u0004Òåq!ÆcÉ\u008aO¦\u009es|#°ð5\u000b7ÍlàmÊ./þÕ#J\u0000\u0082_;ï7ä×Q\fPbV°Z·;\u001bÿ·!Æ¸¬O\u008a\f^2Þ&y'î¢×lj\u0003\nÁÜÓ±0:øp;A\u0090\u0097((øÓÂ\t\u008d\"Ï[¥ÂfÎ&Ê\u001a®Æ{\u0097´Á2I\u0092%\u0014_F3\u0004¶$\u0083Mé\u0003=cU4X\u0092¼\u009cF\u000e¾\u0085\u007flRéÛ6X.!k\u000f¹\u0017öyª\u0083\u009c\u0096\u0019È\u0013¬Ï\u009895V\u0084\u0015%\u0093òøùÜA+UâÑ \u0088\u008d«\u0005Ale³¡ÎY\u008dÙ\u00ad\u000eí\u0096Yö\u009dx";
               int var5 = "w\u0014w×oÙ2\u0083ò\u008b\u009bÁ\u0085\u00987qüÌ\u007fMbÃ\u0007CMOAü\u008f¯Ó#\u0003¦cÞ/\tqÐeÍVUìèk1³µè/tÛP&\u0087-\u001c\u0099\u0004Òåq!ÆcÉ\u008aO¦\u009es|#°ð5\u000b7ÍlàmÊ./þÕ#J\u0000\u0082_;ï7ä×Q\fPbV°Z·;\u001bÿ·!Æ¸¬O\u008a\f^2Þ&y'î¢×lj\u0003\nÁÜÓ±0:øp;A\u0090\u0097((øÓÂ\t\u008d\"Ï[¥ÂfÎ&Ê\u001a®Æ{\u0097´Á2I\u0092%\u0014_F3\u0004¶$\u0083Mé\u0003=cU4X\u0092¼\u009cF\u000e¾\u0085\u007flRéÛ6X.!k\u000f¹\u0017öyª\u0083\u009c\u0096\u0019È\u0013¬Ï\u009895V\u0084\u0015%\u0093òøùÜA+UâÑ \u0088\u008d«\u0005Ale³¡ÎY\u008dÙ\u00ad\u000eí\u0096Yö\u009dx"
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
                              short var18 = 13522;
                              K = -41852;
                              byte var19 = 10;
                              r = -30116;
                              short var20 = 5280;
                              P = -1711290648;
                              short var21 = 15392;
                              j = -11654;
                              short var22 = 24115;
                              n = 4;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var37] = var78;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "Ü£@ÜÙ\u000f\u009b\u009cK;\u0090Pã×Ø^";
                           var5 = "Ü£@ÜÙ\u000f\u009b\u009cK;\u0090Pã×Ø^".length();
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
                  var10006 = 55;
                  break;
               case 1:
                  var10006 = 16;
                  break;
               case 2:
                  var10006 = 47;
                  break;
               case 3:
                  var10006 = 66;
                  break;
               case 4:
                  var10006 = 114;
                  break;
               case 5:
                  var10006 = 77;
                  break;
               default:
                  var10006 = 47;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 418;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   public static final class Inner_d {
      public final List<RolesISO885914.Inner_d.a> r = new ArrayList<>(4);
      public int R;
      float k;
      float F;
      private int e = -1;
      private String a = "";
      private static final String b;

      String moreText() {
         if (this.e != this.R) {
            this.e = this.R;
            this.a = "+" + this.R + b;
         }

         return this.a;
      }
      static {
         _vf_static: {
         char[] var10001 = "|nC\u0019j".toCharArray();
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
               case 0 -> 92;
               case 1 -> 3;
               case 2 -> 44;
               case 3 -> 107;
               case 4 -> 15;
               case 5 -> 89;
               default -> 113;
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

      public static final class a {
         public dev.purxiy.features.roles.RolesISO885913 k;
         public String d = "";
         public int c = -4936494;
         public boolean n;
         private float O = -1.0F;

         float amountWidth() {
            if (this.O < 0.0F) {
               this.O = this.d.isEmpty() ? 0.0F : dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(this.d, 7.5F, 0.0F);
            }

            return this.O;
         }
      }
   }

   public static enum Inner_e {
      G(),
      y(),
      o;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "|\u00176F\u007f\u0014\u0005\u0005v\u00129\\a\u0005b\u00114Fv";
         int var5 = "|\u00176F\u007f\u0014\u0005\u0005v\u00129\\a\u0005b\u00114Fv".length();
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
                     case 0 -> 49;
                     case 1 -> 94;
                     case 2 -> 120;
                     case 3 -> 15;
                     case 4 -> 50;
                     case 5 -> 85;
                     default -> 73;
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

   public static final class l {
      public dev.purxiy.features.roles.RolesISO885913 t;
      @Nullable
      public dev.purxiy.features.roles.RolesISO885913 s;
      @Nullable
      public class_2960 j;
      @Nullable
      public String B;
      public int J;
      public float T;
      public float a;
      public float i;
      public float O;
      public boolean m;
      public float U;
      public boolean W;
      float d;
      float r;

      public float width() {
         return this.d;
      }
   }
}
