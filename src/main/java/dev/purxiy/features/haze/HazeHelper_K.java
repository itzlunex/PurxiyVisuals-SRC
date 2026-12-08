package dev.purxiy.features.haze;

import dev.purxiy.loader.fabric.FabricListener_C;

final class HazeHelper_K implements FabricListener_C.p {
   private final HazePipeline U;

   HazeHelper_K(HazeModule var1) {
      this.U = new HazePipeline(var1);
   }

   @Override
   public float height() {
      return 258.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.U.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.U.mouseDown(var1, var2, var3);
   }
}
