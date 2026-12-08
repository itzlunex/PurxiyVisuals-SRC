package dev.purxiy.features.mist;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Comparator;
import net.minecraft.class_1944;
import net.minecraft.class_2804;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import javax.annotation.Nullable;

final class MistISO88591 {
   static final int n;
   static final int h;
   static final int T;
   static final int v;
   static final int u;
   static final int t;
   static final int L;
   private static final int x;
   private static final int y;
   private static final int q;
   private static final int K;
   private static final float w = 720.0F;
   final byte[] j = new byte[139392];
   private final long[] C = new long[256];
   private final long[] r = new long[256];
   private static final long s;
   private int b;
   private int O;
   private int d;
   private int G;
   private boolean Z = true;
   private int m;
   private float p;
   @Nullable
   private Object V;
   private static final int[] U;
   private static final long[] a;
   private static final Integer[] c;
   private static final long[] e;
   private static final Long[] f;

   MistISO88591() {
      Arrays.fill(this.C, Long.MIN_VALUE);
   }

   void forget() {
      this.V = null;
      Arrays.fill(this.C, Long.MIN_VALUE);
      Arrays.fill(this.j, (byte)0);
      this.G = 0;
      this.Z = true;
   }

   boolean takeChanged() {
      boolean var1 = this.Z;
      this.Z = false;
      return var1;
   }

   boolean any() {
      return this.G > 0;
   }

   int cellX() {
      return this.b * 8;
   }

   int cellY() {
      return this.O * 8;
   }

   int cellZ() {
      return this.d * 8;
   }

   void update(class_638 var1, double var2, double var4, double var6, float var8) {
      this.update(var1, var1.method_22336().method_15562(class_1944.field_9282), var2, var4, var6, var8);
   }

   void update(Object var1, class_3562 var2, double var3, double var5, double var7) {
      this.update(var1, var2, var3, var5, var7, 0.016666668F);
   }

