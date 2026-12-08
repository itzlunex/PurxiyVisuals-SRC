package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import net.minecraft.class_898;
import net.minecraft.class_10017.class_11680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public abstract class AfterglowDispatcherMixin {
   private static final String RENDERER_SUBMIT = "Lnet/minecraft/client/renderer/entity/EntityRenderer;submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V";
   private static final String SUBMIT_SHADOW = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitShadow(Lcom/mojang/blaze3d/vertex/PoseStack;FLjava/util/List;)V";

   @Inject(
      method = {"method_72977"},
      at = {@At("RETURN")}
   )
   private void purxiy$extract(class_1297 entity, float partialTick, CallbackInfoReturnable<class_10017> cir) {
      MixinListener_YE.extract(entity, (class_10017)cir.getReturnValue());
   }

   @Inject(
      method = {"method_72976"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$beginSubmit(
      class_10017 state, class_12075 camera, double x, double y, double z, class_4587 poseStack, class_11659 collector, CallbackInfo ci
   ) {
      if (MixinListener_YE.beginSubmit(state, x, y, z)) {
         ci.cancel();
      }
   }

   @WrapOperation(
      method = {"method_72976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_897;method_3936(Lnet/minecraft/class_10017;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"
      )}
   )
   private void purxiy$dissolve(
      class_897<?, ?> renderer, class_10017 state, class_4587 poseStack, class_11659 collector, class_12075 camera, Operation<Void> original
   ) {
      original.call(new Object[]{renderer, state, poseStack, MixinListener_YE.collector(state, collector), camera});
   }

   @WrapOperation(
      method = {"method_72976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73479(Lnet/minecraft/class_4587;FLjava/util/List;)V"
      )}
   )
   private void purxiy$shadow(
      class_11659 collector, class_4587 poseStack, float radius, List<class_11680> pieces, Operation<Void> original, @Local(argsOnly = true) class_10017 state
   ) {
      original.call(new Object[]{collector, poseStack, radius, MixinListener_YE.shadow(state, pieces)});
   }
}
