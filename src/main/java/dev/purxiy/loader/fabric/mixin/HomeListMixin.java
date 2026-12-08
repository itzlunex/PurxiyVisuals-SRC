package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import net.minecraft.class_332;
import net.minecraft.class_350;
import net.minecraft.class_364;
import net.minecraft.class_8021;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_350.class})
public abstract class HomeListMixin {
   @Shadow
   protected abstract boolean method_73379();

   @Inject(
      method = {"method_44397"},
      at = {@At("HEAD")}
   )
   private void purxiy$card(class_332 graphics, int mouseX, int mouseY, float partialTick, @Coerce class_8021 entry, CallbackInfo ci) {
      if (MixinListener_YM.active()) {
         class_350<?> self = (class_350<?>)(Object)this;
         Object chosen = self.method_25334();
         boolean selected = this.method_73379() && chosen == entry;
         boolean hovered = self.method_25405((double)mouseX, (double)mouseY) && ((class_364)entry).method_25405((double)mouseX, (double)mouseY);
         MixinListener_YM.listRow(self, entry, selected, hovered);
      }
   }

   @Inject(
      method = {"method_44398"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void purxiy$selection(class_332 graphics, @Coerce class_8021 entry, int color, CallbackInfo ci) {
      if (MixinListener_YM.active() && MixinListener_YM.hidesSelection((class_350<?>)(Object)this)) {
         ci.cancel();
      }
   }
}
