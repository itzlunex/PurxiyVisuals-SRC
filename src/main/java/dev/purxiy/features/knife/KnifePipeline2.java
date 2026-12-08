package dev.purxiy.features.knife;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class KnifePipeline2 {
   static final RenderPipeline W;
   static final RenderPipeline U;
   private static final String[] a;
   private static final String[] b;

   private KnifePipeline2() {
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (W != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(W);
         }
      } catch (Exception var16) {
         var2++;
      } finally {
         ;
      }

      try {
         if (U != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(U);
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
      long var7 = 25892343157196L;
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "ç\u000f5yÅ\u009c\u008aµB¯\u0089\fú>\u0012\u001e\u009ey\u008dM\u001c·xA\u0005ô,»¹\u0013\u0085\u0010á\u0006ý\n¼\u001c\u009bè\u001bC\u007f&ê9\u0011ù^l\u008fJØ8c¤\u001a¬XcM*ÑçÆã:\u0096\u0019â\u008cæÏ¾TÉq\u008e$\r\b\u0084=ô\u0015ìó\u008e\u0011\u0095K¯¥è\u000bÁÁ¤ä±\u009f´\u0016u^|\u000e\u0099¡ú¬<&µâ¥EuQe\u0095";
      int var4 = "ç\u000f5yÅ\u009c\u008aµB¯\u0089\fú>\u0012\u001e\u009ey\u008dM\u001c·xA\u0005ô,»¹\u0013\u0085\u0010á\u0006ý\n¼\u001c\u009bè\u001bC\u007f&ê9\u0011ù^l\u008fJØ8c¤\u001a¬XcM*ÑçÆã:\u0096\u0019â\u008cæÏ¾TÉq\u008e$\r\b\u0084=ô\u0015ìó\u008e\u0011\u0095K¯¥è\u000bÁÁ¤ä±\u009f´\u0016u^|\u000e\u0099¡ú¬<&µâ¥EuQe\u0095"
         .length();
      char var1 = 14;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var42;
            label47: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var6 = 0;
               var42 = var23;
               int _vf_len_1 = var10003;
               char[] var60;
               int var10004;
               if (var10003 <= 1) {
                  var60 = var23;
                  var10004 = var6;
               } else {
                  var42 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var60 = var23;
                  var10004 = var6;
               }

               while (true) {
                  var60[var10004] = (char)(var60[var10004] ^ switch (var6 % 7) {
                     case 0 -> 62;
                     case 1 -> 113;
                     case 2 -> 115;
                     case 3 -> 81;
                     case 4 -> 30;
                     case 5 -> 39;
                     default -> 82;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var60 = var42;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var60 = var42;
                     var10004 = var6;
                  }
               }
            }

            String var67 = new String(var42).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var67;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[9];
                     Builder var12 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = -2014676970 - -14090;
                     int var48 = 2014676970 - 23455;
                     int var68 = (int)var7;
                     Builder var13 = var12.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/wield_arc"));
                     var10001 = -2014676970 - -14091;
                     int var49 = -2014676970 - -26405;
                     int var69 = (int)var7;
                     Builder var14 = var13.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/wield_arc"));
                     var10001 = -2014676970 - -14097;
                     int var50 = 2014676970 - 16858;
                     int var70 = (int)var7;
                     Builder var15 = var14.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/wield_arc"));
                     var10001 = -2014676970 - -14096;
                     int var51 = -2014676970 - -9497;
                     int var71 = (int)var7;
                     W = var15.withUniform("PurxiyWield", class_10789.field_60031)
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_1575, class_5596.field_27382)
                        .build();
                     Builder var16 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = -2014676970 - -14095;
                     int var52 = -2014676970 - -21922;
                     int var72 = (int)var7;
                     Builder var17 = var16.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/wield_arc_masked"));
                     var10001 = -2014676970 - -14097;
                     int var53 = 2014676970 - 16858;
                     int var73 = (int)var7;
                     Builder var18 = var17.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/wield_arc"));
                     var10001 = -2014676970 - -14097;
                     int var54 = 2014676970 - 16858;
                     int var74 = (int)var7;
                     Builder var19 = var18.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/wield_arc"));
                     var10001 = -2014676970 - -14093;
                     int var55 = 2014676970 - 27326;
                     int var75 = (int)var7;
                     Builder var20 = var19.withShaderDefine("MASKED");
                     var10001 = -2014676970 - -14094;
                     int var56 = -2014676970 - -10939;
                     int var76 = (int)var7;
                     Builder var21 = var20.withUniform("PurxiyWield", class_10789.field_60031);
                     var10001 = -2014676970 - -14099;
                     int var57 = -2014676970 - -17112;
                     int var77 = (int)var7;
                     U = var21.withSampler("MaskSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_1575, class_5596.field_27382)
                        .build();
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var67;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "¾ýKcLo\u000b\b\u0082\u009d\u0082\u000b-w\u0086·î\u009c\u0018t\u0094!~";
                  var4 = "¾ýKcLo\u000b\b\u0082\u009d\u0082\u000b-w\u0086·î\u009c\u0018t\u0094!~".length();
                  var1 = 11;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
