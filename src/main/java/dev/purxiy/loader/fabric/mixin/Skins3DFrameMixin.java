package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YD;
import dev.purxiy.core.input.InputHelper_B;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class Skins3DFrameMixin {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void purxiy$skins3dFrame(class_9779 deltaTracker, boolean renderLevel, CallbackInfo ci) {
      InputHelper_B.reset();
      MixinListener_YD.frame();
   }
}
