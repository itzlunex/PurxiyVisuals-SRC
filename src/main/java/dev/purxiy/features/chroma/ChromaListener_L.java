package dev.purxiy.features.chroma;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import java.util.Arrays;
import javax.annotation.Nullable;

public final class ChromaListener_L {
   public static final int X;
   public static final int j;
   static final int I;
   public static final int t;
   public static final int G;
   public static final int E;
   public static final float p = 4.0F;
   static final int L;
   private final Long2ObjectMap<byte[]> V = new Long2ObjectOpenHashMap();
   private final LongLinkedOpenHashSet K = new LongLinkedOpenHashSet();
   private int k = Integer.MIN_VALUE;
   private int g = Integer.MIN_VALUE;
   private final LongArrayList T = new LongArrayList();
   private int x;
   private int Z = 1;
   public static int m;
   private static final long[] a;
   private static final Integer[] b;

   public static int expiry(int var0) {
      return Math.floorMod(var0, 65534) + 1;
   }

   public static int remaining(int var0, int var1) {
      if (var0 == 0) {
         return Integer.MIN_VALUE;
      } else if (var0 == 65535) {
         return Integer.MAX_VALUE;
      } else {
         int var2 = Math.floorMod(var0 - 1 - var1, 65534);
         return var2 > 32767 ? var2 - 65534 : var2;
      }
   }

   public static int height(double var0) {
      return Math.clamp(Math.round((var0 + 64.0) / 1.5), 0, 255);
   }

   public static float heightOf(int var0) {
      return (float)var0 * 1.5F - 64.0F;
   }

   public static float band(float var0) {
      return var0 > 0.0F ? 1.0F - B(9.0F, 18.0F, var0) : 1.0F - B(4.0F, 10.0F, -var0);
   }

   public static float time(int var0, int var1) {
      if (var0 == Integer.MIN_VALUE) {
         return 0.0F;
      } else {
         return var0 == Integer.MAX_VALUE ? 1.0F : Math.clamp((float)var0 / (float)Math.max(var1, 1), 0.0F, 1.0F);
      }
   }

   static long key(int var0, int var1) {
      return (long)var0 << 32 | (long)var1 & 4294967295L;
   }

   static int keyX(long var0) {
      return (int)(var0 >> 32);
   }

   static int keyZ(long var0) {
      return (int)var0;
   }

   public void paint(double var1, double var3, double var5, float var7, int var8, int var9) {
      long var10 = 71826099496423L;
      long var12 = var10 ^ 110498893460532L;
      if (!(var7 <= 0.0F)) {
         int var14 = height(var3);
         float var15 = var7 + 2.0F;
         int var16 = (int)Math.floor(var1 - (double)var15);
         int var17 = (int)Math.floor(var1 + (double)var15);
         int var18 = (int)Math.floor(var5 - (double)var15);
         int var19 = (int)Math.floor(var5 + (double)var15);

         for (int var20 = var18; var20 <= var19; var20++) {
            for (int var21 = var16; var21 <= var17; var21++) {
               double var22 = (double)var21 + 0.5 - var1;
               double var24 = (double)var20 + 0.5 - var5;
               float var26 = (float)Math.sqrt(var22 * var22 + var24 * var24);
               float var27 = strength(var7, var26);
               if (!(var27 <= 0.0F)) {
                  float var28 = Math.min(var26 / var15, 1.0F);
                  int var29 = var9 <= 0 ? '\uffff' : expiry(var8 + Math.round((float)var9 * (1.0F - 0.4F * var28 * var28)));
                  this.e(var21, var20, var12, Math.round(var27 * 255.0F), var29, var14, var8);
               }
            }
         }
      }
   }

   public static float strength(float var0, float var1) {
      return Math.clamp((var0 - var1) / 4.0F + 0.5F, 0.0F, 1.0F);
   }

