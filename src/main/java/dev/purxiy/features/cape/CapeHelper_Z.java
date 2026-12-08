package dev.purxiy.features.cape;

import dev.purxiy.loader.fabric.FabricListener_C;

final class CapeHelper_Z implements FabricListener_C.p {
   private final CapeWardrobe g;

   CapeHelper_Z(CapeModule var1) {
      this.g = new CapeWardrobe(var1);
   }

   @Override
   public float height() {
      return CapeWardrobe.x;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.g.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.g.mouseDown(var1, var2, var3);
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      this.g.mouseDrag(var1, var2);
   }

   @Override
   public void mouseUp() {
      this.g.mouseUp();
   }
}
