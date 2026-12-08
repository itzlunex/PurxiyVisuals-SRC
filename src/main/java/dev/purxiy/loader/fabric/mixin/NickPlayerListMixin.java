package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import net.minecraft.class_2703;
import net.minecraft.class_634;
import net.minecraft.class_2703.class_2705;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class NickPlayerListMixin {
   @Inject(
      method = {"method_11113"},
      at = {@At("TAIL")}
   )
   private void purxiy$playersChanged(class_2703 packet, CallbackInfo ci) {
      for (class_2705 entry : packet.method_46330()) {
         MixinListener_F.meet(entry.comp_1107());
      }

      if (!packet.method_46330().isEmpty()) {
         MixinListener_F.playersChanged();
      }
   }
}