   private void e(int var1, int var2, long var3, int var5, int var6, int var7, int var8) {
      int var30 = 0;
      long var9 = var3 ^ 106799904940499L;
      int var11 = (int)((var3 ^ 93995956038552L) >>> 32);
      long var12 = (var3 ^ 93995956038552L) << 32 >>> 32;
      byte[] var15 = this.G(var1 >> 5, var2 >> 5, true, var9);
      short var10001 = 13019;
      long var10002 = 7595114039231973196L ^ var3;
      int var10000 = (var2 & 31) << 5;
      short var31 = 13993;
      long var10003 = 1714058246161859381L ^ var3;
      int var16 = (var10000 | var1 & 31) << 2;
      int var23 = var15[var16];
      short var32 = 10516;
      var10003 = 5989376046653480079L ^ var3;
      var23 &= 255;
      short var33 = 28724;
      var10003 = 7839675786183755178L ^ var3;
      var23 <<= 8;
      byte var34 = var15[var16 + 1];
      short var40 = 5877;
      long var10004 = 5373775045358789485L ^ var3;
      int var17 = var23 | var34 & 255;
      byte var14 = 0;
      int var18 = remaining(var17, var8);
      if (var14 == 0) {
         label71: {
            var10000 = var18;
            if (var3 >= 0L) {
               if (var18 <= 0) {
                  break label71;
               }

               byte var21 = var15[var16 + 3];
               short var26 = 5877;
               var10002 = 5373775045358789485L ^ var3;
               var10000 = Math.round((float)(var21 & 255) * time(var18, this.Z));
            }

            int var19 = var10000;
            var10000 = var19;
            int var27 = var14;
            if (var3 > 1L) {
               if (var14 == 0) {
                  label61: {
                     var27 = var5;
                     if (var3 >= 0L) {
                        if (var19 <= var5) {
                           break label61;
                        }

                        var5 = var19;
                        var10000 = var15[var16 + 2];
                        short var29 = 5877;
                        var10002 = 5373775045358789485L ^ var3;
                        var27 = 255;
                     }

                     var7 = var10000 & var27;
                  }

                  var10000 = var17;
               }

               var27 = var14;
            }

            label53: {
               label52: {
                  label73: {
                     label74: {
                        if (var3 >= 1L) {
                           if (var27 != 0) {
                              break label53;
                           }

                           var30 = 16285;
                           if (var3 <= 1L) {
                              break label74;
                           }

                           var10002 = 1658248219987020316L ^ var3;
                           var27 = 65535;
                        }

                        if (var10000 == var27) {
                           break label52;
                        }

                        var10000 = var6;
                        if (var3 < 1L) {
                           break label73;
                        }

                        var30 = var14;
                     }

                     if (var30 != 0) {
                        break label53;
                     }

                     var10000 = remaining(var10000, var8);
                  }

                  if (var10000 >= var18) {
                     break label71;
                  }
               }

               var10000 = var17;
            }

            var6 = var10000;
         }

         short var41 = 7414;
         var10004 = 2676534528203762025L ^ var3;
         var15[var16] = (byte)(var6 >> 8);
         var15[var16 + 1] = (byte)var6;
         var15[var16 + 2] = (byte)var7;
         var15[var16 + 3] = (byte)var5;
         this.d(var11, var12, var1 >> 5, var2 >> 5);
      }
   }

   public void setFade(int var1) {
      this.Z = Math.max(var1, 1);
   }

   public int fade() {
      return this.Z;
   }

   public float colour(int var1, int var2, double var3, int var5) {
      long var6 = 49820737555445L;
      long var8 = var6 ^ 115729359158261L;
      byte[] var10 = this.G(var1 >> 5, var2 >> 5, false, var8);
      if (var10 == null) {
         return 0.0F;
      } else {
         int var11 = ((var2 & 31) << 5 | var1 & 31) << 2;
         int var12 = (var10[var11] & 255) << 8 | var10[var11 + 1] & 255;
         float var13 = (float)(var10[var11 + 3] & 255) / 255.0F;
         return var13 * time(remaining(var12, var5), this.Z) * band((float)(var3 - (double)heightOf(var10[var11 + 2] & 255)));
      }
   }

