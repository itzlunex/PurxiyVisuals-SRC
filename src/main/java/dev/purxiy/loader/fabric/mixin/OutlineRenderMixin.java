package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_11658;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class OutlineRenderMixin {
   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void purxiy$outlineFrame(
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
   }

   @Inject(
      method = {"method_74923"},
      at = {@At("RETURN")}
   )
   private void purxiy$extractOutline(class_4184 camera, class_11658 state, CallbackInfo ci) {
      MixinListener_Y1.extractOutline(state.field_63083);
   }

   @Inject(
      method = {"method_62210"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$outline(class_4598 bufferSource, class_4587 poseStack, boolean translucent, class_11658 state, CallbackInfo ci) {
      if (MixinListener_Y1.renderOutline(translucent, state.field_63082.field_63078)) {
         ci.cancel();
      }
   }
}
