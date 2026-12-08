package dev.purxiy.features.chroma;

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
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Iterator;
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
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class ChromaPipeline {
   private static final int q;
   private static final RenderPipeline[] e;
   @Nullable
   private static GpuBuffer x;
   @Nullable
   private static ByteBuffer A;
   @Nullable
   private static GpuTexture u;
   @Nullable
   private static GpuTextureView L;
   @Nullable
   private static ByteBuffer I;
   @Nullable
   private static GpuTexture R;
   @Nullable
   private static GpuTextureView D;
   @Nullable
   private static GpuTexture J;
   @Nullable
   private static GpuTexture h;
   @Nullable
   private static GpuTextureView g;
   @Nullable
   private static GpuTextureView i;
   private static int f;
   private static int Q;
   private static boolean H;
   private static boolean B;
   private static boolean o;
   @Nullable
   private static GpuQuery Y;
   private static double N;
   private static int y;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long j;

   private ChromaPipeline() {
   }

   private static RenderPipeline j(int var0, char var1, boolean var2, short var3, boolean var4) {
      long var5 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      boolean var7 = false;
      int var8 = (var2 ? 1 : 0) | (var4 ? 2 : 0);
      if (e[var8] != null) {
         return e[var8];
      } else {
         String var13;
         Builder var10000;
         label46: {
            var10000 = RenderPipeline.builder(new Snippet[0]);
            int var10001 = ((var2) ? 1 : 0);
            if (var1 >= 0) {
               if (!var2) {
                  var13 = "";
                  break label46;
               }

               var10001 = -2036172450 + -10677;
            }

            var13 = a(var10001, -2036172450 + -2684, (int)var5);
         }

         String var14;
         label40: {
            int var10002 = ((var4) ? 1 : 0);
            if (var3 >= 0) {
               if (!var4) {
                  var14 = "";
                  break label40;
               }

               var10002 = -2036172450 + -10670;
            }

            var14 = a(var10002, -2036172450 + -26540, (int)var5);
         }

         String var11 = var14;
         String var12 = var13;
         Builder var9 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(-2036172450 + -10675, -2036172450 - -79, (int)var5) + var12 + var11))
            .withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(-2036172450 + -10663, -2036172450 + -6673, (int)var5)))
            .withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(-2036172450 + -10671, 2036172450 + 29497, (int)var5)))
            .withUniform(a(-2036172450 + -10657, 2036172450 + 2985, (int)var5), class_10789.field_60031)
            .withSampler(a(-2036172450 + -10666, -2036172450 + -16757, (int)var5))
            .withSampler(a(-2036172450 + -10655, -2036172450 + -30097, (int)var5))
            .withSampler(a(-2036172450 + -10685, 2036172450 + 6184, (int)var5));
         if (var2) {
            var9.withShaderDefine(a(-2036172450 + -10680, -2036172450 + -8584, (int)var5))
               .withSampler(a(-2036172450 + -10683, -2036172450 + -28107, (int)var5))
               .withSampler(a(-2036172450 + -10674, 2036172450 + 10897, (int)var5));
         }

         if (var4) {
            var9.withShaderDefine(a(-2036172450 + -10681, 2036172450 + 25913, (int)var5)).withSampler(a(-2036172450 + -10686, -2036172450 + -29757, (int)var5));
         }

         RenderPipeline var10 = var9.withoutBlend()
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379)
            .build();
         e[var8] = var10;
         return var10;
      }
   }

   static void setTiming(boolean var0) {
      o = var0;
      N = 0.0;
      y = 0;
   }

   static void keepDepth(boolean var0) {
      long var1 = 20712454981836L;
      long var3 = var1 ^ 42416058612535L;
      class_276 var5 = class_310.method_1551().method_1522();
      GpuTexture var6 = var5.method_30278();
      if (var6 != null) {
         GpuDevice var7 = RenderSystem.getDevice();
         f(var7, var3, var5.field_1482, var5.field_1481);
         var7.createCommandEncoder().copyTextureToTexture(var6, var0 ? h : J, 0, 0, 0, 0, 0, var5.field_1482, var5.field_1481);
         if (var0) {
            B = true;
         } else {
            H = true;
         }
      }
   }

   static void draw(class_310 var0) {
      int var1x = 0;
      int var2 = 0;
      long var1 = 67953168807093L;
      long var10001 = var1 ^ 10316828049318L;
      int var3 = (int)((var1 ^ 10316828049318L) >>> 32);
      int var4 = (int)((var1 ^ 10316828049318L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 135363809969741L;
      int var6 = (int)((var1 ^ 135363809969741L) >>> 32);
      int var7 = (int)((var1 ^ 135363809969741L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var1 ^ 8224049332324L;
      long var11 = var1 ^ 64119135281434L;
      var10001 = var1 ^ 29474044459306L;
      int var13 = (int)((var1 ^ 29474044459306L) >>> 48);
      int var14 = (int)((var1 ^ 29474044459306L) << 16 >>> 48);
      int var15 = (int)(var10001 << 32 >>> 32);
      long var16 = var1 ^ 10480406120270L;
      long var18 = var1 ^ 31126303006179L;
      boolean var22 = H && B && ChromaMirrorCapture.E.p.enabled();
      B = false;
      H = false;
      class_276 var23 = var0.method_1522();
      GpuTexture var24 = var23.method_30277();
      GpuTextureView var25 = var23.method_71639();
      GpuTextureView var26 = var23.method_71640();
      if (var24 != null && var25 != null && var26 != null) {
         GpuDevice var27 = RenderSystem.getDevice();
         GpuTextureView var28 = ChromaMirrorCapture.s ? MixinListener_Y1.handMask() : null;
         boolean var20 = var28 != null;
         RenderPipeline var29 = j(var3, (char)var4, var22, (short)var5, var20);
         if (var27.precompilePipeline(var29).isValid()) {
            int var30 = var23.field_1482;
            int var31 = var23.field_1481;
            T(var27, var11);
            f(var27, var16, var30, var31);
            CommandEncoder var32 = var27.createCommandEncoder();
            d(var32, var9);
            var32.copyTextureToTexture(var24, R, 0, 0, 0, 0, 0, var30, var31);
            var32.writeToBuffer(x.slice(), n(var30, var31, var18, var22));
            class_12137 var33 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            GpuQuery var34 = o ? q((char)var13, (short)var14, var15, var32) : null;

            try {
               RenderPass var35 = var32.createRenderPass(() -> {
                  long var3x = (long)var6 << 32 | (long)var1x << 48 >>> 32 | (long)var2 << 48 >>> 48;
                  return a(1135852620 - 1519, 1135852620 + 7499, (int)var3x);
               }, var25, OptionalInt.empty());

               try {
                  var35.setPipeline(var29);
                  RenderSystem.bindDefaultUniforms(var35);
                  int var47 = -1803785340 - -17553;
                  var35.setUniform("PurxiyChroma", x);
                  int var48 = -1803785340 - -17546;
                  var35.bindTexture("SceneSampler", D, var33);
                  int var49 = -1803785340 - -17540;
                  var35.bindTexture("DepthSampler", var26, var33);
                  int var50 = -1803785340 - -17558;
                  var35.bindTexture("PaintSampler", L, var33);
                  if (var22) {
                     int var51 = -1803785340 - -17555;
                     var35.bindTexture("TerrainDepthSampler", g, var33);
                     int var52 = -1803785340 - -17543;
                     var35.bindTexture("OpaqueDepthSampler", i, var33);
                  }

                  if (var28 != null) {
                     int var53 = -1803785340 - -17533;
                     var35.bindTexture("HandMaskSampler", var28, var33);
                  }

                  var35.draw(0, 3);
                  int var54 = 1803785340 - 17587;
                  ChromaMirrorCapture.metric("drawn");
               } catch (Throwable var43) {
                  if (var35 != null) {
                     try {
                        var35.close();
                     } catch (Throwable var42) {
                        var43.addSuppressed(var42);
                     }
                  }

                  throw var43;
               }

               if (var35 != null) {
                  var35.close();
               }
            } finally {
               if (var34 != null) {
                  var32.timerQueryEnd(var34);
                  Y = var34;
               }
            }
         }
      }
   }

   private static void d(CommandEncoder var0, long var1) {
      long var3 = var1 ^ 34961070462578L;
      ByteBuffer var5 = I;
      ChromaListener_L var10000 = ChromaMirrorCapture.v;
      ChromaListener_L.y var10001 = (var4, var5x, var6) -> {
         label22: {
            label25: {
               boolean var7 = false;
               if (var3 >= 1L) {
                  var5.clear();
                  if (var3 <= 1L) {
                     break label25;
                  }
               }

               if (var6 == null) {
                  MemoryUtil.memSet(MemoryUtil.memAddress0(var5), 0, (long)var5.capacity());
                  if (var3 <= 1L) {
                     return;
                  }
                  break label22;
               }

               var5.put(var6);
            }

            var5.clear();
         }

         short var10008 = 8249;
         long var10009 = 2603106642063960999L ^ var3;
         short var8 = 17240;
         long var10010 = 6538640311436167360L ^ var3;
         var0.writeToTexture(u, var5, class_1012.field_4997, 0, 0, var4, var5x, 32, 32);
      };
      short var10002 = 31432;
      long var10003 = 7409530681439971118L ^ var1;
      var10000.upload(var10001, Integer.MAX_VALUE);
   }
   private static ByteBuffer n(int var0, int var1, long var2, boolean var4) {
      byte var36 = 0;
      long var5;
      long var7;
      int var9;
      int var10;
      byte var11;
      ChromaModule var12;
      int var14;
      int var15;
      int var16;
      label111: {
         var5 = var2 ^ 119821254654535L;
         var7 = var2 ^ 60385747665954L;
         var9 = (int)((var2 ^ 127352888510803L) >>> 32);
         var10 = (int)((var2 ^ 127352888510803L) << 32 >>> 32);
         var12 = ChromaMirrorCapture.E;
         var11 = 0;
         ChromaMode var13 = dev.purxiy.features.chroma.ChromaMode.of(var12.Z.get());
         var14 = var13.Z;
         var15 = var13.V;
         var16 = var13.r;
         if (var11 == 0) {
            int[] var10000 = ChromaMirrorCapture.L;
            if (var2 > 0L) {
               if (ChromaMirrorCapture.L == null) {
                  break label111;
               }

               var14 = ChromaMirrorCapture.L[0];
               var10000 = ChromaMirrorCapture.L;
            }

            var15 = var10000[1];
         }

         var16 = ChromaMirrorCapture.L[2];
      }

      double var17;
      double var19;
      double var21;
      Std140Builder var34;
      float var38;
      float var10002;
      label103: {
         var17 = ChromaMirrorCapture.z;
         short var33 = 4802;
         var19 = ChromaMirrorCapture.P;
         long var10001 = 5614460066173473444L ^ var2;
         var21 = ChromaMirrorCapture.O;
         int var23 = (int)Math.floor(var17);
         int var24 = (int)Math.floor(var19);
         int var25 = (int)Math.floor(var21);
         short var26 = 512;
         var34 = Std140Builder.intoBuffer(A.clear()).putMat4f(ChromaMirrorCapture.A);
         var38 = (float)var0;
         var10002 = (float)var1;
         if (var2 >= 1L) {
            if (var11 != 0) {
               break label103;
            }

            var34 = var34.putVec4(var38, var10002, 2.0F / (ChromaMirrorCapture.t * (float)var1), (float)(ChromaMirrorCapture.k % 3600.0))
               .putVec4((float)(var17 - (double)var23), (float)(var19 - (double)var24), (float)(var21 - (double)var25), (float)var19)
               .putIVec4(var23, var24, var25, 0)
               .putIVec4(var23 & var26 - 1, var25 & var26 - 1, ChromaMirrorCapture.v.windowX() - var23, ChromaMirrorCapture.v.windowZ() - var25);
            int var39 = ChromaMirrorCapture.tick();
            short var43 = 26983;
            long var10003 = 3019047636840032521L ^ var2;
            int var40 = Math.floorMod(var39, 65534);
            int var44 = ChromaMirrorCapture.v.fade();
            int var47 = ChromaMirrorCapture.C.size();
            short var10004 = 4326;
            long var10005 = 7163830176787452038L ^ var2;
            var34 = var34.putIVec4(var40, var44, Math.min(var47, 64), 0)
               .putVec4(y(var5, var14), k(var14, var7), x(var14, var9, var10), var12.f.floatValue())
               .putVec4(y(var5, var15), k(var15, var7), x(var15, var9, var10), 1.0F);
            var38 = y(var5, var16);
            var10002 = k(var16, var7);
         }

         var34 = var34.putVec4(var38, var10002, x(var16, var9, var10), Math.max(ChromaMirrorCapture.g, var12.f.floatValue()));
         var38 = ChromaMirrorCapture.S;
         var10002 = var4 ? 1.0F : 0.0F;
      }

      Std140Builder var27 = var34.putVec4(var38, var10002, 0.0F, 0.0F);
      double var28 = ChromaMirrorCapture.k;
      int var30 = 0;
      Iterator var31 = ChromaMirrorCapture.C.iterator();

      while (true) {
         label93:
         if (var31.hasNext()) {
            ChromaMirrorCapture.r var32 = (ChromaMirrorCapture.r)var31.next();
            if (var2 >= 1L) {
               if (var11 == 0) {
                  var36 = var11;
                  if (var2 >= 1L) {
                     if (var11 != 0) {
                        break;
                     }

                     var36 = (byte)(var30);
                  }

                  label116: {
                     if (var2 >= 1L) {
                        short var41 = 16040;
                        long var45 = 3564124209405460167L ^ var2;
                        if (var36 < 64) {
                           break label116;
                        }

                        var36 = var11;
                     }

                     if (var2 <= 0L) {
                        break label93;
                     }

                     if (var36 == 0) {
                        if (var2 < 1L) {
                           break;
                        }

                        var36 = (byte)(var30);
                        break label93;
                     }
                  }

                  var27.putVec4((float)(var32.X - var17), (float)(var32.q - var19), (float)(var32.W - var21), var32.radiusAt(var28))
                     .putVec4(var32.wetAt(var28), 0.0F, 0.0F, 0.0F);
                  var30++;
                  if (var11 == 0) {
                     continue;
                  }
               } else if (var11 == 0) {
                  continue;
               }
            } else if (var11 == 0) {
               continue;
            }

            if (var2 < 1L) {
               break;
            }

            var36 = (byte)(var30);
         } else {
            if (var2 < 1L) {
               break;
            }

            var36 = (byte)(var30);
         }

         while (true) {
            short var42 = 16040;
            long var46 = 3564124209405460167L ^ var2;
            if (var36 >= 64) {
               return var27.get();
            }

            if (var2 > 1L) {
               if (var11 != 0) {
                  return var27.get();
               }

               var27.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            }

            var30++;
            if (var11 != 0 || var2 < 1L) {
               return var27.get();
            }

            var36 = (byte)(var30);
         }
      }

      return var27.get();
   }

   private static void T(GpuDevice var0, long var1) {
      int var2 = 0;
      long var3 = (var1 ^ 90285759786818L) >>> 16;
      int var5 = (int)((var1 ^ 90285759786818L) << 48 >>> 48);
      long var6 = var1 ^ 68823170243017L;
      boolean var8 = false;
      if (x == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 1453959510 + 8053;
            int var10001x = -1453959510 + -19797;
            int var10002x = (int)var6;
            return "Purxiy chroma";
         });
         short var10002 = 10595;
         long var10003 = 4871950898498344432L ^ var1;
         x = var0.createBuffer(var10001, 136, j);
         short var10000 = 409;
         long var10 = 441119702320332035L ^ var1;
         A = MemoryUtil.memAlloc(2272);
         var10000 = 26396;
         long var11 = 8021089044099783564L ^ var1;
         I = MemoryUtil.memAlloc(4096);
         var10001 = () -> {
            long var3x = var3 << 16 | (long)var2 << 48 >>> 48;
            return a(949471080 - 18721, -949471080 - -31533, (int)var3x);
         };
         short var10004 = 9635;
         long var10005 = 1177521289565870390L ^ var1;
         short var13 = 9635;
         long var10006 = 1177521289565870390L ^ var1;
         u = var0.createTexture(var10001, 5, TextureFormat.RGBA8, 512, 512, 1, 1);
         L = var0.createTextureView(u);
         ChromaMirrorCapture.v.resend();
      }
   }

   private static void f(GpuDevice var0, long var1, int var3, int var4) {
      long var5;
      long var7;
      long var9;
      var5 = var1 ^ 72277964160139L;
      var7 = var1 ^ 114091555063331L;
      var9 = var1 ^ 83559872913570L;
      boolean var11 = false;
      label25:
      if (R != null) {
         int var10000 = f;
         int var10001 = 0;
         if (var1 > 0L) {
            if (true) {
               if (f != var3) {
                  break label25;
               }

               var10000 = Q;
            }

            var10001 = var4;
         }

         if (var10000 == var10001) {
            return;
         }
      }

      if (R != null) {
         D.close();
         R.close();
         g.close();
         J.close();
         i.close();
         h.close();
      }

      R = var0.createTexture(() -> {
         int var10000x = -1107148290 - -12146;
         int var10001x = 1107148290 - 5814;
         return "Purxiy chroma scene";
      }, 5, TextureFormat.RGBA8, var3, var4, 1, 1);
      D = var0.createTextureView(R);
      J = var0.createTexture(() -> {
         int var10000x = -267120660 - -2054;
         int var10001x = 267120660 - 2336;
         return "Purxiy chroma terrain depth";
      }, 5, TextureFormat.DEPTH32, var3, var4, 1, 1);
      g = var0.createTextureView(J);
      h = var0.createTexture(() -> {
         int var10000x = 989709570 + 18132;
         int var10001x = -989709570 + -16977;
         return "Purxiy chroma opaque depth";
      }, 5, TextureFormat.DEPTH32, var3, var4, 1, 1);
      i = var0.createTextureView(h);
      f = var3;
      Q = var4;
      B = false;
      H = false;
   }

   private static float y(long var0, int var2) {
      short var10001 = 1245;
      long var10002 = 8563975393813708542L ^ var0;
      int var10000 = var2 >>> 16;
      var10001 = 432;
      var10002 = 2572296196487297938L ^ var0;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   private static float k(int var0, long var1) {
      short var10001 = 20387;
      long var10002 = 4786669913087544317L ^ var1;
      int var10000 = var0 >>> 8;
      var10001 = 432;
      var10002 = 2572395219512018423L ^ var1;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   private static float x(int var0, int var1, int var2) {
      long var3 = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      return (float)(var0 & a(8133, 2394698448340948724L ^ var3)) / 255.0F;
   }

   @Nullable
   private static GpuQuery q(char var0, short var1, int var2, CommandEncoder var3) {
      long var4 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
      boolean var6 = false;
      if (Y != null) {
         int var8;
         label31: {
            OptionalLong var7 = Y.getValue();
            var8 = 0;
            if (var1 > 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  Y.close();
                  Y = null;
                  N = N + (double)var7.getAsLong() / 1000000.0;
               }

               var8 = y;
               if (var0 < 0) {
                  break label31;
               }

               var8 = ++y;
            }

            if (var8 != a(23234, 2955796871626653292L ^ var4)) {
               return var3.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(-510648720 + -((char)-27334), -510648720 + -9285, (int)var4),
                  new Object[]{
                     String.format(Locale.ROOT, a(-510648720 + -((char)-27326), 510648720 + 26230, (int)var4), N / (double)y), ChromaMirrorCapture.C.size(), ChromaMirrorCapture.v.regionCount()
                  }
               );
            N = 0.0;
            var8 = 0;
         }

         y = var8;
      }

      return var3.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      for (int var3 = 0; var3 < e.length; var3++) {
         try {
            if (e[var3] != null) {
               dev.purxiy.loader.fabric.bridge.MixinPipeline.release(e[var3]);
            }
         } catch (Exception var380) {
            var2++;
         } finally {
            e[var3] = null;
         }
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var378) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (D != null) {
            D.close();
         }
      } catch (Exception var376) {
         var2++;
      } finally {
         D = null;
      }

      try {
         if (g != null) {
            g.close();
         }
      } catch (Exception var374) {
         var2++;
      } finally {
         g = null;
      }

      try {
         if (i != null) {
            i.close();
         }
      } catch (Exception var372) {
         var2++;
      } finally {
         i = null;
      }

      try {
         if (Y != null) {
            Y.close();
         }
      } catch (Exception var370) {
         var2++;
      } finally {
         Y = null;
      }

      try {
         if (x != null) {
            x.close();
         }
      } catch (Exception var368) {
         var2++;
      } finally {
         x = null;
      }

      try {
         if (u != null) {
            u.close();
         }
      } catch (Exception var366) {
         var2++;
      } finally {
         u = null;
      }

      try {
         if (R != null) {
            R.close();
         }
      } catch (Exception var364) {
         var2++;
      } finally {
         R = null;
      }

      try {
         if (J != null) {
            J.close();
         }
      } catch (Exception var362) {
         var2++;
      } finally {
         J = null;
      }

      try {
         if (h != null) {
            h.close();
         }
      } catch (Exception var360) {
         var2++;
      } finally {
         h = null;
      }

      try {
         if (A != null) {
            MemoryUtil.memFree(A);
         }
      } catch (Exception var358) {
         var2++;
      } finally {
         A = null;
      }

      try {
         if (I != null) {
            MemoryUtil.memFree(I);
         }
      } catch (Exception var356) {
         var2++;
      } finally {
         I = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      String[] var13 = new String[31];
      int var11 = 0;
      String var10 = "\u009b#£ífúb Ä\u0091¸$½®_Eð\u008daÂ\u001d?&\u0087S¡\fÖg~§$Mæ7%²\u0095\u0082\u000b>oB \u001cçëK³À¿\r8\u009e×Zè\f³~þJÿ_U\u0013Sê>ÌÝ\u0085RzH\u000b\u009e03ÈøàK-½\u0007¹G\u001aq\"\u001fì\f«¾¥^¦\u008c\u0019e¾^¬o\u0005!3U\u0007Î\f6\u0017\u0016kÐ*×±gÄ\u0097<\fGr#G\u0013Q3´\u009fÂÂ\u008c\f\u0015%æ3\u008d\u0086\u007fN\u0016\u009dóg\rÈTÉ\u0003+'Ë\u001bñæ\u001eÊi\u0013\n\u000b\u0091è Zª´Ý\u0013\u009btÙ¤Ì\u0015v«¹\u001b\u0086Ü\u0000\u0012\u0012\u0005ì_\u0015n\u0082ÛúQ¬¯åd¦\u0090=¼¤.&?\u009b\u0013D$X\r\u0019æ\u008d#9á\u0007*Jo½n7\u0086\r:|\u009b_úù\u0018\u0091üº\u001awUD\u009a/\u0091D,p\u009b$ã4~Ö\u0007Ò&yZ\u0081ª&4î\u00adF\u001dÖTÛ\u0001?\u000bî§§og\u0013\u0088Û`\u009c¡s\u000f \u0006º\u0099\u0018;8H\u001bân^\u009d\u0001»¥\u001b\u0018k\u0091s\u0007MS \u001eJ\u0002K]\u0001ö\u0090\u0094Ç<\u000fGª?VN\n\u0094\u00ad\u0018*}?J6\u0010\u0006;\u008e\fÒ\u00144\f\u00802ÛO\fPÐ\u0094ãÆM\f\u000f_]<¨.Õ\u0098V\u0099UMÐLËÐ\u0013Ò$\u000e\u0015Û¾\u0092\u001dPç\u009d\u00adS{ô\u0096Êã\u008d\u0004¼äÝ;\u0012òha(Sv?¨\u009fPÏä´\u0002a(Ï¼\u0012\u008d_\u008eÎ®ª\u00803h#1\u008akÏ\u009a\u0091°\u008b\u000b\u008b¶ô\u001bÊ\u00801§è]Ô\f:p\u0003\u00991ÓèääÈ\u00adÍ\u0007Ô\\¿6\u009dYZ";
      int var12 = "\u009b#£ífúb Ä\u0091¸$½®_Eð\u008daÂ\u001d?&\u0087S¡\fÖg~§$Mæ7%²\u0095\u0082\u000b>oB \u001cçëK³À¿\r8\u009e×Zè\f³~þJÿ_U\u0013Sê>ÌÝ\u0085RzH\u000b\u009e03ÈøàK-½\u0007¹G\u001aq\"\u001fì\f«¾¥^¦\u008c\u0019e¾^¬o\u0005!3U\u0007Î\f6\u0017\u0016kÐ*×±gÄ\u0097<\fGr#G\u0013Q3´\u009fÂÂ\u008c\f\u0015%æ3\u008d\u0086\u007fN\u0016\u009dóg\rÈTÉ\u0003+'Ë\u001bñæ\u001eÊi\u0013\n\u000b\u0091è Zª´Ý\u0013\u009btÙ¤Ì\u0015v«¹\u001b\u0086Ü\u0000\u0012\u0012\u0005ì_\u0015n\u0082ÛúQ¬¯åd¦\u0090=¼¤.&?\u009b\u0013D$X\r\u0019æ\u008d#9á\u0007*Jo½n7\u0086\r:|\u009b_úù\u0018\u0091üº\u001awUD\u009a/\u0091D,p\u009b$ã4~Ö\u0007Ò&yZ\u0081ª&4î\u00adF\u001dÖTÛ\u0001?\u000bî§§og\u0013\u0088Û`\u009c¡s\u000f \u0006º\u0099\u0018;8H\u001bân^\u009d\u0001»¥\u001b\u0018k\u0091s\u0007MS \u001eJ\u0002K]\u0001ö\u0090\u0094Ç<\u000fGª?VN\n\u0094\u00ad\u0018*}?J6\u0010\u0006;\u008e\fÒ\u00144\f\u00802ÛO\fPÐ\u0094ãÆM\f\u000f_]<¨.Õ\u0098V\u0099UMÐLËÐ\u0013Ò$\u000e\u0015Û¾\u0092\u001dPç\u009d\u00adS{ô\u0096Êã\u008d\u0004¼äÝ;\u0012òha(Sv?¨\u009fPÏä´\u0002a(Ï¼\u0012\u008d_\u008eÎ®ª\u00803h#1\u008akÏ\u009a\u0091°\u008b\u000b\u008b¶ô\u001bÊ\u00801§è]Ô\f:p\u0003\u00991ÓèääÈ\u00adÍ\u0007Ô\\¿6\u009dYZ"
         .length();
      char var9 = 26;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var14 = 0;
               var36 = var22;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var22;
                  var10004 = var14;
               } else {
                  var36 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var22;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 79;
                     case 1 -> 8;
                     case 2 -> 17;
                     case 3 -> 43;
                     case 4 -> 101;
                     case 5 -> 44;
                     default -> 102;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var36;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var36;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[31];
                     long var0 = 121298918996925L;
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4 = "?f¯O¬Æ5$\u001a\u0093äã\u0016\u0010ÑþTÂsA'h\u0084\u001c\u0094ó4h\u001aF,lo¢|¨\u0088\u0093\u000epG5U\u008f\u0099\u0096å\u009e+\u0004)\fäí;jà\u0012}\u0016»\u008d²\u0099èE¢£\u0084\u009f\u0016Bâ\u0017¬\u000f±Z\u0013ÁØï\u0086¸__\u0082Oð\u0090(èÚñÈ¾\u0014ÔoN°\u001e\u0082-Gá\u0013\f\u0085e\u0017½\u0013\u0092øÐ\u0014\u0099\u008d³";
                     int var5 = "?f¯O¬Æ5$\u001a\u0093äã\u0016\u0010ÑþTÂsA'h\u0084\u001c\u0094ó4h\u001aF,lo¢|¨\u0088\u0093\u000epG5U\u008f\u0099\u0096å\u009e+\u0004)\fäí;jà\u0012}\u0016»\u008d²\u0099èE¢£\u0084\u009f\u0016Bâ\u0017¬\u000f±Z\u0013ÁØï\u0086¸__\u0082Oð\u0090(èÚñÈ¾\u0014ÔoN°\u001e\u0082-Gá\u0013\f\u0085e\u0017½\u0013\u0092øÐ\u0014\u0099\u008d³"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var29 = var3++;
                        long var42 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var42 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var29] = var58;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[17];
                                    short var20 = 5139;
                                    q = 2272;
                                    long var44 = 121298918994781L ^ var0;
                                    byte var33 = -1;
                                    j = var44;
                                    e = new RenderPipeline[4];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "î%HoPô\u001bñúºÅ\u008cÓ\u0015]<";
                                 var5 = "î%HoPô\u001bñúºÅ\u008cÓ\u0015]<".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var29 = var3++;
                           var42 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "ëçÙ·ÐOxwöºï\u0083\u000fPBüCÊ\u0081\u001cÛË)ñ\u001f}x\u0086";
                  var12 = "ëçÙ·ÐOxwöºï\u0083\u000fPBüCÊ\u0081\u001cÛË)ñ\u001f}x\u0086".length();
                  var9 = '\f';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 17574) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 117;
            case 1 -> 182;
            case 2 -> 22;
            case 3 -> 200;
            case 4 -> 162;
            case 5 -> 28;
            case 6 -> 52;
            case 7 -> 14;
            case 8 -> 2;
            case 9 -> 142;
            case 10 -> 203;
            case 11 -> 57;
            case 12 -> 34;
            case 13 -> 199;
            case 14 -> 43;
            case 15 -> 77;
            case 16 -> 218;
            case 17 -> 164;
            case 18 -> 163;
            case 19 -> 99;
            case 20 -> 69;
            case 21 -> 190;
            case 22 -> 249;
            case 23 -> 159;
            case 24 -> 143;
            case 25 -> 207;
            case 26 -> 148;
            case 27 -> 74;
            case 28 -> 185;
            case 29 -> 87;
            case 30 -> 0;
            case 31 -> 79;
            case 32 -> 83;
            case 33 -> 75;
            case 34 -> 12;
            case 35 -> 160;
            case 36 -> 73;
            case 37 -> 121;
            case 38 -> 13;
            case 39 -> 225;
            case 40 -> 55;
            case 41 -> 60;
            case 42 -> 102;
            case 43 -> 125;
            case 44 -> 65;
            case 45 -> 239;
            case 46 -> 169;
            case 47 -> 150;
            case 48 -> 136;
            case 49 -> 255;
            case 50 -> 156;
            case 51 -> 81;
            case 52 -> 23;
            case 53 -> 224;
            case 54 -> 230;
            case 55 -> 119;
            case 56 -> 208;
            case 57 -> 231;
            case 58 -> 191;
            case 59 -> 123;
            case 60 -> 228;
            case 61 -> 126;
            case 62 -> 59;
            case 63 -> 82;
            case 64 -> 51;
            case 65 -> 244;
            case 66 -> 101;
            case 67 -> 245;
            case 68 -> 241;
            case 69 -> 19;
            case 70 -> 179;
            case 71 -> 84;
            case 72 -> 85;
            case 73 -> 36;
            case 74 -> 6;
            case 75 -> 186;
            case 76 -> 54;
            case 77 -> 180;
            case 78 -> 71;
            case 79 -> 219;
            case 80 -> 152;
            case 81 -> 49;
            case 82 -> 233;
            case 83 -> 109;
            case 84 -> 133;
            case 85 -> 93;
            case 86 -> 98;
            case 87 -> 111;
            case 88 -> 24;
            case 89 -> 139;
            case 90 -> 192;
            case 91 -> 173;
            case 92 -> 161;
            case 93 -> 9;
            case 94 -> 202;
            case 95 -> 145;
            case 96 -> 235;
            case 97 -> 250;
            case 98 -> 215;
            case 99 -> 63;
            case 100 -> 167;
            case 101 -> 177;
            case 102 -> 236;
            case 103 -> 172;
            case 104 -> 251;
            case 105 -> 206;
            case 106 -> 217;
            case 107 -> 129;
            case 108 -> 201;
            case 109 -> 212;
            case 110 -> 114;
            case 111 -> 70;
            case 112 -> 194;
            case 113 -> 76;
            case 114 -> 138;
            case 115 -> 108;
            case 116 -> 141;
            case 117 -> 174;
            case 118 -> 227;
            case 119 -> 72;
            case 120 -> 78;
            case 121 -> 47;
            case 122 -> 246;
            case 123 -> 140;
            case 124 -> 216;
            case 125 -> 154;
            case 126 -> 229;
            case 127 -> 153;
            case 128 -> 240;
            case 129 -> 8;
            case 130 -> 32;
            case 131 -> 165;
            case 132 -> 105;
            case 133 -> 100;
            case 134 -> 193;
            case 135 -> 92;
            case 136 -> 187;
            case 137 -> 120;
            case 138 -> 175;
            case 139 -> 252;
            case 140 -> 104;
            case 141 -> 37;
            case 142 -> 40;
            case 143 -> 127;
            case 144 -> 27;
            case 145 -> 107;
            case 146 -> 184;
            case 147 -> 253;
            case 148 -> 242;
            case 149 -> 46;
            case 150 -> 196;
            case 151 -> 42;
            case 152 -> 88;
            case 153 -> 48;
            case 154 -> 61;
            case 155 -> 45;
            case 156 -> 25;
            case 157 -> 183;
            case 158 -> 222;
            case 159 -> 254;
            case 160 -> 5;
            case 161 -> 68;
            case 162 -> 234;
            case 163 -> 149;
            case 164 -> 197;
            case 165 -> 210;
            case 166 -> 209;
            case 167 -> 204;
            case 168 -> 11;
            case 169 -> 124;
            case 170 -> 39;
            case 171 -> 211;
            case 172 -> 56;
            case 173 -> 116;
            case 174 -> 90;
            case 175 -> 168;
            case 176 -> 4;
            case 177 -> 66;
            case 178 -> 103;
            case 179 -> 86;
            case 180 -> 67;
            case 181 -> 41;
            case 182 -> 1;
            case 183 -> 130;
            case 184 -> 30;
            case 185 -> 151;
            case 186 -> 29;
            case 187 -> 118;
            case 188 -> 178;
            case 189 -> 135;
            case 190 -> 157;
            case 191 -> 128;
            case 192 -> 35;
            case 193 -> 96;
            case 194 -> 147;
            case 195 -> 181;
            case 196 -> 33;
            case 197 -> 146;
            case 198 -> 113;
            case 199 -> 3;
            case 200 -> 221;
            case 201 -> 20;
            case 202 -> 112;
            case 203 -> 122;
            case 204 -> 18;
            case 205 -> 134;
            case 206 -> 189;
            case 207 -> 58;
            case 208 -> 110;
            case 209 -> 205;
            case 210 -> 15;
            case 211 -> 171;
            case 212 -> 89;
            case 213 -> 237;
            case 214 -> 158;
            case 215 -> 132;
            case 216 -> 26;
            case 217 -> 220;
            case 218 -> 166;
            case 219 -> 131;
            case 220 -> 214;
            case 221 -> 223;
            case 222 -> 144;
            case 223 -> 213;
            case 224 -> 31;
            case 225 -> 62;
            case 226 -> 10;
            case 227 -> 21;
            case 228 -> 188;
            case 229 -> 44;
            case 230 -> 238;
            case 231 -> 155;
            case 232 -> 170;
            case 233 -> 176;
            case 234 -> 64;
            case 235 -> 53;
            case 236 -> 80;
            case 237 -> 7;
            case 238 -> 106;
            case 239 -> 198;
            case 240 -> 243;
            case 241 -> 17;
            case 242 -> 91;
            case 243 -> 195;
            case 244 -> 97;
            case 245 -> 16;
            case 246 -> 248;
            case 247 -> 94;
            case 248 -> 232;
            case 249 -> 226;
            case 250 -> 38;
            case 251 -> 50;
            case 252 -> 115;
            case 253 -> 247;
            case 254 -> 95;
            default -> 137;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26938;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
