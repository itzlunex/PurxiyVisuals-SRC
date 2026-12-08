package dev.purxiy.stats;

final class StatsHelper_P {
   static final int LINE_FROM = -4611329;
   static final int LINE_TO = -1012489;
   static final int GLOW = -4907020;
   private static float[] tangents = new float[64];
   private static float[] normalX = new float[256];
   private static float[] normalY = new float[256];

   private StatsHelper_P() {
   }

   static int smooth(float[] xs, float[] ys, int n, int samples, float[] outX, float[] outY) {
      if (n <= 1) {
         if (n == 1) {
            outX[0] = xs[0];
            outY[0] = ys[0];
         }

         return n;
      } else {
         if (tangents.length < n) {
            tangents = new float[n * 2];
         }

         float[] m = tangents;

         for (int i = 0; i < n; i++) {
            float before = i > 0 ? (ys[i] - ys[i - 1]) / (xs[i] - xs[i - 1]) : Float.NaN;
            float after = i < n - 1 ? (ys[i + 1] - ys[i]) / (xs[i + 1] - xs[i]) : Float.NaN;
            if (Float.isNaN(before)) {
               m[i] = after;
            } else if (Float.isNaN(after)) {
               m[i] = before;
            } else {
               m[i] = before * after <= 0.0F ? 0.0F : (before + after) / 2.0F;
            }
         }

         for (int ix = 0; ix < n - 1; ix++) {
            float d = (ys[ix + 1] - ys[ix]) / (xs[ix + 1] - xs[ix]);
            if (Math.abs(d) < 1.0E-6F) {
               m[ix] = 0.0F;
               m[ix + 1] = 0.0F;
            } else {
               float a = m[ix] / d;
               float b = m[ix + 1] / d;
               float s = a * a + b * b;
               if (s > 9.0F) {
                  float tau = 3.0F / (float)Math.sqrt((double)s);
                  m[ix] = tau * a * d;
                  m[ix + 1] = tau * b * d;
               }
            }
         }

         int k = 0;

         for (int ixx = 0; ixx < n - 1; ixx++) {
            float h = xs[ixx + 1] - xs[ixx];

            for (int s = 0; s < samples; s++) {
               float t = (float)s / (float)samples;
               float t2 = t * t;
               float t3 = t2 * t;
               outX[k] = xs[ixx] + t * h;
               outY[k] = (2.0F * t3 - 3.0F * t2 + 1.0F) * ys[ixx]
                  + (t3 - 2.0F * t2 + t) * h * m[ixx]
                  + (-2.0F * t3 + 3.0F * t2) * ys[ixx + 1]
                  + (t3 - t2) * h * m[ixx + 1];
               k++;
            }
         }

         outX[k] = xs[n - 1];
         outY[k] = ys[n - 1];
         return k + 1;
      }
   }

