package dev.purxiy.features.halo;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.GfxHelper_L;
import java.util.Locale;
import net.minecraft.class_6367;
import net.minecraft.class_8685;
import org.joml.Matrix4f;
import javax.annotation.Nullable;

public final class HaloWardrobe {
   private static final int q;
   private static final float s = 36.0F;
   private static final float S = 232.0F;
   private static final float N = 12.0F;
   private static final float h = 86.0F;
   private static final float D = 7.0F;
   private static final float O = 34.0F;
   private static final int t;
   private static final int W;
   public static final float u = 493.0F;
   private static final HaloDesign[] Q;
   private static final float m;
   private static final float j;
   private static final class_6367[] z;
   private final HaloModule F;
   private final dev.purxiy.core.asset.AssetHelper_O[] y;
   private final HaloPipeline2.r p;
   private final HaloHelper_H J;
   private final HaloISO885913 K;
   private final HaloISO885912 A;
   private final HaloISO885915 f;
   private final HaloPipeline P;
   private final HaloISO885912.s d;
   private final HaloISO885912.Inner_c r;
   private final HaloISO88591.Inner_k v;
   private final Matrix4f U;
   private final Matrix4f c;
   private final Matrix4f H;
   private final float[] Y;
   private float e;
   private float I;
   private float a;
   private float X;
   private long M;
   private boolean b;
   @Nullable
   private HaloDesign R;
   private static final String[] g;
   private static final String[] i;
   private static final long[] k;
   private static final Integer[] l;

