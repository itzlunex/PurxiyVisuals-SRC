package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.hud.HudHelper_Q;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class GameplayProjectionMixin {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void purxiy$projection(
      class_9922 allocator,
      class_9779 delta,
      boolean outline,
      class_4184 camera,
      Matrix4f view,
      Matrix4f projection,
      Matrix4f culling,
      GpuBufferSlice fog,
      Vector4f color,
      boolean sky,
      CallbackInfo callback
   ) {
      HudHelper_Q.beginFrame(camera, view, projection);
      MixinListener_Y1.view(camera, view, projection, fog);
   }
}
