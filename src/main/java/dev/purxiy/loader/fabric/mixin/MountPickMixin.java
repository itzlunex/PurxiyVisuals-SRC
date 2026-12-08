package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class MountPickMixin {
   @WrapOperation(
      method = {"method_3190"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;"
      )}
   )
   private class_239 purxiy$pickFromDriver(class_746 player, float delta, class_1297 camera, Operation<class_239> original) {
      return MixinListener_M.pick(camera, delta, () -> (class_239)original.call(new Object[]{player, delta, camera}));
   }
}
