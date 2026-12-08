package dev.purxiy.features.hitsplash;

import dev.purxiy.ui.theme.ThemeUniforms;
import java.util.List;
import java.util.Map;

public final class HitsplashCustom {
   public static final String q;
   public static final Map<String, String> w;
   static final HitsplashCustom V;
   static final HitsplashCustom Z;
   static final HitsplashCustom X;
   public static final String J;
   static final List<HitsplashCustom> P;
   private static int f;
   private static HitsplashCustom i;
   private static HitsplashCustom h;
   final String C;
   public final int F;
   public final int k;
   public final int D;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private HitsplashCustom(String var1, int var2, int var3, int var4) {
      this.C = var1;
      this.F = var2;
      this.k = var3;
      this.D = var4;
   }

   public static String[] names() {
      String[] var2 = new String[P.size() + 1];

      for (int var3 = 0; var3 < P.size(); var3++) {
         var2[var3] = P.get(var3).C;
      }

      int var10001 = P.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static HitsplashCustom resolve(String var0, int var1) {
      long var2 = 85020132353184L;
      long var10001 = var2 ^ 13379397315421L;
      int var4 = (int)((var2 ^ 13379397315421L) >>> 48);
      int var5 = (int)((var2 ^ 13379397315421L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var2 ^ 10740596207609L;
      var0 = w.getOrDefault(var0, var0);
      if (!var0.equals(V.C) && !var0.equals(Z.C)) {
         for (HitsplashCustom var10 : P) {
            if (var10.C.equals(var0)) {
               return var10;
            }
         }

         return y(var7, var1);
      } else {
         if (f != ThemeUniforms.generation()) {
            f = ThemeUniforms.generation();
            i = H(V, (short)var4, var5, (short)var6);
            h = H(Z, (short)var4, var5, (short)var6);
         }

         return var0.equals(V.C) ? i : h;
      }
   }

   private static HitsplashCustom H(HitsplashCustom var0, short var1, int var2, short var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      return new HitsplashCustom(
         var0.C,
         ThemeUniforms.tint(a(13406, 2130690535972947760L ^ var4) | var0.F) & a(1757, 4198813630649300400L ^ var4),
         ThemeUniforms.tint(a(3612, 1717012815947791731L ^ var4) | var0.k) & a(32470, 1219523642391236026L ^ var4),
         ThemeUniforms.tint(a(3612, 1717012815947791731L ^ var4) | var0.D) & a(32470, 1219523642391236026L ^ var4)
      );
   }

   private static HitsplashCustom y(long var0, int var2) {
      long var3 = var0 ^ 119559984093630L;
      float[] var5 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.rgbToHsv(var2);
      int var6 = j(var3, var5[0] - 0.035F, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = j(var3, var5[0] + 0.06F, var5[1] * 0.9F, var5[2]);
      short var10005 = 32470;
      long var10006 = 1219520732161706270L ^ var0;
      return new HitsplashCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int j(long var0, float var2, float var3, float var4) {
      int var10000 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.hsvToRgb(var2 - (float)Math.floor((double)var2), var3, var4);
      short var10001 = 32470;
      long var10002 = 1219621282616217760L ^ var0;
      return var10000 & 16777215;
   }
   static {
      long var13 = 99636148782187L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "\u0005ä-\u009a²£\u0006\u0091Õ¿¼àg\u0006N\u0085D¶\u009f&\u0006Þ±\u0004õ\u0084d\u0006tö!\u0011\u0007a\u0006¹ºè\u0094\u0019H\u0005!è\n,\u0093";
      int var10 = "\u0005ä-\u009a²£\u0006\u0091Õ¿¼àg\u0006N\u0085D¶\u009f&\u0006Þ±\u0004õ\u0084d\u0006tö!\u0011\u0007a\u0006¹ºè\u0094\u0019H\u0005!è\n,\u0093"
         .length();
      char var7 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var40;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var40 = var24;
               int _vf_len_1 = var10003;
               char[] var57;
               int var10004;
               if (var10003 <= 1) {
                  var57 = var24;
                  var10004 = var12;
               } else {
                  var40 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var57 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var57[var10004] = (char)(var57[var10004] ^ switch (var12 % 7) {
                     case 0 -> 52;
                     case 1 -> 56;
                     case 2 -> 1;
                     case 3 -> 107;
                     case 4 -> 86;
                     case 5 -> 32;
                     default -> 63;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var57 = var40;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var57 = var40;
                     var10004 = var12;
                  }
               }
            }

            String var64 = new String(var40).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var64;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[9];
                     int var19 = 1497457229;
                     var10001 = -1497436438;
                     int var46 = (int)var13;
                     J = "Custom";
                     int var20 = 1497457224;
                     var10001 = 1497439099;
                     int var47 = (int)var13;
                     q = "Accent";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "zùH\u0093\u0005¥\u0001ÙG\u0007\"âª¥ùÓ";
                     int var3 = "zùH\u0093\u0005¥\u0001ÙG\u0007\"âª¥ùÓ".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var33 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var33 = var1++;
                        long var48 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var65 = -1;

                        while (true) {
                           long var72 = var48 ^ var13;
                           switch (var65) {
                              case 0:
                                 var21[var33] = var72;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[4];
                                    int var22 = 1497474750 - 17534;
                                    var33 = -1497474750 - -25498;
                                    int var50 = (int)var13;
                                    var33 = 1497474750 - 17524;
                                    int var51 = -1497474750 - -((char)-26051);
                                    int var67 = (int)var13;
                                    w = Map.of("Lilac", "Accent");
                                    int var52 = 1497474750 - 17525;
                                    int var68 = 1497474750 - 16802;
                                    int var73 = (int)var13;
                                    V = new HitsplashCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 1497474750 - 17522;
                                    int var69 = 1497474750 - 13015;
                                    int var74 = (int)var13;
                                    Z = new HitsplashCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 1497474750 - 17520;
                                    int var70 = 1497474750 - (char)-26580;
                                    int var75 = (int)var13;
                                    X = new HitsplashCustom("Dream", 16758499, 12890367, 10404095);
                                    P = List.of(V, Z, X);
                                    f = Integer.MIN_VALUE;
                                    i = V;
                                    h = Z;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "µcËi×íöåj\fó=$EÌ¦";
                                 var3 = "µcËi×íöåj\fó=$EÌ¦".length();
                                 var0 = 0;
                           }

                           int var35 = var0;
                           var0 += 8;
                           var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var33 = var1++;
                           var48 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var65 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     a = var11;
                     b = new String[9];
                     J = "Custom";
                     q = "Accent";
                     c = new long[4];
                     d = new Integer[4];
                     w = Map.of("Lilac", "Accent");
                     V = new HitsplashCustom("Accent", 13481727, 11306751, 15442687);
                     Z = new HitsplashCustom("Purxiy", 9854207, 12607999, 16740054);
                     X = new HitsplashCustom("Dream", 16758499, 12890367, 10404095);
                     P = List.of(V, Z, X);
                     f = Integer.MIN_VALUE;
                     i = V;
                     h = Z;
                     break label70;
                  }
                  var11[var9++] = var64;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "{\b°Â\u0012\u0082\u0005\u0004ì®Ô!";
                  var10 = "{\b°Â\u0012\u0082\u0005\u0004ì®Ô!".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 9763) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 175;
            case 1 -> 248;
            case 2 -> 240;
            case 3 -> 222;
            case 4 -> 65;
            case 5 -> 24;
            case 6 -> 60;
            case 7 -> 171;
            case 8 -> 36;
            case 9 -> 134;
            case 10 -> 143;
            case 11 -> 119;
            case 12 -> 255;
            case 13 -> 209;
            case 14 -> 74;
            case 15 -> 178;
            case 16 -> 92;
            case 17 -> 202;
            case 18 -> 251;
            case 19 -> 0;
            case 20 -> 64;
            case 21 -> 168;
            case 22 -> 130;
            case 23 -> 245;
            case 24 -> 191;
            case 25 -> 117;
            case 26 -> 221;
            case 27 -> 197;
            case 28 -> 3;
            case 29 -> 174;
            case 30 -> 75;
            case 31 -> 214;
            case 32 -> 83;
            case 33 -> 150;
            case 34 -> 104;
            case 35 -> 177;
            case 36 -> 108;
            case 37 -> 135;
            case 38 -> 125;
            case 39 -> 88;
            case 40 -> 70;
            case 41 -> 94;
            case 42 -> 184;
            case 43 -> 113;
            case 44 -> 42;
            case 45 -> 247;
            case 46 -> 244;
            case 47 -> 62;
            case 48 -> 59;
            case 49 -> 160;
            case 50 -> 110;
            case 51 -> 228;
            case 52 -> 205;
            case 53 -> 138;
            case 54 -> 210;
            case 55 -> 46;
            case 56 -> 31;
            case 57 -> 163;
            case 58 -> 246;
            case 59 -> 145;
            case 60 -> 243;
            case 61 -> 118;
            case 62 -> 144;
            case 63 -> 126;
            case 64 -> 124;
            case 65 -> 84;
            case 66 -> 193;
            case 67 -> 218;
            case 68 -> 215;
            case 69 -> 239;
            case 70 -> 17;
            case 71 -> 67;
            case 72 -> 201;
            case 73 -> 123;
            case 74 -> 76;
            case 75 -> 89;
            case 76 -> 18;
            case 77 -> 121;
            case 78 -> 72;
            case 79 -> 8;
            case 80 -> 254;
            case 81 -> 7;
            case 82 -> 188;
            case 83 -> 235;
            case 84 -> 122;
            case 85 -> 41;
            case 86 -> 156;
            case 87 -> 198;
            case 88 -> 120;
            case 89 -> 129;
            case 90 -> 40;
            case 91 -> 5;
            case 92 -> 95;
            case 93 -> 212;
            case 94 -> 16;
            case 95 -> 51;
            case 96 -> 102;
            case 97 -> 39;
            case 98 -> 71;
            case 99 -> 101;
            case 100 -> 87;
            case 101 -> 158;
            case 102 -> 4;
            case 103 -> 23;
            case 104 -> 180;
            case 105 -> 137;
            case 106 -> 133;
            case 107 -> 182;
            case 108 -> 96;
            case 109 -> 224;
            case 110 -> 165;
            case 111 -> 140;
            case 112 -> 77;
            case 113 -> 219;
            case 114 -> 162;
            case 115 -> 220;
            case 116 -> 35;
            case 117 -> 9;
            case 118 -> 183;
            case 119 -> 190;
            case 120 -> 26;
            case 121 -> 93;
            case 122 -> 217;
            case 123 -> 230;
            case 124 -> 43;
            case 125 -> 128;
            case 126 -> 86;
            case 127 -> 10;
            case 128 -> 166;
            case 129 -> 97;
            case 130 -> 29;
            case 131 -> 151;
            case 132 -> 30;
            case 133 -> 223;
            case 134 -> 227;
            case 135 -> 55;
            case 136 -> 15;
            case 137 -> 199;
            case 138 -> 152;
            case 139 -> 12;
            case 140 -> 238;
            case 141 -> 179;
            case 142 -> 157;
            case 143 -> 6;
            case 144 -> 44;
            case 145 -> 159;
            case 146 -> 187;
            case 147 -> 226;
            case 148 -> 109;
            case 149 -> 204;
            case 150 -> 206;
            case 151 -> 181;
            case 152 -> 211;
            case 153 -> 58;
            case 154 -> 32;
            case 155 -> 213;
            case 156 -> 38;
            case 157 -> 14;
            case 158 -> 69;
            case 159 -> 45;
            case 160 -> 208;
            case 161 -> 68;
            case 162 -> 115;
            case 163 -> 99;
            case 164 -> 250;
            case 165 -> 147;
            case 166 -> 186;
            case 167 -> 105;
            case 168 -> 170;
            case 169 -> 61;
            case 170 -> 80;
            case 171 -> 148;
            case 172 -> 53;
            case 173 -> 225;
            case 174 -> 107;
            case 175 -> 253;
            case 176 -> 81;
            case 177 -> 154;
            case 178 -> 54;
            case 179 -> 131;
            case 180 -> 203;
            case 181 -> 176;
            case 182 -> 37;
            case 183 -> 189;
            case 184 -> 47;
            case 185 -> 57;
            case 186 -> 242;
            case 187 -> 172;
            case 188 -> 139;
            case 189 -> 111;
            case 190 -> 112;
            case 191 -> 194;
            case 192 -> 164;
            case 193 -> 161;
            case 194 -> 13;
            case 195 -> 236;
            case 196 -> 241;
            case 197 -> 100;
            case 198 -> 25;
            case 199 -> 231;
            case 200 -> 21;
            case 201 -> 22;
            case 202 -> 132;
            case 203 -> 195;
            case 204 -> 127;
            case 205 -> 56;
            case 206 -> 98;
            case 207 -> 149;
            case 208 -> 252;
            case 209 -> 146;
            case 210 -> 52;
            case 211 -> 50;
            case 212 -> 82;
            case 213 -> 28;
            case 214 -> 2;
            case 215 -> 142;
            case 216 -> 155;
            case 217 -> 233;
            case 218 -> 79;
            case 219 -> 229;
            case 220 -> 27;
            case 221 -> 90;
            case 222 -> 49;
            case 223 -> 232;
            case 224 -> 153;
            case 225 -> 103;
            case 226 -> 192;
            case 227 -> 78;
            case 228 -> 20;
            case 229 -> 106;
            case 230 -> 141;
            case 231 -> 234;
            case 232 -> 34;
            case 233 -> 207;
            case 234 -> 237;
            case 235 -> 136;
            case 236 -> 33;
            case 237 -> 216;
            case 238 -> 1;
            case 239 -> 167;
            case 240 -> 85;
            case 241 -> 249;
            case 242 -> 185;
            case 243 -> 63;
            case 244 -> 200;
            case 245 -> 73;
            case 246 -> 196;
            case 247 -> 169;
            case 248 -> 48;
            case 249 -> 66;
            case 250 -> 116;
            case 251 -> 19;
            case 252 -> 91;
            case 253 -> 11;
            case 254 -> 114;
            default -> 173;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15504;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
