package dev.purxiy.ui.screen;

import dev.purxiy.core.setting.StringListSetting;
import dev.purxiy.core.setting.SettingFrom;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.canvas.CanvasNone;
import dev.purxiy.loader.fabric.FabricHelper_X;
import dev.purxiy.gfx.GfxHelper_L;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;

final class ScreenCustomNames {
   private static final float MAX_WIDTH = 580.0F;
   private static final float HEADER = 104.0F;
   private static final float LABELS = 30.0F;
   private static final float FOOTER = 64.0F;
   private static final float PAD = 28.0F;
   private static final float LINE = 50.0F;
   private static final float EMPTY = 136.0F;
   private static final float TRASH = 30.0F;
   private static final float ARROW = 30.0F;
   @Nullable
   private final SettingFrom setting;
   @Nullable
   private final StringListSetting players;
   private final List<ScreenCustomNames.s> lines = new ArrayList<>();
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 300.0F, 30.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O closeHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O addHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final Object closeKey = new Object();
   private final Object addKey = new Object();
   private boolean closing;
   private boolean scrollToEnd;
   private float scrollTarget;
   private float maxScroll;
   private float px;
   private float py;
   private float pw;
   private float ph;
   private float listTop;
   private float listBottom;
   private float addX;
   private float addY;
   private float addW;
   private float addH;

   ScreenCustomNames(SettingFrom setting) {
      this.setting = setting;
      this.players = null;

      for (SettingFrom.c entry : setting.get()) {
         ScreenCustomNames.s line = new ScreenCustomNames.s(entry.from(), entry.to());
         line.presence.snap(1.0F);
         this.lines.add(line);
      }

      this.opened();
   }

   ScreenCustomNames(StringListSetting players) {
      this.setting = null;
      this.players = players;

      for (String name : players.names()) {
         ScreenCustomNames.s line = new ScreenCustomNames.s(name, "");
         line.presence.snap(1.0F);
         this.lines.add(line);
      }

      this.opened();
   }

   private boolean single() {
      return this.players != null;
   }

   private void opened() {
      this.open.target(1.0F);
      if (this.lines.isEmpty()) {
         this.add();
      }
   }

   private dev.purxiy.ui.widget.WidgetListener_T.z model(Supplier<String> get, Consumer<String> set, String placeholder, boolean colors) {
      return new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return get.get();
         }

         @Override
         public void set(String value) {
            set.accept(value);
            ScreenCustomNames.this.save();
         }

         @Override
         public int maxLength() {
            return ScreenCustomNames.this.single() ? 16 : 64;
         }

         @Nullable
         @Override
         public String placeholder() {
            return placeholder;
         }

