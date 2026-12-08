package dev.purxiy.loader.fabric.mixin;

import com.mojang.blaze3d.shaders.ShaderType;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import net.minecraft.class_10151;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_10151.class})
public abstract class OwnedShaderMixin {
   @Inject(
      method = {"method_68496"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$owned(class_2960 name, ShaderType type, CallbackInfoReturnable<String> callback) {
      String source = MixinSHA256.shader(name, type);
      if (source != null) {
         callback.setReturnValue(source);
      }
   }
}
