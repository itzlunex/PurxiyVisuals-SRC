package dev.purxiy.features.motion;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.prefs.PrefsHelper_G;
import dev.purxiy.loader.fabric.bridge.RenderBridge;

public final class MotionModule extends PrefsHelper_G {
   public final NumberSetting k;
   public final NumberSetting C;
   public final NumberSetting G;
   public final NumberSetting s;
   public final NumberSetting t;
   public final NumberSetting u;
   public final NumberSetting q;
   public final BooleanSetting g;
   public static boolean f;
   public static boolean Z;
   private static final String[] a;
   private static final String[] b;

   public MotionModule() {
      super("motion", "Motion", "Animation speeds for every kind of animation", "waves");
      this.k = this.number("global", "Overall speed", "Scales every animation in Purxiy", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.C = this.number("menu", "Menu transitions", "Opening, closing and moving between views", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.G = this.number("orbit", "Orbit", "How quickly the ring turns to a category", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.s = this.number("hover", "Hover", "Highlights that follow your cursor", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.t = this.number("toggles", "Switches", "Switches, sliders and button presses", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.u = this.number("panels", "Panels", "Settings panels opening and closing", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.q = this.number("cascade", "Cascade", "Modules flowing in one after another", 1.0, 0.5, 2.0, 0.05, NumberSetting.a.MULTIPLIER);
      this.g = this.bool("reduce", "Reduce motion", "Calmer: no parallax, floating or cascades", false);
   }

   @Override
   protected AutoCloseable apply(ModuleContext var1) {
      AutoCloseable var4 = var1.own(
         RenderBridge.leaseMotion(
            this.k.floatValue(),
            this.g.enabled(),
            this.C.floatValue(),
            this.G.floatValue(),
            this.s.floatValue(),
            this.t.floatValue(),
            this.u.floatValue(),
            this.q.floatValue()
         )
      );
      var1.metric("applied", 1.0);
      return var4;
   }
   static {
      String[] var5 = new String[29];
      int var3 = 0;
      String var2 = " \u0000\u000f4\u000f\rº«ÏÕW{û\f+Ñ\u0092\u008a\u0007\u0005\u008d\f\u0091ÈM\b~j{¼mzù\u009e\u0007¢uÌ\u009cÀ\u0087\u000e q¸\u0092h_à<£Ê<\u008f\u0012\u0092KßRÑs«5ÞKfG\u009a©ßZ\u0014÷3ì)f\u0082ë\\ø9\u0002oôÃÊ=´r\"r#¸\u000bAÜjÏ\u001f\u000e\u0010\u009d¿\u009d©\r\u0097\u001bqú\u0000\u0095©s#«\u0010\u001b®\ru\u0007~\u0088\u0093\\¨]Yù\u0080Òþ\rX£,¢\b{\u001eiN\u009d\u00ad\u008dg)do/ÑD÷E%¤\u000b\u000b¶[ä\u0080ÓÕæ\u0006Â©Pb+Ð¶A|Ì\u0013\u0099(´%í\u001f\u008c{æb8\u0007\u0018\rÚ¯i\u000e3\u0006\u0089?a\u0010\u009cW(=\u0000u¾cùd@¼\u008fô\u0015ÃÐ @[Y\u001cw>Ö\u0089¶\u0098¼ïÀqÝ)£.N\u0080&\u0092\u0086·\u000e\u0007\u0016½~\u0085\u0096¤Ä\u0006\u0005§ kÒP\u0005©kÂ\u0096·\u0005zÑKs\u0016\u0006TB~|%J\u0005á&ï?\u0012#Ý\u0088\u0012°ôý\u0083¨Ä\u009cÁ¦o%\u0090z\u0084\u0007R\u008fÔû¦\u0018\"l\u00120\u000eQE¤f\u0098Ñ$\u001dãÇ\u0097Y3\u0087H\u0094¥K\u0007ý)[¹maì\u009féÓ¡6jÚýí\u0091ÿ\u009cÁa\u00ad\u008de\u0006³ ¦ >Á\u0006Ë\u0004Å \u0016Å\u0006> ³óÆ+\u0007ÁôAgê}ñ,ð\u000eú\u0013_©ñg\u000bª\u00ad$²¡<\u0091«U\u001b\rÿ?²¯\u0080`s\u000fä\u0096XM©\u0094©\u009e`\u0013Þb\u0010VPÿ$I;\u009d\u0096±?b6¶\u001f\u0010\u008e\tjÇÈ¦\u0019\u008d\u0016¦\u0086Aen&'n\u0081\u0001\u0082':!\u0001\u008d";
      int var4 = " \u0000\u000f4\u000f\rº«ÏÕW{û\f+Ñ\u0092\u008a\u0007\u0005\u008d\f\u0091ÈM\b~j{¼mzù\u009e\u0007¢uÌ\u009cÀ\u0087\u000e q¸\u0092h_à<£Ê<\u008f\u0012\u0092KßRÑs«5ÞKfG\u009a©ßZ\u0014÷3ì)f\u0082ë\\ø9\u0002oôÃÊ=´r\"r#¸\u000bAÜjÏ\u001f\u000e\u0010\u009d¿\u009d©\r\u0097\u001bqú\u0000\u0095©s#«\u0010\u001b®\ru\u0007~\u0088\u0093\\¨]Yù\u0080Òþ\rX£,¢\b{\u001eiN\u009d\u00ad\u008dg)do/ÑD÷E%¤\u000b\u000b¶[ä\u0080ÓÕæ\u0006Â©Pb+Ð¶A|Ì\u0013\u0099(´%í\u001f\u008c{æb8\u0007\u0018\rÚ¯i\u000e3\u0006\u0089?a\u0010\u009cW(=\u0000u¾cùd@¼\u008fô\u0015ÃÐ @[Y\u001cw>Ö\u0089¶\u0098¼ïÀqÝ)£.N\u0080&\u0092\u0086·\u000e\u0007\u0016½~\u0085\u0096¤Ä\u0006\u0005§ kÒP\u0005©kÂ\u0096·\u0005zÑKs\u0016\u0006TB~|%J\u0005á&ï?\u0012#Ý\u0088\u0012°ôý\u0083¨Ä\u009cÁ¦o%\u0090z\u0084\u0007R\u008fÔû¦\u0018\"l\u00120\u000eQE¤f\u0098Ñ$\u001dãÇ\u0097Y3\u0087H\u0094¥K\u0007ý)[¹maì\u009féÓ¡6jÚýí\u0091ÿ\u009cÁa\u00ad\u008de\u0006³ ¦ >Á\u0006Ë\u0004Å \u0016Å\u0006> ³óÆ+\u0007ÁôAgê}ñ,ð\u000eú\u0013_©ñg\u000bª\u00ad$²¡<\u0091«U\u001b\rÿ?²¯\u0080`s\u000fä\u0096XM©\u0094©\u009e`\u0013Þb\u0010VPÿ$I;\u009d\u0096±?b6¶\u001f\u0010\u008e\tjÇÈ¦\u0019\u008d\u0016¦\u0086Aen&'n\u0081\u0001\u0082':!\u0001\u008d"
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
                     case 0 -> 100;
                     case 1 -> 120;
                     case 2 -> 104;
                     case 3 -> 19;
                     case 4 -> 40;
                     case 5 -> 29;
                     default -> 59;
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
                     b = new String[29];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[29];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "ªs\u001fÎ\"k\\¯»7\u0004^k+\u009f£¿GR>8¿P\u0014\u009b2\"û@(\u000e\u008a\u0004ÉÎ mb½";
                  var4 = "ªs\u001fÎ\"k\\¯»7\u0004^k+\u009f£¿GR>8¿P\u0014\u009b2\"û@(\u000e\u008a\u0004ÉÎ mb½".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
