package dev.purxiy.features.shockwave;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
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
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class ShockwavePipeline {
   private static final int l;
   private static final int z;
   private static final int E;
   private static final RenderPipeline d;
   private static final RenderPipeline b;
   @Nullable
   private static GpuBuffer m;
   @Nullable
   private static ByteBuffer p;
   @Nullable
   private static ByteBuffer Y;
   @Nullable
   private static GpuTexture r;
   @Nullable
   private static GpuTextureView j;
   @Nullable
   private static GpuTexture u;
   @Nullable
   private static GpuTextureView S;
   private static int O;
   private static int e;
   private static final boolean[] w;
   private static final Vector4f R;
   private static final float[] g;
   private static boolean t;
   @Nullable
   private static GpuQuery P;
   private static double H;
   private static int a;
   private static final String[] c;
   private static final String[] f;
   private static final long[] h;
   private static final Integer[] i;
   private static final long[] k;
   private static final Long[] n;

   private ShockwavePipeline() {
   }

   private static RenderPipeline j(String var0, long var1, boolean var3) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(RenderBridge.id("core/shockwave"));
      var10000 = var10000.withFragmentShader(RenderBridge.id("core/shockwave"));
      var10000 = var10000.withUniform("Fog", class_10789.field_60031);
      var10000 = var10000.withUniform("PurxiyShockwave", class_10789.field_60031);
      var10000 = var10000.withSampler("DepthSampler");
      var10000 = var10000.withSampler("SceneSampler");
      Builder var4 = var10000.withSampler("GroundSampler");
      if (var3) {
         var10000 = var4.withShaderDefine("MASKED");
         var10000.withSampler("HandMaskSampler");
      }

      return var4.withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   static void setTiming(boolean var0) {
      t = var0;
      H = 0.0;
      a = 0;
   }

   static void draw(class_310 var0) {
      long var1 = 20412104888289L;
      long var3 = var1 ^ 124695275836046L;
      long var5 = var1 ^ 46432878820837L;
      long var7 = var1 ^ 123939475731697L;
      long var9 = var1 ^ 60177997008332L;
      long var11 = var1 ^ 12430747395937L;
      long var10001 = var1 ^ 90704343724516L;
      int var13 = (int)((var1 ^ 90704343724516L) >>> 32);
      int var14 = (int)((var1 ^ 90704343724516L) << 32 >>> 56);
      int var15 = (int)(var10001 << 40 >>> 40);
      class_276 var16 = var0.method_1522();
      GpuTextureView var17 = var16.method_71639();
      GpuTexture var18 = var16.method_30277();
      GpuTextureView var19 = var16.method_71640();
      if (var17 != null && var18 != null && var19 != null && dev.purxiy.features.shockwave.ShockwaveMirrorCapture.W != null) {
         GpuDevice var20 = RenderSystem.getDevice();
         if (var20.precompilePipeline(d).isValid()) {
            if (i(var13, (byte)var14, var15)) {
               o(var20, var5, var16.field_1482, var16.field_1481);
               CommandEncoder var21 = var20.createCommandEncoder();
               C(var11);
               var21.writeToTexture(r, Y.clear(), class_1012.field_4997, 0, 0, 0, 0, 192, 64);
               var21.copyTextureToTexture(var18, u, 0, 0, 0, 0, 0, var16.field_1482, var16.field_1481);
               GpuTextureView var22 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.K ? MixinListener_Y1.handMask() : null;
               RenderPipeline var23 = var22 != null && var20.precompilePipeline(b).isValid() ? b : d;
               ShockwaveModule var24 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.Q;
               ShockwaveCustom var25 = dev.purxiy.features.shockwave.ShockwaveCustom.resolve(var24.I.get(), var24.U.argb());
               Std140Builder var26 = Std140Builder.intoBuffer(p.clear())
                  .putMat4f(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.p)
                  .putMat4f(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.L)
                  .putVec4((float)var16.field_1482, (float)var16.field_1481, var24.j.floatValue(), 0.0F)
                  .putVec4(
                     (float)((double)dev.purxiy.features.shockwave.ShockwaveMirrorCapture.v - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.r),
                     (float)((double)dev.purxiy.features.shockwave.ShockwaveMirrorCapture.d - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.j),
                     (float)((double)dev.purxiy.features.shockwave.ShockwaveMirrorCapture.l - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.G),
                     64.0F
                  )
                  .putVec4(
                     dev.purxiy.features.shockwave.ShockwaveMirrorCapture.e + 0.01F,
                     dev.purxiy.features.shockwave.ShockwaveMirrorCapture.N + 0.01F,
                     dev.purxiy.features.shockwave.ShockwaveMirrorCapture.Y * (float)var16.field_1481 * 0.5F,
                     0.0F
                  )
                  .putVec4(G(var25.o, var7, 16), G(var25.o, var7, 8), G(var25.o, var7, 0), 0.0F)
                  .putVec4(G(var25.B, var7, 16), G(var25.B, var7, 8), G(var25.B, var7, 0), 0.0F)
                  .putVec4(G(var25.O, var7, 16), G(var25.O, var7, 8), G(var25.O, var7, 0), 0.0F)
                  .putVec4(g[0], g[1], g[2], g[3]);
               var21.writeToBuffer(m.slice(), var26.get());
               class_12137 var27 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               GpuQuery var28 = t ? V(var21, var9) : null;

               try {
                  RenderPass var29 = var21.createRenderPass(() -> {
                     int var10000x = 1910345250 - 2529;
                     int var10001x = -1910345250 + -8282;
                     int var10002x = (int)var3;
                     return "Purxiy shockwave";
                  }, var17, OptionalInt.empty());

                  try {
                     var29.setPipeline(var23);
                     RenderSystem.bindDefaultUniforms(var29);
                     int var39 = -1874694210 - -10005;
                     var29.setUniform("Fog", dev.purxiy.features.shockwave.ShockwaveMirrorCapture.W);
                     int var40 = -1874694210 - -10000;
                     var29.setUniform("PurxiyShockwave", m);
                     int var41 = -1874694210 - -9996;
                     var29.bindTexture("DepthSampler", var19, var27);
                     int var42 = -1874694210 - -9999;
                     var29.bindTexture("SceneSampler", S, var27);
                     int var43 = -1874694210 - -9987;
                     var29.bindTexture("GroundSampler", j, var27);
                     if (var23 == b) {
                        int var44 = -1874694210 - -9990;
                        var29.bindTexture("HandMaskSampler", var22, var27);
                     }

                     var29.draw(0, 6);
                     int var45 = 1874694210 - 30705;
                     dev.purxiy.features.shockwave.ShockwaveMirrorCapture.metric("drawn");
                  } catch (Throwable var37) {
                     if (var29 != null) {
                        try {
                           var29.close();
                        } catch (Throwable var36) {
                           var37.addSuppressed(var36);
                        }
                     }

                     throw var37;
                  }

                  if (var29 != null) {
                     var29.close();
                  }
               } finally {
                  if (var28 != null) {
                     var21.timerQueryEnd(var28);
                     P = var28;
                  }
               }
            }
         }
      }
   }
   private static void C(long var0) {
      boolean[] var27 = null;
      byte var29 = 0;
      long var2 = var0 ^ 106997084390342L;
      long var4 = var0 ^ 52292450648531L;
      int var10000 = 26151;
      long var10001 = 517671284343971450L ^ var0;
      byte var7 = 64;
      ByteBuffer var8 = Y;
      MemoryUtil.memSet(MemoryUtil.memAddress0(var8), 0, b(21607, 8960542574608895126L ^ var0));
      int var9 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.F;
      byte var6 = 0;
      int var10 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.H;
      int var11 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.C;
      int var12 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.u;
      int var13 = var11;

      while (true) {
         if (var13 <= var12) {
            var10000 = var6;
            if (var0 < 1L) {
               break;
            }

            if (var6 != 0) {
               var10000 = var13;
               break;
            }

            int var14 = var9;

            label225: {
               while (var14 <= var10) {
                  var10000 = var13;
                  if (var0 <= 1L) {
                     break label225;
                  }

                  int var15 = var13 * var7 + var14;
                  if (var6 != 0) {
                     var10000 = var6;
                     break label225;
                  }

                  int var41;
                  label210: {
                     var27 = w;
                     float[] var10002 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i;
                     int var10003 = var6;
                     if (var0 > 0L) {
                        if (var6 == 0) {
                           if (Float.isNaN(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i[var15])) {
                              var41 = 0;
                              break label210;
                           }

                           var10002 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.D;
                           var10003 = var15;
                        } else {
                           var10003 = var15;
                        }
                     }

                     float var63;
                     var41 = (var63 = Math.abs(var10002[var10003]) - 8.0E-4F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1);
                     if (var6 == 0) {
                        if (var41 <= 0) {
                           float var64;
                           var41 = (var64 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.q[var15] - 0.004F) == 0.0F ? 0 : (var64 < 0.0F ? -1 : 1);
                           if (var6 == 0) {
                              var41 = var41 > 0 ? 1 : 0;
                           }
                        } else {
                           var41 = 1;
                        }
                     }
                  }

                  var27[var15] = ((var41) != 0);
                  var14++;
                  if (var6 != 0) {
                     break;
                  }
               }

               if (var0 >= 0L) {
                  var13++;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var0 >= 1L) {
            var13 = var11;
         }

         var10000 = var13;
         break;
      }

      while (true) {
         int var23;
         if (var0 > 0L) {
            if (var10000 <= var12) {
               var23 = var9;
            } else {
               if (var0 >= 0L) {
                  return;
               }

               var23 = var9;
            }
         } else {
            var23 = var10000;
         }

         label188:
         while (true) {
            while (true) {
               if (var23 > var10) {
                  if (var0 >= 1L) {
                     var13++;
                  }

                  if (var6 == 0) {
                     break label188;
                  }
                  break;
               }

               if (var0 >= 1L) {
                  if (var6 != 0) {
                     if (var6 == 0) {
                        break label188;
                     }
                     break;
                  }

                  label234: {
                     int var24 = var13 * var7 + var23;
                     float var16 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i[var24];
                     int var28 = ((Float.isNaN(var16)) ? 1 : 0);
                     if (var6 == 0) {
                        if ((var28) != 0) {
                           var29 = var6;
                           if (var0 <= 0L) {
                              break label234;
                           }

                           if (var6 == 0) {
                              var23++;
                              var29 = var6;
                              break label234;
                           }
                        }

                        var28 = var23;
                        if (var0 > 1L) {
                           if (var6 == 0) {
                              var28 = A(var23, var13, 1, var4, var9, var10, var11, var12) ? 1 : 0;
                           }
                        } else {
                           var28 = A(var23, var6, 1, var4, var9, var10, var11, var12) ? 1 : 0;
                        }
                     } else {
                        var28 = var28;
                     }

                     int var17;
                     label171: {
                        var17 = var28;
                        var28 = var17;
                        byte var36 = var6;
                        if (var0 >= 0L) {
                           if (var6 != 0) {
                              break label171;
                           }

                           var36 = 1;
                        }

                        if (var0 > 0L) {
                           if (var17 != var36) {
                              var28 = var23;
                              if (var0 > 0L) {
                                 if (var6 == 0) {
                                    var28 = A(var23, var13, 2, var4, var9, var10, var11, var12) ? 2 : 0;
                                 }
                              } else {
                                 var28 = var23 != 0 ? 2 : 0;
                              }
                           } else {
                              var28 = 2;
                           }
                        } else if (var36 == 0) {
                           var28 = A(var17, var13, 2, var4, var9, var10, var11, var12) ? 2 : 0;
                        }
                     }

                     int var18 = var28;
                     var28 = Math.round((var16 - (float)dev.purxiy.features.shockwave.ShockwaveMirrorCapture.l) * 256.0F);
                     short var37 = 22049;
                     long var42 = 5285133195074317951L ^ var0;
                     long var33 = (long)(var28 + 8192);
                     short var43 = 23754;
                     long var51 = 1731242322542503056L ^ var0;
                     int var19 = Math.clamp(var33, 1, 16383);
                     float var20 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.D[var24];
                     var28 = Math.round(var20 * 16384.0F);
                     short var38 = 16739;
                     var42 = 7501447487235012911L ^ var0;
                     long var35 = (long)(var28 + 32768);
                     short var45 = 1299;
                     var51 = 1952405081570344259L ^ var0;
                     int var21 = Math.clamp(var35, 0, 65535);
                     int var22 = (var13 * var7 + var23) * 3 * 4;
                     short var53 = 3496;
                     long var10004 = 3307457974174512635L ^ var0;
                     var8.put(var22, (byte)(var19 >> 6));
                     int var39 = var22 + 1;
                     short var54 = 6841;
                     var10004 = 6017165648886129395L ^ var0;
                     var8.put(var39, (byte)((var19 & 63) << 2 | var17 | var18));
                     int var40 = var22 + 2;
                     short var55 = 16902;
                     var10004 = 2900360252074277451L ^ var0;
                     var8.put(var40, (byte)(var21 >> 8));
                     var8.put(var22 + 3, (byte)var21);
                     var8.put(var22 + 4, (byte)Math.round(Math.clamp(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.q[var24], 0.0F, 1.0F) * 255.0F));
                     var8.put(var22 + 5, (byte)Math.round(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.S[var24] * 255.0F));
                     short var46 = 16575;
                     var51 = 5753613565417240804L ^ var0;
                     var8.put(var22 + 7, (byte)-1);
                     short var47 = 22327;
                     var51 = 4893735907895160689L ^ var0;
                     var8.put(var22 + 8, Q(var16, var20, var23 - 1, var13, var9, var10, var2, var11, var12));
                     short var48 = 5274;
                     var51 = 1166376115771665621L ^ var0;
                     var8.put(var22 + 9, Q(var16, var20, var23 + 1, var13, var9, var10, var2, var11, var12));
                     short var49 = 22537;
                     var51 = 7759737014951911490L ^ var0;
                     var8.put(var22 + 10, Q(var16, var20, var23, var13 - 1, var9, var10, var2, var11, var12));
                     short var50 = 30884;
                     var51 = 4039176899317825788L ^ var0;
                     var8.put(var22 + 11, Q(var16, var20, var23, var13 + 1, var9, var10, var2, var11, var12));
                     var23++;
                     var29 = var6;
                  }

                  if (var29 == 0) {
                     continue;
                  }

                  if (var0 >= 1L) {
                     var13++;
                  }

                  if (var6 == 0) {
                     break label188;
                  }
                  break;
               }

               if (var6 == 0) {
                  break label188;
               }
               break;
            }

            if (var0 >= 0L) {
               return;
            }

            var23 = var9;
         }

         var10000 = var13;
      }
   }

   private static byte Q(float var0, float var1, int var2, int var3, int var4, int var5, long var6, int var8, int var9) {
      float var12;
      float var18;
      label67: {
         float var11;
         label69: {
            var11 = var0;
            var12 = 0.0F;
            byte var10 = 0;
            int var10000 = var2;
            int var10001 = var10;
            if (var6 >= 1L) {
               if (var10 == 0) {
                  if (var2 < var4) {
                     break label69;
                  }

                  var10000 = var2;
               }

               var10001 = var10;
            }

            if (var6 > 0L) {
               if (var10001 == 0) {
                  if (var10000 > var5) {
                     break label69;
                  }

                  var10000 = var3;
               }

               var10001 = var10;
            }

            if (var6 > 1L) {
               if (var10001 == 0) {
                  if (var10000 < var8) {
                     break label69;
                  }

                  var10000 = var3;
               }

               var10001 = var10;
            }

            label70: {
               if (var6 > 1L) {
                  if (var10001 != 0) {
                     break label70;
                  }

                  var10001 = var9;
               }

               if (var6 >= 0L) {
                  if (var10000 > var10001) {
                     break label69;
                  }

                  short var21 = 23425;
                  long var10002 = 3248719054207066139L ^ var6;
                  var10000 = var3 * 64;
                  var10001 = var2;
               }

               var10000 += var10001;
            }

            int var13 = var10000;
            var18 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i[var13];
            if (var10 != 0) {
               break label67;
            }

            if (!Float.isNaN(var18)) {
               var11 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i[var13];
               var12 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.D[var13];
            }
         }

         var18 = var11 - var12 - (var0 - var1);
      }

      float var17 = var18;
      float var14 = var1 - var12;
      float var15 = Math.max(Math.min(var17, var14), 0.0F);
      float var16 = Math.max(Math.min(-var17, -var14), 0.0F);
      int var19 = Math.round((var15 - var16) * 512.0F);
      short var22 = 1481;
      long var23 = 7975204664166645313L ^ var6;
      long var20 = (long)(var19 + 128);
      short var24 = 13641;
      long var10003 = 6217681243776306902L ^ var6;
      return (byte)Math.clamp(var20, 0, 255);
   }

   private static boolean A(int var0, int var1, int var2, long var3, int var5, int var6, int var7, int var8) {
      boolean var13 = false;
      short var10001 = 23425;
      long var10002 = 3248654554967384590L ^ var3;
      byte var10 = 64;
      int var11 = Math.max(var1 - var2, var7);
      boolean var9 = false;

      int var10000;
      while (true) {
         if (var11 <= Math.min(var1 + var2, var8)) {
            var10000 = var0 - var2;
            if (var3 >= 1L) {
               if (var9) {
                  break;
               }

               var10000 = Math.max(var10000, var5);
            }

            int var12 = var10000;

            label47: {
               while (true) {
                  if (var12 <= Math.min(var0 + var2, var6)) {
                     var13 = var9;
                     if (var3 <= 1L) {
                        break label47;
                     }

                     if (var9) {
                        break;
                     }

                     boolean var14 = w[var11 * var10 + var12];
                     if (var9) {
                        return var14;
                     }

                     if (var14) {
                        return true;
                     }

                     var12++;
                     if (!var9) {
                        continue;
                     }
                  }

                  if (var3 >= 1L) {
                     var11++;
                  }
                  break;
               }

               var13 = var9;
            }

            if (!var13) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000 != 0;
   }

   private static boolean i(int var0, byte var1, int var2) {
      byte var10000 = 0;
      byte var26 = 0;
      int var33 = 0;
      long var3 = (long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var2 << 40 >>> 40;
      float var6 = Float.MAX_VALUE;
      float var7 = -Float.MAX_VALUE;
      byte var5 = 0;
      int var8 = a(23425, 3248780490749818200L ^ var3);
      int var9 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.C;

      float var29;
      label165: {
         label164: {
            while (true) {
               if (var9 <= dev.purxiy.features.shockwave.ShockwaveMirrorCapture.u) {
                  var10000 = var5;
                  if (var0 <= 0) {
                     break label164;
                  }

                  if (var5 != 0) {
                     break;
                  }

                  int var10 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.F;

                  label158: {
                     while (true) {
                        if (var10 <= dev.purxiy.features.shockwave.ShockwaveMirrorCapture.H) {
                           var26 = var5;
                           if (var0 < 0) {
                              break label158;
                           }

                           if (var5 != 0) {
                              break;
                           }

                           float var11 = dev.purxiy.features.shockwave.ShockwaveMirrorCapture.i[var9 * var8 + var10];
                           byte var27 = var5;
                           if (var2 >= 0) {
                              if (var5 == 0) {
                                 label148: {
                                    var29 = var11;
                                    if (var2 > 0) {
                                       if (Float.isNaN(var11)) {
                                          break label148;
                                       }

                                       var6 = Math.min(var6, var11);
                                       var29 = Math.max(var7, var11);
                                    }

                                    var7 = var29;
                                 }

                                 var10++;
                              }

                              var27 = var5;
                           }

                           if (var27 == 0) {
                              continue;
                           }
                        }

                        if (var1 >= 0) {
                           var9++;
                        }
                        break;
                     }

                     var26 = var5;
                  }

                  if (var26 == 0) {
                     continue;
                  }
               }

               if (var0 >= 0) {
                  var29 = var6;
                  if (var5 != 0) {
                     break label165;
                  }

                  float var36;
                  int var30 = (var36 = var6 - var7) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
                  if (var1 <= 0) {
                     return var30 != 0;
                  }

                  if (var30 > 0) {
                     return false;
                  }
               }
               break;
            }

            var10000 = (byte)(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.v + dev.purxiy.features.shockwave.ShockwaveMirrorCapture.F);
         }

         var29 = (float)((double)var10000 - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.r);
      }

      float var23 = var29;
      float var24 = (float)((double)(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.v + dev.purxiy.features.shockwave.ShockwaveMirrorCapture.H + 1) - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.r);
      float var25 = (float)((double)(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.d + dev.purxiy.features.shockwave.ShockwaveMirrorCapture.C) - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.j);
      float var12 = (float)((double)(dev.purxiy.features.shockwave.ShockwaveMirrorCapture.d + dev.purxiy.features.shockwave.ShockwaveMirrorCapture.u + 1) - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.j);
      float var13 = (float)((double)(var6 - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.N - 0.05F) - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.G);
      float var14 = (float)((double)(var7 + dev.purxiy.features.shockwave.ShockwaveMirrorCapture.e + 0.05F) - dev.purxiy.features.shockwave.ShockwaveMirrorCapture.G);
      float var15 = Float.MAX_VALUE;
      float var16 = Float.MAX_VALUE;
      float var17 = -Float.MAX_VALUE;
      float var18 = -Float.MAX_VALUE;
      byte var19 = 0;
      int var20 = 0;

      float var10001;
      label176: {
         label177: {
            label178: {
               while (true) {
                  label110:
                  if (var20 < a(22327, 4893816105640770036L ^ var3)) {
                     if (var5 != 0) {
                        break label178;
                     }

                     R.set((var20 & 1) == 0 ? var23 : var24, (var20 & 2) == 0 ? var13 : var14, (var20 & 4) == 0 ? var25 : var12, 1.0F);
                     dev.purxiy.features.shockwave.ShockwaveMirrorCapture.p.transform(R);
                     Vector4f var31 = R;
                     if (var5 == 0) {
                        label105: {
                           float var37;
                           int var32 = (var37 = R.w - 0.05F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                           if (var1 >= 0) {
                              if (var32 >= 0) {
                                 break label105;
                              }

                              var33 = 1;
                              if (var1 <= 0) {
                                 break;
                              }

                              var19 = 1;
                              var32 = var5;
                           }

                           if (var32 == 0) {
                              break label110;
                           }
                        }

                        var31 = R;
                     }

                     float var21 = var31.x / R.w;
                     float var22 = R.y / R.w;
                     var15 = Math.min(var15, var21);
                     var16 = Math.min(var16, var22);
                     var17 = Math.max(var17, var21);
                     var18 = Math.max(var18, var22);
                     var20++;
                     if (var5 == 0) {
                        continue;
                     }
                  }

                  if (var0 < 0) {
                     break label178;
                  }

                  var33 = var19;
                  break;
               }

               if (var5 != 0) {
                  break label177;
               }

               if (var33 != 0) {
                  var16 = -1.0F;
                  var15 = -1.0F;
                  var18 = 1.0F;
                  var17 = 1.0F;
               }

               g[0] = Math.max(var15, -1.0F);
               g[1] = Math.max(var16, -1.0F);
               g[2] = Math.min(var17, 1.0F);
               g[3] = Math.min(var18, 1.0F);
            }

            var29 = g[0];
            var10001 = g[2];
            if (var5 != 0) {
               break label176;
            }

            float var38;
            var33 = (var38 = var29 - var10001) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
         }

         if (var33 >= 0) {
            return false;
         }

         var29 = g[1];
         var10001 = g[3];
      }

      float var39;
      int var35 = (var39 = var29 - var10001) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
      if (var5 != 0) {
         return var35 != 0;
      } else {
         return (var35 < 0 );
      }
   }

   private static void o(GpuDevice var0, long var1, int var3, int var4) {
      long var5 = var1 ^ 67945601137270L;
      long var7 = var1 ^ 68732630333130L;
      long var9 = var1 ^ 85987551603803L;
      boolean var11 = false;
      if (m == null) {
         Supplier var10001 = RenderBridge.label(() -> {
            int var10000x = -1105837590 - -20326;
            int var10001x = 1105837590 - (char)-18769;
            int var10002x = (int)var5;
            return "Purxiy shockwave";
         });
         short var10002 = 25033;
         long var10003 = 2651693789902504722L ^ var1;
         m = var0.createBuffer(var10001, 136, b(26464, 5389656901458191636L ^ var1));
         short var10000 = 8314;
         long var15 = 8858566789102224041L ^ var1;
         p = MemoryUtil.memAlloc(240);
         var10000 = 28327;
         long var16 = 9084079421564161141L ^ var1;
         Y = MemoryUtil.memAlloc(49152);
         var10001 = () -> {
            int var10000x = -435545610 + -4731;
            int var10001x = -435545610 - -23067;
            int var10002x = (int)var9;
            return "Purxiy shockwave ground";
         };
         short var10004 = 23482;
         long var10005 = 6834927687162116463L ^ var1;
         short var20 = 23425;
         long var10006 = 3248648808108407129L ^ var1;
         r = var0.createTexture(var10001, 5, TextureFormat.RGBA8, 192, 64, 1, 1);
         j = var0.createTextureView(r);
      }

      GpuTexture var13 = u;
      int var18 = 0;
      if (var1 > 1L) {
         if (true) {
            label38:
            if (u != null) {
               int var14 = O;
               var18 = 0;
               if (var1 >= 0L) {
                  if (true) {
                     if (O != var3) {
                        break label38;
                     }

                     var14 = e;
                  }

                  var18 = var4;
               }

               if (var14 == var18) {
                  return;
               }
            }

            var13 = u;
         }

         var18 = 0;
      }

      if ((var18 == 0)) {
         if (var13 != null) {
            S.close();
            u.close();
         }

         var13 = var0.createTexture(() -> {
            int var10000x = 2138931330 + (char)-25234;
            int var10001x = -2138931330 + -((char)-27534);
            int var10002x = (int)var7;
            return "Purxiy shockwave scene";
         }, 5, TextureFormat.RGBA8, var3, var4, 1, 1);
      }

      u = var13;
      S = var0.createTextureView(u);
      O = var3;
      e = var4;
   }

   private static float G(int var0, long var1, int var3) {
      int var10000 = var0 >>> var3;
      short var10001 = 8298;
      long var10002 = 5411090221514492847L ^ var1;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   @Nullable
   private static GpuQuery V(CommandEncoder var0, long var1) {
      boolean var3 = false;
      if (P != null) {
         OptionalLong var4 = P.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         P.close();
         P = null;
         H = H + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++a;
         long var10002 = 772576706540576502L ^ var1;
         if (var10000 == 240) {
            int var6 = 664787040 - 6963;
            RenderBridge.LOGGER
               .info(
                  "Purxiy shockwave: {} ms GPU per frame ({} waves)",
                  String.format(Locale.ROOT, "%.3f", H / (double)a),
                  dev.purxiy.features.shockwave.ShockwaveMirrorCapture.T.size()
               );
            H = 0.0;
            a = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (d != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(d);
         }
      } catch (Exception var232) {
         var2++;
      } finally {
         ;
      }

      try {
         if (b != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(b);
         }
      } catch (Exception var230) {
         var2++;
      } finally {
         ;
      }

      try {
         if (j != null) {
            j.close();
         }
      } catch (Exception var228) {
         var2++;
      } finally {
         j = null;
      }

      try {
         if (S != null) {
            S.close();
         }
      } catch (Exception var226) {
         var2++;
      } finally {
         S = null;
      }

      try {
         if (P != null) {
            P.close();
         }
      } catch (Exception var224) {
         var2++;
      } finally {
         P = null;
      }

      try {
         if (m != null) {
            m.close();
         }
      } catch (Exception var222) {
         var2++;
      } finally {
         m = null;
      }

      try {
         if (r != null) {
            r.close();
         }
      } catch (Exception var220) {
         var2++;
      } finally {
         r = null;
      }

      try {
         if (u != null) {
            u.close();
         }
      } catch (Exception var218) {
         var2++;
      } finally {
         u = null;
      }

      try {
         if (p != null) {
            MemoryUtil.memFree(p);
         }
      } catch (Exception var216) {
         var2++;
      } finally {
         p = null;
      }

      try {
         if (Y != null) {
            MemoryUtil.memFree(Y);
         }
      } catch (Exception var214) {
         var2++;
      } finally {
         Y = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var19 = 105401915166618L;
      long var21 = var19 ^ 128650883601940L;
      String[] var17 = new String[26];
      int var15 = 0;
      String var14 = "7!\u0093\fò?~·\u000e\u0098\u0013¾\u0000çö¸\f\u001f\u008cÃÁ¹VågÞÜ-ß\u000eôE\u007f¢+)\u0011®{ ú¤wj\u0010Ð\u001d®íWtXR\u0018¤èª¢äBë\u000f-\u001a\u0011\r hÕÊ³Ãr×îÃ\f\f\u0004\u0017@nsú\u0010ò`nú\u0089\u0006b?g(G¤\u00109\u000f\u0093¯ð<¬[\u0086\u0085;\u008eØ`\r{\rÊý\u0005\u001b\u009b\u001bU\u0013¡Ãu´ú\rîÚ\u0081ÿ\u000b\u0087G\u0080ã±=úó\u000fº\u0010ãLþ@\u001eÏÊc]Ã\u000bA°\f\u0014µB:3p\u0018£aDÚÌ\u0010\u0019\u0085Í[\u0087ÔA\u008c_ê¢_ \u001b\u0085^\u0017ó»Ê9ÛîÉ\u0001*Î®çjM[Þo\u0098l0\u0012\u0013¢\u000f«'Æ áJ}\u0096¾)nÏ¦4¾\u001b\bkgú¶ÙOdÞà\u008e\u0092jmÍ¿©~dC\u008d3w²c\u0013L0i\u0004\u0099Î±\u0010\u0084Þ\u00835\u009b\u0098Ì¢\u008f#ï`,\u0092g\u0014äþ+|X#}z?KjøP·}\u008a£ÙãÙ !wáò\u001b\u0004\u00894\u001fæ\u000fÔ6)\u0002\u001c\u000eÂ\u001eI8\u0090íypE\u0016*sñ ¼Í%e·B\u001dv\u001c\u007f\u0095\u0098¶DF7\u007f³\t<IiÂ\u0013çÓê\r\u0005m\u001b¸Åã\t-\u00197ï#\u009a=\u008bt";
      int var16 = "7!\u0093\fò?~·\u000e\u0098\u0013¾\u0000çö¸\f\u001f\u008cÃÁ¹VågÞÜ-ß\u000eôE\u007f¢+)\u0011®{ ú¤wj\u0010Ð\u001d®íWtXR\u0018¤èª¢äBë\u000f-\u001a\u0011\r hÕÊ³Ãr×îÃ\f\f\u0004\u0017@nsú\u0010ò`nú\u0089\u0006b?g(G¤\u00109\u000f\u0093¯ð<¬[\u0086\u0085;\u008eØ`\r{\rÊý\u0005\u001b\u009b\u001bU\u0013¡Ãu´ú\rîÚ\u0081ÿ\u000b\u0087G\u0080ã±=úó\u000fº\u0010ãLþ@\u001eÏÊc]Ã\u000bA°\f\u0014µB:3p\u0018£aDÚÌ\u0010\u0019\u0085Í[\u0087ÔA\u008c_ê¢_ \u001b\u0085^\u0017ó»Ê9ÛîÉ\u0001*Î®çjM[Þo\u0098l0\u0012\u0013¢\u000f«'Æ áJ}\u0096¾)nÏ¦4¾\u001b\bkgú¶ÙOdÞà\u008e\u0092jmÍ¿©~dC\u008d3w²c\u0013L0i\u0004\u0099Î±\u0010\u0084Þ\u00835\u009b\u0098Ì¢\u008f#ï`,\u0092g\u0014äþ+|X#}z?KjøP·}\u008a£ÙãÙ !wáò\u001b\u0004\u00894\u001fæ\u000fÔ6)\u0002\u001c\u000eÂ\u001eI8\u0090íypE\u0016*sñ ¼Í%e·B\u001dv\u001c\u007f\u0095\u0098¶DF7\u007f³\t<IiÂ\u0013çÓê\r\u0005m\u001b¸Åã\t-\u00197ï#\u009a=\u008bt"
         .length();
      char var13 = 3;
      int var25 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var25, var25 + var13);
         int var10001 = -1;

         while (true) {
            char[] var53;
            label74: {
               char[] var34 = var10000.toCharArray();
               int var10003 = var34.length;
               int var18 = 0;
               var53 = var34;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var34;
                  var10004 = var18;
               } else {
                  var53 = var34;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var65 = var34;
                  var10004 = var18;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var18 % 7) {
                     case 0 -> 28;
                     case 1 -> 85;
                     case 2 -> 31;
                     case 3 -> 71;
                     case 4 -> 52;
                     case 5 -> 47;
                     default -> 80;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var53;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var65 = var53;
                     var10004 = var18;
                  }
               }
            }

            String var72 = new String(var53).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var72;
                  if ((var25 += var13) >= var16) {
                     c = var17;
                     f = new String[26];
                     long[] var10 = new long[25];
                     int var7 = 0;
                     String var8 = "\u0000Ñ\u0004Õ\u0082»ieÀlêÁDô~\u0004Ì2_U[\u0087Ä\u0087ÿp\u0001}L\u0002ù lñs¶^ø|u\nU\u0013\u009dÜ,ßù\u009em\u009b\u001cUqgíc2wV/lªõ\u0088Ä\u0017@\u001d\u000f±ëò\u0090#áÿI?Çó²Á\u009eWf\u001b\u0083\b·åJ\u0097n?Ú¨^f\f\u0019i\u0094\u0011,?¥´å\u0088\u0092ç×BsKÉ\u0016å¦=®\u0097¨\u001e\fD1ÅIH\u0007\u00109\u001a\u001dúºPòÞ\u00ad\u000bÆ\u0016ùØ\u0017Ð_Þ5\u00935\u009ahH0]YgïÐõ\u00196\u0085Öò,@¸ß\u0014GR\u008aw\u001e\u008aÈÁ\u0093±";
                     int var9 = "\u0000Ñ\u0004Õ\u0082»ieÀlêÁDô~\u0004Ì2_U[\u0087Ä\u0087ÿp\u0001}L\u0002ù lñs¶^ø|u\nU\u0013\u009dÜ,ßù\u009em\u009b\u001cUqgíc2wV/lªõ\u0088Ä\u0017@\u001d\u000f±ëò\u0090#áÿI?Çó²Á\u009eWf\u001b\u0083\b·åJ\u0097n?Ú¨^f\f\u0019i\u0094\u0011,?¥´å\u0088\u0092ç×BsKÉ\u0016å¦=®\u0097¨\u001e\fD1ÅIH\u0007\u00109\u001a\u001dúºPòÞ\u00ad\u000bÆ\u0016ùØ\u0017Ð_Þ5\u00935\u009ahH0]YgïÐõ\u00196\u0085Öò,@¸ß\u0014GR\u008aw\u001e\u008aÈÁ\u0093±"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var41 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var41, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var41 = var7++;
                        long var59 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var73 = -1;

                        while (true) {
                           long var77 = var59 ^ var19;
                           switch (var73) {
                              case 0:
                                 var27[var41] = var77;
                                 if (var6 >= var9) {
                                    h = var10;
                                    i = new Integer[25];
                                    short var28 = 17613;
                                    E = 49152;
                                    short var29 = 2906;
                                    z = 3;
                                    short var30 = 24260;
                                    l = 240;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "JË\u008f\u0013Ôn\u0018z|Z{ý;ïë\u008c";
                                    int var3 = "JË\u008f\u0013Ôn\u0018z|Z{ý;ïë\u008c".length();
                                    int var0 = 0;

                                    do {
                                       int var47 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var47, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var47 = var1++;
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
                                          ^ var19;
                                       byte var75 = -1;
                                       var4[var47] = var77;
                                    } while (var0 < var3);

                                    k = var4;
                                    n = new Long[2];
                                    int var31 = -877251510 + -7589;
                                    var41 = -877251510 + -9616;
                                    int var61 = (int)var19;
                                    d = j("shockwave", var21, false);
                                    int var32 = -877251510 + -7565;
                                    var41 = -877251510 - -9727;
                                    int var62 = (int)var19;
                                    b = j("shockwave_masked", var21, true);
                                    w = new boolean[4096];
                                    R = new Vector4f();
                                    g = new float[4];
                                    break label79;
                                 }
                                 break;
                              default:
                                 var27[var41] = var77;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "%|\u00914æhAg:á®þW\u0016Èc";
                                 var9 = "%|\u00914æhAg:á®þW\u0016Èc".length();
                                 var6 = 0;
                           }

                           int var43 = var6;
                           var6 += 8;
                           var11 = var8.substring(var43, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var41 = var7++;
                           var59 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var73 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var25);
                  break;
               default:
                  var17[var15++] = var72;
                  if ((var25 += var13) < var16) {
                     var13 = var14.charAt(var25);
                     continue label79;
                  }

                  var14 = "`Ûy\u000e$Ôe\u0090hoyfv¹[\u0087C\u000e";
                  var16 = "`Ûy\u000e$Ôe\u0090hoyfv¹[\u0087C\u000e".length();
                  var13 = 3;
                  var25 = -1;
            }

            var10000 = var14.substring(++var25, var25 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 22826) & 65535;
      if (f[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 117;
            case 1 -> 202;
            case 2 -> 170;
            case 3 -> 183;
            case 4 -> 40;
            case 5 -> 93;
            case 6 -> 38;
            case 7 -> 126;
            case 8 -> 253;
            case 9 -> 110;
            case 10 -> 222;
            case 11 -> 232;
            case 12 -> 113;
            case 13 -> 87;
            case 14 -> 169;
            case 15 -> 215;
            case 16 -> 91;
            case 17 -> 83;
            case 18 -> 226;
            case 19 -> 248;
            case 20 -> 42;
            case 21 -> 167;
            case 22 -> 90;
            case 23 -> 209;
            case 24 -> 101;
            case 25 -> 26;
            case 26 -> 89;
            case 27 -> 243;
            case 28 -> 125;
            case 29 -> 250;
            case 30 -> 37;
            case 31 -> 199;
            case 32 -> 205;
            case 33 -> 59;
            case 34 -> 52;
            case 35 -> 85;
            case 36 -> 119;
            case 37 -> 160;
            case 38 -> 230;
            case 39 -> 121;
            case 40 -> 55;
            case 41 -> 36;
            case 42 -> 176;
            case 43 -> 153;
            case 44 -> 131;
            case 45 -> 154;
            case 46 -> 235;
            case 47 -> 104;
            case 48 -> 216;
            case 49 -> 100;
            case 50 -> 240;
            case 51 -> 20;
            case 52 -> 193;
            case 53 -> 192;
            case 54 -> 92;
            case 55 -> 224;
            case 56 -> 234;
            case 57 -> 254;
            case 58 -> 21;
            case 59 -> 72;
            case 60 -> 22;
            case 61 -> 238;
            case 62 -> 221;
            case 63 -> 156;
            case 64 -> 149;
            case 65 -> 118;
            case 66 -> 227;
            case 67 -> 1;
            case 68 -> 182;
            case 69 -> 49;
            case 70 -> 237;
            case 71 -> 18;
            case 72 -> 207;
            case 73 -> 2;
            case 74 -> 10;
            case 75 -> 152;
            case 76 -> 57;
            case 77 -> 145;
            case 78 -> 9;
            case 79 -> 191;
            case 80 -> 141;
            case 81 -> 177;
            case 82 -> 139;
            case 83 -> 111;
            case 84 -> 32;
            case 85 -> 23;
            case 86 -> 94;
            case 87 -> 19;
            case 88 -> 16;
            case 89 -> 0;
            case 90 -> 34;
            case 91 -> 245;
            case 92 -> 135;
            case 93 -> 166;
            case 94 -> 212;
            case 95 -> 197;
            case 96 -> 249;
            case 97 -> 175;
            case 98 -> 200;
            case 99 -> 98;
            case 100 -> 84;
            case 101 -> 165;
            case 102 -> 82;
            case 103 -> 105;
            case 104 -> 54;
            case 105 -> 225;
            case 106 -> 41;
            case 107 -> 196;
            case 108 -> 124;
            case 109 -> 62;
            case 110 -> 67;
            case 111 -> 56;
            case 112 -> 130;
            case 113 -> 155;
            case 114 -> 187;
            case 115 -> 28;
            case 116 -> 133;
            case 117 -> 219;
            case 118 -> 64;
            case 119 -> 88;
            case 120 -> 173;
            case 121 -> 14;
            case 122 -> 132;
            case 123 -> 189;
            case 124 -> 12;
            case 125 -> 60;
            case 126 -> 46;
            case 127 -> 114;
            case 128 -> 4;
            case 129 -> 120;
            case 130 -> 150;
            case 131 -> 61;
            case 132 -> 13;
            case 133 -> 8;
            case 134 -> 185;
            case 135 -> 231;
            case 136 -> 229;
            case 137 -> 241;
            case 138 -> 223;
            case 139 -> 33;
            case 140 -> 81;
            case 141 -> 201;
            case 142 -> 138;
            case 143 -> 24;
            case 144 -> 128;
            case 145 -> 80;
            case 146 -> 251;
            case 147 -> 96;
            case 148 -> 188;
            case 149 -> 204;
            case 150 -> 47;
            case 151 -> 107;
            case 152 -> 58;
            case 153 -> 77;
            case 154 -> 53;
            case 155 -> 50;
            case 156 -> 69;
            case 157 -> 148;
            case 158 -> 115;
            case 159 -> 65;
            case 160 -> 17;
            case 161 -> 75;
            case 162 -> 181;
            case 163 -> 3;
            case 164 -> 172;
            case 165 -> 137;
            case 166 -> 239;
            case 167 -> 171;
            case 168 -> 228;
            case 169 -> 123;
            case 170 -> 195;
            case 171 -> 233;
            case 172 -> 246;
            case 173 -> 70;
            case 174 -> 194;
            case 175 -> 5;
            case 176 -> 129;
            case 177 -> 31;
            case 178 -> 214;
            case 179 -> 51;
            case 180 -> 136;
            case 181 -> 7;
            case 182 -> 134;
            case 183 -> 86;
            case 184 -> 236;
            case 185 -> 203;
            case 186 -> 178;
            case 187 -> 48;
            case 188 -> 109;
            case 189 -> 211;
            case 190 -> 247;
            case 191 -> 161;
            case 192 -> 162;
            case 193 -> 76;
            case 194 -> 151;
            case 195 -> 184;
            case 196 -> 68;
            case 197 -> 102;
            case 198 -> 73;
            case 199 -> 112;
            case 200 -> 159;
            case 201 -> 158;
            case 202 -> 11;
            case 203 -> 122;
            case 204 -> 79;
            case 205 -> 43;
            case 206 -> 99;
            case 207 -> 146;
            case 208 -> 186;
            case 209 -> 74;
            case 210 -> 39;
            case 211 -> 208;
            case 212 -> 35;
            case 213 -> 179;
            case 214 -> 213;
            case 215 -> 108;
            case 216 -> 45;
            case 217 -> 190;
            case 218 -> 116;
            case 219 -> 78;
            case 220 -> 6;
            case 221 -> 144;
            case 222 -> 217;
            case 223 -> 174;
            case 224 -> 44;
            case 225 -> 27;
            case 226 -> 95;
            case 227 -> 15;
            case 228 -> 255;
            case 229 -> 97;
            case 230 -> 252;
            case 231 -> 180;
            case 232 -> 198;
            case 233 -> 157;
            case 234 -> 218;
            case 235 -> 206;
            case 236 -> 140;
            case 237 -> 63;
            case 238 -> 30;
            case 239 -> 143;
            case 240 -> 164;
            case 241 -> 168;
            case 242 -> 220;
            case 243 -> 106;
            case 244 -> 244;
            case 245 -> 25;
            case 246 -> 66;
            case 247 -> 29;
            case 248 -> 147;
            case 249 -> 210;
            case 250 -> 103;
            case 251 -> 71;
            case 252 -> 242;
            case 253 -> 127;
            case 254 -> 142;
            default -> 163;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20702;
      if (i[var3] == null) {
         i[var3] = (int)(h[var3] ^ var1);
      }

      return i[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 12400) & 32767;
      if (n[var3] == null) {
         n[var3] = k[var3] ^ var1;
      }

      return n[var3];
   }
}
