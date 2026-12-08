package dev.purxiy.features.glass;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1533;
import net.minecraft.class_1542;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;

public final class GlassMirrorCapture {
   static final int o;
   private static final int B;
   private static final RenderStateDataKey<GlassMirrorCapture.Inner_u> A;
   private static final GlassISO88591 R;
   private static final GlassISO88591 C;
   private static final Set<class_630> m;
   private static final float k = 0.32F;
   private static final float d = 0.07F;
   private static final GlassHelper_N S;
   private static final GlassHelper_N W;
   private static final float[] O;
   private static final float[] I;
   private static final float[] u;
   private static int h;
   private static int t;
   private static long z;
   private static boolean l;
   private static boolean Y;
   private static int G;
   @Nullable
   private static class_638 x;
   private static long f;
   private static float y;
   private static final Matrix4f N;
   private static final Matrix4f v;
   private static double M;
   private static double L;
   private static double j;
   @Nullable
   private static GpuBufferSlice a;
   @Nullable
   private static GpuTextureView D;
   private static final float[] X;
   private static final float[] F;
   private static float q;
   private static float T;
   private static float i;
   private static boolean r;
   private static final Vector3f b;
   private static final Vector3f K;
   private static final Vector3f H;
   static double c;
   private static boolean Z;
   static float w;
   private static boolean U;
   @Nullable
   private static String E;
   private static final Set<class_10017> s;
   static GlassModule V;
   private static ModuleContext P;
   private static int g;
   private static int Q;
   public static int p;
   private static final String[] e;
   private static final String[] n;
   private static final long[] J;
   private static final Integer[] ab;

   private GlassMirrorCapture() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      long var4 = 39747609375578L;
      long var10001 = var4 ^ 3917437497807L;
      int var6 = (int)((var4 ^ 3917437497807L) >>> 32);
      int var7 = (int)((var4 ^ 3917437497807L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var4 ^ 108072603861502L;
      int var20 = -1982040540 - -19589;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         long var11 = System.nanoTime();
         y = f != 0L && var11 - f < 500000000L ? (float)(var11 - f) / 1.0E9F : 0.0F;
         f = var11;
         z++;
         R.reset();
         D = null;
         h = 1;
         t = 0;
         G = 0;
         class_310 var13 = class_310.method_1551();
         GlassModule var14 = V;
         if (var13.field_1687 != x) {
            x = var13.field_1687;
            r = false;
         }

         l = var14.enabled() && var13.field_1687 != null && !var13.field_1773.method_35765() && dev.purxiy.features.glass.GlassPurxiyGlass.ready();
         if (!l) {
            r = false;
         } else {
            try {
               N.set(var1);
               class_243 var15 = var0.method_71156();
               M = var15.field_1352;
               L = var15.field_1351;
               j = var15.field_1350;
               a = var3;
               Matrix4f var16 = new Matrix4f(var1).invert();
               var16.transformDirection(b.set(1.0F, 0.0F, 0.0F)).normalize();
               var16.transformDirection(K.set(0.0F, 1.0F, 0.0F)).normalize();
               var16.transformDirection(H.set(0.0F, 0.0F, 1.0F)).normalize();
               K(var14, var6, var7, (char)var8);
               GlassHelper_N var17 = S;
               var17.y = false;
               var17.E.identity();
               var17.k.set(var2).mul(var1);
               var17.k.invert(var17.X);
               var17.n.set(0.0F, 1.0F, 0.0F);
               var17.q.set(b);
               var17.v.set(b).mul(-2.6F).add(K.x * 3.2F, K.y * 3.2F, K.z * 3.2F).add(H.x * 1.6F, H.y * 1.6F, H.z * 1.6F);
               var17.N.set(b).mul(3.0F).add(K.x * 0.6F, K.y * 0.6F, K.z * 0.6F).add(H.x * 0.8F, H.y * 0.8F, H.z * 0.8F);
               var17.V = 0.32F;
               var17.r = O;
               Q(var13, var0, var9, var17);
               var17.look(X, q, T, i);
            } catch (Throwable var18) {
               int var21 = 1982040540 - 17786;
               metric("draw_failures");
               l = false;
               fail(var18);
            }
         }
      }
   }

