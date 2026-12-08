package dev.purxiy.features.ripple;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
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
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.OverlayTextureAccessor;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1043;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_238;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4608;
import net.minecraft.class_638;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class RipplePipeline {
   static final int M;
   static final int w;
   private static final int g;
   private static final int P;
   static final float F = 0.6F;
   static final float vG = 0.42F;
   private static final double k = 1.0;
   private static final double Z = 0.3;
   private static final double d = 8.0;
   private static final double y = 96.0;
   private static final int T;
   private static final int u;
   private static final RenderStateDataKey<RipplePipeline.Inner_v> b;
   private static final Int2ObjectOpenHashMap<RipplePipeline.Inner_c> Y;
   private static final Int2DoubleOpenHashMap W;
   private static final RippleISO88591 O;
   private static final RipplePipeline.Inner_c[] V;
   private static final float[] z;
   private static int s;
   @Nullable
   private static class_243 X;
   private static class_243 e;
   private static double a;
   private static long vX;
   private static boolean h;
   private static int m;
   private static final Matrix4f B;
   private static final Matrix4f c;
   private static double vC;
   private static double J;
   private static double H;
   private static float q;
   @Nullable
   private static GpuBufferSlice C;
   @Nullable
   private static class_638 o;
   private static long j;
   private static float U;
   private static boolean K;
   private static final float[] I;
   private static final float[] D;
   private static float vP;
   private static boolean vk;
   private static int x;
   @Nullable
   private static GpuTexture E;
   @Nullable
   private static GpuTextureView Q;
   private static int vd;
   private static int vH;
   @Nullable
   private static GpuBuffer vE;
   @Nullable
   private static GpuBuffer vf;
   @Nullable
   private static ByteBuffer S;
   private static final class_9799 l;
   @Nullable
   private static String f;
   private static double vh;
   private static boolean vx;
   private static double v;
   private static boolean A;
   @Nullable
   private static GpuQuery N;
   private static double p;
   private static double v_;
   private static int t;
   private static int G;
   private static final Set<class_10017> i;
   static RippleModule R;
   private static ModuleContext r;
   private static int L;
   private static int v4;
   public static int n;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private RipplePipeline() {
   }

   static double clock() {
      return (double)System.nanoTime() / 1.0E9;
   }

   static float life(RipplePipeline.Inner_f var0) {
      return (var0.F ? 0.42F : 0.6F) + linger() * 1.25F;
   }

   static float linger() {
      return R.q.floatValue();
   }

   private static double H(RipplePipeline.Inner_f var0, long var1, double var3) {
      boolean var5 = false;
      double var10000 = vh;
      double var10001 = 0.0;
      if (var1 >= 0L) {
         if (!(vh >= 0.0)) {
            return var3 - var0.i;
         }

         var10000 = vh;
         var10001 = (double)life(var0) - 0.001;
      }

      return Math.min(var10000, var10001);
   }

   public static void onAttack(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (R.enabled() && var1.field_1724 != null) {
         class_243 var10000;
         label15: {
            s = var0.method_5628();
            if (var1.field_1765 instanceof class_3966 var2 && var2.method_17782() == var0) {
               var10000 = var2.method_17784();
               break label15;
            }

            var10000 = null;
         }

         X = var10000;
         e = var1.field_1724.method_5828(1.0F);
         a = clock();
      }
   }

   public static void onDamage(@Nullable class_1297 var0, int var1, int var2, Optional<class_243> var3) {
      long var4 = 52082278000081L;
      long var10001 = var4 ^ 36521980266761L;
      int var6 = (int)((var4 ^ 36521980266761L) >>> 32);
      int var7 = (int)((var4 ^ 36521980266761L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var4 ^ 93255589271544L;
      class_310 var11 = class_310.method_1551();
      RippleModule var12 = R;
      if (var12.enabled() && var11.field_1687 != null && var11.field_1724 != null && var0 instanceof class_1309 var13 && !(var0 instanceof class_1531)) {
         double var14 = clock();
         boolean var16 = var1 == var11.field_1724.method_5628() && var0 != var11.field_1724;
         if (var16) {
            W.put(var0.method_5628(), var14);
         }

         int var20 = 1504552530 - 6309;
         if (var12.n.is("Your hits") && !var16) {
            return;
         }

         if ((var1 >= 0 || var2 >= 0 || !var3.isEmpty()) && !(var0.method_5858(var11.field_1724) > 9216.0)) {
            class_1297 var17 = var1 >= 0 ? var11.field_1687.method_8469(var1) : null;
            class_1297 var18 = var2 >= 0 ? var11.field_1687.method_8469(var2) : null;
            class_243 var19 = z(var13, var16, var17, var6, var7, (char)var8, var18, var3);
            if (var19 == null) {
               return;
            }

            t(var9, var13, var19, var14);
            return;
         }

         return;
      }
   }

   public static void onAnimate(@Nullable class_1297 var0, int var1) {
      RippleModule var2 = R;
      if (var2.enabled() && var0 instanceof class_1309 && (var1 == 4 || var1 == 5)) {
         class_310 var3 = class_310.method_1551();
         double var4 = clock();
         RipplePipeline.Inner_c var6 = (RipplePipeline.Inner_c)Y.get(var0.method_5628());
         RipplePipeline.Inner_f var7 = var6 == null ? null : var6.latest();
         if (var7 != null && !(var4 - var7.i > 0.3)) {
            if (var1 == 4) {
               var7.F = true;
            }

            if (var2.o.enabled()) {
               class_1309 var8 = (class_1309)var0;
               class_243 var9 = D(var7, var8.method_23317(), var8.method_23318(), var8.method_23321(), u(var8.field_6283));
               boolean var11 = var0.method_5628() == s && var4 - a < 1.0;
               class_243 var10;
               if (var11) {
                  var10 = e;
               } else {
                  class_243 var12 = var8.method_5829().method_1005();
                  var10 = var12.method_1020(var3.field_1773.method_19418().method_71156()).method_1029();
               }

               dev.purxiy.features.ripple.RippleDrawFailures.burst(
                  var9,
                  var10,
                  var8.method_5829().method_1005(),
                  var1 == 4,
                  var11 && var3.field_1724 != null ? (var3.field_1724.method_6068() == class_1306.field_6183 ? 1 : -1) : 0
               );
            }
         }
      }
   }

   public static void onEntityEvent(@Nullable class_1297 var0, byte var1) {
      RippleModule var2 = R;
      class_310 var3 = class_310.method_1551();
      if (var1 == 3 && var2.enabled() && var2.H.enabled() && var0 instanceof class_1309 var4 && var4 != var3.field_1724 && W.containsKey(var4.method_5628())) {
         double var5 = W.remove(var4.method_5628());
         if (clock() - var5 > 8.0) {
            return;
         }

         class_238 var7 = var4.method_5829();
         dev.purxiy.features.ripple.RippleDrawFailures.kill(
            var4.method_23317(),
            var7.field_1322,
            var4.method_23321(),
            (float)var7.method_17940(),
            (float)Math.max(var7.method_17939(), var7.method_17941()),
            var2.c.enabled()
         );
         return;
      }
   }

   public static boolean replacesParticles(class_1297 var0, class_2394 var1) {
      RippleModule var4 = R;
      if (var4.enabled() && var4.o.enabled() && (var1.method_10295() == class_2398.field_11205 || var1.method_10295() == class_2398.field_11208)) {
         return var4.n.is("Everyone") || var0.method_5628() == s && clock() - a < 1.0;
      } else {
         return false;
      }
   }

   public static void previewHit(class_1309 var0, class_243 var1, boolean var2) {
      long var3 = 102065635504588L;
      long var5 = var3 ^ 43270085985253L;
      class_238 var7 = var0.method_5829();
      class_243 var8 = new class_243(
         (var7.field_1323 + var7.field_1320) * 0.5, var7.field_1322 + var7.method_17940() * 0.62, (var7.field_1321 + var7.field_1324) * 0.5
      );
      class_243 var9 = var7.method_1014(0.05).method_992(var1, var8).orElse(b(var7, var1));
      double var10 = clock();
      s = var0.method_5628();
      X = var9;
      e = var8.method_1020(var1).method_1029();
      a = var10;
      t(var5, var0, var9, var10);
      if (var2) {
         onAnimate(var0, 4);
      }
   }

   public static void previewKill(class_1309 var0) {
      RippleModule var1 = R;
      if (var1.H.enabled()) {
         class_238 var2 = var0.method_5829();
         dev.purxiy.features.ripple.RippleDrawFailures.kill(
            var0.method_23317(),
            var2.field_1322,
            var0.method_23321(),
            (float)var2.method_17940(),
            (float)Math.max(var2.method_17939(), var2.method_17941()),
            var1.c.enabled()
         );
      }
   }

   static void moduleChanged() {
      clear();
   }

   public static void clear() {
      Y.clear();
      W.clear();
      dev.purxiy.features.ripple.RippleDrawFailures.clear();
      s = -1;
   }

   @Nullable
   private static class_243 z(class_1309 var0, boolean var1, @Nullable class_1297 var2, @Nullable int var3, int var4, char var5, class_1297 var6, Optional var7) {
      class_238 var25 = null;
      boolean var10;
      class_238 var11;
      Object var22 = null;
      boolean var10001;
      label105: {
         label104: {
            label103: {
               var11 = var0.method_5829();
               var10 = false;
               double var12 = clock();
               int var10000 = ((var1) ? 1 : 0);
               if (!var10) {
                  if (!var1) {
                     break label103;
                  }

                  var22 = var0;
                  var10001 = var10;
                  if (var4 < 0) {
                     break label105;
                  }

                  if (var10) {
                     break label104;
                  }

                  var10000 = var0.method_5628();
               }

               if (var10000 == s && var12 - a < 1.0) {
                  if (var10) {
                     return X;
                  }

                  if (X != null) {
                     return b(var11.method_1014(0.05), X);
                  }
               }
            }

            var22 = var6;
         }

         var10001 = var10;
      }

      label85: {
         label84:
         if (!var10001) {
            if (var22 != null) {
               var22 = var6;
               var10001 = var10;
               if (var5 <= 0) {
                  break label85;
               }

               if (var10) {
                  break label84;
               }

               if (var6 != var2) {
                  class_243 var14 = var6.method_73189();
                  class_243 var15 = var6.method_18798();
                  var22 = var15;
                  if (!var10) {
                     label61: {
                        if (var15.method_1027() > 1.0E-4) {
                           var22 = var14.method_1020(var15.method_1029().method_1021(3.0));
                           if (var10) {
                              return (class_243)var22;
                           }

                           class_243 var16 = (class_243)var22;
                           var25 = var11.method_1014(0.1);
                           if (var4 <= 0) {
                              break label61;
                           }

                           Optional var17 = var25.method_992(var16, var14.method_1019(var15.method_1029().method_1021(3.0)));
                           if (var17.isPresent()) {
                              return (class_243)var17.get();
                           }
                        }

                        var25 = var11;
                     }

                     var22 = b(var25, var14);
                  }

                  return (class_243)var22;
               }
            }

            var22 = var2;
         }

         var10001 = var10;
      }

      if (!var10001) {
         if (var22 != null) {
            class_243 var18;
            label70: {
               var18 = var2.method_33571();
               class_1297 var26 = var2;
               if (!var10) {
                  if (var2 == class_310.method_1551().field_1724) {
                     var22 = e;
                     if (!var10) {
                        var22 = e.method_1027() > 0.0 ? e : var2.method_5828(1.0F);
                     }
                     break label70;
                  }

                  var26 = var2;
               }

               var22 = var26.method_5828(1.0F);
            }

            class_243 var19 = (class_243)var22;
            Optional var20 = var11.method_1014(0.15).method_992(var18, var18.method_1019(var19.method_1021(8.0)));
            if (var20.isPresent()) {
               return b(var11, (class_243)var20.get());
            }

            class_243 var21 = new class_243(
               var18.field_1352,
               Math.clamp(var18.field_1351, var11.field_1322 + var11.method_17940() * 0.3, var11.field_1325 - var11.method_17940() * 0.15),
               var18.field_1350
            );
            return b(var11, var21);
         }

         var22 = ((Optional<class_243>)var7).map(var1x -> b(var11, var1x)).orElse(null);
      }

      return (class_243)var22;
   }

   private static class_243 b(class_238 var0, class_243 var1) {
      return new class_243(
         Math.clamp(var1.field_1352, var0.field_1323, var0.field_1320),
         Math.clamp(var1.field_1351, var0.field_1322, var0.field_1325),
         Math.clamp(var1.field_1350, var0.field_1321, var0.field_1324)
      );
   }

   private static void t(long var0, class_1309 var2, class_243 var3, double var4) {
      RipplePipeline.Inner_c var7 = (RipplePipeline.Inner_c)Y.computeIfAbsent(var2.method_5628(), RipplePipeline.Inner_c::new);
      int var10003 = var2.method_5628();
      short var10004 = 26778;
      long var10005 = 4785860579769623389L ^ var0;
      var10003 *= 31;
      short var29 = 6614;
      long var10006 = 3624072608136778258L ^ var0;
      RipplePipeline.Inner_f var8 = new RipplePipeline.Inner_f(hash(var10003 + var7.T * 7 + (int)(var4 * 1000.0)));
      float var9 = u(var2.field_6283);
      byte var6 = 0;
      double var10 = var3.field_1352 - var2.method_23317();
      double var12 = var3.field_1351 - var2.method_23318();
      double var14 = var3.field_1350 - var2.method_23321();
      float var16 = class_3532.method_15362((double)(-var9));
      float var17 = class_3532.method_15374((double)(-var9));
      var8.M = (float)(var10 * (double)var16 + var14 * (double)var17);
      var8.j = (float)var12;
      var8.W = (float)(-var10 * (double)var17 + var14 * (double)var16);
      var8.i = var4;
      class_238 var18 = var2.method_5829();
      double var19 = 0.0;
      int var21 = 0;

      while (true) {
         short var10001 = 187;
         long var10002 = 6552960040253868915L ^ var0;
         if (var21 < 8) {
            int var10000 = var6;
            if (var0 > 1L) {
               if (var6 != 0) {
                  break;
               }

               var10000 = var21 & 1;
            }

            double var22 = var10000 == 0 ? var18.field_1323 : var18.field_1320;
            double var24 = (var21 & 2) == 0 ? var18.field_1322 : var18.field_1325;
            double var26 = (var21 & 4) == 0 ? var18.field_1321 : var18.field_1324;
            var19 = Math.max(
               var19,
               Math.sqrt(
                  (var22 - var3.field_1352) * (var22 - var3.field_1352)
                     + (var24 - var3.field_1351) * (var24 - var3.field_1351)
                     + (var26 - var3.field_1350) * (var26 - var3.field_1350)
               )
            );
            var21++;
            if (var6 == 0) {
               continue;
            }
         }

         var8.A = (float)var19 * 1.05F + 0.25F;
         if (var0 >= 0L) {
            var7.add(var8);
         }
         break;
      }
   }

   private static float u(float var0) {
      return (180.0F - var0) * (float) (Math.PI / 180.0);
   }

   private static class_243 D(RipplePipeline.Inner_f var0, double var1, double var3, double var5, float var7) {
      float var8 = class_3532.method_15362((double)var7);
      float var9 = class_3532.method_15374((double)var7);
      return new class_243(
         var1 + (double)(var0.M * var8) + (double)(var0.W * var9), var3 + (double)var0.j, var5 - (double)(var0.M * var9) + (double)(var0.W * var8)
      );
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      long var4 = 108762979416093L;
      long var6 = var4 ^ 27238985010802L;
      long var10 = var4 ^ 72589453214288L;
      long var12 = (var4 ^ 88751274736919L) >>> 32;
      int var14 = (int)((var4 ^ 88751274736919L) << 32 >>> 32);
      long var15 = var4 ^ 86507751700868L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         long var17 = System.nanoTime();
         U = j != 0L && var17 - j < 500000000L ? (float)(var17 - j) / 1.0E9F : 0.0F;
         j = var17;
         vX++;
         m = 0;
         O.reset();
         class_310 var19 = class_310.method_1551();
         RippleModule var20 = R;
         if (var19.field_1687 != o) {
            o = var19.field_1687;
            clear();
         }

         l(var20.enabled(), var15);
         h = var20.enabled() && var19.field_1687 != null;
         if (!h) {
            if (!Y.isEmpty()) {
               clear();
            }

            dev.purxiy.features.ripple.RippleDrawFailures.update(0.0F);
         } else {
            L(var20, var6);
            B.set(var2).mul(var1);
            B.invert(c);
            q = Math.abs(var2.m11());
            class_243 var21 = var0.method_71156();
            vC = var21.field_1352;
            J = var21.field_1351;
            H = var21.field_1350;
            C = var3;
            double var22 = clock();
            ObjectIterator var24 = Y.values().iterator();

            while (var24.hasNext()) {
               RipplePipeline.Inner_c var25 = (RipplePipeline.Inner_c)var24.next();
               int var26 = 0;

               for (int var27 = 0; var27 < var25.T; var27++) {
                  RipplePipeline.Inner_f var28 = var25.q[var27];
                  if (H(var28, var10, var22) < (double)life(var28)) {
                     var25.q[var26++] = var28;
                  }
               }

               for (int var29 = var26; var29 < var25.T; var29++) {
                  var25.q[var29] = null;
               }

               var25.T = var26;
               if (var26 == 0) {
                  var24.remove();
               }
            }

            if (W.size() > 64) {
               W.int2DoubleEntrySet().removeIf(var5 -> {
                  long var6x = var12 << 32 | (long)var14 << 32 >>> 32;
                  boolean var8x = false;
                  return var22 - var5.getDoubleValue() > 8.0;
               });
            }

            dev.purxiy.features.ripple.RippleDrawFailures.update(vh >= 0.0 ? 0.0F : U);
            K = dev.purxiy.core.iris.IrisCompat.inUse();
            if (K && (!Y.isEmpty() || dev.purxiy.features.ripple.RippleDrawFailures.active())) {
               MixinListener_Y1.wantHandMask();
            }
         }
      }
   }

   private static void L(RippleModule var0, long var1) {
      long var3 = var1 ^ 126161641520179L;
      RippleCustom var6 = dev.purxiy.features.ripple.RippleCustom.resolve(var0.J.get(), var0.K.argb());
      M(D, 0, var6.D, var3);
      M(D, 3, var6.v, var3);
      short var10002 = 31630;
      long var10003 = 6833505366057317378L ^ var1;
      M(D, 6, var6.H, var3);
      boolean var5 = false;
      float var7 = vk ? 1.0F - (float)Math.exp((double)(-U) * 6.0) : 1.0F;
      int var8 = 0;

      while (true) {
         if (var8 < I.length) {
            boolean var10000 = var5;
            if (var1 >= 0L) {
               if (var5) {
                  break;
               }

               I[var8] = I[var8] + (D[var8] - I[var8]) * var7;
               var10000 = var5;
               var8++;
            }

            if (!var10000) {
               continue;
            }
         }

         vP = vP + (var0.F.floatValue() - vP) * var7;
         if (var1 > 0L) {
            vk = true;
         }
         break;
      }
   }

   static float[] palette() {
      return I;
   }

   static float glow() {
      return vP;
   }

   static float focal() {
      return q;
   }

   private static void l(boolean var0, long var1) {
      int var10001 = 23710;
      long var10002 = 4869512417486972157L ^ var1;
      int var4 = -1291911168;
      boolean var3 = false;
      int var10000 = ((var0) ? 1 : 0);
      if (!var3) {
         if (var0) {
            RippleModule var5 = R;
            short var12 = 6382;
            int var6 = dev.purxiy.features.ripple.RippleCustom.resolve(var5.J.get(), var5.K.argb()).D;
            long var14 = 1809399518739128464L ^ var1;
            short var18 = 29964;
            long var10003 = 5722615829710835048L ^ var1;
            var4 = -1207959552 | var6 & 16777215;
         }

         var10000 = var4;
      }

      if (var10000 != x) {
         try {
            class_4608 var10 = class_310.method_1551().field_1773.method_22975();
            class_1043 var11 = ((OverlayTextureAccessor)(Object)var10).purxiy$texture();
            int var7 = 0;

            do {
               var10001 = (short)24779;
               var10002 = 2013045278306736294L ^ var1;
               if (var7 >= 8) {
                  break;
               }

               if (var3) {
                  return;
               }

               int var8 = 0;

               while (true) {
                  var10001 = (short)21178;
                  var10002 = 6888147874522868431L ^ var1;
                  if (var8 < 16) {
                     var11.method_4525().method_61941(var8, var7, var4);
                     if (var3) {
                        break;
                     }

                     var8++;
                     if (!var3) {
                        continue;
                     }
                  }

                  var7++;
                  break;
               }
            } while (!var3);

            var11.method_4524();
            x = var4;
         } catch (Throwable var9) {
            var10000 = -49282320 + -22788;
            var10001 = 49282320 + 17069;
            int var19 = (int)var1;
            metric("draw_failures");
            x = var4;
            fail(var9);
         }
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      long var2 = 103239469024356L;
      long var4 = var2 ^ 137486629256745L;
      long var6 = var2 ^ 51828911636926L;
      if (h && !Y.isEmpty() && !var1.field_53333 && var1 instanceof class_10042 var8) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            RipplePipeline.Inner_c var9 = (RipplePipeline.Inner_c)Y.get(var0.method_5628());
            if (var9 != null && var9.T != 0 && m < 16 && j(var6)) {
               try {
                  int var10 = m++;
                  V[var10] = var9;
                  double var11 = clock();
                  float var13 = u(var8.field_53446);
                  int var14 = var10 * 9 * 4;
                  z[var14] = (float)var9.T;
                  z[var14 + 1] = 1.0F;
                  z[var14 + 2] = var1.field_53330;
                  z[var14 + 3] = 0.0F;

                  for (int var15 = 0; var15 < 4; var15++) {
                     int var16 = var14 + (1 + var15 * 2) * 4;
                     if (var15 >= var9.T) {
                        for (int var20 = 0; var20 < 8; var20++) {
                           z[var16 + var20] = 0.0F;
                        }
                     } else {
                        RipplePipeline.Inner_f var17 = var9.q[var15];
                        class_243 var18 = D(var17, var1.field_53325, var1.field_53326, var1.field_53327, var13);
                        z[var16] = (float)(var18.field_1352 - vC);
                        z[var16 + 1] = (float)(var18.field_1351 - J);
                        z[var16 + 2] = (float)(var18.field_1350 - H);
                        z[var16 + 3] = (float)H(var17, var4, var11);
                        z[var16 + 4] = var17.A;
                        z[var16 + 5] = var17.F ? 1.0F : 0.0F;
                        z[var16 + 6] = var17.F ? 0.42F : 0.6F;
                        z[var16 + 7] = var17.m;
                     }
                  }

                  var8.field_53460 = false;
                  i.add(var1);
                  var1.setData(b, new RipplePipeline.Inner_v(vX, var10));
               } catch (Throwable var19) {
                  metric("draw_failures");
                  fail(var19);
               }

               return;
            }

            return;
         }
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      RipplePipeline.Inner_v var4 = (RipplePipeline.Inner_v)var0.getData(b);
      if (var4 != null && var4.b == vX && h) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && !MixinListener_YE.dissolving(var0)) {
            return new RippleHelper_I(var1, var1, O, var4.R);
         }
      }

      return var1;
   }

   public static void render() {
      long var0 = 74972732879338L;
      long var10001 = var0 ^ 88088262527527L;
      int var2 = (int)((var0 ^ 88088262527527L) >>> 32);
      int var3 = (int)((var0 ^ 88088262527527L) << 32 >>> 40);
      int var4 = (int)(var10001 << 56 >>> 56);
      boolean var5 = h;
      h = false;
      if (var5) {
         int var12 = -216265500 - -27656;
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            long var6 = System.nanoTime();
            GpuTextureView var8 = null;

            try {
               boolean var9 = m > 0 && O.vertices() > 0;
               if (K && (var9 || dev.purxiy.features.ripple.RippleDrawFailures.active())) {
                  var8 = MixinListener_Y1.handMask();
               }

               if (var9) {
                  B(var2, var3, (byte)var4, var8);
               }
            } catch (Throwable var10) {
               int var13 = 216265500 - 6755;
               metric("draw_failures");
               fail(var10);
            }

            dev.purxiy.features.ripple.RippleDrawFailures.render(B, c, C, var8);
            return;
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void B(@Nullable int var0, int var1, byte var2, GpuTextureView var3) {
      int var77 = 0;
      CommandEncoder var81 = null;
      byte var93 = 0;
      Throwable var80 = null;
      int var0x = 0;
      int var2x = 0;
      byte var86 = 0;
      Throwable var83 = null;
      long var4 = (long)var0 << 32 | (long)var1 << 40 >>> 32 | (long)var2 << 56 >>> 56;
      long var6 = var4 ^ 11943453542064L;
      long var10001 = var4 ^ 51578975042565L;
      int var8 = (int)((var4 ^ 51578975042565L) >>> 48);
      int var9 = (int)((var4 ^ 51578975042565L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var4 ^ 10127379509286L;
      long var15 = var4 ^ 69556468874799L;
      long var17 = var4 ^ 70319234648308L;
      long var19 = var4 ^ 113199277571607L;
      class_310 var25 = class_310.method_1551();
      byte var24 = 0;
      class_276 var26 = var25.method_1522();
      GpuTextureView var27 = var26.method_71639();
      GpuTextureView var28 = var26.method_71640();
      GpuTextureView var10000 = var27;
      if (var24 == 0) {
         if (var27 == null) {
            return;
         }

         var10000 = var28;
      }

      if (var10000 != null && C != null && j(var19)) {
         GpuDevice var29 = RenderSystem.getDevice();
         CommandEncoder var30 = var29.createCommandEncoder();
         v(var29, var6, var26.field_1482, var26.field_1481);
         p(var29, var15);
         class_287 var31 = new class_287(l, class_5596.field_27382, class_290.field_1577);
         List var32 = O.runs();
         float[] var33 = O.data();
         int[] var34 = O.slots();
         int var35 = 0;
         int var36 = 0;
         Iterator var37 = var32.iterator();

         while (true) {
            if (var37.hasNext()) {
               RippleISO88591.u var38 = (RippleISO88591.u)var37.next();
               int var75 = var24;
               if (var2 <= 0) {
                  if (var24 != 0) {
                     break;
                  }

                  var75 = var38.first();
               }

               int var39 = var75;

               label403: {
                  int var78 = 0;
                  label402:
                  while (true) {
                     int var76 = var39;
                     RippleISO88591.u var90 = var38;

                     do {
                        if (var76 < var90.first() + var38.count()) {
                           var77 = var39;
                           if (var1 <= 0) {
                              break label403;
                           }

                           var78 = var39 * a(24779, 2013107347421618930L ^ var4);
                           if (var24 != 0) {
                              break label402;
                           }

                           int var40 = var78;
                           var31.method_22912(var33[var40], var33[var40 + 1], var33[var40 + 2])
                              .method_22913(var33[var40 + 3], var33[var40 + 4])
                              .method_1336(var34[var39], 0, 0, a(12088, 5465080036932758796L ^ var4))
                              .method_22914(
                                 var33[var40 + 5], var33[var40 + a(31630, 6833388848061413792L ^ var4)], var33[var40 + a(4830, 5161502430675701990L ^ var4)]
                              );
                           var39++;
                           if (var24 == 0) {
                              continue label402;
                           }
                        }

                        var35 += var38.count();
                        var76 = var36;
                        var90 = var38;
                     } while (var2 >= 0);

                     var78 = Math.max(var36, var38.count() / 4);
                     break;
                  }

                  var36 = var78;
                  var77 = var24;
               }

               if (var77 == 0) {
                  continue;
               }
            }

            if (var1 > 0 && var35 == 0) {
               return;
            }
            break;
         }

         class_9801 var62 = var31.method_60800();

         label379: {
            label378: {
               label377: {
                  try {
                     int var64 = class_290.field_1577.getVertexSize();
                     N(var29, (long)var35 * (long)var64, var17);
                     var81 = var30;
                     var93 = var24;
                     if (var2 > 0) {
                        break label379;
                     }

                     if (var24 != 0) {
                        break label378;
                     }

                     var30.writeToBuffer(vE.slice(0L, (long)var35 * (long)var64), var62.method_60818());
                     if (var0 <= 0) {
                        break label377;
                     }
                  } catch (Throwable var61) {
                     if (var24 == 0) {
                        label315: {
                           class_9801 var79 = var62;
                           if (var0 > 0) {
                              if (var62 == null) {
                                 throw var61;
                              }

                              try {
                                 var79 = var62;
                              } catch (Throwable var58) {
                                 var80 = var58;
                                 boolean var91 = false;
                                 break label315;
                              }
                           }

                           try {
                              var79.close();
                              throw var61;
                           } catch (Throwable var57) {
                              var80 = var57;
                              boolean var92 = false;
                           }
                        }

                        Throwable var66 = var80;
                        if (var66 != null && var66 != var61) {
                           var61.addSuppressed(var66);
                        }
                     }

                     throw var61;
                  }

                  if (var62 != null) {
                     var62.close();
                  }
               }

               var81 = var30;
            }

            var93 = (byte)(var26.field_1482);
         }

         int var21 = var26.field_1481;
         int var22 = var93;
         CommandEncoder var23 = var81;
         G(var11, var23, var22, var21);
         class_5590 var63 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var65 = var63.method_68274(var36 * a(31630, 6833388848061413792L ^ var4));
         class_12137 var67 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         Object var68 = null;
         boolean var54 = false /* VF: Semaphore variable */;

         try {
            label425: {
               var54 = true;
               RenderPass var41 = var30.createRenderPass(() -> {
                  long var3x = (long)var8 << 48 | (long)var9 << 32 >>> 16 | (long)var10 << 48 >>> 48;
                  return a(2096726790 - (char)-27802, -2096726790 - -((char)-22397), (int)var3x);
               }, var27, OptionalInt.empty(), Q, OptionalDouble.of(1.0));

               try {
                  RenderSystem.bindDefaultUniforms(var41);
                  byte var84 = var24;
                  var41.setUniform(a(1451600250 - (char)-10815, -1451600250 - -((char)-20226), (int)var4), C);
                  if (var1 > 0) {
                     var41.setUniform(a(1451600250 - (char)-10796, 1451600250 - (char)-20094, (int)var4), vf);
                     if (var24 == 0) {
                        RenderPass var85 = var41;
                        if (var0 > 0) {
                           var41.bindTexture(a(1451600250 - (char)-10813, -1451600250 - -((char)-19424), (int)var4), var28, var67);
                           if (var3 != null) {
                              var41.bindTexture(a(1451600250 - (char)-10819, -1451600250 - -((char)-21005), (int)var4), var3, var67);
                           }

                           var41.setVertexBuffer(0, vE);
                           var85 = var41;
                        }

                        var85.setIndexBuffer(var65, var63.method_31924());
                     }

                     var84 = 0;
                  }

                  int var42 = var84;

                  while (var42 < 2) {
                     if (var24 != 0) {
                        var54 = false;
                        break label425;
                     }

                     var41.setPipeline(
                        var42 == 0 ? dev.purxiy.features.ripple.RipplePipeline2.V : (var3 != null ? dev.purxiy.features.ripple.RipplePipeline2.o : dev.purxiy.features.ripple.RipplePipeline2.E)
                     );
                     int var69 = 0;
                     Iterator var44 = var32.iterator();

                     label357: {
                        while (true) {
                           if (var44.hasNext()) {
                              RippleISO88591.u var45 = (RippleISO88591.u)var44.next();
                              var86 = var24;
                              if (var2 >= 0) {
                                 break label357;
                              }

                              var41.bindTexture(
                                 a(1451600250 - (char)-10810, -1451600250 - -((char)-13031), (int)var4),
                                 var45.texture().comp_5226(),
                                 var45.texture().comp_5227()
                              );
                              var41.drawIndexed(var69, 0, var45.count() / 4 * a(31630, 6833388848061413792L ^ var4), 1);
                              if (var24 != 0) {
                                 break;
                              }

                              metric(a(1451600250 - (char)-10792, 1451600250 - (char)-7029, (int)var4));
                              var69 += var45.count();
                              if (var24 == 0) {
                                 continue;
                              }
                           }

                           if (var1 >= 0) {
                              var42++;
                           }
                           break;
                        }

                        var86 = var24;
                     }

                     if (var86 != 0) {
                        break;
                     }
                  }
               } catch (Throwable var59) {
                  if (var24 == 0) {
                     label301: {
                        RenderPass var82 = var41;
                        if (var1 > 0) {
                           if (var41 == null) {
                              throw var59;
                           }

                           try {
                              var82 = var41;
                           } catch (Throwable var56) {
                              var83 = var56;
                              boolean var94 = false;
                              break label301;
                           }
                        }

                        try {
                           var82.close();
                           throw var59;
                        } catch (Throwable var55) {
                           var83 = var55;
                           boolean var95 = false;
                        }
                     }

                     Throwable var43 = var83;
                     var59.addSuppressed(var43);
                  }

                  throw var59;
               }

               label338:
               if (var2 < 0) {
                  RenderPass var87 = var41;
                  if (var24 == 0) {
                     if (var41 == null) {
                        var54 = false;
                        break label338;
                     }

                     var87 = var41;
                  }

                  var87.close();
                  var54 = false;
               } else {
                  var54 = false;
               }
            }
         } finally {
            if (var54) {
               label291: {
                  if (var24 == 0) {
                     if (var68 == null) {
                        break label291;
                     }

                     var30.timerQueryEnd((GpuQuery)var68);
                  }

                  N = (GpuQuery)var68;
               }
            }
         }

         label331: {
            var10000 = (GpuTextureView)var68;
            if (var24 == 0) {
               if (var68 == null) {
                  break label331;
               }

               var30.timerQueryEnd((GpuQuery)var68);
               var10000 = (GpuTextureView)var68;
            }

            N = (GpuQuery)var68;
         }

         int var89 = 0;
         if (var24 == 0) {
            if (true) {
               return;
            }

            var89 = G + var35;
         }

         G = var89;
      }
   }

   private static void G(long var0, CommandEncoder var2, int var3, int var4) {
      byte var9 = 0;
      Std140Builder var6 = Std140Builder.intoBuffer(S.clear())
         .putMat4f(B)
         .putMat4f(c)
         .putVec4((float)var3, (float)var4, (float)(clock() % 3600.0), vP)
         .putVec4(I[0], I[1], I[2], linger())
         .putVec4(I[3], I[4], I[5], 0.0F)
         .putVec4(I[a(1434, 4226976373970941833L ^ var0)], I[a(4830, 5161510177348133056L ^ var0)], I[a(24779, 2013099423563829972L ^ var0)], 0.0F)
         .putVec4(Math.max(0.75F, (float)var4 / 1080.0F), 0.0F, 0.0F, 0.0F);
      byte var5 = 0;
      int var7 = 0;

      while (true) {
         if (var7 < a(9403, 6064422453477742264L ^ var0)) {
            int var10000 = var5;
            if (var0 > 1L) {
               if (var5 != 0) {
                  break;
               }

               var10000 = var7 * 4;
            }

            label41: {
               label40: {
                  label51: {
                     int var8 = var10000;
                     var9 = var5;
                     if (var0 >= 0L) {
                        if (var5 == 0) {
                           if (var7 >= m * a(2556, 3965370921232350199L ^ var0)) {
                              break label51;
                           }

                           var6.putVec4(z[var8], z[var8 + 1], z[var8 + 2], z[var8 + 3]);
                        }

                        var9 = var5;
                     }

                     if (var0 < 0L) {
                        break label41;
                     }

                     if (var9 == 0) {
                        break label40;
                     }
                  }

                  var6.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }

               var7++;
               var9 = var5;
            }

            if (var9 == 0) {
               continue;
            }
         }

         if (var0 >= 0L) {
            var2.writeToBuffer(vf.slice(), var6.get());
         }
         break;
      }
   }

   private static boolean j(long var0) {
      GpuDevice var3 = RenderSystem.getDevice();
      boolean var2 = false;
      CompiledRenderPipeline var10000 = var3.precompilePipeline(dev.purxiy.features.ripple.RipplePipeline2.V);
      if (!var2) {
         if (!var10000.isValid()) {
            return false;
         }

         var10000 = var3.precompilePipeline(dev.purxiy.features.ripple.RipplePipeline2.E);
      }

      boolean var4 = var10000.isValid();
      boolean var10001 = var2;
      if (var0 >= 0L) {
         if (!var2) {
            if (!var4) {
               return false;
            }

            var4 = K;
         }

         var10001 = var2;
      }

      if (var10001) {
         return var4;
      } else if (!var4) {
         return true;
      } else {
         boolean var5 = var3.precompilePipeline(dev.purxiy.features.ripple.RipplePipeline2.o).isValid();
         return var2 ? var5 : var5;
      }
   }

   private static void v(GpuDevice var0, long var1, int var3, int var4) {
      long var5;
      var5 = var1 ^ 88747800439369L;
      boolean var7 = false;
      label25:
      if (E != null) {
         int var10000 = vd;
         int var10001 = 0;
         if (var1 > 0L) {
            if (true) {
               if (vd != var3) {
                  break label25;
               }

               var10000 = vH;
            }

            var10001 = var4;
         }

         if (var10000 == var10001) {
            return;
         }
      }

      if (E != null) {
         Q.close();
         E.close();
      }

      E = var0.createTexture(
         () -> a(-1361817300 + -4564, -1361817300 + -13245, (int)var5), a(17858, 134054784486605121L ^ var1), TextureFormat.DEPTH32, var3, var4, 1, 1
      );
      Q = var0.createTextureView(E);
      vd = var3;
      vH = var4;
   }

   private static void p(GpuDevice var0, long var1) {
      long var3 = var1 ^ 113836938534684L;
      boolean var5 = false;
      if (vf == null) {
         vf = var0.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(206697390 + 16083, -206697390 + -12583, (int)var3)),
            a(31284, 2222139688204666428L ^ var1),
            b(28833, 6729783938408933577L ^ var1)
         );
         S = MemoryUtil.memAlloc(a(17875, 5121422376792897994L ^ var1));
      }
   }

   private static void N(GpuDevice var0, long var1, long var3) {
      int var2 = 0;
      long var5;
      int var7;
      int var10000;
      label39: {
         var5 = (var3 ^ 48311646447253L) >>> 16;
         var7 = (int)((var3 ^ 48311646447253L) << 48 >>> 48);
         boolean var8 = false;
         if (vE != null) {
            long var12;
            var10000 = (var12 = vE.size() - var1) == 0L ? 0 : (var12 < 0L ? -1 : 1);
            if (var3 < 1L) {
               break label39;
            }

            if (var10000 >= 0) {
               return;
            }
         }

         var10000 = 15913;
      }

      long var9 = b(var10000, 2534895417997381787L ^ var3);

      while (true) {
         if (var9 < var1) {
            boolean var11 = false;
            if (var3 >= 1L) {
               if (false) {
                  break;
               }

               var9 <<= 1;
               var11 = false;
            }

            if (!var11) {
               continue;
            }
         }

         if (var3 >= 1L) {
            if (vE != null) {
               vE.close();
            }

            vE = var0.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               long var3x = var5 << 16 | (long)var7 << 48 >>> 48;
               return a(1090633470 + 32456, -1090633470 + -30797, (int)var3x);
            }), a(3011, 9058533716226670854L ^ var3), var9);
         }
         break;
      }
   }

   static void fail(Throwable var0) {
      String var3 = var0.toString();
      if (!var3.equals(f)) {
         f = var3;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy ripple failed", var0);
      }
   }

   static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (float)(var1 & 65535) / 65536.0F;
   }

   private static void M(float[] var0, int var1, int var2, long var3) {
      short var10003 = 12155;
      long var10004 = 4058459254357990593L ^ var3;
      int var10002 = var2 >> 16;
      var10003 = 24026;
      var10004 = 3472491124500852335L ^ var3;
      var0[var1] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var1 + 1;
      var10003 = 24779;
      var10004 = 2013076967818679139L ^ var3;
      var10002 = var2 >> 8;
      var10003 = 12088;
      var10004 = 5465049942859291805L ^ var3;
      var0[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var1 + 2;
      var10003 = 12088;
      var10004 = 5465049942859291805L ^ var3;
      var0[var10001] = (float)(var2 & 0xFF) / 255.0F;
   }

   private static void N(class_310 var0, boolean var1, boolean var2, long var3) {
      long var5 = var3 ^ 106614086531096L;
      boolean var7 = false;
      if (var0.field_1724 != null && var0.field_1687 != null) {
         class_1309 var8 = null;
         class_243 var9 = null;
         class_243 var10 = var0.field_1724.method_33571();
         if (var2) {
            double var13 = 64.0;

            for (class_1297 var16 : var0.field_1687.method_18112()) {
               if (var16 instanceof class_1309 var17 && var16 != var0.field_1724 && var16.method_5858(var0.field_1724) < var13) {
                  var13 = var16.method_5858(var0.field_1724);
                  var8 = var17;
               }

               if (false) {
                  break;
               }
            }

            if (var8 != null) {
               var9 = var8.method_5829().method_992(var10, var8.method_5829().method_1005()).orElse(var8.method_5829().method_1005());
            }
         } else if (var0.field_1765 instanceof class_3966 var11 && var11.method_17782() instanceof class_1309 var12) {
            var8 = var12;
            var9 = var11.method_17784();
         }

         if (var8 != null && var9 != null) {
            double var18 = clock();
            s = var8.method_5628();
            X = var9;
            e = var9.method_1020(var10).method_1029();
            a = var18;
            t(var5, var8, b(var8.method_5829().method_1014(0.05), var9), var18);
            if (var1) {
               onAnimate(var8, 4);
            }
         } else {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Ripple: nothing to hit");
         }
      }
   }

   private static void x(long var0, class_310 var2, double var3) {
      long var5 = var0 ^ 52807275282060L;
      boolean var7 = false;
      if (var3 - v > 1.1) {
         class_310 var10000 = var2;
         int var10001 = 0;
         if (var0 > 1L) {
            if (true) {
               if (!(var2.field_1765 instanceof class_3966)) {
                  return;
               }

               v = var3;
               var10000 = var2;
            }

            var10001 = (int)var3;
         }

         if (var0 > 1L) {
            var10001 %= 3;
         }

         N(var10000, var10001 == 0, false, var5);
      }
   }

   @Nullable
   private static GpuQuery E(long var0, CommandEncoder var2) {
      boolean var3 = false;
      if (N != null) {
         OptionalLong var4 = N.getValue();
         int var10000 = 0;
         if (var0 > 1L) {
            if (true) {
               if (var4.isEmpty()) {
                  return null;
               }

               N.close();
               N = null;
               p = p + (double)var4.getAsLong() / 1000000.0;
            }

            var10000 = ++t;
         }

         if (var0 >= 1L) {
            if (var10000 != a(22161, 3898822138668111474L ^ var0)) {
               return var2.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(238547400 - (char)-24485, -238547400 - -((char)-3913), (int)var0),
                  new Object[]{
                     String.format(Locale.ROOT, a(238547400 - (char)-24490, -238547400 - -((char)-23038), (int)var0), v_ / (double)t),
                     String.format(Locale.ROOT, a(238547400 - (char)-24493, 238547400 - 29643, (int)var0), p / (double)t),
                     G / t,
                     vd,
                     vH
                  }
               );
            v_ = 0.0;
            p = 0.0;
            var10000 = G = 0;
         }

         t = var10000;
      }

      return var2.timerQueryBegin();
   }

   private static void B(long var0) {
      Iterator var3 = i.iterator();
      boolean var2 = false;

      while (true) {
         if (var3.hasNext()) {
            class_10017 var4 = (class_10017)var3.next();
            if (var0 > 1L) {
               if (var2) {
                  break;
               }

               var4.setData(b, null);
            }

            if (!var2) {
               continue;
            }
         }

         if (var0 > 0L) {
            i.clear();
         }
         break;
      }
   }

   public static void install(RippleModule var0, ModuleContext var1) {
      R = var0;
      r = var1;
   }

   public static void metric(String var0) {
      if (r != null) {
         r.metric(var0, var0.equals("drawn") ? (double)(++L) : (double)(++v4));
      }
   }

   public static void uninstall() {
      long var0 = 72149872074327L;
      long var2 = var0 ^ 24000498291005L;
      int var4 = 0;

      try {
         if (Q != null) {
            Q.close();
         }
      } catch (Exception var123) {
         var4++;
      } finally {
         Q = null;
      }

      try {
         if (N != null) {
            N.close();
         }
      } catch (Exception var121) {
         var4++;
      } finally {
         N = null;
      }

      try {
         if (vE != null) {
            vE.close();
         }
      } catch (Exception var119) {
         var4++;
      } finally {
         vE = null;
      }

      try {
         if (vf != null) {
            vf.close();
         }
      } catch (Exception var117) {
         var4++;
      } finally {
         vf = null;
      }

      try {
         if (E != null) {
            E.close();
         }
      } catch (Exception var115) {
         var4++;
      } finally {
         E = null;
      }

      try {
         if (S != null) {
            MemoryUtil.memFree(S);
         }
      } catch (Exception var113) {
         var4++;
      } finally {
         S = null;
      }

      try {
         if (l != null) {
            l.close();
         }
      } catch (Exception var111) {
         var4++;
      } finally {
         ;
      }

      clear();
      B(var2);
      R = null;
      r = null;
      j = 0L;
      vk = false;
      if (var4 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var19 = 49794350633178L;
      String[] var17 = new String[24];
      int var15 = 0;
      String var14 = "O©Oàº\u009a«¬ #g²\u0005lÅ\u001e\u009b¥\b0v\u0094lgñ,r\b©Ü{Î\u0086í»ï\u001fâº\u0089Ñ,Ôã|_¤ÿf½\u0092h@mü ÚlW]#89m\u001c'J{\u0016UÅ\u0098s\u0003Oüf:\u009a\u001b\u0004W¹ý\u0095\u0017\u001f\u008c\u0014\u0086f\t\u001a\u0018^\u009bu\b\u001b»¼\u00160¨tIÙ\u001d\u0018áøm \u0002¨³\u009d\u001dV\u0080UÕ\u001f\u0000\rm >7\u00906?®.þ>$§\ræôÊUI\u008b¯þ\t\u0089}f\u009b\u000f%\u0018\u0091B\u0099î\\P-w\u0099\u0096°1.Mem\u009efÃíä29\u0010{U[\u0089)ßf§6\u008cÞdGèö\u0087#Qû}2'Y¿)&B\u009f,_ðE~\u0011ýª\u001b%Ë;5<\u0004\u007fú\u008eÕEI²&Ûþ\u0082\u001f\u0080#\u000ec\u009e.é\u00869<\u0002B\u000e+$ÍÚ¯:¢³U\u0013û,ØÃ\u000e\u009e\u009e{\u008dyÐxî\u000e¸\u0090Yµm\u0003áDÏ\r\\u\u0018\u008dTa§D=£\\\u008fë\u0016«\u000bGªøt\u0083\u0001Õvæ\u0099è\n\tèñÈ.¯\u001c\"\fÆÍêrMoGyh\u0001w~\râÛn°Ý7'iA{t8º\u0004å\u0088\u0014ô\u0004ºYÿÎ\u0005å\u0011/\u0001\u0083";
      int var16 = "O©Oàº\u009a«¬ #g²\u0005lÅ\u001e\u009b¥\b0v\u0094lgñ,r\b©Ü{Î\u0086í»ï\u001fâº\u0089Ñ,Ôã|_¤ÿf½\u0092h@mü ÚlW]#89m\u001c'J{\u0016UÅ\u0098s\u0003Oüf:\u009a\u001b\u0004W¹ý\u0095\u0017\u001f\u008c\u0014\u0086f\t\u001a\u0018^\u009bu\b\u001b»¼\u00160¨tIÙ\u001d\u0018áøm \u0002¨³\u009d\u001dV\u0080UÕ\u001f\u0000\rm >7\u00906?®.þ>$§\ræôÊUI\u008b¯þ\t\u0089}f\u009b\u000f%\u0018\u0091B\u0099î\\P-w\u0099\u0096°1.Mem\u009efÃíä29\u0010{U[\u0089)ßf§6\u008cÞdGèö\u0087#Qû}2'Y¿)&B\u009f,_ðE~\u0011ýª\u001b%Ë;5<\u0004\u007fú\u008eÕEI²&Ûþ\u0082\u001f\u0080#\u000ec\u009e.é\u00869<\u0002B\u000e+$ÍÚ¯:¢³U\u0013û,ØÃ\u000e\u009e\u009e{\u008dyÐxî\u000e¸\u0090Yµm\u0003áDÏ\r\\u\u0018\u008dTa§D=£\\\u008fë\u0016«\u000bGªøt\u0083\u0001Õvæ\u0099è\n\tèñÈ.¯\u001c\"\fÆÍêrMoGyh\u0001w~\râÛn°Ý7'iA{t8º\u0004å\u0088\u0014ô\u0004ºYÿÎ\u0005å\u0011/\u0001\u0083"
         .length();
      char var13 = '\f';
      int var25 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var25, var25 + var13);
         int var10001 = -1;

         while (true) {
            char[] var55;
            label74: {
               char[] var35 = var10000.toCharArray();
               int var10003 = var35.length;
               int var18 = 0;
               var55 = var35;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var35;
                  var10004 = var18;
               } else {
                  var55 = var35;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var65 = var35;
                  var10004 = var18;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var18 % 7) {
                     case 0 -> 74;
                     case 1 -> 75;
                     case 2 -> 83;
                     case 3 -> 1;
                     case 4 -> 47;
                     case 5 -> 15;
                     default -> 29;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var55;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var65 = var55;
                     var10004 = var18;
                  }
               }
            }

            String var72 = new String(var55).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var72;
                  if ((var25 += var13) >= var16) {
                     ab = var17;
                     bb = new String[24];
                     long[] var10 = new long[27];
                     int var7 = 0;
                     String var8 = "\u0091=\u009f\u0093=Kðæ¤Yo!n×;\u009cf½\u009aq\u009ed×oëuù(\u0004Ê\u0001±\u009bgÏG<\u0010´\u0016]ài£=ºM\u0019Þw\u0013Ú\u001c½aiý{\u001cwô2\u0093\u008c¥É÷?=+oQ\u008b\u0088Ð°«\u00100\u0094gØ\u0097Cp®qÓu\u001aCÉÊæÆW5«Z\u009a?Õé\u0088j!¬´ì|`ÏÍû~\u0091$À\u0092±\u009d\u0002 \u001eJ,O k\u001aM\\X\u0095ãÔ_¥_¶<\u0087âÍ3ß\\í¡\u001e?ÌÎ\u0015?\u0002ü\u009a,ê\u009b¯-´ndÆä\u0080 3`ÚJl¾y*(@yô%\"6FóÝ\u0098Î5¾\u007fé\u009a\u0082×\u00adûö";
                     int var9 = "\u0091=\u009f\u0093=Kðæ¤Yo!n×;\u009cf½\u009aq\u009ed×oëuù(\u0004Ê\u0001±\u009bgÏG<\u0010´\u0016]ài£=ºM\u0019Þw\u0013Ú\u001c½aiý{\u001cwô2\u0093\u008c¥É÷?=+oQ\u008b\u0088Ð°«\u00100\u0094gØ\u0097Cp®qÓu\u001aCÉÊæÆW5«Z\u009a?Õé\u0088j!¬´ì|`ÏÍû~\u0091$À\u0092±\u009d\u0002 \u001eJ,O k\u001aM\\X\u0095ãÔ_¥_¶<\u0087âÍ3ß\\í¡\u001e?ÌÎ\u0015?\u0002ü\u009a,ê\u009b¯-´ndÆä\u0080 3`ÚJl¾y*(@yô%\"6FóÝ\u0098Î5¾\u007fé\u009a\u0082×\u00adûö"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var42 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var42 = var7++;
                        long var61 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var73 = -1;

                        while (true) {
                           long var77 = var61 ^ var19;
                           switch (var73) {
                              case 0:
                                 var27[var42] = var77;
                                 if (var6 >= var9) {
                                    cb = var10;
                                    db = new Integer[27];
                                    short var28 = 16098;
                                    u = 184;
                                    short var29 = 9873;
                                    g = 9;
                                    short var30 = 18030;
                                    w = 4;
                                    short var31 = 20602;
                                    P = 2512;
                                    short var32 = 1662;
                                    M = 16;
                                    short var33 = 2136;
                                    T = -1291911168;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "#-Ç|Mn3x]døï\u0017pt!";
                                    int var3 = "#-Ç|Mn3x]døï\u0017pt!".length();
                                    int var0 = 0;

                                    do {
                                       int var51 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var51, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var51 = var1++;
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
                                       var4[var51] = var77;
                                    } while (var0 < var3);

                                    eb = var4;
                                    fb = new Long[2];
                                    b = RenderStateDataKey.create(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                                       int var10000x = -676452270 - -13030;
                                       int var10001x = -676452270 - -1554;
                                       return "purxiy:ripple";
                                    }));
                                    Y = new Int2ObjectOpenHashMap();
                                    W = new Int2DoubleOpenHashMap();
                                    O = new RippleISO88591();
                                    V = new RipplePipeline.Inner_c[16];
                                    z = new float[576];
                                    s = -1;
                                    e = class_243.field_1353;
                                    a = -10.0;
                                    B = new Matrix4f();
                                    c = new Matrix4f();
                                    q = 1.0F;
                                    I = new float[9];
                                    D = new float[9];
                                    l = new class_9799(65536);
                                    vh = -1.0;
                                    i = Collections.newSetFromMap(new WeakHashMap<>());
                                    break label79;
                                 }
                                 break;
                              default:
                                 var27[var42] = var77;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "a÷q|\u0081Û\tí\u008eÜFúÓ¯/G";
                                 var9 = "a÷q|\u0081Û\tí\u008eÜFúÓ¯/G".length();
                                 var6 = 0;
                           }

                           int var44 = var6;
                           var6 += 8;
                           var11 = var8.substring(var44, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var42 = var7++;
                           var61 = ((long)var11[0] & 255L) << 56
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

                  var14 = "bY~àß=g(ISu=\u009a\u009eUz(\u009aV\u0014ã\u009eN\u0018Ù\"§ËQ/v²úo[@²A2\u0082";
                  var16 = "bY~àß=g(ISu=\u009a\u009eUz(\u009aV\u0014ã\u009eN\u0018Ù\"§ËQ/v²úo[@²A2\u0082".length();
                  var13 = 19;
                  var25 = -1;
            }

            var10000 = var14.substring(++var25, var25 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 26746) & 65535;
      if (var3 < 0 || var3 >= bb.length || var3 >= ab.length || ab[var3] == null) {
         return "purxiy_ripple";
      }
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 186;
            case 1 -> 71;
            case 2 -> 47;
            case 3 -> 101;
            case 4 -> 175;
            case 5 -> 42;
            case 6 -> 32;
            case 7 -> 211;
            case 8 -> 17;
            case 9 -> 150;
            case 10 -> 22;
            case 11 -> 163;
            case 12 -> 113;
            case 13 -> 203;
            case 14 -> 23;
            case 15 -> 94;
            case 16 -> 109;
            case 17 -> 239;
            case 18 -> 190;
            case 19 -> 97;
            case 20 -> 119;
            case 21 -> 84;
            case 22 -> 178;
            case 23 -> 245;
            case 24 -> 216;
            case 25 -> 157;
            case 26 -> 195;
            case 27 -> 192;
            case 28 -> 136;
            case 29 -> 88;
            case 30 -> 128;
            case 31 -> 134;
            case 32 -> 44;
            case 33 -> 213;
            case 34 -> 98;
            case 35 -> 254;
            case 36 -> 160;
            case 37 -> 185;
            case 38 -> 208;
            case 39 -> 16;
            case 40 -> 227;
            case 41 -> 0;
            case 42 -> 95;
            case 43 -> 122;
            case 44 -> 220;
            case 45 -> 250;
            case 46 -> 36;
            case 47 -> 116;
            case 48 -> 130;
            case 49 -> 117;
            case 50 -> 105;
            case 51 -> 181;
            case 52 -> 230;
            case 53 -> 24;
            case 54 -> 131;
            case 55 -> 11;
            case 56 -> 6;
            case 57 -> 251;
            case 58 -> 200;
            case 59 -> 233;
            case 60 -> 152;
            case 61 -> 37;
            case 62 -> 50;
            case 63 -> 67;
            case 64 -> 38;
            case 65 -> 236;
            case 66 -> 172;
            case 67 -> 240;
            case 68 -> 156;
            case 69 -> 73;
            case 70 -> 133;
            case 71 -> 193;
            case 72 -> 145;
            case 73 -> 61;
            case 74 -> 143;
            case 75 -> 18;
            case 76 -> 244;
            case 77 -> 212;
            case 78 -> 2;
            case 79 -> 204;
            case 80 -> 207;
            case 81 -> 159;
            case 82 -> 20;
            case 83 -> 4;
            case 84 -> 149;
            case 85 -> 167;
            case 86 -> 253;
            case 87 -> 223;
            case 88 -> 243;
            case 89 -> 55;
            case 90 -> 75;
            case 91 -> 151;
            case 92 -> 137;
            case 93 -> 252;
            case 94 -> 126;
            case 95 -> 48;
            case 96 -> 10;
            case 97 -> 13;
            case 98 -> 124;
            case 99 -> 96;
            case 100 -> 86;
            case 101 -> 158;
            case 102 -> 62;
            case 103 -> 91;
            case 104 -> 66;
            case 105 -> 112;
            case 106 -> 5;
            case 107 -> 165;
            case 108 -> 166;
            case 109 -> 72;
            case 110 -> 46;
            case 111 -> 141;
            case 112 -> 177;
            case 113 -> 34;
            case 114 -> 142;
            case 115 -> 231;
            case 116 -> 205;
            case 117 -> 63;
            case 118 -> 214;
            case 119 -> 90;
            case 120 -> 69;
            case 121 -> 191;
            case 122 -> 188;
            case 123 -> 118;
            case 124 -> 234;
            case 125 -> 153;
            case 126 -> 148;
            case 127 -> 121;
            case 128 -> 217;
            case 129 -> 64;
            case 130 -> 222;
            case 131 -> 31;
            case 132 -> 39;
            case 133 -> 108;
            case 134 -> 138;
            case 135 -> 123;
            case 136 -> 215;
            case 137 -> 76;
            case 138 -> 146;
            case 139 -> 169;
            case 140 -> 89;
            case 141 -> 110;
            case 142 -> 144;
            case 143 -> 241;
            case 144 -> 111;
            case 145 -> 229;
            case 146 -> 168;
            case 147 -> 221;
            case 148 -> 29;
            case 149 -> 51;
            case 150 -> 202;
            case 151 -> 68;
            case 152 -> 171;
            case 153 -> 1;
            case 154 -> 201;
            case 155 -> 12;
            case 156 -> 232;
            case 157 -> 9;
            case 158 -> 248;
            case 159 -> 114;
            case 160 -> 3;
            case 161 -> 102;
            case 162 -> 182;
            case 163 -> 53;
            case 164 -> 60;
            case 165 -> 173;
            case 166 -> 225;
            case 167 -> 100;
            case 168 -> 189;
            case 169 -> 45;
            case 170 -> 180;
            case 171 -> 92;
            case 172 -> 83;
            case 173 -> 198;
            case 174 -> 40;
            case 175 -> 87;
            case 176 -> 93;
            case 177 -> 70;
            case 178 -> 26;
            case 179 -> 135;
            case 180 -> 154;
            case 181 -> 237;
            case 182 -> 210;
            case 183 -> 82;
            case 184 -> 218;
            case 185 -> 219;
            case 186 -> 247;
            case 187 -> 120;
            case 188 -> 209;
            case 189 -> 19;
            case 190 -> 57;
            case 191 -> 103;
            case 192 -> 54;
            case 193 -> 255;
            case 194 -> 52;
            case 195 -> 155;
            case 196 -> 226;
            case 197 -> 197;
            case 198 -> 206;
            case 199 -> 74;
            case 200 -> 140;
            case 201 -> 49;
            case 202 -> 249;
            case 203 -> 183;
            case 204 -> 65;
            case 205 -> 170;
            case 206 -> 15;
            case 207 -> 129;
            case 208 -> 132;
            case 209 -> 125;
            case 210 -> 179;
            case 211 -> 35;
            case 212 -> 77;
            case 213 -> 80;
            case 214 -> 176;
            case 215 -> 228;
            case 216 -> 79;
            case 217 -> 246;
            case 218 -> 161;
            case 219 -> 106;
            case 220 -> 184;
            case 221 -> 238;
            case 222 -> 21;
            case 223 -> 199;
            case 224 -> 25;
            case 225 -> 104;
            case 226 -> 59;
            case 227 -> 162;
            case 228 -> 115;
            case 229 -> 224;
            case 230 -> 187;
            case 231 -> 235;
            case 232 -> 7;
            case 233 -> 78;
            case 234 -> 28;
            case 235 -> 27;
            case 236 -> 147;
            case 237 -> 107;
            case 238 -> 174;
            case 239 -> 99;
            case 240 -> 81;
            case 241 -> 139;
            case 242 -> 194;
            case 243 -> 58;
            case 244 -> 8;
            case 245 -> 164;
            case 246 -> 33;
            case 247 -> 43;
            case 248 -> 85;
            case 249 -> 56;
            case 250 -> 196;
            case 251 -> 30;
            case 252 -> 242;
            case 253 -> 41;
            case 254 -> 14;
            default -> 127;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14829;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 23947) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }

   static final class Inner_c {
      final int X;
      final RipplePipeline.Inner_f[] q = new RipplePipeline.Inner_f[4];
      int T;

      Inner_c(int var1) {
         this.X = var1;
      }

      void add(RipplePipeline.Inner_f var1) {
         if (this.T == 4) {
            System.arraycopy(this.q, 1, this.q, 0, 3);
            this.T--;
         }

         this.q[this.T++] = var1;
      }

      @Nullable
      RipplePipeline.Inner_f latest() {
         return this.T == 0 ? null : this.q[this.T - 1];
      }
   }

   static final class Inner_f {
      float M;
      float j;
      float W;
      double i;
      float A;
      boolean F;
      final float m;

      Inner_f(float var1) {
         this.m = var1;
      }
   }

   private static record Inner_v(long b, int R) {
      public long frame() {
         return this.b;
      }

      public int slot() {
         return this.R;
      }
   }
}
