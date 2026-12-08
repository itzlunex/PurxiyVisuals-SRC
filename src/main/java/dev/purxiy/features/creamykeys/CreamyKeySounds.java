package dev.purxiy.features.creamykeys;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.class_3414;

public final class CreamyKeySounds {
   public static final int d;
   public static final int A;
   public static final int o;
   public static final int Z;
   public static final int n;
   public static final class_3414 E;
   public static final class_3414 y;
   public static final class_3414 P;
   public static final class_3414 R;
   public static final class_3414 s;
   public static final class_3414 t;
   public static final class_3414 L;
   public static final class_3414 S;
   private static final class_3414[][] h;
   private static final class_3414[][] M;
   private static final String[] a;
   private static final String[] b;

   public static class_3414 mousePress(int var0, int var1) {
      return var0 == 2 ? P : h[var0 == 1 ? 1 : 0][Math.floorMod(var1, 3)];
   }

   public static class_3414 mouseRelease(int var0, int var1) {
      return var0 == 2 ? t : M[var0 == 1 ? 1 : 0][Math.floorMod(var1, 3)];
   }

   private static class_3414[][] H(boolean var0, long var1) {
      long var3 = var1 ^ 27276005547975L;
      class_3414[][] var5 = new class_3414[2][3];

      for (int var6 = 0; var6 < 2; var6++) {
         int var7 = 0;

         while (var7 < 3) {
            class_3414[] var10000 = var5[var6];
            String var11;
            if (var6 == 0) {
               var11 = "left";
            } else {
               var11 = a(-1119599940 + -24001, -1119599940 + -((char)-25740), (int)var1);
            }

            String var13 = var0 ? a(-1119599940 + -24012, -1119599940 + -((char)-17917), (int)var1) : "_";
            int var8 = var7 + 1;
            String var9 = var13;
            String var10 = var11;
            int var12 = -1119599940 + -24008;
            int var14 = -1119599940 + -27877;
            int var15 = (int)var1;
            var10000[var7] = D("mouse_" + var10 + var9 + var8, var3);
            var7++;
            if (var1 <= 1L) {
               break;
            }
         }
      }

      return var5;
   }

   private CreamyKeySounds() {
   }

