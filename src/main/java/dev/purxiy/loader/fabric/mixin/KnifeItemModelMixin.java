package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_J;
import net.minecraft.class_10442;
import net.minecraft.class_10444;
import net.minecraft.class_11566;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_811;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10442.class})
public abstract class KnifeItemModelMixin {
   @Inject(
      method = {"method_65596"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$knifeItem(
      class_10444 state, class_1799 stack, class_811 context, @Nullable class_1937 level, @Nullable class_11566 owner, int seed, CallbackInfo ci
   ) {
      if (MixinListener_J.update(state, stack, context, owner)) {
         ci.cancel();
      }
   }
}
