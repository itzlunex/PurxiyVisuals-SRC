package dev.purxiy.config;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

final class ConfigHUDLayout {
   private static final float PAD = 26.0F;
   private static final float CHIP = 24.0F;
   final dev.purxiy.config.ConfigHelper_L entry;
   @Nullable
   private final ConfigConfigName card;
   private final float[] origin;
   private final float originRadius;
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 240.0F, 28.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scroll = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O starHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final ConfigHelper_N.t look = new ConfigHelper_N.t();
   private final ConfigLike.c primary = new ConfigLike.c();
   private final ConfigLike.c second = new ConfigLike.c();
   private final ConfigLike.c export = new ConfigLike.c();
   private final ConfigLike.c rename = new ConfigLike.c();
   private final ConfigLike.c duplicate = new ConfigLike.c();
   private final ConfigLike.c delete = new ConfigLike.c();
   private final ConfigLike.w close = new ConfigLike.w();
   private final ConfigLike.c photo = new ConfigLike.c();
   private final ConfigLike.w unphoto = new ConfigLike.w();
   private final ConfigLike.c report = new ConfigLike.c();
   private final dev.purxiy.core.asset.AssetHelper_O reveal = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O photoHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final Object codeKey = new Object();
   private float codeX = -1.0F;
   private float codeY;
   private float codeW;
   private boolean reported;
   private final Object skyKey = new Object();
   private final List<ConfigHUDLayout.a> groups = new ArrayList<>();
   private final List<dev.purxiy.core.module.SettingGroup> on = new ArrayList<>();
   private final List<dev.purxiy.core.module.SettingGroup> off = new ArrayList<>();
   private ConfigHelper_Z.d changes = ConfigHelper_Z.d.NONE;
   private float studiedAt = Float.NaN;
   private boolean closing;
   private float scrollTarget;
   private float maxScroll;
   private float px;
   private float py;
   private float pw;
   private float ph;
   private float skyX;
   private float skyY;
   private float skyW;
   private float skyH;
   private float listTop;
   private float listBottom;
   private float listX;
   private float listW;
   private int star = -1;
   private float starX;
   private float starY;
   @Nullable
   private dev.purxiy.core.module.SettingGroup chipHover;
   @Nullable
   private dev.purxiy.ui.widget.WidgetListener_T field;
   private String draft = "";

   ConfigHUDLayout(dev.purxiy.config.ConfigHelper_L entry, @Nullable ConfigConfigName card, float[] origin, float originRadius) {
      this.entry = entry;
      this.card = card;
      this.origin = origin;
      this.originRadius = originRadius;
      this.open.target(1.0F);
      this.study();
   }

