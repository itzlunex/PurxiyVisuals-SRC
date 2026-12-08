package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.purxiy.loader.fabric.bridge.MixinListener_YB;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import dev.purxiy.loader.fabric.bridge.MixinListener_YU;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public abstract class HandRendererMixin {
   private static final String RENDER_ARM_WITH_ITEM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V";
   private static final String SWING_ARM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V";
   private static final String RENDER_PLAYER_ARM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderPlayerArm(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IFFLnet/minecraft/world/entity/HumanoidArm;)V";
   private static final String ROTATION_DEGREES = "Lcom/mojang/math/Axis;rotationDegrees(F)Lorg/joml/Quaternionf;";
   private static final String ITEM_SWAP_SCALE = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F";
   private static final String INSTANT_REPLACE = "Lnet/minecraft/client/renderer/ItemInHandRenderer;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z";
   @Shadow
   @Final
   private class_898 field_4046;

   @Inject(
      method = {"method_22976"},
      at = {@At("HEAD")}
   )
   private void purxiy$handsBegin(float partialTick, class_4587 poseStack, class_11659 collector, class_746 player, int light, CallbackInfo ci) {
      MixinListener_YB.beginHands(poseStack, partialTick, player);
      MixinListener_YH.beginHands(light, ModuleListener_T.claimed("hand-studio"));
   }

   @ModifyArg(
      method = {"method_22976"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7833;rotationDegrees(F)Lorg/joml/Quaternionf;",
         ordinal = 0
      )
   )
   private float purxiy$swayPitch(float degrees) {
      return MixinListener_YB.swayPitch(degrees);
   }

   @ModifyArg(
      method = {"method_22976"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7833;rotationDegrees(F)Lorg/joml/Quaternionf;",
         ordinal = 1
      )
   )
   private float purxiy$swayYaw(float degrees) {
      return MixinListener_YB.swayYaw(degrees);
   }

   @WrapOperation(
      method = {"method_22976"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )}
   )
   private void purxiy$hand(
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
      class_1799 shown = stack;
      float lowered = equip;
      class_1799 preview = MixinListener_YB.preview(hand);
      if (preview != null) {
         shown = preview;
         lowered = 0.0F;
      }

      if (hand == class_1268.field_5808 && ModuleListener_T.claimed("hand-studio")) {
         lowered = MixinListener_YB.studioLowered(shown);
      }

      if (hand == class_1268.field_5808) {
         MixinListener_YB.traceLowered(lowered);
      }

      if (!shown.method_7960() || MixinListener_YB.emptyHandShown()) {
         lowered = MixinListener_YB.equip(hand, lowered);
         class_1306 arm = hand == class_1268.field_5808 ? player.method_6068() : player.method_6068().method_5928();
         int side = arm == class_1306.field_6183 ? 1 : -1;
         poseStack.method_22903();
         MixinListener_YB.place(poseStack, hand, side);
         class_11659 target = MixinListener_YH.collector(hand, collector);

         try {
            if (!MixinListener_YU.render(player, hand, shown, attack, lowered, poseStack, target, light, this.field_4046)) {
               original.call(new Object[]{renderer, player, partialTick, pitch, hand, attack, shown, lowered, poseStack, target, light});
            }
         } finally {
            MixinListener_YH.endHand();
            poseStack.method_22909();
         }
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65816(FLnet/minecraft/class_4587;ILnet/minecraft/class_1306;)V"
      )}
   )
   private void purxiy$swing(
      class_759 renderer, float attack, class_4587 poseStack, int side, class_1306 arm, Operation<Void> original, @Local(argsOnly = true) class_1268 hand
   ) {
      if (!MixinListener_YB.swingItem(poseStack, hand, side)) {
         original.call(new Object[]{renderer, attack, poseStack, side, arm});
      }
   }

   @WrapOperation(
      method = {"method_3228"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"
      )}
   )
   private void purxiy$arm(
      class_759 renderer,
      class_4587 poseStack,
      class_11659 collector,
      int light,
      float equip,
      float attack,
      class_1306 arm,
      Operation<Void> original,
      @Local(argsOnly = true) class_1268 hand
   ) {
      class_742 player = class_310.method_1551().field_1724;
      if (MixinListener_YB.swingsOwned() && player != null) {
         boolean right = arm == class_1306.field_6183;
         MixinListener_YB.armPose(poseStack, hand, right ? 1 : -1, equip);
         class_1007<class_742> avatar = this.field_4046.method_74405(player);
         class_2960 skin = player.method_52814().comp_1626().comp_3627();
         if (right) {
            avatar.method_4220(poseStack, collector, light, skin, player.method_74091(class_1664.field_7570));
         } else {
            avatar.method_4221(poseStack, collector, light, skin, player.method_74091(class_1664.field_7568));
         }
      } else {
         original.call(new Object[]{renderer, poseStack, collector, light, equip, attack, arm});
      }
   }

   @WrapOperation(
      method = {"method_3220"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_75194(F)F"
      )}
   )
   private float purxiy$cooldownDip(class_746 player, float partialTick, Operation<Float> original) {
      return MixinListener_YB.cooldownDip() ? (Float)original.call(new Object[]{player, partialTick}) : 1.0F;
   }

   @WrapOperation(
      method = {"method_3220"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65910(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z"
      )}
   )
   private boolean purxiy$instantSwitch(class_759 renderer, class_1799 shown, class_1799 held, Operation<Boolean> original) {
      return MixinListener_YB.instantSwitch() || (Boolean)original.call(new Object[]{renderer, shown, held});
   }
}
