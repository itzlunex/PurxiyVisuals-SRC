package dev.purxiy.features.nick;

import java.util.Arrays;
import java.util.Objects;
import javax.annotation.Nullable;

final class NickISO885914 {
   static final int r;
   static final int K;
   static final int N;
   static final int P = 1;
   static final int Q = 0;
   static final NickISO885914 U;
   private final NickISO885914.e E;
   private final int p;
   private final int t;

   private NickISO885914(NickISO885914.e var1, int var2, int var3) {
      this.E = var1;
      this.p = var2;
      this.t = var3;
   }

   boolean isEmpty() {
      return this.t == 0;
   }

   int size() {
      return this.t;
   }

   int minLength() {
      return this.p;
   }

   int find(int[] var1, int[] var2, @Nullable Object[] var3, int var4, NickISO885914.l var5) {
      long var6 = 42012666535671L;
      long var8 = var6 ^ 26822381474889L;
      int var10 = (int)((var6 ^ 122635096307203L) >>> 56);
      long var11 = (var6 ^ 122635096307203L) << 8 >>> 8;
      var5.o = 0;
      if (var4 >= this.p && this.t != 0) {
         for (int var13 = 0; var13 < var4; var13++) {
            NickISO885914.e var14 = this.E.child(var2[var13]);
            if (var14 != null && M(var8, var1, var2, var3, var13)) {
               NickISO885914.v var15 = var14.r != null && B(var1, var2, var3, var4, (byte)var10, var11, var13) ? var14.r : null;
               int var16 = var13 + 1;

               for (int var17 = var13 + 1; var17 < var4; var17++) {
                  if (!NickHelper_A.ignorable(var1[var17])) {
                     var14 = var14.child(var2[var17]);
                     if (var14 == null) {
                        break;
                     }

                     if (var14.r != null && B(var1, var2, var3, var4, (byte)var10, var11, var17)) {
                        var15 = var14.r;
                        var16 = var17 + 1;
                     }
                  }
               }

               if (var15 != null) {
                  var5.add(var13, var16, var15);
                  var13 = var16 - 1;
               }
            }
         }

         return var5.o;
      } else {
         return 0;
      }
   }

