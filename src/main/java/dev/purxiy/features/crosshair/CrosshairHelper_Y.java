package dev.purxiy.features.crosshair;

final class CrosshairHelper_Y implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final CrosshairChooseYourSignature p;

   CrosshairHelper_Y(CustomCrosshairModule var1) {
      this.p = new CrosshairChooseYourSignature(var1);
   }

   @Override
   public float height() {
      return 282.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.p.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.p.mouseDown(var1, var2, var3);
   }
}
