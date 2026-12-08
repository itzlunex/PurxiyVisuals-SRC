package dev.purxiy.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

final class ConfigHelper_S {
   private static final float FLIGHT = 0.72F;
   private final List<ConfigHelper_S.v> orbs = new ArrayList<>();
   private final List<ConfigHelper_S.i> motes = new ArrayList<>();
   private final List<ConfigHelper_S.j> rings = new ArrayList<>();
   private int seed = 1;

   void orb(float x0, float y0, float x1, float y1, int color, float time, @Nullable Runnable land) {
      ConfigHelper_S.v orb = new ConfigHelper_S.v();
      orb.x0 = x0;
      orb.y0 = y0;
      orb.x1 = x1;
      orb.y1 = y1;
      orb.color = color;
      orb.born = time;
      orb.land = land;
      this.orbs.add(orb);
   }

   void dust(float x, float y, float w, float h, int color, float time, int count) {
      for (int i = 0; i < count; i++) {
         ConfigHelper_S.i m = new ConfigHelper_S.i();
         m.x = x + this.random() * w;
         m.y = y + this.random() * h;
         m.vx = (this.random() - 0.5F) * 46.0F;
         m.vy = -12.0F - this.random() * 46.0F;
         m.rise = 18.0F + this.random() * 30.0F;
         m.born = time + this.random() * 0.16F;
         m.life = 0.7F + this.random() * 0.7F;
         m.size = 0.6F + this.random() * this.random() * 2.2F;
         m.color = dev.purxiy.gfx.GfxHelper_L.lerp(color, -1, this.random() * 0.6F);
         this.motes.add(m);
      }
   }

   void burst(float x, float y, int color, float time, int count, float speed) {
      for (int i = 0; i < count; i++) {
         ConfigHelper_S.i m = new ConfigHelper_S.i();
         double a = (double)(((float)i + this.random() * 0.6F) / (float)count) * Math.PI * 2.0;
         float v = speed * (0.6F + this.random() * 0.6F);
         m.x = x;
         m.y = y;
         m.vx = (float)Math.cos(a) * v;
         m.vy = (float)Math.sin(a) * v;
         m.rise = 0.0F;
         m.born = time;
         m.life = 0.42F + this.random() * 0.2F;
         m.size = 1.1F + this.random() * 0.9F;
         m.color = color;
         this.motes.add(m);
      }
   }

   void ring(float x, float y, int color, float time, float from, float to) {
      ConfigHelper_S.j ring = new ConfigHelper_S.j();
      ring.x = x;
      ring.y = y;
      ring.color = color;
      ring.born = time;
      ring.life = 0.65F;
      ring.from = from;
      ring.to = to;
      this.rings.add(ring);
   }

   boolean busy() {
      return !this.orbs.isEmpty() || !this.motes.isEmpty() || !this.rings.isEmpty();
   }

