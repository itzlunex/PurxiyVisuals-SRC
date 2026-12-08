package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class OutlineFeedbackMixin {
   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")}
   )
   private void purxiy$beforeBreak(class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      MixinListener_Y1.beforeBreak(pos);
   }

   @Inject(
      method = {"method_2899"},
      at = {@At("RETURN")}
   )
   private void purxiy$afterBreak(class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      MixinListener_Y1.afterBreak(pos, cir.getReturnValueZ());
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void purxiy$beforeUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      MixinListener_Y1.beforeUse(hit);
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("RETURN")}
   )
   private void purxiy$afterUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      MixinListener_Y1.afterUse(hit, (class_1269)cir.getReturnValue());
   }
}
