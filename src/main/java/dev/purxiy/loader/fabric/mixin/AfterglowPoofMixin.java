package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public abstract class AfterglowPoofMixin {
   @Inject(
      method = {"method_36549"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$noPoof(CallbackInfo ci) {
      if (MixinListener_YE.hidesPoof((class_1309)(Object)this)) {
         ci.cancel();
      }
   }
}
