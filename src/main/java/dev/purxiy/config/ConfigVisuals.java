package dev.purxiy.config;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;

final class ConfigVisuals {
   static final String[] TAGS = new String[]{"All", "PvP", "Visuals", "FPS", "SMP", "Creator"};
   private static final float BANNER = 196.0F;
   private static final float AUTO = 7.5F;
   final ConfigHelper_T grid = new ConfigHelper_T();
   private final ConfigHelper_E tags = new ConfigHelper_E(TAGS, null, false);
   private final ConfigHelper_E sort = new ConfigHelper_E(new String[]{"Popular", "New"}, new String[]{"flame", "clock"}, true);
   private final ConfigHelper_N.t look = new ConfigHelper_N.t();
   private final dev.purxiy.core.asset.AssetHelper_O banner = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
   private final dev.purxiy.core.asset.AssetHelper_O bannerHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final Object bannerKey = new Object();
   private final ConfigLike.c get = new ConfigLike.c();
   private final ConfigLike.c preview = new ConfigLike.c();
   private final ConfigLike.c retry = new ConfigLike.c();
   private final ConfigLike.c library = new ConfigLike.c();
   final ConfigLike.w like = new ConfigLike.w();
   private final Object[] dotKeys = new Object[]{new Object(), new Object(), new Object(), new Object(), new Object()};
   private final float[] dotX = new float[5];
   private final List<ConfigHelper_L> entries = new ArrayList<>();
   private final dev.purxiy.core.asset.AssetHelper_O feature = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
   private int featured;
   private int previous;
   private float since;
   private float dotsY;
   private float bx;
   private float by;
   private float bw;
   private float bh;
   private boolean bannerLive;

   List<ConfigHelper_L> entries() {
      return this.entries;
   }

   private static List<ConfigHelper_L> featuredList() {
      List<ConfigHelper_L> list = new ArrayList<>();

      for (ConfigHelper_L entry : dev.purxiy.config.ConfigMyConfig.community()) {
         if (entry.featured) {
            list.add(entry);
         }
      }

      return list;
   }

   @Nullable
   ConfigHelper_L featured() {
      List<ConfigHelper_L> list = featuredList();
      return list.isEmpty() ? null : list.get(Math.floorMod(this.featured, list.size()));
   }

   void feature(int index, float time) {
      List<ConfigHelper_L> list = featuredList();
      if (!list.isEmpty()) {
         index = Math.floorMod(index, list.size());
         if (index != this.featured) {
            this.previous = this.featured;
            this.featured = index;
            this.feature.snap(0.0F).target(1.0F);
         }

         this.since = time;
      }
   }

   void enter(float time) {
      this.grid.enter(time);
      this.since = time;
      ConfigPurxiyConfigs.refresh(true);
   }

   void tag(String name) {
      for (int i = 0; i < TAGS.length; i++) {
         if (TAGS[i].equalsIgnoreCase(name)) {
            this.tags.select(i);
         }
      }
   }

   void sort(int index) {
      this.sort.select(index);
   }

   float[] getButton() {
      return new float[]{this.get.x + this.get.w / 2.0F, this.get.y + this.get.h / 2.0F};
   }

