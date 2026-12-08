package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_746;
import javax.annotation.Nullable;

public final class StatsOverview {
   private static final float TOP = 150.0F;
   static final float GAP = 16.0F;
   private static final int OVERVIEW = 0;
   private static final int FRIENDS = 1;
   private static int lastView = 0;
   private final StatsPURXIYID hero = new StatsPURXIYID();
   private final StatsTrendingUp tiles = new StatsTrendingUp();
   private final StatsActivity activity = new StatsActivity();
   private final StatsOnFoot journey = new StatsOnFoot();
   private final StatsPlaystyle playstyle = new StatsPlaystyle();
   private final StatsYourSky sky = new StatsYourSky();
   private final StatsRecords records = new StatsRecords();
   private final StatsMinecraftName friends = new StatsMinecraftName();
   private final StatsHelper_T.h views = new StatsHelper_T.h(new String[]{"Overview", "Friends"}, new String[]{"chart-spline", "users-round"});
   private final AssetHelper_O view = AssetHelper_O.smooth(0.0F);
   private float friendsAt = -100.0F;
   private final AssetHelper_O scroll = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O settingsHover = AssetHelper_O.smooth(0.0F);
   private final Object settingsKey = new Object();
   private final AssetHelper_O cardHover = AssetHelper_O.smooth(0.0F);
   private final Object cardKey = new Object();
   private boolean capture;
   private float savedAt = -100.0F;
   private float flashAt = -100.0F;
   private boolean saveFailed;
   private float scrollTarget;
   private float maxScroll;
   private float enterTime = -100.0F;
   private float exitTime = -100.0F;
   private boolean shown;
   private int direction;
   @Nullable
   private StatsHelper_Z snapshot;
   private float snapshotAt = -100.0F;
   private float columnX;
   private float columnY;
   private float columnW;
   private float columnH;
   private float settingsX;
   private float settingsY;
   private float settingsW;
   private float cardX;
   private float cardY;
   private float cardW;
   private float cardH;
   private float heroX;
   private float heroY;
   private float heroW;
   private float heroH;

   public void show(float time, int direction, float delay) {
      if (!this.shown) {
         this.shown = true;
         this.direction = direction;
         this.enterTime = time + delay;
         this.scroll.snap(0.0F);
         this.scrollTarget = 0.0F;
         this.snapshot = null;
         this.hero.enter(this.enterTime);
         this.activity.enter(this.enterTime);
         this.playstyle.enter();
         this.views.select(lastView);
         this.view.snap((float)lastView);
         if (lastView == 1) {
            this.friendsAt = this.enterTime;
            this.friends.enter(this.enterTime);
         }
      }
   }

   public void hide(float time, int direction) {
      if (this.shown) {
         this.shown = false;
         this.direction = direction;
         this.exitTime = time;
         this.friends.leave();
      }
   }

   public boolean shown() {
      return this.shown;
   }

   public static String orbitLine() {
      StatsPlay lifetime = StatsFighter.lifetime(StatsLive.data());
      return "Level " + StatsFighter.level(lifetime.play) + "  ·  " + StatsHelper_N.duration(lifetime.play) + " played";
   }

