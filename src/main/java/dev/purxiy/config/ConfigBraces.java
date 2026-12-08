package dev.purxiy.config;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import javax.annotation.Nullable;

final class ConfigBraces extends ConfigHelper_G {
   private static final float ROW = 60.0F;
   private static final float CODE_BOX = 34.0F;
   final ConfigHelper_L entry;
   private final ConfigBraces.z actions;
   private final String code;
   private final ConfigLike.c copy = new ConfigLike.c();
   private final ConfigLike.c share = new ConfigLike.c();
   private final ConfigLike.w copyShare = new ConfigLike.w();
   private final ConfigLike.c file = new ConfigLike.c();
   private final ConfigLike.c publish = new ConfigLike.c();
   private final ConfigLike.c done = new ConfigLike.c();
   private float copiedAt = -100.0F;
   private float shareCopiedAt = -100.0F;
   private float savedAt = -100.0F;
   @Nullable
   private ConfigTags.b shared;
   private boolean asking;
   @Nullable
   private String problem;
   private float time;

   ConfigBraces(float[] origin, ConfigHelper_L entry, ConfigBraces.z actions) {
      super(origin);
      this.entry = entry;
      this.actions = actions;
      this.code = ConfigMyConfig.encode(entry);
      this.shared = ConfigTags.known(entry);
      ConfigUnknown.checkStatus(false);
   }

   @Override
   float width() {
      return 520.0F;
   }

   @Override
   String title() {
      return "Export “" + this.entry.name + "”";
   }

   @Nullable
   @Override
   String subtitle() {
      return "Anyone with Purxiy can import it. Your keybinds and typed text stay yours.";
   }

   private boolean discover() {
      return ConfigUnknown.online();
   }

   private boolean behind() {
      return ConfigMyConfig.isActive(this.entry) && ConfigMyConfig.changedSinceSaved();
   }

   @Override
   float bodyHeight(dev.purxiy.gfx.GfxAlphaDepth c, float w) {
      return 224.0F + (this.discover() ? 60.0F : 0.0F) + (float)(this.behind() ? 30 : 0);
   }

