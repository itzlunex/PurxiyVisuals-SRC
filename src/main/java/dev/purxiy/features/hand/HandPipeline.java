package dev.purxiy.features.hand;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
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
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_YA;
import dev.purxiy.gfx.GfxPurxiyHUD;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1268;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

public final class HandPipeline {
   static final int s;
   private static final float i = 0.3F;
   private static final int k;
   private static final float R = 3.5F;
   private static final float N = 14.0F;
   private static final int Y;
   private static final float[] J;
   private static final HandISO885912 d;
   private static boolean tZ;
   private static boolean a;
   private static boolean U;
   private static long D;
   private static boolean L;
   private static boolean f;
   @Nullable
   private static class_1268 V;
   private static boolean l;
   private static boolean r;
   private static boolean O;
   private static int E;
   private static final Matrix4f e;
   private static final Matrix4f t;
   private static final Matrix4f W;
   private static int A;
   private static float tl;
   @Nullable
   private static GpuTexture u;
   @Nullable
   private static GpuTexture S;
   @Nullable
   private static GpuTextureView v;
   @Nullable
   private static GpuTextureView K;
   private static int j;
   private static int b;
   @Nullable
   private static GpuTexture H;
   @Nullable
   private static GpuTextureView B;
   private static int F;
   private static int Q;
   @Nullable
   private static GpuBuffer G;
   @Nullable
   private static GpuBuffer tp;
   @Nullable
   private static ByteBuffer o;
   private static final class_9799 z;
   @Nullable
   private static String P;
   private static final dev.purxiy.loader.fabric.bridge.MixinListener_Z[] t7;
   private static final long[] n;
   private static final Matrix4f[] w;
   private static final float[] p;
   private static final SwingStyle.j Z;
   private static final Matrix4f I;
   private static final Matrix4f g;
   private static final class_4587 X;
   private static final float[] y;
   private static final float[] T;
   private static final Vector4f q;
   private static boolean C;
   @Nullable
   private static GpuQuery m;
   private static double c;
   private static double M;
   private static int h;
   private static int x;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private HandPipeline() {
   }

