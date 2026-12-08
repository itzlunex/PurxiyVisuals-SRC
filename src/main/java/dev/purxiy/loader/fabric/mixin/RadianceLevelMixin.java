package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.fabric.bridge.MixinListener_YA;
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
public abstract class RadianceLevelMixin {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void purxiy$radianceFrame(
      class_9922 allocator,
      class_9779 deltaTracker,
      boolean renderOutline,
      class_4184 camera,
      Matrix4f view,
      Matrix4f projection,
      Matrix4f cullingProjection,
      GpuBufferSlice fog,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      MixinListener_YA.beginFrame(view, projection);
   }

   @Inject(
      method = {"method_22710"},
      at = {@At("RETURN")}
   )
   private void purxiy$radianceLevelDone(
      class_9922 allocator,
      class_9779 deltaTracker,
      boolean renderOutline,
      class_4184 camera,
      Matrix4f view,
      Matrix4f projection,
      Matrix4f cullingProjection,
      GpuBufferSlice fog,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      MixinListener_YA.endLevel();
   }
}
