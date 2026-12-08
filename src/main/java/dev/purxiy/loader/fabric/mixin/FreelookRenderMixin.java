package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y2;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_759;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class FreelookRenderMixin {
   @Unique
   private static final float purxiy$handDrop = 0.85F;

   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void purxiy$freelookFrame(class_9779 delta, boolean renderLevel, CallbackInfo ci) {
   }

   @ModifyExpressionValue(
      method = {"method_3172"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5498;method_31034()Z"
      )}
   )
   private boolean purxiy$freelookHands(boolean firstPerson) {
      return firstPerson || MixinListener_Y2.inHead();
   }

   @WrapOperation(
      method = {"method_3172"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V"
      )}
   )
   private void purxiy$sinkHands(
      class_759 renderer, float delta, class_4587 poses, class_11659 collector, class_746 player, int light, Operation<Void> original
   ) {
      float down = MixinListener_Y2.handsDown();
      if (!MixinListener_Y2.active() || down <= 0.0F) {
         original.call(new Object[]{renderer, delta, poses, collector, player, light});
      } else if (!(down >= 1.0F)) {
         poses.method_22903();
         poses.method_46416(0.0F, -0.85F * down * down, 0.0F);
         original.call(new Object[]{renderer, delta, poses, collector, player, light});
         poses.method_22909();
      }
   }
}
