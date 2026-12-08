package dev.purxiy.features.knife;

final class KnifeHelper_G extends dev.purxiy.loader.fabric.FabricScreen {
   KnifeHelper_G(final KnifeModule var1) {
      super(var1, new dev.purxiy.loader.fabric.FabricScreen.x() {
         private final KnifeInspect D = new KnifeInspect(var1);

         @Override
         public float height() {
            return this.D.height();
         }

         @Override
         public void render(dev.purxiy.ui.canvas.UiCanvas var1x, float var2) {
            this.D.render(var1x, 0.0F, 0.0F, var2, true);
         }

         @Override
         public boolean mouseDown(float var1x, float var2, int var3) {
            return this.D.mouseDown(var1x, var2, var3);
         }

         @Override
         public void mouseDrag(float var1x, float var2) {
            this.D.mouseDrag(var1x, var2);
         }

         @Override
         public void mouseUp() {
            this.D.mouseUp();
         }
      }, null);
   }
}
