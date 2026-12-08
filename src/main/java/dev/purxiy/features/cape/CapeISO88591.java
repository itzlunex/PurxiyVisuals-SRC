package dev.purxiy.features.cape;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_572;
import net.minecraft.class_7833;
import net.minecraft.class_4587.class_4665;

public final class CapeISO88591 {
   private static final int u;
   private static final float x = 2.0F;
   private static final float C = 0.004166667F;
   private static final float[] U;
   private static final float[] a;
   private static long z;
   private static float G;
   private static boolean J;
   private static final float[] F;
   private static final float[] f;
   private static final float[] E;
   private static final float[] R;
   private static final long[] b;
   private static final Integer[] c;

   private CapeISO88591() {
   }

   public static boolean active() {
      return CapePipeline2.X.flowing();
   }

   public static void submit(class_572<class_10055> var0, class_10055 var1, class_4587 var2, class_11659 var3, int var4, int var5) {
      long var6 = 23954421094631L;
      long var8 = var6 ^ 129900155911766L;
      long var10 = var6 ^ 108711533982044L;
      long var12 = var6 ^ 18252202546125L;
      long var14 = var6 ^ 94594531558806L;
      Y(var8, var1);
      F(var10);
      var0.method_17087(var1);
      var2.method_22903();
      var0.method_63512().method_22703(var2);
      var0.field_3391.method_22703(var2);
      var2.method_46416(0.0F, 0.0F, 0.125F);
      float var16 = (float)Math.toRadians((double)(var1.field_53538 / 2.0F));
      var2.method_22907(class_7833.field_40718.rotation(var16));
      var2.method_22907(class_7833.field_40716.rotation(-var16));
      var3.method_73483(var2, class_12249.method_75982(CapePipeline2.J), (var3x, var4x) -> {
         long var5x = var12 ^ 131794414581523L;
         K(var3x, var5x, var4x, var4);
      });
      var3.method_73483(var2, class_12249.method_76014(CapePipeline2.l), (var3x, var4x) -> {
         long var5x = var14 ^ 54206417117512L;
         K(var3x, var5x, var4x, var4);
      });
      var2.method_22909();
   }
   private static void Y(long var0, class_10055 var2) {
      long var24 = 0L;
      int var29 = 0;
      byte var3;
      long var4;
      float var22;
      label162: {
         var4 = System.nanoTime();
         var3 = 0;
         long var10000 = z;
         if (var3 == 0) {
            long var10001 = 0L;
            if (var0 > 1L) {
               if (z == 0L) {
                  var22 = 0.0F;
                  break label162;
               }

               var10000 = var4;
               var10001 = z;
            }

            var10000 -= var10001;
         }

         var22 = (float)var10000 / 1.0E9F;
      }

      float var6;
      label154: {
         label153: {
            label165: {
               var6 = var22;
               int var23 = var3;
               if (var0 >= 0L) {
                  if (var3 != 0) {
                     break label153;
                  }

                  var24 = z;
                  if (var0 <= 0L) {
                     break label165;
                  }

                  long var39;
                  var23 = (var39 = z - 0L) == 0L ? 0 : (var39 < 0L ? -1 : 1);
               }

               if (var23 != 0) {
                  var22 = var6;
                  if (var3 != 0) {
                     break label154;
                  }

                  if (var6 < 5.0E-4F) {
                     return;
                  }
               }

               var24 = var4;
            }

            z = var24;
         }

         var22 = (float)Math.toRadians((double)(6.0F + var2.field_53537 / 2.0F + var2.field_53536));
      }

      float var7;
      label178: {
         var7 = var22;
         byte var26 = ((J) ? (byte)1 : (byte)0);
         if (var3 == 0) {
            label134:
            if (J) {
               var22 = var6;
               if (var3 != 0) {
                  break label178;
               }

               float var32 = 0.5F;
               if (var0 >= 0L) {
                  if (var6 > 0.5F) {
                     break label134;
                  }

                  var22 = (var7 - 0.15F) / 0.9F;
                  var32 = 0.0F;
               }

               var22 = Math.clamp(var22, var32, 1.0F);
               break label178;
            }

            var26 = 0;
         }

         int var8 = var26;

         label119:
         while (true) {
            int var33 = 32463;
            long var10002 = 2692115805420739716L ^ var0;
            if (var8 < 8) {
               float[] var28 = U;
               var33 = var8;
               if (var0 >= 0L) {
                  U[var8] = var7;
                  if (var3 != 0) {
                     break;
                  }

                  var28 = a;
                  var33 = var8;
               }

               var28[var33] = 0.0F;
               var8++;
               if (var3 == 0) {
                  continue;
               }
            }

            while (var0 <= 0L) {
               if (true) {
                  return;
               }

               a[var8] = 0.0F;
               var8++;
               if (var3 == 0) {
                  continue label119;
               }
            }

            J = true;
            break;
         }

         return;
      }

      float var20 = var22;
      var6 = Math.min(var6, 0.1F);
      float var9 = var6;

      while (var9 > 1.0E-5F) {
         float var10 = Math.min(0.004166667F, var9);
         G += var10;
         int var11 = 0;

         label94: {
            while (true) {
               int var35 = 32463;
               long var37 = 2692115805420739716L ^ var0;
               if (var11 < 8) {
                  var29 = var11;
                  if (var0 <= 0L) {
                     break label94;
                  }

                  float var12 = (float)var11 / 7.0F;
                  if (var3 != 0) {
                     break;
                  }

                  float var13 = var11 == 0 ? var7 : U[var11 - 1];
                  float var14 = var7 * (0.96F + 0.28F * var12 * var20) * 0.45F + var13 * 0.55F;
                  float var15 = (0.012F + 0.07F * var20) * (float)Math.sin((double)(G * (4.2F + 5.0F * var20) - (float)var11 * 0.85F)) * var12;
                  long var40;
                  int var30 = (var40 = var0 - 1L) == 0L ? 0 : (var40 < 0L ? -1 : 1);
                  float var16 = 0.018F * (float)Math.sin((double)(G * 1.3F + (float)var11 * 0.4F)) * (1.0F - var20) * var12;
                  var14 += var15 + var16;
                  float var17 = 22.0F - 12.0F * var12;
                  float var18 = var17 * var17 * (var14 - U[var11]) - 1.44F * var17 * a[var11];
                  a[var11] = a[var11] + var18 * var10;
                  if (var30 > 0) {
                     float[] var31 = U;
                     if (var3 == 0) {
                        label84: {
                           var35 = var11;
                           float var38 = U[var11];
                           float[] var10003 = a;
                           int var10004 = var11;
                           if (var0 > 0L) {
                              U[var11] = var38 + a[var11] * var10;
                              if (var11 <= 0) {
                                 break label84;
                              }

                              var31 = U;
                              var35 = var11;
                              var38 = U[var11];
                              var10003 = U;
                              var10004 = var11 - 1;
                           }

                           var31[var35] = Math.max(var38, var10003[var10004] - 0.3F);
                        }

                        var31 = U;
                     }

                     var31[var11] = Math.clamp(U[var11], -0.15F, 1.5F);
                  }

                  var11++;
                  if (var3 == 0) {
                     continue;
                  }
               }

               if (var0 >= 1L) {
                  var9 -= 0.004166667F;
               }
               break;
            }

            var29 = var3;
         }

         if (var29 != 0) {
            break;
         }
      }
   }
   private static void F(long var0) {
      float var5 = 0.0F;
      F[0] = 0.0F;
      byte var2 = 0;
      f[0] = 0.0F;
      int var3 = 0;

      int var10000;
      label75:
      while (true) {
         short var10001 = 21616;
         long var10002 = 7738465265876334899L ^ var0;
         if (var3 < 8) {
            F[var3 + 1] = F[var3] + 2.0F * (float)Math.cos((double)U[var3]);
         } else if (var0 > 1L) {
            var3 = 0;
            var10000 = var3;
            break;
         }

         do {
            var10000 = var2;
            if (var0 < 1L) {
               break label75;
            }

            if (var2 != 0) {
               var10000 = var3;
               break label75;
            }

            f[var3 + 1] = f[var3] + 2.0F * (float)Math.sin((double)U[var3]);
            var3++;
            if (var2 == 0) {
               continue label75;
            }
         } while (var0 <= 1L);

         var3 = 0;
         var10000 = var3;
         break;
      }

      while (true) {
         short var6 = 32463;
         if (var0 >= 1L) {
            long var10 = 2692103591948899214L ^ var0;
            if (var10000 <= 8) {
               var10000 = var3;
               var6 = var2;
            } else {
               if (var0 > 0L) {
                  return;
               }

               var10000 = var3;
               var6 = var2;
            }
         }

         while (true) {
            label54: {
               if (var0 > 1L) {
                  if (var6 == 0) {
                     if (var10000 == 0) {
                        var5 = U[0];
                        break label54;
                     }

                     var10000 = var3;
                     var6 = 32463;
                     long var11 = 2692103591948899214L ^ var0;
                     var6 = 8;
                  } else {
                     var6 = 32463;
                     long var12 = 2692103591948899214L ^ var0;
                     var6 = 8;
                  }
               }

               if (var10000 == var6) {
                  var6 = 19710;
                  long var13 = 3878797516412051899L ^ var0;
                  var5 = U[7];
               } else {
                  var5 = (U[var3 - 1] + U[var3]) / 2.0F;
               }
            }

            float var4 = var5;
            E[var3] = -((float)Math.sin((double)var4));
            R[var3] = (float)Math.cos((double)var4);
            var3++;
            if (var2 == 0) {
               var10000 = var3;
               break;
            }

            if (var0 > 0L) {
               return;
            }

            var10000 = var3;
            var6 = var2;
         }
      }
   }