   private static boolean M(long var0, int[] var2, @Nullable int[] var3, Object[] var4, int var5) {
      long var6 = var0 ^ 30799388191678L;
      boolean var8 = false;
      if (var5 != 0) {
         int var10000;
         int var10001;
         label65: {
            var10000 = var2[var5];
            if (var0 > 1L) {
               var10001 = var3[var5];
               if (var0 <= 0L) {
                  break label65;
               }

               var10000 = ((NickHelper_A.isWord(var10000, var10001)) ? 1 : 0);
            }

            if (var10000 == 0) {
               return true;
            }

            var10000 = var5;
            var10001 = 1;
         }

         int var9 = var10000 - var10001;

         while (var9 > 0) {
            var10000 = var2[var9];
            if (var0 > 0L) {
               var10000 = ((NickHelper_A.ignorable(var10000)) ? 1 : 0);
            }

            if (var0 > 1L) {
               if (var10000 == 0) {
                  break;
               }

               var9--;
               var10000 = 0;
            }

            if (var10000 != 0) {
               break;
            }
         }

         if (var0 >= 0L) {
            var10000 = var2[var9];
            var10001 = 0;
            if (var0 >= 0L) {
               if (false) {
                  return var10000 != 0;
               }

               var10001 = var3[var9];
            }

            if (NickHelper_A.isWord(var10000, var10001) && !Y(var4, var9, var6, var5)) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   private static boolean B(int[] var0, int[] var1, @Nullable Object[] var2, int var3, byte var4, long var5, int var7) {
      int[] var14 = null;
      long var10;
      int var10000;
      label97: {
         int var17;
         label101: {
            label102: {
               long var8 = (long)var4 << 56 | var5 << 8 >>> 8;
               var10 = var8 ^ 118675001084404L;
               boolean var12 = false;
               var10000 = var7;
               var17 = var3;
               if (var5 >= 1L) {
                  if (var7 == var3 - 1) {
                     return true;
                  }

                  var10000 = var0[var7];
                  if (var5 < 0L) {
                     break label102;
                  }

                  var17 = 0;
               }

               if (var17 != 0) {
                  break label97;
               }

               var17 = var1[var7];
               if (var5 < 1L) {
                  break label101;
               }

               var10000 = ((NickHelper_A.isWord(var10000, var17)) ? 1 : 0);
            }

            if (var10000 == 0) {
               return true;
            }

            var10000 = var7;
            var17 = 1;
         }

         var10000 += var17;
      }

      int var13 = var10000;

      int var18;
      label75: {
         while (true) {
            label72:
            if (var13 < var3 - 1) {
               var14 = var0;
               var18 = 0;
               if (var4 >= 0) {
                  if (false) {
                     break;
                  }

                  var18 = 0;
               }

               if (var5 < 0L) {
                  break label75;
               }

               if (var18 != 0) {
                  break;
               }

               var10000 = var0[var13];
               if (var4 >= 0) {
                  if (!NickHelper_A.ignorable(var10000)) {
                     break label72;
                  }

                  var13++;
                  var10000 = 0;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            if (var5 < 1L) {
               return true;
            }

            var14 = var0;
            break;
         }

         var18 = var13;
      }

      label107: {
         var10000 = var14[var18];
         if (var4 >= 0) {
            var18 = var1[var13];
            if (var4 < 0) {
               break label107;
            }

            var10000 = ((NickHelper_A.isWord(var10000, var18)) ? 1 : 0);
         }

         if (var10000 == 0) {
            return true;
         }

         var10000 = ((Y(var2, var7, var10, var13)) ? 1 : 0);
         var18 = 0;
      }

      if (var18 != 0) {
         return var10000 != 0;
      } else {
         return var10000 == 0;
      }
   }

   private static boolean Y(@Nullable Object[] var0, int var1, long var2, int var4) {
      boolean var5 = false;
      return var0 != null && !Objects.equals(var0[var1], var0[var4]);
   }

   static {
      long var1 = 60802250913208L;
      long[] var0 = new long[3];
      int var4 = 0;
      String var5 = "Cdv\u0081 \u00915¼¿\u009e\u008a¥ \u00915»Ô\u008d-\u001a \u00915º";
      int var6 = "Cdv\u0081 \u00915¼¿\u009e\u008a¥ \u00915»Ô\u008d-\u001a \u00915º".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var4++;
         long var10004 = (
               ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L
            )
            ^ var1;
         byte var10003 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      r = (int)var0[0];
      N = (int)var0[2];
      K = (int)var0[1];
      U = new NickISO885914.Inner_r().build();
   }

   private static final class e {
      private static final int[] x = new int[0];
      private static final NickISO885914.e[] o = new NickISO885914.e[0];
      @Nullable
      private NickISO885914.e[] C;
      private int[] z = x;
      private NickISO885914.e[] Z = o;
      private int i;
      @Nullable
      NickISO885914.v r;

      @Nullable
      NickISO885914.e child(int var1) {
         if (this.C != null && var1 < 128) {
            return this.C[var1];
         } else {
            for (int var2 = 0; var2 < this.i; var2++) {
               if (this.z[var2] == var1) {
                  return this.Z[var2];
               }
            }

            return null;
         }
      }

      NickISO885914.e childOrCreate(int var1) {
         NickISO885914.e var2 = this.child(var1);
         if (var2 != null) {
            return var2;
         } else {
            var2 = new NickISO885914.e();
            if (this.i == this.z.length) {
               int var3 = Math.max(2, this.i * 2);
               this.z = Arrays.copyOf(this.z, var3);
               this.Z = Arrays.copyOf(this.Z, var3);
            }

            this.z[this.i] = var1;
            this.Z[this.i] = var2;
            this.i++;
            if (this.C == null && this.i > 12) {
               this.C = new NickISO885914.e[128];

               for (int var5 = 0; var5 < this.i; var5++) {
                  if (this.z[var5] < 128) {
                     this.C[this.z[var5]] = this.Z[var5];
                  }
               }
            } else if (this.C != null && var1 < 128) {
               this.C[var1] = var2;
            }

            return var2;
         }
      }
   }

   static final class l {
      int[] p = new int[4];
      int[] P = new int[4];
      NickISO885914.v[] I = new NickISO885914.v[4];
      int o;

      void add(int var1, int var2, NickISO885914.v var3) {
         if (this.o == this.p.length) {
            int var4 = this.o * 2;
            this.p = Arrays.copyOf(this.p, var4);
            this.P = Arrays.copyOf(this.P, var4);
            this.I = Arrays.copyOf(this.I, var4);
         }

         this.p[this.o] = var1;
         this.P[this.o] = var2;
         this.I[this.o] = var3;
         this.o++;
      }

      void clear() {
         Arrays.fill(this.I, 0, this.o, null);
         this.o = 0;
      }
   }

   static final class Inner_r {
      private final NickISO885914.e q = new NickISO885914.e();
      private int I = Integer.MAX_VALUE;
      private int p;

      NickISO885914.Inner_r add(String var1, NickISO885914.v var2) {
         NickISO885914.e var3 = this.q;
         int var4 = 0;
         int var5 = 0;

         while (var5 < var1.length()) {
            int var6 = var1.codePointAt(var5);
            var5 += Character.charCount(var6);
            if (var4 <= 0 || !NickHelper_A.ignorable(var6)) {
               var3 = var3.childOrCreate(NickHelper_A.fold(var6));
               var4++;
            }
         }

         if (var4 == 0) {
            return this;
         } else {
            if (var3.r == null) {
               this.p++;
               this.I = Math.min(this.I, var4);
               var3.r = var2;
            } else if (var2.priority() > var3.r.priority()) {
               var3.r = var2;
            }

            return this;
         }
      }

      NickISO885914 build() {
         return new NickISO885914(this.q, this.p == 0 ? Integer.MAX_VALUE : this.I, this.p);
      }
   }

   static record v(String c, @Nullable NickISO885913 n, int b, boolean x, boolean L) {
      static NickISO885914.v of(String var0, @Nullable NickISO885913 var1, int var2) {
         return new NickISO885914.v(var0, var1, var2, var0.chars().anyMatch(Character::isUpperCase), var0.chars().anyMatch(Character::isLowerCase));
      }

      public String canonical() {
         return this.c;
      }

      @Nullable
      public NickISO885913 alias() {
         return this.n;
      }

      public int priority() {
         return this.b;
      }

      public boolean hasUpper() {
         return this.x;
      }

      public boolean hasLower() {
         return this.L;
      }
   }
}
