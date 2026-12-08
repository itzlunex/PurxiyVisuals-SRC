package dev.purxiy.features.hudhider;

import dev.purxiy.loader.api.HudLayer;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.api.ModuleEntrypoint;
import java.util.EnumSet;
import java.util.Locale;

public final class HudHiderEntrypoint implements ModuleEntrypoint {
   public static int a;
   public static int b;
   private static final String[] c;
   private static final String[] d;

   @Override
   public AutoCloseable start(ModuleContext var1) {
      boolean var8 = false;
      EnumSet var4 = EnumSet.noneOf(HudLayer.class);

      for (HudLayer _f_var8 : HudLayer.values()) {
         String var9 = _f_var8.name().toLowerCase(Locale.ROOT);
         boolean var10 = _f_var8 == HudLayer.SCOREBOARD || _f_var8 == HudLayer.TITLES;
         String var11 = var1.settings().getOrDefault(var9, Boolean.toString(var10));
         switch (var11) {
            case "true":
               var4.add(_f_var8);
            case "false":
               break;
            default:
               int var17 = -1292874480 + -((char)-26143);
               throw new IllegalArgumentException("Invalid HUD visibility setting: " + var9);
         }
      }

      return var1.hideHudLayers(var4);
   }
   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "µNêN W¯/éF\u009e\u0095\u000f¢C\u008fÀÌ\u008dê,ñv\u000bd,\tï×bäv×âi\u0016X\u0005u²»¶\u0084";
      int var4 = "µNêN W¯/éF\u009e\u0095\u000f¢C\u008fÀÌ\u008dê,ñv\u000bd,\tï×bäv×âi\u0016X\u0005u²»¶\u0084".length();
      char var1 = 4;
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
                  case 0 -> 28;
                  case 1 -> 94;
                  case 2 -> 80;
                  case 3 -> 21;
                  case 4 -> 125;
                  case 5 -> 37;
                  default -> 119;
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
            c = var5;
            d = new String[3];
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
