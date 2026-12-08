package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_U;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y6;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public abstract class NameTagDispatcherMixin {
   @Inject(
      method = {"method_72977"},
      at = {@At("RETURN")}
   )
   private void purxiy$nameTag(class_1297 entity, float partialTick, CallbackInfoReturnable<class_10017> cir) {
      MixinListener_Y6.decorate(entity, (class_10017)cir.getReturnValue());
      MixinListener_U.extract(entity, (class_10017)cir.getReturnValue());
   }
}
