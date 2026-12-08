package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_12225;
import net.minecraft.class_339;
import net.minecraft.class_4264;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4264.class})
public abstract class HomeButtonMixin {
   @Inject(
      method = {"method_75793"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$label(class_12225 collector, CallbackInfo ci) {
      class_339 self = (class_339)(Object)this;
      if (MixinListener_YM.active() && MixinListener_YM.label(self, self.method_25369(), 2)) {
         ci.cancel();
      }
   }
}
