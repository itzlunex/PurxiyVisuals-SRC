package dev.purxiy.features.cute;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_583;

public final class CuteISO88591 {
   private static final Map<CuteISO88591.u, CuteISO88591.o> A;
   private static final Map<CuteISO88591.u, Long> E;
   private static final Set<CuteISO88591.u> p;
   private static final ConcurrentLinkedQueue<CuteISO88591.Inner_l> y;
   private static final ThreadPoolExecutor x;
   private static volatile int l;
   private static int n;
   private static CuteHappy.i a;
   private static int G;
   private static Object w;
   public static int m;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   private CuteISO88591() {
   }

   public static boolean applies(class_10042 var0) {
      CuteWorldModule var1 = dev.purxiy.features.cute.CuteLeaves.r;
      return var1.enabled() && var0 instanceof class_10055 ? var1.f.get() : var1.e.get();
   }

   public static class_2960 texture(class_2960 var0, class_10042 var1, class_583<?> var2) {
      long var3 = 87486656190929L;
      long var5 = var3 ^ 21138709706380L;
      long var7 = var3 ^ 115189976112491L;
      if (!applies(var1)) {
         return var0;
      } else {
         boolean var9 = var1 instanceof class_10055;
         CuteISO88591.u var10 = new CuteISO88591.u(var0, var9 ? dev.purxiy.features.cute.CuteFrogModel.w : dev.purxiy.features.cute.CuteFrogModel.of(var2), var9);
         class_310 var11 = class_310.method_1551();
         class_1044 var12 = var11.method_1531().method_4619(var0);
         Object var13 = var12 instanceof class_1043 var14 ? var14.method_4525() : var12;
         CuteISO88591.o var22 = A.get(var10);
         if (var22 != null) {
            if (var22.z == var13) {
               return var22.V;
            }

            A.remove(var10);
            b(var22);
         }

         if (!p.contains(var10) && p.size() < 12 && System.nanoTime() >= E.getOrDefault(var10, 0L)) {
            CuteHappy.t var15 = null;
            if (var12 instanceof class_1043 var16) {
               class_1011 var17 = var16.method_4525();
               if (var17 == null || !k(var7, var17.method_4307(), var17.method_4323())) {
                  return var0;
               }

               var15 = new CuteHappy.t(var17.method_4307(), var17.method_4323(), var17.method_61942());
            }

            CuteHappy.t var23 = var15;
            CuteHappy.i var24 = T();
            int var18 = l;
            class_3300 var19 = var11.method_1478();
            p.add(var10);

            try {
               x.execute(
                  () -> {
                     long var10x = var5 ^ 136315766303719L;
                     boolean var12x = false;
                     if (var18 == l) {
                        try {
                           CuteHappy.t var13x = var23;
                           if (var23 == null) {
                              try (InputStream var14x = var19.getResourceOrThrow(var0).method_14482()) {
                                 label82: {
                                    class_1011 var15x = class_1011.method_4309(var14x);

                                    try {
                                       if (!k(var10x, var15x.method_4307(), var15x.method_4323())) {
                                          throw new IllegalArgumentException("Unsupported texture dimensions");
                                       }

                                       var13x = new CuteHappy.t(var15x.method_4307(), var15x.method_4323(), var15x.method_61942());
                                       if (false) {
                                          break label82;
                                       }
                                    } catch (Throwable var20) {
                                       if (var15x != null) {
                                          try {
                                             var15x.close();
                                          } catch (Throwable var19x) {
                                             var20.addSuppressed(var19x);
                                          }
                                       }

                                       throw var20;
                                    }

                                    if (var15x != null) {
                                       var15x.close();
                                    }
                                 }
                              }
                           }

                           List<CuteHappy.u> var23x = var10.v;
                           if (var9 && var13x.height() * 2 == var13x.width()) {
                              var23x = var23x.stream()
                                 .map(var0xx -> new CuteHappy.u(var0xx.u0(), var0xx.v0() * 2.0, var0xx.u1(), var0xx.v1() * 2.0, var0xx.kind()))
                                 .toList();
                           }

                           CuteHappy.t var24x = dev.purxiy.features.cute.CuteHappy.transform(var13x, var23x, var24, var9);
                           if (var18 == l) {
                              y.add(new CuteISO88591.Inner_l(var10, var13, var18, var24x, null));
                           }
                        } catch (Exception var22x) {
                           if (var18 == l) {
                              y.add(new CuteISO88591.Inner_l(var10, var13, var18, null, var22x));
                           }
                        }
                     }
                  }
               );
            } catch (RejectedExecutionException var21) {
               p.remove(var10);
            }

            return var0;
         } else {
            return var0;
         }
      }
   }

