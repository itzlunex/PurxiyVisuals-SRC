package dev.purxiy.features.watermark;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.gfx.texture.TextureTexture;
import javax.annotation.Nullable;

public final class WatermarkHud extends HudElement {
   private static final float r = 24.0F;
   private static final float x = 8.0F;
   private static final float v = 18.0F;
   private static final float a = 6.2F;
   @Nullable
   private TextureTexture y;
   @Nullable
   private TextureTexture A;
   private final ModeSetting q;
   private final BooleanSetting k;
   public static boolean z;
   public static int u;
   private static final String[] b;
   private static final String[] c;

   public WatermarkHud() {
      super("watermark", "Watermark", "The Purxiy mark in your corner", "sparkles", 0.0, 0.0);
      String[] var25 = new String[2];
      var25[0] = "Mark & name";
      var25[1] = "Mark only";
      this.q = this.mode("style", "Style", null, "Mark & name", var25);
      this.k = this.bool("fps", "Show FPS", "Frames per second after the name", false);
      this.enabledByDefault();
   }

   private void h(short var1, char var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      boolean var6 = false;
      if (this.y == null) {
         this.y = dev.purxiy.gfx.texture.TextureTexture.load(a(-1478469600 + -((char)-23715), -1478469600 + -27623, (int)var4));
         this.A = dev.purxiy.gfx.texture.TextureTexture.load(a(-1478469600 + -((char)-23718), 1478469600 + (char)-12654, (int)var4));
      }
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      return 12.0F;
   }

   private boolean W(long var1) {
      return this.q.is("Mark & name");
   }

