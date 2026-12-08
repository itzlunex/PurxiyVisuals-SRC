package dev.purxiy.features.glass;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.Builder;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.shader.ShaderTexture;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

final class GlassPurxiyGlass {
   static final VertexFormat l;
   static final int Q;
   private static final int E;
   static final GlassPurxiyGlass x;
   static final GlassPurxiyGlass f;
   private static boolean w;
   @Nullable
   private static GpuQuery S;
   private static double z;
   private static double W;
   private static int A;
   private static int i;
   private final String M;
   private final ShaderTexture y = new ShaderTexture();
   @Nullable
   private GpuTexture B;
   @Nullable
   private GpuTexture u;
   @Nullable
   private GpuTexture F;
   @Nullable
   private GpuTexture I;
   @Nullable
   private GpuTextureView m;
   @Nullable
   private GpuTextureView V;
   @Nullable
   private GpuTextureView U;
   @Nullable
   private GpuTextureView R;
   private int g;
   private int G;
   @Nullable
   private GpuTexture O;
   @Nullable
   private GpuTextureView n;
   private final GpuBuffer[] v = new GpuBuffer[2];
   private final GpuBuffer[] j = new GpuBuffer[2];
   @Nullable
   private GpuBuffer k;
   @Nullable
   private GpuBuffer c;
   private int o;
   @Nullable
   private ByteBuffer H;
   @Nullable
   private ByteBuffer N;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] h;
   private static final Long[] p;

   GlassPurxiyGlass(String var1) {
      this.M = var1;
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.y).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.A).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.d).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.a).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.L).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.F).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.M).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.j).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.B).isValid()
         && var0.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.w).isValid();
   }

   GpuTextureView keepDepth(GpuTexture var1, int var2, int var3) {
      int var1x = 0;
      int var3x = 0;
      long var4 = 14165949580918L;
      long var10001 = var4 ^ 53387785138083L;
      int var6 = (int)((var4 ^ 53387785138083L) >>> 48);
      int var7 = (int)((var4 ^ 53387785138083L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      GpuDevice var9 = RenderSystem.getDevice();
      if (this.O == null || this.O.getWidth(0) != var2 || this.O.getHeight(0) != var3) {
         if (this.O != null) {
            this.n.close();
            this.O.close();
         }

         this.O = var9.createTexture(
            () -> {
               long var4x = (long)var1x << 48 | (long)var7 << 32 >>> 16 | (long)var3x << 48 >>> 48;
               String var10000 = this.M;
               return a(-194245740 - -((char)-23049), 194245740 - (char)-22451, (int)var4x)
                  + var10000
                  + a(-194245740 - -((char)-23011), 194245740 - (char)-20171, (int)var4x);
            },
            5,
            TextureFormat.DEPTH32,
            var2,
            var3,
            1,
            1
         );
         this.n = var9.createTextureView(this.O);
      }

      var9.createCommandEncoder().copyTextureToTexture(var1, this.O, 0, 0, 0, 0, 0, var2, var3);
      return this.n;
   }

   void draw(GlassISO88591 var1, GpuTexture var2, GpuTextureView var3, int var4, int var5, GlassHelper_N var6, @Nullable GpuTextureView var7, @Nullable GpuBufferSlice var8) {
      long var9 = 102557690267443L;
      long var11 = var9 ^ 114550279712334L;
      long var13 = var9 ^ 108089264342372L;
      long var15 = var9 ^ 123721463322451L;
      long var17 = var9 ^ 21580122826623L;
      long var19 = var9 ^ 63020979249645L;
      long var21 = var9 ^ 113675210550870L;
      long var23 = var9 ^ 4182124073537L;
      long var25 = var9 ^ 130294482974778L;
      boolean var27 = !var6.y;
      if (!var27 || var7 != null && var8 != null) {
         boolean var28 = w && (this == x || this == f);
         long var29 = System.nanoTime();
         GpuDevice var31 = RenderSystem.getDevice();
         CommandEncoder var32 = var31.createCommandEncoder();
         this.L(var31, var19, var4, var5);
         this.o ^= 1;
         this.c = this.j[this.o];
         List var33 = var1.runs();
         int var34 = this.F(var31, var32, var1, var23);
         if (var34 != 0 && !var33.isEmpty()) {
            int var35 = 0;

            for (GlassISO88591.s var37 : (List<GlassISO88591.s>)var33) {
               var35 = Math.max(var35, var37.count() / 4);
            }

            this.z(var32, var6, var4, var13, var5);
            GpuQuery var58 = var28 ? L(var32, var11) : null;

            try {
               class_12137 var59 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               class_12137 var38 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               class_5590 var39 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
               GpuBuffer var40 = var39.method_68274(var35 * 6);
               GpuTextureView var41 = class_310.method_1551().field_1773.method_22974().method_71650();
               RenderPass var42 = var32.createRenderPass(
                  () -> {
                     String var10000 = this.M;
                     return a(-518906130 - -((char)-14231), 518906130 - (char)-14769, (int)var25)
                        + var10000
                        + a(-518906130 - -((char)-14204), 518906130 - (char)-26427, (int)var25);
                  },
                  var3,
                  OptionalInt.empty()
               );

               try {
                  var42.setPipeline(var27 ? dev.purxiy.features.glass.GlassPipeline.y : dev.purxiy.features.glass.GlassPipeline.A);
                  var42.setUniform("PurxiyGlass", this.c);
                  if (var27) {
                     var42.setUniform("Fog", var8);
                     var42.bindTexture("DepthSampler", var7, var59);
                  }

                  var42.bindTexture("Sampler2", var41, var38);
                  var42.setVertexBuffer(0, this.k);
                  var42.setIndexBuffer(var40, var39.method_31924());
                  X(var42, var15, var33);
               } catch (Throwable var56) {
                  if (var42 != null) {
                     try {
                        var42.close();
                     } catch (Throwable var54) {
                        var56.addSuppressed(var54);
                     }
                  }

                  throw var56;
               }

               if (var42 != null) {
                  var42.close();
               }

               var32.copyTextureToTexture(var2, this.B, 0, 0, 0, 0, 0, var4, var5);
               float var60 = var6.l;
               GpuTextureView var43 = var60 > 0.01F ? this.y.run(this.m, var60 < 0.3F ? 2 : (var60 < 0.65F ? 3 : 4), 1.0F + var60 * 1.5F) : this.m;
               RenderPass var44 = var32.createRenderPass(() -> {
                  String var10000 = this.M;
                  return a(-289140420 + -((char)-26330), -289140420 + -((char)-1749), (int)var17) + var10000;
               }, var3, OptionalInt.empty(), this.V, OptionalDouble.of(1.0));

               try {
                  int var64 = 1833800370 - 13160;
                  int var73 = -1833800370 - -18084;
                  int var82 = (int)var9;
                  var44.setUniform("PurxiyGlass", this.c);
                  if (var27) {
                     var64 = 1833800370 - 13141;
                     var73 = -1833800370 - -11077;
                     var82 = (int)var9;
                     var44.setUniform("Fog", var8);
                     var64 = 1833800370 - 13151;
                     var73 = 1833800370 - 28529;
                     var82 = (int)var9;
                     var44.bindTexture("DepthSampler", var7, var59);
                  }

                  var64 = 1833800370 - 13139;
                  var73 = 1833800370 - 17002;
                  var82 = (int)var9;
                  var44.bindTexture("Sampler2", var41, var38);
                  var64 = 1833800370 - 13127;
                  var73 = 1833800370 - 30868;
                  var82 = (int)var9;
                  var44.bindTexture("SceneSampler", this.m, var38);
                  var64 = 1833800370 - 13128;
                  var73 = 1833800370 - 24605;
                  var82 = (int)var9;
                  var44.bindTexture("FrostSampler", var43, var38);
                  var44.setVertexBuffer(0, this.k);
                  var44.setIndexBuffer(var40, var39.method_31924());

                  for (int var45 = 0; var45 < 2; var45++) {
                     var44.setPipeline(
                        var45 == 0
                           ? (var27 ? dev.purxiy.features.glass.GlassPipeline.d : dev.purxiy.features.glass.GlassPipeline.L)
                           : (var27 ? dev.purxiy.features.glass.GlassPipeline.a : dev.purxiy.features.glass.GlassPipeline.F)
                     );
                     X(var44, var15, var33);
                  }
               } catch (Throwable var55) {
                  if (var44 != null) {
                     try {
                        var44.close();
                     } catch (Throwable var53) {
                        var55.addSuppressed(var53);
                     }
                  }

                  throw var55;
               }

               if (var44 != null) {
                  var44.close();
               }

               if (var6.Z > 0.01F) {
                  this.D(var21, var32, var3, var59, var38);
               }
            } finally {
               if (var58 != null) {
                  var32.timerQueryEnd(var58);
                  S = var58;
               }
            }

            if (var28) {
               W = W + (double)(System.nanoTime() - var29) / 1000000.0;
               i += var34;
            }
         }
      }
   }

   private static void X(RenderPass var0, long var1, List var3) {
      int var5 = 0;
      boolean var4 = false;

      for (GlassISO88591.s var7 : (List<GlassISO88591.s>)var3) {
         int var10004 = (int)var1;
         var0.bindTexture("Sampler0", var7.texture().comp_5226(), var7.texture().comp_5227());
         var10004 = var7.count() / 4;
         short var10005 = 5657;
         long var10006 = 744263945492050607L ^ var1;
         var0.drawIndexed(var5, 0, var10004 * 6, 1);
         dev.purxiy.features.glass.GlassMirrorCapture.metric("drawn");
         var5 += var7.count();
         if (var4) {
            break;
         }
      }
   }
   private void D(long var1, CommandEncoder var3, GpuTextureView var4, class_12137 var5, class_12137 var6) {
      int var1x = 0;
      int var2 = 0;
      RenderPass var10000 = null;
      String var32 = null;
      Throwable var34 = null;
      RenderPass var36 = null;
      long var7 = var1 ^ 87998720357798L;
      long var10001 = var1 ^ 28436717584840L;
      int var9 = (int)((var1 ^ 28436717584840L) >>> 48);
      int var10 = (int)((var1 ^ 28436717584840L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      long var12 = var1 ^ 81763536724683L;
      long var14 = var1 ^ 81043838668101L;
      RenderPass var17 = var3.createRenderPass(
         () -> {
            long var4x = (long)var1x << 48 | (long)var2 << 48 >>> 16 | (long)var11 << 32 >>> 32;
            String var10000x = this.M;
            return a(-1883869110 + -((char)-169), 1883869110 + (char)-591, (int)var4x)
               + var10000x
               + a(-1883869110 + -((char)-128), 1884000180 - (char)-19378, (int)var4x);
         },
         this.U,
         OptionalInt.of(0)
      );
      boolean var16 = false;

      CommandEncoder var33;
      GpuTextureView var54;
      java.util.function.Supplier<String> var42_s = null;
      var42_s = null;
      label130: {
         label131: {
            label124: {
               label132: {
                  label133: {
                     try {
                        var17.setPipeline(dev.purxiy.features.glass.GlassPipeline.M);
                        var10000 = var17;
                        if (var16) {
                           break label133;
                        }

                        int var38 = 2143649850 + (char)-20232;
                        var17.setUniform("PurxiyGlass", this.c);
                        int var39 = 2143649850 + (char)-20278;
                        int var51 = -2143649850 + -((char)-21446);
                        var17.bindTexture("GlassDepthSampler", this.V, var5);
                        int var30 = 2143649850 + (char)-20260;
                        var17.draw(0, 3);
                        int var40 = -2143649850 + -((char)-11214);
                        int var52 = (int)var1;
                        dev.purxiy.features.glass.GlassMirrorCapture.metric("drawn");
                     } catch (Throwable var28) {
                        if (!var16 && var17 != null) {
                           try {
                              var17.close();
                           } catch (Throwable var23) {
                              var28.addSuppressed(var23);
                           }
                        }

                        throw var28;
                     }

                     if (var17 != null) {
                        var17.close();
                     }

                     var17 = var3.createRenderPass(() -> {
                        String var10000x = this.M;
                        return a(1900646070 + 17722, -1900646070 + -17126, (int)var12) + var10000x + a(1900646070 + 17692, 1900646070 + 3106, (int)var12);
                     }, this.R, OptionalInt.empty());

                     try {
                        var17.setPipeline(dev.purxiy.features.glass.GlassPipeline.j);
                        var17.bindTexture(a(2143649850 + (char)-20276, -2143649850 + -((char)-19672), (int)var1), this.U, var6);
                        int var31 = 2143649850 + (char)-20260;
                        var17.draw(0, 3);
                        int var41 = -2143649850 + -((char)-11214);
                        int var53 = (int)var1;
                        var32 = "drawn";
                        if (var16) {
                           break label132;
                        }

                        dev.purxiy.features.glass.GlassMirrorCapture.metric("drawn");
                     } catch (Throwable var27) {
                        if (!var16 && var17 != null) {
                           try {
                              var17.close();
                           } catch (Throwable var22) {
                              var27.addSuppressed(var22);
                           }
                        }

                        throw var27;
                     }

                     var10000 = var17;
                  }

                  if (var10000 != null) {
                     var17.close();
                  }

                  var33 = var3;
                  var42_s = () -> {
                     String var10000x = this.M;
                     return a(49413390 - (char)-16240, -49413390 - -((char)-16648), (int)var14)
                        + var10000x
                        + a(49413390 - (char)-16189, -49413390 - -((char)-26203), (int)var14);
                  };
                  var54 = this.U;
                  if (var16) {
                     break label130;
                  }

                  var17 = var3.createRenderPass(var42_s, this.U, OptionalInt.empty());

                  try {
                     var17.setPipeline(dev.purxiy.features.glass.GlassPipeline.B);
                     int var44 = 2143649850 + (char)-20231;
                     int var55 = -2143649850 + -((char)-12903);
                     int var62 = (int)var1;
                     var17.bindTexture("HaloSampler", this.R, var6);
                     int var35 = 2143649850 + (char)-20260;
                     var17.draw(0, 3);
                     int var45 = -2143649850 + -((char)-11214);
                     int var56 = (int)var1;
                     var32 = "drawn";
                  } catch (Throwable var26) {
                     var34 = var26;
                     boolean var43 = false;
                     break label124;
                  }
               }

               try {
                  dev.purxiy.features.glass.GlassMirrorCapture.metric(var32);
                  break label131;
               } catch (Throwable var25) {
                  var34 = var25;
                  boolean var46 = false;
               }
            }

            Throwable var18 = var34;
            if (!var16 && var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var21) {
                  var18.addSuppressed(var21);
               }
            }

            if (var18 instanceof RuntimeException) throw (RuntimeException) var18;
            if (var18 instanceof Error) throw (Error) var18;
            throw new RuntimeException(var18);
         }

         if (var17 != null) {
            var17.close();
         }

         var33 = var3;
         var42_s = () -> {
            String var10000x = this.M;
            return a(-1280160690 + -((char)-14415), 1280160690 + (char)-15017, (int)var7)
               + var10000x
               + a(-1280160690 + -((char)-14429), -1280160690 + -((char)-22354), (int)var7);
         };
         var54 = var4;
      }

      var17 = var33.createRenderPass(var42_s, var54, OptionalInt.empty());

      label134: {
         try {
            var17.setPipeline(dev.purxiy.features.glass.GlassPipeline.w);
            int var47 = 2143649850 + (char)-20254;
            int var57 = -2143649850 + -((char)-24030);
            int var63 = (int)var1;
            var17.setUniform("PurxiyGlass", this.c);
            int var48 = 2143649850 + (char)-20255;
            int var58 = 2143649850 + (char)-25183;
            var63 = (int)var1;
            var17.bindTexture("GlassDepthSampler", this.V, var5);
            int var49 = 2143649850 + (char)-20231;
            int var59 = -2143649850 + -((char)-12903);
            var63 = (int)var1;
            var17.bindTexture("HaloSampler", this.U, var6);
            var36 = var17;
            if (var16) {
               break label134;
            }

            var17.draw(0, 3);
            int var37 = 2143649850 + (char)-20260;
            int var50 = -2143649850 + -((char)-11214);
            int var60 = (int)var1;
            dev.purxiy.features.glass.GlassMirrorCapture.metric("drawn");
         } catch (Throwable var24) {
            if (!var16 && var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var20) {
                  var24.addSuppressed(var20);
               }
            }

            throw var24;
         }

         if (var17 == null) {
            return;
         }

         var36 = var17;
      }

      var36.close();
   }

   private int F(GpuDevice var1, CommandEncoder var2, GlassISO88591 var3, long var4) {
      GlassPurxiyGlass var28 = null;
      ByteBuffer var37 = null;
      GpuBuffer var32 = null;
      byte var38 = 0;
      long var10001 = var4 ^ 111383363583276L;
      int var6 = (int)((var4 ^ 111383363583276L) >>> 32);
      int var7 = (int)((var4 ^ 111383363583276L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var4 ^ 62168831448038L;
      int var12 = var3.vertices();
      byte var11 = 0;
      int var10000 = var12;
      if (var11 == 0) {
         if (var12 == 0) {
            return 0;
         }

         var10000 = var12;
      }

      long var13;
      label127: {
         label131: {
            label125: {
               label132: {
                  var13 = (long)var10000 * (long)Q;
                  var28 = this;
                  byte var34 = var11;
                  if (var4 > 1L) {
                     if (var11 == 0) {
                        if (this.H == null) {
                           break label132;
                        }

                        var28 = this;
                     }

                     var34 = var11;
                  }

                  if (var34 != 0) {
                     break label127;
                  }

                  var10000 = var28.H.capacity();
                  if (var4 <= 0L) {
                     break label125;
                  }

                  if ((long)var10000 >= var13) {
                     break label131;
                  }
               }

               short var30 = 30996;
               var10001 = 6971569479506598068L ^ var4;
               var10000 = 65536;
            }

            int var15 = var10000;

            while ((long)var15 < var13) {
               byte var31 = var11;
               if (var4 > 1L) {
                  if (var11 != 0) {
                     break label131;
                  }

                  var15 <<= 1;
                  var31 = var11;
               }

               if (var31 != 0) {
                  break;
               }
            }

            if (var4 >= 1L) {
               label97: {
                  GlassPurxiyGlass var36 = this;
                  if (var11 == 0) {
                     var37 = this.H;
                     if (var4 <= 0L) {
                        break label97;
                     }

                     if (this.H == null) {
                        var37 = MemoryUtil.memAlloc(var15);
                        break label97;
                     }

                     var36 = this;
                  }

                  var37 = MemoryUtil.memRealloc(var36.H, var15);
               }

               this.H = var37;
            }
         }

         var28 = this;
      }

      GpuBuffer var27;
      label135: {
         label86: {
            var27 = var28.v[this.o];
            var32 = var27;
            label85:
            if (var11 == 0) {
               if (var27 != null) {
                  var32 = var27;
                  var38 = var11;
                  if (var4 <= 1L) {
                     break label86;
                  }

                  if (var11 != 0) {
                     break label85;
                  }

                  if (var27.size() >= var13) {
                     break label135;
                  }
               }

               var32 = var27;
            }

            var38 = var11;
         }

         if (var38 == 0) {
            if (var32 != null) {
               var27.close();
            }

            Supplier var39 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(
               () -> {
                  String var10000x = this.M;
                  return a(408283050 - (char)-14112, -408283050 - -((char)-13560), (int)var9)
                     + var10000x
                     + a(408283050 - (char)-14138, -408283050 - -((char)-20004), (int)var9);
               }
            );
            short var10002 = 17171;
            long var10003 = 9036716263404872354L ^ var4;
            var32 = var1.createBuffer(var39, 40, (long)this.H.capacity());
         }

         var27 = var32;
         this.v[this.o] = var27;
      }

      this.k = var27;
      float[] var16 = var3.data();
      int[] var17 = var3.lights();
      int[] var18 = var3.meta();
      long var19 = MemoryUtil.memAddress(this.H);
      int var21 = 0;

      while (true) {
         if (var21 < var12) {
            long var22 = var19 + (long)var21 * (long)Q;
            int var50 = 30548;
            long var53 = 5430913209099654904L ^ var4;
            int var24 = var21 * 12;
            MemoryUtil.memPutFloat(var22, var16[var24]);
            MemoryUtil.memPutFloat(var22 + b(26517, 1306877966010022018L ^ var4), var16[var24 + 1]);
            MemoryUtil.memPutFloat(var22 + b(4632, 771930744590404871L ^ var4), var16[var24 + 2]);
            MemoryUtil.memPutFloat(var22 + b(26357, 1502562008260409825L ^ var4), var16[var24 + 3]);
            MemoryUtil.memPutFloat(var22 + b(25877, 4685946059428723220L ^ var4), var16[var24 + 4]);
            int var25 = var17[var21];
            var10001 = var22 + b(10316, 2298809134103148368L ^ var4);
            short var54 = 13703;
            long var10004 = 242257458310304802L ^ var4;
            MemoryUtil.memPutShort(var10001, (short)(var25 & 65535));
            var10001 = var22 + b(25767, 7463985918756322233L ^ var4);
            short var55 = 27313;
            var10004 = 9095268357618862874L ^ var4;
            var50 = var25 >>> 16;
            short var56 = 16769;
            var10004 = 3547236871385292834L ^ var4;
            MemoryUtil.memPutShort(var10001, (short)(var50 & 65535));
            MemoryUtil.memPutByte(var22 + b(29445, 3731670099314568213L ^ var4), G(var6, var16[var24 + 5], (char)var7, (char)var8));
            var10001 = var22 + b(1708, 2524553836610787761L ^ var4);
            short var62 = 22508;
            long var10005 = 8281292077321893444L ^ var4;
            MemoryUtil.memPutByte(var10001, G(var6, var16[var24 + 6], (char)var7, (char)var8));
            var10001 = var22 + b(19275, 5585096966417896542L ^ var4);
            short var63 = 10486;
            var10005 = 8864767312699181392L ^ var4;
            MemoryUtil.memPutByte(var10001, G(var6, var16[var24 + 7], (char)var7, (char)var8));
            if (var4 <= 0L) {
               return var11;
            }

            MemoryUtil.memPutByte(var22 + b(16408, 63034882713313035L ^ var4), (byte)0);
            var10001 = var22 + b(32110, 658324362005930613L ^ var4);
            short var64 = 31608;
            var10005 = 2199666977201658571L ^ var4;
            MemoryUtil.memPutFloat(var10001, var16[var24 + 8]);
            var10001 = var22 + b(2606, 1978296666517706040L ^ var4);
            short var65 = 11876;
            var10005 = 6282494162771693509L ^ var4;
            MemoryUtil.memPutFloat(var10001, var16[var24 + 9]);
            var10001 = var22 + b(7909, 2033815536315695589L ^ var4);
            short var66 = 20819;
            var10005 = 6849981474882007293L ^ var4;
            MemoryUtil.memPutFloat(var10001, var16[var24 + 10]);
            var10001 = var22 + b(3098, 6520420431832617730L ^ var4);
            short var67 = 869;
            var10005 = 9107111611053204177L ^ var4;
            MemoryUtil.memPutFloat(var10001, var16[var24 + 11]);
            int var26 = var18[var21];
            var10001 = var22 + b(23870, 448415717386732079L ^ var4);
            short var57 = 14415;
            var10004 = 6535529980891879906L ^ var4;
            MemoryUtil.memPutByte(var10001, (byte)(var26 & 0xFF));
            var10001 = var22 + b(10538, 6598680329722771000L ^ var4);
            short var58 = 6994;
            var10004 = 446434791382350584L ^ var4;
            var50 = var26 >> 8;
            short var59 = 819;
            var10004 = 515242186961773212L ^ var4;
            MemoryUtil.memPutByte(var10001, (byte)(var50 & 0xFF));
            if (var11 != 0) {
               break;
            }

            MemoryUtil.memPutByte(var22 + b(29299, 9052749482695585129L ^ var4), (byte)0);
            MemoryUtil.memPutByte(var22 + b(19709, 2165106600374621156L ^ var4), (byte)-1);
            var21++;
            if (var11 == 0) {
               continue;
            }
         }

         if (var4 >= 1L) {
            var2.writeToBuffer(this.k.slice(0L, var13), this.H.clear().limit((int)var13));
         }
         break;
      }

      return var12;
   }

   private static byte G(int var0, float var1, char var2, char var3) {
      long var4 = (long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      return (byte)((int)(Math.clamp(var1, -1.0F, 1.0F) * 127.0F) & a(819, 515353501437992880L ^ var4));
   }

   private void z(CommandEncoder var1, GlassHelper_N var2, int var3, long var4, int var6) {
      int var16 = 0;
      int var18 = 0;
      byte var7;
      Std140Builder var10000;
      float var10001;
      float var10002;
      float var10003;
      float var10004;
      label69: {
         float[] var8 = var2.f;
         var7 = 0;
         float var9 = Math.max(0.05F, Math.max(var8[0], Math.max(var8[1], var8[2])));
         float var10 = var2.l;
         var10000 = Std140Builder.intoBuffer(this.N.clear()).putMat4f(var2.E).putMat4f(var2.k).putMat4f(var2.X);
         var10001 = (float)var3;
         if (var4 > 0L) {
            var10000 = var10000.putVec4(var10001, (float)var6, var2.b, Math.max(0.75F, (float)var6 / 1080.0F))
               .putVec4(var8[0], var8[1], var8[2], 0.85F)
               .putVec4(var8[0] / var9, var8[1] / var9, var8[2] / var9, var2.Z);
            var10001 = var10;
            var10002 = var2.m;
            var10003 = 0.06F;
            var10004 = 0.22F;
            if (var7 != 0) {
               break label69;
            }

            var10000 = var10000.putVec4(var10, var2.m, 0.06F + 0.22F * var10, var2.V).putVec4(var2.n.x, var2.n.y, var2.n.z, var2.Q);
            var10001 = var2.q.x;
         }

         var10002 = var2.q.y;
         var10003 = var2.q.z;
         var10004 = var2.y ? 1.0F : 0.0F;
      }

      Std140Builder var11 = var10000.putVec4(var10001, var10002, var10003, var10004)
         .putVec4(var2.v.x, var2.v.y, var2.v.z, 1.0F)
         .putVec4(var2.N.x, var2.N.y, var2.N.z, 0.6F)
         .putVec4(var2.B.x, var2.B.y, var2.B.z, var2.U)
         .putVec4(var2.w[0], var2.w[1], var2.w[2], var2.Y)
         .putVec4(var2.I[0], var2.I[1], var2.I[2], 0.0F)
         .putVec4(var2.e[0], var2.e[1], var2.e[2], var2.o);
      float[] var12 = var2.r;
      int var13 = 0;

      while (true) {
         short var17 = 29011;
         long var19 = 5445377844626458563L ^ var4;
         if (var13 < 128) {
            int var15 = var7;
            if (var4 > 1L) {
               if (var7 != 0) {
                  break;
               }

               var15 = var13 * 4;
            }

            label57: {
               label56: {
                  label55: {
                     int var14;
                     label73: {
                        var14 = var15;
                        var16 = var13;
                        var18 = var2.T;
                        if (var4 > 1L) {
                           if (var7 != 0) {
                              break label73;
                           }

                           var18 = var2.T * 2;
                        }

                        if (var4 > 1L) {
                           if (var13 >= var18) {
                              break label55;
                           }

                           var16 = var14;
                           var18 = 3;
                        }

                        var16 += var18;
                        var18 = var12.length;
                     }

                     if (var16 < var18) {
                        var11.putVec4(var12[var14], var12[var14 + 1], var12[var14 + 2], var12[var14 + 3]);
                        if (var4 <= 0L) {
                           break label57;
                        }

                        if (var7 == 0) {
                           break label56;
                        }
                     }
                  }

                  var11.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }

               var13++;
            }

            if (var7 == 0) {
               continue;
            }
         }

         if (var4 >= 1L) {
            var1.writeToBuffer(this.c.slice(), var11.get());
         }
         break;
      }
   }

   private void L(GpuDevice var1, long var2, int var4, int var5) {
      int var30 = 0;
      int var1x = 0;
      int var2x = 0;
      int var3 = 0;
      long var9;
      int var11;
      int var12;
      int var13;
      int var14;
      long var15;
      int var17;
      int var18;
      int var19;
      long var20;
      long var10001 = var2 ^ 75922473198470L;
      int var6 = (int)((var2 ^ 75922473198470L) >>> 56);
      int var7 = (int)((var2 ^ 75922473198470L) << 8 >>> 32);
      int var8 = (int)(var10001 << 40 >>> 40);
      var9 = (var2 ^ 12246116138852L) >>> 8;
      var11 = (int)((var2 ^ 12246116138852L) << 56 >>> 56);
      var10001 = var2 ^ 120681855806784L;
      var12 = (int)((var2 ^ 120681855806784L) >>> 32);
      var13 = (int)((var2 ^ 120681855806784L) << 32 >>> 48);
      var14 = (int)(var10001 << 48 >>> 48);
      var15 = var2 ^ 92153268588555L;
      var10001 = var2 ^ 111152225398439L;
      var17 = (int)((var2 ^ 111152225398439L) >>> 32);
      var18 = (int)((var2 ^ 111152225398439L) << 32 >>> 48);
      var19 = (int)(var10001 << 48 >>> 48);
      var20 = var2 ^ 8530215193269L;
      boolean var22 = false;
      label62:
      if (this.N == null) {
         int var23 = 0;

         GlassPurxiyGlass var10000;
         label59: {
            while (true) {
               if (var23 < 2) {
                  var10000 = this;
                  var30 = 0;
                  if (var2 <= 1L) {
                     break label59;
                  }

                  if (false) {
                     break;
                  }

                  GpuBuffer[] var26 = this.j;
                  Supplier var10003 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     long var4x = (long)var1x << 56 | (long)var7 << 32 >>> 8 | (long)var8 << 40 >>> 40;
                     String var10000x = this.M;
                     return a(1313976750 + 27480, -1313976750 + -28096, (int)var4x) + var10000x + a(1313976750 + 27481, 1313976750 + (char)-30699, (int)var4x);
                  });
                  short var10004 = 20885;
                  long var10005 = 5650693676746949513L ^ var2;
                  var26[var23] = var1.createBuffer(var10003, 136, b(26947, 7868018413943031276L ^ var2));
                  var23++;
                  if (true) {
                     continue;
                  }
               }

               if (var2 < 1L) {
                  break label62;
               }

               var10000 = this;
               break;
            }

            short var31 = 7969;
            long var10002 = 3786868676715842863L ^ var2;
            var30 = 2432;
         }

         var10000.N = MemoryUtil.memAlloc(var30);
      }

      int var27;
      label44: {
         label43:
         if (this.B != null) {
            var27 = this.g;
            int var32 = 0;
            if (var2 >= 0L) {
               if (false) {
                  break label44;
               }

               var32 = var4;
            }

            if (var2 >= 0L) {
               if (this.g != var32) {
                  break label43;
               }

               var27 = this.G;
               var32 = 0;
            }

            if (var2 >= 0L) {
               if (var32 != 0) {
                  break label44;
               }

               var32 = var5;
            }

            if (var27 == var32) {
               return;
            }
         }

         this.T(var9, (byte)var11);
         this.B = var1.createTexture(
            () -> {
               long var4x = (long)var17 << 32 | (long)var2x << 48 >>> 32 | (long)var3 << 48 >>> 48;
               String var10000x = this.M;
               return a(-22019760 - -((char)-28969), 22019760 - (char)-28419, (int)var4x)
                  + var10000x
                  + a(-22019760 - -((char)-28981), -22019760 - -((char)-440), (int)var4x);
            },
            5,
            TextureFormat.RGBA8,
            var4,
            var5,
            1,
            1
         );
         this.m = var1.createTextureView(this.B);
         Supplier var33 = () -> {
            String var10000x = this.M;
            return a(1110162900 + 13921, -1110162900 + -14475, (int)var20) + var10000x + a(1110162900 + 13893, 1110162900 - 341, (int)var20);
         };
         short var36 = 27202;
         long var39 = 5079706668550289500L ^ var2;
         this.u = var1.createTexture(var33, 12, TextureFormat.DEPTH32, var4, var5, 1, 1);
         this.V = var1.createTextureView(this.u);
         var27 = Math.max(1, var4 / 4);
      }

      int var25 = var27;
      int var24 = Math.max(1, var5 / 4);
      Supplier var34 = () -> {
         long var4x = (long)var12 << 32 | (long)var2x << 48 >>> 32 | (long)var3 << 48 >>> 48;
         String var10000x = this.M;
         return a(897436290 - (char)-2366, -897436290 - -((char)-1834), (int)var4x)
            + var10000x
            + a(897436290 - (char)-2413, -897436290 - -((char)-6193), (int)var4x);
      };
      short var37 = 27202;
      long var40 = 5079706668550289500L ^ var2;
      this.F = var1.createTexture(var34, 12, TextureFormat.RGBA8, var25, var24, 1, 1);
      this.U = var1.createTextureView(this.F);
      var34 = () -> {
         String var10000x = this.M;
         return a(1083162480 - 20709, -1083162480 - -21135, (int)var15) + var10000x + a(1083162480 - 20678, 1083162480 - (char)-31056, (int)var15);
      };
      var37 = 27202;
      var40 = 5079706668550289500L ^ var2;
      this.I = var1.createTexture(var34, 12, TextureFormat.RGBA8, var25, var24, 1, 1);
      this.R = var1.createTextureView(this.I);
      this.g = var4;
      this.G = var5;
   }

   private void T(long var1, byte var3) {
      long var4 = var1 << 8 | (long)var3 << 56 >>> 56;
      boolean var6 = false;
      GpuTextureView var10000 = this.m;
      if (var1 >= 0L) {
         if (this.m == null) {
            return;
         }

         this.m.close();
         this.B.close();
         this.V.close();
         this.u.close();
         this.U.close();
         this.F.close();
         var10000 = this.R;
      }

      var10000.close();
      this.I.close();
      this.m = this.V = this.U = this.R = null;
      this.B = this.u = this.F = this.I = null;
   }

   static void setTiming(boolean var0) {
      w = var0;
      W = 0.0;
      z = 0.0;
      i = 0;
      A = 0;
   }

   @Nullable
   private static GpuQuery L(CommandEncoder var0, long var1) {
      boolean var3 = false;
      if (S != null) {
         OptionalLong var4 = S.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         S.close();
         S = null;
         z = z + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++A;
         long var10002 = 8772828946664722484L ^ var1;
         if (var10000 == 120) {
            Logger var5 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var7 = 1107934710 + 10589;
            Object[] var8 = new Object[3];
            var8[0] = String.format(Locale.ROOT, "%.3f", W / (double)A);
            var8[1] = String.format(Locale.ROOT, "%.3f", z / (double)A);
            var8[2] = i / A;
            var5.info("Purxiy glass: {} ms CPU (every layer), {} ms GPU (a layer) per frame ({} vertices on average)", var8);
            W = 0.0;
            z = 0.0;
            i = 0;
            A = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public void releaseInstanceResources() {
      int var3 = 0;
      this.y.close();

      try {
         if (this.m != null) {
            this.m.close();
         }
      } catch (Exception var563) {
         var3++;
      } finally {
         this.m = null;
      }

      try {
         if (this.V != null) {
            this.V.close();
         }
      } catch (Exception var561) {
         var3++;
      } finally {
         this.V = null;
      }

      try {
         if (this.U != null) {
            this.U.close();
         }
      } catch (Exception var559) {
         var3++;
      } finally {
         this.U = null;
      }

      try {
         if (this.R != null) {
            this.R.close();
         }
      } catch (Exception var557) {
         var3++;
      } finally {
         this.R = null;
      }

      try {
         if (this.n != null) {
            this.n.close();
         }
      } catch (Exception var555) {
         var3++;
      } finally {
         this.n = null;
      }

      for (int var4 = 0; var4 < this.v.length; var4++) {
         try {
            if (this.v[var4] != null) {
               this.v[var4].close();
            }
         } catch (Exception var553) {
            var3++;
         } finally {
            this.v[var4] = null;
         }
      }

      for (int var565 = 0; var565 < this.j.length; var565++) {
         try {
            if (this.j[var565] != null) {
               this.j[var565].close();
            }
         } catch (Exception var551) {
            var3++;
         } finally {
            this.j[var565] = null;
         }
      }

      try {
         if (this.k != null) {
            this.k.close();
         }
      } catch (Exception var549) {
         var3++;
      } finally {
         this.k = null;
      }

      try {
         if (this.c != null) {
            this.c.close();
         }
      } catch (Exception var547) {
         var3++;
      } finally {
         this.c = null;
      }

      try {
         if (this.B != null) {
            this.B.close();
         }
      } catch (Exception var545) {
         var3++;
      } finally {
         this.B = null;
      }

      try {
         if (this.u != null) {
            this.u.close();
         }
      } catch (Exception var543) {
         var3++;
      } finally {
         this.u = null;
      }

      try {
         if (this.F != null) {
            this.F.close();
         }
      } catch (Exception var541) {
         var3++;
      } finally {
         this.F = null;
      }

      try {
         if (this.I != null) {
            this.I.close();
         }
      } catch (Exception var539) {
         var3++;
      } finally {
         this.I = null;
      }

      try {
         if (this.O != null) {
            this.O.close();
         }
      } catch (Exception var537) {
         var3++;
      } finally {
         this.O = null;
      }

      try {
         if (this.H != null) {
            MemoryUtil.memFree(this.H);
         }
      } catch (Exception var535) {
         var3++;
      } finally {
         this.H = null;
      }

      try {
         if (this.N != null) {
            MemoryUtil.memFree(this.N);
         }
      } catch (Exception var533) {
         var3++;
      } finally {
         this.N = null;
      }

      if (var3 != 0) {
         throw new IllegalStateException("Private visual instance GPU cleanup failed");
      }
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (S != null) {
            S.close();
         }
      } catch (Exception var7) {
         var2++;
      } finally {
         S = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var19 = 17273193816521L;
      String[] var17 = new String[45];
      int var15 = 0;
      String var14 = "§Õ]8\u0001¹9\u001b0\u001c\u0011©5\u0017¿TÑ\u000bâ\u0090¦0X-Ïm®Ò\u0003\u001b\u008bB\fP¾£UÞ\u0014Á¡K¸\u00adn\u000b[ßÅ<è\u0095«\u009b@¾B\u001b\fÐ\u0097ë÷CHª-I\u0096øÑ\u000f'à\u0084ó\u009eJý\u008fjU¦°L\u000bÞÉ\u001f\u0011>S=4%ø\u0011$\u00adßÃ«I\u0018ÍÚ\u009f)\u0091\u0015\u001csDwj\u0001ô\u0017\u008d\u0014ÃS\u0098£¦0éÈ8\u0096ÂÊ\u0080(*\u0092ö\u008d\u001f\u001cPR´¹7w_í¥´p0²YUFàBßM\u0007,c}h)\u0006\n\u0087ko9Do!³X\u0004ò{\u0000i\b\u009aOë_Y\u008fAn\u0005?ãL\u001a\u0092\u0005¿\u001b\u0092£ù\u0006Ä}5¼\u0093þ\u0005\u0082Èù\u009b\u0095\tm\u0080\u0000Q5\u0000ÆEè\u0005!ù#Z´\u0003ã\ny\u0003¦\u0096Ñ\bÓÄÂ.|¡å«\n h½\u008f\u001dO¼ÆDØ\u0004®ç2^\u00069z´(¡ª\u0005çrUÌ\u0000\f.\u009flq'\u0090ì=¹»\u0004¦\bßðC¨Lqã³]èìÙµæÇA\u00ad,³\u009cÀËÜ\u001b\u008e»å¨#²td\u0018ÐÊ>\fi}Ý\u001ev$\u001fÄOdNÖï\u0017&ùÈîåX?¸îöw\u0013\t³aÚÜ¬RæZâQ{ðÏ\u0081á\u000b ¹+þÐ\u009b+¦¨#ti=ë)Ã\u0086:\u0007å¬R\r\u0098.«\u00adòò\u009dÁR\u0095Y\u0087B\u000besmÇ\u0097d_Õ\u000bMy\u0006\u0087C[\u009b\u0082 \u0011]F\u0089Ñ\u0087\u001cq[ß\u0091Ù¾\u0010\u0013Ê5&\f>\u008c\u0097§l\"pt\u007fÎ\u007fÂ\t)B\u0083q=z\u0086ÄÓ\r\b\u008bÅYeZ1\u001e\"Å]\u000eé\b9æâ¼½ÅÛö\u0006\u001bÖz¾\u009a\u0004\féÃmN3\u001f\u009bÓ\u0002:Ð\\\rÈËÝQf[Q>.ÁÜ\u008eÙ\fc\u0007a$Rµ(\u0086t\u0090\u001e\t\fè\t\u00adË\u0091öcî\u001d\u009d3¨\u000bL6Mît¬tË\f\u00074\u000b¬ÓTÓ°æ»\u0085\u0097Gê\u0004,\u0017Ûä";
      int var16 = "§Õ]8\u0001¹9\u001b0\u001c\u0011©5\u0017¿TÑ\u000bâ\u0090¦0X-Ïm®Ò\u0003\u001b\u008bB\fP¾£UÞ\u0014Á¡K¸\u00adn\u000b[ßÅ<è\u0095«\u009b@¾B\u001b\fÐ\u0097ë÷CHª-I\u0096øÑ\u000f'à\u0084ó\u009eJý\u008fjU¦°L\u000bÞÉ\u001f\u0011>S=4%ø\u0011$\u00adßÃ«I\u0018ÍÚ\u009f)\u0091\u0015\u001csDwj\u0001ô\u0017\u008d\u0014ÃS\u0098£¦0éÈ8\u0096ÂÊ\u0080(*\u0092ö\u008d\u001f\u001cPR´¹7w_í¥´p0²YUFàBßM\u0007,c}h)\u0006\n\u0087ko9Do!³X\u0004ò{\u0000i\b\u009aOë_Y\u008fAn\u0005?ãL\u001a\u0092\u0005¿\u001b\u0092£ù\u0006Ä}5¼\u0093þ\u0005\u0082Èù\u009b\u0095\tm\u0080\u0000Q5\u0000ÆEè\u0005!ù#Z´\u0003ã\ny\u0003¦\u0096Ñ\bÓÄÂ.|¡å«\n h½\u008f\u001dO¼ÆDØ\u0004®ç2^\u00069z´(¡ª\u0005çrUÌ\u0000\f.\u009flq'\u0090ì=¹»\u0004¦\bßðC¨Lqã³]èìÙµæÇA\u00ad,³\u009cÀËÜ\u001b\u008e»å¨#²td\u0018ÐÊ>\fi}Ý\u001ev$\u001fÄOdNÖï\u0017&ùÈîåX?¸îöw\u0013\t³aÚÜ¬RæZâQ{ðÏ\u0081á\u000b ¹+þÐ\u009b+¦¨#ti=ë)Ã\u0086:\u0007å¬R\r\u0098.«\u00adòò\u009dÁR\u0095Y\u0087B\u000besmÇ\u0097d_Õ\u000bMy\u0006\u0087C[\u009b\u0082 \u0011]F\u0089Ñ\u0087\u001cq[ß\u0091Ù¾\u0010\u0013Ê5&\f>\u008c\u0097§l\"pt\u007fÎ\u007fÂ\t)B\u0083q=z\u0086ÄÓ\r\b\u008bÅYeZ1\u001e\"Å]\u000eé\b9æâ¼½ÅÛö\u0006\u001bÖz¾\u009a\u0004\féÃmN3\u001f\u009bÓ\u0002:Ð\\\rÈËÝQf[Q>.ÁÜ\u008eÙ\fc\u0007a$Rµ(\u0086t\u0090\u001e\t\fè\t\u00adË\u0091öcî\u001d\u009d3¨\u000bL6Mît¬tË\f\u00074\u000b¬ÓTÓ°æ»\u0085\u0097Gê\u0004,\u0017Ûä"
         .length();
      char var13 = '\n';
      int var24 = -1;

      label93:
      while (true) {
         String var10000 = var14.substring(++var24, var24 + var13);
         int var10001 = -1;

         while (true) {
            char[] var58;
            label88: {
               char[] var36 = var10000.toCharArray();
               int var10003 = var36.length;
               int var18 = 0;
               var58 = var36;
               int _vf_len_1 = var10003;
               char[] var78;
               int var10004;
               if (var10003 <= 1) {
                  var78 = var36;
                  var10004 = var18;
               } else {
                  var58 = var36;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label88;
                  }

                  var78 = var36;
                  var10004 = var18;
               }

               while (true) {
                  var78[var10004] = (char)(var78[var10004] ^ switch (var18 % 7) {
                     case 0 -> 6;
                     case 1 -> 71;
                     case 2 -> 44;
                     case 3 -> 99;
                     case 4 -> 13;
                     case 5 -> 19;
                     default -> 88;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var78 = var58;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var78 = var58;
                     var10004 = var18;
                  }
               }
            }

            String var85 = new String(var58).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var85;
                  if ((var24 += var13) >= var16) {
                     break label93;
                  }

                  var13 = var14.charAt(var24);
                  break;
               default:
                  if (var15 >= var17.length) {
                     break label93;
                  }
                  var17[var15++] = var85;
                  if ((var24 += var13) < var16) {
                     var13 = var14.charAt(var24);
                     continue label93;
                  }

                  var14 = "\u001b&\u0006\u0004k\u0003otÎ";
                  var16 = "\u001b&\u0006\u0004k\u0003otÎ".length();
                  var13 = 5;
                  var24 = -1;
            }

            var10000 = var14.substring(++var24, var24 + var13);
            var10001 = 0;
         }
      }

                     a = var17;
                     b = new String[45];
                     long[] var10 = new long[22];
                     int var7 = 0;
                     String var8 = "o4m\u0088¢Ðl\u000fêýsÏ9[»wó\u0019õÏq\u0081\u0003¸Î\u008aÜ\u0003g5+fÑKâmwÖ\u0003\u0000V\u0000\u0091¥`åßf7w9\u000bÓÎ½ìùQ{\u0012\u0080z¶¦Ø\u0085\u007f/4$Bù\u00930YR©ªXøê(ÎwA\u009b\u000eKÎàëAz\u009a\u007f±/g>«\u0088\u007fâOÝ\u0004e\u0017\u0083Ú\u00ad¦rU¨OBzDL;gI¬\u0095\u0005\u0096Ø(!òëÆ>Ä\u0016iáCâ²\u001dV1t\u0000ð¥)-ÿG»\u0080\u0018£²`nx";
                     int var9 = "o4m\u0088¢Ðl\u000fêýsÏ9[»wó\u0019õÏq\u0081\u0003¸Î\u008aÜ\u0003g5+fÑKâmwÖ\u0003\u0000V\u0000\u0091¥`åßf7w9\u000bÓÎ½ìùQ{\u0012\u0080z¶¦Ø\u0085\u007f/4$Bù\u00930YR©ªXøê(ÎwA\u009b\u000eKÎàëAz\u009a\u007f±/g>«\u0088\u007fâOÝ\u0004e\u0017\u0083Ú\u00ad¦rU¨OBzDL;gI¬\u0095\u0005\u0096Ø(!òëÆ>Ä\u0016iáCâ²\u001dV1t\u0000ð¥)-ÿG»\u0080\u0018£²`nx"
                        .length();
                     int var6 = 0;

                     label67:
                     while (true) {
                        int var43 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var43, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var10;
                        var43 = var7++;
                        long var64 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var86 = -1;

                        while (true) {
                           long var100 = var64 ^ var19;
                           switch (var86) {
                              case 0:
                                 var26[var43] = var100;
                                 if (var6 >= var9) {
                                    d = var10;
                                    e = new Integer[22];
                                    short var27 = 10810;
                                    E = 2432;
                                    long[] var4 = new long[19];
                                    int var1 = 0;
                                    String var2 = "\u00069F\u0086\u0088ª¶¸3Éß\u0011²´\u0018¶\u0000ß ÚÂ¶««[\u0093iòýXÂ®M\u0082\u0011'\u001dP ÿ\u0014Ú}\u0011\u0011x\u008dV\u0012\"§¨\u0092ì\u008c=\u001bt\u0003h¦\u0003á£\u001e\fQÅÊ\r§pZ}~è\u009b¶g\u0091\t\"\u0087ºbz\u0016Ò}¡\u0082\u008ev\u0088\u0099ü#\tUh%ªm\u0013\u001fçS\u0084Æ\u0087Cÿ\n¶#Ò\u008c ù´g\u00956\u009b=ß\u008f\u0014A\u0007\u0082#¶À\u008e¿";
                                    int var3 = "\u00069F\u0086\u0088ª¶¸3Éß\u0011²´\u0018¶\u0000ß ÚÂ¶««[\u0093iòýXÂ®M\u0082\u0011'\u001dP ÿ\u0014Ú}\u0011\u0011x\u008dV\u0012\"§¨\u0092ì\u008c=\u001bt\u0003h¦\u0003á£\u001e\fQÅÊ\r§pZ}~è\u009b¶g\u0091\t\"\u0087ºbz\u0016Ò}¡\u0082\u008ev\u0088\u0099ü#\tUh%ªm\u0013\u001fçS\u0084Æ\u0087Cÿ\n¶#Ò\u008c ù´g\u00956\u009b=ß\u008f\u0014A\u0007\u0082#¶À\u008e¿"
                                       .length();
                                    int var0 = 0;

                                    label57:
                                    while (true) {
                                       int var47 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var47, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var28 = var4;
                                       var47 = var1++;
                                       long var66 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var88 = -1;

                                       while (true) {
                                          var100 = var66 ^ var19;
                                          switch (var88) {
                                             case 0:
                                                var28[var47] = var100;
                                                if (var0 >= var3) {
                                                   h = var4;
                                                   p = new Long[19];
                                                   Builder var29 = VertexFormat.builder();
                                                   var47 = 1164688020 - (char)-32512;
                                                   int var68 = 1164688020 - (char)-20140;
                                                   int var90 = (int)var19;
                                                   Builder var30 = var29.add("Position", VertexFormatElement.POSITION);
                                                   var47 = 1164688020 - (char)-32518;
                                                   int var69 = -1164688020 - -29581;
                                                   int var91 = (int)var19;
                                                   Builder var31 = var30.add("UV0", VertexFormatElement.UV0);
                                                   var47 = 1164688020 - (char)-32544;
                                                   int var70 = -1164688020 - -27595;
                                                   int var92 = (int)var19;
                                                   Builder var32 = var31.add("UV2", VertexFormatElement.UV2);
                                                   var47 = 1164688020 - (char)-32513;
                                                   int var71 = 1164688020 - 25812;
                                                   int var93 = (int)var19;
                                                   Builder var33 = var32.add("Normal", VertexFormatElement.NORMAL).padding(1);
                                                   var47 = 1164688020 - (char)-32524;
                                                   int var72 = -1164688020 - -18418;
                                                   int var94 = (int)var19;
                                                   Builder var34 = var33.add("Bounds", dev.purxiy.gfx.shader.ShaderPosLocal.POS_LOCAL);
                                                   var47 = 1164688020 - (char)-32553;
                                                   int var73 = -1164688020 - -((char)-29782);
                                                   int var95 = (int)var19;
                                                   l = var34.add("Color", VertexFormatElement.COLOR).build();
                                                   Q = l.getVertexSize();
                                                   int var74 = 1164688020 - (char)-32530;
                                                   int var96 = -1164688020 - -((char)-23337);
                                                   int var103 = (int)var19;
                                                   x = new GlassPurxiyGlass("world");
                                                   int var75 = 1164688020 - (char)-32527;
                                                   int var97 = 1164688020 - (char)-27515;
                                                   int var104 = (int)var19;
                                                   f = new GlassPurxiyGlass("hand");
                                                   if (Q != 48) {
                                                      int var98 = 1164688020 - (char)-32541;
                                                      int var105 = -1164688020 - -((char)-20118);
                                                      int var106 = (int)var19;
                                                      throw new IllegalStateException("Unexpected Purxiy glass vertex size " + Q);
                                                   }

                                                   break label67;
                                                }
                                                break;
                                             default:
                                                var28[var47] = var100;
                                                if (var0 < var3) {
                                                   continue label57;
                                                }

                                                var2 = "\u001c9ÁJöçõzm0º\u00ad\u0086|\u000b{";
                                                var3 = "\u001c9ÁJöçõzm0º\u00ad\u0086|\u000b{".length();
                                                var0 = 0;
                                          }

                                          int var49 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var49, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var28 = var4;
                                          var47 = var1++;
                                          var66 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var88 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var43] = var100;
                                 if (var6 < var9) {
                                    continue label67;
                                 }

                                 var8 = "Y©&Ä¨\u008a\u0016a¤>¶|Ö¬äÝ";
                                 var9 = "Y©&Ä¨\u008a\u0016a¤>¶|Ö¬äÝ".length();
                                 var6 = 0;
                           }

                           int var45 = var6;
                           var6 += 8;
                           var11 = var8.substring(var45, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var10;
                           var43 = var7++;
                           var64 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var86 = 0;
                        }
                     }
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -10113) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 98;
            case 1 -> 19;
            case 2 -> 240;
            case 3 -> 87;
            case 4 -> 78;
            case 5 -> 194;
            case 6 -> 3;
            case 7 -> 156;
            case 8 -> 25;
            case 9 -> 238;
            case 10 -> 178;
            case 11 -> 165;
            case 12 -> 221;
            case 13 -> 239;
            case 14 -> 108;
            case 15 -> 146;
            case 16 -> 170;
            case 17 -> 24;
            case 18 -> 181;
            case 19 -> 43;
            case 20 -> 161;
            case 21 -> 122;
            case 22 -> 61;
            case 23 -> 164;
            case 24 -> 223;
            case 25 -> 9;
            case 26 -> 119;
            case 27 -> 18;
            case 28 -> 220;
            case 29 -> 182;
            case 30 -> 232;
            case 31 -> 4;
            case 32 -> 126;
            case 33 -> 127;
            case 34 -> 235;
            case 35 -> 96;
            case 36 -> 135;
            case 37 -> 52;
            case 38 -> 215;
            case 39 -> 58;
            case 40 -> 195;
            case 41 -> 51;
            case 42 -> 219;
            case 43 -> 60;
            case 44 -> 173;
            case 45 -> 110;
            case 46 -> 39;
            case 47 -> 140;
            case 48 -> 106;
            case 49 -> 248;
            case 50 -> 97;
            case 51 -> 92;
            case 52 -> 218;
            case 53 -> 22;
            case 54 -> 42;
            case 55 -> 1;
            case 56 -> 246;
            case 57 -> 101;
            case 58 -> 116;
            case 59 -> 94;
            case 60 -> 184;
            case 61 -> 206;
            case 62 -> 86;
            case 63 -> 26;
            case 64 -> 17;
            case 65 -> 212;
            case 66 -> 233;
            case 67 -> 107;
            case 68 -> 209;
            case 69 -> 229;
            case 70 -> 237;
            case 71 -> 234;
            case 72 -> 185;
            case 73 -> 180;
            case 74 -> 56;
            case 75 -> 11;
            case 76 -> 90;
            case 77 -> 252;
            case 78 -> 21;
            case 79 -> 193;
            case 80 -> 34;
            case 81 -> 142;
            case 82 -> 37;
            case 83 -> 28;
            case 84 -> 228;
            case 85 -> 83;
            case 86 -> 0;
            case 87 -> 143;
            case 88 -> 124;
            case 89 -> 134;
            case 90 -> 8;
            case 91 -> 205;
            case 92 -> 137;
            case 93 -> 199;
            case 94 -> 251;
            case 95 -> 183;
            case 96 -> 158;
            case 97 -> 230;
            case 98 -> 154;
            case 99 -> 208;
            case 100 -> 10;
            case 101 -> 131;
            case 102 -> 85;
            case 103 -> 103;
            case 104 -> 138;
            case 105 -> 244;
            case 106 -> 123;
            case 107 -> 91;
            case 108 -> 67;
            case 109 -> 217;
            case 110 -> 63;
            case 111 -> 204;
            case 112 -> 44;
            case 113 -> 198;
            case 114 -> 114;
            case 115 -> 254;
            case 116 -> 176;
            case 117 -> 71;
            case 118 -> 139;
            case 119 -> 59;
            case 120 -> 189;
            case 121 -> 186;
            case 122 -> 190;
            case 123 -> 249;
            case 124 -> 75;
            case 125 -> 171;
            case 126 -> 80;
            case 127 -> 111;
            case 128 -> 177;
            case 129 -> 64;
            case 130 -> 227;
            case 131 -> 166;
            case 132 -> 47;
            case 133 -> 136;
            case 134 -> 74;
            case 135 -> 41;
            case 136 -> 247;
            case 137 -> 2;
            case 138 -> 160;
            case 139 -> 104;
            case 140 -> 187;
            case 141 -> 100;
            case 142 -> 27;
            case 143 -> 211;
            case 144 -> 216;
            case 145 -> 153;
            case 146 -> 200;
            case 147 -> 130;
            case 148 -> 120;
            case 149 -> 213;
            case 150 -> 159;
            case 151 -> 23;
            case 152 -> 243;
            case 153 -> 168;
            case 154 -> 7;
            case 155 -> 53;
            case 156 -> 224;
            case 157 -> 203;
            case 158 -> 36;
            case 159 -> 12;
            case 160 -> 62;
            case 161 -> 148;
            case 162 -> 31;
            case 163 -> 196;
            case 164 -> 54;
            case 165 -> 155;
            case 166 -> 49;
            case 167 -> 30;
            case 168 -> 6;
            case 169 -> 169;
            case 170 -> 102;
            case 171 -> 33;
            case 172 -> 152;
            case 173 -> 157;
            case 174 -> 82;
            case 175 -> 214;
            case 176 -> 95;
            case 177 -> 179;
            case 178 -> 113;
            case 179 -> 99;
            case 180 -> 93;
            case 181 -> 16;
            case 182 -> 46;
            case 183 -> 45;
            case 184 -> 175;
            case 185 -> 20;
            case 186 -> 129;
            case 187 -> 76;
            case 188 -> 69;
            case 189 -> 141;
            case 190 -> 109;
            case 191 -> 29;
            case 192 -> 105;
            case 193 -> 145;
            case 194 -> 50;
            case 195 -> 172;
            case 196 -> 150;
            case 197 -> 236;
            case 198 -> 14;
            case 199 -> 66;
            case 200 -> 207;
            case 201 -> 225;
            case 202 -> 133;
            case 203 -> 210;
            case 204 -> 72;
            case 205 -> 73;
            case 206 -> 191;
            case 207 -> 35;
            case 208 -> 151;
            case 209 -> 88;
            case 210 -> 81;
            case 211 -> 117;
            case 212 -> 242;
            case 213 -> 245;
            case 214 -> 222;
            case 215 -> 255;
            case 216 -> 57;
            case 217 -> 115;
            case 218 -> 118;
            case 219 -> 202;
            case 220 -> 84;
            case 221 -> 128;
            case 222 -> 13;
            case 223 -> 5;
            case 224 -> 174;
            case 225 -> 162;
            case 226 -> 70;
            case 227 -> 40;
            case 228 -> 250;
            case 229 -> 253;
            case 230 -> 149;
            case 231 -> 121;
            case 232 -> 89;
            case 233 -> 132;
            case 234 -> 147;
            case 235 -> 144;
            case 236 -> 15;
            case 237 -> 192;
            case 238 -> 112;
            case 239 -> 201;
            case 240 -> 65;
            case 241 -> 55;
            case 242 -> 68;
            case 243 -> 241;
            case 244 -> 188;
            case 245 -> 38;
            case 246 -> 32;
            case 247 -> 77;
            case 248 -> 231;
            case 249 -> 197;
            case 250 -> 167;
            case 251 -> 79;
            case 252 -> 226;
            case 253 -> 48;
            case 254 -> 125;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29906;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 2659) & 32767;
      if (p[var3] == null) {
         p[var3] = h[var3] ^ var1;
      }

      return p[var3];
   }
}