   @Nullable
   private byte[] G(int var1, int var2, boolean var3, long var4) {
      long var7 = key(var1, var2);
      boolean var6 = false;
      byte[] var9 = (byte[])this.V.get(var7);
      byte[] var10000 = var9;
      if (!var6) {
         label17:
         if (var9 == null) {
            short var10 = ((var3) ? (short)1 : (short)0);
            if (!var6) {
               if (!var3) {
                  break label17;
               }

               short var11 = 6520;
               long var10001 = 1867788713892171055L ^ var4;
               var10 = 4096;
            }

            var9 = new byte[var10];
            this.V.put(var7, var9);
         }

         var10000 = var9;
      }

      return var10000;
   }

   private void d(int var1, long var2, int var4, int var5) {
      long var6 = (long)var1 << 32 | var2 << 32 >>> 32;
      long var8 = var6 ^ 130423953909784L;
      boolean var10 = false;
      if (this.l(var4, var5, var8)) {
         this.K.add(key(var4, var5));
      }
   }

   private boolean l(int var1, int var2, long var3) {
      boolean var5 = false;
      int var10000 = this.k;
      int var10001 = 0;
      if (var3 >= 0L) {
         if (true) {
            short var6 = 25919;
            long var10002 = 7271336523375530790L ^ var3;
            if (this.k == Integer.MIN_VALUE) {
               return false;
            }

            var10000 = var1;
         }

         var10001 = 0;
      }

      label67: {
         if (var3 >= 0L) {
            if (var10001 != 0) {
               break label67;
            }

            var10001 = this.k;
         }

         if (var10000 < var10001) {
            return false;
         }

         var10000 = var1;
      }

      ChromaListener_L var7 = this;
      short var10 = 0;
      if (var3 > 0L) {
         if (true) {
            var10 = 18630;
            long var10003 = 3446750559622594261L ^ var3;
            if (var10000 >= this.k + 16) {
               return false;
            }

            var10000 = var2;
            var7 = this;
         }

         var10 = 0;
      }

      if ((var10 == 0)) {
         var10001 = var7.g;
         if (var3 > 1L) {
            if (var10000 < var7.g) {
               return false;
            }

            var10000 = var2;
            var10001 = 0;
         }

         if (var10001 != 0) {
            return var10000 != 0;
         }

         var7 = this;
      }

      var10 = 25191;
      long var13 = 392861812442879094L ^ var3;
      return (var10000 < var7.g + 16 );
   }

   public void follow(double var1, double var3) {
      int var5 = Math.floorDiv((int)Math.floor(var1), 32) - 8;
      int var6 = Math.floorDiv((int)Math.floor(var3), 32) - 8;
      if (var5 != this.k || var6 != this.g) {
         int var7 = this.k;
         int var8 = this.g;
         this.k = var5;
         this.g = var6;

         for (int var9 = var6; var9 < var6 + 16; var9++) {
            for (int var10 = var5; var10 < var5 + 16; var10++) {
               boolean var11 = var7 != Integer.MIN_VALUE && var10 >= var7 && var10 < var7 + 16 && var9 >= var8 && var9 < var8 + 16;
               if (!var11) {
                  this.K.add(key(var10, var9));
               }
            }
         }
      }
   }

   public void resend() {
      if (this.k != Integer.MIN_VALUE) {
         for (int var1 = this.g; var1 < this.g + 16; var1++) {
            for (int var2 = this.k; var2 < this.k + 16; var2++) {
               this.K.add(key(var2, var1));
            }
         }
      }
   }

   public int windowX() {
      return this.k == Integer.MIN_VALUE ? Integer.MIN_VALUE : this.k * 32;
   }

   public int windowZ() {
      return this.g == Integer.MIN_VALUE ? Integer.MIN_VALUE : this.g * 32;
   }

   public boolean synced() {
      return this.k != Integer.MIN_VALUE && this.K.isEmpty();
   }

