package dev.purxiy.features.skins3d;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

public final class Skins3dISO885912 {
   public static final int M = 0;
   public static final int P = 1;
   public static final int K;
   public static final int c;
   public static final int o;
   public static final int A;
   public static final int j;
   public static final int Z;
   public static final float[] I;
   public static final float[] H;
   static final int D;
   static final int S;
   public static final int[][] C;
   private static final int[][] r;
   private static final int[][] u;
   public static final int[][] p;
   public static final float[][] U;
   private static final int[] q;
   private static final int[] h;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;

   private Skins3dISO885912() {
   }

   public static int[] box(int var0, boolean var1) {
      return (var1 ? u : r)[var0];
   }

   public static Skins3dISO885912.Inner_r build(int[] var0, boolean var1) {
      long var2 = 130246926358306L;
      long var4 = var2 ^ 71449825659493L;
      if (var0.length < 4096) {
         throw new IllegalArgumentException(a(-2043119160 - -14462, -2043119160 - -6618, (int)var2) + var0.length);
      } else {
         Skins3dISO885912.Inner_o[] var6 = new Skins3dISO885912.Inner_o[6];

         for (int var7 = 0; var7 < 6; var7++) {
            var6[var7] = C(var4, var0, var7, box(var7, var1));
         }

         return new Skins3dISO885912.Inner_r(var6, var1);
      }
   }

   public static Skins3dISO885912.Inner_r readModel(InputStream var0, boolean var1) throws IOException {
      long var2 = 64870636518276L;

      Skins3dISO885912.Inner_r var21;
      try (DataInputStream var4 = new DataInputStream(new GZIPInputStream(var0))) {
         if (var4.readInt() != 1448627506) {
            throw new IOException(a(549576510 - (char)-16294, 549576510 - (char)-26510, (int)var2));
         }

         float var5 = var4.readFloat();
         if (!Float.isFinite(var5) || var5 < 0.0078125F || var5 > 1.0F) {
            throw new IOException(a(549576510 - (char)-16295, -549576510 - -((char)-13686), (int)var2));
         }

         float[][] var6 = new float[6][3];

         for (float[] var10 : var6) {
            for (int var11 = 0; var11 < 3; var11++) {
               var10[var11] = var4.readFloat();
               if (!Float.isFinite(var10[var11]) || Math.abs(var10[var11]) > 128.0F) {
                  throw new IOException(a(549576510 - (char)-16293, 549576510 - (char)-23199, (int)var2));
               }
            }
         }

         Skins3dISO885912.Inner_o[] var18 = new Skins3dISO885912.Inner_o[6];
         int var19 = 0;

         for (int var20 = 0; var20 < 6; var20++) {
            int[] var22 = new int[8];

            for (int var23 = 0; var23 < 3; var23++) {
               var22[var23] = var4.readInt();
               if (Math.abs((long)var22[var23]) > 128L) {
                  throw new IOException(a(549576510 - (char)-16292, -549576510 - -((char)-9640), (int)var2));
               }
            }

            int var24 = var4.readInt();
            if (var24 < 0 || var24 > 100000 - var19) {
               throw new IOException(a(549576510 - (char)-16301, -549576510 - -((char)-29930), (int)var2));
            }

            var19 += var24;
            int[] var12 = new int[var24 * 5];

            for (int var13 = 0; var13 < var24; var13++) {
               int var14 = var13 * 5;
               var12[var14] = var4.readInt();
               if ((var12[var14] & 7) >= C.length) {
                  throw new IOException(a(549576510 - (char)-16297, 549576510 - (char)-29653, (int)var2));
               }

               for (int var15 = 1; var15 <= 4; var15++) {
                  var12[var14 + var15] = var4.readInt();
                  if ((var12[var14 + var15] & 0xFF000000) != 0) {
                     throw new IOException(a(549576510 - (char)-16296, -549576510 - -((char)-17479), (int)var2));
                  }
               }
            }

            var18[var20] = new Skins3dISO885912.Inner_o(var20, var22, var12, var24, var5);
         }

         if (var4.read() != -1) {
            throw new IOException(a(549576510 - (char)-16291, -549576510 - -((char)-19397), (int)var2));
         }

         var21 = new Skins3dISO885912.Inner_r(var18, var1, true, var6);
      }

      return var21;
   }

