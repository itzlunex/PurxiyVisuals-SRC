package dev.purxiy.features.ambience;

import java.util.List;

final class AmbienceISO88591 {
   static final int i = 0;
   static final int S = 1;
   static final int I;
   static final int t;
   static final AmbienceISO88591 q;
   static final AmbienceISO88591 X;
   static final AmbienceISO88591 G;
   static final AmbienceISO88591 E;
   static final List<AmbienceISO88591> e;
   final String u;
   final int F;
   float C;
   float j;
   float k;
   float w;
   float r;
   float O;
   float P;
   float o;
   float Y;
   float H;
   float f;
   float s;
   float B;
   boolean V;
   float J;
   float y;
   float b;
   float p;
   float T;

   private AmbienceISO88591(String var1, int var2) {
      this.u = var1;
      this.F = var2;
   }

   static AmbienceISO88591 byName(String var0) {
      for (AmbienceISO88591 var2 : e) {
         if (var2.u.equals(var0)) {
            return var2;
         }
      }

      return q;
   }

   static String[] names() {
      return e.stream().map(var0 -> var0.u).toArray(String[]::new);
   }

   int index() {
      return e.indexOf(this);
   }

   private AmbienceISO88591 w(float var1) {
      this.C = var1;
      return this;
   }

   private AmbienceISO88591 T(float var1, float var2) {
      this.j = var1;
      this.k = var2;
      return this;
   }

   private AmbienceISO88591 j(float var1, float var2) {
      this.w = var1;
      this.r = var2;
      return this;
   }

   private AmbienceISO88591 e(float var1, float var2) {
      this.O = var1;
      this.P = var2;
      return this;
   }

   private AmbienceISO88591 Y(float var1, float var2, float var3, float var4) {
      this.o = var1;
      this.Y = var2;
      this.H = var3;
      this.f = var4;
      return this;
   }

   private AmbienceISO88591 Q(float var1, float var2) {
      this.s = var1;
      this.B = var2;
      return this;
   }

   private AmbienceISO88591 R(float var1, float var2) {
      this.V = true;
      this.J = var1;
      this.y = var2;
      return this;
   }

   private AmbienceISO88591 W(float var1, float var2, float var3) {
      this.b = var1;
      this.p = var2;
      this.T = var3;
      return this;
   }
   static {
      long var13 = 17037880761570L;
      String[] var6 = new String[4];
      int var10 = 0;
      String var9 = "Lao\u0005\u0016tvk\u0004L{a\u0000";
      int var11 = "Lao\u0005\u0016tvk\u0004L{a\u0000".length();
      char var8 = '\b';
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var9.substring(++var16, var16 + var8);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var12 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var12;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var12;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var12 % 7) {
                     case 0 -> 31;
                     case 1 -> 21;
                     case 2 -> 14;
                     case 3 -> 119;
                     case 4 -> 114;
                     case 5 -> 1;
                     default -> 5;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var12;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var6[var10++] = var45;
                  if ((var16 += var8) >= var11) {
                     break label61;
                  }

                  var8 = var9.charAt(var16);
                  break;
               default:
                  if (var10 >= var6.length) {
                     break label61;
                  }
                  var6[var10++] = var45;
                  if ((var16 += var8) < var11) {
                     var8 = var9.charAt(var16);
                     continue label61;
                  }

                  var9 = "Rzz\u0012\u0001\u0006Opz\u0016\u001er";
                  var11 = "Rzz\u0012\u0001\u0006Opz\u0016\u001er".length();
                  var8 = 5;
                  var16 = -1;
            }

            var10000 = var9.substring(++var16, var16 + var8);
            var10001 = 0;
         }
      }

                     long[] var0 = new long[2];
                     int var2 = 0;
                     String var3 = "æÜ\u001dþðÔ\u009cá¤ó\u0092\u008cðÔ\u009cà";
                     int var4 = "æÜ\u001dþðÔ\u009cá¤ó\u0092\u008cðÔ\u009cà".length();
                     int var1 = 0;

                     do {
                        int var26 = var1;
                        var1 += 8;
                        byte[] var5 = var3.substring(var26, var1).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var2++;
                        long var47 = (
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
                        byte var46 = -1;
                        var0[var26] = var47;
                     } while (var1 < var4);

                     I = (int)var0[1];
                     t = (int)var0[0];
                     q = new AmbienceISO88591(var6[2], 0).w(1.0F).T(0.03F, 0.065F).j(9.0F, 18.0F).e(2.2F, 2.8F).Y(0.13F, 0.08F, 0.045F, 0.05F).W(0.32F, 0.95F, 1.0F);
                     X = new AmbienceISO88591(var6[0], 1)
                        .w(1.4F)
                        .T(0.02F, 0.04F)
                        .j(5.0F, 11.0F)
                        .e(1.4F, 1.8F)
                        .Y(0.05F, 0.025F, 0.0F, 0.02F)
                        .Q(0.1F, 0.35F)
                        .W(0.7F, 1.0F, 1.0F);
                     G = new AmbienceISO88591(var6[3], 2)
                        .w(1.05F)
                        .T(0.11F, 0.16F)
                        .j(16.0F, 30.0F)
                        .e(1.2F, 1.5F)
                        .Y(0.22F, 0.12F, -0.42F, 0.45F)
                        .Q(1.2F, 3.2F)
                        .R(3.5F, 7.0F)
                        .W(0.12F, 0.96F, 0.6F);
                     E = new AmbienceISO88591(var6[1], 3)
                        .w(4.0F)
                        .T(0.03F, 0.065F)
                        .j(20.0F, 35.0F)
                        .e(1.0F, 1.2F)
                        .Y(0.12F, 0.14F, -0.7F, 0.35F)
                        .Q(0.2F, 0.9F)
                        .R(0.8F, 2.2F)
                        .W(0.8F, 0.92F, 0.6F);
                     e = List.of(q, X, G, E);
                     
                     }
}
