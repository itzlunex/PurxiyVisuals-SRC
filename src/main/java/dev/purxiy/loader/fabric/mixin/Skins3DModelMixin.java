package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YD;
import dev.purxiy.core.contract.ContractListener_H;
import net.minecraft.class_10055;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class Skins3DModelMixin implements ContractListener_H {
   @Unique
   private boolean purxiy$body;
   @Unique
   private boolean purxiy$slim;

   @Override
   public boolean purxiy$body() {
      return this.purxiy$body;
   }

   @Override
   public boolean purxiy$slim() {
      return this.purxiy$slim;
   }

   @Override
   public void purxiy$body(boolean slim) {
      this.purxiy$body = true;
      this.purxiy$slim = slim;
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$voxels(class_10055 state, CallbackInfo ci) {
      class_591 model = (class_591)(Object)this;
      MixinListener_YD.shape(model, state);
      MixinListener_YD.pose(model, state);
   }
}
