package dev.purxiy.features.hudsettings;

import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.module.FeatureModule;

public final class HudSettingsModule extends FeatureModule {
   public final dev.purxiy.core.setting.NumberSetting C;
   public final BooleanSetting K;
   public final BooleanSetting I;
   public final BooleanSetting D;
   public final BooleanSetting L;
   public static boolean Z;
   public static boolean t;
   private static final String[] a;
   private static final String[] b;

   public HudSettingsModule() {
      super("hud", "HUD", "Scale, glass and the HUD editor", "layout-dashboard");
      this.C = this.number("scale", "HUD scale", "Size of every HUD element together", 1.0, 0.75, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.K = this.bool("glass", "Frosted glass", "Blur the world behind HUD panels", true);
      this.I = this.bool("chat_editor", "Edit in chat", "Open the chat (T) to move, resize and arrange your HUD", true);
      this.D = this.bool("snap", "Snap to guides", "Magnetic centre lines and alignment with other elements", true);
      this.L = this.bool("no_overlap", "Prevent overlap", "Elements push each other aside instead of stacking", true);
   }

   public <S extends Setting<?>> S internal(S var1) {
      var1.visibleWhen(() -> false);
      return this.add((S)var1);
   }

   @Override
   protected void attach(ModuleContext var1) {
      var1.own(RenderBridge.leaseHud(this.C.floatValue(), this.K.enabled(), this.L.enabled(), this.I.enabled(), this.D.enabled()));
   }
   static {
      String[] var5 = new String[19];
      int var3 = 0;
      String var2 = "èE\u000eòï\u0088\u0007i&\u008co©ËZ\u0085ìx8E\u0083þG ¦â{\u0007ÜÊ>\u009a6\u009c¡\u001b\u001d\u008coÎÄ\u0012y7Gì\u0096ù,pBp\u0018ÇZ=¶yDÝ@LÉbgkâÖ }Ü\u001fËÇ7\u001cB\u000eÚw\u000bÞ'®Û\u009dx\u0005%Y\u0093q\\\"w\u0098æ\u000bÏÜ¨\u008fTè\u001fÑH5¡YzÍàê£gV\tN¤\\Ì ð \u0086\u008dÜ7 ùÜ%shÝ\"QcR\u000bì£´æx¨\u0086/\u0013º\u0090V\u0002OÒ²È^x\u0014Ï7WÓé|é¥ü\u00adyÑû\u0014\u0090ÀI\u0002+§òO\u0095\u000bm8\u0088/\u0005ac:~'~\u0003è2W\tÛ}5I\u001fu\u008c{7\u0005Ú\u001búÈg\u0003j\"\u0003\u000f\u0019lWþ@\u0012¦wÏ÷'2Z\bl2XVÈ\u007f³ZØ-O\u0083\u0081{\u0098A¥ãU`\u0083\u001d3ÿw£>/\u008bÒ¾õT'ÆÈ\u001c×\u0096\u001c\u0086\u0002\u0089ñ^àü¼¿ê\u008cÈ\u0004üF¨\"\n/§R \u008eø\b\fÒ[\u000e\u007f±üÜô\u008aÆ=³½\u00ad\u000e\u008fI þ\u000fëK\u0080:On\"86ê3\u0016\u0011Æ(§£äG©Æ\u000fä8;QÁ\u008c¼\u0012\f«\u0082ºõ56ÿ\u0014±\u0085a§";
      int var4 = "èE\u000eòï\u0088\u0007i&\u008co©ËZ\u0085ìx8E\u0083þG ¦â{\u0007ÜÊ>\u009a6\u009c¡\u001b\u001d\u008coÎÄ\u0012y7Gì\u0096ù,pBp\u0018ÇZ=¶yDÝ@LÉbgkâÖ }Ü\u001fËÇ7\u001cB\u000eÚw\u000bÞ'®Û\u009dx\u0005%Y\u0093q\\\"w\u0098æ\u000bÏÜ¨\u008fTè\u001fÑH5¡YzÍàê£gV\tN¤\\Ì ð \u0086\u008dÜ7 ùÜ%shÝ\"QcR\u000bì£´æx¨\u0086/\u0013º\u0090V\u0002OÒ²È^x\u0014Ï7WÓé|é¥ü\u00adyÑû\u0014\u0090ÀI\u0002+§òO\u0095\u000bm8\u0088/\u0005ac:~'~\u0003è2W\tÛ}5I\u001fu\u008c{7\u0005Ú\u001búÈg\u0003j\"\u0003\u000f\u0019lWþ@\u0012¦wÏ÷'2Z\bl2XVÈ\u007f³ZØ-O\u0083\u0081{\u0098A¥ãU`\u0083\u001d3ÿw£>/\u008bÒ¾õT'ÆÈ\u001c×\u0096\u001c\u0086\u0002\u0089ñ^àü¼¿ê\u008cÈ\u0004üF¨\"\n/§R \u008eø\b\fÒ[\u000e\u007f±üÜô\u008aÆ=³½\u00ad\u000e\u008fI þ\u000fëK\u0080:On\"86ê3\u0016\u0011Æ(§£äG©Æ\u000fä8;QÁ\u008c¼\u0012\f«\u0082ºõ56ÿ\u0014±\u0085a§"
         .length();
      char var1 = 31;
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
                     case 0 -> 17;
                     case 1 -> 64;
                     case 2 -> 105;
                     case 3 -> 49;
                     case 4 -> 43;
                     case 5 -> 61;
                     default -> 118;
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
                     b = new String[19];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[19];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "\u0003\t³:Sª\u008f}\u0096\u007fÎ\u0096È\u008e_v\r\\\u0089!GÔ\u008b\u0017.ãÆ¯LÐ";
                  var4 = "\u0003\t³:Sª\u008f}\u0096\u007fÎ\u0096È\u008e_v\r\\\u0089!GÔ\u008b\u0017.ãÆ¯LÐ".length();
                  var1 = 16;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
