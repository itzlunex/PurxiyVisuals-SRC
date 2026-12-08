package dev.purxiy.features.glass;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class GlassPipeline {
   private static final int v = 0;
   private static final int o = 1;
   private static final int b;
   static final RenderPipeline y;
   static final RenderPipeline A;
   static final RenderPipeline d;
   static final RenderPipeline L;
   static final RenderPipeline a;
   static final RenderPipeline F;
   static final RenderPipeline M;
   static final RenderPipeline j;
   static final RenderPipeline B;
   static final RenderPipeline w;
   static final RenderPipeline I;
   private static final String[] c;
   private static final String[] e;

   private GlassPipeline() {
   }

   private static RenderPipeline I(char var0, String var1, String var2, int var3, char var4) {
      long var5 = (long)var0 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(636738060 - 24979, 636738060 - 29785, (int)var5) + var1))
         .withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(636738060 - 24988, 636738060 - (char)-25773, (int)var5)))
         .withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(636738060 - 24983, 636738060 - (char)-25699, (int)var5)))
         .withShaderDefine(var2)
         .withSampler(a(636738060 - 25008, -636738060 - -((char)-31892), (int)var5))
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline m(String var0, long var1, int var3, boolean var4) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass"));
      var10000 = var10000.withUniform("PurxiyGlass", class_10789.field_60031);
      Builder var5 = var10000.withSampler("Sampler0");
      if (var4) {
         var10000 = var5.withShaderDefine("WORLD");
         var10000.withSampler("DepthSampler");
      }

      if (var3 == 1) {
         return var5.withShaderDefine("DEPTH")
            .withoutBlend()
            .withColorWrite(false)
            .withDepthWrite(true)
            .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(dev.purxiy.features.glass.GlassPurxiyGlass.l, class_5596.field_27382)
            .build();
      } else {
         if (var4) {
            var5.withUniform("Fog", class_10789.field_60031);
         }

         var5.withSampler("Sampler2").withDepthWrite(false);
         if (var3 == 0) {
            var5.withShaderDefine("BACK").withBlend(BlendFunction.ADDITIVE).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
         } else {
            var5.withSampler("SceneSampler")
               .withSampler(a(1007141880 - 25858, -1007141880 - -((char)-17183), (int)var1))
               .withoutBlend()
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST);
         }

         return var5.withCull(false).withVertexFormat(dev.purxiy.features.glass.GlassPurxiyGlass.l, class_5596.field_27382).build();
      }
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (y != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(y);
         }
      } catch (Exception var277) {
         var2++;
      } finally {
         ;
      }

      try {
         if (A != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(A);
         }
      } catch (Exception var275) {
         var2++;
      } finally {
         ;
      }

      try {
         if (d != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(d);
         }
      } catch (Exception var273) {
         var2++;
      } finally {
         ;
      }

      try {
         if (L != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(L);
         }
      } catch (Exception var271) {
         var2++;
      } finally {
         ;
      }

      try {
         if (a != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(a);
         }
      } catch (Exception var269) {
         var2++;
      } finally {
         ;
      }

      try {
         if (F != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(F);
         }
      } catch (Exception var267) {
         var2++;
      } finally {
         ;
      }

      try {
         if (M != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(M);
         }
      } catch (Exception var265) {
         var2++;
      } finally {
         ;
      }

      try {
         if (j != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(j);
         }
      } catch (Exception var263) {
         var2++;
      } finally {
         ;
      }

      try {
         if (B != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(B);
         }
      } catch (Exception var261) {
         var2++;
      } finally {
         ;
      }

      try {
         if (w != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(w);
         }
      } catch (Exception var259) {
         var2++;
      } finally {
         ;
      }

      try {
         if (I != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(I);
         }
      } catch (Exception var257) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var9 = 28074018772731L;
      long var11 = var9 ^ 112146997176615L;
      long var10001 = var9 ^ 13921467092872L;
      int var13 = (int)((var9 ^ 13921467092872L) >>> 48);
      int var14 = (int)((var9 ^ 13921467092872L) << 16 >>> 32);
      int var15 = (int)(var10001 << 48 >>> 48);
      String[] var7 = new String[39];
      int var5 = 0;
      String var4 = "\u001aá\u0093\u0010º8µ\u0016öQ\u0011j\u0082.\t ì8ÚhàoÃ-\u0001òé`\u0006»Ã\u0085$ËP\u0003î«\u0099\t§~W%#\u0090¯È«\tè\u001e¾)\u001e\u0011\bø_\u0006DKz54s\u0011Ù\u0000|Yjý|\u0091T½ÿ\u008c³\u008e\u001e\u0087+\u0011\u0087f·\u0095\u0013d_¦¡Äéæ»CgT\u0019\u000fÑcê@\u00952PWJyÀ\u0081Y}ò\u001a¯*V¯\u0003Á«â+_\bÚ\u0007!Y\u0083S²\u0093|Ç¯B¨;\u0097\u0014.¤f~\u0005ûk¥3·\u000bÇg\u0082UìÇ*¾ù\u000fÛÛ«W½ÐU\u000bêòÔðÛS¢\u000bP%\u008fÌ\u007f\u0003¨¡\t\u000bÔ\u000bÌ°\u0019ÿJ\u0088Y×ULò\u0005jD\u000f©f\u001bs^9zq\u009a%\u000e\u001e\u009c°\u0011þ\u008f]n\u008ab\f\u0093\u0012+\t\u0080\u008aY\"\u0005\r¨\u0090gÛ\u0011\u008fµ\u0092ï·0ÊA6\u0093¤\u00adTÌÝP\u0085\u0010Á×èÖÕàX\rK2àóHFo2\u0004F÷,\u0017\u0011¶T\u0091Ó×¬Ë»¢ø!$h\u009be%E\u0006,3DYïâ\n^³\u001bZ«q\u0097?²t\u000b|\u0098ÈJü\u009f±Ó\u000f9r\u0010E/ï¼\u0018A>\u0002\u008dPlt\u0014\u001fr\u0018\fçní»pJNæ&Ý\u0014ó\u000b]\u000b.\tK».¶ÙéÎ\n\b¾b\u008e©\u000b\u0018ÂLÝ\u000b2íÃÕö \u008aÁ8\u009d`\b7\u0019\u001fÕ\u00945E¤\b{¤\u0096b¥Ãcx\u000b©Îµ0ßqëè\u0003«8\u000foøªF°\u001e-í:6ÜsÚ!\u0089\nH\u0018NZ,\u009d´\u009dO7\u0013\u0080\u0082³º¿c<¶ÙÕV\u008bÌ\u000b Æ|\u001av\u0010¼\u007fÐ¶ÿ\u0000Ä.\u0007N{c Ã\u0011ò";
      int var6 = "\u001aá\u0093\u0010º8µ\u0016öQ\u0011j\u0082.\t ì8ÚhàoÃ-\u0001òé`\u0006»Ã\u0085$ËP\u0003î«\u0099\t§~W%#\u0090¯È«\tè\u001e¾)\u001e\u0011\bø_\u0006DKz54s\u0011Ù\u0000|Yjý|\u0091T½ÿ\u008c³\u008e\u001e\u0087+\u0011\u0087f·\u0095\u0013d_¦¡Äéæ»CgT\u0019\u000fÑcê@\u00952PWJyÀ\u0081Y}ò\u001a¯*V¯\u0003Á«â+_\bÚ\u0007!Y\u0083S²\u0093|Ç¯B¨;\u0097\u0014.¤f~\u0005ûk¥3·\u000bÇg\u0082UìÇ*¾ù\u000fÛÛ«W½ÐU\u000bêòÔðÛS¢\u000bP%\u008fÌ\u007f\u0003¨¡\t\u000bÔ\u000bÌ°\u0019ÿJ\u0088Y×ULò\u0005jD\u000f©f\u001bs^9zq\u009a%\u000e\u001e\u009c°\u0011þ\u008f]n\u008ab\f\u0093\u0012+\t\u0080\u008aY\"\u0005\r¨\u0090gÛ\u0011\u008fµ\u0092ï·0ÊA6\u0093¤\u00adTÌÝP\u0085\u0010Á×èÖÕàX\rK2àóHFo2\u0004F÷,\u0017\u0011¶T\u0091Ó×¬Ë»¢ø!$h\u009be%E\u0006,3DYïâ\n^³\u001bZ«q\u0097?²t\u000b|\u0098ÈJü\u009f±Ó\u000f9r\u0010E/ï¼\u0018A>\u0002\u008dPlt\u0014\u001fr\u0018\fçní»pJNæ&Ý\u0014ó\u000b]\u000b.\tK».¶ÙéÎ\n\b¾b\u008e©\u000b\u0018ÂLÝ\u000b2íÃÕö \u008aÁ8\u009d`\b7\u0019\u001fÕ\u00945E¤\b{¤\u0096b¥Ãcx\u000b©Îµ0ßqëè\u0003«8\u000foøªF°\u001e-í:6ÜsÚ!\u0089\nH\u0018NZ,\u009d´\u009dO7\u0013\u0080\u0082³º¿c<¶ÙÕV\u008bÌ\u000b Æ|\u001av\u0010¼\u007fÐ¶ÿ\u0000Ä.\u0007N{c Ã\u0011ò"
         .length();
      char var3 = '\n';
      int var17 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var17, var17 + var3);
         byte var44 = -1;

         while (true) {
            char[] var81;
            label47: {
               char[] var46 = var10000.toCharArray();
               int var10003 = var46.length;
               int var8 = 0;
               var81 = var46;
               int var49 = var10003;
               char[] var117;
               int var10004;
               if (var10003 <= 1) {
                  var117 = var46;
                  var10004 = var8;
               } else {
                  var81 = var46;
                  var49 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var117 = var46;
                  var10004 = var8;
               }

               while (true) {
                  var117[var10004] = (char)(var117[var10004] ^ switch (var8 % 7) {
                     case 0 -> 93;
                     case 1 -> 54;
                     case 2 -> 6;
                     case 3 -> 13;
                     case 4 -> 27;
                     case 5 -> 53;
                     default -> 39;
                  });
                  var8++;
                  if (var49 == 0) {
                     var10004 = var49;
                     var117 = var81;
                  } else {
                     if (var49 <= var8) {
                        break;
                     }

                     var117 = var81;
                     var10004 = var8;
                  }
               }
            }

            String var124 = new String(var81).intern();
            switch (var44) {
               case 0:
                  var7[var5++] = var124;
                  if ((var17 += var3) >= var6) {
                     c = var7;
                     e = new String[39];
                     long var87 = -3203141896634722567L ^ var9;
                     byte var53 = -1;
                     long var0 = var87;
                     b = (int)var0;
                     int var19 = 2112586260 - (char)-13756;
                     int var54 = 2112586260 - (char)-7768;
                     int var88 = (int)var9;
                     y = m("glass_back_world", var11, 0, true);
                     int var20 = 2112586260 - (char)-13761;
                     int var55 = 2112586260 - (char)-17385;
                     int var89 = (int)var9;
                     A = m("glass_back_hand", var11, 0, false);
                     int var21 = 2112586260 - (char)-13800;
                     int var56 = -2112586260 - -((char)-23326);
                     int var90 = (int)var9;
                     d = m("glass_depth_world", var11, 1, true);
                     int var22 = 2112586260 - (char)-13785;
                     int var57 = -2112586260 - -((char)-9673);
                     int var91 = (int)var9;
                     L = m("glass_depth_hand", var11, 1, false);
                     int var23 = 2112586260 - (char)-13784;
                     int var58 = -2112586260 - -((char)-10810);
                     int var92 = (int)var9;
                     a = m("glass_world", var11, 2, true);
                     int var24 = 2112586260 - (char)-13762;
                     int var59 = 2112586260 - (char)-17766;
                     int var93 = (int)var9;
                     F = m("glass_hand", var11, 2, false);
                     Builder var25 = RenderPipeline.builder(new Snippet[0]);
                     int var60 = 2112586260 - (char)-13802;
                     int var94 = -2112586260 - -((char)-6129);
                     int var125 = (int)var9;
                     Builder var26 = var25.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/glass_halo_source"));
                     int var61 = 2112586260 - (char)-13801;
                     int var95 = 2112586260 - (char)-28627;
                     int var126 = (int)var9;
                     Builder var27 = var26.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_halo"));
                     int var62 = 2112586260 - (char)-13801;
                     int var96 = 2112586260 - (char)-28627;
                     int var127 = (int)var9;
                     Builder var28 = var27.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_halo"));
                     int var63 = 2112586260 - (char)-13774;
                     int var97 = 2112586260 - (char)-22472;
                     int var128 = (int)var9;
                     Builder var29 = var28.withShaderDefine("SOURCE");
                     int var64 = 2112586260 - (char)-13797;
                     int var98 = -2112586260 - -((char)-30329);
                     int var129 = (int)var9;
                     Builder var30 = var29.withUniform("PurxiyGlass", class_10789.field_60031);
                     int var65 = 2112586260 - (char)-13793;
                     int var99 = 2112586260 - (char)-5199;
                     int var130 = (int)var9;
                     M = var30.withSampler("GlassDepthSampler")
                        .withoutBlend()
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     char var31 = (char)var13;
                     int var66 = 2112586260 - (char)-13773;
                     int var100 = 2112586260 - (char)-32008;
                     int var131 = (int)var9;
                     int var101 = 2112586260 - (char)-13794;
                     int var132 = -2112586260 - -((char)-18806);
                     int var146 = (int)var9;
                     j = I(var31, "glass_halo_blur_x", "BLUR_X", var14, (char)var15);
                     char var32 = (char)var13;
                     int var67 = 2112586260 - (char)-13791;
                     int var102 = 2112586260 - (char)-26344;
                     int var133 = (int)var9;
                     int var103 = 2112586260 - (char)-13790;
                     int var134 = -2112586260 - -((char)-3329);
                     var146 = (int)var9;
                     B = I(var32, "glass_halo_blur_y", "BLUR_Y", var14, (char)var15);
                     Builder var33 = RenderPipeline.builder(new Snippet[0]);
                     int var68 = 2112586260 - (char)-13763;
                     int var104 = -2112586260 - -((char)-18532);
                     int var135 = (int)var9;
                     Builder var34 = var33.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/glass_halo"));
                     int var69 = 2112586260 - (char)-13801;
                     int var105 = 2112586260 - (char)-28627;
                     int var136 = (int)var9;
                     Builder var35 = var34.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_halo"));
                     int var70 = 2112586260 - (char)-13801;
                     int var106 = 2112586260 - (char)-28627;
                     int var137 = (int)var9;
                     Builder var36 = var35.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_halo"));
                     int var71 = 2112586260 - (char)-13797;
                     int var107 = -2112586260 - -((char)-30329);
                     int var138 = (int)var9;
                     Builder var37 = var36.withUniform("PurxiyGlass", class_10789.field_60031);
                     int var72 = 2112586260 - (char)-13778;
                     int var108 = 2112586260 - (char)-28893;
                     int var139 = (int)var9;
                     Builder var38 = var37.withSampler("GlassDepthSampler");
                     int var73 = 2112586260 - (char)-13798;
                     int var109 = 2112586260 - (char)-31885;
                     int var140 = (int)var9;
                     w = var38.withSampler("HaloSampler")
                        .withBlend(BlendFunction.ADDITIVE)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     Builder var39 = RenderPipeline.builder(new Snippet[0]);
                     int var74 = 2112586260 - (char)-13803;
                     int var110 = 2112586260 - (char)-21404;
                     int var141 = (int)var9;
                     Builder var40 = var39.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/glass_stage"));
                     int var75 = 2112586260 - (char)-13801;
                     int var111 = 2112586260 - (char)-28627;
                     int var142 = (int)var9;
                     Builder var41 = var40.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_halo"));
                     int var76 = 2112586260 - (char)-13779;
                     int var112 = -2112586260 - -((char)-14644);
                     int var143 = (int)var9;
                     Builder var42 = var41.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/glass_stage"));
                     int var77 = 2112586260 - (char)-13780;
                     int var113 = 2112586260 - (char)-19039;
                     int var144 = (int)var9;
                     Builder var43 = var42.withUniform("GlassStage", class_10789.field_60031);
                     int var78 = 2112586260 - (char)-13781;
                     int var114 = -2112586260 - -((char)-7022);
                     int var145 = (int)var9;
                     I = var43.withUniform("PurxiyTheme", class_10789.field_60031)
                        .withoutBlend()
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     break label52;
                  }

                  var3 = var4.charAt(var17);
                  break;
               default:
                  var7[var5++] = var124;
                  if ((var17 += var3) < var6) {
                     var3 = var4.charAt(var17);
                     continue label52;
                  }

                  var4 = "rÿ\u0002{mµr\u0019¡\"ä\f\fy6Þl¬éy\u0092ÀSÈ\"";
                  var6 = "rÿ\u0002{mµr\u0019¡\"ä\f\fy6Þl¬éy\u0092ÀSÈ\"".length();
                  var3 = '\f';
                  var17 = -1;
            }

            var10000 = var4.substring(++var17, var17 + var3);
            var44 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8463) & 65535;
      if (e[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 98;
            case 1 -> 69;
            case 2 -> 240;
            case 3 -> 38;
            case 4 -> 92;
            case 5 -> 146;
            case 6 -> 248;
            case 7 -> 145;
            case 8 -> 123;
            case 9 -> 95;
            case 10 -> 197;
            case 11 -> 8;
            case 12 -> 53;
            case 13 -> 43;
            case 14 -> 226;
            case 15 -> 30;
            case 16 -> 75;
            case 17 -> 119;
            case 18 -> 164;
            case 19 -> 14;
            case 20 -> 27;
            case 21 -> 15;
            case 22 -> 22;
            case 23 -> 162;
            case 24 -> 89;
            case 25 -> 181;
            case 26 -> 31;
            case 27 -> 80;
            case 28 -> 134;
            case 29 -> 21;
            case 30 -> 199;
            case 31 -> 191;
            case 32 -> 147;
            case 33 -> 3;
            case 34 -> 203;
            case 35 -> 142;
            case 36 -> 64;
            case 37 -> 63;
            case 38 -> 18;
            case 39 -> 140;
            case 40 -> 4;
            case 41 -> 101;
            case 42 -> 247;
            case 43 -> 115;
            case 44 -> 1;
            case 45 -> 42;
            case 46 -> 114;
            case 47 -> 204;
            case 48 -> 165;
            case 49 -> 195;
            case 50 -> 177;
            case 51 -> 238;
            case 52 -> 148;
            case 53 -> 196;
            case 54 -> 110;
            case 55 -> 40;
            case 56 -> 152;
            case 57 -> 176;
            case 58 -> 67;
            case 59 -> 188;
            case 60 -> 254;
            case 61 -> 179;
            case 62 -> 59;
            case 63 -> 25;
            case 64 -> 183;
            case 65 -> 0;
            case 66 -> 168;
            case 67 -> 102;
            case 68 -> 253;
            case 69 -> 12;
            case 70 -> 212;
            case 71 -> 99;
            case 72 -> 76;
            case 73 -> 201;
            case 74 -> 215;
            case 75 -> 192;
            case 76 -> 116;
            case 77 -> 139;
            case 78 -> 104;
            case 79 -> 97;
            case 80 -> 246;
            case 81 -> 153;
            case 82 -> 132;
            case 83 -> 182;
            case 84 -> 166;
            case 85 -> 118;
            case 86 -> 94;
            case 87 -> 77;
            case 88 -> 88;
            case 89 -> 249;
            case 90 -> 106;
            case 91 -> 103;
            case 92 -> 218;
            case 93 -> 16;
            case 94 -> 200;
            case 95 -> 35;
            case 96 -> 37;
            case 97 -> 175;
            case 98 -> 217;
            case 99 -> 184;
            case 100 -> 185;
            case 101 -> 41;
            case 102 -> 171;
            case 103 -> 221;
            case 104 -> 26;
            case 105 -> 28;
            case 106 -> 11;
            case 107 -> 105;
            case 108 -> 225;
            case 109 -> 241;
            case 110 -> 155;
            case 111 -> 70;
            case 112 -> 122;
            case 113 -> 5;
            case 114 -> 160;
            case 115 -> 72;
            case 116 -> 32;
            case 117 -> 141;
            case 118 -> 244;
            case 119 -> 19;
            case 120 -> 50;
            case 121 -> 33;
            case 122 -> 151;
            case 123 -> 83;
            case 124 -> 172;
            case 125 -> 143;
            case 126 -> 189;
            case 127 -> 236;
            case 128 -> 206;
            case 129 -> 210;
            case 130 -> 214;
            case 131 -> 90;
            case 132 -> 36;
            case 133 -> 73;
            case 134 -> 229;
            case 135 -> 252;
            case 136 -> 7;
            case 137 -> 24;
            case 138 -> 193;
            case 139 -> 154;
            case 140 -> 45;
            case 141 -> 128;
            case 142 -> 245;
            case 143 -> 112;
            case 144 -> 136;
            case 145 -> 129;
            case 146 -> 219;
            case 147 -> 108;
            case 148 -> 86;
            case 149 -> 58;
            case 150 -> 138;
            case 151 -> 74;
            case 152 -> 85;
            case 153 -> 48;
            case 154 -> 135;
            case 155 -> 39;
            case 156 -> 68;
            case 157 -> 173;
            case 158 -> 6;
            case 159 -> 46;
            case 160 -> 242;
            case 161 -> 81;
            case 162 -> 84;
            case 163 -> 186;
            case 164 -> 131;
            case 165 -> 157;
            case 166 -> 228;
            case 167 -> 156;
            case 168 -> 223;
            case 169 -> 10;
            case 170 -> 208;
            case 171 -> 243;
            case 172 -> 79;
            case 173 -> 52;
            case 174 -> 163;
            case 175 -> 158;
            case 176 -> 61;
            case 177 -> 202;
            case 178 -> 149;
            case 179 -> 237;
            case 180 -> 190;
            case 181 -> 251;
            case 182 -> 137;
            case 183 -> 130;
            case 184 -> 93;
            case 185 -> 150;
            case 186 -> 20;
            case 187 -> 9;
            case 188 -> 234;
            case 189 -> 133;
            case 190 -> 13;
            case 191 -> 159;
            case 192 -> 124;
            case 193 -> 235;
            case 194 -> 29;
            case 195 -> 125;
            case 196 -> 255;
            case 197 -> 170;
            case 198 -> 187;
            case 199 -> 66;
            case 200 -> 205;
            case 201 -> 222;
            case 202 -> 161;
            case 203 -> 209;
            case 204 -> 231;
            case 205 -> 230;
            case 206 -> 224;
            case 207 -> 113;
            case 208 -> 213;
            case 209 -> 56;
            case 210 -> 117;
            case 211 -> 107;
            case 212 -> 174;
            case 213 -> 169;
            case 214 -> 51;
            case 215 -> 34;
            case 216 -> 220;
            case 217 -> 78;
            case 218 -> 120;
            case 219 -> 65;
            case 220 -> 211;
            case 221 -> 198;
            case 222 -> 60;
            case 223 -> 250;
            case 224 -> 109;
            case 225 -> 17;
            case 226 -> 232;
            case 227 -> 82;
            case 228 -> 47;
            case 229 -> 194;
            case 230 -> 233;
            case 231 -> 227;
            case 232 -> 57;
            case 233 -> 207;
            case 234 -> 111;
            case 235 -> 91;
            case 236 -> 144;
            case 237 -> 2;
            case 238 -> 55;
            case 239 -> 180;
            case 240 -> 62;
            case 241 -> 121;
            case 242 -> 126;
            case 243 -> 127;
            case 244 -> 87;
            case 245 -> 44;
            case 246 -> 239;
            case 247 -> 71;
            case 248 -> 96;
            case 249 -> 23;
            case 250 -> 49;
            case 251 -> 100;
            case 252 -> 167;
            case 253 -> 216;
            case 254 -> 54;
            default -> 178;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }
}
