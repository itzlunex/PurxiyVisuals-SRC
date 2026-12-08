package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y;
import net.minecraft.class_1007;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class CosmeticLayerMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void purxiy$wingsLayer(class_5618 context, boolean slim, CallbackInfo ci) {
      class_1007 self = (class_1007)(Object)this;
      ((CosmeticLayerInvoker)(Object)self).purxiy$addLayer(new MixinListener_Y(self));
   }
}
