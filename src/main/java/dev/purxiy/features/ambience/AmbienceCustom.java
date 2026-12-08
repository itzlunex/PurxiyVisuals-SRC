package dev.purxiy.features.ambience;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class AmbienceCustom {
   public static final String H;
   public static final Map<String, String> o;
   static final AmbienceCustom f;
   static final AmbienceCustom M;
   static final AmbienceCustom N;
   public static final String F;
   static final List<AmbienceCustom> v;
   private static int x;
   private static AmbienceCustom p;
   private static AmbienceCustom X;
   final String y;
   public final int B;
   public final int D;
   public final int d;
   public static boolean s;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private AmbienceCustom(String var1, int var2, int var3, int var4) {
      this.y = var1;
      this.B = var2;
      this.D = var3;
      this.d = var4;
   }

   public static String[] names() {
      String[] var2 = new String[v.size() + 1];

      for (int var3 = 0; var3 < v.size(); var3++) {
         var2[var3] = v.get(var3).y;
      }

      int var10001 = v.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static AmbienceCustom resolve(String var0, int var1) {
      long var2 = 129812604320862L;
      long var4 = (var2 ^ 67673412924640L) >>> 16;
      int var6 = (int)((var2 ^ 67673412924640L) << 48 >>> 48);
      long var7 = (var2 ^ 112220740094783L) >>> 8;
      int var9 = (int)((var2 ^ 112220740094783L) << 56 >>> 56);
      var0 = o.getOrDefault(var0, var0);
      if (!var0.equals(f.y) && !var0.equals(M.y)) {
         for (AmbienceCustom var11 : v) {
            if (var11.y.equals(var0)) {
               return var11;
            }
         }

         return R(var7, var1, (byte)var9);
      } else {
         if (x != ThemeUniforms.generation()) {
            x = ThemeUniforms.generation();
            p = p(var4, f, (short)var6);
            X = p(var4, M, (short)var6);
         }

         return var0.equals(f.y) ? p : X;
      }
   }

   private static AmbienceCustom p(long var0, AmbienceCustom var2, short var3) {
      long var4 = var0 << 16 | (long)var3 << 48 >>> 48;
      return new AmbienceCustom(
         var2.y,
         ThemeUniforms.tint(a(10973, 3153412704813140811L ^ var4) | var2.B) & a(29000, 5709371808647483615L ^ var4),
         ThemeUniforms.tint(a(3586, 8109710777368407958L ^ var4) | var2.D) & a(29000, 5709371808647483615L ^ var4),
         ThemeUniforms.tint(a(3586, 8109710777368407958L ^ var4) | var2.d) & a(29000, 5709371808647483615L ^ var4)
      );
   }

   private static AmbienceCustom R(long var0, int var2, byte var3) {
      long var4 = var0 << 8 | (long)var3 << 56 >>> 56;
      long var6 = var4 ^ 20034846638317L;
      float[] var8 = MixinHelper_R.rgbToHsv(var2);
      int var9 = B(var6, var8[0] - 0.035F, var8[1] * 0.72F, Math.min(1.0F, var8[2] * 1.08F));
      int var10 = B(var6, var8[0] + 0.06F, var8[1] * 0.9F, var8[2]);
      return new AmbienceCustom(a(930334860 - 27721, -930334860 - -((char)-17388), (int)var4), var9, var2 & a(29000, 5709325130890833664L ^ var4), var10);
   }

   private static int B(long var0, float var2, float var3, float var4) {
      return MixinHelper_R.hsvToRgb(var2 - (float)Math.floor((double)var2), var3, var4) & a(21409, 1545490586575146246L ^ var0);
   }
   static {
      long var13 = 62297034448977L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "73\u0012\"|\u0006$ô\u0081Pþp\u0006j\u000bH¯Ç\u008f\u0006\b\u0092t\u0090gñ\u0006í\u0005¸nÙ·\u0006è\u001bJh\u0094]\u0006»q %Ùô";
      int var10 = "73\u0012\"|\u0006$ô\u0081Pþp\u0006j\u000bH¯Ç\u008f\u0006\b\u0092t\u0090gñ\u0006í\u0005¸nÙ·\u0006è\u001bJh\u0094]\u0006»q %Ùô".length();
      char var7 = 5;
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
                     case 0 -> 16;
                     case 1 -> 41;
                     case 2 -> 95;
                     case 3 -> 68;
                     case 4 -> 87;
                     case 5 -> 101;
                     default -> 78;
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

                  var8 = "àCKc´<\u0005ÇJ\fu\u0099";
                  var10 = "àCKc´<\u0005ÇJ\fu\u0099".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }

                     a = var11;
                     b = new String[9];
                     int var19 = -1466184847;
                     int var10001;
                     var10001 = -1466191535;
                     int var46 = (int)var13;
                     H = "Accent";
                     int var20 = -1466184843;
                     var10001 = -1466189976;
                     int var47 = (int)var13;
                     F = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "Ùü¦ã\u0092â\u0007Ï\u0000ã\u0010\u009c¸\u009a£¤";
                     int var3 = "Ùü¦ã\u0092â\u0007Ï\u0000ã\u0010\u009c¸\u009a£¤".length();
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
                                    int var22 = -1466149020 + -((char)-29715);
                                    var33 = 1466149020 + (char)-31751;
                                    int var50 = (int)var13;
                                    var33 = -1466149020 + -((char)-29710);
                                    int var51 = 1466149020 + (char)-24894;
                                    int var67 = (int)var13;
                                    o = Map.of("Lilac", "Accent");
                                    int var52 = -1466149020 + -((char)-29708);
                                    int var68 = -1466149020 + -((char)-31782);
                                    int var73 = (int)var13;
                                    f = new AmbienceCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -1466149020 + -((char)-29712);
                                    int var69 = 1466149020 + (char)-30080;
                                    int var74 = (int)var13;
                                    M = new AmbienceCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -1466149020 + -((char)-29723);
                                    int var70 = -1466149020 + -((char)-27792);
                                    int var75 = (int)var13;
                                    N = new AmbienceCustom("Dream", 16758499, 12890367, 10404095);
                                    v = List.of(f, M, N);
                                    x = Integer.MIN_VALUE;
                                    p = f;
                                    X = M;
                                    break label44;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "»àêÎ.x%$Æ\n\u0092<X>\u0087y";
                                 var3 = "»àêÎ.x%$Æ\n\u0092<X>\u0087y".length();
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
      int var3 = (var0 ^ var2 ^ 11046) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 21;
            case 1 -> 72;
            case 2 -> 55;
            case 3 -> 78;
            case 4 -> 46;
            case 5 -> 69;
            case 6 -> 146;
            case 7 -> 219;
            case 8 -> 134;
            case 9 -> 148;
            case 10 -> 167;
            case 11 -> 12;
            case 12 -> 23;
            case 13 -> 28;
            case 14 -> 247;
            case 15 -> 190;
            case 16 -> 210;
            case 17 -> 122;
            case 18 -> 230;
            case 19 -> 212;
            case 20 -> 112;
            case 21 -> 45;
            case 22 -> 15;
            case 23 -> 135;
            case 24 -> 5;
            case 25 -> 97;
            case 26 -> 132;
            case 27 -> 231;
            case 28 -> 34;
            case 29 -> 65;
            case 30 -> 17;
            case 31 -> 127;
            case 32 -> 130;
            case 33 -> 39;
            case 34 -> 84;
            case 35 -> 233;
            case 36 -> 194;
            case 37 -> 172;
            case 38 -> 118;
            case 39 -> 89;
            case 40 -> 37;
            case 41 -> 204;
            case 42 -> 53;
            case 43 -> 123;
            case 44 -> 20;
            case 45 -> 90;
            case 46 -> 240;
            case 47 -> 244;
            case 48 -> 102;
            case 49 -> 136;
            case 50 -> 214;
            case 51 -> 91;
            case 52 -> 131;
            case 53 -> 128;
            case 54 -> 76;
            case 55 -> 119;
            case 56 -> 179;
            case 57 -> 32;
            case 58 -> 187;
            case 59 -> 104;
            case 60 -> 57;
            case 61 -> 49;
            case 62 -> 3;
            case 63 -> 88;
            case 64 -> 29;
            case 65 -> 182;
            case 66 -> 66;
            case 67 -> 1;
            case 68 -> 40;
            case 69 -> 10;
            case 70 -> 220;
            case 71 -> 75;
            case 72 -> 50;
            case 73 -> 160;
            case 74 -> 255;
            case 75 -> 95;
            case 76 -> 103;
            case 77 -> 149;
            case 78 -> 245;
            case 79 -> 232;
            case 80 -> 73;
            case 81 -> 215;
            case 82 -> 81;
            case 83 -> 180;
            case 84 -> 64;
            case 85 -> 61;
            case 86 -> 109;
            case 87 -> 24;
            case 88 -> 201;
            case 89 -> 165;
            case 90 -> 203;
            case 91 -> 33;
            case 92 -> 238;
            case 93 -> 2;
            case 94 -> 30;
            case 95 -> 14;
            case 96 -> 239;
            case 97 -> 156;
            case 98 -> 159;
            case 99 -> 9;
            case 100 -> 174;
            case 101 -> 226;
            case 102 -> 105;
            case 103 -> 216;
            case 104 -> 193;
            case 105 -> 74;
            case 106 -> 162;
            case 107 -> 93;
            case 108 -> 51;
            case 109 -> 199;
            case 110 -> 221;
            case 111 -> 70;
            case 112 -> 52;
            case 113 -> 133;
            case 114 -> 100;
            case 115 -> 58;
            case 116 -> 48;
            case 117 -> 202;
            case 118 -> 250;
            case 119 -> 26;
            case 120 -> 200;
            case 121 -> 13;
            case 122 -> 0;
            case 123 -> 67;
            case 124 -> 186;
            case 125 -> 38;
            case 126 -> 169;
            case 127 -> 206;
            case 128 -> 254;
            case 129 -> 163;
            case 130 -> 4;
            case 131 -> 44;
            case 132 -> 222;
            case 133 -> 143;
            case 134 -> 178;
            case 135 -> 155;
            case 136 -> 161;
            case 137 -> 87;
            case 138 -> 145;
            case 139 -> 139;
            case 140 -> 110;
            case 141 -> 154;
            case 142 -> 25;
            case 143 -> 137;
            case 144 -> 217;
            case 145 -> 41;
            case 146 -> 166;
            case 147 -> 205;
            case 148 -> 171;
            case 149 -> 192;
            case 150 -> 246;
            case 151 -> 129;
            case 152 -> 121;
            case 153 -> 11;
            case 154 -> 198;
            case 155 -> 116;
            case 156 -> 101;
            case 157 -> 184;
            case 158 -> 211;
            case 159 -> 60;
            case 160 -> 164;
            case 161 -> 85;
            case 162 -> 140;
            case 163 -> 252;
            case 164 -> 237;
            case 165 -> 36;
            case 166 -> 82;
            case 167 -> 98;
            case 168 -> 223;
            case 169 -> 235;
            case 170 -> 68;
            case 171 -> 22;
            case 172 -> 115;
            case 173 -> 207;
            case 174 -> 99;
            case 175 -> 181;
            case 176 -> 106;
            case 177 -> 195;
            case 178 -> 59;
            case 179 -> 197;
            case 180 -> 113;
            case 181 -> 153;
            case 182 -> 96;
            case 183 -> 142;
            case 184 -> 213;
            case 185 -> 248;
            case 186 -> 229;
            case 187 -> 77;
            case 188 -> 71;
            case 189 -> 228;
            case 190 -> 241;
            case 191 -> 209;
            case 192 -> 234;
            case 193 -> 225;
            case 194 -> 56;
            case 195 -> 150;
            case 196 -> 114;
            case 197 -> 168;
            case 198 -> 196;
            case 199 -> 7;
            case 200 -> 177;
            case 201 -> 27;
            case 202 -> 120;
            case 203 -> 80;
            case 204 -> 31;
            case 205 -> 224;
            case 206 -> 94;
            case 207 -> 107;
            case 208 -> 144;
            case 209 -> 108;
            case 210 -> 218;
            case 211 -> 83;
            case 212 -> 242;
            case 213 -> 124;
            case 214 -> 185;
            case 215 -> 18;
            case 216 -> 111;
            case 217 -> 92;
            case 218 -> 126;
            case 219 -> 117;
            case 220 -> 188;
            case 221 -> 54;
            case 222 -> 236;
            case 223 -> 35;
            case 224 -> 151;
            case 225 -> 227;
            case 226 -> 189;
            case 227 -> 158;
            case 228 -> 243;
            case 229 -> 125;
            case 230 -> 147;
            case 231 -> 141;
            case 232 -> 62;
            case 233 -> 191;
            case 234 -> 6;
            case 235 -> 138;
            case 236 -> 173;
            case 237 -> 183;
            case 238 -> 19;
            case 239 -> 152;
            case 240 -> 42;
            case 241 -> 176;
            case 242 -> 16;
            case 243 -> 175;
            case 244 -> 251;
            case 245 -> 47;
            case 246 -> 157;
            case 247 -> 8;
            case 248 -> 86;
            case 249 -> 79;
            case 250 -> 208;
            case 251 -> 253;
            case 252 -> 63;
            case 253 -> 43;
            case 254 -> 249;
            default -> 170;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26921;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }
}
