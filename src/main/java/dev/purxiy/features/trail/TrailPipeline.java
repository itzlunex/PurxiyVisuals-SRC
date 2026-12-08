package dev.purxiy.features.trail;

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
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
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

final class TrailPipeline {
   static final VertexFormat V;
   static final int G;
   static final int A;
   private static final int H;
   static final RenderPipeline U;
   static final RenderPipeline K;
   static final RenderPipeline g;
   @Nullable
   private static GpuTexture d;
   @Nullable
   private static GpuTexture h;
   @Nullable
   private static GpuTextureView i;
   @Nullable
   static GpuTextureView L;
   private static int X;
   private static int N;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private TrailPipeline() {
   }

   private static RenderPipeline K(short var0, int var1, String var2, char var3, boolean var4) {
      long var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      Builder var7 = RenderPipeline.builder(new Snippet[0])
         .withLocation(RenderBridge.id(a(830852730 + (char)-5098, 830983800 - (char)-9029, (int)var5) + var2))
         .withVertexShader(RenderBridge.id(a(830852730 + (char)-5093, -830983800 - -((char)-8106), (int)var5)))
         .withFragmentShader(RenderBridge.id(a(830852730 + (char)-5108, 830852730 + (char)-1239, (int)var5)))
         .withUniform(a(830852730 + (char)-5104, 830852730 + (char)-1478, (int)var5), class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(true)
         .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(V, class_5596.field_27382);
      if (var4) {
         var7.withShaderDefine(a(830852730 + (char)-5088, 830983800 - (char)-1399, (int)var5));
         if (var3 >= 0) {
            return var7.build();
         }
      }

      var7.withUniform(a(830852730 + (char)-5090, 830852730 + (char)-10866, (int)var5), class_10789.field_60031)
         .withSampler(a(830852730 + (char)-5099, -830852730 + -((char)-12833), (int)var5));
      return var7.build();
   }

   static boolean ready(RenderPipeline var0) {
      GpuDevice var1 = RenderSystem.getDevice();
      return var1.precompilePipeline(var0).isValid() && (var0 != U || var1.precompilePipeline(g).isValid());
   }

   static void drawWorld(TrailPipeline.Inner_i var0, TrailPipeline.n var1, GpuTextureView var2, GpuTextureView var3, GpuBufferSlice var4, @Nullable GpuQuery var5) {
      long var6 = 25092651085220L;
      long var8 = var6 ^ 110222636756530L;
      long var10 = var6 ^ 10570086321937L;
      long var12 = var6 ^ 137749968076216L;
      long var14 = var6 ^ 85511073313676L;
      int var16 = var0.quads();
      if (var16 != 0) {
         GpuDevice var17 = RenderSystem.getDevice();
         CommandEncoder var18 = var17.createCommandEncoder();
         int var19 = var2.getWidth(0);
         int var20 = var2.getHeight(0);
         G(var17, var12, var19, var20);
         var0.J(var8, var17, var18, var1, (float)var19, (float)var20);
         class_5590 var21 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var22 = var21.method_68274(var16 * 6);

         try {
            RenderPass var23 = var18.createRenderPass(() -> {
               int var10000x = 810799020 + (char)-32328;
               int var10001x = 810799020 + 21213;
               int var10002x = (int)var14;
               return "Purxiy trail";
            }, i, OptionalInt.of(0), L, OptionalDouble.of(1.0));

            try {
               var23.setPipeline(U);
               var23.setUniform("PurxiyTrail", var0.u);
               var23.setUniform("Fog", var4);
               var23.bindTexture("DepthSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var23.setVertexBuffer(0, var0.b);
               var23.setIndexBuffer(var22, var21.method_31924());
               var23.drawIndexed(0, 0, var16 * 6, 1);
               dev.purxiy.features.trail.TrailDrawFailures.metric("drawn");
            } catch (Throwable var35) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var33) {
                     var35.addSuppressed(var33);
                  }
               }

               throw var35;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var18.createRenderPass(() -> {
               int var10000x = -1555014480 + -28350;
               int var10001x = -1555014480 + -((char)-19852);
               int var10002x = (int)var10;
               return "Purxiy trail composite";
            }, var2, OptionalInt.empty());

            try {
               var23.setPipeline(g);
               int var42 = -1452124530 - -3184;
               int var47 = -1452124530 + -20379;
               int var51 = (int)var6;
               var23.bindTexture("LayerSampler", i, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               int var38 = -1452124530 - -3172;
               var23.draw(0, 6);
               var42 = -1452124530 - -9376;
               var47 = (int)var6;
               dev.purxiy.features.trail.TrailDrawFailures.metric("drawn");
            } catch (Throwable var34) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var32) {
                     var34.addSuppressed(var32);
                  }
               }

               throw var34;
            }

            if (var23 != null) {
               var23.close();
            }
         } finally {
            if (var5 != null) {
               var18.timerQueryEnd(var5);
            }
         }
      }
   }

   static void drawPreview(TrailPipeline.Inner_i var0, TrailPipeline.n var1, class_6367 var2) {
      long var3 = 79374348493946L;
      long var5 = var3 ^ 64723618457580L;
      long var7 = var3 ^ 108560836401220L;
      GpuDevice var9 = RenderSystem.getDevice();
      CommandEncoder var10 = var9.createCommandEncoder();
      GpuTextureView var11 = var2.method_71639();
      GpuTextureView var12 = var2.method_71640();
      if (var11 != null && var12 != null) {
         int var13 = var0.quads();
         if (var13 == 0) {
            var10.clearColorTexture(var11.texture(), 0);
         } else {
            var0.J(var5, var9, var10, var1, (float)var11.getWidth(0), (float)var11.getHeight(0));
            class_5590 var14 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var15 = var14.method_68274(var13 * 6);
            RenderPass var16 = var10.createRenderPass(() -> {
               int var10001x = 1915719120 + (char)-23138;
               int var10002x = -1915719120 + -((char)-7953);
               int var10003x = (int)var7;
               return "Purxiy trail " + var0.M;
            }, var11, OptionalInt.of(0), var12, OptionalDouble.of(1.0));

            try {
               var16.setPipeline(K);
               var16.setUniform("PurxiyTrail", var0.u);
               var16.setVertexBuffer(0, var0.b);
               var16.setIndexBuffer(var15, var14.method_31924());
               var16.drawIndexed(0, 0, var13 * 6, 1);
               dev.purxiy.features.trail.TrailDrawFailures.metric("drawn");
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

   private static void G(GpuDevice var0, long var1, int var3, int var4) {
      long var5;
      long var7;
      int var10000;
      label34: {
         var5 = var1 ^ 10427868657045L;
         var7 = var1 ^ 32137670181954L;
         boolean var9 = false;
         label33:
         if (d != null) {
            var10000 = X;
            int var10001 = 0;
            if (var1 > 0L) {
               if (false) {
                  break label34;
               }

               var10001 = var3;
            }

            if (var1 >= 1L) {
               if (X != var10001) {
                  break label33;
               }

               var10000 = N;
               var10001 = 0;
            }

            if (var1 > 1L) {
               if (var10001 != 0) {
                  break label34;
               }

               var10001 = var4;
            }

            if (var10000 == var10001) {
               return;
            }
         }

         closeLayer();
         short var11 = 8627;
         long var12 = 5287818521395227174L ^ var1;
         var10000 = 12;
      }

      int var10 = var10000;
      d = var0.createTexture(() -> {
         int var10000x = 770691600 + (char)-26419;
         int var10001x = -770691600 + -((char)-28631);
         return "Purxiy trail layer";
      }, var10, TextureFormat.RGBA8, var3, var4, 1, 1);
      h = var0.createTexture(() -> {
         int var10000x = 1660001550 + 32264;
         int var10001x = -1660001550 + -((char)-28406);
         return "Purxiy trail layer depth";
      }, var10, TextureFormat.DEPTH32, var3, var4, 1, 1);
      i = var0.createTextureView(d);
      L = var0.createTextureView(h);
      X = var3;
      N = var4;
   }

   static void closeLayer() {
      if (i != null) {
         i.close();
      }

      if (L != null) {
         L.close();
      }

      if (d != null) {
         d.close();
      }

      if (h != null) {
         h.close();
      }

      h = null;
      d = null;
      L = null;
      i = null;
      N = 0;
      X = 0;
   }

   private static float B(long var0, int var2, int var3) {
      return (float)(var2 >>> var3 & a(2263, 8127391761946109933L ^ var0)) / 255.0F;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (U != null) {
            MixinPipeline.release(U);
         }
      } catch (Exception var121) {
         var2++;
      } finally {
         ;
      }

      try {
         if (K != null) {
            MixinPipeline.release(K);
         }
      } catch (Exception var119) {
         var2++;
      } finally {
         ;
      }

      try {
         if (g != null) {
            MixinPipeline.release(g);
         }
      } catch (Exception var117) {
         var2++;
      } finally {
         ;
      }

      try {
         if (i != null) {
            i.close();
         }
      } catch (Exception var115) {
         var2++;
      } finally {
         i = null;
      }

      try {
         if (L != null) {
            L.close();
         }
      } catch (Exception var113) {
         var2++;
      } finally {
         L = null;
      }

      try {
         if (d != null) {
            d.close();
         }
      } catch (Exception var111) {
         var2++;
      } finally {
         d = null;
      }

      try {
         if (h != null) {
            h.close();
         }
      } catch (Exception var109) {
         var2++;
      } finally {
         h = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 83986346822785L;
      long var10001 = var13 ^ 82696745744722L;
      int var15 = (int)((var13 ^ 82696745744722L) >>> 48);
      int var16 = (int)((var13 ^ 82696745744722L) << 16 >>> 32);
      int var17 = (int)(var10001 << 48 >>> 48);
      String[] var11 = new String[31];
      int var9 = 0;
      String var8 = "à%/\u0080\u0017\u000b/ëe¯*1\u000e\u0087$\rÔ\nÅ\u008dm'm\u0093NlÆ\u0004\u0016\u008f4qT¨N*nIþ\r-\u000f|/·¿()$\u0017 \u0004 Ñ\u008cæ\f7úò\u0006©\u00903Ã\u0001|JÏ\u0003\u001f\u0012¢\tRLìÙ\\Q_\u008e=\f+´åD:Lx.\u0003öD,\rIÜ\u001a¿±&ü\u0087Þ\u0012\nL¸\u0004ì§\u0082¤\u0005rÀ¡\u0084t\u0018\u000e\u0007A2®\u0082ê÷QÍ\u000eKo¿-5%ó\u009eìÉ\u0080Þ®\r_òÜ~m:c$)bðFã\u0005\u001fòÒ*\u0012\u0003\u0090¾S\u0012v NÖO\u001eÖdÖ¿þ\u0005qvî\f]Ô\n-àp\u008aÎ&:ÚHÒ\u00056\u0089ç\u000b\f\fµ¸¢Û\u0091\u0018mÒÊ^3\u008b\rnÄMJ/\u008dÚ\u0016WñÎÌw\u0005<\u009cöÒ\u008d\u0018ÛüÝÏz\u0093\u009bÖ¥Ï}±0L\u0098Q`9-Bó&MM\u0005Þ\u000eúû¯\få{¨£Ð\u0017E3Ïb\u0093\f\u0004Å\u0082³\u0000\u00146ã\u0013ê¢*·[ùâU\r»\u0098\u0000æ¥F\u000e#\u0014z\u0082\u009aÆ\u0093¯\u0091ë=ôÍÏ¨Àbíé'\u0087\u000f\u001b\u0095Aà#Bï\\Þ¹\u0083þúiíÑª\u001e@\u0096\u0089^\u0016\b\"\u0010\u0005/";
      int var10 = "à%/\u0080\u0017\u000b/ëe¯*1\u000e\u0087$\rÔ\nÅ\u008dm'm\u0093NlÆ\u0004\u0016\u008f4qT¨N*nIþ\r-\u000f|/·¿()$\u0017 \u0004 Ñ\u008cæ\f7úò\u0006©\u00903Ã\u0001|JÏ\u0003\u001f\u0012¢\tRLìÙ\\Q_\u008e=\f+´åD:Lx.\u0003öD,\rIÜ\u001a¿±&ü\u0087Þ\u0012\nL¸\u0004ì§\u0082¤\u0005rÀ¡\u0084t\u0018\u000e\u0007A2®\u0082ê÷QÍ\u000eKo¿-5%ó\u009eìÉ\u0080Þ®\r_òÜ~m:c$)bðFã\u0005\u001fòÒ*\u0012\u0003\u0090¾S\u0012v NÖO\u001eÖdÖ¿þ\u0005qvî\f]Ô\n-àp\u008aÎ&:ÚHÒ\u00056\u0089ç\u000b\f\fµ¸¢Û\u0091\u0018mÒÊ^3\u008b\rnÄMJ/\u008dÚ\u0016WñÎÌw\u0005<\u009cöÒ\u008d\u0018ÛüÝÏz\u0093\u009bÖ¥Ï}±0L\u0098Q`9-Bó&MM\u0005Þ\u000eúû¯\få{¨£Ð\u0017E3Ïb\u0093\f\u0004Å\u0082³\u0000\u00146ã\u0013ê¢*·[ùâU\r»\u0098\u0000æ¥F\u000e#\u0014z\u0082\u009aÆ\u0093¯\u0091ë=ôÍÏ¨Àbíé'\u0087\u000f\u001b\u0095Aà#Bï\\Þ¹\u0083þúiíÑª\u001e@\u0096\u0089^\u0016\b\"\u0010\u0005/"
         .length();
      char var7 = 5;
      int var19 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         byte var34 = -1;

         while (true) {
            char[] var58;
            label56: {
               char[] var36 = var10000.toCharArray();
               int var10003 = var36.length;
               int var12 = 0;
               var58 = var36;
               int var39 = var10003;
               char[] var78;
               int var10004;
               if (var10003 <= 1) {
                  var78 = var36;
                  var10004 = var12;
               } else {
                  var58 = var36;
                  var39 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var78 = var36;
                  var10004 = var12;
               }

               while (true) {
                  var78[var10004] = (char)(var78[var10004] ^ switch (var12 % 7) {
                     case 0 -> 37;
                     case 1 -> 120;
                     case 2 -> 12;
                     case 3 -> 126;
                     case 4 -> 82;
                     case 5 -> 5;
                     default -> 17;
                  });
                  var12++;
                  if (var39 == 0) {
                     var10004 = var39;
                     var78 = var58;
                  } else {
                     if (var39 <= var12) {
                        break;
                     }

                     var78 = var58;
                     var10004 = var12;
                  }
               }
            }

            String var85 = new String(var58).intern();
            switch (var34) {
               case 0:
                  var11[var9++] = var85;
                  if ((var19 += var7) >= var10) {
                     a = var11;
                     b = new String[31];
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "Ä2Ú8{Gö·&\u009a¦o´\u0001\u0087V\r~F\u008bä¹ß\"";
                     int var3 = "Ä2Ú8{Gö·&\u009a¦o´\u0001\u0087V\r~F\u008bä¹ß\"".length();
                     int var0 = 0;

                     do {
                        int var43 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var43, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        int var44 = var1++;
                        long var99 = (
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
                        var4[var44] = var99;
                     } while (var0 < var3);

                     c = var4;
                     e = new Integer[3];
                     short var21 = 20655;
                     var10001 = var13 ^ 5481786717046409126L;
                     H = 240;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var22 = VertexFormat.builder();
                     int var46 = 1738643550 + 11107;
                     int var64 = -1738643550 + -9620;
                     int var87 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var23 = var22.add("Head", dev.purxiy.gfx.shader.ShaderPosLocal.POS_LOCAL);
                     int var47 = 1738643550 + 11121;
                     int var65 = 1738643550 + 13440;
                     int var88 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var24 = var23.add("Tail", dev.purxiy.gfx.shader.ShaderPosLocal.UV_SIZE);
                     int var48 = 1738643550 + 11122;
                     int var66 = 1738643550 + 2771;
                     int var89 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var25 = var24.add("Width", dev.purxiy.gfx.shader.ShaderPosLocal.RADII);
                     int var49 = 1738643550 + 11134;
                     int var67 = -1738643550 + -5611;
                     int var90 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var26 = var25.add("Life", dev.purxiy.gfx.shader.ShaderPosLocal.PARAMS);
                     int var50 = 1738643550 + 11117;
                     int var68 = 1738643550 + 1409;
                     int var91 = (int)var13;
                     com.mojang.blaze3d.vertex.VertexFormat.Builder var27 = var26.add("Extra", dev.purxiy.gfx.shader.ShaderPosLocal.CLIP);
                     int var51 = 1738643550 + 11120;
                     int var69 = -1738643550 + -443;
                     int var92 = (int)var13;
                     V = var27.add("Color", VertexFormatElement.COLOR).build();
                     G = V.getVertexSize();
                     A = G * 4;
                     short var28 = (short)var15;
                     int var70 = 1738643550 + 11111;
                     int var93 = 1738643550 + 6305;
                     int var100 = (int)var13;
                     U = K(var28, var16, "trail", (char)var17, false);
                     short var29 = (short)var15;
                     int var71 = 1738643550 + 11118;
                     int var94 = -1738643550 + -6879;
                     var100 = (int)var13;
                     K = K(var29, var16, "trail_preview", (char)var17, true);
                     Builder var30 = RenderPipeline.builder(new Snippet[0]);
                     int var52 = 1738643550 + 11125;
                     int var72 = -1738643550 + -9329;
                     int var95 = (int)var13;
                     Builder var31 = var30.withLocation(RenderBridge.id("pipeline/trail_composite"));
                     int var53 = 1738643550 + 11136;
                     int var73 = -1738643550 + -18985;
                     int var96 = (int)var13;
                     Builder var32 = var31.withVertexShader(RenderBridge.id("core/trail_composite"));
                     int var54 = 1738643550 + 11137;
                     int var74 = -1738643550 + -7328;
                     int var97 = (int)var13;
                     Builder var33 = var32.withFragmentShader(RenderBridge.id("core/trail_composite"));
                     int var55 = 1738643550 + 11106;
                     int var75 = -1738643550 - -3730;
                     int var98 = (int)var13;
                     g = var33.withSampler("LayerSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     break label61;
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var85;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label61;
                  }

                  var8 = "í#=¶!\u0012oã\b\u0081Q\f\u001e\u0012×\u001b\r3§·\u0093ò\u0018\u001e";
                  var10 = "í#=¶!\u0012oã\b\u0081Q\f\u001e\u0012×\u001b\r3§·\u0093ò\u0018\u001e".length();
                  var7 = 11;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var34 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -28860) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 239;
            case 1 -> 89;
            case 2 -> 151;
            case 3 -> 202;
            case 4 -> 222;
            case 5 -> 66;
            case 6 -> 160;
            case 7 -> 99;
            case 8 -> 5;
            case 9 -> 236;
            case 10 -> 53;
            case 11 -> 203;
            case 12 -> 210;
            case 13 -> 198;
            case 14 -> 67;
            case 15 -> 123;
            case 16 -> 79;
            case 17 -> 164;
            case 18 -> 87;
            case 19 -> 19;
            case 20 -> 62;
            case 21 -> 251;
            case 22 -> 88;
            case 23 -> 84;
            case 24 -> 192;
            case 25 -> 98;
            case 26 -> 247;
            case 27 -> 54;
            case 28 -> 109;
            case 29 -> 8;
            case 30 -> 173;
            case 31 -> 136;
            case 32 -> 128;
            case 33 -> 41;
            case 34 -> 107;
            case 35 -> 191;
            case 36 -> 195;
            case 37 -> 69;
            case 38 -> 162;
            case 39 -> 86;
            case 40 -> 70;
            case 41 -> 152;
            case 42 -> 227;
            case 43 -> 59;
            case 44 -> 112;
            case 45 -> 51;
            case 46 -> 104;
            case 47 -> 49;
            case 48 -> 217;
            case 49 -> 163;
            case 50 -> 169;
            case 51 -> 182;
            case 52 -> 189;
            case 53 -> 58;
            case 54 -> 132;
            case 55 -> 229;
            case 56 -> 13;
            case 57 -> 92;
            case 58 -> 223;
            case 59 -> 224;
            case 60 -> 208;
            case 61 -> 187;
            case 62 -> 211;
            case 63 -> 31;
            case 64 -> 36;
            case 65 -> 111;
            case 66 -> 32;
            case 67 -> 93;
            case 68 -> 83;
            case 69 -> 174;
            case 70 -> 237;
            case 71 -> 209;
            case 72 -> 94;
            case 73 -> 57;
            case 74 -> 108;
            case 75 -> 100;
            case 76 -> 170;
            case 77 -> 242;
            case 78 -> 165;
            case 79 -> 48;
            case 80 -> 218;
            case 81 -> 118;
            case 82 -> 228;
            case 83 -> 75;
            case 84 -> 105;
            case 85 -> 156;
            case 86 -> 171;
            case 87 -> 82;
            case 88 -> 214;
            case 89 -> 39;
            case 90 -> 142;
            case 91 -> 52;
            case 92 -> 56;
            case 93 -> 147;
            case 94 -> 91;
            case 95 -> 188;
            case 96 -> 55;
            case 97 -> 137;
            case 98 -> 197;
            case 99 -> 184;
            case 100 -> 220;
            case 101 -> 44;
            case 102 -> 116;
            case 103 -> 206;
            case 104 -> 221;
            case 105 -> 168;
            case 106 -> 230;
            case 107 -> 129;
            case 108 -> 42;
            case 109 -> 120;
            case 110 -> 150;
            case 111 -> 1;
            case 112 -> 6;
            case 113 -> 78;
            case 114 -> 96;
            case 115 -> 235;
            case 116 -> 175;
            case 117 -> 140;
            case 118 -> 159;
            case 119 -> 103;
            case 120 -> 11;
            case 121 -> 29;
            case 122 -> 14;
            case 123 -> 245;
            case 124 -> 145;
            case 125 -> 243;
            case 126 -> 102;
            case 127 -> 216;
            case 128 -> 193;
            case 129 -> 180;
            case 130 -> 45;
            case 131 -> 231;
            case 132 -> 135;
            case 133 -> 38;
            case 134 -> 246;
            case 135 -> 71;
            case 136 -> 101;
            case 137 -> 130;
            case 138 -> 241;
            case 139 -> 4;
            case 140 -> 177;
            case 141 -> 74;
            case 142 -> 181;
            case 143 -> 219;
            case 144 -> 76;
            case 145 -> 125;
            case 146 -> 172;
            case 147 -> 213;
            case 148 -> 40;
            case 149 -> 64;
            case 150 -> 121;
            case 151 -> 226;
            case 152 -> 127;
            case 153 -> 72;
            case 154 -> 157;
            case 155 -> 26;
            case 156 -> 250;
            case 157 -> 254;
            case 158 -> 253;
            case 159 -> 126;
            case 160 -> 9;
            case 161 -> 113;
            case 162 -> 158;
            case 163 -> 196;
            case 164 -> 95;
            case 165 -> 212;
            case 166 -> 249;
            case 167 -> 24;
            case 168 -> 81;
            case 169 -> 63;
            case 170 -> 143;
            case 171 -> 18;
            case 172 -> 119;
            case 173 -> 33;
            case 174 -> 134;
            case 175 -> 252;
            case 176 -> 248;
            case 177 -> 37;
            case 178 -> 97;
            case 179 -> 233;
            case 180 -> 12;
            case 181 -> 232;
            case 182 -> 201;
            case 183 -> 154;
            case 184 -> 238;
            case 185 -> 23;
            case 186 -> 133;
            case 187 -> 183;
            case 188 -> 244;
            case 189 -> 2;
            case 190 -> 148;
            case 191 -> 176;
            case 192 -> 240;
            case 193 -> 30;
            case 194 -> 144;
            case 195 -> 15;
            case 196 -> 77;
            case 197 -> 205;
            case 198 -> 117;
            case 199 -> 47;
            case 200 -> 207;
            case 201 -> 194;
            case 202 -> 110;
            case 203 -> 65;
            case 204 -> 185;
            case 205 -> 22;
            case 206 -> 25;
            case 207 -> 90;
            case 208 -> 50;
            case 209 -> 80;
            case 210 -> 204;
            case 211 -> 167;
            case 212 -> 28;
            case 213 -> 149;
            case 214 -> 27;
            case 215 -> 0;
            case 216 -> 186;
            case 217 -> 3;
            case 218 -> 190;
            case 219 -> 20;
            case 220 -> 7;
            case 221 -> 10;
            case 222 -> 215;
            case 223 -> 85;
            case 224 -> 138;
            case 225 -> 199;
            case 226 -> 146;
            case 227 -> 124;
            case 228 -> 200;
            case 229 -> 122;
            case 230 -> 114;
            case 231 -> 115;
            case 232 -> 161;
            case 233 -> 225;
            case 234 -> 139;
            case 235 -> 35;
            case 236 -> 155;
            case 237 -> 46;
            case 238 -> 68;
            case 239 -> 255;
            case 240 -> 17;
            case 241 -> 141;
            case 242 -> 106;
            case 243 -> 16;
            case 244 -> 178;
            case 245 -> 21;
            case 246 -> 43;
            case 247 -> 131;
            case 248 -> 179;
            case 249 -> 234;
            case 250 -> 153;
            case 251 -> 61;
            case 252 -> 166;
            case 253 -> 73;
            case 254 -> 34;
            default -> 60;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7049;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }

   static final class Inner_i implements TrailISO885912.Inner_d, AutoCloseable {
      private final String M;
      private ByteBuffer P = MemoryUtil.memAlloc(TrailPipeline.A * 512);
      @Nullable
      private GpuBuffer b;
      @Nullable
      private GpuBuffer u;
      @Nullable
      private ByteBuffer j;
      private int g;
      private static final String[] a;
      private static final String[] c;
      private static final long[] d;
      private static final Integer[] e;
      private static final long f;

      Inner_i(String var1) {
         this.M = var1;
      }

      void reset() {
         this.P.clear();
         this.g = 0;
      }

      int quads() {
         return this.g / 4;
      }

      String dump() {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 0; var2 < this.g; var2++) {
            int var3 = var2 * TrailPipeline.G;

            for (int var4 = 0; var4 < 20; var4++) {
               var1.append(this.P.getFloat(var3 + var4 * 4)).append(' ');
            }

            var1.append(Integer.toHexString(this.P.getInt(var3 + 80))).append('\n');
         }

         return var1.toString();
      }

      @Override
      public void vertex(float[] var1, int var2) {
         if (this.P.remaining() < TrailPipeline.G) {
            this.P = MemoryUtil.memRealloc(this.P, this.P.capacity() * 2);
         }

         for (int var3 = 0; var3 < 20; var3++) {
            this.P.putFloat(var1[var3]);
         }

         this.P.put((byte)(var2 >> 16)).put((byte)(var2 >> 8)).put((byte)var2).put((byte)(var2 >>> 24));
         this.g++;
      }

      private void J(long var1, GpuDevice var3, CommandEncoder var4, TrailPipeline.n var5, float var6, float var7) {
         long var8;
         long var12;
         int var15;
         TrailPipeline.Inner_i var20;
         boolean var10001;
         label45: {
            boolean var14;
            label44: {
               label48: {
                  var8 = var1 ^ 88618971281191L;
                  long var10 = var1 ^ 39680166575448L;
                  var12 = var1 ^ 11955540483765L;
                  var15 = this.g * TrailPipeline.G;
                  var14 = false;
                  var20 = this;
                  if (!var14) {
                     if (this.b != null) {
                        var20 = this;
                        var10001 = var14;
                        if (var1 < 1L) {
                           break label45;
                        }

                        if (var14) {
                           break label44;
                        }

                        if (this.b.size() >= (long)var15) {
                           break label48;
                        }
                     }

                     var20 = this;
                  }

                  label35: {
                     if (!var14) {
                        if (var20.b == null) {
                           break label35;
                        }

                        var20 = this;
                     }

                     var20.b.close();
                  }

                  int var16 = Math.max(var15 + var15 / 2, TrailPipeline.A * a(8099, 2959743926094760484L ^ var1));
                  this.b = var3.createBuffer(RenderBridge.label(() -> {
                     String var10000x = this.M;
                     return a(1582670250 + 6113, 1582670250 + 15585, (int)var10) + var10000x;
                  }), a(2788, 8547152421925494626L ^ var1), (long)var16);
               }

               var20 = this;
            }

            var10001 = var14;
         }

         if (!var10001) {
            if (var20.u == null) {
               this.u = var3.createBuffer(RenderBridge.label(() -> {
                  String var10000x = this.M;
                  return a(30408240 + 23604, 30408240 + 24840, (int)var12) + var10000x + a(30408240 + 23607, 30408240 + 1710, (int)var12);
               }), a(432, 910800847515653170L ^ var1), f);
               this.j = MemoryUtil.memAlloc(a(23948, 7659142777185454089L ^ var1));
            }

            var20 = this;
         }

         ByteBuffer var19 = var20.P.duplicate().flip();
         var4.writeToBuffer(this.b.slice(0L, (long)var15), var19);
         int[] var17 = var5.K;
         Std140Builder var18 = Std140Builder.intoBuffer(this.j.clear())
            .putMat4f(var5.n)
            .putMat4f(var5.w)
            .putVec4(var6, var7, var5.V, var5.r)
            .putVec4(var5.L.x, var5.L.y, var5.L.z, var5.B)
            .putVec4(var5.e.x, var5.e.y, var5.e.z, 0.0F)
            .putVec4(
               TrailPipeline.B(var8, var17[0], a(9287, 5438726324647932359L ^ var1)),
               TrailPipeline.B(var8, var17[0], a(7421, 5066313718205942140L ^ var1)),
               TrailPipeline.B(var8, var17[0], 0),
               (float)var5.g.ordinal()
            )
            .putVec4(
               TrailPipeline.B(var8, var17[1], a(19496, 927728243467213228L ^ var1)),
               TrailPipeline.B(var8, var17[1], a(11664, 6065979879139489811L ^ var1)),
               TrailPipeline.B(var8, var17[1], 0),
               var5.Z
            )
            .putVec4(
               TrailPipeline.B(var8, var17[2], a(19496, 927728243467213228L ^ var1)),
               TrailPipeline.B(var8, var17[2], a(11664, 6065979879139489811L ^ var1)),
               TrailPipeline.B(var8, var17[2], 0),
               0.0F
            )
            .putVec4(var5.m, var5.H, var5.b, var5.T);
         var4.writeToBuffer(this.u.slice(), var18.get());
      }

      @Override
      public void close() {
         if (this.b != null) {
            this.b.close();
            this.b = null;
         }

         if (this.u != null) {
            this.u.close();
            this.u = null;
         }

         if (this.j != null) {
            MemoryUtil.memFree(this.j);
            this.j = null;
         }

         MemoryUtil.memFree(this.P);
         this.P = MemoryUtil.memAlloc(TrailPipeline.A * 16);
      }

      public void dispose() {
         this.close();
         MemoryUtil.memFree(this.P);
         this.P = null;
      }
      static {
         _vf_static: {
         String[] var13 = new String[3];
         int var11 = 0;
         String var10 = "\u0095Úl\u008dOW\u0081õÄÓ¸Ì\u009b\tÔ\n&\u0086\u0096\u0013\u0006°-\r\u0003\u0098¾Å\u0015^ÊÔ\u00ad÷\u0095H>";
         int var12 = "\u0095Úl\u008dOW\u0081õÄÓ¸Ì\u009b\tÔ\n&\u0086\u0096\u0013\u0006°-\r\u0003\u0098¾Å\u0015^ÊÔ\u00ad÷\u0095H>".length();
         char var9 = '\r';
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
                     case 0 -> 84;
                     case 1 -> 67;
                     case 2 -> 124;
                     case 3 -> 29;
                     case 4 -> 24;
                     case 5 -> 75;
                     default -> 15;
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
               c = new String[3];
               long var0 = 127447692632489L;
               long[] var6 = new long[8];
               int var3 = 0;
               String var4 = "\u0013±/v/¹+K¸Ä\u0085\u000f\n×\u0013è*¢xø\u007f%\u001a$8ôdñH¨6\u0085ËÖ\u008d \u007fÀêÆ¶LÆ\u009cÖ\u0016{\u0083";
               int var5 = "\u0013±/v/¹+K¸Ä\u0085\u000f\n×\u0013è*¢xø\u007f%\u001a$8ôdñH¨6\u0085ËÖ\u008d \u007fÀêÆ¶LÆ\u009cÖ\u0016{\u0083".length();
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
                              d = var6;
                              e = new Integer[8];
                              long var36 = 127447692632409L ^ var0;
                              byte var27 = -1;
                              f = var36;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var23] = var50;
                           if (var2 < var5) {
                              continue label40;
                           }

                           var4 = "Á\u0094j¢\u0085\u001c,\u001bÉ×j-\u0014\u001e½u";
                           var5 = "Á\u0094j¢\u0085\u001c,\u001bÉ×j-\u0014\u001e½u".length();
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
         int var3 = (var0 ^ var2 ^ -14523) & 65535;
         if (c[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 79;
               case 1 -> 88;
               case 2 -> 6;
               case 3 -> 198;
               case 4 -> 95;
               case 5 -> 25;
               case 6 -> 148;
               case 7 -> 229;
               case 8 -> 57;
               case 9 -> 110;
               case 10 -> 133;
               case 11 -> 49;
               case 12 -> 191;
               case 13 -> 232;
               case 14 -> 218;
               case 15 -> 29;
               case 16 -> 145;
               case 17 -> 187;
               case 18 -> 207;
               case 19 -> 109;
               case 20 -> 9;
               case 21 -> 181;
               case 22 -> 38;
               case 23 -> 246;
               case 24 -> 253;
               case 25 -> 75;
               case 26 -> 106;
               case 27 -> 70;
               case 28 -> 41;
               case 29 -> 250;
               case 30 -> 14;
               case 31 -> 129;
               case 32 -> 136;
               case 33 -> 127;
               case 34 -> 98;
               case 35 -> 143;
               case 36 -> 92;
               case 37 -> 80;
               case 38 -> 43;
               case 39 -> 149;
               case 40 -> 55;
               case 41 -> 139;
               case 42 -> 134;
               case 43 -> 18;
               case 44 -> 50;
               case 45 -> 23;
               case 46 -> 172;
               case 47 -> 176;
               case 48 -> 52;
               case 49 -> 213;
               case 50 -> 192;
               case 51 -> 40;
               case 52 -> 74;
               case 53 -> 203;
               case 54 -> 42;
               case 55 -> 16;
               case 56 -> 243;
               case 57 -> 67;
               case 58 -> 225;
               case 59 -> 175;
               case 60 -> 144;
               case 61 -> 194;
               case 62 -> 85;
               case 63 -> 56;
               case 64 -> 235;
               case 65 -> 7;
               case 66 -> 171;
               case 67 -> 228;
               case 68 -> 87;
               case 69 -> 24;
               case 70 -> 245;
               case 71 -> 65;
               case 72 -> 216;
               case 73 -> 101;
               case 74 -> 165;
               case 75 -> 210;
               case 76 -> 115;
               case 77 -> 48;
               case 78 -> 97;
               case 79 -> 152;
               case 80 -> 224;
               case 81 -> 166;
               case 82 -> 128;
               case 83 -> 86;
               case 84 -> 150;
               case 85 -> 193;
               case 86 -> 31;
               case 87 -> 20;
               case 88 -> 107;
               case 89 -> 64;
               case 90 -> 36;
               case 91 -> 244;
               case 92 -> 167;
               case 93 -> 121;
               case 94 -> 177;
               case 95 -> 206;
               case 96 -> 212;
               case 97 -> 135;
               case 98 -> 63;
               case 99 -> 137;
               case 100 -> 113;
               case 101 -> 27;
               case 102 -> 255;
               case 103 -> 37;
               case 104 -> 190;
               case 105 -> 117;
               case 106 -> 221;
               case 107 -> 251;
               case 108 -> 230;
               case 109 -> 138;
               case 110 -> 159;
               case 111 -> 123;
               case 112 -> 116;
               case 113 -> 234;
               case 114 -> 89;
               case 115 -> 188;
               case 116 -> 239;
               case 117 -> 182;
               case 118 -> 35;
               case 119 -> 60;
               case 120 -> 155;
               case 121 -> 162;
               case 122 -> 119;
               case 123 -> 91;
               case 124 -> 30;
               case 125 -> 3;
               case 126 -> 51;
               case 127 -> 140;
               case 128 -> 93;
               case 129 -> 157;
               case 130 -> 247;
               case 131 -> 102;
               case 132 -> 10;
               case 133 -> 237;
               case 134 -> 208;
               case 135 -> 200;
               case 136 -> 71;
               case 137 -> 17;
               case 138 -> 254;
               case 139 -> 168;
               case 140 -> 183;
               case 141 -> 12;
               case 142 -> 39;
               case 143 -> 13;
               case 144 -> 94;
               case 145 -> 196;
               case 146 -> 66;
               case 147 -> 219;
               case 148 -> 204;
               case 149 -> 84;
               case 150 -> 174;
               case 151 -> 248;
               case 152 -> 21;
               case 153 -> 114;
               case 154 -> 83;
               case 155 -> 226;
               case 156 -> 73;
               case 157 -> 68;
               case 158 -> 202;
               case 159 -> 156;
               case 160 -> 169;
               case 161 -> 11;
               case 162 -> 82;
               case 163 -> 185;
               case 164 -> 118;
               case 165 -> 220;
               case 166 -> 69;
               case 167 -> 111;
               case 168 -> 8;
               case 169 -> 197;
               case 170 -> 5;
               case 171 -> 215;
               case 172 -> 160;
               case 173 -> 142;
               case 174 -> 99;
               case 175 -> 238;
               case 176 -> 61;
               case 177 -> 209;
               case 178 -> 0;
               case 179 -> 186;
               case 180 -> 104;
               case 181 -> 72;
               case 182 -> 130;
               case 183 -> 241;
               case 184 -> 201;
               case 185 -> 214;
               case 186 -> 163;
               case 187 -> 242;
               case 188 -> 26;
               case 189 -> 1;
               case 190 -> 146;
               case 191 -> 173;
               case 192 -> 47;
               case 193 -> 180;
               case 194 -> 105;
               case 195 -> 44;
               case 196 -> 124;
               case 197 -> 58;
               case 198 -> 211;
               case 199 -> 2;
               case 200 -> 45;
               case 201 -> 141;
               case 202 -> 154;
               case 203 -> 178;
               case 204 -> 231;
               case 205 -> 199;
               case 206 -> 236;
               case 207 -> 132;
               case 208 -> 125;
               case 209 -> 81;
               case 210 -> 184;
               case 211 -> 112;
               case 212 -> 122;
               case 213 -> 249;
               case 214 -> 19;
               case 215 -> 189;
               case 216 -> 22;
               case 217 -> 103;
               case 218 -> 120;
               case 219 -> 15;
               case 220 -> 161;
               case 221 -> 233;
               case 222 -> 151;
               case 223 -> 54;
               case 224 -> 33;
               case 225 -> 252;
               case 226 -> 32;
               case 227 -> 222;
               case 228 -> 147;
               case 229 -> 53;
               case 230 -> 77;
               case 231 -> 195;
               case 232 -> 170;
               case 233 -> 4;
               case 234 -> 108;
               case 235 -> 179;
               case 236 -> 131;
               case 237 -> 126;
               case 238 -> 46;
               case 239 -> 78;
               case 240 -> 96;
               case 241 -> 227;
               case 242 -> 100;
               case 243 -> 223;
               case 244 -> 28;
               case 245 -> 217;
               case 246 -> 240;
               case 247 -> 34;
               case 248 -> 205;
               case 249 -> 59;
               case 250 -> 153;
               case 251 -> 62;
               case 252 -> 158;
               case 253 -> 76;
               case 254 -> 164;
               default -> 90;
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
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 22039;
         if (e[var3] == null) {
            e[var3] = (int)(d[var3] ^ var1);
         }

         return e[var3];
      }
   }

   static final class n {
      final Matrix4f n = new Matrix4f();
      final Matrix4f w = new Matrix4f();
      final Vector3f L = new Vector3f(1.0F, 0.0F, 0.0F);
      final Vector3f e = new Vector3f(0.0F, 1.0F, 0.0F);
      float V;
      float r = 0.6F;
      float Z = 1.0F;
      float B = 500.0F;
      TrailStyle g = TrailStyle.q;
      final int[] K = new int[3];
      float m = 12.0F;
      float H = 70.0F;
      float b = 0.7F;
      float T = 1.2F;
   }
}
