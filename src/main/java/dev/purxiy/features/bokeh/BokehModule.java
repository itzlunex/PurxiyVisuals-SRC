package dev.purxiy.features.bokeh;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;

public final class BokehModule extends FeatureModule {
   public static final String d;
   public static final String G;
   public static final String M;
   public final ModeSetting T;
   public final dev.purxiy.core.setting.NumberSetting E;
   public final BooleanSetting D;
   public final dev.purxiy.core.setting.NumberSetting y;
   public final dev.purxiy.core.setting.NumberSetting L;
   public final ModeSetting t;
   public final dev.purxiy.core.setting.NumberSetting K;
   public final dev.purxiy.core.setting.NumberSetting h;
   public final dev.purxiy.core.setting.NumberSetting b;
   public final BooleanSetting Q;
   private static final String[] a;
   private static final String[] c;

   public BokehModule() {
      super("bokeh", "Bokeh", "Sharp where you look, creamy light behind", "aperture");
      long var1 = 115933513714189L;
      long var3 = var1 ^ 74225161180975L;
      long var5 = var1 ^ 50384750015294L;
      long var7 = var1 ^ 17819871365950L;
      long var9 = var1 ^ 72314555514643L;
      FeatureModule var11 = this.section("Focus");
      String[] var108 = new String[3];
      var108[0] = "Auto";
      var108[1] = "Distance";
      var108[2] = "Tilt-shift";
      this.T = var11.mode("focus", "Focus", "What the lens keeps sharp", "Auto", var108);
      this.E = this.number("speed", "Focus speed", "How quickly the focus follows your look", 1.0, 0.25, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.D = this.bool("near", "Near blur", "What is closer than the focus melts away too", true);
      this.y = this.number("distance", "Distance", "Everything nearer than this stays sharp", 24.0, 4.0, 96.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.L = this.number("band", "Sharp band", "How much of the picture stays sharp", 0.26, 0.06, 0.6, 0.02, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      FeatureModule var12 = this.section("Lens");
      this.t = var12.mode("shape", "Bokeh", "The shape lights take when they blur", BokehMode.O.V, BokehMode.names());
      this.K = this.number("blur", "Blur", "How soft the out-of-focus world becomes", 0.5, 0.1, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.h = this.number("highlights", "Highlights", "How brightly lights bloom into discs", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.b = this.number("fringe", "Fringe", "A soft lilac edge around every disc", 0.45, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.Q = this.bool("swirl", "Swirl", "Discs near the edges turn, like an old lens", false);
      this.E.visibleWhen(() -> this.T.is(a(729535620 + (char)-24373, -729535620 + -31323, (int)var9)));
      this.D.visibleWhen(() -> this.T.is(a(587324670 + (char)-23444, 587455740 - (char)-4124, (int)var7)));
      this.y.visibleWhen(() -> this.T.is(a(-1002030150 + -((char)-8602), -1002030150 + -((char)-17042), (int)var3)));
      this.L.visibleWhen(() -> this.T.is(a(1027064520 + (char)-2426, 1027195590 - (char)-8614, (int)var5)));
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      String[] var10002 = new String[13];
      var10002[0] = "shaders/core/bokeh.fsh";
      var10002[1] = "shaders/core/bokeh.vsh";
      var10002[2] = "shaders/core/bokeh_gather.fsh";
      var10002[3] = "shaders/core/bokeh_prep.fsh";
      var10002[4] = "shaders/core/bokeh_preview.fsh";
      var10002[5] = "shaders/core/bokeh_spots.fsh";
      var10002[6] = "shaders/core/bokeh_sprites.fsh";
      var10002[7] = "shaders/core/bokeh_sprites.vsh";
      var10002[8] = "shaders/core/bokeh_tiles.fsh";
      var10002[9] = "shaders/include/bokeh.glsl";
      var10002[10] = "shaders/include/bokeh_shape.glsl";
      var10002[11] = "shaders/include/theme.glsl";
      var10002[12] = "shaders/include/tint.glsl";
      var1.own(MixinSHA256.install(var1, List.of(var10002)));
      var1.own(RenderBridge.acquire(this.id()));
      BokehMirrorCapture.install(this, var1);
      var1.own(BokehMirrorCapture::uninstall);
      var1.own(BokehPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(90, (var0, var1x, var2x, var3) -> BokehMirrorCapture.beginFrame(var0, var1x, var2x)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(90, BokehMirrorCapture::render));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new BokehHelper_K(this);
   }
   static {
      long var0 = 84108085350524L;
      String[] var7 = new String[64];
      int var5 = 0;
      String var4 = "_?JJ3ÓDº\u0086t\u000b9ÜÙññÖ\u0092:'OÔ\nL\u009c¼\"Æ[\u009cóa{\t`µù\u0090ä_\u0016\u0004\\\u0004\u009bý}\u0096\u00055UXÀÁ\u0004-\u001etå\u0005\u0098AERp\u001e&O«uë'\u0005CÓÞ\u009a\u008aS8{O\u009b\u001aSFl\u0013\u00979N\u0018=º\u008b\u0098$\u00adÞ\u001d\u0003¯?KFL\u0085±K£\u0087?ë.\u00896³,ä6Ã§Å\u000e\u00ad9'(\u0090\u0087Ii\u000e\b|Q´»\u009d-ù¯\u001a\u0005âÏÀg\u0091\u0094\u0095ë\u0005ÇÙ\u0091|8E©\u0097\u001céíg\u001ex¦4\u0004\u008a*_l\u0016/:\u008aÛÏò\u0081ùC\u0089\u0088`\u0011e3ä\u0092o\u0003ý:É\n\u007fgNA³²T\u0096\u0084ñ'ºlr²\u0010\u0014ö\u008eü¡}C\u009eæø\u0094£D\u000blßÂ\u008d\u0000êXÀ_]_Ü=\u000eDølY\u0010_#Lø\u0080ÉÝÜó¹>©\u007f\u0001\u0091\u0088Æ²F`ÖI:Ô¦6Êý\u0018Ñ}\u0087 _ïc\u0018\u0005·Ò\u009dÜ¨\u0006©ïå2)\u0093 ä¹ó«àüd8õ°\u0004oéª7\u009f^Ë8\u008d«\u0093n½,\u0014¾\u0010Í\u0088R\u0001\n$>ÏMr¦\u0090%_\u009e\n\u0098±\u0002\u0087\u0011ïfe>©#©p\u00101@di\u008b\u000fh>\u0019\n\u00adjýçoWÎRåù³\u0018\u0090lS\u0007\u0011\u009dóyzÐ\u001d0¡i¨³\u009c\u000e4²0¶WÖ\u0083Ë8\u008dô\u0091\u008f%º\u008cÛ\u001b**\u001f3\u001cîj²ÑÈ³aÑ_\u008c\u000bÀaq=fS?JåV\u009eæR¦\u0087_ð\u0005.Þ\u001f±)\u0019@bÇÀ#\u0085ê\u009b\u0015Å~\u0081fq\u000eb±h:@ëð\f\u001a!,¦\u0096\u001b^¸K\u0082¹#l\u0099©Ç\u0098¥VëÌÀç\r\u00043ÖT'PÑÂÌ;E}\u0006ÿ®\u008e\u0095`är|±\u0017\u001e\u0088i~±Q¿RP9¼ÇÆø±\u000e~5<\u0086\u0082Ö\u008bÀ*¤z`æ \u0001\u0005\u0084uâÔ\u0084\u0005~\u0092\u008c$\u000f)cb'Æo×&\u00025D\u0097\"QÍ½\u0016\u0013\u0014Zx'\u009d#ö\u00935ÅPì=Ã¼â{ÛC7=Û\u001aH'3\u008cC®4\u008d?ó`ãÝUíÎX\"îL\u00855¾õ\u0013Z\u0083\u0006\tI~Ê\u0084\u0005¬ò\u001aL,}«\u001cMVÆVFC°ÏeOL¸\u0089~ \u0087ð\u0003>eÁj?¯®8^\u0007\u0019\tÖNFWA\u0092\u008f+Fß±\u0092qXä¥¢\u0096w\u009dÇ9\u00137\b}Ì\u00034ª\u0001¹R\u0005=$Õþb\u0004Õ½é\u0003\b\u001fÌO4#\u0001\u0088R\u0016¢d;\u0010ù\u008bGÖ\u009bl\u0093Ürò_\u0016\u001f1²&\f \né\u0081\u009c\u009dé)\u001fåí\u009f\u0004Ô\u0012\"e\b\u0019v«c¿ë\u001b\u000f\u0004úW\u0017ä\u0004&®¨Û\u0005¯M\u000bÃ«\u0005»f\u0018D\u009d+7\u0089J\u008b\u0091M\u0083\\¿#\u0007\u009a¿\u000e\u0006`\u0093?I\f\u0002\\\u001c\u0010«¤å\u0093Eõ\u009a\u0005Mù\u0006G\u0085\u001dì\u0091Ï\u007f÷\u0004\u001b³m_\u0007àÝGgÜ\u0016%\u0006?\u008c\u0013^÷\u001e\u001bý\u001cÐ\u001f\u0084jèênë-,¥ì¥Õ@I(/\u0001Ja½©\u0099ä'?é|j\u0089\u0016Íå¿\u008céÂoXâ.\u0001±Þi\u0082\u00920\u0096×÷ÿX%VËÔñÿ\u0092\u0007#äÄ\u001aèar°Ð\u009fbT5=\u001cÞê\u009cWYR\u0013¹\u0096\u009b\u0081|¤ê¯$D`\u00ad3ø#\u009a\u008br\u009dÚ\u0086\u0089(È\u008e&³d¿1\u000bjü?\u008b]ù/þ,¤~\u001c*Y\u001e³^\u0019W½cÏË\u008aÏ±¨6|×Ç\u000e\u000bág8C@ÛHþýâ\u0093\u0093";
      int var6 = "_?JJ3ÓDº\u0086t\u000b9ÜÙññÖ\u0092:'OÔ\nL\u009c¼\"Æ[\u009cóa{\t`µù\u0090ä_\u0016\u0004\\\u0004\u009bý}\u0096\u00055UXÀÁ\u0004-\u001etå\u0005\u0098AERp\u001e&O«uë'\u0005CÓÞ\u009a\u008aS8{O\u009b\u001aSFl\u0013\u00979N\u0018=º\u008b\u0098$\u00adÞ\u001d\u0003¯?KFL\u0085±K£\u0087?ë.\u00896³,ä6Ã§Å\u000e\u00ad9'(\u0090\u0087Ii\u000e\b|Q´»\u009d-ù¯\u001a\u0005âÏÀg\u0091\u0094\u0095ë\u0005ÇÙ\u0091|8E©\u0097\u001céíg\u001ex¦4\u0004\u008a*_l\u0016/:\u008aÛÏò\u0081ùC\u0089\u0088`\u0011e3ä\u0092o\u0003ý:É\n\u007fgNA³²T\u0096\u0084ñ'ºlr²\u0010\u0014ö\u008eü¡}C\u009eæø\u0094£D\u000blßÂ\u008d\u0000êXÀ_]_Ü=\u000eDølY\u0010_#Lø\u0080ÉÝÜó¹>©\u007f\u0001\u0091\u0088Æ²F`ÖI:Ô¦6Êý\u0018Ñ}\u0087 _ïc\u0018\u0005·Ò\u009dÜ¨\u0006©ïå2)\u0093 ä¹ó«àüd8õ°\u0004oéª7\u009f^Ë8\u008d«\u0093n½,\u0014¾\u0010Í\u0088R\u0001\n$>ÏMr¦\u0090%_\u009e\n\u0098±\u0002\u0087\u0011ïfe>©#©p\u00101@di\u008b\u000fh>\u0019\n\u00adjýçoWÎRåù³\u0018\u0090lS\u0007\u0011\u009dóyzÐ\u001d0¡i¨³\u009c\u000e4²0¶WÖ\u0083Ë8\u008dô\u0091\u008f%º\u008cÛ\u001b**\u001f3\u001cîj²ÑÈ³aÑ_\u008c\u000bÀaq=fS?JåV\u009eæR¦\u0087_ð\u0005.Þ\u001f±)\u0019@bÇÀ#\u0085ê\u009b\u0015Å~\u0081fq\u000eb±h:@ëð\f\u001a!,¦\u0096\u001b^¸K\u0082¹#l\u0099©Ç\u0098¥VëÌÀç\r\u00043ÖT'PÑÂÌ;E}\u0006ÿ®\u008e\u0095`är|±\u0017\u001e\u0088i~±Q¿RP9¼ÇÆø±\u000e~5<\u0086\u0082Ö\u008bÀ*¤z`æ \u0001\u0005\u0084uâÔ\u0084\u0005~\u0092\u008c$\u000f)cb'Æo×&\u00025D\u0097\"QÍ½\u0016\u0013\u0014Zx'\u009d#ö\u00935ÅPì=Ã¼â{ÛC7=Û\u001aH'3\u008cC®4\u008d?ó`ãÝUíÎX\"îL\u00855¾õ\u0013Z\u0083\u0006\tI~Ê\u0084\u0005¬ò\u001aL,}«\u001cMVÆVFC°ÏeOL¸\u0089~ \u0087ð\u0003>eÁj?¯®8^\u0007\u0019\tÖNFWA\u0092\u008f+Fß±\u0092qXä¥¢\u0096w\u009dÇ9\u00137\b}Ì\u00034ª\u0001¹R\u0005=$Õþb\u0004Õ½é\u0003\b\u001fÌO4#\u0001\u0088R\u0016¢d;\u0010ù\u008bGÖ\u009bl\u0093Ürò_\u0016\u001f1²&\f \né\u0081\u009c\u009dé)\u001fåí\u009f\u0004Ô\u0012\"e\b\u0019v«c¿ë\u001b\u000f\u0004úW\u0017ä\u0004&®¨Û\u0005¯M\u000bÃ«\u0005»f\u0018D\u009d+7\u0089J\u008b\u0091M\u0083\\¿#\u0007\u009a¿\u000e\u0006`\u0093?I\f\u0002\\\u001c\u0010«¤å\u0093Eõ\u009a\u0005Mù\u0006G\u0085\u001dì\u0091Ï\u007f÷\u0004\u001b³m_\u0007àÝGgÜ\u0016%\u0006?\u008c\u0013^÷\u001e\u001bý\u001cÐ\u001f\u0084jèênë-,¥ì¥Õ@I(/\u0001Ja½©\u0099ä'?é|j\u0089\u0016Íå¿\u008céÂoXâ.\u0001±Þi\u0082\u00920\u0096×÷ÿX%VËÔñÿ\u0092\u0007#äÄ\u001aèar°Ð\u009fbT5=\u001cÞê\u009cWYR\u0013¹\u0096\u009b\u0081|¤ê¯$D`\u00ad3ø#\u009a\u008br\u009dÚ\u0086\u0089(È\u008e&³d¿1\u000bjü?\u008b]ù/þ,¤~\u001c*Y\u001e³^\u0019W½cÏË\u008aÏ±¨6|×Ç\u000e\u000bág8C@ÛHþýâ\u0093\u0093"
         .length();
      char var3 = '\n';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var28;
            label47: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var8 = 0;
               var28 = var16;
               int _vf_len_1 = var10003;
               char[] var39;
               int var10004;
               if (var10003 <= 1) {
                  var39 = var16;
                  var10004 = var8;
               } else {
                  var28 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var39 = var16;
                  var10004 = var8;
               }

               while (true) {
                  var39[var10004] = (char)(var39[var10004] ^ switch (var8 % 7) {
                     case 0 -> 50;
                     case 1 -> 37;
                     case 2 -> 85;
                     case 3 -> 57;
                     case 4 -> 28;
                     case 5 -> 52;
                     default -> 65;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var39 = var28;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var39 = var28;
                     var10004 = var8;
                  }
               }
            }

            String var46 = new String(var28).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var46;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     c = new String[64];
                     int var12 = 259199017;
                     var10001 = 259195114;
                     int var34 = (int)var0;
                     M = "Tilt-shift";
                     int var13 = 259199001;
                     var10001 = -259215496;
                     int var35 = (int)var0;
                     d = "Auto";
                     int var14 = 259198991;
                     var10001 = -259203445;
                     int var36 = (int)var0;
                     G = "Distance";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     a = var7;
                     c = new String[64];
                     M = "Tilt-shift";
                     d = "Auto";
                     G = "Distance";
                     break label52;
                  }
                  var7[var5++] = var46;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "×)\u009dS-\b£ÖØwÑiÖ_";
                  var6 = "×)\u009dS-\b£ÖØwÑiÖ_".length();
                  var3 = 5;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -16299) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 72;
            case 1 -> 205;
            case 2 -> 107;
            case 3 -> 118;
            case 4 -> 59;
            case 5 -> 117;
            case 6 -> 201;
            case 7 -> 98;
            case 8 -> 160;
            case 9 -> 57;
            case 10 -> 21;
            case 11 -> 63;
            case 12 -> 146;
            case 13 -> 196;
            case 14 -> 243;
            case 15 -> 48;
            case 16 -> 34;
            case 17 -> 145;
            case 18 -> 131;
            case 19 -> 66;
            case 20 -> 232;
            case 21 -> 174;
            case 22 -> 124;
            case 23 -> 42;
            case 24 -> 6;
            case 25 -> 162;
            case 26 -> 129;
            case 27 -> 18;
            case 28 -> 115;
            case 29 -> 40;
            case 30 -> 252;
            case 31 -> 102;
            case 32 -> 153;
            case 33 -> 28;
            case 34 -> 241;
            case 35 -> 224;
            case 36 -> 62;
            case 37 -> 45;
            case 38 -> 176;
            case 39 -> 190;
            case 40 -> 182;
            case 41 -> 156;
            case 42 -> 154;
            case 43 -> 92;
            case 44 -> 152;
            case 45 -> 142;
            case 46 -> 204;
            case 47 -> 0;
            case 48 -> 250;
            case 49 -> 55;
            case 50 -> 249;
            case 51 -> 186;
            case 52 -> 135;
            case 53 -> 179;
            case 54 -> 88;
            case 55 -> 185;
            case 56 -> 13;
            case 57 -> 181;
            case 58 -> 24;
            case 59 -> 164;
            case 60 -> 203;
            case 61 -> 200;
            case 62 -> 253;
            case 63 -> 123;
            case 64 -> 178;
            case 65 -> 225;
            case 66 -> 189;
            case 67 -> 37;
            case 68 -> 210;
            case 69 -> 89;
            case 70 -> 101;
            case 71 -> 175;
            case 72 -> 166;
            case 73 -> 80;
            case 74 -> 187;
            case 75 -> 1;
            case 76 -> 105;
            case 77 -> 17;
            case 78 -> 109;
            case 79 -> 99;
            case 80 -> 235;
            case 81 -> 103;
            case 82 -> 11;
            case 83 -> 139;
            case 84 -> 8;
            case 85 -> 75;
            case 86 -> 223;
            case 87 -> 104;
            case 88 -> 91;
            case 89 -> 163;
            case 90 -> 199;
            case 91 -> 219;
            case 92 -> 70;
            case 93 -> 209;
            case 94 -> 94;
            case 95 -> 3;
            case 96 -> 220;
            case 97 -> 184;
            case 98 -> 151;
            case 99 -> 157;
            case 100 -> 79;
            case 101 -> 7;
            case 102 -> 172;
            case 103 -> 191;
            case 104 -> 41;
            case 105 -> 10;
            case 106 -> 127;
            case 107 -> 110;
            case 108 -> 215;
            case 109 -> 93;
            case 110 -> 221;
            case 111 -> 155;
            case 112 -> 97;
            case 113 -> 227;
            case 114 -> 254;
            case 115 -> 53;
            case 116 -> 171;
            case 117 -> 168;
            case 118 -> 69;
            case 119 -> 23;
            case 120 -> 234;
            case 121 -> 64;
            case 122 -> 46;
            case 123 -> 113;
            case 124 -> 246;
            case 125 -> 16;
            case 126 -> 230;
            case 127 -> 134;
            case 128 -> 207;
            case 129 -> 255;
            case 130 -> 242;
            case 131 -> 214;
            case 132 -> 5;
            case 133 -> 251;
            case 134 -> 169;
            case 135 -> 43;
            case 136 -> 44;
            case 137 -> 202;
            case 138 -> 22;
            case 139 -> 47;
            case 140 -> 136;
            case 141 -> 197;
            case 142 -> 248;
            case 143 -> 36;
            case 144 -> 54;
            case 145 -> 237;
            case 146 -> 143;
            case 147 -> 229;
            case 148 -> 122;
            case 149 -> 106;
            case 150 -> 126;
            case 151 -> 167;
            case 152 -> 84;
            case 153 -> 108;
            case 154 -> 245;
            case 155 -> 161;
            case 156 -> 77;
            case 157 -> 73;
            case 158 -> 233;
            case 159 -> 35;
            case 160 -> 76;
            case 161 -> 158;
            case 162 -> 39;
            case 163 -> 67;
            case 164 -> 238;
            case 165 -> 247;
            case 166 -> 206;
            case 167 -> 125;
            case 168 -> 52;
            case 169 -> 87;
            case 170 -> 65;
            case 171 -> 228;
            case 172 -> 100;
            case 173 -> 61;
            case 174 -> 140;
            case 175 -> 177;
            case 176 -> 183;
            case 177 -> 211;
            case 178 -> 159;
            case 179 -> 195;
            case 180 -> 81;
            case 181 -> 56;
            case 182 -> 15;
            case 183 -> 111;
            case 184 -> 50;
            case 185 -> 239;
            case 186 -> 192;
            case 187 -> 193;
            case 188 -> 212;
            case 189 -> 119;
            case 190 -> 4;
            case 191 -> 30;
            case 192 -> 240;
            case 193 -> 2;
            case 194 -> 132;
            case 195 -> 121;
            case 196 -> 68;
            case 197 -> 198;
            case 198 -> 29;
            case 199 -> 51;
            case 200 -> 58;
            case 201 -> 148;
            case 202 -> 95;
            case 203 -> 149;
            case 204 -> 231;
            case 205 -> 19;
            case 206 -> 116;
            case 207 -> 90;
            case 208 -> 147;
            case 209 -> 137;
            case 210 -> 27;
            case 211 -> 180;
            case 212 -> 173;
            case 213 -> 128;
            case 214 -> 216;
            case 215 -> 60;
            case 216 -> 82;
            case 217 -> 83;
            case 218 -> 170;
            case 219 -> 208;
            case 220 -> 165;
            case 221 -> 9;
            case 222 -> 120;
            case 223 -> 133;
            case 224 -> 141;
            case 225 -> 213;
            case 226 -> 38;
            case 227 -> 12;
            case 228 -> 150;
            case 229 -> 71;
            case 230 -> 130;
            case 231 -> 218;
            case 232 -> 32;
            case 233 -> 74;
            case 234 -> 86;
            case 235 -> 96;
            case 236 -> 26;
            case 237 -> 20;
            case 238 -> 236;
            case 239 -> 49;
            case 240 -> 33;
            case 241 -> 138;
            case 242 -> 31;
            case 243 -> 222;
            case 244 -> 85;
            case 245 -> 112;
            case 246 -> 226;
            case 247 -> 244;
            case 248 -> 25;
            case 249 -> 114;
            case 250 -> 78;
            case 251 -> 14;
            case 252 -> 194;
            case 253 -> 144;
            case 254 -> 217;
            default -> 188;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }
}