   private static void K(GlassModule var0, int var1, int var2, char var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      int var7 = var0.o.argb();
      boolean var6 = false;
      F[0] = (float)(var7 >> a(3079, 1367246298925133906L ^ var4) & a(20301, 3829869540283200287L ^ var4)) / 255.0F;
      F[1] = (float)(var7 >> a(15303, 278887298764392339L ^ var4) & a(20301, 3829869540283200287L ^ var4)) / 255.0F;
      F[2] = (float)(var7 & a(20301, 3829869540283200287L ^ var4)) / 255.0F;
      float var8 = r ? 1.0F - (float)Math.exp((double)(-y) * 6.0) : 1.0F;
      int var9 = 0;

      float var10;
      float var10001;
      label41: {
         while (true) {
            if (var9 < 3) {
               boolean var10000 = var6;
               if (var2 > 0) {
                  if (var6) {
                     break;
                  }

                  X[var9] = X[var9] + (F[var9] - X[var9]) * var8;
                  var10000 = var6;
                  var9++;
               }

               if (!var10000) {
                  continue;
               }
            }

            if (var2 >= 0) {
               var10 = q;
               if (var2 > 0) {
                  var10001 = var0.j.floatValue();
                  if (var6) {
                     break label41;
                  }

                  q = var10 + (var10001 - q) * var8;
                  var10 = T + (var0.G.floatValue() - T) * var8;
               }

               T = var10;
            }
            break;
         }

         var10 = i;
         var10001 = var0.I.enabled() ? 1.0F : 0.0F;
      }

      i = var10 + (var10001 - i) * var8;
      r = true;
   }

