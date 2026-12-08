package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.hud.HudHelper_C;
import dev.purxiy.hud.HudHelper_P;
import net.minecraft.class_1041;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class HudMouseMixin {
   @Inject(
      method = {"method_1601"},
      at = {@At("HEAD")}
   )
   private void count(long window, class_11910 button, int action, CallbackInfo callback) {
      class_310 client = class_310.method_1551();
      if (window == client.method_22683().method_4490() && button.comp_4801() == 0 && action == 0) {
         HudHelper_P.release();
      }

      if (action == 1 && window == client.method_22683().method_4490() && client.field_1755 == null) {
         HudHelper_C.onClick(button.comp_4801());
      }
   }

   @Inject(
      method = {"method_1600"},
      at = {@At("TAIL")}
   )
   private void drag(long window, double x, double y, CallbackInfo callback) {
      class_310 client = class_310.method_1551();
      class_1041 display = client.method_22683();
      if (window == display.method_4490()) {
         HudHelper_P.drag(x * (double)display.method_4486() / (double)display.method_4480(), y * (double)display.method_4502() / (double)display.method_4507());
      }
   }
}
