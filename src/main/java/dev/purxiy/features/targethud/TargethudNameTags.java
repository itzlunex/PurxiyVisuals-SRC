package dev.purxiy.features.targethud;

final class TargethudNameTags {
   final dev.purxiy.core.setting.ModeSetting T;
   final dev.purxiy.core.setting.ModeSetting f;
   final dev.purxiy.core.setting.ModeSetting t;
   final dev.purxiy.core.setting.BooleanSetting a;
   final dev.purxiy.core.setting.BooleanSetting M;
   final dev.purxiy.core.setting.NumberSetting Z;
   private static final String[] b;
   private static final String[] c;

   private TargethudNameTags(long var1) {
      super();
      dev.purxiy.core.module.SettingGroup var3 = dev.purxiy.core.module.ModuleRegistry.byId("name_tags");
      this.T = (dev.purxiy.core.setting.ModeSetting)var3.setting("font");
      this.f = (dev.purxiy.core.setting.ModeSetting)var3.setting("health");
      this.t = (dev.purxiy.core.setting.ModeSetting)var3.setting("style");
      this.a = (dev.purxiy.core.setting.BooleanSetting)var3.setting("team_colours");
      this.M = (dev.purxiy.core.setting.BooleanSetting)var3.setting("faces");
      this.Z = (dev.purxiy.core.setting.NumberSetting)var3.setting("opacity");
   }

   static TargethudNameTags current() {
      long var0 = 23640687131728L;
      long var2 = var0 ^ 24766535423529L;
      return new TargethudNameTags(var2);
   }

   boolean enabled() {
      return dev.purxiy.loader.fabric.LoaderHost.moduleActive("name_tags");
   }

   TargethudISO88591.Inner_g look() {
      String var3 = this.t.get();

      return switch (var3) {
         case "Solid" -> TargethudISO88591.Inner_g.w;
         case "Minimal" -> TargethudISO88591.Inner_g.F;
         default -> TargethudISO88591.Inner_g.O;
      };
   }
   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "\u007f`Õ0¯ë<\u0005\u0094~\u001e\u0005w\tQ|=\u0086\tû\u0000\u001a\u001a\u0006\u009c\u009fNwÁñ\u0007ª]\u0006§?G¿\u0005Ñù*6\b\tÊ\u009eNÚgpÍk£\u0005\u0092\u000fïVÿ";
      int var4 = "\u007f`Õ0¯ë<\u0005\u0094~\u001e\u0005w\tQ|=\u0086\tû\u0000\u001a\u001a\u0006\u009c\u009fNwÁñ\u0007ª]\u0006§?G¿\u0005Ñù*6\b\tÊ\u009eNÚgpÍk£\u0005\u0092\u000fïVÿ"
         .length();
      char var1 = 7;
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
                     case 0 -> 31;
                     case 1 -> 99;
                     case 2 -> 58;
                     case 3 -> 77;
                     case 4 -> 118;
                     case 5 -> 63;
                     default -> 58;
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
                     b = var5;
                     c = new String[10];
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

                  var2 = "%¶æSÿ_ÐpÓC«ñ\u0004\u0017Ùÿì";
                  var4 = "%¶æSÿ_ÐpÓC«ñ\u0004\u0017Ùÿì".length();
                  var1 = '\f';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