         @Override
         public boolean colorCodes() {
            return colors;
         }
      };
   }

   private void save() {
      if (this.players != null) {
         List<String> names = new ArrayList<>(this.lines.size());

         for (ScreenCustomNames.s line : this.lines) {
            names.add(line.from);
         }

         this.players.set(names);
      } else if (this.setting != null) {
         List<SettingFrom.c> entries = new ArrayList<>(this.lines.size());

         for (ScreenCustomNames.s line : this.lines) {
            entries.add(new SettingFrom.c(line.from, line.to));
         }

         this.setting.set(entries);
      }
   }

   private void add() {
      for (ScreenCustomNames.s line : this.lines) {
         line.blur();
      }

      ScreenCustomNames.s line = new ScreenCustomNames.s("", "");
      this.lines.add(line);
      line.fromField.focus();
      this.scrollToEnd = true;
      this.save();
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.02F;
   }

   void close() {
      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);

         for (ScreenCustomNames.s line : this.lines) {
            line.blur();
         }

         this.lines.removeIf(ScreenCustomNames.s::blank);
         this.save();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   void render(UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float qc = Math.max(0.0F, Math.min(1.0F, q));
      float w = c.width();
      float h = c.height();
      float listH = 0.0F;

      for (ScreenCustomNames.s line : this.lines) {
         listH += 50.0F * line.presence.target(1.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      }

      if (this.lines.isEmpty()) {
         listH = 136.0F;
      }

      float top = 76.0F;
      float bottom = h - 34.0F;
      this.pw = Math.min(580.0F, w - 120.0F);
      this.ph = Math.min(bottom - top, 134.0F + listH + 64.0F + 8.0F);
      this.px = w / 2.0F - this.pw / 2.0F;
      this.py = Math.max(top, Math.min(h / 2.0F - this.ph / 2.0F, bottom - this.ph)) + (1.0F - q) * 18.0F;
      c.rect(0.0F, 0.0F, w, h, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16514294), 0.34F * qc));
      c.captureBackdrop();
      c.pushAlpha(qc);
      CanvasNone.surface(c, this.px, this.py, this.pw, this.ph, 24.0F, 1.0F, 0.3F);
      boolean interactive = !this.closing && qc > 0.9F;
      boolean single = this.single();
      String title = this.players != null ? this.players.name() : "Custom names";
      String subtitle = this.players != null ? this.players.description() : "Show chosen players under a name you pick";
      CanvasNone.iconTile(c, this.px + 28.0F, this.py + 28.0F, 48.0F, 14.0F, single ? "users-round" : "user-round-pen", 1.0F, 0.0F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, this.px + 28.0F + 64.0F, this.py + 30.0F, 21.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      if (subtitle != null) {
         c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, subtitle, this.px + 28.0F + 64.0F, this.py + 59.0F, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      }

      this.closeButton(f, c, interactive);
      float inner = this.pw - 56.0F;
      float fieldW = single ? inner - 30.0F - 8.0F : (inner - 30.0F - 8.0F - 30.0F) / 2.0F;
      float fromX = this.px + 28.0F;
      float toX = fromX + fieldW + 30.0F;
      float labelY = this.py + 104.0F + 15.0F - 2.0F;
      c.rect(this.px + 28.0F, this.py + 104.0F - 0.5F, inner, 1.0F, 318767103);
      label(c, "Player", fromX + 2.0F, labelY);
      if (!single) {
         label(c, "Shown as", toX + 2.0F, labelY);
      }

      this.listTop = this.py + 104.0F + 30.0F;
      this.listBottom = this.py + this.ph - 64.0F;
      float visibleH = this.listBottom - this.listTop;
      this.maxScroll = Math.max(0.0F, (this.lines.isEmpty() ? 136.0F : (float)this.lines.size() * 50.0F) - visibleH);
      if (this.scrollToEnd) {
         this.scrollTarget = this.maxScroll;
         this.scrollToEnd = false;
      }

      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      c.pushClip(this.px, this.listTop, this.pw, visibleH);
      if (this.lines.isEmpty()) {
         this.empty(c, this.listTop + visibleH / 2.0F);
      }

      float y = this.listTop - offset;

      for (ScreenCustomNames.s line : this.lines) {
         float lh = 50.0F * line.presence.value();
         line.y = y;
         if (y + lh > this.listTop - 4.0F && y < this.listBottom + 4.0F) {
            float appear = line.presence.value();
            c.pushAlpha(appear);
            float cy = y + 25.0F + (1.0F - appear) * 6.0F;
            boolean live = interactive && cy > this.listTop && cy < this.listBottom;
            line.fromField.render(f, fromX, cy, fieldW, live);
            if (line.toField != null) {
               c.icon(
                  "arrow-right",
                  fromX + fieldW + 15.0F,
                  cy,
                  14.0F,
                  GfxHelper_L.withAlpha(!line.from.isBlank() && !line.to.isBlank() ? dev.purxiy.ui.theme.ThemePalette.PURPLE : dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.9F)
               );
               line.toField.render(f, toX, cy, fieldW, live);
            }

            this.trash(f, c, line, this.px + this.pw - 28.0F - 15.0F, cy, live);
            c.popAlpha();
         }

         y += lh;
      }

      c.popClip();
      this.footer(f, c, interactive);
      c.popAlpha();
   }

   private static void label(dev.purxiy.gfx.GfxAlphaDepth c, String text, float x, float cy) {
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text.toUpperCase(Locale.ROOT), x, cy, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.14F
      );
   }

   private void empty(dev.purxiy.gfx.GfxAlphaDepth c, float cy) {
      float cx = this.px + this.pw / 2.0F;
      c.circle(cx, cy - 30.0F, 22.0F, 285212671);
      c.icon("users-round", cx, cy - 30.0F, 20.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      boolean single = this.single();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         single ? "No players yet" : "No custom names yet",
         cx,
         cy + 8.0F,
         14.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         single ? "Add as many players as you like." : "Add a player and the name you want to see instead.",
         cx,
         cy + 30.0F,
         12.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void trash(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ScreenCustomNames.s line, float cx, float cy, boolean live) {
      boolean hovered = live && f.hover(line.trashKey, cx - 15.0F, cy - 15.0F, 30.0F, 30.0F, UiCanvas.e.HAND);
      float hv = line.trashHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (hv > 0.01F) {
         c.circle(cx, cy, 15.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.14F * hv));
      }

      c.icon("trash-2", cx, cy, 14.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.PINK, hv));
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

   private void footer(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, boolean interactive) {
      float fy = this.py + this.ph - 64.0F;
      c.rect(this.px + 28.0F, fy, this.pw - 56.0F, 1.0F, 318767103);
      float cy = fy + 32.0F;
      String add = "Add player";
      this.addH = 34.0F;
      this.addW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, add, 12.5F) + 48.0F;
      this.addX = this.px + 28.0F;
      this.addY = cy - this.addH / 2.0F;
      boolean hovered = interactive && f.hover(this.addKey, this.addX, this.addY, this.addW, this.addH, UiCanvas.e.HAND);
      float hv = this.addHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      c.glow(this.addX, this.addY, this.addW, this.addH, this.addH / 2.0F, 18.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.18F + 0.22F * hv));
      c.roundRectGradient(this.addX, this.addY, this.addW, this.addH, this.addH / 2.0F, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
      c.roundRectCorners(this.addX, this.addY, this.addW, this.addH, this.addH / 2.0F, 872415231, 352321535, 16777215, 16777215);
      c.icon("plus", this.addX + 20.0F, cy, 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, add, this.addX + 34.0F, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float right = this.px + this.pw - 28.0F;
      float backW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "to go back", 11.0F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "to go back", right, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      CanvasNone.keyCap(c, "Esc", right - backW - 8.0F - 32.0F, cy, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   void mouseDown(float mx, float my, int button) {
      if (!this.closing) {
         for (ScreenCustomNames.s line : this.lines) {
            if (!line.fromField.contains(mx, my)) {
               line.fromField.blur();
            }

            if (line.toField != null && !line.toField.contains(mx, my)) {
               line.toField.blur();
            }
         }

         if (!(mx < this.px) && !(mx > this.px + this.pw) && !(my < this.py) && !(my > this.py + this.ph)) {
            float size = 30.0F;
            float bx = this.px + this.pw - 20.0F - size;
            float by = this.py + 20.0F;
            if (mx >= bx && mx <= bx + size && my >= by && my <= by + size) {
               this.close();
            } else if (mx >= this.addX && mx <= this.addX + this.addW && my >= this.addY && my <= this.addY + this.addH) {
               this.add();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            } else if (!(my < this.listTop) && !(my > this.listBottom)) {
               for (ScreenCustomNames.s line : this.lines) {
                  if (line.fromField.mouseDown(mx, my) || line.toField != null && line.toField.mouseDown(mx, my)) {
                     return;
                  }

                  float cx = this.px + this.pw - 28.0F - 15.0F;
                  float cy = line.y + 25.0F;
                  if (Math.abs(mx - cx) <= 15.0F && Math.abs(my - cy) <= 15.0F) {
                     this.lines.remove(line);
                     this.save();
                     dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
                     return;
                  }
               }
            }
         } else {
            this.close();
         }
      }
   }

   void mouseDrag(float mx, float my) {
      for (ScreenCustomNames.s line : this.lines) {
         line.fromField.mouseDrag(mx, my);
         if (line.toField != null) {
            line.toField.mouseDrag(mx, my);
         }
      }
   }

   void mouseUp() {
      for (ScreenCustomNames.s line : this.lines) {
         line.fromField.mouseUp();
         if (line.toField != null) {
            line.toField.mouseUp();
         }
      }
   }

   void scroll(double amount) {
      this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 40.0));
   }

   void keyPressed(int key) {
      for (ScreenCustomNames.s line : this.lines) {
         if (line.fromField.focused()) {
            line.fromField.keyPressed(key);
            return;
         }

         if (line.toField != null && line.toField.focused()) {
            line.toField.keyPressed(key);
            return;
         }
      }

      switch (key) {
         case 256:
            this.close();
            break;
         case 257:
         case 335:
            this.add();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
      }
   }

   void charTyped(int codepoint) {
      for (ScreenCustomNames.s line : this.lines) {
         if (line.fromField.charTyped(codepoint) || line.toField != null && line.toField.charTyped(codepoint)) {
            return;
         }
      }
   }

   private final class s {
      String from;
      String to;
      final dev.purxiy.ui.widget.WidgetListener_T fromField;
      @Nullable
      final dev.purxiy.ui.widget.WidgetListener_T toField;
      final dev.purxiy.core.asset.AssetHelper_O presence = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O trashHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final Object trashKey = new Object();
      float y;

      s(String from, String to) {
         this.from = from;
         this.to = to;
         StringListSetting players = ScreenCustomNames.this.players;
         String hint = players != null ? players.placeholder() : "Name, like Henk";
         this.fromField = new dev.purxiy.ui.widget.WidgetListener_T(ScreenCustomNames.this.model(() -> this.from, value -> this.from = value, hint, false)).suggestions(FabricHelper_X::knownNames);
         if (players != null) {
            this.toField = null;
            this.fromField.onSubmit(() -> {
               if (!this.from.isBlank() && ScreenCustomNames.this.lines.getLast() == this) {
                  ScreenCustomNames.this.add();
               }
            });
         } else {
            dev.purxiy.ui.widget.WidgetListener_T shown = new dev.purxiy.ui.widget.WidgetListener_T(ScreenCustomNames.this.model(() -> this.to, value -> this.to = value, "Shown as, like Pieter", true));
            this.toField = shown;
            this.fromField.onSubmit(shown::focus);
         }
      }

      void blur() {
         this.fromField.blur();
         if (this.toField != null) {
            this.toField.blur();
         }
      }

      boolean blank() {
         return this.from.isBlank() && this.to.isBlank();
      }
   }
}
