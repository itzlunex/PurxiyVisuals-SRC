package dev.purxiy.features.cps;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;

public final class CpsHud extends TextHudElement {
   private final BooleanSetting Q;
   public static boolean c;
   public static boolean i;
   private static final String[] a;
   private static final String[] b;

   public CpsHud() {
      super("cps", "CPS", "Clicks per second, left and right", "mouse-pointer-click", 0.0, 0.0);
      this.Q = this.bool("right", "Right clicks", "Show right clicks next to left clicks", true);
   }

   @Override
   protected String value(HudHelper_W var1) {
      String var4;
      if (this.Q.enabled()) {
         int var10000 = dev.purxiy.hud.HudHelper_C.cps(0);
         int var10001 = dev.purxiy.hud.HudHelper_C.cps(1);
         var4 = var10000 + " · " + var10001;
      } else {
         var4 = Integer.toString(dev.purxiy.hud.HudHelper_C.cps(0));
      }

      return var4;
   }

   @Override
   protected String sample() {
      String var3;
      if (this.Q.enabled()) {
         var3 = "8 · 3";
      } else {
         var3 = "8";
      }

      return var3;
   }

   @Override
   protected String label(HudHelper_W var1) {
      return "CPS";
   }
   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "Ïp\u0018\u0005H\u001a·Í¨\u0003\"*Ù%7õU\u000e©X$ìì\u0087zÈu#\u0090\u000f\u008be£\u009fóòm5DÝ\u0014¦¹-X\u009eâÇ\u0082kh!\u0081\u0094\u0097²|XõÚ»²<¸´5\u008c\u0083\u0092];\u001cz¸¶xïä¦Còaà¢B\u0005Î7´@E\u0003Ôí\u0007\fO¯s{0XÃÿZ\u0098ÆÎ";
      int var4 = "Ïp\u0018\u0005H\u001a·Í¨\u0003\"*Ù%7õU\u000e©X$ìì\u0087zÈu#\u0090\u000f\u008be£\u009fóòm5DÝ\u0014¦¹-X\u009eâÇ\u0082kh!\u0081\u0094\u0097²|XõÚ»²<¸´5\u008c\u0083\u0092];\u001cz¸¶xïä¦Còaà¢B\u0005Î7´@E\u0003Ôí\u0007\fO¯s{0XÃÿZ\u0098ÆÎ"
         .length();
      char var1 = 3;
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
                     case 0 -> 95;
                     case 1 -> 78;
                     case 2 -> 14;
                     case 3 -> 107;
                     case 4 -> 96;
                     case 5 -> 31;
                     default -> 80;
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
                     b = new String[10];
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

                  var2 = "`r\u0095\u0013\u0012^\u0012\u0098]QNq\u009a'Á\u0083ÂÈ»¹ô\u0017\u0010";
                  var4 = "`r\u0095\u0013\u0012^\u0012\u0098]QNq\u009a'Á\u0083ÂÈ»¹ô\u0017\u0010".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
