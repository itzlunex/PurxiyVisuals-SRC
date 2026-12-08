package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.fabric.bridge.MixinListener_YB;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import net.minecraft.class_11279;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class HandFrameMixin {
   private static final String HUD_PROJECTION = "Lnet/minecraft/client/renderer/CachedPerspectiveProjectionMatrixBuffer;getBuffer(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;";

   @Inject(
      method = {"method_3188"},
      at = {@At("HEAD")}
   )
   private void purxiy$handFrame(class_9779 deltaTracker, CallbackInfo ci) {
      MixinListener_YB.frame();
   }

   @WrapOperation(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11279;method_71095(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )}
   )
   private GpuBufferSlice purxiy$handProjection(class_11279 buffer, int width, int height, float fov, Operation<GpuBufferSlice> original) {
      MixinListener_YH.hudProjection(width, height, fov);
      return (GpuBufferSlice)original.call(new Object[]{buffer, width, height, fov});
   }
}
