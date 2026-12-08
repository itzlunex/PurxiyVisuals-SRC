package dev.purxiy.features.halo;

final class HaloISO885912 {
   static final float d = 5.2F;
   private static final float o = 2.6F;
   private static final float I = (float) (Math.PI * 2);
   private static final int T;
   private static final int i;
   private static final int N;
   private HaloISO885915 D;
   private HaloISO885912.s r;
   private HaloISO885912.Inner_c z;
   private int c;
   private int n;
   private int w;
   private int k;
   private int B;
   private float L;
   private float x;
   private float G;
   private float Y;
   private float J;
   private float W;
   private float p;
   private float j;
   private float R;
   private float E;
   private float P;
   private float H;
   private float f;
   private int O;
   private int b;
   private static final long[] a;
   private static final Integer[] e;

   void build(HaloISO885915 var1, HaloDesign var2, HaloISO885912.s var3, HaloISO885912.Inner_c var4) {
      long var5 = 24564481230309L;
      long var7 = var5 ^ 47048085787229L;
      long var9 = var5 ^ 93033922812828L;
      long var11 = var5 ^ 1064444413051L;
      long var13 = var5 ^ 7962712657066L;
      long var10001 = var5 ^ 40261286097259L;
      int var15 = (int)((var5 ^ 40261286097259L) >>> 48);
      int var16 = (int)((var5 ^ 40261286097259L) << 16 >>> 48);
      int var17 = (int)(var10001 << 32 >>> 32);
      long var18 = var5 ^ 50133300125261L;
      this.D = var1;
      this.r = var3;
      this.z = var4;
      var1.clear();
      if (!(var4.T <= 0.002F)) {
         int var20 = var4.H | 0xFF000000;
         this.c = HaloISO885912.Inner_e.lerp(var20, -2068, 0.52F);
         this.n = HaloISO885912.Inner_e.lerp(HaloISO885912.Inner_e.saturate(var20, 0.12F), -2068, 0.12F);
         this.w = HaloISO885912.Inner_e.lerp(HaloISO885912.Inner_e.hue(var20, 0.075F), -2068, 0.45F);
         this.k = HaloISO885912.Inner_e.lerp(var20, -19833, 0.55F);
         this.B = HaloISO885912.Inner_e.lerp(-15922666, var20, 0.13F);
         this.G = var4.N * var4.N;
         this.L = (0.32F + 0.68F * var4.c) * (1.0F + 0.45F * this.G);
         this.x = 2.6F * (0.42F + 0.7F * var4.c) * (1.0F + 0.25F * this.G);
         float var21 = 5.2F * var4.u;
         switch (var2) {
            case o:
               this.s((char)var15, (short)var16, var21, var17);
               break;
            case v:
               this.M(var18, var21);
               break;
            case C:
               this.k(var9, var21);
               break;
            case W:
               this.G(var21, var11);
               break;
            case L:
               this.L(var7, var21);
               break;
            case m:
               this.F(var21, var13);
         }
      }
   }

   private void s(char var1, short var2, float var3, int var4) {
      long var5 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32;
      long var7 = var5 ^ 40445643141532L;
      long var9 = var5 ^ 100708112667703L;
      float var11 = this.z.J;
      float var12 = 0.93F + 0.07F * (float)Math.sin((double)(var11 * 1.25F));
      float var13 = 0.3F * this.z.u;
      this.X(
         var3,
         0.0F,
         a(22801, 834966638898960430L ^ var5),
         (var6, var7x) -> {
            long var8 = (var7 ^ 92699492285902L) >>> 8;
            int var10 = (int)((var7 ^ 92699492285902L) << 56 >>> 56);
            float var11x = K(var6, var11 * 1.05F) + 0.55F * K(var6, -var11 * 0.66F + 2.2F) + this.j(var8, (byte)var10, var6) + var7x;
            float var12x = 0.5F + 0.5F * (float)Math.sin((double)(var6 + var11 * 0.35F));
            int var13x = HaloISO885912.Inner_e.lerp(this.c, this.w, 0.28F * var12x);
            this.c(
               var13 * (1.0F + 0.12F * var11x),
               this.x * (1.0F + 0.3F * var11x),
               0.95F + 0.45F * var11x,
               this.L * 0.62F * var12 * (0.9F + 0.6F * var11x),
               1.0F,
               0.55F + 0.35F * Math.min(var11x, 1.0F),
               var13x,
               HaloISO885912.Inner_e.lerp(this.n, this.w, 0.3F * var12x)
            );
         },
         var9
      );
   }

