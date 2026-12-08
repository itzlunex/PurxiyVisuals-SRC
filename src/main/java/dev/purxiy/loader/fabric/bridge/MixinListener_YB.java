package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.joml.Matrix4f;

public final class MixinListener_YB {
   private static final MixinListener_Y1.x<MixinListener_YB.o> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YB.o handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean active() {
      return listeners.invoke(handler -> handler.active(), false);
   }

   public static boolean swingsOwned() {
      return listeners.invoke(handler -> handler.swingsOwned(), false);
   }

   public static double clock() {
      return listeners.invoke(handler -> handler.clock(), 0.0);
   }

   public static void frame() {
      listeners.invoke(handler -> {
         handler.frame();
         return null;
      }, null);
   }

   public static void onSwing(class_1268 hand, int ticks) {
      listeners.invoke(handler -> {
         handler.onSwing(hand, ticks);
         return null;
      }, null);
   }

   public static boolean swingingWithin(class_1268 hand, float within) {
      return listeners.invoke(handler -> handler.swingingWithin(hand, within), false);
   }

   public static class_1268 lastSwung() {
      return listeners.invoke(handler -> handler.lastSwung(), null);
   }

   public static float swingSeconds(class_1268 hand) {
      return listeners.invoke(handler -> handler.swingSeconds(hand), 0.0F);
   }

   public static void beginHands(class_4587 poseStack, float partialTick, class_746 player) {
      listeners.invoke(handler -> {
         handler.beginHands(poseStack, partialTick, player);
         return null;
      }, null);
   }

   public static float swayPitch(float vanilla) {
      return listeners.invoke(handler -> handler.swayPitch(vanilla), vanilla);
   }

   public static float swayYaw(float vanilla) {
      return listeners.invoke(handler -> handler.swayYaw(vanilla), vanilla);
   }

   public static void place(class_4587 poseStack, class_1268 hand, int side) {
      listeners.invoke(handler -> {
         handler.place(poseStack, hand, side);
         return null;
      }, null);
   }

   public static Matrix4f placement(class_1268 hand, int side, float amount, Matrix4f out) {
      return listeners.invoke(handler -> handler.placement(hand, side, amount, out), out.identity());
   }

   public static float equip(class_1268 hand, float vanilla) {
      return listeners.invoke(handler -> handler.equip(hand, vanilla), vanilla);
   }

   public static boolean instantSwitch() {
      return listeners.invoke(handler -> handler.instantSwitch(), false);
   }

   public static boolean cooldownDip() {
      return listeners.invoke(handler -> handler.cooldownDip(), true);
   }

   public static boolean emptyHandShown() {
      return listeners.invoke(handler -> handler.emptyHandShown(), true);
   }

   public static boolean swingItem(class_4587 poseStack, class_1268 hand, int side) {
      return listeners.invoke(handler -> handler.swingItem(poseStack, hand, side), false);
   }

   public static void armPose(class_4587 poseStack, class_1268 hand, int side, float equip) {
      listeners.invoke(handler -> {
         handler.armPose(poseStack, hand, side, equip);
         return null;
      }, null);
   }

   public static class_1799 preview(class_1268 hand) {
      return listeners.invoke(handler -> handler.preview(hand), null);
   }

   public static float studioLowered(class_1799 shown) {
      return listeners.invoke(handler -> handler.studioLowered(shown), 0.0F);
   }

   public static void traceLowered(float lowered) {
      listeners.invoke(handler -> {
         handler.traceLowered(lowered);
         return null;
      }, null);
   }

   public interface o {
      boolean active();

      boolean swingsOwned();

      double clock();

      void frame();

      void onSwing(class_1268 var1, int var2);

      boolean swingingWithin(class_1268 var1, float var2);

      class_1268 lastSwung();

      float swingSeconds(class_1268 var1);

      void beginHands(class_4587 var1, float var2, class_746 var3);

      float swayPitch(float var1);

      float swayYaw(float var1);

      void place(class_4587 var1, class_1268 var2, int var3);

      Matrix4f placement(class_1268 var1, int var2, float var3, Matrix4f var4);

      float equip(class_1268 var1, float var2);

      boolean instantSwitch();

      boolean cooldownDip();

      boolean emptyHandShown();

      boolean swingItem(class_4587 var1, class_1268 var2, int var3);

      void armPose(class_4587 var1, class_1268 var2, int var3, float var4);

      class_1799 preview(class_1268 var1);

      float studioLowered(class_1799 var1);

      void traceLowered(float var1);
   }
}
