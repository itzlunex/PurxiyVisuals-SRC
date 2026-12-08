package dev.purxiy.features.mount;

public final class MountHelper_QF {
   private float[] H;
   private float[] G;
   private Object s;
   private double z;
   private double o;
   private double b;
   private long X;
   private long U;
   private long C;
   private float d;
   private float k;
   private static final long a;

   public MountHelper_QF.t sample(boolean var1, Object var2, long var3, float[] var5, float[] var6, double var7, double var9, double var11) {
      long var13 = 92089401573973L;
      long var15 = var13 ^ 52162550790703L;
      if (var1) {
         this.C++;
         return null;
      } else {
         boolean var17 = this.s == var2 && this.H != null && var3 >= this.X && var3 - this.X < 500000000L;
         MountHelper_QF.t var18 = new MountHelper_QF.t(
            var17 ? this.H : (float[])var5.clone(),
            var17 ? this.G : (float[])var6.clone(),
            var17 ? (float)(var7 - this.z) : 0.0F,
            var17 ? (float)(var9 - this.o) : 0.0F,
            var17 ? (float)(var11 - this.b) : 0.0F
         );
         this.d = u(var15, var18.k, var5);
         this.k = u(var15, var18.G, var6);
         this.H = (float[])var5.clone();
         this.G = (float[])var6.clone();
         this.s = var2;
         this.X = var3;
         this.z = var7;
         this.o = var9;
         this.b = var11;
         this.U++;
         return var18;
      }
   }

   public void skip() {
      this.C++;
   }

   public void reset() {
      this.H = this.G = null;
      this.s = null;
      this.X = 0L;
      this.d = this.k = 0.0F;
   }

   public long accepted() {
      return this.U;
   }

   public long skipped() {
      return this.C;
   }

   public float lastViewChange() {
      return this.d;
   }

   public float lastProjectionChange() {
      return this.k;
   }
   private static float u(long var0, float[] var2, float[] var3) {
      float var5 = 0.0F;
      int var6 = 0;
      boolean var4 = false;

      float var10000;
      label28:
      while (true) {
         if (var6 < (int)a) {
            var10000 = var5;
            if (var0 > 1L) {
               if (var4) {
                  break;
               }

               var10000 = Math.max(var5, Math.abs(var2[var6] - var3[var6]));
            }

            var5 = var10000;
            var6++;
            if (!var4) {
               continue;
            }
         }

         while (var0 < 0L) {
            var6++;
            if (!var4) {
               continue label28;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   static {
      long var0 = 78589899799795L;
      long var10002 = 4299884024824823011L ^ var0;
      byte var10001 = -1;
      a = var10002;
   }

   public static record t(float[] k, float[] G, float C, float j, float h) {
      public float[] view() {
         return this.k;
      }

      public float[] projection() {
         return this.G;
      }

      public float dx() {
         return this.C;
      }

      public float dy() {
         return this.j;
      }

      public float dz() {
         return this.h;
      }
   }
}
