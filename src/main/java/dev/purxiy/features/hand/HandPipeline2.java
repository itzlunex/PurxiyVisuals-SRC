package dev.purxiy.features.hand;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class HandPipeline2 {
   static final RenderPipeline d;
   static final RenderPipeline b;
   static final RenderPipeline C;
   static final RenderPipeline a;
   private static final String[] c;
   private static final String[] e;

   private HandPipeline2() {
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (d != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(d);
         }
      } catch (Exception var46) {
         var2++;
      } finally {
         ;
      }

      try {
         if (b != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(b);
         }
      } catch (Exception var44) {
         var2++;
      } finally {
         ;
      }

      try {
         if (C != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(C);
         }
      } catch (Exception var42) {
         var2++;
      } finally {
         ;
      }

      try {
         if (a != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(a);
         }
      } catch (Exception var40) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var7 = 13968996094899L;
      String[] var5 = new String[20];
      int var3 = 0;
      String var2 = "ÖöÂC\u000fÀ|\u009f\u0093g\u008b8\u0097\u0019tkÕ%7T\u001b?L²L\u001a?Ô\u0090ÃM\u007f1d\u0017$\u009e§\b³½yÄ\u0087\u007f/¼õ\u000ft0\\^Y\u009dXi\u0013~AÈD\u0094x\b\u009cÌh\u001b`\u008fGÛ\u0006FOÐt§\u001f\u0019Ë\u001d«û§)\u0087ÿè¬>\u0092«ß\u0085Ñ\u009d^\u0010Îu\u0005tf\u0010\u0018£FÕVi\u009dzCòfJ\u0006\u0097ä¿kÃ\u0087\u0098\u001cG\u0087jy\u000b\u0006«øì\u0090\r\u009eMN\u001då\u001dÂ\u0087ùnì\u009aÊ£äz\u0088\u0085Ï\u0094´e¢F´$Ì\u008eÊ\u008cI]5\u001aV\fd,\u009cos\r6$Ê\u0087ý¢\u000fgö>\u0086\u0015\u0086Ñ\n\"\u0012gE\u0080%à\bVq1¬Ky\"\u0007\f\u0089\u0010!èÄýÀ:\u0014D&Ú\u0013ÿ;^ù\u0018hTý7±òü\u0080»]\u0080\u009fú\u0013\u0019\u0007û2'\u0094²á\u008c$Â§_\u0098fãæQ¸\u0089\u0012F\u009e\u0012\u0015Ü\u000fÜî\u001cÁ\u0017Á6ÞØ]Sð\"\u0093´$\u009d¼\u0012\t\u0091ve>\u0011É6ó\u0018ZN¼ý}_C±be\u0011¼î\u008bl\u0081\u0019;I\u0015ø\u0002¬";
      int var4 = "ÖöÂC\u000fÀ|\u009f\u0093g\u008b8\u0097\u0019tkÕ%7T\u001b?L²L\u001a?Ô\u0090ÃM\u007f1d\u0017$\u009e§\b³½yÄ\u0087\u007f/¼õ\u000ft0\\^Y\u009dXi\u0013~AÈD\u0094x\b\u009cÌh\u001b`\u008fGÛ\u0006FOÐt§\u001f\u0019Ë\u001d«û§)\u0087ÿè¬>\u0092«ß\u0085Ñ\u009d^\u0010Îu\u0005tf\u0010\u0018£FÕVi\u009dzCòfJ\u0006\u0097ä¿kÃ\u0087\u0098\u001cG\u0087jy\u000b\u0006«øì\u0090\r\u009eMN\u001då\u001dÂ\u0087ùnì\u009aÊ£äz\u0088\u0085Ï\u0094´e¢F´$Ì\u008eÊ\u008cI]5\u001aV\fd,\u009cos\r6$Ê\u0087ý¢\u000fgö>\u0086\u0015\u0086Ñ\n\"\u0012gE\u0080%à\bVq1¬Ky\"\u0007\f\u0089\u0010!èÄýÀ:\u0014D&Ú\u0013ÿ;^ù\u0018hTý7±òü\u0080»]\u0080\u009fú\u0013\u0019\u0007û2'\u0094²á\u008c$Â§_\u0098fãæQ¸\u0089\u0012F\u009e\u0012\u0015Ü\u000fÜî\u001cÁ\u0017Á6ÞØ]Sð\"\u0093´$\u009d¼\u0012\t\u0091ve>\u0011É6ó\u0018ZN¼ý}_C±be\u0011¼î\u008bl\u0081\u0019;I\u0015ø\u0002¬"
         .length();
      char var1 = 4;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var72;
            label47: {
               char[] var38 = var10000.toCharArray();
               int var10003 = var38.length;
               int var6 = 0;
               var72 = var38;
               int _vf_len_1 = var10003;
               char[] var105;
               int var10004;
               if (var10003 <= 1) {
                  var105 = var38;
                  var10004 = var6;
               } else {
                  var72 = var38;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var105 = var38;
                  var10004 = var6;
               }

               while (true) {
                  var105[var10004] = (char)(var105[var10004] ^ switch (var6 % 7) {
                     case 0 -> 94;
                     case 1 -> 31;
                     case 2 -> 100;
                     case 3 -> 92;
                     case 4 -> 77;
                     case 5 -> 124;
                     default -> 113;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var105 = var72;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var105 = var72;
                     var10004 = var6;
                  }
               }
            }

            String var112 = new String(var72).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var112;
                  if ((var10 += var1) >= var4) {
                     c = var5;
                     e = new String[20];
                     Builder var12 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 1762498290 - (char)-8017;
                     int var78 = -1762498290 - -((char)-644);
                     int var113 = (int)var7;
                     Builder var13 = var12.withLocation(RenderBridge.id("pipeline/hand_trail"));
                     var10001 = 1762498290 - (char)-8028;
                     int var79 = 1762498290 - (char)-5698;
                     int var114 = (int)var7;
                     Builder var14 = var13.withVertexShader(RenderBridge.id("core/hand_trail"));
                     var10001 = 1762498290 - (char)-8020;
                     int var80 = 1762498290 - (char)-25179;
                     int var115 = (int)var7;
                     Builder var15 = var14.withFragmentShader(RenderBridge.id("core/hand_trail"));
                     var10001 = 1762498290 - (char)-8043;
                     int var81 = -1762498290 - -((char)-1473);
                     int var116 = (int)var7;
                     Builder var16 = var15.withUniform("PurxiyHandTrail", class_10789.field_60031);
                     var10001 = 1762498290 - (char)-8045;
                     int var82 = -1762498290 - -((char)-19668);
                     int var117 = (int)var7;
                     Builder var17 = var16.withSampler("Sampler0");
                     var10001 = 1762498290 - (char)-8044;
                     int var83 = 1762498290 - (char)-1495;
                     int var118 = (int)var7;
                     d = var17.withSampler("Sampler2")
                        .withoutBlend()
                        .withDepthWrite(true)
                        .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_1577, class_5596.field_27382)
                        .build();
                     Builder var18 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 1762498290 - (char)-8018;
                     int var84 = 1762498290 - (char)-18120;
                     int var119 = (int)var7;
                     Builder var19 = var18.withLocation(RenderBridge.id("pipeline/hand_trail_composite"));
                     var10001 = 1762498290 - (char)-8025;
                     int var85 = 1762498290 - (char)-22403;
                     int var120 = (int)var7;
                     Builder var20 = var19.withVertexShader(RenderBridge.id("core/hand_trail_composite"));
                     var10001 = 1762498290 - (char)-8016;
                     int var86 = 1762367220 + (char)-5442;
                     int var121 = (int)var7;
                     Builder var21 = var20.withFragmentShader(RenderBridge.id("core/hand_trail_composite"));
                     var10001 = 1762498290 - (char)-8026;
                     int var87 = -1762498290 - -((char)-2841);
                     int var122 = (int)var7;
                     Builder var22 = var21.withUniform("PurxiyHandTrail", class_10789.field_60031);
                     var10001 = 1762498290 - (char)-8021;
                     int var88 = -1762498290 - -((char)-14708);
                     int var123 = (int)var7;
                     b = var22.withSampler("TrailSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     Builder var23 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 1762498290 - (char)-8024;
                     int var89 = -1762498290 - -((char)-3512);
                     int var124 = (int)var7;
                     Builder var24 = var23.withLocation(RenderBridge.id("pipeline/hand_trail_mask"));
                     var10001 = 1762498290 - (char)-8020;
                     int var90 = 1762498290 - (char)-25179;
                     int var125 = (int)var7;
                     Builder var25 = var24.withVertexShader(RenderBridge.id("core/hand_trail"));
                     var10001 = 1762498290 - (char)-8020;
                     int var91 = 1762498290 - (char)-25179;
                     int var126 = (int)var7;
                     Builder var26 = var25.withFragmentShader(RenderBridge.id("core/hand_trail"));
                     var10001 = 1762498290 - (char)-8027;
                     int var92 = 1762367220 + (char)-1569;
                     int var127 = (int)var7;
                     Builder var27 = var26.withShaderDefine("MASK");
                     var10001 = 1762498290 - (char)-8026;
                     int var93 = -1762498290 - -((char)-2841);
                     int var128 = (int)var7;
                     Builder var28 = var27.withUniform("PurxiyHandTrail", class_10789.field_60031);
                     var10001 = 1762498290 - (char)-8015;
                     int var94 = 1762498290 - (char)-19163;
                     int var129 = (int)var7;
                     Builder var29 = var28.withSampler("Sampler0");
                     var10001 = 1762498290 - (char)-8023;
                     int var95 = -1762367220 + -((char)-1315);
                     int var130 = (int)var7;
                     C = var29.withSampler("Sampler2")
                        .withoutBlend()
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_1577, class_5596.field_27382)
                        .build();
                     Builder var30 = RenderPipeline.builder(new Snippet[0]);
                     var10001 = 1762498290 - (char)-8042;
                     int var96 = -1762498290 - -((char)-18952);
                     int var131 = (int)var7;
                     Builder var31 = var30.withLocation(RenderBridge.id("pipeline/hand_trail_composite_masked"));
                     var10001 = 1762498290 - (char)-8016;
                     int var97 = 1762367220 + (char)-5442;
                     int var132 = (int)var7;
                     Builder var32 = var31.withVertexShader(RenderBridge.id("core/hand_trail_composite"));
                     var10001 = 1762498290 - (char)-8016;
                     int var98 = 1762367220 + (char)-5442;
                     int var133 = (int)var7;
                     Builder var33 = var32.withFragmentShader(RenderBridge.id("core/hand_trail_composite"));
                     var10001 = 1762498290 - (char)-8022;
                     int var99 = 1762498290 - (char)-587;
                     int var134 = (int)var7;
                     Builder var34 = var33.withShaderDefine("MASKED");
                     var10001 = 1762498290 - (char)-8026;
                     int var100 = -1762498290 - -((char)-2841);
                     int var135 = (int)var7;
                     Builder var35 = var34.withUniform("PurxiyHandTrail", class_10789.field_60031);
                     var10001 = 1762498290 - (char)-8014;
                     int var101 = 1762498290 - (char)-2520;
                     int var136 = (int)var7;
                     Builder var36 = var35.withSampler("TrailSampler");
                     var10001 = 1762498290 - (char)-8019;
                     int var102 = -1762498290 - -((char)-18767);
                     int var137 = (int)var7;
                     a = var36.withSampler("MaskSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var112;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "Þg ni!f\f\b{5\u0094$ÿh´'";
                  var4 = "Þg ni!f\f\b{5\u0094$ÿh´'".length();
                  var1 = '\b';
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
