package dev.purxiy.features.hitsplash;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class HitsplashPipeline {
   private static final int z;
   private static final int U;
   private static final float V = 2.6F;
   private static final float n = 0.45F;
   private static final float J = 0.05F;
   private static final float t = 0.36F;
   private static final RenderPipeline j;
   private static final RenderPipeline e;
   private static GpuBuffer L;
   private static ByteBuffer D;
   @Nullable
   private static CompletableFuture<byte[][]> m;
   @Nullable
   private static GpuTexture M;
   @Nullable
   private static GpuTextureView p;
   private static boolean g;
   private static final int[] P;
   private static final int[] k;
   private static final float[] Z;
   private static final float[] N;
   private static int S;
   private static final float[] I;
   private static final int[] i;
   private static final int[] a;
   private static final Vector4f w;
   private static boolean F;
   @Nullable
   private static GpuQuery u;
   private static double q;
   private static int X;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] f;

   private HitsplashPipeline() {
   }

   static void prepare() {
      if (m == null) {
         m = CompletableFuture.supplyAsync(HitsplashISO88591::bake);
      }
   }

   static void setTiming(boolean var0) {
      F = var0;
      q = 0.0;
      X = 0;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean t(long var0) {
      long var2 = var0 ^ 5234072747650L;
      boolean var4 = false;
      if (p != null) {
         return true;
      } else {
         prepare();
         if (!g && m.isDone()) {
            byte[][] var5;
            try {
               var5 = m.join();
            } catch (RuntimeException var15) {
               g = true;
               RenderBridge.LOGGER.error("Purxiy hit splash: baking the shapes failed", var15);
               return false;
            }

            GpuDevice var6 = RenderSystem.getDevice();
            Supplier var18 = () -> {
               int var10000x = -1011598260 - -14375;
               int var10001x = -1011598260 - -13159;
               int var10002x = (int)var2;
               return "Purxiy hit splash shapes";
            };
            short var10004 = 12276;
            long var10005 = 7178019157196992475L ^ var0;
            short var19 = 16078;
            long var10006 = 3287738293899296495L ^ var0;
            M = var6.createTexture(var18, 5, TextureFormat.RGBA8, 1024, 512, 1, 5);
            CommandEncoder var7 = var6.createCommandEncoder();
            int var8 = 0;

            while (true) {
               if (var8 >= var5.length) {
                  p = var6.createTextureView(M);
                  break;
               }

               ByteBuffer var9 = MemoryUtil.memAlloc(var5[var8].length);
               boolean var13 = false /* VF: Semaphore variable */;

               boolean var10000;
               try {
                  var13 = true;
                  var9.put(var5[var8]).flip();
                  var10000 = false;
                  int var10009 = 29449;
                  long var10010 = 3368703250959414058L ^ var0;
                  var10009 = 1024 >> var8;
                  short var21 = 3817;
                  long var10011 = 2712187435365387971L ^ var0;
                  var7.writeToTexture(M, var9, class_1012.field_4997, var8, 0, 0, 0, var10009, 512 >> var8);
                  var13 = false;
               } finally {
                  if (var13) {
                     MemoryUtil.memFree(var9);
                  }
               }

               if (var10000) {
                  break;
               }

               MemoryUtil.memFree(var9);
               var8++;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   static void draw(class_310 var0) {
      int var1x = 0;
      long var1 = 63146311023518L;
      long var3 = (var1 ^ 86720620573282L) >>> 32;
      int var5 = (int)((var1 ^ 86720620573282L) << 32 >>> 32);
      long var6 = var1 ^ 9749769476688L;
      long var10001 = var1 ^ 29545005376795L;
      int var8 = (int)((var1 ^ 29545005376795L) >>> 32);
      int var9 = (int)((var1 ^ 29545005376795L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var1 ^ 110373235006469L;
      var10001 = var1 ^ 56525340548415L;
      int var13 = (int)((var1 ^ 56525340548415L) >>> 32);
      int var14 = (int)((var1 ^ 56525340548415L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 103045706209351L;
      int var16 = (int)((var1 ^ 103045706209351L) >>> 32);
      int var17 = (int)((var1 ^ 103045706209351L) << 32 >>> 56);
      int var18 = (int)(var10001 << 40 >>> 40);
      long var19 = var1 ^ 62317049933765L;
      int var21 = (int)((var1 ^ 1203006764054L) >>> 48);
      long var22 = (var1 ^ 1203006764054L) << 16 >>> 16;
      long var24 = var1 ^ 138388171657589L;
      class_276 var26 = var0.method_1522();
      GpuTextureView var27 = var26.method_71639();
      GpuTextureView var28 = var26.method_71640();
      if (var27 != null && var28 != null && dev.purxiy.features.hitsplash.HitsplashDrawFailures.J != null) {
         GpuDevice var29 = RenderSystem.getDevice();
         boolean var30 = !dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.isEmpty() && t(var24) && var29.precompilePipeline(j).isValid();
         boolean var31 = !dev.purxiy.features.hitsplash.HitsplashDrawFailures.T.isEmpty() && var29.precompilePipeline(e).isValid();
         S = 0;
         if (var30) {
            b(var13, (char)var14, var15);
         }

         if (S != 0 || var31) {
            HitSplashModule var32 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.k;
            HitsplashCustom var33 = dev.purxiy.features.hitsplash.HitsplashCustom.resolve(var32.Z.get(), var32.p.argb());
            if (L == null) {
               L = var29.createBuffer(RenderBridge.label(() -> {
                  long var3x = (long)var16 << 32 | (long)var1x << 56 >>> 32 | (long)var18 << 40 >>> 40;
                  return a(1473882150 - 25700, 1473882150 - 22429, (int)var3x);
               }), 136, 10176L);
               D = MemoryUtil.memAlloc(10176);
            }

            Std140Builder var34 = Std140Builder.intoBuffer(D.clear())
               .putMat4f(dev.purxiy.features.hitsplash.HitsplashDrawFailures.B)
               .putMat4f(dev.purxiy.features.hitsplash.HitsplashDrawFailures.D)
               .putVec4((float)var26.field_1482, (float)var26.field_1481, dev.purxiy.features.hitsplash.HitsplashDrawFailures.c, var32.x.floatValue())
               .putVec4(k(var6, var33.F, 16), k(var6, var33.F, 8), k(var6, var33.F, 0), (float)(dev.purxiy.features.hitsplash.HitsplashDrawFailures.L % 3600.0))
               .putVec4(k(var6, var33.k, 16), k(var6, var33.k, 8), k(var6, var33.k, 0), 0.0F)
               .putVec4(k(var6, var33.D, 16), k(var6, var33.D, 8), k(var6, var33.D, 0), 0.0F);

            for (int var35 = 0; var35 < 16; var35++) {
               if (var35 < S) {
                  int var36 = var35 * 12;
                  var34.putVec4(N[var36], N[var36 + 1], N[var36 + 2], N[var36 + 6])
                     .putVec4(N[var36 + 3], N[var36 + 4], N[var36 + 5], N[var36 + 7])
                     .putVec4(N[var36 + 8], N[var36 + 9], N[var36 + 10], N[var36 + 11]);
               } else {
                  var34.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }
            }

            X(var34, var19, var30 ? dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.size() : 0, var32.J.floatValue());
            int var48 = var31 ? Math.min(dev.purxiy.features.hitsplash.HitsplashDrawFailures.T.size(), 96) : 0;
            U(var8, var9, var34, var48, (char)var10);
            CommandEncoder var49 = var29.createCommandEncoder();
            var49.writeToBuffer(L.slice(), var34.get());
            GpuQuery var37 = F ? o(var3, var49, var5) : null;

            try {
               RenderPass var38 = var49.createRenderPass(() -> {
                  int var10000x = 538435560 + (char)-22618;
                  int var10001x = 538435560 + (char)-5999;
                  int var10002x = (int)var11;
                  return "Purxiy hit splash";
               }, var27, OptionalInt.empty());

               try {
                  if (S > 0) {
                     var38.setPipeline(j);
                     e(var38, (char)var21, var28, var22);
                     int var53 = 1701812880 + 242;
                     var38.bindTexture("ShapeSampler", p, RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true));
                     var38.draw(0, S * 6);
                     int var54 = -1701812880 - -4712;
                     dev.purxiy.features.hitsplash.HitsplashDrawFailures.metric("drawn");
                  }

                  if (var48 > 0) {
                     var38.setPipeline(e);
                     int var50 = 1701812880 + 241;
                     e(var38, (char)var21, var28, var22);
                     int var55 = -1701812880 + -7249;
                     int var57 = (int)var1;
                     var38.draw(0, var48 * 6);
                     dev.purxiy.features.hitsplash.HitsplashDrawFailures.metric("drawn");
                  }
               } catch (Throwable var46) {
                  if (var38 != null) {
                     try {
                        var38.close();
                     } catch (Throwable var45) {
                        var46.addSuppressed(var45);
                     }
                  }

                  throw var46;
               }

               if (var38 != null) {
                  var38.close();
               }
            } finally {
               if (var37 != null) {
                  var49.timerQueryEnd(var37);
                  u = var37;
               }
            }
         }
      }
   }

   private static void e(RenderPass var0, char var1, GpuTextureView var2, long var3) {
      long var5 = (long)var1 << 48 | var3 << 16 >>> 16;
      RenderSystem.bindDefaultUniforms(var0);
      var0.setUniform(a(2107998810 + 27942, -2107998810 + -20943, (int)var5), dev.purxiy.features.hitsplash.HitsplashDrawFailures.J);
      var0.setUniform(a(2107998810 + 27944, 2107998810 + 31651, (int)var5), L);
      var0.bindTexture(a(2107998810 + 27964, 2107998810 + 32038, (int)var5), var2, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
   }
   private static void b(int var0, char var1, int var2) {
      byte var44 = 0;
      int[] var47 = null;
      byte var50 = 0;
      byte var52 = 0;
      int[] var58 = null;
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var5 = var3 ^ 4171035336235L;
      long var7 = var3 ^ 114123639255204L;
      long var9 = var3 ^ 113094648552240L;
      long var11 = var3 ^ 43875803082745L;
      long var13 = var3 ^ 6178568234422L;
      long var15 = var3 ^ 128303745528736L;
      int var18 = Math.min(dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.size(), a(12601, 6534669202549013843L ^ var3));
      byte var17 = 0;
      int var19 = 0;

      while (true) {
         if (var19 < var18) {
            HitsplashDrawFailures.Inner_w var20 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.get(var19);
            byte var10000 = var17;
            float var21 = 0.3F + 0.7F * var20.t;
            float var22 = Math.max(2.4F * var20.t + 0.04F, 2.6F * var21);
            float var23 = (float)(var20.M - dev.purxiy.features.hitsplash.HitsplashDrawFailures.d);
            float var24 = (float)(var20.z - dev.purxiy.features.hitsplash.HitsplashDrawFailures.N);
            float var25 = (float)(var20.o - dev.purxiy.features.hitsplash.HitsplashDrawFailures.v);
            Z[var19 * a(13345, 3548474383279454285L ^ var3)] = var23 - var22;
            float[] var10001 = Z;
            int var10002 = var19 * a(13345, 3548474383279454285L ^ var3);
            byte var10003 = 1;
            if (var2 >= 0) {
               var10001[var10002 + 1] = var24 - 0.45F;
               Z[var19 * a(13345, 3548474383279454285L ^ var3) + 2] = var25 - var22;
               Z[var19 * a(13345, 3548474383279454285L ^ var3) + 3] = var23 + var22;
               if (var17 != 0) {
                  break;
               }

               Z[var19 * a(13345, 3548474383279454285L ^ var3) + 4] = var24 + 0.45F;
               var10000 = var17;
               var10001 = Z;
               var10002 = var19 * a(13345, 3548474383279454285L ^ var3);
               var10003 = 5;
            }

            var10001[var10002 + var10003] = var25 + var22;
            k[var19] = var19++;
            if (var10000 == 0) {
               continue;
            }
         }

         if (var0 >= 0) {
            var19 = 0;
         }
         break;
      }

      int var29;
      int var46;
      label547:
      while (true) {
         var46 = var19;

         int var27;
         int var60;
         label542: {
            label541:
            while (true) {
               if (var46 < var18) {
                  if (var0 <= 0) {
                     var27 = var17;
                     var46 = var17;
                     var60 = var18;
                     break label542;
                  }

                  if (var17 != 0) {
                     var27 = 0;
                     break;
                  }

                  var27 = var19 + 1;
               } else {
                  if (var0 >= 0) {
                     var19 = 0;
                     Arrays.fill(i, 0, var18, -1);
                     var27 = 0;
                     break;
                  }

                  if (var0 <= 0) {
                     var27 = var17;
                     var46 = var17;
                     var60 = var18;
                     break label542;
                  }

                  if (var17 != 0) {
                     var27 = 0;
                     break;
                  }

                  var27 = var19 + 1;
               }

               while (true) {
                  while (true) {
                     if (var27 < var18) {
                        var46 = var19;
                        if (var17 != 0) {
                           continue label541;
                        }

                        var60 = var17;
                        if (var1 < 0) {
                           break label542;
                        }

                        byte var41;
                        if (var1 > 0) {
                           if (var17 == 0) {
                              var41 = ((L(var19, var15, var27)) ? (byte)1 : (byte)0);
                              if (var2 >= 0) {
                                 if (var41 != 0) {
                                    b(var19, var27, var5);
                                    var27++;
                                    var41 = var17;
                                 } else {
                                    var27++;
                                    var41 = var17;
                                 }
                              }
                           } else {
                              b(var19, var27, var5);
                              var27++;
                              var41 = var17;
                           }
                        } else {
                           b(var19, var17, var5);
                           var27++;
                           var41 = var17;
                        }

                        if (var41 == 0) {
                           continue;
                        }

                        var19++;
                        if (var0 <= 0) {
                           var27 = 0;
                           break label541;
                        }

                        if (var17 == 0) {
                           continue label547;
                        }
                        break;
                     }

                     var19++;
                     if (var0 <= 0) {
                        var27 = 0;
                        break label541;
                     }

                     if (var17 == 0) {
                        continue label547;
                     }
                     break;
                  }

                  if (var0 >= 0) {
                     var19 = 0;
                     Arrays.fill(i, 0, var18, -1);
                     var27 = 0;
                     break label541;
                  }

                  if (var0 <= 0) {
                     var27 = var17;
                     var46 = var17;
                     var60 = var18;
                     break label542;
                  }

                  if (var17 != 0) {
                     var27 = 0;
                     break label541;
                  }

                  var27 = var19 + 1;
               }
            }

            var46 = var27;
            var60 = var18;
         }

         label460: {
            while (true) {
               if (var46 < var60) {
                  var46 = S(var11, var27);
                  if (var0 < 0) {
                     if (var46 != 0) {
                        var46 = var27;
                        break label460;
                     }
                     break;
                  }

                  var29 = var46;
                  int[] var43 = i;
                  if (var17 != 0) {
                     i[var27] = var27;
                     var46 = var17;
                     if (var1 <= 0) {
                        break label460;
                     }

                     if (var17 != 0) {
                        var46 = var27;
                        break label460;
                     }
                     break;
                  }

                  label421: {
                     label420: {
                        label574: {
                           var60 = var17;
                           if (var2 >= 0) {
                              if (var17 == 0) {
                                 if (i[var29] >= 0) {
                                    break label574;
                                 }

                                 var43 = i;
                                 var60 = var29;
                              } else {
                                 var60 = var29;
                              }
                           }

                           var43[var60] = var19;
                           var44 = var17;
                           if (var2 <= 0) {
                              break label421;
                           }

                           System.arraycopy(
                              Z,
                              var27 * a(13345, 3548474383279454285L ^ var3),
                              I,
                              var19 * a(13345, 3548474383279454285L ^ var3),
                              a(13345, 3548474383279454285L ^ var3)
                           );
                           var19++;
                           if (var17 == 0) {
                              break label420;
                           }
                        }

                        v(I, var13, i[var29], Z, var27);
                     }

                     i[var27] = i[var29];
                     var44 = var17;
                     var27++;
                  }

                  if (var44 == 0) {
                     var46 = var27;
                     var60 = var18;
                     continue;
                  }
               }

               if (var0 >= 0) {
                  var27 = 0;
                  if (var27 < var19) {
                     a[var27] = var27;
                  } else if (var2 > 0) {
                     var27 = var19;
                     var46 = var19;
                     break label460;
                  }
               }

               var46 = var17;
               if (var1 <= 0) {
                  break label460;
               }

               if (var17 != 0) {
                  var46 = var27;
                  break label460;
               }
               break;
            }

            while (true) {
               var27++;
               if (var17 != 0) {
                  if (var2 > 0) {
                     var27 = var19;
                     var46 = var19;
                     break;
                  }
               } else if (var27 < var19) {
                  a[var27] = var27;
               } else if (var2 > 0) {
                  var27 = var19;
                  var46 = var19;
                  break;
               }

               var46 = var17;
               if (var1 <= 0) {
                  break;
               }

               if (var17 != 0) {
                  var46 = var27;
                  break;
               }
            }
         }

         while (true) {
            if (var2 >= 0) {
               if (var46 > a(19961, 958340645893996959L ^ var3)) {
                  var29 = -1;
                  var46 = var17;
                  if (var0 < 0) {
                     break label547;
                  }

                  int var30 = -1;
                  if (var17 != 0) {
                     break;
                  }

                  float var32 = Float.MAX_VALUE;
                  int var34 = 0;

                  label578: {
                     while (true) {
                        if (var34 < var19) {
                           var47 = a;
                           var60 = var34;
                           if (var1 <= 0) {
                              a[var34] = var17;
                              break label578;
                           }

                           if (var17 != 0) {
                              break;
                           }

                           label581: {
                              label582: {
                                 label364: {
                                    var46 = a[var34];
                                    var60 = var17;
                                    if (var0 > 0) {
                                       if (var17 != 0) {
                                          break label364;
                                       }

                                       var60 = var34;
                                    }

                                    if (var0 >= 0) {
                                       if (var46 != var60) {
                                          var46 = var17;
                                          if (var0 > 0) {
                                             if (var17 == 0) {
                                                break label582;
                                             }

                                             var46 = var34;
                                          }
                                       } else {
                                          var46 = var34;
                                       }

                                       var46 += 1;
                                    } else {
                                       var46 += var60;
                                    }
                                 }

                                 int var38 = var46;

                                 while (var38 < var19) {
                                    var50 = var17;
                                    if (var0 <= 0) {
                                       break label581;
                                    }

                                    if (var17 != 0) {
                                       var50 = var17;
                                       break label581;
                                    }

                                    label585: {
                                       label586: {
                                          label346: {
                                             var46 = a[var38];
                                             if (var2 >= 0) {
                                                if (var46 == var38) {
                                                   break label346;
                                                }

                                                var46 = var17;
                                             }

                                             if (var46 == 0) {
                                                break label586;
                                             }
                                          }

                                          float var26 = Q(var7, I, var34, var38);
                                          var52 = var17;
                                          if (var1 < 0) {
                                             break label585;
                                          }

                                          if (var17 != 0) {
                                             var52 = var17;
                                             break label585;
                                          }

                                          float var53 = var26;
                                          if (var0 >= 0) {
                                             if (!(var26 < var32)) {
                                                break label586;
                                             }

                                             var53 = var26;
                                          }

                                          var32 = var53;
                                          var29 = var34;
                                          var30 = var38;
                                       }

                                       var38++;
                                       var52 = var17;
                                    }

                                    if (var52 != 0) {
                                       break;
                                    }
                                 }
                              }

                              if (var1 > 0) {
                                 var34++;
                              }

                              var50 = var17;
                           }

                           if (var50 == 0) {
                              continue;
                           }
                        }

                        if (var2 < 0) {
                           break label578;
                        }

                        v(I, var13, var29, I, var30);
                        var47 = a;
                        var60 = var30;
                        break;
                     }

                     var47[var60] = var29;
                  }

                  var27--;
                  if (var17 == 0) {
                     var46 = var27;
                     continue;
                  }

                  var46 = 0;
               } else {
                  var46 = 0;
               }
            }

            var29 = var46;
            var46 = 0;
            if (var2 > 0) {
               S = 0;
               break;
            }
         }

         var46 = 0;
         break;
      }

      int var31 = var46;

      int var66;
      label278:
      while (true) {
         if (var31 < var19) {
            var46 = var17;
            if (var0 >= 0) {
               if (var17 != 0) {
                  return;
               }

               var46 = a[var31];
            }

            label273: {
               label589: {
                  label590: {
                     var66 = var17;
                     if (var0 >= 0) {
                        if (var17 != 0) {
                           break label590;
                        }

                        var66 = var31;
                     }

                     if (var46 != var66) {
                        var46 = var17;
                        if (var0 < 0) {
                           break label273;
                        }

                        if (var17 == 0) {
                           break label589;
                        }
                     }

                     var46 = var29;
                  }

                  int var33 = var46;
                  int var35 = 0;

                  label591: {
                     label258:
                     while (true) {
                        int var39;
                        if (var35 < var18) {
                           var46 = var17;
                           if (var0 < 0) {
                              break;
                           }

                           if (var17 != 0) {
                              var46 = ((A(I, var31, var35 + a(651, 3308529011679776486L ^ var3), var9)) ? 1 : 0);
                              break;
                           }

                           var39 = i[var35];
                        } else {
                           var46 = S;
                           if (var0 > 0) {
                              if (var0 >= 0) {
                                 if (var17 != 0) {
                                    break label591;
                                 }

                                 var46 = S * a(16269, 1567238191082796028L ^ var3);
                              }

                              var35 = var46;
                              System.arraycopy(I, var31 * a(13345, 3548474383279454285L ^ var3), N, var35, a(13345, 3548474383279454285L ^ var3));
                              N[var35 + a(13345, 3548474383279454285L ^ var3)] = (float)var33;
                              N[var35 + a(12507, 5546277965629488314L ^ var3)] = (float)(var29 - var33);
                              var46 = ((A(I, var31, var35 + a(651, 3308529011679776486L ^ var3), var9)) ? 1 : 0);
                              break;
                           }

                           if (var0 < 0) {
                              break;
                           }

                           if (S != 0) {
                              var46 = ((A(I, var31, var35 + a(651, 3308529011679776486L ^ var3), var9)) ? 1 : 0);
                              break;
                           }

                           var39 = i[var35];
                        }

                        while (true) {
                           while (true) {
                              if (a[var39] != var39) {
                                 var58 = a;
                                 var66 = var17;
                                 if (var1 <= 0) {
                                    break label278;
                                 }

                                 if (var17 != 0) {
                                    var66 = var29;
                                    break label278;
                                 }

                                 var39 = a[var39];
                                 if (var17 == 0) {
                                    continue;
                                 }

                                 if (var1 < 0) {
                                    return;
                                 }

                                 var46 = var39;
                                 if (var0 > 0) {
                                    if (var39 == var31) {
                                       P[var29++] = var35;
                                    }

                                    var35++;
                                    var46 = var17;
                                 }

                                 if (var46 == 0) {
                                    continue label258;
                                 }
                                 break;
                              }

                              if (var1 < 0) {
                                 return;
                              }

                              var46 = var39;
                              if (var0 > 0) {
                                 if (var39 == var31) {
                                    P[var29++] = var35;
                                 }

                                 var35++;
                                 var46 = var17;
                              }

                              if (var46 == 0) {
                                 continue label258;
                              }
                              break;
                           }

                           var46 = S;
                           if (var0 > 0) {
                              if (var0 >= 0) {
                                 if (var17 != 0) {
                                    break label591;
                                 }

                                 var46 = S * a(16269, 1567238191082796028L ^ var3);
                              }

                              var35 = var46;
                              System.arraycopy(I, var31 * a(13345, 3548474383279454285L ^ var3), N, var35, a(13345, 3548474383279454285L ^ var3));
                              N[var35 + a(13345, 3548474383279454285L ^ var3)] = (float)var33;
                              N[var35 + a(12507, 5546277965629488314L ^ var3)] = (float)(var29 - var33);
                              var46 = ((A(I, var31, var35 + a(651, 3308529011679776486L ^ var3), var9)) ? 1 : 0);
                              break label258;
                           }

                           if (var0 < 0) {
                              break label258;
                           }

                           if (S != 0) {
                              var46 = ((A(I, var31, var35 + a(651, 3308529011679776486L ^ var3), var9)) ? 1 : 0);
                              break label258;
                           }

                           var39 = i[var35];
                        }
                     }

                     label186: {
                        if (var1 >= 0) {
                           if (var46 == 0) {
                              break label186;
                           }

                           var46 = S + 1;
                           if (var1 <= 0) {
                              break label273;
                           }

                           S = var46;
                           var46 = var17;
                        }

                        if (var46 == 0) {
                           break label589;
                        }
                     }

                     var46 = var33;
                  }

                  var29 = var46;
               }

               var31++;
               var46 = var17;
            }

            if (var46 == 0) {
               continue;
            }
         }

         if (var0 < 0) {
            return;
         }

         var58 = P;
         var66 = var29;
         break;
      }

      Arrays.fill(var58, var66, var18, -1);
   }

   private static boolean L(int var0, long var1, int var3) {
      boolean var4 = false;
      float var10000 = Z[var0 * a(13345, 3548486963388287981L ^ var1)];
      float[] var10001 = Z;
      int var10002 = 0;
      if (var1 > 1L) {
         if (true) {
            if (!(var10000 <= Z[var3 * a(13345, 3548486963388287981L ^ var1) + 3])) {
               return false;
            }

            var10000 = Z[var3 * a(13345, 3548486963388287981L ^ var1)];
            var10001 = Z;
         }

         var10002 = var0 * a(13345, 3548486963388287981L ^ var1) + 3;
      }

      if (var10000 <= var10001[var10002]) {
         var10000 = Z[var0 * a(13345, 3548486963388287981L ^ var1) + 1];
         var10002 = var3;
         if (var1 >= 0L) {
            var10002 = var3 * a(13345, 3548486963388287981L ^ var1) + 4;
         }

         if (var10000 <= Z[var10002]) {
            int var8 = var3;
            if (var1 > 0L) {
               var8 = var3 * a(13345, 3548486963388287981L ^ var1) + 1;
            }

            if (Z[var8] <= Z[var0 * a(13345, 3548486963388287981L ^ var1) + 4]) {
               float[] var6 = Z;
               int var9 = 0;
               if (var1 > 0L) {
                  if (true) {
                     if (!(Z[var0 * a(13345, 3548486963388287981L ^ var1) + 2] <= Z[var3 * a(13345, 3548486963388287981L ^ var1) + 5])) {
                        return false;
                     }

                     var6 = Z;
                  }

                  var9 = var3 * a(13345, 3548486963388287981L ^ var1) + 2;
               }

               if (var6[var9] <= Z[var0 * a(13345, 3548486963388287981L ^ var1) + 5]) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static int S(long var0, int var2) {
      boolean var3 = false;

      while (true) {
         do {
            if (k[var2] == var2) {
               if (var0 >= 1L) {
                  return var2;
               }
               break;
            }

            k[var2] = k[k[var2]];
         } while (var0 <= 1L);

         var2 = k[var2];
      }
   }

   private static void b(int var0, int var1, long var2) {
      long var4 = var2 ^ 39773624103378L;
      int var6 = S(var4, var0);
      int var7 = S(var4, var1);
      if (var6 != var7) {
         k[var7] = var6;
      }
   }
   private static void v(float[] var0, long var1, int var3, float[] var4, int var5) {
      int var7 = 0;
      boolean var6 = false;

      label20:
      while (true) {
         if (var7 < 3) {
            var0[var3 * a(13345, 3548470610230025723L ^ var1) + var7] = Math.min(
               var0[var3 * a(13345, 3548470610230025723L ^ var1) + var7], var4[var5 * a(13345, 3548470610230025723L ^ var1) + var7]
            );
         } else if (var1 >= 0L) {
            return;
         }

         do {
            var0[var3 * a(13345, 3548470610230025723L ^ var1) + 3 + var7] = Math.max(
               var0[var3 * a(13345, 3548470610230025723L ^ var1) + 3 + var7], var4[var5 * a(13345, 3548470610230025723L ^ var1) + 3 + var7]
            );
            var7++;
            if (!var6) {
               continue label20;
            }
         } while (var1 < 0L);

         return;
      }
   }

   private static float Q(long var0, float[] var2, int var3, int var4) {
      float var6 = 0.0F;
      int var7 = 0;
      boolean var5 = false;

      float var10000;
      while (true) {
         if (var7 < 3) {
            float var8 = (var2[var3 * a(13345, 3548503826238245097L ^ var0) + var7] + var2[var3 * a(13345, 3548503826238245097L ^ var0) + 3 + var7]) * 0.5F;
            var10000 = var2[var4 * a(13345, 3548503826238245097L ^ var0) + var7];
            float var10001 = var2[var4 * a(13345, 3548503826238245097L ^ var0) + 3 + var7];
            if (var0 >= 0L) {
               var10000 += var10001;
               if (var5) {
                  break;
               }

               var10001 = 0.5F;
            }

            float var9 = var10000 * var10001;
            var6 += (var8 - var9) * (var8 - var9);
            var7++;
            if (!var5) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   private static boolean A(float[] var0, int var1, int var2, long var3) {
      Vector4f var10000 = null;
      float var10001 = 0.0F;
      float var18 = 0.0F;
      Vector4f var14 = null;
      float var6 = Float.MAX_VALUE;
      float var7 = Float.MAX_VALUE;
      float var8 = -Float.MAX_VALUE;
      float var9 = -Float.MAX_VALUE;
      byte var10 = 0;
      boolean var5 = false;
      int var11 = 0;

      int var15;
      boolean var17;
      label128: {
         label127: {
            label132: {
               while (true) {
                  label123:
                  if (var11 < a(20348, 6556917838998100008L ^ var3)) {
                     if (var5) {
                        break label132;
                     }

                     int var10002;
                     int var10003;
                     label120: {
                        var10000 = w;
                        var10002 = var1;
                        var10003 = a(31517, 2309115159994723395L ^ var3);
                        if (var3 >= 1L) {
                           if (var5) {
                              break label120;
                           }

                           var10002 = var1 * var10003;
                           var10003 = var11 & 1;
                        }

                        var10003 = var10003 == 0 ? 0 : 3;
                     }

                     int var20;
                     label114: {
                        var10001 = var0[var10002 + var10003];
                        var10003 = var1;
                        var20 = 13345;
                        if (var3 >= 0L) {
                           var10003 = var1 * a(13345, 3548502792839340925L ^ var3);
                           var20 = var11;
                           if (var5) {
                              break label114;
                           }

                           var20 = var11 & 2;
                        }

                        var20 = var20 == 0 ? 1 : 4;
                     }

                     int var10005;
                     label108: {
                        var18 = var0[var10003 + var20];
                        var20 = var1;
                        if (var3 >= 1L) {
                           var10005 = a(13345, 3548502792839340925L ^ var3);
                           if (var5) {
                              break label108;
                           }

                           var20 = var1 * var10005;
                        }

                        var10005 = (var11 & 4) == 0 ? 2 : 5;
                     }

                     label102: {
                        label101: {
                           label135: {
                              var14 = var10000.set(var10001, var18, var0[var20 + var10005], 1.0F);
                              if (var3 >= 0L) {
                                 if (var5) {
                                    break label102;
                                 }

                                 if (var3 <= 0L) {
                                    break label135;
                                 }

                                 dev.purxiy.features.hitsplash.HitsplashDrawFailures.B.transform(w);
                                 var14 = w;
                              }

                              if (!(var14.w < 0.05F)) {
                                 break label101;
                              }

                              var15 = 1;
                              if (var3 < 1L) {
                                 break;
                              }

                              var10 = 1;
                           }

                           if (!var5) {
                              break label123;
                           }
                        }

                        var14 = w;
                     }

                     float var12 = var14.x / w.w;
                     float var13 = w.y / w.w;
                     var6 = Math.min(var6, var12);
                     var7 = Math.min(var7, var13);
                     var8 = Math.max(var8, var12);
                     var9 = Math.max(var9, var13);
                     var11++;
                     if (!var5) {
                        continue;
                     }
                  }

                  if (var3 <= 1L) {
                     break label132;
                  }

                  var15 = var10;
                  break;
               }

               var17 = var5;
               if (var3 < 0L) {
                  break label128;
               }

               if (var5) {
                  break label127;
               }

               if (var15 != 0) {
                  var7 = -1.0F;
                  var6 = -1.0F;
                  var9 = 1.0F;
                  var8 = 1.0F;
               }

               var6 = Math.max(var6, -1.0F);
               var7 = Math.max(var7, -1.0F);
               var8 = Math.min(var8, 1.0F);
               var9 = Math.min(var9, 1.0F);
            }

            float var22;
            var15 = (var22 = var6 - var8) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
         }

         var17 = var5;
      }

      if (!var17) {
         label69:
         if (var15 < 0) {
            float var23;
            var15 = (var23 = var7 - var9) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            if (!var5) {
               if (var15 >= 0) {
                  break label69;
               }

               N[var2] = var6;
               N[var2 + 1] = var7;
               N[var2 + 2] = var8;
               N[var2 + 3] = var9;
               var15 = 1;
            }

            return var15 != 0;
         }

         var15 = 0;
      }

      return var15 != 0;
   }
   private static void X(Std140Builder var0, long var1, int var3, float var4) {
      double var6 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.L;
      byte var5 = 0;
      int var8 = 0;

      while (true) {
         int var10000;
         int var10001 = 13318;
         long var10002 = 6888246645553859230L ^ var1;
         label56:
         if (var8 < 128) {
            var10000 = var8;
            var10001 = var5;
            if (var1 > 1L) {
               if (var5 != 0) {
                  break label56;
               }

               var10001 = var3;
            }

            var10000 = var8 < var10001 ? P[var8] : -1;
         } else {
            if (var1 > 0L) {
               return;
            }

            var10000 = -1;
         }

         while (true) {
            label74: {
               int var9;
               label75: {
                  var9 = var10000;
                  byte var15 = var5;
                  if (var1 > 0L) {
                     if (var5 == 0) {
                        if (var9 >= 0) {
                           break label75;
                        }

                        var0.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                        var15 = var5;
                     } else {
                        var15 = var5;
                     }
                  }

                  if (var1 < 0L) {
                     if (var15 == 0) {
                        break;
                     }
                     break label74;
                  }

                  if (var15 == 0) {
                     var8++;
                     if (var5 == 0) {
                        break;
                     }
                     break label74;
                  }
               }

               HitsplashDrawFailures.Inner_w var10 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.get(var9);
               float var11 = (float)(var6 - var10.i);
               float var12 = var10.life(var6, var4);
               float var13 = Math.min(var11 / (var10.f ? 0.3F : 0.14F), 1.0F);
               float var14 = 2.4F * (1.0F - (1.0F - var13) * (1.0F - var13) * (1.0F - var13));
               var0.putVec4(
                     (float)(var10.M - dev.purxiy.features.hitsplash.HitsplashDrawFailures.d),
                     (float)(var10.z - dev.purxiy.features.hitsplash.HitsplashDrawFailures.N),
                     (float)(var10.o - dev.purxiy.features.hitsplash.HitsplashDrawFailures.v),
                     var10.t
                  )
                  .putVec4(var10.a, var10.p, (float)var10.Y, var14)
                  .putVec4(
                     var10.heat(var6, var4),
                     0.9F * dev.purxiy.features.hitsplash.HitsplashDrawFailures.smoothstep(0.62F, 1.0F, var12),
                     (float)Math.exp((double)(-var11 / 0.12F)),
                     1.0F - dev.purxiy.features.hitsplash.HitsplashDrawFailures.smoothstep(0.86F, 1.0F, var12)
                  );
               var8++;
               if (var5 == 0) {
                  break;
               }
            }

            if (var1 > 0L) {
               return;
            }

            var10000 = -1;
         }
      }
   }
   private static void U(int var0, int var1, Std140Builder var2, int var3, char var4) {
      long var5 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      double var8 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.L;
      int var10 = 0;
      byte var7 = 0;

      while (true) {
         label78:
         if (var10 < a(25196, 4339854525179549227L ^ var5)) {
            int var10000 = var10;
            if (var0 >= 0) {
               if (var10 < var3) {
                  break label78;
               }

               var2.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               if (var0 <= 0) {
                  if (var7 == 0) {
                     continue;
                  }

                  if (var0 > 0) {
                     return;
                  }
                  break label78;
               }

               var10000 = var7;
            }

            if (var10000 == 0) {
               var10++;
               if (var7 == 0) {
                  continue;
               }

               if (var0 > 0) {
                  return;
               }
            }
         } else if (var0 > 0) {
            return;
         }

         while (true) {
            label86: {
               HitsplashDrawFailures.Inner_a var11 = dev.purxiy.features.hitsplash.HitsplashDrawFailures.T.get(var10);
               float var12 = (float)(var8 - var11.h);
               float var13 = (float)(var11.i - dev.purxiy.features.hitsplash.HitsplashDrawFailures.d);
               float var14 = (float)(var11.D - dev.purxiy.features.hitsplash.HitsplashDrawFailures.N);
               float var15 = (float)(var11.l - dev.purxiy.features.hitsplash.HitsplashDrawFailures.v);
               if (var11.N) {
                  float var16 = Math.min(var12 / 0.16F, 1.0F);
                  if (var0 < 0) {
                     if (var7 == 0) {
                        break;
                     }

                     if (var0 > 0) {
                        return;
                     }
                     continue;
                  }

                  float var17 = var11.n * (0.6F + 0.8F * (float)Math.sqrt((double)var16));
                  var2.putVec4(var13, var14, var15, var17).putVec4(var13, var14, var15, -(1.0F - var16) * (1.0F - var16) * var11.G);
                  if (var7 == 0) {
                     var10++;
                     if (var7 == 0) {
                        break;
                     }
                     break label86;
                  }
               }

               var2.putVec4(var13, var14, var15, var11.n * 0.36F)
                  .putVec4(
                     var13 - (float)var11.P * 0.05F, var14 - (float)var11.r * 0.05F, var15 - (float)var11.f * 0.05F, Math.min(var12 / 0.04F, 1.0F) * var11.G
                  );
               var10++;
               if (var7 == 0) {
                  break;
               }
            }

            if (var0 > 0) {
               return;
            }
         }
      }
   }

   private static float k(long var0, int var2, int var3) {
      int var10000 = var2 >>> var3;
      short var10001 = 13592;
      long var10002 = 6189646341834587679L ^ var0;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   @Nullable
   private static GpuQuery o(long var0, CommandEncoder var2, int var3) {
      long var4 = var0 << 32 | (long)var3 << 32 >>> 32;
      boolean var6 = false;
      if (u != null) {
         int var10000;
         label31: {
            OptionalLong var7 = u.getValue();
            var10000 = 0;
            if (var3 >= 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  u.close();
                  u = null;
                  q = q + (double)var7.getAsLong() / 1000000.0;
               }

               var10000 = X + 1;
               if (var0 <= 0L) {
                  break label31;
               }

               X = var10000;
            }

            if (var10000 != a(18266, 472770643028583520L ^ var4)) {
               return var2.timerQueryBegin();
            }

            RenderBridge.LOGGER
               .info(
                  a(1386720600 - (char)-31897, 1386720600 - (char)-26415, (int)var4),
                  new Object[]{
                     String.format(Locale.ROOT, a(1386720600 - (char)-31884, -1386720600 - -14407, (int)var4), q / (double)X),
                     dev.purxiy.features.hitsplash.HitsplashDrawFailures.u.size(),
                     S,
                     dev.purxiy.features.hitsplash.HitsplashDrawFailures.T.size()
                  }
               );
            q = 0.0;
            var10000 = 0;
         }

         X = var10000;
      }

      return var2.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (j != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(j);
         }
      } catch (Exception var121) {
         var2++;
      } finally {
         ;
      }

      try {
         if (e != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(e);
         }
      } catch (Exception var119) {
         var2++;
      } finally {
         ;
      }

      try {
         if (p != null) {
            p.close();
         }
      } catch (Exception var117) {
         var2++;
      } finally {
         p = null;
      }

      try {
         if (u != null) {
            u.close();
         }
      } catch (Exception var115) {
         var2++;
      } finally {
         u = null;
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var113) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var111) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (D != null) {
            MemoryUtil.memFree(D);
         }
      } catch (Exception var109) {
         var2++;
      } finally {
         D = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 21201102126074L;
      String[] var11 = new String[23];
      int var9 = 0;
      String var8 = "¼\u0012ÎÚ@Ý\u0099\u0099!z\u001aS\u0005m\u001dÁÍ\u0094\fÎCdX+\tX\u0003\u0019)\u001d9\u0005\u009cgÿ\u0082S\u0018e\u0096aTö«/=\u0087S±lMiÀ\u0090Ø\n\u0082\"¹'0\f\u0011\u0096¡\u001f²9wÖ¦¸ V\u0002±¤_)+\u0004#Ï3Q\u000fÍyt©T\u0014\u0013Ëx\u008b «$r×\u0015¶\u0010NÀU\u0096\u009cµ§Ú\u0015¥\u0092³\u0001\u001bÄ\u0080\u0090sv\u0003üÛ\u0093+wü#\u0019¾\u0002&\b¦õ\u0095¸ÉóPÃÊz\u0093\u007f¢Ü_\u0016íÎm\u0000Dj×$\t¾\u009c¬U\u000bÊ-W\u0011\u0019\u0011Â\u0087\u0095vhïüµýBþN¤-ý\u0018\u007f\fYi\u0096\u001du¡\u0093\u0016`\u008b2m\u0013ë+\u0096aO£ó#Ý =\u009a\u0093OÀ·âAö\u0019\u001cJhM\u0090&\b\u0093¢6ÒXn\u0017\u007f¼\u0015 \bi\u0095\u009d\u001a\u001a\u0097\f\u0096T\u008b\u0012èÄ\u008cº\u0083\u001eNß\u000fX\u0007\u0093\"îÊë>I«È\u008b)vv\u001b\u0005\u008c¿Îõ·d&ËÑäìÏáö^·\u008aÿ5½r\u0001ãead\u0015T\"\u0012\u0086Þ^í¬\u0089ùÐÁ*?\u0016\u008a&²Ì5ýN\ryl©W\u0014\u001bÊ\u0001\u00ada³W\u0092\u0083ï°ÿÜÖW\u0098z¡\u008aá\nSMÊ\rpÇ{;Ò\u0019\u0097æ\u009c¬V×DKÜù!\u0094\u0088É¾x\u0080y±èQ\u0082\u009dpä\u0013P]Ò\\\u008c\u0090²2þï\u0014i8\u0002¢\u000f\u007f`\"\u008a\u009epJGS\u001aÅ\u0099\u00884B";
      int var10 = "¼\u0012ÎÚ@Ý\u0099\u0099!z\u001aS\u0005m\u001dÁÍ\u0094\fÎCdX+\tX\u0003\u0019)\u001d9\u0005\u009cgÿ\u0082S\u0018e\u0096aTö«/=\u0087S±lMiÀ\u0090Ø\n\u0082\"¹'0\f\u0011\u0096¡\u001f²9wÖ¦¸ V\u0002±¤_)+\u0004#Ï3Q\u000fÍyt©T\u0014\u0013Ëx\u008b «$r×\u0015¶\u0010NÀU\u0096\u009cµ§Ú\u0015¥\u0092³\u0001\u001bÄ\u0080\u0090sv\u0003üÛ\u0093+wü#\u0019¾\u0002&\b¦õ\u0095¸ÉóPÃÊz\u0093\u007f¢Ü_\u0016íÎm\u0000Dj×$\t¾\u009c¬U\u000bÊ-W\u0011\u0019\u0011Â\u0087\u0095vhïüµýBþN¤-ý\u0018\u007f\fYi\u0096\u001du¡\u0093\u0016`\u008b2m\u0013ë+\u0096aO£ó#Ý =\u009a\u0093OÀ·âAö\u0019\u001cJhM\u0090&\b\u0093¢6ÒXn\u0017\u007f¼\u0015 \bi\u0095\u009d\u001a\u001a\u0097\f\u0096T\u008b\u0012èÄ\u008cº\u0083\u001eNß\u000fX\u0007\u0093\"îÊë>I«È\u008b)vv\u001b\u0005\u008c¿Îõ·d&ËÑäìÏáö^·\u008aÿ5½r\u0001ãead\u0015T\"\u0012\u0086Þ^í¬\u0089ùÐÁ*?\u0016\u008a&²Ì5ýN\ryl©W\u0014\u001bÊ\u0001\u00ada³W\u0092\u0083ï°ÿÜÖW\u0098z¡\u008aá\nSMÊ\rpÇ{;Ò\u0019\u0097æ\u009c¬V×DKÜù!\u0094\u0088É¾x\u0080y±èQ\u0082\u009dpä\u0013P]Ò\\\u008c\u0090²2þï\u0014i8\u0002¢\u000f\u007f`\"\u008a\u009epJGS\u001aÅ\u0099\u00884B"
         .length();
      char var7 = '\f';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var63;
            label65: {
               char[] var36 = var10000.toCharArray();
               int var10003 = var36.length;
               int var12 = 0;
               var63 = var36;
               int _vf_len_1 = var10003;
               char[] var86;
               int var10004;
               if (var10003 <= 1) {
                  var86 = var36;
                  var10004 = var12;
               } else {
                  var63 = var36;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var86 = var36;
                  var10004 = var12;
               }

               while (true) {
                  var86[var10004] = (char)(var86[var10004] ^ switch (var12 % 7) {
                     case 0 -> 23;
                     case 1 -> 32;
                     case 2 -> 7;
                     case 3 -> 33;
                     case 4 -> 111;
                     case 5 -> 11;
                     default -> 120;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var86 = var63;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var86 = var63;
                     var10004 = var12;
                  }
               }
            }

            String var93 = new String(var63).intern();
            switch (var10001) {
               case 0:
                  if (var9 < var11.length) {
                     var11[var9++] = var93;
                  }
                  if ((var17 += var7) >= var10) {
                     break label70;
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  } else {
                     var11[var9++] = var93;
                     if ((var17 += var7) < var10) {
                        var7 = var8.charAt(var17);
                        continue label70;
                     }

                     var8 = "ß?c%ð*(\"1(ÇûÈxJ\u0003À\u0099\u0014";
                     var10 = "ß?c%ð*(\"1(ÇûÈxJ\u0003À\u0099\u0014".length();
                     var7 = 15;
                     var17 = -1;
                  }
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }

                     b = var11;
                     c = new String[23];
                     long[] var4 = new long[18];
                     int var1 = 0;
                     String var2 = "A[ó$ku!æ:\u0084Lçi\u00ad\u009dÒVÓÚH¬øó4koß\rQZ¥¿¥Ts\u008c§::ÊvCh\u0005Å#ÞKÔ\u0089Óq\u000b}Ö\u0096\u001dpö\u0095\u0099Ê\\Ô\u008c\u008b¡ó\u0013µf;\u009cÐÁjè\u0095¤Ô$IÀå\u0002Æ-þ\r\u0091\u008a¾\u008b\u0000 \u0088\u0018Ñ\u0092q£¡\u0093µ\u0096Ó\u0018VPo%\u0010-@\u0004\u008f±ÊI ¯7æãë0ê.";
                     int var3 = "A[ó$ku!æ:\u0084Lçi\u00ad\u009dÒVÓÚH¬øó4koß\rQZ¥¿¥Ts\u008c§::ÊvCh\u0005Å#ÞKÔ\u0089Óq\u000b}Ö\u0096\u001dpö\u0095\u0099Ê\\Ô\u008c\u008b¡ó\u0013µf;\u009cÐÁjè\u0095¤Ô$IÀå\u0002Æ-þ\r\u0091\u008a¾\u008b\u0000 \u0088\u0018Ñ\u0092q£¡\u0093µ\u0096Ó\u0018VPo%\u0010-@\u0004\u008f±ÊI ¯7æãë0ê."
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var43 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var43, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var43 = var1++;
                        long var69 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var94 = -1;

                        while (true) {
                           long var110 = var69 ^ var13;
                           switch (var94) {
                              case 0:
                                 var19[var43] = var110;
                                 if (var0 >= var3) {
                                    d = var4;
                                    f = new Integer[18];
                                    short var20 = 32596;
                                    U = 10176;
                                    short var21 = 21474;
                                    z = 12;
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var43 = 1143585750 - 24557;
                                    int var71 = -1143585750 - -((char)-32599);
                                    int var96 = (int)var13;
                                    Builder var23 = var22.withLocation(RenderBridge.id("pipeline/hit_splash"));
                                    var43 = 1143585750 - 24549;
                                    int var72 = 1143585750 - (char)-32747;
                                    int var97 = (int)var13;
                                    Builder var24 = var23.withVertexShader(RenderBridge.id("core/hit_splash"));
                                    var43 = 1143585750 - 24546;
                                    int var73 = 1143585750 - (char)-20504;
                                    int var98 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(RenderBridge.id("core/hit_splash"));
                                    var43 = 1143585750 - 24553;
                                    int var74 = -1143585750 - -19727;
                                    int var99 = (int)var13;
                                    Builder var26 = var25.withUniform("Fog", class_10789.field_60031);
                                    var43 = 1143585750 - 24563;
                                    int var75 = -1143585750 - -((char)-28531);
                                    int var100 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyHitSplash", class_10789.field_60031);
                                    var43 = 1143585750 - 24555;
                                    int var76 = -1143585750 - -26516;
                                    int var101 = (int)var13;
                                    Builder var28 = var27.withSampler("DepthSampler");
                                    var43 = 1143585750 - 24558;
                                    int var77 = 1143585750 - 25393;
                                    int var102 = (int)var13;
                                    j = var28.withSampler("ShapeSampler")
                                       .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    Builder var29 = RenderPipeline.builder(new Snippet[0]);
                                    var43 = 1143585750 - 24556;
                                    int var78 = -1143585750 - -((char)-23162);
                                    int var103 = (int)var13;
                                    Builder var30 = var29.withLocation(RenderBridge.id("pipeline/hit_splash_drops"));
                                    var43 = 1143585750 - 24554;
                                    int var79 = -1143585750 - -30196;
                                    int var104 = (int)var13;
                                    Builder var31 = var30.withVertexShader(RenderBridge.id("core/hit_splash_drops"));
                                    var43 = 1143585750 - 24544;
                                    int var80 = 1143585750 - (char)-26965;
                                    int var105 = (int)var13;
                                    Builder var32 = var31.withFragmentShader(RenderBridge.id("core/hit_splash_drops"));
                                    var43 = 1143585750 - 24553;
                                    int var81 = -1143585750 - -19727;
                                    int var106 = (int)var13;
                                    Builder var33 = var32.withUniform("Fog", class_10789.field_60031);
                                    var43 = 1143585750 - 24563;
                                    int var82 = -1143585750 - -((char)-28531);
                                    int var107 = (int)var13;
                                    Builder var34 = var33.withUniform("PurxiyHitSplash", class_10789.field_60031);
                                    var43 = 1143585750 - 24555;
                                    int var83 = -1143585750 - -26516;
                                    int var108 = (int)var13;
                                    e = var34.withSampler("DepthSampler")
                                       .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    P = new int[128];
                                    k = new int[128];
                                    Z = new float[768];
                                    N = new float[192];
                                    I = new float[768];
                                    i = new int[128];
                                    a = new int[128];
                                    w = new Vector4f();
                                    break label44;
                                    
                                 }
                                 break;
                              default:
                                 var19[var43] = var110;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "´ðÍ\f<t®«Ì\u0018lt§ðBÅ";
                                 var3 = "´ðÍ\f<t®«Ì\u0018lt§ðBÅ".length();
                                 var0 = 0;
                           }

                           int var45 = var0;
                           var0 += 8;
                           var5 = var2.substring(var45, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var43 = var1++;
                           var69 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var94 = 0;
                        }
                     }
                  
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 24606) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 148;
            case 1 -> 63;
            case 2 -> 81;
            case 3 -> 112;
            case 4 -> 106;
            case 5 -> 23;
            case 6 -> 202;
            case 7 -> 100;
            case 8 -> 245;
            case 9 -> 59;
            case 10 -> 86;
            case 11 -> 207;
            case 12 -> 219;
            case 13 -> 194;
            case 14 -> 143;
            case 15 -> 79;
            case 16 -> 56;
            case 17 -> 28;
            case 18 -> 193;
            case 19 -> 119;
            case 20 -> 4;
            case 21 -> 117;
            case 22 -> 78;
            case 23 -> 170;
            case 24 -> 149;
            case 25 -> 55;
            case 26 -> 49;
            case 27 -> 251;
            case 28 -> 104;
            case 29 -> 133;
            case 30 -> 231;
            case 31 -> 18;
            case 32 -> 204;
            case 33 -> 227;
            case 34 -> 241;
            case 35 -> 198;
            case 36 -> 217;
            case 37 -> 139;
            case 38 -> 240;
            case 39 -> 182;
            case 40 -> 57;
            case 41 -> 31;
            case 42 -> 216;
            case 43 -> 190;
            case 44 -> 236;
            case 45 -> 37;
            case 46 -> 165;
            case 47 -> 114;
            case 48 -> 13;
            case 49 -> 185;
            case 50 -> 82;
            case 51 -> 53;
            case 52 -> 2;
            case 53 -> 162;
            case 54 -> 248;
            case 55 -> 233;
            case 56 -> 88;
            case 57 -> 187;
            case 58 -> 60;
            case 59 -> 253;
            case 60 -> 222;
            case 61 -> 208;
            case 62 -> 124;
            case 63 -> 0;
            case 64 -> 176;
            case 65 -> 169;
            case 66 -> 188;
            case 67 -> 177;
            case 68 -> 156;
            case 69 -> 92;
            case 70 -> 65;
            case 71 -> 109;
            case 72 -> 158;
            case 73 -> 191;
            case 74 -> 141;
            case 75 -> 89;
            case 76 -> 167;
            case 77 -> 181;
            case 78 -> 66;
            case 79 -> 232;
            case 80 -> 80;
            case 81 -> 110;
            case 82 -> 163;
            case 83 -> 107;
            case 84 -> 39;
            case 85 -> 103;
            case 86 -> 6;
            case 87 -> 239;
            case 88 -> 223;
            case 89 -> 19;
            case 90 -> 122;
            case 91 -> 179;
            case 92 -> 235;
            case 93 -> 125;
            case 94 -> 76;
            case 95 -> 113;
            case 96 -> 35;
            case 97 -> 151;
            case 98 -> 74;
            case 99 -> 242;
            case 100 -> 83;
            case 101 -> 168;
            case 102 -> 131;
            case 103 -> 72;
            case 104 -> 61;
            case 105 -> 97;
            case 106 -> 43;
            case 107 -> 247;
            case 108 -> 105;
            case 109 -> 8;
            case 110 -> 178;
            case 111 -> 243;
            case 112 -> 71;
            case 113 -> 128;
            case 114 -> 184;
            case 115 -> 172;
            case 116 -> 250;
            case 117 -> 189;
            case 118 -> 200;
            case 119 -> 69;
            case 120 -> 180;
            case 121 -> 30;
            case 122 -> 99;
            case 123 -> 21;
            case 124 -> 62;
            case 125 -> 48;
            case 126 -> 153;
            case 127 -> 203;
            case 128 -> 238;
            case 129 -> 127;
            case 130 -> 47;
            case 131 -> 130;
            case 132 -> 137;
            case 133 -> 211;
            case 134 -> 246;
            case 135 -> 145;
            case 136 -> 64;
            case 137 -> 205;
            case 138 -> 7;
            case 139 -> 87;
            case 140 -> 224;
            case 141 -> 161;
            case 142 -> 10;
            case 143 -> 102;
            case 144 -> 220;
            case 145 -> 214;
            case 146 -> 45;
            case 147 -> 134;
            case 148 -> 234;
            case 149 -> 225;
            case 150 -> 44;
            case 151 -> 120;
            case 152 -> 38;
            case 153 -> 140;
            case 154 -> 142;
            case 155 -> 221;
            case 156 -> 16;
            case 157 -> 146;
            case 158 -> 54;
            case 159 -> 27;
            case 160 -> 15;
            case 161 -> 34;
            case 162 -> 5;
            case 163 -> 226;
            case 164 -> 135;
            case 165 -> 118;
            case 166 -> 108;
            case 167 -> 215;
            case 168 -> 9;
            case 169 -> 255;
            case 170 -> 1;
            case 171 -> 25;
            case 172 -> 36;
            case 173 -> 254;
            case 174 -> 46;
            case 175 -> 192;
            case 176 -> 3;
            case 177 -> 11;
            case 178 -> 33;
            case 179 -> 14;
            case 180 -> 91;
            case 181 -> 40;
            case 182 -> 58;
            case 183 -> 159;
            case 184 -> 52;
            case 185 -> 101;
            case 186 -> 196;
            case 187 -> 50;
            case 188 -> 70;
            case 189 -> 68;
            case 190 -> 41;
            case 191 -> 17;
            case 192 -> 175;
            case 193 -> 95;
            case 194 -> 147;
            case 195 -> 67;
            case 196 -> 24;
            case 197 -> 249;
            case 198 -> 116;
            case 199 -> 244;
            case 200 -> 144;
            case 201 -> 166;
            case 202 -> 115;
            case 203 -> 213;
            case 204 -> 160;
            case 205 -> 26;
            case 206 -> 20;
            case 207 -> 150;
            case 208 -> 209;
            case 209 -> 85;
            case 210 -> 199;
            case 211 -> 252;
            case 212 -> 210;
            case 213 -> 93;
            case 214 -> 111;
            case 215 -> 206;
            case 216 -> 75;
            case 217 -> 98;
            case 218 -> 195;
            case 219 -> 228;
            case 220 -> 152;
            case 221 -> 42;
            case 222 -> 84;
            case 223 -> 29;
            case 224 -> 121;
            case 225 -> 32;
            case 226 -> 132;
            case 227 -> 201;
            case 228 -> 94;
            case 229 -> 51;
            case 230 -> 229;
            case 231 -> 12;
            case 232 -> 129;
            case 233 -> 173;
            case 234 -> 164;
            case 235 -> 22;
            case 236 -> 186;
            case 237 -> 237;
            case 238 -> 77;
            case 239 -> 171;
            case 240 -> 212;
            case 241 -> 174;
            case 242 -> 197;
            case 243 -> 126;
            case 244 -> 136;
            case 245 -> 73;
            case 246 -> 90;
            case 247 -> 183;
            case 248 -> 230;
            case 249 -> 154;
            case 250 -> 123;
            case 251 -> 96;
            case 252 -> 157;
            case 253 -> 138;
            case 254 -> 155;
            default -> 218;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10944;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }
}