   public static void hudProjection(int var0, int var1, float var2) {
      tl = var2;
      W.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / (float)var1, 0.05F, 100.0F);
   }

   public static float fov() {
      return tl;
   }

   static Matrix4f projection() {
      return W;
   }

   static Matrix4f modelView() {
      return t;
   }

   static boolean masked() {
      return D == dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
   }

   static HandISO885912 geometry() {
      return d;
   }

   public static void beginHands(int var0, boolean var1) {
      long var2 = 72990988514340L;
      long var4 = var2 ^ 27221539471462L;
      d.reset();
      tZ = true;
      l = false;
      A = var0;
      t.set(RenderSystem.getModelViewMatrix());
      f = var1;
      V = null;
      O = false;
      HandMovementModule var6 = dev.purxiy.features.hand.HandSmooth.y;
      a = dev.purxiy.core.iris.IrisCompat.inUse();
      L = a && dev.purxiy.features.hand.HandPurxiyHandMaskVertices.takeWanted();
      long var7 = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
      D = L ? var7 : -1L;
      if (var6.enabled() && var6.N.enabled()) {
         class_1268 var9 = dev.purxiy.features.hand.HandSmooth.lastSwung();
         if (dev.purxiy.features.hand.HandSmooth.swingingWithin(var9, k(var4, var9))) {
            V = var9;
         } else {
            for (class_1268 var13 : class_1268.values()) {
               if (n[var13.ordinal()] >= var7 - 1L) {
                  V = var13;
                  O = true;
                  break;
               }
            }
         }
      }

      U = V != null || f || L;
   }

   public static class_11659 collector(class_1268 var0, class_11659 var1) {
      if (U && (var0 == V || f || L)) {
         d.hand(var0);
         return new HandHelper_J(var1, var1, d);
      } else {
         d.hand(null);
         return var1;
      }
   }

   public static void endHand() {
      d.hand(null);
   }

   public static void sweeps(boolean var0) {
      d.sweeps(var0);
   }

   static void swingFrom(class_4587 var0, class_1268 var1, int var2, boolean var3) {
      if (var1 == V) {
         e.set(var0.method_23760().method_23761());
         l = true;
         r = var3;
         E = var2;
      }
   }

   public static void sweep(class_1268 var0, dev.purxiy.loader.fabric.bridge.MixinListener_Z var1) {
      t7[var0.ordinal()] = var1;
      n[var0.ordinal()] = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
   }

   @Nullable
   private static dev.purxiy.loader.fabric.bridge.MixinListener_Z J(long var0, class_1268 var2) {
      boolean var3 = false;
      return O && n[var2.ordinal()] == dev.purxiy.gfx.GfxPurxiyHUD.get().frame() ? t7[var2.ordinal()] : null;
   }

   private static float k(long var0, class_1268 var2) {
      float var3 = dev.purxiy.features.hand.HandSmooth.y.u.floatValue();
      return var3 * (O ? 0.3F : dev.purxiy.features.hand.HandSmooth.swingSeconds(var2));
   }

   public static void composite() {
      long var0 = 107869214882938L;
      long var2 = var0 ^ 131119563507886L;
      long var4 = var0 ^ 36317241588585L;
      long var6 = var0 ^ 64509570926132L;
      boolean var8 = tZ;
      tZ = false;
      class_1268 var9 = V;
      if (var8 && var9 != null && l && d.has(var9)) {
         long var10 = System.nanoTime();

         try {
            int var12 = G(var4, var9);
            if (var12 > 0) {
               r(var9, var6, var12);
               if (C) {
                  M = M + (double)(System.nanoTime() - var10) / 1000000.0;
                  x += var12;
               }
            }
         } catch (Throwable var13) {
            dev.purxiy.features.hand.HandSmooth.metric("draw_failures");
            r(var13, var2);
         }
      }
   }
   private static int G(long var0, class_1268 var2) {
      float[] var48 = null;
      int var60 = 0;
      float[] var53 = null;
      int var67 = 0;
      float var54 = 0.0F;
      float var56 = 0.0F;
      long var3 = var0 ^ 28295474541393L;
      int var5 = (int)((var0 ^ 119951098468708L) >>> 48);
      long var6 = (var0 ^ 119951098468708L) << 16 >>> 16;
      long var8 = var0 ^ 95475558216977L;
      long var10 = var0 ^ 132837806057548L;
      long var12 = var0 ^ 137258364461716L;
      long var14 = var0 ^ 136098482878277L;
      double var17 = dev.purxiy.features.hand.HandSmooth.clock();
      float var19 = k(var3, var2);
      byte var16 = 0;
      int var10000 = ((d.bounds(var2, y)) ? 1 : 0);
      if (var16 == 0) {
         if (var10000 != 0) {
            Matrix4f var20 = new Matrix4f(e).invert();
            dev.purxiy.loader.fabric.bridge.MixinListener_Z var21 = J(var8, var2);
            dev.purxiy.features.hand.HandSmooth.swingAt(var2, r, var17, Z);
            Matrix4f var22 = Y(new Matrix4f(), (char)var5, var6);
            if (var16 == 0) {
               label172: {
                  dev.purxiy.loader.fabric.bridge.MixinListener_Z var44 = var21;
                  if (var0 >= 1L) {
                     if (var21 == null) {
                        break label172;
                     }

                     var44 = var21;
                  }

                  var44.at(0.0F, I);
                  var22.mul(I);
               }

               var22.invert().mul(var20);
            }

            Matrix4f var23 = new Matrix4f(W).mul(t);
            var10000 = (short)3945;
            class_276 var24 = class_310.method_1551().method_1522();
            long var10001 = 4708613692392946518L ^ var0;
            float[] var25 = new float[16];
            var10000 = (short)3945;
            var10001 = 4708613692392946518L ^ var0;
            float[] var26 = new float[16];
            var10000 = (short)26470;
            var10001 = 2930641760129766227L ^ var0;
            float[] var27 = new float[8];
            r(var23, new Matrix4f(), var12, var24.field_1482, var24.field_1481, var25);
            F(var25, var10, true);
            Matrix4f var28 = new Matrix4f();
            J[0] = 0.0F;
            int var29 = 1;

            label165:
            while (true) {
               short var59 = 29979;
               long var10002 = 1271580303219900734L ^ var0;
               float var30;
               int var31;
               if (var29 <= 96) {
                  E(var2, var21, var17, var14, var19 * (float)var29 / 96.0F, var22, var28);
                  if (var0 >= 0L) {
                     r(var23, var28, var12, var24.field_1482, var24.field_1481, var26);
                     var48 = var26;
                     var60 = 0;
                     if (var16 != 0) {
                        break;
                     }

                     F(var26, var10, false);
                     var30 = 0.0F;
                     var31 = 0;
                  } else {
                     var30 = 0.0F;
                     var31 = 0;
                  }
               } else {
                  var48 = J;
                  if (var0 > 1L) {
                     short var63 = 2085;
                     var10002 = 8717323767147019282L ^ var0;
                     var60 = 96;
                     break;
                  }

                  var60 = 0;
                  if (var16 != 0) {
                     break;
                  }

                  F(J, var10, false);
                  var30 = 0.0F;
                  var31 = 0;
               }

               label163:
               while (true) {
                  label193: {
                     short var61 = 26470;
                     var10002 = 2930641760129766227L ^ var0;
                     float[] var49;
                     if (var31 < 8) {
                        var49 = var27;
                     } else {
                        var49 = J;
                        if (var0 >= 1L) {
                           J[var29] = var30;
                           float[] var42 = var25;
                           var25 = var26;
                           var26 = var42;
                           var29++;
                           if (var16 == 0) {
                              break;
                           }
                           break label193;
                        }
                     }

                     while (var0 >= 0L) {
                        var49[var31] += (float)Math.hypot((double)(var26[var31 * 2] - var25[var31 * 2]), (double)(var26[var31 * 2 + 1] - var25[var31 * 2 + 1]));
                        var30 = Math.max(var30, var27[var31]);
                        if (var16 != 0) {
                           float[] var40 = var25;
                           var25 = var26;
                           var26 = var40;
                           var29++;
                           if (var16 == 0) {
                              continue label165;
                           }
                           break label193;
                        }

                        var31++;
                        if (var16 == 0) {
                           continue label163;
                        }

                        var49 = J;
                        if (var0 >= 1L) {
                           J[var29] = var30;
                           float[] var39 = var25;
                           var25 = var26;
                           var26 = var39;
                           var29++;
                           if (var16 == 0) {
                              continue label165;
                           }
                           break label193;
                        }
                     }

                     float[] var41 = var49;
                     var25 = var26;
                     var26 = var41;
                     var29++;
                     if (var16 == 0) {
                        break;
                     }
                  }

                  var48 = J;
                  if (var0 > 1L) {
                     short var62 = 2085;
                     var10002 = 8717323767147019282L ^ var0;
                     var60 = 96;
                     break label165;
                  }

                  var60 = 0;
                  if (var16 != 0) {
                     break label165;
                  }

                  F(J, var10, false);
                  var30 = 0.0F;
                  var31 = 0;
               }
            }

            float var37 = var48[var60];
            float var50 = var37;
            if (var0 > 1L) {
               float var64 = 2.0F;
               if (var16 == 0) {
                  float var75;
                  var10000 = (var75 = var37 - 2.0F) == 0.0F ? 0 : (var75 < 0.0F ? -1 : 1);
                  if (var0 < 0L) {
                     return var10000;
                  }

                  if (var10000 < 0) {
                     return 0;
                  }

                  var50 = var37;
                  var64 = 3.5F;
               }

               var50 /= var64;
            }

            long var52 = (long)((int)Math.ceil((double)var50));
            short var65 = 18297;
            long var72 = 8030399585049408351L ^ var0;
            short var73 = 23701;
            long var10003 = 4989804891782473901L ^ var0;
            int var38 = Math.clamp(var52, 6, 160);
            int var43 = 1;
            int var32 = 0;

            label93:
            while (var32 < var38) {
               float var33 = var37 * ((float)var32 + 1.0F) / (float)var38;

               label90: {
                  while (true) {
                     short var66 = 2085;
                     var72 = 8717323767147019282L ^ var0;
                     label87:
                     if (var43 < 96) {
                        var53 = J;
                        var67 = var43;
                        if (var16 != 0) {
                           break;
                        }

                        var54 = J[var43];
                        if (var16 != 0) {
                           break label90;
                        }

                        float var76;
                        var10000 = (var76 = var54 - var33) == 0.0F ? 0 : (var76 < 0.0F ? -1 : 1);
                        if (var0 > 1L) {
                           if (var10000 >= 0) {
                              break label87;
                           }

                           var43++;
                           var10000 = var16;
                        }

                        if (var10000 == 0) {
                           continue;
                        }
                     }

                     if (var0 <= 0L) {
                        continue label93;
                     }

                     var53 = J;
                     var67 = var43;
                     break;
                  }

                  var54 = var53[var67] - J[var43 - 1];
               }

               float var34 = var54;
               var56 = var34;
               label73:
               if (var16 == 0) {
                  float var68 = 1.0E-4F;
                  if (var0 >= 0L) {
                     if (!(var34 > 1.0E-4F)) {
                        var56 = 1.0F;
                        break label73;
                     }

                     var56 = var33 - J[var43 - 1];
                     var68 = var34;
                  }

                  var56 /= var68;
               }

               float var35 = var56;
               float var36 = var19 * ((float)(var43 - 1) + var35) / 96.0F;
               E(var2, var21, var17, var14, var36, var22, w[var32]);
               p[var32 * 2] = ((float)var32 + 1.0F) / (float)var38;
               p[var32 * 2 + 1] = 1.0F;
               var32++;
               if (var16 != 0) {
                  break;
               }
            }

            return var38;
         }

         var10000 = 0;
      }

      return var10000;
   }

   private static void E(class_1268 var0, @Nullable dev.purxiy.loader.fabric.bridge.MixinListener_Z var1, double var2, long var4, float var6, Matrix4f var7, Matrix4f var8) {
      int var9 = (int)((var4 ^ 25149971934753L) >>> 48);
      long var10 = (var4 ^ 25149971934753L) << 16 >>> 16;
      dev.purxiy.features.hand.HandSmooth.swingAt(var0, r, var2 - (double)var6, Z);
      boolean var12 = false;
      Matrix4f var10000 = var8.set(e);
      Matrix4f var10001 = new Matrix4f();
      if (!var12) {
         var10000 = var10000.mul(Y(var10001, (char)var9, var10));
         if (var4 > 1L) {
            if (var1 != null) {
               var1.at(var6, g);
               var8.mul(g);
            }

            var10000 = var8;
         }

         var10001 = var7;
      }

      var10000.mul(var10001);
   }

   private static Matrix4f Y(Matrix4f var0, char var1, long var2) {
      boolean var6 = false;
      X.method_22903();
      if (true) {
         X.method_23760().method_23761().identity();
         if (r) {
            Z.applyArm(X, E);
         } else {
            Z.applyItem(X, E);
         }
      }

      var0.set(X.method_23760().method_23761());
      X.method_22909();
      return var0;
   }
   private static void r(Matrix4f var0, Matrix4f var1, long var2, int var4, int var5, float[] var6) {
      int var8 = 0;
      boolean var7 = false;

      label48:
      while (true) {
         short var10001 = 29991;
         long var10002 = 8597429145334457239L ^ var2;
         if (var8 < 8) {
            q.set((var8 & 1) == 0 ? y[0] : y[3], (var8 & 2) == 0 ? y[1] : y[4], (var8 & 4) == 0 ? y[2] : y[5], 1.0F);
            var1.transform(q);
            var0.transform(q);
         } else if (var2 >= 0L) {
            return;
         }

         do {
            float var10000 = q.w;
            if (!var7) {
               var10000 = var2 > 1L ? (q.w > 1.0E-4F ? 1.0F / q.w : Float.NaN) : q.w / 1.0E-4F;
            }

            float var9 = var10000;
            var6[var8 * 2] = (q.x * var9 * 0.5F + 0.5F) * (float)var4;
            var6[var8 * 2 + 1] = (q.y * var9 * 0.5F + 0.5F) * (float)var5;
            var8++;
            if (!var7) {
               continue label48;
            }
         } while (var2 < 0L);

         return;
      }
   }

   private static void F(float[] var0, long var1, boolean var3) {
      boolean var4 = false;
      if (var3) {
         T[0] = T[1] = Float.POSITIVE_INFINITY;
         T[2] = T[3] = Float.NEGATIVE_INFINITY;
      }

      int var5 = 0;

      while (true) {
         short var10001 = 26470;
         long var10002 = 2930651451955608351L ^ var1;
         if (var5 >= 8) {
            break;
         }

         label52: {
            float var6;
            float var7;
            float var8;
            label53: {
               var6 = var0[var5 * 2];
               boolean var10000 = false;
               var7 = var0[var5 * 2 + 1];
               if (var1 > 1L) {
                  if (false) {
                     return;
                  }

                  var8 = var6;
                  if (var1 <= 1L) {
                     break label53;
                  }

                  var10000 = Float.isNaN(var6);
               }

               if (var10000) {
                  break label52;
               }

               var8 = var7;
            }

            boolean var9 = Float.isNaN(var8);
            if (var1 > 0L) {
               if (var9) {
                  break label52;
               }

               T[0] = Math.min(T[0], var6);
               var9 = false;
               T[1] = Math.min(T[1], var7);
               T[2] = Math.max(T[2], var6);
               T[3] = Math.max(T[3], var7);
               var5++;
            }

            if (!var9) {
               continue;
            }
            break;
         }

         T[0] = T[1] = -1000000.0F;
         T[2] = T[3] = 1000000.0F;
         return;
      }
   }
   private static void r(class_1268 var0, long var1, int var3) {
      CommandEncoder var73 = null;
      Throwable var79 = null;
      RenderPass var82 = null;
      RenderPass var83 = null;
      long var4 = var1 ^ 133741611483852L;
      long var6 = var1 ^ 96612633868339L;
      long var8 = var1 ^ 69160035853698L;
      long var10 = var1 ^ 7377726737549L;
      long var12 = var1 ^ 70486291548663L;
      long var14 = var1 ^ 10062928851768L;
      long var16 = var1 ^ 102936026240182L;
      long var18 = var1 ^ 77511182549479L;
      long var20 = var1 ^ 108200080464011L;
      long var22 = var1 ^ 15189350338448L;
      long var24 = var1 ^ 55046938699155L;
      class_310 var27 = class_310.method_1551();
      class_276 var28 = var27.method_1522();
      GpuTextureView var29 = var28.method_71639();
      boolean var26 = false;
      GpuTextureView var30 = var28.method_71640();
      GpuTextureView var10000 = var29;
      if (!var26) {
         if (var29 == null) {
            return;
         }

         var10000 = var30;
      }

      if (var10000 != null && J(var8)) {
         GpuDevice var31 = RenderSystem.getDevice();
         CommandEncoder var32 = var31.createCommandEncoder();
         U(var20, var31, var28.field_1482, var28.field_1481);
         I(var31, var14);
         class_287 var33 = new class_287(z, class_5596.field_27382, class_290.field_1577);
         List var34 = d.runs();
         float[] var35 = d.data();
         int[] var36 = d.colors();
         int var37 = 0;
         Iterator var38 = var34.iterator();

         while (true) {
            if (var38.hasNext()) {
               HandISO885912.Inner_e var39 = (HandISO885912.Inner_e)var38.next();
               if (var26) {
                  break;
               }

               HandISO885912.Inner_e var71 = var39;
               if (!var26) {
                  if (var39.hand() != var0 && !var26) {
                     continue;
                  }

                  var71 = var39;
               }

               int var40 = var71.first();

               label276: {
                  while (var40 < var39.first() + var39.count()) {
                     short var10001 = 26470;
                     long var10002 = 2930612502975884814L ^ var1;
                     int var41 = var40 * 8;
                     if (var26) {
                        break label276;
                     }

                     class_4588 var72 = var33.method_22912(var35[var41], var35[var41 + 1], var35[var41 + 2])
                        .method_22913(var35[var41 + 3], var35[var41 + 4])
                        .method_39415(var36[var40]);
                     float var86 = var35[var41 + 5];
                     short var10004 = 17423;
                     long var10005 = 4196163536638152043L ^ var1;
                     float var101 = var35[var41 + 6];
                     short var128 = 23210;
                     long var10006 = 6051724687656784841L ^ var1;
                     var72.method_22914(var86, var101, var35[var41 + 7]);
                     var40++;
                     if (var26) {
                        break;
                     }
                  }

                  var37 += var39.count();
               }

               if (!var26) {
                  continue;
               }
            }

            if (var37 == 0) {
               return;
            }
            break;
         }

         class_9801 var57 = var33.method_60800();

         label295: {
            try {
               int var59 = class_290.field_1577.getVertexSize();
               C(var31, (long)var37 * (long)var59, var16);
               var73 = var32;
               if (var26) {
                  break label295;
               }

               var32.writeToBuffer(G.slice(0L, (long)var37 * (long)var59), var57.method_60818());
            } catch (Throwable var56) {
               if (!var26 && var57 != null) {
                  try {
                     var57.close();
                  } catch (Throwable var51) {
                     var56.addSuppressed(var51);
                  }
               }

               throw var56;
            }

            if (var57 != null) {
               var57.close();
            }

            var73 = var32;
         }

         e(var73, var22, var3);
         class_5590 var58 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         int var60 = 0;

         for (HandISO885912.Inner_e var63 : (List<HandISO885912.Inner_e>)var34) {
            if (var63.hand() == var0) {
               var60 = Math.max(var60, var63.count() / 4);
            }

            if (var26) {
               break;
            }
         }

         int var102 = 18297;
         long var10003 = 8030391252641353218L ^ var1;
         GpuBuffer var62 = var58.method_68274(var60 * 6);
         GpuTextureView var64 = var27.field_1773.method_22974().method_71650();
         class_12137 var42 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         GpuQuery var43 = C ? v(var18, var32, var3) : null;
         RenderPass var44 = var32.createRenderPass(() -> {
            int var10000x = 1325117700 - 21248;
            int var10001x = -1325117700 - -28155;
            int var10002x = (int)var10;
            return "Purxiy hand trail";
         }, v, OptionalInt.of(0), K, OptionalDouble.of(1.0));

         label297: {
            try {
               var44.setPipeline(dev.purxiy.features.hand.HandPipeline2.d);
               int var87 = -1942850610 - -((char)-8504);
               var102 = -1942850610 - -((char)-12130);
               int var116 = (int)var1;
               var44.setUniform("PurxiyHandTrail", tp);
               var87 = -1942850610 - -((char)-8508);
               var102 = -1942850610 - -((char)-1384);
               int var117 = (int)var1;
               var44.bindTexture("Sampler2", var64, var42);
               var44.setVertexBuffer(0, G);
               var44.setIndexBuffer(var62, var58.method_31924());
               int var45 = 0;

               for (HandISO885912.Inner_e var47 : (List<HandISO885912.Inner_e>)var34) {
                  if (var26) {
                     break label297;
                  }

                  HandISO885912.Inner_e var74 = var47;
                  if (!var26) {
                     if (var47.hand() != var0 && !var26) {
                        continue;
                     }

                     var74 = var47;
                  }

                  int var75 = ((var74.sweeps()) ? 1 : 0);
                  if (!var26) {
                     if (var75 != 0) {
                        var87 = -1942850610 - -((char)-8510);
                        var102 = -1942719540 + -((char)-2357);
                        int var118 = (int)var1;
                        var44.bindTexture("Sampler0", var47.texture().comp_5226(), var47.texture().comp_5227());
                        int var76 = -1942850610 - -((char)-8500);
                        int var126 = var47.count() / 4;
                        short var129 = 18297;
                        long var131 = 8030391252641353218L ^ var1;
                        var44.drawIndexed(var45, 0, var126 * 6, var3);
                        var87 = -1942850610 - -((char)-18111);
                        var102 = (int)var1;
                        dev.purxiy.features.hand.HandSmooth.metric("drawn");
                     }

                     var75 = var45 + var47.count();
                  }

                  var45 = var75;
                  if (var26) {
                     break;
                  }
               }
            } catch (Throwable var55) {
               if (!var26 && var44 != null) {
                  try {
                     var44.close();
                  } catch (Throwable var50) {
                     var55.addSuppressed(var50);
                  }
               }

               throw var55;
            }

            RenderPass var77 = var44;
            if (!var26) {
               if (var44 == null) {
                  break label297;
               }

               var77 = var44;
            }

            var77.close();
         }

         label299: {
            label300: {
               label215: {
                  byte var78 = ((a) ? (byte)1 : (byte)0);
                  if (!var26) {
                     if (!a) {
                        break label299;
                     }

                     d(var4, var31, var28.field_1482, var28.field_1481);
                     var44 = var32.createRenderPass(() -> {
                        int var10000x = -764531310 + -21034;
                        int var10001x = -764531310 + -17712;
                        int var10002x = (int)var12;
                        return "Purxiy hand trail mask";
                     }, B, OptionalInt.of(0));

                     try {
                        var44.setPipeline(dev.purxiy.features.hand.HandPipeline2.C);
                        int var92 = -1942850610 - -((char)-8506);
                        var102 = 1942850610 - (char)-21528;
                        int var119 = (int)var1;
                        var44.setUniform("PurxiyHandTrail", tp);
                        var92 = -1942850610 - -((char)-8507);
                        var102 = 1942850610 - (char)-10745;
                        int var120 = (int)var1;
                        var44.bindTexture("Sampler2", var64, var42);
                        var44.setVertexBuffer(0, G);
                        var44.setIndexBuffer(var62, var58.method_31924());
                        var78 = 0;
                     } catch (Throwable var54) {
                        var79 = var54;
                        boolean var91 = false;
                        break label215;
                     }
                  }

                  try {
                     int var67 = var78;
                     Iterator var69 = var34.iterator();

                     while (true) {
                        if (!var69.hasNext()) {
                           break label300;
                        }

                        HandISO885912.Inner_e var70 = (HandISO885912.Inner_e)var69.next();
                        if (var26) {
                           break label299;
                        }

                        if (!var26) {
                           if (var70.hand() != var0 && !var26) {
                              continue;
                           }

                           int var95 = -1942850610 - -((char)-8505);
                           var102 = 1942850610 - (char)-21044;
                           int var121 = (int)var1;
                           var44.bindTexture("Sampler0", var70.texture().comp_5226(), var70.texture().comp_5227());
                           int var80 = -1942850610 - -((char)-8503);
                           int var127 = var70.count() / 4;
                           short var130 = 18297;
                           long var132 = 8030391252641353218L ^ var1;
                           var44.drawIndexed(var67, 0, var127 * 6, 1);
                           var95 = 1942850610 - (char)-1696;
                           var102 = (int)var1;
                           dev.purxiy.features.hand.HandSmooth.metric("drawn");
                           var67 += var70.count();
                        }

                        if (var26) {
                           break label300;
                        }
                     }
                  } catch (Throwable var53) {
                     var79 = var53;
                     boolean var94 = false;
                  }
               }

               Throwable var66 = var79;
               if (!var26 && var44 != null) {
                  try {
                     var44.close();
                  } catch (Throwable var49) {
                     var66.addSuppressed(var49);
                  }
               }

               if (var66 instanceof RuntimeException) throw (RuntimeException) var66;
               if (var66 instanceof Error) throw (Error) var66;
               throw new RuntimeException(var66);
            }

            RenderPass var81 = var44;
            if (!var26) {
               if (var44 == null) {
                  break label299;
               }

               var81 = var44;
            }

            var81.close();
         }

         class_12137 var65 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         RenderPass var68 = a ? var32.createRenderPass(() -> {
            int var10000x = 285863670 - 30688;
            int var10001x = 285863670 - 29630;
            int var10002x = (int)var24;
            return "Purxiy hand trail composite";
         }, var29, OptionalInt.empty()) : var32.createRenderPass(() -> {
            int var10000x = -309587340 + -26563;
            int var10001x = 309587340 + (char)-29812;
            int var10002x = (int)var6;
            return "Purxiy hand trail composite";
         }, var29, OptionalInt.empty(), var30, OptionalDouble.empty());

         label183: {
            label303: {
               label181: {
                  try {
                     var68.setPipeline(a ? dev.purxiy.features.hand.HandPipeline2.a : dev.purxiy.features.hand.HandPipeline2.b);
                     var82 = var68;
                     if (var26) {
                        break label181;
                     }

                     int var97 = -1942850610 - -((char)-8506);
                     var102 = 1942850610 - (char)-21528;
                     int var122 = (int)var1;
                     var68.setUniform("PurxiyHandTrail", tp);
                     var97 = -1942850610 - -((char)-8520);
                     var102 = -1942850610 - -((char)-6785);
                     int var123 = (int)var1;
                     var68.bindTexture("TrailSampler", v, var42);
                     if (a) {
                        var97 = -1942850610 - -((char)-8499);
                        var102 = -1942850610 - -((char)-15724);
                        int var124 = (int)var1;
                        var68.bindTexture("MaskSampler", B, var65);
                     }

                     var83 = var68;
                     if (var26) {
                        break label303;
                     }

                     int var114 = 18297;
                     var10003 = 8030391252641353218L ^ var1;
                     var68.draw(0, 6);
                     int var84 = -1942850610 - -((char)-8503);
                     var97 = 1942850610 - (char)-1696;
                     var114 = (int)var1;
                     dev.purxiy.features.hand.HandSmooth.metric("drawn");
                  } catch (Throwable var52) {
                     if (!var26 && var68 != null) {
                        try {
                           var68.close();
                        } catch (Throwable var48) {
                           var52.addSuppressed(var48);
                        }
                     }

                     throw var52;
                  }

                  var82 = var68;
               }

               if (var82 == null) {
                  break label183;
               }

               var83 = var68;
            }

            var83.close();
         }

         GpuQuery var85 = var43;
         if (!var26) {
            if (var43 == null) {
               return;
            }

            var32.timerQueryEnd(var43);
            var85 = var43;
         }

         m = var85;
      }
   }
   private static void e(CommandEncoder var0, long var1, int var3) {
      short var10000 = 14898;
      HandMovementModule var5 = dev.purxiy.features.hand.HandSmooth.y;
      boolean var4 = false;
      long var10001 = 8441328954162691266L ^ var1;
      float[] var6 = new float[9];
      float var7 = var5.K.enabled() ? MixinListener_YA.handLight(var6) : 0.0F;
      Std140Builder var10 = Std140Builder.intoBuffer(o.clear())
         .putMat4f(W)
         .putMat4f(t)
         .putVec4(var6[0], var6[1], var6[2], var7)
         .putVec4(var6[3], var6[4], var6[5], var5.D.floatValue());
      int var10002 = 18297;
      long var10003 = 8030379503920562578L ^ var1;
      float var12 = var6[6];
      short var23 = 29399;
      long var10004 = 7116613969194808381L ^ var1;
      float var17 = var6[7];
      short var27 = 26470;
      long var10005 = 2930626592476946846L ^ var1;
      Std140Builder var11 = var10.putVec4(var12, var17, var6[8], (float)(dev.purxiy.features.hand.HandSmooth.clock() % 3600.0))
         .putVec4((float)j, (float)b, (float)var3, 0.0F);
      var10002 = (short)31636;
      var10003 = 6757404121577880954L ^ var1;
      float var13 = (float)(A & 65535);
      short var25 = 1444;
      var10004 = 5084008061059433298L ^ var1;
      var10002 = A >>> 16;
      short var26 = 2842;
      var10004 = 5940340653849218529L ^ var1;
      Std140Builder var8 = var11.putVec4(var13, (float)(var10002 & 65535), 0.0F, 0.0F)
         .putVec4(K(T[0] - 14.0F, j), K(T[1] - 14.0F, b), K(T[2] + 14.0F, j), K(T[3] + 14.0F, b));
      int var9 = 0;

      while (true) {
         short var14 = 25536;
         long var20 = 8108537259916944685L ^ var1;
         if (var9 < 160) {
            if (var1 >= 1L) {
               if (var4) {
                  if (var1 > 1L) {
                     if (var4) {
                        return;
                     }

                     var9++;
                  }
                  break;
               }

               var8.putMat4f(w[var9]);
               var9++;
               if (!var4) {
                  continue;
               }
            } else {
               var9++;
               if (!var4) {
                  continue;
               }
            }
         }

         if (var1 > 0L) {
            var9 = 0;
            short var15 = 23701;
            long var21 = 4989794186566851168L ^ var1;
            if (var9 < 160) {
               var8.putVec4(p[var9 * 2], p[var9 * 2 + 1], 0.0F, 0.0F);
            } else if (var1 >= 0L) {
               var0.writeToBuffer(tp.slice(), var8.get());
               return;
            }

            if (var1 > 1L) {
               if (var4) {
                  return;
               }

               var9++;
            }
         } else if (var1 > 1L) {
            if (var4) {
               return;
            }

            var9++;
         }
         break;
      }

      while (true) {
         while (!var4) {
            short var16 = 23701;
            long var22 = 4989794186566851168L ^ var1;
            if (var9 < 160) {
               var8.putVec4(p[var9 * 2], p[var9 * 2 + 1], 0.0F, 0.0F);
            } else if (var1 >= 0L) {
               var0.writeToBuffer(tp.slice(), var8.get());
               return;
            }

            if (var1 > 1L) {
               if (var4) {
                  return;
               }

               var9++;
            }
         }

         if (var1 >= 0L) {
            var0.writeToBuffer(tp.slice(), var8.get());
            break;
         }

         if (var1 > 1L) {
            if (var4) {
               break;
            }

            var9++;
         }
      }
   }

   private static float K(float var0, int var1) {
      return Math.clamp(var0 / (float)var1 * 2.0F - 1.0F, -1.0F, 1.0F);
   }

   private static boolean J(long var0) {
      GpuDevice var3 = RenderSystem.getDevice();
      boolean var2 = false;
      CompiledRenderPipeline var10000 = var3.precompilePipeline(dev.purxiy.features.hand.HandPipeline2.d);
      if (!var2) {
         if (!var10000.isValid()) {
            return false;
         }

         var10000 = var3.precompilePipeline(dev.purxiy.features.hand.HandPipeline2.b);
      }

      boolean var4 = var10000.isValid();
      boolean var10001 = var2;
      if (var0 > 0L) {
         if (!var2) {
            if (!var4) {
               return false;
            }

            var4 = a;
         }

         var10001 = var2;
      }

      if (var10001) {
         return var4;
      } else if (!var4) {
         return true;
      } else {
         GpuDevice var5 = var3;
         RenderPipeline var6 = dev.purxiy.features.hand.HandPipeline2.C;
         if (!var2) {
            if (!var3.precompilePipeline(dev.purxiy.features.hand.HandPipeline2.C).isValid()) {
               return false;
            }

            var5 = var3;
            var6 = dev.purxiy.features.hand.HandPipeline2.a;
         }

         boolean var7 = var5.precompilePipeline(var6).isValid();
         return var2 ? var7 : var7;
      }
   }

   private static void U(long var0, GpuDevice var2, int var3, int var4) {
      long var5;
      long var9;
      int var10000;
      label34: {
         long var7;
         var5 = var0 ^ 45528980827573L;
         var7 = var0 ^ 106764000572444L;
         var9 = var0 ^ 71695534168232L;
         boolean var11 = false;
         label33:
         if (u != null) {
            var10000 = j;
            int var10001 = 0;
            if (var0 > 0L) {
               if (false) {
                  break label34;
               }

               var10001 = var3;
            }

            if (var0 >= 1L) {
               if (j != var10001) {
                  break label33;
               }

               var10000 = b;
               var10001 = 0;
            }

            if (var0 > 0L) {
               if (var10001 != 0) {
                  break label34;
               }

               var10001 = var4;
            }

            if (var10000 == var10001) {
               return;
            }
         }

         W(var7);
         short var15 = 17037;
         long var16 = 232332234625504121L ^ var0;
         var10000 = 12;
      }

      int var12 = var10000;
      int var13 = (var3 + 1) / 2;
      int var14 = (var4 + 1) / 2;
      u = var2.createTexture(() -> {
         int var10000x = 1305850410 - 2668;
         int var10001x = 1305850410 - 9928;
         return "Purxiy hand trail";
      }, var12, TextureFormat.RGBA8, var13, var14, 1, 1);
      S = var2.createTexture(() -> {
         int var10000x = 767021640 - 16296;
         int var10001x = -767021640 - -12812;
         return "Purxiy hand trail depth";
      }, var12, TextureFormat.DEPTH32, var13, var14, 1, 1);
      v = var2.createTextureView(u);
      K = var2.createTextureView(S);
      j = var3;
      b = var4;
   }

   private static void d(long var0, GpuDevice var2, int var3, int var4) {
      long var5;
      int var7;
      var5 = (var0 ^ 2100768231633L) >>> 32;
      var7 = (int)((var0 ^ 2100768231633L) << 32 >>> 32);
      boolean var8 = false;
      label25:
      if (H != null) {
         int var10000 = F;
         int var10001 = 0;
         if (var0 >= 0L) {
            if (true) {
               if (F != var3) {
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

      if (H != null) {
         B.close();
         H.close();
      }

      Supplier var9 = () -> {
         long var3x = var5 << 32 | (long)var7 << 32 >>> 32;
         return a(-1232713350 - -14089, -1232713350 - -25544, (int)var3x);
      };
      short var10002 = 18652;
      long var10003 = 718231600666444668L ^ var0;
      H = var2.createTexture(var9, 12, TextureFormat.RED8, var3, var4, 1, 1);
      B = var2.createTextureView(H);
      F = var3;
      Q = var4;
   }

   private static void W(long var0) {
      boolean var2 = false;
      if (var0 > 1L) {
         if (u == null) {
            return;
         }

         v.close();
         K.close();
         u.close();
         S.close();
         S = null;
         u = null;
         K = null;
         v = null;
      }
   }

   private static void I(GpuDevice var0, long var1) {
      int var0x = 0;
      int var1x = 0;
      long var10001 = var1 ^ 105763856980499L;
      int var3 = (int)((var1 ^ 105763856980499L) >>> 48);
      int var4 = (int)((var1 ^ 105763856980499L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      boolean var6 = false;
      if (tp == null) {
         Supplier var7 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            long var3x = (long)var0x << 48 | (long)var1x << 48 >>> 16 | (long)var5 << 32 >>> 32;
            return a(1751095200 + 25622, -1751095200 - -2580, (int)var3x);
         });
         short var10002 = 15622;
         long var10003 = 2860297749172733777L ^ var1;
         tp = var0.createBuffer(var7, 136, b(27649, 8981982753674245280L ^ var1));
         short var10000 = 18428;
         var10001 = 6229758110107745705L ^ var1;
         o = MemoryUtil.memAlloc(13024);
      }
   }

   private static void C(GpuDevice var0, long var1, long var3) {
      long var5;
      int var10000;
      label39: {
         var5 = var3 ^ 51097273522874L;
         boolean var7 = false;
         if (G != null) {
            long var11;
            var10000 = (var11 = G.size() - var1) == 0L ? 0 : (var11 < 0L ? -1 : 1);
            if (var3 < 0L) {
               break label39;
            }

            if (var10000 >= 0) {
               return;
            }
         }

         var10000 = 2715;
      }

      long var8 = b(var10000, 7164306415349446069L ^ var3);

      while (true) {
         if (var8 < var1) {
            boolean var10 = false;
            if (var3 >= 1L) {
               if (false) {
                  break;
               }

               var8 <<= 1;
               var10 = false;
            }

            if (!var10) {
               continue;
            }
         }

         if (var3 >= 1L) {
            if (G != null) {
               G.close();
            }

            Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = 664918110 + (char)-31699;
               int var10001x = 664918110 + 16674;
               int var10002x = (int)var5;
               return "Purxiy hand trail vertices";
            });
            short var10002 = 31201;
            long var10003 = 7915276157743227947L ^ var3;
            G = var0.createBuffer(var10001, 40, var8);
         }
         break;
      }
   }

   public static void setTiming(boolean var0) {
      C = var0;
      M = 0.0;
      c = 0.0;
      x = 0;
      h = 0;
   }

   @Nullable
   private static GpuQuery v(long var0, CommandEncoder var2, int var3) {
      boolean var4 = false;
      if (m != null) {
         OptionalLong var5 = m.getValue();
         if (var5.isEmpty()) {
            return null;
         }

         m.close();
         m = null;
         c = c + (double)var5.getAsLong() / 1000000.0;
         int var10000 = ++h;
         long var10002 = 1782078895696007533L ^ var0;
         if (var10000 == 120) {
            Logger var6 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var8 = 1991477580 + 839;
            Object[] var9 = new Object[5];
            var9[0] = String.format(Locale.ROOT, "%.3f", M / (double)h);
            var9[1] = String.format(Locale.ROOT, "%.3f", c / (double)h);
            var9[2] = x / h;
            var9[3] = j;
            var9[4] = b;
            var6.info("Purxiy hand trail: {} ms CPU, {} ms GPU per frame ({} moments on average, {}x{})", var9);
            M = 0.0;
            c = 0.0;
            x = 0;
            h = 0;
         }
      }

      return var2.timerQueryBegin();
   }

   private static void r(Throwable var0, long var1) {
      boolean var3 = false;
      String var4 = var0.toString();
      if (true) {
         if (var4.equals(P)) {
            return;
         }

         P = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy hand trail failed", var0);
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (v != null) {
            v.close();
         }
      } catch (Exception var277) {
         var2++;
      } finally {
         v = null;
      }

      try {
         if (K != null) {
            K.close();
         }
      } catch (Exception var275) {
         var2++;
      } finally {
         K = null;
      }

      try {
         if (B != null) {
            B.close();
         }
      } catch (Exception var273) {
         var2++;
      } finally {
         B = null;
      }

      try {
         if (m != null) {
            m.close();
         }
      } catch (Exception var271) {
         var2++;
      } finally {
         m = null;
      }

      try {
         if (G != null) {
            G.close();
         }
      } catch (Exception var269) {
         var2++;
      } finally {
         G = null;
      }

      try {
         if (tp != null) {
            tp.close();
         }
      } catch (Exception var267) {
         var2++;
      } finally {
         tp = null;
      }

      try {
         if (u != null) {
            u.close();
         }
      } catch (Exception var265) {
         var2++;
      } finally {
         u = null;
      }

      try {
         if (S != null) {
            S.close();
         }
      } catch (Exception var263) {
         var2++;
      } finally {
         S = null;
      }

      try {
         if (H != null) {
            H.close();
         }
      } catch (Exception var261) {
         var2++;
      } finally {
         H = null;
      }

      try {
         if (o != null) {
            MemoryUtil.memFree(o);
         }
      } catch (Exception var259) {
         var2++;
      } finally {
         o = null;
      }

      try {
         if (z != null) {
            z.close();
         }
      } catch (Exception var257) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }

   static void frameEnded() {
      Arrays.fill(t7, null);
      d.reset();
   }
   static {
      String[] var19 = new String[25];
      int var17 = 0;
      String var16 = "\u0004¹*¨\bSê&r6}@4\bç\u000f°Îäê\u001aÄ\bü¹Ó\u0018\u00880\u0097\u009f\bü\tÓ\u000e\u0088ò\u0097Å\u000fF\u008eø`\u0014*\u009b\u0010s3\u008b¢æ\u0014\u009f\u0005\u001búò\u0006#\u000fy\u0003\u001fÑè\u001c\u0004Ö\u0080ëõ¹)wfPkP]» QevÆÝãfÈ\u008fà\u008b%\u001d;\u008d+çõ³LvÕ¥®D\u001fÃ\u0089ïs\u007f\u001b\u0083\u008bTÖÞ´\u001dÔç\u000f\u0085Ü2U\u0001èJ\u008a\u0017\u009e*eê\"¯#Ýéa}ZMö\u0090Ù\u00adÀ9i^æîù\u001b*\u0004§è't¾J\u0090¡¸3C\u009as1úP\u0087i2íðílqB\u000böùQ\u000b:.\u0006\u009aCPé\u0005?\\vÒ³\u001as\u0085^\u0001À\u0006i\u009cG\u0080ÓÍÎú %=Òm8\n EÔU\u008b\u0004è\u0091·\u00ad\u0016\u0098>#voè\u009cAù;\u0004º4\u0014\u007føÖi\b@§L\u0016s!^\u0095À\u0094iÎGÊÓ\u0084ÎÓ \u0000=vu£\b0\r¥\u0010%[è¼Ý6µï7\u001d\u0081\u0011\ft±?=ÁÖd°\u009f-.\u0011\u0086ÛªB\u0017WuÚ\u001fPÅ{ä\u0005\u008f\u009b,ÇÆ\u0001¢\u0019\"ø-\u0092zk\u001bÂ\u0012hó\u0006X±W\\ù°â¢\u001f\u00ad\u0099\u008cEMËÞé[(\u00922[\u001b\u0007¦Ðe\u0011\u008aS\r\u0000²;\u008bÓ2\u0083<Iñõ]É;¹rÎyÐ\u0018\u0086wà_\u0017Í\u0093å\u0018¯8(³F\u008f²È ÀiÎn×P\u001a\u008c¿¡F?î\u0096\u0081¸#,¹1tßôÂè\u0091tíQÇ«ËW";
      int var18 = "\u0004¹*¨\bSê&r6}@4\bç\u000f°Îäê\u001aÄ\bü¹Ó\u0018\u00880\u0097\u009f\bü\tÓ\u000e\u0088ò\u0097Å\u000fF\u008eø`\u0014*\u009b\u0010s3\u008b¢æ\u0014\u009f\u0005\u001búò\u0006#\u000fy\u0003\u001fÑè\u001c\u0004Ö\u0080ëõ¹)wfPkP]» QevÆÝãfÈ\u008fà\u008b%\u001d;\u008d+çõ³LvÕ¥®D\u001fÃ\u0089ïs\u007f\u001b\u0083\u008bTÖÞ´\u001dÔç\u000f\u0085Ü2U\u0001èJ\u008a\u0017\u009e*eê\"¯#Ýéa}ZMö\u0090Ù\u00adÀ9i^æîù\u001b*\u0004§è't¾J\u0090¡¸3C\u009as1úP\u0087i2íðílqB\u000böùQ\u000b:.\u0006\u009aCPé\u0005?\\vÒ³\u001as\u0085^\u0001À\u0006i\u009cG\u0080ÓÍÎú %=Òm8\n EÔU\u008b\u0004è\u0091·\u00ad\u0016\u0098>#voè\u009cAù;\u0004º4\u0014\u007føÖi\b@§L\u0016s!^\u0095À\u0094iÎGÊÓ\u0084ÎÓ \u0000=vu£\b0\r¥\u0010%[è¼Ý6µï7\u001d\u0081\u0011\ft±?=ÁÖd°\u009f-.\u0011\u0086ÛªB\u0017WuÚ\u001fPÅ{ä\u0005\u008f\u009b,ÇÆ\u0001¢\u0019\"ø-\u0092zk\u001bÂ\u0012hó\u0006X±W\\ù°â¢\u001f\u00ad\u0099\u008cEMËÞé[(\u00922[\u001b\u0007¦Ðe\u0011\u008aS\r\u0000²;\u008bÓ2\u0083<Iñõ]É;¹rÎyÐ\u0018\u0086wà_\u0017Í\u0093å\u0018¯8(³F\u008f²È ÀiÎn×P\u001a\u008c¿¡F?î\u0096\u0081¸#,¹1tßôÂè\u0091tíQÇ«ËW"
         .length();
      char var15 = 4;
      int var24 = -1;

      label90:
      while (true) {
         String var10000 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label85: {
               char[] var31 = var10000.toCharArray();
               int var10003 = var31.length;
               int var20 = 0;
               var48 = var31;
               int _vf_len_1 = var10003;
               char[] var58;
               int var10004;
               if (var10003 <= 1) {
                  var58 = var31;
                  var10004 = var20;
               } else {
                  var48 = var31;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label85;
                  }

                  var58 = var31;
                  var10004 = var20;
               }

               while (true) {
                  var58[var10004] = (char)(var58[var10004] ^ switch (var20 % 7) {
                     case 0 -> 11;
                     case 1 -> 72;
                     case 2 -> 121;
                     case 3 -> 27;
                     case 4 -> 113;
                     case 5 -> 75;
                     default -> 59;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var58 = var48;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var58 = var48;
                     var10004 = var20;
                  }
               }
            }

            String var65 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var65;
                  if ((var24 += var15) >= var18) {
                     ab = var19;
                     bb = new String[25];
                     long var6 = 40229791028607L;
                     long[] var12 = new long[24];
                     int var9 = 0;
                     String var10 = "#\u00881Ó8RÛÐ\fhIòâHÊéØ ]\u008fV\u008c\u0013@Ù\ndªóE®\u008d¯\u0015îTHþ\u0092¿3®¹\u0014\u0098Íî\u001e\u0006Ô´8ãC8§È-§8hf\u00017çXdÎ\u009fzÿÃYÔ¦\u0099\u008f+cãd48÷\u0095 ºaÌd÷i*\u0097¢\\[Ä\u0018\u001a\bj¼ÿ,\u00886\u0091\u008b\u008cé*O\u0094æªmÂ' }\u0011\u0091ß\f\u0096Üj\u0095¹¨aÇ±¤Ï>´Ji³èâ$4JÿOìÞ\u0085,§\u009fâN\u001et\u001f\u0084í$\u009f-\u0013C¡5rp2v¨ð\u0094\u009b";
                     int var11 = "#\u00881Ó8RÛÐ\fhIòâHÊéØ ]\u008fV\u008c\u0013@Ù\ndªóE®\u008d¯\u0015îTHþ\u0092¿3®¹\u0014\u0098Íî\u001e\u0006Ô´8ãC8§È-§8hf\u00017çXdÎ\u009fzÿÃYÔ¦\u0099\u008f+cãd48÷\u0095 ºaÌd÷i*\u0097¢\\[Ä\u0018\u001a\bj¼ÿ,\u00886\u0091\u008b\u008cé*O\u0094æªmÂ' }\u0011\u0091ß\f\u0096Üj\u0095¹¨aÇ±¤Ï>´Ji³èâ$4JÿOìÞ\u0085,§\u009fâN\u001et\u001f\u0084í$\u009f-\u0013C¡5rp2v¨ð\u0094\u009b"
                        .length();
                     int var8 = 0;

                     label64:
                     while (true) {
                        int var38 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var38, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var12;
                        var38 = var9++;
                        long var54 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var66 = -1;

                        while (true) {
                           long var70 = var54 ^ var6;
                           switch (var66) {
                              case 0:
                                 var26[var38] = var70;
                                 if (var8 >= var11) {
                                    cb = var12;
                                    db = new Integer[24];
                                    short var27 = 11286;
                                    s = 160;
                                    short var28 = 29456;
                                    k = 13024;
                                    short var29 = 24223;
                                    Y = 96;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "|¦\u001c¹\u0010h\u009aIcl\u009b\u0002\u009bæÎ2";
                                    int var3 = "|¦\u001c¹\u0010h\u009aIcl\u009b\u0002\u009bæÎ2".length();
                                    int var0 = 0;

                                    do {
                                       int var44 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var44, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var44 = var1++;
                                       var70 = (
                                             ((long)var5[0] & 255L) << 56
                                                | ((long)var5[1] & 255L) << 48
                                                | ((long)var5[2] & 255L) << 40
                                                | ((long)var5[3] & 255L) << 32
                                                | ((long)var5[4] & 255L) << 24
                                                | ((long)var5[5] & 255L) << 16
                                                | ((long)var5[6] & 255L) << 8
                                                | (long)var5[7] & 255L
                                          )
                                          ^ var6;
                                       byte var68 = -1;
                                       var4[var44] = var70;
                                    } while (var0 < var3);

                                    eb = var4;
                                    fb = new Long[2];
                                    J = new float[97];
                                    d = new HandISO885912();
                                    D = -1L;
                                    e = new Matrix4f();
                                    t = new Matrix4f();
                                    W = new Matrix4f();
                                    tl = 70.0F;
                                    z = new class_9799(65536);
                                    t7 = new dev.purxiy.loader.fabric.bridge.MixinListener_Z[2];
                                    n = new long[]{Long.MIN_VALUE, Long.MIN_VALUE};
                                    w = new Matrix4f[160];
                                    p = new float[320];
                                    Z = new SwingStyle.j();
                                    I = new Matrix4f();
                                    g = new Matrix4f();
                                    X = new class_4587();
                                    y = new float[6];
                                    T = new float[4];
                                    q = new Vector4f();

                                    for (int var21 = 0; var21 < 160; var21++) {
                                       w[var21] = new Matrix4f();
                                    }

                                    break label90;
                                 }
                                 break;
                              default:
                                 var26[var38] = var70;
                                 if (var8 < var11) {
                                    continue label64;
                                 }

                                 var10 = "êá\u00125e]\u0093g¡oYÅHÝ\u00932";
                                 var11 = "êá\u00125e]\u0093g¡oYÅHÝ\u00932".length();
                                 var8 = 0;
                           }

                           int var40 = var8;
                           var8 += 8;
                           var13 = var10.substring(var40, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var12;
                           var38 = var9++;
                           var54 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var66 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var19[var17++] = var65;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label90;
                  }

                  var16 = " %³ã\tC´^\u0084\u007f\u0099\"\u0011àl,<\u008e¡ h~\u001eô\u001e*\u0080¼j®";
                  var18 = " %³ã\tC´^\u0084\u007f\u0099\"\u0011àl,<\u008e¡ h~\u001eô\u001e*\u0080¼j®".length();
                  var15 = '\f';
                  var24 = -1;
            }

            var10000 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 10463) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 78;
            case 1 -> 191;
            case 2 -> 108;
            case 3 -> 216;
            case 4 -> 25;
            case 5 -> 188;
            case 6 -> 155;
            case 7 -> 187;
            case 8 -> 7;
            case 9 -> 225;
            case 10 -> 146;
            case 11 -> 85;
            case 12 -> 137;
            case 13 -> 236;
            case 14 -> 65;
            case 15 -> 222;
            case 16 -> 40;
            case 17 -> 80;
            case 18 -> 81;
            case 19 -> 169;
            case 20 -> 126;
            case 21 -> 207;
            case 22 -> 113;
            case 23 -> 208;
            case 24 -> 56;
            case 25 -> 178;
            case 26 -> 38;
            case 27 -> 2;
            case 28 -> 177;
            case 29 -> 172;
            case 30 -> 39;
            case 31 -> 34;
            case 32 -> 131;
            case 33 -> 254;
            case 34 -> 90;
            case 35 -> 255;
            case 36 -> 182;
            case 37 -> 89;
            case 38 -> 63;
            case 39 -> 145;
            case 40 -> 106;
            case 41 -> 252;
            case 42 -> 140;
            case 43 -> 242;
            case 44 -> 30;
            case 45 -> 158;
            case 46 -> 118;
            case 47 -> 203;
            case 48 -> 201;
            case 49 -> 192;
            case 50 -> 183;
            case 51 -> 171;
            case 52 -> 241;
            case 53 -> 82;
            case 54 -> 153;
            case 55 -> 195;
            case 56 -> 123;
            case 57 -> 232;
            case 58 -> 163;
            case 59 -> 250;
            case 60 -> 193;
            case 61 -> 179;
            case 62 -> 26;
            case 63 -> 148;
            case 64 -> 59;
            case 65 -> 149;
            case 66 -> 210;
            case 67 -> 23;
            case 68 -> 105;
            case 69 -> 168;
            case 70 -> 135;
            case 71 -> 186;
            case 72 -> 248;
            case 73 -> 143;
            case 74 -> 219;
            case 75 -> 69;
            case 76 -> 8;
            case 77 -> 231;
            case 78 -> 221;
            case 79 -> 214;
            case 80 -> 75;
            case 81 -> 22;
            case 82 -> 130;
            case 83 -> 60;
            case 84 -> 243;
            case 85 -> 215;
            case 86 -> 139;
            case 87 -> 101;
            case 88 -> 68;
            case 89 -> 14;
            case 90 -> 91;
            case 91 -> 27;
            case 92 -> 157;
            case 93 -> 127;
            case 94 -> 197;
            case 95 -> 115;
            case 96 -> 10;
            case 97 -> 57;
            case 98 -> 141;
            case 99 -> 244;
            case 100 -> 220;
            case 101 -> 212;
            case 102 -> 51;
            case 103 -> 103;
            case 104 -> 95;
            case 105 -> 9;
            case 106 -> 37;
            case 107 -> 150;
            case 108 -> 209;
            case 109 -> 67;
            case 110 -> 152;
            case 111 -> 21;
            case 112 -> 239;
            case 113 -> 84;
            case 114 -> 0;
            case 115 -> 43;
            case 116 -> 164;
            case 117 -> 97;
            case 118 -> 53;
            case 119 -> 185;
            case 120 -> 233;
            case 121 -> 66;
            case 122 -> 116;
            case 123 -> 47;
            case 124 -> 98;
            case 125 -> 46;
            case 126 -> 246;
            case 127 -> 227;
            case 128 -> 147;
            case 129 -> 33;
            case 130 -> 238;
            case 131 -> 120;
            case 132 -> 162;
            case 133 -> 55;
            case 134 -> 5;
            case 135 -> 235;
            case 136 -> 234;
            case 137 -> 61;
            case 138 -> 64;
            case 139 -> 32;
            case 140 -> 174;
            case 141 -> 159;
            case 142 -> 96;
            case 143 -> 87;
            case 144 -> 173;
            case 145 -> 134;
            case 146 -> 70;
            case 147 -> 24;
            case 148 -> 94;
            case 149 -> 16;
            case 150 -> 77;
            case 151 -> 49;
            case 152 -> 249;
            case 153 -> 176;
            case 154 -> 122;
            case 155 -> 6;
            case 156 -> 35;
            case 157 -> 19;
            case 158 -> 194;
            case 159 -> 44;
            case 160 -> 125;
            case 161 -> 45;
            case 162 -> 247;
            case 163 -> 104;
            case 164 -> 93;
            case 165 -> 226;
            case 166 -> 144;
            case 167 -> 11;
            case 168 -> 83;
            case 169 -> 41;
            case 170 -> 36;
            case 171 -> 4;
            case 172 -> 48;
            case 173 -> 224;
            case 174 -> 71;
            case 175 -> 72;
            case 176 -> 133;
            case 177 -> 167;
            case 178 -> 251;
            case 179 -> 180;
            case 180 -> 223;
            case 181 -> 76;
            case 182 -> 50;
            case 183 -> 86;
            case 184 -> 230;
            case 185 -> 156;
            case 186 -> 109;
            case 187 -> 111;
            case 188 -> 15;
            case 189 -> 151;
            case 190 -> 102;
            case 191 -> 199;
            case 192 -> 154;
            case 193 -> 181;
            case 194 -> 74;
            case 195 -> 184;
            case 196 -> 12;
            case 197 -> 42;
            case 198 -> 175;
            case 199 -> 189;
            case 200 -> 161;
            case 201 -> 204;
            case 202 -> 92;
            case 203 -> 165;
            case 204 -> 142;
            case 205 -> 112;
            case 206 -> 52;
            case 207 -> 31;
            case 208 -> 110;
            case 209 -> 218;
            case 210 -> 54;
            case 211 -> 160;
            case 212 -> 3;
            case 213 -> 206;
            case 214 -> 62;
            case 215 -> 228;
            case 216 -> 13;
            case 217 -> 129;
            case 218 -> 73;
            case 219 -> 88;
            case 220 -> 190;
            case 221 -> 229;
            case 222 -> 79;
            case 223 -> 240;
            case 224 -> 1;
            case 225 -> 138;
            case 226 -> 29;
            case 227 -> 245;
            case 228 -> 205;
            case 229 -> 18;
            case 230 -> 136;
            case 231 -> 117;
            case 232 -> 28;
            case 233 -> 237;
            case 234 -> 213;
            case 235 -> 121;
            case 236 -> 166;
            case 237 -> 119;
            case 238 -> 17;
            case 239 -> 196;
            case 240 -> 99;
            case 241 -> 58;
            case 242 -> 217;
            case 243 -> 170;
            case 244 -> 202;
            case 245 -> 253;
            case 246 -> 20;
            case 247 -> 132;
            case 248 -> 107;
            case 249 -> 128;
            case 250 -> 114;
            case 251 -> 198;
            case 252 -> 100;
            case 253 -> 124;
            case 254 -> 211;
            default -> 200;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13089;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4567) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }
}
