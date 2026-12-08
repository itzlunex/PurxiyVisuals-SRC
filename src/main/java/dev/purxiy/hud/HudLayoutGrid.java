package dev.purxiy.hud;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.widget.WidgetHelper_X;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

final class HudLayoutGrid {
   private static final int COLUMNS = 3;
   private static final float TILE_W = 92.0F;
   private static final float TILE_H = 70.0F;
   private static final float MINI_H = 41.0F;
   private static final float INSET = 4.0F;
   private static final float GAP = 6.0F;
   private static final float PAD = 11.0F;
   private static final float HEADER = 42.0F;
   private static final float FOOTER = 30.0F;
   private static final float INSET_TOP = 3.0F;
   private static final float INSET_BOTTOM = 11.0F;
   private static final float MAX_ROWS = 3.5F;
   private static final float RADIUS = 16.0F;
   private static final float TILE_RADIUS = 10.0F;
   private static final float MARGIN = 14.0F;
   private static final float OFFSET = 6.0F;
   private static final float SEED_W = 34.0F;
   private static final float SEED_H = 16.0F;
   private static final float WIDEN = 0.3F;
   private static final float UNFOLD_DELAY = 0.04F;
   private static final float UNFOLD = 0.46F;
   private static final float TILE_DELAY = 0.05F;
   private static final float TILE_IN = 0.3F;
   private static final float ROW_STAGGER = 0.04F;
   private static final float COLUMN_STAGGER = 0.015F;
   private static final float FLIGHT_LEAD = 0.16F;
   private static final float FLIGHT = 0.5F;
   private static final float EXIT = 0.32F;
   private static final float DRIFT = 6.0F;
   private static final float TILE_DRIFT = 10.0F;
   private static final AssetListener_U SHAPE = AssetListener_U.bezier(0.22F, 0.0F, 0.0F, 1.0F);
   private static final AssetListener_U RISE = AssetListener_U.bezier(0.2F, 0.0F, 0.0F, 1.0F);
   private static final AssetListener_U FLY = AssetListener_U.bezier(0.42F, 0.0F, 0.12F, 1.0F);
   private final List<HudLayoutGrid.i> tiles = new ArrayList<>();
   private final HudHelper_W mini = new HudHelper_W();
   private final HudHelper_W sample = new HudHelper_W();
   private final float[] measured = new float[2];
   private final dev.purxiy.ui.canvas.UiCanvas frame = new dev.purxiy.ui.canvas.UiCanvas();
   private final WidgetHelper_X glass = new WidgetHelper_X(true);
   private final dev.purxiy.core.asset.AssetHelper_O closeHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 32.0F);
   private float scrollTarget;
   private float scrollLimit;
   private final float[] sheet = new float[4];
   private final float[] view = new float[4];
   private float viewTop;
   private float viewBottom;
   private final float[] closeButton = new float[4];
   private final float[] glassToggle = new float[4];
   private boolean open;
   private boolean closing;
   private float clock;
   private float out;
   private float originX;
   private float originY;
   private boolean down;
   private boolean pointerDown;
   private float holdClock = -1.0F;
   private float holdOut = -1.0F;

   boolean visible() {
      return this.open;
   }

   boolean active() {
      return this.open && !this.closing;
   }

   float hudShown() {
      if (!this.open) {
         return 1.0F;
      } else {
         float gone = clamp01(this.clock / 0.12F);
         return 1.0F - gone * (1.0F - this.handOff());
      }
   }

   private float handOff() {
      return AssetListener_U.SMOOTHSTEP.apply(clamp01((this.out - 0.72F) / 0.28F));
   }

   boolean hand() {
      return this.open && this.frame.cursor() == dev.purxiy.ui.canvas.UiCanvas.e.HAND;
   }

   boolean contains(float mx, float my) {
      return this.active() && inside(this.sheet, mx, my);
   }

   void open(float x, float y) {
      if (!this.active()) {
         if (!this.open) {
            this.clock = 0.0F;
            this.out = 0.0F;
            this.originX = x;
            this.originY = y;
            this.down = y < HudHUDAlreadyOwned.layout().height / 2.0F;
            this.scroll.snap(0.0F);
            this.scrollTarget = 0.0F;
            this.tiles.clear();

            for (SettingGroup module : dev.purxiy.core.module.ModuleRegistry.of(ModuleCategory.HUD)) {
               this.tiles.add(new HudLayoutGrid.i(module, picture(module)));
            }
         }

         this.open = true;
         this.closing = false;
         this.glass.snap(dev.purxiy.core.module.ModuleRegistry.HUD.glass.enabled());
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.OPEN, 1.08F, 0.75F);
      }
   }

   void close() {
      if (this.active()) {
         this.closing = true;
         this.pointerDown = false;
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLOSE, 1.08F, 0.6F);
      }
   }

   void reset() {
      this.open = false;
      this.closing = false;
      this.clock = 0.0F;
      this.out = 0.0F;
      this.tiles.clear();
   }

   void hold(float seconds, float fraction) {
      this.holdClock = seconds;
      this.holdOut = fraction;
   }

   @Nullable
   private static HudElement picture(SettingGroup module) {
      List<HudElement> parts = HudHUDAlreadyOwned.parts(module.id());
      return parts.isEmpty() ? null : parts.getLast();
   }

   void render(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx, float mx, float my, float dt, float time, boolean masked) {
      if (this.open) {
         int n = this.tiles.size();
         int cols = ctx.width - 28.0F >= sheetWidth(3) ? 3 : 2;
         int rows = Math.max(1, (n + cols - 1) / cols);
         float sw = sheetWidth(cols);
         float content = 3.0F + (float)rows * 70.0F + (float)(rows - 1) * 6.0F + 11.0F;
         float near = this.down ? this.originY + 6.0F : this.originY - 6.0F;
         float room = (this.down ? ctx.height - 14.0F - near : near - 14.0F) - 42.0F - 30.0F;
         float least = 84.0F;
         float viewH = Math.max(least, Math.min(Math.min(content, 269.0F), room));
         float sh = 42.0F + viewH + 30.0F;
         float sx = clamp(this.originX - sw / 2.0F, 14.0F, ctx.width - 14.0F - sw);
         float sy = clamp(this.down ? near : near - sh, 6.0F, ctx.height - 6.0F - sh);
         set(this.sheet, sx, sy, sw, sh);
         this.viewTop = sy + 42.0F;
         this.viewBottom = sy + 42.0F + viewH;
         this.scrollLimit = Math.max(0.0F, content - viewH);
         this.scrollTarget = clamp(this.scrollTarget, 0.0F, this.scrollLimit);
         float scrolled = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(dt));
         int firstRow = (int)(scrolled / 76.0F);
         int lastRow = Math.max(firstRow, Math.min(rows - 1, (int)((scrolled + viewH - 3.0F) / 76.0F)));
         float lastStart = 0.05F + (float)(lastRow - firstRow) * 0.04F + (float)(cols - 1) * 0.015F;
         float end = Math.max(0.5F, lastStart + Math.max(0.36F, 0.34F));
         float speed = dev.purxiy.core.asset.AssetMode.MENU.speed();
         if (this.closing) {
            this.out = Math.min(1.0F, this.out + dt * speed / 0.32F);
            if (this.out >= 1.0F && this.holdOut < 0.0F) {
               this.reset();
               return;
            }
         } else {
            this.out = Math.max(0.0F, this.out - dt * speed / 0.32F);
            this.clock = Math.min(this.clock + dt * speed, end);
         }

         if (this.holdClock >= 0.0F) {
            this.clock = Math.min(this.holdClock, end);
         }

         if (this.holdOut >= 0.0F) {
            this.out = Math.min(1.0F, this.holdOut);
         }

         float leave = this.out;
         float stay = 1.0F - AssetListener_U.SMOOTHSTEP.apply(clamp01(leave / 0.45F));
         float away = this.down ? 1.0F : -1.0F;
         float kw = SHAPE.apply(clamp01(this.clock / 0.3F)) * (1.0F - AssetListener_U.CUBIC_IN_OUT.apply(clamp01((leave - 0.2F) / 0.8F)));
         float kh = SHAPE.apply(clamp01((this.clock - 0.04F) / 0.46F)) * (1.0F - AssetListener_U.CUBIC_IN_OUT.apply(clamp01(leave / 0.8F)));
         float sheetAlpha = clamp01(this.clock / 0.07F) * (1.0F - AssetListener_U.SMOOTHSTEP.apply(clamp01((leave - 0.45F) / 0.55F)));
         float ox = this.originX;
         float x0 = lerp(ox - 17.0F, sx, kw);
         float x1 = lerp(ox + 17.0F, sx + sw, kw);
         float y0 = lerp(this.down ? near : near - 16.0F, sy, kh);
         float y1 = lerp(this.down ? near + 16.0F : near, sy + sh, kh);
         float w = x1 - x0;
         float h = y1 - y0;
         float radius = Math.min(lerp(8.0F, 16.0F, Math.min(kw, kh)), Math.min(w, h) / 2.0F);
         float left = (x0 + x1) / 2.0F - sw / 2.0F;
         float dim = AssetListener_U.STANDARD.apply(clamp01(this.clock / 0.3F)) * (1.0F - AssetListener_U.SMOOTHSTEP.apply(leave));
         c.rect(-50.0F, -50.0F, ctx.width + 100.0F, ctx.height + 100.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16317170), 0.42F * dim));
         c.captureBackdrop();
         if (sheetAlpha > 0.003F) {
            c.pushAlpha(sheetAlpha);
            dev.purxiy.ui.canvas.CanvasNone.surface(c, x0, y0, w, h, radius, 1.0F, 0.3F);
            c.popAlpha();
         }

         float viewTop = Math.max(this.viewTop, y0 + 42.0F);
         float viewBottom = Math.min(this.viewBottom, y1 - 30.0F);
         set(this.view, left, viewTop, sw, Math.max(0.0F, viewBottom - viewTop));
         this.frame.begin(c, time, dt, mx, my, this.pointerDown);
         this.frame.mask(this.closing || masked);
         boolean pointerInView = inside(this.view, mx, my);
         c.pushClip(x0, y0, w, h, radius);
         float nearIn = RISE.apply(clamp01((this.clock - 0.07F) / 0.26F));
         float farIn = RISE.apply(clamp01((this.clock - 0.16F) / 0.3F));
         float headIn = this.down ? nearIn : farIn;
         float footIn = this.down ? farIn : nearIn;
         this.header(c, left, y0, sw, dt, headIn * stay, -away * (1.0F - headIn) * 6.0F);
         this.footer(c, left, y1 - 30.0F, sw, dt, footIn * stay, -away * (1.0F - footIn) * 6.0F);
         float home = AssetListener_U.CUBIC_IN_OUT.apply(clamp01(leave / 0.72F));

         for (int i = 0; i < n; i++) {
            HudLayoutGrid.i tile = this.tiles.get(i);
            int col = i % cols;
            int row = i / cols;
            float tx = left + 11.0F + (float)col * 98.0F;
            float ty = this.viewTop + 3.0F + (float)row * 76.0F - scrolled;
            set(tile.rect, tx, ty, 92.0F, 70.0F);
            tile.shown = clamp01(1.0F - (Math.max(0.0F, viewTop - ty) + Math.max(0.0F, ty + 70.0F - viewBottom)) / 52.5F);
            tile.rest = clamp01(1.0F - (Math.max(0.0F, this.viewTop - ty) + Math.max(0.0F, ty + 70.0F - this.viewBottom)) / 52.5F);
            int order = Math.max(0, Math.min(lastRow - firstRow, this.down ? row - firstRow : lastRow - row));
            float start = 0.05F + (float)order * 0.04F + (float)col * 0.015F;
            tile.in = RISE.apply(clamp01((this.clock - start) / 0.3F));
            tile.fade = RISE.apply(clamp01((this.clock - start - 0.06F) / 0.3F));
            float leaves = Math.max(0.0F, start - 0.16F);
            float lands = start - 0.16F + 0.5F;
            tile.flight = FLY.apply(clamp01((this.clock - leaves) / (lands - leaves))) * (1.0F - home);
         }

         c.pushClip(left, viewTop, sw, Math.max(0.0F, viewBottom - viewTop), w < sw - 0.5F ? radius : 0.0F);

         for (HudLayoutGrid.i tile : this.tiles) {
            this.card(c, tile, stay, dt, pointerInView);
         }

         c.captureBackdrop();
         this.prepareContexts(ctx);
         float handOff = this.handOff();

         for (HudLayoutGrid.i tile : this.tiles) {
            this.picture(c, tile, stay, handOff, false);
         }

         for (HudLayoutGrid.i tile : this.tiles) {
            this.caption(c, tile, stay, dt, pointerInView);
         }

         c.popClip();
         this.edges(c, left, sw, viewTop, Math.max(0.0F, viewBottom - viewTop), scrolled, Math.min(headIn, footIn) * stay);
         c.popClip();

         for (HudLayoutGrid.i tile : this.tiles) {
            this.picture(c, tile, stay, handOff, true);
         }
      }
   }

   private static float sheetWidth(int cols) {
      return 22.0F + (float)cols * 92.0F + (float)(cols - 1) * 6.0F;
   }

   private void header(dev.purxiy.gfx.GfxAlphaDepth c, float sx, float sy, float sw, float dt, float p, float shift) {
      float cy = sy + 21.0F + 1.0F;
      boolean live = p > 0.6F;
      this.closeButton[2] = 0.0F;
      if (!(p <= 0.01F)) {
         c.pushAlpha(p);
         c.push();
         c.translate(0.0F, shift);
         float ts = 22.0F;
         float tx = sx + 11.0F;
         dev.purxiy.ui.canvas.CanvasNone.iconTile(c, tx, cy - ts / 2.0F, ts, 7.0F, "layout-grid", 1.0F, 0.0F);
         float textX = tx + ts + 9.0F;
         c.text(FontInterRegular.SEMIBOLD, "HUD elements", textX, cy - 5.5F, 10.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         int on = 0;

         for (HudLayoutGrid.i tile : this.tiles) {
            on += tile.module.enabled() ? 1 : 0;
         }

         c.text(FontInterRegular.MEDIUM, on + " of " + this.tiles.size() + " active", textX, cy + 6.5F, 7.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         float r = 9.0F;
         float bx = sx + sw - 11.0F - r;
         boolean hover = false;
         if (live) {
            set(this.closeButton, bx - r, cy - r, r * 2.0F, r * 2.0F);
            hover = this.frame.hover(this.closeButton, bx - r, cy - r, r * 2.0F, r * 2.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float hv = this.closeHover.target(hover ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         c.circle(bx, cy, r, dev.purxiy.gfx.GfxHelper_L.lerp(251658239, 587202559, hv));
         c.icon("x", bx, cy, 9.0F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv));
         c.pop();
         c.popAlpha();
      }
   }

   private void footer(dev.purxiy.gfx.GfxAlphaDepth c, float sx, float fy, float sw, float dt, float p, float shift) {
      this.glassToggle[2] = 0.0F;
      if (!(p <= 0.01F)) {
         float cy = fy + 15.0F - 1.0F;
         c.pushAlpha(p);
         c.push();
         c.translate(0.0F, shift);
         c.text(FontInterRegular.MEDIUM, "Right-click a tile for its settings", sx + 11.0F + 1.0F, cy, 7.0F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         String label = dev.purxiy.core.module.ModuleRegistry.HUD.glass.name();
         float sw2 = 18.0F;
         float shh = 10.0F;
         float tx = sx + sw - 11.0F - sw2;
         float lw = c.textWidth(FontInterRegular.MEDIUM, label, 7.5F);
         boolean hover = false;
         if (p > 0.6F) {
            set(this.glassToggle, tx - lw - 9.0F, cy - 8.0F, lw + 9.0F + sw2, 16.0F);
            hover = this.frame.hover(this.glassToggle, this.glassToggle[0], this.glassToggle[1], this.glassToggle[2], 16.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         c.text(FontInterRegular.MEDIUM, label, tx - 7.0F, cy, 7.5F, hover ? ThemePalette.TEXT : ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         this.glass.render(this.frame, tx, cy - shh / 2.0F, sw2, shh, dev.purxiy.core.module.ModuleRegistry.HUD.glass.enabled(), hover, false);
         c.pop();
         c.popAlpha();
      }
   }

   private void edges(dev.purxiy.gfx.GfxAlphaDepth c, float sx, float sw, float top, float viewH, float scrolled, float p) {
      if (!(p <= 0.01F) && !(this.scrollLimit <= 0.5F)) {
         c.pushAlpha(p);
         float above = clamp01(scrolled / 14.0F);
         float below = clamp01((this.scrollLimit - scrolled) / 14.0F);
         c.rect(sx + 11.0F, top - 0.5F, sw - 22.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * above));
         c.rect(sx + 11.0F, top + viewH - 0.5F, sw - 22.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * below));
         float track = viewH - 16.0F;
         float bar = Math.max(18.0F, track * viewH / (viewH + this.scrollLimit));
         float at = top + 8.0F + (track - bar) * (scrolled / this.scrollLimit);
         c.roundRect(sx + sw - 5.5F, at, 2.0F, bar, 1.0F, 788529151);
         c.popAlpha();
      }
   }

   private void card(dev.purxiy.gfx.GfxAlphaDepth c, HudLayoutGrid.i tile, float stay, float dt, boolean pointerInView) {
      float[] r = tile.rect;
      boolean hover = pointerInView && tile.shown > 0.5F && tile.in > 0.6F && this.frame.inside(r[0], r[1], r[2], r[3]);
      float hv = tile.hover.target(hover ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
      float on = tile.on.target(tile.module.enabled() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
      float p = tile.in * stay * tile.shown;
      if (!(p <= 0.01F)) {
         c.pushAlpha(p);
         this.enter(c, tile);
         if (hv > 0.01F) {
            c.glow(r[0], r[1], r[2], r[3], 10.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.14F * hv));
         }

         c.roundRect(r[0], r[1], r[2], r[3], 10.0F, dev.purxiy.gfx.GfxHelper_L.lerp(150994943, 335544319, Math.max(hv, on * 0.45F)));
         c.roundRect(r[0] + 4.0F, r[1] + 4.0F, r[2] - 8.0F, 41.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16448756), 0.36F));
         c.roundRectOutlineGradient(
            r[0],
            r[1],
            r[2],
            r[3],
            10.0F,
            1.0F,
            90.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(352321535, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.3F), on), dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.85F), hv),
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(100663295, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.1F), on), dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.35F), hv)
         );
         c.pop();
         c.popAlpha();
      }
   }

   private void enter(dev.purxiy.gfx.GfxAlphaDepth c, HudLayoutGrid.i tile) {
      float[] r = tile.rect;
      c.push();
      c.translate(0.0F, this.lift(tile));
      c.scaleAround(grow(tile), r[0] + r[2] / 2.0F, r[1] + r[3] / 2.0F);
   }

   private float lift(HudLayoutGrid.i tile) {
      return (float)(this.down ? -1 : 1) * (1.0F - tile.in) * 10.0F - tile.hover.value() * 1.5F;
   }

   private static float grow(HudLayoutGrid.i tile) {
      return 0.94F + 0.06F * tile.in;
   }

   private void picture(dev.purxiy.gfx.GfxAlphaDepth c, HudLayoutGrid.i tile, float stay, float handOff, boolean onTheWay) {
      HudElement element = tile.element;
      float[] r = tile.rect;
      float on = tile.on.value();
      float flight = tile.flight;
      float s = grow(tile);
      float mw = r[2] - 8.0F;
      float mh = 41.0F;
      float tcy = r[1] + r[3] / 2.0F;
      float endX = r[0] + r[2] / 2.0F;
      float endY = tcy + (r[1] + 4.0F + mh / 2.0F - tcy) * s + this.lift(tile);
      float faded = tile.fade * stay * tile.shown;
      if (element != null && (tile.module.enabled() || tile.module != dev.purxiy.core.module.ModuleRegistry.byId("spotify_player"))) {
         boolean target = false;
         if (!element.laidOut) {
            element.measure(this.mini, this.measured);
            element.width = Math.max(1.0F, this.measured[0]);
            element.height = Math.max(1.0F, this.measured[1]);
         }

         float w = element.width;
         float h = element.height;
         float fit = Math.min(1.0F, Math.min((mw - 10.0F) / w, (mh - 7.0F) / h)) * s;
         boolean flies = element.laidOut && element.presence.value() > 0.5F;
         boolean landed = !flies || flight > 0.985F;
         if (onTheWay != landed) {
            float cx;
            float cy;
            float scale;
            float alpha;
            if (flies) {
               float startX = element.renderX.value() + element.renderWidth() / 2.0F;
               float startY = element.renderY.value() + element.renderHeight() / 2.0F;
               float toY = tile.rest > 0.0F ? endY : clamp(endY, this.viewTop + mh / 2.0F, this.viewBottom - mh / 2.0F);
               cx = lerp(startX, endX, flight);
               cy = lerp(startY, toY, flight);
               scale = lerp(element.renderScale.value(), fit, flight);
               alpha = lerp(1.0F, tile.shown * (0.4F + 0.6F * on), flight) * (1.0F - handOff);
            } else {
               cx = endX;
               cy = endY;
               scale = fit * (0.9F + 0.1F * tile.fade);
               alpha = faded * (0.4F + 0.6F * on);
            }

            if (!(alpha <= 0.01F)) {
               if (!onTheWay) {
                  c.pushClip(r[0] + 4.0F + (1.0F - s) * mw / 2.0F, endY - mh * s / 2.0F, mw * s, mh * s, 7.0F);
               }

               c.push();
               c.translate(cx - w * scale / 2.0F, cy - h * scale / 2.0F);
               c.scale(scale);
               c.pushAlpha(alpha);
               dev.purxiy.hud.HudColumn2 var30 = element.group;
               element.group = null;
               element.renderMiniature(c, this.mini);
               element.group = var30;
               c.popAlpha();
               c.pop();
               if (!onTheWay) {
                  c.popClip();
               }
            }
         }
      } else if (!onTheWay && !(faded <= 0.01F)) {
         if (element == null) {
            c.pushAlpha(faded * (0.45F + 0.55F * on));
            c.icon(tile.module.icon(), endX, endY, 17.0F * s, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.PURPLE, on));
         } else {
            c.pushAlpha(faded * (0.4F + 0.6F * on));
            c.push();
            c.scaleAround(s * 0.9F, endX, endY);
            music(c, endX, endY);
            c.pop();
         }

         c.popAlpha();
      }
   }

   private static void music(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy) {
      float w = 76.0F;
      float h = 30.0F;
      float x = cx - w / 2.0F;
      float y = cy - h / 2.0F;
      c.roundRect(x, y, w, h, 7.0F, ThemeUniforms.tint(-938800875));
      c.roundRectOutline(x, y, w, h, 7.0F, 1.0F, 452984831);
      c.roundRectGradient(x + 5.0F, y + 5.0F, 20.0F, 20.0F, 5.0F, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
      c.icon("music", x + 15.0F, y + 15.0F, 10.0F, -419430401);
      c.roundRect(x + 30.0F, y + 8.0F, 30.0F, 3.5F, 1.75F, 1728053247);
      c.roundRect(x + 30.0F, y + 14.0F, 20.0F, 3.0F, 1.5F, 872415231);
      c.roundRect(x + 30.0F, y + 21.0F, 40.0F, 1.5F, 0.75F, 654311423);
      c.roundRectGradient(x + 30.0F, y + 21.0F, 16.0F, 1.5F, 0.75F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
   }

   private void caption(dev.purxiy.gfx.GfxAlphaDepth c, HudLayoutGrid.i tile, float stay, float dt, boolean pointerInView) {
      float[] r = tile.rect;
      tile.gear[2] = 0.0F;
      float p = tile.in * stay * tile.shown;
      if (!(p <= 0.01F)) {
         float hv = tile.hover.value();
         float lift = this.lift(tile);
         boolean enabled = tile.module.enabled();
         c.pushAlpha(p);
         this.enter(c, tile);
         float cy = r[1] + 4.0F + 41.0F + 12.5F;
         float sw = 16.0F;
         float shh = 9.0F;
         float nameX = r[0] + 7.0F;
         c.text(
            FontInterRegular.MEDIUM,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(FontInterRegular.MEDIUM, tile.module.name(), 7.5F, r[0] + r[2] - 7.0F - sw - 5.0F - nameX, 0.0F),
            nameX,
            cy,
            7.5F,
            enabled ? ThemePalette.TEXT : ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         tile.toggle.render(this.frame, r[0] + r[2] - 7.0F - sw, cy - shh / 2.0F, sw, shh, enabled, hv > 0.5F, false);
         if (tile.element != null && tile.element.group != null) {
            float lx = r[0] + 4.0F + 8.0F;
            float ly = r[1] + 4.0F + 8.0F;
            c.circle(lx, ly, 5.5F, ThemeUniforms.tint(-1291122411));
            c.icon("link", lx, ly, 6.5F, ThemePalette.PURPLE);
         }

         float gr = 6.5F;
         float gx = r[0] + r[2] - 4.0F - 3.5F - gr;
         float gy = r[1] + 4.0F + 3.5F + gr;
         boolean usable = pointerInView && tile.shown > 0.5F && tile.in > 0.6F;
         if (usable) {
            set(tile.gear, gx - gr, gy - gr + lift, gr * 2.0F, gr * 2.0F);
         }

         boolean overGear = usable && this.frame.inside(gx - gr, gy - gr + lift, gr * 2.0F, gr * 2.0F);
         float gh = tile.gearHover.target(overGear ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
         if (hv > 0.01F) {
            c.pushAlpha(hv);
            c.shadow(gx - gr, gy - gr, gr * 2.0F, gr * 2.0F, gr, 6.0F, 0.0F, 0.0F, 1.0F, 1426063360);
            c.circle(gx, gy, gr, dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(-535424986), ThemeUniforms.tint(-265806780), gh));
            c.ring(gx, gy, gr - 0.5F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(654311423, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.9F), gh));
            c.icon("settings-2", gx, gy, 7.5F, dev.purxiy.gfx.GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, gh));
            c.popAlpha();
         }

         if (usable && this.frame.inside(r[0], r[1], r[2], r[3])) {
            this.frame.claim(tile, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         c.pop();
         c.popAlpha();
      }
   }

   private void prepareContexts(HudHelper_W ctx) {
      HudHelper_W m = this.mini;
      m.mc = ctx.mc;
      m.player = ctx.player;
      m.level = ctx.level;
      m.time = ctx.time;
      m.dt = ctx.dt;
      m.partialTick = ctx.partialTick;
      m.editing = true;
      m.width = ctx.width;
      m.height = ctx.height;
      HudHelper_W s = this.sample;
      s.mc = ctx.mc;
      s.player = null;
      s.level = null;
      s.time = ctx.time;
      s.dt = ctx.dt;
      s.partialTick = 1.0F;
      s.editing = true;
      s.width = ctx.width;
      s.height = ctx.height;
   }

   boolean mouseDown(float mx, float my, int button) {
      if (!this.active()) {
         return false;
      } else if (!this.contains(mx, my)) {
         return false;
      } else {
         this.pointerDown = button == 0;
         if (inside(this.closeButton, mx, my)) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            this.close();
            return true;
         } else if (button == 0 && inside(this.glassToggle, mx, my)) {
            dev.purxiy.core.module.ModuleRegistry.HUD.glass.toggle();
            SoundHelper_V.play(dev.purxiy.core.module.ModuleRegistry.HUD.glass.enabled() ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return true;
         } else {
            HudLayoutGrid.i tile = this.tileAt(mx, my);
            if (tile == null) {
               return true;
            } else {
               if (button != 1 && (button != 0 || !(tile.hover.value() > 0.3F) || !inside(tile.gear, mx, my))) {
                  if (button == 0) {
                     tile.module.toggle();
                     SoundHelper_V.play(tile.module.enabled() ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
                  }
               } else {
                  HudColumn.openSettings(tile.module, tile.element, new float[]{this.sheet[0], tile.rect[1], this.sheet[2], tile.rect[3]});
               }

               return true;
            }
         }
      }
   }

   void mouseUp() {
      this.pointerDown = false;
   }

   boolean scroll(float mx, float my, double amount) {
      if (!this.contains(mx, my)) {
         return false;
      } else {
         this.scrollBy(amount);
         return true;
      }
   }

   void scrollBy(double amount) {
      this.scrollTarget = clamp(this.scrollTarget - (float)amount * 76.0F * 0.6F, 0.0F, this.scrollLimit);
   }

   @Nullable
   private HudLayoutGrid.i tileAt(float mx, float my) {
      if (!inside(this.view, mx, my)) {
         return null;
      } else {
         for (HudLayoutGrid.i tile : this.tiles) {
            if (tile.shown > 0.5F && inside(tile.rect, mx, my)) {
               return tile;
            }
         }

         return null;
      }
   }

   @Nullable
   String hint(float mx, float my) {
      HudLayoutGrid.i tile = this.tileAt(mx, my);
      if (tile != null) {
         return tile.module.enabled() ? "Click to switch it off  ·  Right-click for its settings" : "Click to switch it on  ·  Right-click for its settings";
      } else {
         return "Every HUD element  ·  Esc or a click outside closes this";
      }
   }

   private static void set(float[] r, float x, float y, float w, float h) {
      r[0] = x;
      r[1] = y;
      r[2] = w;
      r[3] = h;
   }

   private static boolean inside(float[] r, float x, float y) {
      return r[2] > 0.0F && x >= r[0] && x <= r[0] + r[2] && y >= r[1] && y <= r[1] + r[3];
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float clamp01(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private static float clamp(float v, float min, float max) {
      return max < min ? (min + max) / 2.0F : Math.max(min, Math.min(max, v));
   }

   private static final class i {
      final SettingGroup module;
      @Nullable
      final HudElement element;
      final WidgetHelper_X toggle;
      final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O gearHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O on;
      final float[] rect = new float[4];
      final float[] gear = new float[4];
      float in;
      float fade;
      float flight;
      float shown = 1.0F;
      float rest = 1.0F;

      i(SettingGroup module, @Nullable HudElement element) {
         this.module = module;
         this.element = element;
         this.toggle = new WidgetHelper_X(module.enabled());
         this.on = dev.purxiy.core.asset.AssetHelper_O.smooth(module.enabled() ? 1.0F : 0.0F);
      }
   }
}
