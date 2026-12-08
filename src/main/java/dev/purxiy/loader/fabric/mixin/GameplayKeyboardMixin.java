package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class GameplayKeyboardMixin {
   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$key(long window, int action, class_11908 event, CallbackInfo ci) {
      if (window == class_310.method_1551().method_22683().method_4490()) {
         ModuleListener_T.key(event.comp_4795(), event.comp_4796(), action);
         if (ModuleListener_T.interceptKey(event.comp_4795(), event.comp_4796(), action)) {
            ci.cancel();
         }
      }
   }
}
