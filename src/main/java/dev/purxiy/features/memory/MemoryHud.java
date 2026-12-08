package dev.purxiy.features.memory;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.ui.theme.ThemePalette;
import java.util.Locale;

public final class MemoryHud extends TextHudElement {
   private final BooleanSetting L;
   public static boolean y;
   public static int T;
   private static final String[] a;
   private static final String[] b;

   public MemoryHud() {
      super("memory", "Memory", "How much memory the game is using", "memory-stick", 0.0, 0.0);
      this.L = this.bool("amount", "Show amount", "Used and maximum memory next to the percentage", false);
   }

   private static float v() {
      Runtime var0 = Runtime.getRuntime();
      return (float)(var0.totalMemory() - var0.freeMemory()) / (float)var0.maxMemory();
   }

   @Override
   protected String value(HudHelper_W var1) {
      return Math.round(v() * 100.0F) + "%";
   }

   @Override
   protected String sample() {
      return this.value(null);
   }

   @Override
   protected String label(HudHelper_W var1) {
      if (!this.L.enabled()) {
         return null;
      } else {
         Runtime var4 = Runtime.getRuntime();
         double var5 = (double)(var4.totalMemory() - var4.freeMemory()) / 1.0737418E9F;
         double var7 = (double)var4.maxMemory() / 1.0737418E9F;
         return String.format(Locale.ROOT, "%.1f / %.1f GB", var5, var7);
      }
   }

   @Override
   protected float extraWidth(HudHelper_W var1) {
      return 26.0F;
   }

   @Override
   protected void renderExtra(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2, float var3, float var4) {
      float var5 = 26.0F;
      float var6 = 3.5F;
      float var7 = var4 / 2.0F - var6 / 2.0F;
      var1.roundRect(var3, var7, var5, var6, var6 / 2.0F, 654311423);
      float var8 = Math.min(1.0F, v());
      var1.roundRectGradient(var3, var7, Math.max(var6, var5 * var8), var6, var6 / 2.0F, 0.0F, ThemePalette.INDIGO, var8 > 0.85F ? ThemePalette.PINK : ThemePalette.MAGENTA);
   }
   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "\\§@YÔ\u0002\u0006¡\u0015Û\u000f§È\u000e¿¯\u0005sù9ýÝ\"IÂpg®.\u00840Ht\u008eÕ]\u0086¿\u0017¹4ÁZ\u001cq:\u0088hnmjÁ\u0013\u000bMhÒOCà¹\u0084©Ée\u0017¯å17\u0081Ne\u0016\u008f!#^\u0010b\u0098Ïv_v¡\u0084÷ä\u008arÚ.\u001c4\u0014îÒ¬0~ÈJ»4·v\u008e\u0083\u0006B8(¹\u0087J";
      int var4 = "\\§@YÔ\u0002\u0006¡\u0015Û\u000f§È\u000e¿¯\u0005sù9ýÝ\"IÂpg®.\u00840Ht\u008eÕ]\u0086¿\u0017¹4ÁZ\u001cq:\u0088hnmjÁ\u0013\u000bMhÒOCà¹\u0084©Ée\u0017¯å17\u0081Ne\u0016\u008f!#^\u0010b\u0098Ïv_v¡\u0084÷ä\u008arÚ.\u001c4\u0014îÒ¬0~ÈJ»4·v\u008e\u0083\u0006B8(¹\u0087J"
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
                     case 0 -> 90;
                     case 1 -> 114;
                     case 2 -> 9;
                     case 3 -> 69;
                     case 4 -> 79;
                     case 5 -> 122;
                     default -> 47;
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
                     b = new String[8];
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

                  var2 = "\u0082¾DÎDó\u0007IÂ\u0087ü\fq}Á\u0002äiK\u001d\u0002\u0095Òó";
                  var4 = "\u0082¾DÎDó\u0007IÂ\u0087ü\fq}Á\u0002äiK\u001d\u0002\u0095Òó".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
