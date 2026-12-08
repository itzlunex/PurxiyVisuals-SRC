package dev.purxiy.features.home;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.gfx.shader.ShaderPosLocal;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_10789;
import net.minecraft.class_11697;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class HomePass implements AutoCloseable {
   static final VertexFormat n;
   private static final RenderPipeline P;
   private static final RenderPipeline M;
   private static final RenderPipeline V;
   private static final RenderPipeline u;
   private static final RenderPipeline m;
   private static final RenderPipeline g;
   private static final int B;
   private static final int O;
   static final int b = 0;
   static final int q = 1;
   static final int E;
   static final int Y;
   final HomePass.Inner_h x;
   final HomePass.Inner_h k;
   HomePass.Inner_h X;
   HomePass.Inner_h U;
   final HomePass.Inner_h d;
   final HomePass.Inner_h D;
   @Nullable
   private class_6367 A;
   private final dev.purxiy.gfx.shader.ShaderTexture h;
   @Nullable
   private GpuBuffer t;
   @Nullable
   private GpuBuffer G;
   @Nullable
   private GpuBuffer p;
   @Nullable
   private ByteBuffer Z;
   private int a;
   private static final String[] c;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] i;
   private static final long[] j;
   private static final Long[] l;

   HomePass() {
      super();
      this.x = new HomePass.Inner_h("terrain");
      this.k = new HomePass.Inner_h("water");
      this.X = new HomePass.Inner_h("forest");
      this.U = new HomePass.Inner_h("old forest");
      this.d = new HomePass.Inner_h("clouds");
      this.D = new HomePass.Inner_h("particles");
      this.h = new dev.purxiy.gfx.shader.ShaderTexture();
   }

   private static RenderPipeline P(String var0, long var1, String var3, boolean var4) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_block"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_block")).withShaderDefine(var3);
      var10000 = var10000.withUniform("HomeFrame", class_10789.field_60031);
      Builder var5 = var10000.withUniform("HomeDraw", class_10789.field_60031)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(n, class_5596.field_27382);
      if (!var3.equals("CLOUDS")) {
         var5.withSampler("Sampler0");
      }

      if (var4) {
         var5.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA).withDepthWrite(false);
      } else {
         var5.withoutBlend().withDepthWrite(true);
      }

      return var5.build();
   }

   void render(HomePass.Inner_i var1) {
      long var2 = 27786686954494L;
      long var4 = var2 ^ 76458410862762L;
      long var6 = var2 ^ 14269239956369L;
      long var8 = var2 ^ 16180093475065L;
      long var10 = var2 ^ 116106684557562L;
      long var10001 = var2 ^ 3282996450842L;
      int var12 = (int)((var2 ^ 3282996450842L) >>> 32);
      int var13 = (int)((var2 ^ 3282996450842L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      class_310 var15 = class_310.method_1551();
      class_276 var16 = var15.method_1522();
      GpuTextureView var17 = var16.method_71639();
      if (var17 != null) {
         GpuDevice var18 = RenderSystem.getDevice();

         for (RenderPipeline var22 : new RenderPipeline[]{P, M, V, u, m, g}) {
            if (!var18.precompilePipeline(var22).isValid()) {
               return;
            }
         }

         float var46 = var16.field_1481 <= 1200 ? 2.0F : (var16.field_1481 <= 1600 ? 1.5F : 1.0F);
         int var47 = Math.max(1, Math.round((float)var16.field_1482 * var46));
         int var48 = Math.max(1, Math.round((float)var16.field_1481 * var46));
         int var49 = var18.getMaxTextureSize();
         if (var47 > var49 || var48 > var49) {
            var47 = var16.field_1482;
            var48 = var16.field_1481;
         }

         this.b(var18, var12, (short)var13, (short)var14, var47, var48);
         CommandEncoder var23 = var18.createCommandEncoder();
         this.r(var23, var1, var47, var48, var4);
         class_11697 var24 = var15.method_72703();
         class_1059 var25 = var24.method_73025(class_10725.field_56382);
         class_1059 var26 = var24.method_73025(class_10725.field_56389);
         GpuTextureView var27 = null;

         try {
            var27 = var24.method_73025(class_10725.field_63647).method_71659();
         } catch (RuntimeException var43) {
         }

         Object var28 = var1.X != null ? var1.X.d : null;
         class_12137 var29 = RenderSystem.getSamplerCache()
            .method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.NEAREST, FilterMode.NEAREST, true);
         class_12137 var30 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         int var31 = Math.max(Math.max(this.x.F, this.X.F), Math.max(this.U.F, Math.max(this.D.F, Math.max(this.k.F, this.d.F))));
         class_5590 var32 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var33 = var32.method_68274(Math.max(6, var31 * 6));
         class_6367 var34 = this.A;
         RenderPass var35 = var23.createRenderPass(() -> {
            int var10000x = 949995360 - 1603;
            int var10001x = -949995360 - -16685;
            int var10002x = (int)var6;
            return "Purxiy home world";
         }, var34.method_71639(), OptionalInt.of(-16777216), var34.method_71640(), OptionalDouble.of(1.0));

         try {
            var35.setPipeline(P);
            int var55 = 1751488410 - 17641;
            var35.setUniform("HomeFrame", this.t);
            int var56 = 1751488410 - 17651;
            var35.bindTexture("CelestialSampler", var27 != null ? var27 : var25.method_71659(), var30);
            var35.draw(0, 3);
            int var57 = -1751488410 - -((char)-30059);
            dev.purxiy.features.home.HomeSounds.metric("drawn");
            if (var28 != null) {
               var35.setPipeline(M);
               int var58 = 1751488410 - 17641;
               var35.setUniform("HomeFrame", this.t);
               int var59 = 1751488410 - 17648;
               var35.bindTexture("Sampler0", var25.method_71659(), var29);
               var35.setIndexBuffer(var33, var32.method_31924());
               this.q(var35, var8, this.x, var28, 0);
               this.q(var35, var8, this.U, var28, 2);
               this.q(var35, var8, this.X, var28, 1);
               if (this.k.drawable(var28)) {
                  var35.setPipeline(V);
                  int var60 = 1751488410 - 17641;
                  var35.setUniform("HomeFrame", this.t);
                  int var61 = 1751488410 - 17648;
                  var35.bindTexture("Sampler0", var25.method_71659(), var29);
                  var35.setIndexBuffer(var33, var32.method_31924());
                  this.q(var35, var8, this.k, var28, 0);
               }
            }

            if (this.d.F > 0 && this.d.C != null) {
               var35.setPipeline(u);
               int var62 = 1751488410 - 17641;
               var35.setUniform("HomeFrame", this.t);
               int var63 = 1751488410 - 17648;
               var35.bindTexture("Sampler0", var25.method_71659(), var30);
               var35.setIndexBuffer(var33, var32.method_31924());
               int var64 = 1751488410 - 17684;
               var35.setUniform("HomeDraw", this.G.slice(3L * (long)this.a, 16L));
               var35.setVertexBuffer(0, this.d.C);
               int var65 = -1751488410 - -((char)-30059);
               var35.drawIndexed(0, 0, this.d.F * 6, 1);
               dev.purxiy.features.home.HomeSounds.metric("drawn");
            }

            if (this.D.F > 0 && this.D.C != null) {
               var35.setPipeline(m);
               int var66 = 1751488410 - 17641;
               var35.setUniform("HomeFrame", this.t);
               int var67 = 1751488410 - 17648;
               var35.bindTexture("Sampler0", var26.method_71659(), var30);
               var35.setIndexBuffer(var33, var32.method_31924());
               int var68 = -1751488410 - -((char)-30059);
               var35.setVertexBuffer(0, this.D.C);
               var35.drawIndexed(0, 0, this.D.F * 6, 1);
               dev.purxiy.features.home.HomeSounds.metric("drawn");
            }
         } catch (Throwable var45) {
            if (var35 != null) {
               try {
                  var35.close();
               } catch (Throwable var42) {
                  var45.addSuppressed(var42);
               }
            }

            throw var45;
         }

         if (var35 != null) {
            var35.close();
         }

         GpuTextureView var50 = var34.method_71639();
         GpuTextureView var36 = var50;
         if (var1.m > 0.004F) {
            byte var37 = 4;
            var36 = this.h.run(var50, var37, 0.8F + 2.6F * var1.m);
         }

         class_12137 var51 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         RenderPass var38 = var23.createRenderPass(() -> {
            int var10000x = 1507173930 - 27619;
            int var10001x = -1507173930 - -((char)-28493);
            int var10002x = (int)var10;
            return "Purxiy home composite";
         }, var17, OptionalInt.empty());

         try {
            var38.setPipeline(g);
            int var69 = 1751488410 - 17637;
            int var86 = 1751488410 - 8351;
            int var100 = (int)var2;
            var38.setUniform("HomeComposite", this.p);
            int var70 = 1751488410 - 17686;
            var86 = 1751488410 - 16312;
            var100 = (int)var2;
            var38.bindTexture("SceneSampler", var50, var51);
            int var71 = 1751488410 - 17649;
            var86 = 1751488410 - 13682;
            var100 = (int)var2;
            var38.bindTexture("BlurSampler", var36, var51);
            int var54 = 1751488410 - 17632;
            var38.draw(0, 3);
            int var72 = -1751488410 - -((char)-30059);
            var86 = (int)var2;
            dev.purxiy.features.home.HomeSounds.metric("drawn");
         } catch (Throwable var44) {
            if (var38 != null) {
               try {
                  var38.close();
               } catch (Throwable var41) {
                  var44.addSuppressed(var41);
               }
            }

            throw var44;
         }

         if (var38 != null) {
            var38.close();
         }
      }
   }

   private void q(RenderPass var1, long var2, HomePass.Inner_h var4, Object var5, int var6) {
      if (var4.drawable(var5)) {
         int var10001 = 1356574500 + 23387;
         int var10002 = 1356574500 + 29849;
         var1.setUniform("HomeDraw", this.G.slice((long)var6 * (long)this.a, b(9991, 7613883670654380434L ^ var2)));
         int var10000 = 1356574500 + 23348;
         var1.setVertexBuffer(0, var4.C);
         var10001 = 1356574500 + 28751;
         var10002 = (int)var2;
         short var10007 = 24159;
         long var10008 = 5494875178074264587L ^ var2;
         var1.drawIndexed(0, 0, var4.F * 6, 1);
         dev.purxiy.features.home.HomeSounds.metric(a(var10000, var10001, var10002));
      }
   }

   private void r(CommandEncoder var1, HomePass.Inner_i var2, int var3, int var4, long var5) {
      long var7;
      boolean var9;
      HomeISO885913.z var10;
      float[] var11;
      float[] var12;
      float[] var20;
      label25: {
         var7 = var5 ^ 33226006198757L;
         var10 = var2.v;
         var11 = dev.purxiy.features.home.HomeISO885913.direction(var10.y, var10.n);
         var12 = dev.purxiy.features.home.HomeISO885913.direction(var10.r, var10.v);
         var9 = false;
         HomePass.Inner_i var10000 = var2;
         if (!var9) {
            if (var2.X == null) {
               var20 = new float[4];
               break label25;
            }

            var10000 = var2;
         }

         var20 = var10000.X.s;
      }

      float[] var13;
      label19: {
         var13 = var20;
         HomePass.Inner_i var21 = var2;
         if (!var9) {
            if (var2.X == null) {
               var20 = new float[4];
               break label19;
            }

            var21 = var2;
         }

         var20 = var21.X.p;
      }

      float[] var14 = var20;
      short var23 = 19492;
      Std140Builder var15 = Std140Builder.intoBuffer(this.Z.clear())
         .putMat4f(var2.s)
         .putMat4f(var2.Y)
         .putVec4(var2.z, var2.S, var2.I, var2.k)
         .putVec4(var10.S, var10.k, 0.0F, var10.d)
         .putVec4(var10.m[0], var10.m[1], var10.m[2], 1.0F)
         .putVec4(var10.L[0], var10.L[1], var10.L[2], var2.F)
         .putVec4(var10.V[0], var10.V[1], var10.V[2], 0.0F)
         .putVec4(var10.e[0], var10.e[1], var10.e[2], 1.0F)
         .putVec4(var10.Q[0], var10.Q[1], var10.Q[2], 1.0F)
         .putVec4(var10.Y[0], var10.Y[1], var10.Y[2], var10.Z)
         .putVec4(var11[0], var11[1], var11[2], 0.16F)
         .putVec4(var12[0], var12[1], var12[2], 0.11F)
         .putVec4(var13[0], var13[1], var13[2], var13[3])
         .putVec4(var14[0], var14[1], var14[2], var14[3])
         .putVec4(var2.U, var2.l, var2.G, var2.W)
         .putVec4(var2.T, var2.o, var2.d, var10.i)
         .putVec4(var10.A[0], var10.A[1], var10.A[2], var10.w);
      long var10001 = 6588100242676545065L ^ var5;
      var1.writeToBuffer(this.t.slice(), var15.get());
      ByteBuffer var16 = this.Z.clear();
      var16.limit(this.a * 4);
      E(var7, var16, 0 * this.a, 1000000.0F, 0.0F, 0.0F);
      E(var7, var16, 1 * this.a, var2.L, 1.0F, 0.0F);
      E(var7, var16, 2 * this.a, var2.i, -1.0F, var2.u);
      E(var7, var16, 3 * this.a, 0.0F, 0.0F, 0.0F);
      var16.position(0);
      var1.writeToBuffer(this.G.slice(0L, (long)this.a * b(18176, 2852237180524247493L ^ var5)), var16);
      int var17 = dev.purxiy.ui.theme.ThemeUniforms.tint(-11713178);
      short var24 = 18960;
      var10001 = 7634216469600071699L ^ var5;
      int var18 = dev.purxiy.ui.theme.ThemeUniforms.tint(-16448758);
      Std140Builder var19 = Std140Builder.intoBuffer(this.Z.clear())
         .putVec4(var2.m, var2.D, var2.M, var2.q)
         .putVec4((float)var3, (float)var4, 0.0F, 0.0F)
         .putVec4(
            0.3F * (float)dev.purxiy.gfx.GfxHelper_L.red(var17) / 77.0F,
            0.27F * (float)dev.purxiy.gfx.GfxHelper_L.green(var17) / 69.0F,
            0.4F * (float)dev.purxiy.gfx.GfxHelper_L.blue(var17) / 102.0F,
            0.0F
         )
         .putVec4(
            0.018F * (float)dev.purxiy.gfx.GfxHelper_L.red(var18) / 5.0F,
            0.012F * (float)dev.purxiy.gfx.GfxHelper_L.green(var18) / 3.0F,
            0.04F * (float)dev.purxiy.gfx.GfxHelper_L.blue(var18) / 10.0F,
            0.0F
         );
      var1.writeToBuffer(this.p.slice(), var19.get());
   }

   private static void E(long var0, ByteBuffer var2, int var3, float var4, float var5, float var6) {
      ByteBuffer var10000 = var2.putFloat(var3, var4).putFloat(var3 + 4, var5);
      short var10002 = 6753;
      long var10003 = 1709530217021495695L ^ var0;
      var10000 = var10000.putFloat(var3 + 8, var6);
      var10002 = 5461;
      var10003 = 5239156104442304178L ^ var0;
      var10000.putFloat(var3 + 12, 0.0F);
   }

   private void b(GpuDevice var1, int var2, short var3, short var4, int var5, int var6) {
      long var7 = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var9 = var7 ^ 84551479647585L;
      long var11 = var7 ^ 120603567235895L;
      long var13 = var7 ^ 126491891394030L;
      boolean var15 = false;
      if (this.A == null) {
         this.A = new class_6367(a(162788940 - (char)-3656, 162788940 - (char)-17013, (int)var7), var5, var6, true);
      } else if (this.A.field_1482 != var5 || this.A.field_1481 != var6) {
         this.A.method_1234(var5, var6);
      }

      if (this.t == null) {
         int var16 = Math.max(a(8014, 4751839498306034674L ^ var7), var1.getUniformOffsetAlignment());
         this.a = (a(32560, 6281169654075947910L ^ var7) + var16 - 1) / var16 * var16;
         this.t = var1.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(626776740 - 209, -626776740 - -17286, (int)var9)),
            a(5846, 2474681860079424110L ^ var7),
            b(31279, 2334091212153633371L ^ var7)
         );
         this.G = var1.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(972277260 + 7008, 972277260 + 4655, (int)var13)),
            a(396, 632291475044336949L ^ var7),
            (long)this.a * b(9828, 4304152714276431382L ^ var7)
         );
         this.p = var1.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1031520900 - 6862, 1031520900 + 3875, (int)var11)),
            a(396, 632291475044336949L ^ var7),
            b(13856, 6217843417906902615L ^ var7)
         );
         this.Z = MemoryUtil.memAlloc(Math.max(a(1880, 3273181585741382633L ^ var7), this.a * 4));
      }
   }

   @Override
   public void close() {
      this.x.close();
      this.k.close();
      this.X.close();
      this.U.close();
      this.d.close();
      this.D.close();
      this.releaseTarget();
      if (this.t != null) {
         this.t.close();
         this.G.close();
         this.p.close();
         this.t = null;
         this.G = null;
         this.p = null;
      }

      if (this.Z != null) {
         MemoryUtil.memFree(this.Z);
         this.Z = null;
      }
   }

   @Nullable
   GpuTextureView depth() {
      return this.A != null ? this.A.method_71640() : null;
   }

   void releaseTarget() {
      if (this.A != null) {
         this.A.method_1238();
         this.A = null;
      }

      this.h.close();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (P != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(P);
         }
      } catch (Exception var92) {
         var2++;
      } finally {
         ;
      }

      try {
         if (M != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(M);
         }
      } catch (Exception var90) {
         var2++;
      } finally {
         ;
      }

      try {
         if (V != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(V);
         }
      } catch (Exception var88) {
         var2++;
      } finally {
         ;
      }

      try {
         if (u != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(u);
         }
      } catch (Exception var86) {
         var2++;
      } finally {
         ;
      }

      try {
         if (m != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(m);
         }
      } catch (Exception var84) {
         var2++;
      } finally {
         ;
      }

      try {
         if (g != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(g);
         }
      } catch (Exception var82) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var19 = 80992431156354L;
      long var21 = var19 ^ 27788316291415L;
      String[] var17 = new String[52];
      int var15 = 0;
      String var14 = "¨\u009aW(_i¿+\u0011GEðÏ\u0015.ê\u001b'Ô\u0007\u008bp)K\f\u001b\u0011=\n\u0099¤\u007fíL|4\u0091'Ë<è³ºH\u000bº\u0092>\u0087VÚY\u0099q>û\u0006¤ãâ®£\n\u0006Ë\u0015\u000bt\u009aU\u000fÏ\n\u0092àXÑeª0\u001açâ]¥ë\u0003\u0092Æ\u008b\u000bJÔW;lº\u0092È0éè\tv\u008dÔÎÖ75sÂ\u0017í\u001a¥$¿S¿´\u008d!R5Úþ\u001dü¹à{ò\u0080Ët\u0005/ÂzUu\tH\u00863qùâ\u0017ò<\u0010Íìèw\u0096$aàò\u0014\u0098ÏY\u0092Ï7\u0005Z\u008d\u001a\u001aÉ\u0005\u0017Ë\u001d\u00136\u0005;røC%\fÞ\u0093\u0091U\u0087-\u009f\u000e8{Zå\u000f\u007fý\u0084\u001e\u009a\u00151U7#\u000b¥Wñü\níFMO>ÕØ¢¢ÿ\u0013\u009e\u0006¸a\u001dúÁ¨)\u009cÉQ,\u001fÕ\u0018G,Ð\t\u00146\u009a¡XãC¢\u0012\u0007C¶ö+\u009aG·\u0015\u0087ÕÎ_\u0095\u0092\u0011\u0093\u009flRt\u0097\u0002oDTÃxfé\u00048\\Ñ\u0086\u000fÕ\u0089Ñ\u00900Ädo\u009dd^Mýì©\r\u0000_kJg\u009f\u008e\u0004À\täç\u008f\t¦Ìî8BË`×Ò\nÍ\u0082§ñróRðW\u008d\u0010gÙ½Ñ<ð4zXGÍ¥óß\u009a\u009e\ràïw\\ä]þ\\Î\u0002%\u0086·\r÷\u000bÄÀ\u0002ÉÁ4a\u009d\u0081Ãf\n¨\u0012\u000bãçµî¤\u0003\n\u0017Ø3\u0003\u0001k÷% Þ³8g\u0097´§»\u0080Ã¦\u0002øÖÈ\u0012$\u0002ïá÷ê\u009cª\u0082Ü¯W\u008e\u0014{íQ\u0091\u0012+\u0013\u000eÃË®\u001b\"rÍ±uMP\u0003e^\u0080\u0011\u0092dliÁT\u009bKÎwx\u0017ÆnÌÕ×\b\r\u0080\u009b±îú·ë\u0011Ç\u0012Æ§\u0094\u008d1p\u009b\u0010Òû\u0093óff\u0082\b¹,\b(q_|>\u001b\u0098\u0085ÿ\u008ck§å\u00ad\"Sº*\\k\rÖ;øø#\u000f9\u008ey÷¤n\u0005æ\u000b'\u000fu\u000b\b\u0097h'\u009cÎ\u0000\u001bZn\u009e\u0005\u008aö2wÞ\bÇ\u0099Â\u0092Å\u009eÒg\u0006tö@\u007f^%\f_Ü¡¼\u0081\u0010_© \u008fY{\b\u0011²`-¹Éc?\u0006Ý¨ÉÃÂ£\u0015|\u008f±\u0014zûì¾ É¥Ài\u0094°\u0096¯\u0099\u0007-\u0006";
      int var16 = "¨\u009aW(_i¿+\u0011GEðÏ\u0015.ê\u001b'Ô\u0007\u008bp)K\f\u001b\u0011=\n\u0099¤\u007fíL|4\u0091'Ë<è³ºH\u000bº\u0092>\u0087VÚY\u0099q>û\u0006¤ãâ®£\n\u0006Ë\u0015\u000bt\u009aU\u000fÏ\n\u0092àXÑeª0\u001açâ]¥ë\u0003\u0092Æ\u008b\u000bJÔW;lº\u0092È0éè\tv\u008dÔÎÖ75sÂ\u0017í\u001a¥$¿S¿´\u008d!R5Úþ\u001dü¹à{ò\u0080Ët\u0005/ÂzUu\tH\u00863qùâ\u0017ò<\u0010Íìèw\u0096$aàò\u0014\u0098ÏY\u0092Ï7\u0005Z\u008d\u001a\u001aÉ\u0005\u0017Ë\u001d\u00136\u0005;røC%\fÞ\u0093\u0091U\u0087-\u009f\u000e8{Zå\u000f\u007fý\u0084\u001e\u009a\u00151U7#\u000b¥Wñü\níFMO>ÕØ¢¢ÿ\u0013\u009e\u0006¸a\u001dúÁ¨)\u009cÉQ,\u001fÕ\u0018G,Ð\t\u00146\u009a¡XãC¢\u0012\u0007C¶ö+\u009aG·\u0015\u0087ÕÎ_\u0095\u0092\u0011\u0093\u009flRt\u0097\u0002oDTÃxfé\u00048\\Ñ\u0086\u000fÕ\u0089Ñ\u00900Ädo\u009dd^Mýì©\r\u0000_kJg\u009f\u008e\u0004À\täç\u008f\t¦Ìî8BË`×Ò\nÍ\u0082§ñróRðW\u008d\u0010gÙ½Ñ<ð4zXGÍ¥óß\u009a\u009e\ràïw\\ä]þ\\Î\u0002%\u0086·\r÷\u000bÄÀ\u0002ÉÁ4a\u009d\u0081Ãf\n¨\u0012\u000bãçµî¤\u0003\n\u0017Ø3\u0003\u0001k÷% Þ³8g\u0097´§»\u0080Ã¦\u0002øÖÈ\u0012$\u0002ïá÷ê\u009cª\u0082Ü¯W\u008e\u0014{íQ\u0091\u0012+\u0013\u000eÃË®\u001b\"rÍ±uMP\u0003e^\u0080\u0011\u0092dliÁT\u009bKÎwx\u0017ÆnÌÕ×\b\r\u0080\u009b±îú·ë\u0011Ç\u0012Æ§\u0094\u008d1p\u009b\u0010Òû\u0093óff\u0082\b¹,\b(q_|>\u001b\u0098\u0085ÿ\u008ck§å\u00ad\"Sº*\\k\rÖ;øø#\u000f9\u008ey÷¤n\u0005æ\u000b'\u000fu\u000b\b\u0097h'\u009cÎ\u0000\u001bZn\u009e\u0005\u008aö2wÞ\bÇ\u0099Â\u0092Å\u009eÒg\u0006tö@\u007f^%\f_Ü¡¼\u0081\u0010_© \u008fY{\b\u0011²`-¹Éc?\u0006Ý¨ÉÃÂ£\u0015|\u008f±\u0014zûì¾ É¥Ài\u0094°\u0096¯\u0099\u0007-\u0006"
         .length();
      char var13 = '\b';
      int var26 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var26, var26 + var13);
         int var10001 = -1;

         while (true) {
            char[] var100;
            label83: {
               char[] var58 = var10000.toCharArray();
               int var10003 = var58.length;
               int var18 = 0;
               var100 = var58;
               int _vf_len_1 = var10003;
               char[] var138;
               int var10004;
               if (var10003 <= 1) {
                  var138 = var58;
                  var10004 = var18;
               } else {
                  var100 = var58;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var138 = var58;
                  var10004 = var18;
               }

               while (true) {
                  var138[var10004] = (char)(var138[var10004] ^ switch (var18 % 7) {
                     case 0 -> 49;
                     case 1 -> 114;
                     case 2 -> 48;
                     case 3 -> 8;
                     case 4 -> 31;
                     case 5 -> 118;
                     default -> 36;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var138 = var100;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var138 = var100;
                     var10004 = var18;
                  }
               }
            }

            String var145 = new String(var100).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var145;
                  if ((var26 += var13) >= var16) {
                     c = var17;
                     e = new String[52];
                     long[] var10 = new long[14];
                     int var7 = 0;
                     String var8 = "\u0080\u0083Ô(\u0014-\u0003ÿ\u0002´Ôæ\u0019]Í5\u0003\u008a*SY\u0010ÌÏ\"üP1Æ¶\u0090\u008dªÚ¬n0H¶a89ys|ª@²\u001a*\u000e@¨\u000f[\u0088\\à\u008bþ\u0006rúðîé\u008ffoÜ\u0084Ûë\u0001î\u0019!y\u0013\u0080k\u009e\u009e5\u0000ð\u001f´ªÝYp\u0016¸|B";
                     int var9 = "\u0080\u0083Ô(\u0014-\u0003ÿ\u0002´Ôæ\u0019]Í5\u0003\u008a*SY\u0010ÌÏ\"üP1Æ¶\u0090\u008dªÚ¬n0H¶a89ys|ª@²\u001a*\u000e@¨\u000f[\u0088\\à\u008bþ\u0006rúðîé\u008ffoÜ\u0084Ûë\u0001î\u0019!y\u0013\u0080k\u009e\u009e5\u0000ð\u001f´ªÝYp\u0016¸|B"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var65 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var65, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var10;
                        var65 = var7++;
                        long var106 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var146 = -1;

                        while (true) {
                           long var174 = var106 ^ var19;
                           switch (var146) {
                              case 0:
                                 var28[var65] = var174;
                                 if (var6 >= var9) {
                                    f = var10;
                                    i = new Integer[14];
                                    short var29 = 12994;
                                    B = 368;
                                    short var30 = 31133;
                                    Y = 3;
                                    short var31 = 18663;
                                    O = 4;
                                    short var32 = 17762;
                                    E = 2;
                                    long[] var4 = new long[5];
                                    int var1 = 0;
                                    String var2 = "i©¬\u0080\u0094µf\u0007VJeµR\rwq d\t\u00876\u009d:M";
                                    int var3 = "i©¬\u0080\u0094µf\u0007VJeµR\rwq d\t\u00876\u009d:M".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var72 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var72, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var33 = var4;
                                       var72 = var1++;
                                       long var108 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var148 = -1;

                                       while (true) {
                                          var174 = var108 ^ var19;
                                          switch (var148) {
                                             case 0:
                                                var33[var72] = var174;
                                                if (var0 >= var3) {
                                                   j = var4;
                                                   l = new Long[5];
                                                   com.mojang.blaze3d.vertex.VertexFormat.Builder var34 = VertexFormat.builder();
                                                   var72 = 2062124310 - 32549;
                                                   int var110 = 2062124310 - 31050;
                                                   int var150 = (int)var19;
                                                   com.mojang.blaze3d.vertex.VertexFormat.Builder var35 = var34.add("Position", VertexFormatElement.POSITION);
                                                   var72 = 2062124310 - 32581;
                                                   int var111 = -2062124310 - -15808;
                                                   int var151 = (int)var19;
                                                   com.mojang.blaze3d.vertex.VertexFormat.Builder var36 = var35.add("UV0", VertexFormatElement.UV0);
                                                   var72 = 2062124310 - 32574;
                                                   int var112 = -2062124310 - -31112;
                                                   int var152 = (int)var19;
                                                   com.mojang.blaze3d.vertex.VertexFormat.Builder var37 = var36.add("Color", VertexFormatElement.COLOR);
                                                   var72 = 2062124310 - 32584;
                                                   int var113 = -2062124310 - -22018;
                                                   int var153 = (int)var19;
                                                   n = var37.add("Grow", dev.purxiy.gfx.shader.ShaderPosLocal.POS_LOCAL).build();
                                                   Builder var38 = RenderPipeline.builder(new Snippet[0]);
                                                   var72 = 2062124310 - 32575;
                                                   int var114 = 2062124310 - 10492;
                                                   int var154 = (int)var19;
                                                   Builder var39 = var38.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/home_sky"));
                                                   var72 = 2062124310 - 32590;
                                                   int var115 = 2062124310 - 24905;
                                                   int var155 = (int)var19;
                                                   Builder var40 = var39.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_sky"));
                                                   var72 = 2062124310 - 32586;
                                                   int var116 = 2062124310 - 6593;
                                                   int var156 = (int)var19;
                                                   Builder var41 = var40.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_sky"));
                                                   var72 = 2062124310 - 32585;
                                                   int var117 = -2062124310 - -10923;
                                                   int var157 = (int)var19;
                                                   Builder var42 = var41.withUniform("HomeFrame", class_10789.field_60031);
                                                   var72 = 2062124310 - 32587;
                                                   int var118 = 2062124310 - 16738;
                                                   int var158 = (int)var19;
                                                   P = var42.withSampler("CelestialSampler")
                                                      .withoutBlend()
                                                      .withDepthWrite(false)
                                                      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                                      .withCull(false)
                                                      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                                      .build();
                                                   int var43 = 2062124310 - 32588;
                                                   var72 = -2062124310 - -24318;
                                                   int var119 = (int)var19;
                                                   int var120 = 2062124310 - 32537;
                                                   int var159 = 2062124310 - 16017;
                                                   int var177 = (int)var19;
                                                   M = P("home_solid", var21, "SOLID", false);
                                                   int var44 = 2062124310 - 32544;
                                                   var72 = 2062124310 - 31761;
                                                   int var121 = (int)var19;
                                                   int var122 = 2062124310 - 32573;
                                                   int var160 = -2062124310 - -14384;
                                                   int var178 = (int)var19;
                                                   V = P("home_water", var21, "WATER", true);
                                                   int var45 = 2062124310 - 32568;
                                                   var72 = 2062124310 - 25794;
                                                   int var123 = (int)var19;
                                                   int var124 = 2062124310 - 32579;
                                                   int var161 = -2062124310 - -11815;
                                                   int var179 = (int)var19;
                                                   u = P("home_clouds", var21, "CLOUDS", true);
                                                   Builder var46 = RenderPipeline.builder(new Snippet[0]);
                                                   var72 = 2062124310 - 32570;
                                                   int var125 = -2062124310 - -32665;
                                                   int var162 = (int)var19;
                                                   Builder var47 = var46.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/home_particles"));
                                                   var72 = 2062124310 - 32545;
                                                   int var126 = -2062124310 - -2604;
                                                   int var163 = (int)var19;
                                                   Builder var48 = var47.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_particle"));
                                                   var72 = 2062124310 - 32546;
                                                   int var127 = 2062124310 - 23480;
                                                   int var164 = (int)var19;
                                                   Builder var49 = var48.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_particle"));
                                                   var72 = 2062124310 - 32585;
                                                   int var128 = -2062124310 - -10923;
                                                   int var165 = (int)var19;
                                                   Builder var50 = var49.withUniform("HomeFrame", class_10789.field_60031);
                                                   var72 = 2062124310 - 32576;
                                                   int var129 = -2062124310 - -14584;
                                                   int var166 = (int)var19;
                                                   m = var50.withSampler("Sampler0")
                                                      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                                                      .withDepthWrite(false)
                                                      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                                      .withCull(false)
                                                      .withVertexFormat(n, class_5596.field_27382)
                                                      .build();
                                                   Builder var51 = RenderPipeline.builder(new Snippet[0]);
                                                   var72 = 2062124310 - 32543;
                                                   int var130 = -2062124310 - -1843;
                                                   int var167 = (int)var19;
                                                   Builder var52 = var51.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/home_composite"));
                                                   var72 = 2062124310 - 32582;
                                                   int var131 = 2062124310 - 13072;
                                                   int var168 = (int)var19;
                                                   Builder var53 = var52.withVertexShader("core/screenquad");
                                                   var72 = 2062124310 - 32596;
                                                   int var132 = 2062124310 - (char)-32460;
                                                   int var169 = (int)var19;
                                                   Builder var54 = var53.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/home_composite"));
                                                   var72 = 2062124310 - 32561;
                                                   int var133 = 2062124310 - 8680;
                                                   int var170 = (int)var19;
                                                   Builder var55 = var54.withUniform("HomeComposite", class_10789.field_60031);
                                                   var72 = 2062124310 - 32591;
                                                   int var134 = -2062124310 - -29973;
                                                   int var171 = (int)var19;
                                                   Builder var56 = var55.withSampler("SceneSampler");
                                                   var72 = 2062124310 - 32538;
                                                   int var135 = 2062124310 - 14016;
                                                   int var172 = (int)var19;
                                                   g = var56.withSampler("BlurSampler")
                                                      .withoutBlend()
                                                      .withDepthWrite(false)
                                                      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                                      .withCull(false)
                                                      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                                      .build();
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var33[var72] = var174;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "'\u0095;ÿV¨\u0006\u0017;»>\u0006ª çt";
                                                var3 = "'\u0095;ÿV¨\u0006\u0017;»>\u0006ª çt".length();
                                                var0 = 0;
                                          }

                                          int var74 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var74, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var33 = var4;
                                          var72 = var1++;
                                          var108 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var148 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var65] = var174;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "#U\u008cÚÄÌ\f\u0099\u009bñhÙ\u009di\u009a\u0084";
                                 var9 = "#U\u008cÚÄÌ\f\u0099\u009bñhÙ\u009di\u009a\u0084".length();
                                 var6 = 0;
                           }

                           int var67 = var6;
                           var6 += 8;
                           var11 = var8.substring(var67, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var10;
                           var65 = var7++;
                           var106 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var146 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var26);
                  break;
               default:
                  var17[var15++] = var145;
                  if ((var26 += var13) < var16) {
                     var13 = var14.charAt(var26);
                     continue label88;
                  }

                  var14 = "ÿúÁºt.-\u0004\u0018\u009e¢*\u008eÔ§'Ü\rQV\u0010k\u0098¼\u0092\u009a\u000bHÌyÏ";
                  var16 = "ÿúÁºt.-\u0004\u0018\u009e¢*\u008eÔ§'Ü\rQV\u0010k\u0098¼\u0092\u009a\u000bHÌyÏ".length();
                  var13 = 17;
                  var26 = -1;
            }

            var10000 = var14.substring(++var26, var26 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -22188) & 65535;
      if (e[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 243;
            case 1 -> 246;
            case 2 -> 76;
            case 3 -> 207;
            case 4 -> 159;
            case 5 -> 36;
            case 6 -> 0;
            case 7 -> 15;
            case 8 -> 70;
            case 9 -> 32;
            case 10 -> 151;
            case 11 -> 253;
            case 12 -> 11;
            case 13 -> 230;
            case 14 -> 91;
            case 15 -> 229;
            case 16 -> 183;
            case 17 -> 63;
            case 18 -> 120;
            case 19 -> 170;
            case 20 -> 226;
            case 21 -> 102;
            case 22 -> 239;
            case 23 -> 3;
            case 24 -> 30;
            case 25 -> 24;
            case 26 -> 27;
            case 27 -> 69;
            case 28 -> 235;
            case 29 -> 194;
            case 30 -> 250;
            case 31 -> 83;
            case 32 -> 124;
            case 33 -> 237;
            case 34 -> 205;
            case 35 -> 248;
            case 36 -> 234;
            case 37 -> 144;
            case 38 -> 39;
            case 39 -> 17;
            case 40 -> 99;
            case 41 -> 61;
            case 42 -> 54;
            case 43 -> 48;
            case 44 -> 136;
            case 45 -> 98;
            case 46 -> 213;
            case 47 -> 142;
            case 48 -> 190;
            case 49 -> 133;
            case 50 -> 95;
            case 51 -> 73;
            case 52 -> 8;
            case 53 -> 115;
            case 54 -> 198;
            case 55 -> 251;
            case 56 -> 108;
            case 57 -> 89;
            case 58 -> 96;
            case 59 -> 42;
            case 60 -> 35;
            case 61 -> 220;
            case 62 -> 114;
            case 63 -> 166;
            case 64 -> 112;
            case 65 -> 74;
            case 66 -> 72;
            case 67 -> 25;
            case 68 -> 152;
            case 69 -> 188;
            case 70 -> 181;
            case 71 -> 79;
            case 72 -> 23;
            case 73 -> 71;
            case 74 -> 163;
            case 75 -> 47;
            case 76 -> 49;
            case 77 -> 87;
            case 78 -> 75;
            case 79 -> 101;
            case 80 -> 179;
            case 81 -> 86;
            case 82 -> 110;
            case 83 -> 125;
            case 84 -> 82;
            case 85 -> 64;
            case 86 -> 33;
            case 87 -> 244;
            case 88 -> 97;
            case 89 -> 201;
            case 90 -> 22;
            case 91 -> 40;
            case 92 -> 106;
            case 93 -> 93;
            case 94 -> 209;
            case 95 -> 12;
            case 96 -> 132;
            case 97 -> 172;
            case 98 -> 53;
            case 99 -> 236;
            case 100 -> 158;
            case 101 -> 206;
            case 102 -> 242;
            case 103 -> 84;
            case 104 -> 127;
            case 105 -> 92;
            case 106 -> 29;
            case 107 -> 200;
            case 108 -> 130;
            case 109 -> 196;
            case 110 -> 223;
            case 111 -> 197;
            case 112 -> 37;
            case 113 -> 143;
            case 114 -> 255;
            case 115 -> 94;
            case 116 -> 16;
            case 117 -> 141;
            case 118 -> 146;
            case 119 -> 55;
            case 120 -> 160;
            case 121 -> 180;
            case 122 -> 221;
            case 123 -> 195;
            case 124 -> 123;
            case 125 -> 169;
            case 126 -> 62;
            case 127 -> 222;
            case 128 -> 199;
            case 129 -> 14;
            case 130 -> 140;
            case 131 -> 154;
            case 132 -> 26;
            case 133 -> 149;
            case 134 -> 164;
            case 135 -> 240;
            case 136 -> 118;
            case 137 -> 225;
            case 138 -> 109;
            case 139 -> 13;
            case 140 -> 34;
            case 141 -> 145;
            case 142 -> 155;
            case 143 -> 208;
            case 144 -> 5;
            case 145 -> 216;
            case 146 -> 241;
            case 147 -> 177;
            case 148 -> 46;
            case 149 -> 44;
            case 150 -> 116;
            case 151 -> 56;
            case 152 -> 182;
            case 153 -> 150;
            case 154 -> 104;
            case 155 -> 43;
            case 156 -> 174;
            case 157 -> 20;
            case 158 -> 90;
            case 159 -> 165;
            case 160 -> 232;
            case 161 -> 128;
            case 162 -> 219;
            case 163 -> 50;
            case 164 -> 191;
            case 165 -> 134;
            case 166 -> 162;
            case 167 -> 2;
            case 168 -> 88;
            case 169 -> 131;
            case 170 -> 126;
            case 171 -> 51;
            case 172 -> 212;
            case 173 -> 78;
            case 174 -> 103;
            case 175 -> 148;
            case 176 -> 153;
            case 177 -> 77;
            case 178 -> 224;
            case 179 -> 81;
            case 180 -> 65;
            case 181 -> 189;
            case 182 -> 167;
            case 183 -> 122;
            case 184 -> 38;
            case 185 -> 57;
            case 186 -> 121;
            case 187 -> 31;
            case 188 -> 176;
            case 189 -> 18;
            case 190 -> 59;
            case 191 -> 137;
            case 192 -> 10;
            case 193 -> 186;
            case 194 -> 184;
            case 195 -> 139;
            case 196 -> 113;
            case 197 -> 138;
            case 198 -> 119;
            case 199 -> 52;
            case 200 -> 204;
            case 201 -> 7;
            case 202 -> 168;
            case 203 -> 68;
            case 204 -> 187;
            case 205 -> 66;
            case 206 -> 147;
            case 207 -> 215;
            case 208 -> 105;
            case 209 -> 157;
            case 210 -> 203;
            case 211 -> 60;
            case 212 -> 19;
            case 213 -> 58;
            case 214 -> 211;
            case 215 -> 210;
            case 216 -> 111;
            case 217 -> 28;
            case 218 -> 185;
            case 219 -> 117;
            case 220 -> 85;
            case 221 -> 107;
            case 222 -> 9;
            case 223 -> 227;
            case 224 -> 135;
            case 225 -> 178;
            case 226 -> 45;
            case 227 -> 1;
            case 228 -> 249;
            case 229 -> 247;
            case 230 -> 233;
            case 231 -> 217;
            case 232 -> 175;
            case 233 -> 6;
            case 234 -> 41;
            case 235 -> 171;
            case 236 -> 156;
            case 237 -> 254;
            case 238 -> 228;
            case 239 -> 193;
            case 240 -> 173;
            case 241 -> 4;
            case 242 -> 129;
            case 243 -> 80;
            case 244 -> 161;
            case 245 -> 245;
            case 246 -> 252;
            case 247 -> 192;
            case 248 -> 100;
            case 249 -> 202;
            case 250 -> 218;
            case 251 -> 67;
            case 252 -> 214;
            case 253 -> 21;
            case 254 -> 231;
            default -> 238;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10581;
      if (i[var3] == null) {
         i[var3] = (int)(f[var3] ^ var1);
      }

      return i[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 28050) & 32767;
      if (l[var3] == null) {
         l[var3] = j[var3] ^ var1;
      }

      return l[var3];
   }

   static final class Inner_h implements AutoCloseable {
      final String I;
      @Nullable
      GpuBuffer C;
      int F;
      @Nullable
      Object Z;
      private static final String a;

      Inner_h(String var1) {
         this.I = var1;
      }

      void upload(ByteBuffer var1, int var2, @Nullable Object var3) {
         GpuDevice var8 = RenderSystem.getDevice();
         long var9 = (long)var1.remaining();
         if (this.C == null || this.C.size() < var9) {
            if (this.C != null) {
               this.C.close();
            }

            long var11 = 65536L;

            while (var11 < var9) {
               var11 <<= 1;
            }

            this.C = var8.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a + this.I), 40, var11);
         }

         if (var9 > 0L) {
            var8.createCommandEncoder().writeToBuffer(this.C.slice(0L, var9), var1);
         }

         this.F = var2;
         this.Z = var3;
      }

      boolean drawable(Object var1) {
         return this.C != null && this.F > 0 && this.Z == var1;
      }

      void clear() {
         this.F = 0;
      }

      @Override
      public void close() {
         if (this.C != null) {
            this.C.close();
            this.C = null;
         }

         this.F = 0;
      }
      static {
         _vf_static: {
         char[] var10001 = "<\u0019\u0003\u007fg_\u0010\u0004\u0003\u001cb.".toCharArray();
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
               case 0 -> 108;
               case 1 -> 108;
               case 2 -> 113;
               case 3 -> 7;
               case 4 -> 14;
               case 5 -> 38;
               default -> 48;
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

   static final class Inner_i {
      final Matrix4f s = new Matrix4f();
      final Matrix4f Y = new Matrix4f();
      final Matrix4f V = new Matrix4f();
      float z;
      float S;
      float I;
      float U;
      float l;
      float G;
      float T;
      float o;
      float d;
      float A;
      float Z;
      float B = -1.0F;
      float k;
      float F = 1.0F;
      float W;
      HomeISO885913.z v;
      @Nullable
      HomeDirt X;
      float L = 1000000.0F;
      float i = -1.0F;
      float u = 1.0F;
      float m;
      float D;
      float M;
      float q = 1.0F;
   }
}
