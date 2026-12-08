package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_S;
import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_5348;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public abstract class FakeStatsSidebarMixin {
   @Inject(
      method = {"method_1757"},
      at = {@At("HEAD")}
   )
   private void purxiy$beginSidebar(class_332 graphics, class_266 objective, CallbackInfo ci) {
      MixinListener_S.beginSidebar();
   }

   @WrapOperation(
      method = {"method_1757"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_327;method_27525(Lnet/minecraft/class_5348;)I",
         ordinal = 1
      )}
   )
   private int purxiy$lineWidth(class_327 font, class_5348 text, Operation<Integer> original) {
      return (Integer)original.call(new Object[]{font, text instanceof class_2561 line ? MixinListener_S.lineForWidth(line) : text});
   }

   @ModifyArg(
      method = {"method_1757"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V",
         ordinal = 1
      ),
      index = 1
   )
   private class_2561 purxiy$lineText(class_2561 line) {
      return MixinListener_S.lineForDraw(line);
   }
}
