package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YQ;
import net.minecraft.class_1007;
import net.minecraft.class_591;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class GlassAvatarMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void purxiy$glassBody(class_5618 context, boolean slim, CallbackInfo ci) {
      MixinListener_YQ.playerModel((class_591)((class_1007)(Object)this).method_4038());
   }
}
