package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import java.util.Locale;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class WelcomeEnglish extends WelcomeContinue {
   private static final String[] SETTING = new String[]{"English", "Русский"};
   private static final String[] NAMES = new String[]{"English", "Русский"};
   private static final String[] GLYPHS = new String[]{"Aa", "Яя"};
   private static final String[] SAMPLES = new String[]{"Welcome to Purxiy", "Добро пожаловать в Purxiy"};
   private static final String[] GAME_CODES = new String[]{"en_us", "ru_ru"};
   private static final float CARD_H = 172.0F;
   private static final float GAME_ROW = 62.0F;
   private final dev.purxiy.core.asset.AssetHelper_O[] hover = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};
   private final dev.purxiy.core.asset.AssetHelper_O[] chosen = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F), dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F)};
   private final float[][] cards = new float[2][4];
   private final dev.purxiy.core.asset.AssetHelper_O gameRow = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O gameHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.ui.widget.WidgetHelper_X gameSwitch = new dev.purxiy.ui.widget.WidgetHelper_X(false);
   private final Object gameKey = new Object();
   private float gameY;
   private float gameX;
   private float gameW;
   private boolean alsoGame;
   private boolean first = true;

   WelcomeEnglish(WelcomeScreen screen) {
      super(screen, "Language", "Which language do you prefer?", "The menu, the HUD and every tip will use it. You can change it later in Client → Interface.");
   }

   private static int selected() {
      return dev.purxiy.core.i18n.I18n.russian() ? 1 : 0;
   }

   @Nullable
   String gameLanguage() {
      return this.alsoGame && this.offer() ? GAME_CODES[selected()] : null;
   }

   private boolean offer() {
      String game = class_310.method_1551().field_1690.field_1883.toLowerCase(Locale.ROOT);
      return selected() == 1 ? !game.startsWith("ru") : game.startsWith("ru");
   }

   @Override
   float height(float w) {
      return 172.0F + 78.0F * this.gameRow.value();
   }

   @Override
   void render(UiCanvas f, float x, float y, float w, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      float t = f.time;
      int sel = selected();
      if (this.first) {
         this.chosen[sel].snap(1.0F);
         this.first = false;
      }

      float gap = 16.0F;
      float cw = (w - gap) / 2.0F;

      for (int i = 0; i < 2; i++) {
         float a = this.in(t, 3 + i);
         float cx = x + (float)i * (cw + gap);
         c.push();
         c.translate(0.0F, (1.0F - a) * 16.0F);
         c.pushAlpha(a);
         this.card(f, c, i, cx, y, cw, sel == i, interactive && a > 0.8F);
         c.popAlpha();
         c.pop();
      }

      boolean offer = this.offer();
      float shown = this.gameRow.target(offer ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt)) * this.in(t, 5);
      this.gameX = x;
      this.gameW = w;
      this.gameY = y + 172.0F + 16.0F;
      if (shown > 0.01F) {
         c.pushAlpha(shown);
         float gy = this.gameY + (1.0F - shown) * 8.0F;
         boolean hovered = interactive && offer && f.hover(this.gameKey, x, gy, w, 62.0F, UiCanvas.e.HAND);
         float hv = this.gameHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         c.roundRect(x, gy, w, 62.0F, 16.0F, GfxHelper_L.lerp(184549375, 318767103, hv));
         c.roundRectOutline(x, gy, w, 62.0F, 16.0F, 1.0F, GfxHelper_L.lerp(352321535, 654311423, hv));
         String label = sel == 1 ? "Play Minecraft in Russian too" : "Play Minecraft in English too";
         WelcomeHelper_T.option(c, x, gy, w, "globe", label, "Switches the game's own language when you finish", 60.0F, 0.0F);
         this.gameSwitch.render(f, x + w - 16.0F - 46.0F, gy + 31.0F - 13.0F, 46.0F, 26.0F, this.alsoGame, hovered, false);
         c.popAlpha();
      }
   }

   private void card(UiCanvas f, GfxAlphaDepth c, int i, float x, float y, float w, boolean selected, boolean interactive) {
      float[] r = this.cards[i];
      r[0] = x;
      r[1] = y;
      r[2] = w;
      r[3] = 172.0F;
      boolean hovered = interactive && f.hover(this.hover[i], x, y, w, 172.0F, UiCanvas.e.HAND);
      float hv = this.hover[i].target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float sel = this.chosen[i].target(selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float lift = -3.0F * hv;
      float cy = y + lift;
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, cy, w, 172.0F, 20.0F, 0.2F + 0.3F * hv, sel);
      if (sel > 0.01F) {
         c.roundRectOutlineGradient(x, cy, w, 172.0F, 20.0F, 1.5F, 0.0F, GfxHelper_L.withAlpha(ThemePalette.PURPLE, sel), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.8F * sel));
         c.glowCircle(x + w * 0.3F, cy + 60.2F, 30.0F, 90.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.12F * sel));
      }

      dev.purxiy.core.i18n.I18n.pause();
      float tile = 50.0F;
      float tx = x + 22.0F;
      float ty = cy + 22.0F;
      c.roundRect(tx, ty, tile, tile, 15.0F, GfxHelper_L.lerp(285212671, 419430399, hv));
      if (sel > 0.01F) {
         c.pushAlpha(sel);
         c.glow(tx, ty, tile, tile, 15.0F, 16.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.3F));
         c.roundRectGradient(tx, ty, tile, tile, 15.0F, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         c.roundRectCorners(tx, ty, tile, tile, 15.0F, 872415231, 352321535, 16777215, 16777215);
         c.popAlpha();
      }

      c.roundRectOutline(tx, ty, tile, tile, 15.0F, 1.0F, GfxHelper_L.lerp(352321535, 788529151, Math.max(hv, sel)));
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         GLYPHS[i],
         tx + tile / 2.0F,
         ty + tile / 2.0F + 0.5F,
         19.0F,
         GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, Math.max(hv, sel)),
         dev.purxiy.gfx.font.FontMode2.CENTER,
         FontMode.MIDDLE
      );
      float mx = x + w - 34.0F;
      float my = cy + 36.0F;
      c.ring(mx, my, 11.0F, 1.5F, GfxHelper_L.lerp(788529151, 16777215, sel));
      if (sel > 0.01F) {
         float pop = 0.6F + 0.4F * sel;
         c.glowCircle(mx, my, 11.0F * pop, 18.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F * sel));
         c.pushAlpha(sel);
         c.roundRectGradient(mx - 11.0F * pop, my - 11.0F * pop, 22.0F * pop, 22.0F * pop, 11.0F * pop, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         c.icon("check", mx, my + 0.5F, 12.0F * pop, ThemePalette.TEXT);
         c.popAlpha();
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, NAMES[i], x + 22.0F, cy + 172.0F - 56.0F, 21.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, -0.01F);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         SAMPLES[i],
         x + 22.0F,
         cy + 172.0F - 30.0F,
         12.5F,
         GfxHelper_L.lerp(ThemePalette.TEXT_3, ThemePalette.TEXT_2, Math.max(hv, sel)),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      dev.purxiy.core.i18n.I18n.resume();
   }

   private void choose(int i) {
      if (selected() != i) {
         dev.purxiy.core.module.ModuleRegistry.INTERFACE.language.set(SETTING[i]);
         this.screen.languageChanged();
      }

      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      for (int i = 0; i < 2; i++) {
         float[] r = this.cards[i];
         if (mx >= r[0] && mx <= r[0] + r[2] && my >= r[1] && my <= r[1] + r[3]) {
            this.choose(i);
            return true;
         }
      }

      if (this.offer() && mx >= this.gameX && mx <= this.gameX + this.gameW && my >= this.gameY && my <= this.gameY + 62.0F) {
         this.alsoGame = !this.alsoGame;
         dev.purxiy.core.sound.SoundHelper_V.play(this.alsoGame ? dev.purxiy.core.sound.SoundMode.TOGGLE_ON : dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         return true;
      } else {
         return false;
      }
   }

   @Override
   boolean keyPressed(int key) {
      switch (key) {
         case 258:
            this.choose(1 - selected());
            break;
         case 259:
         case 260:
         case 261:
         default:
            return false;
         case 262:
         case 264:
            this.choose(1);
            break;
         case 263:
         case 265:
            this.choose(0);
      }

      return true;
   }

   void dev(int i, boolean game) {
      this.choose(i);
      this.alsoGame = game;
   }
}
