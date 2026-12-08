package dev.purxiy.features.mist;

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
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class MistPipeline {
   private static final int v;
   private static final int V;
   private static final int i;
   private static final double h = 8192.0;
   private static final RenderPipeline p;
   private static final RenderPipeline U;
   private static final RenderPipeline Jc;
   private static final RenderPipeline e;
   private static final RenderPipeline a;
   private static final RenderPipeline P;
   private static final RenderPipeline[] t;
   @Nullable
   private static GpuBuffer W;
   @Nullable
   private static ByteBuffer F;
   @Nullable
   private static ByteBuffer g;
   @Nullable
   private static ByteBuffer O;
   @Nullable
   private static MistPipeline.Inner_w y;
   @Nullable
   private static MistPipeline.Inner_w w;
   @Nullable
   private static MistPipeline.Inner_w M;
   @Nullable
   private static MistPipeline.Inner_w L;
   @Nullable
   private static MistPipeline.Inner_w T;
   @Nullable
   private static MistPipeline.Inner_w o;
   private static final MistPipeline.Inner_w[] j;
   private static int n;
   @Nullable
   private static GpuTexture z;
   @Nullable
   private static GpuTextureView B;
   @Nullable
   private static ByteBuffer d;
   @Nullable
   private static GpuTexture H;
   @Nullable
   private static GpuTexture R;
   @Nullable
   private static GpuTexture m;
   @Nullable
   private static GpuTextureView x;
   @Nullable
   private static GpuTextureView Jh;
   @Nullable
   private static GpuTextureView A;
   private static int I;
   private static int b;
   private static int E;
   private static int D;
   private static int u;
   private static boolean K;
   private static final long f;
   private static final Matrix4f G;
   private static double J;
   private static double N;
   private static double q;
   private static long s;
   private static boolean l;
   private static int Jy;
   private static int X;
   static boolean r;
   private static final String[] Y;
   private static boolean Q;
   private static final GpuQuery[] Z;
   private static final double[] k;
   private static final int[] C;
   private static int S;
   private static boolean c;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private MistPipeline() {
   }

   private static RenderPipeline t(long var0, String var2, @Nullable String var3, @Nullable String var4, BlendFunction var5, String... var6) {
      Builder var10001 = RenderPipeline.builder(new Snippet[0]);
      var10001 = var10001.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var2));
      var10001 = var10001.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mist")).withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var3));
      Builder var7 = var10001.withUniform("PurxiyMist", class_10789.field_60031)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var0 > 1L) {
         if (var5 != null) {
            var7.withBlend(var5);
         } else {
            var7.withoutBlend();
         }
      }

      for (String var11 : var6) {
         var7.withSampler(var11);
         if (var0 <= 1L) {
            break;
         }
      }

      if (var4 != null) {
         var7.withShaderDefine(var4);
      }

      return var7.build();
   }

   private static RenderPipeline M(boolean var0, boolean var1, long var2, boolean var4) {
      boolean var5 = false;
      int var6 = (var0 ? 1 : 0) | (var1 ? 2 : 0) | (var4 ? 4 : 0);
      RenderPipeline var7 = t[var6];
      if (var7 == null) {
         Builder var10000 = RenderPipeline.builder(new Snippet[0]);
         String var10001 = var0 ? a(-554163960 - -10370, -554163960 - -20673, (int)var2) : "";
         String var10002 = var1 ? a(-554163960 - -10369, 554163960 + 2119, (int)var2) : "";
         String var9 = var4 ? a(-554163960 - -10409, -554163960 - -19726, (int)var2) : "";
         String var10 = var10002;
         String var11 = var10001;
         int var25 = -554163960 - -10481;
         int var41 = 554163960 + 7671;
         var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/mist" + var11 + var10 + var9));
         int var26 = -554163960 - -10472;
         int var42 = -554163960 - -16440;
         var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mist"));
         int var27 = -554163960 - -10368;
         int var43 = -554163960 - -2763;
         var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mist"));
         int var28 = -554163960 - -10484;
         int var44 = 554163960 - 3407;
         var10000 = var10000.withUniform("PurxiyMist", class_10789.field_60031);
         int var29 = -554163960 - -10374;
         int var45 = 554163960 - 4961;
         var10000 = var10000.withSampler("DepthSampler");
         int var30 = -554163960 - -10373;
         int var46 = -554163960 - -11194;
         var10000 = var10000.withSampler("MarchSampler");
         int var31 = -554163960 - -10420;
         int var47 = 554163960 - 23758;
         var10000 = var10000.withSampler("TerrainSampler");
         int var32 = -554163960 - -10398;
         int var48 = -554163960 + -8451;
         var10000 = var10000.withSampler("FieldSampler");
         int var33 = -554163960 - -10372;
         int var49 = -554163960 - -3892;
         Builder var8 = var10000.withSampler("NoiseSampler")
            .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379);
         if (var0) {
            int var34 = -554163960 - -10388;
            int var50 = 554163960 + 6525;
            var10000 = var8.withShaderDefine("MASKED");
            int var35 = -554163960 - -10392;
            int var51 = -554163960 - -1742;
            var10000.withSampler("HandMaskSampler");
         }

         boolean var21 = var1;
         if (true) {
            if (var1) {
               int var36 = -554163960 - -10422;
               int var52 = 554163960 + 3820;
               var10000 = var8.withShaderDefine("CREATURES");
               int var37 = -554163960 - -10375;
               int var53 = 554163960 - 22988;
               var10000 = var10000.withSampler("TerrainDepthSampler");
               int var38 = -554163960 - -10367;
               int var54 = -554163960 - -20553;
               var10000.withSampler("OpaqueDepthSampler");
            }

            var21 = var4;
         }

         if (var21) {
            int var39 = -554163960 - -10403;
            int var55 = -554163960 - -7926;
            var10000 = var8.withShaderDefine("LIGHTS");
            int var40 = -554163960 - -10486;
            int var56 = 554163960 + 3821;
            var10000.withSampler("LightSampler");
         }

         var7 = var8.build();
         t[var6] = var7;
      }

      return var7;
   }

   static void setTiming(boolean var0) {
      Q = var0;
      Arrays.fill(k, 0.0);
      Arrays.fill(C, 0);
      S = 0;
   }

   static void keepDepth(boolean var0) {
      long var1 = 88745069933391L;
      long var3 = var1 ^ 48371680595327L;
      class_276 var5 = class_310.method_1551().method_1522();
      GpuTexture var6 = var5.method_30278();
      if (var6 != null) {
         GpuDevice var7 = RenderSystem.getDevice();
         V(var7, var5.field_1482, var3, var5.field_1481);
         var7.createCommandEncoder().copyTextureToTexture(var6, var0 ? R : H, 0, 0, 0, 0, 0, var5.field_1482, var5.field_1481);
      }
   }

   static void draw(class_310 var0) {
      int var2 = 0;
      long var1 = 131747756213373L;
      long var3 = var1 ^ 83576542394677L;
      long var5 = var1 ^ 134754660413960L;
      long var7 = (var1 ^ 52944277924334L) >>> 8;
      int var9 = (int)((var1 ^ 52944277924334L) << 56 >>> 56);
      long var10 = var1 ^ 128011948990732L;
      long var12 = var1 ^ 92693098287280L;
      long var14 = (var1 ^ 66966651865463L) >>> 16;
      int var16 = (int)((var1 ^ 66966651865463L) << 48 >>> 48);
      long var17 = var1 ^ 72338178920591L;
      long var19 = var1 ^ 66488112491171L;
      long var21 = var1 ^ 24310580562099L;
      int var23 = (int)((var1 ^ 8909688010768L) >>> 56);
      long var24 = (var1 ^ 8909688010768L) << 8 >>> 8;
      class_276 var26 = var0.method_1522();
      GpuTextureView var27 = var26.method_71639();
      GpuTextureView var28 = var26.method_71640();
      if (var27 != null && var28 != null) {
         GpuDevice var29 = RenderSystem.getDevice();
         GpuTextureView var30 = dev.purxiy.features.mist.MistMirrorCapture.t ? MixinListener_Y1.handMask() : null;
         int var31 = var26.field_1482;
         int var32 = var26.field_1481;
         boolean var33 = dev.purxiy.features.mist.MistMirrorCapture.G > 0.001F
            && dev.purxiy.features.mist.MistMirrorCapture.U
            && dev.purxiy.features.mist.MistMirrorCapture.W
            && H != null
            && E == var31
            && D == var32;
         boolean var34 = dev.purxiy.features.mist.MistMirrorCapture.q > 0.001F && dev.purxiy.features.mist.MistMirrorCapture.O.any();
         RenderPipeline var35 = M(var30 != null, var33, var12, var34);
         RenderPipeline var36 = var34 ? P : Jc;

         for (RenderPipeline var40 : new RenderPipeline[]{p, U, var36, e, a, var35}) {
            if (!var29.precompilePipeline(var40).isValid()) {
               return;
            }
         }

         i(var29, var31, var3, var32);
         CommandEncoder var60 = var29.createCommandEncoder();
         c = Q && Q(var7, (byte)var9);
         int var61 = y(var17);
         class_12137 var62 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var63 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
         GpuQuery var41 = f(var60, 0, var5);
         boolean var42 = V(var19, var60);
         if (dev.purxiy.features.mist.MistMirrorCapture.O.takeChanged()) {
            ByteBuffer var43 = d.clear();
            dev.purxiy.features.mist.MistMirrorCapture.O.encode(var43);
            var43.clear();
            var60.writeToTexture(z, var43, class_1012.field_4998, 0, 0, 0, 0, 528, 264);
         }

         var60.writeToBuffer(W.slice(), j(var31, var32, var10, var33, var61));
         if (var42 || !K || --u <= 0) {
            u = 10;
            K = true;
            RenderPass var66 = Y(var21, var60, "blur", w, p);

            try {
               var66.bindTexture("TerrainSampler", y.K, var62);
               var66.draw(0, 3);
               dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
            } catch (Throwable var57) {
               if (var66 != null) {
                  try {
                     var66.close();
                  } catch (Throwable var53) {
                     var57.addSuppressed(var53);
                  }
               }

               throw var57;
            }

            if (var66 != null) {
               var66.close();
            }

            var66 = Y(var21, var60, "field", M, U);

            try {
               int var78 = 365554230 + 11998;
               var66.bindTexture("BlurSampler", w.K, var62);
               var78 = 365554230 + 11990;
               var66.bindTexture("TerrainSampler", y.K, var63);
               int var72 = 365554230 + 12016;
               var66.draw(0, 3);
               var78 = -365554230 + -9693;
               dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
            } catch (Throwable var56) {
               if (var66 != null) {
                  try {
                     var66.close();
                  } catch (Throwable var52) {
                     var56.addSuppressed(var52);
                  }
               }

               throw var56;
            }

            if (var66 != null) {
               var66.close();
            }
         }

         var41 = k((byte)var23, var60, var41, var24, 1);
         class_12137 var68 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         n ^= 1;
         MistPipeline.Inner_w var44 = j[n];
         int var112 = 365554230 + 11986;
         int var144 = 365554230 + 17037;
         int var169 = (int)var1;
         RenderPass var45 = Y(var21, var60, "march", var44, var36);

         try {
            int var81 = 365554230 + 12021;
            var112 = 365554230 + (char)-27254;
            var144 = (int)var1;
            var45.bindTexture("DepthSampler", var28, var62);
            var81 = 365554230 + 12048;
            var112 = 365554230 + 15996;
            var144 = (int)var1;
            var45.bindTexture("KeptDepthSampler", A, var62);
            var81 = 365554230 + 11982;
            var112 = -365554230 + -13749;
            var144 = (int)var1;
            var45.bindTexture("KeptSampler", j[n ^ 1].K, var62);
            var81 = 365554230 + 11990;
            var112 = -365554230 + -17200;
            var144 = (int)var1;
            var45.bindTexture("TerrainSampler", y.K, var63);
            var81 = 365554230 + 12003;
            var112 = -365554230 + -9967;
            var144 = (int)var1;
            var45.bindTexture("FieldSampler", M.K, var63);
            var81 = 365554230 + 11993;
            var112 = -365554230 + -20652;
            var144 = (int)var1;
            var45.bindTexture("NoiseSampler", L.K, var63);
            if (var34) {
               var81 = 365554230 + 12027;
               var112 = 365554230 + 28984;
               var144 = (int)var1;
               var45.bindTexture("LightSampler", B, var68);
            }

            var45.draw(0, 3);
            int var73 = 365554230 + 12016;
            var81 = -365554230 + -9693;
            var112 = (int)var1;
            dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
         } catch (Throwable var59) {
            if (var45 != null) {
               try {
                  var45.close();
               } catch (Throwable var51) {
                  var59.addSuppressed(var51);
               }
            }

            throw var59;
         }

         if (var45 != null) {
            var45.close();
         }

         var60.copyTextureToTexture(var26.method_30278(), m, 0, 0, 0, 0, 0, var31, var32);
         var112 = 365554230 + 12007;
         var144 = -365554230 + -5944;
         var169 = (int)var1;
         var45 = Y(var21, var60, "smooth x", T, e);

         try {
            int var89 = 365554230 + 12040;
            var112 = -365554230 + -31395;
            var144 = (int)var1;
            var45.bindTexture("DepthSampler", var28, var62);
            var89 = 365554230 + 12004;
            var112 = 365554230 + 27006;
            var144 = (int)var1;
            var45.bindTexture("MarchSampler", var44.K, var62);
            int var74 = 365554230 + 12016;
            var45.draw(0, 3);
            var89 = -365554230 + -9693;
            var112 = (int)var1;
            dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
         } catch (Throwable var55) {
            if (var45 != null) {
               try {
                  var45.close();
               } catch (Throwable var50) {
                  var55.addSuppressed(var50);
               }
            }

            throw var55;
         }

         if (var45 != null) {
            var45.close();
         }

         var112 = 365554230 + 11996;
         var144 = 365554230 + (char)-27560;
         var169 = (int)var1;
         var45 = Y(var21, var60, "smooth z", o, a);

         try {
            int var92 = 365554230 + 12040;
            var112 = -365554230 + -31395;
            var144 = (int)var1;
            var45.bindTexture("DepthSampler", var28, var62);
            var92 = 365554230 + 12039;
            var112 = 365554230 + 12860;
            var144 = (int)var1;
            var45.bindTexture("MarchSampler", T.K, var62);
            int var75 = 365554230 + 12016;
            var45.draw(0, 3);
            var92 = -365554230 + -9693;
            var112 = (int)var1;
            dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
         } catch (Throwable var54) {
            if (var45 != null) {
               try {
                  var45.close();
               } catch (Throwable var49) {
                  var54.addSuppressed(var49);
               }
            }

            throw var54;
         }

         if (var45 != null) {
            var45.close();
         }

         var41 = k((byte)var23, var60, var41, var24, 2);
         var45 = var60.createRenderPass(() -> {
            long var3x = var14 << 16 | (long)var2 << 48 >>> 48;
            return a(-155842230 + -((char)-1778), -155842230 + -((char)-21763), (int)var3x);
         }, var27, OptionalInt.empty());

         try {
            var45.setPipeline(var35);
            RenderSystem.bindDefaultUniforms(var45);
            int var95 = 365554230 + 12030;
            var112 = 365554230 + 13419;
            var144 = (int)var1;
            var45.setUniform("PurxiyMist", W);
            var95 = 365554230 + 12040;
            var112 = -365554230 + -31395;
            var144 = (int)var1;
            var45.bindTexture("DepthSampler", var28, var62);
            var95 = 365554230 + 12039;
            var112 = 365554230 + 12860;
            var144 = (int)var1;
            var45.bindTexture("MarchSampler", o.K, var62);
            var95 = 365554230 + 11990;
            var112 = -365554230 + -17200;
            var144 = (int)var1;
            var45.bindTexture("TerrainSampler", y.K, var63);
            var95 = 365554230 + 12000;
            var112 = 365554230 + 26239;
            var144 = (int)var1;
            var45.bindTexture("FieldSampler", M.K, var63);
            var95 = 365554230 + 12038;
            var112 = 365554230 + 30294;
            var144 = (int)var1;
            var45.bindTexture("NoiseSampler", L.K, var63);
            if (var33) {
               var95 = 365554230 + 12044;
               var112 = 365554230 + 29311;
               var144 = (int)var1;
               var45.bindTexture("TerrainDepthSampler", x, var62);
               var95 = 365554230 + 12031;
               var112 = -365554230 + -6260;
               var144 = (int)var1;
               var45.bindTexture("OpaqueDepthSampler", Jh, var62);
            }

            if (var34) {
               var95 = 365554230 + 12056;
               var112 = -365554230 + -22645;
               var144 = (int)var1;
               var45.bindTexture("LightSampler", B, var68);
            }

            if (var30 != null) {
               var95 = 365554230 + 12026;
               var112 = -365554230 + -21519;
               var144 = (int)var1;
               var45.bindTexture("HandMaskSampler", var30, var62);
            }

            var45.draw(0, 3);
            int var76 = 365554230 + 12016;
            var95 = -365554230 + -9693;
            var112 = (int)var1;
            dev.purxiy.features.mist.MistMirrorCapture.metric("drawn");
         } catch (Throwable var58) {
            if (var45 != null) {
               try {
                  var45.close();
               } catch (Throwable var48) {
                  var58.addSuppressed(var48);
               }
            }

            throw var58;
         }

         if (var45 != null) {
            var45.close();
         }

         k((byte)var23, var60, var41, var24, -1);
      }
   }
   private static boolean V(long var0, CommandEncoder var2) {
      dev.purxiy.features.mist.MistISO885912 var4 = dev.purxiy.features.mist.MistMirrorCapture.v;
      boolean var3 = false;
      dev.purxiy.features.mist.MistISO885912 var10000 = var4;
      if (!var3) {
         if (var4.allDirty()) {
            ByteBuffer var9 = O.clear();
            int var10 = 0;

            while (true) {
               int var10001 = 28416;
               long var10002 = 8094995193229581327L ^ var0;
               if (var10 < 512) {
                  short var15 = 28416;
                  long var10003 = 8094995193229581327L ^ var0;
                  var10001 = var10 * 512;
                  short var16 = 28416;
                  var10003 = 8094995193229581327L ^ var0;
                  var4.encodeRow(var10001, 512, var9);
                  if (var0 <= 1L) {
                     return var3;
                  }

                  if (var3) {
                     return true;
                  }

                  var10++;
                  if (!var3) {
                     continue;
                  }
               }

               do {
                  var9.clear();
                  short var26 = 28416;
                  long var30 = 8094995193229581327L ^ var0;
                  short var31 = 28416;
                  long var32 = 8094995193229581327L ^ var0;
                  var2.writeToTexture(y.n, var9, class_1012.field_4997, 0, 0, 0, 0, 512, 512);
                  if (var0 > 0L) {
                     var4.uploaded();
                     return true;
                  }

                  if (var0 <= 1L) {
                     return var3;
                  }

                  if (var3) {
                     return true;
                  }

                  var10++;
               } while (!var3);
            }
         }

         var10000 = var4;
      }

      int var5 = var10000.dirtyCount();
      int var6 = 0;

      label75: {
         while (true) {
            if (var6 < var5) {
               int var7 = var4.dirty(var6);
               if (var0 <= 1L) {
                  break label75;
               }

               ByteBuffer var8 = g.clear();
               var10000 = var4;
               if (var3) {
                  break;
               }

               var4.encode(var7, var8);
               var8.clear();
               int var10008 = 31325;
               long var10009 = 5967849905883056476L ^ var0;
               int var10007 = var7 % 32;
               var10008 = (short)2726;
               var10009 = 3979365244129999269L ^ var0;
               var10007 *= 16;
               short var23 = 1785;
               long var10010 = 3642147298108339682L ^ var0;
               var10008 = var7 / 32;
               short var24 = 4097;
               var10010 = 2873129984874767112L ^ var0;
               var10008 *= 16;
               short var25 = 4097;
               var10010 = 2873129984874767112L ^ var0;
               short var29 = 4097;
               long var10011 = 2873129984874767112L ^ var0;
               var2.writeToTexture(y.n, var8, class_1012.field_4997, 0, 0, var10007, var10008, 16, 16);
               var6++;
               if (!var3) {
                  continue;
               }
            }

            if (var0 <= 1L) {
               break label75;
            }

            var10000 = var4;
            break;
         }

         var10000.uploaded();
      }

      int var12 = var5;
      if (!var3) {
         var12 = var5 > 0 ? 1 : 0;
      }

      return var12 != 0;
   }

   private static RenderPass Y(long var0, CommandEncoder var2, String var3, MistPipeline.Inner_w var4, RenderPipeline var5) {
      long var6 = var0 ^ 18498737613930L;
      RenderPass var8 = var2.createRenderPass(() -> {
         int var10001x = 954320670 + 13996;
         int var10002x = 954320670 - 2897;
         int var10003x = (int)var6;
         return "Purxiy mist " + var3;
      }, var4.K, OptionalInt.empty());
      var8.setPipeline(var5);
      RenderSystem.bindDefaultUniforms(var8);
      var8.setUniform("PurxiyMist", W);
      return var8;
   }

   private static int y(long var0) {
      byte var2;
      long var3;
      int var10000;
      label54: {
         label57: {
            var3 = System.nanoTime();
            var2 = 0;
            var10000 = ((r) ? 1 : 0);
            byte var10001 = var2;
            if (var0 >= 1L) {
               if (var2 == 0) {
                  if (!r) {
                     break label57;
                  }

                  var10000 = ((l) ? 1 : 0);
               }

               var10001 = var2;
            }

            if (var0 > 0L) {
               if (var10001 == 0) {
                  if (var10000 == 0) {
                     break label57;
                  }

                  long var8;
                  var10000 = (var8 = var3 - s - b(11207, 4022322972960594104L ^ var0)) == 0L ? 0 : (var8 < 0L ? -1 : 1);
               }

               var10001 = var2;
            }

            if (var10001 != 0) {
               break label54;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label54;
            }
         }

         var10000 = 0;
      }

      int var5 = var10000;
      var10000 = var2;
      if (var0 >= 0L) {
         s = var3;
         if (var2 == 0) {
            var10000 = var5;
            if (var0 >= 0L) {
               if (var5 == 0) {
                  l = true;
                  return -1;
               }

               X++;
               var10000 = Jy + 1 & 3;
            }

            Jy = var10000;
         }

         var10000 = Jy;
      }

      return var10000;
   }

   static int keptFrames() {
      return X;
   }

   private static ByteBuffer j(int var0, int var1, long var2, boolean var4, int var5) {
      boolean var6;
      Std140Builder var19;
      float var23;
      float var27;
      float var31;
      label31: {
         short var10000 = 28416;
         long var10001 = 8095074268361856928L ^ var2;
         short var7 = 512;
         float var8 = (float)(dev.purxiy.features.mist.MistMirrorCapture.y - Math.floor(dev.purxiy.features.mist.MistMirrorCapture.y / (double)var7) * (double)var7);
         float var9 = (float)(dev.purxiy.features.mist.MistMirrorCapture.H - Math.floor(dev.purxiy.features.mist.MistMirrorCapture.H / (double)var7) * (double)var7);
         double var10 = dev.purxiy.features.mist.MistMirrorCapture.y + dev.purxiy.features.mist.MistMirrorCapture.l;
         var6 = false;
         double var12 = dev.purxiy.features.mist.MistMirrorCapture.H + dev.purxiy.features.mist.MistMirrorCapture.B;
         float var14 = (float)(var10 - Math.floor(var10 / 8192.0) * 8192.0);
         float var15 = (float)(var12 - Math.floor(var12 / 8192.0) * 8192.0);
         float var16 = Math.max(dev.purxiy.features.mist.MistMirrorCapture.s, 1.0F);
         var19 = Std140Builder.intoBuffer(F.clear()).putMat4f(dev.purxiy.features.mist.MistMirrorCapture.A);
         var23 = (float)var0;
         var27 = (float)var1;
         var31 = (float)((var0 + 1) / 2);
         if (var2 >= 1L) {
            var19 = var19.putVec4(var23, var27, var31, (float)((var1 + 1) / 2))
               .putVec4(var8, (float)dev.purxiy.features.mist.MistMirrorCapture.f, var9, (float)dev.purxiy.features.mist.MistMirrorCapture.v.base())
               .putVec4(var14, (float)dev.purxiy.features.mist.MistMirrorCapture.f, var15, (float)dev.purxiy.features.mist.MistMirrorCapture.L);
            var23 = dev.purxiy.features.mist.MistMirrorCapture.sigma();
            var27 = 1.0F;
            var31 = var16;
            if (var6) {
               break label31;
            }

            var19 = var19.putVec4(var23, 1.0F / var16, dev.purxiy.features.mist.MistMirrorCapture.b[2], 1.0F / (var16 * dev.purxiy.features.mist.MistMirrorCapture.b[3]));
            var23 = dev.purxiy.features.mist.MistMirrorCapture.clearRadius();
            var27 = dev.purxiy.features.mist.MistMirrorCapture.skyReach();
            var31 = dev.purxiy.features.mist.MistMirrorCapture.v.regionalGround();
         }

         var19 = var19.putVec4(var23, var27, var31, dev.purxiy.features.mist.MistMirrorCapture.h);
         var23 = dev.purxiy.features.mist.MistMirrorCapture.X;
         var27 = dev.purxiy.features.mist.MistMirrorCapture.D;
         var31 = dev.purxiy.features.mist.MistMirrorCapture.t ? 1.0F : 0.0F;
      }

      label25: {
         var19 = var19.putVec4(var23, var27, var31, (float)0);
         var23 = dev.purxiy.features.mist.MistMirrorCapture.Y[0];
         var27 = dev.purxiy.features.mist.MistMirrorCapture.Y[1];
         var31 = dev.purxiy.features.mist.MistMirrorCapture.Y[2];
         short var10005 = 14512;
         long var10006 = 361182100474347540L ^ var2;
         var19 = var19.putVec4(var23, var27, var31, dev.purxiy.features.mist.MistMirrorCapture.b[7] * dev.purxiy.features.mist.MistMirrorCapture.J);
         var23 = dev.purxiy.features.mist.MistMirrorCapture.a[0];
         float[] var29 = dev.purxiy.features.mist.MistMirrorCapture.a;
         byte var33 = 1;
         if (var2 >= 1L) {
            var19 = var19.putVec4(var23, dev.purxiy.features.mist.MistMirrorCapture.a[1], dev.purxiy.features.mist.MistMirrorCapture.a[2], dev.purxiy.features.mist.MistMirrorCapture.C)
               .putVec4(dev.purxiy.features.mist.MistMirrorCapture.i.x, dev.purxiy.features.mist.MistMirrorCapture.i.y, dev.purxiy.features.mist.MistMirrorCapture.i.z, dev.purxiy.features.mist.MistMirrorCapture.J);
            var23 = dev.purxiy.features.mist.MistMirrorCapture.K[0];
            var27 = dev.purxiy.features.mist.MistMirrorCapture.q;
            if (var6) {
               break label25;
            }

            var23 *= dev.purxiy.features.mist.MistMirrorCapture.q;
            var29 = dev.purxiy.features.mist.MistMirrorCapture.K;
            var33 = 1;
         }

         var19 = var19.putVec4(var23, var29[var33] * dev.purxiy.features.mist.MistMirrorCapture.q, dev.purxiy.features.mist.MistMirrorCapture.K[2] * dev.purxiy.features.mist.MistMirrorCapture.q, 0.0F)
            .putVec4((float)var5, 0.0F, 0.0F, 0.0F);
         var23 = dev.purxiy.features.mist.MistMirrorCapture.G;
         var27 = var4 ? 1.0F : 0.0F;
      }

      var31 = dev.purxiy.features.mist.MistMirrorCapture.b[5];
      short var35 = 9227;
      long var36 = 8579716097400822958L ^ var2;
      Std140Builder var17 = var19.putVec4(var23, var27, var31, dev.purxiy.features.mist.MistMirrorCapture.b[6])
         .putMat4f(G)
         .putVec4((float)(dev.purxiy.features.mist.MistMirrorCapture.y - J), (float)(dev.purxiy.features.mist.MistMirrorCapture.f - N), (float)(dev.purxiy.features.mist.MistMirrorCapture.H - q), 0.0F);
      G.set(dev.purxiy.features.mist.MistMirrorCapture.o);
      J = dev.purxiy.features.mist.MistMirrorCapture.y;
      N = dev.purxiy.features.mist.MistMirrorCapture.f;
      q = dev.purxiy.features.mist.MistMirrorCapture.H;
      return var17.get();
   }

   private static void i(GpuDevice var0, int var1, long var2, int var4) {
      long var5 = var2 ^ 50450002824308L;
      long var7 = var2 ^ 4630003678014L;
      long var9 = var2 ^ 15056535651309L;
      boolean var11 = false;
      if (W == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 980272530 - 10860;
            int var10001x = 980272530 + 6133;
            int var10002x = (int)var7;
            return "Purxiy mist";
         });
         short var10002 = 30488;
         long var10003 = 6288498266124310410L ^ var2;
         W = var0.createBuffer(var10001, 136, b(4144, 7439018481475160822L ^ var2));
         short var10000 = 9956;
         long var19 = 5463587377638540911L ^ var2;
         F = MemoryUtil.memAlloc(352);
         var10000 = 27385;
         long var20 = 5697964332235344481L ^ var2;
         g = MemoryUtil.memAlloc(1024);
         var10000 = 10876;
         long var21 = 4269470160271837928L ^ var2;
         O = MemoryUtil.memAlloc(1048576);
         int var26 = 1003865130 - (char)-7162;
         int var32 = 4161;
         long var42 = 8388419518472958160L ^ var2;
         int var43 = 28416;
         long var10006 = 8095012824771514265L ^ var2;
         y = new MistPipeline.Inner_w(var0, "terrain", 512, 512, false);
         int var27 = 1003865130 - (char)-7147;
         var32 = -1003734060 + -((char)-8974);
         var43 = (int)var2;
         int var34 = 28416;
         long var45 = 8095012824771514265L ^ var2;
         int var46 = 28416;
         var10006 = 8095012824771514265L ^ var2;
         w = new MistPipeline.Inner_w(var0, "blur", 512, 512, true);
         int var28 = 1003865130 - (char)-7153;
         var34 = -1003865130 - -((char)-14553);
         var46 = (int)var2;
         int var36 = 28416;
         long var48 = 8095012824771514265L ^ var2;
         int var49 = 28416;
         var10006 = 8095012824771514265L ^ var2;
         M = new MistPipeline.Inner_w(var0, "field", 512, 512, true);
         int var29 = 1003865130 - (char)-7143;
         var36 = 1003865130 - (char)-14547;
         var49 = (int)var2;
         short var38 = 21800;
         long var51 = 8845367039209043364L ^ var2;
         short var52 = 24215;
         var10006 = 5012065290602151437L ^ var2;
         L = new MistPipeline.Inner_w(var0, "noise", 256, 256, false);
         var10001 = () -> {
            int var10000x = -1532863650 + -((char)-2146);
            int var10001x = -1532994720 - -((char)-15607);
            int var10002x = (int)var9;
            return "Purxiy mist lights";
         };
         var38 = 18004;
         long var53 = 4084528674201396955L ^ var2;
         var52 = 22419;
         var10006 = 7166143810953410317L ^ var2;
         z = var0.createTexture(var10001, 5, TextureFormat.RED8, 528, 264, 1, 1);
         var10000 = 15957;
         B = var0.createTextureView(z);
         long var23 = 6181866918887825094L ^ var2;
         d = MemoryUtil.memAlloc(139392);
         CommandEncoder var17 = var0.createCommandEncoder();
         GpuTexture var24 = L.n;
         ByteBuffer var25 = noiseTexels();
         short var10008 = 24215;
         long var10009 = 5012065290602151437L ^ var2;
         short var66 = 24215;
         long var10010 = 5012065290602151437L ^ var2;
         var17.writeToTexture(var24, var25, class_1012.field_4997, 0, 0, 0, 0, 256, 256);
         dev.purxiy.features.mist.MistMirrorCapture.v.forget();
         dev.purxiy.features.mist.MistMirrorCapture.O.forget();
         K = false;
      }

      int var12 = (var1 + 1) / 2;
      int var13 = (var4 + 1) / 2;
      if (o == null || I != var1 || b != var4) {
         MistPipeline.Inner_w var18 = o;
         if (true) {
            if (o != null) {
               j[0].close();
               j[1].close();
               T.close();
               o.close();
               A.close();
               m.close();
            }

            int var55 = 1003865130 - (char)-7168;
            int var63 = -1003734060 + -((char)-16194);
            j[0] = new MistPipeline.Inner_w(var0, "march", var12, var13, true);
            var55 = 1003865130 - (char)-7176;
            var63 = 1003865130 - (char)-3165;
            j[1] = new MistPipeline.Inner_w(var0, "last march", var12, var13, true);
            int var30 = 1003865130 - (char)-7167;
            int var40 = -1003865130 - -((char)-15195);
            var55 = (int)var2;
            T = new MistPipeline.Inner_w(var0, "smoothed", var12, var13, true);
            var30 = 1003865130 - (char)-7182;
            var40 = 1003734060 + (char)-11320;
            var55 = (int)var2;
            var18 = new MistPipeline.Inner_w(var0, "soft", var12, var13, true);
         }

         o = var18;
         m = var0.createTexture(() -> {
            int var10000x = 1974176340 + 8620;
            int var10001x = -1974176340 + -2578;
            int var10002x = (int)var5;
            return "Purxiy mist kept depth";
         }, 5, TextureFormat.DEPTH32, var1, var4, 1, 1);
         A = var0.createTextureView(m);
         I = var1;
         b = var4;
         l = false;
      }
   }

   private static void V(GpuDevice var0, int var1, long var2, int var4) {
      int var2x = 0;
      int var5;
      int var6;
      int var7;
      long var8;
      long var10001 = var2 ^ 41765669196679L;
      var5 = (int)((var2 ^ 41765669196679L) >>> 32);
      var6 = (int)((var2 ^ 41765669196679L) << 32 >>> 48);
      var7 = (int)(var10001 << 48 >>> 48);
      var8 = var2 ^ 13552465146523L;
      boolean var10 = false;
      label25:
      if (H != null) {
         int var10000 = E;
         int var11 = 0;
         if (var2 >= 0L) {
            if (true) {
               if (E != var1) {
                  break label25;
               }

               var10000 = D;
            }

            var11 = var4;
         }

         if (var10000 == var11) {
            return;
         }
      }

      if (H != null) {
         x.close();
         H.close();
         Jh.close();
         R.close();
      }

      H = var0.createTexture(() -> {
         int var10000x = 1755944790 + 14999;
         int var10001x = 1755944790 + 21422;
         return "Purxiy mist terrain depth";
      }, 5, TextureFormat.DEPTH32, var1, var4, 1, 1);
      x = var0.createTextureView(H);
      R = var0.createTexture(() -> {
         long var3 = (long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var2x << 48 >>> 48;
         return a(1452779880 - 14459, -1452779880 - -29428, (int)var3);
      }, 5, TextureFormat.DEPTH32, var1, var4, 1, 1);
      Jh = var0.createTextureView(R);
      E = var1;
      D = var4;
   }

   static ByteBuffer noiseTexels() {
      Random var0 = new Random(1835627380L);
      byte[] var1 = new byte[65536];
      byte[] var2 = new byte[65536];
      var0.nextBytes(var1);
      var0.nextBytes(var2);
      ByteBuffer var3 = MemoryUtil.memAlloc(262144);

      for (int var4 = 0; var4 < 256; var4++) {
         for (int var5 = 0; var5 < 256; var5++) {
            int var6 = var4 * 256 + var5;
            int var7 = (var4 + 17 & 0xFF) * 256 + (var5 + 37 & 0xFF);
            var3.put(var1[var6]).put(var1[var7]).put(var2[var6]).put(var2[var7]);
         }
      }

      var3.clear();
      return var3;
   }

   @Nullable
   private static GpuQuery f(CommandEncoder var0, int var1, long var2) {
      if (!c) {
         return null;
      } else {
         GpuQuery var4 = var0.timerQueryBegin();
         Z[var1] = var4;
         return var4;
      }
   }

   @Nullable
   private static GpuQuery k(byte var0, @Nullable CommandEncoder var1, GpuQuery var2, long var3, int var5) {
      long var6 = (long)var0 << 56 | var3 << 8 >>> 8;
      long var8 = var6 ^ 125986178042392L;
      if (var2 != null) {
         var1.timerQueryEnd(var2);
      }

      return var5 < 0 ? null : f(var1, var5, var8);
   }

   private static boolean Q(long var0, byte var2) {
      double[] var23 = null;
      String var25 = null;
      long var3 = var0 << 8 | (long)var2 << 56 >>> 56;
      GpuQuery[] var6 = Z;
      byte var5 = 0;
      int var7 = var6.length;
      int var8 = 0;

      while (var8 < var7) {
         GpuQuery var9 = var6[var8];
         byte var10000 = var5;
         if (var2 <= 0) {
            if (var5 == 0) {
               label141: {
                  GpuQuery var18 = var9;
                  if (var2 < 0) {
                     if (var9 == null) {
                        break label141;
                     }

                     var18 = var9;
                  }

                  boolean var19 = var18.getValue().isEmpty();
                  if (var5 != 0) {
                     return var19;
                  }

                  if (var19) {
                     return false;
                  }
               }

               var8++;
            }

            var10000 = var5;
         }

         if (var10000 != 0) {
            break;
         }
      }

      byte var13 = 0;
      var7 = 0;

      while (true) {
         if (var7 < Y.length) {
            GpuQuery var16 = Z[var7];
            byte var20 = var5;
            if (var0 > 0L) {
               if (var5 != 0) {
                  break;
               }

               var20 = var5;
            }

            if (var2 < 0) {
               if (var20 == 0) {
                  label99: {
                     GpuQuery var21 = var16;
                     if (var0 > 1L) {
                        if (var16 == null) {
                           break label99;
                        }

                        k[var7] = k[var7] + (double)var16.getValue().getAsLong() / 1000000.0;
                        C[var7]++;
                        var21 = var16;
                     }

                     var21.close();
                     Z[var7] = null;
                     var13 = 1;
                  }

                  var7++;
               }

               var20 = var5;
            }

            if (var20 == 0) {
               continue;
            }
         }

         if (var2 < 0) {
            if (var5 != 0) {
               return var13 != 0;
            }

            if (var13 != 0) {
               int var22 = S;
               if (var2 < 0) {
                  var22 = S + 1;
                  if (var5 != 0) {
                     return var22 != 0;
                  }

                  S = var22;
               }

               if (var22 == a(6562, 5542560171903953391L ^ var3)) {
                  StringBuilder var15 = new StringBuilder();
                  double var17 = 0.0;
                  int var10 = 0;

                  label80: {
                     while (true) {
                        if (var10 < Y.length) {
                           var23 = k;
                           int var10001 = var5;
                           if (var0 > 1L) {
                              if (var5 != 0) {
                                 break;
                              }

                              var10001 = var10;
                           }

                           double var11;
                           label74: {
                              var11 = k[var10001] / (double)Math.max(C[var10], 1);
                              var17 += var11;
                              var10001 = var10;
                              if (var0 >= 1L) {
                                 if (var10 == 0) {
                                    var25 = "";
                                    break label74;
                                 }

                                 var10001 = 422307540 - (char)-2568;
                              }

                              var25 = a(var10001, 422176470 + (char)-5214, (int)var3);
                           }

                           var15.append(var25)
                              .append(Y[var10])
                              .append((char)a(1785, 3642160806123419311L ^ var3))
                              .append(String.format(Locale.ROOT, a(422307540 - (char)-2580, 422176470 + (char)-19064, (int)var3), var11));
                           var10++;
                           if (var5 == 0) {
                              continue;
                           }
                        }

                        dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                           .info(
                              a(422307540 - (char)-2551, 422176470 + (char)-13637, (int)var3),
                              new Object[]{String.format(Locale.ROOT, a(422307540 - (char)-2555, 422176470 + (char)-19962, (int)var3), var17), I, b, var15}
                           );
                        if (var0 <= 1L) {
                           break label80;
                        }

                        var23 = k;
                        break;
                     }

                     Arrays.fill(var23, 0.0);
                     Arrays.fill(C, 0);
                  }

                  S = 0;
               }
            }
         }
         break;
      }

      return true;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (p != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(p);
         }
      } catch (Exception var1654) {
         var2++;
      } finally {
         ;
      }

      try {
         if (U != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(U);
         }
      } catch (Exception var1652) {
         var2++;
      } finally {
         ;
      }

      try {
         if (Jc != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Jc);
         }
      } catch (Exception var1650) {
         var2++;
      } finally {
         ;
      }

      try {
         if (e != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(e);
         }
      } catch (Exception var1648) {
         var2++;
      } finally {
         ;
      }

      try {
         if (a != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(a);
         }
      } catch (Exception var1646) {
         var2++;
      } finally {
         ;
      }

      try {
         if (P != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(P);
         }
      } catch (Exception var1644) {
         var2++;
      } finally {
         ;
      }

      for (int var3 = 0; var3 < t.length; var3++) {
         try {
            if (t[var3] != null) {
               dev.purxiy.loader.fabric.bridge.MixinPipeline.release(t[var3]);
            }
         } catch (Exception var1642) {
            var2++;
         } finally {
            t[var3] = null;
         }
      }

      try {
         if (B != null) {
            B.close();
         }
      } catch (Exception var1640) {
         var2++;
      } finally {
         B = null;
      }

      try {
         if (x != null) {
            x.close();
         }
      } catch (Exception var1638) {
         var2++;
      } finally {
         x = null;
      }

      try {
         if (Jh != null) {
            Jh.close();
         }
      } catch (Exception var1636) {
         var2++;
      } finally {
         Jh = null;
      }

      try {
         if (A != null) {
            A.close();
         }
      } catch (Exception var1634) {
         var2++;
      } finally {
         A = null;
      }

      for (int var1656 = 0; var1656 < Z.length; var1656++) {
         try {
            if (Z[var1656] != null) {
               Z[var1656].close();
            }
         } catch (Exception var1632) {
            var2++;
         } finally {
            Z[var1656] = null;
         }
      }

      try {
         if (W != null) {
            W.close();
         }
      } catch (Exception var1630) {
         var2++;
      } finally {
         W = null;
      }

      try {
         if (y != null) {
            y.close();
         }
      } catch (Exception var1628) {
         var2++;
      } finally {
         y = null;
      }

      try {
         if (w != null) {
            w.close();
         }
      } catch (Exception var1626) {
         var2++;
      } finally {
         w = null;
      }

      try {
         if (M != null) {
            M.close();
         }
      } catch (Exception var1624) {
         var2++;
      } finally {
         M = null;
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var1622) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (T != null) {
            T.close();
         }
      } catch (Exception var1620) {
         var2++;
      } finally {
         T = null;
      }

      try {
         if (o != null) {
            o.close();
         }
      } catch (Exception var1618) {
         var2++;
      } finally {
         o = null;
      }

      for (int var1657 = 0; var1657 < j.length; var1657++) {
         try {
            if (j[var1657] != null) {
               j[var1657].close();
            }
         } catch (Exception var1616) {
            var2++;
         } finally {
            j[var1657] = null;
         }
      }

      try {
         if (z != null) {
            z.close();
         }
      } catch (Exception var1614) {
         var2++;
      } finally {
         z = null;
      }

      try {
         if (H != null) {
            H.close();
         }
      } catch (Exception var1612) {
         var2++;
      } finally {
         H = null;
      }

      try {
         if (R != null) {
            R.close();
         }
      } catch (Exception var1610) {
         var2++;
      } finally {
         R = null;
      }

      try {
         if (m != null) {
            m.close();
         }
      } catch (Exception var1608) {
         var2++;
      } finally {
         m = null;
      }

      try {
         if (F != null) {
            MemoryUtil.memFree(F);
         }
      } catch (Exception var1606) {
         var2++;
      } finally {
         F = null;
      }

      try {
         if (g != null) {
            MemoryUtil.memFree(g);
         }
      } catch (Exception var1604) {
         var2++;
      } finally {
         g = null;
      }

      try {
         if (O != null) {
            MemoryUtil.memFree(O);
         }
      } catch (Exception var1602) {
         var2++;
      } finally {
         O = null;
      }

      try {
         if (d != null) {
            MemoryUtil.memFree(d);
         }
      } catch (Exception var1600) {
         var2++;
      } finally {
         d = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var19 = 8609424028891L;
      long var21 = var19 ^ 34377918949573L;
      String[] var17 = new String[79];
      int var15 = 0;
      String var14 = "=\u001aõ\u0099p\u001f\u000bTÊé\u009bJÇÈR%\fP\nS¨\t×VSXiU©\u0005¨\u0088wÍ\u008f\fâ£bwX\u009eä6ÑºÓñ\tc@Ò£Öv\u0011Å\u0019\u0004µÅ\u001d¼\u000eõ\u0015Âë0\u0016bdþ\b\u0010\u0098'Ç\u000bº\u000f4#ñÂ¡²×\u0002L\u0005\u0007êÿ\u0087g\u0007\u0096\u0084ßäâ]\r\u000bm\f\u0002àý\u007f¬cI§H\nüQÝá³\u0095t±Ð²\u0004?J\u00856\t¾\u001f´!á\u0082£º\u0097\u000b0X\u0084D\u0088-\u0002)\u009cîò\u0006¾\u0081\u0085ê~q\fû\u009b9¯F\u0097\u008b\u0017<\u009enu\f°\u0099-é=±iÓ`\u0006åf\u0012\f\u007fy¾OçÊvd\u00adN½a½\u001bëL\u0099\u0005¸^u\u0017Ï\u000fc\u0087Áå\u001e&'Æ¤Jñ©²\\³\bÒyørÜ\u009a\u0006ÿ\b\u009f}Qòé\u008aåá\fj¿µ¦Öäù\u0016\u0002¡\u0082<\bÙü\u0099Âð\u008c\u0083?\u0007\u0003_8¢o?\u0089\u000fè»â¬\u0087\" Ó:Íá±®j÷\tPGi*ZñÊ\u0094e\f\u008e×ê Å\u0088vô\u0083â\u0099ú\u000b¯\u0014wÍö\u001cÍ\u000fe*Í\u000båd\u0013íßÞèWÁ!Y\f\r¬ÍÚ\u009aÌ\u0010|Oó\u0000Ø\u000e\u009fÓ^oíwYìk\u000f\u0015\u0012\u0087I\u00109¶¥\u0099»\u0092\u008c^÷²\b7\u0002\rêB\t»Í©j\u0012Ó\u008aê\u00ad\u000f«\u009fØæ=FCÊ(Ë`\u0099\u0080Zõ\u0005õr¡\u0094¬\u000bq\u0000ÖQº\u001atÉ³Z´\u00069Ã@¨AM\u0006Ø\f\u0094ä\u0007â\u000eK7Äó¾ä3\u009e&A¼Û²p\u0004ny¯P\u0004\u0099\\¸ê\u0018]#S5\n\u0096bXqhì\u00056³\u0094\tzé\u0081®6ü\u000bY\u00053<?>ñ-ÏB\u0001\u0019@\u0013+èX~ÉÝÝúS\u001b\u0005Æu¼\u009dÜ¹Ä\u0084¡G)\u000f\u009e`\tÙ·,*tÌ\u0010\u00056É\u0085O9\u0005~éÕ>®\u0019¬Ãm)Í\u0015\u009a(nf\u000fÄQ\u009e\u0013\u0018ï¤ëÎý)WH\u000e\u0007èy\u0018n\u0010\u008b'\n\nµW.\u0082F/ñ+¡\t\u0019t\u008e\u009b÷é\u001a?\u0003\u0013µVÊ\u00831\u001bBÒþ6\u0090å\u0085ÿU²Ö¿|\f'\t\u0088n2Z\u0005®í©T\u0093\fQ lÈì{Þ\u008a\u0096-;\u0003\f\u0019\t\u001d\"·4\u0019cn\u0010$¤\u0011be/n\u0092dÀ\u008fFuj\u0092®\u0093HýÏ\u0002\u0012\u0088\f(\u0003w¾$ßX\u001eF¿!Q\u000f\u0096|-T~=\u001f0Ý±\u001d>1\u009b\u0004\u0012w\u001dù^2Ï\u009eä\u001fñ\u0007¢ÚG×41ç\u000eU\u009a\u0007FÆR<HÇ\u009b\u0092\u009e7\u0007\u0012KD~uÂª\u0080HÜd\u007f\u0010Õ\u00116þ\r¾\nSò\u0092\u000f2Ñ\b´æv\u000b¾¥/å\u0085\u008c\u0093\u001bO\u0000+\u000edíðôvõª\u0018ç\u00873iCù\rÌ\u008dGbÏÒ1ÊÚ-\n#O\u0004¢°ßw\u000eûîÒÈ|\u0083kr-ÜÏv\u009c\u001a\fnz¿\u0091=:{¢\"(\u00ad£\t\tÎ\u0093Ùè\b±Ùg\n\u0091WÊ»9GifÊ,\u0005jF\u0014q\u0094\u0013È«e<Äìü,)éj\u001eÚ\u0080¾]«BÓ\u0016B\u0099°bv|í\u0005\u0080ÃÒpõ\byÌ¡õ@\u0018ò¤\t\u0086 }\u0011\u0089¸Õ\u0015ú\u001bò¥t<6øÎ\bÁ!rH\f§IÉu¯\u001d\u00803\u0003\u008føc¸µ";
      int var16 = "=\u001aõ\u0099p\u001f\u000bTÊé\u009bJÇÈR%\fP\nS¨\t×VSXiU©\u0005¨\u0088wÍ\u008f\fâ£bwX\u009eä6ÑºÓñ\tc@Ò£Öv\u0011Å\u0019\u0004µÅ\u001d¼\u000eõ\u0015Âë0\u0016bdþ\b\u0010\u0098'Ç\u000bº\u000f4#ñÂ¡²×\u0002L\u0005\u0007êÿ\u0087g\u0007\u0096\u0084ßäâ]\r\u000bm\f\u0002àý\u007f¬cI§H\nüQÝá³\u0095t±Ð²\u0004?J\u00856\t¾\u001f´!á\u0082£º\u0097\u000b0X\u0084D\u0088-\u0002)\u009cîò\u0006¾\u0081\u0085ê~q\fû\u009b9¯F\u0097\u008b\u0017<\u009enu\f°\u0099-é=±iÓ`\u0006åf\u0012\f\u007fy¾OçÊvd\u00adN½a½\u001bëL\u0099\u0005¸^u\u0017Ï\u000fc\u0087Áå\u001e&'Æ¤Jñ©²\\³\bÒyørÜ\u009a\u0006ÿ\b\u009f}Qòé\u008aåá\fj¿µ¦Öäù\u0016\u0002¡\u0082<\bÙü\u0099Âð\u008c\u0083?\u0007\u0003_8¢o?\u0089\u000fè»â¬\u0087\" Ó:Íá±®j÷\tPGi*ZñÊ\u0094e\f\u008e×ê Å\u0088vô\u0083â\u0099ú\u000b¯\u0014wÍö\u001cÍ\u000fe*Í\u000båd\u0013íßÞèWÁ!Y\f\r¬ÍÚ\u009aÌ\u0010|Oó\u0000Ø\u000e\u009fÓ^oíwYìk\u000f\u0015\u0012\u0087I\u00109¶¥\u0099»\u0092\u008c^÷²\b7\u0002\rêB\t»Í©j\u0012Ó\u008aê\u00ad\u000f«\u009fØæ=FCÊ(Ë`\u0099\u0080Zõ\u0005õr¡\u0094¬\u000bq\u0000ÖQº\u001atÉ³Z´\u00069Ã@¨AM\u0006Ø\f\u0094ä\u0007â\u000eK7Äó¾ä3\u009e&A¼Û²p\u0004ny¯P\u0004\u0099\\¸ê\u0018]#S5\n\u0096bXqhì\u00056³\u0094\tzé\u0081®6ü\u000bY\u00053<?>ñ-ÏB\u0001\u0019@\u0013+èX~ÉÝÝúS\u001b\u0005Æu¼\u009dÜ¹Ä\u0084¡G)\u000f\u009e`\tÙ·,*tÌ\u0010\u00056É\u0085O9\u0005~éÕ>®\u0019¬Ãm)Í\u0015\u009a(nf\u000fÄQ\u009e\u0013\u0018ï¤ëÎý)WH\u000e\u0007èy\u0018n\u0010\u008b'\n\nµW.\u0082F/ñ+¡\t\u0019t\u008e\u009b÷é\u001a?\u0003\u0013µVÊ\u00831\u001bBÒþ6\u0090å\u0085ÿU²Ö¿|\f'\t\u0088n2Z\u0005®í©T\u0093\fQ lÈì{Þ\u008a\u0096-;\u0003\f\u0019\t\u001d\"·4\u0019cn\u0010$¤\u0011be/n\u0092dÀ\u008fFuj\u0092®\u0093HýÏ\u0002\u0012\u0088\f(\u0003w¾$ßX\u001eF¿!Q\u000f\u0096|-T~=\u001f0Ý±\u001d>1\u009b\u0004\u0012w\u001dù^2Ï\u009eä\u001fñ\u0007¢ÚG×41ç\u000eU\u009a\u0007FÆR<HÇ\u009b\u0092\u009e7\u0007\u0012KD~uÂª\u0080HÜd\u007f\u0010Õ\u00116þ\r¾\nSò\u0092\u000f2Ñ\b´æv\u000b¾¥/å\u0085\u008c\u0093\u001bO\u0000+\u000edíðôvõª\u0018ç\u00873iCù\rÌ\u008dGbÏÒ1ÊÚ-\n#O\u0004¢°ßw\u000eûîÒÈ|\u0083kr-ÜÏv\u009c\u001a\fnz¿\u0091=:{¢\"(\u00ad£\t\tÎ\u0093Ùè\b±Ùg\n\u0091WÊ»9GifÊ,\u0005jF\u0014q\u0094\u0013È«e<Äìü,)éj\u001eÚ\u0080¾]«BÓ\u0016B\u0099°bv|í\u0005\u0080ÃÒpõ\byÌ¡õ@\u0018ò¤\t\u0086 }\u0011\u0089¸Õ\u0015ú\u001bò¥t<6øÎ\bÁ!rH\f§IÉu¯\u001d\u00803\u0003\u008føc¸µ"
         .length();
      char var13 = 6;
      int var25 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var25, var25 + var13);
         int var10001 = -1;

         while (true) {
            char[] var56;
            label74: {
               char[] var33 = var10000.toCharArray();
               int var10003 = var33.length;
               int var18 = 0;
               var56 = var33;
               int _vf_len_1 = var10003;
               char[] var78;
               int var10004;
               if (var10003 <= 1) {
                  var78 = var33;
                  var10004 = var18;
               } else {
                  var56 = var33;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var78 = var33;
                  var10004 = var18;
               }

               while (true) {
                  var78[var10004] = (char)(var78[var10004] ^ switch (var18 % 7) {
                     case 0 -> 23;
                     case 1 -> 85;
                     case 2 -> 50;
                     case 3 -> 88;
                     case 4 -> 115;
                     case 5 -> 53;
                     default -> 41;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var78 = var56;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var78 = var56;
                     var10004 = var18;
                  }
               }
            }

            String var85 = new String(var56).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var85;
                  if ((var25 += var13) >= var16) {
                     ab = var17;
                     bb = new String[79];
                     long[] var10 = new long[21];
                     int var7 = 0;
                     String var8 = "qà¹D¶4ù\u001d`òþ\u0007H¿¿\u0096~øö¹\u0097#Q¹*ÎËY*eM\u00025²¹\"Þy\u009dÏY6zÝèå¶\u009e\u0098$,Ô->\u0084\nÌõ\u001bh°9\u0087òÝ\u001cÆyÊÍ\u0013y¦´Ó`?ìpWÐ\u008aX>\u0004(c°¼\u0088øæ7°C{ë\u009e\u0097£ø\u008cwÕÎ\u00987ì§}\u009e\u0091£w\u0004gô\nûC\f\u0003[j`Kõ¦Òãp¼q)\u00adX¸µç\u009eg*/ïe{Þ\"¨ªoÇ";
                     int var9 = "qà¹D¶4ù\u001d`òþ\u0007H¿¿\u0096~øö¹\u0097#Q¹*ÎËY*eM\u00025²¹\"Þy\u009dÏY6zÝèå¶\u009e\u0098$,Ô->\u0084\nÌõ\u001bh°9\u0087òÝ\u001cÆyÊÍ\u0013y¦´Ó`?ìpWÐ\u008aX>\u0004(c°¼\u0088øæ7°C{ë\u009e\u0097£ø\u008cwÕÎ\u00987ì§}\u009e\u0091£w\u0004gô\nûC\f\u0003[j`Kõ¦Òãp¼q)\u00adX¸µç\u009eg*/ïe{Þ\"¨ªoÇ"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var40 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var40, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var40 = var7++;
                        long var62 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var86 = -1;

                        while (true) {
                           long var108 = var62 ^ var19;
                           switch (var86) {
                              case 0:
                                 var27[var40] = var108;
                                 if (var6 >= var9) {
                                    cb = var10;
                                    db = new Integer[21];
                                    short var28 = 18168;
                                    i = 10;
                                    short var29 = 7589;
                                    V = 256;
                                    short var30 = 30119;
                                    v = 352;
                                    long[] var4 = new long[3];
                                    int var1 = 0;
                                    String var2 = "!WgÈâð\u0016)7Ò\u0018¢!:Ê\u0011g<\u008fà|fÂ\u0005";
                                    int var3 = "!WgÈâð\u0016)7Ò\u0018¢!:Ê\u0011g<\u008fà|fÂ\u0005".length();
                                    int var0 = 0;

                                    do {
                                       int var46 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var46, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var46 = var1++;
                                       var108 = (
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
                                       byte var88 = -1;
                                       var4[var46] = var108;
                                    } while (var0 < var3);

                                    eb = var4;
                                    fb = new Long[3];
                                    f = b(30718, var19 ^ 2402503038877476009L);
                                    var40 = 1985448360 - (char)-8196;
                                    int var64 = -1985448360 - -((char)-4868);
                                    int var89 = (int)var19;
                                    int var65 = 1985448360 - (char)-8156;
                                    int var90 = -1985448360 - -((char)-25804);
                                    int var110 = (int)var19;
                                    int var91 = 1985448360 - (char)-8157;
                                    int var111 = -1985448360 - -((char)-26352);
                                    int var122 = (int)var19;
                                    String[] var123 = new String[1];
                                    var123[0] = "TerrainSampler";
                                    p = t(var21, "mist_prep_x", "core/mist_prep", "BLUR_X", null, var123);
                                    var40 = 1985448360 - (char)-8201;
                                    int var66 = 1985448360 - (char)-1035;
                                    int var92 = (int)var19;
                                    int var67 = 1985448360 - (char)-8164;
                                    int var93 = -1985448360 - -((char)-24672);
                                    int var112 = (int)var19;
                                    String[] var124 = new String[2];
                                    var124[0] = "BlurSampler";
                                    var124[1] = "TerrainSampler";
                                    U = t(var21, "mist_prep", "core/mist_prep", null, null, var124);
                                    var40 = 1985448360 - (char)-8199;
                                    int var68 = -1985448360 - -((char)-3630);
                                    int var94 = (int)var19;
                                    int var69 = 1985448360 - (char)-8208;
                                    int var95 = 1985448360 - (char)-4650;
                                    int var113 = (int)var19;
                                    String[] var125 = new String[6];
                                    var125[0] = "DepthSampler";
                                    var125[1] = "KeptDepthSampler";
                                    var125[2] = "KeptSampler";
                                    var125[3] = "TerrainSampler";
                                    var125[4] = "FieldSampler";
                                    var125[5] = "NoiseSampler";
                                    Jc = t(var21, "mist_march", "core/mist_march", null, null, var125);
                                    var40 = 1985448360 - (char)-8189;
                                    int var70 = 1985448360 - (char)-23772;
                                    int var96 = (int)var19;
                                    int var71 = 1985448360 - (char)-8257;
                                    int var97 = 1985448360 - (char)-16068;
                                    int var114 = (int)var19;
                                    int var98 = 1985448360 - (char)-8251;
                                    int var115 = -1985448360 - -((char)-19727);
                                    var122 = (int)var19;
                                    String[] var127 = new String[2];
                                    var127[0] = "DepthSampler";
                                    var127[1] = "MarchSampler";
                                    e = t(var21, "mist_blur_x", "core/mist_blur", "BLUR_X", null, var127);
                                    var40 = 1985448360 - (char)-8187;
                                    int var72 = -1985448360 - -((char)-12431);
                                    int var99 = (int)var19;
                                    int var73 = 1985448360 - (char)-8168;
                                    int var100 = 1985448360 - (char)-15879;
                                    int var116 = (int)var19;
                                    String[] var128 = new String[2];
                                    var128[0] = "DepthSampler";
                                    var128[1] = "MarchSampler";
                                    a = t(var21, "mist_blur", "core/mist_blur", null, null, var128);
                                    var40 = 1985448360 - (char)-8173;
                                    int var74 = 1985448360 - (char)-18128;
                                    int var101 = (int)var19;
                                    int var75 = 1985448360 - (char)-8161;
                                    int var102 = 1985448360 - (char)-11893;
                                    int var117 = (int)var19;
                                    int var103 = 1985448360 - (char)-8197;
                                    int var118 = -1985448360 - -((char)-25595);
                                    var122 = (int)var19;
                                    String[] var130 = new String[7];
                                    var130[0] = "DepthSampler";
                                    var130[1] = "KeptDepthSampler";
                                    var130[2] = "KeptSampler";
                                    var130[3] = "TerrainSampler";
                                    var130[4] = "FieldSampler";
                                    var130[5] = "NoiseSampler";
                                    var130[6] = "LightSampler";
                                    P = t(var21, "mist_march_lights", "core/mist_march", "LIGHTS", null, var130);
                                    t = new RenderPipeline[8];
                                    j = new MistPipeline.Inner_w[2];
                                    G = new Matrix4f();
                                    r = true;
                                    String[] var31 = new String[3];
                                    int var104 = 1985448360 - (char)-8188;
                                    int var119 = -1985448360 - -((char)-541);
                                    var122 = (int)var19;
                                    var31[0] = "field";
                                    int var105 = 1985448360 - (char)-8198;
                                    int var120 = 1985448360 - (char)-4797;
                                    var122 = (int)var19;
                                    var31[1] = "march";
                                    int var106 = 1985448360 - (char)-8259;
                                    int var121 = -1985448360 - -((char)-10622);
                                    var122 = (int)var19;
                                    var31[2] = "composite";
                                    Y = var31;
                                    Z = new GpuQuery[Y.length];
                                    k = new double[Y.length];
                                    C = new int[Y.length];
                                    break label79;
                                 }
                                 break;
                              default:
                                 var27[var40] = var108;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "»\u0013\u0098°U\u0082½7\u0014ÿOÒ\u0086öN\u009c";
                                 var9 = "»\u0013\u0098°U\u0082½7\u0014ÿOÒ\u0086öN\u009c".length();
                                 var6 = 0;
                           }

                           int var42 = var6;
                           var6 += 8;
                           var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var40 = var7++;
                           var62 = ((long)var11[0] & 255L) << 56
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

                  var13 = var14.charAt(var25);
                  break;
               default:
                  var17[var15++] = var85;
                  if ((var25 += var13) < var16) {
                     var13 = var14.charAt(var25);
                     continue label79;
                  }

                  var14 = "4u\u0004á\u008f\u009d\n¿'\u008e\u0012°Aý\u0082\\\u0006Â;×\u0002o>";
                  var16 = "4u\u0004á\u008f\u009d\n¿'\u008e\u0012°Aý\u0082\\\u0006Â;×\u0002o>".length();
                  var13 = 16;
                  var25 = -1;
            }

            var10000 = var14.substring(++var25, var25 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -25226) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 0;
            case 1 -> 247;
            case 2 -> 138;
            case 3 -> 228;
            case 4 -> 71;
            case 5 -> 194;
            case 6 -> 206;
            case 7 -> 186;
            case 8 -> 215;
            case 9 -> 86;
            case 10 -> 238;
            case 11 -> 8;
            case 12 -> 201;
            case 13 -> 116;
            case 14 -> 177;
            case 15 -> 164;
            case 16 -> 106;
            case 17 -> 140;
            case 18 -> 35;
            case 19 -> 209;
            case 20 -> 29;
            case 21 -> 46;
            case 22 -> 98;
            case 23 -> 244;
            case 24 -> 207;
            case 25 -> 91;
            case 26 -> 95;
            case 27 -> 129;
            case 28 -> 45;
            case 29 -> 176;
            case 30 -> 132;
            case 31 -> 44;
            case 32 -> 180;
            case 33 -> 169;
            case 34 -> 118;
            case 35 -> 103;
            case 36 -> 80;
            case 37 -> 81;
            case 38 -> 208;
            case 39 -> 252;
            case 40 -> 192;
            case 41 -> 120;
            case 42 -> 32;
            case 43 -> 214;
            case 44 -> 151;
            case 45 -> 126;
            case 46 -> 85;
            case 47 -> 2;
            case 48 -> 230;
            case 49 -> 3;
            case 50 -> 211;
            case 51 -> 182;
            case 52 -> 74;
            case 53 -> 41;
            case 54 -> 76;
            case 55 -> 234;
            case 56 -> 204;
            case 57 -> 135;
            case 58 -> 162;
            case 59 -> 104;
            case 60 -> 125;
            case 61 -> 82;
            case 62 -> 170;
            case 63 -> 160;
            case 64 -> 9;
            case 65 -> 27;
            case 66 -> 83;
            case 67 -> 97;
            case 68 -> 200;
            case 69 -> 173;
            case 70 -> 4;
            case 71 -> 62;
            case 72 -> 68;
            case 73 -> 36;
            case 74 -> 33;
            case 75 -> 175;
            case 76 -> 202;
            case 77 -> 34;
            case 78 -> 188;
            case 79 -> 84;
            case 80 -> 123;
            case 81 -> 141;
            case 82 -> 150;
            case 83 -> 43;
            case 84 -> 184;
            case 85 -> 161;
            case 86 -> 31;
            case 87 -> 227;
            case 88 -> 195;
            case 89 -> 216;
            case 90 -> 14;
            case 91 -> 64;
            case 92 -> 24;
            case 93 -> 111;
            case 94 -> 89;
            case 95 -> 249;
            case 96 -> 109;
            case 97 -> 28;
            case 98 -> 224;
            case 99 -> 248;
            case 100 -> 145;
            case 101 -> 22;
            case 102 -> 187;
            case 103 -> 130;
            case 104 -> 94;
            case 105 -> 174;
            case 106 -> 112;
            case 107 -> 189;
            case 108 -> 136;
            case 109 -> 134;
            case 110 -> 48;
            case 111 -> 15;
            case 112 -> 128;
            case 113 -> 79;
            case 114 -> 193;
            case 115 -> 87;
            case 116 -> 242;
            case 117 -> 139;
            case 118 -> 223;
            case 119 -> 219;
            case 120 -> 55;
            case 121 -> 243;
            case 122 -> 101;
            case 123 -> 147;
            case 124 -> 225;
            case 125 -> 60;
            case 126 -> 10;
            case 127 -> 67;
            case 128 -> 183;
            case 129 -> 253;
            case 130 -> 53;
            case 131 -> 245;
            case 132 -> 26;
            case 133 -> 73;
            case 134 -> 142;
            case 135 -> 149;
            case 136 -> 56;
            case 137 -> 66;
            case 138 -> 96;
            case 139 -> 23;
            case 140 -> 171;
            case 141 -> 92;
            case 142 -> 190;
            case 143 -> 133;
            case 144 -> 30;
            case 145 -> 155;
            case 146 -> 90;
            case 147 -> 12;
            case 148 -> 115;
            case 149 -> 179;
            case 150 -> 121;
            case 151 -> 16;
            case 152 -> 250;
            case 153 -> 233;
            case 154 -> 6;
            case 155 -> 198;
            case 156 -> 58;
            case 157 -> 69;
            case 158 -> 114;
            case 159 -> 17;
            case 160 -> 99;
            case 161 -> 210;
            case 162 -> 235;
            case 163 -> 113;
            case 164 -> 229;
            case 165 -> 37;
            case 166 -> 152;
            case 167 -> 197;
            case 168 -> 51;
            case 169 -> 78;
            case 170 -> 191;
            case 171 -> 77;
            case 172 -> 20;
            case 173 -> 159;
            case 174 -> 172;
            case 175 -> 156;
            case 176 -> 143;
            case 177 -> 131;
            case 178 -> 246;
            case 179 -> 148;
            case 180 -> 70;
            case 181 -> 42;
            case 182 -> 255;
            case 183 -> 239;
            case 184 -> 65;
            case 185 -> 163;
            case 186 -> 254;
            case 187 -> 196;
            case 188 -> 231;
            case 189 -> 241;
            case 190 -> 5;
            case 191 -> 236;
            case 192 -> 137;
            case 193 -> 11;
            case 194 -> 218;
            case 195 -> 203;
            case 196 -> 221;
            case 197 -> 57;
            case 198 -> 13;
            case 199 -> 199;
            case 200 -> 105;
            case 201 -> 237;
            case 202 -> 108;
            case 203 -> 144;
            case 204 -> 25;
            case 205 -> 226;
            case 206 -> 54;
            case 207 -> 38;
            case 208 -> 154;
            case 209 -> 18;
            case 210 -> 102;
            case 211 -> 157;
            case 212 -> 117;
            case 213 -> 251;
            case 214 -> 88;
            case 215 -> 232;
            case 216 -> 122;
            case 217 -> 75;
            case 218 -> 21;
            case 219 -> 119;
            case 220 -> 158;
            case 221 -> 59;
            case 222 -> 39;
            case 223 -> 61;
            case 224 -> 165;
            case 225 -> 220;
            case 226 -> 49;
            case 227 -> 217;
            case 228 -> 167;
            case 229 -> 127;
            case 230 -> 213;
            case 231 -> 185;
            case 232 -> 7;
            case 233 -> 1;
            case 234 -> 47;
            case 235 -> 72;
            case 236 -> 40;
            case 237 -> 153;
            case 238 -> 93;
            case 239 -> 52;
            case 240 -> 222;
            case 241 -> 19;
            case 242 -> 110;
            case 243 -> 124;
            case 244 -> 240;
            case 245 -> 168;
            case 246 -> 181;
            case 247 -> 212;
            case 248 -> 178;
            case 249 -> 166;
            case 250 -> 63;
            case 251 -> 146;
            case 252 -> 50;
            case 253 -> 205;
            case 254 -> 107;
            default -> 100;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24023;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 26508) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }

   private static final class Inner_w {
      final GpuTexture n;
      final GpuTextureView K;
      final int l;
      final int j;
      private static final String a;

      Inner_w(GpuDevice var1, String var2, int var3, int var4, boolean var5) {
         super();

         long var6 = 1487374260142L;
         long var8 = var6 ^ 28795282915565L;

         int var10 = 4 | (var5 ? 8 : 1);
         this.n = var1.createTexture(() -> a + var2, var10, TextureFormat.RGBA8, var3, var4, 1, 1);
         this.K = var1.createTextureView(this.n);
         this.l = var3;
         this.j = var4;
      }

      void close() {
         this.K.close();
         this.n.close();
      }
      static {
         _vf_static: {
         char[] var10001 = "i\u0013|+?PmT\u000f}'v".toCharArray();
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
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 57;
               case 1 -> 102;
               case 2 -> 14;
               case 3 -> 83;
               case 4 -> 86;
               case 5 -> 41;
               default -> 77;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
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
