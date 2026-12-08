package dev.purxiy.features.profile;

import dev.purxiy.core.i18n.I18n;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public final class ProfileHelper_N {
   private static final String[] a;
   private static final String[] b;

   private ProfileHelper_N() {
   }

   public static String duration(double var0) {
      long var2 = 21819284798330L;
      long var4 = Math.round(Math.max(0.0, var0) / 60.0);
      if (var4 < 60L) {
         return var4 + "m";
      } else {
         long var6 = var4 / 60L;
         if (var6 >= 100L) {
            return count(var6) + "h";
         } else {
            long var8 = var4 % 60L;
            return var8 == 0L ? var6 + "h" : var6 + a(850906440 + 20250, -850906440 + -((char)-21372), (int)var2) + var8 + "m";
         }
      }
   }

   public static String durationShort(double var0) {
      if (var0 < 3600.0) {
         return Math.round(var0 / 60.0) + "m";
      } else {
         double var4 = var0 / 3600.0;
         String var10000;
         if (var4 == Math.rint(var4)) {
            var10000 = Long.toString(Math.round(var4));
         } else {
            var10000 = String.format(Locale.ROOT, "%.1f", var4);
         }

         return var10000 + "h";
      }
   }

   public static String distance(double var0) {
      long var2 = 100060022634682L;
      if (var0 < 1000.0) {
         long var6 = Math.round(var0);
         int var8 = 169473510 + (char)-5699;
         int var10 = -169473510 + -((char)-15656);
         int var12 = (int)var2;
         return var6 + " m";
      } else {
         double var4 = var0 / 1000.0;
         String var10000;
         if (var4 < 100.0) {
            var10000 = String.format(Locale.ROOT, "%.1f", var4);
         } else {
            var10000 = count(Math.round(var4));
         }

         int var7 = 169473510 + (char)-5688;
         int var9 = -169473510 + -((char)-26381);
         int var11 = (int)var2;
         return var10000 + " km";
      }
   }

   public static String distanceShort(double var0) {
      long var2 = 130089395213040L;
      if (var0 < 1000.0) {
         long var6 = Math.round(var0);
         String var9;
         if (I18n.russian()) {
            int var8 = -869256240 - -((char)-15841);
            int var11 = -869256240 - -27415;
            int var13 = (int)var2;
            var9 = " м";
         } else {
            var9 = "m";
         }

         return var6 + var9;
      } else {
         double var4 = var0 / 1000.0;
         String var10000;
         if (var4 == Math.rint(var4)) {
            var10000 = Long.toString(Math.round(var4));
         } else {
            var10000 = String.format(Locale.ROOT, "%.1f", var4);
         }

         int var7 = -869256240 - -((char)-15851);
         int var10 = -869256240 - -((char)-27747);
         int var12 = (int)var2;
         return var10000 + "km";
      }
   }

   public static String count(long var0) {
      long var2 = 50027818790078L;
      long var4 = var2 ^ 98244565476838L;
      if (var0 < 10000L) {
         return String.format(Locale.ROOT, "%,d", var0);
      } else {
         return var0 < 1000000L ? L(var4, (double)var0 / 1000.0) + "k" : L(var4, (double)var0 / 1000000.0) + "M";
      }
   }

   public static String countShort(long var0) {
      long var2 = 43684083654141L;
      long var4 = var2 ^ 91674541479077L;
      return var0 < 1000L ? Long.toString(var0) : L(var4, (double)var0 / 1000.0) + "k";
   }

   public static String speed(double var0) {
      long var10000 = Math.round(var0 * 3.6);
      return var10000 + " km/h";
   }

   public static String day(LocalDate var0) {
      return weekday(var0) + " " + var0.getDayOfMonth() + " " + month(var0);
   }

   public static String date(LocalDate var0) {
      return var0.getDayOfMonth() + " " + month(var0);
   }

   public static String longDate(LocalDate var0) {
      return var0.getDayOfMonth() + " " + month(var0) + " " + var0.getYear();
   }

   public static String weekday(LocalDate var0) {
      return var0.getDayOfWeek().getDisplayName(TextStyle.SHORT, I18n.locale());
   }

   public static String month(LocalDate var0) {
      return var0.getMonth().getDisplayName(TextStyle.SHORT, I18n.locale());
   }

   public static String percent(double var0) {
      long var2 = Math.round(var0 * 100.0);
      return (var2 > 0L ? "+" : (var2 < 0L ? "−" : "")) + Math.abs(var2) + "%";
   }

   private static String L(long var0, double var2) {
      boolean var4 = false;
      String var6;
      if (var2 < 100.0) {
         var6 = "%.1f";
      } else {
         var6 = a(1513334220 - 30598, -1513334220 - -12507, (int)var0);
      }

      String var5 = String.format(Locale.ROOT, var6, var2);
      return var5.endsWith(a(1513334220 - 30601, 1513334220 - (char)-28635, (int)var0)) ? var5.substring(0, var5.length() - 2) : var5;
   }
   static {
      String[] var5 = new String[11];
      int var3 = 0;
      String var2 = "Á\u0092á\u0004\u0003ì\u0017\u0011\u0002\u0016҈\u0004kXµ]\u0002\u0000E\u0002ÓE\u0002\u0086Ê\u0004\u0011Vû\u009c\u0002Eô";
      int var4 = "Á\u0092á\u0004\u0003ì\u0017\u0011\u0002\u0016҈\u0004kXµ]\u0002\u0000E\u0002ÓE\u0002\u0086Ê\u0004\u0011Vû\u009c\u0002Eô".length();
      char var1 = 4;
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
                     case 0 -> 104;
                     case 1 -> 39;
                     case 2 -> 100;
                     case 3 -> 63;
                     case 4 -> 69;
                     case 5 -> 27;
                     default -> 126;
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
                     b = new String[11];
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

                  var2 = "ùÑ\u001f\u0005k(M÷È";
                  var4 = "ùÑ\u001f\u0005k(M÷È".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 10013) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 25;
            case 1 -> 70;
            case 2 -> 141;
            case 3 -> 49;
            case 4 -> 24;
            case 5 -> 220;
            case 6 -> 42;
            case 7 -> 233;
            case 8 -> 161;
            case 9 -> 115;
            case 10 -> 186;
            case 11 -> 94;
            case 12 -> 129;
            case 13 -> 48;
            case 14 -> 69;
            case 15 -> 113;
            case 16 -> 214;
            case 17 -> 229;
            case 18 -> 244;
            case 19 -> 195;
            case 20 -> 200;
            case 21 -> 213;
            case 22 -> 193;
            case 23 -> 57;
            case 24 -> 82;
            case 25 -> 234;
            case 26 -> 54;
            case 27 -> 111;
            case 28 -> 230;
            case 29 -> 34;
            case 30 -> 139;
            case 31 -> 217;
            case 32 -> 219;
            case 33 -> 156;
            case 34 -> 221;
            case 35 -> 239;
            case 36 -> 121;
            case 37 -> 55;
            case 38 -> 151;
            case 39 -> 249;
            case 40 -> 17;
            case 41 -> 202;
            case 42 -> 227;
            case 43 -> 91;
            case 44 -> 181;
            case 45 -> 87;
            case 46 -> 66;
            case 47 -> 250;
            case 48 -> 2;
            case 49 -> 119;
            case 50 -> 134;
            case 51 -> 19;
            case 52 -> 84;
            case 53 -> 155;
            case 54 -> 74;
            case 55 -> 100;
            case 56 -> 13;
            case 57 -> 242;
            case 58 -> 21;
            case 59 -> 122;
            case 60 -> 208;
            case 61 -> 88;
            case 62 -> 165;
            case 63 -> 206;
            case 64 -> 59;
            case 65 -> 36;
            case 66 -> 163;
            case 67 -> 79;
            case 68 -> 9;
            case 69 -> 241;
            case 70 -> 133;
            case 71 -> 20;
            case 72 -> 52;
            case 73 -> 212;
            case 74 -> 237;
            case 75 -> 211;
            case 76 -> 46;
            case 77 -> 223;
            case 78 -> 172;
            case 79 -> 148;
            case 80 -> 248;
            case 81 -> 35;
            case 82 -> 117;
            case 83 -> 12;
            case 84 -> 188;
            case 85 -> 201;
            case 86 -> 191;
            case 87 -> 183;
            case 88 -> 114;
            case 89 -> 243;
            case 90 -> 64;
            case 91 -> 146;
            case 92 -> 44;
            case 93 -> 118;
            case 94 -> 92;
            case 95 -> 136;
            case 96 -> 50;
            case 97 -> 40;
            case 98 -> 177;
            case 99 -> 23;
            case 100 -> 255;
            case 101 -> 60;
            case 102 -> 162;
            case 103 -> 238;
            case 104 -> 176;
            case 105 -> 22;
            case 106 -> 97;
            case 107 -> 72;
            case 108 -> 251;
            case 109 -> 143;
            case 110 -> 174;
            case 111 -> 99;
            case 112 -> 157;
            case 113 -> 245;
            case 114 -> 184;
            case 115 -> 171;
            case 116 -> 33;
            case 117 -> 194;
            case 118 -> 75;
            case 119 -> 190;
            case 120 -> 95;
            case 121 -> 5;
            case 122 -> 89;
            case 123 -> 106;
            case 124 -> 224;
            case 125 -> 28;
            case 126 -> 185;
            case 127 -> 168;
            case 128 -> 98;
            case 129 -> 10;
            case 130 -> 14;
            case 131 -> 67;
            case 132 -> 207;
            case 133 -> 51;
            case 134 -> 135;
            case 135 -> 47;
            case 136 -> 80;
            case 137 -> 90;
            case 138 -> 83;
            case 139 -> 247;
            case 140 -> 71;
            case 141 -> 78;
            case 142 -> 152;
            case 143 -> 216;
            case 144 -> 126;
            case 145 -> 236;
            case 146 -> 226;
            case 147 -> 204;
            case 148 -> 198;
            case 149 -> 150;
            case 150 -> 210;
            case 151 -> 128;
            case 152 -> 144;
            case 153 -> 76;
            case 154 -> 164;
            case 155 -> 7;
            case 156 -> 192;
            case 157 -> 68;
            case 158 -> 175;
            case 159 -> 62;
            case 160 -> 65;
            case 161 -> 167;
            case 162 -> 215;
            case 163 -> 173;
            case 164 -> 102;
            case 165 -> 4;
            case 166 -> 108;
            case 167 -> 246;
            case 168 -> 120;
            case 169 -> 26;
            case 170 -> 199;
            case 171 -> 228;
            case 172 -> 61;
            case 173 -> 6;
            case 174 -> 153;
            case 175 -> 30;
            case 176 -> 209;
            case 177 -> 158;
            case 178 -> 140;
            case 179 -> 178;
            case 180 -> 147;
            case 181 -> 3;
            case 182 -> 180;
            case 183 -> 252;
            case 184 -> 254;
            case 185 -> 104;
            case 186 -> 39;
            case 187 -> 123;
            case 188 -> 182;
            case 189 -> 0;
            case 190 -> 56;
            case 191 -> 45;
            case 192 -> 105;
            case 193 -> 131;
            case 194 -> 86;
            case 195 -> 218;
            case 196 -> 187;
            case 197 -> 41;
            case 198 -> 253;
            case 199 -> 29;
            case 200 -> 132;
            case 201 -> 81;
            case 202 -> 138;
            case 203 -> 15;
            case 204 -> 130;
            case 205 -> 222;
            case 206 -> 127;
            case 207 -> 169;
            case 208 -> 166;
            case 209 -> 235;
            case 210 -> 179;
            case 211 -> 93;
            case 212 -> 31;
            case 213 -> 43;
            case 214 -> 73;
            case 215 -> 189;
            case 216 -> 37;
            case 217 -> 149;
            case 218 -> 124;
            case 219 -> 101;
            case 220 -> 154;
            case 221 -> 18;
            case 222 -> 137;
            case 223 -> 77;
            case 224 -> 27;
            case 225 -> 203;
            case 226 -> 197;
            case 227 -> 58;
            case 228 -> 145;
            case 229 -> 103;
            case 230 -> 1;
            case 231 -> 8;
            case 232 -> 96;
            case 233 -> 110;
            case 234 -> 170;
            case 235 -> 38;
            case 236 -> 125;
            case 237 -> 116;
            case 238 -> 63;
            case 239 -> 32;
            case 240 -> 142;
            case 241 -> 196;
            case 242 -> 225;
            case 243 -> 160;
            case 244 -> 240;
            case 245 -> 159;
            case 246 -> 109;
            case 247 -> 231;
            case 248 -> 205;
            case 249 -> 11;
            case 250 -> 107;
            case 251 -> 112;
            case 252 -> 232;
            case 253 -> 85;
            case 254 -> 16;
            default -> 53;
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
