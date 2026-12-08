package dev.purxiy.features.knife;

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
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

public final class KnifePipeline {
   public static final int T;
   private static final int f;
   private static final int o;
   private static final RenderPipeline u;
   private static final KnifePipeline.q[] l;
   private static String J;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

   private KnifePipeline() {
   }

   public static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, KnifeHelper_V var1, class_2960 var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      draw(var0, 0, var1, var2, var3, var4, var5, var6, 0.38F, var7, var8, var9);
   }

   public static void draw(
      dev.purxiy.gfx.GfxAlphaDepth var0, int var1, KnifeHelper_V var2, class_2960 var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      long var12 = 102747219823828L;
      long var14 = var12 ^ 110650866676203L;
      long var16 = var12 ^ 83293016488430L;
      if (var2.vertexCount() != 0 && !(var10 <= 0.0F) && !(var11 <= 0.0F) && !(var6 <= 0.0F) && !(var0.alpha() <= 0.0F)) {
         if (var1 >= 0 && var1 < 9) {
            try {
               GpuDevice var18 = RenderSystem.getDevice();
               if (!var18.precompilePipeline(u).isValid()) {
                  return;
               }

               float var19 = (float)Math.hypot((double)var0.transform().m00(), (double)var0.transform().m01());
               float var20 = (float)Math.hypot((double)var0.transform().m10(), (double)var0.transform().m11());
               float var21 = (float)Math.min(4096, var18.getMaxTextureSize());
               float var22 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var19, var20)), Math.min(var21 / var10, var21 / var11));
               int var23 = Math.max(1, Math.round(var10 * var22));
               int var24 = Math.max(1, Math.round(var11 * var22));
               if (l[var1] == null) {
                  l[var1] = new KnifePipeline.q();
               }

               KnifePipeline.q var25 = l[var1];
               J(var25, var18, var23, var24, var2.vertexCount() * f, var14);
               CommandEncoder var26 = var18.createCommandEncoder();
               if (var25.i != var2) {
                  ByteBuffer var27 = var25.p;
                  var27.clear();

                  for (int var28 = 0; var28 < var2.vertexCount(); var28++) {
                     int var29 = var2.color(var28);
                     var27.putFloat(var2.x(var28)).putFloat(var2.y(var28)).putFloat(var2.z(var28));
                     var27.putFloat(var2.u(var28)).putFloat(var2.v(var28));
                     var27.put((byte)(var29 >> 16)).put((byte)(var29 >> 8)).put((byte)var29).put((byte)Math.round(var2.metal(var28) * 255.0F));
                     var27.put((byte)Math.round(var2.nx(var28) * 127.0F));
                     var27.put((byte)Math.round(var2.ny(var28) * 127.0F));
                     var27.put((byte)Math.round(var2.nz(var28) * 127.0F)).put((byte)0);
                  }

                  var27.flip();
                  var26.writeToBuffer(var25.U.slice(0L, (long)var27.remaining()), var27);
                  var25.i = var2;
               }

               float var38 = Math.clamp(var8, -0.95F, 0.95F);
               float var39 = (float)Math.sqrt((double)(1.0F - var38 * var38));
               Std140Builder var40 = Std140Builder.intoBuffer(var25.m.clear())
                  .putVec4((float)Math.cos((double)var7), (float)Math.sin((double)var7), var39, var38)
                  .putVec4(2.0F * var6 / var10, 2.0F * var6 / var11, var9, 0.03125F);
               var26.writeToBuffer(var25.j.slice(), var40.get());
               GpuTextureView var30 = class_310.method_1551().method_1531().method_4619(var3).method_71659();
               GpuBuffer var31 = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
               RenderPass var32 = var26.createRenderPass(() -> {
                  int var10000x = 1725798690 - 14871;
                  int var10001x = 1725798690 - 19179;
                  int var10002x = (int)var16;
                  return "Purxiy knife collection depth preview";
               }, var25.N.method_71639(), OptionalInt.of(0), var25.N.method_71640(), OptionalDouble.of(1.0));

               try {
                  var32.setPipeline(u);
                  int var41 = 1282782090 - 3227;
                  int var45 = 1282782090 + 13944;
                  int var49 = (int)var12;
                  var32.setUniform("KnifePreview", var25.j);
                  var41 = 1282782090 - 3234;
                  var45 = -1282782090 - -5531;
                  var49 = (int)var12;
                  var32.setUniform("PurxiyTheme", var31);
                  var41 = 1282782090 - 3241;
                  var45 = -1282782090 - -12897;
                  var49 = (int)var12;
                  var32.bindTexture("CamoSampler", var30, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                  var32.setVertexBuffer(0, var25.U);
                  var41 = -1282782090 + -13231;
                  var45 = (int)var12;
                  var32.draw(0, var2.vertexCount());
                  KnifeSounds3.metric("drawn");
               } catch (Throwable var36) {
                  if (var32 != null) {
                     try {
                        var32.close();
                     } catch (Throwable var35) {
                        var36.addSuppressed(var35);
                     }
                  }

                  throw var36;
               }

               if (var32 != null) {
                  var32.close();
               }

               var0.image(
                  var25.N.method_71639(),
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  true,
                  var4 - var10 / 2.0F,
                  var5 - var11 / 2.0F,
                  var10,
                  var11,
                  0.0F,
                  1.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  -1
               );
               J = null;
            } catch (RuntimeException var37) {
               if (!var37.toString().equals(J)) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy knife collection preview could not render", var37);
               }

               J = var37.toString();
            }
         }
      }
   }

   private static void J(KnifePipeline.q var0, GpuDevice var1, int var2, int var3, int var4, long var5) {
      int var0x = 0;
      int var2x = 0;
      long var10001 = var5 ^ 79319145867194L;
      int var7 = (int)((var5 ^ 79319145867194L) >>> 48);
      int var8 = (int)((var5 ^ 79319145867194L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var5 ^ 94159718816542L;
      boolean var12 = false;
      if (var0.N == null) {
         var0.N = new class_6367("Purxiy knife collection supersampled preview", var2, var3, true);
      } else if (var0.N.field_1482 != var2 || var0.N.field_1481 != var3) {
         var0.N.method_1234(var2, var3);
      }

      KnifePipeline.q var10000 = var0;
      if (true) {
         if (var0.j == null) {
            Supplier var10002 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10000x = -512221560 + -4720;
               int var10001x = -512221560 - -24121;
               int var10002x = (int)var10;
               return "Purxiy knife collection camera";
            });
            short var19 = 10991;
            long var21 = 3962723432624994508L ^ var5;
            var0.j = var1.createBuffer(var10002, 136, e);
            short var15 = 15662;
            long var17 = 7218350564970082063L ^ var5;
            var0.m = MemoryUtil.memAlloc(32);
         }

         var10000 = var0;
      }

      label47: {
         if (true) {
            if (var10000.p == null) {
               break label47;
            }

            var10000 = var0;
         }

         if (var10000.p.capacity() >= var4) {
            return;
         }
      }

      short var14 = 17207;
      var10001 = 4598195808164139283L ^ var5;
      int var13 = 65536;

      while (var13 < var4) {
         var13 <<= 1;
         if (false) {
            break;
         }
      }

      var0.p = var0.p == null ? MemoryUtil.memAlloc(var13) : MemoryUtil.memRealloc(var0.p, var13);
      if (var0.U != null) {
         var0.U.close();
      }

      Supplier var18 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
         long var3x = (long)var0x << 48 | (long)var8 << 32 >>> 16 | (long)var2x << 48 >>> 48;
         return a(1215149970 - (char)-14625, 1215018900 + (char)-13129, (int)var3x);
      });
      short var20 = 29778;
      long var22 = 2094817793376478834L ^ var5;
      var0.U = var1.createBuffer(var18, 40, (long)var13);
      var0.i = null;
   }

   public static void close() {
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(u);

      for (int var0 = 0; var0 < 9; var0++) {
         KnifePipeline.q var1 = l[var0];
         if (var1 != null) {
            if (var1.N != null) {
               var1.N.method_1238();
            }

            if (var1.U != null) {
               var1.U.close();
            }

            if (var1.j != null) {
               var1.j.close();
            }

            if (var1.p != null) {
               MemoryUtil.memFree(var1.p);
            }

            if (var1.m != null) {
               MemoryUtil.memFree(var1.m);
            }

            l[var0] = null;
         }
      }

      J = null;
   }
   static {
      long var13 = 3315071050231L;
      String[] var11 = new String[15];
      int var9 = 0;
      String var8 = "\u001aÑ>}ÅåM!8\u0004ñ\u000bÔMçîþ\u0097*oÔÍl\u0016¶ÿã»ÿ~ÑN\u008bP°ôz\u001e\u001aG¾\u0096\fÛýè\u001c»öd\u0018H¤Ì\tîu}\u001e\u008cÈzG\u009a\t@5Ï\u0093îëv\u00adÔµ%_ðøØÛ¼¾\n \u0015´\u0012µI]w~\u000fÜõ\\\u008b\u009cè1Í\u0017¥TS¤Y\u001eÈÂdV,\t:2\u0081\u0082\u0097\u0095oÅ¹\u0018\u0087 ûï!(Å\u0016¬\u0005 ·\u008dCq¬19¡A!\u0084!*\u0001\u0091\u0083\u0001úÃ^\u0005Å\u0012\u009c\rÕ#8o\u0002\"¸^\u0087ã\u009fÆ\u0019EÅþ\u0012Õ\u0015ü \u001d\u000f¦.,ß\u0015ÓÍÀS\u0085\u008cæ\f\u0099ôC>Ø\u0094\u0001\rW:Rå\u000bcá\u007fú+øÔ\u0081\u001c\u0003J0jÅ^~\u000fh$\u0090óFÞxø\u0004ôÞK:zS\u0088_\u0006rv\u0089|Ú\u008f»ùûT\u009dQý¨Eör M<Õîr\u008a}\u0005J%û\u008aÍ\u001eG\u001cûE»\u000f²|!Û\u0084Ë³r\u009d\u0010fãßh<8\u0090\u009e·\u0007=iµ¸";
      int var10 = "\u001aÑ>}ÅåM!8\u0004ñ\u000bÔMçîþ\u0097*oÔÍl\u0016¶ÿã»ÿ~ÑN\u008bP°ôz\u001e\u001aG¾\u0096\fÛýè\u001c»öd\u0018H¤Ì\tîu}\u001e\u008cÈzG\u009a\t@5Ï\u0093îëv\u00adÔµ%_ðøØÛ¼¾\n \u0015´\u0012µI]w~\u000fÜõ\\\u008b\u009cè1Í\u0017¥TS¤Y\u001eÈÂdV,\t:2\u0081\u0082\u0097\u0095oÅ¹\u0018\u0087 ûï!(Å\u0016¬\u0005 ·\u008dCq¬19¡A!\u0084!*\u0001\u0091\u0083\u0001úÃ^\u0005Å\u0012\u009c\rÕ#8o\u0002\"¸^\u0087ã\u009fÆ\u0019EÅþ\u0012Õ\u0015ü \u001d\u000f¦.,ß\u0015ÓÍÀS\u0085\u008cæ\f\u0099ôC>Ø\u0094\u0001\rW:Rå\u000bcá\u007fú+øÔ\u0081\u001c\u0003J0jÅ^~\u000fh$\u0090óFÞxø\u0004ôÞK:zS\u0088_\u0006rv\u0089|Ú\u008f»ùûT\u009dQý¨Eör M<Õîr\u008a}\u0005J%û\u008aÍ\u001eG\u001cûE»\u000f²|!Û\u0084Ë³r\u009d\u0010fãßh<8\u0090\u009e·\u0007=iµ¸"
         .length();
      char var7 = 11;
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
                     case 0 -> 40;
                     case 1 -> 80;
                     case 2 -> 62;
                     case 3 -> 111;
                     case 4 -> 86;
                     case 5 -> 68;
                     default -> 107;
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
                     b = new String[15];
                     long[] var4 = new long[6];
                     int var1 = 0;
                     String var2 = "Å´\u0087_ªùóç*«ÉT¨îº\u0092Gu\u0011Nó\u000bd\u008cR\u009c\u001cY0\u0096î\\";
                     int var3 = "Å´\u0087_ªùóç*«ÉT¨îº\u0092Gu\u0011Nó\u000bd\u008cR\u009c\u001cY0\u0096î\\".length();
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
                                    c = var4;
                                    d = new Integer[6];
                                    short var20 = 8342;
                                    o = 32;
                                    short var21 = 9205;
                                    T = 9;
                                    long var58 = 3315071050199L ^ var13;
                                    int var41 = -1;
                                    e = var58;
                                    f = class_290.field_1577.getVertexSize();
                                    Builder var22 = RenderPipeline.builder(new Snippet[0]);
                                    var41 = 643684770 + 29214;
                                    int var59 = 643684770 + (char)-25434;
                                    int var77 = (int)var13;
                                    Builder var23 = var22.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/knife_preview"));
                                    var41 = 643684770 + 29218;
                                    int var60 = -643684770 + -((char)-31681);
                                    int var78 = (int)var13;
                                    Builder var24 = var23.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/knife_preview"));
                                    var41 = 643684770 + 29219;
                                    int var61 = 643684770 + 24091;
                                    int var79 = (int)var13;
                                    Builder var25 = var24.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/knife_preview"));
                                    var41 = 643684770 + 29224;
                                    int var62 = 643684770 + 12875;
                                    int var80 = (int)var13;
                                    Builder var26 = var25.withUniform("KnifePreview", class_10789.field_60031);
                                    var41 = 643684770 + 29229;
                                    int var63 = -643684770 + -30060;
                                    int var81 = (int)var13;
                                    Builder var27 = var26.withUniform("PurxiyTheme", class_10789.field_60031);
                                    var41 = 643684770 + 29217;
                                    int var64 = 643684770 + 15390;
                                    int var82 = (int)var13;
                                    u = var27.withSampler("CamoSampler")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    l = new KnifePipeline.q[9];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var36] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "Ýs(@×Jm\u0011[·Z¾*à\u008dÛ";
                                 var3 = "Ýs(@×Jm\u0011[·Z¾*à\u008dÛ".length();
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

                  var8 = "\u0003âs\u009aªôä\u0000\u001a3\u008a\f\u0017º\u0092÷â\u00adF*¿ÞOy";
                  var10 = "\u0003âs\u009aªôä\u0000\u001a3\u008a\f\u0017º\u0092÷â\u00adF*¿ÞOy".length();
                  var7 = 11;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -21963) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 110;
            case 1 -> 92;
            case 2 -> 163;
            case 3 -> 133;
            case 4 -> 236;
            case 5 -> 48;
            case 6 -> 44;
            case 7 -> 55;
            case 8 -> 232;
            case 9 -> 139;
            case 10 -> 9;
            case 11 -> 244;
            case 12 -> 100;
            case 13 -> 74;
            case 14 -> 226;
            case 15 -> 217;
            case 16 -> 109;
            case 17 -> 50;
            case 18 -> 20;
            case 19 -> 157;
            case 20 -> 24;
            case 21 -> 81;
            case 22 -> 243;
            case 23 -> 6;
            case 24 -> 70;
            case 25 -> 246;
            case 26 -> 155;
            case 27 -> 149;
            case 28 -> 25;
            case 29 -> 195;
            case 30 -> 78;
            case 31 -> 141;
            case 32 -> 115;
            case 33 -> 186;
            case 34 -> 158;
            case 35 -> 34;
            case 36 -> 62;
            case 37 -> 154;
            case 38 -> 165;
            case 39 -> 242;
            case 40 -> 192;
            case 41 -> 53;
            case 42 -> 250;
            case 43 -> 138;
            case 44 -> 82;
            case 45 -> 60;
            case 46 -> 72;
            case 47 -> 241;
            case 48 -> 228;
            case 49 -> 211;
            case 50 -> 146;
            case 51 -> 240;
            case 52 -> 23;
            case 53 -> 77;
            case 54 -> 248;
            case 55 -> 160;
            case 56 -> 29;
            case 57 -> 145;
            case 58 -> 3;
            case 59 -> 184;
            case 60 -> 105;
            case 61 -> 219;
            case 62 -> 135;
            case 63 -> 98;
            case 64 -> 150;
            case 65 -> 108;
            case 66 -> 79;
            case 67 -> 140;
            case 68 -> 187;
            case 69 -> 143;
            case 70 -> 134;
            case 71 -> 41;
            case 72 -> 65;
            case 73 -> 130;
            case 74 -> 183;
            case 75 -> 170;
            case 76 -> 180;
            case 77 -> 206;
            case 78 -> 253;
            case 79 -> 200;
            case 80 -> 126;
            case 81 -> 27;
            case 82 -> 147;
            case 83 -> 207;
            case 84 -> 171;
            case 85 -> 201;
            case 86 -> 215;
            case 87 -> 185;
            case 88 -> 18;
            case 89 -> 112;
            case 90 -> 97;
            case 91 -> 10;
            case 92 -> 91;
            case 93 -> 5;
            case 94 -> 85;
            case 95 -> 38;
            case 96 -> 103;
            case 97 -> 1;
            case 98 -> 13;
            case 99 -> 159;
            case 100 -> 218;
            case 101 -> 21;
            case 102 -> 205;
            case 103 -> 2;
            case 104 -> 61;
            case 105 -> 142;
            case 106 -> 254;
            case 107 -> 71;
            case 108 -> 144;
            case 109 -> 4;
            case 110 -> 190;
            case 111 -> 161;
            case 112 -> 223;
            case 113 -> 125;
            case 114 -> 42;
            case 115 -> 39;
            case 116 -> 197;
            case 117 -> 148;
            case 118 -> 66;
            case 119 -> 230;
            case 120 -> 210;
            case 121 -> 49;
            case 122 -> 151;
            case 123 -> 51;
            case 124 -> 231;
            case 125 -> 203;
            case 126 -> 30;
            case 127 -> 26;
            case 128 -> 167;
            case 129 -> 252;
            case 130 -> 45;
            case 131 -> 249;
            case 132 -> 107;
            case 133 -> 132;
            case 134 -> 37;
            case 135 -> 117;
            case 136 -> 52;
            case 137 -> 222;
            case 138 -> 118;
            case 139 -> 16;
            case 140 -> 75;
            case 141 -> 204;
            case 142 -> 127;
            case 143 -> 99;
            case 144 -> 175;
            case 145 -> 35;
            case 146 -> 101;
            case 147 -> 11;
            case 148 -> 89;
            case 149 -> 104;
            case 150 -> 68;
            case 151 -> 80;
            case 152 -> 114;
            case 153 -> 95;
            case 154 -> 153;
            case 155 -> 122;
            case 156 -> 54;
            case 157 -> 58;
            case 158 -> 209;
            case 159 -> 169;
            case 160 -> 73;
            case 161 -> 179;
            case 162 -> 106;
            case 163 -> 181;
            case 164 -> 221;
            case 165 -> 235;
            case 166 -> 33;
            case 167 -> 189;
            case 168 -> 64;
            case 169 -> 76;
            case 170 -> 182;
            case 171 -> 220;
            case 172 -> 57;
            case 173 -> 174;
            case 174 -> 166;
            case 175 -> 194;
            case 176 -> 83;
            case 177 -> 32;
            case 178 -> 176;
            case 179 -> 43;
            case 180 -> 17;
            case 181 -> 87;
            case 182 -> 86;
            case 183 -> 225;
            case 184 -> 208;
            case 185 -> 129;
            case 186 -> 69;
            case 187 -> 193;
            case 188 -> 212;
            case 189 -> 47;
            case 190 -> 12;
            case 191 -> 227;
            case 192 -> 0;
            case 193 -> 196;
            case 194 -> 63;
            case 195 -> 15;
            case 196 -> 214;
            case 197 -> 19;
            case 198 -> 229;
            case 199 -> 238;
            case 200 -> 152;
            case 201 -> 59;
            case 202 -> 131;
            case 203 -> 102;
            case 204 -> 84;
            case 205 -> 198;
            case 206 -> 202;
            case 207 -> 90;
            case 208 -> 233;
            case 209 -> 245;
            case 210 -> 234;
            case 211 -> 164;
            case 212 -> 113;
            case 213 -> 128;
            case 214 -> 177;
            case 215 -> 224;
            case 216 -> 247;
            case 217 -> 14;
            case 218 -> 7;
            case 219 -> 119;
            case 220 -> 137;
            case 221 -> 213;
            case 222 -> 121;
            case 223 -> 67;
            case 224 -> 136;
            case 225 -> 46;
            case 226 -> 36;
            case 227 -> 22;
            case 228 -> 88;
            case 229 -> 8;
            case 230 -> 40;
            case 231 -> 93;
            case 232 -> 255;
            case 233 -> 168;
            case 234 -> 156;
            case 235 -> 188;
            case 236 -> 28;
            case 237 -> 237;
            case 238 -> 123;
            case 239 -> 191;
            case 240 -> 251;
            case 241 -> 239;
            case 242 -> 31;
            case 243 -> 199;
            case 244 -> 178;
            case 245 -> 94;
            case 246 -> 116;
            case 247 -> 96;
            case 248 -> 56;
            case 249 -> 111;
            case 250 -> 124;
            case 251 -> 162;
            case 252 -> 120;
            case 253 -> 172;
            case 254 -> 173;
            default -> 216;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12062;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static final class q {
      class_6367 N;
      GpuBuffer U;
      GpuBuffer j;
      ByteBuffer p;
      ByteBuffer m;
      KnifeHelper_V i;
   }
}
