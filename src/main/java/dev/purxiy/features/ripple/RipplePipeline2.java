package dev.purxiy.features.ripple;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class RipplePipeline2 {
   static final RenderPipeline V;
   static final RenderPipeline E;
   static final RenderPipeline o;
   static final RenderPipeline c;
   static final RenderPipeline S;
   private static final String[] a;
   private static final String[] b;

   private RipplePipeline2() {
   }

   private static RenderPipeline W(String var0, long var1, boolean var3) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_body"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_body"));
      var10000 = var10000.withUniform("Fog", class_10789.field_60031);
      var10000 = var10000.withUniform("PurxiyRipple", class_10789.field_60031);
      var10000 = var10000.withSampler("Sampler0");
      Builder var4 = var10000.withSampler("DepthSampler");
      if (var3) {
         var10000 = var4.withShaderDefine("MASKED");
         var10000.withSampler("HandMaskSampler");
      }

      return var4.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27382)
         .build();
   }

   private static RenderPipeline v(String var0, long var1, boolean var3) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_fx"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_fx"));
      var10000 = var10000.withUniform("Fog", class_10789.field_60031);
      var10000 = var10000.withUniform("PurxiyRippleFx", class_10789.field_60031);
      Builder var4 = var10000.withSampler("DepthSampler");
      if (var3) {
         var10000 = var4.withShaderDefine("MASKED");
         var10000.withSampler("HandMaskSampler");
      }

      return var4.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (V != null) {
            MixinPipeline.release(V);
         }
      } catch (Exception var67) {
         var2++;
      } finally {
         ;
      }

      try {
         if (E != null) {
            MixinPipeline.release(E);
         }
      } catch (Exception var65) {
         var2++;
      } finally {
         ;
      }

      try {
         if (o != null) {
            MixinPipeline.release(o);
         }
      } catch (Exception var63) {
         var2++;
      } finally {
         ;
      }

      try {
         if (c != null) {
            MixinPipeline.release(c);
         }
      } catch (Exception var61) {
         var2++;
      } finally {
         ;
      }

      try {
         if (S != null) {
            MixinPipeline.release(S);
         }
      } catch (Exception var59) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var7 = 95297632586255L;
      long var9 = var7 ^ 46847689868716L;
      long var11 = var7 ^ 94463343335756L;
      String[] var5 = new String[26];
      int var3 = 0;
      String var2 = "<óñ\u0014*\u0016\nê\t7ú¼\f/`÷ñ\u00ad¿RE·p\u0013°\u0015\u0099½c_?Ñ1\f\u008ad;\u0081É{5ñU&sã!\fu|LûÞL\u0086ÊÍ«k§\t\u0085a¢Ñ\u0007»\u0007Ï\f\u000fhÛ|\u009b `Ê=7\u009e{¯Y·¯\u000e\u00adçÃ\u0096lFÂà\u0010vÙ\u0094\u0006z\u000f)ÕTZ%Xj:#~ù³\t4¥\u001b8[£Ø¸À\u0001©h\u009b|kiÝCÖºw\u0090?\u009cR*\\ìXà\u0010k%\u007fY¼ªpíâ\u0016\u008fVØµtô\t\u0093Ð\"ò\u0017d4º*\u0006Z\u0018¢èiá\bX¦\u0001 Í\u0085s^\u000e¬¶¶ø\u0084>j\u009cYßù\u0004\n\u0015\u0006jë¤\u0096©.\u0005ÝFy¸|\fXgé\u0098j \u0010G\u001f\u001a1\u0091\t3/6\r\u0095\u009bdE \u0003Qõ\u009d\fÎ%¯ÎáMs\u0081&Z\u001f\u0011\u00039g\u0090\u0010\u001f4À¨J4³Ýb÷\u009e\u0001â¢\u0001\u008f\u0013ÀÐ\nç\u0012}¥\u001dI{ÌÑ9ôå\rÄ\u0010»\u000eÑá\u0019\u0012qcÔ7\u008eª\u0003ªUÀ";
      int var4 = "<óñ\u0014*\u0016\nê\t7ú¼\f/`÷ñ\u00ad¿RE·p\u0013°\u0015\u0099½c_?Ñ1\f\u008ad;\u0081É{5ñU&sã!\fu|LûÞL\u0086ÊÍ«k§\t\u0085a¢Ñ\u0007»\u0007Ï\f\u000fhÛ|\u009b `Ê=7\u009e{¯Y·¯\u000e\u00adçÃ\u0096lFÂà\u0010vÙ\u0094\u0006z\u000f)ÕTZ%Xj:#~ù³\t4¥\u001b8[£Ø¸À\u0001©h\u009b|kiÝCÖºw\u0090?\u009cR*\\ìXà\u0010k%\u007fY¼ªpíâ\u0016\u008fVØµtô\t\u0093Ð\"ò\u0017d4º*\u0006Z\u0018¢èiá\bX¦\u0001 Í\u0085s^\u000e¬¶¶ø\u0084>j\u009cYßù\u0004\n\u0015\u0006jë¤\u0096©.\u0005ÝFy¸|\fXgé\u0098j \u0010G\u001f\u001a1\u0091\t3/6\r\u0095\u009bdE \u0003Qõ\u009d\fÎ%¯ÎáMs\u0081&Z\u001f\u0011\u00039g\u0090\u0010\u001f4À¨J4³Ýb÷\u009e\u0001â¢\u0001\u008f\u0013ÀÐ\nç\u0012}¥\u001dI{ÌÑ9ôå\rÄ\u0010»\u000eÑá\u0019\u0012qcÔ7\u008eª\u0003ªUÀ"
         .length();
      char var1 = '\f';
      int var14 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var14, var14 + var1);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label47: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var6 = 0;
               var48 = var28;
               int _vf_len_1 = var10003;
               char[] var67;
               int var10004;
               if (var10003 <= 1) {
                  var67 = var28;
                  var10004 = var6;
               } else {
                  var48 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var67 = var28;
                  var10004 = var6;
               }

               while (true) {
                  var67[var10004] = (char)(var67[var10004] ^ switch (var6 % 7) {
                     case 0 -> 112;
                     case 1 -> 38;
                     case 2 -> 80;
                     case 3 -> 13;
                     case 4 -> 75;
                     case 5 -> 59;
                     default -> 48;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var67 = var48;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var67 = var48;
                     var10004 = var6;
                  }
               }
            }

            String var74 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var74;
                  if ((var14 += var1) >= var4) {
                     a = var5;
                     b = new String[26];
                     Builder var16 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 898222710 - 8748;
                     int var54 = -898222710 + -12560;
                     int var75 = (int)var7;
                     Builder var17 = var16.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/ripple_depth"));
                     var10001 = 898222710 - 8741;
                     int var55 = -898222710 + -351;
                     int var76 = (int)var7;
                     Builder var18 = var17.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_body"));
                     var10001 = 898222710 - 8729;
                     int var56 = -898222710 + -2858;
                     int var77 = (int)var7;
                     Builder var19 = var18.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/ripple_body"));
                     var10001 = 898222710 - 8751;
                     int var57 = 898222710 + 9851;
                     int var78 = (int)var7;
                     Builder var20 = var19.withShaderDefine("DEPTH");
                     var10001 = 898222710 - 8731;
                     int var58 = 898222710 + 7476;
                     int var79 = (int)var7;
                     Builder var21 = var20.withUniform("PurxiyRipple", class_10789.field_60031);
                     var10001 = 898222710 - 8754;
                     int var59 = -898222710 - -9909;
                     int var80 = (int)var7;
                     Builder var22 = var21.withSampler("Sampler0");
                     var10001 = 898222710 - 8747;
                     int var60 = 898222710 - 5607;
                     int var81 = (int)var7;
                     V = var22.withSampler("DepthSampler")
                        .withoutBlend()
                        .withColorWrite(false)
                        .withDepthWrite(true)
                        .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_1577, class_5596.field_27382)
                        .build();
                     int var23 = 898222710 - 8749;
                     var10001 = -898222710 + -1952;
                     int var61 = (int)var7;
                     E = W("ripple_light", var9, false);
                     int var24 = 898222710 - 8728;
                     var10001 = -898222710 - -3892;
                     int var62 = (int)var7;
                     o = W("ripple_light_masked", var9, true);
                     int var25 = 898222710 - 8746;
                     var10001 = -898222710 - -13676;
                     int var63 = (int)var7;
                     c = v("ripple_fx", var11, false);
                     int var26 = 898222710 - 8757;
                     var10001 = -898222710 - -7438;
                     int var64 = (int)var7;
                     S = v("ripple_fx_masked", var11, true);
                     break label52;
                  }

                  var1 = var2.charAt(var14);
                  break;
               default:
                  var5[var3++] = var74;
                  if ((var14 += var1) < var4) {
                     var1 = var2.charAt(var14);
                     continue label52;
                  }

                  var2 = "î¼×c\u0017í(S\u0010\u0012\u0092a|~®5\u008e²\u009d\u0084L¡\u000biº";
                  var4 = "î¼×c\u0017í(S\u0010\u0012\u0092a|~®5\u008e²\u009d\u0084L¡\u000biº".length();
                  var1 = '\b';
                  var14 = -1;
            }

            var10000 = var2.substring(++var14, var14 + var1);
            var10001 = 0;
         }
      }
   }

}
