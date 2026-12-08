package dev.purxiy.features.knife;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_746;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class KnifePipeline3 {
   static final float w = 0.2F;
   static final float K = 0.3F;
   private static final float c = 0.36F;
   private static final float z = 1.06F;
   private static final float P = 0.8F;
   private static final float L = 0.36F;
   private static final float h = 0.055F;
   private static final float a = 0.62F;
   private static final int t;
   private static float p;
   private static final ArrayDeque<KnifePipeline3.v> M;
   private static final Matrix4f D;
   private static final Matrix4f k;
   private static class_243 C;
   private static boolean S;
   private static boolean N;
   private static float Z;
   private static long l;
   @Nullable
   private static GpuBuffer i;
   @Nullable
   private static GpuBuffer G;
   @Nullable
   private static ByteBuffer F;
   private static final class_9799 V;
   private static final int q;
   @Nullable
   private static String d;
   private static final String[] b;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] g;
   private static final long[] j;
   private static final Long[] m;

   private KnifePipeline3() {
   }

   public static float glint(KnifeListener_H var0) {
      if (Float.isNaN(p)) {
         return -1.0F;
      } else {
         float var1 = (dev.purxiy.features.knife.KnifeDraw.clock() - p) / 0.62F;
         if (var1 >= 1.0F) {
            return -1.0F;
         } else {
            float var2 = var1 * var1 * (3.0F - 2.0F * var1);
            return -0.15F + 1.3F * var2;
         }
      }
   }

   static void glintQuietly() {
      p = dev.purxiy.features.knife.KnifeDraw.clock();
   }

   public static void event(KnifeListener_H var0, String var1) {
      if (var1.equals("glint")) {
         p = dev.purxiy.features.knife.KnifeDraw.clock();
         dev.purxiy.features.knife.KnifeSounds.play(var0, "glint", 0.7F, 1.0F, false);
      }
   }

   public static void hit(KnifeListener_H var0, @Nullable class_1297 var1, @Nullable class_243 var2, boolean var3) {
      long var4 = 121311392733340L;
      int var6 = (int)((var4 ^ 131301458004907L) >>> 56);
      long var7 = (var4 ^ 131301458004907L) << 8 >>> 8;
      long var9 = var4 ^ 51408958877226L;
      if (var0.hitFx()) {
         class_243 var11 = var2;
         if (var2 == null && var1 != null) {
            var11 = var1.method_5829().method_1005();
         }

         if (var11 != null) {
            float var12 = k(var9);
            float var13 = var1 == null ? 1.1F : Math.clamp(var1.method_17682() * 0.85F, 0.8F, 2.4F);
            M.add(new KnifePipeline3.v(var11, var12, dev.purxiy.features.knife.KnifeDraw.clock(), var3, var0.light(), var0.deep(), var13));

            while (M.size() > 8) {
               M.removeFirst();
            }

            N((byte)var6, var0, var11, var7, var12, var3);
         }
      }
   }

   private static float k(long var0) {
      boolean var2 = false;
      int var10000 = dev.purxiy.features.knife.KnifeDraw.pathCount();
      short var10001 = 20443;
      long var10002 = 2417964075770586022L ^ var0;
      if (var10000 < 6) {
         return 0.6F;
      } else {
         Vector3f var3 = new Vector3f();
         Vector3f var4 = new Vector3f();
         Vector3f var5 = new Vector3f();
         dev.purxiy.features.knife.KnifeDraw.moment(0, var3, var4);
         dev.purxiy.features.knife.KnifeDraw.moment(5, var3, var5);
         float var6 = var4.x / -Math.min(var4.z, -0.05F);
         float var7 = var4.y / -Math.min(var4.z, -0.05F);
         float var8 = var5.x / -Math.min(var5.z, -0.05F);
         float var9 = var5.y / -Math.min(var5.z, -0.05F);
         float var10 = var6 - var8;
         float var11 = var7 - var9;
         float var12 = var10;
         if (var0 > 1L) {
            float var13 = var10 * var10;
            if (var0 < 1L) {
               return (float)Math.atan2((double)var13, (double)(var10 * (float)dev.purxiy.features.knife.KnifeGreatDrawn.drawnSide()));
            }

            var12 = var13 + var11 * var11;
         }

         if (var12 < 1.0E-6F) {
            dev.purxiy.features.knife.KnifeDraw.moment(0, var3, var4);
            return (float)Math.atan2((double)(var4.y - var3.y), (double)(var4.x - var3.x)) + (float) (Math.PI / 2);
         } else {
            return (float)Math.atan2((double)var11, (double)(var10 * (float)dev.purxiy.features.knife.KnifeGreatDrawn.drawnSide()));
         }
      }
   }

   private static void N(byte var0, KnifeListener_H var1, class_243 var2, long var3, float var5, boolean var6) {
      long var7 = (long)var0 << 56 | var3 << 8 >>> 8;
      class_310 var10 = class_310.method_1551();
      boolean var9 = false;
      if (var10.field_1687 != null && S) {
         class_4184 var11 = var10.field_1773.method_19418();
         Vector3f var12 = var11.method_23767().transform(new Vector3f(1.0F, 0.0F, 0.0F));
         Vector3f var13 = var11.method_23767().transform(new Vector3f(0.0F, 1.0F, 0.0F));
         Vector3f var14 = new Vector3f(var12).mul((float)Math.cos((double)var5)).add(new Vector3f(var13).mul((float)Math.sin((double)var5)));
         ThreadLocalRandom var15 = ThreadLocalRandom.current();
         int var10000 = ((var6) ? 1 : 0);
         if (!var9) {
            var10000 = var6 ? a(30215, 4917192078568013813L ^ var7) : a(15751, 968029963566380129L ^ var7);
         }

         int var16 = var10000;
         int var17 = 0;

         while (var17 < var16) {
            float var18 = (float)var15.nextGaussian() * 0.5F;
            boolean var23 = var9;
            Vector3f var19 = new Vector3f(var14)
               .mul(0.09F + var15.nextFloat() * 0.12F)
               .add(new Vector3f(var13).mul(var18 * 0.08F))
               .add(new Vector3f(var12).mul((float)var15.nextGaussian() * 0.04F));
            if (var3 >= 1L) {
               if (!var9) {
                  if (var15.nextBoolean()) {
                     var19.negate().mul(0.6F);
                  }

                  dev.purxiy.features.knife.KnifePetalB.spark(var10.field_1687, var2, var19, var1.light(), (var6));
                  var17++;
               }

               var23 = var9;
            }

            if (var23) {
               break;
            }
         }

         KnifePipeline3.r var20 = var1.ambient();
         if (var20 != KnifePipeline3.r.M) {
            byte var24 = ((var1.ambientFx()) ? (byte)1 : (byte)0);
            if (!var9) {
               if (var24 == 0) {
                  return;
               }

               var24 = 0;
            }

            int var21 = var24;

            do {
               int var10001;
               if (var6) {
                  var10001 = a(15087, 8849466333642257183L ^ var7);
                  if (!var9) {
                  }
               } else {
                  var10001 = 5;
               }

               if (var21 >= var10001) {
                  break;
               }

               Vector3f var22 = new Vector3f(var14)
                  .mul((var15.nextFloat() - 0.3F) * 0.08F)
                  .add((float)var15.nextGaussian() * 0.03F, 0.02F + var15.nextFloat() * 0.04F, (float)var15.nextGaussian() * 0.03F);
               dev.purxiy.features.knife.KnifePetalB.shed(var10.field_1687, var20, var2, var22, var1.light(), var1.deep());
               var21++;
            } while (!var9);
         }
      }
   }

   public static boolean replacesParticle(class_2394 var0, double var1, double var3, double var5) {
      KnifeListener_H var7 = dev.purxiy.features.knife.KnifeDraw.item();
      if (var7 != null && var7.slashFx() && var0.method_10295() == class_2398.field_11227) {
         class_746 var8 = class_310.method_1551().field_1724;
         return var8 != null && var8.method_5649(var1, var3, var5) < 36.0;
      } else {
         return false;
      }
   }

   public static void level(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      D.set(var1);
      k.set(var2);
      C = var0.method_71156();
      S = true;
   }

   public static void frame() {
      long var0 = 70463598036159L;
      long var10001 = var0 ^ 85373275455002L;
      int var2 = (int)((var0 ^ 85373275455002L) >>> 32);
      int var3 = (int)((var0 ^ 85373275455002L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      N = false;
      if (dev.purxiy.core.iris.IrisCompat.inUse() && (e(var2, var3, (short)var4) || !M.isEmpty())) {
         MixinListener_Y1.wantHandMask();
         N = true;
      }
   }

   private static boolean e(int var0, int var1, short var2) {
      boolean var5 = false;
      if (dev.purxiy.features.knife.KnifeDraw.item() != null && dev.purxiy.features.knife.KnifeDraw.pathCount() != 0) {
         float var6 = dev.purxiy.features.knife.KnifeDraw.clock();
         Vector3f var7 = new Vector3f();
         Vector3f var8 = new Vector3f();
         int var9 = 0;

         int var10000;
         while (true) {
            if (var9 >= dev.purxiy.features.knife.KnifeDraw.pathCount()) {
               var10000 = 0;
               break;
            }

            float var10 = var6 - dev.purxiy.features.knife.KnifeDraw.moment(var9, var7, var8);
            float var11;
            var10000 = (var11 = var10 - 0.3F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            boolean var10001 = false;
            if (var0 > 0) {
               if (false) {
                  break;
               }

               var10001 = false;
            }

            if (!var10001) {
               if (var10000 > 0) {
                  return false;
               }

               var10000 = dev.purxiy.features.knife.KnifeDraw.arcOf(var9);
            }

            if (var10000 != 0) {
               return true;
            }

            var9++;
         }

         return var10000 != 0;
      } else {
         return false;
      }
   }

   public static void composite() {
      long var0 = 9462897091673L;
      long var2 = (var0 ^ 16326936352650L) >>> 16;
      int var4 = (int)((var0 ^ 16326936352650L) << 48 >>> 48);
      long var7 = var0 ^ 26090573710309L;
      long var10001 = var0 ^ 5672962105084L;
      int var9 = (int)((var0 ^ 5672962105084L) >>> 32);
      int var10 = (int)((var0 ^ 5672962105084L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);

      try {
         KnifeListener_H var12 = dev.purxiy.features.knife.KnifeDraw.item();
         Matrix4f var16 = dev.purxiy.features.knife.KnifeGreatDrawn.drawnIn();
         if (var12 != null && var16 != null) {
            C(var12, var16, var2, (char)var4);
         }

         float var14 = dev.purxiy.features.knife.KnifeDraw.clock();
         if (var12 == null) {
            M.clear();
         }

         M.removeIf(var3 -> {
            boolean var4x = false;
            return var14 - var3.born() > 0.36F;
         });
         if ((var12 == null || var16 == null || !e(var9, var10, (short)var11)) && M.isEmpty()) {
            return;
         }

         f(var7, var12, var16);
      } catch (Throwable var15) {
         int var17 = -1084211040 - -((char)-3645);
         dev.purxiy.features.knife.KnifeSounds3.metric("draw_failures");
         String var13 = var15.toString();
         if (!var13.equals(d)) {
            d = var13;
            int var18 = -1084211040 - -((char)-9195);
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy wield light failed", var15);
         }
      }
   }

   private static void f(@Nullable long var0, @Nullable KnifeListener_H var2, Matrix4f var3) {
      GpuBuffer var51 = null;
      int var1 = 0;
      long var4 = var0 ^ 46001928595897L;
      long var6 = var0 ^ 23866830846800L;
      long var8 = var0 ^ 111342386534654L;
      long var10 = var0 ^ 101586474136870L;
      long var12 = var0 ^ 80173174149454L;
      long var10001 = var0 ^ 24585600389840L;
      int var14 = (int)((var0 ^ 24585600389840L) >>> 32);
      int var15 = (int)((var0 ^ 24585600389840L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      class_310 var18 = class_310.method_1551();
      class_276 var19 = var18.method_1522();
      GpuTextureView var20 = var19.method_71639();
      GpuTextureView var21 = var19.method_71640();
      GpuDevice var22 = RenderSystem.getDevice();
      boolean var17 = false;
      GpuTextureView var10000 = var20;
      if (!var17) {
         if (var20 == null) {
            return;
         }

         var10000 = var21;
      }

      if (var10000 != null) {
         int var53 = 0;
         GpuDevice var47 = var22;
         RenderPipeline var57 = dev.purxiy.features.knife.KnifePipeline2.W;
         if (!var17) {
            if (!var22.precompilePipeline(dev.purxiy.features.knife.KnifePipeline2.W).isValid()) {
               return;
            }

            var47 = var22;
            var57 = dev.purxiy.features.knife.KnifePipeline2.U;
         }

         boolean var48 = var47.precompilePipeline(var57).isValid();
         if (!var17) {
            if (!var48) {
               return;
            }

            var48 = dev.purxiy.core.iris.IrisCompat.inUse();
         }

         boolean var23;
         GpuTextureView var24;
         label200: {
            var23 = var48;
            var24 = null;
            boolean var49 = var23;
            if (!var17) {
               if (!var23) {
                  break label200;
               }

               var49 = N;
            }

            var24 = var49 ? MixinListener_Y1.handMask() : null;
            if (var24 == null) {
               return;
            }
         }

         class_287 var25;
         int var26;
         var25 = new class_287(V, class_5596.field_27382, class_290.field_1575);
         var26 = 0;
         label175:
         if (var2 != null) {
            Matrix4f var50 = var3;
            if (!var17) {
               if (var3 == null) {
                  break label175;
               }

               var50 = new Matrix4f(dev.purxiy.features.knife.KnifeGreatDrawn.modelView()).mul(var3).scale((float)dev.purxiy.features.knife.KnifeGreatDrawn.drawnSide(), 1.0F, 1.0F);
            }

            Matrix4f var27 = var50;
            var26 += f(var25, var27, var2.light(), var4);
         }

         float var42 = (float)var19.field_1482 / (float)var19.field_1481;
         var26 += q(var25, var42, var10);
         if (var26 == 0) {
            class_9801 var43 = var25.method_60794();
            class_9801 var56 = var43;
            if (!var17) {
               if (var43 == null) {
                  return;
               }

               var56 = var43;
            }

            var56.close();
         } else {
            CommandEncoder var28 = var22.createCommandEncoder();
            i(var6, var22);
            int var29 = class_290.field_1575.getVertexSize();
            class_9801 var30 = var25.method_60800();

            label165: {
               try {
                  label163: {
                     long var31;
                     label201: {
                        var31 = (long)var26 * b(714, 8120509308240152379L ^ var0) * (long)var29;
                        var51 = i;
                        label161:
                        if (!var17) {
                           if (i != null) {
                              var51 = i;
                              if (var17) {
                                 break label161;
                              }

                              if (i.size() >= var31) {
                                 break label201;
                              }
                           }

                           var51 = i;
                        }

                        label152: {
                           if (!var17) {
                              if (var51 == null) {
                                 break label152;
                              }

                              var51 = i;
                           }

                           var51.close();
                        }

                        long var33 = b(1410, 1296429317638897778L ^ var0);

                        while (var33 < var31) {
                           if (var17) {
                              break label163;
                           }

                           var33 <<= 1;
                           if (var17) {
                              break;
                           }
                        }

                        Supplier var58 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                           long var3x = (long)var14 << 32 | (long)var1 << 48 >>> 32 | (long)var16 << 48 >>> 48;
                           return a(1476110340 - 6783, -1476110340 + -4293, (int)var3x);
                        });
                        short var10002 = 1464;
                        long var10003 = 1472565542040631498L ^ var0;
                        i = var22.createBuffer(var58, 40, var33);
                     }

                     var28.writeToBuffer(i.slice(0L, var31), var30.method_60818());
                     if (var17) {
                        break label165;
                     }
                  }
               } catch (Throwable var40) {
                  if (!var17 && var30 != null) {
                     try {
                        var30.close();
                     } catch (Throwable var38) {
                        var40.addSuppressed(var38);
                     }
                  }

                  throw var40;
               }

               if (var30 != null) {
                  var30.close();
               }
            }

            label134: {
               KnifeListener_H var52 = var2;
               if (!var17) {
                  if (var2 == null) {
                     short var54 = 21015;
                     var10001 = 7914238143971798895L ^ var0;
                     var53 = dev.purxiy.ui.theme.ThemeUniforms.tint(-6521857);
                     break label134;
                  }

                  var52 = var2;
               }

               var53 = var52.deep();
            }

            int var44 = var53;
            Matrix4f var45 = new Matrix4f().setPerspective((float)Math.toRadians((double)MixinListener_YH.fov()), var42, 0.05F, 100.0F);
            GpuBufferSlice var60 = G.slice();
            Std140Builder var64 = Std140Builder.intoBuffer(F.clear()).putMat4f(var45);
            int var10004 = 17153;
            long var10005 = 6345838965782003326L ^ var0;
            int var69 = var44 >> 16;
            var10004 = (short)25146;
            var10005 = 4905512242810888004L ^ var0;
            float var70 = (float)(var69 & 0xFF) / 255.0F;
            short var79 = 10753;
            long var10006 = 3944016990041823099L ^ var0;
            var10004 = var44 >> 8;
            short var80 = 25146;
            var10006 = 4905512242810888004L ^ var0;
            float var76 = (float)(var10004 & 0xFF) / 255.0F;
            short var83 = 25146;
            long var10007 = 4905512242810888004L ^ var0;
            var28.writeToBuffer(
               var60,
               var64.putVec4(var70, var76, (float)(var44 & 0xFF) / 255.0F, (float)((double)dev.purxiy.features.knife.KnifeDraw.clock() % 3600.0))
                  .putVec4((float)var19.field_1482, (float)var19.field_1481, 0.0F, 0.0F)
                  .get()
            );
            class_5590 var32 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            short var65 = 3631;
            long var71 = 6224843642791228252L ^ var0;
            GpuBuffer var46 = var32.method_68274(var26 * 6);
            RenderPass var34 = var23 ? var28.createRenderPass(() -> {
               int var10000x = -77331300 - -778;
               int var10001x = -77331300 - -12584;
               int var10002x = (int)var8;
               return "Purxiy wield light";
            }, var20, OptionalInt.empty()) : var28.createRenderPass(() -> {
               int var10000x = -711972240 - -((char)-7254);
               int var10001x = -711972240 - -((char)-10725);
               int var10002x = (int)var12;
               return "Purxiy wield light";
            }, var20, OptionalInt.empty(), var21, OptionalDouble.empty());

            try {
               var34.setPipeline(var23 ? dev.purxiy.features.knife.KnifePipeline2.U : dev.purxiy.features.knife.KnifePipeline2.W);
               if (!var17) {
                  int var61 = 268562430 - 4269;
                  int var66 = 268562430 - 5522;
                  var69 = (int)var0;
                  var34.setUniform("PurxiyWield", G);
                  if (var23) {
                     int var62 = 268562430 - 4263;
                     int var67 = -268562430 - -8596;
                     var69 = (int)var0;
                     var34.bindTexture("MaskSampler", var24, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  }

                  var34.setVertexBuffer(0, i);
                  var34.setIndexBuffer(var46, var32.method_31924());
                  if (var17) {
                     return;
                  }

                  short var77 = 20443;
                  var10005 = 2417881257373053612L ^ var0;
                  var34.drawIndexed(0, 0, var26 * 6, 1);
                  int var55 = 268562430 - 4260;
                  int var63 = -268562430 - -2501;
                  int var68 = (int)var0;
                  dev.purxiy.features.knife.KnifeSounds3.metric("drawn");
               }
            } catch (Throwable var39) {
               if (!var17 && var34 != null) {
                  try {
                     var34.close();
                  } catch (Throwable var37) {
                     var39.addSuppressed(var37);
                  }
               }

               throw var39;
            }

            if (var34 != null) {
               var34.close();
            }
         }
      }
   }
   private static int f(class_287 var0, Matrix4f var1, int var2, long var3) {
      float var6 = dev.purxiy.features.knife.KnifeDraw.clock();
      Vector3f var7 = new Vector3f();
      Vector3f var8 = new Vector3f();
      Vector3f var9 = new Vector3f();
      Vector3f var10 = new Vector3f();
      Vector3f var11 = new Vector3f();
      Vector3f var12 = new Vector3f();
      Vector3f var13 = new Vector3f();
      Vector3f var14 = new Vector3f();
      int var15 = 0;
      int var16 = dev.purxiy.features.knife.KnifeDraw.pathCount();
      float var17 = dev.purxiy.features.knife.KnifeDraw.moment(0, var7, var8);
      int var18 = dev.purxiy.features.knife.KnifeDraw.arcOf(0);
      short var10002 = 17153;
      long var10003 = 6345812926881355719L ^ var3;
      int var10001 = var2 >> 16;
      var10002 = 29872;
      var10003 = 8841928168858148965L ^ var3;
      int var19 = var10001 & 0xFF;
      byte var5 = 0;
      short var37 = 22137;
      long var46 = 4657219904981942965L ^ var3;
      int var10000 = var2 >> 8;
      var37 = 25146;
      long var47 = 4905485087485622013L ^ var3;
      int var20 = var10000 & 0xFF;
      var37 = 25146;
      long var48 = 4905485087485622013L ^ var3;
      int var21 = var2 & 0xFF;
      int var22 = 1;

      label145:
      while (true) {
         if (var22 < var16) {
            var10000 = var15;
            var37 = var5;
            if (var3 >= 0L) {
               if (var5 != 0) {
                  break;
               }

               var37 = var5;
            }

            if (var3 > 1L) {
               if (var37 != 0) {
                  break;
               }

               var37 = 5938;
               long var49 = 2026812419574727671L ^ var3;
               var37 = 2048;
            }

            if (var15 >= var37 && var3 > 1L) {
               var10000 = var15;
               break;
            }
         } else if (var3 > 1L) {
            var10000 = var15;
            break;
         }

         do {
            float var23 = dev.purxiy.features.knife.KnifeDraw.moment(var22, var9, var10);
            int var24 = dev.purxiy.features.knife.KnifeDraw.arcOf(var22);
            float var51;
            var10000 = (var51 = var6 - var17 - 0.3F) == 0.0F ? 0 : (var51 < 0.0F ? -1 : 1);
            int var42 = var5;
            if (var3 > 1L) {
               if (var5 == 0) {
                  if (var10000 > 0) {
                     if (var5 == 0) {
                        continue;
                     }

                     var10000 = var18;
                     var42 = var5;
                  } else {
                     var10000 = var18;
                     var42 = var5;
                  }
               } else {
                  var42 = var5;
               }
            }

            int var25;
            float var34;
            if (var42 == 0) {
               var25 = var10000 < 0 ? 1 : 0;
               var34 = var25 != 0 ? 0.3F : 0.2F;
            } else {
               var25 = var10000;
               var34 = var25 != 0 ? 0.3F : 0.2F;
            }

            float var26 = var34;
            float var27 = (var6 - var17) / var26;
            float var28 = (var6 - var23) / var26;
            if (var3 >= 1L) {
               if (var5 != 0) {
                  if (var5 == 0) {
                     continue label145;
                  }
               } else {
                  label154: {
                     var10000 = var18;
                     if (var3 > 1L) {
                        if (var18 == 0) {
                           break label154;
                        }

                        var10000 = var18;
                     }

                     var42 = var5;
                     if (var3 > 1L) {
                        if (var5 != 0) {
                           var18 = var10000;
                           var22++;
                           if (var5 == 0) {
                              continue label145;
                           }
                           continue;
                        }

                        var42 = var24;
                     }

                     label128:
                     if (var10000 == var42) {
                        float var36 = var27;
                        if (var5 != 0) {
                           var17 = var27;
                           var18 = var24;
                           var22++;
                           if (var5 == 0) {
                              continue label145;
                           }
                           continue;
                        }

                        float var44 = 1.0F;
                        if (var3 >= 1L) {
                           if (!(var27 <= 1.0F)) {
                              break label128;
                           }

                           var36 = 1.0F;
                           var44 = dev.purxiy.features.knife.KnifeDraw.arcStrengthOf(var22) * 0.75F;
                        }

                        float var29 = Math.min(var36, var44);
                        int var30 = Math.round(255.0F * var29);
                        float var31 = var25 != 0 ? 0.8F : 0.36F;
                        H(var7, var8, var11, var12, var1, var31);
                        H(var9, var10, var13, var14, var1, var31);
                        var0.method_22912(var11.x, var11.y, var11.z).method_22913(var27, 0.0F).method_1336(var19, var20, var21, var30);
                        var0.method_22912(var12.x, var12.y, var12.z).method_22913(var27, 1.0F).method_1336(var19, var20, var21, var30);
                        var0.method_22912(var14.x, var14.y, var14.z).method_22913(Math.min(var28, 1.0F), 1.0F).method_1336(var19, var20, var21, var30);
                        var0.method_22912(var13.x, var13.y, var13.z).method_22913(Math.min(var28, 1.0F), 0.0F).method_1336(var19, var20, var21, var30);
                        var15++;
                     }
                  }

                  var7.set(var9);
                  var8.set(var10);
                  var17 = var23;
                  var18 = var24;
                  var22++;
                  if (var5 == 0) {
                     continue label145;
                  }
               }
            } else if (var5 == 0) {
               continue label145;
            }
         } while (var3 <= 1L);

         var10000 = var15;
         break;
      }

      return var10000;
   }

   private static void H(Vector3f var0, Vector3f var1, Vector3f var2, Vector3f var3, Matrix4f var4, float var5) {
      var2.set(var0).lerp(var1, var5);
      var3.set(var0).lerp(var1, 1.06F);
      var4.transformPosition(var2);
      var4.transformPosition(var3);
   }

   private static int q(class_287 var0, float var1, long var2) {
      long var4 = var2 ^ 28366708244110L;
      long var6 = var2 ^ 82428078475563L;
      long var10001 = var2 ^ 85346441054450L;
      int var8 = (int)((var2 ^ 85346441054450L) >>> 32);
      int var9 = (int)((var2 ^ 85346441054450L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      boolean var16 = false;
      if (!M.isEmpty() && S) {
         float var17 = dev.purxiy.features.knife.KnifeDraw.clock();
         float var18 = (float)Math.tan(Math.toRadians((double)MixinListener_YH.fov()) * 0.5);
         int var19 = 0;
         Iterator var20 = M.iterator();

         while (true) {
            while (!var20.hasNext()) {
               if (var2 >= 0L) {
                  return var19;
               }
            }

            KnifePipeline3.v var21 = (KnifePipeline3.v)var20.next();
            int var10000 = 0;
            float var22 = var17 - var21.born();
            Vector4f var23 = J(var21.at(), var1, var4);
            if (var2 >= 0L) {
               if (true) {
                  label41: {
                     if (var23 == null) {
                        var10000 = 0;
                        if (var2 <= 0L) {
                           break label41;
                        }

                        if (true) {
                           continue;
                        }
                     }

                     var10000 = var19;
                  }

                  if (var2 >= 1L) {
                     var10000 += M(var0, var21, var23, var21.angle(), var22, var18, var1, 1.0F, var6);
                  }

                  var19 = var10000;
               }

               var10000 = ((var21.crit()) ? 1 : 0);
            }

            if (var2 >= 0L) {
               if (var10000 != 0) {
                  var19 += M(var0, var21, var23, var21.angle() + 1.25F, var22 - 0.03F, var18, var1, 0.8F, var6);
               }

               var10000 = var19;
            }

            var19 = var10000 + p(var0, var8, var21, var23, var22, (char)var9, (char)var10, var18, var1);
         }
      } else {
         return 0;
      }
   }

   private static int M(class_287 var0, KnifePipeline3.v var1, Vector4f var2, float var3, float var4, float var5, float var6, float var7, long var8) {
      boolean var10 = false;
      float var10000 = var4;
      short var10001 = 0;
      if (var8 >= 1L) {
         if (true) {
            label92: {
               float var49 = 0.0F;
               if (var8 > 1L) {
                  if (var4 < 0.0F) {
                     return 0;
                  }

                  var10000 = var1.length();
                  if (var8 < 0L) {
                     break label92;
                  }

                  var49 = 0.5F;
               }

               var10000 *= var49;
            }

            var10000 *= var7;
         }

         var10001 = ((var1.crit()) ? (short)1 : (short)0);
      }

      float var11 = var10000 * ((var10001 != 0) ? 1.2F : 1.0F);
      float var12 = 1.0F / k.m11();
      float var13 = var11 / Math.max(0.3F, var2.w) / var12;
      float var14 = Math.min(1.0F, var4 / 0.055F);
      float var15 = Math.max(0.0F, 1.0F - (var4 - 0.055F) / 0.305F);
      var15 = var4 < 0.055F ? 1.0F : var15 * var15;
      short var40 = 17153;
      float var16 = (float)Math.cos((double)var3);
      long var50 = 6345823084727403123L ^ var8;
      float var17 = (float)Math.sin((double)var3);
      byte var18 = 16;
      float var19 = var13 * 0.06F * (1.0F + 0.6F * Math.min(1.0F, var4 / 0.36F));
      float var20 = -2.4F;
      int var41 = var1.light();
      var10001 = 17153;
      long var10002 = 6345823084727403123L ^ var8;
      int var42 = var41 >> 16;
      var10001 = 25146;
      var10002 = 4905537060639646537L ^ var8;
      int var21 = var42 & 0xFF;
      int var43 = var1.light();
      var10001 = 10753;
      var10002 = 3943992317717670774L ^ var8;
      int var44 = var43 >> 8;
      var10001 = 25146;
      var10002 = 4905537060639646537L ^ var8;
      int var22 = var44 & 0xFF;
      int var45 = var1.light();
      var10001 = 25146;
      var10002 = 4905537060639646537L ^ var8;
      int var23 = var45 & 0xFF;
      int var24 = 0;
      float[] var25 = null;
      int var26 = 0;

      while (var26 <= var18) {
         float var27 = (float)var26 / (float)var18;
         var10000 = var27;
         if (var8 >= 0L) {
            float var56 = var14 + 1.0E-4F;
            if (var8 > 0L) {
               if (var27 > var56) {
                  break;
               }

               var10000 = var27 - 0.5F;
               var56 = 2.0F;
            }

            var10000 = var10000 * var56 * var13;
         }

         float var28 = var10000;
         boolean var47 = false;
         float var29 = (1.0F - (2.0F * var27 - 1.0F) * (2.0F * var27 - 1.0F)) * var13 * 0.12F;
         float var30 = (float)Math.sin(Math.PI * (double)var27) * 0.85F + 0.15F;
         float var31 = var2.x + var16 * var28 - var17 * var29;
         float var32 = var2.y + var17 * var28 + var16 * var29;
         float var33 = -var17 * var19 * var30;
         float var34 = var16 * var19 * var30;
         float var35 = Math.clamp((var14 - var27) * 3.0F, 0.0F, 1.0F);
         int var36 = Math.round(255.0F * var15 * Math.min(1.0F, 0.25F + var35));
         float[] var37 = new float[]{var31, var32, var33, var34, (float)var36};
         if (var8 > 1L) {
            label62:
            if (true) {
               float[] var48 = var25;

               while (var8 >= 0L) {
                  if (var48 != null) {
                     byte var38 = -1;

                     while (var38 <= 1) {
                        i(var0, var25, var37, var38, var20, var5, var6, var21, var22, var23);
                        if (var8 >= 0L) {
                           var24++;
                           if (false) {
                              break label62;
                           }

                           var38 += 2;
                        }
                     }
                  }

                  var48 = var37;
                  if (var8 >= 1L) {
                     break;
                  }
               }

               var25 = var48;
               var26++;
            }

            var47 = false;
         }

         if (var47) {
            break;
         }
      }

      return var24;
   }

   private static int p(class_287 var0, int var1, KnifePipeline3.v var2, Vector4f var3, float var4, char var5, char var6, float var7, float var8) {
      boolean var39 = false;
      long var9 = (long)var1 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      float var12 = 0.2F;
      boolean var11 = false;
      float var10000 = var4;
      if (!var11) {
         float var10001 = var12;
         if (var6 >= 0) {
            if (var4 > var12) {
               return 0;
            }

            var10000 = 1.0F;
            var10001 = k.m11();
         }

         var10000 /= var10001;
      }

      float var13 = var10000;
      float var14 = 1.0F / Math.max(0.3F, var3.w) / var13;
      int var36 = ((var2.crit()) ? 1 : 0);
      if (!var11) {
         var36 = var36 != 0 ? a(18174, 8263571182274774622L ^ var9) : a(20443, 2417900605871918968L ^ var9);
      }

      int var15 = var36;
      Random var16 = new Random((long)Float.floatToIntBits(var2.born()));
      int var17 = var2.light() >> a(17153, 6345821540755276714L ^ var9) & a(25146, 4905528988181176976L ^ var9);
      int var18 = var2.light() >> a(10753, 3944000390176271023L ^ var9) & a(25146, 4905528988181176976L ^ var9);
      int var19 = var2.light() & a(25146, 4905528988181176976L ^ var9);
      float var20 = Math.min(1.0F, var4 / 0.06F);
      var20 = 1.0F - (1.0F - var20) * (1.0F - var20);
      float var21 = 1.0F - Math.max(0.0F, (var4 - 0.05F) / (var12 - 0.05F));
      int var22 = 0;
      int var23 = 0;

      while (var23 < var15) {
         int var10002;
         label80: {
            var10000 = var2.angle();
            var10002 = var23;
            if (var5 > 0) {
               if (var11) {
                  break label80;
               }

               var10002 = var23 % 2;
            }

            var10002 = var10002 == 0 ? 1 : -1;
         }

         float var24;
         float var40;
         label74: {
            var24 = var10000 + (float) (Math.PI / 2) * (float)var10002 + (float)var16.nextGaussian() * 0.55F;
            var10000 = 0.35F;
            if (var6 >= 0) {
               var40 = var16.nextFloat();
               if (var11) {
                  break label74;
               }

               var10000 = 0.35F + var40 * 0.45F;
            }

            var40 = var2.crit() ? 1.3F : 1.0F;
         }

         float var25 = var10000 * var40 * var14;
         float var26 = 0.12F * var14 * var20;
         float var27 = var26 + var25 * var20;
         float var28 = (float)Math.cos((double)var24);
         float var29 = (float)Math.sin((double)var24);
         float var30 = 0.022F * var14 * (1.0F - 0.5F * var20);
         int var31 = Math.round(255.0F * var21 * var21);
         float[] var32 = new float[]{var3.x + var28 * var26, var3.y + var29 * var26, -var29 * var30, var28 * var30, (float)var31};
         float[] var33 = new float[]{var3.x + var28 * var27, var3.y + var29 * var27, 0.0F, 0.0F, 0.0F};
         byte var34 = -1;

         label67: {
            while (true) {
               if (var34 <= 1) {
                  var39 = var11;
                  if (var6 < 0) {
                     break label67;
                  }

                  if (var11) {
                     break;
                  }

                  i(var0, var32, var33, var34, -2.3F, var7, var8, var17, var18, var19);
                  var22++;
                  var34 += 2;
                  if (!var11) {
                     continue;
                  }
               }

               if (var6 > 0) {
                  var23++;
               }
               break;
            }

            var39 = var11;
         }

         if (var39) {
            break;
         }
      }

      return var22;
   }

   private static void i(class_287 var0, float[] var1, float[] var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      Vector3f var10 = t(var1[0] + var1[2] * (float)var3, var1[1] + var1[3] * (float)var3, var4, var5, var6);
      Vector3f var11 = t(var1[0], var1[1], var4, var5, var6);
      Vector3f var12 = t(var2[0], var2[1], var4, var5, var6);
      Vector3f var13 = t(var2[0] + var2[2] * (float)var3, var2[1] + var2[3] * (float)var3, var4, var5, var6);
      int var14 = (int)var1[4];
      int var15 = (int)var2[4];
      var0.method_22912(var10.x, var10.y, var10.z).method_22913(0.0F, 0.0F).method_1336(var7, var8, var9, var14);
      var0.method_22912(var11.x, var11.y, var11.z).method_22913(0.0F, 0.9F).method_1336(var7, var8, var9, var14);
      var0.method_22912(var12.x, var12.y, var12.z).method_22913(0.0F, 0.9F).method_1336(var7, var8, var9, var15);
      var0.method_22912(var13.x, var13.y, var13.z).method_22913(0.0F, 0.0F).method_1336(var7, var8, var9, var15);
   }

   private static Vector3f t(float var0, float var1, float var2, float var3, float var4) {
      return new Vector3f(var0 * var3 * -var2, var1 * var3 * -var2, var2);
   }

   @Nullable
   private static Vector4f J(class_243 var0, float var1, long var2) {
      Vector4f var5 = new Vector4f(
         (float)(var0.field_1352 - C.field_1352), (float)(var0.field_1351 - C.field_1351), (float)(var0.field_1350 - C.field_1350), 1.0F
      );
      D.transform(var5);
      float var6 = -var5.z;
      boolean var4 = false;
      if (var2 >= 0L) {
         Vector4f var10000 = k.transform(var5);
         if (var4) {
            return var10000;
         }
      }

      return var5.w <= 0.05F ? null : new Vector4f(var5.x / var5.w * var1, var5.y / var5.w, 0.0F, var6);
   }
   private static void C(KnifeListener_H var0, Matrix4f var1, long var2, char var4) {
      float var39 = 0.0F;
      float var44 = 0.0F;
      long var5 = var2 << 16 | (long)var4 << 48 >>> 48;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = l == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - l) / 1.0E9F);
      l = var8;
      KnifePipeline3.r var11 = var0.ambient();
      class_310 var12 = class_310.method_1551();
      class_746 var13 = var12.field_1724;
      if (var7 == 0) {
         label165:
         if (var11 != KnifePipeline3.r.M && var0.ambientFx() && var13 != null && var12.field_1687 != null) {
            int var10000 = ((S) ? 1 : 0);
            byte var10001 = var7;
            if (var4 >= 0) {
               if (var7 == 0) {
                  if (!S) {
                     break label165;
                  }

                  var10000 = ((var12.method_1493()) ? 1 : 0);
               }

               var10001 = var7;
            }

            if (var10001 == 0) {
               if (var10000 != 0) {
                  break label165;
               }

               var10000 = dev.purxiy.features.knife.KnifeDraw.pathCount();
            }

            if (var10000 != 0) {
               class_243 var14;
               float var16;
               label145: {
                  var14 = var13.method_18798();
                  float var15 = (float)var14.method_37267();
                  var16 = Math.clamp((var15 - 0.03F) / 0.12F, 0.0F, 1.0F);
                  var10000 = 0;
                  if (var4 > 0) {
                     if (var7 != 0) {
                        break label145;
                     }

                     var10000 = dev.purxiy.features.knife.KnifeDraw.arcOf(0);
                  }

                  var10000 = var10000 != 0 ? 1 : 0;
               }

               int var17;
               float var18;
               label138: {
                  var17 = var10000;
                  var18 = var13.method_5624() ? 1.6F : 1.0F;
                  KnifePipeline3.r var38 = var11;
                  if (var7 == 0) {
                     if (var11 == KnifePipeline3.r.H) {
                        var39 = 12.0F;
                        break label138;
                     }

                     var38 = var11;
                  }

                  var39 = var38 == KnifePipeline3.r.X ? 14.0F : 11.0F;
               }

               label132: {
                  var44 = var16;
                  if (var2 >= 1L) {
                     if (var7 != 0) {
                        break label132;
                     }

                     var39 *= var16;
                     var44 = var18;
                  }

                  var39 *= var44;
                  var44 = var17 != 0 ? 40.0F : 0.0F;
               }

               float var19 = var39 + var44 + (var11 == KnifePipeline3.r.X ? 1.2F : 0.6F);
               Z += var19 * var10;
               if (Z < 1.0F) {
                  return;
               }

               Matrix4f var20 = new Matrix4f(dev.purxiy.features.knife.KnifeGreatDrawn.modelView())
                  .mul(var1)
                  .scale((float)dev.purxiy.features.knife.KnifeGreatDrawn.drawnSide(), 1.0F, 1.0F);
               float var21 = (float)Math.tan(Math.toRadians((double)MixinListener_YH.fov()) * 0.5);
               class_276 var22 = var12.method_1522();
               float var23 = (float)var22.field_1482 / (float)var22.field_1481;
               Matrix4f var24 = new Matrix4f(D).invert();
               Vector3f var25 = new Vector3f();
               Vector3f var26 = new Vector3f();
               dev.purxiy.features.knife.KnifeDraw.moment(0, var25, var26);
               ThreadLocalRandom var27 = ThreadLocalRandom.current();
               class_243 var28 = new class_243(var14.field_1352, Math.max(-0.05, var14.field_1351 * 0.5), var14.field_1350);
               int var29 = 4;

               label126:
               while (true) {
                  float var46;
                  var10000 = (var46 = Z - 1.0F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);

                  label124:
                  while (true) {
                     float var42;
                     if (var10000 >= 0) {
                        if (var29-- > 0) {
                           var42 = Z - 1.0F;
                        } else {
                           var42 = Z;
                           if (var4 >= 0) {
                              Z = Math.min(Z, 2.0F);
                              return;
                           }
                        }
                     } else {
                        var42 = Z;
                        if (var4 >= 0) {
                           Z = Math.min(Z, 2.0F);
                           return;
                        }
                     }

                     do {
                        Z = var42;
                        Vector3f var30 = new Vector3f(var25).lerp(var26, 0.25F + 0.8F * var27.nextFloat());
                        var20.transformPosition(var30);
                        Vector3f var43 = var30;
                        if (var7 == 0) {
                           float var47;
                           var10000 = (var47 = var30.z - -0.08F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                           if (var2 > 1L) {
                              if (var10000 > 0) {
                                 var10000 = var7;
                                 if (var4 <= 0) {
                                    continue label124;
                                 }

                                 if (var7 == 0) {
                                    continue label126;
                                 }

                                 var43 = var30;
                              } else {
                                 var43 = var30;
                              }
                           } else {
                              if (var4 <= 0) {
                                 continue label124;
                              }

                              if (var10000 == 0) {
                                 continue label126;
                              }

                              var43 = var30;
                           }
                        }

                        float var31 = var43.x / (-var30.z * var21 * var23);
                        float var32 = var30.y / (-var30.z * var21);
                        float var33 = -var30.z * 1.15F;
                        Vector3f var34 = new Vector3f(var31 / k.m00() * var33, var32 / k.m11() * var33, -var33);
                        var24.transformPosition(var34);
                        class_243 var35 = C.method_1031((double)var34.x, (double)var34.y, (double)var34.z);
                        double var45 = var27.nextGaussian();
                        double var10002 = 0.012;
                        double var10003;
                        if (var4 > 0) {
                           var45 *= 0.012;
                           var10002 = var27.nextGaussian();
                           var10003 = 0.012;
                           if (var7 == 0) {
                              var10002 *= 0.012;
                              var10003 = var11 == KnifePipeline3.r.H ? 0.0 : 0.012;
                           }
                        } else {
                           var10003 = var11 == KnifePipeline3.r.H ? 0.0 : 0.012;
                        }

                        class_243 var36 = var28.method_1031(var45, var10002 + var10003, var27.nextGaussian() * 0.012);
                        dev.purxiy.features.knife.KnifePetalB.shed(
                           var12.field_1687,
                           var11,
                           var35,
                           new Vector3f((float)var36.field_1352, (float)var36.field_1351, (float)var36.field_1350),
                           var0.light(),
                           var0.deep()
                        );
                        if (var7 == 0) {
                           continue label126;
                        }

                        var42 = Z;
                     } while (var4 < 0);

                     Z = Math.min(Z, 2.0F);
                     return;
                  }
               }
            }
         }

         Z = 0.0F;
      }
   }

   private static void i(long var0, GpuDevice var2) {
      long var3 = var0 ^ 23970503284681L;
      boolean var5 = false;
      if (G == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = -324136110 + -8067;
            int var10001x = 324136110 + 12942;
            int var10002x = (int)var3;
            return "Purxiy wield light uniforms";
         });
         short var10002 = 9812;
         long var10003 = 5670034217768296562L ^ var0;
         G = var2.createBuffer(var10001, 136, b(10972, 5115127055968572542L ^ var0));
         short var10000 = 31396;
         long var6 = 1222258069408906377L ^ var0;
         F = MemoryUtil.memAlloc(96);
      }
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (i != null) {
            i.close();
         }
      } catch (Exception var46) {
         var2++;
      } finally {
         i = null;
      }

      try {
         if (G != null) {
            G.close();
         }
      } catch (Exception var44) {
         var2++;
      } finally {
         G = null;
      }

      try {
         if (F != null) {
            MemoryUtil.memFree(F);
         }
      } catch (Exception var42) {
         var2++;
      } finally {
         F = null;
      }

      try {
         if (V != null) {
            V.close();
         }
      } catch (Exception var40) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      String[] var19 = new String[12];
      int var17 = 0;
      String var16 = "ÒèìcºÏ.Dü>ï\u0019GW^\u0094ì1\u0093\u0085ÞÒ.\u0085©^ú¬í·\u008aÇ~¹\u000f\u0088¹\rN\u0096ÞD»ÚÈ\u001aÙìuQL\u0005\u0099\u009dOá«\u001bF¾~©è\u0096\u0013qÎL,Vé$òãì^ªê~\u0015\u0093i6~\u0017\u0012J\u0080ÿnØn\u0015n\u000e¯4*ê«\u0092\u0012à`\u000bïÝô@¢Âjç\u0000yN\u001b#iÒS}É¡\u009a\u00981æù°ÑÙ]\u0089\u0089\u0006\u0013àR8ÿ\u0002b¢\u0005Ë_\u0005¹â\u001212\u009085¤¨7¹\u0084ÂO4\u0007I\u0087\u009bÒ";
      int var18 = "ÒèìcºÏ.Dü>ï\u0019GW^\u0094ì1\u0093\u0085ÞÒ.\u0085©^ú¬í·\u008aÇ~¹\u000f\u0088¹\rN\u0096ÞD»ÚÈ\u001aÙìuQL\u0005\u0099\u009dOá«\u001bF¾~©è\u0096\u0013qÎL,Vé$òãì^ªê~\u0015\u0093i6~\u0017\u0012J\u0080ÿnØn\u0015n\u000e¯4*ê«\u0092\u0012à`\u000bïÝô@¢Âjç\u0000yN\u001b#iÒS}É¡\u009a\u00981æù°ÑÙ]\u0089\u0089\u0006\u0013àR8ÿ\u0002b¢\u0005Ë_\u0005¹â\u001212\u009085¤¨7¹\u0084ÂO4\u0007I\u0087\u009bÒ"
         .length();
      char var15 = 11;
      int var23 = -1;

      label79:
      while (true) {
         String var10000 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label74: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var20 = 0;
               var45 = var29;
               int _vf_len_1 = var10003;
               char[] var55;
               int var10004;
               if (var10003 <= 1) {
                  var55 = var29;
                  var10004 = var20;
               } else {
                  var45 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label74;
                  }

                  var55 = var29;
                  var10004 = var20;
               }

               while (true) {
                  var55[var10004] = (char)(var55[var10004] ^ switch (var20 % 7) {
                     case 0 -> 102;
                     case 1 -> 76;
                     case 2 -> 82;
                     case 3 -> 84;
                     case 4 -> 56;
                     case 5 -> 39;
                     default -> 109;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var55 = var45;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var55 = var45;
                     var10004 = var20;
                  }
               }
            }

            String var62 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var62;
                  if ((var23 += var15) >= var18) {
                     b = var19;
                     e = new String[12];
                     long var6 = 119654782261047L;
                     long[] var12 = new long[18];
                     int var9 = 0;
                     String var10 = "ðÒ>ÇL572Ò½*ï<²RÅ\u0092\\q\u0093Np\u000eåøÙ\u009a\u0090Q&/0°o\u008e\u008fÑ\u0018;å\u0084\u0004,DKáä\u001by\u001d\u0010\t:÷w\u0016ëi\u0001\u0000ü¸çø85ß\u0005\u0016û\u009b\u008f«\u0015Yy©i\u000b\b øê\u008fÍÿ\u0002!æ«\u0015{8®k!\u001cV¢Â×`\u0006||\u0097\u0092Mé6¾5sK÷&]ßÃÑ\u0091\\aûZûHi";
                     int var11 = "ðÒ>ÇL572Ò½*ï<²RÅ\u0092\\q\u0093Np\u000eåøÙ\u009a\u0090Q&/0°o\u008e\u008fÑ\u0018;å\u0084\u0004,DKáä\u001by\u001d\u0010\t:÷w\u0016ëi\u0001\u0000ü¸çø85ß\u0005\u0016û\u009b\u008f«\u0015Yy©i\u000b\b øê\u008fÍÿ\u0002!æ«\u0015{8®k!\u001cV¢Â×`\u0006||\u0097\u0092Mé6¾5sK÷&]ßÃÑ\u0091\\aûZûHi"
                        .length();
                     int var8 = 0;

                     label53:
                     while (true) {
                        int var36 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var36, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var12;
                        var36 = var9++;
                        long var51 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var67 = var51 ^ var6;
                           switch (var63) {
                              case 0:
                                 var25[var36] = var67;
                                 if (var8 >= var11) {
                                    f = var12;
                                    g = new Integer[18];
                                    short var26 = 29614;
                                    q = 96;
                                    short var27 = 17286;
                                    t = 2048;
                                    long[] var4 = new long[3];
                                    int var1 = 0;
                                    String var2 = "\u0011ý¤jÙqpùp±«Ã«Ü÷´Füò²\u00812ßÅ";
                                    int var3 = "\u0011ý¤jÙqpùp±«Ã«Ü÷´Füò²\u00812ßÅ".length();
                                    int var0 = 0;

                                    do {
                                       int var41 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var41 = var1++;
                                       var67 = (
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
                                       byte var65 = -1;
                                       var4[var41] = var67;
                                    } while (var0 < var3);

                                    j = var4;
                                    m = new Long[3];
                                    p = Float.NaN;
                                    M = new ArrayDeque<>();
                                    D = new Matrix4f();
                                    k = new Matrix4f();
                                    C = class_243.field_1353;
                                    V = new class_9799(65536);
                                    break label79;
                                 }
                                 break;
                              default:
                                 var25[var36] = var67;
                                 if (var8 < var11) {
                                    continue label53;
                                 }

                                 var10 = "\u008aºä\u000b0?ðk\u001bà\u009bg¹ç9¨";
                                 var11 = "\u008aºä\u000b0?ðk\u001bà\u009bg¹ç9¨".length();
                                 var8 = 0;
                           }

                           int var38 = var8;
                           var8 += 8;
                           var13 = var10.substring(var38, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var12;
                           var36 = var9++;
                           var51 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var19[var17++] = var62;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label79;
                  }

                  var16 = "²62a¹À\u0012<Ëé\u001c\u0016RA±\u0084$)pÃ³X\u000eÝ|[Å\u0005tG\u0099~b";
                  var18 = "²62a¹À\u0012<Ëé\u001c\u0016RA±\u0084$)pÃ³X\u000eÝ|[Å\u0005tG\u0099~b".length();
                  var15 = 27;
                  var23 = -1;
            }

            var10000 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -18195) & 65535;
      if (e[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 255;
            case 1 -> 141;
            case 2 -> 252;
            case 3 -> 243;
            case 4 -> 35;
            case 5 -> 70;
            case 6 -> 229;
            case 7 -> 159;
            case 8 -> 12;
            case 9 -> 131;
            case 10 -> 163;
            case 11 -> 153;
            case 12 -> 103;
            case 13 -> 146;
            case 14 -> 160;
            case 15 -> 142;
            case 16 -> 118;
            case 17 -> 183;
            case 18 -> 5;
            case 19 -> 94;
            case 20 -> 11;
            case 21 -> 225;
            case 22 -> 124;
            case 23 -> 56;
            case 24 -> 81;
            case 25 -> 204;
            case 26 -> 166;
            case 27 -> 220;
            case 28 -> 226;
            case 29 -> 113;
            case 30 -> 203;
            case 31 -> 75;
            case 32 -> 235;
            case 33 -> 224;
            case 34 -> 228;
            case 35 -> 0;
            case 36 -> 20;
            case 37 -> 57;
            case 38 -> 117;
            case 39 -> 241;
            case 40 -> 238;
            case 41 -> 31;
            case 42 -> 137;
            case 43 -> 200;
            case 44 -> 253;
            case 45 -> 171;
            case 46 -> 93;
            case 47 -> 126;
            case 48 -> 32;
            case 49 -> 174;
            case 50 -> 231;
            case 51 -> 240;
            case 52 -> 254;
            case 53 -> 132;
            case 54 -> 207;
            case 55 -> 91;
            case 56 -> 152;
            case 57 -> 122;
            case 58 -> 222;
            case 59 -> 98;
            case 60 -> 109;
            case 61 -> 21;
            case 62 -> 61;
            case 63 -> 99;
            case 64 -> 90;
            case 65 -> 54;
            case 66 -> 136;
            case 67 -> 96;
            case 68 -> 30;
            case 69 -> 4;
            case 70 -> 114;
            case 71 -> 58;
            case 72 -> 217;
            case 73 -> 187;
            case 74 -> 176;
            case 75 -> 95;
            case 76 -> 216;
            case 77 -> 214;
            case 78 -> 170;
            case 79 -> 44;
            case 80 -> 237;
            case 81 -> 106;
            case 82 -> 150;
            case 83 -> 202;
            case 84 -> 40;
            case 85 -> 149;
            case 86 -> 206;
            case 87 -> 127;
            case 88 -> 47;
            case 89 -> 133;
            case 90 -> 140;
            case 91 -> 10;
            case 92 -> 53;
            case 93 -> 242;
            case 94 -> 80;
            case 95 -> 46;
            case 96 -> 230;
            case 97 -> 175;
            case 98 -> 139;
            case 99 -> 247;
            case 100 -> 212;
            case 101 -> 148;
            case 102 -> 51;
            case 103 -> 38;
            case 104 -> 97;
            case 105 -> 6;
            case 106 -> 8;
            case 107 -> 180;
            case 108 -> 177;
            case 109 -> 215;
            case 110 -> 227;
            case 111 -> 172;
            case 112 -> 28;
            case 113 -> 39;
            case 114 -> 194;
            case 115 -> 147;
            case 116 -> 71;
            case 117 -> 125;
            case 118 -> 186;
            case 119 -> 41;
            case 120 -> 221;
            case 121 -> 43;
            case 122 -> 18;
            case 123 -> 251;
            case 124 -> 123;
            case 125 -> 179;
            case 126 -> 250;
            case 127 -> 143;
            case 128 -> 181;
            case 129 -> 246;
            case 130 -> 79;
            case 131 -> 108;
            case 132 -> 84;
            case 133 -> 66;
            case 134 -> 178;
            case 135 -> 83;
            case 136 -> 248;
            case 137 -> 102;
            case 138 -> 3;
            case 139 -> 182;
            case 140 -> 89;
            case 141 -> 87;
            case 142 -> 37;
            case 143 -> 239;
            case 144 -> 211;
            case 145 -> 213;
            case 146 -> 29;
            case 147 -> 161;
            case 148 -> 64;
            case 149 -> 168;
            case 150 -> 188;
            case 151 -> 60;
            case 152 -> 191;
            case 153 -> 145;
            case 154 -> 233;
            case 155 -> 24;
            case 156 -> 209;
            case 157 -> 158;
            case 158 -> 195;
            case 159 -> 85;
            case 160 -> 157;
            case 161 -> 135;
            case 162 -> 129;
            case 163 -> 92;
            case 164 -> 164;
            case 165 -> 105;
            case 166 -> 69;
            case 167 -> 205;
            case 168 -> 74;
            case 169 -> 138;
            case 170 -> 78;
            case 171 -> 14;
            case 172 -> 196;
            case 173 -> 154;
            case 174 -> 27;
            case 175 -> 218;
            case 176 -> 63;
            case 177 -> 82;
            case 178 -> 185;
            case 179 -> 219;
            case 180 -> 236;
            case 181 -> 59;
            case 182 -> 208;
            case 183 -> 9;
            case 184 -> 1;
            case 185 -> 33;
            case 186 -> 223;
            case 187 -> 128;
            case 188 -> 162;
            case 189 -> 62;
            case 190 -> 77;
            case 191 -> 199;
            case 192 -> 36;
            case 193 -> 116;
            case 194 -> 201;
            case 195 -> 192;
            case 196 -> 65;
            case 197 -> 16;
            case 198 -> 234;
            case 199 -> 189;
            case 200 -> 7;
            case 201 -> 144;
            case 202 -> 23;
            case 203 -> 210;
            case 204 -> 50;
            case 205 -> 67;
            case 206 -> 13;
            case 207 -> 111;
            case 208 -> 55;
            case 209 -> 104;
            case 210 -> 173;
            case 211 -> 101;
            case 212 -> 115;
            case 213 -> 22;
            case 214 -> 249;
            case 215 -> 245;
            case 216 -> 15;
            case 217 -> 112;
            case 218 -> 244;
            case 219 -> 107;
            case 220 -> 232;
            case 221 -> 184;
            case 222 -> 169;
            case 223 -> 72;
            case 224 -> 119;
            case 225 -> 25;
            case 226 -> 151;
            case 227 -> 190;
            case 228 -> 34;
            case 229 -> 26;
            case 230 -> 155;
            case 231 -> 49;
            case 232 -> 193;
            case 233 -> 19;
            case 234 -> 165;
            case 235 -> 2;
            case 236 -> 121;
            case 237 -> 73;
            case 238 -> 45;
            case 239 -> 120;
            case 240 -> 52;
            case 241 -> 167;
            case 242 -> 130;
            case 243 -> 198;
            case 244 -> 197;
            case 245 -> 42;
            case 246 -> 156;
            case 247 -> 100;
            case 248 -> 86;
            case 249 -> 76;
            case 250 -> 48;
            case 251 -> 110;
            case 252 -> 17;
            case 253 -> 88;
            case 254 -> 134;
            default -> 68;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6849;
      if (g[var3] == null) {
         g[var3] = (int)(f[var3] ^ var1);
      }

      return g[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 8780) & 32767;
      if (m[var3] == null) {
         m[var3] = j[var3] ^ var1;
      }

      return m[var3];
   }

   public static enum r {
      M(),
      H(),
      X(),
      g(),
      K;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[5];
         int var4 = 0;
         String var3 = "[E`~Z\u0006\\IgoE[\b_\\r|BD\u000e_";
         int var5 = "[E`~Z\u0006\\IgoE[\b_\\r|BD\u000e_".length();
         char var2 = 5;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_2 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 12;
                        case 1 -> 12;
                        case 2 -> 51;
                        case 3 -> 46;
                        case 4 -> 9;
                        case 5 -> 8;
                        default -> 75;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var30 = var22;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {





                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "IAqk[[\u0004BC}k";
                     var5 = "IAqk[[\u0004BC}k".length();
                     var2 = 6;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   private static record v(class_243 i, float o, float m, boolean n, int N, int a, float L) {
      public class_243 at() {
         return this.i;
      }

      public float angle() {
         return this.o;
      }

      public float born() {
         return this.m;
      }

      public boolean crit() {
         return this.n;
      }

      public int light() {
         return this.N;
      }

      public int deep() {
         return this.a;
      }

      public float length() {
         return this.L;
      }
   }
}
