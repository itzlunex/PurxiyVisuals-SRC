package dev.purxiy.loader.fabric.bridge;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10055;
import net.minecraft.class_10201;
import net.minecraft.class_11890;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_4587.class_4665;

public final class MixinListener_YK {
   private static final MixinListener_Y1.x<MixinListener_YK.t> paint = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<BiConsumer<class_11890, class_10055>> extract = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<Consumer<WorldRenderContext>> world = MixinListener_Y1.x.create();
   private static class_10201 equipment;

   private MixinListener_YK() {
   }

   public static void equipment(class_10201 assets) {
      equipment = assets;
   }

   public static class_10201 equipment() {
      return equipment;
   }

   public static AutoCloseable paint(MixinListener_YK.t handler) {
      return paint.subscribe(0, handler);
   }

   public static AutoCloseable extract(BiConsumer<class_11890, class_10055> handler) {
      return extract.subscribe(0, handler);
   }

   public static AutoCloseable world(Consumer<WorldRenderContext> handler) {
      return world.subscribe(0, handler);
   }

   public static boolean paint(class_630 part, class_4665 pose, class_4588 out, int light, int overlay, int color) {
      return paint.invoke(handler -> handler.draw(part, pose, out, light, overlay, color), false);
   }

   public static void extract(class_11890 avatar, class_10055 state) {
      extract.invoke(handler -> {
         handler.accept(avatar, state);
         return null;
      }, null);
   }

   public static void world(WorldRenderContext context) {
      world.invoke(handler -> {
         handler.accept(context);
         return null;
      }, null);
   }

   @FunctionalInterface
   public interface t {
      boolean draw(class_630 var1, class_4665 var2, class_4588 var3, int var4, int var5, int var6);
   }
}