   static int texel(int[] var0, int var1, boolean var2, int var3, int var4) {
      int var5 = var0[3];
      int var6 = var0[5];
      int var7 = var0[6];
      int var8 = var0[7];

      return switch (var1) {
         case 0 -> var2 ? var7 + var6 + var5 + var3 + 64 * (var8 + var6 + var4) : var7 + var6 - 1 - var3 + 64 * (var8 + var6 + var4);
         case 1 -> var2 ? var7 + var6 + var5 + var3 + 64 * (var8 + var6 - 1 - var4) : var7 + var6 + var3 + 64 * (var8 + var6 - 1 - var4);
         default -> var2 ? var7 + 2 * var6 + var5 + var5 - 1 - var3 + 64 * (var8 + var6 + var4) : var7 + var6 + var3 + 64 * (var8 + var6 + var4);
      };
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Skins3dISO885912.Inner_o C(long var0, int[] var2, int var3, int[] var4) {
      byte var76 = 0;
      byte var79 = 0;
      int var82 = 0;
      byte[] var85 = null;
      byte var87 = 0;
      byte var88 = 0;
      byte var89 = 0;
      int[] var98 = null;
      long var5 = var0 ^ 123022231203895L;
      long var7 = var0 ^ 100641125782436L;
      long var9 = var0 ^ 86538699811461L;
      int var12 = var4[3];
      int var13 = var4[4];
      int var14 = var4[5];
      int var15 = var12 + 2;
      int var16 = var13 + 2;
      int var17 = var14 + 2;
      int var18 = var15 * var16 * var17;
      int[][] var19 = new int[][]{new int[var18], new int[var18], new int[var18]};
      byte[] var20 = new byte[var18];
      byte var11 = 0;
      boolean var21 = true;
      byte var22 = 2;
      byte var23 = 3;
      int[] var24 = new int[3];
      int[] var25 = new int[3];
      int var26 = -1;

      int var10000;
      label1003:
      while (true) {
         int var27;
         if (var26 <= var12) {
            var10000 = -1;
            if (var11 != 0) {
               break;
            }

            var27 = -1;
         } else {
            var10000 = 3257;
            if (var0 >= 1L) {
               var10000 = a(3257, 4021233263241845840L ^ var0);
               break;
            }

            if (var11 != 0) {
               break;
            }

            var27 = 3257;
         }

         while (true) {
            while (true) {
               if (var27 > var13) {
                  if (var0 > 1L) {
                     var26++;
                  }

                  if (var11 == 0) {
                     continue label1003;
                  }
                  break;
               }

               if (var0 < 0L) {
                  if (var11 == 0) {
                     continue label1003;
                  }
                  break;
               }

               if (var11 != 0) {
                  if (var11 == 0) {
                     continue label1003;
                  }
                  break;
               }

               int var28 = -1;

               while (true) {
                  if (var28 > var14) {
                     if (var0 > 0L) {
                        var27++;
                     }

                     var76 = var11;
                     break;
                  }

                  var76 = var11;
                  if (var0 <= 0L) {
                     break;
                  }

                  if (var11 != 0) {
                     var76 = var11;
                     break;
                  }

                  int var29 = var26 + 1 + var15 * (var27 + 1 + var16 * (var28 + 1));
                  if (var11 == 0) {
                     if (var26 < 0) {
                        var24[0] = -1;
                     } else if (var0 >= 1L) {
                        if (var11 == 0) {
                           var24[0] = var26 >= var12 ? 1 : 0;
                        } else {
                           var24[0] = var26;
                        }
                     } else {
                        var24[0] = var26 >= var11 ? 1 : 0;
                     }
                  } else if (var0 >= 1L) {
                     if (var11 == 0) {
                        var24[0] = var26 >= var12 ? 1 : 0;
                     } else {
                        var24[0] = var26;
                     }
                  } else {
                     var24[0] = var26 >= var11 ? 1 : 0;
                  }

                  label993:
                  while (true) {
                     int var10002 = var27;
                     if (var0 >= 0L) {
                        if (var11 == 0) {
                           if (var27 < 0) {
                              var10002 = -1;
                           } else {
                              var10002 = var27;
                              if (var0 > 0L) {
                                 if (var11 == 0) {
                                    var10002 = var27 >= var13 ? 1 : 0;
                                 }
                              } else {
                                 var10002 = var27 >= var11 ? 1 : 0;
                              }
                           }
                        } else if (var0 > 0L) {
                           if (var11 == 0) {
                              var10002 = var27 >= var13 ? 1 : 0;
                           }
                        } else {
                           var10002 = var27 >= var11 ? 1 : 0;
                        }
                     } else if (var0 > 0L) {
                        if (var11 == 0) {
                           var10002 = var27 >= var13 ? 1 : 0;
                        }
                     } else {
                        var10002 = var27 >= var11 ? 1 : 0;
                     }

                     var24[1] = var10002;
                     var10002 = var28;
                     if (var0 >= 1L) {
                        if (var11 == 0) {
                           if (var28 < 0) {
                              var24[2] = -1;
                              var10000 = var24[0];
                           } else {
                              var10002 = var28;
                              if (var0 > 0L) {
                                 if (var11 == 0) {
                                    var10002 = var28 >= var14 ? 1 : 0;
                                 }
                              } else {
                                 var10002 = var28 >= var11 ? 1 : 0;
                              }

                              var24[2] = var10002;
                              var10000 = var24[0];
                           }
                        } else {
                           if (var0 > 0L) {
                              if (var11 == 0) {
                                 var10002 = var28 >= var14 ? 1 : 0;
                              }
                           } else {
                              var10002 = var28 >= var11 ? 1 : 0;
                           }

                           var24[2] = var10002;
                           var10000 = var24[0];
                        }
                     } else {
                        if (var0 > 0L) {
                           if (var11 == 0) {
                              var10002 = var28 >= var14 ? 1 : 0;
                           }
                        } else {
                           var10002 = var28 >= var11 ? 1 : 0;
                        }

                        var24[2] = var10002;
                        var10000 = var24[0];
                     }

                     label991:
                     while (true) {
                        if (var11 == 0) {
                           if (var10000 == 0) {
                              var10000 = var24[1];
                              if (var11 == 0) {
                                 if (var10000 == 0) {
                                    var10000 = var24[2];
                                    if (var11 == 0) {
                                       if (var10000 == 0) {
                                          var20[var29] = 1;
                                          if (var0 >= 0L) {
                                             if (var11 == 0) {
                                                var28++;
                                                var10000 = var11;
                                                break label993;
                                             }

                                             var10000 = Math.clamp((long)var26, 0, var12 - 1);
                                          } else {
                                             var10000 = Math.clamp((long)var11, 0, var12 - 1);
                                          }
                                       } else {
                                          var10000 = Math.clamp((long)var26, 0, var12 - 1);
                                       }
                                    }
                                 } else {
                                    var10000 = Math.clamp((long)var26, 0, var12 - 1);
                                 }
                              }
                           } else {
                              var10000 = Math.clamp((long)var26, 0, var12 - 1);
                           }
                        }

                        while (true) {
                           int var30 = var10000;
                           int var31 = Math.clamp((long)var27, 0, var13 - 1);
                           int var32 = Math.clamp((long)var28, 0, var14 - 1);
                           byte var33 = 1;
                           int var34 = 1;
                           int var35 = 0;

                           label1021: {
                              while (var35 < 3) {
                                 if (var11 != 0) {
                                    if (var11 == 0) {
                                       if (-1 < 0) {
                                          var25[var35] = -1;
                                       } else if (var0 >= 1L) {
                                          if (var11 == 0) {
                                             var25[var35] = var26 >= var12 ? 1 : 0;
                                          } else {
                                             var25[var35] = var26;
                                          }
                                       } else {
                                          var25[var35] = var26 >= var11 ? 1 : 0;
                                       }
                                    } else if (var0 >= 1L) {
                                       if (var11 == 0) {
                                          var25[var35] = -1 >= var12 ? 1 : 0;
                                       } else {
                                          var25[var35] = -1;
                                       }
                                    } else {
                                       var25[var35] = -1 >= var11 ? 1 : 0;
                                    }
                                    continue label993;
                                 }

                                 var25[var35] = -1;
                                 var10000 = var24[var35];
                                 if (var0 < 1L) {
                                    continue label991;
                                 }

                                 label1025: {
                                    int var10001 = var11;
                                    if (var0 > 0L) {
                                       if (var11 == 0) {
                                          if (var10000 == 0) {
                                             var79 = var11;
                                             if (var0 < 0L) {
                                                break label1025;
                                             }

                                             if (var11 == 0) {
                                                var35++;
                                                var79 = var11;
                                                break label1025;
                                             }

                                             var10000 = var35;
                                             var10001 = var11;
                                          } else {
                                             var10000 = var35;
                                             var10001 = var11;
                                          }
                                       } else {
                                          var10001 = var11;
                                       }
                                    }

                                    if (var10001 == 0) {
                                       var10000 = var10000 == 0 ? var32 : var30;
                                    }

                                    int var36 = var10000;
                                    var10000 = var35;
                                    if (var0 >= 1L) {
                                       if (var11 == 0) {
                                          var10000 = var35 == 1 ? var32 : var31;
                                       }
                                    } else {
                                       var10000 = var35 == var11 ? var32 : var31;
                                    }

                                    int var37 = var10000;
                                    var10002 = var24[var35];
                                    if (var11 == 0) {
                                       var10002 = var10002 > 0 ? 1 : 0;
                                    }

                                    int var38 = ((((texel(var4, var35, (var10002 != 0), var36, var37)) != 0)) ? 1 : 0);
                                    int var39 = var2[var38] >>> a(1729, 8299423862911587878L ^ var0);
                                    var10000 = var39;
                                    var10001 = var11;
                                    if (var0 >= 0L) {
                                       if (var11 == 0) {
                                          if (var39 < a(7350, 1223640498173398101L ^ var0)) {
                                             var82 = 0;
                                             if (var0 <= 0L) {
                                                break label1021;
                                             }

                                             var33 = 0;
                                             if (var11 == 0) {
                                                if (var0 < 1L) {
                                                   continue label993;
                                                }

                                                var82 = var33;
                                                break label1021;
                                             }

                                             var10000 = var34;
                                             var10001 = var39;
                                          } else {
                                             var10000 = var34;
                                             var10001 = var39;
                                          }
                                       } else {
                                          var10001 = var39;
                                       }
                                    }

                                    if (var0 >= 0L) {
                                       if (var11 == 0) {
                                          var10001 = var10001 >= a(761, 920485473733104148L ^ var0) ? 1 : 0;
                                       }
                                    } else {
                                       var10001 = var10001 >= var11 ? 1 : 0;
                                    }

                                    var34 = var10000 & var10001;
                                    var25[var35] = var38;
                                    var35++;
                                    var79 = var11;
                                 }

                                 if (var79 != 0) {
                                    if (var0 < 1L) {
                                       continue label993;
                                    }

                                    var82 = var33;
                                    break label1021;
                                 }
                              }

                              if (var0 < 1L) {
                                 continue label993;
                              }

                              var82 = var33;
                           }

                           if (var11 == 0) {
                              if (var82 == 0) {
                                 var19[0][var29] = var19[1][var29] = var19[2][var29] = -1;
                                 if (var11 == 0) {
                                    var28++;
                                    var10000 = var11;
                                    break label993;
                                 }

                                 var35 = 0;
                              } else {
                                 var35 = 0;
                              }
                           } else {
                              var35 = var82;
                           }

                           int var101;
                           label986: {
                              while (var35 < 3) {
                                 var10000 = var25[var35];
                                 if (var0 <= 0L) {
                                    break label993;
                                 }

                                 int var61 = var10000;
                                 if (var11 != 0) {
                                    var10000 = var11;
                                    break label993;
                                 }

                                 byte var83 = var11;
                                 if (var0 >= 0L) {
                                    if (var11 == 0) {
                                       label980:
                                       if (var61 < 0) {
                                          int[] var84 = var25;
                                          byte var100 = var11;
                                          if (var0 >= 1L) {
                                             if (var11 == 0) {
                                                if (var0 <= 0L) {
                                                   var61 = var25[1];
                                                   var19[var35][var29] = var61;
                                                   var35++;
                                                   var83 = var11;
                                                   break label980;
                                                }

                                                if (var25[1] >= 0) {
                                                   var61 = var25[1];
                                                   var19[var35][var29] = var61;
                                                   var35++;
                                                   var83 = var11;
                                                   break label980;
                                                }

                                                var84 = var25;
                                                var100 = var11;
                                             } else {
                                                var100 = var11;
                                             }
                                          }

                                          var61 = var0 > 1L
                                             ? (var100 == 0 ? (var0 > 1L ? (var84[2] >= 0 ? var25[2] : var25[0]) : var84[2]) : var84[0])
                                             : var84[var100];
                                          var19[var35][var29] = var61;
                                          var35++;
                                          var83 = var11;
                                       } else {
                                          var19[var35][var29] = var61;
                                          var35++;
                                          var83 = var11;
                                       }
                                    } else {
                                       var83 = var11;
                                    }
                                 }

                                 if (var83 != 0) {
                                    var85 = var20;
                                    var101 = var29;
                                    if (var0 >= 0L) {
                                       var10002 = var34;
                                       if (var11 == 0) {
                                          var10002 = var34 != 0 ? 3 : 2;
                                       }

                                       var20[var29] = (byte)var10002;
                                       var28++;
                                       var10000 = var11;
                                       break label993;
                                    }
                                    break label986;
                                 }
                              }

                              var85 = var20;
                              var101 = var29;
                              if (var0 >= 0L) {
                                 var10002 = var34;
                                 if (var11 == 0) {
                                    var10002 = var34 != 0 ? 3 : 2;
                                 }

                                 var20[var29] = (byte)var10002;
                                 var28++;
                                 var10000 = var11;
                                 break label993;
                              }
                           }

                           var85[var101] = 1;
                           if (var0 >= 0L) {
                              if (var11 == 0) {
                                 var28++;
                                 var10000 = var11;
                                 break label993;
                              }

                              var10000 = Math.clamp((long)var26, 0, var12 - 1);
                           } else {
                              var10000 = Math.clamp((long)var11, 0, var12 - 1);
                           }
                        }
                     }
                  }

                  if (var10000 != 0) {
                     if (var0 > 0L) {
                        var27++;
                     }

                     var76 = var11;
                     break;
                  }
               }

               if (var76 != 0) {
                  if (var0 > 1L) {
                     var26++;
                  }

                  if (var11 == 0) {
                     continue label1003;
                  }
                  break;
               }
            }

            var10000 = 3257;
            if (var0 >= 1L) {
               var10000 = a(3257, 4021233263241845840L ^ var0);
               break label1003;
            }

            if (var11 != 0) {
               break label1003;
            }

            var27 = 3257;
         }
      }

      int[] var50 = new int[var10000];
      int var51 = 0;
      int[] var52 = new int[3];
      int[] var53 = new int[3];
      int[] var54 = new int[4];
      int[] var55 = new int[4];
      int[] var56 = new int[4];
      int var57 = -1;

      while (var57 <= var12) {
         int var58 = -1;

         label549:
         while (true) {
            var10000 = var58;
            int var102 = var13;

            label546: {
               label545:
               while (true) {
                  if (var10000 > var102) {
                     if (var0 >= 0L) {
                        var57++;
                     }
                     break;
                  }

                  var87 = var11;
                  if (var0 <= 1L) {
                     break label546;
                  }

                  if (var11 != 0) {
                     break;
                  }

                  int var60 = -1;

                  label542:
                  while (true) {
                     var10000 = var60;

                     label539: {
                        label538:
                        while (true) {
                           if (var10000 <= var14) {
                              var88 = var11;
                              if (var0 <= 0L) {
                                 break label542;
                              }

                              if (var11 != 0) {
                                 break label539;
                              }
                           } else {
                              if (var0 > 0L) {
                                 break;
                              }

                              var88 = var11;
                              if (var0 <= 0L) {
                                 break label542;
                              }

                              if (var11 != 0) {
                                 break label539;
                              }
                           }

                           while (true) {
                              label1044: {
                                 int var65;
                                 label533: {
                                    var65 = var57 + 1 + var15 * (var58 + 1 + var16 * (var60 + 1));
                                    var89 = var20[var65];
                                    byte var103 = var11;
                                    if (var0 > 1L) {
                                       if (var11 != 0) {
                                          break label533;
                                       }

                                       var103 = 2;
                                    }

                                    if (var89 < var103) {
                                       if (var0 <= 0L) {
                                          if (var11 == 0) {
                                             continue label542;
                                          }
                                          break label1044;
                                       }

                                       if (var11 == 0) {
                                          var60++;
                                          if (var0 < 1L) {
                                             break label538;
                                          }

                                          if (var11 == 0) {
                                             continue label542;
                                          }
                                          break label1044;
                                       }

                                       var89 = 0;
                                    } else {
                                       var89 = 0;
                                    }
                                 }

                                 int var66 = var89;

                                 while (var66 < a(7307, 949441190904024180L ^ var0)) {
                                    int var67 = var66 >> 1;
                                    var10000 = var66;
                                    if (var11 != 0) {
                                       continue label538;
                                    }

                                    var102 = var11;
                                    if (var0 <= 0L) {
                                       continue label545;
                                    }

                                    label491: {
                                       if (var0 > 1L) {
                                          if (var11 != 0) {
                                             break label491;
                                          }

                                          var102 = 1;
                                       }

                                       var10000 = (var66 & var102) == 0 ? -1 : 1;
                                    }

                                    int var68 = var10000;
                                    int var90 = var11;
                                    var52[0] = var57;
                                    var52[1] = var58;
                                    var52[2] = var60;
                                    var52[var67] += var68;
                                    byte var40 = u(var20, var52, var12, var13, var5, var14);
                                    if (var0 >= 0L) {
                                       if (var11 == 0) {
                                          label1049: {
                                             var90 = var40;
                                             if (var0 >= 0L) {
                                                if (var40 == 1) {
                                                   break label1049;
                                                }

                                                var90 = var40;
                                             }

                                             label1102: {
                                                byte var104 = var11;
                                                if (var0 > 0L) {
                                                   if (var11 != 0) {
                                                      break label1102;
                                                   }

                                                   var104 = 3;
                                                }

                                                if (var0 > 0L) {
                                                   label467: {
                                                      if (var90 == var104) {
                                                         var90 = var11;
                                                         if (var0 <= 1L) {
                                                            break label467;
                                                         }

                                                         if (var11 == 0) {
                                                            break label1049;
                                                         }
                                                      }

                                                      var90 = var67 + 1;
                                                   }

                                                   var104 = 3;
                                                }

                                                var90 %= var104;
                                             }

                                             int var41 = var90;
                                             int var42 = (var67 + 2) % 3;
                                             int[] var43 = var68 > 0 ? q : h;
                                             int var44 = 0;

                                             label456: {
                                                label455: {
                                                   label454:
                                                   while (true) {
                                                      int[] var92;
                                                      if (var44 < 4) {
                                                         var92 = var43;
                                                      } else {
                                                         var92 = var54;
                                                         if (var0 > 0L) {
                                                            var90 = var54[0];
                                                            if (var0 > 1L) {
                                                               if (var11 != 0) {
                                                                  break label456;
                                                               }

                                                               var90 -= var54[2];
                                                            }

                                                            var90 = Math.abs(var90);
                                                            break;
                                                         }
                                                      }

                                                      do {
                                                         int var45 = var92[2 * var44];
                                                         var90 = var43[2 * var44 + 1];
                                                         var102 = var11;
                                                         if (var0 <= 1L) {
                                                            break label455;
                                                         }

                                                         if (var11 != 0) {
                                                            break label454;
                                                         }

                                                         int var46 = var90;
                                                         int var114 = var68;
                                                         if (var11 == 0) {
                                                            var114 = var68 > 0 ? 1 : 0;
                                                         }

                                                         var53[var67] = var114;
                                                         int[] var94;
                                                         if (var11 == 0) {
                                                            var53[var41] = var45 > 0 ? 1 : 0;
                                                            var94 = var53;
                                                            var102 = var42;
                                                            var114 = var46;
                                                            if (var11 == 0) {
                                                               var114 = var46 > 0 ? 1 : 0;
                                                            }
                                                         } else {
                                                            var53[var41] = var45;
                                                            var94 = var53;
                                                            var102 = var42;
                                                            var114 = var46;
                                                            if (var11 == 0) {
                                                               var114 = var46 > 0 ? 1 : 0;
                                                            }
                                                         }

                                                         label1053: {
                                                            var94[var102] = var114;
                                                            var55[var44] = l(var7, var57, var58, var60, var53, var12, var13, var14);
                                                            byte var47 = ((P(var20, var52, var41, var45, var9, -1, 0, var12, var13, var14)) ? (byte)1 : (byte)0);
                                                            byte var48 = ((P(var20, var52, var42, var46, var9, -1, 0, var12, var13, var14)) ? (byte)1 : (byte)0);
                                                            byte var49 = ((P(var20, var52, var41, var45, var9, var42, var46, var12, var13, var14)) ? (byte)1 : (byte)0);
                                                            var114 = var47;
                                                            byte var10003;
                                                            if (var11 == 0) {
                                                               if (var47 != 0) {
                                                                  var114 = var48;
                                                                  var10003 = var11;
                                                                  if (var0 > 1L) {
                                                                     if (var11 == 0) {
                                                                        if (var48 != 0) {
                                                                           var54[var44] = 3;
                                                                           var56[var44] = var53[var41] | var53[var42] << 1;
                                                                           var44++;
                                                                           if (var11 == 0) {
                                                                              continue label454;
                                                                           }
                                                                           break label1053;
                                                                        }

                                                                        var114 = var47;
                                                                        var10003 = var11;
                                                                     } else {
                                                                        var10003 = var11;
                                                                     }
                                                                  }
                                                               } else {
                                                                  var114 = var47;
                                                                  var10003 = var11;
                                                               }
                                                            } else {
                                                               var10003 = var11;
                                                            }

                                                            if (var10003 == 0) {
                                                               var114 = var114 != 0 ? 1 : 0;
                                                            }

                                                            var10003 = var48;
                                                            if (var11 == 0) {
                                                               var10003 = (byte)(var48 != 0 ? 1 : 0);
                                                            }

                                                            var114 += var10003;
                                                            var10003 = var49;
                                                            if (var11 == 0) {
                                                               var10003 = (byte)(var49 != 0 ? 1 : 0);
                                                            }

                                                            var54[var44] = var114 + var10003;
                                                            var56[var44] = var53[var41] | var53[var42] << 1;
                                                            var44++;
                                                            if (var11 == 0) {
                                                               continue label454;
                                                            }
                                                         }

                                                         var92 = var54;
                                                      } while (var0 <= 0L);

                                                      var90 = var54[0];
                                                      if (var0 > 1L) {
                                                         if (var11 != 0) {
                                                            break label456;
                                                         }

                                                         var90 -= var54[2];
                                                      }

                                                      var90 = Math.abs(var90);
                                                      break;
                                                   }

                                                   var102 = Math.abs(var54[1] - var54[3]);
                                                }

                                                var90 = var90 > var102 ? 1 : 0;
                                             }

                                             int var71;
                                             label396: {
                                                label1055: {
                                                   var44 = var90;
                                                   int var70 = var19[var67][var65];
                                                   var71 = var66
                                                      | (var70 & a(12179, 8110390074630864764L ^ var0)) << 3
                                                      | var70 >>> a(27355, 6374129907515537958L ^ var0) << a(25418, 492161158308148143L ^ var0);
                                                   var90 = var51;
                                                   var102 = 5;
                                                   if (var0 > 1L) {
                                                      var90 = var51 * 5;
                                                      if (var11 != 0) {
                                                         break label396;
                                                      }

                                                      var90 += 5;
                                                      if (var0 < 1L) {
                                                         break label1055;
                                                      }

                                                      var102 = var50.length;
                                                   }

                                                   if (var90 > var102) {
                                                      var50 = Arrays.copyOf(var50, var50.length * 2);
                                                   }

                                                   var90 = var51;
                                                }

                                                var90 *= 5;
                                             }

                                             int var73 = var90;
                                             int var74 = 0;

                                             label385: {
                                                while (true) {
                                                   if (var74 < 4) {
                                                      int var75 = var74 + var44 & 3;
                                                      var71 |= var54[var75] << a(6328, 384302113365903449L ^ var0) + 2 * var74;
                                                      if (var0 < 0L) {
                                                         break label385;
                                                      }

                                                      var71 |= var56[var75] << a(17184, 1399996852736955338L ^ var0) + 2 * var74;
                                                      var98 = var50;
                                                      var102 = var73 + 1 + var74;
                                                      if (var11 != 0) {
                                                         break;
                                                      }

                                                      var50[var102] = var55[var75];
                                                      var74++;
                                                      if (var11 == 0) {
                                                         continue;
                                                      }
                                                   }

                                                   if (var0 < 1L) {
                                                      break label385;
                                                   }

                                                   var98 = var50;
                                                   var102 = var73;
                                                   break;
                                                }

                                                var98[var102] = var71;
                                             }

                                             var51++;
                                          }

                                          var66++;
                                       }

                                       var90 = var11;
                                    }

                                    if (var90 != 0) {
                                       break;
                                    }
                                 }

                                 var60++;
                                 if (var0 < 1L) {
                                    break label538;
                                 }

                                 if (var11 == 0) {
                                    continue label542;
                                 }
                              }

                              if (var0 > 0L) {
                                 break label538;
                              }

                              var88 = var11;
                              if (var0 <= 0L) {
                                 break label542;
                              }

                              if (var11 != 0) {
                                 break label539;
                              }
                           }
                        }

                        var58++;
                     }

                     var88 = var11;
                     break;
                  }

                  if (var88 == 0) {
                     continue label549;
                  }

                  if (var0 >= 0L) {
                     var57++;
                  }
                  break;
               }

               var87 = var11;
            }

            if (var87 != 0) {
               return new Skins3dISO885912.Inner_o(var3, var4, Arrays.copyOf(var50, var51 * 5), var51);
            }
            break;
         }
      }

      return new Skins3dISO885912.Inner_o(var3, var4, Arrays.copyOf(var50, var51 * 5), var51);
   }

   private static byte u(byte[] var0, int[] var1, int var2, int var3, long var4, int var6) {
      boolean var7 = false;
      int var10000 = var1[0];
      int var10001 = 0;
      if (var4 >= 1L) {
         if (false) {
            return (byte)var10000;
         }

         var10001 = -1;
      }

      if (var4 > 1L) {
         if (var10000 < var10001) {
            return 0;
         }

         var10000 = var1[0];
         var10001 = 0;
      }

      if (var4 > 0L) {
         if (var10001 != 0) {
            return (byte)var10000;
         }

         var10001 = var2;
      }

      if (var4 >= 1L) {
         if (var10000 > var10001) {
            return 0;
         }

         var10000 = var1[1];
         var10001 = 0;
      }

      if (var4 >= 0L) {
         if (var10001 != 0) {
            return (byte)var10000;
         }

         var10001 = -1;
      }

      if (var4 > 0L) {
         if (var10000 < var10001) {
            return 0;
         }

         var10000 = var1[1];
         var10001 = 0;
      }

      if (var4 > 1L) {
         if (var10001 != 0) {
            return (byte)var10000;
         }

         var10001 = var3;
      }

      if (var4 >= 1L) {
         if (var10000 > var10001) {
            return 0;
         }

         var10000 = var1[2];
         var10001 = 0;
      }

      if (var4 > 0L) {
         if (var10001 != 0) {
            return (byte)var10000;
         }

         var10001 = -1;
      }

      if (var4 > 1L) {
         if (var10000 < var10001) {
            return 0;
         }

         var10000 = var1[2];
         var10001 = 0;
      }

      if (var4 >= 1L) {
         if (var10001 != 0) {
            return (byte)var10000;
         }

         var10001 = var6;
      }

      return var10000 <= var10001 ? var0[var1[0] + 1 + (var2 + 2) * (var1[1] + 1 + (var3 + 2) * (var1[2] + 1))] : 0;
   }

   private static boolean P(byte[] var0, int[] var1, int var2, int var3, long var4, int var6, int var7, int var8, int var9, int var10) {
      long var11 = var4 ^ 36659761896114L;
      int var14 = var1[0];
      int var15 = var1[1];
      int var16 = var1[2];
      int[] var17 = new int[]{var14, var15, var16};
      var17[var2] += var3;
      boolean var13 = false;
      int var10000 = var6;
      if (!var13) {
         if (var6 >= 0) {
            var17[var6] += var7;
         }

         var10000 = u(var0, var17, var8, var9, var11, var10);
      }

      if (!var13) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      return var10000 != 0;
   }

   private static int l(long var0, int var2, int var3, int var4, int[] var5, int var6, int var7, int var8) {
      int var10 = 0;
      int[] var11 = new int[]{var2, var3, var4};
      int[] var12 = new int[]{var6, var7, var8};
      byte var9 = 0;
      int var13 = 0;

      int var10000;
      while (true) {
         if (var13 < 3) {
            int var14 = var11[var13];
            int var15 = var12[var13];
            var10000 = var5[var13];
            if (var9 != 0) {
               break;
            }

            int var18;
            label80: {
               int var17;
               label90: {
                  int var16 = var10000;
                  var10000 = var14;
                  int var10001 = var9;
                  if (var0 > 1L) {
                     if (var9 == 0) {
                        if (var14 < 0) {
                           var17 = 0;
                           var10000 = var16;
                           if (var9 == 0) {
                              var10000 = var16 == 0 ? 1 : 0;
                           }

                           var18 = var10000;
                           if (var0 <= 1L) {
                              break label80;
                           }

                           if (var9 == 0) {
                              break label90;
                           }
                        }

                        var10000 = var14;
                     }

                     var10001 = var9;
                  }

                  label98: {
                     if (var0 > 1L) {
                        if (var10001 != 0) {
                           break label98;
                        }

                        var10001 = var15;
                     }

                     if (var0 > 1L) {
                        if (var10000 >= var10001) {
                           label59: {
                              var17 = var15;
                              var10000 = var16;
                              byte var22 = var9;
                              if (var0 >= 0L) {
                                 if (var9 != 0) {
                                    break label59;
                                 }

                                 var22 = 1;
                              }

                              var10000 = var16 == var22 ? 2 : 0;
                           }

                           var18 = var10000;
                           if (var0 <= 1L) {
                              break label80;
                           }

                           if (var9 == 0) {
                              break label90;
                           }
                        }

                        var10000 = var14;
                        var10001 = var16;
                     }

                     var10000 += var10001;
                  }

                  var17 = var10000;
                  var18 = 0;
               }

               var10 |= var17 << a(1356, 1126981144801019400L ^ var0) * var13;
            }

            var10 |= var18 << a(29342, 8595180885036069329L ^ var0) + 2 * var13;
            var13++;
            if (var9 == 0) {
               continue;
            }
         }

         var10000 = var10;
         break;
      }

      return var10000;
   }
   static {
      String[] var13 = new String[9];
      int var11 = 0;
      String var10 = "BþÁ9\u008b\u0017%ÜmOIi&\u0015\u0015¾s\u001f9!\u007f¨\u0094Öî'\u0082èìÙ\u0094¹â*WäÝ+¥P\u00adô©¥öW#¸u\u001bÝø\f\u0019\u008di\u0091\\t²Ð/Î\u0087¶W% \u0017ß6{Fÿð \f\u0007\u0089\u001d¿\u0096r¹]K\u001eøÑ\u0096s\u009ej\u008a\u0093E=N\u008dÛA:Å\u0015¡\u000bkO\u0095\u0014a{¥\u0089\u0007\u0001´\u001e_\u0017\u000fbît\b\u0092O\u0099Ó\u008b,=h\"nKº\u0013\u0098>\u0004]û\u0015ë\u0099\t`ÒÉÓ¾ÄË¥³\u009e\u008f.q\u0083ýË\u009d×.Ø\u009b!\u0096Æ\u0087\u0091\u0017s\u0017·Ä\u007f~\\ÿßÁ2ì¢\u001d[\u009b·r\u008b2rÉÒ\u0004,";
      int var12 = "BþÁ9\u008b\u0017%ÜmOIi&\u0015\u0015¾s\u001f9!\u007f¨\u0094Öî'\u0082èìÙ\u0094¹â*WäÝ+¥P\u00adô©¥öW#¸u\u001bÝø\f\u0019\u008di\u0091\\t²Ð/Î\u0087¶W% \u0017ß6{Fÿð \f\u0007\u0089\u001d¿\u0096r¹]K\u001eøÑ\u0096s\u009ej\u008a\u0093E=N\u008dÛA:Å\u0015¡\u000bkO\u0095\u0014a{¥\u0089\u0007\u0001´\u001e_\u0017\u000fbît\b\u0092O\u0099Ó\u008b,=h\"nKº\u0013\u0098>\u0004]û\u0015ë\u0099\t`ÒÉÓ¾ÄË¥³\u009e\u008f.q\u0083ýË\u009d×.Ø\u009b!\u0096Æ\u0087\u0091\u0017s\u0017·Ä\u007f~\\ÿßÁ2ì¢\u001d[\u009b·r\u008b2rÉÒ\u0004,"
         .length();
      char var9 = 19;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 116;
                     case 1 -> 120;
                     case 2 -> 17;
                     case 3 -> 43;
                     case 4 -> 69;
                     case 5 -> 113;
                     default -> 121;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[9];
                     long var0 = 8924067716511L;
                     long[] var6 = new long[19];
                     int var3 = 0;
                     String var4 = "f\u008a\u0014 U\u009b\u00126º\u001a¦\u0015MvG\u0097;\u001a`b[f?\u009b\u0091ÇÓ\f¢\u0013\u0092DÜ=ËwñÜ\u001dÈwl¨×«\u0016®\\*;«J\u0099\u001fâµÙqØ#QRÓ\u0005©°þ~Bls~\u008e\u009c1 97\u009b?\u0093?\n!òa\u0016æ}ÝçãX\u0014\u0080á\"Þ\u0007\u008anÄ\u0088\u008e\u0098÷¸ò\u0005¿\u0015|EêÙÛÍ7\u008c\u00971\u0003\u0090ì`·\u0091a\\\u0093\u0014±\u001e÷úø";
                     int var5 = "f\u008a\u0014 U\u009b\u00126º\u001a¦\u0015MvG\u0097;\u001a`b[f?\u009b\u0091ÇÓ\f¢\u0013\u0092DÜ=ËwñÜ\u001dÈwl¨×«\u0016®\\*;«J\u0099\u001fâµÙqØ#QRÓ\u0005©°þ~Bls~\u008e\u009c1 97\u009b?\u0093?\n!òa\u0016æ}ÝçãX\u0014\u0080á\"Þ\u0007\u008anÄ\u0088\u008e\u0098÷¸ò\u0005¿\u0015|EêÙÛÍ7\u008c\u00971\u0003\u0090ì`·\u0091a\\\u0093\u0014±\u001e÷úø"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Integer[19];
                                    D = a(22457, var0 ^ 2893734706605868941L);
                                    j = a(2821, var0 ^ 692968754848963385L);
                                    S = a(417, var0 ^ 7960615644447609243L);
                                    Z = a(631, var0 ^ 6267842027712647745L);
                                    o = a(3626, var0 ^ 5346534822168501774L);
                                    K = a(4317, var0 ^ 7377676337560191203L);
                                    A = a(631, var0 ^ 6267842027712647745L);
                                    c = a(15983, var0 ^ 6476394468547669599L);
                                    I = new float[]{1.0F, 0.5F, 0.5F, 0.5F, 0.5F, 0.5F};
                                    H = new float[]{1.0F, 0.8F, 0.68F, 0.6F};
                                    C = new int[][]{{-1, 0, 0}, {1, 0, 0}, {0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}};
                                    r = new int[][]{
                                       {-4, -8, -4, 8, 8, 8, 32, 0},
                                       {-4, 0, -2, 8, 12, 4, 16, 32},
                                       {-3, -2, -2, 4, 12, 4, 40, 32},
                                       {-1, -2, -2, 4, 12, 4, 48, 48},
                                       {-2, 0, -2, 4, 12, 4, 0, 32},
                                       {-2, 0, -2, 4, 12, 4, 0, 48}
                                    };
                                    u = new int[][]{r[0], r[1], {-2, -2, -2, 3, 12, 4, 40, 32}, {-1, -2, -2, 3, 12, 4, 48, 48}, r[4], r[5]};
                                    p = new int[][]{{0, 0}, {16, 16}, {40, 16}, {32, 48}, {0, 16}, {16, 48}};
                                    U = new float[][]{
                                       {0.0F, 0.0F, 0.0F},
                                       {0.0F, 0.0F, 0.0F},
                                       {-5.0F, 2.0F, 0.0F},
                                       {5.0F, 2.0F, 0.0F},
                                       {-1.9F, 12.0F, 0.0F},
                                       {1.9F, 12.0F, 0.0F}
                                    };
                                    q = new int[]{-1, -1, 1, -1, 1, 1, -1, 1};
                                    h = new int[]{-1, -1, -1, 1, 1, 1, 1, -1};
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "¬\u0093\u0015°ö\u009c\u001e\n&É\u009c¦\u0091ª\u008cª";
                                 var5 = "¬\u0093\u0015°ö\u009c\u001e\n&É\u009c¦\u0091ª\u008cª".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "Ág±\n\u0085qä\u0010UÖNZÆs\u000erú\u008d¼LÔ\u009e·f8|+Ö\u0081\u0014u^\u0080M\u0098ølqY\u0091D\u0095{xÜßA\u0016gª";
                  var12 = "Ág±\n\u0085qä\u0010UÖNZÆs\u000erú\u008d¼LÔ\u009e·f8|+Ö\u0081\u0014u^\u0080M\u0098ølqY\u0091D\u0095{xÜßA\u0016gª".length();
                  var9 = 29;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -6809) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 48;
            case 1 -> 7;
            case 2 -> 168;
            case 3 -> 45;
            case 4 -> 119;
            case 5 -> 128;
            case 6 -> 229;
            case 7 -> 145;
            case 8 -> 127;
            case 9 -> 153;
            case 10 -> 150;
            case 11 -> 65;
            case 12 -> 181;
            case 13 -> 209;
            case 14 -> 240;
            case 15 -> 146;
            case 16 -> 138;
            case 17 -> 13;
            case 18 -> 71;
            case 19 -> 9;
            case 20 -> 161;
            case 21 -> 59;
            case 22 -> 236;
            case 23 -> 230;
            case 24 -> 115;
            case 25 -> 198;
            case 26 -> 139;
            case 27 -> 19;
            case 28 -> 25;
            case 29 -> 165;
            case 30 -> 182;
            case 31 -> 130;
            case 32 -> 58;
            case 33 -> 222;
            case 34 -> 238;
            case 35 -> 28;
            case 36 -> 118;
            case 37 -> 235;
            case 38 -> 149;
            case 39 -> 51;
            case 40 -> 96;
            case 41 -> 72;
            case 42 -> 83;
            case 43 -> 187;
            case 44 -> 249;
            case 45 -> 162;
            case 46 -> 80;
            case 47 -> 101;
            case 48 -> 217;
            case 49 -> 110;
            case 50 -> 97;
            case 51 -> 4;
            case 52 -> 172;
            case 53 -> 232;
            case 54 -> 218;
            case 55 -> 253;
            case 56 -> 173;
            case 57 -> 194;
            case 58 -> 126;
            case 59 -> 73;
            case 60 -> 220;
            case 61 -> 183;
            case 62 -> 44;
            case 63 -> 159;
            case 64 -> 18;
            case 65 -> 87;
            case 66 -> 63;
            case 67 -> 79;
            case 68 -> 90;
            case 69 -> 93;
            case 70 -> 68;
            case 71 -> 30;
            case 72 -> 37;
            case 73 -> 247;
            case 74 -> 241;
            case 75 -> 148;
            case 76 -> 105;
            case 77 -> 195;
            case 78 -> 53;
            case 79 -> 190;
            case 80 -> 166;
            case 81 -> 94;
            case 82 -> 188;
            case 83 -> 121;
            case 84 -> 176;
            case 85 -> 141;
            case 86 -> 107;
            case 87 -> 64;
            case 88 -> 16;
            case 89 -> 14;
            case 90 -> 185;
            case 91 -> 36;
            case 92 -> 213;
            case 93 -> 42;
            case 94 -> 125;
            case 95 -> 193;
            case 96 -> 88;
            case 97 -> 33;
            case 98 -> 50;
            case 99 -> 74;
            case 100 -> 102;
            case 101 -> 23;
            case 102 -> 75;
            case 103 -> 132;
            case 104 -> 35;
            case 105 -> 84;
            case 106 -> 11;
            case 107 -> 24;
            case 108 -> 234;
            case 109 -> 15;
            case 110 -> 137;
            case 111 -> 40;
            case 112 -> 239;
            case 113 -> 20;
            case 114 -> 56;
            case 115 -> 113;
            case 116 -> 120;
            case 117 -> 224;
            case 118 -> 27;
            case 119 -> 250;
            case 120 -> 103;
            case 121 -> 69;
            case 122 -> 78;
            case 123 -> 144;
            case 124 -> 177;
            case 125 -> 70;
            case 126 -> 124;
            case 127 -> 233;
            case 128 -> 2;
            case 129 -> 133;
            case 130 -> 206;
            case 131 -> 5;
            case 132 -> 203;
            case 133 -> 212;
            case 134 -> 184;
            case 135 -> 189;
            case 136 -> 154;
            case 137 -> 1;
            case 138 -> 196;
            case 139 -> 61;
            case 140 -> 34;
            case 141 -> 158;
            case 142 -> 43;
            case 143 -> 175;
            case 144 -> 114;
            case 145 -> 122;
            case 146 -> 89;
            case 147 -> 221;
            case 148 -> 225;
            case 149 -> 208;
            case 150 -> 192;
            case 151 -> 85;
            case 152 -> 223;
            case 153 -> 66;
            case 154 -> 151;
            case 155 -> 157;
            case 156 -> 160;
            case 157 -> 147;
            case 158 -> 10;
            case 159 -> 180;
            case 160 -> 163;
            case 161 -> 26;
            case 162 -> 55;
            case 163 -> 41;
            case 164 -> 131;
            case 165 -> 82;
            case 166 -> 91;
            case 167 -> 199;
            case 168 -> 46;
            case 169 -> 205;
            case 170 -> 29;
            case 171 -> 248;
            case 172 -> 77;
            case 173 -> 135;
            case 174 -> 39;
            case 175 -> 164;
            case 176 -> 211;
            case 177 -> 67;
            case 178 -> 0;
            case 179 -> 143;
            case 180 -> 99;
            case 181 -> 76;
            case 182 -> 111;
            case 183 -> 167;
            case 184 -> 38;
            case 185 -> 245;
            case 186 -> 201;
            case 187 -> 32;
            case 188 -> 243;
            case 189 -> 202;
            case 190 -> 8;
            case 191 -> 31;
            case 192 -> 156;
            case 193 -> 191;
            case 194 -> 197;
            case 195 -> 62;
            case 196 -> 3;
            case 197 -> 54;
            case 198 -> 152;
            case 199 -> 109;
            case 200 -> 210;
            case 201 -> 6;
            case 202 -> 108;
            case 203 -> 246;
            case 204 -> 17;
            case 205 -> 254;
            case 206 -> 21;
            case 207 -> 86;
            case 208 -> 49;
            case 209 -> 123;
            case 210 -> 251;
            case 211 -> 231;
            case 212 -> 155;
            case 213 -> 100;
            case 214 -> 169;
            case 215 -> 81;
            case 216 -> 186;
            case 217 -> 200;
            case 218 -> 116;
            case 219 -> 92;
            case 220 -> 47;
            case 221 -> 95;
            case 222 -> 142;
            case 223 -> 112;
            case 224 -> 227;
            case 225 -> 228;
            case 226 -> 98;
            case 227 -> 57;
            case 228 -> 52;
            case 229 -> 117;
            case 230 -> 237;
            case 231 -> 179;
            case 232 -> 134;
            case 233 -> 242;
            case 234 -> 219;
            case 235 -> 244;
            case 236 -> 215;
            case 237 -> 140;
            case 238 -> 12;
            case 239 -> 216;
            case 240 -> 178;
            case 241 -> 174;
            case 242 -> 214;
            case 243 -> 60;
            case 244 -> 170;
            case 245 -> 136;
            case 246 -> 252;
            case 247 -> 106;
            case 248 -> 171;
            case 249 -> 204;
            case 250 -> 22;
            case 251 -> 255;
            case 252 -> 226;
            case 253 -> 129;
            case 254 -> 104;
            default -> 207;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19882;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   public static final class Inner_o {
      public final int d;
      public final int[] F;
      public final int[] V;
      public final int p;
      public final float h;
      public final float r;
      public final float t;
      public static int R;

      Inner_o(int var1, int[] var2, int[] var3, int var4) {
         this(var1, var2, var3, var4, 1.0F);
      }

      Inner_o(int var1, int[] var2, int[] var3, int var4, float var5) {
         this.d = var1;
         this.F = var2;
         this.V = var3;
         this.p = var4;
         this.h = var5;
         float var6 = Float.NEGATIVE_INFINITY;
         float var7 = Float.POSITIVE_INFINITY;

         for (int var8 = 0; var8 < var4; var8++) {
            for (int var9 = 1; var9 <= 4; var9++) {
               float var10 = (float)var2[1] + (float)(var3[var8 * 5 + var9] >>> 8 & 0xFF) * var5;
               var6 = Math.max(var6, var10);
               var7 = Math.min(var7, var10);
            }
         }

         this.r = var4 == 0 ? (float)(var2[1] + var2[4]) : var6;
         boolean var11 = var1 == 4 || var1 == 5;
         this.t = var11 && var5 < 1.0F && var4 > 0 ? (Math.max(0.0F, var7) + var6) / 2.0F : Float.NaN;
      }

      public int normal(int var1) {
         return this.V[var1 * 5] & 7;
      }

      public int texelU(int var1) {
         return this.V[var1 * 5] >>> 3 & 63;
      }

      public int texelV(int var1) {
         return this.V[var1 * 5] >>> 9 & 63;
      }

      public int shade(int var1, int var2) {
         return this.V[var1 * 5] >>> 15 + 2 * var2 & 3;
      }

      public int uvCorner(int var1, int var2) {
         return this.V[var1 * 5] >>> 23 + 2 * var2 & 3;
      }

      public float coordinate(int var1, int var2, int var3, float var4) {
         int var5 = this.V[var1 * 5 + 1 + var2];
         int var6 = var5 >>> 8 * var3 & 0xFF;
         int var7 = var5 >>> 24 + 2 * var3 & 3;
         return (float)this.F[var3] + (float)var6 * this.h + (var7 == 1 ? -var4 : (var7 == 2 ? var4 : 0.0F));
      }
   }

   public static final class Inner_r {
      public final Skins3dISO885912.Inner_o[] R;
      public final boolean u;
      public final boolean C;
      public final float[][] y;
      public final boolean n;

      Inner_r(Skins3dISO885912.Inner_o[] var1, boolean var2) {
         this(var1, var2, false);
      }

      Inner_r(Skins3dISO885912.Inner_o[] var1, boolean var2, boolean var3) {
         this(var1, var2, var3, dev.purxiy.features.skins3d.Skins3dISO885912.U);
      }

      Inner_r(Skins3dISO885912.Inner_o[] var1, boolean var2, boolean var3, float[][] var4) {
         this.R = var1;
         this.u = var2;
         this.C = var3;
         this.y = var4;
         this.n = var3 && Arrays.equals(var4[0], var4[1]);
      }

      public int quads() {
         int var1 = 0;

         for (Skins3dISO885912.Inner_o var5 : this.R) {
            var1 += var5.p;
         }

         return var1;
      }
   }
}
