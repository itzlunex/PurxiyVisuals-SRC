package dev.purxiy.welcome;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.gfx.GfxAlphaDepth;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

abstract class WelcomeHelper_R extends WelcomeContinue {
   private static final float PAD = 6.0F;
   final List<WelcomeHelper_R.l> rows = new ArrayList<>();

   WelcomeHelper_R(dev.purxiy.welcome.WelcomeScreen screen, String eyebrow, String title, String subtitle) {
      super(screen, eyebrow, title, subtitle);
   }

   @Override
   float height(float w) {
      return (float)this.rows.size() * 62.0F + 12.0F;
   }

   @Override
   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      float t = f.time;
      float a = this.in(t, 3);
      c.push();
      c.translate(0.0F, (1.0F - a) * 14.0F);
      c.pushAlpha(a);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, this.height(w), 22.0F, 0.3F, 0.12F);

      for (int i = 0; i < this.rows.size(); i++) {
         WelcomeHelper_R.l row = this.rows.get(i);
         float b = this.in(t, 4 + i);
         row.x = x;
         row.w = w;
         row.y = y + 6.0F + (float)i * 62.0F;
         c.pushAlpha(b);
         boolean live = interactive && a > 0.8F && b > 0.8F;
         boolean hovered = live && row.wholeRow() && f.hover(row, x, row.y, w, 62.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = row.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         WelcomeHelper_T.option(c, x, row.y + (1.0F - b) * 6.0F, w, row.icon, row.label, row.description, row.reserve(), hv);
         row.control(f, x + w - 18.0F, row.y + 31.0F + (1.0F - b) * 6.0F, hovered, live);
         if (i > 0) {
            WelcomeHelper_T.divider(c, x, row.y, w);
         }

         c.popAlpha();
      }

      c.popAlpha();
      c.pop();
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      boolean used = false;

      for (WelcomeHelper_R.l row : this.rows) {
         boolean inside = mx >= row.x && mx <= row.x + row.w && my >= row.y && my <= row.y + 62.0F;
         used |= row.press(mx, my, inside);
      }

      return used;
   }

   @Override
   boolean keyPressed(int key) {
      for (WelcomeHelper_R.l row : this.rows) {
         if (row.key(key)) {
            return true;
         }
      }

      return false;
   }

   @Override
   boolean capturesKeys() {
      for (WelcomeHelper_R.l row : this.rows) {
         if (row.captures()) {
            return true;
         }
      }

      return false;
   }

   static final class b extends WelcomeHelper_R.l {
      private final ModeSetting setting;
      private final dev.purxiy.ui.widget.WidgetHelper_O control;

      b(String icon, String label, String description, ModeSetting setting) {
         super(icon, label, description);
         this.setting = setting;
         this.control = new dev.purxiy.ui.widget.WidgetHelper_O(setting);
      }

      @Override
      float reserve() {
         return this.control.width();
      }

      @Override
      void control(dev.purxiy.ui.canvas.UiCanvas f, float right, float cy, boolean hovered, boolean interactive) {
         boolean masked = f.masked();
         f.mask(!interactive || masked);
         this.control.render(f, right, cy);
         f.mask(masked);
      }

      @Override
      boolean press(float mx, float my, boolean inside) {
         return inside && this.control.mouseDown(mx, my);
      }

      ModeSetting setting() {
         return this.setting;
      }
   }

   static final class c extends WelcomeHelper_R.l {
      private final dev.purxiy.ui.widget.WidgetHelper_R button;

      c(String icon, String label, String description, IntSupplier key, IntConsumer set) {
         super(icon, label, description);
         this.button = new dev.purxiy.ui.widget.WidgetHelper_R(key, set);
      }

      @Override
      float reserve() {
         return 110.0F;
      }

      @Override
      void control(dev.purxiy.ui.canvas.UiCanvas f, float right, float cy, boolean hovered, boolean interactive) {
         this.button.render(f, right, cy);
      }

      @Override
      boolean press(float mx, float my, boolean inside) {
         return this.button.mouseDown(mx, my);
      }

      @Override
      boolean key(int key) {
         return this.button.keyPressed(key);
      }

      @Override
      boolean captures() {
         return this.button.listening();
      }
   }

   abstract static class l {
      final String icon;
      final String label;
      final String description;
      final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      float x;
      float y;
      float w;

      l(String icon, String label, String description) {
         this.icon = icon;
         this.label = label;
         this.description = description;
      }

      abstract float reserve();

      abstract void control(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, boolean var4, boolean var5);

      boolean wholeRow() {
         return false;
      }

      boolean press(float mx, float my, boolean inside) {
         return false;
      }

      boolean key(int key) {
         return false;
      }

      boolean captures() {
         return false;
      }
   }

   static final class o extends WelcomeHelper_R.l {
      private final BooleanSupplier value;
      private final Consumer<Boolean> set;
      private final dev.purxiy.ui.widget.WidgetHelper_X toggle;

      o(String icon, String label, String description, BooleanSupplier value, Consumer<Boolean> set) {
         super(icon, label, description);
         this.value = value;
         this.set = set;
         this.toggle = new dev.purxiy.ui.widget.WidgetHelper_X(value.getAsBoolean());
      }

      @Override
      float reserve() {
         return 46.0F;
      }

      @Override
      boolean wholeRow() {
         return true;
      }

      @Override
      void control(dev.purxiy.ui.canvas.UiCanvas f, float right, float cy, boolean hovered, boolean interactive) {
         this.toggle.render(f, right - 46.0F, cy - 13.0F, 46.0F, 26.0F, this.value.getAsBoolean(), hovered, false);
      }

      @Override
      boolean press(float mx, float my, boolean inside) {
         if (!inside) {
            return false;
         } else {
            boolean next = !this.value.getAsBoolean();
            this.set.accept(next);
            dev.purxiy.core.sound.SoundHelper_V.play(next ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return true;
         }
      }
   }
}
