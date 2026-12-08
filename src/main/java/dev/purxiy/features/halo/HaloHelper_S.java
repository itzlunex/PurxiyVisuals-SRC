package dev.purxiy.features.halo;

final class HaloHelper_S implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final HaloWardrobe R;

   HaloHelper_S(HaloModule var1) {
      this.R = new HaloWardrobe(var1);
   }

   @Override
   public float height() {
      return 493.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.R.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.R.mouseDown(var1, var2, var3);
   }
}
