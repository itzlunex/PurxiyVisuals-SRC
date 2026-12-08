package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YW;
import net.minecraft.class_1297;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class KnifeSoundMixin {
   @Inject(
      method = {"method_8465(Lnet/minecraft/class_1297;DDDLnet/minecraft/class_6880;Lnet/minecraft/class_3419;FFJ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$knifeQuietSword(
      class_1297 entity, double x, double y, double z, class_6880<class_3414> sound, class_3419 source, float volume, float pitch, long seed, CallbackInfo ci
   ) {
      if (MixinListener_YW.mutes(sound, x, y, z)) {
         ci.cancel();
      }
   }
}
