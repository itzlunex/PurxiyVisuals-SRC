package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class PorscheTouchMixin {
   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$touchAttack(CallbackInfoReturnable<Boolean> cir) {
      if (MixinListener_M.touchAttack()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$touchHold(boolean held, CallbackInfo ci) {
      if (held && MixinListener_M.blockAttackHold()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$touchDisplay(CallbackInfo ci) {
      if (MixinListener_M.touchUse()) {
         ci.cancel();
      }
   }
}
