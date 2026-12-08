package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_761;
import net.minecraft.class_9916;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_761.class})
public abstract class SkyPassMixin {
   @WrapOperation(
      method = {"method_62200"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9916;method_61929(Ljava/lang/Runnable;)V"
      )}
   )
   private void purxiy$skyPass(class_9916 pass, Runnable vanilla, Operation<Void> original, @Local(argsOnly = true) GpuBufferSlice fog) {
      original.call(new Object[]{pass, (Runnable)() -> {
         RenderSystem.setShaderFog(fog);
         if (!MixinListener_Y1.replaceSky()) {
            vanilla.run();
            MixinListener_Y1.skyOverlay();
         }
      }});
   }
}
