package dev.purxiy.features.jumpcircles;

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
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10789;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class JumpcirclesPipeline {
   private static final int P;
   private static final int Q;
   private static final double D = 0.015;
   private static final float l = 0.14F;
   private static final float m = 0.034F;
   private static final float h = 0.26F;
   private static final float b = 0.18F;
   private static final double i = 64.0;
   private static final RenderPipeline C;
   private static final List<JumpcirclesPipeline.Inner_r> u;
   private static final Int2ObjectMap<JumpcirclesPipeline.s> y;
   @Nullable
   private static class_638 N;
   private static boolean A;
   private static final Matrix4f d;
   private static final Matrix4f f;
   private static double j;
   private static double x;
   private static double T;
   @Nullable
   private static GpuBufferSlice r;
   private static GpuBuffer z;
   private static ByteBuffer W;
   private static String K;
   private static float V;
   private static boolean M;
   private static long L;
   private static boolean k;
   private static boolean I;
   @Nullable
   private static GpuQuery O;
   private static double F;
   private static int e;
   static JumpCirclesModule g;
   private static ModuleContext Y;
   private static int S;
   private static int v;
   public static boolean J;
   private static final String[] a;
   private static final String[] c;
   private static final long[] n;
   private static final Integer[] o;
   private static final long p;

   private JumpcirclesPipeline() {
   }

   public static void onJump(class_1309 var0) {
      long var1 = 12787724189338L;
      long var3 = var1 ^ 84153045180786L;
      class_310 var5 = class_310.method_1551();
      if (var0 == var5.field_1724 && g.enabled() && !var0.method_7325()) {
         T(var3, var0.method_23317(), var0.method_23318(), var0.method_23321());
      }
   }

   public static void preview(class_1309 var0, double var1, double var3) {
      long var5 = 20679203342220L;
      long var7 = var5 ^ 94450475685988L;
      T(var7, var0.method_23317() + var1, var0.method_23318(), var0.method_23321() + var3);
   }

   private static void T(long var0, double var2, double var4, double var6) {
      boolean var8 = false;
      if (var0 > 0L) {
         int var10000 = u.size();
         short var10001 = 12215;
         long var10002 = 4461461973983356200L ^ var0;
         if (var10000 >= 32) {
            u.removeFirst();
         }

         u.add(new JumpcirclesPipeline.Inner_r(var2, var4, var6, System.nanoTime(), ThreadLocalRandom.current().nextFloat()));
      }
   }

   private static void C(class_310 var0, long var1, class_638 var3) {
      long var6 = var1 ^ 108559210247413L;
      boolean var8 = false;
      if (g.z.enabled() && var0.field_1724 != null) {
         int var9 = 0;
         Iterator var10 = var3.method_18456().iterator();

         while (true) {
            if (!var10.hasNext()) {
               if (var1 > 0L && y.size() > var9) {
                  y.values().removeIf(var2 -> {
                     boolean var3x = false;
                     return !var2.D;
                  });
               }
               break;
            }

            class_742 var11 = (class_742)var10.next();
            boolean var10000 = false;
            if (var1 >= 1L) {
               if (false) {
                  break;
               }

               var10000 = false;
            }

            if (!var10000) {
               if (var11 == var0.field_1724) {
                  continue;
               }

               M(var0.field_1724, var11, var6);
            }

            var9++;
         }

         ObjectIterator var13 = y.values().iterator();

         while (var13.hasNext()) {
            JumpcirclesPipeline.s var14 = (JumpcirclesPipeline.s)var13.next();
            var14.D = false;
            if (false) {
               break;
            }
         }
      } else {
         y.clear();
      }
   }

   private static void M(class_746 var0, class_1309 var1, long var2) {
      long var4 = var2 ^ 94287632801672L;
      boolean var6 = false;
      JumpcirclesPipeline.s var7 = (JumpcirclesPipeline.s)y.get(var1.method_5628());
      if (true) {
         JumpcirclesPipeline.s var10000 = var7;
         if (var2 > 1L) {
            if (var7 == null) {
               y.put(var1.method_5628(), new JumpcirclesPipeline.s(var1));
               return;
            }

            var10000 = var7;
         }

         var10000.D = true;
      }

      if (var1.field_6012 != var7.K) {
         boolean var8;
         JumpcirclesPipeline.s var12;
         label92: {
            var7.K = var1.field_6012;
            var8 = var1.method_24828();
            if (var8) {
               var12 = var7;
               if (var2 < 0L) {
                  break label92;
               }

               var7.stand(var1);
            } else if (var7.d) {
               var7.y = var1.field_6012;
               var7.z = true;
            }

            var12 = var7;
         }

         var12.d = var8;
         if (var7.z && !var8) {
            double var9;
            label102: {
               var9 = var1.method_23318() - var7.T;
               double var16;
               int var13 = (var16 = var9 - 0.08) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (var2 > 0L) {
                  if (var13 <= 0) {
                     break label102;
                  }

                  var7.z = false;
                  var13 = ((var1.method_5756(var0)) ? 1 : 0);
               }

               boolean var11 = var13 != 0
                  || var1.method_7325()
                  || var1.method_5765()
                  || var1.method_5799()
                  || var1.method_6128()
                  || var1.field_6235 > 0
                  || var1.method_5858(var0) > 4096.0;
               boolean var14 = var11;
               if (var2 >= 1L) {
                  if (!var11) {
                     T(var4, var7.S, var7.T, var7.b);
                  }

                  var14 = false;
               }

               if (!var14) {
                  return;
               }
            }

            label63: {
               double var17;
               int var15 = (var17 = var9 - -0.08) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
               byte var10001 = 0;
               if (var2 > 1L) {
                  if (true) {
                     if (var15 < 0) {
                        break label63;
                     }

                     var15 = var1.field_6012 - var7.y;
                  }

                  var10001 = 4;
               }

               if (var15 <= var10001) {
                  return;
               }
            }

            var7.z = false;
         }
      }
   }

   public static void clear() {
      u.clear();
      y.clear();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      A = g.enabled();
      if (A) {
         d.set(var2).mul(var1);
         d.invert(f);
         class_243 var4 = var0.method_71156();
         j = var4.field_1352;
         x = var4.field_1351;
         T = var4.field_1350;
         r = var3;
      }
   }

   public static void render() {
      long var0 = 87306216548809L;
      int var2 = (int)((var0 ^ 109099063781320L) >>> 32);
      long var3 = (var0 ^ 109099063781320L) << 32 >>> 32;
      long var5 = var0 ^ 69497980411228L;
      long var9 = var0 ^ 227637441242L;
      boolean var11 = A;
      A = false;
      class_310 var12 = class_310.method_1551();
      class_638 var13 = var12.field_1687;
      if (var13 != N) {
         N = var13;
         clear();
      }

      if (var11 && var13 != null) {
         C(var12, var5, var13);
         long var14 = System.nanoTime();
         float var16 = g.c.floatValue();
         u.removeIf(var5x -> {
            long var6 = var9 ^ 49234408603470L;
            boolean var8 = false;
            return y(var5x, var14, var16, var6) >= 1.0F;
         });
         if (!u.isEmpty() && RenderSystem.getDevice().precompilePipeline(C).isValid()) {
            try {
               d(var12, var2, var14, var3, var16);
            } catch (Throwable var19) {
               metric("draw_failures");
               String var18 = var19.toString();
               if (!var18.equals(K)) {
                  K = var18;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy jump circles failed", var19);
               }
            }
         }
      } else {
         if (!u.isEmpty() || !y.isEmpty()) {
            clear();
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void d(class_310 var0, int var1, long var2, long var4, float var6) {
      int var0x = 0;
      int var2x = 0;
      RenderPass var77 = null;
      Throwable var76 = null;
      long var7 = (long)var1 << 32 | var4 << 32 >>> 32;
      long var9 = var7 ^ 87737015331420L;
      long var10001 = var7 ^ 10520300768445L;
      int var11 = (int)((var7 ^ 10520300768445L) >>> 48);
      int var12 = (int)((var7 ^ 10520300768445L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      var10001 = var7 ^ 123709732189355L;
      int var14 = (int)((var7 ^ 123709732189355L) >>> 48);
      int var15 = (int)((var7 ^ 123709732189355L) << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var7 ^ 119240384164028L;
      long var19 = var7 ^ 101145372903704L;
      class_276 var23 = var0.method_1522();
      GpuTextureView var24 = var23.method_71639();
      byte var22 = 0;
      GpuTextureView var25 = var23.method_71640();
      GpuTextureView var10000 = var24;
      if (var22 == 0) {
         if (var24 == null) {
            return;
         }

         var10000 = var25;
      }

      if (var10000 != null && r != null) {
         JumpcirclesCustom var27;
         float var28;
         float var29;
         float var30;
         float var31;
         label289: {
            JumpCirclesModule var26 = g;
            int var70 = var22;
            var27 = dev.purxiy.features.jumpcircles.JumpcirclesCustom.resolve(var26.G.get(), var26.u.argb());
            var28 = var26.r.floatValue();
            var29 = var26.U.floatValue();
            var30 = 0.034F * (float)Math.sqrt((double)(var28 / 1.2F));
            var31 = 0.26F * (0.35F + 0.65F * var29) * (float)Math.sqrt((double)(var28 / 1.2F));
            if (var1 > 0) {
               if (var22 == 0) {
                  GpuBuffer var71 = z;
                  if (var1 > 0) {
                     if (z != null) {
                        break label289;
                     }

                     var71 = RenderSystem.getDevice()
                        .createBuffer(
                           dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(-632674890 - -((char)-16134), -632674890 - -27434, (int)var17)),
                           a(20156, 1942919428081423813L ^ var7),
                           p
                        );
                  }

                  z = var71;
               }

               var70 = a(23567, 6605480484957489021L ^ var7);
            }

            W = MemoryUtil.memAlloc(var70);
         }

         Std140Builder var32 = Std140Builder.intoBuffer(W.clear())
            .putMat4f(d)
            .putMat4f(f)
            .putVec4((float)var23.field_1482, (float)var23.field_1481, (float)u.size(), var31)
            .putVec4(
               X(var27.r, a(31001, 891858641166312045L ^ var7), var19), X(var27.r, a(19231, 9207186550532444264L ^ var7), var19), X(var27.r, 0, var19), var29
            )
            .putVec4(
               X(var27.h, a(31786, 6664466966743164761L ^ var7), var19), X(var27.h, a(981, 7595593693948401834L ^ var7), var19), X(var27.h, 0, var19), 0.0F
            )
            .putVec4(
               X(var27.P, a(31786, 6664466966743164761L ^ var7), var19), X(var27.P, a(981, 7595593693948401834L ^ var7), var19), X(var27.P, 0, var19), 0.0F
            );
         int var33 = 0;

         while (true) {
            label277:
            if (var33 < a(27397, 4331508084578103408L ^ var7)) {
               int var72 = var33;
               if (var4 >= 1L) {
                  if (var33 < u.size()) {
                     JumpcirclesPipeline.Inner_r var51 = u.get(var33);
                     float var54 = y(var51, var2, var6, var9);
                     float var57 = 1.0F - (1.0F - var54) * (1.0F - var54) * (1.0F - var54);
                     float var59 = var28 * (0.14F + 0.86F * var57);
                     float var62 = J(0.0F, 0.07F, var54);
                     float var64 = 1.0F - J(0.38F, 1.0F, var54);
                     var32.putVec4((float)(var51.G - j), (float)(var51.B + 0.015 - x), (float)(var51.X - T), var59)
                        .putVec4(var30 * 0.5F * (1.0F - 0.5F * var54), var62 * var64, var54, var51.z_ + 0.18F * var57);
                     var33++;
                     if (var22 == 0) {
                        continue;
                     }
                     break label277;
                  }

                  var32.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                  if (var4 < 1L) {
                     if (var22 == 0) {
                        continue;
                     }
                     break label277;
                  }

                  var72 = var22;
               }

               if (var72 != 0) {
                  JumpcirclesPipeline.Inner_r var34 = u.get(var33);
                  float var35 = y(var34, var2, var6, var9);
                  float var36 = 1.0F - (1.0F - var35) * (1.0F - var35) * (1.0F - var35);
                  float var37 = var28 * (0.14F + 0.86F * var36);
                  float var38 = J(0.0F, 0.07F, var35);
                  float var39 = 1.0F - J(0.38F, 1.0F, var35);
                  var32.putVec4((float)(var34.G - j), (float)(var34.B + 0.015 - x), (float)(var34.X - T), var37)
                     .putVec4(var30 * 0.5F * (1.0F - 0.5F * var35), var38 * var39, var35, var34.z_ + 0.18F * var36);
                  var33++;
                  if (var22 == 0) {
                     continue;
                  }
               } else {
                  var33++;
                  if (var22 == 0) {
                     continue;
                  }
               }
            }

            do {
               GpuDevice var73 = RenderSystem.getDevice();
               if (var4 > 0L) {
                  GpuQuery var74 = null;
                  CommandEncoder var50 = null;
                  label239: {
                     var50 = var73.createCommandEncoder();
                     if (var1 >= 0) {
                        if (var22 != 0) {
                           var74 = K((short)var14, var50, var15, (short)var16);
                           break label239;
                        }

                        var50.writeToBuffer(z.slice(), var32.get());
                     }

                     var74 = null;
                  }

                  GpuQuery var53 = var74;
                  boolean var45 = false /* VF: Semaphore variable */;

                  try {
                     label305: {
                        var45 = true;
                        RenderPass var56 = var50.createRenderPass(() -> {
                           long var3 = (long)var0x << 48 | (long)var12 << 32 >>> 16 | (long)var2x << 48 >>> 48;
                           return a(2017298370 - 27934, -2017298370 - -17386, (int)var3);
                        }, var24, OptionalInt.empty());

                        label306: {
                           try {
                              var56.setPipeline(C);
                              if (var1 >= 0) {
                                 if (var22 != 0) {
                                    var45 = false;
                                    break label305;
                                 }

                                 RenderSystem.bindDefaultUniforms(var56);
                                 var56.setUniform(a(184022280 - (char)-24834, 184022280 - (char)-4996, (int)var7), r);
                                 var56.setUniform(a(184022280 - (char)-24833, -184022280 - -((char)-6392), (int)var7), z);
                                 var77 = var56;
                                 if (var1 <= 0) {
                                    break label306;
                                 }

                                 var56.bindTexture(
                                    a(184022280 - (char)-24848, 184022280 - 31397, (int)var7),
                                    var25,
                                    RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                                 );
                                 int var78 = 184022280 - (char)-24831;
                                 var56.draw(0, u.size() * a(28025, 8245095801902216706L ^ var7));
                                 metric(a(var78, -184022280 - -((char)-17188), (int)var7));
                              }
                           } catch (Throwable var48) {
                              if (var22 == 0) {
                                 label205: {
                                    RenderPass var75 = var56;
                                    if (var1 > 0) {
                                       if (var56 == null) {
                                          throw var48;
                                       }

                                       try {
                                          var75 = var56;
                                       } catch (Throwable var47) {
                                          var76 = var47;
                                          boolean var81 = false;
                                          break label205;
                                       }
                                    }

                                    try {
                                       var75.close();
                                       throw var48;
                                    } catch (Throwable var46) {
                                       var76 = var46;
                                       boolean var82 = false;
                                    }
                                 }

                                 Throwable var61 = var76;
                                 var48.addSuppressed(var61);
                              }

                              throw var48;
                           }

                           if (var56 == null) {
                              var45 = false;
                              break label305;
                           }

                           var77 = var56;
                        }

                        var77.close();
                        var45 = false;
                     }
                  } finally {
                     if (var45) {
                        label195: {
                           if (var22 == 0) {
                              if (var53 == null) {
                                 break label195;
                              }

                              var50.timerQueryEnd(var53);
                           }

                           O = var53;
                        }
                     }
                  }

                  GpuQuery var79 = var53;
                  if (var22 == 0) {
                     if (var53 == null) {
                        return;
                     }

                     var50.timerQueryEnd(var53);
                     var79 = var53;
                  }

                  O = var79;
                  return;
               }

               JumpcirclesPipeline.Inner_r var52 = (JumpcirclesPipeline.Inner_r)(Object)var73;
               float var55 = y(var52, var2, var6, var9);
               float var58 = 1.0F - (1.0F - var55) * (1.0F - var55) * (1.0F - var55);
               float var60 = var28 * (0.14F + 0.86F * var58);
               float var63 = J(0.0F, 0.07F, var55);
               float var65 = 1.0F - J(0.38F, 1.0F, var55);
               var32.putVec4((float)(var52.G - j), (float)(var52.B + 0.015 - x), (float)(var52.X - T), var60)
                  .putVec4(var30 * 0.5F * (1.0F - 0.5F * var55), var63 * var65, var55, var52.z_ + 0.18F * var58);
               var33++;
            } while (var22 == 0);
         }
      }
   }

   @Nullable
   private static GpuQuery K(short var0, CommandEncoder var1, int var2, short var3) {
      long var4 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      if (O != null) {
         int var8;
         label31: {
            OptionalLong var7 = O.getValue();
            var8 = 0;
            if (var3 > 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  O.close();
                  O = null;
                  F = F + (double)var7.getAsLong() / 1000000.0;
               }

               var8 = e;
               if (var0 < 0) {
                  break label31;
               }

               var8 = ++e;
            }

            if (var8 != a(24794, 7456773059009007361L ^ var4)) {
               return var1.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(1616093100 - 32008, -1616093100 - -28471, (int)var4),
                  String.format(Locale.ROOT, a(1616093100 - 32002, -1616093100 - -28502, (int)var4), F / (double)e),
                  u.size()
               );
            F = 0.0;
            var8 = 0;
         }

         e = var8;
      }

      return var1.timerQueryBegin();
   }

   private static float y(JumpcirclesPipeline.Inner_r var0, long var1, float var3, long var4) {
      boolean var6 = false;
      float var10000 = V;
      float var10001 = 0.0F;
      if (var4 > 0L) {
         if (V >= 0.0F) {
            return V;
         }

         var10000 = (float)(var1 - var0.h);
         var10001 = 1.0E9F;
      }

      return var10000 / var10001 / var3;
   }

   private static float J(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float X(int var0, int var1, long var2) {
      return (float)(var0 >>> var1 & a(20621, 7007017484731368164L ^ var2)) / 255.0F;
   }

   public static void install(JumpCirclesModule var0, ModuleContext var1) {
      g = var0;
      Y = var1;
   }

   public static void metric(String var0) {
      if (Y != null) {
         Y.metric(var0, var0.equals("drawn") ? (double)(++S) : (double)(++v));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         if (C != null) {
            MixinPipeline.release(C);
         }
      } catch (Exception var46) {
         var2++;
      } finally {
         ;
      }

      try {
         if (O != null) {
            O.close();
         }
      } catch (Exception var44) {
         var2++;
      } finally {
         O = null;
      }

      try {
         if (z != null) {
            z.close();
         }
      } catch (Exception var42) {
         var2++;
      } finally {
         z = null;
      }

      try {
         if (W != null) {
            MemoryUtil.memFree(W);
         }
      } catch (Exception var40) {
         var2++;
      } finally {
         W = null;
      }

      clear();
      N = null;
      A = false;
      g = null;
      Y = null;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      long var13 = 15977918887149L;
      String[] var11 = new String[18];
      int var9 = 0;
      String var8 = "mY%\u001d\u000e\u0086\u0012\u001a\u0011H4áôÆ'\u008fÖ\u0015\u0098\u0015½\u0016ZI\u0019á\u0092?xR\u008f\b\u0005á}\u008e\u0000\u0090O\rÊÖp\u0004ãTt \u0092\u0085Tñî\u0003ÜhÒ\u0005á~\u0015\u0011~\u0013w\u0019f\u0015f\u0087u%ÂNfÖúJËS\u0089\u0095\\3Î\u0085Q\u0086\u0080õ©kY\u0087\u0015ï\u0094m\u0006·0\tkù\u008dÐÕ\u008e\u0090yÙ¨¦Ò\u000e@\u007f/ÛV\u0010¡Æã\u0013@Ôe\u000e\u0099sJ\u0090p\u008d\u001f§U\u009bÑÔÐÙ¾ÍFP\u0080Lk\u0014ªX\\¼ÊÊ\u0017\\\u0091åÕÒ¤\u0092\u0088w\u0004r¶\\Î\u0011\u00ad\bhsáæ^\u007f]Ð#82ýÿèÍ\u0011õzc=\u0080/rFØ÷\u0093Ü$a={\u0095\u0011\u00140\n0ë#®®\u0086ÞÆ3ª\u009cìÄ¯\f¦ûÈWðhÇ°ø\u001a\u0091/\u001ay\u009d§\u0085^\u0095rg\"\u0006zßyk»w\u0087\u0011\u009dà\u0015°\\\u0097?\u0088\u0005ýý\u0096a\u000e\u0003}÷æ";
      int var10 = "mY%\u001d\u000e\u0086\u0012\u001a\u0011H4áôÆ'\u008fÖ\u0015\u0098\u0015½\u0016ZI\u0019á\u0092?xR\u008f\b\u0005á}\u008e\u0000\u0090O\rÊÖp\u0004ãTt \u0092\u0085Tñî\u0003ÜhÒ\u0005á~\u0015\u0011~\u0013w\u0019f\u0015f\u0087u%ÂNfÖúJËS\u0089\u0095\\3Î\u0085Q\u0086\u0080õ©kY\u0087\u0015ï\u0094m\u0006·0\tkù\u008dÐÕ\u008e\u0090yÙ¨¦Ò\u000e@\u007f/ÛV\u0010¡Æã\u0013@Ôe\u000e\u0099sJ\u0090p\u008d\u001f§U\u009bÑÔÐÙ¾ÍFP\u0080Lk\u0014ªX\\¼ÊÊ\u0017\\\u0091åÕÒ¤\u0092\u0088w\u0004r¶\\Î\u0011\u00ad\bhsáæ^\u007f]Ð#82ýÿèÍ\u0011õzc=\u0080/rFØ÷\u0093Ü$a={\u0095\u0011\u00140\n0ë#®®\u0086ÞÆ3ª\u009cìÄ¯\f¦ûÈWðhÇ°ø\u001a\u0091/\u001ay\u009d§\u0085^\u0095rg\"\u0006zßyk»w\u0087\u0011\u009dà\u0015°\\\u0097?\u0088\u0005ýý\u0096a\u000e\u0003}÷æ"
         .length();
      char var7 = 17;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label65: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var12 = 0;
               var50 = var29;
               int _vf_len_1 = var10003;
               char[] var67;
               int var10004;
               if (var10003 <= 1) {
                  var67 = var29;
                  var10004 = var12;
               } else {
                  var50 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var67 = var29;
                  var10004 = var12;
               }

               while (true) {
                  var67[var10004] = (char)(var67[var10004] ^ switch (var12 % 7) {
                     case 0 -> 101;
                     case 1 -> 127;
                     case 2 -> 12;
                     case 3 -> 122;
                     case 4 -> 126;
                     case 5 -> 100;
                     default -> 18;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var67 = var50;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var67 = var50;
                     var10004 = var12;
                  }
               }
            }

            String var74 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var74;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[18];
                     long[] var4 = new long[13];
                     int var1 = 0;
                     String var2 = "l9Á\u0012V×Ý¥\u0080rN±ØpyQ\u001bÄ#G\u0082\u0082qïîyã$®\u0091Á¶í¨|?áçj\u008c\t2¶1\u001b\u0081\u008e\rK«.m\u007fØJ¼J\u0092\u001f?TNX\u0091çf\u0090î§¨ÌèE&4¦ÆÐ&À=l\nÓ-%o¡";
                     int var3 = "l9Á\u0012V×Ý¥\u0080rN±ØpyQ\u001bÄ#G\u0082\u0082qïîyã$®\u0091Á¶í¨|?áçj\u008c\t2¶1\u001b\u0081\u008e\rK«.m\u007fØJ¼J\u0092\u001f?TNX\u0091çf\u0090î§¨ÌèE&4¦ÆÐ&À=l\nÓ-%o¡"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var36 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var36 = var1++;
                        long var56 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var75 = -1;

                        while (true) {
                           long var84 = var56 ^ var13;
                           switch (var75) {
                              case 0:
                                 var19[var36] = var84;
                                 if (var0 >= var3) {
                                    n = var4;
                                    o = new Integer[13];
                                    short var20 = 5883;
                                    P = 32;
                                    short var21 = 918;
                                    Q = 1216;
                                    long var58 = 15977918885933L ^ var13;
                                    int var41 = -1;
                                    p = var58;
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = 640539090 - 11502;
                                    int var59 = -640539090 - -6538;
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/jump_circles"));
                                    var41 = 640539090 - 11494;
                                    int var60 = -640539090 + -9417;
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/jump_circles"));
                                    var41 = 640539090 - 11491;
                                    int var61 = 640539090 + 1164;
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/jump_circles"));
                                    var41 = 640539090 - 11496;
                                    int var62 = -640539090 - -17869;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("Fog", class_10789.field_60031);
                                    var41 = 640539090 - 11492;
                                    int var63 = -640539090 + -8441;
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyJumpCircles", class_10789.field_60031);
                                    var41 = 640539090 - 11497;
                                    int var64 = -640539090 + -7866;
                                    int var82 = (int)var13;
                                    C = var27.withSampler("DepthSampler")
                                       .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    u = new ArrayList<>();
                                    y = new Int2ObjectOpenHashMap();
                                    d = new Matrix4f();
                                    f = new Matrix4f();
                                    V = -1.0F;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ØGÐ½0ý·Oü\u0012\u0001B\u009d'\"N";
                                 var3 = "ØGÐ½0ý·Oü\u0012\u0001B\u009d'\"N".length();
                                 var0 = 0;
                           }

                           int var38 = var0;
                           var0 += 8;
                           var5 = var2.substring(var38, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var36 = var1++;
                           var56 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var75 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var74;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u0011\u0084ª¦ÿñFë¤\u0097ªíc-ø¿ï\b\u0090\f\u008fÚísTìS j\bÃm";
                  var10 = "\u0011\u0084ª¦ÿñFë¤\u0097ªíc-ø¿ï\b\u0090\f\u008fÚísTìS j\bÃm".length();
                  var7 = 19;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 22536) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 99;
            case 1 -> 201;
            case 2 -> 98;
            case 3 -> 197;
            case 4 -> 176;
            case 5 -> 243;
            case 6 -> 168;
            case 7 -> 181;
            case 8 -> 169;
            case 9 -> 48;
            case 10 -> 166;
            case 11 -> 75;
            case 12 -> 190;
            case 13 -> 85;
            case 14 -> 94;
            case 15 -> 123;
            case 16 -> 32;
            case 17 -> 229;
            case 18 -> 27;
            case 19 -> 152;
            case 20 -> 182;
            case 21 -> 162;
            case 22 -> 150;
            case 23 -> 206;
            case 24 -> 184;
            case 25 -> 31;
            case 26 -> 21;
            case 27 -> 47;
            case 28 -> 223;
            case 29 -> 70;
            case 30 -> 39;
            case 31 -> 148;
            case 32 -> 158;
            case 33 -> 16;
            case 34 -> 103;
            case 35 -> 247;
            case 36 -> 163;
            case 37 -> 6;
            case 38 -> 154;
            case 39 -> 29;
            case 40 -> 36;
            case 41 -> 78;
            case 42 -> 159;
            case 43 -> 218;
            case 44 -> 46;
            case 45 -> 186;
            case 46 -> 120;
            case 47 -> 76;
            case 48 -> 209;
            case 49 -> 44;
            case 50 -> 173;
            case 51 -> 33;
            case 52 -> 3;
            case 53 -> 118;
            case 54 -> 195;
            case 55 -> 231;
            case 56 -> 245;
            case 57 -> 151;
            case 58 -> 185;
            case 59 -> 126;
            case 60 -> 56;
            case 61 -> 107;
            case 62 -> 93;
            case 63 -> 22;
            case 64 -> 87;
            case 65 -> 232;
            case 66 -> 205;
            case 67 -> 251;
            case 68 -> 224;
            case 69 -> 215;
            case 70 -> 7;
            case 71 -> 62;
            case 72 -> 108;
            case 73 -> 104;
            case 74 -> 235;
            case 75 -> 110;
            case 76 -> 140;
            case 77 -> 10;
            case 78 -> 59;
            case 79 -> 213;
            case 80 -> 41;
            case 81 -> 135;
            case 82 -> 175;
            case 83 -> 109;
            case 84 -> 100;
            case 85 -> 248;
            case 86 -> 208;
            case 87 -> 52;
            case 88 -> 132;
            case 89 -> 114;
            case 90 -> 149;
            case 91 -> 179;
            case 92 -> 233;
            case 93 -> 249;
            case 94 -> 11;
            case 95 -> 171;
            case 96 -> 124;
            case 97 -> 222;
            case 98 -> 106;
            case 99 -> 136;
            case 100 -> 28;
            case 101 -> 51;
            case 102 -> 187;
            case 103 -> 113;
            case 104 -> 147;
            case 105 -> 134;
            case 106 -> 139;
            case 107 -> 128;
            case 108 -> 1;
            case 109 -> 212;
            case 110 -> 194;
            case 111 -> 144;
            case 112 -> 43;
            case 113 -> 183;
            case 114 -> 63;
            case 115 -> 34;
            case 116 -> 112;
            case 117 -> 58;
            case 118 -> 4;
            case 119 -> 95;
            case 120 -> 49;
            case 121 -> 50;
            case 122 -> 196;
            case 123 -> 250;
            case 124 -> 133;
            case 125 -> 228;
            case 126 -> 204;
            case 127 -> 97;
            case 128 -> 90;
            case 129 -> 161;
            case 130 -> 157;
            case 131 -> 67;
            case 132 -> 14;
            case 133 -> 37;
            case 134 -> 189;
            case 135 -> 160;
            case 136 -> 0;
            case 137 -> 71;
            case 138 -> 146;
            case 139 -> 167;
            case 140 -> 236;
            case 141 -> 105;
            case 142 -> 35;
            case 143 -> 127;
            case 144 -> 192;
            case 145 -> 191;
            case 146 -> 60;
            case 147 -> 19;
            case 148 -> 145;
            case 149 -> 2;
            case 150 -> 240;
            case 151 -> 164;
            case 152 -> 217;
            case 153 -> 210;
            case 154 -> 143;
            case 155 -> 13;
            case 156 -> 130;
            case 157 -> 69;
            case 158 -> 174;
            case 159 -> 40;
            case 160 -> 230;
            case 161 -> 42;
            case 162 -> 156;
            case 163 -> 89;
            case 164 -> 207;
            case 165 -> 137;
            case 166 -> 202;
            case 167 -> 57;
            case 168 -> 153;
            case 169 -> 199;
            case 170 -> 225;
            case 171 -> 38;
            case 172 -> 241;
            case 173 -> 155;
            case 174 -> 253;
            case 175 -> 15;
            case 176 -> 198;
            case 177 -> 227;
            case 178 -> 65;
            case 179 -> 203;
            case 180 -> 244;
            case 181 -> 188;
            case 182 -> 170;
            case 183 -> 252;
            case 184 -> 193;
            case 185 -> 142;
            case 186 -> 12;
            case 187 -> 115;
            case 188 -> 101;
            case 189 -> 45;
            case 190 -> 61;
            case 191 -> 81;
            case 192 -> 214;
            case 193 -> 96;
            case 194 -> 165;
            case 195 -> 18;
            case 196 -> 24;
            case 197 -> 83;
            case 198 -> 54;
            case 199 -> 237;
            case 200 -> 221;
            case 201 -> 72;
            case 202 -> 68;
            case 203 -> 92;
            case 204 -> 84;
            case 205 -> 122;
            case 206 -> 25;
            case 207 -> 220;
            case 208 -> 219;
            case 209 -> 64;
            case 210 -> 211;
            case 211 -> 77;
            case 212 -> 254;
            case 213 -> 73;
            case 214 -> 238;
            case 215 -> 30;
            case 216 -> 17;
            case 217 -> 125;
            case 218 -> 239;
            case 219 -> 55;
            case 220 -> 111;
            case 221 -> 80;
            case 222 -> 20;
            case 223 -> 79;
            case 224 -> 116;
            case 225 -> 246;
            case 226 -> 226;
            case 227 -> 53;
            case 228 -> 66;
            case 229 -> 8;
            case 230 -> 102;
            case 231 -> 216;
            case 232 -> 172;
            case 233 -> 74;
            case 234 -> 180;
            case 235 -> 242;
            case 236 -> 5;
            case 237 -> 121;
            case 238 -> 119;
            case 239 -> 234;
            case 240 -> 255;
            case 241 -> 86;
            case 242 -> 141;
            case 243 -> 9;
            case 244 -> 177;
            case 245 -> 131;
            case 246 -> 178;
            case 247 -> 117;
            case 248 -> 129;
            case 249 -> 88;
            case 250 -> 91;
            case 251 -> 26;
            case 252 -> 23;
            case 253 -> 200;
            case 254 -> 138;
            default -> 82;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21874;
      if (o[var3] == null) {
         o[var3] = (int)(n[var3] ^ var1);
      }

      return o[var3];
   }

   private static record Inner_r(double G, double B, double X, long h, float z_) {
      public double x() {
         return this.G;
      }

      public double y() {
         return this.B;
      }

      public double z() {
         return this.X;
      }

      public long born() {
         return this.h;
      }

      public float spin() {
         return this.z_;
      }
   }

   private static final class s {
      double S;
      double T;
      double b;
      boolean d;
      boolean z;
      int y;
      int K;
      boolean D = true;

      s(class_1309 var1) {
         this.stand(var1);
         this.d = var1.method_24828();
         this.K = var1.field_6012;
      }

      void stand(class_1309 var1) {
         this.S = var1.method_23317();
         this.T = var1.method_23318();
         this.b = var1.method_23321();
         this.z = false;
      }
   }
}
