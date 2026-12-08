package dev.purxiy.features.ambience;

import net.minecraft.class_1944;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2902.class_2903;

final class AmbienceISO885912 {
   static final int i;
   static final byte N = 0;
   static final byte b = 1;
   static final byte l;
   static final byte g;
   private static final float R = (float) (Math.PI * 2);
   private static final float n = 2.6F;
   private static final float Z = 1.8F;
   private static final float O = 3.0F;
   private static final float q = 0.08F;
   private static final float m = 12.0F;
   private static final float u = 0.05F;
   final double[] H = new double[2400];
   final double[] A = new double[2400];
   final double[] F = new double[2400];
   final float[] h9 = new float[2400];
   final float[] X = new float[2400];
   final float[] Q = new float[2400];
   final byte[] j = new byte[2400];
   final byte[] k = new byte[2400];
   private final boolean[] M = new boolean[2400];
   private final boolean[] hA = new boolean[2400];
   final float[] e = new float[2400];
   final float[] p = new float[2400];
   final float[] h = new float[2400];
   final float[] o = new float[2400];
   private final float[] hb = new float[2400];
   private final float[] G = new float[2400];
   private final float[] y = new float[2400];
   final float[] Y = new float[2400];
   final float[] r = new float[2400];
   final float[] d = new float[2400];
   final float[] T = new float[2400];
   final float[] h4 = new float[2400];
   final float[] S = new float[2400];
   final float[] hY = new float[2400];
   final float[] t = new float[2400];
   final float[] K = new float[2400];
   final float[] D = new float[2400];
   final float[] hC = new float[2400];
   final float[] s = new float[2400];
   final float[] z = new float[2400];
   final float[] L = new float[2400];
   final float[] x = new float[2400];
   private final float[] a = new float[2400];
   private final float[] c = new float[2400];
   private final float[] P = new float[2400];
   private final long[] h7 = new long[2400];
   private final float[] C = new float[2400];
   private final float[] U = new float[2400];
   private final boolean[] hT = new boolean[2400];
   private final float[] v = new float[2400];
   private final float[] I = new float[2400];
   private final float[] E = new float[2400];
   private final float[] hm = new float[2400];
   int W;
   private long J = -7046029254386353131L;
   private final class_2339 B = new class_2339();
   private float V;
   private float f;
   private float w;
   private static final long[] ab;
   private static final Integer[] bb;
   private static final long[] cb;
   private static final Long[] db;

   void clear() {
      this.W = 0;
   }

   void scatter() {
      for (int var1 = 0; var1 < this.W; var1++) {
         if (!this.M[var1]) {
            this.j[var1] = 0;
            this.hb[var1] = 0.0F;
            this.hA[var1] = true;
         }
      }
   }

   void populate(AmbienceISO88591 var1, int var2) {
      byte var3 = (byte)var1.index();
      int var4 = 0;

      for (int var5 = 0; var5 < this.W; var5++) {
         if (!this.M[var5] && this.k[var5] != var3) {
            this.M[var5] = true;
         }

         if (!this.M[var5]) {
            var4++;
         }
      }

      var2 = Math.min(var2, 2400);

      for (int var7 = this.W - 1; var7 >= 0 && var4 > var2; var7--) {
         if (!this.M[var7]) {
            this.M[var7] = true;
            var4--;
         }
      }

      while (var4 < var2 && this.W < 2400) {
         int var8 = this.W++;
         this.k[var8] = var3;
         this.j[var8] = 0;
         this.M[var8] = false;
         this.hA[var8] = true;
         this.hb[var8] = 0.0F;
         this.G[var8] = 0.0F;
         var4++;
      }
   }

   private void K(int var1, int var2, int var3) {
      boolean var6 = false;
      int var7 = --this.W;
      if (true) {
         if (var1 == var7) {
            return;
         }

         this.H[var1] = this.H[var7];
         this.A[var1] = this.A[var7];
         this.F[var1] = this.F[var7];
         this.h9[var1] = this.h9[var7];
         this.X[var1] = this.X[var7];
         this.Q[var1] = this.Q[var7];
         this.j[var1] = this.j[var7];
         this.k[var1] = this.k[var7];
         this.M[var1] = this.M[var7];
         this.hA[var1] = this.hA[var7];
         this.e[var1] = this.e[var7];
         this.p[var1] = this.p[var7];
         this.h[var1] = this.h[var7];
         this.o[var1] = this.o[var7];
         this.hb[var1] = this.hb[var7];
         this.G[var1] = this.G[var7];
         this.y[var1] = this.y[var7];
         this.Y[var1] = this.Y[var7];
         this.r[var1] = this.r[var7];
         this.d[var1] = this.d[var7];
         this.T[var1] = this.T[var7];
         this.h4[var1] = this.h4[var7];
         this.S[var1] = this.S[var7];
         this.hY[var1] = this.hY[var7];
         this.t[var1] = this.t[var7];
         this.K[var1] = this.K[var7];
         this.D[var1] = this.D[var7];
         this.hC[var1] = this.hC[var7];
         this.s[var1] = this.s[var7];
         this.z[var1] = this.z[var7];
         this.L[var1] = this.L[var7];
         this.x[var1] = this.x[var7];
         this.a[var1] = this.a[var7];
         this.c[var1] = this.c[var7];
         this.P[var1] = this.P[var7];
         this.h7[var1] = this.h7[var7];
         this.C[var1] = this.C[var7];
         this.U[var1] = this.U[var7];
         this.hT[var1] = this.hT[var7];
         this.v[var1] = this.v[var7];
         this.I[var1] = this.I[var7];
         this.E[var1] = this.E[var7];
      }

      this.hm[var1] = this.hm[var7];
   }

