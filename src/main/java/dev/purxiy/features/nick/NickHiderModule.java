package dev.purxiy.features.nick;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.SettingFrom;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_310;

public final class NickHiderModule extends FeatureModule {
   public final dev.purxiy.core.setting.BooleanSetting g;
   public final StringSetting E;
   public final StringSetting R;
   public final dev.purxiy.core.setting.BooleanSetting o;
   public final SettingFrom S;
   public final dev.purxiy.core.setting.BooleanSetting l;
   public final StringSetting A;
   public final dev.purxiy.core.setting.BooleanSetting W;
   private static final String[] a;
   private static final String[] b;

   public NickHiderModule() {
      super("nick_hider", "Nick Hider", "Hide your name in screenshots and streams", "venetian-mask");
      this.section("You");
      this.g = this.bool("hide_own", "Hide your name", "Chat, tab, name tags, books, signs and more", true);
      StringSetting var8 = new StringSetting("nickname", "Nickname", "Shown instead of your name · &d colours work", "Purxiy", 64);
      this.E = this.add(var8.placeholder("Purxiy").colorCodes());
      this.E.visibleWhen(this.g::enabled);
      StringSetting var9 = new StringSetting("also_hide", "Also hide", "Server nicks, alts… separated by commas", "", 256);
      this.R = this.add(var9.placeholder("Nick, alt, …").masked());
      this.R.visibleWhen(this.g::enabled);
      this.o = this.bool("hide_own_skin", "Hide your skin", "Wear a default skin, on your head items too", false);
      this.section("Other players");
      this.S = this.add(new SettingFrom("custom_names", "Custom names", "Give chosen players a name, like Henk → Pieter"));
      this.l = this.bool("hide_others", "Hide other names", "Everyone else gets a numbered stand-in", false);
      StringSetting var13 = new StringSetting("others_name", "Their name", "Numbered per player, like Player 3", "Player", 24);
      this.A = this.add(var13.placeholder("Player").colorCodes());
      this.A.visibleWhen(this.l::enabled);
      this.W = this.bool("hide_others_skins", "Hide their skins", "Default skins for everyone else", false);
   }

   @Override
   protected void onEnable() {
      NickPlayer.setEnabled(true);
   }

   @Override
   protected void onDisable() {
      NickPlayer.setEnabled(false);
   }

