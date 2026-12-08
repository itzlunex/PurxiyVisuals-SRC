package dev.purxiy.features.sky;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.util.Arrays;

public final class SkyISO88591 {
   private static final float l = 0.02F;
   private final float[] U = new float[3];
   private final float[] d = new float[3];
   private SkyISO88591.x g;
   private float o;
   private float Y;
   private float k;
   private float O;
   private boolean h;
   private float E;
   private float V;
   private float D;
   private float v;
   private float i;
   private float n;
   private int y;
   private final int[] t = new int[64];
   private final int[] j = new int[64];
   public static int T;
   private static final long[] a;
   private static final Integer[] b;

   public void follow(SkyModule var1, SkyMode var2, float var3) {
      long var4 = 78693680667225L;
      long var6 = var4 ^ 89202132890298L;
      SkyModule.Colours var8 = var1.Y.get(var2.ordinal());
      SkyISO88591.x var9 = var2 == SkyMode.X ? dev.purxiy.features.sky.SkyHelper_N.byName(var1.D.get()).J : var2.j;
      this.Y(var9, !var8.original(), var6, var8.colour(), var3);
   }

   public void followPicture(SkyModule var1, SkyMode var2, float var3) {
      long var4 = 106171553735253L;
      long var6 = var4 ^ 130005643201206L;
      SkyModule.Colours var8 = var1.Y.get(var2.ordinal());
      this.Y(var2 == SkyMode.X ? dev.purxiy.features.sky.SkyHelper_N.M.J : var2.j, !var8.original(), var6, var8.colour(), var3);
   }

