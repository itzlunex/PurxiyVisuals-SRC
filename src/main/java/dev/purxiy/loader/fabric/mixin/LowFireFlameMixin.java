package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YC;
import net.minecraft.class_10017;
import net.minecraft.class_11685;
import net.minecraft.class_11697;
import net.minecraft.class_4597;
import net.minecraft.class_4587.class_4665;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11685.class})
public abstract class LowFireFlameMixin {
   @Inject(
      method = {"method_73005"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$paletteFlame(class_4665 pose, class_4597 buffers, class_10017 state, Quaternionf rotation, class_11697 atlasManager, CallbackInfo ci) {
      if (MixinListener_YC.renderEntityFlame(pose, buffers, state, rotation)) {
         ci.cancel();
      }
   }
}
