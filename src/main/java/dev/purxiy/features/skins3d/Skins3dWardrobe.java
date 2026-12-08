package dev.purxiy.features.skins3d;

import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import java.util.Locale;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import javax.annotation.Nullable;

public final class Skins3dWardrobe {
   private static final int M;
   private static final float x = 36.0F;
   private static final float U = 236.0F;
   private static final float o = 12.0F;
   private static final float g = 156.0F;
   private static final float m = 7.0F;
   private static final float I = 34.0F;
   private static final float r = 30.0F;
   public static final float p = 474.0F;
   private static final SkinPreset[] A;
   static final float B = 0.38F;
   private static final float n = 32.0F;
   private static final Skins3dPipeline S;
   private static final Skins3dPipeline[] c;
   private final Skins3DModule G;
   private final dev.purxiy.core.asset.AssetHelper_O[] R;
   private final dev.purxiy.core.asset.AssetHelper_O[] a;
   private final dev.purxiy.core.asset.AssetHelper_O Y;
   private final dev.purxiy.core.asset.AssetHelper_O E;
   private final float[] f;
   private final Skins3dPipeline.q C;
   private final Skins3dPipeline.q T;
   private final Skins3dPipeline.Inner_m W;
   private final Skins3dPipeline.Inner_m v;
   private float L;
   private float P;
   private float V;
   private float e;
   private boolean i;
   private boolean s;
   private float J;
   private float Z;
   private float t;
   private float H;
   private float y;
   @Nullable
   private SkinPreset d;
   private static final String[] b;
   private static final String[] h;
   private static final long[] j;
   private static final Integer[] k;

   public Skins3dWardrobe(Skins3DModule var1) {
      this.R = new dev.purxiy.core.asset.AssetHelper_O[A.length + 1];
      this.a = new dev.purxiy.core.asset.AssetHelper_O[A.length];
      this.Y = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.E = new dev.purxiy.core.asset.AssetHelper_O(1.0F, 120.0F, 20.0F);
      this.f = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F};
      this.C = new Skins3dPipeline.q();
      this.T = new Skins3dPipeline.q();
      this.W = new Skins3dPipeline.Inner_m();
      this.v = new Skins3dPipeline.Inner_m();
      this.J = 0.38F;
      this.G = var1;

