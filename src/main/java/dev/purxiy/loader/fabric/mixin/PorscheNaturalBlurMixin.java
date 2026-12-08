package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Pseudo
@Mixin(
   targets = {"net/natural/motionblur/ShaderManager"},
   remap = false
)
public abstract class PorscheNaturalBlurMixin {
   @Inject(
      method = {"captureAllocator", "clearFrameAllocator", "beginFrame", "setFrameMotionBlur", "applyPreEntityBlur", "applyF5EntityRideBlur", "applyPostRenderVelocityOnly", "applyDeferredTemporalBlur"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false,
      require = 0
   )
   private static void purxiy$skipMirrorBlur(CallbackInfo ci) {
      if (MixinListener_M.skipSecondaryFrame()) {
         ci.cancel();
      }
   }

   @ModifyArgs(
      method = {"setFrameMotionBlur"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/natural/motionblur/shader/CameraState;setFrame(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FFF)V"
      ),
      remap = false,
      require = 0
   )
   private static void purxiy$realFrameHistory(Args args) {
      MixinListener_M.mainFrame(args);
   }
}
