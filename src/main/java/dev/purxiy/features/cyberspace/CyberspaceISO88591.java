package dev.purxiy.features.cyberspace;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class CyberspaceISO88591 {
   static final int o;
   static final int k;
   private static final int p;
   private static final int R;
   private static final double B = 3.0;
   private static final double E = 28.0;
   private static final double M = 50.0;
   private static final float X = 0.55F;
   private static final float i = 11.0F;
   static final List<CyberspaceISO88591.q> m;
   static final List<CyberspaceISO88591.s> b;
   private static float F;
   private static float A;
   private static final class_2339 l;
   private static final long[] a;
   private static final Integer[] c;

   private CyberspaceISO88591() {
   }

   static void clear() {
      m.clear();
      b.clear();
   }

   static void update(class_638 var0, double var1, double var3, double var5, float var7, float var8, boolean var9) {
      long var10 = 133413712158096L;
      long var12 = var10 ^ 90228081430084L;
      long var14 = var10 ^ 62343373112601L;
      long var16 = var10 ^ 113036004583930L;

      for (int var18 = m.size() - 1; var18 >= 0; var18--) {
         CyberspaceISO88591.q var19 = m.get(var18);
         if (!p(var0, var19, var8, var16) || H(var19.m, var19.T, var19.j, var1, var3, var5) > 2500.0) {
            m.remove(var18);
         }
      }

      for (int var20 = b.size() - 1; var20 >= 0; var20--) {
         CyberspaceISO88591.s var22 = b.get(var20);
         var22.H += var8;
         var22.W = var22.W + (double)(var22.B * var8);
         var22.r = var22.r + var22.V * var8;
         if (var22.H >= var22.q || H(var22.g, var22.W, var22.U, var1, var3, var5) > 2500.0) {
            b.remove(var20);
         }
      }

      if (!var9) {
         F = 0.0F;
         A = 0.0F;
      } else {
         ThreadLocalRandom var21 = ThreadLocalRandom.current();
         F = Math.min(F + var8 * 16.0F, 3.0F);

         while (F >= 1.0F && m.size() < 50) {
            F--;
            l(var0, var1, var3, var5, var7, var21, var12);
         }

         A = Math.min(A + var8 * 18.0F, 3.0F);

         while (A >= 1.0F && b.size() < 46) {
            A--;
            T(var0, var1, var14, var3, var5, var21);
         }
      }
   }

   static void burst(class_638 var0, double var1, double var3, double var5) {
      long var7 = 51932752688103L;
      long var9 = var7 ^ 69963298120788L;
      long var10001 = var7 ^ 94537706442263L;
      int var11 = (int)((var7 ^ 94537706442263L) >>> 48);
      int var12 = (int)((var7 ^ 94537706442263L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      ThreadLocalRandom var14 = ThreadLocalRandom.current();
      int var15 = (int)Math.floor(var1);
      int var16 = (int)Math.floor(var3);
      int var17 = (int)Math.floor(var5);
      int[][] var18 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}};

      for (int[] var22 : var18) {
         for (int var23 = 0; var23 < 2 && m.size() < 64; var23++) {
            int var24 = var22[0] == 0 ? var14.nextInt(-2, 3) : 0;
            int var25 = var22[2] == 0 ? var14.nextInt(-2, 3) : 0;
            int var26 = var22[1] == 0 ? var14.nextInt(0, 3) : 0;
            int var27 = var15 + var24 + var22[0];
            int var28 = var16 + var26 + var22[1];
            int var29 = var17 + var25 + var22[2];
            if (M(var0, var27, var28, var29, (char)var11, var12, var13)) {
               CyberspaceISO88591.q var30 = e((double)var27 + 0.5, (double)var28 + 0.5, (double)var29 + 0.5, var22[0], var22[1], var9, var22[2], var14);
               var30.C = 20.0F + var14.nextFloat() * 8.0F;
               var30.H = 18.0 + var14.nextDouble() * 24.0;
               m.add(var30);
            }
         }
      }
   }
   private static void l(class_638 var0, double var1, double var3, double var5, float var7, ThreadLocalRandom var8, long var9) {
      int var36 = 0;
      int var47 = 0;
      long var11 = var9 ^ 65708714837095L;
      long var13 = var9 ^ 131085941066804L;
      long var10001 = var9 ^ 89721321188900L;
      int var15 = (int)((var9 ^ 89721321188900L) >>> 48);
      int var16 = (int)((var9 ^ 89721321188900L) << 16 >>> 32);
      int var17 = (int)(var10001 << 48 >>> 48);
      int var19 = 0;
      byte var18 = 0;

      int var24;
      int var25;
      int var29;
      int var30;
      int var31;
      int var32;
      label269:
      while (true) {
         double var10000;
         label215:
         if (var19 < 4) {
            byte var44 = var18;
            if (var9 > 1L) {
               if (var18 != 0) {
                  var10000 = var8.nextDouble() * Math.PI * 2.0;
                  break label215;
               }

               var44 = 4;
            }

            var10000 = var8.nextInt(var44) != 0 ? (double)var7 + (var8.nextDouble() - 0.5) * 2.2 : var8.nextDouble() * Math.PI * 2.0;
         } else {
            if (var9 >= 0L) {
               return;
            }

            var10000 = var8.nextDouble() * Math.PI * 2.0;
         }

         while (true) {
            double var20 = var10000;
            double var22 = 3.0 + 25.0 * Math.sqrt(var8.nextDouble());
            var24 = (int)Math.floor(var1 + Math.cos(var20) * var22);
            var25 = (int)Math.floor(var5 + Math.sin(var20) * var22);
            int var10003 = (int)Math.floor(var3);
            short var10004 = 19477;
            long var10005 = 485500943748239352L ^ var9;
            var10003 += 10;
            short var67 = 26149;
            long var10006 = 3488716891955471812L ^ var9;
            int var26 = H(var0, var13, var24, var10003, var25, 28);
            int var35;
            if (var9 >= 1L) {
               if (var18 == 0) {
                  short var45 = 26502;
                  long var10002 = 3700816090451551342L ^ var9;
                  var35 = var26 == Integer.MIN_VALUE ? (int)Math.floor(var3) : var26 + 1;
               } else {
                  var35 = var26 + 1;
               }
            } else {
               var35 = var26 + var18;
            }

            int var27;
            label264: {
               label277: {
                  var27 = var35;
                  var36 = var26;
                  int var46 = var18;
                  if (var9 >= 0L) {
                     if (var18 != 0) {
                        break label264;
                     }

                     var47 = 26502;
                     if (var9 <= 0L) {
                        break label277;
                     }

                     long var55 = 3700816090451551342L ^ var9;
                     var46 = Integer.MIN_VALUE;
                  }

                  if (var26 == var46) {
                     short var37 = 17208;
                     var10001 = 4376590244784898267L ^ var9;
                     var36 = 8;
                     break label264;
                  }

                  short var48 = 14451;
                  long var56 = 1847935531302353796L ^ var9;
                  var36 = var8.nextInt(8);
                  var47 = var18;
               }

               if (var47 == 0) {
                  if (var36 == 0) {
                     var36 = ((M(var0, var24, var27 + 1, var25, (char)var15, var16, var17)) ? 1 : 0);
                     if (var18 == 0) {
                        if (var36 != 0) {
                           CyberspaceISO88591.q var28 = e((double)var24 + 0.5, (double)var27 + 0.5, (double)var25 + 0.5, 0, 1, var11, 0, var8);
                           var28.C = 26.0F + var8.nextFloat() * 14.0F;
                           var28.H = 60.0 + var8.nextDouble() * 40.0;
                           var28.l *= 1.25F;
                           m.add(var28);
                           return;
                        }

                        short var38 = 17208;
                        var10001 = 4376590244784898267L ^ var9;
                        var36 = 8;
                     }
                  } else {
                     short var39 = 17208;
                     var10001 = 4376590244784898267L ^ var9;
                     var36 = 8;
                  }
               }
            }

            label279: {
               int[] var40 = new int[var36];
               var40[0] = 0;
               var40[1] = 0;
               var40[2] = 1;
               var40[3] = 1;
               var40[4] = 2;
               var40[5] = 3;
               short var57 = 18199;
               long var63 = 2948872389728273653L ^ var9;
               var40[6] = 5;
               var57 = 16928;
               long var64 = 3246993620190167499L ^ var9;
               short var65 = 17208;
               long var66 = 4376590244784898267L ^ var9;
               var40[7] = 8;
               int[] var34 = var40;
               var29 = var27 + var34[var8.nextInt(var34.length)];
               byte var41 = ((M(var0, var24, var29, var25, (char)var15, var16, var17)) ? (byte)1 : (byte)0);
               if (var18 == 0) {
                  if (var41 == 0) {
                     if (var9 < 0L) {
                        if (var18 == 0) {
                           break;
                        }
                        break label279;
                     }

                     if (var18 == 0) {
                        var19++;
                        if (var18 == 0) {
                           break;
                        }
                        break label279;
                     }

                     var41 = 0;
                  } else {
                     var41 = 0;
                  }
               }

               label281: {
                  var30 = var41;
                  var31 = 0;
                  var32 = 0;
                  short var52 = 29662;
                  long var59 = 6541063185802375225L ^ var9;
                  int var33 = var8.nextInt(10);
                  int var42 = var33;
                  byte var53 = var18;
                  if (var9 > 1L) {
                     label241:
                     if (var18 == 0) {
                        if (var9 >= 0L) {
                           if (var33 >= 4) {
                              var42 = var33;
                              var53 = var18;
                              break label241;
                           }

                           var42 = ((var8.nextBoolean()) ? 1 : 0);
                           if (var18 == 0) {
                              var42 = var42 != 0 ? 1 : -1;
                           }
                        } else if (4 == 0) {
                           var42 = var33 != 0 ? 1 : -1;
                        }

                        var30 = var42;
                        if (var9 < 0L) {
                           if (var18 != 0) {
                              return;
                           }

                           if (var18 != 0) {
                              break label269;
                           }

                           if (var9 >= 0L) {
                              if (var18 != 0) {
                                 break label269;
                              }

                              var19++;
                              if (var18 == 0) {
                                 break;
                              }
                           } else if (var18 == 0) {
                              break;
                           }
                           break label279;
                        }

                        if (var18 == 0) {
                           break label281;
                        }

                        var42 = var33;
                        var53 = var18;
                     } else {
                        var53 = var18;
                     }
                  }

                  if (var9 > 1L) {
                     label229:
                     if (var53 == 0) {
                        if (var9 >= 1L) {
                           long var60 = 4376590244784898267L ^ var9;
                           if (var42 >= 8) {
                              var42 = var33;
                              var53 = var18;
                              break label229;
                           }

                           var42 = ((var8.nextBoolean()) ? 1 : 0);
                           if (var18 == 0) {
                              var42 = var42 != 0 ? 1 : -1;
                           }
                        } else if (17208 == 0) {
                           var42 = var42 != 0 ? 1 : -1;
                        }

                        var32 = var42;
                        if (var9 <= 1L) {
                           if (var18 != 0) {
                              return;
                           }

                           if (var18 != 0) {
                              break label269;
                           }

                           if (var9 >= 0L) {
                              if (var18 != 0) {
                                 break label269;
                              }

                              var19++;
                              if (var18 == 0) {
                                 break;
                              }
                           } else if (var18 == 0) {
                              break;
                           }
                           break label279;
                        }

                        if (var18 == 0) {
                           break label281;
                        }

                        var42 = var33;
                        var53 = var18;
                     } else {
                        var53 = var18;
                     }
                  }

                  if (var9 >= 1L) {
                     if (var53 == 0) {
                        short var54 = 17208;
                        long var61 = 4376590244784898267L ^ var9;
                        var31 = var42 == 8 ? 1 : -1;
                     } else {
                        var31 = var42;
                     }
                  } else {
                     var31 = var42 == var53 ? 1 : -1;
                  }
               }

               boolean var43 = M(var0, var24 + var30, var29 + var31, var25 + var32, (char)var15, var16, var17);
               if (var18 != 0) {
                  return;
               }

               if (var43) {
                  break label269;
               }

               if (var9 >= 0L) {
                  if (var18 != 0) {
                     break label269;
                  }

                  var19++;
                  if (var18 == 0) {
                     break;
                  }
               } else if (var18 == 0) {
                  break;
               }
            }

            if (var9 >= 0L) {
               return;
            }

            var10000 = var8.nextDouble() * Math.PI * 2.0;
         }
      }

      m.add(e((double)var24 + 0.5, (double)var29 + 0.5, (double)var25 + 0.5, var30, var31, var11, var32, var8));
   }

   private static CyberspaceISO88591.q e(double var0, double var2, double var4, int var6, int var7, long var8, int var10, ThreadLocalRandom var11) {
      CyberspaceISO88591.q var13;
      CyberspaceISO88591.q var10000;
      float var10001;
      label17: {
         var13 = new CyberspaceISO88591.q();
         var13.m = var0;
         boolean var12 = false;
         var13.T = var2;
         var13.j = var4;
         var10000 = var13;
         if (var8 > 0L) {
            var13.G = var6;
            var13.Y = var7;
            var13.i = var10;
            var10000 = var13;
            var10001 = 6.0F;
            if (var12) {
               break label17;
            }

            var13.C = 6.0F + var11.nextFloat() * 10.0F;
            var13.H = 14.0 + var11.nextDouble() * 40.0;
            var13.l = 0.08F + var11.nextFloat() * 0.05F;
            var10000 = var13;
         }

         short var10002 = 7038;
         long var10003 = 856819294599748860L ^ var8;
         var10001 = var11.nextInt(7) == 0 ? 1.0F : 0.0F;
      }

      var10000.N = var10001;
      var13.R[0] = var0;
      var13.R[1] = var2;
      var13.R[2] = var4;
      var13.z = 1;
      return var13;
   }
   private static boolean p(class_638 var0, CyberspaceISO88591.q var1, float var2, long var3) {
      int var28 = 0;
      CyberspaceISO88591.q var33 = null;
      CyberspaceISO88591.q var34 = null;
      double var35 = 0.0;
      int var38 = 0;
      byte var44 = 0;
      byte var10;
      float var27;
      label227: {
         long var5 = var3 ^ 12593663296013L;
         long var10001 = var3 ^ 111429657168282L;
         int var7 = (int)((var3 ^ 111429657168282L) >>> 48);
         int var8 = (int)((var3 ^ 111429657168282L) << 16 >>> 32);
         int var9 = (int)(var10001 << 48 >>> 48);
         var1.w += var2;
         var10 = 0;
         float var11 = Math.min(var1.C * 0.55F, 11.0F);
         CyberspaceISO88591.q var10000 = var1;
         if (var10 == 0) {
            var27 = var1.s;
            if (var3 < 1L) {
               break label227;
            }

            if (var1.s >= 0.0F) {
               var1.s += var2;
               var1.Z = Math.max(0.0F, var1.Z - var1.C * var2);
               var27 = var1.Z;
               break label227;
            }

            var1.Z = Math.min(var11, var1.Z + var1.C * var2);
            var10000 = var1;
         }

         double var12 = (double)(var10000.C * var2);
         ThreadLocalRandom var14 = ThreadLocalRandom.current();
         int var15 = 0;

         label184:
         while (true) {
            double var30 = 0.0;
            if (var12 > 1.0E-6) {
               var28 = var15;
               byte var40 = var10;
               if (var3 >= 0L) {
                  if (var10 != 0) {
                     break;
                  }

                  var40 = var10;
               }

               if (var3 >= 0L) {
                  if (var40 != 0) {
                     break;
                  }

                  var15++;
                  short var41 = 3418;
                  long var10002 = 3571146742590974212L ^ var3;
                  var40 = 16;
               }

               if (var28 >= var40 && var3 > 0L) {
                  var28 = 1;
                  break;
               }
            } else if (var3 > 0L) {
               var28 = 1;
               break;
            }

            do {
               label203: {
                  CyberspaceISO88591.q var29 = var1;
                  byte var42 = var10;
                  if (var3 >= 1L) {
                     if (var10 == 0) {
                        if (var1.G != 0) {
                           var30 = var1.m;
                           break label203;
                        }

                        var29 = var1;
                     }

                     var42 = var10;
                  }

                  if (var42 == 0) {
                     if (var29.Y != 0) {
                        var30 = var1.T;
                        break label203;
                     }

                     var29 = var1;
                  }

                  var30 = var29.j;
               }

               label205: {
                  double var16 = var30;
                  int var18 = var1.G + var1.Y + var1.i;
                  double var19 = var18 > 0 ? Math.floor(var16 - 0.5 + 1.0E-6) + 1.5 : Math.ceil(var16 - 0.5 - 1.0E-6) - 0.5;
                  double var21 = Math.abs(var19 - var16);
                  double var31 = var21;
                  if (var10 == 0) {
                     double var43 = 0.0;
                     label206: {
                        label207: {
                           label147: {
                              double var45;
                              int var32 = (var45 = var21 - var12) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                              if (var3 > 0L) {
                                 if (var32 <= 0) {
                                    break label147;
                                 }

                                 var33 = var1;
                                 var43 = var12 * (double)var18;
                                 if (var3 < 1L) {
                                    break label207;
                                 }

                                 j(var1, var43);
                                 var32 = var10;
                                 var1.H -= var12;
                              }

                              if (var32 == 0) {
                                 continue;
                              }
                           }

                           var34 = var1;
                           if (var3 < 1L) {
                              break label206;
                           }

                           j(var1, var21 * (double)var18);
                           var33 = var1;
                           var43 = var1.H - var21;
                        }

                        var33.H = var43;
                        var35 = var12;
                        if (var10 != 0) {
                           break label205;
                        }

                        var12 -= var21;
                        var34 = var1;
                     }

                     var31 = var34.H;
                  }

                  double var46;
                  int var36 = (var46 = var31 - 0.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                  if (var3 <= 1L) {
                     return var36 != 0;
                  }

                  if (var36 <= 0) {
                     var1.s = 0.0F;
                     return true;
                  }

                  var35 = Math.floor(var1.m);
               }

               int var23 = (int)var35;
               int var24 = (int)Math.floor(var1.T);
               int var25 = (int)Math.floor(var1.j);
               int var37 = ((M(var0, var23 + var1.G, var24 + var1.Y, var25 + var1.i, (char)var7, var8, var9)) ? 1 : 0);
               if (var10 == 0) {
                  var37 = var37 == 0 ? 1 : 0;
               }

               label209: {
                  int var26;
                  label130: {
                     var26 = var37;
                     var38 = var26;
                     label129:
                     if (var10 == 0) {
                        if (var26 == 0) {
                           float var47;
                           var38 = (var47 = var14.nextFloat() - 0.14F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                           var44 = var10;
                           if (var3 < 0L) {
                              break label130;
                           }

                           if (var10 != 0) {
                              break label129;
                           }

                           if (var38 >= 0) {
                              break label209;
                           }
                        }

                        var38 = ((s(var0, var1, var23, var5, var24, var25, var14)) ? 1 : 0);
                     }

                     var44 = var10;
                  }

                  if (var3 > 0L) {
                     if (var44 == 0) {
                        if (var38 != 0) {
                           break label209;
                        }

                        var38 = var26;
                     }

                     var44 = var10;
                  }

                  if (var44 != 0) {
                     return var38 != 0;
                  }

                  if (var38 != 0) {
                     var1.s = 0.0F;
                     return true;
                  }
               }

               if (var10 == 0) {
                  continue label184;
               }
            } while (var3 <= 0L);

            var28 = 1;
            break;
         }

         return var28 != 0;
      }

      float var48;
      int var39 = (var48 = var27 - 0.0F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
      if (var10 == 0) {
         if (var39 <= 0) {
            float var49;
            int var50 = (var49 = var1.s - 0.15F) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1);
            if (var10 != 0) {
               return var50 != 0;
            }

            if (var50 >= 0) {
               return false;
            }
         }

         var39 = 1;
      }

      return var39 != 0;
   }

   private static void j(CyberspaceISO88591.q var0, double var1) {
      var0.m = var0.m + (double)var0.G * var1;
      var0.T = var0.T + (double)var0.Y * var1;
      var0.j = var0.j + (double)var0.i * var1;
   }

   private static boolean s(class_638 var0, CyberspaceISO88591.q var1, int var2, long var3, int var5, int var6, ThreadLocalRandom var7) {
      int[][] var21 = null;
      byte var28 = 0;
      byte var29 = 0;
      long var10001 = var3 ^ 121135491566487L;
      int var8 = (int)((var3 ^ 121135491566487L) >>> 48);
      int var9 = (int)((var3 ^ 121135491566487L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      int[][] var12 = new int[4][];
      int var13 = 0;
      byte var11 = 0;
      int var10000 = 1045;
      var10001 = 6351852267956462154L ^ var3;
      int[][] var14 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}, {0, -1, 0}};
      int[][] var15 = var14;
      int var16 = var14.length;
      int var17 = 0;

      label101: {
         while (true) {
            if (var17 < var16) {
               var21 = var15;
               var28 = var11;
               if (var3 <= 0L) {
                  break label101;
               }

               if (var11 != 0) {
                  break;
               }

               int[] var18;
               label95: {
                  var18 = var15[var17];
                  var10000 = var18[0];
                  if (var3 >= 1L) {
                     var10000 *= var1.G;
                     if (var11 != 0) {
                        break label95;
                     }

                     var10000 = var10000 + var18[1] * var1.Y + var18[2] * var1.i;
                  }

                  var10000 = var10000 == 0 ? 1 : 0;
               }

               int var19 = var10000;
               int var24 = var11;
               if (var3 >= 1L) {
                  if (var11 == 0) {
                     label109: {
                        var24 = var19;
                        if (var3 > 0L) {
                           if (var19 == 0) {
                              break label109;
                           }

                           var24 = var18[1];
                        }

                        label74: {
                           label73:
                           if (var11 == 0) {
                              if (var24 != 0) {
                                 var24 = var7.nextInt(3);
                                 var29 = var11;
                                 if (var3 <= 1L) {
                                    break label74;
                                 }

                                 if (var11 != 0) {
                                    break label73;
                                 }

                                 if (var24 != 0) {
                                    break label109;
                                 }
                              }

                              var24 = ((M(var0, var2 + var18[0], var5 + var18[1], var6 + var18[2], (char)var8, var9, var10)) ? 1 : 0);
                           }

                           var29 = var11;
                        }

                        if (var3 > 1L) {
                           if (var29 == 0) {
                              if (var24 == 0) {
                                 break label109;
                              }

                              var24 = var13;
                           }

                           var29 = 4;
                        }

                        if (var24 < var29) {
                           var12[var13++] = var18;
                        }
                     }

                     var17++;
                  }

                  var24 = var11;
               }

               if (var24 == 0) {
                  continue;
               }
            }

            if (var11 != 0) {
               return var13 != 0;
            }

            if (var13 == 0) {
               return false;
            }

            var21 = var12;
            break;
         }

         var28 = (byte)(var7.nextInt(var13));
      }

      int[] var20 = var21[var28];
      var1.G = var20[0];
      var1.Y = var20[1];
      var1.i = var20[2];
      short var10004 = 1045;
      long var10005 = 6351852267956462154L ^ var3;
      System.arraycopy(var1.R, 0, var1.R, 3, 6);
      var1.R[0] = (double)var2 + 0.5;
      var1.R[1] = (double)var5 + 0.5;
      var1.R[2] = (double)var6 + 0.5;
      var1.z = Math.min(var1.z + 1, 3);
      return true;
   }

   private static void T(class_638 var0, double var1, long var3, double var5, double var7, ThreadLocalRandom var9) {
      long var10 = var3 ^ 32454867289961L;
      int var13 = 0;
      byte var12 = 0;

      while (var13 < 3) {
         int var18;
         int var19;
         int var20;
         label64: {
            double var14 = var9.nextDouble() * Math.PI * 2.0;
            double var16 = 1.5 + 16.0 * Math.sqrt(var9.nextDouble());
            var18 = (int)Math.floor(var1 + Math.cos(var14) * var16);
            var19 = (int)Math.floor(var7 + Math.sin(var14) * var16);
            int var10003 = (int)Math.floor(var5) + 4;
            short var10005 = 12612;
            long var10006 = 9107289657860798973L ^ var3;
            var20 = H(var0, var10, var18, var10003, var19, 14);
            int var10000 = var20;
            if (var3 >= 0L) {
               short var10001 = 16583;
               long var10002 = 5305549580344084596L ^ var3;
               if (var20 != Integer.MIN_VALUE) {
                  break label64;
               }

               var10000 = var12;
            }

            if (var3 >= 0L) {
               if (var10000 != 0) {
                  break label64;
               }

               var13++;
               var10000 = var12;
            }

            if (var10000 == 0) {
               continue;
            }
            break;
         }

         CyberspaceISO88591.s var21;
         CyberspaceISO88591.s var22;
         float var23;
         label41: {
            var21 = new CyberspaceISO88591.s();
            var21.g = (double)var18 + 0.1 + var9.nextDouble() * 0.8;
            var21.W = (double)var20 + 1.02 + var9.nextDouble() * 0.3;
            var21.U = (double)var19 + 0.1 + var9.nextDouble() * 0.8;
            var22 = var21;
            if (var3 > 1L) {
               var23 = 0.25F;
               if (var12 != 0) {
                  break label41;
               }

               var21.B = 0.25F + var9.nextFloat() * 0.55F;
               var21.t = 0.035F + var9.nextFloat() * 0.045F;
               var21.r = var9.nextFloat() * 6.28F;
               var22 = var21;
            }

            var23 = var9.nextBoolean() ? 1.0F : -1.0F;
         }

         label35: {
            float var24 = 0.8F;
            float var25 = var9.nextFloat() * 1.6F;
            if (var3 >= 1L) {
               var22.V = var23 * (0.8F + var25);
               var22 = var21;
               var23 = 2.2F;
               if (var12 != 0) {
                  break label35;
               }

               var24 = var9.nextFloat();
               var25 = 2.8F;
            }

            var22.q = var23 + var24 * var25;
            var22 = var21;
            var23 = var9.nextInt(5) == 0 ? 1.0F : 0.0F;
         }

         var22.K = var23;
         b.add(var21);
         return;
      }
   }
   private static int H(class_638 var0, long var1, int var3, int var4, int var5, int var6) {
      long var10001 = var1 ^ 42473158713872L;
      int var7 = (int)((var1 ^ 42473158713872L) >>> 48);
      int var8 = (int)((var1 ^ 42473158713872L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      int var11 = 0;
      boolean var10 = false;

      int var19;
      label57:
      while (true) {
         if (var11 < var6) {
            var19 = var4;
         } else {
            var19 = 26502;
            if (var1 >= 0L) {
               var10001 = 3700700608682649690L ^ var1;
               var19 = Integer.MIN_VALUE;
               break;
            }
         }

         do {
            if (var1 > 1L) {
               if (var10) {
                  return var19;
               }

               var19 -= var11;
            }

            int var12 = var19;
            byte var13 = ((var10) ? (byte)1 : (byte)0);
            if (var1 > 1L) {
               if (!var10) {
                  label64: {
                     class_638 var14 = var0;
                     int var16 = var3;
                     int var10002 = var12;
                     int var10003 = var5;
                     int var10004 = var7;
                     if (var1 > 1L) {
                        if (M(var0, var3, var12, var5, (char)var7, var8, var9)) {
                           break label64;
                        }

                        var14 = var0;
                        var16 = var3;
                        var10002 = var12 + 1;
                        var10003 = var5;
                        var10004 = (char)var7;
                     }

                     var13 = ((M(var14, var16, var10002, var10003, (char)var10004, var8, var9)) ? (byte)1 : (byte)0);
                     if (var10) {
                        return var13;
                     }

                     if (var13 != 0) {
                        return var12;
                     }
                  }

                  var11++;
               }

               var13 = ((var10) ? (byte)1 : (byte)0);
            }

            if ((var13 == 0)) {
               continue label57;
            }

            var19 = 26502;
         } while (var1 < 0L);

         var10001 = 3700700608682649690L ^ var1;
         var19 = Integer.MIN_VALUE;
         break;
      }

      return var19;
   }

   private static boolean M(class_638 var0, int var1, int var2, int var3, char var4, int var5, int var6) {
      l.method_10103(var1, var2, var3);
      boolean var9 = false;
      class_638 var10000 = var0;
      if (!var9) {
         boolean var11 = var0.method_8477(l);
         if (var5 <= 0) {
            return var11;
         }

         if (!var11) {
            return false;
         }

         var10000 = var0;
      }

      class_2680 var10 = var10000.method_8320(l);
      boolean var12 = var10.method_26215();
      if (!var9) {
         if (!var12) {
            class_2680 var13 = var10;
            if (!var9) {
               if (!var10.method_26220(var0, l).method_1110()) {
                  return false;
               }

               var13 = var10;
            }

            boolean var14 = var13.method_26227().method_15769();
            if (var9) {
               return var14;
            }

            if (!var14) {
               return false;
            }
         }

         var12 = true;
      }

      return var12;
   }

   private static double H(double var0, double var2, double var4, double var6, double var8, double var10) {
      return (var0 - var6) * (var0 - var6) + (var2 - var8) * (var2 - var8) + (var4 - var10) * (var4 - var10);
   }

   static void trail(CyberspaceISO88591.q var0, double[] var1) {
      var1[0] = var0.m;
      var1[1] = var0.T;
      var1[2] = var0.j;
      double var2 = (double)var0.Z;
      double var4 = var0.m;
      double var6 = var0.T;
      double var8 = var0.j;
      int var10 = 1;

      for (int var11 = 0; var11 < var0.z && var10 < 3 && var2 > 0.0; var11++) {
         double var12 = var0.R[var11 * 3];
         double var14 = var0.R[var11 * 3 + 1];
         double var16 = var0.R[var11 * 3 + 2];
         double var18 = Math.sqrt(H(var12, var14, var16, var4, var6, var8));
         if (var18 >= var2) {
            double var20 = var2 / var18;
            var4 += (var12 - var4) * var20;
            var6 += (var14 - var6) * var20;
            var8 += (var16 - var8) * var20;
            var2 = 0.0;
         } else {
            var4 = var12;
            var6 = var14;
            var8 = var16;
            var2 -= var18;
         }

         var1[var10 * 3] = var4;
         var1[var10 * 3 + 1] = var6;
         var1[var10 * 3 + 2] = var8;
         var10++;
      }

      for (int var22 = var10; var22 < 3; var22++) {
         var1[var22 * 3] = var1[(var10 - 1) * 3];
         var1[var22 * 3 + 1] = var1[(var10 - 1) * 3 + 1];
         var1[var22 * 3 + 2] = var1[(var10 - 1) * 3 + 2];
      }
   }

   static {
      long var0 = 27499311722275L;
      long[] var6 = new long[17];
      int var3 = 0;
      String var4 = "\u008d3\u0005t\u0005Ã\u008cÄó\u0083\u0012õ\u009dþR/Ë\u009cÜÙe+äkæ¤%2ë¥NYØ$¼Ü\r9<$±kÀþ3W8\u0004^aãÇÄ\b\u0019/ÊÆñrôTò]ü3>í\u0012&#\u009fÖZ¬-*e?Þ\u000e\u009eÕF\u0084Ú3\u0005l\u0086á\b\u009d'{\b\\\u0099\u007fU9\u0084=;\u0001£-å°ñ^\bI¤¡T\u000e\b~ñ";
      int var5 = "\u008d3\u0005t\u0005Ã\u008cÄó\u0083\u0012õ\u009dþR/Ë\u009cÜÙe+äkæ¤%2ë¥NYØ$¼Ü\r9<$±kÀþ3W8\u0004^aãÇÄ\b\u0019/ÊÆñrôTò]ü3>í\u0012&#\u009fÖZ¬-*e?Þ\u000e\u009eÕF\u0084Ú3\u0005l\u0086á\b\u009d'{\b\\\u0099\u007fU9\u0084=;\u0001£-å°ñ^\bI¤¡T\u000e\b~ñ"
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
            long var21 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var21;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[17];
                     short var9 = 11646;
                     o = 64;
                     short var10 = 8487;
                     p = 50;
                     short var11 = 23721;
                     R = 46;
                     short var12 = 467;
                     k = 60;
                     m = new ArrayList<>();
                     b = new ArrayList<>();
                     l = new class_2339();
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var21;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "\u0000ü\u0017\u009e\\\u008b\u0018\u0099ô\u0081Ô¸\u0091øG{";
                  var5 = "\u0000ü\u0017\u009e\\\u008b\u0018\u0099ô\u0081Ô¸\u0091øG{".length();
                  var2 = 0;
            }

            int var14 = var2;
            var2 += 8;
            var7 = var4.substring(var14, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   static final class q {
      double m;
      double T;
      double j;
      int G;
      int Y;
      int i;
      float C;
      double H;
      final double[] R = new double[9];
      int z;
      float w;
      float s = -1.0F;
      float l;
      float N;
      float Z;
   }

   static final class s {
      double g;
      double W;
      double U;
      float B;
      float t;
      float r;
      float V;
      float H;
      float q;
      float K;
   }
}
