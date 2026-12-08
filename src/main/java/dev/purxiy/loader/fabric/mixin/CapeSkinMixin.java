package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.LoaderHost;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class CapeSkinMixin {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void purxiy$cape(class_11890 avatar, class_10055 state, float partialTick, CallbackInfo ci) {
      if (avatar == class_310.method_1551().field_1724 && LoaderHost.moduleActive("cape")) {
         class_8685 dressed = MixinListener_YR.dress(state.field_53520);
         if (dressed != state.field_53520) {
            state.field_53520 = dressed;
            state.field_53532 = true;
            MixinListener_YR.chest(state.field_53418);
         }
      }
   }
}
