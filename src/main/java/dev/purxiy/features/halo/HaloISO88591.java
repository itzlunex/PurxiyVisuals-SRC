package dev.purxiy.features.halo;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector4f;

final class HaloISO88591 {
   static int h;
   static int a;
   static int e;
   private final float[] H = new float[256];
   private final float[] A = new float[256];
   private final float[] K = new float[256];
   private final float[] l = new float[256];
   private final float[] G = new float[256];
   private final float[] B = new float[288];
   private final float[] O = new float[288];
   private final float[] X = new float[288];
   private final float[] y = new float[288];
   private final float[] k = new float[288];
   private final float[] v = new float[288];
   private final float[] E = new float[288];
   private final float[] i = new float[288];
   private final float[] V = new float[288];
   private final int[] R = new int[288];
   private final int[] q = new int[288];
   private int f;
   private final int[] T = new int[64];
   private final int[] s = new int[64];
   private final int[] C = new int[64];
   private final int[] n = new int[64];
   private final float[] m = new float[64];
   private final float[] z = new float[64];
   private final float[] P = new float[256];
   private int x;
   private float I;
   private float t;
   private float j;
   float U;
   private final Vector4f r = new Vector4f();
   private final float[] D = new float[16];
   private static final String[] b;
   private static final String[] c;
   private static long[] d;
   private static Integer[] g;

   boolean project(HaloISO885915 var1, HaloISO88591.Inner_k var2) {
      long var3 = 136009527628767L;
      long var5 = var3 ^ 76705100132379L;
      long var7 = var3 ^ 22967582216164L;
      long var9 = var3 ^ 111283456570025L;
      long var11 = var3 ^ 129288359836725L;
      this.f = 0;
      this.x = 0;
      if (var1.j != 0 && !(var2.a <= 0.003F) && var2.Y > 0 && var2.c > 0) {
         float var13 = var2.Q - var2.F;
         float var14 = var2.E - var2.d;
         float var15 = var2.I - var2.p;

         for (int var16 = 0; var16 < var1.V; var16++) {
            this.r.set(var1.g[var16], var1.e[var16], var1.s[var16], 1.0F);
            var2.D.transform(this.r);
            if (this.r.w < 0.02F) {
               return false;
            }

            this.H[var16] = (this.r.x / this.r.w * 0.5F + 0.5F) * (float)var2.Y;
            this.A[var16] = (this.r.y / this.r.w * 0.5F + 0.5F) * (float)var2.c;
            this.l[var16] = var2.t / this.r.w;
            float var17 = var1.g[var16] - var2.F;
            float var18 = var1.e[var16] - var2.d;
            float var19 = var1.s[var16] - var2.p;
            this.K[var16] = (float)Math.sqrt((double)(var17 * var17 + var18 * var18 + var19 * var19));
            this.G[var16] = (var1.g[var16] - var2.Q) * var13 + (var1.e[var16] - var2.E) * var14 + (var1.s[var16] - var2.I) * var15;
         }

         for (int var20 = 0; var20 < var1.j; var20++) {
            if (var1.R[var20] == 1) {
               if (this.p(var9, 1, var1.y[var20])) {
                  this.k(var5, var1, var1.N[var20]);
                  this.N(var11);
               }
            } else {
               this.z(var1, var20, var7);
            }
         }

         if (this.x == 0) {
            return false;
         } else {
            int var21 = 0;

            while (var21 < this.x) {
               this.n[var21] = var21++;
            }

            for (int var22 = 1; var22 < this.x; var22++) {
               int var23 = this.n[var22];
               float var24 = this.z[var23];

               int var25;
               for (var25 = var22 - 1; var25 >= 0 && this.z[this.n[var25]] < var24; var25--) {
                  this.n[var25 + 1] = this.n[var25];
               }

               this.n[var25 + 1] = var23;
            }

            this.I = Math.max(0.0F, this.I);
            this.t = Math.max(0.0F, this.t);
            this.j = Math.min((float)var2.Y, this.j);
            this.U = Math.min((float)var2.c, this.U);
            return this.j > this.I && this.U > this.t;
         }
      } else {
         return false;
      }
   }

