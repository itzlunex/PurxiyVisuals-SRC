package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class PreviewAvatarMixin {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$previewPose(class_11890 avatar, class_10055 state, float partialTick, CallbackInfo ci) {
      MixinListener_YN.pose(avatar, state);
   }
}