   private static void K(class_4665 var0, long var1, class_4588 var3, int var4) {
      long var5 = var1 ^ 124047405649137L;
      int var8 = 0;
      boolean var7 = false;

      while (true) {
         short var10001 = 32463;
         long var10002 = 2692097523077105164L ^ var1;
         if (var8 < 8) {
            int var9 = var8 + 1;
            boolean var10000 = var7;
            float var10 = 1.0F + (float)var8 * 2.0F;
            float var11 = 1.0F + (float)var9 * 2.0F;
            if (var1 >= 0L) {
               s(var0, var3, var4, var8, var9, 1.0F, -5.0F, 11.0F, 5.0F, 1.0F, var10, 1.0F);
               s(var0, var3, var4, var8, var9, 0.0F, 5.0F, 22.0F, -5.0F, 12.0F, var10, -1.0F);
               Z(var0, var3, var4, var8, var9, 5.0F, 1.0F, 1.0F, 0.0F, 0.0F, var10, var11, 1.0F);
               Z(var0, var3, var4, var8, var9, -5.0F, 0.0F, 12.0F, 1.0F, 11.0F, var10, var11, -1.0F);
               if (var7) {
                  break;
               }

               var8++;
               var10000 = var7;
            }

            if (!var10000) {
               continue;
            }
         }

         if (var1 >= 1L) {
            k(var0, var3, var4, 0, 11.0F, 1.0F, var5, 1.0F, 0.0F, -1.0F);
            short var10003 = 32463;
            long var10004 = 2692097523077105164L ^ var1;
            k(var0, var3, var4, 8, 21.0F, 11.0F, var5, 1.0F, 0.0F, 1.0F);
         }
         break;
      }
   }

