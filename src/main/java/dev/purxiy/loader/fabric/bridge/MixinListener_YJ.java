package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1297;

public final class MixinListener_YJ {
   private static final MixinListener_Y1.x<MixinListener_YJ.u> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YJ.u handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void onBlockBroken() {
      listeners.invoke(handler -> {
         handler.onBlockBroken();
         return null;
      }, null);
   }

   public static void onBlockPlaced() {
      listeners.invoke(handler -> {
         handler.onBlockPlaced();
         return null;
      }, null);
   }

   public static void onDamage(class_1297 victim, int causeId) {
      listeners.invoke(handler -> {
         handler.onDamage(victim, causeId);
         return null;
      }, null);
   }

   public static void onEntityEvent(class_1297 entity, byte id) {
      listeners.invoke(handler -> {
         handler.onEntityEvent(entity, id);
         return null;
      }, null);
   }

   public static void onDeath() {
      listeners.invoke(handler -> {
         handler.onDeath();
         return null;
      }, null);
   }

   public static void onChat() {
      listeners.invoke(handler -> {
         handler.onChat();
         return null;
      }, null);
   }

   public interface u {
      void onBlockBroken();

      void onBlockPlaced();

      void onDamage(class_1297 var1, int var2);

      void onEntityEvent(class_1297 var1, byte var2);

      void onDeath();

      void onChat();
   }
}