   private void Y(SkyISO88591.x var1, boolean var2, long var3, int var5, float var6) {
      SkyISO88591 var17 = null;
      SkyISO88591 var21 = null;
      float[] var27 = null;
      SkyISO88591 var22 = null;
      float var26 = 0.0F;
      long var7 = var3 ^ 100455976830637L;
      boolean var9 = false;
      boolean var10 = false;
      if (true) {
         label190: {
            if (var1 == null) {
               var1 = dev.purxiy.features.sky.SkyHelper_N.M != null ? dev.purxiy.features.sky.SkyHelper_N.M.J : null;
               if (var1 == null) {
                  return;
               }
            }
            SkyISO88591.x var10000 = var1;
            if (var3 >= 0L) {
               if (var1 == this.g) {
                  break label190;
               }

               this.g = var1;
               var10000 = var1;
            }

            H(var10000.N, var7, this.U);
            var10 = true;
         }

         H(var5, var7, this.d);
      }

      float var11;
      float var12;
      float var13;
      float var14;
      int var19;
      label184: {
         label183: {
            byte var28;
            label195: {
               label181: {
                  label180: {
                     label179: {
                        label178: {
                           label177: {
                              byte var32;
                              label196: {
                                 label175: {
                                    label209: {
                                       var11 = this.o;
                                       int var16 = 0;
                                       var12 = this.Y;
                                       var13 = this.k;
                                       var14 = this.O;
                                       if (var3 > 1L) {
                                          if (false) {
                                             break label175;
                                          }

                                          var17 = this;
                                          if (var3 <= 0L) {
                                             break label209;
                                          }

                                          var16 = ((this.h) ? 1 : 0);
                                       }

                                       label166:
                                       if ((var16) != 0) {
                                          float var35;
                                          var16 = (var35 = var6 - 1.0F) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
                                          if (var3 > 0L) {
                                             if (var16 >= 0) {
                                                break label166;
                                             }

                                             var16 = ((var2) ? 1 : 0);
                                          }

                                          if (var16 == 0) {
                                             break label177;
                                          }

                                          float var36;
                                          var19 = (var36 = this.O - 0.001F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
                                          var28 = ((false) ? (byte)1 : (byte)0);
                                          if (var3 <= 1L) {
                                             break label181;
                                          }

                                          if (false) {
                                             break label179;
                                          }

                                          if (var19 > 0) {
                                             break label177;
                                          }
                                       }

                                       var21 = this;
                                       var27 = this.d;
                                       var32 = 0;
                                       if (var3 <= 1L) {
                                          break label196;
                                       }

                                       this.o = this.d[0];
                                       var17 = this;
                                    }

                                    var17.Y = this.d[1];
                                 }

                                 if (!(this.d[1] >= 0.02F)) {
                                    var22 = this;
                                    var28 = 0;
                                    if (var3 <= 1L) {
                                       break label195;
                                    }

                                    if (false) {
                                       break label180;
                                    }

                                    if (this.h) {
                                       break label178;
                                    }
                                 }

                                 var21 = this;
                                 var27 = this.d;
                                 var32 = 2;
                              }

                              var21.k = var27[var32];
                              break label178;
                           }

                           var19 = ((var2) ? 1 : 0);
                           break label179;
                        }

                        var22 = this;
                        break label180;
                     }

                     var28 = ((false) ? (byte)1 : (byte)0);
                     break label181;
                  }

                  var28 = 1;
                  break label195;
               }

               if ((var28) != 0) {
                  break label184;
               }

               if (var19 != 0) {
                  this.o = this.o + (this.d[0] - this.o) * var6;
                  this.Y = this.Y + (this.d[1] - this.Y) * var6;
                  float[] var20 = this.d;
                  var28 = 0;
                  if (var3 >= 0L) {
                     if (true) {
                        if (this.d[1] >= 0.02F) {
                           label125: {
                              float var25 = var12;
                              float var10002 = 0.02F;
                              if (var3 > 1L) {
                                 if (var12 < 0.02F) {
                                    var26 = this.d[2];
                                    break label125;
                                 }

                                 var25 = this.k;
                                 var10002 = Z(this.d[2] - this.k) * var6;
                              }

                              var26 = A(var25 + var10002);
                           }

                           this.k = var26;
                        }

                        var20 = this.d;
                     }

                     var28 = 0;
                  }

                  if (Math.abs(var20[var28] - this.o) < 1.0E-4F && Math.abs(this.d[1] - this.Y) < 1.0E-4F && Math.abs(Z(this.d[2] - this.k)) < 0.05F) {
                     this.o = this.d[0];
                     this.Y = this.d[1];
                     if (this.d[1] >= 0.02F) {
                        this.k = this.d[2];
                     }
                  }
               }
               break label183;
            }

            var22.h = (((var28) != 0));
         }

         var19 = ((var2) ? 1 : 0);
      }

      float var30;
      label112: {
         float var15;
         label203: {
            var15 = var19 != 0 ? 1.0F : 0.0F;
            var30 = var6;
            float var33 = 1.0F;
            if (var3 >= 0L) {
               if (var6 >= 1.0F) {
                  break label203;
               }

               var30 = var15;
               var33 = this.O;
            }

            if (var3 >= 0L) {
               if (Math.abs(var30 - var33) < 1.0E-4F) {
                  break label203;
               }

               var30 = this.O;
               var33 = (var15 - this.O) * var6;
            }

            var30 += var33;
            break label112;
         }

         var30 = var15;
      }

      this.O = var30;
      label99:
      if (!var10 && var11 == this.o) {
         float var23 = var12;
         SkyISO88591 var31 = this;
         boolean var34 = false;
         if (var3 > 1L) {
            if (true) {
               if (var12 != this.Y) {
                  break label99;
               }

               var23 = var13;
               var31 = this;
            }

            var34 = false;
         }

         if (!var34) {
            if (var23 != var31.k) {
               break label99;
            }

            var23 = var14;
            var31 = this;
         }

         if (var23 == var31.O) {
            return;
         }
      }

      this.z();
   }

   private void z() {
      SkyISO88591.x var1 = this.g;
      if (var1 == null) {
         return;
      }
      this.E = Z(this.k - this.U[2]);
      float var2 = this.Y / Math.max(this.U[1], 0.02F);
      this.V = Math.min(Math.max(var2, var1.F * U(0.03F, 0.08F, this.Y)), var1.D);
      this.D = Math.clamp(this.o - this.U[0], -var1.l, var1.y);
      this.v = 1.0F - (1.0F - var1.v) * U(15.0F, 75.0F, Math.abs(this.E));
      this.i = this.Y * var1.c;
      this.n = c(this.k);
      this.y++;
      Arrays.fill(this.t, 0);
   }

   public boolean original() {
      return this.O <= 0.0F;
   }

   public int generation() {
      return this.y;
   }

   void write(Std140Builder var1) {
      var1.putVec4((float)Math.toRadians((double)this.E), this.V, this.D, this.v).putVec4(this.i, this.O, (float)Math.toRadians((double)this.U[2]), this.n);
   }

   public int carry(int var1) {
      long var2 = 110096432404162L;
      long var4 = var2 ^ 109578555826568L;
      if (this.O <= 0.0F) {
         return var1;
      } else {
         int var6 = var1 & 16777215;
         int var7 = var6 * -1640531535 >>> 26;
         if (this.t[var7] == (var6 | 16777216)) {
            return var1 & 0xFF000000 | this.j[var7];
         } else {
            int var8 = this.J(var6, var4);
            this.j[var7] = var8;
            this.t[var7] = var6 | 16777216;
            return var1 & 0xFF000000 | var8;
         }
      }
   }

   private int J(int var1, long var2) {
      int var50 = 0;
      long var4;
      boolean var8;
      double[] var9;
      double var10;
      double var12;
      double var10000;
      var4 = var2 ^ 35295140681725L;
      long var6 = var2 ^ 56200252861327L;
      var9 = m(var6, var1);
      var10 = Math.hypot(var9[1], var9[2]);
      var12 = Math.toRadians((double)this.U[2]);
      var8 = false;
      var10000 = var10;
      label65:
      if (!var8) {
         double var10001 = 1.0E-5;
         if (var2 > 0L) {
            if (!(var10 > 1.0E-5)) {
               var10000 = var12;
               break label65;
            }

            var10000 = var9[2];
            var10001 = var9[1];
         }

         var10000 = Math.atan2(var10000, var10001);
      }

      double var14 = var10000;
      double var16 = (double)U(0.02F, 0.08F, (float)var10);
      double var18 = Math.min((double)this.V, 1.15);
      double var20 = var18 + ((double)this.V - var18) * var16;
      double var22 = l(var14 - var12) * (double)this.v;
      var10000 = var22;
      if (!var8) {
         double var51 = 0.0;
         if (var2 >= 0L) {
            if (var22 > 0.0) {
               var22 *= 1.0 - 0.75 * (double)this.n;
            }

            var10000 = var12;
            var51 = Math.toRadians((double)this.E);
         }

         var10000 += var51;
      }

      double var32;
      double var34;
      double var24 = var10000;
      double var26 = (double)U(0.12F, 0.6F, (float)var9[0]) * (1.0 - 0.55 * (double)U(0.8F, 1.0F, (float)var9[0]));
      double var28 = Math.cos(var24 + var22) * var10 * var20 + Math.cos(var24) * (double)this.i * var26;
      double var30 = Math.sin(var24 + var22) * var10 * var20 + Math.sin(var24) * (double)this.i * var26;
      var32 = Math.clamp(var9[0] + (double)(this.D * U(0.25F, 0.5F, (float)var9[0])), 0.0, 1.0);
      var34 = Math.hypot(var28, var30);
      var10000 = var34;
      label57:
      if (!var8) {
         double var52 = 1.0E-5;
         if (var2 > 1L) {
            if (!(var34 > 1.0E-5)) {
               var10000 = var24;
               break label57;
            }

            var10000 = var30;
            var52 = var28;
         }

         var10000 = Math.atan2(var10000, var52);
      }

      double var36 = var10000;
      var36 -= Math.toRadians(30.0) * (double)c((float)Math.toDegrees(var36)) * (1.0 - (double)U(0.55F, 0.85F, (float)var32));
      int var38 = N(var32, var4, var34, var36);
      float var57;
      int var46 = (var57 = this.O - 1.0F) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
      if (!var8) {
         if (var46 >= 0) {
            return var38;
         }

         var46 = 0;
      }

      int var39 = var46;
      short var47 = 23439;
      long var53 = 492671116819967881L ^ var2;
      byte var40 = 16;

      while (true) {
         if (var40 >= 0) {
            int var48 = var1 >> var40;
            short var54 = 10655;
            long var10002 = 1312086124983180696L ^ var2;
            float var41 = (float)(var48 & 0xFF);
            int var49 = var38 >> var40;
            short var55 = 952;
            var10002 = 7197292508499277754L ^ var2;
            var50 = var49 & 0xFF;
            if (var8) {
               break;
            }

            float var42 = (float)var50;
            var39 |= Math.round(var41 + (var42 - var41) * this.O) << var40;
            var40 -= 8;
            if (!var8) {
               continue;
            }
         }

         var50 = var39;
         break;
      }

      // hoisted var50
      return var50;
   }

   private static void H(int var0, long var1, float[] var3) {
      double var10;
      float[] var10000;
      byte var10001;
      label18: {
         long var4 = var1 ^ 133566017106571L;
         double[] var7 = m(var4, var0);
         double var8 = Math.toDegrees(Math.atan2(var7[2], var7[1]));
         var3[0] = (float)var7[0];
         boolean var6 = false;
         var10000 = var3;
         var10001 = 1;
         var10 = var7[1];
         double var10003 = var7[2];
         if (!var6) {
            var10 = Math.hypot(var10, var10003);
            if (var1 > 1L) {
               var3[1] = (float)var10;
               var10000 = var3;
               var10001 = 2;
               if (!(var8 < 0.0)) {
                  var10 = var8;
                  break label18;
               }

               var10 = var8;
            }

            var10003 = 360.0;
         }

         var10 += var10003;
      }

      var10000[var10001] = (float)var10;
   }

   private static double[] m(long var0, int var2) {
      long var3 = var0 ^ 45264649128368L;
      short var10001 = 10728;
      long var10002 = 8554702379570296422L ^ var0;
      int var10000 = var2 >> 16;
      var10001 = 952;
      var10002 = 7197271699987258421L ^ var0;
      double var5 = j(var10000 & 0xFF, var3);
      var10001 = 5115;
      var10002 = 5412731374182288503L ^ var0;
      var10000 = var2 >> 8;
      var10001 = 952;
      var10002 = 7197271699987258421L ^ var0;
      double var7 = j(var10000 & 0xFF, var3);
      var10001 = 952;
      var10002 = 7197271699987258421L ^ var0;
      double var9 = j(var2 & 0xFF, var3);
      double var11 = Math.cbrt(0.4122214708 * var5 + 0.5363325363 * var7 + 0.0514459929 * var9);
      double var13 = Math.cbrt(0.2119034982 * var5 + 0.6806995451 * var7 + 0.1073969566 * var9);
      double var15 = Math.cbrt(0.0883024619 * var5 + 0.2817188376 * var7 + 0.6299787005 * var9);
      return new double[]{
         0.2104542553 * var11 + 0.793617785 * var13 - 0.0040720468 * var15,
         1.9779984951 * var11 - 2.428592205 * var13 + 0.4505937099 * var15,
         0.0259040371 * var11 + 0.7827717662 * var13 - 0.808675766 * var15
      };
   }
   private static int N(double var0, long var2, double var4, double var6) {
      long var8 = var2 ^ 135101511837854L;
      long var10 = var2 ^ 54521066410001L;
      double var20 = Math.cos(var6);
      double var22 = Math.sin(var6);
      boolean var19 = false;
      double[] var24 = new double[3];
      double var10000 = var0;
      if (!var19) {
         double var10001 = var4 * var20;
         double var10002 = var4 * var22;
         double[] var12 = var24;
         double var13 = var10002;
         double var15 = var10001;
         if (!i(var8, var0, var15, var13, var24)) {
            double var25 = 0.0;
            double var27 = var4;
            int var29 = 0;

            label83: {
               double var10003;
               label82:
               while (true) {
                  short var37 = 10728;
                  long var41 = 8554723254549400084L ^ var2;
                  if (var29 < 16) {
                     var10000 = var25 + var27;
                     var10001 = 0.5;
                  } else {
                     var10000 = var0;
                     var10001 = var25 * var20;
                     if (var2 >= 0L) {
                        var10002 = var25;
                        var10003 = var22;
                        break;
                     }
                  }

                  do {
                     double var30 = var10000 * var10001;
                     var10000 = var0;
                     if (!var19) {
                        var10001 = var30;
                        if (var2 < 0L) {
                           break label83;
                        }

                        var10001 = var30 * var20;
                        var10002 = var30;
                        var10003 = var22;
                        if (var19) {
                           break label82;
                        }

                        var10002 = var30 * var22;
                        var12 = var24;
                        var13 = var10002;
                        var15 = var10001;
                        if (var2 > 1L) {
                           if (i(var8, var0, var15, var13, var24)) {
                              var25 = var30;
                              if (var2 > 1L) {
                                 if (var19) {
                                    var27 = var30;
                                    var29++;
                                 } else {
                                    var29++;
                                 }
                              }

                              if (!var19) {
                                 continue label82;
                              }
                           } else {
                              var27 = var30;
                              var29++;
                              if (!var19) {
                                 continue label82;
                              }
                           }
                        } else {
                           var25 = var0;
                           if (var2 > 1L) {
                              if (var19) {
                                 var27 = var30;
                                 var29++;
                              } else {
                                 var29++;
                              }
                           }

                           if (!var19) {
                              continue label82;
                           }
                        }
                     } else {
                        var27 = var0;
                        var29++;
                        if (!var19) {
                           continue label82;
                        }
                     }

                     var10000 = var0;
                     var10001 = var25 * var20;
                  } while (var2 < 0L);

                  var10002 = var25;
                  var10003 = var22;
                  break;
               }

               var10002 *= var10003;
               var12 = var24;
               var13 = var10002;
            }

            var15 = var10001;
            double var17 = var10000;
            i(var8, var17, var15, var13, var12);
         }

         var10000 = var24[0];
      }

      int var35 = H(var10, var10000);
      int var39 = 10728;
      long var45 = 8554723254549400084L ^ var2;
      int var36 = var35 << 16;
      var39 = H(var10, var24[1]);
      short var46 = 11272;
      long var47 = 2221053586486644725L ^ var2;
      return var36 | var39 << 8 | H(var10, var24[2]);
   }

   private static boolean i(long var0, double var2, double var4, double var6, double[] var8) {
      double[] var21 = null;
      int var25 = 0;
      double var10 = var2 + 0.3963377774 * var4 + 0.2158037573 * var6;
      double var12 = var2 - 0.1055613458 * var4 - 0.0638541728 * var6;
      double var14 = var2 - 0.0894841775 * var4 - 1.291485548 * var6;
      var10 = var10 * var10 * var10;
      boolean var9 = false;
      var12 = var12 * var12 * var12;
      var14 = var14 * var14 * var14;
      var8[0] = 4.0767416621 * var10 - 3.3077115913 * var12 + 0.2309699292 * var14;
      var8[1] = -1.2684380046 * var10 + 2.6097574011 * var12 - 0.3413193965 * var14;
      var8[2] = -0.0041960863 * var10 - 0.7034186147 * var12 + 1.707614701 * var14;
      double var16 = 1.0E-4;
      double var10000 = var8[0];
      double var10001 = var16;
      boolean var10002 = var9;
      if (var0 > 1L) {
         if (!var9) {
            var10001 = -var16;
            if (var0 > 0L) {
               if (!(var10000 >= var10001)) {
                  return false;
               }

               var10000 = var8[0];
               var10001 = 1.0;
            }

            var10001 += var16;
         }

         var10002 = var9;
      }

      label67: {
         if (!var10002) {
            if (!(var10000 <= var10001)) {
               return false;
            }

            var21 = var8;
            var25 = 1;
            if (var9) {
               break label67;
            }

            var10000 = var8[1];
            var10001 = -var16;
         }

         if (!(var10000 >= var10001)) {
            return false;
         }

         var21 = var8;
         var25 = 1;
      }

      label69: {
         var10000 = var21[var25];
         var10001 = 1.0 + var16;
         if (!var9) {
            if (!(var10000 <= var10001)) {
               return false;
            }

            var10000 = var8[2];
            var10001 = var16;
            if (var9) {
               break label69;
            }

            var10001 = -var16;
         }

         if (!(var10000 >= var10001)) {
            return false;
         }

         var10000 = var8[2];
         var10001 = 1.0 + var16;
      }

      double var28;
      int var23 = (var28 = var10000 - var10001) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var9) {
         return var23 != 0;
      } else {
         return (var23 <= 0 );
      }
   }