   private static boolean k(long var0, int var2, int var3) {
      boolean var4 = false;
      int var10000 = var2;
      short var10001 = 0;
      if (var0 > 0L) {
         if (true) {
            if (var2 <= 0) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = 0;
      }

      if (var0 > 0L) {
         if (var10001 == 0) {
            if (var10000 <= 0) {
               return false;
            }

            var10000 = var2;
         }

         var10001 = 0;
      }

      if (var0 >= 0L) {
         if (var10001 == 0) {
            var10001 = 28179;
            long var10002 = 3985760724741968983L ^ var0;
            if (var10000 > 1024) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = 0;
      }

      if (var0 >= 1L) {
         if (var10001 != 0) {
            return var10000 != 0;
         }

         var10001 = 29774;
         long var7 = 5370710803753520651L ^ var0;
         var10001 = 1024;
      }

      return (var10000 <= var10001 );
   }

   private static CuteHappy.i T() {
      CuteWorldModule var0 = dev.purxiy.features.cute.CuteLeaves.r;
      return new CuteHappy.i(var0.w.get(), var0.n.get(), var0.h.get(), var0.g.get());
   }

   public static void tick(class_310 var0) {
      long var1 = 104467508442484L;
      CuteWorldModule var3 = dev.purxiy.features.cute.CuteLeaves.r;
      CuteHappy.i var4 = T();
      int var5 = var3.enabled() ? 1 + (var3.f.get() ? 2 : 0) + (var3.e.get() ? 4 : 0) : 0;
      if (!var4.equals(a) || var5 != G || var0.field_1687 != w) {
         clear();
         a = var4;
         G = var5;
         w = var0.field_1687;
      }

      for (int var6 = 0; var6 < 2; var6++) {
         CuteISO88591.Inner_l var7 = y.poll();
         if (var7 == null) {
            break;
         }

         if (var7.u == l) {
            p.remove(var7.t);
            if (var7.f != null) {
               if (E.size() >= 128) {
                  E.remove(E.keySet().iterator().next());
               }

               E.put(var7.t, System.nanoTime() + 30000000000L);
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.debug("Cute World kept original texture {}: {}", var7.t.w, var7.f.toString());
            } else {
               CuteHappy.t var8 = var7.n;
               int var9 = var8.width() * var8.height();

               while (!A.isEmpty() && (A.size() >= 96 || n + var9 > 4194304)) {
                  Iterator var10 = A.entrySet().iterator();
                  CuteISO88591.o var11 = (CuteISO88591.o)((Entry)var10.next()).getValue();
                  var10.remove();
                  b(var11);
               }

               class_1011 var13 = new class_1011(var8.width(), var8.height(), false);

               for (int var14 = 0; var14 < var8.height(); var14++) {
                  for (int var12 = 0; var12 < var8.width(); var12++) {
                     var13.method_61941(var12, var14, var8.pixels()[var14 * var8.width() + var12]);
                  }
               }

               String var10000 = String.valueOf(UUID.nameUUIDFromBytes(var7.t.toString().getBytes(StandardCharsets.UTF_8)));
               int var16 = 1018938180 - 29909;
               int var17 = 1018938180 - (char)-22141;
               int var18 = (int)var1;
               class_2960 var15 = dev.purxiy.loader.fabric.bridge.RenderBridge.id("cute_world/" + var10000);
               var0.method_1531().method_4616(var15, new class_1043(dev.purxiy.loader.fabric.bridge.RenderBridge.label(var15::toString), var13));
               A.put(var7.t, new CuteISO88591.o(var15, var7.v, var9));
               n += var9;
               E.remove(var7.t);
            }
         }
      }
   }

   public static void clear() {
      l++;
      x.getQueue().clear();
      p.clear();
      y.clear();
      E.clear();
      A.values().forEach(CuteISO88591::b);
      A.clear();
      n = 0;
   }

   private static void b(CuteISO88591.o var0) {
      class_310.method_1551().method_1531().method_4615(var0.V);
      n = n - var0.s;
   }

   public static void close() {
      long var0 = 105656905359876L;
      clear();
      x.shutdownNow();

      try {
         if (!x.awaitTermination(5L, TimeUnit.SECONDS)) {
            int var4 = 709875120 - 15511;
            int var5 = -709875120 + -2183;
            int var6 = (int)var0;
            throw new IllegalStateException("Cute texture worker did not stop");
         }
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Cute texture worker interrupted");
      }

      y.clear();
      w = null;
      a = null;
   }
   static {
      long var13 = 3217985252667L;
      long var15 = var13 ^ 112283647392968L;
      String[] var11 = new String[6];
      int var9 = 0;
      String var8 = "O\u0088\u000fu\u0090|ãÃ®Kù\u009cÚ2\u0099ß[ÁÉ]t¦/\u009fùU\u008c8ûÒ\u0011'\u008f¦à\u009dk7\u0018\u0093\u0012~\u0084\f?µ«ë\u001f*\tp-Èa¸î\u008eµë\u0014\u0018Ü\bT\u0082a8¼²\u009dB\u001frD~$ »ð EÃ\u009dtuJ\u000f\u008bx\u00195\u0081Ãns\u0002í«Õå\u0002±è8)P\u008bH¸}\u000f\u0097";
      int var10 = "O\u0088\u000fu\u0090|ãÃ®Kù\u009cÚ2\u0099ß[ÁÉ]t¦/\u009fùU\u008c8ûÒ\u0011'\u008f¦à\u009dk7\u0018\u0093\u0012~\u0084\f?µ«ë\u001f*\tp-Èa¸î\u008eµë\u0014\u0018Ü\bT\u0082a8¼²\u009dB\u001frD~$ »ð EÃ\u009dtuJ\u000f\u008bx\u00195\u0081Ãns\u0002í«Õå\u0002±è8)P\u008bH¸}\u000f\u0097"
         .length();
      char var7 = 30;
      int var18 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var18, var18 + var7);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var32 = var21;
               int _vf_len_1 = var10003;
               char[] var40;
               int var10004;
               if (var10003 <= 1) {
                  var40 = var21;
                  var10004 = var12;
               } else {
                  var32 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var40 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var40[var10004] = (char)(var40[var10004] ^ switch (var12 % 7) {
                     case 0 -> 3;
                     case 1 -> 77;
                     case 2 -> 10;
                     case 3 -> 27;
                     case 4 -> 93;
                     case 5 -> 26;
                     default -> 75;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var40 = var32;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var40 = var32;
                     var10004 = var12;
                  }
               }
            }

            String var47 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var47;
                  if ((var18 += var7) >= var10) {
                     b = var11;
                     c = new String[6];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "\u009e<\u0015r=Aã\u008aB~¦È\u0091§ùÖ";
                     int var3 = "\u009e<\u0015r=Aã\u008aB~¦È\u0091§ùÖ".length();
                     int var0 = 0;

                     do {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var49 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var48 = -1;
                        var4[var28] = var49;
                     } while (var0 < var3);

                     d = var4;
                     e = new Integer[2];
                     A = new LinkedHashMap<>(32, 0.75F, true);
                     E = new LinkedHashMap<>();
                     p = new HashSet<>();
                     y = new ConcurrentLinkedQueue<>();
                     x = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(12), var2x -> {
                        int var10001x = 741725130 - (char)-5922;
                        int var10003x = (int)var15;
                        return dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var2x, "Purxiy cute skins");
                     });
                     break label61;
                  }

