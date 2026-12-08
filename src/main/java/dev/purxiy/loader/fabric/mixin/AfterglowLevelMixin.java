package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_898;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class AfterglowLevelMixin {
   @Shadow
   @Final
   private class_898 field_4109;
   @Shadow
   @Final
   private class_9960 field_53081;

   @Inject(
      method = {"method_22710"},
      at = {@At("HEAD")}
   )
   private void purxiy$afterglowFrame(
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
      MixinListener_YE.beginFrame();
   }

   @Inject(
      method = {"method_72916"},
      at = {@At("TAIL")}
   )
   private void purxiy$afterglowGhosts(class_4587 poseStack, class_11658 state, class_11659 collector, CallbackInfo ci) {
      MixinListener_YE.submitGhosts(this.field_4109, state, poseStack, collector);
   }

   @Inject(
      method = {"method_62201"},
      at = {@At("TAIL")}
   )
   private void purxiy$afterglowLight(class_9909 frame, GpuBufferSlice fog, CallbackInfo ci) {
      MixinListener_YE.addPass(frame, this.field_53081, fog);
   }
}