   private void z(HaloISO885915 var1, int var2, long var3) {
      HaloISO88591 var29 = null;
      HaloISO88591 var33 = null;
      long var5;
      long var7;
      int var9;
      int var10;
      int var11;
      long var12;
      long var14;
      byte var16;
      int var17;
      int var18;
      int var10000;
      label226: {
         label229: {
            var5 = var3 ^ 35682778119513L;
            var7 = var3 ^ 89201146773503L;
            long var10001 = var3 ^ 79205120591587L;
            var9 = (int)((var3 ^ 79205120591587L) >>> 32);
            var10 = (int)((var3 ^ 79205120591587L) << 32 >>> 48);
            var11 = (int)(var10001 << 48 >>> 48);
            var12 = var3 ^ 125162803543373L;
            var14 = var3 ^ 107158433084369L;
            var17 = var1.N[var2];
            var16 = 0;
            var18 = var1.A[var2];
            var10000 = ((var1.w[var2]) ? 1 : 0);
            if (var16 == 0) {
               if (var10000 == 0) {
                  break label229;
               }

               var10000 = var18;
            }

            byte var34 = var16;
            if (var3 > 1L) {
               if (var16 != 0) {
                  break label226;
               }

               var34 = 2;
            }

            if (var10000 > var34) {
               var10000 = 1;
               break label226;
            }
         }

         var10000 = 0;
      }

      int var19;
      int var20;
      byte var35;
      label213: {
         var19 = var10000;
         var20 = 0;
         var10000 = var19;
         label212:
         if (var16 == 0) {
            label210:
            if (var19 != 0) {
               var20 = -1;
               int var21 = 0;

               while (true) {
                  label205:
                  if (var21 < var18) {
                     var10000 = var16;
                     if (var3 > 0L) {
                        if (var16 != 0) {
                           break label210;
                        }

                        var10000 = ((r(var9, this.G[var17 + var21], var10, var11)) ? 1 : 0);
                     }

                     label202: {
                        if (var3 >= 1L) {
                           if (var16 == 0) {
                              if (var10000 == (r(var9, this.G[var17 + (var21 + var18 - 1) % var18], var10, var11) ? 1 : 0)) {
                                 break label202;
                              }

                              var10000 = var21;
                           }

                           var20 = var10000;
                           var10000 = var16;
                           if (var3 <= 0L) {
                              break;
                           }
                        }

                        if (var10000 == 0) {
                           break label205;
                        }
                     }

                     var21++;
                     if (var16 == 0) {
                        continue;
                     }
                  }

                  if (var3 < 1L) {
                     break label210;
                  }

                  var10000 = var20;
                  break;
               }

               var35 = var16;
               if (var3 < 1L) {
                  break label213;
               }

               if (var16 != 0) {
                  break label212;
               }

               if (var10000 < 0) {
                  byte var28 = ((this.p(var12, 0, 0.0F)) ? (byte)1 : (byte)0);
                  if (var16 == 0) {
                     if (var28 == 0) {
                        return;
                     }

                     var28 = 0;
                  }

                  var21 = var28;

                  while (true) {
                     if (var21 <= var18) {
                        var29 = this;
                        if (var16 != 0) {
                           break;
                        }

                        this.k(var7, var1, var17 + var21 % var18);
                        var21++;
                        if (var16 == 0) {
                           continue;
                        }
                     }

                     if (var3 <= 0L) {
                        return;
                     }

                     var29 = this;
                     break;
                  }

                  var29.N(var14);
                  return;
               }
            }

            var10000 = var19;
         }

         var35 = var16;
      }

      label177: {
         if (var3 > 0L) {
            if (var35 == 0) {
               if (var10000 != 0) {
                  var10000 = var18;
                  break label177;
               }

               var10000 = var18;
            }

            var35 = 1;
         }

         var10000 -= var35;
      }

      int var26 = var10000;
      int var22 = var17 + var20;
      var10000 = ((this.p(var12, 0, 0.0F)) ? 1 : 0);
      var35 = var16;
      if (var3 > 0L) {
         if (var16 == 0) {
            if (var10000 == 0) {
               return;
            }

            var10000 = var19;
         }

         var35 = var16;
      }

      if (var35 == 0) {
         if (var10000 != 0) {
            this.K(var1, var5, var17 + (var20 + var18 - 1) % var18, var22);
         }

         this.k(var7, var1, var22);
         var10000 = 1;
      }

      int var23 = var10000;

      while (true) {
         if (var23 <= var26) {
            int var24 = var17 + (var20 + var23) % var18;
            var10000 = var16;
            if (var3 >= 1L) {
               if (var16 != 0) {
                  break;
               }

               var10000 = ((r(var9, this.G[var22], var10, var11)) ? 1 : 0);
            }

            var35 = var16;
            if (var3 > 1L) {
               if (var16 == 0) {
                  if (var10000 != (r(var9, this.G[var24], var10, var11) ? 1 : 0)) {
                     label238: {
                        var33 = this;
                        if (var3 >= 0L) {
                           if (var16 != 0) {
                              break label238;
                           }

                           this.K(var1, var5, var22, var24);
                           this.N(var14);
                           var33 = this;
                        }

                        if (!var33.p(var12, 0, 0.0F)) {
                           return;
                        }

                        var33 = this;
                     }

                     var33.K(var1, var5, var22, var24);
                  }

                  var10000 = var19;
               }

               var35 = var16;
            }

            label147: {
               label146: {
                  label239: {
                     if (var3 >= 1L) {
                        if (var35 == 0) {
                           if (var10000 == 0) {
                              break label239;
                           }

                           var10000 = var23;
                        }

                        var35 = var16;
                     }

                     if (var3 > 0L) {
                        if (var35 != 0) {
                           break label147;
                        }

                        var35 = (byte)(var26);
                     }

                     if (var10000 == var35) {
                        break label146;
                     }
                  }

                  this.k(var7, var1, var24);
               }

               var10000 = var24;
            }

            var22 = var10000;
            var23++;
            if (var16 == 0) {
               continue;
            }
         }

         if (var3 > 1L) {
            this.N(var14);
         }
         break;
      }
   }

