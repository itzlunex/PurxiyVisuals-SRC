package dev.purxiy.ui.screen;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.setting.SettingColors;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxPurxiyItemPictures;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_1799;
import javax.annotation.Nullable;

final class ScreenChosen {
   private static final float MAX_WIDTH = 800.0F;
   private static final float MAX_HEIGHT = 640.0F;
   private static final float PAD = 26.0F;
   private static final float HEADER = 92.0F;
   private static final float SEARCH_ROW = 46.0F;
   private static final float CHIP_ROW = 42.0F;
   private static final float FOOTER = 56.0F;
   private static final float TILE_H = 60.0F;
   private static final float GAP = 10.0F;
   private static final float MIN_TILE_W = 214.0F;
   private static final String ALL = "All";
   private static final String CHOSEN = "Chosen";
   private static final int[] SWATCHES = new int[]{
      16757852, 16740230, 15765855, 16177267, 10217082, 8253640, 6091494, 9423103, 9346047, 12160255, 16748498, 15920895
   };
   final SettingColors setting;
   private final List<SettingColors.r> choices;
   private final List<ScreenChosen.i> chips = new ArrayList<>();
   private final Map<String, class_1799> icons = new HashMap<>();
   private final Map<String, ScreenChosen.w> tiles = new HashMap<>();
   private List<SettingColors.r> shown = List.of();
   private String query = "";
   private String chip = "All";
   private int filtered = -1;
   private final AssetHelper_O open = new AssetHelper_O(0.0F, 230.0F, 28.0F);
   private final AssetHelper_O scroll = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O chipX = AssetHelper_O.snappy(0.0F);
   private final AssetHelper_O chipW = AssetHelper_O.snappy(0.0F);
   private boolean chipPlaced;
   private final AssetHelper_O closeHover = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O allHover = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O clearHover = AssetHelper_O.smooth(0.0F);
   private final Object closeKey = new Object();
   private final Object allKey = new Object();
   private final Object clearKey = new Object();
   private final dev.purxiy.ui.widget.WidgetListener_T search;
   private boolean closing;
   private float scrollTarget;
   private float maxScroll;
   private float ox;
   private float oy;
   private float ow;
   private float oh;
   private float px;
   private float py;
   private float pw;
   private float ph;
   private float gridTop;
   private float gridBottom;
   private float allX;
   private float allW;
   private float clearX;
   private float clearW;
   private float actionY;
   private float actionH;
   private ScreenChosen.f swatches;

   ScreenChosen(SettingColors setting, float x, float y, float w, float h) {
      this.setting = setting;
      this.choices = setting.choices();
      this.origin(x, y, w, h);
      this.open.target(1.0F);
      Map<String, Integer> groups = new LinkedHashMap<>();

      for (SettingColors.r choice : this.choices) {
         groups.merge(choice.group(), 1, Integer::sum);
      }

      this.chips.add(new ScreenChosen.i("All", "All"));
      this.chips.add(new ScreenChosen.i("Chosen", "Chosen"));
      if (groups.size() > 1) {
         for (String group : groups.keySet()) {
            this.chips.add(new ScreenChosen.i(group, group));
         }
      }

      this.search = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return ScreenChosen.this.query;
         }

         @Override
         public void set(String value) {
            ScreenChosen.this.query = value;
            ScreenChosen.this.filtered = -1;
            ScreenChosen.this.scrollTarget = 0.0F;
         }

         @Override
         public int maxLength() {
            return 48;
         }

