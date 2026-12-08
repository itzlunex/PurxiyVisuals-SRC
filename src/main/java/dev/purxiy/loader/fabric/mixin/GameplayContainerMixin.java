package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_310;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_465.class})
public abstract class GameplayContainerMixin {
   @Inject(
      method = {"method_2383"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$click(class_1735 slot, int index, int button, class_1713 type, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.field_1724 != null
         && ModuleListener_T.click(client.field_1761, client.field_1724.field_7512.field_7763, slot == null ? index : slot.field_7874, button, type, client.field_1724)) {
         ci.cancel();
      }
   }
}