   void render(dev.purxiy.gfx.GfxAlphaDepth c, float time, float dt) {
      float speed = dev.purxiy.core.asset.AssetMode.MENU.speed();
      float step = dt * speed;
      Iterator<ConfigHelper_S.j> it = this.rings.iterator();

      while (it.hasNext()) {
         ConfigHelper_S.j ring = it.next();
         float p = (time - ring.born) * speed / ring.life;
         if (p >= 1.0F) {
            it.remove();
         } else {
            float r = ring.from + (ring.to - ring.from) * dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(p);
            float a = (1.0F - p) * (1.0F - p);
            c.ring(ring.x, ring.y, r, 1.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ring.color, 0.85F * a));
            c.glowCircle(ring.x, ring.y, r * 0.5F, r * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ring.color, 0.12F * a));
         }
      }

      Iterator<ConfigHelper_S.i> it2 = this.motes.iterator();

      while (it2.hasNext()) {
         ConfigHelper_S.i m = it2.next();
         float age = (time - m.born) * speed;
         if (!(age < 0.0F)) {
            float p = age / m.life;
            if (p >= 1.0F) {
               it2.remove();
            } else {
               m.vx = m.vx * (float)Math.pow(0.1, (double)step);
               m.vy = m.vy * (float)Math.pow(0.18, (double)step) - m.rise * step;
               m.x = m.x + m.vx * step;
               m.y = m.y + m.vy * step;
               float a = (float)Math.pow((double)(1.0F - p), 1.4);
               float r = m.size * (1.0F - p * 0.5F);
               if (m.size > 1.4F) {
                  c.glowCircle(m.x, m.y, r * 0.6F, r * 5.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(m.color, 0.32F * a));
               }

               c.circle(m.x, m.y, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(m.color, 0.9F * a));
            }
         }
      }

      List<ConfigHelper_S.v> landed = new ArrayList<>();
      Iterator<ConfigHelper_S.v> itx = this.orbs.iterator();

      while (itx.hasNext()) {
         ConfigHelper_S.v orb = itx.next();
         float p = (time - orb.born) * speed / 0.72F;
         if (p >= 1.0F) {
            itx.remove();
            if (!orb.landed) {
               orb.landed = true;
               landed.add(orb);
            }
         } else {
            float q = dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(p);
            float x = this.arcX(orb, q);
            float y = this.arcY(orb, q);
            if (this.random() < step * 70.0F) {
               ConfigHelper_S.i m = new ConfigHelper_S.i();
               m.x = x + (this.random() - 0.5F) * 4.0F;
               m.y = y + (this.random() - 0.5F) * 4.0F;
               m.vx = (this.random() - 0.5F) * 18.0F;
               m.vy = (this.random() - 0.5F) * 18.0F;
               m.rise = 6.0F;
               m.born = time;
               m.life = 0.45F + this.random() * 0.35F;
               m.size = 0.5F + this.random() * 1.1F;
               m.color = dev.purxiy.gfx.GfxHelper_L.lerp(orb.color, -1, this.random() * 0.7F);
               this.motes.add(m);
            }

            for (int k = 7; k >= 1; k--) {
               float qk = dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(Math.max(0.0F, p - (float)k * 0.022F));
               float a = 1.0F - (float)k / 8.0F;
               c.circle(this.arcX(orb, qk), this.arcY(orb, qk), 3.6F - (float)k * 0.35F, dev.purxiy.gfx.GfxHelper_L.withAlpha(orb.color, 0.36F * a * a));
            }

            float r = 3.8F * (0.9F + 0.25F * (float)Math.sin((double)p * Math.PI));
            c.glowCircle(x, y, r * 1.4F, 34.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(orb.color, 0.8F));
            c.glowCircle(x, y, r * 0.6F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.5F));
            c.circle(x, y, r, dev.purxiy.gfx.GfxHelper_L.lerp(orb.color, -1, 0.7F));
         }
      }

      for (ConfigHelper_S.v orb : landed) {
         this.ring(orb.x1, orb.y1, orb.color, time, 4.0F, 46.0F);
         this.burst(orb.x1, orb.y1, dev.purxiy.gfx.GfxHelper_L.lerp(orb.color, -1, 0.4F), time, 9, 60.0F);
         if (orb.land != null) {
            orb.land.run();
         }
      }
   }

   private float arcX(ConfigHelper_S.v orb, float t) {
      float cx = (orb.x0 + orb.x1) / 2.0F;
      return (1.0F - t) * (1.0F - t) * orb.x0 + 2.0F * (1.0F - t) * t * cx + t * t * orb.x1;
   }

   private float arcY(ConfigHelper_S.v orb, float t) {
      float dist = Math.abs(orb.x1 - orb.x0) + Math.abs(orb.y1 - orb.y0);
      float cy = Math.min(orb.y0, orb.y1) - Math.min(160.0F, dist * 0.35F);
      return (1.0F - t) * (1.0F - t) * orb.y0 + 2.0F * (1.0F - t) * t * cy + t * t * orb.y1;
   }

   private float random() {
      this.seed = this.seed * 1103515245 + 12345;
      return (float)(this.seed >>> 8 & 65535) / 65535.0F;
   }

   private static final class i {
      float x;
      float y;
      float vx;
      float vy;
      float born;
      float life;
      float size;
      float rise;
      int color;
   }

   private static final class j {
      float x;
      float y;
      float born;
      float life;
      float from;
      float to;
      int color;
   }

   private static final class v {
      float x0;
      float y0;
      float x1;
      float y1;
      float born;
      int color;
      @Nullable
      Runnable land;
      boolean landed;
   }
}