   @Override
   void body(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, boolean interactive) {
      this.time = f.time;
      float right = x + w;
      float cy = y + 30.0F - 4.0F;
      ConfigHelper_G.iconTile(c, x, cy, 36.0F, "braces", dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.6F);
      this.words(c, x + 50.0F, cy, "Config code", this.code.length() + " letters  ·  the whole config as text", dev.purxiy.ui.theme.ThemePalette.TEXT_2, w - 50.0F - 110.0F);
      boolean copied = f.time - this.copiedAt < 1.6F;
      float bw = ConfigLike.c.width(c, copied ? "check" : "copy", copied ? "Copied" : "Copy", 32.0F);
      this.copy.render(f, right - bw, cy, 32.0F, copied ? "check" : "copy", copied ? "Copied" : "Copy", copied ? ConfigLike.i.DONE : ConfigLike.i.PRIMARY, interactive);
      float boxY = y + 60.0F - 6.0F;
      c.roundRect(x + 50.0F, boxY, w - 50.0F, 34.0F, 10.0F, 1073741824);
      c.roundRectOutline(x + 50.0F, boxY, w - 50.0F, 34.0F, 10.0F, 1.0F, 318767103);
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.code, 11.0F, w - 50.0F - 24.0F, 0.02F),
         x + 62.0F,
         boxY + 17.0F,
         11.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_2, 0.8F),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE,
         0.02F
      );
      dev.purxiy.core.i18n.I18n.resume();
      y = boxY + 34.0F + 10.0F;
      c.rect(x, y, w, 1.0F, 285212671);
      cy = y + 30.0F;
      this.shareRow(f, c, x, cy, w, interactive);
      y += 60.0F;
      c.rect(x, y, w, 1.0F, 285212671);
      cy = y + 30.0F;
      boolean saved = f.time - this.savedAt < 1.6F;
      ConfigHelper_G.iconTile(c, x, cy, 36.0F, "file-down", dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.35F);
      this.words(c, x + 50.0F, cy, "Save as a file", "A .json in your configs folder, with its photo", dev.purxiy.ui.theme.ThemePalette.TEXT_2, w - 50.0F - 110.0F);
      bw = ConfigLike.c.width(c, saved ? "check" : null, saved ? "Saved" : "Save", 32.0F);
      this.file.render(f, right - bw, cy, 32.0F, saved ? "check" : null, saved ? "Saved" : "Save", saved ? ConfigLike.i.DONE : ConfigLike.i.QUIET, interactive);
      y += 60.0F;
      if (this.discover()) {
         c.rect(x, y, w, 1.0F, 285212671);
         cy = y + 30.0F;
         boolean published = ConfigMyConfig.isShared(this.entry);
         ConfigHelper_G.iconTile(c, x, cy, 36.0F, "globe", dev.purxiy.ui.theme.ThemePalette.MAGENTA, published ? 0.8F : 0.35F);
         this.words(
            c,
            x + 50.0F,
            cy,
            "Publish in Discover",
            published ? "Everyone can find it  ·  " + ConfigMyConfig.shared().size() + " of 5 published" : "Everyone can find it, with its photo",
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            w - 50.0F - 120.0F
         );
         String label = published ? "Stop" : "Publish";
         bw = ConfigLike.c.width(c, null, label, 32.0F);
         this.publish.render(f, right - bw, cy, 32.0F, null, label, ConfigLike.i.QUIET, interactive);
         y += 60.0F;
      } else {
         this.publish.shown = false;
      }

      if (this.behind()) {
         int n = ConfigMyConfig.unsavedChanges();
         c.circle(x + 4.0F, y + 16.0F, 2.6F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               "This is the config as you saved it: save first to take your " + n + (n == 1 ? " change" : " changes") + " along",
               11.5F,
               w - 14.0F,
               0.0F
            ),
            x + 14.0F,
            y + 16.0F,
            11.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   private void shareRow(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float w, boolean interactive) {
      float right = x + w;
      boolean available = ConfigUnknown.shareCodes();
      ConfigTags.b code = this.shared;
      ConfigHelper_G.iconTile(c, x, cy, 36.0F, "hash", dev.purxiy.ui.theme.ThemePalette.MAGENTA, code != null ? 0.8F : 0.35F);
      if (code != null) {
         String digits = code.code();
         float dw = 0.0F;

         for (int i = 0; i < digits.length(); i++) {
            dw += c.textWidth(dev.purxiy.gfx.font.FontInterRegular.BOLD, String.valueOf(digits.charAt(i)), 22.0F) + (float)(i < digits.length() - 1 ? 7 : 0);
         }

         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Share code", x + 50.0F, cy - 9.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            "Lasts until " + until(code.expiresAt()),
            x + 50.0F,
            cy + 10.0F,
            11.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         boolean copied = f.time - this.shareCopiedAt < 1.6F;
         float bx = right - 16.0F;
         this.copyShare.render(f, bx, cy, 32.0F, copied ? "check" : "copy", copied, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 1.0F, interactive);
         float dx = bx - 16.0F - 14.0F - dw;
         dev.purxiy.core.i18n.I18n.pause();

         for (int i = 0; i < digits.length(); i++) {
            String d = String.valueOf(digits.charAt(i));
            dx += c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, d, dx, cy, 22.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE) + 7.0F;
         }

         dev.purxiy.core.i18n.I18n.resume();
         this.share.shown = false;
      } else {
         this.copyShare.shown = false;
         int lineColor = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
         String line;
         if (this.asking) {
            line = "Getting a code from the Purxiy server…";
         } else if (this.problem != null) {
            String label = this.problem;

            line = switch (label) {
               case "offline", "slow_down" -> "Can't reach the Purxiy server: try again in a moment";
               case "too_large" -> "This config is too large for a share code";
               default -> "The server would not make a code";
            };
            lineColor = -29785;
         } else if (!available) {
            line = ConfigUnknown.unknown() ? "Asking the Purxiy server…" : "A 5-digit code: comes with the Purxiy server";
         } else {
            line = "A 5-digit code anyone can type into Import";
         }

         this.words(c, x + 50.0F, cy, "Share code", line, lineColor, w - 50.0F - 120.0F);
         String label = this.problem != null ? "Try again" : "Get code";
         float bw = ConfigLike.c.width(c, null, label, 32.0F);
         if (this.asking) {
            float p = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : this.time * 1.4F % 1.0F;
            c.arc(
               right - bw / 2.0F,
               cy,
               9.0F,
               1.6F,
               p * 360.0F,
               100.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.0F),
               dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297),
               true
            );
            this.share.shown = false;
         } else if (!available && this.problem == null) {
            ConfigHelper_G.disabled(f, this.share, right - bw, cy, 32.0F, null, label);
         } else {
            this.share.render(f, right - bw, cy, 32.0F, null, label, ConfigLike.i.QUIET, interactive);
         }
      }
   }

   private void words(dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, String title, String line, int lineColor, float w) {
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, 13.5F, w, 0.0F),
         x,
         cy - 9.0F,
         13.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, line, 11.5F, w, 0.0F),
         x,
         cy + 10.0F,
         11.5F,
         lineColor,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private static String until(long millis) {
      return dev.purxiy.stats.StatsHelper_N.date(LocalDate.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()));
   }

   @Override
   void footer(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float left, float right, float cy, boolean interactive) {
      float dw = ConfigLike.c.width(c, null, "Done", 34.0F);
      this.done.render(f, right - dw, cy, 34.0F, null, "Done", ConfigLike.i.QUIET, interactive);
   }

   void copyCode() {
      ConfigMyConfig.toClipboard(this.code);
      this.copiedAt = this.time;
      this.actions.copied(this.entry);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
   }

   void askCode() {
      if (!this.asking) {
         this.asking = true;
         this.problem = null;
         ConfigTags.create(this.entry, (code, problem) -> {
            this.asking = false;
            if (code == null) {
               this.problem = problem;
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
            } else {
               this.shared = code;
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
            }
         });
      }
   }

   @Override
   boolean press(float mx, float my) {
      if (this.copy.hit(mx, my)) {
         this.copy.press();
         this.copyCode();
         return true;
      } else if (this.share.hit(mx, my)) {
         this.share.press();
         ConfigUnknown.checkStatus(true);
         this.askCode();
         return true;
      } else if (this.copyShare.hit(mx, my) && this.shared != null) {
         this.copyShare.press();
         ConfigMyConfig.toClipboard(this.shared.code());
         this.shareCopiedAt = this.time;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
         return true;
      } else if (this.file.hit(mx, my)) {
         this.file.press();
         this.savedAt = this.time;
         this.actions.saveFile(this.entry);
         return true;
      } else if (this.publish.hit(mx, my)) {
         this.publish.press();
         this.actions.publish(this.entry, this.publish.x + this.publish.w / 2.0F, this.publish.y + this.publish.h / 2.0F);
         return true;
      } else if (this.done.hit(mx, my)) {
         this.close();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
         return true;
      } else {
         return false;
      }
   }

   @Override
   void submit() {
      this.close();
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
   }

   @Override
   boolean key(int key, boolean control) {
      if (control && key == 67) {
         this.copyCode();
         return true;
      } else {
         return false;
      }
   }

   interface z {
      void copied(ConfigHelper_L var1);

      void saveFile(ConfigHelper_L var1);

      void publish(ConfigHelper_L var1, float var2, float var3);
   }
}
