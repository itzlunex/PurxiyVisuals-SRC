package dev.purxiy.features.knife;

final class KnifeHelper_U implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final KnifeInspect M;

   KnifeHelper_U(KnifeModule var1) {
      this.M = new KnifeInspect(var1);
   }

   @Override
   public float height() {
      return this.M.height();
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.M.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.M.mouseDown(var1, var2, var3);
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      this.M.mouseDrag(var1, var2);
   }

   @Override
   public void mouseUp() {
      this.M.mouseUp();
   }
}
