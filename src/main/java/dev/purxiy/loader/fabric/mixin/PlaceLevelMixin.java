package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class PlaceLevelMixin {
   @Inject(
      method = {"method_8413"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeBlockChanged(class_2338 pos, class_2680 oldState, class_2680 newState, int flags, CallbackInfo ci) {
      MixinListener_G.blockChanged(pos, oldState, newState);
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeServerStarted(class_2338 pos, class_2680 state, int flags, CallbackInfo ci) {
      MixinListener_G.serverUpdateStarted(pos);
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("RETURN")}
   )
   private void purxiy$placeServerEnded(class_2338 pos, class_2680 state, int flags, CallbackInfo ci) {
      MixinListener_G.serverUpdateEnded(pos);
   }
}
