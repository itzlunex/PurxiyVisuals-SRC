package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import dev.purxiy.loader.fabric.bridge.MixinListener_YX;
import dev.purxiy.loader.fabric.bridge.MixinListener_YY;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_572;
import net.minecraft.class_972;
import net.minecraft.class_11683.class_11792;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_972.class})
public abstract class CapeLayerMixin {
   @Shadow
   @Final
   private class_572<class_10055> field_53206;

   @WrapOperation(
      method = {"method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73489(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_11683$class_11792;)V"
      )}
   )
   private void purxiy$cape(
      class_11659 collector,
      class_3879<?> model,
      Object state,
      class_4587 poses,
      class_1921 type,
      int light,
      int overlay,
      int outline,
      @Nullable class_11792 crumbling,
      Operation<Void> original
   ) {
      if (state instanceof class_10055 seated && MixinListener_YX.inClosedCabin(seated)) {
         return;
      }

      if (!(state instanceof class_10055 avatar) || !MixinListener_YR.wears(avatar.field_53520)) {
         original.call(new Object[]{collector, model, state, poses, type, light, overlay, outline, crumbling});
         return;
      }

      if (MixinListener_YY.active()) {
         MixinListener_YY.submit(this.field_53206, avatar, poses, collector, light, outline);
      } else {
         original.call(new Object[]{collector, model, state, poses, type, light, overlay, outline, crumbling});
         collector.method_73489(
            this.field_53206, avatar, poses, class_12249.method_76014(class_2960.method_60655("purxiy", "cape/glow")), light, class_4608.field_21444, 0, null
         );
      }
   }
}
