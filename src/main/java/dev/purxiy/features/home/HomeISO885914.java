package dev.purxiy.features.home;

import dev.purxiy.gfx.texture.TextureTexture;
import javax.annotation.Nullable;

final class HomeISO885914 {
   static final float l = 0.155F;
   static final float y = 0.15F;
   private static final float d = 0.9244F;
   private static final float Y = 0.3156F;
   private static final float u = 0.2F;
   private static final float k = 0.5F;
   private static final float W = 0.26F;
   static final float b = -1.75F;
   static final float S = 1.75F;
   @Nullable
   private static TextureTexture T;
   @Nullable
   private static TextureTexture K;
   @Nullable
   private static TextureTexture I;
   private static String[] a;
   private static String[] c;
   private static long[] e;
   private static Integer[] f;

   private HomeISO885914() {
   }

   private static void w(long var0) {
      boolean var2 = false;
      if (T == null) {
         T = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/mark.png");
         K = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/mark_glow.png");
         I = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/wordmark.png");
      }
   }

   static float height(float var0) {
      return var0 * 1.305F;
   }

   static float markWidth(float var0) {
      long var1 = 66172171067926L;
      long var3 = var1 ^ 117422507191596L;
      w(var3);
      return var0 * T.aspect();
   }

   static float sweepAt(float var0) {
      return -1.75F + 3.5F * var0;
   }

