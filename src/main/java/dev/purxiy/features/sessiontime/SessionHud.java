package dev.purxiy.features.sessiontime;

import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import java.util.Locale;

public final class SessionHud extends TextHudElement {
   public static boolean a;
   public static int b;
   private static final String[] c;
   private static final String[] d;

   public SessionHud() {
      super("session_time", "Session Time", "How long you have been playing", "timer", 0.0, 0.0);
   }

   @Override
   protected String value(HudHelper_W var1) {
      long var2 = 113816432357342L;
      long var4 = dev.purxiy.hud.HudHelper_C.sessionMillis() / 1000L;
      long var6 = var4 / 3600L;
      long var8 = var4 / 60L % 60L;
      long var10 = var4 % 60L;
      return var6 > 0L
         ? String.format(Locale.ROOT, a(200930310 + (char)-27729, 200930310 + (char)-10147, (int)var2), var6, var8, var10)
         : String.format(Locale.ROOT, a(200930310 + (char)-27728, 200930310 + (char)-24282, (int)var2), var8, var10);
   }

   @Override
   protected String sample() {
      return "1:24:08";
   }
   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "¶¤Zq&#â`'Dè3ù|\u009bdáS\u000fm\u0003ëq\u0014!\u0005ú-\u0086~\u0007\u0002\u0087AzýºD\f¨\u0093\u0014øWê\u0011ò\u0017©\u0016ÿ\fme]QG\u001ek\u0080bç¸E\u0007gþsÑ¸þû";
      int var4 = "¶¤Zq&#â`'Dè3ù|\u009bdáS\u000fm\u0003ëq\u0014!\u0005ú-\u0086~\u0007\u0002\u0087AzýºD\f¨\u0093\u0014øWê\u0011ò\u0017©\u0016ÿ\fme]QG\u001ek\u0080bç¸E\u0007gþsÑ¸þû"
         .length();
      char var1 = 30;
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
                     case 0 -> 44;
                     case 1 -> 48;
                     case 2 -> 63;
                     case 3 -> 65;
                     case 4 -> 127;
                     case 5 -> 110;
                     default -> 70;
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
                     c = var5;
                     d = new String[7];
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

