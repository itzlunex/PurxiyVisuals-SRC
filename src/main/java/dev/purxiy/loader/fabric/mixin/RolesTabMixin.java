package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y6;
import net.minecraft.class_2561;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_355.class})
public abstract class RolesTabMixin {
   @Inject(
      method = {"method_1918"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$roles(class_640 info, CallbackInfoReturnable<class_2561> cir) {
      class_2561 name = (class_2561)cir.getReturnValue();
      class_2561 shown = MixinListener_Y6.tab(info, name);
      if (shown != name) {
         cir.setReturnValue(shown);
      }
   }
}