   float[] bannerSky() {
      return new float[]{this.bx + this.bw * 0.34F, this.by, this.bw * 0.66F, this.bh};
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float h, String query, float alpha, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float time = f.time;
      ConfigPurxiyConfigs.refresh(false);
      boolean searching = !query.isBlank();
      float presence = this.banner.target(!searching && !featuredList().isEmpty() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
      this.entries.clear();
      String tag = this.tags.label();

      for (ConfigHelper_L entry : dev.purxiy.config.ConfigMyConfig.community()) {
         if ((tag.equals("All") || List.of(entry.tags).contains(tag)) && dev.purxiy.config.ConfigMyConfig.matches(entry, query)) {
            this.entries.add(entry);
         }
      }

      if (this.sort.selected() == 0) {
         this.entries.sort(Comparator.comparingInt(e -> -(e.likes * 4 + e.downloads)));
      } else {
         this.entries.sort(Comparator.comparingLong(e -> -e.created));
      }

      float bannerH = 196.0F * presence;
      float filtersY = (bannerH + 18.0F) * presence;
      float lead = filtersY + 30.0F + 18.0F;
      float offset = this.grid.offset();
      this.grid.render(f, this.entries, x, y, w, h, lead, alpha, interactive);
      c.pushClip(x - 30.0F, y - 14.0F, w + 60.0F, h + 28.0F);
      this.bannerLive = presence > 0.5F;
      if (presence > 0.01F && y - offset + bannerH > y - 14.0F) {
         c.pushAlpha(presence * alpha);
         this.banner(f, c, x, y - offset, w, bannerH, time, age, interactive && presence > 0.9F);
         c.popAlpha();
      }

      float fy = y + filtersY - offset + 15.0F;
      if (fy > y - 20.0F) {
         float fade = smooth((fy - y + 20.0F) / 30.0F);
         c.pushAlpha(alpha * fade);
         this.tags.render(f, x, fy, interactive && fade > 0.9F);
         float sw = this.sort.width(c);
         this.sort.render(f, x + w - sw, fy, interactive && fade > 0.9F);
         String count = this.entries.size() + (this.entries.size() == 1 ? " config" : " configs");
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, count, x + w - sw - 14.0F, fy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         c.popAlpha();
      }

      c.popClip();
      this.retry.shown = false;
      this.library.shown = false;
      if (this.entries.isEmpty()) {
         float cy = y + lead + 70.0F - offset;
         c.pushAlpha(alpha);
         ConfigPurxiyConfigs.b state = ConfigPurxiyConfigs.state();
         if (state == ConfigPurxiyConfigs.b.LOADING || state == ConfigPurxiyConfigs.b.IDLE) {
            for (int i = 0; i < 3; i++) {
               float phase = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : (float)(0.5 + 0.5 * Math.sin((double)(time * 4.2F - (float)i * 0.9F)));
               c.circle(
                  x + w / 2.0F + (float)((i - 1) * 16), cy, 3.6F + 1.2F * phase, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.25F + 0.6F * phase)
               );
            }

            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               "Looking for shared configs",
               x + w / 2.0F,
               cy + 30.0F,
               12.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         } else if (state == ConfigPurxiyConfigs.b.OFFLINE && dev.purxiy.config.ConfigMyConfig.community().isEmpty()) {
            c.icon("cloud-off", x + w / 2.0F, cy, 26.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               "Can't reach the Purxiy server",
               x + w / 2.0F,
               cy + 32.0F,
               14.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               "Discover comes back by itself once it can be reached",
               x + w / 2.0F,
               cy + 52.0F,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            float bw = ConfigLike.c.width(c, "refresh-cw", "Try again", 30.0F);
            this.retry.render(f, x + w / 2.0F - bw / 2.0F, cy + 88.0F, 30.0F, "refresh-cw", "Try again", ConfigLike.i.QUIET, interactive);
         } else if (dev.purxiy.config.ConfigMyConfig.community().isEmpty()) {
            c.icon("telescope", x + w / 2.0F, cy, 26.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               "Nothing shared yet",
               x + w / 2.0F,
               cy + 32.0F,
               14.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               "Publish one of yours with Export: it shows up here for everyone",
               x + w / 2.0F,
               cy + 52.0F,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            float bw = ConfigLike.c.width(c, "library", "Go to your library", 30.0F);
            this.library.render(f, x + w / 2.0F - bw / 2.0F, cy + 88.0F, 30.0F, "library", "Go to your library", ConfigLike.i.QUIET, interactive);
         } else {
            c.icon("telescope", x + w / 2.0F, cy, 26.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               "Nothing here yet",
               x + w / 2.0F,
               cy + 32.0F,
               14.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               "Try another kind, or fewer words",
               x + w / 2.0F,
               cy + 52.0F,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         c.popAlpha();
      }
   }

   private void banner(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float time, float age, boolean interactive) {
      List<ConfigHelper_L> list = featuredList();
      if (!list.isEmpty()) {
         this.bx = x;
         this.by = y;
         this.bw = w;
         this.bh = h;
         boolean hovered = interactive && f.hover(this.bannerKey, x, y, w, h, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
         float hv = this.bannerHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         if (hovered) {
            this.since = this.since + f.dt;
         } else if ((time - this.since) * dev.purxiy.core.asset.AssetMode.MENU.speed() > 7.5F) {
            this.feature(this.featured + 1, time);
         }

         float mix = this.feature.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt) * 0.5F);
         ConfigHelper_L now = list.get(Math.floorMod(this.featured, list.size()));
         ConfigHelper_L before = list.get(Math.floorMod(this.previous, list.size()));
         float r = 22.0F;
         dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, h, r, 0.35F + hv * 0.2F, 0.12F + hv * 0.18F);
         c.pushClip(x, y, w, h, r);
         this.look.time = time;
         this.look.fill = true;
         this.look.fadeLeft = w * 0.2F;
         this.look.hover = Math.max(hv * 0.7F, 4.0F * mix * (1.0F - mix));
         float sx = x + w * 0.34F;
         float sw = w * 0.66F;
         this.look.pointerX = hv > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (f.mouseX - (sx + sw / 2.0F)) / (sw / 2.0F))) : 0.0F;
         this.look.pointerY = hv > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (f.mouseY - (y + h / 2.0F)) / (h / 2.0F))) : 0.0F;
         this.look.drawn = Math.min(1.0F, Math.max(0.0F, age - 0.1F) / 1.1F);
         float photoNow = ConfigJpeg.appear(now, true);
         float photoBefore = before != now && mix < 1.0F ? ConfigJpeg.appear(before, true) : 0.0F;
         if (photoNow * mix + photoBefore * (1.0F - mix) < 0.999F) {
            ConfigHelper_N.draw(c, before, now, mix, sx, y, sw, h, this.look);
         }