   void update(Object var1, class_3562 var2, double var3, double var5, double var7, float var9) {
      long var10 = 12519861868494L;
      long var12 = var10 ^ 102401874751968L;
      if (var1 != this.V) {
         this.forget();
         this.V = var1;
      }

      this.b = origin(var3, 8);
      this.O = origin(var5, 4);
      this.d = origin(var7, 8);
      int var22 = 0;

      for (int var23 = 0; var23 < U.length && var22 < 24; var23++) {
         int var24 = this.b + (U[var23] & 0xFF);
         int var25 = this.O + (U[var23] >> 8 & 0xFF);
         int var26 = this.d + (U[var23] >> 16);
         int var27 = slot(var24, var25, var26);
         long var28 = class_4076.method_18685(var24, var25, var26);
         if (this.C[var27] != var28) {
            this.I(var12, var2, var24, var25, var26, var27, var28, true);
            var22++;
         }
      }

      for (this.p = Math.min(this.p + var9 * 720.0F, 48.0F); this.p >= 1.0F; this.p--) {
         this.m = (this.m + 1) % U.length;
         int var30 = this.b + (U[this.m] & 0xFF);
         int var31 = this.O + (U[this.m] >> 8 & 0xFF);
         int var32 = this.d + (U[this.m] >> 16);
         int var33 = slot(var30, var31, var32);
         long var34 = class_4076.method_18685(var30, var31, var32);
         boolean var14 = this.C[var33] != var34;
         this.I(var12, var2, var30, var31, var32, var33, var34, var14);
      }
   }
   private void I(long var1, class_3562 var3, int var4, int var5, int var6, int var7, long var8, boolean var10) {
      int var39 = 0;
      long var40 = 0L;
      long var41 = 0L;
      long var44 = 0L;
      MistISO88591 var45 = null;
      long[] var46 = null;
      byte var57 = 0;
      byte var58 = 0;
      int var11;
      int var12;
      int var13;
      byte var16;
      long var18;
      int var20;
      byte[] var21;
      label287: {
         long var10001 = var1 ^ 83116563906133L;
         var11 = (int)((var1 ^ 83116563906133L) >>> 48);
         var12 = (int)((var1 ^ 83116563906133L) << 16 >>> 32);
         var13 = (int)(var10001 << 48 >>> 48);
         long var14 = var1 ^ 45681062300199L;
         class_2804 var17 = var3.method_15544(class_4076.method_18676(var4, var5, var6));
         var20 = -1;
         var21 = null;
         var16 = 0;
         class_2804 var10000 = var17;
         if (var16 == 0) {
            if (var17 == null) {
               var18 = 0L;
               var20 = 0;
               if (var16 == 0) {
                  break label287;
               }
            }

            var10000 = var17;
         }

         if (var16 == 0) {
            label275: {
               label274: {
                  label288: {
                     int var38 = ((var10000.method_51380()) ? 1 : 0);
                     if (var1 >= 0L) {
                        if (var38 == 0) {
                           break label275;
                        }

                        var39 = var17.method_12139(0, 0, 0);
                        if (var1 < 1L) {
                           break label288;
                        }

                        var20 = var39;
                        var38 = var20;
                     }

                     if (var38 == 0) {
                        var40 = 0L;
                        break label274;
                     }

                     var39 = 24372;
                  }

                  var40 = b(var39, 5096220603479770199L ^ var1) * (long)(var20 + 1);
               }

               var18 = var40;
               if (var16 == 0) {
                  break label287;
               }
            }

            var10000 = var17;
         }

         var21 = var10000.method_12137();
         var18 = o(var21, var14);
      }

      int var42;
      label259: {
         label290: {
            label291: {
               var41 = this.C[var7];
               short var63 = var16;
               if (var1 >= 1L) {
                  if (var16 != 0) {
                     break label291;
                  }

                  var63 = 1922;
               }

               if (var41 == b(var63, 2242130702856494304L ^ var1)) {
                  break label290;
               }

               var41 = this.r[var7];
            }

            long var100;
            var42 = (var100 = var41 - 0L) == 0L ? 0 : (var100 < 0L ? -1 : 1);
            if (var16 != 0) {
               break label259;
            }

            if (var42 != 0) {
               var42 = 1;
               break label259;
            }
         }

         var42 = 0;
      }

      int var22;
      long var64;
      label244: {
         label292: {
            var22 = var42;
            byte var43 = var16;
            if (var1 >= 0L) {
               if (var16 != 0) {
                  break label292;
               }

               var43 = ((var10) ? (byte)1 : (byte)0);
            }

            label237: {
               label236: {
                  if (var43 == 0) {
                     var44 = this.C[var7];
                     var64 = var8;
                     if (var16 != 0) {
                        break label244;
                     }

                     if (var44 == var8) {
                        var45 = this;
                        if (var16 != 0) {
                           break label237;
                        }

                        var46 = this.r;
                        if (var1 <= 1L) {
                           break label236;
                        }

                        if (this.r[var7] == var18) {
                           return;
                        }
                     }
                  }

                  var46 = this.C;
               }

               var46[var7] = var8;
               var45 = this;
            }

            var45.r[var7] = var18;
         }

         var44 = var18;
         var64 = 0L;
      }

      long var101;
      var42 = (var101 = var44 - var64) == 0L ? 0 : (var101 < 0L ? -1 : 1);
      if (var16 == 0) {
         var42 = var42 != 0 ? 1 : 0;
      }

      int var23 = var42;
      int var10002 = var23;
      if (var16 == 0) {
         var10002 = var23 != 0 ? 1 : 0;
      }

      int var10003 = var22;
      if (var16 == 0) {
         var10003 = var22 != 0 ? 1 : 0;
      }

      this.G += var10002 - var10003;
      var42 = var23;
      label219:
      if (var16 == 0) {
         if (var23 == 0) {
            var42 = var22;
            if (var16 != 0) {
               break label219;
            }

            if (var22 == 0) {
               return;
            }
         }

         var42 = 0;
      }

      int var24 = var42;

      while (true) {
         short var65 = 19677;
         long var83 = 6343770715904606786L ^ var1;
         if (var24 < 8) {
            var42 = var16;
            if (var1 >= 0L) {
               if (var16 != 0) {
                  break;
               }

               short var66 = 19677;
               long var84 = 6343770715904606786L ^ var1;
               var42 = var5 * 8 + var24;
               short var67 = 3518;
               long var85 = 3304243480035443491L ^ var1;
               var42 = Math.floorMod(var42, 32);
            }

            int var25 = var42;
            short var68 = 19677;
            long var86 = 6343770715904606786L ^ var1;
            var42 = var25 % 8;
            short var69 = 18803;
            long var87 = 4645866862880065517L ^ var1;
            int var26 = var42 * 66;
            short var70 = 19677;
            long var88 = 6343770715904606786L ^ var1;
            var42 = var25 / 8;
            short var71 = 1253;
            long var89 = 7743560535491660404L ^ var1;
            int var27 = var42 * 66;
            int var28 = 0;

            label206: {
               label205:
               while (true) {
                  var42 = var28;

                  label202:
                  while (true) {
                     short var72 = 19677;
                     long var90 = 6343770715904606786L ^ var1;
                     if (var42 >= 8 && var1 >= 1L) {
                        break;
                     }

                     while (true) {
                        short var73 = 19677;
                        long var91 = 6343770715904606786L ^ var1;
                        var42 = var6 * 8 + var28;
                        if (var1 <= 1L) {
                           break label206;
                        }

                        short var74 = 8610;
                        long var92 = 2724755135083671331L ^ var1;
                        int var29 = Math.floorMod(var42, 64);
                        if (var16 != 0) {
                           break label205;
                        }

                        int var30 = 0;

                        label197:
                        do {
                           label195:
                           while (true) {
                              var42 = var30;
                              short var75 = 19677;
                              long var93 = 6343770715904606786L ^ var1;
                              int var76 = 8;

                              int var31;
                              while (true) {
                                 if (var42 >= var76) {
                                    break label197;
                                 }

                                 short var77 = 19677;
                                 long var94 = 6343770715904606786L ^ var1;
                                 var42 = var4 * 8;
                                 if (var16 != 0) {
                                    continue label202;
                                 }

                                 var42 += var30;
                                 short var78 = 8610;
                                 long var95 = 2724755135083671331L ^ var1;
                                 var31 = Math.floorMod(var42, 64);
                                 if (var1 <= 1L) {
                                    if (var16 != 0) {
                                       break label205;
                                    }

                                    var30 = 0;
                                    continue label195;
                                 }

                                 int var32;
                                 label189: {
                                    int var33;
                                    if (var21 == null) {
                                       short var79 = 19677;
                                       long var96 = 6343770715904606786L ^ var1;
                                       var32 = var20 * 8;
                                       var57 = var16;
                                       if (var1 <= 0L) {
                                          break;
                                       }

                                       if (var16 == 0) {
                                          break label189;
                                       }

                                       var32 = 0;
                                       var33 = 0;
                                    } else {
                                       var32 = 0;
                                       var33 = 0;
                                    }

                                    while (var33 < 2) {
                                       var58 = var16;
                                       if (var1 < 1L) {
                                          continue label197;
                                       }

                                       if (var16 != 0) {
                                          var58 = var16;
                                          continue label197;
                                       }

                                       int var34 = 0;

                                       label301: {
                                          while (var34 < 2) {
                                             var42 = var24;
                                             if (var1 < 0L) {
                                                break label301;
                                             }

                                             var42 = var24 * 2 + var33;
                                             short var80 = 19677;
                                             long var97 = 6343770715904606786L ^ var1;
                                             int var35 = var42 << 8 | var28 * 2 + var34 << 4 | var30 * 2;
                                             if (var16 != 0) {
                                                var42 = var16;
                                                break label301;
                                             }

                                             byte var61 = var21[var35 >> 1];
                                             short var81 = 10168;
                                             long var98 = 1552370289595246884L ^ var1;
                                             int var36 = var61 & 255;
                                             short var99 = 13988;
                                             long var10004 = 6980235092413806631L ^ var1;
                                             var32 += (var36 & 15) + (var36 >> 4);
                                             var34++;
                                             if (var16 != 0) {
                                                break;
                                             }
                                          }

                                          if (var1 >= 1L) {
                                             var33++;
                                          }

                                          var42 = var16;
                                       }

                                       if (var42 != 0) {
                                          break;
                                       }
                                    }
                                 }

                                 short var62 = 10168;
                                 var64 = 1552370289595246884L ^ var1;
                                 var42 = 255;
                                 var76 = var32;
                                 if (var1 > 0L) {
                                    var57 = (byte)Math.min(255, Math.round((float)var32 * 2.125F));
                                    break;
                                 }
                              }

                              byte var37 = var57;
                              this.q(var26, var27, (short)var11, var31, var29, var12, var13, var37);
                              var30++;
                              var58 = var16;
                              break;
                           }
                        } while (var58 == 0);

                        var28++;
                        if (var1 < 0L) {
                           break label202;
                        }

                        if (var16 == 0) {
                           continue label205;
                        }

                        if (var1 >= 1L) {
                           break label202;
                        }
                     }
                  }

                  var24++;
                  break;
               }

               var42 = var16;
            }

            if (var42 == 0) {
               continue;
            }
         }

         if (var1 >= 1L) {
            this.Z = true;
         }
         break;
      }
   }

