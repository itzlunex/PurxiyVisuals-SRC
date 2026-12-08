package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_743.class})
public abstract class GameplayInputMixin extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("RETURN")}
   )
   private void purxiy$input(CallbackInfo ci) {
      class_10185 next = ModuleListener_T.input(this.field_54155);
      if (next != this.field_54155) {
         this.field_54155 = next;
         this.field_55868 = new class_241(
               (next.comp_3161() ? 1.0F : 0.0F) - (next.comp_3162() ? 1.0F : 0.0F), (next.comp_3159() ? 1.0F : 0.0F) - (next.comp_3160() ? 1.0F : 0.0F)
            )
            .method_35581();
      }
   }
}
