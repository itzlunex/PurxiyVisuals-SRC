package dev.purxiy.features.trail;

import java.util.Arrays;

final class TrailISO885912 {
   static final int V = 0;
   static final int Q = 1;
   static final int b;
   static final int r;
   static final int K;
   static final float E = 0.03F;
   static final float Z = 0.3F;
   static final float X = 0.5F;
   static final float n = 0.024F;
   static final float F = 0.02F;
   static final float m = 0.12F;
   static final float c = 1.35F;
   static final float L = 0.3F;
   private static final int T;
   private static final int P;
   private final float[] k = new float[2050];
   private final float[] z = new float[2050];
   private final float[] o = new float[2050];
   private final float[] l = new float[2050];
   private final float[] g = new float[2050];
   private final float[] f = new float[12300];
   private final float[] C = new float[12300];
   private final float[] j = new float[12300];
   private final float[] y = new float[12300];
   private final float[] D = new float[12300];
   private final float[] v = new float[12300];
   private final float[] A = new float[12300];
   private final float[] d = new float[12300];
   private final float[] M = new float[12300];
   private int e;
   private final float[] W = new float[12300];
   private final float[] i = new float[12300];
   private final float[] S = new float[12300];
   private final float[] R = new float[12300];
   private final float[] O = new float[12300];
   private final float[] J = new float[12300];
   private final float[] s = new float[12300];
   private final float[] p = new float[12300];
   private final float[] N = new float[20];
   private static final long[] a;
   private static final Integer[] h;

   int path(TrailISO885913 var1, double var2, TrailISO885912.Inner_f var4, TrailISO885912.Inner_d var5) {
      long var6 = 92219220382884L;
      long var8 = var6 ^ 43167063138360L;
      if (var4.O != TrailStyle.T && var1.hasHead() && var1.count() != 0) {
         int var16 = 0;
         int var17 = var1.count();
         int var18 = 0;

         for (int var19 = 1; var19 <= var17; var19++) {
            if (var19 == var17 || var1.runStart(var19)) {
               boolean var14 = var19 == var17;
               var16 += this.e(var1, var18, var8, var19, var14, var2, var4, var5);
               var18 = var19;
            }
         }

         return var16;
      } else {
         return 0;
      }
   }
   private int e(TrailISO885913 var1, int var2, long var3, int var5, boolean var6, double var7, TrailISO885912.Inner_f var9, TrailISO885912.Inner_d var10) {
      byte var37 = 0;
      int var39 = 0;
      TrailISO885912 var35 = null;
      long var11 = var3 ^ 139109352932527L;
      long var13 = var3 ^ 14017445061357L;
      long var15 = var3 ^ 10471610534227L;
      long var17 = var3 ^ 46812111052248L;
      long var10001 = var3 ^ 67742578183689L;
      int var19 = (int)((var3 ^ 67742578183689L) >>> 32);
      int var20 = (int)((var3 ^ 67742578183689L) << 32 >>> 56);
      int var21 = (int)(var10001 << 40 >>> 40);
      int var23 = var2;
      int var24 = var2 + 1;
      byte var22 = 0;

      int var10000;
      label128: {
         label127:
         while (true) {
            if (var24 < var5) {
               var10000 = var22;
            } else {
               var10000 = 0;
               if (var3 >= 0L) {
                  var24 = 0;
                  break;
               }
            }

            do {
               if (var3 > 1L) {
                  if (var10000 != 0) {
                     break label127;
                  }

                  double var40;
                  var10000 = (var40 = var7 - var1.time(var24) - (double)var9.T) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
               }

               if (var22 != 0) {
                  break label128;
               }

               if (var10000 >= 0) {
                  var23 = var24++;
                  if (var22 == 0) {
                     continue label127;
                  }
               }

               var10000 = 0;
            } while (var3 < 0L);

            var24 = 0;
            break;
         }

         var10000 = var23;
      }

      int var25 = var10000;

      label151: {
         label103: {
            while (true) {
               if (var25 < var5) {
                  var10000 = var24;
                  var37 = var22;
                  if (var3 >= 1L) {
                     if (var22 != 0) {
                        break;
                     }

                     var37 = var22;
                  }

                  if (var3 <= 1L) {
                     break label103;
                  }

                  if (var37 != 0) {
                     break;
                  }

                  short var38 = 595;
                  long var10002 = 7335846803878797845L ^ var3;
                  if (var24 < 2049) {
                     var24 = this.z(
                        var24, var1.x(var25), var1.y(var25), var1.z(var25), (float)((var7 - var1.time(var25)) / (double)var9.T), (float)var1.odo(var25), var9
                     );
                     var25++;
                     if (var22 == 0) {
                        continue;
                     }
                  }
               }

               if (var3 <= 1L) {
                  return 0;
               }

               var10000 = ((var6) ? 1 : 0);
               break;
            }

            var37 = var22;
         }

         label137: {
            if (var3 >= 0L) {
               if (var37 == 0) {
                  label80:
                  if (var10000 != 0) {
                     var10000 = var5;
                     if (var3 > 1L) {
                        var39 = 1;
                        if (var22 != 0) {
                           break label137;
                        }

                        var10000 = var5 - 1;
                     }

                     var25 = var10000;
                     double var26 = var1.headX() - var1.x(var25);
                     double var28 = var1.headY() - var1.y(var25);
                     double var30 = var1.headZ() - var1.z(var25);
                     double var41;
                     var10000 = (var41 = var26 * var26 + var28 * var28 + var30 * var30 - 1.0E-6) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                     if (var3 > 1L) {
                        if (var10000 <= 0) {
                           break label80;
                        }

                        var10000 = this.z(
                           var24, var1.headX(), var1.headY(), var1.headZ(), (float)((var7 - var1.headTime()) / (double)var9.T), (float)var1.headOdo(), var9
                        );
                     }

                     var24 = var10000;
                  }

                  var10000 = var24;
               }

               var37 = var22;
            }

            if (var37 != 0) {
               return var10000;
            }

            var39 = 2;
         }

         if (var10000 >= var39) {
            var35 = this;
            if (var22 != 0) {
               break label151;
            }

            if (!(this.l[var24 - 1] >= 1.0F)) {
               this.L(var24, var9, var11);
               var35 = this;
               break label151;
            }
         }

         return 0;
      }

      var35.b(var15);

      return switch (var9.O) {
         case q -> this.X(var9, var19, (byte)var20, var10, var21);
         case D -> this.a(var9, var10, var13);
         case Y -> this.l(var9, var17, var10);
         case T -> 0;
      };
   }

