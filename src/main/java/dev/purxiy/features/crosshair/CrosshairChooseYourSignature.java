package dev.purxiy.features.crosshair;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;

public final class CrosshairChooseYourSignature {
   public static final float W = 282.0F;
   private static final String[] Q;
   private final CustomCrosshairModule N;
   private final Object[] V = new Object[10];
   private float L;
   private float x;
   private float I;
   private float A;
   private float n;
   private boolean G;
   private static final String[] a;
   private static final String[] b;

   public CrosshairChooseYourSignature(CustomCrosshairModule var1) {
      this.N = var1;

      for (int var2 = 0; var2 < this.V.length; var2++) {
         this.V[var2] = new Object();
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.L = var2;
      this.x = var3;
      this.I = var4;
      this.G = var5;
      this.A = this.A + dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * this.N.x.floatValue();
      this.n = Math.max(0.0F, this.n - var1.dt / 0.32F);
      dev.purxiy.gfx.GfxAlphaDepth var8 = var1.canvas;
      var8.text(FontInterRegular.MEDIUM, "Choose your signature", var2, var3 + 10.0F, 13.5F, ThemePalette.TEXT);
      var8.text(FontInterRegular.REGULAR, "Six shapes. A perfectly steady centre.", var2, var3 + 30.0F, 11.5F, ThemePalette.TEXT_2);
      float var9 = (var4 - 40.0F) / 6.0F;

      for (int var10 = 0; var10 < 6; var10++) {
         String var11 = this.N.k.modes().get(var10);
         float var12 = var2 + (float)var10 * (var9 + 8.0F);
         float var13 = var3 + 51.0F;
         boolean var14 = this.N.k.is(var11);
         boolean var15 = var5 && var1.hover(this.V[var10], var12, var13, var9, 75.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         var8.roundRect(var12, var13, var9, 75.0F, 10.0F, var14 ? ThemeUniforms.tint(-13623231) : (var15 ? ThemeUniforms.tint(-14542287) : ThemeUniforms.tint(-15725540)));
         var8.roundRectOutline(var12, var13, var9, 75.0F, 10.0F, 1.0F, var14 ? ThemeUniforms.tint(-4222985) : ThemeUniforms.tint(633708021));
         var8.pushClip(var12 + 2.0F, var13 + 2.0F, var9 - 4.0F, 48.0F);
         CrosshairBreathe.draw(var8, this.N, var11, var12 + var9 / 2.0F, var13 + 27.0F, 0.95F / this.N.b.floatValue(), 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, false);
         var8.popClip();
         var8.text(FontInterRegular.MEDIUM, var11, var12 + var9 / 2.0F, var13 + 59.0F, 10.5F, var14 ? ThemePalette.TEXT : ThemePalette.TEXT_2, FontMode2.CENTER, FontMode.MIDDLE);
      }

      float var18 = var3 + 137.0F;
      float var19 = (var4 - 8.0F) / 2.0F;
      boolean var20 = var5 && var1.hover(this.V[9], var2, var18, var4, 82.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);

      for (int var21 = 0; var21 < 2; var21++) {
         float var23 = var2 + (float)var21 * (var19 + 8.0F);
         var8.roundRectGradient(
            var23, var18, var19, 82.0F, 10.0F, 90.0F, var21 == 0 ? ThemeUniforms.tint(-15133907) : ThemeUniforms.tint(-1712659), var21 == 0 ? ThemeUniforms.tint(-16251376) : ThemeUniforms.tint(-4804662)
         );
         var8.pushClip(var23, var18, var19, 82.0F, 10.0F);
         CustomCrosshairModule var10001 = this.N;
         String var27 = this.N.k.get();
         float var33 = var23 + var19 / 2.0F;
         float var38 = var18 + 43.0F;
         float var10009 = var20 ? 1.0F : 0.0F;
         float var10011 = 1.0F - this.n;
         CrosshairBreathe.draw(var8, var10001, var27, var33, var38, 1.7F, this.A, 0.0F, this.n, var10009, this.n, var10011, !this.N.d.is("Off"));
         var8.popClip();
         String var29;
         if (var21 == 0) {
            var29 = "NIGHT";
         } else {
            var29 = "DAY";
         }

         var8.text(FontInterRegular.MEDIUM, var29, var23 + 10.0F, var18 + 9.0F, 8.5F, var21 == 0 ? ThemePalette.TEXT_3 : ThemeUniforms.tint(-10398352));
      }

      var8.text(FontInterRegular.REGULAR, "Click preview to try a hit · quick presets below", var2, var3 + 227.0F, 10.5F, ThemePalette.TEXT_3);
      float var22 = (var4 - 16.0F) / 3.0F;

      for (int var24 = 0; var24 < 3; var24++) {
         float var25 = var2 + (float)var24 * (var22 + 8.0F);
         float var16 = var3 + 246.0F;
         boolean var17 = var5 && var1.hover(this.V[var24 + 6], var25, var16, var22, 27.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         var8.roundRect(var25, var16, var22, 27.0F, 8.0F, var17 ? ThemeUniforms.tint(901155562) : ThemeUniforms.tint(313953002));
         var8.text(
            FontInterRegular.MEDIUM, Q[var24], var25 + var22 / 2.0F, var16 + 13.5F, 11.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, var17 ? 1.0F : 0.0F), FontMode2.CENTER, FontMode.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 133626098854150L;
      if (this.G && var3 == 0 && !(var1 < this.L) && !(var1 >= this.L + this.I)) {
         float var6 = var2 - this.x;
         float var7 = var1 - this.L;
         if (var6 >= 51.0F && var6 < 126.0F) {
            float var10 = (this.I + 8.0F) / 6.0F;
            int var11 = (int)(var7 / var10);
            if (var11 < 6 && var7 - (float)var11 * var10 < var10 - 8.0F) {
               this.N.k.select(var11);
               int var12 = -1076346840 + -15016;
               int var13 = 1076346840 + 8018;
               int var14 = (int)var4;
               FabricListener_W.play("CLICK");
               return true;
            }
         } else {
            if (var6 >= 137.0F && var6 < 219.0F) {
               this.n = 1.0F;
               this.N.playHitSound();
               return true;
            }

            if (var6 >= 246.0F && var6 < 273.0F) {
               float var8 = (this.I + 8.0F) / 3.0F;
               int var9 = (int)(var7 / var8);
               if (var9 < 3 && var7 - (float)var9 * var8 < var8 - 8.0F) {
                  this.N.applyPreset(var9);
                  FabricListener_W.play("SELECT");
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
   static {
      long var7 = 68406951165064L;
      String[] var5 = new String[11];
      int var3 = 0;
      String var2 = "\u0000Bb~T\u0006\u001e\f\u00147ç/\u00030Nd\u0003JE~\t\u0004\u0095k\u0012\u0082\u0095(\u001bT\u0005\u0012\u0099\rÚ>\t\u0087×\fÎ\u0088~\u0002;L&ñ«Ý\u000f\\ÝÜÒ\u0001õÙ`á#Y\u0097\u0085C\nÑ×%ËÇBK@ÙÙ½Q\u009c\u0088\u0082\u0087ýÝ\u000f0v\u0097.n\t\u0092|x&çzÂ\f\u009a\u0010ªz½úDhÃ»ÿ$\r\u0090Çjz¾g\u008c³\u0095|V6\u009b\u0089j ëÙ\u009eg\u0096\n";
      int var4 = "\u0000Bb~T\u0006\u001e\f\u00147ç/\u00030Nd\u0003JE~\t\u0004\u0095k\u0012\u0082\u0095(\u001bT\u0005\u0012\u0099\rÚ>\t\u0087×\fÎ\u0088~\u0002;L&ñ«Ý\u000f\\ÝÜÒ\u0001õÙ`á#Y\u0097\u0085C\nÑ×%ËÇBK@ÙÙ½Q\u009c\u0088\u0082\u0087ýÝ\u000f0v\u0097.n\t\u0092|x&çzÂ\f\u009a\u0010ªz½úDhÃ»ÿ$\r\u0090Çjz¾g\u008c³\u0095|V6\u009b\u0089j ëÙ\u009eg\u0096\n"
         .length();
      char var1 = 5;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var14 = var10000.toCharArray();
               int var10003 = var14.length;
               int var6 = 0;
               var23 = var14;
               int _vf_len_1 = var10003;
               char[] var31;
               int var10004;
               if (var10003 <= 1) {
                  var31 = var14;
                  var10004 = var6;
               } else {
                  var23 = var14;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var31 = var14;
                  var10004 = var6;
               }

               while (true) {
                  var31[var10004] = (char)(var31[var10004] ^ switch (var6 % 7) {
                     case 0 -> 55;
                     case 1 -> 122;
                     case 2 -> 68;
                     case 3 -> 81;
                     case 4 -> 107;
                     case 5 -> 90;
                     default -> 70;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var31 = var23;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var31 = var23;
                     var10004 = var6;
                  }
               }
            }

            String var38 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var38;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[11];
                     String[] var12 = new String[3];
                     int var39 = -1007010810 + -((char)-21499);
                     int var42 = -1007010810 + -((char)-23043);
                     int var45 = (int)var7;
                     var12[0] = "Focus";
                     int var40 = -1007010810 + -((char)-21500);
                     var42 = -1007010810 + -20873;
                     var45 = (int)var7;
                     var12[1] = "Signature";
                     int var41 = -1007010810 + -((char)-21498);
                     var42 = 1007010810 + 29278;
                     var45 = (int)var7;
                     var12[2] = "Supernova";
                     Q = var12;
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var38;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "Û]\u009d¿¡`\"À½\u0099Y+\u0014\u0003\u0084øØÖÀ\"\u008d\u0005\u000bÿ¡gü";
                  var4 = "Û]\u009d¿¡`\"À½\u0099Y+\u0014\u0003\u0084øØÖÀ\"\u008d\u0005\u000bÿ¡gü".length();
                  var1 = 21;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
