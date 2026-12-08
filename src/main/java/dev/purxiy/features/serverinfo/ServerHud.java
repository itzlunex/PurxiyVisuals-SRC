package dev.purxiy.features.serverinfo;

import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import net.minecraft.class_642;

public final class ServerHud extends TextHudElement {
   public static int a;
   public static int b;
   private static final String[] c;
   private static final String[] d;

   public ServerHud() {
      super("server_info", "Server", "The address of the server you are on", "server", 0.0, 0.0);
   }

   @Override
   protected String value(HudHelper_W var1) {
      long var2 = 104240548615479L;
      if (var1.mc.method_1496()) {
         int var6 = -1692375840 - -16451;
         int var7 = -1692375840 - -17793;
         int var8 = (int)var2;
         return "Singleplayer";
      } else {
         class_642 var4 = var1.mc.method_1558();
         String var5;
         if (var4 == null) {
            var5 = "Offline";
         } else {
            var5 = var4.field_3761;
         }

         return var5;
      }
   }

   @Override
   protected String sample() {
      return "play.purxiy.dev";
   }
   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "ÕÊdi0¥\fxÉÍ\u0095\u0093\u001eð\u008eYÜ\u008cZ\u0006Ù¸Á'\u0084l\u000b\u009d\u009fIÃ\u0095ð7£dÃÏ\u000fÈ\u0012\u0093UôÎ\u0013=\u0099g²c&ñ²";
      int var4 = "ÕÊdi0¥\fxÉÍ\u0095\u0093\u001eð\u008eYÜ\u008cZ\u0006Ù¸Á'\u0084l\u000b\u009d\u009fIÃ\u0095ð7£dÃÏ\u000fÈ\u0012\u0093UôÎ\u0013=\u0099g²c&ñ²"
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
                     case 0 -> 5;
                     case 1 -> 55;
                     case 2 -> 53;
                     case 3 -> 105;
                     case 4 -> 67;
                     case 5 -> 111;
                     default -> 123;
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
                     d = new String[7];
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

                  var2 = "*^k\u0001 \">6\u0012\u001cw[Þ:\u0091Áë(Ýýé8ÚË\u001euÄöS$E]eõ\u0019\u001c\u0007îÀ\u0088Q7çÔ";
                  var4 = "*^k\u0001 \">6\u0012\u001cw[Þ:\u0091Áë(Ýýé8ÚË\u001euÄöS$E]eõ\u0019\u001c\u0007îÀ\u0088Q7çÔ".length();
                  var1 = '$';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
