package dev.purxiy.core.input;

import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_7833;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class InputHelper_B {
   public static final float MAX = (float)Math.toRadians(140.0);
   private static final float EPSILON = 0.001F;
   @Nullable
   private static Object owner;
   private static boolean active;
   private static float joint;
   private static float centreZ;
   private static float side;
   private static float cos;
   private static float sin;
   private static float tanHalf;
   private static final float[] A = new float[40];
   private static final float[] B = new float[40];
   private static final float[] P = new float[3];
   private static final float[] N = new float[3];
   private static final Vector3f NORMAL = new Vector3f();
   private static final Vector3f POSITION = new Vector3f();

   private InputHelper_B() {
   }

   public static boolean active() {
      return active;
   }

   public static void begin(Object part, List<class_628> cubes, float angle, float direction) {
      if (!cubes.isEmpty() && !(angle <= 0.001F)) {
         class_628 cube = cubes.get(0);
         joint = (cube.field_3644 + cube.field_3647) / 2.0F;
         centreZ = (cube.field_3643 + cube.field_3646) / 2.0F;
         float a = Math.min(MAX, angle);
         side = direction < 0.0F ? -1.0F : 1.0F;
         cos = (float)Math.cos((double)a);
         sin = (float)Math.sin((double)a);
         tanHalf = (float)Math.tan((double)(a / 2.0F));
         owner = part;
         active = true;
      }
   }

   public static void retarget(float y) {
      if (active) {
         joint = y;
      }
   }

   public static void end(Object part) {
      if (owner == part) {
         owner = null;
         active = false;
      }
   }

   public static void reset() {
      owner = null;
      active = false;
   }

   public static void map(float x, float y, float z, float[] out) {
      float u = (z - centreZ) * side;
      float v = y - joint;
      float m = -u * tanHalf;
      float nu = u;
      float nv;
      if (Math.abs(v) < 0.001F) {
         nv = m;
      } else if (v < 0.0F) {
         nv = v > m ? m : v;
      } else if (v < -m) {
         nv = m;
      } else {
         nu = u * cos + v * sin;
         nv = -u * sin + v * cos;
      }

      out[0] = x;
      out[1] = joint + nv;
      out[2] = centreZ + nu * side;
   }

   public static boolean lower(float y) {
      return y > joint + 0.001F;
   }

   public static void turnNormal(float nx, float ny, float nz, float[] out) {
      float nu = nz * side;
      float ru = nu * cos + ny * sin;
      float rv = -nu * sin + ny * cos;
      out[0] = nx;
      out[1] = rv;
      out[2] = ru * side;
   }

   public static void compile(List<class_628> cubes, class_4665 pose, class_4588 out, int light, int overlay, int color) {
      Matrix4f matrix = pose.method_23761();

      for (class_628 cube : cubes) {
         for (class_593 polygon : cube.field_3649) {
            class_618[] vs = polygon.comp_3184();
            int n = vs.length;
            float min = Float.MAX_VALUE;
            float max = -Float.MAX_VALUE;

            for (int i = 0; i < n; i++) {
               class_618 v = vs[i];
               A[i * 5] = v.comp_4804();
               A[i * 5 + 1] = v.comp_4805();
               A[i * 5 + 2] = v.comp_4806();
               A[i * 5 + 3] = v.comp_3187();
               A[i * 5 + 4] = v.comp_3188();
               min = Math.min(min, v.comp_4805());
               max = Math.max(max, v.comp_4805());
            }

            float nx = polygon.comp_3185().x();
            float ny = polygon.comp_3185().y();
            float nz = polygon.comp_3185().z();
            if (min < joint - 0.001F && max > joint + 0.001F) {
               int upper = clip(A, n, B, true);
               emit(B, upper, false, nx, ny, nz, matrix, pose, out, light, overlay, color);
               int lower = clip(A, n, B, false);
               emit(B, lower, true, nx, ny, nz, matrix, pose, out, light, overlay, color);
            } else {
               emit(A, n, lower((min + max) / 2.0F), nx, ny, nz, matrix, pose, out, light, overlay, color);
            }
         }
      }
   }

   private static int clip(float[] in, int n, float[] out, boolean above) {
      int count = 0;

      for (int i = 0; i < n; i++) {
         int j = (i + 1) % n;
         float yi = in[i * 5 + 1] - joint;
         float yj = in[j * 5 + 1] - joint;
         boolean ini = above ? yi <= 0.001F : yi >= -0.001F;
         boolean inj = above ? yj <= 0.001F : yj >= -0.001F;
         if (ini) {
            System.arraycopy(in, i * 5, out, count * 5, 5);
            count++;
         }

         if (ini != inj && Math.abs(yi - yj) > 0.001F) {
            float t = yi / (yi - yj);

            for (int k = 0; k < 5; k++) {
               out[count * 5 + k] = in[i * 5 + k] + (in[j * 5 + k] - in[i * 5 + k]) * t;
            }

            out[count * 5 + 1] = joint;
            count++;
         }
      }

      return count;
   }

   private static void emit(
      float[] vs, int n, boolean lowerHalf, float nx, float ny, float nz, Matrix4f matrix, class_4665 pose, class_4588 out, int light, int overlay, int color
   ) {
      if (n >= 3) {
         if (lowerHalf) {
            turnNormal(nx, ny, nz, N);
            pose.method_56820(N[0], N[1], N[2], NORMAL);
         } else {
            pose.method_56820(nx, ny, nz, NORMAL);
         }

         float tx = NORMAL.x();
         float ty = NORMAL.y();
         float tz = NORMAL.z();

         for (int k = 0; k < 4; k++) {
            int i = Math.min(k, n - 1);
            map(vs[i * 5], vs[i * 5 + 1], vs[i * 5 + 2], P);
            matrix.transformPosition(P[0] / 16.0F, P[1] / 16.0F, P[2] / 16.0F, POSITION);
            out.method_23919(POSITION.x(), POSITION.y(), POSITION.z(), color, vs[i * 5 + 3], vs[i * 5 + 4], overlay, light, tx, ty, tz);
         }
      }
   }

   public static void hand(class_630 arm, List<class_628> cubes, class_4587 poseStack) {
      InputListener_Q bend = (InputListener_Q)(Object)arm;
      float angle = Math.min(MAX, bend.purxiy$bend());
      if (!(angle <= 0.001F) && !cubes.isEmpty()) {
         class_628 cube = cubes.get(0);
         float y = (cube.field_3644 + cube.field_3647) / 2.0F / 16.0F;
         float z = (cube.field_3643 + cube.field_3646) / 2.0F / 16.0F;
         float direction = bend.purxiy$bendDirection() < 0.0F ? -1.0F : 1.0F;
         poseStack.method_46416(0.0F, y, z);
         poseStack.method_22907(class_7833.field_40714.rotation(direction * angle));
         poseStack.method_46416(0.0F, -y, -z);
      }
   }
}
