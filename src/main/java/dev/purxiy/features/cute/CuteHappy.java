package dev.purxiy.features.cute;

import java.util.List;

public final class CuteHappy {
   public static int L;
   private static String[] a;
   private static String[] b;
   private static long[] c;
   private static Integer[] d;

   private CuteHappy() {
   }

   public static CuteHappy.t transform(CuteHappy.t var0, List<CuteHappy.u> var1, CuteHappy.i var2, boolean var3) {
      long var4 = 114497095274866L;
      long var6 = var4 ^ 33133655171106L;
      int var8 = Math.max(1, Math.min(4, 256 / var0.l));
      int var9 = var0.l * var8;
      int var10 = var0.y * var8;
      int[] var11 = new int[var9 * var10];

      for (int var12 = 0; var12 < var10; var12++) {
         for (int var13 = 0; var13 < var9; var13++) {
            int var14 = var0.z[var12 / var8 * var0.l + var13 / var8];
            var11[var12 * var9 + var13] = var3 ? var14 : mix(var14, -6161, var2.C);
         }
      }

      CuteHappy.t var15 = new CuteHappy.t(var9, var10, var11);

      for (CuteHappy.u var17 : var1) {
         m(var15, var6, var0, var17, var2);
      }

      return var15;
   }
   private static void m(CuteHappy.t var0, long var1, CuteHappy.t var3, CuteHappy.u var4, CuteHappy.i var5) {
      byte var62 = 0;
      long var6 = var1 ^ 12381463700298L;
      long var8 = var1 ^ 14140693226840L;
      long var10 = var1 ^ 47333014328615L;
      long var12 = var1 ^ 99672442743600L;
      int var21 = (int)Math.round(var4.N * (double)var0.l);
      byte var20 = 0;
      int var22 = (int)Math.round(var4.e * (double)var0.y);
      int var23 = (int)Math.round(var4.j * (double)var0.l);
      int var24 = (int)Math.round(var4.s * (double)var0.y);
      int var10000 = var21;
      if (var20 == 0) {
         if (var21 < 0) {
            return;
         }

         var10000 = var22;
      }

      int var10001 = var20;
      if (var1 > 0L) {
         if (var20 == 0) {
            if (var10000 < 0) {
               return;
            }

            var10000 = var23;
         }

         var10001 = var20;
      }

      if (var1 > 0L) {
         if (var10001 == 0) {
            if (var10000 > var0.l) {
               return;
            }

            var10000 = var24;
         }

         var10001 = var20;
      }

      label367: {
         label390: {
            if (var1 >= 0L) {
               if (var10001 == 0) {
                  var10001 = var0.y;
                  if (var1 >= 0L) {
                     if (var10000 > var0.y) {
                        return;
                     }

                     var10000 = var23;
                     var10001 = var20;
                  }

                  if (var1 <= 0L) {
                     break label367;
                  }

                  if (var10001 != 0) {
                     break label390;
                  }

                  var10000 -= var21;
               }

               var10001 = 2;
            }

            if (var1 >= 0L) {
               if (var10000 < var10001) {
                  return;
               }

               var10000 = var24;
               var10001 = var22;
            }

            var10000 -= var10001;
         }

         var10001 = 2;
      }

      if (var10000 >= var10001) {
         int var25;
         int var26;
         label344: {
            var25 = var4.p == CuteHappy.y.g ? 1 : 0;
            var26 = skinTone(var3, var4);
            var10000 = var25;
            label343:
            if (var20 == 0) {
               if (var25 != 0) {
                  var10000 = ((var5.W) ? 1 : 0);
                  var62 = var20;
                  if (var1 <= 0L) {
                     break label344;
                  }

                  if (var20 != 0) {
                     break label343;
                  }

                  if (!var5.W) {
                     short var43 = 29919;
                     long var63 = 8126605413289804463L ^ var1;
                     var26 = -797507;
                  }
               }

               var10000 = var25;
            }

            var62 = var20;
         }

         if (var1 > 1L) {
            if (var62 == 0) {
               if (var10000 == 0) {
                  short var64 = 17239;
                  long var10002 = 7118809345035367717L ^ var1;
                  var26 = mix(var26, -6161, var5.C);
               }

               var10000 = ((var5.W) ? 1 : 0);
            }

            var62 = var20;
         }

         if (var62 == 0) {
            if (var10000 != 0) {
               var10000 = e(var3, var4, var6);
            } else {
               short var44 = 5665;
               long var65 = 5219013304067432528L ^ var1;
               var10000 = -4879397;
            }
         }

         int var27 = var10000;
         short var66 = 30663;
         long var77 = 1518494063844245921L ^ var1;
         int var28 = mix(var26, -3863, 0.45);
         int var29 = var22;

         label332:
         while (true) {
            var10000 = var29;

            label330:
            while (true) {
               int var30;
               if (var10000 < var24) {
                  var30 = var21;
               } else {
                  if (var1 >= 1L) {
                     return;
                  }

                  var30 = var21;
               }

               while (true) {
                  while (var30 < var23) {
                     double var31 = ((double)var30 + 0.5 - (double)var21) / (double)(var23 - var21);
                     double var33 = ((double)var29 + 0.5 - (double)var22) / (double)(var24 - var22);
                     var10000 = var29 * var0.l;
                     if (var20 != 0) {
                        continue label330;
                     }

                     int var35 = var10000 + var30;
                     if (var1 >= 0L) {
                        label396: {
                           label397: {
                              int var36 = var0.z[var35];
                              if (var4.p == CuteHappy.y.J) {
                                 double var46 = var31;
                                 if (var20 == 0) {
                                    double var85;
                                    var10000 = (var85 = var31 - 0.125) == 0.0 ? 0 : (var85 < 0.0 ? -1 : 1);
                                    if (var1 <= 1L) {
                                       break label396;
                                    }

                                    if (var10000 < 0) {
                                       break label397;
                                    }

                                    var46 = var31;
                                 }

                                 double var67 = 0.875;
                                 byte var78 = var20;
                                 if (var1 > 1L) {
                                    if (var20 == 0) {
                                       double var86;
                                       var10000 = (var86 = var46 - 0.875) == 0.0 ? 0 : (var86 < 0.0 ? -1 : 1);
                                       if (var1 <= 0L) {
                                          break label396;
                                       }

                                       if (var10000 >= 0) {
                                          break label397;
                                       }

                                       var46 = var33;
                                       var67 = 0.375;
                                       var78 = var20;
                                    } else {
                                       var78 = var20;
                                    }
                                 }

                                 if (var78 == 0) {
                                    double var87;
                                    var10000 = (var87 = var46 - var67) == 0.0 ? 0 : (var87 < 0.0 ? -1 : 1);
                                    if (var1 <= 0L) {
                                       break label396;
                                    }

                                    if (var10000 < 0) {
                                       break label397;
                                    }

                                    var46 = var33;
                                    var67 = 0.94;
                                 }

                                 double var88;
                                 var10000 = (var88 = var46 - var67) == 0.0 ? 0 : (var88 < 0.0 ? -1 : 1);
                                 if (var1 <= 1L) {
                                    break label396;
                                 }

                                 if (var10000 >= 0) {
                                    break label397;
                                 }

                                 var0.z[var35] = 0;
                                 if (var1 < 1L) {
                                    var10000 = var20;
                                    break label396;
                                 }

                                 if (var20 == 0) {
                                    break label397;
                                 }
                              }

                              label402: {
                                 var10000 = var36;
                                 if (var1 >= 0L) {
                                    if (var20 != 0) {
                                       break label402;
                                    }

                                    var66 = 27733;
                                    var77 = 1148709665127029280L ^ var1;
                                    var10000 = var36 >>> 24;
                                 }

                                 var66 = 9452;
                                 var77 = 1608976276930040459L ^ var1;
                                 if (var10000 < 16) {
                                    break label397;
                                 }

                                 var10000 = var36;
                              }

                              int var37;
                              label403: {
                                 var37 = var10000;
                                 CuteHappy.y var49 = var4.p;
                                 if (var20 == 0) {
                                    if (var4.p == CuteHappy.y.T) {
                                       var37 = J(var31, var33, 0.5, 0.5, 0.42, 0.46, var26, var27, var28, var12, var5.S);
                                       if (var20 == 0) {
                                          break label403;
                                       }

                                       var49 = var4.p;
                                    } else {
                                       var49 = var4.p;
                                    }
                                 }

                                 int var56 = 0;
                                 if (var49 != CuteHappy.y.I) {
                                    label284: {
                                       var56 = (var25);
                                       byte var70 = var20;
                                       if (var1 > 1L) {
                                          if (var20 == 0) {
                                             if (var25 != 0) {
                                                double var89;
                                                var56 = (((((var89 = var31 - 0.125) == 0.0 ? 0 : (var89 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                                if (var20 == 0) {
                                                   if (var56 >= 0) {
                                                      double var90;
                                                      var56 = (((((var90 = var31 - 0.875) == 0.0 ? 0 : (var90 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                                      if (var20 == 0) {
                                                         if (var56 < 0) {
                                                            double var91;
                                                            var56 = (((((var91 = var33 - 0.375) == 0.0 ? 0 : (var91 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                                            if (var20 == 0) {
                                                               if (var56 >= 0) {
                                                                  double var92;
                                                                  var56 = (((((var92 = var33 - 0.94) == 0.0 ? 0 : (var92 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                                                  if (var20 == 0) {
                                                                     var56 = (var56 < 0 ? 1 : 0);
                                                                  }
                                                               } else {
                                                                  var56 = (0);
                                                               }
                                                            }
                                                         } else {
                                                            var56 = (0);
                                                         }
                                                      }
                                                   } else {
                                                      var56 = (0);
                                                   }
                                                }
                                                break label284;
                                             }

                                             double var93;
                                             var56 = (((((var93 = var33 - 0.18) == 0.0 ? 0 : (var93 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                             var70 = var20;
                                          } else {
                                             var70 = var20;
                                          }
                                       }

                                       if (var70 == 0) {
                                          var56 = (var56 >= 0 ? 1 : 0);
                                       }
                                    }

                                    label406: {
                                       int var38 = var56;
                                       var56 = (var20);
                                       if (var1 >= 0L) {
                                          if (var20 != 0) {
                                             break label406;
                                          }

                                          var56 = (var38);
                                       }

                                       if (var1 > 1L) {
                                          if ((var56) != 0) {
                                             var37 = mix(var26, var36, var25 != 0 ? 0.0 : 0.055);
                                          }

                                          var37 = J(var31, var33, 0.29, var4.P, 0.097, 0.135, var37, var27, var28, var12, var5.S);
                                          var56 = ((((J(var31, var33, 0.71, var4.P, 0.097, 0.135, var37, var27, var28, var12, var5.S)) != 0)) ? 1 : 0);
                                       }

                                       var37 = var56;
                                    }

                                    double var52 = var31;
                                    double var71 = var33;
                                    if (var20 == 0) {
                                       short var53 = ((w(var31, var33, 0.5, var10, 0.814, 0.038, 0.035)) ? (short)1 : (short)0);
                                       if (var1 > 0L) {
                                          if (var53 != 0) {
                                             var53 = 22368;
                                             long var72 = 577267832235942152L ^ var1;
                                             var37 = -1535062;
                                          }
                                       } else {
                                          var37 = var53;
                                       }

                                       var52 = var31;
                                       var71 = var33;
                                    }

                                    double var14 = 0.461;
                                    double var16 = var71;
                                    double var18 = var52;
                                    short var55 = ((s(var8, var18, var16, var14)) ? (short)1 : (short)0);
                                    label271:
                                    if (var20 == 0) {
                                       if (var55 == 0) {
                                          var56 = ((s(var8, var31, var33, 0.539)) ? 1 : 0);
                                          if (var20 != 0) {
                                             break label271;
                                          }

                                          if ((var56 == 0)) {
                                             var56 = ((var5.t) ? 1 : 0);
                                             break label271;
                                          }
                                       }

                                       var55 = 19475;
                                       long var73 = 5921845500802398845L ^ var1;
                                       var37 = -11191728;
                                       var56 = ((var5.t) ? 1 : 0);
                                    } else {
                                       var37 = var55;
                                       var56 = ((var5.t) ? 1 : 0);
                                    }
                                 } else {
                                    var56 = ((var5.t) ? 1 : 0);
                                 }

                                 label259:
                                 if ((var56) != 0) {
                                    double var41 = Math.max(W(var31, var33, 0.18), W(var31, var33, 0.82));
                                    var56 = (var37);
                                    short var74 = var20;
                                    if (var1 > 0L) {
                                       if (var20 == 0) {
                                          var74 = 19786;
                                          var77 = 8970931137065253681L ^ var1;
                                          var37 = mix(var37, -28757, var41 * 0.8);
                                          double var59 = Math.abs(var33 - 0.71);
                                          if (var1 > 1L) {
                                             if (!(var59 < 0.013)) {
                                                break label259;
                                             }

                                             double var94;
                                             var56 = (((((var94 = Math.abs(var31 - 0.17) - 0.026) == 0.0 ? 0 : (var94 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                             var74 = var20;
                                          } else {
                                             double var95;
                                             var56 = (((((var95 = var59 - 0.026) == 0.0 ? 0 : (var95 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                             var74 = var20;
                                          }
                                       } else {
                                          var74 = var20;
                                       }
                                    }

                                    label251:
                                    if (var74 == 0) {
                                       if (var56 >= 0) {
                                          double var96;
                                          var56 = (((((var96 = Math.abs(var31 - 0.81) - 0.026) == 0.0 ? 0 : (var96 < 0.0 ? -1 : 1)) != 0)) ? 1 : 0);
                                          if (var20 != 0) {
                                             var37 = var56;
                                             break label251;
                                          }

                                          if (var56 >= 0) {
                                             break label251;
                                          }
                                       }

                                       var74 = 21526;
                                       var77 = 1877638388282090094L ^ var1;
                                       var37 = mix(var37, -10270, 0.6);
                                    } else {
                                       var37 = var56;
                                    }
                                 }
                              }

                              short var10003 = 24408;
                              long var10004 = 2153949435929520443L ^ var1;
                              int var83 = var36 & 0xFF000000;
                              short var84 = 6719;
                              long var10005 = 5163197161026956371L ^ var1;
                              var0.z[var35] = var83 | var37 & 16777215;
                           }

                           var30++;
                           var10000 = var20;
                        }

                        if (var10000 != 0) {
                           break;
                        }
                     }
                  }

                  var29++;
                  if (var1 < 1L) {
                     return;
                  }

                  if (var20 == 0) {
                     continue label332;
                  }

                  if (var1 >= 1L) {
                     return;
                  }

                  var30 = var21;
               }
            }
         }
      }
   }

   private static int J(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, long var15, String var17
   ) {
      double var36 = 0.0;
      double var38 = 0.0;
      boolean var18;
      double var29;
      label118: {
         double var19 = (var0 - var4) / var8;
         var18 = false;
         double var21 = (var2 - var6) / var10;
         String var10000 = var17;
         if (!var18) {
            label85:
            if (!var17.equals("Happy")) {
               label112: {
                  label113: {
                     label114: {
                        int var25 = ((var17.equals(a(-629529210 - -25792, -629529210 - -25786, (int)var15))) ? 1 : 0);
                        if (!var18) {
                           if (var25 != 0) {
                              break label85;
                           }

                           var29 = var19 * var19;
                           var36 = var21 * var21;
                           if (var18) {
                              break label114;
                           }

                           double var45;
                           var25 = (var45 = var29 + var36 - 1.26) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                        }

                        if (var25 < 0) {
                           var12 = var14;
                        }

                        var29 = var19 * var19 + var21 * var21;
                        if (var18) {
                           break label113;
                        }

                        var36 = 1.0;
                     }

                     if (var29 < var36) {
                        short var27 = 15916;
                        long var37 = 4648367778071225189L ^ var15;
                        var12 = -13622219;
                     }

                     var29 = var19 * var19;
                     var38 = 0.71;
                     if (var18) {
                        break label112;
                     }

                     var29 = var29 / 0.71 + (var21 - 0.38) * (var21 - 0.38) / 0.33;
                  }

                  if (var29 < 1.0) {
                     short var39 = 6498;
                     long var44 = 2811893434705216567L ^ var15;
                     var12 = mix(var13, -2246934, 0.32);
                  }

                  var29 = var19;
                  if (var18) {
                     break label118;
                  }

                  var29 = (var19 + 0.27) * (var19 + 0.27) + (var21 + 0.4) * (var21 + 0.4);
                  var38 = 0.14;
               }

               if (var29 < var38) {
                  short var30 = 24574;
                  long var40 = 5865544910925611700L ^ var15;
                  var12 = -1293;
               }

               var29 = (var19 - 0.33) * (var19 - 0.33) + (var21 - 0.4) * (var21 - 0.4);
               break label118;
            }

            var10000 = var17;
         }

         double var23;
         double var42;
         label73: {
            var23 = var10000.equals(a(-629529210 - -25790, 629529210 - (char)-18952, (int)var15)) ? -0.22 + 0.67 * var19 * var19 : 0.24 - 0.37 * var19 * var19;
            var29 = Math.abs(var19);
            if (!var18) {
               if (var29 < 1.05) {
                  var29 = Math.abs(var21 - var23);
                  var42 = 0.21;
                  if (var18) {
                     break label73;
                  }

                  if (var29 < 0.21) {
                     short var34 = 1728;
                     long var43 = 5467549719768800155L ^ var15;
                     return -13162178;
                  }
               }

               var29 = Math.abs(var19);
            }

            var42 = 1.18;
         }

         double var46;
         int var35 = (var46 = var29 - var42) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
         if (!var18) {
            if (var35 < 0) {
               double var47;
               int var49 = (var47 = Math.abs(var21 - var23) - 0.35) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
               if (var18) {
                  return var49;
               }

               if (var49 < 0) {
                  return var14;
               }
            }

            var35 = var12;
         }

         return var35;
      }

      double var48;
      int var31 = (var48 = var29 - 0.04) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
      if (!var18) {
         if (var31 < 0) {
            byte var32 = 111;
            long var41 = 3833197022837120317L ^ var15;
            var12 = -4360;
         }

         var31 = var12;
      }

      return var31;
   }

   private static boolean s(long var0, double var2, double var4, double var6) {
      boolean var8;
      double var10000;
      label35: {
         double var9 = (var2 - var6) / 0.043;
         var8 = false;
         var10000 = var9;
         if (var0 > 0L) {
            if (var8) {
               break label35;
            }

            var10000 = Math.abs(var9);
         }

         if (var0 > 1L) {
            if (!(var10000 < 1.13)) {
               return false;
            }

            var10000 = var4 - (0.787 - 0.04 * var9 * var9);
         }

         var10000 = Math.abs(var10000);
      }

      double var12;
      int var11 = (var12 = var10000 - 0.015) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (var8) {
         return var11 != 0;
      } else {
         return (var11 < 0 );
      }
   }

   private static boolean w(double var0, double var2, double var4, long var6, double var8, double var10, double var12) {
      boolean var14 = false;
      return (var0 - var4) * (var0 - var4) / (var10 * var10) + (var2 - var8) * (var2 - var8) / (var12 * var12) < 1.0;
   }

   private static double W(double var0, double var2, double var4) {
      double var6 = (var0 - var4) * (var0 - var4) / 0.009 + (var2 - 0.715) * (var2 - 0.715) / 0.0025;
      return Math.max(0.0, 1.0 - var6);
   }

   static int skinTone(CuteHappy.t var0, CuteHappy.u var1) {
      long var2 = 17111686129619L;
      long var4 = var2 ^ 46770910201382L;
      long var6 = var2 ^ 140062667174899L;
      int[] var8 = new int[64];
      int var9 = 0;

      for (int var10 = 3; var10 < 8; var10++) {
         for (int var11 = 0; var11 < 8; var11++) {
            if ((var10 >= 5 || var11 <= 0 || var11 >= 7) && (var10 < 5 || var11 < 3 || var11 > 4)) {
               int var12 = A(var0, var1, ((double)var11 + 0.5) / 8.0, ((double)var10 + 0.5) / 8.0);
               if (var12 >>> 24 > 127) {
                  var8[var9++] = var12;
               }
            }
         }
      }

      if (var9 == 0) {
         return -931111;
      } else {
         int var21 = var8[0];
         int var22 = -1;

         for (int var23 = 0; var23 < var9; var23++) {
            int var13 = 0;

            for (int var14 = 0; var14 < var9; var14++) {
               if (Q(var8[var23], var8[var14], var6) < 2400) {
                  var13++;
               }
            }

            if (var13 > var22 || var13 == var22 && T(var8[var23], var4) > T(var21, var4)) {
               var21 = var8[var23];
               var22 = var13;
            }
         }

         long var24 = 0L;
         long var25 = 0L;
         long var16 = 0L;
         long var18 = 0L;

         for (int var20 = 0; var20 < var9; var20++) {
            if (Q(var21, var8[var20], var6) < 2400) {
               var24 += (long)(var8[var20] >> 16 & 0xFF);
               var25 += (long)(var8[var20] >> 8 & 0xFF);
               var16 += (long)(var8[var20] & 0xFF);
               var18++;
            }
         }

         return 0xFF000000 | (int)(var24 / var18) << 16 | (int)(var25 / var18) << 8 | (int)(var16 / var18);
      }
   }
   private static int e(CuteHappy.t var0, CuteHappy.u var1, long var2) {
      long var4 = var2 ^ 97150234325999L;
      int var10001 = 23094;
      long var10002 = 2567953405176811292L ^ var2;
      int var7 = -5602609;
      boolean var6 = false;
      int var10000 = 21236;
      long var26 = 9159725544587331551L ^ var2;
      int var8 = 25;
      int var9 = 3;

      label103:
      while (true) {
         var10000 = var9;
         var10001 = 4;

         label100:
         while (true) {
            if (var10000 <= var10001) {
               var10000 = 4;
            } else {
               if (var2 > 1L) {
                  return var7;
               }

               var10000 = 4;
            }

            label98:
            while (!var6) {
               int[] var21 = new int[var10000];
               var21[0] = 1;
               var21[1] = 2;
               var21[2] = 5;
               short var10003 = 28995;
               long var10004 = 7286001945152496736L ^ var2;
               var21[3] = 6;
               int[] var10 = var21;
               int var11 = var10.length;
               int var12 = 0;

               while (var12 < var11) {
                  int var13 = var10[var12];
                  int var14 = A(var0, var1, ((double)var13 + 0.5) / 8.0, ((double)var9 + 0.5) / 8.0);
                  int var28 = 2048;
                  var10002 = 1284999009101208869L ^ var2;
                  var10000 = var14 >> 16;
                  var28 = (short)3596;
                  var10002 = 3426851970992757553L ^ var2;
                  int var15 = var10000 & 0xFF;
                  var28 = (short)30022;
                  var10002 = 3543252252789153889L ^ var2;
                  var10000 = var14 >> 8;
                  var28 = (short)25397;
                  var10002 = 7541880422645872155L ^ var2;
                  int var16 = var10000 & 0xFF;
                  var28 = (short)25397;
                  var10002 = 7541880422645872155L ^ var2;
                  int var17 = var14 & 0xFF;
                  var10000 = Math.max(var15, Math.max(var16, var17));
                  var10001 = var15;
                  if (var6) {
                     continue label100;
                  }

                  var10000 -= Math.min(var15, Math.min(var16, var17));
                  if (var2 < 1L) {
                     continue label98;
                  }

                  int var18 = var10000;
                  int var24 = ((var6) ? 1 : 0);
                  if (var2 > 1L) {
                     if (!var6) {
                        label112: {
                           var24 = var18;
                           if (var2 >= 0L) {
                              if (var18 <= var8) {
                                 break label112;
                              }

                              var24 = var16;
                           }

                           label113: {
                              label114: {
                                 if (var2 > 0L) {
                                    var28 = var17;
                                    if (var6) {
                                       break label113;
                                    }

                                    var24 = Math.max(var24, var17);
                                    if (var2 <= 1L) {
                                       break label114;
                                    }

                                    double var41;
                                    var24 = (var41 = (double)var24 - (double)var15 * 1.06) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                                 }

                                 if (var24 <= 0) {
                                    break label112;
                                 }

                                 var24 = var14;
                              }

                              if (var2 > 1L) {
                                 if (var6) {
                                    var8 = var24;
                                    break label112;
                                 }

                                 var24 = T(var24, var4);
                              }

                              short var34 = 18156;
                              var10002 = 1917277262418252754L ^ var2;
                              var28 = 45;
                           }

                           if (var24 > var28) {
                              var7 = var14;
                              var8 = var18;
                           }
                        }

                        var12++;
                        var24 = ((var6) ? 1 : 0);
                     } else {
                        var24 = ((var6) ? 1 : 0);
                     }
                  }

                  if ((var24) != 0) {
                     break;
                  }
               }

               var9++;
               if (var2 <= 1L) {
                  return var7;
               }

               if (!var6) {
                  continue label103;
               }

               if (var2 > 1L) {
                  return var7;
               }

               var10000 = 4;
            }

            return var10000;
         }
      }
   }

   private static int A(CuteHappy.t var0, CuteHappy.u var1, double var2, double var4) {
      int var6 = Math.clamp((long)((int)((var1.N + (var1.j - var1.N) * var2) * (double)var0.l)), 0, var0.l - 1);
      int var7 = Math.clamp((long)((int)((var1.e + (var1.s - var1.e) * var4) * (double)var0.y)), 0, var0.y - 1);
      return var0.z[var7 * var0.l + var6];
   }

   private static int T(int var0, long var1) {
      int var10001 = 9452;
      long var10002 = 1609025863359660590L ^ var1;
      int var10000 = var0 >> 16;
      var10001 = (short)25397;
      var10002 = 7541976945545922036L ^ var1;
      var10000 = (var10000 & 0xFF) * 3;
      short var11 = 16774;
      long var10003 = 1773314995760031568L ^ var1;
      var10001 = var0 >> 8;
      short var12 = 25397;
      var10003 = 7541976945545922036L ^ var1;
      var10001 &= 255;
      short var13 = 8299;
      var10003 = 6237741468552758968L ^ var1;
      var10000 += var10001 * 6;
      short var14 = 25397;
      var10003 = 7541976945545922036L ^ var1;
      var10000 += var0 & 0xFF;
      short var9 = 12746;
      var10002 = 4039034411509978885L ^ var1;
      return var10000 / 10;
   }

   private static int Q(int var0, int var1, long var2) {
      int var10001 = 9452;
      long var10002 = 1608978673698928635L ^ var2;
      int var10000 = var0 >> 16;
      var10001 = (short)25397;
      var10002 = 7541886679528484897L ^ var2;
      var10000 &= 255;
      short var18 = 9452;
      long var10003 = 1608978673698928635L ^ var2;
      var10001 = var1 >> 16;
      short var19 = 25397;
      var10003 = 7541886679528484897L ^ var2;
      int var4 = var10000 - (var10001 & 0xFF);
      int var13 = 16774;
      var10002 = 1773364356522611333L ^ var2;
      var10000 = var0 >> 8;
      var13 = (short)25397;
      var10002 = 7541886679528484897L ^ var2;
      var10000 &= 255;
      short var22 = 16774;
      var10003 = 1773364356522611333L ^ var2;
      var13 = var1 >> 8;
      short var23 = 25397;
      var10003 = 7541886679528484897L ^ var2;
      int var5 = var10000 - (var13 & 0xFF);
      short var16 = 25397;
      var10002 = 7541886679528484897L ^ var2;
      var10000 = var0 & 0xFF;
      short var25 = 25397;
      var10003 = 7541886679528484897L ^ var2;
      int var6 = var10000 - (var1 & 0xFF);
      return var4 * var4 + var5 * var5 + var6 * var6;
   }

   public static int mix(int var0, int var1, double var2) {
      var2 = Math.clamp(var2, 0.0, 1.0);
      int var4 = (int)Math.round((double)(var0 >> 16 & 0xFF) * (1.0 - var2) + (double)(var1 >> 16 & 0xFF) * var2);
      int var5 = (int)Math.round((double)(var0 >> 8 & 0xFF) * (1.0 - var2) + (double)(var1 >> 8 & 0xFF) * var2);
      int var6 = (int)Math.round((double)(var0 & 0xFF) * (1.0 - var2) + (double)(var1 & 0xFF) * var2);
      return var0 & 0xFF000000 | var4 << 16 | var5 << 8 | var6;
   }
   static {
      _vf_static: {
      String[] var13 = new String[3];
      int var11 = 0;
      String var10 = "mó\u009dË.ò\u0005¹dj\u0080n\u0005×k§a×";
      int var12 = "mó\u009dË.ò\u0005¹dj\u0080n\u0005×k§a×".length();
      char var9 = 6;
      int var8 = -1;

      while (true) {
         char[] var28;
         label56: {
            char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10003 = var10001.length;
            int var14 = 0;
            var28 = var10001;
            int var19 = var10003;
            char[] var37;
            int var10004;
            if (var10003 <= 1) {
               var37 = var10001;
               var10004 = var14;
            } else {
               var28 = var10001;
               var19 = var10003;
               if (var10003 <= var14) {
                  break label56;
               }

               var37 = var10001;
               var10004 = var14;
            }

            while (true) {
               var37[var10004] = (char)(var37[var10004] ^ switch (var14 % 7) {
                  case 0 -> 40;
                  case 1 -> 25;
                  case 2 -> 105;
                  case 3 -> 18;
                  case 4 -> 9;
                  case 5 -> 121;
                  default -> 86;
               });
               var14++;
               if (var19 == 0) {
                  var10004 = var19;
                  var37 = var28;
               } else {
                  if (var19 <= var14) {
                     break;
                  }

                  var37 = var28;
                  var10004 = var14;
               }
            }
         }

         String var44 = new String(var28).intern();
         int var23 = -1;
         var13[var11++] = var44;
         if ((var8 += var9) >= var12) {
            a = var13;
            b = new String[3];
            long var0 = 103800482343633L;
            long[] var6 = new long[28];
            int var3 = 0;
            String var4 = "À^ÝÅ ÐÃt[?\u0098lhUòºI\r\u008dÐ\u0003«u\u0018ul!mòc\u007f\rGÝQ½¼èªÉ\u00977\u0091\u001e)\u009c\u0089\u001aí\u000e¼¿å\u0017Î/5tI|}c\u0082l[2\u0096X\u0087Å\u001c+Ä\u0016,ABÉ\u0082\u0014Ly\u009bN\b¨é#73¬äBÎÜ\u00ad^\u00ad$¨j©Û¬7øËf\u00add¥þÀh\u009d%W@H-Ò\u0091QþjIØ¢r¥\u001bY\"\u0081\tKÒ¯!\u001e\u009fBì|\u0086\u0012ÍÞàú\u008d\u0093[\u0017xÑ*¡0\n-\u001d\rºS«\r\u009a\u0007MèàÓ\u008e£\u0005Å ë@Ý\u000fë4º\u0005P\u0098´\u001aÁ¹JI(´ÉH\bö\u0088\u0094ZH)Rï\u001b";
            int var5 = "À^ÝÅ ÐÃt[?\u0098lhUòºI\r\u008dÐ\u0003«u\u0018ul!mòc\u007f\rGÝQ½¼èªÉ\u00977\u0091\u001e)\u009c\u0089\u001aí\u000e¼¿å\u0017Î/5tI|}c\u0082l[2\u0096X\u0087Å\u001c+Ä\u0016,ABÉ\u0082\u0014Ly\u009bN\b¨é#73¬äBÎÜ\u00ad^\u00ad$¨j©Û¬7øËf\u00add¥þÀh\u009d%W@H-Ò\u0091QþjIØ¢r¥\u001bY\"\u0081\tKÒ¯!\u001e\u009fBì|\u0086\u0012ÍÞàú\u008d\u0093[\u0017xÑ*¡0\n-\u001d\rºS«\r\u009a\u0007MèàÓ\u008e£\u0005Å ë@Ý\u000fë4º\u0005P\u0098´\u001aÁ¹JI(´ÉH\bö\u0088\u0094ZH)Rï\u001b"
               .length();
            int var2 = 0;

            label40:
            while (true) {
               var23 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var23, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var6;
               var23 = var3++;
               long var33 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var48 = var33 ^ var0;
                  switch (var45) {
                     case 0:
                        var10000[var23] = var48;
                        if (var2 >= var5) {
                           c = var6;
                           d = new Integer[28];
                           break _vf_static;
                        }
                        break;
                     default:
                        var10000[var23] = var48;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "\u008e\u000b¢o\u0086!®\rç`\u0080j\u0081\u001b7á";
                        var5 = "\u008e\u000b¢o\u0086!®\rç`\u0080j\u0081\u001b7á".length();
                        var2 = 0;
                  }

                  int var26 = var2;
                  var2 += 8;
                  var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var6;
                  var23 = var3++;
                  var33 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -28634) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 111;
            case 1 -> 88;
            case 2 -> 140;
            case 3 -> 181;
            case 4 -> 92;
            case 5 -> 15;
            case 6 -> 93;
            case 7 -> 112;
            case 8 -> 17;
            case 9 -> 234;
            case 10 -> 116;
            case 11 -> 31;
            case 12 -> 20;
            case 13 -> 235;
            case 14 -> 172;
            case 15 -> 34;
            case 16 -> 105;
            case 17 -> 107;
            case 18 -> 109;
            case 19 -> 30;
            case 20 -> 148;
            case 21 -> 100;
            case 22 -> 169;
            case 23 -> 120;
            case 24 -> 83;
            case 25 -> 115;
            case 26 -> 195;
            case 27 -> 186;
            case 28 -> 41;
            case 29 -> 193;
            case 30 -> 58;
            case 31 -> 139;
            case 32 -> 197;
            case 33 -> 142;
            case 34 -> 50;
            case 35 -> 143;
            case 36 -> 185;
            case 37 -> 121;
            case 38 -> 56;
            case 39 -> 57;
            case 40 -> 249;
            case 41 -> 202;
            case 42 -> 68;
            case 43 -> 217;
            case 44 -> 95;
            case 45 -> 48;
            case 46 -> 13;
            case 47 -> 239;
            case 48 -> 151;
            case 49 -> 180;
            case 50 -> 167;
            case 51 -> 8;
            case 52 -> 183;
            case 53 -> 70;
            case 54 -> 22;
            case 55 -> 98;
            case 56 -> 86;
            case 57 -> 184;
            case 58 -> 166;
            case 59 -> 33;
            case 60 -> 103;
            case 61 -> 219;
            case 62 -> 99;
            case 63 -> 206;
            case 64 -> 168;
            case 65 -> 240;
            case 66 -> 29;
            case 67 -> 130;
            case 68 -> 171;
            case 69 -> 10;
            case 70 -> 254;
            case 71 -> 238;
            case 72 -> 133;
            case 73 -> 177;
            case 74 -> 152;
            case 75 -> 252;
            case 76 -> 161;
            case 77 -> 62;
            case 78 -> 94;
            case 79 -> 230;
            case 80 -> 63;
            case 81 -> 147;
            case 82 -> 250;
            case 83 -> 77;
            case 84 -> 203;
            case 85 -> 65;
            case 86 -> 96;
            case 87 -> 60;
            case 88 -> 81;
            case 89 -> 6;
            case 90 -> 38;
            case 91 -> 51;
            case 92 -> 12;
            case 93 -> 126;
            case 94 -> 110;
            case 95 -> 205;
            case 96 -> 241;
            case 97 -> 216;
            case 98 -> 199;
            case 99 -> 85;
            case 100 -> 21;
            case 101 -> 97;
            case 102 -> 237;
            case 103 -> 2;
            case 104 -> 108;
            case 105 -> 104;
            case 106 -> 248;
            case 107 -> 192;
            case 108 -> 122;
            case 109 -> 244;
            case 110 -> 182;
            case 111 -> 125;
            case 112 -> 1;
            case 113 -> 106;
            case 114 -> 53;
            case 115 -> 233;
            case 116 -> 144;
            case 117 -> 228;
            case 118 -> 28;
            case 119 -> 74;
            case 120 -> 16;
            case 121 -> 159;
            case 122 -> 150;
            case 123 -> 223;
            case 124 -> 163;
            case 125 -> 129;
            case 126 -> 187;
            case 127 -> 174;
            case 128 -> 47;
            case 129 -> 146;
            case 130 -> 42;
            case 131 -> 131;
            case 132 -> 136;
            case 133 -> 40;
            case 134 -> 135;
            case 135 -> 160;
            case 136 -> 194;
            case 137 -> 90;
            case 138 -> 210;
            case 139 -> 67;
            case 140 -> 225;
            case 141 -> 35;
            case 142 -> 4;
            case 143 -> 87;
            case 144 -> 79;
            case 145 -> 226;
            case 146 -> 32;
            case 147 -> 227;
            case 148 -> 138;
            case 149 -> 255;
            case 150 -> 190;
            case 151 -> 101;
            case 152 -> 128;
            case 153 -> 231;
            case 154 -> 72;
            case 155 -> 73;
            case 156 -> 75;
            case 157 -> 245;
            case 158 -> 246;
            case 159 -> 153;
            case 160 -> 134;
            case 161 -> 49;
            case 162 -> 212;
            case 163 -> 175;
            case 164 -> 137;
            case 165 -> 221;
            case 166 -> 162;
            case 167 -> 222;
            case 168 -> 211;
            case 169 -> 145;
            case 170 -> 204;
            case 171 -> 82;
            case 172 -> 66;
            case 173 -> 89;
            case 174 -> 170;
            case 175 -> 189;
            case 176 -> 191;
            case 177 -> 113;
            case 178 -> 61;
            case 179 -> 9;
            case 180 -> 84;
            case 181 -> 198;
            case 182 -> 18;
            case 183 -> 188;
            case 184 -> 251;
            case 185 -> 207;
            case 186 -> 164;
            case 187 -> 24;
            case 188 -> 102;
            case 189 -> 25;
            case 190 -> 196;
            case 191 -> 247;
            case 192 -> 213;
            case 193 -> 0;
            case 194 -> 158;
            case 195 -> 5;
            case 196 -> 11;
            case 197 -> 64;
            case 198 -> 208;
            case 199 -> 200;
            case 200 -> 173;
            case 201 -> 54;
            case 202 -> 178;
            case 203 -> 114;
            case 204 -> 127;
            case 205 -> 80;
            case 206 -> 117;
            case 207 -> 214;
            case 208 -> 78;
            case 209 -> 215;
            case 210 -> 224;
            case 211 -> 154;
            case 212 -> 118;
            case 213 -> 155;
            case 214 -> 165;
            case 215 -> 59;
            case 216 -> 132;
            case 217 -> 236;
            case 218 -> 229;
            case 219 -> 69;
            case 220 -> 119;
            case 221 -> 218;
            case 222 -> 232;
            case 223 -> 52;
            case 224 -> 27;
            case 225 -> 36;
            case 226 -> 26;
            case 227 -> 209;
            case 228 -> 19;
            case 229 -> 149;
            case 230 -> 7;
            case 231 -> 156;
            case 232 -> 46;
            case 233 -> 243;
            case 234 -> 201;
            case 235 -> 39;
            case 236 -> 124;
            case 237 -> 55;
            case 238 -> 23;
            case 239 -> 44;
            case 240 -> 179;
            case 241 -> 253;
            case 242 -> 71;
            case 243 -> 37;
            case 244 -> 176;
            case 245 -> 76;
            case 246 -> 3;
            case 247 -> 14;
            case 248 -> 91;
            case 249 -> 141;
            case 250 -> 157;
            case 251 -> 123;
            case 252 -> 45;
            case 253 -> 220;
            case 254 -> 242;
            default -> 43;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1842;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static record i(String S, boolean t, boolean W, double C) {
      public String expression() {
         return this.S;
      }

      public boolean blush() {
         return this.t;
      }

      public boolean adapt() {
         return this.W;
      }

      public double softness() {
         return this.C;
      }
   }

   public static record t(int l, int y, int[] z) {
      public int width() {
         return this.l;
      }

      public int height() {
         return this.y;
      }

      public int[] pixels() {
         return this.z;
      }
   }

   public static record u(double N, double e, double j, double s, CuteHappy.y p, double P) {
      public u(double var1, double var3, double var5, double var7, CuteHappy.y var9) {
         this(var1, var3, var5, var7, var9, 0.54);
      }

      public double u0() {
         return this.N;
      }

      public double v0() {
         return this.e;
      }

      public double u1() {
         return this.j;
      }

      public double v1() {
         return this.s;
      }

      public CuteHappy.y kind() {
         return this.p;
      }

      public double eyeHeight() {
         return this.P;
      }
   }

   public static enum y {
      g(),
      J(),
      K(),
      I(),
      T;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
      _vf_static: {
         _vf_static_inner: {
         String[] var0 = new String[5];
         int var4 = 0;
         String var3 = "\r)\u000f\f\u001a*\u0006\u001e-\u000b\u0010\u0014+\u0003\u0015$\u001a";
         int var5 = "\r)\u000f\f\u001a*\u0006\u001e-\u000b\u0010\u0014+\u0003\u0015$\u001a".length();
         char var2 = 6;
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
                  int _vf_len_1 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 93;
                        case 1 -> 101;
                        case 2 -> 78;
                        case 3 -> 85;
                        case 4 -> 95;
                        case 5 -> 120;
                        default -> 91;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var30 = var22;
                     } else {
                        if (_vf_len_1 <= var6) {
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
                     if (var4 >= var0.length) {
                        break _vf_static;
                     }
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "\u0018<\u000b\u0003\u0010*\f";
                     var5 = "\u0018<\u000b\u0003\u0010*\f".length();
                     var2 = 3;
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
}