   private static double j(int var0, long var1) {
      double var4 = (double)var0 / 255.0;
      boolean var3 = false;
      double var10000 = var4;
      if (!var3) {
         double var10001 = 0.04045;
         if (var1 >= 1L) {
            if (var4 <= 0.04045) {
               return var4 / 12.92;
            }

            var10000 = var4 + 0.055;
            var10001 = 1.055;
         }

         var10000 /= var10001;
      }

      return Math.pow(var10000, 2.4);
   }

   private static int H(long var0, double var2) {
      double var8;
      label18: {
         double var5 = Math.clamp(var2, 0.0, 1.0);
         boolean var4 = false;
         var8 = var5;
         if (!var4) {
            double var10001 = 0.0031308;
            if (var0 >= 1L) {
               if (var5 <= 0.0031308) {
                  var8 = 12.92 * var5;
                  break label18;
               }

               var8 = 1.055;
               var10001 = Math.pow(var5, 0.4166666666666667);
            }

            var8 *= var10001;
         }

         var8 -= 0.055;
      }

      double var7 = var8;
      return (int)Math.round(Math.clamp(var7, 0.0, 1.0) * 255.0);
   }

   private static float c(float var0) {
      float var1 = A(var0);
      return U(50.0F, 80.0F, var1) * (1.0F - U(105.0F, 125.0F, var1));
   }