   public int upload(ChromaListener_L.y var1, int var2) {
      long var3 = 85823743457498L;
      long var5 = var3 ^ 79994322872969L;
      int var7 = 0;

      while (!this.K.isEmpty() && var7 < var2) {
         long var8 = this.K.removeFirstLong();
         int var10 = keyX(var8);
         int var11 = keyZ(var8);
         if (this.l(var10, var11, var5)) {
            var1.write(var10 * 32 & 511, var11 * 32 & 511, (byte[])this.V.get(var8));
            var7++;
         }
      }

      return var7;
   }

   public void sweep(int var1, int var2, int var3, double var4, double var6) {
      long var8 = 91423448991315L;
      int var10 = (int)((var8 ^ 38997695790104L) >>> 32);
      long var11 = (var8 ^ 38997695790104L) << 32 >>> 32;
      long var13 = var8 ^ 58323969181688L;
      if (this.x >= this.T.size()) {
         this.T.clear();
         this.T.addAll(this.V.keySet());
         this.x = 0;
         if (this.V.size() > 6000) {
            this.o(var13, var4, var6);
         }
      }

      int var15 = var2 <= 0 ? Integer.MAX_VALUE : var2;

      for (int var16 = 0; var16 < var3 && this.x < this.T.size(); var16++) {
         long var17 = this.T.getLong(this.x++);
         byte[] var19 = (byte[])this.V.get(var17);
         if (var19 != null) {
            boolean var20 = false;
            boolean var21 = false;

            for (int var22 = 0; var22 < var19.length; var22 += 4) {
               int var23 = (var19[var22] & 255) << 8 | var19[var22 + 1] & 255;
               if (var23 != 0) {
                  int var24 = remaining(var23, var1);
                  if (var24 <= 0) {
                     var19[var22] = var19[var22 + 1] = var19[var22 + 2] = var19[var22 + 3] = 0;
                     var20 = true;
                  } else {
                     if (var24 > var15) {
                        int var25 = expiry(var1 + var15);
                        var19[var22] = (byte)(var25 >> 8);
                        var19[var22 + 1] = (byte)var25;
                        var20 = true;
                     }

                     var21 = true;
                  }
               }
            }

            int var26 = keyX(var17);
            int var27 = keyZ(var17);
            if (!var21) {
               this.V.remove(var17);
               var20 = true;
            }

            if (var20) {
               this.d(var10, var11, var26, var27);
            }
         }
      }
   }
   private void o(long var1, double var3, double var5) {
      long[] var25 = null;
      ChromaListener_L var27 = null;
      int var7 = (int)((var1 ^ 24722917751776L) >>> 32);
      long var8 = (var1 ^ 24722917751776L) << 32 >>> 32;
      int var10000 = (int)Math.floor(var3);
      int var10001 = 6844;
      long var10002 = 9022549857445953364L ^ var1;
      int var11 = Math.floorDiv(var10000, 32);
      var10000 = (int)Math.floor(var5);
      var10001 = (short)11639;
      var10002 = 2712459431361349781L ^ var1;
      int var12 = Math.floorDiv(var10000, 32);
      long[] var13 = this.V.keySet().toLongArray();
      byte var10 = 0;
      long[] var14 = new long[var13.length];
      int var15 = 0;

      label82:
      while (true) {
         long[] var24;
         if (var15 < var13.length) {
            var24 = var13;
         } else {
            var24 = var14;
            if (var1 > 1L) {
               var25 = (long[])var14.clone();
               break;
            }
         }

         do {
            long var16 = (long)(keyX(var24[var15]) - var11);
            var25 = var13;
            var10001 = var10;
            if (var1 >= 0L) {
               if (var10 != 0) {
                  break label82;
               }

               var10001 = var15;
            }

            long var18 = (long)(keyZ(var13[var10001]) - var12);
            var14[var15] = var16 * var16 + var18 * var18;
            var15++;
            if (var10 == 0) {
               continue label82;
            }

            var24 = var14;
         } while (var1 <= 1L);

         var25 = (long[])var14.clone();
         break;
      }

      long[] var20 = var25;
      Arrays.sort(var20);
      int var30 = 10902;
      var10002 = 1246296487602491259L ^ var1;
      long var21 = var20[4500];
      int var22 = 0;

      while (true) {
         label63:
         if (var22 < var13.length) {
            if (var10 != 0) {
               return;
            }

            label88: {
               var30 = var10;
               if (var1 > 1L) {
                  if (var10 != 0) {
                     var27 = this;
                     break label88;
                  }

                  var30 = var22;
               }

               long var34;
               var10000 = (var34 = var14[var30] - var21) == 0L ? 0 : (var34 < 0L ? -1 : 1);
               if (var1 < 0L) {
                  if (var10000 == 0) {
                     continue;
                  }
                  break label63;
               }

               if (var10000 <= 0) {
                  var22++;
                  if (var10 == 0) {
                     continue;
                  }
                  break label63;
               }

               this.V.remove(var13[var22]);
               var27 = this;
            }

            var27.d(var7, var8, keyX(var13[var22]), keyZ(var13[var22]));
            var22++;
            if (var10 == 0) {
               continue;
            }
         }

         do {
            this.T.clear();
            if (var1 >= 1L) {
               this.T.addAll(this.V.keySet());
               return;
            }

            this.d(var7, var8, keyX(var13[var22]), keyZ(var13[var22]));
            var22++;
         } while (var10 == 0);
      }
   }

