package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1007.class})
public abstract class MountAvatarMixin {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$mountState(class_11890 avatar, class_10055 state, float partialTick, CallbackInfo ci) {
      MixinListener_M.avatarState(avatar, state, partialTick);
   }

   @Inject(
      method = {"method_23206(Lnet/minecraft/class_10055;)Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$mountSeat(class_10055 state, CallbackInfoReturnable<class_243> cir) {
      cir.setReturnValue(MixinListener_M.avatarOffset(state, (class_243)cir.getReturnValue()));
   }

   @Inject(
      method = {"method_4212(Lnet/minecraft/class_10055;Lnet/minecraft/class_4587;FF)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$mountAttitude(class_10055 state, class_4587 poses, float yaw, float scale, CallbackInfo ci) {
      MixinListener_M.avatarAttitude(state, poses);
   }
}
