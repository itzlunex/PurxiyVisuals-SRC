package dev.purxiy.features.hand;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontHelper_K;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;

public final class HandPlacement {
   public static final float Z = 100.0F;
   private static final float T = 36.0F;
   private static final float E = 6.0F;
   private final HandMovementModule J;
   private final AssetHelper_O[] v = new AssetHelper_O[HandCustom.P.size()];
   private final Object[] l = new Object[HandCustom.P.size()];
   private final float[] i = new float[HandCustom.P.size()];
   private final AssetHelper_O g = AssetHelper_O.snappy(0.0F);
   private final AssetHelper_O f = AssetHelper_O.snappy(0.0F);
   private final AssetHelper_O p = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O R = AssetHelper_O.smooth(0.0F);
   private float n;
   private float e;
   private float m;
   private boolean N;
   private boolean q = true;
   private static final String[] a;
   private static final String[] b;

   public HandPlacement(HandMovementModule var1) {
      this.J = var1;

      for (int var2 = 0; var2 < this.v.length; var2++) {
         this.v[var2] = AssetHelper_O.smooth(0.0F);
         this.l[var2] = new Object();
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      GfxAlphaDepth var8 = var1.canvas;
      this.n = var2;
      this.N = var5 && !var1.masked();
      float var9 = var3 + 29.0F - 9.0F;
      var8.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Placement", var2, var9, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      String var10 = "Where your hand sits: a start, the studio fine-tunes it";
      var8.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, var10, 11.5F, var4 - 90.0F, 0.0F),
         var2,
         var9 + 19.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      int var11 = -1;

      for (int var12 = 0; var12 < HandCustom.P.size(); var12++) {
         if (this.J.F.is(HandCustom.P.get(var12).name())) {
            var11 = var12;
         }
      }

      float var25 = this.R.target(var11 < 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
      if (var25 > 0.01F) {
         var8.pushAlpha(var25);
         float var13 = var8.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Custom", 10.5F);
         float var14 = var13 + 26.0F;
         float var15 = 22.0F;
         float var16 = var2 + var4 - var14;
         float var17 = var9 - var15 / 2.0F;
         var8.roundRect(var16, var17, var14, var15, var15 / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.16F));
         var8.roundRectOutline(var16, var17, var14, var15, var15 / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.55F));
         var8.circle(var16 + 10.0F, var9, 2.5F, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
         var8.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Custom", var16 + 17.0F, var9, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
         var8.popAlpha();
      }

      int var26 = HandCustom.P.size();
      this.e = var3 + 54.0F;
      this.m = (var4 - 6.0F * (float)(var26 - 1)) / (float)var26;

      for (int var27 = 0; var27 < var26; var27++) {
         this.i[var27] = var2 + (float)var27 * (this.m + 6.0F);
      }

      float var28 = this.p.target(var11 >= 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
      if (var11 >= 0) {
         if (this.q || var28 < 0.02F) {
            this.g.snap(this.i[var11] - var2);
            this.f.snap(this.m);
         }

         this.g.target(this.i[var11] - var2);
         this.f.target(this.m);
      }

      this.q = false;
      float var29 = var2 + this.g.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
      float var30 = this.f.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));

      for (int var31 = 0; var31 < var26; var31++) {
         float var18 = this.i[var31];
         boolean var19 = this.N && var1.hover(this.l[var31], var18, this.e, this.m, 36.0F, UiCanvas.e.HAND);
         float var20 = this.v[var31].target(var19 && var31 != var11 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         var8.roundRect(var18, this.e, this.m, 36.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.lerp(251658239, 452984831, var20));
         var8.roundRectOutline(var18, this.e, this.m, 36.0F, 11.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 788529151, var20));
      }

      if (var28 > 0.01F) {
         var8.pushAlpha(var28);
         var8.glow(var29, this.e, var30, 36.0F, 11.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.3F));
         var8.roundRectGradient(var29, this.e, var30, 36.0F, 11.0F, 0.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var8.roundRectCorners(var29, this.e, var30, 36.0F, 11.0F, 721420287, 721420287, 16777215, 16777215);
         var8.popAlpha();
      }

      for (int var32 = 0; var32 < var26; var32++) {
         HandCustom.Inner_b var33 = HandCustom.P.get(var32);
         float var34 = this.i[var32] + this.m / 2.0F;
         float var35 = var32 == var11 ? var28 : 0.0F;
         int var21 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, this.v[var32].value()), dev.purxiy.ui.theme.ThemePalette.TEXT, var35);
         float var22 = var8.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var33.name(), 11.0F);
         boolean var23 = var22 + 20.0F <= this.m - 10.0F;
         float var24 = var34 - (var22 + (float)(var23 ? 17 : 0)) / 2.0F;
         if (var23) {
            var8.icon(var33.icon(), var24 + 6.0F, this.e + 18.0F, 12.0F, var21);
         }

         var8.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var33.name(), var24 + (float)(var23 ? 17 : 0), this.e + 18.0F, 11.0F, var21, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      }
   }

   public boolean mouseDown(float var1, float var2) {
      if (this.N && !(var2 < this.e) && !(var2 > this.e + 36.0F)) {
         for (int var5 = 0; var5 < this.i.length; var5++) {
            if (var1 >= this.i[var5] && var1 <= this.i[var5] + this.m) {
               String var6 = HandCustom.P.get(var5).name();
               if (!this.J.F.is(var6)) {
                  this.J.choosePreset(var6);
                  dev.purxiy.loader.fabric.FabricListener_W.play("TAB");
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "þ\u0014\\-JÙ\t\u0097ª\u0012×ÙsFQ\u00987JûJhVú«\u0085»\u009b\u008c\u0094?H_g«¡¯èä±mé\u0093Þå\u0082\u0014\u00ad\u0083h\u008fye\u0004\u00113¼gûY\n\u008b^Pö\\ò\u008e\rÚH\u009c²";
      int var4 = "þ\u0014\\-JÙ\t\u0097ª\u0012×ÙsFQ\u00987JûJhVú«\u0085»\u009b\u008c\u0094?H_g«¡¯èä±mé\u0093Þå\u0082\u0014\u00ad\u0083h\u008fye\u0004\u00113¼gûY\n\u008b^Pö\\ò\u008e\rÚH\u009c²"
         .length();
      char var1 = 6;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 125;
                     case 1 -> 35;
                     case 2 -> 116;
                     case 3 -> 100;
                     case 4 -> 61;
                     case 5 -> 103;
                     default -> 118;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[5];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "nø\u008a\u0006D6\u000bi Q";
                  var4 = "nø\u008a\u0006D6\u000bi Q".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