   private static void Q(class_310 var0, class_4184 var1, long var2, GlassHelper_N var4) {
      byte var26 = 0;
      long var5;
      byte var7;
      float[] var8;
      float[] var9;
      float[] var10;
      Vector3f var11;
      float var14;
      class_638 var15;
      int var16;
      int var10000;
      label72: {
         label75: {
            var5 = var2 ^ 2882482268937L;
            var8 = var4.e;
            var9 = var4.I;
            var10 = var4.w;
            var11 = var4.B;
            var14 = var1.method_55437();
            var15 = var0.field_1687;
            var7 = 0;
            var16 = (Integer)var1.method_75756().method_75689(class_12206.field_63746, var14);
            int var17 = (Integer)var1.method_75756().method_75689(class_12206.field_63742, var14);
            var10000 = var17;
            if (var7 == 0) {
               e(var5, var17, var8);
               class_638 var22 = var15;
               if (var2 > 1L) {
                  if (var15 == null) {
                     break label75;
                  }

                  var22 = var15;
               }

               var10000 = ((var22.method_8597().comp_642()) ? 1 : 0);
            }

            if (var7 != 0) {
               break label72;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label72;
            }
         }

         var10000 = 0;
      }

      float var12;
      float var13;
      label59: {
         label79: {
            int var18 = var10000;
            var10000 = var7;
            if (var2 > 0L) {
               if (var7 != 0) {
                  break label79;
               }

               var10000 = var18;
            }

            if (var10000 != 0) {
               label50: {
                  label49: {
                     e(var5, var16, var9);
                     float var19 = (Float)var1.method_75756().method_75689(class_12206.field_64340, var14) * (float) (Math.PI / 180.0);
                     var13 = class_3532.method_15363((Float)var1.method_75756().method_75689(class_12206.field_64346, var14), 0.0F, 1.0F);
                     long var27;
                     var10000 = (var27 = var2 - 1L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                     float var20 = class_3532.method_15362((double)var19);
                     if (var10000 > 0 && var7 == 0) {
                        Vector3f var25 = var11.set(-class_3532.method_15374((double)var19), var20, 0.0F);
                        if (var2 >= 1L) {
                           var25.normalize();
                           if (var20 > -0.08F) {
                              float var21 = 1.0F - class_3532.method_15363(var20 / 0.35F, 0.0F, 1.0F);
                              var26 = var7;
                              var12 = class_3532.method_15363((var20 + 0.08F) / 0.2F, 0.0F, 1.0F) * (1.0F - var15.method_8430(var14) * 0.85F);
                              if (var2 <= 1L) {
                                 break label50;
                              }

                              var10[0] = 1.0F;
                              var10[1] = 0.94F - 0.22F * var21;
                              var10[2] = 0.86F - 0.4F * var21;
                              if (var7 == 0) {
                                 break label49;
                              }
                           }

                           var25 = var11;
                        }

                        var25.negate();
                     }

                     var12 = 0.35F * class_3532.method_15363((-var20 - 0.08F) / 0.2F, 0.0F, 1.0F) * (1.0F - var15.method_8430(var14));
                     var10[0] = 0.72F;
                     var10[1] = 0.8F;
                     var10[2] = 1.0F;
                  }

                  var26 = var7;
               }

               if (var26 == 0) {
                  break label59;
               }
            }

            System.arraycopy(var8, 0, var9, 0, 3);
         }

         var13 = 0.0F;
         var12 = 0.0F;
      }

      var4.U = var12;
      var4.Q = var13;
      var4.b = time();
      var4.Y = w;
   }

   private static void e(long var0, int var2, float[] var3) {
      short var10003 = 31915;
      long var10004 = 6677303818570095555L ^ var0;
      int var10002 = var2 >> 16;
      var10003 = 13124;
      var10004 = 1860941381417604139L ^ var0;
      var3[0] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 5513;
      var10004 = 2983368519199372007L ^ var0;
      var10002 = var2 >> 8;
      var10003 = 20301;
      var10004 = 3829763151208802343L ^ var0;
      var3[1] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 20301;
      var10004 = 3829763151208802343L ^ var0;
      var3[2] = (float)(var2 & 0xFF) / 255.0F;
   }

   static float time() {
      double var0 = c >= 0.0 ? c : (double)System.nanoTime() / 1.0E9;
      return (float)(var0 % 3600.0);
   }

   public static void playerModel(class_591 var0) {
      m.add(var0.field_3394);
      m.add(var0.field_3483);
      m.add(var0.field_3484);
      m.add(var0.field_3486);
      m.add(var0.field_3482);
      m.add(var0.field_3479);
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      boolean var18 = false;
      long var2 = 12162641394683L;
      long var4 = var2 ^ 43181122815226L;
      long var6 = var2 ^ 21714330055784L;
      if (l && !var1.field_53333 && t < 192) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && !MixinListener_YE.dissolving(var1) && !dev.purxiy.features.glass.GlassDrawFailures.drawing()) {
            try {
               GlassModule var8 = V;
               class_310 var9 = class_310.method_1551();
               boolean var10 = var8.H.enabled();
               boolean var11;
               if (!(var0 instanceof class_11890)) {
                  if (var0 instanceof class_1542) {
                     if (!var10) {
                        return;
                     }

                     var11 = true;
                  } else {
                     if (!var10 || !V(var4, var0)) {
                        return;
                     }

                     var11 = false;
                  }
               } else {
                  label75:
                  if (var0 == var9.field_1724) {
                     if (!var8.B.enabled()) {
                        if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("preview-glass")) {
                           var18 = false;
                           break label75;
                        }
                     }

                     var18 = true;
                  } else {
                     var18 = var8.Y.enabled();
                  }

                  var11 = var18;
                  if (!var11 && (!var10 || !V(var4, var0))) {
                     return;
                  }
               }

               t++;
               int var12 = h < 64 ? h++ : 0;
               if (var12 > 0) {
                  int var13 = var12 * 8;
                  float var14 = var1.field_53330 * 0.5F;
                  O[var13] = (float)(var1.field_53325 - M);
                  O[var13 + 1] = (float)(var1.field_53326 + (double)var14 - L);
                  O[var13 + 2] = (float)(var1.field_53327 - j);
                  O[var13 + 3] = Math.max(0.2F, Math.max(var1.field_53329, var1.field_53330) * 0.5F + 0.05F);
                  O[var13 + 4] = E(var0, var6);
                  O[var13 + 5] = hash(var0.method_5628());
                  O[var13 + 6] = var0 instanceof class_1542 ? 1.0F : 0.0F;
                  O[var13 + 7] = 0.0F;
               }

               s.add(var1);
               var1.setData(A, new GlassMirrorCapture.Inner_u(z, var12, var11, var10));
            } catch (Throwable var15) {
               metric("draw_failures");
               fail(var15);
            }

            return;
         }
      }
   }

   private static boolean V(long var0, class_1297 var2) {
      boolean var3 = false;
      class_1297 var10000 = var2;
      boolean var10001 = false;
      if (var0 >= 1L) {
         if (true) {
            if (var2 instanceof class_1309 var5) {
               return !var5.method_6047().method_7960() || !var5.method_6079().method_7960();
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (!(var10000 instanceof class_1533)) {
            return false;
         }

         var10000 = var2;
      }

      class_1533 var4 = (class_1533)var10000;
      return !var4.method_6940().method_7960();
   }

   private static float E(class_1297 var0, long var1) {
      boolean var3 = false;
      if (var0 instanceof class_1309 var4 && var4.field_6235 > 0) {
         float var5 = class_310.method_1551().method_61966().method_60637(false);
         float var6 = ((float)var4.field_6235 - var5) / (float)Math.max(1, var4.field_6254);
         return class_3532.method_15363(var6, 0.0F, 1.0F);
      }

      return 0.0F;
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      GlassMirrorCapture.Inner_u var4 = (GlassMirrorCapture.Inner_u)var0.getData(A);
      if (var4 != null && var4.t == z && l) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && !dev.purxiy.features.glass.GlassDrawFailures.drawing()) {
            return new GlassArmor(var1, var1, R, var4.g, var4.G, var4.l, V.r.enabled(), m);
         }
      }

      return var1;
   }

   public static void enterItem() {
      G++;
   }

   public static void exitItem() {
      if (G > 0) {
         G--;
      }
   }

   static boolean inItem() {
      return G > 0;
   }

   public static void hudProjection(int var0, int var1, float var2) {
      v.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / (float)var1, 0.05F, 100.0F);
   }

   public static void beginHands(int var0) {
      C.reset();
      GlassModule var1 = V;
      class_310 var2 = class_310.method_1551();
      Y = var1.enabled() && (var1.B.enabled() || var1.H.enabled()) && var2.field_1687 != null && var2.field_1724 != null && dev.purxiy.features.glass.GlassPurxiyGlass.ready();
      if (Y) {
         W.E.set(RenderSystem.getModelViewMatrix());
         I[4] = var2.field_1724 != null && var2.field_1724.field_6235 > 0
            ? class_3532.method_15363(
               ((float)var2.field_1724.field_6235 - var2.method_61966().method_60637(false)) / (float)Math.max(1, var2.field_1724.field_6254), 0.0F, 1.0F
            )
            : 0.0F;
         I[5] = 0.37F;
         I[6] = 0.0F;
      }
   }

   public static class_11659 handCollector(class_11659 var0) {
      if (!Y) {
         return var0;
      } else {
         GlassModule var1 = V;
         return new GlassArmor(var0, var0, C, 0, var1.B.enabled(), var1.H.enabled(), var1.r.enabled(), m);
      }
   }

   static void beforeTranslucent() {
      if (l && !R.isEmpty()) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && Z) {
            try {
               class_276 var2 = class_310.method_1551().method_1522();
               if (var2.method_30278() != null) {
                  D = dev.purxiy.features.glass.GlassPurxiyGlass.x.keepDepth(var2.method_30278(), var2.field_1482, var2.field_1481);
               }
            } catch (Throwable var3) {
               metric("draw_failures");
               D = null;
               fail(var3);
            }

            return;
         }
      }
   }

   public static void renderWorld() {
      boolean var2 = l;
      l = false;
      if (var2 && !R.isEmpty()) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            try {
               class_276 var3 = class_310.method_1551().method_1522();
               if (var3.method_30277() == null || var3.method_71639() == null) {
                  return;
               }

               S.T = h;
               dev.purxiy.features.glass.GlassPurxiyGlass.x
                  .draw(R, var3.method_30277(), var3.method_71639(), var3.field_1482, var3.field_1481, S, D != null ? D : var3.method_71640(), a);
            } catch (Throwable var4) {
               metric("draw_failures");
               fail(var4);
            }

            return;
         }
      }
   }

   public static void renderHand() {
      long var0 = 52549456661274L;
      long var2 = var0 ^ 88964339526335L;
      boolean var4 = Y;
      Y = false;
      if (var4 && !C.isEmpty()) {
         try {
            class_276 var5 = class_310.method_1551().method_1522();
            if (var5.method_30277() == null || var5.method_71639() == null) {
               return;
            }

            GlassHelper_N var6 = W;
            var6.y = true;
            var6.k.set(v);
            var6.k.invert(var6.X);
            N.transformDirection(var6.n.set(0.0F, 1.0F, 0.0F)).normalize();
            var6.q.set(1.0F, 0.0F, 0.0F);
            var6.v.set(-0.9F, 1.05F, 0.45F);
            var6.N.set(1.1F, 0.25F, 0.35F);
            N.transformDirection(var6.B.set(S.B)).normalize();
            var6.U = S.U;
            System.arraycopy(S.w, 0, var6.w, 0, 3);
            System.arraycopy(S.I, 0, var6.I, 0, 3);
            System.arraycopy(S.e, 0, var6.e, 0, 3);
            var6.Q = S.Q;
            var6.b = time();
            var6.Y = w;
            var6.V = 0.07F;
            var6.look(X, q, T, i);
            Q(var2, var6.E);
            var6.r = I;
            var6.T = 1;
            dev.purxiy.features.glass.GlassPurxiyGlass.f.draw(C, var5.method_30277(), var5.method_71639(), var5.field_1482, var5.field_1481, var6, null, null);
         } catch (Throwable var7) {
            metric("draw_failures");
            fail(var7);
         }
      }
   }

   private static void Q(long var0, Matrix4f var2) {
      float[] var13 = null;
      int var10003 = 0;
      float[] var4 = C.data();
      Vector4f var5 = new Vector4f();
      boolean var3 = false;
      u[0] = u[1] = u[2] = Float.POSITIVE_INFINITY;
      u[3] = u[4] = u[5] = Float.NEGATIVE_INFINITY;
      int var6 = 0;

      label28: {
         float[] var11;
         short var12;
         float var14;
         float var15;
         label27: {
            while (true) {
               if (var6 < C.vertices()) {
                  var12 = 7627;
                  long var10002 = 8632779301659820714L ^ var0;
                  int var7 = var6 * 12;
                  var2.transform(var5.set(var4[var7], var4[var7 + 1], var4[var7 + 2], 1.0F));
                  u[0] = Math.min(u[0], var5.x);
                  long var16;
                  int var10000 = (var16 = var0 - 1L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
                  u[1] = Math.min(u[1], var5.y);
                  u[2] = Math.min(u[2], var5.z);
                  u[3] = Math.max(u[3], var5.x);
                  if (var10000 < 0) {
                     break label28;
                  }

                  var11 = u;
                  var12 = 4;
                  var13 = u;
                  var10003 = 4;
                  if (var3) {
                     break;
                  }

                  u[4] = Math.max(u[4], var5.y);
                  u[5] = Math.max(u[5], var5.z);
                  var6++;
                  if (!var3) {
                     continue;
                  }
               }

               I[0] = (u[0] + u[3]) * 0.5F;
               var11 = I;
               var12 = 1;
               var14 = u[1];
               var15 = u[4];
               if (var0 <= 0L) {
                  break label27;
               }

               I[1] = (var14 + var15) * 0.5F;
               var11 = I;
               var12 = 2;
               var13 = u;
               var10003 = 2;
               break;
            }

            var14 = var13[var10003] + u[5];
            var15 = 0.5F;
         }

         var11[var12] = var14 * var15;
      }

      float var9 = u[3] - u[0];
      float var10 = u[4] - u[1];
      float var8 = u[5] - u[2];
      I[3] = Math.max(0.1F, 0.5F * (float)Math.sqrt((double)(var9 * var9 + var10 * var10 + var8 * var8)));
   }

   static void look(GlassHelper_N var0) {
      long var1 = 29092979584102L;
      long var10001 = var1 ^ 67911283502835L;
      int var3 = (int)((var1 ^ 67911283502835L) >>> 32);
      int var4 = (int)((var1 ^ 67911283502835L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      if (!r) {
         K(V, var3, var4, (char)var5);
         r = false;
      }

      var0.look(X, q, T, i);
      var0.Y = w;
   }

   static void clear() {
      R.reset();
      C.reset();
      l = false;
      Y = false;
   }

   static void fail(Throwable var0) {
      String var3 = var0.toString();
      if (!var3.equals(E)) {
         E = var3;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy glass failed", var0);
      }
   }

   static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (float)(var1 & 65535) / 65536.0F;
   }

   private static void D(long var0) {
      Iterator var3 = s.iterator();
      boolean var2 = false;

      while (true) {
         if (var3.hasNext()) {
            class_10017 var4 = (class_10017)var3.next();
            if (var0 > 1L) {
               if (var2) {
                  break;
               }

               var4.setData(A, null);
            }

            if (!var2) {
               continue;
            }
         }

         if (var0 > 1L) {
            s.clear();
         }
         break;
      }
   }

   public static void install(GlassModule var0, ModuleContext var1) {
      V = var0;
      P = var1;
   }

   public static void metric(String var0) {
      if (P != null) {
         P.metric(var0, var0.equals("drawn") ? (double)(++g) : (double)(++Q));
      }
   }

   public static void uninstall() {
      long var0 = 67404897957728L;
      long var2 = var0 ^ 129831014440191L;
      int var4 = 0;

      try {
         dev.purxiy.features.glass.GlassPurxiyGlass.x.releaseInstanceResources();
      } catch (Exception var14) {
         var4++;
      }

      try {
         dev.purxiy.features.glass.GlassPurxiyGlass.f.releaseInstanceResources();
      } catch (Exception var13) {
         var4++;
      }

      try {
         if (D != null) {
            D.close();
         }
      } catch (Exception var11) {
         var4++;
      } finally {
         D = null;
      }

      m.clear();
      x = null;
      D(var2);
      V = null;
      P = null;
      f = 0L;
      r = false;
      if (var4 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var13 = 26286089432964L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "H\u0011Ó$d»¬\u009e\u001bÄjÞ´ê\fï\u00ad\u0099&+»\u0094ðä\u009c>à\u0005>ö&¥ª\r\u0019\u0013Â\u0019\u0007\u00adºÀ\u0011A\u0081Û\u000e\u000eÑ*àC\u0002W`\u0003\u0082wY¨Ò$\r\u009b'\u0000\u009eí\u007f\u0001½¹;í¸ò\rÎP8qX Qalu.]û";
      int var10 = "H\u0011Ó$d»¬\u009e\u001bÄjÞ´ê\fï\u00ad\u0099&+»\u0094ðä\u009c>à\u0005>ö&¥ª\r\u0019\u0013Â\u0019\u0007\u00adºÀ\u0011A\u0081Û\u000e\u000eÑ*àC\u0002W`\u0003\u0082wY¨Ò$\r\u009b'\u0000\u009eí\u007f\u0001½¹;í¸ò\rÎP8qX Qalu.]û"
         .length();
      char var7 = 14;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var12 = 0;
               var39 = var25;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var25;
                  var10004 = var12;
               } else {
                  var39 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var49 = var25;
                  var10004 = var12;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var12 % 7) {
                     case 0 -> 89;
                     case 1 -> 2;
                     case 2 -> 67;
                     case 3 -> 112;
                     case 4 -> 37;
                     case 5 -> 127;
                     default -> 43;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var12;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var56;
                  if ((var19 += var7) >= var10) {
                     break label70;
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  }
                  var11[var9++] = var56;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "ì\u009eÝ@£w\u009fiÜ¯9\u0086k$\u009e \u009a\u0015\u009b\u001f9\u0090\u0080Ì\u0005)±Þ\u009a\u0082\u001fªÿ|=\u0012µî³ÆyÉp\u0082Å\u0005\u008cì\u0006Û-";
                  var10 = "ì\u009eÝ@£w\u009fiÜ¯9\u0086k$\u009e \u009a\u0015\u009b\u001f9\u0090\u0080Ì\u0005)±Þ\u009a\u0082\u001fªÿ|=\u0012µî³ÆyÉp\u0082Å\u0005\u008cì\u0006Û-"
                     .length();
                  var7 = 19;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }

                     e = var11;
                     n = new String[9];
                     long[] var4 = new long[9];
                     int var1 = 0;
                     String var2 = "×^ÿO\fa-ú\u0004ë?ÀæªÌ\u0087uÆm=võ\u009eñnXã\u0012Ü¯Åý¸FÀí\u001dfê\u008aöQ[3\u0095¸ÝSP(=ak\u00adÄÆ";
                     int var3 = "×^ÿO\fa-ú\u0004ë?ÀæªÌ\u0087uÆm=võ\u009eñnXã\u0012Ü¯Åý¸FÀí\u001dfê\u008aöQ[3\u0095¸ÝSP(=ak\u00adÄÆ".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var32 = var1++;
                        long var45 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var13;
                           switch (var57) {
                              case 0:
                                 var21[var32] = var60;
                                 if (var0 >= var3) {
                                    J = var4;
                                    ab = new Integer[9];
                                    short var22 = 15433;
                                    o = 64;
                                    short var23 = 5247;
                                    B = 192;
                                    A = RenderStateDataKey.create(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                                       int var10000x = -857197800 - -27864;
                                       int var10001x = 857197800 - (char)-14805;
                                       return "purxiy:glass";
                                    }));
                                    R = new GlassISO88591();
                                    C = new GlassISO88591();
                                    m = Collections.newSetFromMap(new WeakHashMap<>());
                                    S = new GlassHelper_N();
                                    W = new GlassHelper_N();
                                    O = new float[512];
                                    I = new float[8];
                                    u = new float[6];
                                    h = 1;
                                    N = new Matrix4f();
                                    v = new Matrix4f();
                                    X = new float[]{1.0F, 1.0F, 1.0F};
                                    F = new float[3];
                                    b = new Vector3f(1.0F, 0.0F, 0.0F);
                                    K = new Vector3f(0.0F, 1.0F, 0.0F);
                                    H = new Vector3f(0.0F, 0.0F, 1.0F);
                                    c = -1.0;
                                    Z = true;
                                    w = -1.0F;
                                    s = Collections.newSetFromMap(new WeakHashMap<>());
                                    break label44;
                                 }
                                 break;
                              default:
                                 var21[var32] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u001aÿ=\u001d\\cbý\u0097ÔÛ¿·\u0086í@";
                                 var3 = "\u001aÿ=\u001d\\cbý\u0097ÔÛ¿·\u0086í@".length();
                                 var0 = 0;
                           }

                           int var34 = var0;
                           var0 += 8;
                           var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var32 = var1++;
                           var45 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var57 = 0;
                        }
                     }
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -17315) & 65535;
      if (n[var3] == null) {
         char[] var4 = e[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 10;
            case 1 -> 3;
            case 2 -> 94;
            case 3 -> 86;
            case 4 -> 178;
            case 5 -> 38;
            case 6 -> 134;
            case 7 -> 132;
            case 8 -> 230;
            case 9 -> 172;
            case 10 -> 69;
            case 11 -> 2;
            case 12 -> 141;
            case 13 -> 158;
            case 14 -> 144;
            case 15 -> 19;
            case 16 -> 21;
            case 17 -> 119;
            case 18 -> 176;
            case 19 -> 103;
            case 20 -> 104;
            case 21 -> 193;
            case 22 -> 140;
            case 23 -> 40;
            case 24 -> 90;
            case 25 -> 160;
            case 26 -> 162;
            case 27 -> 239;
            case 28 -> 133;
            case 29 -> 195;
            case 30 -> 36;
            case 31 -> 118;
            case 32 -> 181;
            case 33 -> 245;
            case 34 -> 31;
            case 35 -> 8;
            case 36 -> 51;
            case 37 -> 197;
            case 38 -> 64;
            case 39 -> 216;
            case 40 -> 215;
            case 41 -> 251;
            case 42 -> 147;
            case 43 -> 97;
            case 44 -> 234;
            case 45 -> 198;
            case 46 -> 52;
            case 47 -> 190;
            case 48 -> 48;
            case 49 -> 5;
            case 50 -> 9;
            case 51 -> 130;
            case 52 -> 25;
            case 53 -> 233;
            case 54 -> 74;
            case 55 -> 81;
            case 56 -> 28;
            case 57 -> 171;
            case 58 -> 114;
            case 59 -> 232;
            case 60 -> 202;
            case 61 -> 47;
            case 62 -> 148;
            case 63 -> 77;
            case 64 -> 20;
            case 65 -> 68;
            case 66 -> 192;
            case 67 -> 60;
            case 68 -> 250;
            case 69 -> 107;
            case 70 -> 186;
            case 71 -> 169;
            case 72 -> 23;
            case 73 -> 174;
            case 74 -> 39;
            case 75 -> 84;
            case 76 -> 59;
            case 77 -> 161;
            case 78 -> 18;
            case 79 -> 43;
            case 80 -> 124;
            case 81 -> 135;
            case 82 -> 89;
            case 83 -> 220;
            case 84 -> 224;
            case 85 -> 55;
            case 86 -> 213;
            case 87 -> 82;
            case 88 -> 62;
            case 89 -> 91;
            case 90 -> 57;
            case 91 -> 218;
            case 92 -> 183;
            case 93 -> 210;
            case 94 -> 222;
            case 95 -> 241;
            case 96 -> 1;
            case 97 -> 42;
            case 98 -> 11;
            case 99 -> 138;
            case 100 -> 99;
            case 101 -> 127;
            case 102 -> 67;
            case 103 -> 100;
            case 104 -> 12;
            case 105 -> 191;
            case 106 -> 240;
            case 107 -> 70;
            case 108 -> 205;
            case 109 -> 194;
            case 110 -> 173;
            case 111 -> 50;
            case 112 -> 139;
            case 113 -> 209;
            case 114 -> 53;
            case 115 -> 116;
            case 116 -> 13;
            case 117 -> 6;
            case 118 -> 226;
            case 119 -> 246;
            case 120 -> 78;
            case 121 -> 83;
            case 122 -> 41;
            case 123 -> 33;
            case 124 -> 208;
            case 125 -> 0;
            case 126 -> 30;
            case 127 -> 96;
            case 128 -> 189;
            case 129 -> 221;
            case 130 -> 152;
            case 131 -> 199;
            case 132 -> 225;
            case 133 -> 63;
            case 134 -> 113;
            case 135 -> 187;
            case 136 -> 15;
            case 137 -> 201;
            case 138 -> 88;
            case 139 -> 131;
            case 140 -> 125;
            case 141 -> 129;
            case 142 -> 180;
            case 143 -> 236;
            case 144 -> 231;
            case 145 -> 121;
            case 146 -> 56;
            case 147 -> 156;
            case 148 -> 95;
            case 149 -> 137;
            case 150 -> 29;
            case 151 -> 219;
            case 152 -> 45;
            case 153 -> 163;
            case 154 -> 182;
            case 155 -> 22;
            case 156 -> 204;
            case 157 -> 165;
            case 158 -> 253;
            case 159 -> 105;
            case 160 -> 244;
            case 161 -> 17;
            case 162 -> 54;
            case 163 -> 7;
            case 164 -> 153;
            case 165 -> 26;
            case 166 -> 92;
            case 167 -> 150;
            case 168 -> 117;
            case 169 -> 188;
            case 170 -> 166;
            case 171 -> 16;
            case 172 -> 177;
            case 173 -> 76;
            case 174 -> 248;
            case 175 -> 65;
            case 176 -> 175;
            case 177 -> 109;
            case 178 -> 211;
            case 179 -> 242;
            case 180 -> 214;
            case 181 -> 73;
            case 182 -> 75;
            case 183 -> 149;
            case 184 -> 136;
            case 185 -> 14;
            case 186 -> 128;
            case 187 -> 115;
            case 188 -> 247;
            case 189 -> 123;
            case 190 -> 237;
            case 191 -> 185;
            case 192 -> 203;
            case 193 -> 168;
            case 194 -> 167;
            case 195 -> 120;
            case 196 -> 223;
            case 197 -> 85;
            case 198 -> 111;
            case 199 -> 238;
            case 200 -> 58;
            case 201 -> 184;
            case 202 -> 27;
            case 203 -> 164;
            case 204 -> 79;
            case 205 -> 206;
            case 206 -> 252;
            case 207 -> 243;
            case 208 -> 37;
            case 209 -> 142;
            case 210 -> 49;
            case 211 -> 122;
            case 212 -> 4;
            case 213 -> 32;
            case 214 -> 200;
            case 215 -> 35;
            case 216 -> 24;
            case 217 -> 80;
            case 218 -> 155;
            case 219 -> 228;
            case 220 -> 254;
            case 221 -> 46;
            case 222 -> 196;
            case 223 -> 126;
            case 224 -> 217;
            case 225 -> 71;
            case 226 -> 154;
            case 227 -> 87;
            case 228 -> 229;
            case 229 -> 112;
            case 230 -> 207;
            case 231 -> 145;
            case 232 -> 255;
            case 233 -> 179;
            case 234 -> 170;
            case 235 -> 106;
            case 236 -> 44;
            case 237 -> 101;
            case 238 -> 102;
            case 239 -> 159;
            case 240 -> 249;
            case 241 -> 93;
            case 242 -> 146;
            case 243 -> 157;
            case 244 -> 235;
            case 245 -> 212;
            case 246 -> 108;
            case 247 -> 227;
            case 248 -> 151;
            case 249 -> 110;
            case 250 -> 143;
            case 251 -> 98;
            case 252 -> 66;
            case 253 -> 61;
            case 254 -> 72;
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

         n[var3] = new String(var4).intern();
      }

      return n[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16069;
      if (ab[var3] == null) {
         ab[var3] = (int)(J[var3] ^ var1);
      }

      return ab[var3];
   }

   private static record Inner_u(long t, int g, boolean G, boolean l) {
      public long frame() {
         return this.t;
      }

      public int slot() {
         return this.g;
      }

      public boolean body() {
         return this.G;
      }

      public boolean items() {
         return this.l;
      }
   }
}
