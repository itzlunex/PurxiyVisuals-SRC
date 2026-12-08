package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_4587;
import net.minecraft.class_7522;

public final class MixinListener_G {
   private static final MixinListener_Y1.x<MixinListener_G.y> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_G.y handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void placeStarted(class_1750 context) {
      listeners.invoke(handler -> {
         handler.placeStarted(context);
         return null;
      }, null);
   }

   public static void placeEnded(class_1750 context, class_1269 result) {
      listeners.invoke(handler -> {
         handler.placeEnded(context, result);
         return null;
      }, null);
   }

   public static void blockChanged(class_2338 pos, class_2680 old, class_2680 now) {
      listeners.invoke(handler -> {
         handler.blockChanged(pos, old, now);
         return null;
      }, null);
   }

   public static void destroyStarted(class_2338 pos) {
      listeners.invoke(handler -> {
         handler.destroyStarted(pos);
         return null;
      }, null);
   }

   public static void destroyEnded(boolean destroyed) {
      listeners.invoke(handler -> {
         handler.destroyEnded(destroyed);
         return null;
      }, null);
   }

   public static void serverUpdateStarted(class_2338 pos) {
      listeners.invoke(handler -> {
         handler.serverUpdateStarted(pos);
         return null;
      }, null);
   }

   public static void serverUpdateEnded(class_2338 pos) {
      listeners.invoke(handler -> {
         handler.serverUpdateEnded(pos);
         return null;
      }, null);
   }

   public static void hideIn(class_7522<class_2680> states, int sectionX, int sectionY, int sectionZ) {
      listeners.invokeReadOnly(handler -> {
         handler.hideIn(states, sectionX, sectionY, sectionZ);
         return null;
      }, null);
   }

   public static MixinHelper_YL lightIn(int minSectionX, int minSectionY, int minSectionZ) {
      return listeners.invokeReadOnly(handler -> handler.lightIn(minSectionX, minSectionY, minSectionZ), null);
   }

   public static void lightIn(class_2804[] layers, int sectionX, int sectionY, int sectionZ) {
      listeners.invokeReadOnly(handler -> {
         handler.lightIn(layers, sectionX, sectionY, sectionZ);
         return null;
      }, null);
   }

   public static void sectionCopied(int sectionX, int sectionY, int sectionZ) {
      listeners.invoke(handler -> {
         handler.sectionCopied(sectionX, sectionY, sectionZ);
         return null;
      }, null);
   }

   public static void sectionMeshed(int sectionX, int sectionY, int sectionZ) {
      listeners.invoke(handler -> {
         handler.sectionMeshed(sectionX, sectionY, sectionZ);
         return null;
      }, null);
   }

   public static void beginFrame() {
      listeners.invoke(handler -> {
         handler.beginFrame();
         return null;
      }, null);
   }

   public static void submit(class_4587 poseStack, class_11658 state, class_11661 storage) {
      listeners.invoke(handler -> {
         handler.submit(poseStack, state, storage);
         return null;
      }, null);
   }

   public static boolean follow(class_2338 pos, double[] bounds) {
      return listeners.invoke(handler -> handler.follow(pos, bounds), false);
   }

   public static boolean follow(class_2338 pos, class_4587 poseStack, double cameraX, double cameraY, double cameraZ) {
      return listeners.invoke(handler -> handler.follow(pos, poseStack, cameraX, cameraY, cameraZ), false);
   }

   public interface y {
      void placeStarted(class_1750 var1);

      void placeEnded(class_1750 var1, class_1269 var2);

      void blockChanged(class_2338 var1, class_2680 var2, class_2680 var3);

      void destroyStarted(class_2338 var1);

      void destroyEnded(boolean var1);

      void serverUpdateStarted(class_2338 var1);

      void serverUpdateEnded(class_2338 var1);

      void hideIn(class_7522<class_2680> var1, int var2, int var3, int var4);

      MixinHelper_YL lightIn(int var1, int var2, int var3);

      void lightIn(class_2804[] var1, int var2, int var3, int var4);

      void sectionCopied(int var1, int var2, int var3);

      void sectionMeshed(int var1, int var2, int var3);

      void beginFrame();

      void submit(class_4587 var1, class_11658 var2, class_11661 var3);

      boolean follow(class_2338 var1, double[] var2);

      boolean follow(class_2338 var1, class_4587 var2, double var3, double var5, double var7);
   }
}
