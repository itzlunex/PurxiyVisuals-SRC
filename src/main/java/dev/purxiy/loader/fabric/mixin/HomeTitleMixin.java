package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_D;
import dev.purxiy.loader.fabric.bridge.MixinListener_L;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8020;
import net.minecraft.class_8519;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_442.class})
public abstract class HomeTitleMixin extends class_437 {
   @Shadow
   private boolean field_18222;
   @Shadow
   @Nullable
   private class_8519 field_2586;

   protected HomeTitleMixin(class_2561 title) {
      super(title);
   }

   @Inject(
      method = {"method_25426"},
      at = {@At("HEAD")}
   )
   private void purxiy$noFade(CallbackInfo ci) {
      if (MixinListener_YM.skins(this)) {
         this.field_18222 = false;
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8020;method_48209(Lnet/minecraft/class_332;IF)V"
      )}
   )
   private void purxiy$logo(class_8020 logo, class_332 graphics, int width, float alpha, Operation<Void> original) {
      if (!MixinListener_YM.active()) {
         original.call(new Object[]{logo, graphics, width, alpha});
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8519;method_51453(Lnet/minecraft/class_332;ILnet/minecraft/class_327;F)V"
      )}
   )
   private void purxiy$splash(class_8519 splash, class_332 graphics, int width, class_327 font, float alpha, Operation<Void> original) {
      if (!MixinListener_YM.active()) {
         original.call(new Object[]{splash, graphics, width, font, alpha});
      }
   }

   @WrapOperation(
      method = {"method_25394"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_25303(Lnet/minecraft/class_327;Ljava/lang/String;III)V"
      )}
   )
   private void purxiy$version(class_332 graphics, class_327 font, String text, int x, int y, int color, Operation<Void> original) {
      if (!MixinListener_YM.active()) {
         original.call(new Object[]{graphics, font, text, x, y, color});
      }
   }

   @Inject(
      method = {"method_25394"},
      at = {@At("TAIL")}
   )
   private void purxiy$chrome(class_332 graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (MixinListener_YM.active()) {
         class_8519 line = this.field_2586;
         MixinListener_L.render((class_442)(Object)this, line == null ? null : ((HomeSplashAccessor)(Object)line).purxiy$text());
      }
   }

   @ModifyVariable(
      method = {"method_25394"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private int purxiy$maskX(int mouseX) {
      return MixinListener_YM.skins(this) ? MixinListener_L.maskPointer(mouseX) : mouseX;
   }

   @ModifyVariable(
      method = {"method_25394"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 1
   )
   private int purxiy$maskY(int mouseY) {
      return MixinListener_YM.skins(this) ? MixinListener_L.maskPointer(mouseY) : mouseY;
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$plant(class_11909 event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
      if (!cir.getReturnValueZ() && event.method_74245() == 0 && MixinListener_YM.skins(this) && MixinListener_D.plant(event.comp_4798(), event.comp_4799())) {
         cir.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$click(class_11909 event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
      if (MixinListener_YM.skins(this) && MixinListener_L.mouseClicked(event.comp_4798(), event.comp_4799(), event.method_74245())) {
         cir.setReturnValue(true);
      }
   }
}