   private static void s(
      class_4665 var0, class_4588 var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = var10 + 2.0F;
      H(var0, var1, var2, var6, var3, var5, var7, var10, 0.0F, E[var3] * var11, R[var3] * var11);
      H(var0, var1, var2, var8, var3, var5, var9, var10, 0.0F, E[var3] * var11, R[var3] * var11);
      H(var0, var1, var2, var8, var4, var5, var9, var12, 0.0F, E[var4] * var11, R[var4] * var11);
      H(var0, var1, var2, var6, var4, var5, var7, var12, 0.0F, E[var4] * var11, R[var4] * var11);
   }

   private static void Z(
      class_4665 var0,
      class_4588 var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      H(var0, var1, var2, var5, var3, var6, var7, var10, var12, 0.0F, 0.0F);
      H(var0, var1, var2, var5, var3, var8, var9, var10, var12, 0.0F, 0.0F);
      H(var0, var1, var2, var5, var4, var8, var9, var11, var12, 0.0F, 0.0F);
      H(var0, var1, var2, var5, var4, var6, var7, var11, var12, 0.0F, 0.0F);
   }

   private static void k(class_4665 var0, class_4588 var1, int var2, int var3, float var4, float var5, long var6, float var8, float var9, float var10) {
      class_4665 var15 = null;
      class_4588 var16 = null;
      int var17 = 0;
      float var13;
      float var14;
      label35: {
         short var10001 = 17148;
         long var10002 = 587400979836565197L ^ var6;
         int var12 = Math.min(var3, 7);
         var13 = (float)Math.cos((double)U[var12]) * var10;
         byte var11 = 0;
         var14 = (float)Math.sin((double)U[var12]) * var10;
         int var10000 = var11;
         if (var6 >= 0L) {
            if (var11 != 0) {
               break label35;
            }

            float var18;
            var10000 = (var18 = var10 - 0.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
         }

         float var10003;
         int var10004;
         float var10005;
         float var10006;
         float var10007;
         float var10008;
         float var10009;
         label26: {
            label25: {
               if (var6 > 0L) {
                  if (var10000 >= 0) {
                     break label25;
                  }

                  var15 = var0;
                  var16 = var1;
                  var17 = var2;
                  var10003 = -5.0F;
                  var10004 = var3;
                  var10005 = 0.0F;
                  var10006 = var4;
                  var10007 = var9;
                  var10008 = 0.0F;
                  var10009 = var13;
                  if (var6 < 0L) {
                     break label26;
                  }

                  H(var0, var1, var2, -5.0F, var3, 0.0F, var4, var9, 0.0F, var13, var14);
                  var10000 = var11;
                  H(var0, var1, var2, 5.0F, var3, 0.0F, var5, var9, 0.0F, var13, var14);
                  H(var0, var1, var2, 5.0F, var3, 1.0F, var5, var8, 0.0F, var13, var14);
                  H(var0, var1, var2, -5.0F, var3, 1.0F, var4, var8, 0.0F, var13, var14);
               }

               if (var10000 == 0) {
                  return;
               }
            }

            H(var0, var1, var2, -5.0F, var3, 1.0F, var4, var8, 0.0F, var13, var14);
            H(var0, var1, var2, 5.0F, var3, 1.0F, var5, var8, 0.0F, var13, var14);
            var15 = var0;
            var16 = var1;
            var17 = var2;
            var10003 = 5.0F;
            var10004 = var3;
            var10005 = 0.0F;
            var10006 = var5;
            var10007 = var9;
            var10008 = 0.0F;
            var10009 = var13;
         }

         H(var15, var16, var17, var10003, var10004, var10005, var10006, var10007, var10008, var10009, var14);
      }

      H(var0, var1, var2, -5.0F, var3, 0.0F, var4, var9, 0.0F, var13, var14);
   }

   private static void H(
      class_4665 var0, class_4588 var1, int var2, float var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      float var11 = F[var4] + var5 * E[var4];
      float var12 = f[var4] + var5 * R[var4];
      var1.method_56824(var0, var3 / 16.0F, var11 / 16.0F, var12 / 16.0F)
         .method_39415(-1)
         .method_22913(var6 / 64.0F, var7 / 32.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(var2)
         .method_60831(var0, var8, var9, var10);
   }

   static {
      long var0 = 94966692534088L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "uIéö\rÌ\u00adu\u0080òìE¬`F\u0004¸NFòª'\u0087È";
      int var5 = "uIéö\rÌ\u00adu\u0080òìE¬`F\u0004¸NFòª'\u0087È".length();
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
            long var15 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var15;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[5];
                     short var9 = 5567;
                     u = 8;
                     U = new float[8];
                     a = new float[8];
                     F = new float[9];
                     f = new float[9];
                     E = new float[9];
                     R = new float[9];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var15;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "ê\u009df± '\u0091J\u0089¢\u000b\u0096L\u000e\u001fO";
                  var5 = "ê\u009df± '\u0091J\u0089¢\u000b\u0096L\u000e\u001fO".length();
                  var2 = 0;
            }

            int var11 = var2;
            var2 += 8;
            var7 = var4.substring(var11, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

}
