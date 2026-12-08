package dev.purxiy.features.profile;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_YJ;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_1297;
import net.minecraft.class_310;

public final class ProfileModule extends FeatureModule {
   public static String U;
   public static final String f;
   public final StringSetting m;
   public final ModeSetting v;
   public final BooleanSetting R;
   public final BooleanSetting o;
   public final BooleanSetting n;
   public final BooleanSetting I;
   public final BooleanSetting Z;
   private static final String[] a;
   private static final String[] b;

   public ProfileModule() {
      super("profile", "Profile", "What your profile keeps, and whether purxiy.com shows it", "circle-user-round");
      this.section("You");
      StringSetting var10 = new StringSetting("name", "Display name", "Shown instead of your Minecraft name", "", 24);
      this.m = this.add(var10.placeholder("Your Minecraft name"));
      String[] var85 = new String[2];
      var85[0] = "Photo";
      var85[1] = "Skin";
      this.v = this.mode("portrait", "Portrait", "Your own photo, or your skin as a 3D model", "Photo", var85);
      this.section("Statistics");
      this.R = this.bool("track", "Keep statistics", "Play time, distance, blocks, fights and your records", true);
      this.n = this.bool("idle", "Count idle time", "Keep counting while you stand still for a while", false);
      this.section("Journey");
      this.o = this.bool("journey", "Record your route", "Draws the map of where you went in each session", true);
      this.section("Friends");
      this.I = this.bool("middle_click", "Middle-click friends", "Middle-click a player to add them as a friend, or to remove them", true);
      this.section("Website");
      this.Z = this.bool("sync", "Show on purxiy.com", "Your statistics in your dashboard on the website. Never your route or what you type", false);
   }

   public String displayName() {
      String var1 = this.m.get().trim();
      return var1.isEmpty() ? dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(class_310.method_1551().method_1548().method_1676()) : var1;
   }

