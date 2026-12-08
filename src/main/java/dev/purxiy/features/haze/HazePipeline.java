package dev.purxiy.features.haze;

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
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class HazePipeline {
   public static final float h = 258.0F;
   private static final float T = 44.0F;
   private static final float e = 126.0F;
   private static final float M = 180.0F;
   private static final float l = 56.0F;
   private static final int P;
   private static final String[] K;
   private static final int q;
   private static final RenderPipeline f;
   @Nullable
   private static class_6367 b;
   @Nullable
   private static GpuBuffer z;
   @Nullable
   private static ByteBuffer G;
   @Nullable
   private static String S;
   private final HazeModule H;
   private final AssetHelper_O[] y;
   private final AssetHelper_O[] X;
   private final float[] F;
   private boolean Y;
   private float j;
   private float g;
   private float N;
   private float a;
   private float m;
   private float I;
   private int v;
   private boolean s;
   private static final String[] c;
   private static final String[] d;
   private static final long[] i;
   private static final Integer[] k;
   private static final long n;

   public HazePipeline(HazeModule var1) {
      this.y = new AssetHelper_O[K.length];
      this.X = new AssetHelper_O[K.length];
      this.F = new float[13];
      this.v = -1;
      this.H = var1;

      for (int var2 = 0; var2 < K.length; var2++) {
         this.y[var2] = AssetHelper_O.smooth(0.0F);
         this.X[var2] = AssetHelper_O.snappy(var2 == var1.H.index() ? 1.0F : 0.0F);
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 9734836810354L;
      long var8 = var6 ^ 16960938348539L;
      long var10 = var6 ^ 99286647668889L;
      long var10001 = var6 ^ 31948780735141L;
      int var12 = (int)((var6 ^ 31948780735141L) >>> 32);
      int var13 = (int)((var6 ^ 31948780735141L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      this.j = var2;
      this.g = var3;
      this.N = var4;
      this.s = var5 && !var1.masked();
      float var15 = Math.min(var1.dt, 0.1F);
      this.m += var15;
      this.I = this.I + var15 * this.H.V.floatValue();
      GfxAlphaDepth var16 = var1.canvas;
      var16.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Choose a colour", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var16.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "A valley in the haze, in your strength, height and glow", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      int var17 = this.H.H.index();
      int var18 = this.v >= 0 ? this.v : var17;
      this.Z(dev.purxiy.features.haze.HazeCustom.byName(K[var18], this.H.d.argb()), var12, (char)var13, var15, (short)var14);
      float var19 = var3 + 44.0F;
      var16.roundRect(var2, var19, var4, 126.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.06F));
      var16.pushClip(var2 + 3.0F, var19 + 3.0F, var4 - 6.0F, 120.0F, 8.0F);
      this.K(var16, var2 + 3.0F, var19 + 3.0F, var10, var4 - 6.0F, 120.0F);
      var16.popClip();
      var16.roundRectOutline(var2, var19, var4, 126.0F, 10.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.14F));
      this.d(var1, var16, var3 + 180.0F, var17, var8);
      HazeCustom var20 = dev.purxiy.features.haze.HazeCustom.byName(K[var18], this.H.d.argb());
      var16.circle(var2 + 3.0F, var3 + 258.0F - 12.0F, 2.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
      var16.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         var20.T,
         var2 + 14.0F,
         var3 + 258.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void d(UiCanvas var1, GfxAlphaDepth var2, float var3, int var4, long var5) {
      long var7 = var5 ^ 14065565962033L;
      long var9 = var5 ^ 98408509264664L;
      this.a = this.N / (float)K.length;
      float var12 = Math.min(13.5F, this.a * 0.3F);
      byte var11 = 0;
      float var13 = var3 + 4.0F + var12;
      int var14 = -1;
      int var15 = 0;

      while (true) {
         if (var15 < K.length) {
            float var16 = this.j + this.a * ((float)var15 + 0.5F);
            int var10000 = var11;
            if (var5 > 1L) {
               if (var11 != 0) {
                  break;
               }

               var10000 = ((this.s) ? 1 : 0);
            }

            label89: {
               label99: {
                  byte var10001 = var11;
                  if (var5 >= 1L) {
                     if (var11 == 0) {
                        if (var10000 == 0) {
                           break label99;
                        }

                        var10000 = ((var1.hover(this.y[var15], var16 - this.a / 2.0F, var3, this.a, 56.0F, UiCanvas.e.HAND)) ? 1 : 0);
                     }

                     var10001 = var11;
                  }

                  if (var10001 != 0) {
                     break label89;
                  }

                  if (var10000 != 0) {
                     var10000 = 1;
                     break label89;
                  }
               }

               var10000 = 0;
            }

            byte var17;
            label76: {
               var17 = (byte)var10000;
               var10000 = var17;
               if (var11 == 0) {
                  if (var17 == 0) {
                     break label76;
                  }

                  var10000 = var15;
               }

               var14 = var10000;
            }

            float var19;
            label69: {
               float var18;
               label68: {
                  float var20;
                  float var21;
                  HazeCustom var22;
                  label100: {
                     var18 = this.y[var15].target(var17 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
                     var19 = this.X[var15].target(var15 == var4 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
                     var10000 = var11;
                     var20 = 1.6F * var18;
                     var21 = var12 * (1.0F + 0.07F * var18);
                     var22 = dev.purxiy.features.haze.HazeCustom.byName(K[var15], this.H.d.argb());
                     if (var5 >= 1L) {
                        if (var11 == 0) {
                           if (var15 >= dev.purxiy.features.haze.HazeCustom.U.size()) {
                              break label100;
                           }

                           d(var2, var16, var13 - var20, var21, var22, var18, var19, var9);
                        }

                        var10000 = var11;
                     }

                     if (var5 < 0L) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break label68;
                     }
                  }

                  v(var2, var16, var13 - var20, var21, var22, var18, var19, var7);
               }

               var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var18), dev.purxiy.ui.theme.ThemePalette.TEXT, var19);
            }

            int var23 = var10000;
            var2.textEllipsized(
               var19 > 0.5F ? dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD : dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               K[var15],
               var16,
               var13 + var12 + 15.0F,
               10.5F,
               this.a - 4.0F,
               var23,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var15++;
            if (var11 == 0) {
               continue;
            }
         }

         if (var5 > 0L) {
            this.v = var14;
         }
         break;
      }
   }

   private static void d(GfxAlphaDepth var0, float var1, float var2, float var3, HazeCustom var4, float var5, float var6, long var7) {
      long var9;
      int var12;
      int var13;
      int var14;
      label19: {
         var9 = var7 ^ 77109102192980L;
         short var10000 = 32470;
         long var10001 = 5907623942154520846L ^ var7;
         var12 = 0xFF000000 | var4.R;
         short var16 = 8854;
         long var10002 = 5413167938227656002L ^ var7;
         var13 = 0xFF000000 | var4.c;
         short var17 = 8854;
         var10002 = 5413167938227656002L ^ var7;
         var14 = 0xFF000000 | var4.r;
         boolean var11 = false;
         GfxAlphaDepth var15 = var0;
         float var18 = var1;
         float var20 = var2;
         float var10003 = var3 * 0.45F;
         if (!var11) {
            var20 = var2 + var10003;
            var10003 = var3;
            float var10004 = 0.75F;
            if (var7 >= 0L) {
               var10003 = var3 * 0.75F;
               var10004 = var3 * 0.9F;
               short var10005 = 8854;
               long var10006 = 5413167938227656002L ^ var7;
               var0.softCircle(var1, var20, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.35F));
               if (!(var6 > 0.01F) && !(var5 > 0.01F)) {
                  break label19;
               }

               var15 = var0;
               var18 = var1;
               var20 = var2;
               var10003 = var3;
               var10004 = 0.8F;
            }

            var10003 *= var10004;
         }

         var15.glowCircle(var18, var20, var10003, var3 * 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var12, 0.42F * Math.max(var6, var5 * 0.5F)));
      }

      var0.circleRadial(var1, var2, var3, dev.purxiy.gfx.GfxHelper_L.shade(var12, 0.14F), dev.purxiy.gfx.GfxHelper_L.shade(var13, -0.2F));
      var0.softCircle(var1 + var3 * 0.28F, var2 + var3 * 0.3F, var3 * 0.3F, var3 * 0.45F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var14, 0.75F));
      var0.softCircle(var1 - var3 * 0.3F, var2 - var3 * 0.36F, var3 * 0.22F, var3 * 0.42F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.42F));
      float var23 = var3 - 0.5F;
      short var25 = 28883;
      long var26 = 8975937739737204482L ^ var7;
      var0.ring(var1, var2, var23, 1.0F, 620756991);
      b(var0, var1, var2, var3, var6, var9);
   }
   private static void v(GfxAlphaDepth var0, float var1, float var2, float var3, HazeCustom var4, float var5, float var6, long var7) {
      long var9;
      float var18;
      float var20;
      label43: {
         label42: {
            var9 = var7 ^ 21351314879869L;
            boolean var11 = false;
            GfxAlphaDepth var10000 = var0;
            var20 = var1;
            float var10002 = var2 + var3 * 0.45F;
            float var10003 = var3 * 0.75F;
            float var10004 = var3;
            if (var7 >= 1L) {
               var10004 = var3 * 0.9F;
               short var10005 = 8854;
               long var10006 = 5413109895488276843L ^ var7;
               var0.softCircle(var1, var10002, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.35F));
               if (!(var6 > 0.01F)) {
                  var18 = var5;
                  var20 = 0.01F;
                  if (var7 < 1L) {
                     break label43;
                  }

                  if (!(var5 > 0.01F)) {
                     break label42;
                  }
               }

               var10000 = var0;
               var20 = var1;
               var10002 = var2;
               var10003 = var3;
               var10004 = 0.8F;
            }

            var10003 *= var10004;
            var10004 = var3 * 1.5F;
            short var28 = 8854;
            long var31 = 5413109895488276843L ^ var7;
            var10000.glowCircle(var20, var10002, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(0xFF000000 | var4.R, 0.42F * Math.max(var6, var5 * 0.5F)));
         }

         var18 = 3.0F;
         var20 = var3 * 0.28F;
      }

      float var12 = Math.max(var18, var20);
      float var13 = var3 - var12 / 2.0F;
      int var14 = 0;

      label31:
      while (true) {
         short var21 = 13590;
         long var22 = 133761753590701802L ^ var7;
         if (var14 < 12) {
            var18 = (float)var14 / 12.0F;
         } else {
            var18 = var3;
            if (var7 >= 0L) {
               var18 = var3 - var12 - 1.5F;
               break;
            }
         }

         do {
            if (var7 < 1L) {
               break label31;
            }

            int var15 = MixinHelper_R.hsvToRgb(var18, 0.6F, 1.0F);
            int var16 = MixinHelper_R.hsvToRgb((float)(var14 + 1) / 12.0F, 0.6F, 1.0F);
            short var32 = 14855;
            long var10007 = 8721730919481840121L ^ var7;
            short var10008 = 22860;
            long var10009 = 2586401001278927541L ^ var7;
            var0.arc(var1, var2, var13, var12, (float)(-90 + var14 * 30) - 0.6F, 31.2F, var15, var16, false);
            var14++;
            if (true) {
               continue label31;
            }

            var18 = var3;
         } while (var7 < 0L);

         var18 = var3 - var12 - 1.5F;
         break;
      }

      float var17 = var18;
      int var26 = 8854;
      long var29 = 5413109895488276843L ^ var7;
      var26 = dev.purxiy.gfx.GfxHelper_L.shade(0xFF000000 | var4.R, 0.14F);
      short var30 = 8854;
      long var33 = 5413109895488276843L ^ var7;
      var0.circleRadial(var1, var2, var17, var26, dev.purxiy.gfx.GfxHelper_L.shade(0xFF000000 | var4.c, -0.2F));
      b(var0, var1, var2, var3, var6, var9);
   }

   private static void b(GfxAlphaDepth var0, float var1, float var2, float var3, float var4, long var5) {
      if (var4 > 0.01F) {
         var0.ring(var1, var2, var3 + 2.5F + 1.5F * var4, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F * var4));
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.s && var3 == 0) {
         float var6 = this.g + 180.0F;
         if (!(var2 < var6) && !(var2 >= var6 + 56.0F) && !(var1 < this.j) && !(var1 >= this.j + this.N) && !(this.a <= 0.0F)) {
            int var7 = Math.clamp((long)((int)((var1 - this.j) / this.a)), 0, K.length - 1);
            if (this.H.H.index() != var7) {
               this.H.H.select(var7);
               FabricListener_W.play("SELECT");
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void Z(HazeCustom var1, int var2, char var3, float var4, short var5) {
      long var6 = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      int[] var9 = new int[]{var1.R, var1.c, var1.r, dev.purxiy.features.haze.HazeCustom.mix(var1.E, var1.N, 0.6F)};
      byte var8 = 0;
      float var10 = this.Y ? 1.0F - (float)Math.exp((double)(-var4) * 9.0) : 1.0F;
      this.Y = true;
      int var11 = 0;

      float[] var13;
      int var10001;
      float var10002;
      label46:
      while (true) {
         if (var11 < 4) {
            byte var10000 = var8;
            if (var3 > 0) {
               if (var8 != 0) {
                  return;
               }

               var10000 = 0;
            }

            int var12 = var10000;

            while (var12 < 3) {
               var13 = this.F;
               var10001 = var11 * 3 + var12;
               var10002 = this.F[var11 * 3 + var12] + (dev.purxiy.features.haze.HazeCustom.channel(var9[var11], var12) - this.F[var11 * 3 + var12]) * var10;
               if (var8 != 0) {
                  break label46;
               }

               var13[var10001] = var10002;
               var12++;
               if (var8 != 0) {
                  break;
               }
            }

            var11++;
            if (var2 <= 0) {
               return;
            }

            if (var8 == 0) {
               continue;
            }
         }

         if (var2 < 0) {
            return;
         }

         var13 = this.F;
         var10001 = a(13590, 133745910463075461L ^ var6);
         var10002 = var13[var10001] + (var1.L - this.F[a(13590, 133745910463075461L ^ var6)]) * var10;
         break;
      }

      var13[var10001] = var10002;
   }

   private void K(GfxAlphaDepth var1, float var2, float var3, long var4, float var6, float var7) {
      int var0 = 0;
      long var10001 = var4 ^ 80562382168861L;
      int var8 = (int)((var4 ^ 80562382168861L) >>> 56);
      int var9 = (int)((var4 ^ 80562382168861L) << 8 >>> 32);
      int var10 = (int)(var10001 << 40 >>> 40);
      long var11 = var4 ^ 126364472219777L;
      int var13 = (int)((var4 ^ 44413232880269L) >>> 56);
      long var14 = (var4 ^ 44413232880269L) << 8 >>> 8;
      boolean var16 = false;

      try {
         GpuDevice var17 = RenderSystem.getDevice();
         if (!var17.precompilePipeline(f).isValid()) {
            return;
         }

         float var18 = (float)Math.hypot((double)var1.transform().m00(), (double)var1.transform().m01());
         float var19 = Math.max(0.5F, var1.pixelScale() * var18);
         int var20 = Math.max(1, Math.round(var6 * var19));
         int var21 = Math.max(1, Math.round(var7 * var19));
         if (b == null) {
            int var35 = 1747032030 - (char)-8101;
            int var38 = 1747032030 - (char)-1843;
            b = new class_6367("Purxiy haze preview", var20, var21, false);
         } else {
            label70: {
               class_6367 var10000 = b;
               if (true) {
                  if (b.field_1482 == var20 && b.field_1481 == var21) {
                     break label70;
                  }

                  var10000 = b;
               }

               var10000.method_1234(var20, var21);
            }
         }

         if (z == null) {
            Supplier var32 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               long var3x = (long)var0 << 56 | (long)var9 << 32 >>> 8 | (long)var10 << 40 >>> 40;
               return a(202109940 - (char)-24746, 202109940 - 30696, (int)var3x);
            });
            short var36 = 14474;
            long var39 = 4246510020251554598L ^ var4;
            z = var17.createBuffer(var32, 136, n);
            short var29 = 23173;
            var10001 = 7448752562084507941L ^ var4;
            G = MemoryUtil.memAlloc(80);
         }

         CommandEncoder var22 = var17.createCommandEncoder();
         var22.writeToBuffer(z.slice(), this.Q((byte)var13, var20, var14, var21));
         RenderPass var23 = var22.createRenderPass(() -> {
            int var10000x = -312864090 - -7259;
            int var10001x = -312864090 - -9203;
            int var10002x = (int)var11;
            return "Purxiy haze preview";
         }, b.method_71639(), OptionalInt.empty());
         if (true) {
            try {
               var23.setPipeline(f);
               RenderSystem.bindDefaultUniforms(var23);
               int var34 = 1747032030 - (char)-8099;
               int var37 = -1747032030 - -((char)-19367);
               int var40 = (int)var4;
               var23.setUniform("PurxiyHazePreview", z);
               int var30 = 1747032030 - (char)-8102;
               var23.draw(0, 3);
               dev.purxiy.features.haze.HazeMirrorCapture.metric(a(var30, 1747032030 - (char)-18926, (int)var4));
            } catch (Throwable var27) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var26) {
                     var27.addSuppressed(var26);
                  }
               }

               throw var27;
            }

            if (var23 != null) {
               var23.close();
            }

            var1.image(
               b.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, var2, var3, var6, var7, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -1
            );
         }
      } catch (RuntimeException var28) {
         if (!var28.toString().equals(S)) {
            int var31 = 1747032030 - (char)-8109;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy haze preview could not render", var28);
         }

         S = var28.toString();
      }
   }

   private ByteBuffer Q(byte var1, int var2, long var3, int var5) {
      long var6 = (long)var1 << 56 | var3 << 8 >>> 8;
      HazeModule var8 = this.H;
      float[] var9 = this.F;
      float var10 = dev.purxiy.features.haze.HazeMirrorCapture.c[0] * (float)Math.pow((double)var8.U.floatValue(), 1.2);
      float var11 = var8.k.floatValue() * dev.purxiy.features.haze.HazeMirrorCapture.c[5];
      return Std140Builder.intoBuffer(G.clear())
         .putVec4((float)var2, (float)var5, this.m % 3600.0F, this.I % 3600.0F)
         .putVec4(var9[0], var9[1], var9[2], var10)
         .putVec4(var9[3], var9[4], var9[5], var8.Q.floatValue())
         .putVec4(
            var9[a(23252, 6511153165367766001L ^ var6)],
            var9[a(32257, 3307367196199276349L ^ var6)],
            var9[a(2201, 5306271674800781757L ^ var6)],
            var9[a(19103, 7520022814149573559L ^ var6)]
         )
         .putVec4(
            var9[a(18071, 951603631448422334L ^ var6)] * var11,
            var9[a(8120, 4877684592974605974L ^ var6)] * var11,
            var9[a(23772, 9151690882613374455L ^ var6)] * var11,
            var8.s.floatValue()
         )
         .get();
   }
   static {
      long var13 = 104334763211367L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "ãçoúëÀë;lT\u0084<ùÙ\u001b\u0086ÎÖ\u0014L\u0089Û\t=\u0006¯5Äí\u009bþ`b-\f°®ù@¨wFY\u009e\u000boöÈ\u0086\u008b«ò~hç\u0013nÞé;º×!\u007f\u0099üXX\fO![\u0088õð\u0013;\u009bC\u0093ïÂ\u008bÝÌ¨òÒY\u001e\u008bqÝ°Z\u0011âOx\t\u0088\u0091\u000f¾\"ób\u0017Íº¢rk\u0006Dpñåj»\u0015t¢\u008c6QØ·\u0081\u0082\u009d¸~\u0081·2ÈQ\u0010Xa*\u0005òºÛ_\u008a\u000f!\u0095lû®&ú×£Ø|ªÜÓÐ\u0011!;UÃkgÔHJo³ùÓgaÉ\u0013$\u0007gÄ\f\u001f1\u0095£\u000fg\u008a+V!j\u0096áLÝÞS+è\u0087áã\u0004%ìþ\u0019Ý£¨ 4";
      int var10 = "ãçoúëÀë;lT\u0084<ùÙ\u001b\u0086ÎÖ\u0014L\u0089Û\t=\u0006¯5Äí\u009bþ`b-\f°®ù@¨wFY\u009e\u000boöÈ\u0086\u008b«ò~hç\u0013nÞé;º×!\u007f\u0099üXX\fO![\u0088õð\u0013;\u009bC\u0093ïÂ\u008bÝÌ¨òÒY\u001e\u008bqÝ°Z\u0011âOx\t\u0088\u0091\u000f¾\"ób\u0017Íº¢rk\u0006Dpñåj»\u0015t¢\u008c6QØ·\u0081\u0082\u009d¸~\u0081·2ÈQ\u0010Xa*\u0005òºÛ_\u008a\u000f!\u0095lû®&ú×£Ø|ªÜÓÐ\u0011!;UÃkgÔHJo³ùÓgaÉ\u0013$\u0007gÄ\f\u001f1\u0095£\u000fg\u008a+V!j\u0096áLÝÞS+è\u0087áã\u0004%ìþ\u0019Ý£¨ 4"
         .length();
      char var7 = '7';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var46;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var12 = 0;
               var46 = var27;
               int _vf_len_1 = var10003;
               char[] var61;
               int var10004;
               if (var10003 <= 1) {
                  var61 = var27;
                  var10004 = var12;
               } else {
                  var46 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var61 = var27;
                  var10004 = var12;
               }

               while (true) {
                  var61[var10004] = (char)(var61[var10004] ^ switch (var12 % 7) {
                     case 0 -> 88;
                     case 1 -> 114;
                     case 2 -> 7;
                     case 3 -> 13;
                     case 4 -> 50;
                     case 5 -> 31;
                     default -> 84;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var61 = var46;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var61 = var46;
                     var10004 = var12;
                  }
               }
            }

            String var68 = new String(var46).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var68;
                  if ((var17 += var7) >= var10) {
                     c = var11;
                     d = new String[12];
                     long[] var4 = new long[17];
                     int var1 = 0;
                     String var2 = "CðH§²m\u0084U\u000b.V\u009fN\u008c¹ù\u008d·\u0083n¬\u0002ü\u009dÂ·¤aR<\u001døAÄ+¸â\u0090©º¥FñCýÓ%¶ú\\ÊØÙIð®ÁÝ[_Fþ¿ý\u0091A2<\u008c\u0090ë´\u009e\u008duæ\u0095@¹ö)\b¦ú4zl\u000b\u001c\u008dÞ\u0091ùWºt(ï\bÁ\u001b\u0018&\u0080eÂ«®pd[\"ç\u0082m*\tèÖ9";
                     int var3 = "CðH§²m\u0084U\u000b.V\u009fN\u008c¹ù\u008d·\u0083n¬\u0002ü\u009dÂ·¤aR<\u001døAÄ+¸â\u0090©º¥FñCýÓ%¶ú\\ÊØÙIð®ÁÝ[_Fþ¿ý\u0091A2<\u008c\u0090ë´\u009e\u008duæ\u0095@¹ö)\b¦ú4zl\u000b\u001c\u008dÞ\u0091ùWºt(ï\bÁ\u001b\u0018&\u0080eÂ«®pd[\"ç\u0082m*\tèÖ9"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var34 = var1++;
                        long var52 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var69 = -1;

                        while (true) {
                           long var76 = var52 ^ var13;
                           switch (var69) {
                              case 0:
                                 var19[var34] = var76;
                                 if (var0 >= var3) {
                                    i = var4;
                                    k = new Integer[17];
                                    short var20 = 5077;
                                    q = 80;
                                    short var21 = 26767;
                                    P = -4222985;
                                    long var54 = 104334763211319L ^ var13;
                                    int var39 = -1;
                                    n = var54;
                                    K = dev.purxiy.features.haze.HazeCustom.names();
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var39 = 1417653120 + 21387;
                                    int var55 = -1417653120 + -13095;
                                    int var71 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/haze_preview"));
                                    var39 = 1417653120 + 21380;
                                    int var56 = -1417653120 + -19467;
                                    int var72 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze"));
                                    var39 = 1417653120 + 21382;
                                    int var57 = 1417653120 - 7473;
                                    int var73 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/haze_preview"));
                                    var39 = 1417653120 + 21381;
                                    int var58 = -1417653120 - -1029;
                                    int var74 = (int)var13;
                                    f = var25.withUniform("PurxiyHazePreview", class_10789.field_60031)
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
                                 var19[var34] = var76;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "]Þ\"\u0092û\u001dA´Y\u0082å\u0002é\u009b\u009d;";
                                 var3 = "]Þ\"\u0092û\u001dA´Y\u0082å\u0002é\u009b\u009d;".length();
                                 var0 = 0;
                           }

                           int var36 = var0;
                           var0 += 8;
                           var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var34 = var1++;
                           var52 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var69 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var68;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "äbíè|\u00026ä\u0016\u0011ÚÕ\u007fZhû\u0013ó¡Z\u0012\"Ã\u001cc¦S";
                  var10 = "äbíè|\u00026ä\u0016\u0011ÚÕ\u007fZhû\u0013ó¡Z\u0012\"Ã\u001cc¦S".length();
                  var7 = '\t';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 17769) & 65535;
      if (d[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 243;
            case 1 -> 210;
            case 2 -> 39;
            case 3 -> 227;
            case 4 -> 246;
            case 5 -> 128;
            case 6 -> 172;
            case 7 -> 250;
            case 8 -> 129;
            case 9 -> 185;
            case 10 -> 191;
            case 11 -> 178;
            case 12 -> 38;
            case 13 -> 145;
            case 14 -> 163;
            case 15 -> 84;
            case 16 -> 41;
            case 17 -> 136;
            case 18 -> 162;
            case 19 -> 26;
            case 20 -> 115;
            case 21 -> 82;
            case 22 -> 87;
            case 23 -> 119;
            case 24 -> 68;
            case 25 -> 94;
            case 26 -> 153;
            case 27 -> 177;
            case 28 -> 151;
            case 29 -> 158;
            case 30 -> 76;
            case 31 -> 113;
            case 32 -> 254;
            case 33 -> 174;
            case 34 -> 244;
            case 35 -> 200;
            case 36 -> 50;
            case 37 -> 156;
            case 38 -> 5;
            case 39 -> 124;
            case 40 -> 98;
            case 41 -> 183;
            case 42 -> 240;
            case 43 -> 235;
            case 44 -> 226;
            case 45 -> 121;
            case 46 -> 197;
            case 47 -> 130;
            case 48 -> 52;
            case 49 -> 215;
            case 50 -> 70;
            case 51 -> 101;
            case 52 -> 83;
            case 53 -> 46;
            case 54 -> 148;
            case 55 -> 229;
            case 56 -> 222;
            case 57 -> 36;
            case 58 -> 230;
            case 59 -> 43;
            case 60 -> 242;
            case 61 -> 231;
            case 62 -> 54;
            case 63 -> 131;
            case 64 -> 224;
            case 65 -> 4;
            case 66 -> 48;
            case 67 -> 159;
            case 68 -> 2;
            case 69 -> 106;
            case 70 -> 107;
            case 71 -> 35;
            case 72 -> 228;
            case 73 -> 105;
            case 74 -> 225;
            case 75 -> 237;
            case 76 -> 214;
            case 77 -> 28;
            case 78 -> 91;
            case 79 -> 114;
            case 80 -> 203;
            case 81 -> 173;
            case 82 -> 63;
            case 83 -> 133;
            case 84 -> 161;
            case 85 -> 93;
            case 86 -> 209;
            case 87 -> 211;
            case 88 -> 126;
            case 89 -> 199;
            case 90 -> 139;
            case 91 -> 65;
            case 92 -> 165;
            case 93 -> 218;
            case 94 -> 213;
            case 95 -> 58;
            case 96 -> 252;
            case 97 -> 132;
            case 98 -> 206;
            case 99 -> 192;
            case 100 -> 88;
            case 101 -> 125;
            case 102 -> 255;
            case 103 -> 100;
            case 104 -> 144;
            case 105 -> 141;
            case 106 -> 111;
            case 107 -> 169;
            case 108 -> 241;
            case 109 -> 21;
            case 110 -> 116;
            case 111 -> 77;
            case 112 -> 245;
            case 113 -> 160;
            case 114 -> 142;
            case 115 -> 17;
            case 116 -> 72;
            case 117 -> 122;
            case 118 -> 168;
            case 119 -> 187;
            case 120 -> 137;
            case 121 -> 14;
            case 122 -> 24;
            case 123 -> 220;
            case 124 -> 60;
            case 125 -> 33;
            case 126 -> 251;
            case 127 -> 123;
            case 128 -> 57;
            case 129 -> 143;
            case 130 -> 16;
            case 131 -> 127;
            case 132 -> 238;
            case 133 -> 247;
            case 134 -> 155;
            case 135 -> 118;
            case 136 -> 3;
            case 137 -> 71;
            case 138 -> 198;
            case 139 -> 233;
            case 140 -> 12;
            case 141 -> 37;
            case 142 -> 78;
            case 143 -> 102;
            case 144 -> 31;
            case 145 -> 186;
            case 146 -> 120;
            case 147 -> 236;
            case 148 -> 7;
            case 149 -> 207;
            case 150 -> 11;
            case 151 -> 67;
            case 152 -> 34;
            case 153 -> 171;
            case 154 -> 189;
            case 155 -> 184;
            case 156 -> 212;
            case 157 -> 217;
            case 158 -> 195;
            case 159 -> 80;
            case 160 -> 23;
            case 161 -> 223;
            case 162 -> 109;
            case 163 -> 30;
            case 164 -> 181;
            case 165 -> 86;
            case 166 -> 66;
            case 167 -> 221;
            case 168 -> 108;
            case 169 -> 97;
            case 170 -> 89;
            case 171 -> 134;
            case 172 -> 42;
            case 173 -> 61;
            case 174 -> 69;
            case 175 -> 219;
            case 176 -> 62;
            case 177 -> 205;
            case 178 -> 190;
            case 179 -> 0;
            case 180 -> 196;
            case 181 -> 104;
            case 182 -> 1;
            case 183 -> 90;
            case 184 -> 188;
            case 185 -> 149;
            case 186 -> 166;
            case 187 -> 167;
            case 188 -> 51;
            case 189 -> 44;
            case 190 -> 99;
            case 191 -> 92;
            case 192 -> 216;
            case 193 -> 152;
            case 194 -> 182;
            case 195 -> 201;
            case 196 -> 8;
            case 197 -> 176;
            case 198 -> 193;
            case 199 -> 75;
            case 200 -> 96;
            case 201 -> 47;
            case 202 -> 18;
            case 203 -> 25;
            case 204 -> 194;
            case 205 -> 29;
            case 206 -> 253;
            case 207 -> 40;
            case 208 -> 74;
            case 209 -> 202;
            case 210 -> 73;
            case 211 -> 53;
            case 212 -> 150;
            case 213 -> 175;
            case 214 -> 20;
            case 215 -> 117;
            case 216 -> 49;
            case 217 -> 9;
            case 218 -> 85;
            case 219 -> 147;
            case 220 -> 170;
            case 221 -> 13;
            case 222 -> 112;
            case 223 -> 180;
            case 224 -> 138;
            case 225 -> 248;
            case 226 -> 59;
            case 227 -> 140;
            case 228 -> 45;
            case 229 -> 164;
            case 230 -> 81;
            case 231 -> 208;
            case 232 -> 249;
            case 233 -> 19;
            case 234 -> 232;
            case 235 -> 10;
            case 236 -> 103;
            case 237 -> 55;
            case 238 -> 27;
            case 239 -> 95;
            case 240 -> 239;
            case 241 -> 56;
            case 242 -> 15;
            case 243 -> 110;
            case 244 -> 154;
            case 245 -> 204;
            case 246 -> 179;
            case 247 -> 234;
            case 248 -> 32;
            case 249 -> 64;
            case 250 -> 22;
            case 251 -> 157;
            case 252 -> 146;
            case 253 -> 79;
            case 254 -> 6;
            default -> 135;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22858;
      if (k[var3] == null) {
         k[var3] = (int)(i[var3] ^ var1);
      }

      return k[var3];
   }
}
