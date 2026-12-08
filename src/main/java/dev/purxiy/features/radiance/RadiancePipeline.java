package dev.purxiy.features.radiance;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.shader.ShaderPipeline;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5636;
import net.minecraft.class_630;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_777;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

public final class RadiancePipeline {
   static final int _h;
   private static final int t;
   private static final int _I;
   private static final int _i;
   private static final int q;
   private static final int _8;
   private static final int _X;
   private static final int D = 1;
   private static final int _E;
   private static final int W;
   private static final int V;
   private static final float _b = 0.35F;
   private static final float s = 0.6F;
   private static final float _Y = 0.7F;
   private static final float x = 0.25F;
   private static final long Z;
   private static final int _L;
   private static final int[] S;
   private static final RenderStateDataKey<RadiancePipeline.Inner_b> _W;
   private static final RadianceSampler0 _O;
   private static final RadianceSampler0 _v;
   private static final Int2ObjectOpenHashMap<RadiancePipeline.Inner_k> u;
   private static final RadiancePipeline.Inner_k F;
   private static final RadiancePipeline.Inner_k _D;
   private static long o;
   private static long B;
   private static float K;
   private static float U;
   private static float f;
   private static float C;
   private static boolean G;
   private static boolean I;
   @Nullable
   private static class_638 _F;
   private static final Matrix4f Y;
   private static final Matrix4f __;
   private static final Matrix4f _4;
   private static final Vector4f T;
   private static int c;
   private static int k;
   private static float l;
   private static final float[] r;
   private static int _u;
   private static boolean _g;
   private static boolean _H;
   private static long _2;
   private static final class_1792[] b;
   private static final class_1792[] d;
   private static boolean E;
   private static final float[] _P;
   private static final float[] N;
   private static float H;
   private static float _9;
   private static float _s;
   private static float _p;
   private static float w;
   private static float _K;
   private static float X;
   private static final float[] Q;
   private static final float[] A;
   private static boolean R;
   private static final RadiancePurxiyRadianceField J;
   private static GpuBuffer j;
   private static GpuBuffer p;
   private static GpuBuffer e;
   private static ByteBuffer v;
   private static ByteBuffer g;
   private static ByteBuffer L;
   private static int h;
   private static final float[] y;
   private static int a;
   @Nullable
   private static String _d;
   private static boolean z;
   private static GpuQuery _M;
   private static double _w;
   private static double _o;
   private static int _l;
   private static final Set<class_10017> M;
   static RadianceModule n;
   private static ModuleContext O;
   private static int i;
   private static int P;
   public static int m;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private RadiancePipeline() {
   }

