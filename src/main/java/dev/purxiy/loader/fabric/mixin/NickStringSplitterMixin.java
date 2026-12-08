package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import net.minecraft.class_5225;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5225.class_5231;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_5225.class})
public abstract class NickStringSplitterMixin {
   @Shadow
   @Final
   class_5231 field_24216;

   @Inject(
      method = {"method_27482(Ljava/lang/String;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$widthOfString(@Nullable String text, CallbackInfoReturnable<Float> cir) {
      if (text != null && MixinListener_F.active()) {
         cir.setReturnValue(MixinListener_F.width(text, this.field_24216));
      }
   }

   @Inject(
      method = {"method_27488(Lnet/minecraft/class_5348;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$widthOfText(class_5348 text, CallbackInfoReturnable<Float> cir) {
      if (!(text instanceof MixinListener_F.u) && MixinListener_F.active()) {
         cir.setReturnValue(MixinListener_F.width(text, this.field_24216));
      }
   }

   @ModifyVariable(
      method = {"method_30875(Lnet/minecraft/class_5481;)F"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5481 purxiy$widthOfSequence(class_5481 text) {
      return MixinListener_F.sequence(text);
   }

   @ModifyVariable(
      method = {"method_27490"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5348 purxiy$cut(class_5348 text) {
      return MixinListener_F.text(text);
   }

   @ModifyVariable(
      method = {"method_29971(Lnet/minecraft/class_5348;ILnet/minecraft/class_2583;Ljava/util/function/BiConsumer;)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5348 purxiy$wrap(class_5348 text) {
      return MixinListener_F.text(text);
   }
}
