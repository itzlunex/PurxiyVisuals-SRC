package dev.purxiy.features.hitsplash;

import java.util.ArrayList;
import java.util.List;

final class HitsplashISO88591 {
   static final int h;
   static final int j;
   static final int O;
   static final int A;
   static final int v;
   static final float a = 54.0F;
   static final float z = 12.0F;
   static final float V = 64.0F;
   static final int n;
   static final int J;
   private static final float[] H;
   static final int S;
   private static final long[] b;
   private static final Integer[] c;

   private HitsplashISO88591() {
   }

   static byte[][] bake() {
      long var0 = 81758281148054L;
      long var2 = var0 ^ 130518369542156L;
      long var4 = var0 ^ 1757064209223L;
      long var6 = var0 ^ 73836030599139L;
      long var8 = var0 ^ 101347774313349L;
      byte[] var10 = new byte[2097152];

      for (int var11 = 0; var11 < 8; var11++) {
         boolean var12 = var11 < 4;
         HitsplashISO88591.Inner_j var13 = var12 ? I(var2, new HitsplashISO88591.Inner_c((long)(11 + var11))) : l(var8, new HitsplashISO88591.Inner_c((long)(101 + var11 - 4)), H[var11 - 4]);
         v(var13, new HitsplashISO88591.Inner_c((long)(977 + var11)), var10, var4, var11 % 4 * 256, var11 / 4 * 256);
      }

      byte[][] var14 = new byte[5][];
      var14[0] = var10;

      for (int var15 = 1; var15 < 5; var15++) {
         var14[var15] = s(var14[var15 - 1], var6, 1024 >> var15 - 1, 512 >> var15 - 1);
      }

      return var14;
   }

   static float distance(boolean var0, int var1, float var2, float var3) {
      long var4 = 6056300715261L;
      long var6 = var4 ^ 63142191471207L;
      long var8 = var4 ^ 21943474391534L;
      HitsplashISO88591.Inner_j var10 = var0 ? I(var6, new HitsplashISO88591.Inner_c((long)(11 + var1))) : l(var8, new HitsplashISO88591.Inner_c((long)(101 + var1)), H[var1]);
      return var10.distance(var2, var3);
   }

   private static void v(HitsplashISO88591.Inner_j var0, HitsplashISO88591.Inner_c var1, byte[] var2, long var3, int var5, int var6) {
      long var7 = var3 ^ 123676621005903L;
      short var10003 = 31925;
      long var10004 = 2497300251948990047L ^ var3;
      float[] var10 = b(var1, var7, 6);
      boolean var9 = false;
      int var11 = 0;

      boolean var10000;
      label35:
      do {
         int var10001 = 11092;
         long var10002 = 4753781020148853174L ^ var3;
         if (var11 >= 256) {
            break;
         }

         float var12 = ((float)var11 + 0.5F - 128.0F) / 54.0F;
         int var13 = 0;

         while (true) {
            var10001 = (short)11092;
            var10002 = 4753781020148853174L ^ var3;
            if (var13 < 256) {
               float var14 = ((float)var13 + 0.5F - 128.0F) / 54.0F;
               var10000 = var9;
               float var15 = var0.distance(var14, var12) * 54.0F;
               var10001 = var6 + var11;
               short var20 = 23526;
               long var22 = 9096975832345712906L ^ var3;
               int var16 = (var10001 * 1024 + var5 + var13) * 4;
               if (var3 <= 0L) {
                  continue label35;
               }

               var2[var16] = i(var15, 12.0F);
               var2[var16 + 1] = i(var15, 64.0F);
               int var21 = var16 + 2;
               short var10005 = 11092;
               long var10006 = 4753781020148853174L ^ var3;
               var2[var21] = (byte)Math.round(var10[var11 * 256 + var13] * 255.0F);
               if (var9) {
                  break;
               }

               var2[var16 + 3] = -1;
               var13++;
               if (!var9) {
                  continue;
               }
            }

            if (var3 > 0L) {
               var11++;
            }
            break;
         }

         var10000 = var9;
      } while (!var10000);
   }

   private static byte i(float var0, float var1) {
      float var2 = 0.5F - var0 / (2.0F * var1);
      return (byte)Math.round(Math.clamp(var2, 0.0F, 1.0F) * 255.0F);
   }