   private int z(int var1, double var2, double var4, double var6, float var8, float var9, TrailISO885912.Inner_f var10) {
      this.k[var1] = (float)(var2 - var10.y);
      this.z[var1] = (float)(var4 - var10.x);
      this.o[var1] = (float)(var6 - var10.B);
      this.l[var1] = Math.min(var8, 1.0F);
      this.g[var1] = var9;
      return var1 + 1;
   }
   private void L(int var1, TrailISO885912.Inner_f var2, long var3) {
      long var5 = var3 ^ 88712116286689L;
      int var8 = 0;
      byte var7 = 0;

      int var9;
      label170: {
         label154: {
            label146:
            for (var9 = 0; var9 < var1 - 1; var9++) {
               int var10000 = var8;
               short var10001 = var7;
               if (var3 >= 0L) {
                  if (var7 != 0) {
                     var9 = var8;
                     break label154;
                  }

                  var10001 = var7;
               }

               label156: {
                  if (var3 >= 0L) {
                     if (var10001 != 0) {
                        var9 = var8;
                        break label154;
                     }

                     var10001 = 20413;
                     if (var3 <= 1L) {
                        break label156;
                     }

                     long var10002 = 3241524635292511079L ^ var3;
                     var10001 = 12292;
                  }

                  if (var8 >= var10001) {
                     break;
                  }

                  var10000 = var9;
                  var10001 = 1;
               }

               int var10 = var10000 - var10001;
               int var11 = var9 + 2;
               float var12 = var10 >= 0 ? this.k[var10] : 2.0F * this.k[var9] - this.k[var9 + 1];
               float var13 = var10 >= 0 ? this.z[var10] : 2.0F * this.z[var9] - this.z[var9 + 1];
               float var14 = var10 >= 0 ? this.o[var10] : 2.0F * this.o[var9] - this.o[var9 + 1];
               float var15 = var11 < var1 ? this.k[var11] : 2.0F * this.k[var9 + 1] - this.k[var9];
               float var16 = var11 < var1 ? this.z[var11] : 2.0F * this.z[var9 + 1] - this.z[var9];
               float var17 = var11 < var1 ? this.o[var11] : 2.0F * this.o[var9 + 1] - this.o[var9];
               float var18 = this.k[var9];
               float var19 = this.z[var9];
               float var20 = this.o[var9];
               float var21 = this.k[var9 + 1];
               float var22 = this.z[var9 + 1];
               float var23 = this.o[var9 + 1];
               float var24 = j(var5, var18 - var12, var19 - var13, var20 - var14, var21 - var18, var22 - var19, var23 - var20)
                  + j(var5, var21 - var18, var22 - var19, var23 - var20, var15 - var21, var16 - var22, var17 - var23);
               long var36 = (long)((int)Math.ceil((double)(var24 / 0.06F)));
               short var39 = 31721;
               long var10003 = 8505835870795996975L ^ var3;
               int var25 = Math.clamp(var36, 1, 6);
               if (var2.O == TrailStyle.Y) {
                  float var26 = Math.abs(this.g[var9 + 1] - this.g[var9]) * (float) (Math.PI * 2) / 1.35F;
                  long var38 = (long)((int)Math.ceil((double)(var26 / 0.12F)));
                  short var40 = 31721;
                  long var10004 = 8505835870795996975L ^ var3;
                  var25 = Math.max(var25, Math.clamp(var38, 1, 6));
               }

               float var35 = 0.0F;
               float var27 = var35 + u(var12, var13, var14, var18, var19, var20);
               float var28 = var27 + u(var18, var19, var20, var21, var22, var23);
               float var29 = var28 + u(var21, var22, var23, var15, var16, var17);
               int var30 = 0;

               while (true) {
                  if (var30 < var25) {
                     float var31 = (float)var30 / (float)var25;
                     float var32 = var27 + (var28 - var27) * var31;
                     if (var3 <= 1L) {
                        this.f[var8] = 0.0F;
                        var9 = var8 - 2;
                        break label154;
                     }

                     this.f[var8] = centripetal(var12, var18, var21, var15, var35, var27, var28, var29, var32);
                     this.C[var8] = centripetal(var13, var19, var22, var16, var35, var27, var28, var29, var32);
                     this.j[var8] = centripetal(var14, var20, var23, var17, var35, var27, var28, var29, var32);
                     this.y[var8] = this.l[var9] + (this.l[var9 + 1] - this.l[var9]) * var31;
                     if (var7 != 0) {
                        this.D[var8] = this.g[var9];
                        this.e = ++var8;
                        this.v[var8 - 1] = 0.0F;
                        var9 = var8 - 2;
                        break label154;
                     }

                     this.D[var8] = this.g[var9] + (this.g[var9 + 1] - this.g[var9]) * var31;
                     var8++;
                     var30++;
                     if (var7 == 0) {
                        continue;
                     }
                  }

                  if (var3 <= 1L) {
                     var9 = var8 - 2;
                     break label154;
                  }
                  break label146;
               }
            }

            this.f[var8] = this.k[var1 - 1];
            this.C[var8] = this.z[var1 - 1];
            if (var3 < 0L) {
               this.j[var8] = this.v[var9 + 1] + H(this.f[var9], this.C[var9], this.j[var9], this.f[var9 + 1], this.C[var9 + 1], this.j[var9 + 1]);
               break label170;
            }

            this.j[var8] = this.o[var1 - 1];
            this.y[var8] = this.l[var1 - 1];
            this.D[var8] = this.g[var1 - 1];
            this.e = ++var8;
            this.v[var8 - 1] = 0.0F;
            var9 = var8 - 2;
         }

         if (var9 >= 0) {
            this.v[var9] = this.v[var9 + 1] + H(this.f[var9], this.C[var9], this.j[var9], this.f[var9 + 1], this.C[var9 + 1], this.j[var9 + 1]);
         } else if (var3 > 0L) {
            return;
         }
      }

      while (true) {
         var9--;
         if (var7 != 0) {
            if (var3 > 0L) {
               return;
            }
         } else if (var9 >= 0) {
            this.v[var9] = this.v[var9 + 1] + H(this.f[var9], this.C[var9], this.j[var9], this.f[var9 + 1], this.C[var9 + 1], this.j[var9 + 1]);
         } else if (var3 > 0L) {
            return;
         }
      }
   }

