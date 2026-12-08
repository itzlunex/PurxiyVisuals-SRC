package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.LoaderHost;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public abstract class WorldTimeMixin {
   @Inject(
      method = {"method_8532"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiyLoader$time(CallbackInfoReturnable<Long> result) {
      if ((Object)this instanceof class_638 level) {
         long original = result.getReturnValueJ();
         long adjusted = LoaderHost.worldTime(level, original);
         if (adjusted != original) {
            result.setReturnValue(adjusted);
         }
      }
   }
}
