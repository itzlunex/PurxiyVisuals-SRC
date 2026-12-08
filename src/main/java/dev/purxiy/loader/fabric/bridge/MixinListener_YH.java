package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_11659;
import net.minecraft.class_1268;

public final class MixinListener_YH {
   private static final MixinListener_Y1.x<MixinListener_YH.v> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YH.v handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void hudProjection(int w, int h, float fov) {
      listeners.invoke(handler -> {
         handler.hudProjection(w, h, fov);
         return null;
      }, null);
   }

   public static float fov() {
      return listeners.invoke(handler -> handler.fov(), 70.0F);
   }

   public static void beginHands(int packedLight, boolean studio) {
      listeners.invoke(handler -> {
         handler.beginHands(packedLight, studio);
         return null;
      }, null);
   }

   public static class_11659 collector(class_1268 hand, class_11659 collector) {
      return listeners.invoke(handler -> handler.collector(hand, collector), collector);
   }

   public static void endHand() {
      listeners.invoke(handler -> {
         handler.endHand();
         return null;
      }, null);
   }

   public static void sweeps(boolean sweeps) {
      listeners.invoke(handler -> {
         handler.sweeps(sweeps);
         return null;
      }, null);
   }

   public static void sweep(class_1268 hand, MixinListener_Z sweep) {
      listeners.invoke(handler -> {
         handler.sweep(hand, sweep);
         return null;
      }, null);
   }

   public static void composite() {
      listeners.invoke(handler -> {
         handler.composite();
         return null;
      }, null);
   }

   public interface v {
      void hudProjection(int var1, int var2, float var3);

      float fov();

      void beginHands(int var1, boolean var2);

      class_11659 collector(class_1268 var1, class_11659 var2);

      void endHand();

      void sweeps(boolean var1);

      void sweep(class_1268 var1, MixinListener_Z var2);

      void composite();
   }
}
