package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_304.class})
public abstract class PorscheTouchKeyMixin {
   @Inject(
      method = {"method_23481"},
      at = {@At("TAIL")}
   )
   private void purxiy$touchPress(boolean down, CallbackInfo ci) {
      MixinListener_M.keyState((class_304)(Object)this, down);
   }
}
