package dev.purxiy.features.auras;

final class AurasISO88591 {
   static final int j = 0;
   static final int Y = 1;
   static final int R;
   private static final float W = (float) (Math.PI * 2);
   private static final float q = 0.55F;
   private static final float y = 0.34F;
   private static final float i = 0.45F;
   private static final int d;
   private static final float s = 0.76F;
   private static final float D = 2.3F;
   private static final float x = 2.5F;
   private static final int P;
   private static final float G = 0.064F;
   private static final float E = 0.52F;
   private static final float B = 0.046F;
   private static final float T = 0.36F;
   private static final int L;
   private static final float X = 0.027F;
   private static final float f = 0.21F;
   private static final int v;
   private static final float o = 2.6F;
   private static final float p = 1.7F;
   private static final float w = 0.46F;
   private static final int t;
   private static final float e = 0.64F;
   private static final float A = 0.04F;
   private static final float I = 0.32F;
   private static final float b = 0.86F;
   private static final float l = 0.28F;
   private static final float u = 0.033F;
   private static final float r = 0.3F;
   private static final float n = 0.075F;
   private static final float K = 0.0105F;
   private static final float c = 0.13F;
   private static final float[][] V;
   private static final int[][] Q;
   private final float[] m = new float[16];
   private final float[] N = new float[3];
   private final float[] Z = new float[32];
   private final float[] U = new float[32];
   private final float[] h = new float[32];
   private final float[] z;
   private final float[] a;
   private final float[] C;
   private final float[] k;
   private final int[] S;
   private static final long[] g;
   private static final Integer[] F;

   AurasISO88591() {
      this.z = new float[V.length];
      this.a = new float[V.length];
      this.C = new float[V.length];
      this.k = new float[V.length];
      this.S = new int[V.length];
   }

   int draw(AurasISO88591.Inner_q var1, AurasISO88591.Inner_e var2, AurasISO88591.Inner_x var3) {
      long var4 = 31162300070460L;
      long var6 = var4 ^ 94736833814409L;
      long var8 = var4 ^ 102943141225511L;
      long var10 = var4 ^ 42311128872048L;
      long var12 = var4 ^ 64996174736314L;
      long var14 = var4 ^ 77376162598177L;
      if (var2.n <= 0.002F) {
         return 0;
      } else {
         int var16 = var2.v > 0.0F ? this.H(var1, var2, var3, var12) : 0;

         return var16 + switch (var2.f) {
            case J -> this.I(var1, var10, var2, var3);
            case L -> this.u(var1, var2, var3, var14);
            case v -> this.p(var6, var1, var2, var3);
            case G -> this.B(var1, var8, var2, var3);
         };
      }
   }

