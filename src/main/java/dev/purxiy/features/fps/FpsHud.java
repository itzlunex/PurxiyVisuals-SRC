package dev.purxiy.features.fps;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;

public final class FpsHud extends TextHudElement {
   private static final int H;
   private static final float M = 2.1F;
   private static final float Y = 1.3F;
   private final BooleanSetting f;
   public static boolean V;
   public static int U;
   private static final String[] a;
   private static final String[] b;

   public FpsHud() {
      super("fps", "FPS", "Frames per second, with a live frame graph", "activity", 0.0, 0.0);
      this.f = this.bool("graph", "Frame graph", "A tiny live graph of recent frame times", true);
      this.enabledByDefault();
   }

   @Override
   protected String value(HudHelper_W var1) {
      return Integer.toString(HudHelper_C.fps());
   }

   @Override
   protected String sample() {
      return Integer.toString(Math.max(1, HudHelper_C.fps()));
   }

   @Override
   protected String label(HudHelper_W var1) {
      return "FPS";
   }

   @Override
   protected float extraWidth(HudHelper_W var1) {
      return this.f.enabled() ? 32.8F : 0.0F;
   }

   @Override
   protected void renderExtra(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2, float var3, float var4) {
      float var5 = 0.0F;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < 16; var7++) {
         var5 += HudHelper_C.frameTime(var7);
         var6 = Math.max(var6, HudHelper_C.frameTime(var7));
      }

      var5 /= 16.0F;
      float var16 = Math.max(Math.max(var5 * 2.0F, var6), 1.0E-4F);
      float var8 = var4 * 0.5F;
      float var9 = var4 * 0.25F;

      for (int var10 = 0; var10 < 16; var10++) {
         float var11 = HudHelper_C.frameTime(15 - var10);
         float var12 = Math.max(1.5F, var8 * Math.min(1.0F, var11 / var16));
         float var13 = var5 > 0.0F ? Math.max(0.0F, Math.min(1.0F, (var11 / var5 - 1.25F) * 1.5F)) : 0.0F;
         int var14 = GfxHelper_L.lerp(ThemePalette.VIOLET, ThemePalette.PINK, var13);
         var1.roundRect(var3 + (float)var10 * 2.1F, var9 + var8 - var12, 1.3F, var12, 0.65F, GfxHelper_L.withAlpha(var14, 0.45F + 0.55F * (float)(var10 + 1) / 16.0F));
      }
   }
   static {
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "½\u0003|\u000bs\u0090\u009744;¹ø\u0094EÀ\u0005\u0086#,_N\bÃéW,\u0088õLJ'©\u001e>ù½_¥\u0018°\u0082@&û\u0003\\e¸\u0085ó¯Mä¡Õï5\u001d´ö\u0089\u0003\u0017¦_øoÁÚü\u0003\u0080*ß";
      int var8 = "½\u0003|\u000bs\u0090\u009744;¹ø\u0094EÀ\u0005\u0086#,_N\bÃéW,\u0088õLJ'©\u001e>ù½_¥\u0018°\u0082@&û\u0003\\e¸\u0085ó¯Mä¡Õï5\u001d´ö\u0089\u0003\u0017¦_øoÁÚü\u0003\u0080*ß"
         .length();
      char var5 = 3;
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var10 = 0;
               var25 = var15;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var15;
                  var10004 = var10;
               } else {
                  var25 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var10) {
                     break label47;
                  }

                  var34 = var15;
                  var10004 = var10;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var10 % 7) {
                     case 0 -> 10;
                     case 1 -> 107;
                     case 2 -> 87;
                     case 3 -> 26;
                     case 4 -> 4;
                     case 5 -> 30;
                     default -> 17;
                  });
                  var10++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var25;
                  } else {
                     if (_vf_len_1 <= var10) {
                        break;
                     }

                     var34 = var25;
                     var10004 = var10;
                  }
               }
            }

            String var41 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var41;
                  if ((var12 += var5) >= var8) {
                     a = var9;
                     b = new String[8];
                     long var2 = 46155908734710L;
                     long var31 = 7691654042636476134L ^ var2;
                     byte var22 = -1;
                     long var0 = var31;
                     H = (int)var0;
                     break label52;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var41;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label52;
                  }

                  var6 = "q\u0002å*( ü2Y¨S±b,Ò$Fk§E\u0004P¦\u0089\b\u0015dnÿ'\u00838.oK5Ñ0úçöDÿ\u008cî%";
                  var8 = "q\u0002å*( ü2Y¨S±b,Ò$Fk§E\u0004P¦\u0089\b\u0015dnÿ'\u00838.oK5Ñ0úçöDÿ\u008cî%".length();
                  var5 = 3;
                  var12 = -1;
            }

            var10000 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

}
