package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.core.input.InputHelper_B;
import net.minecraft.class_10055;
import net.minecraft.class_1306;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class CharacterHandMixin {
   @Inject(
      method = {"method_72859(Lnet/minecraft/class_10055;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$forearm(class_10055 state, class_1306 side, class_4587 poseStack, CallbackInfo ci) {
      class_630 arm = ((class_591)(Object)this).method_2808(side);
      InputHelper_B.hand(arm, ((ModelPartAccessor)(Object)arm).purxiy$cubes(), poseStack);
   }
}
