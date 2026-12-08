package dev.purxiy.features.home;

import java.util.SplittableRandom;

final class HomeGrassBlockSide {
   static final int A;
   static final int h;
   static final int C;
   static final int b;
   static final int X;
   static final int l;
   static final int u;
   static final float r = 63.875F;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;

   private HomeGrassBlockSide() {
   }

   static HomeISO88591[] terrain(HomeISO885915 var0, HomeDirt var1) {
      long var2 = 119116916997986L;
      long var10001 = var2 ^ 8370971316431L;
      int var4 = (int)((var2 ^ 8370971316431L) >>> 48);
      int var5 = (int)((var2 ^ 8370971316431L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      var10001 = var2 ^ 17863046030920L;
      int var7 = (int)((var2 ^ 17863046030920L) >>> 48);
      int var8 = (int)((var2 ^ 17863046030920L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = (var2 ^ 67996074094914L) >>> 32;
      int var12 = (int)((var2 ^ 67996074094914L) << 32 >>> 32);
      HomeISO88591 var13 = new HomeISO88591(48000);
      HomeISO88591 var14 = new HomeISO88591(2000);
      HomeISO88591.y var15 = var0::solid;
      byte var16 = 64;

      for (int var17 = -var16; var17 < var16; var17++) {
         for (int var18 = -var16; var18 < var16; var18++) {
            int var19 = HomeISO885915.index(var18, var17);
            int var20 = var0.m[var19];
            byte var21 = var0.g[var19];
            var13.face(
               var18,
               var20,
               var17,
               1,
               s((short)var7, var8, var1, (short)var9, var21),
               var21 == 0 ? 9551193 : 16777215,
               false,
               var15,
               255,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );

            for (int var22 = 2; var22 <= 5; var22++) {
               int var23 = var18 + (var22 == 4 ? -1 : (var22 == 5 ? 1 : 0));
               int var24 = var17 + (var22 == 2 ? -1 : (var22 == 3 ? 1 : 0));
               if (HomeISO885915.inside(var23, var24)) {
                  int var25 = var0.m[HomeISO885915.index(var23, var24)];

                  for (int var26 = var25 + 1; var26 <= var20; var26++) {
                     int var27 = var20 - var26;
                     if (var27 == 0 && var21 == 0) {
                        var13.face(var18, var26, var17, var22, var1.block("grass_block_side"), 16777215, false, var15, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                        var13.face(var18, var26, var17, var22, var1.block("grass_block_side_overlay"), 9551193, false, var15, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                     } else {
                        float[] var10000;
                        if (var27 == 0) {
                           var10000 = d(var10, var1, var21, var12);
                        } else if (var27 < 4) {
                           String var32;
                           if (var21 == 1) {
                              int var31 = 293990010 + 12989;
                              var32 = "sand";
                           } else {
                              int var33 = 293990010 + 12944;
                              int var36 = -293990010 + -18451;
                              int var39 = (int)var2;
                              var32 = "dirt";
                           }

                           var10000 = var1.block(var32);
                        } else {
                           int var34 = 293990010 + 12936;
                           int var37 = -293990010 + -18226;
                           int var40 = (int)var2;
                           var10000 = var1.block("stone");
                        }

                        float[] var28 = var10000;
                        var13.face(var18, var26, var17, var22, var28, 16777215, false, var15, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                     }
                  }
               }
            }

            if (var20 < 63) {
               int var35 = 293990010 + 12981;
               int var38 = 293990010 + 25335;
               int var41 = (int)var2;
               float[] var29 = var1.block("water_still");
               var14.vertex((float)var18, 63.875F, (float)var17, var29[0], var29[1], 4159204, 255, 0.0F, 0.0F, 0.0F, 0.0F);
               var14.vertex((float)var18, 63.875F, (float)(var17 + 1), var29[0], var29[3], 4159204, 255, 0.0F, 0.0F, 0.0F, 0.0F);
               var14.vertex((float)(var18 + 1), 63.875F, (float)(var17 + 1), var29[2], var29[3], 4159204, 255, 0.0F, 0.0F, 0.0F, 0.0F);
               var14.vertex((float)(var18 + 1), 63.875F, (float)var17, var29[2], var29[1], 4159204, 255, 0.0F, 0.0F, 0.0F, 0.0F);
            }

            Y((short)var4, var13, (short)var5, var0, var1, var18, var17, var19, var20, var6);
         }
      }

      return new HomeISO88591[]{var13, var14};
   }
   private static void Y(short var0, HomeISO88591 var1, short var2, HomeISO885915 var3, HomeDirt var4, int var5, int var6, int var7, int var8, int var9) {
      byte var10000 = 0;
      byte var28 = 0;
      long var38 = 0L;
      byte var30 = 0;
      long var10 = (long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var9 << 32 >>> 32;
      int var12 = (int)((var10 ^ 22138163222201L) >>> 48);
      long var13 = (var10 ^ 22138163222201L) << 16 >>> 16;
      long var15 = var10 ^ 44046231287853L;
      byte var18 = var3.W[var7];
      byte var17 = 0;
      if (var18 != 0) {
         float[] var42 = null;
         HomeISO88591 var27;
         float var10001;
         float var10002;
         float var10003;
         float var10004;
         float[] var10005;
         int var10006;
         int var10007;
         long var10008;
         label194: {
            float var22;
            float var23;
            float var24;
            label195: {
               label176: {
                  SplittableRandom var19;
                  label162: {
                     label177: {
                        label160: {
                           label178: {
                              label158: {
                                 label179: {
                                    label156: {
                                       label180: {
                                          label154: {
                                             label153: {
                                                label181: {
                                                   label151: {
                                                      label182: {
                                                         label183: {
                                                            var19 = new SplittableRandom(
                                                               var3.l
                                                                  ^ (long)var5 * b(24363, 7267614001333003555L ^ var10)
                                                                     + (long)var6 * b(14262, 5381399506240114111L ^ var10)
                                                            );
                                                            var10000 = var17;
                                                            float var20 = (var19.nextFloat() - 0.5F) * 0.4F;
                                                            float var21 = (var19.nextFloat() - 0.5F) * 0.4F;
                                                            var22 = (float)var5 + var20;
                                                            var23 = (float)(var8 + 1);
                                                            var24 = (float)var6 + var21;
                                                            if (var9 > 0) {
                                                               if (var17 == 0) {
                                                                  switch (var18) {
                                                                     case 1:
                                                                        var1.cross(
                                                                           var22,
                                                                           var23,
                                                                           var24,
                                                                           1.0F,
                                                                           var4.block(a(356772540 - 14581, -356772540 - -22972, (int)var10)),
                                                                           a(6393, 5057447908489474203L ^ var10),
                                                                           a(7463, 7681035049659675982L ^ var10),
                                                                           0.0F
                                                                        );
                                                                        break;
                                                                     case 2:
                                                                        break label153;
                                                                     case 3:
                                                                        break label183;
                                                                     case 4:
                                                                     case 5:
                                                                     case 6:
                                                                     case 7:
                                                                     case 8:
                                                                     case 9:
                                                                     case 10:
                                                                     default:
                                                                        var27 = var1;
                                                                        var10001 = var22;
                                                                        var10002 = var23;
                                                                        var10003 = var24;
                                                                        var10004 = 1.0F;
                                                                        var10005 = var4.block(U((char)var12, var13, var18));
                                                                        var10006 = a(16268, 2194671669154355170L ^ var10);
                                                                        var10007 = 7488;
                                                                        var10008 = 5930328737875342634L ^ var10;
                                                                        break label194;
                                                                     case 11:
                                                                        break label180;
                                                                     case 12:
                                                                        break label179;
                                                                     case 13:
                                                                        break label178;
                                                                     case 14:
                                                                        break label177;
                                                                     case 15:
                                                                        var27 = var1;
                                                                        if (var2 <= 0) {
                                                                           break label195;
                                                                        }

                                                                        var1.flat(
                                                                           (float)var5,
                                                                           63.887F,
                                                                           (float)var6,
                                                                           var4.block(a(356772540 - 14537, -356772540 - -23707, (int)var10)),
                                                                           a(17718, 5836847050758516050L ^ var10),
                                                                           var19.nextInt(4),
                                                                           a(16728, 4657981616862521662L ^ var10),
                                                                           0.0F
                                                                        );
                                                                        var28 = var17;
                                                                        break label176;
                                                                     case 16:
                                                                        var27 = var1;
                                                                        break label195;
                                                                     case 17:
                                                                        break label151;
                                                                  }
                                                               }

                                                               var10000 = var17;
                                                            }

                                                            if (var0 < 0) {
                                                               break label182;
                                                            }

                                                            if (var10000 == 0) {
                                                               return;
                                                            }
                                                         }

                                                         var27 = var1;
                                                         var10001 = var22;
                                                         var10002 = var23;
                                                         var10003 = var24;
                                                         var10004 = 1.0F;
                                                         var10005 = var4.block(a(356772540 - 14547, 356772540 - 5374, (int)var10));
                                                         var10006 = 24300;
                                                         if (var0 < 0) {
                                                            break label181;
                                                         }

                                                         var1.cross(
                                                            var22,
                                                            var23,
                                                            var24,
                                                            1.0F,
                                                            var10005,
                                                            a(24300, 612758759682242185L ^ var10),
                                                            a(7488, 5930328737875342634L ^ var10),
                                                            0.0F
                                                         );
                                                         var10000 = var17;
                                                      }

                                                      if (var10000 == 0) {
                                                         return;
                                                      }
                                                   }

                                                   var27 = var1;
                                                   if (var2 <= 0) {
                                                      break label154;
                                                   }

                                                   var10001 = var22;
                                                   var10002 = var23;
                                                   var10003 = var24;
                                                   var10004 = 1.0F;
                                                   var10005 = var4.block(a(356772540 - 14554, -356772540 - -16041, (int)var10));
                                                   var10006 = a(24300, 612758759682242185L ^ var10);
                                                }

                                                var27.cross(
                                                   var10001, var10002, var10003, var10004, var10005, var10006, a(7488, 5930328737875342634L ^ var10), 0.0F
                                                );
                                                if (var17 == 0) {
                                                   return;
                                                }
                                             }

                                             var27 = var1;
                                          }

                                          var10001 = var22;
                                          var10002 = var23;
                                          var10003 = var24;
                                          if (var2 <= 0) {
                                             break label156;
                                          }

                                          z(
                                             var27,
                                             var22,
                                             var23,
                                             var24,
                                             var15,
                                             var4.block(a(356772540 - 14536, -356772540 - -16939, (int)var10)),
                                             var4.block(a(356772540 - 14549, -356772540 - -25775, (int)var10)),
                                             a(24300, 612758759682242185L ^ var10)
                                          );
                                          if (var17 == 0) {
                                             return;
                                          }
                                       }

                                       var27 = var1;
                                       var10001 = var22;
                                       var10002 = var23;
                                       var10003 = var24;
                                    }

                                    var10005 = var4.block(a(356772540 - 14584, 356772540 - 26953, (int)var10));
                                    var38 = var15;
                                    if (var0 < 0) {
                                       break label158;
                                    }

                                    z(
                                       var27,
                                       var10001,
                                       var10002,
                                       var10003,
                                       var15,
                                       var10005,
                                       var4.block(a(356772540 - 14580, 356772540 - 9529, (int)var10)),
                                       a(22823, 2290977747658535240L ^ var10)
                                    );
                                    if (var17 == 0) {
                                       return;
                                    }
                                 }

                                 var27 = var1;
                                 var10001 = var22;
                                 var10002 = var23;
                                 var10003 = var24;
                                 var10005 = var4.block(a(356772540 - 14576, 356772540 - 26039, (int)var10));
                                 var38 = var15;
                              }

                              var42 = var4.block(a(356772540 - 14550, 356772540 - 1262, (int)var10));
                              var10007 = 16268;
                              if (var9 < 0) {
                                 break label160;
                              }

                              z(var27, var10001, var10002, var10003, var38, var10005, var42, a(16268, 2194671669154355170L ^ var10));
                              if (var17 == 0) {
                                 return;
                              }
                           }

                           var27 = var1;
                           var10001 = var22;
                           var10002 = var23;
                           var10003 = var24;
                           var10005 = var4.block(a(356772540 - 14552, 356772540 - 22306, (int)var10));
                           var38 = var15;
                           var42 = var4.block(a(356772540 - 14529, 356772540 - 19889, (int)var10));
                           var10007 = a(16268, 2194671669154355170L ^ var10);
                        }

                        z(var27, var10001, var10002, var10003, var38, var10005, var42, var10007);
                        var30 = var17;
                        if (var0 < 0) {
                           break label162;
                        }

                        if (var17 == 0) {
                           return;
                        }
                     }

                     var30 = (byte)(var3.caneHeight(var5, var6));
                  }

                  int var25 = var30;
                  int var26 = 0;

                  label104:
                  while (true) {
                     if (var26 < var25) {
                        var1.cross(
                           (float)var5,
                           var23 + (float)var26,
                           (float)var6,
                           1.0F,
                           var4.block(a(356772540 - 14525, -356772540 - -19424, (int)var10)),
                           a(24300, 612758759682242185L ^ var10),
                           a(7488, 5930328737875342634L ^ var10),
                           0.0F,
                           var23
                        );
                        if (var0 >= 0) {
                           if (var17 != 0) {
                              return;
                           }

                           var26++;
                        }

                        if (var17 == 0) {
                           continue;
                        }
                     }

                     while (var0 < 0) {
                        if (var0 >= 0) {
                           if (var17 != 0) {
                              return;
                           }

                           var26++;
                        }

                        if (var17 == 0) {
                           continue label104;
                        }
                     }

                     var28 = var17;
                     if (var9 <= 0) {
                        break;
                     }

                     if (var17 == 0) {
                        return;
                     }

                     var27 = var1;
                     if (var2 <= 0) {
                        break label195;
                     }

                     var1.flat(
                        (float)var5,
                        63.887F,
                        (float)var6,
                        var4.block(a(356772540 - 14537, -356772540 - -23707, (int)var10)),
                        a(17718, 5836847050758516050L ^ var10),
                        var19.nextInt(4),
                        a(16728, 4657981616862521662L ^ var10),
                        0.0F
                     );
                     var28 = var17;
                     break;
                  }
               }

               if (var28 == 0) {
                  return;
               }

               var27 = var1;
            }

            var10001 = (float)var5;
            var10002 = var23;
            var10003 = (float)var6;
            var10004 = 1.0F;
            var10005 = var4.block(a(356772540 - 14585, -356772540 - -18514, (int)var10));
            var10006 = a(16268, 2194671669154355170L ^ var10);
            var10007 = 7488;
            var10008 = 5930328737875342634L ^ var10;
            if (var2 > 0) {
               var27.cross(var10001, var23, var10003, 1.0F, var10005, var10006, a(7488, var10008), 0.0F);
               var1.cross(
                  (float)var5,
                  var23,
                  (float)var6,
                  1.0F,
                  var4.block(a(356772540 - 14555, -356772540 - -13, (int)var10)),
                  a(16268, 2194671669154355170L ^ var10),
                  a(9030, 1641651442772478758L ^ var10),
                  0.0F
               );
               if (var17 == 0) {
                  return;
               }

               var27 = var1;
               var10001 = var22;
               var10002 = var23;
               var10003 = var24;
               var10004 = 1.0F;
               var10005 = var4.block(U((char)var12, var13, var18));
               var10006 = a(16268, 2194671669154355170L ^ var10);
               var10007 = 7488;
               var10008 = 5930328737875342634L ^ var10;
            }
         }

         var27.cross(var10001, var10002, var10003, var10004, var10005, var10006, a(var10007, var10008), 0.0F);
      }
   }

   private static void z(HomeISO88591 var0, float var1, float var2, float var3, long var4, float[] var6, float[] var7, int var8) {
      var0.cross(var1, var2, var3, 1.0F, var6, var8, a(7488, 5930372775035374855L ^ var4), 0.0F, var2);
      var0.cross(var1, var2 + 1.0F, var3, 1.0F, var7, var8, a(7488, 5930372775035374855L ^ var4), 0.0F, var2);
   }

   private static String U(char var0, long var1, byte var3) {
      long var4 = (long)var0 << 48 | var1 << 16 >>> 16;

      return switch (var3) {
         case 4 -> a(1679399910 - 13460, 1679399910 - 11180, (int)var4);
         case 5 -> a(1679399910 - 13463, -1679399910 - -27124, (int)var4);
         case 6 -> a(1679399910 - 13461, -1679399910 - -14871, (int)var4);
         case 7 -> a(1679399910 - 13419, 1679399910 - 8218, (int)var4);
         case 8 -> a(1679399910 - 13458, -1679399910 - -7506, (int)var4);
         case 9 -> a(1679399910 - 13471, -1679399910 - -30008, (int)var4);
         case 10 -> a(1679399910 - 13467, -1679399910 - -((char)-30478), (int)var4);
         default -> a(1679399910 - 13474, 1679399910 - 9044, (int)var4);
      };
   }

   private static float[] s(short var0, int var1, HomeDirt var2, short var3, byte var4) {
      long var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48;

      return switch (var4) {
         case 0 -> var2.block(a(17170170 - (char)-18543, -17170170 - -((char)-30212), (int)var5));
         case 1 -> var2.block(a(17170170 - (char)-18564, 17170170 - (char)-17495, (int)var5));
         case 2 -> var2.block(a(17170170 - (char)-18556, 17170170 - (char)-4125, (int)var5));
         case 3 -> var2.block(a(17170170 - (char)-18514, 17170170 - (char)-9625, (int)var5));
         case 4 -> var2.block(a(17170170 - (char)-18503, -17170170 - -((char)-19235), (int)var5));
         default -> var2.block(a(17170170 - (char)-18515, -17170170 - -((char)-6564), (int)var5));
      };
   }

   private static float[] d(long var0, HomeDirt var2, byte var3, int var4) {
      long var5 = var0 << 32 | (long)var4 << 32 >>> 32;
      long var10001 = var5 ^ 50476625483530L;
      int var7 = (int)((var5 ^ 50476625483530L) >>> 48);
      int var8 = (int)((var5 ^ 50476625483530L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      return var3 == 0 ? var2.block(a(-2142077010 + -((char)-4249), 2142077010 + (char)-20458, (int)var5)) : s((short)var7, var8, var2, (short)var9, var3);
   }

   static HomeISO88591 forest(HomeISO885915 var0, HomeBirch2 var1, HomeDirt var2) {
      long var3 = 9079541421970L;
      long var10001 = var3 ^ 118870209892022L;
      int var5 = (int)((var3 ^ 118870209892022L) >>> 32);
      int var6 = (int)((var3 ^ 118870209892022L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var3 ^ 104212452244278L;
      HomeISO88591 var10 = new HomeISO88591(40000);
      HomeISO88591.y var11 = (var4, var5x, var6x) -> {
         Object var10000;
         label48: {
            boolean var7x = false;
            var10000 = var0;
            int var10001x = 0;
            if (var8 >= 1L) {
               if (false) {
                  break label48;
               }

               var10001x = var4;
            }

            boolean var9 = var0.solid(var10001x, var5x, var6x);
            if (var8 <= 0L) {
               return var9;
            }

            if (var9) {
               return true;
            }

            var10000 = var1.M.get(dev.purxiy.features.home.HomeBirch2.pack(var4, var5x, var6x));
         }

         HomeBirch2.Inner_p var8x = (HomeBirch2.Inner_p)var10000;
         if (var8x != null) {
            if (var8x.log()) {
               return true;
            }

            byte var11x = 0;
            if (var8 >= 1L) {
               if (false) {
                  return ((var8x.R) != 0);
               }

               var11x = 3;
            }

            if (var8x.R == var11x) {
               return true;
            }
         }

         return false;
      };

      for (HomeBirch2.v var13 : var1.m) {
         String var14 = wood(var13.x);

         int var15 = switch (var13.x) {
            case t, p -> 8431445;
            case I -> 6396257;
            case j -> 16777215;
            default -> 7842607;
         };
         float[] var16 = var2.block(var14 + "_log");
         float[] var17 = var2.block(var14 + "_log_top");
         float[] var18 = var2.block(var14 + "_leaves");

         label119:
         for (HomeBirch2.Inner_p var20 : var13.p) {
            float var21;
            int var22;
            switch (var20.R) {
               case 3:
                  int var28 = 0;

                  while (true) {
                     if (var28 >= 6) {
                        continue label119;
                     }

                     if (!f(var0, var5, (short)var6, var20, (short)var7, var28)) {
                        var10.face(
                           var20.v,
                           var20.P,
                           var20.X,
                           var28,
                           var18,
                           var15,
                           false,
                           var11,
                           253,
                           (float)var20.v + 0.5F,
                           (float)var20.P + 0.5F,
                           (float)var20.X + 0.5F,
                           var20.d
                        );
                     }

                     var28++;
                  }
               case 4:
                  float var29 = (float)var20.v;
                  float var35 = (float)var20.P;
                  float var41 = (float)var20.X;
                  var10.cross(var29, var35, var41, 1.0F, var2.block(var14 + "_sapling"), 16777215, 252, var20.d);
                  continue;
               default:
                  var21 = var20.R == 0 ? (float)var20.P : (float)var20.P + 0.5F;
                  var22 = 0;
            }

            for (; var22 < 6; var22++) {
               if (!f(var0, var5, (short)var6, var20, (short)var7, var22)) {
                  boolean var23 = var20.R == 0 && var22 <= 1 || var20.R == 1 && var22 >= 4 || var20.R == 2 && (var22 == 2 || var22 == 3);
                  boolean var24 = !var23 && (var20.R == 1 && var22 <= 3 || var20.R == 2 && var22 >= 4);
                  var10.face(
                     var20.v,
                     var20.P,
                     var20.X,
                     var22,
                     var23 ? var17 : var16,
                     16777215,
                     var24,
                     var11,
                     254,
                     (float)var20.v + 0.5F,
                     var21,
                     (float)var20.X + 0.5F,
                     var20.d
                  );
               }
            }
         }
      }

      for (HomeBirch2.Inner_p var26 : var1.f) {
         SplittableRandom var27 = new SplittableRandom(var1.D ^ (long)var26.v * 73428767L + (long)var26.X * 912931L);
         switch (var26.R) {
            case 5:
               float var32 = (float)var26.v;
               float var38 = (float)var26.P + 0.02F;
               float var44 = (float)var26.X;
               int var47 = -19398360 + -((char)-18603);
               int var49 = 19398360 + (char)-2240;
               int var52 = (int)var3;
               var10.flat(var32, var38, var44, var2.block("pink_petals"), 16777215, var27.nextInt(4), 250, var26.d);
               break;
            case 6:
               float var31 = (float)var26.v;
               float var37 = (float)var26.P + 0.02F;
               float var43 = (float)var26.X;
               int var48 = 19398360 + (char)-2542;
               int var51 = (int)var3;
               var10.flat(var31, var37, var43, var2.block("leaf_litter"), 11762247, var27.nextInt(4), 250, var26.d);
               break;
            default:
               float var30 = (float)var26.v;
               float var36 = (float)var26.P;
               float var42 = (float)var26.X;
               int var50 = 19398360 + (char)-4458;
               int var53 = (int)var3;
               var10.cross(var30, var36, var42, 1.0F, var2.block("fern"), 9551193, 249, var26.d);
         }
      }

      return var10;
   }

   private static boolean f(HomeISO885915 var0, int var1, short var2, HomeBirch2.Inner_p var3, short var4, int var5) {
      boolean var8 = false;
      int var10001;
      if (var5 == 4) {
         var10001 = -1;
      } else {
         label73: {
            var10001 = var5;
            byte var10002 = 0;
            if (var2 >= 0) {
               if (false) {
                  break label73;
               }

               var10002 = 5;
            }

            var10001 = var5 == var10002 ? 1 : 0;
         }
      }

      int var9;
      label77: {
         var9 = var3.v + var10001;
         var10001 = var5;
         byte var14 = 0;
         if (var4 < 0) {
            if (true) {
               if (var5 == 0) {
                  var10001 = -1;
                  break label77;
               }

               var10001 = var5;
            }

            var14 = 0;
         }

         if (var1 >= 0) {
            if (var14 != 0) {
               break label77;
            }

            var14 = 1;
         }

         var10001 = var10001 == var14 ? 1 : 0;
      }

      int var10;
      label78: {
         var10 = var3.P + var10001;
         var10001 = var5;
         byte var15 = 0;
         if (var1 > 0) {
            if (true) {
               if (var5 == 2) {
                  var10001 = -1;
                  break label78;
               }

               var10001 = var5;
            }

            var15 = 0;
         }

         if (var4 < 0) {
            if (var15 != 0) {
               break label78;
            }

            var15 = 3;
         }

         var10001 = var10001 == var15 ? 1 : 0;
      }

      int var11 = var3.X + var10001;
      return var0.solid(var9, var10, var11);
   }

   static String wood(HomeBirch2.x var0) {
      long var1 = 88175932751989L;
      String var3;
      switch (var0) {
         case t:
         case p:
            int var6 = 254144730 + 27987;
            int var9 = 254144730 + 15190;
            int var12 = (int)var1;
            var3 = "birch";
            break;
         case I:
            int var5 = 254144730 + 28001;
            int var8 = 254144730 + 4142;
            int var11 = (int)var1;
            var3 = "spruce";
            break;
         case j:
            int var4 = 254144730 + 27976;
            int var7 = 254144730 + 31784;
            int var10 = (int)var1;
            var3 = "cherry";
            break;
         default:
            var3 = "oak";
      }

      return var3;
   }
   static {
      String[] var19 = new String[46];
      int var17 = 0;
      String var16 = "\u0018\u000e\u0099%\u0081o1<]uérÆë[\u0018ØÔ\u0081~\u0082\u0004QQQØhÇñ[Np\u000e\u0003\u008f\u000eEmÏE\u000b\u0092õ2:6¸i\u0014¿db\u000bì.\n`a\u008cÿMDç\u001e\u0007\u008d\u0087\u0010Û1Ú\u0093\u0005´Õèã\u0096\n\u0019\u0006.\u0087\u0013¶ÙIæ²\u0004á\u000e\u0094Í\rBíwñ \u001c»×þÈeN¯\u000eÐ\u0018ü\u0089\u00ad>\r$ÔÊs¼<c\f©îTÑýOõ;Þáå'\u0004îFuÄ\u0004#-I½\u0006m÷²^\u0085ü\u000b> Z\u0097OíØtUh)\u0015îJuÃxT¢=Z\u0016½ý|Á_¢(Èýûà\u0006+\u00ad4\u0096\u009er\n\u0092\u0006XÑ~¡îè\u0086E\u0003áU¥\u0005G\u0088\u0096HY\u0006¯\u008fïMÊe\t\u0086r±BA=tu>\u0004ó\u001b}á\u0004\u0002äC\u001e\t.ã3þ,Ò[Ý{\u0010~ÓU\u009e\u0018\u0018\u0002Ò;¨%ÉX\u009a{H\u0011ÎÔ?\u0010Õ\r\u0002B5\u0006O3»B\u0088çö\u0005Ýª\u0097Ù*\u000bX\u009f Ü\f´9~IÙ\u0083\bKo\u0094{ À¿\u000b\u000bzq¿*i\n\u008eÝÛTX\u0006\u009fæi=\u0089ú\u0004\u0094\u00929\u007f\bs©ËóÔàk6\u0010\u0005ó\u009f2=d\u0018Ø\u008a)ýrlÆ\u0011u\u0005± 4+í\u0004d\u008afÊ\u0004\u008a\u0094O¡\t\u001e\u0082>ÞÉ@<Ú7\bdÇ'ÕµÌ\u0013\u001a\u0005\u008aýS\u0080\u0001\u000bJ1K\u009a\u0013¹\u0081øà \u0089\f=ÝZ5E=»u\u0017(Ü\u001e\u0004á\u0086ÖK";
      int var18 = "\u0018\u000e\u0099%\u0081o1<]uérÆë[\u0018ØÔ\u0081~\u0082\u0004QQQØhÇñ[Np\u000e\u0003\u008f\u000eEmÏE\u000b\u0092õ2:6¸i\u0014¿db\u000bì.\n`a\u008cÿMDç\u001e\u0007\u008d\u0087\u0010Û1Ú\u0093\u0005´Õèã\u0096\n\u0019\u0006.\u0087\u0013¶ÙIæ²\u0004á\u000e\u0094Í\rBíwñ \u001c»×þÈeN¯\u000eÐ\u0018ü\u0089\u00ad>\r$ÔÊs¼<c\f©îTÑýOõ;Þáå'\u0004îFuÄ\u0004#-I½\u0006m÷²^\u0085ü\u000b> Z\u0097OíØtUh)\u0015îJuÃxT¢=Z\u0016½ý|Á_¢(Èýûà\u0006+\u00ad4\u0096\u009er\n\u0092\u0006XÑ~¡îè\u0086E\u0003áU¥\u0005G\u0088\u0096HY\u0006¯\u008fïMÊe\t\u0086r±BA=tu>\u0004ó\u001b}á\u0004\u0002äC\u001e\t.ã3þ,Ò[Ý{\u0010~ÓU\u009e\u0018\u0018\u0002Ò;¨%ÉX\u009a{H\u0011ÎÔ?\u0010Õ\r\u0002B5\u0006O3»B\u0088çö\u0005Ýª\u0097Ù*\u000bX\u009f Ü\f´9~IÙ\u0083\bKo\u0094{ À¿\u000b\u000bzq¿*i\n\u008eÝÛTX\u0006\u009fæi=\u0089ú\u0004\u0094\u00929\u007f\bs©ËóÔàk6\u0010\u0005ó\u009f2=d\u0018Ø\u008a)ýrlÆ\u0011u\u0005± 4+í\u0004d\u008afÊ\u0004\u008a\u0094O¡\t\u001e\u0082>ÞÉ@<Ú7\bdÇ'ÕµÌ\u0013\u001a\u0005\u008aýS\u0080\u0001\u000bJ1K\u009a\u0013¹\u0081øà \u0089\f=ÝZ5E=»u\u0017(Ü\u001e\u0004á\u0086ÖK"
         .length();
      char var15 = 15;
      int var23 = -1;

      label79:
      while (true) {
         String var10000 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            char[] var55;
            label74: {
               char[] var34 = var10000.toCharArray();
               int var10003 = var34.length;
               int var20 = 0;
               var55 = var34;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var34;
                  var10004 = var20;
               } else {
                  var55 = var34;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label74;
                  }

                  var65 = var34;
                  var10004 = var20;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var20 % 7) {
                     case 0 -> 40;
                     case 1 -> 125;
                     case 2 -> 117;
                     case 3 -> 4;
                     case 4 -> 34;
                     case 5 -> 9;
                     default -> 58;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var55;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var65 = var55;
                     var10004 = var20;
                  }
               }
            }

            String var72 = new String(var55).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var72;
                  if ((var23 += var15) >= var18) {
                     a = var19;
                     c = new String[46];
                     long var6 = 61805664416991L;
                     long[] var12 = new long[16];
                     int var9 = 0;
                     String var10 = "Fð\u001b\u0099\u0092ð\u0096°acóÖ\u0005\u0095öì|²«ÎF\u0099\u0090¬:®\u009e\u0085ç¡v©eZªA®\u008cr³À¼ìì#N!V\u0001º\u000b5épv\u0010Iÿõó> P¢Ï%TêK¶.£/Ï±5C°f'Â\u0018x%ÝÉ\"%ÜO\"Ñß¥®Çñ9Û;\u0003\u009fso\u008eÔ4\u0095À\u0092\u0095Å";
                     int var11 = "Fð\u001b\u0099\u0092ð\u0096°acóÖ\u0005\u0095öì|²«ÎF\u0099\u0090¬:®\u009e\u0085ç¡v©eZªA®\u008cr³À¼ìì#N!V\u0001º\u000b5épv\u0010Iÿõó> P¢Ï%TêK¶.£/Ï±5C°f'Â\u0018x%ÝÉ\"%ÜO\"Ñß¥®Çñ9Û;\u0003\u009fso\u008eÔ4\u0095À\u0092\u0095Å"
                        .length();
                     int var8 = 0;

                     label53:
                     while (true) {
                        int var41 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var41, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var12;
                        var41 = var9++;
                        long var61 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var73 = -1;

                        while (true) {
                           long var77 = var61 ^ var6;
                           switch (var73) {
                              case 0:
                                 var25[var41] = var77;
                                 if (var8 >= var11) {
                                    d = var12;
                                    e = new Integer[16];
                                    short var26 = 23739;
                                    h = 7842607;
                                    short var27 = 29291;
                                    C = 8431445;
                                    short var28 = 23771;
                                    b = 6396257;
                                    short var29 = 13809;
                                    A = 9551193;
                                    short var30 = 4367;
                                    u = 2129968;
                                    short var31 = 16314;
                                    X = 11762247;
                                    short var32 = 25767;
                                    l = 4159204;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "J®Á«\u009e\u0005øîdÛ\u0093\u0090\u0093\u0094\u0011N";
                                    int var3 = "J®Á«\u009e\u0005øîdÛ\u0093\u0090\u0093\u0094\u0011N".length();
                                    int var0 = 0;

                                    do {
                                       int var51 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var51, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var51 = var1++;
                                       var77 = (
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
                                       byte var75 = -1;
                                       var4[var51] = var77;
                                    } while (var0 < var3);

                                    f = var4;
                                    g = new Long[2];
                                    break label79;
                                 }
                                 break;
                              default:
                                 var25[var41] = var77;
                                 if (var8 < var11) {
                                    continue label53;
                                 }

                                 var10 = "\u0018p¤î\u008f\"Ä\u008a\u0018@YÏ\u0016\b;·";
                                 var11 = "\u0018p¤î\u008f\"Ä\u008a\u0018@YÏ\u0016\b;·".length();
                                 var8 = 0;
                           }

                           int var43 = var8;
                           var8 += 8;
                           var13 = var10.substring(var43, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var12;
                           var41 = var9++;
                           var61 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var73 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var19[var17++] = var72;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label79;
                  }

                  var16 = "]9ãËN\u0093\u001c£â\u0080X\f\u009e\u0093{ø¹3\u009aÑ]\u008b]N";
                  var18 = "]9ãËN\u0093\u001c£â\u0080X\f\u009e\u0093{ø¹3\u009aÑ]\u008b]N".length();
                  var15 = 11;
                  var23 = -1;
            }

            var10000 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 7747) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 219;
            case 1 -> 208;
            case 2 -> 204;
            case 3 -> 228;
            case 4 -> 112;
            case 5 -> 199;
            case 6 -> 184;
            case 7 -> 74;
            case 8 -> 143;
            case 9 -> 218;
            case 10 -> 225;
            case 11 -> 215;
            case 12 -> 40;
            case 13 -> 44;
            case 14 -> 94;
            case 15 -> 124;
            case 16 -> 229;
            case 17 -> 65;
            case 18 -> 13;
            case 19 -> 162;
            case 20 -> 223;
            case 21 -> 101;
            case 22 -> 178;
            case 23 -> 140;
            case 24 -> 155;
            case 25 -> 170;
            case 26 -> 183;
            case 27 -> 116;
            case 28 -> 249;
            case 29 -> 245;
            case 30 -> 207;
            case 31 -> 78;
            case 32 -> 190;
            case 33 -> 166;
            case 34 -> 158;
            case 35 -> 136;
            case 36 -> 85;
            case 37 -> 188;
            case 38 -> 29;
            case 39 -> 10;
            case 40 -> 252;
            case 41 -> 93;
            case 42 -> 34;
            case 43 -> 163;
            case 44 -> 7;
            case 45 -> 73;
            case 46 -> 146;
            case 47 -> 193;
            case 48 -> 209;
            case 49 -> 211;
            case 50 -> 3;
            case 51 -> 152;
            case 52 -> 45;
            case 53 -> 172;
            case 54 -> 212;
            case 55 -> 123;
            case 56 -> 18;
            case 57 -> 255;
            case 58 -> 122;
            case 59 -> 22;
            case 60 -> 149;
            case 61 -> 102;
            case 62 -> 189;
            case 63 -> 175;
            case 64 -> 69;
            case 65 -> 251;
            case 66 -> 53;
            case 67 -> 30;
            case 68 -> 0;
            case 69 -> 71;
            case 70 -> 127;
            case 71 -> 54;
            case 72 -> 52;
            case 73 -> 82;
            case 74 -> 243;
            case 75 -> 84;
            case 76 -> 32;
            case 77 -> 202;
            case 78 -> 90;
            case 79 -> 2;
            case 80 -> 20;
            case 81 -> 41;
            case 82 -> 58;
            case 83 -> 197;
            case 84 -> 88;
            case 85 -> 247;
            case 86 -> 117;
            case 87 -> 134;
            case 88 -> 195;
            case 89 -> 68;
            case 90 -> 51;
            case 91 -> 77;
            case 92 -> 164;
            case 93 -> 238;
            case 94 -> 133;
            case 95 -> 64;
            case 96 -> 60;
            case 97 -> 110;
            case 98 -> 156;
            case 99 -> 99;
            case 100 -> 43;
            case 101 -> 233;
            case 102 -> 222;
            case 103 -> 79;
            case 104 -> 8;
            case 105 -> 191;
            case 106 -> 75;
            case 107 -> 129;
            case 108 -> 126;
            case 109 -> 235;
            case 110 -> 194;
            case 111 -> 103;
            case 112 -> 6;
            case 113 -> 167;
            case 114 -> 206;
            case 115 -> 128;
            case 116 -> 181;
            case 117 -> 196;
            case 118 -> 87;
            case 119 -> 151;
            case 120 -> 253;
            case 121 -> 97;
            case 122 -> 61;
            case 123 -> 98;
            case 124 -> 148;
            case 125 -> 36;
            case 126 -> 33;
            case 127 -> 214;
            case 128 -> 169;
            case 129 -> 70;
            case 130 -> 108;
            case 131 -> 231;
            case 132 -> 141;
            case 133 -> 28;
            case 134 -> 131;
            case 135 -> 147;
            case 136 -> 132;
            case 137 -> 226;
            case 138 -> 47;
            case 139 -> 157;
            case 140 -> 50;
            case 141 -> 139;
            case 142 -> 120;
            case 143 -> 38;
            case 144 -> 182;
            case 145 -> 187;
            case 146 -> 23;
            case 147 -> 111;
            case 148 -> 236;
            case 149 -> 198;
            case 150 -> 240;
            case 151 -> 106;
            case 152 -> 144;
            case 153 -> 76;
            case 154 -> 250;
            case 155 -> 57;
            case 156 -> 66;
            case 157 -> 4;
            case 158 -> 180;
            case 159 -> 27;
            case 160 -> 46;
            case 161 -> 59;
            case 162 -> 248;
            case 163 -> 21;
            case 164 -> 24;
            case 165 -> 121;
            case 166 -> 42;
            case 167 -> 39;
            case 168 -> 173;
            case 169 -> 114;
            case 170 -> 115;
            case 171 -> 239;
            case 172 -> 105;
            case 173 -> 55;
            case 174 -> 200;
            case 175 -> 95;
            case 176 -> 1;
            case 177 -> 213;
            case 178 -> 83;
            case 179 -> 150;
            case 180 -> 217;
            case 181 -> 81;
            case 182 -> 107;
            case 183 -> 109;
            case 184 -> 220;
            case 185 -> 242;
            case 186 -> 192;
            case 187 -> 118;
            case 188 -> 62;
            case 189 -> 227;
            case 190 -> 165;
            case 191 -> 135;
            case 192 -> 159;
            case 193 -> 254;
            case 194 -> 80;
            case 195 -> 104;
            case 196 -> 205;
            case 197 -> 63;
            case 198 -> 92;
            case 199 -> 171;
            case 200 -> 203;
            case 201 -> 100;
            case 202 -> 11;
            case 203 -> 237;
            case 204 -> 56;
            case 205 -> 25;
            case 206 -> 19;
            case 207 -> 224;
            case 208 -> 186;
            case 209 -> 15;
            case 210 -> 161;
            case 211 -> 91;
            case 212 -> 176;
            case 213 -> 49;
            case 214 -> 153;
            case 215 -> 201;
            case 216 -> 31;
            case 217 -> 241;
            case 218 -> 137;
            case 219 -> 179;
            case 220 -> 12;
            case 221 -> 177;
            case 222 -> 72;
            case 223 -> 160;
            case 224 -> 5;
            case 225 -> 17;
            case 226 -> 232;
            case 227 -> 216;
            case 228 -> 26;
            case 229 -> 168;
            case 230 -> 48;
            case 231 -> 14;
            case 232 -> 125;
            case 233 -> 9;
            case 234 -> 145;
            case 235 -> 244;
            case 236 -> 86;
            case 237 -> 130;
            case 238 -> 138;
            case 239 -> 96;
            case 240 -> 230;
            case 241 -> 35;
            case 242 -> 89;
            case 243 -> 142;
            case 244 -> 67;
            case 245 -> 174;
            case 246 -> 234;
            case 247 -> 221;
            case 248 -> 210;
            case 249 -> 37;
            case 250 -> 119;
            case 251 -> 16;
            case 252 -> 154;
            case 253 -> 185;
            case 254 -> 246;
            default -> 113;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1999;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 5540) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }
}
