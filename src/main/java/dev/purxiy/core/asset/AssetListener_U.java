package dev.purxiy.core.asset;

@FunctionalInterface
public interface AssetListener_U {
   AssetListener_U LINEAR = t -> t;
   AssetListener_U SMOOTHSTEP = t -> t * t * (3.0F - 2.0F * t);
   AssetListener_U QUAD_OUT = t -> 1.0F - (1.0F - t) * (1.0F - t);
   AssetListener_U CUBIC_OUT = t -> 1.0F - cube(1.0F - t);
   AssetListener_U CUBIC_IN_OUT = t -> t < 0.5F ? 4.0F * t * t * t : 1.0F - cube(-2.0F * t + 2.0F) / 2.0F;
   AssetListener_U QUINT_OUT = t -> 1.0F - (float)Math.pow((double)(1.0F - t), 5.0);
   AssetListener_U EXPO_OUT = t -> t >= 1.0F ? 1.0F : 1.0F - (float)Math.pow(2.0, (double)(-10.0F * t));
   AssetListener_U EXPO_IN_OUT = t -> t <= 0.0F
         ? 0.0F
         : (
            t >= 1.0F
               ? 1.0F
               : (t < 0.5F ? (float)Math.pow(2.0, (double)(20.0F * t - 10.0F)) / 2.0F : (2.0F - (float)Math.pow(2.0, (double)(-20.0F * t + 10.0F))) / 2.0F)
         );
   AssetListener_U SINE_IN_OUT = t -> (float)(-(Math.cos(Math.PI * (double)t) - 1.0) / 2.0);
   AssetListener_U BACK_OUT = t -> {
      float c1 = 1.70158F;
      float c3 = c1 + 1.0F;
      return 1.0F + c3 * cube(t - 1.0F) + c1 * (t - 1.0F) * (t - 1.0F);
   };
   AssetListener_U ELASTIC_OUT = t -> t <= 0.0F
         ? 0.0F
         : (t >= 1.0F ? 1.0F : (float)(Math.pow(2.0, (double)(-10.0F * t)) * Math.sin(((double)(t * 10.0F) - 0.75) * (Math.PI * 2.0 / 3.0)) + 1.0));
   AssetListener_U EMPHASIZED = bezier(0.05F, 0.7F, 0.1F, 1.0F);
   AssetListener_U STANDARD = bezier(0.2F, 0.0F, 0.0F, 1.0F);
   AssetListener_U ACCELERATE = bezier(0.3F, 0.0F, 0.8F, 0.15F);

   float apply(float var1);

   static float clamp01(float t) {
      return t < 0.0F ? 0.0F : Math.min(t, 1.0F);
   }

   private static float cube(float x) {
      return x * x * x;
   }

   static AssetListener_U bezier(float x1, float y1, float x2, float y2) {
      return t -> {
         if (t <= 0.0F) {
            return 0.0F;
         } else if (t >= 1.0F) {
            return 1.0F;
         } else {
            float s = t;

            for (int i = 0; i < 8; i++) {
               float x = bezierPoint(s, x1, x2) - t;
               if (Math.abs(x) < 1.0E-5F) {
                  return bezierPoint(s, y1, y2);
               }

               float dx = bezierSlope(s, x1, x2);
               if (Math.abs(dx) < 1.0E-6F) {
                  break;
               }

               s -= x / dx;
            }

            float lo = 0.0F;
            float hi = 1.0F;
            s = t;

            for (int i = 0; i < 24; i++) {
               float xx = bezierPoint(s, x1, x2);
               if (Math.abs(xx - t) < 1.0E-5F) {
                  break;
               }

               if (xx < t) {
                  lo = s;
               } else {
                  hi = s;
               }

               s = (lo + hi) * 0.5F;
            }

            return bezierPoint(s, y1, y2);
         }
      };
   }

   private static float bezierPoint(float s, float p1, float p2) {
      float u = 1.0F - s;
      return 3.0F * u * u * s * p1 + 3.0F * u * s * s * p2 + s * s * s;
   }

   private static float bezierSlope(float s, float p1, float p2) {
      float u = 1.0F - s;
      return 3.0F * u * u * p1 + 6.0F * u * s * (p2 - p1) + 3.0F * s * s * (1.0F - p2);
   }
}
