package dev.purxiy.features.speed;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import java.util.Locale;

public final class SpeedHud extends TextHudElement {
   private final ModeSetting A;
   public static int q;
   public static boolean K;
   private static final String[] a;
   private static final String[] b;

   public SpeedHud() {
      super("speed", "Speed", "How fast you are moving", "trending-up", 0.0, 0.0);
      String[] var17 = new String[2];
      var17[0] = "Blocks/s";
      var17[1] = "km/h";
      this.A = this.mode("unit", "Unit", null, "Blocks/s", var17);
   }

   private boolean v(long var1) {
      return this.A.is("km/h");
   }

   @Override
   protected String value(HudHelper_W var1) {
      long var2 = 140530870697879L;
      long var4 = var2 ^ 80106240137423L;
      float var6 = HudHelper_C.speed() * (this.v(var4) ? 3.6F : 1.0F);
      Locale var10000 = Locale.ROOT;
      String var7;
      if (this.v(var4)) {
         var7 = "%.1f";
      } else {
         int var8 = 459269280 - (char)-12692;
         int var9 = -459269280 - -((char)-14698);
         int var10 = (int)var2;
         var7 = "%.2f";
      }

      return String.format(var10000, var7, var6);
   }

   @Override
   protected String sample() {
      long var1 = 117706836267994L;
      long var3 = var1 ^ 101262602646658L;
      String var5;
      if (this.v(var3)) {
         var5 = "20.2";
      } else {
         int var6 = 1037419050 + (char)-18356;
         int var7 = -1037419050 + -((char)-28474);
         int var8 = (int)var1;
         var5 = "5.61";
      }

      return var5;
   }

   @Override
   protected String label(HudHelper_W var1) {
      long var2 = 14776832909237L;
      long var4 = var2 ^ 64204203374829L;
      String var6;
      if (this.v(var4)) {
         var6 = "km/h";
      } else {
         int var7 = -2145353760 + -((char)-30270);
         int var8 = 2145353760 + (char)-3741;
         int var9 = (int)var2;
         var6 = "b/s";
      }

      return var6;
   }
   static {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "ô\u0088\u0012zÑ?8Ð\u0004\u001b\u00129&\u0004ñ/g\u0081\b\u0084\u0086\u001c»\u0010\u0007\u0000×\u0017Bô\u0097Õwó\u001c\u001eÇ©Zlå\u001c³Ò\u0083\u0017AXè\u0084G\u0004´áV}\u0004â|\u009cÎ\u0004pa½Á\u0005\u0015#3\u0096±\u0003é\u00ad\u0089\u000b,Uó\u0011©ä\u0098æäË\u008d\u0004¥\u0082ïn\u0005G¬]g|";
      int var4 = "ô\u0088\u0012zÑ?8Ð\u0004\u001b\u00129&\u0004ñ/g\u0081\b\u0084\u0086\u001c»\u0010\u0007\u0000×\u0017Bô\u0097Õwó\u001c\u001eÇ©Zlå\u001c³Ò\u0083\u0017AXè\u0084G\u0004´áV}\u0004â|\u009cÎ\u0004pa½Á\u0005\u0015#3\u0096±\u0003é\u00ad\u0089\u000b,Uó\u0011©ä\u0098æäË\u008d\u0004¥\u0082ïn\u0005G¬]g|"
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
                     case 0 -> 85;
                     case 1 -> 84;
                     case 2 -> 67;
                     case 3 -> 99;
                     case 4 -> 18;
                     case 5 -> 96;
                     default -> 105;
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
                     b = new String[15];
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

                  var2 = "Ò\u0006%þ\u0004\tgmß";
                  var4 = "Ò\u0006%þ\u0004\tgmß".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