   private void q(int var1, int var2, short var3, int var4, int var5, int var6, int var7, byte var8) {
      byte[] var12 = null;
      long var9 = (long)var3 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      this.j[(var2 + 1 + var5) * a(1273, 972620485634454584L ^ var9) + var1 + 1 + var4] = var8;
      boolean var11 = false;
      int var10000 = var4;
      if (!var11) {
         if (var4 == 0) {
            this.j[(var2 + 1 + var5) * a(11075, 2741960869380676499L ^ var9) + var1 + 1 + a(16191, 8499919245711986669L ^ var9)] = var8;
         }

         var10000 = var5;
      }

      int var10001;
      int var10002;
      label34: {
         label39: {
            if (!var11) {
               if (var10000 != 0) {
                  return;
               }

               var12 = this.j;
               var10001 = var2 + 1 + a(8610, 2724692909819515254L ^ var9);
               var10002 = a(11075, 2741960869380676499L ^ var9);
               if (var7 < 0) {
                  break label34;
               }

               var10001 = var10001 * var10002 + var1 + 1;
               if (var11) {
                  break label39;
               }

               var12[var10001 + var4] = var8;
               var10000 = var4;
            }

            if (var10000 != 0) {
               return;
            }

            var12 = this.j;
            var10001 = (var2 + 1 + a(8610, 2724692909819515254L ^ var9)) * a(11075, 2741960869380676499L ^ var9)
               + var1
               + 1
               + a(8610, 2724692909819515254L ^ var9);
         }

         var10002 = var8;
      }

      var12[var10001] = (byte)var10002;
   }

