package dev.purxiy.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class ConfigHelper_T {
   static final float GAP = 16.0F;
   private static final float MIN_CARD = 280.0F;
   private static final float ENTER = 0.42F;
   private final Map<ConfigHelper_L, ConfigConfigName> cards = new HashMap<>();
   private final List<ConfigConfigName> current = new ArrayList<>();
   private final dev.purxiy.core.asset.AssetHelper_O scroll = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private float scrollTarget;
   private float maxScroll;
   private float enterTime = -100.0F;
   private float x;
   private float y;
   private float w;
   private float h;
   private int columns = 1;
   private float cardW;
   @Nullable
   private ConfigConfigName hidden;
   @Nullable
   private ConfigConfigName pressed;
   private float lead;

   ConfigConfigName card(ConfigHelper_L entry) {
      return this.cards.computeIfAbsent(entry, ConfigConfigName::new);
   }

   @Nullable
   ConfigConfigName existing(ConfigHelper_L entry) {
      return this.cards.get(entry);
   }

   List<ConfigConfigName> shown() {
      return this.current;
   }

   float[] cell(int index) {
      float cx = this.x + (float)(index % this.columns) * (this.cardW + 16.0F) + this.cardW / 2.0F;
      float cy = this.y + this.lead + (float)(index / this.columns) * 210.0F + 97.0F - this.scroll.value();
      return new float[]{cx, cy};
   }

   void enter(float time) {
      this.enterTime = time;
      this.scroll.snap(0.0F);
      this.scrollTarget = 0.0F;
   }

   void hide(@Nullable ConfigConfigName card) {
      this.hidden = card;
   }

   float offset() {
      return this.scroll.value();
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, List<ConfigHelper_L> entries, float x, float y, float w, float h, float lead, float alpha, boolean interactive) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = h;
      this.lead = lead;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float time = f.time;
      this.current.clear();

      for (ConfigHelper_L entry : entries) {
         this.current.add(this.card(entry));
      }

      this.columns = Math.max(1, Math.min(5, (int)((w + 16.0F) / 296.0F)));
      this.cardW = (w - 16.0F * (float)(this.columns - 1)) / (float)this.columns;
      int rows = (this.current.size() + this.columns - 1) / this.columns;
      float contentH = lead + (float)rows * 210.0F - 16.0F + 14.0F;
      this.maxScroll = Math.max(0.0F, contentH - h);
      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
      float local = (time - this.enterTime) * dev.purxiy.core.asset.AssetMode.CASCADE.speed();
      c.pushClip(x - 30.0F, y - 14.0F, w + 60.0F, h + 14.0F);

      for (int i = 0; i < this.current.size(); i++) {
         ConfigConfigName card = this.current.get(i);
         float tx = (float)(i % this.columns) * (this.cardW + 16.0F);
         float ty = lead + (float)(i / this.columns) * 210.0F;
         if (!card.placed || Math.abs(card.w - this.cardW) > 0.5F && card.w > 0.0F) {
            card.lx.snap(tx);
            card.ly.snap(ty);
            card.placed = true;
         }

         float cx = x + card.lx.target(tx).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
         float cy = y + card.ly.target(ty).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt)) - offset;
         float stagger = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : (float)i * 0.03F;
         float appear = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (local - stagger) / 0.42F))) * alpha;
         float fade = this.fade(cy);
         if (card == this.hidden) {
            card.x = cx;
            card.y = cy;
            card.w = this.cardW;
            card.shown = false;
         } else if (!(appear * fade <= 0.005F) && !(cy > y + h + 20.0F) && !(cy + 194.0F < y - 20.0F)) {
            card.entered = dev.purxiy.core.asset.AssetMode.reduced() ? 1.0F : Math.max(0.0F, Math.min(1.0F, (local - stagger - 0.12F) / 1.1F));
            c.pushAlpha(fade);
            card.render(f, cx, cy, this.cardW, appear, interactive && fade > 0.6F && !f.masked());
            c.popAlpha();
         } else {
            card.x = cx;
            card.y = cy;
            card.w = this.cardW;
            card.shown = false;
         }
      }

      c.popClip();
      if (this.maxScroll > 1.0F) {
         float trackH = h - 20.0F;
         float thumbH = Math.max(36.0F, trackH * h / contentH);
         float sy = y + 10.0F + (trackH - thumbH) * (offset / this.maxScroll);
         float sx = x + w + 14.0F;
         c.roundRect(sx - 1.5F, sy, 3.0F, thumbH, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.18F * alpha));
      }
   }

   private float fade(float top) {
      float above = top + 194.0F - this.y + 14.0F;
      float below = this.y + this.h - top;
      return smooth(Math.min(above / 70.0F, (below - 30.0F) / 164.0F));
   }

   boolean inside(float mx, float my) {
      return mx >= this.x - 6.0F && mx <= this.x + this.w + 6.0F && my >= this.y - 6.0F && my <= this.y + this.h + 6.0F;
   }

   @Nullable
   ConfigConfigName cardAt(float mx, float my) {
      if (!this.inside(mx, my)) {
         return null;
      } else {
         for (ConfigConfigName card : this.current) {
            if (card != this.hidden && card.contains(mx, my)) {
               return card;
            }
         }

         return null;
      }
   }

   void press(ConfigConfigName card) {
      this.pressed = card;
      card.pressed = true;
   }

   @Nullable
   ConfigConfigName release(float mx, float my) {
      ConfigConfigName card = this.pressed;
      this.pressed = null;
      if (card == null) {
         return null;
      } else {
         card.pressed = false;
         return card.contains(mx, my) ? card : null;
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

   void reveal(ConfigConfigName card) {
      float top = card.ly.target();
      float max = this.maxScroll;
      if (top - this.scrollTarget < 0.0F) {
         this.scrollTarget = Math.max(0.0F, top - 8.0F);
      } else if (top + 194.0F - this.scrollTarget > this.h) {
         this.scrollTarget = Math.min(max, top + 194.0F - this.h + 8.0F);
      }
   }

   void scrollTo(float units) {
      this.scrollTarget = units;
      this.scroll.snap(Math.max(0.0F, Math.min(this.maxScroll, units)));
   }

   void prune(List<ConfigHelper_L> keep) {
      this.cards.keySet().retainAll(keep);
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }
}
