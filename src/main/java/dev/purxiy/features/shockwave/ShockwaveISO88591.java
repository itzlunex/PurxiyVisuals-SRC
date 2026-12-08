package dev.purxiy.features.shockwave;

import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

final class ShockwaveISO88591 {
   private static final int C;
   private static final int e;
   private static final long j;
   private static final float b = Float.NaN;
   private final Long2FloatOpenHashMap K = new Long2FloatOpenHashMap();
   private final class_2339 f = new class_2339();
   private long M;

   ShockwaveISO88591() {
      this.K.defaultReturnValue(-Float.MAX_VALUE);
   }

   void clear() {
      this.K.clear();
   }

   void tick(long var1) {
      if (var1 - this.M > 400000000L) {
         this.M = var1;
         this.K.clear();
      }
   }

   float top(class_1922 var1, int var2, int var3, double var4) {
      long var6 = 114358180375083L;
      long var8 = var6 ^ 2390995140006L;
      int var10 = class_3532.method_15357(var4);
      long var11 = (long)(var2 & 4194303) << 42 | (long)(var3 & 4194303) << 20 | (long)(var10 & 1048575);
      float var13 = this.K.get(var11);
      if (var13 != -Float.MAX_VALUE) {
         return var13;
      } else {
         float var14 = this.H(var1, var2, var3, var10, var8);
         this.K.put(var11, var14);
         return var14;
      }
   }

   private float H(class_1922 var1, int var2, int var3, int var4, long var5) {
      byte var8 = 0;
      boolean var7 = false;
      int var9 = var4 + 2;

      while (var9 >= var4 - 3) {
         int var14;
         label123: {
            label122: {
               label132: {
                  class_2680 var10 = var1.method_8320(this.f.method_10103(var2, var9, var3));
                  class_2680 var10000 = var10;
                  boolean var10001 = var7;
                  if (var5 >= 0L) {
                     if (!var7) {
                        label116: {
                           var14 = ((var10.method_26215()) ? 1 : 0);
                           if (var5 > 1L) {
                              if ((var14 == 0)) {
                                 break label116;
                              }

                              var14 = 1;
                              if (var5 <= 0L) {
                                 break label123;
                              }

                              var8 = 1;
                              var14 = ((var7) ? 1 : 0);
                           }

                           if ((var14 == 0)) {
                              break label132;
                           }
                        }

                        var10000 = var10;
                     }

                     var10001 = var7;
                  }

                  if (!var10001) {
                     if (!var10000.method_26227().method_15769()) {
                        return Float.NaN;
                     }

                     var10000 = var10;
                  }

                  class_265 var11;
                  label105: {
                     label135: {
                        var11 = var10000.method_26218(var1, this.f);
                        var14 = ((var11.method_1110()) ? 1 : 0);
                        var10001 = var7;
                        if (var5 > 0L) {
                           if (!var7) {
                              if (var14 != 0) {
                                 break label135;
                              }

                              var14 = ((var10.method_26225()) ? 1 : 0);
                           }

                           var10001 = var7;
                        }

                        if (var5 > 1L) {
                           if (!var10001) {
                              if (var14 == 0) {
                                 break label135;
                              }

                              var14 = ((class_2248.method_9501(var11.method_20538(class_2350.field_11036), class_2350.field_11036)) ? 1 : 0);
                           }

                           var10001 = var7;
                        }

                        if (var10001) {
                           break label105;
                        }

                        if (var14 != 0) {
                           var14 = (byte)1;
                           break label105;
                        }
                     }

                     var14 = (byte)0;
                  }

                  byte var12 = (byte)(var14);
                  var14 = var12;
                  var10001 = var7;
                  if (var5 >= 0L) {
                     if (!var7) {
                        if (var12 != 0) {
                           var14 = var8;
                           if (!var7) {
                              if (var8 == 0) {
                                 return Float.NaN;
                              }

                              var14 = var9;
                           }

                           return (float)((double)var14 + var11.method_1105(class_2351.field_11052));
                        }

                        var14 = ((var10.method_26220(var1, this.f).method_1110()) ? 1 : 0);
                     }

                     var10001 = var7;
                  }

                  if (!var10001) {
                     if (var14 == 0) {
                        return Float.NaN;
                     }

                     var14 = (byte)1;
                  }

                  var8 = (byte)(var14);
                  if (var5 < 0L) {
                     break label122;
                  }

                  if (var7) {
                     return Float.NaN;
                  }
               }

               var9--;
            }

            var14 = ((var7) ? 1 : 0);
         }

         if ((var14) != 0) {
            break;
         }
      }

      return Float.NaN;
   }

   static {
      long var3 = 95484438768368L;
      long[] var2 = new long[2];
      int var6 = 0;
      String var7 = "\u001a\u0096Z\u001a´\rêò\fÖ\u0007ñ´\rêó";
      int var8 = "\u001a\u0096Z\u001a´\rêò\fÖ\u0007ñ´\rêó".length();
      int var5 = 0;

      do {
         int var10001 = var5;
         var5 += 8;
         byte[] var9 = var7.substring(var10001, var5).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var6++;
         long var10004 = (
               ((long)var9[0] & 255L) << 56
                  | ((long)var9[1] & 255L) << 48
                  | ((long)var9[2] & 255L) << 40
                  | ((long)var9[3] & 255L) << 32
                  | ((long)var9[4] & 255L) << 24
                  | ((long)var9[5] & 255L) << 16
                  | ((long)var9[6] & 255L) << 8
                  | (long)var9[7] & 255L
            )
            ^ var3;
         byte var10003 = -1;
         var2[var10001] = var10004;
      } while (var5 < var8);

      e = (int)var2[1];
      C = (int)var2[0];
      long var10002 = 95484166958832L ^ var3;
      byte var11 = -1;
      long var0 = var10002;
      j = var0;
   }
}