   public void clear() {
      this.V.clear();
      this.K.clear();
      this.T.clear();
      this.x = 0;
      this.k = this.g = Integer.MIN_VALUE;
   }

   public int regionCount() {
      return this.V.size();
   }

   private static float B(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      long var0 = 65477162254235L;
      long[] var6 = new long[21];
      int var3 = 0;
      String var4 = "9+£%\u0016ê\u0081D¼´.êú\ty®Øò\u0091üìwï4\bÇÕ®\u001dÞÓ\rÎ\u0095^\u000etÏëeÔý?\u000eÇæ ßDZ\u001b]Ï½°y\u009c¸\u0099W¡\u0091©\u001bðËÜÉiè\u008dÚ¤\u0093ã\u009c$o~î»\u0089s¾êH6\u0085\u008bK\u0084¦Ç\u009328S\u0001ç2v^-b¯¼éýZ\u009díéèðXã\u0095&kê¤>ÁÞ67\u0087)\u0086Z\u00038\u007f¯\u009eºüsÇ\u008e¥P[«y)!«ûAAÎ";
      int var5 = "9+£%\u0016ê\u0081D¼´.êú\ty®Øò\u0091üìwï4\bÇÕ®\u001dÞÓ\rÎ\u0095^\u000etÏëeÔý?\u000eÇæ ßDZ\u001b]Ï½°y\u009c¸\u0099W¡\u0091©\u001bðËÜÉiè\u008dÚ¤\u0093ã\u009c$o~î»\u0089s¾êH6\u0085\u008bK\u0084¦Ç\u009328S\u0001ç2v^-b¯¼éýZ\u009díéèðXã\u0095&kê¤>ÁÞ67\u0087)\u0086Z\u00038\u007f¯\u009eºüsÇ\u008e¥P[«y)!«ûAAÎ"
         .length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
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
            long var27 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var27;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[21];
                     short var9 = 23076;
                     j = 32;
                     short var10 = 28849;
                     t = 8;
                     short var11 = 15575;
                     L = 6000;
                     short var12 = 2499;
                     G = 65535;
                     short var13 = 23147;
                     X = 512;
                     short var14 = 29950;
                     I = 16;
                     short var15 = 31372;
                     E = 65534;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var27;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "VüÀødùC \u0016>~výó\u0012´";
                  var5 = "VüÀødùC \u0016>~výó\u0012´".length();
                  var2 = 0;
            }

            int var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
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

   @FunctionalInterface
   public interface y {
      void write(int var1, int var2, @Nullable byte[] var3);
   }
}
