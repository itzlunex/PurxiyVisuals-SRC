package dev.purxiy.features.bokeh;

import dev.purxiy.loader.fabric.FabricListener_C;

final class BokehHelper_K implements FabricListener_C.p {
   private final BokehPipeline2 B;

   BokehHelper_K(BokehModule var1) {
      this.B = new BokehPipeline2(var1);
   }

   @Override
   public float height() {
      return 216.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.B.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.B.mouseDown(var1, var2, var3);
   }
}
