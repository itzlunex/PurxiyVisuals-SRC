package dev.purxiy.loader.fabric.mixin;

import dev.purxiy.loader.fabric.bridge.MixinListener_YJ;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_5892;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ProfilePacketMixin {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_49034"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$profileDamage(class_8143 packet, CallbackInfo ci) {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         MixinListener_YJ.onDamage(level.method_8469(packet.comp_1267()), packet.comp_1269());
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
   private void purxiy$profileEntityEvent(class_2663 packet, CallbackInfo ci) {
      class_638 level = class_310.method_1551().field_1687;
      if (level != null) {
         MixinListener_YJ.onEntityEvent(packet.method_11469(level), packet.method_11470());
      }
   }

   @Inject(
      method = {"method_34075"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void purxiy$profileDeath(class_5892 packet, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 != null && packet.comp_2275() == mc.field_1724.method_5628()) {
         MixinListener_YJ.onDeath();
      }
   }

   @Inject(
      method = {"method_45729"},
      at = {@At("HEAD")}
   )
   private void purxiy$profileChat(String message, CallbackInfo ci) {
      MixinListener_YJ.onChat();
   }
}