   private static float Z(float var0) {
      return (var0 % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   private static float A(float var0) {
      return (var0 % 360.0F + 360.0F) % 360.0F;
   }

   private static double l(double var0) {
      return var0 - (Math.PI * 2) * Math.floor((var0 + Math.PI) / (Math.PI * 2));
   }

   private static float U(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      long var0 = 36728599587490L;
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "\u0096\u0095\u0006\u000b6×ê\u00ad<ýZ[\u0085Þú\u0018¡\u001cWi\u008c\u008cEè\u0097 \u001fD\u000e\u0018@\u0011";
      int var5 = "\u0096\u0095\u0006\u000b6×ê\u00ad<ýZ[\u0085Þú\u0018¡\u001cWi\u008c\u008cEè\u0097 \u001fD\u000e\u0018@\u0011".length();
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[6];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "}Ü\u00887Z\\2qÀ`g}e-@\u008f";
                  var5 = "}Ü\u00887Z\\2qÀ`g}e-@\u008f".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   public static record x(int N, float v, float F, float D, float c, float l, float y) {
      public int key() {
         return this.N;
      }

      public float spread() {
         return this.v;
      }

      public float floor() {
         return this.F;
      }

      public float cap() {
         return this.D;
      }

      public float greys() {
         return this.c;
      }

      public float darker() {
         return this.l;
      }

      public float lighter() {
         return this.y;
      }
   }
}
