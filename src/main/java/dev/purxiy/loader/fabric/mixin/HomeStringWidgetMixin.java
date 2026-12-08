package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_7842;
import net.minecraft.class_8130;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8130.class})
public abstract class HomeStringWidgetMixin {
   @Inject(
      method = {"method_48579"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$title(class_332 graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (MixinListener_YM.active() && (Object)this instanceof class_7842) {
         class_339 self = (class_339)(Object)this;
         if (MixinListener_YM.title(self, self.method_25369())) {
            ci.cancel();
         }
      }
   }
}
