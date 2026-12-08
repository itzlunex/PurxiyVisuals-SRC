package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import net.minecraft.class_8113.class_8123;
import net.minecraft.class_8113.class_8123.class_8125;
import net.minecraft.class_8113.class_8123.class_8127;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_8123.class})
public abstract class NickTextDisplayMixin {
   @Shadow
   @Nullable
   private class_8125 field_42442;
   @Unique
   private int purxiy$nickGeneration;

   @Inject(
      method = {"method_48905"},
      at = {@At("HEAD")}
   )
   private void purxiy$refresh(class_8127 splitter, CallbackInfoReturnable<class_8125> cir) {
      int generation = MixinListener_F.generation();
      if (generation != this.purxiy$nickGeneration) {
         this.purxiy$nickGeneration = generation;
         this.field_42442 = null;
      }
   }
}
