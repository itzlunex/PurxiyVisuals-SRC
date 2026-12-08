package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y9;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_4606;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4606.class})
public abstract class CuteEyesLayerMixin {
   @Inject(
      method = {"method_4199"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$cuteEyes(class_4587 pose, class_11659 collector, int light, class_10017 state, float yaw, float pitch, CallbackInfo ci) {
      if (state instanceof class_10042 living && MixinListener_Y9.applies(living)) {
         ci.cancel();
      }
   }
}
