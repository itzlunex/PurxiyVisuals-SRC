package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YK;
import dev.purxiy.core.input.InputHelper_B;
import java.util.List;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_630.class})
public abstract class Skins3DPartMixin {
   @Shadow
   @Final
   private List<class_628> field_3663;

   @Inject(
      method = {"method_22702"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$compile(class_4665 pose, class_4588 out, int light, int overlay, int color, CallbackInfo callback) {
      if (MixinListener_YK.paint((class_630)(Object)this, pose, out, light, overlay, color)) {
         callback.cancel();
      } else if (InputHelper_B.active()) {
         InputHelper_B.compile(this.field_3663, pose, out, light, overlay, color);
         callback.cancel();
      }
   }
}
