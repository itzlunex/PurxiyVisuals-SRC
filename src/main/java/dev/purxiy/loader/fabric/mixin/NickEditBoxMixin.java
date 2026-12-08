package dev.purxiy.loader.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_5481;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_342.class})
public abstract class NickEditBoxMixin {
   @Shadow
   private String field_2092;
   @Shadow
   private int field_2103;
   @Shadow
   @Nullable
   private String field_2106;
   @Unique
   @Nullable
   private MixinListener_F.x purxiy$mask;
   @Unique
   @Nullable
   private String purxiy$maskValue;
   @Unique
   @Nullable
   private String purxiy$maskSuggestion;
   @Unique
   private int purxiy$maskGeneration = -1;

   @Unique
   @Nullable
   private MixinListener_F.x purxiy$mask() {
      if (!MixinListener_F.active()) {
         return null;
      } else {
         int generation = MixinListener_F.generation();
         if (this.field_2092 != this.purxiy$maskValue || this.field_2106 != this.purxiy$maskSuggestion || generation != this.purxiy$maskGeneration) {
            this.purxiy$maskValue = this.field_2092;
            this.purxiy$maskSuggestion = this.field_2106;
            this.purxiy$maskGeneration = generation;
            this.purxiy$mask = MixinListener_F.x.of(this.field_2092, this.field_2106);
         }

         return this.purxiy$mask;
      }
   }

   @WrapOperation(
      method = {"method_48579"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_342;method_73211(Ljava/lang/String;I)Lnet/minecraft/class_5481;"
      )}
   )
   private class_5481 purxiy$maskText(class_342 self, String text, int offset, Operation<class_5481> original) {
      class_5481 formatted = (class_5481)original.call(new Object[]{self, text, offset});
      MixinListener_F.x mask = this.purxiy$mask();
      return mask == null ? formatted : mask.segment(formatted, offset);
   }

   @WrapOperation(
      method = {"method_48579"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_327;method_1727(Ljava/lang/String;)I"
      )}
   )
   private int purxiy$maskSelection(class_327 font, String text, Operation<Integer> original) {
      MixinListener_F.x mask = this.purxiy$mask();
      return mask == null ? (Integer)original.call(new Object[]{font, text}) : font.method_30880(mask.segment(text, this.field_2103));
   }

   @WrapOperation(
      method = {"method_48579"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_51433(Lnet/minecraft/class_327;Ljava/lang/String;IIIZ)V"
      )}
   )
   private void purxiy$maskSuggestion(
      class_332 graphics, class_327 font, @Nullable String text, int x, int y, int color, boolean shadow, Operation<Void> original
   ) {
      MixinListener_F.x mask = text != null && text == this.field_2106 ? this.purxiy$mask() : null;
      if (mask != null) {
         graphics.method_51430(font, mask.segment(text, this.field_2092.length()), x, y, color, shadow);
      } else {
         original.call(new Object[]{graphics, font, text, x, y, color, shadow});
      }
   }
}
