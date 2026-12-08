package dev.purxiy.features.spotify;

final class SpotifyHelper_U implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final SpotifyChooseALayout D;

   SpotifyHelper_U(SpotifyModule var1) {
      this.D = new SpotifyChooseALayout(var1);
   }

   @Override
   public float height() {
      return 348.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.D.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.D.mouseDown(var1, var2, var3);
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      this.D.mouseDrag(var1, var2);
   }

   @Override
   public void mouseUp() {
      this.D.mouseUp();
   }
}
