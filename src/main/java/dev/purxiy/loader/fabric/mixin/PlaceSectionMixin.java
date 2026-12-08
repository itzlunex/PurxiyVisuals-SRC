package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import net.minecraft.class_11516;
import net.minecraft.class_11517;
import net.minecraft.class_4076;
import net.minecraft.class_6850;
import net.minecraft.class_846.class_851;
import net.minecraft.class_846.class_851.class_4577;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_851.class})
public abstract class PlaceSectionMixin {
   @Shadow
   public abstract long method_62975();

   @Inject(
      method = {"method_3674"},
      at = {@At("HEAD")}
   )
   private void purxiy$placeCopied(class_6850 cache, CallbackInfoReturnable<class_4577> cir) {
      long node = this.method_62975();
      MixinListener_G.sectionCopied(class_4076.method_18686(node), class_4076.method_18689(node), class_4076.method_18690(node));
   }

   @Inject(
      method = {"method_72049"},
      at = {@At("RETURN")}
   )
   private void purxiy$placeMeshed(class_11517 mesh, CallbackInfo ci) {
      if (mesh != class_11516.field_60935) {
         long node = this.method_62975();
         MixinListener_G.sectionMeshed(class_4076.method_18686(node), class_4076.method_18689(node), class_4076.method_18690(node));
      }
   }
}