                  var7 = var8.charAt(var18);
                  break;
               default:
                  if (var9 >= var11.length) {
                     b = var11;
                     c = new String[16];
                     d = new long[16];
                     e = new Integer[2];
                     A = new LinkedHashMap<>(32, 0.75F, true);
                     E = new LinkedHashMap<>();
                     p = new HashSet<>();
                     y = new ConcurrentLinkedQueue<>();
                     x = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(12), var2x -> dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var2x, "Purxiy cute skins"));
                     break label61;
                  }
                  var11[var9++] = var47;
                  if ((var18 += var7) < var10) {
                     var7 = var8.charAt(var18);
                     continue label61;
                  }

                  var8 = "µ\u0010\u0083\u000e¶&}Ke[ßôÃ\b\u0085{O\u008b\u001eS\u000eÏÀ\\Ç\u0002À\"åb^@ËÃÀ\u0016Î®2\u000b3òwRW\u008dÑ\u001aðqb";
                  var10 = "µ\u0010\u0083\u000e¶&}Ke[ßôÃ\b\u0085{O\u008b\u001eS\u000eÏÀ\\Ç\u0002À\"åb^@ËÃÀ\u0016Î®2\u000b3òwRW\u008dÑ\u001aðqb".length();
                  var7 = '\'';
                  var18 = -1;
            }

            var10000 = var8.substring(++var18, var18 + var7);
            var10001 = 0;
         }
      }
   }

   private static record Inner_l(CuteISO88591.u t, Object v, int u, CuteHappy.t n, Exception f) {
      public CuteISO88591.u key() {
         return this.t;
      }

      public Object sourceIdentity() {
         return this.v;
      }

      public int generation() {
         return this.u;
      }

      public CuteHappy.t picture() {
         return this.n;
      }

      public Exception failure() {
         return this.f;
      }
   }

   private static record o(class_2960 V, Object z, int s) {
      public class_2960 texture() {
         return this.V;
      }

      public Object sourceIdentity() {
         return this.z;
      }

      public int pixels() {
         return this.s;
      }
   }

   private static record u(class_2960 w, List<CuteHappy.u> v, boolean C) {
      public class_2960 source() {
         return this.w;
      }

      public List<CuteHappy.u> faces() {
         return this.v;
      }

      public boolean player() {
         return this.C;
      }
   }
}
