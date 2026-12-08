package dev.purxiy.features.knife;

import dev.purxiy.loader.api.ModuleContext;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1011;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_746;

public final class KnifeSounds3 {
   private static final float x = 0.24F;
   private static final float M = 3.0F;
   private static final float S = 1.2F;
   private static final float d = 2.0F;
   private static final Set<class_3414> U;
   private static final KnifeSounds3.Inner_x[] h;
   private static Object B;
   private static Object u;
   private static long b;
   private static long O;
   private static float H;
   private static boolean i;
   private static int w;
   private static KnifeDraw2.Inner_w e;
   private static float I;
   public static int a;
   public static int m;
   public static final List<String> v;
   public static float N;
   public static float f;
   public static final List<String> T;
   private static Path C;
   private static float R;
   private static int X;
   private static int y;
   private static int k;
   private static int Q;
   private static int j;
   private static List<KnifeDraw2.z> r;
   static KnifeModule Z;
   private static ModuleContext E;
   private static int c;
   private static int F;
   public static boolean G;
   private static final String[] g;
   private static final String[] l;

   private KnifeSounds3() {
   }

   public static boolean replaces(class_1799 var0, class_1268 var1) {
      KnifeModule var2 = Z;
      return var2.enabled() && !var0.method_7960() && var0.method_31573(class_3489.field_42611) && (var1 == class_1268.field_5808 || var2.d.enabled());
   }

   public static void reset() {
      for (KnifeSounds3.Inner_x var3 : h) {
         var3.clear();
      }

      u = null;
      B = null;
   }

