package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.core.input.InputHelper_B;
import dev.purxiy.core.input.InputListener_Q;
import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_630.class_628;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_630.class})
public abstract class CharacterBendMixin implements InputListener_Q {
   @Shadow
   @Final
   private List<class_628> field_3663;
   @Unique
   private float purxiy$bend;
   @Unique
   private float purxiy$bendDirection;

   @Override
   public float purxiy$bend() {
      return this.purxiy$bend;
   }

   @Override
   public float purxiy$bendDirection() {
      return this.purxiy$bendDirection;
   }

   @Override
   public void purxiy$bend(float angle, float direction) {
      this.purxiy$bend = angle;
      this.purxiy$bendDirection = direction;
   }

   @Inject(
      method = {"method_41923"},
      at = {@At("TAIL")}
   )
   private void purxiy$straighten(CallbackInfo ci) {
      this.purxiy$bend = 0.0F;
   }

   @Inject(
      method = {"method_22699(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"},
      at = {@At("HEAD")}
   )
   private void purxiy$bendBegin(class_4587 poseStack, class_4588 consumer, int light, int overlay, int color, CallbackInfo ci) {
      if (this.purxiy$bend != 0.0F) {
         InputHelper_B.begin(this, this.field_3663, this.purxiy$bend, this.purxiy$bendDirection);
      }
   }

   @Inject(
      method = {"method_22699(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"},
      at = {@At("RETURN")}
   )
   private void purxiy$bendEnd(class_4587 poseStack, class_4588 consumer, int light, int overlay, int color, CallbackInfo ci) {
      if (this.purxiy$bend != 0.0F) {
         InputHelper_B.end(this);
      }
   }
}
