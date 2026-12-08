package dev.purxiy.features.cape;

import dev.purxiy.ui.canvas.UiCanvas;

final class CapeHelper_N extends dev.purxiy.loader.fabric.FabricScreen {
   CapeHelper_N(final CapeModule var1) {
      super(var1, new dev.purxiy.loader.fabric.FabricScreen.x() {
         private final dev.purxiy.features.cape.CapeWardrobe z = new dev.purxiy.features.cape.CapeWardrobe(var1);

         @Override
         public float height() {
            return dev.purxiy.features.cape.CapeWardrobe.x;
         }

         @Override
         public void render(UiCanvas var1x, float var2) {
            this.z.render(var1x, 0.0F, 0.0F, var2, true);
         }

         @Override
         public boolean mouseDown(float var1x, float var2, int var3) {
            return this.z.mouseDown(var1x, var2, var3);
         }

         @Override
         public void mouseDrag(float var1x, float var2) {
            this.z.mouseDrag(var1x, var2);
         }

         @Override
         public void mouseUp() {
            this.z.mouseUp();
         }
      }, null);
   }
}
