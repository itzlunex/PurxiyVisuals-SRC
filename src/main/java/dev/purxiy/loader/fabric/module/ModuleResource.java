package dev.purxiy.loader.fabric.module;

import java.util.ArrayDeque;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class ModuleResource {
   private static long sequence;
   private static long active;
   private static final ArrayDeque<ModuleResource.h> releases = new ArrayDeque<>();

   private ModuleResource() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Item actions require the owner thread");
      }
   }

   public static ModuleResource.d acquire() {
      owner();
      if (active != 0L) {
         return null;
      } else {
         active = ++sequence;
         return new ModuleResource.d(active);
      }
   }

   public static boolean busy() {
      owner();
      return active != 0L;
   }

   public static int pending() {
      owner();
      return releases.size();
   }

   public static void releaseNextTick(class_746 player, class_638 level, class_1268 hand, class_1792 item) {
      owner();
      if (releases.size() >= 8) {
         throw new IllegalStateException("Pending input cleanup limit");
      } else {
         releases.addLast(new ModuleResource.h(player, level, hand, item));
      }
   }

   public static void drain(class_310 client) {
      owner();

      while (!releases.isEmpty()) {
         ModuleResource.h previous = releases.removeFirst();
         if (client.field_1724 == previous.player
            && client.field_1687 == previous.level
            && client.field_1761 != null
            && previous.player.method_6115()
            && previous.player.method_6058() == previous.hand
            && previous.player.method_6030().method_31574(previous.item)) {
            client.field_1761.method_2897(previous.player);
         }
      }
   }

   public static void disconnected() {
      owner();
      active = 0L;
      releases.clear();
   }

   public static final class d implements AutoCloseable {
      private final long identity;

      private d(long identity) {
         this.identity = identity;
      }

      public boolean current() {
         ModuleResource.owner();
         return ModuleResource.active == this.identity;
      }

      @Override
      public void close() {
         ModuleResource.owner();
         if (ModuleResource.active == this.identity) {
            ModuleResource.active = 0L;
         }
      }
   }

   private static record h(class_746 player, class_638 level, class_1268 hand, class_1792 item) {
   }
}