   private static byte[] s(byte[] var0, long var1, int var3, int var4) {
      int var6 = var3 / 2;
      int var7 = var4 / 2;
      byte var5 = 0;
      byte[] var8 = new byte[var6 * var7 * 4];
      int var9 = 0;

      while (var9 < var7) {
         int var10 = 0;

         byte var10000;
         label54: {
            while (true) {
               if (var10 < var6) {
                  var10000 = var5;
                  if (var1 <= 1L) {
                     break label54;
                  }

                  if (var5 != 0) {
                     break;
                  }

                  int var11 = 0;

                  label48: {
                     while (true) {
                        if (var11 < 4) {
                           var10000 = var0[(2 * var9 * var3 + 2 * var10) * 4 + var11];
                           if (var1 < 1L) {
                              break label48;
                           }

                           short var10001 = 7477;
                           long var10002 = 2667361360094487418L ^ var1;
                           int var12 = var10000 & 255;
                           byte var17 = var0[(2 * var9 * var3 + 2 * var10 + 1) * 4 + var11];
                           short var20 = 22242;
                           long var10003 = 4339032785978140840L ^ var1;
                           int var13 = var17 & 255;
                           var17 = var0[((2 * var9 + 1) * var3 + 2 * var10) * 4 + var11];
                           short var21 = 22242;
                           var10003 = 4339032785978140840L ^ var1;
                           int var14 = var17 & 255;
                           var17 = var0[((2 * var9 + 1) * var3 + 2 * var10 + 1) * 4 + var11];
                           short var22 = 22242;
                           var10003 = 4339032785978140840L ^ var1;
                           int var15 = var17 & 255;
                           if (var5 != 0) {
                              break;
                           }

                           var8[(var9 * var6 + var10) * 4 + var11] = (byte)((var12 + var13 + var14 + var15 + 2) / 4);
                           var11++;
                           if (var5 == 0) {
                              continue;
                           }
                        }

                        if (var1 > 0L) {
                           var10++;
                        }
                        break;
                     }

                     var10000 = var5;
                  }

                  if (var10000 == 0) {
                     continue;
                  }
               }

               if (var1 >= 1L) {
                  var9++;
               }
               break;
            }

            var10000 = var5;
         }

         if (var10000 != 0) {
            break;
         }
      }

      return var8;
   }
   private static float[] b(HitsplashISO88591.Inner_c var0, long var1, int var3) {
      int var20 = 0;
      float[] var5 = new float[var3 * var3];
      byte var4 = 0;
      int var6 = 0;

      float[] var10000;
      label61:
      while (true) {
         if (var6 < var5.length) {
            var10000 = var5;
            int var10001 = var4;
            if (var1 >= 1L) {
               if (var4 != 0) {
                  break;
               }

               var10001 = var6;
            }

            var5[var10001] = var0.next();
            var6++;
            if (var4 == 0) {
               continue;
            }
         }

         while (var1 <= 0L) {
            if (10984 == 0) {
               continue label61;
            }
         }

         long var21 = 7524256290899463239L ^ var1;
         var10000 = new float[65536];
         break;
      }

      float[] var19 = var10000;
      int var7 = 0;

      label44:
      do {
         short var22 = 20025;
         long var10002 = 5617397536719267993L ^ var1;
         if (var7 >= 256) {
            break;
         }

         float var8 = (float)(var7 * var3) / 256.0F;
         int var9 = (int)var8;
         float var10 = j(var8 - (float)var9);
         int var11 = 0;

         while (true) {
            var22 = 11092;
            var10002 = 4753728476777319929L ^ var1;
            if (var11 < 256) {
               var20 = var11;
               if (var1 < 1L) {
                  continue label44;
               }

               float var12 = (float)(var11 * var3) / 256.0F;
               int var13 = (int)var12;
               float var14 = j(var12 - (float)var13);
               if (var4 != 0) {
                  break;
               }

               float var15 = var5[var9 % var3 * var3 + var13 % var3];
               float var16 = var5[var9 % var3 * var3 + (var13 + 1) % var3];
               float var17 = var5[(var9 + 1) % var3 * var3 + var13 % var3];
               float var18 = var5[(var9 + 1) % var3 * var3 + (var13 + 1) % var3];
               short var10003 = 11092;
               long var10004 = 4753728476777319929L ^ var1;
               var19[var7 * 256 + var11] = (var15 + (var16 - var15) * var14) * (1.0F - var10) + (var17 + (var18 - var17) * var14) * var10;
               var11++;
               if (var4 == 0) {
                  continue;
               }
            }

            if (var1 >= 1L) {
               var7++;
            }
            break;
         }

         var20 = var4;
      } while (var20 == 0);

      return var19;
   }

