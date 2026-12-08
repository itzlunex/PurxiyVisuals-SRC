package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YJ;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class ProfileGameModeMixin {
   @Unique
   @Nullable
   private class_2680 purxiy$clicked;
   @Unique
   @Nullable
   private class_2680 purxiy$front;

   @Inject(
      method = {"method_2899"},
      at = {@At("RETURN")}
   )
   private void purxiy$profileBreak(class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      if (cir.getReturnValueZ()) {
         MixinListener_YJ.onBlockBroken();
      }
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void purxiy$profileBeforeUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      class_310 mc = class_310.method_1551();
      this.purxiy$clicked = null;
      if (mc.field_1687 != null && player.method_5998(hand).method_7909() instanceof class_1747) {
         this.purxiy$clicked = mc.field_1687.method_8320(hit.method_17777());
         this.purxiy$front = mc.field_1687.method_8320(hit.method_17777().method_10093(hit.method_17780()));
      }
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("RETURN")}
   )
   private void purxiy$profileAfterUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> cir) {
      class_310 mc = class_310.method_1551();
      if (this.purxiy$clicked != null
         && mc.field_1687 != null
         && ((class_1269)cir.getReturnValue()).method_23665()
         && (
            mc.field_1687.method_8320(hit.method_17777()) != this.purxiy$clicked
               || mc.field_1687.method_8320(hit.method_17777().method_10093(hit.method_17780())) != this.purxiy$front
         )) {
         MixinListener_YJ.onBlockPlaced();
      }

      this.purxiy$clicked = null;
      this.purxiy$front = null;
   }
}
