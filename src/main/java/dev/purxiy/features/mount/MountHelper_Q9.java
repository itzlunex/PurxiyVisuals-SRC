package dev.purxiy.features.mount;

public final class MountHelper_Q9 {
   private MountHelper_Q9.c y = MountHelper_Q9.c.F;
   private float T;
   private float G;
   private float R;
   private float s;
   private float f;
   private float E;
   private float m;
   private float z = 0.45F;

   public void summon(float var1) {
      this.y = MountHelper_Q9.c.W;
      this.T = this.G = this.f = this.E = this.m = 0.0F;
      this.R = this.s = var1;
   }

   public boolean enter(boolean var1) {
      return this.enter(var1, 0.45F);
   }

   public boolean enter(boolean var1, float var2) {
      if (this.y == MountHelper_Q9.c.W && var1) {
         this.y = MountHelper_Q9.c.E;
         this.z = Math.max(0.1F, var2);
         return true;
      } else {
         return false;
      }
   }

   public void leave() {
      if (this.y == MountHelper_Q9.c.E) {
         this.y = MountHelper_Q9.c.W;
      }
   }

   public void clear() {
      this.y = MountHelper_Q9.c.F;
      this.T = this.G = this.f = this.E = this.m = 0.0F;
   }

   public MountHelper_Q9.c state() {
      return this.y;
   }

   public boolean riding() {
      return this.y == MountHelper_Q9.c.E;
   }

   public boolean visible() {
      return this.y != MountHelper_Q9.c.F;
   }

   public void tick(float var1, float var2, float var3, boolean var4) {
      this.tick(var1, var2, var3, var4, 12.0F);
   }

   public void tick(float var1, float var2, float var3, boolean var4, float var5) {
      long var6 = 12984718576519L;
      long var8 = var6 ^ 28851534120152L;
      if (this.visible() && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         float var10 = Math.min(var1, 0.1F);
         this.m += var10;
         this.G = this.T;
         this.s = this.R;
         float var11 = this.riding() ? 1.0F : 0.0F;
         this.T = var4 ? var11 : R(this.T, var11, var8, var10 / (this.riding() ? this.z : 0.45F));
         float var12 = this.riding() && Float.isFinite(var2) ? Math.clamp(var2, 0.0F, 40.0F) : 0.0F;
         this.f = this.f + (var12 - this.f) * (1.0F - (float)Math.exp((double)(-var10 * 9.0F)));
         float var13 = this.riding() && Float.isFinite(var3) ? wrap(var3 - this.R) : 0.0F;
         float var14 = Float.isFinite(var5) ? Math.clamp(var5, 1.0F, 30.0F) : 12.0F;
         float var15 = var13 * (1.0F - (float)Math.exp((double)(-var10 * var14)));
         this.R += var15;
         this.E = this.E + (Math.clamp(var13 / 40.0F, -1.0F, 1.0F) - this.E) * (1.0F - (float)Math.exp((double)(-var10 * 8.0F)));
      }
   }

   public void tickDriving(float var1, float var2, float var3, float var4, boolean var5) {
      this.tick(var1, var2, var3, var5);
      if (this.riding() && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         if (Float.isFinite(var3)) {
            this.R = this.s + wrap(var3 - this.s);
         }

         if (Float.isFinite(var4)) {
            this.E = Math.clamp(var4, -1.0F, 1.0F);
         }
      }
   }

   public float boarding(float var1) {
      return this.G + (this.T - this.G) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float yaw(float var1) {
      return this.s + wrap(this.R - this.s) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float speed() {
      return this.f;
   }

   public float steering() {
      return this.E;
   }

   public float time(float var1) {
      return this.m + Math.clamp(var1, 0.0F, 1.0F) * 0.05F;
   }

   public static float wrap(float var0) {
      return ((var0 + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F;
   }

   private static float R(float var0, float var1, long var2, float var4) {
      boolean var5 = false;
      float var10000 = var0;
      float var10001 = var1;
      if (var2 >= 1L) {
         if (!(var0 < var1)) {
            return Math.max(var1, var0 - var4);
         }

         var10000 = var1;
         var10001 = var0 + var4;
      }

      return Math.min(var10000, var10001);
   }

   public static enum c {
      F(),
      W(),
      E;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "it.ST\r\u0006k|8Q_\u000e\u0006xw/]_\u001d";
         int var5 = "it.ST\r\u0006k|8Q_\u000e\u0006xw/]_\u001d".length();
         char var2 = 6;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 57;
                     case 1 -> 53;
                     case 2 -> 124;
                     case 3 -> 24;
                     case 4 -> 17;
                     case 5 -> 73;
                     default -> 78;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }
}
