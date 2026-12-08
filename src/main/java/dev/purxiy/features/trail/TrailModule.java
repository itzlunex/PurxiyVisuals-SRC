package dev.purxiy.features.trail;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import java.util.List;
import net.minecraft.class_310;

public final class TrailModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final ModeSetting X;
   public final ModeSetting f;
   public final dev.purxiy.core.setting.ColorSetting Q;
   public final dev.purxiy.core.setting.NumberSetting B;
   public final dev.purxiy.core.setting.NumberSetting t;
   public final dev.purxiy.core.setting.NumberSetting I;
   public final BooleanSetting k;
   private static final String[] a;
   private static final String[] b;

   public TrailModule() {
      super("trail", "Trail", "Leave a trail of light behind you", "wand-sparkles");
      long var1 = 18531753310072L;
      long var3 = var1 ^ 9453608543100L;
      this.X = this.mode("style", "Style", "How your trail looks", "Line", TrailStyle.names());
      this.f = this.mode("palette", "Palette", "The colours of the trail", "Accent", TrailCustom.names()).renamed(TrailCustom.t);
      this.Q = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.B = this.number("duration", "Length", "How long the light stays behind you", 1.2, 0.4, 3.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      this.t = this.number("size", "Size", "How wide the trail is", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.I = this.number("glow", "Glow", "A soft halo of light around the trail", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.k = this.bool("others", "Other players", "Trails behind other players too", false);
      this.Q.visibleWhen(() -> this.f.is(a(-731370600 + -6945, 731370600 - 19228, (int)var3)));
   }

   public TrailStyle trailStyle() {
      return TrailStyle.of(this.X.get());
   }

   @Override
   protected void onDisable() {
      dev.purxiy.features.trail.TrailDrawFailures.clear();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/trail.fsh",
               "shaders/core/trail.vsh",
               "shaders/core/trail_composite.fsh",
               "shaders/core/trail_composite.vsh",
               "shaders/include/trail.glsl"
            )
         )
      );
      var1.own(RenderBridge.acquire(this.id()));
      dev.purxiy.features.trail.TrailDrawFailures.install(this, var1);
      var1.own(TrailDrawFailures::uninstall);
      var1.own(TrailPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(80, (var0, var1x, var2x, var3) -> dev.purxiy.features.trail.TrailDrawFailures.beginFrame(var0, var1x, var2x, var3)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(80, () -> dev.purxiy.features.trail.TrailDrawFailures.render(class_310.method_1551().method_61966().method_60637(false))));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new TrailHelper_K(this);
   }
   static {
      String[] var5 = new String[33];
      int var3 = 0;
      String var2 = "]ä\u0086\u0092[\u001c\u009aÍ½Â\u000eàÜ\u0004¯YU\u009b\u0004D¾«Ð\u0004>5\u008f\u0016\u0006\fÚ%'¬³\u0005>\u0017@å§\u001a_´t\u0006:ý@ª\u008d\u0012\u0007\u0011=\u001a\u001fu½\u0087°\u0002\u008a,&á\u00ad-\u0005\u00adðÍÚ\u0004\u0005Ë¶%\u0012\u0019*Ì\u0015Áv\u001f(\u0011¾î¡\u000e\n¸°\u008e¢\u008b\u0080ÿ\u009f×H\u00940£Í·}±ÄuC\u0013\u00136êa{ìQ\u0093Ç\u0005\u0083´Ó\u0091Õ \u001b\u008cü\u0001+\u001db¶Ã\u0090\u0094i&-zÏùI¸\fqå-ð9ié±ïx\u0086N\u0007£±\u0085\u008f¹ë\u0015\u0005±Þ¶§Ù\u001fifq\b\u0093\u0091\u000eKqÌ\u001f\u000edÿ\r^¨Å\u009eö\"\u0090ªiì\u0095\u0080\u0013\u007fØ\u0099\u0016\u008fìn\ry\u009c(\u0086\u008a\u0096½©\u00035ÞÌm)[\u0005Nd\u0014(ùÐ\ffmR[@ÀÏ\u001f\u000b\u007f\u0003\u0093Èmlû\rN,Ý=©\u009bp\tóä¿cÂ#ýyj\u001c$o¶\u000e¤ÝI¸Ë\u000f2\u0096\u0089¼è¹ðMltjm«VÓ0¹\u0014:nÙ\u0018\u0001Ex|9cù\u0087Zãrü\u009b`×#UjsW\u0085w\u0014,\u0006a \u0097:\u001cw\u0004ð-\u0019¢%Ëµ\u0080l÷ÜÉ\u000f\u008d\u000b\u0002<\nxå8\u0012\u0010òZ¦Ös\u001b¶\u0013Î\\C6\u0014\u0012£³R%\u009a!\u000b\u0080&>pø\u001b\u001d«\u0016\u007f\u000bi¸¥¤õÃoY|Ò;!·þñi\u0018_q1\u0091\u0007æd\t5(¼'\u0006û'\u0096\u001f/ù\u00156^\u0013ø\u0010õB\u0099qmó®\u009cÕÃÐÎª!zÎ\u0016ü\u0086\u0000@´5\u0091³½0[}ß¯E\u009f\u001eC5X\u0083Ý\bÚ\u009b\"X\u0090\u0088:= \u0000\u0085\u009f G9ï2r\u0000¢{ào¢\u0087â@Û-\u001dÁ t\u0088ùß£)*^\u0016\u0006Ýtó±5r";
      int var4 = "]ä\u0086\u0092[\u001c\u009aÍ½Â\u000eàÜ\u0004¯YU\u009b\u0004D¾«Ð\u0004>5\u008f\u0016\u0006\fÚ%'¬³\u0005>\u0017@å§\u001a_´t\u0006:ý@ª\u008d\u0012\u0007\u0011=\u001a\u001fu½\u0087°\u0002\u008a,&á\u00ad-\u0005\u00adðÍÚ\u0004\u0005Ë¶%\u0012\u0019*Ì\u0015Áv\u001f(\u0011¾î¡\u000e\n¸°\u008e¢\u008b\u0080ÿ\u009f×H\u00940£Í·}±ÄuC\u0013\u00136êa{ìQ\u0093Ç\u0005\u0083´Ó\u0091Õ \u001b\u008cü\u0001+\u001db¶Ã\u0090\u0094i&-zÏùI¸\fqå-ð9ié±ïx\u0086N\u0007£±\u0085\u008f¹ë\u0015\u0005±Þ¶§Ù\u001fifq\b\u0093\u0091\u000eKqÌ\u001f\u000edÿ\r^¨Å\u009eö\"\u0090ªiì\u0095\u0080\u0013\u007fØ\u0099\u0016\u008fìn\ry\u009c(\u0086\u008a\u0096½©\u00035ÞÌm)[\u0005Nd\u0014(ùÐ\ffmR[@ÀÏ\u001f\u000b\u007f\u0003\u0093Èmlû\rN,Ý=©\u009bp\tóä¿cÂ#ýyj\u001c$o¶\u000e¤ÝI¸Ë\u000f2\u0096\u0089¼è¹ðMltjm«VÓ0¹\u0014:nÙ\u0018\u0001Ex|9cù\u0087Zãrü\u009b`×#UjsW\u0085w\u0014,\u0006a \u0097:\u001cw\u0004ð-\u0019¢%Ëµ\u0080l÷ÜÉ\u000f\u008d\u000b\u0002<\nxå8\u0012\u0010òZ¦Ös\u001b¶\u0013Î\\C6\u0014\u0012£³R%\u009a!\u000b\u0080&>pø\u001b\u001d«\u0016\u007f\u000bi¸¥¤õÃoY|Ò;!·þñi\u0018_q1\u0091\u0007æd\t5(¼'\u0006û'\u0096\u001f/ù\u00156^\u0013ø\u0010õB\u0099qmó®\u009cÕÃÐÎª!zÎ\u0016ü\u0086\u0000@´5\u0091³½0[}ß¯E\u009f\u001eC5X\u0083Ý\bÚ\u009b\"X\u0090\u0088:= \u0000\u0085\u009f G9ï2r\u0000¢{ào¢\u0087â@Û-\u001dÁ t\u0088ùß£)*^\u0016\u0006Ýtó±5r"
         .length();
      char var1 = '\r';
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
                     case 0 -> 47;
                     case 1 -> 55;
                     case 2 -> 6;
                     case 3 -> 119;
                     case 4 -> 92;
                     case 5 -> 73;
                     default -> 54;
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
                     b = new String[33];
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

                  var2 = "ç\u009aõ]5¶\u0004v7JV";
                  var4 = "ç\u009aõ]5¶\u0004v7JV".length();
                  var1 = 6;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 1127) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 175;
            case 1 -> 42;
            case 2 -> 51;
            case 3 -> 252;
            case 4 -> 50;
            case 5 -> 235;
            case 6 -> 202;
            case 7 -> 18;
            case 8 -> 114;
            case 9 -> 95;
            case 10 -> 94;
            case 11 -> 71;
            case 12 -> 183;
            case 13 -> 116;
            case 14 -> 174;
            case 15 -> 87;
            case 16 -> 133;
            case 17 -> 173;
            case 18 -> 247;
            case 19 -> 125;
            case 20 -> 211;
            case 21 -> 111;
            case 22 -> 238;
            case 23 -> 199;
            case 24 -> 254;
            case 25 -> 56;
            case 26 -> 191;
            case 27 -> 29;
            case 28 -> 85;
            case 29 -> 103;
            case 30 -> 20;
            case 31 -> 72;
            case 32 -> 126;
            case 33 -> 121;
            case 34 -> 245;
            case 35 -> 22;
            case 36 -> 152;
            case 37 -> 128;
            case 38 -> 216;
            case 39 -> 217;
            case 40 -> 91;
            case 41 -> 140;
            case 42 -> 25;
            case 43 -> 194;
            case 44 -> 44;
            case 45 -> 37;
            case 46 -> 230;
            case 47 -> 189;
            case 48 -> 17;
            case 49 -> 177;
            case 50 -> 165;
            case 51 -> 55;
            case 52 -> 98;
            case 53 -> 45;
            case 54 -> 13;
            case 55 -> 185;
            case 56 -> 70;
            case 57 -> 49;
            case 58 -> 40;
            case 59 -> 8;
            case 60 -> 2;
            case 61 -> 65;
            case 62 -> 244;
            case 63 -> 39;
            case 64 -> 226;
            case 65 -> 127;
            case 66 -> 27;
            case 67 -> 206;
            case 68 -> 132;
            case 69 -> 141;
            case 70 -> 131;
            case 71 -> 68;
            case 72 -> 84;
            case 73 -> 115;
            case 74 -> 135;
            case 75 -> 24;
            case 76 -> 231;
            case 77 -> 215;
            case 78 -> 59;
            case 79 -> 161;
            case 80 -> 158;
            case 81 -> 225;
            case 82 -> 169;
            case 83 -> 234;
            case 84 -> 38;
            case 85 -> 167;
            case 86 -> 54;
            case 87 -> 33;
            case 88 -> 255;
            case 89 -> 16;
            case 90 -> 107;
            case 91 -> 88;
            case 92 -> 223;
            case 93 -> 34;
            case 94 -> 15;
            case 95 -> 129;
            case 96 -> 171;
            case 97 -> 157;
            case 98 -> 76;
            case 99 -> 61;
            case 100 -> 57;
            case 101 -> 182;
            case 102 -> 249;
            case 103 -> 5;
            case 104 -> 130;
            case 105 -> 162;
            case 106 -> 153;
            case 107 -> 19;
            case 108 -> 188;
            case 109 -> 170;
            case 110 -> 184;
            case 111 -> 186;
            case 112 -> 1;
            case 113 -> 62;
            case 114 -> 148;
            case 115 -> 14;
            case 116 -> 142;
            case 117 -> 112;
            case 118 -> 124;
            case 119 -> 104;
            case 120 -> 35;
            case 121 -> 99;
            case 122 -> 83;
            case 123 -> 134;
            case 124 -> 160;
            case 125 -> 192;
            case 126 -> 203;
            case 127 -> 0;
            case 128 -> 146;
            case 129 -> 143;
            case 130 -> 198;
            case 131 -> 31;
            case 132 -> 201;
            case 133 -> 66;
            case 134 -> 168;
            case 135 -> 67;
            case 136 -> 155;
            case 137 -> 176;
            case 138 -> 74;
            case 139 -> 236;
            case 140 -> 73;
            case 141 -> 139;
            case 142 -> 75;
            case 143 -> 241;
            case 144 -> 246;
            case 145 -> 86;
            case 146 -> 163;
            case 147 -> 219;
            case 148 -> 222;
            case 149 -> 251;
            case 150 -> 233;
            case 151 -> 36;
            case 152 -> 136;
            case 153 -> 97;
            case 154 -> 190;
            case 155 -> 151;
            case 156 -> 23;
            case 157 -> 69;
            case 158 -> 197;
            case 159 -> 26;
            case 160 -> 92;
            case 161 -> 232;
            case 162 -> 164;
            case 163 -> 110;
            case 164 -> 119;
            case 165 -> 11;
            case 166 -> 147;
            case 167 -> 101;
            case 168 -> 77;
            case 169 -> 122;
            case 170 -> 117;
            case 171 -> 212;
            case 172 -> 210;
            case 173 -> 227;
            case 174 -> 224;
            case 175 -> 120;
            case 176 -> 21;
            case 177 -> 113;
            case 178 -> 46;
            case 179 -> 63;
            case 180 -> 64;
            case 181 -> 196;
            case 182 -> 195;
            case 183 -> 144;
            case 184 -> 150;
            case 185 -> 81;
            case 186 -> 242;
            case 187 -> 52;
            case 188 -> 32;
            case 189 -> 172;
            case 190 -> 47;
            case 191 -> 80;
            case 192 -> 240;
            case 193 -> 166;
            case 194 -> 106;
            case 195 -> 105;
            case 196 -> 181;
            case 197 -> 123;
            case 198 -> 228;
            case 199 -> 159;
            case 200 -> 43;
            case 201 -> 12;
            case 202 -> 138;
            case 203 -> 93;
            case 204 -> 6;
            case 205 -> 137;
            case 206 -> 82;
            case 207 -> 179;
            case 208 -> 243;
            case 209 -> 109;
            case 210 -> 218;
            case 211 -> 253;
            case 212 -> 205;
            case 213 -> 60;
            case 214 -> 100;
            case 215 -> 156;
            case 216 -> 250;
            case 217 -> 90;
            case 218 -> 220;
            case 219 -> 96;
            case 220 -> 193;
            case 221 -> 3;
            case 222 -> 41;
            case 223 -> 149;
            case 224 -> 53;
            case 225 -> 221;
            case 226 -> 178;
            case 227 -> 237;
            case 228 -> 239;
            case 229 -> 58;
            case 230 -> 229;
            case 231 -> 187;
            case 232 -> 207;
            case 233 -> 28;
            case 234 -> 7;
            case 235 -> 145;
            case 236 -> 180;
            case 237 -> 48;
            case 238 -> 204;
            case 239 -> 213;
            case 240 -> 200;
            case 241 -> 102;
            case 242 -> 209;
            case 243 -> 208;
            case 244 -> 108;
            case 245 -> 9;
            case 246 -> 30;
            case 247 -> 10;
            case 248 -> 78;
            case 249 -> 214;
            case 250 -> 4;
            case 251 -> 79;
            case 252 -> 154;
            case 253 -> 248;
            case 254 -> 89;
            default -> 118;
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
