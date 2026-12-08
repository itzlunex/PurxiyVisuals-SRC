package dev.purxiy.ui.screen;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.ModuleRegistry;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.font.FontMode2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class ScreenEditLayout {
   static final float TOP = 150.0F;
   private static final float GAP = 16.0F;
   private static final float MIN_CARD = 240.0F;
   private static final float ENTER = 0.42F;
   private static final float EXIT = 0.16F;
   private final Map<SettingGroup, ScreenChevronRight> cards = new HashMap<>();
   private final List<ScreenChevronRight> current = new ArrayList<>();
   private final List<ScreenChevronRight> outgoing = new ArrayList<>();
   private final float[][] outgoingRects = new float[64][2];
   @Nullable
   private ModuleCategory category;
   private float enterTime;
   private float exitTime = -10.0F;
   private float enterDelay;
   private int direction;
   private final AssetHelper_O scroll = AssetHelper_O.smooth(0.0F);
   private float scrollTarget;
   private float maxScroll;
   private float areaX;
   private float areaY;
   private float areaW;
   private float areaH;
   @Nullable
   private ScreenChevronRight pressed;
   @Nullable
   private ScreenChevronRight hidden;
   private final float[] editButton = new float[4];
   private final AssetHelper_O editHover = AssetHelper_O.smooth(0.0F);
   @Nullable
   private ScreenChevronRight target;

   @Nullable
   ModuleCategory category() {
      return this.category;
   }

   void show(ModuleCategory category, float time, int direction, float delay) {
      if (category != this.category) {
         this.outgoing.clear();

         for (int i = 0; i < this.current.size() && i < this.outgoingRects.length; i++) {
            ScreenChevronRight card = this.current.get(i);
            this.outgoing.add(card);
            this.outgoingRects[i][0] = card.x;
            this.outgoingRects[i][1] = card.y;
         }

         this.exitTime = time;
         this.category = category;
         this.current.clear();

         for (SettingGroup module : ModuleRegistry.of(category)) {
            this.current.add(this.cards.computeIfAbsent(module, ScreenChevronRight::new));
         }

         this.enterTime = time;
         this.enterDelay = delay;
         this.direction = direction;
         this.scroll.snap(0.0F);
         this.scrollTarget = 0.0F;
      }
   }

   void hide(@Nullable ScreenChevronRight card) {
      this.hidden = card;
   }

   @Nullable
   ScreenChevronRight card(SettingGroup module) {
      return this.cards.get(module);
   }

   void render(UiCanvas f, float view, float open, boolean leaving) {
      if (this.category != null && !(view <= 0.01F)) {
         float presence = leaving ? smooth((view - 0.45F) / 0.4F) : smooth(view * 1.6F - 0.3F);
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float w = c.width();
         float h = c.height();
         float margin = Math.max(32.0F, Math.min(72.0F, w * 0.045F));
         this.areaX = margin;
         this.areaW = w - margin * 2.0F;
         this.areaY = 150.0F;
         this.areaH = h - 150.0F - 46.0F;
         float header = smooth((view - 0.5F) / 0.5F) * open;
         this.editButton[2] = 0.0F;
         if (header > 0.01F && this.category != ModuleCategory.PROFILE && this.category != ModuleCategory.CONFIGS) {
            this.header(f, c, margin, w, header);
            String hint = this.category == ModuleCategory.CLIENT
               ? "Click a page to open  ·  Right-click a module for settings  ·  Esc for the orbit"
               : "Click to toggle  ·  Right-click for settings  ·  Esc for the orbit";
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               hint,
               w / 2.0F,
               h - 24.0F,
               10.5F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, header),
               FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         int cols = Math.max(2, Math.min(5, (int)((this.areaW + 16.0F) / 256.0F)));
         float cardW = (this.areaW - 16.0F * (float)(cols - 1)) / (float)cols;
         int rows = (this.current.size() + cols - 1) / cols;
         float contentH = (float)rows * 128.0F - 16.0F + 12.0F;
         this.maxScroll = Math.max(0.0F, contentH - this.areaH);
         this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
         float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
         c.pushClip(0.0F, this.areaY - 14.0F, w, this.areaH + 30.0F);
         float exit = (f.time - this.exitTime) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.16F;
         if (exit < 1.0F) {
            float a = 1.0F - dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(exit);

            for (int i = 0; i < this.outgoing.size(); i++) {
               ScreenChevronRight card = this.outgoing.get(i);
               if (!this.current.contains(card)) {
                  c.push();
                  c.translate((float)(-this.direction * 26) * (1.0F - a), 0.0F);
                  card.render(f, this.outgoingRects[i][0], this.outgoingRects[i][1], card.w, a * open, 0.0F, false);
                  c.pop();
               }
            }
         } else {
            this.outgoing.clear();
         }

         float local = (f.time - this.enterTime) * dev.purxiy.core.asset.AssetMode.CASCADE.speed() - this.enterDelay;

         for (int ix = 0; ix < this.current.size(); ix++) {
            ScreenChevronRight card = this.current.get(ix);
            float x = this.areaX + (float)(ix % cols) * (cardW + 16.0F);
            float y = this.areaY + (float)(ix / cols) * 128.0F - offset;
            float stagger = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : (float)ix * 0.028F;
            float appear = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (local - stagger) / 0.42F))) * open * presence;
            float edge = Math.min(y + 112.0F - this.areaY + 14.0F, this.areaY + this.areaH - y);
            float fade = smooth(edge / 60.0F);
            if (card == this.hidden) {
               card.x = x;
               card.y = y;
               card.w = cardW;
            } else if (appear * fade <= 0.005F) {
               card.x = x;
               card.y = y;
               card.w = cardW;
            } else {
               c.pushAlpha(fade);
               card.render(f, x, y, cardW, appear, (float)(this.direction * 30), !f.masked() && fade > 0.6F && view > 0.95F);
               c.popAlpha();
            }
         }

         c.popClip();
         if (this.maxScroll > 1.0F) {
            this.scrollbar(c, offset, contentH, open * view);
         }
      }
   }

   private void header(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float margin, float w, float alpha) {
      ModuleCategory cat = this.category;
      float lift = (1.0F - alpha) * 10.0F;
      c.pushAlpha(alpha);
      c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, cat.displayName, margin, 82.0F + lift, 28.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, -0.01F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, cat.tagline, margin, 118.0F + lift, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      if (cat == ModuleCategory.HUD) {
         this.editButton(f, c, w - margin, 104.0F + lift);
      }

      c.popAlpha();
   }

   private void editButton(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float right, float cy) {
      String label = "Edit layout";
      float bw = 34.0F + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, 12.0F) + 14.0F;
      float bh = 30.0F;
      float bx = right - bw;
      float by = cy - bh / 2.0F;
      this.editButton[0] = bx;
      this.editButton[1] = by;
      this.editButton[2] = bw;
      this.editButton[3] = bh;
      boolean hovered = f.hover(this.editButton, bx, by, bw, bh, UiCanvas.e.HAND);
      float hv = this.editHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (hv > 0.01F) {
         c.glow(bx, by, bw, bh, bh / 2.0F, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.35F * hv));
      }

      c.roundRectGradient(
         bx,
         by,
         bw,
         bh,
         bh / 2.0F,
         0.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.75F + 0.25F * hv),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.75F + 0.25F * hv)
      );
      c.roundRectOutline(bx, by, bw, bh, bh / 2.0F, 1.0F, 872415231);
      c.icon("move", bx + 14.0F + 6.5F, cy, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, bx + 14.0F + 13.0F + 7.0F, cy, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void scrollbar(dev.purxiy.gfx.GfxAlphaDepth c, float offset, float contentH, float alpha) {
      float trackH = this.areaH - 20.0F;
      float thumbH = Math.max(36.0F, trackH * this.areaH / contentH);
      float y = this.areaY + 10.0F + (trackH - thumbH) * (offset / this.maxScroll);
      float x = this.areaX + this.areaW + Math.min(20.0F, this.areaX * 0.4F);
      c.roundRect(x - 1.5F, y, 3.0F, thumbH, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.18F * alpha));
   }

   @Nullable
   ScreenChevronRight target() {
      return this.target;
   }

   @Nullable
   private ScreenChevronRight cardAt(float mx, float my) {
      if (!(my < this.areaY - 6.0F) && !(my > this.areaY + this.areaH)) {
         for (ScreenChevronRight card : this.current) {
            if (mx >= card.x && mx <= card.x + card.w && my >= card.y && my <= card.y + card.h) {
               return card;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   ScreenEditLayout.d mouseDown(float mx, float my, int button) {
      float[] b = this.editButton;
      if (b[2] > 0.0F && mx >= b[0] && mx <= b[0] + b[2] && my >= b[1] && my <= b[1] + b[3]) {
         return ScreenEditLayout.d.EDIT_HUD;
      } else {
         ScreenChevronRight card = this.cardAt(mx, my);
         this.target = card;
         if (card == null) {
            return ScreenEditLayout.d.NONE;
         } else if (button != 1 && card.module.toggleable() && !card.overSettingsButton(mx, my)) {
            this.pressed = card;
            card.pressed = true;
            return ScreenEditLayout.d.CONSUMED;
         } else {
            return ScreenEditLayout.d.OPEN_PANEL;
         }
      }
   }

   void mouseUp(float mx, float my, float time) {
      ScreenChevronRight card = this.pressed;
      this.pressed = null;
      if (card != null) {
         card.pressed = false;
         if (mx >= card.x && mx <= card.x + card.w && my >= card.y && my <= card.y + card.h) {
            card.module.toggle();
            card.ripple(time, mx, my);
            dev.purxiy.core.sound.SoundHelper_V.play(card.module.switchedOn() ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         }
      }
   }

   boolean scroll(double amount) {
      if (this.maxScroll <= 0.0F) {
         return false;
      } else {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 64.0));
         return true;
      }
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   static enum d {
      NONE,
      OPEN_PANEL,
      EDIT_HUD,
      CONSUMED;
   }
}
