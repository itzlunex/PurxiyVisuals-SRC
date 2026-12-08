package dev.purxiy.features.glass;

final class GlassHelper_E implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final GlassPreview Y;

   GlassHelper_E(GlassModule var1) {
      this.Y = new GlassPreview(var1);
   }

   @Override
   public float height() {
      return 242.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.Y.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.Y.mouseDown(var1, var2, var3);
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      this.Y.mouseDrag(var1, var2);
   }

   @Override
   public void mouseUp() {
      this.Y.mouseUp();
   }
}
