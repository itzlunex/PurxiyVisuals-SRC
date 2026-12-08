package dev.purxiy.features.haze;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;

public final class HazeModule extends FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting H;
   public final ColorSetting d;
   public final dev.purxiy.core.setting.NumberSetting U;
   public final dev.purxiy.core.setting.NumberSetting Q;
   public final dev.purxiy.core.setting.NumberSetting s;
   public final dev.purxiy.core.setting.NumberSetting V;
   public final dev.purxiy.core.setting.NumberSetting k;
   public final dev.purxiy.core.setting.BooleanSetting u;
   private static final String[] a;
   private static final String[] b;

   public HazeModule() {
      super("haze", "Haze", "A soft haze of colour over the world around you", "haze");

            int var3x = 0;
long var1 = 51260941105182L;
      long var10001 = var1 ^ 91498320593818L;
      int var3 = (int)((var1 ^ 91498320593818L) >>> 32);
      int var4 = (int)((var1 ^ 91498320593818L) << 32 >>> 40);
      int var5 = (int)(var10001 << 56 >>> 56);
      int var6 = -506454480 - -((char)-29382);

      FeatureModule var7 = this.section("Haze");
      this.H = var7.mode("palette", "Colour", "The colour of the haze", HazeCustom.x.p, HazeCustom.names());
      this.d = this.color("color", "Your colour", "The rest of the haze is drawn from it", -4944641, false).followsAccent();
      this.U = this.number("strength", "Strength", "How strongly the world takes on the colour", 0.45, 0.1, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.Q = this.number("height", "Height", "How high the haze rises above the ground", 24.0, 6.0, 64.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.s = this.number("clear", "Clear around you", "How far around you the air stays clear", 8.0, 0.0, 32.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.V = this.number("drift", "Drift", "How fast the colour drifts by", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      FeatureModule var8 = this.section("Light");
      this.k = var8.number("glow", "Sun glow", "A soft glow towards the sun and moon", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.u = this.bool("creatures", "See players", "Players and mobs keep their colours", true);
      this.d.visibleWhen(() -> {
         long var4x = (long)var3 << 32 | (long)var4 << 40 >>> 32 | (long)var3x << 56 >>> 56;
         return this.H.is(a(2100658890 - 22997, 2100658890 - 15248, (int)var4x));
      });
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/haze.fsh", "shaders/core/haze.vsh", "shaders/core/haze_march.fsh", "shaders/core/haze_preview.fsh", "shaders/include/haze.glsl"
            )
         )
      );
      var1.own(RenderBridge.acquire(this.id()));
      HazeMirrorCapture.install(this, var1);
      var1.own(HazeMirrorCapture::uninstall);
      var1.own(HazePipeline2::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(30, (var0, var1x, var2x, var3) -> HazeMirrorCapture.beginFrame(var0, var1x, var2x, var3)));
      var1.own(MixinListener_Y1.DEPTH.subscribe(30, HazeMirrorCapture::keepDepth));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(30, HazeMirrorCapture::render));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new HazeHelper_K(this);
   }
   static {
      String[] var5 = new String[38];
      int var3 = 0;
      String var2 = "Þ¤JÇ\u001bÅ*n? Æ\u000föûÑy\u0098\u0087\u0013f\u0019N2((\u0016\u0016òI&ô½\u0005\u009a;\u009añ\u0085\u0005E¶§÷\u0081%§\u008cå¯B\u000f¦a\u008d\u0013\u0088\u0085t],\u008a\u008eo\u008b~ÅR\u008b\u0084s\u0083\\\u009a\u0095\u008eÝü;ud:¸\u000b\u009c°e\u0084Pc´ÉÚ·\u009a\u0005Ó@Q)_$\u000f\u0002Qp\u0014C©È\u0019WÎ\r\u008fKAîi\u008f'\u0082,!~Ë\u000em\t÷ÞÐXâË¬wD\u0006q7Ü2¬j\b Ãéø¼ìÒ6\u00160\u008a\u0017o\r\u001dcs\u009c4\u0013\u0090\u009b\u0011\u0090\n'\u007f\u0000\u0011¾7\u000b¥\f\u0019\n\u009d¥Yê¢cß\b^Ç\u000e\u001cÖ\u0096¬\f\u0004F;}4\u0007}(M?nµ\u0010\u0004\u000fOpº\u0005d¶L-w\u0010-+A\u009eÖ\u0005&Ë\u0082\u009aÇ©À\u0005nç\u001d©§©-\u008f[\u0089ohÉ:ã¹wAéoÒX\u001aò(»õ<\"æ\u009a¼\u0005ÌM\u0091þ\u0088\u0006õ)<ðîZ\u0007\u0093Æ\u0090âÕ\u000eg\u0004>ùrl\tI«éSÅé\u0091¾\u0019\u0004\u0019?m\n\u0019~\u0094\u0019èN<Ò©J;\u0015íc\u0099ï\u0090öÂ\u0084Ë*ê¦\u000f\"\u0015c\u001dºÙ:\u001a\\m\u0091¢4ö.ÞS èt÷\u00ad\u009d&?³{¯Õ\u000bÃ1AÚqWyô\u0091kÓ5\u009d²^ôê\u009cké²Ó;bN\túä¶Ë2h(hí\u0091d\u0086zs^¡p\u0003Ô\u009e\u009a«(÷k\u0000\u009bîo×®ýÖ&#\u001e\u0098Ô$@z\u0007$`g\u009b\u0016\u001d\u0089¼çí\u0091\u009c)½?¸áµ\u0094¶\u0004\u00ad\u0002¤¼é-Ja>deÈ\u0095æ\b\u0010ªã±k#\u001bº\u0006\u0013pÄÛñ?\u0007OíQîúÛa*¸\u001a\u008b\u009aÞ¸\u0015¿\u0094¸& ¾\u0097¦\t;äiÌbüé©\u0003áóèª\u000bµ¸$àºd\u0099m+\u0005Jñ\u0015(XÓq\u0017\u000fùÏ%ö¢|ü\u008f\t\u008a£1\u008e\u0005 #íÍ,ZèÔ\u0006»Ø\u0097I4\u0017l}\u0018\u000b\u000ee\u0019´÷ø\u0018ûJ\u007f\u008c\u008d¾xAÞcÒ";
      int var4 = "Þ¤JÇ\u001bÅ*n? Æ\u000föûÑy\u0098\u0087\u0013f\u0019N2((\u0016\u0016òI&ô½\u0005\u009a;\u009añ\u0085\u0005E¶§÷\u0081%§\u008cå¯B\u000f¦a\u008d\u0013\u0088\u0085t],\u008a\u008eo\u008b~ÅR\u008b\u0084s\u0083\\\u009a\u0095\u008eÝü;ud:¸\u000b\u009c°e\u0084Pc´ÉÚ·\u009a\u0005Ó@Q)_$\u000f\u0002Qp\u0014C©È\u0019WÎ\r\u008fKAîi\u008f'\u0082,!~Ë\u000em\t÷ÞÐXâË¬wD\u0006q7Ü2¬j\b Ãéø¼ìÒ6\u00160\u008a\u0017o\r\u001dcs\u009c4\u0013\u0090\u009b\u0011\u0090\n'\u007f\u0000\u0011¾7\u000b¥\f\u0019\n\u009d¥Yê¢cß\b^Ç\u000e\u001cÖ\u0096¬\f\u0004F;}4\u0007}(M?nµ\u0010\u0004\u000fOpº\u0005d¶L-w\u0010-+A\u009eÖ\u0005&Ë\u0082\u009aÇ©À\u0005nç\u001d©§©-\u008f[\u0089ohÉ:ã¹wAéoÒX\u001aò(»õ<\"æ\u009a¼\u0005ÌM\u0091þ\u0088\u0006õ)<ðîZ\u0007\u0093Æ\u0090âÕ\u000eg\u0004>ùrl\tI«éSÅé\u0091¾\u0019\u0004\u0019?m\n\u0019~\u0094\u0019èN<Ò©J;\u0015íc\u0099ï\u0090öÂ\u0084Ë*ê¦\u000f\"\u0015c\u001dºÙ:\u001a\\m\u0091¢4ö.ÞS èt÷\u00ad\u009d&?³{¯Õ\u000bÃ1AÚqWyô\u0091kÓ5\u009d²^ôê\u009cké²Ó;bN\túä¶Ë2h(hí\u0091d\u0086zs^¡p\u0003Ô\u009e\u009a«(÷k\u0000\u009bîo×®ýÖ&#\u001e\u0098Ô$@z\u0007$`g\u009b\u0016\u001d\u0089¼çí\u0091\u009c)½?¸áµ\u0094¶\u0004\u00ad\u0002¤¼é-Ja>deÈ\u0095æ\b\u0010ªã±k#\u001bº\u0006\u0013pÄÛñ?\u0007OíQîúÛa*¸\u001a\u008b\u009aÞ¸\u0015¿\u0094¸& ¾\u0097¦\t;äiÌbüé©\u0003áóèª\u000bµ¸$àºd\u0099m+\u0005Jñ\u0015(XÓq\u0017\u000fùÏ%ö¢|ü\u008f\t\u008a£1\u008e\u0005 #íÍ,ZèÔ\u0006»Ø\u0097I4\u0017l}\u0018\u000b\u000ee\u0019´÷ø\u0018ûJ\u007f\u008c\u008d¾xAÞcÒ"
         .length();
      char var1 = 4;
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
                     case 0 -> 23;
                     case 1 -> 97;
                     case 2 -> 72;
                     case 3 -> 87;
                     case 4 -> 76;
                     case 5 -> 81;
                     default -> 40;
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
                     b = new String[38];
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

                  var2 = "Ç\u000bHQ7gÍC\u0098Ý@ë\u0015\u009e=~F×`Õ]|\u009cw\u000fa³Å\u0007C\u000f\u00adïå²Ùó\u0018Sd\u0098Á\u0091ß\tËG\u0006Ã\u0085\u0095&c\u008f";
                  var4 = "Ç\u000bHQ7gÍC\u0098Ý@ë\u0015\u009e=~F×`Õ]|\u009cw\u000fa³Å\u0007C\u000f\u00adïå²Ùó\u0018Sd\u0098Á\u0091ß\tËG\u0006Ã\u0085\u0095&c\u008f"
                     .length();
                  var1 = '/';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -11399) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 5;
            case 1 -> 181;
            case 2 -> 202;
            case 3 -> 41;
            case 4 -> 16;
            case 5 -> 180;
            case 6 -> 233;
            case 7 -> 205;
            case 8 -> 70;
            case 9 -> 117;
            case 10 -> 246;
            case 11 -> 216;
            case 12 -> 84;
            case 13 -> 18;
            case 14 -> 131;
            case 15 -> 145;
            case 16 -> 93;
            case 17 -> 115;
            case 18 -> 252;
            case 19 -> 54;
            case 20 -> 69;
            case 21 -> 249;
            case 22 -> 126;
            case 23 -> 53;
            case 24 -> 157;
            case 25 -> 247;
            case 26 -> 64;
            case 27 -> 6;
            case 28 -> 71;
            case 29 -> 40;
            case 30 -> 31;
            case 31 -> 73;
            case 32 -> 25;
            case 33 -> 215;
            case 34 -> 79;
            case 35 -> 42;
            case 36 -> 160;
            case 37 -> 155;
            case 38 -> 187;
            case 39 -> 172;
            case 40 -> 207;
            case 41 -> 100;
            case 42 -> 171;
            case 43 -> 133;
            case 44 -> 212;
            case 45 -> 201;
            case 46 -> 234;
            case 47 -> 161;
            case 48 -> 141;
            case 49 -> 221;
            case 50 -> 182;
            case 51 -> 23;
            case 52 -> 103;
            case 53 -> 227;
            case 54 -> 91;
            case 55 -> 251;
            case 56 -> 95;
            case 57 -> 147;
            case 58 -> 200;
            case 59 -> 222;
            case 60 -> 62;
            case 61 -> 146;
            case 62 -> 242;
            case 63 -> 128;
            case 64 -> 28;
            case 65 -> 51;
            case 66 -> 174;
            case 67 -> 67;
            case 68 -> 72;
            case 69 -> 85;
            case 70 -> 134;
            case 71 -> 35;
            case 72 -> 118;
            case 73 -> 225;
            case 74 -> 148;
            case 75 -> 193;
            case 76 -> 254;
            case 77 -> 98;
            case 78 -> 137;
            case 79 -> 119;
            case 80 -> 163;
            case 81 -> 110;
            case 82 -> 56;
            case 83 -> 107;
            case 84 -> 59;
            case 85 -> 173;
            case 86 -> 185;
            case 87 -> 164;
            case 88 -> 120;
            case 89 -> 206;
            case 90 -> 235;
            case 91 -> 214;
            case 92 -> 44;
            case 93 -> 130;
            case 94 -> 194;
            case 95 -> 122;
            case 96 -> 3;
            case 97 -> 228;
            case 98 -> 45;
            case 99 -> 154;
            case 100 -> 77;
            case 101 -> 238;
            case 102 -> 153;
            case 103 -> 106;
            case 104 -> 142;
            case 105 -> 58;
            case 106 -> 26;
            case 107 -> 204;
            case 108 -> 82;
            case 109 -> 151;
            case 110 -> 29;
            case 111 -> 87;
            case 112 -> 170;
            case 113 -> 0;
            case 114 -> 39;
            case 115 -> 21;
            case 116 -> 162;
            case 117 -> 63;
            case 118 -> 144;
            case 119 -> 24;
            case 120 -> 108;
            case 121 -> 34;
            case 122 -> 230;
            case 123 -> 101;
            case 124 -> 74;
            case 125 -> 237;
            case 126 -> 66;
            case 127 -> 76;
            case 128 -> 245;
            case 129 -> 104;
            case 130 -> 36;
            case 131 -> 152;
            case 132 -> 12;
            case 133 -> 121;
            case 134 -> 210;
            case 135 -> 105;
            case 136 -> 33;
            case 137 -> 129;
            case 138 -> 47;
            case 139 -> 236;
            case 140 -> 78;
            case 141 -> 232;
            case 142 -> 253;
            case 143 -> 220;
            case 144 -> 65;
            case 145 -> 203;
            case 146 -> 184;
            case 147 -> 43;
            case 148 -> 46;
            case 149 -> 8;
            case 150 -> 57;
            case 151 -> 223;
            case 152 -> 20;
            case 153 -> 97;
            case 154 -> 243;
            case 155 -> 114;
            case 156 -> 143;
            case 157 -> 226;
            case 158 -> 55;
            case 159 -> 224;
            case 160 -> 96;
            case 161 -> 125;
            case 162 -> 244;
            case 163 -> 192;
            case 164 -> 167;
            case 165 -> 89;
            case 166 -> 124;
            case 167 -> 92;
            case 168 -> 208;
            case 169 -> 140;
            case 170 -> 190;
            case 171 -> 30;
            case 172 -> 241;
            case 173 -> 179;
            case 174 -> 159;
            case 175 -> 217;
            case 176 -> 50;
            case 177 -> 15;
            case 178 -> 68;
            case 179 -> 176;
            case 180 -> 86;
            case 181 -> 197;
            case 182 -> 158;
            case 183 -> 83;
            case 184 -> 239;
            case 185 -> 150;
            case 186 -> 198;
            case 187 -> 188;
            case 188 -> 255;
            case 189 -> 32;
            case 190 -> 218;
            case 191 -> 10;
            case 192 -> 231;
            case 193 -> 38;
            case 194 -> 165;
            case 195 -> 109;
            case 196 -> 156;
            case 197 -> 139;
            case 198 -> 52;
            case 199 -> 240;
            case 200 -> 17;
            case 201 -> 248;
            case 202 -> 127;
            case 203 -> 102;
            case 204 -> 48;
            case 205 -> 196;
            case 206 -> 211;
            case 207 -> 149;
            case 208 -> 37;
            case 209 -> 19;
            case 210 -> 138;
            case 211 -> 183;
            case 212 -> 94;
            case 213 -> 81;
            case 214 -> 136;
            case 215 -> 61;
            case 216 -> 1;
            case 217 -> 229;
            case 218 -> 111;
            case 219 -> 209;
            case 220 -> 2;
            case 221 -> 178;
            case 222 -> 60;
            case 223 -> 135;
            case 224 -> 113;
            case 225 -> 116;
            case 226 -> 132;
            case 227 -> 250;
            case 228 -> 175;
            case 229 -> 7;
            case 230 -> 9;
            case 231 -> 13;
            case 232 -> 75;
            case 233 -> 191;
            case 234 -> 189;
            case 235 -> 166;
            case 236 -> 90;
            case 237 -> 219;
            case 238 -> 123;
            case 239 -> 99;
            case 240 -> 169;
            case 241 -> 195;
            case 242 -> 27;
            case 243 -> 4;
            case 244 -> 199;
            case 245 -> 22;
            case 246 -> 88;
            case 247 -> 213;
            case 248 -> 168;
            case 249 -> 14;
            case 250 -> 112;
            case 251 -> 80;
            case 252 -> 11;
            case 253 -> 177;
            case 254 -> 186;
            default -> 49;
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
