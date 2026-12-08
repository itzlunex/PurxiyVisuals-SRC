package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_12225;
import net.minecraft.class_2561;
import net.minecraft.class_357;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_357.class})
public abstract class HomeSliderMixin {
   @WrapOperation(
      method = {"method_48579"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_357;method_75799(Lnet/minecraft/class_12225;Lnet/minecraft/class_2561;I)V"
      )}
   )
   private void purxiy$label(class_357 self, class_12225 collector, class_2561 message, int padding, Operation<Void> original) {
      if (!MixinListener_YM.active() || !MixinListener_YM.sliderLabel(self, message)) {
         original.call(new Object[]{self, collector, message, padding});
      }
   }
}
