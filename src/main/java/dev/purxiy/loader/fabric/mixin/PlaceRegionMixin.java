package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import dev.purxiy.loader.fabric.bridge.MixinHelper_YL;
import net.minecraft.class_1920;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_853;
import javax.annotation.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_853.class})
public abstract class PlaceRegionMixin implements class_1920 {
   @Shadow
   @Final
   private int field_60943;
   @Shadow
   @Final
   private int field_60944;
   @Shadow
   @Final
   private int field_60945;
   @Unique
   @Nullable
   private MixinHelper_YL purxiy$hiddenLight;

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void purxiy$placeLight(CallbackInfo ci) {
      this.purxiy$hiddenLight = MixinListener_G.lightIn(this.field_60943, this.field_60944, this.field_60945);
   }

   public int method_8314(class_1944 layer, class_2338 pos) {
      MixinHelper_YL hidden = this.purxiy$hiddenLight;
      if (hidden != null) {
         int light = hidden.at(layer, pos);
         if (light >= 0) {
            return light;
         }
      }

      return this.method_22336().method_15562(layer).method_15543(pos);
   }
}
