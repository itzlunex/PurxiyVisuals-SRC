package dev.purxiy.features.place;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class PlaceCustom {
   public static final String d;
   public static final Map<String, String> k;
   static final PlaceCustom j;
   static final PlaceCustom x;
   static final PlaceCustom Y;
   public static final String Z;
   static final List<PlaceCustom> g;
   private static int u;
   private static PlaceCustom w;
   private static PlaceCustom W;
   final String K;
   public final int V;
   public final int L;
   public final int E;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private PlaceCustom(String var1, int var2, int var3, int var4) {
      this.K = var1;
      this.V = var2;
      this.L = var3;
      this.E = var4;
   }

   public static String[] names() {
      String[] var2 = new String[g.size() + 1];

      for (int var3 = 0; var3 < g.size(); var3++) {
         var2[var3] = g.get(var3).K;
      }

      int var10001 = g.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static PlaceCustom resolve(String var0, int var1) {
      long var2 = 6449311953104L;
      long var4 = var2 ^ 104004760657439L;
      long var6 = (var2 ^ 139560583854538L) >>> 32;
      int var8 = (int)((var2 ^ 139560583854538L) << 32 >>> 32);
      var0 = k.getOrDefault(var0, var0);
      if (!var0.equals(j.K) && !var0.equals(x.K)) {
         for (PlaceCustom var10 : g) {
            if (var10.K.equals(var0)) {
               return var10;
            }
         }

         return H(var6, var1, var8);
      } else {
         if (u != dev.purxiy.ui.theme.ThemeUniforms.generation()) {
            u = dev.purxiy.ui.theme.ThemeUniforms.generation();
            w = F(var4, j);
            W = F(var4, x);
         }

         return var0.equals(j.K) ? w : W;
      }
   }

   private static PlaceCustom F(long var0, PlaceCustom var2) {
      String var10002 = var2.K;
      int var10003 = 28400;
      long var10004 = 9211599892565234775L ^ var0;
      var10003 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.V);
      short var5 = 21667;
      long var10005 = 7089025491840577029L ^ var0;
      var10003 &= 16777215;
      short var6 = 3006;
      var10005 = 7964248922867331354L ^ var0;
      int var7 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.L);
      short var10 = 21667;
      long var10006 = 7089025491840577029L ^ var0;
      int var8 = var7 & 16777215;
      short var11 = 3006;
      var10006 = 7964248922867331354L ^ var0;
      int var12 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.E);
      short var14 = 21667;
      long var10007 = 7089025491840577029L ^ var0;
      return new PlaceCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static PlaceCustom H(long var0, int var2, int var3) {
      long var4 = var0 << 32 | (long)var3 << 32 >>> 32;
      int var6 = (int)((var4 ^ 110182932645982L) >>> 32);
      int var7 = (int)((var4 ^ 110182932645982L) << 32 >>> 32);
      float[] var8 = MixinHelper_R.rgbToHsv(var2);
      int var9 = G(var6, var8[0] - 0.035F, var8[1] * 0.72F, Math.min(1.0F, var8[2] * 1.08F), var7);
      int var10 = G(var6, var8[0] + 0.06F, var8[1] * 0.9F, var8[2], var7);
      return new PlaceCustom(a(-1677040650 - -((char)-18095), -1676909580 + -((char)-6807), (int)var4), var9, var2 & a(23301, 6526506604018796149L ^ var4), var10);
   }

   private static int G(int var0, float var1, float var2, float var3, int var4) {
      long var5 = (long)var0 << 32 | (long)var4 << 32 >>> 32;
      return MixinHelper_R.hsvToRgb(var1 - (float)Math.floor((double)var1), var2, var3) & a(21667, 7088951065202196878L ^ var5);
   }
   static {
      long var13 = 43799485443376L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "e×ÿ\u0096\u0013\u009d\u0006Ïxø¦à±\u0006O\u0093º\u001e»\u008c\u0005q§\u008cj«\u0006t.\u008fl\u000eè\u0006Ä\u000fË\u008d\u0095þ\u0006Él8$øá";
      int var10 = "e×ÿ\u0096\u0013\u009d\u0006Ïxø¦à±\u0006O\u0093º\u001e»\u008c\u0005q§\u008cj«\u0006t.\u008fl\u000eè\u0006Ä\u000fË\u008d\u0095þ\u0006Él8$øá"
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
                     case 0 -> 120;
                     case 1 -> 124;
                     case 2 -> 4;
                     case 3 -> 76;
                     case 4 -> 30;
                     case 5 -> 81;
                     default -> 76;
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
                     break label70;
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  }
                  var11[var9++] = var64;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u0011\n\u0001!ëò\u0005ÃFÚ.G";
                  var10 = "\u0011\n\u0001!ëò\u0005ÃFÚ.G".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }

                     a = var11;
                     b = new String[9];
                     int var19 = 591051113;
                     int var10001;
                     var10001 = 591037781;
                     int var46 = (int)var13;
                     d = "Accent";
                     int var20 = 591051119;
                     var10001 = 591067942;
                     int var47 = (int)var13;
                     Z = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "\u0085\"\u0084AÔ\u0087\u0017¨\u0088\u001f«ó\u001eÀÒ\u0005";
                     int var3 = "\u0085\"\u0084AÔ\u0087\u0017¨\u0088\u001f«ó\u001eÀÒ\u0005".length();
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
                                    e = new Integer[4];
                                    int var22 = 590994630 + (char)-9055;
                                    var33 = 590994630 + (char)-11285;
                                    int var50 = (int)var13;
                                    var33 = 590994630 + (char)-9048;
                                    int var51 = 591125700 - (char)-2661;
                                    int var67 = (int)var13;
                                    k = Map.of("Lilac", "Accent");
                                    int var52 = 590994630 + (char)-9051;
                                    int var68 = 590994630 + (char)-15341;
                                    int var73 = (int)var13;
                                    j = new PlaceCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 590994630 + (char)-9054;
                                    int var69 = 590994630 + (char)-2820;
                                    int var74 = (int)var13;
                                    x = new PlaceCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 590994630 + (char)-9050;
                                    int var70 = 591125700 - (char)-7495;
                                    int var75 = (int)var13;
                                    Y = new PlaceCustom("Dream", 16758499, 12890367, 10404095);
                                    g = List.of(j, x, Y);
                                    u = Integer.MIN_VALUE;
                                    w = j;
                                    W = x;
                                    break label44;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "1ú\u008a\"Ó\u0006] \nFÕÎ+¬òå";
                                 var3 = "1ú\u008a\"Ó\u0006] \nFÕÎ+¬òå".length();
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

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -11169) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 183;
            case 1 -> 166;
            case 2 -> 92;
            case 3 -> 108;
            case 4 -> 200;
            case 5 -> 217;
            case 6 -> 195;
            case 7 -> 34;
            case 8 -> 64;
            case 9 -> 238;
            case 10 -> 135;
            case 11 -> 227;
            case 12 -> 156;
            case 13 -> 197;
            case 14 -> 221;
            case 15 -> 173;
            case 16 -> 104;
            case 17 -> 174;
            case 18 -> 5;
            case 19 -> 172;
            case 20 -> 0;
            case 21 -> 249;
            case 22 -> 142;
            case 23 -> 216;
            case 24 -> 196;
            case 25 -> 232;
            case 26 -> 124;
            case 27 -> 122;
            case 28 -> 94;
            case 29 -> 184;
            case 30 -> 247;
            case 31 -> 71;
            case 32 -> 205;
            case 33 -> 67;
            case 34 -> 41;
            case 35 -> 181;
            case 36 -> 53;
            case 37 -> 95;
            case 38 -> 57;
            case 39 -> 203;
            case 40 -> 215;
            case 41 -> 42;
            case 42 -> 239;
            case 43 -> 194;
            case 44 -> 10;
            case 45 -> 182;
            case 46 -> 189;
            case 47 -> 206;
            case 48 -> 66;
            case 49 -> 251;
            case 50 -> 54;
            case 51 -> 127;
            case 52 -> 159;
            case 53 -> 139;
            case 54 -> 219;
            case 55 -> 29;
            case 56 -> 79;
            case 57 -> 210;
            case 58 -> 63;
            case 59 -> 97;
            case 60 -> 129;
            case 61 -> 107;
            case 62 -> 252;
            case 63 -> 141;
            case 64 -> 152;
            case 65 -> 133;
            case 66 -> 209;
            case 67 -> 170;
            case 68 -> 131;
            case 69 -> 21;
            case 70 -> 168;
            case 71 -> 24;
            case 72 -> 224;
            case 73 -> 222;
            case 74 -> 16;
            case 75 -> 167;
            case 76 -> 74;
            case 77 -> 110;
            case 78 -> 163;
            case 79 -> 204;
            case 80 -> 80;
            case 81 -> 171;
            case 82 -> 11;
            case 83 -> 9;
            case 84 -> 106;
            case 85 -> 100;
            case 86 -> 155;
            case 87 -> 188;
            case 88 -> 126;
            case 89 -> 18;
            case 90 -> 244;
            case 91 -> 50;
            case 92 -> 39;
            case 93 -> 212;
            case 94 -> 48;
            case 95 -> 6;
            case 96 -> 211;
            case 97 -> 87;
            case 98 -> 14;
            case 99 -> 230;
            case 100 -> 153;
            case 101 -> 60;
            case 102 -> 226;
            case 103 -> 199;
            case 104 -> 228;
            case 105 -> 185;
            case 106 -> 248;
            case 107 -> 70;
            case 108 -> 125;
            case 109 -> 218;
            case 110 -> 161;
            case 111 -> 240;
            case 112 -> 220;
            case 113 -> 111;
            case 114 -> 96;
            case 115 -> 36;
            case 116 -> 241;
            case 117 -> 19;
            case 118 -> 198;
            case 119 -> 149;
            case 120 -> 154;
            case 121 -> 32;
            case 122 -> 150;
            case 123 -> 52;
            case 124 -> 105;
            case 125 -> 231;
            case 126 -> 175;
            case 127 -> 46;
            case 128 -> 255;
            case 129 -> 58;
            case 130 -> 61;
            case 131 -> 93;
            case 132 -> 115;
            case 133 -> 30;
            case 134 -> 13;
            case 135 -> 38;
            case 136 -> 192;
            case 137 -> 26;
            case 138 -> 237;
            case 139 -> 144;
            case 140 -> 118;
            case 141 -> 253;
            case 142 -> 49;
            case 143 -> 143;
            case 144 -> 229;
            case 145 -> 86;
            case 146 -> 225;
            case 147 -> 12;
            case 148 -> 250;
            case 149 -> 103;
            case 150 -> 33;
            case 151 -> 130;
            case 152 -> 202;
            case 153 -> 76;
            case 154 -> 178;
            case 155 -> 137;
            case 156 -> 148;
            case 157 -> 235;
            case 158 -> 132;
            case 159 -> 187;
            case 160 -> 62;
            case 161 -> 59;
            case 162 -> 169;
            case 163 -> 99;
            case 164 -> 65;
            case 165 -> 140;
            case 166 -> 176;
            case 167 -> 145;
            case 168 -> 233;
            case 169 -> 7;
            case 170 -> 89;
            case 171 -> 208;
            case 172 -> 243;
            case 173 -> 88;
            case 174 -> 242;
            case 175 -> 91;
            case 176 -> 234;
            case 177 -> 117;
            case 178 -> 223;
            case 179 -> 193;
            case 180 -> 207;
            case 181 -> 98;
            case 182 -> 213;
            case 183 -> 35;
            case 184 -> 158;
            case 185 -> 147;
            case 186 -> 56;
            case 187 -> 138;
            case 188 -> 128;
            case 189 -> 113;
            case 190 -> 4;
            case 191 -> 40;
            case 192 -> 164;
            case 193 -> 37;
            case 194 -> 165;
            case 195 -> 85;
            case 196 -> 3;
            case 197 -> 190;
            case 198 -> 55;
            case 199 -> 2;
            case 200 -> 69;
            case 201 -> 101;
            case 202 -> 186;
            case 203 -> 78;
            case 204 -> 82;
            case 205 -> 43;
            case 206 -> 114;
            case 207 -> 116;
            case 208 -> 245;
            case 209 -> 83;
            case 210 -> 68;
            case 211 -> 121;
            case 212 -> 146;
            case 213 -> 151;
            case 214 -> 17;
            case 215 -> 236;
            case 216 -> 157;
            case 217 -> 23;
            case 218 -> 254;
            case 219 -> 112;
            case 220 -> 84;
            case 221 -> 1;
            case 222 -> 25;
            case 223 -> 44;
            case 224 -> 47;
            case 225 -> 177;
            case 226 -> 28;
            case 227 -> 191;
            case 228 -> 72;
            case 229 -> 102;
            case 230 -> 120;
            case 231 -> 214;
            case 232 -> 20;
            case 233 -> 90;
            case 234 -> 179;
            case 235 -> 73;
            case 236 -> 246;
            case 237 -> 123;
            case 238 -> 22;
            case 239 -> 51;
            case 240 -> 8;
            case 241 -> 136;
            case 242 -> 162;
            case 243 -> 31;
            case 244 -> 119;
            case 245 -> 81;
            case 246 -> 77;
            case 247 -> 201;
            case 248 -> 134;
            case 249 -> 45;
            case 250 -> 109;
            case 251 -> 75;
            case 252 -> 27;
            case 253 -> 160;
            case 254 -> 180;
            default -> 15;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5224;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }
}