   public float[] settingsOrigin() {
      return new float[]{this.heroX, this.heroY, this.heroW};
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas f, float view, float open, boolean leaving) {
      float time = f.time;
      float exit = this.shown ? 0.0F : (time - this.exitTime) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.18F;
      if ((this.shown || !(exit >= 1.0F)) && !(view <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float presence = leaving ? smooth((view - 0.45F) / 0.4F) : smooth(view * 1.6F - 0.3F);
         float alpha = presence * open * (this.shown ? 1.0F : 1.0F - dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(StatsHelper_P.clamp01(exit)));
         if (!(alpha <= 0.005F)) {
            float age = (time - this.enterTime) * dev.purxiy.core.asset.AssetMode.CASCADE.speed();
            if (time - this.snapshotAt > 0.25F || this.snapshot == null) {
               this.snapshot = StatsHelper_Z.take();
               this.snapshotAt = time;
            }

            StatsHelper_Z s = this.snapshot;
            boolean interactive = this.shown && !f.masked() && view > 0.95F && open > 0.95F;
            float w = c.width();
            float h = c.height();
            float margin = Math.max(32.0F, Math.min(72.0F, w * 0.045F));
            float areaW = w - margin * 2.0F;
            float areaH = h - 150.0F - 46.0F;
            float shift = this.shown
               ? (float)(this.direction * 30) * (1.0F - dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01(age / 0.5F)))
               : (float)(-this.direction * 26) * exit;
            c.pushAlpha(alpha);
            c.push();
            c.translate(shift, 0.0F);
            this.header(f, c, s, margin, w, smooth((view - 0.5F) / 0.5F), time, interactive);
            this.heroW = Math.max(270.0F, Math.min(350.0F, areaW * 0.28F));
            this.heroX = margin;
            this.heroY = 150.0F;
            this.heroH = areaH;
            float heroIn = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01(age / 0.55F));
            c.push();
            c.translate(0.0F, (1.0F - heroIn) * 18.0F);
            c.pushAlpha(heroIn);
            this.hero.render(f, s, this.heroX, this.heroY, this.heroW, this.heroH, heroIn, time, interactive && !this.capture);
            if (this.capture && heroIn > 0.999F && shift == 0.0F && alpha > 0.999F) {
               StatsScreenshots.capture(this.heroX, this.heroY, this.heroW, this.heroH, 18.0F, c.pixelScale());
               this.capture = false;
               this.flashAt = time;
            }

            float flash = time > this.flashAt ? 1.0F - StatsHelper_P.clamp01((time - this.flashAt) / 0.5F) : 0.0F;
            if (flash > 0.0F) {
               c.roundRect(this.heroX, this.heroY, this.heroW, this.heroH, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.35F * flash * flash));
            }

            c.popAlpha();
            c.pop();
            this.columnX = margin + this.heroW + 16.0F + 2.0F;
            this.columnW = w - margin - this.columnX;
            this.columnY = 150.0F;
            this.columnH = areaH;
            float v = this.view.target((float)this.views.selected()).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
            if (v < 0.999F) {
               c.pushAlpha(1.0F - v);
               c.push();
               c.translate(-v * 40.0F, 0.0F);
               this.column(f, c, s, time, age, interactive && v < 0.05F);
               c.pop();
               c.popAlpha();
            }

            if (v > 0.001F) {
               c.pushAlpha(v);
               c.push();
               c.translate((1.0F - v) * 40.0F, 0.0F);
               float friendsAge = Math.min(age, (time - this.friendsAt) * dev.purxiy.core.asset.AssetMode.CASCADE.speed());
               this.friends.render(f, this.columnX, this.columnY, this.columnW, this.columnH, friendsAge, interactive && v > 0.95F);
               c.pop();
               c.popAlpha();
            }

            c.pop();
            if (this.maxScroll > 1.0F && v < 0.5F) {
               float offset = this.scroll.value();
               float trackH = areaH - 20.0F;
               float contentH = areaH + this.maxScroll;
               float thumbH = Math.max(36.0F, trackH * areaH / contentH);
               float ty = 160.0F + (trackH - thumbH) * (offset / this.maxScroll);
               float tx = this.columnX + this.columnW + Math.min(20.0F, margin * 0.4F);
               c.roundRect(tx - 1.5F, ty, 3.0F, thumbH, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.18F * (1.0F - v * 2.0F)));
            }

