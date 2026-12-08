package dev.purxiy.loader.fabric.mixin;

import com.mojang.authlib.GameProfile;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import java.util.function.Supplier;
import net.minecraft.class_1068;
import net.minecraft.class_1071;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1071.class})
public abstract class NickSkinManagerMixin {
   @Inject(
      method = {"method_73544"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void purxiy$hideSkin(GameProfile profile, boolean requireSecure, CallbackInfoReturnable<Supplier<class_8685>> cir) {
      Supplier<class_8685> real = (Supplier<class_8685>)cir.getReturnValue();
      cir.setReturnValue((Supplier<class_8685>)() -> MixinListener_F.hideSkin(profile) ? class_1068.method_52854(profile) : real.get());
   }
}
