package dev.purxiy.features.knife;

import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3f;

public final class KnifeISO88591 {
   public static final String[] B;
   public static final String[] k;
   public static final String[] C;
   static final float[][] N;
   static final float[][] g;
   private static final KnifeModels.Model[][] L;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private KnifeISO88591() {
   }

   public static int index(String var0) {
      for (int var1 = 0; var1 < B.length; var1++) {
         if (B[var1].equals(var0)) {
            return var1;
         }
      }

      return -1;
   }

   public static KnifeModels.Model get(int var0, String var1) {
      long var2 = 36650729957768L;
      long var4 = var2 ^ 58605944664369L;

      byte var6 = var1.equals(a(1774032450 - 31663, 1774032450 - 21162, (int)var2)) ? (byte)1
         : var1.equals(a(1774032450 - 31662, -1774032450 - -15866, (int)var2)) ? (byte)2
         : var1.equals(a(1774032450 - 31657, 1774032450 - 30353, (int)var2)) ? (byte)3 : (byte)0;
      if (L[var0][var6] == null) {
         L[var0][var6] = new KnifeModels.Model(n(var0, var4, var6), null, null);
      }

      return L[var0][var6];
   }

   static KnifeISO88591.l palette(int var0) {
      return switch (var0) {
         case 1 -> new KnifeISO88591.l(-13946820, -6641476, -3549980, -12959924, -15395300, -12894390, -7365712);
         case 2 -> new KnifeISO88591.l(-9152316, -2768641, -989441, -10795104, -14016696, -3558158, -4222985);
         case 3 -> new KnifeISO88591.l(-3562929, -3902, -1820, -1919138, -14870766, -1453414, -798852);
         default -> new KnifeISO88591.l(-6773066, -1642762, -262657, -9608878, -15263714, -1449262, -3892646);
      };
   }

   private static KnifeHelper_V n(int var0, long var1, int var3) {
      long var6;
      KnifeISO88591.l var11;
      KnifeHelper_V.b var12;
      label32: {
         boolean var10000;
         label36: {
            long var8;
            boolean var10;
            label37: {
               long var4 = var1 ^ 126590093342154L;
               var6 = var1 ^ 107180688322782L;
               var8 = var1 ^ 107240068699170L;
               var11 = palette(var3);
               var10 = false;
               var12 = new KnifeHelper_V.b();
               if (!var10) {
                  switch (var0) {
                     case 0:
                        R(var4, var12, var11);
                        break;
                     case 1:
                        break label37;
                     default:
                        break label32;
                  }
               }

               var10000 = var10;
               if (var1 <= 1L) {
                  break label36;
               }

               if (!var10) {
                  return var12.build();
               }
            }

            if (var1 <= 0L) {
               return var12.build();
            }

            k(var12, var8, var11);
            var10000 = var10;
         }

         if (!var10000) {
            return var12.build();
         }
      }

      F(var12, var11, var6);
      return var12.build();
   }

