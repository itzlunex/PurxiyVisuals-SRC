package dev.purxiy.features.interfacesettings;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_H;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.gfx.GfxPurxiyHUD;

public final class InterfaceModule extends FeatureModule {
   public static final String d;
   public static final String z;
   public static final String i;
   public final ColorSetting I;
   public final ModeSetting g;
   public final ColorSetting P;
   public final ModeSetting R;
   public final dev.purxiy.core.setting.NumberSetting m;
   public final BooleanSetting M;
   public final dev.purxiy.core.setting.NumberSetting S;
   public final BooleanSetting B;
   public final BooleanSetting K;
   public static boolean O;
   private static final String[] a;
   private static final String[] b;

   public InterfaceModule() {
      super("interface", "Interface", "Your colour, language, scale and the look of the menu", "monitor");
      long var1 = 102844959862239L;
      long var3 = var1 ^ 45009069174554L;
      this.I = this.color("accent", "Accent colour", "One colour for the menu, the HUD and your effects", -4944641, false);
      String[] var88 = new String[3];
      var88[0] = "Original";
      var88[1] = "Accent";
      var88[2] = "Custom";
      this.g = this.mode("logo", "Logo colour", "Its own purple, your accent, or one you pick", "Original", var88);
      this.P = this.color("logo_color", "Colour", "The colour the dog takes on", -4944641, false);
      String[] var92 = new String[3];
      var92[0] = "Auto";
      var92[1] = "English";
      var92[2] = "Русский";
      this.R = this.mode("language", "Language", "Auto follows the language of Minecraft", "Auto", var92);
      this.m = this.number("scale", "Interface scale", "Size of everything in the Purxiy menu", 1.0, 0.8, 1.25, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.M = this.bool("blur", "Background blur", "Frosted glass over the game behind the menu", true);
      this.S = this.number("dim", "Background dim", "How much the game darkens behind the menu", 0.45, 0.2, 0.85, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.B = this.bool("stars", "Starfield", "Twinkling stars around the orbit", true);
      this.K = this.bool("pause", "Pause singleplayer", "Pause the game while the menu is open", false);
      this.P.visibleWhen(() -> this.g.is(a(148371240 + (char)-29701, -148371240 + -((char)-18854), (int)var3)));
   }

   @Override
   protected void attach(ModuleContext var1) {
      long var2 = 47621299341970L;
      long var4 = var2 ^ 26463534972969L;
      int var10001 = this.I.get();
      int var10002;
      if (this.g.is("Accent")) {
         var10002 = this.I.get();
      } else {
         var10002 = this.g.is("Custom") ? this.P.get() : -4944641;
      }

      var1.own(
         dev.purxiy.loader.fabric.bridge.RenderBridge.leaseInterface(
            var10001, var10002, this.R.get(), this.m.floatValue(), this.M.enabled(), this.S.floatValue(), this.B.enabled(), this.K.enabled()
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      InterfacesettingsHelper_O var6 = new InterfacesettingsHelper_O(this);
      UiCanvas var7 = new UiCanvas();
      var1.own(MixinListener_H.install((var5, var6x) -> {
         if (dev.purxiy.loader.fabric.bridge.RenderBridge.drawing()) {
            GfxPurxiyHUD var7x = dev.purxiy.gfx.GfxPurxiyHUD.get();
            var7.begin(var7x.menuCanvas(), var7x.time(), var7x.delta(), var7x.fromGui((double)var5), var7x.fromGui((double)var6x), false);
            var6.render(var7, 1.0F);
            int var10001x = 926664900 + 697;
            int var10002x = 926664900 - 1465;
            int var10003x = (int)var4;
            var1.metric("backdrop_drawn", 1.0);
         }
      }));
   }
   static {
      long var0 = 109292558814152L;
      String[] var7 = new String[45];
      int var5 = 0;
      String var4 = "\\\u009cã½o¥¾\u008b2\u0015\u0099á\u008dpÜ\u0000ô4\t\n)^½MÍ\u008fãÊ\u0006\u0007þ\u0089¥ý&\u0006\u0081f01?ù\u000b\u007fâ\n¡GúJN2\u001a¦+\\\u0016-\u009dþä¨\u0007\fï{Â~\u008cÏUYpoiHÀÚñ\u000euÆ§\u0001#!Ô\u0082\u0095:\\\u009dSæc²+\u0098\u0006ã¡c\u008b³É\r+\u0089(KÉûS\u0094·¶\u000bï¾\u00062·\u000b\u008c\u00ad\u0003 ®h%ê&½BJý\u008dWL¹è{\u0097T´\u0005ð¥Ó¡¡h\u0006g\u008fÈ\u0087\u000bº\u000e}3\u0081PõQ³\u0011\fÚ\u0012z #\u0003@ªÊ1Ø'\u009fwô\u008a\u0014Î\u0080nû:\u001bv³\u0010}\u008dG:@\u009b\"»¯\u0007\u0096\u0096åÅ\u008a\u00ad#7Ç½íaæ¢\u0003FK\u001c\u0081\\T\u0019\u001f\u0005\u0015Å\u0099  \u0004èø\u0001\u009c\b\bòídÆI\u008ds\u0005Ï\u008dµ\u009f¥\bÁB°\u0003\u0096ª\u001eè\u0007o¢ \u008bKÌ¬\t²x\u0005Ù\u0085»\u0004Ì>\u0004Ûlºp\b¨e\u009dç36ª{\u0006ñ\u009f!Lû1\u0007(\u0097ì\tç%\u009d\u0006®W\u0098\u0090ß\u0080\u0004µXì¯\u000fÖ\u0096\u0089\u0004\u0014\u00006»x\u001f¥\tç«¦5\u00ad¯õ\u0015èÒ¿K\u008cºq\r\u001d\u008d\u0094¨ÿÓ¸éÖè¥\u0080ãÁ0ùµ\u0001»\u0019Y\u0090\u008eÿ\u0002\u001d\u001b\u0080¥[¯¿\u00109ã\u0097Ð$Ím\u0015\bGK S\u007f¯º¯\u0005$¨¿fr)Z\u0016:p\u001ep\u0089Ï\u0088¯MÇÃ¿O\u0087\u0086\u0000Ðji\u0019â\fö¯\u008e]å\u009dð\u00830Ã£\u0095§Q¥)'\u0004>·\u009dR\u0007Ѽѽҭӕыӄӄ\tá^K\u001dL#=ß\u0019\n~±\u000eË¸·%çß(\u000f\u001cc\u00adZp\u0010\u00039\u001aßÐÜ})N%TJâgOþ½á¾>i/ä$\u000e¬Êuý \u0097Û(£P}dèB\b½F~\u0095r'È\u0006O©¤OX{\u000e2ÙL\rOú\u0087a»q¡\nP\u008b\u001bnÔ1Ï!\u009d®,×2\u0011£A\u0002\u001f{ïðòÎò:àuåqÙ%I\u0006-ñ\u001d·\b&XÑ·]i\naD`»\"ºçA½#8\u008c±)l\u0010\u009f\u001c:\u0097ï.×\u0006Ôî\u0085boô&-©ÿ\u0091\u0088ù³\u008b\u000e¸GK~éñ4<3oÆ.|¹t\u000f\u0088hºÝ&±^º$\u0005\u0098lm";
      int var6 = "\\\u009cã½o¥¾\u008b2\u0015\u0099á\u008dpÜ\u0000ô4\t\n)^½MÍ\u008fãÊ\u0006\u0007þ\u0089¥ý&\u0006\u0081f01?ù\u000b\u007fâ\n¡GúJN2\u001a¦+\\\u0016-\u009dþä¨\u0007\fï{Â~\u008cÏUYpoiHÀÚñ\u000euÆ§\u0001#!Ô\u0082\u0095:\\\u009dSæc²+\u0098\u0006ã¡c\u008b³É\r+\u0089(KÉûS\u0094·¶\u000bï¾\u00062·\u000b\u008c\u00ad\u0003 ®h%ê&½BJý\u008dWL¹è{\u0097T´\u0005ð¥Ó¡¡h\u0006g\u008fÈ\u0087\u000bº\u000e}3\u0081PõQ³\u0011\fÚ\u0012z #\u0003@ªÊ1Ø'\u009fwô\u008a\u0014Î\u0080nû:\u001bv³\u0010}\u008dG:@\u009b\"»¯\u0007\u0096\u0096åÅ\u008a\u00ad#7Ç½íaæ¢\u0003FK\u001c\u0081\\T\u0019\u001f\u0005\u0015Å\u0099  \u0004èø\u0001\u009c\b\bòídÆI\u008ds\u0005Ï\u008dµ\u009f¥\bÁB°\u0003\u0096ª\u001eè\u0007o¢ \u008bKÌ¬\t²x\u0005Ù\u0085»\u0004Ì>\u0004Ûlºp\b¨e\u009dç36ª{\u0006ñ\u009f!Lû1\u0007(\u0097ì\tç%\u009d\u0006®W\u0098\u0090ß\u0080\u0004µXì¯\u000fÖ\u0096\u0089\u0004\u0014\u00006»x\u001f¥\tç«¦5\u00ad¯õ\u0015èÒ¿K\u008cºq\r\u001d\u008d\u0094¨ÿÓ¸éÖè¥\u0080ãÁ0ùµ\u0001»\u0019Y\u0090\u008eÿ\u0002\u001d\u001b\u0080¥[¯¿\u00109ã\u0097Ð$Ím\u0015\bGK S\u007f¯º¯\u0005$¨¿fr)Z\u0016:p\u001ep\u0089Ï\u0088¯MÇÃ¿O\u0087\u0086\u0000Ðji\u0019â\fö¯\u008e]å\u009dð\u00830Ã£\u0095§Q¥)'\u0004>·\u009dR\u0007Ѽѽҭӕыӄӄ\tá^K\u001dL#=ß\u0019\n~±\u000eË¸·%çß(\u000f\u001cc\u00adZp\u0010\u00039\u001aßÐÜ})N%TJâgOþ½á¾>i/ä$\u000e¬Êuý \u0097Û(£P}dèB\b½F~\u0095r'È\u0006O©¤OX{\u000e2ÙL\rOú\u0087a»q¡\nP\u008b\u001bnÔ1Ï!\u009d®,×2\u0011£A\u0002\u001f{ïðòÎò:àuåqÙ%I\u0006-ñ\u001d·\b&XÑ·]i\naD`»\"ºçA½#8\u008c±)l\u0010\u009f\u001c:\u0097ï.×\u0006Ôî\u0085boô&-©ÿ\u0091\u0088ù³\u008b\u000e¸GK~éñ4<3oÆ.|¹t\u000f\u0088hºÝ&±^º$\u0005\u0098lm"
         .length();
      char var3 = 18;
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
                     case 0 -> 90;
                     case 1 -> 27;
                     case 2 -> 12;
                     case 3 -> 115;
                     case 4 -> 44;
                     case 5 -> 65;
                     default -> 108;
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
                     b = new String[45];
                     int var12 = -1473951170;
                     var10001 = 1473948511;
                     int var34 = (int)var0;
                     i = "Custom";
                     int var13 = -1473951219;
                     var10001 = 1473953265;
                     int var35 = (int)var0;
                     z = "Accent";
                     int var14 = -1473951229;
                     var10001 = 1473960258;
                     int var36 = (int)var0;
                     d = "Original";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     a = var7;
                     b = new String[45];
                     i = "";
                     z = "Accent";
                     d = "Original";
                     break label52;
                  }
                  var7[var5++] = var46;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "®j]\u0006+\n©ü,ÉõmtròK\u0095,¤\u0099\u0092L 6kQ6¤\u0019\u0086\f\u0001èZÑÙ\\\u0093ÛcÉ\u0092\\\\z\u00adC\u0086gTHå°";
                  var6 = "®j]\u0006+\n©ü,ÉõmtròK\u0095,¤\u0099\u0092L 6kQ6¤\u0019\u0086\f\u0001èZÑÙ\\\u0093ÛcÉ\u0092\\\\z\u00adC\u0086gTHå°".length();
                  var3 = '\b';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 16864) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 215;
            case 1 -> 204;
            case 2 -> 37;
            case 3 -> 159;
            case 4 -> 222;
            case 5 -> 53;
            case 6 -> 198;
            case 7 -> 10;
            case 8 -> 61;
            case 9 -> 241;
            case 10 -> 200;
            case 11 -> 60;
            case 12 -> 162;
            case 13 -> 33;
            case 14 -> 96;
            case 15 -> 202;
            case 16 -> 84;
            case 17 -> 94;
            case 18 -> 170;
            case 19 -> 49;
            case 20 -> 29;
            case 21 -> 229;
            case 22 -> 153;
            case 23 -> 129;
            case 24 -> 91;
            case 25 -> 68;
            case 26 -> 75;
            case 27 -> 103;
            case 28 -> 105;
            case 29 -> 67;
            case 30 -> 20;
            case 31 -> 99;
            case 32 -> 22;
            case 33 -> 48;
            case 34 -> 45;
            case 35 -> 100;
            case 36 -> 98;
            case 37 -> 76;
            case 38 -> 231;
            case 39 -> 89;
            case 40 -> 73;
            case 41 -> 63;
            case 42 -> 191;
            case 43 -> 187;
            case 44 -> 43;
            case 45 -> 235;
            case 46 -> 31;
            case 47 -> 52;
            case 48 -> 57;
            case 49 -> 246;
            case 50 -> 46;
            case 51 -> 11;
            case 52 -> 168;
            case 53 -> 97;
            case 54 -> 234;
            case 55 -> 152;
            case 56 -> 123;
            case 57 -> 71;
            case 58 -> 69;
            case 59 -> 132;
            case 60 -> 16;
            case 61 -> 169;
            case 62 -> 41;
            case 63 -> 194;
            case 64 -> 23;
            case 65 -> 119;
            case 66 -> 93;
            case 67 -> 81;
            case 68 -> 243;
            case 69 -> 18;
            case 70 -> 146;
            case 71 -> 4;
            case 72 -> 115;
            case 73 -> 230;
            case 74 -> 24;
            case 75 -> 158;
            case 76 -> 56;
            case 77 -> 28;
            case 78 -> 135;
            case 79 -> 130;
            case 80 -> 184;
            case 81 -> 174;
            case 82 -> 238;
            case 83 -> 116;
            case 84 -> 3;
            case 85 -> 15;
            case 86 -> 176;
            case 87 -> 172;
            case 88 -> 255;
            case 89 -> 245;
            case 90 -> 225;
            case 91 -> 206;
            case 92 -> 47;
            case 93 -> 147;
            case 94 -> 142;
            case 95 -> 252;
            case 96 -> 224;
            case 97 -> 127;
            case 98 -> 242;
            case 99 -> 40;
            case 100 -> 228;
            case 101 -> 55;
            case 102 -> 186;
            case 103 -> 1;
            case 104 -> 166;
            case 105 -> 120;
            case 106 -> 141;
            case 107 -> 173;
            case 108 -> 134;
            case 109 -> 30;
            case 110 -> 192;
            case 111 -> 17;
            case 112 -> 226;
            case 113 -> 216;
            case 114 -> 151;
            case 115 -> 237;
            case 116 -> 250;
            case 117 -> 240;
            case 118 -> 157;
            case 119 -> 42;
            case 120 -> 83;
            case 121 -> 212;
            case 122 -> 90;
            case 123 -> 167;
            case 124 -> 65;
            case 125 -> 188;
            case 126 -> 227;
            case 127 -> 102;
            case 128 -> 185;
            case 129 -> 160;
            case 130 -> 114;
            case 131 -> 36;
            case 132 -> 214;
            case 133 -> 122;
            case 134 -> 54;
            case 135 -> 199;
            case 136 -> 66;
            case 137 -> 148;
            case 138 -> 86;
            case 139 -> 21;
            case 140 -> 181;
            case 141 -> 177;
            case 142 -> 154;
            case 143 -> 27;
            case 144 -> 178;
            case 145 -> 156;
            case 146 -> 161;
            case 147 -> 136;
            case 148 -> 163;
            case 149 -> 196;
            case 150 -> 6;
            case 151 -> 223;
            case 152 -> 50;
            case 153 -> 70;
            case 154 -> 145;
            case 155 -> 155;
            case 156 -> 111;
            case 157 -> 38;
            case 158 -> 208;
            case 159 -> 106;
            case 160 -> 248;
            case 161 -> 107;
            case 162 -> 32;
            case 163 -> 220;
            case 164 -> 253;
            case 165 -> 128;
            case 166 -> 150;
            case 167 -> 92;
            case 168 -> 125;
            case 169 -> 39;
            case 170 -> 124;
            case 171 -> 175;
            case 172 -> 88;
            case 173 -> 232;
            case 174 -> 9;
            case 175 -> 213;
            case 176 -> 149;
            case 177 -> 144;
            case 178 -> 51;
            case 179 -> 112;
            case 180 -> 64;
            case 181 -> 210;
            case 182 -> 14;
            case 183 -> 239;
            case 184 -> 180;
            case 185 -> 193;
            case 186 -> 109;
            case 187 -> 197;
            case 188 -> 118;
            case 189 -> 133;
            case 190 -> 108;
            case 191 -> 104;
            case 192 -> 221;
            case 193 -> 254;
            case 194 -> 164;
            case 195 -> 126;
            case 196 -> 80;
            case 197 -> 131;
            case 198 -> 113;
            case 199 -> 171;
            case 200 -> 8;
            case 201 -> 217;
            case 202 -> 87;
            case 203 -> 219;
            case 204 -> 121;
            case 205 -> 189;
            case 206 -> 179;
            case 207 -> 211;
            case 208 -> 165;
            case 209 -> 72;
            case 210 -> 247;
            case 211 -> 236;
            case 212 -> 85;
            case 213 -> 138;
            case 214 -> 77;
            case 215 -> 205;
            case 216 -> 249;
            case 217 -> 140;
            case 218 -> 183;
            case 219 -> 78;
            case 220 -> 12;
            case 221 -> 209;
            case 222 -> 110;
            case 223 -> 139;
            case 224 -> 25;
            case 225 -> 44;
            case 226 -> 82;
            case 227 -> 58;
            case 228 -> 137;
            case 229 -> 2;
            case 230 -> 59;
            case 231 -> 74;
            case 232 -> 5;
            case 233 -> 34;
            case 234 -> 201;
            case 235 -> 19;
            case 236 -> 218;
            case 237 -> 195;
            case 238 -> 13;
            case 239 -> 62;
            case 240 -> 7;
            case 241 -> 26;
            case 242 -> 244;
            case 243 -> 182;
            case 244 -> 207;
            case 245 -> 203;
            case 246 -> 0;
            case 247 -> 143;
            case 248 -> 79;
            case 249 -> 233;
            case 250 -> 35;
            case 251 -> 117;
            case 252 -> 190;
            case 253 -> 101;
            case 254 -> 95;
            default -> 251;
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
