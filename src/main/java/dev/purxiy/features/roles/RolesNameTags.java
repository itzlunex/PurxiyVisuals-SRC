package dev.purxiy.features.roles;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.BooleanSetting;

final class RolesNameTags {
   final dev.purxiy.core.setting.ModeSetting o;
   final dev.purxiy.core.setting.ModeSetting d;
   final dev.purxiy.core.setting.ModeSetting H;
   final BooleanSetting C;
   final BooleanSetting X;
   final NumberSetting e;
   private static final String[] a;
   private static final String[] b;

   private RolesNameTags(long var1) {
      super();
      dev.purxiy.core.module.SettingGroup var3 = dev.purxiy.core.module.ModuleRegistry.byId("name_tags");
      this.o = (dev.purxiy.core.setting.ModeSetting)var3.setting("font");
      this.d = (dev.purxiy.core.setting.ModeSetting)var3.setting("health");
      this.H = (dev.purxiy.core.setting.ModeSetting)var3.setting("style");
      this.C = (BooleanSetting)var3.setting("team_colours");
      this.X = (BooleanSetting)var3.setting("faces");
      this.e = (NumberSetting)var3.setting("opacity");
   }

   static RolesNameTags current() {
      long var0 = 29419877928899L;
      long var2 = var0 ^ 125696724246547L;
      return new RolesNameTags(var2);
   }

   boolean enabled() {
      return dev.purxiy.loader.fabric.LoaderHost.moduleActive("name_tags");
   }

   RolesISO885914.Inner_e look() {
      String var3 = this.H.get();

      return switch (var3) {
         case "Solid" -> RolesISO885914.Inner_e.y;
         case "Minimal" -> RolesISO885914.Inner_e.o;
         default -> RolesISO885914.Inner_e.G;
      };
   }
   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "p¶\u0016ñµ\tY¹\u0099®èiÌz¦\f\u008b\u000b\u0096t\u0084,O,\u0005máA\u0005ý3\u0096<\u0013\u0006¹OOý\u00947\t\u009a£áíç\u0001-w\u009a\u0005ÏÃLá±\u0007òGÁDXò2";
      int var4 = "p¶\u0016ñµ\tY¹\u0099®èiÌz¦\f\u008b\u000b\u0096t\u0084,O,\u0005máA\u0005ý3\u0096<\u0013\u0006¹OOý\u00947\t\u009a£áíç\u0001-w\u009a\u0005ÏÃLá±\u0007òGÁDXò2"
         .length();
      char var1 = 5;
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
                     case 0 -> 42;
                     case 1 -> 12;
                     case 2 -> 57;
                     case 3 -> 48;
                     case 4 -> 99;
                     case 5 -> 7;
                     default -> 104;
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

                  var2 = "\u0092\nê\u0006\u0007\u0094ÊdÅ\u0006\u009ch";
                  var4 = "\u0092\nê\u0006\u0007\u0094ÊdÅ\u0006\u009ch".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
