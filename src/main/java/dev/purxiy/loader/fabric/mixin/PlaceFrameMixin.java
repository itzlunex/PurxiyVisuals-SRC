package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class PlaceFrameMixin {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeFrame(CallbackInfo ci) {
      MixinListener_G.beginFrame();
   }

   @Inject(
      method = {"method_62208"},
      at = {@At("TAIL")}
   )
   private void purxiy$placeSubmit(class_4587 poseStack, class_11658 state, class_11661 storage, CallbackInfo ci) {
      MixinListener_G.submit(poseStack, state, storage);
   }
}
