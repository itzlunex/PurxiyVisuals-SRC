package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_K;
import net.minecraft.class_2616;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class RipplePacketMixin {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_49034"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$rippleDamage(class_8143 packet, CallbackInfo ci) {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         MixinListener_K.onDamage(level.method_8469(packet.comp_1267()), packet.comp_1269(), packet.comp_1270(), packet.comp_1271());
      }
   }

   @Inject(
      method = {"method_11160"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$rippleAnimate(class_2616 packet, CallbackInfo ci) {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         MixinListener_K.onAnimate(level.method_8469(packet.method_11269()), packet.method_11267());
      }
   }

   @Inject(
      method = {"method_11148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$rippleEntityEvent(class_2663 packet, CallbackInfo ci) {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         MixinListener_K.onEntityEvent(packet.method_11469(level), packet.method_11470());
      }
   }
}
