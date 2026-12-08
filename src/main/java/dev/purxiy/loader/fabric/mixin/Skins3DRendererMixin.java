package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YD;
import dev.purxiy.loader.fabric.bridge.MixinListener_YK;
import dev.purxiy.core.contract.ContractListener_H;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class Skins3DRendererMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void purxiy$body(class_5618 context, boolean slim, CallbackInfo ci) {
      Object model = ((class_1007)(Object)this).method_4038();
      ((ContractListener_H)model).purxiy$body(slim);
      MixinListener_YK.equipment(context.method_64071());
   }

   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$height(class_11890 avatar, class_10055 state, float partialTick, CallbackInfo ci) {
      MixinListener_YD.size(avatar, state);
      MixinListener_YD.hideArmor(avatar, state);
      MixinListener_YK.extract(avatar, state);
   }

   @Inject(
      method = {"method_23205"},
      at = {@At("HEAD")}
   )
   private void purxiy$hand(class_4587 poseStack, class_11659 collector, int light, class_2960 skin, class_630 arm, boolean sleeve, CallbackInfo ci) {
      MixinListener_YD.hand((class_591)((class_1007)(Object)this).method_4038(), skin, arm);
   }

   @Inject(
      method = {"method_23205"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_630;method_41923()V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$pawPose(class_4587 poseStack, class_11659 collector, int light, class_2960 skin, class_630 arm, boolean sleeve, CallbackInfo ci) {
      MixinListener_YD.handPose(arm);
   }
}