   private static void R(long var0, KnifeHelper_V.b var2, KnifeISO88591.l var3) {
      byte var30 = 0;
      long var10001 = var0 ^ 11155317222676L;
      int var4 = (int)((var0 ^ 11155317222676L) >>> 56);
      int var5 = (int)((var0 ^ 11155317222676L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      long var7 = var0 ^ 54832183669508L;
      long var9 = var0 ^ 50333643552806L;
      long var11 = var0 ^ 82332011611073L;
      long var13 = var0 ^ 51441306390653L;
      float var16 = 0.012F;
      float var17 = 0.735F;
      int var18 = a(28176, 4799800627275004985L ^ var0);
      ArrayList var19 = new ArrayList();
      byte var15 = 0;
      int var20 = 0;

      while (true) {
         if (var20 <= var18) {
            float var21 = (float)var20 / (float)var18;
            int var10000 = var15;
            float var22 = var16 + var17 * var21;
            float var23 = -0.04F * (float)Math.pow((double)var21, 1.7);
            float var24 = 0.0315F - 0.0075F * var21;
            float var25 = var23 + var24 * 0.52F;
            float var26 = var23 - var24 * 0.48F;
            float var27 = 0.072F;
            float var28 = (var22 - (var16 + var17 - var27)) / var27;
            if (var0 >= 1L) {
               if (var15 != 0) {
                  break;
               }

               var10000 = var15;
            }

            label53: {
               label65: {
                  if (var0 >= 0L) {
                     if (var10000 != 0) {
                        break label65;
                     }

                     float var32;
                     var10000 = (var32 = var28 - 0.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                  }

                  label45:
                  if (var0 >= 0L) {
                     if (var10000 > 0) {
                        float var29 = (float)Math.sqrt((double)Math.max(0.0F, 1.0F - var28 * var28));
                        var30 = var15;
                        if (var0 <= 1L) {
                           break label53;
                        }

                        if (var15 != 0) {
                           break label65;
                        }

                        var25 = var26 + (var25 - var26) * (0.08F + 0.92F * var29 * var29) * (1.0F - var28 * 0.15F);
                        if (var0 < 1L) {
                           break label45;
                        }

                        if (var20 == var18) {
                           var25 = var26 + 6.0E-4F;
                        }
                     }

                     var19.add(new float[]{var22, var26, var25});
                  }

                  var20++;
               }

               var30 = var15;
            }

            if (var30 == 0) {
               continue;
            }
         }

         i(var11, var2, var19, var3);
         var2.material(0.75F);
         var2.box(-0.003F, 0.026F, 0.0F, 0.036F, 0.028F, 0.0135F, var3.U);
         long var33;
         int var31 = (var33 = var0 - 0L) == 0L ? 0 : (var33 < 0L ? -1 : 1);
         var2.box(-0.003F, 0.026F, 0.0F, 0.032F, 0.03F, 0.0105F, KnifeHelper_V.tint(var3.U, 1.08F));
         var2.material(0.55F);
         var2.box(0.0F, 0.0105F, 0.0F, 0.05F, 0.003F, 0.034F, var3.C);
         k(var2, 0.0045F, 0.0075F, var13, var3);
         var2.box(0.0F, -0.0015F, 0.0F, 0.048F, 0.003F, 0.032F, var3.C);
         var2.material(0.6F);
         p(var2, var7, -0.014F, -0.003F, 0.0205F, 0.0158F, var3.C, a(20762, 2483223011802268479L ^ var0));
         if (var31 >= 0) {
            M(var2, -0.288F, -0.014F, var9, 0.0185F, 0.0145F, var3);
            var2.material(0.6F);
            p(var2, var7, -0.302F, -0.288F, 0.019F, 0.015F, var3.C, a(20762, 2483223011802268479L ^ var0));
            m(var2, -0.302F, 0.019F, (byte)var4, var5, 0.015F, var3.C, var6);
         }
         break;
      }
   }
   private static void i(long var0, KnifeHelper_V.b var2, List var3, KnifeISO88591.l var4) {
      int var32 = 0;
      int var6 = var3.size();
      Vector3f[][] var7 = new Vector3f[var6][];
      byte var5 = 0;
      Vector3f[][] var8 = new Vector3f[var6][];
      int[][] var9 = new int[var6][];
      int var10 = 0;

      label163: {
         int var27;
         label162:
         while (true) {
            if (var10 < var6) {
               Object var10000 = var3.get(var10);

               label157:
               while (true) {
                  float[] var11 = (float[])var10000;
                  float var12 = var11[0];
                  long var10001 = 47757175973844502L ^ var0;
                  float var13 = var11[1];
                  float var14 = var11[2];
                  float var15 = var14 - var13;
                  float var16 = (float)var10 / (float)(var6 - 1);
                  float var17 = 0.0042F * (1.0F - 0.55F * var16);
                  float var18 = var13 + var15 * 0.3F;
                  float var19 = 0.36F + 0.07F * (float)Math.sin((double)(var12 * 52.0F)) + 0.035F * (float)Math.sin((double)(var12 * 131.0F + 1.3F));
                  float var20 = var14 - var15 * var19;
                  float var21 = var20 + var15 * 0.035F;
                  var27 = a(18403, var10001);
                  if (var5 != 0) {
                     break label162;
                  }

                  float[] var28 = new float[var27];
                  var28[0] = var13;
                  var28[1] = var13 + var15 * 0.06F;
                  var28[2] = var18;
                  var28[3] = var20;
                  var28[4] = var21;
                  var28[5] = var14;
                  float[] var22 = var28;
                  float[] var29 = new float[a(18403, 47757175973844502L ^ var0)];
                  var29[0] = 0.0F;
                  var29[1] = var17 * 0.78F;
                  var29[2] = var17;
                  var29[3] = var17 * 0.62F;
                  var29[4] = var17 * 0.55F;
                  var29[5] = 0.0F;
                  float[] var23 = var29;
                  var7[var10] = new Vector3f[var22.length];
                  var8[var10] = new Vector3f[var22.length];
                  byte var30 = 0;

                  label153:
                  while (true) {
                     int var24 = var30;

                     while (true) {
                        if (var24 >= var22.length) {
                           break label153;
                        }

                        var7[var10][var24] = new Vector3f(var22[var24], var12, -var23[var24]);
                        var10000 = var8[var10];
                        if (var5 != 0) {
                           continue label157;
                        }

                        ((Object[])var10000)[var24] = new Vector3f(var22[var24], var12, var23[var24]);
                        var30 = var5;
                        if (var0 < 0L) {
                           break;
                        }

                        var24++;
                        if (var5 != 0) {
                           break label153;
                        }
                     }
                  }

                  var10000 = var9;
                  if (var0 > 0L) {
                     int[] var10002 = new int[a(18403, 47757175973844502L ^ var0)];
                     var10002[0] = KnifeHelper_V.tint(var4.X, 0.72F);
                     var10002[1] = KnifeHelper_V.tint(var4.X, 0.82F);
                     var10002[2] = var4.X;
                     var10002[3] = KnifeHelper_V.tint(var4.X, 1.06F);
                     var10002[4] = var4.E;
                     var10002[5] = var4.Q;
                     var9[var10] = var10002;
                     var10++;
                     if (var5 == 0) {
                        continue label162;
                     }
                     break;
                  }
               }
            }

            if (var0 < 1L) {
               break label163;
            }

            var27 = 0;
            break;
         }

         var10 = var27;
      }

      label131: {
         while (true) {
            if (var10 < var6 - 1) {
               if (var0 <= 0L) {
                  var10 = var5;
                  break;
               }

               if (var5 != 0) {
                  var10 = 0;
                  break;
               }

               int var25 = 0;

               byte var31;
               label91: {
                  while (true) {
                     if (var25 < 5) {
                        var31 = var5;
                        if (var0 < 1L) {
                           break label91;
                        }

                        if (var5 != 0) {
                           break;
                        }

                        float var33;
                        label85: {
                           label174: {
                              var32 = var25;
                              byte var36 = var5;
                              if (var0 >= 1L) {
                                 if (var5 != 0) {
                                    break label174;
                                 }

                                 var36 = 3;
                              }

                              if (var25 >= var36) {
                                 var33 = 0.62F;
                                 break label85;
                              }

                              var32 = var25;
                           }

                           var33 = var32 == 0 ? 0.7F : 0.92F;
                        }

                        var2.material(var33);
                        int var26 = var9[var10][var25 + 1];
                        Vector3f var34 = var8[var10][var25];
                        Vector3f var37 = var8[var10][var25 + 1];
                        Vector3f var10003 = var8[var10 + 1][var25 + 1];
                        Vector3f var10004 = var8[var10 + 1][var25];
                        int var10005 = var25;
                        if (var5 == 0) {
                           var10005 = var25 == 0 ? var9[var10][0] : var26;
                        }

                        var2.quad(var34, var37, var10003, var10004, var10005);
                        Vector3f var35 = var7[var10][var25 + 1];
                        var37 = var7[var10][var25];
                        var10003 = var7[var10 + 1][var25];
                        var10004 = var7[var10 + 1][var25 + 1];
                        var10005 = var25;
                        if (var5 == 0) {
                           var10005 = var25 == 0 ? var9[var10][0] : var26;
                        }

                        var2.quad(var35, var37, var10003, var10004, var10005);
                        var25++;
                        if (var5 == 0) {
                           continue;
                        }
                     }

                     if (var0 >= 1L) {
                        var10++;
                     }
                     break;
                  }

                  var31 = var5;
               }

               if (var31 == 0) {
                  continue;
               }
            }

            if (var0 <= 0L) {
               var2.quad(var7[0][var10], var7[0][var10 + 1], var8[0][var10 + 1], var8[0][var10], var4.X);
               break label131;
            }

            var2.material(0.8F);
            var10 = 0;
            break;
         }

         if (var10 < 5) {
            var2.quad(var7[0][var10], var7[0][var10 + 1], var8[0][var10 + 1], var8[0][var10], var4.X);
         } else if (var0 >= 0L) {
            return;
         }
      }

      while (true) {
         var10++;
         if (var5 != 0) {
            if (var0 >= 0L) {
               return;
            }
         } else if (var10 < 5) {
            var2.quad(var7[0][var10], var7[0][var10 + 1], var8[0][var10 + 1], var8[0][var10], var4.X);
         } else if (var0 >= 0L) {
            return;
         }
      }
   }
   private static void k(KnifeHelper_V.b var0, float var1, float var2, long var3, KnifeISO88591.l var5) {
      int var7 = a(29662, 5047720638536462729L ^ var3);
      int var8 = a(5667, 4712678063278740595L ^ var3);
      float var9 = 0.0185F;
      float var10 = 0.046F;
      float var11 = var2 / 2.0F;
      boolean[][] var12 = new boolean[var7][var8];
      int var13 = 0;
      byte var6 = 0;

      label625:
      while (true) {
         float var14;
         float var22;
         int var23;
         if (var13 < var7) {
            float var10000 = (float)var13;
            if (var3 > 1L) {
               var10000 += 0.5F;
               if (var6 == 0) {
                  var14 = var10000 / (float)var7 * (float) Math.PI * 2.0F;
                  int var15 = 0;

                  while (true) {
                     if (var15 >= var8) {
                        if (var3 > 1L) {
                           var13++;
                           if (var6 == 0) {
                              continue label625;
                           }

                           if (var3 >= 0L) {
                              var13 = 0;
                           }
                        }

                        if (var13 >= var7) {
                           return;
                        }

                        var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
                        var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
                        var23 = 0;
                        break;
                     }

                     if (var3 < 0L) {
                        var22 = var9;
                        var23 = 0;
                        break;
                     }

                     if (var6 != 0) {
                        var22 = var9 * var10;
                        var23 = 0;
                        break;
                     }

                     float var16 = var9 + (var10 - var9) * ((float)var15 + 0.5F) / (float)var8;
                     float var17 = (float)Math.cos((double)(4.0F * var14) + (Math.PI / 4));
                     float var18 = var9 + (var10 - var9) * 0.56F;
                     boolean[] var32;
                     int var10001;
                     int var10002;
                     if (var6 == 0) {
                        if (var3 > 1L) {
                           if (var17 > 0.55F) {
                              float var54;
                              int var31 = (var54 = Math.abs(var16 - var18) - (var10 - var9) * 0.22F * (var17 - 0.45F) / 0.55F) == 0.0F
                                 ? 0
                                 : (var54 < 0.0F ? -1 : 1);
                              if (var6 == 0) {
                                 var31 = var31 < 0 ? 1 : 0;
                              }

                              int var19 = var31;
                              var32 = var12[var13];
                              var10001 = var15;
                              var10002 = var19;
                              if (var6 == 0) {
                                 var10002 = var19 == 0 ? 1 : 0;
                              }
                           } else {
                              byte var26 = 0;
                              var32 = var12[var13];
                              var10001 = var15;
                              var10002 = var26;
                              if (var6 == 0) {
                                 var10002 = var26 == 0 ? 1 : 0;
                              }
                           }
                        } else {
                           float var55;
                           int var33 = (var55 = Math.abs(var17 - 0.55F) - (var10 - var9) * 0.22F * (var17 - 0.45F) / 0.55F) == 0.0F
                              ? 0
                              : (var55 < 0.0F ? -1 : 1);
                           if (var6 == 0) {
                              var33 = var33 < 0 ? 1 : 0;
                           }

                           int var27 = var33;
                           var32 = var12[var13];
                           var10001 = var15;
                           var10002 = var27;
                           if (var6 == 0) {
                              var10002 = var27 == 0 ? 1 : 0;
                           }
                        }
                     } else {
                        float var56;
                        int var34 = (var56 = var17 - (var10 - var9) * 0.22F * (var17 - 0.45F) / 0.55F) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1);
                        if (var6 == 0) {
                           var34 = var34 < 0 ? 1 : 0;
                        }

                        int var28 = var34;
                        var32 = var12[var13];
                        var10001 = var15;
                        var10002 = var28;
                        if (var6 == 0) {
                           var10002 = var28 == 0 ? 1 : 0;
                        }
                     }

                     var32[var10001] = ((var10002) != 0);
                     var15++;
                     if (var6 != 0) {
                        if (var3 > 1L) {
                           var13++;
                           if (var6 == 0) {
                              continue label625;
                           }

                           if (var3 >= 0L) {
                              var13 = 0;
                           }
                        }

                        if (var13 >= var7) {
                           return;
                        }

                        var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
                        var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
                        var23 = 0;
                        break;
                     }
                  }
               } else {
                  var14 = var10000 / (float)var7 * (float) Math.PI * 2.0F;
                  var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
                  var23 = 0;
               }
            } else {
               var14 = var10000;
               var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
               var23 = 0;
            }
         } else {
            if (var3 >= 0L) {
               var13 = 0;
            }

            if (var13 >= var7) {
               return;
            }

            var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
            var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
            var23 = 0;
         }

         while (true) {
            while (var23 >= var8) {
               if (var3 >= 0L) {
                  var13++;
               }

               if (var6 != 0 || var13 >= var7) {
                  return;
               }

               var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
               var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
               var23 = 0;
            }

            if (var3 >= 1L) {
               if (var6 == 0) {
                  int var35;
                  label641: {
                     label642: {
                        var35 = ((var12[var13][var23]) ? 1 : 0);
                        if (var3 >= 1L) {
                           if (var35 != 0) {
                              break label642;
                           }

                           var35 = var6;
                        }

                        if (var3 < 1L) {
                           break label641;
                        }

                        if (var35 == 0) {
                           var23++;
                           var35 = var6;
                           break label641;
                        }
                     }

                     float var24 = var9 + (var10 - var9) * (float)var23 / (float)var8;
                     float var25 = var9 + (var10 - var9) * (float)(var23 + 1) / (float)var8;
                     Vector3f[] var29 = new Vector3f[]{
                        i(var14, var24, var1 + var11), i(var22, var24, var1 + var11), i(var22, var25, var1 + var11), i(var14, var25, var1 + var11)
                     };
                     Vector3f[] var20 = new Vector3f[]{
                        i(var14, var24, var1 - var11), i(var22, var24, var1 - var11), i(var22, var25, var1 - var11), i(var14, var25, var1 - var11)
                     };
                     var35 = var23 + var13;
                     if (var3 > 1L) {
                        if (var6 == 0) {
                           var35 %= 2;
                           if (var3 > 0L) {
                              var35 = var35 == 0 ? var5.C : KnifeHelper_V.tint(var5.C, 0.94F);
                           }
                        } else {
                           var35 = KnifeHelper_V.tint(var35, 0.94F);
                        }
                     } else if (var3 > 0L) {
                        var35 = var35 == 0 ? var5.C : KnifeHelper_V.tint(var5.C, 0.94F);
                     }

                     int var21 = var35;
                     var0.quad(var29[0], var29[1], var29[2], var29[3], var21);
                     Vector3f var38 = var20[0];
                     Vector3f var44 = var20[3];
                     Vector3f var10003 = var20[2];
                     Vector3f var10004 = var20[1];
                     byte var39;
                     if (var3 >= 0L) {
                        if (var6 == 0) {
                           var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.8F));
                           var35 = var23;
                           if (var3 > 0L) {
                              if (var23 != var8 - 1) {
                                 var35 = ((var12[var13][var23 + 1]) ? 1 : 0);
                                 var39 = var6;
                                 if (var3 > 0L) {
                                    if (var6 == 0) {
                                       if (var35 == 0) {
                                          var38 = var29[3];
                                          var44 = var29[2];
                                          var10003 = var20[2];
                                          var10004 = var20[3];
                                          if (var3 > 1L) {
                                             if (var6 == 0) {
                                                if (var23 == var8 - 1) {
                                                   var0.quad(var38, var44, var10003, var10004, var5.U);
                                                } else {
                                                   var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                                }

                                                var35 = var23;
                                                var39 = var6;
                                             } else {
                                                var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var23, 0.7F));
                                                var35 = var23;
                                                var39 = var6;
                                             }
                                          } else {
                                             if (var23 == var6) {
                                                var0.quad(var38, var44, var10003, var10004, var5.U);
                                             } else {
                                                var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                             }

                                             var35 = var23;
                                             var39 = var6;
                                          }
                                       } else {
                                          var35 = var23;
                                          var39 = var6;
                                       }
                                    } else {
                                       var39 = var6;
                                    }
                                 }
                              } else {
                                 var38 = var29[3];
                                 var44 = var29[2];
                                 var10003 = var20[2];
                                 var10004 = var20[3];
                                 if (var3 > 1L) {
                                    if (var6 == 0) {
                                       if (var23 == var8 - 1) {
                                          var0.quad(var38, var44, var10003, var10004, var5.U);
                                       } else {
                                          var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                       }

                                       var35 = var23;
                                       var39 = var6;
                                    } else {
                                       var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var23, 0.7F));
                                       var35 = var23;
                                       var39 = var6;
                                    }
                                 } else {
                                    if (var23 == var6) {
                                       var0.quad(var38, var44, var10003, var10004, var5.U);
                                    } else {
                                       var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                    }

                                    var35 = var23;
                                    var39 = var6;
                                 }
                              }
                           } else {
                              var39 = var6;
                              if (var3 > 0L) {
                                 if (var6 == 0) {
                                    if (var23 == 0) {
                                       var38 = var29[3];
                                       var44 = var29[2];
                                       var10003 = var20[2];
                                       var10004 = var20[3];
                                       if (var3 > 1L) {
                                          if (var6 == 0) {
                                             if (var23 == var8 - 1) {
                                                var0.quad(var38, var44, var10003, var10004, var5.U);
                                             } else {
                                                var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                             }

                                             var35 = var23;
                                             var39 = var6;
                                          } else {
                                             var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var23, 0.7F));
                                             var35 = var23;
                                             var39 = var6;
                                          }
                                       } else {
                                          if (var23 == var6) {
                                             var0.quad(var38, var44, var10003, var10004, var5.U);
                                          } else {
                                             var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                                          }

                                          var35 = var23;
                                          var39 = var6;
                                       }
                                    } else {
                                       var35 = var23;
                                       var39 = var6;
                                    }
                                 } else {
                                    var39 = var6;
                                 }
                              }
                           }
                        } else if (var3 > 1L) {
                           if (var6 == 0) {
                              if (var5.C == var8 - 1) {
                                 var0.quad(var38, var44, var10003, var10004, var5.U);
                              } else {
                                 var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                              }

                              var35 = var23;
                              var39 = var6;
                           } else {
                              var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                              var35 = var23;
                              var39 = var6;
                           }
                        } else {
                           if (var5.C == var6) {
                              var0.quad(var38, var44, var10003, var10004, var5.U);
                           } else {
                              var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                           }

                           var35 = var23;
                           var39 = var6;
                        }
                     } else if (var3 > 1L) {
                        if (var6 == 0) {
                           if (var5.C == var8 - 1) {
                              var0.quad(var38, var44, var10003, var10004, var5.U);
                           } else {
                              var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                           }

                           var35 = var23;
                           var39 = var6;
                        } else {
                           var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                           var35 = var23;
                           var39 = var6;
                        }
                     } else {
                        if (var5.C == var6) {
                           var0.quad(var38, var44, var10003, var10004, var5.U);
                        } else {
                           var0.quad(var38, var44, var10003, var10004, KnifeHelper_V.tint(var5.C, 0.7F));
                        }

                        var35 = var23;
                        var39 = var6;
                     }

