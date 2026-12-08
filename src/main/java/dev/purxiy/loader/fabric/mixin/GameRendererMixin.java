package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.purxiy.loader.fabric.LoaderHost;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_4184;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class GameRendererMixin {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void purxiy$frame(class_9779 tracker, boolean renderLevel, CallbackInfo ci) {
      LoaderHost.frame();
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$fov(class_4184 camera, float partialTick, boolean world, CallbackInfoReturnable<Float> result) {
      if (world) {
         result.setReturnValue((float)ModuleListener_T.fov(LoaderHost.fov((double)result.getReturnValueF())));
      }
   }

   @ModifyExpressionValue(
      method = {"method_3172"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_315;field_1842:Z"
      )}
   )
   private boolean purxiy$hideHand(boolean vanilla) {
      return ModuleListener_T.hideHand(vanilla);
   }
}
