package dev.purxiy.ui.canvas;

import dev.purxiy.gfx.GfxAlphaDepth;
import javax.annotation.Nullable;

public final class UiCanvas {
   public GfxAlphaDepth canvas;
   public float time;
   public float dt;
   public float mouseX;
   public float mouseY;
   public boolean mouseDown;
   private boolean masked;
   @Nullable
   private Object hoverTarget;
   private UiCanvas.e cursor = UiCanvas.e.ARROW;

   public void begin(GfxAlphaDepth canvas, float time, float dt, float mouseX, float mouseY, boolean mouseDown) {
      this.canvas = canvas;
      this.time = time;
      this.dt = dt;
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.mouseDown = mouseDown;
      this.masked = false;
      this.hoverTarget = null;
      this.cursor = UiCanvas.e.ARROW;
   }

   public void mask(boolean masked) {
      this.masked = masked;
   }

   public boolean masked() {
      return this.masked;
   }

   public boolean inside(float x, float y, float w, float h) {
      return !this.masked && this.mouseX >= x && this.mouseY >= y && this.mouseX < x + w && this.mouseY < y + h;
   }

   public boolean insideCircle(float cx, float cy, float r) {
      float dx = this.mouseX - cx;
      float dy = this.mouseY - cy;
      return !this.masked && dx * dx + dy * dy <= r * r;
   }

   public boolean hover(Object key, float x, float y, float w, float h, UiCanvas.e cursor) {
      if (this.inside(x, y, w, h)) {
         this.claim(key, cursor);
         return true;
      } else {
         return false;
      }
   }

   public void claim(Object key, UiCanvas.e cursor) {
      this.hoverTarget = key;
      this.cursor = cursor;
   }

   @Nullable
   public Object hoverTarget() {
      return this.hoverTarget;
   }

   public UiCanvas.e cursor() {
      return this.cursor;
   }

   public static enum e {
      ARROW,
      HAND,
      TEXT,
      MOVE;
   }
}
