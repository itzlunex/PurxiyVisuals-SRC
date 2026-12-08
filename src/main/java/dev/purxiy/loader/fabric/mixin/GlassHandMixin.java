package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_YQ;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_759.class},
   priority = 1100
)
public abstract class GlassHandMixin {
   private static final String RENDER_ARM_WITH_ITEM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V";

   @Inject(
      method = {"method_22976"},
      at = {@At("HEAD")}
   )
   private void purxiy$glassHands(float partialTick, class_4587 poseStack, class_11659 collector, class_746 player, int light, CallbackInfo ci) {
      MixinListener_YQ.beginHands(light);
   }

   @WrapOperation(
      method = {"method_22976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )}
   )
   private void purxiy$glassHand(
      class_759 renderer,
      class_742 player,
      float partialTick,
      float pitch,
      class_1268 hand,
      float attack,
      class_1799 stack,
      float equip,
      class_4587 poseStack,
      class_11659 collector,
      int light,
      Operation<Void> original
   ) {
      original.call(new Object[]{renderer, player, partialTick, pitch, hand, attack, stack, equip, poseStack, MixinListener_YQ.handCollector(collector), light});
   }
}
