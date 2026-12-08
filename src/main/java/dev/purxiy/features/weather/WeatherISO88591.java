package dev.purxiy.features.weather;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2902;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3612;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_2902.class_2903;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class WeatherISO88591 {
   static int S;
   private static int K;
   private static int e;
   private static int g;
   private static int t;
   private static final float y = 2400.0F;
   private static final float W = 15.0F;
   private static int x;
   private static int r;
   private static int s;
   private static int q;
   private static int v;
   private final long[] Q = new long[4096];
   private final byte[][] X = new byte[4096][];
   private final int[] G = new int[4096];
   private final long[] p = new long[4096];
   private final boolean[] Z = new boolean[4096];
   private final int[] U = new int[4096];
   private int m;
   private final byte[] l = new byte[1024];
   private int[] a = new int[0];
   private int M = -1;
   private int A;
   private float O;
   private float L;
   private int T;
   private int b;
   private int R;
   @Nullable
   private GpuTexture D;
   @Nullable
   private GpuTextureView d;
   @Nullable
   private ByteBuffer j;
   private static String c;
   private static long[] f;
   private static Integer[] h;
   private static long[] i;
   private static Long[] k;

   WeatherISO88591() {
      Arrays.fill(this.Q, Long.MIN_VALUE);
   }

   @Nullable
   GpuTextureView view() {
      return this.d;
   }

   int knownColumns() {
      return this.R;
   }

   void clear() {
      Arrays.fill(this.Q, Long.MIN_VALUE);
      Arrays.fill(this.G, 0);
      Arrays.fill(this.Z, false);
      this.m = 0;
      this.A = 0;
      this.R = 0;
      if (this.D != null) {
         this.D.close();
         this.d.close();
         this.D = null;
         this.d = null;
      }
   }

   void scan(class_638 var1, int var2, int var3, int var4, float var5) {
      long var6 = 110683411465137L;
      long var10001 = var6 ^ 3282012056662L;
      int var8 = (int)((var6 ^ 3282012056662L) >>> 32);
      int var9 = (int)((var6 ^ 3282012056662L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var6 ^ 12137730240249L;
      int var13 = Math.min(var4 + 1, 31);
      if (var13 != this.M) {
         this.k(var13, var11);
      }

      if (Math.abs(var2 - this.T) > 2 || Math.abs(var3 - this.b) > 2) {
         this.A = 0;
      }

      this.T = var2;
      this.b = var3;
      this.L = Math.min(this.L + var5 * 15.0F, 1.0F);
      if (this.L >= 1.0F) {
         this.L = 0.0F;

         for (int var14 = -1; var14 <= 1; var14++) {
            for (int var15 = -1; var15 <= 1; var15++) {
               this.l(var8, (short)var9, var1, var2 + var15, var3 + var14, (short)var10);
            }
         }
      }

      int var17;
      if (this.R < 20736) {
         var17 = 160;
      } else {
         this.O = Math.min(this.O + var5 * 2400.0F, 160.0F);
         var17 = (int)this.O;
         this.O -= (float)var17;
      }

      for (int var18 = 0; var18 < var17 && this.a.length > 0; var18++) {
         int var16 = this.a[this.A];
         this.A = (this.A + 1) % this.a.length;
         this.l(var8, (short)var9, var1, var2 + (short)(var16 >> 16), var3 + (short)var16, (short)var10);
      }
   }

   void upload(GpuDevice var1, CommandEncoder var2) {
      if (this.D == null) {
         this.D = var1.createTexture(() -> c, 13, TextureFormat.RGBA8, 1024, 1024, 1, 1);
         this.d = var1.createTextureView(this.D);
         var2.clearColorTexture(this.D, 0);
         this.j = this.j == null ? MemoryUtil.memAlloc(1024) : this.j;
         this.m = 0;

         for (int var7 = 0; var7 < this.Q.length; var7++) {
            this.Z[var7] = this.Q[var7] != Long.MIN_VALUE;
            if (this.Z[var7]) {
               this.U[this.m++] = var7;
            }
         }
      }

      for (int var10 = 0; var10 < this.m; var10++) {
         int var8 = this.U[var10];
         this.Z[var8] = false;
         ByteBuffer var9 = this.j.clear();
         if (this.Q[var8] != Long.MIN_VALUE && this.X[var8] != null) {
            var9.put(this.X[var8]).flip();
         } else {
            MemoryUtil.memSet(MemoryUtil.memAddress0(var9), 0, 1024L);
         }

         var2.writeToTexture(this.D, var9, class_1012.field_4997, 0, 0, var8 % 64 * 16, var8 / 64 * 16, 16, 16);
      }

      this.m = 0;
   }

   void close() {
      this.clear();
      if (this.j != null) {
         MemoryUtil.memFree(this.j);
         this.j = null;
      }
   }
   private void l(int var1, short var2, class_638 var3, int var4, int var5, short var6) {
      int var41 = 0;
      WeatherISO88591 var43 = null;
      int var47 = 0;
      int var49 = 0;
      int var50 = 0;
      byte var51 = 0;
      byte var52 = 0;
      long var7;
      long var9;
      byte var16;
      int var17;
      long var18;
      label364: {
         var7 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48;
         var9 = var7 ^ 31226017373802L;
         long var11 = (var7 ^ 97522351754283L) >>> 8;
         int var13 = (int)((var7 ^ 97522351754283L) << 56 >>> 56);
         long var14 = var7 ^ 47968324958880L;
         var17 = (var4 & a(21603, 2007673287992728479L ^ var7)) + (var5 & a(326, 4187476912442707625L ^ var7)) * a(6961, 8128719201298191581L ^ var7);
         var18 = (long)var4 << a(22329, 5880242365001717962L ^ var7) | (long)var5 & b(20962, 3671985650431290853L ^ var7);
         class_2818 var20 = var3.method_2935().method_2857(var4, var5, class_2806.field_12803, false);
         var16 = 0;
         class_2818 var10000 = var20;
         if (var16 == 0) {
            if (var20 == null) {
               break label364;
            }

            var10000 = var20;
         }

         int var40 = ((var10000.method_12223()) ? 1 : 0);
         int var10001 = var16;
         if (var6 <= 0) {
            if (var16 == 0) {
               if (var40 != 0) {
                  break label364;
               }

               long var66;
               var40 = (var66 = this.Q[var17] - var18) == 0L ? 0 : (var66 < 0L ? -1 : 1);
            }

            var10001 = var16;
         }

         if (var10001 == 0) {
            var40 = var40 != 0 ? 1 : 0;
         }

         int var21;
         byte[] var22;
         var21 = var40;
         var22 = var21 != 0 ? null : this.X[var17];
         var41 = var21;
         label346:
         if (var16 == 0) {
            if (var21 == 0) {
               var41 = this.G[var17]++;
               if (var6 < 0) {
                  if (var16 != 0) {
                     break label346;
                  }

                  var41 &= a(11298, 8200576005741487069L ^ var7);
               }

               if (var41 != 0) {
                  var41 = 0;
                  break label346;
               }
            }

            var41 = 1;
         }

         int var23 = var41;
         int var42 = var16;
         class_2902 var24 = X(var11, var20, class_2903.field_13197, (byte)var13);
         class_2902 var25 = X(var11, var20, class_2903.field_13203, (byte)var13);
         long var26 = i(var24.method_12598(), var25.method_12598(), var14);
         if (var1 >= 0) {
            if (var16 == 0) {
               label332: {
                  if (var23 == 0) {
                     var43 = this;
                     if (var16 != 0) {
                        break label332;
                     }

                     if (this.p[var17] == var26) {
                        return;
                     }
                  }

                  var43 = this;
               }

               var43.p[var17] = var26;
            }

            var42 = var4 >> a(18338, 328101693820422255L ^ var7) & 3 | (var5 >> a(6097, 6671046721080563775L ^ var7) & 3) << 2;
         }

         int var28 = var42;
         byte[] var29 = this.l;
         int var30 = var21;
         int var31 = 0;

         label323:
         while (true) {
            int var44 = var31;

            label320:
            while (var44 < a(742, 5538967661417073936L ^ var7) || var6 > 0) {
               byte var45 = var16;
               if (var1 > 0) {
                  if (var16 != 0) {
                     break label323;
                  }

                  var45 = 0;
               }

               int var32 = var45;

               label315:
               do {
                  int var46 = var32;
                  var10001 = a(12335, 7828755355711193045L ^ var7);

                  int var33;
                  int var34;
                  int var35;
                  do {
                     if (var46 >= var10001) {
                        break label315;
                     }

                     var33 = (var31 * a(12335, 7828755355711193045L ^ var7) + var32) * 4;
                     var34 = var24.method_12603(var32, var31);
                     var44 = var25.method_12603(var32, var31);
                     if (var16 != 0) {
                        continue label320;
                     }

                     var35 = var44;
                     var46 = var34;
                     var10001 = 12309;
                  } while (var2 <= 0);

                  label371: {
                     int var36;
                     int var37;
                     int var38;
                     label310: {
                        label372: {
                           var36 = Math.clamp((long)(var34 + a(12309, 4748135157846228990L ^ var7)), 0, a(13765, 5401518440546613816L ^ var7));
                           var37 = Math.clamp((long)(var35 + a(1375, 5525087232234654378L ^ var7)), 0, a(12044, 8728566531001721064L ^ var7));
                           var47 = var23;
                           label308:
                           if (var16 == 0) {
                              label306: {
                                 label305:
                                 if (var23 == 0) {
                                    byte[] var48 = var22;
                                    var10001 = var16;
                                    if (var6 < 0) {
                                       if (var16 == 0) {
                                          if (var22 == null) {
                                             break label305;
                                          }

                                          var48 = var22;
                                          var10001 = var33;
                                       } else {
                                          var10001 = var33;
                                       }
                                    }

                                    var47 = var48[var10001];
                                    if (var1 > 0) {
                                       if (var16 != 0) {
                                          break label308;
                                       }

                                       var49 = var47 & a(4544, 3948740585929154080L ^ var7);
                                       if (var6 > 0) {
                                          break label306;
                                       }

                                       var47 = var49 | (var22[var33 + 1] & a(16806, 2585720875814866519L ^ var7)) << a(9504, 4176710410079873753L ^ var7);
                                    }

                                    if (var47 == var36) {
                                       var49 = var22[var33 + 2];
                                       var10001 = 14095;
                                       if (var1 >= 0) {
                                          var47 = var49 & a(14095, 5827036471608981745L ^ var7);
                                          if (var16 != 0) {
                                             break label308;
                                          }

                                          var49 = var47 | (var22[var33 + 3] & a(16806, 2585720875814866519L ^ var7)) << a(30006, 3566228106800921281L ^ var7);
                                          if (var6 > 0) {
                                             break label306;
                                          }

                                          var10001 = var37;
                                       }

                                       if (var49 == var10001) {
                                          var38 = var22[var33 + 1] & a(10862, 4172307563925579139L ^ var7);
                                          if (var1 < 0) {
                                             break label310;
                                          }

                                          if (var16 == 0) {
                                             break label372;
                                          }
                                       }
                                    }
                                 }

                                 var49 = 18355;
                              }

                              var47 = a(var49, 8835276009474476159L ^ var7);
                           }

                           var38 = var47;
                           class_3610 var39 = var34 > var3.method_31607() ? var20.method_12234(var32, var34 - 1, var31) : class_3612.field_15906.method_15785();
                           var50 = ((var39.method_15769()) ? 1 : 0);
                           var10001 = var16;
                           if (var1 > 0) {
                              if (var16 == 0) {
                                 if (var50 == 0) {
                                    var10001 = ((var39.method_15767(class_3486.field_15517)) ? 1 : 0);
                                    if (var16 == 0) {
                                       var10001 = var10001 != 0 ? a(31825, 1453420783670490019L ^ var7) : a(12335, 7828755355711193045L ^ var7);
                                    }

                                    var38 |= var10001;
                                 }

                                 var50 = var35;
                              }

                              var10001 = var16;
                           }

                           if (var6 <= 0) {
                              if (var10001 != 0) {
                                 break label371;
                              }

                              var10001 = var34;
                           }

                           if (var2 > 0) {
                              if (var50 < var10001) {
                                 var38 |= a(28304, 5860256084818157937L ^ var7);
                              }
                           } else {
                              var38 = var50 | var10001;
                           }
                        }

                        var29[var33] = (byte)var36;
                     }

                     var51 = var16;
                     if (var6 > 0) {
                        continue;
                     }

                     if (var16 != 0) {
                        var51 = var16;
                        continue;
                     }

                     var29[var33 + 1] = (byte)(var36 >> a(30006, 3566228106800921281L ^ var7) | var38);
                     var29[var33 + 2] = (byte)var37;
                     var29[var33 + 3] = (byte)(var37 >> a(30006, 3566228106800921281L ^ var7) | var28 << 4);
                     var50 = var30;
                  }

                  label229:
                  if (var50 == 0) {
                     label378: {
                        var52 = var22[var33];
                        byte var63 = var16;
                        if (var1 >= 0) {
                           if (var16 != 0) {
                              break label378;
                           }

                           var63 = var29[var33];
                        }

                        label379: {
                           if (var2 >= 0) {
                              if (var52 != var63) {
                                 break label379;
                              }

                              var52 = var22[var33 + 1];
                              var63 = var16;
                           }

                           if (var6 < 0) {
                              if (var63 != 0) {
                                 break label378;
                              }

                              var63 = var29[var33 + 1];
                           }

                           if (var1 > 0) {
                              if (var52 != var63) {
                                 break label379;
                              }

                              var52 = var22[var33 + 2];
                              var63 = var16;
                           }

                           if (var6 < 0) {
                              if (var63 != 0) {
                                 break label378;
                              }

                              var63 = var29[var33 + 2];
                           }

                           if (var2 >= 0) {
                              if (var52 != var63) {
                                 break label379;
                              }

                              var52 = var22[var33 + 3];
                              var63 = var16;
                           }

                           if (var1 >= 0) {
                              if (var63 != 0) {
                                 break label378;
                              }

                              var63 = var29[var33 + 3];
                           }

                           if (var52 == var63) {
                              break label229;
                           }
                        }

                        var52 = 1;
                     }

                     var30 = var52;
                  }

                  var32++;
                  var51 = var16;
               } while (var51 == 0);

               var31++;
               if (var2 < 0) {
                  break;
               }

               if (var16 == 0) {
                  continue label323;
               }

               if (var6 <= 0) {
                  break;
               }
            }

            if (var30 == 0) {
               return;
            }
            break;
         }

         WeatherISO88591 var53 = this;
         var10001 = var16;
         if (var6 <= 0) {
            if (var16 == 0) {
               byte[] var54 = this.X[var17];
               if (var2 >= 0) {
                  if (var54 == null) {
                     this.X[var17] = new byte[a(10586, 5077566725858272952L ^ var7)];
                  }

                  var54 = var29;
               }

               System.arraycopy(var54, 0, this.X[var17], 0, a(10054, 3970373796125976748L ^ var7));
               var53 = this;
            }

            var10001 = var16;
         }

         if (var6 < 0) {
            if (var10001 == 0) {
               long[] var55 = var53.Q;
               if (var1 >= 0) {
                  if (var53.Q[var17] == b(13059, 2953032470542487302L ^ var7)) {
                     this.R = this.R + a(16079, 9186706453154378024L ^ var7);
                  }

                  var55 = this.Q;
               }

               var55[var17] = var18;
               var53 = this;
            }

            var10001 = var17;
         }

         var53.t(var10001, var9);
         return;
      }

      WeatherISO88591 var56 = this;
      int var65 = var16;
      if (var6 <= 0) {
         if (var16 == 0) {
            long[] var57 = this.Q;
            if (var6 < 0) {
               if (this.Q[var17] != var18) {
                  return;
               }

               var57 = this.Q;
            }

            var57[var17] = b(2851, 4386624928084342561L ^ var7);
            this.R = this.R - a(15799, 737325126094336588L ^ var7);
            var56 = this;
         }

         var65 = var17;
      }

      var56.t(var65, var9);
   }

   private static class_2902 X(long var0, class_2818 var2, class_2903 var3, byte var4) {
      long var5 = var0 << 8 | (long)var4 << 56 >>> 56;
      boolean var7 = false;
      class_2818 var10000 = var2;
      class_2903 var10001 = var3;
      if (var0 >= 0L) {
         if (var2.method_39295(var3)) {
            return var2.method_12032(var3);
         }

         var10000 = var2;
         var10001 = var3;
      }

      var10000.method_12005(var10001, 0, 0);
      return var2.method_12032(var3);
   }
   private static long i(long[] var0, long[] var1, long var2) {
      long var5 = b(10698, 8006053880419561326L ^ var2);
      long[] var7 = var0;
      boolean var4 = false;
      int var8 = var0.length;
      int var9 = 0;

      while (true) {
         if (var9 < var8) {
            long var10 = var7[var9];
            if (var2 <= 0L) {
               var9++;
               if (var4) {
                  return var5;
               }
               break;
            }

            if (var4) {
               var5 *= var10;
               var9++;
               if (var4) {
                  return var5;
               }
               break;
            }

            var5 = (var5 ^ var10) * b(17354, 8455707146678125929L ^ var2);
            var9++;
            if (!var4) {
               continue;
            }
         }

         var7 = var1;
         var8 = var1.length;
         if (var2 > 0L) {
            var9 = 0;
         }
         break;
      }

      while (var9 < var8) {
         long var10000 = var7[var9];
         if (var4) {
            return var10000;
         }

         long var12 = var10000;
         var5 = (var5 ^ var12) * b(1657, 4691881246399496415L ^ var2);
         var9++;
         if (var4) {
            break;
         }
      }

      return var5;
   }

   private void t(int var1, long var2) {
      boolean var4 = false;
      boolean[] var10000 = this.Z;
      if (var2 > 1L) {
         if (this.Z[var1]) {
            return;
         }

         var10000 = this.Z;
      }

      var10000[var1] = true;
      this.U[this.m++] = var1;
   }
   private void k(int var1, long var2) {
      byte var13 = 0;
      WeatherISO88591 var14 = null;
      long var4 = var2 ^ 114220705952835L;
      int var7 = var1 * 2 + 1;
      Integer[] var8 = new Integer[var7 * var7];
      int var9 = 0;
      byte var6 = 0;
      int var10 = -var1;

      label90:
      while (true) {
         int var10000 = var10;
         int var10001 = var1;

         label95: {
            label86: {
               label85:
               while (true) {
                  if (var10000 <= var10001) {
                     var13 = var6;
                     if (var2 <= 0L) {
                        break label86;
                     }

                     if (var6 != 0) {
                        break;
                     }

                     int var11 = -var1;

                     while (var11 <= var1) {
                        var10000 = var11 * var11;
                        var10001 = var10 * var10;
                        int var10002 = var6;

                        while (true) {
                           if (var10002 != 0) {
                              continue label85;
                           }

                           var10000 += var10001;
                           if (var2 <= 1L) {
                              break;
                           }

                           var10001 = var1 + 1;
                           var10002 = var1;
                           if (var2 > 1L) {
                              if (var10000 <= var10001 * (var1 + 1)) {
                                 var10001 = var9++;
                                 short var10003 = 12335;
                                 long var10004 = 7828762974346739066L ^ var2;
                                 var10002 = var11 << 16;
                                 short var18 = 19926;
                                 long var10005 = 7983568574627250321L ^ var2;
                                 var8[var10001] = var10002 | var10 & 65535;
                              }

                              var11++;
                              var10000 = var6;
                              break;
                           }
                        }

                        if (var10000 != 0) {
                           break;
                        }
                     }

                     if (var2 < 1L) {
                        break;
                     }

                     var10++;
                     if (var6 == 0) {
                        continue label90;
                     }
                  }

                  Arrays.sort(var8, 0, var9, (var2x, var3) -> {
                     long var4x = var4 ^ 23572978511774L;
                     return Integer.compare(r(var2x, var4x), r(var3, var4x));
                  });
                  var14 = this;
                  var10001 = var9;
                  if (var2 < 0L) {
                     break label95;
                  }

                  this.a = new int[var9];
                  break;
               }

               var13 = 0;
            }

            var10 = var13;

            label53:
            while (true) {
               if (var10 < var9) {
                  this.a[var10] = var8[var10];
               } else {
                  this.M = var1;
                  if (var2 > 0L) {
                     break;
                  }
               }

               while (true) {
                  if (var2 >= 0L) {
                     if (var6 != 0) {
                        return;
                     }

                     var10++;
                  }

                  if (var6 == 0) {
                     break;
                  }

                  this.M = var1;
                  if (var2 > 0L) {
                     break label53;
                  }
               }
            }

            var14 = this;
            var10001 = 0;
         }

         var14.A = var10001;
         return;
      }
   }

   private static int r(int var0, long var1) {
      short var10001 = 12335;
      long var10002 = 7828708473066153639L ^ var1;
      short var3 = (short)(var0 >> 16);
      short var4 = (short)var0;
      return var3 * var3 + var4 * var4;
   }
   static {
      _vf_static: {
      char[] var10001 = "%\u0007\u0012\u001bN%\u0004\u0007\u0013\t\r\u00071E\u0005".toCharArray();
      int var10003 = var10001.length;
      int var14 = 0;
      char[] var96 = var10001;
      int var57 = var10003;
      char[] var110;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var110 = var10001;
         var10004 = var14;
         var10005 = var10001[var14];
         switch (var14 % 7) {
            case 0:
               var10006 = 117;
               break;
            case 1:
               var10006 = 114;
               break;
            case 2:
               var10006 = 96;
               break;
            case 3:
               var10006 = 99;
               break;
            case 4:
               var10006 = 39;
               break;
            case 5:
               var10006 = 92;
               break;
            default:
               var10006 = 36;
         }
      } else {
         var96 = var10001;
         var57 = var10003;
         if (var10003 <= var14) {
            String var122 = new String(var10001).intern();
            byte var78 = -1;
            c = var122;
            long var23 = 140257406064732L;
            long[] var28 = new long[35];
            int var25 = 0;
            String var26 = "]wÆ\u0016ÃíÒÈ° ´\u0092ÚÞã&¼ÈèÐ\u00adÔy-«Ü6÷\u0088\u0092ï\u0082\u0090\" Àn\u0084nêÃ\u0092å=®\tJz\u0002wþ*\u0096oÀEI#%}\u001d\u0003Û\u0017ý\u0017 ×ÙÎ\u0092¬ûyïvô Ø¬\u001d~\u008d\u0007î\u0096G\u0093b\u0015Ú\u0006t\u0084ø\u000b\u001a«\u009eÄVð\u0016ê¿\ná\u009a\\áéd}Sï\u0016Ðø8Y\u0019ö\u0087M\u0098¸U\u0003V\u0085tÕZ\u0018Â|a\\\u008cg\u0081@¬\u001b\u0014Ê\u00898ÝHTiþ\u0095q\u0088%çÏµÚ\u0085ëR@äÝjê_Å\u0095\u0085Þ\u001f\u009aÛà§\u001cÒJÄ÷%·\u008dë\u0018\u0002H~\u0082?s\u0089äüõ\u0011¦ÄÒÎM-¥É|N\u000b\u0085çy\u008dr+Úë-«¼z»x¬Ø\u001d±Ù¹ãÔ¸\u008f,ü»Ó-?Çy\u0019Í¹/QP\u0088%$íA\u0004XDâÆ\u0080ìÆ¿Ò";
            int var27 = "]wÆ\u0016ÃíÒÈ° ´\u0092ÚÞã&¼ÈèÐ\u00adÔy-«Ü6÷\u0088\u0092ï\u0082\u0090\" Àn\u0084nêÃ\u0092å=®\tJz\u0002wþ*\u0096oÀEI#%}\u001d\u0003Û\u0017ý\u0017 ×ÙÎ\u0092¬ûyïvô Ø¬\u001d~\u008d\u0007î\u0096G\u0093b\u0015Ú\u0006t\u0084ø\u000b\u001a«\u009eÄVð\u0016ê¿\ná\u009a\\áéd}Sï\u0016Ðø8Y\u0019ö\u0087M\u0098¸U\u0003V\u0085tÕZ\u0018Â|a\\\u008cg\u0081@¬\u001b\u0014Ê\u00898ÝHTiþ\u0095q\u0088%çÏµÚ\u0085ëR@äÝjê_Å\u0095\u0085Þ\u001f\u009aÛà§\u001cÒJÄ÷%·\u008dë\u0018\u0002H~\u0082?s\u0089äüõ\u0011¦ÄÒÎM-¥É|N\u000b\u0085çy\u008dr+Úë-«¼z»x¬Ø\u001d±Ù¹ãÔ¸\u008f,ü»Ó-?Çy\u0019Í¹/QP\u0088%$íA\u0004XDâÆ\u0080ìÆ¿Ò"
               .length();
            int var24 = 0;

            label89:
            while (true) {
               int var79 = var24;
               var24 += 8;
               byte[] var30 = var26.substring(var79, var24).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var43 = var28;
               int var80 = var25++;
               long var104 = ((long)var30[0] & 255L) << 56
                  | ((long)var30[1] & 255L) << 48
                  | ((long)var30[2] & 255L) << 40
                  | ((long)var30[3] & 255L) << 32
                  | ((long)var30[4] & 255L) << 24
                  | ((long)var30[5] & 255L) << 16
                  | ((long)var30[6] & 255L) << 8
                  | (long)var30[7] & 255L;
               byte var123 = -1;

               while (true) {
                  long var132 = var104 ^ var23;
                  switch (var123) {
                     case 0:
                        var43[var80] = var132;
                        if (var24 >= var27) {
                           f = var28;
                           h = new Integer[35];
                           short var44 = 4507;
                           r = 128;
                           short var45 = 16449;
                           K = 64;
                           short var46 = 27373;
                           e = 31;
                           short var47 = 9062;
                           t = 2048;
                           short var48 = 26569;
                           v = 16;
                           short var49 = 4792;
                           g = 1024;
                           short var50 = 246;
                           x = 160;
                           short var51 = 16449;
                           s = 64;
                           short var52 = 4792;
                           S = 1024;
                           short var53 = 23974;
                           q = 32;
                           long[] var19 = new long[6];
                           int var16 = 0;
                           String var17 = "2õ\u009a¸ç.e¡A\u001cÚD\u0097\u0095Ìw¨û^¤ºyx½¤é\u0099\u0014\u0083IÁP";
                           int var18 = "2õ\u009a¸ç.e¡A\u001cÚD\u0097\u0095Ìw¨û^¤ºyx½¤é\u0099\u0014\u0083IÁP".length();
                           int var15 = 0;

                           label102:
                           while (true) {
                              int var92 = var15;
                              var15 += 8;
                              byte[] var21 = var17.substring(var92, var15).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var43 = var19;
                              int var93 = var16++;
                              long var106 = ((long)var21[0] & 255L) << 56
                                 | ((long)var21[1] & 255L) << 48
                                 | ((long)var21[2] & 255L) << 40
                                 | ((long)var21[3] & 255L) << 32
                                 | ((long)var21[4] & 255L) << 24
                                 | ((long)var21[5] & 255L) << 16
                                 | ((long)var21[6] & 255L) << 8
                                 | (long)var21[7] & 255L;
                              var123 = -1;

                              while (true) {
                                 long var134 = var106 ^ var23;
                                 switch (var123) {
                                    case 0:
                                       var43[var93] = var134;
                                       if (var15 >= var18) {
                                          i = var19;
                                          k = new Long[6];
                                          break label89;
                                       }
                                       break;
                                    default:
                                       var43[var93] = var134;
                                       if (var15 < var18) {
                                          continue label102;
                                       }

                                       var17 = "uX\u0087¿\u009e\u001b\tÁ¼àuç\u001bÏ@\u009a";
                                       var18 = "uX\u0087¿\u009e\u001b\tÁ¼àuç\u001bÏ@\u009a".length();
                                       var15 = 0;
                                 }

                                 int var94 = var15;
                                 var15 += 8;
                                 var21 = var17.substring(var94, var15).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                 var43 = var19;
                                 var93 = var16++;
                                 var106 = ((long)var21[0] & 255L) << 56
                                    | ((long)var21[1] & 255L) << 48
                                    | ((long)var21[2] & 255L) << 40
                                    | ((long)var21[3] & 255L) << 32
                                    | ((long)var21[4] & 255L) << 24
                                    | ((long)var21[5] & 255L) << 16
                                    | ((long)var21[6] & 255L) << 8
                                    | (long)var21[7] & 255L;
                                 var123 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var43[var80] = var132;
                        if (var24 < var27) {
                           continue label89;
                        }

                        var26 = "ï\u009e3&GÙ¿D}\u0007\u0097C\u0007?éo";
                        var27 = "ï\u009e3&GÙ¿D}\u0007\u0097C\u0007?éo".length();
                        var24 = 0;
                  }

                  int var81 = var24;
                  var24 += 8;
                  var30 = var26.substring(var81, var24).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var43 = var28;
                  var80 = var25++;
                  var104 = ((long)var30[0] & 255L) << 56
                     | ((long)var30[1] & 255L) << 48
                     | ((long)var30[2] & 255L) << 40
                     | ((long)var30[3] & 255L) << 32
                     | ((long)var30[4] & 255L) << 24
                     | ((long)var30[5] & 255L) << 16
                     | ((long)var30[6] & 255L) << 8
                     | (long)var30[7] & 255L;
                  var123 = 0;
               }
            }
         }

         var110 = var10001;
         var10004 = var14;
         var10005 = var10001[var14];
         switch (var14 % 7) {
            case 0:
               var10006 = 117;
               break;
            case 1:
               var10006 = 114;
               break;
            case 2:
               var10006 = 96;
               break;
            case 3:
               var10006 = 99;
               break;
            case 4:
               var10006 = 39;
               break;
            case 5:
               var10006 = 92;
               break;
            default:
               var10006 = 36;
         }
      }

      while (true) {
         var110[var10004] = (char)(var10005 ^ var10006);
         var14++;
         if (var57 == 0) {
            var10004 = var57;
            var110 = var96;
            var10005 = var96[var57];
            switch (var14 % 7) {
               case 0:
                  var10006 = 117;
                  break;
               case 1:
                  var10006 = 114;
                  break;
               case 2:
                  var10006 = 96;
                  break;
               case 3:
                  var10006 = 99;
                  break;
               case 4:
                  var10006 = 39;
                  break;
               case 5:
                  var10006 = 92;
                  break;
               default:
                  var10006 = 36;
            }
         } else {
            if (var57 <= var14) {
               String var117 = new String(var96).intern();
               byte var61 = -1;
               c = var117;
               long var6 = 140257406064732L;
               long[] var12 = new long[35];
               int var9 = 0;
               String var10 = "]wÆ\u0016ÃíÒÈ° ´\u0092ÚÞã&¼ÈèÐ\u00adÔy-«Ü6÷\u0088\u0092ï\u0082\u0090\" Àn\u0084nêÃ\u0092å=®\tJz\u0002wþ*\u0096oÀEI#%}\u001d\u0003Û\u0017ý\u0017 ×ÙÎ\u0092¬ûyïvô Ø¬\u001d~\u008d\u0007î\u0096G\u0093b\u0015Ú\u0006t\u0084ø\u000b\u001a«\u009eÄVð\u0016ê¿\ná\u009a\\áéd}Sï\u0016Ðø8Y\u0019ö\u0087M\u0098¸U\u0003V\u0085tÕZ\u0018Â|a\\\u008cg\u0081@¬\u001b\u0014Ê\u00898ÝHTiþ\u0095q\u0088%çÏµÚ\u0085ëR@äÝjê_Å\u0095\u0085Þ\u001f\u009aÛà§\u001cÒJÄ÷%·\u008dë\u0018\u0002H~\u0082?s\u0089äüõ\u0011¦ÄÒÎM-¥É|N\u000b\u0085çy\u008dr+Úë-«¼z»x¬Ø\u001d±Ù¹ãÔ¸\u008f,ü»Ó-?Çy\u0019Í¹/QP\u0088%$íA\u0004XDâÆ\u0080ìÆ¿Ò";
               int var11 = "]wÆ\u0016ÃíÒÈ° ´\u0092ÚÞã&¼ÈèÐ\u00adÔy-«Ü6÷\u0088\u0092ï\u0082\u0090\" Àn\u0084nêÃ\u0092å=®\tJz\u0002wþ*\u0096oÀEI#%}\u001d\u0003Û\u0017ý\u0017 ×ÙÎ\u0092¬ûyïvô Ø¬\u001d~\u008d\u0007î\u0096G\u0093b\u0015Ú\u0006t\u0084ø\u000b\u001a«\u009eÄVð\u0016ê¿\ná\u009a\\áéd}Sï\u0016Ðø8Y\u0019ö\u0087M\u0098¸U\u0003V\u0085tÕZ\u0018Â|a\\\u008cg\u0081@¬\u001b\u0014Ê\u00898ÝHTiþ\u0095q\u0088%çÏµÚ\u0085ëR@äÝjê_Å\u0095\u0085Þ\u001f\u009aÛà§\u001cÒJÄ÷%·\u008dë\u0018\u0002H~\u0082?s\u0089äüõ\u0011¦ÄÒÎM-¥É|N\u000b\u0085çy\u008dr+Úë-«¼z»x¬Ø\u001d±Ù¹ãÔ¸\u008f,ü»Ó-?Çy\u0019Í¹/QP\u0088%$íA\u0004XDâÆ\u0080ìÆ¿Ò"
                  .length();
               int var8 = 0;

               label55:
               while (true) {
                  int var62 = var8;
                  var8 += 8;
                  byte[] var13 = var10.substring(var62, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var12;
                  int var63 = var9++;
                  long var100 = ((long)var13[0] & 255L) << 56
                     | ((long)var13[1] & 255L) << 48
                     | ((long)var13[2] & 255L) << 40
                     | ((long)var13[3] & 255L) << 32
                     | ((long)var13[4] & 255L) << 24
                     | ((long)var13[5] & 255L) << 16
                     | ((long)var13[6] & 255L) << 8
                     | (long)var13[7] & 255L;
                  byte var118 = -1;

                  while (true) {
                     long var128 = var100 ^ var6;
                     switch (var118) {
                        case 0:
                           var10000[var63] = var128;
                           if (var8 >= var11) {
                              f = var12;
                              h = new Integer[35];
                              short var32 = 4507;
                              r = 128;
                              short var33 = 16449;
                              K = 64;
                              short var34 = 27373;
                              e = 31;
                              short var35 = 9062;
                              t = 2048;
                              short var36 = 26569;
                              v = 16;
                              short var37 = 4792;
                              g = 1024;
                              short var38 = 246;
                              x = 160;
                              short var39 = 16449;
                              s = 64;
                              short var40 = 4792;
                              S = 1024;
                              short var41 = 23974;
                              q = 32;
                              long[] var4 = new long[6];
                              int var1 = 0;
                              String var2 = "2õ\u009a¸ç.e¡A\u001cÚD\u0097\u0095Ìw¨û^¤ºyx½¤é\u0099\u0014\u0083IÁP";
                              int var3 = "2õ\u009a¸ç.e¡A\u001cÚD\u0097\u0095Ìw¨û^¤ºyx½¤é\u0099\u0014\u0083IÁP".length();
                              int var0 = 0;

                              label45:
                              while (true) {
                                 int var75 = var0;
                                 var0 += 8;
                                 byte[] var5 = var2.substring(var75, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                 var10000 = var4;
                                 int var76 = var1++;
                                 long var102 = ((long)var5[0] & 255L) << 56
                                    | ((long)var5[1] & 255L) << 48
                                    | ((long)var5[2] & 255L) << 40
                                    | ((long)var5[3] & 255L) << 32
                                    | ((long)var5[4] & 255L) << 24
                                    | ((long)var5[5] & 255L) << 16
                                    | ((long)var5[6] & 255L) << 8
                                    | (long)var5[7] & 255L;
                                 var118 = -1;

                                 while (true) {
                                    long var130 = var102 ^ var6;
                                    switch (var118) {
                                       case 0:
                                          var10000[var76] = var130;
                                          if (var0 >= var3) {
                                             i = var4;
                                             k = new Long[6];
                                             break _vf_static;
                                          }
                                          break;
                                       default:
                                          var10000[var76] = var130;
                                          if (var0 < var3) {
                                             continue label45;
                                          }

                                          var2 = "uX\u0087¿\u009e\u001b\tÁ¼àuç\u001bÏ@\u009a";
                                          var3 = "uX\u0087¿\u009e\u001b\tÁ¼àuç\u001bÏ@\u009a".length();
                                          var0 = 0;
                                    }

                                    int var77 = var0;
                                    var0 += 8;
                                    var5 = var2.substring(var77, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                    var10000 = var4;
                                    var76 = var1++;
                                    var102 = ((long)var5[0] & 255L) << 56
                                       | ((long)var5[1] & 255L) << 48
                                       | ((long)var5[2] & 255L) << 40
                                       | ((long)var5[3] & 255L) << 32
                                       | ((long)var5[4] & 255L) << 24
                                       | ((long)var5[5] & 255L) << 16
                                       | ((long)var5[6] & 255L) << 8
                                       | (long)var5[7] & 255L;
                                    var118 = 0;
                                 }
                              }
                           }
                           break;
                        default:
                           var10000[var63] = var128;
                           if (var8 < var11) {
                              continue label55;
                           }

                           var10 = "ï\u009e3&GÙ¿D}\u0007\u0097C\u0007?éo";
                           var11 = "ï\u009e3&GÙ¿D}\u0007\u0097C\u0007?éo".length();
                           var8 = 0;
                     }

                     int var64 = var8;
                     var8 += 8;
                     var13 = var10.substring(var64, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var12;
                     var63 = var9++;
                     var100 = ((long)var13[0] & 255L) << 56
                        | ((long)var13[1] & 255L) << 48
                        | ((long)var13[2] & 255L) << 40
                        | ((long)var13[3] & 255L) << 32
                        | ((long)var13[4] & 255L) << 24
                        | ((long)var13[5] & 255L) << 16
                        | ((long)var13[6] & 255L) << 8
                        | (long)var13[7] & 255L;
                     var118 = 0;
                  }
               }
            }

            var110 = var96;
            var10004 = var14;
            var10005 = var96[var14];
            switch (var14 % 7) {
               case 0:
                  var10006 = 117;
                  break;
               case 1:
                  var10006 = 114;
                  break;
               case 2:
                  var10006 = 96;
                  break;
               case 3:
                  var10006 = 99;
                  break;
               case 4:
                  var10006 = 39;
                  break;
               case 5:
                  var10006 = 92;
                  break;
               default:
                  var10006 = 36;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24586;
      if (var3 < 0 || var3 >= h.length) {
         return 0;
      }
      if (h[var3] == null) {
         h[var3] = (int)(f[var3] ^ var1);
      }

      return h[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21472) & 32767;
      if (k[var3] == null) {
         k[var3] = i[var3] ^ var1;
      }

      return k[var3];
   }
}
