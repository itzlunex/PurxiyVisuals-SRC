package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_YC;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public abstract class LowFireScreenMixin {
   private static final String RENDER_FIRE = "Lnet/minecraft/client/renderer/ScreenEffectRenderer;renderFire(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V";

   @WrapOperation(
      method = {"method_23067"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4603;method_23070(Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;Lnet/minecraft/class_1058;)V"
      )}
   )
   private void purxiy$lowFire(class_4587 poseStack, class_4597 buffers, class_1058 sprite, Operation<Void> original) {
      if (!MixinListener_YC.replacesOverlay()) {
         float drop = MixinListener_YC.vanillaDrop();
         poseStack.method_22903();
         poseStack.method_46416(0.0F, -drop, 0.0F);
         original.call(new Object[]{poseStack, buffers, sprite});
         poseStack.method_22909();
      }
   }

   @Inject(
      method = {"method_23067"},
      at = {@At("TAIL")}
   )
   private void purxiy$drawLowFire(boolean sleeping, float partialTick, class_11659 collector, CallbackInfo ci) {
      MixinListener_YC.render(sleeping);
   }
}
