package dev.purxiy.features.cape;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_1799;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_8685;
import net.minecraft.class_9334;
import net.minecraft.class_12079.class_10726;
import net.minecraft.class_12079.class_12081;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class CapePipeline2 {
   static final int t;
   private static final int k;
   private static final int E;
   private static final int sU;
   private static final int sp;
   private static final long a;
   static final int h;
   static final int z;
   private static final float q = 1.5F;
   private static final double p = 4096.0;
   public static final class_2960 J;
   public static final class_2960 l;
   private static final class_12081 v;
   private static final class_12081 sJ;
   private static final class_2960 s;
   private static final RenderPipeline W;
   private static final int S;
   private static final int sr;
   private static final int R;
   @Nullable
   private static CapePipeline2.Inner_w b;
   @Nullable
   private static CapePipeline2.Inner_w d;
   @Nullable
   private static GpuTexture sA;
   @Nullable
   private static GpuTexture e;
   @Nullable
   private static GpuTexture N;
   @Nullable
   private static GpuTextureView C;
   @Nullable
   private static GpuTextureView L;
   @Nullable
   private static GpuTextureView K;
   @Nullable
   private static class_12137 P;
   @Nullable
   private static GpuBuffer Z;
   @Nullable
   private static ByteBuffer f;
   private static int Y;
   private static boolean x;
   @Nullable
   private static String A;
   private static double j;
   private static long n;
   private static long c;
   private static long o;
   private static long Q;
   private static long G;
   private static long T;
   @Nullable
   private static CapeDesign r;
   private static long V;
   @Nullable
   private static CapeDesign D;
   private static long i;
   private static double y;
   private static float O;
   private static boolean B;
   @Nullable
   private static GpuQuery H;
   private static double sn;
   private static int I;
   private static long g;
   private static long u;
   private static long w;
   static CapeModule X;
   private static ModuleContext U;
   private static int M;
   private static int F;
   public static boolean m;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private CapePipeline2() {
   }

   public static class_8685 dress(class_8685 var0) {
      return X.enabled() ? wear(var0) : var0;
   }

   public static class_8685 wear(class_8685 var0) {
      long var1 = 86581452289363L;
      long var3 = var1 ^ 90815496620613L;
      if (!Y(var3)) {
         return var0;
      } else {
         c = System.nanoTime();
         class_12081 var5 = null;
         if (!X.F.enabled()) {
            var5 = var0.comp_1628() != null ? var0.comp_1628() : (var0.comp_1627() != null && var0.comp_1627() != v ? var0.comp_1627() : sJ);
         }

         return new class_8685(var0.comp_1626(), v, var5, var0.comp_1629(), var0.comp_1630());
      }
   }

   public static boolean wears(@Nullable class_8685 var0) {
      return var0 != null && var0.comp_1627() == v;
   }

   public static void chest(class_1799 var0) {
      if (!var0.method_7960() && var0.method_57826(class_9334.field_54197) && X.F.enabled()) {
         o = System.nanoTime();
      }
   }

   public static void frame() {
      long var0 = 53927417461766L;
      long var2 = var0 ^ 83700514271260L;
      V++;
      long var4 = System.nanoTime();
      float var6 = n == 0L ? 0.0F : Math.min((float)(var4 - n) / 1.0E9F, 0.1F);
      n = var4;
      CapeModule var7 = X;
      boolean var8 = var4 < i;
      if (!x && (var7.enabled() || var8)) {
         j = (j + (double)(var6 * var7.H.floatValue())) % 4096.0;
         boolean var9 = (float)(var4 - c) / 1.0E9F < 1.5F || var8;
         if (var9 && b != null && var4 - Q >= 15666666L) {
            x(var2);
         }
      }
   }

   public static void preview(@Nullable CapeDesign var0) {
      long var1 = 74674835944227L;
      long var3 = var1 ^ 69000410562361L;
      long var5 = var1 ^ 105333650246709L;
      D = var0;
      i = System.nanoTime() + 250000000L;
      c = System.nanoTime();
      if (Y(var5) && (G != V || showing() != r)) {
         G = -1L;
         x(var3);
      }
   }

   public static CapeDesign showing() {
      return D != null && System.nanoTime() < i ? D : X.selected();
   }

   @Nullable
   public static GpuTextureView swatches() {
      long var0 = 114667820948617L;
      long var10001 = var0 ^ 31436636755141L;
      int var2 = (int)((var0 ^ 31436636755141L) >>> 48);
      int var3 = (int)((var0 ^ 31436636755141L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      long var5 = (var0 ^ 17975565384263L) >>> 16;
      int var7 = (int)((var0 ^ 17975565384263L) << 48 >>> 48);
      long var8 = var0 ^ 128008805655455L;
      if (!Y(var8)) {
         return null;
      } else {
         if (T != V) {
            T = V;

            try {
               t(var5, (char)var7);
            } catch (RuntimeException var11) {
               X(var11, (short)var2, var3, var4);
               return null;
            }
         }

         return C;
      }
   }

   public static class_12137 swatchSampler() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
   }

   public static class_12137 sampler() {
      return P != null ? P : RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true);
   }

   public static void release() {
      class_310 var0 = class_310.method_1551();
      if (b != null || d != null) {
         var0.method_1531().method_4615(J);
         var0.method_1531().method_4615(l);
         b = null;
         d = null;
      }

      if (C != null) {
         C.close();
         sA.close();
         C = null;
         sA = null;
      }

      if (K != null) {
         K.close();
         N.close();
         K = null;
         N = null;
      }

      G = -1L;
   }

   private static boolean Y(long var0) {
      long var10001 = var0 ^ 115428167956314L;
      int var2 = (int)((var0 ^ 115428167956314L) >>> 48);
      int var3 = (int)((var0 ^ 115428167956314L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      long var5 = var0 ^ 134992270461851L;
      long var7 = var0 ^ 106710848746252L;
      long var9 = (var0 ^ 47566633101431L) >>> 16;
      int var11 = (int)((var0 ^ 47566633101431L) << 48 >>> 48);
      long var12 = var0 ^ 139159043312242L;
      long var14 = var0 ^ 101754445838697L;
      boolean var16 = false;
      if (x) {
         return false;
      } else if (b != null) {
         return true;
      } else {
         try {
            GpuDevice var17 = RenderSystem.getDevice();
            if (!var17.precompilePipeline(W).isValid()) {
               x = true;
               int var35 = -1910476320 + -1547;
               int var42 = 1910476320 + 13818;
               int var46 = (int)var0;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy cape: the cape shader did not compile; capes stay as they are");
               return false;
            } else {
               if (P == null) {
                  short var30 = 32610;
                  long var10002 = 6556909367197561285L ^ var0;
                  int var18 = Math.max(1, Math.min(16, var17.getMaxSupportedAnisotropy()));
                  P = var17.createSampler(
                     AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, var18, OptionalDouble.empty()
                  );
               }

               if (e == null) {
                  int var31 = -1910476320 + -28982;
                  int var36 = (int)var0;

                  try (InputStream var27 = resource("assets/purxiy/textures/cape/mark_sdf.png")) {
                     label86: {
                        class_1011 var19 = class_1011.method_4309(var27);

                        try {
                           e = var17.createTexture(() -> {
                              int var10000x = 62520390 - (char)-22124;
                              int var10001x = -62520390 - -((char)-24080);
                              int var10002x = (int)var14;
                              return "Purxiy cape mark";
                           }, 5, TextureFormat.RGBA8, var19.method_4307(), var19.method_4323(), 1, 1);
                           var17.createCommandEncoder().writeToTexture(e, var19);
                           if (false) {
                              break label86;
                           }

                           L = var17.createTextureView(e);
                        } catch (Throwable var24) {
                           if (var19 != null) {
                              try {
                                 var19.close();
                              } catch (Throwable var23) {
                                 var24.addSuppressed(var23);
                              }
                           }

                           throw var24;
                        }

                        if (var19 != null) {
                           var19.close();
                        }
                     }
                  }
               }

               if (N == null) {
                  p(var9, (char)var11, var17);
               }

               if (Z == null) {
                  short var29 = 9702;
                  var10001 = 7135465338062580557L ^ var0;
                  short var37 = 9702;
                  long var10003 = 7135465338062580557L ^ var0;
                  Y = Math.max(48, U(var5, 48, var17.getUniformOffsetAlignment()));
                  Supplier var33 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     int var10000x = -210236280 - -21786;
                     int var10001x = 210236280 - 28990;
                     int var10002x = (int)var12;
                     return "Purxiy cape";
                  });
                  var37 = 29343;
                  var10003 = 6853194593209383973L ^ var0;
                  short var10004 = 27669;
                  long var10005 = 1056620985660334766L ^ var0;
                  Z = var17.createBuffer(var33, 136, (long)(Y * 10));
                  short var34 = 24760;
                  long var39 = 1523239103905361408L ^ var0;
                  f = MemoryUtil.memAlloc(Y * 10);
               }

               class_310 var28 = class_310.method_1551();
               int var40 = -1910476320 + -1544;
               int var44 = 1910476320 + 8943;
               int var47 = (int)var0;
               b = new CapePipeline2.Inner_w("Purxiy cape", 1, 5, P);
               var40 = -1910476320 + -1562;
               var44 = 1910476320 + 634;
               var47 = (int)var0;
               d = new CapePipeline2.Inner_w("Purxiy cape glow", 2, 4, P);
               var28.method_1531().method_4616(J, b);
               var28.method_1531().method_4616(l, d);
               x(var7);
               return true;
            }
         } catch (Exception var26) {
            X(var26, (short)var2, var3, var4);
            x = true;
            return false;
         }
      }
   }
   private static void p(long var0, char var2, GpuDevice var3) {
      Throwable var34 = null;
      long var4 = var0 << 16 | (long)var2 << 48 >>> 48;
      long var6 = var4 ^ 55065915707288L;
      class_1011 var9 = null;
      byte var8 = 0;

      try {
         label207: {
            Optional var10 = class_310.method_1551().method_1478().method_14486(s);
            Object var10000 = null;
            if (var8 == 0) {
               if (!var10.isPresent()) {
                  break label207;
               }

               var10000 = var10.get();
            }

            InputStream var11 = ((class_3298)(Object)var10000).method_14482();

            try {
               var9 = class_1011.method_4309(var11);
               if (var8 != 0) {
                  break label207;
               }
            } catch (Throwable var19) {
               if (var8 == 0) {
                  label184: {
                     var10000 = var11;
                     if (var0 > 1L) {
                        if (var11 == null) {
                           throw var19;
                        }

                        try {
                           var10000 = var11;
                        } catch (Throwable var18) {
                           var10000 = var18;
                           boolean var10001 = false;
                           break label184;
                        }
                     }

                     try {
                        ((AutoCloseable)var10000).close();
                     } catch (Throwable var17) {
                        var10000 = var17;
                        boolean var36 = false;
                     }
                  }

                  Throwable var13 = (Throwable)(Object)var10000;
                  if (var13 != null && var13 != var19) {
                     var19.addSuppressed(var13);
                  }
               }

               throw var19;
            }

            var10000 = var11;
            if (var0 >= 1L) {
               if (var11 == null) {
                  break label207;
               }

               var10000 = var11;
            }

            ((AutoCloseable)var10000).close();
         }
      } catch (Exception var20) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn(a(1986234780 + (char)-1507, 1986365850 - (char)-5272, (int)var4), var20);
      }

      class_1011 var30;
      label172: {
         label209: {
            int var38;
            label170: {
               label169: {
                  label210: {
                     var30 = var9;
                     var38 = var8;
                     if (var2 > 0) {
                        if (var8 == 0) {
                           if (var9 != null) {
                              var30 = var9;
                              var38 = var8;
                              if (var0 < 0L) {
                                 break label170;
                              }

                              if (var8 != 0) {
                                 break label169;
                              }

                              if (var9.method_4307() * a(27916, 8132303081795423174L ^ var4) == var9.method_4323() * a(631, 7719769101362750649L ^ var4)) {
                                 break label210;
                              }
                           }

                           var30 = var9;
                        }

                        var38 = var8;
                     }

                     if (var2 >= 0) {
                        if (var38 == 0) {
                           if (var30 != null) {
                              var9.close();
                           }

                           var9 = new class_1011(a(24836, 2509855205419190211L ^ var4), a(3954, 3168787005884066224L ^ var4), true);
                           var30 = var9;
                        }

                        var38 = a(13204, 562524443435783498L ^ var4);
                     }

                     var30.method_4326(var38, 0, a(24220, 7049598909890738253L ^ var4), a(30265, 375393153228706040L ^ var4), -1);
                     if (var8 == 0) {
                        break label209;
                     }
                  }

                  var30 = var9;
               }

               var38 = var8;
            }

            if (var38 != 0) {
               break label172;
            }

            label150:
            if (var30.method_4307() != a(24836, 2509855205419190211L ^ var4)) {
               class_1011 var21 = new class_1011(a(24836, 2509855205419190211L ^ var4), a(3954, 3168787005884066224L ^ var4), true);
               int var23 = var9.method_4307() / a(24836, 2509855205419190211L ^ var4);
               int var12 = 0;

               label147: {
                  while (true) {
                     if (var12 < a(3954, 3168787005884066224L ^ var4)) {
                        byte var31 = var8;
                        if (var0 > 1L) {
                           if (var8 != 0) {
                              break;
                           }

                           var31 = 0;
                        }

                        int var25 = var31;

                        while (var25 < a(24836, 2509855205419190211L ^ var4)) {
                           var30 = var21;
                           var38 = var8;
                           if (var0 > 0L) {
                              if (var8 != 0) {
                                 break label147;
                              }

                              var38 = var25;
                           }

                           var21.method_61941(var38, var12, var9.method_61940(var25 * var23 + var23 / 2, var12 * var23 + var23 / 2));
                           var25++;
                           if (var8 != 0) {
                              break;
                           }
                        }

                        var12++;
                        if (var2 <= 0) {
                           break label150;
                        }

                        if (var8 == 0) {
                           continue;
                        }
                     }

                     if (var0 >= 1L) {
                        var9.close();
                     }
                     break;
                  }

                  var30 = var21;
               }

               var9 = var30;
            }
         }

         var30 = var9;
      }

      class_1011 var22 = var30;
      if (var2 > 0) {
         try {
            N = var3.createTexture(
               () -> a(2117960130 - (char)-19051, 2117960130 - (char)-24160, (int)var6),
               5,
               TextureFormat.RGBA8,
               a(24836, 2509855205419190211L ^ var4),
               a(3954, 3168787005884066224L ^ var4),
               1,
               1
            );
            var3.createCommandEncoder().writeToTexture(N, var22);
            if (var8 != 0) {
               return;
            }

            K = var3.createTextureView(N);
         } catch (Throwable var16) {
            if (var8 == 0) {
               label103: {
                  var30 = var22;
                  if (var2 >= 0) {
                     if (var22 == null) {
                        throw var16;
                     }

                     try {
                        var30 = var22;
                     } catch (Throwable var15) {
                        var34 = var15;
                        boolean var40 = false;
                        break label103;
                     }
                  }

                  try {
                     var30.close();
                     throw var16;
                  } catch (Throwable var14) {
                     var34 = var14;
                     boolean var41 = false;
                  }
               }

               Throwable var24 = var34;
               var16.addSuppressed(var24);
            }

            throw var16;
         }
      }

      var30 = var22;
      if (var2 > 0) {
         if (var22 == null) {
            return;
         }

         var30 = var22;
      }

      var30.close();
   }

   private static void x(long var0) {
      long var10001 = var0 ^ 42857938791346L;
      int var2 = (int)((var0 ^ 42857938791346L) >>> 48);
      int var3 = (int)((var0 ^ 42857938791346L) << 16 >>> 48);
      int var4 = (int)(var10001 << 32 >>> 32);
      long var5 = var0 ^ 34640312445298L;
      var10001 = var0 ^ 10955266786390L;
      int var7 = (int)((var0 ^ 10955266786390L) >>> 48);
      int var8 = (int)((var0 ^ 10955266786390L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var0 ^ 95278558331314L;
      boolean var13 = false;
      if (b != null && d != null && G != V) {
         G = V;
         Q = System.nanoTime();
         g++;

         try {
            CapeModule var14;
            CapeDesign var15;
            float var16;
            int var10000;
            label210: {
               var14 = X;
               var15 = showing();
               r = var15;
               var16 = (float)(y >= 0.0 ? y : j);
               if (var14.F.enabled()) {
                  float var57;
                  var10000 = (var57 = (float)(System.nanoTime() - o) / 1.0E9F - 1.5F) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
                  if (false) {
                     break label210;
                  }

                  if (var10000 < 0) {
                     var10000 = 1;
                     break label210;
                  }
               }

               var10000 = 0;
            }

            int var17 = var10000;
            float var18 = var14.e.floatValue();
            Std140Builder var19 = Std140Builder.intoBuffer(f.clear());
            int var20 = 0;

            do {
               short var45 = 13259;
               long var10002 = 8034627910524669558L ^ var0;
               if (var20 >= 9) {
                  break;
               }

               boolean var21 = var20 >= 5;
               CapePipeline2.Inner_w var22 = var21 ? d : b;
               int var23 = var21 ? var20 - 5 : var20;
               f.position(var20 * Y);
               var19.putVec4(var16, (float)var15.ordinal(), var21 ? 1.0F : 0.0F, var22.texel(var23))
                  .putVec4(0.0F, 0.0F, var17 != 0 ? 0.0F : 1.0F, 0.0F)
                  .putVec4(var18, 0.0F, 0.0F, 0.0F);
               var20++;
            } while (true);

            ByteBuffer var42 = f.position(0);
            short var46 = 13259;
            long var49 = 8034627910524669558L ^ var0;
            var42.limit(9 * Y);
            CommandEncoder var38 = RenderSystem.getDevice().createCommandEncoder();
            long var10004 = 8034627910524669558L ^ var0;
            var38.writeToBuffer(Z.slice(0L, (long)(9 * Y)), f);
            f.limit(f.capacity());
            Object var39 = null;

            try {
               int var40 = 0;

               do {
                  short var47 = 13259;
                  var49 = 8034627910524669558L ^ var0;
                  if (var40 >= 9) {
                     break;
                  }

                  boolean var41 = var40 >= 5;
                  CapePipeline2.Inner_w var24 = var41 ? d : b;
                  int var25 = var41 ? var40 - 5 : var40;
                  RenderPass var26 = var38.createRenderPass(() -> {
                     int var10000x = 1402973280 - 15026;
                     int var10001x = -1402973280 - -16022;
                     int var10002x = (int)var5;
                     return "Purxiy cape";
                  }, var24.a[var25], OptionalInt.of(0));

                  try {
                     var26.setPipeline(W);
                     int var51 = 1834980 - 9993;
                     int var56 = (int)var0;
                     var26.setUniform("PurxiyCape", Z.slice((long)(var40 * Y), b(21558, 8618289288639765218L ^ var0)));
                     R(var10, var26);
                     if (false) {
                        continue;
                     }

                     short var52 = 435;
                     long var55 = 4308131959160847383L ^ var0;
                     var26.draw(0, 6);
                     var10000 = 1834980 - 10009;
                     int var48 = 1834980 - 23983;
                     int var53 = (int)var0;
                     metric("drawn");
                  } catch (Throwable var35) {
                     if (var26 != null) {
                        try {
                           var26.close();
                        } catch (Throwable var34) {
                           var35.addSuppressed(var34);
                        }
                     }

                     throw var35;
                  }

                  if (var26 != null) {
                     var26.close();
                  }

                  var40++;
               } while (true);
            } finally {
               if (var39 != null) {
                  var38.timerQueryEnd((GpuQuery)var39);
                  H = (GpuQuery)var39;
               }
            }

            A = null;
         } catch (RuntimeException var37) {
            X(var37, (short)var7, var8, var9);
         }
      }
   }

   private static void t(long param0, char param2) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryWithResourcesProcessor.makeTryWithResourceJ11(TryWithResourcesProcessor.java:168)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:39)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:45)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:45)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:45)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:45)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.enhanceTryStats(TryHelper.java:12)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:333)
      //
      // Bytecode:
      // 000: lload 0
      // 001: bipush 16
      // 003: lshl
      // 004: iload 2
      // 005: i2l
      // 006: bipush 48
      // 008: lshl
      // 009: bipush 48
      // 00b: lushr
      // 00c: lor
      // 00d: lstore 3
      // 00e: lload 3
      // 00f: dup2
      // 010: ldc2_w 48133247786560
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 91943823977318
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 34889747061987
      // 021: lxor
      // 022: lstore 9
      // 024: pop2
      // 025: bipush 0
      // 026: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 029: astore 12
      // 02b: istore 11
      // 02d: invokestatic dev/purxiy/features/cape/CapeDesign.values ()[Ldev/purxiy/features/cape/CapeDesign;
      // 030: arraylength
      // 031: istore 13
      // 033: iload 11
      // 035: ifne 07c
      // 038: getstatic dev/purxiy/features/cape/q.sA Lcom/mojang/blaze3d/textures/GpuTexture;
      // 03b: iload 2
      // 03c: iflt 079
      // 03f: ifnonnull 089
      // 042: aload 12
      // 044: lload 9
      // 046: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/features/cape/q.c (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 04b: sipush 28661
      // 04e: ldc2_w 6723601582587164814
      // 051: lload 3
      // 052: lxor
      // 053: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 056: getstatic com/mojang/blaze3d/textures/TextureFormat.RGBA8 Lcom/mojang/blaze3d/textures/TextureFormat;
      // 059: sipush 24859
      // 05c: ldc2_w 2363411809943402081
      // 05f: lload 3
      // 060: lxor
      // 061: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 064: iload 13
      // 066: imul
      // 067: sipush 7469
      // 06a: ldc2_w 941732818451712587
      // 06d: lload 3
      // 06e: lxor
      // 06f: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 072: bipush 1
      // 073: bipush 1
      // 074: invokeinterface com/mojang/blaze3d/systems/GpuDevice.createTexture (Ljava/util/function/Supplier;ILcom/mojang/blaze3d/textures/TextureFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture; 8
      // 079: putstatic dev/purxiy/features/cape/q.sA Lcom/mojang/blaze3d/textures/GpuTexture;
      // 07c: aload 12
      // 07e: getstatic dev/purxiy/features/cape/q.sA Lcom/mojang/blaze3d/textures/GpuTexture;
      // 081: invokeinterface com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;)Lcom/mojang/blaze3d/textures/GpuTextureView; 2
      // 086: putstatic dev/purxiy/features/cape/q.C Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 089: getstatic dev/purxiy/features/cape/q.y D
      // 08c: iload 11
      // 08e: ifne 099
      // 091: dconst_0
      // 092: dcmpl
      // 093: iflt 09c
      // 096: getstatic dev/purxiy/features/cape/q.y D
      // 099: goto 09f
      // 09c: getstatic dev/purxiy/features/cape/q.j D
      // 09f: d2f
      // 0a0: fstore 14
      // 0a2: sipush 15503
      // 0a5: ldc2_w 4181860234867043314
      // 0a8: lload 3
      // 0a9: lxor
      // 0aa: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 0ad: istore 15
      // 0af: getstatic dev/purxiy/features/cape/q.f Ljava/nio/ByteBuffer;
      // 0b2: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/ByteBuffer;
      // 0b5: invokestatic com/mojang/blaze3d/buffers/Std140Builder.intoBuffer (Ljava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0b8: astore 16
      // 0ba: getstatic dev/purxiy/features/cape/q.f Ljava/nio/ByteBuffer;
      // 0bd: iload 15
      // 0bf: getstatic dev/purxiy/features/cape/q.Y I
      // 0c2: imul
      // 0c3: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/ByteBuffer;
      // 0c6: pop
      // 0c7: aload 16
      // 0c9: fload 14
      // 0cb: fconst_0
      // 0cc: fconst_0
      // 0cd: ldc_w 0.078125
      // 0d0: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec4 (FFFF)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0d3: iload 13
      // 0d5: i2f
      // 0d6: iload 13
      // 0d8: i2f
      // 0d9: fconst_1
      // 0da: fconst_0
      // 0db: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec4 (FFFF)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0de: getstatic dev/purxiy/features/cape/q.X Ldev/purxiy/features/cape/CapeModule;
      // 0e1: getfield dev/purxiy/features/cape/CapeModule.e Ldev/purxiy/d/d/e;
      // 0e4: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 0e7: fconst_0
      // 0e8: fconst_0
      // 0e9: fconst_0
      // 0ea: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec4 (FFFF)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0ed: pop
      // 0ee: getstatic dev/purxiy/features/cape/q.f Ljava/nio/ByteBuffer;
      // 0f1: iload 15
      // 0f3: getstatic dev/purxiy/features/cape/q.Y I
      // 0f6: imul
      // 0f7: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/ByteBuffer;
      // 0fa: iload 15
      // 0fc: getstatic dev/purxiy/features/cape/q.Y I
      // 0ff: imul
      // 100: sipush 31891
      // 103: ldc2_w 3381573937925270524
      // 106: lload 3
      // 107: lxor
      // 108: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 10b: iadd
      // 10c: invokevirtual java/nio/ByteBuffer.limit (I)Ljava/nio/ByteBuffer;
      // 10f: pop
      // 110: aload 12
      // 112: invokeinterface com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder; 1
      // 117: astore 17
      // 119: aload 17
      // 11b: getstatic dev/purxiy/features/cape/q.Z Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 11e: iload 15
      // 120: getstatic dev/purxiy/features/cape/q.Y I
      // 123: imul
      // 124: i2l
      // 125: sipush 25651
      // 128: ldc2_w 4746528013902479410
      // 12b: lload 3
      // 12c: lxor
      // 12d: invokestatic dev/purxiy/features/cape/q.b (IJ)J
      // 130: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice (JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 133: getstatic dev/purxiy/features/cape/q.f Ljava/nio/ByteBuffer;
      // 136: invokeinterface com/mojang/blaze3d/systems/CommandEncoder.writeToBuffer (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Ljava/nio/ByteBuffer;)V 3
      // 13b: getstatic dev/purxiy/features/cape/q.f Ljava/nio/ByteBuffer;
      // 13e: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/ByteBuffer;
      // 141: pop
      // 142: aload 17
      // 144: lload 5
      // 146: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/features/cape/q.E (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 14b: getstatic dev/purxiy/features/cape/q.C Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 14e: bipush 0
      // 14f: invokestatic java/util/OptionalInt.of (I)Ljava/util/OptionalInt;
      // 152: invokeinterface com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;)Lcom/mojang/blaze3d/systems/RenderPass; 4
      // 157: astore 18
      // 159: aload 18
      // 15b: getstatic dev/purxiy/features/cape/q.W Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 15e: invokeinterface com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V 2
      // 163: lload 0
      // 164: lconst_1
      // 165: lcmp
      // 166: ifle 1df
      // 169: iload 11
      // 16b: ifne 1eb
      // 16e: aload 18
      // 170: lload 0
      // 171: lconst_1
      // 172: lcmp
      // 173: ifle 1e6
      // 176: ldc_w -1837863540
      // 179: sipush -17548
      // 17c: i2c
      // 17d: ineg
      // 17e: iadd
      // 17f: ldc_w 1837863540
      // 182: sipush -6904
      // 185: i2c
      // 186: iadd
      // 187: lload 3
      // 188: l2i
      // 189: invokestatic dev/purxiy/features/cape/q.a (III)Ljava/lang/String;
      // 18c: getstatic dev/purxiy/features/cape/q.Z Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 18f: iload 15
      // 191: getstatic dev/purxiy/features/cape/q.Y I
      // 194: imul
      // 195: i2l
      // 196: sipush 21558
      // 199: ldc2_w 8618294616841859126
      // 19c: lload 3
      // 19d: lxor
      // 19e: invokestatic dev/purxiy/features/cape/q.b (IJ)J
      // 1a1: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice (JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1a4: invokeinterface com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V 3
      // 1a9: ldc_w -1837863540
      // 1ac: sipush -17547
      // 1af: i2c
      // 1b0: ineg
      // 1b1: iadd
      // 1b2: lload 7
      // 1b4: aload 18
      // 1b6: invokestatic dev/purxiy/features/cape/q.R (JLcom/mojang/blaze3d/systems/RenderPass;)V
      // 1b9: ldc_w 1837863540
      // 1bc: sipush -21908
      // 1bf: i2c
      // 1c0: iadd
      // 1c1: lload 3
      // 1c2: l2i
      // 1c3: aload 18
      // 1c5: bipush 0
      // 1c6: iload 13
      // 1c8: sipush 30887
      // 1cb: ldc2_w 8129070104866631647
      // 1ce: lload 3
      // 1cf: lxor
      // 1d0: invokestatic dev/purxiy/features/cape/q.a (IJ)I
      // 1d3: imul
      // 1d4: invokeinterface com/mojang/blaze3d/systems/RenderPass.draw (II)V 3
      // 1d9: invokestatic dev/purxiy/features/cape/q.a (III)Ljava/lang/String;
      // 1dc: invokestatic dev/purxiy/features/cape/q.metric (Ljava/lang/String;)V
      // 1df: aload 18
      // 1e1: ifnull 216
      // 1e4: aload 18
      // 1e6: invokeinterface com/mojang/blaze3d/systems/RenderPass.close ()V 1
      // 1eb: goto 216
      // 1ee: astore 19
      // 1f0: iload 11
      // 1f2: ifne 207
      // 1f5: aload 18
      // 1f7: lload 0
      // 1f8: lconst_1
      // 1f9: lcmp
      // 1fa: iflt 202
      // 1fd: ifnull 213
      // 200: aload 18
      // 202: invokeinterface com/mojang/blaze3d/systems/RenderPass.close ()V 1
      // 207: goto 213
      // 20a: astore 20
      // 20c: aload 19
      // 20e: aload 20
      // 210: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 213: aload 19
      // 215: athrow
      // 216: return
   }

   private static void R(long var0, RenderPass var2) {
      var2.bindTexture("MarkSampler", L, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
      var2.bindTexture("ElytraSampler", K, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
   }

   private static int U(long var0, int var2, int var3) {
      boolean var4 = false;
      int var10000 = var3;
      int var10001 = 0;
      if (var0 > 1L) {
         if (true) {
            var10001 = 1;
            if (var0 >= 1L) {
               if (var3 <= 1) {
                  return var2;
               }

               var10000 = var2 + var3 - 1;
               var10001 = var3;
            }

            var10000 /= var10001;
         }

         var10001 = var3;
      }

      return var10000 * var10001;
   }

   private static void X(Exception var0, short var1, int var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      String var7 = var0.toString();
      if (true) {
         String var10000 = var7;
         if (var2 > 0) {
            if (var7.equals(A)) {
               return;
            }

            var10000 = var7;
         }

         A = var10000;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(-1194178770 - -((char)-27292), -1194178770 - -25371, (int)var4), var0);
   }

   @Nullable
   private static GpuQuery W(char var0, short var1, int var2, CommandEncoder var3) {
      long var4 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
      boolean var6 = false;
      if (H != null) {
         int var10000;
         label31: {
            OptionalLong var7 = H.getValue();
            var10000 = 0;
            if (var1 >= 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  H.close();
                  H = null;
                  sn = sn + (double)var7.getAsLong() / 1000000.0;
               }

               var10000 = I + 1;
               if (var1 <= 0) {
                  break label31;
               }

               I = var10000;
            }

            if (var10000 != a(12831, 6272177947124179987L ^ var4)) {
               return var3.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(-1540596780 - -6030, 1540596780 + 16505, (int)var4),
                  String.format(Locale.ROOT, a(-1540596780 - -6038, -1540596780 + -22562, (int)var4), sn / (double)I),
                  showing().E
               );
            sn = 0.0;
            var10000 = 0;
         }

         I = var10000;
      }

      return var3.timerQueryBegin();
   }

   public static float devOrbit() {
      return O;
   }

   static InputStream resource(String var0) throws IOException {
      return U.resource(var0);
   }

   public static void install(CapeModule var0, ModuleContext var1) {
      X = var0;
      U = var1;
   }

   public static void metric(String var0) {
      if (U != null) {
         U.metric(var0, var0.equals("drawn") ? (double)(++M) : (double)(++F));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         if (W != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(W);
         }
      } catch (Exception var232) {
         var2++;
      } finally {
         ;
      }

      try {
         if (C != null) {
            C.close();
         }
      } catch (Exception var230) {
         var2++;
      } finally {
         C = null;
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var228) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (K != null) {
            K.close();
         }
      } catch (Exception var226) {
         var2++;
      } finally {
         K = null;
      }

      try {
         if (H != null) {
            H.close();
         }
      } catch (Exception var224) {
         var2++;
      } finally {
         H = null;
      }

      try {
         if (Z != null) {
            Z.close();
         }
      } catch (Exception var222) {
         var2++;
      } finally {
         Z = null;
      }

      try {
         if (sA != null) {
            sA.close();
         }
      } catch (Exception var220) {
         var2++;
      } finally {
         sA = null;
      }

      try {
         if (e != null) {
            e.close();
         }
      } catch (Exception var218) {
         var2++;
      } finally {
         e = null;
      }

      try {
         if (N != null) {
            N.close();
         }
      } catch (Exception var216) {
         var2++;
      } finally {
         N = null;
      }

      try {
         if (f != null) {
            MemoryUtil.memFree(f);
         }
      } catch (Exception var214) {
         var2++;
      } finally {
         f = null;
      }

      release();
      if (P != null) {
         P.close();
         P = null;
      }

      D = null;
      X = null;
      U = null;
      n = 0L;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var19 = 130127694222603L;
      String[] var17 = new String[29];
      int var15 = 0;
      String var14 = "UG´¢:'Þ¥\u0007\u0098q\u0083éW3&ÄK_(\u0019f¦\u0092MèH\u0000\u0081È¢\rò\u001dÂôýd\bP\rÊ:wT9ãäqs¤÷.\u001fJ\u008b7yw¿)ß<ÝØ¡\u009a\u0014\u0001å9rªJ\u001aN¸\b¿ro*Ìõ¶\u0001¡IµÕ\u000fýZ\u0091·º8Æfp@Û(êe¡É¸±)YÙãu\u001e\u0017\u0089Ã9ZXÄ ÅrBÊÒø\u0005v¿g\u008e\n\u001aÊ\u0091Q£º³\u007foÉ²#Í\u0007¾¶ZI¸j\u0095Ö<'ñ_°\rIÈ\u009d¾R\u0085i°\u001a\u000bÝ¿á\u0014Ìc\u0091ý¢x|\u0016©\u009d/(\u0096\u001a\u0082Í^\u0019dü\u000bÅ-\u000e±k\u0098u\u0002a{\u008d\u0004`©S/\t(\u0099Z)ßI\u0014\u0092À\u0010Ù\u009a3Âö\u009föêø\u0002\u0005ÛÇ\u007f0\u001a\u0005©=\u009cÞu\n\u0015\u0092ªÃÅ¿óìF\u0095\r\u0013AÖ\u008f;£Dt¿\u0093i¬w\u0012wræßL<¡\u009e\u0012\u008cX\nnEQ^.b\u0014È-\u00114²A~1éy'´\u0097\u0089¢¿ZWä5%c\u008fd`\u001cË«`SSpë.7°±\u0089S\u0014ùºéN\u0092º\u009bwe\u0094\u0004ã\u009aY{8\u0013Y\u001fXzä\u0093\u0001zò.öÔ\u0090è¶÷\u008eg\u008bBüëSö1-ïxq\u0080#RÁ\t+®:ÏÓ\u009e\u0090\u001bç\u001d\u000eÜ\\cÀ\u0098\u0081\fè\u001d\u0019ÍÃîú\u0003óß\u0018ÅlDJÐÝoç\u0085K\u000bdO\u0084x\u0000È(\u0000#_~\t$lÙXíhZ^\u0000\t\u0085¯í kg\u008a¿\u001a\u0010\u0011i*¼ÕP\u0092\u0013t=\u0094<ÿ\u008ea\u0094\u0004ÿym\u0090D\u0010\u0089\n ÑÓ\u0012cd3\u0096çò¹>Ë¢áÔ\u008aþ#\u0006\b\u008eÅ0nÃö\u0015`\u0003Cg\u0093-ËÜÞ >*\u0085¿k\rá\u00928<ÎÛLÎF\u0098\u009cdÌ \u001c×³pajÁ\u000b=³\u0011b\u0088â\tMî\u0092|";
      int var16 = "UG´¢:'Þ¥\u0007\u0098q\u0083éW3&ÄK_(\u0019f¦\u0092MèH\u0000\u0081È¢\rò\u001dÂôýd\bP\rÊ:wT9ãäqs¤÷.\u001fJ\u008b7yw¿)ß<ÝØ¡\u009a\u0014\u0001å9rªJ\u001aN¸\b¿ro*Ìõ¶\u0001¡IµÕ\u000fýZ\u0091·º8Æfp@Û(êe¡É¸±)YÙãu\u001e\u0017\u0089Ã9ZXÄ ÅrBÊÒø\u0005v¿g\u008e\n\u001aÊ\u0091Q£º³\u007foÉ²#Í\u0007¾¶ZI¸j\u0095Ö<'ñ_°\rIÈ\u009d¾R\u0085i°\u001a\u000bÝ¿á\u0014Ìc\u0091ý¢x|\u0016©\u009d/(\u0096\u001a\u0082Í^\u0019dü\u000bÅ-\u000e±k\u0098u\u0002a{\u008d\u0004`©S/\t(\u0099Z)ßI\u0014\u0092À\u0010Ù\u009a3Âö\u009föêø\u0002\u0005ÛÇ\u007f0\u001a\u0005©=\u009cÞu\n\u0015\u0092ªÃÅ¿óìF\u0095\r\u0013AÖ\u008f;£Dt¿\u0093i¬w\u0012wræßL<¡\u009e\u0012\u008cX\nnEQ^.b\u0014È-\u00114²A~1éy'´\u0097\u0089¢¿ZWä5%c\u008fd`\u001cË«`SSpë.7°±\u0089S\u0014ùºéN\u0092º\u009bwe\u0094\u0004ã\u009aY{8\u0013Y\u001fXzä\u0093\u0001zò.öÔ\u0090è¶÷\u008eg\u008bBüëSö1-ïxq\u0080#RÁ\t+®:ÏÓ\u009e\u0090\u001bç\u001d\u000eÜ\\cÀ\u0098\u0081\fè\u001d\u0019ÍÃîú\u0003óß\u0018ÅlDJÐÝoç\u0085K\u000bdO\u0084x\u0000È(\u0000#_~\t$lÙXíhZ^\u0000\t\u0085¯í kg\u008a¿\u001a\u0010\u0011i*¼ÕP\u0092\u0013t=\u0094<ÿ\u008ea\u0094\u0004ÿym\u0090D\u0010\u0089\n ÑÓ\u0012cd3\u0096çò¹>Ë¢áÔ\u008aþ#\u0006\b\u008eÅ0nÃö\u0015`\u0003Cg\u0093-ËÜÞ >*\u0085¿k\rá\u00928<ÎÛLÎF\u0098\u009cdÌ \u001c×³pajÁ\u000b=³\u0011b\u0088â\tMî\u0092|"
         .length();
      char var13 = '(';
      int var23 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var23, var23 + var13);
         int var10001 = -1;

         while (true) {
            char[] var77;
            label74: {
               char[] var45 = var10000.toCharArray();
               int var10003 = var45.length;
               int var18 = 0;
               var77 = var45;
               int _vf_len_1 = var10003;
               char[] var97;
               int var10004;
               if (var10003 <= 1) {
                  var97 = var45;
                  var10004 = var18;
               } else {
                  var77 = var45;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var97 = var45;
                  var10004 = var18;
               }

               while (true) {
                  var97[var10004] = (char)(var97[var10004] ^ switch (var18 % 7) {
                     case 0 -> 104;
                     case 1 -> 107;
                     case 2 -> 45;
                     case 3 -> 95;
                     case 4 -> 96;
                     case 5 -> 34;
                     default -> 64;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var97 = var77;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var97 = var77;
                     var10004 = var18;
                  }
               }
            }

            String var104 = new String(var77).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var104;
                  if ((var23 += var13) >= var16) {
                     ab = var17;
                     bb = new String[29];
                     long[] var10 = new long[31];
                     int var7 = 0;
                     String var8 = "\u0006\u0081\u009dªgNÖÈJbð\u009e·\u0089\u009eÀøÀCyËË\u0005éöÅé\u0003¤ZWn\u0005²\u001ffB)\u0092\u0084ù'H\u0097\\°\u0018\t·JF\u0011TÑ\u008e©\u008c\u0093ãE\u0011ñëú«¯Õ/ÿý\u0096°\u000fLõ\n÷£\b¹\u001aÖy\u0099Ça\u0084\u0017\u009ciû&\u0085¥f\u0093ÓE\u001aS\u009eUyC\u0007å=\u000fÑ£\u0016d\u0000¡\u0089ÓÄÚ¸£\u001cüÚÚÓ]\t\u008c9ö¼é6Ò\u0085$ü\u009dûîþ-\u008bGj øÂ\t£\u009c\u001c\u0086©Æk/àÌï\u001b¸³ç\u008ebº?\u0096¹ß\b\u009f\u001f\u001bÈ\u007fÔw\u001b\u0007\u0007+¹¯ ö\u0093üåØ>þNÙ\u0001Å%\u009cÑZvÊ\n©wÁ`\u001d\u0015\u0017ê¶Se\u0000¤ ÛÕ\u0003\u0010×6p\u009b2Í\u008ag\u0089Ð";
                     int var9 = "\u0006\u0081\u009dªgNÖÈJbð\u009e·\u0089\u009eÀøÀCyËË\u0005éöÅé\u0003¤ZWn\u0005²\u001ffB)\u0092\u0084ù'H\u0097\\°\u0018\t·JF\u0011TÑ\u008e©\u008c\u0093ãE\u0011ñëú«¯Õ/ÿý\u0096°\u000fLõ\n÷£\b¹\u001aÖy\u0099Ça\u0084\u0017\u009ciû&\u0085¥f\u0093ÓE\u001aS\u009eUyC\u0007å=\u000fÑ£\u0016d\u0000¡\u0089ÓÄÚ¸£\u001cüÚÚÓ]\t\u008c9ö¼é6Ò\u0085$ü\u009dûîþ-\u008bGj øÂ\t£\u009c\u001c\u0086©Æk/àÌï\u001b¸³ç\u008ebº?\u0096¹ß\b\u009f\u001f\u001bÈ\u007fÔw\u001b\u0007\u0007+¹¯ ö\u0093üåØ>þNÙ\u0001Å%\u009cÑZvÊ\n©wÁ`\u001d\u0015\u0017ê¶Se\u0000¤ ÛÕ\u0003\u0010×6p\u009b2Í\u008ag\u0089Ð"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var52 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var52, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var10;
                        var52 = var7++;
                        long var83 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var105 = -1;

                        while (true) {
                           long var117 = var83 ^ var19;
                           switch (var105) {
                              case 0:
                                 var25[var52] = var117;
                                 if (var6 >= var9) {
                                    cb = var10;
                                    db = new Integer[31];
                                    short var26 = 22775;
                                    t = 16;
                                    short var27 = 24650;
                                    E = 512;
                                    short var28 = 28078;
                                    z = 205;
                                    short var29 = 28160;
                                    k = 1024;
                                    short var30 = 31470;
                                    h = 128;
                                    short var31 = 20233;
                                    S = 9;
                                    short var32 = 30818;
                                    sp = 4;
                                    short var33 = 10326;
                                    sU = 5;
                                    short var34 = 23560;
                                    sr = 10;
                                    short var35 = 29430;
                                    R = 48;
                                    long[] var4 = new long[3];
                                    int var1 = 0;
                                    String var2 = "w\u009a[\u0000\rô\u0003ÃAß\u0000^Bh3Ç\u0010Ç¾\u0087r\u001e\u0004p";
                                    int var3 = "w\u009a[\u0000\rô\u0003ÃAß\u0000^Bh3Ç\u0010Ç¾\u0087r\u001e\u0004p".length();
                                    int var0 = 0;

                                    do {
                                       int var65 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var65, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var65 = var1++;
                                       var117 = (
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
                                       byte var107 = -1;
                                       var4[var65] = var117;
                                    } while (var0 < var3);

                                    eb = var4;
                                    fb = new Long[3];
                                    a = b(925, var19 ^ 1209144513929434202L);
                                    int var36 = 1224849150 + (char)-13606;
                                    var52 = 1224980220 - (char)-9751;
                                    int var85 = (int)var19;
                                    J = dev.purxiy.loader.fabric.bridge.RenderBridge.id("cape/live");
                                    int var37 = 1224849150 + (char)-13627;
                                    var52 = 1224849150 + (char)-8647;
                                    int var86 = (int)var19;
                                    l = dev.purxiy.loader.fabric.bridge.RenderBridge.id("cape/glow");
                                    int var87 = 1224849150 + (char)-13605;
                                    int var108 = -1224849150 + -((char)-5847);
                                    int var119 = (int)var19;
                                    v = new class_10726(dev.purxiy.loader.fabric.bridge.RenderBridge.id("cape"), J);
                                    int var88 = 1224849150 + (char)-13628;
                                    int var109 = 1224980220 - (char)-11;
                                    int var120 = (int)var19;
                                    sJ = new class_10726(class_2960.method_60656("entity/equipment/wings/elytra"));
                                    s = sJ.comp_3627();
                                    Builder var38 = RenderPipeline.builder(new Snippet[0]);
                                    var52 = 1224849150 + (char)-13614;
                                    int var89 = -1224980220 - -((char)-10774);
                                    int var110 = (int)var19;
                                    Builder var39 = var38.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/cape"));
                                    var52 = 1224849150 + (char)-13623;
                                    int var90 = -1224849150 + -((char)-5860);
                                    int var111 = (int)var19;
                                    Builder var40 = var39.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cape"));
                                    var52 = 1224849150 + (char)-13626;
                                    int var91 = 1224849150 + (char)-4936;
                                    int var112 = (int)var19;
                                    Builder var41 = var40.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/cape"));
                                    var52 = 1224849150 + (char)-13620;
                                    int var92 = -1224849150 + -((char)-13968);
                                    int var113 = (int)var19;
                                    Builder var42 = var41.withUniform("PurxiyCape", class_10789.field_60031);
                                    var52 = 1224849150 + (char)-13608;
                                    int var93 = 1224849150 + (char)-3934;
                                    int var114 = (int)var19;
                                    Builder var43 = var42.withSampler("MarkSampler");
                                    var52 = 1224849150 + (char)-13610;
                                    int var94 = 1224849150 + (char)-4464;
                                    int var115 = (int)var19;
                                    W = var43.withSampler("ElytraSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    G = -1L;
                                    T = -1L;
                                    y = -1.0;
                                    break label79;
                                 }
                                 break;
                              default:
                                 var25[var52] = var117;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "¤ØØ\u007f¥\u0098\u0086øìØ\u0086\u0017!\u0005<V";
                                 var9 = "¤ØØ\u007f¥\u0098\u0086øìØ\u0086\u0017!\u0005<V".length();
                                 var6 = 0;
                           }

                           int var54 = var6;
                           var6 += 8;
                           var11 = var8.substring(var54, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var10;
                           var52 = var7++;
                           var83 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var105 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var23);
                  break;
               default:
                  var17[var15++] = var104;
                  if ((var23 += var13) < var16) {
                     var13 = var14.charAt(var23);
                     continue label79;
                  }

                  var14 = "Xï\u0003lðJUR\u0092B\u000bë²uÇ>?ïþÛ\u0080a";
                  var16 = "Xï\u0003lðJUR\u0092B\u000bë²uÇ>?ïþÛ\u0080a".length();
                  var13 = '\n';
                  var23 = -1;
            }

            var10000 = var14.substring(++var23, var23 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -11046) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 1;
            case 1 -> 4;
            case 2 -> 92;
            case 3 -> 62;
            case 4 -> 237;
            case 5 -> 168;
            case 6 -> 244;
            case 7 -> 249;
            case 8 -> 103;
            case 9 -> 191;
            case 10 -> 100;
            case 11 -> 178;
            case 12 -> 189;
            case 13 -> 16;
            case 14 -> 184;
            case 15 -> 90;
            case 16 -> 80;
            case 17 -> 25;
            case 18 -> 66;
            case 19 -> 137;
            case 20 -> 164;
            case 21 -> 195;
            case 22 -> 212;
            case 23 -> 170;
            case 24 -> 187;
            case 25 -> 231;
            case 26 -> 255;
            case 27 -> 67;
            case 28 -> 163;
            case 29 -> 21;
            case 30 -> 180;
            case 31 -> 140;
            case 32 -> 58;
            case 33 -> 33;
            case 34 -> 125;
            case 35 -> 123;
            case 36 -> 60;
            case 37 -> 132;
            case 38 -> 234;
            case 39 -> 141;
            case 40 -> 134;
            case 41 -> 24;
            case 42 -> 227;
            case 43 -> 175;
            case 44 -> 222;
            case 45 -> 194;
            case 46 -> 177;
            case 47 -> 36;
            case 48 -> 57;
            case 49 -> 230;
            case 50 -> 37;
            case 51 -> 232;
            case 52 -> 221;
            case 53 -> 143;
            case 54 -> 26;
            case 55 -> 131;
            case 56 -> 181;
            case 57 -> 53;
            case 58 -> 88;
            case 59 -> 251;
            case 60 -> 51;
            case 61 -> 96;
            case 62 -> 98;
            case 63 -> 202;
            case 64 -> 245;
            case 65 -> 233;
            case 66 -> 0;
            case 67 -> 28;
            case 68 -> 229;
            case 69 -> 157;
            case 70 -> 174;
            case 71 -> 214;
            case 72 -> 38;
            case 73 -> 210;
            case 74 -> 74;
            case 75 -> 107;
            case 76 -> 142;
            case 77 -> 226;
            case 78 -> 94;
            case 79 -> 59;
            case 80 -> 248;
            case 81 -> 241;
            case 82 -> 201;
            case 83 -> 82;
            case 84 -> 46;
            case 85 -> 5;
            case 86 -> 147;
            case 87 -> 17;
            case 88 -> 207;
            case 89 -> 151;
            case 90 -> 22;
            case 91 -> 173;
            case 92 -> 179;
            case 93 -> 43;
            case 94 -> 158;
            case 95 -> 238;
            case 96 -> 64;
            case 97 -> 196;
            case 98 -> 188;
            case 99 -> 61;
            case 100 -> 78;
            case 101 -> 215;
            case 102 -> 9;
            case 103 -> 122;
            case 104 -> 101;
            case 105 -> 73;
            case 106 -> 108;
            case 107 -> 7;
            case 108 -> 197;
            case 109 -> 115;
            case 110 -> 252;
            case 111 -> 10;
            case 112 -> 220;
            case 113 -> 68;
            case 114 -> 148;
            case 115 -> 3;
            case 116 -> 127;
            case 117 -> 235;
            case 118 -> 156;
            case 119 -> 149;
            case 120 -> 228;
            case 121 -> 172;
            case 122 -> 111;
            case 123 -> 204;
            case 124 -> 76;
            case 125 -> 133;
            case 126 -> 11;
            case 127 -> 81;
            case 128 -> 219;
            case 129 -> 29;
            case 130 -> 193;
            case 131 -> 139;
            case 132 -> 121;
            case 133 -> 183;
            case 134 -> 155;
            case 135 -> 18;
            case 136 -> 128;
            case 137 -> 250;
            case 138 -> 70;
            case 139 -> 209;
            case 140 -> 6;
            case 141 -> 113;
            case 142 -> 239;
            case 143 -> 161;
            case 144 -> 129;
            case 145 -> 89;
            case 146 -> 15;
            case 147 -> 211;
            case 148 -> 14;
            case 149 -> 65;
            case 150 -> 253;
            case 151 -> 104;
            case 152 -> 213;
            case 153 -> 200;
            case 154 -> 86;
            case 155 -> 114;
            case 156 -> 2;
            case 157 -> 30;
            case 158 -> 116;
            case 159 -> 165;
            case 160 -> 192;
            case 161 -> 186;
            case 162 -> 19;
            case 163 -> 146;
            case 164 -> 69;
            case 165 -> 185;
            case 166 -> 236;
            case 167 -> 27;
            case 168 -> 199;
            case 169 -> 159;
            case 170 -> 32;
            case 171 -> 198;
            case 172 -> 225;
            case 173 -> 203;
            case 174 -> 34;
            case 175 -> 166;
            case 176 -> 240;
            case 177 -> 171;
            case 178 -> 75;
            case 179 -> 167;
            case 180 -> 162;
            case 181 -> 83;
            case 182 -> 71;
            case 183 -> 218;
            case 184 -> 242;
            case 185 -> 39;
            case 186 -> 91;
            case 187 -> 49;
            case 188 -> 243;
            case 189 -> 42;
            case 190 -> 216;
            case 191 -> 48;
            case 192 -> 20;
            case 193 -> 138;
            case 194 -> 176;
            case 195 -> 152;
            case 196 -> 136;
            case 197 -> 112;
            case 198 -> 93;
            case 199 -> 153;
            case 200 -> 150;
            case 201 -> 117;
            case 202 -> 135;
            case 203 -> 87;
            case 204 -> 118;
            case 205 -> 35;
            case 206 -> 55;
            case 207 -> 63;
            case 208 -> 47;
            case 209 -> 31;
            case 210 -> 106;
            case 211 -> 54;
            case 212 -> 217;
            case 213 -> 120;
            case 214 -> 99;
            case 215 -> 72;
            case 216 -> 40;
            case 217 -> 169;
            case 218 -> 109;
            case 219 -> 8;
            case 220 -> 52;
            case 221 -> 119;
            case 222 -> 154;
            case 223 -> 102;
            case 224 -> 105;
            case 225 -> 13;
            case 226 -> 130;
            case 227 -> 160;
            case 228 -> 206;
            case 229 -> 44;
            case 230 -> 56;
            case 231 -> 97;
            case 232 -> 23;
            case 233 -> 205;
            case 234 -> 145;
            case 235 -> 79;
            case 236 -> 41;
            case 237 -> 95;
            case 238 -> 77;
            case 239 -> 84;
            case 240 -> 126;
            case 241 -> 110;
            case 242 -> 247;
            case 243 -> 50;
            case 244 -> 124;
            case 245 -> 246;
            case 246 -> 224;
            case 247 -> 182;
            case 248 -> 85;
            case 249 -> 208;
            case 250 -> 12;
            case 251 -> 223;
            case 252 -> 144;
            case 253 -> 254;
            case 254 -> 190;
            default -> 45;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12708;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 718) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }

   private static final class Inner_w extends class_1044 {
      final GpuTextureView[] a;
      private final int C;

      Inner_w(String var1, int var2, int var3, class_12137 var4) {
         this.C = var2;
         this.a = new GpuTextureView[var3];
         GpuDevice var5 = RenderSystem.getDevice();
         this.field_56974 = var5.createTexture(() -> var1, 13, TextureFormat.RGBA8, 1024 / var2, 512 / var2, 1, var3);
         this.field_60597 = var5.createTextureView(this.field_56974);
         this.field_63613 = var4;

         for (int var6 = 0; var6 < var3; var6++) {
            this.a[var6] = var5.createTextureView(this.field_56974, var6, 1);
         }
      }

      float texel(int var1) {
         return (float)(this.C << var1) / 16.0F;
      }

      public void close() {
         for (GpuTextureView var4 : this.a) {
            if (var4 != null) {
               var4.close();
            }
         }

         super.close();
      }
   }
}
