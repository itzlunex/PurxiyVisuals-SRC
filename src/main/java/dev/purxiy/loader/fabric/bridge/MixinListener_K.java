package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import java.util.Optional;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.joml.Matrix4fc;

public final class MixinListener_K {
   private static final MixinListener_Y1.x<MixinListener_K.f> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_K.f handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void onAttack(class_1297 target) {
      listeners.invoke(handler -> {
         handler.onAttack(target);
         return null;
      }, null);
   }

   public static void onDamage(class_1297 victim, int causeId, int directId, Optional<class_243> source) {
      listeners.invoke(handler -> {
         handler.onDamage(victim, causeId, directId, source);
         return null;
      }, null);
   }

   public static void onAnimate(class_1297 entity, int action) {
      listeners.invoke(handler -> {
         handler.onAnimate(entity, action);
         return null;
      }, null);
   }

   public static void onEntityEvent(class_1297 entity, byte id) {
      listeners.invoke(handler -> {
         handler.onEntityEvent(entity, id);
         return null;
      }, null);
   }

   public static boolean replacesParticles(class_1297 entity, class_2394 particle) {
      return listeners.invoke(handler -> handler.replacesParticles(entity, particle), false);
   }

   public static void moduleChanged() {
      listeners.invoke(handler -> {
         handler.moduleChanged();
         return null;
      }, null);
   }

   public static void clear() {
      listeners.invoke(handler -> {
         handler.clear();
         return null;
      }, null);
   }

   public static void beginFrame(class_4184 camera, Matrix4fc view, Matrix4fc projection, GpuBufferSlice levelFog) {
      listeners.invoke(handler -> {
         handler.beginFrame(camera, view, projection, levelFog);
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

   public static void render() {
      listeners.invoke(handler -> {
         handler.render();
         return null;
      }, null);
   }

   public interface f {
      void onAttack(class_1297 var1);

      void onDamage(class_1297 var1, int var2, int var3, Optional<class_243> var4);

      void onAnimate(class_1297 var1, int var2);

      void onEntityEvent(class_1297 var1, byte var2);

      boolean replacesParticles(class_1297 var1, class_2394 var2);

      void moduleChanged();

      void clear();

      void beginFrame(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

      void extract(class_1297 var1, class_10017 var2);

      class_11659 collector(class_10017 var1, class_11659 var2);

      void render();
   }
}
