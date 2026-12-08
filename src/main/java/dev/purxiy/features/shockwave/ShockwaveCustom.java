package dev.purxiy.features.shockwave;

import dev.purxiy.ui.theme.ThemeUniforms;
import java.util.List;
import java.util.Map;

public final class ShockwaveCustom {
   public static final String Y;
   public static final Map<String, String> w;
   static final ShockwaveCustom D;
   static final ShockwaveCustom M;
   static final ShockwaveCustom v;
   public static final String X;
   static final List<ShockwaveCustom> l;
   private static int e;
   private static ShockwaveCustom i;
   private static ShockwaveCustom F;
   final String q;
   public final int o;
   public final int B;
   public final int O;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private ShockwaveCustom(String var1, int var2, int var3, int var4) {
      this.q = var1;
      this.o = var2;
      this.B = var3;
      this.O = var4;
   }

   public static String[] names() {
      String[] var2 = new String[l.size() + 1];

      for (int var3 = 0; var3 < l.size(); var3++) {
         var2[var3] = l.get(var3).q;
      }

      int var10001 = l.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static ShockwaveCustom resolve(String var0, int var1) {
      long var2 = 41766037523160L;
      int var4 = (int)((var2 ^ 50266916220847L) >>> 32);
      long var5 = (var2 ^ 50266916220847L) << 32 >>> 32;
      long var7 = var2 ^ 4850275936167L;
      var0 = w.getOrDefault(var0, var0);
      if (!var0.equals(D.q) && !var0.equals(M.q)) {
         for (ShockwaveCustom var10 : l) {
            if (var10.q.equals(var0)) {
               return var10;
            }
         }

         return a(var7, var1);
      } else {
         if (e != ThemeUniforms.generation()) {
            e = ThemeUniforms.generation();
            i = U(var4, D, var5);
            F = U(var4, M, var5);
         }

         return var0.equals(D.q) ? i : F;
      }
   }

   private static ShockwaveCustom U(int var0, ShockwaveCustom var1, long var2) {
      long var4 = (long)var0 << 32 | var2 << 32 >>> 32;
      return new ShockwaveCustom(
         var1.q,
         ThemeUniforms.tint(a(11745, 6248973819066329590L ^ var4) | var1.o) & a(2306, 3663964887445015831L ^ var4),
         ThemeUniforms.tint(a(27440, 1121102096709676838L ^ var4) | var1.B) & a(2306, 3663964887445015831L ^ var4),
         ThemeUniforms.tint(a(27440, 1121102096709676838L ^ var4) | var1.O) & a(2306, 3663964887445015831L ^ var4)
      );
   }

   private static ShockwaveCustom a(long var0, int var2) {
      long var10001 = var0 ^ 87202742574809L;
      int var3 = (int)((var0 ^ 87202742574809L) >>> 32);
      int var4 = (int)((var0 ^ 87202742574809L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      float[] var6 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.rgbToHsv(var2);
      int var7 = h(var6[0] - 0.035F, var3, (char)var4, (char)var5, var6[1] * 0.72F, Math.min(1.0F, var6[2] * 1.08F));
      int var8 = h(var6[0] + 0.06F, var3, (char)var4, (char)var5, var6[1] * 0.9F, var6[2]);
      short var10005 = 22970;
      long var10006 = 2491510676488181158L ^ var0;
      return new ShockwaveCustom("Custom", var7, var2 & 16777215, var8);
   }

   private static int h(float var0, int var1, char var2, char var3, float var4, float var5) {
      long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      return dev.purxiy.loader.fabric.bridge.MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var4, var5) & a(2306, 3664067758301289414L ^ var6);
   }
   static {
      long var13 = 77627482808545L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "j¨©\tlj\u0006\u008d;\u0007¾ª¶\u0006éñ\u008bç;\u009d\u0005\t\u0002fkP\u0006¦Sb³\u0006\u0017\u0006ñ\bøÔrb\u0006ðqú2\u0006\r";
      int var10 = "j¨©\tlj\u0006\u008d;\u0007¾ª¶\u0006éñ\u008bç;\u009d\u0005\t\u0002fkP\u0006¦Sb³\u0006\u0017\u0006ñ\bøÔrb\u0006ðqú2\u0006\r".length();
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
                     case 0 -> 63;
                     case 1 -> 3;
                     case 2 -> 9;
                     case 3 -> 22;
                     case 4 -> 25;
                     case 5 -> 52;
                     default -> 29;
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
                     int var19 = 243905553;
                     var10001 = 243895190;
                     int var46 = (int)var13;
                     Y = "Accent";
                     int var20 = 243905552;
                     var10001 = 243905625;
                     int var47 = (int)var13;
                     X = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "´u§MWpgÇ\u0089\u0097,îÛ§·~";
                     int var3 = "´u§MWpgÇ\u0089\u0097,îÛ§·~".length();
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
                                    int var22 = 243921270 - 15712;
                                    var33 = 243921270 - 1145;
                                    int var50 = (int)var13;
                                    var33 = 243921270 - 15709;
                                    int var51 = -243921270 - -12079;
                                    int var67 = (int)var13;
                                    w = Map.of("Lilac", "Accent");
                                    int var52 = 243921270 - 15711;
                                    int var68 = -243921270 - -26409;
                                    int var73 = (int)var13;
                                    D = new ShockwaveCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 243921270 - 15714;
                                    int var69 = 243921270 - 1002;
                                    int var74 = (int)var13;
                                    M = new ShockwaveCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 243921270 - 15716;
                                    int var70 = -243921270 - -21143;
                                    int var75 = (int)var13;
                                    v = new ShockwaveCustom("Dream", 16758499, 12890367, 10404095);
                                    l = List.of(D, M, v);
                                    e = Integer.MIN_VALUE;
                                    i = D;
                                    F = M;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "m;ì\u001cò¡*°\u001e\u001d\u0081]MØl`";
                                 var3 = "m;ì\u001cò¡*°\u001e\u001d\u0081]MØl`".length();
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

                  var8 = "\u0088AV{p\u0006F\u001d,¿Ü¼";
                  var10 = "\u0088AV{p\u0006F\u001d,¿Ü¼".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 5360) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 116;
            case 1 -> 80;
            case 2 -> 86;
            case 3 -> 69;
            case 4 -> 9;
            case 5 -> 170;
            case 6 -> 108;
            case 7 -> 51;
            case 8 -> 103;
            case 9 -> 82;
            case 10 -> 26;
            case 11 -> 202;
            case 12 -> 122;
            case 13 -> 204;
            case 14 -> 127;
            case 15 -> 212;
            case 16 -> 4;
            case 17 -> 247;
            case 18 -> 50;
            case 19 -> 58;
            case 20 -> 142;
            case 21 -> 179;
            case 22 -> 243;
            case 23 -> 152;
            case 24 -> 208;
            case 25 -> 110;
            case 26 -> 240;
            case 27 -> 21;
            case 28 -> 161;
            case 29 -> 223;
            case 30 -> 143;
            case 31 -> 100;
            case 32 -> 174;
            case 33 -> 61;
            case 34 -> 125;
            case 35 -> 165;
            case 36 -> 130;
            case 37 -> 250;
            case 38 -> 137;
            case 39 -> 92;
            case 40 -> 162;
            case 41 -> 145;
            case 42 -> 226;
            case 43 -> 242;
            case 44 -> 83;
            case 45 -> 10;
            case 46 -> 76;
            case 47 -> 1;
            case 48 -> 25;
            case 49 -> 7;
            case 50 -> 79;
            case 51 -> 128;
            case 52 -> 213;
            case 53 -> 48;
            case 54 -> 78;
            case 55 -> 166;
            case 56 -> 135;
            case 57 -> 20;
            case 58 -> 141;
            case 59 -> 129;
            case 60 -> 94;
            case 61 -> 153;
            case 62 -> 191;
            case 63 -> 151;
            case 64 -> 164;
            case 65 -> 62;
            case 66 -> 23;
            case 67 -> 219;
            case 68 -> 59;
            case 69 -> 184;
            case 70 -> 235;
            case 71 -> 169;
            case 72 -> 37;
            case 73 -> 203;
            case 74 -> 121;
            case 75 -> 210;
            case 76 -> 241;
            case 77 -> 254;
            case 78 -> 246;
            case 79 -> 5;
            case 80 -> 60;
            case 81 -> 194;
            case 82 -> 65;
            case 83 -> 113;
            case 84 -> 189;
            case 85 -> 99;
            case 86 -> 159;
            case 87 -> 225;
            case 88 -> 98;
            case 89 -> 11;
            case 90 -> 106;
            case 91 -> 211;
            case 92 -> 146;
            case 93 -> 105;
            case 94 -> 197;
            case 95 -> 149;
            case 96 -> 38;
            case 97 -> 218;
            case 98 -> 237;
            case 99 -> 117;
            case 100 -> 46;
            case 101 -> 139;
            case 102 -> 6;
            case 103 -> 190;
            case 104 -> 255;
            case 105 -> 220;
            case 106 -> 90;
            case 107 -> 183;
            case 108 -> 175;
            case 109 -> 93;
            case 110 -> 252;
            case 111 -> 188;
            case 112 -> 126;
            case 113 -> 245;
            case 114 -> 138;
            case 115 -> 154;
            case 116 -> 112;
            case 117 -> 49;
            case 118 -> 195;
            case 119 -> 221;
            case 120 -> 200;
            case 121 -> 32;
            case 122 -> 47;
            case 123 -> 140;
            case 124 -> 30;
            case 125 -> 35;
            case 126 -> 3;
            case 127 -> 251;
            case 128 -> 156;
            case 129 -> 180;
            case 130 -> 123;
            case 131 -> 55;
            case 132 -> 27;
            case 133 -> 150;
            case 134 -> 157;
            case 135 -> 114;
            case 136 -> 209;
            case 137 -> 228;
            case 138 -> 167;
            case 139 -> 158;
            case 140 -> 68;
            case 141 -> 52;
            case 142 -> 57;
            case 143 -> 227;
            case 144 -> 95;
            case 145 -> 172;
            case 146 -> 45;
            case 147 -> 198;
            case 148 -> 192;
            case 149 -> 12;
            case 150 -> 111;
            case 151 -> 17;
            case 152 -> 8;
            case 153 -> 28;
            case 154 -> 171;
            case 155 -> 36;
            case 156 -> 29;
            case 157 -> 193;
            case 158 -> 118;
            case 159 -> 131;
            case 160 -> 185;
            case 161 -> 173;
            case 162 -> 234;
            case 163 -> 85;
            case 164 -> 97;
            case 165 -> 64;
            case 166 -> 148;
            case 167 -> 201;
            case 168 -> 81;
            case 169 -> 102;
            case 170 -> 74;
            case 171 -> 53;
            case 172 -> 63;
            case 173 -> 229;
            case 174 -> 89;
            case 175 -> 231;
            case 176 -> 144;
            case 177 -> 163;
            case 178 -> 199;
            case 179 -> 239;
            case 180 -> 115;
            case 181 -> 232;
            case 182 -> 155;
            case 183 -> 33;
            case 184 -> 104;
            case 185 -> 222;
            case 186 -> 67;
            case 187 -> 168;
            case 188 -> 40;
            case 189 -> 56;
            case 190 -> 107;
            case 191 -> 215;
            case 192 -> 91;
            case 193 -> 75;
            case 194 -> 73;
            case 195 -> 43;
            case 196 -> 238;
            case 197 -> 88;
            case 198 -> 233;
            case 199 -> 136;
            case 200 -> 120;
            case 201 -> 119;
            case 202 -> 66;
            case 203 -> 214;
            case 204 -> 14;
            case 205 -> 70;
            case 206 -> 207;
            case 207 -> 196;
            case 208 -> 253;
            case 209 -> 249;
            case 210 -> 178;
            case 211 -> 41;
            case 212 -> 54;
            case 213 -> 34;
            case 214 -> 39;
            case 215 -> 134;
            case 216 -> 248;
            case 217 -> 133;
            case 218 -> 236;
            case 219 -> 176;
            case 220 -> 24;
            case 221 -> 87;
            case 222 -> 42;
            case 223 -> 71;
            case 224 -> 22;
            case 225 -> 13;
            case 226 -> 206;
            case 227 -> 18;
            case 228 -> 84;
            case 229 -> 15;
            case 230 -> 217;
            case 231 -> 181;
            case 232 -> 160;
            case 233 -> 244;
            case 234 -> 224;
            case 235 -> 124;
            case 236 -> 77;
            case 237 -> 19;
            case 238 -> 96;
            case 239 -> 132;
            case 240 -> 0;
            case 241 -> 205;
            case 242 -> 177;
            case 243 -> 230;
            case 244 -> 16;
            case 245 -> 101;
            case 246 -> 44;
            case 247 -> 182;
            case 248 -> 109;
            case 249 -> 72;
            case 250 -> 31;
            case 251 -> 2;
            case 252 -> 186;
            case 253 -> 147;
            case 254 -> 216;
            default -> 187;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24931;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