      for (int var2 = 0; var2 < this.R.length; var2++) {
         this.R[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      for (int var3 = 0; var3 < A.length; var3++) {
         this.a[var3] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      this.v.i = 18.0F;
      this.v.J = 9.0F;
      this.v.S = 0.42F;
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 111610256569617L;
      long var8 = var6 ^ 72463068357382L;
      int var10 = (int)((var6 ^ 30182312264682L) >>> 48);
      long var11 = (var6 ^ 30182312264682L) << 16 >>> 16;
      long var13 = var6 ^ 137787160630456L;
      long var15 = var6 ^ 21686888980423L;
      long var17 = var6 ^ 71613802919762L;
      this.L = var2;
      this.P = var3;
      this.V = var4;
      this.i = var5 && !var1.masked();
      float var19 = Math.min(var1.dt, 0.1F);
      this.e += var19;
      dev.purxiy.gfx.GfxAlphaDepth var20 = var1.canvas;
      SkinPreset var21 = this.G.preset();
      SkinPreset var22 = this.d != null ? this.d : var21;
      class_8685 var23 = Skins3dDrawn.own();
      int var10002 = 1236383310 + (char)-30099;
      var20.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var10002 = A.length;
      var20.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var10002 + " skins", var2 + var4, var3 + 12.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.TOP
      );
      this.C(var1, var20, var2, var15, var3 + 36.0F, var4, var22, var23, var19);
      float var24 = (var4 - (float)(A.length - 1) * 7.0F) / (float)A.length;
      float var25 = var3 + 36.0F + 236.0F + 12.0F;
      SkinPreset var26 = null;
      float var27 = this.G.b.floatValue();

      for (int var28 = 0; var28 < A.length; var28++) {
         SkinPreset var29 = A[var28];
         float var30 = var2 + (float)var28 * (var24 + 7.0F);
         boolean var31 = this.i && var1.hover(this.R[var28], var30, var25, var24, 156.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float var32 = this.R[var28].target(var31 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         if (var31) {
            var26 = var29;
         }

         boolean var33 = var29 == var21;
         var20.roundRect(
            var30,
            var25,
            var24,
            156.0F,
            10.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var33 ? 0.1F : 0.025F) + var32 * 0.04F)
         );
         float var34 = 126.0F;
         var20.pushClip(var30 + 2.0F, var25 + 2.0F, var24 - 4.0F, var34 - 2.0F, 8.0F);
         var20.roundRectGradient(
            var30 + 2.0F, var25 + 2.0F, var24 - 4.0F, var34 - 2.0F, 8.0F, 90.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15068112), dev.purxiy.ui.theme.ThemeUniforms.tint(-15988202)
         );
         float var35 = var25 + var34 - 12.0F;
         var20.glowCircle(
            var30 + var24 / 2.0F,
            var35 - var34 * 0.34F,
            var24 * 0.22F,
            var24 * 0.62F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(var29.y, 0.08F + 0.12F * var32 + (var33 ? 0.06F : 0.0F))
         );
         var20.push();
         var20.translate(var30 + var24 / 2.0F, var35);
         var20.scale(1.0F, 0.26F);
         var20.softCircle(0.0F, 0.0F, var24 * 0.26F, var24 * 0.16F, -1610414840);
         var20.pop();
         class_2960 var36 = var29 == SkinPreset.n ? (var23 == null ? null : var23.comp_1626().comp_3627()) : var29.texture();
         if (var36 != null) {
            float var37 = this.a[var28].target(var31 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var38 = 0.55F * (float)(A.length / 2 - var28) / ((float)A.length / 2.0F);
            this.T.T = var38 * (1.0F - var37) + 0.08F * (float)Math.sin((double)(this.e * 0.9F + (float)var28)) * var37;
            this.T.N = this.e + (float)var28 * 0.7F;
            this.T.V = 0.12F * (float)Math.sin((double)(this.e * 0.5F + (float)var28 * 1.3F)) * (1.0F - var37);
            this.T.v = 0.04F;
            this.T.n = var32 * 1.2F;
            this.T.i = 0.0F;
            this.T.build(this.H(var29, var17));
            this.v.m = var29.y;
            this.v.N = var32;
            float var39 = var34 * 0.8F;
            float var40 = var39 / 33.0F;
            boolean var41 = c[var28]
               .draw(
                  var20,
                  var36,
                  M(var29, (char)var10, var23, var11),
                  null,
                  false,
                  this.T,
                  this.v,
                  var27,
                  var30 + 2.0F,
                  var25 + 2.0F,
                  var24 - 4.0F,
                  var34 - 2.0F,
                  var40 * this.H(var29, var17).scale(this.h(var8, var29)),
                  12.0F
               );
            if (!var41) {
               M(var20, var30 + var24 / 2.0F, var35, var40, var13);
            }
         }

         var20.popClip();
         var20.roundRectOutline(
            var30,
            var25,
            var24,
            156.0F,
            10.0F,
            var33 ? 1.3F : 1.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var33 ? 0.72F : 0.12F + var32 * 0.2F)
         );
         float var43 = var20.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var29.N, 10.5F);
         float var44 = var43 > var24 - 10.0F ? Math.max(8.6F, 10.5F * (var24 - 10.0F) / var43) : 10.5F;
         var20.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var29.N,
            var30 + var24 / 2.0F,
            var25 + 156.0F - 15.0F - 1.0F,
            var44,
            var24 - 8.0F,
            var33 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var32),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         if (var33) {
            var20.circle(var30 + var24 - 12.0F, var25 + 12.0F, 5.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
            var10002 = -1236383310 + -31823;
            var20.icon("check", var30 + var24 - 12.0F, var25 + 12.0F, 8.0F, dev.purxiy.ui.theme.ThemePalette.BG_1);
         }
      }

      if (var26 != this.d && var26 != null) {
         this.Y.snap(0.6F);
      }

