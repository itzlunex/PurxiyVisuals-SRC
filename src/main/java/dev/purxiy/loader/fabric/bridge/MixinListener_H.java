package dev.purxiy.loader.fabric.bridge;

public final class MixinListener_H {
   private static final MixinListener_Y1.x<MixinListener_H.n> draws = MixinListener_Y1.x.create();

   private MixinListener_H() {
   }

   public static AutoCloseable install(MixinListener_H.n draw) {
      return draws.subscribe(0, draw);
   }

   public static void render(int mouseX, int mouseY) {
      draws.invoke(draw -> {
         draw.render(mouseX, mouseY);
         return null;
      }, null);
   }

   @FunctionalInterface
   public interface n {
      void render(int var1, int var2);
   }
}
