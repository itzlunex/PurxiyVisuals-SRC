package dev.purxiy.features.mount;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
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
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class MountPipeline3 {
   public static final int g;
   private static final int f;
   private static final RenderPipeline V;
   static final RenderPipeline b;
   static final RenderPipeline B;
   static final RenderPipeline R;
   static final RenderPipeline W;
   static final RenderPipeline Y;
   private static final Map<String, MountPipeline3.Inner_k> Q;
   private static final Map<String, CompletableFuture<MountCouldNotLoadVehicle>> P;
   private static final Map<String, Boolean> u;
   private static final int J;
   private static GpuBuffer a;
   private static ByteBuffer l;
   private static GpuTexture q;
   private static GpuTexture k;
   private static GpuTextureView o;
   private static GpuTextureView S;
   private static class_12137 d;
   private static final String[] c;
   private static final String[] e;
   private static final long[] h;
   private static final Integer[] i;
   private static final long j;

   private static RenderPipeline a(String var0, boolean var1, long var2, boolean var4) {
      long var5 = var2 ^ 66876313773897L;
      return r(var5, var0, var1, var4, false);
   }

   private static RenderPipeline r(long var0, String var2, boolean var3, boolean var4, boolean var5) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/garage_" + var2));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage"));
      var10000 = var10000.withUniform("GarageFrame", class_10789.field_60031);
      var10000 = var10000.withUniform("GarageMaterial", class_10789.field_60031);
      var10000 = var10000.withSampler("Env");
      var10000 = var10000.withSampler("BaseTex");
      if (!var3) {
         var10000 = var10000.withSampler("MrTex");
      }
      Builder var6 = var10000.withSampler("NormalTex")
         .withDepthTestFunction(var5 ? DepthTestFunction.EQUAL_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(!var3 && !var5)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27379);
      if (var4) {
         var10000 = var6.withShaderDefine("STUDIO");
         var10000.withUniform("StudioCamera", class_10789.field_60031);
      } else {
         var10000 = var6.withUniform("DynamicTransforms", class_10789.field_60031);
         var10000 = var10000.withUniform("Projection", class_10789.field_60031);
         var10000 = var10000.withUniform("Fog", class_10789.field_60031);
         var10000.withSampler("SceneDepth");
      }

      if (var3) {
         var6.withShaderDefine("GLASS_PASS").withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
      } else {
         var6.withoutBlend();
      }

      return var6.build();
   }

   static List<RenderPipeline> pipelines() {
      return List.of(b, R, V, B);
   }

   private MountPipeline3() {
   }

   public static MountPipeline3.Inner_k acquire(String var0) {
      MountPipeline3.Inner_k var3 = Q.get(var0);
      if (var3 != null) {
         Q.remove(var0);
         Q.put(var0, var3);
         return var3;
      } else if (u.containsKey(var0)) {
         return null;
      } else {
         CompletableFuture var4 = P.computeIfAbsent(var0, MountCouldNotLoadVehicle::load);
         if (!var4.isDone()) {
            return null;
         } else {
            P.remove(var0);
            if (var4.isCancelled()) {
               return null;
            }

            try {
               var3 = new MountPipeline3.Inner_k((MountCouldNotLoadVehicle)var4.join());
            } catch (java.util.concurrent.CancellationException var6) {
               return null;
            } catch (RuntimeException var6) {
               dev.purxiy.features.mount.MountDrawn.drawFailed();
               u.put(var0, true);
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy Garage could not load {}", var0, var6);
               return null;
            }

            Q.put(var0, var3);

            while (Q.size() > 3) {
               String var5 = Q.keySet().iterator().next();
               Q.remove(var5).close();
            }

            return var3;
         }
      }
   }

   private static void F(long var0) {
      int var2x = 0;
      long var2;
      int var4;
      long var5;
      GpuDevice var10;
      label25: {
         var2 = (var0 ^ 6189254924092L) >>> 8;
         var4 = (int)((var0 ^ 6189254924092L) << 56 >>> 56);
         var5 = var0 ^ 19171862656255L;
         long var7 = var0 ^ 52738431260937L;
         boolean var9 = false;
         var10 = RenderSystem.getDevice();
         if (true) {
            GpuBuffer var10000 = a;
            if (var0 > 1L) {
               if (a != null) {
                  break label25;
               }

               Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = -1137032250 + -27404;
                  int var10001x = -1137032250 + -26824;
                  int var10002x = (int)var7;
                  return "Purxiy vehicle frame";
               });
               short var10002 = 8103;
               long var10003 = 921277963149728595L ^ var0;
               var10000 = var10.createBuffer(var10001, 136, j);
            }

            a = var10000;
         }

         short var14 = 6911;
         long var16 = 5947813843100753412L ^ var0;
         l = MemoryUtil.memAlloc(1712);
      }

      if (q == null) {
         CommandEncoder var11 = var10.createCommandEncoder();
         q = var10.createTexture(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3 = var2 << 8 | (long)var2x << 56 >>> 56;
            return a(-1357360920 - -17862, -1357360920 - -((char)-22696), (int)var3);
         }), 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         k = var10.createTexture(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 1868533920 + 25793;
            int var10001x = 1868533920 + 433;
            int var10002x = (int)var5;
            return "Purxiy vehicle flat normal";
         }), 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         ByteBuffer var12 = MemoryUtil.memAlloc(4);
         var12.put((byte)-1).put((byte)-1).put((byte)-1).put((byte)-1).flip();
         var11.writeToTexture(q, var12, class_1012.field_4997, 0, 0, 0, 0, 1, 1);
         var12.clear();
         short var17 = 12455;
         long var20 = 5535650720643970134L ^ var0;
         ByteBuffer var15 = var12.put((byte)-128);
         var17 = 18433;
         var20 = 4981983382218706166L ^ var0;
         var15.put((byte)-128).put((byte)-1).put((byte)-1).flip();
         var11.writeToTexture(k, var12, class_1012.field_4997, 0, 0, 0, 0, 1, 1);
         MemoryUtil.memFree(var12);
         o = var10.createTextureView(q);
         S = var10.createTextureView(k);
      }

      if (d == null) {
         short var19 = 22136;
         long var22 = 521820263874663048L ^ var0;
         int var13 = Math.max(1, Math.min(8, var10.getMaxSupportedAnisotropy()));
         d = var10.createSampler(AddressMode.REPEAT, AddressMode.REPEAT, FilterMode.LINEAR, FilterMode.LINEAR, var13, OptionalDouble.empty());
      }
   }

   private static void K(CommandEncoder var0, Matrix4fc[] var1, long var2, MountPipeline3.v var4) {
      Std140Builder var6 = Std140Builder.intoBuffer(l.clear());
      boolean var5 = false;
      int var7 = 0;

      while (true) {
         short var10001 = 28478;
         long var10002 = 948896952097319593L ^ var2;
         if (var7 < 24) {
            var6.putMat4f(var1[var7]);
            if (var5) {
               break;
            }

            var7++;
            if (!var5) {
               continue;
            }
         }

         var6.putVec4(var4.T.x, var4.T.y, var4.T.z, var4.z);
         var6.putVec4(var4.V.x, var4.V.y, var4.V.z, var4.u);
         var6.putVec4(var4.b.x, var4.b.y, var4.b.z, var4.B.x);
         long var8;
         int var10000 = (var8 = var2 - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
         var6.putVec4(var4.Y.x, var4.Y.y, var4.Y.z, var4.B.y);
         var6.putVec4(var4.N, var4.l, var4.y, var4.E);
         var6.putVec4(var4.h.x, var4.h.y, var4.h.z, var4.Q);
         var6.putVec4(var4.e.x, var4.e.y, var4.e.z, var4.B.z);
         var6.putVec4(var4.S, var4.q, var4.j, var4.m);
         var6.putVec4(var4.C, var4.a, var4.f, var4.F);
         if (var10000 < 0) {
            return;
         }

         var6.putVec4(var4.W, var4.c, var4.w, var4.v);
         var6.putVec4(var4.D, var4.t, var4.I, var4.i);
         break;
      }

      var0.writeToBuffer(a.slice(), var6.get());
   }

   public static void draw(
      MountPipeline3.Inner_k var0, Matrix4fc[] var1, MountPipeline3.v var2, MountISO885914 var3, GpuTextureView var4, GpuTextureView var5, GpuTextureView var6, GpuBufferSlice var7, GpuBuffer var8
   ) {
      draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public static void draw(
      MountPipeline3.Inner_k var0,
      Matrix4fc[] var1,
      MountPipeline3.v var2,
      MountISO885914 var3,
      GpuTextureView var4,
      GpuTextureView var5,
      GpuTextureView var6,
      GpuBufferSlice var7,
      GpuBuffer var8,
      boolean var9
   ) {
      long var10 = 92560870330613L;
      long var12 = var10 ^ 63639749504694L;
      long var14 = var10 ^ 122824748150738L;
      long var16 = var10 ^ 63398233885593L;
      long var18 = var10 ^ 22859256193513L;
      long var10001 = var10 ^ 19421955505334L;
      int var20 = (int)((var10 ^ 19421955505334L) >>> 48);
      int var21 = (int)((var10 ^ 19421955505334L) << 16 >>> 32);
      int var22 = (int)(var10001 << 48 >>> 48);
      F(var14);
      GpuDevice var23 = RenderSystem.getDevice();
      boolean var24 = var9 && var8 == null && var23.precompilePipeline(V).isValid() && var23.precompilePipeline(B).isValid();
      RenderPipeline var25 = var8 != null ? W : (var24 ? B : b);
      RenderPipeline var26 = var8 != null ? Y : R;
      if (var23.precompilePipeline(var25).isValid() && var23.precompilePipeline(var26).isValid()) {
         CommandEncoder var27 = var23.createCommandEncoder();
         K(var27, var1, var12, var2);
         class_12137 var28 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         RenderPass var29 = var27.createRenderPass(() -> {
            int var10001x = -217969410 + -12562;
            int var10002x = (int)var16;
            return "Purxiy vehicle";
         }, var4, OptionalInt.of(0), var5, OptionalDouble.of(1.0));

         try {
            var29.setVertexBuffer(0, var0.q);
            var29.setIndexBuffer(var0.i, class_5595.field_27373);
            if (var24) {
               var29.setPipeline(V);
               RenderSystem.bindDefaultUniforms(var29);
               int var40 = -30146100 - -27771;
               var29.setUniform("DynamicTransforms", var7);
               int var41 = -30146100 - -27774;
               var29.bindTexture("SceneDepth", var6, var28);
               int var42 = -30146100 - -27803;
               var29.setUniform("GarageFrame", a);

               for (MountCouldNotLoadVehicle.Inner_g var31 : var0.f) {
                  MountCouldNotLoadVehicle.Inner_b var32 = var0.g.B.get(var31.material());
                  int var43 = -30146100 - -27767;
                  var29.setUniform("GarageMaterial", var0.j((char)var20, var21, (short)var22, var31.material()));
                  int var44 = -30146100 - -27779;
                  var29.bindTexture("BaseTex", var0.Q(var18, var32.texBase(), o), d);
                  var29.drawIndexed(var31.baseVertex(), var31.firstIndex(), var31.indexCount(), 1);
                  dev.purxiy.features.mount.MountDrawn.drawn(false);
               }
            }

            for (int var37 = 0; var37 < 2; var37++) {
               List var38 = var37 == 0 ? var0.f : var0.I;
               if (!var38.isEmpty()) {
                  var29.setPipeline(var37 == 0 ? var25 : var26);
                  if (var8 == null) {
                     RenderSystem.bindDefaultUniforms(var29);
                     int var45 = -30146100 - -27771;
                     int var58 = -30146100 - -6514;
                     int var71 = (int)var10;
                     var29.setUniform("DynamicTransforms", var7);
                     int var46 = -30146100 - -27774;
                     var58 = 30146100 - 19906;
                     var71 = (int)var10;
                     var29.bindTexture("SceneDepth", var6, var28);
                  } else {
                     int var47 = -30146100 - -27784;
                     int var60 = 30146100 - 6669;
                     int var73 = (int)var10;
                     var29.setUniform("StudioCamera", var8);
                  }

                  int var48 = -30146100 - -27803;
                  int var61 = -30146100 - -21689;
                  int var74 = (int)var10;
                  var29.setUniform("GarageFrame", a);
                  int var49 = -30146100 - -27778;
                  var61 = 30146100 - 15404;
                  var74 = (int)var10;
                  var29.bindTexture("Env", var3.view(), var3.sampler());

                  for (MountCouldNotLoadVehicle.Inner_g var33 : (List<MountCouldNotLoadVehicle.Inner_g>)var38) {
                     MountCouldNotLoadVehicle.Inner_b var34 = var0.g.B.get(var33.material());
                     int var50 = -30146100 - -27767;
                     var61 = -30146100 - -30169;
                     var74 = (int)var10;
                     var29.setUniform("GarageMaterial", var0.j((char)var20, var21, (short)var22, var33.material()));
                     int var51 = -30146100 - -27779;
                     var61 = 30146100 - 10896;
                     var74 = (int)var10;
                     var29.bindTexture("BaseTex", var0.Q(var18, var34.texBase(), o), d);
                     int var52 = -30146100 - -27775;
                     var61 = -30146100 - -20916;
                     var74 = (int)var10;
                     if (var37 == 0) {
                        var29.bindTexture("MrTex", var0.Q(var18, var34.texMr(), o), d);
                     }
                     int var53 = -30146100 - -27785;
                     var61 = -30146100 - -21401;
                     var74 = (int)var10;
                     var29.bindTexture("NormalTex", var0.Q(var18, var34.texNormal(), S), d);
                     var29.drawIndexed(var33.baseVertex(), var33.firstIndex(), var33.indexCount(), 1);
                     dev.purxiy.features.mount.MountDrawn.drawn(false);
                  }
               }
            }
         } catch (Throwable var36) {
            if (var29 != null) {
               try {
                  var29.close();
               } catch (Throwable var35) {
                  var36.addSuppressed(var35);
               }
            }

            throw var36;
         }

         if (var29 != null) {
            var29.close();
         }
      }
   }

   public static void close() {
      boolean var3 = false;
      for (MountPipeline3.Inner_k var1 : Q.values()) {
         var1.close();
      }

      Q.clear();

      for (CompletableFuture _f_var3 : P.values()) {
         if (_f_var3.isDone() && !_f_var3.isCompletedExceptionally() && !_f_var3.isCancelled()) {
            ((MountCouldNotLoadVehicle)_f_var3.join()).releaseCpu();
         }
      }

      P.clear();
      u.clear();
      if (a != null) {
         a.close();
      }

      if (l != null) {
         MemoryUtil.memFree(l);
      }

      a = null;
      l = null;
      if (o != null) {
         o.close();
      }

      if (S != null) {
         S.close();
      }

      if (q != null) {
         q.close();
      }

      if (k != null) {
         k.close();
      }

      k = null;
      q = null;
      S = null;
      o = null;
      if (d != null) {
         d.close();
      }

      d = null;
   }

   public static Vector3f linear(int var0, Vector3f var1) {
      return var1.set(
         (float)Math.pow((double)((float)(var0 >> 16 & 0xFF) / 255.0F), 2.2),
         (float)Math.pow((double)((float)(var0 >> 8 & 0xFF) / 255.0F), 2.2),
         (float)Math.pow((double)((float)(var0 & 0xFF) / 255.0F), 2.2)
      );
   }

   public static Matrix4f[] newParts() {
      Matrix4f[] var0 = new Matrix4f[24];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = new Matrix4f();
      }

      return var0;
   }

   public static Vector4f vec4(float var0, float var1, float var2, float var3) {
      return new Vector4f(var0, var1, var2, var3);
   }

   public static void releasePipelines() {
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(V);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(b);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(B);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(R);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(W);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Y);
   }
   static {
      long var13 = 79971500534461L;
      long var15 = var13 ^ 5346042653224L;
      long var17 = var13 ^ 61634426178913L;
      String[] var11 = new String[38];
      int var9 = 0;
      String var8 = "p\u007f\u0014*þ\u000e\u009f\u0094ÞéÂ\u0005ë\u009dìkB\u008f\u0005¬\u0014Ä\u001e@7\u001føòª\u001eu4ê¾B\u0083÷ÌYÊ\u001a\tåÜ¹#(Øi\n\u008a\u0003Ù¢P\u0011ú³\r\u0016-ös[\u0012$Gø=\u0018êíâ\u0006¤Ä\bUõ9\u000bCì{Å\u0015\u0092S}º'§\nµÚ\u001am\u00adZlb1ª\u0005µìö\u0093:\f\u00ad\u008f-8U\u0090ÄbAVí¶\fù¥\u0083}\u00808bq\u000bö\u00844\u0003æT·\u0007·\u0016\u007f½ä\u000bO\u001a\u008a\u008b\u0089\u0085&®Õ`ú,¨Á-'ñJ\u0086Õ\u0007Ç\u0001&ðÛ\u0014\u0095\u000e\u0007\u0097Í\u0089 \t§\u001ce[s\u0089#l\u000bë\u001fðSOÔ7öËu\u0006\u001b\u0012ã¼\nÇñ\u0002\u008aÍ\u000fEZ\u0094e/y¸©Í\u0098Ú#YI¤\\Ì\n v¸øùèæ4``\nw\u0004ðAf^Ð«\u0012¿\u0006d\u001e\u009f\u009b\u0089Y\u001f\u0017G:\u001cP\u009d\u001b7'Ë\u009f`ËÒF\u0010B»µ¦E\n~\u0013\u000ekQþÒMó\fr¿ò>®P§|³W\u0093\u0000\t\u0005M¥\u0011«\u009e\u0019Â\u0084\u0003©\u008a,\n]FÇ&¨UnÅ&\u0096\u0010ra°ZFû2ËË'\u0085_\u008cÅ,m\u000bÒa×\u009c«-«ÉX\u0092t\u0005Á>xÉë\n\u009dúv^k\u009f¥\u0000 Ú\u000eÈYÁß/åô\tÞ\u0001,d½\u0093\u0007ã\u009eõ¬µ)e\u0011OB»(û1©£I;,\u001bPdGbW\u000bÞÿö\u0084Ç¨@;æÆ£\ná\u001aùB\u009a\u001c\u009bpçÔ\u0014Ëî¡)#;uÒîz*\u000b}~ûaÙ°(.";
      int var10 = "p\u007f\u0014*þ\u000e\u009f\u0094ÞéÂ\u0005ë\u009dìkB\u008f\u0005¬\u0014Ä\u001e@7\u001føòª\u001eu4ê¾B\u0083÷ÌYÊ\u001a\tåÜ¹#(Øi\n\u008a\u0003Ù¢P\u0011ú³\r\u0016-ös[\u0012$Gø=\u0018êíâ\u0006¤Ä\bUõ9\u000bCì{Å\u0015\u0092S}º'§\nµÚ\u001am\u00adZlb1ª\u0005µìö\u0093:\f\u00ad\u008f-8U\u0090ÄbAVí¶\fù¥\u0083}\u00808bq\u000bö\u00844\u0003æT·\u0007·\u0016\u007f½ä\u000bO\u001a\u008a\u008b\u0089\u0085&®Õ`ú,¨Á-'ñJ\u0086Õ\u0007Ç\u0001&ðÛ\u0014\u0095\u000e\u0007\u0097Í\u0089 \t§\u001ce[s\u0089#l\u000bë\u001fðSOÔ7öËu\u0006\u001b\u0012ã¼\nÇñ\u0002\u008aÍ\u000fEZ\u0094e/y¸©Í\u0098Ú#YI¤\\Ì\n v¸øùèæ4``\nw\u0004ðAf^Ð«\u0012¿\u0006d\u001e\u009f\u009b\u0089Y\u001f\u0017G:\u001cP\u009d\u001b7'Ë\u009f`ËÒF\u0010B»µ¦E\n~\u0013\u000ekQþÒMó\fr¿ò>®P§|³W\u0093\u0000\t\u0005M¥\u0011«\u009e\u0019Â\u0084\u0003©\u008a,\n]FÇ&¨UnÅ&\u0096\u0010ra°ZFû2ËË'\u0085_\u008cÅ,m\u000bÒa×\u009c«-«ÉX\u0092t\u0005Á>xÉë\n\u009dúv^k\u009f¥\u0000 Ú\u000eÈYÁß/åô\tÞ\u0001,d½\u0093\u0007ã\u009eõ¬µ)e\u0011OB»(û1©£I;,\u001bPdGbW\u000bÞÿö\u0084Ç¨@;æÆ£\ná\u001aùB\u009a\u001c\u009bpçÔ\u0014Ëî¡)#;uÒîz*\u000b}~ûaÙ°(."
         .length();
      char var7 = 5;
      int var21 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var21, var21 + var7);
         int var10001 = -1;

         while (true) {
            char[] var73;
            label65: {
               char[] var42 = var10000.toCharArray();
               int var10003 = var42.length;
               int var12 = 0;
               var73 = var42;
               int _vf_len_1 = var10003;
               char[] var99;
               int var10004;
               if (var10003 <= 1) {
                  var99 = var42;
                  var10004 = var12;
               } else {
                  var73 = var42;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var99 = var42;
                  var10004 = var12;
               }

               while (true) {
                  var99[var10004] = (char)(var99[var10004] ^ switch (var12 % 7) {
                     case 0 -> 95;
                     case 1 -> 43;
                     case 2 -> 27;
                     case 3 -> 50;
                     case 4 -> 33;
                     case 5 -> 86;
                     default -> 81;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var99 = var73;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var99 = var73;
                     var10004 = var12;
                  }
               }
            }

            String var106 = new String(var73).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var106;
                  if ((var21 += var7) >= var10) {
                     c = var11;
                     e = new String[38];
                     long[] var4 = new long[9];
                     int var1 = 0;
                     String var2 = "¬\u0013\u0086û\u0087µþO¸\u0013\u0089ð×\u00ad\u0014åÚ#7\u0004'0^L\u0017sM\u0096d\u0088G\u001aôÊ&<ý¥¦ì ×/\u0099üAÏ\u0088ZÍ\u009eÜc\u0096ò®";
                     int var3 = "¬\u0013\u0086û\u0087µþO¸\u0013\u0089ð×\u00ad\u0014åÚ#7\u0004'0^L\u0017sM\u0096d\u0088G\u001aôÊ&<ý¥¦ì ×/\u0099üAÏ\u0088ZÍ\u009eÜc\u0096ò®"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var49 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var49, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var23 = var4;
                        var49 = var1++;
                        long var79 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var107 = -1;

                        while (true) {
                           long var121 = var79 ^ var13;
                           switch (var107) {
                              case 0:
                                 var23[var49] = var121;
                                 if (var0 >= var3) {
                                    h = var4;
                                    i = new Integer[9];
                                    short var24 = 25538;
                                    J = 3;
                                    short var25 = 1485;
                                    f = 64;
                                    short var26 = 22612;
                                    g = 1712;
                                    long var81 = 79971500534797L ^ var13;
                                    int var55 = -1;
                                    j = var81;
                                    Builder var27 = RenderPipeline.builder(new Snippet[0]);
                                    var55 = 790483170 + 17209;
                                    int var82 = 790483170 + 15899;
                                    int var109 = (int)var13;
                                    Builder var28 = var27.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/garage_depth_first"));
                                    var55 = 790483170 + 17208;
                                    int var83 = -790483170 + -30188;
                                    int var110 = (int)var13;
                                    Builder var29 = var28.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage"));
                                    var55 = 790483170 + 17199;
                                    int var84 = 790483170 + 15854;
                                    int var111 = (int)var13;
                                    Builder var30 = var29.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage"));
                                    var55 = 790483170 + 17201;
                                    int var85 = 790483170 + 22586;
                                    int var112 = (int)var13;
                                    Builder var31 = var30.withShaderDefine("DEPTH_ONLY");
                                    var55 = 790483170 + 17225;
                                    int var86 = -790483170 + -((char)-21609);
                                    int var113 = (int)var13;
                                    Builder var32 = var31.withUniform("GarageFrame", class_10789.field_60031);
                                    var55 = 790483170 + 17187;
                                    int var87 = 790483170 + (char)-28203;
                                    int var114 = (int)var13;
                                    Builder var33 = var32.withUniform("GarageMaterial", class_10789.field_60031);
                                    var55 = 790483170 + 17224;
                                    int var88 = -790483170 + -22036;
                                    int var115 = (int)var13;
                                    Builder var34 = var33.withUniform("DynamicTransforms", class_10789.field_60031);
                                    var55 = 790483170 + 17222;
                                    int var89 = -790483170 + -((char)-26679);
                                    int var116 = (int)var13;
                                    Builder var35 = var34.withUniform("Projection", class_10789.field_60031);
                                    var55 = 790483170 + 17203;
                                    int var90 = 790483170 + (char)-30530;
                                    int var117 = (int)var13;
                                    Builder var36 = var35.withSampler("BaseTex");
                                    var55 = 790483170 + 17206;
                                    int var91 = -790483170 + -25771;
                                    int var118 = (int)var13;
                                    V = var36.withSampler("SceneDepth")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withColorWrite(false)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    int var37 = 790483170 + 17212;
                                    var55 = -790483170 + -18488;
                                    int var92 = (int)var13;
                                    b = a("opaque", false, var17, false);
                                    var55 = 790483170 + 17195;
                                    int var93 = -790483170 + -28594;
                                    int var119 = (int)var13;
                                    B = r(var15, "opaque_seen", false, false, true);
                                    int var38 = 790483170 + 17192;
                                    var55 = 790483170 + 31593;
                                    int var94 = (int)var13;
                                    R = a("glass", true, var17, false);
                                    int var39 = 790483170 + 17228;
                                    var55 = 790483170 + 13713;
                                    int var95 = (int)var13;
                                    W = a("studio_opaque", false, var17, true);
                                    int var40 = 790483170 + 17182;
                                    var55 = 790483170 + 19448;
                                    int var96 = (int)var13;
                                    Y = a("studio_glass", true, var17, true);
                                    Q = new LinkedHashMap<>();
                                    P = new LinkedHashMap<>();
                                    u = new LinkedHashMap<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var23[var49] = var121;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0083ôæ\u0013¨¾\u008eAå\u0001Éïàz\r.";
                                 var3 = "\u0083ôæ\u0013¨¾\u008eAå\u0001Éïàz\r.".length();
                                 var0 = 0;
                           }

                           int var51 = var0;
                           var0 += 8;
                           var5 = var2.substring(var51, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var23 = var4;
                           var49 = var1++;
                           var79 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var107 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var21);
                  break;
               default:
                  var11[var9++] = var106;
                  if ((var21 += var7) < var10) {
                     var7 = var8.charAt(var21);
                     continue label70;
                  }

                  var8 = "#²ü\u009fod\u0083ôµ\u008dîË÷\u000b\u0017oÏ\u0096àê¤szÏ0";
                  var10 = "#²ü\u009fod\u0083ôµ\u008dîË÷\u000b\u0017oÏ\u0096àê¤szÏ0".length();
                  var7 = '\r';
                  var21 = -1;
            }

            var10000 = var8.substring(++var21, var21 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -16713) & 65535;
      if (e[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 47;
            case 1 -> 196;
            case 2 -> 91;
            case 3 -> 198;
            case 4 -> 140;
            case 5 -> 69;
            case 6 -> 187;
            case 7 -> 98;
            case 8 -> 153;
            case 9 -> 53;
            case 10 -> 78;
            case 11 -> 71;
            case 12 -> 154;
            case 13 -> 25;
            case 14 -> 36;
            case 15 -> 118;
            case 16 -> 99;
            case 17 -> 248;
            case 18 -> 123;
            case 19 -> 54;
            case 20 -> 204;
            case 21 -> 158;
            case 22 -> 233;
            case 23 -> 119;
            case 24 -> 125;
            case 25 -> 38;
            case 26 -> 29;
            case 27 -> 210;
            case 28 -> 94;
            case 29 -> 255;
            case 30 -> 117;
            case 31 -> 90;
            case 32 -> 57;
            case 33 -> 146;
            case 34 -> 46;
            case 35 -> 239;
            case 36 -> 199;
            case 37 -> 172;
            case 38 -> 22;
            case 39 -> 247;
            case 40 -> 10;
            case 41 -> 211;
            case 42 -> 17;
            case 43 -> 218;
            case 44 -> 166;
            case 45 -> 84;
            case 46 -> 80;
            case 47 -> 174;
            case 48 -> 152;
            case 49 -> 205;
            case 50 -> 23;
            case 51 -> 112;
            case 52 -> 73;
            case 53 -> 149;
            case 54 -> 181;
            case 55 -> 180;
            case 56 -> 203;
            case 57 -> 224;
            case 58 -> 93;
            case 59 -> 7;
            case 60 -> 82;
            case 61 -> 39;
            case 62 -> 63;
            case 63 -> 19;
            case 64 -> 35;
            case 65 -> 162;
            case 66 -> 87;
            case 67 -> 208;
            case 68 -> 231;
            case 69 -> 130;
            case 70 -> 138;
            case 71 -> 171;
            case 72 -> 97;
            case 73 -> 28;
            case 74 -> 156;
            case 75 -> 2;
            case 76 -> 170;
            case 77 -> 3;
            case 78 -> 113;
            case 79 -> 207;
            case 80 -> 215;
            case 81 -> 41;
            case 82 -> 242;
            case 83 -> 178;
            case 84 -> 132;
            case 85 -> 155;
            case 86 -> 55;
            case 87 -> 163;
            case 88 -> 235;
            case 89 -> 141;
            case 90 -> 124;
            case 91 -> 246;
            case 92 -> 245;
            case 93 -> 61;
            case 94 -> 58;
            case 95 -> 68;
            case 96 -> 209;
            case 97 -> 236;
            case 98 -> 92;
            case 99 -> 74;
            case 100 -> 33;
            case 101 -> 16;
            case 102 -> 24;
            case 103 -> 160;
            case 104 -> 251;
            case 105 -> 143;
            case 106 -> 252;
            case 107 -> 9;
            case 108 -> 14;
            case 109 -> 105;
            case 110 -> 37;
            case 111 -> 176;
            case 112 -> 243;
            case 113 -> 216;
            case 114 -> 188;
            case 115 -> 200;
            case 116 -> 183;
            case 117 -> 32;
            case 118 -> 95;
            case 119 -> 213;
            case 120 -> 77;
            case 121 -> 13;
            case 122 -> 212;
            case 123 -> 26;
            case 124 -> 191;
            case 125 -> 56;
            case 126 -> 103;
            case 127 -> 164;
            case 128 -> 238;
            case 129 -> 116;
            case 130 -> 161;
            case 131 -> 202;
            case 132 -> 159;
            case 133 -> 43;
            case 134 -> 76;
            case 135 -> 189;
            case 136 -> 66;
            case 137 -> 175;
            case 138 -> 42;
            case 139 -> 193;
            case 140 -> 129;
            case 141 -> 127;
            case 142 -> 62;
            case 143 -> 165;
            case 144 -> 110;
            case 145 -> 85;
            case 146 -> 122;
            case 147 -> 225;
            case 148 -> 12;
            case 149 -> 101;
            case 150 -> 228;
            case 151 -> 185;
            case 152 -> 254;
            case 153 -> 8;
            case 154 -> 96;
            case 155 -> 144;
            case 156 -> 147;
            case 157 -> 169;
            case 158 -> 192;
            case 159 -> 168;
            case 160 -> 15;
            case 161 -> 0;
            case 162 -> 70;
            case 163 -> 109;
            case 164 -> 114;
            case 165 -> 234;
            case 166 -> 142;
            case 167 -> 100;
            case 168 -> 177;
            case 169 -> 241;
            case 170 -> 137;
            case 171 -> 139;
            case 172 -> 145;
            case 173 -> 111;
            case 174 -> 190;
            case 175 -> 223;
            case 176 -> 222;
            case 177 -> 126;
            case 178 -> 133;
            case 179 -> 27;
            case 180 -> 184;
            case 181 -> 120;
            case 182 -> 107;
            case 183 -> 79;
            case 184 -> 49;
            case 185 -> 1;
            case 186 -> 134;
            case 187 -> 150;
            case 188 -> 31;
            case 189 -> 102;
            case 190 -> 250;
            case 191 -> 115;
            case 192 -> 201;
            case 193 -> 195;
            case 194 -> 45;
            case 195 -> 50;
            case 196 -> 30;
            case 197 -> 81;
            case 198 -> 194;
            case 199 -> 186;
            case 200 -> 179;
            case 201 -> 48;
            case 202 -> 221;
            case 203 -> 240;
            case 204 -> 51;
            case 205 -> 182;
            case 206 -> 106;
            case 207 -> 173;
            case 208 -> 44;
            case 209 -> 104;
            case 210 -> 83;
            case 211 -> 229;
            case 212 -> 88;
            case 213 -> 4;
            case 214 -> 217;
            case 215 -> 253;
            case 216 -> 52;
            case 217 -> 197;
            case 218 -> 151;
            case 219 -> 249;
            case 220 -> 148;
            case 221 -> 86;
            case 222 -> 67;
            case 223 -> 11;
            case 224 -> 237;
            case 225 -> 219;
            case 226 -> 135;
            case 227 -> 108;
            case 228 -> 65;
            case 229 -> 18;
            case 230 -> 64;
            case 231 -> 128;
            case 232 -> 167;
            case 233 -> 21;
            case 234 -> 206;
            case 235 -> 20;
            case 236 -> 214;
            case 237 -> 89;
            case 238 -> 75;
            case 239 -> 131;
            case 240 -> 40;
            case 241 -> 226;
            case 242 -> 230;
            case 243 -> 227;
            case 244 -> 60;
            case 245 -> 136;
            case 246 -> 244;
            case 247 -> 59;
            case 248 -> 121;
            case 249 -> 220;
            case 250 -> 232;
            case 251 -> 72;
            case 252 -> 6;
            case 253 -> 157;
            case 254 -> 5;
            default -> 34;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15316;
      if (i[var3] == null) {
         i[var3] = (int)(h[var3] ^ var1);
      }

      return i[var3];
   }

   public static final class Inner_k {
      public final MountCouldNotLoadVehicle g;
      private final GpuBuffer q;
      private final GpuBuffer i;
      private final GpuBuffer K;
      private final GpuTexture[] y;
      private final GpuTextureView[] j;
      private final int m;
      private final List<MountCouldNotLoadVehicle.Inner_g> f;
      private final List<MountCouldNotLoadVehicle.Inner_g> I;
      private static final String[] a;
      private static final String[] b;
      private static final long c;

      Inner_k(MountCouldNotLoadVehicle var1) {
         super();

         int var0 = 0;
         int var2x = 0;
         long var2 = 14183961393079L;
         long var4 = var2 ^ 52628955057861L;
         long var6 = var2 ^ 135408682817624L;
         long var10001 = var2 ^ 51826546504585L;
         int var8 = (int)((var2 ^ 51826546504585L) >>> 48);
         int var9 = (int)((var2 ^ 51826546504585L) << 16 >>> 32);
         int var10 = (int)(var10001 << 48 >>> 48);
         long var11 = var2 ^ 4178015780348L;

         this.f = new ArrayList<>();
         this.I = new ArrayList<>();
         this.g = var1;
         GpuDevice var13 = RenderSystem.getDevice();
         this.q = var13.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000 = -674224080 - -((char)-8084);
            int var10001x = -674224080 - -((char)-9157);
            int var10002 = (int)var4;
            return "Purxiy vehicle vertices";
         }), 32, var1.X);
         this.i = var13.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000 = 1065992310 + (char)-8819;
            int var10001x = -1066123380 - -((char)-13356);
            int var10002 = (int)var6;
            return "Purxiy vehicle indices";
         }), 64, var1.I);
         CommandEncoder var14 = var13.createCommandEncoder();
         this.y = new GpuTexture[var1.L.size()];
         this.j = new GpuTextureView[var1.L.size()];

         for (int var15 = 0; var15 < this.y.length; var15++) {
            MountCouldNotLoadVehicle.Inner_t var16 = var1.L.get(var15);
            this.y[var15] = var13.createTexture(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000 = -1327476960 + -((char)-27780);
               int var10001x = 1327476960 + (char)-25420;
               int var10002 = (int)var11;
               return "Purxiy vehicle texture";
            }), 5, TextureFormat.RGBA8, var16.r, var16.A, 1, var16.O.length);
            int var17 = var16.r;
            int var18 = var16.A;

            for (int var19 = 0; var19 < var16.O.length; var19++) {
               var14.writeToTexture(this.y[var15], var16.O[var19], class_1012.field_4997, var19, 0, 0, 0, var17, var18);
               var17 = Math.max(1, var17 >> 1);
               var18 = Math.max(1, var18 >> 1);
            }

            this.j[var15] = var13.createTextureView(this.y[var15]);
         }

         int var23 = Math.max(1, var13.getUniformOffsetAlignment());
         this.m = (64 + var23 - 1) / var23 * var23;
         ByteBuffer var24 = MemoryUtil.memAlloc(this.m * var1.B.size());

         try {
            for (int var25 = 0; var25 < var1.B.size(); var25++) {
               MountCouldNotLoadVehicle.Inner_b var27 = var1.B.get(var25);
               var24.position(var25 * this.m);
               var24.limit(var24.position() + 64);
               Std140Builder.intoBuffer(var24.slice().order(ByteOrder.nativeOrder()))
                  .putVec4(var27.base()[0], var27.base()[1], var27.base()[2], var27.base().length > 3 ? var27.base()[3] : 1.0F)
                  .putVec4(var27.metal(), var27.rough(), var27.coat(), var27.normalScale())
                  .putVec4(var27.emissive()[0], var27.emissive()[1], var27.emissive()[2], var27.gain())
                  .putVec4((float)var27.cls(), var27.tint(), (float)var27.alpha(), var27.cutoff());
               var24.limit(var24.capacity());
            }

            var24.position(0);
            this.K = var13.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               long var3 = (long)var8 << 48 | (long)var9 << 32 >>> 16 | (long)var10 << 48 >>> 48;
               return a(-1155644190 + -3855, 1155644190 - 6633, (int)var3);
            }), 128, var24);
         } finally {
            MemoryUtil.memFree(var24);
         }

         for (MountCouldNotLoadVehicle.Inner_g var28 : var1.P) {
            (var1.B.get(var28.material()).alpha() == 2 ? this.I : this.f).add(var28);
         }

         var1.releaseCpu();
      }

      void close() {
         this.q.close();
         this.i.close();
         this.K.close();

         for (GpuTextureView var4 : this.j) {
            var4.close();
         }

         for (GpuTexture var8 : this.y) {
            var8.close();
         }
      }

      private GpuBufferSlice j(char var1, int var2, short var3, int var4) {
         long var5 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
         return this.K.slice((long)(var4 * this.m), c);
      }

      private GpuTextureView Q(long var1, int var3, GpuTextureView var4) {
         return var3 >= 0 ? this.j[var3] : var4;
      }

      GpuTextureView groundView() {
         return this.j[this.g.k];
      }
      static {
         _vf_static: {
         String[] var7 = new String[4];
         int var5 = 0;
         String var4 = "P\u0007(¾ÐÜ$H\u0017Ó¿üÚ¯i\u0087m-ç+\u0087ê\u0018^\u0086é\u008eèÚ#\u0088÷Ë£ÿYÏ\u0019\u008fl¸%\u009a^ý1\u008b";
         int var6 = "P\u0007(¾ÐÜ$H\u0017Ó¿üÚ¯i\u0087m-ç+\u0087ê\u0018^\u0086é\u008eèÚ#\u0088÷Ë£ÿYÏ\u0019\u008fl¸%\u009a^ý1\u008b".length();
         char var3 = 22;
         int var10 = -1;

         label52:
         while (true) {
            String var10000 = var4.substring(++var10, var10 + var3);
            int var10001 = -1;

            while (true) {
               char[] var23;
               label47: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var8 = 0;
                  var23 = var13;
                  int _vf_len_2 = var10003;
                  char[] var32;
                  int var10004;
                  if (var10003 <= 1) {
                     var32 = var13;
                     var10004 = var8;
                  } else {
                     var23 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var8) {
                        break label47;
                     }

                     var32 = var13;
                     var10004 = var8;
                  }

                  while (true) {
                     var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                        case 0 -> 58;
                        case 1 -> 61;
                        case 2 -> 77;
                        case 3 -> 90;
                        case 4 -> 41;
                        case 5 -> 78;
                        default -> 127;
                     });
                     var8++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var32 = var23;
                     } else {
                        if (_vf_len_2 <= var8) {
                           break;
                        }

                        var32 = var23;
                        var10004 = var8;
                     }
                  }
               }

               String var39 = new String(var23).intern();
               switch (var10001) {
                  case 0:
                     var7[var5++] = var39;
                     if ((var10 += var3) >= var6) {
                        a = var7;
                        b = new String[4];
                        long var0 = 96994132382434L;
                        long var29 = 96994132382370L ^ var0;
                        byte var20 = -1;
                        c = var29;
                        break _vf_static;
                     }

                     var3 = var4.charAt(var10);
                     break;
                  default:
                     var7[var5++] = var39;
                     if ((var10 += var3) < var6) {
                        var3 = var4.charAt(var10);
                        continue label52;
                     }

                     var4 = "°¶4\u0088S\u001aT\u0090\u0019È~\u009fâÃn\u0015\u0086\u0095íâ~\u008ea\u0016IC\u000b6´Í¨j\u0086\u0097\u008dt\u009c¾¡¸\u007fhÒ\n\u0088\f";
                     var6 = "°¶4\u0088S\u001aT\u0090\u0019È~\u009fâÃn\u0015\u0086\u0095íâ~\u008ea\u0016IC\u000b6´Í¨j\u0086\u0097\u008dt\u009c¾¡¸\u007fhÒ\n\u0088\f"
                        .length();
                     var3 = 23;
                     var10 = -1;
               }

               var10000 = var4.substring(++var10, var10 + var3);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 12780) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 44;
               case 1 -> 77;
               case 2 -> 67;
               case 3 -> 240;
               case 4 -> 12;
               case 5 -> 88;
               case 6 -> 83;
               case 7 -> 122;
               case 8 -> 167;
               case 9 -> 145;
               case 10 -> 218;
               case 11 -> 16;
               case 12 -> 197;
               case 13 -> 248;
               case 14 -> 111;
               case 15 -> 120;
               case 16 -> 62;
               case 17 -> 11;
               case 18 -> 221;
               case 19 -> 147;
               case 20 -> 133;
               case 21 -> 179;
               case 22 -> 27;
               case 23 -> 15;
               case 24 -> 152;
               case 25 -> 38;
               case 26 -> 119;
               case 27 -> 5;
               case 28 -> 132;
               case 29 -> 31;
               case 30 -> 214;
               case 31 -> 160;
               case 32 -> 192;
               case 33 -> 52;
               case 34 -> 134;
               case 35 -> 121;
               case 36 -> 23;
               case 37 -> 246;
               case 38 -> 81;
               case 39 -> 125;
               case 40 -> 72;
               case 41 -> 212;
               case 42 -> 151;
               case 43 -> 157;
               case 44 -> 186;
               case 45 -> 216;
               case 46 -> 25;
               case 47 -> 115;
               case 48 -> 78;
               case 49 -> 177;
               case 50 -> 32;
               case 51 -> 96;
               case 52 -> 129;
               case 53 -> 241;
               case 54 -> 24;
               case 55 -> 198;
               case 56 -> 87;
               case 57 -> 41;
               case 58 -> 61;
               case 59 -> 89;
               case 60 -> 39;
               case 61 -> 9;
               case 62 -> 49;
               case 63 -> 171;
               case 64 -> 110;
               case 65 -> 175;
               case 66 -> 195;
               case 67 -> 82;
               case 68 -> 253;
               case 69 -> 164;
               case 70 -> 90;
               case 71 -> 140;
               case 72 -> 17;
               case 73 -> 158;
               case 74 -> 213;
               case 75 -> 172;
               case 76 -> 169;
               case 77 -> 130;
               case 78 -> 219;
               case 79 -> 189;
               case 80 -> 34;
               case 81 -> 59;
               case 82 -> 225;
               case 83 -> 144;
               case 84 -> 100;
               case 85 -> 84;
               case 86 -> 98;
               case 87 -> 173;
               case 88 -> 86;
               case 89 -> 73;
               case 90 -> 7;
               case 91 -> 79;
               case 92 -> 245;
               case 93 -> 247;
               case 94 -> 242;
               case 95 -> 203;
               case 96 -> 182;
               case 97 -> 97;
               case 98 -> 37;
               case 99 -> 101;
               case 100 -> 215;
               case 101 -> 74;
               case 102 -> 168;
               case 103 -> 181;
               case 104 -> 210;
               case 105 -> 234;
               case 106 -> 85;
               case 107 -> 112;
               case 108 -> 47;
               case 109 -> 161;
               case 110 -> 103;
               case 111 -> 124;
               case 112 -> 229;
               case 113 -> 109;
               case 114 -> 239;
               case 115 -> 188;
               case 116 -> 232;
               case 117 -> 54;
               case 118 -> 48;
               case 119 -> 45;
               case 120 -> 127;
               case 121 -> 231;
               case 122 -> 224;
               case 123 -> 131;
               case 124 -> 33;
               case 125 -> 51;
               case 126 -> 35;
               case 127 -> 104;
               case 128 -> 4;
               case 129 -> 40;
               case 130 -> 155;
               case 131 -> 174;
               case 132 -> 13;
               case 133 -> 6;
               case 134 -> 43;
               case 135 -> 204;
               case 136 -> 80;
               case 137 -> 209;
               case 138 -> 63;
               case 139 -> 3;
               case 140 -> 148;
               case 141 -> 116;
               case 142 -> 230;
               case 143 -> 163;
               case 144 -> 22;
               case 145 -> 220;
               case 146 -> 194;
               case 147 -> 0;
               case 148 -> 153;
               case 149 -> 99;
               case 150 -> 69;
               case 151 -> 114;
               case 152 -> 146;
               case 153 -> 28;
               case 154 -> 154;
               case 155 -> 187;
               case 156 -> 193;
               case 157 -> 228;
               case 158 -> 118;
               case 159 -> 56;
               case 160 -> 36;
               case 161 -> 202;
               case 162 -> 66;
               case 163 -> 205;
               case 164 -> 211;
               case 165 -> 156;
               case 166 -> 176;
               case 167 -> 207;
               case 168 -> 226;
               case 169 -> 108;
               case 170 -> 217;
               case 171 -> 233;
               case 172 -> 227;
               case 173 -> 50;
               case 174 -> 222;
               case 175 -> 162;
               case 176 -> 143;
               case 177 -> 53;
               case 178 -> 136;
               case 179 -> 250;
               case 180 -> 196;
               case 181 -> 19;
               case 182 -> 137;
               case 183 -> 2;
               case 184 -> 14;
               case 185 -> 223;
               case 186 -> 199;
               case 187 -> 68;
               case 188 -> 105;
               case 189 -> 42;
               case 190 -> 92;
               case 191 -> 178;
               case 192 -> 142;
               case 193 -> 249;
               case 194 -> 58;
               case 195 -> 75;
               case 196 -> 113;
               case 197 -> 46;
               case 198 -> 18;
               case 199 -> 70;
               case 200 -> 201;
               case 201 -> 117;
               case 202 -> 128;
               case 203 -> 165;
               case 204 -> 244;
               case 205 -> 138;
               case 206 -> 184;
               case 207 -> 183;
               case 208 -> 252;
               case 209 -> 235;
               case 210 -> 95;
               case 211 -> 191;
               case 212 -> 237;
               case 213 -> 170;
               case 214 -> 141;
               case 215 -> 208;
               case 216 -> 106;
               case 217 -> 93;
               case 218 -> 200;
               case 219 -> 139;
               case 220 -> 166;
               case 221 -> 255;
               case 222 -> 57;
               case 223 -> 60;
               case 224 -> 65;
               case 225 -> 236;
               case 226 -> 159;
               case 227 -> 30;
               case 228 -> 91;
               case 229 -> 254;
               case 230 -> 20;
               case 231 -> 126;
               case 232 -> 64;
               case 233 -> 123;
               case 234 -> 10;
               case 235 -> 21;
               case 236 -> 102;
               case 237 -> 185;
               case 238 -> 76;
               case 239 -> 71;
               case 240 -> 251;
               case 241 -> 238;
               case 242 -> 149;
               case 243 -> 107;
               case 244 -> 94;
               case 245 -> 180;
               case 246 -> 150;
               case 247 -> 29;
               case 248 -> 1;
               case 249 -> 135;
               case 250 -> 55;
               case 251 -> 26;
               case 252 -> 190;
               case 253 -> 206;
               case 254 -> 8;
               default -> 243;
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
   }

   public static final class v {
      public final Vector3f T = new Vector3f(0.0F, 1.0F, 0.0F);
      public float z;
      public float N = 1.0F;
      public float l;
      public float y;
      public float E;
      public final Vector3f V = new Vector3f(1.0F);
      public final Vector3f b = new Vector3f(0.3F, 0.45F, 0.8F);
      public final Vector3f Y = new Vector3f(0.7F, 0.8F, 0.95F);
      public final Vector3f h = new Vector3f(0.5F);
      public final Vector3f e = new Vector3f(0.42F, 0.3F, 0.78F);
      public final Vector3f B = new Vector3f(0.75F, 0.56F, 0.97F);
      public float Q = 0.5F;
      public float S;
      public float q;
      public float j;
      public float m;
      public float C;
      public float a;
      public float f;
      public float F;
      public float W = 1.0F;
      public float c = 1.0F;
      public float w = 1.0F;
      public float D;
      public float t;
      public float I;
      public float i;
      public float u = 1.0F;
      public float v;
   }
}
