package dev.purxiy.features.nick;

import java.util.Arrays;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5481;
import javax.annotation.Nullable;

public final class NickHelper_Q {
   private final int[] y;
   private final int[] e;
   private final int[] a;
   private final NickISO88591[] j;

   private NickHelper_Q(int[] var1, int[] var2, int[] var3, NickISO88591[] var4) {
      this.y = var1;
      this.e = var2;
      this.a = var3;
      this.j = var4;
   }

   @Nullable
   public static NickHelper_Q of(String var0, @Nullable String var1) {
      NickISO885914 var2 = NickPlayer.table();
      if (var2 == null) {
         return null;
      } else {
         String var3 = var1 == null ? var0 : var0 + var1;
         NickISO885912 var4 = NickISO885912.acquire();

         Object var13;
         try {
            int var5 = 0;

            while (var5 < var3.length()) {
               int var6 = var3.codePointAt(var5);
               var4.add(var5, var6, null, null);
               var5 += Character.charCount(var6);
            }

            if (var4.run(var2)) {
               int[] var14 = new int[var3.length()];
               int[] var15 = new int[var3.length()];
               int var7 = 0;

               for (int var8 = 0; var8 < var4.D; var8++) {
                  int var9 = var4.W[var8];
                  var14[var9] = var7;

                  while (var7 < var4.U && var4.q[var7] == var8) {
                     var7++;
                  }

                  var15[var9] = var7;
               }

               return new NickHelper_Q(var14, var15, Arrays.copyOf(var4.A, var4.U), Arrays.copyOf(var4.K, var4.U));
            }

            var13 = null;
         } finally {
            var4.release();
         }

         return (NickHelper_Q)var13;
      }
   }

   public class_5481 segment(class_5481 var1, int var2) {
      return new NickHelper_Q.f(this, var1, var2);
   }

   public class_5481 segment(String var1, int var2) {
      return this.segment(class_5481.method_30747(var1, class_2583.field_24360), var2);
   }

   private static record f(NickHelper_Q s, class_5481 K, int c) implements class_5481, NickListener_S.u {
      public boolean accept(class_5224 var1) {
         boolean var11 = false;
         NickHelper_Q var2 = this.s;
         int[] var3 = new int[]{this.c};
         int[] var4 = new int[]{0};
         return this.K.accept((var4x, var5, var6) -> {
            int var8 = var3[0];
            boolean var7 = false;
            var3[0] += Character.charCount(var6);
            int var10000 = var8;
            if (!var7) {
               label45:
               if (var8 >= 0) {
                  var10000 = var8;
                  if (!var7) {
                     if (var8 >= var2.y.length) {
                        break label45;
                     }

                     var10000 = var2.y[var8];
                  }

                  int var9 = var10000;

                  boolean _l_var11;
                  while (true) {
                     if (var9 < var2.e[var8]) {
                        _l_var11 = var1.accept((int)(var4[0]++), NickListener_S.paint(var5, var2.j[var9]), var2.a[var9]);
                        if (var7) {
                           break;
                        }

                        if (var7) {
                           // hoisted var11
                        }

                        if (!_l_var11) {
                           return false;
                        }

                        var9++;
                        if (!var7) {
                           continue;
                        }
                     }

                     _l_var11 = true;
                     break;
                  }

                  // hoisted var11
               }

               var10000 = ((var1.accept((int)(var4[0]++), var5, var6)) ? 1 : 0);
            }

            return var10000 != 0;
         });
      }

      public NickHelper_Q mask() {
         return this.s;
      }

      public class_5481 formatted() {
         return this.K;
      }

      public int offset() {
         return this.c;
      }
   }
}
