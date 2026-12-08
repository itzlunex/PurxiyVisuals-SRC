package dev.purxiy.features.ping;

import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.ui.theme.ThemePalette;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class PingHud extends TextHudElement {
   public static boolean a;
   public static boolean b;
   private static final String[] c;
   private static final String[] d;

   public PingHud() {
      super("ping", "Ping", "Your connection to the server", "wifi", 0.0, 0.0);
   }

   private static int z(int var0, byte var1, int var2, HudHelper_W var3) {
      class_634 var7 = var3.mc.method_1562();
      boolean var6 = false;
      if (var7 != null && var3.player != null) {
         class_640 var8 = var7.method_2871(var3.player.method_5667());
         class_640 var10000 = var8;
         if (!var6) {
            if (var8 == null) {
               return -1;
            }

            var10000 = var8;
         }

         return var10000.method_2959();
      } else {
         return -1;
      }
   }

   @Override
   protected String value(HudHelper_W var1) {
      long var2 = 24537442885558L;
      long var10001 = var2 ^ 62320737539631L;
      int var4 = (int)((var2 ^ 62320737539631L) >>> 32);
      int var5 = (int)((var2 ^ 62320737539631L) << 32 >>> 56);
      int var6 = (int)(var10001 << 40 >>> 40);
      if (var1.mc.method_1496()) {
         int var8 = -294776430 - -30636;
         return "Local";
      } else {
         int var7 = z(var4, (byte)var5, var6, var1);
         return var7 < 0 ? "—" : Integer.toString(var7);
      }
   }

   @Override
   protected String sample() {
      return "24";
   }

   @Override
   protected String label(HudHelper_W var1) {
      String var4;
      if (var1.live() && var1.mc.method_1496()) {
         var4 = null;
      } else {
         var4 = "ms";
      }

      return var4;
   }

   @Override
   protected int valueColor(HudHelper_W var1) {
      long var2 = 68272715740636L;
      long var10001 = var2 ^ 18591940705349L;
      int var4 = (int)((var2 ^ 18591940705349L) >>> 32);
      int var5 = (int)((var2 ^ 18591940705349L) << 32 >>> 56);
      int var6 = (int)(var10001 << 40 >>> 40);
      int var7 = var1.live() ? z(var4, (byte)var5, var6, var1) : 24;
      return var7 > 180 && !var1.mc.method_1496() ? ThemePalette.PINK : ThemePalette.TEXT;
   }
   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "ÊÇ'è.[â\u009a2ìf\u0011³ÛÌ[7À\r÷\u0081ñ÷ý_áM\tó\u000288\u0004\u0088\u0085\\s\u0005imò®\f\u0004\u0094\tûâ";
      int var4 = "ÊÇ'è.[â\u009a2ìf\u0011³ÛÌ[7À\r÷\u0081ñ÷ý_áM\tó\u000288\u0004\u0088\u0085\\s\u0005imò®\f\u0004\u0094\tûâ".length();
      char var1 = 29;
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
                     case 0 -> 19;
                     case 1 -> 70;
                     case 2 -> 27;
                     case 3 -> 40;
                     case 4 -> 82;
                     case 5 -> 28;
                     default -> 38;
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

                  var2 = "¹\u0082±\u009d\u0002þZ";
                  var4 = "¹\u0082±\u009d\u0002þZ".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