   void encode(ByteBuffer var1) {
      var1.put(this.j);
   }

   static int origin(double var0, int var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = class_4076.method_18675(var3);
      return var4 - var2 / 2 + ((var3 & 15) >= 8 ? 1 : 0);
   }

   static int slot(int var0, int var1, int var2) {
      return Math.floorMod(var0, 8) + Math.floorMod(var2, 8) * 8 + Math.floorMod(var1, 4) * 8 * 8;
   }

   private static long o(byte[] var0, long var1) {
      long var4 = b(11339, 2488325788851469580L ^ var1);
      int var6 = 0;
      boolean var3 = false;

      while (true) {
         if (var6 < var0.length) {
            if (var3) {
               break;
            }

            long var7 = 0L;
            int var9 = 0;

            boolean var10000;
            label43: {
               while (true) {
                  short var10001 = 29377;
                  long var10002 = 7195535435659343456L ^ var1;
                  if (var9 < 8) {
                     var10000 = var3;
                     if (var1 <= 1L) {
                        break label43;
                     }

                     if (var3) {
                        break;
                     }

                     var10001 = 19677;
                     var10002 = 6343795412225804389L ^ var1;
                     long var10 = var7 << 8;
                     byte var13 = var0[var6 + var9];
                     short var15 = 24364;
                     long var10003 = 6945718615748762505L ^ var1;
                     var7 = var10 | (long)(var13 & 255);
                     var9++;
                     if (!var3) {
                        continue;
                     }
                  }

                  var4 = (var4 ^ var7) * b(6971, 970479236094970490L ^ var1);
                  if (var1 > 0L) {
                     var6 += 8;
                  }
                  break;
               }

               var10000 = var3;
            }

            if (!var10000) {
               continue;
            }
         }

         if (var1 >= 1L) {
            if (var3) {
               return var4;
            }

            if (var4 == 0L) {
               return 1L;
            }
         }
         break;
      }

      return var4;
   }

