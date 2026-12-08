package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YD;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_742.class})
public abstract class Skins3DPlayerMixin {
   @Inject(
      method = {"method_52814"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$wear(CallbackInfoReturnable<class_8685> cir) {
      class_8685 skin = (class_8685)cir.getReturnValue();
      class_8685 worn = MixinListener_YD.wear((class_742)(Object)this, skin);
      if (worn != skin) {
         cir.setReturnValue(worn);
      }
   }
}
