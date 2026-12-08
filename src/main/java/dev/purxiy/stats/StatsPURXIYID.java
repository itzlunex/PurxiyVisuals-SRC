package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import javax.annotation.Nullable;

final class StatsPURXIYID {
   private static final float TILT = -0.07F;
   @Nullable
   private static dev.purxiy.gfx.texture.TextureTexture mark;
   private final StatsPipeline.x pose = new StatsPipeline.x();
   private final AssetHelper_O headYaw = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O headPitch = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O levelBar = AssetHelper_O.smooth(0.0F);
   private final Object stageKey = new Object();
   private float spin = -0.42F;
   private float spinVelocity;
   private boolean dragging;
   private boolean dragMoved;
   private float dragX;
   private float dragLastX;
   private long dragLastTime;
   private float waveAt = -100.0F;
   private float builtAt = -100.0F;
   private float stageX;
   private float stageY;
   private float stageW;
   private float stageH;
   private float photoX;
   private float photoY;
   private float photoD;

   void enter(float time) {
      this.builtAt = time;
      this.levelBar.snap(0.0F);
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float h, float appear, float time, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float age = time - this.builtAt;
      StatsHelper_T.card(c, x, y, w, h, 0.0F);
      float pad = 20.0F;
      if (mark == null) {
         mark = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/mark.png");
      }

      float capY = y + 26.0F;
      float markH = 13.0F;
      float markW = markH * mark.aspect();
      c.logo(mark, x + pad, capY - markH / 2.0F, markW, markH, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.85F));
      StatsHelper_T.label(c, "PURXIY ID", x + pad + markW + 8.0F, capY, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT);
      this.levelBadge(c, s, x + w - pad, capY);
      float bottomBlock = 186.0F;
      this.stageX = x + 8.0F;
      this.stageY = y + 44.0F;
      this.stageW = w - 16.0F;
      this.stageH = Math.max(150.0F, h - 44.0F - bottomBlock);
      boolean hovered;
      if (dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait()) {
         hovered = interactive && this.photoD > 0.0F && f.insideCircle(this.photoX, this.photoY, this.photoD / 2.0F);
         if (hovered) {
            f.claim(this.stageKey, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }
      } else {
         hovered = interactive
            && f.hover(this.stageKey, this.stageX, this.stageY, this.stageW, this.stageH, this.dragging ? dev.purxiy.ui.canvas.UiCanvas.e.MOVE : dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      }

      float hv = this.hover.target(!hovered && !this.dragging ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      this.stage(f, c, time, age, hv, interactive);
      float nameY = this.stageY + this.stageH + 6.0F;
      String name = dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName();
      dev.purxiy.core.i18n.I18n.pause();
      name = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, 22.0F, w - pad * 2.0F, 0.0F);
      float nameIn = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.35F) / 0.6F));
      c.pushAlpha(nameIn);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         name,
         x + w / 2.0F,
         nameY + (1.0F - nameIn) * 6.0F,
         22.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.TOP,
         -0.01F
      );
      dev.purxiy.core.i18n.I18n.resume();
      this.archetype(c, s, x + w / 2.0F, nameY + 40.0F);
      c.popAlpha();
      float barY = nameY + 66.0F;
      this.level(f, c, s, x + pad, barY, w - pad * 2.0F, age);
      float factsY = barY + 42.0F;
      c.rect(x + pad, factsY, w - pad * 2.0F, 1.0F, 285212671);
      this.facts(c, s, x + pad, factsY + 14.0F, w - pad * 2.0F, age);
   }

   private void levelBadge(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float right, float cy) {
      String text = "LV " + s.level;
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.BOLD, text, 10.0F, 0.06F);
      float bw = tw + 18.0F;
      float bh = 20.0F;
      float bx = right - bw;
      c.glow(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.28F));
      c.roundRectGradient(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 0.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
      c.roundRectCorners(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 872415231, 587202559, 16777215, 16777215);
      c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, text, bx + bw / 2.0F, cy, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.06F);
   }

   private void stage(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float time, float age, float hv, boolean interactive) {
      if (dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait()) {
         this.photoStage(c, time, age, hv);
      } else {
         boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
         float cx = this.stageX + this.stageW / 2.0F;
         float modelH = Math.min(this.stageH * 0.8F, 270.0F);
         float scale = modelH / 32.5F;
         float floor = Math.max(24.0F, this.stageH * 0.13F);
         float feetY = this.stageY + this.stageH - floor;
         float rx = Math.min(this.stageW * 0.36F, modelH * 0.46F);
         float ry = rx * 0.2F;
         float appear = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01(age / 0.7F));
         c.pushClip(this.stageX, this.stageY - 4.0F, this.stageW, this.stageH + 8.0F, 14.0F);
         this.sky(c, time, cx, feetY - modelH * 0.55F, modelH, appear);
         this.ringHalf(c, cx, feetY, rx, ry, appear, false);
         c.push();
         c.translate(cx, feetY);
         c.scale(1.0F, 0.22F);
         c.glowCircle(0.0F, 0.0F, rx * 0.8F, rx * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, (0.16F + 0.1F * hv) * appear));
         c.softCircle(0.0F, 0.0F, rx * 0.34F, rx * 0.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.55F * appear));
         c.pop();
         this.sparks(c, cx, feetY, rx, ry, time, appear, false);
         this.pose(f, time, cx, feetY - modelH * 0.86F, interactive);
         class_8685 skin = StatsHelper_Y.skin();
         boolean drawn = skin != null
            && StatsPipeline.draw(c, skin, this.pose, this.stageX, this.stageY, this.stageW, this.stageH, scale, floor, StatsHelper_P.clamp01((age - 0.15F) / 1.25F), hv, time);
         if (!drawn) {
            c.pushAlpha(appear * 0.5F);
            c.roundRect(cx - 4.0F * scale, feetY - 32.0F * scale, 8.0F * scale, 8.0F * scale, 3.0F, 587202559);
            c.roundRect(cx - 4.0F * scale, feetY - 24.0F * scale, 8.0F * scale, 24.0F * scale, 3.0F, 385875967);
            c.popAlpha();
         }

         this.ringHalf(c, cx, feetY, rx, ry, appear, true);
         this.sparks(c, cx, feetY, rx, ry, time, appear, true);
         c.popClip();
         float hint = hv * (float)(this.dragging ? 0 : 1) * appear;
         if (hint > 0.01F) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               "Drag to turn  ·  Click to wave",
               cx,
               this.stageY + this.stageH - 8.0F,
               10.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, hint),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
      }
   }

   private void sky(dev.purxiy.gfx.GfxAlphaDepth c, float time, float cx, float cy, float size, float appear) {
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float breathe = calm ? 0.9F : 0.85F + 0.15F * (float)Math.sin((double)(time * 0.9F));
      c.glowCircle(cx, cy, size * 0.22F, size * 0.62F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.2F * appear * breathe));
      c.glowCircle(cx + size * 0.12F, cy + size * 0.35F, size * 0.14F, size * 0.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.11F * appear));

      for (int i = 0; i < 18; i++) {
         float sx = this.stageX + 14.0F + hash(i * 3) * (this.stageW - 28.0F);
         float sy = this.stageY + 6.0F + hash(i * 3 + 1) * this.stageH * 0.8F;
         float tw = calm ? 0.6F : 0.5F + 0.5F * (float)Math.sin((double)(time * (0.7F + hash(i * 3 + 2)) + (float)i));
         c.circle(sx, sy, 0.6F + hash(i * 7) * 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, (0.08F + 0.3F * tw) * appear));
      }
   }

   private void photoStage(dev.purxiy.gfx.GfxAlphaDepth c, float time, float age, float hv) {
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float cx = this.stageX + this.stageW / 2.0F;
      float d = Math.min(Math.min(this.stageW * 0.62F, this.stageH * 0.72F), 224.0F);
      float bob = calm ? 0.0F : (float)Math.sin((double)(time * 1.05F)) * 2.5F;
      float cy = this.stageY + this.stageH * 0.48F + bob;
      float appear = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01(age / 0.7F));
      float ds = d * (0.9F + 0.1F * appear) * (1.0F + 0.02F * hv);
      float rx = d * 0.76F;
      float ry = rx * 0.22F;
      float ringY = cy + d * 0.1F;
      c.pushClip(this.stageX, this.stageY - 4.0F, this.stageW, this.stageH + 8.0F, 14.0F);
      this.sky(c, time, cx, cy, d * 1.25F, appear);
      this.ringHalf(c, cx, ringY, rx, ry, appear, false);
      this.sparks(c, cx, ringY, rx, ry, time, appear, false);
      c.softCircle(cx, cy + ds * 0.14F, ds * 0.44F, 30.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.4F * appear));
      c.glowCircle(cx, cy, ds / 2.0F, 26.0F + 10.0F * hv, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, (0.26F + 0.14F * hv) * appear));
      c.pushAlpha(appear);
      dev.purxiy.core.image.ImageLoader.drawOrInitial(c, cx, cy, ds, dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName());
      c.pushClip(cx - ds / 2.0F, cy - ds / 2.0F, ds, ds, ds / 2.0F);
      c.circleRadial(cx - ds * 0.2F, cy - ds * 0.26F, ds * 0.55F, 452984831, 16777215);
      if (hv > 0.01F) {
         c.rect(cx - ds / 2.0F, cy - ds / 2.0F, ds, ds, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16120042), 0.38F * hv));
      }

      c.popClip();
      if (hv > 0.01F) {
         c.icon(dev.purxiy.core.image.ImageLoader.present() ? "image-up" : "image-plus", cx, cy, 24.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
      }

      c.arc(
         cx,
         cy,
         ds / 2.0F + 0.5F,
         1.6F,
         -90.0F,
         360.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.85F + 0.15F * hv),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F),
         false
      );
      c.popAlpha();
      this.ringHalf(c, cx, ringY, rx, ry, appear, true);
      this.sparks(c, cx, ringY, rx, ry, time, appear, true);
      c.popClip();
      this.photoX = cx;
      this.photoY = cy;
      this.photoD = ds;
      if (hv > 0.01F) {
         String hint = dev.purxiy.core.image.ImageLoader.present() ? "Click to change your photo" : "Click to add a photo";
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            hint,
            cx,
            this.stageY + this.stageH - 8.0F,
            10.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, hv * appear),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   private void ringHalf(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float rx, float ry, float alpha, boolean front) {
      if (!(alpha <= 0.01F)) {
         c.push();
         c.translate(cx, cy);
         c.rotate(-0.07F);
         c.scale(1.0F, ry / rx);
         int from = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, (front ? 0.85F : 0.3F) * alpha);
         int to = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, (front ? 0.5F : 0.16F) * alpha);
         if (front) {
            c.arc(0.0F, 0.0F, rx, 2.4F, 0.0F, 180.0F, from, to, false);
            c.arc(
               0.0F,
               0.0F,
               rx,
               10.0F,
               25.0F,
               130.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.08F * alpha),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.0F),
               false
            );
         } else {
            c.arc(0.0F, 0.0F, rx, 2.0F, 180.0F, 180.0F, to, from, false);
         }

         c.pop();
      }
   }

   private void sparks(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float rx, float ry, float time, float alpha, boolean front) {
      float cos = (float)Math.cos(-0.07F);
      float sin = (float)Math.sin(-0.07F);

      for (int k = 0; k < 3; k++) {
         double theta = (dev.purxiy.core.asset.AssetMode.reduced() ? 0.6 : (double)time * 0.42) + (double)k * 2.0944;
         float lx = (float)Math.cos(theta) * rx;
         float ly = (float)Math.sin(theta) * ry;
         boolean near = Math.sin(theta) > 0.0;
         if (near == front) {
            float px = cx + lx * cos - ly * sin;
            float py = cy + lx * sin + ly * cos;
            float depth = (float)(Math.sin(theta) + 1.0) / 2.0F;
            float r = (k == 0 ? 3.2F : 2.2F) * (0.7F + 0.3F * depth);
            float a = alpha * (0.35F + 0.65F * depth);
            c.glowCircle(px, py, r, r * 4.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(k == 0 ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.45F * a));
            c.circle(px, py, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(-1, dev.purxiy.ui.theme.ThemePalette.PINK, k == 0 ? 0.35F : 0.1F), a));
         }
      }
   }

   private void pose(dev.purxiy.ui.canvas.UiCanvas f, float time, float headX, float headY, boolean interactive) {
      float dt = Math.min(f.dt, 0.1F);
      if (!this.dragging) {
         this.spin = this.spin + this.spinVelocity * dt;
         this.spinVelocity = this.spinVelocity * (float)Math.exp((double)(-3.2F * dt));
      }

      float sway = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : 0.16F * (float)Math.sin((double)(time * 0.33F));
      this.pose.yaw = this.spin + sway;
      this.pose.time = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : time;
      this.pose.lift = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : 0.35F + 0.35F * (float)Math.sin((double)(time * 1.3F));
      float targetYaw = 0.0F;
      float targetPitch = 0.0F;
      if (interactive && !f.masked()) {
         float dx = f.mouseX - headX;
         float dy = f.mouseY - headY;
         float world = (float)Math.atan2((double)dx, 260.0);
         targetYaw = clamp(this.pose.yaw - world, -1.0F, 1.0F);
         targetPitch = clamp((float)Math.atan2((double)dy, 320.0), -0.45F, 0.5F);
      }

      this.pose.headYaw = this.headYaw.target(targetYaw).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt) * 0.6F);
      this.pose.headPitch = this.headPitch.target(targetPitch).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt) * 0.6F);
      float w = time - this.waveAt;
      this.pose.wave = w < 0.0F ? 0.0F : (w < 0.25F ? w / 0.25F : (w < 1.65F ? 1.0F : Math.max(0.0F, 1.0F - (w - 1.65F) / 0.35F)));
   }

   private void archetype(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float cx, float cy) {
      StatsFighter.f style = s.archetype;
      String text = style == null ? "Stargazer" : "The " + style.label;
      String icon = style == null ? "sparkles" : style.icon;
      float size = 12.5F;
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, size);
      float start = cx - (tw + 20.0F) / 2.0F;
      c.icon(icon, start + 7.0F, cy, 13.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329));
      c.textGradient(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         text,
         start + 20.0F,
         cy,
         size,
         dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329),
         dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE,
         0.0F
      );
   }

   private void level(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float x, float y, float w, float age) {
      float in = StatsHelper_P.clamp01((age - 0.45F) / 0.5F);
      c.pushAlpha(in);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Level " + s.level, x, y, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      String next = StatsHelper_N.duration(Math.max(60.0, s.toNextLevel)) + " to level " + (s.level + 1);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, next, x + w, y, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float barY = y + 13.0F;
      float barH = 5.0F;
      c.roundRect(x, barY, w, barH, barH / 2.0F, 352321535);
      float fill = this.levelBar.target(age > 0.55F ? (float)s.levelProgress : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt) * 0.55F);
      float fw = Math.max(barH, w * StatsHelper_P.clamp01(fill));
      c.glow(x, barY, fw, barH, barH / 2.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.4F));
      c.roundRectGradient(x, barY, fw, barH, barH / 2.0F, 0.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
      c.circle(x + fw - barH / 2.0F, barY + barH / 2.0F, barH * 0.8F, -1);
      c.popAlpha();
   }

   private void facts(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, float x, float y, float w, float age) {
      String[] labels = new String[]{"DAYS PLAYED", "BEST STREAK", "SINCE"};
      String[] values = new String[]{
         StatsHelper_N.count((long)s.activeDays), s.bestStreak + (s.bestStreak == 1 ? " day" : " days"), s.data.since == null ? "Today" : StatsHelper_N.date(s.data.since)
      };
      float col = w / 3.0F;

      for (int i = 0; i < 3; i++) {
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.55F - (float)i * 0.07F) / 0.5F));
         float cx = x + col * (float)i + col / 2.0F;
         c.pushAlpha(in);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            values[i],
            cx,
            y + 8.0F + (1.0F - in) * 5.0F,
            15.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT,
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         StatsHelper_T.label(c, labels[i], cx, y + 30.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.CENTER);
         c.popAlpha();
         if (i > 0) {
            c.rect(x + col * (float)i, y, 1.0F, 36.0F, 285212671);
         }
      }
   }

   boolean mouseDown(float mx, float my, float time) {
      if (mx < this.stageX || mx > this.stageX + this.stageW || my < this.stageY || my > this.stageY + this.stageH) {
         return false;
      } else if (dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait()) {
         float dx = mx - this.photoX;
         float dy = my - this.photoY;
         if (dx * dx + dy * dy > this.photoD * this.photoD / 4.0F) {
            return false;
         } else {
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
            class_310 mc = class_310.method_1551();
            mc.method_1507(dev.purxiy.welcome.WelcomeScreen.photo(mc.field_1755));
            return true;
         }
      } else {
         this.dragging = true;
         this.dragMoved = false;
         this.dragX = mx;
         this.dragLastX = mx;
         this.dragLastTime = System.nanoTime();
         this.spinVelocity = 0.0F;
         return true;
      }
   }

   void mouseDrag(float mx) {
      if (this.dragging) {
         if (Math.abs(mx - this.dragX) > 3.0F) {
            this.dragMoved = true;
         }

         long now = System.nanoTime();
         float dt = Math.max(0.001F, (float)(now - this.dragLastTime) / 1.0E9F);
         float delta = (mx - this.dragLastX) * 0.012F;
         this.spin += delta;
         this.spinVelocity = this.spinVelocity * 0.5F + delta / dt * 0.5F;
         this.dragLastX = mx;
         this.dragLastTime = now;
      }
   }

   void mouseUp(float time) {
      if (this.dragging) {
         this.dragging = false;
         this.spinVelocity = clamp(this.spinVelocity, -14.0F, 14.0F);
         if (!this.dragMoved) {
            this.spinVelocity = 0.0F;
            if (time - this.waveAt > 1.2F) {
               this.waveAt = time;
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            }
         }
      }
   }

   boolean dragging() {
      return this.dragging;
   }

   private static float clamp(float v, float min, float max) {
      return v < min ? min : Math.min(v, max);
   }

   private static float hash(int n) {
      double s = Math.sin((double)n * 12.9898 + 78.233) * 43758.5453;
      return (float)(s - Math.floor(s));
   }
}