   private static class_3414 D(String var0, long var1) {
      return class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("creamy_keys." + var0));
   }
   static {
      long var13 = 31771856580419L;
      long var15 = var13 ^ 132437532920127L;
      long var17 = var13 ^ 106365746271992L;
      String[] var11 = new String[13];
      int var9 = 0;
      String var8 = "t±/DLO\u001aãÄH\u009f\u0093Èþ\u001f¬[\u0096Æ\u007f\fÚ±%è\u0017¬J\u007f»\u0084Nÿ\fJªè'´#\u0005n'ùã¥\u0006º§ö\u0086w\u0017\u0012\u0083\u0094Ñà\u0093Ûà}¸\u0006a_x\u008ct2 í\u0013\u009b(Òwó)ò/&Ý¸\u0096\u001a4Ä\t\f\u0018¾\u000bò=%Dããõ.FN§\t\fADû3zë°\u001c\u000b\u009a\u00adòÇ÷?rí6\u0085º\n=\u008f\u0006\u0083i·¿ðS·\tÞS \u0089SZã\b\u009b";
      int var10 = "t±/DLO\u001aãÄH\u009f\u0093Èþ\u001f¬[\u0096Æ\u007f\fÚ±%è\u0017¬J\u007f»\u0084Nÿ\fJªè'´#\u0005n'ùã¥\u0006º§ö\u0086w\u0017\u0012\u0083\u0094Ñà\u0093Ûà}¸\u0006a_x\u008ct2 í\u0013\u009b(Òwó)ò/&Ý¸\u0096\u001a4Ä\t\f\u0018¾\u000bò=%Dããõ.FN§\t\fADû3zë°\u001c\u000b\u009a\u00adòÇ÷?rí6\u0085º\n=\u008f\u0006\u0083i·¿ðS·\tÞS \u0089SZã\b\u009b"
         .length();
      char var7 = 20;
      int var21 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var21, var21 + var7);
         int var10001 = -1;

         while (true) {
            char[] var53;
            label65: {
               char[] var33 = var10000.toCharArray();
               int var10003 = var33.length;
               int var12 = 0;
               var53 = var33;
               int _vf_len_1 = var10003;
               char[] var71;
               int var10004;
               if (var10003 <= 1) {
                  var71 = var33;
                  var10004 = var12;
               } else {
                  var53 = var33;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var71 = var33;
                  var10004 = var12;
               }

               while (true) {
                  var71[var10004] = (char)(var71[var10004] ^ switch (var12 % 7) {
                     case 0 -> 123;
                     case 1 -> 36;
                     case 2 -> 123;
                     case 3 -> 7;
                     case 4 -> 120;
                     case 5 -> 101;
                     default -> 56;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var71 = var53;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var71 = var53;
                     var10004 = var12;
                  }
               }
            }

            String var78 = new String(var53).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var78;
                  if ((var21 += var7) >= var10) {
                     a = var11;
                     b = new String[13];
                     long[] var0 = new long[4];
                     int var2 = 0;
                     String var3 = "¸åÊ\u009ev9¯@ÈwîÜv9¯O";
                     int var4 = "¸åÊ\u009ev9¯@ÈwîÜv9¯O".length();
                     int var1 = 0;

                     label44:
                     while (true) {
                        int var40 = var1;
                        var1 += 8;
                        byte[] var5 = var3.substring(var40, var1).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var23 = var0;
                        var40 = var2++;
                        long var59 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var79 = -1;

                        while (true) {
                           long var82 = var59 ^ var13;
                           switch (var79) {
                              case 0:
                                 var23[var40] = var82;
                                 if (var1 >= var4) {
                                    A = 0;
                                    d = 0;
                                    n = 0;
                                    o = 0;
                                    Z = 0;
                                    int var24 = -1983482310 + -17460;
                                    var40 = -1983482310 + -9749;
                                    int var61 = (int)var13;
                                    E = D("mouse_left", var15);
                                    int var25 = -1983482310 + -17459;
                                    var40 = 1983482310 + 22762;
                                    int var62 = (int)var13;
                                    y = D("mouse_right", var15);
                                    int var26 = -1983482310 + -17453;
                                    var40 = 1983482310 - 229;
                                    int var63 = (int)var13;
                                    P = D("mouse_middle", var15);
                                    int var27 = -1983482310 + -17455;
                                    var40 = -1983482310 + -4094;
                                    int var64 = (int)var13;
                                    R = D("mouse_left_release", var15);
                                    int var28 = -1983482310 + -17456;
                                    var40 = -1983482310 + -8403;
                                    int var65 = (int)var13;
                                    s = D("mouse_right_release", var15);
                                    int var29 = -1983482310 + -17451;
                                    var40 = -1983482310 + -6939;
                                    int var66 = (int)var13;
                                    t = D("mouse_middle_release", var15);
                                    int var30 = -1983482310 + -17461;
                                    var40 = 1983482310 + 12751;
                                    int var67 = (int)var13;
                                    L = D("scroll_up", var15);
                                    int var31 = -1983482310 + -17457;
                                    var40 = 1983482310 + 21483;
                                    int var68 = (int)var13;
                                    S = D("scroll_down", var15);
                                    h = H(false, var17);
                                    M = H(true, var17);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var23[var40] = var82;
                                 if (var1 < var4) {
                                    continue label44;
                                 }

                                 var3 = "\u0002\u0017g v9¯N&$\u001c\u009av9¯M";
                                 var4 = "\u0002\u0017g v9¯N&$\u001c\u009av9¯M".length();
                                 var1 = 0;
                           }

                           int var42 = var1;
                           var1 += 8;
                           var5 = var3.substring(var42, var1).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var23 = var0;
                           var40 = var2++;
                           var59 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var79 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var21);
                  break;
               default:
                  var11[var9++] = var78;
                  if ((var21 += var7) < var10) {
                     var7 = var8.charAt(var21);
                     continue label70;
                  }

                  var8 = "%Ä7¦\u0005ò«\u0011ÚÊ";
                  var10 = "%Ä7¦\u0005ò«\u0011ÚÊ".length();
                  var7 = 4;
                  var21 = -1;
            }

            var10000 = var8.substring(++var21, var21 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -25268) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 8;
            case 1 -> 14;
            case 2 -> 125;
            case 3 -> 202;
            case 4 -> 2;
            case 5 -> 157;
            case 6 -> 26;
            case 7 -> 61;
            case 8 -> 32;
            case 9 -> 4;
            case 10 -> 224;
            case 11 -> 158;
            case 12 -> 27;
            case 13 -> 220;
            case 14 -> 67;
            case 15 -> 250;
            case 16 -> 144;
            case 17 -> 198;
            case 18 -> 219;
            case 19 -> 230;
            case 20 -> 169;
            case 21 -> 88;
            case 22 -> 185;
            case 23 -> 229;
            case 24 -> 217;
            case 25 -> 239;
            case 26 -> 148;
            case 27 -> 44;
            case 28 -> 124;
            case 29 -> 73;
            case 30 -> 251;
            case 31 -> 140;
            case 32 -> 7;
            case 33 -> 98;
            case 34 -> 191;
            case 35 -> 82;
            case 36 -> 56;
            case 37 -> 29;
            case 38 -> 241;
            case 39 -> 223;
            case 40 -> 232;
            case 41 -> 69;
            case 42 -> 120;
            case 43 -> 180;
            case 44 -> 178;
            case 45 -> 154;
            case 46 -> 40;
            case 47 -> 168;
            case 48 -> 187;
            case 49 -> 70;
            case 50 -> 114;
            case 51 -> 118;
            case 52 -> 255;
            case 53 -> 159;
            case 54 -> 91;
            case 55 -> 190;
            case 56 -> 150;
            case 57 -> 96;
            case 58 -> 119;
            case 59 -> 215;
            case 60 -> 84;
            case 61 -> 212;
            case 62 -> 47;
            case 63 -> 83;
            case 64 -> 246;
            case 65 -> 222;
            case 66 -> 188;
            case 67 -> 115;
            case 68 -> 171;
            case 69 -> 155;
            case 70 -> 59;
            case 71 -> 240;
            case 72 -> 235;
            case 73 -> 35;
            case 74 -> 52;
            case 75 -> 156;
            case 76 -> 136;
            case 77 -> 149;
            case 78 -> 142;
            case 79 -> 106;
            case 80 -> 5;
            case 81 -> 55;
            case 82 -> 165;
            case 83 -> 97;
            case 84 -> 85;
            case 85 -> 133;
            case 86 -> 123;
            case 87 -> 206;
            case 88 -> 135;
            case 89 -> 42;
            case 90 -> 36;
            case 91 -> 172;
            case 92 -> 209;
            case 93 -> 68;
            case 94 -> 79;
            case 95 -> 226;
            case 96 -> 66;
            case 97 -> 126;
            case 98 -> 195;
            case 99 -> 60;
            case 100 -> 102;
            case 101 -> 72;
            case 102 -> 225;
            case 103 -> 176;
            case 104 -> 117;
            case 105 -> 108;
            case 106 -> 46;
            case 107 -> 87;
            case 108 -> 132;
            case 109 -> 194;
            case 110 -> 121;
            case 111 -> 163;
            case 112 -> 201;
            case 113 -> 213;
            case 114 -> 233;
            case 115 -> 216;
            case 116 -> 134;
            case 117 -> 197;
            case 118 -> 189;
            case 119 -> 218;
            case 120 -> 58;
            case 121 -> 245;
            case 122 -> 41;
            case 123 -> 145;
            case 124 -> 221;
            case 125 -> 200;
            case 126 -> 177;
            case 127 -> 254;
            case 128 -> 16;
            case 129 -> 57;
            case 130 -> 181;
            case 131 -> 23;
            case 132 -> 184;
            case 133 -> 116;
            case 134 -> 128;
            case 135 -> 175;
            case 136 -> 110;
            case 137 -> 248;
            case 138 -> 143;
            case 139 -> 9;
            case 140 -> 161;
            case 141 -> 28;
            case 142 -> 77;
            case 143 -> 93;
            case 144 -> 99;
            case 145 -> 13;
            case 146 -> 12;
            case 147 -> 204;
            case 148 -> 17;
            case 149 -> 183;
            case 150 -> 89;
            case 151 -> 107;
            case 152 -> 131;
            case 153 -> 101;
            case 154 -> 249;
            case 155 -> 129;
            case 156 -> 21;
            case 157 -> 11;
            case 158 -> 253;
            case 159 -> 112;
            case 160 -> 199;
            case 161 -> 92;
            case 162 -> 6;
            case 163 -> 65;
            case 164 -> 179;
            case 165 -> 0;
            case 166 -> 170;
            case 167 -> 247;
            case 168 -> 74;
            case 169 -> 238;
            case 170 -> 167;
            case 171 -> 24;
            case 172 -> 45;
            case 173 -> 166;
            case 174 -> 231;
            case 175 -> 160;
            case 176 -> 48;
            case 177 -> 137;
            case 178 -> 130;
            case 179 -> 71;
            case 180 -> 80;
            case 181 -> 51;
            case 182 -> 173;
            case 183 -> 15;
            case 184 -> 236;
            case 185 -> 43;
            case 186 -> 75;
            case 187 -> 20;
            case 188 -> 100;
            case 189 -> 243;
            case 190 -> 203;
            case 191 -> 113;
            case 192 -> 152;
            case 193 -> 192;
            case 194 -> 63;
            case 195 -> 18;
            case 196 -> 214;
            case 197 -> 162;
            case 198 -> 174;
            case 199 -> 49;
            case 200 -> 81;
            case 201 -> 53;
            case 202 -> 86;
            case 203 -> 10;
            case 204 -> 141;
            case 205 -> 193;
            case 206 -> 139;
            case 207 -> 30;
            case 208 -> 95;
            case 209 -> 208;
            case 210 -> 76;
            case 211 -> 64;
            case 212 -> 211;
            case 213 -> 19;
            case 214 -> 34;
            case 215 -> 127;
            case 216 -> 104;
            case 217 -> 146;
            case 218 -> 153;
            case 219 -> 1;
            case 220 -> 122;
            case 221 -> 50;
            case 222 -> 237;
            case 223 -> 90;
            case 224 -> 151;
            case 225 -> 103;
            case 226 -> 147;
            case 227 -> 78;
            case 228 -> 138;
            case 229 -> 228;
            case 230 -> 25;
            case 231 -> 182;
            case 232 -> 186;
            case 233 -> 242;
            case 234 -> 164;
            case 235 -> 244;
            case 236 -> 111;
            case 237 -> 39;
            case 238 -> 54;
            case 239 -> 62;
            case 240 -> 196;
            case 241 -> 94;
            case 242 -> 105;
            case 243 -> 38;
            case 244 -> 210;
            case 245 -> 109;
            case 246 -> 227;
            case 247 -> 31;
            case 248 -> 234;
            case 249 -> 252;
            case 250 -> 37;
            case 251 -> 33;
            case 252 -> 22;
            case 253 -> 3;
            case 254 -> 207;
            default -> 205;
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

   public static enum Style {
      q(((61919046990152L) ^ 56628679957784L), "Creamy", "creamy", "Soft & smooth"),
      Q(((61919046990152L) ^ 56628679957784L), "Clacky", "clacky", "Crisp & bright"),
      M(((61919046990152L) ^ 56628679957784L), "Thocky", "thocky", "Deep & rounded"),
      b;

      public final String F;
      public final String p;
      private final class_3414[] W;
      private final class_3414[] U;
      public static int r;
      private static final String[] a;
      private static final String[] c;
      private static final long[] d;
      private static final Integer[] e;

      private Style() {
         this(0L, "", "", "");
      }

      private Style(long var3, String var5, String var6, String var7) {
         long var8 = var3 ^ 122349403095596L;
         int var10001 = 1839;
         long var10002 = 3845588817483136174L ^ var3;
         this.W = new class_3414[14];
         var10001 = (short)2429;
         var10002 = 7799255778717987581L ^ var3;
         this.U = new class_3414[14];
         this.F = var5;
         this.p = var7;
         int var10 = 0;

         int var10000;
         do {
            var10001 = (short)2429;
            var10002 = 7799255778717987581L ^ var3;
            if (var10 >= 14) {
               break;
            }

            var10001 = -1117240680 - -((char)-16298);
            int var17 = -1117109610 + -((char)-3985);
            int var10003 = (int)var3;
            String var11 = String.format(Locale.ROOT, "%02d", var10 + 1);
            this.W[var10] = CreamyKeySounds.D(var6 + ".press_" + var11, var8);
            this.U[var10] = CreamyKeySounds.D(var6 + ".release_" + var11, var8);
            long var20;
            var10000 = (var20 = var3 - 1L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
            var10++;
         } while (var10000 > 0);
      }

      public class_3414 press(int var1) {
         return this.W[Math.floorMod(var1, 14)];
      }

      public class_3414 release(int var1) {
         return this.U[Math.floorMod(var1, 14)];
      }

      public static CreamyKeySounds.Style fromLabel(String var0) {
         return Arrays.stream(values()).filter(var1 -> var1.F.equals(var0)).findFirst().orElse(q);
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var13 = 61919046990152L;
         long var15 = var13 ^ 56628679957784L;
         String[] var11 = new String[19];
         int var9 = 0;
         String var8 = "Y\tSÂ\u001a\u009c\u0006\"ßÇ\u009cGW\tzð,«°Gã_\u0004\r0«´f\u0085¢ûZ\fÔËõ!\r¾\u008aõ\u0094;Æ,ÈþX\u009f\u001c×\u000e¢´\u0010Êr³\u0005yÑ\u008b3W\u0012)\fmÄo\u009a®\b\u008fÈ\u0085©ñ\u0098\u0006\u0092\u000eÕ¢\u0001\u0094\u0006\u0019\u009d¤\u000b©ç\u0007\u008e¼¥ib%A\f\u009dJUKéMGð¸®Vx\u000eÞÝt\u0011#\u00ads.Ô~8\r\u0099\u0011\u0006|©,\u008d¸7\u0006ñ\u0085½\f\u008e\u0003\u0006íná.L\u0001\u0004T\u0085Ô\u0007\u0005:f¥Êó";
         int var10 = "Y\tSÂ\u001a\u009c\u0006\"ßÇ\u009cGW\tzð,«°Gã_\u0004\r0«´f\u0085¢ûZ\fÔËõ!\r¾\u008aõ\u0094;Æ,ÈþX\u009f\u001c×\u000e¢´\u0010Êr³\u0005yÑ\u008b3W\u0012)\fmÄo\u009a®\b\u008fÈ\u0085©ñ\u0098\u0006\u0092\u000eÕ¢\u0001\u0094\u0006\u0019\u009d¤\u000b©ç\u0007\u008e¼¥ib%A\f\u009dJUKéMGð¸®Vx\u000eÞÝt\u0011#\u00ads.Ô~8\r\u0099\u0011\u0006|©,\u008d¸7\u0006ñ\u0085½\f\u008e\u0003\u0006íná.L\u0001\u0004T\u0085Ô\u0007\u0005:f¥Êó"
            .length();
         char var7 = 6;
         int var18 = -1;

         label61:
         while (true) {
            String var10000 = var8.substring(++var18, var18 + var7);
            int var10001 = -1;

            while (true) {
               char[] var32;
               label56: {
                  char[] var21 = var10000.toCharArray();
                  int var10003 = var21.length;
                  int var12 = 0;
                  var32 = var21;
                  int _vf_len_2 = var10003;
                  char[] var44;
                  int var10004;
                  if (var10003 <= 1) {
                     var44 = var21;
                     var10004 = var12;
                  } else {
                     var32 = var21;
                     _vf_len_2 = var10003;
                     if (var10003 <= var12) {
                        break label56;
                     }

                     var44 = var21;
                     var10004 = var12;
                  }

                  while (true) {
                     var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                        case 0 -> 85;
                        case 1 -> 22;
                        case 2 -> 71;
                        case 3 -> 39;
                        case 4 -> 113;
                        case 5 -> 86;
                        default -> 97;
                     });
                     var12++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var44 = var32;
                     } else {
                        if (_vf_len_2 <= var12) {
                           break;
                        }

                        var44 = var32;
                        var10004 = var12;
                     }
                  }
               }

               String var51 = new String(var32).intern();
               switch (var10001) {
                  case 0:
                     var11[var9++] = var51;
                     if ((var18 += var7) >= var10) {
                        a = var11;
                        c = new String[19];
                        long[] var4 = new long[2];
                        int var1 = 0;
                        String var2 = "ã\u0013þ/~\u0011¡¸g\u0085£T\u001e¿¯ë";
                        int var3 = "ã\u0013þ/~\u0011¡¸g\u0085£T\u001e¿¯ë".length();
                        int var0 = 0;

                        do {
                           int var28 = var0;
                           var0 += 8;
                           byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var1++;
                           long var57 = (
                                 ((long)var5[0] & 255L) << 56
                                    | ((long)var5[1] & 255L) << 48
                                    | ((long)var5[2] & 255L) << 40
                                    | ((long)var5[3] & 255L) << 32
                                    | ((long)var5[4] & 255L) << 24
                                    | ((long)var5[5] & 255L) << 16
                                    | ((long)var5[6] & 255L) << 8
                                    | (long)var5[7] & 255L
                              )
                              ^ var13;
                           byte var52 = -1;
                           var4[var28] = var57;
                        } while (var0 < var3);

                        d = var4;
                        e = new Integer[2];
                        int var38 = 1496557260 - 18136;
                        int var53 = -1496557260 - -((char)-32563);
                        int var58 = (int)var13;
                        int var62 = 1496557260 - 18135;
                        int var66 = -1496557260 - -((char)-26694);
                        var66 = 1496557260 - 18139;

                        int var39 = 1496557260 - 18126;
                        int var54 = -1496557260 - -25867;
                        var58 = (int)var13;
                        var62 = 1496557260 - 18148;
                        var66 = -1496557260 - -15498;
                        var66 = 1496557260 - 18132;

                        int var40 = 1496557260 - 18145;
                        int var55 = -1496557260 - -((char)-30822);
                        var58 = (int)var13;
                        var62 = 1496557260 - 18133;
                        var66 = 1496557260 - (char)-24774;
                        var66 = 1496557260 - 18131;

                        int var41 = 1496557260 - 18147;
                        int var56 = 1496557260 - 15772;
                        var58 = (int)var13;
                        var62 = 1496557260 - 18125;
                        var66 = -1496557260 - -((char)-25919);
                        var66 = 1496557260 - 18137;

                        break _vf_static;
                     }

                     var7 = var8.charAt(var18);
                     break;
                  default:
                     var11[var9++] = var51;
                     if ((var18 += var7) < var10) {
                        var7 = var8.charAt(var18);
                        continue label61;
                     }

                     var8 = "N´nñrú\u0006U¹ÖÐ®Ú";
                     var10 = "N´nñrú\u0006U¹ÖÐ®Ú".length();
                     var7 = 6;
                     var18 = -1;
               }

               var10000 = var8.substring(++var18, var18 + var7);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -22863) & 65535;
         if (c[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 50;
               case 1 -> 83;
               case 2 -> 9;
               case 3 -> 215;
               case 4 -> 69;
               case 5 -> 157;
               case 6 -> 205;
               case 7 -> 68;
               case 8 -> 46;
               case 9 -> 129;
               case 10 -> 244;
               case 11 -> 226;
               case 12 -> 143;
               case 13 -> 185;
               case 14 -> 216;
               case 15 -> 171;
               case 16 -> 14;
               case 17 -> 10;
               case 18 -> 117;
               case 19 -> 49;
               case 20 -> 28;
               case 21 -> 26;
               case 22 -> 177;
               case 23 -> 91;
               case 24 -> 51;
               case 25 -> 198;
               case 26 -> 194;
               case 27 -> 158;
               case 28 -> 103;
               case 29 -> 253;
               case 30 -> 27;
               case 31 -> 150;
               case 32 -> 211;
               case 33 -> 145;
               case 34 -> 239;
               case 35 -> 224;
               case 36 -> 130;
               case 37 -> 191;
               case 38 -> 101;
               case 39 -> 193;
               case 40 -> 71;
               case 41 -> 60;
               case 42 -> 153;
               case 43 -> 172;
               case 44 -> 146;
               case 45 -> 207;
               case 46 -> 115;
               case 47 -> 42;
               case 48 -> 225;
               case 49 -> 40;
               case 50 -> 233;
               case 51 -> 57;
               case 52 -> 197;
               case 53 -> 64;
               case 54 -> 93;
               case 55 -> 141;
               case 56 -> 77;
               case 57 -> 139;
               case 58 -> 140;
               case 59 -> 59;
               case 60 -> 121;
               case 61 -> 182;
               case 62 -> 107;
               case 63 -> 24;
               case 64 -> 7;
               case 65 -> 67;
               case 66 -> 99;
               case 67 -> 15;
               case 68 -> 184;
               case 69 -> 90;
               case 70 -> 95;
               case 71 -> 174;
               case 72 -> 112;
               case 73 -> 134;
               case 74 -> 61;
               case 75 -> 167;
               case 76 -> 255;
               case 77 -> 131;
               case 78 -> 181;
               case 79 -> 148;
               case 80 -> 17;
               case 81 -> 70;
               case 82 -> 96;
               case 83 -> 12;
               case 84 -> 166;
               case 85 -> 248;
               case 86 -> 74;
               case 87 -> 209;
               case 88 -> 169;
               case 89 -> 236;
               case 90 -> 155;
               case 91 -> 6;
               case 92 -> 25;
               case 93 -> 175;
               case 94 -> 21;
               case 95 -> 113;
               case 96 -> 147;
               case 97 -> 234;
               case 98 -> 154;
               case 99 -> 228;
               case 100 -> 237;
               case 101 -> 142;
               case 102 -> 199;
               case 103 -> 5;
               case 104 -> 219;
               case 105 -> 75;
               case 106 -> 79;
               case 107 -> 43;
               case 108 -> 110;
               case 109 -> 190;
               case 110 -> 85;
               case 111 -> 81;
               case 112 -> 84;
               case 113 -> 20;
               case 114 -> 32;
               case 115 -> 159;
               case 116 -> 195;
               case 117 -> 135;
               case 118 -> 13;
               case 119 -> 45;
               case 120 -> 111;
               case 121 -> 127;
               case 122 -> 254;
               case 123 -> 22;
               case 124 -> 222;
               case 125 -> 109;
               case 126 -> 170;
               case 127 -> 31;
               case 128 -> 217;
               case 129 -> 2;
               case 130 -> 72;
               case 131 -> 53;
               case 132 -> 100;
               case 133 -> 36;
               case 134 -> 58;
               case 135 -> 161;
               case 136 -> 0;
               case 137 -> 200;
               case 138 -> 120;
               case 139 -> 124;
               case 140 -> 63;
               case 141 -> 3;
               case 142 -> 87;
               case 143 -> 138;
               case 144 -> 249;
               case 145 -> 118;
               case 146 -> 192;
               case 147 -> 106;
               case 148 -> 235;
               case 149 -> 133;
               case 150 -> 89;
               case 151 -> 11;
               case 152 -> 123;
               case 153 -> 188;
               case 154 -> 245;
               case 155 -> 125;
               case 156 -> 246;
               case 157 -> 252;
               case 158 -> 149;
               case 159 -> 189;
               case 160 -> 183;
               case 161 -> 229;
               case 162 -> 208;
               case 163 -> 8;
               case 164 -> 98;
               case 165 -> 66;
               case 166 -> 220;
               case 167 -> 33;
               case 168 -> 231;
               case 169 -> 128;
               case 170 -> 105;
               case 171 -> 48;
               case 172 -> 41;
               case 173 -> 80;
               case 174 -> 163;
               case 175 -> 30;
               case 176 -> 242;
               case 177 -> 179;
               case 178 -> 230;
               case 179 -> 94;
               case 180 -> 116;
               case 181 -> 212;
               case 182 -> 187;
               case 183 -> 19;
               case 184 -> 238;
               case 185 -> 178;
               case 186 -> 203;
               case 187 -> 210;
               case 188 -> 247;
               case 189 -> 152;
               case 190 -> 102;
               case 191 -> 104;
               case 192 -> 92;
               case 193 -> 218;
               case 194 -> 29;
               case 195 -> 196;
               case 196 -> 156;
               case 197 -> 144;
               case 198 -> 86;
               case 199 -> 243;
               case 200 -> 65;
               case 201 -> 44;
               case 202 -> 78;
               case 203 -> 126;
               case 204 -> 108;
               case 205 -> 164;
               case 206 -> 162;
               case 207 -> 223;
               case 208 -> 136;
               case 209 -> 137;
               case 210 -> 1;
               case 211 -> 151;
               case 212 -> 38;
               case 213 -> 176;
               case 214 -> 165;
               case 215 -> 4;
               case 216 -> 221;
               case 217 -> 160;
               case 218 -> 39;
               case 219 -> 240;
               case 220 -> 16;
               case 221 -> 180;
               case 222 -> 88;
               case 223 -> 232;
               case 224 -> 206;
               case 225 -> 62;
               case 226 -> 213;
               case 227 -> 35;
               case 228 -> 122;
               case 229 -> 132;
               case 230 -> 251;
               case 231 -> 55;
               case 232 -> 214;
               case 233 -> 201;
               case 234 -> 82;
               case 235 -> 73;
               case 236 -> 186;
               case 237 -> 76;
               case 238 -> 23;
               case 239 -> 227;
               case 240 -> 114;
               case 241 -> 119;
               case 242 -> 37;
               case 243 -> 202;
               case 244 -> 173;
               case 245 -> 18;
               case 246 -> 54;
               case 247 -> 56;
               case 248 -> 250;
               case 249 -> 168;
               case 250 -> 47;
               case 251 -> 52;
               case 252 -> 97;
               case 253 -> 204;
               case 254 -> 34;
               default -> 241;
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
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 24529;
         if (e[var3] == null) {
            e[var3] = (int)(d[var3] ^ var1);
         }

         return e[var3];
      }
   }
}
