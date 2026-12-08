package dev.purxiy.features.mount;

import net.minecraft.class_304;
import net.minecraft.class_304.class_11900;

public final class MountHelper_M {
   private static class_304 C;
   private static class_304 i;
   private static class_304 O;
   private static class_304 a;

   private MountHelper_M() {
   }

   public static void init(class_11900 var0) {
   }

   public static void tick() {
      while (dev.purxiy.loader.fabric.FabricPurxiyLoader.consume(0)) {
         MountSounds2.action();
      }

      while (dev.purxiy.loader.fabric.FabricPurxiyLoader.consume(1)) {
         MountSounds2.shift(1);
      }

      while (dev.purxiy.loader.fabric.FabricPurxiyLoader.consume(2)) {
         MountSounds2.shift(-1);
      }

      while (dev.purxiy.loader.fabric.FabricPurxiyLoader.consume(3)) {
         MountSounds2.horn();
      }
   }

   public static String actionName() {
      return dev.purxiy.loader.fabric.FabricPurxiyLoader.name(0);
   }

   public static String upName() {
      return dev.purxiy.loader.fabric.FabricPurxiyLoader.name(1);
   }

   public static String downName() {
      return dev.purxiy.loader.fabric.FabricPurxiyLoader.name(2);
   }
}
