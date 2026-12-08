package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_12225;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_8209;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8209.class})
public abstract class HomeTabButtonMixin {
   @Shadow
   public abstract boolean method_49611();

   @Inject(
      method = {"method_49608"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$label(class_12225 collector, CallbackInfo ci) {
      class_339 self = (class_339)(Object)this;
      if (MixinListener_YM.active() && MixinListener_YM.tabLabel(self, self.method_25369(), this.method_49611())) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_49610"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$underline(class_332 graphics, class_327 font, int color, CallbackInfo ci) {
      if (MixinListener_YM.active()) {
         ci.cancel();
      }
   }
}
