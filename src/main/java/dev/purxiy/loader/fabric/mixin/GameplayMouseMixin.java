package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class GameplayMouseMixin {
   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$button(long window, class_11910 info, int action, CallbackInfo ci) {
      if (window == class_310.method_1551().method_22683().method_4490()) {
         ModuleListener_T.mouseButton(info.comp_4801(), action);
         if (ModuleListener_T.interceptMouse(info.comp_4801(), action)) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$scroll(long window, double x, double y, CallbackInfo ci) {
      if (window == class_310.method_1551().method_22683().method_4490() && ModuleListener_T.scroll(x, y)) {
         ci.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"method_1606"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_312;field_1789:D"
      ), @At(
         value = "FIELD",
         target = "Lnet/minecraft/class_312;field_1787:D"
      )}
   )
   private double purxiy$mouse(double original) {
      return ModuleListener_T.mouse(original);
   }
}
