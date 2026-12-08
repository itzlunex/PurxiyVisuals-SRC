package dev.purxiy.features.auras;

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
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.gfx.shader.ShaderPosLocal;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class AurasPipeline {
   static final VertexFormat e;
   static final int x;
   static final int u;
   private static final int z;
   static final RenderPipeline H;
   static final RenderPipeline J;
   static final RenderPipeline L;
   @Nullable
   private static GpuTexture s;
   @Nullable
   private static GpuTexture Y;
   @Nullable
   private static GpuTextureView U;
   @Nullable
   private static GpuTextureView r;
   private static int G;
   private static int l;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private AurasPipeline() {
   }

   private static RenderPipeline N(String var0, long var1, boolean var3) {
      Builder var10001 = RenderPipeline.builder(new Snippet[0]);
      var10001 = var10001.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10001 = var10001.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/aura"));
      var10001 = var10001.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/aura"));
      Builder var4 = var10001.withUniform("PurxiyAura", class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(true)
         .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(e, class_5596.field_27382);
      if (var1 >= 0L) {
         if (var3) {
            int var8 = -485876490 + -((char)-760);
            var4.withShaderDefine("AURA_PREVIEW");
         } else {
            int var9 = -485876490 + -((char)-756);
            Builder var10000 = var4.withUniform("Fog", class_10789.field_60031);
            int var10 = -485876490 + -((char)-763);
            var10000.withSampler("DepthSampler");
         }
      }

      return var4.build();
   }

   static boolean ready(RenderPipeline var0) {
      GpuDevice var1 = RenderSystem.getDevice();
      return var1.precompilePipeline(var0).isValid() && (var0 != H || var1.precompilePipeline(L).isValid());
   }

   static void drawWorld(AurasPipeline.g var0, AurasPipeline.t var1, GpuTextureView var2, GpuTextureView var3, GpuBufferSlice var4, @Nullable GpuQuery var5) {
      long var6 = 50483064646837L;
      long var10001 = var6 ^ 98257182021500L;
      int var8 = (int)((var6 ^ 98257182021500L) >>> 32);
      int var9 = (int)((var6 ^ 98257182021500L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var6 ^ 73405581575694L;
      long var13 = var6 ^ 11630999602535L;
      long var15 = var6 ^ 102044535092199L;
      int var17 = var0.quads();
      if (var17 != 0) {
         GpuDevice var18 = RenderSystem.getDevice();
         CommandEncoder var19 = var18.createCommandEncoder();
         int var20 = var2.getWidth(0);
         int var21 = var2.getHeight(0);
         d(var8, (char)var9, var18, var20, var21, var10);
         var0.v(var18, var19, var1, (float)var20, var13, (float)var21);
         class_5590 var22 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var23 = var22.method_68274(var17 * 6);

         try {
            RenderPass var24 = var19.createRenderPass(() -> {
               int var10000x = -425846430 - -((char)-6806);
               int var10001x = -425846430 - -27413;
               int var10002x = (int)var15;
               return "Purxiy aura";
            }, U, OptionalInt.of(0), r, OptionalDouble.of(1.0));

            try {
               var24.setPipeline(H);
               int var40 = -19005150 + -((char)-3070);
               var24.setUniform("PurxiyAura", var0.H);
               int var41 = -19005150 + -((char)-3071);
               var24.setUniform("Fog", var4);
               int var42 = -19005150 + -((char)-3073);
               var24.bindTexture("DepthSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var24.setVertexBuffer(0, var0.t);
               int var43 = 19005150 + (char)-2826;
               var24.setIndexBuffer(var23, var22.method_31924());
               var24.drawIndexed(0, 0, var17 * 6, 1);
               dev.purxiy.features.auras.AurasDrawFailures.metric("drawn");
            } catch (Throwable var36) {
               if (var24 != null) {
                  try {
                     var24.close();
                  } catch (Throwable var34) {
                     var36.addSuppressed(var34);
                  }
               }

               throw var36;
            }

            if (var24 != null) {
               var24.close();
            }

            var24 = var19.createRenderPass(() -> {
               int var10000x = -281014080 - -14956;
               int var10001x = 281014080 + 3872;
               int var10002x = (int)var11;
               return "Purxiy aura composite";
            }, var2, OptionalInt.empty());

            try {
               var24.setPipeline(L);
               int var44 = -19005150 + -((char)-3075);
               int var49 = 19005150 + (char)-20015;
               int var53 = (int)var6;
               var24.bindTexture("LayerSampler", U, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               int var39 = -19005150 + -((char)-3088);
               var24.draw(0, 6);
               int var45 = 19005150 + (char)-2826;
               var49 = (int)var6;
               dev.purxiy.features.auras.AurasDrawFailures.metric("drawn");
            } catch (Throwable var35) {
               if (var24 != null) {
                  try {
                     var24.close();
                  } catch (Throwable var33) {
                     var35.addSuppressed(var33);
                  }
               }

               throw var35;
            }

            if (var24 != null) {
               var24.close();
            }
         } finally {
            if (var5 != null) {
               var19.timerQueryEnd(var5);
            }
         }
      }
   }

   static void drawPreview(AurasPipeline.g var0, AurasPipeline.t var1, class_6367 var2) {
      long var3 = 23056967994640L;
      long var5 = var3 ^ 27760672726171L;
      long var7 = var3 ^ 56652008531138L;
      GpuDevice var9 = RenderSystem.getDevice();
      CommandEncoder var10 = var9.createCommandEncoder();
      GpuTextureView var11 = var2.method_71639();
      GpuTextureView var12 = var2.method_71640();
      if (var11 != null && var12 != null) {
         int var13 = var0.quads();
         if (var13 == 0) {
            var10.clearColorTexture(var11.texture(), 0);
         } else {
            var0.v(var9, var10, var1, (float)var11.getWidth(0), var7, (float)var11.getHeight(0));
            class_5590 var14 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var15 = var14.method_68274(var13 * 6);
            RenderPass var16 = var10.createRenderPass(() -> {
               int var10001x = 680908650 + 6320;
               int var10002x = 680908650 - 12791;
               int var10003x = (int)var5;
               return "Purxiy aura " + var0.j;
            }, var11, OptionalInt.of(0), var12, OptionalDouble.of(1.0));

            try {
               var16.setPipeline(J);
               var16.setUniform("PurxiyAura", var0.H);
               var16.setVertexBuffer(0, var0.t);
               var16.setIndexBuffer(var15, var14.method_31924());
               var16.drawIndexed(0, 0, var13 * 6, 1);
               dev.purxiy.features.auras.AurasDrawFailures.metric("drawn");
            } catch (Throwable var20) {
               if (var16 != null) {
                  try {
                     var16.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var16 != null) {
               var16.close();
            }
         }
      }
   }

   private static void d(int var0, char var1, GpuDevice var2, int var3, int var4, int var5) {
      int var1x = 0;
      int var2x = 0;
      long var8;
      int var10;
      int var11;
      int var12;
      int var10000;
      label34: {
         long var6;
         var6 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var5 << 48 >>> 48;
         var8 = var6 ^ 57174107636352L;
         long var10001 = var6 ^ 103148169093565L;
         var10 = (int)((var6 ^ 103148169093565L) >>> 32);
         var11 = (int)((var6 ^ 103148169093565L) << 32 >>> 48);
         var12 = (int)(var10001 << 48 >>> 48);
         boolean var13 = false;
         label33:
         if (s != null) {
            var10000 = G;
            int var15 = 0;
            if (var1 >= 0) {
               if (false) {
                  break label34;
               }

               var15 = var3;
            }

            if (var0 >= 0) {
               if (G != var15) {
                  break label33;
               }

               var10000 = l;
               var15 = 0;
            }

            if (var0 >= 0) {
               if (var15 != 0) {
                  break label34;
               }

               var15 = var4;
            }

            if (var10000 == var15) {
               return;
            }
         }

         closeLayer();
         var10000 = a(10171, 332469251292382701L ^ var6);
      }

      int var14 = var10000;
      s = var2.createTexture(() -> {
         long var3x = (long)var10 << 32 | (long)var1x << 48 >>> 32 | (long)var2x << 48 >>> 48;
         return a(-1152891720 - -((char)-2234), 1152760650 + (char)-10912, (int)var3x);
      }, var14, TextureFormat.RGBA8, var3, var4, 1, 1);
      Y = var2.createTexture(() -> a(1423158060 - (char)-28079, -1423158060 - -19979, (int)var8), var14, TextureFormat.DEPTH32, var3, var4, 1, 1);
      U = var2.createTextureView(s);
      r = var2.createTextureView(Y);
      G = var3;
      l = var4;
   }

   static void closeLayer() {
      if (U != null) {
         U.close();
      }

      if (r != null) {
         r.close();
      }

      if (s != null) {
         s.close();
      }

      if (Y != null) {
         Y.close();
      }

      Y = null;
      s = null;
      r = null;
      U = null;
      l = 0;
      G = 0;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (H != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(H);
         }
      } catch (Exception var121) {
         var2++;
      } finally {
         ;
      }

      try {
         if (J != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(J);
         }
      } catch (Exception var119) {
         var2++;
      } finally {
         ;
      }

      try {
         if (L != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(L);
         }
      } catch (Exception var117) {
         var2++;
      } finally {
         ;
      }

      try {
         if (U != null) {
            U.close();
         }
      } catch (Exception var115) {
         var2++;
      } finally {
         U = null;
      }

      try {
         if (r != null) {
            r.close();
         }
      } catch (Exception var113) {
         var2++;
      } finally {
         r = null;
      }

      try {
         if (s != null) {
            s.close();
         }
      } catch (Exception var111) {
         var2++;
      } finally {
         s = null;
      }

      try {
         if (Y != null) {
            Y.close();
         }
      } catch (Exception var109) {
         var2++;
      } finally {
         Y = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 125171839935241L;
      long var15 = var13 ^ 29153365106040L;
      String[] var11 = new String[31];
      int var9 = 0;
      String var8 = "¾Qv¡\u0006£\u0080®£cæídÜùQ\u0092ë\u0097¥Nä=\u0004\u0084¦®Ý\fH.<Å>»¾Î\bü2\u0091\f_\u000bJê\u0081Êp\u0083½Æ%Y\f\"\u0015q7¥Ö\u0094cMI\u009a'\u0015\u0005$\u0001\u000fèv]\u0014\u00184\u0091\u0007\u0085\u008f?áÁ\u0019NÓÌ\u0003\u0098Âs\nÒòûÕ·-×k\u0003^\fcáÚ®¥qVØb2¹è\u0003f2¬\u0005÷\u008fþ\u0092a\t÷\t\nîÏìbO\u0014\u000bz¬î\u001e\u0015TâPï¼o\fõÇ\fn[m©_\u0099ÆÂr\u0006\u0096T\u001cO\u008dÀ\u0004Ðµ³3\n=\n\u0006Ê\bÎ \u0017ýÑ\u0017sðé\u0017²Ûý·Ñ×\u00adX\u0096L\u0011°ÉÌ\u000b\r®%\u0016\f-Û\u0090î\u0099í\u0013\u0004½¥\u0084º\u0013ø\u0098ëÜóªå\u0087ä\u001a\u009a\u0005¨vW!\u0088e\u00ad\u0004àÄª\n\u0005!x$l:\tkà\u0099Ó½K,»Ý\fA\u000b\u001da\u001a/:\\\u0098® Û\u0011\u0094\u00803\u009b®ä\u0095F\u0001~²Nî¨¨ß¸\u0005\u000b\u0018¯Æû\t8^\u0080Â\u009faXàe\u0005,\u0004Õ\u0098§\u0005MÀx1º";
      int var10 = "¾Qv¡\u0006£\u0080®£cæídÜùQ\u0092ë\u0097¥Nä=\u0004\u0084¦®Ý\fH.<Å>»¾Î\bü2\u0091\f_\u000bJê\u0081Êp\u0083½Æ%Y\f\"\u0015q7¥Ö\u0094cMI\u009a'\u0015\u0005$\u0001\u000fèv]\u0014\u00184\u0091\u0007\u0085\u008f?áÁ\u0019NÓÌ\u0003\u0098Âs\nÒòûÕ·-×k\u0003^\fcáÚ®¥qVØb2¹è\u0003f2¬\u0005÷\u008fþ\u0092a\t÷\t\nîÏìbO\u0014\u000bz¬î\u001e\u0015TâPï¼o\fõÇ\fn[m©_\u0099ÆÂr\u0006\u0096T\u001cO\u008dÀ\u0004Ðµ³3\n=\n\u0006Ê\bÎ \u0017ýÑ\u0017sðé\u0017²Ûý·Ñ×\u00adX\u0096L\u0011°ÉÌ\u000b\r®%\u0016\f-Û\u0090î\u0099í\u0013\u0004½¥\u0084º\u0013ø\u0098ëÜóªå\u0087ä\u001a\u009a\u0005¨vW!\u0088e\u00ad\u0004àÄª\n\u0005!x$l:\tkà\u0099Ó½K,»Ý\fA\u000b\u001da\u001a/:\\\u0098® Û\u0011\u0094\u00803\u009b®ä\u0095F\u0001~²Nî¨¨ß¸\u0005\u000b\u0018¯Æû\t8^\u0080Â\u009faXàe\u0005,\u0004Õ\u0098§\u0005MÀx1º"
         .length();
      char var7 = 23;
      int var18 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var18, var18 + var7);
         int var10001 = -1;

         while (true) {
            char[] var58;
            label56: {
               char[] var34 = var10000.toCharArray();
               int var10003 = var34.length;
               int var12 = 0;
               var58 = var34;
               int _vf_len_1 = var10003;
               char[] var78;
               int var10004;
               if (var10003 <= 1) {
                  var78 = var34;
                  var10004 = var12;
               } else {
                  var58 = var34;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var78 = var34;
                  var10004 = var12;
               }

               while (true) {
                  var78[var10004] = (char)(var78[var10004] ^ switch (var12 % 7) {
                     case 0 -> 111;
                     case 1 -> 34;
                     case 2 -> 100;
                     case 3 -> 108;
                     case 4 -> 17;
                     case 5 -> 20;
                     default -> 6;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var78 = var58;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var78 = var58;
                     var10004 = var12;
                  }
               }
            }

            String var85 = new String(var58).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var85;
                  if ((var18 += var7) >= var10) {
                     a = var11;
                     b = new String[31];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "ý-8\u0085XG\u001d!Î\u0091\u008bQ\u0013ë\u0097\u0083";
                     int var3 = "ý-8\u0085XG\u001d!Î\u0091\u008bQ\u0013ë\u0097\u0083".length();
                     int var0 = 0;

                     do {
                        int var41 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var41 = var1++;
                        long var97 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var86 = -1;
                        var4[var41] = var97;
                     } while (var0 < var3);

                     c = var4;
                     d = new Integer[2];
                     short var20 = 11732;
                     z = 192;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var21 = VertexFormat.builder();
                     var10001 = 686937870 - 21626;
                     int var64 = -686937870 - -14159;
                     int var87 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var22 = var21.add("Head", ShaderPosLocal.POS_LOCAL);
                     var10001 = 686937870 - 21620;
                     int var65 = 686937870 + 7594;
                     int var88 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var23 = var22.add("Tail", ShaderPosLocal.UV_SIZE);
                     var10001 = 686937870 - 21646;
                     int var66 = -686937870 - -17448;
                     int var89 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var24 = var23.add("Width", ShaderPosLocal.RADII);
                     var10001 = 686937870 - 21639;
                     int var67 = 686937870 - 12204;
                     int var90 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var25 = var24.add("Shade", ShaderPosLocal.PARAMS);
                     var10001 = 686937870 - 21644;
                     int var68 = 686937870 - 22162;
                     int var91 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var26 = var25.add("Color", VertexFormatElement.COLOR);
                     var10001 = 686937870 - 21625;
                     int var69 = 686937870 - 11756;
                     int var92 = (int)var13;
                     e = var26.add("Color2", ShaderPosLocal.COLOR2).build();
                     x = e.getVertexSize();
                     u = x * 4;
                     int var27 = 686937870 - 21631;
                     var10001 = 686937870 - 1984;
                     int var70 = (int)var13;
                     H = N("aura", var15, false);
                     int var28 = 686937870 - 21627;
                     var10001 = 686937870 - 11224;
                     int var71 = (int)var13;
                     J = N("aura_preview", var15, true);
                     Builder var29 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 686937870 - 21636;
                     int var72 = 686937870 + 3178;
                     int var93 = (int)var13;
                     Builder var30 = var29.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/aura_composite"));
                     var10001 = 686937870 - 21638;
                     int var73 = -686937870 - -20104;
                     int var94 = (int)var13;
                     Builder var31 = var30.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/aura_composite"));
                     var10001 = 686937870 - 21641;
                     int var74 = 686937870 + 6312;
                     int var95 = (int)var13;
                     Builder var32 = var31.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/aura_composite"));
                     var10001 = 686937870 - 21634;
                     int var75 = -686937870 - -10130;
                     int var96 = (int)var13;
                     L = var32.withSampler("LayerSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     break label61;
                  }

                  var7 = var8.charAt(var18);
                  break;
               default:
                  var11[var9++] = var85;
                  if ((var18 += var7) < var10) {
                     var7 = var8.charAt(var18);
                     continue label61;
                  }

                  var8 = "¯4\u0086ÔÀBs\u0003ä\u0019\fçd1\u0018\u0089\u0006}Û}\u0088àjÝ\u0005´Þ\u0013\u001eR7\u0085h\u0081\u0096â\u008a¶W\u0090\u0011Ä`wn¯q";
                  var10 = "¯4\u0086ÔÀBs\u0003ä\u0019\fçd1\u0018\u0089\u0006}Û}\u0088àjÝ\u0005´Þ\u0013\u001eR7\u0085h\u0081\u0096â\u008a¶W\u0090\u0011Ä`wn¯q"
                     .length();
                  var7 = 27;
                  var18 = -1;
            }

            var10000 = var8.substring(++var18, var18 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -24174) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 77;
            case 1 -> 171;
            case 2 -> 6;
            case 3 -> 72;
            case 4 -> 212;
            case 5 -> 150;
            case 6 -> 84;
            case 7 -> 185;
            case 8 -> 14;
            case 9 -> 181;
            case 10 -> 12;
            case 11 -> 240;
            case 12 -> 210;
            case 13 -> 129;
            case 14 -> 79;
            case 15 -> 90;
            case 16 -> 204;
            case 17 -> 194;
            case 18 -> 211;
            case 19 -> 136;
            case 20 -> 226;
            case 21 -> 224;
            case 22 -> 28;
            case 23 -> 166;
            case 24 -> 70;
            case 25 -> 130;
            case 26 -> 137;
            case 27 -> 248;
            case 28 -> 5;
            case 29 -> 202;
            case 30 -> 254;
            case 31 -> 177;
            case 32 -> 93;
            case 33 -> 180;
            case 34 -> 250;
            case 35 -> 25;
            case 36 -> 101;
            case 37 -> 111;
            case 38 -> 32;
            case 39 -> 175;
            case 40 -> 154;
            case 41 -> 15;
            case 42 -> 60;
            case 43 -> 142;
            case 44 -> 231;
            case 45 -> 49;
            case 46 -> 43;
            case 47 -> 188;
            case 48 -> 152;
            case 49 -> 120;
            case 50 -> 61;
            case 51 -> 104;
            case 52 -> 65;
            case 53 -> 201;
            case 54 -> 67;
            case 55 -> 3;
            case 56 -> 117;
            case 57 -> 174;
            case 58 -> 114;
            case 59 -> 151;
            case 60 -> 22;
            case 61 -> 247;
            case 62 -> 158;
            case 63 -> 26;
            case 64 -> 31;
            case 65 -> 246;
            case 66 -> 221;
            case 67 -> 255;
            case 68 -> 128;
            case 69 -> 190;
            case 70 -> 192;
            case 71 -> 9;
            case 72 -> 176;
            case 73 -> 220;
            case 74 -> 91;
            case 75 -> 244;
            case 76 -> 187;
            case 77 -> 44;
            case 78 -> 55;
            case 79 -> 94;
            case 80 -> 19;
            case 81 -> 239;
            case 82 -> 218;
            case 83 -> 199;
            case 84 -> 126;
            case 85 -> 178;
            case 86 -> 68;
            case 87 -> 251;
            case 88 -> 4;
            case 89 -> 217;
            case 90 -> 153;
            case 91 -> 40;
            case 92 -> 124;
            case 93 -> 131;
            case 94 -> 135;
            case 95 -> 191;
            case 96 -> 57;
            case 97 -> 222;
            case 98 -> 123;
            case 99 -> 56;
            case 100 -> 78;
            case 101 -> 169;
            case 102 -> 82;
            case 103 -> 10;
            case 104 -> 18;
            case 105 -> 1;
            case 106 -> 161;
            case 107 -> 139;
            case 108 -> 138;
            case 109 -> 37;
            case 110 -> 249;
            case 111 -> 216;
            case 112 -> 63;
            case 113 -> 173;
            case 114 -> 108;
            case 115 -> 159;
            case 116 -> 53;
            case 117 -> 132;
            case 118 -> 232;
            case 119 -> 42;
            case 120 -> 219;
            case 121 -> 118;
            case 122 -> 203;
            case 123 -> 235;
            case 124 -> 121;
            case 125 -> 208;
            case 126 -> 141;
            case 127 -> 48;
            case 128 -> 96;
            case 129 -> 85;
            case 130 -> 88;
            case 131 -> 86;
            case 132 -> 62;
            case 133 -> 184;
            case 134 -> 69;
            case 135 -> 144;
            case 136 -> 66;
            case 137 -> 205;
            case 138 -> 134;
            case 139 -> 59;
            case 140 -> 34;
            case 141 -> 163;
            case 142 -> 168;
            case 143 -> 89;
            case 144 -> 146;
            case 145 -> 186;
            case 146 -> 2;
            case 147 -> 11;
            case 148 -> 196;
            case 149 -> 73;
            case 150 -> 167;
            case 151 -> 127;
            case 152 -> 228;
            case 153 -> 35;
            case 154 -> 214;
            case 155 -> 23;
            case 156 -> 64;
            case 157 -> 80;
            case 158 -> 54;
            case 159 -> 157;
            case 160 -> 87;
            case 161 -> 164;
            case 162 -> 229;
            case 163 -> 29;
            case 164 -> 225;
            case 165 -> 162;
            case 166 -> 20;
            case 167 -> 99;
            case 168 -> 7;
            case 169 -> 195;
            case 170 -> 165;
            case 171 -> 189;
            case 172 -> 24;
            case 173 -> 140;
            case 174 -> 58;
            case 175 -> 33;
            case 176 -> 238;
            case 177 -> 207;
            case 178 -> 143;
            case 179 -> 47;
            case 180 -> 71;
            case 181 -> 45;
            case 182 -> 98;
            case 183 -> 149;
            case 184 -> 92;
            case 185 -> 74;
            case 186 -> 236;
            case 187 -> 13;
            case 188 -> 112;
            case 189 -> 30;
            case 190 -> 75;
            case 191 -> 81;
            case 192 -> 147;
            case 193 -> 38;
            case 194 -> 83;
            case 195 -> 8;
            case 196 -> 245;
            case 197 -> 41;
            case 198 -> 105;
            case 199 -> 215;
            case 200 -> 227;
            case 201 -> 107;
            case 202 -> 145;
            case 203 -> 197;
            case 204 -> 179;
            case 205 -> 253;
            case 206 -> 97;
            case 207 -> 172;
            case 208 -> 17;
            case 209 -> 21;
            case 210 -> 36;
            case 211 -> 223;
            case 212 -> 50;
            case 213 -> 243;
            case 214 -> 237;
            case 215 -> 148;
            case 216 -> 100;
            case 217 -> 115;
            case 218 -> 110;
            case 219 -> 16;
            case 220 -> 209;
            case 221 -> 133;
            case 222 -> 156;
            case 223 -> 155;
            case 224 -> 213;
            case 225 -> 52;
            case 226 -> 116;
            case 227 -> 182;
            case 228 -> 198;
            case 229 -> 39;
            case 230 -> 206;
            case 231 -> 200;
            case 232 -> 252;
            case 233 -> 183;
            case 234 -> 230;
            case 235 -> 242;
            case 236 -> 46;
            case 237 -> 170;
            case 238 -> 27;
            case 239 -> 109;
            case 240 -> 119;
            case 241 -> 76;
            case 242 -> 160;
            case 243 -> 122;
            case 244 -> 95;
            case 245 -> 233;
            case 246 -> 125;
            case 247 -> 234;
            case 248 -> 102;
            case 249 -> 113;
            case 250 -> 193;
            case 251 -> 51;
            case 252 -> 106;
            case 253 -> 241;
            case 254 -> 0;
            default -> 103;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6559;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static final class g implements AurasISO88591.Inner_x, AutoCloseable {
      private final String j;
      private ByteBuffer x = MemoryUtil.memAlloc(dev.purxiy.features.auras.AurasPipeline.u * 256);
      @Nullable
      private GpuBuffer t;
      @Nullable
      private GpuBuffer H;
      @Nullable
      private ByteBuffer l;
      private int D;
      private static final String[] a;
      private static final String[] b;
      private static final long[] c;
      private static final Integer[] d;
      private static final long e;

      g(String var1) {
         this.j = var1;
      }

      void reset() {
         this.x.clear();
         this.D = 0;
      }

      int quads() {
         return this.D / 4;
      }

      @Override
      public void vertex(float[] var1, int var2, int var3) {
         if (this.x.remaining() < dev.purxiy.features.auras.AurasPipeline.x) {
            this.x = MemoryUtil.memRealloc(this.x, this.x.capacity() * 2);
         }

         for (int var4 = 0; var4 < 16; var4++) {
            this.x.putFloat(var1[var4]);
         }

         this.x.put((byte)(var2 >> 16)).put((byte)(var2 >> 8)).put((byte)var2).put((byte)-1);
         this.x.put((byte)(var3 >> 16)).put((byte)(var3 >> 8)).put((byte)var3).put((byte)-1);
         this.D++;
      }

      private void v(GpuDevice var1, CommandEncoder var2, AurasPipeline.t var3, float var4, long var5, float var7) {
         long var10;
         int var13;
         AurasPipeline.g var17;
         boolean var10001;
         label45: {
            boolean var12;
            label44: {
               label48: {
                  long var8 = var5 ^ 111401152128489L;
                  var10 = var5 ^ 18971461790619L;
                  var13 = this.D * dev.purxiy.features.auras.AurasPipeline.x;
                  var12 = false;
                  var17 = this;
                  if (!var12) {
                     if (this.t != null) {
                        var17 = this;
                        var10001 = var12;
                        if (var5 < 1L) {
                           break label45;
                        }

                        if (var12) {
                           break label44;
                        }

                        if (this.t.size() >= (long)var13) {
                           break label48;
                        }
                     }

                     var17 = this;
                  }

                  label35: {
                     if (!var12) {
                        if (var17.t == null) {
                           break label35;
                        }

                        var17 = this;
                     }

                     var17.t.close();
                  }

                  int var14 = Math.max(var13 + var13 / 2, dev.purxiy.features.auras.AurasPipeline.u * a(28806, 7876274161199525119L ^ var5));
                  this.t = var1.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     String var10000x = this.j;
                     return a(1767741090 - 15476, -1767741090 - -7824, (int)var8) + var10000x;
                  }), a(2690, 5696271299305363193L ^ var5), (long)var14);
               }

               var17 = this;
            }

            var10001 = var12;
         }

         if (!var10001) {
            if (var17.H == null) {
               this.H = var1.createBuffer(
                  dev.purxiy.loader.fabric.bridge.RenderBridge.label(
                     () -> {
                        String var10000x = this.j;
                        return a(-797298810 + -((char)-9432), -797298810 + -((char)-13979), (int)var10)
                           + var10000x
                           + a(-797298810 + -((char)-9431), 797298810 + (char)-8217, (int)var10);
                     }
                  ),
                  a(2311, 704331109496149373L ^ var5),
                  e
               );
               this.l = MemoryUtil.memAlloc(a(16168, 2259197983583560528L ^ var5));
            }

            var17 = this;
         }

         ByteBuffer var16 = var17.x.duplicate().flip();
         var2.writeToBuffer(this.t.slice(0L, (long)var13), var16);
         Std140Builder var15 = Std140Builder.intoBuffer(this.l.clear())
            .putMat4f(var3.d)
            .putMat4f(var3.X)
            .putVec4(var4, var7, var3.Y, var3.F)
            .putVec4(var3.I, var3.u, var3.x, var3.R)
            .putVec4(var3.Z, var3.W, var3.p, var3.M)
            .putVec4(var3.m.x, var3.m.y, var3.m.z, 0.0F);
         var2.writeToBuffer(this.H.slice(), var15.get());
      }

      @Override
      public void close() {
         if (this.t != null) {
            this.t.close();
            this.t = null;
         }

         if (this.H != null) {
            this.H.close();
            this.H = null;
         }

         if (this.l != null) {
            MemoryUtil.memFree(this.l);
            this.l = null;
         }

         MemoryUtil.memFree(this.x);
         this.x = MemoryUtil.memAlloc(dev.purxiy.features.auras.AurasPipeline.u * 16);
      }

      public void dispose() {
         this.close();
         MemoryUtil.memFree(this.x);
         this.x = null;
      }
      static {
         _vf_static: {
         String[] var13 = new String[3];
         int var11 = 0;
         String var10 = "\u0097}\u0014\u0095wáûW\u008b\u001bRß\tÓ\u0095þ\u0099ºEþ\u001b5\f\u008c<w½\u001bäv÷:\u000fd]";
         int var12 = "\u0097}\u0014\u0095wáûW\u008b\u001bRß\tÓ\u0095þ\u0099ºEþ\u001b5\f\u008c<w½\u001bäv÷:\u000fd]".length();
         char var9 = '\f';
         int var8 = -1;

         while (true) {
            char[] var29;
            label56: {
               char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
               int var10003 = var10001.length;
               int var14 = 0;
               var29 = var10001;
               int var19 = var10003;
               char[] var39;
               int var10004;
               if (var10003 <= 1) {
                  var39 = var10001;
                  var10004 = var14;
               } else {
                  var29 = var10001;
                  var19 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var39 = var10001;
                  var10004 = var14;
               }

               while (true) {
                  var39[var10004] = (char)(var39[var10004] ^ switch (var14 % 7) {
                     case 0 -> 22;
                     case 1 -> 15;
                     case 2 -> 12;
                     case 3 -> 120;
                     case 4 -> 33;
                     case 5 -> 82;
                     default -> 85;
                  });
                  var14++;
                  if (var19 == 0) {
                     var10004 = var19;
                     var39 = var29;
                  } else {
                     if (var19 <= var14) {
                        break;
                     }

                     var39 = var29;
                     var10004 = var14;
                  }
               }
            }

            String var46 = new String(var29).intern();
            int var23 = -1;
            var13[var11++] = var46;
            if ((var8 += var9) >= var12) {
               a = var13;
               b = new String[3];
               long var0 = 134382428868539L;
               long[] var6 = new long[4];
               int var3 = 0;
               String var4 = "tFh§Å\u0092³\u009c÷©\u0082º_\r°¸";
               int var5 = "tFh§Å\u0092³\u009c÷©\u0082º_\r°¸".length();
               int var2 = 0;

               label40:
               while (true) {
                  var23 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var23, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  var23 = var3++;
                  long var34 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var47 = -1;

                  while (true) {
                     long var50 = var34 ^ var0;
                     switch (var47) {
                        case 0:
                           var10000[var23] = var50;
                           if (var2 >= var5) {
                              c = var6;
                              d = new Integer[4];
                              long var36 = 134382428868475L ^ var0;
                              byte var27 = -1;
                              e = var36;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var23] = var50;
                           if (var2 < var5) {
                              continue label40;
                           }

                           var4 = "M\u009c\u007f³ü\u0092\u0005ùbû¢oß¶H\u0096";
                           var5 = "M\u009c\u007f³ü\u0092\u0005ùbû¢oß¶H\u0096".length();
                           var2 = 0;
                     }

                     int var26 = var2;
                     var2 += 8;
                     var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var23 = var3++;
                     var34 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var47 = 0;
                  }
               }
            }

            var9 = var10.charAt(var8);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -10731) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 149;
               case 1 -> 187;
               case 2 -> 18;
               case 3 -> 155;
               case 4 -> 22;
               case 5 -> 56;
               case 6 -> 113;
               case 7 -> 51;
               case 8 -> 183;
               case 9 -> 140;
               case 10 -> 91;
               case 11 -> 179;
               case 12 -> 196;
               case 13 -> 13;
               case 14 -> 166;
               case 15 -> 37;
               case 16 -> 117;
               case 17 -> 98;
               case 18 -> 150;
               case 19 -> 36;
               case 20 -> 49;
               case 21 -> 45;
               case 22 -> 88;
               case 23 -> 234;
               case 24 -> 137;
               case 25 -> 197;
               case 26 -> 3;
               case 27 -> 19;
               case 28 -> 16;
               case 29 -> 232;
               case 30 -> 208;
               case 31 -> 119;
               case 32 -> 224;
               case 33 -> 136;
               case 34 -> 182;
               case 35 -> 68;
               case 36 -> 254;
               case 37 -> 118;
               case 38 -> 159;
               case 39 -> 190;
               case 40 -> 46;
               case 41 -> 160;
               case 42 -> 198;
               case 43 -> 127;
               case 44 -> 85;
               case 45 -> 192;
               case 46 -> 233;
               case 47 -> 26;
               case 48 -> 110;
               case 49 -> 24;
               case 50 -> 207;
               case 51 -> 78;
               case 52 -> 27;
               case 53 -> 230;
               case 54 -> 177;
               case 55 -> 163;
               case 56 -> 5;
               case 57 -> 89;
               case 58 -> 106;
               case 59 -> 246;
               case 60 -> 165;
               case 61 -> 12;
               case 62 -> 173;
               case 63 -> 38;
               case 64 -> 41;
               case 65 -> 213;
               case 66 -> 59;
               case 67 -> 8;
               case 68 -> 244;
               case 69 -> 90;
               case 70 -> 74;
               case 71 -> 168;
               case 72 -> 122;
               case 73 -> 32;
               case 74 -> 2;
               case 75 -> 115;
               case 76 -> 180;
               case 77 -> 241;
               case 78 -> 48;
               case 79 -> 151;
               case 80 -> 227;
               case 81 -> 104;
               case 82 -> 31;
               case 83 -> 65;
               case 84 -> 109;
               case 85 -> 6;
               case 86 -> 10;
               case 87 -> 71;
               case 88 -> 101;
               case 89 -> 240;
               case 90 -> 144;
               case 91 -> 226;
               case 92 -> 23;
               case 93 -> 188;
               case 94 -> 185;
               case 95 -> 53;
               case 96 -> 189;
               case 97 -> 33;
               case 98 -> 210;
               case 99 -> 212;
               case 100 -> 126;
               case 101 -> 100;
               case 102 -> 181;
               case 103 -> 146;
               case 104 -> 86;
               case 105 -> 14;
               case 106 -> 176;
               case 107 -> 169;
               case 108 -> 221;
               case 109 -> 50;
               case 110 -> 170;
               case 111 -> 219;
               case 112 -> 42;
               case 113 -> 72;
               case 114 -> 135;
               case 115 -> 120;
               case 116 -> 76;
               case 117 -> 141;
               case 118 -> 174;
               case 119 -> 235;
               case 120 -> 201;
               case 121 -> 164;
               case 122 -> 162;
               case 123 -> 61;
               case 124 -> 231;
               case 125 -> 47;
               case 126 -> 215;
               case 127 -> 228;
               case 128 -> 96;
               case 129 -> 4;
               case 130 -> 123;
               case 131 -> 204;
               case 132 -> 34;
               case 133 -> 81;
               case 134 -> 147;
               case 135 -> 105;
               case 136 -> 7;
               case 137 -> 238;
               case 138 -> 66;
               case 139 -> 248;
               case 140 -> 107;
               case 141 -> 39;
               case 142 -> 203;
               case 143 -> 156;
               case 144 -> 184;
               case 145 -> 131;
               case 146 -> 247;
               case 147 -> 73;
               case 148 -> 153;
               case 149 -> 218;
               case 150 -> 82;
               case 151 -> 35;
               case 152 -> 206;
               case 153 -> 175;
               case 154 -> 158;
               case 155 -> 229;
               case 156 -> 116;
               case 157 -> 83;
               case 158 -> 40;
               case 159 -> 242;
               case 160 -> 44;
               case 161 -> 217;
               case 162 -> 20;
               case 163 -> 167;
               case 164 -> 79;
               case 165 -> 209;
               case 166 -> 245;
               case 167 -> 161;
               case 168 -> 103;
               case 169 -> 223;
               case 170 -> 111;
               case 171 -> 143;
               case 172 -> 252;
               case 173 -> 43;
               case 174 -> 133;
               case 175 -> 222;
               case 176 -> 63;
               case 177 -> 70;
               case 178 -> 21;
               case 179 -> 25;
               case 180 -> 211;
               case 181 -> 139;
               case 182 -> 186;
               case 183 -> 108;
               case 184 -> 178;
               case 185 -> 57;
               case 186 -> 193;
               case 187 -> 55;
               case 188 -> 0;
               case 189 -> 69;
               case 190 -> 62;
               case 191 -> 28;
               case 192 -> 92;
               case 193 -> 243;
               case 194 -> 58;
               case 195 -> 152;
               case 196 -> 200;
               case 197 -> 67;
               case 198 -> 54;
               case 199 -> 9;
               case 200 -> 77;
               case 201 -> 84;
               case 202 -> 249;
               case 203 -> 75;
               case 204 -> 17;
               case 205 -> 1;
               case 206 -> 225;
               case 207 -> 236;
               case 208 -> 30;
               case 209 -> 124;
               case 210 -> 142;
               case 211 -> 145;
               case 212 -> 128;
               case 213 -> 99;
               case 214 -> 95;
               case 215 -> 157;
               case 216 -> 130;
               case 217 -> 255;
               case 218 -> 94;
               case 219 -> 195;
               case 220 -> 125;
               case 221 -> 15;
               case 222 -> 114;
               case 223 -> 93;
               case 224 -> 60;
               case 225 -> 216;
               case 226 -> 121;
               case 227 -> 132;
               case 228 -> 205;
               case 229 -> 134;
               case 230 -> 129;
               case 231 -> 250;
               case 232 -> 194;
               case 233 -> 237;
               case 234 -> 154;
               case 235 -> 171;
               case 236 -> 97;
               case 237 -> 199;
               case 238 -> 172;
               case 239 -> 214;
               case 240 -> 251;
               case 241 -> 64;
               case 242 -> 52;
               case 243 -> 253;
               case 244 -> 80;
               case 245 -> 220;
               case 246 -> 202;
               case 247 -> 239;
               case 248 -> 87;
               case 249 -> 112;
               case 250 -> 102;
               case 251 -> 148;
               case 252 -> 29;
               case 253 -> 191;
               case 254 -> 138;
               default -> 11;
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

            b[var3] = new String(var4).intern();
         }

         return b[var3];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 30120;
         if (d[var3] == null) {
            d[var3] = (int)(c[var3] ^ var1);
         }

         return d[var3];
      }
   }

   static final class t {
      final Matrix4f d = new Matrix4f();
      final Matrix4f X = new Matrix4f();
      final Vector3f m = new Vector3f(0.0F, 0.0F, -1.0F);
      float Y;
      float F = 0.65F;
      float R = 500.0F;
      float I = 12.0F;
      float u = 70.0F;
      float x = 0.7F;
      float Z = 0.05F;
      float W = 0.1F;
      float p;
      float M;
   }
}
