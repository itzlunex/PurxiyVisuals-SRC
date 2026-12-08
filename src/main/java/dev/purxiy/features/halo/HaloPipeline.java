package dev.purxiy.features.halo;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

final class HaloPipeline {
   private static final RenderPipeline T;
   private static final RenderPipeline d;
   @Nullable
   private static GpuBuffer y;
   @Nullable
   private static GpuBuffer C;
   @Nullable
   private static ByteBuffer w;
   @Nullable
   private static String p;
   private static boolean r;
   @Nullable
   private static GpuQuery g;
   private static double l;
   private static int f;
   private final HaloISO88591 E = new HaloISO88591();
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private static RenderPipeline Y(long var0, String var2, boolean var3) {
      Builder var10001 = RenderPipeline.builder(new Snippet[0]);
      var10001 = var10001.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var2));
      var10001 = var10001.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/halo"));
      var10001 = var10001.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/halo"));
      Builder var4 = var10001.withUniform("PurxiyHalo", class_10789.field_60031)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var0 > 1L) {
         if (var3) {
            int var8 = -922208520 - -22259;
            var4.withShaderDefine("HALO_PREVIEW");
         } else {
            int var9 = -922208520 - -22268;
            Builder var10000 = var4.withUniform("Fog", class_10789.field_60031);
            int var10 = -922208520 - -22266;
            var10000.withSampler("DepthSampler");
         }
      }

      return var4.build();
   }

   private static boolean z(boolean var0, long var1) {
      return RenderSystem.getDevice().precompilePipeline(var0 ? d : T).isValid();
   }

   private static ByteBuffer v(long var0, short var2) {
      long var3 = var0 << 16 | (long)var2 << 48 >>> 48;
      boolean var5 = false;
      if (w == null) {
         w = MemoryUtil.memAlloc(a(28580, 5069721978964581184L ^ var3));
      }

      return w.clear();
   }

   void drawWorld(HaloISO885915 var1, HaloISO88591.Inner_k var2, GpuBufferSlice var3) {
      long var4 = 104775348508810L;
      long var6 = var4 ^ 24222858351319L;
      long var8 = (var4 ^ 135714889112192L) >>> 32;
      int var10 = (int)((var4 ^ 135714889112192L) << 32 >>> 32);
      long var11 = (var4 ^ 7106786919204L) >>> 16;
      int var13 = (int)((var4 ^ 7106786919204L) << 48 >>> 48);
      long var14 = var4 ^ 89153141805730L;
      long var16 = var4 ^ 109223109171410L;
      long var18 = var4 ^ 75242018774934L;
      class_310 var20 = class_310.method_1551();
      class_276 var21 = var20.method_1522();
      GpuTextureView var22 = var21.method_71639();
      GpuTextureView var23 = var21.method_71640();
      if (var22 != null && var23 != null && z(false, var16)) {
         var2.Y = var21.field_1482;
         var2.c = var21.field_1481;
         var2.R = true;
         if (this.E.project(var1, var2)) {
            try {
               if (y == null) {
                  y = RenderSystem.getDevice().createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     int var10000x = 1001636940 - 14276;
                     int var10001x = -1001636940 - -6661;
                     int var10002x = (int)var6;
                     return "Purxiy halo";
                  }), 136, 15984L);
               }

               ByteBuffer var24 = this.E.pack(var2, v(var11, (short)var13));
               CommandEncoder var25 = RenderSystem.getDevice().createCommandEncoder();
               var25.writeToBuffer(y.slice(0L, (long)var24.remaining()), var24);
               GpuQuery var26 = r ? F(var8, var25, var10) : null;

               try {
                  RenderPass var27 = var25.createRenderPass(() -> {
                     int var10000x = 2083881930 - (char)-2350;
                     int var10001x = 2083881930 - (char)-17643;
                     int var10002x = (int)var14;
                     return "Purxiy halo";
                  }, var22, OptionalInt.empty());

                  try {
                     var27.setPipeline(T);
                     RenderSystem.bindDefaultUniforms(var27);
                     var27.setUniform("Fog", var3);
                     var27.setUniform("PurxiyHalo", y);
                     var27.bindTexture("DepthSampler", var23, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     var27.draw(0, 6);
                     HaloDrawn.metric("drawn");
                  } catch (Throwable var36) {
                     if (var27 != null) {
                        try {
                           var27.close();
                        } catch (Throwable var35) {
                           var36.addSuppressed(var35);
                        }
                     }

                     throw var36;
                  }

                  if (var27 != null) {
                     var27.close();
                  }
               } finally {
                  if (var26 != null) {
                     var25.timerQueryEnd(var26);
                     g = var26;
                  }
               }

               p = null;
            } catch (RuntimeException var38) {
               O(var18, var38);
            }
         }
      }
   }

   void drawPreview(HaloISO885915 var1, HaloISO88591.Inner_k var2, class_6367 var3) {
      int var0 = 0;
      long var4 = 84617954258800L;
      int var6 = (int)((var4 ^ 131217460448910L) >>> 48);
      long var7 = (var4 ^ 131217460448910L) << 16 >>> 16;
      long var9 = var4 ^ 38368141097732L;
      long var11 = (var4 ^ 23956857140446L) >>> 16;
      int var13 = (int)((var4 ^ 23956857140446L) << 48 >>> 48);
      long var14 = var4 ^ 124146883800872L;
      long var16 = var4 ^ 96559114627180L;
      GpuTextureView var18 = var3.method_71639();
      if (var18 != null && z(true, var14)) {
         var2.Y = var3.field_1482;
         var2.c = var3.field_1481;
         var2.R = false;

         try {
            if (C == null) {
               C = RenderSystem.getDevice().createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = -529522800 - -((char)-3286);
                  int var10001x = 529391730 + (char)-10852;
                  int var10002x = (int)var9;
                  return "Purxiy halo preview";
               }), 136, 15984L);
            }

            boolean var19 = this.E.project(var1, var2);
            CommandEncoder var20 = RenderSystem.getDevice().createCommandEncoder();
            if (var19) {
               ByteBuffer var21 = this.E.pack(var2, v(var11, (short)var13));
               var20.writeToBuffer(C.slice(0L, (long)var21.remaining()), var21);
            }

            RenderPass var27 = var20.createRenderPass(() -> {
               long var3x = (long)var0 << 48 | var7 << 16 >>> 16;
               return a(-721147140 - -((char)-17368), -721147140 - -((char)-11146), (int)var3x);
            }, var18, OptionalInt.of(0));

            try {
               if (var19) {
                  var27.setPipeline(d);
                  var27.setUniform("PurxiyHalo", C);
                  var27.draw(0, 6);
                  HaloDrawn.metric("drawn");
               }
            } catch (Throwable var25) {
               if (var27 != null) {
                  try {
                     var27.close();
                  } catch (Throwable var24) {
                     var25.addSuppressed(var24);
                  }
               }

               throw var25;
            }

            if (var27 != null) {
               var27.close();
            }

            p = null;
         } catch (RuntimeException var26) {
            O(var16, var26);
         }
      }
   }

   String stats() {
      return this.E.stats();
   }

   private static void O(long var0, RuntimeException var2) {
      boolean var3 = false;
      String var4 = var2.toString();
      if (true) {
         if (var4.equals(p)) {
            return;
         }

         p = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy halo could not render", var2);
   }

   static void timing(boolean var0) {
      r = var0;
      l = 0.0;
      f = 0;
   }

   @Nullable
   private static GpuQuery F(long var0, CommandEncoder var2, int var3) {
      long var4 = var0 << 32 | (long)var3 << 32 >>> 32;
      boolean var6 = false;
      if (g != null) {
         int var10000;
         label31: {
            OptionalLong var7 = g.getValue();
            var10000 = 0;
            if (var3 > 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  g.close();
                  g = null;
                  l = l + (double)var7.getAsLong() / 1000000.0;
               }

               var10000 = f + 1;
               if (var3 <= 0) {
                  break label31;
               }

               f = var10000;
            }

            if (var10000 != a(31656, 3066490208189421289L ^ var4)) {
               return var2.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(2091615060 + (char)-32383, 2091615060 + (char)-8255, (int)var4),
                  String.format(Locale.ROOT, a(2091615060 + (char)-32401, -2091615060 + -((char)-9177), (int)var4), l / (double)f)
               );
            l = 0.0;
            var10000 = 0;
         }

         f = var10000;
      }

      return var2.timerQueryBegin();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (T != null) {
            MixinPipeline.release(T);
         }
      } catch (Exception var92) {
         var2++;
      } finally {
         ;
      }

      try {
         if (d != null) {
            MixinPipeline.release(d);
         }
      } catch (Exception var90) {
         var2++;
      } finally {
         ;
      }

      try {
         if (g != null) {
            g.close();
         }
      } catch (Exception var88) {
         var2++;
      } finally {
         g = null;
      }

      try {
         if (y != null) {
            y.close();
         }
      } catch (Exception var86) {
         var2++;
      } finally {
         y = null;
      }

      try {
         if (C != null) {
            C.close();
         }
      } catch (Exception var84) {
         var2++;
      } finally {
         C = null;
      }

      try {
         if (w != null) {
            MemoryUtil.memFree(w);
         }
      } catch (Exception var82) {
         var2++;
      } finally {
         w = null;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 139847839947246L;
      long var15 = var13 ^ 13563873350350L;
      String[] var11 = new String[22];
      int var9 = 0;
      String var8 = "v= \u001cÞÿ³Q]å\u0091ò²\u0004Ý¤ÝQ\u0007\u001b\u0003í\\ß\u0089Èr/HÓ©¬;p\u008e-\u009bÙz\u0002\u0094reÀÔ\u0005\u000f\u0003\u000bçN\u0004Í\u008evë\nhóãÅ¦ÄÔ?Ù\u0003 Æ½6\f\u001cýë\u0011VíðéÎ7\u0010¼{Ø\u00003x\f\u001bÈ:\u009aÜ\u0005]\u0005<\u0090\fdÔö?G<àCO\u0002ê\\\tý\u0005\u0004_\u001c8$\u009eÈ\fÇS\u0082ÏÉ\"1\u0080uz\u00adS\u0005âþ\u0013\u008cÎ\u000b+ÿ\u008bD«ô\u001d0\u0088É+\u0005x\u0082@\u0003¤\nâU²\u0011\u008c^\u0091lqi\t\u0088IªÖÉ\t\u009e¸\u009f\u0003«ÕZ\u000b×e\u0014\u0017X\u009ec}G`Ò\fê{\u0092Uc*¦Îð¿ÛK\fó\u0006µþ£[\u009eäóþ¿g\u001cé*Óþ £|Ú¤\u0094®ÜFÜ\"\u001b=º®n\u000eÿ'x®-a3\u0004ä\\è\u001e";
      int var10 = "v= \u001cÞÿ³Q]å\u0091ò²\u0004Ý¤ÝQ\u0007\u001b\u0003í\\ß\u0089Èr/HÓ©¬;p\u008e-\u009bÙz\u0002\u0094reÀÔ\u0005\u000f\u0003\u000bçN\u0004Í\u008evë\nhóãÅ¦ÄÔ?Ù\u0003 Æ½6\f\u001cýë\u0011VíðéÎ7\u0010¼{Ø\u00003x\f\u001bÈ:\u009aÜ\u0005]\u0005<\u0090\fdÔö?G<àCO\u0002ê\\\tý\u0005\u0004_\u001c8$\u009eÈ\fÇS\u0082ÏÉ\"1\u0080uz\u00adS\u0005âþ\u0013\u008cÎ\u000b+ÿ\u008bD«ô\u001d0\u0088É+\u0005x\u0082@\u0003¤\nâU²\u0011\u008c^\u0091lqi\t\u0088IªÖÉ\t\u009e¸\u009f\u0003«ÕZ\u000b×e\u0014\u0017X\u009ec}G`Ò\fê{\u0092Uc*¦Îð¿ÛK\fó\u0006µþ£[\u009eäóþ¿g\u001cé*Óþ £|Ú¤\u0094®ÜFÜ\"\u001b=º®n\u000eÿ'x®-a3\u0004ä\\è\u001e"
         .length();
      char var7 = 19;
      int var18 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var18, var18 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label56: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var34 = var21;
               int _vf_len_1 = var10003;
               char[] var44;
               int var10004;
               if (var10003 <= 1) {
                  var44 = var21;
                  var10004 = var12;
               } else {
                  var34 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var44 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                     case 0 -> 31;
                     case 1 -> 67;
                     case 2 -> 37;
                     case 3 -> 112;
                     case 4 -> 43;
                     case 5 -> 124;
                     default -> 105;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var44 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var44 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var51 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var51;
                  if ((var18 += var7) >= var10) {
                     a = var11;
                     b = new String[22];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "\u0006ï,.N&Íý5\u001a|1\u001a\u0011gp";
                     int var3 = "\u0006ï,.N&Íý5\u001a|1\u001a\u0011gp".length();
                     int var0 = 0;

                     do {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var55 = (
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
                        byte var52 = -1;
                        var4[var28] = var55;
                     } while (var0 < var3);

                     c = var4;
                     e = new Integer[2];
                     var10001 = -590208210 - -((char)-17399);
                     int var40 = 590208210 - (char)-21893;
                     int var53 = (int)var13;
                     T = Y(var15, "halo", false);
                     var10001 = -590208210 - -((char)-17418);
                     int var41 = -590208210 - -((char)-26024);
                     int var54 = (int)var13;
                     d = Y(var15, "halo_preview", true);
                     break label61;
                  }

                  var7 = var8.charAt(var18);
                  break;
               default:
                  var11[var9++] = var51;
                  if ((var18 += var7) < var10) {
                     var7 = var8.charAt(var18);
                     continue label61;
                  }

                  var8 = "ÀÁö\u0083\u0004\fè/6*ü\u000b\u001f;hCk\u00adÑ\t¯\\=²:\u0084Ä!z";
                  var10 = "ÀÁö\u0083\u0004\fè/6*ü\u000b\u001f;hCk\u00adÑ\t¯\\=²:\u0084Ä!z".length();
                  var7 = 19;
                  var18 = -1;
            }

            var10000 = var8.substring(++var18, var18 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 18138) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 209;
            case 1 -> 60;
            case 2 -> 85;
            case 3 -> 75;
            case 4 -> 68;
            case 5 -> 176;
            case 6 -> 210;
            case 7 -> 44;
            case 8 -> 187;
            case 9 -> 70;
            case 10 -> 158;
            case 11 -> 222;
            case 12 -> 4;
            case 13 -> 157;
            case 14 -> 10;
            case 15 -> 152;
            case 16 -> 92;
            case 17 -> 249;
            case 18 -> 84;
            case 19 -> 246;
            case 20 -> 98;
            case 21 -> 38;
            case 22 -> 27;
            case 23 -> 251;
            case 24 -> 43;
            case 25 -> 169;
            case 26 -> 21;
            case 27 -> 161;
            case 28 -> 105;
            case 29 -> 87;
            case 30 -> 20;
            case 31 -> 72;
            case 32 -> 183;
            case 33 -> 109;
            case 34 -> 138;
            case 35 -> 163;
            case 36 -> 55;
            case 37 -> 0;
            case 38 -> 179;
            case 39 -> 23;
            case 40 -> 241;
            case 41 -> 193;
            case 42 -> 28;
            case 43 -> 118;
            case 44 -> 225;
            case 45 -> 14;
            case 46 -> 136;
            case 47 -> 63;
            case 48 -> 112;
            case 49 -> 100;
            case 50 -> 247;
            case 51 -> 145;
            case 52 -> 57;
            case 53 -> 202;
            case 54 -> 196;
            case 55 -> 148;
            case 56 -> 37;
            case 57 -> 170;
            case 58 -> 253;
            case 59 -> 227;
            case 60 -> 189;
            case 61 -> 156;
            case 62 -> 94;
            case 63 -> 159;
            case 64 -> 140;
            case 65 -> 88;
            case 66 -> 39;
            case 67 -> 78;
            case 68 -> 127;
            case 69 -> 7;
            case 70 -> 129;
            case 71 -> 195;
            case 72 -> 231;
            case 73 -> 243;
            case 74 -> 248;
            case 75 -> 228;
            case 76 -> 173;
            case 77 -> 101;
            case 78 -> 8;
            case 79 -> 86;
            case 80 -> 190;
            case 81 -> 32;
            case 82 -> 54;
            case 83 -> 153;
            case 84 -> 113;
            case 85 -> 141;
            case 86 -> 217;
            case 87 -> 5;
            case 88 -> 103;
            case 89 -> 133;
            case 90 -> 89;
            case 91 -> 191;
            case 92 -> 254;
            case 93 -> 104;
            case 94 -> 73;
            case 95 -> 238;
            case 96 -> 36;
            case 97 -> 199;
            case 98 -> 61;
            case 99 -> 204;
            case 100 -> 171;
            case 101 -> 147;
            case 102 -> 188;
            case 103 -> 15;
            case 104 -> 58;
            case 105 -> 83;
            case 106 -> 154;
            case 107 -> 45;
            case 108 -> 207;
            case 109 -> 223;
            case 110 -> 47;
            case 111 -> 201;
            case 112 -> 198;
            case 113 -> 116;
            case 114 -> 48;
            case 115 -> 9;
            case 116 -> 22;
            case 117 -> 234;
            case 118 -> 218;
            case 119 -> 49;
            case 120 -> 135;
            case 121 -> 131;
            case 122 -> 11;
            case 123 -> 33;
            case 124 -> 82;
            case 125 -> 24;
            case 126 -> 213;
            case 127 -> 95;
            case 128 -> 216;
            case 129 -> 106;
            case 130 -> 2;
            case 131 -> 174;
            case 132 -> 166;
            case 133 -> 181;
            case 134 -> 194;
            case 135 -> 151;
            case 136 -> 66;
            case 137 -> 123;
            case 138 -> 164;
            case 139 -> 74;
            case 140 -> 117;
            case 141 -> 114;
            case 142 -> 64;
            case 143 -> 120;
            case 144 -> 81;
            case 145 -> 149;
            case 146 -> 52;
            case 147 -> 102;
            case 148 -> 51;
            case 149 -> 211;
            case 150 -> 1;
            case 151 -> 69;
            case 152 -> 40;
            case 153 -> 130;
            case 154 -> 93;
            case 155 -> 165;
            case 156 -> 172;
            case 157 -> 220;
            case 158 -> 65;
            case 159 -> 12;
            case 160 -> 77;
            case 161 -> 208;
            case 162 -> 3;
            case 163 -> 137;
            case 164 -> 162;
            case 165 -> 53;
            case 166 -> 180;
            case 167 -> 197;
            case 168 -> 128;
            case 169 -> 110;
            case 170 -> 178;
            case 171 -> 200;
            case 172 -> 6;
            case 173 -> 239;
            case 174 -> 146;
            case 175 -> 67;
            case 176 -> 221;
            case 177 -> 206;
            case 178 -> 229;
            case 179 -> 143;
            case 180 -> 142;
            case 181 -> 19;
            case 182 -> 29;
            case 183 -> 240;
            case 184 -> 230;
            case 185 -> 35;
            case 186 -> 62;
            case 187 -> 30;
            case 188 -> 155;
            case 189 -> 185;
            case 190 -> 59;
            case 191 -> 26;
            case 192 -> 34;
            case 193 -> 245;
            case 194 -> 168;
            case 195 -> 115;
            case 196 -> 126;
            case 197 -> 182;
            case 198 -> 46;
            case 199 -> 79;
            case 200 -> 76;
            case 201 -> 97;
            case 202 -> 56;
            case 203 -> 122;
            case 204 -> 16;
            case 205 -> 167;
            case 206 -> 160;
            case 207 -> 132;
            case 208 -> 18;
            case 209 -> 233;
            case 210 -> 255;
            case 211 -> 96;
            case 212 -> 134;
            case 213 -> 91;
            case 214 -> 242;
            case 215 -> 124;
            case 216 -> 107;
            case 217 -> 150;
            case 218 -> 108;
            case 219 -> 119;
            case 220 -> 13;
            case 221 -> 121;
            case 222 -> 17;
            case 223 -> 235;
            case 224 -> 144;
            case 225 -> 186;
            case 226 -> 25;
            case 227 -> 99;
            case 228 -> 237;
            case 229 -> 192;
            case 230 -> 71;
            case 231 -> 42;
            case 232 -> 224;
            case 233 -> 252;
            case 234 -> 31;
            case 235 -> 244;
            case 236 -> 125;
            case 237 -> 219;
            case 238 -> 139;
            case 239 -> 236;
            case 240 -> 50;
            case 241 -> 111;
            case 242 -> 175;
            case 243 -> 232;
            case 244 -> 80;
            case 245 -> 203;
            case 246 -> 215;
            case 247 -> 212;
            case 248 -> 226;
            case 249 -> 90;
            case 250 -> 250;
            case 251 -> 177;
            case 252 -> 184;
            case 253 -> 41;
            case 254 -> 205;
            default -> 214;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12107;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }
}
