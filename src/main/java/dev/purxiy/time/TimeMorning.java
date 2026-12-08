package dev.purxiy.time;

public final class TimeMorning {
   public static int a;
   public static boolean b;
   private static final String[] c;
   private static final String[] d;

   private TimeMorning() {
   }

   public static int selectedTime(String var0, int var1) {

      return switch (var0) {
         case "Morning" -> 0;
         case "Day" -> 6000;
         case "Sunset" -> 12000;
         case "Night" -> 18000;
         default -> Math.floorMod(var1, 24000);
      };
   }

   public static long visualTime(long var0, int var2) {
      return var0 - Math.floorMod(var0, 24000L) + (long)Math.floorMod(var2, 24000);
   }
   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "(_éÐ>ç\u0003ÕÅ´";
      int var4 = "(_éÐ>ç\u0003ÕÅ´".length();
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
                     case 1 -> 116;
                     case 2 -> 20;
                     case 3 -> 29;
                     case 4 -> 71;
                     case 5 -> 55;
                     default -> 68;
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
                     c = var5;
                     d = new String[4];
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

                  var2 = "\u0087\u0088Ýn+\u0094ê\u0005-\tþ\u009eå";
                  var4 = "\u0087\u0088Ýn+\u0094ê\u0005-\tþ\u009eå".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
