package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_3414;
import net.minecraft.class_6880;

public final class MixinListener_YW {
   private static final MixinListener_Y1.x<MixinListener_YW.e> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YW.e handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean replaces(class_1799 stack, class_1268 hand) {
      return listeners.invoke(handler -> handler.replaces(stack, hand), false);
   }

   public static boolean inspect() {
      return listeners.invoke(handler -> handler.inspect(), false);
   }

   public static boolean slash() {
      return listeners.invoke(handler -> handler.slash(), false);
   }

   public static void onSwing() {
      listeners.invoke(handler -> {
         handler.onSwing();
         return null;
      }, null);
   }

   public static void attackStarts() {
      listeners.invoke(handler -> {
         handler.attackStarts();
         return null;
      }, null);
   }

   public static void attackSwings() {
      listeners.invoke(handler -> {
         handler.attackSwings();
         return null;
      }, null);
   }

   public static void onAttack(class_1657 player, class_1297 target) {
      listeners.invoke(handler -> {
         handler.onAttack(player, target);
         return null;
      }, null);
   }

   public static boolean mutes(class_6880<class_3414> sound, double x, double y, double z) {
      return listeners.invoke(handler -> handler.mutes(sound, x, y, z), false);
   }

   public static boolean inspecting() {
      return listeners.invoke(handler -> handler.inspecting(), false);
   }

   public interface e {
      boolean replaces(class_1799 var1, class_1268 var2);

      boolean inspect();

      boolean slash();

      void onSwing();

      void attackStarts();

      void attackSwings();

      void onAttack(class_1657 var1, class_1297 var2);

      boolean mutes(class_6880<class_3414> var1, double var2, double var4, double var6);

      boolean inspecting();
   }
}
