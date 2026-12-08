package dev.purxiy.features.mount;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_12137;
import net.minecraft.class_1944;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3620;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_2338.class_2339;
import org.lwjgl.system.MemoryUtil;

public final class MountISO885914 {
   private static int O;
   private static int r;
   private static int d;
   private static int[] P;
   private static float[][] Z;
   private static final float j = 42.0F;
   private final int[][] y = new int[6][1024];
   private final MountISO885914.l G = new MountISO885914.l();
   private GpuTexture W;
   private GpuTextureView h;
   private class_12137 w;
   private ByteBuffer g;
   private int b;
   private int x;
   private long z;
   private boolean F;
   private class_638 S;
   private double c = Double.NaN;
   private double I;
   private static String a;
   private static long[] e;
   private static Integer[] f;
   private static long i;

   public GpuTextureView view() {
      return this.h;
   }

   public class_12137 sampler() {
      return this.w;
   }

   public void update(class_638 var1, class_243 var2, float var3, boolean var4) {
      long var5 = 121924981538280L;
      long var7 = var5 ^ 113791236373567L;
      long var9 = var5 ^ 38418132364076L;
      this.J(var7);
      if (var1 != this.S) {
         this.S = var1;

         for (int[] var14 : this.y) {
            Arrays.fill(var14, -8355712);
         }

         this.x = 0;
         this.b = 0;
      }

      boolean var22 = Double.isNaN(this.c) || Math.abs(var2.field_1352 - this.c) + Math.abs(var2.field_1350 - this.I) > 0.4;
      if (var22) {
         this.c = var2.field_1352;
         this.I = var2.field_1350;
      }

      int var23 = this.x < 6144 ? 1400 : (var22 ? 340 : 60) / (var4 ? 4 : 1);
      double var24 = var2.field_1352;
      double var15 = var2.field_1351 + 1.05;
      double var17 = var2.field_1350;

      for (int var19 = 0; var19 < var23; var19++) {
         int var20 = P[this.b];
         this.b = (this.b + 1) % 6144;
         float[] var21 = Z[var20];
         this.y[var20 / 1024][var20 % 1024] = this.G.trace(var1, var24, var15, var17, (double)var21[0], (double)var21[1], (double)var21[2], var3, 42.0, 72);
         this.x++;
      }

      this.F = true;
      long var25 = System.nanoTime();
      if (this.F && var25 - this.z > 120000000L) {
         this.z = var25;
         this.Z(var9);
         this.F = false;
      }
   }

   public void studio() {
      long var1 = 34264179485276L;
      long var3 = var1 ^ 24962504158091L;
      long var5 = var1 ^ 91512669502616L;
      this.J(var3);

      for (int var7 = 0; var7 < 6; var7++) {
         for (int var8 = 0; var8 < 1024; var8++) {
            float[] var9 = Z[var7 * 32 * 32 + var8];
            float var10 = var9[1];
            float var11 = class_3532.method_15363(-var10 * 3.0F, 0.0F, 1.0F);
            int var12 = class_3532.method_15375(class_3532.method_16439(var11, 54.0F, 10.0F) + class_3532.method_15363(var10, 0.0F, 1.0F) * 40.0F);
            int var13 = var12 + 6;
            int var15 = var12 + 18;
            this.y[var7][var8] = 0xFF000000 | var13 << 16 | var12 << 8 | var15;
         }
      }

      this.S = null;
      this.Z(var5);
   }

