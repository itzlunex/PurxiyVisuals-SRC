package dev.purxiy.features.bokeh;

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
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

final class BokehPipeline {
   private static final int m;
   private static final RenderPipeline X;
   private static final RenderPipeline b;
   private static final RenderPipeline G;
   private static final RenderPipeline n;
   private static final RenderPipeline t;
   private static final RenderPipeline o;
   private static final RenderPipeline D;
   private static final RenderPipeline v;
   private static final RenderPipeline K;
   private static final RenderPipeline V;
   private static final RenderPipeline A;
   @Nullable
   private static GpuBuffer c;
   @Nullable
   private static ByteBuffer u;
   @Nullable
   private static BokehPipeline.Inner_c z;
   @Nullable
   private static BokehPipeline.Inner_c x;
   @Nullable
   private static BokehPipeline.Inner_c M;
   @Nullable
   private static BokehPipeline.Inner_c g;
   @Nullable
   private static BokehPipeline.Inner_c a;
   @Nullable
   private static BokehPipeline.Inner_c Z;
   @Nullable
   private static BokehPipeline.Inner_c s;
   @Nullable
   private static BokehPipeline.Inner_c r;
   private static int l;
   private static int F;
   private static int I;
   private static final String[] C;
   private static boolean Q;
   private static final GpuQuery[] E;
   private static final double[] w;
   private static int p;
   private static boolean S;
   private static final String[] d;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] h;
   private static final long i;

   private BokehPipeline() {
   }

   private static RenderPipeline p(long var0, String var2, @Nullable String var3, String var4, boolean var5, String... var6) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var2));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh")).withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var3));
      Builder var7 = var10000.withUniform("PurxiyBokeh", class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      String[] var8 = var6;
      int var9 = var6.length;
      int var10 = 0;

      while (true) {
         if (var10 >= var9) {
            if (var4 != null) {
               var7.withShaderDefine(var4);
            }
            break;
         }

         String var11 = var8[var10];
         var7.withSampler(var11);
         if (var0 <= 1L) {
            break;
         }

         var10++;
      }

      if (var5) {
         var10000 = var7.withShaderDefine("MASKED");
         var10000.withSampler("HandMaskSampler");
      }

      return var7.build();
   }

   static void setTiming(boolean var0) {
      Q = var0;
      Arrays.fill(w, 0.0);
      p = 0;
   }

   static void draw(class_310 var0) {
      long var1 = 41824381453316L;
      long var3 = var1 ^ 33858690680553L;
      long var5 = var1 ^ 98496630447860L;
      int var7 = (int)((var1 ^ 98269607747651L) >>> 32);
      int var8 = (int)((var1 ^ 98269607747651L) << 32 >>> 32);
      long var9 = var1 ^ 29109740695932L;
      int var11 = (int)((var1 ^ 33057850450513L) >>> 48);
      long var12 = (var1 ^ 33057850450513L) << 16 >>> 16;
      int var14 = (int)((var1 ^ 49576419969974L) >>> 48);
      long var15 = (var1 ^ 49576419969974L) << 16 >>> 16;
      long var17 = var1 ^ 99917286827667L;
      class_276 var19 = var0.method_1522();
      GpuTexture var20 = var19.method_30277();
      GpuTextureView var21 = var19.method_71639();
      GpuTextureView var22 = var19.method_71640();
      if (var20 != null && var21 != null && var22 != null) {
         GpuDevice var23 = RenderSystem.getDevice();
         GpuTextureView var24 = dev.purxiy.features.bokeh.BokehMirrorCapture.z ? MixinListener_Y1.handMask() : null;
         RenderPipeline var25 = var24 != null ? b : X;
         RenderPipeline var26 = var24 != null ? v : D;
         RenderPipeline var27 = var24 != null ? V : K;

         for (RenderPipeline var31 : new RenderPipeline[]{var25, G, n, t, o, var26, A, var27}) {
            if (!var23.precompilePipeline(var31).isValid()) {
               return;
            }
         }

         int var54 = var19.field_1482;
         int var55 = var19.field_1481;
         y(var23, var54, (char)var14, var55, var15);
         CommandEncoder var56 = var23.createCommandEncoder();
         S = Q && e(var17);
         GpuQuery var57 = Q(var56, 0, var3);
         var56.copyTextureToTexture(var20, z.a, 0, 0, 0, 0, 0, var54, var55);
         var56.writeToBuffer(c.slice(), S((short)var11, var12, var54, var55));
         class_12137 var32 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var33 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         RenderPass var34 = J(var56, var9, "prep", x, var25, false);

         try {
            var34.bindTexture("SceneSampler", z.d, var32);
            var34.bindTexture("DepthSampler", var22, var32);
            if (var24 != null) {
               var34.bindTexture("HandMaskSampler", var24, var32);
            }

            var34.draw(0, 3);
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var53) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (Throwable var45) {
                  var53.addSuppressed(var45);
               }
            }

            throw var53;
         }

         if (var34 != null) {
            var34.close();
         }

         var34 = J(var56, var9, "half grid", M, G, false);

         try {
            int var78 = -10092390 - -2228;
            var34.bindTexture("PrepSampler", x.d, var32);
            int var68 = -10092390 - -2197;
            var34.draw(0, 3);
            var78 = -10092390 - -15696;
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var50) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (Throwable var44) {
                  var50.addSuppressed(var44);
               }
            }

            throw var50;
         }

         if (var34 != null) {
            var34.close();
         }

         var34 = J(var56, var9, "tiles", g, n, false);

         try {
            int var80 = -10092390 - -2228;
            var34.bindTexture("PrepSampler", x.d, var32);
            int var69 = -10092390 - -2197;
            var34.draw(0, 3);
            var80 = -10092390 - -15696;
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var49) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (Throwable var43) {
                  var49.addSuppressed(var43);
               }
            }

            throw var49;
         }

         if (var34 != null) {
            var34.close();
         }

         var34 = J(var56, var9, "reach", a, t, false);

         try {
            int var82 = -10092390 - -2224;
            var34.bindTexture("TileSampler", g.d, var32);
            int var70 = -10092390 - -2197;
            var34.draw(0, 3);
            var82 = -10092390 - -15696;
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var48) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (Throwable var42) {
                  var48.addSuppressed(var42);
               }
            }

            throw var48;
         }

         if (var34 != null) {
            var34.close();
         }

         var57 = p(var56, var7, var8, var57, 1);
         var34 = J(var56, var9, "gather", Z, o, false);

         try {
            int var84 = -10092390 - -2228;
            var34.bindTexture("PrepSampler", x.d, var33);
            var84 = -10092390 - -2274;
            var34.bindTexture("HalfSampler", M.d, var33);
            var84 = -10092390 - -2224;
            var34.bindTexture("TileSampler", a.d, var32);
            int var71 = -10092390 - -2197;
            var34.draw(0, 3);
            var84 = -10092390 - -15696;
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var47) {
            if (var34 != null) {
               try {
                  var34.close();
               } catch (Throwable var41) {
                  var47.addSuppressed(var41);
               }
            }

            throw var47;
         }

         if (var34 != null) {
            var34.close();
         }

         var57 = p(var56, var7, var8, var57, 2);
         boolean var65 = dev.purxiy.features.bokeh.BokehMirrorCapture.R > 0.005F;
         if (var65) {
            RenderPass var35 = J(var56, var9, "lights", s, var26, false);

            try {
               int var88 = -10092390 - -2221;
               var35.bindTexture("SceneSampler", z.d, var32);
               var88 = -10092390 - -2228;
               var35.bindTexture("PrepSampler", x.d, var33);
               var88 = -10092390 - -2225;
               var35.bindTexture("DepthSampler", var22, var32);
               if (var24 != null) {
                  var88 = -10092390 - -2265;
                  var35.bindTexture("HandMaskSampler", var24, var32);
               }

               var35.draw(0, 3);
               int var72 = -10092390 - -2197;
               var88 = -10092390 - -15696;
               dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
            } catch (Throwable var52) {
               if (var35 != null) {
                  try {
                     var35.close();
                  } catch (Throwable var40) {
                     var52.addSuppressed(var40);
                  }
               }

               throw var52;
            }

            if (var35 != null) {
               var35.close();
            }
         }

         RenderPass var66 = J(var56, var9, "discs", r, A, true);

         try {
            if (var65) {
               int var93 = -10092390 - -2185;
               var66.bindTexture("SpotSampler", s.d, var32);
               var93 = -10092390 - -2221;
               var66.bindTexture("SceneSampler", z.d, var32);
               var93 = -10092390 - -2228;
               var66.bindTexture("PrepSampler", x.d, var32);
               var93 = -10092390 - -2195;
               var66.bindTexture("GatherSampler", Z.d, var32);
               int var73 = -10092390 - -2197;
               var66.draw(0, s.P * s.W * 6);
               var93 = -10092390 - -15696;
               dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
            }
         } catch (Throwable var46) {
            if (var66 != null) {
               try {
                  var66.close();
               } catch (Throwable var39) {
                  var46.addSuppressed(var39);
               }
            }

            throw var46;
         }

         if (var66 != null) {
            var66.close();
         }

         var57 = p(var56, var7, var8, var57, 3);
         var66 = var56.createRenderPass(() -> {
            int var10000x = -137492430 + -((char)-20363);
            int var10001x = -137492430 + -((char)-12422);
            int var10002x = (int)var5;
            return "Purxiy bokeh";
         }, var21, OptionalInt.empty());

         try {
            var66.setPipeline(var27);
            RenderSystem.bindDefaultUniforms(var66);
            int var98 = -10092390 - -2277;
            var66.setUniform("PurxiyBokeh", c);
            var98 = -10092390 - -2221;
            var66.bindTexture("SceneSampler", z.d, var32);
            var98 = -10092390 - -2225;
            var66.bindTexture("DepthSampler", var22, var32);
            var98 = -10092390 - -2228;
            var66.bindTexture("PrepSampler", x.d, var32);
            var98 = -10092390 - -2195;
            var66.bindTexture("GatherSampler", Z.d, var32);
            var98 = -10092390 - -2232;
            var66.bindTexture("SpriteSampler", r.d, var33);
            if (var24 != null) {
               var98 = -10092390 - -2265;
               var66.bindTexture("HandMaskSampler", var24, var32);
            }

            var66.draw(0, 3);
            int var74 = -10092390 - -2197;
            var98 = -10092390 - -15696;
            dev.purxiy.features.bokeh.BokehMirrorCapture.metric("drawn");
         } catch (Throwable var51) {
            if (var66 != null) {
               try {
                  var66.close();
               } catch (Throwable var38) {
                  var51.addSuppressed(var38);
               }
            }

            throw var51;
         }

         if (var66 != null) {
            var66.close();
         }

         p(var56, var7, var8, var57, -1);
      }
   }

   @Nullable
   private static GpuQuery Q(CommandEncoder var0, int var1, long var2) {
      if (!S) {
         return null;
      } else {
         GpuQuery var4 = var0.timerQueryBegin();
         E[var1] = var4;
         return var4;
      }
   }

   @Nullable
   private static GpuQuery p(CommandEncoder var0, @Nullable int var1, int var2, GpuQuery var3, int var4) {
      long var5 = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long var7 = var5 ^ 78801815266986L;
      if (var3 != null) {
         var0.timerQueryEnd(var3);
      }

      return var4 < 0 ? null : Q(var0, var4, var7);
   }

   private static RenderPass J(CommandEncoder var0, long var1, String var3, BokehPipeline.Inner_c var4, RenderPipeline var5, boolean var6) {
      long var7 = var1 ^ 120564699429840L;
      boolean var9 = false;
      RenderPass var10 = var0.createRenderPass(() -> {
         int var10001x = 1957792590 + 30894;
         int var10002x = -1957792590 + -((char)-19795);
         int var10003x = (int)var7;
         return "Purxiy bokeh " + var3;
      }, var4.d, var6 ? OptionalInt.of(0) : OptionalInt.empty());
      var10.setPipeline(var5);
      RenderSystem.bindDefaultUniforms(var10);
      var10.setUniform("PurxiyBokeh", c);
      return var10;
   }

   private static ByteBuffer S(short var0, long var1, int var3, int var4) {
      float var8;
      float var16;
      Std140Builder var10000;
      float var10001;
      float var10002;
      label18: {
         var8 = dev.purxiy.features.bokeh.BokehMirrorCapture.presenceCurve();
         float var9 = dev.purxiy.features.bokeh.BokehHelper_W.maxBlur(var4);
         float var10 = dev.purxiy.features.bokeh.BokehMirrorCapture.B;
         boolean var7 = false;
         float var11 = dev.purxiy.features.bokeh.BokehHelper_W.autoScale(dev.purxiy.features.bokeh.BokehMirrorCapture.p, var4, dev.purxiy.features.bokeh.BokehMirrorCapture.l);
         float var12 = dev.purxiy.features.bokeh.BokehHelper_W.distanceBlur(dev.purxiy.features.bokeh.BokehMirrorCapture.p, var4) / Math.max(var10, 0.001953125F);
         float var13 = var11 + (var12 - var11) * dev.purxiy.features.bokeh.BokehMirrorCapture.d;
         float var14 = dev.purxiy.features.bokeh.BokehMirrorCapture.b * 0.5F;
         var10000 = Std140Builder.intoBuffer(u.clear())
            .putMat4f(dev.purxiy.features.bokeh.BokehMirrorCapture.r)
            .putVec4((float)var3, (float)var4, (float)I, (float)(dev.purxiy.features.bokeh.BokehMirrorCapture.k % 3600.0))
            .putVec4((float)x.P, (float)x.W, (float)s.P, (float)s.W);
         var10001 = dev.purxiy.features.bokeh.BokehMirrorCapture.O.x;
         var10002 = dev.purxiy.features.bokeh.BokehMirrorCapture.O.y;
         var16 = dev.purxiy.features.bokeh.BokehMirrorCapture.O.z;
         if (!var7) {
            var10000 = var10000.putVec4(dev.purxiy.features.bokeh.BokehMirrorCapture.O.x, dev.purxiy.features.bokeh.BokehMirrorCapture.O.y, dev.purxiy.features.bokeh.BokehMirrorCapture.O.z, var10);
            var10001 = var13;
            var10002 = var9;
            var16 = dev.purxiy.features.bokeh.BokehMirrorCapture.T;
            if (var0 < 0) {
               break label18;
            }

            var10000 = var10000.putVec4(var13, var9, dev.purxiy.features.bokeh.BokehMirrorCapture.T, dev.purxiy.features.bokeh.BokehMirrorCapture.D)
               .putVec4(0.5F, var14, 0.1F + var14 * 0.6F, dev.purxiy.features.bokeh.BokehHelper_W.tiltBlur(dev.purxiy.features.bokeh.BokehMirrorCapture.p, var4));
            var10001 = (float)dev.purxiy.features.bokeh.BokehMirrorCapture.Z;
            var10002 = (float)dev.purxiy.features.bokeh.BokehMirrorCapture.i;
            if (dev.purxiy.features.bokeh.BokehMirrorCapture.Z == dev.purxiy.features.bokeh.BokehMirrorCapture.i) {
               var16 = 0.0F;
               break label18;
            }

            var16 = dev.purxiy.features.bokeh.BokehMirrorCapture.E;
         }

         var16 = O(var16);
      }

      Std140Builder var15 = var10000.putVec4(var10001, var10002, var16, dev.purxiy.features.bokeh.BokehMirrorCapture.h)
         .putVec4(dev.purxiy.features.bokeh.BokehMirrorCapture.R, dev.purxiy.features.bokeh.BokehMirrorCapture.L, var8, (float)0);
      return var15.get();
   }

   private static float O(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static void y(GpuDevice var0, int var1, char var2, int var3, long var4) {
      long var6 = (long)var2 << 48 | var4 << 16 >>> 16;
      long var8 = var6 ^ 56292871656818L;
      long var10 = (var6 ^ 10276823742635L) >>> 32;
      int var12 = (int)((var6 ^ 10276823742635L) << 32 >>> 32);
      boolean var13 = false;
      if (c == null) {
         c = var0.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3x = var10 << 32 | (long)var12 << 32 >>> 32;
            return a(-705811950 + -((char)-20547), -705811950 + -((char)-9018), (int)var3x);
         }), a(18752, 8487306469262243395L ^ var6), i);
         u = MemoryUtil.memAlloc(a(26246, 2243505601791400324L ^ var6));
      }

      int var10000;
      label40: {
         int var10001;
         label39: {
            if (z != null) {
               var10000 = l;
               var10001 = 0;
               if (var4 > 1L) {
                  if (false) {
                     break label40;
                  }

                  var10001 = var1;
               }

               if (var4 < 1L) {
                  break label39;
               }

               if (l == var10001) {
                  var10000 = F;
                  var10001 = 0;
                  if (var4 > 1L) {
                     if (false) {
                        break label40;
                     }

                     var10001 = var3;
                  }

                  if (var2 < 0) {
                     break label39;
                  }

                  if (F == var10001) {
                     return;
                  }
               }
            }

            S(var8);
            I = dev.purxiy.features.bokeh.BokehHelper_W.gridFactor(var3);
            var10000 = var1 + I - 1;
            var10001 = I;
         }

         var10000 /= var10001;
      }

      int var14 = var10000;
      int var15 = (var3 + I - 1) / I;
      int var16 = (var14 + a(5877, 3830478219247151600L ^ var6)) / a(30163, 8112602597025909469L ^ var6);
      int var17 = (var15 + a(10474, 3013793476552251373L ^ var6)) / a(16013, 6434716159186813321L ^ var6);
      int var18 = (var14 + 1) / 2;
      int var19 = (var15 + 1) / 2;
      z = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9660, -394258560 + -((char)-245), (int)var6), var1, var3, false);
      x = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9629, -394258560 + -((char)-9906), (int)var6), var14, var15, true);
      M = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9648, 394258560 + (char)-9737, (int)var6), var18, var19, true);
      g = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9609, 394258560 + (char)-4005, (int)var6), var16, var17, true);
      a = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9658, 394258560 + (char)-9193, (int)var6), var16, var17, true);
      Z = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9698, 394258560 + (char)-8057, (int)var6), var14, var15, true);
      s = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9612, -394258560 + -((char)-21768), (int)var6), var18, var19, true);
      r = new BokehPipeline.Inner_c(var0, a(394258560 + (char)-9657, -394258560 + -((char)-20609), (int)var6), var14, var15, true);
      l = var1;
      F = var3;
   }

   private static void S(long var0) {
      BokehPipeline.Inner_c[] var10000 = new BokehPipeline.Inner_c[a(16013, 6434666898387211515L ^ var0)];
      var10000[0] = z;
      var10000[1] = x;
      var10000[2] = M;
      var10000[3] = g;
      var10000[4] = a;
      var10000[5] = Z;
      var10000[a(17808, 51681130862604258L ^ var0)] = s;
      var10000[a(10474, 3013776766118855327L ^ var0)] = r;
      BokehPipeline.Inner_c[] var3 = var10000;
      int var4 = var3.length;
      int var5 = 0;
      boolean var2 = false;

      while (true) {
         if (var5 < var4) {
            BokehPipeline.Inner_c var6 = var3[var5];
            boolean var7 = var2;
            if (var0 > 0L) {
               if (var2) {
                  break;
               }

               var7 = var2;
            }

            if (var0 >= 0L) {
               if (!var7) {
                  label33: {
                     BokehPipeline.Inner_c var8 = var6;
                     if (var0 >= 0L) {
                        if (var6 == null) {
                           break label33;
                        }

                        var8 = var6;
                     }

                     var8.close();
                  }

                  var5++;
               }

               var7 = var2;
            }

            if (!var7) {
               continue;
            }
         }

         if (var0 > 1L) {
            r = null;
            s = null;
            Z = null;
            a = null;
            g = null;
            M = null;
            x = null;
            z = null;
         }
         break;
      }
   }

   private static boolean e(long var0) {
      GpuQuery[] var3 = E;
      int var4 = var3.length;
      int var5 = 0;
      boolean var2 = false;

      int var10000;
      while (true) {
         if (var5 < var4) {
            GpuQuery var6 = var3[var5];
            if (!var2) {
               if (var6 != null) {
                  var10000 = ((var6.getValue().isEmpty()) ? 1 : 0);
                  if (var2) {
                     break;
                  }

                  if ((var10000) != 0) {
                     var10000 = 0;
                     break;
                  }
               }

               var5++;
            }

            if (!var2) {
               continue;
            }
         }

         byte var8 = 0;
         var4 = 0;

         while (true) {
            if (var4 < C.length) {
               if (var2) {
                  break;
               }

               GpuQuery var11 = E[var4];
               if (!var2) {
                  if (var11 != null) {
                     w[var4] = w[var4] + (double)var11.getValue().getAsLong() / 1000000.0;
                     var11.close();
                     E[var4] = null;
                     var8 = 1;
                  }

                  var4++;
               }

               if (!var2) {
                  continue;
               }
            }

            if (var2) {
               return var8 != 0;
            }

            if (var8 != 0) {
               var10000 = p + 1;
               if (var2) {
                  return var10000 != 0;
               }

               p = var10000;
               int var10001 = 21748;
               long var10002 = 3088911643565295319L ^ var0;
               if (var10000 == 240) {
                  StringBuilder var10 = new StringBuilder();
                  double var12 = 0.0;
                  int var7 = 0;

                  label55: {
                     while (var7 < C.length) {
                        var12 += w[var7];
                        if (var2) {
                           break label55;
                        }

                        StringBuilder var14 = var10.append(var7 == 0 ? "" : a(822464250 - 24366, 822464250 - (char)-22427, (int)var0)).append(C[var7]);
                        var10001 = (short)8086;
                        var10002 = 2742307505044016572L ^ var0;
                        StringBuilder var15 = var14.append(' ');
                        int var20 = 822464250 - 24347;
                        var15.append(String.format(Locale.ROOT, "%.3f", w[var7] / (double)p));
                        var7++;
                        if (var2) {
                           break;
                        }
                     }

                     Logger var16 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                     var10001 = 822464250 - 24356;
                     int var21 = 822464250 - 24471;
                     int var23 = (int)var0;
                     Object[] var22 = new Object[5];
                     var22[0] = String.format(Locale.ROOT, "%.3f", var12 / (double)p);
                     var22[1] = l;
                     var22[2] = F;
                     var22[3] = I;
                     var22[4] = var10;
                     var16.info("Purxiy bokeh: {} ms GPU per frame at {}x{} (grid 1/{}): {}", var22);
                     Arrays.fill(w, 0.0);
                  }

                  p = 0;
               }
            }
            break;
         }

         return true;
      }

      return var10000 != 0;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (X != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(X);
         }
      } catch (Exception var1036) {
         var2++;
      } finally {
         ;
      }

      try {
         if (b != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(b);
         }
      } catch (Exception var1034) {
         var2++;
      } finally {
         ;
      }

      try {
         if (G != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(G);
         }
      } catch (Exception var1032) {
         var2++;
      } finally {
         ;
      }

      try {
         if (n != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(n);
         }
      } catch (Exception var1030) {
         var2++;
      } finally {
         ;
      }

      try {
         if (t != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(t);
         }
      } catch (Exception var1028) {
         var2++;
      } finally {
         ;
      }

      try {
         if (o != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(o);
         }
      } catch (Exception var1026) {
         var2++;
      } finally {
         ;
      }

      try {
         if (D != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(D);
         }
      } catch (Exception var1024) {
         var2++;
      } finally {
         ;
      }

      try {
         if (v != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(v);
         }
      } catch (Exception var1022) {
         var2++;
      } finally {
         ;
      }

      try {
         if (K != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(K);
         }
      } catch (Exception var1020) {
         var2++;
      } finally {
         ;
      }

      try {
         if (V != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(V);
         }
      } catch (Exception var1018) {
         var2++;
      } finally {
         ;
      }

      try {
         if (A != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(A);
         }
      } catch (Exception var1016) {
         var2++;
      } finally {
         ;
      }

      for (int var3 = 0; var3 < E.length; var3++) {
         try {
            if (E[var3] != null) {
               E[var3].close();
            }
         } catch (Exception var1014) {
            var2++;
         } finally {
            E[var3] = null;
         }
      }

      try {
         if (c != null) {
            c.close();
         }
      } catch (Exception var1012) {
         var2++;
      } finally {
         c = null;
      }

      try {
         if (z != null) {
            z.close();
         }
      } catch (Exception var1010) {
         var2++;
      } finally {
         z = null;
      }

      try {
         if (x != null) {
            x.close();
         }
      } catch (Exception var1008) {
         var2++;
      } finally {
         x = null;
      }

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var1006) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (g != null) {
            g.close();
         }
      } catch (Exception var1004) {
         var2++;
      } finally {
         g = null;
      }

      try {
         if (a != null) {
            a.close();
         }
      } catch (Exception var1002) {
         var2++;
      } finally {
         a = null;
      }

      try {
         if (Z != null) {
            Z.close();
         }
      } catch (Exception var1000) {
         var2++;
      } finally {
         Z = null;
      }

      try {
         if (s != null) {
            s.close();
         }
      } catch (Exception var998) {
         var2++;
      } finally {
         s = null;
      }

      try {
         if (r != null) {
            r.close();
         }
      } catch (Exception var996) {
         var2++;
      } finally {
         r = null;
      }

      try {
         if (u != null) {
            MemoryUtil.memFree(u);
         }
      } catch (Exception var994) {
         var2++;
      } finally {
         u = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 43216485815106L;
      long var15 = var13 ^ 101378565464030L;
      String[] var11 = new String[74];
      int var9 = 0;
      String var8 = "JÉ¼Ì÷\u0085\"eø9\u0092>\n!ôÑkZq\u0098ûYä\u000bnÝP\u0082¶\u0011\\\u001fdH\r\u000fb0\u0081ó-_Þ®\u007f\u000bkz!\u008ah\u0006g{ë_\u000f\u0007\u0016\u0001e\u009e\u009fÏÙ¨\u001aÚXì@ð¸\u0088Be5µdI\u0005\u000b\u000f~n\u0091Y§¡ÉÛ\u0092ú\fÅþM*ÉYæö\u001bKäO\u0006Æxè<\u0082!\u0006íYò\u001cÏ\u001e\u0011\u0090ðçë\u009caXêS¡î)\u0082Hv2\u001c\n\u0094}gZ\u008cWZ,\u0013y\f\"\u0089¨B·2\u0080\u0012n^ÄV\t\u008a>èþÒ\u0098ÒñA\u001bòò\u00146\u0001\r±\u0007\u001d \tC×_\u0083åLÊ\u0001\u0098)±ÿÎ\u008dEÜ\t\fxSïËzL&ë\u0012\u0084ÕeOÌõQz\u001bõ\u0080\u0015ê©îP\u0015z\u0010Õ\u0087w\u0005ó\u0081\u0005u\u0004p\u0004\u0016ÎnÓ\u007f\u0010)¾è\"\u0000e{éËãýcè$<U\u0005\u0097O\u001fQÈ\u000b¯xm¾öS\u0006Sâ= \f«»\u0080\u0082pLØ\\ë\u001d\u0017Ï\u0010S\u0013§\u0097éÓF?l9\t?oKçÛ\u000bûnâôàß\u0096Æ=s&\u000f6®YîËÞ0ý\u000bh'>Â\u0002Ë\u0005%`l\u007f/\u0005Û§PÁj\u0005\u0093_\u009fSØ\u000fðVÓ?gÆ\u0097\u009dVmN¶\u0085\u0013ü\u0005&Ðï/\u009d\u000b\u00ad0@óhbÅ\u0088\u0089«Ò\tv\u007fwÖ!\u009d¬Q\u008e\fÌi\u0095\u0082ªs\u008f:\u008f[øö\u000b\u0097\u0089ð\u0002¢bÞq4\u0085\u0007\f2\u0014Þ3\u0080âªh]ø^\u007f\fû\u0096çc§èN)ÁÐÍz\u0006Æ:îy,³\u000b>tHÐ\u009d\u008f9ÌÈ2\u0098\u0004U\u0089ø{\u0004\r$£\u001b\u0011\u0013A¯Ýè\u009af\u0016h\u001c\u0089\u008fnÐèÆº\u0006àk*S´ö\u0005\u009b\u0091U\u00016\u0004iâ\u0090a\fp\u0016â±þL©ÝK§`i\u000b sñ\u009b^o\u00040U\u0097*:3\u009aþâ\u0084Ø*/M\u0010\\bò×Xà\u008f±¨\\\u0091ÿ\u008b5ìé\u001b\n9T\\É\u00adSÃ:Vv\u0081¬\u0013AV\u00919\u007fË=Ã~0\u0013£Q\u0016ØÄ\u0001\u0004BiJ²\u000fè\u0092\u0082i°._ãæ«\u009aFu\r=\n$~I:4fý\u0089\u001bï\rvÊ¥n%PàW\u000bgßùâ\u0005°½/îÈ\u0002\u0007 \u0012¦Q\u0019ß>Ú¼\u001e3\u001dâ»\u0012ÆUÓ;á\u0010Ñ\u0088÷äã½\u0007òD\u0080\f\u000fÖ©ûä\u0004Lîb\\\tè3£Uh\u0080\\1D\r×¯\u0001ðfµ»\u001e`N²ÜO\n®Q\u0018ß\u001eÚ¸\u001e³\u001d\r\u008aëÉÌb\u001dö\u0097Ö\u0007/\u0080\u0086\u000bBÂÐéA¹ð\u000e<\u0096û\u000bÚ\u0097½êhL\u0087´\u001f=b\u0004«¨'_\u0005@¸ýâß\u0005+ÝC\u0088ô\rbÃ·}°\u0004a(;\u0088Ù\u0004\"\u000b\u0087\u000fòÒâxÖ25í'\u0004\r·Jw\u0005ìJ¤\u0010¹\fã½p\u0018\u0016 \u0018P}\u0016¦_\r\b]j\u009cÜ\u000eß\u009cì\u001e#Ö}\u0004TT!Ô";
      int var10 = "JÉ¼Ì÷\u0085\"eø9\u0092>\n!ôÑkZq\u0098ûYä\u000bnÝP\u0082¶\u0011\\\u001fdH\r\u000fb0\u0081ó-_Þ®\u007f\u000bkz!\u008ah\u0006g{ë_\u000f\u0007\u0016\u0001e\u009e\u009fÏÙ¨\u001aÚXì@ð¸\u0088Be5µdI\u0005\u000b\u000f~n\u0091Y§¡ÉÛ\u0092ú\fÅþM*ÉYæö\u001bKäO\u0006Æxè<\u0082!\u0006íYò\u001cÏ\u001e\u0011\u0090ðçë\u009caXêS¡î)\u0082Hv2\u001c\n\u0094}gZ\u008cWZ,\u0013y\f\"\u0089¨B·2\u0080\u0012n^ÄV\t\u008a>èþÒ\u0098ÒñA\u001bòò\u00146\u0001\r±\u0007\u001d \tC×_\u0083åLÊ\u0001\u0098)±ÿÎ\u008dEÜ\t\fxSïËzL&ë\u0012\u0084ÕeOÌõQz\u001bõ\u0080\u0015ê©îP\u0015z\u0010Õ\u0087w\u0005ó\u0081\u0005u\u0004p\u0004\u0016ÎnÓ\u007f\u0010)¾è\"\u0000e{éËãýcè$<U\u0005\u0097O\u001fQÈ\u000b¯xm¾öS\u0006Sâ= \f«»\u0080\u0082pLØ\\ë\u001d\u0017Ï\u0010S\u0013§\u0097éÓF?l9\t?oKçÛ\u000bûnâôàß\u0096Æ=s&\u000f6®YîËÞ0ý\u000bh'>Â\u0002Ë\u0005%`l\u007f/\u0005Û§PÁj\u0005\u0093_\u009fSØ\u000fðVÓ?gÆ\u0097\u009dVmN¶\u0085\u0013ü\u0005&Ðï/\u009d\u000b\u00ad0@óhbÅ\u0088\u0089«Ò\tv\u007fwÖ!\u009d¬Q\u008e\fÌi\u0095\u0082ªs\u008f:\u008f[øö\u000b\u0097\u0089ð\u0002¢bÞq4\u0085\u0007\f2\u0014Þ3\u0080âªh]ø^\u007f\fû\u0096çc§èN)ÁÐÍz\u0006Æ:îy,³\u000b>tHÐ\u009d\u008f9ÌÈ2\u0098\u0004U\u0089ø{\u0004\r$£\u001b\u0011\u0013A¯Ýè\u009af\u0016h\u001c\u0089\u008fnÐèÆº\u0006àk*S´ö\u0005\u009b\u0091U\u00016\u0004iâ\u0090a\fp\u0016â±þL©ÝK§`i\u000b sñ\u009b^o\u00040U\u0097*:3\u009aþâ\u0084Ø*/M\u0010\\bò×Xà\u008f±¨\\\u0091ÿ\u008b5ìé\u001b\n9T\\É\u00adSÃ:Vv\u0081¬\u0013AV\u00919\u007fË=Ã~0\u0013£Q\u0016ØÄ\u0001\u0004BiJ²\u000fè\u0092\u0082i°._ãæ«\u009aFu\r=\n$~I:4fý\u0089\u001bï\rvÊ¥n%PàW\u000bgßùâ\u0005°½/îÈ\u0002\u0007 \u0012¦Q\u0019ß>Ú¼\u001e3\u001dâ»\u0012ÆUÓ;á\u0010Ñ\u0088÷äã½\u0007òD\u0080\f\u000fÖ©ûä\u0004Lîb\\\tè3£Uh\u0080\\1D\r×¯\u0001ðfµ»\u001e`N²ÜO\n®Q\u0018ß\u001eÚ¸\u001e³\u001d\r\u008aëÉÌb\u001dö\u0097Ö\u0007/\u0080\u0086\u000bBÂÐéA¹ð\u000e<\u0096û\u000bÚ\u0097½êhL\u0087´\u001f=b\u0004«¨'_\u0005@¸ýâß\u0005+ÝC\u0088ô\rbÃ·}°\u0004a(;\u0088Ù\u0004\"\u000b\u0087\u000fòÒâxÖ25í'\u0004\r·Jw\u0005ìJ¤\u0010¹\fã½p\u0018\u0016 \u0018P}\u0016¦_\r\b]j\u009cÜ\u000eß\u009cì\u001e#Ö}\u0004TT!Ô"
         .length();
      char var7 = '\f';
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var65;
            label65: {
               char[] var33 = var10000.toCharArray();
               int var10003 = var33.length;
               int var12 = 0;
               var65 = var33;
               int _vf_len_1 = var10003;
               char[] var104;
               int var10004;
               if (var10003 <= 1) {
                  var104 = var33;
                  var10004 = var12;
               } else {
                  var65 = var33;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var104 = var33;
                  var10004 = var12;
               }

               while (true) {
                  var104[var10004] = (char)(var104[var10004] ^ switch (var12 % 7) {
                     case 0 -> 13;
                     case 1 -> 40;
                     case 2 -> 17;
                     case 3 -> 23;
                     case 4 -> 44;
                     case 5 -> 104;
                     default -> 91;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var104 = var65;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var104 = var65;
                     var10004 = var12;
                  }
               }
            }

            String var111 = new String(var65).intern();
            switch (var10001) {
               case 0:
                  if (var9 < var11.length) {
                     var11[var9++] = var111;
                  }
                  if ((var19 += var7) >= var10) {
                     break label70;
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  } else {
                     var11[var9++] = var111;
                     if ((var19 += var7) < var10) {
                        var7 = var8.charAt(var19);
                        continue label70;
                     }

                     var8 = "Ü\u0096}ÊpH\u00844\u007f-n\u0012P\u0010Ç÷åßÇ¾\\\t\u000f9¯\u0096âÙÍ ";
                     var10 = "Ü\u0096}ÊpH\u00844\u007f-n\u0012P\u0010Ç÷åßÇ¾\\\t\u000f9¯\u0096âÙÍ ".length();
                     var7 = 11;
                     var19 = -1;
                  }
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }

                     d = var11;
                     e = new String[74];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "úV\b%\u0007\u000b7òhtk{ô\u0080Ë\u001a9ni\f\u001a\u0002]q\u000eX\u00ad1BÑu\u0007Ü\u001aÁ\u0006F©\u0085ÄÉg\u0005{(\u0089ª;\u0091\u009al¨Jð&fÍ\u008beª\u009bÙ\u0010\u0088";
                     int var3 = "úV\b%\u0007\u000b7òhtk{ô\u0080Ë\u001a9ni\f\u001a\u0002]q\u000eX\u00ad1BÑu\u0007Ü\u001aÁ\u0006F©\u0085ÄÉg\u0005{(\u0089ª;\u0091\u009al¨Jð&fÍ\u008beª\u009bÙ\u0010\u0088"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var40 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var40 = var1++;
                        long var71 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var112 = -1;

                        while (true) {
                           long var149 = var71 ^ var13;
                           switch (var112) {
                              case 0:
                                 var21[var40] = var149;
                                 if (var0 >= var3) {
                                    f = var4;
                                    h = new Integer[10];
                                    short var22 = 29641;
                                    m = 176;
                                    long var73 = 43216485815282L ^ var13;
                                    int var44 = -1;
                                    i = var73;
                                    var44 = 524935350 - (char)-32112;
                                    int var74 = -524935350 - -((char)-31767);
                                    int var114 = (int)var13;
                                    int var75 = 524935350 - (char)-32123;
                                    int var115 = -524935350 - -((char)-31556);
                                    int var150 = (int)var13;
                                    String[] var166 = new String[2];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "DepthSampler";
                                    X = p(var15, "bokeh_prep", "core/bokeh_prep", null, false, var166);
                                    var44 = 524935350 - (char)-32113;
                                    int var76 = 524935350 - (char)-32544;
                                    int var116 = (int)var13;
                                    int var77 = 524935350 - (char)-32120;
                                    int var117 = 524935350 - (char)-13603;
                                    int var151 = (int)var13;
                                    var166 = new String[2];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "DepthSampler";
                                    b = p(var15, "bokeh_prep_masked", "core/bokeh_prep", null, true, var166);
                                    var44 = 524935350 - (char)-32118;
                                    int var78 = -524935350 - -((char)-12914);
                                    int var118 = (int)var13;
                                    int var79 = 524935350 - (char)-32137;
                                    int var119 = -524935350 - -30535;
                                    int var152 = (int)var13;
                                    int var120 = 524935350 - (char)-32080;
                                    int var153 = 524935350 - (char)-18914;
                                    int var168 = (int)var13;
                                    var166 = new String[1];
                                    var166[0] = "PrepSampler";
                                    G = p(var15, "bokeh_half", "core/bokeh_tiles", "HALF", false, var166);
                                    var44 = 524935350 - (char)-32074;
                                    int var80 = 524935350 - (char)-32116;
                                    int var121 = (int)var13;
                                    int var81 = 524935350 - (char)-32101;
                                    int var122 = 524935350 - (char)-20379;
                                    int var154 = (int)var13;
                                    var166 = new String[1];
                                    var166[0] = "PrepSampler";
                                    n = p(var15, "bokeh_tiles", "core/bokeh_tiles", null, false, var166);
                                    var44 = 524935350 - (char)-32116;
                                    int var82 = 524935350 - (char)-32198;
                                    int var123 = (int)var13;
                                    int var83 = 524935350 - (char)-32101;
                                    int var124 = 524935350 - (char)-20379;
                                    int var155 = (int)var13;
                                    int var125 = 524935350 - (char)-32111;
                                    int var156 = -524935350 - -26622;
                                    int var171 = (int)var13;
                                    var166 = new String[1];
                                    var166[0] = "TileSampler";
                                    t = p(var15, "bokeh_dilate", "core/bokeh_tiles", "DILATE", false, var166);
                                    var44 = 524935350 - (char)-32119;
                                    int var84 = -524935350 - -((char)-8579);
                                    int var126 = (int)var13;
                                    int var85 = 524935350 - (char)-32079;
                                    int var127 = 524935350 - 32017;
                                    int var157 = (int)var13;
                                    var166 = new String[3];
                                    var166[0] = "PrepSampler";
                                    var166[1] = "HalfSampler";
                                    var166[2] = "TileSampler";
                                    o = p(var15, "bokeh_gather", "core/bokeh_gather", null, false, var166);
                                    var44 = 524935350 - (char)-32125;
                                    int var86 = -524935350 - -((char)-30605);
                                    int var128 = (int)var13;
                                    int var87 = 524935350 - (char)-32134;
                                    int var129 = 524935350 - (char)-30801;
                                    int var158 = (int)var13;
                                    var166 = new String[3];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "PrepSampler";
                                    var166[2] = "DepthSampler";
                                    D = p(var15, "bokeh_spots", "core/bokeh_spots", null, false, var166);
                                    var44 = 524935350 - (char)-32135;
                                    int var88 = -524935350 - -29012;
                                    int var130 = (int)var13;
                                    int var89 = 524935350 - (char)-32133;
                                    int var131 = -524935350 - -25585;
                                    int var159 = (int)var13;
                                    var166 = new String[3];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "PrepSampler";
                                    var166[2] = "DepthSampler";
                                    v = p(var15, "bokeh_spots_masked", "core/bokeh_spots", null, true, var166);
                                    var44 = 524935350 - (char)-32092;
                                    int var90 = -524935350 - -((char)-15077);
                                    int var132 = (int)var13;
                                    int var91 = 524935350 - (char)-32102;
                                    int var133 = 524935350 - (char)-22209;
                                    int var160 = (int)var13;
                                    var166 = new String[5];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "DepthSampler";
                                    var166[2] = "PrepSampler";
                                    var166[3] = "GatherSampler";
                                    var166[4] = "SpriteSampler";
                                    K = p(var15, "bokeh", "core/bokeh", null, false, var166);
                                    var44 = 524935350 - (char)-32130;
                                    int var92 = -524935350 - -((char)-30345);
                                    int var134 = (int)var13;
                                    int var93 = 524935350 - (char)-32097;
                                    int var135 = -524935350 - -((char)-31272);
                                    int var161 = (int)var13;
                                    var166 = new String[5];
                                    var166[0] = "SceneSampler";
                                    var166[1] = "DepthSampler";
                                    var166[2] = "PrepSampler";
                                    var166[3] = "GatherSampler";
                                    var166[4] = "SpriteSampler";
                                    V = p(var15, "bokeh_masked", "core/bokeh", null, true, var166);
                                    Builder var23 = RenderPipeline.builder(new Snippet[0]);
                                    var44 = 524935350 - (char)-32114;
                                    int var94 = 524935350 - (char)-32305;
                                    int var136 = (int)var13;
                                    Builder var24 = var23.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/bokeh_sprites"));
                                    var44 = 524935350 - (char)-32098;
                                    int var95 = 524935350 - 32592;
                                    int var137 = (int)var13;
                                    Builder var25 = var24.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh_sprites"));
                                    var44 = 524935350 - (char)-32174;
                                    int var96 = 524935350 - (char)-26056;
                                    int var138 = (int)var13;
                                    Builder var26 = var25.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh_sprites"));
                                    var44 = 524935350 - (char)-32091;
                                    int var97 = 524935350 - (char)-8474;
                                    int var139 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyBokeh", class_10789.field_60031);
                                    var44 = 524935350 - (char)-32090;
                                    int var98 = 524935350 - 24915;
                                    int var140 = (int)var13;
                                    Builder var28 = var27.withSampler("SpotSampler");
                                    var44 = 524935350 - (char)-32075;
                                    int var99 = -524935350 - -((char)-32137);
                                    int var141 = (int)var13;
                                    Builder var29 = var28.withSampler("SceneSampler");
                                    var44 = 524935350 - (char)-32082;
                                    int var100 = 524935350 - (char)-8526;
                                    int var142 = (int)var13;
                                    Builder var30 = var29.withSampler("PrepSampler");
                                    var44 = 524935350 - (char)-32181;
                                    int var101 = 524935350 - (char)-22373;
                                    int var143 = (int)var13;
                                    A = var30.withSampler("GatherSampler")
                                       .withBlend(BlendFunction.ADDITIVE)
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    String[] var31 = new String[4];
                                    int var144 = 524935350 - (char)-32085;
                                    int var162 = 524935350 - (char)-12665;
                                    int var178 = (int)var13;
                                    var31[0] = "grid";
                                    int var145 = 524935350 - (char)-32100;
                                    int var163 = -524935350 - -27398;
                                    int var179 = (int)var13;
                                    var31[1] = "blur";
                                    int var146 = 524935350 - (char)-32083;
                                    int var164 = -524935350 - -((char)-14826);
                                    int var180 = (int)var13;
                                    var31[2] = "lights";
                                    int var147 = 524935350 - (char)-32108;
                                    int var165 = 524935350 - (char)-20071;
                                    int var181 = (int)var13;
                                    var31[3] = "composite";
                                    C = var31;
                                    E = new GpuQuery[C.length];
                                    w = new double[C.length];
                                    break label44;
                                    
                                 }
                                 break;
                              default:
                                 var21[var40] = var149;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "e\u0083«\u001dWm\u0096%1\u0098¥\u008fQE|I";
                                 var3 = "e\u0083«\u001dWm\u0096%1\u0098¥\u008fQE|I".length();
                                 var0 = 0;
                           }

                           int var42 = var0;
                           var0 += 8;
                           var5 = var2.substring(var42, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var40 = var1++;
                           var71 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var112 = 0;
                        }
                     }
                  
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 19823) & 65535;
      if (e[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 83;
            case 1 -> 253;
            case 2 -> 178;
            case 3 -> 249;
            case 4 -> 28;
            case 5 -> 23;
            case 6 -> 8;
            case 7 -> 64;
            case 8 -> 203;
            case 9 -> 234;
            case 10 -> 220;
            case 11 -> 111;
            case 12 -> 41;
            case 13 -> 162;
            case 14 -> 93;
            case 15 -> 77;
            case 16 -> 16;
            case 17 -> 89;
            case 18 -> 50;
            case 19 -> 3;
            case 20 -> 90;
            case 21 -> 201;
            case 22 -> 128;
            case 23 -> 33;
            case 24 -> 240;
            case 25 -> 124;
            case 26 -> 116;
            case 27 -> 15;
            case 28 -> 87;
            case 29 -> 136;
            case 30 -> 106;
            case 31 -> 62;
            case 32 -> 79;
            case 33 -> 104;
            case 34 -> 40;
            case 35 -> 67;
            case 36 -> 140;
            case 37 -> 13;
            case 38 -> 202;
            case 39 -> 97;
            case 40 -> 108;
            case 41 -> 235;
            case 42 -> 210;
            case 43 -> 91;
            case 44 -> 76;
            case 45 -> 25;
            case 46 -> 183;
            case 47 -> 127;
            case 48 -> 204;
            case 49 -> 21;
            case 50 -> 73;
            case 51 -> 227;
            case 52 -> 47;
            case 53 -> 78;
            case 54 -> 142;
            case 55 -> 182;
            case 56 -> 176;
            case 57 -> 29;
            case 58 -> 211;
            case 59 -> 231;
            case 60 -> 103;
            case 61 -> 229;
            case 62 -> 134;
            case 63 -> 217;
            case 64 -> 195;
            case 65 -> 239;
            case 66 -> 199;
            case 67 -> 30;
            case 68 -> 55;
            case 69 -> 7;
            case 70 -> 145;
            case 71 -> 96;
            case 72 -> 20;
            case 73 -> 125;
            case 74 -> 190;
            case 75 -> 194;
            case 76 -> 58;
            case 77 -> 248;
            case 78 -> 75;
            case 79 -> 115;
            case 80 -> 154;
            case 81 -> 233;
            case 82 -> 159;
            case 83 -> 71;
            case 84 -> 221;
            case 85 -> 14;
            case 86 -> 101;
            case 87 -> 24;
            case 88 -> 46;
            case 89 -> 163;
            case 90 -> 150;
            case 91 -> 88;
            case 92 -> 180;
            case 93 -> 254;
            case 94 -> 60;
            case 95 -> 43;
            case 96 -> 226;
            case 97 -> 152;
            case 98 -> 168;
            case 99 -> 107;
            case 100 -> 174;
            case 101 -> 236;
            case 102 -> 173;
            case 103 -> 213;
            case 104 -> 56;
            case 105 -> 238;
            case 106 -> 171;
            case 107 -> 223;
            case 108 -> 49;
            case 109 -> 98;
            case 110 -> 132;
            case 111 -> 143;
            case 112 -> 81;
            case 113 -> 100;
            case 114 -> 164;
            case 115 -> 192;
            case 116 -> 94;
            case 117 -> 5;
            case 118 -> 82;
            case 119 -> 151;
            case 120 -> 38;
            case 121 -> 12;
            case 122 -> 207;
            case 123 -> 216;
            case 124 -> 53;
            case 125 -> 85;
            case 126 -> 147;
            case 127 -> 144;
            case 128 -> 109;
            case 129 -> 9;
            case 130 -> 209;
            case 131 -> 110;
            case 132 -> 131;
            case 133 -> 120;
            case 134 -> 169;
            case 135 -> 214;
            case 136 -> 184;
            case 137 -> 241;
            case 138 -> 170;
            case 139 -> 189;
            case 140 -> 51;
            case 141 -> 54;
            case 142 -> 63;
            case 143 -> 197;
            case 144 -> 95;
            case 145 -> 52;
            case 146 -> 99;
            case 147 -> 39;
            case 148 -> 208;
            case 149 -> 0;
            case 150 -> 135;
            case 151 -> 156;
            case 152 -> 117;
            case 153 -> 118;
            case 154 -> 198;
            case 155 -> 225;
            case 156 -> 19;
            case 157 -> 149;
            case 158 -> 57;
            case 159 -> 34;
            case 160 -> 61;
            case 161 -> 32;
            case 162 -> 245;
            case 163 -> 160;
            case 164 -> 31;
            case 165 -> 177;
            case 166 -> 191;
            case 167 -> 4;
            case 168 -> 215;
            case 169 -> 161;
            case 170 -> 212;
            case 171 -> 92;
            case 172 -> 137;
            case 173 -> 80;
            case 174 -> 167;
            case 175 -> 42;
            case 176 -> 187;
            case 177 -> 246;
            case 178 -> 26;
            case 179 -> 158;
            case 180 -> 18;
            case 181 -> 244;
            case 182 -> 230;
            case 183 -> 141;
            case 184 -> 22;
            case 185 -> 188;
            case 186 -> 251;
            case 187 -> 65;
            case 188 -> 6;
            case 189 -> 228;
            case 190 -> 200;
            case 191 -> 224;
            case 192 -> 243;
            case 193 -> 114;
            case 194 -> 68;
            case 195 -> 70;
            case 196 -> 66;
            case 197 -> 252;
            case 198 -> 27;
            case 199 -> 172;
            case 200 -> 148;
            case 201 -> 165;
            case 202 -> 139;
            case 203 -> 123;
            case 204 -> 122;
            case 205 -> 179;
            case 206 -> 11;
            case 207 -> 112;
            case 208 -> 181;
            case 209 -> 247;
            case 210 -> 121;
            case 211 -> 44;
            case 212 -> 126;
            case 213 -> 69;
            case 214 -> 1;
            case 215 -> 157;
            case 216 -> 138;
            case 217 -> 232;
            case 218 -> 119;
            case 219 -> 133;
            case 220 -> 84;
            case 221 -> 237;
            case 222 -> 206;
            case 223 -> 250;
            case 224 -> 218;
            case 225 -> 105;
            case 226 -> 130;
            case 227 -> 242;
            case 228 -> 153;
            case 229 -> 59;
            case 230 -> 222;
            case 231 -> 35;
            case 232 -> 255;
            case 233 -> 36;
            case 234 -> 74;
            case 235 -> 155;
            case 236 -> 17;
            case 237 -> 185;
            case 238 -> 2;
            case 239 -> 45;
            case 240 -> 72;
            case 241 -> 37;
            case 242 -> 129;
            case 243 -> 113;
            case 244 -> 205;
            case 245 -> 193;
            case 246 -> 175;
            case 247 -> 219;
            case 248 -> 48;
            case 249 -> 86;
            case 250 -> 10;
            case 251 -> 196;
            case 252 -> 102;
            case 253 -> 166;
            case 254 -> 186;
            default -> 146;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28852;
      if (h[var3] == null) {
         h[var3] = (int)(f[var3] ^ var1);
      }

      return h[var3];
   }

   private static final class Inner_c {
      final GpuTexture a;
      final GpuTextureView d;
      final int P;
      final int W;
      private static final String b;

      Inner_c(GpuDevice var1, String var2, int var3, int var4, boolean var5) {
         super();

         long var6 = 114989769376100L;
         long var8 = var6 ^ 81556640343397L;

         int var10 = 4 | (var5 ? 8 : 1);
         this.a = var1.createTexture(() -> b + var2, var10, TextureFormat.RGBA8, var3, var4, 1, 1);
         this.d = var1.createTextureView(this.a);
         this.P = var3;
         this.W = var4;
      }

      void close() {
         this.d.close();
         this.a.close();
      }
      static {
         _vf_static: {
         char[] var10001 = "D7\u0011#L:'v-\b>Mc".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               b = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 20;
               case 1 -> 66;
               case 2 -> 99;
               case 3 -> 91;
               case 4 -> 37;
               case 5 -> 67;
               default -> 7;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  b = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }
}
