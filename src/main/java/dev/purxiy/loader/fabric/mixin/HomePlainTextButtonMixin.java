package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_7077;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_7077.class})
public abstract class HomePlainTextButtonMixin {
   @Inject(
      method = {"method_75752"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$link(class_332 graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      class_339 self = (class_339)(Object)this;
      if (MixinListener_YM.active() && MixinListener_YM.link(self, self.method_25369())) {
         ci.cancel();
      }
   }
}
