package dev.purxiy.features.sky;

import java.util.List;

final class SkyHelper_N {
   static final SkyHelper_N M;
   static final SkyHelper_N X;
   static final SkyHelper_N o;
   static final SkyHelper_N n;
   static final List<SkyHelper_N> a;
   final String q;
   int S;
   int B;
   int A;
   int H;
   int x;
   int w;
   int e;
   int b;
   int O;
   int k;
   int W;
   int j;
   int Z;
   int p;
   int P;
   int z;
   int m;
   int C;
   float U;
   float E;
   float s;
   int I;
   int R;
   int L;
   int d;
   SkyISO88591.x J;

   private SkyHelper_N(String var1) {
      this.q = var1;
   }

   SkyHelper_N in(SkyISO88591 var1) {
      if (var1.original()) {
         return this;
      } else {
         SkyHelper_N var2 = new SkyHelper_N(this.q)
            .O(var1.carry(this.S), var1.carry(this.B), var1.carry(this.A), var1.carry(this.H))
            .A(var1.carry(this.x), var1.carry(this.w), var1.carry(this.e), var1.carry(this.b))
            .z(var1.carry(this.O), var1.carry(this.k), var1.carry(this.W))
            .R(var1.carry(this.j), var1.carry(this.Z))
            .O(var1.carry(this.p), var1.carry(this.P), var1.carry(this.z))
            .S(var1.carry(this.m), var1.carry(this.C))
            .L(var1.carry(this.I), var1.carry(this.R), var1.carry(this.L))
            .y(var1.carry(this.d))
            .V(this.J);
         var2.U = this.U;
         var2.E = this.E;
         var2.s = this.s;
         return var2;
      }
   }

   static SkyHelper_N byName(String var0) {
      for (SkyHelper_N var2 : a) {
         if (var2.q.equals(var0)) {
            return var2;
         }
      }

      return M;
   }

   static String[] names() {
      return a.stream().map(var0 -> var0.q).toArray(String[]::new);
   }

   private SkyHelper_N O(int var1, int var2, int var3, int var4) {
      this.S = var1;
      this.B = var2;
      this.A = var3;
      this.H = var4;
      return this;
   }

   private SkyHelper_N A(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.w = var2;
      this.e = var3;
      this.b = var4;
      return this;
   }

   private SkyHelper_N z(int var1, int var2, int var3) {
      this.O = var1;
      this.k = var2;
      this.W = var3;
      return this;
   }

   private SkyHelper_N R(int var1, int var2) {
      this.j = var1;
      this.Z = var2;
      return this;
   }

   private SkyHelper_N O(int var1, int var2, int var3) {
      this.p = var1;
      this.P = var2;
      this.z = var3;
      return this;
   }

   private SkyHelper_N S(int var1, int var2) {
      this.m = var1;
      this.C = var2;
      return this;
   }

   private SkyHelper_N l(float var1, float var2, float var3) {
      float var4 = (float)Math.sqrt((double)(var1 * var1 + var2 * var2 + var3 * var3));
      this.U = var1 / var4;
      this.E = var2 / var4;
      this.s = var3 / var4;
      return this;
   }

   private SkyHelper_N L(int var1, int var2, int var3) {
      this.I = var1;
      this.R = var2;
      this.L = var3;
      return this;
   }

   private SkyHelper_N y(int var1) {
      this.d = var1;
      return this;
   }

   private SkyHelper_N V(SkyISO88591.x var1) {
      this.J = var1;
      return this;
   }
   static {
      String[] var0 = new String[4];
      int var4 = 0;
      String var3 = "blbf\u001f\u0006vku\u007f\u001bz";
      int var5 = "blbf\u001f\u0006vku\u007f\u001bz".length();
      char var2 = 5;
      int var10 = -1;

      label53:
      while (true) {
         String var10000 = var3.substring(++var10, var10 + var2);
         int var10001 = -1;

         while (true) {
            char[] var22;
            label48: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var6 = 0;
               var22 = var13;
               int _vf_len_1 = var10003;
               char[] var30;
               int var10004;
               if (var10003 <= 1) {
                  var30 = var13;
                  var10004 = var6;
               } else {
                  var22 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label48;
                  }

                  var30 = var13;
                  var10004 = var6;
               }

               while (true) {
                  var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                     case 0 -> 38;
                     case 1 -> 30;
                     case 2 -> 7;
                     case 3 -> 7;
                     case 4 -> 114;
                     case 5 -> 3;
                     default -> 27;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var30 = var22;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var30 = var22;
                     var10004 = var6;
                  }
               }
            }

            String var37 = new String(var22).intern();
            switch (var10001) {
               case 0:
                  var0[var4++] = var37;
                  if ((var10 += var2) >= var5) {
                     M = new SkyHelper_N(var0[1])
                        .O(459800, 1575486, 3938159, 12733941)
                        .A(3808392, 7029707, 13214706, 16762609)
                        .z(2755435, 8003542, 14831090)
                        .R(16734937, 6958079)
                        .O(2757222, 13213951, 16743136)
                        .S(9063423, 16743144)
                        .l(-0.78F, 0.45F, 0.33F)
                        .L(15261439, 16774139, 15590399)
                        .y(14929919)
                        .V(new SkyISO88591.x(11832575, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
                     X = new SkyHelper_N(var0[3])
                        .O(197658, 922950, 2829948, 8097023)
                        .A(2437263, 5004495, 11122165, 14213375)
                        .z(1055324, 4864728, 10389247)
                        .R(9214975, 7027711)
                        .O(1450078, 11122943, 10469631)
                        .S(5991423, 13148415)
                        .l(-0.7F, 0.5F, 0.4F)
                        .L(14541823, 15988223, 14936319)
                        .y(14081279)
                        .V(new SkyISO88591.x(9214975, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
                     o = new SkyHelper_N(var0[2])
                        .O(131334, 721944, 2755118, 16727435)
                        .A(1706288, 3806288, 9058938, 16751816)
                        .z(1704992, 6950730, 16727435)
                        .R(16727406, 8002202)
                        .O(1181206, 4857682, 16734888)
                        .S(9055202, 16731540)
                        .l(0.25F, 0.35F, -0.9F)
                        .L(16770032, 16773366, 16113131)
                        .y(15255772)
                        .V(new SkyISO88591.x(16727435, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
                     n = new SkyHelper_N(var0[0])
                        .O(1182771, 3023976, 8018864, 16757734)
                        .A(5916856, 10127080, 15779564, 16769266)
                        .z(3811962, 10516712, 16757734)
                        .R(16761576, 10139903)
                        .O(7692496, 16179967, 16765424)
                        .S(12890367, 16763116)
                        .l(-0.62F, 0.5F, 0.55F)
                        .L(15919871, 16775164, 16051455)
                        .y(15785463)
                        .V(new SkyISO88591.x(12890367, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
                     a = List.of(M, X, o, n);
                     break label53;
                  }

                  var2 = var3.charAt(var10);
                  break;
               default:
                  var0[var4++] = var37;
                  if ((var10 += var2) < var5) {
                     var2 = var3.charAt(var10);
                     continue label53;
                  }

                  var3 = "c}kn\u0002p~\u0006h{er\u001eb";
                  var5 = "c}kn\u0002p~\u0006h{er\u001eb".length();
                  var2 = 7;
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