   public boolean photoPortrait() {
      return this.v.is("Photo");
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      ProfileKill.install(this, var1);
      var1.own(ProfileKill::uninstall);
      var1.own(MixinListener_YJ.install(new MixinListener_YJ.u() {
         @Override
         public void onBlockBroken() {
            ProfileKill.onBlockBroken();
         }

         @Override
         public void onBlockPlaced() {
            ProfileKill.onBlockPlaced();
         }

         @Override
         public void onDamage(class_1297 var1, int var2) {
            ProfileKill.onDamage(var1, var2);
         }

         @Override
         public void onEntityEvent(class_1297 var1, byte var2) {
            ProfileKill.onEntityEvent(var1, var2);
         }

         @Override
         public void onDeath() {
            ProfileKill.onDeath();
         }

         @Override
         public void onChat() {
            ProfileKill.onChat();
         }
      }));
      var1.own(ModuleListener_T.onTick(ProfileKill::tick));
      var1.own(ModuleListener_T.onDisconnect(var0 -> ProfileKill.endSession()));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_Q.install(ProfileKill::snapshotForUi));
   }
   static {
      long var0 = 32585219446793L;
      String[] var7 = new String[36];
      int var5 = 0;
      String var4 = "#tr\u0084)ò\u000eÉÂø#Øiæ\u001d\u0082\u001aì\u008fþ~\u0014¥î¤>¨\u008b(\u009ceÌ\u008a&!\u001ez¤ô\u001dO\u008eÊ\u0003\u008f¼º\u0088\u0097l6ï$ÛÊ\u0000ÙæÂp\u0012\u001b¸\u0089\u0086ÜÛ\u001c\u001b\f\"À'\u008e\u001f\u0082\u0083H[\u0089¶_®ÿÍa¼\u0084¿\u000fñHMw\f-tå\u0084\u001cÃ4uw\u008f\u0011åÇìMÇ\u0083RÌ\u0093\n\u008f¯ÿt¶@D\u0007g\u008b&ºäº*\u0014?*J÷Ç3RÌ\u008cÒ\u0081\u007f_é½ÜÃ#ßô\u0004v\u008b³\u008b/ìô\u001dG\u0097\u0011ýn\u0002¥vû>tÖîU\u0092ìîìq£³\u00ad_W!«ñå/%ï¦;³àÁ9n\u0000£\u0098-ó\u0085\u0005ì\u0018+ÎI\bÒÙ{_+0V?\u0004\u0016&!~\u0004\u0082Ö- \u0007)Ü\u0019SÂì\u001f\fçÆn~¶\u0090(\u007f\u001f\u0087¿Ò\u0005c\"tÇi\u0003Ó\u0093P\b&\u0085ÁÔ|A¼\u0011*føæ}-¼\u0090{\u0089\u0091ï)¬®CU\u0083nØÈ6:\u0014\u0091_wßà\u009fü\u0089`GHðiI¡ð\u009a¹±8k\u008f\u009crô\u008d³\u0092¤\u0084JÌ\u0018¥èP\u0011Y\u008a*Tü\u0012àíÞ·\u0094u/Ï\u008bâ\u0090¥\u0005\u007fÁ,>fôÂÖ@Ì`{Ù#k[\u000eØõ-\u00057 þ\u00978/'\u0017\u008eÉ2dkö£\\,\u0015æG \u0086ÙK\u0010èÔV\u009bEIò\u0015¬\u008b4ÇD\u0086^\u009e\nv'\u0084L\u008dë\u008b\u0013¬ù¾\u0007ù¿@\u0095·«J@\u0090¼¿%yi\u0085\u0087v»ÞR´K\u0092v7Ct\u0000Ìéó[6\u0082Æ\u001f\u0010]c¦n}\nø\u000eNWèü¸Æ\u001fXþÉY\t\u0089KW!\u0010%5\u00022\u008aLæ\u0085%¸\u0012ñçE|\u00009,\u0085tÌ\u00100\u0017n\u0088Ú¸«\f\u0099Ôº(ÙÈã³\u0086=À\u0082\u000fÄEò\u0083½=\u0081Û\u009cr\u0088t%q\u0093\u0013\u0005\u0097\u008a\u0090 #?îä0µb¬\u0013\u001fÔ\u008bÆS\u0007¤jÏ/Füt\u0007\u0092\u0095 \u009aYzl\u0004SÐ4½\u0011¡\u0082bd;*\u001dÔÊ\u0094;ciAdü\u001f\u0007yÔ7R\u0007Ì§\u0004\u001a\u008eFÎ\n¨Ý`§\"=\u0012Óù`";
      int var6 = "#tr\u0084)ò\u000eÉÂø#Øiæ\u001d\u0082\u001aì\u008fþ~\u0014¥î¤>¨\u008b(\u009ceÌ\u008a&!\u001ez¤ô\u001dO\u008eÊ\u0003\u008f¼º\u0088\u0097l6ï$ÛÊ\u0000ÙæÂp\u0012\u001b¸\u0089\u0086ÜÛ\u001c\u001b\f\"À'\u008e\u001f\u0082\u0083H[\u0089¶_®ÿÍa¼\u0084¿\u000fñHMw\f-tå\u0084\u001cÃ4uw\u008f\u0011åÇìMÇ\u0083RÌ\u0093\n\u008f¯ÿt¶@D\u0007g\u008b&ºäº*\u0014?*J÷Ç3RÌ\u008cÒ\u0081\u007f_é½ÜÃ#ßô\u0004v\u008b³\u008b/ìô\u001dG\u0097\u0011ýn\u0002¥vû>tÖîU\u0092ìîìq£³\u00ad_W!«ñå/%ï¦;³àÁ9n\u0000£\u0098-ó\u0085\u0005ì\u0018+ÎI\bÒÙ{_+0V?\u0004\u0016&!~\u0004\u0082Ö- \u0007)Ü\u0019SÂì\u001f\fçÆn~¶\u0090(\u007f\u001f\u0087¿Ò\u0005c\"tÇi\u0003Ó\u0093P\b&\u0085ÁÔ|A¼\u0011*føæ}-¼\u0090{\u0089\u0091ï)¬®CU\u0083nØÈ6:\u0014\u0091_wßà\u009fü\u0089`GHðiI¡ð\u009a¹±8k\u008f\u009crô\u008d³\u0092¤\u0084JÌ\u0018¥èP\u0011Y\u008a*Tü\u0012àíÞ·\u0094u/Ï\u008bâ\u0090¥\u0005\u007fÁ,>fôÂÖ@Ì`{Ù#k[\u000eØõ-\u00057 þ\u00978/'\u0017\u008eÉ2dkö£\\,\u0015æG \u0086ÙK\u0010èÔV\u009bEIò\u0015¬\u008b4ÇD\u0086^\u009e\nv'\u0084L\u008dë\u008b\u0013¬ù¾\u0007ù¿@\u0095·«J@\u0090¼¿%yi\u0085\u0087v»ÞR´K\u0092v7Ct\u0000Ìéó[6\u0082Æ\u001f\u0010]c¦n}\nø\u000eNWèü¸Æ\u001fXþÉY\t\u0089KW!\u0010%5\u00022\u008aLæ\u0085%¸\u0012ñçE|\u00009,\u0085tÌ\u00100\u0017n\u0088Ú¸«\f\u0099Ôº(ÙÈã³\u0086=À\u0082\u000fÄEò\u0083½=\u0081Û\u009cr\u0088t%q\u0093\u0013\u0005\u0097\u008a\u0090 #?îä0µb¬\u0013\u001fÔ\u008bÆS\u0007¤jÏ/Füt\u0007\u0092\u0095 \u009aYzl\u0004SÐ4½\u0011¡\u0082bd;*\u001dÔÊ\u0094;ciAdü\u001f\u0007yÔ7R\u0007Ì§\u0004\u001a\u008eFÎ\n¨Ý`§\"=\u0012Óù`"
         .length();
      char var3 = '4';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var8 = 0;
               var26 = var15;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var15;
                  var10004 = var8;
               } else {
                  var26 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var36 = var15;
                  var10004 = var8;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var8 % 7) {
                     case 0 -> 97;
                     case 1 -> 70;
                     case 2 -> 1;
                     case 3 -> 90;
                     case 4 -> 42;
                     case 5 -> 11;
                     default -> 35;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var26;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var36 = var26;
                     var10004 = var8;
                  }
               }
            }

            String var43 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var43;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[36];
                     int var12 = 697410170;
                     var10001 = 697410038;
                     int var32 = (int)var0;
                     U = "Photo";
                     int var13 = 697410175;
                     var10001 = 697426084;
                     int var33 = (int)var0;
                     f = "Skin";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     a = var7;
                     b = new String[36];
                     f = "Skin";
                     break label52;
                  }
                  var7[var5++] = var43;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "\u0005\u0088\u008as a\"Pè\u0003\u0006Zô´©\u009bl«ãïQÞø\rÕîa\u009eSû\b\u001d\"ÿ¥µ4LX\u001c\u000e[\u0080²\u0087\u0083\u0093\u0011ÀË\u009f\u0015\u0090\u0004\u0098\u000fV\u0088Äsi`\u0000EÔ;ÒËL½ÂÙ\u008d¸ÖÔ÷¹~µ\u00006s\u0005mæµ_Q";
                  var6 = "\u0005\u0088\u008as a\"Pè\u0003\u0006Zô´©\u009bl«ãïQÞø\rÕîa\u009eSû\b\u001d\"ÿ¥µ4LX\u001c\u000e[\u0080²\u0087\u0083\u0093\u0011ÀË\u009f\u0015\u0090\u0004\u0098\u000fV\u0088Äsi`\u0000EÔ;ÒËL½ÂÙ\u008d¸ÖÔ÷¹~µ\u00006s\u0005mæµ_Q"
                     .length();
                  var3 = 'S';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
