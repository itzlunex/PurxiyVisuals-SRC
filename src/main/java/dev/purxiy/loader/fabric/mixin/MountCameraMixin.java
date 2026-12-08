package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_M;
import net.minecraft.class_1297;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_4184.class})
public abstract class MountCameraMixin {
   @Shadow
   private class_1297 field_18711;
   @Shadow
   private boolean field_18719;
   @Shadow
   private float field_47549;

   @ModifyArgs(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19327(DDD)V"
      )
   )
   private void purxiy$mountFocus(Args args) {
      double[] at = new double[]{(Double)args.get(0), (Double)args.get(1), (Double)args.get(2)};
      MixinListener_M.cameraPosition(this.field_18711, this.field_18719, this.field_47549, at);

      for (int i = 0; i < 3; i++) {
         if (!Double.isFinite(at[i])) {
            throw new IllegalStateException("Invalid garage camera");
         }

         args.set(i, at[i]);
      }
   }

   @ModifyArgs(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19325(FF)V",
         ordinal = 1
      )
   )
   private void purxiy$drivingView(Args args) {
      float[] rotation = new float[]{(Float)args.get(0), (Float)args.get(1)};
      MixinListener_M.cameraRotation(this.field_18711, this.field_47549, rotation);

      for (int i = 0; i < 2; i++) {
         if (!Float.isFinite(rotation[i])) {
            throw new IllegalStateException("Invalid garage rotation");
         }

         args.set(i, rotation[i]);
      }
   }

   @ModifyArg(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19318(F)F"
      ),
      index = 0
   )
   private float purxiy$mountDistance(float original) {
      return MixinListener_M.cameraDistance(this.field_18711, this.field_18719, this.field_47549, original);
   }
}
