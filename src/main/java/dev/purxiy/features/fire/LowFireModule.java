package dev.purxiy.features.fire;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y0;
import dev.purxiy.loader.fabric.bridge.MixinListener_YC;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_4597;
import net.minecraft.class_4587.class_4665;
import org.joml.Quaternionf;

public final class LowFireModule extends FeatureModule {
   public static final String H;
   public static final String f;
   public static final String S;
   public static final String L;
   public static final String P;
   public static final String T;
   public final ModeSetting E;
   public final ModeSetting R;
   public final dev.purxiy.core.setting.ColorSetting c;
   public final dev.purxiy.core.setting.NumberSetting g;
   public final dev.purxiy.core.setting.NumberSetting y;
   public final dev.purxiy.core.setting.NumberSetting I;
   public final dev.purxiy.core.setting.NumberSetting r;
   public final BooleanSetting B;
   public final BooleanSetting d;
   public final BooleanSetting V;
   public final ModeSetting W;
   public final BooleanSetting s;
   public final dev.purxiy.core.setting.NumberSetting G;
   public final BooleanSetting o;
   private static final String[] a;
   private static final String[] b;

   public LowFireModule() {
      super("low_fire", "Low Fire", "Low, soft flames in the Purxiy colours", "flame");
      long var1 = 121010751165227L;
      long var3 = var1 ^ 107294836178688L;
      long var5 = var1 ^ 61767797054320L;
      FeatureModule var7 = this.section("Look");
      String[] var146 = new String[3];
      var146[0] = "Flames";
      var146[1] = "Pixel";
      var146[2] = "Glow";
      this.E = var7.mode("style", "Style", "Soft flames, pixel fire, or only a glow", "Flames", var146);
      this.R = this.mode("palette", "Palette", "The colours of the fire", "Accent", dev.purxiy.features.fire.FireCustom.names()).renamed(dev.purxiy.features.fire.FireCustom.l);
      this.c = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.g = this.number("height", "Height", "How far up the screen the flames reach", 0.3, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.y = this.number("opacity", "Opacity", "How much of the world shows through them", 0.85, 0.2, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.I = this.number("speed", "Animation speed", "How fast the flames flicker and rise (0 = still)", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      FeatureModule var8 = this.section("Animations");
      this.r = var8.number("embers", "Embers", "Sparks that drift up from the flames", 1.0, 0.0, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.B = this.bool("haze", "Heat haze", "The air above the flames shimmers", true);
      this.d = this.bool("flare", "Flare", "The flames flare up each time the fire hurts you", true);
      this.V = this.bool("sway", "Sway", "They lean and trail as you move and turn", true);
      FeatureModule var9 = this.section("Situations");
      String[] var159 = new String[3];
      var159[0] = "Normal";
      var159[1] = "Calm";
      var159[2] = "Hide";
      this.W = var9.mode("resistance", "Fire Resistance", "While the fire cannot hurt you", "Calm", var159);
      FeatureModule var10 = this.section("In the world");
      this.s = var10.bool("ground", "Ground fire", "Fire on the ground burns low, in the palette", true);
      this.G = this.number("ground_height", "Ground height", "How high fire on the ground burns", 0.3, 0.15, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.o = this.bool("world", "Burning mobs", "Players and mobs burn in the palette too", true);
      this.c.visibleWhen(() -> this.R.is(a(-1833669300 + -((char)-19370), 1833669300 + (char)-16351, (int)var5)));
      this.B.visibleWhen(() -> {
         boolean var3x = false;
         return !this.E.is(a(2075231310 - 26538, -2075231310 - -5844, (int)var3));
      });
      this.G.visibleWhen(this.s::enabled);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 4593664443509L;
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/fire.fsh", "shaders/core/fire.vsh", "shaders/include/fire.glsl")));
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.fire.FireDrawFailures.install(this, var1);
      var1.own(FireDrawFailures::uninstall);
      var1.own(MixinListener_YC.install(new MixinListener_YC.b() {
         @Override
         public boolean replacesOverlay() {
            return dev.purxiy.features.fire.FireDrawFailures.replacesOverlay();
         }

         @Override
         public float vanillaDrop() {
            return dev.purxiy.features.fire.FireDrawFailures.vanillaDrop();
         }

         @Override
         public void render(boolean var1) {
            dev.purxiy.features.fire.FireDrawFailures.render(var1);
         }

         @Override
         public boolean renderEntityFlame(class_4665 var1, class_4597 var2, class_10017 var3, Quaternionf var4) {
            return dev.purxiy.features.fire.FireDrawFailures.renderEntityFlame(var1, var2, var3, var4);
         }
      }));
      var1.own(MixinListener_Y0.install(FireDrawFailures2::active));
   }
   static {
      long var0 = 36958149062554L;
      String[] var7 = new String[70];
      int var5 = 0;
      String var4 = "Ü»yG\u0006Ô\u009c=Æ¡\u0019!Dr{ÒéeS\u0002@Nó¿ë>\nü\u0096\u0003SZð\rAZ\u0018\u000b=DeÖA±¼\u0005·\u0095\u009cJ¦\rø×\u0097j0\u0080ÔZ¬\u000fâãÑ'> Ð+¾\u008bÎp\"n.\u0006\u008aHÖx³Í±L*\u009b\u0013+R\u008dnBTu,\u00adjð\u0018þ<sÈ\u0004y·B\u000e\u0006ÛÆÆî«\u0003(¦ò§\u001fòµµ`½\u000eGl\u001f\u0097\u008bt7(\u0099+×³GtUw\u0094 \u001dÊ®\u0092Óµ\u0096ã\u007f\u0089}\u008a\u0004CÛg\u0082\u000b5\u001a.Ó\u0007·2²|Æw\b¬êKY¸\u0084\u009e{\u000fÊ«\u0011b)\u008aP\u000eW+ã\u001fv©©\u0004 Î\u009c\u0096\u0006\u00132\u00021B«\u0004Þ±\u008cÇ\b¿æ\r§PË§\u0092(\u0017]\u0011nå\u0085¬úEz³+-·ó×\u00advºØ\u0086\u0086ÊüË\u0092©µ´w9¯¡ÍLðb\u0007\u001d{\u0004V\u0010BM\u001e\u009c<\u000fWîY1\u00adÎ¸¯t_þ=\u0002ªøX¡\u008d\\T\u0092DÓæ¨]A\u0007\u0019óy\u008f\u0094>\\,æ\u0011hÚ?\u008fü\u0099?7¡\u008dè¶3èÂ{õ\u0097¾d\u0015\u008bø.&\u0002 \u008e\u009cBÙí&èöìB¡\u0012ð5ö\u0015\u0096UærÚ¦°\r\u001fLG@\u0089öXqbåÝV:\u0004\u0081P¸E\u0007±ðHï²2\u0098\n4,\u0083mÅpÍQä\u0093*IëÚáÎ\u000fÇ\u0096²\u000fÍm\u0015°÷$\u000f\u0018ÝY\u007f\\\u0007\u0019\u0099Z%c/\u0081\r£®Úm\u001f\u008cn\u0019Aø)\u0006«ªÒ\u0000\\Á\u0005\u0088Ü:¯ú\tüs÷\n½¡£á+\u0019í\u001e\u0089\u001b7\u008b\r¨¢ùªÞ]\u000fßQ\u001cPuYíOMYý\u000f\u0002Ïô\u0001¬É\u0085\u0098g5\u0005ôFáÄ\u0004¾DÇ±\n9\u0088 hDO¥·íx\u0005\u008euÙá&\u0005d±æÎé\u00064$Ä7×)\u0006Ü;\\\u001bù«\u0005þ\u0080\\Z\u008d\u0006R¥æ$\u001eI\u0015çJÈ\u0091\u001fÚ\b\u0082\b½¥~Õ1Ó\u0089\u0013úãµï(ñJ@2Òe¨ÕMø2\u0093êo\bß÷i;±n=!£\u008fHráí\u0007}3Èñû_\u0019ïeÛ\rß\u009dW#(©¨\u007f³«\u0001w\u00ad\u0017;Å\u0094$\u0016½ð\u0090ýªÎgÙÿSVn\u008c¦LÈ\u009bO\u0007\u0092\u0000ùÄ5\u0091Ê\u0005W(iP+\u0006\u001dÔ¬®/W!\u0000\u008c~ê\u0010bQªö\u001eJ5\u001aë/@\u000f\u0006\u0083-dÁ\u00ad\u0094%PiØm=¹ËV\u0006ÕKª\u001f\t\u0006&xSq\u0011ÿ\u0015v\u0005ð¼<³¹¸¸Ú\u0018íG\u0096\u001eñc:*,\u0098\u009c\u0012h\"g\u0083ñ`©ÑX$\u00adô¥K¼Tà)'ö,\u009di´f»´$7¢L\u0086¨]\u009d'uùû\r\u00980öø§f\u0004²rY·\u0005Ó\u0010Ù5M\u0006/y\u0006S²¢\u0004wîÚä\u0007\u009b9üã\u0095uÞ\u0005@\u0093$=\u0099\u0006Ï(½rµÃ\u0004lÆà \fb4D\u0088êüIë\u0015Þ\u0095\u00ad\få@\u008cdê3//tæõ\u0003\u0005¡ó\u0004¼\u0003\u0004\u0004\u008c\u008fh\u0006\u0005\u0014\u0007×æ;0Æ6+Zäq\u0006h\u009föÃ\u008bBë\u0011\"v!´\u00adÜ:F*>zø\u0089ô¦kAÜ\u001fed\u0003å¥3\u0097 \u0097<`:i\u00160\u0080Lnò\u001ci\u000bÞ+\u001dð\u0012)¼§+0\u0094\u009b\tY£\u009f¾\u0005\u0093¦ÊCd\tÖ\u0095å¬WßC6K¿<Ô ¦[ÒÑ&ÁsÂ\u0019Ï\u008bãÀýÚú=æz>\u008bfÜ¨\u008d\u00937\u009aë\u0013\u00028²\u0098/?\t\u00820ìX\u001aë\u0006\u008bDÌ¾ê\t";
      int var6 = "Ü»yG\u0006Ô\u009c=Æ¡\u0019!Dr{ÒéeS\u0002@Nó¿ë>\nü\u0096\u0003SZð\rAZ\u0018\u000b=DeÖA±¼\u0005·\u0095\u009cJ¦\rø×\u0097j0\u0080ÔZ¬\u000fâãÑ'> Ð+¾\u008bÎp\"n.\u0006\u008aHÖx³Í±L*\u009b\u0013+R\u008dnBTu,\u00adjð\u0018þ<sÈ\u0004y·B\u000e\u0006ÛÆÆî«\u0003(¦ò§\u001fòµµ`½\u000eGl\u001f\u0097\u008bt7(\u0099+×³GtUw\u0094 \u001dÊ®\u0092Óµ\u0096ã\u007f\u0089}\u008a\u0004CÛg\u0082\u000b5\u001a.Ó\u0007·2²|Æw\b¬êKY¸\u0084\u009e{\u000fÊ«\u0011b)\u008aP\u000eW+ã\u001fv©©\u0004 Î\u009c\u0096\u0006\u00132\u00021B«\u0004Þ±\u008cÇ\b¿æ\r§PË§\u0092(\u0017]\u0011nå\u0085¬úEz³+-·ó×\u00advºØ\u0086\u0086ÊüË\u0092©µ´w9¯¡ÍLðb\u0007\u001d{\u0004V\u0010BM\u001e\u009c<\u000fWîY1\u00adÎ¸¯t_þ=\u0002ªøX¡\u008d\\T\u0092DÓæ¨]A\u0007\u0019óy\u008f\u0094>\\,æ\u0011hÚ?\u008fü\u0099?7¡\u008dè¶3èÂ{õ\u0097¾d\u0015\u008bø.&\u0002 \u008e\u009cBÙí&èöìB¡\u0012ð5ö\u0015\u0096UærÚ¦°\r\u001fLG@\u0089öXqbåÝV:\u0004\u0081P¸E\u0007±ðHï²2\u0098\n4,\u0083mÅpÍQä\u0093*IëÚáÎ\u000fÇ\u0096²\u000fÍm\u0015°÷$\u000f\u0018ÝY\u007f\\\u0007\u0019\u0099Z%c/\u0081\r£®Úm\u001f\u008cn\u0019Aø)\u0006«ªÒ\u0000\\Á\u0005\u0088Ü:¯ú\tüs÷\n½¡£á+\u0019í\u001e\u0089\u001b7\u008b\r¨¢ùªÞ]\u000fßQ\u001cPuYíOMYý\u000f\u0002Ïô\u0001¬É\u0085\u0098g5\u0005ôFáÄ\u0004¾DÇ±\n9\u0088 hDO¥·íx\u0005\u008euÙá&\u0005d±æÎé\u00064$Ä7×)\u0006Ü;\\\u001bù«\u0005þ\u0080\\Z\u008d\u0006R¥æ$\u001eI\u0015çJÈ\u0091\u001fÚ\b\u0082\b½¥~Õ1Ó\u0089\u0013úãµï(ñJ@2Òe¨ÕMø2\u0093êo\bß÷i;±n=!£\u008fHráí\u0007}3Èñû_\u0019ïeÛ\rß\u009dW#(©¨\u007f³«\u0001w\u00ad\u0017;Å\u0094$\u0016½ð\u0090ýªÎgÙÿSVn\u008c¦LÈ\u009bO\u0007\u0092\u0000ùÄ5\u0091Ê\u0005W(iP+\u0006\u001dÔ¬®/W!\u0000\u008c~ê\u0010bQªö\u001eJ5\u001aë/@\u000f\u0006\u0083-dÁ\u00ad\u0094%PiØm=¹ËV\u0006ÕKª\u001f\t\u0006&xSq\u0011ÿ\u0015v\u0005ð¼<³¹¸¸Ú\u0018íG\u0096\u001eñc:*,\u0098\u009c\u0012h\"g\u0083ñ`©ÑX$\u00adô¥K¼Tà)'ö,\u009di´f»´$7¢L\u0086¨]\u009d'uùû\r\u00980öø§f\u0004²rY·\u0005Ó\u0010Ù5M\u0006/y\u0006S²¢\u0004wîÚä\u0007\u009b9üã\u0095uÞ\u0005@\u0093$=\u0099\u0006Ï(½rµÃ\u0004lÆà \fb4D\u0088êüIë\u0015Þ\u0095\u00ad\få@\u008cdê3//tæõ\u0003\u0005¡ó\u0004¼\u0003\u0004\u0004\u008c\u008fh\u0006\u0005\u0014\u0007×æ;0Æ6+Zäq\u0006h\u009föÃ\u008bBë\u0011\"v!´\u00adÜ:F*>zø\u0089ô¦kAÜ\u001fed\u0003å¥3\u0097 \u0097<`:i\u00160\u0080Lnò\u001ci\u000bÞ+\u001dð\u0012)¼§+0\u0094\u009b\tY£\u009f¾\u0005\u0093¦ÊCd\tÖ\u0095å¬WßC6K¿<Ô ¦[ÒÑ&ÁsÂ\u0019Ï\u008bãÀýÚú=æz>\u008bfÜ¨\u008d\u00937\u009aë\u0013\u00028²\u0098/?\t\u00820ìX\u001aë\u0006\u008bDÌ¾ê\t"
         .length();
      char var3 = 4;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label47: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var8 = 0;
               var34 = var19;
               int _vf_len_1 = var10003;
               char[] var48;
               int var10004;
               if (var10003 <= 1) {
                  var48 = var19;
                  var10004 = var8;
               } else {
                  var34 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var48 = var19;
                  var10004 = var8;
               }

               while (true) {
                  var48[var10004] = (char)(var48[var10004] ^ switch (var8 % 7) {
                     case 0 -> 73;
                     case 1 -> 85;
                     case 2 -> 97;
                     case 3 -> 115;
                     case 4 -> 2;
                     case 5 -> 28;
                     default -> 17;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var48 = var34;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var48 = var34;
                     var10004 = var8;
                  }
               }
            }

            String var55 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var55;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[70];
                     int var12 = 44523300;
                     var10001 = 44512787;
                     int var40 = (int)var0;
                     f = "Pixel";
                     int var13 = 44523278;
                     var10001 = -44516619;
                     int var41 = (int)var0;
                     P = "Calm";
                     int var14 = 44523325;
                     var10001 = -44514694;
                     int var42 = (int)var0;
                     T = "Hide";
                     int var15 = 44523292;
                     var10001 = -44511253;
                     int var43 = (int)var0;
                     H = "Flames";
                     int var16 = 44523332;
                     var10001 = 44531269;
                     int var44 = (int)var0;
                     L = "Normal";
                     int var17 = 44523280;
                     var10001 = -44510914;
                     int var45 = (int)var0;
                     S = "Glow";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var55;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "C\u0014 \u0095\u000ft\u0094ÑÏ\u0083\u00057£A>.";
                  var6 = "C\u0014 \u0095\u000ft\u0094ÑÏ\u0083\u00057£A>.".length();
                  var3 = '\n';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -3939) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 252;
            case 1 -> 45;
            case 2 -> 140;
            case 3 -> 95;
            case 4 -> 71;
            case 5 -> 109;
            case 6 -> 186;
            case 7 -> 77;
            case 8 -> 67;
            case 9 -> 150;
            case 10 -> 38;
            case 11 -> 93;
            case 12 -> 156;
            case 13 -> 127;
            case 14 -> 65;
            case 15 -> 46;
            case 16 -> 188;
            case 17 -> 47;
            case 18 -> 204;
            case 19 -> 64;
            case 20 -> 129;
            case 21 -> 17;
            case 22 -> 246;
            case 23 -> 182;
            case 24 -> 158;
            case 25 -> 162;
            case 26 -> 78;
            case 27 -> 167;
            case 28 -> 113;
            case 29 -> 207;
            case 30 -> 218;
            case 31 -> 85;
            case 32 -> 9;
            case 33 -> 43;
            case 34 -> 31;
            case 35 -> 107;
            case 36 -> 3;
            case 37 -> 115;
            case 38 -> 41;
            case 39 -> 166;
            case 40 -> 42;
            case 41 -> 86;
            case 42 -> 192;
            case 43 -> 0;
            case 44 -> 141;
            case 45 -> 12;
            case 46 -> 5;
            case 47 -> 147;
            case 48 -> 148;
            case 49 -> 179;
            case 50 -> 73;
            case 51 -> 91;
            case 52 -> 153;
            case 53 -> 29;
            case 54 -> 247;
            case 55 -> 63;
            case 56 -> 173;
            case 57 -> 209;
            case 58 -> 13;
            case 59 -> 84;
            case 60 -> 152;
            case 61 -> 20;
            case 62 -> 206;
            case 63 -> 30;
            case 64 -> 231;
            case 65 -> 226;
            case 66 -> 33;
            case 67 -> 157;
            case 68 -> 181;
            case 69 -> 238;
            case 70 -> 59;
            case 71 -> 155;
            case 72 -> 48;
            case 73 -> 100;
            case 74 -> 234;
            case 75 -> 190;
            case 76 -> 253;
            case 77 -> 125;
            case 78 -> 191;
            case 79 -> 183;
            case 80 -> 176;
            case 81 -> 211;
            case 82 -> 88;
            case 83 -> 11;
            case 84 -> 54;
            case 85 -> 89;
            case 86 -> 102;
            case 87 -> 222;
            case 88 -> 236;
            case 89 -> 27;
            case 90 -> 213;
            case 91 -> 184;
            case 92 -> 200;
            case 93 -> 61;
            case 94 -> 25;
            case 95 -> 19;
            case 96 -> 96;
            case 97 -> 172;
            case 98 -> 248;
            case 99 -> 117;
            case 100 -> 120;
            case 101 -> 58;
            case 102 -> 170;
            case 103 -> 185;
            case 104 -> 146;
            case 105 -> 76;
            case 106 -> 243;
            case 107 -> 35;
            case 108 -> 254;
            case 109 -> 194;
            case 110 -> 151;
            case 111 -> 193;
            case 112 -> 112;
            case 113 -> 134;
            case 114 -> 121;
            case 115 -> 16;
            case 116 -> 154;
            case 117 -> 122;
            case 118 -> 111;
            case 119 -> 245;
            case 120 -> 197;
            case 121 -> 244;
            case 122 -> 34;
            case 123 -> 223;
            case 124 -> 249;
            case 125 -> 74;
            case 126 -> 118;
            case 127 -> 161;
            case 128 -> 37;
            case 129 -> 32;
            case 130 -> 66;
            case 131 -> 57;
            case 132 -> 18;
            case 133 -> 60;
            case 134 -> 233;
            case 135 -> 23;
            case 136 -> 119;
            case 137 -> 133;
            case 138 -> 101;
            case 139 -> 116;
            case 140 -> 212;
            case 141 -> 138;
            case 142 -> 70;
            case 143 -> 142;
            case 144 -> 174;
            case 145 -> 24;
            case 146 -> 217;
            case 147 -> 210;
            case 148 -> 49;
            case 149 -> 144;
            case 150 -> 79;
            case 151 -> 225;
            case 152 -> 8;
            case 153 -> 10;
            case 154 -> 40;
            case 155 -> 199;
            case 156 -> 175;
            case 157 -> 124;
            case 158 -> 135;
            case 159 -> 51;
            case 160 -> 227;
            case 161 -> 178;
            case 162 -> 195;
            case 163 -> 169;
            case 164 -> 104;
            case 165 -> 214;
            case 166 -> 94;
            case 167 -> 165;
            case 168 -> 130;
            case 169 -> 39;
            case 170 -> 139;
            case 171 -> 215;
            case 172 -> 180;
            case 173 -> 208;
            case 174 -> 202;
            case 175 -> 201;
            case 176 -> 224;
            case 177 -> 132;
            case 178 -> 136;
            case 179 -> 251;
            case 180 -> 82;
            case 181 -> 232;
            case 182 -> 103;
            case 183 -> 36;
            case 184 -> 99;
            case 185 -> 68;
            case 186 -> 55;
            case 187 -> 137;
            case 188 -> 221;
            case 189 -> 145;
            case 190 -> 72;
            case 191 -> 143;
            case 192 -> 159;
            case 193 -> 80;
            case 194 -> 83;
            case 195 -> 105;
            case 196 -> 26;
            case 197 -> 106;
            case 198 -> 7;
            case 199 -> 14;
            case 200 -> 21;
            case 201 -> 163;
            case 202 -> 52;
            case 203 -> 220;
            case 204 -> 187;
            case 205 -> 168;
            case 206 -> 108;
            case 207 -> 1;
            case 208 -> 90;
            case 209 -> 92;
            case 210 -> 171;
            case 211 -> 110;
            case 212 -> 22;
            case 213 -> 230;
            case 214 -> 164;
            case 215 -> 62;
            case 216 -> 198;
            case 217 -> 98;
            case 218 -> 239;
            case 219 -> 177;
            case 220 -> 149;
            case 221 -> 97;
            case 222 -> 131;
            case 223 -> 123;
            case 224 -> 44;
            case 225 -> 240;
            case 226 -> 205;
            case 227 -> 160;
            case 228 -> 237;
            case 229 -> 28;
            case 230 -> 53;
            case 231 -> 241;
            case 232 -> 2;
            case 233 -> 114;
            case 234 -> 242;
            case 235 -> 128;
            case 236 -> 50;
            case 237 -> 203;
            case 238 -> 189;
            case 239 -> 75;
            case 240 -> 250;
            case 241 -> 4;
            case 242 -> 219;
            case 243 -> 87;
            case 244 -> 255;
            case 245 -> 126;
            case 246 -> 228;
            case 247 -> 81;
            case 248 -> 6;
            case 249 -> 216;
            case 250 -> 69;
            case 251 -> 15;
            case 252 -> 196;
            case 253 -> 235;
            case 254 -> 229;
            default -> 56;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }
}
