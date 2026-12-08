package dev.purxiy.features.chroma;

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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontInterRegular;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_6367;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class ChromaPipeline2 {
   public static final float G = 214.0F;
   private static final float k = 51.0F;
   private static final float a = 8.0F;
   private static final String[] D;
   private static final int i;
   private static final int O;
   private static final float T = 21.45F;
   private static final float A = 26.55F;
   private static final float f = 2.0F;
   private static final float w = 3.1F;
   private static final float V = 0.6F;
   private static final float q = 14.0F;
   private static final float u = -1.5F;
   private static final int j;
   private static final int C;
   private static final int b;
   private static final int H;
   private static final int K;
   private static final int Q;
   private static final RenderPipeline c;
   @Nullable
   private static class_6367 L;
   @Nullable
   private static GpuTexture Z;
   @Nullable
   private static GpuTextureView y;
   private static boolean e;
   @Nullable
   private static GpuBuffer S;
   @Nullable
   private static ByteBuffer F;
   private final ChromaModule d;
   private final Object W;
   private final List<ChromaPipeline2.Inner_q> M;
   private float B;
   private float v;
   private boolean m;
   private float U;
   private float r;
   private float h;
   private float I;
   private float E;
   private float z;
   private float N;
   private float J;
   private float l;
   private float n;
   private float g;
   private boolean Y;
   private static final String[] o;
   private static final String[] p;
   private static final long[] s;
   private static final Integer[] t;
   private static final long x;

   public ChromaPipeline2(ChromaModule var1) {
      super();
      long var2 = 115301781484454L;
      long var4 = var2 ^ 94996667092876L;
      this.W = new Object();
      this.M = new ArrayList<>();
      this.B = 6.4F;
      this.v = Float.NaN;
      this.d = var1;
      this.q(this.B, var4);
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 133304119751460L;
      long var10001 = var6 ^ 31057056404729L;
      int var8 = (int)((var6 ^ 31057056404729L) >>> 32);
      int var9 = (int)((var6 ^ 31057056404729L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      var10001 = var6 ^ 62522436851184L;
      int var11 = (int)((var6 ^ 62522436851184L) >>> 48);
      int var12 = (int)((var6 ^ 62522436851184L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var6 ^ 52899465253071L;
      long var16 = var6 ^ 132664491630999L;
      this.U = var2;
      this.r = var3;
      this.h = var4;
      this.Y = var5 && !var1.masked();
      GfxAlphaDepth var18 = var1.canvas;
      var18.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Walk, and colour follows", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var18.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "The world waits in grey until you pass by", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      this.I = var2;
      this.E = var3 + 51.0F;
      this.z = var4;
      this.N = 155.0F;
      boolean var19 = this.Y && var1.hover(this.W, this.I, this.E, this.z, this.N, UiCanvas.e.HAND);
      this.V((short)var11, var12, (char)var13);
      this.P(var8, var9, var10, Math.min(var1.dt, 0.1F));
      var18.roundRect(this.I, this.E, this.z, this.N, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15067866));
      this.o(var16, var18);
      this.A(var18, var14);
      var18.roundRectOutline(this.I, this.E, this.z, this.N, 12.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var19 ? 0.4F : 0.18F));
      float var20 = var18.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "CLICK TO SPLASH", 8.5F);
      var18.roundRect(this.I + 9.0F, this.E + 8.0F, var20 + 12.0F, 17.0F, 8.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-15593956), var19 ? 0.62F : 0.46F));
      var18.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "CLICK TO SPLASH", this.I + 15.0F, this.E + 12.0F, 8.5F, var19 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 54964235617320L;
      int var6 = (int)((var4 ^ 8205194332727L) >>> 56);
      long var7 = (var4 ^ 8205194332727L) << 8 >>> 8;
      if (this.Y && var3 == 0 && !(var1 < this.I) && !(var1 >= this.I + this.z) && !(var2 < this.E) && !(var2 >= this.E + this.N)) {
         float var9 = (this.J + (var1 - this.I) / this.z * (this.n - this.J)) * 36.0F;
         float var10 = (this.l + (var2 - this.E) / this.N * (this.g - this.l)) * 10.0F;
         this.C(var9, var10, this.n() * 1.3F, (byte)var6, this.B, var7);
         dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
         return true;
      } else {
         return false;
      }
   }

   private void V(short var1, int var2, char var3) {
      float var7 = 3.6F;
      boolean var6 = false;
      float var8 = this.z / this.N;
      float var10000 = var8;
      if (!var6) {
         float var10001 = var7;
         if (var3 > 0) {
            label22: {
               if (var8 >= var7) {
                  var10000 = 36.0F;
                  if (var2 <= 0) {
                     break label22;
                  }

                  float var9 = 36.0F / var8;
                  this.J = 0.0F;
                  this.n = 1.0F;
                  this.g = 1.0F;
                  this.l = 1.0F - var9 / 10.0F;
                  if (!var6) {
                     return;
                  }
               }

               var10000 = 10.0F;
            }

            var10001 = var8;
         }

         var10000 *= var10001;
      }

      float var10 = var10000;
      this.l = 0.0F;
      this.g = 1.0F;
      this.J = (1.0F - var10 / 36.0F) * 0.5F;
      this.n = this.J + var10 / 36.0F;
   }

   private float n() {
      return 1.2F + this.d.s.floatValue() * 0.22F;
   }

   private float B(long var1) {
      return switch (this.d.g.index()) {
         case 0 -> 2.4F;
         case 1 -> 3.8F;
         case 2 -> 5.5F;
         default -> 14.0F;
      };
   }

   private void P(int var1, int var2, int var3, float var4) {
      long var5 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var7 = var5 ^ 95370980853019L;
      long var9 = var5 ^ 127816045451909L;
      float var14 = this.B;
      boolean var13 = false;
      ChromaPipeline2 var10000 = this;
      float var10001 = this.B;
      if (!var13) {
         this.B += var4;
         var10000 = this;
         if (var3 > 0) {
            if (this.B >= 14.0F) {
               this.B -= 14.0F;
               this.M.clear();
               this.v = Float.NaN;
               this.m = false;
               var14 = 0.0F;
            }

            var10000 = this;
         }

         var10001 = var14;
      }

      var10000.l(var10001, this.B, var9);
      float var15 = this.B(var7);
      float var16 = this.B;
      this.M.removeIf(var4x -> {
         boolean var5x = false;
         return var16 - var4x.D > var15 + 1.4F;
      });
   }
   private void l(float var1, float var2, long var3) {
      float var21 = 0.0F;
      float var25 = 0.0F;
      byte var26 = 0;
      int var23 = 0;
      long var10001 = var3 ^ 98281283547719L;
      int var5 = (int)((var3 ^ 98281283547719L) >>> 48);
      int var6 = (int)((var3 ^ 98281283547719L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      var10001 = var3 ^ 91304904207621L;
      int var8 = (int)((var3 ^ 91304904207621L) >>> 32);
      int var9 = (int)((var3 ^ 91304904207621L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      int var11 = (int)((var3 ^ 43662865363783L) >>> 56);
      long var12 = (var3 ^ 43662865363783L) << 8 >>> 8;
      float var16 = this.n();
      float var17 = -1.5F + 3.1F * var1;
      byte var15 = 0;
      float var18 = -1.5F + 3.1F * var2;
      ChromaPipeline2 var10000 = this;
      if (var15 == 0) {
         if (Float.isNaN(this.v)) {
            this.v = var17 - 0.6F;
         }

         var10000 = this;
      }

      float var19 = var10000.v + 0.6F;

      label108:
      while (true) {
         if (var19 <= var18) {
            this.v = var19;
         } else if (var3 > 1L) {
            return;
         }

         do {
            label112: {
               label103: {
                  float var20;
                  label113: {
                     label114: {
                        var20 = var1 + (var19 - var17) / 3.1F;
                        var21 = var19;
                        var25 = 21.45F;
                        label100:
                        if (var15 == 0) {
                           label98:
                           if (var19 > 21.45F) {
                              var21 = var19;
                              var25 = 26.55F;
                              if (var15 != 0) {
                                 break label100;
                              }

                              float var27;
                              int var22 = (var27 = var19 - 26.55F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
                              if (var3 >= 1L) {
                                 if (var22 >= 0) {
                                    break label98;
                                 }

                                 var22 = var15;
                              }

                              if (var22 == 0) {
                                 break label103;
                              }
                           }

                           var21 = var19;
                           var26 = var15;
                           if (var3 <= 0L) {
                              break label114;
                           }

                           if (var15 != 0) {
                              var26 = var15;
                              break label114;
                           }

                           var25 = 26.55F;
                        }

                        float var28;
                        var23 = (((var28 = var21 - var25) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1)));
                        if (var3 > 1L) {
                           if (var23 < 0) {
                              var21 = var19;
                              var26 = var15;
                              break label114;
                           }

                           var23 = ((this.m) ? 1 : 0);
                        }

                        if (var15 != 0) {
                           break label113;
                        }

                        if ((var23 == 0)) {
                           this.m = true;
                           this.C(var19, z((short)var5, var6, (short)var7, var19), var16 * 1.35F, (byte)var11, var20, var12);
                           if (var15 == 0) {
                              break label103;
                           }

                           var21 = var19;
                           var26 = var15;
                        } else {
                           var21 = var19;
                           var26 = var15;
                        }
                     }

                     if (var26 != 0) {
                        break label112;
                     }

                     float var29;
                     var23 = (((var29 = var21 - -1.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1)));
                  }

                  if (var23 > 0) {
                     var21 = var19;
                     if (var15 != 0) {
                        break label112;
                     }

                     if (var3 <= 0L) {
                        var21 = var19 + 37.0F;
                        break label112;
                     }

                     if (var19 < 37.0F) {
                        ChromaPipeline2.Inner_q var14 = new ChromaPipeline2.Inner_q(var19, z((short)var5, var6, (short)var7, var19), var16, var20, 0.55F, 0.45F);
                        this.a(var8, (short)var9, var14, (char)var10);
                     }
                  }
               }

               var21 = var19 + 0.6F;
            }

            var19 = var21;
            if (var15 == 0) {
               continue label108;
            }
         } while (var3 <= 1L);

         return;
      }
   }

   private void q(float var1, long var2) {
      long var4 = var2 ^ 14314625408748L;
      long var6 = var2 ^ 52256174653810L;
      this.M.clear();
      this.v = Float.NaN;
      this.m = false;
      this.l(0.0F, var1, var6);
      float var10 = this.B(var4);
      this.M.removeIf(var4x -> {
         boolean var5 = false;
         return var1 - var4x.D > var10 + 1.4F;
      });
   }

   private void C(float var1, float var2, float var3, byte var4, float var5, long var6) {
      long var8 = (long)var4 << 56 | var6 << 8 >>> 8;
      long var10001 = var8 ^ 128353385700930L;
      int var10 = (int)((var8 ^ 128353385700930L) >>> 32);
      int var11 = (int)((var8 ^ 128353385700930L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      ChromaPipeline2.Inner_q var13 = new ChromaPipeline2.Inner_q(var1, var2, var3, var5, 0.32F, 1.0F);
      this.a(var10, (short)var11, var13, (char)var12);
      ThreadLocalRandom var15 = ThreadLocalRandom.current();
      int var16 = 0;
      boolean var14 = false;

      while (var16 < 5) {
         double var17 = var15.nextDouble() * Math.PI * 2.0;
         float var19 = var3 * (1.05F + 0.55F * var15.nextFloat());
         float var20 = var3 * (0.16F + 0.12F * var15.nextFloat());
         float var21 = var5 + 0.05F + 0.14F * var15.nextFloat();
         var13 = new ChromaPipeline2.Inner_q(var1 + (float)Math.cos(var17) * var19, var2 + (float)Math.sin(var17) * var19 * 0.8F, var20, var21, 0.22F, 1.0F);
         this.a(var10, (short)var11, var13, (char)var12);
         var16++;
         if (var14) {
            break;
         }
      }
   }

   private void a(int var1, short var2, ChromaPipeline2.Inner_q var3, char var4) {
      long var5 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      if (this.M.size() >= a(28166, 5397621751749390619L ^ var5)) {
         this.M.removeFirst();
      }

      this.M.add(var3);
   }

   private static float k(int var0, long var1) {
      String[] var4 = D;
      int var5 = Math.clamp((long)var0, 0, a(32703, 2538450509943414780L ^ var1));
      byte var3 = 0;
      int var6 = 0;

      while (var6 < a(9108, 3716551860149535680L ^ var1)) {
         char var7;
         int var8;
         char var10000;
         label85: {
            var7 = var4[var6].charAt(var5);
            var10000 = var7;
            var8 = var3;
            if (var1 >= 0L) {
               if (var3 != 0) {
                  return (float)var7;
               }

               var8 = 13256;
               if (var1 <= 1L) {
                  break label85;
               }

               var8 = a(13256, 2283269285988258702L ^ var1);
            }

            if (var7 == var8) {
               return (float)var6;
            }

            var10000 = var7;
            var8 = var3;
         }

         label87: {
            if (var1 > 1L) {
               if (var8 != 0) {
                  return (float)var10000;
               }

               var8 = 21356;
               if (var1 < 1L) {
                  break label87;
               }

               var8 = a(21356, 8872982812511941384L ^ var1);
            }

            if (var10000 == var8) {
               return (float)var6;
            }

            var10000 = var7;
            var8 = var3;
         }

         label89: {
            if (var1 > 0L) {
               if (var8 != 0) {
                  return (float)var10000;
               }

               var8 = 2986;
               if (var1 <= 1L) {
                  break label89;
               }

               var8 = a(2986, 7689477519697570777L ^ var1);
            }

            if (var10000 == var8) {
               return (float)var6;
            }

            var10000 = var7;
            var8 = var3;
         }

         if (var1 > 1L) {
            if (var8 != 0) {
               return (float)var10000;
            }

            var8 = a(3246, 3096511539347156209L ^ var1);
         }

         if (var10000 != var8) {
            var6++;
            if (var3 == 0) {
               continue;
            }
            break;
         }

         return (float)var6;
      }

      return 10.0F;
   }

   private static float z(short var0, int var1, short var2, float var3) {
      long var4 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48;
      long var6 = var4 ^ 83904204955665L;
      return Math.min(k((int)Math.floor((double)(var3 - 0.3F)), var6), k((int)Math.floor((double)(var3 + 0.3F)), var6));
   }

   private static float G(short var0, float var1, long var2) {
      long var4 = (long)var0 << 48 | var2 << 16 >>> 16;
      long var10001 = var4 ^ 24533430767069L;
      int var6 = (int)((var4 ^ 24533430767069L) >>> 48);
      int var7 = (int)((var4 ^ 24533430767069L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var9 = false;
      float var10000 = var1;
      float var13 = 21.45F;
      if (var0 >= 0) {
         if (var1 > 21.45F) {
            if (var2 <= 1L) {
               return var1 - 26.55F;
            }

            if (var1 < 26.55F) {
               float var10 = (var1 - 21.45F) / 5.0999985F;
               float var11 = z((short)var6, var7, (short)var8, 21.45F);
               float var12 = z((short)var6, var7, (short)var8, 26.55F);
               return var11 + (var12 - var11) * var10 - 2.0F * (float)Math.sin(Math.PI * (double)var10) - 0.45F;
            }
         }

         var10000 = z((short)var6, var7, (short)var8, var1) - 0.45F;
         var13 = 0.12F * (float)Math.abs(Math.sin(Math.PI * (double)var1 / 0.6F));
      }

      return var10000 - var13;
   }

   private void o(long var1, GfxAlphaDepth var3) {
      long var4 = var1 ^ 99150630146821L;
      long var6 = var1 ^ 36552595723225L;
      long var8 = var1 ^ 122862876306264L;
      GpuDevice var11 = RenderSystem.getDevice();
      boolean var10 = false;
      boolean var10000 = this.h(var4, var11);
      if (!var10) {
         if (!var10000) {
            return;
         }

         var10000 = var11.precompilePipeline(c).isValid();
      }

      if (var10000) {
         int var14;
         int var15;
         label74: {
            float var12 = (float)Math.hypot((double)var3.transform().m00(), (double)var3.transform().m01());
            float var13 = Math.max(0.5F, var3.pixelScale() * var12);
            var14 = Math.max(1, Math.round(this.z * var13));
            var15 = Math.max(1, Math.round(this.N * var13));
            class_6367 var22 = L;
            if (!var10) {
               if (L == null) {
                  L = new class_6367("Purxiy chroma preview", var14, var15, false);
                  if (!var10) {
                     break label74;
                  }
               }

               var22 = L;
            }

            label57:
            if (!var10) {
               if (var22.field_1482 == var14) {
                  var22 = L;
                  if (var10) {
                     break label57;
                  }

                  if (L.field_1481 == var15) {
                     break label74;
                  }
               }

               var22 = L;
            }

            var22.method_1234(var14, var15);
         }

         CommandEncoder var16 = var11.createCommandEncoder();
         var16.writeToBuffer(S.slice(), this.K(var14, var15, var8));
         RenderPass var17 = var16.createRenderPass(() -> {
            int var10000x = -2094367530 + -1159;
            int var10002x = (int)var6;
            return "Purxiy chroma preview";
         }, L.method_71639(), OptionalInt.empty());

         try {
            var17.setPipeline(c);
            RenderSystem.bindDefaultUniforms(var17);
            int var23 = 324136110 - 16668;
            int var25 = -324136110 - -5452;
            int var27 = (int)var1;
            var17.setUniform("PurxiyChromaPreview", S);
            var23 = 324136110 - 16674;
            var25 = -324136110 - -24405;
            var27 = (int)var1;
            var17.bindTexture("SceneSampler", y, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
            var17.draw(0, 3);
            if (var10) {
               return;
            }

            dev.purxiy.features.chroma.ChromaMirrorCapture.metric(a(324136110 - 16651, 324136110 + 3806, (int)var1));
         } catch (Throwable var21) {
            if (!var10 && var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var17 != null) {
            var17.close();
         }

         var3.image(
            L.method_71639(),
            RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
            true,
            this.I,
            this.E,
            this.z,
            this.N,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            12.0F,
            -1
         );
      }
   }
   private ByteBuffer K(int var1, int var2, long var3) {
      long var5 = var3 ^ 35962131940457L;
      long var7 = var3 ^ 113364779252843L;
      long var9 = var3 ^ 102890844969773L;
      long var11 = var3 ^ 46896688866076L;
      ChromaMode var14 = dev.purxiy.features.chroma.ChromaMode.of(this.d.Z.get());
      float var15 = (this.n - this.J) * 36.0F / (float)var1;
      Std140Builder var16 = Std140Builder.intoBuffer(F.clear())
         .putVec4((float)var1, (float)var2, var15, this.B)
         .putVec4(this.J, this.l, this.n, this.g)
         .putVec4(36.0F, 10.0F, this.d.f.floatValue(), 0.0F)
         .putVec4(H(var14.Z, var5), b(var11, var14.Z), f(var14.Z, var7), 0.0F)
         .putVec4(H(var14.V, var5), b(var11, var14.V), f(var14.V, var7), 0.0F)
         .putVec4(H(var14.r, var5), b(var11, var14.r), f(var14.r, var7), 0.0F);
      int var10001 = this.M.size();
      short var10002 = 17393;
      long var10003 = 8458424568136414536L ^ var3;
      int var17 = Math.min(var10001, 80);
      var16.putIVec4(var17, 0, 0, 0);
      float var18 = this.B;
      float var19 = this.B(var9);
      byte var13 = 0;
      float var20 = 1.0F - dev.purxiy.features.chroma.ChromaMirrorCapture.smoothstep(13.0F, 13.9F, var18);
      int var21 = 0;

      label77:
      while (true) {
         short var29 = 17393;
         long var30 = 8458424568136414536L ^ var3;
         label75:
         if (var21 < 80) {
            int var10000 = var21;
            if (var3 >= 1L) {
               if (var21 < var17) {
                  break label75;
               }

               var16.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               if (var3 <= 0L) {
                  if (var13 == 0) {
                     continue;
                  }

                  if (var3 > 1L) {
                     return var16.get();
                  }
                  break label75;
               }

               var10000 = var13;
            }

            if (var10000 == 0) {
               var21++;
               if (var13 == 0) {
                  continue;
               }

               if (var3 > 1L) {
                  return var16.get();
               }
            }
         } else if (var3 > 1L) {
            return var16.get();
         }

         do {
            ChromaPipeline2.Inner_q var22 = this.M.get(var21);
            float var23 = var18 - var22.D;
            float var24 = var13 == 0
               ? (var3 > 1L ? (var23 <= 0.0F ? 0.0F : Math.min(var23 / var22.i, 1.0F)) : Math.min(var23 / 0.0F, 1.0F))
               : Math.min(var23, 1.0F);
            float var25 = 1.0F - var24;
            float var26 = var22.y * (1.0F - var25 * var25 * var25);
            float var27 = (1.0F - dev.purxiy.features.chroma.ChromaMirrorCapture.smoothstep(var19, var19 + 1.3F, var23)) * var20;
            float var28 = var13 == 0
               ? (var23 < 0.0F ? 0.0F : var22.z * (1.0F - dev.purxiy.features.chroma.ChromaMirrorCapture.smoothstep(0.25F, 1.6F, var23)))
               : var23 * (1.0F - dev.purxiy.features.chroma.ChromaMirrorCapture.smoothstep(0.25F, 1.6F, var23));
            var16.putVec4(var22.L, var22.Y, var26, var27).putVec4(var28, 0.0F, 0.0F, 0.0F);
            var21++;
            if (var13 == 0) {
               continue label77;
            }
         } while (var3 <= 1L);

         return var16.get();
      }
   }

   private void A(GfxAlphaDepth var1, long var2) {
      int var4;
      int var5;
      int var6;
      int var7;
      long var8;
      float var11;
      float var10000;
      label24: {
         long var10001 = var2 ^ 1640879320308L;
         var4 = (int)((var2 ^ 1640879320308L) >>> 48);
         var5 = (int)((var2 ^ 1640879320308L) << 16 >>> 32);
         var6 = (int)(var10001 << 48 >>> 48);
         var7 = (int)((var2 ^ 25487114658089L) >>> 48);
         var8 = (var2 ^ 25487114658089L) << 16 >>> 16;
         var11 = -1.5F + 3.1F * this.B;
         boolean var10 = false;
         var10000 = var11;
         float var17 = -0.8F;
         if (!var10) {
            if (var11 < -0.8F) {
               return;
            }

            var10000 = var11;
            if (var10) {
               break label24;
            }

            var17 = 36.8F;
         }

         if (var10000 > var17) {
            return;
         }

         var10000 = this.I + (var11 / 36.0F - this.J) / (this.n - this.J) * this.z;
      }

      float var12 = var10000;
      float var13 = this.E + (G((short)var7, var11, var8) / 10.0F - this.l) / (this.g - this.l) * this.N;
      float var14 = this.z / ((this.n - this.J) * 36.0F);
      float var15 = var14 * 0.26F;
      float var16 = this.E + (z((short)var4, var5, (short)var6, var11) / 10.0F - this.l) / (this.g - this.l) * this.N;
      float var10003 = var15 * 1.3F;
      short var10005 = 29676;
      long var10006 = 3331132302293671798L ^ var2;
      var1.softCircle(var12, var16, var10003, var15, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.18F));
      var10003 = var15 * 2.6F;
      float var10004 = var15 * 2.0F;
      var10005 = 7194;
      var10006 = 7116627365095731376L ^ var2;
      var1.softCircle(var12, var13, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.45F));
      short var19 = 27940;
      long var21 = 7095009377867432340L ^ var2;
      var1.circle(var12, var13, var15, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), -1, 0.6F));
   }

   private boolean h(long var1, GpuDevice var3) {
      long var4 = var1 ^ 81040131719570L;
      long var6 = var1 ^ 114005038098772L;
      long var8 = var1 ^ 87091765149952L;
      boolean var10 = false;
      if (S == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = -50068740 - -((char)-2534);
            int var10001x = -50068740 - -((char)-29847);
            int var10002x = (int)var4;
            return "Purxiy chroma preview";
         });
         short var10002 = 1732;
         long var10003 = 5806093387142957087L ^ var1;
         S = var3.createBuffer(var10001, 136, x);
         short var10000 = 21489;
         long var17 = 5777638077186956592L ^ var1;
         F = MemoryUtil.memAlloc(2672);
      }

      if (Z != null) {
         return true;
      } else if (e) {
         return false;
      } else {
         try {
            class_1011 var11 = U(var8);

            try {
               Z = var3.createTexture(() -> {
                  int var10000x = -2138407050 - -((char)-28077);
                  int var10001x = 2138407050 - (char)-30859;
                  int var10002x = (int)var6;
                  return "Purxiy chroma preview landscape";
               }, 5, TextureFormat.RGBA8, var11.method_4307(), var11.method_4323(), 1, 1);
               y = var3.createTextureView(Z);
               var3.createCommandEncoder().writeToTexture(Z, var11);
               boolean var12 = true;
            } catch (Throwable var15) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (var11 != null) {
               var11.close();
            }

            return true;
         } catch (Exception var16) {
            e = true;
            int var18 = 1564975800 - 10778;
            int var19 = -1564975800 - -24782;
            int var20 = (int)var1;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Purxiy could not make Chroma's preview landscape", var16);
            return false;
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1011 U(long var0) throws Exception {
      class_1011[] var38 = null;
      long var2 = var0 ^ 5807117198258L;
      long var4 = var0 ^ 36236623409012L;
      long var10003 = 1369049505450870828L ^ var0;
      short var94 = 846;
      long var10004 = 5813596434709515411L ^ var0;
      class_1011 var7 = new class_1011(576, 160, true);
      class_1011 var8 = F("grass_block_side", var4, 0, false);
      int var61 = 30034;
      var10003 = 7120940419273882280L ^ var0;
      class_1011 var9 = F("grass_block_side_overlay", var4, -8798118, false);
      I(var8, var2, var9, 0, 0);
      var9.close();
      var61 = (int)var0;
      int var63 = 15637;
      var10003 = 2842424447577207504L ^ var0;
      class_1011 var10 = F("water_still", var4, -12618012, true);
      short var37 = 3021;
      long var41 = 1570774342967624723L ^ var0;
      class_1011[] var11 = new class_1011[128];
      short var42 = 6939;
      long var64 = 7601202900697289961L ^ var0;
      var11[71] = var8;
      var42 = 10932;
      long var65 = 577285378135401835L ^ var0;
      var63 = -50461950 - -((char)-2431);
      int var97 = -50461950 - -((char)-19332);
      int var112 = (int)var0;
      var11[68] = F("dirt", var4, 0, false);
      int var67 = 4251;
      var10003 = 7096829737944915826L ^ var0;
      int var99 = -50461950 - -((char)-2434);
      int var113 = -50461950 - -((char)-14454);
      var11[83] = F("stone", var4, 0, false);
      boolean var6 = false;
      var42 = 14799;
      long var68 = 923795422037554703L ^ var0;
      var67 = -50461950 - -((char)-2421);
      int var100 = -50461950 - -((char)-19053);
      int var114 = (int)var0;
      var11[76] = F("oak_log", var4, 0, false);
      var42 = 25250;
      long var70 = 8360335546253569352L ^ var0;
      var67 = -50461950 - -((char)-2424);
      int var101 = -50461950 - -((char)-3000);
      int var115 = (int)var0;
      short var116 = 14079;
      long var131 = 5660724646156744970L ^ var0;
      var11[79] = F("oak_leaves", var4, -10899920, false);
      var42 = 3765;
      long var72 = 2973557442425553277L ^ var0;
      var67 = -50461950 - -((char)-2429);
      int var102 = -50461950 - -((char)-6421);
      int var117 = (int)var0;
      var11[75] = F("cherry_log", var4, 0, false);
      var42 = 18370;
      long var74 = 939813924710828083L ^ var0;
      var67 = -50461950 - -((char)-2410);
      int var103 = 50461950 - (char)-6506;
      int var118 = (int)var0;
      var11[67] = F("cherry_leaves", var4, 0, false);
      var42 = 391;
      long var76 = 6100147244310629983L ^ var0;
      var11[87] = var10;
      var42 = 2419;
      long var77 = 7736678785864992411L ^ var0;
      var67 = -50461950 - -((char)-2418);
      int var104 = 50461950 - 32331;
      int var119 = (int)var0;
      var11[112] = F("poppy", var4, 0, false);
      var42 = 18248;
      long var79 = 67182069282293933L ^ var0;
      var67 = -50461950 - -((char)-2423);
      int var105 = 50461950 - (char)-22569;
      int var120 = (int)var0;
      var11[100] = F("dandelion", var4, 0, false);
      var42 = 8253;
      long var81 = 8424393419328565215L ^ var0;
      var67 = -50461950 - -((char)-2406);
      int var106 = -50461950 - -((char)-12857);
      int var121 = (int)var0;
      var11[99] = F("cornflower", var4, 0, false);
      var42 = 30851;
      long var83 = 5615240512861534048L ^ var0;
      var67 = -50461950 - -((char)-2409);
      int var107 = 50461950 - (char)-17301;
      int var122 = (int)var0;
      var11[97] = F("allium", var4, 0, false);
      var42 = 5982;
      long var85 = 3797635358795798691L ^ var0;
      var67 = -50461950 - -((char)-2427);
      int var108 = 50461950 - (char)-28729;
      int var123 = (int)var0;
      var11[116] = F("pink_tulip", var4, 0, false);
      var42 = 23036;
      long var87 = 8140095151279265283L ^ var0;
      var67 = -50461950 - -((char)-2389);
      int var109 = -50461950 - -((char)-31885);
      int var124 = (int)var0;
      var11[98] = F("azure_bluet", var4, 0, false);
      var42 = 4115;
      long var89 = 8079240345325707239L ^ var0;
      var67 = -50461950 - -((char)-2417);
      int var110 = 50461950 - (char)-25262;
      int var125 = (int)var0;
      short var126 = 17783;
      long var132 = 6700566774744763033L ^ var0;
      var11[103] = F("short_grass", var4, -8798118, false);
      boolean var22 = false /* VF: Semaphore variable */;

      label182: {
         try {
            var22 = true;
            int var12 = 0;

            label179:
            while (true) {
               var42 = 26641;
               long var91 = 7419865852301141997L ^ var0;
               if (var12 >= 10) {
                  var22 = false;
                  break;
               }

               int var13 = 0;

               while (true) {
                  var42 = 31282;
                  long var92 = 4298118096276289023L ^ var0;
                  if (var13 < 36) {
                     var38 = var11;
                     if (var6) {
                        var22 = false;
                        break label182;
                     }

                     class_1011 var14 = var11[D[var12].charAt(var13)];
                     if (!var6) {
                        if (var14 != null) {
                           short var127 = 14208;
                           long var133 = 7043841724801529932L ^ var0;
                           int var111 = var13 * 16;
                           short var134 = 14208;
                           long var10006 = 7043841724801529932L ^ var0;
                           I(var7, var2, var14, var111, var12 * 16);
                        }

                        var13++;
                     }

                     if (!var6) {
                        continue;
                     }
                  }

                  var12++;
                  if (!var6) {
                     break;
                  }

                  var22 = false;
                  break label179;
               }
            }
         } finally {
            if (var22) {
               class_1011[] var17 = var11;
               int var18 = var11.length;
               int var19 = 0;

               while (var19 < var18) {
                  class_1011 var20 = var17[var19];
                  if (!var6) {
                     if (var20 != null) {
                        var20.close();
                     }

                     var19++;
                  }

                  if (var6) {
                     break;
                  }
               }
            }
         }

         var38 = var11;
      }

      class_1011[] var24 = var38;
      int var26 = var24.length;
      int var28 = 0;

      while (var28 < var26) {
         class_1011 var15 = var24[var28];
         if (var6) {
            break;
         }

         if (!var6) {
            if (var15 != null) {
               var15.close();
            }

            var28++;
         }

         if (var6) {
            break;
         }
      }

      int var25 = 0;

      while (var25 < var7.method_4323()) {
         var26 = 0;

         while (true) {
            if (var26 < var7.method_4307()) {
               var28 = var7.method_61940(var26, var25);
               if (var6) {
                  break;
               }

               var42 = 7810;
               long var93 = 9114996343456895304L ^ var0;
               float var30 = (float)(var28 >>> 24) / 255.0F;
               int var135 = 29676;
               long var140 = 3331206330778418219L ^ var0;
               int var128 = var28 & 0xFF000000;
               short var141 = 14208;
               long var10007 = 7043841724801529932L ^ var0;
               var135 = var28 >> 16;
               short var142 = 22525;
               var10007 = 2132497158324672525L ^ var0;
               var135 = Math.round((float)(var135 & 0xFF) * var30);
               short var143 = 14208;
               var10007 = 7043841724801529932L ^ var0;
               int var129 = var128 | var135 << 16;
               short var144 = 24690;
               var10007 = 9026755783791144857L ^ var0;
               var135 = var28 >> 8;
               short var145 = 22525;
               var10007 = 2132497158324672525L ^ var0;
               var135 = Math.round((float)(var135 & 0xFF) * var30);
               short var146 = 13704;
               var10007 = 7851178816712227431L ^ var0;
               int var130 = var129 | var135 << 8;
               short var147 = 22525;
               var10007 = 2132497158324672525L ^ var0;
               var7.method_61941(var26, var25, var130 | Math.round((float)(var28 & 0xFF) * var30));
               var26++;
               if (!var6) {
                  continue;
               }
            }

            var25++;
            break;
         }

         if (var6) {
            break;
         }
      }

      return var7;
   }

   private static class_1011 F(String var0, long var1, int var3, boolean var4) throws Exception {
      class_1011 var19 = null;
      class_310 var6 = class_310.method_1551();
      boolean var5 = false;
      class_3300 var10000 = var6.method_1478();
      InputStream var7 = var10000.open(class_2960.method_60656("textures/block/" + var0 + ".png"));

      class_1011 var18;
      try {
         label108: {
            class_1011 var8 = class_1011.method_4309(var7);

            try {
               int var9 = var8.method_4307();
               int var37 = 14208;
               long var53 = 7043876444628211512L ^ var1;
               int var54 = 14208;
               long var71 = 7043876444628211512L ^ var1;
               class_1011 var10 = new class_1011(16, 16, true);
               int var11 = 0;

               label93:
               while (true) {
                  int var10001 = 14208;
                  long var38 = 7043876444628211512L ^ var1;
                  if (var11 < 16) {
                     int var12 = 0;

                     do {
                        var10001 = (short)14208;
                        long var39 = 7043876444628211512L ^ var1;
                        if (var12 >= 16) {
                           break;
                        }

                        var19 = var8;
                        if (var5) {
                           break label93;
                        }

                        int var13;
                        label85: {
                           var10001 = var12 * var9;
                           var37 = (short)14208;
                           long var55 = 7043876444628211512L ^ var1;
                           var10001 /= 16;
                           var37 = var11 * var9;
                           var54 = (short)14208;
                           long var72 = 7043876444628211512L ^ var1;
                           var13 = var8.method_61940(var10001, var37 / 16);
                           int var20 = var3;
                           if (!var5) {
                              if (var3 == 0) {
                                 break label85;
                              }

                              int var29 = 29676;
                              long var42 = 3331241466713641823L ^ var1;
                              int var21 = var13 & 0xFF000000;
                              int var43 = 14208;
                              long var57 = 7043876444628211512L ^ var1;
                              var29 = var13 >> 16;
                              var43 = (short)22525;
                              long var58 = 2132461196881180537L ^ var1;
                              var29 &= 255;
                              var54 = (short)14208;
                              long var73 = 7043876444628211512L ^ var1;
                              var43 = var3 >> 16;
                              var54 = (short)22525;
                              long var74 = 2132461196881180537L ^ var1;
                              var29 = Math.round((float)(var29 * (var43 & 0xFF)) / 255.0F);
                              int var46 = 14208;
                              long var61 = 7043876444628211512L ^ var1;
                              int var22 = var21 | var29 << 16;
                              var46 = (short)13704;
                              long var62 = 7851143582192030995L ^ var1;
                              var29 = var13 >> 8;
                              var46 = (short)22525;
                              long var63 = 2132461196881180537L ^ var1;
                              var29 &= 255;
                              var54 = (short)13704;
                              long var75 = 7851143582192030995L ^ var1;
                              var46 = var3 >> 8;
                              var54 = (short)22525;
                              long var76 = 2132461196881180537L ^ var1;
                              var29 = Math.round((float)(var29 * (var46 & 0xFF)) / 255.0F);
                              short var50 = 13704;
                              long var66 = 7851143582192030995L ^ var1;
                              int var23 = var22 | var29 << 8;
                              var50 = 22525;
                              long var67 = 2132461196881180537L ^ var1;
                              var29 = var13 & 0xFF;
                              var54 = (short)22525;
                              long var77 = 2132461196881180537L ^ var1;
                              var20 = var23 | Math.round((float)(var29 * (var3 & 0xFF)) / 255.0F);
                           }

                           var13 = var20;
                        }

                        var54 = ((var4) ? 1 : 0);
                        if (!var5) {
                           if (var4) {
                              short var78 = 29676;
                              long var79 = 3331241466713641823L ^ var1;
                              var54 = var13 | 0xFF000000;
                           } else {
                              var54 = var13;
                           }
                        }

                        var10.method_61941(var12, var11, var54);
                        var12++;
                     } while (!var5);

                     var11++;
                     if (!var5) {
                        continue;
                     }
                  }

                  var19 = var10;
                  break;
               }

               var18 = var19;
            } catch (Throwable var16) {
               if (!var5 && var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }
               }

               throw var16;
            }

            class_1011 var24 = var8;
            if (!var5) {
               if (var8 == null) {
                  break label108;
               }

               var24 = var8;
            }

            var24.close();
         }
      } catch (Throwable var17) {
         if (!var5 && var7 != null) {
            try {
               var7.close();
            } catch (Throwable var14) {
               var17.addSuppressed(var14);
            }
         }

         throw var17;
      }

      InputStream var25 = var7;
      if (!var5) {
         if (var7 == null) {
            return var18;
         }

         var25 = var7;
      }

      var25.close();
      return var18;
   }
   private static void I(class_1011 var0, long var1, class_1011 var3, int var4, int var5) {
      byte var13 = 0;
      int var7 = 0;
      byte var6 = 0;

      label91:
      while (true) {
         int var10000 = var7;

         label89:
         while (true) {
            int var10001 = 19283;
            long var10002 = 7444528864839739171L ^ var1;
            int var8;
            if (var10000 < 16) {
               var8 = 0;
            } else {
               if (var1 >= 0L) {
                  return;
               }

               var8 = 0;
            }

            while (true) {
               while (true) {
                  var10001 = (short)14208;
                  var10002 = 7043847462661315582L ^ var1;
                  if (var8 >= 16) {
                     break;
                  }

                  int var9 = var3.method_61940(var8, var7);
                  var10001 = (short)24382;
                  var10002 = 3640049978354840429L ^ var1;
                  var10000 = var9 >>> 24;
                  if (var6 != 0) {
                     continue label89;
                  }

                  int var10 = var10000;
                  if (var1 >= 1L) {
                     label82: {
                        var10000 = var10;
                        if (var6 == 0) {
                           if (var10 == 0) {
                              var13 = var6;
                              if (var1 < 1L) {
                                 break label82;
                              }

                              if (var6 == 0) {
                                 var8++;
                                 var13 = var6;
                                 break label82;
                              }
                           }

                           var10000 = var0.method_61940(var4 + var8, var5 + var7);
                        }

                        int var11 = var10000;
                        var10001 = var4 + var8;
                        int var19 = var5 + var7;
                        int var10003 = var10;
                        label74:
                        if (var1 >= 1L) {
                           if (var6 == 0) {
                              if (var1 > 1L) {
                                 long var10005 = 562614058290562087L ^ var1;
                                 if (var10 == 255) {
                                    var0.method_61941(var10001, var19, var9);
                                    var8++;
                                    var13 = var6;
                                    break label74;
                                 }

                                 short var10004 = 2494;
                                 var10005 = 3484420226160911829L ^ var1;
                                 var10003 = var11 | 0xFF000000;
                                 short var25 = 29676;
                                 long var10006 = 3331212137794903961L ^ var1;
                                 var10003 = dev.purxiy.gfx.GfxHelper_L.lerp(var10003, var9 | 0xFF000000, (float)var10 / 255.0F);
                                 var10004 = 27332;
                                 var10005 = 301632001623295621L ^ var1;
                                 var10003 &= 16777215;
                              } else {
                                 var10003 = var10 & 10331;
                              }
                           }

                           short var27 = 7810;
                           long var29 = 9115001600813036282L ^ var1;
                           int var23 = Math.max(var11 >>> 24, var10);
                           var27 = 7810;
                           var29 = 9115001600813036282L ^ var1;
                           var0.method_61941(var10001, var19, var10003 | var23 << 24);
                           var8++;
                           var13 = var6;
                        } else {
                           var0.method_61941(var10001, var19, var10 | var6);
                           var8++;
                           var13 = var6;
                        }
                     }

                     if (var13 != 0) {
                        break;
                     }
                  }
               }

               var7++;
               if (var1 <= 1L) {
                  return;
               }

               if (var6 == 0) {
                  continue label91;
               }

               if (var1 >= 0L) {
                  return;
               }

               var8 = 0;
            }
         }
      }
   }

   private static float H(int var0, long var1) {
      short var10001 = 14208;
      long var10002 = 7043799869247538552L ^ var1;
      int var10000 = var0 >>> 16;
      var10001 = 22525;
      var10002 = 2132591648601220409L ^ var1;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   private static float b(long var0, int var2) {
      short var10001 = 13704;
      long var10002 = 7851090856415682598L ^ var0;
      int var10000 = var2 >>> 8;
      var10001 = 22525;
      var10002 = 2132585118805885516L ^ var0;
      return (float)(var10000 & 0xFF) / 255.0F;
   }

   private static float f(int var0, long var1) {
      short var10001 = 22525;
      long var10002 = 2132519715328433467L ^ var1;
      return (float)(var0 & 0xFF) / 255.0F;
   }
   static {
      long var13 = 73421091457646L;
      String[] var11 = new String[45];
      int var9 = 0;
      String var8 = "\u008cô\u0084\"\u008eT¾\u008c!Ñ1 Ûïu\u0011\u0088wú-g\n\u0091\u0082eX\\Pã\u0003\u001dÛ\u000fzè\u0010\u0084b\u00851èbÕ'\u0084á\r.\nmJ\u0080y§C>ÍÏ\u0015\u0005Yäd\u0017 \u0010\u0015\u0014uÒÛ\u0006\u000f+\u001aÚµ@ÝÞñ@$Ý\u000bCÚ\u0087¬s.\u0011=ø)Äën\u00025\u009a(\u0088Ëç\u0006\u0004\u001a\u000e\u0098\u000fåó)\t\u0006WÎÜ\u00042\u0004á¯$\fÇT\u000f)\u0017Æ9\u008añ¥ý\"<ÿµJ!\u008a±Ñíxxú®¸'¬Ö MÇ?{\\\u0007?¬3\u0098GÖe$ý\u0010\n\u0095\u0082$Ó?HR\u009e\u009eE¥\u0013\u0086×G9~¤t¦;C¤þ\u0017sÐ.\u008d\u0006'C_\u0005\u0092È\r\u0080Á\u000fB\u009d÷\u0011·´Cê4\u001f?é{ß|\fåKÝ\u0017\\\f(æ\u0082MTq\n±0â\u000b}®$Y\u0016Ý\t·üM©$¯/Hu\u000b\u0089\u000fq\u0019v\u0097g¼\\ûw$«¿\u008d-]~K9\u0016ß\u0018\u001c±`í^h\u000fÇ+6\u0093¹\u008aíßf5:Ù¿\u0084y\u0082®¦\u0004¹ð\u008f\u0018\u0013\u0089{$Ó\u009aj_@\b?OOgÝàK\u0081«H\u0005-1\u0096Ë\u009e\u000büPÐ\u0002§=bR\u001c8¢$\u0013\u009dû\bÝöYe\u0019Tù\u0004äNj¶µ\f8ZÉ½FO\u0012g\u0099\"ÅV-½\u0086ÁÞ\u000e\u00152\u0093SÎtÉá?Ê§Lît6\u0080*6\u0010-Á\u009d\nP\u0087J\u0003X±Å\u0093å¤\u001fÌ\u0089\u008c\u008d\u008f¡\u009e2%\u0006±ÚË°wúÈ\nò\u0082f\u008a\u0083)àGÒh\u0015È·0\rÅ´\u0004\u0088\u0090~\u0014>Å6L\u0019\u0004[íô5\u0090\u00131w\u0016\u009f\u0084²ß¾/S;\u0018z\u0006\u000eS¦d\"2\u001fÂù2\u0089%\u0005\u0092\u000býkoZ.Ã\u0081\u008bþÚè\r\u0012+\u0015mRö\"×/GE\u008b}\u0006+Áy¯ðÂ\u0013\u0001ú`§T@#FÔ¤f@ïÅÕH'Ë\u009c\u000f?a¸µw£\u0093,6M\u00ad\u0097°o\u0004$ðQæ\u00900É¸Ïýh\f\u00adt65ô\u0013\n¢Þ\u0093-é]ç%N\u0003\u00122\u0097±QÀÉÃ\f\u009au2Ð¡ô\u0097ùu®ª\r\u0005G5\\òã)p!\u0088~ä\u009a|\u008em--«KGm\u0088äD³R+\u0097\u009a&oÅ\\y.ñ`jdñ,H2\nduÏ\u0013Äy\u008d\u0093¯bùAÜ\u001fÕK4]\u008a[Ì©á$\u0099óËÅ\u0095ORR5²|ØTÕ|Å>b)\u0097ë\u0004\u0002x\u009a\u0081\u0088þç \u0004«\u000eg\u000f\u001a\u0018µça¬YÉ_Ò\u0010åô§õ\"ôß\u0014B\u000b±  ó±$»\u008aÂÑ\u009bYð\u0090;°\u001276\u0090\u0088 ¤\u0093@ói'ý³ÊW-\u008bü¶ßA8¾\u0084l$\u009e`J·ë\u0001\u009f\u009bÁ\u008bâÿ\u00871\u0006Y8ñ\u0089åÿJ\u0080±Ê¸\u0082Ù¦DA7\u000bôoh\u000bc·i®Ø¨»þ\u0096fb\u0018\u0018Õï\u0083{H¬p\u0006°T\u0016÷$YÎí\u009c½KRÔfV";
      int var10 = "\u008cô\u0084\"\u008eT¾\u008c!Ñ1 Ûïu\u0011\u0088wú-g\n\u0091\u0082eX\\Pã\u0003\u001dÛ\u000fzè\u0010\u0084b\u00851èbÕ'\u0084á\r.\nmJ\u0080y§C>ÍÏ\u0015\u0005Yäd\u0017 \u0010\u0015\u0014uÒÛ\u0006\u000f+\u001aÚµ@ÝÞñ@$Ý\u000bCÚ\u0087¬s.\u0011=ø)Äën\u00025\u009a(\u0088Ëç\u0006\u0004\u001a\u000e\u0098\u000fåó)\t\u0006WÎÜ\u00042\u0004á¯$\fÇT\u000f)\u0017Æ9\u008añ¥ý\"<ÿµJ!\u008a±Ñíxxú®¸'¬Ö MÇ?{\\\u0007?¬3\u0098GÖe$ý\u0010\n\u0095\u0082$Ó?HR\u009e\u009eE¥\u0013\u0086×G9~¤t¦;C¤þ\u0017sÐ.\u008d\u0006'C_\u0005\u0092È\r\u0080Á\u000fB\u009d÷\u0011·´Cê4\u001f?é{ß|\fåKÝ\u0017\\\f(æ\u0082MTq\n±0â\u000b}®$Y\u0016Ý\t·üM©$¯/Hu\u000b\u0089\u000fq\u0019v\u0097g¼\\ûw$«¿\u008d-]~K9\u0016ß\u0018\u001c±`í^h\u000fÇ+6\u0093¹\u008aíßf5:Ù¿\u0084y\u0082®¦\u0004¹ð\u008f\u0018\u0013\u0089{$Ó\u009aj_@\b?OOgÝàK\u0081«H\u0005-1\u0096Ë\u009e\u000büPÐ\u0002§=bR\u001c8¢$\u0013\u009dû\bÝöYe\u0019Tù\u0004äNj¶µ\f8ZÉ½FO\u0012g\u0099\"ÅV-½\u0086ÁÞ\u000e\u00152\u0093SÎtÉá?Ê§Lît6\u0080*6\u0010-Á\u009d\nP\u0087J\u0003X±Å\u0093å¤\u001fÌ\u0089\u008c\u008d\u008f¡\u009e2%\u0006±ÚË°wúÈ\nò\u0082f\u008a\u0083)àGÒh\u0015È·0\rÅ´\u0004\u0088\u0090~\u0014>Å6L\u0019\u0004[íô5\u0090\u00131w\u0016\u009f\u0084²ß¾/S;\u0018z\u0006\u000eS¦d\"2\u001fÂù2\u0089%\u0005\u0092\u000býkoZ.Ã\u0081\u008bþÚè\r\u0012+\u0015mRö\"×/GE\u008b}\u0006+Áy¯ðÂ\u0013\u0001ú`§T@#FÔ¤f@ïÅÕH'Ë\u009c\u000f?a¸µw£\u0093,6M\u00ad\u0097°o\u0004$ðQæ\u00900É¸Ïýh\f\u00adt65ô\u0013\n¢Þ\u0093-é]ç%N\u0003\u00122\u0097±QÀÉÃ\f\u009au2Ð¡ô\u0097ùu®ª\r\u0005G5\\òã)p!\u0088~ä\u009a|\u008em--«KGm\u0088äD³R+\u0097\u009a&oÅ\\y.ñ`jdñ,H2\nduÏ\u0013Äy\u008d\u0093¯bùAÜ\u001fÕK4]\u008a[Ì©á$\u0099óËÅ\u0095ORR5²|ØTÕ|Å>b)\u0097ë\u0004\u0002x\u009a\u0081\u0088þç \u0004«\u000eg\u000f\u001a\u0018µça¬YÉ_Ò\u0010åô§õ\"ôß\u0014B\u000b±  ó±$»\u008aÂÑ\u009bYð\u0090;°\u001276\u0090\u0088 ¤\u0093@ói'ý³ÊW-\u008bü¶ßA8¾\u0084l$\u009e`J·ë\u0001\u009f\u009bÁ\u008bâÿ\u00871\u0006Y8ñ\u0089åÿJ\u0080±Ê¸\u0082Ù¦DA7\u000bôoh\u000bc·i®Ø¨»þ\u0096fb\u0018\u0018Õï\u0083{H¬p\u0006°T\u0016÷$YÎí\u009c½KRÔfV"
         .length();
      char var7 = 21;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var61;
            label65: {
               char[] var35 = var10000.toCharArray();
               int var10003 = var35.length;
               int var12 = 0;
               var61 = var35;
               int _vf_len_1 = var10003;
               char[] var77;
               int var10004;
               if (var10003 <= 1) {
                  var77 = var35;
                  var10004 = var12;
               } else {
                  var61 = var35;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var77 = var35;
                  var10004 = var12;
               }

               while (true) {
                  var77[var10004] = (char)(var77[var10004] ^ switch (var12 % 7) {
                     case 0 -> 49;
                     case 1 -> 123;
                     case 2 -> 27;
                     case 3 -> 112;
                     case 4 -> 40;
                     case 5 -> 16;
                     default -> 14;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var77 = var61;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var77 = var61;
                     var10004 = var12;
                  }
               }
            }

            String var84 = new String(var61).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var84;
                  if ((var17 += var7) >= var10) {
                     o = var11;
                     p = new String[45];
                     long[] var4 = new long[55];
                     int var1 = 0;
                     String var2 = "\u0003t[¢©\u0017çæv\u009eH\u0080Ê¦¦ª\u0001·üq\u0004Ù°·©ìS ¯æ\u0000\u001bZ=s\u0011\u009bO\u0015ù\u000e\t4\u009a&%\f39F14mÿeI\tÀ%v7ngßG¼NÉ<5B\u0011\u001bëµßünÆ\u009dæÏ?zÆ\u008e\tÆ\u0090\u0013,\u000eLh#\u000eE^\u001a\u0093%GÚ\u001fÅYíÁbîrcÍü`\u0094³\u0093ýÙôêÂ{eÚ%d× 5¯¡\u0091\u0012\u000fËá¦Äe\u0098m?\u009c\u0004\\\u0081+\fÜ¹Ù_\u000f+rÂ¶©\u0015\u000fË \u008bÓIpÅ8äkß\u008e Æ¥äû\u0087\u00127z¿>°ú2\u0090\u001e0*\u001b±\u0098<DÌ\u009dâ°1\u0095ü\u0084É\u0015XQ¡N¹\u008b\u0097\u0096Â³\u0084\bP¯\u001bëxXq¶¾S·B¨\u0017Ö\u0083A¤\u0095R*\u009f\u0086\u000e&T\u009f\u0090\u0010\u009a,\u001dx»V\u009evs\u008d\u001dé\u0089Ô\u007f\u0003¾µ\u0083µÆ32\u0084Ö\u0086\u0010#Þ¿@´âÊ\u008eë\u0013É-²µ\u008cp\u009e\u008dþl>ú¨º}\u0010\u0013\u000bî\u0082\u0005\u0016wJÍ\u008eê \u007fS®ÞV\u001b\u0088\u0089_\u0019`\u0007kNìnb\by¹\u000e% \u0005\tO\u0088\u008eyöóª[\t®\u000f\u0085\u0011w4ü\u009d,¼+Ü\u0098°±ZæåC¼\u009b\fyM5ÕúÑ÷\u0082!\f\u001e\r/ÎYJ÷(!\u0084»\u0006ëpTÓ»RÊÖ,f×ê {$/÷\u001fóD\u0082\u001c\u000f\u008eK\t?]MºD\f¿";
                     int var3 = "\u0003t[¢©\u0017çæv\u009eH\u0080Ê¦¦ª\u0001·üq\u0004Ù°·©ìS ¯æ\u0000\u001bZ=s\u0011\u009bO\u0015ù\u000e\t4\u009a&%\f39F14mÿeI\tÀ%v7ngßG¼NÉ<5B\u0011\u001bëµßünÆ\u009dæÏ?zÆ\u008e\tÆ\u0090\u0013,\u000eLh#\u000eE^\u001a\u0093%GÚ\u001fÅYíÁbîrcÍü`\u0094³\u0093ýÙôêÂ{eÚ%d× 5¯¡\u0091\u0012\u000fËá¦Äe\u0098m?\u009c\u0004\\\u0081+\fÜ¹Ù_\u000f+rÂ¶©\u0015\u000fË \u008bÓIpÅ8äkß\u008e Æ¥äû\u0087\u00127z¿>°ú2\u0090\u001e0*\u001b±\u0098<DÌ\u009dâ°1\u0095ü\u0084É\u0015XQ¡N¹\u008b\u0097\u0096Â³\u0084\bP¯\u001bëxXq¶¾S·B¨\u0017Ö\u0083A¤\u0095R*\u009f\u0086\u000e&T\u009f\u0090\u0010\u009a,\u001dx»V\u009evs\u008d\u001dé\u0089Ô\u007f\u0003¾µ\u0083µÆ32\u0084Ö\u0086\u0010#Þ¿@´âÊ\u008eë\u0013É-²µ\u008cp\u009e\u008dþl>ú¨º}\u0010\u0013\u000bî\u0082\u0005\u0016wJÍ\u008eê \u007fS®ÞV\u001b\u0088\u0089_\u0019`\u0007kNìnb\by¹\u000e% \u0005\tO\u0088\u008eyöóª[\t®\u000f\u0085\u0011w4ü\u009d,¼+Ü\u0098°±ZæåC¼\u009b\fyM5ÕúÑ÷\u0082!\f\u001e\r/ÎYJ÷(!\u0084»\u0006ëpTÓ»RÊÖ,f×ê {$/÷\u001fóD\u0082\u001c\u000f\u008eK\t?]MºD\f¿"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var42 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var42, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var42 = var1++;
                        long var67 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var85 = -1;

                        while (true) {
                           long var103 = var67 ^ var13;
                           switch (var85) {
                              case 0:
                                 var19[var42] = var103;
                                 if (var0 >= var3) {
                                    s = var4;
                                    t = new Integer[55];
                                    short var20 = 30545;
                                    O = 10;
                                    short var21 = 22104;
                                    Q = -12618012;
                                    short var22 = 26044;
                                    H = -8798118;
                                    short var23 = 7070;
                                    b = -4222985;
                                    short var24 = 21704;
                                    i = 36;
                                    short var25 = 25439;
                                    C = 2672;
                                    short var26 = 25185;
                                    K = -10899920;
                                    short var27 = 9824;
                                    j = 80;
                                    long var69 = 73421091455006L ^ var13;
                                    int var53 = -1;
                                    x = var69;
                                    String[] var28 = new String[10];
                                    int var87 = -1374400020 + -((char)-8587);
                                    int var104 = 1374531090 - (char)-16497;
                                    int var114 = (int)var13;
                                    var28[0] = "..............................CCC...";
                                    int var88 = -1374400020 + -((char)-8558);
                                    int var105 = 1374400020 + (char)-5564;
                                    var114 = (int)var13;
                                    var28[1] = "...OOO.......................CCCCC..";
                                    int var89 = -1374400020 + -((char)-8542);
                                    int var106 = 1374531090 - (char)-6316;
                                    var114 = (int)var13;
                                    var28[2] = "..OOOOO......................CCCCC..";
                                    int var90 = -1374400020 + -((char)-8584);
                                    int var107 = -1374531090 - -((char)-1739);
                                    var114 = (int)var13;
                                    var28[3] = "..OOOOO.......................CKC...";
                                    int var91 = -1374400020 + -((char)-8589);
                                    int var108 = 1374531090 - (char)-9220;
                                    var114 = (int)var13;
                                    var28[4] = "...OLO..........g..............K....";
                                    int var92 = -1374400020 + -((char)-8545);
                                    int var109 = 1374531090 - (char)-5668;
                                    var114 = (int)var13;
                                    var28[5] = "....L......GGGGGGt.............K..a.";
                                    int var93 = -1374400020 + -((char)-8592);
                                    int var110 = 1374531090 - (char)-20775;
                                    var114 = (int)var13;
                                    var28[6] = ".g..L.p..GGDDDDDDGG.c.....GGGGGGGGGG";
                                    int var94 = -1374400020 + -((char)-8552);
                                    int var111 = -1374531090 - -((char)-16442);
                                    var114 = (int)var13;
                                    var28[7] = "GGGGGGGGGDDDDDDDDDDGGGWWWWDDDDDDDDDD";
                                    int var95 = -1374400020 + -((char)-8554);
                                    int var112 = -1374531090 - -((char)-8734);
                                    var114 = (int)var13;
                                    var28[8] = "DDDDDDDDDDDSDDDDDDDDDDDDDDDDSDDDDDDD";
                                    int var96 = -1374400020 + -((char)-8591);
                                    int var113 = 1374400020 + (char)-2222;
                                    var114 = (int)var13;
                                    var28[9] = "DDDSDDDDSSSSSDDDDDSSSSSSSSSSSDDDDDDD";
                                    D = var28;
                                    Builder var29 = RenderPipeline.builder(new Snippet[0]);
                                    var53 = -1374400020 + -((char)-8580);
                                    int var70 = 1374531090 - (char)-10404;
                                    int var97 = (int)var13;
                                    Builder var30 = var29.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/chroma_preview"));
                                    var53 = -1374400020 + -((char)-8544);
                                    int var71 = -1374531090 - -((char)-10144);
                                    int var98 = (int)var13;
                                    Builder var31 = var30.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/chroma"));
                                    var53 = -1374400020 + -((char)-8534);
                                    int var72 = 1374531090 - (char)-12879;
                                    int var99 = (int)var13;
                                    Builder var32 = var31.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/chroma_preview"));
                                    var53 = -1374400020 + -((char)-8588);
                                    int var73 = 1374531090 - (char)-7342;
                                    int var100 = (int)var13;
                                    Builder var33 = var32.withUniform("PurxiyChromaPreview", class_10789.field_60031);
                                    var53 = -1374400020 + -((char)-8593);
                                    int var74 = 1374531090 - (char)-7789;
                                    int var101 = (int)var13;
                                    c = var33.withSampler("SceneSampler")
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var42] = var103;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = ",ÖQþ\u0014[\u0004ÐDC#\u0090\u00822\u0083O";
                                 var3 = ",ÖQþ\u0014[\u0004ÐDC#\u0090\u00822\u0083O".length();
                                 var0 = 0;
                           }

                           int var44 = var0;
                           var0 += 8;
                           var5 = var2.substring(var44, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var42 = var1++;
                           var67 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var85 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var84;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "Ø+ã¿ò,\u0090sm\u0096w\\5EP×ò ÐßÔ\råYf¥\u0017z\u00140\u0017±Á-6S\u0017ÚMh\u0097TL\u000e\u009b÷äCª|\u000f_ÄëA-|\u000eaH";
                  var10 = "Ø+ã¿ò,\u0090sm\u0096w\\5EP×ò ÐßÔ\råYf¥\u0017z\u00140\u0017±Á-6S\u0017ÚMh\u0097TL\u000e\u009b÷äCª|\u000f_ÄëA-|\u000eaH".length();
                  var7 = '$';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 14642) & 65535;
      if (p[var3] == null) {
         char[] var4 = o[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 129;
            case 1 -> 102;
            case 2 -> 205;
            case 3 -> 97;
            case 4 -> 248;
            case 5 -> 216;
            case 6 -> 103;
            case 7 -> 106;
            case 8 -> 48;
            case 9 -> 15;
            case 10 -> 89;
            case 11 -> 43;
            case 12 -> 231;
            case 13 -> 245;
            case 14 -> 194;
            case 15 -> 27;
            case 16 -> 183;
            case 17 -> 163;
            case 18 -> 117;
            case 19 -> 99;
            case 20 -> 160;
            case 21 -> 140;
            case 22 -> 190;
            case 23 -> 169;
            case 24 -> 191;
            case 25 -> 108;
            case 26 -> 170;
            case 27 -> 5;
            case 28 -> 153;
            case 29 -> 16;
            case 30 -> 66;
            case 31 -> 213;
            case 32 -> 253;
            case 33 -> 176;
            case 34 -> 196;
            case 35 -> 158;
            case 36 -> 24;
            case 37 -> 30;
            case 38 -> 207;
            case 39 -> 122;
            case 40 -> 173;
            case 41 -> 2;
            case 42 -> 182;
            case 43 -> 119;
            case 44 -> 178;
            case 45 -> 219;
            case 46 -> 241;
            case 47 -> 224;
            case 48 -> 188;
            case 49 -> 193;
            case 50 -> 212;
            case 51 -> 21;
            case 52 -> 80;
            case 53 -> 172;
            case 54 -> 246;
            case 55 -> 185;
            case 56 -> 123;
            case 57 -> 210;
            case 58 -> 161;
            case 59 -> 39;
            case 60 -> 52;
            case 61 -> 96;
            case 62 -> 209;
            case 63 -> 198;
            case 64 -> 127;
            case 65 -> 11;
            case 66 -> 32;
            case 67 -> 79;
            case 68 -> 41;
            case 69 -> 109;
            case 70 -> 203;
            case 71 -> 10;
            case 72 -> 146;
            case 73 -> 111;
            case 74 -> 18;
            case 75 -> 233;
            case 76 -> 23;
            case 77 -> 220;
            case 78 -> 151;
            case 79 -> 249;
            case 80 -> 93;
            case 81 -> 88;
            case 82 -> 144;
            case 83 -> 145;
            case 84 -> 29;
            case 85 -> 0;
            case 86 -> 87;
            case 87 -> 208;
            case 88 -> 91;
            case 89 -> 143;
            case 90 -> 81;
            case 91 -> 154;
            case 92 -> 85;
            case 93 -> 221;
            case 94 -> 229;
            case 95 -> 42;
            case 96 -> 35;
            case 97 -> 125;
            case 98 -> 149;
            case 99 -> 189;
            case 100 -> 56;
            case 101 -> 150;
            case 102 -> 33;
            case 103 -> 206;
            case 104 -> 31;
            case 105 -> 68;
            case 106 -> 83;
            case 107 -> 72;
            case 108 -> 114;
            case 109 -> 22;
            case 110 -> 110;
            case 111 -> 64;
            case 112 -> 12;
            case 113 -> 222;
            case 114 -> 8;
            case 115 -> 47;
            case 116 -> 200;
            case 117 -> 50;
            case 118 -> 45;
            case 119 -> 3;
            case 120 -> 174;
            case 121 -> 226;
            case 122 -> 218;
            case 123 -> 101;
            case 124 -> 165;
            case 125 -> 63;
            case 126 -> 67;
            case 127 -> 1;
            case 128 -> 13;
            case 129 -> 225;
            case 130 -> 40;
            case 131 -> 60;
            case 132 -> 240;
            case 133 -> 197;
            case 134 -> 175;
            case 135 -> 252;
            case 136 -> 255;
            case 137 -> 37;
            case 138 -> 58;
            case 139 -> 82;
            case 140 -> 59;
            case 141 -> 254;
            case 142 -> 28;
            case 143 -> 20;
            case 144 -> 199;
            case 145 -> 4;
            case 146 -> 130;
            case 147 -> 247;
            case 148 -> 17;
            case 149 -> 55;
            case 150 -> 228;
            case 151 -> 135;
            case 152 -> 51;
            case 153 -> 137;
            case 154 -> 164;
            case 155 -> 236;
            case 156 -> 186;
            case 157 -> 179;
            case 158 -> 49;
            case 159 -> 187;
            case 160 -> 152;
            case 161 -> 214;
            case 162 -> 100;
            case 163 -> 184;
            case 164 -> 180;
            case 165 -> 65;
            case 166 -> 76;
            case 167 -> 75;
            case 168 -> 242;
            case 169 -> 211;
            case 170 -> 215;
            case 171 -> 25;
            case 172 -> 19;
            case 173 -> 159;
            case 174 -> 26;
            case 175 -> 204;
            case 176 -> 124;
            case 177 -> 202;
            case 178 -> 131;
            case 179 -> 121;
            case 180 -> 128;
            case 181 -> 115;
            case 182 -> 138;
            case 183 -> 157;
            case 184 -> 69;
            case 185 -> 134;
            case 186 -> 237;
            case 187 -> 243;
            case 188 -> 113;
            case 189 -> 84;
            case 190 -> 107;
            case 191 -> 232;
            case 192 -> 44;
            case 193 -> 104;
            case 194 -> 181;
            case 195 -> 73;
            case 196 -> 148;
            case 197 -> 177;
            case 198 -> 133;
            case 199 -> 166;
            case 200 -> 250;
            case 201 -> 239;
            case 202 -> 36;
            case 203 -> 147;
            case 204 -> 54;
            case 205 -> 92;
            case 206 -> 94;
            case 207 -> 168;
            case 208 -> 7;
            case 209 -> 136;
            case 210 -> 90;
            case 211 -> 201;
            case 212 -> 141;
            case 213 -> 14;
            case 214 -> 235;
            case 215 -> 120;
            case 216 -> 227;
            case 217 -> 112;
            case 218 -> 223;
            case 219 -> 70;
            case 220 -> 105;
            case 221 -> 71;
            case 222 -> 46;
            case 223 -> 244;
            case 224 -> 230;
            case 225 -> 217;
            case 226 -> 162;
            case 227 -> 53;
            case 228 -> 171;
            case 229 -> 34;
            case 230 -> 238;
            case 231 -> 118;
            case 232 -> 95;
            case 233 -> 38;
            case 234 -> 132;
            case 235 -> 61;
            case 236 -> 116;
            case 237 -> 6;
            case 238 -> 98;
            case 239 -> 167;
            case 240 -> 62;
            case 241 -> 156;
            case 242 -> 126;
            case 243 -> 77;
            case 244 -> 155;
            case 245 -> 9;
            case 246 -> 57;
            case 247 -> 234;
            case 248 -> 195;
            case 249 -> 192;
            case 250 -> 139;
            case 251 -> 86;
            case 252 -> 142;
            case 253 -> 74;
            case 254 -> 78;
            default -> 251;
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

         p[var3] = new String(var4).intern();
      }

      return p[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20315;
      if (t[var3] == null) {
         t[var3] = (int)(s[var3] ^ var1);
      }

      return t[var3];
   }

   private static record Inner_q(float L, float Y, float y, float D, float i, float z) {
      public float x() {
         return this.L;
      }

      public float y() {
         return this.Y;
      }

      public float radius() {
         return this.y;
      }

      public float born() {
         return this.D;
      }

      public float grow() {
         return this.i;
      }

      public float wet() {
         return this.z;
      }
   }
}
