package dev.purxiy.features.outline;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.OutlineMiningAccess;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.gfx.shader.ShaderPipeline;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_12074;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

public final class OutlineDrawFailures {
   private static final int D;
   private static final int ao;
   private static final int aa;
   private static final int ap;
   private static final int h;
   private static final int t;
   private static final int v;
   private static final int M;
   private static final double aD = 2.75;
   private static final float aZ = 620.0F;
   private static final float d;
   private static final float F = 0.2F;
   private static final float ab = 0.25F;
   private static final float a_ = 0.125F;
   private static final float z = 0.9947917F;
   private static final float A = 4.2F;
   private static final float N = 1.3F;
   private static final float I = 0.16F;
   private static final Matrix4f aR;
   private static final Matrix4f s;
   private static final Matrix4f aO;
   private static long B;
   @Nullable
   private static class_638 l;
   @Nullable
   private static OutlineISO88591 Z;
   @Nullable
   private static OutlineISO88591 k;
   @Nullable
   private static class_2338 m;
   private static boolean u;
   private static float j;
   private static final double[] aX;
   private static final double[] av;
   private static final double[] C;
   private static final AssetHelper_O w;
   private static final AssetHelper_O Y;
   private static float r;
   private static float H;
   private static final double[] G;
   private static final int[] a;
   private static float aI;
   private static final List<OutlineDrawFailures.Inner_s> n;
   @Nullable
   private static class_2338 Q;
   @Nullable
   private static OutlineISO88591 aH;
   @Nullable
   private static class_2338 X;
   @Nullable
   private static class_2680 i;
   @Nullable
   private static class_2680 x;
   private static final float[] aS;
   private static final float[] T;
   private static final float[] P;
   private static int a4;
   private static int aA;
   private static int O;
   private static float S;
   private static float q;
   private static float g;
   private static float a3;
   private static int p;
   private static int J;
   private static final Vector4f f;
   private static final Vector4f aN;
   private static final Vector4f am;
   private static GpuBuffer V;
   private static ByteBuffer U;
   private static String o;
   private static boolean R;
   private static GpuQuery y;
   private static double K;
   private static int L;
   static BlockOutlineModule e;
   private static ModuleContext E;
   private static int W;
   private static int b;
   public static boolean c;
   private static final String[] bb;
   private static final String[] cb;
   private static final long[] db;
   private static final Integer[] eb;
   private static final long fb;

   private OutlineDrawFailures() {
   }

   public static void beginFrame(Matrix4fc var0) {
      aR.set(var0);
   }

