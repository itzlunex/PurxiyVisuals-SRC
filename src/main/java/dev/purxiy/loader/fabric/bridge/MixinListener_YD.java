package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;
import net.minecraft.class_2960;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_8685;

public final class MixinListener_YD {
   private static final MixinListener_Y1.x<MixinListener_YD.j> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YD.j handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void pose(class_591 model, class_10055 state) {
      listeners.invoke(handler -> {
         handler.pose(model, state);
         return null;
      }, null);
   }

   public static void hand(class_591 model, class_2960 texture, class_630 arm) {
      listeners.invoke(handler -> {
         handler.hand(model, texture, arm);
         return null;
      }, null);
   }

   public static void handPose(class_630 arm) {
      listeners.invoke(handler -> {
         handler.handPose(arm);
         return null;
      }, null);
   }

   public static void hideArmor(Object avatar, class_10055 state) {
      listeners.invoke(handler -> {
         handler.hideArmor(avatar, state);
         return null;
      }, null);
   }

   public static class_8685 wear(class_742 player, class_8685 skin) {
      return listeners.invoke(handler -> handler.wear(player, skin), skin);
   }

   public static void size(Object avatar, class_10055 state) {
      listeners.invoke(handler -> {
         handler.size(avatar, state);
         return null;
      }, null);
   }

   public static void shape(class_591 model, class_10055 state) {
      listeners.invoke(handler -> {
         handler.shape(model, state);
         return null;
      }, null);
   }

   public static void frame() {
      listeners.invoke(handler -> {
         handler.frame();
         return null;
      }, null);
   }

   public static void reloaded() {
      listeners.invoke(handler -> {
         handler.reloaded();
         return null;
      }, null);
   }

   public interface j {
      void pose(class_591 var1, class_10055 var2);

      void hand(class_591 var1, class_2960 var2, class_630 var3);

      void handPose(class_630 var1);

      void hideArmor(Object var1, class_10055 var2);

      class_8685 wear(class_742 var1, class_8685 var2);

      void size(Object var1, class_10055 var2);

      void shape(class_591 var1, class_10055 var2);

      void frame();

      void reloaded();
   }
}