   private static float u(float var0, float var1, float var2, float var3, float var4, float var5) {
      return Math.max((float)Math.sqrt((double)H(var0, var1, var2, var3, var4, var5)), 0.001F);
   }

   static float centripetal(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((var5 - var8) * var0 + (var8 - var4) * var1) / (var5 - var4);
      float var10 = ((var6 - var8) * var1 + (var8 - var5) * var2) / (var6 - var5);
      float var11 = ((var7 - var8) * var2 + (var8 - var6) * var3) / (var7 - var6);
      float var12 = ((var6 - var8) * var9 + (var8 - var4) * var10) / (var6 - var4);
      float var13 = ((var7 - var8) * var10 + (var8 - var5) * var11) / (var7 - var5);
      return ((var6 - var8) * var12 + (var8 - var5) * var13) / (var6 - var5);
   }

   private void b(long var1) {
      int var4 = this.e;
      int var5 = 0;
      byte var3 = 0;

      while (var5 < var4) {
         label48: {
            label47: {
               float var10;
               float var11;
               label56: {
                  int var6 = Math.max(var5 - 1, 0);
                  int var10000 = var3;
                  int var7 = Math.min(var5 + 1, var4 - 1);
                  float var8 = this.f[var7] - this.f[var6];
                  float var9 = this.C[var7] - this.C[var6];
                  var10 = this.j[var7] - this.j[var6];
                  var11 = (float)Math.sqrt((double)(var8 * var8 + var9 * var9 + var10 * var10));
                  if (var1 >= 1L) {
                     if (var3 != 0) {
                        break label56;
                     }

                     float var12;
                     var10000 = (var12 = var11 - 1.0E-6F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                  }

                  if (var10000 < 0) {
                     this.A[var5] = var5 > 0 ? this.A[var5 - 1] : 1.0F;
                     this.d[var5] = var5 > 0 ? this.d[var5 - 1] : 0.0F;
                     this.M[var5] = var5 > 0 ? this.M[var5 - 1] : 0.0F;
                     if (var1 <= 0L) {
                        break label48;
                     }

                     if (var3 == 0) {
                        break label47;
                     }
                  }

                  this.A[var5] = var8 / var11;
                  this.d[var5] = var9 / var11;
               }

               this.M[var5] = var10 / var11;
            }

            var5++;
         }

         if (var3 != 0) {
            break;
         }
      }
   }

   private int X(TrailISO885912.Inner_f var1, int var2, byte var3, TrailISO885912.Inner_d var4, int var5) {
      long var6 = (long)var2 << 32 | (long)var3 << 56 >>> 32 | (long)var5 << 40 >>> 40;
      long var8 = var6 ^ 115216822931013L;
      int var11 = this.e;
      int var12 = 0;
      boolean var10 = false;

      TrailISO885912 var15;
      while (true) {
         if (var12 < var11) {
            float var13 = this.y[var12];
            float var14 = (float)Math.sqrt((double)(1.0F - var13));
            float[] var10000 = this.W;
            int var10001 = var12;
            if (var5 >= 0) {
               this.W[var12] = this.f[var12];
               var15 = this;
               if (var10) {
                  break;
               }

               var10000 = this.i;
               var10001 = var12;
            }

            var10000[var10001] = this.C[var12];
            this.S[var12] = this.j[var12];
            this.R[var12] = 0.03F * var1.E * var14;
            this.O[var12] = this.R[var12] + 0.3F * var1.E * (0.4F + 0.6F * var14);
            this.J[var12] = this.f(var12, var1);
            var12++;
            if (!var10) {
               continue;
            }
         }

         var15 = this;
         break;
      }

      return var15.y(var4, var8, 0);
   }
   private int a(TrailISO885912.Inner_f var1, TrailISO885912.Inner_d var2, long var3) {
      float var22 = 0.0F;
      byte var25 = 0;
      long var5 = var3 ^ 5835159777550L;
      long var7 = var3 ^ 78837094017163L;
      int var10 = this.e;
      float var11 = 1.0F;
      float var12 = 0.0F;
      byte var9 = 0;
      int var13 = 0;

      int var10000;
      label101: {
         while (true) {
            if (var13 < var10) {
               float var14 = -this.M[var13];
               var10000 = var9;
               if (var3 <= 1L) {
                  break label101;
               }

               if (var9 != 0) {
                  break;
               }

               label95: {
                  float var19;
                  label94: {
                     label93: {
                        label107: {
                           var19 = this.A[var13];
                           var10000 = var9;
                           float var16 = (float)Math.sqrt((double)(var14 * var14 + var19 * var19));
                           if (var3 > 0L) {
                              if (var9 != 0) {
                                 break label93;
                              }

                              var22 = var16;
                              if (var3 <= 1L) {
                                 break label107;
                              }

                              float var26;
                              var10000 = (var26 = var16 - 0.2F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
                           }

                           if (var10000 > 0) {
                              var14 /= var16;
                              var10000 = var9;
                              var19 /= var16;
                              if (var3 <= 1L) {
                                 break label95;
                              }

                              var11 = var14;
                              var12 = var19;
                              if (var9 == 0) {
                                 break label94;
                              }
                           }

                           var22 = var11;
                        }

                        var14 = var22;
                     }

                     var19 = var12;
                  }

                  this.s[var13] = var14;
                  var10000 = var9;
                  this.p[var13] = var19;
               }

               float var17 = (float)Math.sqrt((double)(1.0F - this.y[var13]));
               this.O[var13] = 0.5F * var1.E * (0.45F + 0.55F * var17);
               this.R[var13] = 0.024F * var1.E * (0.5F + 0.5F * var17);
               this.J[var13] = this.f(var13, var1);
               var13++;
               if (var10000 == 0) {
                  continue;
               }
            }

            var10000 = 0;
            if (var3 <= 0L) {
               break label101;
            }

            var13 = 0;
            break;
         }

         var10000 = 0;
      }

      int var18 = var10000;

      label67:
      while (true) {
         if (var18 < var10 - 1) {
            var10000 = ((this.m(var18, var5)) ? 1 : 0);
            byte var10001 = var9;
            if (var3 >= 1L) {
               if (var9 != 0) {
                  break;
               }

               var10001 = var9;
            }

            label110: {
               label57: {
                  if (var10001 == 0) {
                     if (var10000 != 0) {
                        var25 = var9;
                        if (var3 <= 0L) {
                           break label110;
                        }

                        if (var9 == 0) {
                           break label57;
                        }
                     }

                     var10000 = var18 + 1;
                  }

                  int var20 = var10000;
                  this.E(var2, var18, -1.0F, var7);
                  this.E(var2, var20, -1.0F, var7);
                  this.E(var2, var20, 1.0F, var7);
                  this.E(var2, var18, 1.0F, var7);
                  var13++;
               }

               var18++;
               var25 = var9;
            }

            if (var25 == 0) {
               continue;
            }
         }

         while (var3 < 0L) {
            if (var9 == 0) {
               continue label67;
            }
         }

         var10000 = var13;
         break;
      }

      return var10000;
   }

   private void E(TrailISO885912.Inner_d var1, int var2, float var3, long var4) {
      float[] var6 = this.N;
      float var7 = this.O[var2];
      var6[0] = this.f[var2] + this.s[var2] * var7 * var3;
      var6[1] = this.C[var2] + 0.02F;
      var6[2] = this.j[var2] + this.p[var2] * var7 * var3;
      var6[3] = 1.0F;
      var6[4] = var3;
      var6[5] = var7;
      short var10001 = 31721;
      long var10002 = 8505884764076347878L ^ var4;
      var6[6] = this.R[var2];
      var10001 = 5226;
      var10002 = 7371794575895985778L ^ var4;
      var6[7] = 0.0F;
      var10001 = 4737;
      var10002 = 4325041248502642828L ^ var4;
      var6[8] = 0.0F;
      var10001 = 16211;
      var10002 = 1028927396242642241L ^ var4;
      var6[9] = 0.0F;
      var10001 = 26586;
      var10002 = 7961325059510439374L ^ var4;
      var6[10] = 0.0F;
      var10001 = 6864;
      var10002 = 8198097081833156807L ^ var4;
      var6[11] = 0.0F;
      var10001 = 27364;
      var10002 = 8630827667533693169L ^ var4;
      var6[12] = this.y[var2];
      var10001 = 18981;
      var10002 = 5260417357683957816L ^ var4;
      var6[13] = this.v[var2];
      var10001 = 9156;
      var10002 = 6566410009180981727L ^ var4;
      var6[14] = this.J[var2];
      var10001 = 2566;
      var10002 = 5490317477724545046L ^ var4;
      var6[15] = this.D[var2];
      var10001 = 29712;
      var10002 = 288289104496172564L ^ var4;
      var6[16] = 0.0F;
      var10001 = 25120;
      var10002 = 6213824858555975681L ^ var4;
      var6[17] = 0.0F;
      var10001 = 7754;
      var10002 = 559455286901699689L ^ var4;
      var6[18] = 0.0F;
      var10001 = 22892;
      var10002 = 8058545772069532531L ^ var4;
      var6[19] = 0.0F;
      var1.vertex(var6, -1);
   }

   private int l(TrailISO885912.Inner_f var1, long var2, TrailISO885912.Inner_d var4) {
      long var5 = var2 ^ 140487419927956L;
      int var8 = this.e;
      int var9 = 0;
      byte var7 = 0;

      label116:
      for (int var10 = 0; var10 < 2; var10++) {
         float var11 = 1.0F;
         float var10000 = 0.0F;

         label111:
         while (true) {
            float var12 = var10000;

            do {
               if (var7 != 0) {
                  return 0;
               }

               int var13 = 0;

               while (var13 < var8) {
                  float var14 = this.A[var13];
                  float var15 = this.d[var13];
                  float var16 = this.M[var13];
                  float var17 = -var16;
                  float var18 = var14;
                  var10000 = var17;
                  if (var7 != 0) {
                     continue label111;
                  }

                  float var19 = (float)Math.sqrt((double)(var17 * var17 + var14 * var14));
                  if (var2 > 0L) {
                     label102: {
                        label101: {
                           label100: {
                              label124: {
                                 int var38 = var7;
                                 if (var2 > 0L) {
                                    if (var7 != 0) {
                                       break label100;
                                    }

                                    var10000 = var19;
                                    if (var2 < 0L) {
                                       break label124;
                                    }

                                    float var45;
                                    var38 = (var45 = var19 - 0.2F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
                                 }

                                 if (var38 > 0) {
                                    var10000 = var17;
                                    if (var2 < 1L) {
                                       break label102;
                                    }

                                    var17 /= var19;
                                    var18 = var14 / var19;
                                    var11 = var17;
                                    var12 = var18;
                                    if (var7 == 0) {
                                       break label101;
                                    }
                                 }

                                 var10000 = var11;
                              }

                              var17 = var10000;
                           }

                           var18 = var12;
                        }

                        var10000 = var15 * var18;
                     }

                     float var20 = var10000;
                     float var21 = var16 * var17 - var14 * var18;
                     float var22 = -var15 * var17;
                     float var23 = (float)Math.sqrt((double)(var20 * var20 + var21 * var21 + var22 * var22));
                     var10000 = var23;
                     if (var7 == 0) {
                        label81: {
                           float var10001 = 1.0E-6F;
                           if (var2 > 1L) {
                              if (!(var23 > 1.0E-6F)) {
                                 break label81;
                              }

                              var20 /= var23;
                              var21 /= var23;
                              var10000 = var22;
                              var10001 = var23;
                           }

                           var22 = var10000 / var10001;
                        }

                        var10000 = this.y[var13];
                     }

                     label75: {
                        float var44;
                        label74: {
                           label126: {
                              float var24 = var10000;
                              float var25 = smoothstep(0.0F, 0.9F, this.v[var13]) * (1.0F - 0.65F * var24 * var24);
                              float var26 = 0.12F * var1.E * var25;
                              float var27 = this.D[var13] * (float) (Math.PI * 2) / 1.35F - var1.X * 1.1F + (float)var10 * (float) Math.PI;
                              float var28 = (float)Math.cos((double)var27);
                              float var29 = (float)Math.sin((double)var27);
                              float var30 = (var17 * var28 + var20 * var29) * var26;
                              float var31 = var21 * var29 * var26;
                              float var32 = (var18 * var28 + var22 * var29) * var26;
                              this.W[var13] = this.f[var13] + var30;
                              this.i[var13] = this.C[var13] + var31;
                              this.S[var13] = this.j[var13] + var32;
                              float var33 = (float)Math.sqrt((double)(1.0F - var24));
                              this.R[var13] = 0.0216F * var1.E * var33;
                              this.O[var13] = this.R[var13] + 0.22500001F * var1.E * (0.4F + 0.6F * var33);
                              float var34 = (float)Math.sqrt((double)(var30 * var30 + var31 * var31 + var32 * var32));
                              float var35 = (float)Math.sqrt(
                                 (double)(this.f[var13] * this.f[var13] + this.C[var13] * this.C[var13] + this.j[var13] * this.j[var13])
                              );
                              var10000 = var34;
                              byte var43 = var7;
                              if (var2 > 0L) {
                                 if (var7 == 0) {
                                    if (!(var34 > 1.0E-5F)) {
                                       break label126;
                                    }

                                    var10000 = var35;
                                 }

                                 var43 = var7;
                              }

                              if (var43 != 0) {
                                 break label75;
                              }

                              var44 = 1.0E-5F;
                              if (var2 <= 1L) {
                                 break label74;
                              }

                              if (var10000 > 1.0E-5F) {
                                 var10000 = -(var30 * this.f[var13] + var31 * this.C[var13] + var32 * this.j[var13]);
                                 var44 = var34 * var35;
                                 break label74;
                              }
                           }

                           var10000 = 0.0F;
                           break label75;
                        }

                        var10000 /= var44;
                     }

                     float var36 = var10000;
                     this.J[var13] = this.f(var13, var1) * (0.8F + 0.2F * var36);
                     var13++;
                     if (var7 != 0) {
                        break;
                     }
                  }
               }

               var9 += this.y(var4, var5, var10);
            } while (var2 < 1L);
            break label116;
         }
      }

      return var9;
   }

   private float f(int var1, TrailISO885912.Inner_f var2) {
      return smoothstep(0.0F, Math.max(var2.b, 0.3F), this.v[var1]);
   }

   private boolean m(int var1, long var2) {
      boolean var4 = false;
      float[] var10000 = this.y;
      int var10001 = var1;
      boolean var10002 = false;
      if (var2 > 1L) {
         if (true) {
            label35: {
               float var5 = this.y[var1];
               float var7 = 1.0F;
               if (var2 >= 0L) {
                  if (!(var5 >= 1.0F)) {
                     break label35;
                  }

                  var5 = this.y[var1 + 1];
                  var7 = 1.0F;
               }

               if (var5 >= var7) {
                  return true;
               }
            }

            var10000 = this.J;
            var10001 = var1;
         }

         var10002 = false;
      }

      if (!var10002) {
         if (!(var10000[var10001] <= 0.0F)) {
            return false;
         }

         var10000 = this.J;
         var10001 = var1 + 1;
      }

      return var10000[var10001] <= 0.0F;
   }
   private int y(TrailISO885912.Inner_d var1, long var2, int var4) {
      long var5 = var2 ^ 101875147330479L;
      int var8 = 0;
      byte var7 = 0;
      float[] var9 = this.N;
      int var10 = 0;

      int var10000;
      label84:
      while (true) {
         label82:
         if (var10 < this.e - 1) {
            var10000 = ((this.m(var10, var5)) ? 1 : 0);
            short var10001 = var7;
            if (var2 > 0L) {
               if (var7 != 0) {
                  break;
               }

               var10001 = var7;
            }

            if (var10001 == 0) {
               if (var10000 != 0) {
                  if (var2 > 0L) {
                     if (var7 == 0) {
                        var10++;
                        if (var7 == 0) {
                           continue;
                        }
                        break label82;
                     }

                     var10000 = var10 + 1;
                  } else {
                     var10000 = var7 + 1;
                  }
               } else {
                  var10000 = var10 + 1;
               }
            }

            int var11 = var10000;
            var9[0] = this.W[var10];
            var9[1] = this.i[var10];
            var9[2] = this.S[var10];
            var9[3] = 0.0F;
            var9[4] = this.W[var11];
            var9[5] = this.i[var11];
            var10001 = 11378;
            long var10002 = 4634050373075618899L ^ var2;
            var9[6] = this.S[var11];
            var10001 = 23207;
            var10002 = 2023630604008274574L ^ var2;
            var9[7] = (float)var4;
            var10001 = 27585;
            var10002 = 4267992813483363314L ^ var2;
            var9[8] = this.R[var10];
            var10001 = 14064;
            var10002 = 105084240311572187L ^ var2;
            var9[9] = this.R[var11];
            var10001 = 24927;
            var10002 = 5007760948816609660L ^ var2;
            var9[10] = this.O[var10];
            var10001 = 28205;
            var10002 = 7990943117043174937L ^ var2;
            var9[11] = this.O[var11];
            var10001 = 19332;
            var10002 = 8865082766856301483L ^ var2;
            var9[12] = this.y[var10];
            var10001 = 25733;
            var10002 = 302698711598269609L ^ var2;
            var9[13] = this.y[var11];
            var10001 = 9313;
            var10002 = 586546756023600209L ^ var2;
            var9[14] = this.v[var10];
            var10001 = 3750;
            var10002 = 6497911126952963723L ^ var2;
            var9[15] = this.v[var11];
            var10001 = 20521;
            var10002 = 2881882567897067535L ^ var2;
            var9[16] = this.J[var10];
            var10001 = 19091;
            var10002 = 4316669528454146739L ^ var2;
            var9[17] = this.J[var11];
            var10001 = 10804;
            var10002 = 7145022644580600348L ^ var2;
            var9[18] = this.D[var10];
            var10001 = 14144;
            var10002 = 9043310368032511867L ^ var2;
            var9[19] = this.D[var11];
            int var12 = 0;

            while (true) {
               if (var12 < 4) {
                  if (var2 < 0L) {
                     if (var7 == 0) {
                        continue label84;
                     }
                     break;
                  }

                  if (var7 != 0) {
                     if (var7 == 0) {
                        continue label84;
                     }
                     break;
                  }

                  var1.vertex(var9, -1);
                  var12++;
                  if (var7 == 0) {
                     continue;
                  }
               }

               if (var2 >= 0L) {
                  var8++;
                  var10++;
               }

               if (var7 == 0) {
                  continue label84;
               }
               break;
            }
         }

         while (var2 < 0L) {
            var10++;
            if (var7 == 0) {
               continue label84;
            }
         }

         var10000 = var8;
         break;
      }

      return var10000;
   }

   int motes(dev.purxiy.features.trail.TrailHelper_D var1, TrailISO885912.Inner_f var2, TrailISO885912.Inner_d var3) {
      float[] var4 = this.N;
      Arrays.fill(var4, 0.0F);

      for (int var5 = 0; var5 < var1.count(); var5++) {
         var4[0] = (float)(var1.x(var5) - var2.y);
         var4[1] = (float)(var1.y(var5) - var2.x);
         var4[2] = (float)(var1.z(var5) - var2.B);
         var4[3] = 2.0F;
         var4[4] = var1.size(var5);
         var4[5] = var1.phase(var5);
         var4[12] = var1.progress(var5);

         for (int var6 = 0; var6 < 4; var6++) {
            var3.vertex(var4, 0xFF000000 | var1.color(var5));
         }
      }

      return var1.count();
   }

   int orb(float var1, float var2, float var3, float var4, TrailISO885912.Inner_d var5) {
      float[] var6 = this.N;
      Arrays.fill(var6, 0.0F);
      var6[0] = var1;
      var6[1] = var2;
      var6[2] = var3;
      var6[3] = 3.0F;
      var6[4] = var4;

      for (int var7 = 0; var7 < 4; var7++) {
         var5.vertex(var6, -1);
      }

      return 1;
   }

   private static float H(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var3 - var0;
      float var7 = var4 - var1;
      float var8 = var5 - var2;
      return (float)Math.sqrt((double)(var6 * var6 + var7 * var7 + var8 * var8));
   }

   private static float j(long var0, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var9 = (float)Math.sqrt((double)(var2 * var2 + var3 * var3 + var4 * var4));
      float var10 = (float)Math.sqrt((double)(var5 * var5 + var6 * var6 + var7 * var7));
      boolean var8 = false;
      float var10000 = var9;
      if (!var8) {
         label24:
         if (!(var9 < 1.0E-6F)) {
            var10000 = var10;
            if (!var8) {
               float var10001 = 1.0E-6F;
               if (var0 >= 0L) {
                  if (var10 < 1.0E-6F) {
                     break label24;
                  }

                  var10000 = (var2 * var5 + var3 * var6 + var4 * var7) / (var9 * var10);
                  var10001 = -1.0F;
               }

               var10000 = Math.clamp(var10000, var10001, 1.0F);
            }

            float var11 = var10000;
            return (float)Math.acos((double)var11);
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      long var0 = 31032505164545L;
      long[] var6 = new long[35];
      int var3 = 0;
      String var4 = "q;T\u009a{\u001a\u0001\u0003eØÁ\u0091ÐAY\u00037´\fJ8ÜíXçúh\u0094v\u0000\u001dßCÀ×0\u0092±|vÞQÑ|{éCÿ¯\u0091¡Ò,O¹U\u001e7D\u009eî\u0091ÓuÁn\u0099(Î\u0010Ö§P_¬g|¨s\u009dÄùÄ@\")\u001b\u0084TOéhô\u001a}s\u008daËî\u000e\u001c%\u007fÜajD\u0003¼gÎL`Ç·ÎØÌ\u001bkÐ¼ÖpñÁ\u0092\u008c×@\u0003ôv\u0000¹°\u0095ùp\u008a\u0016½â\u009b\u0099êí\u0013\u0003HQ\u0002\u0090T«I@\u0088³ÐPÎe¡\u0000Ý\u0006\u0080È\u0088\u000eH|P?U\u008eã'õ!\u00ad7ÊöÇ®9Î3b,*TXëÁÜ+P{«\u009fD\u009b#\u008eésë|W8\u0014*ä\u0087ÿ.\u0088¨\u0093\u008eÙs/+þø}Î\u009d\u0016)Æ«LIÍÒ\u0084z\u0082¿\u009bn\u009bÀèÚ\\cïYÃ×\u0019ÌbçMÕë";
      int var5 = "q;T\u009a{\u001a\u0001\u0003eØÁ\u0091ÐAY\u00037´\fJ8ÜíXçúh\u0094v\u0000\u001dßCÀ×0\u0092±|vÞQÑ|{éCÿ¯\u0091¡Ò,O¹U\u001e7D\u009eî\u0091ÓuÁn\u0099(Î\u0010Ö§P_¬g|¨s\u009dÄùÄ@\")\u001b\u0084TOéhô\u001a}s\u008daËî\u000e\u001c%\u007fÜajD\u0003¼gÎL`Ç·ÎØÌ\u001bkÐ¼ÖpñÁ\u0092\u008c×@\u0003ôv\u0000¹°\u0095ùp\u008a\u0016½â\u009b\u0099êí\u0013\u0003HQ\u0002\u0090T«I@\u0088³ÐPÎe¡\u0000Ý\u0006\u0080È\u0088\u000eH|P?U\u008eã'õ!\u00ad7ÊöÇ®9Î3b,*TXëÁÜ+P{«\u009fD\u009b#\u008eésë|W8\u0014*ä\u0087ÿ.\u0088¨\u0093\u008eÙs/+þø}Î\u009d\u0016)Æ«LIÍÒ\u0084z\u0082¿\u009bn\u009bÀèÚ\\cïYÃ×\u0019ÌbçMÕë"
         .length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var23 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var23;
                  if (var2 >= var5) {
                     a = var6;
                     h = new Integer[35];
                     short var9 = 26362;
                     T = 2050;
                     short var10 = 30323;
                     K = 20;
                     short var11 = 1165;
                     b = 2;
                     short var12 = 32297;
                     r = 3;
                     short var13 = 29794;
                     P = 12300;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var23;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "4eR\u008b®:½\u0089\u008f\u009fú¨2\u0088)\u0080";
                  var5 = "4eR\u008b®:½\u0089\u008f\u009fú¨2\u0088)\u0080".length();
                  var2 = 0;
            }

            int var15 = var2;
            var2 += 8;
            var7 = var4.substring(var15, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   interface Inner_d {
      void vertex(float[] var1, int var2);
   }

   static final class Inner_f {
      TrailStyle O = TrailStyle.q;
      float T = 1.2F;
      float E = 1.0F;
      float z = 0.6F;
      float X;
      double y;
      double x;
      double B;
      float b = 0.3F;
   }
}
