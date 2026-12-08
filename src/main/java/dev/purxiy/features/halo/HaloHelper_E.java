package dev.purxiy.features.halo;

final class HaloHelper_E extends dev.purxiy.loader.fabric.FabricScreen {
   HaloHelper_E(final HaloModule var1) {
      super(var1, new dev.purxiy.loader.fabric.FabricScreen.x() {
         private final HaloWardrobe a = new HaloWardrobe(var1);

         @Override
         public float height() {
            return 493.0F;
         }

         @Override
         public void render(dev.purxiy.ui.canvas.UiCanvas var1x, float var2) {
            this.a.render(var1x, 0.0F, 0.0F, var2, true);
         }

         @Override
         public boolean mouseDown(float var1x, float var2, int var3) {
            return this.a.mouseDown(var1x, var2, var3);
         }
      }, () -> new HaloHelper_A(var1));
   }
}