   public static void tick(class_310 var0) {
      long var1 = 50674312326315L;
      long var10001 = var1 ^ 48428796994372L;
      int var3 = (int)((var1 ^ 48428796994372L) >>> 48);
      int var4 = (int)((var1 ^ 48428796994372L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      if (var0.field_1687 != B || var0.field_1724 != u || !Z.enabled()) {
         reset();
         B = var0.field_1687;
         u = var0.field_1724;
      }

      if (var0.field_1724 != null) {
         if (var0.field_1724.field_6235 > w) {
            o(2.0F, (char)var3, var4, (short)var5);
         }

         w = var0.field_1724.field_6235;
         if (var0.field_1690.method_31044().method_31034() && var0.field_1724.method_5805() && !var0.field_1724.method_7325()) {
            for (class_1268 var13 : class_1268.values()) {
               if (!replaces(var0.field_1724.method_5998(var13), var13)) {
                  h[var13.ordinal()].clear();
               }
            }
         } else {
            for (KnifeSounds3.Inner_x var9 : h) {
               var9.clear();
            }
         }
      }
   }

   public static boolean otherHandFree(class_1268 var0) {
      class_310 var1 = class_310.method_1551();
      return var0 == class_1268.field_5808 && var1.field_1724 != null && var1.field_1724.method_6079().method_7960() && Z.J.enabled();
   }

   public static boolean inspect() {
      long var0 = 9790498780926L;
      long var2 = var0 ^ 121361526182950L;
      long var4 = var0 ^ 73992006374833L;
      long var6 = var0 ^ 48177726452696L;
      KnifeSounds3.Inner_x var8 = J(var2);
      if (var8 == null) {
         return false;
      } else if (var8.B == KnifeSounds3.Inner_y.z) {
         if (!var8.Q && !var8.g) {
            var8.Q = true;
            return true;
         } else {
            return false;
         }
      } else {
         var8.play(g(var4, var8, z(var6, class_310.method_1551())));
         return true;
      }
   }

   public static boolean slash() {
      long var0 = 117519034986369L;
      long var2 = var0 ^ 13628498398553L;
      long var4 = var0 ^ 41721041112921L;
      KnifeSounds3.Inner_x var6 = J(var2);
      if (var6 == null) {
         return false;
      } else if (var6.B == KnifeSounds3.Inner_y.z) {
         if (!var6.Q && !var6.g) {
            var6.g = true;
            return true;
         } else {
            return false;
         }
      } else {
         KnifeDraw2.z var7 = F(var6, var4);
         if (var7 == null) {
            return false;
         } else {
            var6.play(var7);
            return true;
         }
      }
   }

   private static KnifeSounds3.Inner_x J(long var0) {
      long var2 = var0 ^ 76630520047614L;
      class_310 var5 = class_310.method_1551();
      boolean var4 = false;
      class_310 var10000 = var5;
      if (!var4) {
         if (var5.field_1724 == null) {
            return null;
         }

         var10000 = var5;
      }

      boolean var10001 = var4;
      if (var0 > 1L) {
         if (!var4) {
            if (var10000.field_1755 != null) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (var0 > 1L) {
         if (!var10001) {
            if (var10000.method_18506() != null) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (var0 > 1L) {
         if (!var10001) {
            if (var10000.method_1493()) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (var0 > 0L) {
         if (!var10001) {
            if (!var10000.method_1569()) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (!var10001) {
         if (!var10000.field_1690.method_31044().method_31034()) {
            return null;
         }

         var10000 = var5;
      }

      label119: {
         label132: {
            class_746 var8 = var10000.field_1724;
            if (!var4) {
               if (var10000.field_1724.method_7325()) {
                  return null;
               }

               var10000 = var5;
               var10001 = var4;
               if (var0 <= 1L) {
                  break label119;
               }

               if (var4) {
                  break label132;
               }

               var8 = var5.field_1724;
            }

            if (!var8.method_5805()) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (var0 > 1L) {
         if (!var10001) {
            if (var10000.field_1724.method_6115()) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (!var10001) {
         if (var10000.field_1724.field_6252) {
            return null;
         }

         var10000 = var5;
      }

      class_1268 var6 = z(var2, var10000);
      if (!replaces(var5.field_1724.method_5998(var6), var6)) {
         return null;
      } else {
         KnifeSounds3.Inner_x var7 = h[var6.ordinal()];
         Object var10 = var7;
         if (var0 > 1L) {
            if (var4) {
               return var7.B != KnifeSounds3.Inner_y.d ? var7 : null;
            }

            var10 = var7.y;
         }

         if (var10 == null) {
            return null;
         } else {
            return var7.B != KnifeSounds3.Inner_y.d ? var7 : null;
         }
      }
   }

   private static boolean L(long var0, KnifeDraw2.z var2, class_1268 var3) {
      boolean var4 = false;
      boolean var10000 = var2.O;
      if (var0 >= 0L) {
         if (!var2.O) {
            return false ? var2.V : !var2.V || Z.D.enabled();
         }

         var10000 = otherHandFree(var3);
      }

      if (var0 <= 0L) {
         return false ? var10000 : !var10000 || Z.D.enabled();
      } else if (false) {
         return false ? var10000 : !var10000 || Z.D.enabled();
      } else if (!var10000) {
         return false;
      } else {
         return false ? var2.V : !var2.V || Z.D.enabled();
      }
   }
   private static KnifeDraw2.z g(long var0, KnifeSounds3.Inner_x var2, class_1268 var3) {
      long var4 = var0 ^ 87680756321926L;
      List var7 = KnifeDraw2.inspects(var2.r);
      int var8 = 0;
      boolean var6 = false;

      Object var11;
      label36:
      while (true) {
         if (var8 < var7.size()) {
            var11 = var7.get((var2.F + var8) % var7.size());
         } else {
            var11 = var7;
            if (var0 >= 0L) {
               var11 = var7.getFirst();
               break;
            }
         }

         do {
            if (var6) {
               return (KnifeDraw2.z)var11;
            }

            KnifeDraw2.z var9 = (KnifeDraw2.z)var11;
            boolean var10 = var6;
            if (var0 >= 0L) {
               if (!var6) {
                  if (L(var4, var9, var3)) {
                     var2.F = (var2.F + var8 + 1) % var7.size();
                     return var9;
                  }

                  var8++;
               }

               var10 = var6;
            }

            if (!var10) {
               continue label36;
            }

            var11 = var7;
         } while (var0 < 0L);

         var11 = var7.getFirst();
         break;
      }

      return (KnifeDraw2.z)var11;
   }

   private static KnifeDraw2.z F(KnifeSounds3.Inner_x var0, long var1) {
      long var5 = var1 ^ 31364717017047L;
      List var7 = KnifeDraw2.walks(var0.r).stream().filter(var2 -> {
         boolean var3x = false;
         return var2.V && !var2.O;
      }).toList();
      return S(var7, var0.D, var5, var0);
   }
   private static KnifeDraw2.z h(KnifeSounds3.Inner_x var0, class_1268 var1, long var2) {
      ArrayList var22 = null;
      float var26 = 0.0F;
      long var4;
      boolean var6;
      ArrayList var7;
      ArrayList var8;
      boolean var21;
      label317: {
         label320: {
            var4 = var2 ^ 135304329915701L;
            var7 = new ArrayList();
            var8 = new ArrayList();
            var6 = false;
            KnifeDraw2.z[] var10000 = var0.R;
            if (!var6) {
               if (var0.R[0] == null) {
                  break label320;
               }

               var10000 = var0.R;
            }

            byte var10001 = 0;
            boolean var10002 = var6;
            if (var2 > 1L) {
               if (!var6) {
                  if (!var10000[0].V) {
                     break label320;
                  }

                  var10000 = var0.R;
                  var10001 = 1;
               }

               var10002 = var6;
            }

            if (!var10002) {
               if (var10000[var10001] == null) {
                  break label320;
               }

               var10000 = var0.R;
               var10001 = 1;
            }

            var21 = var10000[var10001].V;
            if (var6) {
               break label317;
            }

            if (var10000[var10001].V) {
               var21 = ((1) != 0);
               break label317;
            }
         }

         var21 = ((0) != 0);
      }

      boolean var9 = (var21);
      int var10 = 0;

      label293: {
         label292:
         while (true) {
            if (var10 >= 2) {
               if (var2 < 1L) {
                  break label293;
               }

               var22 = var7;
               break;
            }

            var22 = var7;
            boolean var28 = var6;
            if (var2 >= 0L) {
               if (var6) {
                  break;
               }

               var28 = var6;
            }

            if (var28) {
               break;
            }

            label322: {
               var21 = var7.isEmpty();
               if (var2 > 1L) {
                  if (!var21) {
                     break label322;
                  }

                  var21 = ((var10) != 0);
               }

               if (!var6) {
                  var21 = ((!var21 ? 1 : 0) != 0);
               }

               int var11 = ((var21) ? 1 : 0);
               Iterator var12 = KnifeDraw2.walks(var0.r).iterator();

               label279:
               while (true) {
                  var21 = var12.hasNext();

                  label275:
                  while (true) {
                     if (var21) {
                        if (var2 >= 1L) {
                           KnifeDraw2.z var13 = (KnifeDraw2.z)var12.next();
                           if (!var6) {
                              j(var7, var8, var13, var13.G ? 1.0F : 2.0F, var0, var1, (var11 != 0), var4, var9);
                              if (!var6) {
                                 continue label279;
                              }

                              if (var2 > 1L) {
                                 var12 = KnifeDraw2.fidgets(var0.r).iterator();
                              }
                           } else {
                              var12 = var7.iterator();
                           }
                        } else {
                           var12 = var12;
                        }
                     } else if (var2 > 1L) {
                        var12 = KnifeDraw2.fidgets(var0.r).iterator();
                     }

                     while (true) {
                        if (var12.hasNext()) {
                           KnifeDraw2.z var19 = (KnifeDraw2.z)var12.next();
                           if (var6) {
                              j(var7, var8, var19, 1.0F, var0, var1, (var11 != 0), var4, var9);
                              if (!var6) {
                                 continue label279;
                              }

                              if (var2 > 1L) {
                                 var12 = KnifeDraw2.fidgets(var0.r).iterator();
                              }
                              continue;
                           }

                           if (var2 <= 0L) {
                              j(var7, var8, var19, 1.0F, var0, var1, (var11 != 0), var4, var9);
                              if (!var6) {
                                 continue label279;
                              }

                              if (var2 > 1L) {
                                 var12 = KnifeDraw2.fidgets(var0.r).iterator();
                              }
                              continue;
                           }

                           j(var7, var8, var19, 1.0F, var0, var1, (var11 != 0), var4, var9);
                           if (!var6) {
                              continue;
                           }

                           var21 = ((var0.r) != 0);
                           if (var2 < 0L) {
                              break;
                           }

                           var12 = KnifeDraw2.inspects(var0.r).iterator();
                           if (!var12.hasNext()) {
                              break label275;
                           }
                        } else {
                           var21 = ((var0.r) != 0);
                           if (var2 < 0L) {
                              break;
                           }

                           var12 = KnifeDraw2.inspects(var0.r).iterator();
                           if (!var12.hasNext()) {
                              break label275;
                           }
                        }

                        while (true) {
                           KnifeDraw2.z var20 = (KnifeDraw2.z)var12.next();
                           if (!var6) {
                              if (var2 < 1L) {
                                 j(var7, var8, var20, 0.35F, var0, var1, (var11 != 0), var4, var9);
                                 if (!var6) {
                                    continue label279;
                                 }

                                 if (var2 > 1L) {
                                    var12 = KnifeDraw2.fidgets(var0.r).iterator();
                                 }
                                 break;
                              }

                              j(var7, var8, var20, 0.35F, var0, var1, (var11 != 0), var4, var9);
                              if (var6 || !var12.hasNext()) {
                                 break label275;
                              }
                           } else {
                              if (var6) {
                                 j(var7, var8, var20, 1.0F, var0, var1, (var11 != 0), var4, var9);
                                 if (!var6) {
                                    continue label279;
                                 }

                                 if (var2 > 1L) {
                                    var12 = KnifeDraw2.fidgets(var0.r).iterator();
                                 }
                                 break;
                              }

                              if (var2 <= 0L) {
                                 j(var7, var8, var20, 1.0F, var0, var1, (var11 != 0), var4, var9);
                                 if (!var6) {
                                    continue label279;
                                 }

                                 if (var2 > 1L) {
                                    var12 = KnifeDraw2.fidgets(var0.r).iterator();
                                 }
                                 break;
                              }

                              j(var7, var8, var20, 1.0F, var0, var1, (var11 != 0), var4, var9);
                              if (!var6) {
                                 break;
                              }

                              var21 = ((var0.r) != 0);
                              if (var2 < 0L) {
                                 continue label275;
                              }

                              var12 = KnifeDraw2.inspects(var0.r).iterator();
                              if (!var12.hasNext()) {
                                 break label275;
                              }
                           }
                        }
                     }
                  }

                  var10++;
                  if (var2 >= 0L) {
                     if (!var6) {
                        continue label292;
                     }
                     break;
                  }
               }
            }

            if (var2 < 1L) {
               break label293;
            }

            var22 = var7;
            break;
         }

         if (var22.isEmpty()) {
            return null;
         }
      }

      float var14 = 0.0F;
      Iterator var15 = var8.iterator();

      var26 = 0.0F;
      label125:
      while (true) {
         Object var25;
         if (var15.hasNext()) {
            var25 = var15.next();
         } else {
            var25 = ThreadLocalRandom.current();
            if (var2 > 1L) {
               var26 = ((ThreadLocalRandom)var25).nextFloat() * var14;
               break;
            }
         }

         do {
            float var17 = (Float)var25;
            if (var2 > 1L) {
               var26 = var14;
               if (var6) {
                  break label125;
               }

               var14 += var17;
            }

            if (!var6) {
               continue label125;
            }

            var25 = ThreadLocalRandom.current();
         } while (var2 <= 1L);

         var26 = ((ThreadLocalRandom)var25).nextFloat() * var14;
         break;
      }

      float var16 = var26;
      int var18 = 0;

      label109:
      while (true) {
         if (var18 < var7.size()) {
            var16 -= ((Float)var8.get(var18)).floatValue();
         } else if (var2 >= 0L) {
            return (KnifeDraw2.z)var7.getLast();
         }

         do {
            boolean var27 = var6;
            if (var2 >= 1L) {
               if (!var6) {
                  if (var16 <= 0.0F) {
                     return (KnifeDraw2.z)var7.get(var18);
                  }

                  var18++;
               }

               var27 = var6;
            }

            if (!var27) {
               continue label109;
            }
         } while (var2 < 0L);

         return (KnifeDraw2.z)var7.getLast();
      }
   }

   private static void j(List var0, List var1, KnifeDraw2.z var2, float var3, KnifeSounds3.Inner_x var4, class_1268 var5, boolean var6, long var7, boolean var9) {
      long var10 = var7 ^ 94675429981883L;
      boolean var12 = false;
      if (L(var10, var2, var5)) {
         boolean var10000;
         boolean var10001;
         label38: {
            label37: {
               if (var6) {
                  var10000 = var4.recent(var2);
                  var10001 = false;
                  if (var7 <= 0L) {
                     break label38;
                  }

                  if (false) {
                     break label37;
                  }

                  if (var10000) {
                     return;
                  }
               }

               var10000 = var9;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 && var2.V) {
               return;
            }

            var0.add(var2);
         }

         var1.add(var2.V ? var3 * 0.7F : var3);
      }
   }

   private static float Z(KnifeModule var0) {
      return 0.12F + var0.q.get().floatValue() * (0.6F + 0.8F * ThreadLocalRandom.current().nextFloat());
   }

   private static KnifeDraw2.z S(List var0, KnifeDraw2.z var1, long var2, KnifeSounds3.Inner_x var4) {
      long var10001 = var2 ^ 78845411957658L;
      int var5 = (int)((var2 ^ 78845411957658L) >>> 32);
      int var6 = (int)((var2 ^ 78845411957658L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      boolean var8 = false;
      if (var0.isEmpty()) {
         return null;
      } else {
         List var9 = var0.size() > 1 ? var0.stream().filter(var4x -> {
            long var5x = (long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48;
            return var4x != var1;
         }).toList() : var0;
         KnifeDraw2.z var10 = (KnifeDraw2.z)var9.get(ThreadLocalRandom.current().nextInt(var9.size()));
         var4.D = var10;
         return var10;
      }
   }

   private static KnifeDraw2.z C(KnifeSounds3.Inner_x var0, class_1268 var1, long var2) {
      long var4 = var2 ^ 27676039899891L;
      var0.c = 0.0F;
      boolean var6 = false;
      List var7 = KnifeDraw2.fidgets(var0.r);
      int var10000 = ((var7.isEmpty()) ? 1 : 0);
      if (!var6) {
         if (var10000 != 0) {
            return g(var4, var0, var1);
         }

         ThreadLocalRandom var8 = ThreadLocalRandom.current();
         if (var6) {
            return (KnifeDraw2.z)(Object)var8;
         }

         float var9;
         var10000 = (var9 = var8.nextFloat() - 0.6F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      return var10000 < 0 ? (KnifeDraw2.z)var7.get(ThreadLocalRandom.current().nextInt(var7.size())) : g(var4, var0, var1);
   }

   public static void onKey(int var0) {
      boolean var1 = dev.purxiy.features.knife.KnifeDraw.item() != null && dev.purxiy.features.knife.KnifeKatana.chosen();
      if (Z.h.matches(var0)) {
         if (var1) {
            dev.purxiy.features.knife.KnifeDraw.inspect();
         } else {
            inspect();
         }
      }

      if (Z.g.matches(var0)) {
         if (var1) {
            dev.purxiy.features.knife.KnifeDraw.slash();
         } else {
            slash();
         }
      }
   }

   public static void onSwing() {
      for (KnifeSounds3.Inner_x var3 : h) {
         var3.cancel();
      }

      dev.purxiy.features.knife.KnifeDraw.onSwing();
   }

   private static boolean I(long var0, class_1657 var2) {
      boolean var3 = false;
      class_1657 var10000 = var2;
      boolean var10001 = false;
      if (var0 >= 0L) {
         if (true) {
            if (var2 == null) {
               return false;
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 != class_310.method_1551().field_1724) {
            return false;
         }

         var10000 = var2;
      }

      boolean var4 = replaces(var10000.method_6047(), class_1268.field_5808);
      var10001 = false;
      if (var0 > 0L) {
         if (true) {
            if (!var4) {
               return false;
            }

            var4 = dev.purxiy.features.knife.KnifeKatana.chosen();
         }

         var10001 = false;
      }

      return var10001 ? var4 : !var4;
   }

   private static boolean G(long var0, class_1657 var2, int var3) {
      long var4 = var0 << 32 | (long)var3 << 32 >>> 32;
      boolean var6 = false;
      if (var2 != null && var2 == class_310.method_1551().field_1724) {
         boolean var10000 = replaces(var2.method_6047(), class_1268.field_5808);
         boolean var10001 = false;
         if (var0 >= 1L) {
            if (true) {
               if (!var10000) {
                  return false;
               }

               var10000 = dev.purxiy.features.knife.KnifeKatana.chosen();
            }

            var10001 = false;
         }

         if (var10001) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private static void o(float var0, char var1, int var2, short var3) {
      long var10000;
      long var7 = System.nanoTime() + (long)((double)var0 * 1.0E9);
      boolean var6 = false;
      var10000 = b;
      label22:
      if (!var6) {
         if (b != 0L) {
            var10000 = var7;
            if (var3 >= 0) {
               if (var6) {
                  break label22;
               }

               var10000 = var7 - b;
            }

            if (var10000 <= 0L) {
               return;
            }
         }

         var10000 = var7;
      }

      b = var10000;
   }

   public static boolean fighting() {
      return b != 0L && System.nanoTime() - b < 0L;
   }

   public static void attackStarts() {
      dev.purxiy.features.knife.KnifeDraw.attackStarts();
      class_746 var0 = class_310.method_1551().field_1724;
      H = var0 != null ? var0.method_7261(0.5F) : 1.0F;
      i = false;
   }

   public static void attackSwings() {
      long var0 = 128668044022395L;
      long var2 = var0 ^ 136793001398320L;
      long var4 = var0 ^ 16197209941493L;
      long var6 = (var0 ^ 79410665044827L) >>> 32;
      int var8 = (int)((var0 ^ 79410665044827L) << 32 >>> 32);
      long var10001 = var0 ^ 130948726365588L;
      int var9 = (int)((var0 ^ 130948726365588L) >>> 48);
      int var10 = (int)((var0 ^ 130948726365588L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      class_746 var12 = class_310.method_1551().field_1724;
      dev.purxiy.features.knife.KnifeDraw.attackSwings();
      if (G(var6, var12, var8)) {
         o(i ? 3.0F : 1.2F, (char)var9, var10, (short)var11);
         O = System.nanoTime();
      }

      if (!i && I(var4, var12)) {
         o(1.2F, (char)var9, var10, (short)var11);
         O = System.nanoTime();
         V(H, var2);
      }

      i = false;
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      long var2 = 124405157580258L;
      long var4 = var2 ^ 132255237705641L;
      long var6 = var2 ^ 11664003365484L;
      long var8 = (var2 ^ 83673282782402L) >>> 32;
      int var10 = (int)((var2 ^ 83673282782402L) << 32 >>> 32);
      long var10001 = var2 ^ 126686106911245L;
      int var11 = (int)((var2 ^ 126686106911245L) >>> 48);
      int var12 = (int)((var2 ^ 126686106911245L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      dev.purxiy.features.knife.KnifeDraw.onAttack(var0, var1);
      if (G(var8, var0, var10)) {
         i = true;
      }

      if (I(var6, var0)) {
         i = true;
         float var14 = var0.method_7261(0.5F);
         boolean var15 = var14 > 0.9F;
         boolean var16 = var15
            && var0.field_6017 > 0.0
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && var1 instanceof class_1309
            && !var0.method_5624();
         o(3.0F, (char)var11, var12, (short)var13);
         int var18 = 1429842630 - 7450;
         O = System.nanoTime();
         V(var14, var4);
         KnifeSounds2.attack("hit", var15 ? 0.95F : 0.45F + 0.4F * var14, var15 && var0.method_5624() ? 0.92F : (var15 ? 1.0F : 1.1F));
         if (var16) {
            int var19 = -1429842630 + -3988;
            KnifeSounds2.attack("crit", 0.8F, 1.0F);
         }

         String var21;
         if (var16) {
            int var20 = -1429842630 - -4183;
            var21 = "crit";
         } else if (var15) {
            int var22 = -1429842630 - -4167;
            int var28 = (int)var2;
            var21 = "hit";
         } else {
            int var23 = -1429842630 - -4191;
            int var29 = (int)var2;
            var21 = "light hit";
         }

         v.add(var21);
      }
   }

   private static void V(float var0, long var1) {
      boolean var3 = false;
      KnifeSounds2.attack("swing", var0 > 0.9F ? 0.85F : 0.4F + 0.4F * var0, var0 > 0.9F ? 1.0F : 1.08F);
      v.add("swing");
   }

   public static boolean mutes(class_6880<class_3414> var0, double var1, double var3, double var5) {
      class_310 var9 = class_310.method_1551();
      KnifeModule var10 = Z;
      if (O != 0L && System.nanoTime() - O <= 1500000000L && var9.field_1724 != null && var10.enabled()) {
         if (var10.B.is("Knife")) {
            boolean var11 = U.contains(var0.comp_349()) && var9.field_1724.method_5649(var1, var3, var5) < 9.0;
            if (var11) {
               m++;
            }

            return var11;
         }
      }

      return false;
   }

   public static boolean inspecting() {
      boolean var5 = false;

      for (KnifeSounds3.Inner_x _f_var5 : h) {
         if (_f_var5.B == KnifeSounds3.Inner_y.z && _f_var5.P != null) {
            if (!_f_var5.P.Q.equals("draw")) {
               return true;
            }
         }
      }

      return false;
   }

   public static KnifeSounds3.s trick(class_1268 var0) {
      long var1 = 137623477478118L;
      long var3 = var1 ^ 32467327406135L;
      KnifeSounds3.Inner_x var5 = h[var0.ordinal()];
      return var5.B == KnifeSounds3.Inner_y.z && e == null ? new KnifeSounds3.s(var5.P, var5.p, A(var5, var3), var5.q, var5.M, var5.i, var5.W) : null;
   }

   private static float P() {
      return Z.C.get().floatValue() * I;
   }

   private static float A(KnifeSounds3.Inner_x var0, long var1) {
      boolean var3 = false;
      return P() * (var0.T ? Z.x.get().floatValue() : 1.0F);
   }

   private static KnifeDraw2.z k(KnifeSounds3.Inner_x var0, long var1, class_1268 var3, KnifeModule var4, boolean var5, boolean var6) {
      long var7 = var1 ^ 7829852630684L;
      long var9 = var1 ^ 106702320463875L;
      long var11 = var1 ^ 3989964320011L;
      long var13 = var1 ^ 117897513077602L;
      boolean var15 = false;
      if (var0.Q) {
         return g(var11, var0, var3);
      } else if (var0.g) {
         return F(var0, var7);
      } else {
         int var17;
         label44: {
            label43:
            if (var4.r.enabled()) {
               double var18;
               var17 = (var18 = var4.q.get() - 0.05) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               boolean var10001 = false;
               if (var1 > 1L) {
                  if (true) {
                     if (var17 >= 0) {
                        break label43;
                     }

                     var17 = ((var5) ? 1 : 0);
                  }

                  var10001 = false;
               }

               if (!var10001) {
                  if (var17 == 0) {
                     break label43;
                  }

                  var17 = ((var6) ? 1 : 0);
               }

               if (var17 != 0 && var3 == z(var13, class_310.method_1551())) {
                  var17 = 1;
                  break label44;
               }
            }

            var17 = 0;
         }

         boolean var16 = ((var17) != 0);
         return var16 ? h(var0, var3, var9) : null;
      }
   }

   private static class_1268 z(long var0, class_310 var2) {
      return replaces(var2.field_1724.method_6047(), class_1268.field_5808) ? class_1268.field_5808 : class_1268.field_5810;
   }

   public static KnifeDraw2.Inner_w frame(class_1799 var0, class_1268 var1, float var2) {
      long var3 = 85936034353878L;
      long var5 = var3 ^ 51149289136135L;
      long var7 = var3 ^ 82125220482775L;
      long var9 = var3 ^ 4202066450713L;
      long var11 = var3 ^ 64206235853156L;
      long var13 = var3 ^ 1354748490254L;
      long var15 = var3 ^ 113455775394961L;
      long var17 = var3 ^ 6753481186450L;
      long var19 = var3 ^ 6067022934425L;
      long var21 = var3 ^ 119976920602608L;
      long var23 = var3 ^ 31539055942506L;
      KnifeSounds3.Inner_x var25 = h[var1.ordinal()];
      class_310 var26 = class_310.method_1551();
      KnifeModule var27 = Z;
      int var28 = KnifeModels.index(var27.U.get());
      long var29 = System.nanoTime();
      float var31 = var25.E == 0L ? 0.0F : Math.min(0.1F, (float)(var29 - var25.E) / 1.0E9F);
      var25.E = var29;
      if (var25.y != var0.method_7909() || var25.r != var28) {
         var25.y = var0.method_7909();
         var25.r = var28;
         var25.rest();
         if (var27.R.enabled()) {
            var25.play(KnifeDraw2.draw(var28));
         }
      }

      if (e != null && var1 == class_1268.field_5808) {
         return e;
      } else {
         if (var26.method_1493()) {
            var31 = 0.0F;
         }

         if (J(var9, var1)) {
            return a(var11, var25, var27);
         } else {
            boolean var32 = var2 > 0.001F
               || var26.field_1724 == null
               || var26.field_1724.field_6252
               || var26.field_1724.method_6115()
               || var26.field_1755 != null
               || var26.method_18506() != null
               || !var26.method_1569();
            if (var25.B == KnifeSounds3.Inner_y.z && var25.P.O && !otherHandFree(var1)) {
               var32 = true;
            }

            if (var32) {
               var25.cancel();
            }

            double var33 = var26.field_1724 != null ? var26.field_1724.method_18798().method_37268() : 0.0;
            boolean var35 = !var32 && var33 >= 0.0016;
            boolean var36 = !fighting() && !var26.field_1690.field_1886.method_1434();
            if (var1 == z(var21, var26) && var26.field_1724 != null && var33 >= 0.0016 && !fighting()) {
               N += var31;
               f = f + (var25.B == KnifeSounds3.Inner_y.z && !var25.restingInFlow() ? var31 : 0.0F);
            }

            switch (var25.B) {
               case L:
                  boolean var42 = !var32 && var33 < 4.0E-4 && var26.field_1724.method_24828();
                  var25.C = var42 ? var25.C + var31 : 0.0F;
                  var25.c = var35 ? var25.c + var31 : Math.max(0.0F, var25.c - var31 * 0.5F);
                  if (var1 == z(var21, var26) && var36) {
                     if (var27.p.enabled() && (double)var25.C >= var27.A.get()) {
                        var25.play(C(var25, var1, var23));
                     } else if (var27.r.enabled() && var35 && var25.c >= var25.m) {
                        KnifeDraw2.z var43 = h(var25, var1, var15);
                        var25.c = 0.0F;
                        var25.m = Z(var27);
                        if (var43 != null) {
                           var25.play(var43, true);
                           a++;
                           T.add(var43.j);
                        }
                     }
                  }
                  break;
               case z:
                  float var37 = var25.p;
                  float var38 = var31 * A(var25, var5);
                  var25.p += var38;
                  var25.M += var38;
                  v(var25, var37, var25.p, var7);
                  if (!var25.b && var25.p >= var25.P.N && var25.p < var25.P.duration()) {
                     boolean var39 = var25.Q || var25.g;
                     KnifeDraw2.z var40 = k(var25, var17, var1, var27, var35, var36);
                     if (var40 != null) {
                        var25.flowInto(var40, !var39);
                        if (!var39) {
                           a++;
                           T.add(var40.j);
                        }
                     } else {
                        var25.b = true;
                     }
                  }

                  if (var25.p >= var25.P.duration()) {
                     boolean var44 = var25.Q;
                     boolean var45 = var25.g;
                     var25.rest();
                     KnifeDraw2.z var41 = var44 ? g(var19, var25, var1) : (var45 ? F(var25, var13) : null);
                     if (var41 != null) {
                        var25.play(var41);
                     }
                  } else {
                     var25.pose();
                  }
                  break;
               case d:
                  var25.p += var31;
                  var25.x.toward(var25.a, KnifeDraw2.ease(Math.min(1.0F, var25.p / 0.24F)), var25.w);
                  if (var25.p >= 0.24F) {
                     var25.rest();
                  }
            }

            return var25.w;
         }
      }
   }
   private static void v(KnifeSounds3.Inner_x var0, float var1, float var2, long var3) {
      List var6 = var0.P.events();
      byte var5 = 0;

      while (true) {
         Object var10000;
         if (var0.G < var6.size()) {
            var10000 = var6;
            if (var3 >= 1L) {
               if (var5 == 0) {
                  if (((KnifeDraw2.Inner_i)var6.get(var0.G)).time() <= var2) {
                     var10000 = var6.get(var0.G++);
                  } else {
                     if (var3 >= 1L) {
                        return;
                     }

                     var10000 = var6.get(var0.G++);
                  }
               } else {
                  var10000 = var6.get(var0.G++);
               }
            }
         } else {
            if (var3 >= 1L) {
               return;
            }

            var10000 = var6.get(var0.G++);
         }

         while (true) {
            KnifeDraw2.Inner_i var7 = (KnifeDraw2.Inner_i)var10000;
            int var8;
            if (var5 == 0) {
               float var9;
               var8 = (var9 = var7.time() - (var1 - 0.05F)) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
               if (var3 >= 1L) {
                  if (var8 >= 0) {
                     KnifeSounds2.play(var7);
                  }

                  var8 = var5;
               }
            } else {
               KnifeSounds2.play(var7);
               var8 = var5;
            }

            if (var8 == 0) {
               break;
            }

            if (var3 >= 1L) {
               return;
            }

            var10000 = var6.get(var0.G++);
         }
      }
   }

   public static void hold(KnifeDraw2.Inner_w var0) {
      e = var0;
   }

   public static void tempo(float var0) {
      I = var0;
   }

   public static List<KnifeDraw2.z> upcoming(int var0) {
      long var1 = 129925408270886L;
      long var3 = var1 ^ 67647911528809L;
      KnifeSounds3.Inner_x var5 = h[class_1268.field_5808.ordinal()];
      int var6 = var5.F;
      ArrayList var7 = new ArrayList();
      if (var5.r >= 0) {
         for (int var8 = 0; var8 < var0; var8++) {
            var7.add(g(var3, var5, class_1268.field_5808));
         }
      }

      var5.F = var6;
      return var7;
   }

   public static void play(KnifeDraw2.z var0) {
      KnifeSounds3.Inner_x var1 = h[class_1268.field_5808.ordinal()];
      if (var1.y != null) {
         var1.play(var0);
      }
   }

   public static void film(Path var0, float var1, KnifeDraw2.z var2) {
      film(var0, var1, List.of(var2), 0.0F);
   }

   public static void film(Path var0, float var1, List<KnifeDraw2.z> var2, float var3) {
      KnifeSounds3.Inner_x var6 = h[class_1268.field_5808.ordinal()];
      if (var6.y != null && !var2.isEmpty()) {
         var6.play((KnifeDraw2.z)var2.getFirst(), var2.size() > 1);
         C = var0;
         R = 1.0F / var1;
         X = 0;
         y = Math.round(var1 * 0.3F);
         r = List.copyOf(var2);
         k = 1;
         Q = Math.round(var1 * var3);
         j = Q;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Knife film trick: frame 0 {}", ((KnifeDraw2.z)var2.getFirst()).j);
      }
   }

   private static boolean J(long var0, class_1268 var2) {
      return C != null && var2 == class_1268.field_5808;
   }

   private static KnifeDraw2.Inner_w a(long var0, KnifeSounds3.Inner_x var2, KnifeModule var3) {
      long var4;
      var4 = var0 ^ 77706891145741L;
      boolean var6 = false;
      label67:
      if (var2.B == KnifeSounds3.Inner_y.z) {
         if (X > 0) {
            float var7 = var2.p;
            float var8 = R * var3.C.get().floatValue() * (var2.T ? var3.x.get().floatValue() : 1.0F);
            var2.p += var8;
            var2.M += var8;
            List var9 = var2.P.events();

            while (var2.G < var9.size() && ((KnifeDraw2.Inner_i)var9.get(var2.G)).time() <= var2.p) {
               KnifeDraw2.Inner_i var10 = (KnifeDraw2.Inner_i)var9.get(var2.G++);
               if (var10.time() >= var7 - 1.0E-4F) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                     .info("Knife film sound: frame {} {} {} {}", new Object[]{X, var10.sound(), var10.volume(), var10.pitch()});
               }

               if (false) {
                  break;
               }
            }
         }

         KnifeSounds3.Inner_x var14;
         label72: {
            int var10000 = Q;
            if (true) {
               if (Q == 0 && k < r.size() && var2.p >= var2.P.N) {
                  KnifeDraw2.z var11 = r.get(k++);
                  var2.flowInto(var11, true);
                  int var17 = 1490265900 + 13463;
                  int var19 = 1490265900 + 2528;
                  int var23 = (int)var0;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Knife film trick: frame {} {}", X, var11.j);
               }

               var14 = var2;
               if (false) {
                  break label72;
               }

               float var28;
               var10000 = (var28 = var2.p - var2.P.duration()) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
            }

            if (var10000 > 0) {
               var2.rest();
               break label67;
            }

            var14 = var2;
         }

         var14.pose();
      } else {
         label44: {
            if (k < r.size()) {
               if (j-- > 0) {
                  break label44;
               }

               KnifeDraw2.z var12 = r.get(k++);
               var2.play(var12);
               j = Q;
               int var20 = 1490265900 + 13462;
               int var24 = -1490265900 + -8400;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Knife film trick: frame {} {}", X, var12.j);
               if (true) {
                  break label44;
               }
            }

            if (y-- <= 0) {
               int var18 = 1490265900 + 13473;
               int var21 = 1490265900 + 458;
               int var25 = (int)var0;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Knife film done: {} frames in {}", X, C);
               C = null;
               return var2.w;
            }
         }
      }

      int var22 = 1490265900 + 13465;
      int var26 = -1490265900 - -6118;
      int var27 = (int)var0;
      Path var13 = C.resolve(String.format(Locale.ROOT, "f%04d.png", X++));
      dev.purxiy.gfx.GfxPurxiyHUD.get().requestScreenshot(var3x -> {
         boolean var4x = false;

         try {
            class_1011 var5 = var3x;

            try {
               Files.createDirectories(var13.getParent());
               var3x.method_4314(var13);
            } catch (Throwable var9x) {
               if (var3x != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8x) {
                     var9x.addSuppressed(var8x);
                  }
               }

               throw var9x;
            }

            if (var3x != null) {
               var3x.close();
            }
         } catch (Exception var10x) {
            int var10001x = -747099000 + -((char)-15682);
            int var10002x = 747099000 + (char)-11390;
            int var10003x = (int)var4;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not save knife film frame {}", var13, var10x);
         }
      });
      return var2.w;
   }

   public static void install(KnifeModule var0, ModuleContext var1) {
      Z = var0;
      E = var1;
   }

   public static void metric(String var0) {
      if (E != null) {
         E.metric(var0, var0.equals("drawn") ? (double)(++c) : (double)(++F));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      reset();
      dev.purxiy.features.knife.KnifeDraw.reset();
      dev.purxiy.features.knife.KnifeHelper_K.release();
      dev.purxiy.features.knife.KnifePipeline.close();
      Z = null;
      E = null;
   }
   static {
      String[] var5 = new String[18];
      int var3 = 0;
      String var2 = "£mòV\u0004ÒHÜò\u001d&[o\u001dôÖ÷&¬\rç-UðD¥]!\u0088\u008d\u001cQ?*æ$\u0017ë\n\u001dùã\u0094\n\u008b4\u0018zQ\u0086X\\¢Þº`\u0082\u0099s\u009ac³Ðv\u001b¯¨\u009aý\u0003t \u007f\tÓ¾\u0000ÑjY\u0013\u001fï\u0005L¢\u001d\u0010¸\"®Gkµê\u0088\u001dëà?&\u009aP½#\u0081Îì$CÈvÀè\u0082ä\t\f[D£ÛþÝ\u0005\\\"â¼G\tá\"ZÛ\u008cÁÅÄ=\u001c¾M|ß\u0096\u008e»-%lÖ\u0001su\u0080\u0015Å7\u009bO~\ts!$\u00186\u009c#\u0092ÕùÌ&ì\u00adaçå\u008e7eHñ\"G?ËNt)2%GÅ#×\u008cZØ¡\u0017b}\u001f5&\u0089\u0099Q\rr]\u0011zíÀ/x a\u009e\u0003£õ2¨ê&\u0015ä\u0018\u0099\u0093\u0086\u0017 Aø\u0083iiXD÷Ú7)z\u0091\u000fdì\u0085(ÑÎH>VvQE<\u001a|³·\u009c\u0004±\u0095_J\u0005³NÝ¿¢";
      int var4 = "£mòV\u0004ÒHÜò\u001d&[o\u001dôÖ÷&¬\rç-UðD¥]!\u0088\u008d\u001cQ?*æ$\u0017ë\n\u001dùã\u0094\n\u008b4\u0018zQ\u0086X\\¢Þº`\u0082\u0099s\u009ac³Ðv\u001b¯¨\u009aý\u0003t \u007f\tÓ¾\u0000ÑjY\u0013\u001fï\u0005L¢\u001d\u0010¸\"®Gkµê\u0088\u001dëà?&\u009aP½#\u0081Îì$CÈvÀè\u0082ä\t\f[D£ÛþÝ\u0005\\\"â¼G\tá\"ZÛ\u008cÁÅÄ=\u001c¾M|ß\u0096\u008e»-%lÖ\u0001su\u0080\u0015Å7\u009bO~\ts!$\u00186\u009c#\u0092ÕùÌ&ì\u00adaçå\u008e7eHñ\"G?ËNt)2%GÅ#×\u008cZØ¡\u0017b}\u001f5&\u0089\u0099Q\rr]\u0011zíÀ/x a\u009e\u0003£õ2¨ê&\u0015ä\u0018\u0099\u0093\u0086\u0017 Aø\u0083iiXD÷Ú7)z\u0091\u000fdì\u0085(ÑÎH>VvQE<\u001a|³·\u009c\u0004±\u0095_J\u0005³NÝ¿¢"
         .length();
      char var1 = 4;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 30;
                     case 1 -> 61;
                     case 2 -> 35;
                     case 3 -> 20;
                     case 4 -> 92;
                     case 5 -> 125;
                     default -> 77;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     g = var5;
                     l = new String[18];
                     U = Set.of(
                        class_3417.field_15016,
                        class_3417.field_14999,
                        class_3417.field_14914,
                        class_3417.field_14840,
                        class_3417.field_14706,
                        class_3417.field_14625
                     );
                     h = new KnifeSounds3.Inner_x[]{new KnifeSounds3.Inner_x(), new KnifeSounds3.Inner_x()};
                     H = 1.0F;
                     I = 1.0F;
                     v = new ArrayList<>();
                     T = new ArrayList<>();
                     r = List.of();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "\u001aû×;á\u0003W§\u001b";
                  var4 = "\u001aû×;á\u0003W§\u001b".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   public static record s(KnifeDraw2.z M, float H, float F, KnifeDraw2.Inner_d T, float K, KnifeDraw2.z L, float v) {
      public KnifeDraw2.Inner_w at(float var1, KnifeDraw2.Inner_w var2) {
         float var3 = var1 * this.F;
         if (this.T != null && this.L != null && !(var3 <= this.K)) {
            return this.L.at(this.v - (var3 - this.K), var2);
         } else {
            this.M.at(this.H - var3, var2);
            return this.T != null ? this.T.apply(var2, this.K - var3) : var2;
         }
      }

      public KnifeDraw2.z trick() {
         return this.M;
      }

      public float time() {
         return this.H;
      }

      public float rate() {
         return this.F;
      }

      public KnifeDraw2.Inner_d blend() {
         return this.T;
      }

      public float age() {
         return this.K;
      }

      public KnifeDraw2.z prev() {
         return this.L;
      }

      public float prevTime() {
         return this.v;
      }
   }

   private static final class Inner_x {
      Object y;
      int r = -1;
      long E;
      float p;
      float C;
      KnifeSounds3.Inner_y B = KnifeSounds3.Inner_y.L;
      KnifeDraw2.z P;
      int F;
      boolean Q;
      boolean g;
      float c;
      float m = 0.3F;
      KnifeDraw2.z D;
      final KnifeDraw2.z[] R = new KnifeDraw2.z[3];
      int G;
      KnifeDraw2.Inner_d q;
      float M;
      float W;
      KnifeDraw2.z i;
      boolean T;
      boolean b;
      final KnifeDraw2.Inner_w w = new KnifeDraw2.Inner_w();
      final KnifeDraw2.Inner_w x = new KnifeDraw2.Inner_w();
      final KnifeDraw2.Inner_w a = new KnifeDraw2.Inner_w();

      void clear() {
         this.y = null;
         this.r = -1;
         this.E = 0L;
         this.F = 0;
         this.rest();
      }

      void rest() {
         this.B = KnifeSounds3.Inner_y.L;
         this.P = null;
         this.p = this.C = 0.0F;
         this.Q = this.g = false;
         if (this.r >= 0) {
            this.a.rest(this.r);
            this.w.set(this.a);
         }
      }

      void play(KnifeDraw2.z var1) {
         this.play(var1, false);
      }

      void play(KnifeDraw2.z var1, boolean var2) {
         this.B = KnifeSounds3.Inner_y.z;
         this.P = var1;
         this.p = 0.0F;
         this.G = 0;
         this.Q = this.g = false;
         this.q = null;
         this.i = null;
         this.T = var2;
         this.b = false;
         System.arraycopy(this.R, 0, this.R, 1, this.R.length - 1);
         this.R[0] = var1;
      }

      void flowInto(KnifeDraw2.z var1, boolean var2) {
         this.q = KnifeDraw2.Inner_d.of(this.P, this.p, this.q, this.M, var1, var1.P);
         this.i = this.P;
         this.W = this.p;
         this.M = 0.0F;
         this.P = var1;
         this.p = var1.P;
         List var3 = var1.events();
         this.G = 0;

         while (this.G < var3.size() && ((KnifeDraw2.Inner_i)var3.get(this.G)).time() < var1.P) {
            this.G++;
         }

         this.Q = this.g = false;
         this.T = var2;
         this.b = false;
         System.arraycopy(this.R, 0, this.R, 1, this.R.length - 1);
         this.R[0] = var1;
      }

      void pose() {
         this.P.at(this.p, this.w);
         if (this.q != null) {
            this.q.apply(this.w, this.M);
            if (this.M >= this.q.T + 0.5F) {
               this.q = null;
               this.i = null;
            }
         }
      }

      boolean restingInFlow() {
         return this.b && this.P != null && this.p >= this.P.N;
      }

      boolean recent(KnifeDraw2.z var1) {
         for (KnifeDraw2.z var5 : this.R) {
            if (var5 == var1) {
               return true;
            }
         }

         return false;
      }

      void cancel() {
         if (this.B == KnifeSounds3.Inner_y.z) {
            this.x.set(this.w);
            this.B = KnifeSounds3.Inner_y.d;
            this.p = 0.0F;
            this.Q = this.g = false;
         }
      }
   }

   private static enum Inner_y {
      L(),
      z(),
      d;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "'FX\u0018\u001c\u0004!QB\u000f\u0006 QE\u000f\u001b\u000e";
         int var5 = "'FX\u0018\u001c\u0004!QB\u000f\u0006 QE\u000f\u001b\u000e".length();
         char var2 = 5;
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
                     case 0 -> 115;
                     case 1 -> 20;
                     case 2 -> 17;
                     case 3 -> 91;
                     case 4 -> 87;
                     case 5 -> 75;
                     default -> 72;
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