      this.d = var26;
      float var42 = var3 + 474.0F - 17.0F;
      var20.circle(var2 + 3.0F, var42, 2.5F, var22.y);
      var20.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var22.c, var2 + 14.0F, var42, 10.5F, var4 - 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void C(
      dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, long var4, float var6, float var7, @Nullable SkinPreset var8, class_8685 var9, float var10
   ) {
      class_8685 var62 = null;
      boolean var69 = false;
      dev.purxiy.core.asset.AssetHelper_O var70 = null;
      Skins3dPipeline var71 = null;
      int var72 = 0;
      String var76 = null;
      long var11 = var4 ^ 90566903905473L;
      int var13 = (int)((var4 ^ 9663698443309L) >>> 48);
      long var14 = (var4 ^ 9663698443309L) << 16 >>> 16;
      int var16 = (int)((var4 ^ 43241154886073L) >>> 56);
      long var17 = (var4 ^ 43241154886073L) << 8 >>> 8;
      int var19 = (int)((var4 ^ 8571390206190L) >>> 32);
      int var20 = (int)((var4 ^ 8571390206190L) << 32 >>> 32);
      long var21 = var4 ^ 49995071071107L;
      long var23 = var4 ^ 121944012999551L;
      long var25 = var4 ^ 90815944255637L;
      int var10007 = 6483;
      long var10008 = 2390290812617586546L ^ var4;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14870991);
      short var105 = 29715;
      long var10009 = 7644966723879180854L ^ var4;
      var2.roundRectGradient(var3, var6, var7, 236.0F, 12.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995));
      short var106 = 16145;
      var10009 = 8011562979201765687L ^ var4;
      var2.roundRectOutline(var3, var6, var7, 236.0F, 12.0F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
      var2.pushClip(var3 + 1.0F, var6 + 1.0F, var7 - 2.0F, 234.0F, 11.0F);
      float var28 = var3 + var7 / 2.0F;
      float var29 = 174.64F;
      float var30 = var29 / 33.0F;
      float var31 = 30.0F;
      float var32 = var6 + 236.0F - var31;
      boolean var27 = false;
      float var33 = 0.85F + 0.15F * (float)Math.sin((double)(this.e * 0.9F));
      float var34 = this.Y.target(0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
      var2.glowCircle(var28, var32 - var29 * 0.5F, var29 * 0.24F, var29 * 0.62F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8.y, (0.15F + 0.12F * var34) * var33));
      int var35 = 0;

      float var77;
      float var84;
      float var10000;
      while (true) {
         short var10001 = 6247;
         long var10002 = 446972378104657484L ^ var4;
         if (var35 < 16) {
            float var36 = var3 + 14.0F + A((byte)var16, var35 * 3, var17) * (var7 - 28.0F);
            float var37 = var6 + 8.0F + A((byte)var16, var35 * 3 + 1, var17) * 177.0F;
            var10000 = 0.5F;
            var77 = 0.5F;
            var84 = (float)Math.sin((double)(this.e * (0.7F + A((byte)var16, var35 * 3 + 2, var17)) + (float)var35));
            if (var27) {
               break;
            }

            float var38 = 0.5F + 0.5F * var84;
            short var10006 = 9484;
            long var104 = 424679938081606438L ^ var4;
            var2.circle(var36, var37, 0.6F + A((byte)var16, var35 * 7, var17) * 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.08F + 0.25F * var38));
            var35++;
            if (!var27) {
               continue;
            }
         }

         var10000 = var7 * 0.3F;
         var77 = var29;
         var84 = 0.42F;
         break;
      }

      float var55 = Math.min(var10000, var77 * var84);
      var2.push();
      var2.translate(var28, var32);
      var2.scale(1.0F, 0.24F);
      float var10003 = var55 * 0.55F;
      float var10004 = var55 * 0.5F;
      short var10005 = 9339;
      long var100 = 2862425014199405140L ^ var4;
      var2.softCircle(0.0F, 0.0F, var10003, var10004, -1341979384);
      var10005 = 14270;
      var100 = 7209936631969995155L ^ var4;
      var2.ring(0.0F, 0.0F, var55, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.22F + 0.2F * var34));
      float var56 = ((float)Math.toDegrees((double)(-this.J)) % 360.0F + 360.0F) % 360.0F;
      var2.arc(0.0F, 0.0F, var55, 1.3F, var56, 60.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8.y, 0.7F));
      var2.pop();
      this.H = Math.max(0.0F, this.H - var10);
      float var57 = this.J;
      Skins3dWardrobe var63 = this;
      if (!var27) {
         label143:
         if (!this.s) {
            var10000 = this.y;
            if (!var27) {
               if (this.y > 0.0F) {
                  float var58 = Math.min(this.y, var10 * (2.5F + this.y * 2.2F));
                  this.J += var58;
                  this.y -= var58;
                  if (!var27) {
                     break label143;
                  }
               }

               this.y = 0.0F;
               var10000 = 0.38F + 0.34F * (float)Math.sin((double)(this.e * 0.32F));
            }

            float var59;
            label149: {
               var59 = var10000;
               var10000 = this.H;
               if (!var27) {
                  if (this.H > 0.0F) {
                     var10000 = 0.0F;
                     break label149;
                  }

                  var10000 = 1.0F;
               }

               var10000 -= (float)Math.exp((double)(-var10 * 1.6F));
            }

            float var39 = var10000;
            this.J = this.J + X(var59 - this.J, var19, var20) * var39;
         }

         var63 = this;
      }

      var84 = var10;
      if (!var27) {
         var84 = var10 > 0.0F ? (this.J - var57) / var10 : 0.0F;
      }

      var63.Z = var63.Z + (var84 - this.Z) * Math.min(1.0F, var10 * 6.0F);
      short var67 = 24044;
      this.C.T = this.J;
      long var78 = 9209268624324735941L ^ var4;
      this.C.N = this.e;
      this.C.V = 0.18F * (float)Math.sin((double)(this.e * 0.45F));
      this.C.v = 0.05F;
      float var60 = 3.5F * (float)Math.sin((double)(this.e * 1.15F)) + 1.5F * (float)Math.sin((double)(this.e * 2.6F + 1.0F));
      this.C.p = 9.0F + var60 + Math.min(28.0F, Math.abs(this.Z) * 9.0F);
      float var61 = this.E.target(this.h(var11, var8)).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
      SkinPreset.Inner_b var40 = this.H(var8, var25);
      float[] var68 = new float[]{var40.headWidth(), var40.headHeight(), var40.headDepth(), var40.bodyWidth(), var40.bodyDepth(), var40.legWidth(), 0.0F};
      short var86 = 12235;
      long var92 = 5291110973253665251L ^ var4;
      var68[6] = var40.legDepth();
      float[] var41 = var68;
      float var42 = 1.0F - (float)Math.exp((double)(-var10 * 9.0F));
      int var43 = 0;

      while (true) {
         if (var43 < this.f.length) {
            this.f[var43] = this.f[var43] + (var41[var43] - this.f[var43]) * var42;
            if (var27) {
               break;
            }

            var43++;
            if (!var27) {
               continue;
            }
         }

         this.C.Y = this.f[0];
         this.C.C = this.f[1];
         this.C.J = this.f[2];
         this.C.q = this.f[3];
         this.C.E = this.f[4];
         this.C.w = this.f[5];
         short var87 = 8407;
         long var93 = 7144811638046969588L ^ var4;
         this.C.j = this.f[6];
         this.p(var2, var3, var7, var32, var30, var61, var8, var21);
         break;
      }

      label126: {
         label166: {
            var62 = var9 == null ? null : var8.dress(var9);
            var69 = this.i;
            if (!var27) {
               if (!this.i) {
                  break label166;
               }

               var69 = var1.hover(this.R[this.R.length - 1], var3, var6, var7, 236.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }

            if (var27) {
               break label126;
            }

            if (var69) {
               var69 = true;
               break label126;
            }
         }

         var69 = false;
      }

      label115: {
         label114: {
            boolean var44 = var69;
            var70 = this.R[this.R.length - 1];
            boolean var79 = var44;
            if (!var27) {
               if (var44) {
                  break label114;
               }

               var79 = this.s;
            }

            if (!var79) {
               var77 = 0.0F;
               break label115;
            }
         }

         var77 = 1.0F;
      }

      float var45;
      label106: {
         var45 = var70.target(var77).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         short var81 = 21809;
         long var88 = 3795598203222539037L ^ var4;
         this.W.m = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var8.y, 0.5F);
         this.W.N = var45 * 0.6F;
         if (var62 != null) {
            Object var97 = null;
            Object var94 = null;
            class_2960 var89 = null;
            label103: {
               var71 = S;
               var89 = var62.comp_1626().comp_3627();
               var94 = M(var8, (char)var13, var9, var14);
               class_8685 var96 = var62;
               if (!var27) {
                  var97 = null;
                  if (var62.comp_1627() == null) {
                     var97 = null;
                     break label103;
                  }

                  var96 = var62;
               }

               var97 = var96.comp_1627().comp_3627();
            }

            var72 = var71.draw(
               var2,
               var89,
               (Boolean)var94,
               (net.minecraft.class_2960)var97,
               MixinListener_YR.wears(var62),
               this.C,
               this.W,
               this.G.b.floatValue(),
               var3,
               var6,
               var7,
               236.0F,
               var30 * var61 * 32.0F / (24.0F + 8.0F * this.f[1]),
               var31
            ) ? 1 : 0;
            if (var27) {
               break label106;
            }

            if (var72 != 0) {
               var72 = 1;
               break label106;
            }
         }

         var72 = 0;
      }

      byte var46 = (byte)(var72);
      int var73 = var46;
      if (!var27) {
         if (var46 == 0) {
            M(var2, var28, var32, var30, var23);
         }

         var73 = var8.ordinal() + 1;
      }

      label92: {
         int var47 = var73;
         int var82 = 383904030 + 13915;
         int var90 = -383904030 + -26413;
         int var95 = (int)var4;
         String var48 = String.format(Locale.ROOT, "%02d / %s", var47, dev.purxiy.core.i18n.I18n.tr(var8.N).toUpperCase(Locale.ROOT));
         float var49 = var2.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var48, var3 + 14.0F, var6 + 17.0F, 8.6F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, 0.06F
         );
         String var50 = dev.purxiy.core.i18n.I18n.tr(var8.P).toUpperCase(Locale.ROOT);
         float var51 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var50, 7.4F, 0.08F) + 14.0F;
         float var52 = var3 + 14.0F + var49 + 8.0F;
         float var53 = var6 + 14.0F;
         var2.roundRect(var52, var53, var51, 15.0F, 7.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8.y, 0.16F));
         var2.roundRectOutline(var52, var53, var51, 15.0F, 7.5F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8.y, 0.4F));
         var2.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var50,
            var52 + var51 / 2.0F,
            var53 + 7.5F,
            7.4F,
            dev.purxiy.gfx.GfxHelper_L.lerp(var8.y, -1, 0.55F),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.08F
         );
         Skins3dWardrobe var74 = this;
         if (!var27) {
            if (!this.G.enabled()) {
               var76 = a(383904030 + 13910, 383904030 + 5874, (int)var4);
               break label92;
            }

            var74 = this;
         }

         if (var74.s) {
            int var75 = 383904030 + 13916;
            int var83 = -383904030 + -20091;
            int var91 = (int)var4;
            var76 = "Every angle";
         } else {
            var76 = a(383904030 + 13917, 383904030 + 29589, (int)var4);
         }
      }

      String var54 = var76;
      var10004 = var6 + 236.0F - 9.0F;
      float var108;
      int var102 = (var108 = var45 - 0.5F) == 0.0F ? 0 : (var108 < 0.0F ? -1 : 1);
      if (!var27) {
         var102 = var102 > 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      }

      var2.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, var54, var28, var10004, 9.0F, var102, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var2.popClip();
   }

   private void p(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, float var5, float var6, SkinPreset var7, long var8) {
      float var23 = 0.0F;
      boolean var25 = false;
      long var10 = var8 ^ 38830671132845L;
      float var13 = var2 + var3 - 26.0F;
      float var14 = var4 - 32.0F * var5;
      boolean var12 = false;
      float var15 = var4 - 32.0F * var5 * var6;
      int var10000 = 21809;
      long var10001 = 3795550478117574814L ^ var8;
      int var16 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.16F);
      var1.line(var13, var4, var13, Math.min(var14, var15) - 4.0F, 1.0F, var16);
      var1.line(var13 - 4.0F, var4, var13 + 4.0F, var4, 1.0F, var16);
      float var27;
      var10000 = (var27 = Math.abs(var6 - 1.0F) - 0.015F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
      if (!var12) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var17 = var10000;
      var10000 = var17;
      if (!var12) {
         if (var17 != 0) {
            float var24 = var13 - 4.0F;
            float var10003 = var13 + 4.0F;
            short var10006 = 21809;
            long var10007 = 3795550478117574814L ^ var8;
            var1.line(var24, var14, var10003, var14, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.3F));
            var1.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM, t(var10, 1.0F), var13 - 9.0F, var14, 8.4F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(var7.y, -1, 0.35F);
      }

      int var18;
      label56: {
         label55: {
            label54: {
               label62: {
                  var18 = var10000;
                  var1.line(var13 - 6.0F, var15, var13 + 6.0F, var15, 1.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var18, 0.9F));
                  var1.circle(var13, var15, 2.2F, var18);
                  var10000 = var17;
                  if (!var12) {
                     if (var17 == 0) {
                        break label55;
                     }

                     var23 = var15;
                     var25 = var12;
                     if (var8 <= 1L) {
                        break label54;
                     }

                     if (var12) {
                        break label62;
                     }

                     float var28;
                     var10000 = (var28 = Math.abs(var15 - var14) - 12.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
                  }

                  if (var10000 >= 0) {
                     break label55;
                  }

                  var23 = var15;
               }

               var25 = var12;
            }

            if (!var25) {
               float var26 = var14;
               if (var8 > 1L) {
                  if (var23 > var14) {
                     var23 = var14 + 12.0F;
                     break label56;
                  }

                  var23 = var14;
                  var26 = 12.0F;
               }

               var23 -= var26;
            }
            break label56;
         }

         var23 = var15;
      }

      float var19 = var23;
      var1.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, t(var10, var6), var13 - 9.0F, var19, 8.8F, var18, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static String t(long var0, float var2) {
      return String.format(Locale.ROOT, "%.2f m", 1.8F * var2);
   }

   private SkinPreset.Inner_b H(SkinPreset var1, long var2) {
      return this.G.M.enabled() ? var1.h : SkinPreset.Inner_b.P;
   }

   private float h(long var1, SkinPreset var3) {
      return this.G.M.enabled() ? var3.t : 1.0F;
   }

   private static void M(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, long var4) {
      float var10001 = var1 - 4.0F * var3;
      float var10002 = var2 - 32.0F * var3;
      float var10003 = 8.0F * var3;
      float var10004 = 8.0F * var3;
      short var10006 = 25943;
      long var10007 = 8087471390901354512L ^ var4;
      var0.roundRect(var10001, var10002, var10003, var10004, 3.0F, 587202559);
      var10001 = var1 - 4.0F * var3;
      var10002 = var2 - 24.0F * var3;
      var10003 = 8.0F * var3;
      var10004 = 24.0F * var3;
      var10006 = 24826;
      var10007 = 4001006813300147644L ^ var4;
      var0.roundRect(var10001, var10002, var10003, var10004, 3.0F, 385875967);
   }

   private static boolean M(SkinPreset var0, @Nullable char var1, class_8685 var2, long var3) {
      boolean var7 = false;
      return var0 == SkinPreset.n ? var2 != null && var2.comp_1629() == class_7920.field_41122 : var0.o;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.i && var3 == 0 && !(var1 < this.L) && !(var1 >= this.L + this.V)) {
         float var6 = var2 - this.P;
         if (var6 >= 36.0F && var6 < 272.0F) {
            this.s = true;
            this.t = var1;
            this.y = 0.0F;
            return true;
         } else {
            float var7 = 284.0F;
            if (!(var6 < var7) && !(var6 >= var7 + 156.0F)) {
               float var8 = (this.V - (float)(A.length - 1) * 7.0F) / (float)A.length;
               int var9 = (int)((var1 - this.L) / (var8 + 7.0F));
               if (var9 >= 0 && var9 < A.length && !(var1 - this.L - (float)var9 * (var8 + 7.0F) > var8)) {
                  SkinPreset var10 = A[var9];
                  if (this.G.preset() != var10) {
                     this.G.B.set(var10.N);
                     this.y = (float) (Math.PI * 2);
                     this.Y.snap(1.0F);
                  }

                  dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.s) {
         this.J = this.J + (var1 - this.t) * 0.012F;
         this.t = var1;
         this.H = 4.0F;
      }
   }

   public void mouseUp() {
      this.s = false;
   }

   private static float X(float var0, int var1, int var2) {
      float var6 = (float) (Math.PI * 2);
      boolean var5 = false;
      var0 %= var6;
      double var10000 = (double)var0;
      double var10001 = Math.PI;
      if (!var5) {
         if (var10000 > Math.PI) {
            return var0 - var6;
         }

         if (var5) {
            return var0;
         }

         var10000 = (double)var0;
         var10001 = -Math.PI;
      }

      return var10000 < var10001 ? var0 + var6 : var0;
   }

   private static float A(byte var0, int var1, long var2) {
      long var4 = (long)var0 << 56 | var2 << 8 >>> 8;
      int var6 = var1 * a(20459, 7631094389602261104L ^ var4);
      var6 ^= var6 >>> a(23762, 9184677385383316304L ^ var4);
      var6 *= a(678, 3464793805878908219L ^ var4);
      var6 ^= var6 >>> a(13347, 8520428929634329530L ^ var4);
      return (float)(var6 & a(388, 5354064993116608026L ^ var4)) / 65535.0F;
   }

   static void release() {
      S.release();

      for (Skins3dPipeline var3 : c) {
         var3.release();
      }

      dev.purxiy.features.skins3d.Skins3dPipeline.releaseMeshes();
   }
   static {
      long var13 = 57227516716445L;
      String[] var11 = new String[11];
      int var9 = 0;
      String var8 = "\u008fw\u008e\u0007N-(@\b@FS!õé_Ø\u0006\u000bgºXîv\b!f?-¸SP\u0093\t\u0006ðç\u008cy\u001c\u0094nÅ\u0006ÛÛ\\6\u000eK\fiO\u0014r>û3§\u00901ZB\u000b\u0092ñN4¨Ð\u009dR\u0099\u0011\u001d\u0006æï=\u0095ðA";
      int var10 = "\u008fw\u008e\u0007N-(@\b@FS!õé_Ø\u0006\u000bgºXîv\b!f?-¸SP\u0093\t\u0006ðç\u008cy\u001c\u0094nÅ\u0006ÛÛ\\6\u000eK\fiO\u0014r>û3§\u00901ZB\u000b\u0092ñN4¨Ð\u009dR\u0099\u0011\u001d\u0006æï=\u0095ðA"
         .length();
      char var7 = '\b';
      int var18 = -1;

      label80:
      while (true) {
         String var10000 = var8.substring(++var18, var18 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label75: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var36 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var12;
               } else {
                  var36 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label75;
                  }

                  var47 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var12 % 7) {
                     case 0 -> 79;
                     case 1 -> 14;
                     case 2 -> 125;
                     case 3 -> 1;
                     case 4 -> 126;
                     case 5 -> 106;
                     default -> 112;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var47 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var54 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var54;
                  if ((var18 += var7) >= var10) {
                     b = var11;
                     h = new String[11];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "a¹Y®%*ü\u0089\u001dÅz-ÌØ\u008e®$éÿ\u0080:z¹\u0017¹Á\u0002¤\u0013º\u0084j\u008a\u00965\u008a\u00016\u0019/\u0002²ë\u0083\r£{¡<\u0084\u0089\u0018\u0080£\u0000\u0017#\u0011ÚºÁN\u0097@P2ÃzÓÂ.\bÙþðr~Q\u0095D~\u0018ñP?ñ\u0081¹\f/\u009d\u0094>í\u0085¯W\u0093\u0094\u0090°§\\h\u0082hk\bEø\u009f¤Ë\u0001\u0082\u0016\u0019\u0090_\u0017\u001ax\u009d+|\u0014\u0003\u0089SÜ]@\u0086ì>w";
                     int var3 = "a¹Y®%*ü\u0089\u001dÅz-ÌØ\u008e®$éÿ\u0080:z¹\u0017¹Á\u0002¤\u0013º\u0084j\u008a\u00965\u008a\u00016\u0019/\u0002²ë\u0083\r£{¡<\u0084\u0089\u0018\u0080£\u0000\u0017#\u0011ÚºÁN\u0097@P2ÃzÓÂ.\bÙþðr~Q\u0095D~\u0018ñP?ñ\u0081¹\f/\u009d\u0094>í\u0085¯W\u0093\u0094\u0090°§\\h\u0082hk\bEø\u009f¤Ë\u0001\u0082\u0016\u0019\u0090_\u0017\u001ax\u009d+|\u0014\u0003\u0089SÜ]@\u0086ì>w"
                        .length();
                     int var0 = 0;

                     label54:
                     while (true) {
                        int var30 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var20 = var4;
                        var30 = var1++;
                        long var42 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var59 = var42 ^ var13;
                           switch (var55) {
                              case 0:
                                 var20[var30] = var59;
                                 if (var0 >= var3) {
                                    j = var4;
                                    k = new Integer[19];
                                    short var21 = 14802;
                                    M = -4222985;
                                    A = SkinPreset.values();
                                    int var44 = 1372433970 + (char)-24060;
                                    int var57 = 1372433970 + (char)-28430;
                                    int var60 = (int)var13;
                                    S = new Skins3dPipeline("wardrobe");
                                    c = new Skins3dPipeline[A.length];

                                    for (int var15 = 0; var15 < A.length; var15++) {
                                       int var61 = 1372433970 + (char)-24061;
                                       int var62 = -1372433970 + -27509;
                                       c[var15] = new Skins3dPipeline("line-up " + A[var15].x);
                                    }

                                    break label80;
                                 }
                                 break;
                              default:
                                 var20[var30] = var59;
                                 if (var0 < var3) {
                                    continue label54;
                                 }

                                 var2 = "\u009c9%KQ\u008f;Û\u009a\n\u0004eþ×}\u00ad";
                                 var3 = "\u009c9%KQ\u008f;Û\u009a\n\u0004eþ×}\u00ad".length();
                                 var0 = 0;
                           }

                           int var32 = var0;
                           var0 += 8;
                           var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var20 = var4;
                           var30 = var1++;
                           var42 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var18);
                  break;
               default:
                  var11[var9++] = var54;
                  if ((var18 += var7) < var10) {
                     var7 = var8.charAt(var18);
                     continue label80;
                  }

                  var8 = "}|k¢\u009b\u008cãÅ\u001cYÜµ\u0081a\u0005¯F\u007f»r\u0083\u0096\u0085\u0007\u0088\u008a6»\u0094\u0005\u00adaKê\u001a";
                  var10 = "}|k¢\u009b\u008cãÅ\u001cYÜµ\u0081a\u0005¯F\u007f»r\u0083\u0096\u0085\u0007\u0088\u008a6»\u0094\u0005\u00adaKê\u001a".length();
                  var7 = 29;
                  var18 = -1;
            }

            var10000 = var8.substring(++var18, var18 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 30123) & 65535;
      if (h[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 160;
            case 1 -> 181;
            case 2 -> 159;
            case 3 -> 180;
            case 4 -> 29;
            case 5 -> 118;
            case 6 -> 170;
            case 7 -> 17;
            case 8 -> 113;
            case 9 -> 96;
            case 10 -> 13;
            case 11 -> 68;
            case 12 -> 12;
            case 13 -> 138;
            case 14 -> 201;
            case 15 -> 242;
            case 16 -> 229;
            case 17 -> 216;
            case 18 -> 5;
            case 19 -> 65;
            case 20 -> 50;
            case 21 -> 97;
            case 22 -> 98;
            case 23 -> 221;
            case 24 -> 88;
            case 25 -> 49;
            case 26 -> 187;
            case 27 -> 51;
            case 28 -> 140;
            case 29 -> 213;
            case 30 -> 173;
            case 31 -> 81;
            case 32 -> 212;
            case 33 -> 33;
            case 34 -> 182;
            case 35 -> 161;
            case 36 -> 14;
            case 37 -> 112;
            case 38 -> 3;
            case 39 -> 72;
            case 40 -> 235;
            case 41 -> 10;
            case 42 -> 114;
            case 43 -> 22;
            case 44 -> 243;
            case 45 -> 9;
            case 46 -> 191;
            case 47 -> 211;
            case 48 -> 202;
            case 49 -> 185;
            case 50 -> 101;
            case 51 -> 84;
            case 52 -> 36;
            case 53 -> 225;
            case 54 -> 46;
            case 55 -> 236;
            case 56 -> 255;
            case 57 -> 27;
            case 58 -> 129;
            case 59 -> 26;
            case 60 -> 55;
            case 61 -> 107;
            case 62 -> 94;
            case 63 -> 119;
            case 64 -> 79;
            case 65 -> 135;
            case 66 -> 190;
            case 67 -> 250;
            case 68 -> 24;
            case 69 -> 146;
            case 70 -> 162;
            case 71 -> 95;
            case 72 -> 126;
            case 73 -> 247;
            case 74 -> 76;
            case 75 -> 158;
            case 76 -> 1;
            case 77 -> 237;
            case 78 -> 61;
            case 79 -> 169;
            case 80 -> 195;
            case 81 -> 80;
            case 82 -> 208;
            case 83 -> 136;
            case 84 -> 30;
            case 85 -> 16;
            case 86 -> 232;
            case 87 -> 105;
            case 88 -> 199;
            case 89 -> 193;
            case 90 -> 219;
            case 91 -> 231;
            case 92 -> 43;
            case 93 -> 200;
            case 94 -> 220;
            case 95 -> 40;
            case 96 -> 130;
            case 97 -> 7;
            case 98 -> 35;
            case 99 -> 62;
            case 100 -> 222;
            case 101 -> 217;
            case 102 -> 152;
            case 103 -> 153;
            case 104 -> 249;
            case 105 -> 54;
            case 106 -> 184;
            case 107 -> 139;
            case 108 -> 53;
            case 109 -> 34;
            case 110 -> 194;
            case 111 -> 226;
            case 112 -> 163;
            case 113 -> 89;
            case 114 -> 8;
            case 115 -> 233;
            case 116 -> 58;
            case 117 -> 134;
            case 118 -> 99;
            case 119 -> 177;
            case 120 -> 251;
            case 121 -> 203;
            case 122 -> 151;
            case 123 -> 77;
            case 124 -> 166;
            case 125 -> 37;
            case 126 -> 75;
            case 127 -> 39;
            case 128 -> 45;
            case 129 -> 31;
            case 130 -> 172;
            case 131 -> 234;
            case 132 -> 183;
            case 133 -> 44;
            case 134 -> 19;
            case 135 -> 67;
            case 136 -> 131;
            case 137 -> 149;
            case 138 -> 91;
            case 139 -> 93;
            case 140 -> 83;
            case 141 -> 120;
            case 142 -> 165;
            case 143 -> 157;
            case 144 -> 254;
            case 145 -> 109;
            case 146 -> 245;
            case 147 -> 124;
            case 148 -> 210;
            case 149 -> 227;
            case 150 -> 148;
            case 151 -> 125;
            case 152 -> 196;
            case 153 -> 132;
            case 154 -> 60;
            case 155 -> 52;
            case 156 -> 86;
            case 157 -> 133;
            case 158 -> 218;
            case 159 -> 239;
            case 160 -> 90;
            case 161 -> 74;
            case 162 -> 21;
            case 163 -> 92;
            case 164 -> 174;
            case 165 -> 20;
            case 166 -> 110;
            case 167 -> 11;
            case 168 -> 189;
            case 169 -> 111;
            case 170 -> 69;
            case 171 -> 102;
            case 172 -> 100;
            case 173 -> 156;
            case 174 -> 64;
            case 175 -> 207;
            case 176 -> 192;
            case 177 -> 28;
            case 178 -> 0;
            case 179 -> 178;
            case 180 -> 73;
            case 181 -> 142;
            case 182 -> 78;
            case 183 -> 70;
            case 184 -> 209;
            case 185 -> 42;
            case 186 -> 175;
            case 187 -> 122;
            case 188 -> 48;
            case 189 -> 223;
            case 190 -> 141;
            case 191 -> 82;
            case 192 -> 2;
            case 193 -> 32;
            case 194 -> 121;
            case 195 -> 106;
            case 196 -> 252;
            case 197 -> 115;
            case 198 -> 18;
            case 199 -> 15;
            case 200 -> 59;
            case 201 -> 205;
            case 202 -> 171;
            case 203 -> 56;
            case 204 -> 71;
            case 205 -> 253;
            case 206 -> 167;
            case 207 -> 23;
            case 208 -> 215;
            case 209 -> 47;
            case 210 -> 108;
            case 211 -> 57;
            case 212 -> 230;
            case 213 -> 224;
            case 214 -> 238;
            case 215 -> 176;
            case 216 -> 188;
            case 217 -> 38;
            case 218 -> 186;
            case 219 -> 85;
            case 220 -> 147;
            case 221 -> 25;
            case 222 -> 143;
            case 223 -> 128;
            case 224 -> 145;
            case 225 -> 179;
            case 226 -> 241;
            case 227 -> 123;
            case 228 -> 155;
            case 229 -> 154;
            case 230 -> 137;
            case 231 -> 228;
            case 232 -> 150;
            case 233 -> 41;
            case 234 -> 87;
            case 235 -> 214;
            case 236 -> 63;
            case 237 -> 103;
            case 238 -> 246;
            case 239 -> 144;
            case 240 -> 6;
            case 241 -> 248;
            case 242 -> 117;
            case 243 -> 198;
            case 244 -> 104;
            case 245 -> 204;
            case 246 -> 168;
            case 247 -> 116;
            case 248 -> 206;
            case 249 -> 66;
            case 250 -> 197;
            case 251 -> 164;
            case 252 -> 244;
            case 253 -> 127;
            case 254 -> 4;
            default -> 240;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         h[var3] = new String(var4).intern();
      }

      return h[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1279;
      if (k[var3] == null) {
         k[var3] = (int)(j[var3] ^ var1);
      }

      return k[var3];
   }
}
