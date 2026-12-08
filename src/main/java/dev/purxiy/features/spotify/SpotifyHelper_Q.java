package dev.purxiy.features.spotify;

final class SpotifyHelper_Q extends dev.purxiy.loader.fabric.FabricScreen {
   SpotifyHelper_Q(final SpotifyModule var1) {
      super(var1, new dev.purxiy.loader.fabric.FabricScreen.x() {
         private final SpotifyChooseALayout X = new SpotifyChooseALayout(var1);

         @Override
         public float height() {
            return 348.0F;
         }

         @Override
         public void render(dev.purxiy.ui.canvas.UiCanvas var1x, float var2) {
            this.X.render(var1x, 0.0F, 0.0F, var2, true);
         }

         @Override
         public boolean mouseDown(float var1x, float var2, int var3) {
            return this.X.mouseDown(var1x, var2, var3);
         }

         @Override
         public void mouseDrag(float var1x, float var2) {
            this.X.mouseDrag(var1x, var2);
         }

         @Override
         public void mouseUp() {
            this.X.mouseUp();
         }
      }, null);
   }
}
