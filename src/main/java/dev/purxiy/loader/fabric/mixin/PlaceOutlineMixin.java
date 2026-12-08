package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import net.minecraft.class_12074;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class PlaceOutlineMixin {
   @Unique
   private boolean purxiy$placeFollows;

   @Inject(
      method = {"method_22712"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeOutline(
      class_4587 poseStack, class_4588 consumer, double cameraX, double cameraY, double cameraZ, class_12074 state, int color, float width, CallbackInfo ci
   ) {
      poseStack.method_22903();
      this.purxiy$placeFollows = true;
      MixinListener_G.follow(state.comp_4932(), poseStack, cameraX, cameraY, cameraZ);
   }

   @Inject(
      method = {"method_22712"},
      at = {@At("RETURN")}
   )
   private void purxiy$placeOutlineEnd(
      class_4587 poseStack, class_4588 consumer, double cameraX, double cameraY, double cameraZ, class_12074 state, int color, float width, CallbackInfo ci
   ) {
      if (this.purxiy$placeFollows) {
         this.purxiy$placeFollows = false;
         poseStack.method_22909();
      }
   }
}