                  var2 = "ja`J&\f6\u0087\u0012\r®\u0095V\u008eå¶lo";
                  var4 = "ja`J&\f6\u0087\u0012\r®\u0095V\u008eå¶lo".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -22423) & 65535;
      if (d[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 158;
            case 1 -> 34;
            case 2 -> 53;
            case 3 -> 116;
            case 4 -> 75;
            case 5 -> 26;
            case 6 -> 105;
            case 7 -> 160;
            case 8 -> 190;
            case 9 -> 159;
            case 10 -> 133;
            case 11 -> 220;
            case 12 -> 207;
            case 13 -> 41;
            case 14 -> 11;
            case 15 -> 102;
            case 16 -> 64;
            case 17 -> 66;
            case 18 -> 199;
            case 19 -> 55;
            case 20 -> 126;
            case 21 -> 252;
            case 22 -> 135;
            case 23 -> 98;
            case 24 -> 246;
            case 25 -> 180;
            case 26 -> 233;
            case 27 -> 69;
            case 28 -> 73;
            case 29 -> 113;
            case 30 -> 149;
            case 31 -> 49;
            case 32 -> 153;
            case 33 -> 239;
            case 34 -> 192;
            case 35 -> 100;
            case 36 -> 142;
            case 37 -> 132;
            case 38 -> 219;
            case 39 -> 45;
            case 40 -> 176;
            case 41 -> 237;
            case 42 -> 20;
            case 43 -> 37;
            case 44 -> 23;
            case 45 -> 188;
            case 46 -> 231;
            case 47 -> 185;
            case 48 -> 13;
            case 49 -> 206;
            case 50 -> 68;
            case 51 -> 2;
            case 52 -> 123;
            case 53 -> 121;
            case 54 -> 178;
            case 55 -> 97;
            case 56 -> 83;
            case 57 -> 130;
            case 58 -> 141;
            case 59 -> 21;
            case 60 -> 82;
            case 61 -> 129;
            case 62 -> 24;
            case 63 -> 39;
            case 64 -> 81;
            case 65 -> 248;
            case 66 -> 224;
            case 67 -> 244;
            case 68 -> 25;
            case 69 -> 42;
            case 70 -> 50;
            case 71 -> 90;
            case 72 -> 122;
            case 73 -> 94;
            case 74 -> 138;
            case 75 -> 177;
            case 76 -> 236;
            case 77 -> 148;
            case 78 -> 214;
            case 79 -> 235;
            case 80 -> 4;
            case 81 -> 32;
            case 82 -> 181;
            case 83 -> 161;
            case 84 -> 40;
            case 85 -> 217;
            case 86 -> 238;
            case 87 -> 72;
            case 88 -> 114;
            case 89 -> 189;
            case 90 -> 63;
            case 91 -> 186;
            case 92 -> 71;
            case 93 -> 221;
            case 94 -> 27;
            case 95 -> 173;
            case 96 -> 255;
            case 97 -> 29;
            case 98 -> 115;
            case 99 -> 200;
            case 100 -> 146;
            case 101 -> 19;
            case 102 -> 112;
            case 103 -> 85;
            case 104 -> 36;
            case 105 -> 232;
            case 106 -> 77;
            case 107 -> 247;
            case 108 -> 172;
            case 109 -> 242;
            case 110 -> 251;
            case 111 -> 14;
            case 112 -> 157;
            case 113 -> 203;
            case 114 -> 124;
            case 115 -> 175;
            case 116 -> 60;
            case 117 -> 96;
            case 118 -> 22;
            case 119 -> 145;
            case 120 -> 128;
            case 121 -> 205;
            case 122 -> 215;
            case 123 -> 140;
            case 124 -> 119;
            case 125 -> 234;
            case 126 -> 147;
            case 127 -> 218;
            case 128 -> 143;
            case 129 -> 127;
            case 130 -> 18;
            case 131 -> 125;
            case 132 -> 28;
            case 133 -> 167;
            case 134 -> 209;
            case 135 -> 225;
            case 136 -> 78;
            case 137 -> 120;
            case 138 -> 87;
            case 139 -> 117;
            case 140 -> 194;
            case 141 -> 48;
            case 142 -> 170;
            case 143 -> 104;
            case 144 -> 57;
            case 145 -> 35;
            case 146 -> 134;
            case 147 -> 169;
            case 148 -> 51;
            case 149 -> 76;
            case 150 -> 195;
            case 151 -> 5;
            case 152 -> 198;
            case 153 -> 168;
            case 154 -> 80;
            case 155 -> 174;
            case 156 -> 62;
            case 157 -> 240;
            case 158 -> 54;
            case 159 -> 1;
            case 160 -> 107;
            case 161 -> 223;
            case 162 -> 95;
            case 163 -> 151;
            case 164 -> 254;
            case 165 -> 91;
            case 166 -> 201;
            case 167 -> 144;
            case 168 -> 118;
            case 169 -> 101;
            case 170 -> 165;
            case 171 -> 155;
            case 172 -> 56;
            case 173 -> 136;
            case 174 -> 84;
            case 175 -> 67;
            case 176 -> 226;
            case 177 -> 253;
            case 178 -> 171;
            case 179 -> 33;
            case 180 -> 3;
            case 181 -> 92;
            case 182 -> 12;
            case 183 -> 249;
            case 184 -> 228;
            case 185 -> 241;
            case 186 -> 150;
            case 187 -> 30;
            case 188 -> 162;
            case 189 -> 16;
            case 190 -> 182;
            case 191 -> 137;
            case 192 -> 47;
            case 193 -> 156;
            case 194 -> 216;
            case 195 -> 131;
            case 196 -> 154;
            case 197 -> 46;
            case 198 -> 208;
            case 199 -> 44;
            case 200 -> 191;
            case 201 -> 193;
            case 202 -> 139;
            case 203 -> 250;
            case 204 -> 86;
            case 205 -> 89;
            case 206 -> 99;
            case 207 -> 61;
            case 208 -> 43;
            case 209 -> 183;
            case 210 -> 10;
            case 211 -> 31;
            case 212 -> 88;
            case 213 -> 65;
            case 214 -> 70;
            case 215 -> 6;
            case 216 -> 187;
            case 217 -> 7;
            case 218 -> 59;
            case 219 -> 152;
            case 220 -> 229;
            case 221 -> 79;
            case 222 -> 184;
            case 223 -> 179;
            case 224 -> 204;
            case 225 -> 109;
            case 226 -> 52;
            case 227 -> 230;
            case 228 -> 164;
            case 229 -> 74;
            case 230 -> 213;
            case 231 -> 111;
            case 232 -> 245;
            case 233 -> 0;
            case 234 -> 93;
            case 235 -> 211;
            case 236 -> 163;
            case 237 -> 227;
            case 238 -> 17;
            case 239 -> 202;
            case 240 -> 9;
            case 241 -> 243;
            case 242 -> 197;
            case 243 -> 38;
            case 244 -> 58;
            case 245 -> 196;
            case 246 -> 8;
            case 247 -> 212;
            case 248 -> 108;
            case 249 -> 222;
            case 250 -> 210;
            case 251 -> 103;
            case 252 -> 106;
            case 253 -> 166;
            case 254 -> 15;
            default -> 110;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }
}
