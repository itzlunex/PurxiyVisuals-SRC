package dev.purxiy.features.zoom;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.Locale;
import net.minecraft.class_310;

public final class ZoomZoomIn {
   public static int v;
   private static final String[] a;
   private static final String[] b;

   private ZoomZoomIn() {
   }

   public static void render(ZoomModule var0) {
      class_310 var3 = class_310.method_1551();
      float var4 = var0.presence();
      if (var0.l.enabled()
         && !(var4 < 0.01F)
         && var3.field_1687 != null
         && var3.field_1724 != null
         && !var3.field_1690.field_1842
         && var3.field_1755 == null
         && var3.method_18506() == null) {
         GfxAlphaDepth var5 = GfxPurxiyHUD.get().hudCanvas();
         float var6 = var5.height() / 720.0F;
         var5.push();
         var5.translate(var5.width() / 2.0F, var5.height() / 2.0F + 62.0F * var6);
         var5.scale(var6);
         var5.translate(0.0F, (1.0F - var4) * 6.0F);
         var5.pushAlpha(var4 * 0.94F);
         var5.roundRect(-63.0F, -17.0F, 126.0F, 34.0F, 12.0F, ThemeUniforms.tint(-888139748));
         var5.roundRectOutline(-63.0F, -17.0F, 126.0F, 34.0F, 12.0F, 0.8F, ThemeUniforms.tint(852015359));
         var5.icon("zoom-in", -43.0F, -1.0F, 14.0F, ThemePalette.PURPLE);
         var5.text(
            FontInterRegular.SEMIBOLD, String.format(Locale.ROOT, "%.2f×", var0.magnification()), -27.0F, -1.0F, 12.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );

         for (int var7 = 0; var7 < 7; var7++) {
            float var8 = (float)(24 + var7 * 4);
            boolean var9 = (double)var7 / 6.0 <= Math.log(var0.magnification()) / Math.log(32.0);
            var5.line(var8, 3.0F, var8, 3.0F - (4.0F + (float)var7 * 0.7F), 1.5F, var9 ? ThemePalette.PURPLE : 905969663);
         }

         var5.popAlpha();
         var5.pop();
      }
   }
   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "\u008ay=q\u009au\u000e\u0005p\u0011\u008b\u001e@";
      int var4 = "\u008ay=q\u009au\u000e\u0005p\u0011\u008b\u001e@".length();
      char var1 = 7;
      int var0 = -1;

      while (true) {
         char[] var16;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var16 = var10001;
            int var10 = var10003;
            char[] var23;
            int var10004;
            if (var10003 <= 1) {
               var23 = var10001;
               var10004 = var6;
            } else {
               var16 = var10001;
               var10 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var23 = var10001;
               var10004 = var6;
            }

            while (true) {
               var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                  case 0 -> 10;
                  case 1 -> 55;
                  case 2 -> 119;
                  case 3 -> 87;
                  case 4 -> 124;
                  case 5 -> 24;
                  default -> 52;
               });
               var6++;
               if (var10 == 0) {
                  var10004 = var10;
                  var23 = var16;
               } else {
                  if (var10 <= var6) {
                     break;
                  }

                  var23 = var16;
                  var10004 = var6;
               }
            }
         }

         String var30 = new String(var16).intern();
         byte var14 = -1;
         var5[var3++] = var30;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[2];
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