   private void M(long var1, float var3) {
      int var5 = 0;
      long var4 = var1 ^ 50613626837940L;
      long var10001 = var1 ^ 71806743795104L;
      int var6 = (int)((var1 ^ 71806743795104L) >>> 48);
      int var7 = (int)((var1 ^ 71806743795104L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var1 ^ 140240976338615L;
      long var11 = var1 ^ 140216808518925L;
      long var13 = var1 ^ 90784626146065L;
      long var15 = (var1 ^ 26673371734243L) >>> 16;
      int var17 = (int)((var1 ^ 26673371734243L) << 48 >>> 48);
      float var19 = this.z.J;
      float var20 = this.z.u;
      boolean var18 = false;
      float var30 = var3 * 0.74F;
      short var10003 = 1867;
      long var10004 = 714368743063906649L ^ var1;
      this.X(
         var30,
         0.0F,
         64,
         (var6x, var7x) -> {
            long var8x = var15 << 16 | (long)var5 << 48 >>> 48;
            long var10 = (var8x ^ 107491397157783L) >>> 8;
            int var12 = (int)((var8x ^ 107491397157783L) << 56 >>> 56);
            float var13x = K(var6x, -var19 * 1.4F) + this.j(var10, (byte)var12, var6x) + var7x;
            this.c(
               0.17F * var20 * (1.0F + 0.2F * var13x),
               this.x * 0.75F * (1.0F + 0.4F * var13x),
               0.82F + 0.5F * var13x,
               this.L * 0.42F * (0.75F + 0.8F * var13x),
               1.0F,
               0.45F + 0.4F * Math.min(var13x, 1.0F),
               this.c,
               this.n
            );
         },
         var13
      );
      float var21 = var19 * 0.32F;
      int var22 = 0;

      while (var22 < 4) {
         float var23 = (float)var22 * (float) (Math.PI * 2) / 4.0F + var21;
         boolean var10000 = var18;
         float var24 = 0.5F + 0.5F * (float)Math.sin((double)(var19 * 1.7F - (float)var22 * (float) (Math.PI * 2) / 4.0F));
         float var25 = 0.56F;
         int var26 = var22;
         float var31 = var23 - var25;
         float var10005 = var23 + var25;
         short var10006 = 26108;
         long var10007 = 4136506221684329448L ^ var1;
         this.Y(
            var3,
            0.0F,
            var31,
            var10005,
            14,
            (char)var6,
            (var7x, var8x) -> {
               long var9x = (var4 ^ 96247221074112L) >>> 8;
               int var11x = (int)((var4 ^ 96247221074112L) << 56 >>> 56);
               float var12 = Math.min(var8x, 1.0F - var8x);
               float var13x = 0.45F + 0.55F * smooth(0.0F, 0.2F, var12);
               float var14 = this.j(var9x, (byte)var11x, var7x) + 0.6F * K(var7x, var23 + (var24 - 0.5F) * 0.6F) * var24;
               this.c(
                  0.27F * var20 * var13x * (1.0F + 0.15F * var14),
                  this.x * (1.0F + 0.35F * var14),
                  (0.88F + 0.32F * var24 + 0.4F * var14) * (0.75F + 0.25F * var13x),
                  this.L * 0.6F * (0.8F + 0.45F * var24 + 0.6F * var14),
                  1.0F,
                  0.5F + 0.3F * var24,
                  HaloISO885912.Inner_e.lerp(this.c, this.w, 0.18F * (float)(var26 % 2)),
                  this.n
               );
            },
            var7,
            var8
         );
         float var27 = var23 + (float) (Math.PI / 4);
         float var28 = (float)Math.pow(0.5 + 0.5 * Math.sin((double)(var19 * 2.2F - (float)var22 * (float) (Math.PI * 2) / 4.0F - (float) (Math.PI / 4))), 4.0);
         float var29 = this.z(var11, var27 + this.r.a);
         if (var1 >= 0L) {
            if (!var18) {
               if (var29 > 0.01F) {
                  this.N(
                     var3,
                     0.0F,
                     var27,
                     var9,
                     0.3F * var20 * (0.8F + 0.4F * var28),
                     this.x * 0.8F * (1.0F + var28),
                     (1.0F + 0.8F * var28) * var29,
                     this.L * 0.7F * (0.6F + var28) * var29,
                     0.75F + 0.25F * var28,
                     this.c,
                     this.n,
                     0.35F + 0.55F * var28
                  );
               }

               var22++;
            }

            var10000 = var18;
         }

         if (var10000) {
            break;
         }
      }
   }
   private void k(long var1, float var3) {
      byte var34 = 0;
      long var4 = (var1 ^ 569589884581L) >>> 8;
      int var6 = (int)((var1 ^ 569589884581L) << 56 >>> 56);
      long var7 = var1 ^ 7189002689382L;
      long var9 = var1 ^ 53277763733034L;
      long var11 = var1 ^ 7161613676764L;
      long var13 = var1 ^ 47917960543936L;
      float var16 = this.z.J;
      float var17 = this.z.u;
      short var10003 = 23931;
      long var10004 = 315963580820846245L ^ var1;
      this.X(
         var3,
         0.0F,
         72,
         (var5, var6x) -> {
            long var7x = (var9 ^ 53808090407055L) >>> 8;
            int var9x = (int)((var9 ^ 53808090407055L) << 56 >>> 56);
            float var10 = t(var5, var16);
            float var11x = 0.6F * var10 + this.j(var7x, (byte)var9x, var5) + var6x;
            this.c(
               0.28F * var17 * (1.0F + 0.12F * var11x),
               this.x * (1.0F + 0.4F * var11x),
               0.92F + 0.5F * var11x,
               this.L * 0.55F * (0.85F + 0.8F * var11x),
               1.0F,
               0.5F + 0.35F * Math.min(var11x, 1.0F),
               this.c,
               this.n
            );
         },
         var13
      );
      short var10001 = 15317;
      long var10002 = 506708774906335250L ^ var1;
      byte var18 = 10;
      byte var15 = 0;
      int var19 = 0;

      while (var19 < var18) {
         float var20 = (float)var19 * (float) (Math.PI * 2) / (float)var18;
         float var21 = this.z(var11, var20 + this.r.a);
         float var10000 = var21;
         float var35 = 0.01F;

         label139: {
            label130:
            while (true) {
               float var36;
               int var30 = (var36 = var10000 - var35) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
               int var31;
               if (var15 == 0) {
                  if (var30 <= 0) {
                     var31 = var15;
                     if (var1 >= 0L) {
                        if (var15 == 0) {
                           break;
                        }

                        var31 = var19;
                     }
                  } else {
                     var31 = var19;
                  }

                  if (var1 >= 1L) {
                     if (var15 == 0) {
                        var31 = var31 % 2 == 0 ? 1 : 0;
                     }
                  } else {
                     var31 = var31 % var15 == 0 ? 1 : 0;
                  }
               } else {
                  var31 = var30 == 0 ? 1 : 0;
               }

               label128:
               while (true) {
                  int var22 = var31;
                  float var23 = (var22 != 0 ? 2.6F : 1.55F) * var17 * smooth(0.0F, 1.0F, var21);
                  float var24 = t(var20, var16);
                  float var25 = (0.85F + 0.6F * var24 + this.j(var4, (byte)var6, var20)) * var21;
                  byte var32 = ((this.D.begin(0, false, 0.0F)) ? (byte)1 : (byte)0);
                  if (var15 == 0) {
                     if (var32 == 0) {
                        return;
                     }

                     var32 = 0;
                  }

                  int var26 = var32;

                  while (true) {
                     while (var26 <= 4) {
                        float var27 = (float)var26 / 4.0F;
                        var10000 = var3;
                        var35 = 0.25F;
                        if (var15 != 0) {
                           continue label130;
                        }

                        float var28 = var3 + 0.25F * var17 * var27 * var27;
                        var31 = var15;
                        float var29 = var25 * (1.0F - 0.35F * var27)
                           + 0.5F * var24 * (float)Math.exp((double)(-(var27 - 0.85F) * (var27 - 0.85F) / 0.04F)) * var21;
                        this.d(var28, var23 * var27, var20 + this.r.a);
                        if (var1 <= 0L) {
                           if (var1 >= 1L) {
                              if (var15 == 0) {
                                 var31 = var15 % 2 == 0 ? 1 : 0;
                              }
                           } else {
                              var31 = var15 % var15 == 0 ? 1 : 0;
                           }
                           continue label128;
                        }

                        this.E(
                           0.3F * var17 * (1.0F - 0.9F * (float)Math.pow((double)var27, 0.9F)),
                           this.x * 0.75F * (0.7F + 0.5F * var24),
                           var29,
                           this.L * 0.7F * var29,
                           1.0F,
                           0.55F + 0.35F * var24,
                           HaloISO885912.Inner_e.lerp(this.c, this.w, 0.25F * var27),
                           this.n
                        );
                        var26++;
                        if (var15 != 0) {
                           break;
                        }
                     }

                     if (var1 > 1L) {
                        this.D.end();
                        var34 = var15;
                        if (var1 <= 0L) {
                           break label139;
                        }

                        if (var15 != 0) {
                           var34 = var15;
                           break label139;
                        }

                        if (var22 != 0) {
                           this.N(
                              var3 + 0.25F * var17,
                              var23 + 0.15F * var17,
                              var20,
                              var7,
                              0.15F * var17 * (0.7F + 0.6F * var24),
                              this.x * 0.45F,
                              (0.6F + 0.8F * var24) * var21,
                              this.L * 0.45F * (0.4F + var24) * var21,
                              0.6F,
                              this.c,
                              this.n,
                              0.15F + 0.6F * var24
                           );
                        }
                        break label130;
                     }

                     byte var33 = ((this.D.begin(0, false, 0.0F)) ? (byte)1 : (byte)0);
                     if (var15 == 0) {
                        if (var33 == 0) {
                           return;
                        }

                        var33 = 0;
                     }

                     var26 = var33;
                  }
               }
            }

            var19++;
            var34 = var15;
         }

         if (var34 != 0) {
            break;
         }
      }
   }

   private void G(float var1, long var2) {
      float var40 = 0.0F;
      float var44 = 0.0F;
      float var41 = 0.0F;
      float var45 = 0.0F;
      long var4 = var2 ^ 81269443743433L;
      long var6 = (var2 ^ 93383025293634L) >>> 8;
      int var8 = (int)((var2 ^ 93383025293634L) << 56 >>> 56);
      long var9 = var2 ^ 91135478105217L;
      long var11 = var2 ^ 134698361287154L;
      long var13 = var2 ^ 91162850324283L;
      long var15 = var2 ^ 140729791488295L;
      float var26 = this.z.J;
      boolean var25 = false;
      float var27 = this.z.u;
      short var10003 = 14792;
      long var10004 = 4231619316812680673L ^ var2;
      this.X(
         var1,
         0.0F,
         64,
         (var5, var6x) -> {
            long var7 = (var11 ^ 51056590784688L) >>> 8;
            int var9x = (int)((var11 ^ 51056590784688L) << 56 >>> 56);
            float var10 = 0.5F * K(var5, var26 * 0.5F) + this.j(var7, (byte)var9x, var5) + var6x;
            this.c(
               0.12F * var27 * (1.0F + 0.3F * var10),
               this.x * 0.8F * (1.0F + 0.4F * var10),
               0.55F + 0.45F * var10,
               this.L * 0.34F * (0.8F + 0.8F * var10),
               0.8F,
               0.4F + 0.3F * Math.min(var10, 1.0F),
               this.c,
               this.n
            );
         },
         var15
      );
      int var28 = 0;

      int var38;
      do {
         int var10001 = 15188;
         long var10002 = 264321226635284346L ^ var2;
         if (var28 >= 26) {
            break;
         }

         label107: {
            float var29 = T(var28, var4, 1) * (float) (Math.PI * 2) + var26 * (0.16F + 0.3F * T(var28, var4, 2)) + this.r.a;
            float var30 = this.z(var13, var29);
            float var10000 = var30;
            if (!var25) {
               float var42 = 0.01F;
               if (var2 > 1L) {
                  if (var30 <= 0.01F) {
                     var38 = ((var25) ? 1 : 0);
                     if (var2 <= 1L) {
                        continue;
                     }

                     if (!var25) {
                        break label107;
                     }
                  }

                  var10000 = var1;
                  var42 = 0.88F + 0.24F * T(var28, var4, 3);
               }

               var10000 *= var42;
            }

            float var31;
            float var32;
            float var33;
            label88: {
               var31 = var10000;
               var32 = (T(var28, var4, 4) - 0.5F) * 1.5F * var27;
               float var47 = var26 * (1.1F + 2.4F * T(var28, var4, 5));
               short var10005 = 2028;
               long var10006 = 354484696000574411L ^ var2;
               var33 = (float)Math.pow(0.5 + 0.5 * Math.sin((double)(var47 + T(var28, var4, 6) * (float) (Math.PI * 2))), 3.0);
               var38 = var28;
               if (var2 >= 0L) {
                  if (var25) {
                     break label88;
                  }

                  var10001 = (short)12635;
                  var10002 = 4027283207020250465L ^ var2;
                  var38 = var28 % 6;
               }

               var38 = var38 == 0 ? 1 : 0;
            }

            int var34;
            label82: {
               var34 = var38;
               var40 = 0.15F;
               var44 = 0.22F;
               if (var2 > 0L) {
                  if (var25) {
                     break label82;
                  }

                  short var52 = 1775;
                  long var55 = 2082890446794240727L ^ var2;
                  var40 = 0.15F + 0.22F * T(var28, var4, 7);
                  var44 = var27;
               }

               var40 *= var44;
               var44 = var34 != 0 ? 1.35F : 1.0F;
            }

            float var35;
            label76: {
               var35 = var40 * var44;
               var41 = 0.55F;
               if (var2 >= 1L) {
                  var45 = 0.85F;
                  if (var25) {
                     break label76;
                  }

                  var41 = 0.55F + 0.85F * var33;
               }

               var45 = var34 != 0 ? 0.35F : 0.0F;
            }

            float var36;
            label70: {
               label108: {
                  var36 = (var41 + var45 + this.j(var6, (byte)var8, var29)) * var30;
                  var10001 = var28;
                  if (var2 >= 1L) {
                     if (var25) {
                        break label70;
                     }

                     var10002 = var4;
                     if (var2 < 1L) {
                        break label108;
                     }

                     var10003 = 31009;
                     var10004 = 3254825425969466624L ^ var2;
                     float var57;
                     var10001 = (var57 = T(var28, var4, 8) - 0.5F) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
                  }

                  if (var10001 > 0) {
                     var10001 = this.w;
                     break label70;
                  }

                  var10001 = 25543;
                  var10002 = 882090031948060644L ^ var2;
               }

               var10001 = a(var10001, var10002);
            }

            int var37 = HaloISO885912.Inner_e.lerp(this.c, var10001, 0.35F);
            float var51 = var29 - this.r.a;
            float var54 = var35 * (0.75F + 0.45F * var33);
            float var56 = this.x * 0.55F * (0.7F + 0.6F * var33);
            float var10007 = this.L * 0.45F * var36;
            float var17 = var34 != 0 ? 0.25F + 0.75F * var33 : 0.3F * var33;
            int var18 = this.n;
            float var20 = 0.8F;
            float var21 = var10007;
            float var23 = var56;
            float var24 = var54;
            this.N(var31, var32, var51, var9, var24, var23, var36, var21, var20, var37, var18, var17);
         }

         var28++;
         var38 = ((var25) ? 1 : 0);
      } while ((var38 == 0));
   }

   private void L(long var1, float var3) {
      long var6x = 0L;
      long var4 = var1 ^ 59289886883289L;
      long var6 = var1 ^ 5081925522543L;
      long var8 = var1 ^ 123657198565039L;
      long var10 = var1 ^ 94299708405505L;
      float var12 = this.z.J;
      float var13 = this.z.u;
      float var14 = 0.12F * var13;
      float var10001 = var3 - 0.44F * var13;
      short var10003 = 14792;
      long var10004 = 4231573187112541127L ^ var1;
      this.X(var10001, var14, 64, (var5, _l_var6x) -> {
         long var7 = (var6 ^ 134470023084811L) >>> 8;
         int var9 = (int)((var6 ^ 134470023084811L) << 56 >>> 56);
         float var10x = 0.6F * (K(var5, var12 * 0.4F + 1.2F) + K(var5, var12 * 0.4F + 1.2F + (float) Math.PI)) + this.j(var7, (byte)var9, var5) + _l_var6x;
         this.c(0.07F * var13, this.x * 0.6F * (1.0F + 0.4F * var10x), 0.6F + 0.6F * var10x, this.L * 0.3F * (0.7F + var10x), 0.9F, 0.5F, this.c, this.n);
      }, var10);
      var10003 = 14792;
      var10004 = 4231573187112541127L ^ var1;
      this.X(var3, 0.0F, 64, (var4x, var5) -> {
         long _l_var6x = (var8 ^ 16100369373643L) >>> 8;
         int var8x = (int)((var8 ^ 16100369373643L) << 56 >>> 56);
         float var9 = this.j(_l_var6x, (byte)var8x, var4x) + var5;
         this.c(0.5F * var13, this.x * 0.5F, 1.0F, this.L * 0.12F * var9, 1.0F, 0.0F, HaloISO885912.Inner_e.lerp(this.B, this.c, 0.12F * var9), this.n);
      }, var10);
      var10001 = var3 + 0.44F * var13;
      var10003 = 22801;
      var10004 = 834973458470861592L ^ var1;
      this.X(
         var10001,
         var14,
         72,
         (var5, _l_var6x) -> {
            long var7 = (var4 ^ 82734073352893L) >>> 8;
            int var9 = (int)((var4 ^ 82734073352893L) << 56 >>> 56);
            float var10x = K(var5, var12 * 0.4F + 1.2F) + K(var5, var12 * 0.4F + 1.2F + (float) Math.PI) + this.j(var7, (byte)var9, var5) + _l_var6x;
            this.c(
               0.11F * var13 * (1.0F + 0.25F * var10x),
               this.x * 1.25F * (1.0F + 0.6F * var10x),
               0.9F + 0.8F * var10x,
               this.L * 0.8F * (0.75F + 1.1F * var10x),
               1.0F,
               0.6F + 0.3F * Math.min(var10x, 1.0F),
               HaloISO885912.Inner_e.lerp(this.c, a(9359, 9007787482486143834L ^ var4), 0.2F),
               this.n
            );
         },
         var10
      );
   }
   private void F(float var1, long var2) {
      long var4 = var2 ^ 125475211425055L;
      long var6 = var2 ^ 93634627144784L;
      long var8 = var2 ^ 115544377901858L;
      long var10 = var2 ^ 93611533494250L;
      float var13 = this.z.J;
      float var14 = this.z.u;
      int var15 = 0;
      boolean var12 = false;

      while (true) {
         float var16;
         float var23;
         int var24;
         if (var15 < 3) {
            var16 = 0.5F + 0.5F * (float)Math.sin((double)(var13 * 0.75F + (float)var15 * 2.09F));
            if (var2 > 1L) {
               var23 = 0.4F * var14 * var16;
               float var10001 = var13 * 0.6F + (float)var15 * 1.7F;
               if (!var12) {
                  float var18 = (0.18F * (float)Math.sin((double)var10001) - 0.12F) * var14;
                  float var19 = 0.08F * (float)Math.sin((double)(var13 * 0.5F + (float)var15 * 2.6F));
                  float var20 = (float)var15 * (float) (Math.PI * 2) / 3.0F + 0.1F;
                  float var21 = (float)(var15 + 1) * (float) (Math.PI * 2) / 3.0F - 0.1F;
                  float var22 = (var20 + var21) / 2.0F;
                  float var10002 = var1 + var23;
                  short var10007 = 16280;
                  long var10008 = 8027807124345193334L ^ var2;
                  this.K(
                     var10002,
                     var18,
                     var20,
                     var4,
                     var21,
                     22,
                     (var6x, var7) -> {
                        long var8x = (var8 ^ 63986572276401L) >>> 8;
                        int var10x = (int)((var8 ^ 63986572276401L) << 56 >>> 56);
                        float var11 = Math.min(var7, 1.0F - var7);
                        float var12x = 1.0F - smooth(0.0F, 0.12F, var11);
                        float var13x = this.j(var8x, (byte)var10x, var6x) + 0.35F * K(var6x, var22 + 0.6F * (float)Math.sin((double)(var13 * 0.4F)));
                        int var14x = HaloISO885912.Inner_e.lerp(this.c, HaloISO885912.Inner_e.lerp(this.k, a(25543, 882071012131773463L ^ var8), 0.3F), var12x);
                        this.c(
                           0.3F * var14 * (0.75F + 0.25F * smooth(0.0F, 0.06F, var11)),
                           this.x * (1.0F + 0.35F * var12x + 0.3F * var13x),
                           0.88F + 0.42F * var12x + 0.4F * var13x,
                           this.L * 0.55F * (0.8F + 0.7F * var12x + 0.6F * var13x),
                           1.0F,
                           0.35F + 0.3F * var12x,
                           var14x,
                           HaloISO885912.Inner_e.lerp(this.n, this.k, 0.6F * var12x)
                        );
                     },
                     (var2x, var3) -> var19 * (var3 - 0.5F) * 2.0F * var14
                  );
                  var15++;
                  if (!var12) {
                     continue;
                  }

                  if (var2 >= 1L) {
                     var15 = 0;
                  }

                  if (var15 >= 3) {
                     break;
                  }

                  var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
                  var23 = this.z(var10, var16 + this.r.a);
                  var24 = 0;
               } else {
                  var16 = 0.18F / var10001;
                  var23 = this.z(var10, var16 + this.r.a);
                  var24 = 0;
               }
            } else {
               var23 = 0.4F;
               var24 = 0;
            }
         } else {
            if (var2 >= 1L) {
               var15 = 0;
            }

            if (var15 >= 3) {
               break;
            }

            var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
            var23 = this.z(var10, var16 + this.r.a);
            var24 = 0;
         }

         while (true) {
            while (var24 >= 2) {
               if (var2 > 0L) {
                  var15++;
               }

               if (var12 || var15 >= 3) {
                  return;
               }

               var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
               var23 = this.z(var10, var16 + this.r.a);
               var24 = 0;
            }

            float var25 = h(var13 / 1.8F + (float)var24 * 0.5F + (float)var15 * 0.23F);
            if (var2 >= 0L) {
               float var26 = smooth(0.0F, 0.12F, var25) * (float)Math.pow((double)(1.0F - var25), 1.5) * var23;
               if (!var12) {
                  boolean var28;
                  label150: {
                     float var10000 = var26;
                     if (!var12) {
                        if (var2 >= 0L) {
                           if (var26 <= 0.01F) {
                              var28 = var12;
                              if (var2 <= 0L) {
                                 break label150;
                              }

                              if (!var12) {
                                 var24++;
                                 var28 = var12;
                                 break label150;
                              }

                              var10000 = (float)Math.sin((double)(var25 * 5.0F + (float)var15 + (float)(var24 * 2))) * 0.35F * var14;
                           } else {
                              var10000 = (float)Math.sin((double)(var25 * 5.0F + (float)var15 + (float)(var24 * 2))) * 0.35F * var14;
                           }
                        } else {
                           var10000 = var26 * 0.01F;
                        }
                     }

                     float var27 = var10000;
                     float var29 = var1 + 0.3F * var14 * var25;
                     float var30 = (0.2F + 1.5F * var25) * var14;
                     float var10003 = var16 + var27 / var1;
                     float var10005 = 0.13F * var14 * (1.0F - 0.6F * var25);
                     float var10006 = this.x * 0.35F;
                     float var31 = 0.95F * var26;
                     float var32 = this.L * 0.4F * var26;
                     short var10011 = 25543;
                     long var10012 = 882098595561561909L ^ var2;
                     this.N(var29, var30, var10003, var6, var10005, var10006, var31, var32, 0.7F, HaloISO885912.Inner_e.lerp(this.k, -2068, 0.35F), this.k, 0.15F * var26);
                     var24++;
                     var28 = var12;
                  }

                  if (var28) {
                     if (var2 > 0L) {
                        var15++;
                     }

                     if (var12 || var15 >= 3) {
                        return;
                     }

                     var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
                     var23 = this.z(var10, var16 + this.r.a);
                     var24 = 0;
                  }
               } else {
                  if (var12 || var15 >= 3) {
                     return;
                  }

                  var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
                  var23 = this.z(var10, var16 + this.r.a);
                  var24 = 0;
               }
            } else {
               if (var12 || var15 >= 3) {
                  return;
               }

               var16 = (float)var15 * (float) (Math.PI * 2) / 3.0F;
               var23 = this.z(var10, var16 + this.r.a);
               var24 = 0;
            }
         }
      }
   }

   private void X(float var1, float var2, int var3, HaloISO885912.v var4, long var5) {
      long var7 = (var5 ^ 36664067748615L) >>> 16;
      int var9 = (int)((var5 ^ 36664067748615L) << 48 >>> 48);
      float var11 = n(this.z.T);
      byte var10 = 0;
      float var10000 = var11;
      if (var10 == 0) {
         float var10001 = 0.999F;
         if (var5 >= 1L) {
            if (var11 >= 0.999F) {
               byte var23 = ((this.D.begin(0, true, 0.0F)) ? (byte)1 : (byte)0);
               if (var10 == 0) {
                  if (var23 == 0) {
                     return;
                  }

                  var23 = 0;
               }

               int var19 = var23;

               while (true) {
                  if (var19 < var3) {
                     float var20 = (float)var19 * (float) (Math.PI * 2) / (float)var3;
                     byte var24 = var10;
                     if (var5 >= 1L) {
                        this.d(var1, var2, var20);
                        var4.at(var20 - this.r.a, 0.0F);
                        if (var10 != 0) {
                           break;
                        }

                        this.v(var7, (char)var9);
                        var24 = var10;
                        var19++;
                     }

                     if (var24 == 0) {
                        continue;
                     }
                  }

                  if (var5 > 0L) {
                     this.D.end();
                  }
                  break;
               }

               return;
            }

            var10000 = (float) Math.PI;
            var10001 = var11;
         }

         var10000 *= var10001;
      }

      float var12 = var10000;
      int var13 = ((((((Math.max(2, Math.round((float)var3 * var11) + 1)))))));
      byte var21 = ((this.D.begin(0, false, 0.0F)) ? (byte)1 : (byte)0);
      if (var10 == 0) {
         if (var21 == 0) {
            return;
         }

         var21 = 0;
      }

      int var14 = var21;

      while (true) {
         if (var14 <= var13) {
            int var22 = var10;
            if (var5 >= 0L) {
               if (var10 != 0) {
                  break;
               }

               var22 = var14;
            }

            float var15 = (float)var22 / (float)var13;
            float var16 = (float) Math.PI - var12 + 2.0F * var12 * var15;
            float var17 = Math.min(var15, 1.0F - var15) * 2.0F * var12;
            float var18 = 1.4F * (float)Math.exp((double)(-var17 * var17 / 0.05F));
            this.d(var1, var2, var16);
            var4.at(var16 - this.r.a, var18);
            this.v(var7, (char)var9);
            var14++;
            if (var10 == 0) {
               continue;
            }
         }

         if (var5 > 0L) {
            this.D.end();
         }
         break;
      }
   }

   private void Y(float var1, float var2, float var3, float var4, int var5, char var6, HaloISO885912.m var7, int var8, int var9) {
      long var10 = (long)var6 << 48 | (long)var8 << 32 >>> 16 | (long)var9 << 48 >>> 48;
      long var12 = var10 ^ 28543567278680L;
      this.K(var1, var2, var3, var12, var4, var5, var7, null);
   }

   private void K(float var1, float var2, float var3, long var4, float var6, int var7, HaloISO885912.m var8, HaloISO885912.q var9) {
      boolean var25 = false;
      long var10 = (var4 ^ 47772579098606L) >>> 16;
      int var12 = (int)((var4 ^ 47772579098606L) << 48 >>> 48);
      long var13 = var4 ^ 43146626257653L;
      float var16 = this.r.a;
      boolean var15 = ((false));
      int var10000 = ((this.D.begin(0, false, 0.0F)) ? 1 : 0);
      if (!var15) {
         if (var10000 == 0) {
            return;
         }

         var10000 = 0;
      }

      byte var17 = (byte)var10000;
      int var18 = 0;

      while (true) {
         if (var18 <= var7) {
            float var19 = (float)var18 / (float)var7;
            if (var15) {
               break;
            }

            label79: {
               label89: {
                  float var20 = var3 + (var6 - var3) * var19;
                  float var21 = this.z(var13, var20 + var16);
                  float var23 = var21;
                  if (!var15) {
                     label90: {
                        float var27;
                        var10000 = (var27 = var21 - 0.02F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                        if (var4 > 1L) {
                           if (var10000 > 0) {
                              break label90;
                           }

                           var10000 = var17;
                        }

                        label73: {
                           label91: {
                              if (!var15) {
                                 if (var10000 == 0) {
                                    break label89;
                                 }

                                 this.D.end();
                                 var25 = var15;
                                 if (var4 < 0L) {
                                    break label73;
                                 }

                                 if (var15) {
                                    break label91;
                                 }

                                 var10000 = ((this.D.begin(0, false, 0.0F)) ? 1 : 0);
                              }

                              if (var10000 == 0) {
                                 return;
                              }

                              var17 = 0;
                           }

                           var25 = var15;
                        }

                        if (var4 < 1L) {
                           break label79;
                        }

                        if (!var25) {
                           break label89;
                        }
                     }

                     var23 = var2;
                  }

                  float var26;
                  label54: {
                     HaloISO885912.q var10001 = var9;
                     if (!var15) {
                        if (var9 == null) {
                           var26 = 0.0F;
                           break label54;
                        }

                        var10001 = var9;
                     }

                     var26 = var10001.at(var20, var19);
                  }

                  float var22 = var23 + var26;
                  this.d(var1, var22, var20 + var16);
                  var8.at(var20, var19);
                  this.g(var21);
                  this.v(var10, (char)var12);
                  var17 = 1;
               }

               var18++;
               var25 = var15;
            }

            if (!var25) {
               continue;
            }
         }

         if (var4 > 0L) {
            this.D.end();
         }
         break;
      }
   }

   private void N(float var1, float var2, float var3, long var4, float var6, float var7, float var8, float var9, float var10, int var11, int var12, float var13) {
      boolean var14 = false;
      if (var4 > 1L) {
         if (!this.D.begin(1, false, Math.clamp(var13, 0.0F, 1.0F))) {
            return;
         }

         this.d(var1, var2, var3 + this.r.a);
         this.E(var6, var7, var8, var9, var10, 0.75F, var11, var12);
         this.D.end();
      }
   }

   private void d(float var1, float var2, float var3) {
      float var4 = (float)Math.cos((double)var3);
      float var5 = (float)Math.sin((double)var3);
      float var6 = var1 * var4;
      float var7 = var1 * var5;
      HaloISO885912.s var8 = this.r;
      float var9 = var8.i;
      this.Y = var8.U + (var6 * var8.n + var2 * var8.w + var7 * var8.u) * var9;
      this.J = var8.c + (var6 * var8.J + var2 * var8.q + var7 * var8.F) * var9;
      this.W = var8.y + (var6 * var8.G + var2 * var8.h + var7 * var8.C) * var9;
   }

   private void c(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      this.j = var1;
      this.R = var2;
      this.E = var3;
      this.P = var4;
      this.H = var5;
      this.f = var6;
      this.O = var7;
      this.b = var8;
      this.p = 1.0F;
   }

   private void g(float var1) {
      this.E *= var1;
      this.P *= var1;
      this.j *= 0.4F + 0.6F * var1;
   }

   private void v(long var1, char var3) {
      long var4 = var1 << 16 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      if (!(this.p <= 0.0F)) {
         this.p = 0.0F;
         this.E(this.j, this.R, this.E, this.P, this.H, this.f, this.O, this.b);
      }
   }

   private void E(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = this.r.i;
      float var10 = this.G;
      this.D
         .point(this.Y, this.J, this.W, var1 * var9, var2 * var9, var3 * (1.0F + 0.2F * var10), var4, var5, Math.min(1.0F, var6 + 0.25F * var10), var7, var8);
   }

   private float z(long var1, float var3) {
      float var5 = n(this.z.T);
      boolean var4 = false;
      float var10000 = var5;
      if (!var4) {
         float var10001 = 0.999F;
         if (var1 > 1L) {
            if (var5 >= 0.999F) {
               return 1.0F;
            }

            var10000 = var3;
            var10001 = (float) Math.PI;
         }

         var10000 = Math.abs(wrap(var10000 - var10001));
      }

      float var6 = var10000;
      float var7 = (float) Math.PI * var5;
      return 1.0F - smooth(var7 - 0.05F, var7 + 0.2F, var6);
   }

   private float j(long var1, byte var3, float var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      float var8 = this.z.v;
      boolean var7 = false;
      float var10000 = var8;
      if (!var7) {
         float var10001 = 0.001F;
         if (var1 >= 0L) {
            if (var8 <= 0.001F) {
               return 0.0F;
            }

            var10000 = (1.0F - var8) * (float) Math.PI;
            var10001 = 1.15F;
         }

         var10000 *= var10001;
      }

      float var9 = var10000;
      float var10 = Math.abs(wrap(var4 + this.r.a - (float) Math.PI));
      float var11 = var10 - var9;
      return 1.6F * var8 * (float)Math.exp((double)(-var11 * var11 / 0.06F));
   }

   private static float K(float var0, float var1) {
      float var2 = wrap(var0 - var1);
      return (float)Math.exp((double)(-var2 * var2 / 0.09F));
   }

   private static float t(float var0, float var1) {
      return (float)Math.pow(0.5 + 0.5 * Math.cos((double)(var0 - var1 * 1.6F)), 5.0);
   }

   private static float n(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - (1.0F - var1) * (1.0F - var1) * (1.0F - var1);
   }

   static float wrap(float var0) {
      var0 = (var0 + (float) Math.PI) % (float) (Math.PI * 2);
      if (var0 < 0.0F) {
         var0 += (float) (Math.PI * 2);
      }

      return var0 - (float) Math.PI;
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float h(float var0) {
      return var0 - (float)Math.floor((double)var0);
   }

   private static float T(int var0, long var1, int var3) {
      short var10001 = 31680;
      long var10002 = 5544702169293455668L ^ var1;
      int var10000 = var0 * 668265261;
      short var13 = 15587;
      long var10003 = 3623592724181272084L ^ var1;
      int var4 = var10000 + var3 * 374761393;
      short var14 = 28815;
      var10003 = 4557997838263683700L ^ var1;
      var4 ^= var4 >>> 15;
      var10001 = 24711;
      var10002 = 7662612850668771947L ^ var1;
      var4 *= 739982445;
      short var16 = 19433;
      var10003 = 53751259174220059L ^ var1;
      var4 ^= var4 >>> 12;
      var10001 = 16418;
      var10002 = 1894863357600152259L ^ var1;
      var4 *= 695872825;
      short var18 = 26933;
      var10003 = 1452319012406858714L ^ var1;
      var4 ^= var4 >>> 15;
      var10001 = 21678;
      var10002 = 3059384193364602442L ^ var1;
      return (float)(var4 & 65535) / 65535.0F;
   }

   static {
      long var0 = 132056885195126L;
      long[] var6 = new long[25];
      int var3 = 0;
      String var4 = "Àgý\u001a\u008cwW¡â\u007f/Ðú\u008eHâ\u009aïæÛiÂiÛ\u0000hK¨P\u000f=I\u009d\u0099N2?s?\u0088\u009f\u0091kêGîÝ\u009e¶N\u0012öÞJ\u008b+éª¢\u0007\u0083à¯\u0094UÃï+=\u00ada8ª»\u0003\u009fr\u0090\u0090àHã5¥¯ ¿\u0017\u009c7ß\u0004\u0083\u0093ýà³N\u0003\u0016\u001c\u001fíôW\u0091\u00ad®\u0084/\u0003%\u0095aîÁoê\u0003Ç\u0082\u0080\u008aÁT~Ø'B\u0017\u0018Z/\u0014µ\u008fjhçå*^O6Ñêïd\b{\u00828\u0086\u0000£§\u007f´Yâèv\u0010\u00126Äß\u0084,\u001aÍ\u0095«Ì;Y¸\r{\u0088\u000b\u0007Ô\u0087";
      int var5 = "Àgý\u001a\u008cwW¡â\u007f/Ðú\u008eHâ\u009aïæÛiÂiÛ\u0000hK¨P\u000f=I\u009d\u0099N2?s?\u0088\u009f\u0091kêGîÝ\u009e¶N\u0012öÞJ\u008b+éª¢\u0007\u0083à¯\u0094UÃï+=\u00ada8ª»\u0003\u009fr\u0090\u0090àHã5¥¯ ¿\u0017\u009c7ß\u0004\u0083\u0093ýà³N\u0003\u0016\u001c\u001fíôW\u0091\u00ad®\u0084/\u0003%\u0095aîÁoê\u0003Ç\u0082\u0080\u008aÁT~Ø'B\u0017\u0018Z/\u0014µ\u008fjhçå*^O6Ñêïd\b{\u00828\u0086\u0000£§\u007f´Yâèv\u0010\u00126Äß\u0084,\u001aÍ\u0095«Ì;Y¸\r{\u0088\u000b\u0007Ô\u0087"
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
            long var19 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var19;
                  if (var2 >= var5) {
                     a = var6;
                     e = new Integer[25];
                     short var9 = 32422;
                     N = -19833;
                     short var10 = 30723;
                     T = -2068;
                     short var11 = 23109;
                     i = -15922666;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var19;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "¤jÇ\u0006ºÖ\u00948ÐN\u0093V\u001b¥ôZ";
                  var5 = "¤jÇ\u0006ºÖ\u00948ÐN\u0093V\u001b¥ôZ".length();
                  var2 = 0;
            }

            int var13 = var2;
            var2 += 8;
            var7 = var4.substring(var13, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30132;
      if (e[var3] == null) {
         e[var3] = (int)(a[var3] ^ var1);
      }

      return e[var3];
   }

   static final class Inner_c {
      int H = -4222985;
      float c = 0.7F;
      float u = 1.0F;
      float J;
      float T = 1.0F;
      float N;
      float v;
   }

   static final class Inner_e {
      private Inner_e() {
      }

      static int lerp(int var0, int var1, float var2) {
         var2 = Math.clamp(var2, 0.0F, 1.0F);
         int var3 = Math.round((float)(var0 >>> 24 & 0xFF) + (float)((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var2);
         int var4 = Math.round((float)(var0 >>> 16 & 0xFF) + (float)((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var2);
         int var5 = Math.round((float)(var0 >>> 8 & 0xFF) + (float)((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var2);
         int var6 = Math.round((float)(var0 & 0xFF) + (float)((var1 & 0xFF) - (var0 & 0xFF)) * var2);
         return var3 << 24 | var4 << 16 | var5 << 8 | var6;
      }

      static int hue(int var0, float var1) {
         float[] var2 = hsv(var0);
         return rgb(var0 >>> 24, (var2[0] + var1 % 1.0F + 1.0F) % 1.0F, var2[1], var2[2]);
      }

      static int saturate(int var0, float var1) {
         float[] var2 = hsv(var0);
         return rgb(var0 >>> 24, var2[0], Math.clamp(var2[1] + var1, 0.0F, 1.0F), var2[2]);
      }

      static float[] hsv(int var0) {
         float var1 = (float)(var0 >>> 16 & 0xFF) / 255.0F;
         float var2 = (float)(var0 >>> 8 & 0xFF) / 255.0F;
         float var3 = (float)(var0 & 0xFF) / 255.0F;
         float var4 = Math.max(var1, Math.max(var2, var3));
         float var5 = Math.min(var1, Math.min(var2, var3));
         float var6 = var4 - var5;
         float var7 = 0.0F;
         if (var6 > 1.0E-5F) {
            if (var4 == var1) {
               var7 = (var2 - var3) / var6 % 6.0F;
            } else if (var4 == var2) {
               var7 = (var3 - var1) / var6 + 2.0F;
            } else {
               var7 = (var1 - var2) / var6 + 4.0F;
            }

            var7 /= 6.0F;
            if (var7 < 0.0F) {
               var7++;
            }
         }

         return new float[]{var7, var4 <= 0.0F ? 0.0F : var6 / var4, var4};
      }

      static int rgb(int var0, float var1, float var2, float var3) {
         float var4 = var3 * var2;
         float var5 = var1 * 6.0F;
         float var6 = var4 * (1.0F - Math.abs(var5 % 2.0F - 1.0F));
         float var7;
         float var8;
         float var9;
         if (var5 < 1.0F) {
            var7 = var4;
            var8 = var6;
            var9 = 0.0F;
         } else if (var5 < 2.0F) {
            var7 = var6;
            var8 = var4;
            var9 = 0.0F;
         } else if (var5 < 3.0F) {
            var7 = 0.0F;
            var8 = var4;
            var9 = var6;
         } else if (var5 < 4.0F) {
            var7 = 0.0F;
            var8 = var6;
            var9 = var4;
         } else if (var5 < 5.0F) {
            var7 = var6;
            var8 = 0.0F;
            var9 = var4;
         } else {
            var7 = var4;
            var8 = 0.0F;
            var9 = var6;
         }

         float var10 = var3 - var4;
         return (var0 & 0xFF) << 24
            | Math.round((var7 + var10) * 255.0F) << 16
            | Math.round((var8 + var10) * 255.0F) << 8
            | Math.round((var9 + var10) * 255.0F);
      }
   }

   private interface m {
      void at(float var1, float var2);
   }

   private interface q {
      float at(float var1, float var2);
   }

   static final class s {
      float U;
      float c;
      float y;
      float n = 1.0F;
      float J;
      float G;
      float u;
      float F;
      float C = 1.0F;
      float w;
      float q = 1.0F;
      float h;
      float i = 1.0F;
      float a;

      void basis(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.n = var1;
         this.J = var2;
         this.G = var3;
         this.w = var4;
         this.q = var5;
         this.h = var6;
         this.u = var7;
         this.F = var8;
         this.C = var9;
      }
   }

   private interface v {
      void at(float var1, float var2);
   }
}
