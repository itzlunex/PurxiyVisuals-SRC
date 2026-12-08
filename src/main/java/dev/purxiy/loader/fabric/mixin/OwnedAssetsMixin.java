package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_2960;
import net.minecraft.class_3294;
import net.minecraft.class_3298;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_3294.class})
public abstract class OwnedAssetsMixin {
   @Inject(
      method = {"method_14486"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void owned(class_2960 id, CallbackInfoReturnable<Optional<class_3298>> callback) {
      Optional<class_3298> value = MixinVisualAssetSizeLimit.resource(id);
      if (value.isPresent()) {
         callback.setReturnValue(value);
      }
   }

   @Inject(
      method = {"method_14489"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void stack(class_2960 id, CallbackInfoReturnable<List<class_3298>> callback) {
      Optional<class_3298> value = MixinVisualAssetSizeLimit.resource(id);
      if (value.isPresent()) {
         callback.setReturnValue(List.of(value.get()));
      }
   }
}
