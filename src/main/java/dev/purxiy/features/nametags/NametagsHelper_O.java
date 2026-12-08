package dev.purxiy.features.nametags;

import dev.purxiy.loader.fabric.FabricListener_C;

final class NametagsHelper_O implements FabricListener_C.p {
   private final NametagsChooseALook Y;

   NametagsHelper_O(NameTagsModule var1) {
      this.Y = new NametagsChooseALook(var1);
   }

   @Override
   public float height() {
      return 222.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.Y.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.Y.mouseDown(var1, var2, var3);
   }
}
