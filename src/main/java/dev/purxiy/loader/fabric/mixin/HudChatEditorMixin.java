package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.hud.HudColumn;
import dev.purxiy.hud.HudHelper_P;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_408.class})
public abstract class HudChatEditorMixin {
   @Inject(
      method = {"method_25394"},
      at = {@At("TAIL")}
   )
   private void overlay(class_332 graphics, int x, int y, float partialTick, CallbackInfo callback) {
      HudColumn.renderOverlay(graphics, (class_408)(Object)this);
   }

   @Inject(
      method = {"method_25404"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void key(class_11908 event, CallbackInfoReturnable<Boolean> callback) {
      if (HudColumn.keyPressed(event.comp_4795())) {
         callback.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void press(class_11909 event, boolean repeated, CallbackInfoReturnable<Boolean> callback) {
      if (HudHelper_P.press(event.comp_4798(), event.comp_4799(), event.method_74245())) {
         callback.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25401"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void scroll(double x, double y, double horizontal, double vertical, CallbackInfoReturnable<Boolean> callback) {
      if (HudHelper_P.scroll(x, y, vertical)) {
         callback.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25432"},
      at = {@At("HEAD")}
   )
   private void close(CallbackInfo callback) {
      HudHelper_P.release();
   }
}
