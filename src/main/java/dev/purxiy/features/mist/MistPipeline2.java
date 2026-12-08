package dev.purxiy.features.mist;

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
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontInterRegular;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class MistPipeline2 {
   public static final float a = 216.0F;
   private static final float c = 44.0F;
   private static final float M = 146.0F;
   private static final float Q = 120.0F;
   private static final float O = 8.0F;
   private static final int A;
   private static final List<MistHelper_R> Z;
   private static final int V;
   private static final String[] X;
   private static final RenderPipeline I;
   private static final class_6367[] n;
   private static final GpuBuffer[] U;
   @Nullable
   private static ByteBuffer F;
   @Nullable
   private static String v;
   private final MistModule k;
   private final dev.purxiy.core.asset.AssetHelper_O[] f;
   private float K;
   private float m;
   private float y;
   private float J;
   private boolean w;
   private static final String[] b;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] g;
   private static final long h;

   public MistPipeline2(MistModule var1) {
      this.f = new dev.purxiy.core.asset.AssetHelper_O[Z.size()];
      this.k = var1;

      for (int var2 = 0; var2 < this.f.length; var2++) {
         this.f[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 85502108283715L;
      long var8 = var6 ^ 135314025602810L;
      this.K = var2;
      this.m = var3;
      this.y = var4;
      this.w = var5 && !var1.masked();
      this.J = this.J + Math.min(var1.dt, 0.1F) * (0.3F + 0.7F * this.k.H.floatValue());
      GfxAlphaDepth var16 = var1.canvas;
      var16.text(FontInterRegular.MEDIUM, "Choose a colour", var2, var3 + 10.0F, 13.5F, ThemePalette.TEXT);
      var16.text(FontInterRegular.REGULAR, "An autumn morning in each one, in your density, height and sun", var2, var3 + 30.0F, 11.5F, ThemePalette.TEXT_2);
      float var17 = this.g();
      int var18 = this.k.P.index();

      for (int var19 = 0; var19 < Z.size(); var19++) {
         float var20 = var2 + (float)var19 * (var17 + 8.0F);
         float var21 = var3 + 44.0F;
         boolean var22 = this.w && var1.hover(this.f[var19], var20, var21, var17, 146.0F, UiCanvas.e.HAND);
         float var23 = this.f[var19].target(var22 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         boolean var24 = var19 == var18;
         var16.roundRect(
            var20, var21, var17, 146.0F, 10.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var24 ? 0.1F : 0.025F) + var23 * 0.04F)
         );
         float var25 = var20 + 3.0F;
         float var26 = var21 + 3.0F;
         float var27 = var17 - 6.0F;
         float var28 = 117.0F;
         var16.pushClip(var25, var26, var27, var28, 8.0F);
         float var10 = Math.max(var24 ? 1.0F : 0.0F, var23 * 0.6F);
         this.a(var16, var8, var25, var26, var27, var28, var19, var10);
         var16.popClip();
         var16.roundRectOutline(
            var20, var21, var17, 146.0F, 10.0F, var24 ? 1.3F : 1.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var24 ? 0.7F : 0.12F + var23 * 0.2F)
         );
         if (var24) {
            var16.circle(var20 + var17 - 13.0F, var21 + 13.0F, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-552595943));
            var16.icon("check", var20 + var17 - 13.0F, var21 + 13.0F, 9.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
         }

         var16.text(
            FontInterRegular.SEMIBOLD,
            Z.get(var19).C,
            var20 + var17 / 2.0F,
            var21 + 120.0F + 13.0F,
            11.5F,
            var24 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985) : GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, var23),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            FontMode.MIDDLE
         );
      }

      var16.circle(var2 + 3.0F, var3 + 216.0F - 12.0F, 2.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
      var16.textEllipsized(
         FontInterRegular.REGULAR,
         X[Math.clamp((long)var18, 0, X.length - 1)],
         var2 + 14.0F,
         var3 + 216.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
   }

   private float g() {
      return (this.y - 8.0F * (float)(Z.size() - 1)) / (float)Z.size();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.w && var3 == 0) {
         float var6 = this.g();

         for (int var7 = 0; var7 < Z.size(); var7++) {
            float var8 = this.K + (float)var7 * (var6 + 8.0F);
            float var9 = this.m + 44.0F;
            if (var1 >= var8 && var1 < var8 + var6 && var2 >= var9 && var2 < var9 + 146.0F) {
               if (this.k.P.index() != var7) {
                  this.k.P.select(var7);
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

   private void a(GfxAlphaDepth var1, long var2, float var4, float var5, float var6, float var7, int var8, float var9) {
      long var10 = var2 ^ 62381417067933L;
      long var12 = var2 ^ 75299184003610L;
      boolean var14 = false;

      try {
         GpuDevice var15 = RenderSystem.getDevice();
         if (!var15.precompilePipeline(I).isValid()) {
            return;
         }

         int var18;
         int var19;
         class_6367 var20;
         label77: {
            float var16 = (float)Math.hypot((double)var1.transform().m00(), (double)var1.transform().m01());
            float var17 = Math.max(0.5F, var1.pixelScale() * var16);
            var18 = Math.max(1, Math.round(var6 * var17));
            var19 = Math.max(1, Math.round(var7 * var17));
            var20 = n[var8];
            if (var20 == null) {
               int var36 = 1029161640 + (char)-13467;
               var20 = new class_6367("Purxiy mist preview " + Z.get(var8).C, var18, var19, false);
               n[var8] = var20;
               if (true) {
                  break label77;
               }
            }

            class_6367 var10000 = var20;
            if (true) {
               if (var20.field_1482 == var18 && var20.field_1481 == var19) {
                  break label77;
               }

               var10000 = var20;
            }

            var10000.method_1234(var18, var19);
         }

         GpuBuffer var21 = U[var8];
         if (var21 == null) {
            Supplier var31 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = 1936559250 - (char)-28417;
               int var10001x = -1936559250 - -((char)-24162);
               int var10002x = (int)var10;
               return "Purxiy mist preview";
            });
            short var34 = 21846;
            long var37 = 8158632319966470753L ^ var2;
            var21 = var15.createBuffer(var31, 136, h);
            U[var8] = var21;
         }

         if (F == null) {
            short var29 = 6315;
            long var32 = 1020292215877611422L ^ var2;
            F = MemoryUtil.memAlloc(80);
         }

         CommandEncoder var22 = var15.createCommandEncoder();
         var22.writeToBuffer(var21.slice(), this.h(var18, var19, var8, var9));
         RenderPass var23 = var22.createRenderPass(() -> {
            int var10000x = -934922310 + -29600;
            int var10001x = 934922310 + 27950;
            int var10002x = (int)var12;
            return "Purxiy mist preview";
         }, var20.method_71639(), OptionalInt.empty());
         if (true) {
            try {
               var23.setPipeline(I);
               RenderSystem.bindDefaultUniforms(var23);
               if (var2 <= 1L) {
                  return;
               }

               int var33 = 1029161640 + (char)-13473;
               int var35 = -1029161640 + -((char)-14445);
               int var38 = (int)var2;
               var23.setUniform("PurxiyMistPreview", var21);
               int var30 = 1029161640 + (char)-13476;
               var23.draw(0, 3);
               MistMirrorCapture.metric("preview");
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
               var20.method_71639(),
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
         }
      } catch (RuntimeException var28) {
         if (!var28.toString().equals(v)) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy mist preview could not render", var28);
         }

         v = var28.toString();
      }
   }

   private ByteBuffer h(int var1, int var2, int var3, float var4) {
      MistHelper_R var5 = Z.get(var3);
      MistModule var6 = this.k;
      float var7 = (var6.l.floatValue() - 3.0F) / 29.0F;
      Std140Builder var8 = Std140Builder.intoBuffer(F.clear())
         .putVec4((float)var1, (float)var2, (float)var3, var4)
         .putVec4(MistHelper_R.channel(var5.N, 0), MistHelper_R.channel(var5.N, 1), MistHelper_R.channel(var5.N, 2), 0.0F)
         .putVec4(MistHelper_R.channel(var5.h, 0), MistHelper_R.channel(var5.h, 1), MistHelper_R.channel(var5.h, 2), 0.0F)
         .putVec4(MistHelper_R.channel(var5.I, 0), MistHelper_R.channel(var5.I, 1), MistHelper_R.channel(var5.I, 2), 0.0F)
         .putVec4((var6.U.floatValue() - 0.1F) / 0.9F, var7, var6.I.floatValue(), this.J % 3600.0F);
      return var8.get();
   }
   static {
      long var13 = 15240915825559L;
      String[] var11 = new String[18];
      int var9 = 0;
      String var8 = "\u0013³LÄ9\u0085\u0094\u009eBfi\u0014´\u0003\u0098·µ:`\t'À\u009fî\u0005jÔë7>\u008d¾þ\u0004kª\u0014×ª\u001c\u008a-ð\u009e^\u0083îâÚ\u0005èsÅÂ\u008c\u0092\u0088Ïãë\u0093¬Ýâ¶\u0002h¶çk®<zÐ 67£ð \u008f¬Ì\u008fÏ½¦\u0003Qê\u009e=;p\u0083 Â´E\"\u0098:g\u0005å\u0010è\u0006ÍK\u008d\u000eÏp¦÷\u0005£Ú\"6\u001d'¤ÝµA©9\u0086w«VÂ)\u00ad\u008cûÛ\bÛëbª.\u0093lþ\u001fp/{\u0005-ÿ*¥\u00830i\u0010@ôÐ%\u0087\u0098î\u008d\u008dK\b\u009b7«(3\u008d\u0001$QÇ`v¬g\u0013\u008a\u0004\u009aÐc¥qHþ^ø\u0081-=\u001eq:\u009d-ô\u000fêd\u001f\u0097÷\u0006\u0014}\u001b\u00879vÙ\u008dÞ\u0011£¢ZæûÁ¡\u0012>t\u009bã_á^|þ\u0011g*Â÷èãÃVrü\u0012ònÃx8:,äñ²\u0091¯\u0089h\r\u0013<>\u0013æ1\u0003\u000bv\u0006ã×\u008a¢Yb¬6Gºµ\u00914ØÃBË\u008a¨ÈAFwcúÙ\u0011Ê\u001c\"u²\u0019\"\u0085éô¦½Ü*.\u0005ð\u0006TËùÀ\\²\u0005gB\u0080_W\u0014±*\u0018÷³ãÅRhÿ,'\u001ce\u008d{\u0017£4\u008e\u00138p)¼\u0095\u008a\u0001\u007fðZ?\u0093~óÁ©\u009eù\u0005\u0015£/|Õx\tW\u0015û\u0000ÍV\u009a_Ì°\u0084MÕg^";
      int var10 = "\u0013³LÄ9\u0085\u0094\u009eBfi\u0014´\u0003\u0098·µ:`\t'À\u009fî\u0005jÔë7>\u008d¾þ\u0004kª\u0014×ª\u001c\u008a-ð\u009e^\u0083îâÚ\u0005èsÅÂ\u008c\u0092\u0088Ïãë\u0093¬Ýâ¶\u0002h¶çk®<zÐ 67£ð \u008f¬Ì\u008fÏ½¦\u0003Qê\u009e=;p\u0083 Â´E\"\u0098:g\u0005å\u0010è\u0006ÍK\u008d\u000eÏp¦÷\u0005£Ú\"6\u001d'¤ÝµA©9\u0086w«VÂ)\u00ad\u008cûÛ\bÛëbª.\u0093lþ\u001fp/{\u0005-ÿ*¥\u00830i\u0010@ôÐ%\u0087\u0098î\u008d\u008dK\b\u009b7«(3\u008d\u0001$QÇ`v¬g\u0013\u008a\u0004\u009aÐc¥qHþ^ø\u0081-=\u001eq:\u009d-ô\u000fêd\u001f\u0097÷\u0006\u0014}\u001b\u00879vÙ\u008dÞ\u0011£¢ZæûÁ¡\u0012>t\u009bã_á^|þ\u0011g*Â÷èãÃVrü\u0012ònÃx8:,äñ²\u0091¯\u0089h\r\u0013<>\u0013æ1\u0003\u000bv\u0006ã×\u008a¢Yb¬6Gºµ\u00914ØÃBË\u008a¨ÈAFwcúÙ\u0011Ê\u001c\"u²\u0019\"\u0085éô¦½Ü*.\u0005ð\u0006TËùÀ\\²\u0005gB\u0080_W\u0014±*\u0018÷³ãÅRhÿ,'\u001ce\u008d{\u0017£4\u008e\u00138p)¼\u0095\u008a\u0001\u007fðZ?\u0093~óÁ©\u009eù\u0005\u0015£/|Õx\tW\u0015û\u0000ÍV\u009a_Ì°\u0084MÕg^"
         .length();
      char var7 = 19;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var47;
            label65: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var12 = 0;
               var47 = var28;
               int _vf_len_1 = var10003;
               char[] var62;
               int var10004;
               if (var10003 <= 1) {
                  var62 = var28;
                  var10004 = var12;
               } else {
                  var47 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var62 = var28;
                  var10004 = var12;
               }

               while (true) {
                  var62[var10004] = (char)(var62[var10004] ^ switch (var12 % 7) {
                     case 0 -> 26;
                     case 1 -> 82;
                     case 2 -> 69;
                     case 3 -> 91;
                     case 4 -> 77;
                     case 5 -> 120;
                     default -> 126;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var62 = var47;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var62 = var47;
                     var10004 = var12;
                  }
               }
            }

            String var69 = new String(var47).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var69;
                  if ((var17 += var7) >= var10) {
                     b = var11;
                     d = new String[18];
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "\u0083M\u00112÷¿®x!l]Ñ+g¼Ç";
                     int var3 = "\u0083M\u00112÷¿®x!l]Ñ+g¼Ç".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var35 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var35 = var1++;
                        long var53 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var70 = -1;

                        while (true) {
                           long var81 = var53 ^ var13;
                           switch (var70) {
                              case 0:
                                 var19[var35] = var81;
                                 if (var0 >= var3) {
                                    e = var4;
                                    g = new Integer[4];
                                    short var20 = 24918;
                                    A = -4222985;
                                    short var21 = 18224;
                                    V = 80;
                                    long var55 = 15240915825607L ^ var13;
                                    int var40 = -1;
                                    h = var55;
                                    Z = MistHelper_R.l;
                                    String[] var22 = new String[4];
                                    int var72 = 1923059040 + (char)-15649;
                                    int var82 = -1923059040 + -((char)-19293);
                                    int var86 = (int)var13;
                                    var22[0] = "Pearl in the shade, warm cream in the sun, amber when it is low";
                                    int var73 = 1923059040 + (char)-15667;
                                    int var83 = 1923059040 + (char)-13683;
                                    var86 = (int)var13;
                                    var22[1] = "Purxiy's own: lilac in the shade, a creamy blush in the sun";
                                    int var74 = 1923059040 + (char)-15673;
                                    int var84 = 1923059040 + (char)-28237;
                                    var86 = (int)var13;
                                    var22[2] = "Pure and silvery, a little blue in the shade";
                                    int var75 = 1923059040 + (char)-15669;
                                    int var85 = -1923059040 + -((char)-22104);
                                    var86 = (int)var13;
                                    var22[3] = "Rose and peach, as if the sun never quite got up";
                                    X = var22;
                                    Builder var23 = RenderPipeline.builder(new Snippet[0]);
                                    var40 = 1923059040 + (char)-15679;
                                    int var56 = 1923059040 + (char)-30869;
                                    int var76 = (int)var13;
                                    Builder var24 = var23.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/mist_preview"));
                                    var40 = 1923059040 + (char)-15665;
                                    int var57 = -1923059040 + -((char)-16991);
                                    int var77 = (int)var13;
                                    Builder var25 = var24.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mist"));
                                    var40 = 1923059040 + (char)-15676;
                                    int var58 = -1923059040 + -((char)-22010);
                                    int var78 = (int)var13;
                                    Builder var26 = var25.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/mist_preview"));
                                    var40 = 1923059040 + (char)-15674;
                                    int var59 = 1923059040 + 30432;
                                    int var79 = (int)var13;
                                    I = var26.withUniform("PurxiyMistPreview", class_10789.field_60031)
                                       .withoutBlend()
                                       .withDepthWrite(false)
                                       .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                                       .withCull(false)
                                       .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                                       .build();
                                    n = new class_6367[Z.size()];
                                    U = new GpuBuffer[Z.size()];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var81;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "P\u0017DÇ´m\u0007»`×4Å\u0019\u0083ñà";
                                 var3 = "P\u0017DÇ´m\u0007»`×4Å\u0019\u0083ñà".length();
                                 var0 = 0;
                           }

                           int var37 = var0;
                           var0 += 8;
                           var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var35 = var1++;
                           var53 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var70 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var69;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "÷§ÐFªÕæ\u0094\f' <\u008d\u0006¿\u0017Q.ü?²¹±ß\u0098ß\u0086g\u0012ÓÌ*.ûÔð?È\u0011$\u0088@\u001eW\u009c\u0013B?2±+o\u0084ê©|Ï\u0086©¦\u0013Ù$~9\u0087\u001e\u009b{Ü\u0018\u009bZq\b\u0085µÐ\u0096\u008c\u0087ÞÎ\u009b\u0096M\u008cxk\u0015a{«\u001e{\u0092\u001aÆ\u001b\u0099";
                  var10 = "÷§ÐFªÕæ\u0094\f' <\u008d\u0006¿\u0017Q.ü?²¹±ß\u0098ß\u0086g\u0012ÓÌ*.ûÔð?È\u0011$\u0088@\u001eW\u009c\u0013B?2±+o\u0084ê©|Ï\u0086©¦\u0013Ù$~9\u0087\u001e\u009b{Ü\u0018\u009bZq\b\u0085µÐ\u0096\u008c\u0087ÞÎ\u009b\u0096M\u008cxk\u0015a{«\u001e{\u0092\u001aÆ\u001b\u0099"
                     .length();
                  var7 = '$';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
