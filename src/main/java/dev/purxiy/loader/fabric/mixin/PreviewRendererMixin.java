package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class PreviewRendererMixin {
   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$previewLens(class_4184 camera, float partialTick, boolean world, CallbackInfoReturnable<Float> cir) {
      if (world && MixinListener_YN.active()) {
         cir.setReturnValue(MixinListener_YN.fov(cir.getReturnValueF()));
      }
   }

   @Inject(
      method = {"method_3198"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$previewSteadyHurt(class_4587 poses, float partialTick, CallbackInfo ci) {
      if (MixinListener_YN.active()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_3186"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$previewSteadyBob(class_4587 poses, float partialTick, CallbackInfo ci) {
      if (MixinListener_YN.active()) {
         ci.cancel();
      }
   }
}