   public static void beginFrame(Matrix4f var0, Matrix4f var1) {
      long var2 = 102707588115885L;
      long var10001 = var2 ^ 58356400132361L;
      int var4 = (int)((var2 ^ 58356400132361L) >>> 48);
      int var5 = (int)((var2 ^ 58356400132361L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      var10001 = var2 ^ 21626948088874L;
      int var7 = (int)((var2 ^ 21626948088874L) >>> 32);
      int var8 = (int)((var2 ^ 21626948088874L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var2 ^ 119807817403758L;
      long var12 = var2 ^ 11602600910178L;
      int var25 = 2035123890 + (char)-12778;
      if (dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         I = false;
      } else {
         long var16 = System.nanoTime();
         boolean var18 = o != 0L && var16 - o < 500000000L;
         K = var18 ? Math.min((float)(var16 - o) / 1.0E9F, 0.1F) : 0.0F;
         o = var16;
         B++;
         class_310 var19 = class_310.method_1551();
         RadianceModule var20 = n;
         if (var19.field_1687 != _F) {
            _F = var19.field_1687;
            u.clear();
            F.restart();
            _D.restart();
            R = false;
         }

         float var23;
         if (var18) {
            float var22 = f;
            float var26 = var20.enabled() ? 1.0F : 0.0F;
            float var14 = K / 0.35F;
            float var15 = var26;
            var23 = F(var22, (char)var4, var15, var5, var14, (short)var6);
         } else {
            var23 = var20.enabled() ? 1.0F : 0.0F;
         }

         f = var23;
         C = f * f * (3.0F - 2.0F * f);
         _O.reset();
         _v.reset();
         _u = 3;
         _g = false;
         _H = false;
         G = C > 0.0F && var19.field_1687 != null && var19.field_1724 != null && !var19.field_1773.method_35765() && l(var12);
         if (!G) {
            R = false;
            I = false;
         } else {
            I = true;
            b(var20, var10);
            U = U + K * var20.u.floatValue();
            if (U > 3600.0F) {
               U -= 3600.0F;
            }

            Y.set(var1).mul(var0);
            class_276 var21 = var19.method_1522();
            c = var21.field_1482;
            k = var21.field_1481;
            l = Math.max(0.75F, (float)k / 1080.0F);
            if (!u.isEmpty()) {
               u.values().removeIf(var5x -> {
                  long var6x = (long)var7 << 32 | (long)var8 << 48 >>> 32 | (long)var9 << 48 >>> 48;
                  boolean var8x = false;
                  return var16 - var5x.s > c(9889, 6769915007153672659L ^ var6x);
               });
            }
         }
      }
   }

   public static void endLevel() {
      I = false;
   }

   private static void b(RadianceModule var0, long var1) {
      float var12 = 0.0F;
      float var17 = 0.0F;
      long var3 = var1 ^ 22079999231563L;
      RadianceCustom var6 = dev.purxiy.features.radiance.RadianceCustom.resolve(var0.e.get(), var0.p.argb());
      A(A, 0, var6.q, var3);
      boolean var5 = false;
      A(A, 3, var6.E, var3);
      long var10002 = 3890342433238155563L ^ var1;
      A(A, 6, var6.T, var3);
      float var7 = R ? 1.0F - (float)Math.exp((double)(-K) * 6.0) : 1.0F;
      int var8 = 0;

      Object var10000;
      while (true) {
         if (var8 < Q.length) {
            var10000 = Q;
            if (var5) {
               break;
            }

            Q[var8] = Q[var8] + (A[var8] - Q[var8]) * var7;
            var8++;
            if (!var5) {
               continue;
            }
         }

         var10000 = var0.q.get();
         break;
      }

      boolean var9;
      label47: {
         String var11 = (String)var10000;
         int var20 = -1758697260 + -((char)-14525);
         var9 = var11.equals("Aura");
         int var21 = -1758697260 + -((char)-23376);
         boolean var10 = var11.equals("Outline");
         H = H + ((var9 ? 0.5F : 1.0F) - H) * var7;
         var12 = _9;
         boolean var16 = var9;
         if (!var5) {
            if (var9) {
               var17 = 0.3F;
               break label47;
            }

            var16 = var10;
         }

         var17 = var16 ? 0.14F : 1.0F;
      }

      float var18 = var17 - _9;
      if (!var5) {
         _9 += var18 * var7;
         var12 = _s;
         var18 = var9 ? 1.0F : 0.0F;
      }

      _s = var12 + (var18 - _s) * var7;
      float var13 = _p;
      float var19 = var0.i.floatValue();
      if (!var5) {
         _p = var13 + (var19 - _p) * var7;
         w = w + (var0.m.floatValue() - w) * var7;
         _K = _K + (var0.j.floatValue() - _K) * var7;
         var13 = X;
         var19 = var0.X.enabled() ? 1.0F : 0.0F;
      }

      X = var13 + (var19 - X) * var7;
      R = true;
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      long var2 = 16400201681349L;
      long var4 = var2 ^ 98090433258966L;
      long var6 = var2 ^ 102063541272913L;
      long var8 = var2 ^ 12598330379806L;
      long var10 = var2 ^ 135577477654810L;
      long var12 = var2 ^ 17462204198085L;
      long var14 = var2 ^ 86285874283661L;
      long var16 = var2 ^ 129654178339641L;
      if (G && I && !var1.field_53333) {
         try {
            RadianceModule var18 = n;
            class_310 var19 = class_310.method_1551();
            if (!y(var0, var8, var18, var19) || _u >= 128) {
               return;
            }

            double var20 = Math.sqrt(var1.field_53332);
            float var22 = var18.O.floatValue();
            if (var20 > (double)var22) {
               return;
            }

            RadiancePipeline.Inner_k var23 = (RadiancePipeline.Inner_k)u.get(var0.method_5628());
            long var24 = System.nanoTime();
            if (var23 == null) {
               var23 = new RadiancePipeline.Inner_k(b(var0.method_5628(), var12));
               u.put(var0.method_5628(), var23);
            }

            var23.s = var24;
            float var26 = 1.0F - c(var22 * 0.8F, var22, (float)var20);
            var26 *= D(var4, var19, (float)var20);
            if (var0 instanceof class_1309 var27 && var27.method_29504()) {
               var26 *= 1.0F - Math.min(1.0F, (float)var27.field_6213 / 10.0F);
            }

            int var38 = 0;
            float var28 = 0.0F;
            if (var18.Q.enabled() && var0 instanceof class_1309 var29 && var29.method_6063() > 0.0F) {
               float var30 = Math.clamp(var29.method_6032() / var29.method_6063(), 0.0F, 1.0F);
               var38 = 16740252;
               var28 = 0.9F * (1.0F - c(0.3F, 0.95F, var30));
            }

            if (var18.F.enabled() && var0 instanceof class_1542 var39) {
               int var41 = S[var39.method_6983().method_7932().ordinal()];
               if (var41 != 0) {
                  var38 = var41;
                  var28 = 0.8F;
               }
            }

            d(var23, var26, var0 == var19.field_1692, var38, var10, var28);
            int var40 = _u++;
            int var42 = var40 * 16;
            float var31 = Math.max(0.6F, 0.35F * Math.max(var1.field_53329, var1.field_53330));
            float var32 = var1.field_53329 * 0.5F + var31;
            class_243 var33 = var19.field_1773.method_19418().method_71156();
            l(
               Y,
               (float)(var1.field_53325 - var33.field_1352),
               (float)(var1.field_53326 - var33.field_1351),
               var14,
               (float)(var1.field_53327 - var33.field_1350),
               var32,
               -var31,
               var1.field_53330 + var31,
               var42
            );
            float var34 = r[var42 + 3] - r[var42 + 1];
            float var35 = Math.clamp(var34 / (150.0F * l), var0 instanceof class_1542 ? 0.6F : 0.5F, 1.0F);
            k(var42);
            p(var42, var6, var23, var35, (float)var20);
            M.add(var1);
            var1.setData(_W, new RadiancePipeline.Inner_b(B, var40));
         } catch (Throwable var36) {
            metric("draw_failures");
            c(var16, var36);
         }
      }
   }

   private static boolean y(class_1297 var0, long var1, RadianceModule var3, class_310 var4) {
      boolean var5 = false;
      if (!(var0 instanceof class_1657)) {
         class_1297 var10000 = var0;
         if (true) {
            if (var0 instanceof class_1542) {
               return var3.U.enabled();
            }

            var10000 = var0;
         }

         if (!(var10000 instanceof class_1531) && var0 instanceof class_1309) {
            String var6 = var3.H.get();
            byte var7 = -1;
            switch (var6.hashCode()) {
               case -254928903:
                  int var9 = 1060356300 - 6983;
                  int var10 = 1060356300 + 16057;
                  int var11 = (int)var1;
                  if (var6.equals("Monsters")) {
                     var7 = 0;
                  }
                  break;
               case 65921:
                  if (var6.equals("All")) {
                     var7 = 1;
                  }
            }

            byte var8 = var7;
            if (true) {
               switch (var7) {
                  case 0:
                     var8 = ((var0 instanceof class_1569) ? (byte)1 : (byte)0);
                     break;
                  case 1:
                     var8 = 1;
                     break;
                  default:
                     var8 = 0;
               }
            }

            return var8 != 0;
         } else {
            return false;
         }
      } else {
         return var3.E.enabled() && (var0 != var4.field_1724 || !var4.field_1690.method_31044().method_31034());
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      if (dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         return var1;
      } else {
         RadiancePipeline.Inner_b var4 = (RadiancePipeline.Inner_b)var0.getData(_W);
         if (var4 != null && var4.m == B && G && !MixinListener_YE.dissolving(var0)) {
            int var5 = 1006632960 | var4.s;
            return new dev.purxiy.features.radiance.RadianceHelper_N(var1, var1, () -> var5);
         } else {
            return var1;
         }
      }
   }

   public static void onDamage(@Nullable class_1297 var0, int var1, int var2) {
      if (var0 != null && (var1 >= 0 || var2 >= 0) && n.enabled() && n.R.enabled()) {
         class_310 var3 = class_310.method_1551();
         if (var0 == var3.field_1724) {
            s(F);
            s(_D);
         }

         RadiancePipeline.Inner_k var4 = (RadiancePipeline.Inner_k)u.get(var0.method_5628());
         if (var4 != null) {
            s(var4);
         }
      }
   }

   private static void s(RadiancePipeline.Inner_k var0) {
      var0.A = 1.0F;
      var0.r = 0.0F;
   }

   @Nullable
   public static class_4588 maskBuffer(int var0, class_1921 var1) {
      if ((var0 & 0xFF000000) != 1006632960) {
         return null;
      } else {
         int var2 = var0 & 0xFF;
         class_1921 var3 = var1.method_24295() ? var1 : (class_1921)var1.method_23289().orElse(null);
         return (class_4588)(G && var3 != null && var2 > 0 && var2 < 128 ? (var2 < 3 ? _v : _O).consumer(var2, var3) : RadiancePipeline.Inner_n.Q);
      }
   }

   public static void drawWorldMask() {
      long var0 = 121478522453270L;
      long var2 = var0 ^ 23617540845546L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         if (G) {
            try {
               if (_O.isEmpty()) {
                  return;
               }

               class_276 var4 = class_310.method_1551().method_1522();
               GpuTextureView var5 = var4.method_71640();
               if (var5 == null) {
                  _O.reset();
                  return;
               }

               J.ensure(var4.field_1482, var4.field_1481);
               _O.draw(J.W, var5, !_g);
               _g = true;
            } catch (Throwable var6) {
               metric("draw_failures");
               _O.reset();
               c(var2, var6);
            }
         }
      }
   }

   public static void hudProjection(int var0, int var1, float var2) {
      __.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / (float)var1, 0.05F, 100.0F);
   }

   public static float handLight(float[] var0) {
      System.arraycopy(Q, 0, var0, 0, Q.length);
      RadianceModule var1 = n;
      return !G || !var1.N.enabled() && !var1.o.enabled() ? 0.0F : C;
   }

   public static class_11659 handCollector(class_11659 var0) {
      if (!G) {
         return var0;
      } else {
         RadianceModule var1 = n;
         boolean var2 = var1.N.enabled();
         boolean var3 = var1.o.enabled();
         if (!var2 && !var3) {
            return var0;
         } else {
            _4.set(__).mul(RenderSystem.getModelViewMatrix());
            h(_P);
            h(N);
            E = false;
            b[0] = b[1] = null;
            return new dev.purxiy.features.radiance.RadianceHelper_N(var0, var0, new RadiancePipeline.Inner_g(var2, var3));
         }
      }
   }

   public static void submittingItem(@Nullable class_1799 var0) {
      E = var0 != null;
      if (var0 != null && !var0.method_7960()) {
         b[b[0] == null ? 0 : 1] = var0.method_7909();
      }
   }

   public static void drawHandMask() {
      long var0 = 138667453509371L;
      long var2 = var0 ^ 12897369050660L;
      long var4 = var0 ^ 5630823939079L;
      long var6 = var0 ^ 11188438005793L;
      if (G) {
         try {
            if (_v.isEmpty()) {
               return;
            }

            class_310 var8 = class_310.method_1551();
            class_746 var9 = var8.field_1724;
            long var10 = System.nanoTime();
            if ((float)(var10 - _2) > 2.5E8F) {
               F.restart();
               _D.restart();
            }

            _2 = var10;
            if (b[0] != d[0] || b[1] != d[1]) {
               _D.S = 0.0F;
            }

            d[0] = b[0];
            d[1] = b[1];
            RadianceModule var12 = n;
            float var13 = var9 == null ? 1.0F : Math.clamp(var9.method_6032() / Math.max(var9.method_6063(), 1.0F), 0.0F, 1.0F);
            int var14 = var12.Q.enabled() ? 16740252 : 0;
            float var15 = var12.Q.enabled() ? 0.9F * (1.0F - c(0.3F, 0.95F, var13)) : 0.0F;
            d(F, 1.0F, false, var14, var2, var15);
            int var16 = var14;
            float var17 = var15;
            if (var12.F.enabled() && var9 != null) {
               int var18 = S[Math.max(var9.method_6047().method_7932().ordinal(), var9.method_6079().method_7932().ordinal())];
               if (var18 != 0 && var15 < 0.5F) {
                  var16 = var18;
                  var17 = 0.8F;
               }
            }

            d(_D, 1.0F, false, var16, var2, var17);
            W(var6, 1, F, _P);
            W(var6, 2, _D, N);
            class_276 var21 = var8.method_1522();
            GpuTextureView var19 = var21.method_71640();
            if (var19 == null) {
               _v.reset();
               return;
            }

            J.ensure(var21.field_1482, var21.field_1481);
            _v.draw(J.W, var19, !_g);
            _g = true;
            _H = true;
         } catch (Throwable var20) {
            metric("draw_failures");
            _v.reset();
            c(var4, var20);
         }
      }
   }

   private static void W(long var0, int var2, RadiancePipeline.Inner_k var3, float[] var4) {
      long var5;
      int var9;
      label25: {
         int var8;
         label24: {
            var5 = var0 ^ 41828547878478L;
            short var10002 = 18702;
            long var10003 = 7349952083643885549L ^ var0;
            var8 = var2 * 16;
            boolean var7 = false;
            float[] var10000 = var4;
            int var10001 = 0;
            if (!var7) {
               float[] var10 = r;
               if (var0 > 0L) {
                  System.arraycopy(var4, 0, r, var8, 4);
                  k(var8);
                  if (!(r[var8] >= r[var8 + 2])) {
                     float var11;
                     var9 = (var11 = r[var8 + 1] - r[var8 + 3]) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                     if (var7) {
                        break label25;
                     }

                     if (var9 < 0) {
                        break label24;
                     }
                  }

                  var10000 = r;
                  var10001 = var8;
                  var10 = r;
               }

               var10000[var10001] = var10[var8 + 1] = 0.0F;
               var10000 = r;
               var10001 = var8 + 2;
            }

            var10000[var10001] = r[var8 + 3] = -1.0F;
         }

         var9 = var8;
      }

      p(var9, var5, var3, 1.0F, 0.0F);
   }

   private static void n(class_630 var0, long var1, class_4587 var3, float[] var4) {
      long var5 = var1 ^ 0L;
      long var7 = var1 ^ 128227297002543L;
      boolean var14 = false;
      ModelPartAccessor var15 = (ModelPartAccessor)(Object)var0;
      if (true) {
         if (!var0.field_3665) {
            return;
         }

         var3.method_22903();
         var0.method_22703(var3);
      }

      if (!var0.field_38456) {
         Matrix4f var16 = var3.method_23760().method_23761();
         Iterator var17 = var15.purxiy$cubes().iterator();

         while (var17.hasNext()) {
            Object var10000 = var17;
            if (var1 >= 0L) {
               var10000 = var17.next();
            }

            label65:
            while (true) {
               class_628 var18 = (class_628)var10000;
               int var19 = 0;

               while (true) {
                  if (var19 >= a(14210, 6104810158522446572L ^ var1)) {
                     break label65;
                  }

                  var10000 = var16;
                  if (var1 < 0L) {
                     break;
                  }

                  float var10001 = ((var19 & 1) == 0 ? var18.field_3645 : var18.field_3648) / 16.0F;
                  float var10002 = ((var19 & 2) == 0 ? var18.field_3644 : var18.field_3647) / 16.0F;
                  float var10 = ((var19 & 4) == 0 ? var18.field_3643 : var18.field_3646) / 16.0F;
                  float var11 = var10002;
                  float var12 = var10001;
                  p(var7, var16, var12, var11, var10, var4);
                  var19++;
                  if (false) {
                     break label65;
                  }
               }
            }

            if (var1 > 1L) {
            }
         }
      }

      Iterator var20 = var15.purxiy$children().values().iterator();

      while (true) {
         Object var22;
         if (var20.hasNext()) {
            var22 = var20.next();
         } else {
            var22 = var3;
            if (var1 >= 1L) {
               var3.method_22909();
               return;
            }
         }

         class_630 var21 = (class_630)var22;
         if (var1 >= 0L) {
            n(var21, var5, var3, var4);
         }
      }
   }

   private static void p(long var0, Matrix4f var2, float var3, float var4, float var5, float[] var6) {
      var2.transform(T.set(var3, var4, var5, 1.0F));
      _4.transform(T);
      boolean var7 = false;
      float var10000 = T.w;
      if (!var7) {
         float var10001 = 1.0E-4F;
         if (var0 >= 0L) {
            if (T.w <= 1.0E-4F) {
               return;
            }

            var10000 = T.x / T.w * 0.5F + 0.5F;
            var10001 = (float)c;
         }

         var10000 *= var10001;
      }

      float var8 = var10000;
      float var9 = (T.y / T.w * 0.5F + 0.5F) * (float)k;
      var6[0] = Math.min(var6[0], var8);
      var6[1] = Math.min(var6[1], var9);
      var6[2] = Math.max(var6[2], var8);
      var6[3] = Math.max(var6[3], var9);
   }

   private static void d(RadiancePipeline.Inner_k var0, float var1, boolean var2, int var3, long var4, float var6) {
      float var10 = 0.0F;
      float var11 = 0.0F;
      byte var7;
      RadiancePipeline.Inner_k var10000;
      float var10001;
      float var10002;
      label48: {
         float var8 = 1.0F - (float)Math.exp((double)(-K) * 9.0);
         var7 = 0;
         var10000 = var0;
         if (var4 > 0L) {
            var10001 = var0.j;
            var10002 = var1;
            if (var7 != 0) {
               break label48;
            }

            var0.j = var0.j + (var1 - var0.j) * var8;
            var10000 = var0;
         }

         var10001 = var10000.i;
         var10002 = var2 ? 1.0F : 0.0F;
      }

      label42: {
         var10000.i = var10001 + (var10002 - var0.i) * (1.0F - (float)Math.exp((double)(-K) * 8.0));
         var0.S = Math.min(1.0F, var0.S + K / 0.6F);
         var0.A = var0.A * (float)Math.exp((double)(-K) * 5.0);
         var0.r = Math.min(1.0F, var0.r + K / 0.7F);
         var10 = var0.I;
         label41:
         if (var7 == 0) {
            if (var0.I <= 0.001F) {
               var10 = var6;
               if (var7 != 0) {
                  break label41;
               }

               if (var6 > 0.0F) {
                  var11 = 1.0F;
                  break label42;
               }
            }

            var10 = 1.0F;
         }

         var11 = var10 - (float)Math.exp((double)(-K) * 4.0);
      }

      float var9 = var11;
      int var12 = var7;
      if (var4 >= 0L) {
         if (var7 != 0) {
            return;
         }

         float var23;
         var12 = (var23 = var6 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
      }

      if (var12 > 0) {
         short var10003 = 24655;
         long var10004 = 3618742293633857721L ^ var4;
         int var13 = var3 >> 16;
         var10003 = 27588;
         var10004 = 6080451986739852070L ^ var4;
         var0.B = var0.B + ((float)(var13 & 0xFF) / 255.0F - var0.B) * var9;
         var10003 = 14210;
         var10004 = 6104790011416194913L ^ var4;
         int var14 = var3 >> 8;
         var10003 = 32187;
         var10004 = 225618275477185896L ^ var4;
         var0.x = var0.x + ((float)(var14 & 0xFF) / 255.0F - var0.x) * var9;
         var10003 = 32187;
         var10004 = 225618275477185896L ^ var4;
         var0.u = var0.u + ((float)(var3 & 0xFF) / 255.0F - var0.u) * var9;
      }

      var0.I = var0.I + (var6 - var0.I) * (1.0F - (float)Math.exp((double)(-K) * 4.0));
   }

   private static void p(int var0, long var1, RadiancePipeline.Inner_k var3, float var4, float var5) {
      r[var0 + 4] = var3.B;
      r[var0 + 5] = var3.x;
      short var10002 = 15150;
      long var10003 = 6871203251932711809L ^ var1;
      r[var0 + 6] = var3.u;
      var10002 = 25920;
      var10003 = 2755116150531724778L ^ var1;
      r[var0 + 7] = var3.I;
      var10002 = 14210;
      var10003 = 6104829091019147050L ^ var1;
      r[var0 + 8] = var3.j;
      var10002 = 12642;
      var10003 = 6742488737466171854L ^ var1;
      r[var0 + 9] = var3.i;
      var10002 = 13642;
      var10003 = 7495051825612703228L ^ var1;
      r[var0 + 10] = var3.A;
      var10002 = 15036;
      var10003 = 2023451850982017567L ^ var1;
      r[var0 + 11] = var3.r;
      var10002 = 26420;
      var10003 = 3593983925473154975L ^ var1;
      r[var0 + 12] = c(0.0F, 1.0F, var3.S);
      var10002 = 27640;
      var10003 = 548203916761144137L ^ var1;
      r[var0 + 13] = var4;
      var10002 = 11556;
      var10003 = 4019260727347043714L ^ var1;
      r[var0 + 14] = var3.q;
      var10002 = 1413;
      var10003 = 3824477821829477666L ^ var1;
      r[var0 + 15] = var5;
   }

   private static void l(Matrix4f var0, float var1, float var2, long var3, float var5, float var6, float var7, float var8, int var9) {
      float var11 = Float.POSITIVE_INFINITY;
      float var12 = Float.POSITIVE_INFINITY;
      float var13 = Float.NEGATIVE_INFINITY;
      float var14 = Float.NEGATIVE_INFINITY;
      boolean var10 = false;
      int var15 = 0;

      while (true) {
         short var10001 = 14086;
         long var10002 = 9126454023318946409L ^ var3;
         label50:
         if (var15 < 8) {
            if (var10) {
               break;
            }

            var0.transform(
               T.set(var1 + ((var15 & 1) == 0 ? -var6 : var6), var2 + ((var15 & 2) == 0 ? var7 : var8), var5 + ((var15 & 4) == 0 ? -var6 : var6), 1.0F)
            );
            Vector4f var10000 = T;
            if (!var10) {
               label57: {
                  float var18 = T.w;
                  float var19 = 0.05F;
                  if (var3 > 1L) {
                     if (!(T.w <= 0.05F)) {
                        break label57;
                     }

                     var18 = 0.0F;
                     var19 = 0.0F;
                  }

                  var12 = var19;
                  var11 = var18;
                  if (var3 < 1L) {
                     break;
                  }

                  var13 = (float)c;
                  var14 = (float)k;
                  if (!var10) {
                     break label50;
                  }
               }

               var10000 = T;
            }

            float var16 = (var10000.x / T.w * 0.5F + 0.5F) * (float)c;
            float var17 = (T.y / T.w * 0.5F + 0.5F) * (float)k;
            var11 = Math.min(var11, var16);
            var12 = Math.min(var12, var17);
            var13 = Math.max(var13, var16);
            var14 = Math.max(var14, var17);
            var15++;
            if (!var10) {
               continue;
            }
         }

         r[var9] = var11;
         if (var3 >= 0L) {
            r[var9 + 1] = var12;
            r[var9 + 2] = var13;
            r[var9 + 3] = var14;
         }
         break;
      }
   }

   private static void k(int var0) {
      r[var0] = Math.max(0.0F, r[var0]);
      r[var0 + 1] = Math.max(0.0F, r[var0 + 1]);
      r[var0 + 2] = Math.min((float)c, r[var0 + 2]);
      r[var0 + 3] = Math.min((float)k, r[var0 + 3]);
   }

   private static float D(long var0, class_310 var2, float var3) {
      class_5636 var5 = var2.field_1773.method_19418().method_19334();
      boolean var4 = false;

      float var6;
      label59: {
         var6 = switch (var5) {
            case field_27886 -> 30.0F;
            case field_27885, field_27887 -> 3.0F;
            default -> Float.MAX_VALUE;
         };
         class_746 var7 = var2.field_1724;
         class_746 var8 = var7;
         boolean var10001 = var4;
         if (var0 >= 1L) {
            if (!var4) {
               if (var7 == null) {
                  break label59;
               }

               var8 = var7;
            }

            var10001 = var4;
         }

         label60: {
            if (!var10001) {
               if (var8.method_6059(class_1294.field_5919)) {
                  break label60;
               }

               var8 = var7;
            }

            boolean var9 = var8.method_6059(class_1294.field_38092);
            if (var4) {
               return !var9 ? 1.0F : 1.0F - c(var6 * 0.45F, var6, var3);
            }

            if (!var9) {
               break label59;
            }
         }

         var6 = Math.min(var6, 8.0F);
      }

      if (var4) {
         return var6 - c(var6 * 0.45F, var6, var3);
      } else {
         float var12;
         return ((var12 = var6 - (Float.MAX_VALUE)) == 0.0F ? true : (var12 < 0.0F ? false : false)) ? 1.0F : 1.0F - c(var6 * 0.45F, var6, var3);
      }
   }

   public static void composite() {
      int var3x = 0;
      int var4 = 0;
      long var0 = 140311344786512L;
      int var2 = (int)((var0 ^ 90224095154341L) >>> 48);
      long var3 = (var0 ^ 90224095154341L) << 16 >>> 16;
      long var5 = var0 ^ 10865159809377L;
      long var7 = var0 ^ 99208669285071L;
      long var9 = var0 ^ 85615026325362L;
      long var11 = var0 ^ 104185125830088L;
      long var10001 = var0 ^ 5039089513311L;
      int var13 = (int)((var0 ^ 5039089513311L) >>> 32);
      int var14 = (int)((var0 ^ 5039089513311L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var0 ^ 20182336809601L;
      long var18 = var0 ^ 5075725549228L;
      long var20 = var0 ^ 210341425073L;
      long var22 = (var0 ^ 44062426295879L) >>> 32;
      int var24 = (int)((var0 ^ 44062426295879L) << 32 >>> 32);
      long var25 = var0 ^ 140168187192423L;
      long var27 = var0 ^ 50715737313071L;
      boolean var33 = _g;
      _g = false;
      if (G && var33) {
         long var34 = System.nanoTime();

         try {
            class_310 var36 = class_310.method_1551();
            class_276 var37 = var36.method_1522();
            GpuTextureView var38 = var37.method_71639();
            if (var38 == null || !J.fits(var37.field_1482, var37.field_1481)) {
               return;
            }

            int var39 = V(var27);
            if (!w((char)var2, var39, var3)) {
               return;
            }

            GpuDevice var40 = RenderSystem.getDevice();
            CommandEncoder var41 = var40.createCommandEncoder();
            r(var40, var9);
            w(var7, var41, var39);
            int var42 = g(var41, var39, var20);
            class_12137 var43 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            GpuQuery var44 = z ? a(var5, var41) : null;

            try {
               int var45 = a * 6;
               int var59 = -941737950 + -((char)-5626);
               int var63 = -941869020 - -((char)-7041);
               T(var41, "coarse field", J.X, var11, true, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_SEED, var45, _l_var3x -> {
                  int var10001x = -690345690 + -((char)-15199);
                  int var10002x = -690345690 + -((char)-19262);
                  int var10003x = (int)var16;
                  _l_var3x.bindTexture("MaskSampler", J.W, var43);
               });
               GpuTextureView var46 = J.X;
               GpuTextureView var47 = J.b;

               for (int var48 = 0; var48 < var42; var48++) {
                  GpuTextureView var49 = var46;
                  long var50 = (long)var48 * (long)h;
                  var63 = -941737950 + -((char)-5607);
                  String var60 = "flood " + var48;
                  boolean var68 = var48 == 0;
                  RenderPipeline var71 = dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_FLOOD;
                  Consumer<RenderPass> var29 = var7x -> {
                     long var8 = var22 << 32 | (long)var24 << 32 >>> 32;
                     var7x.setUniform(
                        a(-761778840 - -((char)-3348), -761647770 + -((char)-20046), (int)var8), e.slice(var50, c(11414, 2152402673799463029L ^ var8))
                     );
                     var7x.bindTexture(a(-761778840 - -((char)-3342), 761647770 + (char)-14482, (int)var8), var49, var43);
                  };
                  RenderPipeline var31 = var71;
                  boolean var32 = var68;
                  T(var41, var60, var47, var11, var32, var31, var45, var29);
                  var46 = var47;
                  var47 = var49;
               }

               GpuTextureView var57 = var46;
               int var61 = -941737950 + -((char)-5604);
               var63 = -941737950 + -((char)-531);
               T(var41, "field", J.z, var11, true, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_REFINE, var45, var5x -> {
                  long var6 = (long)var13 << 32 | (long)var3x << 48 >>> 32 | (long)var4 << 48 >>> 48;
                  var5x.bindTexture(a(-2030143230 - -17497, -2030143230 - -13496, (int)var6), J.W, var43);
                  var5x.bindTexture(a(-2030143230 - -17489, -2030143230 - -20125, (int)var6), var57, var43);
               });
               int var62 = -941737950 + -((char)-5615);
               var63 = -941737950 + -((char)-4205);
               T(var41, "light", var38, var11, false, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE, var45, _l_var3x -> {
                  int var10001x = -1260631260 - -((char)-24744);
                  int var10002x = -1260631260 - -((char)-25955);
                  int var10003x = (int)var25;
                  _l_var3x.bindTexture("MaskSampler", J.W, var43);
                  var10001x = -1260631260 - -((char)-24753);
                  var10002x = -1260631260 - -20585;
                  var10003x = (int)var25;
                  _l_var3x.bindTexture("FieldSampler", J.z, var43);
               });
            } finally {
               if (var44 != null) {
                  var41.timerQueryEnd(var44);
                  _M = var44;
               }
            }

            if (z) {
               _o = _o + (double)(System.nanoTime() - var34) / 1000000.0;
            }
         } catch (Throwable var56) {
            int var58 = -941869020 - -((char)-8485);
            metric("draw_failures");
            c(var18, var56);
         }
      }
   }

   private static void T(CommandEncoder var0, String var1, GpuTextureView var2, long var3, boolean var5, RenderPipeline var6, int var7, Consumer<com.mojang.blaze3d.systems.RenderPass> var8) {
      int var1x = 0;
      int var9 = (int)((var3 ^ 52103794805486L) >>> 56);
      long var10 = (var3 ^ 52103794805486L) << 8 >>> 8;
      boolean var12 = false;
      RenderPass var13 = var0.createRenderPass(() -> {
         long var4 = (long)var1x << 56 | var10 << 8 >>> 8;
         return a(-426108570 + -((char)-24493), 426108570 + (char)-19446, (int)var4) + var1;
      }, var2, var5 ? OptionalInt.of(0) : OptionalInt.empty());

      try {
         var13.setPipeline(var6);
         var13.setUniform("PurxiyRadiance", j);
         var13.setUniform("PurxiyRadianceSlots", p);
         var8.accept(var13);
         var13.draw(0, var7);
         metric("drawn");
      } catch (Throwable var17) {
         if (var13 != null) {
            try {
               var13.close();
            } catch (Throwable var16) {
               var17.addSuppressed(var16);
            }
         }

         throw var17;
      }

      if (var13 != null) {
         var13.close();
      }
   }
   private static int V(long var0) {
      float var3 = k() * _9;
      boolean var2 = false;
      float var4 = D() * 2.05F * _s;
      float var5 = Math.max(var3, var4);
      int var6 = 1;

      float var10;
      float var10000;
      label69:
      while (true) {
         if (var6 < _u) {
            short var10002 = 24655;
            long var10003 = 3618781841742478105L ^ var0;
            int var10001 = var6 * 16;
            var10002 = 26087;
            var10003 = 202971400305688249L ^ var0;
            var10000 = r[var10001 + 11];
            if (!var2) {
               var10 = 1.0F;
               if (var2) {
                  break;
               }

               float var14;
               int var7 = (var14 = var10000 - 1.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
               if (var0 >= 1L) {
                  if (var7 < 0) {
                     var5 = Math.max(var5, 52.0F);
                  } else {
                     var6++;
                     if (!var2) {
                        continue;
                     }

                     if (var0 > 0L) {
                        var10000 = X;
                        var10 = 0.01F;
                        break;
                     }
                  }
               } else {
                  if (var7 == 0) {
                     continue;
                  }

                  if (var0 > 0L) {
                     var10000 = X;
                     var10 = 0.01F;
                     break;
                  }
               }
            } else {
               var5 = var10000;
            }
         } else if (var0 > 0L) {
            var10000 = X;
            var10 = 0.01F;
            break;
         }

         do {
            if (var0 >= 1L) {
               if (var2) {
                  var6++;
                  if (!var2) {
                     continue label69;
                  }
               }
            } else if (!var2) {
               continue label69;
            }
         } while (var0 <= 0L);

         var10000 = X;
         var10 = 0.01F;
         break;
      }

      float var15;
      int var8 = (var15 = var10000 - var10) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
      if (!var2) {
         if (var8 > 0) {
            var5 = Math.max(var5, 12.0F);
         }

         short var9 = 30367;
         long var11 = 1068463773876825582L ^ var0;
         var8 = Math.min(126, (int)Math.ceil((double)((_p + var5) * l + 3.0F)));
      }

      return var8;
   }

   private static boolean w(char param0, int param1, long param2) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 0
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: lload 2
      // 006: bipush 16
      // 008: lshl
      // 009: bipush 16
      // 00b: lushr
      // 00c: lor
      // 00d: lstore 4
      // 00f: bipush 0
      // 010: putstatic dev/purxiy/features/radiance/y.a I
      // 013: getstatic dev/purxiy/features/radiance/y._u I
      // 016: bipush 4
      // 017: imul
      // 018: newarray 6
      // 01a: astore 7
      // 01c: bipush 0
      // 01d: bipush 0
      // 01e: istore 8
      // 020: istore 6
      // 022: bipush 1
      // 023: istore 9
      // 025: iload 9
      // 027: getstatic dev/purxiy/features/radiance/y._u I
      // 02a: if_icmpge 155
      // 02d: iload 9
      // 02f: sipush 24655
      // 032: ldc2_w 3618645357368714387
      // 035: lload 4
      // 037: lxor
      // 038: invokestatic dev/purxiy/features/radiance/y.a (IJ)I
      // 03b: imul
      // 03c: istore 10
      // 03e: iload 6
      // 040: lload 2
      // 041: lconst_0
      // 042: lcmp
      // 043: iflt 04b
      // 046: ifne 150
      // 049: iload 6
      // 04b: iload 0
      // 04c: iflt 067
      // 04f: ifne 165
      // 052: getstatic dev/purxiy/features/radiance/y.r [F
      // 055: iload 10
      // 057: lload 2
      // 058: lconst_1
      // 059: lcmp
      // 05a: ifle 07c
      // 05d: bipush 2
      // 05e: iadd
      // 05f: faload
      // 060: getstatic dev/purxiy/features/radiance/y.r [F
      // 063: iload 10
      // 065: faload
      // 066: fcmpg
      // 067: iflt 14d
      // 06a: getstatic dev/purxiy/features/radiance/y.r [F
      // 06d: iload 10
      // 06f: sipush 14210
      // 072: ldc2_w 6104851522909041483
      // 075: lload 4
      // 077: lxor
      // 078: invokestatic dev/purxiy/features/radiance/y.a (IJ)I
      // 07b: iadd
      // 07c: faload
      // 07d: ldc_w 0.002
      // 080: fcmpg
      // 081: iload 6
      // 083: lload 2
      // 084: lconst_0
      // 085: lcmp
      // 086: iflt 098
      // 089: ifne 096
      // 08c: ifgt 094
      // 08f: iload 6
      // 091: ifeq 14d
      // 094: iload 9
      // 096: iload 6
      // 098: iload 0
      // 099: iflt 0a0
      // 09c: ifne 0a6
      // 09f: bipush 3
      // 0a0: if_icmpge 0ae
      // 0a3: getstatic dev/purxiy/features/radiance/y._H Z
      // 0a6: ifne 0ae
      // 0a9: iload 6
      // 0ab: ifeq 14d
      // 0ae: fconst_0
      // 0af: getstatic dev/purxiy/features/radiance/y.r [F
      // 0b2: iload 10
      // 0b4: faload
      // 0b5: iload 1
      // 0b6: i2f
      // 0b7: fsub
      // 0b8: invokestatic java/lang/Math.max (FF)F
      // 0bb: fstore 11
      // 0bd: iload 6
      // 0bf: fconst_0
      // 0c0: getstatic dev/purxiy/features/radiance/y.r [F
      // 0c3: iload 10
      // 0c5: bipush 1
      // 0c6: iadd
      // 0c7: faload
      // 0c8: iload 1
      // 0c9: i2f
      // 0ca: fsub
      // 0cb: invokestatic java/lang/Math.max (FF)F
      // 0ce: fstore 12
      // 0d0: lload 2
      // 0d1: lconst_1
      // 0d2: lcmp
      // 0d3: iflt 152
      // 0d6: getstatic dev/purxiy/features/radiance/y.c I
      // 0d9: i2f
      // 0da: getstatic dev/purxiy/features/radiance/y.r [F
      // 0dd: iload 10
      // 0df: bipush 2
      // 0e0: iadd
      // 0e1: faload
      // 0e2: iload 1
      // 0e3: i2f
      // 0e4: fadd
      // 0e5: invokestatic java/lang/Math.min (FF)F
      // 0e8: fstore 13
      // 0ea: ifne 150
      // 0ed: getstatic dev/purxiy/features/radiance/y.k I
      // 0f0: i2f
      // 0f1: getstatic dev/purxiy/features/radiance/y.r [F
      // 0f4: iload 10
      // 0f6: bipush 3
      // 0f7: iadd
      // 0f8: faload
      // 0f9: iload 1
      // 0fa: i2f
      // 0fb: fadd
      // 0fc: invokestatic java/lang/Math.min (FF)F
      // 0ff: fstore 14
      // 101: fload 11
      // 103: fload 13
      // 105: lload 2
      // 106: lconst_1
      // 107: lcmp
      // 108: ifle 113
      // 10b: fcmpl
      // 10c: ifge 14d
      // 10f: fload 12
      // 111: fload 14
      // 113: fcmpl
      // 114: iload 0
      // 115: iflt 11d
      // 118: iflt 120
      // 11b: iload 6
      // 11d: ifeq 14d
      // 120: aload 7
      // 122: iload 8
      // 124: bipush 4
      // 125: imul
      // 126: fload 11
      // 128: fastore
      // 129: aload 7
      // 12b: iload 8
      // 12d: bipush 4
      // 12e: imul
      // 12f: bipush 1
      // 130: iadd
      // 131: fload 12
      // 133: fastore
      // 134: aload 7
      // 136: iload 8
      // 138: bipush 4
      // 139: imul
      // 13a: bipush 2
      // 13b: iadd
      // 13c: fload 13
      // 13e: fastore
      // 13f: aload 7
      // 141: iload 8
      // 143: bipush 4
      // 144: imul
      // 145: bipush 3
      // 146: iadd
      // 147: fload 14
      // 149: fastore
      // 14a: iinc 8 1
      // 14d: iinc 9 1
      // 150: iload 6
      // 152: ifeq 025
      // 155: iload 8
      // 157: iload 0
      // 158: iflt 03c
      // 15b: iload 6
      // 15d: ifne 166
      // 160: ifne 165
      // 163: bipush 0
      // 164: ireturn
      // 165: bipush 1
      // 166: istore 9
      // 168: iload 9
      // 16a: ifeq 2ec
      // 16d: bipush 0
      // 16e: lload 2
      // 16f: lconst_1
      // 170: lcmp
      // 171: ifle 17c
      // 174: istore 9
      // 176: iload 6
      // 178: ifne 37e
      // 17b: bipush 0
      // 17c: istore 10
      // 17e: iload 10
      // 180: iload 8
      // 182: if_icmpge 2e1
      // 185: iload 9
      // 187: iload 6
      // 189: ifne 16a
      // 18c: iload 6
      // 18e: iload 0
      // 18f: iflt 385
      // 192: ifne 19c
      // 195: ifne 2e1
      // 198: iload 10
      // 19a: bipush 1
      // 19b: iadd
      // 19c: istore 11
      // 19e: iload 11
      // 1a0: iload 8
      // 1a2: if_icmpge 2d3
      // 1a5: aload 7
      // 1a7: iload 10
      // 1a9: bipush 4
      // 1aa: imul
      // 1ab: iload 6
      // 1ad: ifne 3f0
      // 1b0: faload
      // 1b1: aload 7
      // 1b3: iload 11
      // 1b5: iload 0
      // 1b6: iflt 1e7
      // 1b9: bipush 4
      // 1ba: iload 6
      // 1bc: ifne 1e6
      // 1bf: imul
      // 1c0: bipush 2
      // 1c1: iadd
      // 1c2: faload
      // 1c3: fcmpg
      // 1c4: lload 2
      // 1c5: lconst_0
      // 1c6: lcmp
      // 1c7: iflt 2d0
      // 1ca: ifgt 2cb
      // 1cd: aload 7
      // 1cf: iload 11
      // 1d1: bipush 4
      // 1d2: imul
      // 1d3: faload
      // 1d4: aload 7
      // 1d6: iload 10
      // 1d8: lload 2
      // 1d9: lconst_0
      // 1da: lcmp
      // 1db: ifle 1e5
      // 1de: iload 6
      // 1e0: ifne 20c
      // 1e3: bipush 4
      // 1e4: imul
      // 1e5: bipush 2
      // 1e6: iadd
      // 1e7: faload
      // 1e8: fcmpg
      // 1e9: iload 0
      // 1ea: iflt 2d0
      // 1ed: ifgt 2cb
      // 1f0: aload 7
      // 1f2: iload 10
      // 1f4: bipush 4
      // 1f5: imul
      // 1f6: bipush 1
      // 1f7: iadd
      // 1f8: faload
      // 1f9: aload 7
      // 1fb: iload 11
      // 1fd: lload 2
      // 1fe: lconst_1
      // 1ff: lcmp
      // 200: iflt 231
      // 203: bipush 4
      // 204: imul
      // 205: bipush 3
      // 206: iload 6
      // 208: ifne 230
      // 20b: iadd
      // 20c: faload
      // 20d: fcmpg
      // 20e: iload 0
      // 20f: iflt 2d0
      // 212: ifgt 2cb
      // 215: aload 7
      // 217: iload 11
      // 219: bipush 4
      // 21a: imul
      // 21b: lload 2
      // 21c: lconst_1
      // 21d: lcmp
      // 21e: ifle 228
      // 221: iload 6
      // 223: ifne 2b5
      // 226: bipush 1
      // 227: iadd
      // 228: faload
      // 229: aload 7
      // 22b: iload 10
      // 22d: bipush 4
      // 22e: imul
      // 22f: bipush 3
      // 230: iadd
      // 231: faload
      // 232: fcmpg
      // 233: iload 0
      // 234: iflt 2d0
      // 237: ifgt 2cb
      // 23a: aload 7
      // 23c: iload 10
      // 23e: bipush 4
      // 23f: imul
      // 240: aload 7
      // 242: iload 10
      // 244: bipush 4
      // 245: imul
      // 246: faload
      // 247: aload 7
      // 249: iload 11
      // 24b: bipush 4
      // 24c: imul
      // 24d: faload
      // 24e: invokestatic java/lang/Math.min (FF)F
      // 251: fastore
      // 252: aload 7
      // 254: iload 10
      // 256: bipush 4
      // 257: imul
      // 258: bipush 1
      // 259: iadd
      // 25a: aload 7
      // 25c: iload 10
      // 25e: bipush 4
      // 25f: imul
      // 260: bipush 1
      // 261: iadd
      // 262: faload
      // 263: aload 7
      // 265: iload 11
      // 267: bipush 4
      // 268: imul
      // 269: bipush 1
      // 26a: iadd
      // 26b: faload
      // 26c: invokestatic java/lang/Math.min (FF)F
      // 26f: fastore
      // 270: aload 7
      // 272: iload 10
      // 274: bipush 4
      // 275: imul
      // 276: bipush 2
      // 277: iadd
      // 278: aload 7
      // 27a: iload 10
      // 27c: bipush 4
      // 27d: imul
      // 27e: bipush 2
      // 27f: iadd
      // 280: faload
      // 281: aload 7
      // 283: iload 11
      // 285: bipush 4
      // 286: imul
      // 287: bipush 2
      // 288: iadd
      // 289: faload
      // 28a: invokestatic java/lang/Math.max (FF)F
      // 28d: fastore
      // 28e: aload 7
      // 290: iload 10
      // 292: bipush 4
      // 293: imul
      // 294: bipush 3
      // 295: iadd
      // 296: aload 7
      // 298: iload 10
      // 29a: bipush 4
      // 29b: imul
      // 29c: bipush 3
      // 29d: iadd
      // 29e: faload
      // 29f: aload 7
      // 2a1: iload 11
      // 2a3: bipush 4
      // 2a4: imul
      // 2a5: bipush 3
      // 2a6: iadd
      // 2a7: faload
      // 2a8: invokestatic java/lang/Math.max (FF)F
      // 2ab: fastore
      // 2ac: iinc 8 -1
      // 2af: aload 7
      // 2b1: iload 8
      // 2b3: bipush 4
      // 2b4: imul
      // 2b5: aload 7
      // 2b7: iload 11
      // 2b9: bipush 4
      // 2ba: imul
      // 2bb: bipush 4
      // 2bc: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 2bf: iload 0
      // 2c0: iflt 2dc
      // 2c3: iload 6
      // 2c5: bipush 1
      // 2c6: istore 9
      // 2c8: ifeq 2d3
      // 2cb: iinc 11 1
      // 2ce: iload 6
      // 2d0: ifeq 19e
      // 2d3: iinc 10 1
      // 2d6: lload 2
      // 2d7: lconst_1
      // 2d8: lcmp
      // 2d9: ifle 408
      // 2dc: iload 6
      // 2de: ifeq 17e
      // 2e1: lload 2
      // 2e2: lconst_0
      // 2e3: lcmp
      // 2e4: ifle 2f0
      // 2e7: iload 6
      // 2e9: ifeq 168
      // 2ec: iload 0
      // 2ed: iflt 176
      // 2f0: iload 8
      // 2f2: iload 6
      // 2f4: lload 2
      // 2f5: lconst_0
      // 2f6: lcmp
      // 2f7: ifle 309
      // 2fa: ifne 37f
      // 2fd: sipush 24655
      // 300: ldc2_w 3618645357368714387
      // 303: lload 4
      // 305: lxor
      // 306: invokestatic dev/purxiy/features/radiance/y.a (IJ)I
      // 309: if_icmple 37e
      // 30c: bipush 1
      // 30d: istore 10
      // 30f: iload 10
      // 311: iload 8
      // 313: if_icmpge 375
      // 316: aload 7
      // 318: bipush 0
      // 319: aload 7
      // 31b: bipush 0
      // 31c: faload
      // 31d: aload 7
      // 31f: iload 10
      // 321: bipush 4
      // 322: imul
      // 323: faload
      // 324: invokestatic java/lang/Math.min (FF)F
      // 327: fastore
      // 328: iload 0
      // 329: iflt 408
      // 32c: aload 7
      // 32e: bipush 1
      // 32f: aload 7
      // 331: bipush 1
      // 332: faload
      // 333: aload 7
      // 335: iload 10
      // 337: bipush 4
      // 338: imul
      // 339: bipush 1
      // 33a: iadd
      // 33b: faload
      // 33c: invokestatic java/lang/Math.min (FF)F
      // 33f: fastore
      // 340: aload 7
      // 342: bipush 2
      // 343: aload 7
      // 345: bipush 2
      // 346: faload
      // 347: aload 7
      // 349: iload 10
      // 34b: bipush 4
      // 34c: imul
      // 34d: bipush 2
      // 34e: iadd
      // 34f: faload
      // 350: invokestatic java/lang/Math.max (FF)F
      // 353: iload 6
      // 355: ifne 407
      // 358: fastore
      // 359: iload 6
      // 35b: aload 7
      // 35d: bipush 3
      // 35e: aload 7
      // 360: bipush 3
      // 361: faload
      // 362: aload 7
      // 364: iload 10
      // 366: bipush 4
      // 367: imul
      // 368: bipush 3
      // 369: iadd
      // 36a: faload
      // 36b: invokestatic java/lang/Math.max (FF)F
      // 36e: fastore
      // 36f: iinc 10 1
      // 372: ifeq 30f
      // 375: lload 2
      // 376: lconst_0
      // 377: lcmp
      // 378: iflt 340
      // 37b: bipush 1
      // 37c: istore 8
      // 37e: bipush 0
      // 37f: istore 10
      // 381: iload 10
      // 383: iload 8
      // 385: if_icmpge 419
      // 388: getstatic dev/purxiy/features/radiance/y.y [F
      // 38b: iload 10
      // 38d: bipush 4
      // 38e: imul
      // 38f: aload 7
      // 391: iload 10
      // 393: bipush 4
      // 394: imul
      // 395: faload
      // 396: f2d
      // 397: invokestatic java/lang/Math.floor (D)D
      // 39a: d2f
      // 39b: getstatic dev/purxiy/features/radiance/y.c I
      // 39e: i2f
      // 39f: fdiv
      // 3a0: fconst_2
      // 3a1: fmul
      // 3a2: fconst_1
      // 3a3: fsub
      // 3a4: fastore
      // 3a5: getstatic dev/purxiy/features/radiance/y.y [F
      // 3a8: iload 10
      // 3aa: bipush 4
      // 3ab: imul
      // 3ac: bipush 1
      // 3ad: iadd
      // 3ae: aload 7
      // 3b0: iload 10
      // 3b2: bipush 4
      // 3b3: imul
      // 3b4: bipush 1
      // 3b5: iadd
      // 3b6: faload
      // 3b7: f2d
      // 3b8: invokestatic java/lang/Math.floor (D)D
      // 3bb: d2f
      // 3bc: getstatic dev/purxiy/features/radiance/y.k I
      // 3bf: i2f
      // 3c0: fdiv
      // 3c1: fconst_2
      // 3c2: fmul
      // 3c3: fconst_1
      // 3c4: fsub
      // 3c5: fastore
      // 3c6: getstatic dev/purxiy/features/radiance/y.y [F
      // 3c9: iload 10
      // 3cb: bipush 4
      // 3cc: imul
      // 3cd: bipush 2
      // 3ce: iadd
      // 3cf: aload 7
      // 3d1: iload 10
      // 3d3: bipush 4
      // 3d4: imul
      // 3d5: bipush 2
      // 3d6: iadd
      // 3d7: faload
      // 3d8: f2d
      // 3d9: invokestatic java/lang/Math.ceil (D)D
      // 3dc: d2f
      // 3dd: getstatic dev/purxiy/features/radiance/y.c I
      // 3e0: i2f
      // 3e1: fdiv
      // 3e2: fconst_2
      // 3e3: fmul
      // 3e4: fconst_1
      // 3e5: fsub
      // 3e6: fastore
      // 3e7: getstatic dev/purxiy/features/radiance/y.y [F
      // 3ea: iload 10
      // 3ec: bipush 4
      // 3ed: imul
      // 3ee: bipush 3
      // 3ef: iadd
      // 3f0: aload 7
      // 3f2: iload 10
      // 3f4: bipush 4
      // 3f5: imul
      // 3f6: bipush 3
      // 3f7: iadd
      // 3f8: faload
      // 3f9: f2d
      // 3fa: invokestatic java/lang/Math.ceil (D)D
      // 3fd: d2f
      // 3fe: getstatic dev/purxiy/features/radiance/y.k I
      // 401: i2f
      // 402: fdiv
      // 403: fconst_2
      // 404: fmul
      // 405: fconst_1
      // 406: fsub
      // 407: fastore
      // 408: iload 6
      // 40a: iload 0
      // 40b: iflt 425
      // 40e: ifne 424
      // 411: iinc 10 1
      // 414: iload 6
      // 416: ifeq 381
      // 419: iload 8
      // 41b: lload 2
      // 41c: lconst_0
      // 41d: lcmp
      // 41e: iflt 40a
      // 421: putstatic dev/purxiy/features/radiance/y.a I
      // 424: bipush 1
      // 425: ireturn
      return true;
   }
   private static void w(long var0, CommandEncoder var2, int var3) {
      float var5 = k() * l;
      boolean var4 = false;
      float var6 = D() * l;
      Std140Builder var10000 = Std140Builder.intoBuffer(v.clear())
         .putVec4((float)c, (float)k, l, U)
         .putVec4(_p * l, H, _9, _s)
         .putVec4(var5, var6, 0.4F + 0.8F * w, _K)
         .putVec4(Q[0], Q[1], Q[2], C)
         .putVec4(Q[3], Q[4], Q[5], (float)var3);
      short var10002 = 15150;
      long var10003 = 6871118007141721482L ^ var0;
      float var10001 = Q[6];
      short var16 = 23219;
      long var10004 = 6715228579845538845L ^ var0;
      float var13 = Q[7];
      short var18 = 14210;
      long var10005 = 6104842777376811297L ^ var0;
      Std140Builder var7 = var10000.putVec4(var10001, var13, Q[8], X);
      int var8 = 0;

      label57:
      while (true) {
         short var12 = 24655;
         long var14 = 3618654341672320761L ^ var0;
         if (var8 < 16) {
            var10000 = var7.putVec4(y[var8 * 4], y[var8 * 4 + 1], y[var8 * 4 + 2], y[var8 * 4 + 3]);
            if (var4) {
               break;
            }

            var8++;
            if (!var4) {
               continue;
            }
         }

         do {
            var2.writeToBuffer(j.slice(), var7.get());
            if (var0 > 0L) {
               var10000 = Std140Builder.intoBuffer(g.clear());
               break label57;
            }

            var8++;
         } while (!var4);
      }

      Std140Builder var10 = var10000;
      byte var9 = 0;

      label42:
      while (true) {
         var10002 = 24655;
         var10003 = 3618654341672320761L ^ var0;
         if (var9 < _u * 16) {
            var10.putVec4(r[var9], r[var9 + 1], r[var9 + 2], r[var9 + 3]);
            if (var0 > 1L) {
               if (var4) {
                  break;
               }

               var9 += 4;
            }

            if (!var4) {
               continue;
            }
         }

         while (var0 < 0L) {
            if (var0 > 1L) {
               if (var4) {
                  return;
               }

               var9 += 4;
            }

            if (!var4) {
               continue label42;
            }
         }

         var2.writeToBuffer(p.slice(0L, (long)_u * c(16393, 4791150934512552038L ^ var0) * c(3459, 6156971452650096107L ^ var0)), var10.get());
         break;
      }
   }

   private static float k() {
      return 12.0F + 36.0F * w;
   }

   private static float D() {
      return 14.0F + 34.0F * w;
   }
   private static int g(CommandEncoder var0, int var1, long var2) {
      int var5 = Integer.highestOneBit(Math.max(1, (var1 + 1) / 2));
      int var6 = 0;
      L.clear();
      int var7 = var5;
      byte var4 = 0;

      while (true) {
         label45:
         if (var7 >= 1) {
            byte var10001 = var4;
            if (var2 >= 0L) {
               if (var4 != 0) {
                  break;
               }

               var10001 = var4;
            }

            if (var2 >= 1L) {
               if (var10001 != 0) {
                  break;
               }

               if (var2 < 0L) {
                  var7 = 14210;
                  if (var6 == 0) {
                     continue;
                  }
                  break label45;
               }

               long var10002 = 6104796572787788895L ^ var2;
               var10001 = 8;
            }

            if (var6 < var10001) {
               L.putFloat(var6++ * h, (float)var7);
               var7 >>= 1;
               if (var4 == 0) {
                  continue;
               }
            }
         }

         do {
            L.limit(var6 * h);
            if (var2 > 1L) {
               var0.writeToBuffer(e.slice(0L, (long)var6 * (long)h), L);
               return var6;
            }

            var7 >>= 1;
         } while (var4 == 0);
      }

      return var6;
   }

   private static boolean l(long var0) {
      boolean var6 = false;
      boolean var2;
      GpuDevice var3;
      GpuDevice var4;
      RenderPipeline var10001;
      boolean var10002;
      label66: {
         label71: {
            var3 = RenderSystem.getDevice();
            var2 = false;
            boolean var10000 = dev.purxiy.core.iris.IrisCompat.inUse();
            if (!var2) {
               if (var10000) {
                  return false;
               }

               var4 = var3;
               var10001 = dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_MASK;
               var10002 = var2;
               if (var0 <= 1L) {
                  break label66;
               }

               if (var2) {
                  break label71;
               }

               var10000 = C(var3, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_MASK);
            }

            if (!var10000) {
               return false;
            }

            var4 = var3;
            var10001 = dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_SEED;
         }

         var10002 = var2;
      }

      label51: {
         label73: {
            if (!var10002) {
               if (!C(var4, var10001)) {
                  return false;
               }

               var4 = var3;
               var6 = var2;
               if (var0 < 0L) {
                  break label51;
               }

               if (var2) {
                  break label73;
               }

               var10001 = dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_FLOOD;
            }

            if (!C(var4, var10001)) {
               return false;
            }

            var4 = var3;
         }

         var6 = var2;
      }

      if (!var6) {
         if (!C(var4, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_REFINE)) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = C(var4, dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE);
      return var2 ? var5 : var5;
   }

   private static boolean C(GpuDevice var0, RenderPipeline var1) {
      return var0.precompilePipeline(var1).isValid();
   }

   private static void r(GpuDevice var0, long var1) {
      long var3 = (var1 ^ 72221786838688L) >>> 8;
      int var5 = (int)((var1 ^ 72221786838688L) << 56 >>> 56);
      long var6 = var1 ^ 129651392848499L;
      long var8 = var1 ^ 101139033673423L;
      boolean var10 = false;
      if (j == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3x = var3 << 8 | (long)var5 << 56 >>> 56;
            return a(2065007850 - 25875, -2065007850 - -19269, (int)var3x);
         });
         short var10002 = 6834;
         long var10003 = 130902761117141402L ^ var1;
         j = var0.createBuffer(var10001, 136, c(4625, 2044922390093404098L ^ var1));
         short var10000 = 13383;
         long var13 = 4599075213257992044L ^ var1;
         v = MemoryUtil.memAlloc(352);
         var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = -606985170 + -((char)-1763);
            int var10001x = 607116240 - (char)-5767;
            int var10002x = (int)var6;
            return "Purxiy radiance slots";
         });
         var10002 = 602;
         var10003 = 2665395758196183378L ^ var1;
         p = var0.createBuffer(var10001, 136, c(28666, 6352834843182688810L ^ var1));
         var10000 = 8606;
         long var15 = 7124368043982058163L ^ var1;
         g = MemoryUtil.memAlloc(8192);
         var10000 = 24655;
         long var16 = 3618674274812506948L ^ var1;
         h = Math.max(16, var0.getUniformOffsetAlignment());
         var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 1321972020 - (char)-5763;
            int var10001x = 1321840950 + (char)-10618;
            int var10002x = (int)var8;
            return "Purxiy radiance flood steps";
         });
         var10002 = 602;
         var10003 = 2665395758196183378L ^ var1;
         e = var0.createBuffer(var10001, 136, (long)h * c(10516, 679258770515111109L ^ var1));
         short var18 = 14210;
         long var21 = 6104864377240937628L ^ var1;
         L = MemoryUtil.memCalloc(h * 8);
      }
   }

   private static void c(long var0, Throwable var2) {
      boolean var3 = false;
      String var4 = var2.toString();
      if (true) {
         if (var4.equals(_d)) {
            return;
         }

         _d = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy radiance failed", var2);
   }

   public static void setTiming(boolean var0) {
      z = var0;
      _w = 0.0;
      _o = 0.0;
      _l = 0;
   }

   @Nullable
   private static GpuQuery a(long var0, CommandEncoder var2) {
      boolean var3 = false;
      if (_M != null) {
         OptionalLong var4 = _M.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         _M.close();
         _M = null;
         _w = _w + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++_l;
         long var10002 = 611035169646286015L ^ var0;
         if (var10000 == 240) {
            Logger var5 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var7 = 2049017310 - (char)-8755;
            short var8 = 23219;
            long var10 = 6715178257399867315L ^ var0;
            Object[] var9 = new Object[7];
            var9[0] = String.format(Locale.ROOT, "%.3f", _o / (double)_l);
            var9[1] = String.format(Locale.ROOT, "%.3f", _w / (double)_l);
            var9[2] = _u - 3 + (_H ? 2 : 0);
            var9[3] = a;
            var9[4] = c;
            var9[5] = k;
            short var10004 = 15150;
            long var10005 = 6871172205812155940L ^ var0;
            var9[6] = n.q.get();
            var5.info("Purxiy radiance: {} ms CPU, {} ms GPU per frame ({} slots, {} rects, {}x{}, {})", var9);
            _w = 0.0;
            _o = 0.0;
            _l = 0;
         }
      }

      return var2.timerQueryBegin();
   }

   private static void h(float[] var0) {
      var0[0] = var0[1] = Float.POSITIVE_INFINITY;
      var0[2] = var0[3] = Float.NEGATIVE_INFINITY;
   }

   private static float b(int var0, long var1) {
      short var10001 = 10818;
      long var10002 = 7075124510512674666L ^ var1;
      int var3 = var0 * -1640531527;
      short var9 = 7061;
      long var10003 = 6726052107522426531L ^ var1;
      var3 ^= var3 >>> 15;
      var10001 = 32752;
      var10002 = 8095244408478900959L ^ var1;
      var3 *= -2048144789;
      short var11 = 10215;
      var10003 = 3355801054436883147L ^ var1;
      var3 ^= var3 >>> 13;
      var10001 = 4570;
      var10002 = 2191560633930730746L ^ var1;
      return (float)(var3 & 65535) / 65536.0F;
   }

   private static float c(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float F(float var0, char var1, float var2, int var3, float var4, short var5) {
      boolean var8 = false;
      float var10000 = var0;
      float var10001 = var2;
      if (var1 >= 0) {
         if (!(var0 < var2)) {
            return Math.max(var2, var0 - var4);
         }

         var10000 = var2;
         var10001 = var0 + var4;
      }

      return Math.min(var10000, var10001);
   }

   private static void A(float[] var0, int var1, int var2, long var3) {
      short var10003 = 24655;
      long var10004 = 3618654253205454574L ^ var3;
      int var10002 = var2 >> 16;
      var10003 = 32187;
      var10004 = 225706165635998527L ^ var3;
      var0[var1] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var1 + 1;
      var10003 = 14210;
      var10004 = 6104842617943402806L ^ var3;
      var10002 = var2 >> 8;
      var10003 = 32187;
      var10004 = 225706165635998527L ^ var3;
      var0[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var1 + 2;
      var10003 = 32187;
      var10004 = 225706165635998527L ^ var3;
      var0[var10001] = (float)(var2 & 0xFF) / 255.0F;
   }

   private static void S(long var0) {
      Iterator var3 = M.iterator();
      boolean var2 = false;

      while (true) {
         if (var3.hasNext()) {
            class_10017 var4 = (class_10017)var3.next();
            if (var0 > 0L) {
               if (var2) {
                  break;
               }

               var4.setData(_W, null);
            }

            if (!var2) {
               continue;
            }
         }

         if (var0 > 1L) {
            M.clear();
         }
         break;
      }
   }

   public static void install(RadianceModule var0, ModuleContext var1) {
      n = var0;
      O = var1;
   }

   public static void metric(String var0) {
      if (O != null) {
         O.metric(var0, var0.equals("drawn") ? (double)(++i) : (double)(++P));
      }
   }

   public static void uninstall() {
      long var0 = 132655789228776L;
      long var2 = var0 ^ 95585655516301L;
      int var4 = 0;

      try {
         _O.releaseInstanceResources();
      } catch (Exception var188) {
         var4++;
      }

      try {
         _v.releaseInstanceResources();
      } catch (Exception var187) {
         var4++;
      }

      try {
         J.close();
      } catch (Exception var186) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_SEED);
      } catch (Exception var185) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_FLOOD);
      } catch (Exception var184) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_REFINE);
      } catch (Exception var183) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE);
      } catch (Exception var182) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_MASK);
      } catch (Exception var181) {
         var4++;
      }

      try {
         if (_M != null) {
            _M.close();
         }
      } catch (Exception var179) {
         var4++;
      } finally {
         _M = null;
      }

      try {
         if (j != null) {
            j.close();
         }
      } catch (Exception var177) {
         var4++;
      } finally {
         j = null;
      }

      try {
         if (p != null) {
            p.close();
         }
      } catch (Exception var175) {
         var4++;
      } finally {
         p = null;
      }

      try {
         if (e != null) {
            e.close();
         }
      } catch (Exception var173) {
         var4++;
      } finally {
         e = null;
      }

      try {
         if (v != null) {
            MemoryUtil.memFree(v);
         }
      } catch (Exception var171) {
         var4++;
      } finally {
         v = null;
      }

      try {
         if (g != null) {
            MemoryUtil.memFree(g);
         }
      } catch (Exception var169) {
         var4++;
      } finally {
         g = null;
      }

      try {
         if (L != null) {
            MemoryUtil.memFree(L);
         }
      } catch (Exception var167) {
         var4++;
      } finally {
         L = null;
      }

      u.clear();
      _F = null;
      S(var2);
      n = null;
      O = null;
      o = 0L;
      R = false;
      if (var4 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var19 = 70116889262191L;
      String[] var17 = new String[34];
      int var15 = 0;
      String var14 = "²\u0012\u0015\u0084ÝÞ\"0cI\u0080)~l\f\u0085¯0¸\u0081å64 Aj\u0091\u000fd\u001aë\u0085\u0002þ±'q×oY\u0087\u008aê\r\u008a\u0001³\u000eN~\u0093Ð\b@÷\u009cñ\u0005N¤$ÝQ\u0015\u0089qrè1SÍ\u0092§aµ\u008fÜP\u0081~áâd\u0089ò\fo¨úTüà>\u0006À\u0016!b\u0005*z§aý\fsxääP\r\f)çâ\u0082å\fØ}\u001e:×^H¸\u001f³®ñ\u0005XÇ\u008bs\u0003\u0013\u0018\u0018@Åwöw5ÉéÕ=Ôî\u001a#~\u0094\u0014\u0004K\u0006\u0019\u001f\u001fll)\u0006WAû¹ïmä0±/\u009eDÂq:\u0004HûjÇÓÊ\u007f\u0015\u0012Ø¬\u000b3Î\u009a\u009a7t=oP\u009dü\u0004G51N\u0018#J'\u008f\u009b¿\u0098\u000f\rÒàùv\u009eÔ§MÛ1þ\u0082Ûä_\u000b0±úu;\u0089¼Ð`jú\u000e4N_\u009a\u0092]r(ü\u0011Ã\u0003°Q\u0005\u0003µÄû\u001f\u0007¦©mç\u00143,\u00030\u008bh\u0005\u0091hÐ#\u0013\u0004»%®L\u000e\u0010lÛÞ\u0002Õ`9¾3\u008bG¹Ù\f\u0004ü\nt\u008d\u001f·k\u0090ªlì\u0016.\u0004\u0086F¯\u0086\u001e(Ý6úe5\r¼ÕS\u009a\u00832Þ\u001f\bKe\u00888ì?\u009a\u0081\u0006°\u0097¸\u0019ÛÁ\u0004þ\u000e¿\u008d\r¾ð50\u009e¹\u0089(K_\u009f\u007fü\u001b\u0087'³\"\t\nÊ¹G\u0004©#_ÅñÌú´°X\u007fu/\u0095ø\u0012å";
      int var16 = "²\u0012\u0015\u0084ÝÞ\"0cI\u0080)~l\f\u0085¯0¸\u0081å64 Aj\u0091\u000fd\u001aë\u0085\u0002þ±'q×oY\u0087\u008aê\r\u008a\u0001³\u000eN~\u0093Ð\b@÷\u009cñ\u0005N¤$ÝQ\u0015\u0089qrè1SÍ\u0092§aµ\u008fÜP\u0081~áâd\u0089ò\fo¨úTüà>\u0006À\u0016!b\u0005*z§aý\fsxääP\r\f)çâ\u0082å\fØ}\u001e:×^H¸\u001f³®ñ\u0005XÇ\u008bs\u0003\u0013\u0018\u0018@Åwöw5ÉéÕ=Ôî\u001a#~\u0094\u0014\u0004K\u0006\u0019\u001f\u001fll)\u0006WAû¹ïmä0±/\u009eDÂq:\u0004HûjÇÓÊ\u007f\u0015\u0012Ø¬\u000b3Î\u009a\u009a7t=oP\u009dü\u0004G51N\u0018#J'\u008f\u009b¿\u0098\u000f\rÒàùv\u009eÔ§MÛ1þ\u0082Ûä_\u000b0±úu;\u0089¼Ð`jú\u000e4N_\u009a\u0092]r(ü\u0011Ã\u0003°Q\u0005\u0003µÄû\u001f\u0007¦©mç\u00143,\u00030\u008bh\u0005\u0091hÐ#\u0013\u0004»%®L\u000e\u0010lÛÞ\u0002Õ`9¾3\u008bG¹Ù\f\u0004ü\nt\u008d\u001f·k\u0090ªlì\u0016.\u0004\u0086F¯\u0086\u001e(Ý6úe5\r¼ÕS\u009a\u00832Þ\u001f\bKe\u00888ì?\u009a\u0081\u0006°\u0097¸\u0019ÛÁ\u0004þ\u000e¿\u008d\r¾ð50\u009e¹\u0089(K_\u009f\u007fü\u001b\u0087'³\"\t\nÊ¹G\u0004©#_ÅñÌú´°X\u007fu/\u0095ø\u0012å"
         .length();
      char var13 = 14;
      int var26 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var26, var26 + var13);
         int var10001 = -1;

         while (true) {
            char[] var68;
            label83: {
               char[] var42 = var10000.toCharArray();
               int var10003 = var42.length;
               int var18 = 0;
               var68 = var42;
               int _vf_len_1 = var10003;
               char[] var82;
               int var10004;
               if (var10003 <= 1) {
                  var82 = var42;
                  var10004 = var18;
               } else {
                  var68 = var42;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var82 = var42;
                  var10004 = var18;
               }

               while (true) {
                  var82[var10004] = (char)(var82[var10004] ^ switch (var18 % 7) {
                     case 0 -> 88;
                     case 1 -> 50;
                     case 2 -> 96;
                     case 3 -> 35;
                     case 4 -> 38;
                     case 5 -> 36;
                     default -> 75;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var82 = var68;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var82 = var68;
                     var10004 = var18;
                  }
               }
            }

            String var89 = new String(var68).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var89;
                  if ((var26 += var13) >= var16) {
                     ab = var17;
                     bb = new String[34];
                     long[] var10 = new long[39];
                     int var7 = 0;
                     String var8 = "\u0091÷ËA4¿uÛÛþêª¬::\u0080\u001f\u0014F/þoé\u0011Û\u009cºõâ\u0099ç©d´\n¾3ð\u000e \u0003ï\u00ad;¯½B\u0097vu\u0013ÄÂ« \u0019\u009a§çà°ý\u0093¼³\u0087»õ\\JwF9\r88¬e\u0098º\u0002£g·jm+¿\u0083[\u0007;\u008fzÞ\u0094#\u0016Ö\u0005\u009f¼²\u0090\u0095\u0007\u001bZg¢u\r\u009aQ´ËpÒ¥¢à,\u0018©\u0099%®jõ1\u0094\u0005\u0007!'h£\u0086\u0096\u0089\n\t%\u0016\u0014Ó\u001fçtc«i¡Dã\u0013\tÁwÙÔÿ$Çs\u009eû|¼\u008eí\u0083\b§\u0019\u0081Èöá'#k\tHW\u0097Ò63Õñ<|9È¡|\u0088zï²¬ÔMéªÛÃ>§Þ\u0011»ã´!\bñ¬õü\u0000)\u001c¬EväDêÅÖ\bM¦-\u0088Ymw<pÿiÍØ\u009aê\f\u0083\u008f¥Ñ \fW\u0080\bãÂ\u0018\u0011Aþ5äJL\u0087W6\u0080\u0003V%ì\u0089\u007f\u001b}°Vº\u0085ÿ¶½'\u0080GF\n«%JÅ";
                     int var9 = "\u0091÷ËA4¿uÛÛþêª¬::\u0080\u001f\u0014F/þoé\u0011Û\u009cºõâ\u0099ç©d´\n¾3ð\u000e \u0003ï\u00ad;¯½B\u0097vu\u0013ÄÂ« \u0019\u009a§çà°ý\u0093¼³\u0087»õ\\JwF9\r88¬e\u0098º\u0002£g·jm+¿\u0083[\u0007;\u008fzÞ\u0094#\u0016Ö\u0005\u009f¼²\u0090\u0095\u0007\u001bZg¢u\r\u009aQ´ËpÒ¥¢à,\u0018©\u0099%®jõ1\u0094\u0005\u0007!'h£\u0086\u0096\u0089\n\t%\u0016\u0014Ó\u001fçtc«i¡Dã\u0013\tÁwÙÔÿ$Çs\u009eû|¼\u008eí\u0083\b§\u0019\u0081Èöá'#k\tHW\u0097Ò63Õñ<|9È¡|\u0088zï²¬ÔMéªÛÃ>§Þ\u0011»ã´!\bñ¬õü\u0000)\u001c¬EväDêÅÖ\bM¦-\u0088Ymw<pÿiÍØ\u009aê\f\u0083\u008f¥Ñ \fW\u0080\bãÂ\u0018\u0011Aþ5äJL\u0087W6\u0080\u0003V%ì\u0089\u007f\u001b}°Vº\u0085ÿ¶½'\u0080GF\n«%JÅ"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var49 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var49, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var10;
                        var49 = var7++;
                        long var74 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var90 = -1;

                        while (true) {
                           long var97 = var74 ^ var19;
                           switch (var90) {
                              case 0:
                                 var28[var49] = var97;
                                 if (var6 >= var9) {
                                    cb = var10;
                                    db = new Integer[39];
                                    short var29 = 19816;
                                    _i = 352;
                                    short var30 = 29803;
                                    _I = 16;
                                    short var31 = 5469;
                                    _L = 16740252;
                                    short var32 = 29276;
                                    _h = 128;
                                    short var33 = 2729;
                                    _8 = 8;
                                    short var34 = 31519;
                                    q = 8192;
                                    short var35 = 7903;
                                    V = 1006632960;
                                    short var36 = 29803;
                                    t = 16;
                                    short var37 = 19994;
                                    _X = 126;
                                    short var38 = 22769;
                                    _E = 2;
                                    short var39 = 26948;
                                    W = 3;
                                    long[] var4 = new long[8];
                                    int var1 = 0;
                                    String var2 = "\tm;Äé¿¿\u0080X)À%Æ\u0000Yg\u001ca\u000b\u0090\u0018b\u0005ïB}\u008c\u0000¦\u0000Ö\u0086Uqî\u0089\r\u0088\u001b\u001fk¦\u009a\rºÕæÍ";
                                    int var3 = "\tm;Äé¿¿\u0080X)À%Æ\u0000Yg\u001ca\u000b\u0090\u0018b\u0005ïB}\u008c\u0000¦\u0000Ö\u0086Uqî\u0089\r\u0088\u001b\u001fk¦\u009a\rºÕæÍ"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var63 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var63, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var40 = var4;
                                       var63 = var1++;
                                       long var76 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var92 = -1;

                                       while (true) {
                                          var97 = var76 ^ var19;
                                          switch (var92) {
                                             case 0:
                                                var40[var63] = var97;
                                                if (var0 >= var3) {
                                                   eb = var4;
                                                   fb = new Long[8];
                                                   Z = c(25684, var19 ^ 7757056792271549133L);
                                                   S = new int[]{0, 16767354, 8840959, 16746220};
                                                   _W = RenderStateDataKey.create(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                                                      int var10000x = 1417390980 + (char)-3773;
                                                      int var10001x = -1417390980 + -((char)-6787);
                                                      return "purxiy:radiance";
                                                   }));
                                                   int var78 = 1548067770 + (char)-2458;
                                                   int var94 = 1548067770 + (char)-2187;
                                                   int var100 = (int)var19;
                                                   _O = new RadianceSampler0("world");
                                                   int var79 = 1548067770 + (char)-2435;
                                                   int var95 = 1548198840 - (char)-7199;
                                                   int var101 = (int)var19;
                                                   _v = new RadianceSampler0("hand");
                                                   u = new Int2ObjectOpenHashMap();
                                                   F = new RadiancePipeline.Inner_k(0.137F);
                                                   _D = new RadiancePipeline.Inner_k(0.571F);
                                                   Y = new Matrix4f();
                                                   __ = new Matrix4f();
                                                   _4 = new Matrix4f();
                                                   T = new Vector4f();
                                                   c = 1;
                                                   k = 1;
                                                   l = 1.0F;
                                                   r = new float[2048];
                                                   _u = 3;
                                                   b = new class_1792[2];
                                                   d = new class_1792[2];
                                                   _P = new float[4];
                                                   N = new float[4];
                                                   Q = new float[9];
                                                   A = new float[9];
                                                   J = new RadiancePurxiyRadianceField();
                                                   y = new float[64];
                                                   M = Collections.newSetFromMap(new WeakHashMap<>());
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var40[var63] = var97;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "]óàÓ H¤;\u001dÞ¶\u0099\u007f´º\u001d";
                                                var3 = "]óàÓ H¤;\u001dÞ¶\u0099\u007f´º\u001d".length();
                                                var0 = 0;
                                          }

                                          int var65 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var65, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var40 = var4;
                                          var63 = var1++;
                                          var76 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var92 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var49] = var97;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "?§Û\u0099v!Ú_7´*\u0001K+uA";
                                 var9 = "?§Û\u0099v!Ú_7´*\u0001K+uA".length();
                                 var6 = 0;
                           }

                           int var51 = var6;
                           var6 += 8;
                           var11 = var8.substring(var51, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var10;
                           var49 = var7++;
                           var74 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var90 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var26);
                  break;
               default:
                  var17[var15++] = var89;
                  if ((var26 += var13) < var16) {
                     var13 = var14.charAt(var26);
                     continue label88;
                  }

                  var14 = "¶*\u0095\u0083Í>R?TÔË9\u0013\u0086x¤O®ô\u0096X\u00adE^PÕ9û\u0084\u00151¸H\u0095jÁ9\b¬º F@þXÑ\teûÑßïS\\{a\u0004`æ\u008aÑñ\u000e<aé¯6ª\u00027rüc\u0012:õ4Ê©Ä1N?5\u009aûÖH\u0018f\u0011~\u007fJ\u0089";
                  var16 = "¶*\u0095\u0083Í>R?TÔË9\u0013\u0086x¤O®ô\u0096X\u00adE^PÕ9û\u0084\u00151¸H\u0095jÁ9\b¬º F@þXÑ\teûÑßïS\\{a\u0004`æ\u008aÑñ\u000e<aé¯6ª\u00027rüc\u0012:õ4Ê©Ä1N?5\u009aûÖH\u0018f\u0011~\u007fJ\u0089"
                     .length();
                  var13 = 16;
                  var26 = -1;
            }

            var10000 = var14.substring(++var26, var26 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 25157) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 201;
            case 1 -> 79;
            case 2 -> 186;
            case 3 -> 110;
            case 4 -> 182;
            case 5 -> 23;
            case 6 -> 98;
            case 7 -> 45;
            case 8 -> 199;
            case 9 -> 157;
            case 10 -> 1;
            case 11 -> 154;
            case 12 -> 229;
            case 13 -> 214;
            case 14 -> 171;
            case 15 -> 145;
            case 16 -> 77;
            case 17 -> 237;
            case 18 -> 190;
            case 19 -> 0;
            case 20 -> 81;
            case 21 -> 124;
            case 22 -> 101;
            case 23 -> 48;
            case 24 -> 188;
            case 25 -> 169;
            case 26 -> 115;
            case 27 -> 29;
            case 28 -> 252;
            case 29 -> 65;
            case 30 -> 202;
            case 31 -> 67;
            case 32 -> 200;
            case 33 -> 196;
            case 34 -> 165;
            case 35 -> 230;
            case 36 -> 9;
            case 37 -> 159;
            case 38 -> 107;
            case 39 -> 136;
            case 40 -> 116;
            case 41 -> 197;
            case 42 -> 32;
            case 43 -> 178;
            case 44 -> 4;
            case 45 -> 248;
            case 46 -> 53;
            case 47 -> 11;
            case 48 -> 255;
            case 49 -> 22;
            case 50 -> 206;
            case 51 -> 13;
            case 52 -> 172;
            case 53 -> 160;
            case 54 -> 92;
            case 55 -> 62;
            case 56 -> 210;
            case 57 -> 162;
            case 58 -> 175;
            case 59 -> 19;
            case 60 -> 51;
            case 61 -> 134;
            case 62 -> 140;
            case 63 -> 35;
            case 64 -> 244;
            case 65 -> 195;
            case 66 -> 232;
            case 67 -> 56;
            case 68 -> 153;
            case 69 -> 250;
            case 70 -> 138;
            case 71 -> 91;
            case 72 -> 225;
            case 73 -> 243;
            case 74 -> 111;
            case 75 -> 106;
            case 76 -> 15;
            case 77 -> 193;
            case 78 -> 37;
            case 79 -> 103;
            case 80 -> 143;
            case 81 -> 117;
            case 82 -> 233;
            case 83 -> 228;
            case 84 -> 247;
            case 85 -> 215;
            case 86 -> 205;
            case 87 -> 227;
            case 88 -> 17;
            case 89 -> 132;
            case 90 -> 90;
            case 91 -> 40;
            case 92 -> 118;
            case 93 -> 189;
            case 94 -> 99;
            case 95 -> 207;
            case 96 -> 167;
            case 97 -> 39;
            case 98 -> 203;
            case 99 -> 161;
            case 100 -> 216;
            case 101 -> 76;
            case 102 -> 130;
            case 103 -> 27;
            case 104 -> 144;
            case 105 -> 88;
            case 106 -> 58;
            case 107 -> 208;
            case 108 -> 100;
            case 109 -> 2;
            case 110 -> 158;
            case 111 -> 217;
            case 112 -> 46;
            case 113 -> 43;
            case 114 -> 147;
            case 115 -> 164;
            case 116 -> 3;
            case 117 -> 63;
            case 118 -> 149;
            case 119 -> 21;
            case 120 -> 126;
            case 121 -> 112;
            case 122 -> 125;
            case 123 -> 174;
            case 124 -> 12;
            case 125 -> 212;
            case 126 -> 254;
            case 127 -> 113;
            case 128 -> 16;
            case 129 -> 141;
            case 130 -> 69;
            case 131 -> 156;
            case 132 -> 239;
            case 133 -> 120;
            case 134 -> 36;
            case 135 -> 211;
            case 136 -> 135;
            case 137 -> 242;
            case 138 -> 89;
            case 139 -> 137;
            case 140 -> 105;
            case 141 -> 24;
            case 142 -> 50;
            case 143 -> 86;
            case 144 -> 95;
            case 145 -> 42;
            case 146 -> 128;
            case 147 -> 148;
            case 148 -> 72;
            case 149 -> 209;
            case 150 -> 131;
            case 151 -> 87;
            case 152 -> 150;
            case 153 -> 236;
            case 154 -> 155;
            case 155 -> 251;
            case 156 -> 82;
            case 157 -> 173;
            case 158 -> 146;
            case 159 -> 114;
            case 160 -> 204;
            case 161 -> 93;
            case 162 -> 191;
            case 163 -> 57;
            case 164 -> 129;
            case 165 -> 220;
            case 166 -> 234;
            case 167 -> 64;
            case 168 -> 176;
            case 169 -> 241;
            case 170 -> 74;
            case 171 -> 238;
            case 172 -> 66;
            case 173 -> 246;
            case 174 -> 245;
            case 175 -> 84;
            case 176 -> 6;
            case 177 -> 170;
            case 178 -> 49;
            case 179 -> 213;
            case 180 -> 222;
            case 181 -> 142;
            case 182 -> 25;
            case 183 -> 198;
            case 184 -> 218;
            case 185 -> 181;
            case 186 -> 185;
            case 187 -> 7;
            case 188 -> 102;
            case 189 -> 187;
            case 190 -> 59;
            case 191 -> 240;
            case 192 -> 44;
            case 193 -> 18;
            case 194 -> 108;
            case 195 -> 8;
            case 196 -> 97;
            case 197 -> 30;
            case 198 -> 168;
            case 199 -> 94;
            case 200 -> 109;
            case 201 -> 163;
            case 202 -> 47;
            case 203 -> 38;
            case 204 -> 183;
            case 205 -> 28;
            case 206 -> 26;
            case 207 -> 151;
            case 208 -> 166;
            case 209 -> 133;
            case 210 -> 249;
            case 211 -> 75;
            case 212 -> 231;
            case 213 -> 152;
            case 214 -> 96;
            case 215 -> 177;
            case 216 -> 83;
            case 217 -> 226;
            case 218 -> 34;
            case 219 -> 14;
            case 220 -> 119;
            case 221 -> 31;
            case 222 -> 55;
            case 223 -> 194;
            case 224 -> 85;
            case 225 -> 253;
            case 226 -> 139;
            case 227 -> 123;
            case 228 -> 235;
            case 229 -> 60;
            case 230 -> 104;
            case 231 -> 121;
            case 232 -> 192;
            case 233 -> 127;
            case 234 -> 5;
            case 235 -> 52;
            case 236 -> 61;
            case 237 -> 219;
            case 238 -> 20;
            case 239 -> 71;
            case 240 -> 33;
            case 241 -> 179;
            case 242 -> 180;
            case 243 -> 78;
            case 244 -> 41;
            case 245 -> 70;
            case 246 -> 122;
            case 247 -> 221;
            case 248 -> 10;
            case 249 -> 223;
            case 250 -> 80;
            case 251 -> 224;
            case 252 -> 68;
            case 253 -> 184;
            case 254 -> 54;
            default -> 73;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14383;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 28403) & 32767;
      if (var3 < 0 || var3 >= fb.length) {
         return 0L;
      }
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }

   private static record Inner_b(long m, int s) {
      public long frame() {
         return this.m;
      }

      public int slot() {
         return this.s;
      }
   }

   private static record Inner_g(boolean b, boolean x) implements dev.purxiy.features.radiance.RadianceHelper_N.r {
      @Override
      public int marker() {
         if (dev.purxiy.features.radiance.RadiancePipeline.E) {
            return this.x ? 1006632962 : 0;
         } else {
            return this.b ? 1006632961 : 0;
         }
      }

      private float[] e() {
         return dev.purxiy.features.radiance.RadiancePipeline.E ? dev.purxiy.features.radiance.RadiancePipeline.N : dev.purxiy.features.radiance.RadiancePipeline._P;
      }

      @Override
      public void model(class_3879<?> var1, class_4587 var2) {
         long var3 = 87204380236032L;
         long var5 = var3 ^ 14010593436754L;
         dev.purxiy.features.radiance.RadiancePipeline.n(var1.method_63512(), var5, var2, this.e());
      }

      @Override
      public void part(class_630 var1, class_4587 var2) {
         long var3 = 65704959503184L;
         long var5 = var3 ^ 132164241839618L;
         dev.purxiy.features.radiance.RadiancePipeline.n(var1, var5, var2, this.e());
      }

      @Override
      public void quads(List<class_777> var1, class_4587 var2) {
         long var3 = 27660206904293L;
         long var5 = var3 ^ 50881820699288L;
         Matrix4f var7 = var2.method_23760().method_23761();
         float[] var8 = this.e();

         for (class_777 var10 : var1) {
            for (int var11 = 0; var11 < 4; var11++) {
               Vector3fc var12 = var10.method_76648(var11);
               dev.purxiy.features.radiance.RadiancePipeline.p(var5, var7, var12.x(), var12.y(), var12.z(), var8);
            }
         }
      }

      @Override
      public void block(class_4587 var1) {
         long var2 = 54078727904963L;
         long var4 = var2 ^ 6879787509694L;
         Matrix4f var6 = var1.method_23760().method_23761();
         float[] var7 = this.e();

         for (int var8 = 0; var8 < 8; var8++) {
            dev.purxiy.features.radiance.RadiancePipeline.p(var4, var6, (float)(var8 & 1), (float)(var8 >> 1 & 1), (float)(var8 >> 2 & 1), var7);
         }
      }

      public boolean arm() {
         return this.b;
      }

      public boolean held() {
         return this.x;
      }
   }

   private static final class Inner_k {
      final float q;
      float j;
      float i;
      float A;
      float r = 1.0F;
      float S;
      float B;
      float x;
      float u;
      float I;
      long s;

      Inner_k(float var1) {
         this.q = var1;
      }

      void restart() {
         this.j = 0.0F;
         this.S = 0.0F;
         this.A = 0.0F;
         this.r = 1.0F;
      }
   }

   private static final class Inner_n implements class_4588 {
      static final RadiancePipeline.Inner_n Q = new RadiancePipeline.Inner_n();

      public class_4588 method_22912(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this;
      }

      public class_4588 method_39415(int var1) {
         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }
   }
}
