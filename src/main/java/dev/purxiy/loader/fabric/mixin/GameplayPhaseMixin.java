package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.module.ModuleResource;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.loader.fabric.module.ModuleShieldHistoryWindow;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class GameplayPhaseMixin {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void purxiy$startTick(CallbackInfo ci) {
      class_310 client = (class_310)(Object)this;
      ModuleShieldHistoryWindow.observe(client);
      ModuleResource.drain(client);
      ModuleListener_T.clientTickStart(client);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void purxiy$input(CallbackInfo ci) {
      class_310 client = (class_310)(Object)this;
      ModuleShieldHistoryWindow.input(client);
      ModuleListener_T.inputPhase(client);
   }
}