         float zoom = 1.02F + 0.03F * hv;
         if (photoBefore > 0.0F) {
            c.pushAlpha(1.0F - mix);
            ConfigJpeg.draw(c, before, sx, y, sw, h, 0.0F, zoom, this.look.pointerX * 0.4F, this.look.pointerY * 0.4F, true, ConfigJpeg.y.LEFT, 0.42F);
            c.popAlpha();
         }

         if (photoNow > 0.0F) {
            c.pushAlpha(before != now ? mix : 1.0F);
            ConfigJpeg.draw(c, now, sx, y, sw, h, 0.0F, zoom, this.look.pointerX * 0.4F, this.look.pointerY * 0.4F, true, ConfigJpeg.y.LEFT, 0.42F);
            c.popAlpha();
         }

         c.popClip();
         c.roundRectOutline(x, y, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.1F + 0.06F * hv));
         float swap = dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(Math.min(1.0F, mix * 1.4F));
         if (swap < 1.0F && before != now) {
            c.pushAlpha(1.0F - swap);
            c.push();
            c.translate(-18.0F * swap, 0.0F);
            this.words(f, c, before, x, y, w, h, false);
            c.pop();
            c.popAlpha();
         }

         c.pushAlpha(swap);
         c.push();
         c.translate(18.0F * (1.0F - swap), 0.0F);
         this.words(f, c, now, x, y, w, h, interactive && swap > 0.9F);
         c.pop();
         c.popAlpha();
         int n = Math.min(list.size(), this.dotX.length);
         float dw = 6.0F;
         float active = 22.0F;
         float gap = 7.0F;
         float total = active + (float)(n - 1) * (dw + gap);
         float dx = x + w - 28.0F - total;
         this.dotsY = y + h - 26.0F;
         float progress = Math.min(1.0F, (time - this.since) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 7.5F);

         for (int i = 0; i < n; i++) {
            boolean on = i == Math.floorMod(this.featured, list.size());
            float ww = on ? active : dw;
            this.dotX[i] = dx;
            boolean dot = interactive && f.hover(this.dotKeys[i], dx - 3.0F, this.dotsY - 8.0F, ww + 6.0F, 16.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            c.roundRect(dx, this.dotsY - 3.0F, ww, 6.0F, 3.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, on ? 0.22F : (dot ? 0.5F : 0.28F)));
            if (on) {
               c.roundRect(dx, this.dotsY - 3.0F, Math.max(6.0F, ww * progress), 6.0F, 3.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.85F));
            }

            dx += ww + gap;
         }
      }
   }

   private void words(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L e, float x, float y, float w, float h, boolean interactive) {
      float left = x + 30.0F;
      float textW = Math.min(w * 0.42F, 440.0F);
      ConfigLike.label(c, "FEATURED", left, y + 32.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), dev.purxiy.gfx.font.FontMode2.LEFT);
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.BOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.BOLD, e.name, 28.0F, textW, -0.01F),
         left,
         y + 62.0F,
         28.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE,
         -0.01F
      );
      dev.purxiy.core.i18n.I18n.resume();
      ConfigLike.face(c, e.author, left, y + 85.0F, 18.0F);
      dev.purxiy.core.i18n.I18n.pause();
      float aw = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, e.author, left + 26.0F, y + 94.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      aw += c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "  ·  ", left + 26.0F + aw, y + 94.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ConfigLike.reach(e), left + 26.0F + aw, y + 94.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      dev.purxiy.core.i18n.I18n.resume();
      dev.purxiy.core.i18n.I18n.pause();
      List<String> lines = dev.purxiy.gfx.font.FontHelper_K.wrap(dev.purxiy.gfx.font.FontInterRegular.REGULAR, e.description, 12.5F, textW, 0.0F);

      for (int i = 0; i < Math.min(2, lines.size()); i++) {
         String line = i == 1 && lines.size() > 2
            ? dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, lines.get(1) + " " + lines.get(2), 12.5F, textW, 0.0F)
            : lines.get(i);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR, line, left, y + 118.0F + (float)(i * 18), 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      dev.purxiy.core.i18n.I18n.resume();
      float cy = y + h - 34.0F;
      float var17;
      if (e.own) {
         var17 = left + this.get.render(f, left, cy, 34.0F, "globe", "Yours", ConfigLike.i.DONE, interactive) + 8.0F;
      } else if (e.added) {
         var17 = left + this.get.render(f, left, cy, 34.0F, "check", "Added", ConfigLike.i.DONE, interactive) + 8.0F;
      } else {
         var17 = left + this.get.render(f, left, cy, 34.0F, "download", "Get config", ConfigLike.i.PRIMARY, interactive) + 8.0F;
      }

      var17 += this.preview.render(f, var17, cy, 34.0F, "eye", "Preview", ConfigLike.i.QUIET, interactive) + 8.0F;
      this.like.render(f, var17 + 17.0F, cy, 34.0F, "heart", e.liked, dev.purxiy.ui.theme.ThemePalette.PINK, 1.0F, interactive);
   }

   ConfigVisuals.u mouseDown(float mx, float my, float time) {
      if (this.retry.hit(mx, my)) {
         this.retry.press();
         return new ConfigVisuals.u(ConfigVisuals.r.RETRY, null);
      } else if (this.library.hit(mx, my)) {
         this.library.press();
         return new ConfigVisuals.u(ConfigVisuals.r.LIBRARY, null);
      } else {
         ConfigHelper_L now = this.featured();
         if (this.bannerLive && now != null) {
            if (this.get.hit(mx, my)) {
               this.get.press();
               return new ConfigVisuals.u(ConfigVisuals.r.GET, now);
            }

            if (this.preview.hit(mx, my)) {
               this.preview.press();
               return new ConfigVisuals.u(ConfigVisuals.r.PREVIEW, now);
            }

            if (this.like.hit(mx, my)) {
               this.like.press();
               return new ConfigVisuals.u(ConfigVisuals.r.LIKE, now);
            }

            List<ConfigHelper_L> list = featuredList();

            for (int i = 0; i < Math.min(list.size(), this.dotX.length); i++) {
               if (mx >= this.dotX[i] - 4.0F && mx <= this.dotX[i] + 26.0F && Math.abs(my - this.dotsY) <= 9.0F) {
                  this.feature(i, time);
                  return ConfigVisuals.u.CONSUMED;
               }
            }

            if (mx >= this.bx && mx <= this.bx + this.bw && my >= this.by && my <= this.by + this.bh) {
               return new ConfigVisuals.u(ConfigVisuals.r.PREVIEW, now);
            }
         }

         if (this.tags.mouseDown(mx, my) < 0 && this.sort.mouseDown(mx, my) < 0) {
            return ConfigVisuals.u.NONE;
         } else {
            this.grid.scrollTo(0.0F);
            return ConfigVisuals.u.CONSUMED;
         }
      }
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   static enum r {
      NONE,
      CONSUMED,
      GET,
      PREVIEW,
      LIKE,
      CARD,
      RETRY,
      LIBRARY;
   }

   static record u(ConfigVisuals.r kind, @Nullable ConfigHelper_L entry) {
      static final ConfigVisuals.u NONE = new ConfigVisuals.u(ConfigVisuals.r.NONE, null);
      static final ConfigVisuals.u CONSUMED = new ConfigVisuals.u(ConfigVisuals.r.CONSUMED, null);
   }
}
