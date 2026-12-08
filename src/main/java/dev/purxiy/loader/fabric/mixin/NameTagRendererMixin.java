package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_U;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_897.class})
public abstract class NameTagRendererMixin {
   private static final String SUBMIT_NAME_TAG = "Lnet/minecraft/client/renderer/entity/EntityRenderer;submitNameTag(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V";

   @WrapOperation(
      method = {"method_3936"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_897;method_3926(Lnet/minecraft/class_10017;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"
      )}
   )
   private void purxiy$nameTag(
      class_897<?, ?> renderer, class_10017 state, class_4587 poseStack, class_11659 collector, class_12075 camera, Operation<Void> original
   ) {
      if (!MixinListener_U.capture(state, poseStack)) {
         original.call(new Object[]{renderer, state, poseStack, collector, camera});
      }
   }
}
