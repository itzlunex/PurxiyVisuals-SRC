package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.LoaderHost;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_12077;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4066;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9976;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9976.class})
public abstract class WeatherEffectMixin {
   @Inject(
      method = {"method_62315"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$precipitation(class_1937 level, int ticks, float partialTick, class_243 camera, class_12077 state, CallbackInfo ci) {
      if (LoaderHost.moduleActive("weather") && !ModuleListener_T.claimed("mirror-capture")) {
         state.field_63103 = 0.0F;
         state.field_63101.clear();
         state.field_63102.clear();
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_62319"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$rainSound(class_638 level, class_4184 camera, int ticks, class_4066 particles, int radius, CallbackInfo ci) {
      if (LoaderHost.moduleActive("weather")) {
         ci.cancel();
      }
   }
}
