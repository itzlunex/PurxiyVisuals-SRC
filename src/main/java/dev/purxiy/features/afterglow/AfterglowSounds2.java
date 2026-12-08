package dev.purxiy.features.afterglow;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.LivingEntityRendererInvoker;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.shader.ShaderPipeline;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2FloatMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10275;
import net.minecraft.class_1109;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1510;
import net.minecraft.class_1528;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_897;
import net.minecraft.class_898;
import net.minecraft.class_922;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import net.minecraft.class_10017.class_11680;
import org.joml.Vector3f;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class AfterglowSounds2 {
   private static final RenderStateDataKey<AfterglowPipeline> L;
   private static final float g = 1.45F;
   private static final float H = 0.08F;
   private static final float d = 0.05F;
   private static final float x = 5.0F;
   private static final float S = 14.0F;
   private static final float Y = 200.0F;
   private static final float B = 8.0F;
   private static final float Z = 0.55F;
   private static final float F = 1.0F;
   private static final class_3414 A;
   private static final long N;
   private static final Int2ObjectOpenHashMap<AfterglowPipeline> D;
   private static final Int2FloatOpenHashMap X;
   private static final AfterglowPurxiyAfterglow b;
   private static final class_5819 U;
   private static final Vector3f j;
   private static long w;
   private static long V;
   private static float E;
   @Nullable
   private static class_638 z;
   private static float t;
   private static boolean R;
   private static double k;
   private static int K;
   private static final float[] y;
   private static final float[] v;
   private static float e;
   private static boolean C;
   private static float Q;
   private static float r;
   private static float M;
   private static final Set<class_10017> n;
   static AfterglowModule a;
   private static ModuleContext W;
   private static int I;
   private static int p;
   public static int h;
   private static final String[] c;
   private static final String[] f;
   private static final long[] i;
   private static final Integer[] l;
   private static final long[] m;
   private static final Long[] o;

   private AfterglowSounds2() {
   }

   public static void beginFrame() {
      long var0 = 13299038777744L;
      long var10001 = var0 ^ 138252499437704L;
      int var2 = (int)((var0 ^ 138252499437704L) >>> 48);
      int var3 = (int)((var0 ^ 138252499437704L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      long var5 = var0 ^ 105256952936660L;
      int var18 = -1820038020 - -20167;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         long var7 = System.nanoTime();
         boolean var9 = w != 0L && var7 - w < 500000000L;
         float var10 = var9 ? Math.min((float)(var7 - w) / 1.0E9F, 0.1F) : 0.0F;
         w = var7;
         E += var10;
         class_310 var11 = class_310.method_1551();
         AfterglowModule var12 = a;
         if (var11.field_1687 != z) {
            z = var11.field_1687;
            D.clear();
            X.clear();
            b.clear();
         }

         if (!var12.enabled()) {
            D.clear();
            C = false;
         } else {
            C(var12, (char)var2, var10, var3, (char)var4);
         }

         ObjectIterator var13 = D.values().iterator();

         while (var13.hasNext()) {
            AfterglowPipeline var14 = (AfterglowPipeline)var13.next();
            if (!var14.W) {
               class_1309 var15 = var14.n;
               if (var15.method_31481()) {
                  if (var14.V == null || var14.finished() || var15 == var11.field_1724) {
                     var13.remove();
                     continue;
                  }

                  var14.W = true;
               } else if (!var15.method_29504() && !var14.c) {
                  var13.remove();
                  continue;
               }
            }

            p(var14, var12, var5, var10);
            if (var14.c && var14.H >= var14.D + 0.55F + 1.0F) {
               var13.remove();
            } else if (var14.W && var14.finished()) {
               var13.remove();
            }
         }

         b.update(var10, E);
         ObjectIterator var16 = X.int2FloatEntrySet().iterator();

         while (var16.hasNext()) {
            if (E - ((Entry)var16.next()).getFloatValue() > 8.0F) {
               var16.remove();
            }
         }

         if (R && (!D.isEmpty() || b.V > 0)) {
            k = k + (double)(System.nanoTime() - var7) / 1000000.0;
            if (++K == 120) {
               Logger var17 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
               int var19 = 1820038020 - 13061;
               Object[] var21 = new Object[3];
               var21[0] = String.format(Locale.ROOT, "%.3f", k / (double)K);
               var21[1] = D.size();
               var21[2] = b.V;
               var17.info("Purxiy afterglow: {} ms CPU per frame ({} dissolving, {} motes)", var21);
               k = 0.0;
               K = 0;
            }
         }
      }
   }

   private static void p(AfterglowPipeline var0, AfterglowModule var1, long var2, float var4) {
      AfterglowPipeline var11 = null;
      long var5;
      float var13;
      label43: {
         var5 = var2 ^ 104263612970514L;
         boolean var7 = false;
         var13 = t;
         float var10002 = 0.0F;
         if (var2 > 0L) {
            if (!(t >= 0.0F)) {
               var13 = var0.H + var4;
               break label43;
            }

            var13 = t;
            var10002 = var0.D;
         }

         var13 *= var10002;
      }

      float var12;
      label49: {
         float var8;
         label46: {
            var0.H = var13;
            boolean var10000 = false;
            var8 = Math.clamp(var0.H / var0.D, 0.0F, 1.0F);
            if (var2 > 1L) {
               if (false) {
                  return;
               }

               var11 = var0;
               if (var2 <= 0L) {
                  break label46;
               }

               var10000 = var0.c;
            }

            if (var10000) {
               var12 = var0.H;
               var13 = var0.D;
               if (var2 <= 1L) {
                  break label49;
               }

               if (var0.H > var0.D + 0.55F) {
                  var12 = (var0.H - var0.D - 0.55F) / 1.0F;
                  var13 = 0.0F;
                  break label49;
               }
            }

            var0.v = var8;
            var0.a = o(var8);
            var0.b = smoothstep(0.0F, 0.14F, var8);
            var11 = var0;
         }

         var11.C = Q(var8);
         J(var0, var1, var4, var5);
         return;
      }

      float var9 = Math.clamp(var12, var13, 1.0F);
      float var10 = 1.0F - var9 * var9 * (3.0F - 2.0F * var9);
      var0.v = Math.min(var10, 0.999F);
      var0.a = o(var10);
      var0.b = smoothstep(0.0F, 0.3F, var10);
      var0.C = 0.6F * Q(var10);
   }

   private static float o(float var0) {
      float var1 = Math.clamp((var0 - 0.08F) / 0.92F, 0.0F, 1.0F);
      var1 = var1 * var1 * (3.0F - 2.0F * var1);
      return -0.05F + 1.051F * var1;
   }

   private static float Q(float var0) {
      float var1 = Math.clamp(var0 / 0.2F, 0.0F, 1.0F);
      float var2 = class_3532.method_15374((double)(var1 * (float) Math.PI));
      return var2 * var2 * (1.0F - 0.4F * var1);
   }
   private static void C(AfterglowModule var0, char var1, float var2, int var3, char var4) {
      long var5 = (long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var7 = var5 ^ 78391106669567L;
      long var9 = var5 ^ 106945486279370L;
      AfterglowCustom var12 = dev.purxiy.features.afterglow.AfterglowCustom.resolve(var0.b.get(), var0.r.argb());
      boolean var11 = false;
      W(v, 0, var12.t, var7);
      W(v, 3, var12.W, var7);
      W(v, a(28482, 5585585138575426650L ^ var5), var12.G, var7);
      float var13 = C ? 1.0F - (float)Math.exp((double)(-var2) * 3.5) : 1.0F;
      int var14 = 0;

      label40:
      while (true) {
         if (var14 < y.length) {
            y[var14] = y[var14] + (v[var14] - y[var14]) * var13;
            if (var1 >= 0) {
               if (var11) {
                  break;
               }

               var14++;
            }

            if (!var11) {
               continue;
            }
         }

         while (var4 < 0) {
            if (var1 >= 0) {
               if (var11) {
                  return;
               }

               var14++;
            }

            if (!var11) {
               continue label40;
            }
         }

         e = e + (var0.s.floatValue() - e) * var13;
         C = true;
         Q = Y(y, var9, 0);
         r = Y(y, var9, 3);
         M = Y(y, var9, a(12948, 3315232594389801353L ^ var5));
         break;
      }
   }
   private static void J(AfterglowPipeline var0, AfterglowModule var1, float var2, long var3) {
      long var5 = var3 ^ 80732142115067L;
      boolean var7 = false;
      if (var0.K != 0) {
         float[] var8 = var0.Y;
         if (var8 == null) {
            float var9 = Math.clamp(var0.p * 5.0F, 14.0F, 200.0F) * var1.W.floatValue();
            var0.plan(Math.round(var9), U);
            var8 = var0.Y;
         }

         if (var8 != null && var0.F != 0) {
            float var12 = 1.0F + 0.6F * var0.C;
            float var15;
            int var10000 = (var15 = t - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            int var10001 = 0;
            if (var3 > 1L) {
               if (true) {
                  if (var10000 >= 0) {
                     int var10 = Math.round((float)var0.F * var2 / var0.D * (1.0F + U.method_43057()));

                     while (var10 > 0) {
                        int var11 = U.method_43048(var0.F);
                        boolean var13 = false;
                        if (var3 >= 1L) {
                           if (true) {
                              if (Math.abs(var8[var11 * 4 + 3] - var0.a) < 0.12F) {
                                 N(var0, var8, var11, var12, var5);
                              }

                              var10--;
                           }

                           var13 = false;
                        }

                        if (var13) {
                           break;
                        }
                     }

                     return;
                  }

                  var10000 = var0.j;
                  var10001 = var0.F;
               } else {
                  var10001 = var0.F;
               }
            }

            while (true) {
               label79: {
                  if (var10000 < var10001) {
                     float var16;
                     var10000 = (var16 = var8[var0.j * 4 + 3] - var0.a) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                     if (var3 >= 0L) {
                        if (var10000 <= 0) {
                           N(var0, var8, var0.j++, var12, var5);
                           if (true) {
                              break label79;
                           }
                        }
                     } else if (var10000 == 0) {
                        break label79;
                     }
                  }

                  do {
                     if (var3 > 0L) {
                        return;
                     }
                  } while (false);
               }

               var10000 = var0.j;
               var10001 = var0.F;
            }
         }
      }
   }

   private static void N(AfterglowPipeline var0, float[] var1, int var2, float var3, long var4) {
      int var7;
      label28: {
         boolean var6 = false;
         int var10000 = 0;
         var7 = (int)var1[var2 * 4];
         if (var4 >= 1L) {
            if (false) {
               break label28;
            }

            var10000 = var7;
         }

         if (var10000 >= var0.K) {
            return;
         }

         var0.point(var7, var1[var2 * 4 + 1], var1[var2 * 4 + 2], j);
      }

      double var8 = var0.O + (double)j.x;
      double var10 = var0.I + (double)j.y;
      double var12 = var0.L + (double)j.z;
      long var18;
      int var17 = (var18 = var4 - 0L) == 0L ? 0 : (var18 < 0L ? -1 : 1);
      float var14 = var0.normal(var7, 0);
      float var15 = var0.normal(var7, 1);
      float var16 = var0.normal(var7, 2);
      if (var17 > 0) {
         b.emit(var0.k, var8, var10, var12, var14, var15, var16, var3);
      }

      if (U.method_43056()) {
         b.emit(dev.purxiy.features.afterglow.AfterglowHelper_B.I, var8, var10, var12, var14, var15, var16, 1.0F);
      }
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         if (b.V > 0) {
            b.addPass(var0, var1, var2, y, e, E);
         }
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      boolean var16 = false;
      long var2 = 84929280123111L;
      long var4 = var2 ^ 33660810291619L;
      int var6 = (int)((var2 ^ 106989252902177L) >>> 32);
      int var7 = (int)((var2 ^ 106989252902177L) << 32 >>> 32);
      long var8 = var2 ^ 17174174521299L;
      long var10001 = var2 ^ 82731970933170L;
      int var10 = (int)((var2 ^ 82731970933170L) >>> 32);
      int var11 = (int)((var2 ^ 82731970933170L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var2 ^ 104665631343854L;
      AfterglowModule var15 = a;
      if (var15.enabled() && var0 instanceof class_1309 var16_l && var1 instanceof class_10042 var17) {
         AfterglowPipeline var18 = (AfterglowPipeline)D.get(var16_l.method_5628());
         if (var18 == null || var18.n != var16_l) {
            if (!var16_l.method_29504() || !H(var16_l, var15, var8) || !U(var10, var11, (char)var12)) {
               return;
            }

            var18 = new AfterglowPipeline(var16_l, (var16_l.method_5628() * 625341585 ^ 1597334677) & 16777215, dev.purxiy.features.afterglow.AfterglowHelper_B.byName(var15.Z.get()));
            var18.D = 1.45F / var15.g.floatValue();
            D.put(var16_l.method_5628(), var18);
            p(var18, var15, var4, 0.0F);
            if (var15.D.enabled()) {
               X(var16_l, var15.g.floatValue(), var13);
            }
         }

         var18.V = var1;
         var18.O = var1.field_53325;
         var18.I = var1.field_53326;
         var18.L = var1.field_53327;
         if (var18.K == 0) {
            var18.e = 0.0F;
            var18.i = Math.max(var1.field_53330, 0.2F);
         }

         var18.x = (180.0F - var17.field_53446) * (float) (Math.PI / 180.0);
         if (var18.c) {
            var17.field_53449 = var18.H <= var18.D + 0.55F ? var18.H * 20.0F : 0.0F;
         }

         if (var15.w.enabled()) {
            float var19 = Math.min(1.0F, class_3532.method_15355(Math.max(0.0F, (var17.field_53449 - 1.0F) / 20.0F * 1.6F)));
            var18.h = var19 * h(var16_l, var6, var7) * (float) (Math.PI / 180.0);
         } else {
            var17.field_53449 = 0.0F;
            var18.h = 0.0F;
         }

         var17.field_53460 = false;
         var1.field_53335 = false;
         n.add(var1);
         var1.setData(L, var18);
         return;
      }
   }

   public static boolean beginSubmit(class_10017 var0, double var1, double var3, double var5) {
      AfterglowPipeline var7 = (AfterglowPipeline)var0.getData(L);
      if (var7 == null) {
         return false;
      } else if (var7.finished()) {
         return true;
      } else {
         var7.o = (float)var1;
         var7.d = (float)var3;
         var7.Q = (float)var5;
         return false;
      }
   }

   public static boolean dissolving(class_10017 var0) {
      return var0.getData(L) != null;
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      AfterglowPipeline var2 = (AfterglowPipeline)var0.getData(L);
      return (class_11659)(var2 == null ? var1 : new AfterglowHelper_P(var1, var1, var2));
   }

   public static List<class_11680> shadow(class_10017 var0, List<class_11680> var1) {
      AfterglowPipeline var2 = (AfterglowPipeline)var0.getData(L);
      return var2 == null ? var1 : var2.shadow(var1);
   }

   public static void submitGhosts(class_898 var0, class_11658 var1, class_4587 var2, class_11659 var3) {
      if (!D.isEmpty()) {
         class_243 var4 = var1.field_63082.field_63078;
         ObjectIterator var5 = D.values().iterator();

         while (var5.hasNext()) {
            AfterglowPipeline var6 = (AfterglowPipeline)var5.next();
            class_10017 var7 = var6.V;
            if (var6.W && var7 != null && !var6.finished()) {
               var7.field_61821 = 0;
               var0.method_72976(
                  var7,
                  var1.field_63082,
                  var7.field_53325 - var4.field_1352,
                  var7.field_53326 - var4.field_1351,
                  var7.field_53327 - var4.field_1350,
                  var2,
                  var3
               );
            }
         }
      }
   }

   public static boolean hidesPoof(class_1309 var0) {
      return a.enabled() && D.containsKey(var0.method_5628());
   }

   public static boolean preview(class_1309 var0) {
      long var1 = 58550342439746L;
      long var3 = var1 ^ 113126073539078L;
      long var10001 = var1 ^ 56354172781079L;
      int var5 = (int)((var1 ^ 56354172781079L) >>> 32);
      int var6 = (int)((var1 ^ 56354172781079L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 43221028222795L;
      AfterglowModule var10 = a;
      if (!U(var5, var6, (char)var7)) {
         return false;
      } else {
         AfterglowPipeline var11 = new AfterglowPipeline(
            var0, (var0.method_5628() * 625341585 ^ 1597334677 ^ U.method_43048(65536)) & 16777215, dev.purxiy.features.afterglow.AfterglowHelper_B.byName(var10.Z.get())
         );
         var11.D = 1.45F / var10.g.floatValue();
         var11.c = true;
         D.put(var0.method_5628(), var11);
         p(var11, var10, var3, 0.0F);
         if (var10.D.enabled()) {
            V = 0L;
            X(var0, var10.g.floatValue(), var8);
         }

         return true;
      }
   }

   public static boolean previewReady() {
      long var0 = 10503001624776L;
      long var10001 = var0 ^ 17101511311773L;
      int var2 = (int)((var0 ^ 17101511311773L) >>> 32);
      int var3 = (int)((var0 ^ 17101511311773L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      return U(var2, var3, (char)var4);
   }

   public static float previewLength() {
      return 1.45F / a.g.floatValue() + 0.55F + 1.0F;
   }

   public static float previewGone() {
      return 1.45F / a.g.floatValue() + 0.55F;
   }

   public static void previewEnd(class_1309 var0) {
      AfterglowPipeline var1 = (AfterglowPipeline)D.get(var0.method_5628());
      if (var1 != null && var1.c) {
         D.remove(var0.method_5628());
      }
   }

   public static void onDamage(@Nullable class_1297 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != null && var2.field_1724 != null && var1 == var2.field_1724.method_5628() && var0 != var2.field_1724) {
         X.put(var0.method_5628(), E);
      }
   }

   private static boolean H(class_1309 var0, AfterglowModule var1, long var2) {
      long var4 = var2 ^ 121977587294827L;
      boolean var6 = false;
      if (!(var0 instanceof class_1510) && !(var0 instanceof class_1528) && !(var0 instanceof class_10275) && !(var0 instanceof class_1531)) {
         byte var7 = ((var0 instanceof class_11890) ? (byte)1 : (byte)0);
         String var9 = var1.H.get();
         byte var10 = -1;
         switch (var9.hashCode()) {
            case -2099245599:
               int var12 = -1895796480 - -30168;
               int var13 = -1895796480 - -24948;
               int var14 = (int)var2;
               if (var9.equals("Players & monsters")) {
                  var10 = 1;
               }
               break;
            case 1171085714:
               if (var9.equals("Players")) {
                  var10 = 0;
               }
         }

         int var10000 = var10;
         if (true) {
            switch (var10) {
               case 0:
                  var10000 = var7;
                  break;
               case 1:
                  var10000 = var7 == 0 && !(var0 instanceof class_1569) ? 0 : 1;
                  break;
               default:
                  var10000 = 1;
            }
         }

         int var8 = var10000;
         if (var8 != 0) {
            boolean var11 = var1.h.enabled();
            if (false) {
               return var11;
            }

            if (!var11 || y(var0, var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static void X(class_1309 var0, float var1, long var2) {
      long var5 = System.nanoTime();
      boolean var4 = false;
      if (var2 >= 0L) {
         long var10000 = var5;
         if (!var4) {
            if (var5 - V < b(23084, 8091393451059922838L ^ var2)) {
               return;
            }

            var10000 = var5;
         }

         V = var10000;
      }

      float var7 = Math.clamp((0.94F + U.method_43057() * 0.12F) * (float)Math.sqrt((double)var1), 0.75F, 1.35F);
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               A,
               var0.method_5634(),
               0.8F,
               var7,
               class_5819.method_43047(),
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   private static boolean U(int var0, int var1, char var2) {
      boolean var5;
      GpuDevice var6;
      GpuDevice var7;
      boolean var10001;
      label43: {
         label48: {
            var6 = RenderSystem.getDevice();
            var5 = false;
            boolean var10000 = dev.purxiy.core.iris.IrisCompat.inUse();
            if (!var5) {
               if (var10000) {
                  return false;
               }

               var7 = var6;
               var10001 = var5;
               if (var2 <= 0) {
                  break label43;
               }

               if (var5) {
                  break label48;
               }

               var10000 = var6.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW).isValid();
            }

            if (!var10000) {
               return false;
            }

            var7 = var6;
         }

         var10001 = var5;
      }

      if (!var10001) {
         if (!var7.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_TRANSLUCENT).isValid()) {
            return false;
         }

         var7 = var6;
      }

      boolean var8 = var7.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_EMISSIVE).isValid();
      return var5 ? var8 : var8;
   }

   private static boolean y(class_1309 var0, long var1) {
      boolean var3 = false;
      int var10000 = ((X.containsKey(var0.method_5628())) ? 1 : 0);
      boolean var10001 = false;
      if (var1 > 1L) {
         if (true) {
            if (var10000 == 0) {
               return false;
            }

            float var4;
            var10000 = (var4 = E - X.get(var0.method_5628()) - 8.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
         }

         var10001 = false;
      }

      if (var10001) {
         return var10000 != 0;
      } else {
         return (var10000 <= 0 );
      }
   }

   private static float h(class_1309 var0, int var1, int var2) {
      class_897 var6 = class_310.method_1551().method_1561().method_3953(var0);
      boolean var5 = false;
      class_897 var10000 = var6;
      if (!var5) {
         if (!(var6 instanceof class_922)) {
            return 90.0F;
         }

         var10000 = var6;
      }

      class_922 var7 = (class_922)var10000;
      return ((LivingEntityRendererInvoker)(Object)var7).purxiy$flipDegrees();
   }

   static float packedFirst() {
      return Q;
   }

   static float packedSecond() {
      return r;
   }

   static float packedAccent() {
      return M;
   }

   static float glow() {
      return e;
   }

   public static void setFreeze(float var0) {
      t = var0 < 0.0F ? -1.0F : Math.min(var0, 0.999F);
   }

   public static void setTiming(boolean var0) {
      R = var0;
      k = 0.0;
      K = 0;
      b.setTiming(var0);
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void W(float[] var0, int var1, int var2, long var3) {
      var0[var1] = (float)(var2 >> a(21371, 4577712746678776728L ^ var3) & a(31611, 8453372879470517147L ^ var3)) / 255.0F;
      var0[var1 + 1] = (float)(var2 >> a(10661, 3751587703924984131L ^ var3) & a(28644, 8115888462052019968L ^ var3)) / 255.0F;
      var0[var1 + 2] = (float)(var2 & a(28644, 8115888462052019968L ^ var3)) / 255.0F;
   }

   private static float Y(float[] var0, long var1, int var3) {
      int var4 = Math.round(Math.clamp(var0[var3], 0.0F, 1.0F) * 255.0F);
      int var5 = Math.round(Math.clamp(var0[var3 + 1], 0.0F, 1.0F) * 255.0F);
      int var6 = Math.round(Math.clamp(var0[var3 + 2], 0.0F, 1.0F) * 255.0F);
      return (float)(var4 << a(2996, 888323912756523620L ^ var1) | var5 << a(13917, 8966079968397250441L ^ var1) | var6);
   }

   private static void g(long var0) {
      Iterator var3 = n.iterator();
      boolean var2 = false;

      while (true) {
         if (var3.hasNext()) {
            class_10017 var4 = (class_10017)var3.next();
            if (var0 >= 1L) {
               if (var2) {
                  break;
               }

               var4.setData(L, null);
            }

            if (!var2) {
               continue;
            }
         }

         if (var0 > 0L) {
            n.clear();
         }
         break;
      }
   }

   public static void install(AfterglowModule var0, ModuleContext var1) {
      a = var0;
      W = var1;
   }

   public static void metric(String var0) {
      if (W != null) {
         W.metric(var0, var0.equals("drawn") ? (double)(++I) : (double)(++p));
      }
   }

   public static void uninstall() {
      long var0 = 77312196918833L;
      long var2 = var0 ^ 24698162316244L;
      int var4 = 0;

      try {
         b.releaseInstanceResources();
      } catch (Exception var10) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW);
      } catch (Exception var9) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_TRANSLUCENT);
      } catch (Exception var8) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_EMISSIVE);
      } catch (Exception var7) {
         var4++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE);
      } catch (Exception var6) {
         var4++;
      }

      D.clear();
      X.clear();
      z = null;
      g(var2);
      a = null;
      W = null;
      w = 0L;
      C = false;
      if (var4 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var19 = 125714005270352L;
      String[] var17 = new String[10];
      int var15 = 0;
      String var14 = " ¥öç\u0082®½\u000fpL,¬©,ëùt9Íý\u009f\f\u0094\u0010ç\u008d9Ù\u0006Cé®\u0016%ÆX\u0000\f\u0015'\u000eëF\u00065ç\u009e\u0004}Y\u0019Ù\\Åb\u0012\u0004Br\u001b\u00121¯Ëþ´\u009b©«\u0093S:+6\u000eieVQí\u0012Eìq+Ü\u001aeª\u001f\u0093\u001etæ¢k\u009dÑHÂ¾\u009bÌ\u0082\u001c\u009a0\u0004:\u009c\u0090Å\u001a¢s8]\u0093{c#?\u0019ýÂ×y\u0082\u001c\u0096ñ\":¸\u009f\u0010æ¤\u00adæÇó\u009b0\u0014/\u0017åê\u0091#C¡J\u001aiß\u008dã\u0098V8ìdÚñ\tÂ'_G\u0092\u000e¸\u0085È\u0014\u0017GmjÒÞ¥l";
      int var16 = " ¥öç\u0082®½\u000fpL,¬©,ëùt9Íý\u009f\f\u0094\u0010ç\u008d9Ù\u0006Cé®\u0016%ÆX\u0000\f\u0015'\u000eëF\u00065ç\u009e\u0004}Y\u0019Ù\\Åb\u0012\u0004Br\u001b\u00121¯Ëþ´\u009b©«\u0093S:+6\u000eieVQí\u0012Eìq+Ü\u001aeª\u001f\u0093\u001etæ¢k\u009dÑHÂ¾\u009bÌ\u0082\u001c\u009a0\u0004:\u009c\u0090Å\u001a¢s8]\u0093{c#?\u0019ýÂ×y\u0082\u001c\u0096ñ\":¸\u009f\u0010æ¤\u00adæÇó\u009b0\u0014/\u0017åê\u0091#C¡J\u001aiß\u008dã\u0098V8ìdÚñ\tÂ'_G\u0092\u000e¸\u0085È\u0014\u0017GmjÒÞ¥l"
         .length();
      char var13 = 7;
      int var25 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var25, var25 + var13);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label74: {
               char[] var30 = var10000.toCharArray();
               int var10003 = var30.length;
               int var18 = 0;
               var45 = var30;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var30;
                  var10004 = var18;
               } else {
                  var45 = var30;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var56 = var30;
                  var10004 = var18;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var18 % 7) {
                     case 0 -> 31;
                     case 1 -> 30;
                     case 2 -> 42;
                     case 3 -> 8;
                     case 4 -> 49;
                     case 5 -> 119;
                     default -> 113;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var45;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var56 = var45;
                     var10004 = var18;
                  }
               }
            }

            String var63 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var63;
                  if ((var25 += var13) >= var16) {
                     c = var17;
                     f = new String[10];
                     long[] var10 = new long[8];
                     int var7 = 0;
                     String var8 = "tÒ\u0096xÅ£?Ç\u0091ëDÈ\u008aD^?\u0091{\u0006Æ]\u0016vÓ\u0080Á\u001bü\"m»\u0003\n\u001fG\u009c\u001bø¤üQÖ\u0086üê¸â\u0014";
                     int var9 = "tÒ\u0096xÅ£?Ç\u0091ëDÈ\u008aD^?\u0091{\u0006Æ]\u0016vÓ\u0080Á\u001bü\"m»\u0003\n\u001fG\u009c\u001bø¤üQÖ\u0086üê¸â\u0014"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var37 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var37, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var37 = var7++;
                        long var51 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var68 = var51 ^ var19;
                           switch (var64) {
                              case 0:
                                 var27[var37] = var68;
                                 if (var6 >= var9) {
                                    i = var10;
                                    l = new Integer[8];
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "pJ\u0007 -ðöO\u0001X\u0016«\u0091J+\u0088";
                                    int var3 = "pJ\u0007 -ðöO\u0001X\u0016«\u0091J+\u0088".length();
                                    int var0 = 0;

                                    do {
                                       int var40 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var40 = var1++;
                                       var68 = (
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
                                       byte var66 = -1;
                                       var4[var40] = var68;
                                    } while (var0 < var3);

                                    m = var4;
                                    o = new Long[2];
                                    N = b(2026, var19 ^ 96852318168244488L);
                                    L = RenderStateDataKey.create(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                                       int var10000x = -2114945520 + -1716;
                                       int var10001x = 2114945520 + 30101;
                                       return "purxiy:afterglow";
                                    }));
                                    int var28 = 312470880 + (char)-24231;
                                    var37 = -312470880 + -((char)-14942);
                                    int var53 = (int)var19;
                                    A = class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("world.afterglow"));
                                    D = new Int2ObjectOpenHashMap();
                                    X = new Int2FloatOpenHashMap();
                                    b = new AfterglowPurxiyAfterglow();
                                    U = class_5819.method_43047();
                                    j = new Vector3f();
                                    t = -1.0F;
                                    y = new float[9];
                                    v = new float[9];
                                    n = Collections.newSetFromMap(new WeakHashMap<>());
                                    break label79;
                                 }
                                 break;
                              default:
                                 var27[var37] = var68;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "¦)|µ¾\u0099âHÖÝ\u000b.[+\u0086ö";
                                 var9 = "¦)|µ¾\u0099âHÖÝ\u000b.[+\u0086ö".length();
                                 var6 = 0;
                           }

                           int var39 = var6;
                           var6 += 8;
                           var11 = var8.substring(var39, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var37 = var7++;
                           var51 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var25);
                  break;
               default:
                  var17[var15++] = var63;
                  if ((var25 += var13) < var16) {
                     var13 = var14.charAt(var25);
                     continue label79;
                  }

                  var14 = "0XF\u008b\u009f\u0004Þí û";
                  var16 = "0XF\u008b\u009f\u0004Þí û".length();
                  var13 = 5;
                  var25 = -1;
            }

            var10000 = var14.substring(++var25, var25 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 4584) & 65535;
      if (f[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 147;
            case 1 -> 120;
            case 2 -> 71;
            case 3 -> 254;
            case 4 -> 4;
            case 5 -> 75;
            case 6 -> 166;
            case 7 -> 35;
            case 8 -> 122;
            case 9 -> 229;
            case 10 -> 33;
            case 11 -> 105;
            case 12 -> 188;
            case 13 -> 146;
            case 14 -> 101;
            case 15 -> 240;
            case 16 -> 213;
            case 17 -> 244;
            case 18 -> 251;
            case 19 -> 185;
            case 20 -> 129;
            case 21 -> 180;
            case 22 -> 84;
            case 23 -> 106;
            case 24 -> 189;
            case 25 -> 215;
            case 26 -> 154;
            case 27 -> 245;
            case 28 -> 61;
            case 29 -> 143;
            case 30 -> 91;
            case 31 -> 199;
            case 32 -> 172;
            case 33 -> 225;
            case 34 -> 248;
            case 35 -> 232;
            case 36 -> 27;
            case 37 -> 108;
            case 38 -> 1;
            case 39 -> 110;
            case 40 -> 163;
            case 41 -> 196;
            case 42 -> 3;
            case 43 -> 140;
            case 44 -> 6;
            case 45 -> 226;
            case 46 -> 92;
            case 47 -> 74;
            case 48 -> 107;
            case 49 -> 162;
            case 50 -> 12;
            case 51 -> 39;
            case 52 -> 144;
            case 53 -> 174;
            case 54 -> 216;
            case 55 -> 124;
            case 56 -> 136;
            case 57 -> 167;
            case 58 -> 164;
            case 59 -> 54;
            case 60 -> 94;
            case 61 -> 20;
            case 62 -> 178;
            case 63 -> 145;
            case 64 -> 66;
            case 65 -> 42;
            case 66 -> 197;
            case 67 -> 34;
            case 68 -> 56;
            case 69 -> 10;
            case 70 -> 252;
            case 71 -> 132;
            case 72 -> 142;
            case 73 -> 43;
            case 74 -> 169;
            case 75 -> 191;
            case 76 -> 30;
            case 77 -> 194;
            case 78 -> 15;
            case 79 -> 183;
            case 80 -> 220;
            case 81 -> 40;
            case 82 -> 137;
            case 83 -> 209;
            case 84 -> 127;
            case 85 -> 212;
            case 86 -> 119;
            case 87 -> 206;
            case 88 -> 179;
            case 89 -> 121;
            case 90 -> 83;
            case 91 -> 8;
            case 92 -> 153;
            case 93 -> 60;
            case 94 -> 85;
            case 95 -> 97;
            case 96 -> 148;
            case 97 -> 109;
            case 98 -> 227;
            case 99 -> 18;
            case 100 -> 116;
            case 101 -> 176;
            case 102 -> 93;
            case 103 -> 207;
            case 104 -> 170;
            case 105 -> 19;
            case 106 -> 126;
            case 107 -> 72;
            case 108 -> 152;
            case 109 -> 157;
            case 110 -> 21;
            case 111 -> 150;
            case 112 -> 139;
            case 113 -> 201;
            case 114 -> 128;
            case 115 -> 219;
            case 116 -> 86;
            case 117 -> 59;
            case 118 -> 184;
            case 119 -> 131;
            case 120 -> 50;
            case 121 -> 62;
            case 122 -> 231;
            case 123 -> 158;
            case 124 -> 102;
            case 125 -> 64;
            case 126 -> 79;
            case 127 -> 186;
            case 128 -> 44;
            case 129 -> 82;
            case 130 -> 253;
            case 131 -> 89;
            case 132 -> 24;
            case 133 -> 233;
            case 134 -> 246;
            case 135 -> 141;
            case 136 -> 234;
            case 137 -> 134;
            case 138 -> 200;
            case 139 -> 224;
            case 140 -> 237;
            case 141 -> 26;
            case 142 -> 41;
            case 143 -> 161;
            case 144 -> 9;
            case 145 -> 192;
            case 146 -> 11;
            case 147 -> 38;
            case 148 -> 78;
            case 149 -> 80;
            case 150 -> 14;
            case 151 -> 68;
            case 152 -> 65;
            case 153 -> 195;
            case 154 -> 235;
            case 155 -> 138;
            case 156 -> 51;
            case 157 -> 46;
            case 158 -> 57;
            case 159 -> 221;
            case 160 -> 67;
            case 161 -> 238;
            case 162 -> 13;
            case 163 -> 214;
            case 164 -> 29;
            case 165 -> 218;
            case 166 -> 182;
            case 167 -> 159;
            case 168 -> 249;
            case 169 -> 156;
            case 170 -> 165;
            case 171 -> 31;
            case 172 -> 111;
            case 173 -> 36;
            case 174 -> 5;
            case 175 -> 32;
            case 176 -> 113;
            case 177 -> 168;
            case 178 -> 155;
            case 179 -> 95;
            case 180 -> 241;
            case 181 -> 133;
            case 182 -> 49;
            case 183 -> 149;
            case 184 -> 223;
            case 185 -> 104;
            case 186 -> 228;
            case 187 -> 48;
            case 188 -> 112;
            case 189 -> 187;
            case 190 -> 52;
            case 191 -> 103;
            case 192 -> 117;
            case 193 -> 243;
            case 194 -> 70;
            case 195 -> 242;
            case 196 -> 204;
            case 197 -> 135;
            case 198 -> 81;
            case 199 -> 202;
            case 200 -> 47;
            case 201 -> 190;
            case 202 -> 77;
            case 203 -> 210;
            case 204 -> 58;
            case 205 -> 239;
            case 206 -> 69;
            case 207 -> 25;
            case 208 -> 247;
            case 209 -> 53;
            case 210 -> 55;
            case 211 -> 123;
            case 212 -> 175;
            case 213 -> 217;
            case 214 -> 76;
            case 215 -> 236;
            case 216 -> 23;
            case 217 -> 250;
            case 218 -> 2;
            case 219 -> 100;
            case 220 -> 181;
            case 221 -> 17;
            case 222 -> 73;
            case 223 -> 28;
            case 224 -> 88;
            case 225 -> 205;
            case 226 -> 7;
            case 227 -> 16;
            case 228 -> 208;
            case 229 -> 151;
            case 230 -> 211;
            case 231 -> 125;
            case 232 -> 130;
            case 233 -> 193;
            case 234 -> 118;
            case 235 -> 99;
            case 236 -> 98;
            case 237 -> 255;
            case 238 -> 222;
            case 239 -> 45;
            case 240 -> 63;
            case 241 -> 96;
            case 242 -> 160;
            case 243 -> 230;
            case 244 -> 173;
            case 245 -> 115;
            case 246 -> 114;
            case 247 -> 0;
            case 248 -> 171;
            case 249 -> 177;
            case 250 -> 198;
            case 251 -> 203;
            case 252 -> 37;
            case 253 -> 90;
            case 254 -> 22;
            default -> 87;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4613;
      if (l[var3] == null) {
         l[var3] = (int)(i[var3] ^ var1);
      }

      return l[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 31155) & 32767;
      if (o[var3] == null) {
         o[var3] = m[var3] ^ var1;
      }

      return o[var3];
   }
}
