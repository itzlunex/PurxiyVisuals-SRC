package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class MixinListener_YA {
   private static final MixinListener_Y1.x<MixinListener_YA.x> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YA.x handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void beginFrame(Matrix4f view, Matrix4f projection) {
      listeners.invoke(handler -> {
         handler.beginFrame(view, projection);
         return null;
      }, null);
   }

   public static void endLevel() {
      listeners.invoke(handler -> {
         handler.endLevel();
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

   public static void onDamage(class_1297 victim, int causeId, int directId) {
      listeners.invoke(handler -> {
         handler.onDamage(victim, causeId, directId);
         return null;
      }, null);
   }

   public static class_4588 maskBuffer(int color, class_1921 renderType) {
      return listeners.invoke(handler -> handler.maskBuffer(color, renderType), null);
   }

   public static void drawWorldMask() {
      listeners.invoke(handler -> {
         handler.drawWorldMask();
         return null;
      }, null);
   }

   public static void hudProjection(int width, int height, float fov) {
      listeners.invoke(handler -> {
         handler.hudProjection(width, height, fov);
         return null;
      }, null);
   }

   public static float handLight(float[] out) {
      return listeners.invoke(handler -> handler.handLight(out), 0.0F);
   }

   public static class_11659 handCollector(class_11659 collector) {
      return listeners.invoke(handler -> handler.handCollector(collector), collector);
   }

   public static void submittingItem(class_1799 stack) {
      listeners.invoke(handler -> {
         handler.submittingItem(stack);
         return null;
      }, null);
   }

   public static void drawHandMask() {
      listeners.invoke(handler -> {
         handler.drawHandMask();
         return null;
      }, null);
   }

   public static void composite() {
      listeners.invoke(handler -> {
         handler.composite();
         return null;
      }, null);
   }

   public interface x {
      void beginFrame(Matrix4f var1, Matrix4f var2);

      void endLevel();

      void extract(class_1297 var1, class_10017 var2);

      class_11659 collector(class_10017 var1, class_11659 var2);

      void onDamage(class_1297 var1, int var2, int var3);

      class_4588 maskBuffer(int var1, class_1921 var2);

      void drawWorldMask();

      void hudProjection(int var1, int var2, float var3);

      float handLight(float[] var1);

      class_11659 handCollector(class_11659 var1);

      void submittingItem(class_1799 var1);

      void drawHandMask();

      void composite();
   }
}
