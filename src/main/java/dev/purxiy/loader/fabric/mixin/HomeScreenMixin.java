package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_D;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class HomeScreenMixin {
   @Inject(
      method = {"method_57728"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$world(class_332 graphics, float partialTick, CallbackInfo ci) {
      if (MixinListener_D.drawBackground((class_437)(Object)this)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_57734"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$noBlur(class_332 graphics, CallbackInfo ci) {
      if (MixinListener_D.drawnThisFrame()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_57735(Lnet/minecraft/class_332;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$noBackdrop(class_332 graphics, CallbackInfo ci) {
      if (MixinListener_D.drawnThisFrame()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("HEAD")}
   )
   private void purxiy$skinBegin(class_332 graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      MixinListener_YM.begin((class_437)(Object)this, graphics, mouseX, mouseY);
   }

   @Inject(
      method = {"method_47413"},
      at = {@At("RETURN")}
   )
   private void purxiy$skinEnd(class_332 graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      MixinListener_YM.end((class_437)(Object)this);
   }
}