   public HaloWardrobe(HaloModule var1) {
      this.y = new dev.purxiy.core.asset.AssetHelper_O[Q.length + 1];
      this.p = new HaloPipeline2.r();
      this.J = new HaloHelper_H();
      this.K = new HaloISO885913();
      this.A = new HaloISO885912();
      this.f = new HaloISO885915();
      this.P = new HaloPipeline();
      this.d = new HaloISO885912.s();
      this.r = new HaloISO885912.Inner_c();
      this.v = new HaloISO88591.Inner_k();
      this.U = new Matrix4f();
      this.c = new Matrix4f();
      this.H = new Matrix4f();
      this.Y = new float[7];
      this.F = var1;

      for (int var2 = 0; var2 < this.y.length; var2++) {
         this.y[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 39419541825570L;
      long var8 = var6 ^ 24605266752402L;
      long var10001 = var6 ^ 135038263589439L;
      int var10 = (int)((var6 ^ 135038263589439L) >>> 32);
      int var11 = (int)((var6 ^ 135038263589439L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      this.e = var2;
      this.I = var3;
      this.a = var4;
      this.b = var5 && !var1.masked();
      float var13 = Math.min(var1.dt, 0.1F);
      this.X += var13;
      dev.purxiy.gfx.GfxAlphaDepth var14 = var1.canvas;
      HaloDesign var15 = this.F.selected();
      HaloDesign var16 = this.R != null ? this.R : var15;
      if (this.R != null) {
         HaloDrawn.tryOn(this.R);
      }

      int var17 = HaloDrawn.colour();
      int var10002 = 332000310 - 1940;
      var14.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var10002 = Q.length;
      var14.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var10002 + " halos", var2 + var4, var3 + 12.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.TOP
      );
      this.f(var1, var14, var2, var3 + 36.0F, var4, var16, var17, var8, var13);
      float var18 = (var4 - 14.0F) / 3.0F;
      float var19 = var3 + 36.0F + 232.0F + 12.0F;
      HaloDesign var20 = null;

      for (int var21 = 0; var21 < Q.length; var21++) {
         HaloDesign var22 = Q[var21];
         float var23 = var2 + (float)(var21 % 3) * (var18 + 7.0F);
         float var24 = var19 + (float)(var21 / 3) * 93.0F;
         boolean var25 = this.b && var1.hover(this.y[var21], var23, var24, var18, 86.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float var26 = this.y[var21].target(var25 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         if (var25) {
            var20 = var22;
         }

         boolean var27 = var22 == var15;
         var14.roundRect(
            var23,
            var24,
            var18,
            86.0F,
            10.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var27 ? 0.1F : 0.025F) + var26 * 0.04F)
         );
         var14.roundRectOutline(
            var23,
            var24,
            var18,
            86.0F,
            10.0F,
            var27 ? 1.3F : 1.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var27 ? 0.72F : 0.12F + var26 * 0.2F)
         );
         float var28 = 54.0F;
         var14.glowCircle(
            var23 + var18 / 2.0F,
            var24 + var28 * 0.55F,
            var18 * 0.16F,
            var18 * 0.42F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(var17, 0.05F + 0.08F * var26 + (var27 ? 0.04F : 0.0F))
         );
         var14.pushClip(var23 + 1.0F, var24 + 1.0F, var18 - 2.0F, var28 + 6.0F, 9.0F);
         this.c(var14, var21, var22, var10, (char)var11, var23 + 1.0F, var24 + 1.0F, var18 - 2.0F, (char)var12, var28 + 6.0F, var17, var26);
         var14.popClip();
         var14.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var22.U,
            var23 + var18 / 2.0F,
            var24 + 86.0F - 24.0F,
            11.0F,
            var18 - 10.0F,
            var27 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var26),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         var14.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            var22.A.toUpperCase(Locale.ROOT),
            var23 + var18 / 2.0F,
            var24 + 86.0F - 11.0F,
            7.2F,
            var18 - 10.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, var22.g, 0.35F + 0.4F * Math.max(var26, var27 ? 1.0F : 0.0F)),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         if (var27) {
            var14.circle(var23 + var18 - 11.0F, var24 + 11.0F, 5.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
            int var30 = 332000310 - 1936;
            var10002 = 332000310 - 22936;
            var14.icon("check", var23 + var18 - 11.0F, var24 + 11.0F, 8.0F, dev.purxiy.ui.theme.ThemePalette.BG_1);
         }
      }

      this.R = var20;
      float var29 = var3 + 493.0F - 17.0F;
      var14.circle(var2 + 3.0F, var29, 2.5F, var17);
      var14.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var16.f, var2 + 14.0F, var29, 10.5F, var4 - 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void f(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, float var5, HaloDesign var6, int var7, long var8, float var10) {
      dev.purxiy.gfx.font.FontResource var32 = null;
      boolean var29 = false;
      dev.purxiy.gfx.GfxAlphaDepth var30 = null;
      String var34 = null;
      long var11 = var8 ^ 129182487222299L;
      long var13 = var8 ^ 19685209245840L;
      int var10007 = 3551;
      long var10008 = 1124299122724181856L ^ var8;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14870991);
      short var51 = 12905;
      long var10009 = 842003543790299344L ^ var8;
      var2.roundRectGradient(var3, var4, var5, 232.0F, 12.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995));
      short var52 = 32173;
      var10009 = 6375562230163826448L ^ var8;
      var2.roundRectOutline(var3, var4, var5, 232.0F, 12.0F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
      boolean var15 = false;
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 230.0F, 11.0F);
      float var16 = var3 + var5 / 2.0F;
      float var17 = 14.0F;
      float var18 = var4 + 232.0F - var17;
      float var19 = 4.495F;
      float var20 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
      var2.glowCircle(var16, var18 - 33.0F * var20 * var19, 8.0F * var19, 30.0F * var19, dev.purxiy.gfx.GfxHelper_L.withAlpha(var7, 0.14F));
      int var21 = 0;

      float var22;
      float var31;
      float var33;
      float var10000;
      while (true) {
         short var10001 = 23453;
         long var10002 = 4259034827050959146L ^ var8;
         if (var21 < 16) {
            var22 = var3 + 14.0F + G(var21 * 3, var11) * (var5 - 28.0F);
            float var23 = var4 + 8.0F + G(var21 * 3 + 1, var11) * 180.95999F;
            var10000 = 0.5F;
            var31 = 0.5F;
            var33 = this.X * (0.7F + G(var21 * 3 + 2, var11)) + (float)var21;
            if (var15) {
               break;
            }

            float var24 = 0.5F + 0.5F * (float)Math.sin((double)var33);
            short var10006 = 23640;
            long var50 = 7322322286263748333L ^ var8;
            var2.circle(var22, var23, 0.6F + G(var21 * 7, var11) * 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.08F + 0.25F * var24));
            var21++;
            if (!var15) {
               continue;
            }
         }

         label50: {
            label63: {
               var2.push();
               var2.translate(var16, var18);
               var2.scale(1.0F, 0.24F);
               float var10003 = var5 * 0.16F;
               float var10004 = var5 * 0.12F;
               short var10005 = 32749;
               long var46 = 2673046782936081757L ^ var8;
               var2.softCircle(0.0F, 0.0F, var10003, var10004, -1341979384);
               var10003 = var5 * 0.26F;
               var10005 = 19688;
               var46 = 8357608944565114458L ^ var8;
               var2.ring(0.0F, 0.0F, var10003, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.2F));
               var2.pop();
               var29 = this.b;
               if (!var15) {
                  if (!this.b) {
                     break label63;
                  }

                  var29 = var1.hover(this.y[this.y.length - 1], var3, var4, var5, 232.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               }

               if (var15) {
                  break label50;
               }

               if (var29) {
                  var29 = true;
                  break label50;
               }
            }

            var29 = false;
         }

         boolean var26 = var29;
         var22 = this.y[this.y.length - 1].target(var26 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         var10000 = 0.32F;
         var31 = 0.14F;
         var33 = (float)Math.sin((double)(this.X * 0.35F));
         break;
      }

      float var38;
      float var41;
      float var45;
      int var48;
      label39: {
         float var27 = var10000 + var31 * var33;
         HaloPipeline2.r var28 = this.p;
         var28.F = var27;
         var28.P = this.X;
         var28.C = 0.18F * (float)Math.sin((double)(this.X * 0.45F));
         var28.B = -0.06F + 0.05F * (float)Math.sin((double)(this.X * 0.31F));
         var28.w = 6.0F;
         class_8685 var25 = dev.purxiy.loader.fabric.bridge.MixinListener_P.skin();
         if (!var15) {
            if (var25 != null) {
               HaloPipeline2.draw(var2, var25, var28, var3, var4, var5, 232.0F, var19, var17, 1.0F, var22 * 0.5F, this.X);
               this.j(var2, var25, var6, var13, var7, var3, var4, var5, 232.0F, var19, var17, var10);
            }

            var30 = var2;
            var32 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
            int var37 = -806997990 - -((char)-22756);
            int var40 = -806997990 - -31942;
            int var44 = (int)var8;
            var34 = String.format(Locale.ROOT, "%02d / %s", var6.ordinal() + 1, dev.purxiy.core.i18n.I18n.tr(var6.U).toUpperCase(Locale.ROOT));
            var38 = var3 + 14.0F;
            var41 = var4 + 17.0F;
            var45 = 8.6F;
            var48 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
            if (var15) {
               break label39;
            }

            var2.text(var32, var34, var38, var41, 8.6F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, 0.06F);
         }

         var30 = var2;
         var32 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
         int var35 = -806997990 - -((char)-22757);
         int var39 = -806997990 - -((char)-32160);
         int var42 = (int)var8;
         var34 = "Click and it shines";
         var38 = var16;
         var41 = var4 + 232.0F - 9.0F;
         var45 = 9.0F;
         var48 = var22 > 0.5F ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      }

      var30.text(var32, var34, var38, var41, var45, var48, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var2.popClip();
   }

   private void j(
      dev.purxiy.gfx.GfxAlphaDepth var1,
      class_8685 var2,
      HaloDesign var3,
      long var4,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      Object var29 = null;
      long var14;
      boolean var16;
      dev.purxiy.loader.fabric.bridge.MixinListener_P.e var17;
      boolean var26;
      label65: {
         label68: {
            var14 = var4 ^ 88094365244626L;
            var17 = dev.purxiy.loader.fabric.bridge.MixinListener_P.layers(var2);
            var16 = false;
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var10000 = var17;
            if (!var16) {
               if (var17 == null) {
                  break label68;
               }

               var10000 = var17;
            }

            var26 = var10000.fullModel();
            if (var16) {
               break label65;
            }

            if (var26) {
               var26 = true;
               break label65;
            }
         }

         var26 = false;
      }

      float var19;
      float[] var20;
      label53: {
         label69: {
            boolean var18 = var26;
            var19 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
            var20 = var18 ? var17.pivots()[0] : dev.purxiy.loader.fabric.bridge.MixinListener_P.PIVOT[0];
            dev.purxiy.loader.fabric.bridge.MixinListener_P.e var27 = var17;
            if (!var16) {
               if (var17 == null) {
                  break label69;
               }

               var27 = var17;
            }

            var26 = var27.rigidHead();
            if (var16) {
               break label53;
            }

            if (var26) {
               var26 = true;
               break label53;
            }
         }

         var26 = false;
      }

      boolean var21;
      float var30;
      float var10001;
      label42: {
         var21 = var26;
         org.joml.Matrix4f var29_m = this.H.identity().translate(0.0F, 24.0F * var19, 0.0F).rotateY(this.p.F);
         var10001 = var19;
         var30 = var19;
         if (var4 > 1L) {
            var30 = -var19;
            if (var16) {
               break label42;
            }

            var29_m = var29_m.scale(var19, var30, -var19);
            var10001 = var20[0];
            var30 = var20[1];
         }

         var29_m = var29_m.translate(var10001, var30, var20[2]);
         var10001 = 0.0F;
         var30 = var21 ? 0.0F : this.p.C;
         var29_m.rotateZYX(var10001, var30, var21 ? 0.0F : this.p.B);
      }
      dev.purxiy.loader.fabric.bridge.MixinListener_P.build(this.H, 0);
      dev.purxiy.features.halo.HaloHelper_K.bounds(var17, this.Y);
      this.K.picture(this.H, this.Y);
      this.J.leanBack(-13.0F);
      this.J.update(var13, true, this.K, 0.0, 0.0, 0.0, this.F.a.floatValue(), this.F.i.enabled());
      this.r.H = var6;
      this.r.c = this.F.w.floatValue();
      this.J.place(this.K, var3, this.F.b.floatValue(), this.F.V.floatValue(), this.F.i.enabled(), this.d, this.r);
      this.A.build(this.f, var3, this.d, this.r);
      float var22 = var10 / var11 / (2.0F * (float)Math.tan((double)(m / 2.0F)));
      float var23 = (var10 / 2.0F - var12) / var11;
      this.U.setPerspective(m, var9 / var10, Math.max(1.0F, var22 - 60.0F), var22 + 60.0F);
      float var24 = var23 + var22 * (float)Math.sin((double)j);
      float var25 = var22 * (float)Math.cos((double)j);
      this.c.setLookAt(0.0F, var24, var25, 0.0F, var23, 0.0F, 0.0F, 1.0F, 0.0F);
      this.s(var1, Q.length, var14, var7, var8, var9, var10, var24, var25);
   }

   private void c(
      dev.purxiy.gfx.GfxAlphaDepth var1, int var2, HaloDesign var3, int var4, char var5, float var6, float var7, float var8, char var9, float var10, int var11, float var12
   ) {
      long var13 = (long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var9 << 48 >>> 48;
      long var15 = var13 ^ 49794092047855L;
      HaloISO885912.Inner_c var17 = this.r;
      var17.H = var11;
      var17.c = this.F.w.floatValue();
      var17.u = 1.0F;
      var17.J = this.X + (float)var2 * 1.7F;
      var17.T = 1.0F;
      var17.N = 0.0F;
      var17.v = 0.0F;
      HaloISO885912.s var18 = this.d;
      var18.U = var18.y = 0.0F;
      var18.c = 0.6F * var12;
      var18.basis(0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F);
      var18.i = 1.0F;
      var18.a = this.X * 0.25F + (float)var2;
      this.A.build(this.f, var3, var18, var17);
      float var19 = (float)Math.toRadians(30.0);
      float var20 = (float)Math.toRadians(var3 == HaloDesign.C ? 18.0 : 26.0);
      float var21 = 27.0F;
      this.U.setPerspective(var19, var8 / var10, 1.0F, 80.0F);
      float var22 = -0.8F + var21 * (float)Math.sin((double)var20);
      float var23 = var21 * (float)Math.cos((double)var20);
      this.c.setLookAt(0.0F, var22, var23, 0.0F, -0.8F, 0.0F, 0.0F, 1.0F, 0.0F);
      this.s(var1, var2, var15, var6, var7, var8, var10, var22, var23);
   }

   private void s(dev.purxiy.gfx.GfxAlphaDepth var1, int var2, long var3, float var5, float var6, float var7, float var8, float var9, float var10) {
      int var15;
      class_6367 var16;
      label31: {
         float var12 = (float)Math.hypot((double)var1.transform().m00(), (double)var1.transform().m01());
         float var13 = Math.max(0.5F, var1.pixelScale() * var12);
         boolean var11 = false;
         int var14 = Math.max(1, Math.round(var7 * var13));
         var15 = Math.max(1, Math.round(var8 * var13));
         var16 = z[var2];
         class_6367 var10000 = var16;
         if (!var11) {
            if (var16 == null) {
               var16 = new class_6367("Purxiy halo picture " + var2, var14, var15, false);
               z[var2] = var16;
               if (!var11) {
                  break label31;
               }
            }

            var10000 = var16;
         }

         label22:
         if (!var11) {
            if (var10000.field_1482 == var14) {
               var10000 = var16;
               if (var11) {
                  break label22;
               }

               if (var16.field_1481 == var15) {
                  break label31;
               }
            }

            var10000 = var16;
         }

         var10000.method_1234(var14, var15);
      }

      HaloISO88591.Inner_k var17 = this.v;
      this.U.mul(this.c, var17.D);
      var17.D.invert(var17.s);
      var17.F = 0.0F;
      var17.d = var9;
      var17.p = var10;
      var17.Q = this.d.U;
      var17.E = this.d.c;
      var17.I = this.d.y;
      var17.a = var1.alpha();
      var17.t = this.U.m11() * (float)var15 * 0.5F;
      this.P.drawPreview(this.f, var17, var16);
      var1.image(
         var16.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, var5, var6, var7, var8, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -1
      );
   }

   private void P() {
      this.J.flourish();
      HaloDrawn.chosen();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 61642171958882L;
      if (this.b && var3 == 0 && !(var1 < this.e) && !(var1 >= this.e + this.a)) {
         float var6 = var2 - this.I;
         if (var6 >= 36.0F && var6 < 268.0F) {
            this.P();
            int var12 = 801361980 - (char)-15013;
            int var13 = -801361980 - -25502;
            int var14 = (int)var4;
            FabricListener_W.play("CLICK");
            return true;
         } else {
            float var7 = 280.0F;
            float var8 = (this.a - 14.0F) / 3.0F;
            int var9 = (int)((var1 - this.e) / (var8 + 7.0F));
            int var10 = (int)((var6 - var7) / 93.0F);
            if (!(var6 < var7)
               && var9 < 3
               && var10 < 2
               && !(var1 - this.e - (float)var9 * (var8 + 7.0F) > var8)
               && !(var6 - var7 - (float)var10 * 93.0F > 86.0F)) {
               int var11 = var10 * 3 + var9;
               if (var11 >= Q.length) {
                  return false;
               } else {
                  if (this.F.selected() != Q[var11]) {
                     this.F.S.set(Q[var11].U);
                  }

                  this.P();
                  FabricListener_W.play("SELECT");
                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static float G(int var0, long var1) {
      short var10001 = 23648;
      long var10002 = 2719315971624492749L ^ var1;
      int var3 = var0 * 668265261;
      short var9 = 29687;
      long var10003 = 2819845487653908820L ^ var1;
      var3 ^= var3 >>> 15;
      var10001 = 2457;
      var10002 = 3437465723221740345L ^ var1;
      var3 *= 739982445;
      short var11 = 22395;
      var10003 = 5150337577148372435L ^ var1;
      var3 ^= var3 >>> 12;
      var10001 = 9372;
      var10002 = 8632760262781969974L ^ var1;
      return (float)(var3 & 65535) / 65535.0F;
   }

   static void close() {
      for (int var0 = 0; var0 < z.length; var0++) {
         if (z[var0] != null) {
            z[var0].method_1238();
            z[var0] = null;
         }
      }
   }
   static {
      String[] var13 = new String[8];
      int var11 = 0;
      String var10 = "µ/¹k\u00019?<ÈI\u0094`\u008dý¬ÍÓ\u0094³\u0005ù\u001e\u0018É¸\u0014õ\u0080Û¿7\u0082ú?\u001c£\u00ad¬< Ë\"NÀn\u007f\t_\u007f\u0015±ï\u008a\u0081ïa\u0006\u0095\u0007\u008aDÎJ\bæ\u0095^\u0097\u009c\u000eµw";
      int var12 = "µ/¹k\u00019?<ÈI\u0094`\u008dý¬ÍÓ\u0094³\u0005ù\u001e\u0018É¸\u0014õ\u0080Û¿7\u0082ú?\u001c£\u00ad¬< Ë\"NÀn\u007f\t_\u007f\u0015±ï\u008a\u0081ïa\u0006\u0095\u0007\u008aDÎJ\bæ\u0095^\u0097\u009c\u000eµw"
         .length();
      char var9 = 19;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var14 = 0;
               var39 = var24;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var24;
                  var10004 = var14;
               } else {
                  var39 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var49 = var24;
                  var10004 = var14;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var14 % 7) {
                     case 0 -> 58;
                     case 1 -> 104;
                     case 2 -> 10;
                     case 3 -> 1;
                     case 4 -> 88;
                     case 5 -> 91;
                     default -> 115;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var14;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var56;
                  if ((var17 += var9) >= var12) {
                     g = var13;
                     i = new String[8];
                     long var0 = 56625018560541L;
                     long[] var6 = new long[15];
                     int var3 = 0;
                     String var4 = "¼Ó\u001aì\u001f\u0082º\u007fAö\u0012Ø\u0089\u001f\u009bø\u009b\u008fýD~þ6i\u0012Äl²Â*¢\u00006\u009a\u009a\u00826V=G3|çU´\u001e}£JÜ\u009côå\u0098º\u0097CÞþ)¾ÕÖV-h\u0094\u00015ÍÚh\u0013\u008e\u0010R\u0084¡\u0012í\u009d³\u00ad%\u00ad\u0095Ôâc¼³>\u0082!\u0016<¸JzèTq\u0001H";
                     int var5 = "¼Ó\u001aì\u001f\u0082º\u007fAö\u0012Ø\u0089\u001f\u009bø\u009b\u008fýD~þ6i\u0012Äl²Â*¢\u00006\u009a\u009a\u00826V=G3|çU´\u001e}£JÜ\u009côå\u0098º\u0097CÞþ)¾ÕÖV-h\u0094\u00015ÍÚh\u0013\u008e\u0010R\u0084¡\u0012í\u009d³\u00ad%\u00ad\u0095Ôâc¼³>\u0082!\u0016<¸JzèTq\u0001H"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var31 = var3++;
                        long var45 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var0;
                           switch (var57) {
                              case 0:
                                 var19[var31] = var60;
                                 if (var2 >= var5) {
                                    k = var6;
                                    l = new Integer[15];
                                    short var20 = 7353;
                                    t = 3;
                                    short var21 = 11079;
                                    q = -4222985;
                                    short var22 = 30505;
                                    W = 2;
                                    Q = HaloDesign.values();
                                    m = (float)Math.toRadians(16.0);
                                    j = (float)Math.toRadians(7.0);
                                    z = new class_6367[Q.length + 1];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var31] = var60;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = ",æDo$EE¡g\u0013\u0086û]¤zü";
                                 var5 = ",æDo$EE¡g\u0013\u0086û]¤zü".length();
                                 var2 = 0;
                           }

                           int var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var31 = var3++;
                           var45 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var56;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "pú!Õ\u0016\u0006æ\u009aÔV¡#";
                  var12 = "pú!Õ\u0016\u0006æ\u009aÔV¡#".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
