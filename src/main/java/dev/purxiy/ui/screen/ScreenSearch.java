package dev.purxiy.ui.screen;

import dev.purxiy.core.module.ModuleRegistry;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.widget.WidgetHelper_X;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.canvas.CanvasNone;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;

final class ScreenSearch {
   private static final float WIDTH = 560.0F;
   private static final float INPUT_H = 52.0F;
   private static final float ROW_H = 50.0F;
   private static final int MAX_RESULTS = 7;
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 320.0F, 34.0F);
   private final dev.purxiy.core.asset.AssetHelper_O highlight = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O caretMove = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final StringBuilder query = new StringBuilder();
   private final List<SettingGroup> results = new ArrayList<>();
   private final Map<SettingGroup, WidgetHelper_X> switches = new HashMap<>();
   private final Object[] rowKeys = new Object[7];
   private boolean active;
   private int selected;
   private float lastType = -10.0F;
   private float resultsStart;
   private float x;
   private float inputY;
   private float listY;

   ScreenSearch() {
      for (int i = 0; i < 7; i++) {
         this.rowKeys[i] = new Object();
      }
   }

   boolean active() {
      return this.active;
   }

   boolean visible() {
      return this.active || this.open.value() > 0.01F;
   }

   void show(float time) {
      if (!this.active) {
         this.active = true;
         this.open.target(1.0F);
         this.query.setLength(0);
         this.refresh(time);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   void hide() {
      if (this.active) {
         this.active = false;
         this.open.target(0.0F);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   private void refresh(float time) {
      String q = this.query.toString().trim().toLowerCase(Locale.ROOT);
      List<ScreenSearch.o> scored = new ArrayList<>();

      for (SettingGroup module : ModuleRegistry.all()) {
         int s = q.isEmpty() ? 0 : score(q, module);
         if (s >= 0) {
            scored.add(new ScreenSearch.o(module, s));
         }
      }

      scored.sort(Comparator.<ScreenSearch.o>comparingInt(sx -> -sx.score).thenComparing(sx -> sx.module.name()));
      this.results.clear();

      for (int i = 0; i < scored.size() && i < 7; i++) {
         this.results.add(scored.get(i).module);
      }

      this.selected = 0;
      this.resultsStart = time;
   }

   static int score(String q, SettingGroup module) {
      int best = Math.max(fuzzy(q, module.name().toLowerCase(Locale.ROOT)), fuzzy(q, I18n.tr(module.name()).toLowerCase(Locale.ROOT)));
      if (best >= 0) {
         best += 1000;
      }

      int category = Math.max(
         fuzzy(q, module.category().displayName.toLowerCase(Locale.ROOT)), fuzzy(q, I18n.tr(module.category().displayName).toLowerCase(Locale.ROOT))
      );
      if (category >= 0) {
         best = Math.max(best, 300 + category / 2);
      }

      int description = !module.description().toLowerCase(Locale.ROOT).contains(q) && !I18n.tr(module.description()).toLowerCase(Locale.ROOT).contains(q)
         ? -1
         : 200;
      return Math.max(best, description);
   }

   private static int fuzzy(String q, String text) {
      if (text.startsWith(q)) {
         return 900 - text.length();
      } else {
         int index = text.indexOf(q);
         if (index >= 0) {
            boolean wordStart = text.charAt(index - 1) == ' ' || text.charAt(index - 1) == '-';
            return (wordStart ? 800 : 600) - index;
         } else {
            int score = 0;
            int ti = 0;
            int streak = 0;

            for (int qi = 0; qi < q.length(); qi++) {
               char ch = q.charAt(qi);
               int found = text.indexOf(ch, ti);
               if (found < 0) {
                  return -1;
               }

               boolean start = found == 0 || text.charAt(found - 1) == ' ';
               streak = found == ti ? streak + 1 : 0;
               score += 1 + (start ? 12 : 0) + streak * 6;
               ti = found + 1;
            }

            return score;
         }
      }
   }

   void render(UiCanvas f) {
      float o = this.open.update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
      if (!(o <= 0.01F) || this.active) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float w = c.width();
         float h = c.height();
         float oc = Math.max(0.0F, Math.min(1.0F, o));
         c.rect(0.0F, 0.0F, w, h, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16514294), 0.35F * oc));
         c.captureBackdrop();
         this.x = w / 2.0F - 280.0F;
         this.inputY = 70.0F - (1.0F - oc) * 16.0F;
         c.pushAlpha(oc);
         CanvasNone.surface(c, this.x, this.inputY, 560.0F, 52.0F, 26.0F, 1.0F, 0.45F);
         c.icon("search", this.x + 28.0F, this.inputY + 26.0F, 18.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         float textX = this.x + 52.0F;
         float cy = this.inputY + 26.0F;
         String q = this.query.toString();
         float tw = dev.purxiy.gfx.font.FontInterRegular.MEDIUM.measure(q, 16.0F, 0.0F);
         if (q.isEmpty()) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Search modules…", textX, cy, 16.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         } else {
            I18n.pause();
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, q, textX, cy, 16.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            I18n.resume();
         }

         float caretX = this.caretMove.target(tw).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float blink = f.time - this.lastType < 0.5F ? 1.0F : 0.5F + 0.5F * (float)Math.cos((double)((f.time - this.lastType - 0.5F) * 5.5F));
         c.roundRect(textX + caretX + 1.5F, cy - 10.0F, 2.0F, 20.0F, 1.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, Math.max(0.0F, blink)));
         CanvasNone.keyCap(c, "Esc", this.x + 560.0F - 22.0F - 30.0F, cy, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         this.listY = this.inputY + 52.0F + 12.0F;
         if (this.results.isEmpty()) {
            float ph = 64.0F;
            CanvasNone.surface(c, this.x, this.listY, 560.0F, ph, 20.0F, 1.0F, 0.0F);
            String none = I18n.tr("No modules match “%s”").replace("%s", q);
            I18n.pause();
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               none,
               this.x + 280.0F,
               this.listY + ph / 2.0F,
               13.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            I18n.resume();
         } else {
            float ph = (float)this.results.size() * 50.0F + 12.0F;
            CanvasNone.surface(c, this.x, this.listY, 560.0F, ph, 20.0F, 1.0F, 0.0F);
            float hy = this.highlight.target((float)this.selected * 50.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            c.roundRect(this.x + 6.0F, this.listY + 6.0F + hy, 548.0F, 50.0F, 14.0F, 352321535);
            c.roundRectOutline(this.x + 6.0F, this.listY + 6.0F + hy, 548.0F, 50.0F, 14.0F, 1.0F, 352321535);

            for (int i = 0; i < this.results.size(); i++) {
               this.row(f, c, i, this.listY + 6.0F + (float)i * 50.0F);
            }
         }

         c.popAlpha();
      }
   }

   private void row(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, int i, float y) {
      SettingGroup module = this.results.get(i);
      float appear = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED
         .apply(Math.max(0.0F, Math.min(1.0F, ((f.time - this.resultsStart) * dev.purxiy.core.asset.AssetMode.CASCADE.speed() - (float)i * 0.02F) / 0.3F)));
      if (f.hover(this.rowKeys[i], this.x + 6.0F, y, 548.0F, 50.0F, UiCanvas.e.HAND) && this.selected != i) {
         this.selected = i;
      }

      c.pushAlpha(appear);
      float lift = (1.0F - appear) * 6.0F;
      boolean sel = i == this.selected;
      CanvasNone.iconTile(c, this.x + 18.0F, y + 9.0F + lift, 32.0F, 10.0F, module.icon(), module.switchedOn() ? 1.0F : 0.0F, sel ? 1.0F : 0.0F);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, module.name(), this.x + 62.0F, y + 18.0F + lift, 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         I18n.tr(module.category().displayName) + "  ·  " + I18n.tr(module.description()),
         this.x + 62.0F,
         y + 35.0F + lift,
         11.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float right = this.x + 560.0F - 22.0F;
      if (module.toggleable()) {
         WidgetHelper_X sw = this.switches.computeIfAbsent(module, m -> new WidgetHelper_X(m.switchedOn()));
         sw.render(f, right - 38.0F, y + 25.0F - 11.0F + lift, 38.0F, 22.0F, module.switchedOn(), sel, false);
      } else {
         c.icon("chevron-right", right - 8.0F, y + 25.0F + lift, 16.0F, sel ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3);
      }

      c.popAlpha();
   }

   ScreenSearch.g charTyped(int codepoint, float time) {
      if (this.active && !Character.isISOControl(codepoint)) {
         if (this.query.length() < 40) {
            this.query.appendCodePoint(codepoint);
            this.lastType = time;
            this.refresh(time);
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TYPE);
         }

         return ScreenSearch.g.NONE;
      } else {
         return ScreenSearch.g.NONE;
      }
   }

   ScreenSearch.g keyPressed(int key, boolean shift, boolean control, float time) {
      if (!this.active) {
         return ScreenSearch.g.NONE;
      } else {
         switch (key) {
            case 256:
               this.hide();
               return new ScreenSearch.g(null, true);
            case 257:
            case 335:
               return this.activate(shift);
            case 258:
            case 264:
               this.move(shift && key == 258 ? -1 : 1);
               break;
            case 259:
               if (this.query.isEmpty()) {
                  this.hide();
                  return new ScreenSearch.g(null, true);
               }

               if (control) {
                  this.query.setLength(0);
               } else {
                  this.query.setLength(this.query.offsetByCodePoints(this.query.length(), -1));
               }

               this.lastType = time;
               this.refresh(time);
               SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TYPE, 0.9F);
               break;
            case 262:
               if (!this.results.isEmpty()) {
                  SettingGroup module = this.results.get(this.selected);
                  this.hide();
                  return new ScreenSearch.g(module, true);
               }
               break;
            case 265:
               this.move(-1);
         }

         return ScreenSearch.g.NONE;
      }
   }

   private void move(int delta) {
      if (!this.results.isEmpty()) {
         int next = Math.max(0, Math.min(this.results.size() - 1, this.selected + delta));
         if (next != this.selected) {
            this.selected = next;
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.HOVER);
         }
      }
   }

   private ScreenSearch.g activate(boolean openSettings) {
      if (this.results.isEmpty()) {
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
         return ScreenSearch.g.NONE;
      } else {
         SettingGroup module = this.results.get(this.selected);
         if (!openSettings && module.toggleable()) {
            module.toggle();
            SoundHelper_V.play(module.switchedOn() ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return ScreenSearch.g.NONE;
         } else {
            this.hide();
            return new ScreenSearch.g(module, true);
         }
      }
   }

   ScreenSearch.g mouseDown(float mx, float my, int button) {
      if (!this.active) {
         return ScreenSearch.g.NONE;
      } else if (mx >= this.x && mx <= this.x + 560.0F && my >= this.listY && my <= this.listY + (float)this.results.size() * 50.0F + 12.0F) {
         int i = (int)((my - this.listY - 6.0F) / 50.0F);
         if (i >= 0 && i < this.results.size()) {
            this.selected = i;
            return this.activate(button == 1);
         } else {
            return ScreenSearch.g.NONE;
         }
      } else if (mx >= this.x && mx <= this.x + 560.0F && my >= this.inputY && my <= this.inputY + 52.0F) {
         return ScreenSearch.g.NONE;
      } else {
         this.hide();
         return new ScreenSearch.g(null, true);
      }
   }

   static record g(@Nullable SettingGroup openSettings, boolean close) {
      static final ScreenSearch.g NONE = new ScreenSearch.g(null, false);
   }

   private static record o(SettingGroup module, int score) {
   }
}
