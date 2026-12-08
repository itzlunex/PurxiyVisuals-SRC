package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_U;
import net.minecraft.class_1309;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public abstract class NameTagOwnMixin {
   @Inject(
      method = {"method_4055(Lnet/minecraft/class_1309;D)Z"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$ownTag(class_1309 entity, double distanceSq, CallbackInfoReturnable<Boolean> cir) {
      if (!cir.getReturnValueZ() && MixinListener_U.showOwn(entity)) {
         cir.setReturnValue(true);
      }
   }
}