   private static int[] N(int var0, long var1) {
      long var3 = (long)var0 << 32 | var1 << 32 >>> 32;
      long var5 = var3 ^ 7867038457601L;
      Integer[] var7 = new Integer[a(17129, 7519569313734937514L ^ var3)];
      int var8 = 0;
      int var9 = 0;

      while (true) {
         if (var9 < 4) {
            if (var0 <= 0) {
               break;
            }

            int var10 = 0;

            label56: {
               while (var10 < a(19677, 6343860684397233560L ^ var3)) {
                  if (var1 <= 1L) {
                     break label56;
                  }

                  int var11 = 0;

                  while (true) {
                     if (var11 < a(19677, 6343860684397233560L ^ var3)) {
                        var7[var8++] = var11 | var9 << a(19677, 6343860684397233560L ^ var3) | var10 << a(1434, 7986064264352238803L ^ var3);
                        if (var0 < 0) {
                           break;
                        }

                        var11++;
                        if (var1 > 1L) {
                           continue;
                        }
                     }

                     var10++;
                     break;
                  }

                  if (var1 <= 1L) {
                     break;
                  }
               }

               var9++;
            }

            if (var1 >= 1L) {
               continue;
            }
         }

         Arrays.sort(var7, Comparator.comparingDouble(var2 -> {
            double var3x = (double)(var2 & a(10168, 1552428911133782527L ^ var5)) - 3.5;
            double var5x = (double)(var2 >> a(19677, 6343861626874632857L ^ var5) & a(10168, 1552428911133782527L ^ var5)) - 1.5;
            double var7x = (double)(var2 >> a(4733, 5142594755173532710L ^ var5)) - 3.5;
            return var3x * var3x + var5x * var5x * 4.0 + var7x * var7x;
         }));
         break;
      }

      int[] var12 = new int[var7.length];
      int var13 = 0;

      int[] var10000;
      while (true) {
         if (var13 < var7.length) {
            var10000 = var12;
            if (var1 <= 0L) {
               break;
            }

            var12[var13] = var7[var13];
            var13++;
            if (var0 >= 0) {
               continue;
            }
         }

         var10000 = var12;
         break;
      }

      return var10000;
   }

