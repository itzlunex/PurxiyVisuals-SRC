package dev.purxiy.features.fire;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class FireCustom {
   public static final String o;
   public static final Map<String, String> l;
   static final FireCustom y;
   static final FireCustom e;
   static final FireCustom t;
   public static final String n;
   static final List<FireCustom> v;
   private static int Y;
   private static FireCustom i;
   private static FireCustom N;
   final String E;
   public final int F;
   public final int c;
   public final int g;
   public static int p;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] f;

   private FireCustom(String var1, int var2, int var3, int var4) {
      this.E = var1;
      this.F = var2;
      this.c = var3;
      this.g = var4;
   }

   public static String[] names() {
      String[] var2 = new String[v.size() + 1];

      for (int var3 = 0; var3 < v.size(); var3++) {
         var2[var3] = v.get(var3).E;
      }

      int var10001 = v.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static FireCustom resolve(String var0, int var1) {
      long var2 = 136538702525668L;
      long var4 = var2 ^ 29529094275369L;
      long var10001 = var2 ^ 97053810423776L;
      int var6 = (int)((var2 ^ 97053810423776L) >>> 48);
      int var7 = (int)((var2 ^ 97053810423776L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      var0 = l.getOrDefault(var0, var0);
      if (!var0.equals(y.E) && !var0.equals(e.E)) {
         for (FireCustom var10 : v) {
            if (var10.E.equals(var0)) {
               return var10;
            }
         }

         return T(var1, var4);
      } else {
         if (Y != dev.purxiy.ui.theme.ThemeUniforms.generation()) {
            Y = dev.purxiy.ui.theme.ThemeUniforms.generation();
            i = z(y, (char)var6, (char)var7, var8);
            N = z(e, (char)var6, (char)var7, var8);
         }

         return var0.equals(y.E) ? i : N;
      }
   }

   private static FireCustom z(FireCustom var0, char var1, char var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      return new FireCustom(
         var0.E,
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(16864, 5467850033537783390L ^ var4) | var0.F) & a(22780, 33467049724972864L ^ var4),
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(19703, 7688497639111007050L ^ var4) | var0.c) & a(22780, 33467049724972864L ^ var4),
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(19703, 7688497639111007050L ^ var4) | var0.g) & a(22780, 33467049724972864L ^ var4)
      );
   }

   private static FireCustom T(int var0, long var1) {
      long var3 = var1 ^ 122486903467248L;
      float[] var5 = MixinHelper_R.rgbToHsv(var0);
      int var6 = a(var5[0] - 0.035F, var3, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = a(var5[0] + 0.06F, var3, var5[1] * 0.9F, var5[2]);
      short var10005 = 22780;
      long var10006 = 33394937924008329L ^ var1;
      return new FireCustom("Custom", var6, var0 & 16777215, var7);
   }

   private static int a(float var0, long var1, float var3, float var4) {
      int var10000 = MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var3, var4);
      short var10001 = 16341;
      long var10002 = 7354574012521919059L ^ var1;
      return var10000 & 16777215;
   }
   static {
      long var13 = 16227080940255L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "S-\u001bkæ\u0016\u0005zÿ¿Ï\u0083\u0006»~$È5Ñ\u0006l¨Þ\u0012j\u008a\u0005Á]ÈãK\u0006Nf\u009aËâ±\u0006\u0081\u00041B\u0084ª";
      int var10 = "S-\u001bkæ\u0016\u0005zÿ¿Ï\u0083\u0006»~$È5Ñ\u0006l¨Þ\u0012j\u008a\u0005Á]ÈãK\u0006Nf\u009aËâ±\u0006\u0081\u00041B\u0084ª".length();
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
                     case 0 -> 123;
                     case 1 -> 33;
                     case 2 -> 54;
                     case 3 -> 73;
                     case 4 -> 22;
                     case 5 -> 92;
                     default -> 23;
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
                     int var19 = -694500770;
                     var10001 = 694515581;
                     int var46 = (int)var13;
                     o = "Accent";
                     int var20 = -694500773;
                     var10001 = 694486886;
                     int var47 = (int)var13;
                     n = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "³»JÃ ùr\u0091?O¢0î+\u0019d";
                     int var3 = "³»JÃ ùr\u0091?O¢0î+\u0019d".length();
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
                                    d = var4;
                                    f = new Integer[4];
                                    int var22 = -694539930 - -((char)-26382);
                                    var33 = -694539930 - -((char)-21862);
                                    int var50 = (int)var13;
                                    var33 = -694539930 - -((char)-26375);
                                    int var51 = 694539930 - 31895;
                                    int var67 = (int)var13;
                                    l = Map.of("Lilac", "Accent");
                                    int var52 = -694539930 - -((char)-26381);
                                    int var68 = -694539930 - -22462;
                                    int var73 = (int)var13;
                                    y = new FireCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -694539930 - -((char)-26378);
                                    int var69 = 694539930 - (char)-26160;
                                    int var74 = (int)var13;
                                    e = new FireCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -694539930 - -((char)-26377);
                                    int var70 = 694539930 - 24433;
                                    int var75 = (int)var13;
                                    t = new FireCustom("Dream", 16758499, 12890367, 10404095);
                                    v = List.of(y, e, t);
                                    Y = Integer.MIN_VALUE;
                                    i = y;
                                    N = e;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "½à\u009aÚ\u009c\u0084~N;7Ç.\u001d}ÿ\u0085";
                                 var3 = "½à\u009aÚ\u009c\u0084~N;7Ç.\u001d}ÿ\u0085".length();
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

                  var8 = "3+g§N\u0016\u0006Yg*.ç'";
                  var10 = "3+g§N\u0016\u0006Yg*.ç'".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -6013) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 123;
            case 1 -> 177;
            case 2 -> 75;
            case 3 -> 184;
            case 4 -> 176;
            case 5 -> 108;
            case 6 -> 151;
            case 7 -> 18;
            case 8 -> 215;
            case 9 -> 182;
            case 10 -> 24;
            case 11 -> 137;
            case 12 -> 250;
            case 13 -> 136;
            case 14 -> 68;
            case 15 -> 64;
            case 16 -> 208;
            case 17 -> 70;
            case 18 -> 255;
            case 19 -> 223;
            case 20 -> 241;
            case 21 -> 197;
            case 22 -> 51;
            case 23 -> 134;
            case 24 -> 124;
            case 25 -> 93;
            case 26 -> 152;
            case 27 -> 34;
            case 28 -> 237;
            case 29 -> 54;
            case 30 -> 183;
            case 31 -> 103;
            case 32 -> 36;
            case 33 -> 251;
            case 34 -> 111;
            case 35 -> 105;
            case 36 -> 40;
            case 37 -> 85;
            case 38 -> 43;
            case 39 -> 190;
            case 40 -> 157;
            case 41 -> 76;
            case 42 -> 39;
            case 43 -> 117;
            case 44 -> 163;
            case 45 -> 46;
            case 46 -> 107;
            case 47 -> 220;
            case 48 -> 242;
            case 49 -> 249;
            case 50 -> 244;
            case 51 -> 253;
            case 52 -> 141;
            case 53 -> 135;
            case 54 -> 77;
            case 55 -> 11;
            case 56 -> 56;
            case 57 -> 9;
            case 58 -> 116;
            case 59 -> 48;
            case 60 -> 102;
            case 61 -> 13;
            case 62 -> 162;
            case 63 -> 29;
            case 64 -> 128;
            case 65 -> 126;
            case 66 -> 28;
            case 67 -> 235;
            case 68 -> 57;
            case 69 -> 199;
            case 70 -> 217;
            case 71 -> 27;
            case 72 -> 174;
            case 73 -> 91;
            case 74 -> 118;
            case 75 -> 239;
            case 76 -> 6;
            case 77 -> 58;
            case 78 -> 84;
            case 79 -> 22;
            case 80 -> 41;
            case 81 -> 205;
            case 82 -> 66;
            case 83 -> 99;
            case 84 -> 17;
            case 85 -> 188;
            case 86 -> 19;
            case 87 -> 145;
            case 88 -> 71;
            case 89 -> 133;
            case 90 -> 120;
            case 91 -> 196;
            case 92 -> 86;
            case 93 -> 74;
            case 94 -> 148;
            case 95 -> 245;
            case 96 -> 65;
            case 97 -> 88;
            case 98 -> 115;
            case 99 -> 218;
            case 100 -> 247;
            case 101 -> 80;
            case 102 -> 165;
            case 103 -> 171;
            case 104 -> 198;
            case 105 -> 113;
            case 106 -> 83;
            case 107 -> 193;
            case 108 -> 125;
            case 109 -> 219;
            case 110 -> 195;
            case 111 -> 212;
            case 112 -> 37;
            case 113 -> 55;
            case 114 -> 175;
            case 115 -> 153;
            case 116 -> 14;
            case 117 -> 186;
            case 118 -> 156;
            case 119 -> 159;
            case 120 -> 81;
            case 121 -> 140;
            case 122 -> 189;
            case 123 -> 100;
            case 124 -> 106;
            case 125 -> 206;
            case 126 -> 5;
            case 127 -> 4;
            case 128 -> 221;
            case 129 -> 216;
            case 130 -> 150;
            case 131 -> 231;
            case 132 -> 35;
            case 133 -> 226;
            case 134 -> 1;
            case 135 -> 252;
            case 136 -> 204;
            case 137 -> 16;
            case 138 -> 146;
            case 139 -> 127;
            case 140 -> 201;
            case 141 -> 224;
            case 142 -> 69;
            case 143 -> 82;
            case 144 -> 131;
            case 145 -> 110;
            case 146 -> 155;
            case 147 -> 38;
            case 148 -> 169;
            case 149 -> 21;
            case 150 -> 222;
            case 151 -> 207;
            case 152 -> 97;
            case 153 -> 62;
            case 154 -> 45;
            case 155 -> 32;
            case 156 -> 60;
            case 157 -> 234;
            case 158 -> 203;
            case 159 -> 213;
            case 160 -> 26;
            case 161 -> 42;
            case 162 -> 229;
            case 163 -> 53;
            case 164 -> 12;
            case 165 -> 59;
            case 166 -> 170;
            case 167 -> 236;
            case 168 -> 158;
            case 169 -> 179;
            case 170 -> 132;
            case 171 -> 114;
            case 172 -> 90;
            case 173 -> 228;
            case 174 -> 209;
            case 175 -> 246;
            case 176 -> 23;
            case 177 -> 225;
            case 178 -> 243;
            case 179 -> 185;
            case 180 -> 248;
            case 181 -> 96;
            case 182 -> 143;
            case 183 -> 30;
            case 184 -> 194;
            case 185 -> 49;
            case 186 -> 233;
            case 187 -> 7;
            case 188 -> 230;
            case 189 -> 73;
            case 190 -> 8;
            case 191 -> 160;
            case 192 -> 33;
            case 193 -> 121;
            case 194 -> 180;
            case 195 -> 78;
            case 196 -> 173;
            case 197 -> 98;
            case 198 -> 202;
            case 199 -> 187;
            case 200 -> 104;
            case 201 -> 101;
            case 202 -> 139;
            case 203 -> 240;
            case 204 -> 138;
            case 205 -> 168;
            case 206 -> 200;
            case 207 -> 122;
            case 208 -> 94;
            case 209 -> 92;
            case 210 -> 181;
            case 211 -> 161;
            case 212 -> 192;
            case 213 -> 79;
            case 214 -> 15;
            case 215 -> 178;
            case 216 -> 10;
            case 217 -> 109;
            case 218 -> 52;
            case 219 -> 142;
            case 220 -> 119;
            case 221 -> 154;
            case 222 -> 31;
            case 223 -> 72;
            case 224 -> 144;
            case 225 -> 167;
            case 226 -> 254;
            case 227 -> 149;
            case 228 -> 95;
            case 229 -> 63;
            case 230 -> 3;
            case 231 -> 191;
            case 232 -> 164;
            case 233 -> 211;
            case 234 -> 20;
            case 235 -> 50;
            case 236 -> 232;
            case 237 -> 238;
            case 238 -> 166;
            case 239 -> 25;
            case 240 -> 61;
            case 241 -> 0;
            case 242 -> 172;
            case 243 -> 227;
            case 244 -> 130;
            case 245 -> 147;
            case 246 -> 89;
            case 247 -> 67;
            case 248 -> 210;
            case 249 -> 129;
            case 250 -> 2;
            case 251 -> 214;
            case 252 -> 112;
            case 253 -> 87;
            case 254 -> 47;
            default -> 44;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5305;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }
}
