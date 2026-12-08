package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class GameplayInteractionMixin {
   @WrapOperation(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1536()Z"
      )}
   )
   private boolean purxiy$attackClick(class_310 client, Operation<Boolean> original) {
      return ModuleListener_T.allowAttackClick(client) && (Boolean)original.call(new Object[]{client});
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void purxiy$startAttack(CallbackInfoReturnable<Boolean> callback) {
      ModuleListener_T.startAttack((class_310)(Object)this);
   }

   @Inject(
      method = {"method_1508"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_6115()Z",
         ordinal = 0
      )}
   )
   private void purxiy$attack(CallbackInfo ci) {
      ModuleListener_T.beforeAttack((class_310)(Object)this);
   }

   @ModifyConstant(
      method = {"method_1583"},
      constant = {@Constant(
         intValue = 4
      )},
      require = 1,
      allow = 1
   )
   private int purxiy$repeat(int original) {
      return ModuleListener_T.repeatUse(original);
   }
}