   static {
      long var12 = 75981696059204L;
      int var14 = (int)((var12 ^ 106854636103344L) >>> 32);
      long var15 = (var12 ^ 106854636103344L) << 32 >>> 32;
      long[] var10 = new long[24];
      int var7 = 0;
      String var8 = "ò¸<Ør\u009b\u0015ü\u001c}ñh2\u0003+\\Ö!nÃ`\u0002¤F\u0093_×gæ\u0088ªs³î¡$2s©\u0017\u009dStÈ\u0087\u0080+°²\u008a[`r\u000e9\u00ad\u00831\u001b\u0016ïm²ÍP¸\ne\u0095÷òE÷Ü\u0004\u0002Y¹ì\u001a&y¦6î\u0083÷ÉPl*¾\u008cÓJLgH\u001bØ#\u0084\b±\u000f\u0011\u0013\u0001ª\\\"iäaq\u0088\u0097\ffÅ\u001dá¢Ân°ã u\u000f,*]O=\u0087Æ\u0085a\u008cr \u008e\tv¥Ë\u0017\u0096Mð;v\u000eÉ\u009cø¿\u0099B;\täèIÚB}Wøñ\u0001\u0096\u0085\u0006¼";
      int var9 = "ò¸<Ør\u009b\u0015ü\u001c}ñh2\u0003+\\Ö!nÃ`\u0002¤F\u0093_×gæ\u0088ªs³î¡$2s©\u0017\u009dStÈ\u0087\u0080+°²\u008a[`r\u000e9\u00ad\u00831\u001b\u0016ïm²ÍP¸\ne\u0095÷òE÷Ü\u0004\u0002Y¹ì\u001a&y¦6î\u0083÷ÉPl*¾\u008cÓJLgH\u001bØ#\u0084\b±\u000f\u0011\u0013\u0001ª\\\"iäaq\u0088\u0097\ffÅ\u001dá¢Ân°ã u\u000f,*]O=\u0087Æ\u0085a\u008cr \u008e\tv¥Ë\u0017\u0096Mð;v\u000eÉ\u009cø¿\u0099B;\täèIÚB}Wøñ\u0001\u0096\u0085\u0006¼"
         .length();
      int var6 = 0;

      label38:
      while (true) {
         int var10001 = var6;
         var6 += 8;
         byte[] var11 = var8.substring(var10001, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var10;
         var10001 = var7++;
         long var10002 = ((long)var11[0] & 255L) << 56
            | ((long)var11[1] & 255L) << 48
            | ((long)var11[2] & 255L) << 40
            | ((long)var11[3] & 255L) << 32
            | ((long)var11[4] & 255L) << 24
            | ((long)var11[5] & 255L) << 16
            | ((long)var11[6] & 255L) << 8
            | (long)var11[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var53 = var10002 ^ var12;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var53;
                  if (var6 >= var9) {
                     a = var10;
                     c = new Integer[24];
                     short var19 = 28083;
                     h = 32;
                     short var20 = 22561;
                     q = 24;
                     short var21 = 14850;
                     u = 4;
                     short var22 = 5977;
                     L = 264;
                     short var23 = 23943;
                     K = 48;
                     short var24 = 26037;
                     x = 8;
                     short var25 = 1631;
                     t = 528;
                     short var26 = 26037;
                     v = 8;
                     short var27 = 14850;
                     y = 4;
                     short var28 = 7538;
                     T = 66;
                     short var29 = 3070;
                     n = 64;
                     long[] var4 = new long[5];
                     int var1 = 0;
                     String var2 = "\u009f\u001d¶¥'wý\u008aØ\u008e\u0003A¤\u008fÙ(ézé+ê\u0005ud";
                     int var3 = "\u009f\u001d¶¥'wý\u008aØ\u008e\u0003A¤\u008fÙ(ézé+ê\u0005ud".length();
                     int var0 = 0;

                     label28:
                     while (true) {
                        int var44 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var44, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var4;
                        var44 = var1++;
                        var10002 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var53 = var10002 ^ var12;
                           switch (var10003) {
                              case 0:
                                 var10000[var44] = var53;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Long[5];
                                    s = b(13713, var12 ^ 369594306489765786L);
                                    U = N(var14, var15);
                                    break label38;
                                 }
                                 break;
                              default:
                                 var10000[var44] = var53;
                                 if (var0 < var3) {
                                    continue label28;
                                 }

                                 var2 = "\u0085!\u0010\u0010ETO\u009a\rwîiV\u009d`\u0084";
                                 var3 = "\u0085!\u0010\u0010ETO\u009a\rwîiV\u009d`\u0084".length();
                                 var0 = 0;
                           }

                           int var46 = var0;
                           var0 += 8;
                           var5 = var2.substring(var46, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var4;
                           var44 = var1++;
                           var10002 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var53;
                  if (var6 < var9) {
                     continue label38;
                  }

                  var8 = "V·\r¦\u008cýÝ%8cDò}Ú\u0090\u0092";
                  var9 = "V·\r¦\u008cýÝ%8cDò}Ú\u0090\u0092".length();
                  var6 = 0;
            }

            int var32 = var6;
            var6 += 8;
            var11 = var8.substring(var32, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var10;
            var10001 = var7++;
            var10002 = ((long)var11[0] & 255L) << 56
               | ((long)var11[1] & 255L) << 48
               | ((long)var11[2] & 255L) << 40
               | ((long)var11[3] & 255L) << 32
               | ((long)var11[4] & 255L) << 24
               | ((long)var11[5] & 255L) << 16
               | ((long)var11[6] & 255L) << 8
               | (long)var11[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26814;
      if (c[var3] == null) {
         c[var3] = (int)(a[var3] ^ var1);
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 15692) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }
}
