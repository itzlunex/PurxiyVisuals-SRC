package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YW;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public abstract class KnifeAttackMixin {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void purxiy$knifeHit(class_1657 player, class_1297 target, CallbackInfo ci) {
      MixinListener_YW.onAttack(player, target);
   }
}
