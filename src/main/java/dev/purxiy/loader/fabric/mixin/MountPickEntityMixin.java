package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class MountPickEntityMixin {
   private static boolean purxiy$localClient(class_1297 self) {
      class_310 client = class_310.method_1551();
      return client != null && client.method_18854() && self == client.field_1724;
   }

   @Inject(
      method = {"method_5828"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$driverView(float delta, CallbackInfoReturnable<class_243> cir) {
      class_1297 self = (class_1297)(Object)this;
      if (purxiy$localClient(self) && MixinListener_M.applies(self)) {
         cir.setReturnValue(MixinListener_M.view(self));
      }
   }

   @Inject(
      method = {"method_75117"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$driverHeadView(CallbackInfoReturnable<class_243> cir) {
      class_1297 self = (class_1297)(Object)this;
      if (purxiy$localClient(self) && MixinListener_M.applies(self)) {
         cir.setReturnValue(MixinListener_M.view(self));
      }
   }

   @Inject(
      method = {"method_5836(F)Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$driverEye(float delta, CallbackInfoReturnable<class_243> cir) {
      class_1297 self = (class_1297)(Object)this;
      if (purxiy$localClient(self) && MixinListener_M.applies(self)) {
         cir.setReturnValue(MixinListener_M.eye(self, (class_243)cir.getReturnValue()));
      }
   }

   @Inject(
      method = {"method_33571()Lnet/minecraft/class_243;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$driverEyeNow(CallbackInfoReturnable<class_243> cir) {
      class_1297 self = (class_1297)(Object)this;
      if (purxiy$localClient(self) && MixinListener_M.applies(self)) {
         cir.setReturnValue(MixinListener_M.eye(self, (class_243)cir.getReturnValue()));
      }
   }
}