         @Nullable
         @Override
         public String placeholder() {
            return I18n.tr("Search " + setting.plural());
         }
      }).icon("search");
   }

   void origin(float x, float y, float w, float h) {
      this.ox = x;
      this.oy = y;
      this.ow = w;
      this.oh = h;
   }

   float progress() {
      return Math.max(0.0F, Math.min(1.0F, this.open.value()));
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.015F;
   }

   void close() {
      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
         this.search.blur();
         if (this.swatches != null) {
            this.swatches.close();
         }

         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   class_1799 icon(SettingColors.r choice) {
      return this.icons.computeIfAbsent(choice.id(), id -> choice.icon().get());
   }

   private void filter() {
      if (this.filtered != 0) {
         this.filtered = 0;
         String q = this.query.trim().toLowerCase(Locale.ROOT);
         List<SettingColors.r> list = new ArrayList<>();

         for (SettingColors.r choice : this.choices) {
            if ((this.chip.equals("Chosen") ? this.setting.has(choice.id()) : this.chip.equals("All") || choice.group().equals(this.chip))
               && (q.isEmpty() || this.matches(choice, q))) {
               list.add(choice);
            }
         }

         this.shown = list;
      }
   }

   private boolean matches(SettingColors.r choice, String q) {
      String name = choice.literal() ? choice.name() : I18n.tr(choice.name());
      return name.toLowerCase(Locale.ROOT).contains(q)
         || choice.name().toLowerCase(Locale.ROOT).contains(q)
         || choice.id().toLowerCase(Locale.ROOT).contains(q);
   }

   private int count(String chip) {
      if (chip.equals("All")) {
         return this.choices.size();
      } else if (chip.equals("Chosen")) {
         return this.setting.count();
      } else {
         int n = 0;

         for (SettingColors.r choice : this.choices) {
            if (choice.group().equals(chip)) {
               n++;
            }
         }

         return n;
      }
   }

   private ScreenChosen.w tile(SettingColors.r choice) {
      return this.tiles.computeIfAbsent(choice.id(), id -> new ScreenChosen.w(this.setting.has(id)));
   }

   void render(UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float qc = Math.max(0.0F, Math.min(1.0F, q));
      float w = c.width();
      float h = c.height();
      this.pw = Math.min(800.0F, w - 96.0F);
      this.ph = Math.min(640.0F, h - 92.0F);
      this.px = w / 2.0F - this.pw / 2.0F;
      this.py = Math.max(60.0F, h / 2.0F - this.ph / 2.0F + 8.0F);
      this.filter();
      c.rect(0.0F, 0.0F, w, h, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16514294), 0.36F * qc));
      c.captureBackdrop();
      float x = lerp(this.ox, this.px, q);
      float y = lerp(this.oy, this.py, q);
      float sw = lerp(this.ow, this.pw, q);
      float sh = lerp(this.oh, this.ph, q);
      float r = lerp(this.oh / 2.0F, 24.0F, qc);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, sw, sh, r, lerp(0.25F, 1.0F, qc), 0.32F);
      float stackFrom = this.ox + 12.0F;
      float stackTo = this.px + 26.0F;
      float stackSize = lerp(20.0F, 42.0F, q);
      float stackCy = lerp(this.oy + this.oh / 2.0F, this.py + 26.0F + 21.0F, q);
      stack(c, this, this.setting, lerp(stackFrom, stackTo, q), stackCy, stackSize, 3);
      float stackW = stackWidth(this.setting, stackSize, 3);
      float content = smooth((q - 0.42F) / 0.58F);
      this.count(c, q, content, lerp(stackFrom, stackTo, q) + stackW + 8.0F, stackCy);
      if (!(content <= 0.01F)) {
         c.pushAlpha(content);
         c.pushClip(x, y, sw, sh, r);
         float scale = Math.max(0.01F, sw / this.pw);
         c.push();
         c.translate(x, y);
         c.scale(scale);
         c.translate(-this.px, -this.py);
         boolean interactive = !this.closing && qc > 0.92F && (this.swatches == null || this.swatches.closing);
         float rise = (1.0F - content) * 8.0F;
         float tx = this.px + 26.0F + stackW + 14.0F;
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, this.setting.name(), tx, this.py + 26.0F + 4.0F + rise, 20.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
         String description = this.setting.description() == null ? "" : this.setting.description();
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, description, 12.5F, this.pw - (tx - this.px) - 26.0F - 150.0F, 0.0F),
            tx,
            this.py + 26.0F + 30.0F + rise,
            12.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2
         );
         this.closeButton(f, c, interactive);
         float toolTop = this.py + 92.0F;
         c.rect(this.px + 26.0F, toolTop - 0.5F, this.pw - 52.0F, 1.0F, 318767103);
         float searchCy = toolTop + 12.0F + 16.0F + rise * 1.4F;
         this.actions(f, c, searchCy, interactive);
         this.search.render(f, this.px + 26.0F, searchCy, this.allX - 10.0F - (this.px + 26.0F), interactive);
         this.chips(f, c, toolTop + 46.0F + 21.0F + 2.0F + rise * 1.8F, interactive);
         this.gridTop = toolTop + 46.0F + 42.0F + 8.0F;
         this.gridBottom = this.py + this.ph - 56.0F;
         this.grid(f, c, content, interactive);
         this.footer(c);
         c.pop();
         c.popClip();
         c.popAlpha();
         if (this.swatches != null) {
            this.swatches.render(f, c);
            if (this.swatches.finished()) {
               this.swatches = null;
            }
         }
      }
   }

   private void count(dev.purxiy.gfx.GfxAlphaDepth c, float q, float content, float wordsX, float wordsCy) {
      int n = this.setting.count();
      String small = n == 0 ? I18n.tr("Choose") : n + " " + I18n.tr("chosen");
      float buttonText = 1.0F - smooth(q / 0.4F);
      if (buttonText > 0.01F) {
         c.pushAlpha(buttonText);
         I18n.pause();
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, small, wordsX, wordsCy, 12.0F, n == 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
         I18n.resume();
         c.popAlpha();
      }

      if (content > 0.01F) {
         String total = n + " / " + this.choices.size();
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, total, 11.0F);
         float cw = tw + 20.0F;
         float ch = 22.0F;
         float cx = this.px + this.pw - 26.0F - 30.0F - 12.0F - cw;
         float cy = this.py + 26.0F + 15.0F - ch / 2.0F;
         c.pushAlpha(content);
         c.roundRect(cx, cy, cw, ch, ch / 2.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.16F));
         c.roundRectOutline(cx, cy, cw, ch, ch / 2.0F, 1.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.5F));
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, total, cx + cw / 2.0F, cy + ch / 2.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
         c.popAlpha();
      }
   }

   private void closeButton(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, boolean interactive) {
      float size = 30.0F;
      float bx = this.px + this.pw - 20.0F - size;
      float by = this.py + 20.0F;
      boolean hovered = interactive && f.hover(this.closeKey, bx, by, size, size, UiCanvas.e.HAND);
      float hv = this.closeHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      c.circle(bx + size / 2.0F, by + size / 2.0F, size / 2.0F, GfxHelper_L.withAlpha(-1, 0.05F + 0.08F * hv));
      c.icon("x", bx + size / 2.0F, by + size / 2.0F, 15.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
   }

   private void actions(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float cy, boolean interactive) {
      float h = 30.0F;
      float right = this.px + this.pw - 26.0F;
      String clear = "Clear";
      String all = "Choose all";
      this.clearW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, clear, 11.5F) + 40.0F;
      this.allW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, all, 11.5F) + 40.0F;
      this.clearX = right - this.clearW;
      this.allX = this.clearX - 8.0F - this.allW;
      this.actionY = cy - h / 2.0F;
      this.actionH = h;
      boolean anyShown = false;
      boolean anyChosen = false;

      for (SettingColors.r choice : this.shown) {
         boolean chosen = this.setting.has(choice.id());
         anyShown |= !chosen;
         anyChosen |= chosen;
      }

      this.action(f, c, this.allKey, this.allHover, this.allX, this.allW, cy, "check-check", all, anyShown && interactive);
      this.action(f, c, this.clearKey, this.clearHover, this.clearX, this.clearW, cy, "eraser", clear, anyChosen && interactive);
   }

   private void action(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, Object key, AssetHelper_O hover, float x, float w, float cy, String icon, String label, boolean live) {
      float h = this.actionH;
      boolean hovered = live && f.hover(key, x, cy - h / 2.0F, w, h, UiCanvas.e.HAND);
      float hv = hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      int text = live ? GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv) : GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.7F);
      c.roundRect(x, cy - h / 2.0F, w, h, h / 2.0F, GfxHelper_L.lerp(218103807, 419430399, hv));
      c.roundRectOutline(x, cy - h / 2.0F, w, h, h / 2.0F, 1.0F, GfxHelper_L.lerp(419430399, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.6F), hv));
      c.icon(icon, x + 17.0F, cy, 13.0F, text);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, x + 29.0F, cy, 11.5F, text, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
   }

   private void chips(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float cy, boolean interactive) {
      float x = this.px + 26.0F;
      float h = 28.0F;
      ScreenChosen.i active = null;

      for (ScreenChosen.i chip : this.chips) {
         String number = Integer.toString(this.count(chip.name));
         chip.w = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, chip.label, 11.5F) + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, number, 10.5F) + 34.0F;
         chip.x = x;
         x += chip.w + 6.0F;
         if (chip.name.equals(this.chip)) {
            active = chip;
         }
      }

      if (active != null) {
         if (!this.chipPlaced) {
            this.chipX.snap(active.x);
            this.chipW.snap(active.w);
            this.chipPlaced = true;
         }

         float lx = this.chipX.target(active.x).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float lw = this.chipW.target(active.w).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         c.glow(lx, cy - h / 2.0F, lw, h, h / 2.0F, 14.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.22F));
         c.roundRectGradient(lx, cy - h / 2.0F, lw, h, h / 2.0F, 0.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.85F), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
         c.roundRectCorners(lx, cy - h / 2.0F, lw, h, h / 2.0F, 822083583, 352321535, 16777215, 16777215);
      }

      for (ScreenChosen.i chipx : this.chips) {
         boolean on = chipx == active;
         boolean hovered = interactive && !on && f.hover(chipx.key, chipx.x, cy - h / 2.0F, chipx.w, h, UiCanvas.e.HAND);
         float hv = chipx.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         if (!on) {
            c.roundRect(chipx.x, cy - h / 2.0F, chipx.w, h, h / 2.0F, GfxHelper_L.lerp(184549375, 385875967, hv));
            c.roundRectOutline(chipx.x, cy - h / 2.0F, chipx.w, h, h / 2.0F, 1.0F, GfxHelper_L.lerp(385875967, 754974719, hv));
         }

         int text = on ? dev.purxiy.ui.theme.ThemePalette.TEXT : GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
         float lw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, chipx.label, 11.5F);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, chipx.label, chipx.x + 14.0F, cy, 11.5F, text, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            Integer.toString(this.count(chipx.name)),
            chipx.x + 14.0F + lw + 6.0F,
            cy,
            10.5F,
            on ? GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, 0.75F) : dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            FontMode.MIDDLE
         );
      }
   }

   private void grid(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float content, boolean interactive) {
      float gx = this.px + 26.0F;
      float gw = this.pw - 52.0F;
      float visible = this.gridBottom - this.gridTop;
      int cols = Math.max(1, (int)((gw + 10.0F) / 224.0F));
      float tw = (gw - (float)(cols - 1) * 10.0F) / (float)cols;
      int rows = (this.shown.size() + cols - 1) / cols;
      float contentH = rows == 0 ? 0.0F : (float)rows * 70.0F - 10.0F;
      this.maxScroll = Math.max(0.0F, contentH - visible + 6.0F);
      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));

      for (ScreenChosen.w tile : this.tiles.values()) {
         tile.placed = false;
      }

      if (this.shown.isEmpty()) {
         this.empty(c, this.gridTop + visible / 2.0F);
      } else {
         c.pushClip(this.px, this.gridTop - 4.0F, this.pw, visible + 8.0F);
         int first = Math.max(0, (int)((offset - 8.0F) / 70.0F));
         int last = Math.min(rows - 1, (int)((offset + visible + 8.0F) / 70.0F));

         for (int row = first; row <= last; row++) {
            float top = this.gridTop + 4.0F + (float)row * 70.0F - offset;
            float shownRow = (float)(row - first);
            float reveal = smooth((content * 1.25F - shownRow * 0.07F) / 0.5F);
            if (!(reveal <= 0.01F)) {
               float edge = Math.min(smooth((top + 51.0F - this.gridTop) / 60.0F), smooth((this.gridBottom - top - 9.0F) / 60.0F));

               for (int col = 0; col < cols; col++) {
                  int index = row * cols + col;
                  if (index >= this.shown.size()) {
                     break;
                  }

                  SettingColors.r choice = this.shown.get(index);
                  ScreenChosen.w tile = this.tile(choice);
                  float tx = gx + (float)col * (tw + 10.0F);
                  float ty = top + (1.0F - reveal) * 12.0F;
                  boolean live = interactive && reveal > 0.95F && top + 30.0F > this.gridTop && top + 30.0F < this.gridBottom;
                  this.renderTile(f, c, choice, tile, tx, ty, tw, reveal * edge, live);
                  tile.x = tx;
                  tile.y = ty;
                  tile.w = tw;
                  tile.placed = live;
               }
            }
         }

         c.popClip();
         if (this.maxScroll > 1.0F) {
            float trackH = visible - 16.0F;
            float thumbH = Math.max(28.0F, trackH * visible / (contentH + 6.0F));
            float thumbY = this.gridTop + 8.0F + (trackH - thumbH) * (offset / this.maxScroll);
            float bx = this.px + this.pw - 11.0F;
            c.roundRect(bx, this.gridTop + 8.0F, 3.0F, trackH, 1.5F, 218103807);
            c.roundRect(bx, thumbY, 3.0F, thumbH, 1.5F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.55F));
         }
      }
   }

   private void renderTile(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, SettingColors.r choice, ScreenChosen.w t, float x, float y, float w, float alpha, boolean live) {
      boolean chosen = this.setting.has(choice.id());
      float cv = t.chosen.target(chosen ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float cvc = Math.max(0.0F, Math.min(1.0F, cv));
      float cy = y + 30.0F;
      float checkX = x + w - 14.0F - 11.0F;
      float dotX = checkX - 11.0F - 16.0F;
      boolean hovered = live && f.hover(t.key, x, y, w, 60.0F, UiCanvas.e.HAND);
      boolean overDot = hovered && Math.abs(f.mouseX - dotX) <= 11.0F && Math.abs(f.mouseY - cy) <= 11.0F;
      if (overDot) {
         f.claim(t.dotKey, UiCanvas.e.HAND);
      }

      float hv = t.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float dv = t.dot.target(overDot ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      int color = this.setting.colorOf(choice.id(), choice.color());
      c.pushAlpha(alpha);
      if (cvc > 0.01F) {
         c.glow(x, y, w, 60.0F, 14.0F, 18.0F, GfxHelper_L.withAlpha(color, 0.16F * cvc));
      }

      c.roundRect(x, y, w, 60.0F, 14.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(184549375, 369098751, hv), GfxHelper_L.withAlpha(color, 0.11F + 0.04F * hv), cvc));
      c.roundRectOutline(x, y, w, 60.0F, 14.0F, 1.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(352321535, 654311423, hv), GfxHelper_L.withAlpha(color, 0.6F), cvc));
      this.ripple(c, t, f.time, x, y, w, color);
      float is = 40.0F;
      float ix = x + 10.0F;
      float iy = cy - is / 2.0F;
      c.roundRect(ix, iy, is, is, 11.0F, GfxHelper_L.lerp(251658239, GfxHelper_L.withAlpha(color, 0.16F), cvc));
      if (!GfxPurxiyItemPictures.draw(c, this.icon(choice), ix + 5.0F, iy + 5.0F, is - 10.0F)) {
         c.circle(ix + is / 2.0F, iy + is / 2.0F, 6.0F, 352321535);
      }

      float tx = ix + is + 12.0F;
      float room = dotX - 14.0F - tx;
      if (choice.literal()) {
         I18n.pause();
      }

      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, choice.name(), 12.5F, room, 0.0F),
         tx,
         cy - (float)(choice.note() == null ? 0 : 8),
         12.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      if (choice.literal()) {
         I18n.resume();
      }

      if (choice.note() != null) {
         if (choice.literal()) {
            I18n.pause();
         }

         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, choice.note(), 10.5F, room, 0.0F),
            tx,
            cy + 9.0F,
            10.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            FontMode.MIDDLE
         );
         if (choice.literal()) {
            I18n.resume();
         }
      }

      boolean custom = this.setting.customColor(choice.id()) != -1;
      if (dv > 0.01F) {
         c.circle(dotX, cy, 10.0F, GfxHelper_L.withAlpha(-1, 0.08F * dv));
      }

      c.glowCircle(dotX, cy, 4.5F, 8.0F, GfxHelper_L.withAlpha(color, 0.35F + 0.25F * cvc));
      c.circle(dotX, cy, 4.5F + 0.8F * dv, 0xFF000000 | color);
      if (custom) {
         c.ring(dotX, cy, 7.5F, 1.0F, GfxHelper_L.withAlpha(color, 0.7F));
      }

      c.circle(checkX, cy, 11.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(150994943, 318767103, hv), 16777215, cvc));
      c.ring(checkX, cy, 10.5F, 1.0F, GfxHelper_L.withAlpha(-1, (0.22F + 0.1F * hv) * (1.0F - cvc)));
      if (cvc > 0.01F) {
         c.push();
         c.scaleAround(0.55F + 0.45F * cv, checkX, cy);
         c.pushAlpha(cvc);
         c.glowCircle(checkX, cy, 11.0F, 10.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.35F));
         c.roundRectGradient(checkX - 11.0F, cy - 11.0F, 22.0F, 22.0F, 11.0F, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
         c.roundRectCorners(checkX - 11.0F, cy - 11.0F, 22.0F, 22.0F, 11.0F, 956301311, 352321535, 16777215, 16777215);
         c.icon("check", checkX, cy + 0.5F, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
         c.popAlpha();
         c.pop();
      }

      c.popAlpha();
   }

   private void ripple(dev.purxiy.gfx.GfxAlphaDepth c, ScreenChosen.w t, float time, float x, float y, float w, int color) {
      float age = (time - t.rippleAt) * dev.purxiy.core.asset.AssetMode.TOGGLE.speed();
      if (!(age < 0.0F) && !(age > 0.6F)) {
         float p = age / 0.6F;
         float eased = 1.0F - (1.0F - p) * (1.0F - p) * (1.0F - p);
         float radius = 16.0F + eased * w;
         c.pushClip(x, y, w, 60.0F, 14.0F);
         c.glowCircle(t.rippleX, t.rippleY, radius * 0.5F, radius, GfxHelper_L.withAlpha(color, 0.26F * (1.0F - p) * (1.0F - p)));
         c.popClip();
      }
   }

   private void empty(dev.purxiy.gfx.GfxAlphaDepth c, float cy) {
      float cx = this.px + this.pw / 2.0F;
      c.circle(cx, cy - 26.0F, 22.0F, 285212671);
      c.icon(this.chip.equals("Chosen") && this.query.isBlank() ? "list-checks" : "search-x", cx, cy - 26.0F, 20.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      String title = this.chip.equals("Chosen") && this.query.isBlank() ? "Nothing chosen yet" : "Nothing found";
      String line = this.chip.equals("Chosen") && this.query.isBlank() ? "Choose something from All" : "Try another word, or another chip";
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, cx, cy + 10.0F, 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
      c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, line, cx, cy + 31.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
   }

   private void footer(dev.purxiy.gfx.GfxAlphaDepth c) {
      float fy = this.py + this.ph - 56.0F;
      c.rect(this.px + 26.0F, fy, this.pw - 52.0F, 1.0F, 318767103);
      float cy = fy + 28.0F;
      int n = this.setting.count();
      String chosen = n + " " + I18n.plural((double)n, this.setting.singular(), this.setting.plural()) + " " + I18n.tr("chosen");
      I18n.pause();
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, chosen, this.px + 26.0F, cy, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      I18n.resume();
      float right = this.px + this.pw - 26.0F;
      float backW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "to go back", 11.0F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "to go back", right, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, FontMode.MIDDLE);
      dev.purxiy.ui.canvas.CanvasNone.keyCap(c, "Esc", right - backW - 8.0F - 32.0F, cy, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   static float stackWidth(SettingColors setting, float size, int max) {
      int n = Math.max(1, Math.min(max, setting.count()));
      return size + (float)(n - 1) * size * 0.62F;
   }

   static void stack(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable ScreenChosen picker, SettingColors setting, float x, float cy, float size, int max) {
      List<SettingColors.r> chosen = new ArrayList<>(max);
      if (setting.count() > 0) {
         for (SettingColors.r choice : setting.choices()) {
            if (setting.has(choice.id())) {
               chosen.add(choice);
               if (chosen.size() >= max) {
                  break;
               }
            }
         }
      }

      if (chosen.isEmpty()) {
         dev.purxiy.ui.canvas.CanvasNone.iconTile(c, x, cy - size / 2.0F, size, size * 0.3F, setting.icon(), 0.0F, 0.0F);
      } else {
         for (int i = chosen.size() - 1; i >= 0; i--) {
            SettingColors.r choicex = chosen.get(i);
            float cx = x + size / 2.0F + (float)i * size * 0.62F;
            int color = setting.colorOf(choicex.id(), choicex.color());
            c.circle(cx, cy, size / 2.0F + 1.5F, ThemeUniforms.tint(-15593950));
            c.circle(cx, cy, size / 2.0F, GfxHelper_L.lerp(ThemeUniforms.tint(-14870731), 0xFF000000 | color, 0.18F));
            c.ring(cx, cy, size / 2.0F - 0.5F, 1.0F, GfxHelper_L.withAlpha(color, 0.55F));
            class_1799 icon = picker != null ? picker.icon(choicex) : ScreenChosen.z.of(choicex);
            float is = size * 0.66F;
            GfxPurxiyItemPictures.draw(c, icon, cx - is / 2.0F, cy - is / 2.0F, is);
         }
      }
   }

   void mouseDown(float mx, float my, int button) {
      if (!this.closing) {
         if (this.swatches != null && !this.swatches.closing) {
            this.swatches.mouseDown(mx, my);
         } else {
            if (!this.search.contains(mx, my)) {
               this.search.blur();
            }

            if (!(mx < this.px) && !(mx > this.px + this.pw) && !(my < this.py) && !(my > this.py + this.ph)) {
               float size = 30.0F;
               float bx = this.px + this.pw - 20.0F - size;
               float by = this.py + 20.0F;
               if (mx >= bx && mx <= bx + size && my >= by && my <= by + size) {
                  this.close();
               } else if (!this.search.mouseDown(mx, my)) {
                  if (my >= this.actionY && my <= this.actionY + this.actionH) {
                     if (mx >= this.allX && mx <= this.allX + this.allW) {
                        this.chooseShown(true);
                        return;
                     }

                     if (mx >= this.clearX && mx <= this.clearX + this.clearW) {
                        this.chooseShown(false);
                        return;
                     }
                  }

                  float chipCy = this.py + 92.0F + 46.0F + 21.0F + 2.0F;
                  if (Math.abs(my - chipCy) <= 14.0F) {
                     for (ScreenChosen.i chip : this.chips) {
                        if (mx >= chip.x && mx <= chip.x + chip.w) {
                           if (!chip.name.equals(this.chip)) {
                              this.chip = chip.name;
                              this.filtered = -1;
                              this.scrollTarget = 0.0F;
                              SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
                           }

                           return;
                        }
                     }
                  }

                  if (!(my < this.gridTop) && !(my > this.gridBottom)) {
                     for (SettingColors.r choice : this.shown) {
                        ScreenChosen.w tile = this.tiles.get(choice.id());
                        if (tile != null && tile.placed && !(mx < tile.x) && !(mx > tile.x + tile.w) && !(my < tile.y) && !(my > tile.y + 60.0F)) {
                           float cy = tile.y + 30.0F;
                           float dotX = tile.x + tile.w - 14.0F - 11.0F - 11.0F - 16.0F;
                           if (Math.abs(mx - dotX) <= 11.0F && Math.abs(my - cy) <= 11.0F) {
                              this.swatches = new ScreenChosen.f(choice, dotX, cy);
                              SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
                              return;
                           }

                           boolean next = !this.setting.has(choice.id());
                           this.setting.choose(choice.id(), next);
                           tile.rippleAt = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
                           tile.rippleX = mx;
                           tile.rippleY = my;
                           SoundHelper_V.play(next ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
                           return;
                        }
                     }
                  }
               }
            } else {
               this.close();
            }
         }
      }
   }

   private void chooseShown(boolean chosen) {
      List<String> ids = new ArrayList<>(this.shown.size());

      for (SettingColors.r choice : this.shown) {
         ids.add(choice.id());
      }

      this.setting.chooseAll(ids, chosen);
      SoundHelper_V.play(chosen ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
   }

   void mouseDrag(float mx, float my) {
      this.search.mouseDrag(mx, my);
   }

   void mouseUp() {
      this.search.mouseUp();
   }

   void scroll(double amount) {
      this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 52.0));
   }

   void keyPressed(int key) {
      if (this.swatches != null && !this.swatches.closing) {
         if (key == 256) {
            this.swatches.close();
         }
      } else if (key == 256) {
         this.close();
      } else {
         if (this.search.focused()) {
            this.search.keyPressed(key);
         }
      }
   }

   void charTyped(int codepoint) {
      if (!this.closing && (this.swatches == null || this.swatches.closing)) {
         if (!this.search.focused()) {
            if (Character.isWhitespace(codepoint) || Character.isISOControl(codepoint)) {
               return;
            }

            this.search.focus();
         }

         this.search.charTyped(codepoint);
      }
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private final class f {
      private static final float SIZE = 22.0F;
      private static final float GAP_S = 8.0F;
      private static final float PAD_S = 12.0F;
      private static final float HEAD = 30.0F;
      final SettingColors.r choice;
      final float ax;
      final float ay;
      final AssetHelper_O open = new AssetHelper_O(0.0F, 320.0F, 27.0F);
      final AssetHelper_O autoHover = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O[] hover = new AssetHelper_O[ScreenChosen.SWATCHES.length];
      final Object autoKey = new Object();
      final Object[] keys = new Object[ScreenChosen.SWATCHES.length];
      boolean closing;
      float x;
      float y;
      float w;
      float h;

      f(SettingColors.r choice, float ax, float ay) {
         this.choice = choice;
         this.ax = ax;
         this.ay = ay;
         this.open.target(1.0F);

         for (int i = 0; i < ScreenChosen.SWATCHES.length; i++) {
            this.hover[i] = AssetHelper_O.smooth(0.0F);
            this.keys[i] = new Object();
         }
      }

      void close() {
         if (!this.closing) {
            this.closing = true;
            this.open.target(0.0F);
         }
      }

      boolean finished() {
         return this.closing && this.open.value() < 0.02F;
      }

      void render(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c) {
         float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
         float qc = Math.max(0.0F, Math.min(1.0F, q));
         int cols = 6;
         this.w = 24.0F + (float)cols * 22.0F + (float)(cols - 1) * 8.0F;
         this.h = 106.0F;
         this.x = Math.max(ScreenChosen.this.px + 8.0F, Math.min(this.ax - this.w + 30.0F, ScreenChosen.this.px + ScreenChosen.this.pw - 8.0F - this.w));
         boolean below = this.ay + 16.0F + this.h < ScreenChosen.this.py + ScreenChosen.this.ph - 8.0F;
         this.y = below ? this.ay + 16.0F : this.ay - 16.0F - this.h;
         c.push();
         c.scaleAround(0.82F + 0.18F * q, this.ax, this.ay);
         c.pushAlpha(qc);
         c.captureBackdrop();
         dev.purxiy.ui.canvas.CanvasNone.surface(c, this.x, this.y, this.w, this.h, 16.0F, 1.0F, 0.4F);
         c.roundRect(this.x, this.y, this.w, this.h, 16.0F, ThemeUniforms.tint(-938866668));
         boolean live = !this.closing && qc > 0.9F;
         float hy = this.y + 12.0F + 11.0F;
         int current = ScreenChosen.this.setting.customColor(this.choice.id());
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "COLOUR", this.x + 12.0F, hy, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.12F);
         String auto = "Auto";
         float aw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, auto, 10.5F) + 26.0F;
         float ah = 20.0F;
         float axx = this.x + this.w - 12.0F - aw;
         boolean overAuto = live && f.hover(this.autoKey, axx, hy - ah / 2.0F, aw, ah, UiCanvas.e.HAND);
         float av = this.autoHover.target(overAuto ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         c.roundRect(axx, hy - ah / 2.0F, aw, ah, ah / 2.0F, current == -1 ? GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.25F) : GfxHelper_L.lerp(218103807, 419430399, av));
         c.circle(axx + 10.0F, hy, 3.5F, 0xFF000000 | this.choice.color());
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, auto, axx + 17.0F, hy, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);

         for (int i = 0; i < ScreenChosen.SWATCHES.length; i++) {
            float sx = this.x + 12.0F + (float)(i % cols) * 30.0F + 11.0F;
            float sy = this.y + 12.0F + 30.0F + (float)(i / cols) * 30.0F + 11.0F;
            boolean over = live && f.hover(this.keys[i], sx - 11.0F, sy - 11.0F, 22.0F, 22.0F, UiCanvas.e.HAND);
            float sv = this.hover[i].target(over ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            int swatch = 0xFF000000 | ScreenChosen.SWATCHES[i];
            boolean picked = current != -1 && (current & 16777215) == ScreenChosen.SWATCHES[i];
            c.glowCircle(sx, sy, 9.0F, 10.0F, GfxHelper_L.withAlpha(swatch, 0.25F + 0.3F * sv));
            c.circle(sx, sy, 9.0F + 1.5F * sv, swatch);
            if (picked) {
               c.ring(sx, sy, 12.5F, 1.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
            }
         }

         c.popAlpha();
         c.pop();
      }

      void mouseDown(float mx, float my) {
         if (!(mx < this.x) && !(mx > this.x + this.w) && !(my < this.y) && !(my > this.y + this.h)) {
            float hy = this.y + 12.0F + 11.0F;
            if (Math.abs(my - hy) <= 10.0F && mx >= this.x + this.w / 2.0F) {
               ScreenChosen.this.setting.color(this.choice.id(), -1);
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
               this.close();
            } else {
               int cols = 6;

               for (int i = 0; i < ScreenChosen.SWATCHES.length; i++) {
                  float sx = this.x + 12.0F + (float)(i % cols) * 30.0F + 11.0F;
                  float sy = this.y + 12.0F + 30.0F + (float)(i / cols) * 30.0F + 11.0F;
                  if (Math.abs(mx - sx) <= 13.0F && Math.abs(my - sy) <= 13.0F) {
                     ScreenChosen.this.setting.color(this.choice.id(), ScreenChosen.SWATCHES[i]);
                     SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
                     this.close();
                     return;
                  }
               }
            }
         } else {
            this.close();
         }
      }
   }

   private static final class i {
      final String name;
      final String label;
      final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
      final Object key = new Object();
      float x;
      float w;

      i(String name, String label) {
         this.name = name;
         this.label = label;
      }
   }

   private static final class w {
      final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O chosen;
      final AssetHelper_O dot = AssetHelper_O.smooth(0.0F);
      final Object key = new Object();
      final Object dotKey = new Object();
      float rippleAt = -10.0F;
      float rippleX;
      float rippleY;
      float x;
      float y;
      float w;
      boolean placed;

      w(boolean chosen) {
         this.chosen = AssetHelper_O.snappy(chosen ? 1.0F : 0.0F);
      }
   }

   static final class z {
      private static final Map<String, class_1799> CACHE = new HashMap<>();

      private z() {
      }

      static class_1799 of(SettingColors.r choice) {
         return CACHE.computeIfAbsent(choice.id(), id -> choice.icon().get());
      }
   }
}
