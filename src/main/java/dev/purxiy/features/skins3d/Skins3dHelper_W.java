package dev.purxiy.features.skins3d;

final class Skins3dHelper_W implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final Skins3dWardrobe z;

   Skins3dHelper_W(Skins3DModule var1) {
      this.z = new Skins3dWardrobe(var1);
   }

   @Override
   public float height() {
      return 474.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.z.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.z.mouseDown(var1, var2, var3);
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      this.z.mouseDrag(var1, var2);
   }

   @Override
   public void mouseUp() {
      this.z.mouseUp();
   }
}
