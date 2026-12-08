package dev.purxiy.features.time;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.api.ModuleEntrypoint;
import dev.purxiy.time.TimeMorning;
import java.util.Map;
import java.util.Set;

public final class TimeEntrypoint implements ModuleEntrypoint {
   public static boolean a;
   private static final String[] b;
   private static final String[] c;
   private static final long d;

   @Override
   public AutoCloseable start(ModuleContext var1) {
      long var5 = 0L;
      boolean var6x = false;
      long var2 = 106946446862720L;
      long var4 = var2 ^ 47302473045794L;
      Map<String, String> var8 = (Map<String, String>)var1.settings();
      String var9 = var8.getOrDefault("preset", "Custom");
      if (!Set.of("Morning", "Day", "Sunset", "Night", "Custom").contains(var9)) {
         throw new IllegalArgumentException("Time preset");
      } else {
         double var10 = Double.parseDouble(var8.getOrDefault("time", "6000"));
         if (Double.isFinite(var10) && !(var10 < 0.0) && !(var10 > 24000.0)) {
            int var12 = TimeMorning.selectedTime(var9, (int)Math.round((double)Math.round(var10 / 250.0) * 250.0));
            var1.onWorldTime((var3, _l_var5, _l_var6x) -> {
               boolean var7 = false;
               return _l_var5 && !_l_var6x ? TimeMorning.visualTime(var3, var12) : var3;
            });
            long[] var13 = new long[]{Long.MIN_VALUE};
            var1.onWorldFrame(var3 -> {
               label29: {
                  boolean var4x = false;
                  long _l_var5 = var3.present() ? var3.identity() : d;
                  int var10000x = 0;
                  if (var4 > 1L) {
                     if (false) {
                        break label29;
                     }

                     long var7;
                     var10000x = (var7 = _l_var5 - var13[0]) == 0L ? 0 : (var7 < 0L ? -1 : 1);
                  }

                  if ((var10000x == 0)) {
                     return;
                  }

                  var13[0] = _l_var5;
               }

               if (var3.present()) {
                  var3.refreshLighting();
               }
            });
            var1.refreshWorld();
            return var1::refreshWorld;
         } else {
            throw new IllegalArgumentException("Time range");
         }
      }
   }
   static {
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "\u008d\u0093\b0\u0003L\u0006\u0001·\u0096³dÂ\nwX¼Ç\u0007\u009eÙ\u0010Ë%\u0004\u0019ï\u0002\u0016\u0004`kz¡\u000b´BÄ\u0084\bô+\u0014ðÏ\u009a\u0003¦V\u0080\u0007È\u0090n\u0013èrB\u0006¥áN\u009e\u0015g";
      int var6 = "\u008d\u0093\b0\u0003L\u0006\u0001·\u0096³dÂ\nwX¼Ç\u0007\u009eÙ\u0010Ë%\u0004\u0019ï\u0002\u0016\u0004`kz¡\u000b´BÄ\u0084\bô+\u0014ðÏ\u009a\u0003¦V\u0080\u0007È\u0090n\u0013èrB\u0006¥áN\u009e\u0015g"
         .length();
      char var3 = 6;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var23 = var13;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var13;
                  var10004 = var8;
               } else {
                  var23 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var32 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                     case 0 -> 23;
                     case 1 -> 21;
                     case 2 -> 3;
                     case 3 -> 79;
                     case 4 -> 16;
                     case 5 -> 52;
                     default -> 126;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var23;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var32 = var23;
                     var10004 = var8;
                  }
               }
            }

            String var39 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     b = var7;
                     c = new String[11];
                     long var0 = 138598482672958L;
                     long var29 = -9223233438372102850L ^ var0;
                     byte var20 = -1;
                     d = var29;
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "Ün\u009a\fÜ\u0006\nAøj\u001d\u0007";
                  var6 = "Ün\u009a\fÜ\u0006\nAøj\u001d\u0007".length();
                  var3 = 5;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
