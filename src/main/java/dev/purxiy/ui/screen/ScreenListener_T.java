package dev.purxiy.ui.screen;

import dev.purxiy.ui.canvas.UiCanvas;

public interface ScreenListener_T {
   String title();

   String subtitle();

   String icon();

   default String action() {
      return "Open studio";
   }

   default boolean available() {
      return true;
   }

   default ScreenListener_T.q dock() {
      return ScreenListener_T.q.TOP_LEFT;
   }

   default boolean keepsWorldRunning() {
      return false;
   }

   void setOpen(boolean var1);

   void render(UiCanvas var1, float var2, float var3);

   boolean mouseDown(float var1, float var2, int var3);

   void mouseDrag(float var1, float var2);

   void mouseUp(float var1, float var2, int var3);

   boolean scroll(float var1, float var2, double var3);

   boolean keyPressed(int var1);

   boolean consumeCloseRequest();

   public static enum q {
      TOP_LEFT,
      TOP_RIGHT,
      RIGHT;

      public boolean right() {
         return this != TOP_LEFT;
      }
   }
}
