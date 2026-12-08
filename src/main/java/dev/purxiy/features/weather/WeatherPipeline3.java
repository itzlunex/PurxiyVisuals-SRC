package dev.purxiy.features.weather;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.gfx.shader.ShaderPosLocal;
import net.minecraft.class_10789;

final class WeatherPipeline3 {
   static final RenderPipeline c;
   static final RenderPipeline r;
   private static final String[] a;
   private static final String[] b;

   private WeatherPipeline3() {
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (c != null) {
            MixinPipeline.release(c);
         }
      } catch (Exception var16) {
         var2++;
      } finally {
         ;
      }

      try {
         if (r != null) {
            MixinPipeline.release(r);
         }
      } catch (Exception var14) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var7 = 61744577374215L;
      String[] var5 = new String[17];
      int var3 = 0;
      String var2 = "\u0089ÞeÃ\u0019¸e\u008aÚ\u000f\u0081\u0080ÍðûM]¯\u0015?|~\b)\u0003\u008f\u0006\u0003Ô[Ý\nfqW\u001a5\u0086\u0012\u008dÉ5\u0011«®y\u0080Ùµ\u0091\u009dQ¢\u001aR\u00071\u0003×\u0081\u0016õR8\u008bjþW×(éB\u009aÞÃ½N þ¥v×g\nBåÓ\u0088¥Ô\u0000Ç\u008b|\u0016GCn© º\u000e_\u0003ø'¸r\u0087(Æ\u0092ïóT\u001d#!~\u0092o\u0011Ç\u0003~z]_f+ðIº o*\u0000È0w\u0081h8§\u0010\u008dì\u001c\u0015\u0099ø\fµ\u001a¤\u009cº»Z\u0018h\u0001t\u008b\u0016`8ß\u0082Ðo¼.4N{æx\u0099á!«\u0013ÔËùÐ\u0006Áx!O`\u000e\u00165òuÛ\u0085D\u0016KaâÑs-+KwþÙ~\u0092¬û\u0011Ý4·Ó\u0000ßªÐ6\u000bög\u009a\u0097°\u0003÷\fÌÈ\u008bÆ_ðæqÿ,\u0086.\u0003èÏZ";
      int var4 = "\u0089ÞeÃ\u0019¸e\u008aÚ\u000f\u0081\u0080ÍðûM]¯\u0015?|~\b)\u0003\u008f\u0006\u0003Ô[Ý\nfqW\u001a5\u0086\u0012\u008dÉ5\u0011«®y\u0080Ùµ\u0091\u009dQ¢\u001aR\u00071\u0003×\u0081\u0016õR8\u008bjþW×(éB\u009aÞÃ½N þ¥v×g\nBåÓ\u0088¥Ô\u0000Ç\u008b|\u0016GCn© º\u000e_\u0003ø'¸r\u0087(Æ\u0092ïóT\u001d#!~\u0092o\u0011Ç\u0003~z]_f+ðIº o*\u0000È0w\u0081h8§\u0010\u008dì\u001c\u0015\u0099ø\fµ\u001a¤\u009cº»Z\u0018h\u0001t\u008b\u0016`8ß\u0082Ðo¼.4N{æx\u0099á!«\u0013ÔËùÐ\u0006Áx!O`\u000e\u00165òuÛ\u0085D\u0016KaâÑs-+KwþÙ~\u0092¬û\u0011Ý4·Ó\u0000ßªÐ6\u000bög\u009a\u0097°\u0003÷\fÌÈ\u008bÆ_ðæqÿ,\u0086.\u0003èÏZ"
         .length();
      char var1 = 27;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var58;
            label47: {
               char[] var31 = var10000.toCharArray();
               int var10003 = var31.length;
               int var6 = 0;
               var58 = var31;
               int _vf_len_1 = var10003;
               char[] var84;
               int var10004;
               if (var10003 <= 1) {
                  var84 = var31;
                  var10004 = var6;
               } else {
                  var58 = var31;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var84 = var31;
                  var10004 = var6;
               }

               while (true) {
                  var84[var10004] = (char)(var84[var10004] ^ switch (var6 % 7) {
                     case 0 -> 63;
                     case 1 -> 123;
                     case 2 -> 73;
                     case 3 -> 13;
                     case 4 -> 17;
                     case 5 -> 32;
                     default -> 43;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var84 = var58;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var84 = var58;
                     var10004 = var6;
                  }
               }
            }

            String var91 = new String(var58).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var91;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[17];
                     Builder var12 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = -127531110 - -3948;
                     int var64 = -127531110 - -29094;
                     int var92 = (int)var7;
                     Builder var13 = var12.withLocation(RenderBridge.id("pipeline/weather_particles"));
                     var10001 = -127531110 - -3971;
                     int var65 = -127531110 - -7087;
                     int var93 = (int)var7;
                     Builder var14 = var13.withVertexShader(RenderBridge.id("core/weather_particles"));
                     var10001 = -127531110 - -3973;
                     int var66 = 127531110 - 4175;
                     int var94 = (int)var7;
                     Builder var15 = var14.withFragmentShader(RenderBridge.id("core/weather_particles"));
                     var10001 = -127531110 - -3968;
                     int var67 = -127531110 - -26996;
                     int var95 = (int)var7;
                     Builder var16 = var15.withUniform("DynamicTransforms", class_10789.field_60031);
                     var10001 = -127531110 - -3961;
                     int var68 = -127531110 - -8810;
                     int var96 = (int)var7;
                     Builder var17 = var16.withUniform("Projection", class_10789.field_60031);
                     var10001 = -127531110 - -3965;
                     int var69 = 127531110 - 13273;
                     int var97 = (int)var7;
                     Builder var18 = var17.withUniform("Fog", class_10789.field_60031);
                     var10001 = -127531110 - -3958;
                     int var70 = -127531110 - -10522;
                     int var98 = (int)var7;
                     Builder var19 = var18.withUniform("PurxiyWeatherParticles", class_10789.field_60031);
                     var10001 = -127531110 - -3972;
                     int var71 = 127531110 - 19294;
                     int var99 = (int)var7;
                     c = var19.withSampler("DepthSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(ShaderPosLocal.AMBIENCE, class_5596.field_27382)
                        .build();
                     Builder var20 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = -127531110 - -3959;
                     int var72 = -127531110 - -10213;
                     int var100 = (int)var7;
                     Builder var21 = var20.withLocation(RenderBridge.id("pipeline/weather_particles_masked"));
                     var10001 = -127531110 - -3973;
                     int var73 = 127531110 - 4175;
                     int var101 = (int)var7;
                     Builder var22 = var21.withVertexShader(RenderBridge.id("core/weather_particles"));
                     var10001 = -127531110 - -3973;
                     int var74 = 127531110 - 4175;
                     int var102 = (int)var7;
                     Builder var23 = var22.withFragmentShader(RenderBridge.id("core/weather_particles"));
                     var10001 = -127531110 - -3970;
                     int var75 = -127531110 - -17273;
                     int var103 = (int)var7;
                     Builder var24 = var23.withShaderDefine("MASKED");
                     var10001 = -127531110 - -3963;
                     int var76 = 127531110 - 21487;
                     int var104 = (int)var7;
                     Builder var25 = var24.withUniform("DynamicTransforms", class_10789.field_60031);
                     var10001 = -127531110 - -3962;
                     int var77 = 127531110 - 175;
                     int var105 = (int)var7;
                     Builder var26 = var25.withUniform("Projection", class_10789.field_60031);
                     var10001 = -127531110 - -3966;
                     int var78 = 127531110 - 16979;
                     int var106 = (int)var7;
                     Builder var27 = var26.withUniform("Fog", class_10789.field_60031);
                     var10001 = -127531110 - -3960;
                     int var79 = 127531110 - 6181;
                     int var107 = (int)var7;
                     Builder var28 = var27.withUniform("PurxiyWeatherParticles", class_10789.field_60031);
                     var10001 = -127531110 - -3969;
                     int var80 = 127531110 - 29724;
                     int var108 = (int)var7;
                     Builder var29 = var28.withSampler("DepthSampler");
                     var10001 = -127531110 - -3967;
                     int var81 = 127531110 + 114;
                     int var109 = (int)var7;
                     r = var29.withSampler("HandMaskSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(ShaderPosLocal.AMBIENCE, class_5596.field_27382)
                        .build();
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var91;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "£\u001fõ¨h\u001d\u0093¾\"\u001erÆcÊÄ\u001ak|ÍÌ\u0093¸ô\r\f±Löµò\u0012WzÄ¢\u0015dÌ\u000b\u001fiI";
                  var4 = "£\u001fõ¨h\u001d\u0093¾\"\u001erÆcÊÄ\u001ak|ÍÌ\u0093¸ô\r\f±Löµò\u0012WzÄ¢\u0015dÌ\u000b\u001fiI".length();
                  var1 = 15;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
