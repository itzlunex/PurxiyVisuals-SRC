package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import net.minecraft.class_2583;
import net.minecraft.class_327;
import net.minecraft.class_5224;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_327.class})
public abstract class NickFontMixin {
   @ModifyVariable(
      method = {"method_71795(Lnet/minecraft/class_5481;FFIZZI)Lnet/minecraft/class_327$class_11465;"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5481 purxiy$hideNames(class_5481 text) {
      return MixinListener_F.sequence(text);
   }

   @WrapOperation(
      method = {"method_71796(Ljava/lang/String;FFIZI)Lnet/minecraft/class_327$class_11465;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5223;method_27479(Ljava/lang/String;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z"
      )}
   )
   private boolean purxiy$hideNames(String text, class_2583 style, class_5224 sink, Operation<Boolean> original) {
      return MixinListener_F.active() ? MixinListener_F.iterate(text, style, sink) : (Boolean)original.call(new Object[]{text, style, sink});
   }

   @ModifyVariable(
      method = {"method_37296"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_5481 purxiy$hideOutlined(class_5481 text) {
      return MixinListener_F.sequence(text);
   }
}
