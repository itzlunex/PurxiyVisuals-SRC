package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.loader.fabric.module.ModuleShieldHistoryWindow;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public abstract class GameplayCombatMixin {
   @Inject(
      method = {"method_2897"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$sustain(class_1657 player, CallbackInfo ci) {
      if (player instanceof class_746 local && ModuleListener_T.sustainUse(local)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void purxiy$attacked(class_1657 player, class_1297 target, CallbackInfo ci) {
      ModuleShieldHistoryWindow.attacked(player, target);
      ModuleListener_T.actualAttack(player, target);
   }

   @Inject(
      method = {"method_2906"},
      at = {@At("HEAD")}
   )
   private void purxiy$inventory(int menu, int slot, int button, class_1713 type, class_1657 player, CallbackInfo ci) {
      if (player instanceof class_746 local) {
         ModuleShieldHistoryWindow.clicked(local);
      }
   }
}
