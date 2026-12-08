package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1747.class})
public abstract class PlaceItemMixin {
   @Inject(
      method = {"method_7712"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeStarted(class_1750 context, CallbackInfoReturnable<class_1269> cir) {
      MixinListener_G.placeStarted(context);
   }

   @Inject(
      method = {"method_7712"},
      at = {@At("RETURN")}
   )
   private void purxiy$placeEnded(class_1750 context, CallbackInfoReturnable<class_1269> cir) {
      MixinListener_G.placeEnded(context, (class_1269)cir.getReturnValue());
   }
}
