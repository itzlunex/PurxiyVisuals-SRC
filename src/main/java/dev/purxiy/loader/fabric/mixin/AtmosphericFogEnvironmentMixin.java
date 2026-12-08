package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_V;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_11398;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11398.class})
public abstract class AtmosphericFogEnvironmentMixin {
   @Inject(
      method = {"method_71654"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$skyFog(class_638 level, class_4184 camera, int renderDistance, float partialTick, CallbackInfoReturnable<Integer> cir) {
      cir.setReturnValue(MixinListener_V.nature(MixinListener_Y1.fogColor(level, cir.getReturnValueI()), "fog"));
   }
}
