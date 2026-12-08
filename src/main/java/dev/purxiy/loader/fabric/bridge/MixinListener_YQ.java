package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_4184;
import net.minecraft.class_591;
import org.joml.Matrix4fc;

public final class MixinListener_YQ {
   private static final MixinListener_Y1.x<MixinListener_YQ.w> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YQ.w handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void beginFrame(class_4184 camera, Matrix4fc levelView, Matrix4fc levelProjection, GpuBufferSlice levelFog) {
      listeners.invoke(handler -> {
         handler.beginFrame(camera, levelView, levelProjection, levelFog);
         return null;
      }, null);
   }

   public static void playerModel(class_591 model) {
      listeners.invoke(handler -> {
         handler.playerModel(model);
         return null;
      }, null);
   }

   public static void extract(class_1297 entity, class_10017 state) {
      listeners.invoke(handler -> {
         handler.extract(entity, state);
         return null;
      }, null);
   }

   public static class_11659 collector(class_10017 state, class_11659 collector) {
      return listeners.invoke(handler -> handler.collector(state, collector), collector);
   }

   public static void enterItem() {
      listeners.invoke(handler -> {
         handler.enterItem();
         return null;
      }, null);
   }

   public static void exitItem() {
      listeners.invoke(handler -> {
         handler.exitItem();
         return null;
      }, null);
   }

   public static void hudProjection(int width, int height, float fov) {
      listeners.invoke(handler -> {
         handler.hudProjection(width, height, fov);
         return null;
      }, null);
   }

   public static void beginHands(int light) {
      listeners.invoke(handler -> {
         handler.beginHands(light);
         return null;
      }, null);
   }

   public static class_11659 handCollector(class_11659 collector) {
      return listeners.invoke(handler -> handler.handCollector(collector), collector);
   }

   public static void renderWorld() {
      listeners.invoke(handler -> {
         handler.renderWorld();
         return null;
      }, null);
   }

   public static void renderHand() {
      listeners.invoke(handler -> {
         handler.renderHand();
         return null;
      }, null);
   }

   public interface w {
      void beginFrame(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

      void playerModel(class_591 var1);

      void extract(class_1297 var1, class_10017 var2);

      class_11659 collector(class_10017 var1, class_11659 var2);

      void enterItem();

      void exitItem();

      void hudProjection(int var1, int var2, float var3);

      void beginHands(int var1);

      class_11659 handCollector(class_11659 var1);

      void renderWorld();

      void renderHand();
   }
}
