package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_V;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_9955;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9955.class})
public abstract class CloudRendererMixin {
   @Inject(
      method = {"method_62168"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$cleanSky(CallbackInfo ci) {
      if (!ModuleListener_T.claimed("mirror-capture") && (MixinListener_Y1.hideClouds() || MixinListener_C.hideVanillaClouds())) {
         ci.cancel();
      }
   }

   @ModifyVariable(
      method = {"method_62168"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private int purxiy$tint(int color) {
      return MixinListener_V.nature(MixinListener_Y1.cloudColor(color), "cloud");
   }
}