   private static boolean r(int var0, float var1, int var2, int var3) {
      boolean var6 = false;
      return var1 < 0.0F;
   }

   private boolean p(long var1, int var3, float var4) {
      boolean var5 = false;
      short var10001 = 0;
      if (var1 >= 0L) {
         if (false) {
            return ((this.x) != 0);
         }

         var10001 = 25953;
         long var10002 = 6053721307323311700L ^ var1;
         var10001 = 64;
      }

      if (this.x < var10001) {
         var10001 = 2970;
         long var9 = 1971440658419632298L ^ var1;
         if (this.f < 288) {
            int var6 = this.x;
            this.T[var6] = this.f;
            this.s[var6] = 0;
            this.C[var6] = var3;
            this.m[var6] = var4;
            return true;
         }
      }

      return false;
   }
   private void N(long var1) {
      HaloISO88591 var18 = null;
      HaloISO88591 var21 = null;
      int var4 = this.x;
      byte var3 = 0;
      int var5 = this.s[var4];
      int var10000 = var3;
      if (var1 >= 1L) {
         if (var3 != 0) {
            return;
         }

         var10000 = var5;
      }

      label134: {
         if (var1 >= 1L) {
            if (var10000 == 0) {
               break label134;
            }

            var10000 = this.C[var4];
         }

         label127: {
            byte var10001 = var3;
            if (var1 > 1L) {
               if (var3 == 0) {
                  if (var10000 != 0) {
                     break label127;
                  }

                  var10000 = var5;
               }

               var10001 = 2;
            }

            if (var10000 < var10001) {
               break label134;
            }
         }

         float var6;
         float var7;
         float var8;
         float var9;
         float var10;
         label109: {
            label135: {
               var6 = 0.0F;
               var7 = Float.MAX_VALUE;
               var8 = Float.MAX_VALUE;
               var9 = -Float.MAX_VALUE;
               var10 = -Float.MAX_VALUE;
               HaloISO88591 var15 = this;
               if (var3 == 0) {
                  if (this.C[var4] != 1) {
                     break label135;
                  }

                  var15 = this;
               }

               float var24;
               var10000 = (var24 = var15.m[var4] - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               if (var3 != 0) {
                  break label109;
               }

               if (var10000 > 0) {
                  var10000 = 1;
                  break label109;
               }
            }

            var10000 = 0;
         }

         int var11 = var10000;
         int var12 = this.T[var4];

         label97: {
            label136: {
               label95:
               while (true) {
                  if (var12 < this.T[var4] + var5) {
                     float var17 = var6;
                     float[] var22 = this.X;
                     int var10002 = var12;
                     if (var1 >= 1L) {
                        var6 += this.X[var12];
                        var18 = this;
                        if (var3 != 0) {
                           break;
                        }

                        var17 = this.y[var12];
                        var22 = this.k;
                        var10002 = var12;
                     }

                     float var13 = var17 + var22[var10002] * (var11 != 0 ? 1.4F : 1.0F) + 1.5F;
                     var7 = Math.min(var7, this.B[var12] - var13);
                     var8 = Math.min(var8, this.O[var12] - var13);
                     var9 = Math.max(var9, this.B[var12] + var13);
                     var10 = Math.max(var10, this.O[var12] + var13);
                     var12++;
                     if (var3 == 0) {
                        continue;
                     }
                  }

                  while (true) {
                     float[] var19 = this.z;
                     int var23 = var4;
                     if (var1 >= 0L) {
                        this.z[var4] = var6 / (float)var5;
                        this.P[var4 * 4] = var7;
                        if (var1 < 0L) {
                           var18 = this;
                           if (var3 != 0) {
                              break label95;
                           }

                           float var14 = this.y[var12] + this.k[var12] * (var11 != 0 ? 1.4F : 1.0F) + 1.5F;
                           var7 = Math.min(var7, this.B[var12] - var14);
                           var8 = Math.min(var8, this.O[var12] - var14);
                           var9 = Math.max(var9, this.B[var12] + var14);
                           var10 = Math.max(var10, this.O[var12] + var14);
                           var12++;
                           if (var3 == 0) {
                              break;
                           }
                           continue;
                        }

                        if (var3 != 0) {
                           this.U = Math.max(this.U, var10);
                           break label136;
                        }

                        this.P[var4 * 4 + 1] = var8;
                        this.P[var4 * 4 + 2] = var9;
                        var19 = this.P;
                        var23 = var4 * 4 + 3;
                     }

                     var19[var23] = var10;
                     var18 = this;
                     break label95;
                  }
               }

               label66: {
                  var10000 = var18.x;
                  if (var1 >= 1L) {
                     if (var18.x != 0) {
                        break label66;
                     }

                     var21 = this;
                     if (var1 <= 1L) {
                        break label97;
                     }

                     this.I = var7;
                     var10000 = var3;
                     this.t = var8;
                     this.j = var9;
                     this.U = var10;
                  }

                  if (var10000 == 0) {
                     break label136;
                  }
               }

               this.I = Math.min(this.I, var7);
               this.t = Math.min(this.t, var8);
               this.j = Math.max(this.j, var9);
               this.U = Math.max(this.U, var10);
            }

            var21 = this;
         }

         var21.x++;
         return;
      }

      this.f = this.T[var4];
   }

   private void k(long var1, HaloISO885915 var3, int var4) {
      boolean var5 = false;
      HaloISO88591 var10000 = this;
      int var10001 = 0;
      if (var1 > 1L) {
         if (true) {
            short var8 = 15702;
            long var10002 = 1483593661193911519L ^ var1;
            if (this.f >= 288) {
               return;
            }

            var10000 = this;
         }

         var10001 = var10000.f;
      }

      var10000.f = var10001 + 1;
      int var6 = var10001;
      float var7 = this.l[var4];
      this.B[var6] = this.H[var4];
      this.O[var6] = this.A[var4];
      this.X[var6] = this.K[var4];
      this.y[var6] = var3.k[var4] * var7;
      this.k[var6] = var3.U[var4] * var7;
      this.v[var6] = var3.S[var4];
      this.E[var6] = var3.D[var4];
      this.i[var6] = var3.o[var4];
      this.V[var6] = var3.P[var4];
      this.R[var6] = var3.h[var4];
      this.q[var6] = var3.b[var4];
      this.s[this.x]++;
   }

   private void K(HaloISO885915 var1, long var2, int var4, int var5) {
      boolean var6 = false;
      short var10001 = 2970;
      long var10002 = 1971353382253529278L ^ var2;
      if (this.f < 288) {
         float var7 = this.G[var4];
         float var8 = this.G[var5];
         float var10000 = var7;
         if (var2 >= 1L) {
            var10000 = Math.abs(var7 - var8);
         }

         label29: {
            if (var2 >= 0L) {
               if (var10000 < 1.0E-9F) {
                  var10000 = 0.5F;
                  break label29;
               }

               var10000 = var7 / (var7 - var8);
            }

            var10000 = Math.clamp(var10000, 0.0F, 1.0F);
         }

         float var9 = var10000;
         int var10 = this.f++;
         float var11 = A(this.l[var4], this.l[var5], var9);
         this.B[var10] = A(this.H[var4], this.H[var5], var9);
         this.O[var10] = A(this.A[var4], this.A[var5], var9);
         this.X[var10] = A(this.K[var4], this.K[var5], var9);
         this.y[var10] = A(var1.k[var4], var1.k[var5], var9) * var11;
         this.k[var10] = A(var1.U[var4], var1.U[var5], var9) * var11;
         this.v[var10] = A(var1.S[var4], var1.S[var5], var9);
         this.E[var10] = A(var1.D[var4], var1.D[var5], var9);
         this.i[var10] = A(var1.o[var4], var1.o[var5], var9);
         this.V[var10] = A(var1.P[var4], var1.P[var5], var9);
         this.R[var10] = var9 < 0.5F ? var1.h[var4] : var1.h[var5];
         this.q[var10] = var9 < 0.5F ? var1.b[var4] : var1.b[var5];
         this.s[this.x]++;
      }
   }

   private static float A(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   ByteBuffer pack(HaloISO88591.Inner_k var1, ByteBuffer var2) {
      long var3 = 91345143891068L;
      long var5 = var3 ^ 14951714854033L;
      var2.order(ByteOrder.nativeOrder());
      var1.s.get(this.D);

      for (float var10 : this.D) {
         var2.putFloat(var10);
      }

      X(var2, (float)var1.Y, (float)var1.c, (float)this.x, var1.R ? 1.0F : 0.0F);
      X(var2, this.I, this.t, this.j, this.U);
      X(var2, var1.Q - var1.F, var1.E - var1.d, var1.I - var1.p, Math.clamp(var1.a, 0.0F, 1.0F));

      for (int var11 = 0; var11 < 64; var11++) {
         if (var11 >= this.x) {
            X(var2, 0.0F, 0.0F, 0.0F, 0.0F);
            X(var2, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            int var13 = this.n[var11];
            X(var2, (float)this.T[var13], (float)this.s[var13], (float)this.C[var13], this.m[var13]);
            X(var2, this.P[var13 * 4], this.P[var13 * 4 + 1], this.P[var13 * 4 + 2], this.P[var13 * 4 + 3]);
         }
      }

      for (int var12 = 0; var12 < this.f; var12++) {
         X(var2, this.B[var12], this.O[var12], this.X[var12], this.y[var12]);
         X(var2, this.k[var12], this.v[var12], this.E[var12], this.i[var12]);
         X(var2, J(this.R[var12], var5), J(this.q[var12], var5), this.V[var12], 0.0F);
      }

      return var2.flip();
   }

   private static void X(ByteBuffer var0, float var1, float var2, float var3, float var4) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
   }

   private static float J(int var0, long var1) {
      int var10001 = 17651;
      long var10002 = 7328720267454674526L ^ var1;
      int var10000 = var0 >>> 16;
      var10001 = (short)17583;
      var10002 = 7957467506679412231L ^ var1;
      float var3 = (float)(var10000 & 0xFF);
      short var8 = 25845;
      long var10003 = 5799759515999950428L ^ var1;
      var10001 = var0 >>> 8;
      short var9 = 8312;
      var10003 = 8919433648790049490L ^ var1;
      float var4 = var3 + (float)(var10001 & 0xFF) * 256.0F;
      short var10 = 8312;
      var10003 = 8919433648790049490L ^ var1;
      return var4 + (float)(var0 & 0xFF) * 65536.0F;
   }

   String stats() {
      int var10000 = this.x;
      int var10001 = this.f;
      int var10002 = Math.round(this.j - this.I);
      int var3 = Math.round(this.U - this.t);
      int var4 = var10002;
      int var5 = var10001;
      var10001 = -1790940480 + -((char)-22597);
      var10002 = -1790940480 + -((char)-26811);
      return var10000 + " pieces, " + var5 + " points, " + var4 + "x" + var3 + " px";
   }
   static {
      _vf_static: {
      String[] var13 = new String[3];
      int var11 = 0;
      String var10 = "ûÙ\u0007Fê]\u001d\u0081\u0083\u0003+C\f\tº\t)Pä\u0003py.";
      int var12 = "ûÙ\u0007Fê]\u001d\u0081\u0083\u0003+C\f\tº\t)Pä\u0003py.".length();
      char var9 = '\t';
      int var8 = -1;

      while (true) {
         char[] var34;
         label56: {
            char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10003 = var10001.length;
            int var14 = 0;
            var34 = var10001;
            int var22 = var10003;
            char[] var43;
            int var10004;
            if (var10003 <= 1) {
               var43 = var10001;
               var10004 = var14;
            } else {
               var34 = var10001;
               var22 = var10003;
               if (var10003 <= var14) {
                  break label56;
               }

               var43 = var10001;
               var10004 = var14;
            }

            while (true) {
               var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                  case 0 -> 104;
                  case 1 -> 50;
                  case 2 -> 56;
                  case 3 -> 32;
                  case 4 -> 42;
                  case 5 -> 61;
                  default -> 121;
               });
               var14++;
               if (var22 == 0) {
                  var10004 = var22;
                  var43 = var34;
               } else {
                  if (var22 <= var14) {
                     break;
                  }

                  var43 = var34;
                  var10004 = var14;
               }
            }
         }

         String var50 = new String(var34).intern();
         int var26 = -1;
         var13[var11++] = var50;
         if ((var8 += var9) >= var12) {
            b = var13;
            c = new String[3];
            long var0 = 116307710284553L;
            long[] var6 = new long[10];
            int var3 = 0;
            String var4 = ")ß\u0092\u0005\u001fbU°\u000e-\u008fñUêõ\u001cVN\u0091`\u008em»õÙ-Ù\fCp\u0011É&\nc·=kuª3\u0005iÎÓ`\f·\u0005 pÊÊ\u0090\u001ck{ª\u0085Ê\u009e\u0088Ôk";
            int var5 = ")ß\u0092\u0005\u001fbU°\u000e-\u008fñUêõ\u001cVN\u0091`\u008em»õÙ-Ù\fCp\u0011É&\nc·=kuª3\u0005iÎÓ`\f·\u0005 pÊÊ\u0090\u001ck{ª\u0085Ê\u009e\u0088Ôk"
               .length();
            int var2 = 0;

            label40:
            while (true) {
               var26 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var6;
               var26 = var3++;
               long var39 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var51 = -1;

               while (true) {
                  long var54 = var39 ^ var0;
                  switch (var51) {
                     case 0:
                        var10000[var26] = var54;
                        if (var2 >= var5) {
                           d = var6;
                           g = new Integer[10];
                           short var17 = 12997;
                           e = 15984;
                           short var18 = 15807;
                           h = 64;
                           short var19 = 11264;
                           a = 288;
                           break _vf_static;
                        }
                        break;
                     default:
                        var10000[var26] = var54;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "d\fkû¦9½ðEß\u0084\\\u0092\u0010\r2";
                        var5 = "d\fkû¦9½ðEß\u0084\\\u0092\u0010\r2".length();
                        var2 = 0;
                  }

                  int var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var6;
                  var26 = var3++;
                  var39 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var51 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
      }
   }

   static final class Inner_k {
      final Matrix4f D = new Matrix4f();
      final Matrix4f s = new Matrix4f();
      float F;
      float d;
      float p;
      float t;
      int Y;
      int c;
      boolean R;
      float Q;
      float E;
      float I;
      float a = 1.0F;
   }
}