   private void J(long var1) {
      long var10001 = var1 ^ 30770397767974L;
      int var3 = (int)((var1 ^ 30770397767974L) >>> 32);
      int var4 = (int)((var1 ^ 30770397767974L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      boolean var6 = false;
      if (this.W == null) {
         GpuDevice var7 = RenderSystem.getDevice();
         Supplier var10002 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3x = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
            return a;
         });
         short var10003 = 20667;
         long var10004 = 562519598753545512L ^ var1;
         short var10005 = 4251;
         long var10006 = 6262801373786553614L ^ var1;
         short var16 = 4251;
         long var10007 = 6262801373786553614L ^ var1;
         short var17 = 3175;
         long var10008 = 6237072764008604151L ^ var1;
         short var18 = 3175;
         long var10009 = 6237072764008604151L ^ var1;
         this.W = var7.createTexture(var10002, 21, TextureFormat.RGBA8, 32, 32, 6, 6);
         this.h = var7.createTextureView(this.W);
         this.w = var7.createSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, 1, OptionalDouble.empty());
         short var12 = 16026;
         long var13 = 7410864051422139137L ^ var1;
         this.g = MemoryUtil.memAlloc(4096);

         for (int[] var11 : this.y) {
            short var14 = 11528;
            long var15 = 1548846089718890635L ^ var1;
            Arrays.fill(var11, -8355712);
            if (false) {
               break;
            }
         }
      }
   }
   private void Z(long var1) {
      byte var23 = 0;
      byte var27 = 0;
      int var29 = 0;
      long var3 = var1 ^ 15575481351756L;
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      byte var5 = 0;
      int var7 = 0;

      while (true) {
         int var10001 = 28561;
         long var10002 = 3873040881884878107L ^ var1;
         if (var7 >= 6) {
            return;
         }

         int[] var10000 = this.y[var7];

         label140:
         while (true) {
            int[] var8 = var10000;
            short var22 = 27890;
            long var32 = 4257889395400038003L ^ var1;
            int var9 = 32;
            int var10 = 0;

            label137: {
               while (true) {
                  var10001 = (short)3175;
                  var10002 = 6237148126405605092L ^ var1;
                  if (var10 >= 6) {
                     if (var1 >= 0L) {
                        var7++;
                     }
                     break;
                  }

                  ByteBuffer var11 = this.g.clear();
                  var23 = var5;
                  if (var1 <= 1L) {
                     break label137;
                  }

                  if (var5 != 0) {
                     break;
                  }

                  int var12 = 0;

                  label133:
                  while (true) {
                     int var24 = var12;

                     label130: {
                        label129:
                        while (true) {
                           if (var24 < var9 * var9) {
                              int var13 = var8[var12];
                              if (var5 == 0) {
                                 short var37 = 27790;
                                 long var10003 = 776784962094749215L ^ var1;
                                 ByteBuffer var25 = var11.put((byte)(var13 >> 16));
                                 short var38 = 8217;
                                 var10003 = 2643736807668390550L ^ var1;
                                 ByteBuffer var26 = var25.put((byte)(var13 >> 8)).put((byte)var13);
                                 short var39 = 23735;
                                 var10003 = 4061253086470465072L ^ var1;
                                 var26.put((byte)(var13 >>> 24));
                                 var12++;
                                 if (var5 == 0) {
                                    continue label133;
                                 }

                                 if (var1 >= 1L) {
                                    var11.flip();
                                 }
                              }
                           } else if (var1 >= 1L) {
                              var11.flip();
                           }

                           label125:
                           while (true) {
                              var27 = var5;
                              if (var1 < 0L) {
                                 break label133;
                              }

                              if (var5 != 0) {
                                 break label130;
                              }

                              var6.writeToTexture(this.W, var11, class_1012.field_4997, var10, var7, 0, 0, var9, var9);
                              if (var1 > 1L) {
                                 int var28 = var10 + 1;
                                 var10001 = (short)3175;
                                 var10002 = 6237148126405605092L ^ var1;
                                 if (var28 >= 6) {
                                    break label129;
                                 }

                                 var12 = var9 >> 1;
                              }

                              int[] var20 = new int[var12 * var12];
                              int var14 = 0;

                              while (true) {
                                 if (var14 < var12) {
                                    var29 = 0;
                                    if (var5 != 0) {
                                       break;
                                    }

                                    int var15 = 0;

                                    while (var15 < var12) {
                                       int var16 = var8[var14 * 2 * var9 + var15 * 2];
                                       int var17 = var8[var14 * 2 * var9 + var15 * 2 + 1];
                                       var10001 = (var14 * 2 + 1) * var9 + var15 * 2;
                                       if (var5 != 0) {
                                          int var21 = var8[var10001];
                                          if (var5 == 0) {
                                             short var42 = 27790;
                                             long var50 = 776784962094749215L ^ var1;
                                             ByteBuffer var30 = var11.put((byte)(var21 >> 16));
                                             short var43 = 8217;
                                             var50 = 2643736807668390550L ^ var1;
                                             ByteBuffer var31 = var30.put((byte)(var21 >> 8)).put((byte)var21);
                                             short var44 = 23735;
                                             var50 = 4061253086470465072L ^ var1;
                                             var31.put((byte)(var21 >>> 24));
                                             var12++;
                                             if (var5 == 0) {
                                                continue label133;
                                             }

                                             if (var1 >= 1L) {
                                                var11.flip();
                                             }
                                          }
                                          continue label125;
                                       }

                                       int var18 = var8[var10001];
                                       var24 = var5;
                                       int var19 = var8[(var14 * 2 + 1) * var9 + var15 * 2 + 1];
                                       int var41 = var14 * var12 + var15;
                                       short var10007 = 23219;
                                       long var10008 = 4415771449157443640L ^ var1;
                                       int var47 = h(var16, var17, var18, var19, 24, var3);
                                       int var10004 = 23219;
                                       long var10005 = 4415771449157443640L ^ var1;
                                       var47 <<= 24;
                                       short var58 = 16338;
                                       long var10009 = 4068020602243843397L ^ var1;
                                       var10004 = h(var16, var17, var18, var19, 16, var3);
                                       short var55 = 16338;
                                       long var10006 = 4068020602243843397L ^ var1;
                                       var47 |= var10004 << 16;
                                       short var59 = 24648;
                                       var10009 = 3768076612447853252L ^ var1;
                                       var10004 = h(var16, var17, var18, var19, 8, var3);
                                       short var56 = 24648;
                                       var10006 = 3768076612447853252L ^ var1;
                                       var20[var41] = var47 | var10004 << 8 | h(var16, var17, var18, var19, 0, var3);
                                       if (var1 < 0L) {
                                          continue label129;
                                       }

                                       var15++;
                                       if (var5 != 0) {
                                          break;
                                       }
                                    }

                                    var14++;
                                    if (var1 <= 1L) {
                                       continue label125;
                                    }

                                    if (var5 == 0) {
                                       continue;
                                    }
                                 }

                                 var10000 = var20;
                                 if (var1 <= 0L) {
                                    continue label140;
                                 }

                                 var8 = var20;
                                 var29 = var12;
                                 break;
                              }

                              var9 = var29;
                              break label129;
                           }
                        }

                        var10++;
                     }

                     var27 = var5;
                     break;
                  }

                  if (var27 != 0) {
                     if (var1 >= 0L) {
                        var7++;
                     }
                     break;
                  }
               }

               var23 = var5;
            }

            if (var23 != 0) {
               return;
            }
            break;
         }
      }
   }

   private static int h(int var0, int var1, int var2, int var3, int var4, long var5) {
      int var10000 = var0 >>> var4;
      int var10001 = 32179;
      long var10002 = 175270392389482860L ^ var5;
      var10000 &= 255;
      var10001 = var1 >>> var4;
      short var13 = 15631;
      long var10003 = 8842977578936236497L ^ var5;
      var10000 += var10001 & 0xFF;
      var10001 = var2 >>> var4;
      short var14 = 15631;
      var10003 = 8842977578936236497L ^ var5;
      var10000 += var10001 & 0xFF;
      var10001 = var3 >>> var4;
      short var15 = 15631;
      var10003 = 8842977578936236497L ^ var5;
      return var10000 + (var10001 & 0xFF) + 2 >> 2;
   }

   public void close() {
      if (this.h != null) {
         this.h.close();
      }

      if (this.W != null) {
         this.W.close();
      }

      if (this.w != null) {
         this.w.close();
      }

      if (this.g != null) {
         MemoryUtil.memFree(this.g);
      }

      this.h = null;
      this.W = null;
      this.w = null;
      this.g = null;
      this.S = null;
      this.x = 0;
      this.b = 0;
      this.c = Double.NaN;
   }

   private static int[] G(int var0, char var1, short var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      int[] var5 = new int[a(27688, 6231896355588236635L ^ var3)];
      int var6 = 0;

      while (var6 < a(8350, 1635438352302320097L ^ var3)) {
         var5[var6] = var6++;
         if (var1 < 0) {
            break;
         }
      }

      Random var10 = new Random(i);
      int var7 = a(18712, 7180393871091318880L ^ var3);

      int[] var10000;
      while (true) {
         if (var7 > 0) {
            int var8 = var10.nextInt(var7 + 1);
            int var9 = var5[var7];
            var10000 = var5;
            if (var1 < 0) {
               break;
            }

            var5[var7] = var5[var8];
            var5[var8] = var9;
            var7--;
            if (var1 >= 0) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   private static float[][] g(long var0) {
      float[] var12 = null;
      int var10000 = 8350;
      long var10001 = 1635449963881974457L ^ var0;
      float[][] var2 = new float[6144][];
      int var3 = 0;

      while (true) {
         short var14 = 3175;
         long var10002 = 6237182253222684230L ^ var0;
         if (var3 >= 6) {
            return var2;
         }

         int var4 = 0;

         label56:
         while (true) {
            var10000 = var4;

            label53:
            while (true) {
               short var15 = 4251;
               var10002 = 6262699752407333567L ^ var0;
               if (var10000 < 32) {
                  if (var0 <= 1L) {
                     break;
                  }

                  int var5 = 0;

                  do {
                     short var16 = 4251;
                     var10002 = 6262699752407333567L ^ var0;
                     if (var5 >= 32) {
                        break;
                     }

                     var10000 = var5;
                     if (var0 < 0L) {
                        continue label53;
                     }

                     label45: {
                        float var6 = ((float)var5 + 0.5F) / 32.0F * 2.0F - 1.0F;
                        float var7 = ((float)var4 + 0.5F) / 32.0F * 2.0F - 1.0F;
                        var10000 = var3;
                        if (var0 > 1L) {
                           switch (var3) {
                              case 0:
                                 var12 = new float[]{1.0F, -var7, -var6};
                                 break label45;
                              case 1:
                                 var12 = new float[]{-1.0F, -var7, var6};
                                 break label45;
                              case 2:
                                 var12 = new float[]{var6, 1.0F, var7};
                                 break label45;
                              case 3:
                                 var12 = new float[]{var6, -1.0F, -var7};
                                 break label45;
                              case 4:
                                 var12 = new float[]{var6, -var7, 1.0F};
                                 break label45;
                              default:
                                 var10000 = 3;
                           }
                        }

                        var12 = new float[var10000];
                        var12[0] = -var6;
                        var12[1] = -var7;
                        var12[2] = -1.0F;
                     }

                     float[] var8 = var12;
                     float var9 = class_3532.method_15355(var8[0] * var8[0] + var8[1] * var8[1] + var8[2] * var8[2]);
                     short var10004 = 4251;
                     long var10005 = 6262699752407333567L ^ var0;
                     int var10003 = var3 * 32;
                     var10004 = 4251;
                     var10005 = 6262699752407333567L ^ var0;
                     var10003 *= 32;
                     short var22 = 4251;
                     long var10006 = 6262699752407333567L ^ var0;
                     var2[var10003 + var4 * 32 + var5] = new float[]{var8[0] / var9, var8[1] / var9, var8[2] / var9};
                     long var23;
                     var10000 = (var23 = var0 - 1L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
                     var5++;
                  } while (var10000 >= 0);

                  var4++;
                  if (var0 >= 1L) {
                     continue label56;
                  }
               }

               var3++;
               break;
            }

            if (var0 <= 0L) {
               return var2;
            }
            break;
         }
      }
   }
   static {
      _vf_static: {
      long var7 = 64269979406796L;
      long var10001 = var7 ^ 36191643972850L;
      int var9 = (int)((var7 ^ 36191643972850L) >>> 32);
      int var10 = (int)((var7 ^ 36191643972850L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var7 ^ 96196497430442L;
      char[] var29 = "UYD\f\u001e\u001cFbMD\u0015\u0010\u0000FwIP\u0018\u0012\u0006\u0012lCX\u0007".toCharArray();
      int var10003 = var29.length;
      int var6 = 0;
      char[] var53 = var29;
      int var32 = var10003;
      char[] var65;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var65 = var29;
         var10004 = var6;
         var10005 = var29[var6];
         switch (var6 % 7) {
            case 0:
               var10006 = 5;
               break;
            case 1:
               var10006 = 44;
               break;
            case 2:
               var10006 = 54;
               break;
            case 3:
               var10006 = 116;
               break;
            case 4:
               var10006 = 119;
               break;
            case 5:
               var10006 = 101;
               break;
            default:
               var10006 = 102;
         }
      } else {
         var53 = var29;
         var32 = var10003;
         if (var10003 <= var6) {
            String var75 = new String(var29).intern();
            byte var44 = -1;
            a = var75;
            long[] var18 = new long[21];
            int var15 = 0;
            String var16 = "WØì\u0017ä»±êÔYá\u00957ßcmË\u009dws¸åQ[½\bõ\u008aò¢í&þþj`\u001bZa i¯\u000bÕ#$\u00ad5Àg\u0082ö¿\u0012\u0085\u0013\u0006i\u0087ó\u0015¤\u0000\u0082,\u001f\u001d\u000b\u008d\nç(+\u0094q4\\\rÒ\u0015'/rÇ!öI©*{»hÓþ\u0013\u001a5¥õ\u0001¥î\u009d\u0096ßäûXÖw6Õä\u0099Ìí\u0095½çÜ)]q]24ÝÄÀÌáM\u0004Q@×OõÖíÇi\u0000j~,\u0001\u009e\u0085ØQ\u0007";
            int var17 = "WØì\u0017ä»±êÔYá\u00957ßcmË\u009dws¸åQ[½\bõ\u008aò¢í&þþj`\u001bZa i¯\u000bÕ#$\u00ad5Àg\u0082ö¿\u0012\u0085\u0013\u0006i\u0087ó\u0015¤\u0000\u0082,\u001f\u001d\u000b\u008d\nç(+\u0094q4\\\rÒ\u0015'/rÇ!öI©*{»hÓþ\u0013\u001a5¥õ\u0001¥î\u009d\u0096ßäûXÖw6Õä\u0099Ìí\u0095½çÜ)]q]24ÝÄÀÌáM\u0004Q@×OõÖíÇi\u0000j~,\u0001\u009e\u0085ØQ\u0007"
               .length();
            int var14 = 0;

            label71:
            while (true) {
               int var45 = var14;
               var14 += 8;
               byte[] var20 = var16.substring(var45, var14).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var25 = var18;
               int var46 = var15++;
               long var60 = ((long)var20[0] & 255L) << 56
                  | ((long)var20[1] & 255L) << 48
                  | ((long)var20[2] & 255L) << 40
                  | ((long)var20[3] & 255L) << 32
                  | ((long)var20[4] & 255L) << 24
                  | ((long)var20[5] & 255L) << 16
                  | ((long)var20[6] & 255L) << 8
                  | (long)var20[7] & 255L;
               byte var76 = -1;

               while (true) {
                  long var81 = var60 ^ var7;
                  switch (var76) {
                     case 0:
                        var25[var46] = var81;
                        if (var14 >= var17) {
                           e = var18;
                           f = new Integer[21];
                           short var26 = 15624;
                           var10001 = var7 ^ 7223100420512809092L;
                           r = 6;
                           short var27 = 16985;
                           var10001 = var7 ^ 916314683655192540L;
                           d = 6144;
                           short var28 = 2931;
                           var10001 = var7 ^ 8313306940452583157L;
                           O = 32;
                           long var62 = 64272447473484L ^ var7;
                           byte var51 = -1;
                           i = var62;
                           P = G(var9, (char)var10, (short)var11);
                           Z = g(var12);
                           break label71;
                        }
                        break;
                     default:
                        var25[var46] = var81;
                        if (var14 < var17) {
                           continue label71;
                        }

                        var16 = "\"¦æÇÎ¶\u0090\u0010\u0088Hê\u0088\u0006ê\u0082]";
                        var17 = "\"¦æÇÎ¶\u0090\u0010\u0088Hê\u0088\u0006ê\u0082]".length();
                        var14 = 0;
                  }

                  int var47 = var14;
                  var14 += 8;
                  var20 = var16.substring(var47, var14).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var25 = var18;
                  var46 = var15++;
                  var60 = ((long)var20[0] & 255L) << 56
                     | ((long)var20[1] & 255L) << 48
                     | ((long)var20[2] & 255L) << 40
                     | ((long)var20[3] & 255L) << 32
                     | ((long)var20[4] & 255L) << 24
                     | ((long)var20[5] & 255L) << 16
                     | ((long)var20[6] & 255L) << 8
                     | (long)var20[7] & 255L;
                  var76 = 0;
               }
            }
         }

         var65 = var29;
         var10004 = var6;
         var10005 = var29[var6];
         switch (var6 % 7) {
            case 0:
               var10006 = 5;
               break;
            case 1:
               var10006 = 44;
               break;
            case 2:
               var10006 = 54;
               break;
            case 3:
               var10006 = 116;
               break;
            case 4:
               var10006 = 119;
               break;
            case 5:
               var10006 = 101;
               break;
            default:
               var10006 = 102;
         }
      }

      while (true) {
         var65[var10004] = (char)(var10005 ^ var10006);
         var6++;
         if (var32 == 0) {
            var10004 = var32;
            var65 = var53;
            var10005 = var53[var32];
            switch (var6 % 7) {
               case 0:
                  var10006 = 5;
                  break;
               case 1:
                  var10006 = 44;
                  break;
               case 2:
                  var10006 = 54;
                  break;
               case 3:
                  var10006 = 116;
                  break;
               case 4:
                  var10006 = 119;
                  break;
               case 5:
                  var10006 = 101;
                  break;
               default:
                  var10006 = 102;
            }
         } else {
            if (var32 <= var6) {
               String var72 = new String(var53).intern();
               byte var36 = -1;
               a = var72;
               long[] var4 = new long[21];
               int var1 = 0;
               String var2 = "WØì\u0017ä»±êÔYá\u00957ßcmË\u009dws¸åQ[½\bõ\u008aò¢í&þþj`\u001bZa i¯\u000bÕ#$\u00ad5Àg\u0082ö¿\u0012\u0085\u0013\u0006i\u0087ó\u0015¤\u0000\u0082,\u001f\u001d\u000b\u008d\nç(+\u0094q4\\\rÒ\u0015'/rÇ!öI©*{»hÓþ\u0013\u001a5¥õ\u0001¥î\u009d\u0096ßäûXÖw6Õä\u0099Ìí\u0095½çÜ)]q]24ÝÄÀÌáM\u0004Q@×OõÖíÇi\u0000j~,\u0001\u009e\u0085ØQ\u0007";
               int var3 = "WØì\u0017ä»±êÔYá\u00957ßcmË\u009dws¸åQ[½\bõ\u008aò¢í&þþj`\u001bZa i¯\u000bÕ#$\u00ad5Àg\u0082ö¿\u0012\u0085\u0013\u0006i\u0087ó\u0015¤\u0000\u0082,\u001f\u001d\u000b\u008d\nç(+\u0094q4\\\rÒ\u0015'/rÇ!öI©*{»hÓþ\u0013\u001a5¥õ\u0001¥î\u009d\u0096ßäûXÖw6Õä\u0099Ìí\u0095½çÜ)]q]24ÝÄÀÌáM\u0004Q@×OõÖíÇi\u0000j~,\u0001\u009e\u0085ØQ\u0007"
                  .length();
               int var0 = 0;

               label37:
               while (true) {
                  int var37 = var0;
                  var0 += 8;
                  byte[] var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var4;
                  int var38 = var1++;
                  long var57 = ((long)var5[0] & 255L) << 56
                     | ((long)var5[1] & 255L) << 48
                     | ((long)var5[2] & 255L) << 40
                     | ((long)var5[3] & 255L) << 32
                     | ((long)var5[4] & 255L) << 24
                     | ((long)var5[5] & 255L) << 16
                     | ((long)var5[6] & 255L) << 8
                     | (long)var5[7] & 255L;
                  byte var73 = -1;

                  while (true) {
                     long var79 = var57 ^ var7;
                     switch (var73) {
                        case 0:
                           var10000[var38] = var79;
                           if (var0 >= var3) {
                              e = var4;
                              f = new Integer[21];
                              short var22 = 15624;
                              var10001 = var7 ^ 7223100420512809092L;
                              r = 6;
                              short var23 = 16985;
                              var10001 = var7 ^ 916314683655192540L;
                              d = 6144;
                              short var24 = 2931;
                              var10001 = var7 ^ 8313306940452583157L;
                              O = 32;
                              long var59 = 64272447473484L ^ var7;
                              byte var43 = -1;
                              i = var59;
                              P = G(var9, (char)var10, (short)var11);
                              Z = g(var12);
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var38] = var79;
                           if (var0 < var3) {
                              continue label37;
                           }

                           var2 = "\"¦æÇÎ¶\u0090\u0010\u0088Hê\u0088\u0006ê\u0082]";
                           var3 = "\"¦æÇÎ¶\u0090\u0010\u0088Hê\u0088\u0006ê\u0082]".length();
                           var0 = 0;
                     }

                     int var39 = var0;
                     var0 += 8;
                     var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var4;
                     var38 = var1++;
                     var57 = ((long)var5[0] & 255L) << 56
                        | ((long)var5[1] & 255L) << 48
                        | ((long)var5[2] & 255L) << 40
                        | ((long)var5[3] & 255L) << 32
                        | ((long)var5[4] & 255L) << 24
                        | ((long)var5[5] & 255L) << 16
                        | ((long)var5[6] & 255L) << 8
                        | (long)var5[7] & 255L;
                     var73 = 0;
                  }
               }
            }

            var65 = var53;
            var10004 = var6;
            var10005 = var53[var6];
            switch (var6 % 7) {
               case 0:
                  var10006 = 5;
                  break;
               case 1:
                  var10006 = 44;
                  break;
               case 2:
                  var10006 = 54;
                  break;
               case 3:
                  var10006 = 116;
                  break;
               case 4:
                  var10006 = 119;
                  break;
               case 5:
                  var10006 = 101;
                  break;
               default:
                  var10006 = 102;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27719;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   static final class l {
      private final class_2339 N = new class_2339();
      private final class_2339 e = new class_2339();
      private double y;
      private static final long[] a;
      private static final Integer[] b;

      double distance() {
         return this.y;
      }

      int trace(class_638 var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, double var15, int var17) {
         long var18 = 19843227913835L;
         long var20 = var18 ^ 115738186202593L;
         int var22 = class_3532.method_15357(var2);
         int var23 = class_3532.method_15357(var4);
         int var24 = class_3532.method_15357(var6);
         int var25 = var8 > 0.0 ? 1 : -1;
         int var26 = var10 > 0.0 ? 1 : -1;
         int var27 = var12 > 0.0 ? 1 : -1;
         double var28 = var8 == 0.0 ? 1.0E30 : Math.abs(1.0 / var8);
         double var30 = var10 == 0.0 ? 1.0E30 : Math.abs(1.0 / var10);
         double var32 = var12 == 0.0 ? 1.0E30 : Math.abs(1.0 / var12);
         double var34 = var8 == 0.0 ? 1.0E30 : (var8 > 0.0 ? (double)(var22 + 1) - var2 : var2 - (double)var22) * var28;
         double var36 = var10 == 0.0 ? 1.0E30 : (var10 > 0.0 ? (double)(var23 + 1) - var4 : var4 - (double)var23) * var30;
         double var38 = var12 == 0.0 ? 1.0E30 : (var12 > 0.0 ? (double)(var24 + 1) - var6 : var6 - (double)var24) * var32;
         byte var40 = 1;
         double var41 = 0.0;
         int var43 = var1.method_31607();
         int var44 = var1.method_31600();
         this.e.method_10103(var22, var23, var24);
         this.y = 1.0E30;
         int var45 = 0;

         while (var45 < var17) {
            if (var34 < var36 && var34 < var38) {
               var22 += var25;
               var41 = var34;
               var34 += var28;
               var40 = 0;
            } else if (var36 < var38) {
               var23 += var26;
               var41 = var36;
               var36 += var30;
               var40 = 1;
            } else {
               var24 += var27;
               var41 = var38;
               var38 += var32;
               var40 = 2;
            }

            if (!(var41 > var15) && var23 >= var43 && var23 < var44) {
               this.N.method_10103(var22, var23, var24);
               if (var1.method_22340(this.N)) {
                  class_2680 var46 = var1.method_8320(this.N);
                  if (var46.method_26215() || !var46.method_51366() && var46.method_26227().method_15769()) {
                     this.e.method_10103(var22, var23, var24);
                     var45++;
                     continue;
                  }

                  this.y = var41;
                  return this.Q(var20, var1, var46, var40, var26, var41, var14, var15);
               }
            }
            break;
         }

         return -16777216;
      }

      private int Q(long var1, class_638 var3, class_2680 var4, int var5, int var6, double var7, float var9, double var10) {
         float var30 = 0.0F;
         byte var12;
         int var26;
         label49: {
            class_3620 var13 = var4.method_26205(var3, this.N);
            var12 = 0;
            class_3620 var10000 = var13;
            if (var12 == 0) {
               if (var13 == class_3620.field_16008) {
                  short var27 = 3913;
                  long var10001 = 7716032041436203176L ^ var1;
                  var26 = 8026746;
                  break label49;
               }

               var10000 = var13;
            }

            var26 = var10000.field_16011;
         }

         int var14 = var26;
         var26 = ((var4.method_26227().method_15769()) ? 1 : 0);
         short var35 = var12;
         if (var1 > 0L) {
            if (var12 == 0) {
               if (var26 == 0) {
                  short var29 = 8791;
                  long var36 = 2108353669645297073L ^ var1;
                  var14 = 3824262;
               }

               var26 = var5;
            }

            var35 = var12;
         }

         label42: {
            label52: {
               if (var1 >= 1L) {
                  if (var35 != 0) {
                     break label52;
                  }

                  var35 = 1;
               }

               if (var26 == var35) {
                  var30 = var6 < 0 ? 1.0F : 0.55F;
                  break label42;
               }

               var26 = var5;
            }

            var30 = var26 == 0 ? 0.78F : 0.68F;
         }

         float var15 = var30;
         float var16 = (float)var3.method_8314(class_1944.field_9284, this.e) / 15.0F;
         float var17 = (float)var3.method_8314(class_1944.field_9282, this.e) / 15.0F;
         float var18 = (float)var4.method_26213() / 15.0F;
         float var19 = Math.max(Math.max(var16 * (0.06F + 0.94F * var9), var17 * 0.92F), var18) + 0.03F;
         var19 = class_3532.method_15363(var19 * var15, 0.0F, 1.0F);
         var35 = 421;
         long var10002 = 1121260858947487296L ^ var1;
         var26 = var14 >> 16;
         var35 = 1984;
         var10002 = 518257014022488100L ^ var1;
         int var20 = Math.round((float)(var26 & 0xFF) * var19);
         var35 = 5816;
         var10002 = 5470179447405662559L ^ var1;
         var26 = var14 >> 8;
         var35 = 3164;
         var10002 = 2737954374701960127L ^ var1;
         int var21 = Math.round((float)(var26 & 0xFF) * var19);
         var35 = 3164;
         var10002 = 2737954374701960127L ^ var1;
         int var22 = Math.round((float)(var14 & 0xFF) * var19);
         float var23 = class_3532.method_15363((float)((var7 - var10 * 0.62) / (var10 * 0.38)), 0.0F, 1.0F);
         int var24 = Math.round(var23 * 255.0F);
         var35 = 7512;
         var10002 = 3947916278168443568L ^ var1;
         var26 = var24 << 24;
         short var48 = 926;
         long var10003 = 6503607235390194814L ^ var1;
         var26 |= var20 << 16;
         short var49 = 20156;
         var10003 = 900655800564222302L ^ var1;
         return var26 | var21 << 8 | var22;
      }

      static {
         _vf_static: {
         long var0 = 140658438158394L;
         long[] var6 = new long[9];
         int var3 = 0;
         String var4 = "q\u0098(YQÞÏÞ\u009a\rÐhHå9b\u0000ï\u0016\u0080 O\u0082æ°Z³/º\u009f@ðGËÜÐÆãKk®E\u008e\f\u009fÔMà\u0010\u00adN \u0015ê4\u0087";
         int var5 = "q\u0098(YQÞÏÞ\u009a\rÐhHå9b\u0000ï\u0016\u0080 O\u0082æ°Z³/º\u009f@ðGËÜÐÆãKk®E\u008e\f\u009fÔMà\u0010\u00adN \u0015ê4\u0087".length();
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
               long var13 = var10002 ^ var0;
               switch (var10003) {
                  case 0:
                     var10000[var10001] = var13;
                     if (var2 >= var5) {
                        a = var6;
                        b = new Integer[9];
                        break _vf_static;
                     }
                     break;
                  default:
                     var10000[var10001] = var13;
                     if (var2 < var5) {
                        continue label20;
                     }

                     var4 = "à\u0097\u0015·E\u0088Úç\u0086\u0001âáÂÿQ\u0018";
                     var5 = "à\u0097\u0015·E\u0088Úç\u0086\u0001âáÂÿQ\u0018".length();
                     var2 = 0;
               }

               int var10 = var2;
               var2 += 8;
               var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 29802;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
