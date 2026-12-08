package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_V;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_12076;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9975.class})
public abstract class SkyRendererMixin {
   @Inject(
      method = {"method_74926"},
      at = {@At("RETURN")}
   )
   private void purxiy$extract(class_638 level, float partialTick, class_4184 camera, class_12076 state, CallbackInfo ci) {
      MixinListener_Y1.extract(level, state);
      state.field_63097 = MixinListener_V.nature(state.field_63097, "sky");
   }
}