   public static void extract(@Nullable class_12074 var0) {
      long var1 = 139613867124526L;
      long var3 = var1 ^ 31265528762321L;
      long var7 = var1 ^ 9886632464666L;
      long var9 = var1 ^ 114839994460462L;
      long var10001 = var1 ^ 118697774549597L;
      int var11 = (int)((var1 ^ 118697774549597L) >>> 32);
      int var12 = (int)((var1 ^ 118697774549597L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = System.nanoTime();
      float var16 = B != 0L && var14 - B < 500000000L ? Math.min((float)(var14 - B) / 1.0E9F, 0.1F) : 0.0F;
      B = var14;
      BlockOutlineModule var17 = e;
      class_310 var18 = class_310.method_1551();
      if (!var17.enabled() || var18.field_1687 != l) {
         l = var18.field_1687;
         v();
         if (!var17.enabled()) {
            return;
         }
      }

      float var19 = var16 * var17.U.floatValue();
      OutlineISO88591 var20 = var0 == null ? null : dev.purxiy.features.outline.OutlineISO88591.of(var0.comp_4935());
      boolean var21 = false;
      if (var0 != null && var20 != null) {
         class_2338 var22 = var0.comp_4932();
         Y(C, var22, var20);
         MixinListener_Y1.blockBounds(var22, C);
         boolean var23 = !var22.equals(m);
         if (Z == null) {
            F(var7);
            var21 = true;
         } else if (var23 || !var20.sameAs(Z)) {
            boolean var24 = var17.r.enabled();
            if (var24 && x(aX, C) <= 2.75) {
               if (!var20.sameAs(Z)) {
                  k = Z;
                  j = 0.0F;
               }
            } else {
               if (var24) {
                  V(var9, OutlineDrawFailures.Inner_s.fade(Z, aX, w.value() * Y.value()));
                  w.snap(0.0F);
                  Y.snap(0.92F).target(1.0F);
               }

               r(var3);
               k = null;
               j = 1.0F;
            }
         }

         if (var23) {
            r = 0.0F;
         }

         m = var22.method_10062();
         Z = var20;
         u = var0.comp_4933();
         w.target(1.0F);
      } else {
         w.target(0.0F);
         if (w.value() < 0.004F) {
            Z = null;
            k = null;
            m = null;
         }
      }

      if (var18.field_1765 instanceof class_3965 var26 && var26.method_17783() == class_240.field_1332 && Z != null && var0 != null) {
         class_243 var29 = var26.method_17784();
         float var31 = var21 ? 1.0F : 1.0F - (float)Math.exp((double)(-var16) * 30.0);
         G[0] = G[0] + (var29.field_1352 - G[0]) * (double)var31;
         G[1] = G[1] + (var29.field_1351 - G[1]) * (double)var31;
         G[2] = G[2] + (var29.field_1350 - G[2]) * (double)var31;
         class_2350 var25 = var26.method_17780();
         a[0] = var25.method_10148();
         a[1] = var25.method_10164();
         a[2] = var25.method_10165();
      }

      float var27 = 0.0F;
      class_636 var30 = var18.field_1761;
      if (var17.I.enabled() && var30 != null && m != null && var0 != null) {
         OutlineMiningAccess var32 = (OutlineMiningAccess)var30;
         if (m.equals(var32.purxiy$destroyBlockPos())) {
            var27 = Math.clamp(var32.purxiy$destroyProgress(), 0.0F, 1.0F);
         }
      }

      r = r + (var27 - r) * (1.0F - (float)Math.exp((double)(-var16) * (var27 > r ? 14.0 : 9.0)));
      w(var19, var11, var12, (char)var13);
      w.update(var19);
      Y.update(var19);
      j = Math.min(1.0F, j + var19 / 0.2F);
      if (j >= 1.0F) {
         k = null;
      }

      H = H * (float)Math.exp((double)(-var19) * 5.0);
      aI += var19;
      if (aI > 4.2F) {
         aI -= 4.2F;
      }

      n.removeIf(var3x -> {
         boolean var4 = false;
         return (var3x.r += var19) >= var3x.T;
      });
   }

   public static boolean render(boolean var0, class_243 var1) {
      long var2 = 109148644781507L;
      long var4 = var2 ^ 51134639136856L;
      BlockOutlineModule var6 = e;
      if (!var6.enabled() || !RenderSystem.getDevice().precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.OUTLINE).isValid()) {
         return false;
      } else if (var0 != u) {
         return true;
      } else {
         try {
            o(var4, var6, var1);
            return true;
         } catch (Throwable var9) {
            metric("draw_failures");
            String var8 = var9.toString();
            if (!var8.equals(o)) {
               o = var8;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy block outline failed, showing vanilla's", var9);
            }

            return false;
         }
      }
   }

   public static void beforeBreak(class_2338 var0) {
      Q = null;
      aH = null;
      BlockOutlineModule var1 = e;
      class_310 var2 = class_310.method_1551();
      if (var1.enabled() && var1.v.enabled() && var2.field_1687 != null && var2.field_1724 != null) {
         class_2680 var3 = var2.field_1687.method_8320(var0);
         if (!var3.method_26215()) {
            aH = dev.purxiy.features.outline.OutlineISO88591.of(var3.method_26172(var2.field_1687, var0, class_3726.method_16195(var2.field_1724)));
            Q = var0.method_10062();
         }
      }
   }

   public static void afterBreak(class_2338 var0, boolean var1) {
      long var2 = 89867949298486L;
      long var4 = var2 ^ 78289281883446L;
      if (var1 && aH != null && var0.equals(Q)) {
         double[] var6 = new double[6];
         Y(var6, var0, aH);
         V(var4, OutlineDrawFailures.Inner_s.ripple(aH, var6));
      }

      Q = null;
      aH = null;
   }

   public static void beforeUse(class_3965 var0) {
      class_310 var1 = class_310.method_1551();
      X = null;
      if (var1.field_1687 != null && e.enabled() && e.v.enabled()) {
         X = var0.method_17777().method_10062();
         i = var1.field_1687.method_8320(X);
         x = var1.field_1687.method_8320(X.method_10093(var0.method_17780()));
      }
   }

   public static void afterUse(class_3965 var0, class_1269 var1) {
      class_310 var2 = class_310.method_1551();
      if (X != null
         && var2.field_1687 != null
         && var1.method_23665()
         && (var2.field_1687.method_8320(X) != i || var2.field_1687.method_8320(X.method_10093(var0.method_17780())) != x)) {
         H = 1.0F;
      }

      X = null;
      i = null;
      x = null;
   }

   private static void F(long var0) {
      long var2 = var0 ^ 22619370495691L;
      r(var2);
      w.snap(0.0F).target(1.0F);
      Y.snap(0.9F).target(1.0F);
      k = null;
      j = 1.0F;
      r = 0.0F;
      aI = -0.12F;
   }

   private static void v() {
      Z = null;
      k = null;
      m = null;
      n.clear();
      w.snap(0.0F);
      Y.snap(1.0F);
      r = 0.0F;
      H = 0.0F;
      j = 1.0F;
   }

   private static void Y(double[] var0, class_2338 var1, OutlineISO88591 var2) {
      var0[0] = (double)var1.method_10263() + (double)(var2.E + var2.I) * 0.5;
      var0[1] = (double)var1.method_10264() + (double)(var2.R + var2.O) * 0.5;
      var0[2] = (double)var1.method_10260() + (double)(var2.C + var2.b) * 0.5;
      var0[3] = (double)var2.sizeX() * 0.5;
      var0[4] = (double)var2.sizeY() * 0.5;
      var0[5] = (double)var2.sizeZ() * 0.5;
   }

   private static void r(long var0) {
      short var10004 = 2860;
      long var10005 = 5724717779667022942L ^ var0;
      System.arraycopy(C, 0, aX, 0, 6);
      Arrays.fill(av, 0.0);
   }

   private static void w(float var0, int var1, int var2, char var3) {
      boolean var11 = false;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      boolean var6 = false;

      label35:
      while (true) {
         float var10000 = var0;
         float var10001 = 0.0F;

         label33:
         while (var10000 > var10001) {
            float var7 = Math.min(var0, 0.004166667F);
            int var8 = 0;

            while (true) {
               if (var8 < a(2860, 5724708335704748498L ^ var4)) {
                  double var9 = -620.0 * (aX[var8] - C[var8]) - (double)d * av[var8];
                  var11 = false;
                  av[var8] = av[var8] + var9 * (double)var7;
                  if (var1 <= 0) {
                     break;
                  }

                  aX[var8] = aX[var8] + av[var8] * (double)var7;
                  if (true) {
                     var8++;
                     continue;
                  }
               } else {
                  var10000 = var0;
                  var10001 = var7;
                  if (var3 < 0) {
                     continue label33;
                  }

                  var0 -= var7;
               }

               var11 = false;
               break;
            }

            if (var11) {
               return;
            }
            continue label35;
         }

         return;
      }
   }

   private static double x(double[] var0, double[] var1) {
      double var2 = var0[0] - var1[0];
      double var4 = var0[1] - var1[1];
      double var6 = var0[2] - var1[2];
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   private static void V(long var0, OutlineDrawFailures.Inner_s var2) {
      boolean var3 = false;
      if (var0 >= 1L) {
         if (n.size() >= 5) {
            n.removeFirst();
         }

         n.add(var2);
      }
   }

   private static float M(long var0) {
      boolean var2 = false;
      if (!(aI < 0.0F)) {
         float var10000 = aI;
         float var10001 = 1.3F;
         if (var0 > 0L) {
            if (aI > 1.3F) {
               return -10.0F;
            }

            var10000 = -0.35F;
            var10001 = 1.7F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(aI / 1.3F);
         }

         return var10000 + var10001;
      } else {
         return -10.0F;
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void o(long var0, BlockOutlineModule var2, class_243 var3) {
      int var69 = 0;
      int var70 = 0;
      int var77 = 0;
      Std140Builder var81 = null;
      float var95 = 0.0F;
      float[] var105 = null;
      int var1 = 0;
      int var2x = 0;
      long var10001 = var0 ^ 21206886892886L;
      int var4 = (int)((var0 ^ 21206886892886L) >>> 48);
      int var5 = (int)((var0 ^ 21206886892886L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var0 ^ 138918823557934L;
      long var9 = var0 ^ 43915902234827L;
      long var11 = var0 ^ 15442355207104L;
      long var13 = var0 ^ 44865375306539L;
      var10001 = var0 ^ 109188554131642L;
      int var15 = (int)((var0 ^ 109188554131642L) >>> 32);
      int var16 = (int)((var0 ^ 109188554131642L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      class_276 var25 = class_310.method_1551().method_1522();
      GpuTextureView var26 = var25.method_71639();
      GpuTextureView var27 = var25.method_71640();
      boolean var24 = false;
      GpuTextureView var10000 = var26;
      if (!var24) {
         if (var26 == null) {
            return;
         }

         var10000 = var27;
      }

      if (var10000 != null) {
         float var28;
         p = var25.field_1482;
         J = var25.field_1481;
         s.set(aR).mul(RenderSystem.getModelViewMatrix());
         s.invert(aO);
         a4 = 0;
         aA = 0;
         O = 0;
         q = Float.POSITIVE_INFINITY;
         S = Float.POSITIVE_INFINITY;
         a3 = Float.NEGATIVE_INFINITY;
         g = Float.NEGATIVE_INFINITY;
         var28 = w.value();
         double var133;
         var69 = (var133 = var2.g.get() - 0.0) == 0.0 ? 0 : (var133 < 0.0 ? -1 : 1);
         label401:
         if (!var24) {
            if (var69 <= 0) {
               double var134;
               var69 = (var134 = var2.V.get() - 0.0) == 0.0 ? 0 : (var134 < 0.0 ? -1 : 1);
               if (var24) {
                  break label401;
               }

               if (var69 <= 0) {
                  float var135;
                  var69 = (var135 = r - 0.001F) == 0.0F ? 0 : (var135 < 0.0F ? -1 : 1);
                  if (var24) {
                     break label401;
                  }

                  if (var69 <= 0) {
                     var69 = 0;
                     break label401;
                  }
               }
            }

            var69 = 1;
         }

         label390: {
            int var29 = var69;
            if (Z != null) {
               float var136;
               var70 = (var136 = var28 - 0.004F) == 0.0F ? 0 : (var136 < 0.0F ? -1 : 1);
               if (var24) {
                  break label390;
               }

               label387:
               if (var70 > 0) {
                  float var30 = k == null ? 1.0F : dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.min(1.0F, j * 2.0F));
                  float var31 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.min(1.0F, 2.0F - j * 2.0F));
                  float var32 = Y.value() * (1.0F - 0.02F * r);
                  OutlineISO88591 var71 = Z;
                  double[] var87 = aX;
                  float var10002 = var32;
                  float var10003 = var28 * var30;
                  float var10004 = 0.0F;
                  float var10005 = r;
                  if (!var24) {
                     var10005 = r > 0.001F ? 1.0F : 0.0F;
                  }

                  float var10006 = H;
                  class_243 var10007 = var3;
                  int var10008 = var29;
                  if (!var24) {
                     float var20 = H;
                     float var21 = var10005;
                     float var22 = 0.0F;
                     float var23 = var10003;
                     h(Z, aX, var32, (short)var4, var5, var23, var22, var21, (short)var6, var20, var3, (var29 != 0));
                     if (k == null) {
                        break label387;
                     }

                     var71 = k;
                     var87 = aX;
                     var10002 = var32;
                     var10003 = var28 * var31;
                     var10004 = 0.0F;
                     var10005 = 0.0F;
                     var10006 = H;
                     var10007 = var3;
                     var10008 = 0;
                  }

                  int var18 = var10008;
                  class_243 var19 = var10007;
                  float var54 = var10006;
                  float var55 = var10005;
                  float var56 = var10004;
                  float var57 = var10003;
                  h(var71, var87, var10002, (short)var4, var5, var57, var56, var55, (short)var6, var54, var19, (var18 != 0));
               }
            }

            var70 = n.size() - 1;
         }

         int var58 = var70;

         while (true) {
            if (var58 >= 0) {
               OutlineDrawFailures.Inner_s var60 = n.get(var58);
               float var62 = var60.r / var60.T;
               if (var24) {
                  break;
               }

               h(var60.Q, var60.D, var60.scale(var62), (short)var4, var5, var60.alpha(var62), var60.heat(var62), 0.0F, (short)var6, 0.0F, var3, false);
               var58--;
               if (!var24) {
                  continue;
               }
            }

            if (a4 == 0) {
               return;
            }
            break;
         }

         float var59 = Math.max(0.75F, (float)J / 1080.0F);
         float var61 = var2.B.floatValue() * 0.5F * var59;
         float var63 = (7.0F + 2.0F * var2.B.floatValue()) * var59;
         float var33 = var61 + var63 + 2.0F;
         float var34 = Math.max(0.0F, S - var33);
         float var35 = Math.max(0.0F, q - var33);
         float var36 = Math.min((float)p, g + var33);
         float var37 = Math.min((float)J, a3 + var33);
         float var72 = var34;
         float var88 = var36;
         if (!var24) {
            if (var34 >= var36) {
               return;
            }

            var72 = var35;
            var88 = var37;
         }

         if (!(var72 >= var88)) {
            GpuQuery var83 = null;
            CommandEncoder var64 = null;
            label361: {
               GpuBuffer var73 = V;
               if (!var24) {
                  if (V != null) {
                     break label361;
                  }

                  GpuDevice var74 = RenderSystem.getDevice();
                  Supplier var89 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     int var10000x = 1744017420 - 959;
                     int var10001x = 1744017420 + 9469;
                     int var10002x = (int)var9;
                     return "Purxiy block outline";
                  });
                  short var100 = 7860;
                  long var110 = 7804535963028702369L ^ var0;
                  var73 = var74.createBuffer(var89, 136, fb);
               }

               V = var73;
               short var75 = 1650;
               var10001 = 1645079038866447469L ^ var0;
               U = MemoryUtil.memAlloc(13472);
            }

            int var38;
            label355: {
               var38 = var2.D.argb();
               BlockOutlineModule var76 = var2;
               if (!var24) {
                  if (!var2.N.enabled()) {
                     var77 = var38;
                     break label355;
                  }

                  var76 = var2;
               }

               var77 = var76.H.argb();
            }

            int var39 = var77;
            Std140Builder var78 = Std140Builder.intoBuffer(U.clear())
               .putMat4f(s)
               .putMat4f(aO)
               .putVec4(var34 / (float)p * 2.0F - 1.0F, var35 / (float)J * 2.0F - 1.0F, var36 / (float)p * 2.0F - 1.0F, var37 / (float)J * 2.0F - 1.0F)
               .putVec4((float)p, (float)J, var59, 0.0F);
            int var111 = 32587;
            long var120 = 9221554785836836182L ^ var0;
            float var91 = k(var11, var38, 16);
            short var121 = 18886;
            long var127 = 7268213631520248791L ^ var0;
            float var101 = k(var11, var38, 8);
            float var112 = k(var11, var38, 0);
            short var129 = 21529;
            long var131 = 5059701649631317538L ^ var0;
            float var122 = k(var11, var38, 24);
            if (!var24) {
               Std140Builder var79 = var78.putVec4(var91, var101, var112, var122);
               var111 = (short)18407;
               var120 = 6046364860391431652L ^ var0;
               float var92 = k(var11, var39, 16);
               short var124 = 24078;
               var127 = 7562423745987314693L ^ var0;
               var101 = k(var11, var39, 8);
               float var114 = k(var11, var39, 0);
               var129 = 28356;
               var131 = 4650775450889598158L ^ var0;
               var78 = var79.putVec4(var92, var101, var114, k(var11, var39, 24));
               var91 = var61;
               var101 = var63;
               var112 = var2.h.floatValue();
               var122 = var2.corners() ? 0.25F : 0.0F;
            }

            Std140Builder var80 = var78.putVec4(var91, var101, var112, var122);
            float var93 = var2.g.floatValue();
            var101 = var2.V.floatValue();
            float var115 = var2.R.enabled() ? 0.4F : 0.0F;
            float var125 = var2.Z.floatValue();
            if (!var24) {
               var80 = var80.putVec4(var93, var101, var115, var125);
               var93 = (float)(G[0] - var3.field_1352);
               var101 = (float)(G[1] - var3.field_1351);
               var115 = (float)(G[2] - var3.field_1350);
               var125 = Z != null ? 1.0F : 0.0F;
            }

            Std140Builder var40 = var80.putVec4(var93, var101, var115, var125)
               .putVec4((float)a[0], (float)a[1], (float)a[2], r)
               .putVec4(M(var7), 0.16F, 0.125F, 0.0F)
               .putVec4((float)a4, (float)O, 0.0F, 0.0F);
            int var41 = 0;

            label348: {
               label347:
               while (true) {
                  short var94 = 28356;
                  long var104 = 4650775450889598158L ^ var0;
                  if (var41 < 24) {
                     var81 = var40;
                     if (var24) {
                        var95 = T[var41 * 4];
                        var105 = aS;
                        var111 = var41 * 4 + 1;
                        break;
                     }

                     var40.putVec4(T[var41 * 4], T[var41 * 4 + 1], T[var41 * 4 + 2], T[var41 * 4 + 3]);
                     var41++;
                     if (!var24) {
                        continue;
                     }

                     var41 = 0;
                  } else {
                     var41 = 0;
                  }

                  do {
                     short var96 = 27731;
                     long var106 = 4378144573175772777L ^ var0;
                     if (var41 >= 32) {
                        var41 = 0;
                        if (var41 >= a4 * 4) {
                           break label348;
                        }

                        var81 = var40;
                        var95 = aS[var41 * 4];
                        var105 = aS;
                        var111 = var41 * 4 + 1;
                        break label347;
                     }

                     var81 = var40;
                     var95 = P[var41 * 4];
                     var105 = P;
                     var111 = var41 * 4 + 1;
                     if (var24) {
                        break label347;
                     }

                     var40.putVec4(var95, P[var111], P[var41 * 4 + 2], P[var41 * 4 + 3]);
                     var41++;
                  } while (!var24);

                  var41 = 0;
                  if (var41 >= a4 * 4) {
                     break label348;
                  }

                  var81 = var40;
                  var95 = aS[var41 * 4];
                  var105 = aS;
                  var111 = var41 * 4 + 1;
                  break;
               }

               while (true) {
                  var81.putVec4(var95, var105[var111], aS[var41 * 4 + 2], aS[var41 * 4 + 3]);
                  if (var24 || ++var41 >= a4 * 4) {
                     break;
                  }

                  var81 = var40;
                  var95 = aS[var41 * 4];
                  var105 = aS;
                  var111 = var41 * 4 + 1;
               }
            }

            label308: {
               var64 = RenderSystem.getDevice().createCommandEncoder();
               CommandEncoder var82 = var64;
               if (!var24) {
                  var64.writeToBuffer(V.slice(), var40.get());
                  if (!R) {
                     var83 = null;
                     var83 = null;
                     break label308;
                  }

                  var82 = var64;
               }

               var83 = j(var82, var13);
            }

            GpuQuery var42 = var83;
            boolean var50 = false /* VF: Semaphore variable */;

            try {
               var50 = true;
               RenderPass var43 = var64.createRenderPass(() -> {
                  long var3x = (long)var15 << 32 | (long)var1 << 48 >>> 32 | (long)var2x << 48 >>> 48;
                  return a(-523755720 - -((char)-29438), 523755720 - (char)-15302, (int)var3x);
               }, var26, OptionalInt.empty());
               if (!var24) {
                  try {
                     var43.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.OUTLINE);
                     RenderSystem.bindDefaultUniforms(var43);
                     int var97 = -1875742770 - -((char)-19269);
                     int var107 = -1875742770 - -((char)-1221);
                     var111 = (int)var0;
                     var43.setUniform("PurxiyOutline", V);
                     int var98 = -1875742770 - -((char)-19271);
                     int var108 = -1875742770 - -((char)-5941);
                     var111 = (int)var0;
                     var43.bindTexture("DepthSampler", var27, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     int var84 = -1875742770 - -((char)-19273);
                     short var119 = 15524;
                     var120 = 2003953013008492196L ^ var0;
                     var43.draw(0, 6);
                     int var99 = 1875742770 - (char)-8550;
                     int var109 = (int)var0;
                     metric("drawn");
                  } catch (Throwable var52) {
                     if (!var24 && var43 != null) {
                        try {
                           var43.close();
                        } catch (Throwable var51) {
                           var52.addSuppressed(var51);
                        }
                     }

                     throw var52;
                  }

                  if (var43 != null) {
                     var43.close();
                     var50 = false;
                  } else {
                     var50 = false;
                  }
               } else {
                  var50 = false;
               }
            } finally {
               if (var50) {
                  label286: {
                     if (!var24) {
                        if (var42 == null) {
                           break label286;
                        }

                        var64.timerQueryEnd(var42);
                     }

                     y = var42;
                  }
               }
            }

            GpuQuery var85 = var42;
            if (!var24) {
               if (var42 == null) {
                  return;
               }

               var64.timerQueryEnd(var42);
               var85 = var42;
            }

            y = var85;
         }
      }
   }

   public static void setTiming(boolean var0) {
      R = var0;
      K = 0.0;
      L = 0;
   }

   private static GpuQuery j(CommandEncoder var0, long var1) {
      boolean var3 = false;
      if (y != null) {
         OptionalLong var4 = y.getValue();
         if (var4.isEmpty()) {
            return null;
         }

         y.close();
         y = null;
         K = K + (double)var4.getAsLong() / 1000000.0;
         int var10000 = ++L;
         long var10002 = 6842332937974752289L ^ var1;
         if (var10000 == 240) {
            Logger var5 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var7 = -1728944370 + -((char)-122);
            Object[] var8 = new Object[4];
            var8[0] = String.format(Locale.ROOT, "%.3f", K / (double)L);
            var8[1] = a4;
            var8[2] = p;
            var8[3] = J;
            var5.info("Purxiy block outline: {} ms GPU per frame ({} edges, {}x{})", var8);
            K = 0.0;
            L = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void h(
      OutlineISO88591 var0, double[] var1, float var2, short var3, int var4, float var5, float var6, float var7, short var8, float var9, class_243 var10, boolean var11
   ) {
      int var38 = 0;
      long var12 = (long)var3 << 48 | (long)var4 << 32 >>> 16 | (long)var8 << 48 >>> 48;
      long var14 = var12 ^ 69885963535620L;
      long var16 = var12 ^ 15216289479140L;
      boolean var18 = false;
      if (aA < a(24078, 7562444402161369427L ^ var12) && !(var5 <= 0.004F)) {
         int var19 = aA;
         float var20 = i(var14, var1[3], var0.sizeX()) * var2;
         float var21 = i(var14, var1[4], var0.sizeY()) * var2;
         float var22 = i(var14, var1[5], var0.sizeZ()) * var2;
         double var23 = var1[0] - (double)(var0.E + var0.I) * 0.5 * (double)var20 - var10.field_1352;
         double var25 = var1[1] - (double)(var0.R + var0.O) * 0.5 * (double)var21 - var10.field_1351;
         double var27 = var1[2] - (double)(var0.C + var0.b) * 0.5 * (double)var22 - var10.field_1350;
         int var29 = a4;
         float[] var30 = var0.D;
         int var31 = 0;

         int var10000;
         int var10001;
         label105: {
            while (true) {
               if (var31 < var30.length) {
                  var10000 = a4;
                  var10001 = 0;
                  if (var3 >= 0) {
                     if (false) {
                        break;
                     }

                     var10001 = 0;
                  }

                  if (var8 >= 0) {
                     break label105;
                  }

                  if (var10001 != 0) {
                     break;
                  }

                  if (a4 < a(4270, 1015544599783903203L ^ var12)) {
                     Y(
                        (float)((double)(var30[var31] * var20) + var23),
                        (float)((double)(var30[var31 + 1] * var21) + var25),
                        (float)((double)(var30[var31 + 2] * var22) + var27),
                        (float)((double)(var30[var31 + 3] * var20) + var23),
                        (float)((double)(var30[var31 + 4] * var21) + var25),
                        var16,
                        (float)((double)(var30[var31 + 5] * var22) + var27),
                        var19
                     );
                     var31 += 6;
                     if (true) {
                        continue;
                     }
                  }
               }

               if (var4 <= 0) {
                  return;
               }

               var10000 = a4;
               break;
            }

            var10001 = 0;
         }

         label116: {
            label117: {
               if (var8 < 0) {
                  if (var10001 != 0) {
                     break label117;
                  }

                  var10001 = var29;
               }

               label118: {
                  if (var4 >= 0) {
                     if (var10000 == var10001 && !var11) {
                        return;
                     }

                     var10000 = aA;
                     if (var4 <= 0) {
                        break label118;
                     }

                     var10001 = 0;
                  }

                  if (var10001 != 0) {
                     break label116;
                  }

                  aA = var10000 + 1;
                  var10000 = var19 * a(27159, 3043322434072442189L ^ var12);
               }

               var31 = var10000;
               T[var31] = (float)((double)(var0.E * var20) + var23);
               T[var31 + 1] = (float)((double)(var0.R * var21) + var25);
               T[var31 + 2] = (float)((double)(var0.C * var22) + var27);
               T[var31 + 3] = var5;
               T[var31 + 4] = (float)((double)(var0.I * var20) + var23);
               T[var31 + 5] = (float)((double)(var0.O * var21) + var25);
               T[var31 + a(2860, 5724766056114033772L ^ var12)] = (float)((double)(var0.b * var22) + var27);
               T[var31 + a(4107, 4274599022333529948L ^ var12)] = var6;
               T[var31 + a(24078, 7562444402161369427L ^ var12)] = var7;
               T[var31 + a(17288, 1213321496026864846L ^ var12)] = var9;
               T[var31 + a(10661, 1493801822669190893L ^ var12)] = 0.0F;
               T[var31 + a(14563, 6679972719138383785L ^ var12)] = 0.0F;
               var10000 = ((var11) ? 1 : 0);
            }

            if (var10000 == 0) {
               return;
            }

            var10000 = var19;
         }

         if (var10000 == 0) {
            float[] var32 = var0.J;
            byte var33 = 0;

            while (var33 < var32.length) {
               label61: {
                  long var10002;
                  label121: {
                     var10000 = O;
                     var10001 = 0;
                     if (var4 > 0) {
                        if (false) {
                           break label61;
                        }

                        var38 = 18407;
                        var10002 = 6046385448131811506L;
                        if (var8 > 0) {
                           break label121;
                        }

                        var10001 = a(18407, 6046385448131811506L ^ var12);
                     }

                     if (O >= var10001) {
                        break;
                     }

                     var10000 = O++;
                     var38 = 24078;
                     var10002 = 7562444402161369427L ^ var12;
                  }

                  var10000 *= a(var38, var10002);
               }

               int var34 = var10000;
               P[var34] = (float)((double)(var32[var33] * var20) + var23);
               P[var34 + 1] = (float)((double)(var32[var33 + 1] * var21) + var25);
               P[var34 + 2] = (float)((double)(var32[var33 + 2] * var22) + var27);
               P[var34 + 4] = (float)((double)(var32[var33 + 3] * var20) + var23);
               P[var34 + 5] = (float)((double)(var32[var33 + 4] * var21) + var25);
               P[var34 + a(2860, 5724766056114033772L ^ var12)] = (float)((double)(var32[var33 + 5] * var22) + var27);
               var33 += 6;
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private static float i(long var0, double var2, float var4) {
      boolean var5 = false;
      return var4 > 1.0E-5F ? (float)(var2 / (double)(var4 * 0.5F)) : 1.0F;
   }

   private static void Y(float var0, float var1, float var2, float var3, float var4, long var5, float var7, int var8) {
      boolean var9;
      float var11;
      float var12;
      float var10000;
      s.transform(f.set(var0, var1, var2, 1.0F));
      s.transform(aN.set(var3, var4, var7, 1.0F));
      var9 = false;
      float var10 = 1.0E-4F;
      var11 = f.z + f.w;
      var12 = aN.z + aN.w;
      var10000 = var11;
      label43:
      if (!var9) {
         if (var11 < 1.0E-4F) {
            var10000 = var12;
            if (var9) {
               break label43;
            }

            if (var12 < 1.0E-4F) {
               return;
            }
         }

         var10000 = var11;
      }

      label36: {
         label35: {
            label34: {
               float var10001 = 1.0E-4F;
               if (!var9) {
                  if (var10000 < 1.0E-4F) {
                     var10000 = 1.0E-4F;
                     if (var5 < 0L) {
                        break label35;
                     }

                     float var13 = (1.0E-4F - var11) / (var12 - var11);
                     var0 += (var3 - var0) * var13;
                     var1 += (var4 - var1) * var13;
                     var2 += (var7 - var2) * var13;
                     f.lerp(aN, var13);
                     if (!var9) {
                        break label34;
                     }
                  }

                  var10000 = var12;
                  if (var9) {
                     break label36;
                  }

                  var10001 = 1.0E-4F;
               }

               if (var10000 < var10001) {
                  float var21 = (1.0E-4F - var12) / (var11 - var12);
                  var3 += (var0 - var3) * var21;
                  var4 += (var1 - var4) * var21;
                  var7 += (var2 - var7) * var21;
                  aN.lerp(f, var21);
               }
            }

            var10000 = f.x / f.w * 0.5F + 0.5F;
         }

         var10000 *= (float)p;
      }

      float var22 = var10000;
      float var14 = (f.y / f.w * 0.5F + 0.5F) * (float)J;
      float var15 = (aN.x / aN.w * 0.5F + 0.5F) * (float)p;
      float var16 = (aN.y / aN.w * 0.5F + 0.5F) * (float)J;
      S = Math.min(S, Math.min(var22, var15));
      q = Math.min(q, Math.min(var14, var16));
      g = Math.max(g, Math.max(var22, var15));
      a3 = Math.max(a3, Math.max(var14, var16));
      int var17 = a4++ * a(18407, 6046397310034485590L ^ var5);
      aS[var17] = var22;
      aS[var17 + 1] = var14;
      aS[var17 + 2] = I(var0, var1, var2);
      aS[var17 + 3] = f.w;
      aS[var17 + 4] = var15;
      aS[var17 + 5] = var16;
      aS[var17 + a(2860, 5724771887345790344L ^ var5)] = I(var3, var4, var7);
      aS[var17 + a(13172, 4797075675861145024L ^ var5)] = aN.w;
      aS[var17 + a(24078, 7562457241186416823L ^ var5)] = var0;
      aS[var17 + a(11870, 2096409564611070177L ^ var5)] = var1;
      aS[var17 + a(29078, 6786875557087581987L ^ var5)] = var2;
      aS[var17 + a(491, 8548876226752800599L ^ var5)] = (float)var8;
      aS[var17 + a(23496, 3602540271558540664L ^ var5)] = var3;
      aS[var17 + a(20126, 7273321340050417727L ^ var5)] = var4;
      aS[var17 + a(16097, 6242214301564852298L ^ var5)] = var7;
      float var18 = var3 - var0;
      float var19 = var4 - var1;
      float var20 = var7 - var2;
      aS[var17 + a(14695, 6376038847323365328L ^ var5)] = (float)Math.sqrt((double)(var18 * var18 + var19 * var19 + var20 * var20));
   }

   private static float I(float var0, float var1, float var2) {
      s.transform(am.set(var0 * 0.9947917F, var1 * 0.9947917F, var2 * 0.9947917F, 1.0F));
      return am.z / am.w * 0.5F + 0.5F;
   }

   private static float k(long var0, int var2, int var3) {
      int var10000 = var2 >>> var3;
      short var10001 = 19270;
      long var10002 = 5544910424246430350L ^ var0;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   public static void install(BlockOutlineModule var0, ModuleContext var1) {
      e = var0;
      E = var1;
   }

   public static void metric(String var0) {
      if (E != null) {
         E.metric(var0, var0.equals("drawn") ? (double)(++W) : (double)(++b));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.OUTLINE);
      } catch (Exception var34) {
         var2++;
      }

      try {
         if (y != null) {
            y.close();
         }
      } catch (Exception var32) {
         var2++;
      } finally {
         y = null;
      }

      try {
         if (V != null) {
            V.close();
         }
      } catch (Exception var30) {
         var2++;
      } finally {
         V = null;
      }

      try {
         if (U != null) {
            MemoryUtil.memFree(U);
         }
      } catch (Exception var28) {
         var2++;
      } finally {
         U = null;
      }

      v();
      l = null;
      e = null;
      E = null;
      B = 0L;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var13 = new String[11];
      int var11 = 0;
      String var10 = "\u0081wR¢÷\u0085\u008ab#\u0096ðÃ\u007f\u001463\u0005ÂZx\u008e*ÊïÜ»\u009a¿\u0013R>ÞçÔ\u001fò±zß¸\u0014(Þ\u009d\u0001È8Z\u0000.©T®m\u0091\u008c\u0084ú¨£¢\u001f6Ó´\u0014\u0004m«ôÿ\u0005ÍÜÛ×÷;¶\u008a\u0015õX\u009eÎöÂtÝÈºÑ\u0017\u009f¾g÷ãÆ\u0084\u008d\"\u0082T)Ën^Ü¶»¹ÚÏRD\u0086vÖ\u008f*ýþ\u008cÇÿ÷cUb\u00901eë\u0014$T\f\u008aÐ\u0006 y\u0093\u008a7?¡û\b\u0014\u008f\u009f2W¼ÊR|Q%¯âô\u0094Þ7\u0087rÐA\rË\u008cº5\u00ad\u0086\u001fâb\u0000Ø \u0014";
      int var12 = "\u0081wR¢÷\u0085\u008ab#\u0096ðÃ\u007f\u001463\u0005ÂZx\u008e*ÊïÜ»\u009a¿\u0013R>ÞçÔ\u001fò±zß¸\u0014(Þ\u009d\u0001È8Z\u0000.©T®m\u0091\u008c\u0084ú¨£¢\u001f6Ó´\u0014\u0004m«ôÿ\u0005ÍÜÛ×÷;¶\u008a\u0015õX\u009eÎöÂtÝÈºÑ\u0017\u009f¾g÷ãÆ\u0084\u008d\"\u0082T)Ën^Ü¶»¹ÚÏRD\u0086vÖ\u008f*ýþ\u008cÇÿ÷cUb\u00901eë\u0014$T\f\u008aÐ\u0006 y\u0093\u008a7?¡û\b\u0014\u008f\u009f2W¼ÊR|Q%¯âô\u0094Þ7\u0087rÐA\rË\u008cº5\u00ad\u0086\u001fâb\u0000Ø \u0014"
         .length();
      char var9 = '\r';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label65: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var14 = 0;
               var50 = var29;
               int _vf_len_1 = var10003;
               char[] var61;
               int var10004;
               if (var10003 <= 1) {
                  var61 = var29;
                  var10004 = var14;
               } else {
                  var50 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var61 = var29;
                  var10004 = var14;
               }

               while (true) {
                  var61[var10004] = (char)(var61[var10004] ^ switch (var14 % 7) {
                     case 0 -> 117;
                     case 1 -> 123;
                     case 2 -> 69;
                     case 3 -> 104;
                     case 4 -> 7;
                     case 5 -> 35;
                     default -> 65;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var61 = var50;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var61 = var50;
                     var10004 = var14;
                  }
               }
            }

            String var68 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var68;
                  if ((var17 += var9) >= var12) {
                     break label70;
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  if (var11 >= var13.length) {
                     break label70;
                  }
                  var13[var11++] = var68;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "X´iÚ¡.Ñ\u009fùWÅÊ}|´%\u0013âc\u0094,7Ùr\u001bAA\u0096>úáÑ\u0097~+FÂ½årê|\u008d\u0099óJt'·7Ûß";
                  var12 = "X´iÚ¡.Ñ\u009fùWÅÊ}|´%\u0013âc\u0094,7Ùr\u001bAA\u0096>úáÑ\u0097~+FÂ½årê|\u008d\u0099óJt'·7Ûß".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }

                     bb = var13;
                     cb = new String[11];
                     long var0 = 61556052858093L;
                     long[] var6 = new long[34];
                     int var3 = 0;
                     String var4 = "\u0086¸\u009a§ýÃ\u0013\u0003`×Ê`a\u0018ò³#\u0096\u0088^WI=\u0080XöM/.â¶3Cª\u0094\u008fÉ\u008a1»g=e>ókªÇ%<Tlô\u0002ü0X[Ë#çç»\u0082Õ5e\u0016å\u0012Íö\u0018¥ñ\u0087J\u0086NTß\u000e\u0084o¸óÊ©ªN¼óÏj@çr+Xq#\fpK®Ó\u0088G²\u0088\u0088J1\u0005\u008bÃ\u0003\u008f\u001d_YÁu=Àú\u0018!¤\u0016\u0083\u0085î\u0014Ý{¹\u0004v\u0017\nøí ª\u009bt\u0091°«þ\u008c1ðZSÒ\u0010HÇ\u0003\u0092/\u000b\u0000Ñáh\u000bYá\u0095\u009b\u008a\u0002\u0098\"\"Ísµ´-,F\tÚd\u0005±éaÊ\u0000ûÂ\u0084\u0090D\u0082Ú£=øÈ¢Ø°dïø\u008e\u0095\u0000\u0093{\u000f\u000b.\u008dlh¿Ôk\u0017[&¥\u0017rí{\u008c\u009f:»µ0\u00036*Ít7':\u001bºN&m\u008apq_";
                     int var5 = "\u0086¸\u009a§ýÃ\u0013\u0003`×Ê`a\u0018ò³#\u0096\u0088^WI=\u0080XöM/.â¶3Cª\u0094\u008fÉ\u008a1»g=e>ókªÇ%<Tlô\u0002ü0X[Ë#çç»\u0082Õ5e\u0016å\u0012Íö\u0018¥ñ\u0087J\u0086NTß\u000e\u0084o¸óÊ©ªN¼óÏj@çr+Xq#\fpK®Ó\u0088G²\u0088\u0088J1\u0005\u008bÃ\u0003\u008f\u001d_YÁu=Àú\u0018!¤\u0016\u0083\u0085î\u0014Ý{¹\u0004v\u0017\nøí ª\u009bt\u0091°«þ\u008c1ðZSÒ\u0010HÇ\u0003\u0092/\u000b\u0000Ñáh\u000bYá\u0095\u009b\u008a\u0002\u0098\"\"Ísµ´-,F\tÚd\u0005±éaÊ\u0000ûÂ\u0084\u0090D\u0082Ú£=øÈ¢Ø°dïø\u008e\u0095\u0000\u0093{\u000f\u000b.\u008dlh¿Ôk\u0017[&¥\u0017rí{\u008c\u009f:»µ0\u00036*Ít7':\u001bºN&m\u008apq_"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var36 = var3++;
                        long var56 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var69 = -1;

                        while (true) {
                           long var72 = var56 ^ var0;
                           switch (var69) {
                              case 0:
                                 var19[var36] = var72;
                                 if (var2 >= var5) {
                                    db = var6;
                                    eb = new Integer[34];
                                    short var20 = 6995;
                                    t = 16;
                                    short var21 = 29674;
                                    D = 192;
                                    short var22 = 29143;
                                    ao = 8;
                                    short var23 = 6995;
                                    aa = 16;
                                    short var24 = 18061;
                                    h = 13472;
                                    short var25 = 13656;
                                    M = 5;
                                    short var26 = 19746;
                                    ap = 18;
                                    short var27 = 25117;
                                    v = 12;
                                    long var58 = 61556052861005L ^ var0;
                                    byte var47 = -1;
                                    fb = var58;
                                    d = 2.0F * (float)Math.sqrt(620.0) * 0.85F;
                                    aR = new Matrix4f();
                                    s = new Matrix4f();
                                    aO = new Matrix4f();
                                    j = 1.0F;
                                    aX = new double[6];
                                    av = new double[6];
                                    C = new double[6];
                                    w = new AssetHelper_O(0.0F, 420.0F, 41.0F);
                                    Y = new AssetHelper_O(1.0F, 380.0F, 23.0F);
                                    G = new double[3];
                                    a = new int[3];
                                    n = new ArrayList<>();
                                    aS = new float[3072];
                                    T = new float[96];
                                    P = new float[128];
                                    f = new Vector4f();
                                    aN = new Vector4f();
                                    am = new Vector4f();
                                    break label44;
                                 }
                                 break;
                              default:
                                 var19[var36] = var72;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = " \u001a!åu\"×L-\u0004\\RIëo?";
                                 var5 = " \u001a!åu\"×L-\u0004\\RIëo?".length();
                                 var2 = 0;
                           }

                           int var38 = var2;
                           var2 += 8;
                           var7 = var4.substring(var38, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var36 = var3++;
                           var56 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var69 = 0;
                        }
                     }
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 26906) & 65535;
      if (cb[var3] == null) {
         char[] var4 = bb[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 129;
            case 1 -> 159;
            case 2 -> 115;
            case 3 -> 157;
            case 4 -> 200;
            case 5 -> 55;
            case 6 -> 251;
            case 7 -> 173;
            case 8 -> 73;
            case 9 -> 66;
            case 10 -> 227;
            case 11 -> 195;
            case 12 -> 199;
            case 13 -> 217;
            case 14 -> 189;
            case 15 -> 2;
            case 16 -> 183;
            case 17 -> 166;
            case 18 -> 174;
            case 19 -> 220;
            case 20 -> 135;
            case 21 -> 247;
            case 22 -> 169;
            case 23 -> 228;
            case 24 -> 31;
            case 25 -> 108;
            case 26 -> 127;
            case 27 -> 98;
            case 28 -> 22;
            case 29 -> 74;
            case 30 -> 16;
            case 31 -> 193;
            case 32 -> 49;
            case 33 -> 130;
            case 34 -> 151;
            case 35 -> 238;
            case 36 -> 69;
            case 37 -> 190;
            case 38 -> 12;
            case 39 -> 5;
            case 40 -> 3;
            case 41 -> 206;
            case 42 -> 146;
            case 43 -> 110;
            case 44 -> 176;
            case 45 -> 162;
            case 46 -> 10;
            case 47 -> 241;
            case 48 -> 70;
            case 49 -> 225;
            case 50 -> 230;
            case 51 -> 21;
            case 52 -> 85;
            case 53 -> 179;
            case 54 -> 142;
            case 55 -> 101;
            case 56 -> 163;
            case 57 -> 24;
            case 58 -> 0;
            case 59 -> 61;
            case 60 -> 106;
            case 61 -> 145;
            case 62 -> 121;
            case 63 -> 104;
            case 64 -> 124;
            case 65 -> 83;
            case 66 -> 205;
            case 67 -> 156;
            case 68 -> 33;
            case 69 -> 11;
            case 70 -> 56;
            case 71 -> 107;
            case 72 -> 23;
            case 73 -> 237;
            case 74 -> 89;
            case 75 -> 75;
            case 76 -> 138;
            case 77 -> 253;
            case 78 -> 144;
            case 79 -> 103;
            case 80 -> 167;
            case 81 -> 234;
            case 82 -> 36;
            case 83 -> 140;
            case 84 -> 94;
            case 85 -> 219;
            case 86 -> 232;
            case 87 -> 136;
            case 88 -> 95;
            case 89 -> 171;
            case 90 -> 105;
            case 91 -> 202;
            case 92 -> 210;
            case 93 -> 188;
            case 94 -> 32;
            case 95 -> 231;
            case 96 -> 57;
            case 97 -> 185;
            case 98 -> 244;
            case 99 -> 67;
            case 100 -> 9;
            case 101 -> 117;
            case 102 -> 153;
            case 103 -> 79;
            case 104 -> 122;
            case 105 -> 26;
            case 106 -> 37;
            case 107 -> 178;
            case 108 -> 78;
            case 109 -> 45;
            case 110 -> 48;
            case 111 -> 203;
            case 112 -> 201;
            case 113 -> 235;
            case 114 -> 198;
            case 115 -> 143;
            case 116 -> 132;
            case 117 -> 222;
            case 118 -> 148;
            case 119 -> 111;
            case 120 -> 109;
            case 121 -> 52;
            case 122 -> 215;
            case 123 -> 34;
            case 124 -> 96;
            case 125 -> 186;
            case 126 -> 18;
            case 127 -> 1;
            case 128 -> 92;
            case 129 -> 137;
            case 130 -> 246;
            case 131 -> 172;
            case 132 -> 131;
            case 133 -> 27;
            case 134 -> 4;
            case 135 -> 216;
            case 136 -> 181;
            case 137 -> 100;
            case 138 -> 254;
            case 139 -> 90;
            case 140 -> 68;
            case 141 -> 116;
            case 142 -> 41;
            case 143 -> 46;
            case 144 -> 249;
            case 145 -> 168;
            case 146 -> 72;
            case 147 -> 226;
            case 148 -> 252;
            case 149 -> 102;
            case 150 -> 112;
            case 151 -> 64;
            case 152 -> 223;
            case 153 -> 93;
            case 154 -> 242;
            case 155 -> 177;
            case 156 -> 82;
            case 157 -> 38;
            case 158 -> 126;
            case 159 -> 20;
            case 160 -> 187;
            case 161 -> 8;
            case 162 -> 221;
            case 163 -> 86;
            case 164 -> 51;
            case 165 -> 155;
            case 166 -> 58;
            case 167 -> 196;
            case 168 -> 209;
            case 169 -> 154;
            case 170 -> 161;
            case 171 -> 208;
            case 172 -> 158;
            case 173 -> 42;
            case 174 -> 14;
            case 175 -> 15;
            case 176 -> 63;
            case 177 -> 120;
            case 178 -> 245;
            case 179 -> 212;
            case 180 -> 6;
            case 181 -> 81;
            case 182 -> 128;
            case 183 -> 160;
            case 184 -> 39;
            case 185 -> 147;
            case 186 -> 114;
            case 187 -> 239;
            case 188 -> 43;
            case 189 -> 60;
            case 190 -> 164;
            case 191 -> 29;
            case 192 -> 207;
            case 193 -> 255;
            case 194 -> 213;
            case 195 -> 165;
            case 196 -> 97;
            case 197 -> 197;
            case 198 -> 180;
            case 199 -> 54;
            case 200 -> 211;
            case 201 -> 35;
            case 202 -> 184;
            case 203 -> 47;
            case 204 -> 125;
            case 205 -> 50;
            case 206 -> 99;
            case 207 -> 19;
            case 208 -> 229;
            case 209 -> 214;
            case 210 -> 13;
            case 211 -> 233;
            case 212 -> 7;
            case 213 -> 236;
            case 214 -> 30;
            case 215 -> 28;
            case 216 -> 91;
            case 217 -> 40;
            case 218 -> 119;
            case 219 -> 62;
            case 220 -> 84;
            case 221 -> 59;
            case 222 -> 25;
            case 223 -> 17;
            case 224 -> 80;
            case 225 -> 133;
            case 226 -> 134;
            case 227 -> 240;
            case 228 -> 182;
            case 229 -> 218;
            case 230 -> 141;
            case 231 -> 87;
            case 232 -> 152;
            case 233 -> 204;
            case 234 -> 194;
            case 235 -> 65;
            case 236 -> 53;
            case 237 -> 77;
            case 238 -> 139;
            case 239 -> 192;
            case 240 -> 191;
            case 241 -> 224;
            case 242 -> 76;
            case 243 -> 170;
            case 244 -> 243;
            case 245 -> 113;
            case 246 -> 150;
            case 247 -> 248;
            case 248 -> 118;
            case 249 -> 44;
            case 250 -> 175;
            case 251 -> 123;
            case 252 -> 250;
            case 253 -> 88;
            case 254 -> 149;
            default -> 71;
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

         cb[var3] = new String(var4).intern();
      }

      return cb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6016;
      if (eb[var3] == null) {
         eb[var3] = (int)(db[var3] ^ var1);
      }

      return eb[var3];
   }

   private static final class Inner_s {
      final OutlineISO88591 Q;
      final double[] D;
      final float T;
      final float G;
      final boolean F;
      float r;

      private Inner_s(OutlineISO88591 var1, double[] var2, float var3, float var4, boolean var5) {
         this.Q = var1;
         this.D = var2;
         this.T = var3;
         this.G = var4;
         this.F = var5;
      }

      static OutlineDrawFailures.Inner_s fade(OutlineISO88591 var0, double[] var1, float var2) {
         return new OutlineDrawFailures.Inner_s(var0, (double[])var1.clone(), 0.2F, var2, false);
      }

      static OutlineDrawFailures.Inner_s ripple(OutlineISO88591 var0, double[] var1) {
         return new OutlineDrawFailures.Inner_s(var0, var1, 0.55F, 1.0F, true);
      }

      float alpha(float var1) {
         return this.F ? this.G * (1.0F - var1) * (1.0F - var1) : this.G * (1.0F - dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(var1));
      }

      float scale(float var1) {
         return this.F ? 1.0F + 0.16F * dev.purxiy.core.asset.AssetListener_U.EXPO_OUT.apply(var1) : 1.0F - 0.05F * dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(var1);
      }

      float heat(float var1) {
         return this.F ? 1.0F - 0.5F * var1 : 0.0F;
      }
   }
}
