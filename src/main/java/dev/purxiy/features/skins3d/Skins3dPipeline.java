package dev.purxiy.features.skins3d;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class Skins3dPipeline {
   static final float m = 33.0F;
   private static final int i;
   private static final int u;
   private static final int v;
   private static final RenderPipeline k;
   private static final int K;
   private static final Map<String, Skins3dPipeline.Inner_l> g;
   @Nullable
   private static Skins3dPipeline.Inner_l a;
   private static final Matrix4f O;
   private static final Matrix4f e;
   private static final Matrix4f n;
   private static final Matrix4f T;
   private static final Matrix4f[] Q;
   private final String H;
   @Nullable
   private class_6367 S;
   @Nullable
   private GpuBuffer Y;
   @Nullable
   private ByteBuffer l;
   @Nullable
   private String d;
   private static final float[] p;
   private static final String[] b;
   private static final String[] c;
   private static final long[] f;
   private static final Integer[] h;
   private static final long j;

   Skins3dPipeline(String var1) {
      this.H = var1;
   }

   boolean draw(
      dev.purxiy.gfx.GfxAlphaDepth var1,
      class_2960 var2,
      boolean var3,
      @Nullable class_2960 var4,
      boolean var5,
      Skins3dPipeline.q var6,
      Skins3dPipeline.Inner_m var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      long var15 = 48064058510289L;
      long var17 = var15 ^ 37247159106536L;
      long var19 = var15 ^ 136310783310886L;
      long var10001 = var15 ^ 13277074842410L;
      int var21 = (int)((var15 ^ 13277074842410L) >>> 32);
      int var22 = (int)((var15 ^ 13277074842410L) << 32 >>> 48);
      int var23 = (int)(var10001 << 48 >>> 48);
      var10001 = var15 ^ 19614490494905L;
      int var24 = (int)((var15 ^ 19614490494905L) >>> 48);
      int var25 = (int)((var15 ^ 19614490494905L) << 16 >>> 48);
      int var26 = (int)(var10001 << 32 >>> 32);
      long var27 = var15 ^ 96278790940689L;
      if (!(var11 <= 1.0F) && !(var12 <= 1.0F) && !(var13 <= 0.0F) && !(var1.alpha() <= 0.004F)) {
         GpuTextureView var29 = view(var2);
         Skins3dISO885912.Inner_r var30 = var29 == null ? null : dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(var2, var3);
         if (var30 == null) {
            return false;
         } else {
            GpuTextureView var31 = view(var4);

            try {
               GpuDevice var32 = RenderSystem.getDevice();
               if (!var32.precompilePipeline(k).isValid()) {
                  return false;
               } else {
                  Skins3dPipeline.Inner_l var33 = r(var21, var2, var3, (short)var22, var23, var30);
                  float var34 = (float)Math.hypot((double)var1.transform().m00(), (double)var1.transform().m01());
                  float var35 = (float)Math.hypot((double)var1.transform().m10(), (double)var1.transform().m11());
                  float var36 = (float)Math.min(4096, var32.getMaxTextureSize());
                  float var37 = Math.min(Math.max(0.5F, 2.0F * var1.pixelScale() * Math.max(var34, var35)), Math.min(var36 / var11, var36 / var12));
                  int var38 = Math.max(1, Math.round(var11 * var37));
                  int var39 = Math.max(1, Math.round(var12 * var37));
                  this.M(var19, var32, var38, var39);
                  A(var6, var17, var3, var30);
                  P(var11, var12, var13, var14, var7);
                  CommandEncoder var40 = var32.createCommandEncoder();
                  Std140Builder var41 = Std140Builder.intoBuffer(this.l.clear()).putMat4f(n).putMat4f(e);

                  for (int var42 = 0; var42 < 7; var42++) {
                     var41.putMat4f(Q[var42]);
                  }

                  float var52 = dev.purxiy.features.skins3d.Skins3dISO885912.I[0] * var8;
                  float var43 = dev.purxiy.features.skins3d.Skins3dISO885912.I[1] * var8;
                  var41.putVec4(var52, var43, var43, var43).putVec4(var43, var43, 0.0F, 0.0F);
                  var41.putVec4((float)(var7.m >> 16 & 0xFF) / 255.0F, (float)(var7.m >> 8 & 0xFF) / 255.0F, (float)(var7.m & 0xFF) / 255.0F, var7.S);
                  var41.putVec4(var6.N, var7.N, 0.0F, 0.0F);
                  var40.writeToBuffer(this.Y.slice(), var41.get());
                  class_5590 var44 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
                  class_12137 var45 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                  RenderPass var46 = var40.createRenderPass(() -> {
                     String var10000x = this.H;
                     return a(1845465600 + (char)-20082, 1845465600 + (char)-23218, (int)var27) + var10000x;
                  }, this.S.method_71639(), OptionalInt.of(0), this.S.method_71640(), OptionalDouble.of(1.0));

                  try {
                     var46.setPipeline(k);
                     int var56 = -920504610 - -13497;
                     int var61 = -920504610 + -5929;
                     int var66 = (int)var15;
                     var46.setUniform("SkinStage", this.Y);
                     int var57 = -920504610 - -13493;
                     var61 = 920504610 + 4130;
                     var66 = (int)var15;
                     var46.bindTexture("Sampler0", var29, var45);
                     var46.setVertexBuffer(0, var33.v);
                     int var58 = 920504610 - 4004;
                     var61 = (int)var15;
                     var46.setIndexBuffer(var44.method_68274(var33.e * 6), var44.method_31924());
                     var46.drawIndexed(0, 0, var33.e * 6, 1);
                     Skins3dDrawn.metric("drawn");
                     if (var31 != null) {
                        Skins3dPipeline.Inner_l var47 = r((short)var24, (char)var25, var26);
                        int var59 = -920504610 - -13493;
                        var61 = 920504610 + 4130;
                        var66 = (int)var15;
                        var46.bindTexture("Sampler0", var31, var5 ? MixinListener_YR.sampler() : var45);
                        var46.setVertexBuffer(0, var47.v);
                        int var60 = -920504610 - -13792;
                        var61 = (int)var15;
                        var46.setIndexBuffer(var44.method_68274(var47.e * 6), var44.method_31924());
                        var46.drawIndexed(0, 0, var47.e * 6, 1);
                        Skins3dDrawn.metric("drawn");
                     }
                  } catch (Throwable var50) {
                     if (var46 != null) {
                        try {
                           var46.close();
                        } catch (Throwable var49) {
                           var50.addSuppressed(var49);
                        }
                     }

                     throw var50;
                  }

                  if (var46 != null) {
                     var46.close();
                  }

                  var1.image(
                     this.S.method_71639(),
                     RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                     true,
                     var9,
                     var10,
                     var11,
                     var12,
                     0.0F,
                     1.0F,
                     1.0F,
                     0.0F,
                     0.0F,
                     -1
                  );
                  this.d = null;
                  return true;
               }
            } catch (RuntimeException var51) {
               if (!var51.toString().equals(this.d)) {
                  int var55 = -920504610 - -13496;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy 3D skin preview could not render", var51);
               }

               this.d = var51.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void M(long var1, GpuDevice var3, int var4, int var5) {
      long var6 = var1 ^ 110234237586867L;
      boolean var8 = false;
      if (this.S == null) {
         this.S = new class_6367("Purxiy 3D skin " + this.H, var4, var5, true);
      } else if (this.S.field_1482 != var4 || this.S.field_1481 != var5) {
         this.S.method_1234(var4, var5);
      }

      Skins3dPipeline var10000 = this;
      if (true) {
         if (this.Y != null) {
            return;
         }

         Supplier var10002 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            String var10000x = this.H;
            return a(1918995870 + 19569, -1918995870 + -3041, (int)var6) + var10000x + a(1918995870 + 19565, 1918995870 + 26116, (int)var6);
         });
         short var10003 = 31611;
         long var10 = 4294443813598633020L ^ var1;
         this.Y = var3.createBuffer(var10002, 136, j);
         var10000 = this;
      }

      short var10001 = 7418;
      long var9 = 8316079004781083582L ^ var1;
      var10000.l = MemoryUtil.memAlloc(640);
   }

   private static void A(Skins3dPipeline.q var0, long var1, boolean var3, Skins3dISO885912.Inner_r var4) {
      long var5 = var1 ^ 72254777444478L;
      boolean var8 = var4.C;
      T.identity().translate(0.0F, 24.0F + var0.n, 0.0F).rotateY(var0.T).scale(1.0F, -1.0F, -1.0F);
      boolean var7 = false;
      float var9 = var0.N * 20.0F;
      float var10 = (float)Math.cos((double)(var9 * 0.09F)) * 0.05F + 0.05F;
      float var11 = (float)Math.sin((double)(var9 * 0.067F)) * 0.05F;
      float var12 = i(var0.i, var5);
      float var13 = 2.55F + 0.32F * (float)Math.sin((double)(var0.N * 9.5F));
      float var14 = (4.0F * var0.q + 1.0F) / 5.0F;
      float[] var15 = var4.y[0];
      G(0, var15[0], var15[1], var15[2], var4.n ? 0.0F : var0.v, var4.n ? 0.0F : var0.V, 0.0F);
      Matrix4f var10000 = Q[0];
      Skins3dPipeline.q var10001 = var0;
      if (var1 >= 1L) {
         var10000.scale(var0.Y, var0.C, var0.J);
         G(1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
         var10000 = Q[1];
         float var19 = var0.q;
         float var10002 = 1.0F;
         if (!var7) {
            var10000.scale(var0.q, 1.0F, var0.E);
            G(2, -5.0F * var14, 2.0F, 0.0F, p(var11, -0.25F, var12), 0.0F, p(var10, var13, var12));
            G(3, 5.0F * var14, 2.0F, 0.0F, -var11, 0.0F, -var10);
            G(4, -1.9F * var0.q, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            Q[4].scale(var0.w, 1.0F, var0.j);
            G(5, 1.9F * var0.q, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            var10000 = Q[5];
            var10001 = var0;
            if (var1 >= 1L) {
               var10000.scale(var0.w, 1.0F, var0.j);
               if (var8) {
                  float[][] var16 = var4.y;
                  G(2, var16[2][0], var16[2][1], var16[2][2], p(var11, -0.25F, var12), 0.0F, p(var10, var13, var12));
                  G(3, var16[3][0], var16[3][1], var16[3][2], -var11, 0.0F, -var10);
                  G(4, var16[4][0], var16[4][1], var16[4][2], 0.0F, 0.0F, 0.0F);
                  Q[4].scale(var0.w, 1.0F, var0.j);
                  G(5, var16[5][0], var16[5][1], var16[5][2], 0.0F, 0.0F, 0.0F);
                  Q[5].scale(var0.w, 1.0F, var0.j);
               }

               short var21 = 31466;
               long var22 = 1175987656274287208L ^ var1;
               var10000 = Q[6].set(T);
               var10001 = var0;
            }

            var10000 = var10000.scale(var10001.q, 1.0F, var0.E);
            var19 = 0.0F;
            var10002 = 0.0F;
         }

         var10000 = var10000.translate(var19, var10002, 2.0F);
         var10001 = var0;
      }

      var10000.rotateX((float)Math.toRadians((double)var10001.p)).rotateY((float) Math.PI);
   }

   private static void G(int var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      Q[var0].set(T).translate(var1, var2, var3).rotateZYX(var6, var5, var4);
   }

   private static void P(float var0, float var1, float var2, float var3, Skins3dPipeline.Inner_m var4) {
      float var5 = (float)Math.toRadians((double)var4.i);
      float var6 = var1 / var2;
      float var7 = var6 / (2.0F * (float)Math.tan((double)(var5 / 2.0F)));
      float var8 = (var1 / 2.0F - var3) / var2;
      float var9 = (float)Math.toRadians((double)var4.J);
      O.setPerspective(var5, var0 / var1, Math.max(1.0F, var7 - 60.0F), var7 + 60.0F);
      e.setLookAt(0.0F, var8 + var7 * (float)Math.sin((double)var9), var7 * (float)Math.cos((double)var9), 0.0F, var8, 0.0F, 0.0F, 1.0F, 0.0F);
      O.mul(e, n);
   }

   private static Skins3dPipeline.Inner_l r(int var0, class_2960 var1, boolean var2, short var3, int var4, Skins3dISO885912.Inner_r var5) {
      long var6 = (long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var8 = var6 ^ 39718592336016L;
      boolean var10 = false;
      String var11 = var1
         + (var2 ? a(-2039055990 + -28880, -2039055990 + -5049, (int)var6) : a(-2039055990 + -28883, -2039055990 + -20673, (int)var6))
         + "@"
         + System.identityHashCode(var5);
      Skins3dPipeline.Inner_l var12 = g.get(var11);
      if (var12 == null) {
         var12 = V(var5, var8, var2, var11);
         g.put(var11, var12);
      }

      return var12;
   }
   private static Skins3dPipeline.Inner_l V(Skins3dISO885912.Inner_r var0, long var1, boolean var3, String var4) {
      boolean var38 = false;
      boolean var39 = false;
      int var40 = 0;
      long var5 = var1 ^ 49098308388799L;
      long var7 = var1 ^ 96689497916028L;
      long var9 = var1 ^ 49279832456135L;
      boolean var11 = false;
      int var12 = (var0.C ? 0 : a(201, 585789000006576154L ^ var1)) + var0.quads();
      ByteBuffer var13 = MemoryUtil.memAlloc(var12 * 4 * K);

      Skins3dPipeline.Inner_l var34;
      try {
         int var14 = 0;

         label295:
         while (true) {
            int var10000;
            boolean var10001;
            if (var14 < a(13264, 6805499424698473226L ^ var1)) {
               var10000 = ((var0.C) ? 1 : 0);
               var10001 = false;
               if (var1 >= 1L) {
                  if (true) {
                     if (var0.C) {
                        if (var1 >= 0L) {
                           break;
                        }

                        var10000 = var14;
                        var10001 = var3;
                     } else {
                        var10000 = var14;
                        var10001 = var3;
                     }
                  } else {
                     var10001 = var3;
                  }
               }
            } else {
               if (var1 >= 0L) {
                  break;
               }

               var10000 = var14;
               var10001 = var3;
            }

            while (true) {
               int[] var15 = dev.purxiy.features.skins3d.Skins3dISO885912.box(var10000, var10001);
               int[] var16 = dev.purxiy.features.skins3d.Skins3dISO885912.p[var14];
               W(
                  var13,
                  var14,
                  (float)var15[0],
                  (float)var15[1],
                  (float)var15[2],
                  (float)var15[3],
                  (float)var15[4],
                  (float)var15[5],
                  var16[0],
                  var9,
                  var16[1],
                  64.0F,
                  64.0F
               );
               var14++;
               if (true) {
                  break;
               }

               if (var1 >= 0L) {
                  break label295;
               }

               var10000 = var14;
               var10001 = var3;
            }
         }

         Skins3dISO885912.Inner_o[] var31 = var0.R;
         int var33 = var31.length;
         int var35 = 0;

         label264:
         while (true) {
            if (var35 < var33) {
               Skins3dISO885912.Inner_o var36 = var31[var35];

               label259: {
                  label258:
                  while (true) {
                     Skins3dISO885912.Inner_o var17 = var36;
                     byte var37 = 0;
                     if (var1 > 1L) {
                        if (false) {
                           break label264;
                        }

                        var37 = 0;
                     }

                     int var18 = var37;

                     label255:
                     while (var18 < var17.p) {
                        int[] var19 = dev.purxiy.features.skins3d.Skins3dISO885912.C[var17.normal(var18)];
                        var38 = false;
                        if (var1 < 1L) {
                           break label259;
                        }

                        if (false) {
                           break label258;
                        }

                        float var20 = (float)var17.texelU(var18);
                        float var21 = (float)var17.texelV(var18);

                        label253:
                        while (true) {
                           int var22 = 0;

                           label250: {
                              while (true) {
                                 if (var22 < 4) {
                                    var39 = false;
                                    if (var1 < 1L) {
                                       break label250;
                                    }

                                    if (false) {
                                       break;
                                    }

                                    int var23 = var17.uvCorner(var18, var22);
                                    int var24 = 0;
                                    int var25 = 2;

                                    while (var25 >= 0) {
                                       float var26 = var17.coordinate(var18, var22, var25, 1.0F);
                                       var36 = var17;
                                       if (var1 <= 1L) {
                                          continue label258;
                                       }

                                       int var42;
                                       label241: {
                                          float var27 = var17.coordinate(var18, var22, var25, 0.0F);
                                          var40 = var24;
                                          var42 = 3;
                                          if (var1 > 0L) {
                                             var40 = var24 * 3;
                                             float var43;
                                             var42 = (var43 = var26 - var27) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                                             if (var1 < 0L) {
                                                break label241;
                                             }

                                             if (var42 < 0) {
                                                var42 = 0;
                                                break label241;
                                             }

                                             float var44;
                                             var42 = (var44 = var26 - var27) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
                                          }

                                          var42 = var42 > 0 ? 2 : 1;
                                       }

                                       var24 = var40 + var42;
                                       var25--;
                                       if (false) {
                                          break;
                                       }
                                    }

                                    if (var1 <= 0L) {
                                       continue label253;
                                    }

                                    J(
                                       var13,
                                       var17.coordinate(var18, var22, 0, 0.0F),
                                       var17.coordinate(var18, var22, 1, 0.0F),
                                       var17.coordinate(var18, var22, 2, 0.0F),
                                       (var20 + ((var23 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F,
                                       (var21 + ((var23 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F,
                                       Math.round(dev.purxiy.features.skins3d.Skins3dISO885912.H[var17.shade(var18, var22)] * 255.0F),
                                       var17.d | a(11596, 4739414726115657114L ^ var1),
                                       var24,
                                       var19[0],
                                       var5,
                                       var19[1],
                                       var19[2]
                                    );
                                    var22++;
                                    if (true) {
                                       continue;
                                    }
                                 }

                                 if (var1 >= 1L) {
                                    var18++;
                                 }
                                 break;
                              }

                              var39 = false;
                           }

                           if (var39) {
                              break label255;
                           }
                           break;
                        }
                     }

                     if (var1 > 0L) {
                        var35++;
                     }
                     break;
                  }

                  var38 = false;
               }

               if (!var38) {
                  continue;
               }
            }

            if (var1 >= 0L) {
               var13.flip();
            }
            break;
         }

         GpuBuffer var32 = RenderSystem.getDevice()
            .createBuffer(
               dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1976404530 - 28633, 1976404530 - 7065, (int)var7) + var4),
               a(26828, 6301453022465703953L ^ var1),
               var13
            );
         var34 = new Skins3dPipeline.Inner_l(var32, var12);
      } finally {
         MemoryUtil.memFree(var13);
      }

      return var34;
   }

   private static Skins3dPipeline.Inner_l r(short var0, char var1, int var2) {
      long var3 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
      long var5 = var3 ^ 54727274843329L;
      long var7 = var3 ^ 23141209821124L;
      boolean var9 = false;
      if (a == null) {
         ByteBuffer var10 = MemoryUtil.memAlloc(a(15688, 396272291124322688L ^ var3) * K);

         try {
            W(var10, a(31466, 1175935092265838137L ^ var3), -5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0, var7, 0, 64.0F, 32.0F);
            var10.flip();
            a = new Skins3dPipeline.Inner_l(
               RenderSystem.getDevice()
                  .createBuffer(
                     dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1012515750 - 8893, -1012515750 - -10030, (int)var5)),
                     a(30611, 570955683267701573L ^ var3),
                     var10
                  ),
               a(31466, 1175935092265838137L ^ var3)
            );
         } finally {
            MemoryUtil.memFree(var10);
         }
      }

      return a;
   }

   private static void W(
      ByteBuffer var0,
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      long var9,
      int var11,
      float var12,
      float var13
   ) {
      long var10001 = var9 ^ 115032762532500L;
      int var14 = (int)((var9 ^ 115032762532500L) >>> 48);
      int var15 = (int)((var9 ^ 115032762532500L) << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      float var17 = var2 + var5;
      float var18 = var3 + var6;
      float var19 = var4 + var7;
      float[] var20 = p;
      x(var20, 0, var2, var3, var4);
      x(var20, 1, var17, var3, var4);
      x(var20, 2, var17, var18, var4);
      x(var20, 3, var2, var18, var4);
      x(var20, 4, var2, var3, var19);
      x(var20, 5, var17, var3, var19);
      x(var20, a(31466, 1175958161232538109L ^ var9), var17, var18, var19);
      x(var20, a(1643, 4196972964138931573L ^ var9), var2, var18, var19);
      float var21 = (float)var8;
      float var22 = (float)var8 + var7;
      float var23 = (float)var8 + var7 + var5;
      float var24 = (float)var8 + var7 + var5 + var5;
      float var25 = (float)var8 + var7 + var5 + var7;
      float var26 = (float)var8 + var7 + var5 + var7 + var5;
      float var27 = (float)var11;
      float var28 = (float)var11 + var7;
      float var29 = (float)var11 + var7 + var6;
      h(var0, var1, 5, 4, 0, (char)var14, 1, var15, var16, var22, var27, var23, var28, 0, -1, 0, var12, var13);
      h(
         var0,
         var1,
         2,
         3,
         a(21243, 4680566736443671019L ^ var9),
         (char)var14,
         a(31466, 1175958161232538109L ^ var9),
         var15,
         var16,
         var23,
         var28,
         var24,
         var27,
         0,
         1,
         0,
         var12,
         var13
      );
      h(var0, var1, 0, 4, a(21243, 4680566736443671019L ^ var9), (char)var14, 3, var15, var16, var21, var28, var22, var29, -1, 0, 0, var12, var13);
      h(var0, var1, 1, 0, 3, (char)var14, 2, var15, var16, var22, var28, var23, var29, 0, 0, -1, var12, var13);
      h(var0, var1, 5, 1, 2, (char)var14, a(31466, 1175958161232538109L ^ var9), var15, var16, var23, var28, var25, var29, 1, 0, 0, var12, var13);
      h(
         var0,
         var1,
         4,
         5,
         a(31466, 1175958161232538109L ^ var9),
         (char)var14,
         a(21243, 4680566736443671019L ^ var9),
         var15,
         var16,
         var25,
         var28,
         var26,
         var29,
         0,
         0,
         1,
         var12,
         var13
      );
   }

   private static void h(
      ByteBuffer var0,
      int var1,
      int var2,
      int var3,
      int var4,
      char var5,
      int var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      float var16,
      float var17
   ) {
      long var18 = (long)var5 << 48 | (long)var7 << 32 >>> 16 | (long)var8 << 48 >>> 48;
      long var20 = var18 ^ 53554671905851L;
      B(var0, var1, var2, var11 / var16, var10 / var17, var13, var14, var20, var15);
      B(var0, var1, var3, var9 / var16, var10 / var17, var13, var14, var20, var15);
      B(var0, var1, var4, var9 / var16, var12 / var17, var13, var14, var20, var15);
      B(var0, var1, var6, var11 / var16, var12 / var17, var13, var14, var20, var15);
   }

   private static void B(ByteBuffer var0, int var1, int var2, float var3, float var4, int var5, int var6, long var7, int var9) {
      long var10 = var7 ^ 97153235047127L;
      J(
         var0,
         p[var2 * 3],
         p[var2 * 3 + 1],
         p[var2 * 3 + 2],
         var3,
         var4,
         a(12589, 5428148441642519703L ^ var7),
         var1,
         a(16535, 1164465105183194401L ^ var7),
         var5,
         var10,
         var6,
         var9
      );
   }

   private static void J(
      ByteBuffer var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9, long var10, int var12, int var13
   ) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3);
      var0.putFloat(var4).putFloat(var5);
      var0.put((byte)var6).put((byte)var7).put((byte)var8).put((byte)-1);
      var0.put((byte)(var9 * a(10021, 8902881650510268494L ^ var10)))
         .put((byte)(var12 * a(7279, 4010489180615586586L ^ var10)))
         .put((byte)(var13 * a(7279, 4010489180615586586L ^ var10)))
         .put((byte)0);
   }

   private static void x(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1 * 3] = var2;
      var0[var1 * 3 + 1] = var3;
      var0[var1 * 3 + 2] = var4;
   }

   @Nullable
   static GpuTextureView view(@Nullable class_2960 var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            class_1044 var1 = class_310.method_1551().method_1531().method_4619(var0);
            return var1.method_71659();
         } catch (IllegalStateException var2) {
            return null;
         }
      }
   }

   private static float i(float var0, long var1) {
      boolean var3 = false;
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float p(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   void release() {
      if (this.S != null) {
         this.S.method_1238();
         this.S = null;
      }

      if (this.Y != null) {
         this.Y.close();
         this.Y = null;
      }

      if (this.l != null) {
         MemoryUtil.memFree(this.l);
         this.l = null;
      }
   }

   static void releaseMeshes() {
      for (Skins3dPipeline.Inner_l var1 : g.values()) {
         var1.close();
      }

      g.clear();
      if (a != null) {
         a.close();
         a = null;
      }

      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(k);
   }
   static {
      long var13 = 99726594645810L;
      String[] var11 = new String[16];
      int var9 = 0;
      String var8 = "¼\u0080Î\u0090«X&ú\u009fL\u0004\u0091z[\n$øË\u0016¤\u0088¾W¤ºéó\u0082à\u0096\tJä\\Ö¥&\u0015HÍ¤\u0005\u001e\"nh\u008f\u000f\u0015k®©áËª\u0099\u0006b\u0018b\u0087Ö\u0011\u0005î\u009a×Éº\u0012ý\u0085æ0®L\u0086x\u008b\u001c\u0086\u009b*\u001a\u0000\f¹Î\u000fÄ©\u0094ñ¦ÀBø\u001bN»çóf\u009f\u0005h\u00adbßÊ\u0013Î[Õ¯\u008e\u000bG\u0081»a¯\u0002qÚÏ¨\u0098\rZ\u0005ò5QµÇ\bË\u0096\t\u0088ìúü#\u0005oN@åJ\bÜãë&°/w\u0099\tÍ²ÍYÏ\fS\u0099q";
      int var10 = "¼\u0080Î\u0090«X&ú\u009fL\u0004\u0091z[\n$øË\u0016¤\u0088¾W¤ºéó\u0082à\u0096\tJä\\Ö¥&\u0015HÍ¤\u0005\u001e\"nh\u008f\u000f\u0015k®©áËª\u0099\u0006b\u0018b\u0087Ö\u0011\u0005î\u009a×Éº\u0012ý\u0085æ0®L\u0086x\u008b\u001c\u0086\u009b*\u001a\u0000\f¹Î\u000fÄ©\u0094ñ¦ÀBø\u001bN»çóf\u009f\u0005h\u00adbßÊ\u0013Î[Õ¯\u008e\u000bG\u0081»a¯\u0002qÚÏ¨\u0098\rZ\u0005ò5QµÇ\bË\u0096\t\u0088ìúü#\u0005oN@åJ\bÜãë&°/w\u0099\tÍ²ÍYÏ\fS\u0099q"
         .length();
      char var7 = 18;
      int var18 = -1;

      label83:
      while (true) {
         String var10000 = var8.substring(++var18, var18 + var7);
         int var10001 = -1;

         while (true) {
            char[] var51;
            label78: {
               char[] var30 = var10000.toCharArray();
               int var10003 = var30.length;
               int var12 = 0;
               var51 = var30;
               int _vf_len_1 = var10003;
               char[] var67;
               int var10004;
               if (var10003 <= 1) {
                  var67 = var30;
                  var10004 = var12;
               } else {
                  var51 = var30;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label78;
                  }

                  var67 = var30;
                  var10004 = var12;
               }

               while (true) {
                  var67[var10004] = (char)(var67[var10004] ^ switch (var12 % 7) {
                     case 0 -> 42;
                     case 1 -> 88;
                     case 2 -> 97;
                     case 3 -> 108;
                     case 4 -> 77;
                     case 5 -> 125;
                     default -> 91;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var67 = var51;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var67 = var51;
                     var10004 = var12;
                  }
               }
            }

            String var74 = new String(var51).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var74;
                  if ((var18 += var7) >= var10) {
                     b = var11;
                     c = new String[16];
                     long[] var4 = new long[18];
                     int var1 = 0;
                     String var2 = "\u001akß\u008c*\u0098üU2ù|\u00ad³§4qe)<q®ÃÑû\u0081.È©#\\Éì^íÙj~<\u008f\u001dL\u000e\u009b\u0013m\u0000+;½wó\u0004ó\u0099$YÊ_\f\u0005v>§híµG\u0094\tÅþYÈ\u0098©ä°fÏg\r\u0015'^\u0016Ë5er\u000f{·ãO\u009cÀÅjï´c¾âË\u0015Eÿ^i\u000b\u009dr\u0080r8ÑÝæè×\u008ab¾Ð@\t¸?";
                     int var3 = "\u001akß\u008c*\u0098üU2ù|\u00ad³§4qe)<q®ÃÑû\u0081.È©#\\Éì^íÙj~<\u008f\u001dL\u000e\u009b\u0013m\u0000+;½wó\u0004ó\u0099$YÊ_\f\u0005v>§híµG\u0094\tÅþYÈ\u0098©ä°fÏg\r\u0015'^\u0016Ë5er\u000f{·ãO\u009cÀÅjï´c¾âË\u0015Eÿ^i\u000b\u009dr\u0080r8ÑÝæè×\u008ab¾Ð@\t¸?"
                        .length();
                     int var0 = 0;

                     label57:
                     while (true) {
                        int var37 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var20 = var4;
                        var37 = var1++;
                        long var57 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var75 = -1;

                        while (true) {
                           long var83 = var57 ^ var13;
                           switch (var75) {
                              case 0:
                                 var20[var37] = var83;
                                 if (var0 >= var3) {
                                    f = var4;
                                    h = new Integer[18];
                                    short var21 = 26173;
                                    v = 640;
                                    short var22 = 21327;
                                    i = 7;
                                    short var23 = 27610;
                                    u = 6;
                                    long var59 = 99726594645426L ^ var13;
                                    int var43 = -1;
                                    j = var59;
                                    Builder var24 = RenderPipeline.builder(new Snippet[0]);
                                    var43 = 1748998080 + 10171;
                                    int var60 = -1748998080 + -50;
                                    int var77 = (int)var13;
                                    Builder var25 = var24.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/skins3d_stage"));
                                    var43 = 1748998080 + 10170;
                                    int var61 = -1748998080 + -22337;
                                    int var78 = (int)var13;
                                    Builder var26 = var25.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/skins3d_stage"));
                                    var43 = 1748998080 + 10175;
                                    int var62 = -1748998080 + -25748;
                                    int var79 = (int)var13;
                                    Builder var27 = var26.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/skins3d_stage"));
                                    var43 = 1748998080 + 10167;
                                    int var63 = 1748998080 + 20955;
                                    int var80 = (int)var13;
                                    Builder var28 = var27.withUniform("SkinStage", class_10789.field_60031);
                                    var43 = 1748998080 + 10166;
                                    int var64 = 1748998080 + 10842;
                                    int var81 = (int)var13;
                                    k = var28.withSampler("Sampler0")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27382)
                                       .build();
                                    K = class_290.field_1577.getVertexSize();
                                    g = new LinkedHashMap<String, Skins3dPipeline.Inner_l>(16, 0.75F, true) {
                                       @Override
                                       protected boolean removeEldestEntry(Entry<String, Skins3dPipeline.Inner_l> var1) {
                                          if (this.size() > 12) {
                                             ((Skins3dPipeline.Inner_l)var1.getValue()).close();
                                             return true;
                                          } else {
                                             return false;
                                          }
                                       }
                                    };
                                    O = new Matrix4f();
                                    e = new Matrix4f();
                                    n = new Matrix4f();
                                    T = new Matrix4f();
                                    Q = new Matrix4f[7];

                                    for (int var15 = 0; var15 < 7; var15++) {
                                       Q[var15] = new Matrix4f();
                                    }

                                    p = new float[24];
                                    break label83;
                                 }
                                 break;
                              default:
                                 var20[var37] = var83;
                                 if (var0 < var3) {
                                    continue label57;
                                 }

                                 var2 = "í\u000bï6\u0087ÇS\u0083|Ç\u0094ßákrÂ";
                                 var3 = "í\u000bï6\u0087ÇS\u0083|Ç\u0094ßákrÂ".length();
                                 var0 = 0;
                           }

                           int var39 = var0;
                           var0 += 8;
                           var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var20 = var4;
                           var37 = var1++;
                           var57 = ((long)var5[0] & 255L) << 56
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

                  var7 = var8.charAt(var18);
                  break;
               default:
                  var11[var9++] = var74;
                  if ((var18 += var7) < var10) {
                     var7 = var8.charAt(var18);
                     continue label83;
                  }

                  var8 = "k1\u0019)U\u0002\u0000X\u001b'\u0094«\u009e±çÈjù\u001en\u001bãçæ\u001d<Ñû\u0011/\rS{´C\u008dvü\u008a*>õ\u0004Æ3\u000fø\u0003â";
                  var10 = "k1\u0019)U\u0002\u0000X\u001b'\u0094«\u009e±çÈjù\u001en\u001bãçæ\u001d<Ñû\u0011/\rS{´C\u008dvü\u008a*>õ\u0004Æ3\u000fø\u0003â"
                     .length();
                  var7 = '\t';
                  var18 = -1;
            }

            var10000 = var8.substring(++var18, var18 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8264) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 217;
            case 1 -> 139;
            case 2 -> 116;
            case 3 -> 235;
            case 4 -> 185;
            case 5 -> 6;
            case 6 -> 111;
            case 7 -> 174;
            case 8 -> 118;
            case 9 -> 175;
            case 10 -> 188;
            case 11 -> 190;
            case 12 -> 243;
            case 13 -> 89;
            case 14 -> 97;
            case 15 -> 251;
            case 16 -> 162;
            case 17 -> 56;
            case 18 -> 224;
            case 19 -> 153;
            case 20 -> 7;
            case 21 -> 80;
            case 22 -> 156;
            case 23 -> 145;
            case 24 -> 250;
            case 25 -> 148;
            case 26 -> 222;
            case 27 -> 35;
            case 28 -> 253;
            case 29 -> 159;
            case 30 -> 196;
            case 31 -> 79;
            case 32 -> 38;
            case 33 -> 163;
            case 34 -> 13;
            case 35 -> 137;
            case 36 -> 218;
            case 37 -> 135;
            case 38 -> 201;
            case 39 -> 11;
            case 40 -> 63;
            case 41 -> 207;
            case 42 -> 193;
            case 43 -> 223;
            case 44 -> 242;
            case 45 -> 183;
            case 46 -> 249;
            case 47 -> 23;
            case 48 -> 39;
            case 49 -> 48;
            case 50 -> 123;
            case 51 -> 105;
            case 52 -> 31;
            case 53 -> 214;
            case 54 -> 220;
            case 55 -> 92;
            case 56 -> 225;
            case 57 -> 112;
            case 58 -> 157;
            case 59 -> 171;
            case 60 -> 58;
            case 61 -> 215;
            case 62 -> 14;
            case 63 -> 86;
            case 64 -> 244;
            case 65 -> 82;
            case 66 -> 132;
            case 67 -> 200;
            case 68 -> 25;
            case 69 -> 142;
            case 70 -> 232;
            case 71 -> 141;
            case 72 -> 184;
            case 73 -> 84;
            case 74 -> 54;
            case 75 -> 65;
            case 76 -> 228;
            case 77 -> 134;
            case 78 -> 239;
            case 79 -> 237;
            case 80 -> 68;
            case 81 -> 37;
            case 82 -> 166;
            case 83 -> 51;
            case 84 -> 91;
            case 85 -> 189;
            case 86 -> 120;
            case 87 -> 53;
            case 88 -> 101;
            case 89 -> 149;
            case 90 -> 122;
            case 91 -> 67;
            case 92 -> 128;
            case 93 -> 108;
            case 94 -> 19;
            case 95 -> 164;
            case 96 -> 1;
            case 97 -> 107;
            case 98 -> 60;
            case 99 -> 203;
            case 100 -> 45;
            case 101 -> 144;
            case 102 -> 32;
            case 103 -> 187;
            case 104 -> 29;
            case 105 -> 155;
            case 106 -> 5;
            case 107 -> 236;
            case 108 -> 177;
            case 109 -> 130;
            case 110 -> 30;
            case 111 -> 99;
            case 112 -> 3;
            case 113 -> 96;
            case 114 -> 24;
            case 115 -> 158;
            case 116 -> 205;
            case 117 -> 93;
            case 118 -> 4;
            case 119 -> 121;
            case 120 -> 230;
            case 121 -> 34;
            case 122 -> 50;
            case 123 -> 241;
            case 124 -> 240;
            case 125 -> 146;
            case 126 -> 78;
            case 127 -> 176;
            case 128 -> 83;
            case 129 -> 119;
            case 130 -> 115;
            case 131 -> 151;
            case 132 -> 76;
            case 133 -> 160;
            case 134 -> 150;
            case 135 -> 143;
            case 136 -> 213;
            case 137 -> 17;
            case 138 -> 199;
            case 139 -> 206;
            case 140 -> 198;
            case 141 -> 16;
            case 142 -> 62;
            case 143 -> 219;
            case 144 -> 127;
            case 145 -> 66;
            case 146 -> 226;
            case 147 -> 22;
            case 148 -> 95;
            case 149 -> 147;
            case 150 -> 216;
            case 151 -> 102;
            case 152 -> 113;
            case 153 -> 212;
            case 154 -> 28;
            case 155 -> 15;
            case 156 -> 104;
            case 157 -> 55;
            case 158 -> 46;
            case 159 -> 182;
            case 160 -> 233;
            case 161 -> 140;
            case 162 -> 197;
            case 163 -> 20;
            case 164 -> 9;
            case 165 -> 161;
            case 166 -> 74;
            case 167 -> 248;
            case 168 -> 81;
            case 169 -> 129;
            case 170 -> 186;
            case 171 -> 72;
            case 172 -> 124;
            case 173 -> 173;
            case 174 -> 192;
            case 175 -> 138;
            case 176 -> 27;
            case 177 -> 43;
            case 178 -> 69;
            case 179 -> 114;
            case 180 -> 21;
            case 181 -> 88;
            case 182 -> 110;
            case 183 -> 172;
            case 184 -> 170;
            case 185 -> 247;
            case 186 -> 42;
            case 187 -> 229;
            case 188 -> 41;
            case 189 -> 73;
            case 190 -> 152;
            case 191 -> 61;
            case 192 -> 178;
            case 193 -> 211;
            case 194 -> 125;
            case 195 -> 204;
            case 196 -> 75;
            case 197 -> 167;
            case 198 -> 26;
            case 199 -> 168;
            case 200 -> 77;
            case 201 -> 194;
            case 202 -> 154;
            case 203 -> 33;
            case 204 -> 103;
            case 205 -> 126;
            case 206 -> 49;
            case 207 -> 85;
            case 208 -> 90;
            case 209 -> 8;
            case 210 -> 18;
            case 211 -> 191;
            case 212 -> 59;
            case 213 -> 64;
            case 214 -> 202;
            case 215 -> 234;
            case 216 -> 47;
            case 217 -> 210;
            case 218 -> 94;
            case 219 -> 87;
            case 220 -> 136;
            case 221 -> 70;
            case 222 -> 238;
            case 223 -> 165;
            case 224 -> 52;
            case 225 -> 227;
            case 226 -> 169;
            case 227 -> 254;
            case 228 -> 109;
            case 229 -> 44;
            case 230 -> 106;
            case 231 -> 245;
            case 232 -> 117;
            case 233 -> 246;
            case 234 -> 221;
            case 235 -> 133;
            case 236 -> 10;
            case 237 -> 100;
            case 238 -> 208;
            case 239 -> 40;
            case 240 -> 195;
            case 241 -> 0;
            case 242 -> 2;
            case 243 -> 36;
            case 244 -> 255;
            case 245 -> 98;
            case 246 -> 131;
            case 247 -> 209;
            case 248 -> 71;
            case 249 -> 231;
            case 250 -> 57;
            case 251 -> 180;
            case 252 -> 252;
            case 253 -> 179;
            case 254 -> 12;
            default -> 181;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20657;
      if (h[var3] == null) {
         h[var3] = (int)(f[var3] ^ var1);
      }

      return h[var3];
   }

   private static final class Inner_l {
      final GpuBuffer v;
      final int e;

      Inner_l(GpuBuffer var1, int var2) {
         this.v = var1;
         this.e = var2;
      }

      void close() {
         this.v.close();
      }
   }

   static final class Inner_m {
      int m = dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985);
      float S = 0.5F;
      float N;
      float i = 16.0F;
      float J = 7.0F;
   }

   static final class q {
      float T;
      float V;
      float v;
      float N;
      float i;
      float n;
      float p = 8.0F;
      float Y = 1.0F;
      float C = 1.0F;
      float J = 1.0F;
      float q = 1.0F;
      float E = 1.0F;
      float w = 1.0F;
      float j = 1.0F;

      void build(SkinPreset.Inner_b var1) {
         this.Y = var1.headWidth();
         this.C = var1.headHeight();
         this.J = var1.headDepth();
         this.q = var1.bodyWidth();
         this.E = var1.bodyDepth();
         this.w = var1.legWidth();
         this.j = var1.legDepth();
      }
   }
}