   private void study() {
      this.groups.clear();
      this.on.clear();
      this.off.clear();
      this.changes = ConfigHelper_Z.changes(this.entry.settings, ConfigHelper_Z.capture());
      Set<String> live = new HashSet<>(ConfigMyConfig.liveModules());

      for (dev.purxiy.core.module.ModuleCategory category : dev.purxiy.core.module.ModuleCategory.values()) {
         List<dev.purxiy.core.module.SettingGroup> in = new ArrayList<>();
         int total = 0;

         for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.of(category)) {
            if (module.toggleable()) {
               total++;
               boolean has = this.entry.modules.contains(module.id());
               if (has) {
                  in.add(module);
               }

               if (has && !live.contains(module.id())) {
                  this.on.add(module);
               } else if (!has && live.contains(module.id())) {
                  this.off.add(module);
               }
            }
         }

         if (!in.isEmpty()) {
            this.groups.add(new ConfigHUDLayout.a(category, in, total));
         }
      }
   }

   @Nullable
   private static String detail(ConfigHelper_Z.d changes) {
      List<String> parts = new ArrayList<>();
      if (changes.settings() > 0) {
         parts.add(dev.purxiy.core.i18n.I18n.tr(changes.settings() + (changes.settings() == 1 ? " setting" : " settings")));
      }

      if (changes.hud()) {
         parts.add(dev.purxiy.core.i18n.I18n.tr("HUD layout"));
      }

      if (changes.menuSize()) {
         parts.add(dev.purxiy.core.i18n.I18n.tr("menu size"));
      }

      if (changes.keys()) {
         parts.add(dev.purxiy.core.i18n.I18n.tr("keybinds"));
      }

      if (parts.isEmpty()) {
         return null;
      } else {
         String last = parts.removeLast();
         return parts.isEmpty() ? last : String.join(", ", parts) + " " + dev.purxiy.core.i18n.I18n.tr("and") + " " + last;
      }
   }

   void close() {
      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
         this.endRename(false);
      }
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.02F;
   }

   @Nullable
   ConfigConfigName card() {
      return this.card;
   }

   float[] rect() {
      return new float[]{this.px, this.py, this.pw, this.ph};
   }

   float[] secondButton() {
      return new float[]{this.second.x + this.second.w / 2.0F, this.second.y + this.second.h / 2.0F};
   }

   float[] primaryButton() {
      return new float[]{this.primary.x + this.primary.w / 2.0F, this.primary.y + this.primary.h / 2.0F};
   }

   float[] exportButton() {
      return new float[]{this.export.x, this.export.y, this.export.w, this.export.h};
   }

   void reported() {
      this.reported = true;
   }

   @Nullable
   dev.purxiy.ui.widget.WidgetListener_T field() {
      return this.field;
   }

   void startRename() {
      this.draft = this.entry.name;
      this.field = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return ConfigHUDLayout.this.draft;
         }

         @Override
         public void set(String value) {
            ConfigHUDLayout.this.draft = value.replace('\n', ' ');
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Config name";
         }
      });
      this.field.focus();
      this.field.selectAll();
   }

   void endRename(boolean cancel) {
      if (this.field != null) {
         if (!cancel) {
            ConfigMyConfig.rename(this.entry, this.draft);
         }

         this.field = null;
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float time = f.time;
      float q = this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      float qc = Math.max(0.0F, Math.min(1.0F, q));
      float w = c.width();
      float h = c.height();
      dev.purxiy.config.ConfigHelper_L e = this.entry;
      this.pw = Math.min(920.0F, w - 2.0F * Math.max(40.0F, Math.min(72.0F, w * 0.045F)));
      this.ph = Math.min(586.0F, h - 96.0F);
      this.px = w / 2.0F - this.pw / 2.0F;
      this.py = Math.max(64.0F, h / 2.0F - this.ph / 2.0F + 12.0F);
      c.rect(0.0F, 0.0F, w, h, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16514294), 0.42F * qc));
      c.captureBackdrop();
      float[] o = this.origin;
      float x = lerp(o[0], this.px, q);
      float y = lerp(o[1], this.py, q);
      float sw = lerp(o[2], this.pw, q);
      float sh = lerp(o[3], this.ph, q);
      float r = lerp(this.originRadius, 24.0F, qc);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, sw, sh, r, lerp(0.4F, 1.0F, qc), ConfigMyConfig.isActive(e) ? 0.4F : 0.15F);
      float leftW = this.pw * 0.43F;
      this.skyX = this.px + 26.0F;
      this.skyY = this.py + 26.0F;
      this.skyW = leftW - 26.0F;
      this.skyH = Math.min(this.skyW * 0.72F, this.ph * 0.5F);
      float kx = lerp(o[0], this.skyX, q);
      float ky = lerp(o[1], this.skyY, q);
      float kw = lerp(o[2], this.skyW, q);
      float kh = lerp(o[3], this.skyH, q);
      boolean content = q > 0.45F;
      boolean interactive = !this.closing && qc > 0.9F && !f.masked();
      boolean overSky = interactive && f.hover(this.skyKey, kx, ky, kw, kh, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
      this.look.time = time;
      this.look.unlit = 0.3F * smooth((q - 0.3F) / 0.7F);
      this.look.hover = overSky ? 0.6F : 0.25F;
      this.look.pointerX = overSky ? Math.max(-1.0F, Math.min(1.0F, (f.mouseX - (kx + kw / 2.0F)) / (kw / 2.0F))) : 0.0F;
      this.look.pointerY = overSky ? Math.max(-1.0F, Math.min(1.0F, (f.mouseY - (ky + kh / 2.0F)) / (kh / 2.0F))) : 0.0F;
      this.look.highlight = this.chipHover != null ? ConfigHelper_N.indexOf(this.chipHover.id()) : -1;
      this.star = overSky ? ConfigHelper_N.starAt(e, kx, ky, kw, kh, this.look, f.mouseX, f.mouseY, 9.0F) : -1;
      if (this.star >= 0 && this.look.highlight < 0) {
         this.look.highlight = this.star;
      }

      c.pushClip(kx, ky, kw, kh, lerp(this.originRadius, 16.0F, qc));
      float picture = ConfigJpeg.appear(e, true);
      if (picture < 1.0F) {
         ConfigHelper_N.draw(c, e, kx, ky, kw, kh, this.look);
      }

      float reveal = this.reveal.target(!overSky && this.chipHover == null ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (picture > 0.0F) {
         ConfigJpeg.draw(c, e, kx, ky, kw, kh, 0.0F, 1.02F + 0.025F * reveal, this.look.pointerX * 0.4F, this.look.pointerY * 0.4F, true, ConfigJpeg.y.NONE, 0.0F);
         if (reveal > 0.01F) {
            c.rect(kx, ky, kw, kh, dev.purxiy.gfx.GfxHelper_L.withAlpha(e.night(), 0.62F * reveal * picture));
            c.pushAlpha(reveal * picture);
            this.look.night = false;
            ConfigHelper_N.draw(c, e, kx, ky, kw, kh, this.look);
            this.look.night = true;
            c.popAlpha();
         }
      }

      if (ConfigJpeg.importing(e)) {
         ConfigLike.reading(c, kx, ky, kw, kh, time);
      }

      c.popClip();
      c.roundRectOutline(kx, ky, kw, kh, lerp(this.originRadius, 16.0F, qc), 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.1F * qc));
      if (e.mine() && content) {
         this.photoButtons(f, c, e, kx, ky, kw, kh, smooth((q - 0.62F) / 0.38F), interactive, overSky);
      } else {
         this.photo.shown = false;
         this.unphoto.shown = false;
      }

      float nameSize = lerp(14.5F, 22.0F, q);
      float fromNameY = o[1] + 128.0F + 33.0F - 10.0F;
      float nameY = lerp(this.card != null ? fromNameY : this.skyY + this.skyH + 34.0F, this.skyY + this.skyH + 34.0F, q);
      float nameX = lerp(o[0] + 16.0F, this.skyX, q);
      if (this.field == null) {
         dev.purxiy.core.i18n.I18n.pause();
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.BOLD,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.BOLD, e.name, nameSize, this.skyW, 0.0F),
            nameX,
            nameY,
            nameSize,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, this.card != null ? 1.0F : qc),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            -0.01F
         );
         dev.purxiy.core.i18n.I18n.resume();
      }

      float fade = smooth((q - 0.62F) / 0.38F);
      if (content && !(fade <= 0.01F)) {
         c.pushClip(x, y, sw, sh, r);
         c.pushAlpha(fade);
         if (this.field != null) {
            this.field.render(f, this.skyX - 4.0F, nameY, this.skyW + 8.0F, interactive);
         }

         this.left(f, c, e, nameY, time, interactive);
         c.popAlpha();
         float side = smooth((q - 0.74F) / 0.26F);
         c.push();
         c.translate((1.0F - side) * 14.0F, 0.0F);
         c.pushAlpha(side);
         this.right(f, c, e, time, interactive);
         c.popAlpha();
         c.pop();
         c.pushAlpha(fade);
         this.close.render(f, this.px + this.pw - 20.0F - 15.0F, this.py + 20.0F + 15.0F, 30.0F, "x", false, 0, 1.0F, interactive);
         c.popAlpha();
         c.popClip();
         if (this.star >= 0 && (ConfigJpeg.appear(e, true) <= 0.0F || this.reveal.value() > 0.6F)) {
            float s = this.starHover.target(1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            dev.purxiy.core.module.SettingGroup module = ConfigHelper_N.stars()[this.star].module;
            float[] at = ConfigHelper_N.position(this.star, kx, ky, kw, kh, this.look);
            this.starX = at[0];
            this.starY = at[1];
            boolean lit = e.figure().lit[this.star];
            ConfigLike.tooltip(c, this.starX, this.starY - 6.0F, dev.purxiy.core.i18n.I18n.shown(module.name()), lit ? "On in this config" : "Off in this config", s);
         } else {
            this.starHover.target(0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         }
      }
   }

   private void left(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.config.ConfigHelper_L e, float nameY, float time, boolean interactive) {
      float x = this.skyX;
      float w = this.skyW;
      float y = nameY + 26.0F;
      ConfigLike.face(c, e.author, x, y - 9.0F, 18.0F);
      String by = !e.mine() || e.source != dev.purxiy.config.ConfigHelper_L.t.SAVED && !e.author.equals(ConfigMyConfig.you()) ? e.author : dev.purxiy.core.i18n.I18n.shown("Made by you");
      dev.purxiy.core.i18n.I18n.pause();
      float aw = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, by, x + 26.0F, y, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      aw += c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "  ·  ", x + 26.0F + aw, y, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      dev.purxiy.core.i18n.I18n.resume();
      String when = e.mine() ? "edited " + ConfigLike.ago(e.edited) : "shared " + ConfigLike.ago(e.created);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, when, x + 26.0F + aw, y, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      y += 24.0F;
      if (!e.description.isBlank()) {
         dev.purxiy.core.i18n.I18n.pause();
         List<String> lines = dev.purxiy.gfx.font.FontHelper_K.wrap(dev.purxiy.gfx.font.FontInterRegular.REGULAR, e.description, 12.5F, w, 0.0F);

         for (int i = 0; i < Math.min(3, lines.size()); i++) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, lines.get(i), x, y + (float)(i * 18), 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         dev.purxiy.core.i18n.I18n.resume();
         y += (float)(Math.min(3, lines.size()) * 18 + 6);
      }

      boolean shared = ConfigMyConfig.isShared(e);
      if (!e.mine() || shared) {
         c.icon("heart", x + 6.0F, y, 12.0F, e.liked ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.TEXT_3);
         dev.purxiy.core.i18n.I18n.pause();
         float var23 = x
            + 16.0F
            + c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.core.i18n.I18n.tr(ConfigLike.count(e.likes)) + " " + dev.purxiy.core.i18n.I18n.plural((double)e.likes, "like", "likes"),
               x + 16.0F,
               y,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         c.icon("download", var23 + 20.0F, y, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
         var23 += 30.0F
            + c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.core.i18n.I18n.tr(ConfigLike.count(e.downloads)) + " " + dev.purxiy.core.i18n.I18n.plural((double)e.downloads, "download", "downloads"),
               var23 + 30.0F,
               y,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         dev.purxiy.core.i18n.I18n.resume();
         this.codeX = -1.0F;
         if (shared) {
            ConfigPurxiyConfigs.g status = ConfigPurxiyConfigs.status(e);
            float dot = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "  ·  ", var23, y, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            if (e.code != null && status == ConfigPurxiyConfigs.g.ONLINE) {
               dev.purxiy.core.i18n.I18n.pause();
               float cw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, e.code, 11.5F);
               boolean over = interactive && f.hover(this.codeKey, var23 + dot - 4.0F, y - 10.0F, cw + 26.0F, 20.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               c.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  e.code,
                  var23 + dot,
                  y,
                  11.5F,
                  over ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297) : dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               dev.purxiy.core.i18n.I18n.resume();
               c.icon("copy", var23 + dot + cw + 9.0F, y, 10.5F, over ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297) : dev.purxiy.ui.theme.ThemePalette.TEXT_3);
               this.codeX = var23 + dot - 4.0F;
               this.codeY = y;
               this.codeW = cw + 26.0F;
            } else {
               String state = switch (status) {
                  case WAITING -> "waiting for the server";
                  case REFUSED -> "not online";
                  default -> "going online…";
               };
               c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, state, var23 + dot, y, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            }
         }

         y += 22.0F;
      }

      if (e.tags.length > 0) {
         StringBuilder tags = new StringBuilder();

         for (String tag : e.tags) {
            tags.append(tags.isEmpty() ? "" : "  ·  ").append(dev.purxiy.core.i18n.I18n.tr(tag));
         }

         dev.purxiy.core.i18n.I18n.pause();
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, tags, x, y, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         dev.purxiy.core.i18n.I18n.resume();
      }

      float cy = this.py + this.ph - 26.0F - 17.0F;
      if (e.mine()) {
         boolean active = ConfigMyConfig.isActive(e);
         boolean changed = active && ConfigMyConfig.changedSinceSaved();
         float var29;
         if (changed) {
            var29 = x + this.primary.render(f, x, cy, 34.0F, "save", "Save changes", ConfigLike.i.PRIMARY, interactive) + 8.0F;
            var29 += this.second.render(f, var29, cy, 34.0F, "rotate-ccw", "Undo changes", ConfigLike.i.QUIET, interactive) + 8.0F;
         } else {
            var29 = x
               + this.primary.render(f, x, cy, 34.0F, active ? "check" : null, active ? "In use" : "Load config", active ? ConfigLike.i.DONE : ConfigLike.i.PRIMARY, interactive)
               + 8.0F;
            this.second.shown = false;
         }

         this.export.render(f, var29, cy, 34.0F, "share", "Export", ConfigLike.i.QUIET, interactive);
         float ty = cy - 40.0F;
         float tx = x - 8.0F;
         tx += this.rename.render(f, tx, ty, 26.0F, "pen-line", "Rename", ConfigLike.i.TEXT, interactive);
         tx += this.duplicate.render(f, tx, ty, 26.0F, "copy-plus", "Duplicate", ConfigLike.i.TEXT, interactive);
         this.delete.render(f, tx, ty, 26.0F, "trash-2", "Delete", ConfigLike.i.DANGER, interactive);
      } else {
         float var30;
         if (e.own) {
            var30 = x + this.primary.render(f, x, cy, 34.0F, "globe", "Yours", ConfigLike.i.DONE, interactive) + 8.0F;
         } else {
            var30 = x
               + this.primary
                  .render(f, x, cy, 34.0F, e.added ? "check" : "download", e.added ? "Added" : "Get config", e.added ? ConfigLike.i.DONE : ConfigLike.i.PRIMARY, interactive)
               + 8.0F;
         }

         this.second.render(f, var30, cy, 34.0F, "heart", e.liked ? "Liked" : "Like", e.liked ? ConfigLike.i.DONE : ConfigLike.i.QUIET, interactive);
         this.second.shown = interactive && !e.own;
         this.export.shown = false;
         if (!e.own) {
            this.report
               .render(
                  f,
                  x - 8.0F,
                  cy - 40.0F,
                  26.0F,
                  "flag",
                  this.reported ? "Reported" : "Report",
                  this.reported ? ConfigLike.i.DONE : ConfigLike.i.TEXT,
                  interactive && !this.reported
               );
         } else {
            this.report.shown = false;
         }
      }
   }

   private void photoButtons(
      dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.config.ConfigHelper_L e, float x, float y, float w, float h, float alpha, boolean interactive, boolean over
   ) {
      if (alpha <= 0.01F) {
         this.photo.shown = false;
         this.unphoto.shown = false;
      } else {
         float near = this.photoHover
            .target(!over && !(this.photo.hover.value() > 0.5F) && !(this.unphoto.hover.value() > 0.5F) ? 0.0F : 1.0F)
            .update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         boolean has = e.photo != null;
         String label = has ? "Change photo" : "Add photo";
         String icon = has ? "image" : "image-plus";
         float bh = 30.0F;
         float bw = ConfigLike.c.width(c, icon, label, bh);
         float cy = y + h - 12.0F - bh / 2.0F;
         float bx = x + w - 12.0F - bw - (has ? bh + 6.0F : 0.0F);
         c.pushAlpha(alpha * (0.78F + 0.22F * near));
         c.shadow(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 12.0F, 0.0F, 0.0F, 3.0F, 1426063360);
         c.roundRect(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1072558558));
         this.photo.render(f, bx, cy, bh, icon, label, ConfigLike.i.QUIET, interactive && !ConfigJpeg.importing(e));
         if (has) {
            this.unphoto.render(f, x + w - 12.0F - bh / 2.0F, cy, bh, "trash-2", false, 0, 1.0F, interactive);
            if (this.unphoto.hover.value() > 0.55F) {
               ConfigLike.tooltip(c, x + w - 12.0F - bh / 2.0F, cy - bh / 2.0F, dev.purxiy.core.i18n.I18n.shown("Remove photo"), null, (this.unphoto.hover.value() - 0.55F) / 0.45F);
            }
         } else {
            this.unphoto.shown = false;
         }

         c.popAlpha();
      }
   }

   private void right(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.config.ConfigHelper_L e, float time, boolean interactive) {
      float x = this.px + this.pw * 0.43F + 22.0F;
      float w = this.px + this.pw - 26.0F - x;
      float y = this.py + 26.0F + 8.0F;
      if (!(time - this.studiedAt < 1.0F)) {
         this.studiedAt = time;
         this.study();
      }

      boolean kept = ConfigMyConfig.isActive(e) && !ConfigMyConfig.changedSinceSaved();
      ConfigLike.label(
         c, kept ? "IN USE" : (ConfigMyConfig.isActive(e) ? "IN USE  ·  IF YOU UNDO YOUR CHANGES" : "IF YOU LOAD IT"), x, y, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT
      );
      y += 22.0F;
      boolean modulesChange = !this.on.isEmpty() || !this.off.isEmpty();
      String summary;
      if (kept) {
         summary = "This is the config you are using";
      } else if (!modulesChange && !this.changes.any()) {
         summary = "Exactly what you have now";
      } else if (!modulesChange) {
         summary = "The same modules, set differently";
      } else {
         summary = "Turns on " + this.on.size() + " and off " + this.off.size() + " of your modules";
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, summary, x, y, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      y += 22.0F;
      String detail = kept ? null : detail(this.changes);
      if (detail != null) {
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            (modulesChange ? "+ " : "") + detail,
            x,
            y - 4.0F,
            11.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         y += 16.0F;
      }

      if (!kept && modulesChange) {
         float cx = x;
         float rowY = y;
         int rows = 1;
         int shownCount = 0;
         List<dev.purxiy.core.module.SettingGroup> changes = new ArrayList<>(this.on);
         changes.addAll(this.off);

         for (dev.purxiy.core.module.SettingGroup module : changes) {
            boolean turnsOn = this.on.contains(module);
            String name = dev.purxiy.core.i18n.I18n.shown(module.name());
            float cw = chipWidth(c, name);
            if (cx + cw > x + w) {
               if (rows == 2) {
                  break;
               }

               rows++;
               cx = x;
               rowY += 30.0F;
            }

            this.chip(f, c, module, name, cx, rowY, cw, turnsOn ? 1 : -1, false);
            cx += cw + 6.0F;
            shownCount++;
         }

         int left = changes.size() - shownCount;
         if (left > 0) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               "+" + left + " more",
               cx + 2.0F,
               rowY + 12.0F,
               11.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         y = rowY + 24.0F + 14.0F;
      }

      c.rect(x, y, w, 1.0F, 318767103);
      y += 22.0F;
      ConfigLike.label(c, "WHAT'S INSIDE", x, y, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT);
      int total = e.moduleCount();
      int kinds = this.groups.size();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         ConfigLike.modules(total) + " in " + kinds + (kinds == 1 ? " category" : " categories"),
         x + w,
         y,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.RIGHT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      y += 18.0F;
      this.listX = x;
      this.listW = w;
      this.listTop = y;
      this.listBottom = this.py + this.ph - 26.0F;
      float height = 0.0F;

      for (ConfigHUDLayout.a group : this.groups) {
         height += this.groupHeight(c, group, w);
      }

      this.maxScroll = Math.max(0.0F, height - (this.listBottom - this.listTop));
      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      this.chipHover = null;
      c.pushClip(x - 8.0F, this.listTop, w + 16.0F, this.listBottom - this.listTop);
      float gy = this.listTop - offset;

      for (ConfigHUDLayout.a group : this.groups) {
         float gh = this.groupHeight(c, group, w);
         if (gy + gh > this.listTop - 4.0F && gy < this.listBottom + 4.0F) {
            float edge = Math.min(gy + gh - this.listTop + 10.0F, this.listBottom - gy);
            c.pushAlpha(smooth(edge / 40.0F));
            this.group(f, c, group, x, gy, w, interactive && f.mouseY >= this.listTop && f.mouseY <= this.listBottom);
            c.popAlpha();
         }

         gy += gh;
      }

      c.popClip();
      if (this.maxScroll > 1.0F) {
         float trackH = this.listBottom - this.listTop - 8.0F;
         float thumbH = Math.max(30.0F, trackH * (this.listBottom - this.listTop) / height);
         float ty = this.listTop + 4.0F + (trackH - thumbH) * (offset / this.maxScroll);
         c.roundRect(x + w + 10.0F, ty, 3.0F, thumbH, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.16F));
      }
   }

   private float groupHeight(dev.purxiy.gfx.GfxAlphaDepth c, ConfigHUDLayout.a group, float w) {
      float cx = 0.0F;
      int rows = 1;

      for (dev.purxiy.core.module.SettingGroup module : group.modules()) {
         float cw = chipWidth(c, dev.purxiy.core.i18n.I18n.shown(module.name()));
         if (cx + cw > w && cx > 0.0F) {
            rows++;
            cx = 0.0F;
         }

         cx += cw + 6.0F;
      }

      return 26.0F + (float)rows * 30.0F + 10.0F;
   }

   private void group(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ConfigHUDLayout.a group, float x, float y, float w, boolean interactive) {
      float cy = y + 11.0F;
      c.icon(group.category().icon, x + 7.0F, cy, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, group.category().displayName, x + 20.0F, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         group.modules().size() + " of " + group.total(),
         x + w,
         cy,
         11.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.RIGHT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float cx = x;
      float rowY = y + 26.0F;

      for (dev.purxiy.core.module.SettingGroup module : group.modules()) {
         String name = dev.purxiy.core.i18n.I18n.shown(module.name());
         float cw = chipWidth(c, name);
         if (cx + cw > x + w && cx > x) {
            cx = x;
            rowY += 30.0F;
         }

         this.chip(f, c, module, name, cx, rowY, cw, 0, interactive);
         cx += cw + 6.0F;
      }
   }

   private static float chipWidth(dev.purxiy.gfx.GfxAlphaDepth c, String name) {
      dev.purxiy.core.i18n.I18n.pause();
      float w = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, 11.0F) + 34.0F;
      dev.purxiy.core.i18n.I18n.resume();
      return w;
   }

   private void chip(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.core.module.SettingGroup module, String name, float x, float y, float w, int change, boolean interactive) {
      boolean hovered = interactive && f.hover(module, x, y, w, 24.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
      boolean lit = hovered || this.star >= 0 && ConfigHelper_N.stars()[this.star].module == module;
      if (hovered) {
         this.chipHover = module;
      }

      int accent = this.entry.accent();
      int fill = change > 0
         ? dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, lit ? 0.3F : 0.17F)
         : (change < 0 ? (lit ? 385875967 : 184549375) : (lit ? 520093695 : 234881023));
      int line = change > 0 ? dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, 0.5F) : (lit ? dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, 0.7F) : 385875967);
      c.roundRect(x, y, w, 24.0F, 12.0F, fill);
      c.roundRectOutline(x, y, w, 24.0F, 12.0F, 1.0F, line);
      if (lit) {
         c.glow(x, y, w, 24.0F, 12.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, 0.25F));
      }

      int text = change < 0
         ? dev.purxiy.ui.theme.ThemePalette.TEXT_3
         : (change > 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, lit ? 1.0F : 0.0F));
      c.icon(change > 0 ? "plus" : (change < 0 ? "minus" : module.icon()), x + 13.0F, y + 12.0F, 11.5F, change > 0 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297) : text);
      dev.purxiy.core.i18n.I18n.pause();
      float tw = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, x + 24.0F, y + 12.0F, 11.0F, text, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      dev.purxiy.core.i18n.I18n.resume();
      if (change < 0) {
         c.rect(x + 23.0F, y + 12.0F, tw + 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.9F));
      }
   }

   boolean contains(float mx, float my) {
      return mx >= this.px && mx <= this.px + this.pw && my >= this.py && my <= this.py + this.ph;
   }

   ConfigHUDLayout.l mouseDown(float mx, float my) {
      if (this.closing) {
         return ConfigHUDLayout.l.CONSUMED;
      } else {
         if (this.field != null) {
            if (this.field.mouseDown(mx, my)) {
               return ConfigHUDLayout.l.CONSUMED;
            }

            this.endRename(false);
         }

         if (!this.contains(mx, my) || this.close.hit(mx, my)) {
            return ConfigHUDLayout.l.CLOSE;
         } else if (this.photo.hit(mx, my)) {
            this.photo.press();
            return ConfigHUDLayout.l.PHOTO;
         } else if (this.unphoto.hit(mx, my)) {
            this.unphoto.press();
            return ConfigHUDLayout.l.UNPHOTO;
         } else if (this.codeX >= 0.0F && mx >= this.codeX && mx <= this.codeX + this.codeW && Math.abs(my - this.codeY) <= 10.0F) {
            return ConfigHUDLayout.l.COPY_CODE;
         } else if (!this.entry.mine() && this.report.hit(mx, my)) {
            this.report.press();
            return ConfigHUDLayout.l.REPORT;
         } else if (this.primary.hit(mx, my)) {
            this.primary.press();
            if (!this.entry.mine()) {
               return ConfigHUDLayout.l.GET;
            } else {
               return ConfigMyConfig.isActive(this.entry) && ConfigMyConfig.changedSinceSaved() ? ConfigHUDLayout.l.SAVE : ConfigHUDLayout.l.LOAD;
            }
         } else if (this.second.hit(mx, my)) {
            this.second.press();
            return this.entry.mine() ? ConfigHUDLayout.l.REVERT : ConfigHUDLayout.l.LIKE;
         } else if (this.export.hit(mx, my)) {
            this.export.press();
            return ConfigHUDLayout.l.EXPORT;
         } else {
            if (this.entry.mine()) {
               if (this.rename.hit(mx, my)) {
                  return ConfigHUDLayout.l.RENAME;
               }

               if (this.duplicate.hit(mx, my)) {
                  this.duplicate.press();
                  return ConfigHUDLayout.l.DUPLICATE;
               }

               if (this.delete.hit(mx, my)) {
                  return ConfigHUDLayout.l.DELETE;
               }
            }

            return ConfigHUDLayout.l.CONSUMED;
         }
      }
   }

   void mouseDrag(float mx, float my) {
      if (this.field != null) {
         this.field.mouseDrag(mx, my);
      }
   }

   void mouseUp() {
      if (this.field != null) {
         this.field.mouseUp();
      }
   }

   void scroll(double amount) {
      this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 48.0));
   }

   void scrollTo(float units) {
      this.scrollTarget = units;
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static record a(dev.purxiy.core.module.ModuleCategory category, List<dev.purxiy.core.module.SettingGroup> modules, int total) {
   }

   static enum l {
      NONE,
      CONSUMED,
      CLOSE,
      LOAD,
      SAVE,
      REVERT,
      GET,
      EXPORT,
      LIKE,
      RENAME,
      DUPLICATE,
      DELETE,
      PHOTO,
      UNPHOTO,
      COPY_CODE,
      REPORT;
   }
}
