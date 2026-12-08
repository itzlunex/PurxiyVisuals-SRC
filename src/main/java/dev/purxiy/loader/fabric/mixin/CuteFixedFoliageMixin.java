package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_V;
import net.minecraft.class_1920;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_324;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_324.class})
public abstract class CuteFixedFoliageMixin {
   @Inject(
      method = {"method_1697(Lnet/minecraft/class_2680;Lnet/minecraft/class_1920;Lnet/minecraft/class_2338;I)I"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$leaves(class_2680 state, class_1920 level, class_2338 pos, int tintIndex, CallbackInfoReturnable<Integer> cir) {
      if (state.method_27852(class_2246.field_10539) || state.method_27852(class_2246.field_9988)) {
         cir.setReturnValue(MixinListener_V.nature(cir.getReturnValueI(), "leaves"));
      }
   }
}
