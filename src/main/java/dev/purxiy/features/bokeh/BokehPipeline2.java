package dev.purxiy.features.bokeh;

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
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class BokehPipeline2 {
   public static final float E = 216.0F;
   private static final float i = 44.0F;
   private static final float S = 146.0F;
   private static final float G = 120.0F;
   private static final float u = 8.0F;
   private static final int f;
   private static final BokehMode[] x;
   private static final int X;
   private static final int b;
   private static final RenderPipeline I;
   private static final class_6367[] Y;
   private static final GpuBuffer[] F;
   @Nullable
   private static ByteBuffer s;
   @Nullable
   private static String j;
   private static final float[][] L;
   private final BokehModule Q;
   private final AssetHelper_O[] m;
   private float l;
   private float o;
   private float v;
   private float q;
   private boolean M;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long g;

   public BokehPipeline2(BokehModule var1) {
      this.m = new AssetHelper_O[x.length];
      this.Q = var1;

      for (int var2 = 0; var2 < x.length; var2++) {
         this.m[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 16804074380797L;
      long var8 = var6 ^ 116695873786831L;
      this.l = var2;
      this.o = var3;
      this.v = var4;
      this.M = var5 && !var1.masked();
      this.q = this.q + Math.min(var1.dt, 0.1F);
      GfxAlphaDepth var17 = var1.canvas;
      var17.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Choose a bokeh", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var17.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "City lights far out of focus, as your lens draws them", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      float var18 = this.p();
      int var19 = this.Q.t.index();

      for (int var20 = 0; var20 < x.length; var20++) {
         float var21 = var2 + (float)var20 * (var18 + 8.0F);
         float var22 = var3 + 44.0F;
         boolean var23 = this.M && var1.hover(this.m[var20], var21, var22, var18, 146.0F, UiCanvas.e.HAND);
         float var24 = this.m[var20].target(var23 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         boolean var25 = var20 == var19;
         var17.roundRect(
            var21,
            var22,
            var18,
            146.0F,
            10.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var25 ? 0.1F : 0.025F) + var24 * 0.04F)
         );
         float var26 = var21 + 3.0F;
         float var27 = var22 + 3.0F;
         float var28 = var18 - 6.0F;
         float var29 = 117.0F;
         var17.pushClip(var26, var27, var28, var29, 8.0F);
         float var10 = Math.max(var25 ? 1.0F : 0.0F, var24 * 0.6F);
         this.c(var8, var17, var26, var27, var28, var29, var20, var10);
         var17.popClip();
         var17.roundRectOutline(
            var21,
            var22,
            var18,
            146.0F,
            10.0F,
            var25 ? 1.3F : 1.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var25 ? 0.7F : 0.12F + var24 * 0.2F)
         );
         if (var25) {
            var17.circle(var21 + var18 - 13.0F, var22 + 13.0F, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-552595943));
            var17.icon("check", var21 + var18 - 13.0F, var22 + 13.0F, 9.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
         }

         var17.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            x[var20].V,
            var21 + var18 / 2.0F,
            var22 + 120.0F + 13.0F,
            11.5F,
            var25 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985) : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var24),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      var17.circle(var2 + 3.0F, var3 + 216.0F - 12.0F, 2.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
      var17.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         x[Math.clamp((long)var19, 0, x.length - 1)].r,
         var2 + 14.0F,
         var3 + 216.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private float p() {
      return (this.v - 8.0F * (float)(x.length - 1)) / (float)x.length;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.M && var3 == 0) {
         float var6 = this.p();

         for (int var7 = 0; var7 < x.length; var7++) {
            float var8 = this.l + (float)var7 * (var6 + 8.0F);
            float var9 = this.o + 44.0F;
            if (var1 >= var8 && var1 < var8 + var6 && var2 >= var9 && var2 < var9 + 146.0F) {
               if (this.Q.t.index() != var7) {
                  this.Q.t.select(var7);
                  dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void c(long var1, GfxAlphaDepth var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      long var10 = var1 ^ 63957842380240L;
      long var10001 = var1 ^ 45530850439569L;
      int var12 = (int)((var1 ^ 45530850439569L) >>> 48);
      int var13 = (int)((var1 ^ 45530850439569L) << 16 >>> 48);
      int var14 = (int)(var10001 << 32 >>> 32);
      long var15 = var1 ^ 106869411775250L;
      boolean var17 = false;

      try {
         GpuDevice var18 = RenderSystem.getDevice();
         if (!var18.precompilePipeline(I).isValid()) {
            return;
         }

         int var21;
         int var22;
         class_6367 var23;
         label77: {
            float var19 = (float)Math.hypot((double)var3.transform().m00(), (double)var3.transform().m01());
            float var20 = Math.max(0.5F, var3.pixelScale() * var19);
            var21 = Math.max(1, Math.round(var6 * var20));
            var22 = Math.max(1, Math.round(var7 * var20));
            var23 = Y[var8];
            if (var23 == null) {
               int var44 = -520610040 - -((char)-19734);
               var23 = new class_6367("Purxiy bokeh preview " + x[var8].V, var21, var22, false);
               Y[var8] = var23;
               if (true) {
                  break label77;
               }
            }

            class_6367 var10000 = var23;
            if (true) {
               if (var23.field_1482 == var21 && var23.field_1481 == var22) {
                  break label77;
               }

               var10000 = var23;
            }

            var10000.method_1234(var21, var22);
         }

         GpuBuffer var24 = F[var8];
         if (var24 == null) {
            Supplier var36 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = -1199552640 - -((char)-13145);
               int var10001x = -1199552640 - -((char)-16480);
               int var10002x = (int)var10;
               return "Purxiy bokeh preview";
            });
            short var40 = 14411;
            long var45 = 7700315289076096239L ^ var1;
            var24 = var18.createBuffer(var36, 136, g);
            F[var8] = var24;
         }

         if (s == null) {
            short var33 = 15573;
            var10001 = 2950865763555072125L ^ var1;
            s = MemoryUtil.memAlloc(544);
         }

         CommandEncoder var25 = var18.createCommandEncoder();
         var25.writeToBuffer(var24.slice(), this.f(var21, (char)var12, var22, (char)var13, var8, var14, var9));
         GpuBuffer var26 = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
         RenderPass var27 = var25.createRenderPass(() -> {
            int var10000x = -1716885930 - -((char)-4969);
            int var10001x = 1716885930 - (char)-9643;
            int var10002x = (int)var15;
            return "Purxiy bokeh preview";
         }, var23.method_71639(), OptionalInt.empty());

         try {
            var27.setPipeline(I);
            RenderSystem.bindDefaultUniforms(var27);
            int var41 = -520610040 - -((char)-19736);
            int var46 = 520610040 - (char)-20116;
            int var48 = (int)var1;
            var27.setUniform("PurxiyBokehPreview", var24);
            if (var1 < 0L) {
               return;
            }

            int var38 = -520610040 - -((char)-19723);
            var41 = -520610040 - -29639;
            var46 = (int)var1;
            var27.setUniform("PurxiyTheme", var26);
            int var34 = -520610040 - -((char)-19733);
            var27.draw(0, 3);
            int var39 = -520610040 - -((char)-22531);
            var41 = (int)var1;
            BokehMirrorCapture.metric("drawn");
         } catch (Throwable var31) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var30) {
                  var31.addSuppressed(var30);
               }
            }

            throw var31;
         }

         if (var27 != null) {
            var27.close();
         }

         var3.image(
            var23.method_71639(),
            RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
            true,
            var4,
            var5,
            var6,
            var7,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            0.0F,
            -1
         );
      } catch (RuntimeException var32) {
         if (!var32.toString().equals(j)) {
            int var35 = -520610040 - -((char)-19724);
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy bokeh preview could not render", var32);
         }

         j = var32.toString();
      }
   }
   private ByteBuffer f(int var1, char var2, int var3, char var4, int var5, int var6, float var7) {
      byte var21 = 0;
      long var8 = (long)var2 << 48 | (long)var4 << 48 >>> 16 | (long)var6 << 32 >>> 32;
      float var11 = 0.9F + 0.12F * (float)Math.sin((double)(this.q * 0.7F + (float)var5 * 0.4F));
      byte var10 = 0;
      Std140Builder var10000 = Std140Builder.intoBuffer(s.clear());
      float var10001 = (float)var1;
      float var10002 = (float)var3;
      float var10003 = (float)var5;
      if (var10 == 0) {
         var10000 = var10000.putVec4(var10001, var10002, var10003, var7);
         var10001 = this.Q.b.floatValue();
         var10002 = this.Q.h.floatValue();
         var10003 = this.Q.Q.get() ? 1.0F : 0.0F;
      }

      Std140Builder var12 = var10000.putVec4(var10001, var10002, var10003, 12.0F);
      int var13 = 0;

      while (true) {
         label92:
         if (var13 < a(21335, 6449819041262634597L ^ var8)) {
            var21 = var10;
            if (var2 < 0) {
               break;
            }

            if (var10 != 0) {
               var21 = (byte)(var13);
               break;
            }

            label89: {
               if (var13 < a(585, 2427079618002868089L ^ var8)) {
                  float[] var14 = L[var13];
                  double var15 = (double)this.q * (0.05 + 0.013 * (double)var13) + (double)var13 * 1.7 + (double)var5 * 0.9;
                  float var17 = var14[0] + 0.035F * (float)Math.sin(var15 * 2.1);
                  if (var4 < 0) {
                     if (var10 == 0) {
                        continue;
                     }
                     break label92;
                  }

                  float var18 = var14[1] + 0.03F * (float)Math.cos(var15 * 1.6);
                  float var19 = 0.88F + 0.12F * (float)Math.sin((double)this.q * (0.9 + 0.17 * (double)var13) + (double)var13);
                  var12.putVec4(var17, var18, var14[2] * (float)var3 * var11, var14[3] * var19);
                  if (var10 == 0) {
                     break label89;
                  }
               }

               var12.putVec4(0.0F, 0.0F, 1.0F, 0.0F);
            }

            var13++;
            if (var10 == 0) {
               continue;
            }
         }

         if (var4 > 0) {
            var13 = 0;
         }

         var21 = (byte)(var13);
         break;
      }

      while (true) {
         if (var2 >= 0) {
            if (var21 < a(15378, 4678848921856239905L ^ var8)) {
               var21 = (byte)(var13);
            } else {
               if (var6 >= 0) {
                  return var12.get();
               }

               var21 = (byte)(var13);
            }
         }

         while (true) {
            if (var21 < a(15022, 7818159688305864598L ^ var8)) {
               float[] var20 = L[var13];
               if (var4 >= 0) {
                  var12.putVec4(var20[4], var20[5], var20[a(9770, 1180595424779727643L ^ var8)], 1.0F);
                  if (var10 != 0) {
                     var12.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                     var13++;
                     if (var10 == 0) {
                        break;
                     }
                  } else {
                     var13++;
                     if (var10 == 0) {
                        break;
                     }
                  }
               } else if (var10 == 0) {
                  break;
               }
            } else {
               var12.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               var13++;
               if (var10 == 0) {
                  break;
               }
            }

            if (var6 >= 0) {
               return var12.get();
            }

            var21 = (byte)(var13);
         }

         var21 = (byte)(var13);
      }
   }
   static {
      long var13 = 103751648686541L;
      String[] var11 = new String[16];
      int var9 = 0;
      String var8 = ")\u0012r\u0003|\u0002 ~\u0011\u008b\u0014\u001c\u000b\u0081dDKæ&e«í:\u009dX\u009eâ³Z\u008a±5K\u008b\u001cêx®H(×ÐJáûsÜñâÉ\u008b\u000bîX\u008dí\\UµÜ:T¥{øÂ^\u0000ÉÑÏZ¿û\u000fô\u009d±ÙÁ\u0088*¯ð[\u0012OÌ¾Øåy\u0013\u0011wfÞøÔ\u000e«\u0093\u0082ç\u0015^{ÉjM\u008aÇ\u001eA¬iÚ\rD\u008cañ*Â¿»\u0005÷÷]\u0013©\u0012wõì»é°1TµG~P\u0011?\u0013µ\u0095#\u0012½zµJÂ\u008eT\u0093\u0019¿ëO£ÜEÉ_¬\u000b&\u0092ÆW¬-\u008fà¸>\u001d\u0014Z´I\u0093]µÅù\u0001PaE\f·¬\u001fõåBF%Ì\u0080\u009b\u0015\u0007e\u008eãh\u0013L-©º\u0018¾cÑ\u0090Àñ\u0099\u0087c¸ò\u001fÒÓ\u007fòÁ>£`Éd\u000bjªOP\u009dÍ©ü|½\u0085\u0005×0º¦Ô\u000eY©E\u0099x\u001d8pñ\u000bÓ\u0005TÄ";
      int var10 = ")\u0012r\u0003|\u0002 ~\u0011\u008b\u0014\u001c\u000b\u0081dDKæ&e«í:\u009dX\u009eâ³Z\u008a±5K\u008b\u001cêx®H(×ÐJáûsÜñâÉ\u008b\u000bîX\u008dí\\UµÜ:T¥{øÂ^\u0000ÉÑÏZ¿û\u000fô\u009d±ÙÁ\u0088*¯ð[\u0012OÌ¾Øåy\u0013\u0011wfÞøÔ\u000e«\u0093\u0082ç\u0015^{ÉjM\u008aÇ\u001eA¬iÚ\rD\u008cañ*Â¿»\u0005÷÷]\u0013©\u0012wõì»é°1TµG~P\u0011?\u0013µ\u0095#\u0012½zµJÂ\u008eT\u0093\u0019¿ëO£ÜEÉ_¬\u000b&\u0092ÆW¬-\u008fà¸>\u001d\u0014Z´I\u0093]µÅù\u0001PaE\f·¬\u001fõåBF%Ì\u0080\u009b\u0015\u0007e\u008eãh\u0013L-©º\u0018¾cÑ\u0090Àñ\u0099\u0087c¸ò\u001fÒÓ\u007fòÁ>£`Éd\u000bjªOP\u009dÍ©ü|½\u0085\u0005×0º¦Ô\u000eY©E\u0099x\u001d8pñ\u000bÓ\u0005TÄ"
         .length();
      char var7 = '\n';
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
               char[] var66;
               int var10004;
               if (var10003 <= 1) {
                  var66 = var29;
                  var10004 = var12;
               } else {
                  var50 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var66 = var29;
                  var10004 = var12;
               }

               while (true) {
                  var66[var10004] = (char)(var66[var10004] ^ switch (var12 % 7) {
                     case 0 -> 83;
                     case 1 -> 23;
                     case 2 -> 64;
                     case 3 -> 68;
                     case 4 -> 41;
                     case 5 -> 65;
                     default -> 47;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var66 = var50;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var66 = var50;
                     var10004 = var12;
                  }
               }
            }

            String var73 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var73;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[16];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "Ô;\u008e¥/\u008a=s¬`¯\u0096\"^\u0099\u001bè,qK\u0082\r§_\u0099[\u0014÷^úÈ\u001bTÆg9g1#\u0098Ó¿æÉ0\u0097Ìþò\u000fh\u0019\b º\u0099\u0000%afª'\u0094ê";
                     int var3 = "Ô;\u008e¥/\u008a=s¬`¯\u0096\"^\u0099\u001bè,qK\u0082\r§_\u0099[\u0014÷^úÈ\u001bTÆg9g1#\u0098Ó¿æÉ0\u0097Ìþò\u000fh\u0019\b º\u0099\u0000%afª'\u0094ê"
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
                        byte var74 = -1;

                        while (true) {
                           long var82 = var56 ^ var13;
                           switch (var74) {
                              case 0:
                                 var19[var36] = var82;
                                 if (var0 >= var3) {
                                    d = var4;
                                    e = new Integer[10];
                                    short var20 = 22440;
                                    X = 12;
                                    short var21 = 3474;
                                    b = 544;
                                    short var22 = 11831;
                                    f = -4222985;
                                    long var58 = 103751648687085L ^ var13;
                                    int var42 = -1;
                                    g = var58;
                                    x = dev.purxiy.features.bokeh.BokehMode.values();
                                    Builder var23 = RenderPipeline.builder(new Snippet[0]);
                                    var42 = -1876267050 + -16847;
                                    int var59 = -1876267050 - -289;
                                    int var76 = (int)var13;
                                    Builder var24 = var23.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/bokeh_preview"));
                                    var42 = -1876267050 + -16845;
                                    int var60 = -1876267050 + -24758;
                                    int var77 = (int)var13;
                                    Builder var25 = var24.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh"));
                                    var42 = -1876267050 + -16844;
                                    int var61 = 1876267050 + 28205;
                                    int var78 = (int)var13;
                                    Builder var26 = var25.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh_preview"));
                                    var42 = -1876267050 + -16840;
                                    int var62 = 1876267050 + 23074;
                                    int var79 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyBokehPreview", class_10789.field_60031);
                                    var42 = -1876267050 + -16853;
                                    int var63 = 1876267050 + 12734;
                                    int var80 = (int)var13;
                                    I = var27.withUniform("PurxiyTheme", class_10789.field_60031)
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    Y = new class_6367[x.length];
                                    F = new GpuBuffer[x.length];
                                    L = new float[][]{
                                       {0.14F, 0.7F, 0.105F, 0.85F, 1.0F, 0.8F, 0.5F},
                                       {0.4F, 0.82F, 0.075F, 0.7F, 0.8F, 0.62F, 1.0F},
                                       {0.76F, 0.68F, 0.12F, 0.75F, 1.0F, 0.66F, 0.86F},
                                       {0.9F, 0.3F, 0.085F, 0.65F, 0.95F, 0.9F, 1.0F},
                                       {0.26F, 0.34F, 0.13F, 0.55F, 0.7F, 0.52F, 1.0F},
                                       {0.56F, 0.48F, 0.07F, 0.9F, 1.0F, 0.84F, 0.58F},
                                       {0.07F, 0.18F, 0.06F, 0.65F, 1.0F, 0.7F, 0.9F},
                                       {0.64F, 0.14F, 0.1F, 0.55F, 0.78F, 0.6F, 1.0F},
                                       {0.88F, 0.9F, 0.055F, 0.8F, 1.0F, 0.86F, 0.62F},
                                       {0.36F, 0.1F, 0.05F, 0.85F, 0.96F, 0.92F, 1.0F},
                                       {0.52F, 0.93F, 0.045F, 0.75F, 1.0F, 0.7F, 0.92F},
                                       {0.04F, 0.5F, 0.05F, 0.8F, 0.84F, 0.7F, 1.0F}
                                    };
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var82;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ç(\t!`]%¢(§JUàG¡ô";
                                 var3 = "ç(\t!`]%¢(§JUàG¡ô".length();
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
                           var74 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     a = var11;
                     c = new String[16];
                     d = new long[10];
                     e = new Integer[10];
                     X = 12;
                     b = 544;
                     f = -4222985;
                     g = 103751648687085L ^ var13;
                     x = dev.purxiy.features.bokeh.BokehMode.values();
                     I = RenderPipeline.builder(new Snippet[0])
                        .withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/bokeh_preview"))
                        .withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh"))
                        .withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/bokeh_preview"))
                        .withUniform("PurxiyBokehPreview", class_10789.field_60031)
                        .withUniform("PurxiyTheme", class_10789.field_60031)
                        .withoutBlend()
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     Y = new class_6367[x.length];
                     F = new GpuBuffer[x.length];
                     L = new float[][]{
                        {0.14F, 0.7F, 0.105F, 0.85F, 1.0F, 0.8F, 0.5F},
                        {0.4F, 0.82F, 0.075F, 0.7F, 0.8F, 0.62F, 1.0F},
                        {0.76F, 0.68F, 0.12F, 0.75F, 1.0F, 0.66F, 0.86F},
                        {0.9F, 0.3F, 0.085F, 0.65F, 0.95F, 0.9F, 1.0F},
                        {0.26F, 0.34F, 0.13F, 0.55F, 0.7F, 0.52F, 1.0F},
                        {0.56F, 0.48F, 0.07F, 0.9F, 1.0F, 0.84F, 0.58F},
                        {0.07F, 0.18F, 0.06F, 0.65F, 1.0F, 0.7F, 0.9F},
                        {0.64F, 0.14F, 0.1F, 0.55F, 0.78F, 0.6F, 1.0F},
                        {0.88F, 0.9F, 0.055F, 0.8F, 1.0F, 0.86F, 0.62F},
                        {0.36F, 0.1F, 0.05F, 0.85F, 0.96F, 0.92F, 1.0F},
                        {0.52F, 0.93F, 0.045F, 0.75F, 1.0F, 0.7F, 0.92F},
                        {0.04F, 0.5F, 0.05F, 0.8F, 0.84F, 0.7F, 1.0F}
                     };
                     break label70;
                  }
                  var11[var9++] = var73;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "¦òðÙ-R \u0010z\u0083L\u0014§æ\u0019;ÏÚ\u00922\u0085\u000e\u0006È3Fho}";
                  var10 = "¦òðÙ-R \u0010z\u0083L\u0014§æ\u0019;ÏÚ\u00922\u0085\u000e\u0006È3Fho}".length();
                  var7 = 22;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8132) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 15;
            case 1 -> 170;
            case 2 -> 146;
            case 3 -> 192;
            case 4 -> 98;
            case 5 -> 232;
            case 6 -> 177;
            case 7 -> 216;
            case 8 -> 57;
            case 9 -> 28;
            case 10 -> 180;
            case 11 -> 5;
            case 12 -> 137;
            case 13 -> 222;
            case 14 -> 173;
            case 15 -> 26;
            case 16 -> 121;
            case 17 -> 114;
            case 18 -> 215;
            case 19 -> 58;
            case 20 -> 85;
            case 21 -> 42;
            case 22 -> 8;
            case 23 -> 120;
            case 24 -> 200;
            case 25 -> 124;
            case 26 -> 179;
            case 27 -> 84;
            case 28 -> 27;
            case 29 -> 252;
            case 30 -> 110;
            case 31 -> 18;
            case 32 -> 134;
            case 33 -> 147;
            case 34 -> 244;
            case 35 -> 133;
            case 36 -> 74;
            case 37 -> 155;
            case 38 -> 154;
            case 39 -> 162;
            case 40 -> 184;
            case 41 -> 105;
            case 42 -> 89;
            case 43 -> 17;
            case 44 -> 240;
            case 45 -> 90;
            case 46 -> 79;
            case 47 -> 77;
            case 48 -> 25;
            case 49 -> 87;
            case 50 -> 249;
            case 51 -> 169;
            case 52 -> 29;
            case 53 -> 102;
            case 54 -> 103;
            case 55 -> 218;
            case 56 -> 209;
            case 57 -> 148;
            case 58 -> 76;
            case 59 -> 239;
            case 60 -> 210;
            case 61 -> 4;
            case 62 -> 233;
            case 63 -> 33;
            case 64 -> 70;
            case 65 -> 12;
            case 66 -> 141;
            case 67 -> 166;
            case 68 -> 219;
            case 69 -> 128;
            case 70 -> 189;
            case 71 -> 88;
            case 72 -> 6;
            case 73 -> 188;
            case 74 -> 69;
            case 75 -> 167;
            case 76 -> 75;
            case 77 -> 101;
            case 78 -> 165;
            case 79 -> 163;
            case 80 -> 204;
            case 81 -> 182;
            case 82 -> 97;
            case 83 -> 168;
            case 84 -> 116;
            case 85 -> 205;
            case 86 -> 174;
            case 87 -> 78;
            case 88 -> 104;
            case 89 -> 152;
            case 90 -> 139;
            case 91 -> 186;
            case 92 -> 91;
            case 93 -> 143;
            case 94 -> 153;
            case 95 -> 66;
            case 96 -> 54;
            case 97 -> 247;
            case 98 -> 164;
            case 99 -> 53;
            case 100 -> 108;
            case 101 -> 126;
            case 102 -> 117;
            case 103 -> 199;
            case 104 -> 11;
            case 105 -> 56;
            case 106 -> 190;
            case 107 -> 130;
            case 108 -> 46;
            case 109 -> 9;
            case 110 -> 71;
            case 111 -> 211;
            case 112 -> 224;
            case 113 -> 19;
            case 114 -> 172;
            case 115 -> 47;
            case 116 -> 31;
            case 117 -> 0;
            case 118 -> 253;
            case 119 -> 63;
            case 120 -> 213;
            case 121 -> 80;
            case 122 -> 212;
            case 123 -> 59;
            case 124 -> 95;
            case 125 -> 149;
            case 126 -> 250;
            case 127 -> 38;
            case 128 -> 51;
            case 129 -> 225;
            case 130 -> 157;
            case 131 -> 226;
            case 132 -> 44;
            case 133 -> 94;
            case 134 -> 34;
            case 135 -> 231;
            case 136 -> 158;
            case 137 -> 214;
            case 138 -> 52;
            case 139 -> 118;
            case 140 -> 187;
            case 141 -> 178;
            case 142 -> 45;
            case 143 -> 109;
            case 144 -> 37;
            case 145 -> 123;
            case 146 -> 255;
            case 147 -> 185;
            case 148 -> 242;
            case 149 -> 217;
            case 150 -> 151;
            case 151 -> 55;
            case 152 -> 159;
            case 153 -> 220;
            case 154 -> 20;
            case 155 -> 72;
            case 156 -> 203;
            case 157 -> 206;
            case 158 -> 43;
            case 159 -> 251;
            case 160 -> 62;
            case 161 -> 16;
            case 162 -> 30;
            case 163 -> 142;
            case 164 -> 119;
            case 165 -> 50;
            case 166 -> 100;
            case 167 -> 10;
            case 168 -> 235;
            case 169 -> 132;
            case 170 -> 193;
            case 171 -> 207;
            case 172 -> 171;
            case 173 -> 122;
            case 174 -> 208;
            case 175 -> 140;
            case 176 -> 39;
            case 177 -> 183;
            case 178 -> 161;
            case 179 -> 3;
            case 180 -> 243;
            case 181 -> 136;
            case 182 -> 131;
            case 183 -> 156;
            case 184 -> 65;
            case 185 -> 198;
            case 186 -> 229;
            case 187 -> 1;
            case 188 -> 228;
            case 189 -> 127;
            case 190 -> 86;
            case 191 -> 236;
            case 192 -> 129;
            case 193 -> 83;
            case 194 -> 191;
            case 195 -> 2;
            case 196 -> 73;
            case 197 -> 254;
            case 198 -> 112;
            case 199 -> 175;
            case 200 -> 49;
            case 201 -> 36;
            case 202 -> 245;
            case 203 -> 145;
            case 204 -> 238;
            case 205 -> 248;
            case 206 -> 7;
            case 207 -> 68;
            case 208 -> 234;
            case 209 -> 202;
            case 210 -> 23;
            case 211 -> 227;
            case 212 -> 138;
            case 213 -> 96;
            case 214 -> 194;
            case 215 -> 32;
            case 216 -> 60;
            case 217 -> 92;
            case 218 -> 14;
            case 219 -> 196;
            case 220 -> 13;
            case 221 -> 111;
            case 222 -> 160;
            case 223 -> 113;
            case 224 -> 223;
            case 225 -> 48;
            case 226 -> 125;
            case 227 -> 81;
            case 228 -> 24;
            case 229 -> 35;
            case 230 -> 64;
            case 231 -> 230;
            case 232 -> 144;
            case 233 -> 237;
            case 234 -> 107;
            case 235 -> 201;
            case 236 -> 61;
            case 237 -> 22;
            case 238 -> 195;
            case 239 -> 82;
            case 240 -> 150;
            case 241 -> 115;
            case 242 -> 93;
            case 243 -> 67;
            case 244 -> 21;
            case 245 -> 181;
            case 246 -> 221;
            case 247 -> 241;
            case 248 -> 40;
            case 249 -> 106;
            case 250 -> 41;
            case 251 -> 135;
            case 252 -> 99;
            case 253 -> 246;
            case 254 -> 197;
            default -> 176;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10898;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
