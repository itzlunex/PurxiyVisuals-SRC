package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class MountViewMixin {
   @Inject(
      method = {"method_3186"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$seatedView(class_4587 poses, float delta, CallbackInfo ci) {
      if (MixinListener_M.cockpit()) {
         ci.cancel();
      }
   }

   @WrapOperation(
      method = {"method_3172"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V"
      )}
   )
   private void purxiy$seatedHands(
      class_759 renderer, float delta, class_4587 poses, class_11659 collector, class_746 player, int light, Operation<Void> original
   ) {
      if (!MixinListener_M.cockpit()) {
         original.call(new Object[]{renderer, delta, poses, collector, player, light});
      }
   }
}
