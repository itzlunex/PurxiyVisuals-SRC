package dev.purxiy.features.trail;

final class TrailHelper_K implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final TrailChooseALook c;

   TrailHelper_K(TrailModule var1) {
      this.c = new TrailChooseALook(var1);
   }

   @Override
   public float height() {
      return 307.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.c.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.c.mouseDown(var1, var2, var3);
   }
}
