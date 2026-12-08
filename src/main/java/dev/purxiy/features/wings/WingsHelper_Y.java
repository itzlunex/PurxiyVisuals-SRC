package dev.purxiy.features.wings;

final class WingsHelper_Y implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final WingsWardrobe Q;

   WingsHelper_Y(WingsModule var1) {
      this.Q = new WingsWardrobe(var1);
   }

   @Override
   public float height() {
      return 406.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.Q.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.Q.mouseDown(var1, var2, var3);
   }
}
