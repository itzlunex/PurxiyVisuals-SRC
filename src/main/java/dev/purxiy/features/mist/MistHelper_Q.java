package dev.purxiy.features.mist;

import dev.purxiy.loader.fabric.FabricListener_C;

final class MistHelper_Q implements FabricListener_C.p {
   private final MistPipeline2 J;

   MistHelper_Q(MistModule var1) {
      this.J = new MistPipeline2(var1);
   }

   @Override
   public float height() {
      return 216.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.J.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.J.mouseDown(var1, var2, var3);
   }
}
