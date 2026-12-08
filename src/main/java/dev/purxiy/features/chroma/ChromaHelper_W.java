package dev.purxiy.features.chroma;

import dev.purxiy.loader.fabric.FabricListener_C;

final class ChromaHelper_W implements FabricListener_C.p {
   private final ChromaPipeline2 y;

   ChromaHelper_W(ChromaModule var1) {
      this.y = new ChromaPipeline2(var1);
   }

   @Override
   public float height() {
      return 214.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.y.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.y.mouseDown(var1, var2, var3);
   }
}