   private String K(long var1) {
      int var10000 = dev.purxiy.hud.HudHelper_C.fps();
      return var10000 + " fps";
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 109126158163329L;
      long var5 = var3 ^ 115416667079566L;
      long var7 = var3 ^ 110374505344520L;
      long var10001 = var3 ^ 51347646534397L;
      int var9 = (int)((var3 ^ 51347646534397L) >>> 48);
      int var10 = (int)((var3 ^ 51347646534397L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      this.h((short)var9, (char)var10, var11);
      float var12 = 8.0F + 18.0F * this.y.aspect();
      if (this.W(var7)) {
         var12 += 7.0F + 6.2F * this.A.aspect();
      }

      if (this.k.enabled()) {
         var12 += 13.0F + dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(TextHudElement.stable(this.K(var5)), 8.5F);
      }

      var2[0] = var12 + 8.0F;
      var2[1] = 24.0F;
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 37548235568352L;
      long var5 = var3 ^ 46046372424431L;
      long var7 = var3 ^ 41210646644585L;
      long var10001 = var3 ^ 122779271822236L;
      int var9 = (int)((var3 ^ 122779271822236L) >>> 48);
      int var10 = (int)((var3 ^ 122779271822236L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      this.h((short)var9, (char)var10, var11);
      this.panel(var1, 0.0F, 0.0F, this.contentWidth(), 24.0F, 12.0F);
      float var12 = 8.0F;
      float var13 = 18.0F * this.y.aspect();
      float var14 = 0.8F + 0.2F * (float)Math.sin((double)var2.time * 1.6);
      var1.glowCircle(var12 + var13 / 2.0F, 13.0F, 5.4F, 19.800001F, GfxHelper_L.withAlpha(ThemeUniforms.logoTint(-3069451), 0.16F * var14));
      var1.logo(this.y, var12, 3.0F, var13, 18.0F, -1);
      var12 += var13;
      if (this.W(var7)) {
         var12 += 7.0F;
         float var15 = 6.2F * this.A.aspect();
         var1.image(this.A, var12, 8.9F, var15, 6.2F, 0.0F, -218103809);
         var12 += var15;
      }

      if (this.k.enabled()) {
         var12 += 6.0F;
         var1.circle(var12, 12.0F, 1.2F, ThemePalette.TEXT_3);
         var12 += 7.0F;
         this.text(var1, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.K(var5), var12, 12.0F, 8.5F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   @Override
   protected void closeContent() {
      try {
         if (this.y != null) {
            this.y.close();
         }
      } finally {
         if (this.A != null) {
            this.A.close();
         }

         this.y = null;
         this.A = null;
      }
   }
   static {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "\u007f\u0003\u000e7\u000e\u000b\u0093ÿE\u0018H\u0012Ô\u0093¦\u001d=\té©UÜÞ\u000e_.´\u0004aRÙR\u001e\u0083\u0094j\u0016(¢ôª²úó\u0098\nx:j\u0089Æ©3§\u0018}Y1\u009cj¦I|\u0005[\u0086®\u0087\u001a Z\u000f\u0005qt¬¾¥ï\u0019Õ\u0090Êµ¢®\u0013\u0097\u0017\u0081\u0002¢±\u001c¿3YúÑcU\u0085\u000bÁ\u0005\u000fG\u0001ùýî\u0083²\u0099\tÿÔ³s\u0002ûÄ\u0090Ç\u001b\u0015²\u0081*Îü¾\u008dHop^m;|\u0081\u008b\u001ak#=\u008bøÂ¨!=\b5¥Qgt\u0002#À\tPº=°GN{zÌ\u0017\u00adÿ\u0096\u0083,Éâ+Ã»\u0001ÄCh¹ñ=M}\u008a\u0000\u0089`";
      int var4 = "\u007f\u0003\u000e7\u000e\u000b\u0093ÿE\u0018H\u0012Ô\u0093¦\u001d=\té©UÜÞ\u000e_.´\u0004aRÙR\u001e\u0083\u0094j\u0016(¢ôª²úó\u0098\nx:j\u0089Æ©3§\u0018}Y1\u009cj¦I|\u0005[\u0086®\u0087\u001a Z\u000f\u0005qt¬¾¥ï\u0019Õ\u0090Êµ¢®\u0013\u0097\u0017\u0081\u0002¢±\u001c¿3YúÑcU\u0085\u000bÁ\u0005\u000fG\u0001ùýî\u0083²\u0099\tÿÔ³s\u0002ûÄ\u0090Ç\u001b\u0015²\u0081*Îü¾\u008dHop^m;|\u0081\u008b\u001ak#=\u008bøÂ¨!=\b5¥Qgt\u0002#À\tPº=°GN{zÌ\u0017\u00adÿ\u0096\u0083,Éâ+Ã»\u0001ÄCh¹ñ=M}\u008a\u0000\u0089`"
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
                     case 0 -> 119;
                     case 1 -> 22;
                     case 2 -> 79;
                     case 3 -> 3;
                     case 4 -> 21;
                     case 5 -> 81;
                     default -> 123;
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
                     c = new String[15];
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

                  var2 = "\u0001\u0006ý\reÀ\u0016×\u0003\f\u0001ù";
                  var4 = "\u0001\u0006ý\reÀ\u0016×\u0003\f\u0001ù".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 31667) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 136;
            case 1 -> 23;
            case 2 -> 66;
            case 3 -> 119;
            case 4 -> 209;
            case 5 -> 234;
            case 6 -> 185;
            case 7 -> 158;
            case 8 -> 17;
            case 9 -> 187;
            case 10 -> 250;
            case 11 -> 95;
            case 12 -> 184;
            case 13 -> 190;
            case 14 -> 93;
            case 15 -> 2;
            case 16 -> 104;
            case 17 -> 77;
            case 18 -> 19;
            case 19 -> 61;
            case 20 -> 3;
            case 21 -> 142;
            case 22 -> 117;
            case 23 -> 58;
            case 24 -> 36;
            case 25 -> 63;
            case 26 -> 120;
            case 27 -> 111;
            case 28 -> 203;
            case 29 -> 230;
            case 30 -> 97;
            case 31 -> 161;
            case 32 -> 44;
            case 33 -> 159;
            case 34 -> 210;
            case 35 -> 215;
            case 36 -> 72;
            case 37 -> 94;
            case 38 -> 148;
            case 39 -> 191;
            case 40 -> 204;
            case 41 -> 47;
            case 42 -> 78;
            case 43 -> 130;
            case 44 -> 168;
            case 45 -> 40;
            case 46 -> 195;
            case 47 -> 67;
            case 48 -> 231;
            case 49 -> 153;
            case 50 -> 131;
            case 51 -> 18;
            case 52 -> 251;
            case 53 -> 42;
            case 54 -> 122;
            case 55 -> 14;
            case 56 -> 202;
            case 57 -> 103;
            case 58 -> 20;
            case 59 -> 113;
            case 60 -> 189;
            case 61 -> 91;
            case 62 -> 39;
            case 63 -> 198;
            case 64 -> 110;
            case 65 -> 83;
            case 66 -> 118;
            case 67 -> 254;
            case 68 -> 175;
            case 69 -> 82;
            case 70 -> 137;
            case 71 -> 172;
            case 72 -> 31;
            case 73 -> 53;
            case 74 -> 30;
            case 75 -> 138;
            case 76 -> 141;
            case 77 -> 32;
            case 78 -> 140;
            case 79 -> 125;
            case 80 -> 160;
            case 81 -> 218;
            case 82 -> 228;
            case 83 -> 245;
            case 84 -> 121;
            case 85 -> 76;
            case 86 -> 132;
            case 87 -> 38;
            case 88 -> 114;
            case 89 -> 65;
            case 90 -> 208;
            case 91 -> 50;
            case 92 -> 34;
            case 93 -> 60;
            case 94 -> 88;
            case 95 -> 241;
            case 96 -> 154;
            case 97 -> 135;
            case 98 -> 248;
            case 99 -> 71;
            case 100 -> 174;
            case 101 -> 48;
            case 102 -> 147;
            case 103 -> 24;
            case 104 -> 70;
            case 105 -> 51;
            case 106 -> 128;
            case 107 -> 145;
            case 108 -> 166;
            case 109 -> 222;
            case 110 -> 69;
            case 111 -> 41;
            case 112 -> 52;
            case 113 -> 43;
            case 114 -> 155;
            case 115 -> 173;
            case 116 -> 62;
            case 117 -> 85;
            case 118 -> 55;
            case 119 -> 219;
            case 120 -> 56;
            case 121 -> 163;
            case 122 -> 217;
            case 123 -> 213;
            case 124 -> 206;
            case 125 -> 197;
            case 126 -> 207;
            case 127 -> 229;
            case 128 -> 149;
            case 129 -> 196;
            case 130 -> 101;
            case 131 -> 176;
            case 132 -> 200;
            case 133 -> 249;
            case 134 -> 123;
            case 135 -> 183;
            case 136 -> 177;
            case 137 -> 144;
            case 138 -> 22;
            case 139 -> 193;
            case 140 -> 84;
            case 141 -> 87;
            case 142 -> 194;
            case 143 -> 4;
            case 144 -> 100;
            case 145 -> 169;
            case 146 -> 8;
            case 147 -> 108;
            case 148 -> 237;
            case 149 -> 233;
            case 150 -> 64;
            case 151 -> 106;
            case 152 -> 238;
            case 153 -> 221;
            case 154 -> 54;
            case 155 -> 98;
            case 156 -> 12;
            case 157 -> 89;
            case 158 -> 240;
            case 159 -> 201;
            case 160 -> 86;
            case 161 -> 146;
            case 162 -> 0;
            case 163 -> 192;
            case 164 -> 242;
            case 165 -> 223;
            case 166 -> 211;
            case 167 -> 162;
            case 168 -> 236;
            case 169 -> 115;
            case 170 -> 181;
            case 171 -> 220;
            case 172 -> 21;
            case 173 -> 27;
            case 174 -> 235;
            case 175 -> 239;
            case 176 -> 92;
            case 177 -> 49;
            case 178 -> 29;
            case 179 -> 156;
            case 180 -> 15;
            case 181 -> 81;
            case 182 -> 96;
            case 183 -> 253;
            case 184 -> 133;
            case 185 -> 116;
            case 186 -> 134;
            case 187 -> 244;
            case 188 -> 28;
            case 189 -> 167;
            case 190 -> 45;
            case 191 -> 124;
            case 192 -> 247;
            case 193 -> 243;
            case 194 -> 79;
            case 195 -> 255;
            case 196 -> 188;
            case 197 -> 90;
            case 198 -> 73;
            case 199 -> 157;
            case 200 -> 226;
            case 201 -> 205;
            case 202 -> 214;
            case 203 -> 180;
            case 204 -> 5;
            case 205 -> 165;
            case 206 -> 127;
            case 207 -> 80;
            case 208 -> 109;
            case 209 -> 164;
            case 210 -> 25;
            case 211 -> 129;
            case 212 -> 224;
            case 213 -> 186;
            case 214 -> 150;
            case 215 -> 112;
            case 216 -> 1;
            case 217 -> 126;
            case 218 -> 151;
            case 219 -> 37;
            case 220 -> 59;
            case 221 -> 170;
            case 222 -> 252;
            case 223 -> 35;
            case 224 -> 199;
            case 225 -> 212;
            case 226 -> 75;
            case 227 -> 11;
            case 228 -> 182;
            case 229 -> 227;
            case 230 -> 143;
            case 231 -> 105;
            case 232 -> 139;
            case 233 -> 107;
            case 234 -> 7;
            case 235 -> 246;
            case 236 -> 216;
            case 237 -> 9;
            case 238 -> 10;
            case 239 -> 6;
            case 240 -> 46;
            case 241 -> 57;
            case 242 -> 74;
            case 243 -> 171;
            case 244 -> 225;
            case 245 -> 232;
            case 246 -> 178;
            case 247 -> 13;
            case 248 -> 33;
            case 249 -> 179;
            case 250 -> 16;
            case 251 -> 99;
            case 252 -> 26;
            case 253 -> 152;
            case 254 -> 68;
            default -> 102;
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
