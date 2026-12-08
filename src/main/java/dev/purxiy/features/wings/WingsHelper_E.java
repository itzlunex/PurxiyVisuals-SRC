package dev.purxiy.features.wings;

import dev.purxiy.loader.fabric.FabricScreen;

final class WingsHelper_E extends FabricScreen {
   WingsHelper_E(final WingsModule var1) {
      super(var1, new FabricScreen.x() {
         private final WingsWardrobe v = new WingsWardrobe(var1);

         @Override
         public float height() {
            return 406.0F;
         }

         @Override
         public void render(dev.purxiy.ui.canvas.UiCanvas var1x, float var2) {
            this.v.render(var1x, 0.0F, 0.0F, var2, true);
         }

         @Override
         public boolean mouseDown(float var1x, float var2, int var3) {
            return this.v.mouseDown(var1x, var2, var3);
         }
      }, () -> new WingsHelper_W(var1));
   }
}