   static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, -1.75F, 0.0F, 0.0F);
   }

   static void draw(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      long var13 = 81030312126126L;
      long var15 = var13 ^ 34459343399316L;
      int var17 = (int)((var13 ^ 58159808906397L) >>> 32);
      long var18 = (var13 ^ 58159808906397L) << 32 >>> 32;
      w(var15);
      if (!(var4 <= 0.003F)) {
         float var21 = var3 * T.aspect();
         float var22 = var1 - var21 / 2.0F;
         float var23 = var3 * 0.2F;
         var0.pushAlpha(var4);
         var0.glowCircle(
            var1,
            var2 + var3 * 0.52F,
            var3 * 0.34F,
            var3 * 0.85F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(-7860231), 0.2F + 0.08F * var6 + 0.12F * var12)
         );
         if (var9 > 0.01F) {
            var0.softCircle(var1, var2 + var3 * 0.52F, var3 * 0.42F, var3 * 0.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(-16120298), 0.22F * var9));
         }

         var0.logo(T, var22, var2, var21, var3, -1);
         if (var6 > 0.01F) {
            var0.pushAlpha(var6);
            var0.logo(K, var22 - var23, var2 - var23, var21 + 2.0F * var23, var3 + 2.0F * var23, -1);
            var0.popAlpha();
         }

         if (var11 > 0.003F && var10 > -1.75F && var10 < 1.75F) {
            var0.imageSheen(
               K, var22 - var23, var2 - var23, var21 + 2.0F * var23, var3 + 2.0F * var23, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.62F * var11), 0.5F, var10, 0.26F
            );
         }

         if (var7 > 0.01F || var12 > 0.01F) {
            T(var0, var22 + var21 * 0.9244F, var2 + var3 * 0.3156F, var17, var3 * 0.085F, var18, Math.max(var7, var12), var8, var12);
         }

         if (var5 > 0.003F) {
            float var24 = var3 * 0.155F;
            float var25 = var24 * I.aspect();
            float var26 = var2 + var3 * 1.15F;
            float var27 = var5 * var5 * (3.0F - 2.0F * var5);
            if (var9 > 0.01F) {
               var0.shadow(
                  var1 - var25 / 2.0F,
                  var26,
                  var25,
                  var24,
                  var24 / 2.0F,
                  var24 * 1.4F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(-16317425), 0.32F * var9 * var27)
               );
            }

            float var28 = var25 * var27;
            var0.pushClip(var1 - var28 / 2.0F, var26 - var24, var28, var24 * 3.0F);
            var0.pushAlpha(var27);
            var0.image(I, var1 - var25 / 2.0F, var26 + (1.0F - var27) * var24 * 0.35F, var25, var24, 0.0F, -1);
            var0.popAlpha();
            var0.popClip();
         }

         var0.popAlpha();
      }
   }

   private static void T(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, int var3, float var4, long var5, float var7, float var8, float var9) {
      long var10 = (long)var3 << 32 | var5 << 32 >>> 32;
      float var12 = Math.max((float)Math.pow(Math.max(0.0, Math.sin((double)(var8 * 1.7F))), 6.0), var9);
      float var13 = var4 * (0.8F + 0.55F * var12 + 0.6F * var9);
      float var14 = var7 * (0.35F + 0.65F * var12);
      var0.glowCircle(
         var1,
         var2,
         var13 * 0.18F,
         var13 * 1.6F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(5567, 3100823367995887246L ^ var10)), 0.38F * var14 + 0.3F * var9)
      );
      var0.line(
         var1 - var13,
         var2,
         var1,
         var2,
         var13 * 0.12F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(1137, 3539718288277086018L ^ var10)), 0.0F),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.9F * var14)
      );
      var0.line(
         var1,
         var2,
         var1 + var13,
         var2,
         var13 * 0.12F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.9F * var14),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.0F)
      );
      var0.line(
         var1,
         var2 - var13,
         var1,
         var2,
         var13 * 0.12F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.0F),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.9F * var14)
      );
      var0.line(
         var1,
         var2,
         var1,
         var2 + var13,
         var13 * 0.12F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.9F * var14),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(a(15271, 9135882760538955925L ^ var10)), 0.0F)
      );
      var0.circle(var1, var2, var13 * 0.12F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var14));
   }

   static void closeTextures() {
      if (T != null) {
         T.close();
         T = null;
      }

      if (K != null) {
         K.close();
         K = null;
      }

      if (I != null) {
         I.close();
         I = null;
      }
   }

   public static void releaseResources() {
      boolean var2 = false;
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "iÇÂ\u0085iÄ/V²Ø.gky`\u001bÊ\u0011L½Tîß&\u0097\u001e\u008bf\u0017þÞ0¦7 äÚËI\u0001U\u008e?ÜÓ]\b¾ï\u001dù\u000b";
      int var12 = "iÇÂ\u0085iÄ/V²Ø.gky`\u001bÊ\u0011L½Tîß&\u0097\u001e\u008bf\u0017þÞ0¦7 äÚËI\u0001U\u008e?ÜÓ]\b¾ï\u001dù\u000b".length();
      char var9 = 28;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 34;
                     case 1 -> 126;
                     case 2 -> 41;
                     case 3 -> 15;
                     case 4 -> 22;
                     case 5 -> 29;
                     default -> 126;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     c = new String[4];
                     long var0 = 142683432869L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = ">Íää\u009aên+é®×\\\u0088ÕÑü\u000b\u0099\u0003.SÿQÁ";
                     int var5 = ">Íää\u009aên+é®×\\\u0088ÕÑü\u000b\u0099\u0003.SÿQÁ".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var47 = (
                              ((long)var7[0] & 255L) << 56
                                 | ((long)var7[1] & 255L) << 48
                                 | ((long)var7[2] & 255L) << 40
                                 | ((long)var7[3] & 255L) << 32
                                 | ((long)var7[4] & 255L) << 24
                                 | ((long)var7[5] & 255L) << 16
                                 | ((long)var7[6] & 255L) << 8
                                 | (long)var7[7] & 255L
                           )
                           ^ var0;
                        byte var46 = -1;
                        var6[var26] = var47;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  if (var11 >= var13.length) {
                     a = var13;
                     c = new String[3];
                     e = new long[0];
                     f = new Integer[0];
                     break label61;
                  }
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "'~suÐ\u0013éEä5äÌ\u001cÌ{e\u008e\bd¶çõÔ\u009b:Ò\\\u001ba\u0014ÃÿI\u008b+¿2å>Ài\u008d \u009fÌØL¶¼å\u0000Ã¶Î3";
                  var12 = "'~suÐ\u0013éEä5äÌ\u001cÌ{e\u008e\bd¶çõÔ\u009b:Ò\\\u001ba\u0014ÃÿI\u008b+¿2å>Ài\u008d \u009fÌØL¶¼å\u0000Ã¶Î3".length();
                  var9 = 27;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -7368) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 103;
            case 1 -> 136;
            case 2 -> 23;
            case 3 -> 224;
            case 4 -> 222;
            case 5 -> 187;
            case 6 -> 192;
            case 7 -> 188;
            case 8 -> 236;
            case 9 -> 38;
            case 10 -> 22;
            case 11 -> 129;
            case 12 -> 144;
            case 13 -> 14;
            case 14 -> 92;
            case 15 -> 163;
            case 16 -> 140;
            case 17 -> 233;
            case 18 -> 21;
            case 19 -> 60;
            case 20 -> 44;
            case 21 -> 134;
            case 22 -> 41;
            case 23 -> 11;
            case 24 -> 250;
            case 25 -> 27;
            case 26 -> 123;
            case 27 -> 235;
            case 28 -> 50;
            case 29 -> 87;
            case 30 -> 83;
            case 31 -> 249;
            case 32 -> 177;
            case 33 -> 106;
            case 34 -> 114;
            case 35 -> 157;
            case 36 -> 108;
            case 37 -> 223;
            case 38 -> 53;
            case 39 -> 151;
            case 40 -> 33;
            case 41 -> 219;
            case 42 -> 85;
            case 43 -> 226;
            case 44 -> 122;
            case 45 -> 36;
            case 46 -> 120;
            case 47 -> 46;
            case 48 -> 162;
            case 49 -> 153;
            case 50 -> 12;
            case 51 -> 198;
            case 52 -> 24;
            case 53 -> 206;
            case 54 -> 215;
            case 55 -> 32;
            case 56 -> 62;
            case 57 -> 93;
            case 58 -> 246;
            case 59 -> 5;
            case 60 -> 145;
            case 61 -> 26;
            case 62 -> 102;
            case 63 -> 119;
            case 64 -> 82;
            case 65 -> 55;
            case 66 -> 201;
            case 67 -> 190;
            case 68 -> 214;
            case 69 -> 48;
            case 70 -> 9;
            case 71 -> 111;
            case 72 -> 255;
            case 73 -> 98;
            case 74 -> 124;
            case 75 -> 209;
            case 76 -> 15;
            case 77 -> 94;
            case 78 -> 104;
            case 79 -> 210;
            case 80 -> 52;
            case 81 -> 230;
            case 82 -> 13;
            case 83 -> 242;
            case 84 -> 125;
            case 85 -> 65;
            case 86 -> 173;
            case 87 -> 39;
            case 88 -> 0;
            case 89 -> 16;
            case 90 -> 146;
            case 91 -> 7;
            case 92 -> 217;
            case 93 -> 118;
            case 94 -> 35;
            case 95 -> 34;
            case 96 -> 231;
            case 97 -> 176;
            case 98 -> 113;
            case 99 -> 171;
            case 100 -> 229;
            case 101 -> 168;
            case 102 -> 234;
            case 103 -> 181;
            case 104 -> 228;
            case 105 -> 49;
            case 106 -> 156;
            case 107 -> 175;
            case 108 -> 169;
            case 109 -> 90;
            case 110 -> 202;
            case 111 -> 135;
            case 112 -> 58;
            case 113 -> 86;
            case 114 -> 227;
            case 115 -> 241;
            case 116 -> 25;
            case 117 -> 6;
            case 118 -> 47;
            case 119 -> 203;
            case 120 -> 212;
            case 121 -> 172;
            case 122 -> 200;
            case 123 -> 131;
            case 124 -> 95;
            case 125 -> 80;
            case 126 -> 247;
            case 127 -> 42;
            case 128 -> 81;
            case 129 -> 155;
            case 130 -> 139;
            case 131 -> 141;
            case 132 -> 40;
            case 133 -> 143;
            case 134 -> 158;
            case 135 -> 243;
            case 136 -> 154;
            case 137 -> 159;
            case 138 -> 174;
            case 139 -> 61;
            case 140 -> 167;
            case 141 -> 10;
            case 142 -> 88;
            case 143 -> 207;
            case 144 -> 112;
            case 145 -> 225;
            case 146 -> 70;
            case 147 -> 245;
            case 148 -> 193;
            case 149 -> 220;
            case 150 -> 116;
            case 151 -> 68;
            case 152 -> 152;
            case 153 -> 161;
            case 154 -> 130;
            case 155 -> 109;
            case 156 -> 57;
            case 157 -> 239;
            case 158 -> 37;
            case 159 -> 1;
            case 160 -> 89;
            case 161 -> 179;
            case 162 -> 180;
            case 163 -> 117;
            case 164 -> 189;
            case 165 -> 71;
            case 166 -> 252;
            case 167 -> 66;
            case 168 -> 128;
            case 169 -> 253;
            case 170 -> 194;
            case 171 -> 73;
            case 172 -> 213;
            case 173 -> 77;
            case 174 -> 197;
            case 175 -> 251;
            case 176 -> 19;
            case 177 -> 164;
            case 178 -> 178;
            case 179 -> 97;
            case 180 -> 199;
            case 181 -> 74;
            case 182 -> 99;
            case 183 -> 91;
            case 184 -> 45;
            case 185 -> 184;
            case 186 -> 232;
            case 187 -> 18;
            case 188 -> 205;
            case 189 -> 115;
            case 190 -> 110;
            case 191 -> 208;
            case 192 -> 218;
            case 193 -> 196;
            case 194 -> 132;
            case 195 -> 4;
            case 196 -> 165;
            case 197 -> 29;
            case 198 -> 30;
            case 199 -> 182;
            case 200 -> 51;
            case 201 -> 183;
            case 202 -> 69;
            case 203 -> 166;
            case 204 -> 17;
            case 205 -> 64;
            case 206 -> 148;
            case 207 -> 149;
            case 208 -> 126;
            case 209 -> 204;
            case 210 -> 101;
            case 211 -> 221;
            case 212 -> 142;
            case 213 -> 20;
            case 214 -> 160;
            case 215 -> 185;
            case 216 -> 56;
            case 217 -> 100;
            case 218 -> 137;
            case 219 -> 244;
            case 220 -> 138;
            case 221 -> 133;
            case 222 -> 96;
            case 223 -> 28;
            case 224 -> 75;
            case 225 -> 31;
            case 226 -> 216;
            case 227 -> 195;
            case 228 -> 79;
            case 229 -> 254;
            case 230 -> 2;
            case 231 -> 107;
            case 232 -> 43;
            case 233 -> 121;
            case 234 -> 54;
            case 235 -> 8;
            case 236 -> 238;
            case 237 -> 191;
            case 238 -> 76;
            case 239 -> 84;
            case 240 -> 59;
            case 241 -> 248;
            case 242 -> 67;
            case 243 -> 105;
            case 244 -> 186;
            case 245 -> 72;
            case 246 -> 211;
            case 247 -> 237;
            case 248 -> 3;
            case 249 -> 127;
            case 250 -> 78;
            case 251 -> 240;
            case 252 -> 63;
            case 253 -> 170;
            case 254 -> 147;
            default -> 150;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30976;
      if (var3 < 0 || var3 >= f.length) return 0;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
