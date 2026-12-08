package dev.purxiy.gfx.shader;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_10789;
import net.minecraft.class_290;

public final class ShaderPipeline {
   public static final RenderPipeline UI = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/ui"))
      .withVertexShader(RenderBridge.id("core/ui"))
      .withFragmentShader(RenderBridge.id("core/ui"))
      .withUniform("PurxiyFrame", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler1")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(ShaderPosLocal.UI, class_5596.field_27382)
      .build();
   public static final RenderPipeline UI_SHEET = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/ui_sheet"))
      .withVertexShader(RenderBridge.id("core/ui"))
      .withFragmentShader(RenderBridge.id("core/ui"))
      .withShaderDefine("SHEET")
      .withUniform("PurxiyFrame", class_10789.field_60031)
      .withUniform("PurxiySheet", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler1")
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(ShaderPosLocal.UI, class_5596.field_27382)
      .build();
   public static final RenderPipeline BLUR_DOWN = blur("blur_down");
   public static final RenderPipeline BLUR_UP = blur("blur_up");
   public static final RenderPipeline AMBIENCE = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/ambience"))
      .withVertexShader(RenderBridge.id("core/ambience"))
      .withFragmentShader(RenderBridge.id("core/ambience"))
      .withUniform("DynamicTransforms", class_10789.field_60031)
      .withUniform("Projection", class_10789.field_60031)
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("PurxiyAmbience", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(ShaderPosLocal.AMBIENCE, class_5596.field_27382)
      .build();
   public static final RenderPipeline OUTLINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/outline"))
      .withVertexShader(RenderBridge.id("core/outline"))
      .withFragmentShader(RenderBridge.id("core/outline"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("PurxiyOutline", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   public static final RenderPipeline AFTERGLOW = afterglow("afterglow", false, false);
   public static final RenderPipeline AFTERGLOW_TRANSLUCENT = afterglow("afterglow_translucent", true, false);
   public static final RenderPipeline AFTERGLOW_EMISSIVE = afterglow("afterglow_emissive", true, true);
   public static final RenderPipeline RADIANCE_MASK = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/radiance_mask"))
      .withVertexShader(RenderBridge.id("core/radiance_mask"))
      .withFragmentShader(RenderBridge.id("core/radiance_mask"))
      .withUniform("DynamicTransforms", class_10789.field_60031)
      .withUniform("Projection", class_10789.field_60031)
      .withSampler("Sampler0")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthBias(-1.0F, -10.0F)
      .withCull(false)
      .withVertexFormat(class_290.field_1585, class_5596.field_27382)
      .build();
   public static final RenderPipeline RADIANCE_SEED = radiance("radiance_seed", "MaskSampler");
   public static final RenderPipeline RADIANCE_FLOOD = radiance("radiance_flood", "FloodSampler");
   public static final RenderPipeline RADIANCE_REFINE = radiance("radiance_refine", "MaskSampler", "FloodSampler");
   public static final RenderPipeline RADIANCE = radiance("radiance", "MaskSampler", "FieldSampler");
   public static final RenderPipeline FIRE = RenderPipeline.builder(new Snippet[0])
      .withLocation(RenderBridge.id("pipeline/fire"))
      .withVertexShader(RenderBridge.id("core/fire"))
      .withFragmentShader(RenderBridge.id("core/fire"))
      .withUniform("PurxiyFire", class_10789.field_60031)
      .withSampler("PixelSampler")
      .withSampler("SceneSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline[] SKY_SPACE = new RenderPipeline[]{buildSky("sky_space", 0), buildSky("sky_space", 1), buildSky("sky_space", 2)};
   private static final RenderPipeline[] SKY = new RenderPipeline[]{buildSky("sky", 0), buildSky("sky", 1), buildSky("sky", 2)};
   private static final RenderPipeline[] SKY_BODIES = new RenderPipeline[]{buildSky("sky_body", 0), buildSky("sky_body", 1), buildSky("sky_body", 2)};

   private ShaderPipeline() {
   }

   public static RenderPipeline sky(int quality) {
      return SKY[Math.clamp((long)quality, 0, SKY.length - 1)];
   }

   public static RenderPipeline skySpace(int quality) {
      return SKY_SPACE[Math.clamp((long)quality, 0, SKY_SPACE.length - 1)];
   }

   public static RenderPipeline skyBodies(int quality) {
      return SKY_BODIES[Math.clamp((long)quality, 0, SKY_BODIES.length - 1)];
   }

   private static RenderPipeline buildSky(String shader, int quality) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withLocation(RenderBridge.id("pipeline/" + shader + "_" + quality))
         .withVertexShader(RenderBridge.id(shader.equals("sky_body") ? "core/sky_body" : "core/sky"))
         .withFragmentShader(RenderBridge.id("core/" + shader))
         .withShaderDefine("QUALITY", quality)
         .withUniform("PurxiySky", class_10789.field_60031)
         .withSampler("NoiseSampler");
      switch (shader) {
         case "sky_space":
            builder.withoutBlend();
            break;
         case "sky":
            builder.withUniform("Fog", class_10789.field_60031).withSampler("SpaceSampler").withBlend(BlendFunction.TRANSLUCENT);
            break;
         default:
            builder.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
      }

      return builder.withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline afterglow(String name, boolean translucent, boolean emissive) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withLocation(RenderBridge.id("pipeline/" + name))
         .withVertexShader(RenderBridge.id("core/afterglow"))
         .withFragmentShader(RenderBridge.id("core/afterglow"))
         .withUniform("DynamicTransforms", class_10789.field_60031)
         .withUniform("Projection", class_10789.field_60031)
         .withUniform("Fog", class_10789.field_60031)
         .withSampler("Sampler0")
         .withCull(false)
         .withVertexFormat(class_290.field_1580, class_5596.field_27382);
      if (emissive) {
         builder.withShaderDefine("EMISSIVE").withDepthWrite(false);
      } else {
         builder.withUniform("Lighting", class_10789.field_60031).withSampler("Sampler2");
      }

      if (translucent) {
         builder.withBlend(BlendFunction.TRANSLUCENT);
      }

      return builder.build();
   }

   private static RenderPipeline radiance(String name, String... samplers) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withLocation(RenderBridge.id("pipeline/" + name))
         .withVertexShader(RenderBridge.id("core/radiance_rect"))
         .withFragmentShader(RenderBridge.id("core/" + name))
         .withUniform("PurxiyRadiance", class_10789.field_60031)
         .withUniform("PurxiyRadianceSlots", class_10789.field_60031);

      for (String sampler : samplers) {
         builder.withSampler(sampler);
      }

      if (name.equals("radiance_flood")) {
         builder.withUniform("RadianceStep", class_10789.field_60031);
      }

      if (name.equals("radiance")) {
         builder.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
      } else {
         builder.withoutBlend();
      }

      return builder.withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline blur(String name) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(RenderBridge.id("pipeline/" + name))
         .withVertexShader("core/screenquad")
         .withFragmentShader(RenderBridge.id("core/" + name))
         .withSampler("InSampler")
         .withUniform("BlurInfo", class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }
}