   private int H(AurasISO88591.Inner_q var1, AurasISO88591.Inner_e var2, AurasISO88591.Inner_x var3, long var4) {
      int var23 = 0;
      long var6 = var4 ^ 17699556291262L;
      long var8 = var4 ^ 83447614072317L;
      boolean var10 = false;
      float var11 = 0.34F * var2.v * smooth(var2.n) * (1.0F + 0.6F * var2.k);
      if (true) {
         float var25;
         int var10000 = (var25 = var11 - 0.004F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
         if (var4 <= 1L) {
            return var10000;
         }

         if (var10000 < 0) {
            return 0;
         }

         var1.feet(0.06F, this.N);
      }

      float var12 = var1.height();
      float var13 = var1.width() * var2.T;
      float var14 = this.N[0];
      float var15 = this.N[1] + var12 * 0.55F;
      float var16 = this.N[2];
      float var17 = (float)Math.sqrt((double)(var14 * var14 + var15 * var15 + var16 * var16));
      float var22 = var17;
      float var10001 = 0.6F;
      if (var4 > 1L) {
         if (var17 < 0.6F) {
            return 0;
         }

         var22 = 0.45F * var13;
         var10001 = var17;
      }

      float var18 = var22 / var10001;
      int var19 = 0;

      while (true) {
         if (var19 < 3) {
            float var20 = 1.0F + 0.08F * (float)Math.sin(var2.b * 0.8 + (double)var19 * 2.1);
            var23 = var19;
            byte var24 = 0;
            if (var4 >= 0L) {
               if (false) {
                  break;
               }

               var24 = 1;
            }

            float var21 = (var19 == var24 ? 1.05F : 0.85F) * var13 * var20;
            this.D(
               var14 * (1.0F + var18),
               var15 * (1.0F + var18) + var12 * (0.27F * (float)var19 - 0.27F),
               var16 * (1.0F + var18),
               0.0F,
               var21,
               0.0F,
               0.0F,
               var11 * (var19 == 1 ? 1.0F : 0.8F),
               0.0F,
               this.g(var2, 0.15F + 0.3F * (float)var19, var8),
               var6,
               var3
            );
            var19++;
            if (true) {
               continue;
            }
         }

         var23 = 3;
         break;
      }

      return var23;
   }
   private int I(AurasISO88591.Inner_q var1, long var2, AurasISO88591.Inner_e var4, AurasISO88591.Inner_x var5) {
      float var51 = 0.0F;
      long var6 = var2 ^ 14837868768628L;
      long var8 = var2 ^ 29525734587454L;
      long var10 = var2 ^ 95122306021943L;
      float var13 = smooth(var4.n);
      float var14 = r(var13) * (1.0F + 0.18F * var4.k);
      float var15 = (float)Math.pow((double)var13, 1.2) * (1.0F + 0.45F * var4.k);
      boolean var12 = false;
      float var16 = (1.0F - var13) * (1.0F - var13) * 3.2F;
      float var17 = var1.height();
      float var18 = var1.width() * var4.T;
      float var19 = Math.max(var4.y, 0.05F);
      int var20 = 0;
      int var21 = 0;

      int var56;
      label87:
      while (true) {
         if (var21 >= 3 && var2 > 1L) {
            var56 = var20;
            break;
         }

         do {
            int var10000 = 14942;
            long var10001 = 1531119969021648836L ^ var2;
            short var53 = 2340;
            long var10002 = 8591271290933636285L ^ var2;
            var10000 = 17 + 9 * var21;
            if (var12) {
               return var10000;
            }

            float var22 = (float)Math.toRadians((double)var10000);

            float var30;
            label92: {
               label81:
               while (true) {
                  float var23 = var21 == 1 ? -0.19F : 0.23F;
                  short var50 = 5969;
                  float var24 = 0.76F * (0.97F + 0.05F * (float)var21) * var18 * var14;
                  var10001 = 4209878560735261418L ^ var2;
                  float var25 = var17 * (0.5F + 0.065F * (float)(var21 - 1));
                  double var26 = 2.3F * var4.b + (double)((float)var21 * (float) (Math.PI * 2) / 3.0F) + (double)var16;
                  double var28 = (double)((float)var21 * (float) (Math.PI * 2) / 3.0F) + (double)var23 * var4.b;
                  var30 = (float)var21 * 0.16F;
                  byte var31 = 26;
                  int var32 = 0;

                  while (var32 <= var31) {
                     var51 = 2.5F;
                     int var55 = var32;
                     if (var2 >= 1L) {
                        var51 = 2.5F * (float)var32;
                        if (var12) {
                           break label92;
                        }

                        var55 = var31;
                     }

                     float var33 = var51 / (float)var55;
                     float var34 = var33 / (2.3F * var19);
                     var1.feet(var34 * 0.55F, this.N);
                     double var35 = var26 - (double)var33;
                     double var37 = var28 - (double)(var23 * var34 * var19);
                     this.a(var35, var37, var22, var24, var32);
                     this.Z[var32] = this.Z[var32] + this.N[0];
                     this.U[var32] = this.U[var32] + this.N[1] + var25;
                     this.h[var32] = this.h[var32] + this.N[2];
                     var32++;
                     if (var12) {
                        break;
                     }
                  }

                  if (var2 < 0L) {
                     continue label87;
                  }

                  var32 = 0;

                  while (true) {
                     if (var32 >= var31) {
                        break label81;
                     }

                     float var45 = (float)var32 / (float)var31;
                     float var46 = (float)(var32 + 1) / (float)var31;
                     float var47 = K(var45) * var15;
                     if (var12) {
                        continue label87;
                     }

                     float var36 = K(var46) * var15;
                     if (var2 <= 1L) {
                        break;
                     }

                     float var52 = var47;
                     if (!var12) {
                        if (var2 > 1L) {
                           if (var47 < 0.004F && !var12) {
                              break label81;
                           }

                           var52 = 0.046F * var4.T * (float)Math.pow((double)(1.0F - var45), 1.25);
                        } else {
                           var52 = var47 * 0.004F;
                        }
                     }

                     float var48 = var52;
                     float var38 = 0.046F * var4.T * (float)Math.pow((double)(1.0F - var46), 1.25);
                     float var39 = 0.36F * var4.T * (0.25F + 0.75F * (1.0F - var45));
                     float var40 = 0.36F * var4.T * (0.25F + 0.75F * (1.0F - var46));
                     int var41 = this.g(var4, var30 + 0.55F * var45, var10);
                     int var42 = this.g(var4, var30 + 0.55F * var46, var10);
                     this.L(
                        this.Z[var32],
                        this.U[var32],
                        this.h[var32],
                        var8,
                        this.Z[var32 + 1],
                        this.U[var32 + 1],
                        this.h[var32 + 1],
                        var48,
                        var38,
                        var39,
                        var40,
                        var47,
                        var36,
                        0.35F * (1.0F - var45),
                        0.35F * (1.0F - var46),
                        var41,
                        var42,
                        var5
                     );
                     var20++;
                     var32++;
                     if (var12) {
                        break label81;
                     }
                  }
               }

               if (var2 <= 1L) {
                  continue label87;
               }

               var51 = Math.min(var15, 1.6F);
            }

            float var44 = var51;
            this.D(
               this.Z[0],
               this.U[0],
               this.h[0],
               0.064F * var4.T * var4.F,
               0.52F * var4.T * var4.F,
               0.5F,
               0.32F,
               var44,
               0.38F + 0.3F * var4.k,
               this.g(var4, var30, var10),
               var6,
               var5
            );
            var20++;
            var21++;
            if (!var12) {
               continue label87;
            }
         } while (var2 <= 1L);

         var56 = var20;
         break;
      }

      return var56;
   }

   private void a(double var1, double var3, float var5, float var6, int var7) {
      float var8 = (float)Math.cos(var1);
      float var9 = (float)Math.sin(var1);
      float var10 = (float)Math.cos(var3);
      float var11 = (float)Math.sin(var3);
      float var12 = (float)Math.cos((double)var5);
      float var13 = (float)Math.sin((double)var5);
      float var14 = var8 * var10 + var9 * var11;
      float var15 = var11 * var8 - var10 * var9;
      this.Z[var7] = (var8 * var12 + var10 * var14 * (1.0F - var12)) * var6;
      this.U[var7] = var15 * var13 * var6;
      this.h[var7] = (var9 * var12 + var11 * var14 * (1.0F - var12)) * var6;
   }

   private static float K(float var0) {
      return (float)Math.pow((double)(1.0F - var0), 1.6F);
   }

   private int u(AurasISO88591.Inner_q var1, AurasISO88591.Inner_e var2, AurasISO88591.Inner_x var3, long var4) {
      byte var52 = 0;
      float var66 = 0.0F;
      float var71 = 0.0F;
      long var6 = var4 ^ 120235135095845L;
      long var8 = var4 ^ 60094010311526L;
      long var10 = var4 ^ 30446221675873L;
      float var13 = smooth(var2.n);
      float var14 = r(var13) * (1.0F + 0.14F * var2.k);
      float var15 = (float)Math.pow((double)var13, 1.2) * (1.0F + 0.5F * var2.k);
      byte var12 = 0;
      float var16 = var1.height();
      float var17 = var1.width() * var2.T;
      int var18 = 0;
      int var19 = 0;

      int var46;
      while (true) {
         short var10001 = 31996;
         long var10002 = 4702673262377525258L ^ var4;
         if (var19 < 28) {
            float var67 = 0.0F;
            float var20 = 3.4F + 2.4F * v(var19, 1, var10);
            double var21 = var2.b / (double)var20 + (double)v(var19, 2, var10);
            int var23 = (int)Math.floor(var21);
            float var24 = (float)(var21 - (double)var23);
            var10001 = 25202;
            var10002 = 613418852363075208L ^ var4;
            var46 = var19 * 7919;
            short var60 = 21225;
            long var10003 = 9099723188840812048L ^ var4;
            int var25 = var46 + var23 * 104729;
            float var26 = (float) (Math.PI * 2) * v(var25, 3, var10);
            float var27 = (0.44F + 0.5F * v(var25, 4, var10)) * var17 * var14;
            float var28 = var16 * (0.02F + 0.9F * v(var25, 5, var10));
            var46 = var25;
            short var54 = var12;
            if (var4 >= 0L) {
               if (var12 != 0) {
                  break;
               }

               var54 = var12;
            }

            label68: {
               if (var4 >= 0L) {
                  if (var54 != 0) {
                     break label68;
                  }

                  var54 = 26776;
                  var10002 = 3991656681803084915L ^ var4;
                  var54 = 6;
               }

               var46 = v(var25, var54, var10) < 0.5F ? -1 : 1;
            }

            label62: {
               label78: {
                  float var47 = (float)var46;
                  short var10004 = 15850;
                  long var10005 = 7807763586985664790L ^ var4;
                  float var29 = var47 * (0.2F + 0.24F * v(var25, 7, var10));
                  short var68 = 6158;
                  long var72 = 3752670033090708683L ^ var4;
                  float var30 = 0.05F + 0.1F * v(var25, 8, var10);
                  float var31 = var24 * var20;
                  float var32 = var26 + var29 * var31 + (1.0F - var13) * (1.0F - var13) * 2.4F;
                  float var33 = var27 * (1.0F + 0.08F * (float)Math.sin((double)(var31 * 0.9F + var26)));
                  float var48 = var33 * (float)Math.cos((double)var32);
                  float var62 = var31 * 1.9F;
                  var10004 = 28546;
                  var10005 = 467094274129359731L ^ var4;
                  float var34 = var48 + 0.035F * (float)Math.sin((double)(var62 + v(var25, 9, var10) * (float) (Math.PI * 2)));
                  float var49 = var33 * (float)Math.sin((double)var32);
                  float var63 = var31 * 1.6F;
                  var10004 = 23496;
                  var10005 = 7335272478627514126L ^ var4;
                  float var35 = var49 + 0.035F * (float)Math.cos((double)(var63 + v(var25, 10, var10) * (float) (Math.PI * 2)));
                  float var50 = var28 + var30 * var31;
                  float var64 = var31 * 2.3F;
                  var10004 = 6436;
                  var10005 = 9088079479213229511L ^ var4;
                  float var36 = var50 + 0.03F * (float)Math.sin((double)(var64 + v(var25, 11, var10) * (float) (Math.PI * 2)));
                  var10004 = 20965;
                  var10005 = 7716434350589365513L ^ var4;
                  var1.feet(0.04F + 0.26F * v(var19, 12, var10), this.N);
                  float var37 = i(0.0F, 0.2F, var24) * (1.0F - i(0.58F, 1.0F, var24));
                  double var38 = var2.b;
                  short var10008 = 7287;
                  long var10009 = 4655669696734232755L ^ var4;
                  double var77 = var38 * (1.7 + 2.6 * (double)v(var19, 13, var10));
                  short var10006 = 32576;
                  long var10007 = 7302939145021940670L ^ var4;
                  float var40 = 0.66F + 0.34F * (0.5F + 0.5F * (float)Math.sin(var77 + (double)(v(var19, 14, var10) * (float) (Math.PI * 2))));
                  short var84 = 11871;
                  long var86 = 1534861319078458020L ^ var4;
                  double var56 = var38 * (0.42 + 0.3 * (double)v(var19, 15, var10));
                  short var69 = 11186;
                  long var78 = 8728107679047169874L ^ var4;
                  float var41 = (float)Math.pow(Math.max(0.0, Math.sin(var56 + (double)(v(var19, 16, var10) * (float) (Math.PI * 2)))), 28.0);
                  float var42 = var37 * var15 * (var40 + 0.55F * var41);
                  float var51 = var42;
                  if (var12 == 0) {
                     float var57 = 0.004F;
                     if (var4 >= 1L) {
                        if (var42 < 0.004F) {
                           var52 = var12;
                           if (var4 < 0L) {
                              break label62;
                           }

                           if (var12 == 0) {
                              break label78;
                           }
                        }

                        short var70 = 26126;
                        long var79 = 6858062273632467660L ^ var4;
                        var51 = (0.75F + 0.6F * v(var19, 17, var10)) * var2.T;
                        var57 = var2.F;
                     }

                     var51 *= var57;
                  }

                  float var43;
                  label51: {
                     label50: {
                        var43 = var51;
                        var54 = 19492;
                        var10002 = 6394688967462899914L ^ var4;
                        float var44 = v(var19, 18, var10);
                        var66 = var44;
                        if (var12 == 0) {
                           var71 = 0.78F;
                           if (var4 <= 1L) {
                              break label50;
                           }

                           if (var44 < 0.78F) {
                              var66 = var44;
                              var71 = 0.7F;
                              break label50;
                           }

                           var66 = 0.82F;
                        }

                        short var85 = 1259;
                        long var87 = 2808511166080161820L ^ var4;
                        var67 = var66 + 0.18F * v(var19, 19, var10);
                        break label51;
                     }

                     var67 = var66 * var71;
                  }

                  int var45 = this.g(var2, var67, var8);
                  this.D(
                     this.N[0] + var34,
                     this.N[1] + var36,
                     this.N[2] + var35,
                     0.027F * var43,
                     0.21F * var43 * (1.0F + 0.35F * var41),
                     0.7F * var41,
                     0.2F,
                     var42,
                     0.16F + 0.5F * var41,
                     var45,
                     var6,
                     var3
                  );
                  var18++;
               }

               var19++;
               var52 = var12;
            }

            if (var52 == 0) {
               continue;
            }
         }

         var46 = var18;
         break;
      }

      return var46;
   }
   private int p(long var1, AurasISO88591.Inner_q var3, AurasISO88591.Inner_e var4, AurasISO88591.Inner_x var5) {
      long var6 = var1 ^ 137629097543309L;
      long var8 = var1 ^ 117134738200519L;
      long var10 = var1 ^ 42681570906574L;
      float var13 = smooth(var4.n);
      float var14 = r(var13) * (1.0F + 0.16F * var4.k);
      float var15 = (float)Math.pow((double)var13, 1.2) * (1.0F + 0.45F * var4.k);
      float var16 = var3.height();
      float var17 = var3.width() * var4.T;
      byte var12 = 0;
      float var18 = Math.max(var4.y, 0.05F);
      float var19 = (1.0F - var13) * (1.0F - var13) * 2.6F;
      int var20 = 0;
      int var21 = 0;

      int var54;
      label113:
      while (true) {
         if (var21 >= 3 && var1 >= 0L) {
            var54 = var20;
            break;
         }

         label111:
         do {
            double var22 = var4.b / 2.6F + (double)var21 / 3.0;
            int var24 = (int)Math.floor(var22);
            float var25 = (float)(var22 - (double)var24);
            var54 = var24;

            label108:
            while (true) {
               float var26 = (float)var54 * 2.3999631F + (float)var21 * (float) (Math.PI * 2) / 3.0F + var19;
               float var27 = Math.min(0.46F, var25);

               label106:
               while (true) {
                  var54 = Math.max(2, Math.round(28.0F * var27 / 0.46F));
                  if (var12 != 0) {
                     return var54;
                  }

                  int var28 = var54;
                  int var29 = 0;

                  label102:
                  while (true) {
                     if (var29 <= var28) {
                        float var30 = var25 - var27 * (float)var29 / (float)var28;
                        var3.feet((var25 - var30) * 2.6F / var18 * 0.55F, this.N);
                        float var31 = var26 + 10.681416F * var30;
                        float var32 = 0.64F * (1.0F - 0.32F * var30) * var17 * var14;
                        this.Z[var29] = this.N[0] + var32 * (float)Math.cos((double)var31);
                        this.U[var29] = this.N[1] + var16 * (-0.04F + 1.16F * var30);
                        if (var12 != 0) {
                           continue label113;
                        }

                        this.h[var29] = this.N[2] + var32 * (float)Math.sin((double)var31);
                        var54 = var12;
                        if (var1 <= 0L) {
                           continue label108;
                        }

                        var29++;
                        if (var12 == 0) {
                           continue;
                        }
                     }

                     while (var1 < 0L) {
                        float var44 = 0.0F - 0.12F;
                        var3.feet((var25 - var44) * 2.6F / var18 * 0.55F, this.N);
                        float var46 = var26 + 10.681416F * var44;
                        float var48 = 0.64F * (1.0F - 0.32F * var44) * var17 * var14;
                        this.Z[var29] = this.N[0] + var48 * (float)Math.cos((double)var46);
                        this.U[var29] = this.N[1] + var16 * (-0.04F + 1.16F * var44);
                        if (var12 != 0) {
                           continue label113;
                        }

                        this.h[var29] = this.N[2] + var48 * (float)Math.sin((double)var46);
                        var54 = var12;
                        if (var1 <= 0L) {
                           continue label108;
                        }

                        var29++;
                        if (var12 == 0) {
                           continue label102;
                        }
                     }

                     float var43 = i(0.0F, 0.12F, var25) * (1.0F - i(0.7F, 1.0F, var25)) * var15;
                     float var53;
                     var54 = (var53 = var43 - 0.004F) == 0.0F ? 0 : (var53 < 0.0F ? -1 : 1);
                     int var45;
                     if (var12 == 0) {
                        if (var54 < 0) {
                           if (var1 <= 0L) {
                              if (var12 == 0) {
                                 continue label113;
                              }
                              continue label111;
                           }

                           if (var12 == 0) {
                              var21++;
                              if (var12 == 0) {
                                 continue label113;
                              }
                              continue label111;
                           }

                           var45 = 0;
                        } else {
                           var45 = 0;
                        }
                     } else {
                        var45 = var54;
                     }

                     while (var45 < var28) {
                        float var47 = var27 * (float)var45 / (float)var28 / 0.46F;
                        float var49 = var27 * (float)(var45 + 1) / (float)var28 / 0.46F;
                        float var33 = var25 - var27 * (float)var45 / (float)var28;
                        float var34 = var25 - var27 * (float)(var45 + 1) / (float)var28;
                        float var35 = K(var47) * var43;
                        float var36 = K(var49) * var43;
                        float var37 = 0.04F * var4.T * (float)Math.pow((double)(1.0F - var47), 1.2F) * (1.0F - 0.3F * var33);
                        float var38 = 0.04F * var4.T * (float)Math.pow((double)(1.0F - var49), 1.2F) * (1.0F - 0.3F * var34);
                        float var39 = 0.32F * var4.T * (0.3F + 0.7F * (1.0F - var47));
                        float var52 = 0.32F * var4.T;
                        float var10001 = 0.3F + 0.7F * (1.0F - var49);
                        if (var12 != 0) {
                           var27 = Math.min(var52, var10001);
                           continue label106;
                        }

                        float var40 = var52 * var10001;
                        if (var1 < 1L) {
                           var29 = var12;
                           continue label102;
                        }

                        int var41 = this.g(var4, 0.08F + 0.75F * var33 + 0.12F * (float)var21, var10);
                        int var42 = this.g(var4, 0.08F + 0.75F * var34 + 0.12F * (float)var21, var10);
                        this.L(
                           this.Z[var45],
                           this.U[var45],
                           this.h[var45],
                           var8,
                           this.Z[var45 + 1],
                           this.U[var45 + 1],
                           this.h[var45 + 1],
                           var37,
                           var38,
                           var39,
                           var40,
                           var35,
                           var36,
                           0.32F * (1.0F - var47),
                           0.32F * (1.0F - var49),
                           var41,
                           var42,
                           var5
                        );
                        var20++;
                        var45++;
                        if (var12 != 0) {
                           break;
                        }
                     }

                     if (var1 > 0L) {
                        this.D(
                           this.Z[0],
                           this.U[0],
                           this.h[0],
                           0.058F * var4.T * var4.F * (1.0F - 0.25F * var25),
                           0.46F * var4.T * var4.F,
                           0.32F,
                           0.32F,
                           var43,
                           0.38F + 0.3F * var4.k,
                           this.g(var4, 0.08F + 0.75F * var25 + 0.12F * (float)var21, var10),
                           var6,
                           var5
                        );
                        var20++;
                        var21++;
                        if (var12 == 0) {
                           continue label113;
                        }
                        continue label111;
                     }
                     break;
                  }
               }
            }
         } while (var1 < 0L);

         var54 = var20;
         break;
      }

      return var54;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int B(AurasISO88591.Inner_q var1, long var2, AurasISO88591.Inner_e var4, AurasISO88591.Inner_x var5) {
      long var6 = var2 ^ 130454119693603L;
      long var8 = var2 ^ 106659011161193L;
      long var10 = var2 ^ 49857621502560L;
      long var12 = var2 ^ 339500115047L;
      float var15 = smooth(var4.n);
      float var16 = r(var15) * (1.0F + 0.12F * var4.k);
      float var17 = (float)Math.pow((double)var15, 1.2) * (1.0F + 0.5F * var4.k);
      float var18 = var1.height();
      float var19 = var1.width() * var4.T;
      double var20 = 0.28F * var4.b + (double)((1.0F - var15) * (1.0F - var15) * 2.2F);
      byte var14 = 0;
      int var22 = 0;
      int var23 = 0;

      int var10000;
      while (true) {
         label213:
         if (var23 < V.length) {
            float[] var24 = V[var23];
            var10000 = var14;
            if (var2 < 1L) {
               break;
            }

            if (var14 != 0) {
               var10000 = var23;
               break;
            }

            float var30;
            float var10004;
            float var10005;
            label210: {
               float var25 = var24[1];
               var1.feet(0.05F + 0.12F * var25, this.N);
               double var26 = Math.toRadians((double)var24[0]) + var20;
               float var28 = 0.86F * var24[2] * var19 * var16;
               float var29 = 0.035F * (float)Math.sin(var4.b * 0.9 + (double)var23 * 1.7);
               this.z[var23] = this.N[0] + var28 * (float)Math.cos(var26);
               this.a[var23] = this.N[1] + var18 * var25 + var29;
               this.C[var23] = this.N[2] + var28 * (float)Math.sin(var26);
               short var10006 = 11894;
               long var10007 = 8043382095138970498L ^ var2;
               var30 = 0.72F + 0.28F * (float)Math.sin(var4.b * (1.2 + 1.6 * (double)v(var23, 31, var12)) + (double)var23 * 2.1);
               float var31 = i(0.08F * (float)(var23 % 5), 0.6F + 0.08F * (float)(var23 % 5), var15);
               this.k[var23] = var31 * var17;
               var10004 = 0.05F;
               if (var2 >= 0L) {
                  var10005 = 0.35F;
                  if (var14 != 0) {
                     break label210;
                  }

                  short var55 = 10817;
                  long var10008 = 5309549061660336032L ^ var2;
                  var10004 = 0.05F + 0.35F * v(var23, 32, var12);
               }

               var10005 = var24[3] > 1.2F ? 0.5F : 0.0F;
            }

            label222: {
               this.S[var23] = this.g(var4, var10004 + var10005, var10);
               float var32 = this.k[var23] * var30;
               float var44 = var32;
               if (var14 == 0) {
                  if (var2 > 1L) {
                     if (var32 < 0.004F) {
                        if (var2 <= 0L) {
                           if (var14 == 0) {
                              continue;
                           }
                           break label213;
                        }

                        if (var14 == 0) {
                           break label222;
                        }
                     }

                     var44 = var24[3] * var4.T * var4.F;
                  } else {
                     var44 = var32 * 0.004F;
                  }
               }

               float var54;
               float var10001;
               float var10002;
               float var10003;
               label195: {
                  float var33 = var44;
                  var10001 = this.z[var23];
                  var10002 = this.a[var23];
                  var10003 = this.C[var23];
                  var10004 = 0.033F * var33;
                  var10005 = 0.3F;
                  if (var2 > 0L) {
                     var54 = var33;
                     if (var14 != 0) {
                        break label195;
                     }

                     var10005 = 0.3F * var33;
                  }

                  var54 = var24[3] >= 0.85F ? 0.95F : 0.6F;
               }

               short var56 = 1960;
               long var10009 = 4113221462008656484L ^ var2;
               this.D(
                  var10001,
                  var10002,
                  var10003,
                  var10004,
                  var10005,
                  var54,
                  (v(var23, 33, var12) - 0.5F) * 0.5F,
                  var32,
                  0.5F + 0.25F * var4.k,
                  this.S[var23],
                  var6,
                  var5
               );
               var22++;
            }

            var23++;
            if (var14 == 0) {
               continue;
            }
         }

         if (var2 >= 0L) {
            var23 = 0;
         }

         var10000 = var23;
         break;
      }

      while (true) {
         int var35;
         if (var2 >= 1L) {
            if (var10000 < Q.length) {
               var35 = Q[var23][0];
               var10000 = Q[var23][1];
               if (var14 != 0) {
                  break;
               }
            } else {
               if (var2 > 0L) {
                  var10000 = var22;
                  break;
               }

               var35 = Q[var23][0];
               var10000 = Q[var23][1];
               if (var14 != 0) {
                  break;
               }
            }
         } else {
            var35 = var10000;
            var10000 = Q[var23][1];
            if (var14 != 0) {
               break;
            }
         }

         while (true) {
            label227: {
               int var36 = var10000;
               float var37 = this.z[var36] - this.z[var35];
               float var27 = this.a[var36] - this.a[var35];
               float var38 = this.C[var36] - this.C[var35];
               float var39 = (float)Math.sqrt((double)(var37 * var37 + var27 * var27 + var38 * var38));
               float var40 = 0.075F * var4.T;
               float var46 = var39;
               if (var2 > 0L) {
                  float var49 = var40 * 2.0F;
                  if (var14 == 0) {
                     var49 += 0.02F;
                     if (var2 > 1L) {
                        if (var39 < var49) {
                           if (var14 == 0) {
                              var23++;
                              if (var14 == 0) {
                                 break;
                              }
                              break label227;
                           }

                           var46 = i(0.35F + 0.05F * (float)var23, 0.95F, var15);
                        } else {
                           var46 = i(0.35F + 0.05F * (float)var23, 0.95F, var15);
                        }
                     } else {
                        var46 = i(var39, var49, var15);
                     }
                  } else {
                     var46 = i(var39, var49, 0.02F);
                  }
               }

               float var41 = var46;
               if (var2 > 0L) {
                  label169:
                  if (var14 == 0) {
                     float var42 = var40 / var39;
                     float var43 = var42 + (1.0F - 2.0F * var42) * var41;
                     float var34 = 0.75F * Math.min(this.k[var35], this.k[var36]) * (0.85F + 0.15F * (float)Math.sin(var4.b * 0.7 + (double)var23));
                     float var47 = var41;
                     float var51 = 0.0F;
                     if (var2 > 1L) {
                        if (var41 <= 0.0F) {
                           var23++;
                           if (var14 == 0) {
                              break;
                           }
                           break label169;
                        }

                        var47 = var34;
                        var51 = 0.004F;
                     }

                     float var57;
                     var10000 = (var57 = var47 - var51) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
                     if (var2 > 1L) {
                        if (var10000 < 0) {
                           if (var14 != 0) {
                              this.L(
                                 this.z[var35] + var37 * var42,
                                 this.a[var35] + var27 * var42,
                                 this.C[var35] + var38 * var42,
                                 var8,
                                 this.z[var35] + var37 * var43,
                                 this.a[var35] + var27 * var43,
                                 this.C[var35] + var38 * var43,
                                 0.0105F * var4.T * var4.F,
                                 0.0105F * var4.T * var4.F,
                                 0.13F * var4.T,
                                 0.13F * var4.T,
                                 var34,
                                 var34,
                                 0.22F,
                                 0.22F,
                                 this.S[var35],
                                 this.S[var36],
                                 var5
                              );
                              var22++;
                              var23++;
                              if (var14 == 0) {
                                 break;
                              }
                           } else {
                              var23++;
                              if (var14 == 0) {
                                 break;
                              }
                           }
                        } else {
                           this.L(
                              this.z[var35] + var37 * var42,
                              this.a[var35] + var27 * var42,
                              this.C[var35] + var38 * var42,
                              var8,
                              this.z[var35] + var37 * var43,
                              this.a[var35] + var27 * var43,
                              this.C[var35] + var38 * var43,
                              0.0105F * var4.T * var4.F,
                              0.0105F * var4.T * var4.F,
                              0.13F * var4.T,
                              0.13F * var4.T,
                              var34,
                              var34,
                              0.22F,
                              0.22F,
                              this.S[var35],
                              this.S[var36],
                              var5
                           );
                           var22++;
                           var23++;
                           if (var14 == 0) {
                              break;
                           }
                        }
                     } else if (var10000 != 0) {
                        this.L(
                           this.z[var35] + var37 * var42,
                           this.a[var35] + var27 * var42,
                           this.C[var35] + var38 * var42,
                           var8,
                           this.z[var35] + var37 * var43,
                           this.a[var35] + var27 * var43,
                           this.C[var35] + var38 * var43,
                           0.0105F * var4.T * var4.F,
                           0.0105F * var4.T * var4.F,
                           0.13F * var4.T,
                           0.13F * var4.T,
                           var34,
                           var34,
                           0.22F,
                           0.22F,
                           this.S[var35],
                           this.S[var36],
                           var5
                        );
                        var22++;
                        var23++;
                        if (var14 == 0) {
                           break;
                        }
                     } else {
                        var23++;
                        if (var14 == 0) {
                           break;
                        }
                     }
                  } else if (var14 == 0) {
                     break;
                  }
               } else if (var14 == 0) {
                  break;
               }
            }

            if (var2 > 0L) {
               return var22;
            }

            var35 = Q[var23][0];
            var10000 = Q[var23][1];
            if (var14 != 0) {
               return var10000;
            }
         }

         var10000 = var23;
      }

      return var10000;
   }

   private static float r(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F + 1.5F * var1 * var1;
   }

   private int g(AurasISO88591.Inner_e var1, float var2, long var3) {
      long var5;
      label23: {
         float var10000;
         label25: {
            var5 = var3 ^ 131301520141193L;
            var2 %= 2.0F;
            boolean var7 = false;
            var10000 = var2;
            float var10001 = 0.0F;
            if (!var7) {
               if (var2 < 0.0F) {
                  var2 += 2.0F;
               }

               var10000 = var2;
               if (var7) {
                  break label25;
               }

               var10001 = 1.0F;
            }

            if (!(var10000 > var10001)) {
               break label23;
            }

            var10000 = 2.0F - var2;
         }

         var2 = var10000;
      }

      int[] var8 = var1.d;
      int var9 = V(var8[0], var8[1], var5, i(0.0F, 0.55F, var2));
      return V(var9, var8[2], var5, i(0.5F, 1.0F, var2));
   }

   private void L(
      float param1,
      float param2,
      float param3,
      long param4,
      float param6,
      float param7,
      float param8,
      float param9,
      float param10,
      float param11,
      float param12,
      float param13,
      float param14,
      float param15,
      float param16,
      int param17,
      int param18,
      AurasISO88591.Inner_x param19
   ) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: aload 0
      // 002: getfield dev/purxiy/features/auras/d.m [F
      // 005: astore 21
      // 007: istore 20
      // 009: aload 21
      // 00b: bipush 0
      // 00c: fload 1
      // 00d: fastore
      // 00e: aload 21
      // 010: bipush 1
      // 011: fload 2
      // 012: fastore
      // 013: aload 21
      // 015: bipush 2
      // 016: fload 3
      // 017: fastore
      // 018: aload 21
      // 01a: bipush 3
      // 01b: fconst_0
      // 01c: fastore
      // 01d: aload 21
      // 01f: bipush 4
      // 020: fload 6
      // 022: fastore
      // 023: aload 21
      // 025: bipush 5
      // 026: fload 7
      // 028: fastore
      // 029: aload 21
      // 02b: sipush 4701
      // 02e: ldc2_w 3481191738987056084
      // 031: lload 4
      // 033: lxor
      // 034: pop2
      // 035: pop
      // 036: ldc_w 6
      // 039: fload 8
      // 03b: fastore
      // 03c: aload 21
      // 03e: sipush 5467
      // 041: ldc2_w 6449457738043329728
      // 044: lload 4
      // 046: lxor
      // 047: pop2
      // 048: pop
      // 049: ldc_w 7
      // 04c: fconst_0
      // 04d: fastore
      // 04e: aload 21
      // 050: sipush 6158
      // 053: ldc2_w 3752716188496036260
      // 056: lload 4
      // 058: lxor
      // 059: pop2
      // 05a: pop
      // 05b: ldc_w 8
      // 05e: fload 9
      // 060: fastore
      // 061: aload 21
      // 063: sipush 2340
      // 066: ldc2_w 8591259924551929987
      // 069: lload 4
      // 06b: lxor
      // 06c: pop2
      // 06d: pop
      // 06e: ldc 9
      // 070: fload 10
      // 072: fastore
      // 073: aload 21
      // 075: sipush 31505
      // 078: ldc2_w 711925211105059511
      // 07b: lload 4
      // 07d: lxor
      // 07e: pop2
      // 07f: pop
      // 080: ldc_w 10
      // 083: fload 11
      // 085: fload 9
      // 087: invokestatic java/lang/Math.max (FF)F
      // 08a: fastore
      // 08b: aload 21
      // 08d: sipush 933
      // 090: ldc2_w 8724250470493100599
      // 093: lload 4
      // 095: lxor
      // 096: pop2
      // 097: pop
      // 098: ldc_w 11
      // 09b: fload 12
      // 09d: fload 10
      // 09f: invokestatic java/lang/Math.max (FF)F
      // 0a2: fastore
      // 0a3: aload 21
      // 0a5: sipush 20965
      // 0a8: ldc2_w 7716410906922076262
      // 0ab: lload 4
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w 12
      // 0b3: fload 13
      // 0b5: fastore
      // 0b6: aload 21
      // 0b8: sipush 26967
      // 0bb: ldc2_w 5307561498168750283
      // 0be: lload 4
      // 0c0: lxor
      // 0c1: pop2
      // 0c2: pop
      // 0c3: ldc_w 13
      // 0c6: fload 14
      // 0c8: fastore
      // 0c9: aload 21
      // 0cb: sipush 24194
      // 0ce: ldc2_w 2514365906925668114
      // 0d1: lload 4
      // 0d3: lxor
      // 0d4: pop2
      // 0d5: pop
      // 0d6: ldc_w 14
      // 0d9: fload 15
      // 0db: fastore
      // 0dc: aload 21
      // 0de: sipush 11871
      // 0e1: ldc2_w 1534767334884030411
      // 0e4: lload 4
      // 0e6: lxor
      // 0e7: pop2
      // 0e8: pop
      // 0e9: ldc_w 15
      // 0ec: fload 16
      // 0ee: fastore
      // 0ef: bipush 0
      // 0f0: istore 22
      // 0f2: iload 22
      // 0f4: bipush 4
      // 0f5: if_icmpge 10d
      // 0f8: aload 19
      // 0fa: aload 21
      // 0fc: iload 17
      // 0fe: iload 18
      // 100: invokeinterface dev/purxiy/features/auras/d$x.vertex ([FII)V 4
      // 105: iload 20
      // 107: iinc 22 1
      // 10a: ifeq 0f2
      // 10d: lload 4
      // 10f: lconst_1
      // 110: lcmp
      // 111: iflt 105
      // 114: return
   }

   private void D(
      float param1,
      float param2,
      float param3,
      float param4,
      float param5,
      float param6,
      float param7,
      float param8,
      float param9,
      int param10,
      long param11,
      AurasISO88591.Inner_x param13
   ) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield dev/purxiy/features/auras/d.m [F
      // 004: astore 15
      // 006: aload 15
      // 008: bipush 0
      // 009: fload 1
      // 00a: fastore
      // 00b: aload 15
      // 00d: bipush 1
      // 00e: fload 2
      // 00f: fastore
      // 010: aload 15
      // 012: bipush 2
      // 013: fload 3
      // 014: fastore
      // 015: aload 15
      // 017: bipush 3
      // 018: fconst_1
      // 019: fastore
      // 01a: aload 15
      // 01c: bipush 4
      // 01d: fload 4
      // 01f: fastore
      // 020: aload 15
      // 022: bipush 5
      // 023: fload 5
      // 025: fload 4
      // 027: invokestatic java/lang/Math.max (FF)F
      // 02a: fastore
      // 02b: aload 15
      // 02d: sipush 4701
      // 030: ldc2_w 3481206463359572638
      // 033: lload 11
      // 035: lxor
      // 036: pop2
      // 037: pop
      // 038: ldc_w 6
      // 03b: fload 6
      // 03d: fastore
      // 03e: aload 15
      // 040: sipush 5467
      // 043: ldc2_w 6449440541950729610
      // 046: lload 11
      // 048: lxor
      // 049: pop2
      // 04a: pop
      // 04b: ldc_w 7
      // 04e: fload 7
      // 050: fastore
      // 051: aload 15
      // 053: sipush 6158
      // 056: ldc2_w 3752700089733501166
      // 059: lload 11
      // 05b: lxor
      // 05c: pop2
      // 05d: pop
      // 05e: ldc_w 8
      // 061: fconst_0
      // 062: fastore
      // 063: aload 15
      // 065: sipush 2340
      // 068: ldc2_w 8591283447098098121
      // 06b: lload 11
      // 06d: lxor
      // 06e: pop2
      // 06f: pop
      // 070: ldc 9
      // 072: fconst_0
      // 073: fastore
      // 074: aload 15
      // 076: sipush 31505
      // 079: ldc2_w 711942102254203901
      // 07c: lload 11
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc_w 10
      // 084: fconst_0
      // 085: fastore
      // 086: bipush 0
      // 087: aload 15
      // 089: sipush 933
      // 08c: ldc2_w 8724268733918923645
      // 08f: lload 11
      // 091: lxor
      // 092: pop2
      // 093: pop
      // 094: ldc_w 11
      // 097: fconst_0
      // 098: fastore
      // 099: aload 15
      // 09b: sipush 20965
      // 09e: ldc2_w 7716396186911119660
      // 0a1: lload 11
      // 0a3: lxor
      // 0a4: pop2
      // 0a5: pop
      // 0a6: ldc_w 12
      // 0a9: fload 8
      // 0ab: fastore
      // 0ac: aload 15
      // 0ae: sipush 26967
      // 0b1: ldc2_w 5307536876078178689
      // 0b4: lload 11
      // 0b6: lxor
      // 0b7: pop2
      // 0b8: pop
      // 0b9: ldc_w 13
      // 0bc: fload 9
      // 0be: fastore
      // 0bf: aload 15
      // 0c1: sipush 24194
      // 0c4: ldc2_w 2514352043727394392
      // 0c7: lload 11
      // 0c9: lxor
      // 0ca: pop2
      // 0cb: pop
      // 0cc: ldc_w 14
      // 0cf: fconst_0
      // 0d0: fastore
      // 0d1: aload 15
      // 0d3: sipush 11871
      // 0d6: ldc2_w 1534743851261814401
      // 0d9: lload 11
      // 0db: lxor
      // 0dc: pop2
      // 0dd: pop
      // 0de: ldc_w 15
      // 0e1: fconst_0
      // 0e2: fastore
      // 0e3: istore 14
      // 0e5: bipush 0
      // 0e6: istore 16
      // 0e8: iload 16
      // 0ea: bipush 4
      // 0eb: if_icmpge 103
      // 0ee: aload 13
      // 0f0: aload 15
      // 0f2: iload 10
      // 0f4: iload 10
      // 0f6: invokeinterface dev/purxiy/features/auras/d$x.vertex ([FII)V 4
      // 0fb: iload 14
      // 0fd: iinc 16 1
      // 100: ifeq 0e8
      // 103: lload 11
      // 105: lconst_1
      // 106: lcmp
      // 107: iflt 0fb
      // 10a: return
   }

   private static int V(int var0, int var1, long var2, float var4) {
      int var10001 = 11842;
      long var10002 = 4841189672025102916L ^ var2;
      int var10000 = var0 >> 16;
      var10001 = (short)18743;
      var10002 = 7800050888634596661L ^ var2;
      float var8 = (float)(var10000 & 0xFF);
      short var24 = 11186;
      long var10003 = 8728035986004713405L ^ var2;
      var10001 = var1 >> 16;
      short var25 = 576;
      var10003 = 6356206483768555085L ^ var2;
      var10001 &= 255;
      short var37 = 11186;
      long var10004 = 8728035986004713405L ^ var2;
      int var26 = var0 >> 16;
      short var38 = 576;
      var10004 = 6356206483768555085L ^ var2;
      int var5 = Math.round(var8 + (float)(var10001 - (var26 & 0xFF)) * var4);
      int var16 = 13592;
      var10002 = 6366245065902948663L ^ var2;
      var10000 = var0 >> 8;
      var16 = (short)576;
      var10002 = 6356206483768555085L ^ var2;
      float var10 = (float)(var10000 & 0xFF);
      short var29 = 6158;
      var10003 = 3752739080299097124L ^ var2;
      var16 = var1 >> 8;
      short var30 = 576;
      var10003 = 6356206483768555085L ^ var2;
      var16 &= 255;
      short var41 = 6158;
      var10004 = 3752739080299097124L ^ var2;
      int var31 = var0 >> 8;
      short var42 = 576;
      var10004 = 6356206483768555085L ^ var2;
      int var6 = Math.round(var10 + (float)(var16 - (var31 & 0xFF)) * var4);
      int var20 = 576;
      var10002 = 6356206483768555085L ^ var2;
      float var11 = (float)(var0 & 0xFF);
      short var33 = 576;
      var10003 = 6356206483768555085L ^ var2;
      var20 = var1 & 0xFF;
      short var44 = 576;
      var10004 = 6356206483768555085L ^ var2;
      int var7 = Math.round(var11 + (float)(var20 - (var0 & 0xFF)) * var4);
      short var22 = 11186;
      var10002 = 8728035986004713405L ^ var2;
      var10000 = var5 << 16;
      short var35 = 6158;
      var10003 = 3752739080299097124L ^ var2;
      return var10000 | var6 << 8 | var7;
   }

   static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float i(float var0, float var1, float var2) {
      return smooth((var2 - var0) / (var1 - var0));
   }

   private static float v(int var0, int var1, long var2) {
      short var10001 = 24131;
      long var10002 = 7160442277472735171L ^ var2;
      int var10000 = var0 * -1640531535;
      short var15 = 22834;
      long var10003 = 265126007348529340L ^ var2;
      var10000 += var1 * -2048144777;
      var10001 = 26789;
      var10002 = 8797425044012710147L ^ var2;
      int var4 = var10000 + 374761393;
      short var17 = 10333;
      var10003 = 650175613677205976L ^ var2;
      var4 ^= var4 >>> 15;
      var10001 = 25951;
      var10002 = 61886287279338751L ^ var2;
      var4 *= 739982445;
      short var19 = 2275;
      var10003 = 2554003020517693818L ^ var2;
      var4 ^= var4 >>> 12;
      var10001 = 18273;
      var10002 = 8993858890141734632L ^ var2;
      var4 *= 695872825;
      short var21 = 11871;
      var10003 = 1534873753812664261L ^ var2;
      var4 ^= var4 >>> 15;
      var10001 = 6158;
      var10002 = 3752679588050389418L ^ var2;
      return (float)(var4 >>> 8) / 1.6777216E7F;
   }

   static {
      long var0 = 99891678411066L;
      long[] var6 = new long[44];
      int var3 = 0;
      String var4 = "Ñ°Ù]µ&\u0010z\u0012óVabx\u008bë<Q\\©\u0011\u008a9e\u0007VÒ½Ú\u0003µ4ÿv÷99®\u0000\u009aÚ°¨/\u0089J8¡ÐEã¥\u0095\u009eº\u0091@ýrÑÞ;\u008a\u0082\u0013ÈËý\u00024\u0085\u0086º\u008aK¥£RúR\u000e\u0000ù¯pÞx\u00976o\u009f\u008b\u0006q¼\u009cs\b\u008cD\u0099Á^ÿû4\u001e7~\u0016\u0081\u008d\u001fdU`TýC\"XËäð\u008a!Û\u0002\u0013i\u009aM]ñ<¼ÒÑÛÒ¥\u0014{\u008eâ\u0007\u0083K\u0099c\fõÐ¬\u0082\u001e¥d}]¨\u0005ñyIÀn1ÜS~ûZ\u0090\u0016(\u0019È\u0005Q!\u0000\u0087\u008f\u0083\u0089!Ïb\r`ê\u008cìg1âÝî@îµ~×\fU¼\u008cB\u0086\u008eI\"|\u001a0\u0001&Ô8úAY.S\u009bt«h.í\u0097¿Ùû/\u0001_LT>!îÆ¯ÿ¯6|Ü\u001eÄ\r±\u0091t6\u007fs7¸#ôúkøõL\u0081ãêU,¡\u0089Â?\u0013§÷sO¿ê>\u009cËÔ\u0002\u0085\u0000\u009aH7É#\u0012\u0096H!c\u0091\u009dô\u0003Ü©Mú\u0018\u000e\u0099$_\u008fuâÝ\näÿ!\u0089\u0004}\u0006\u0015dtÂ\u009a-ä\u0016(£";
      int var5 = "Ñ°Ù]µ&\u0010z\u0012óVabx\u008bë<Q\\©\u0011\u008a9e\u0007VÒ½Ú\u0003µ4ÿv÷99®\u0000\u009aÚ°¨/\u0089J8¡ÐEã¥\u0095\u009eº\u0091@ýrÑÞ;\u008a\u0082\u0013ÈËý\u00024\u0085\u0086º\u008aK¥£RúR\u000e\u0000ù¯pÞx\u00976o\u009f\u008b\u0006q¼\u009cs\b\u008cD\u0099Á^ÿû4\u001e7~\u0016\u0081\u008d\u001fdU`TýC\"XËäð\u008a!Û\u0002\u0013i\u009aM]ñ<¼ÒÑÛÒ¥\u0014{\u008eâ\u0007\u0083K\u0099c\fõÐ¬\u0082\u001e¥d}]¨\u0005ñyIÀn1ÜS~ûZ\u0090\u0016(\u0019È\u0005Q!\u0000\u0087\u008f\u0083\u0089!Ïb\r`ê\u008cìg1âÝî@îµ~×\fU¼\u008cB\u0086\u008eI\"|\u001a0\u0001&Ô8úAY.S\u009bt«h.í\u0097¿Ùû/\u0001_LT>!îÆ¯ÿ¯6|Ü\u001eÄ\r±\u0091t6\u007fs7¸#ôúkøõL\u0081ãêU,¡\u0089Â?\u0013§÷sO¿ê>\u009cËÔ\u0002\u0085\u0000\u009aH7É#\u0012\u0096H!c\u0091\u009dô\u0003Ü©Mú\u0018\u000e\u0099$_\u008fuâÝ\näÿ!\u0089\u0004}\u0006\u0015dtÂ\u009a-ä\u0016(£"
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
            long var25 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var25;
                  if (var2 >= var5) {
                     g = var6;
                     F = new Integer[44];
                     short var9 = 6224;
                     R = 16;
                     short var10 = 7713;
                     d = 3;
                     short var11 = 30891;
                     P = 26;
                     short var12 = 29220;
                     L = 28;
                     short var13 = 29220;
                     t = 28;
                     short var14 = 7713;
                     v = 3;
                     V = new float[][]{
                        {0.0F, 0.8F, 1.0F, 1.25F},
                        {19.0F, 0.88F, 0.95F, 0.85F},
                        {39.0F, 0.84F, 1.0F, 1.0F},
                        {54.0F, 0.71F, 0.97F, 1.1F},
                        {140.0F, 0.4F, 1.0F, 1.15F},
                        {161.0F, 0.53F, 0.96F, 0.9F},
                        {178.0F, 0.36F, 1.02F, 1.0F},
                        {200.0F, 0.22F, 0.98F, 0.85F},
                        {255.0F, 0.62F, 1.0F, 1.0F},
                        {276.0F, 0.55F, 0.95F, 1.3F},
                        {297.0F, 0.66F, 1.0F, 0.9F},
                        {95.0F, 0.56F, 1.06F, 0.7F},
                        {226.0F, 0.86F, 1.0F, 0.65F},
                        {322.0F, 0.3F, 1.05F, 0.75F},
                        {62.0F, 0.24F, 1.0F, 0.6F}
                     };
                     Q = new int[][]{{0, 1}, {1, 2}, {2, 3}, {4, 5}, {5, 6}, {6, 4}, {6, 7}, {8, 9}, {9, 10}};
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var25;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "²:N+{\u0000\u009bÂ~\u0090i®^xéõ";
                  var5 = "²:N+{\u0000\u009bÂ~\u0090i®^xéõ".length();
                  var2 = 0;
            }

            int var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   static final class Inner_e {
      AuraStyle f = AuraStyle.J;
      float T = 1.0F;
      float y = 1.0F;
      double b;
      float n = 1.0F;
      float k;
      final int[] d = new int[3];
      float F = 1.0F;
      float v = 1.0F;
   }

   interface Inner_q {
      void feet(float var1, float[] var2);

      float height();

      float width();
   }

   interface Inner_x {
      void vertex(float[] var1, int var2, int var3);
   }
}
