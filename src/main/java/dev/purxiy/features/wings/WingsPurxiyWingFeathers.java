package dev.purxiy.features.wings;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalDouble;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class WingsPurxiyWingFeathers {
   static final int j;
   private static final int M;
   public static final class_2960 c;
   public static final class_2960 a;
   @Nullable
   private static CompletableFuture<int[][]> v;
   @Nullable
   private static WingsPurxiyWingFeathers.s Z;
   @Nullable
   private static WingsPurxiyWingFeathers.s R;
   @Nullable
   private static class_12137 t;
   private static boolean K;
   private static final WingsPurxiyWingFeathers.r G;
   private static final WingsPurxiyWingFeathers.r d;
   private static final WingsPurxiyWingFeathers.r Y;
   private static final WingsPurxiyWingFeathers.r V;
   private static final float[] f;
   private static final ExecutorService p;
   public static boolean C;
   private static final String[] b;
   private static final String[] e;
   private static final long[] g;
   private static final Integer[] h;

   private WingsPurxiyWingFeathers() {
   }

   public static void prepare() {
      long var0 = 127956599864849L;
      int var2 = (int)((var0 ^ 45015949463608L) >>> 56);
      long var3 = (var0 ^ 45015949463608L) << 8 >>> 8;
      if (v == null && Z == null && !K) {
         v = CompletableFuture.supplyAsync(() -> U((byte)var2, var3), p);
      }
   }

   public static boolean ready() {
      long var0 = 75409555792260L;
      int var2 = (int)((var0 ^ 26407737102253L) >>> 56);
      long var3 = (var0 ^ 26407737102253L) << 8 >>> 8;
      if (Z != null) {
         return true;
      } else if (K) {
         return false;
      } else if (v == null) {
         v = CompletableFuture.supplyAsync(() -> U((byte)var2, var3), p);
         return false;
      } else if (!v.isDone()) {
         return false;
      } else {
         try {
            int[][] var5 = v.join();
            GpuDevice var6 = RenderSystem.getDevice();
            if (t == null) {
               int var7 = Math.max(1, Math.min(8, var6.getMaxSupportedAnisotropy()));
               t = var6.createSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, var7, OptionalDouble.empty());
            }

            int var10 = -1480042440 - -((char)-17733);
            int var12 = 1480042440 - (char)-10433;
            Z = new WingsPurxiyWingFeathers.s("Purxiy wing feathers", var5[0], t);
            var10 = -1480042440 - -((char)-17731);
            var12 = -1480042440 - -((char)-1841);
            R = new WingsPurxiyWingFeathers.s("Purxiy wing glow", var5[1], t);
            class_310 var9 = class_310.method_1551();
            var9.method_1531().method_4616(c, Z);
            var9.method_1531().method_4616(a, R);
            return true;
         } catch (Exception var8) {
            RenderBridge.LOGGER.error("Purxiy wings: the feathers could not be made", var8);
            K = true;
            return false;
         }
      }
   }

   @Nullable
   static GpuTextureView view() {
      return Z == null ? null : Z.method_71659();
   }

   @Nullable
   static GpuTextureView glowView() {
      return R == null ? null : R.method_71659();
   }

   @Nullable
   static class_12137 sampler() {
      return t;
   }

   static void dump(Path var0) throws IOException {
      long var1 = 94720450309773L;
      int var3 = (int)((var1 ^ 11772283584676L) >>> 56);
      long var4 = (var1 ^ 11772283584676L) << 8 >>> 8;
      int[][] var6 = U((byte)var3, var4);
      Files.createDirectories(var0);
      String[] var10000 = new String[2];
      var10000[0] = "feathers.png";
      var10000[1] = "glow.png";
      String[] var7 = var10000;

      for (int var8 = 0; var8 < 2; var8++) {
         class_1011 var9 = new class_1011(1024, 1024, false);

         try {
            for (int var10 = 0; var10 < 1024; var10++) {
               for (int var11 = 0; var11 < 1024; var11++) {
                  var9.method_61941(var11, var10, var6[var8][var10 * 1024 + var11]);
               }
            }

            var9.method_4314(var0.resolve(var7[var8]));
         } catch (Throwable var13) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }

            throw var13;
         }

         var9.close();
      }
   }

   private static int[][] U(byte var0, long var1) {
      long var3 = (long)var0 << 56 | var1 << 8 >>> 8;
      long var10001 = var3 ^ 117060682523893L;
      int var5 = (int)((var3 ^ 117060682523893L) >>> 48);
      int var6 = (int)((var3 ^ 117060682523893L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var3 ^ 59674829534062L;
      var10001 = var3 ^ 92201411009732L;
      int var10 = (int)((var3 ^ 92201411009732L) >>> 48);
      int var11 = (int)((var3 ^ 92201411009732L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      var10001 = var3 ^ 90898193115367L;
      int var13 = (int)((var3 ^ 90898193115367L) >>> 32);
      int var14 = (int)((var3 ^ 90898193115367L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      int[] var16 = new int[a(28690, 7819682653221457538L ^ var3)];
      int[] var17 = new int[a(1393, 3502899095221271551L ^ var3)];
      A(var16, var17, (short)var10, WingsPurxiyWingFeathers.Inner_f.g, (short)var11, var12, G);
      A(var16, var17, (short)var10, WingsPurxiyWingFeathers.Inner_f.H, (short)var11, var12, d);
      A(var16, var17, (short)var10, WingsPurxiyWingFeathers.Inner_f.L, (short)var11, var12, Y);
      A(var16, var17, (short)var10, WingsPurxiyWingFeathers.Inner_f.i, (short)var11, var12, V);
      S(var16, (char)var5, var6, (short)var7, var17, WingsPurxiyWingFeathers.Inner_f.Y);
      O(var13, var16, (char)var14, var17, WingsPurxiyWingFeathers.Inner_f.d, (char)var15);
      R(var16, var17, WingsPurxiyWingFeathers.Inner_f.Z, var8, true);
      R(var16, var17, WingsPurxiyWingFeathers.Inner_f.w, var8, false);
      return new int[][]{var16, var17};
   }

   private static void A(int[] var0, int[] var1, short var2, WingsPurxiyWingFeathers.Inner_f var3, short var4, int var5, WingsPurxiyWingFeathers.r var6) {
      long var7 = (long)var2 << 48 | (long)var4 << 48 >>> 16 | (long)var5 << 32 >>> 32;
      long var9 = var7 ^ 47222358249419L;
      long var11 = var7 ^ 56301382058006L;
      int var14 = Math.round(var3.E * 1024.0F);
      int var15 = Math.round(var3.T * 1024.0F);
      int var16 = Math.round((var3.m - var3.E) * 1024.0F);
      int var17 = Math.round((var3.A - var3.T) * 1024.0F);
      float var18 = 0.09F;
      boolean var13 = false;
      float var19 = 0.02F;
      float var20 = 2.0F / ((float)var16 * (1.0F - 2.0F * var18));
      float var21 = 1.0F / ((float)var17 * (1.0F - 2.0F * var19));
      int var22 = 0;

      while (var22 < var17) {
         float var23 = 1.0F - (((float)var22 + 0.5F) / (float)var17 - var19) / (1.0F - 2.0F * var19);
         int var24 = 0;

         boolean var10000;
         label32: {
            while (true) {
               if (var24 < var16) {
                  float var25 = (((float)var24 + 0.5F) / (float)var16 - var18) / (1.0F - 2.0F * var18) * 2.0F - 1.0F;
                  var10000 = var13;
                  if (var2 < 0) {
                     break label32;
                  }

                  float[] var26 = J(var25, var23, var6, var11, var20, var21);
                  int var27 = (var15 + var22) * a(14577, 4163537603453426342L ^ var7) + var14 + var24;
                  if (var13) {
                     break;
                  }

                  var0[var27] = M(var26[1], var26[0], var9);
                  var1[var27] = M(1.0F, var26[2], var9);
                  var24++;
                  if (!var13) {
                     continue;
                  }
               }

               if (var2 >= 0) {
                  var22++;
               }
               break;
            }

            var10000 = var13;
         }

         if (var10000) {
            break;
         }
      }
   }

   private static float[] J(float var0, float var1, WingsPurxiyWingFeathers.r var2, long var3, float var5, float var6) {
      float var57 = 0.0F;
      int var58 = 0;
      int var70 = 0;
      float var60 = 0.0F;
      float var71 = 0.0F;
      float var77 = 0.0F;
      float var63 = 0.0F;
      float var80 = 0.0F;
      float var84 = 0.0F;
      long var7 = var3 ^ 97627551304366L;
      long var10001 = var3 ^ 119043476201049L;
      int var9 = (int)((var3 ^ 119043476201049L) >>> 32);
      int var10 = (int)((var3 ^ 119043476201049L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      var10001 = var3 ^ 111734783176198L;
      int var12 = (int)((var3 ^ 111734783176198L) >>> 32);
      int var13 = (int)((var3 ^ 111734783176198L) << 32 >>> 56);
      int var14 = (int)(var10001 << 40 >>> 40);
      float[] var17 = f;
      boolean var16 = false;
      float[] var10000 = var17;
      if (!var16) {
         float var79 = 0.0F;
         Object var66 = null;
         float var55 = 0.0F;
         label259: {
            var17[0] = 0.0F;
            var17[1] = 0.0F;
            var17[2] = 0.0F;
            float var52 = var1;
            if (var3 > 1L) {
               if (var1 < -0.01F) {
                  break label259;
               }

               var52 = var1;
            }

            if (!var16) {
               float var68 = 1.01F;
               if (var3 > 0L) {
                  if (var52 > 1.01F) {
                     break label259;
                  }

                  var52 = var2.o * var1;
                  var68 = var1;
               }

               var52 *= var68;
            }

            float var18 = var52;
            float var19 = var0 - var18;
            float var85;
            int var53 = (var85 = var19 - 0.0F) == 0.0F ? 0 : (var85 < 0.0F ? -1 : 1);
            if (!var16) {
               var53 = var53 < 0 ? 1 : 0;
            }

            int var20 = var53;
            float var21 = Math.max(0.0F, Math.min(1.0F, (var1 - var2.K) / 0.1F));
            var21 = var21 * var21 * (3.0F - 2.0F * var21);
            float var22 = 1.0F;
            float var86;
            int var54 = (var86 = var1 - var2.N) == 0.0F ? 0 : (var86 < 0.0F ? -1 : 1);
            if (!var16) {
               if (var54 > 0) {
                  float var23 = Math.min(1.0F, (var1 - var2.N) / (1.0F - var2.N));
                  var22 = (float)Math.pow(Math.max(0.0, 1.0 - Math.pow((double)var23, (double)var2.C)), (double)(1.0F / var2.C));
               }

               var54 = var20;
            }

            int var25;
            float var26;
            float var44;
            int var81;
            int var10002;
            label235: {
               var44 = (var54 != 0 ? var2.q : var2.j) * var21 * var22;
               float var24 = var1 * var2.g - Math.abs(var19) * var2.c * var2.g * 0.32F;
               var25 = (int)Math.floor((double)var24);
               var26 = var24 - (float)var25;
               var55 = 1.0F + 0.025F * (float)Math.sin((double)var24 * Math.PI * 2.0);
               var10002 = var25;
               var81 = 7088;
               if (var3 >= 0L) {
                  var81 = a(7088, 5306546175046842848L ^ var3);
                  if (var16) {
                     break label235;
                  }

                  var10002 = var25 * var81;
                  var81 = var20;
               }

               var81 = var81 != 0 ? 1 : 0;
            }

            float var28;
            label229: {
               float var27 = var55 + 0.03F * (o(var10002 + var81, var7, var2.h) - 0.5F);
               var44 *= var27;
               var28 = Math.abs(var19);
               float var56 = var44;
               if (!var16) {
                  float var69 = 0.0F;
                  if (var3 > 0L) {
                     if (var44 <= 0.0F) {
                        var57 = 0.0F;
                        break label229;
                     }

                     var56 = (var44 - var28) / (var5 * 1.6F);
                     var69 = 0.5F;
                  }

                  var56 += var69;
               }

               float var15 = var56;
               var57 = K(var9, var15, (char)var10, var11);
            }

            float var29;
            float var30;
            label221: {
               var29 = var57;
               var30 = 0.0F;
               var58 = var25;
               if (var3 > 1L) {
                  var70 = ((a(420, 5653130042826744831L ^ var3)));
                  if (var16) {
                     break label221;
                  }

                  var58 = var25 * var70;
               }

               var70 = ((var20 != 0 ? 5 : 0));
            }

            label215: {
               label214: {
                  label213: {
                     label260: {
                        int var59 = var58 + var70;
                        if (var3 >= 0L) {
                           var60 = o(var59, var7, var2.h + 3);
                           if (var16) {
                              break label215;
                           }

                           var71 = var2.i;
                           if (var3 < 1L) {
                              break label260;
                           }

                           float var87;
                           var59 = (var87 = var60 - var2.i) == 0.0F ? 0 : (var87 < 0.0F ? -1 : 1);
                        }

                        if (var59 < 0) {
                           var60 = var1;
                           var71 = var2.K;
                           if (var3 > 0L) {
                              if (var16) {
                                 break label214;
                              }

                              var77 = 0.12F;
                              if (var3 < 0L) {
                                 break label213;
                              }

                              var71 = var2.K + 0.12F;
                           }

                           if (var1 > var71) {
                              var60 = var1;
                              if (var16) {
                                 break label215;
                              }

                              var71 = 0.92F;
                              if (var3 < 1L) {
                                 break label260;
                              }

                              if (var1 < 0.92F) {
                                 float var31 = K(var9, (var28 / Math.max(var44, 1.0E-4F) - 0.42F) / 0.3F, (char)var10, var11);
                                 var30 = K(var9, 1.0F - Math.min(var26, 1.0F - var26) / 0.16F, (char)var10, var11) * var31;
                              }
                           }
                        }

                        var60 = var29;
                        var71 = 1.0F;
                     }

                     var77 = var30;
                  }

                  var71 -= var77;
               }

               var60 *= var71;
            }

            float var46 = var60;
            float var32 = var2.K + var2.T;
            float var61 = var1;
            if (!var16) {
               float var72 = var32;
               if (var3 > 0L) {
                  if (var1 < var32) {
                     float var62 = 0.0F;
                     float var33;
                     label181: {
                        var33 = K(var9, (var1 - var2.K) / var2.T, (char)var10, var11);
                        var62 = 0.4F + 0.6F * var33;
                        var10002 = var25;
                        if (var3 >= 1L) {
                           var81 = 3;
                           if (var16) {
                              break label181;
                           }

                           var10002 = var25 * 3;
                        }

                        var81 = var20 != 0 ? 1 : 0;
                     }

                     float var34 = var62 + 0.3F * (o(var10002 + var81, var7, var2.h + a(9019, 8558403208126972261L ^ var3)) - 0.5F) * (1.0F - var33);
                     var46 *= K(var9, var34, (char)var10, var11);
                  }

                  var61 = 0.045F * (1.0F - 0.75F * var1);
                  var72 = var5 * 0.5F;
               }

               var61 += var72;
            }

            float var47;
            var47 = var61;
            var63 = var1;
            label173:
            if (!var16) {
               float var73 = 0.985F;
               if (var3 > 0L) {
                  if (!(var1 <= 0.985F)) {
                     var63 = 0.0F;
                     break label173;
                  }

                  var63 = (var47 - var28) / (var5 * 1.2F);
                  var73 = 0.5F;
               }

               var63 = K(var9, var63 + var73, (char)var10, var11);
            }

            float var48 = var63;
            float var64 = var1;
            if (!var16) {
               float var74 = var2.K;
               if (var3 > 0L) {
                  if (var1 < var2.K) {
                     var48 *= K(var9, var1 / var2.K * 1.5F, (char)var10, var11);
                  }

                  var64 = var46;
                  var74 = var48;
               }

               var64 = Math.max(var64, var74);
            }

            float var35 = var64;
            float var65 = var35;
            boolean var75 = var16;
            if (var3 >= 1L) {
               if (!var16) {
                  if (var35 <= 0.0F) {
                     return var17;
                  }

                  var65 = var44;
               }

               var75 = var16;
            }

            label163:
            if (!var75) {
               float var76 = 0.0F;
               if (var3 >= 0L) {
                  if (!(var65 > 0.0F)) {
                     var65 = 1.0F;
                     break label163;
                  }

                  var65 = var28;
                  var76 = var44;
               }

               var65 = K(var9, var65 / var76, (char)var10, var11);
            }

            float var36;
            int var10004;
            label156: {
               var36 = var65;
               float var37 = 0.5F + 0.5F * (float)Math.cos((double)var26 * Math.PI * 2.0);
               var66 = 0.93F + 0.07F * (float)Math.sqrt((double)(1.0F - var36));
               var79 = 0.08F * var37 * (0.3F + 0.7F * var36);
               var10004 = var25;
               if (var3 > 0L) {
                  if (var16) {
                     break label156;
                  }

                  float var88;
                  var10004 = (var88 = o(var25, var7, var2.h + a(909, 1711459388698845663L ^ var3)) - 0.12F) == 0.0F ? 0 : (var88 < 0.0F ? -1 : 1);
               }

               var10004 = var10004 < 0 ? 1 : 0;
            }

            label265: {
               float var38 = ((Number)var66).floatValue()
                  - var2.y * (var79 + 0.04F * (float)var10004)
                  - (0.05F + 0.06F * var2.y) * l((var36 - 0.72F) / 0.28F, var12, (byte)var13, var14);
               float var39 = K(var9, 1.0F - Math.abs(var28 - var47 * 2.2F) / (var47 * 1.4F), (char)var10, var11);
               var38 -= 0.06F * var39 * (1.0F - var1);
               var38 = var38 * (1.0F - var48) + 1.0F * var48;
               var38 -= 0.05F * (1.0F - var36) * K(var9, (0.4F - var1) / 0.4F, (char)var10, var11);
               var17[0] = K(var9, var35, (char)var10, var11);
               var17[1] = K(var9, var38, (char)var10, var11);
               float var40 = l((var36 - 0.42F) / 0.5F, var12, (byte)var13, var14) * var46;
               float var41 = K(var9, (var1 - 0.7F) / 0.3F, (char)var10, var11) * var46 * 0.7F;
               float var42 = var48 * 0.75F * (1.0F - 0.35F * var1);
               var80 = var40;
               float var83 = 0.9F;
               if (var3 > 0L) {
                  var80 = var40 * 0.9F;
                  var84 = var41;
                  if (var16) {
                     break label265;
                  }

                  var80 = Math.max(Math.max(var80, var41), var42);
                  var83 = var1;
               }

               if (var3 > 1L) {
                  if (!(var83 < var32)) {
                     var84 = 1.0F;
                     break label265;
                  }

                  var83 = (var1 - var2.K) / var2.T;
               }

               var84 = K(var9, var83, (char)var10, var11);
            }

            var17[2] = K(var9, var80 * var84, (char)var10, var11);
            return var17;
         }

         var10000 = var17;
      }

      return var10000;
   }

   private static void S(int[] var0, char var1, int var2, short var3, int[] var4, WingsPurxiyWingFeathers.Inner_f var5) {
      long var6 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var8 = var6 ^ 21297935185914L;
      long var10001 = var6 ^ 113096551278206L;
      int var10 = (int)((var6 ^ 113096551278206L) >>> 32);
      int var11 = (int)((var6 ^ 113096551278206L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      var10001 = var6 ^ 122079744644641L;
      int var13 = (int)((var6 ^ 122079744644641L) >>> 32);
      int var14 = (int)((var6 ^ 122079744644641L) << 32 >>> 56);
      int var15 = (int)(var10001 << 40 >>> 40);
      int var17 = Math.round(var5.E * 1024.0F);
      int var18 = Math.round(var5.T * 1024.0F);
      int var19 = Math.round((var5.m - var5.E) * 1024.0F);
      int var20 = Math.round((var5.A - var5.T) * 1024.0F);
      int var21 = 0;
      byte var16 = 0;

      while (var21 < var20) {
         float var10000 = 1.0F;
         float var40 = ((float)var21 + 0.5F) / (float)var20;

         label39:
         while (true) {
            float var22 = var10000 - var40;

            do {
               int var23 = 0;

               while (var23 < var19) {
                  float var24 = ((float)var23 + 0.5F) / (float)var19 * 2.0F - 1.0F;
                  float var25 = (var22 - 0.52F) / 0.44F;
                  float var26 = var24 / (0.8F * (0.7F + 0.3F * l(var22 * 2.2F, var13, (byte)var14, var15)));
                  float var27 = (float)Math.hypot((double)var26, (double)var25);
                  float var28 = (float)Math.atan2((double)var25, (double)var26);
                  float var29 = 0.05F * (float)Math.sin((double)(var28 * 9.0F + 0.7F)) + 0.03F * (float)Math.sin((double)(var28 * 17.0F + 2.1F));
                  float var30 = l((1.0F + var29 - var27) / 0.28F, var13, (byte)var14, var15);
                  float var31 = 0.5F + 0.5F * (float)Math.cos((double)(var28 * 46.0F));
                  float var41 = (0.03F - Math.abs(var24)) / 0.02F;
                  int var38 = var10;
                  int var10002 = (char)var11;
                  int var10003 = var12;

                  float var32;
                  int var35;
                  do {
                     var32 = K(var38, var41, (char)var10002, var10003)
                        * K(var10, (var22 - 0.12F) / 0.15F, (char)var11, var12)
                        * K(var10, (0.75F - var22) / 0.1F, (char)var11, var12);
                     float var33 = Math.max(var30 * (0.9F - 0.12F * var31 * K(var10, var27, (char)var11, var12)), var32 * 0.6F);
                     var10000 = 0.95F + 0.05F * (1.0F - var27);
                     var40 = 0.05F * var31 * var27;
                     if (var16 != 0) {
                        continue label39;
                     }

                     float var34 = var10000 - var40 - 0.07F * l((var27 - 0.7F) / 0.3F, var13, (byte)var14, var15);
                     var38 = var16;
                     var34 = Math.max(var34, var32);
                     var35 = (var18 + var21) * a(14577, 4163545729533305495L ^ var6) + var17 + var23;
                     var0[var35] = M(K(var10, var34, (char)var11, var12), K(var10, var33, (char)var11, var12), var8);
                     var41 = (var27 - 0.5F) / 0.45F;
                     var10002 = var13;
                     var10003 = (byte)var14;
                  } while (var2 < 0);

                  float var36 = l(var41, var13, (byte)var14, var15) * var30 * 0.75F + var32 * 0.3F;
                  var4[var35] = M(1.0F, K(var10, var36, (char)var11, var12), var8);
                  var23++;
                  if (var16 != 0) {
                     break;
                  }
               }
            } while (var2 < 0);

            var21++;
            if (var16 != 0) {
               return;
            }
            break;
         }
      }
   }

   private static void O(int var0, int[] var1, char var2, int[] var3, WingsPurxiyWingFeathers.Inner_f var4, char var5) {
      long var6 = (long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var8 = var6 ^ 47839446612968L;
      long var10001 = var6 ^ 103357937576556L;
      int var10 = (int)((var6 ^ 103357937576556L) >>> 32);
      int var11 = (int)((var6 ^ 103357937576556L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      int var14 = Math.round(var4.E * 1024.0F);
      int var15 = Math.round(var4.T * 1024.0F);
      int var16 = Math.round((var4.m - var4.E) * 1024.0F);
      int var17 = Math.round((var4.A - var4.T) * 1024.0F);
      boolean var13 = false;
      int var18 = 0;

      label41:
      while (var18 < var17) {
         float var10000 = ((float)var18 + 0.5F) / (float)var17;
         float var29 = 2.0F;

         label39:
         while (true) {
            var10000 *= var29;
            float var30 = 1.0F;

            label37:
            while (true) {
               float var19 = var10000 - var30;

               do {
                  int var20 = 0;

                  while (var20 < var16) {
                     float var21 = ((float)var20 + 0.5F) / (float)var16 * 2.0F - 1.0F;
                     float var22 = (float)Math.hypot((double)var21, (double)var19);
                     float var23 = (float)Math.exp((double)(-var22 * var22 / 0.018F));
                     float var24 = (float)Math.exp((double)(-var22 * var22 / 0.12F)) * 0.35F;
                     float var25 = (float)(
                        Math.exp((double)(-var21 * var21 / 0.0012F)) * Math.exp((double)(-var19 * var19 / 0.25F))
                           + Math.exp((double)(-var19 * var19 / 0.0012F)) * Math.exp((double)(-var21 * var21 / 0.25F))
                     );
                     var10000 = var23;
                     var30 = var24;
                     if (var13) {
                        continue label37;
                     }

                     var10000 = var23 + var24 + var25 * 0.8F;
                     var29 = 1.0F;
                     if (var2 <= 0) {
                        continue label39;
                     }

                     float var26 = K(var10, var10000 * K(var10, (1.0F - var22) / 0.15F, (char)var11, var12), (char)var11, var12);
                     int var27 = (var15 + var18) * a(23095, 4999852767891606614L ^ var6) + var14 + var20;
                     var1[var27] = M(1.0F, var26, var8);
                     var3[var27] = M(1.0F, var26, var8);
                     var20++;
                     if (var13) {
                        break;
                     }
                  }
               } while (var2 <= 0);

               var18++;
               if (var13) {
                  return;
               }
               continue label41;
            }
         }
      }
   }
   private static void R(int[] var0, int[] var1, WingsPurxiyWingFeathers.Inner_f var2, long var3, boolean var5) {
      float var52 = 0.0F;
      byte var54 = 0;
      long var10001 = var3 ^ 114495644841197L;
      int var6 = (int)((var3 ^ 114495644841197L) >>> 48);
      int var7 = (int)((var3 ^ 114495644841197L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var3 ^ 87341360111713L;
      var10001 = var3 ^ 64790229791205L;
      int var11 = (int)((var3 ^ 64790229791205L) >>> 32);
      int var12 = (int)((var3 ^ 64790229791205L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      int var15 = Math.round(var2.E * 1024.0F);
      int var16 = Math.round(var2.T * 1024.0F);
      int var17 = Math.round((var2.m - var2.E) * 1024.0F);
      int var18 = Math.round((var2.A - var2.T) * 1024.0F);
      float var19 = 1.0F / (float)var17;
      int var20 = 0;
      byte var14 = 0;

      label177:
      while (true) {
         int var10000 = var20;

         label175:
         while (true) {
            float var51;
            int var60;
            if (var10000 < var18) {
               var51 = 1.0F;
               var60 = var20;
            } else {
               if (var3 > 1L) {
                  return;
               }

               var51 = 1.0F;
               var60 = var20;
            }

            label173:
            while (true) {
               float var21 = var51 - ((float)var60 + 0.5F) / (float)var18;
               int var22 = 0;

               label169:
               do {
                  while (var22 < var17) {
                     var10000 = var22;
                     if (var14 != 0) {
                        continue label175;
                     }

                     float var23 = ((float)var22 + 0.5F) / (float)var17;
                     float var24 = var23 - 0.04F;
                     float var25 = var21 - 0.04F;
                     float var26 = (float)Math.hypot((double)var24, (double)var25);
                     float var27 = (float)Math.atan2((double)var25, (double)var24);
                     var51 = (var27 - 0.02F) / 1.5307964F;
                     var60 = var11;
                     if (var3 <= 1L) {
                        continue label173;
                     }

                     float var28;
                     float var29;
                     label133: {
                        label132: {
                           var28 = K(var11, var51, (char)var12, var13);
                           if (var5) {
                              var29 = 0.93F * (float)Math.pow(Math.sin(Math.PI * Math.pow((double)var28, 0.8F)), 0.55F) + 0.02F;
                              if (var3 <= 0L) {
                                 break label133;
                              }

                              var29 *= 0.78F + 0.22F * (float)Math.pow((double)var28, 0.4F);
                              if (var14 == 0) {
                                 break label132;
                              }
                           }

                           var29 = 0.86F * (float)Math.pow(Math.sin(Math.PI * (double)var28), 0.45F) * (1.05F - 0.25F * var28);
                        }

                        var29 += 0.012F * (float)Math.sin((double)(var28 * 34.0F));
                     }

                     float var30;
                     float var31;
                     var30 = (var29 - var26) / Math.max(var29, 0.01F);
                     var31 = K(var11, (var29 - var26) / (var19 * 2.5F) + 0.5F, (char)var12, var13);
                     var52 = var31;
                     label164:
                     if (var14 == 0) {
                        float var63;
                        var10000 = (var63 = var31 - 0.0F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1);
                        if (var3 > 0L) {
                           if (var10000 > 0) {
                              var52 = 0.0F;
                              break label164;
                           }

                           var10000 = var14;
                        }

                        if (var10000 == 0) {
                           var22++;
                           var54 = var14;
                           break;
                        }

                        var52 = 0.0F;
                     }

                     float var32 = var52;
                     var10000 = ((var5) ? 1 : 0);
                     if (var14 == 0) {
                        var10000 = var5 ? a(31436, 8933360981900998463L ^ var3) : 5;
                     }

                     int var33 = var10000;
                     int var34 = 0;

                     while (var34 < var33) {
                        float var35 = 0.12F + ((float)var34 + 0.5F) / (float)var33 * 1.3307964F;
                        byte var56 = var14;
                        var35 += 0.06F * (float)Math.sin((double)(var26 * 6.0F + (float)var34));
                        float var36 = Math.abs(f((short)var6, var7, var27 - var35, (char)var8)) * var26;
                        if (var3 >= 1L) {
                           label152:
                           if (var14 == 0) {
                              var54 = var14;
                              if (var3 < 0L) {
                                 continue label169;
                              }

                              if (var14 != 0) {
                                 var54 = var14;
                                 continue label169;
                              }

                              float var57 = var32;
                              if (var3 >= 0L) {
                                 var32 = Math.max(var32, K(var11, 1.0F - var36 / (0.0045F + 0.004F * (1.0F - var26)), (char)var12, var13));
                                 if (!(var26 > 0.45F)) {
                                    var34++;
                                    var56 = var14;
                                    break label152;
                                 }

                                 var57 = var35;
                              }

                              int var10002 = var34;
                              if (var3 > 1L) {
                                 if (var14 == 0) {
                                    var10002 = var34 % 2 == 0 ? 1 : -1;
                                 }
                              } else {
                                 var10002 = var34 == 0 ? 1 : -1;
                              }

                              float var37 = var57 + 0.09F * (float)var10002 * K(var11, (var26 - 0.45F) * 3.0F, (char)var12, var13);
                              float var38 = Math.abs(f((short)var6, var7, var27 - var37, (char)var8)) * var26;
                              var32 = Math.max(var32, 0.8F * K(var11, 1.0F - var38 / 0.004F, (char)var12, var13));
                              var34++;
                              var56 = var14;
                           } else {
                              var56 = var14;
                           }
                        }

                        if (var56 != 0) {
                           break;
                        }
                     }

                     float var43 = K(var11, 1.0F - var30 / 0.07F, (char)var12, var13);
                     float var45 = 0.0F;
                     float var46 = var30 - 0.12F;
                     float var58 = Math.abs(var46);
                     if (var3 >= 1L) {
                        if (var14 == 0) {
                           float var61 = 0.05F;
                           if (var3 >= 1L) {
                              if (var58 < 0.05F) {
                                 int var62 = ((var5) ? 1 : 0);
                                 if (var14 == 0) {
                                    var62 = var5 ? a(20180, 6098674763909890869L ^ var3) : a(5104, 1180140520049532418L ^ var3);
                                 }

                                 float var47 = var28 * (float)var62;
                                 float var49 = var47 - (float)Math.floor((double)var47) - 0.5F;
                                 var45 = K(var11, 1.0F - (var49 * var49 * 16.0F + var46 * var46 * 900.0F), (char)var12, var13);
                              }

                              var58 = 0.55F + 0.25F * K(var11, 1.0F - var26, (char)var12, var13);
                              var61 = 0.08F * (float)Math.sin((double)(var27 * 40.0F + var26 * 20.0F)) * (1.0F - var43);
                           }

                           var58 += var61;
                        }

                        float var48 = var58;
                        float var50 = K(var11, Math.max(var48 * var31, Math.max(var32, var43) * var31), (char)var12, var13);
                        float var39 = K(var11, 0.92F - 0.35F * var43 + 0.1F * var32, (char)var12, var13);
                        int var40 = (var16 + var20) * a(14577, 4163506358920901900L ^ var3) + var15 + var22;
                        var0[var40] = M(var39, var50, var9);
                        float var41 = K(var11, Math.max(var32, Math.max(var45, var43 * 0.9F)) * var31, (char)var12, var13);
                        var1[var40] = M(1.0F, var41, var9);
                        var22++;
                        var54 = var14;
                        break;
                     }

                     var21 = var58;
                     var22 = 0;
                  }
                  break;
               } while (var54 == 0);

               if (var3 < 0L) {
                  return;
               }

               var20++;
               if (var14 == 0) {
                  continue label177;
               }

               if (var3 > 1L) {
                  return;
               }

               var51 = 1.0F;
               var60 = var20;
            }
         }
      }
   }

   private static int[] Y(char var0, int var1, short var2, int[] var3, int var4) {
      float var20 = 0.0F;
      long var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48;
      int var8 = var4 / 2;
      int[] var9 = new int[var8 * var8];
      int var10 = 0;
      byte var7 = 0;

      while (var10 < var8) {
         int var11 = 0;

         int var10000;
         label76: {
            while (true) {
               if (var11 < var8) {
                  float var12 = 0.0F;
                  var10000 = var7;
                  if (var1 < 0) {
                     break label76;
                  }

                  if (var7 != 0) {
                     break;
                  }

                  float var13 = 0.0F;
                  float var14 = 0.0F;
                  float var15 = 0.0F;
                  int var16 = 0;

                  label70: {
                     label69: {
                        label85: {
                           label67: {
                              float var10001;
                              while (true) {
                                 if (var16 < 4) {
                                    int var17 = var3[(var10 * 2 + (var16 >> 1)) * var4 + var11 * 2 + (var16 & 1)];
                                    var10000 = var17;
                                    if (var0 < 0) {
                                       break label67;
                                    }

                                    float var18 = (float)(var17 >>> a(25698, 8672461005416767608L ^ var5)) / 255.0F;
                                    var12 += var18;
                                    var13 += (float)(var17 >> a(26102, 1205398937593258467L ^ var5) & a(22213, 4926927304885342940L ^ var5)) * var18;
                                    var20 = var14;
                                    var10001 = (float)(var17 >> a(5104, 1180168160640456674L ^ var5) & a(10575, 8433384196425313616L ^ var5));
                                    if (var7 != 0) {
                                       break;
                                    }

                                    var14 += var10001 * var18;
                                    var15 += (float)(var17 & a(10575, 8433384196425313616L ^ var5)) * var18;
                                    var16++;
                                    if (var7 == 0) {
                                       continue;
                                    }
                                 }

                                 if (var0 < 0) {
                                    break label85;
                                 }

                                 var20 = var12;
                                 var10001 = 0.0F;
                                 break;
                              }

                              float var21;
                              var10000 = (var21 = var20 - var10001) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                           }

                           if (var0 >= 0) {
                              if (var10000 > 0) {
                                 break label85;
                              }

                              var9[var10 * var8 + var11] = a(28448, 4596289302395497275L ^ var5);
                              if (var2 >= 0) {
                                 break label70;
                              }

                              var10000 = var7;
                           }

                           if (var10000 == 0) {
                              break label69;
                           }
                        }

                        var9[var10 * var8 + var11] = Math.round(var12 / 4.0F * 255.0F) << a(25698, 8672461005416767608L ^ var5)
                           | Math.round(var13 / var12) << a(26102, 1205398937593258467L ^ var5)
                           | Math.round(var14 / var12) << a(5104, 1180168160640456674L ^ var5)
                           | Math.round(var15 / var12);
                     }

                     var11++;
                  }

                  if (var7 == 0) {
                     continue;
                  }
               }

               if (var0 >= 0) {
                  var10++;
               }
               break;
            }

            var10000 = var7;
         }

         if (var10000 != 0) {
            break;
         }
      }

      return var9;
   }

   private static int M(float var0, float var1, long var2) {
      long var10001 = var2 ^ 129203758420356L;
      int var4 = (int)((var2 ^ 129203758420356L) >>> 32);
      int var5 = (int)((var2 ^ 129203758420356L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      int var8 = Math.round(K(var4, var0, (char)var5, var6) * 255.0F);
      boolean var7 = false;
      int var9 = Math.round(K(var4, var1, (char)var5, var6) * 255.0F);
      int var10000 = var9;
      if (!var7) {
         if (var9 == 0) {
            return a(10082, 3665093111290301160L ^ var2);
         }

         var10000 = var9 << a(26846, 2750608157249127752L ^ var2)
            | var8 << a(23563, 2849929630857785740L ^ var2)
            | var8 << a(13918, 7439767060257119179L ^ var2)
            | var8;
      }

      return var10000;
   }

   private static float K(int var0, float var1, char var2, int var3) {
      boolean var6 = false;
      return var1 < 0.0F ? 0.0F : Math.min(var1, 1.0F);
   }

   private static float l(float var0, int var1, byte var2, int var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40;
      long var10001 = var4 ^ 10839156584543L;
      int var6 = (int)((var4 ^ 10839156584543L) >>> 32);
      int var7 = (int)((var4 ^ 10839156584543L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      float var9 = K(var6, var0, (char)var7, var8);
      return var9 * var9 * (3.0F - 2.0F * var9);
   }

   private static float f(short var0, int var1, float var2, char var3) {
      float var10000;
      float var10001;
      label33: {
         float var7 = (float) (Math.PI * 2);
         boolean var6 = false;
         var10000 = var2;
         if (!var6) {
            var10001 = var7;
            if (var3 < 0) {
               break label33;
            }

            var2 %= var7;
            if ((double)var2 > Math.PI) {
               var10000 = var2;
               var10001 = var7;
               break label33;
            }

            var10000 = var2;
         }

         if (!var6) {
            var10000 = (double)var10000 < -Math.PI ? var2 + var7 : var2;
         }

         return var10000;
      }

      var10000 -= var10001;
      return var10000;
   }

   private static float o(int var0, long var1, int var3) {
      int var4 = var0 * a(10277, 8202979199519506635L ^ var1) + var3 * a(11524, 5515462175772493294L ^ var1);
      var4 ^= var4 >>> a(30198, 2417659474766601485L ^ var1);
      var4 *= a(22243, 743546133570403841L ^ var1);
      var4 ^= var4 >>> a(25829, 6895378492951366682L ^ var1);
      var4 *= a(19144, 4514229781471240748L ^ var1);
      var4 ^= var4 >>> a(17327, 7612991741582584652L ^ var1);
      return (float)(var4 & a(3809, 2970121985588880921L ^ var1)) / 65535.0F;
   }

   static void release() {
      long var0 = 136745381592357L;
      p.shutdown();

      try {
         if (!p.awaitTermination(5L, TimeUnit.SECONDS)) {
            p.shutdownNow();
            int var4 = -2082178020 - -21045;
            int var5 = -2082178020 - -4057;
            int var6 = (int)var0;
            throw new IllegalStateException("Wing texture worker did not stop");
         }
      } catch (InterruptedException var3) {
         p.shutdownNow();
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Wing texture worker interrupted");
      }

      v = null;
      if (Z != null) {
         class_310.method_1551().method_1531().method_4615(c);
         Z = null;
      }

      if (R != null) {
         class_310.method_1551().method_1531().method_4615(a);
         R = null;
      }

      if (t != null) {
         t.close();
         t = null;
      }
   }
   static {
      long var13 = 123992619320230L;
      long var15 = var13 ^ 24940447751809L;
      String[] var11 = new String[10];
      int var9 = 0;
      String var8 = "»é\u0080)¹¦[¸%?0\u0098fZJõ³\u0096\u009då\u000eØ@3\u009cJº:µ\u008fÔcùö\u008d,Ñ¨Í\u0001\u0010£n\u0018\u0083+äI \u001cPÌJk\u001a¡\u0080Ä6Øf]]Ý\u00adÂ\u0084P\u00ad\u0001öº\u007f\u0010\u0019ð\nS¨A [\u0088g\u0085\u0093Â;\u0097Ù/\u0004§\u0011B$ ²úÞ;\u008bgþWî]\u0087\u00014s+S\u0014Xmü¹6´ªú\u001bw÷\u0091\u008c{^Ñ\u0016\u0005\u0080b\npD&\u001cèªo¾\n\u009e\u0010£Ø\u0083\u000fÙbW ¤,\u0000úa\u001f\u0085v\b´\u0086\u00adñåZ1\u001f";
      int var10 = "»é\u0080)¹¦[¸%?0\u0098fZJõ³\u0096\u009då\u000eØ@3\u009cJº:µ\u008fÔcùö\u008d,Ñ¨Í\u0001\u0010£n\u0018\u0083+äI \u001cPÌJk\u001a¡\u0080Ä6Øf]]Ý\u00adÂ\u0084P\u00ad\u0001öº\u007f\u0010\u0019ð\nS¨A [\u0088g\u0085\u0093Â;\u0097Ù/\u0004§\u0011B$ ²úÞ;\u008bgþWî]\u0087\u00014s+S\u0014Xmü¹6´ªú\u001bw÷\u0091\u008c{^Ñ\u0016\u0005\u0080b\npD&\u001cèªo¾\n\u009e\u0010£Ø\u0083\u000fÙbW ¤,\u0000úa\u001f\u0085v\b´\u0086\u00adñåZ1\u001f"
         .length();
      char var7 = 20;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var43;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var12 = 0;
               var43 = var27;
               int _vf_len_1 = var10003;
               char[] var55;
               int var10004;
               if (var10003 <= 1) {
                  var55 = var27;
                  var10004 = var12;
               } else {
                  var43 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var55 = var27;
                  var10004 = var12;
               }

               while (true) {
                  var55[var10004] = (char)(var55[var10004] ^ switch (var12 % 7) {
                     case 0 -> 5;
                     case 1 -> 78;
                     case 2 -> 127;
                     case 3 -> 126;
                     case 4 -> 19;
                     case 5 -> 66;
                     default -> 106;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var55 = var43;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var55 = var43;
                     var10004 = var12;
                  }
               }
            }

            String var62 = new String(var43).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var62;
                  if ((var19 += var7) >= var10) {
                     b = var11;
                     e = new String[10];
                     long[] var4 = new long[30];
                     int var1 = 0;
                     String var2 = "Ú»Ï{)à7aø¸\u008d7obÃÅ]æ\u0016òAj\u0019¬Q\u0096\u008c'|v\u0005\"\u0018û¥\u00169\u0098#\rË»eÀ\u007fùú®¿\u000eò'øª\u0010\u0015\u001bx¡I.\u008fïí_Ã\u00857«\u0098@ë\u0006µ×Í!\u008b©Ù¬tÓ\u000bÉ¶¹\u009f2ê¯\u008ek:\u0090°K\u0012\tü\u008eV´æ6sðNF\u009e»Ð\u0096)f\u0007±ùåCRx¶â¢J6ò~\u00160/\u009a£\"\u0015«B\u0080ÅÐq\u008b\u0097^\u000bÓ%\u0095è\u008d>Ù?Ù\f\u009dk¦ñ*ßz@\u0099[P\u008b\u0095«M¬VUHð:f\u001bô\u0014bHºÚ]zæø\u0005·å\"§ô·\u000fEp)\u00076\u007f\u008ak;Ò\u0019\u0087\bÔ\u0013\u0096§Öpó\u008bäöþ}\u009dß";
                     int var3 = "Ú»Ï{)à7aø¸\u008d7obÃÅ]æ\u0016òAj\u0019¬Q\u0096\u008c'|v\u0005\"\u0018û¥\u00169\u0098#\rË»eÀ\u007fùú®¿\u000eò'øª\u0010\u0015\u001bx¡I.\u008fïí_Ã\u00857«\u0098@ë\u0006µ×Í!\u008b©Ù¬tÓ\u000bÉ¶¹\u009f2ê¯\u008ek:\u0090°K\u0012\tü\u008eV´æ6sðNF\u009e»Ð\u0096)f\u0007±ùåCRx¶â¢J6ò~\u00160/\u009a£\"\u0015«B\u0080ÅÐq\u008b\u0097^\u000bÓ%\u0095è\u008d>Ù?Ù\f\u009dk¦ñ*ßz@\u0099[P\u008b\u0095«M¬VUHð:f\u001bô\u0014bHºÚ]zæø\u0005·å\"§ô·\u000fEp)\u00076\u007f\u008ak;Ò\u0019\u0087\bÔ\u0013\u0096§Öpó\u008bäöþ}\u009dß"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var34 = var1++;
                        long var49 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var66 = var49 ^ var13;
                           switch (var63) {
                              case 0:
                                 var21[var34] = var66;
                                 if (var0 >= var3) {
                                    g = var4;
                                    h = new Integer[30];
                                    short var22 = 285;
                                    M = 6;
                                    short var23 = 8190;
                                    j = 1024;
                                    int var24 = 1208465400 - 1832;
                                    var34 = 1208465400 + 8515;
                                    int var51 = (int)var13;
                                    c = RenderBridge.id("wings/feathers");
                                    int var25 = 1208465400 - 1828;
                                    var34 = -1208465400 + -15993;
                                    int var52 = (int)var13;
                                    a = RenderBridge.id("wings/glow");
                                    G = new WingsPurxiyWingFeathers.r(0.07F, 0.34F, 0.86F, 0.58F, 2.2F, 0.1F, 74.0F, 1.55F, 0.07F, 0.16F, 1.0F, 11);
                                    d = new WingsPurxiyWingFeathers.r(0.06F, 0.62F, 0.9F, 0.7F, 1.7F, 0.04F, 62.0F, 1.25F, 0.06F, 0.18F, 0.9F, 23);
                                    Y = new WingsPurxiyWingFeathers.r(0.06F, 0.78F, 0.9F, 0.62F, 1.8F, -0.03F, 56.0F, 1.15F, 0.05F, 0.2F, 0.8F, 37);
                                    V = new WingsPurxiyWingFeathers.r(0.08F, 0.82F, 0.92F, 0.45F, 1.6F, 0.02F, 24.0F, 1.0F, 0.0F, 0.24F, 0.4F, 41);
                                    f = new float[3];
                                    p = Executors.newSingleThreadExecutor(var2x -> {
                                       int var10001x = -1367322240 - -((char)-25388);
                                       int var10003x = (int)var15;
                                       return RenderBridge.visualWorker(var2x, "Purxiy wing textures");
                                    });
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var34] = var66;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "§c³ø¥\u009d\u008f\u001celÆ~\u0010{R¯";
                                 var3 = "§c³ø¥\u009d\u008f\u001celÆ~\u0010{R¯".length();
                                 var0 = 0;
                           }

                           int var36 = var0;
                           var0 += 8;
                           var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var34 = var1++;
                           var49 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var62;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "A\u0088<\u001b^qÔÙ\u008b\u0089CÔ\u001fú\u0098S\u0087\u0015\u0082ë\u009fÃ.G\u0087yF) \u0013êê9\u0000 3\u001dYäïØ\u001f\u0003¢";
                  var10 = "A\u0088<\u001b^qÔÙ\u008b\u0089CÔ\u001fú\u0098S\u0087\u0015\u0082ë\u009fÃ.G\u0087yF) \u0013êê9\u0000 3\u001dYäïØ\u001f\u0003¢"
                     .length();
                  var7 = '\f';
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 13175) & 65535;
      if (e[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 91;
            case 1 -> 116;
            case 2 -> 123;
            case 3 -> 99;
            case 4 -> 225;
            case 5 -> 8;
            case 6 -> 244;
            case 7 -> 184;
            case 8 -> 142;
            case 9 -> 69;
            case 10 -> 168;
            case 11 -> 75;
            case 12 -> 131;
            case 13 -> 49;
            case 14 -> 29;
            case 15 -> 165;
            case 16 -> 95;
            case 17 -> 233;
            case 18 -> 86;
            case 19 -> 128;
            case 20 -> 150;
            case 21 -> 187;
            case 22 -> 210;
            case 23 -> 35;
            case 24 -> 11;
            case 25 -> 5;
            case 26 -> 255;
            case 27 -> 163;
            case 28 -> 13;
            case 29 -> 57;
            case 30 -> 60;
            case 31 -> 249;
            case 32 -> 111;
            case 33 -> 12;
            case 34 -> 119;
            case 35 -> 20;
            case 36 -> 153;
            case 37 -> 151;
            case 38 -> 146;
            case 39 -> 179;
            case 40 -> 226;
            case 41 -> 16;
            case 42 -> 51;
            case 43 -> 171;
            case 44 -> 110;
            case 45 -> 207;
            case 46 -> 181;
            case 47 -> 234;
            case 48 -> 100;
            case 49 -> 10;
            case 50 -> 209;
            case 51 -> 202;
            case 52 -> 237;
            case 53 -> 162;
            case 54 -> 42;
            case 55 -> 154;
            case 56 -> 41;
            case 57 -> 156;
            case 58 -> 135;
            case 59 -> 158;
            case 60 -> 191;
            case 61 -> 93;
            case 62 -> 22;
            case 63 -> 44;
            case 64 -> 219;
            case 65 -> 144;
            case 66 -> 213;
            case 67 -> 177;
            case 68 -> 47;
            case 69 -> 66;
            case 70 -> 72;
            case 71 -> 122;
            case 72 -> 58;
            case 73 -> 108;
            case 74 -> 157;
            case 75 -> 54;
            case 76 -> 235;
            case 77 -> 155;
            case 78 -> 132;
            case 79 -> 193;
            case 80 -> 185;
            case 81 -> 175;
            case 82 -> 103;
            case 83 -> 40;
            case 84 -> 30;
            case 85 -> 3;
            case 86 -> 198;
            case 87 -> 170;
            case 88 -> 2;
            case 89 -> 79;
            case 90 -> 97;
            case 91 -> 27;
            case 92 -> 34;
            case 93 -> 84;
            case 94 -> 199;
            case 95 -> 182;
            case 96 -> 105;
            case 97 -> 145;
            case 98 -> 206;
            case 99 -> 90;
            case 100 -> 65;
            case 101 -> 124;
            case 102 -> 136;
            case 103 -> 148;
            case 104 -> 38;
            case 105 -> 239;
            case 106 -> 220;
            case 107 -> 33;
            case 108 -> 89;
            case 109 -> 167;
            case 110 -> 21;
            case 111 -> 211;
            case 112 -> 212;
            case 113 -> 26;
            case 114 -> 82;
            case 115 -> 32;
            case 116 -> 15;
            case 117 -> 39;
            case 118 -> 217;
            case 119 -> 152;
            case 120 -> 25;
            case 121 -> 203;
            case 122 -> 222;
            case 123 -> 190;
            case 124 -> 23;
            case 125 -> 73;
            case 126 -> 238;
            case 127 -> 201;
            case 128 -> 160;
            case 129 -> 176;
            case 130 -> 138;
            case 131 -> 88;
            case 132 -> 4;
            case 133 -> 36;
            case 134 -> 246;
            case 135 -> 197;
            case 136 -> 43;
            case 137 -> 81;
            case 138 -> 147;
            case 139 -> 118;
            case 140 -> 77;
            case 141 -> 56;
            case 142 -> 245;
            case 143 -> 50;
            case 144 -> 127;
            case 145 -> 61;
            case 146 -> 224;
            case 147 -> 223;
            case 148 -> 7;
            case 149 -> 252;
            case 150 -> 208;
            case 151 -> 149;
            case 152 -> 236;
            case 153 -> 112;
            case 154 -> 52;
            case 155 -> 70;
            case 156 -> 183;
            case 157 -> 96;
            case 158 -> 216;
            case 159 -> 143;
            case 160 -> 14;
            case 161 -> 6;
            case 162 -> 113;
            case 163 -> 164;
            case 164 -> 74;
            case 165 -> 114;
            case 166 -> 141;
            case 167 -> 186;
            case 168 -> 180;
            case 169 -> 45;
            case 170 -> 98;
            case 171 -> 172;
            case 172 -> 231;
            case 173 -> 134;
            case 174 -> 83;
            case 175 -> 37;
            case 176 -> 133;
            case 177 -> 248;
            case 178 -> 166;
            case 179 -> 241;
            case 180 -> 24;
            case 181 -> 254;
            case 182 -> 221;
            case 183 -> 214;
            case 184 -> 19;
            case 185 -> 76;
            case 186 -> 9;
            case 187 -> 192;
            case 188 -> 188;
            case 189 -> 28;
            case 190 -> 31;
            case 191 -> 242;
            case 192 -> 230;
            case 193 -> 250;
            case 194 -> 253;
            case 195 -> 240;
            case 196 -> 227;
            case 197 -> 125;
            case 198 -> 48;
            case 199 -> 85;
            case 200 -> 126;
            case 201 -> 117;
            case 202 -> 59;
            case 203 -> 78;
            case 204 -> 140;
            case 205 -> 169;
            case 206 -> 173;
            case 207 -> 247;
            case 208 -> 0;
            case 209 -> 130;
            case 210 -> 80;
            case 211 -> 189;
            case 212 -> 63;
            case 213 -> 92;
            case 214 -> 101;
            case 215 -> 104;
            case 216 -> 71;
            case 217 -> 205;
            case 218 -> 204;
            case 219 -> 215;
            case 220 -> 229;
            case 221 -> 243;
            case 222 -> 232;
            case 223 -> 1;
            case 224 -> 106;
            case 225 -> 46;
            case 226 -> 200;
            case 227 -> 137;
            case 228 -> 68;
            case 229 -> 251;
            case 230 -> 228;
            case 231 -> 55;
            case 232 -> 194;
            case 233 -> 67;
            case 234 -> 64;
            case 235 -> 94;
            case 236 -> 17;
            case 237 -> 129;
            case 238 -> 18;
            case 239 -> 161;
            case 240 -> 218;
            case 241 -> 121;
            case 242 -> 139;
            case 243 -> 62;
            case 244 -> 120;
            case 245 -> 159;
            case 246 -> 102;
            case 247 -> 87;
            case 248 -> 115;
            case 249 -> 195;
            case 250 -> 53;
            case 251 -> 174;
            case 252 -> 109;
            case 253 -> 107;
            case 254 -> 178;
            default -> 196;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20669;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   static enum Inner_f {
      g(0, 0, 128, 512),
      H(128, 0, 128, 512),
      L(256, 0, 128, 512),
      i(384, 0, 128, 256),
      Y(384, 256, 128, 128),
      d(384, 384, 128, 128),
      Z(512, 0, 512, 512),
      w(512, 512, 512, 512);

      final float E;
      final float T;
      final float m;
      final float A;
      private static final long[] a;
      private static final Integer[] b;

      private Inner_f(int var3, int var4, int var5, int var6) {
         this.E = (float)var3 / 1024.0F;
         this.T = (float)var4 / 1024.0F;
         this.m = (float)(var3 + var5) / 1024.0F;
         this.A = (float)(var4 + var6) / 1024.0F;
      }

      float u(float var1) {
         return this.E + (this.m - this.E) * var1;
      }

      float v(float var1) {
         return this.A + (this.T - this.A) * var1;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var13 = 62794608548425L;
         String[] var6 = new String[8];
         int var10 = 0;
         String var9 = "g0A%Lv\u001c\u0006p:E4Wc\u0004w:D?\u0007c'Z<De\t\u0004{<]5\u0004u:A4";
         int var11 = "g0A%Lv\u001c\u0006p:E4Wc\u0004w:D?\u0007c'Z<De\t\u0004{<]5\u0004u:A4".length();
         char var8 = 7;
         int var18 = -1;

         label61:
         while (true) {
            String var10000 = var9.substring(++var18, var18 + var8);
            int var10001 = -1;

            while (true) {
               char[] var32;
               label56: {
                  char[] var21 = var10000.toCharArray();
                  int var10003 = var21.length;
                  int var12 = 0;
                  var32 = var21;
                  int _vf_len_2 = var10003;
                  char[] var40;
                  int var10004;
                  if (var10003 <= 1) {
                     var40 = var21;
                     var10004 = var12;
                  } else {
                     var32 = var21;
                     _vf_len_2 = var10003;
                     if (var10003 <= var12) {
                        break label56;
                     }

                     var40 = var21;
                     var10004 = var12;
                  }

                  while (true) {
                     var40[var10004] = (char)(var40[var10004] ^ switch (var12 % 7) {
                        case 0 -> 51;
                        case 1 -> 117;
                        case 2 -> 19;
                        case 3 -> 113;
                        case 4 -> 5;
                        case 5 -> 55;
                        default -> 80;
                     });
                     var12++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var40 = var32;
                     } else {
                        if (_vf_len_2 <= var12) {
                           break;
                        }

                        var40 = var32;
                        var10004 = var12;
                     }
                  }
               }

               String var47 = new String(var32).intern();
               switch (var10001) {
                  case 0:
                     var6[var10++] = var47;
                     if ((var18 += var8) >= var11) {
                        long[] var4 = new long[3];
                        int var1 = 0;
                        String var2 = "À(\u009c»!mû\u009cþÆÖñO:£¬g´\u008fxy!*¸";
                        int var3 = "À(\u009c»!mû\u009cþÆÖñO:£¬g´\u008fxy!*¸".length();
                        int var0 = 0;

                        do {
                           int var28 = var0;
                           var0 += 8;
                           byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var1++;
                           long var49 = (
                                 ((long)var5[0] & 255L) << 56
                                    | ((long)var5[1] & 255L) << 48
                                    | ((long)var5[2] & 255L) << 40
                                    | ((long)var5[3] & 255L) << 32
                                    | ((long)var5[4] & 255L) << 24
                                    | ((long)var5[5] & 255L) << 16
                                    | ((long)var5[6] & 255L) << 8
                                    | (long)var5[7] & 255L
                              )
                              ^ var13;
                           byte var48 = -1;
                           var4[var28] = var49;
                        } while (var0 < var3);

                        a = var4;
                        b = new Integer[3];








                        break _vf_static;
                     }

                     var8 = var9.charAt(var18);
                     break;
                  default:
                     var6[var10++] = var47;
                     if ((var18 += var8) < var11) {
                        var8 = var9.charAt(var18);
                        continue label61;
                     }

                     var9 = "`0P>Ks\u0011a,\u0005`%R#N";
                     var11 = "`0P>Ks\u0011a,\u0005`%R#N".length();
                     var8 = '\t';
                     var18 = -1;
               }

               var10000 = var9.substring(++var18, var18 + var8);
               var10001 = 0;
            }
         }
      
         }
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 9187;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }

   private static record r(float K, float q, float j, float N, float C, float o, float g, float c, float i, float T, float y, int h) {
      public float calamus() {
         return this.K;
      }

      public float outer() {
         return this.q;
      }

      public float inner() {
         return this.j;
      }

      public float tipStart() {
         return this.N;
      }

      public float tipPower() {
         return this.C;
      }

      public float bend() {
         return this.o;
      }

      public float barbs() {
         return this.g;
      }

      public float slant() {
         return this.c;
      }

      public float splits() {
         return this.i;
      }

      public float fluff() {
         return this.T;
      }

      public float detail() {
         return this.y;
      }

      public int seed() {
         return this.h;
      }
   }

   private static final class s extends class_1044 {
      s(String var1, int[] var2, class_12137 var3) {
         super();

         long var4 = 81486832995785L;
         long var10001 = var4 ^ 105515335063918L;
         int var6 = (int)((var4 ^ 105515335063918L) >>> 48);
         int var7 = (int)((var4 ^ 105515335063918L) << 16 >>> 32);
         int var8 = (int)(var10001 << 48 >>> 48);

         GpuDevice var9 = RenderSystem.getDevice();
         this.field_56974 = var9.createTexture(() -> var1, 5, TextureFormat.RGBA8, 1024, 1024, 1, 6);
         this.field_60597 = var9.createTextureView(this.field_56974);
         this.field_63613 = var3;
         CommandEncoder var10 = var9.createCommandEncoder();
         short var11 = 1024;
         int[] var12 = var2;

         for (int var13 = 0; var13 < 6; var13++) {
            class_1011 var14 = new class_1011(var11, var11, false);

            try {
               for (int var15 = 0; var15 < var11; var15++) {
                  for (int var16 = 0; var16 < var11; var16++) {
                     var14.method_61941(var16, var15, var12[var15 * var11 + var16]);
                  }
               }

               var10.writeToTexture(this.field_56974, var14, var13, 0, 0, 0, var11, var11, 0, 0);
            } catch (Throwable var18) {
               try {
                  var14.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }

               throw var18;
            }

            var14.close();
            if (var13 + 1 < 6) {
               var12 = dev.purxiy.features.wings.WingsPurxiyWingFeathers.Y((char)var6, var7, (short)var8, var12, var11);
               var11 /= 2;
            }
         }
      }
   }
}