                     if (var39 == 0) {
                        if (var35 != 0) {
                           if (var6 != 0) {
                              if (!var12[var13][var23]) {
                                 var0.quad(var29[1], var20[1], var20[2], var29[2], KnifeHelper_V.tint(var5.C, 0.7F));
                              }

                              var35 = ((var12[(var13 + var7 - 1) % var7][var23]) ? 1 : 0);
                              if (var3 >= 1L) {
                                 if (var35 == 0) {
                                    var0.quad(var29[0], var29[3], var20[3], var20[0], KnifeHelper_V.tint(var5.C, 0.7F));
                                 }

                                 var23++;
                                 var35 = var6;
                              }
                              break label641;
                           }

                           if (!var12[var13][var23 - 1]) {
                              var0.quad(var29[0], var20[0], var20[1], var29[1], KnifeHelper_V.tint(var5.C, 0.7F));
                           }
                        } else {
                           var0.quad(var29[0], var20[0], var20[1], var29[1], KnifeHelper_V.tint(var5.C, 0.7F));
                        }
                     } else if (var35 == 0) {
                        var0.quad(var29[0], var20[0], var20[1], var29[1], KnifeHelper_V.tint(var5.C, 0.7F));
                     }

                     if (var3 >= 1L) {
                        int var43 = var13 + 1;
                        if (var6 == 0) {
                           if (!var12[var43 % var7][var23]) {
                              var0.quad(var29[1], var20[1], var20[2], var29[2], KnifeHelper_V.tint(var5.C, 0.7F));
                           }

                           var35 = ((var12[(var13 + var7 - 1) % var7][var23]) ? 1 : 0);
                           if (var3 >= 1L) {
                              if (var35 == 0) {
                                 var0.quad(var29[0], var29[3], var20[3], var20[0], KnifeHelper_V.tint(var5.C, 0.7F));
                              }

                              var23++;
                              var35 = var6;
                           }
                        } else {
                           var35 = ((var12[var43][var23]) ? 1 : 0);
                           if (var3 >= 1L) {
                              if (var35 == 0) {
                                 var0.quad(var29[0], var29[3], var20[3], var20[0], KnifeHelper_V.tint(var5.C, 0.7F));
                              }

                              var23++;
                              var35 = var6;
                           }
                        }
                     } else {
                        if (!var12[var13 % 1][var23]) {
                           var0.quad(var29[1], var20[1], var20[2], var29[2], KnifeHelper_V.tint(var5.C, 0.7F));
                        }

                        var35 = ((var12[(var13 + var7 - 1) % var7][var23]) ? 1 : 0);
                        if (var3 >= 1L) {
                           if (var35 == 0) {
                              var0.quad(var29[0], var29[3], var20[3], var20[0], KnifeHelper_V.tint(var5.C, 0.7F));
                           }

                           var23++;
                           var35 = var6;
                        }
                     }
                  }

                  if (var35 != 0) {
                     if (var3 >= 0L) {
                        var13++;
                     }

                     if (var6 != 0 || var13 >= var7) {
                        return;
                     }

                     var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
                     var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
                     var23 = 0;
                  }
               } else {
                  if (var6 != 0 || var13 >= var7) {
                     return;
                  }

                  var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
                  var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
                  var23 = 0;
               }
            } else {
               if (var6 != 0 || var13 >= var7) {
                  return;
               }

               var14 = (float)var13 / (float)var7 * (float) Math.PI * 2.0F;
               var22 = (float)(var13 + 1) / (float)var7 * (float) Math.PI * 2.0F;
               var23 = 0;
            }
         }
      }
   }

   private static Vector3f i(float var0, float var1, float var2) {
      return new Vector3f((float)Math.cos((double)var0) * var1 * 1.06F, var2, (float)Math.sin((double)var0) * var1 * 0.86F);
   }

   private static void p(KnifeHelper_V.b var0, long var1, float var3, float var4, float var5, float var6, int var7, int var8) {
      int var10 = 0;
      boolean var9 = false;

      while (var10 < var8) {
         Vector3f var13;
         Vector3f var14;
         Vector3f var10002;
         Vector3f var10003;
         int var10005;
         label30: {
            label38: {
               float var11 = (float)var10 / (float)var8 * (float) Math.PI * 2.0F;
               float var12 = (float)(var10 + 1) / (float)var8 * (float) Math.PI * 2.0F;
               var13 = new Vector3f((float)Math.cos((double)var11) * var5, var3, (float)Math.sin((double)var11) * var6);
               var14 = new Vector3f((float)Math.cos((double)var12) * var5, var3, (float)Math.sin((double)var12) * var6);
               var10002 = new Vector3f(var13.x, var4, var13.z);
               var10003 = new Vector3f(var14.x, var4, var14.z);
               var10005 = var10;
               if (var1 > 0L) {
                  if (var9) {
                     break label38;
                  }

                  var10005 = var10 % 2;
               }

               if (var1 <= 1L) {
                  break label30;
               }

               if (var10005 == 0) {
                  var10005 = var7;
                  break label30;
               }

               var10005 = var7;
            }

            var10005 = KnifeHelper_V.tint(var10005, 0.96F);
         }

         var0.quad(var13, var10002, var10003, var14, var10005);
         var10++;
         if (var9) {
            break;
         }
      }
   }

   private static void m(KnifeHelper_V.b var0, float var1, float var2, byte var3, int var4, float var5, int var6, int var7) {
      long var8 = (long)var3 << 56 | (long)var4 << 32 >>> 8 | (long)var7 << 40 >>> 40;
      int var11 = a(20762, 2483211867228778027L ^ var8);
      Vector3f var12 = new Vector3f(0.0F, var1 - 0.004F, 0.0F);
      int var13 = 0;
      boolean var10 = false;

      while (var13 < var11) {
         float var14 = (float)var13 / (float)var11 * (float) Math.PI * 2.0F;
         float var15 = (float)(var13 + 1) / (float)var11 * (float) Math.PI * 2.0F;
         var0.tri(
            var12,
            new Vector3f((float)Math.cos((double)var14) * var2, var1, (float)Math.sin((double)var14) * var5),
            new Vector3f((float)Math.cos((double)var15) * var2, var1, (float)Math.sin((double)var15) * var5),
            KnifeHelper_V.tint(var6, 0.9F)
         );
         var13++;
         if (var10) {
            break;
         }
      }
   }

   private static void M(KnifeHelper_V.b var0, float var1, float var2, long var3, float var5, float var6, KnifeISO88591.l var7) {
      long var8 = var3 ^ 96362008777075L;
      int var11 = a(18155, 7781782769260981502L ^ var3);
      int var12 = a(29662, 5047717297756920274L ^ var3);
      byte var10 = 0;
      float var13 = var2 - var1;
      Vector3f[][] var14 = new Vector3f[var12 + 1][var11 + 1];
      int[][] var15 = new int[var12 + 1][var11 + 1];
      int var16 = 0;

      byte var10000;
      label79: {
         while (true) {
            if (var16 <= var12) {
               var10000 = var10;
               if (var3 < 1L) {
                  break label79;
               }

               if (var10 != 0) {
                  break;
               }

               float var17 = (float)var16 / (float)var12;
               float var18 = var1 + var13 * var17;
               float var19 = 1.0F - 0.07F * (float)Math.sin(Math.PI * (double)var17);
               int var20 = 0;

               label73: {
                  while (true) {
                     if (var20 <= var11) {
                        float var21 = (float)var20 / (float)var11 * (float) Math.PI * 2.0F;
                        var10000 = var10;
                        if (var3 < 1L) {
                           break label73;
                        }

                        float var22 = (float)var20 / (float)var11;
                        float var23 = S(var22 * 2.0F + var17 * 7.0F);
                        float var24 = S(var22 * 2.0F - var17 * 7.0F);
                        float var25 = Math.abs(var23 - 0.5F);
                        float var26 = Math.abs(var24 - 0.5F);
                        if (var10 != 0) {
                           break;
                        }

                        float var27 = Math.max(q(0.36F, 0.27F, var25), q(0.36F, 0.27F, var26));
                        float var28 = var19 * (1.0F + 0.06F * var27);
                        var14[var16][var20] = new Vector3f((float)Math.cos((double)var21) * var5 * var28, var18, (float)Math.sin((double)var21) * var6 * var28);
                        var15[var16][var20] = z(var7.N, var7.a, var8, var27);
                        var20++;
                        if (var10 == 0) {
                           continue;
                        }
                     }

                     if (var3 >= 0L) {
                        var16++;
                     }
                     break;
                  }

                  var10000 = var10;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            if (var3 > 0L) {
               var0.material(0.08F);
            }
            break;
         }

         var10000 = 0;
      }

      var16 = var10000;

      while (var16 < var12) {
         int var30 = 0;

         label50: {
            while (true) {
               if (var30 < var11) {
                  var10000 = (byte)z(
                     z(var15[var16][var30], var15[var16][var30 + 1], var8, 0.5F),
                     z(var15[var16 + 1][var30], var15[var16 + 1][var30 + 1], var8, 0.5F),
                     var8,
                     0.5F
                  );
                  if (var3 < 1L) {
                     break label50;
                  }

                  int var31 = var10000;
                  if (var10 != 0) {
                     break;
                  }

                  var0.quad(var14[var16][var30], var14[var16 + 1][var30], var14[var16 + 1][var30 + 1], var14[var16][var30 + 1], var31);
                  var30++;
                  if (var10 == 0) {
                     continue;
                  }
               }

               if (var3 > 0L) {
                  var16++;
               }
               break;
            }

            var10000 = var10;
         }

         if (var10000 != 0) {
            break;
         }
      }
   }
   private static void k(KnifeHelper_V.b var0, long var1, KnifeISO88591.l var3) {
      byte var22 = 0;
      KnifeHelper_V.b var24 = null;
      long var4 = var1 ^ 69741633427918L;
      float[][] var7 = new float[a(13763, 1120794672562849307L ^ var1)][];
      int var8 = 0;
      byte var6 = 0;

      int var10000;
      label101: {
         while (true) {
            if (var8 < var7.length) {
               var10000 = var8;
               if (var1 <= 0L) {
                  break label101;
               }

               float var9 = (float)var8 / (float)(var7.length - 1);
               if (var6 != 0) {
                  break;
               }

               float var10 = 0.02F + 0.84F * var9;
               byte var19 = var6;
               float var11 = 0.032F - 0.008F * var9;
               if (var1 >= 0L) {
                  if (var6 == 0) {
                     label91: {
                        float var20 = var9;
                        if (var1 >= 1L) {
                           if (!(var9 > 0.9F)) {
                              break label91;
                           }

                           var20 = var11 * Math.max(0.03F, (1.0F - var9) / 0.1F);
                        }

                        var11 = var20;
                     }

                     var7[var8] = new float[]{var10, -var11, var11};
                     var8++;
                  }

                  var19 = var6;
               }

               if (var19 == 0) {
                  continue;
               }
            }

            var0.material(0.9F);
            if (var1 > 1L) {
               var0.blade(var7, 0.0055F, var3.X, var3.Q);
            }
            break;
         }

         var10000 = 2;
      }

      int[] var21 = new int[var10000];
      var21[0] = -1;
      var21[1] = 1;
      int[] var12 = var21;
      int var13 = var12.length;
      int var14 = 0;

      label76: {
         label75:
         while (true) {
            if (var14 < var13) {
               int var16 = var12[var14];
               var22 = var6;
               if (var1 <= 0L) {
                  break label76;
               }

               var0.material(0.95F);
               if (var6 != 0) {
                  break;
               }

               var0.box(0.0F, 0.3F, (float)var16 * 0.0057F, 0.01F, 0.52F, 6.0E-4F, KnifeHelper_V.tint(var3.X, 0.62F));
               var14++;
               if (var6 == 0) {
                  continue;
               }
            }

            do {
               var0.material(0.6F);
               var0.box(0.0F, 0.035F, 0.0F, 0.05F, 0.03F, 0.012F, var3.C);
               var0.material(0.7F);
               var0.box(0.0F, 0.0F, 0.0F, 0.3F, 0.022F, 0.024F, var3.C);
               int[] var23 = new int[2];
               if (var1 >= 1L) {
                  var23[0] = -1;
                  var23[1] = 1;
                  var12 = var23;
                  var13 = var12.length;
                  break label75;
               }

               int var17 = var23[var14];
               var22 = var6;
               if (var1 <= 0L) {
                  break label76;
               }

               var0.material(0.95F);
               if (var6 != 0) {
                  break label75;
               }

               var0.box(0.0F, 0.3F, (float)var17 * 0.0057F, 0.01F, 0.52F, 6.0E-4F, KnifeHelper_V.tint(var3.X, 0.62F));
               var14++;
            } while (var6 == 0);
         }

         var22 = 0;
      }

      var14 = var22;

      while (true) {
         if (var14 < var13) {
            int var18 = var12[var14];
            if (var1 <= 1L) {
               return;
            }

            var24 = var0;
            if (var6 != 0) {
               break;
            }

            var0.box((float)var18 * 0.155F, 0.008F, 0.0F, 0.022F, 0.038F, 0.028F, var3.U);
            var14++;
            if (var6 == 0) {
               continue;
            }
         }

         var0.box(0.0F, 0.0F, 0.0F, 0.06F, 0.034F, 0.034F, var3.U);
         var0.material(0.1F);
         M(var0, -0.27F, -0.011F, var4, 0.0175F, 0.0155F, new KnifeISO88591.l(var3.X, var3.Q, var3.E, var3.C, var3.a, KnifeHelper_V.tint(var3.a, 1.8F), var3.U));
         long var26;
         var10000 = (var26 = var1 - 1L) == 0L ? 0 : (var26 < 0L ? -1 : 1);
         var0.material(0.75F);
         var0.box(0.0F, -0.292F, 0.0F, 0.042F, 0.042F, 0.042F, var3.U);
         if (var10000 <= 0) {
            return;
         }

         var24 = var0;
         break;
      }

      var24.box(0.0F, -0.292F, 0.0F, 0.034F, 0.05F, 0.034F, var3.C);
   }

   private static void F(KnifeHelper_V.b var0, KnifeISO88591.l var1, long var2) {
      long var10001 = var2 ^ 26928168396800L;
      int var4 = (int)((var2 ^ 26928168396800L) >>> 56);
      int var5 = (int)((var2 ^ 26928168396800L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      long var7 = var2 ^ 39060102280720L;
      long var9 = var2 ^ 16517060933996L;
      long var11 = var2 ^ 97665167264987L;
      int var20 = a(32093, 5970021329622362748L ^ var2);
      int var21 = a(16232, 6621967472303515736L ^ var2);
      int var22 = a(11321, 4482417371558263558L ^ var2);
      var0.material(0.1F);
      int var23 = 0;
      byte var19 = 0;

      while (true) {
         if (var23 < a(18284, 4964719551763828810L ^ var2)) {
            float var24 = -0.95F + (float)var23 * 0.05F;
            if (var19 != 0) {
               break;
            }

            float var25;
            float var26;
            int var34;
            label126: {
               label136: {
                  var25 = var24 + 0.05F;
                  var26 = 0.0178F - 0.0026F * ((float)var23 / 25.0F);
                  float var10000 = var24;
                  float var38 = -0.16F;
                  byte var10002 = var19;
                  if (var2 >= 0L) {
                     if (var19 == 0) {
                        label138: {
                           float var42;
                           var34 = (var42 = var24 - -0.16F) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                           if (var2 > 1L) {
                              if (var34 < 0) {
                                 break label138;
                              }

                              float var43;
                              var34 = (var43 = var25 - 0.02F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                           }

                           if (var19 != 0) {
                              break label126;
                           }

                           if (var34 <= 0) {
                              break label136;
                           }
                        }

                        var10000 = var24;
                        var38 = -0.46F;
                     }

                     var10002 = var19;
                  }

                  label139: {
                     if (var10002 == 0) {
                        if (!(var10000 >= var38)) {
                           break label139;
                        }

                        var10000 = var25;
                        var38 = -0.26F;
                     }

                     float var44;
                     var34 = (var44 = var10000 - var38) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
                     if (var19 != 0) {
                        break label126;
                     }

                     if (var34 <= 0) {
                        break label136;
                     }
                  }

                  var34 = 0;
                  break label126;
               }

               var34 = 1;
            }

            int var27;
            label98: {
               var27 = var34;
               var34 = var27;
               if (var19 == 0) {
                  if (var27 != 0) {
                     var34 = var23;
                     if (var2 > 0L) {
                        if (var19 != 0) {
                           break label98;
                        }

                        var34 = var23 % 2;
                     }

                     if (var2 > 0L) {
                        if (var34 == 0) {
                           var34 = var22;
                           break label98;
                        }

                        var34 = var22;
                     }

                     var34 = KnifeHelper_V.tint(var34, 1.3F);
                     break label98;
                  }

                  var34 = var23;
                  byte var39 = var19;
                  if (var2 > 1L) {
                     if (var19 != 0) {
                        break label98;
                     }

                     var39 = 2;
                  }

                  var34 = var23 % var39;
               }

               var34 = var34 == 0 ? var20 : var21;
            }

            int var28 = var34;
            float var10003 = var27 != 0 ? var26 * 1.13F : var26;
            float var10004 = var27 != 0 ? var26 * 1.13F : var26;
            int var13 = a(6265, 7461382956852088650L ^ var2);
            float var15 = var10004;
            float var16 = var10003;
            p(var0, var7, var24, var25, var16, var15, var28, var13);
            var23++;
            if (var19 == 0) {
               continue;
            }
         }

         var0.material(0.6F);
         m(var0, -0.95F, 0.0178F, (byte)var4, var5, 0.0178F, var1.C, var6);
         if (var2 > 0L) {
            p(var0, var7, -0.95F, -0.9F, 0.0195F, 0.0195F, var1.C, a(23286, 1980676330478751181L ^ var2));
            p(var0, var7, 0.3F, 0.41F, 0.0235F, 0.0235F, var1.C, a(27931, 5793875594260511294L ^ var2));
            p(var0, var7, 0.335F, 0.365F, 0.029F, 0.029F, var1.U, a(31925, 7661177091936906114L ^ var2));
         }
         break;
      }

      Vector3f var30 = new Vector3f(0.0F, 0.425F, 0.0F);
      int var31 = 0;

      while (true) {
         if (var31 < a(31925, 7661177091936906114L ^ var2)) {
            float var32 = (float)var31 / 18.0F * (float) Math.PI * 2.0F;
            byte var37 = var19;
            float var33 = (float)(var31 + 1) / 18.0F * (float) Math.PI * 2.0F;
            if (var2 > 0L) {
               var0.tri(
                  var30,
                  new Vector3f((float)Math.cos((double)var33) * 0.0235F, 0.41F, (float)Math.sin((double)var33) * 0.0235F),
                  new Vector3f((float)Math.cos((double)var32) * 0.0235F, 0.41F, (float)Math.sin((double)var32) * 0.0235F),
                  var1.C
               );
               if (var19 != 0) {
                  break;
               }

               var31++;
               var37 = var19;
            }

            if (var37 == 0) {
               continue;
            }
         }

         if (var2 > 0L) {
            Vector3f var40 = new Vector3f(0.018F, 0.355F, 0.0F);
            Vector3f var41 = new Vector3f(0.16F, 0.37F, 0.0F);
            float var14 = 0.016F;
            Vector3f var29 = var41;
            j(var0, var40, var11, var29, var14, var1);
            N(var9, var0, var1);
         }
         break;
      }
   }

   private static void j(KnifeHelper_V.b param0, Vector3f param1, long param2, Vector3f param4, float param5, KnifeISO88591.l param6) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:37 from source 21_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: bipush 4
      // 01: anewarray 276
      // 04: dup
      // 05: bipush 0
      // 06: new org/joml/Vector3f
      // 09: dup
      // 0a: aload 1
      // 0b: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 0e: fconst_0
      // 0f: fload 5
      // 11: fconst_0
      // 12: invokevirtual org/joml/Vector3f.add (FFF)Lorg/joml/Vector3f;
      // 15: aastore
      // 16: dup
      // 17: bipush 1
      // 18: new org/joml/Vector3f
      // 1b: dup
      // 1c: aload 1
      // 1d: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 20: fconst_0
      // 21: fconst_0
      // 22: fload 5
      // 24: invokevirtual org/joml/Vector3f.add (FFF)Lorg/joml/Vector3f;
      // 27: aastore
      // 28: dup
      // 29: bipush 2
      // 2a: new org/joml/Vector3f
      // 2d: dup
      // 2e: aload 1
      // 2f: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 32: fconst_0
      // 33: fload 5
      // 35: fneg
      // 36: fconst_0
      // 37: invokevirtual org/joml/Vector3f.add (FFF)Lorg/joml/Vector3f;
      // 3a: aastore
      // 3b: dup
      // 3c: bipush 3
      // 3d: new org/joml/Vector3f
      // 40: dup
      // 41: aload 1
      // 42: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 45: fconst_0
      // 46: fconst_0
      // 47: fload 5
      // 49: fneg
      // 4a: invokevirtual org/joml/Vector3f.add (FFF)Lorg/joml/Vector3f;
      // 4d: aastore
      // 4e: astore 8
      // 50: bipush 0
      // 51: aload 0
      // 52: ldc_w 0.85
      // 55: invokevirtual dev/purxiy/features/knife/v$b.material (F)Ldev/purxiy/features/knife/v$b;
      // 58: pop
      // 59: bipush 0
      // 5a: istore 9
      // 5c: istore 7
      // 5e: iload 9
      // 60: bipush 4
      // 61: if_icmpge ab
      // 64: aload 0
      // 65: aload 4
      // 67: aload 8
      // 69: iload 9
      // 6b: aaload
      // 6c: aload 8
      // 6e: iload 9
      // 70: bipush 1
      // 71: iadd
      // 72: bipush 4
      // 73: irem
      // 74: aaload
      // 75: iload 9
      // 77: lload 2
      // 78: lconst_0
      // 79: lcmp
      // 7a: ifle 84
      // 7d: iload 7
      // 7f: ifne 9a
      // 82: bipush 2
      // 83: irem
      // 84: lload 2
      // 85: lconst_1
      // 86: lcmp
      // 87: ifle 92
      // 8a: ifne 95
      // 8d: aload 6
      // 8f: getfield dev/purxiy/features/knife/n$l.X I
      // 92: goto a0
      // 95: aload 6
      // 97: getfield dev/purxiy/features/knife/n$l.X I
      // 9a: ldc_w 0.8
      // 9d: invokestatic dev/purxiy/features/knife/v.tint (IF)I
      // a0: invokevirtual dev/purxiy/features/knife/v$b.tri (Lorg/joml/Vector3f;Lorg/joml/Vector3f;Lorg/joml/Vector3f;I)V
      // a3: iload 7
      // a5: iinc 9 1
      // a8: ifeq 5e
      // ab: lload 2
      // ac: lconst_0
      // ad: lcmp
      // ae: ifle a3
      // b1: return
   }
   private static void N(long var0, KnifeHelper_V.b var2, KnifeISO88591.l var3) {
      byte var31 = 0;
      int var33 = 0;
      float var34 = 0.0F;
      float[][] var5 = new float[][]{{-0.012F, 0.36F}, {-0.3F, 0.475F}, {-0.62F, 0.405F}, {-0.83F, 0.15F}};
      int var6 = a(7316, 6089214384320852676L ^ var0);
      float[] var10001 = new float[a(32465, 5947791210967945375L ^ var0)];
      var10001[0] = 0.0F;
      var10001[1] = 0.07F;
      var10001[2] = 0.34F;
      var10001[3] = 0.7F;
      var10001[4] = 0.78F;
      var10001[5] = 1.0F;
      float[] var7 = var10001;
      var10001 = new float[a(18403, 47847835092543919L ^ var0)];
      var10001[0] = 0.0F;
      var10001[1] = 0.85F;
      var10001[2] = 1.0F;
      var10001[3] = 0.6F;
      var10001[4] = 0.45F;
      var10001[5] = 0.0F;
      float[] var8 = var10001;
      Vector3f[][] var9 = new Vector3f[var6 + 1][var7.length];
      byte var4 = 0;
      Vector3f[][] var10 = new Vector3f[var6 + 1][var7.length];
      int var11 = 0;

      int var10000;
      label158:
      while (true) {
         if (var11 <= var6) {
            var10000 = var11;
         } else {
            var10000 = 18403;
            if (var0 >= 1L) {
               var10000 = a(18403, 47847835092543919L ^ var0);
               break;
            }
         }

         do {
            if (var4 != 0) {
               break label158;
            }

            float var12 = (float)var10000 / (float)var6;
            float var13 = 1.0F - var12;
            float var14 = var13 * var13 * var13 * var5[0][0]
               + 3.0F * var13 * var13 * var12 * var5[1][0]
               + 3.0F * var13 * var12 * var12 * var5[2][0]
               + var12 * var12 * var12 * var5[3][0];
            float var15 = var13 * var13 * var13 * var5[0][1]
               + 3.0F * var13 * var13 * var12 * var5[1][1]
               + 3.0F * var13 * var12 * var12 * var5[2][1]
               + var12 * var12 * var12 * var5[3][1];
            float var16 = 3.0F * var13 * var13 * (var5[1][0] - var5[0][0])
               + 6.0F * var13 * var12 * (var5[2][0] - var5[1][0])
               + 3.0F * var12 * var12 * (var5[3][0] - var5[2][0]);
            float var17 = 3.0F * var13 * var13 * (var5[1][1] - var5[0][1])
               + 6.0F * var13 * var12 * (var5[2][1] - var5[1][1])
               + 3.0F * var12 * var12 * (var5[3][1] - var5[2][1]);
            float var18 = (float)Math.sqrt((double)(var16 * var16 + var17 * var17));
            float var19 = var17 / var18;
            float var20 = -var16 / var18;
            float var21 = 0.105F * (float)Math.pow((double)(1.0F - var12), 0.62) + 0.003F;
            float var22 = 0.0072F * (1.0F - 0.6F * var12);
            int var23 = 0;

            while (true) {
               if (var23 >= var7.length) {
                  if (var0 >= 0L) {
                     var11++;
                  }

                  if (var4 == 0) {
                     continue label158;
                  }
                  break;
               }

               float var24 = var14 - var19 * var21 * var7[var23];
               if (var0 < 0L) {
                  if (var4 == 0) {
                     continue label158;
                  }
                  break;
               }

               float var25 = var15 - var20 * var21 * var7[var23];
               var9[var11][var23] = new Vector3f(var24, var25, var22 * var8[var23]);
               var10[var11][var23] = new Vector3f(var24, var25, -var22 * var8[var23]);
               if (var4 != 0) {
                  if (var4 == 0) {
                     continue label158;
                  }
                  break;
               }

               var23++;
               if (var4 != 0) {
                  if (var0 >= 0L) {
                     var11++;
                  }

                  if (var4 == 0) {
                     continue label158;
                  }
                  break;
               }
            }

            var10000 = 18403;
         } while (var0 < 1L);

         var10000 = a(18403, 47847835092543919L ^ var0);
         break;
      }

      int[] var30 = new int[var10000];
      var30[0] = KnifeHelper_V.tint(var3.X, 0.62F);
      var30[1] = KnifeHelper_V.tint(var3.X, 0.82F);
      var30[2] = var3.X;
      var30[3] = KnifeHelper_V.tint(var3.X, 1.05F);
      var30[4] = var3.E;
      var30[5] = var3.Q;
      int[] var26 = var30;
      int var27 = 0;

      label117: {
         while (true) {
            if (var27 < var6) {
               if (var0 < 0L) {
                  var27 = var4;
                  break;
               }

               if (var4 != 0) {
                  var27 = 0;
                  break;
               }

               int var28 = 0;

               label77: {
                  while (true) {
                     if (var28 < var7.length - 1) {
                        var31 = var4;
                        if (var0 < 1L) {
                           break label77;
                        }

                        if (var4 != 0) {
                           break;
                        }

                        label71: {
                           label169: {
                              var33 = var28;
                              byte var10002 = var4;
                              if (var0 >= 1L) {
                                 if (var4 != 0) {
                                    break label169;
                                 }

                                 var10002 = 3;
                              }

                              if (var28 >= var10002) {
                                 var34 = 0.62F;
                                 break label71;
                              }

                              var33 = var28;
                           }

                           var34 = var33 == 0 ? 0.7F : 0.92F;
                        }

                        var2.material(var34);
                        int var29 = var26[var28 + 1];
                        var2.quad(var9[var27][var28], var9[var27 + 1][var28], var9[var27 + 1][var28 + 1], var9[var27][var28 + 1], var29);
                        var2.quad(var10[var27][var28], var10[var27][var28 + 1], var10[var27 + 1][var28 + 1], var10[var27 + 1][var28], var29);
                        var28++;
                        if (var4 == 0) {
                           continue;
                        }
                     }

                     if (var0 > 1L) {
                        var27++;
                     }
                     break;
                  }

                  var31 = var4;
               }

               if (var31 == 0) {
                  continue;
               }
            }

            if (var0 < 0L) {
               var2.quad(var9[0][var27], var9[0][var27 + 1], var10[0][var27 + 1], var10[0][var27], var3.X);
               break label117;
            }

            var2.material(0.7F);
            var27 = 0;
            break;
         }

         if (var27 < var7.length - 1) {
            var2.quad(var9[0][var27], var9[0][var27 + 1], var10[0][var27 + 1], var10[0][var27], var3.X);
         } else if (var0 > 0L) {
            return;
         }
      }

      while (true) {
         var27++;
         if (var4 != 0) {
            if (var0 > 0L) {
               return;
            }
         } else if (var27 < var7.length - 1) {
            var2.quad(var9[0][var27], var9[0][var27 + 1], var10[0][var27 + 1], var10[0][var27], var3.X);
         } else if (var0 > 0L) {
            return;
         }
      }
   }

   private static float S(float var0) {
      return var0 - (float)Math.floor((double)var0);
   }

   private static float q(float var0, float var1, float var2) {
      float var3 = Math.clamp((var0 - var2) / (var0 - var1), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static int z(int var0, int var1, long var2, float var4) {
      int var5 = var0 >> a(18472, 7775221927725986652L ^ var2) & a(28276, 8739705933999625487L ^ var2);
      int var6 = var0 >> a(25695, 762918104952233789L ^ var2) & a(22230, 8980308711823011247L ^ var2);
      int var7 = var0 & a(22230, 8980308711823011247L ^ var2);
      int var8 = var1 >> a(30176, 6198400386482032279L ^ var2) & a(22230, 8980308711823011247L ^ var2);
      int var9 = var1 >> a(9688, 2800485777783234219L ^ var2) & a(22230, 8980308711823011247L ^ var2);
      int var10 = var1 & a(22230, 8980308711823011247L ^ var2);
      return a(11715, 5563252175458342582L ^ var2)
         | Math.round((float)var5 + (float)(var8 - var5) * var4) << a(30176, 6198400386482032279L ^ var2)
         | Math.round((float)var6 + (float)(var9 - var6) * var4) << a(9688, 2800485777783234219L ^ var2)
         | Math.round((float)var7 + (float)(var10 - var7) * var4);
   }

   public static void blade(int var0, Vector3f var1, Vector3f var2) {
      float[] var3 = N[var0];
      var1.set(var3[0], var3[1], var3[2]);
      var2.set(var3[3], var3[4], var3[5]);
   }

   public static float bladeFrom(int var0) {
      return N[var0][1];
   }

   public static float bladeTo(int var0) {
      return N[var0][4];
   }
   static {
      long var13 = 10505962142309L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "\u0003\u001cHÀë¾®j*òº©\u0005Ädhc\u0011,¥\u008b}\u0089á\u001c¹\u0018\taº(.\u0099\u008aâxÄ\u009cÄ%\u0013Újë\u008d%q\u00adð=})\u0003\u009c,.ô\u000bÏßTÎü\u0000¶\u0083\u0011u@\u000fz«\u0086æÌd\u00996ó\u0013\f\u009c\u0094Áiü\u00865×\n\u0014s \u0007©X\u000bèu·\u0096\u0006Æ\u009e|j8Î\nÛsL7¯S\"\u008fÒê0;¦x6\u0010Á±4\u001b\u0003ø^}P«sé/¢TKò<;%¾\u008dSg\u0080¨±\u0082TWUµØW\u0003\u0083jÐê\u009f\u0019Æ%\u0007^ß\u008a\rØ1Ò\n´X?ûÙÕn\u0000rc\u0006Âlåò\u0019J";
      int var10 = "\u0003\u001cHÀë¾®j*òº©\u0005Ädhc\u0011,¥\u008b}\u0089á\u001c¹\u0018\taº(.\u0099\u008aâxÄ\u009cÄ%\u0013Újë\u008d%q\u00adð=})\u0003\u009c,.ô\u000bÏßTÎü\u0000¶\u0083\u0011u@\u000fz«\u0086æÌd\u00996ó\u0013\f\u009c\u0094Áiü\u00865×\n\u0014s \u0007©X\u000bèu·\u0096\u0006Æ\u009e|j8Î\nÛsL7¯S\"\u008fÒê0;¦x6\u0010Á±4\u001b\u0003ø^}P«sé/¢TKò<;%¾\u008dSg\u0080¨±\u0082TWUµØW\u0003\u0083jÐê\u009f\u0019Æ%\u0007^ß\u008a\rØ1Ò\n´X?ûÙÕn\u0000rc\u0006Âlåò\u0019J"
         .length();
      char var7 = '\b';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var12;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var12 % 7) {
                     case 0 -> 95;
                     case 1 -> 83;
                     case 2 -> 22;
                     case 3 -> 110;
                     case 4 -> 89;
                     case 5 -> 70;
                     default -> 113;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var12;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var50;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[12];
                     long[] var4 = new long[24];
                     int var1 = 0;
                     String var2 = "î\u0006:¬\u0016\u001dT1k:M\bî]\u000fpÄ-\"Ò¡\u0092\u001dF\u0004m·¿$` à\\\u0084õ\u009cðÂÍ\u000fêî¦\u000e&0¨õÂRý\u0090³\u0082ù\u0092>,5\t\u0090ÊpÄ\u000f[\u000f>èÛ\u0093\u001f\u007fÞ\u0018©\u009e£Ó\u0013 zY\u001d õ_ÁìWw^þFk³ë\u0089ÞKOýëO\u009e)\u0007\u009e\u001aè\u0099êÎ\u008ab\u008f\u0084/\u0089\u001f\u0014\t\u0083jg\u0005v¢\u0011)þÀ÷^Ò_ô,¼\u0085UºBÇ9p\u000eûeIávÿ8ë·\u009f£{÷K\u00107\u009a\u0019sh.»#q¼õk0ý";
                     int var3 = "î\u0006:¬\u0016\u001dT1k:M\bî]\u000fpÄ-\"Ò¡\u0092\u001dF\u0004m·¿$` à\\\u0084õ\u009cðÂÍ\u000fêî¦\u000e&0¨õÂRý\u0090³\u0082ù\u0092>,5\t\u0090ÊpÄ\u000f[\u000f>èÛ\u0093\u001f\u007fÞ\u0018©\u009e£Ó\u0013 zY\u001d õ_ÁìWw^þFk³ë\u0089ÞKOýëO\u009e)\u0007\u009e\u001aè\u0099êÎ\u008ab\u008f\u0084/\u0089\u001f\u0014\t\u0083jg\u0005v¢\u0011)þÀ÷^Ò_ô,¼\u0085UºBÇ9p\u000eûeIávÿ8ë·\u009f£{÷K\u00107\u009a\u0019sh.»#q¼õk0ý"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var28 = var1++;
                        long var39 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var13;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[24];
                                    B = new String[]{
                                       a(472114140 + 26009, 472114140 + 25300, (int)var13),
                                       a(472114140 + 26015, 472114140 + 19773, (int)var13),
                                       a(472114140 + 26011, -472114140 + -((char)-27175), (int)var13)
                                    };
                                    k = new String[]{
                                       a(472114140 + 26017, 472114140 + 15886, (int)var13),
                                       a(472114140 + 26010, 472114140 + 18215, (int)var13),
                                       a(472114140 + 26014, 472114140 + 25545, (int)var13)
                                    };
                                    C = new String[]{
                                       a(472114140 + 26012, 472114140 + 23054, (int)var13),
                                       a(472114140 + 26016, -472114140 + -((char)-29500), (int)var13),
                                       a(472114140 + 26019, -472114140 + -12686, (int)var13)
                                    };
                                    N = new float[][]{
                                       {0.0F, 0.05F, 0.0F, 0.0F, 0.745F, 0.0F},
                                       {0.0F, 0.06F, 0.0F, 0.0F, 0.86F, 0.0F},
                                       {-0.03F, 0.37F, 0.0F, -0.83F, 0.15F, 0.0F}
                                    };
                                    g = new float[][]{{0.065F, 0.215F}, {0.07F, 0.235F}, {0.07F, 0.36F}};
                                    L = new KnifeModels.Model[B.length][4];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "Fï×\u0018ýnCÒW\u0019Pî\t\u0091BR";
                                 var3 = "Fï×\u0018ýnCÒW\u0019Pî\t\u0091BR".length();
                                 var0 = 0;
                           }

                           int var30 = var0;
                           var0 += 8;
                           var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var28 = var1++;
                           var39 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var50;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "î\u000fã\u0003\u0006\f\u008d*\u0099J\u0094";
                  var10 = "î\u000fã\u0003\u0006\f\u008d*\u0099J\u0094".length();
                  var7 = 4;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 29467) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 111;
            case 1 -> 235;
            case 2 -> 31;
            case 3 -> 217;
            case 4 -> 152;
            case 5 -> 45;
            case 6 -> 198;
            case 7 -> 199;
            case 8 -> 126;
            case 9 -> 184;
            case 10 -> 140;
            case 11 -> 168;
            case 12 -> 242;
            case 13 -> 60;
            case 14 -> 122;
            case 15 -> 153;
            case 16 -> 240;
            case 17 -> 33;
            case 18 -> 182;
            case 19 -> 201;
            case 20 -> 166;
            case 21 -> 24;
            case 22 -> 162;
            case 23 -> 14;
            case 24 -> 251;
            case 25 -> 137;
            case 26 -> 220;
            case 27 -> 21;
            case 28 -> 102;
            case 29 -> 53;
            case 30 -> 139;
            case 31 -> 20;
            case 32 -> 63;
            case 33 -> 216;
            case 34 -> 165;
            case 35 -> 90;
            case 36 -> 236;
            case 37 -> 156;
            case 38 -> 85;
            case 39 -> 161;
            case 40 -> 71;
            case 41 -> 130;
            case 42 -> 233;
            case 43 -> 34;
            case 44 -> 146;
            case 45 -> 212;
            case 46 -> 145;
            case 47 -> 232;
            case 48 -> 241;
            case 49 -> 9;
            case 50 -> 66;
            case 51 -> 255;
            case 52 -> 15;
            case 53 -> 160;
            case 54 -> 40;
            case 55 -> 163;
            case 56 -> 3;
            case 57 -> 197;
            case 58 -> 191;
            case 59 -> 54;
            case 60 -> 86;
            case 61 -> 121;
            case 62 -> 81;
            case 63 -> 243;
            case 64 -> 89;
            case 65 -> 219;
            case 66 -> 77;
            case 67 -> 246;
            case 68 -> 171;
            case 69 -> 193;
            case 70 -> 129;
            case 71 -> 202;
            case 72 -> 26;
            case 73 -> 244;
            case 74 -> 0;
            case 75 -> 135;
            case 76 -> 227;
            case 77 -> 59;
            case 78 -> 51;
            case 79 -> 56;
            case 80 -> 39;
            case 81 -> 94;
            case 82 -> 19;
            case 83 -> 189;
            case 84 -> 74;
            case 85 -> 252;
            case 86 -> 210;
            case 87 -> 149;
            case 88 -> 118;
            case 89 -> 99;
            case 90 -> 76;
            case 91 -> 78;
            case 92 -> 253;
            case 93 -> 208;
            case 94 -> 112;
            case 95 -> 55;
            case 96 -> 158;
            case 97 -> 48;
            case 98 -> 154;
            case 99 -> 68;
            case 100 -> 109;
            case 101 -> 28;
            case 102 -> 113;
            case 103 -> 108;
            case 104 -> 37;
            case 105 -> 97;
            case 106 -> 204;
            case 107 -> 183;
            case 108 -> 95;
            case 109 -> 32;
            case 110 -> 12;
            case 111 -> 1;
            case 112 -> 87;
            case 113 -> 151;
            case 114 -> 106;
            case 115 -> 138;
            case 116 -> 224;
            case 117 -> 72;
            case 118 -> 234;
            case 119 -> 214;
            case 120 -> 4;
            case 121 -> 203;
            case 122 -> 192;
            case 123 -> 11;
            case 124 -> 50;
            case 125 -> 190;
            case 126 -> 84;
            case 127 -> 169;
            case 128 -> 188;
            case 129 -> 91;
            case 130 -> 57;
            case 131 -> 174;
            case 132 -> 185;
            case 133 -> 13;
            case 134 -> 218;
            case 135 -> 186;
            case 136 -> 16;
            case 137 -> 127;
            case 138 -> 98;
            case 139 -> 254;
            case 140 -> 250;
            case 141 -> 107;
            case 142 -> 30;
            case 143 -> 195;
            case 144 -> 180;
            case 145 -> 132;
            case 146 -> 46;
            case 147 -> 58;
            case 148 -> 25;
            case 149 -> 73;
            case 150 -> 196;
            case 151 -> 164;
            case 152 -> 136;
            case 153 -> 245;
            case 154 -> 157;
            case 155 -> 177;
            case 156 -> 179;
            case 157 -> 96;
            case 158 -> 230;
            case 159 -> 41;
            case 160 -> 248;
            case 161 -> 22;
            case 162 -> 239;
            case 163 -> 147;
            case 164 -> 222;
            case 165 -> 155;
            case 166 -> 65;
            case 167 -> 134;
            case 168 -> 75;
            case 169 -> 47;
            case 170 -> 178;
            case 171 -> 200;
            case 172 -> 187;
            case 173 -> 7;
            case 174 -> 88;
            case 175 -> 82;
            case 176 -> 5;
            case 177 -> 67;
            case 178 -> 150;
            case 179 -> 148;
            case 180 -> 6;
            case 181 -> 170;
            case 182 -> 27;
            case 183 -> 43;
            case 184 -> 237;
            case 185 -> 2;
            case 186 -> 119;
            case 187 -> 117;
            case 188 -> 69;
            case 189 -> 209;
            case 190 -> 105;
            case 191 -> 120;
            case 192 -> 93;
            case 193 -> 42;
            case 194 -> 249;
            case 195 -> 80;
            case 196 -> 8;
            case 197 -> 62;
            case 198 -> 133;
            case 199 -> 228;
            case 200 -> 49;
            case 201 -> 103;
            case 202 -> 205;
            case 203 -> 64;
            case 204 -> 61;
            case 205 -> 83;
            case 206 -> 175;
            case 207 -> 223;
            case 208 -> 167;
            case 209 -> 221;
            case 210 -> 125;
            case 211 -> 207;
            case 212 -> 176;
            case 213 -> 211;
            case 214 -> 247;
            case 215 -> 173;
            case 216 -> 104;
            case 217 -> 143;
            case 218 -> 70;
            case 219 -> 231;
            case 220 -> 131;
            case 221 -> 226;
            case 222 -> 116;
            case 223 -> 206;
            case 224 -> 123;
            case 225 -> 23;
            case 226 -> 159;
            case 227 -> 38;
            case 228 -> 36;
            case 229 -> 229;
            case 230 -> 29;
            case 231 -> 114;
            case 232 -> 128;
            case 233 -> 144;
            case 234 -> 18;
            case 235 -> 181;
            case 236 -> 44;
            case 237 -> 110;
            case 238 -> 172;
            case 239 -> 225;
            case 240 -> 213;
            case 241 -> 17;
            case 242 -> 35;
            case 243 -> 92;
            case 244 -> 101;
            case 245 -> 10;
            case 246 -> 215;
            case 247 -> 52;
            case 248 -> 238;
            case 249 -> 115;
            case 250 -> 124;
            case 251 -> 141;
            case 252 -> 100;
            case 253 -> 142;
            case 254 -> 79;
            default -> 194;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16214;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static record l(int X, int Q, int E, int C, int a, int N, int U) {
      public int steel() {
         return this.X;
      }

      public int edge() {
         return this.Q;
      }

      public int temper() {
         return this.E;
      }

      public int fitting() {
         return this.C;
      }

      public int wrap() {
         return this.a;
      }

      public int under() {
         return this.N;
      }

      public int accent() {
         return this.U;
      }
   }
}
