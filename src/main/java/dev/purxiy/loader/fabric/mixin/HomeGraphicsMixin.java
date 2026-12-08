package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_332.class})
public abstract class HomeGraphicsMixin {
   @Inject(
      method = {"method_52707(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIIII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$sprite(RenderPipeline pipeline, class_2960 sprite, int x, int y, int width, int height, int color, CallbackInfo ci) {
      if (MixinListener_YM.active() && MixinListener_YM.sprite(sprite, x, y, width, height, color)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_25293(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIFFIIIIIII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$texture(
      RenderPipeline pipeline,
      class_2960 texture,
      int x,
      int y,
      float u,
      float v,
      int width,
      int height,
      int uWidth,
      int vHeight,
      int textureWidth,
      int textureHeight,
      int color,
      CallbackInfo ci
   ) {
      if (MixinListener_YM.active() && MixinListener_YM.texture(texture, x, y, width, height)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_25294(IIIII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$fill(int x0, int y0, int x1, int y1, int color, CallbackInfo ci) {
      if (MixinListener_YM.active() && MixinListener_YM.fill((class_332)(Object)this, x0, y0, x1, y1, color)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_44379"},
      at = {@At("HEAD")}
   )
   private void purxiy$scissor(int x0, int y0, int x1, int y1, CallbackInfo ci) {
      MixinListener_YM.scissor((class_332)(Object)this, x0, y0, x1, y1);
   }

   @Inject(
      method = {"method_44380"},
      at = {@At("HEAD")}
   )
   private void purxiy$unscissor(CallbackInfo ci) {
      MixinListener_YM.unscissor();
   }
}
