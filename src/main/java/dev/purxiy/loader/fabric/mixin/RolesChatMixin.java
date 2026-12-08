package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.FabricRoles;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class RolesChatMixin {
   @Inject(
      method = {"method_45729"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$roles(String message, CallbackInfo ci) {
      if (FabricRoles.chat(message)) {
         ci.cancel();
      }
   }
}