   static void ribbon(dev.purxiy.gfx.GfxAlphaDepth c, float[] px, float[] py, int n, float width, float feather, int from, int to, float x0, float x1) {
      if (n >= 2) {
         normals(px, py, n);
         float hw = width / 2.0F;
         float span = Math.max(0.001F, x1 - x0);

         for (int i = 0; i < n - 1; i++) {
            int j = i + 1;
            int ci = dev.purxiy.gfx.GfxHelper_L.lerp(from, to, (px[i] - x0) / span);
            int cj = dev.purxiy.gfx.GfxHelper_L.lerp(from, to, (px[j] - x0) / span);
            int ti = ci & 16777215;
            int tj = cj & 16777215;
            float ax = normalX[i];
            float ay = normalY[i];
            float bx = normalX[j];
            float by = normalY[j];
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, -hw - feather, -hw, ti, ci, tj, cj);
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, -hw, hw, ci, ci, cj, cj);
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, hw, hw + feather, ci, ti, cj, tj);
         }
      }
   }

   static void ribbon(dev.purxiy.gfx.GfxAlphaDepth c, float[] px, float[] py, float[] pt, int n, float width, float feather, int from, int to) {
      if (n >= 2) {
         normals(px, py, n);
         float hw = width / 2.0F;

         for (int i = 0; i < n - 1; i++) {
            int j = i + 1;
            int ci = dev.purxiy.gfx.GfxHelper_L.lerp(from, to, pt[i]);
            int cj = dev.purxiy.gfx.GfxHelper_L.lerp(from, to, pt[j]);
            int ti = ci & 16777215;
            int tj = cj & 16777215;
            float ax = normalX[i];
            float ay = normalY[i];
            float bx = normalX[j];
            float by = normalY[j];
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, -hw - feather, -hw, ti, ci, tj, cj);
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, -hw, hw, ci, ci, cj, cj);
            band(c, px[i], py[i], px[j], py[j], ax, ay, bx, by, hw, hw + feather, ci, ti, cj, tj);
         }
      }
   }

   static int simplify(float[] px, float[] py, float[] pt, int n, float epsilon) {
      if (n < 3) {
         return n;
      } else {
         boolean[] keep = new boolean[n];
         keep[0] = keep[n - 1] = true;
         int[] stack = new int[n * 2];
         int top = 0;
         stack[top++] = 0;
         stack[top++] = n - 1;
         float e2 = epsilon * epsilon;

         while (top > 0) {
            int b = stack[--top];
            int a = stack[--top];
            float ax = px[a];
            float ay = py[a];
            float dx = px[b] - ax;
            float dy = py[b] - ay;
            float len2 = dx * dx + dy * dy;
            int far = -1;
            float farD = e2;

            for (int i = a + 1; i < b; i++) {
               float d;
               if (len2 < 1.0E-6F) {
                  float ex = px[i] - ax;
                  float ey = py[i] - ay;
                  d = ex * ex + ey * ey;
               } else {
                  float cross = (px[i] - ax) * dy - (py[i] - ay) * dx;
                  d = cross * cross / len2;
               }

               if (d > farD) {
                  farD = d;
                  far = i;
               }
            }

            if (far >= 0) {
               keep[far] = true;
               stack[top++] = a;
               stack[top++] = far;
               stack[top++] = far;
               stack[top++] = b;
            }
         }

         int k = 0;

         for (int i = 0; i < n; i++) {
            if (keep[i]) {
               px[k] = px[i];
               py[k] = py[i];
               pt[k] = pt[i];
               k++;
            }
         }

         return k;
      }
   }

   static void area(dev.purxiy.gfx.GfxAlphaDepth c, float[] px, float[] py, int n, float top, float base, int topColor, int baseColor) {
      float span = Math.max(0.001F, base - top);

      for (int i = 0; i < n - 1; i++) {
         int ci = dev.purxiy.gfx.GfxHelper_L.lerp(topColor, baseColor, (py[i] - top) / span);
         int cj = dev.purxiy.gfx.GfxHelper_L.lerp(topColor, baseColor, (py[i + 1] - top) / span);
         c.triangle(px[i], py[i], px[i + 1], py[i + 1], px[i + 1], base, ci, cj, baseColor);
         c.triangle(px[i], py[i], px[i + 1], base, px[i], base, ci, baseColor, baseColor);
      }
   }

   private static void band(
      dev.purxiy.gfx.GfxAlphaDepth c, float x0, float y0, float x1, float y1, float ax, float ay, float bx, float by, float o0, float o1, int c00, int c01, int c10, int c11
   ) {
      float p0x = x0 + ax * o0;
      float p0y = y0 + ay * o0;
      float p1x = x0 + ax * o1;
      float p1y = y0 + ay * o1;
      float q0x = x1 + bx * o0;
      float q0y = y1 + by * o0;
      float q1x = x1 + bx * o1;
      float q1y = y1 + by * o1;
      c.triangle(p0x, p0y, q0x, q0y, q1x, q1y, c00, c10, c11);
      c.triangle(p0x, p0y, q1x, q1y, p1x, p1y, c00, c11, c01);
   }

   private static void normals(float[] px, float[] py, int n) {
      if (normalX.length < n) {
         normalX = new float[n * 2];
         normalY = new float[n * 2];
      }

      for (int i = 0; i < n; i++) {
         int a = Math.max(0, i - 1);
         int b = Math.min(n - 1, i + 1);
         float tx = px[b] - px[a];
         float ty = py[b] - py[a];
         float len = (float)Math.sqrt((double)(tx * tx + ty * ty));
         if (len < 1.0E-5F) {
            normalX[i] = i > 0 ? normalX[i - 1] : 0.0F;
            normalY[i] = i > 0 ? normalY[i - 1] : 1.0F;
         } else {
            normalX[i] = -ty / len;
            normalY[i] = tx / len;
         }
      }
   }

   static float clamp01(float t) {
      return t < 0.0F ? 0.0F : Math.min(t, 1.0F);
   }

   static float smoothstep(float t) {
      t = clamp01(t);
      return t * t * (3.0F - 2.0F * t);
   }

   static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   static double countUp(double value, float progress) {
      float t = clamp01(progress);
      return value * (1.0 - Math.pow((double)(1.0F - t), 3.0));
   }
}
