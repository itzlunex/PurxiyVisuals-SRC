package dev.purxiy.features.keybinds;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.prefs.PrefsHelper_G;

public final class KeybindsModule extends PrefsHelper_G {
   public static int q;
   private static final String[] a;
   private static final String[] b;

   public KeybindsModule() {
      super("keybinds", "Keybinds", "Every key you have bound, in one place", "command");
   }

   @Override
   protected AutoCloseable apply(ModuleContext var1) {
      return var1.own(ModuleBridge.register("keybinds", this.getClass().getClassLoader(), KeybindsScreen::new));
   }
   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "\u001b¡X\u0017\u008f&\u0084!&M\u0083e2§Þ\u009c¯4X!û\u0083\u0088ö\u008c\u00891\u0012\t\\O¿\u0012ð1Z9\u001a3M\t\u0091\u001c/©¿Y\u0007\u0099¸\u0015p¸$k";
      int var4 = "\u001b¡X\u0017\u008f&\u0084!&M\u0083e2§Þ\u009c¯4X!û\u0083\u0088ö\u008c\u00891\u0012\t\\O¿\u0012ð1Z9\u001a3M\t\u0091\u001c/©¿Y\u0007\u0099¸\u0015p¸$k"
         .length();
      char var1 = '\b';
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
                     case 0 -> 24;
                     case 1 -> 63;
                     case 2 -> 71;
                     case 3 -> 111;
                     case 4 -> 83;
                     case 5 -> 105;
                     default -> 63;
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
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[5];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "È\u0091\"\u0011Àæm9\bý\u0091 \u0011\u0090æg9";
                  var4 = "È\u0091\"\u0011Àæm9\bý\u0091 \u0011\u0090æg9".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
