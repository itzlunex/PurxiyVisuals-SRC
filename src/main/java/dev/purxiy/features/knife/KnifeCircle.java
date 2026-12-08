package dev.purxiy.features.knife;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifeCircle {
   private static final float D = 22.0F;
   static final KnifeCircle.n[] H;
   private static final int K;
   public static final float u = 0.16F;
   public static final float M = 0.03F;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private KnifeCircle() {
   }

   static float arc(
      KnifeCircle.q var0, KnifeCircle.Inner_u var1, float var2, float var3, float var4, float var5, Vector3f var6, Vector3f var7, float var8, float var9, float var10, KnifeCircle.e var11
   ) {
      int var12 = Math.max(2, (int)Math.ceil((double)(Math.abs(var3 - var2) / 22.0F)));
      float var13 = var0.S;
      float var14 = var13;
      Vector3f var15 = new Vector3f();
      Vector3f var16 = new Vector3f();
      Vector3f var17 = new Vector3f();
      Vector3f var18 = new Vector3f();
      float var19 = Math.signum(var3 - var2);

      for (int var20 = 1; var20 <= var12; var20++) {
         float var21 = (float)var20 / (float)var12;
         float var22 = var2 + (var3 - var2) * var21;
         var18.set(var6).lerp(var7, var21);
         var1.round(var18, var8, var22, var15);
         var15.z = var15.z - var9 * (float)Math.sin(Math.PI * (double)var21);
         var1.direction(var22, var4 + (var5 - var4) * var21, var16);
         var1.onward(var22, var17).mul(var19);
         float var23 = var13 + var10 * var11.time(var21);
         var0.at(var23, var15, var16, var17);
         if (Math.abs(var21 - 0.5F) < 0.5F / (float)var12 + 1.0E-4F && var14 == var13) {
            var14 = var23;
         }
      }

      return var14;
   }

   public static KnifeClip.u flow(KnifeClip.h var0, Random var1, KnifeCircle.x var2, dev.purxiy.features.knife.KnifeISO885912 var3, KnifeCircle.m var4, boolean var5) {
      long var6 = 140185962395573L;
      long var8 = var6 ^ 86666621423361L;
      long var10 = var6 ^ 133727684682572L;
      KnifeCircle.r var12 = new KnifeCircle.r(var0);

      for (int var13 = 0; var13 < 12; var13++) {
         KnifeCircle.n var14 = var4.D;
         KnifeClip.u var15 = x(var12, var1, var10, var2, var3, var4, var5);
         if (clearance(var15, var12) >= 0.19F) {
            return var15;
         }

         var4.D = var14;
      }

      KnifeCircle.q var16 = new KnifeCircle.q(var12);
      var16.pose(0.0F, var3, false);
      float[] var17 = z(var16, var1, var8, var12);
      var16.pose(var16.S + var12.time(0.3F), var3, true);
      return var16.build("circle", -1.0F, -1.0F, -1.0F, var17[0], var17[1], var16.S, var12.e);
   }

   private static KnifeClip.u x(KnifeCircle.r var0, Random var1, long var2, KnifeCircle.x var4, dev.purxiy.features.knife.KnifeISO885912 var5, KnifeCircle.m var6, boolean var7) {
      float[] var50 = null;
      float var51 = 0.0F;
      float var53 = 0.0F;
      long var8;
      long var10;
      long var12;
      int var14;
      int var15;
      int var16;
      long var17;
      long var19;
      long var23;
      long var25;
      long var27;
      boolean var34;
      String var35;
      KnifeCircle.q var36;
      int var10000;
      var8 = var2 ^ 38924104294948L;
      var10 = var2 ^ 43467516576186L;
      var12 = var2 ^ 26878953750665L;
      long var10001 = var2 ^ 73741087889045L;
      var14 = (int)((var2 ^ 73741087889045L) >>> 32);
      var15 = (int)((var2 ^ 73741087889045L) << 32 >>> 48);
      var16 = (int)(var10001 << 48 >>> 48);
      var17 = var2 ^ 91074147761196L;
      var19 = var2 ^ 60804960054349L;
      long var21 = var2 ^ 88526492408555L;
      var23 = var2 ^ 27754948850096L;
      var25 = var2 ^ 106769903104232L;
      var27 = var2 ^ 22623743574471L;
      var35 = l(var0, var1, var4, var21, var6, var7);
      var34 = false;
      var6.played(var35);
      var36 = new KnifeCircle.q(var0);
      var36.pose(0.0F, var5, false);
      byte var39 = -1;
      var10000 = var35.hashCode();
      label152:
      if (!var34) {
         switch (var10000) {
            case 98882:
               int var54 = 1901694630 + 23071;
               var10000 = ((var35.equals("cut")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 0;
               if (!var34) {
                  break;
               }
            case 94843278:
               int var55 = 1901694630 + 23087;
               int var68 = 1901694630 - 746;
               int var79 = (int)var2;
               var10000 = ((var35.equals("combo")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 1;
               if (!var34) {
                  break;
               }
            case 3536962:
               int var56 = 1901694630 + 23099;
               int var69 = 1901694630 + 20318;
               int var80 = (int)var2;
               var10000 = ((var35.equals("spin")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 2;
               if (!var34) {
                  break;
               }
            case 96505999:
               int var57 = 1901694630 + 23085;
               int var70 = -1901694630 + -25286;
               int var81 = (int)var2;
               var10000 = ((var35.equals("eight")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 3;
               if (!var34) {
                  break;
               }
            case 97520651:
               int var58 = 1901694630 + 23066;
               int var71 = -1901694630 + -18560;
               int var82 = (int)var2;
               var10000 = ((var35.equals("flick")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 4;
               if (!var34) {
                  break;
               }
            case -318277445:
               int var59 = 1901694630 + 23084;
               int var72 = 1901694630 + 24049;
               int var83 = (int)var2;
               var10000 = ((var35.equals("present")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               var39 = 5;
               if (!var34) {
                  break;
               }
            case -874427304:
               int var60 = 1901694630 + 23081;
               int var73 = 1901694630 + 23732;
               int var84 = (int)var2;
               var10000 = ((var35.equals("thrust")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               short var44 = 4323;
               var10001 = 7915668863437956596L ^ var2;
               var39 = 6;
               if (!var34) {
                  break;
               }
            case 3202466:
               int var62 = 1901694630 + 23097;
               int var74 = 1901694630 + 26040;
               int var85 = (int)var2;
               var10000 = ((var35.equals("high")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 == 0) {
                  break;
               }

               short var45 = 12545;
               var10001 = 170589224324056094L ^ var2;
               var39 = 7;
               if (!var34) {
                  break;
               }
            case -339967584:
               int var64 = 1901694630 + 23082;
               int var75 = -1901694630 + -12984;
               int var86 = (int)var2;
               var10000 = ((var35.equals("shoulder")) ? 1 : 0);
               if (var34) {
                  break label152;
               }

               if (var10000 != 0) {
                  short var46 = 17509;
                  var10001 = 6355267081246159227L ^ var2;
                  var39 = 8;
               }
         }

         var10000 = var39;
      }
      float[] var37 = switch (var10000) {
         case 0 -> X(var8, var36, var1, var0, var6, 1);
         case 1 -> {
            float var89;
            int var10005 = (var89 = var1.nextFloat() - 0.3F) == 0.0F ? 0 : (var89 < 0.0F ? -1 : 1);
            if (!var34) {
               var10005 = var10005 < 0 ? 1 : 0;
            }

            int var29 = 2 + var10005;
            yield X(var8, var36, var1, var0, var6, var29);
         }
         case 2 -> x(var36, var1, var12, var0, var4);
         case 3 -> B(var36, var14, var15, var1, var0, var16);
         case 4 -> L(var36, var17, var1, var0);
         case 5 -> F(var36, var1, var0, var23);
         case 6 -> W(var27, var36, var1, var0);
         case 7 -> n(var36, var25, var1, var0, var6);
         case 8 -> h(var10, var36, var1, var0);
         default -> z(var36, var1, var19, var0);
      };
      float var38 = var37[0];
      float var43 = var37[1];
      float var90;
      var10000 = (var90 = var36.k - 0.99F) == 0.0F ? 0 : (var90 < 0.0F ? -1 : 1);
      if (!var34) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      label102: {
         label163: {
            int var40 = var10000;
            int var76 = 4323;
            long var87 = 7915668863437956596L ^ var2;
            var36.left(var5.R[6], false);
            var36.pose(var36.S + var0.time(0.3F + 0.08F * var1.nextFloat()), var5, true);
            var10000 = var40;
            if (!var34) {
               label98: {
                  if (var40 != 0) {
                     var50 = var5.R;
                     if (var34) {
                        break label98;
                     }

                     short var66 = 4323;
                     long var77 = 7915668863437956596L ^ var2;
                     if (var5.R[6] > 0.5F) {
                        int var67 = 1901694630 + 23073;
                        var76 = -1901694630 + -1826;
                        int var88 = (int)var2;
                        var36.sound("grip", 0.55F, 1.0F);
                     }
                  }

                  var50 = var37;
               }

               if (var34) {
                  break label163;
               }

               var10000 = var50.length;
            }

            if (var10000 <= 2) {
               var51 = -1.0F;
               break label102;
            }

            var50 = var37;
         }

         var51 = var50[2];
      }

      float var41;
      label86: {
         var41 = var51;
         float[] var52 = var37;
         if (!var34) {
            if (var37.length <= 3) {
               var53 = -1.0F;
               break label86;
            }

            var52 = var37;
         }

         var53 = var52[3];
      }

      float var42 = var53;
      return var36.build(var35, -1.0F, var41, var42, var38, var43, var36.S, var0.e);
   }

   private static String l(KnifeCircle.r var0, Random var1, KnifeCircle.x var2, long var3, KnifeCircle.m var5, boolean var6) {
      float var24 = 0.0F;
      int var25 = 0;
      boolean var26 = false;
      boolean var7;
      String[] var8;
      float[] var20;
      label131: {
         short var10001 = 30874;
         long var10002 = 6961791829316736869L ^ var3;
         String[] var30 = new String[10];
         var30[0] = "cut";
         var30[1] = "combo";
         var30[2] = "spin";
         var30[3] = "eight";
         var30[4] = "flick";
         var30[5] = "present";
         short var10003 = 4323;
         long var83 = 7915721104569990943L ^ var3;
         var30[6] = "thrust";
         var10003 = 15979;
         long var85 = 5640425429365248410L ^ var3;
         var30[7] = "high";
         var10003 = 3024;
         long var87 = 8065555680586654754L ^ var3;
         var30[8] = "shoulder";
         var10003 = 2595;
         long var89 = 8222327252573414869L ^ var3;
         var30[9] = "circle";
         var8 = var30;
         var7 = false;
         int var10000 = var2.ordinal();
         if (!var7) {
            switch (var10000) {
               case 0:
                  short var23 = 15084;
                  long var34 = 4293037024872060188L ^ var3;
                  var20 = new float[]{3.0F, 2.0F, 2.0F, 1.0F, 1.2F, 0.7F, 0.0F, 0.0F, 0.0F, 0.0F};
                  short var52 = 4323;
                  long var74 = 7915721104569990943L ^ var3;
                  var20[6] = 0.8F;
                  short var53 = 12545;
                  long var75 = 170676628554931957L ^ var3;
                  var20[7] = 0.8F;
                  short var54 = 17509;
                  long var76 = 6355178577302596496L ^ var3;
                  var20[8] = 1.0F;
                  short var55 = 21511;
                  long var77 = 2434058645898378228L ^ var3;
                  var20[9] = 0.6F;
                  break label131;
               case 1:
                  short var22 = 15084;
                  long var33 = 4293037024872060188L ^ var3;
                  var20 = new float[]{2.0F, 1.0F, 2.6F, 0.4F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
                  short var48 = 4323;
                  long var70 = 7915721104569990943L ^ var3;
                  var20[6] = 1.0F;
                  short var49 = 12545;
                  long var71 = 170676628554931957L ^ var3;
                  var20[7] = 0.4F;
                  short var50 = 17509;
                  long var72 = 6355178577302596496L ^ var3;
                  var20[8] = 1.2F;
                  short var51 = 21511;
                  long var73 = 2434058645898378228L ^ var3;
                  var20[9] = 0.3F;
                  break label131;
               case 2:
                  short var21 = 15084;
                  long var32 = 4293037024872060188L ^ var3;
                  var20 = new float[]{1.0F, 0.4F, 1.0F, 0.5F, 1.2F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F};
                  short var44 = 4323;
                  long var66 = 7915721104569990943L ^ var3;
                  var20[6] = 0.4F;
                  short var45 = 12545;
                  long var67 = 170676628554931957L ^ var3;
                  var20[7] = 0.8F;
                  short var46 = 17509;
                  long var68 = 6355178577302596496L ^ var3;
                  var20[8] = 0.8F;
                  short var47 = 21511;
                  long var69 = 2434058645898378228L ^ var3;
                  var20[9] = 1.4F;
                  break label131;
               case 3:
                  short var19 = 15084;
                  long var31 = 4293037024872060188L ^ var3;
                  var10000 = 10;
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }

         var20 = new float[var10000];
         var20[0] = 1.0F;
         var20[1] = 1.6F;
         var20[2] = 2.4F;
         var20[3] = 1.6F;
         var20[4] = 1.4F;
         var20[5] = 1.4F;
         short var40 = 4323;
         long var62 = 7915721104569990943L ^ var3;
         var20[6] = 0.6F;
         short var41 = 12545;
         long var63 = 170676628554931957L ^ var3;
         var20[7] = 1.2F;
         short var42 = 17509;
         long var64 = 6355178577302596496L ^ var3;
         var20[8] = 0.8F;
         short var43 = 21511;
         long var65 = 2434058645898378228L ^ var3;
         var20[9] = 0.6F;
      }

      float[] var9 = var20;
      float[] var10 = new float[var8.length];
      float var11 = 0.0F;
      int var12 = 0;

      while (true) {
         if (var12 < var8.length) {
            var24 = var9[var12] * var0.weight(var8[var12], 1.0F);
            if (var7) {
               break;
            }

            float var13;
            var13 = var24;
            var25 = var12;
            label117:
            if (!var7) {
               if (var12 != 0) {
                  var25 = var12;
                  if (var7) {
                     break label117;
                  }

                  if (var12 != 1) {
                     var25 = var12;
                     if (var7) {
                        break label117;
                     }

                     if (var12 != 3) {
                        var25 = var12;
                        if (var7) {
                           break label117;
                        }

                        short var35 = 4323;
                        long var56 = 7915721104569990943L ^ var3;
                        if (var12 != 6) {
                           var25 = var12;
                           if (var7) {
                              break label117;
                           }

                           var35 = 12545;
                           var56 = 170676628554931957L ^ var3;
                           if (var12 != 7) {
                              var25 = 0;
                              break label117;
                           }
                        }
                     }
                  }
               }

               var25 = 1;
            }

            int var14 = var25;
            var26 = var6;
            label99:
            if (!var7) {
               if (!var6) {
                  var26 = ((var14) != 0);
                  if (var7) {
                     break label99;
                  }

                  if (var14 != 0) {
                     var13 = 0.0F;
                  }
               }

               var26 = ((var5.recently(var8[var12])) != 0);
            }

            int var15;
            float var38;
            label92: {
               var15 = ((var26) ? 1 : 0);
               int var37 = ((var8[var12].equals(var5.z[0])) ? 1 : 0);
               if (!var7) {
                  if (var37 != 0) {
                     var38 = 0.15F;
                     break label92;
                  }

                  var37 = var15;
               }

               var38 = var37 > 0 ? 0.6F : 1.0F;
            }

            float var27 = var13 * var38;
            if (!var7) {
               var13 = var27;
               if (var15 >= 2) {
                  var13 = 0.0F;
               }

               var10[var12] = var13;
               var27 = var11 + var13;
            }

            var11 = var27;
            var12++;
            if (!var7) {
               continue;
            }
         }

         var24 = var11;
         break;
      }

      if (!var7) {
         if (var24 <= 0.0F) {
            String var29;
            if (var6) {
               int var28 = -545513340 + -11862;
               int var39 = -545513340 + -21900;
               int var58 = (int)var3;
               var29 = "cut";
            } else {
               var29 = a(-545513340 + -11898, -545513340 + -23445, (int)var3);
            }

            return var29;
         }

         var24 = var1.nextFloat() * var11;
      }

      float var16 = var24;
      int var18 = 0;

      while (var18 < var8.length) {
         var16 -= var10[var18];
         if (!var7) {
            if (var16 <= 0.0F) {
               return var8[var18];
            }

            var18++;
         }

         if (var7) {
            break;
         }
      }

      return var8[var8.length - 1];
   }

   private static float[] X(long var0, KnifeCircle.q var2, Random var3, KnifeCircle.r var4, KnifeCircle.m var5, int var6) {
      float var8 = -1.0F;
      boolean var7 = false;
      float var9 = -1.0F;
      float var10 = -1.0F;
      int var11 = 0;

      while (var11 < var6) {
         Vector3f var10003 = var2.aim(new Vector3f());
         int var10004 = var11;
         if (!var7) {
            var10004 = var11 == 0 ? 1 : 0;
         }

         KnifeCircle.n var12 = next(var3, var4, var5, var10003, (var10004 != 0));
         int var10005 = var11;
         if (!var7) {
            var10005 = var11 == 0 ? 1 : 0;
         }

         float[] var13 = cut(var2, var3, var4, var12, false, (var10005 != 0), 1.0F);
         boolean var10000 = var7;
         if (var0 >= 1L) {
            if (!var7) {
               if (var11 == 0) {
                  var8 = var13[0];
                  var9 = var13[1];
               }

               var10 = var13[2];
               var11++;
            }

            var10000 = var7;
         }

         if (var10000) {
            break;
         }
      }

      float var14 = var2.S;
      D(var2, var4, 0.1F);
      return new float[]{var8, var14, var9, var10};
   }

   static KnifeCircle.n next(Random var0, KnifeCircle.r var1, KnifeCircle.m var2, Vector3f var3, boolean var4) {
      float[] var5 = new float[H.length];
      float var6 = 0.0F;
      float var7 = screenAngle(var3);

      for (int var8 = 0; var8 < H.length; var8++) {
         KnifeCircle.n var9 = H[var8];
         float var10 = var1.weight(var9);
         if (var9 == var2.D) {
            var10 *= 0.08F;
         }

         if (!Float.isNaN(var7) && !var4) {
            float var11 = screenAngle(var9.plane().direction(var9.from(), var9.tilt(), new Vector3f()));
            float var12 = Float.isNaN(var11) ? 90.0F : Math.abs(wrap(var11 - var7));
            var10 *= (float)Math.exp((double)(-var12 * var12 / 6050.0F)) + 0.04F;
         }

         var5[var8] = var10;
         var6 += var10;
      }

      float var13 = var0.nextFloat() * var6;

      for (int var14 = 0; var14 < H.length; var14++) {
         var13 -= var5[var14];
         if (var13 <= 0.0F) {
            var2.D = H[var14];
            return H[var14];
         }
      }

      var2.D = H[0];
      return H[0];
   }

   static float[] cut(KnifeCircle.q var0, Random var1, KnifeCircle.r var2, KnifeCircle.n var3, boolean var4, boolean var5, float var6) {
      float var9 = var3.sense();
      float var10 = var3.from() + N(var1, var3.spread());
      float var11 = var3.to() + N(var1, var3.spread());
      float var12 = (var3.tilt() + N(var1, var3.tiltSpread())) * var2.G;
      float var13 = var2.Z * (0.92F + 0.16F * var1.nextFloat());
      Vector3f var14 = new Vector3f(var2.m).add(var3.x(), var3.y(), var3.z()).add(N(var1, 0.025F), N(var1, 0.02F), N(var1, 0.02F));
      Vector3f var15 = new Vector3f(var14).add(N(var1, 0.02F), N(var1, 0.02F), 0.0F);
      float var16 = var2.N * var13;
      float var17 = Math.abs(var11 - var10);
      float var18 = var2.time((var4 ? 0.125F : 0.19F) * (float)Math.sqrt((double)(var17 / 150.0F)) * (0.92F + 0.16F * var1.nextFloat())) / var6;
      float var19 = 10.0F + 6.0F * var1.nextFloat();
      Vector3f var20 = new Vector3f();
      Vector3f var21 = new Vector3f();
      Vector3f var22 = new Vector3f();
      float var23 = var10 - var9 * var19;
      var3.plane().round(var14, var16, var23, var20);
      var3.plane().direction(var23, var12, var21);
      var3.plane().onward(var23, var22).mul(var9);
      float var24 = var4 ? 0.0F : var0.S + var2.time(var5 ? 0.2F + 0.07F * var1.nextFloat() : 0.11F + 0.04F * var1.nextFloat()) / var6;
      var0.at(var24, var20, var21, var22);
      var0.sound("swish", var4 ? 1.0F : 0.5F + 0.2F * var1.nextFloat(), (var4 ? 1.0F : 1.06F) + N(var1, 0.06F));
      float var25 = arc(var0, var3.plane(), var23, var11, var12, var12 + N(var1, 4.0F), var14, var15, var16, 0.06F * var13, var18, KnifeCircle.e.F);
      var0.stop();
      return new float[]{var24, var24, var0.S + 0.015F, var25};
   }

   private static void D(KnifeCircle.q var0, KnifeCircle.r var1, float var2) {
      Vector3f var3 = var0.hand(new Vector3f());
      Vector3f var4 = var0.aim(new Vector3f());
      Vector3f var5 = var0.lead(new Vector3f()).mul(var1.D);
      var3.fma(0.006F, var5);
      var4.fma(0.05F, var5).normalize();
      var0.at(var0.S + var1.time(var2), var3, var4, var5);
   }

   private static float[] x(KnifeCircle.q var0, Random var1, long var2, KnifeCircle.r var4, KnifeCircle.x var5) {
      long var6 = var2 ^ 85372386783896L;
      float[] var10002 = new float[3];
      var10002[0] = var4.weight("spin.front", 1.0F);
      var10002[1] = var4.weight("spin.side", 0.8F);
      var10002[2] = var4.weight("spin.low", 0.5F);
      int var9 = v(var1, var6, var10002);
      boolean var8 = false;
      Vector3f var10;
      Vector3f var11;
      switch (var9) {
         case 0:
            var10 = new Vector3f(0.13F, -0.17F, -0.6F);
            var11 = new Vector3f(0.2F + N(var1, 0.12F), 0.1F + N(var1, 0.1F), 1.0F);
            if (!var8) {
               break;
            }
         case 1:
            var10 = new Vector3f(0.3F, -0.26F, -0.62F);
            var11 = new Vector3f(0.94F, N(var1, 0.12F), -0.34F + N(var1, 0.1F));
            if (!var8) {
               break;
            }
         default:
            var10 = new Vector3f(0.12F, -0.4F, -0.64F);
            var11 = new Vector3f(N(var1, 0.12F), 0.9F, 0.45F);
      }

      float var12;
      float var10000;
      label64: {
         label63: {
            float var10001;
            label73: {
               var10.add(N(var1, 0.025F), N(var1, 0.02F), N(var1, 0.02F)).mul(var4.Z, 1.0F, 1.0F);
               var11.normalize();
               var12 = var1.nextBoolean() ? 1.0F : -1.0F;
               if (var5 != KnifeCircle.x.a) {
                  var10000 = var1.nextFloat();
                  var10001 = 0.35F;
                  if (var8) {
                     break label73;
                  }

                  if (!(var10000 < 0.35F)) {
                     break label63;
                  }
               }

               var10000 = var4.x;
               if (var8) {
                  break label64;
               }

               var10001 = 1.6F;
            }

            if (var10000 >= var10001) {
               var10000 = 2.0F;
               break label64;
            }
         }

         var10000 = 1.0F;
      }

      float var13 = var10000;
      Vector3f var14 = var0.aim(new Vector3f());
      Vector3f var28 = var14.fma(-var14.dot(var11), var11);
      if (!var8) {
         if (var14.lengthSquared() < 0.05F) {
            var14.set(0.0F, 1.0F, 0.0F).fma(-var11.y, var11);
         }

         var14.normalize();
         var28 = new Vector3f();
      }

      Vector3f var15 = var28;
      Vector3f var16 = new Vector3f();
      Quaternionf var17 = new Quaternionf();
      var0.left(0.0F, false);
      var16.set(var11).cross(var14).mul(var12);
      float var18 = var0.S + var4.time(0.14F + 0.04F * var1.nextFloat());
      var0.at(var18, var10, var14, var16);
      float var19 = var4.x * (0.88F + 0.24F * var1.nextFloat());
      float var20 = var4.time(var13 / var19 * 1.18F);
      int var21 = (int)Math.ceil((double)(var13 * 360.0F / 22.0F));
      Vector3f var22 = new Vector3f();
      float var23 = 0.012F + 0.01F * var1.nextFloat();
      int var24 = 1;

      while (true) {
         if (var24 <= var21) {
            float var25 = (float)var24 / (float)var21;
            var10000 = var12;
            if (var8) {
               break;
            }

            float var26 = var12 * var13 * 360.0F * var25;
            var17.rotationAxis((float)Math.toRadians((double)var26), var11);
            var17.transform(var15.set(var14));
            var16.set(var11).cross(var15).mul(var12);
            var22.set(var16).mul(-var23 * (float)Math.sin(Math.PI * (double)var25)).add(var10);
            if (!var8) {
               var0.at(var18 + var20 * KnifeCircle.e.k.time(var25), var22, var15, var16);
               if (var24 % Math.max(1, var21 / (int)(var13 * 2.0F)) == 0) {
                  int var30 = 1327739100 + (char)-18572;
                  int var31 = 1327739100 + (char)-14872;
                  var0.sound("swish", 0.32F + 0.1F * var1.nextFloat(), 1.18F + N(var1, 0.06F));
               }

               var24++;
            }

            if (!var8) {
               continue;
            }
         }

         var0.stop();
         var10000 = var0.S;
         break;
      }

      float var27 = var10000;
      D(var0, var4, 0.08F);
      return new float[]{var18, var27};
   }

   private static float[] B(KnifeCircle.q var0, int var1, int var2, Random var3, KnifeCircle.r var4, int var5) {
      long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      float var9 = var4.Z * (0.9F + 0.2F * var3.nextFloat());
      float var10 = var4.N * var9;
      float var11 = 0.07F * var9;
      Vector3f var12 = new Vector3f(var4.m).add(N(var3, 0.02F), 0.03F + N(var3, 0.02F), -0.02F);
      Vector3f var13 = new Vector3f(var12).add(var11, 0.02F, 0.0F);
      Vector3f var14 = new Vector3f(var12).add(-var11, 0.02F, 0.0F);
      Vector3f var15 = new Vector3f(var12).add(var11 * 0.6F, -0.05F, -0.02F);
      Vector3f var16 = new Vector3f(var12).add(-var11 * 0.6F, -0.05F, -0.02F);
      float var17 = 18.0F + N(var3, 5.0F);
      float var18 = var4.time(0.26F + 0.06F * var3.nextFloat());
      Vector3f var19 = new Vector3f();
      Vector3f var20 = new Vector3f();
      Vector3f var21 = new Vector3f();
      boolean var8 = false;
      KnifeCircle.Inner_u.p.round(var13, var10, 62.0F, var19);
      KnifeCircle.Inner_u.p.direction(62.0F, var17, var20);
      KnifeCircle.Inner_u.p.onward(62.0F, var21);
      float var22 = var0.S + var4.time(0.22F);
      var0.at(var22, var19, var20, var21);
      var0.sound(a(1577165310 - (char)-7246, 1577034240 + (char)-296, (int)var6), 0.5F, 1.05F);
      float var29;
      int var10000 = (var29 = var3.nextFloat() - 0.4F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
      if (!var8) {
         var10000 = var10000 < 0 ? 2 : 1;
      }

      int var23 = var10000;
      int var25 = 0;

      while (true) {
         if (var25 < var23) {
            if (var8) {
               break;
            }

            arc(var0, KnifeCircle.Inner_u.p, 62.0F, 212.0F, var17, var17, var13, var16, var10, 0.05F * var9, var18, var25 == 0 ? KnifeCircle.e.n : KnifeCircle.e.f);
            boolean var27 = var8;
            if (var1 >= 0) {
               var0.sound(a(1577165310 - (char)-7246, 1577034240 + (char)-296, (int)var6), 0.45F, 1.0F);
               if (!var8) {
                  label42: {
                     KnifeCircle.q var28 = var0;
                     KnifeCircle.Inner_u var10001 = KnifeCircle.Inner_u.p;
                     float var10002 = 212.0F;
                     float var10003 = -32.0F;
                     float var10004 = var17;
                     if (var2 >= 0) {
                        arc(var0, KnifeCircle.Inner_u.p, 212.0F, -32.0F, var17, var17, var16, var15, var10, 0.03F, var18 * 1.45F, KnifeCircle.e.n);
                        var0.sound(a(1577165310 - (char)-7246, 1577034240 + (char)-296, (int)var6), 0.45F, 1.1F);
                        if (var25 >= var23 - 1) {
                           break label42;
                        }

                        var28 = var0;
                        var10001 = KnifeCircle.Inner_u.p;
                        var10002 = -32.0F;
                        var10003 = 62.0F;
                        var10004 = var17;
                     }

                     arc(var28, var10001, var10002, var10003, var10004, var17, var15, var13, var10, 0.0F, var18 * 0.7F, KnifeCircle.e.N);
                     var0.sound(a(1577165310 - (char)-7246, 1577034240 + (char)-296, (int)var6), 0.45F, 1.05F);
                  }

                  var25++;
               }

               var27 = var8;
            }

            if (!var27) {
               continue;
            }
         }

         if (var1 >= 0) {
            var0.stop();
         }
         break;
      }

      float var26 = var0.S;
      D(var0, var4, 0.08F);
      return new float[]{var22, var26, var22, var26};
   }

   private static float[] L(KnifeCircle.q var0, long var1, Random var3, KnifeCircle.r var4) {
      boolean var5 = false;
      boolean var6 = var3.nextFloat() < 0.7F;
      float var7 = var6 ? 1.0F : -1.0F;
      float var8 = var4.Z;
      Vector3f var9 = new Vector3f();
      Vector3f var10 = new Vector3f();
      Vector3f var11 = new Vector3f();
      var0.left(0.0F, false);
      var9.set(0.15F + 0.03F * var7, -0.15F, -0.48F).mul(var8, 1.0F, 1.0F).add(N(var3, 0.02F), N(var3, 0.02F), 0.0F);
      float var12 = var6 ? 72.0F : 108.0F;
      KnifeCircle.Inner_u.p.direction(var12 + N(var3, 8.0F), -6.0F, var10);
      KnifeCircle.Inner_u.p.onward(var12, var11).mul(-var7);
      float var13 = var0.S + var4.time(0.17F + 0.05F * var3.nextFloat());
      var0.at(var13, var9, var10, var11);
      float var14 = var6 ? -42.0F + N(var3, 10.0F) : 222.0F + N(var3, 10.0F);
      Vector3f var15 = new Vector3f(var6 ? 0.25F : 0.02F, -0.31F, -0.53F).mul(var8, 1.0F, 1.0F);
      float var16 = arc(var0, KnifeCircle.Inner_u.p, var12, var14, -6.0F, 28.0F, var9, var15, 0.0F, 0.0F, var4.time(0.085F), KnifeCircle.e.f);
      var0.stop();
      var0.sound("flick", 0.7F, 1.0F + N(var3, 0.06F));
      float var17 = var0.S;
      Vector3f var18 = var0.hand(new Vector3f());
      Vector3f var19 = var0.aim(new Vector3f());
      Vector3f var20 = var0.lead(new Vector3f()).mul(var4.D);
      var19.fma(-0.12F, var20).normalize();
      var0.at(var0.S + var4.time(0.07F), var18, var19, var20);
      var0.at(var0.S + var4.time(0.22F + 0.1F * var3.nextFloat()), var18, var19, var20);
      return new float[]{var13, var0.S, var13, var17};
   }

   private static float[] F(KnifeCircle.q var0, Random var1, KnifeCircle.r var2, long var3) {
      Vector3f var6 = new Vector3f(0.13F, -0.2F, -0.46F).add(N(var1, 0.02F), N(var1, 0.02F), N(var1, 0.02F));
      Vector3f var7 = new Vector3f(-0.95F, 0.16F + N(var1, 0.08F), -0.3F + N(var1, 0.08F)).normalize();
      boolean var5 = false;
      float var8 = var1.nextBoolean() ? 1.0F : -1.0F;
      Vector3f var9 = new Vector3f(0.0F, var8, 0.0F).fma(-var7.y * var8, var7).normalize();
      var0.left(0.0F, false);
      float var10 = var0.S + var2.time(0.3F);
      var0.at(var10, var6, var7, var9);
      int var10001 = 1115929980 + 23551;
      var0.sound("swish", 0.3F, 1.25F);
      Quaternionf var11 = new Quaternionf();
      float var10000 = 30.0F + 15.0F * var1.nextFloat();
      var10001 = ((var1.nextBoolean()) ? 1 : 0);
      if (!var5) {
         var10001 = var10001 != 0 ? 1 : -1;
      }

      float var12 = var10000 * (float)var10001;
      Vector3f var13 = new Vector3f();
      var11.rotationAxis((float)Math.toRadians((double)var12), var7).transform(var13.set(var9));
      var0.at(var0.S + var2.time(0.45F), new Vector3f(var6).add(0.0F, 0.008F, 0.0F), var7, var13);
      var10001 = 1115929980 + 23530;
      var0.fx("glint");
      var11.rotationAxis((float)Math.toRadians((double)(-var12 * 0.5F)), var7).transform(var13.set(var9));
      var0.at(var0.S + var2.time(0.42F), var6, var7, var13);
      return new float[]{var10, var0.S};
   }

   private static float[] W(long var0, KnifeCircle.q var2, Random var3, KnifeCircle.r var4) {
      long var5 = var0 ^ 65702227875257L;
      Vector3f var8 = new Vector3f(0.17F, -0.3F, -0.56F).add(N(var3, 0.02F), N(var3, 0.02F), 0.0F);
      boolean var7 = false;
      Vector3f var9 = new Vector3f(0.09F, -0.25F, -0.8F).add(N(var3, 0.03F), N(var3, 0.02F), 0.0F);
      Vector3f var10 = new Vector3f(-0.6F + N(var3, 0.15F), 0.38F + N(var3, 0.1F), -2.6F);
      Vector3f var11 = new Vector3f(var10).sub(var8).normalize();
      Vector3f var12 = x(var11, var5, new Vector3f());
      float var13 = var2.S + var4.time(0.17F);
      var2.at(var13, var8, var11, var12);
      float var22;
      int var10000 = (var22 = var3.nextFloat() - 0.35F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
      if (!var7) {
         var10000 = var10000 < 0 ? 2 : 1;
      }

      int var14 = var10000;
      float var15 = -1.0F;
      int var16 = 0;

      while (true) {
         if (var16 < var14) {
            KnifeCircle.q var17 = var2;
            float var10001 = var2.S + var4.time(0.09F);
            Vector3f var10002 = var9;
            if (!var7) {
               var2.at(var10001, var9, var11, var12).stop();
               int var20 = -244707690 - -((char)-9592);
               int var21 = -244707690 - -((char)-5900);
               var2.sound("swish", 0.55F, 1.2F + N(var3, 0.05F));
               float var23;
               var10000 = (var23 = var15 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               if (var7) {
                  break;
               }

               if (var10000 < 0) {
                  var15 = var2.S;
               }

               var2.at(var2.S + var4.time(0.1F), new Vector3f(var9).add(0.0F, 0.0F, 0.012F), var11, var12);
               var17 = var2;
               var10001 = var2.S + var4.time(0.16F);
               var10002 = var8;
            }

            var17.at(var10001, var10002, var11, var12);
            var16++;
            if (!var7) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var19 = new float[var10000];
      var19[0] = var13;
      var19[1] = var2.S;
      return var19;
   }

   private static float[] n(KnifeCircle.q var0, long var1, Random var3, KnifeCircle.r var4, KnifeCircle.m var5) {
      Vector3f var6 = new Vector3f(0.22F, -0.06F, -0.42F).add(N(var3, 0.02F), N(var3, 0.02F), 0.0F);
      Vector3f var7 = new Vector3f(-0.18F, 0.8F, 0.55F).normalize();
      Vector3f var8 = new Vector3f(0.0F, 0.55F, -0.8F);
      float var9 = var0.S + var4.time(0.28F);
      var0.at(var9, var6, var7, var8);
      var0.at(var0.S + var4.time(0.2F + 0.15F * var3.nextFloat()), new Vector3f(var6).add(0.0F, 0.008F, 0.0F), var7, var8);
      KnifeCircle.n[] var10001 = new KnifeCircle.n[2];
      short var10005 = 7999;
      long var10006 = 8925009971260971713L ^ var1;
      var10001[0] = H[6];
      var10001[1] = H[0];
      KnifeCircle.n var10 = var4.first(var10001);
      var5.D = var10;
      float[] var11 = cut(var0, var3, var4, var10, false, false, 0.9F);
      float var12 = var0.S;
      D(var0, var4, 0.1F);
      return new float[]{var9, var12, var11[1], var11[2]};
   }

   private static float[] h(long var0, KnifeCircle.q var2, Random var3, KnifeCircle.r var4) {
      Vector3f var5 = new Vector3f(0.3F, -0.3F, -0.46F).add(N(var3, 0.015F), N(var3, 0.015F), 0.0F);
      Vector3f var6 = new Vector3f(0.06F + N(var3, 0.06F), 0.94F, 0.3F).normalize();
      Vector3f var7 = new Vector3f(-0.3F, 0.0F, -0.95F);
      var2.left(0.0F, false);
      float var8 = var2.S + var4.time(0.34F);
      var2.at(var8, var5, var6, var7);
      var2.sound("swish", 0.35F, 0.95F);
      var2.at(var2.S + var4.time(0.45F + 0.4F * var3.nextFloat()), new Vector3f(var5).add(0.0F, -0.006F, 0.0F), var6, var7);
      float var9 = var2.S;
      float var10 = (float)Math.toDegrees(Math.atan2((double)var6.y, (double)(-var6.z)));
      Vector3f var11 = new Vector3f(var5).fma(-0.12F, KnifeCircle.Inner_u.M.round(new Vector3f(), 1.0F, var10, new Vector3f()));
      float var12 = 6.0F + N(var3, 8.0F);
      arc(
         var2,
         KnifeCircle.Inner_u.M,
         var10,
         var12,
         (float)Math.toDegrees(Math.asin((double)var6.x)),
         16.0F,
         var11,
         new Vector3f(0.13F, -0.31F, -0.52F),
         0.12F,
         0.03F,
         var4.time(0.3F),
         KnifeCircle.e.n
      );
      var2.sound("swish", 0.5F, 0.95F);
      var2.stop();
      return new float[]{var8, var2.S, var9, var2.S};
   }

   private static float[] z(KnifeCircle.q var0, Random var1, long var2, KnifeCircle.r var4) {
      int var24 = 0;
      long var5 = var2 ^ 26524640901171L;
      Vector3f var8 = var0.hand(new Vector3f()).add(0.0F, 0.02F, -0.03F);
      boolean var7 = false;
      Vector3f var9 = new Vector3f(-0.3F, 0.62F, -0.72F).normalize();
      Vector3f var10 = new Vector3f(1.0F, 0.0F, 0.0F).fma(-var9.x, var9).normalize();
      Vector3f var11 = new Vector3f(var9).cross(var10).normalize();
      float var12 = 0.16F + 0.08F * var1.nextFloat();
      float var13 = var1.nextBoolean() ? 1.0F : -1.0F;
      float var10000 = var1.nextFloat();
      if (!var7) {
         var10000 = var10000 < 0.5F ? 2.0F : 1.5F;
      }

      float var14 = var10000;
      Vector3f var15 = new Vector3f();
      Vector3f var16 = new Vector3f();
      float var17 = var0.S + var4.time(0.2F);
      var0.at(var17, var8, var9, x(var9, var5, var16));
      int var18 = (int)Math.ceil((double)(var14 * 360.0F / 30.0F));
      float var19 = var4.time(var14 * 0.48F);
      int var20 = 1;

      while (true) {
         if (var20 <= var18) {
            var24 = var20;
            if (var7) {
               break;
            }

            float var21 = (float)var20 / (float)var18;
            float var22 = (float)Math.toRadians((double)(var13 * var14 * 360.0F * var21));
            float var23 = Math.min(1.0F, Math.min(var21 * 4.0F, (1.0F - var21) * 4.0F + 0.25F));
            var15.set(var9).fma(var12 * var23 * (float)Math.cos((double)var22), var10).fma(var12 * var23 * (float)Math.sin((double)var22), var11).normalize();
            var0.at(var17 + var19 * KnifeCircle.e.n.time(var21), var8, var15, x(var15, var5, var16));
            var20++;
            if (!var7) {
               continue;
            }
         }

         var24 = 2;
         break;
      }

      float[] var25 = new float[var24];
      var25[0] = var17;
      var25[1] = var0.S;
      return var25;
   }

   public static KnifeClip.u attack(KnifeClip.h var0, Random var1, KnifeCircle.p var2, dev.purxiy.features.knife.KnifeISO885912 var3, dev.purxiy.features.knife.KnifeISO885912 var4, KnifeCircle.m var5) {
      long var6 = 65603342308501L;
      long var8 = var6 ^ 35590551260367L;
      KnifeCircle.r var10 = new KnifeCircle.r(var0);
      KnifeClip.u var11 = null;
      float var12 = -1.0F;

      for (int var13 = 0; var13 < 12; var13++) {
         KnifeClip.u var14 = O(var10, var1, var13 == 0 ? var2 : KnifeCircle.p.v, var8, var3, var4, var5);
         float var15 = clearance(var14, var10);
         if (var15 >= 0.19F) {
            return var14;
         }

         if (var15 > var12) {
            var11 = var14;
            var12 = var15;
         }
      }

      return var11;
   }

   private static KnifeClip.u O(KnifeCircle.r var0, Random var1, KnifeCircle.p var2, long var3, dev.purxiy.features.knife.KnifeISO885912 var5, dev.purxiy.features.knife.KnifeISO885912 var6, KnifeCircle.m var7) {
      KnifeCircle.q var9;
      KnifeCircle.n var11;
      label34: {
         var9 = new KnifeCircle.q(var0);
         boolean var8 = false;
         Vector3f var10 = var5.rotation(new Quaternionf()).transform(new Vector3f(0.0F, 1.0F, 0.0F));
         KnifeCircle.p var10000 = var2;
         if (!var8) {
            if (var2 == KnifeCircle.p.H) {
               KnifeCircle.n[] var10001 = new KnifeCircle.n[2];
               short var10005 = 4323;
               long var10006 = 7915648026596567383L ^ var3;
               var10001[0] = H[6];
               var10001[1] = H[0];
               var11 = var0.first(var10001);
               var7.D = var11;
               if (!var8) {
                  break label34;
               }
            }

            var10000 = var2;
         }

         if (var10000 == KnifeCircle.p.T) {
            var11 = var1.nextFloat() < 0.5F ? var0.first(H[4], H[1]) : var0.first(H[5], H[2]);
            var7.D = var11;
            if (!var8) {
               break label34;
            }
         }

         var11 = next(var1, var0, var7, var10, false);
      }

      float[] var12 = cut(var9, var1, var0, var11, true, false, var2 == KnifeCircle.p.H ? 0.85F : 1.0F);
      float var13 = var9.S;
      D(var9, var0, 0.11F);
      var9.pose(var9.S + var0.time(0.34F), var6, true);
      return var9.build(var11.name(), var12[3], var12[1], var12[2], 0.0F, var13, var13, 1.0F);
   }

   static float clearance(KnifeClip.u var0, KnifeCircle.r var1) {
      dev.purxiy.features.knife.KnifeISO885912 var2 = new dev.purxiy.features.knife.KnifeISO885912();
      Quaternionf var3 = new Quaternionf();
      Vector3f var4 = new Vector3f();
      Vector3f var5 = new Vector3f();
      Vector3f var6 = new Vector3f();
      float var7 = 99.0F;

      for (float var8 = 0.0F; var8 <= var0.E + 1.0E-4F; var8 += 0.004166667F) {
         var0.at(var8, var2);
         var2.rotation(var3);
         var2.position(var4);

         for (Vector3f var10 : var1.X) {
            var3.transform(var5.set(var10)).add(var4);
            var5.sub(var4);
            float var11 = Math.clamp(-var4.dot(var5) / Math.max(1.0E-8F, var5.lengthSquared()), 0.0F, 1.0F);
            var6.set(var4).fma(var11, var5);
            if (var6.z < -0.02F) {
               var7 = Math.min(var7, var6.length());
            }
         }
      }

      return var7;
   }

   static float screenAngle(Vector3f var0) {
      return var0.x * var0.x + var0.y * var0.y < 0.04F ? Float.NaN : (float)Math.toDegrees(Math.atan2((double)var0.y, (double)var0.x));
   }

   private static Vector3f x(Vector3f var0, long var1, Vector3f var3) {
      boolean var4 = false;
      Vector3f var10000 = var3;
      if (var1 > 0L) {
         var3.set(0.0F, -1.0F, 0.0F).fma(var0.y, var0);
         var10000 = var3;
      }

      if (var1 > 0L) {
         if (var10000.lengthSquared() < 1.0E-6F) {
            var3.set(0.0F, 0.0F, -1.0F);
         }

         var10000 = var3;
      }

      return var10000.normalize();
   }

   static float wrap(float var0) {
      float var1 = var0 % 360.0F;
      return var1 > 180.0F ? var1 - 360.0F : (var1 < -180.0F ? var1 + 360.0F : var1);
   }

   private static float N(Random var0, float var1) {
      return (var0.nextFloat() * 2.0F - 1.0F) * var1;
   }
   private static int v(Random var0, long var1, float... var3) {
      float var5 = 0.0F;
      float[] var6 = var3;
      int var7 = var3.length;
      int var8 = 0;
      boolean var4 = false;

      float var10000;
      label64: {
         float var10001;
         label63:
         while (true) {
            if (var8 < var7) {
               var10000 = var6[var8];
            } else {
               var10000 = var0.nextFloat();
               if (var1 >= 0L) {
                  var10001 = var5;
                  break;
               }
            }

            do {
               if (var1 <= 1L) {
                  break label64;
               }

               float var9 = var10000;
               var10000 = var5;
               var10001 = var9;
               if (var4) {
                  break label63;
               }

               var5 += var9;
               var8++;
               if (!var4) {
                  continue label63;
               }

               var10000 = var0.nextFloat();
            } while (var1 < 0L);

            var10001 = var5;
            break;
         }

         var10000 *= var10001;
      }

      float var10 = var10000;
      var7 = 0;

      int var15 = 0;
      label45:
      while (true) {
         if (var7 < var3.length) {
            var10 -= var3[var7];
         } else if (var1 > 1L) {
            var15 = var3.length - 1;
            break;
         }

         do {
            boolean var12 = var4;
            if (var1 >= 0L) {
               if (!var4) {
                  float var14;
                  int var13 = (var14 = var10 - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                  if (var4) {
                     return var13;
                  }

                  if (var13 <= 0) {
                     return var7;
                  }

                  var7++;
               }

               var12 = var4;
            }

            if (!var12) {
               continue label45;
            }
         } while (var1 <= 1L);

         var15 = var3.length - 1;
         break;
      }

      return var15;
   }
   static {
      long var13 = 14792326217447L;
      String[] var11 = new String[35];
      int var9 = 0;
      String var8 = "ü<\u007f\u0007W\t\u0010QU8W\u0012ì¥z\u0006Y\u0080u5i\t\t\u009dÀß;.\u0007\u0090ùi\u0006Æ¯\u0086Ð\u0017µ\u0003\u008b²)\b\\9Ú5\"ÜD\u009f\u0004ÄÍY÷\u0004Å\u0084ï\u0082\u0005áWÜj#\nÙïWÞ?¥¾q=ò\u0005\u008b\u0003&\u0088\u007f\u0005{Å.Zý\n@¾_Å\u0016¸ßLo\\\u0006\u0084Õ;¨¿\u007f\u0006\u008e\u001fzñ\u0097T\b\u0098\u001dB±1L&\u008d\n\u000f»]\u0099ú'\u0006!*ø\u0007Þ\u0007ã\u00adG\u0003Ñ\u0005( \u0088:y\u0004\u001c:¢i\u0005ÝÚú¹g\u0005¬\u001eTN-\u0006Ê\u008b5^B-\u0003e^ô\u0005#\u00843xÝ\b=ùð-ã¯|ý\b\u0015\u008bf¹ú«ßF\t®]iE|¢ÚM \u0005 1\u0089\bY\f m\u0018ÏÛÍ½H¬q»F\u0004ÇNÙç\u0007©a\ra\u009a\u009aj";
      int var10 = "ü<\u007f\u0007W\t\u0010QU8W\u0012ì¥z\u0006Y\u0080u5i\t\t\u009dÀß;.\u0007\u0090ùi\u0006Æ¯\u0086Ð\u0017µ\u0003\u008b²)\b\\9Ú5\"ÜD\u009f\u0004ÄÍY÷\u0004Å\u0084ï\u0082\u0005áWÜj#\nÙïWÞ?¥¾q=ò\u0005\u008b\u0003&\u0088\u007f\u0005{Å.Zý\n@¾_Å\u0016¸ßLo\\\u0006\u0084Õ;¨¿\u007f\u0006\u008e\u001fzñ\u0097T\b\u0098\u001dB±1L&\u008d\n\u000f»]\u0099ú'\u0006!*ø\u0007Þ\u0007ã\u00adG\u0003Ñ\u0005( \u0088:y\u0004\u001c:¢i\u0005ÝÚú¹g\u0005¬\u001eTN-\u0006Ê\u008b5^B-\u0003e^ô\u0005#\u00843xÝ\b=ùð-ã¯|ý\b\u0015\u008bf¹ú«ßF\t®]iE|¢ÚM \u0005 1\u0089\bY\f m\u0018ÏÛÍ½H¬q»F\u0004ÇNÙç\u0007©a\ra\u009a\u009aj"
         .length();
      char var7 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var36 = var23;
               int _vf_len_1 = var10003;
               char[] var46;
               int var10004;
               if (var10003 <= 1) {
                  var46 = var23;
                  var10004 = var12;
               } else {
                  var36 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var46 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var46[var10004] = (char)(var46[var10004] ^ switch (var12 % 7) {
                     case 0 -> 59;
                     case 1 -> 42;
                     case 2 -> 68;
                     case 3 -> 71;
                     case 4 -> 31;
                     case 5 -> 45;
                     default -> 103;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var46 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var46 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var53 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var53;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[35];
                     long[] var4 = new long[11];
                     int var1 = 0;
                     String var2 = "Jhßwti\u009bm~àÃ-\u008cXî\u0007¼zG÷_XÜ'sêÌèH\u0084U)áé®±÷Gáh\u008c\u0013®0\u007f;åã\u0004\u0096<có\u001f\u000b\bVº\u009b]M¢Ôßãì\u0010M\u001dñ@1";
                     int var3 = "Jhßwti\u009bm~àÃ-\u008cXî\u0007¼zG÷_XÜ'sêÌèH\u0084U)áé®±÷Gáh\u008c\u0013®0\u007f;åã\u0004\u0096<có\u001f\u000b\bVº\u009b]M¢Ôßãì\u0010M\u001dñ@1"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var30 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var30 = var1++;
                        long var42 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var54 = -1;

                        while (true) {
                           long var57 = var42 ^ var13;
                           switch (var54) {
                              case 0:
                                 var19[var30] = var57;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[11];
                                    short var20 = 809;
                                    K = 12;
                                    KnifeCircle.n[] var21 = new KnifeCircle.n[8];
                                    int var58 = 458876070 - (char)-24092;
                                    int var66 = -458876070 - -((char)-17911);
                                    var21[0] = new KnifeCircle.n("down_left", KnifeCircle.Inner_u.p, 58.0F, 214.0F, 9.0F, 16.0F, 7.0F, 0.0F, 0.0F, 0.0F, 1.2F);
                                    var58 = 458876070 - (char)-24110;
                                    var66 = 458876070 - (char)-7135;
                                    var21[1] = new KnifeCircle.n("rise_right", KnifeCircle.Inner_u.p, 214.0F, 42.0F, 9.0F, 18.0F, 7.0F, -0.02F, -0.02F, 0.0F, 1.0F);
                                    var58 = 458876070 - (char)-24105;
                                    var66 = 458876070 - (char)-25800;
                                    var21[2] = new KnifeCircle.n("down_right", KnifeCircle.Inner_u.p, 128.0F, -32.0F, 9.0F, 16.0F, 7.0F, -0.03F, 0.01F, 0.0F, 0.9F);
                                    var58 = 458876070 - (char)-24119;
                                    var66 = -458876070 - -((char)-30350);
                                    var21[3] = new KnifeCircle.n("rise_left", KnifeCircle.Inner_u.p, -34.0F, 138.0F, 9.0F, 18.0F, 7.0F, 0.02F, -0.03F, 0.0F, 0.8F);
                                    var58 = 458876070 - (char)-24150;
                                    var66 = -458876070 - -((char)-7871);
                                    var21[4] = new KnifeCircle.n("across_left", KnifeCircle.Inner_u.r, 6.0F, 178.0F, 8.0F, 16.0F, 6.0F, 0.0F, 0.05F, 0.04F, 1.0F);
                                    var58 = 458876070 - (char)-24090;
                                    var66 = 458876070 - (char)-29685;
                                    var21[5] = new KnifeCircle.n("across_right", KnifeCircle.Inner_u.r, 176.0F, 4.0F, 8.0F, 14.0F, 6.0F, 0.0F, 0.04F, 0.04F, 0.8F);
                                    var58 = 458876070 - (char)-24095;
                                    var66 = 458876070 - 29448;
                                    var21[6] = new KnifeCircle.n("overhead", KnifeCircle.Inner_u.M, 104.0F, -48.0F, 7.0F, 11.0F, 5.0F, -0.03F, 0.03F, 0.06F, 0.7F);
                                    var58 = 458876070 - (char)-24099;
                                    var66 = -458876070 - -((char)-26874);
                                    var21[7] = new KnifeCircle.n("rising", KnifeCircle.Inner_u.M, -44.0F, 92.0F, 7.0F, -12.0F, 5.0F, -0.03F, 0.0F, 0.06F, 0.5F);
                                    H = var21;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var57;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "2\u009cöó\u0006ÖOì1¾\u009f\u0082^\u0086§\u009a";
                                 var3 = "2\u009cöó\u0006ÖOì1¾\u009f\u0082^\u0086§\u009a".length();
                                 var0 = 0;
                           }

                           int var32 = var0;
                           var0 += 8;
                           var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var30 = var1++;
                           var42 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var53;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "àïKï\u000b É\u0018[Û_½\u0004 $«";
                  var10 = "àïKï\u000b É\u0018[Û_½\u0004 $«".length();
                  var7 = 4;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 15417) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 221;
            case 1 -> 145;
            case 2 -> 148;
            case 3 -> 249;
            case 4 -> 31;
            case 5 -> 8;
            case 6 -> 154;
            case 7 -> 208;
            case 8 -> 209;
            case 9 -> 153;
            case 10 -> 89;
            case 11 -> 44;
            case 12 -> 121;
            case 13 -> 190;
            case 14 -> 237;
            case 15 -> 222;
            case 16 -> 176;
            case 17 -> 223;
            case 18 -> 6;
            case 19 -> 247;
            case 20 -> 151;
            case 21 -> 64;
            case 22 -> 175;
            case 23 -> 230;
            case 24 -> 73;
            case 25 -> 179;
            case 26 -> 10;
            case 27 -> 2;
            case 28 -> 66;
            case 29 -> 32;
            case 30 -> 12;
            case 31 -> 36;
            case 32 -> 15;
            case 33 -> 37;
            case 34 -> 124;
            case 35 -> 21;
            case 36 -> 98;
            case 37 -> 58;
            case 38 -> 54;
            case 39 -> 168;
            case 40 -> 225;
            case 41 -> 245;
            case 42 -> 90;
            case 43 -> 50;
            case 44 -> 127;
            case 45 -> 49;
            case 46 -> 56;
            case 47 -> 218;
            case 48 -> 109;
            case 49 -> 238;
            case 50 -> 42;
            case 51 -> 86;
            case 52 -> 57;
            case 53 -> 108;
            case 54 -> 82;
            case 55 -> 118;
            case 56 -> 59;
            case 57 -> 134;
            case 58 -> 9;
            case 59 -> 11;
            case 60 -> 251;
            case 61 -> 142;
            case 62 -> 95;
            case 63 -> 137;
            case 64 -> 136;
            case 65 -> 141;
            case 66 -> 117;
            case 67 -> 184;
            case 68 -> 78;
            case 69 -> 198;
            case 70 -> 79;
            case 71 -> 1;
            case 72 -> 215;
            case 73 -> 55;
            case 74 -> 183;
            case 75 -> 83;
            case 76 -> 212;
            case 77 -> 129;
            case 78 -> 202;
            case 79 -> 84;
            case 80 -> 45;
            case 81 -> 14;
            case 82 -> 30;
            case 83 -> 107;
            case 84 -> 18;
            case 85 -> 94;
            case 86 -> 29;
            case 87 -> 187;
            case 88 -> 123;
            case 89 -> 241;
            case 90 -> 67;
            case 91 -> 253;
            case 92 -> 205;
            case 93 -> 120;
            case 94 -> 189;
            case 95 -> 227;
            case 96 -> 27;
            case 97 -> 93;
            case 98 -> 174;
            case 99 -> 22;
            case 100 -> 155;
            case 101 -> 138;
            case 102 -> 196;
            case 103 -> 186;
            case 104 -> 75;
            case 105 -> 125;
            case 106 -> 33;
            case 107 -> 91;
            case 108 -> 71;
            case 109 -> 201;
            case 110 -> 171;
            case 111 -> 40;
            case 112 -> 146;
            case 113 -> 255;
            case 114 -> 193;
            case 115 -> 199;
            case 116 -> 13;
            case 117 -> 39;
            case 118 -> 252;
            case 119 -> 76;
            case 120 -> 35;
            case 121 -> 28;
            case 122 -> 235;
            case 123 -> 97;
            case 124 -> 159;
            case 125 -> 231;
            case 126 -> 114;
            case 127 -> 170;
            case 128 -> 194;
            case 129 -> 99;
            case 130 -> 182;
            case 131 -> 101;
            case 132 -> 106;
            case 133 -> 164;
            case 134 -> 163;
            case 135 -> 162;
            case 136 -> 140;
            case 137 -> 244;
            case 138 -> 133;
            case 139 -> 156;
            case 140 -> 20;
            case 141 -> 26;
            case 142 -> 243;
            case 143 -> 214;
            case 144 -> 92;
            case 145 -> 234;
            case 146 -> 203;
            case 147 -> 53;
            case 148 -> 17;
            case 149 -> 147;
            case 150 -> 69;
            case 151 -> 105;
            case 152 -> 51;
            case 153 -> 43;
            case 154 -> 207;
            case 155 -> 200;
            case 156 -> 144;
            case 157 -> 135;
            case 158 -> 180;
            case 159 -> 68;
            case 160 -> 25;
            case 161 -> 81;
            case 162 -> 197;
            case 163 -> 139;
            case 164 -> 185;
            case 165 -> 126;
            case 166 -> 87;
            case 167 -> 166;
            case 168 -> 149;
            case 169 -> 158;
            case 170 -> 3;
            case 171 -> 60;
            case 172 -> 181;
            case 173 -> 34;
            case 174 -> 88;
            case 175 -> 254;
            case 176 -> 23;
            case 177 -> 52;
            case 178 -> 61;
            case 179 -> 70;
            case 180 -> 172;
            case 181 -> 226;
            case 182 -> 236;
            case 183 -> 248;
            case 184 -> 113;
            case 185 -> 240;
            case 186 -> 132;
            case 187 -> 80;
            case 188 -> 116;
            case 189 -> 74;
            case 190 -> 216;
            case 191 -> 24;
            case 192 -> 167;
            case 193 -> 165;
            case 194 -> 0;
            case 195 -> 122;
            case 196 -> 224;
            case 197 -> 115;
            case 198 -> 150;
            case 199 -> 130;
            case 200 -> 160;
            case 201 -> 157;
            case 202 -> 213;
            case 203 -> 46;
            case 204 -> 229;
            case 205 -> 232;
            case 206 -> 220;
            case 207 -> 48;
            case 208 -> 103;
            case 209 -> 143;
            case 210 -> 152;
            case 211 -> 250;
            case 212 -> 219;
            case 213 -> 191;
            case 214 -> 177;
            case 215 -> 96;
            case 216 -> 233;
            case 217 -> 204;
            case 218 -> 62;
            case 219 -> 85;
            case 220 -> 63;
            case 221 -> 100;
            case 222 -> 188;
            case 223 -> 161;
            case 224 -> 178;
            case 225 -> 228;
            case 226 -> 210;
            case 227 -> 110;
            case 228 -> 38;
            case 229 -> 217;
            case 230 -> 192;
            case 231 -> 128;
            case 232 -> 173;
            case 233 -> 16;
            case 234 -> 72;
            case 235 -> 206;
            case 236 -> 119;
            case 237 -> 242;
            case 238 -> 7;
            case 239 -> 246;
            case 240 -> 104;
            case 241 -> 4;
            case 242 -> 102;
            case 243 -> 195;
            case 244 -> 211;
            case 245 -> 169;
            case 246 -> 131;
            case 247 -> 77;
            case 248 -> 5;
            case 249 -> 239;
            case 250 -> 65;
            case 251 -> 112;
            case 252 -> 19;
            case 253 -> 111;
            case 254 -> 47;
            default -> 41;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8679;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static enum e {
      F(),
      n(),
      k(),
      f(),
      N;

      private static final long a;

      float speed(float var1) {
         return switch (this) {
            case F -> 0.22F + (float)Math.pow(Math.sin(Math.PI * Math.pow((double)var1, 0.85)), 1.2);
            case n -> 0.18F + (float)Math.sin(Math.PI * (double)var1);
            case k -> Math.min(1.0F, Math.min(0.35F + 2.6F * var1, 0.35F + 2.6F * (1.0F - var1)));
            case f -> 0.15F + (float)Math.cos((Math.PI / 2) * (double)var1);
            case N -> 0.15F + (float)Math.sin((Math.PI / 2) * (double)var1);
         };
      }

      float time(float var1) {
         long var2 = 19731116460417L;
         long var4 = var2 ^ 83596725192184L;
         return this.s(var1, var4) / this.s(1.0F, var4);
      }
      private float s(float var1, long var2) {
         int var5 = (int)a;
         float var6 = var1 / (float)var5;
         float var7 = 0.0F;
         int var8 = 0;
         boolean var4 = false;

         float var10000;
         label28:
         while (true) {
            if (var8 < var5) {
               var10000 = var7;
               if (var2 > 0L) {
                  if (var4) {
                     break;
                  }

                  var10000 = var7 + var6 / this.speed(((float)var8 + 0.5F) * var6);
               }

               var7 = var10000;
               var8++;
               if (!var4) {
                  continue;
               }
            }

            while (var2 <= 1L) {
               var8++;
               if (!var4) {
                  continue label28;
               }
            }

            var10000 = var7;
            break;
         }

         return var10000;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 123043025495966L;
         String[] var0 = new String[5];
         int var4 = 0;
         String var3 = "M\u0010]'\u0003G\u0004Z\u0002A\u001f";
         int var5 = "M\u0010]'\u0003G\u0004Z\u0002A\u001f".length();
         char var2 = 4;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var23;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var23 = var13;
                  int _vf_len_2 = var10003;
                  char[] var32;
                  int var10004;
                  if (var10003 <= 1) {
                     var32 = var13;
                     var10004 = var6;
                  } else {
                     var23 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var32 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var32[var10004] = (char)(var32[var10004] ^ switch (var6 % 7) {
                        case 0 -> 8;
                        case 1 -> 81;
                        case 2 -> 14;
                        case 3 -> 98;
                        case 4 -> 26;
                        case 5 -> 36;
                        default -> 117;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var32 = var23;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var32 = var23;
                        var10004 = var6;
                     }
                  }
               }

               String var39 = new String(var23).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var39;
                     if ((var10 += var2) >= var5) {
                        long var29 = -2133061954471483514L ^ var7;
                        byte var20 = -1;
                        a = var29;





                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var39;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "J\u001dA5\u0004M\u0007K,";
                     var5 = "J\u001dA5\u0004M\u0007K,".length();
                     var2 = 4;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static final class m {
      final String[] z = new String[3];
      @Nullable
      KnifeCircle.n D;

      void played(String var1) {
         System.arraycopy(this.z, 0, this.z, 1, this.z.length - 1);
         this.z[0] = var1;
      }

      int recently(String var1) {
         int var2 = 0;

         for (String var6 : this.z) {
            if (var1.equals(var6)) {
               var2++;
            }
         }

         return var2;
      }
   }

   static record n(String b, KnifeCircle.Inner_u i, float C, float G, float s, float q, float M, float j, float m, float Z, float t) {
      float sense() {
         return Math.signum(this.G - this.C);
      }

      public String name() {
         return this.b;
      }

      public KnifeCircle.Inner_u plane() {
         return this.i;
      }

      public float from() {
         return this.C;
      }

      public float to() {
         return this.G;
      }

      public float spread() {
         return this.s;
      }

      public float tilt() {
         return this.q;
      }

      public float tiltSpread() {
         return this.M;
      }

      public float x() {
         return this.j;
      }

      public float y() {
         return this.m;
      }

      public float z() {
         return this.Z;
      }

      public float weight() {
         return this.t;
      }
   }

   public static enum p {
      v(),
      H(),
      T;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "\b\rUh\u0016\u0013\u0004\u0019\u0011Hv\u0004\u0018\u000fNu";
         int var5 = "\b\rUh\u0016\u0013\u0004\u0019\u0011Hv\u0004\u0018\u000fNu".length();
         char var2 = 6;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 91;
                     case 1 -> 93;
                     case 2 -> 7;
                     case 3 -> 33;
                     case 4 -> 88;
                     case 5 -> 71;
                     default -> 94;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   static final class q {
      final KnifeCircle.r w;
      final List<Float> T = new ArrayList<>();
      final List<float[]> O = new ArrayList<>();
      final List<Boolean> Q = new ArrayList<>();
      final List<Boolean> L = new ArrayList<>();
      final List<KnifeClip.f> p = new ArrayList<>();
      float S;
      float k = 1.0F;
      private final Vector3f j = new Vector3f();
      private final Vector3f C = new Vector3f();
      private static final String[] a;
      private static final String[] b;
      private static final long c;

      q(KnifeCircle.r var1) {
         this.w = var1;
      }

      KnifeCircle.q at(float var1, Vector3f var2, Vector3f var3, Vector3f var4) {
         long var5 = 83186300969451L;
         long var10001 = var5 ^ 42950872784071L;
         int var7 = (int)((var5 ^ 42950872784071L) >>> 48);
         int var8 = (int)((var5 ^ 42950872784071L) << 16 >>> 32);
         int var9 = (int)(var10001 << 48 >>> 48);
         float[] var10 = new float[8];
         Vector3f var11 = new Vector3f(var3).normalize();
         this.j.set(var2).fma(this.w.W, var11);
         var10[0] = this.j.x;
         var10[1] = this.j.y;
         var10[2] = this.j.z;
         this.C.set(var4).mul(this.w.D);
         KnifeClip.aimed(var10, new float[]{var11.x, var11.y, var11.z}, new float[]{this.C.x, this.C.y, this.C.z}, this.O.isEmpty() ? null : this.O.getLast());
         return this.E(var1, (char)var7, var8, (short)var9, var10, false);
      }

      KnifeCircle.q pose(float var1, dev.purxiy.features.knife.KnifeISO885912 var2, boolean var3) {
         long var4 = 114621068778734L;
         long var10001 = var4 ^ 4979385311682L;
         int var6 = (int)((var4 ^ 4979385311682L) >>> 48);
         int var7 = (int)((var4 ^ 4979385311682L) << 16 >>> 32);
         int var8 = (int)(var10001 << 48 >>> 48);
         float[] var9 = (float[])var2.R.clone();
         if (!this.O.isEmpty()) {
            float[] var10 = this.O.getLast();
            var9[3] = KnifeClip.nearest(var10[3], var9[3]);
            var9[5] = KnifeClip.nearest(var10[5], var9[5]);
         }

         this.k = var9[6];
         return this.E(var1, (char)var6, var7, (short)var8, var9, var3);
      }

      private KnifeCircle.q E(float var1, char var2, int var3, short var4, float[] var5, boolean var6) {
         List var10 = null;
         long var7 = (long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
         boolean var9 = false;
         boolean var10000 = this.T.isEmpty();
         if (var4 <= 0) {
            if (!var10000 && var1 <= this.T.getLast() + 1.0E-4F) {
               var1 = this.T.getLast() + 0.001F;
            }

            var5[(int)c] = this.k;
            this.T.add(var1);
            this.O.add(var5);
         }

         int var10001;
         label39: {
            label43: {
               var10 = this.Q;
               var10001 = 0;
               byte var10002 = 0;
               if (var2 >= 0) {
                  if (true) {
                     this.Q.add(false);
                     var10 = this.L;
                     if (!var6) {
                        break label43;
                     }

                     var10001 = this.O.size();
                  }

                  var10002 = 0;
               }

               if (var2 >= 0) {
                  if (var10002 != 0) {
                     break label39;
                  }

                  var10002 = 1;
               }

               if (var10001 > var10002) {
                  var10001 = 1;
                  break label39;
               }
            }

            var10001 = 0;
         }

         var10.add(Boolean.valueOf((var10001) != 0));
         this.S = var1;
         return this;
      }

      KnifeCircle.q stop() {
         this.Q.set(this.Q.size() - 1, true);
         return this;
      }

      KnifeCircle.q left(float var1, boolean var2) {
         this.k = var1;
         if (var2 && !this.O.isEmpty()) {
            this.O.getLast()[6] = var1;
         }

         return this;
      }

      KnifeCircle.q sound(String var1, float var2, float var3) {
         long var4 = 9080974755805L;
         int var10004 = -1413852090 + -((char)-20061);
         this.p.add(new KnifeClip.f(this.S, "sound", var1, var2, var3));
         return this;
      }

      KnifeCircle.q fx(String var1) {
         long var2 = 139699282330976L;
         int var10004 = -1176091110 - -23045;
         this.p.add(new KnifeClip.f(this.S, "fx", var1, 1.0F, 1.0F));
         return this;
      }

      Vector3f hand(Vector3f var1) {
         float[] var2 = this.O.getLast();
         Vector3f var3 = this.aim(new Vector3f());
         return var1.set(var2[0], var2[1], var2[2]).fma(-this.w.W, var3);
      }

      Vector3f aim(Vector3f var1) {
         float[] var2 = this.O.getLast();
         return dev.purxiy.features.knife.KnifeISO885912.rotation(var2[3], var2[4], var2[5], new Quaternionf()).transform(var1.set(0.0F, 1.0F, 0.0F));
      }

      Vector3f lead(Vector3f var1) {
         float[] var2 = this.O.getLast();
         return dev.purxiy.features.knife.KnifeISO885912.rotation(var2[3], var2[4], var2[5], new Quaternionf()).transform(var1.set(this.w.D, 0.0F, 0.0F));
      }

      KnifeClip.u build(String var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         int var9 = this.T.size();
         float[] var10 = new float[var9];
         boolean[] var11 = new boolean[var9];
         boolean[] var12 = new boolean[var9];

         for (int var13 = 0; var13 < var9; var13++) {
            var10[var13] = this.T.get(var13);
            var11[var13] = this.Q.get(var13);
            var12[var13] = this.L.get(var13);
         }

         this.p.sort((var0, var1x) -> Float.compare(var0.time(), var1x.time()));
         float var14 = var10[var9 - 1];
         return new KnifeClip.u(var1, null, var14, var2, var3, var4, var5, var6, var7, var8, var10, this.O.toArray(new float[0][]), var11, var12, this.p);
      }
      static {
         _vf_static: {
         String[] var7 = new String[2];
         int var5 = 0;
         String var4 = "Py\u0096\u007fy\u0002\u009bG";
         int var6 = "Py\u0096\u007fy\u0002\u009bG".length();
         char var3 = 5;
         int var2 = -1;

         while (true) {
            char[] var19;
            label38: {
               char[] var10001 = var4.substring(++var2, var2 + var3).toCharArray();
               int var10003 = var10001.length;
               int var8 = 0;
               var19 = var10001;
               int var12 = var10003;
               char[] var27;
               int var10004;
               if (var10003 <= 1) {
                  var27 = var10001;
                  var10004 = var8;
               } else {
                  var19 = var10001;
                  var12 = var10003;
                  if (var10003 <= var8) {
                     break label38;
                  }

                  var27 = var10001;
                  var10004 = var8;
               }

               while (true) {
                  var27[var10004] = (char)(var27[var10004] ^ switch (var8 % 7) {
                     case 0 -> 36;
                     case 1 -> 53;
                     case 2 -> 112;
                     case 3 -> 26;
                     case 4 -> 26;
                     case 5 -> 48;
                     default -> 1;
                  });
                  var8++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var27 = var19;
                  } else {
                     if (var12 <= var8) {
                        break;
                     }

                     var27 = var19;
                     var10004 = var8;
                  }
               }
            }

            String var34 = new String(var19).intern();
            byte var16 = -1;
            var7[var5++] = var34;
            if ((var2 += var3) >= var6) {
               a = var7;
               b = new String[2];
               long var0 = 3270326649480L;
               long var24 = -6361347468375326066L ^ var0;
               var16 = -1;
               c = var24;
               break _vf_static;
            }

            var3 = var4.charAt(var2);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -6786) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 12;
               case 1 -> 101;
               case 2 -> 240;
               case 3 -> 212;
               case 4 -> 113;
               case 5 -> 53;
               case 6 -> 236;
               case 7 -> 62;
               case 8 -> 127;
               case 9 -> 203;
               case 10 -> 43;
               case 11 -> 23;
               case 12 -> 94;
               case 13 -> 54;
               case 14 -> 220;
               case 15 -> 237;
               case 16 -> 34;
               case 17 -> 175;
               case 18 -> 96;
               case 19 -> 152;
               case 20 -> 228;
               case 21 -> 245;
               case 22 -> 129;
               case 23 -> 76;
               case 24 -> 124;
               case 25 -> 224;
               case 26 -> 91;
               case 27 -> 167;
               case 28 -> 125;
               case 29 -> 18;
               case 30 -> 2;
               case 31 -> 205;
               case 32 -> 5;
               case 33 -> 164;
               case 34 -> 253;
               case 35 -> 181;
               case 36 -> 65;
               case 37 -> 244;
               case 38 -> 133;
               case 39 -> 132;
               case 40 -> 21;
               case 41 -> 50;
               case 42 -> 102;
               case 43 -> 78;
               case 44 -> 197;
               case 45 -> 84;
               case 46 -> 121;
               case 47 -> 118;
               case 48 -> 85;
               case 49 -> 110;
               case 50 -> 190;
               case 51 -> 128;
               case 52 -> 81;
               case 53 -> 186;
               case 54 -> 27;
               case 55 -> 123;
               case 56 -> 64;
               case 57 -> 1;
               case 58 -> 114;
               case 59 -> 208;
               case 60 -> 147;
               case 61 -> 56;
               case 62 -> 230;
               case 63 -> 247;
               case 64 -> 161;
               case 65 -> 55;
               case 66 -> 207;
               case 67 -> 41;
               case 68 -> 242;
               case 69 -> 233;
               case 70 -> 15;
               case 71 -> 51;
               case 72 -> 187;
               case 73 -> 146;
               case 74 -> 144;
               case 75 -> 3;
               case 76 -> 46;
               case 77 -> 225;
               case 78 -> 86;
               case 79 -> 119;
               case 80 -> 178;
               case 81 -> 171;
               case 82 -> 229;
               case 83 -> 163;
               case 84 -> 173;
               case 85 -> 92;
               case 86 -> 215;
               case 87 -> 210;
               case 88 -> 176;
               case 89 -> 37;
               case 90 -> 138;
               case 91 -> 72;
               case 92 -> 29;
               case 93 -> 135;
               case 94 -> 211;
               case 95 -> 192;
               case 96 -> 221;
               case 97 -> 182;
               case 98 -> 93;
               case 99 -> 214;
               case 100 -> 98;
               case 101 -> 31;
               case 102 -> 155;
               case 103 -> 19;
               case 104 -> 74;
               case 105 -> 22;
               case 106 -> 35;
               case 107 -> 191;
               case 108 -> 231;
               case 109 -> 223;
               case 110 -> 58;
               case 111 -> 71;
               case 112 -> 201;
               case 113 -> 139;
               case 114 -> 252;
               case 115 -> 45;
               case 116 -> 61;
               case 117 -> 249;
               case 118 -> 226;
               case 119 -> 111;
               case 120 -> 154;
               case 121 -> 162;
               case 122 -> 217;
               case 123 -> 177;
               case 124 -> 89;
               case 125 -> 107;
               case 126 -> 115;
               case 127 -> 82;
               case 128 -> 66;
               case 129 -> 141;
               case 130 -> 104;
               case 131 -> 148;
               case 132 -> 185;
               case 133 -> 150;
               case 134 -> 204;
               case 135 -> 131;
               case 136 -> 6;
               case 137 -> 83;
               case 138 -> 153;
               case 139 -> 106;
               case 140 -> 88;
               case 141 -> 120;
               case 142 -> 130;
               case 143 -> 180;
               case 144 -> 70;
               case 145 -> 255;
               case 146 -> 80;
               case 147 -> 33;
               case 148 -> 59;
               case 149 -> 49;
               case 150 -> 32;
               case 151 -> 158;
               case 152 -> 97;
               case 153 -> 42;
               case 154 -> 143;
               case 155 -> 112;
               case 156 -> 28;
               case 157 -> 199;
               case 158 -> 7;
               case 159 -> 52;
               case 160 -> 11;
               case 161 -> 189;
               case 162 -> 4;
               case 163 -> 142;
               case 164 -> 20;
               case 165 -> 213;
               case 166 -> 140;
               case 167 -> 216;
               case 168 -> 239;
               case 169 -> 38;
               case 170 -> 100;
               case 171 -> 63;
               case 172 -> 136;
               case 173 -> 0;
               case 174 -> 14;
               case 175 -> 108;
               case 176 -> 248;
               case 177 -> 172;
               case 178 -> 174;
               case 179 -> 198;
               case 180 -> 25;
               case 181 -> 234;
               case 182 -> 13;
               case 183 -> 166;
               case 184 -> 222;
               case 185 -> 17;
               case 186 -> 246;
               case 187 -> 9;
               case 188 -> 105;
               case 189 -> 169;
               case 190 -> 219;
               case 191 -> 134;
               case 192 -> 235;
               case 193 -> 218;
               case 194 -> 122;
               case 195 -> 47;
               case 196 -> 68;
               case 197 -> 157;
               case 198 -> 209;
               case 199 -> 73;
               case 200 -> 40;
               case 201 -> 8;
               case 202 -> 227;
               case 203 -> 57;
               case 204 -> 202;
               case 205 -> 116;
               case 206 -> 170;
               case 207 -> 183;
               case 208 -> 26;
               case 209 -> 179;
               case 210 -> 103;
               case 211 -> 95;
               case 212 -> 188;
               case 213 -> 137;
               case 214 -> 184;
               case 215 -> 79;
               case 216 -> 254;
               case 217 -> 195;
               case 218 -> 238;
               case 219 -> 149;
               case 220 -> 126;
               case 221 -> 69;
               case 222 -> 10;
               case 223 -> 159;
               case 224 -> 44;
               case 225 -> 48;
               case 226 -> 200;
               case 227 -> 87;
               case 228 -> 145;
               case 229 -> 206;
               case 230 -> 36;
               case 231 -> 243;
               case 232 -> 156;
               case 233 -> 250;
               case 234 -> 251;
               case 235 -> 77;
               case 236 -> 60;
               case 237 -> 39;
               case 238 -> 232;
               case 239 -> 16;
               case 240 -> 30;
               case 241 -> 160;
               case 242 -> 109;
               case 243 -> 75;
               case 244 -> 24;
               case 245 -> 151;
               case 246 -> 193;
               case 247 -> 241;
               case 248 -> 99;
               case 249 -> 117;
               case 250 -> 194;
               case 251 -> 165;
               case 252 -> 168;
               case 253 -> 67;
               case 254 -> 196;
               default -> 90;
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
   }

   static final class r {
      final KnifeClip.h T;
      final float A;
      final float Z;
      final float D;
      final float W;
      final float x;
      final float e;
      final float N;
      final float G;
      final Vector3f m;
      final List<Vector3f> X;
      private static final String[] a;
      private static final String[] b;

      r(KnifeClip.h var1) {
         super();

         long var2 = 115125579025466L;

         this.X = new ArrayList<>();
         this.T = var1;
         int var10002 = 1019331390 - 12770;
         int var10003 = 1019331390 + 14883;
         int var10004 = (int)var2;
         this.A = var1.number("moves.tempo", 1.0F);
         var10002 = 1019331390 - 12772;
         var10003 = -1019331390 - -11579;
         var10004 = (int)var2;
         this.Z = var1.number("moves.size", 1.0F);
         var10002 = 1019331390 - 12785;
         var10003 = 1019331390 + 7190;
         var10004 = (int)var2;
         this.D = var1.number("moves.edge", 1.0F) < 0.0F ? -1.0F : 1.0F;
         this.W = var1.k * var1.M;
         var10002 = 1019331390 - 12767;
         var10003 = 1019331390 + 9539;
         var10004 = (int)var2;
         this.x = var1.number("spin.speed", 2.2F);
         var10002 = 1019331390 - 12778;
         var10003 = 1019331390 - 1753;
         var10004 = (int)var2;
         this.e = var1.number("moves.arc", 0.55F);
         var10002 = 1019331390 - 12776;
         var10003 = -1019331390 + -10845;
         var10004 = (int)var2;
         this.N = var1.number("cut.radius", 0.17F);
         var10002 = 1019331390 - 12783;
         var10003 = -1019331390 - -4829;
         var10004 = (int)var2;
         this.G = var1.number("cut.tilt", 1.0F);
         this.X.add(new Vector3f(0.0F, var1.number("end.tip", 0.75F), 0.0F).mul(var1.M));
         this.X.add(new Vector3f(0.0F, -var1.number("end.butt", 0.3F), 0.0F).mul(var1.M));
         int var10001 = 1019331390 - 12771;
         var10002 = -1019331390 - -846;
         var10003 = (int)var2;
         if (var1.q.containsKey("end.guard")) {
            var10001 = 1019331390 - 12779;
            var10002 = -1019331390 - -2460;
            var10003 = (int)var2;
            float var4 = var1.number("end.guard", 0.0F) * var1.M;
            this.X.add(new Vector3f(var4, 0.0F, 0.0F));
            this.X.add(new Vector3f(-var4, 0.0F, 0.0F));
         }

         var10001 = 1019331390 - 12777;
         var10002 = -1019331390 + -7821;
         var10003 = (int)var2;
         if (var1.q.containsKey("end.side")) {
            List var10000 = this.X;
            var10004 = 1019331390 - 12775;
            float var25 = var1.number("end.side", 0.0F);
            var10000.add(new Vector3f(var25, var1.number("end.side.y", 0.0F), 0.0F).mul(var1.M));
         }

         var10004 = 1019331390 - 12773;
         float var26 = var1.number("cut.x", 0.1F);
         float var35 = var1.number("cut.y", -0.31F);
         this.m = new Vector3f(var26, var35, var1.number("cut.z", -0.5F));
      }

      float weight(String var1, float var2) {
         long var3 = 48120614592492L;
         int var10002 = 198964260 + 3687;
         int var10003 = -198964260 + -15275;
         int var10004 = (int)var3;
         return this.T.number("w." + var1, var2);
      }

      float weight(KnifeCircle.n var1) {
         long var2 = 1091694096545L;
         float var10000 = var1.weight();
         KnifeClip.h var10001 = this.T;
         String var10002 = var1.name();
         int var10003 = -772395510 - -16319;
         int var10004 = 772395510 - 16115;
         return var10000 * var10001.number("w.cut." + var10002, 1.0F);
      }

      KnifeCircle.n first(KnifeCircle.n... var1) {
         for (KnifeCircle.n var5 : var1) {
            if (this.weight(var5) > 0.0F) {
               return var5;
            }
         }

         return dev.purxiy.features.knife.KnifeCircle.H[0];
      }

      float time(float var1) {
         return var1 / this.A;
      }
      static {
         _vf_static: {
         String[] var5 = new String[19];
         int var3 = 0;
         String var2 = "Äv`)¬PÀÍU\u0098\u0007\u000fóÀ\u0004N§\u008d\u0002=¾\u000b@p2\u001eG\u0081O\u0001(\u0015]\tê\u008b|\u000bÊZ}]Ð\ní\u0005\u0087°ñT\u009e·â[\u0005Îi./\u008d\nJ\u0000hz\\h<\u0093\u0017N\b7õÇÄ©¿\u0082i\n\u0001\u009e×Ñ¸\u0015\u00819û\u009c\bA\u0007\t\u009apt¹\u0010\tûbE\\©É\u0087\u001f\u0088\ta8\r}ä\u0094¸\u0084h\u0006q#X\rºñ\u0005+2\u0092D\u0018\bÑ¸\u001bm#\u0096ðÂ\b\u0099!Ä&ÜãÃó";
         int var4 = "Äv`)¬PÀÍU\u0098\u0007\u000fóÀ\u0004N§\u008d\u0002=¾\u000b@p2\u001eG\u0081O\u0001(\u0015]\tê\u008b|\u000bÊZ}]Ð\ní\u0005\u0087°ñT\u009e·â[\u0005Îi./\u008d\nJ\u0000hz\\h<\u0093\u0017N\b7õÇÄ©¿\u0082i\n\u0001\u009e×Ñ¸\u0015\u00819û\u009c\bA\u0007\t\u009apt¹\u0010\tûbE\\©É\u0087\u001f\u0088\ta8\r}ä\u0094¸\u0084h\u0006q#X\rºñ\u0005+2\u0092D\u0018\bÑ¸\u001bm#\u0096ðÂ\b\u0099!Ä&ÜãÃó"
            .length();
         char var1 = '\n';
         int var8 = -1;

         label52:
         while (true) {
            String var10000 = var2.substring(++var8, var8 + var1);
            int var10001 = -1;

            while (true) {
               char[] var20;
               label47: {
                  char[] var11 = var10000.toCharArray();
                  int var10003 = var11.length;
                  int var6 = 0;
                  var20 = var11;
                  int _vf_len_3 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_3 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 95;
                        case 1 -> 23;
                        case 2 -> 103;
                        case 3 -> 21;
                        case 4 -> 38;
                        case 5 -> 7;
                        default -> 10;
                     });
                     var6++;
                     if (_vf_len_3 == 0) {
                        var10004 = _vf_len_3;
                        var28 = var20;
                     } else {
                        if (_vf_len_3 <= var6) {
                           break;
                        }

                        var28 = var20;
                        var10004 = var6;
                     }
                  }
               }

               String var35 = new String(var20).intern();
               switch (var10001) {
                  case 0:
                     var5[var3++] = var35;
                     if ((var8 += var1) >= var4) {
                        a = var5;
                        b = new String[19];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "l\u009fzñ\u0006\nË&CÔiØ\u009b+\u008bd";
                     var4 = "l\u009fzñ\u0006\nË&CÔiØ\u009b+\u008bd".length();
                     var1 = 5;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -25243) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 96;
               case 1 -> 210;
               case 2 -> 220;
               case 3 -> 60;
               case 4 -> 53;
               case 5 -> 115;
               case 6 -> 118;
               case 7 -> 108;
               case 8 -> 125;
               case 9 -> 80;
               case 10 -> 75;
               case 11 -> 95;
               case 12 -> 84;
               case 13 -> 205;
               case 14 -> 140;
               case 15 -> 248;
               case 16 -> 94;
               case 17 -> 114;
               case 18 -> 229;
               case 19 -> 146;
               case 20 -> 202;
               case 21 -> 169;
               case 22 -> 87;
               case 23 -> 164;
               case 24 -> 5;
               case 25 -> 224;
               case 26 -> 176;
               case 27 -> 112;
               case 28 -> 8;
               case 29 -> 158;
               case 30 -> 148;
               case 31 -> 233;
               case 32 -> 236;
               case 33 -> 172;
               case 34 -> 163;
               case 35 -> 66;
               case 36 -> 16;
               case 37 -> 100;
               case 38 -> 207;
               case 39 -> 230;
               case 40 -> 152;
               case 41 -> 142;
               case 42 -> 27;
               case 43 -> 55;
               case 44 -> 24;
               case 45 -> 196;
               case 46 -> 73;
               case 47 -> 37;
               case 48 -> 57;
               case 49 -> 162;
               case 50 -> 103;
               case 51 -> 228;
               case 52 -> 216;
               case 53 -> 102;
               case 54 -> 46;
               case 55 -> 129;
               case 56 -> 32;
               case 57 -> 227;
               case 58 -> 174;
               case 59 -> 189;
               case 60 -> 85;
               case 61 -> 128;
               case 62 -> 9;
               case 63 -> 81;
               case 64 -> 26;
               case 65 -> 110;
               case 66 -> 243;
               case 67 -> 89;
               case 68 -> 239;
               case 69 -> 130;
               case 70 -> 242;
               case 71 -> 175;
               case 72 -> 201;
               case 73 -> 255;
               case 74 -> 121;
               case 75 -> 47;
               case 76 -> 209;
               case 77 -> 97;
               case 78 -> 149;
               case 79 -> 7;
               case 80 -> 178;
               case 81 -> 126;
               case 82 -> 241;
               case 83 -> 61;
               case 84 -> 206;
               case 85 -> 45;
               case 86 -> 173;
               case 87 -> 161;
               case 88 -> 74;
               case 89 -> 212;
               case 90 -> 51;
               case 91 -> 25;
               case 92 -> 21;
               case 93 -> 182;
               case 94 -> 34;
               case 95 -> 31;
               case 96 -> 254;
               case 97 -> 43;
               case 98 -> 200;
               case 99 -> 59;
               case 100 -> 2;
               case 101 -> 122;
               case 102 -> 197;
               case 103 -> 155;
               case 104 -> 225;
               case 105 -> 203;
               case 106 -> 71;
               case 107 -> 177;
               case 108 -> 134;
               case 109 -> 223;
               case 110 -> 33;
               case 111 -> 1;
               case 112 -> 44;
               case 113 -> 120;
               case 114 -> 237;
               case 115 -> 99;
               case 116 -> 188;
               case 117 -> 154;
               case 118 -> 238;
               case 119 -> 30;
               case 120 -> 58;
               case 121 -> 199;
               case 122 -> 139;
               case 123 -> 156;
               case 124 -> 107;
               case 125 -> 104;
               case 126 -> 36;
               case 127 -> 253;
               case 128 -> 62;
               case 129 -> 38;
               case 130 -> 79;
               case 131 -> 65;
               case 132 -> 190;
               case 133 -> 54;
               case 134 -> 109;
               case 135 -> 42;
               case 136 -> 72;
               case 137 -> 119;
               case 138 -> 215;
               case 139 -> 88;
               case 140 -> 10;
               case 141 -> 251;
               case 142 -> 250;
               case 143 -> 245;
               case 144 -> 56;
               case 145 -> 12;
               case 146 -> 93;
               case 147 -> 133;
               case 148 -> 117;
               case 149 -> 218;
               case 150 -> 77;
               case 151 -> 3;
               case 152 -> 160;
               case 153 -> 70;
               case 154 -> 68;
               case 155 -> 211;
               case 156 -> 105;
               case 157 -> 76;
               case 158 -> 138;
               case 159 -> 226;
               case 160 -> 185;
               case 161 -> 69;
               case 162 -> 123;
               case 163 -> 41;
               case 164 -> 150;
               case 165 -> 18;
               case 166 -> 198;
               case 167 -> 92;
               case 168 -> 15;
               case 169 -> 35;
               case 170 -> 13;
               case 171 -> 106;
               case 172 -> 217;
               case 173 -> 144;
               case 174 -> 235;
               case 175 -> 83;
               case 176 -> 23;
               case 177 -> 91;
               case 178 -> 232;
               case 179 -> 141;
               case 180 -> 234;
               case 181 -> 90;
               case 182 -> 240;
               case 183 -> 48;
               case 184 -> 111;
               case 185 -> 82;
               case 186 -> 181;
               case 187 -> 191;
               case 188 -> 186;
               case 189 -> 39;
               case 190 -> 136;
               case 191 -> 193;
               case 192 -> 170;
               case 193 -> 145;
               case 194 -> 86;
               case 195 -> 132;
               case 196 -> 208;
               case 197 -> 153;
               case 198 -> 0;
               case 199 -> 29;
               case 200 -> 131;
               case 201 -> 78;
               case 202 -> 124;
               case 203 -> 184;
               case 204 -> 214;
               case 205 -> 49;
               case 206 -> 67;
               case 207 -> 98;
               case 208 -> 113;
               case 209 -> 159;
               case 210 -> 249;
               case 211 -> 52;
               case 212 -> 137;
               case 213 -> 168;
               case 214 -> 252;
               case 215 -> 64;
               case 216 -> 231;
               case 217 -> 194;
               case 218 -> 6;
               case 219 -> 20;
               case 220 -> 183;
               case 221 -> 246;
               case 222 -> 50;
               case 223 -> 135;
               case 224 -> 157;
               case 225 -> 22;
               case 226 -> 192;
               case 227 -> 179;
               case 228 -> 247;
               case 229 -> 165;
               case 230 -> 244;
               case 231 -> 213;
               case 232 -> 221;
               case 233 -> 204;
               case 234 -> 4;
               case 235 -> 116;
               case 236 -> 101;
               case 237 -> 17;
               case 238 -> 222;
               case 239 -> 19;
               case 240 -> 171;
               case 241 -> 14;
               case 242 -> 63;
               case 243 -> 147;
               case 244 -> 40;
               case 245 -> 127;
               case 246 -> 151;
               case 247 -> 166;
               case 248 -> 180;
               case 249 -> 143;
               case 250 -> 187;
               case 251 -> 167;
               case 252 -> 219;
               case 253 -> 11;
               case 254 -> 28;
               default -> 195;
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
   }

   static enum Inner_u {
      p(1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -1.0F),
      r(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F),
      M;

      final Vector3f L;
      final Vector3f D;
      final Vector3f b;

      private Inner_u() {
         this.L = new Vector3f();
         this.D = new Vector3f();
         this.b = new Vector3f();
      }

      private Inner_u(float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11) {
         this.L = new Vector3f(var3, var4, var5);
         this.D = new Vector3f(var6, var7, var8);
         this.b = new Vector3f(var9, var10, var11);
      }

      Vector3f direction(float var1, float var2, Vector3f var3) {
         float var4 = (float)Math.toRadians((double)var1);
         float var5 = (float)Math.toRadians((double)var2);
         float var6 = (float)Math.cos((double)var5);
         return var3.set(this.L)
            .mul((float)Math.cos((double)var4) * var6)
            .fma((float)Math.sin((double)var4) * var6, this.D)
            .fma((float)Math.sin((double)var5), this.b);
      }

      Vector3f onward(float var1, Vector3f var2) {
         float var3 = (float)Math.toRadians((double)var1);
         return var2.set(this.L).mul(-((float)Math.sin((double)var3))).fma((float)Math.cos((double)var3), this.D);
      }

      Vector3f round(Vector3f var1, float var2, float var3, Vector3f var4) {
         float var5 = (float)Math.toRadians((double)var3);
         return var4.set(var1).fma(var2 * (float)Math.cos((double)var5), this.L).fma(var2 * (float)Math.sin((double)var5), this.D);
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 58473856813135L;
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "KJM\u0017\u0006^E^\u0006\\\u0007\u0007XV^\n^\u0001E";
         int var5 = "KJM\u0017\u0006^E^\u0006\\\u0007\u0007XV^\n^\u0001E".length();
         char var2 = 4;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 13;
                     case 1 -> 6;
                     case 2 -> 12;
                     case 3 -> 67;
                     case 4 -> 25;
                     case 5 -> 73;
                     default -> 17;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   public static enum x {
      X(),
      q(),
      i(),
      a;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "PS)\u0004UG+.";
         int var5 = "PS)\u0004UG+.".length();
         char var2 = 3;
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
                  int _vf_len_4 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_4 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 2;
                        case 1 -> 6;
                        case 2 -> 103;
                        case 3 -> 101;
                        case 4 -> 83;
                        case 5 -> 55;
                        default -> 55;
                     });
                     var6++;
                     if (_vf_len_4 == 0) {
                        var10004 = _vf_len_4;
                        var30 = var22;
                     } else {
                        if (_vf_len_4 <= var6) {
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




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "QN(2\u0004KB+ ";
                     var5 = "QN(2\u0004KB+ ".length();
                     var2 = 4;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
