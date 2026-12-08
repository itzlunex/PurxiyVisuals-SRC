package dev.purxiy.gfx.font;

public enum FontMode2 {
   LEFT(0.0F),
   CENTER(0.5F),
   RIGHT(1.0F);

   public final float factor;

   private FontMode2(float factor) {
      this.factor = factor;
   }
}