   private static float j(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float F(HitsplashISO88591.Inner_c var0, float var1, float var2, char var3, char var4, int var5) {
      boolean var8 = false;
      float var10000 = var0.next();
      if (var3 >= 0) {
         if (!(var10000 < var1)) {
            return var0.range((float) -Math.PI, (float) Math.PI);
         }

         var10000 = Math.clamp(var0.gauss() * var2, -2.4F, 2.4F);
      }

      return var10000;
   }
   private static HitsplashISO88591.Inner_j I(long var0, HitsplashISO88591.Inner_c var2) {
      HitsplashISO88591.Inner_c var46 = null;
      float var56 = 0.0F;
      byte var54 = 0;
      long var10001 = var0 ^ 47632988057700L;
      int var3 = (int)((var0 ^ 47632988057700L) >>> 48);
      int var4 = (int)((var0 ^ 47632988057700L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      HitsplashISO88591.Inner_j var7 = new HitsplashISO88591.Inner_j();
      byte var6 = 0;
      int var8 = (int)var2.range(6.0F, 9.0F);
      int var9 = 0;

      byte var10000;
      label260: {
         label259:
         while (true) {
            HitsplashISO88591.Inner_c var45;
            float var55;
            float var10002;
            if (var9 < var8) {
               var10000 = var6;
               if (var0 < 0L) {
                  break label260;
               }

               if (var6 != 0) {
                  break;
               }

               var45 = var2;
               var55 = (float) -Math.PI;
               var10002 = (float) Math.PI;
            } else {
               var45 = var2;
               var55 = 10.0F;
               var10002 = 16.0F;
               if (var0 >= 1L) {
                  var9 = (int)var2.range(10.0F, 16.0F);
                  break;
               }
            }

            do {
               float var10 = var45.range(var55, var10002);
               float var11 = var2.range(0.0F, 0.32F);
               var7.circle(var11 * A(var10) + 0.05F, var11 * g(var10), var2.range(0.26F, 0.42F), var9 == 0 ? -1.0F : 0.3F);
               var9++;
               if (var6 == 0) {
                  continue label259;
               }

               var45 = var2;
               var55 = 10.0F;
               var10002 = 16.0F;
            } while (var0 < 1L);

            var9 = (int)var2.range(10.0F, 16.0F);
            break;
         }

         var10000 = 0;
      }

      int var22 = var10000;

      label240: {
         while (true) {
            if (var22 < var9) {
               var46 = var2;
               var56 = (float) -Math.PI;
               if (var6 != 0) {
                  break;
               }

               float var23 = var2.range((float) -Math.PI, (float) Math.PI);
               float var12 = var2.range(0.38F, 0.5F);
               var7.circle(var12 * A(var23) + 0.05F, var12 * g(var23), var2.range(0.05F, 0.11F), 0.1F);
               var22++;
               if (var6 == 0) {
                  continue;
               }
            }

            if (var0 <= 1L) {
               break label240;
            }

            var46 = var2;
            var56 = 9.0F;
            break;
         }

         var22 = (int)var46.range(var56, 14.0F);
      }

      int var24 = 0;

      label227: {
         label226:
         while (true) {
            float var13;
            float var14;
            float var15;
            float var16;
            if (var24 < var22) {
               float var25 = F(var2, 0.7F, 0.8F, (char)var3, (char)var4, var5);
               var10000 = var6;
               var13 = A(var25);
               var14 = g(var25);
               var15 = 1.0F + 0.22F * var13;
               if (var0 <= 1L) {
                  break label227;
               }

               var16 = var2.next();
               if (var6 != 0) {
                  break;
               }
            } else {
               float var48 = var2.range(14.0F, 24.0F);
               if (var0 > 0L) {
                  var24 = (int)var48;
                  break;
               }

               float var26 = var48;
               var10000 = var6;
               var13 = A(var26);
               var14 = g(var26);
               var15 = 1.0F + 0.22F * var13;
               if (var0 <= 1L) {
                  break label227;
               }

               var16 = var2.next();
               if (var6 != 0) {
                  break;
               }
            }

            while (true) {
               label221:
               if (var6 == 0) {
                  if (var16 < 0.4F) {
                     float var35 = var2.range(0.95F, 1.4F) * var15;
                     float var60;
                     var10000 = (byte)((var60 = var2.next() - 0.4F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1));
                     HitsplashISO88591.Inner_j var50;
                     float var57;
                     float var59;
                     float var10003;
                     float var10004;
                     if (var6 == 0) {
                        boolean var18 = var10000 < 0;
                        float var19 = var35 - (var18 ? var2.range(0.1F, 0.18F) : 0.0F);
                        var7.capsule(0.28F * var13, 0.28F * var14, var19 * var13, var19 * var14, var2.range(0.1F, 0.14F), var2.range(0.022F, 0.035F), 0.18F);
                        float var20 = var2.range(0.05F, 0.085F);
                        float var21 = var35 + var20 * 0.5F;
                        var50 = var7;
                        var57 = var21 * var13;
                        var59 = var21 * var14;
                        var10003 = var20;
                        var10004 = var18 ? 0.0F : 0.05F;
                     } else {
                        int var40 = var10000;
                        float var42 = var35 - (var40 != 0 ? var2.range(0.1F, 0.18F) : 0.0F);
                        var7.capsule(0.28F * var13, 0.28F * var14, var42 * var13, var42 * var14, var2.range(0.1F, 0.14F), var2.range(0.022F, 0.035F), 0.18F);
                        float var43 = var2.range(0.05F, 0.085F);
                        float var44 = var35 + var43 * 0.5F;
                        var50 = var7;
                        var57 = var44 * var13;
                        var59 = var44 * var14;
                        var10003 = var43;
                        var10004 = var40 != 0 ? 0.0F : 0.05F;
                     }

                     var50.circle(var57, var59, var10003, var10004);
                     if (var0 < 1L) {
                        if (var6 == 0) {
                           break;
                        }
                        break label221;
                     }

                     if (var6 == 0) {
                        var24++;
                        if (var6 == 0) {
                           break;
                        }
                        break label221;
                     }
                  }

                  if (var6 == 0) {
                     if (var16 < 0.75F) {
                        float var36 = var2.range(0.58F, 0.82F) * var15;
                        if (var0 >= 1L) {
                           var7.capsule(0.3F * var13, 0.3F * var14, var36 * var13, var36 * var14, var2.range(0.13F, 0.18F), var2.range(0.07F, 0.1F), 0.18F);
                           if (var6 != 0) {
                              var36 = var2.range(0.8F, 1.15F) * var15;
                              var7.capsule(
                                 0.3F * var13, 0.3F * var14, var36 * var13, var36 * var14, var2.range(0.05F, 0.075F), var2.range(0.012F, 0.02F), 0.14F
                              );
                              var24++;
                              if (var6 == 0) {
                                 break;
                              }
                           } else {
                              var24++;
                              if (var6 == 0) {
                                 break;
                              }
                           }
                        } else if (var6 == 0) {
                           break;
                        }
                     } else {
                        float var38 = var2.range(0.8F, 1.15F) * var15;
                        var7.capsule(0.3F * var13, 0.3F * var14, var38 * var13, var38 * var14, var2.range(0.05F, 0.075F), var2.range(0.012F, 0.02F), 0.14F);
                        var24++;
                        if (var6 == 0) {
                           break;
                        }
                     }
                  } else {
                     var7.capsule(0.3F * var13, 0.3F * var14, var16 * var13, var16 * var14, var2.range(0.05F, 0.075F), var2.range(0.012F, 0.02F), 0.14F);
                     var24++;
                     if (var6 == 0) {
                        break;
                     }
                  }
               } else if (var16 < 0.4F) {
                  float var17 = var2.range(0.58F, 0.82F) * var15;
                  if (var0 >= 1L) {
                     var7.capsule(0.3F * var13, 0.3F * var14, var17 * var13, var17 * var14, var2.range(0.13F, 0.18F), var2.range(0.07F, 0.1F), 0.18F);
                     if (var6 != 0) {
                        var17 = var2.range(0.8F, 1.15F) * var15;
                        var7.capsule(0.3F * var13, 0.3F * var14, var17 * var13, var17 * var14, var2.range(0.05F, 0.075F), var2.range(0.012F, 0.02F), 0.14F);
                        var24++;
                        if (var6 == 0) {
                           break;
                        }
                     } else {
                        var24++;
                        if (var6 == 0) {
                           break;
                        }
                     }
                  } else if (var6 == 0) {
                     break;
                  }
               } else {
                  float var34 = var2.range(0.8F, 1.15F) * var15;
                  var7.capsule(0.3F * var13, 0.3F * var14, var34 * var13, var34 * var14, var2.range(0.05F, 0.075F), var2.range(0.012F, 0.02F), 0.14F);
                  var24++;
                  if (var6 == 0) {
                     break;
                  }
               }

               float var51 = var2.range(14.0F, 24.0F);
               if (var0 > 0L) {
                  var24 = (int)var51;
                  break label226;
               }

               float var27 = var51;
               var10000 = var6;
               var13 = A(var27);
               var14 = g(var27);
               var15 = 1.0F + 0.22F * var13;
               if (var0 <= 1L) {
                  break label227;
               }

               var16 = var2.next();
               if (var6 != 0) {
                  break label226;
               }
            }
         }

         var10000 = (byte)0;
      }

      int var28 = var10000;

      while (var28 < var24) {
         float var29 = F(var2, 0.65F, 0.75F, (char)var3, (char)var4, var5);
         float var30 = var2.range(1.0F, 1.85F) * (1.0F + 0.1F * A(var29));
         float var52 = var2.range(0.016F, 0.05F);
         float var58 = var2.next();
         if (var6 == 0) {
            var58 = var58 < 0.15F ? 1.6F : 1.0F;
         }

         label94: {
            label93: {
               float var31;
               float var32;
               float var39;
               label281: {
                  var31 = var52 * var58;
                  var32 = A(var29);
                  var39 = g(var29);
                  HitsplashISO88591.Inner_c var53 = var2;
                  if (var6 == 0) {
                     if (!(var2.next() < 0.4F)) {
                        break label281;
                     }

                     var53 = var2;
                  }

                  float var41 = var53.range(0.05F, 0.14F);
                  var54 = var6;
                  if (var0 < 0L) {
                     break label94;
                  }

                  var7.capsule((var30 - var41) * var32, (var30 - var41) * var39, var30 * var32, var30 * var39, var31 * 0.45F, var31, 0.0F);
                  if (var6 == 0) {
                     break label93;
                  }
               }

               var7.circle(var30 * var32, var30 * var39, var31, 0.0F);
            }

            var28++;
            var54 = var6;
         }

         if (var54 != 0) {
            break;
         }
      }

      return var7;
   }
   private static HitsplashISO88591.Inner_j l(long var0, HitsplashISO88591.Inner_c var2, float var3) {
      float var43 = 0.0F;
      HitsplashISO88591.Inner_c var46 = null;
      long var10001 = var0 ^ 1967502828525L;
      int var4 = (int)((var0 ^ 1967502828525L) >>> 48);
      int var5 = (int)((var0 ^ 1967502828525L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      HitsplashISO88591.Inner_j var8 = new HitsplashISO88591.Inner_j();
      float var9 = 0.06F + 0.3F * var3;
      float var10 = var2.range(0.29F, 0.33F);
      float var11 = var10 * (0.86F - 0.14F * var3);
      var8.capsule(-var9, 0.0F, var9, var2.range(-0.03F, 0.03F), var10, var11, -1.0F);
      byte var7 = 0;
      float var12 = var9 + var10 * 0.95F;
      float var13 = var10 * 0.95F;
      int var14 = (int)var2.range(8.0F, 13.0F);
      int var15 = 0;

      byte var10000;
      label191: {
         while (true) {
            if (var15 < var14) {
               float var16 = var2.range((float) -Math.PI, (float) Math.PI);
               var10000 = var7;
               if (var0 <= 0L) {
                  break label191;
               }

               if (var7 != 0) {
                  break;
               }

               float var17 = A(var12, var13, var16) * 0.92F;
               var8.circle(var17 * A(var16), var17 * g(var16), var2.range(0.04F, 0.075F), 0.06F);
               var15++;
               if (var7 == 0) {
                  continue;
               }
            }

            if (var0 > 0L) {
               var15 = (int)var2.range(5.0F, 9.0F);
            }
            break;
         }

         var10000 = 0;
      }

      int var24 = var10000;

      int var26;
      label178: {
         label196: {
            label197: {
               label175: {
                  while (true) {
                     if (var24 < var15) {
                        var10000 = var7;
                        if (var0 <= 1L) {
                           break label175;
                        }

                        if (var7 != 0) {
                           break;
                        }

                        float var40 = var3;
                        if (var7 == 0) {
                           var40 = var3 > 0.4F ? F(var2, 0.75F, 0.95F, (char)var4, (char)var5, var6) : var2.range((float) -Math.PI, (float) Math.PI);
                        }

                        float var25 = var40;
                        var10000 = var7;
                        float var18 = A(var25);
                        float var19 = g(var25);
                        float var20 = A(var12, var13, var25);
                        float var21 = var20 + var2.range(0.05F, 0.18F) * (1.0F + 0.8F * var3 * Math.max(var18, 0.0F));
                        if (var0 >= 0L) {
                           if (var7 == 0) {
                              label165: {
                                 var8.capsule(
                                    var20 * 0.75F * var18,
                                    var20 * 0.75F * var19,
                                    var21 * var18,
                                    var21 * var19,
                                    var2.range(0.055F, 0.08F),
                                    var2.range(0.014F, 0.022F),
                                    0.1F
                                 );
                                 HitsplashISO88591.Inner_c var42 = var2;
                                 if (var0 >= 1L) {
                                    if (!(var2.next() < 0.35F)) {
                                       break label165;
                                    }

                                    var42 = var2;
                                 }

                                 float var22 = var42.range(0.02F, 0.034F);
                                 float var23 = var21 + var22 * 0.5F;
                                 var8.circle(var23 * var18, var23 * var19, var22, 0.025F);
                              }

                              var24++;
                           }

                           var10000 = var7;
                        }

                        if (var10000 == 0) {
                           continue;
                        }
                     }

                     var43 = var2.range(3.0F, 7.0F);
                     if (var0 <= 1L) {
                        break label197;
                     }

                     var24 = (int)var43;
                     break;
                  }

                  var10000 = (byte)0;
               }

               var26 = var10000;

               label147:
               while (true) {
                  if (var26 < var24) {
                     var10000 = var7;
                     if (var0 < 1L) {
                        break label178;
                     }

                     if (var7 != 0) {
                        break label196;
                     }

                     var43 = var3;
                  } else {
                     var43 = var3;
                     if (var0 > 1L) {
                        break;
                     }
                  }

                  while (true) {
                     if (var7 == 0) {
                        var43 = var43 > 0.4F ? F(var2, 0.7F, 0.9F, (char)var4, (char)var5, var6) : var2.range((float) -Math.PI, (float) Math.PI);
                     }

                     float var28 = var43;
                     float var31 = A(var12, var13, var28) + var2.range(0.1F, 0.32F);
                     var8.circle(var31 * A(var28), var31 * g(var28), var2.range(0.016F, 0.034F), 0.0F);
                     var26++;
                     if (var7 == 0) {
                        break;
                     }

                     var43 = var3;
                     if (var0 > 1L) {
                        break label147;
                     }
                  }
               }

               if (var7 == 0) {
                  label203: {
                     float var48 = 0.3F;
                     if (var0 > 1L) {
                        if (!(var43 > 0.3F)) {
                           break label203;
                        }

                        var43 = var12;
                        var48 = var2.range(0.1F, 0.18F);
                     }

                     float var27 = var43 + var48;
                     float var29 = var2.range(-0.04F, 0.04F);
                     float var32 = var2.range(0.07F, 0.1F) * var3;
                     float var34 = var2.range(-0.14F, 0.14F);
                     int var36 = (int)var2.range(1.0F, 4.0F);
                     int var37 = 0;

                     while (var37 < var36) {
                        var10000 = (byte)(var37);
                        byte var49 = var7;
                        if (var0 > 1L) {
                           if (var7 != 0) {
                              var26 = var37;
                              break label196;
                           }

                           var49 = var7;
                        }

                        label129: {
                           label128: {
                              if (var49 == 0) {
                                 if (var37 != 0) {
                                    break label128;
                                 }

                                 var46 = var2;
                                 if (var7 != 0) {
                                    break label129;
                                 }

                                 float var50;
                                 var10000 = (byte)((var50 = var2.next() - 0.5F) == 0.0F ? 0 : (var50 < 0.0F ? -1 : 1));
                              }

                              if (var10000 < 0) {
                                 var8.capsule(var12 - 0.05F, 0.0F, var27, var29, 0.035F, var32 * 0.6F, 0.04F);
                              }
                           }

                           var8.circle(var27, var29, var32, 0.0F);
                           var46 = var2;
                        }

                        float var38 = var46.range(0.18F, 0.3F);
                        var27 += var38;
                        var29 += var38 * var34 + var2.range(-0.03F, 0.03F);
                        var32 *= var2.range(0.6F, 0.78F);
                        var37++;
                        if (var7 != 0) {
                           break;
                        }
                     }
                  }

                  var43 = var2.range(3.0F, 8.0F);
               }
            }

            var26 = (int)var43;
         }

         var10000 = (byte)0;
      }

      int var30 = var10000;

      while (true) {
         float var47;
         if (var30 < var26) {
            var47 = var3;
            if (var7 == 0) {
               var47 = var3 > 0.4F ? var2.range(-1.5F, 1.5F) : var2.range((float) -Math.PI, (float) Math.PI);
            }
         } else {
            if (var0 > 1L) {
               return var8;
            }

            var47 = var2.range((float) -Math.PI, (float) Math.PI);
         }

         while (true) {
            float var33 = var47;
            float var35 = var2.range(0.7F, 1.35F);
            var8.circle(var35 * A(var33), var35 * g(var33), var2.range(0.012F, 0.028F), 0.0F);
            var30++;
            if (var7 == 0) {
               break;
            }

            if (var0 > 1L) {
               return var8;
            }

            var47 = var2.range((float) -Math.PI, (float) Math.PI);
         }
      }
   }

   private static float A(float var0, float var1, float var2) {
      float var3 = A(var2) / var0;
      float var4 = g(var2) / var1;
      return 1.0F / (float)Math.sqrt((double)(var3 * var3 + var4 * var4));
   }

   private static float A(float var0) {
      return (float)Math.cos((double)var0);
   }

   private static float g(float var0) {
      return (float)Math.sin((double)var0);
   }

   static float smin(float var0, float var1, float var2) {
      if (var2 <= 0.0F) {
         return Math.min(var0, var1);
      } else {
         float var3 = Math.max(var2 - Math.abs(var0 - var1), 0.0F) / var2;
         return Math.min(var0, var1) - var3 * var3 * var2 * 0.25F;
      }
   }

   static float unevenCapsule(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      var0 -= var2;
      var1 -= var3;
      var4 -= var2;
      var5 -= var3;
      float var8 = var4 * var4 + var5 * var5;
      float var9 = Math.abs((var0 * var5 - var1 * var4) / var8);
      float var10 = (var0 * var4 + var1 * var5) / var8;
      float var11 = var6 - var7;
      float var12 = (float)Math.sqrt((double)Math.max(var8 - var11 * var11, 1.0E-9F));
      float var13 = var12 * var10 - var11 * var9;
      float var14 = var12 * var9 + var11 * var10;
      float var15 = var9 * var9 + var10 * var10;
      if (var13 < 0.0F) {
         return (float)Math.sqrt((double)(var8 * var15)) - var6;
      } else {
         return var13 > var12 ? (float)Math.sqrt((double)Math.max(var8 * (var15 + 1.0F - 2.0F * var10), 0.0F)) - var7 : var14 - var6;
      }
   }

   static {
      long var0 = 29750412543180L;
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "äà\u009b3Q`.£üÔ\u009a\u009dî@!ç\u0012TôÓ\u0005ã^<;zxð\fR?DFè1idPJÕ¿2\u0018\u0083[ü\u001c\u0017\u0096Ñ~+\u0095ú\fË]@\u0002U4ë\u0095îê\u001f\u0092p\u009c\u008c5´Mv-\r\u008dºé\u0015Ú\u0095Z¯\u0014`;\u008a";
      int var5 = "äà\u009b3Q`.£üÔ\u009a\u009dî@!ç\u0012TôÓ\u0005ã^<;zxð\fR?DFè1idPJÕ¿2\u0018\u0083[ü\u001c\u0017\u0096Ñ~+\u0095ú\fË]@\u0002U4ë\u0095îê\u001f\u0092p\u009c\u008c5´Mv-\r\u008dºé\u0015Ú\u0095Z¯\u0014`;\u008a"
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
            long var29 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var29;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[13];
                     short var9 = 31348;
                     v = 512;
                     short var10 = 2343;
                     O = 2;
                     short var11 = 26967;
                     A = 1024;
                     short var12 = 4900;
                     j = 4;
                     short var13 = 25111;
                     S = 5;
                     short var14 = 4900;
                     J = 4;
                     short var15 = 30536;
                     h = 256;
                     short var16 = 4900;
                     n = 4;
                     H = new float[]{0.85F, 0.55F, 0.12F, 1.0F};
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var29;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "\u001f\u000e+ê·Lé«¨X¦!îÍÐØ";
                  var5 = "\u001f\u000e+ê·Lé«¨X¦!îÍÐØ".length();
                  var2 = 0;
            }

            int var18 = var2;
            var2 += 8;
            var7 = var4.substring(var18, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18232;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   static final class Inner_c {
      private long a;
      private static final long[] b;
      private static final Integer[] c;
      private static final long[] d;
      private static final Long[] e;

      Inner_c(long var1) {
         super();

         long var3 = 39657276047853L;
         long var10001 = var3 ^ 56525477069072L;
         int var5 = (int)((var3 ^ 56525477069072L) >>> 32);
         int var6 = (int)((var3 ^ 56525477069072L) << 32 >>> 48);
         int var7 = (int)(var10001 << 48 >>> 48);

         this.a = f(var5, (char)var6, (short)var7, var1 ^ 7146057691288625177L);
      }

      float next() {
         long var1 = 140552743451582L;
         long var10001 = var1 ^ 115093538421571L;
         int var3 = (int)((var1 ^ 115093538421571L) >>> 32);
         int var4 = (int)((var1 ^ 115093538421571L) << 32 >>> 48);
         int var5 = (int)(var10001 << 48 >>> 48);
         this.a += -7046029254386353131L;
         return (float)(f(var3, (char)var4, (short)var5, this.a) >>> 40) / 1.6777216E7F;
      }

      float range(float var1, float var2) {
         return var1 + (var2 - var1) * this.next();
      }

      float gauss() {
         float var1 = Math.max(this.next(), 1.0E-7F);
         float var2 = this.next();
         return (float)(Math.sqrt(-2.0 * Math.log((double)var1)) * Math.cos((Math.PI * 2) * (double)var2));
      }

      private static long f(int var0, char var1, short var2, long var3) {
         long var5 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
         var3 = (var3 ^ var3 >>> a(15402, 8825245737622598199L ^ var5)) * b(30657, 3924023613245845828L ^ var5);
         var3 = (var3 ^ var3 >>> a(7820, 4851392947709825171L ^ var5)) * b(20617, 4824022538830796301L ^ var5);
         return var3 ^ var3 >>> a(18962, 1059319172582769678L ^ var5);
      }

      static {
         long var6 = 13738676243034L;
         long[] var12 = new long[3];
         int var9 = 0;
         String var10 = "\u008eý]Ò\u0007Mø\u008eµï\b-°E\u000e¶²q5ÛÛßÚ/";
         int var11 = "\u008eý]Ò\u0007Mø\u008eµï\b-°E\u000e¶²q5ÛÛßÚ/".length();
         int var8 = 0;

         do {
            int var10001 = var8;
            var8 += 8;
            byte[] var13 = var10.substring(var10001, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var9++;
            long var10004 = (
                  ((long)var13[0] & 255L) << 56
                     | ((long)var13[1] & 255L) << 48
                     | ((long)var13[2] & 255L) << 40
                     | ((long)var13[3] & 255L) << 32
                     | ((long)var13[4] & 255L) << 24
                     | ((long)var13[5] & 255L) << 16
                     | ((long)var13[6] & 255L) << 8
                     | (long)var13[7] & 255L
               )
               ^ var6;
            byte var10003 = -1;
            var12[var10001] = var10004;
         } while (var8 < var11);

         b = var12;
         c = new Integer[3];
         long[] var4 = new long[2];
         int var1 = 0;
         String var2 = "Ö\"\fLÝ\u0086MA\u0089,²Åðì\u001eZ";
         int var3 = "Ö\"\fLÝ\u0086MA\u0089,²Åðì\u001eZ".length();
         int var0 = 0;

         do {
            int var15 = var0;
            var0 += 8;
            byte[] var5 = var2.substring(var15, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var15 = var1++;
            long var18 = (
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
            byte var17 = -1;
            var4[var15] = var18;
         } while (var0 < var3);

         d = var4;
         e = new Long[2];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 3808;
         if (c[var3] == null) {
            c[var3] = (int)(b[var3] ^ var1);
         }

         return c[var3];
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 18041) & 32767;
         if (e[var3] == null) {
            e[var3] = d[var3] ^ var1;
         }

         return e[var3];
      }
   }

   private static final class Inner_j {
      private final List<float[]> y = new ArrayList<>();

      void circle(float var1, float var2, float var3, float var4) {
         this.y.add(new float[]{0.0F, var1, var2, var3, var4, var1, var2, var3});
      }

      void capsule(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         float var8 = (var1 + var3) * 0.5F;
         float var9 = (var2 + var4) * 0.5F;
         float var10 = (float)Math.hypot((double)(var3 - var1), (double)(var4 - var2)) * 0.5F + Math.max(var5, var6);
         this.y.add(new float[]{1.0F, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      }

      float distance(float var1, float var2) {
         float var3 = Float.MAX_VALUE;

         for (float[] var5 : this.y) {
            float var6 = var5[0] == 0.0F ? var5[4] : var5[7];
            float var7 = var5[0] == 0.0F ? var5[5] : var5[8];
            float var8 = var5[0] == 0.0F ? var5[6] : var5[9];
            float var9 = var5[0] == 0.0F ? var5[7] : var5[10];
            float var10 = (float)Math.hypot((double)(var1 - var7), (double)(var2 - var8)) - var9;
            if (var3 == Float.MAX_VALUE || !(var10 >= var3 + Math.max(var6, 0.0F))) {
               float var11 = var5[0] == 0.0F
                  ? (float)Math.hypot((double)(var1 - var5[1]), (double)(var2 - var5[2])) - var5[3]
                  : HitsplashISO88591.unevenCapsule(var1, var2, var5[1], var5[2], var5[3], var5[4], var5[5], var5[6]);
               var3 = var3 == Float.MAX_VALUE ? var11 : HitsplashISO88591.smin(var3, var11, var6);
            }
         }

         return var3;
      }
   }
}
