package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YA;
import net.minecraft.class_1921;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4618.class})
public abstract class RadianceOutlineMixin {
   @Shadow
   private int field_61740;

   @Inject(
      method = {"method_73477"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$radianceMask(class_1921 renderType, CallbackInfoReturnable<class_4588> cir) {
      class_4588 mask = MixinListener_YA.maskBuffer(this.field_61740, renderType);
      if (mask != null) {
         cir.setReturnValue(mask);
      }
   }
}