   void update(AmbienceISO885912.Inner_v var1, float var2) {
      long var3 = 80508558751499L;
      long var10001 = var3 ^ 76864534082463L;
      int var5 = (int)((var3 ^ 76864534082463L) >>> 48);
      int var6 = (int)((var3 ^ 76864534082463L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      int var8 = (int)((var3 ^ 85250153293691L) >>> 32);
      int var9 = (int)((var3 ^ 85250153293691L) << 32 >>> 32);
      long var10 = var3 ^ 40888981155177L;
      long var12 = (var3 ^ 17238559427198L) >>> 8;
      int var14 = (int)((var3 ^ 17238559427198L) << 56 >>> 56);
      long var15 = var3 ^ 54946533142910L;
      long var17 = var3 ^ 83820389626636L;
      long var19 = var3 ^ 80433603446386L;
      float var21 = (float)Math.exp((double)(-var2) * 1.6);
      float var22 = var2 / 0.7F;
      float var23 = var2 / 0.8F;
      float var24 = 1.0F - (float)Math.exp((double)(-var2) * 2.5);
      float var25 = 1.0F - (float)Math.exp((double)(-var2) * 9.0);

      for (int var26 = this.W - 1; var26 >= 0; var26--) {
         if (this.M[var26]) {
            this.G[var26] = this.G[var26] - var23;
            if (this.G[var26] <= 0.0F || this.j[var26] == 0) {
               this.K(var26, var8, var9);
               continue;
            }
         } else if (this.G[var26] < 1.0F) {
            this.G[var26] = Math.min(1.0F, this.G[var26] + var22);
         }

         AmbienceISO88591 var27 = dev.purxiy.features.ambience.AmbienceISO88591.e.get(this.k[var26]);
         switch (this.j[var26]) {
            case 0:
               this.Y[var26] = 0.0F;
               this.hb[var26] = this.hb[var26] - var2;
               if (this.hb[var26] <= 0.0F && !this.X((char)var5, var26, var6, (char)var7, var27, var1)) {
                  this.hb[var26] = 0.4F + this.S(var19);
               }
               continue;
            case 1:
               this.G(var26, var27, var1, var2, var21, var10);
               break;
            case 2:
            case 3:
               this.K(var26, var27, var1, var2, var15, var25);
         }

         if (this.j[var26] == 0) {
            this.Y[var26] = 0.0F;
         } else if (!this.L(var17, var26, var1)) {
            this.Y[var26] = 0.0F;
         } else {
            this.Y[var26] = this.J(var26, var12, var27, var1, var24, (byte)var14);
         }
      }
   }

   private void G(int var1, AmbienceISO88591 var2, AmbienceISO885912.Inner_v var3, float var4, float var5, long var6) {
      float[] var45 = null;
      float[] var46 = null;
      float var54 = 0.0F;
      AmbienceISO88591 var48 = null;
      int var49 = 0;
      AmbienceISO885912.Inner_v var50 = null;
      long var8 = (var6 ^ 45981683029221L) >>> 16;
      int var10 = (int)((var6 ^ 45981683029221L) << 48 >>> 48);
      long var11 = var6 ^ 104201693170701L;
      int var13 = (int)((var6 ^ 47123159686360L) >>> 32);
      int var14 = (int)((var6 ^ 47123159686360L) << 32 >>> 32);
      long var15 = var6 ^ 117665626939721L;
      this.e[var1] = this.e[var1] + var4;
      boolean var17 = false;
      float var10000 = this.e[var1];
      if (!var17) {
         if (var10000 >= this.p[var1]) {
            this.i(var8, var1, (char)var10);
            return;
         }

         var10000 = var3.P;
      }

      float var19;
      int var10001;
      label146: {
         float var18 = var10000;
         var19 = var3.o;
         AmbienceISO885912 var44 = this;
         if (var6 > 1L) {
            var45 = this.hm;
            var10001 = var1;
            if (var17) {
               break label146;
            }

            this.hm[var1] = this.hm[var1] - var4;
            var44 = this;
         }

         if (var6 >= 0L) {
            if (var44.hm[var1] <= 0.0F) {
               float var20;
               float var21;
               float var30;
               float var31;
               float var57;
               float var10002;
               label123: {
                  this.hm[var1] = 0.05F;
                  var20 = this.S[var1];
                  var21 = this.hY[var1];
                  double var22 = this.H[var1];
                  double var24 = this.A[var1];
                  double var26 = this.F[var1];
                  float var28 = 0.5F * class_3532.method_15374(var26 * 0.23 + (double)var18 * 0.05)
                     + 0.5F * class_3532.method_15362(var24 * 0.23 - (double)var18 * 0.043)
                     + 0.22F * class_3532.method_15374(var26 * 0.57 - (double)var18 * 0.091)
                     + 0.22F * class_3532.method_15362(var24 * 0.57 + (double)var18 * 0.077);
                  float var29 = 0.5F * class_3532.method_15374(var22 * 0.23 + (double)var18 * 0.061)
                     + 0.5F * class_3532.method_15362(var26 * 0.23 + (double)var18 * 0.037)
                     + 0.22F * class_3532.method_15374(var22 * 0.57 + (double)var18 * 0.083)
                     + 0.22F * class_3532.method_15362(var26 * 0.57 - (double)var18 * 0.069);
                  var30 = 0.5F * class_3532.method_15374(var24 * 0.23 - (double)var18 * 0.047)
                     + 0.5F * class_3532.method_15362(var22 * 0.23 + (double)var18 * 0.055)
                     + 0.22F * class_3532.method_15374(var24 * 0.57 + (double)var18 * 0.073)
                     + 0.22F * class_3532.method_15362(var22 * 0.57 - (double)var18 * 0.087);
                  var31 = var2.Y * (0.6F + 0.8F * this.T[var1]);
                  var46 = this.v;
                  var10001 = var1;
                  var10002 = var28 * var2.o;
                  var57 = var31;
                  if (var6 >= 1L) {
                     var57 = var31 * class_3532.method_15374((double)(var20 + var18 * var21 * 0.7F));
                     if (var17) {
                        break label123;
                     }

                     var46[var1] = var10002 + var57;
                     var46 = this.I;
                     var10001 = var1;
                     var10002 = var29;
                     var57 = var2.o;
                  }

                  var10002 *= var57;
                  var57 = var2.V ? 0.35F : 0.6F;
               }

               var46[var10001] = var10002 * var57 + var31 * 0.5F * class_3532.method_15374((double)(var20 * 0.7F + var18 * var21 * 0.9F));
               this.E[var1] = var30 * var2.o + var31 * class_3532.method_15362((double)(var20 * 1.3F + var18 * var21 * 0.6F));
            }

            var44 = this;
         }

         var45 = var44.v;
         var10001 = var1;
      }

      float var32;
      float var33;
      float var34;
      label139: {
         var32 = var45[var10001] + var3.Z * var2.f;
         var33 = this.I[var1];
         var34 = this.E[var1] + var3.W * var2.f;
         var10000 = var2.H;
         if (!var17) {
            float var53 = 0.0F;
            if (var6 >= 1L) {
               float var56;
               float var58;
               label110: {
                  if (var2.H >= 0.0F) {
                     var10000 = var33;
                     var54 = var2.H;
                     var56 = 0.6F;
                     var58 = 0.8F * this.T[var1];
                     if (var6 < 1L) {
                        break label110;
                     }

                     var33 += var2.H * (0.6F + var58);
                     if (!var17) {
                        break label139;
                     }
                  }

                  var10000 = -var2.H * (0.75F + 0.5F * this.T[var1]);
                  var54 = 1.0F;
                  var56 = var3.z;
                  var58 = 0.6F;
               }

               var53 = var54 + var56 * var58;
            }

            var10000 *= var53;
         }

         float var23 = var10000;
         if (var2.F == 2) {
            float var37 = 2.0F * (this.s[var1] * this.L[var1] + this.x[var1] * this.z[var1]);
            float var25 = 1.0F - 2.0F * (this.s[var1] * this.s[var1] + this.z[var1] * this.z[var1]);
            float var40 = 2.0F * (this.z[var1] * this.L[var1] - this.x[var1] * this.s[var1]);
            var23 *= 1.2F - 0.45F * Math.abs(var25);
            float var27 = Math.signum(var25) * 0.35F * var23;
            var32 += var37 * var27;
            var34 += var40 * var27;
            this.Y(var1, var4 * var19);
         }

         var33 -= var23;
      }

      label100: {
         label99: {
            label141: {
               var48 = var2;
               boolean var55 = var17;
               if (var6 >= 1L) {
                  if (!var17) {
                     if (var2.F == 1) {
                        break label141;
                     }

                     var48 = var2;
                  }

                  var55 = var17;
               }

               if (var55) {
                  break label100;
               }

               if (var48.F != 3) {
                  break label99;
               }
            }

            this.t[var1] = (this.t[var1] + this.K[var1] * var4 * var19) % (float) (Math.PI * 2);
         }

         var48 = var2;
      }

      var49 = ((var48.V) ? 1 : 0);
      label85:
      if (!var17) {
         label83: {
            label82:
            if (!var48.V) {
               var50 = var3;
               if (var17) {
                  break label83;
               }

               var10000 = var3.d;
               if (var6 >= 0L) {
                  if (!(var3.d > 0.0F)) {
                     break label82;
                  }

                  var10000 = this.h4[var1];
               }

               float var59;
               var49 = (((var59 = var10000 - 0.08F) == 0.0F ? 0 : (var59 < 0.0F ? -1 : 1)));
               if (var17) {
                  break label85;
               }

               if (var49 < 0) {
                  float var35 = this.A(var1, var3, var15);
                  float var60;
                  var49 = (((var60 = var35 - 0.0F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1)));
                  if (var17) {
                     break label85;
                  }

                  if (var49 > 0) {
                     var32 += (this.V - var32) * var35;
                     var33 += (this.f - var33) * var35;
                     var34 += (this.w - var34) * var35;
                     this.e[var1] = this.e[var1] - var4 * var35;
                  }
               }
            }

            var50 = var3;
         }

         var49 = ((var50.w) ? 1 : 0);
      }

      if ((var49) != 0) {
         this.x(var1, var3, var13, var14, var4);
      }

      float var36 = this.h9[var1] = this.h9[var1] * var5;
      float var38 = this.X[var1] = this.X[var1] * var5;
      float var39 = this.Q[var1] = this.Q[var1] * var5;
      float var41 = (var32 * var19 + var36) * var4;
      float var42 = (var33 * var19 + var38) * var4;
      float var43 = (var34 * var19 + var39) * var4;
      this.H[var1] = this.H[var1] + (double)var41;
      this.A[var1] = this.A[var1] + (double)var42;
      this.F[var1] = this.F[var1] + (double)var43;
      this.k(var11, var1, var2, var3.Y, var41, var42, var43);
   }

   private float A(int var1, AmbienceISO885912.Inner_v var2, long var3) {
      double var6 = this.H[var1] - var2.V;
      double var8 = this.F[var1] - var2.H;
      boolean var5 = false;
      if (var6 * var6 + var8 * var8 > 144.0) {
         return 0.0F;
      } else {
         float var10 = this.T[var1];
         float var11 = this.S[var1];
         float var12 = var2.P;
         float var10000 = var10;
         if (!var5) {
            var10000 = var10 < 0.5F ? -0.22F : 0.22F;
         }

         float var24;
         float var25;
         float var26;
         float var13 = var10000;
         float var14 = var11 + var12 * var13;
         float var15 = 2.3F + 1.1F * var10;
         float var16 = class_3532.method_15362((double)var14);
         float var17 = class_3532.method_15374((double)var14);
         double var18 = var2.V + (double)(var15 * var16) - this.H[var1];
         double var20 = var2.l + 1.0 + 0.9 * (double)var10 + 0.25 * (double)class_3532.method_15374((double)(var12 * 0.7F + var11)) - this.A[var1];
         double var22 = var2.H + (double)(var15 * var17) - this.F[var1];
         var24 = -var15 * var13 * var17 + (float)var18 * 0.5F;
         var25 = (float)var20 * 0.5F;
         var26 = var15 * var13 * var16 + (float)var22 * 0.5F;
         float var27 = (float)Math.sqrt((double)(var24 * var24 + var25 * var25 + var26 * var26));
         var10000 = var27;
         label26:
         if (!var5) {
            float var10001 = 0.9F;
            if (var3 >= 1L) {
               if (!(var27 > 0.9F)) {
                  var10000 = 1.0F;
                  break label26;
               }

               var10000 = 0.9F;
               var10001 = var27;
            }

            var10000 /= var10001;
         }

         float var28 = var10000;
         this.V = var24 * var28;
         this.f = var25 * var28;
         this.w = var26 * var28;
         return var2.d;
      }
   }

   private void x(int var1, AmbienceISO885912.Inner_v var2, int var3, int var4, float var5) {
      double var37 = 0.0;
      byte var39 = 0;
      int var9 = 0;
      byte var8 = 0;

      AmbienceISO885912 var10000;
      while (true) {
         if (var9 < var2.M) {
            var10000 = this;
            if (var8 != 0) {
               break;
            }

            label110: {
               label109: {
                  label120: {
                     double var10;
                     double var12;
                     label121: {
                        var10 = this.H[var1] - var2.y[var9];
                        int var36 = var8;
                        var12 = this.F[var1] - var2.I[var9];
                        if (var4 >= 0) {
                           if (var8 != 0) {
                              break label109;
                           }

                           var37 = var10;
                           if (var3 <= 0) {
                              break label121;
                           }

                           double var44;
                           var36 = (var44 = Math.abs(var10) - 1.8F) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                        }

                        if (var36 > 0) {
                           break label120;
                        }

                        var37 = var12;
                     }

                     label123: {
                        if (var4 > 0) {
                           if (var8 != 0) {
                              break label123;
                           }

                           var37 = Math.abs(var37);
                        }

                        label91: {
                           double var45;
                           int var38 = (var45 = var37 - 1.8F) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                           if (var3 >= 0) {
                              if (var38 <= 0) {
                                 break label91;
                              }

                              var38 = var8;
                           }

                           if (var38 == 0) {
                              break label120;
                           }
                        }

                        var37 = var2.F[var9];
                     }

                     double var14 = var37;
                     var39 = var8;
                     if (var4 <= 0) {
                        break label110;
                     }

                     double var16 = var14 + (double)var2.t[var9];
                     double var18 = Math.min(Math.max(this.A[var1], Math.min(var14 + 0.2, var16)), var16);
                     if (var8 != 0) {
                        break label109;
                     }

                     double var20 = this.A[var1] - var18;
                     double var22 = var10 * var10 + var20 * var20 + var12 * var12;
                     double var40 = var22;
                     if (var3 >= 0) {
                        if (var22 >= 3.2399998F) {
                           break label120;
                        }

                        var40 = var22;
                     }

                     if (var8 == 0) {
                        label75: {
                           double var46;
                           int var41 = (var46 = var40 - 1.0E-6) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                           if (var4 >= 0) {
                              if (var41 >= 0) {
                                 break label75;
                              }

                              var41 = var8;
                           }

                           if (var41 == 0) {
                              break label120;
                           }
                        }

                        var40 = Math.sqrt(var22);
                     }

                     float var24 = (float)var40;
                     float var25 = 1.0F - var24 / 1.8F;
                     var25 *= var25;
                     float var26 = var2.C[var9];
                     float var27 = var2.r[var9];
                     float var28 = var2.L[var9];
                     float var29 = (float)Math.sqrt((double)(var26 * var26 + var27 * var27 + var28 * var28));
                     float var30 = (0.8F + 2.6F * var29) * var25 * var5 / var24;
                     float var31 = 1.4F * var25 * var5;
                     float var42 = this.T[var1];
                     if (var8 == 0) {
                        var42 = var42 < 0.5F ? -0.9F : 0.9F;
                     }

                     float var32 = var42 * var29 * var25 * var5 / var24;
                     this.h9[var1] = this.h9[var1] + ((float)var10 * var30 + var26 * var31 - (float)var12 * var32);
                     this.X[var1] = this.X[var1] + (float)var20 * var30 * 0.6F + var27 * var31 * 0.5F;
                     this.Q[var1] = this.Q[var1] + (float)var12 * var30 + var28 * var31 + (float)var10 * var32;
                  }

                  var9++;
               }

               var39 = var8;
            }

            if (var39 == 0) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      float var33 = var10000.h9[var1] * this.h9[var1] + this.X[var1] * this.X[var1] + this.Q[var1] * this.Q[var1];
      float var43 = var33;
      if (var8 == 0) {
         float var10001 = 9.0F;
         if (var3 >= 0) {
            if (!(var33 > 9.0F)) {
               return;
            }

            var43 = 3.0F;
            var10001 = (float)Math.sqrt((double)var33);
         }

         var43 /= var10001;
      }

      float var34 = var43;
      this.h9[var1] = this.h9[var1] * var34;
      this.X[var1] = this.X[var1] * var34;
      this.Q[var1] = this.Q[var1] * var34;
   }

   private void k(long var1, int var3, AmbienceISO88591 var4, class_638 var5, float var6, float var7, float var8) {
      double var30 = 0.0;
      double[] var26 = null;
      int var31 = 0;
      AmbienceISO885912 var27 = null;
      AmbienceISO885912 var29 = null;
      int var9;
      long var10;
      long var12;
      int var14;
      long var15;
      byte var17;
      float var18;
      float var19;
      double var22;
      label123: {
         var9 = (int)((var1 ^ 23995562185428L) >>> 56);
         var10 = (var1 ^ 23995562185428L) << 8 >>> 8;
         var12 = (var1 ^ 130930619062504L) >>> 16;
         var14 = (int)((var1 ^ 130930619062504L) << 48 >>> 48);
         var15 = var1 ^ 131527067676869L;
         this.k(var15, var3, var5);
         var17 = 0;
         var18 = this.C[var3];
         var19 = this.U[var3];
         int var10000 = ((Float.isNaN(var18)) ? 1 : 0);
         if (var17 == 0) {
            if (var10000 != 0) {
               return;
            }

            var22 = this.A[var3];
            if (var17 != 0) {
               break label123;
            }

            double var33;
            var10000 = (var33 = var22 - (double)var18) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
         }

         if (var10000 < 0) {
            return;
         }

         var22 = this.A[var3];
      }

      float var10001 = var19;
      if (var17 == 0) {
         if (var22 >= (double)var19) {
            return;
         }

         var22 = this.A[var3];
         var10001 = var7;
      }

      label126: {
         double var20 = var22 - (double)var10001;
         var22 = var20;
         var30 = (double)var19;
         if (var1 > 1L) {
            if (var17 != 0) {
               break label126;
            }

            var30 -= 0.001;
         }

         label127: {
            double var34;
            int var24 = (var34 = var20 - var30) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
            if (var1 > 0L) {
               if (var24 < 0) {
                  break label127;
               }

               var24 = ((var4.V) ? 1 : 0);
            }

            if (var1 >= 0L) {
               label93: {
                  if (var24 != 0) {
                     this.x(var3, var4, (byte)var9, var10, var19);
                     if (var1 <= 0L) {
                        break label93;
                     }

                     if (var17 == 0) {
                        return;
                     }
                  }

                  this.A[var3] = (double)var19 + 0.02;
               }

               var24 = var17;
               this.X[var3] = Math.max(this.X[var3], 0.08F);
            }

            if (var24 == 0) {
               return;
            }
         }

         var22 = var20;
         var30 = (double)var18;
      }

      label80: {
         label128: {
            double var35;
            int var25 = (var35 = var22 - var30) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
            if (var17 == 0) {
               label130: {
                  if (var25 < 0) {
                     var26 = this.A;
                     var31 = var3;
                     if (var1 < 1L) {
                        break label130;
                     }

                     this.A[var3] = (double)var18 - 0.02;
                     this.X[var3] = Math.min(this.X[var3], 0.0F);
                     if (var17 == 0) {
                        return;
                     }
                  }

                  this.H[var3] = this.H[var3] - (double)var6;
                  var26 = this.F;
                  if (var1 < 1L) {
                     break label80;
                  }

                  var31 = var3;
               }

               var26[var31] -= (double)var8;
               var27 = this;
               if (var17 != 0) {
                  break label128;
               }

               this.h9[var3] = 0.0F;
               this.Q[var3] = 0.0F;
               this.k(var15, var3, var5);
               var25 = ((Float.isNaN(this.C[var3])) ? 1 : 0);
            }

            if (var25 != 0) {
               return;
            }

            var27 = this;
         }

         var26 = var27.A;
      }

      label131: {
         var22 = var26[var3];
         float[] var32 = this.C;
         int var10002 = var17;
         if (var1 >= 1L) {
            if (var17 == 0) {
               if (!(var22 >= (double)this.C[var3])) {
                  return;
               }

               var29 = this;
               if (var17 != 0) {
                  break label131;
               }

               var22 = this.A[var3];
               var32 = this.U;
            }

            var10002 = var3;
         }

         if (!(var22 < (double)var32[var10002])) {
            return;
         }

         var29 = this;
      }

      var29.i(var12, var3, (char)var14);
   }

   private void x(int var1, AmbienceISO88591 var2, byte var3, long var4, float var6) {
      float var13;
      AmbienceISO885912 var14;
      label33: {
         label32: {
            label31: {
               long var7 = (long)var3 << 56 | var4 << 8 >>> 8;
               long var9 = var7 ^ 42884769461698L;
               byte var12 = ((this.hT[var1]) ? (byte)1 : (byte)0);
               byte var11 = 0;
               this.A[var1] = (double)var6 + (var2.F == 2 ? 0.012 : (double)this.r[var1] * 0.6);
               this.h9[var1] = 0.0F;
               this.X[var1] = 0.0F;
               this.Q[var1] = 0.0F;
               var13 = var2.J + (var2.y - var2.J) * this.S(var9);
               int var10000 = var12;
               byte var10001 = var11;
               if (var4 >= 0L) {
                  if (var11 == 0) {
                     if (var12 == 0) {
                        break label31;
                     }

                     var10000 = var2.F;
                  }

                  var10001 = 2;
               }

               if (var10000 == var10001) {
                  var14 = this;
                  if (var4 < 0L) {
                     break label33;
                  }

                  this.j[var1] = 3;
                  var13 += 2.0F;
                  if (var11 == 0) {
                     break label32;
                  }
               }
            }

            this.j[var1] = 2;
         }

         this.h[var1] = var13;
         var14 = this;
      }

      var14.o[var1] = var13;
   }

   private void K(int var1, AmbienceISO88591 var2, AmbienceISO885912.Inner_v var3, float var4, long var5, float var7) {
      double[] var31 = null;
      AmbienceISO885912 var32 = null;
      double var30 = 0.0;
      long var8 = (var5 ^ 67177453881586L) >>> 16;
      int var10 = (int)((var5 ^ 67177453881586L) << 48 >>> 48);
      long var11 = var5 ^ 40937270565384L;
      long var13 = var5 ^ 67705217032415L;
      long var15 = var5 ^ 132896300627724L;
      this.h[var1] = this.h[var1] - var4;
      boolean var17 = false;
      float var36;
      int var10000 = (var36 = this.h[var1] - 0.0F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
      if (!var17) {
         if (var10000 <= 0) {
            this.i(var8, var1, (char)var10);
            return;
         }

         var10000 = var2.F;
      }

      int var10001 = ((var17) ? 1 : 0);
      if (var5 > 0L) {
         if (!var17) {
            if (var10000 != 2) {
               return;
            }

            this.Q(var11, var1, var7);
            var10000 = this.j[var1];
         }

         var10001 = ((var17) ? 1 : 0);
      }

      if (var5 > 0L) {
         if ((var10001 == 0)) {
            if (var10000 == 3) {
               double var35;
               label80: {
                  label122: {
                     var31 = this.H;
                     var10001 = var1;
                     var35 = this.H[var1];
                     float var10003 = var3.Z * 0.12F * var3.o;
                     if (var5 > 1L) {
                        var35 += (double)(var10003 * var4);
                        if (var17) {
                           break label80;
                        }

                        this.H[var1] = var35;
                        var31 = this.F;
                        var10001 = var1;
                        if (var5 < 1L) {
                           break label122;
                        }

                        var35 = this.F[var1];
                        var10003 = var3.W * 0.12F * var3.o * var4;
                     }

                     label72: {
                        var31[var10001] = var35 + (double)var10003;
                        this.k(var13, var1, var3.Y);
                        if (!this.hT[var1]) {
                           var32 = this;
                           if (var5 <= 0L) {
                              break label72;
                           }

                           this.j[var1] = 2;
                           if (!var17) {
                              return;
                           }
                        }

                        var32 = this;
                     }

                     var31 = var32.A;
                     var10001 = var1;
                  }

                  var35 = (double)this.U[var1] + 0.012;
               }

               var31[var10001] = var35;
               return;
            }

            var10000 = ((var3.w) ? 1 : 0);
         }

         var10001 = ((var17) ? 1 : 0);
      }

      if ((var10001 == 0)) {
         if (var10000 == 0) {
            return;
         }

         var10000 = 0;
      }

      int var18 = var10000;

      double var19;
      double var21;
      label118: {
         while (var18 < var3.M) {
            var19 = this.H[var1] - var3.y[var18];
            boolean var29 = var17;
            var21 = this.F[var1] - var3.I[var18];
            double var23 = this.A[var1] - var3.F[var18];
            float var25 = (float)Math.sqrt((double)(var3.C[var18] * var3.C[var18] + var3.L[var18] * var3.L[var18]));
            double var26 = var19 * var19 + var21 * var21;
            if (var5 > 0L) {
               if (!var17) {
                  label110:
                  if (var25 > 1.2F) {
                     var30 = var26;
                     double var33 = 0.8;
                     if (!var17) {
                        if (!(var26 < 0.8)) {
                           break label110;
                        }

                        var30 = var23;
                        if (var5 > 0L) {
                           if (var17) {
                              break label118;
                           }

                           var30 = Math.abs(var23);
                        }

                        var33 = 0.7;
                     }

                     if (var30 < var33) {
                        var30 = Math.sqrt(Math.max(var26, 1.0E-4));
                        break label118;
                     }
                  }

                  var18++;
               }

               var29 = var17;
            }

            if (var29) {
               break;
            }
         }

         return;
      }

      float var28 = (float)var30;
      this.j[var1] = 1;
      this.hm[var1] = 0.0F;
      this.e[var1] = Math.min(this.e[var1], this.p[var1] * 0.5F);
      this.h9[var1] = (float)var19 / var28 * 0.9F + var3.C[var18] * 0.35F;
      this.X[var1] = 1.2F + 0.8F * this.S(var15);
      this.Q[var1] = (float)var21 / var28 * 0.9F + var3.L[var18] * 0.35F;
      this.A[var1] = this.A[var1] + 0.05;
   }

   private boolean L(long var1, int var3, AmbienceISO885912.Inner_v var4) {
      AmbienceISO885912 var28;
      label58: {
         long var5;
         int var7;
         label51: {
            var5 = (var1 ^ 71305858386560L) >>> 16;
            var7 = (int)((var1 ^ 71305858386560L) << 48 >>> 48);
            long var8 = var1 ^ 41040275620219L;
            double var11 = (this.H[var3] - var4.s) / (double)var4.g;
            boolean var10 = false;
            double var13 = (this.A[var3] - var4.h) / (double)var4.n;
            double var15 = (this.F[var3] - var4.G) / (double)var4.g;
            double var17 = var11 * var11 + var13 * var13 + var15 * var15;
            double var29;
            int var10000 = (var29 = var17 - 1.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
            if (!var10) {
               if (var10000 <= 0) {
                  return true;
               }

               var28 = this;
               if (var10) {
                  break label51;
               }

               var10000 = this.j[var3];
            }

            label53: {
               boolean var10001 = true;
               if (var1 >= 1L) {
                  if (var10000 != 1) {
                     break label53;
                  }

                  double var30;
                  var10000 = (var30 = var17 - 2.25) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                  var10001 = var10;
               }

               if (var10001) {
                  return var10000 != 0;
               }

               if (var10000 < 0) {
                  double var19 = -0.97 / Math.sqrt(var17);
                  if (var10) {
                     return false;
                  }

                  double var21 = var4.s + var11 * var19 * (double)var4.g;
                  double var23 = var4.h + var13 * var19 * (double)var4.n;
                  double var25 = var4.G + var15 * var19 * (double)var4.g;
                  var28 = this;
                  if (var1 < 1L) {
                     break label58;
                  }

                  if (this.j(var4.Y, var21, var23, var25, var8, dev.purxiy.features.ambience.AmbienceISO88591.e.get(this.k[var3]).V)) {
                     this.H[var3] = var21;
                     this.A[var3] = var23;
                     this.F[var3] = var25;
                     var28 = this;
                     break label58;
                  }
               }
            }

            var28 = this;
         }

         var28.i(var5, var3, (char)var7);
         return false;
      }

      var28.h7[var3] = b(27857, 5258690242335191448L ^ var1);
      return true;
   }

   private float J(int var1, long var2, AmbienceISO88591 var4, AmbienceISO885912.Inner_v var5, float var6, byte var7) {
      float var11;
      label23: {
         float var28;
         label22: {
            label25: {
               long var8 = var2 << 8 | (long)var7 << 56 >>> 56;
               var11 = this.G[var1];
               boolean var10 = false;
               AmbienceISO885912 var10000 = this;
               if (!var10) {
                  if (this.j[var1] != 1) {
                     break label25;
                  }

                  var10000 = this;
               }

               var28 = var10000.e[var1];
               if (var2 <= 1L) {
                  break label22;
               }

               float var12 = var28;
               float var13 = this.p[var1];
               var11 *= smoothstep(0.0F, var4.O, var12) * (1.0F - smoothstep(var13 - var4.P, var13, var12));
               if (!var10) {
                  break label23;
               }
            }

            var28 = var11 * Math.min(1.0F, this.h[var1] / Math.min(1.5F, this.o[var1] * 0.6F));
         }

         var11 = var28;
      }

      double var27 = this.H[var1] - var5.s;
      double var14 = this.A[var1] - var5.h;
      double var16 = this.F[var1] - var5.G;
      double var18 = var27 / (double)var5.g;
      double var20 = var14 / (double)var5.n;
      double var22 = var16 / (double)var5.g;
      float var24 = (float)Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
      float var25 = (float)Math.sqrt(var27 * var27 + var14 * var14 + var16 * var16);
      var11 *= (1.0F - smoothstep(0.72F, 1.0F, var24)) * smoothstep(0.7F, 1.7F, var25);
      this.y[var1] = this.y[var1] + (this.a(var1, var5) - this.y[var1]) * var6;
      return var11 * this.y[var1];
   }

   private float a(int var1, AmbienceISO885912.Inner_v var2) {
      float var3 = 1.0F - var2.c * this.D[var1] * (1.0F - var2.N);
      return Math.clamp((var3 - this.h4[var1]) / 0.12F + 0.5F, 0.0F, 1.0F);
   }

   private void i(long var1, int var3, char var4) {
      long var5 = var1 << 16 | (long)var4 << 48 >>> 48;
      long var7 = var5 ^ 76719600762878L;
      this.j[var3] = 0;
      this.hb[var3] = 0.2F + 1.2F * this.S(var7);
   }

   private boolean X(char var1, int var2, int var3, char var4, AmbienceISO88591 var5, AmbienceISO885912.Inner_v var6) {
      float[] var42 = null;
      float var44 = 0.0F;
      float[] var45 = null;
      long var7 = (long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var9 = var7 ^ 84307277348976L;
      long var11 = var7 ^ 80825089532478L;
      long var13 = var7 ^ 48932306502120L;
      long var15 = var7 ^ 14083254613485L;
      float var18 = this.S(var15) * 2.0F - 1.0F;
      float var19 = this.S(var15) * (float) (Math.PI * 2);
      float var20 = (float)Math.sqrt((double)(1.0F - var18 * var18));
      float var21 = 2.6F / var6.g;
      float var22 = var21 + (1.0F - var21) * this.S(var15);
      double var23 = var6.s + (double)(var20 * class_3532.method_15362((double)var19) * var22 * var6.g);
      double var25 = var6.h + (double)(var18 * var22 * var6.n);
      boolean var17 = false;
      double var27 = var6.G + (double)(var20 * class_3532.method_15374((double)var19) * var22 * var6.g);
      double var29 = var23 - var6.s;
      double var31 = var25 - var6.h;
      double var33 = var27 - var6.G;
      double var51;
      int var10000 = (var51 = var29 * var29 + var31 * var31 + var33 * var33 - 6.7599993F) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
      if (!var17) {
         label88:
         if (var10000 >= 0) {
            int var10001;
            float var10002;
            label104: {
               AmbienceISO885912 var41 = this;
               if (!var17) {
                  if (!this.j(var6.Y, var23, var25, var27, var13, var5.V)) {
                     break label88;
                  }

                  this.H[var2] = var23;
                  this.A[var2] = var25;
                  this.F[var2] = var27;
                  this.h9[var2] = 0.0F;
                  if (var4 > 0) {
                     this.X[var2] = 0.0F;
                     this.Q[var2] = 0.0F;
                     var42 = this.p;
                     var10001 = var2;
                     var10002 = var5.w + (var5.r - var5.w) * this.S(var15);
                     if (var17) {
                        break label104;
                     }

                     var42[var2] = var10002;
                  }

                  var41 = this;
               }

               var42 = var41.e;
               var10001 = var2;
               AmbienceISO885912 var49 = this;
               if (var1 >= 0) {
                  if (!this.hA[var2]) {
                     var10002 = 0.0F;
                     break label104;
                  }

                  var49 = this;
               }

               var10002 = var49.S(var15) * this.p[var2] * 0.8F;
            }

            var42[var10001] = var10002;
            var10000 = ((this.hA[var2]) ? 1 : 0);
            int var47 = ((var17) ? 1 : 0);
            if (var1 >= 0) {
               if (!var17) {
                  if (var10000 != 0) {
                     this.G[var2] = 0.0F;
                     this.hA[var2] = false;
                  }

                  var10000 = var5.F;
               }

               var47 = ((var17) ? 1 : 0);
            }

            label75: {
               label74: {
                  if ((var47 == 0)) {
                     if (var10000 != 0) {
                        break label74;
                     }

                     var44 = this.S(var15);
                     if (var17) {
                        break label75;
                     }

                     float var52;
                     var10000 = (var52 = var44 - 0.08F) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1);
                  }

                  if (var10000 < 0) {
                     var44 = 1.5F;
                     break label75;
                  }
               }

               var44 = 1.0F;
            }

            float var10003;
            label64: {
               float var35 = var44;
               float var36 = this.S(var15);
               var45 = this.r;
               var47 = var2;
               if (var3 >= 0) {
                  var10002 = var5.j;
                  var10003 = var5.k;
                  if (var17) {
                     break label64;
                  }

                  this.r[var2] = (var5.j + (var5.k - var5.j) * var36 * var36) * var35;
                  this.d[var2] = (float)Math.pow((double)this.S(var15), 1.35);
                  this.T[var2] = this.S(var15);
                  this.h4[var2] = this.S(var15);
                  this.S[var2] = this.S(var15) * (float) (Math.PI * 2);
                  this.hY[var2] = 0.5F + 0.9F * this.S(var15);
                  this.t[var2] = this.S(var15) * (float) (Math.PI * 2);
                  var45 = this.K;
                  var47 = var2;
               }

               var10002 = var5.s + (var5.B - var5.s) * this.S(var15);
               var10003 = this.S(var15) < 0.5F ? -1.0F : 1.0F;
            }

            var45[var47] = var10002 * var10003;
            boolean var46 = var17;
            if (var4 > 0) {
               if (!var17) {
                  if (var5.F == 2) {
                     this.t(var9, var2);
                     float var37 = this.S(var15) * 2.0F - 1.0F;
                     float var38 = (this.S(var15) * 2.0F - 1.0F) * 0.45F;
                     float var39 = this.S(var15) * 2.0F - 1.0F;
                     float var40 = Math.abs(this.K[var2]) / Math.max(1.0E-4F, (float)Math.sqrt((double)(var37 * var37 + var38 * var38 + var39 * var39)));
                     this.a[var2] = var37 * var40;
                     this.c[var2] = var38 * var40;
                     this.P[var2] = var39 * var40;
                  }

                  this.j[var2] = 1;
                  this.hm[var2] = 0.0F;
                  this.h7[var2] = b(20524, 6849887628644421111L ^ var7);
                  this.k(var11, var2, var6.Y);
                  this.y[var2] = this.a(var2, var6);
               }

               var46 = true;
            }

            return var46;
         }

         var10000 = 0;
      }

      return var10000 != 0;
   }

   private boolean j(class_638 var1, double var2, double var4, double var6, long var8, boolean var10) {
      boolean var11;
      class_2339 var12;
      label63: {
         var12 = this.B.method_10102(var2, var4, var6);
         var11 = false;
         int var10000 = ((var10) ? 1 : 0);
         boolean var10001 = var11;
         if (var8 > 1L) {
            if (!var11) {
               if (!var10) {
                  break label63;
               }

               double var18;
               var10000 = (var18 = var4 - (double)var1.method_8624(class_2903.field_13197, var12.method_10263(), var12.method_10260())) == 0.0
                  ? 0
                  : (var18 < 0.0 ? -1 : 1);
            }

            var10001 = var11;
         }

         if (var10001) {
            return var10000 != 0;
         }

         if (var10000 < 0) {
            return false;
         }
      }

      class_2680 var13 = var1.method_8320(var12);
      class_2680 var15 = var13;
      if (!var11) {
         boolean var16 = var13.method_26227().method_15769();
         if (var8 <= 1L) {
            return var16;
         }

         if (!var16) {
            return false;
         }

         var15 = var13;
      }

      class_265 var14 = var15.method_26220(var1, var12);
      boolean var17 = var14.method_1110();
      if (!var11) {
         if (!var17) {
            double var19;
            int var21 = (var19 = var4 - ((double)var12.method_10264() + var14.method_1091(class_2351.field_11052))) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            if (var11) {
               return var21 != 0;
            }

            if (var21 >= 0) {
               double var20;
               int var22 = (var20 = var4 - ((double)var12.method_10264() + var14.method_1105(class_2351.field_11052))) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
               if (var11) {
                  return var22 != 0;
               }

               if (var22 < 0) {
                  return false;
               }
            }
         }

         var17 = true;
      }

      return var17;
   }

   private void k(long var1, int var3, class_638 var4) {
      byte var5;
      class_2339 var6;
      label47: {
         var6 = this.B.method_10102(this.H[var3], this.A[var3], this.F[var3]);
         var5 = 0;
         long var7 = var6.method_10063();
         int var10000 = var5;
         if (var1 > 1L) {
            if ((var5) != 0) {
               break label47;
            }

            long var14;
            var10000 = (var14 = var7 - this.h7[var3]) == 0L ? 0 : (var14 < 0L ? -1 : 1);
         }

         if ((var10000 == 0)) {
            return;
         }

         this.h7[var3] = var7;
      }

      float[] var13;
      int var10001;
      label38: {
         label48: {
            class_2680 var9 = var4.method_8320(var6);
            class_265 var10 = var9.method_26220(var4, var6);
            class_3610 var11 = var9.method_26227();
            boolean var12 = var10.method_1110();
            if ((var5 == 0)) {
               if (!var12) {
                  var13 = this.C;
                  var10001 = var3;
                  if (var1 <= 0L) {
                     break label38;
                  }

                  this.C[var3] = (float)((double)var6.method_10264() + var10.method_1091(class_2351.field_11052));
                  this.U[var3] = (float)((double)var6.method_10264() + var10.method_1105(class_2351.field_11052));
                  this.hT[var3] = false;
                  if ((var5 == 0)) {
                     break label48;
                  }
               }

               var12 = var11.method_15769();
            }

            if (!var12) {
               var13 = this.C;
               var10001 = var3;
               if (var1 <= 0L) {
                  break label38;
               }

               this.C[var3] = (float)var6.method_10264();
               this.U[var3] = (float)var6.method_10264() + var11.method_15763(var4, var6);
               this.hT[var3] = true;
               if ((var5 == 0)) {
                  break label48;
               }
            }

            this.C[var3] = Float.NaN;
            this.U[var3] = Float.NaN;
            this.hT[var3] = false;
         }

         this.D[var3] = (float)var4.method_8314(class_1944.field_9284, var6) / 15.0F;
         var13 = this.hC;
         var10001 = var3;
      }

      var13[var10001] = (float)var4.method_8314(class_1944.field_9282, var6) / 15.0F;
   }

   private void t(long var1, int var3) {
      long var4 = var1 ^ 70791030044061L;
      float var6 = this.S(var4);
      float var7 = this.S(var4) * (float) (Math.PI * 2);
      float var8 = this.S(var4) * (float) (Math.PI * 2);
      float var9 = (float)Math.sqrt((double)(1.0F - var6));
      float var10 = (float)Math.sqrt((double)var6);
      this.s[var3] = var9 * class_3532.method_15374((double)var7);
      this.z[var3] = var9 * class_3532.method_15362((double)var7);
      this.L[var3] = var10 * class_3532.method_15374((double)var8);
      this.x[var3] = var10 * class_3532.method_15362((double)var8);
   }

   private void Y(int var1, float var2) {
      float var3 = this.s[var1];
      float var4 = this.z[var1];
      float var5 = this.L[var1];
      float var6 = this.x[var1];
      float var7 = this.a[var1] * 0.5F * var2;
      float var8 = this.c[var1] * 0.5F * var2;
      float var9 = this.P[var1] * 0.5F * var2;
      this.Y(
         var1,
         var3 + var6 * var7 + (var8 * var5 - var9 * var4),
         var4 + var6 * var8 + (var9 * var3 - var7 * var5),
         var5 + var6 * var9 + (var7 * var4 - var8 * var3),
         var6 - (var7 * var3 + var8 * var4 + var9 * var5)
      );
   }

   private void Q(long var1, int var3, float var4) {
      float var6 = this.T[var3] * (float) Math.PI;
      float var7 = 0.70710677F;
      float var8 = class_3532.method_15362((double)var6);
      float var9 = class_3532.method_15374((double)var6);
      float var10 = -var7 * var8;
      float var11 = var7 * var9;
      float var12 = var7 * var9;
      boolean var5 = false;
      float var13 = var7 * var8;
      float var14 = var10 * this.s[var3] + var11 * this.z[var3] + var12 * this.L[var3] + var13 * this.x[var3];
      float var10000 = var14;
      if (!var5) {
         if (var14 < 0.0F) {
            var10 = -var10;
            var11 = -var11;
            var12 = -var12;
            var13 = -var13;
         }

         var10000 = Math.abs(var14);
      }

      if (!(var10000 > 0.999999F)) {
         this.Y(
            var3,
            this.s[var3] + (var10 - this.s[var3]) * var4,
            this.z[var3] + (var11 - this.z[var3]) * var4,
            this.L[var3] + (var12 - this.L[var3]) * var4,
            this.x[var3] + (var13 - this.x[var3]) * var4
         );
      }
   }

   private void Y(int var1, float var2, float var3, float var4, float var5) {
      float var6 = (float)(1.0 / Math.sqrt((double)(var2 * var2 + var3 * var3 + var4 * var4 + var5 * var5)));
      this.s[var1] = var2 * var6;
      this.z[var1] = var3 * var6;
      this.L[var1] = var4 * var6;
      this.x[var1] = var5 * var6;
   }

   private float S(long var1) {
      long var3 = this.J;
      short var10002 = 3867;
      long var10003 = 516137466507038000L ^ var1;
      var3 ^= var3 << 13;
      var10002 = 25751;
      var10003 = 1691556608208987837L ^ var1;
      var3 ^= var3 >>> 7;
      var10002 = 15350;
      var10003 = 286082856232040921L ^ var1;
      var3 ^= var3 << 17;
      this.J = var3;
      short var10001 = 14664;
      long var10 = 6257201708510460772L ^ var1;
      return (float)(var3 >>> 40) * 5.9604645E-8F;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      long var6 = 10239447295661L;
      long[] var12 = new long[7];
      int var9 = 0;
      String var10 = "\u008dÑ\u0018q4Ãn\u001cû\u008dLi[ñ_\u0088ÚC\\«y«¿\u009b¨ ïoùrì\u0098çj\u008a\u009f0¥Zé";
      int var11 = "\u008dÑ\u0018q4Ãn\u001cû\u008dLi[ñ_\u0088ÚC\\«y«¿\u009b¨ ïoùrì\u0098çj\u008a\u009f0¥Zé".length();
      int var8 = 0;

      label29:
      while (true) {
         int var10001 = var8;
         var8 += 8;
         byte[] var13 = var10.substring(var10001, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var12;
         var10001 = var9++;
         long var10002 = ((long)var13[0] & 255L) << 56
            | ((long)var13[1] & 255L) << 48
            | ((long)var13[2] & 255L) << 40
            | ((long)var13[3] & 255L) << 32
            | ((long)var13[4] & 255L) << 24
            | ((long)var13[5] & 255L) << 16
            | ((long)var13[6] & 255L) << 8
            | (long)var13[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var28 = var10002 ^ var6;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var28;
                  if (var8 >= var11) {
                     ab = var12;
                     bb = new Integer[7];
                     short var15 = 24082;
                     l = 2;
                     short var16 = 25346;
                     i = 2400;
                     short var17 = 2673;
                     g = 3;
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "ß\u000fµ\u00011\u001b¯ÎÈú\u0092ºÀ*\u00132";
                     int var3 = "ß\u000fµ\u00011\u001b¯ÎÈú\u0092ºÀ*\u00132".length();
                     int var0 = 0;

                     do {
                        int var23 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var23, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var23 = var1++;
                        var28 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var6;
                        var10003 = -1;
                        var4[var23] = var28;
                     } while (var0 < var3);

                     cb = var4;
                     db = new Long[2];
                     break label29;
                  }
                  break;
               default:
                  var10000[var10001] = var28;
                  if (var8 < var11) {
                     continue label29;
                  }

                  var10 = "ÛP\u0098tg\u000b±nð]\u0015Ì\u0006:\u008bí";
                  var11 = "ÛP\u0098tg\u000b±nð]\u0015Ì\u0006:\u008bí".length();
                  var8 = 0;
            }

            int var19 = var8;
            var8 += 8;
            var13 = var10.substring(var19, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var12;
            var10001 = var9++;
            var10002 = ((long)var13[0] & 255L) << 56
               | ((long)var13[1] & 255L) << 48
               | ((long)var13[2] & 255L) << 40
               | ((long)var13[3] & 255L) << 32
               | ((long)var13[4] & 255L) << 24
               | ((long)var13[5] & 255L) << 16
               | ((long)var13[6] & 255L) << 8
               | (long)var13[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 6479) & 32767;
      if (db[var3] == null) {
         db[var3] = cb[var3] ^ var1;
      }

      return db[var3];
   }

   static final class Inner_v {
      static final int T;
      class_638 Y;
      double s;
      double h;
      double G;
      float g;
      float n;
      float P;
      float o;
      float z;
      float c;
      float N;
      float Z;
      float W;
      boolean w;
      float d;
      double V;
      double l;
      double H;
      int M;
      final double[] y = new double[8];
      final double[] F = new double[8];
      final double[] I = new double[8];
      final float[] t = new float[8];
      final float[] C = new float[8];
      final float[] r = new float[8];
      final float[] L = new float[8];

      static {
         long var2 = 126790434910278L;
         long var10002 = 5010579180603404366L ^ var2;
         byte var10001 = -1;
         long var0 = var10002;
         T = (int)var0;
      }
   }
}
