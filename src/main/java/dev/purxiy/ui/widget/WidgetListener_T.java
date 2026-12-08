package dev.purxiy.ui.widget;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.color.ColorHelper_I;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import java.util.Collection;
import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class WidgetListener_T {
   public static final float HEIGHT = 32.0F;
   private static final float PAD = 12.0F;
   private static final float ICON = 22.0F;
   private static final float SIZE = 12.5F;
   private static final String DOT = "•";
   private final WidgetListener_T.z model;
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O focus = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O caretX = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O iconHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final Object iconKey = new Object();
   @Nullable
   private Runnable onSubmit;
   @Nullable
   private Supplier<? extends Collection<String>> suggestions;
   private boolean focused;
   @Nullable
   private String lead;
   private boolean dragging;
   private int caret;
   private int anchor;
   private float lastEdit = -10.0F;
   private long lastClick;
   private float time;
   private float x;
   private float y;
   private float w;

   public WidgetListener_T(StringSetting setting) {
      this(new WidgetListener_T.z() {
         @Override
         public String get() {
            return setting.get();
         }

         @Override
         public void set(String value) {
            setting.set(value);
         }

         @Override
         public int maxLength() {
            return setting.maxLength();
         }

         @Nullable
         @Override
         public String placeholder() {
            return setting.placeholder();
         }

         @Override
         public boolean masked() {
            return setting.isMasked();
         }

         @Override
         public boolean colorCodes() {
            return setting.hasColorCodes();
         }
      });
   }

   public WidgetListener_T(WidgetListener_T.z model) {
      this.model = model;
   }

   public WidgetListener_T onSubmit(Runnable action) {
      this.onSubmit = action;
      return this;
   }

   public WidgetListener_T suggestions(Supplier<? extends Collection<String>> suggestions) {
      this.suggestions = suggestions;
      return this;
   }

   public boolean focused() {
      return this.focused;
   }

   public WidgetListener_T icon(String icon) {
      this.lead = icon;
      return this;
   }

   public void selectAll() {
      this.anchor = 0;
      this.caret = this.model.get().length();
   }

   public void focus() {
      this.focused = true;
      this.caret = this.anchor = this.model.get().length();
      this.lastEdit = this.time;
   }

   public boolean contains(float mx, float my) {
      return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + 32.0F;
   }

   public void blur() {
      this.focused = false;
      this.dragging = false;
      this.anchor = this.caret;
   }

   public void render(UiCanvas f, float x, float cy, float w, boolean interactive) {
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.renderField(f, x, cy, w, interactive);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void renderField(UiCanvas f, float x, float cy, float w, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      this.time = f.time;
      this.x = x;
      this.y = cy - 16.0F;
      this.w = w;
      String value = this.model.get();
      this.caret = Math.min(this.caret, value.length());
      this.anchor = Math.min(this.anchor, value.length());
      boolean hovered = interactive && f.hover(this, x, this.y, w, 32.0F, UiCanvas.e.TEXT);
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float fv = this.focus.target(this.focused ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      if (fv > 0.01F) {
         c.glow(x, this.y, w, 32.0F, 10.0F, 16.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.2F * fv));
      }

      c.roundRect(x, this.y, w, 32.0F, 10.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(234881023, 385875967, hv), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.17F), fv));
      c.roundRectOutline(x, this.y, w, 32.0F, 10.0F, 1.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(486539263, 822083583, hv), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F), fv));
      float textX = x + 12.0F + this.leadWidth();
      float innerW = w - 12.0F - 22.0F - 4.0F - this.leadWidth();
      float caretPx = this.width(value.substring(0, this.caret));
      String ghost = this.focused && this.caret == value.length() && this.anchor == this.caret ? this.completion(value) : null;
      float scrollTarget = 0.0F;
      if (this.focused) {
         scrollTarget = this.scroll.target();
         if (caretPx - scrollTarget > innerW - 2.0F) {
            scrollTarget = caretPx - innerW + 2.0F;
         } else if (caretPx < scrollTarget) {
            scrollTarget = caretPx;
         }

         scrollTarget = Math.max(0.0F, Math.min(scrollTarget, this.width(value) - innerW + 2.0F));
      }

      float offset = this.scroll.target(scrollTarget).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      c.pushClip(x + 4.0F + this.leadWidth(), this.y + 2.0F, innerW + 12.0F - 4.0F, 28.0F);
      if (value.isEmpty()) {
         String placeholder = this.model.placeholder();
         if (placeholder != null) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.core.i18n.I18n.tr(placeholder),
               textX,
               cy,
               12.5F,
               GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.9F - 0.3F * fv),
               FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
      } else if (!this.focused && this.model.masked()) {
         int dots = Math.min(value.codePointCount(0, value.length()), 28);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "•".repeat(dots), textX, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.12F);
      } else if (!this.focused && this.model.colorCodes()) {
         this.colored(c, value, textX, cy);
      } else {
         if (this.focused && this.anchor != this.caret) {
            float a = this.width(value.substring(0, Math.min(this.anchor, this.caret)));
            float b = this.width(value.substring(0, Math.max(this.anchor, this.caret)));
            c.roundRect(textX - offset + a - 1.0F, cy - 9.0F, b - a + 2.0F, 18.0F, 4.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.38F));
         }

         float advance = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, value, textX - offset, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (ghost != null) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ghost, textX - offset + advance, cy, 12.5F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.85F), FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
      }

      if (this.focused) {
         float cx = this.caretX.target(caretPx).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float since = f.time - this.lastEdit;
         float blink = since < 0.5F ? 1.0F : 0.5F + 0.5F * (float)Math.cos((double)((since - 0.5F) * 5.5F));
         c.roundRect(textX - offset + cx - 0.75F, cy - 8.0F, 1.6F, 16.0F, 0.8F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, Math.max(0.0F, blink) * fv));
      } else {
         this.caretX.snap(caretPx);
      }

      c.popClip();
      if (this.lead != null) {
         c.icon(this.lead, x + 12.0F + 6.0F, cy, 13.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT_2, Math.max(hv, fv)));
      }

      float ix = x + w - 11.0F - 6.0F;
      boolean clear = this.focused && !value.isEmpty();
      boolean iconHovered = clear && interactive && f.hover(this.iconKey, ix - 11.0F, this.y, 22.0F, 32.0F, UiCanvas.e.HAND);
      float ih = this.iconHover.target(iconHovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      String icon = clear ? "x" : (this.model.masked() && !value.isEmpty() ? "eye-off" : "pen-line");
      int iconColor = clear ? GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, ih) : GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.55F + 0.45F * hv);
      if (clear && ih > 0.01F) {
         c.circle(ix, cy, 9.0F, GfxHelper_L.withAlpha(-1, 0.08F * ih));
      }

      if (clear || this.lead == null) {
         c.icon(icon, ix, cy, clear ? 12.0F : 12.5F, iconColor);
      }
   }

   private void colored(dev.purxiy.gfx.GfxAlphaDepth c, String value, float x, float cy) {
      ColorHelper_I nickname = ColorHelper_I.parse(value);
      if (nickname.isEmpty()) {
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, value, x, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         String visible = nickname.visible();
         float pen = x;
         int start = 0;
         int i = 0;

         while (i < nickname.length()) {
            int rgb = nickname.rgb(i);
            int j = i + 1;

            while (j < nickname.length() && nickname.rgb(j) == rgb) {
               j++;
            }

            int end = visible.offsetByCodePoints(start, j - i);
            int color = rgb < 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : 0xFF000000 | rgb;
            pen += c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, visible.substring(start, end), pen, cy, 12.5F, color, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            start = end;
            i = j;
         }
      }
   }

   @Nullable
   private String completion(String value) {
      if (this.suggestions != null && !value.isBlank()) {
         String typed = value.toLowerCase(Locale.ROOT);

         for (String option : this.suggestions.get()) {
            if (option.length() > value.length() && option.toLowerCase(Locale.ROOT).startsWith(typed)) {
               return option.substring(value.length());
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private float leadWidth() {
      return this.lead == null ? 0.0F : 20.0F;
   }

   private float width(String text) {
      return dev.purxiy.gfx.font.FontInterRegular.MEDIUM.measure(text, 12.5F, 0.0F);
   }

   private int indexAt(float mx) {
      String value = this.model.get();
      float target = mx - (this.x + 12.0F + this.leadWidth() - this.scroll.value());
      int best = 0;
      float bestDistance = Math.abs(target);
      int i = 0;

      while (i < value.length()) {
         i += Character.charCount(value.codePointAt(i));
         float distance = Math.abs(target - this.width(value.substring(0, i)));
         if (distance < bestDistance) {
            best = i;
            bestDistance = distance;
         }
      }

      return best;
   }

   public boolean mouseDown(float mx, float my) {
      if (!this.contains(mx, my)) {
         this.blur();
         return false;
      } else {
         String value = this.model.get();
         float ix = this.x + this.w - 11.0F - 6.0F;
         if (this.focused && !value.isEmpty() && mx >= ix - 11.0F) {
            this.edit("", 0, value.length());
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
            return true;
         } else {
            long now = System.currentTimeMillis();
            boolean wasFocused = this.focused;
            this.focused = true;
            if (!wasFocused) {
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            }

            if (wasFocused && now - this.lastClick < 320L) {
               this.anchor = 0;
               this.caret = value.length();
            } else {
               this.caret = this.indexAt(mx);
               if (!class_310.method_1551().method_74187() || !wasFocused) {
                  this.anchor = this.caret;
               }

               this.dragging = true;
            }

            this.lastClick = now;
            this.lastEdit = this.time;
            return true;
         }
      }
   }

   public void mouseDrag(float mx, float my) {
      if (this.dragging && this.focused) {
         this.caret = this.indexAt(mx);
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   public boolean keyPressed(int key) {
      if (!this.focused) {
         return false;
      } else {
         class_310 mc = class_310.method_1551();
         boolean control = mc.method_74188();
         boolean shift = mc.method_74187();
         String value = this.model.get();
         int from = Math.min(this.anchor, this.caret);
         int to = Math.max(this.anchor, this.caret);
         String ghost = this.caret == value.length() && from == to ? this.completion(value) : null;
         switch (key) {
            case 65:
               if (control) {
                  this.anchor = 0;
                  this.caret = value.length();
               }
               break;
            case 67:
            case 88:
               if (control && from != to) {
                  mc.field_1774.method_1455(value.substring(from, to));
                  if (key == 88) {
                     this.edit("", from, to);
                  }
               }
               break;
            case 86:
               if (control) {
                  this.edit(mc.field_1774.method_1460(), from, to);
               }
               break;
            case 256:
               this.blur();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
               break;
            case 257:
            case 258:
            case 335:
               if (ghost != null && key == 258) {
                  this.edit(ghost, value.length(), value.length());
               } else {
                  this.blur();
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
                  if (this.onSubmit != null) {
                     this.onSubmit.run();
                  }
               }
               break;
            case 259:
               if (from != to) {
                  this.edit("", from, to);
               } else if (this.caret > 0) {
                  this.edit("", control ? wordStart(value, this.caret) : value.offsetByCodePoints(this.caret, -1), this.caret);
               }
               break;
            case 261:
               if (from != to) {
                  this.edit("", from, to);
               } else if (this.caret < value.length()) {
                  this.edit("", this.caret, control ? wordEnd(value, this.caret) : value.offsetByCodePoints(this.caret, 1));
               }
               break;
            case 262:
               if (ghost != null) {
                  this.edit(ghost, value.length(), value.length());
               } else {
                  this.move(
                     from != to && !shift
                        ? to
                        : (control ? wordEnd(value, this.caret) : (this.caret < value.length() ? value.offsetByCodePoints(this.caret, 1) : value.length())),
                     shift
                  );
               }
               break;
            case 263:
               this.move(
                  from != to && !shift ? from : (control ? wordStart(value, this.caret) : (this.caret > 0 ? value.offsetByCodePoints(this.caret, -1) : 0)),
                  shift
               );
               break;
            case 264:
            case 269:
               this.move(value.length(), shift);
               break;
            case 265:
            case 268:
               this.move(0, shift);
         }

         return true;
      }
   }

   public boolean charTyped(int codepoint) {
      if (!this.focused) {
         return false;
      } else {
         if (!Character.isISOControl(codepoint)) {
            this.edit(Character.toString(codepoint), Math.min(this.anchor, this.caret), Math.max(this.anchor, this.caret));
         }

         return true;
      }
   }

   private void move(int to, boolean select) {
      this.caret = to;
      if (!select) {
         this.anchor = to;
      }

      this.lastEdit = this.time;
   }

   private void edit(String text, int from, int to) {
      String value = this.model.get();
      int room = this.model.maxLength() - (value.length() - (to - from));
      if (text.length() > room) {
         text = room <= 0 ? "" : text.substring(0, Character.isHighSurrogate(text.charAt(room - 1)) ? room - 1 : room);
      }

      if (text.isEmpty() && from == to) {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      } else {
         String next = value.substring(0, from) + text + value.substring(to);
         this.model.set(next);
         String stored = this.model.get();
         this.caret = Math.max(0, Math.min(stored.length(), from + text.length() - (next.length() - stored.length())));
         this.anchor = this.caret;
         this.lastEdit = this.time;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TYPE, text.isEmpty() ? 0.9F : 1.0F);
      }
   }

   private static int wordStart(String s, int i) {
      while (i > 0 && !Character.isLetterOrDigit(s.charAt(i - 1))) {
         i--;
      }

      while (i > 0 && Character.isLetterOrDigit(s.charAt(i - 1))) {
         i--;
      }

      return i;
   }

   private static int wordEnd(String s, int i) {
      while (i < s.length() && !Character.isLetterOrDigit(s.charAt(i))) {
         i++;
      }

      while (i < s.length() && Character.isLetterOrDigit(s.charAt(i))) {
         i++;
      }

      return i;
   }

   public interface z {
      String get();

      void set(String var1);

      int maxLength();

      @Nullable
      default String placeholder() {
         return null;
      }

      default boolean masked() {
         return false;
      }

      default boolean colorCodes() {
         return false;
      }
   }
}
