package dev.purxiy.loader.fabric;

import com.google.gson.JsonObject;
import dev.purxiy.loader.auth.AccessDeniedException;
import dev.purxiy.loader.auth.IntegritySession;
import dev.purxiy.loader.auth.ServerAccount;
import dev.purxiy.loader.net.BoundedBody;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

final class LiveAccessMonitor implements AutoCloseable {
   private final ScheduledExecutorService G;
   private final HttpClient p;
   private volatile boolean P;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

   LiveAccessMonitor(ServerAccount var1, IntegritySession var2, Consumer<AccessDeniedException> var3) {
      super();
      long var4 = 106377649087950L;
      long var6 = var4 ^ 37833307564392L;
      this.G = Executors.newSingleThreadScheduledExecutor(var2x -> {
         Thread var3x = new Thread(var2x, "purxiy-live-access");
         var3x.setDaemon(true);
         var3x.setContextClassLoader(LiveAccessMonitor.class.getClassLoader());
         return var3x;
      });
      this.p = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NEVER).build();
      this.G
         .scheduleWithFixedDelay(
            () -> {
               boolean var6x = false;
               if (!this.P) {
                  try {
                     String var7 = var2.session();
                     JsonObject var8x = new JsonObject();
                     var8x.add(a(958908120 + 1170, -958908120 - -14602, (int)var6), var1.machine().get(a(958908120 + 1168, -958908120 - -202, (int)var6)));
                     HttpRequest var9 = HttpRequest.newBuilder(var1.origin.resolve(a(958908120 + 1169, -958908120 + -11975, (int)var6)))
                        .timeout(Duration.ofSeconds(e))
                        .header(a(958908120 + 1171, 958908120 - 3730, (int)var6), a(958908120 + 1172, 958908120 - 3523, (int)var6) + var1.token())
                        .header(a(958908120 + 1173, -958908120 - -2174, (int)var6), var7)
                        .header(a(958908120 + 1163, 958908120 - 4084, (int)var6), a(958908120 + 1174, -958908120 - -14592, (int)var6))
                        .POST(BodyPublishers.ofString(var8x.toString()))
                        .build();
                     HttpResponse var10 = this.p.send(var9, BoundedBody.handler(a(14764, 5325574199358087414L ^ var6)));
                     if (var10.statusCode() == a(11905, 5836485217329706970L ^ var6) || var10.statusCode() == a(9512, 894225147349367920L ^ var6)) {
                        AccessDeniedException var11 = AccessDeniedException.response(var10.statusCode(), (byte[])var10.body());
                        if (var11.terminal()) {
                           throw var11;
                        }
                     }
                  } catch (AccessDeniedException var12) {
                     if (!this.P && var12.terminal()) {
                        var3.accept(var12);
                     }
                  } catch (LinkageError | Exception var13) {
                  }
               }
            },
            2500L,
            2500L,
            TimeUnit.MILLISECONDS
         );
   }

   @Override
   public void close() {
      this.P = true;
      this.G.shutdownNow();
      this.p.shutdownNow();
   }
   static {
      String[] var13 = new String[9];
      int var11 = 0;
      String var10 = "oÅtýæ[\u0003eÇi*E\u009c\u0004M¦!ß\u0012:}y}\u0083táFXdg\u0097Bo.\u0005=ì\u0004Ë¿ñü\u0012\u0096ßZ®ã(!wGý?×¼%ñLÆÅ\u0010?t^j!<5´\u0000\u0087Ü ¡\u00994Â\u0010Ø\u0014\u0098\u0089âa=jLì\u0092\u000e\u001b\u0081Y\u0098";
      int var12 = "oÅtýæ[\u0003eÇi*E\u009c\u0004M¦!ß\u0012:}y}\u0083táFXdg\u0097Bo.\u0005=ì\u0004Ë¿ñü\u0012\u0096ßZ®ã(!wGý?×¼%ñLÆÅ\u0010?t^j!<5´\u0000\u0087Ü ¡\u00994Â\u0010Ø\u0014\u0098\u0089âa=jLì\u0092\u000e\u001b\u0081Y\u0098"
         .length();
      char var9 = '\r';
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var31;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var31 = var19;
               int _vf_len_1 = var10003;
               char[] var40;
               int var10004;
               if (var10003 <= 1) {
                  var40 = var19;
                  var10004 = var14;
               } else {
                  var31 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var40 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var40[var10004] = (char)(var40[var10004] ^ switch (var14 % 7) {
                     case 0 -> 79;
                     case 1 -> 69;
                     case 2 -> 109;
                     case 3 -> 94;
                     case 4 -> 80;
                     case 5 -> 56;
                     default -> 62;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var40 = var31;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var40 = var31;
                     var10004 = var14;
                  }
               }
            }

            String var47 = new String(var31).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var47;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     b = new String[9];
                     long var0 = 57219908865919L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "«Q\u007f \u001cÉc/ò\u0000.«f±5\u0092Ñ\u0015a\u0007\u0015\u008a¾:";
                     int var5 = "«Q\u007f \u001cÉc/ò\u0000.«f±5\u0092Ñ\u0015a\u0007\u0015\u008a¾:".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var49 = (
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
                        byte var48 = -1;
                        var6[var26] = var49;
                     } while (var2 < var5);

                     c = var6;
                     d = new Integer[3];
                     long var37 = 57219908865914L ^ var0;
                     byte var28 = -1;
                     e = var37;
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var47;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "\u008ee>á\u0012\u0081\u009f\f9Gæèçzu\u0089\u0082D\bF";
                  var12 = "\u008ee>á\u0012\u0081\u009f\f9Gæèçzu\u0089\u0082D\bF".length();
                  var9 = 7;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 1997) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 12;
            case 1 -> 181;
            case 2 -> 42;
            case 3 -> 1;
            case 4 -> 143;
            case 5 -> 255;
            case 6 -> 6;
            case 7 -> 67;
            case 8 -> 11;
            case 9 -> 80;
            case 10 -> 79;
            case 11 -> 93;
            case 12 -> 193;
            case 13 -> 3;
            case 14 -> 237;
            case 15 -> 247;
            case 16 -> 87;
            case 17 -> 170;
            case 18 -> 235;
            case 19 -> 199;
            case 20 -> 112;
            case 21 -> 35;
            case 22 -> 64;
            case 23 -> 108;
            case 24 -> 91;
            case 25 -> 21;
            case 26 -> 145;
            case 27 -> 33;
            case 28 -> 232;
            case 29 -> 171;
            case 30 -> 103;
            case 31 -> 129;
            case 32 -> 127;
            case 33 -> 236;
            case 34 -> 217;
            case 35 -> 86;
            case 36 -> 84;
            case 37 -> 211;
            case 38 -> 207;
            case 39 -> 58;
            case 40 -> 175;
            case 41 -> 179;
            case 42 -> 223;
            case 43 -> 123;
            case 44 -> 134;
            case 45 -> 37;
            case 46 -> 135;
            case 47 -> 222;
            case 48 -> 250;
            case 49 -> 160;
            case 50 -> 192;
            case 51 -> 184;
            case 52 -> 76;
            case 53 -> 214;
            case 54 -> 198;
            case 55 -> 139;
            case 56 -> 251;
            case 57 -> 60;
            case 58 -> 230;
            case 59 -> 120;
            case 60 -> 149;
            case 61 -> 140;
            case 62 -> 69;
            case 63 -> 99;
            case 64 -> 75;
            case 65 -> 51;
            case 66 -> 176;
            case 67 -> 107;
            case 68 -> 252;
            case 69 -> 9;
            case 70 -> 41;
            case 71 -> 183;
            case 72 -> 243;
            case 73 -> 172;
            case 74 -> 126;
            case 75 -> 0;
            case 76 -> 234;
            case 77 -> 245;
            case 78 -> 130;
            case 79 -> 219;
            case 80 -> 119;
            case 81 -> 90;
            case 82 -> 158;
            case 83 -> 146;
            case 84 -> 182;
            case 85 -> 18;
            case 86 -> 152;
            case 87 -> 92;
            case 88 -> 188;
            case 89 -> 208;
            case 90 -> 229;
            case 91 -> 2;
            case 92 -> 16;
            case 93 -> 14;
            case 94 -> 178;
            case 95 -> 240;
            case 96 -> 159;
            case 97 -> 233;
            case 98 -> 200;
            case 99 -> 46;
            case 100 -> 209;
            case 101 -> 49;
            case 102 -> 23;
            case 103 -> 244;
            case 104 -> 24;
            case 105 -> 36;
            case 106 -> 29;
            case 107 -> 157;
            case 108 -> 65;
            case 109 -> 162;
            case 110 -> 78;
            case 111 -> 239;
            case 112 -> 125;
            case 113 -> 133;
            case 114 -> 220;
            case 115 -> 73;
            case 116 -> 121;
            case 117 -> 109;
            case 118 -> 13;
            case 119 -> 77;
            case 120 -> 213;
            case 121 -> 241;
            case 122 -> 132;
            case 123 -> 194;
            case 124 -> 117;
            case 125 -> 19;
            case 126 -> 231;
            case 127 -> 68;
            case 128 -> 166;
            case 129 -> 147;
            case 130 -> 44;
            case 131 -> 47;
            case 132 -> 104;
            case 133 -> 39;
            case 134 -> 105;
            case 135 -> 216;
            case 136 -> 148;
            case 137 -> 218;
            case 138 -> 85;
            case 139 -> 115;
            case 140 -> 55;
            case 141 -> 156;
            case 142 -> 137;
            case 143 -> 224;
            case 144 -> 173;
            case 145 -> 22;
            case 146 -> 54;
            case 147 -> 151;
            case 148 -> 20;
            case 149 -> 53;
            case 150 -> 74;
            case 151 -> 17;
            case 152 -> 205;
            case 153 -> 97;
            case 154 -> 150;
            case 155 -> 164;
            case 156 -> 136;
            case 157 -> 34;
            case 158 -> 249;
            case 159 -> 50;
            case 160 -> 163;
            case 161 -> 191;
            case 162 -> 26;
            case 163 -> 61;
            case 164 -> 168;
            case 165 -> 197;
            case 166 -> 96;
            case 167 -> 101;
            case 168 -> 238;
            case 169 -> 174;
            case 170 -> 32;
            case 171 -> 28;
            case 172 -> 106;
            case 173 -> 72;
            case 174 -> 246;
            case 175 -> 202;
            case 176 -> 144;
            case 177 -> 195;
            case 178 -> 114;
            case 179 -> 142;
            case 180 -> 227;
            case 181 -> 228;
            case 182 -> 31;
            case 183 -> 82;
            case 184 -> 95;
            case 185 -> 27;
            case 186 -> 110;
            case 187 -> 59;
            case 188 -> 71;
            case 189 -> 124;
            case 190 -> 253;
            case 191 -> 116;
            case 192 -> 38;
            case 193 -> 48;
            case 194 -> 212;
            case 195 -> 5;
            case 196 -> 56;
            case 197 -> 254;
            case 198 -> 118;
            case 199 -> 8;
            case 200 -> 52;
            case 201 -> 113;
            case 202 -> 169;
            case 203 -> 128;
            case 204 -> 154;
            case 205 -> 88;
            case 206 -> 215;
            case 207 -> 204;
            case 208 -> 30;
            case 209 -> 187;
            case 210 -> 201;
            case 211 -> 25;
            case 212 -> 40;
            case 213 -> 111;
            case 214 -> 189;
            case 215 -> 221;
            case 216 -> 131;
            case 217 -> 186;
            case 218 -> 4;
            case 219 -> 83;
            case 220 -> 100;
            case 221 -> 70;
            case 222 -> 190;
            case 223 -> 206;
            case 224 -> 248;
            case 225 -> 98;
            case 226 -> 210;
            case 227 -> 141;
            case 228 -> 102;
            case 229 -> 66;
            case 230 -> 15;
            case 231 -> 225;
            case 232 -> 180;
            case 233 -> 165;
            case 234 -> 10;
            case 235 -> 138;
            case 236 -> 155;
            case 237 -> 57;
            case 238 -> 81;
            case 239 -> 153;
            case 240 -> 122;
            case 241 -> 177;
            case 242 -> 63;
            case 243 -> 203;
            case 244 -> 242;
            case 245 -> 94;
            case 246 -> 185;
            case 247 -> 7;
            case 248 -> 196;
            case 249 -> 45;
            case 250 -> 161;
            case 251 -> 226;
            case 252 -> 89;
            case 253 -> 167;
            case 254 -> 43;
            default -> 62;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5628;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
