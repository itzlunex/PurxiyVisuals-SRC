package dev.purxiy.features.nick;

import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.class_2583;
import net.minecraft.class_5223;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5225.class_5231;
import net.minecraft.class_5348.class_5245;
import net.minecraft.class_5348.class_5246;
import javax.annotation.Nullable;

public final class NickListener_S {
   public static int p;

   private NickListener_S() {
   }

   public static class_5481 sequence(class_5481 var0) {
      return (class_5481)(!(var0 instanceof MixinListener_F.u) && var0 != class_5481.field_26385 && NickPlayer.active() ? new NickListener_S.t(var0) : var0);
   }

   public static class_5348 text(class_5348 var0) {
      if (var0 instanceof MixinListener_F.u) {
         return var0;
      } else {
         NickISO885914 var1 = NickPlayer.table();
         if (var1 == null) {
            return var0;
         } else {
            NickISO885912 var2 = dev.purxiy.features.nick.NickISO885912.acquire();

            class_5348 var3;
            try {
               class_5223.method_27476(var0, class_2583.field_24360, collector(var2));
               if (var2.run(var1)) {
                  ArrayList var11 = new ArrayList();
                  StringBuilder var4 = new StringBuilder();
                  class_2583 var5 = null;

                  for (int var6 = 0; var6 < var2.U; var6++) {
                     class_2583 var7 = P(var2, var6);
                     if (var5 != null && !var7.equals(var5)) {
                        var11.add(class_5348.method_29431(var4.toString(), var5));
                        var4.setLength(0);
                     }

                     var5 = var7;
                     var4.appendCodePoint(var2.A[var6]);
                  }

                  if (var5 != null) {
                     var11.add(class_5348.method_29431(var4.toString(), var5));
                  }

                  return new NickListener_S.l(class_5348.method_29432(var11));
               }

               var3 = var0;
            } finally {
               var2.release();
            }

            return var3;
         }
      }
   }

   public static float width(String var0, class_5231 var1) {
      long var2 = 13512597346792L;
      long var4 = var2 ^ 101442866546201L;
      NickISO885914 var6 = NickPlayer.table();
      NickISO885912 var7 = dev.purxiy.features.nick.NickISO885912.acquire();

      float var8;
      try {
         class_5223.method_27479(var0, class_2583.field_24360, collector(var7));
         var8 = i(var7, var6, var4, var1);
      } finally {
         var7.release();
      }

      return var8;
   }

   public static float width(class_5348 var0, class_5231 var1) {
      long var2 = 38695250122037L;
      long var4 = var2 ^ 126685818473156L;
      NickISO885914 var6 = NickPlayer.table();
      NickISO885912 var7 = dev.purxiy.features.nick.NickISO885912.acquire();

      float var8;
      try {
         class_5223.method_27476(var0, class_2583.field_24360, collector(var7));
         var8 = i(var7, var6, var4, var1);
      } finally {
         var7.release();
      }

      return var8;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static float i(NickISO885912 var0, @Nullable NickISO885914 var1, long var2, class_5231 var4) {
      boolean var5;
      float var6;
      int var7;
      label91: {
         var6 = 0.0F;
         var5 = false;
         if (var1 != null) {
            byte var10000 = ((var0.run(var1)) ? (byte)1 : (byte)0);
            if (!var5) {
               if (var10000 != 0) {
                  var7 = 0;

                  label50:
                  while (true) {
                     if (var7 < var0.U) {
                        float var8 = var6;
                        if (var2 >= 0L) {
                           if (var5) {
                              return var6;
                           }

                           var8 = var6 + var4.getWidth(var0.A[var7], P(var0, var7));
                        }

                        var6 = var8;
                        var7++;
                        if (!var5) {
                           continue;
                        }
                     }

                     while (var2 < 0L) {
                        var7++;
                        if (!var5) {
                           continue label50;
                        }
                     }

                     if (!var5) {
                        if (var2 > 1L) {
                           return var6;
                        }
                        break label91;
                     }

                     var7 = 0;
                     break;
                  }
               } else {
                  var7 = 0;
               }
            } else {
               var7 = var10000;
            }
         } else {
            var7 = 0;
         }

         if (var7 < var0.D) {
            float var9 = var6;
            if (var2 >= 1L) {
               if (var5) {
                  return var6;
               }

               var9 = var6 + var4.getWidth(var0.N[var7], (class_2583)var0.V[var7]);
            }

            var6 = var9;
         } else if (var2 > 1L) {
            return var6;
         }
      }

      float var10;
      while (true) {
         var7++;
         if (var5) {
            if (var2 > 1L) {
               var10 = var6;
               break;
            }
         } else if (var7 < var0.D) {
            var10 = var6;
            if (var2 >= 1L) {
               if (var5) {
                  break;
               }

               var10 = var6 + var4.getWidth(var0.N[var7], (class_2583)var0.V[var7]);
            }

            var6 = var10;
         } else if (var2 > 1L) {
            var10 = var6;
            break;
         }
      }

      return var10;
   }

   public static boolean iterate(String var0, class_2583 var1, class_5224 var2) {
      long var3 = 117197899076952L;
      long var5 = var3 ^ 33241074252087L;
      long var7 = var3 ^ 42878003595328L;
      NickISO885914 var9 = NickPlayer.table();
      if (var9 == null) {
         return class_5223.method_27479(var0, var1, var2);
      } else {
         NickISO885912 var10 = dev.purxiy.features.nick.NickISO885912.acquire();

         boolean var11;
         try {
            class_5223.method_27479(var0, var1, collector(var10));
            var11 = var10.run(var9) ? F(var10, var7, var2) : L(var10, var2, var5);
         } finally {
            var10.release();
         }

         return var11;
      }
   }

   public static String plain(String var0) {
      NickISO885914 var1 = NickPlayer.table();
      if (var1 != null && !var0.isEmpty()) {
         NickISO885912 var2 = dev.purxiy.features.nick.NickISO885912.acquire();

         String var3;
         try {
            class_5223.method_27479(var0, class_2583.field_24360, collector(var2));
            var3 = var2.run(var1) ? var2.output() : var0;
         } finally {
            var2.release();
         }

         return var3;
      } else {
         return var0;
      }
   }

   static class_5224 collector(NickISO885912 var0) {
      return (var1, var2, var3) -> {
         var0.add(var1, var3, var2, var2.method_10973());
         return true;
      };
   }

   private static class_2583 P(NickISO885912 var0, int var1) {
      return paint((class_2583)var0.V[var0.q[var1]], var0.K[var1]);
   }

   static class_2583 paint(class_2583 var0, @Nullable NickISO88591 var1) {
      if (var1 == null) {
         return var0;
      } else {
         class_2583 var2 = var1.rgb() >= 0 ? var0.method_27703(class_5251.method_27717(var1.rgb())) : var0;
         if (var1.has(1) || var1.clears(1)) {
            var2 = var2.method_10982(var1.has(1));
         }

         if (var1.has(2) || var1.clears(2)) {
            var2 = var2.method_10978(var1.has(2));
         }

         if (var1.has(4) || var1.clears(4)) {
            var2 = var2.method_30938(var1.has(4));
         }

         if (var1.has(8) || var1.clears(8)) {
            var2 = var2.method_36140(var1.has(8));
         }

         if (var1.has(16) || var1.clears(16)) {
            var2 = var2.method_36141(var1.has(16));
         }

         return var2;
      }
   }
   private static boolean L(NickISO885912 var0, class_5224 var1, long var2) {
      int var5 = 0;
      boolean var4 = false;

      boolean var10000;
      label38:
      while (true) {
         if (var5 < var0.D) {
            var10000 = var1.accept(var0.W[var5], (class_2583)var0.V[var5], var0.N[var5]);
            boolean var10001 = var4;
            if (var2 > 0L) {
               if (var4) {
                  break;
               }

               var10001 = var4;
            }

            if (var10001) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }

            var5++;
            if (!var4) {
               continue;
            }
         }

         while (var2 <= 0L) {
            if (!var4) {
               continue label38;
            }
         }

         var10000 = true;
         break;
      }

      return var10000;
   }

