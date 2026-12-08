package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_640;

public final class MixinListener_Y6 {
   private static final MixinListener_Y1.x<MixinListener_Y6.x> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_Y6.x handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static class_2561 prefix() {
      return listeners.invoke(handler -> handler.prefix(), class_2561.method_43473());
   }

   public static boolean any() {
      return listeners.invoke(handler -> handler.any(), false);
   }

   public static class_2561 withRoles(class_2561 display, String name) {
      return listeners.invoke(handler -> handler.withRoles(display, name), display);
   }

   public static class_2561 own(class_2561 display) {
      return listeners.invoke(handler -> handler.own(display), display);
   }

   public static void decorate(class_1297 entity, class_10017 state) {
      listeners.invoke(handler -> {
         handler.decorate(entity, state);
         return null;
      }, null);
   }

   public static class_2561 name(class_1297 entity, class_2561 name) {
      return listeners.invoke(handler -> handler.name(entity, name), name);
   }

   public static class_2561 tab(class_640 info, class_2561 name) {
      return listeners.invoke(handler -> handler.tab(info, name), name);
   }

   public interface x {
      class_2561 prefix();

      boolean any();

      class_2561 withRoles(class_2561 var1, String var2);

      class_2561 own(class_2561 var1);

      void decorate(class_1297 var1, class_10017 var2);

      class_2561 name(class_1297 var1, class_2561 var2);

      class_2561 tab(class_640 var1, class_2561 var2);
   }
}