            String hint = this.views.selected() == 1
               ? "Type a name and press Enter  ·  Middle-click a player in game to add them  ·  Esc for the orbit"
               : (
                  dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait()
                     ? "Click your photo to change it  ·  Scroll for more  ·  Esc for the orbit"
                     : "Drag your model to turn it  ·  Scroll for more  ·  Esc for the orbit"
               );
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               hint,
               w / 2.0F,
               h - 24.0F,
               10.5F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, smooth((view - 0.5F) / 0.5F)),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.popAlpha();
         }
      }
   }

   private void column(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float time, float age, boolean interactive) {
      float x = this.columnX;
      float w = this.columnW;
      boolean stack = w < 700.0F;
      float leftW = stack ? w : (w - 16.0F) * 0.58F;
      float rightW = stack ? w : w - 16.0F - leftW;
      float pairH = 286.0F;
      float lowerH = 244.0F;
      float contentH = 448.0F + (stack ? pairH * 2.0F + 16.0F : pairH) + 16.0F + (stack ? lowerH * 2.0F + 16.0F : lowerH) + 6.0F;
      this.maxScroll = Math.max(0.0F, contentH - this.columnH);
      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
      float top = this.columnY;
      float bottom = this.columnY + this.columnH;
      c.pushClip(x - 30.0F, top - 14.0F, w + 60.0F, this.columnH + 28.0F);
      float y = top - offset;
      if (this.visible(y, 124.0F, top, bottom)) {
         c.pushAlpha(this.fade(y, 124.0F, top, bottom));
         this.tiles.render(f, s, x, y, w, age, interactive && this.inside(f, y, 124.0F, top, bottom));
         c.popAlpha();
      }

      y += 140.0F;
      if (this.begin(c, y, 292.0F, top, bottom, age, 0.16F)) {
         this.activity.render(f, s, x, y, w, time, interactive && this.inside(f, y, 292.0F, top, bottom));
         this.end(c);
      }

      y += 308.0F;
      float px = stack ? x : x + leftW + 16.0F;
      float py = stack ? y + pairH + 16.0F : y;
      if (this.begin(c, y, pairH, top, bottom, age, 0.24F)) {
         this.journey.render(f, s, x, y, leftW, pairH, time, age - 0.24F, interactive && this.inside(f, y, pairH, top, bottom));
         this.end(c);
      }

      if (this.begin(c, py, pairH, top, bottom, age, 0.3F)) {
         this.playstyle.render(f, s, px, py, rightW, pairH, time, age - 0.3F, interactive && this.inside(f, py, pairH, top, bottom));
         this.end(c);
      }

      y = (stack ? py : y) + pairH + 16.0F;
      float rx = stack ? x : x + leftW + 16.0F;
      float ry = stack ? y + lowerH + 16.0F : y;
      if (this.begin(c, y, lowerH, top, bottom, age, 0.36F)) {
         this.sky.render(f, s, x, y, leftW, lowerH, time, age - 0.36F, interactive && this.inside(f, y, lowerH, top, bottom));
         this.end(c);
      }

      if (this.begin(c, ry, lowerH, top, bottom, age, 0.42F)) {
         this.records.render(f, s, rx, ry, rightW, lowerH, age - 0.42F, interactive && this.inside(f, ry, lowerH, top, bottom));
         this.end(c);
      }

      c.popClip();
   }

   private boolean begin(dev.purxiy.gfx.GfxAlphaDepth c, float y, float h, float top, float bottom, float age, float delay) {
      if (!this.visible(y, h, top, bottom)) {
         return false;
      } else {
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - delay) / 0.55F));
         if (in <= 0.005F) {
            return false;
         } else {
            c.push();
            c.translate(0.0F, (1.0F - in) * 18.0F);
            c.pushAlpha(in * this.fade(y, h, top, bottom));
            return true;
         }
      }
   }

   private void end(dev.purxiy.gfx.GfxAlphaDepth c) {
      c.popAlpha();
      c.pop();
   }

   private boolean visible(float y, float h, float top, float bottom) {
      return y + h > top - 14.0F && y < bottom + 14.0F;
   }

   private float fade(float y, float h, float top, float bottom) {
      float edge = Math.min(y + h - top + 14.0F, bottom - y);
      return smooth(edge / 90.0F);
   }

   private boolean inside(dev.purxiy.ui.canvas.UiCanvas f, float y, float h, float top, float bottom) {
      return f.mouseY >= Math.max(y, top - 6.0F) && f.mouseY <= Math.min(y + h, bottom + 6.0F);
   }

   private void header(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float margin, float w, float alpha, float time, boolean interactive) {
      if (!(alpha <= 0.01F)) {
         float lift = (1.0F - alpha) * 10.0F;
         c.pushAlpha(alpha);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.BOLD,
            dev.purxiy.core.module.ModuleCategory.PROFILE.displayName,
            margin,
            82.0F + lift,
            28.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.TOP,
            -0.01F
         );
         c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, dev.purxiy.core.module.ModuleCategory.PROFILE.tagline, margin, 118.0F + lift, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         float size = 30.0F;
         float cy = 104.0F + lift;
         this.settingsX = w - margin - size;
         this.settingsY = cy - size / 2.0F;
         this.settingsW = size;
         boolean hovered = interactive && f.hover(this.settingsKey, this.settingsX, this.settingsY, size, size, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.settingsHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         c.circle(this.settingsX + size / 2.0F, cy, size / 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.05F + 0.08F * hv));
         c.roundRectOutline(this.settingsX, this.settingsY, size, size, size / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 822083583, hv));
         c.push();
         c.rotateAround(hv * 0.6F, this.settingsX + size / 2.0F, cy);
         c.icon("settings", this.settingsX + size / 2.0F, cy, 14.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
         c.pop();
         if (StatsScreenshots.takeSaved() != null) {
            this.savedAt = time;
            this.saveFailed = false;
         }

         if (StatsScreenshots.takeFailed()) {
            this.savedAt = time;
            this.saveFailed = true;
         }

         boolean done = time - this.savedAt < 2.4F;
         String cardText = done ? (this.saveFailed ? "Could not save" : "Saved to screenshots") : "Save card";
         String cardIcon = done ? (this.saveFailed ? "circle-alert" : "check") : "image-down";
         this.cardW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, cardText, 11.5F) + 44.0F;
         this.cardH = 30.0F;
         this.cardX = this.settingsX - 10.0F - this.cardW;
         this.cardY = cy - this.cardH / 2.0F;
         boolean cardHovered = interactive && f.hover(this.cardKey, this.cardX, this.cardY, this.cardW, this.cardH, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float ch = this.cardHover.target(cardHovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         if (ch > 0.01F || done) {
            c.glow(
               this.cardX,
               this.cardY,
               this.cardW,
               this.cardH,
               this.cardH / 2.0F,
               14.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.3F * Math.max(ch, done ? 1.0F : 0.0F))
            );
         }

         c.roundRectGradient(
            this.cardX,
            this.cardY,
            this.cardW,
            this.cardH,
            this.cardH / 2.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.3F * ch),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.7F + 0.3F * ch)
         );
         c.roundRectOutline(this.cardX, this.cardY, this.cardW, this.cardH, this.cardH / 2.0F, 1.0F, 872415231);
         c.icon(cardIcon, this.cardX + 18.0F, cy, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, cardText, this.cardX + 32.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         float right = this.cardX - 10.0F;
         dev.purxiy.stats.StatsVersion.w live = s.live;
         boolean on = live != null;
         String text;
         if (on) {
            text = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, live.place, 11.5F, 200.0F, 0.0F) + "  ·  " + StatsHelper_N.duration(live.totals.play);
         } else {
            long last = 0L;

            for (dev.purxiy.stats.StatsVersion.d place : s.data.places.values()) {
               last = Math.max(last, place.last);
            }

            text = last == 0L ? "Not played with Purxiy yet" : "Last played " + StatsHelper_N.date(LocalDate.ofInstant(Instant.ofEpochMilli(last), ZoneId.systemDefault()));
         }

         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, 11.5F);
         float pw = tw + (float)(on ? 34 : 22);
         float ph = 30.0F;
         float px = right - pw;
         float titleRight = margin
            + Math.max(
               c.textWidth(dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.core.module.ModuleCategory.PROFILE.displayName, 28.0F),
               c.textWidth(dev.purxiy.gfx.font.FontInterRegular.REGULAR, dev.purxiy.core.module.ModuleCategory.PROFILE.tagline, 13.0F)
            )
            + 28.0F;
         boolean status = px - 12.0F - this.views.width() >= titleRight;
         this.views.render(f, status ? px - 12.0F : right, cy, interactive);
         if (!status) {
            c.popAlpha();
         } else {
            c.roundRect(px, cy - ph / 2.0F, pw, ph, ph / 2.0F, 285212671);
            c.roundRectOutline(px, cy - ph / 2.0F, pw, ph, ph / 2.0F, 1.0F, 352321535);
            if (on) {
               float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.8F : 0.55F + 0.45F * (float)Math.sin((double)(time * 3.2F));
               c.glowCircle(px + 15.0F, cy, 2.8F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.5F * pulse));
               c.circle(px + 15.0F, cy, 2.8F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, pulse));
            }

            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, right - 11.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            c.popAlpha();
         }
      }
   }

   public StatsOverview.k mouseDown(float mx, float my, int button, float time) {
      if (!this.shown) {
         return StatsOverview.k.NONE;
      } else if (mx >= this.settingsX && mx <= this.settingsX + this.settingsW && my >= this.settingsY && my <= this.settingsY + this.settingsW) {
         return StatsOverview.k.SETTINGS;
      } else if (mx >= this.cardX && mx <= this.cardX + this.cardW && my >= this.cardY && my <= this.cardY + this.cardH) {
         this.capture = true;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         return StatsOverview.k.CONSUMED;
      } else if (this.views.mouseDown(mx, my)) {
         this.switchView(time);
         return StatsOverview.k.CONSUMED;
      } else {
         boolean friendsView = this.views.selected() == 1;
         if (friendsView && this.friends.mouseDown(mx, my, button)) {
            return StatsOverview.k.CONSUMED;
         } else if (button == 0 && this.hero.mouseDown(mx, my, time)) {
            return StatsOverview.k.CONSUMED;
         } else if (mx >= this.columnX && mx <= this.columnX + this.columnW && my >= this.columnY && my <= this.columnY + this.columnH) {
            return !friendsView && !this.activity.mouseDown(mx, my) ? StatsOverview.k.NONE : StatsOverview.k.CONSUMED;
         } else {
            return StatsOverview.k.NONE;
         }
      }
   }

   private void switchView(float time) {
      lastView = this.views.selected();
      if (lastView == 1) {
         this.friendsAt = time;
         this.friends.enter(time);
      } else {
         this.friends.leave();
      }
   }

   public void mouseDrag(float mx, float my) {
      this.hero.mouseDrag(mx);
      this.friends.mouseDrag(mx, my);
   }

   public void mouseUp(float mx, float my, float time) {
      this.hero.mouseUp(time);
      this.friends.mouseUp();
   }

   public boolean keyPressed(int key, boolean control, boolean shift, float time) {
      return this.shown && this.views.selected() == 1 && this.friends.keyPressed(key, control);
   }

   public boolean charTyped(int codepoint, float time) {
      return this.shown && this.views.selected() == 1 && this.friends.charTyped(codepoint);
   }

   public boolean scroll(double amount) {
      if (this.shown && this.views.selected() == 1) {
         return this.friends.scroll(amount);
      } else if (this.shown && !(this.maxScroll <= 0.0F)) {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 64.0));
         return true;
      } else {
         return false;
      }
   }

   public void dev(String what, String value) {
      switch (what) {
         case "scroll":
            this.scrollTarget = Float.parseFloat(value);
            this.scroll.snap(Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget)));
            break;
         case "view":
            this.views.select(value.equals("friends") ? 1 : 0);
            this.switchView(dev.purxiy.gfx.GfxPurxiyHUD.get().time());
            break;
         case "friends":
            String[] parts = value.split(";", 2);
            this.friends.dev(parts[0], parts.length > 1 ? parts[1] : "");
            break;
         case "metric":
            this.activity.select(Integer.parseInt(value), -1);
            break;
         case "range":
            this.activity.select(-1, Integer.parseInt(value));
            break;
         case "dump":
            dev.purxiy.stats.StatsVersion d = StatsLive.data();
            StatsPlay t = d.days.getOrDefault(StatsLive.today(), new StatsPlay());
            StatsStart j = StatsLive.journey();
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  "Profile today: play {}s, distance {} (foot {}, sprint {}, fly {}), broken {}, placed {}, hits {}, kills {}+{}, deaths {}, chat {}; sessions {}, places {}, top speed {}, route {} points / {} blocks / {} marks, imported {} ({} worlds)",
                  new Object[]{
                     Math.round(t.play),
                     Math.round(t.distance()),
                     Math.round(t.foot),
                     Math.round(t.sprint),
                     Math.round(t.fly),
                     t.broken,
                     t.placed,
                     t.hits,
                     t.kills,
                     t.mobKills,
                     t.deaths,
                     t.chat,
                     d.sessions.size(),
                     d.places.size(),
                     (double)Math.round(d.topSpeed * 10.0) / 10.0,
                     j == null ? 0 : j.points(),
                     j == null ? 0L : Math.round(j.length()),
                     j == null ? 0 : j.marks.size(),
                     d.imported,
                     d.importedWorlds
                  }
               );
            class_746 player = class_310.method_1551().field_1724;
            if (player != null) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                  .info(
                     "Profile: you are at {} (flying {}, on ground {})",
                     new Object[]{player.method_73189(), player.method_31549().field_7479, player.method_24828()}
                  );
            }
            break;
         case "stats":
            dev.purxiy.gfx.GfxPurxiyHUD.m stats = dev.purxiy.gfx.GfxPurxiyHUD.get().stats();
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  "Profile page: {} quads, {} batches, {} passes, {} ms on the CPU",
                  new Object[]{stats.quads, stats.batches, stats.passes, String.format(Locale.ROOT, "%.2f", stats.cpuMillis)}
               );
      }
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   public static enum k {
      NONE,
      CONSUMED,
      SETTINGS;
   }
}