   private static boolean F(NickISO885912 var0, long var1, class_5224 var3) {
      int var5 = 0;
      byte var4 = 0;
      int var6 = 0;

      int var10000;
      while (true) {
         if (var6 < var0.U) {
            var10000 = var0.q[var6];
            if (var4 != 0) {
               break;
            }

            int var7;
            label62: {
               int var10001;
               label61: {
                  label73: {
                     var7 = var10000;
                     var10000 = var6;
                     var10001 = var4;
                     if (var1 >= 0L) {
                        if (var4 == 0) {
                           if (var6 <= 0) {
                              break label73;
                           }

                           var10000 = var0.q[var6 - 1];
                        }

                        var10001 = var4;
                     }

                     if (var1 > 1L) {
                        if (var10001 != 0) {
                           break label62;
                        }

                        var10001 = var7;
                     }

                     if (var1 <= 1L) {
                        break label61;
                     }

                     if (var10000 == var10001) {
                        var10000 = var5;
                        var10001 = 1;
                        break label61;
                     }
                  }

                  var10000 = 0;
                  break label62;
               }

               var10000 += var10001;
            }

            var5 = var10000;
            byte var9 = var4;
            if (var1 >= 0L) {
               if (var4 == 0) {
                  boolean var10 = var3.accept(var0.W[var7] + var5, P(var0, var6), var0.A[var6]);
                  if (var1 <= 0L) {
                     return var10;
                  }

                  if (!var10) {
                     return false;
                  }

                  var6++;
               }

               var9 = var4;
            }

            if (var9 == 0) {
               continue;
            }
         }

         var10000 = 1;
         break;
      }

      return var10000 != 0;
   }

   static class_5348 exportText(class_5348 var0) {
      class_5348 var1 = text(var0);
      return var1 instanceof NickListener_S.l var2 ? var2.inner() : var1;
   }

   private static record l(class_5348 O) implements class_5348, NickListener_S.u {
      public <T> Optional<T> method_27657(class_5245<T> var1) {
         return this.O.method_27657(var1);
      }

      public <T> Optional<T> method_27658(class_5246<T> var1, class_2583 var2) {
         return this.O.method_27658(var1, var2);
      }

      public class_5348 inner() {
         return this.O;
      }
   }

   private static record t(class_5481 l) implements class_5481, NickListener_S.u {
      public boolean accept(class_5224 var1) {
         long var2 = 17019004385638L;
         long var4 = var2 ^ 136160177116425L;
         long var6 = var2 ^ 73747151004798L;
         NickISO885914 var8 = NickPlayer.table();
         if (var8 == null) {
            return this.l.accept(var1);
         } else {
            NickISO885912 var9 = dev.purxiy.features.nick.NickISO885912.acquire();

            boolean var10;
            try {
               this.l.accept(NickListener_S.collector(var9));
               var10 = var9.run(var8) ? NickListener_S.F(var9, var6, var1) : NickListener_S.L(var9, var1, var4);
            } finally {
               var9.release();
            }

            return var10;
         }
      }

      public class_5481 inner() {
         return this.l;
      }
   }

   public interface u extends MixinListener_F.u {
   }
}
