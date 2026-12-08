package dev.purxiy.features.afterglow;

import java.util.List;

final class AfterglowHelper_B {
   static final int Q = 0;
   static final int Z = 1;
   static final int s;
   static final AfterglowHelper_B l;
   static final AfterglowHelper_B q;
   static final AfterglowHelper_B y;
   static final List<AfterglowHelper_B> p;
   static final AfterglowHelper_B I;
   final String h;
   final int m;
   float V;
   float C;
   float X;
   float U;
   float S;
   float z;
   float t;
   float P;
   float n;
   float e;
   float D;
   float c;
   float Y;
   float M;
   float G;
   float T;

   private AfterglowHelper_B(String var1, int var2) {
      this.h = var1;
      this.m = var2;
   }

   static AfterglowHelper_B byName(String var0) {
      for (AfterglowHelper_B var2 : p) {
         if (var2.h.equals(var0)) {
            return var2;
         }
      }

      return l;
   }

   static String[] names() {
      return p.stream().map(var0 -> var0.h).toArray(String[]::new);
   }

   private AfterglowHelper_B J(float var1, float var2) {
      this.V = var1;
      this.C = var2;
      return this;
   }

   private AfterglowHelper_B N(float var1, float var2) {
      this.X = var1;
      this.U = var2;
      return this;
   }

   private AfterglowHelper_B A(float var1, float var2, float var3, float var4) {
      this.S = var1;
      this.z = var2;
      this.t = var3;
      this.P = var4;
      return this;
   }

   private AfterglowHelper_B b(float var1, float var2, float var3) {
      this.n = var1;
      this.e = var2;
      this.D = var3;
      return this;
   }

   private AfterglowHelper_B F(float var1, float var2) {
      this.c = var1;
      this.Y = var2;
      return this;
   }

   private AfterglowHelper_B N(float var1, float var2, float var3) {
      this.M = var1;
      this.G = var2;
      this.T = var3;
      return this;
   }
   static {
      long var9 = 80408462173678L;
      String[] var2 = new String[4];
      int var6 = 0;
      String var5 = "i\n\b\u001b=\bx\u0012\u0006\u00064j#_";
      int var7 = "i\n\b\u001b=\bx\u0012\u0006\u00064j#_".length();
      char var4 = 5;
      int var12 = -1;

      label53:
      while (true) {
         String var10000 = var5.substring(++var12, var12 + var4);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label48: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var8 = 0;
               var25 = var15;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var15;
                  var10004 = var8;
               } else {
                  var25 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label48;
                  }

                  var34 = var15;
                  var10004 = var8;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var8 % 7) {
                     case 0 -> 43;
                     case 1 -> 102;
                     case 2 -> 103;
                     case 3 -> 116;
                     case 4 -> 80;
                     case 5 -> 31;
                     default -> 80;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var25;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var34 = var25;
                     var10004 = var8;
                  }
               }
            }

            String var41 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var2[var6++] = var41;
                  if ((var12 += var4) >= var7) {
                     long var31 = 1645567926718375404L ^ var9;
                     byte var22 = -1;
                     long var0 = var31;
                     s = (int)var0;
                     l = new AfterglowHelper_B(var2[2], 0).J(0.018F, 0.036F).N(1.1F, 2.3F).A(0.12F, 0.32F, 0.3F, 0.7F).b(0.75F, 1.5F, 0.22F).N(0.25F, 0.95F, 1.0F);
                     q = new AfterglowHelper_B(var2[1], 1)
                        .J(0.016F, 0.028F)
                        .N(0.8F, 1.8F)
                        .A(0.3F, 0.75F, 0.15F, 0.45F)
                        .b(0.25F, 2.4F, 0.12F)
                        .F(0.4F, 1.6F)
                        .N(0.55F, 1.0F, 1.0F);
                     y = new AfterglowHelper_B(var2[3], 2)
                        .J(0.055F, 0.085F)
                        .N(1.6F, 2.8F)
                        .A(0.25F, 0.55F, 0.45F, 0.9F)
                        .b(-0.35F, 1.1F, 0.55F)
                        .F(2.0F, 5.5F)
                        .N(0.12F, 0.96F, 0.6F);
                     p = List.of(l, q, y);
                     I = new AfterglowHelper_B(var2[0], 0).J(0.05F, 0.085F).N(0.3F, 0.55F).A(0.0F, 0.05F, 0.05F, 0.2F).b(0.3F, 3.0F, 0.05F).N(0.0F, 0.0F, 0.55F);
                     break label53;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var2[var6++] = var41;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label53;
                  }

                  var5 = "f\t\u0013\u0011#\u0006{\u0003\u0013\u0015<l";
                  var7 = "f\t\u0013\u0011#\u0006{\u0003\u0013\u0015<l".length();
                  var4 = 5;
                  var12 = -1;
            }

            var10000 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }
}
