package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import java.util.function.Function;
import net.minecraft.class_2561;
import net.minecraft.class_5481;
import net.minecraft.class_8242;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_8242.class})
public abstract class NickSignTextMixin {
   @Shadow
   @Nullable
   private class_5481[] field_43305;
   @Unique
   private int purxiy$nickGeneration;

   @Inject(
      method = {"method_49868"},
      at = {@At("HEAD")}
   )
   private void purxiy$refresh(boolean filtered, Function<class_2561, class_5481> split, CallbackInfoReturnable<class_5481[]> cir) {
      int generation = MixinListener_F.generation();
      if (generation != this.purxiy$nickGeneration) {
         this.purxiy$nickGeneration = generation;
         this.field_43305 = null;
      }
   }
}
