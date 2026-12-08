package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import net.minecraft.class_10017.class_11680;

public final class MixinListener_YE {
   private static final MixinListener_Y1.x<MixinListener_YE.l> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YE.l handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void beginFrame() {
      listeners.invoke(handler -> {
         handler.beginFrame();
         return null;
      }, null);
   }

   public static void addPass(class_9909 frame, class_9960 targets, GpuBufferSlice fog) {
      listeners.invoke(handler -> {
         handler.addPass(frame, targets, fog);
         return null;
      }, null);
   }

   public static void extract(class_1297 entity, class_10017 state) {
      listeners.invoke(handler -> {
         handler.extract(entity, state);
         return null;
      }, null);
   }

   public static boolean beginSubmit(class_10017 state, double x, double y, double z) {
      return listeners.invoke(handler -> handler.beginSubmit(state, x, y, z), false);
   }

   public static boolean dissolving(class_10017 state) {
      return listeners.invoke(handler -> handler.dissolving(state), false);
   }

   public static class_11659 collector(class_10017 state, class_11659 collector) {
      return listeners.invoke(handler -> handler.collector(state, collector), collector);
   }

   public static List<class_11680> shadow(class_10017 state, List<class_11680> pieces) {
      return listeners.invoke(handler -> handler.shadow(state, pieces), pieces);
   }

   public static void submitGhosts(class_898 dispatcher, class_11658 level, class_4587 poseStack, class_11659 collector) {
      listeners.invoke(handler -> {
         handler.submitGhosts(dispatcher, level, poseStack, collector);
         return null;
      }, null);
   }

   public static boolean hidesPoof(class_1309 entity) {
      return listeners.invoke(handler -> handler.hidesPoof(entity), false);
   }

   public static void onDamage(class_1297 victim, int causeId) {
      listeners.invoke(handler -> {
         handler.onDamage(victim, causeId);
         return null;
      }, null);
   }

   public interface l {
      void beginFrame();

      void addPass(class_9909 var1, class_9960 var2, GpuBufferSlice var3);

      void extract(class_1297 var1, class_10017 var2);

      boolean beginSubmit(class_10017 var1, double var2, double var4, double var6);

      boolean dissolving(class_10017 var1);

      class_11659 collector(class_10017 var1, class_11659 var2);

      List<class_11680> shadow(class_10017 var1, List<class_11680> var2);

      void submitGhosts(class_898 var1, class_11658 var2, class_4587 var3, class_11659 var4);

      boolean hidesPoof(class_1309 var1);

      void onDamage(class_1297 var1, int var2);
   }
}
