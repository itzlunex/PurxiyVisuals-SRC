package dev.purxiy.features.knife;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class KnifeISO885912 {
   public static final int Y = 0;
   public static final int E = 1;
   public static final int D;
   public static final int F;
   public static final int S;
   public static final int J;
   public static final int e;
   public static final int n;
   public static final int m;
   public final float[] R = new float[8];

   public KnifeISO885912() {
      this.R[6] = 1.0F;
   }

   public KnifeISO885912 set(KnifeISO885912 var1) {
      System.arraycopy(var1.R, 0, this.R, 0, 8);
      return this;
   }

   public KnifeISO885912 set(float[] var1) {
      System.arraycopy(var1, 0, this.R, 0, 8);
      return this;
   }

   public float x() {
      return this.R[0];
   }

   public float y() {
      return this.R[1];
   }

   public float z() {
      return this.R[2];
   }

   public float left() {
      return Math.clamp(this.R[6], 0.0F, 1.0F);
   }

   public KnifeISO885912 lerp(KnifeISO885912 var1, float var2) {
      for (int var3 = 0; var3 < 8; var3++) {
         this.R[var3] = this.R[var3] + (var1.R[var3] - this.R[var3]) * var2;
      }

      return this;
   }

   public KnifeISO885912 add(KnifeISO885912 var1, float var2) {
      for (int var3 = 0; var3 < 8; var3++) {
         this.R[var3] = this.R[var3] + var1.R[var3] * var2;
      }

      return this;
   }

   public Vector3f position(Vector3f var1) {
      return var1.set(this.R[0], this.R[1], this.R[2]);
   }

   public Quaternionf rotation(Quaternionf var1) {
      return rotation(this.R[3], this.R[4], this.R[5], var1);
   }

   public static Quaternionf rotation(float var0, float var1, float var2, Quaternionf var3) {
      return var3.rotationZ(rad(var0)).rotateX(rad(-var1)).rotateY(rad(var2));
   }

   public static void angles(Quaternionf var0, float var1, float var2, float[] var3) {
      Vector3f var4 = var0.transform(new Vector3f(0.0F, 1.0F, 0.0F));
      float var5 = (float)Math.toDegrees(Math.asin((double)Math.clamp(-var4.z, -1.0F, 1.0F)));
      float var6 = Math.abs(var4.x) + Math.abs(var4.y) < 1.0E-4F ? var1 : (float)Math.toDegrees(Math.atan2((double)(-var4.x), (double)var4.y));
      Quaternionf var7 = rotation(var6, var5, 0.0F, new Quaternionf()).invert();
      Vector3f var8 = var7.mul(var0, new Quaternionf()).transform(new Vector3f(1.0F, 0.0F, 0.0F));
      float var9 = (float)Math.toDegrees(Math.atan2((double)(-var8.z), (double)var8.x));
      var3[3] = var6 + 360.0F * (float)Math.round((var1 - var6) / 360.0F);
      var3[4] = var5;
      var3[5] = var9 + 360.0F * (float)Math.round((var2 - var9) / 360.0F);
   }

   static float rad(float var0) {
      return var0 * (float) Math.PI / 180.0F;
   }

   static {
      long var1 = 48951413368753L;
      long[] var0 = new long[7];
      int var4 = 0;
      String var5 = "iÐS¿c\u009aç¹Wò\u0092¼c\u009açµÔ\u0088÷Åc\u009aç³eÃ åc\u009aç·\u0095Ñ°Qc\u009aç¶";
      int var6 = "iÐS¿c\u009aç¹Wò\u0092¼c\u009açµÔ\u0088÷Åc\u009aç³eÃ åc\u009aç·\u0095Ñ°Qc\u009aç¶".length();
      int var3 = 0;

      label20:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var0;
         var10001 = var4++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var1;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var3 >= var6) {
                     F = (int)var0[6];
                     J = (int)var0[5];
                     m = (int)var0[0];
                     D = (int)var0[2];
                     n = (int)var0[4];
                     S = (int)var0[1];
                     e = (int)var0[3];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var3 < var6) {
                     continue label20;
                  }

                  var5 = "*'\u009d\u001fc\u009aç´\u0089*m\u001cc\u009aç²";
                  var6 = "*'\u009d\u001fc\u009aç´\u0089*m\u001cc\u009aç²".length();
                  var3 = 0;
            }

            int var10 = var3;
            var3 += 8;
            var7 = var5.substring(var10, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var0;
            var10001 = var4++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }
}
