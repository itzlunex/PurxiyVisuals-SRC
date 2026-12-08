package dev.purxiy.features.jumpcircles;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class JumpcirclesCustom {
   public static final String G;
   public static final Map<String, String> f;
   static final JumpcirclesCustom W;
   static final JumpcirclesCustom K;
   static final JumpcirclesCustom x;
   public static final String y;
   static final List<JumpcirclesCustom> N;
   private static int Q;
   private static JumpcirclesCustom R;
   private static JumpcirclesCustom k;
   final String E;
   public final int r;
   public final int h;
   public final int P;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private JumpcirclesCustom(String var1, int var2, int var3, int var4) {
      this.E = var1;
      this.r = var2;
      this.h = var3;
      this.P = var4;
   }

   public static String[] names() {
      String[] var2 = new String[N.size() + 1];

      for (int var3 = 0; var3 < N.size(); var3++) {
         var2[var3] = N.get(var3).E;
      }

      int var10001 = N.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static JumpcirclesCustom resolve(String var0, int var1) {
      long var2 = 99258914692055L;
      long var4 = (var2 ^ 49701201634264L) >>> 16;
      int var6 = (int)((var2 ^ 49701201634264L) << 48 >>> 48);
      long var7 = var2 ^ 49845891558647L;
      var0 = f.getOrDefault(var0, var0);
      if (!var0.equals(W.E) && !var0.equals(K.E)) {
         for (JumpcirclesCustom var10 : N) {
            if (var10.E.equals(var0)) {
               return var10;
            }
         }

         return C(var7, var1);
      } else {
         if (Q != ThemeUniforms.generation()) {
            Q = ThemeUniforms.generation();
            R = A(W, var4, (char)var6);
            k = A(K, var4, (char)var6);
         }

         return var0.equals(W.E) ? R : k;
      }
   }

   private static JumpcirclesCustom A(JumpcirclesCustom var0, long var1, char var3) {
      long var4 = var1 << 16 | (long)var3 << 48 >>> 48;
      return new JumpcirclesCustom(
         var0.E,
         ThemeUniforms.tint(a(4071, 2780109755525136051L ^ var4) | var0.r) & a(26441, 5883821925826762268L ^ var4),
         ThemeUniforms.tint(a(26940, 6406889874390882411L ^ var4) | var0.h) & a(26441, 5883821925826762268L ^ var4),
         ThemeUniforms.tint(a(26940, 6406889874390882411L ^ var4) | var0.P) & a(26441, 5883821925826762268L ^ var4)
      );
   }

   private static JumpcirclesCustom C(long var0, int var2) {
      int var3 = (int)((var0 ^ 55390058955377L) >>> 32);
      long var4 = (var0 ^ 55390058955377L) << 32 >>> 32;
      float[] var6 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.rgbToHsv(var2);
      int var7 = T(var6[0] - 0.035F, var6[1] * 0.72F, Math.min(1.0F, var6[2] * 1.08F), var3, var4);
      int var8 = T(var6[0] + 0.06F, var6[1] * 0.9F, var6[2], var3, var4);
      short var10005 = 24790;
      long var10006 = 8331281979704352431L ^ var0;
      return new JumpcirclesCustom("Custom", var7, var2 & 16777215, var8);
   }

   private static int T(float var0, float var1, float var2, int var3, long var4) {
      long var6 = (long)var3 << 32 | var4 << 32 >>> 32;
      return dev.purxiy.loader.fabric.bridge.MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var1, var2) & a(26441, 5883876879128714050L ^ var6);
   }
   static {
      long var13 = 117399747982523L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "8áðh:å\u0006P\u0018¯\u0092Â\u0090\u0006)ôÒÊ~±\u0006\u00030Å\u0097\u008f0\u0006\u0093Ç×iÍï\u0006ÖÚ\u000fÆñ\u0083\u0006\u000f\"\u0016\u0010æê";
      int var10 = "8áðh:å\u0006P\u0018¯\u0092Â\u0090\u0006)ôÒÊ~±\u0006\u00030Å\u0097\u008f0\u0006\u0093Ç×iÍï\u0006ÖÚ\u000fÆñ\u0083\u0006\u000f\"\u0016\u0010æê"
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
                     case 0 -> 116;
                     case 1 -> 49;
                     case 2 -> 115;
                     case 3 -> 24;
                     case 4 -> 43;
                     case 5 -> 86;
                     default -> 100;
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
                     int var19 = -1111899991;
                     var10001 = -1111884193;
                     int var46 = (int)var13;
                     G = "Accent";
                     int var20 = -1111899992;
                     var10001 = -1111907495;
                     int var47 = (int)var13;
                     y = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "|ÈV\u0090\u0089uÔßÊÃµ+«¬¢Ë";
                     int var3 = "|ÈV\u0090\u0089uÔßÊÃµ+«¬¢Ë".length();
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
                                    int var22 = -1111866810 + -((char)-32360);
                                    var33 = 1111866810 + 24584;
                                    int var50 = (int)var13;
                                    var33 = -1111866810 + -((char)-32357);
                                    int var51 = -1111866810 + -23690;
                                    int var67 = (int)var13;
                                    f = Map.of("Lilac", "Accent");
                                    int var52 = -1111866810 + -((char)-32361);
                                    int var68 = -1111866810 + -((char)-31721);
                                    int var73 = (int)var13;
                                    W = new JumpcirclesCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -1111866810 + -((char)-32358);
                                    int var69 = -1111866810 + -((char)-26946);
                                    int var74 = (int)var13;
                                    K = new JumpcirclesCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -1111866810 + -((char)-32347);
                                    int var70 = -1111866810 + -((char)-28186);
                                    int var75 = (int)var13;
                                    x = new JumpcirclesCustom("Dream", 16758499, 12890367, 10404095);
                                    N = List.of(W, K, x);
                                    Q = Integer.MIN_VALUE;
                                    R = W;
                                    k = K;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "jñEÞ\u0012\u0018¥W\bõJ¿\u0001Ä2\u0007";
                                 var3 = "jñEÞ\u0012\u0018¥W\bõJ¿\u0001Ä2\u0007".length();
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
                  var11[var9++] = var64;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "Ù\u0089o**\u0005É¡mWL";
                  var10 = "Ù\u0089o**\u0005É¡mWL".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -19438) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 221;
            case 1 -> 83;
            case 2 -> 89;
            case 3 -> 104;
            case 4 -> 67;
            case 5 -> 1;
            case 6 -> 120;
            case 7 -> 200;
            case 8 -> 118;
            case 9 -> 193;
            case 10 -> 78;
            case 11 -> 169;
            case 12 -> 47;
            case 13 -> 105;
            case 14 -> 243;
            case 15 -> 27;
            case 16 -> 181;
            case 17 -> 116;
            case 18 -> 236;
            case 19 -> 16;
            case 20 -> 110;
            case 21 -> 194;
            case 22 -> 131;
            case 23 -> 150;
            case 24 -> 119;
            case 25 -> 52;
            case 26 -> 216;
            case 27 -> 15;
            case 28 -> 186;
            case 29 -> 174;
            case 30 -> 129;
            case 31 -> 234;
            case 32 -> 203;
            case 33 -> 48;
            case 34 -> 219;
            case 35 -> 210;
            case 36 -> 123;
            case 37 -> 148;
            case 38 -> 85;
            case 39 -> 55;
            case 40 -> 50;
            case 41 -> 63;
            case 42 -> 41;
            case 43 -> 230;
            case 44 -> 205;
            case 45 -> 17;
            case 46 -> 176;
            case 47 -> 30;
            case 48 -> 23;
            case 49 -> 122;
            case 50 -> 130;
            case 51 -> 64;
            case 52 -> 231;
            case 53 -> 35;
            case 54 -> 21;
            case 55 -> 164;
            case 56 -> 12;
            case 57 -> 248;
            case 58 -> 147;
            case 59 -> 217;
            case 60 -> 5;
            case 61 -> 137;
            case 62 -> 212;
            case 63 -> 37;
            case 64 -> 146;
            case 65 -> 134;
            case 66 -> 101;
            case 67 -> 24;
            case 68 -> 225;
            case 69 -> 192;
            case 70 -> 141;
            case 71 -> 26;
            case 72 -> 201;
            case 73 -> 189;
            case 74 -> 171;
            case 75 -> 100;
            case 76 -> 215;
            case 77 -> 68;
            case 78 -> 197;
            case 79 -> 142;
            case 80 -> 22;
            case 81 -> 126;
            case 82 -> 92;
            case 83 -> 155;
            case 84 -> 76;
            case 85 -> 84;
            case 86 -> 114;
            case 87 -> 220;
            case 88 -> 170;
            case 89 -> 167;
            case 90 -> 175;
            case 91 -> 202;
            case 92 -> 206;
            case 93 -> 235;
            case 94 -> 124;
            case 95 -> 69;
            case 96 -> 62;
            case 97 -> 165;
            case 98 -> 223;
            case 99 -> 222;
            case 100 -> 59;
            case 101 -> 249;
            case 102 -> 151;
            case 103 -> 33;
            case 104 -> 145;
            case 105 -> 77;
            case 106 -> 252;
            case 107 -> 14;
            case 108 -> 70;
            case 109 -> 166;
            case 110 -> 138;
            case 111 -> 66;
            case 112 -> 115;
            case 113 -> 57;
            case 114 -> 43;
            case 115 -> 113;
            case 116 -> 42;
            case 117 -> 178;
            case 118 -> 247;
            case 119 -> 31;
            case 120 -> 136;
            case 121 -> 251;
            case 122 -> 98;
            case 123 -> 90;
            case 124 -> 112;
            case 125 -> 160;
            case 126 -> 190;
            case 127 -> 207;
            case 128 -> 241;
            case 129 -> 58;
            case 130 -> 38;
            case 131 -> 20;
            case 132 -> 173;
            case 133 -> 88;
            case 134 -> 0;
            case 135 -> 71;
            case 136 -> 208;
            case 137 -> 25;
            case 138 -> 128;
            case 139 -> 196;
            case 140 -> 6;
            case 141 -> 19;
            case 142 -> 211;
            case 143 -> 199;
            case 144 -> 144;
            case 145 -> 233;
            case 146 -> 97;
            case 147 -> 96;
            case 148 -> 184;
            case 149 -> 188;
            case 150 -> 51;
            case 151 -> 109;
            case 152 -> 154;
            case 153 -> 245;
            case 154 -> 182;
            case 155 -> 250;
            case 156 -> 18;
            case 157 -> 244;
            case 158 -> 46;
            case 159 -> 238;
            case 160 -> 153;
            case 161 -> 125;
            case 162 -> 65;
            case 163 -> 107;
            case 164 -> 7;
            case 165 -> 179;
            case 166 -> 254;
            case 167 -> 3;
            case 168 -> 183;
            case 169 -> 40;
            case 170 -> 127;
            case 171 -> 60;
            case 172 -> 74;
            case 173 -> 152;
            case 174 -> 214;
            case 175 -> 239;
            case 176 -> 9;
            case 177 -> 61;
            case 178 -> 172;
            case 179 -> 209;
            case 180 -> 139;
            case 181 -> 53;
            case 182 -> 39;
            case 183 -> 86;
            case 184 -> 73;
            case 185 -> 36;
            case 186 -> 80;
            case 187 -> 117;
            case 188 -> 10;
            case 189 -> 226;
            case 190 -> 177;
            case 191 -> 91;
            case 192 -> 246;
            case 193 -> 94;
            case 194 -> 168;
            case 195 -> 132;
            case 196 -> 228;
            case 197 -> 111;
            case 198 -> 143;
            case 199 -> 240;
            case 200 -> 204;
            case 201 -> 56;
            case 202 -> 218;
            case 203 -> 187;
            case 204 -> 180;
            case 205 -> 8;
            case 206 -> 198;
            case 207 -> 162;
            case 208 -> 255;
            case 209 -> 229;
            case 210 -> 213;
            case 211 -> 232;
            case 212 -> 106;
            case 213 -> 54;
            case 214 -> 11;
            case 215 -> 13;
            case 216 -> 34;
            case 217 -> 93;
            case 218 -> 161;
            case 219 -> 44;
            case 220 -> 102;
            case 221 -> 191;
            case 222 -> 81;
            case 223 -> 158;
            case 224 -> 4;
            case 225 -> 79;
            case 226 -> 45;
            case 227 -> 237;
            case 228 -> 157;
            case 229 -> 159;
            case 230 -> 32;
            case 231 -> 29;
            case 232 -> 103;
            case 233 -> 49;
            case 234 -> 163;
            case 235 -> 28;
            case 236 -> 156;
            case 237 -> 121;
            case 238 -> 108;
            case 239 -> 224;
            case 240 -> 75;
            case 241 -> 149;
            case 242 -> 253;
            case 243 -> 140;
            case 244 -> 95;
            case 245 -> 82;
            case 246 -> 72;
            case 247 -> 133;
            case 248 -> 87;
            case 249 -> 135;
            case 250 -> 242;
            case 251 -> 185;
            case 252 -> 2;
            case 253 -> 99;
            case 254 -> 227;
            default -> 195;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18776;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