   @Override
   protected void attach(ModuleContext var1) {
      NickPlayer.install(this);
      var1.own(NickPlayer::release);
      var1.own(MixinListener_F.install(NickPlayer.handler()));
      var1.own(ModuleListener_T.onTick(NickPlayer::tick));
      NickPlayer.tick(class_310.method_1551());
   }
   static {
      String[] var5 = new String[35];
      int var3 = 0;
      String var2 = "\u009c({USÏVÚTÁ\"\u00ad\u0094i¡E®ihñ\u0081\u0080\n\u0098\u0089¬\u0091MrFd\u0005ü\u0096\f\u00ad\u000fï§\u0016Zð\u009e,\u001fDÉ\u0006+·O¼% +3K¸;ã\u0003è2+Ê$\u001f\u009cÜ)eh1üw\u008cS¬Ê¦\u008bÎ\u0011Y\u0001hÍ9í6\u0096\u0090GA\u0091xéá\f\u008f'\u0017\"X[SX$Ä·₎\u0010\r¦\u0086\u001c\u0081\u001cð\u0012öWÞ!§z§\u008b\b±_5#\u0088ûBè\b^¶-\u0010]\\õØ'Î®\u0090\u0083Ò\u0083#Y^é\rØ²¶åé\u0087F₵Ì·£ìÞxn~u*0Í².Z\u001eR[é1\u000b¨\r\u0016iì²ÍÇQíy\u0006\ri\u0098\\¢\u0096.Bg\u0093$s\u0017²ù7Ú|+e½ÈX3ÆEýDÀÜ_¼ZB2ö|VGuP\u007f^:J℺ÔîG\u0099¯\u009d\u0094\tÃüDøSÌ'ã²\u0010#\u0012C\u008a9Õû^\u0004r\r\u0098×÷é¾\r}âc*â\u0095\u0080\u0081xªÎèZ\u0006vÄ÷éO \n¤\u0017-\u0007\u0087½2\u0089ÿ\u001b)y¾\b\u001fPjÑ\u0015½[\f·vNU\u001eâN\u0015·]ç\u0085Yãy7®lxó¬Î/ÒÎBDüµ\u0098\u000324C\u0006\u001b¿I½å\u0080&\u008f\u001f{ÀFr`Òøô¾½j\u001a\u0098uîý\u009eúG\u0007Î,\u0089¹T\u000b©ÿ¬Fpe·Y\u0000Ï\nÓè\u009cÛ%\fyßyc+Îä\u0091dÊo\u0014Óm\u0019J}5ñõ©\u0001\u0099$4³ÀÊQñZöñ\u0098\u0093\\á8ý\u0014¸¿<\u009d\u009bÁQ¤\u001fCfÀ\u008d^©ô\u008f`¼\u0091f<ß\u0087Ç*³\u0085\u001d\u008c\u0012V\u0013\u001b\u001cÙ¿\b:\u0087\u000b\u0080«ø\u0003\u0091ãÁt\u009aB\u0092\r:lDE¦7\u0087qAü\u001er\u0092\n¬JW\u008f#¦)®sM,\u0087 ¤ïá}f\u009e\u008c\u0006\u0000Â\u0094¥n\u0081m\n\u007f[\u008fëÔ:½ön0²\u0016\u0014é\u0090Oá\u007fß\u001dº&\u0004\u001f\u0010}\fÔØä]w\u0005£uÖb\u001bf\r\u001d§w± ¯\u001f¤ôX\u009e!Ì\bû\u0085½vO\u0090·A\u000e\u007f0ÈÎHPÒRÝ³\u001d îì\u000e\u0013;E¯ù|ä×\u001b\u0003Ø¼ì/";
      int var4 = "\u009c({USÏVÚTÁ\"\u00ad\u0094i¡E®ihñ\u0081\u0080\n\u0098\u0089¬\u0091MrFd\u0005ü\u0096\f\u00ad\u000fï§\u0016Zð\u009e,\u001fDÉ\u0006+·O¼% +3K¸;ã\u0003è2+Ê$\u001f\u009cÜ)eh1üw\u008cS¬Ê¦\u008bÎ\u0011Y\u0001hÍ9í6\u0096\u0090GA\u0091xéá\f\u008f'\u0017\"X[SX$Ä·₎\u0010\r¦\u0086\u001c\u0081\u001cð\u0012öWÞ!§z§\u008b\b±_5#\u0088ûBè\b^¶-\u0010]\\õØ'Î®\u0090\u0083Ò\u0083#Y^é\rØ²¶åé\u0087F₵Ì·£ìÞxn~u*0Í².Z\u001eR[é1\u000b¨\r\u0016iì²ÍÇQíy\u0006\ri\u0098\\¢\u0096.Bg\u0093$s\u0017²ù7Ú|+e½ÈX3ÆEýDÀÜ_¼ZB2ö|VGuP\u007f^:J℺ÔîG\u0099¯\u009d\u0094\tÃüDøSÌ'ã²\u0010#\u0012C\u008a9Õû^\u0004r\r\u0098×÷é¾\r}âc*â\u0095\u0080\u0081xªÎèZ\u0006vÄ÷éO \n¤\u0017-\u0007\u0087½2\u0089ÿ\u001b)y¾\b\u001fPjÑ\u0015½[\f·vNU\u001eâN\u0015·]ç\u0085Yãy7®lxó¬Î/ÒÎBDüµ\u0098\u000324C\u0006\u001b¿I½å\u0080&\u008f\u001f{ÀFr`Òøô¾½j\u001a\u0098uîý\u009eúG\u0007Î,\u0089¹T\u000b©ÿ¬Fpe·Y\u0000Ï\nÓè\u009cÛ%\fyßyc+Îä\u0091dÊo\u0014Óm\u0019J}5ñõ©\u0001\u0099$4³ÀÊQñZöñ\u0098\u0093\\á8ý\u0014¸¿<\u009d\u009bÁQ¤\u001fCfÀ\u008d^©ô\u008f`¼\u0091f<ß\u0087Ç*³\u0085\u001d\u008c\u0012V\u0013\u001b\u001cÙ¿\b:\u0087\u000b\u0080«ø\u0003\u0091ãÁt\u009aB\u0092\r:lDE¦7\u0087qAü\u001er\u0092\n¬JW\u008f#¦)®sM,\u0087 ¤ïá}f\u009e\u008c\u0006\u0000Â\u0094¥n\u0081m\n\u007f[\u008fëÔ:½ön0²\u0016\u0014é\u0090Oá\u007fß\u001dº&\u0004\u001f\u0010}\fÔØä]w\u0005£uÖb\u001bf\r\u001d§w± ¯\u001f¤ôX\u009e!Ì\bû\u0085½vO\u0090·A\u000e\u007f0ÈÎHPÒRÝ³\u001d îì\u000e\u0013;E¯ù|ä×\u001b\u0003Ø¼ì/"
         .length();
      char var1 = '"';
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
                     case 0 -> 113;
                     case 1 -> 21;
                     case 2 -> 44;
                     case 3 -> 75;
                     case 4 -> 28;
                     case 5 -> 80;
                     default -> 19;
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
                     b = new String[35];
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

                  var2 = "\u000b\fyæ\u008b\u000f¬\u009bÃ\u0011Û!xì!\u0002tÑf/\u009f\u001f¤¬\u009b\u008aF";
                  var4 = "\u000b\fyæ\u008b\u000f¬\u009bÃ\u0011Û!xì!\u0002tÑf/\u009f\u001f¤¬\u009b\u008aF".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
