package dev.purxiy.features.place;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.PlaceLevelRendererInvoker;
import dev.purxiy.loader.fabric.bridge.MixinHelper_YL;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_10889;
import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_11954;
import net.minecraft.class_12249;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1921;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2464;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2841;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_5611;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_7522;
import net.minecraft.class_761;
import net.minecraft.class_7764;
import net.minecraft.class_777;
import net.minecraft.class_7833;
import net.minecraft.class_824;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4587.class_4665;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class PlaceDrawn {
   private static final int a;
   private static final int Q;
   private static final double t = 48.0;
   private static final double A = 7.5;
   private static final long b;
   private static final float B = 0.9985F;
   private static final float j = 1.006F;
   private static final float N = 0.95F;
   private static final float q = 0.8F;
   @Nullable
   private static class_1921 x;
   private static final Map<class_7764, Boolean> U;
   private static final List<PlaceDrawn.p> u;
   private static volatile PlaceDrawn.Inner_g i;
   private static int e;
   private static int r;
   @Nullable
   private static class_1750 W;
   private static final List<PlaceDrawn.Inner_r> X;
   @Nullable
   private static class_2338 R;
   @Nullable
   private static class_2680 n;
   @Nullable
   private static class_2680 y;
   @Nullable
   private static class_638 Y;
   private static long D;
   private static final PlaceMotion.w v;
   @Nullable
   private static String I;
   private static float C;
   private static boolean E;
   private static boolean Z;
   private static final Long2ObjectOpenHashMap<long[]> l;
   private static final Long2ObjectOpenHashMap<long[]> P;
   private static int M;
   private static int f;
   private static boolean w;
   private static final int[] G;
   private static final class_2350[] J;
   static PlaceAnimationModule H;
   private static ModuleContext T;
   private static int c;
   private static int m;
   public static boolean z;
   private static final String[] d;
   private static final String[] g;
   private static final long[] h;
   private static final Integer[] k;

   private PlaceDrawn() {
   }

   public static void placeStarted(class_1750 var0) {
      if (var0.method_8045().method_8608()) {
         if (r++ == 0) {
            X.clear();
            W = var0;
         }
      }
   }

   public static void placeEnded(class_1750 var0, class_1269 var1) {
      long var2 = 133245363759588L;
      long var4 = var2 ^ 57767956167388L;
      long var6 = var2 ^ 76654946315008L;
      if (var0.method_8045().method_8608() && r != 0) {
         if (--r <= 0) {
            class_1750 var8 = W;
            W = null;
            if (!X.isEmpty() && var1.method_23665() && var8 != null && H.enabled()) {
               class_2350 var9 = var8.method_7717() ? class_2350.field_11033 : var8.method_8038().method_10153();

               try {
                  q(new ArrayList<>(X), var4, var9);
               } catch (RuntimeException var11) {
                  a(var11, var6);
               }
            }

            X.clear();
         }
      }
   }

   public static void blockChanged(class_2338 var0, class_2680 var1, class_2680 var2) {
      long var3 = 68793944615835L;
      long var5 = var3 ^ 128797257195926L;
      long var7 = (var3 ^ 19310063376050L) >>> 32;
      int var9 = (int)((var3 ^ 19310063376050L) << 32 >>> 32);
      if (r > 0) {
         if (l(var1, var5, var2) && X.size() < 8) {
            X.add(new PlaceDrawn.Inner_r(var0.method_10062(), var2));
         }
      } else {
         if (!u.isEmpty()) {
            W(var0, var2, var7, var9);
         }
      }
   }

   public static void destroyStarted(class_2338 var0) {
      class_310 var1 = class_310.method_1551();
      R = null;
      n = null;
      if (var1.field_1687 != null && H.enabled() && H.L.enabled()) {
         class_2680 var2 = var1.field_1687.method_8320(var0);
         if (var2.method_26217() == class_2464.field_11458 && !var2.method_26215()) {
            R = var0.method_10062();
            n = var2;
         }
      }
   }

   public static void destroyEnded(boolean var0) {
      long var1 = 124809361126017L;
      long var3 = var1 ^ 84780337672293L;
      long var10001 = var1 ^ 121471555599467L;
      int var5 = (int)((var1 ^ 121471555599467L) >>> 48);
      int var6 = (int)((var1 ^ 121471555599467L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      class_2338 var8 = R;
      class_2680 var9 = n;
      R = null;
      n = null;
      class_310 var10 = class_310.method_1551();
      if (var0 && var8 != null && var9 != null && var10.field_1687 != null && var10.field_1687.method_8320(var8).method_26204() != var9.method_26204()) {
         try {
            v(var10.field_1687, (short)var5, (char)var6, var7, var8, var9);
         } catch (RuntimeException var12) {
            a(var12, var3);
         }
      }
   }

   public static void serverUpdateStarted(class_2338 var0) {
      class_310 var1 = class_310.method_1551();
      y = var1.field_1687 != null && H.enabled() ? var1.field_1687.method_8320(var0) : null;
   }

   public static void serverUpdateEnded(class_2338 var0) {
      long var1 = 116308498162447L;
      long var3 = var1 ^ 40053030334519L;
      long var5 = var1 ^ 48194134103404L;
      long var7 = var1 ^ 37909710596354L;
      long var9 = var1 ^ 93802806960619L;
      long var11 = var1 ^ 130027190174103L;
      int var13 = (int)((var1 ^ 6431403206611L) >>> 48);
      long var14 = (var1 ^ 6431403206611L) << 16 >>> 16;
      class_2680 var16 = y;
      y = null;
      class_310 var17 = class_310.method_1551();
      if (var16 != null && var17.field_1687 != null && var17.field_1724 != null) {
         class_2680 var18 = var17.field_1687.method_8320(var0);
         if (var18 != var16 && l(var16, var7, var18) && (var16.method_26215() || var16.method_45474())) {
            try {
               if (v(var17.field_1687, var0.method_10062(), var18, var5)) {
                  return;
               }

               if (!H.A.enabled()) {
                  return;
               }

               class_243 var19 = class_243.method_24953(var0);
               if (var19.method_1025(var17.field_1724.method_33571()) > 2304.0) {
                  return;
               }

               class_742 var20 = C(var17, var19, var11);
               if (var20 != null) {
                  q(List.of(new PlaceDrawn.Inner_r(var0.method_10062(), var18)), var3, s(var17.field_1687, var0, (char)var13, var20.method_33571(), var14));
               }
            } catch (RuntimeException var21) {
               a(var21, var9);
            }
         }
      }
   }

   private static boolean v(class_638 var0, class_2338 var1, class_2680 var2, long var3) {
      long var5 = var3 ^ 92988157621017L;
      long var10001 = var3 ^ 1183637599236L;
      int var7 = (int)((var3 ^ 1183637599236L) >>> 32);
      int var8 = (int)((var3 ^ 1183637599236L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      Iterator var11 = u.iterator();
      byte var10 = 0;

      label131:
      while (true) {
         int var10000 = ((var11.hasNext()) ? 1 : 0);

         label127:
         while (var10000 != 0) {
            Object var15 = var11.next();

            label122:
            while (true) {
               PlaceDrawn.p var12 = (PlaceDrawn.p)var15;

               do {
                  PlaceDrawn.p var16 = var12;
                  if (var10 == 0) {
                     if (var10 != 0) {
                        return var12.T;
                     }

                     if (var12.T) {
                        continue label131;
                     }

                     var16 = var12;
                  }

                  byte var20 = var10;
                  if (var3 > 0L) {
                     if (var10 == 0) {
                        if (var16.n != PlaceDrawn.o.s) {
                           continue label131;
                        }

                        var16 = var12;
                     }

                     var20 = var10;
                  }

                  if (var3 >= 0L) {
                     if (var20 == 0) {
                        var10000 = var16.V.size();
                        if (var3 < 1L) {
                           continue label127;
                        }

                        short var21 = 17650;
                        long var10002 = 1103603095510212835L ^ var3;
                        if (var10000 >= 8) {
                           continue label131;
                        }

                        var16 = var12;
                     }

                     var20 = var10;
                  }

                  if (var20 == 0) {
                     label140: {
                        float var22;
                        var10000 = (var22 = var16.age(v(var5)) - 0.9F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                        if (var3 > 1L) {
                           if (var10000 <= 0) {
                              break label140;
                           }

                           var10000 = var10;
                        }

                        if (var3 <= 1L) {
                           continue label127;
                        }

                        if (var10000 == 0) {
                           continue label131;
                        }
                     }

                     var16 = var12;
                  }

                  for (PlaceDrawn.Inner_u var14 : var16.V) {
                     var15 = var14;
                     if (var10 != 0) {
                        continue label122;
                     }

                     var15 = var14.Q;
                     if (var3 < 1L) {
                        continue label122;
                     }

                     label114: {
                        label142: {
                           if (var10 == 0) {
                              var10000 = var14.Q.method_19455(var1);
                              if (var3 <= 1L) {
                                 break label114;
                              }

                              if (var10000 != 1) {
                                 break label142;
                              }

                              var15 = var14.Q;
                           }

                           boolean var19 = var15.equals(var1);
                           if (var10 != 0) {
                              return var19;
                           }

                           if (!var19) {
                              var12.V.add(new PlaceDrawn.Inner_u(var1, var2, var0));
                              a(var7, var8, (short)var9);
                              return true;
                           }
                        }

                        var10000 = var10;
                     }

                     if (var10000 != 0) {
                        break;
                     }
                  }
               } while (var3 <= 1L);

               if (var10 == 0) {
                  continue label131;
               }
               break label127;
            }
         }

         if (var3 > 1L) {
            return false;
         }
      }
   }

   @Nullable
   private static class_742 C(class_310 var0, class_243 var1, long var2) {
      Iterator var5 = var0.field_1687.method_18456().iterator();
      byte var4 = 0;

      while (var5.hasNext()) {
         int var7;
         label53: {
            label62: {
               class_742 var6 = (class_742)var5.next();
               class_742 var10000 = var6;
               byte var10001 = var4;
               if (var2 > 0L) {
                  if (var4 == 0) {
                     if (var6 == var0.field_1724) {
                        break label62;
                     }

                     var10000 = var6;
                  }

                  var10001 = var4;
               }

               if (var2 >= 0L) {
                  if (var10001 == 0) {
                     var7 = ((var10000.field_6252) ? 1 : 0);
                     if (var2 < 1L) {
                        break label53;
                     }

                     if (!var10000.field_6252) {
                        break label62;
                     }

                     var10000 = var6;
                  }

                  var10001 = var4;
               }

               if (var10001 != 0) {
                  return var10000;
               }

               double var8;
               var7 = (var8 = var10000.method_33571().method_1025(var1) - 56.25) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var2 <= 1L) {
                  break label53;
               }

               if (var7 < 0) {
                  return var6;
               }
            }

            var7 = var4;
         }

         if (var7 != 0) {
            break;
         }
      }

      return null;
   }

   private static class_2350 s(class_638 var0, class_2338 var1, char var2, class_243 var3, long var4) {
      boolean var8 = false;
      if (var0.method_8320(var1.method_10074()).method_26206(var0, var1.method_10074(), class_2350.field_11036)) {
         return class_2350.field_11033;
      } else {
         class_2350 var9 = class_2350.field_11033;
         double var10 = Double.MAX_VALUE;
         class_2350[] var12 = class_2350.values();
         int var13 = var12.length;
         int var14 = 0;

         while (var14 < var13) {
            boolean var19;
            label45: {
               label53: {
                  class_2350 var15 = var12[var14];
                  var19 = false;
                  class_2338 var16 = var1.method_10093(var15);
                  if (var2 >= 0) {
                     if (false) {
                        break label53;
                     }

                     var19 = var0.method_8320(var16).method_26206(var0, var16, var15.method_10153());
                  }

                  label38:
                  if (var19) {
                     double var17 = class_243.method_24953(var16).method_1025(var3);
                     var19 = false;
                     if (var4 < 0L) {
                        break label45;
                     }

                     if (false) {
                        break label53;
                     }

                     double var20 = var17;
                     if (var4 > 1L) {
                        if (!(var17 < var10)) {
                           break label38;
                        }

                        var20 = var17;
                     }

                     var10 = var20;
                     var9 = var15;
                  }

                  var14++;
               }

               var19 = false;
            }

            if (var19) {
               break;
            }
         }

         return var9;
      }
   }

   private static boolean l(class_2680 var0, long var1, class_2680 var3) {
      boolean var4 = false;
      class_2680 var10000 = var3;
      boolean var10001 = false;
      if (var1 >= 0L) {
         if (true) {
            if (var3.method_26215()) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var1 > 1L) {
         if (!var10001) {
            if (var10000.method_26204() == var3.method_26204()) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000.method_26217() == class_2464.field_11458) {
            return true;
         }

         var10000 = var3;
      }

      return var10000.method_31709();
   }
   private static void q(List var0, long var1, class_2350 var3) {
      long var10001 = var1 ^ 4243443706272L;
      int var4 = (int)((var1 ^ 4243443706272L) >>> 32);
      int var5 = (int)((var1 ^ 4243443706272L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var1 ^ 47882239304253L;
      long var9 = var1 ^ 123684421386454L;
      long var11 = var1 ^ 131769028975832L;
      var10001 = var1 ^ 16127985389919L;
      int var13 = (int)((var1 ^ 16127985389919L) >>> 32);
      int var14 = (int)((var1 ^ 16127985389919L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      class_310 var17 = class_310.method_1551();
      class_638 var18 = var17.field_1687;
      boolean var16 = false;
      if (var18 != null) {
         Iterator var19 = var0.iterator();

         while (true) {
            if (var19.hasNext()) {
               PlaceDrawn.Inner_r var20 = (PlaceDrawn.Inner_r)var19.next();
               p(var20.w, var9);
               if (!var16) {
                  continue;
               }
            }

            do {
               ArrayList var10000 = new ArrayList(var0.size());
               if (var1 >= 0L) {
                  ArrayList var26 = var10000;
                  class_238 var28 = null;
                  Iterator var21 = var0.iterator();

                  label103:
                  while (true) {
                     boolean var36 = var21.hasNext();

                     label101:
                     while (true) {
                        PlaceDrawn.Inner_r var22;
                        if (var36) {
                           var22 = (PlaceDrawn.Inner_r)var21.next();
                        } else {
                           if (var1 > 1L) {
                              if (!var26.isEmpty() && var28 != null) {
                                 PlaceAnimationModule var30 = H;
                                 PlaceMotion.Style var32 = var30.motionStyle();
                                 class_243 var34 = n(var28, var4, (short)var5, var3, var32.fromFace(), var6);
                                 A(var7, new PlaceDrawn.p(var26, var34, var3, var32, var30.J.floatValue(), var30.l.floatValue(), false, System.nanoTime()));
                                 a(var13, var14, (short)var15);
                                 return;
                              }

                              return;
                           }

                           var22 = (PlaceDrawn.Inner_r)(Object)var26;
                        }

                        while (!var16) {
                           class_2680 var23 = var18.method_8320(var22.w);
                           if (var23.method_26204() != var22.Y.method_26204()) {
                              var36 = var16;
                              if (var1 <= 0L) {
                                 continue label101;
                              }

                              if (!var16) {
                                 continue label103;
                              }
                           }

                           Iterator var24 = var26.iterator();

                           while (true) {
                              if (var24.hasNext()) {
                                 Object var10000_u = var24.next();
                                 if (var16) {
                                    var22 = (PlaceDrawn.Inner_r)var10000_u;
                                    break;
                                 }

                                 PlaceDrawn.Inner_u var25 = (PlaceDrawn.Inner_u)var10000_u;
                                 if (var1 < 0L) {
                                    var22 = (PlaceDrawn.Inner_r)(Object)var25;
                                    break;
                                 }

                                 boolean var38 = var25.Q.equals(var22.w);
                                 if (var1 > 0L) {
                                    if (var38) {
                                       var38 = var16;
                                       if (var1 > 1L) {
                                          if (!var16) {
                                             continue label103;
                                          }

                                          var38 = var16;
                                       }
                                    } else {
                                       var38 = var16;
                                    }
                                 }

                                 if (!var38) {
                                    continue;
                                 }
                              }

                              var26.add(new PlaceDrawn.Inner_u(var22.w, var23, var18));
                              if (var1 >= 0L) {
                                 class_238 var35 = Y(var18, var11, var22.w, var23);
                                 var28 = !var16 ? (var28 == null ? var35 : var28.method_991(var35)) : var28.method_991(var35);
                                 if (!var16) {
                                    continue label103;
                                 }

                                 if (var1 > 1L) {
                                    if (!var26.isEmpty() && var28 != null) {
                                       PlaceAnimationModule var29 = H;
                                       PlaceMotion.Style var31 = var29.motionStyle();
                                       class_243 var33 = n(var28, var4, (short)var5, var3, var31.fromFace(), var6);
                                       A(var7, new PlaceDrawn.p(var26, var33, var3, var31, var29.J.floatValue(), var29.l.floatValue(), false, System.nanoTime()));
                                       a(var13, var14, (short)var15);
                                       return;
                                    }

                                    return;
                                 }

                                 var22 = (PlaceDrawn.Inner_r)(Object)var26;
                              }
                              break;
                           }
                        }

                        return;
                     }
                  }
               }

               PlaceDrawn.Inner_r var27 = (PlaceDrawn.Inner_r)(Object)var10000;
               p(var27.w, var9);
            } while (!var16);
         }
      }
   }

   private static void v(class_638 var0, short var1, char var2, int var3, class_2338 var4, class_2680 var5) {
      long var6 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      long var8 = var6 ^ 133938329059311L;
      long var10 = var6 ^ 37525252693252L;
      long var12 = var6 ^ 41280531923210L;
      p(var4, var10);
      PlaceAnimationModule var14 = H;
      class_238 var15 = Y(var0, var12, var4, var5);
      List var16 = List.of(new PlaceDrawn.Inner_u(var4, var5, var0));
      A(
         var8,
         new PlaceDrawn.p(
            var16, var15.method_1005(), class_2350.field_11033, PlaceMotion.Style.I, var14.J.floatValue(), var14.l.floatValue() * 0.8F, true, System.nanoTime()
         )
      );
   }

   private static void A(long var0, PlaceDrawn.p var2) {
      long var10001 = var0 ^ 109819090848339L;
      int var3 = (int)((var0 ^ 109819090848339L) >>> 48);
      int var4 = (int)((var0 ^ 109819090848339L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      boolean var6 = false;
      int var10000 = u.size();
      short var7 = 26249;
      long var10002 = 2009570798143489530L ^ var0;
      if (var10000 >= 96) {
         Z(u.removeFirst(), (short)var3, var4, (char)var5);
      }

      u.add(var2);
   }

   private static class_243 n(class_238 var0, int var1, short var2, class_2350 var3, boolean var4, int var5) {
      class_243 var9 = var0.method_1005();
      boolean var8 = false;
      int var10000 = ((var4) ? 1 : 0);
      if (!var8) {
         if (!var4) {
            return var9;
         }

         var10000 = var3.ordinal() + 1;
      }
      return switch (var10000) {
         case 1 -> new class_243(var9.field_1352, var0.field_1322, var9.field_1350);
         case 2 -> new class_243(var9.field_1352, var0.field_1325, var9.field_1350);
         case 3 -> new class_243(var9.field_1352, var9.field_1351, var0.field_1321);
         case 4 -> new class_243(var9.field_1352, var9.field_1351, var0.field_1324);
         case 5 -> new class_243(var0.field_1323, var9.field_1351, var9.field_1350);
         case 6 -> new class_243(var0.field_1320, var9.field_1351, var9.field_1350);
         default -> throw new MatchException(null, null);
      };
   }

   private static class_238 Y(class_638 var0, long var1, class_2338 var3, class_2680 var4) {
      class_265 var6 = var4.method_26218(var0, var3);
      boolean var5 = false;
      class_265 var10000 = var6;
      if (!var5) {
         if (var6.method_1110()) {
            return new class_238(var3);
         }

         var10000 = var6;
      }

      return var10000.method_1107().method_996(var3);
   }

   private static void W(class_2338 var0, class_2680 var1, long var2, int var4) {
      byte var16 = 0;
      boolean var17 = false;
      int var19 = 0;
      long var5 = var2 << 32 | (long)var4 << 32 >>> 32;
      long var10001 = var5 ^ 118816060473166L;
      int var7 = (int)((var5 ^ 118816060473166L) >>> 32);
      int var8 = (int)((var5 ^ 118816060473166L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      int var11 = 0;
      int var12 = u.size() - 1;
      byte var10 = 0;

      while (true) {
         if (var12 >= 0) {
            PlaceDrawn.p var13 = u.get(var12);
            int var10000 = var10;
            if (var4 <= 0) {
               if (var10 != 0) {
                  break;
               }

               var10000 = var13.V.size() - 1;
            }

            int var14 = var10000;

            label132: {
               label147: {
                  label142: {
                     while (true) {
                        label126:
                        if (var14 >= 0) {
                           var16 = var10;
                           if (var4 > 0) {
                              break label132;
                           }

                           if (var10 != 0) {
                              break label147;
                           }

                           label123: {
                              label145: {
                                 PlaceDrawn.Inner_u var15 = var13.V.get(var14);
                                 var17 = var15.Q.equals(var0);
                                 byte var21 = var10;
                                 if (var4 < 0) {
                                    if (var10 == 0) {
                                       if (!var17) {
                                          var10000 = var10;
                                          if (var2 < 0L) {
                                             break label123;
                                          }

                                          if (var10 == 0) {
                                             break label145;
                                          }
                                       }

                                       var17 = var13.T;
                                    }

                                    var21 = var10;
                                 }

                                 label146: {
                                    if (var2 >= 0L) {
                                       if (var21 == 0) {
                                          if (!var17) {
                                             break label146;
                                          }

                                          var17 = var1.method_26215();
                                       }

                                       var21 = var10;
                                    }

                                    if (var21 != 0) {
                                       break;
                                    }

                                    if (var17) {
                                       break label126;
                                    }

                                    u.remove(var12);
                                    if (var10 == 0) {
                                       break label126;
                                    }
                                 }

                                 if (var10 == 0) {
                                    if (var1.method_26204() == var15.j.method_26204()) {
                                       var10000 = var11 | (var15.restate(var1) ? 1 : 0);
                                       if (var4 > 0) {
                                          break label123;
                                       }

                                       var11 = var10000;
                                       if (var10 == 0) {
                                          break label145;
                                       }
                                    }

                                    var13.V.remove(var14);
                                 }

                                 label97: {
                                    if (var13.n == PlaceDrawn.o.i) {
                                       var19 = ((var15.t) ? 1 : 0);
                                       if (var10 != 0) {
                                          break label97;
                                       }

                                       if (!var15.t) {
                                          e--;
                                       }
                                    }

                                    var19 = 1;
                                 }

                                 var11 = var19;
                              }

                              var14--;
                              var10000 = var10;
                           }

                           if (var10000 == 0) {
                              continue;
                           }
                        }

                        if (var2 <= 0L) {
                           break label147;
                        }

                        if (var10 != 0) {
                           break label142;
                        }

                        var17 = var13.V.isEmpty();
                        break;
                     }

                     if (var17) {
                        u.remove(var12);
                     }
                  }

                  var12--;
               }

               var16 = var10;
            }

            if (var16 == 0) {
               continue;
            }
         }

         if (var4 < 0) {
            int var20 = var11;
            if (var2 >= 0L) {
               if (var11 == 0) {
                  break;
               }

               var20 = var7;
            }

            a(var20, var8, (short)var9);
         }
         break;
      }
   }

   private static void p(class_2338 var0, long var1) {
      long var10001 = var1 ^ 139460018131337L;
      int var5 = (int)((var1 ^ 139460018131337L) >>> 32);
      int var6 = (int)((var1 ^ 139460018131337L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      byte var9 = 0;
      int var10 = u.size() - 1;
      boolean var8 = false;

      while (true) {
         if (var10 >= 0) {
            if (var8) {
               break;
            }

            byte var13;
            label65: {
               label63: {
                  PlaceDrawn.p var11 = u.get(var10);
                  List var10000 = var11.V;
                  if (!var8) {
                     label48: {
                        var13 = ((var11.V.removeIf(var4 -> {
                           boolean var5x = false;
                           if (var4.Q.equals(var0)) {
                              if (var11.n == PlaceDrawn.o.i && !var4.t) {
                                 e--;
                              }

                              return true;
                           } else {
                              return false;
                           }
                        })) ? (byte)1 : (byte)0);
                        if (var1 >= 1L) {
                           if (var13 == 0) {
                              break label48;
                           }

                           var13 = 1;
                        }

                        var9 = var13;
                     }

                     if (var8) {
                        break label63;
                     }

                     var10000 = var11.V;
                  }

                  var13 = ((var10000.isEmpty()) ? (byte)1 : (byte)0);
                  if (var1 < 0L) {
                     break label65;
                  }

                  if ((var13) != 0) {
                     u.remove(var10);
                  }
               }

               var10--;
               var13 = ((var8) ? (byte)1 : (byte)0);
            }

            if ((var13 == 0)) {
               continue;
            }
         }

         if (var1 >= 0L) {
            int var14 = var9;
            if (var1 >= 0L) {
               if (var9 == 0) {
                  break;
               }

               var14 = var5;
            }

            a(var14, var6, (short)var7);
         }
         break;
      }
   }

   public static void clear() {
      boolean var9 = false;
      long var0 = 5841575033481L;
      long var2 = var0 ^ 48628705472919L;
      long var10001 = var0 ^ 77372556884206L;
      int var4 = (int)((var0 ^ 77372556884206L) >>> 32);
      int var5 = (int)((var0 ^ 77372556884206L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      class_310 var7 = class_310.method_1551();

      for (PlaceDrawn.p _f_var9 : u) {
         if (!_f_var9.T && _f_var9.n == PlaceDrawn.o.s) {
            Q(var7, var2, _f_var9);
         }
      }

      u.clear();
      e = 0;
      r = 0;
      X.clear();
      W = null;
      a(var4, var5, (short)var6);
   }

   private static void Z(PlaceDrawn.p var0, short var1, int var2, char var3) {
      boolean var13 = false;
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 49077142138952L;
      long var10001 = var4 ^ 77817742899505L;
      int var8 = (int)((var4 ^ 77817742899505L) >>> 32);
      int var9 = (int)((var4 ^ 77817742899505L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      boolean var11 = false;
      if (!var0.T && var0.n == PlaceDrawn.o.s) {
         a(var8, var9, (short)var10);
         Q(class_310.method_1551(), var6, var0);
      }

      if (var0.n == PlaceDrawn.o.i) {
         for (PlaceDrawn.Inner_u _f_var13 : var0.V) {
            if (!_f_var13.t) {
               e--;
            }
         }
      }
   }

   private static void a(int var0, int var1, short var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      int var5 = (int)((var3 ^ 102207738715260L) >>> 48);
      long var6 = (var3 ^ 102207738715260L) << 16 >>> 16;
      i = r(u, (short)var5, var6);
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static PlaceDrawn.Inner_g r(List var0, short var1, long var2) {
      boolean var22 = false;
      long var4 = (long)var1 << 48 | var2 << 16 >>> 16;
      int var6 = (int)((var4 ^ 31098243061609L) >>> 32);
      int var7 = (int)((var4 ^ 31098243061609L) << 32 >>> 32);
      int var9 = 0;
      boolean var8 = false;
      Iterator var10 = var0.iterator();

      int var23;
      label143: {
         while (true) {
            if (var10.hasNext()) {
               PlaceDrawn.p var11 = (PlaceDrawn.p)var10.next();
               if (var8) {
                  break;
               }

               label137: {
                  label136: {
                     PlaceDrawn.p var10000 = var11;
                     if (!var8) {
                        var22 = var11.T;
                        if (var2 < 0L) {
                           break label137;
                        }

                        if (var11.T) {
                           break label136;
                        }

                        var10000 = var11;
                     }

                     if (var10000.n == PlaceDrawn.o.s) {
                        var9 += var11.V.size();
                     }
                  }

                  var22 = var8;
               }

               if (!var22) {
                  continue;
               }
            }

            if (var2 > 0L) {
               var23 = var9;
               if (var8) {
                  break label143;
               }

               if (var9 == 0) {
                  return PlaceDrawn.Inner_g.u;
               }
            }
            break;
         }

         var23 = var9;
      }

      long[] var20 = new long[var23];
      class_2680[] var21 = new class_2680[var9];
      byte[] var12 = new byte[var9];
      byte[] var13 = new byte[var9];
      class_638 var14 = class_310.method_1551().field_1687;
      int var15 = 0;
      Iterator var16 = var0.iterator();

      label120:
      while (true) {
         Object var24;
         if (var16.hasNext()) {
            var24 = var16.next();
         } else {
            var24 = new PlaceDrawn.Inner_g(var20, var21, var12, var13);
            if (var2 > 1L) {
               return (PlaceDrawn.Inner_g)var24;
            }
         }

         label118:
         while (true) {
            label159: {
               PlaceDrawn.p var17 = (PlaceDrawn.p)var24;
               PlaceDrawn.p var25 = var17;
               boolean var10001 = var8;
               if (var1 >= 0) {
                  if (!var8) {
                     if (var2 <= 1L) {
                        if (!var17.T) {
                           break;
                        }
                        break label159;
                     }

                     if (var17.T) {
                        if (var1 < 0 || !var8) {
                           break;
                        }
                        break label159;
                     }

                     var25 = var17;
                     var10001 = var8;
                  } else {
                     var10001 = var8;
                  }
               }

               if (!var10001) {
                  if (var25.n != PlaceDrawn.o.s) {
                     if (var1 < 0 || !var8) {
                        break;
                     }
                     break label159;
                  }

                  Iterator var18 = var17.V.iterator();
               }

               for (PlaceDrawn.Inner_u var19 : var25.V) {
                  boolean var26 = var8;
                  if (var1 >= 0) {
                     if (!var8) {
                        var20[var15] = var19.Q.method_10063();
                        if (var8) {
                           continue label120;
                        }

                        var24 = var21;
                        if (var2 < 0L) {
                           continue label118;
                        }

                        var21[var15] = var19.g;
                        if (var2 >= 1L) {
                           if (var14 != null) {
                              var12[var15] = (byte)F(var14, var19.Q, class_1944.field_9284, var6, var7);
                              var13[var15] = (byte)F(var14, var19.Q, class_1944.field_9282, var6, var7);
                           }

                           var15++;
                        }

                        var26 = var8;
                     } else {
                        var26 = var8;
                     }
                  }

                  if (var26) {
                     if (var1 < 0 || !var8) {
                        continue label120;
                     }
                     break label159;
                  }
               }

               if (var1 < 0 || !var8) {
                  break;
               }
            }

            var24 = new PlaceDrawn.Inner_g(var20, var21, var12, var13);
            if (var2 > 1L) {
               return (PlaceDrawn.Inner_g)var24;
            }
         }
      }
   }

   public static void hideIn(@Nullable class_7522<class_2680> var0, int var1, int var2, int var3) {
      PlaceDrawn.Inner_g var4 = i;
      if (var4.c.length != 0 && var0 instanceof class_2841 var5) {
         for (int var6 = 0; var6 < var4.c.length; var6++) {
            long var7 = var4.c[var6];
            int var9 = class_2338.method_10061(var7);
            int var10 = class_2338.method_10071(var7);
            int var11 = class_2338.method_10083(var7);
            if (class_4076.method_18675(var9) == var1 && class_4076.method_18675(var10) == var2 && class_4076.method_18675(var11) == var3) {
               var5.method_16678(var9 & 15, var10 & 15, var11 & 15, var4.l[var6]);
            }
         }
      }
   }

   private static int F(class_638 var0, class_2338 var1, class_1944 var2, int var3, int var4) {
      long var5 = (long)var3 << 32 | (long)var4 << 32 >>> 32;
      int var8 = 0;
      class_2350[] var9 = class_2350.values();
      int var10 = var9.length;
      int var11 = 0;
      byte var7 = 0;

      int var10000;
      while (true) {
         if (var11 < var10) {
            class_2350 var12 = var9[var11];
            var10000 = var0.method_8314(var2, var1.method_10093(var12));
            if (var7 != 0) {
               break;
            }

            int var13 = var10000;
            int var14 = var7;
            if (var4 >= 0) {
               if (var7 == 0) {
                  label41: {
                     int var16;
                     label40: {
                        if (var2 == class_1944.field_9284 && var12 == class_2350.field_11036) {
                           var14 = var13;
                           var16 = var7;
                           if (var3 >= 0) {
                              if (var7 != 0) {
                                 break label41;
                              }

                              var16 = 15607;
                              if (var4 <= 0) {
                                 break label40;
                              }

                              var16 = a(15607, 8009354582284134396L ^ var5);
                           }

                           if (var13 == var16) {
                              return a(27485, 169890586014625879L ^ var5);
                           }
                        }

                        var14 = var8;
                        var16 = var13 - 1;
                     }

                     var14 = Math.max(var14, var16);
                  }

                  var8 = var14;
                  var11++;
               }

               var14 = var7;
            }

            if (var14 == 0) {
               continue;
            }
         }

         var10000 = var8;
         break;
      }

      return var10000;
   }

   @Nullable
   public static MixinHelper_YL lightIn(int var0, int var1, int var2) {
      PlaceDrawn.Inner_g var3 = i;
      if (var3.c.length == 0) {
         return null;
      } else {
         int var4 = 0;
         long[] var5 = new long[var3.c.length];
         byte[] var6 = new byte[var3.c.length];
         byte[] var7 = new byte[var3.c.length];

         for (int var8 = 0; var8 < var3.c.length; var8++) {
            long var9 = var3.c[var8];
            int var11 = class_4076.method_18675(class_2338.method_10061(var9)) - var0;
            int var12 = class_4076.method_18675(class_2338.method_10071(var9)) - var1;
            int var13 = class_4076.method_18675(class_2338.method_10083(var9)) - var2;
            if (var11 >= 0 && var11 < 3 && var12 >= 0 && var12 < 3 && var13 >= 0 && var13 < 3) {
               var5[var4] = var9;
               var6[var4] = var3.p[var8];
               var7[var4] = var3.i[var8];
               var4++;
            }
         }

         return var4 == 0 ? null : new MixinHelper_YL(Arrays.copyOf(var5, var4), Arrays.copyOf(var6, var4), Arrays.copyOf(var7, var4));
      }
   }

   public static void lightIn(class_2804[] var0, int var1, int var2, int var3) {
      PlaceDrawn.Inner_g var4 = i;
      if (var4.c.length != 0) {
         boolean[] var5 = new boolean[var0.length];

         for (int var6 = 0; var6 < var4.c.length; var6++) {
            long var7 = var4.c[var6];
            int var9 = class_2338.method_10061(var7);
            int var10 = class_2338.method_10071(var7);
            int var11 = class_2338.method_10083(var7);
            if (class_4076.method_18675(var9) == var1 && class_4076.method_18675(var10) == var2 && class_4076.method_18675(var11) == var3) {
               for (int var12 = 0; var12 < var0.length && var12 < 2; var12++) {
                  class_2804 var13 = var0[var12];
                  byte var14 = var12 == class_1944.field_9284.ordinal() ? var4.p[var6] : var4.i[var6];
                  if (var13 != null && var13.method_12139(var9 & 15, var10 & 15, var11 & 15) != var14) {
                     if (!var5[var12]) {
                        var13 = var13.method_12144();
                        var0[var12] = var13;
                        var5[var12] = true;
                     }

                     var13.method_12145(var9 & 15, var10 & 15, var11 & 15, var14);
                  }
               }
            }
         }
      }
   }

   public static void sectionCopied(int var0, int var1, int var2) {
      boolean var10 = false;
      if (e > 0) {
         for (PlaceDrawn.p var8 : u) {
            if (var8.n == PlaceDrawn.o.i) {
               for (PlaceDrawn.Inner_u _f_var10 : var8.V) {
                  if (!_f_var10.M && _f_var10.in(var0, var1, var2)) {
                     _f_var10.M = true;
                  }
               }
            }
         }
      }
   }

   public static void sectionMeshed(int var0, int var1, int var2) {
      boolean var6 = false;
      if (e > 0) {
         for (PlaceDrawn.p var4 : u) {
            if (var4.n == PlaceDrawn.o.i) {
               for (PlaceDrawn.Inner_u _f_var6 : var4.V) {
                  if (_f_var6.M && !_f_var6.t && _f_var6.in(var0, var1, var2)) {
                     _f_var6.t = true;
                     e--;
                  }
               }
            }
         }
      }
   }

   private static void Q(class_310 var0, long var1, PlaceDrawn.p var3) {
      class_761 var6 = var0.field_1769;
      boolean var4 = false;
      class_761 var10000 = var6;
      if (!var4) {
         if (!(var6 instanceof PlaceLevelRendererInvoker)) {
            return;
         }

         var10000 = var6;
      }

      PlaceLevelRendererInvoker var5 = (PlaceLevelRendererInvoker)(Object)var10000;
      if (!var4) {
         for (PlaceDrawn.Inner_u var7 : var3.V) {
            var5.purxiy$setBlockDirty(var7.Q, true);
            if (var4) {
               break;
            }
         }
      }
   }

   public static void beginFrame() {
      boolean var18 = false;
      boolean var19 = false;
      long var0 = 132991314315553L;
      long var2 = var0 ^ 89739813863999L;
      long var10001 = var0 ^ 65948665629510L;
      int var4 = (int)((var0 ^ 65948665629510L) >>> 32);
      int var5 = (int)((var0 ^ 65948665629510L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      D = System.nanoTime();
      class_310 var7 = class_310.method_1551();
      if (var7.field_1687 != Y) {
         Y = var7.field_1687;
         u.clear();
         e = 0;
         a(var4, var5, (short)var6);
      } else if (!u.isEmpty()) {
         if (!H.enabled()) {
            clear();
         } else {
            boolean var8 = false;

            for (int var9 = u.size() - 1; var9 >= 0; var9--) {
               PlaceDrawn.p var10 = u.get(var9);
               if (!var7.field_1687.method_8477(var10.V.getFirst().Q)) {
                  if (var10.n == PlaceDrawn.o.i) {
                     for (PlaceDrawn.Inner_u _f_var18 : var10.V) {
                        if (!_f_var18.t) {
                           e--;
                        }
                     }
                  }

                  var8 |= var10.n == PlaceDrawn.o.s && !var10.T;
                  u.remove(var9);
               } else if (var10.n == PlaceDrawn.o.s) {
                  if (!(var10.age(D) < 1.0F)) {
                     if (var10.T) {
                        u.remove(var9);
                     } else {
                        var10.n = PlaceDrawn.o.i;
                        var10.j = D;
                        e = e + var10.V.size();
                        var8 = true;
                     }
                  }
               } else {
                  boolean var11 = true;

                  for (PlaceDrawn.Inner_u var13 : var10.V) {
                     if (var13.t) {
                        var13.x++;
                     }

                     var11 &= var13.t && var13.x >= 2;
                  }

                  if (var11 || D - var10.j > 4000000000L) {
                     for (PlaceDrawn.Inner_u _f_var19 : var10.V) {
                        if (!_f_var19.t) {
                           e--;
                        }
                     }

                     u.remove(var9);
                  }
               }
            }

            if (var8) {
               a(var4, var5, (short)var6);

               for (PlaceDrawn.p var15 : u) {
                  if (var15.n == PlaceDrawn.o.i && var15.j == D) {
                     Q(var7, var2, var15);
                  }
               }
            }

            if (e < 0) {
               e = 0;
            }
         }
      }
   }

   public static void submit(class_4587 var0, class_11658 var1, class_11661 var2) {
      boolean var25 = false;
      int var5x = 0;
      long var3 = 63730806911482L;
      long var10001 = var3 ^ 135438369193511L;
      int var5 = (int)((var3 ^ 135438369193511L) >>> 32);
      int var6 = (int)((var3 ^ 135438369193511L) << 32 >>> 56);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = var3 ^ 5972023063326L;
      long var10 = var3 ^ 51884680172071L;
      var10001 = var3 ^ 68441414751733L;
      int var14 = (int)((var3 ^ 68441414751733L) >>> 32);
      int var15 = (int)((var3 ^ 68441414751733L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      class_310 var17 = class_310.method_1551();
      if (!u.isEmpty() && var17.field_1687 != null) {
         try {
            class_243 var18 = var1.field_63082.field_63078;
            PlaceAnimationModule var19 = H;
            PlaceCustom var20 = dev.purxiy.features.place.PlaceCustom.resolve(var19.D.get(), var19.q.argb());
            float var21 = var19.v.floatValue();
            class_824 var22 = var17.method_31975();
            float var23 = var17.method_61966().method_60637(false);

            for (PlaceDrawn.p _f_var25 : u) {
               float var26 = _f_var25.n == PlaceDrawn.o.i ? 1.0F : Math.min(_f_var25.age(D), 1.0F);
               if (_f_var25.T) {
                  PlaceMotion.broken(var26, v);
               } else {
                  PlaceMotion.placed(_f_var25.R, var26, _f_var25.L, v);
               }

               float var27 = _f_var25.n == PlaceDrawn.o.i ? 0.9985F : 1.0F;
               float var28 = var21 * v.W;

               for (PlaceDrawn.Inner_u var30 : _f_var25.V) {
                  var0.method_22903();
                  f(var0, var14, (char)var15, _f_var25, var16, var30, var18, var27);
                  if (var30.T) {
                     var2.method_73485(var0, var30.c);
                     int var38 = 2082178020 - 26867;
                     metric("drawn");
                  }

                  if (var30.r && !_f_var25.T) {
                     class_2586 var31 = var17.field_1687.method_8321(var30.Q);
                     if (var31 != null) {
                        class_11954 var32 = var22.method_74348(var31, var23, null);
                        if (var32 != null) {
                           var22.method_3555(var32, var0, var2, var1.field_63082);
                        }
                     }
                  }

                  if (var28 > 0.004F && var30.T) {
                     List var35 = var30.parts(var17);
                     int var36 = var20.V;
                     int var33 = var20.L;
                     var2.method_73483(var0, class_12249.method_76005(), (var6x, var7x) -> {
                        long var8x = var10 ^ 37872116243116L;
                        E(var6x, var7x, var8x, var35, var28, var36, var33, true);
                     });
                     if (var30.seeThrough(var35)) {
                        if (x == null) {
                           x = class_12249.method_75974(class_1059.field_5275, 0.0F, 0.0F);
                        }

                        var2.method_73483(var0, x, (var7x, var8x) -> {
                           long var9 = (long)var5 << 32 | (long)var5x << 56 >>> 32 | (long)var7 << 40 >>> 40;
                           long var11 = var9 ^ 130222033024684L;
                           E(var7x, var8x, var11, var35, var28, var36, var33, false);
                        });
                     }
                  }

                  var0.method_22909();
               }
            }
         } catch (RuntimeException var34) {
            a(var34, var8);
         }
      }
   }

   private static long[] K(int var0, int var1, long var2, int var4) {
      PlaceDrawn.Inner_g var6 = i;
      byte var5 = 0;
      long[] var7 = new long[0];
      long[] var8 = var6.c;
      int var9 = var8.length;
      int var10 = 0;

      long[] var10000;
      while (true) {
         if (var10 < var9) {
            var10000 = var8;
            int var10001 = var5;
            if (var2 > 0L) {
               if (var5 != 0) {
                  break;
               }

               var10001 = var10;
            }

            long var11 = var8[var10001];
            byte var13 = var5;
            if (var2 > 1L) {
               if (var5 == 0) {
                  label63: {
                     int var14 = class_4076.method_18675(class_2338.method_10061(var11));
                     if (var2 > 1L) {
                        if (var14 != var0) {
                           break label63;
                        }

                        var14 = class_2338.method_10071(var11);
                     }

                     var10001 = var5;
                     if (var2 >= 1L) {
                        if (var5 == 0) {
                           int var15 = class_4076.method_18675(var14);
                           if (var2 > 0L) {
                              if (var15 != var1) {
                                 break label63;
                              }

                              var15 = class_2338.method_10083(var11);
                           }

                           var14 = class_4076.method_18675(var15);
                        }

                        var10001 = var4;
                     }

                     if (var14 == var10001) {
                        var7 = Arrays.copyOf(var7, var7.length + 1);
                        var7[var7.length - 1] = var11;
                     }
                  }

                  var10++;
               }

               var13 = var5;
            }

            if (var13 == 0) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   private static void s(long var0, class_638 var2) {
      long var3 = var0 ^ 5549625940311L;
      f++;
      ObjectIterator var6 = P.values().iterator();
      boolean var5 = false;

      while (var6.hasNext()) {
         long[] var7 = (long[])var6.next();
         long[] var8 = var7;
         int var9 = var7.length;
         int var10 = 0;

         while (true) {
            if (var10 < var9) {
               long var11 = var8[var10];
               class_2338 var13 = class_2338.method_10092(var11);
               if (var5) {
                  break;
               }

               if (!var5) {
                  label35:
                  if (!var2.method_8320(var13).method_26215()) {
                     int var10000 = ((q(var3, var13)) ? 1 : 0);
                     if (!var5) {
                        if (var10000 != 0 && !var5) {
                           break label35;
                        }

                        var10000 = M + 1;
                     }

                     M = var10000;
                     dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                        .warn("Place animation check: {} is missing this frame (frame {}, {} gaps so far)", new Object[]{var13.method_23854(), f, M});
                  }

                  var10++;
               }

               if (!var5) {
                  continue;
               }
            }

            if (var5) {
               return;
            }
            break;
         }
      }
   }

   private static boolean q(long var0, class_2338 var2) {
      Iterator var4 = u.iterator();
      boolean var3 = false;

      while (var4.hasNext()) {
         Object var10000 = var4.next();

         label45:
         while (true) {
            PlaceDrawn.p var5 = (PlaceDrawn.p)var10000;

            do {
               Iterator var6 = var5.V.iterator();

               while (var6.hasNext()) {
                  var10000 = (PlaceDrawn.Inner_u)var6.next();
                  if (var3) {
                     continue label45;
                  }

                  Object var7 = var10000;
                  var10000 = ((PlaceDrawn.Inner_u)var7).Q;
                  if (var0 < 1L) {
                     continue label45;
                  }

                  boolean var8 = ((PlaceDrawn.Inner_u)var7).Q.equals(var2);
                  if (var3) {
                     return var8;
                  }

                  if (var8) {
                     return true;
                  }

                  if (var3) {
                     break;
                  }
               }
            } while (var0 < 0L);

            if (!var3) {
               break;
            }

            return false;
         }
      }

      return false;
   }

   @Nullable
   private static PlaceDrawn.p x(class_2338 var0, long var1) {
      boolean var9 = false;
      Iterator var4 = u.iterator();
      boolean var3 = false;

      while (var4.hasNext()) {
         Object var10000 = var4.next();

         label66:
         while (true) {
            PlaceDrawn.p var5 = (PlaceDrawn.p)var10000;

            while (true) {
               label75: {
                  var10000 = var5;
                  if (!var3) {
                     var9 = var5.T;
                     if (var1 <= 1L) {
                        break;
                     }

                     if (var5.T) {
                        break label75;
                     }

                     var10000 = var5;
                  }

                  if (!var3) {
                     if (((PlaceDrawn.p)var10000).n != PlaceDrawn.o.s) {
                        break label75;
                     }

                     var10000 = var5;
                  }

                  Iterator var6 = ((PlaceDrawn.p)var10000).V.iterator();

                  while (var6.hasNext()) {
                     var10000 = (PlaceDrawn.Inner_u)var6.next();
                     if (var3) {
                        continue label66;
                     }

                     Object var7 = var10000;
                     var10000 = ((PlaceDrawn.Inner_u)var7).Q;
                     if (var1 < 1L) {
                        continue label66;
                     }

                     boolean var10 = ((PlaceDrawn.Inner_u)var7).Q.equals(var0);
                     if (var1 > 1L) {
                        if (var10) {
                           return var5;
                        }

                        var10 = var3;
                     }

                     if (var10) {
                        break;
                     }
                  }
               }

               if (var1 > 0L) {
                  var9 = var3;
                  break;
               }
            }

            if (var9) {
               return null;
            }
            break;
         }
      }

      return null;
   }

   public static boolean follow(class_2338 var0, double[] var1) {
      long var2 = 48303993650244L;
      long var4 = var2 ^ 67490662218046L;
      long var6 = var2 ^ 120989091480005L;
      PlaceDrawn.p var8 = x(var0, var6);
      if (var8 == null) {
         return false;
      } else {
         PlaceMotion.w var9 = PlaceMotion.placed(var8.R, Math.min(var8.age(v(var4)), 1.0F), var8.L, new PlaceMotion.w());
         class_2351 var10 = var8.C.method_10166();
         class_2350 var11 = var8.C.method_10153();
         double[] var12 = new double[]{var8.W.field_1352, var8.W.field_1351, var8.W.field_1350};
         int[] var13 = new int[]{var11.method_10148(), var11.method_10164(), var11.method_10165()};

         for (int var14 = 0; var14 < 3; var14++) {
            float var15 = var10.ordinal() == var14 ? var9.Z : var9.t;
            var1[var14] = var12[var14] + (var1[var14] - var12[var14]) * (double)var15 + (double)((float)var13[var14] * var9.u);
            var1[3 + var14] = var1[3 + var14] * (double)var15;
         }

         if (var9.h != 0.0F) {
            int var24 = var10 == class_2351.field_11048 ? 4 : 3;
            int var25 = var10 == class_2351.field_11051 ? 4 : 5;
            double var16 = Math.abs(Math.cos((double)var9.h));
            double var18 = Math.abs(Math.sin((double)var9.h));
            double var20 = var1[var24];
            double var22 = var1[var25];
            var1[var24] = var16 * var20 + var18 * var22;
            var1[var25] = var18 * var20 + var16 * var22;
         }

         return true;
      }
   }

   public static boolean follow(class_2338 var0, class_4587 var1, double var2, double var4, double var6) {
      long var8 = 88853496176923L;
      long var10 = var8 ^ 77243166499937L;
      long var12 = var8 ^ 23263701081242L;
      PlaceDrawn.p var14 = x(var0, var12);
      if (var14 == null) {
         return false;
      } else {
         PlaceMotion.placed(var14.R, Math.min(var14.age(v(var10)), 1.0F), var14.L, v);
         class_2350 var15 = var14.C.method_10153();
         double var16 = var14.W.field_1352 - var2;
         double var18 = var14.W.field_1351 - var4;
         double var20 = var14.W.field_1350 - var6;
         var1.method_22904(
            var16 + (double)((float)var15.method_10148() * v.u),
            var18 + (double)((float)var15.method_10164() * v.u),
            var20 + (double)((float)var15.method_10165() * v.u)
         );
         class_2351 var22 = var14.C.method_10166();
         if (v.h != 0.0F) {
            var1.method_22907(switch (var22) {
               case field_11048 -> class_7833.field_40714.rotation(v.h);
               case field_11052 -> class_7833.field_40716.rotation(v.h);
               case field_11051 -> class_7833.field_40718.rotation(v.h);
               default -> throw new MatchException(null, null);
            });
         }

         var1.method_22905(
            var22 == class_2351.field_11048 ? v.Z : v.t, var22 == class_2351.field_11052 ? v.Z : v.t, var22 == class_2351.field_11051 ? v.Z : v.t
         );
         var1.method_22904(-var16, -var18, -var20);
         return true;
      }
   }

   private static void f(class_4587 var0, int var1, char var2, PlaceDrawn.p var3, int var4, PlaceDrawn.Inner_u var5, class_243 var6, float var7) {
      var0.method_22904(var3.W.field_1352 - var6.field_1352, var3.W.field_1351 - var6.field_1351, var3.W.field_1350 - var6.field_1350);
      class_2350 var11 = var3.C.method_10153();
      boolean var10 = false;
      if (v.u != 0.0F) {
         var0.method_46416((float)var11.method_10148() * v.u, (float)var11.method_10164() * v.u, (float)var11.method_10165() * v.u);
      }

      class_2351 var12 = var3.C.method_10166();
      PlaceMotion.w var10000 = v;
      if (!var10) {
         if (v.h != 0.0F) {
            var0.method_22907(switch (var12) {
               case field_11048 -> class_7833.field_40714.rotation(v.h);
               case field_11052 -> class_7833.field_40716.rotation(v.h);
               case field_11051 -> class_7833.field_40718.rotation(v.h);
               default -> throw new MatchException(null, null);
            });
         }

         var10000 = v;
      }

      float var13 = var10000.Z * var7;
      float var14 = v.t * var7;
      var0.method_22905(
         var12 == class_2351.field_11048 ? var13 : var14, var12 == class_2351.field_11052 ? var13 : var14, var12 == class_2351.field_11051 ? var13 : var14
      );
      var0.method_22904(
         (double)var5.Q.method_10263() - var3.W.field_1352,
         (double)var5.Q.method_10264() - var3.W.field_1351,
         (double)var5.Q.method_10260() - var3.W.field_1350
      );
   }

   private static void E(class_4665 var0, class_4588 var1, long var2, List var4, float var5, int var6, int var7, boolean var8) {
      byte var41 = 0;
      long var9 = var2 ^ 116541523365646L;
      long var11 = var2 ^ 139090623875664L;
      float var14 = Math.clamp(var5, 0.0F, 1.0F);
      Iterator var15 = var4.iterator();
      byte var13 = 0;

      label143:
      while (var15.hasNext()) {
         Object var10000 = var15.next();

         label141:
         while (true) {
            class_10889 var36 = (class_10889)var10000;

            label139:
            while (true) {
               class_10889 var16 = var36;
               class_2350[] var17 = J;
               int var18 = var17.length;

               label137:
               while (true) {
                  int var37 = 0;

                  label133:
                  while (true) {
                     int var19 = var37;

                     while (true) {
                        if (var19 >= var18) {
                           break label133;
                        }

                        var10000 = var17[var19];
                        if (var13 != 0) {
                           continue label141;
                        }

                        Object var20 = var10000;
                        var36 = var16;
                        if (var2 < 0L) {
                           continue label139;
                        }

                        Iterator var21 = var16.method_68509((class_2350)var20).iterator();

                        label128:
                        while (true) {
                           Object var22;
                           while (true) {
                              if (!var21.hasNext()) {
                                 break label128;
                              }

                              var10000 = (class_777)var21.next();
                              if (var13 != 0) {
                                 continue label141;
                              }

                              var22 = var10000;
                              var10000 = var22;
                              if (var2 <= 1L) {
                                 continue label141;
                              }

                              if (var13 != 0) {
                                 break;
                              }

                              label96: {
                                 byte var38 = (byte)(n(var9, ((class_777)var22).comp_3724()) ? 1 : 0);
                                 if (var2 > 0L) {
                                    if (var38 == (var8 ? 1 : 0)) {
                                       break label96;
                                    }

                                    var38 = var13;
                                 }

                                 if (var38 == 0) {
                                    continue;
                                 }
                              }

                              var10000 = var22;
                              break;
                           }

                           class_2350 var23 = ((class_777)var10000).comp_3723();
                           int var24 = ((((((0))))));
                           byte var39 = ((var8) ? (byte)1 : (byte)0);
                           if ((var13 == 0)) {
                              if (var8) {
                                 short var40 = 22958;
                                 long var10001 = 7861264255381320362L ^ var2;
                                 var39 = 6;
                              } else {
                                 var39 = 4;
                              }
                           }

                           byte var25 = var39;

                           while (var24 < var25) {
                              if (var13 != 0) {
                                 continue label128;
                              }

                              var37 = ((var8) ? 1 : 0);
                              if (var2 <= 0L) {
                                 continue label133;
                              }

                              if ((var13 == 0)) {
                                 var37 = var8 ? G[var24] : var24;
                              }

                              label121: {
                                 label120: {
                                    int var26;
                                    int var29;
                                    int var30;
                                    int var31;
                                    class_4588 var32;
                                    label152: {
                                       var26 = var37;
                                       var41 = var13;
                                       Vector3fc var27 = ((class_777)var22).method_76648(var26);
                                       float var28 = Math.clamp(var27.y(), 0.0F, 1.0F);
                                       short var10002 = 10499;
                                       long var10003 = 4543184409282658825L ^ var2;
                                       int var43 = var7 >> 16;
                                       short var53 = 240;
                                       long var10004 = 6154453919852260336L ^ var2;
                                       var29 = e(var43, var11, var6 >> 16, var28);
                                       var10002 = 1118;
                                       var10003 = 1659226591347208031L ^ var2;
                                       var43 = var7 >> 8;
                                       short var55 = 17650;
                                       var10004 = 1103592472927121393L ^ var2;
                                       var30 = e(var43, var11, var6 >> 8, var28);
                                       var31 = e(var7, var11, var6, var28);
                                       var32 = var1.method_56824(
                                          var0, 0.5F + (var27.x() - 0.5F) * 1.006F, 0.5F + (var27.y() - 0.5F) * 1.006F, 0.5F + (var27.z() - 0.5F) * 1.006F
                                       );
                                       if (var2 >= 0L) {
                                          if ((var13 == 0)) {
                                             if (!var8) {
                                                break label152;
                                             }

                                             var32.method_1336(var29, var30, var31, Math.round(var14 * 255.0F));
                                          }

                                          var41 = var13;
                                       }

                                       if (var2 < 0L) {
                                          break label121;
                                       }

                                       if (var41 == 0) {
                                          break label120;
                                       }
                                    }

                                    float var33 = var14 * 0.95F;
                                    long var34 = ((class_777)var22).method_76649(var26);
                                    int var45 = Math.round((float)var29 * var33);
                                    int var49 = 17559;
                                    long var56 = 9001099623735701403L ^ var2;
                                    var45 = Math.min(var45, 255);
                                    var49 = Math.round((float)var30 * var33);
                                    short var57 = 16179;
                                    long var61 = 943111567533167665L ^ var2;
                                    var49 = Math.min(var49, 255);
                                    int var58 = Math.round((float)var31 * var33);
                                    short var62 = 16179;
                                    long var10005 = 943111567533167665L ^ var2;
                                    int var59 = Math.min(var58, 255);
                                    short var63 = 16179;
                                    var10005 = 943111567533167665L ^ var2;
                                    class_4588 var42 = var32.method_1336(var45, var49, var59, 255)
                                       .method_22913(class_5611.method_76641(var34), class_5611.method_76642(var34))
                                       .method_22922(class_4608.field_21444);
                                    short var47 = 21295;
                                    long var52 = 1475293350650886186L ^ var2;
                                    var42.method_60803(15728880)
                                       .method_60831(var0, (float)var23.method_10148(), (float)var23.method_10164(), (float)var23.method_10165());
                                 }

                                 var24++;
                                 var41 = var13;
                              }

                              if (var41 != 0) {
                                 break;
                              }
                           }

                           if (var2 >= 0L && var13 != 0) {
                              break;
                           }
                        }

                        if (var2 <= 1L) {
                           continue label137;
                        }

                        var19++;
                        if (var13 != 0) {
                           break label133;
                        }
                     }
                  }

                  if (var2 >= 0L) {
                     if (var13 != 0) {
                        return;
                     }
                     continue label143;
                  }
               }
            }
         }
      }
   }

   private static boolean n(long var0, class_1058 var2) {
      class_7764 var4 = var2.method_45851();
      Boolean var5 = U.get(var4);
      byte var3 = 0;
      Boolean var10000 = var5;
      if (var3 == 0) {
         label40:
         if (var5 == null) {
            var5 = true;

            label79: {
               try {
                  int var6 = 0;

                  label76:
                  while (var6 < var4.method_45815()) {
                     byte var9 = var3;
                     if (var0 > 0L) {
                        if (var3 != 0) {
                           break label79;
                        }

                        var9 = 0;
                     }

                     int var7 = var9;

                     while (true) {
                        if (var7 < var4.method_45807()) {
                           byte var10001 = var3;
                           if (var0 >= 1L) {
                              if (var3 != 0) {
                                 break label40;
                              }

                              var10001 = 0;
                           }

                           label69: {
                              label68: {
                                 byte var10 = ((var4.method_45810(var10001, var7, var6)) ? (byte)1 : (byte)0);
                                 if (var0 >= 1L) {
                                    if (var3 == 0) {
                                       if (var10 == 0) {
                                          break label68;
                                       }

                                       var10 = 0;
                                    }

                                    var5 = (var10 != 0);
                                    if (var0 < 1L) {
                                       break label69;
                                    }

                                    var10 = var3;
                                 }

                                 if (var10 == 0) {
                                    break label76;
                                 }
                              }

                              var7++;
                           }

                           if (var3 == 0) {
                              continue;
                           }
                        }

                        var6++;
                        if (var0 <= 1L) {
                           break label40;
                        }

                        if (var3 != 0) {
                           break label76;
                        }
                        break;
                     }
                  }
               } catch (RuntimeException var8) {
                  var5 = false;
                  break label79;
               }

               if (var0 > 1L) {
               }
            }

            U.put(var4, var5);
         }

         var10000 = var5;
      }

      return var10000;
   }

   private static int e(int var0, long var1, int var3, float var4) {
      short var10001 = 16179;
      long var10002 = 943192383566782049L ^ var1;
      int var5 = var0 & 0xFF;
      var10001 = 16179;
      var10002 = 943192383566782049L ^ var1;
      int var6 = var3 & 0xFF;
      var10001 = 16179;
      var10002 = 943192383566782049L ^ var1;
      int var7 = var6 + Math.round((float)(255 - var6) * 0.15F * var4);
      return Math.round((float)var5 + (float)(var7 - var5) * var4);
   }

   private static long v(long var0) {
      boolean var2 = false;
      return D != 0L ? D : System.nanoTime();
   }

   private static void a(RuntimeException var0, long var1) {
      boolean var3 = false;
      String var4 = var0.toString();
      if (true) {
         if (var4.equals(I)) {
            return;
         }

         I = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy place animation failed", var0);
   }

   private static void z(char var0, class_310 var1, int var2, class_2338 var3, int var4) {
      class_761 var9 = var1.field_1769;
      boolean var7 = false;
      class_761 var10000 = var9;
      if (!var7) {
         if (!(var9 instanceof PlaceLevelRendererInvoker)) {
            return;
         }

         var10000 = var9;
      }

      PlaceLevelRendererInvoker var8 = (PlaceLevelRendererInvoker)(Object)var10000;
      var8.purxiy$setBlockDirty(var3, true);
   }

   public static void install(PlaceAnimationModule var0, ModuleContext var1) {
      H = var0;
      T = var1;
   }

   public static void metric(String var0) {
      if (T != null) {
         T.metric(var0, var0.equals("drawn") ? (double)(++c) : (double)(++m));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      clear();
      Y = null;
      R = null;
      n = null;
      y = null;
      U.clear();
      l.clear();
      P.clear();
      H = null;
      T = null;
   }
   static {
      String[] var15 = new String[7];
      int var13 = 0;
      String var12 = "Ô^?vÂ\u001dîûÙ*h¢\u009dxB<<©Aih°ïÅOu\u0088\u008e\n8òÂ\u0096\u008d]/\u0002«W\u0001ÄæÄ\u009c\u0005qs\u009c£òTEq\b³·ªÉ\u0005\u0013\u000fP¡§\n²w\bj±\u008dÆ\\µb2\u0081Ó\u0019@ÿ§Ä\u0005×ã_ÁÎ\u001fâ{¿w©Æ_\u009f\u0099î¹l³ß\b¸W}¤,à(\u009dú¾A{\u001fD{!";
      int var14 = "Ô^?vÂ\u001dîûÙ*h¢\u009dxB<<©Aih°ïÅOu\u0088\u008e\n8òÂ\u0096\u008d]/\u0002«W\u0001ÄæÄ\u009c\u0005qs\u009c£òTEq\b³·ªÉ\u0005\u0013\u000fP¡§\n²w\bj±\u008dÆ\\µb2\u0081Ó\u0019@ÿ§Ä\u0005×ã_ÁÎ\u001fâ{¿w©Æ_\u009f\u0099î¹l³ß\b¸W}¤,à(\u009dú¾A{\u001fD{!"
         .length();
      char var11 = 5;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var12.substring(++var19, var19 + var11);
         int var10001 = -1;

         while (true) {
            char[] var40;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var16 = 0;
               var40 = var25;
               int _vf_len_1 = var10003;
               char[] var51;
               int var10004;
               if (var10003 <= 1) {
                  var51 = var25;
                  var10004 = var16;
               } else {
                  var40 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var16) {
                     break label65;
                  }

                  var51 = var25;
                  var10004 = var16;
               }

               while (true) {
                  var51[var10004] = (char)(var51[var10004] ^ switch (var16 % 7) {
                     case 0 -> 99;
                     case 1 -> 31;
                     case 2 -> 64;
                     case 3 -> 21;
                     case 4 -> 14;
                     case 5 -> 75;
                     default -> 53;
                  });
                  var16++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var51 = var40;
                  } else {
                     if (_vf_len_1 <= var16) {
                        break;
                     }

                     var51 = var40;
                     var10004 = var16;
                  }
               }
            }

            String var58 = new String(var40).intern();
            switch (var10001) {
               case 0:
                  var15[var13++] = var58;
                  if ((var19 += var11) >= var14) {
                     d = var15;
                     g = new String[7];
                     long var2 = 76080394283148L;
                     long[] var8 = new long[13];
                     int var5 = 0;
                     String var6 = "¨°Ð\u0089FQú\u001d!?O\u0011\u0002=þª\fÔ¨¼w|E3c\u000fµ ô\u0081¾\u0004\u00ad\u0093Dtºf£QQhË³Pæ©'Ðd-¬5\u0097VÉ§\u0003IÍqx\u009c\u0013P~\n=_ZF\r<!áy\u0084~\u0091¦v\u0081½Ly~Óä";
                     int var7 = "¨°Ð\u0089FQú\u001d!?O\u0011\u0002=þª\fÔ¨¼w|E3c\u000fµ ô\u0081¾\u0004\u00ad\u0093Dtºf£QQhË³Pæ©'Ðd-¬5\u0097VÉ§\u0003IÍqx\u009c\u0013P~\n=_ZF\r<!áy\u0084~\u0091¦v\u0081½Ly~Óä"
                        .length();
                     int var4 = 0;

                     label44:
                     while (true) {
                        int var32 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var32, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var8;
                        var32 = var5++;
                        long var46 = ((long)var9[0] & 255L) << 56
                           | ((long)var9[1] & 255L) << 48
                           | ((long)var9[2] & 255L) << 40
                           | ((long)var9[3] & 255L) << 32
                           | ((long)var9[4] & 255L) << 24
                           | ((long)var9[5] & 255L) << 16
                           | ((long)var9[6] & 255L) << 8
                           | (long)var9[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var62 = var46 ^ var2;
                           switch (var59) {
                              case 0:
                                 var21[var32] = var62;
                                 if (var4 >= var7) {
                                    h = var8;
                                    k = new Integer[13];
                                    short var22 = 11051;
                                    Q = 8;
                                    short var23 = 11346;
                                    a = 96;
                                    long var48 = 76077670793356L ^ var2;
                                    byte var37 = -1;
                                    long var0 = var48;
                                    b = var0;
                                    U = new WeakHashMap<>();
                                    u = new ArrayList<>();
                                    i = PlaceDrawn.Inner_g.u;
                                    X = new ArrayList<>();
                                    v = new PlaceMotion.w();
                                    C = -1.0F;
                                    l = new Long2ObjectOpenHashMap();
                                    P = new Long2ObjectOpenHashMap();
                                    G = new int[]{0, 1, 2, 0, 2, 3};
                                    J = new class_2350[]{
                                       class_2350.field_11033,
                                       class_2350.field_11036,
                                       class_2350.field_11043,
                                       class_2350.field_11035,
                                       class_2350.field_11039,
                                       class_2350.field_11034,
                                       null
                                    };
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var32] = var62;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "ìýIûÃ¥QÕ\u000f¥\u0099ÛÅ·>\u0099";
                                 var7 = "ìýIûÃ¥QÕ\u000f¥\u0099ÛÅ·>\u0099".length();
                                 var4 = 0;
                           }

                           int var34 = var4;
                           var4 += 8;
                           var9 = var6.substring(var34, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var8;
                           var32 = var5++;
                           var46 = ((long)var9[0] & 255L) << 56
                              | ((long)var9[1] & 255L) << 48
                              | ((long)var9[2] & 255L) << 40
                              | ((long)var9[3] & 255L) << 32
                              | ((long)var9[4] & 255L) << 24
                              | ((long)var9[5] & 255L) << 16
                              | ((long)var9[6] & 255L) << 8
                              | (long)var9[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var58;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label70;
                  }

                  var12 = "\u0089\u0001&TêL\u0001É½ÛdÉAX\b\u0010í¸Ñøl \u0012.í÷ï]\u0093b\u0013\tS¼í¾\u0087\u0004J\u0015¶2§©\u0013\u0092L[\u009c#u\u0083\t^(\u008dV0\u0014\"Ý\u0099ú|\u001d\u009d\u000bÛÃ²\u0096ª&Ç1\u0011E5Ü\u0088]Më4\u009fUAgIÌ2bæÑjær\u008co/ô\u008eB°\u0018©¬\u0007\u0083\u000eÒú/\u0091\u0011\u001f\u009dMý\u0001÷ç¥Q";
                  var14 = "\u0089\u0001&TêL\u0001É½ÛdÉAX\b\u0010í¸Ñøl \u0012.í÷ï]\u0093b\u0013\tS¼í¾\u0087\u0004J\u0015¶2§©\u0013\u0092L[\u009c#u\u0083\t^(\u008dV0\u0014\"Ý\u0099ú|\u001d\u009d\u000bÛÃ²\u0096ª&Ç1\u0011E5Ü\u0088]Më4\u009fUAgIÌ2bæÑjær\u008co/ô\u008eB°\u0018©¬\u0007\u0083\u000eÒú/\u0091\u0011\u001f\u009dMý\u0001÷ç¥Q"
                     .length();
                  var11 = 'J';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 15935) & 65535;
      if (g[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 111;
            case 1 -> 49;
            case 2 -> 216;
            case 3 -> 24;
            case 4 -> 193;
            case 5 -> 132;
            case 6 -> 90;
            case 7 -> 221;
            case 8 -> 100;
            case 9 -> 88;
            case 10 -> 73;
            case 11 -> 43;
            case 12 -> 42;
            case 13 -> 233;
            case 14 -> 202;
            case 15 -> 180;
            case 16 -> 89;
            case 17 -> 152;
            case 18 -> 68;
            case 19 -> 95;
            case 20 -> 145;
            case 21 -> 215;
            case 22 -> 225;
            case 23 -> 250;
            case 24 -> 118;
            case 25 -> 247;
            case 26 -> 255;
            case 27 -> 203;
            case 28 -> 191;
            case 29 -> 19;
            case 30 -> 84;
            case 31 -> 131;
            case 32 -> 150;
            case 33 -> 38;
            case 34 -> 11;
            case 35 -> 44;
            case 36 -> 4;
            case 37 -> 85;
            case 38 -> 235;
            case 39 -> 6;
            case 40 -> 222;
            case 41 -> 254;
            case 42 -> 185;
            case 43 -> 80;
            case 44 -> 9;
            case 45 -> 40;
            case 46 -> 192;
            case 47 -> 125;
            case 48 -> 48;
            case 49 -> 201;
            case 50 -> 20;
            case 51 -> 172;
            case 52 -> 10;
            case 53 -> 8;
            case 54 -> 133;
            case 55 -> 86;
            case 56 -> 7;
            case 57 -> 36;
            case 58 -> 30;
            case 59 -> 71;
            case 60 -> 14;
            case 61 -> 74;
            case 62 -> 101;
            case 63 -> 238;
            case 64 -> 200;
            case 65 -> 5;
            case 66 -> 220;
            case 67 -> 252;
            case 68 -> 140;
            case 69 -> 78;
            case 70 -> 72;
            case 71 -> 27;
            case 72 -> 209;
            case 73 -> 110;
            case 74 -> 182;
            case 75 -> 23;
            case 76 -> 29;
            case 77 -> 103;
            case 78 -> 217;
            case 79 -> 3;
            case 80 -> 109;
            case 81 -> 35;
            case 82 -> 94;
            case 83 -> 143;
            case 84 -> 61;
            case 85 -> 184;
            case 86 -> 83;
            case 87 -> 206;
            case 88 -> 15;
            case 89 -> 157;
            case 90 -> 227;
            case 91 -> 96;
            case 92 -> 213;
            case 93 -> 70;
            case 94 -> 208;
            case 95 -> 1;
            case 96 -> 249;
            case 97 -> 194;
            case 98 -> 248;
            case 99 -> 151;
            case 100 -> 119;
            case 101 -> 240;
            case 102 -> 93;
            case 103 -> 197;
            case 104 -> 82;
            case 105 -> 21;
            case 106 -> 32;
            case 107 -> 91;
            case 108 -> 87;
            case 109 -> 59;
            case 110 -> 195;
            case 111 -> 102;
            case 112 -> 57;
            case 113 -> 45;
            case 114 -> 115;
            case 115 -> 39;
            case 116 -> 106;
            case 117 -> 171;
            case 118 -> 2;
            case 119 -> 155;
            case 120 -> 92;
            case 121 -> 139;
            case 122 -> 214;
            case 123 -> 18;
            case 124 -> 17;
            case 125 -> 144;
            case 126 -> 164;
            case 127 -> 136;
            case 128 -> 246;
            case 129 -> 54;
            case 130 -> 169;
            case 131 -> 210;
            case 132 -> 137;
            case 133 -> 114;
            case 134 -> 22;
            case 135 -> 67;
            case 136 -> 161;
            case 137 -> 190;
            case 138 -> 163;
            case 139 -> 113;
            case 140 -> 120;
            case 141 -> 104;
            case 142 -> 159;
            case 143 -> 168;
            case 144 -> 135;
            case 145 -> 122;
            case 146 -> 117;
            case 147 -> 177;
            case 148 -> 65;
            case 149 -> 175;
            case 150 -> 134;
            case 151 -> 205;
            case 152 -> 245;
            case 153 -> 198;
            case 154 -> 33;
            case 155 -> 51;
            case 156 -> 116;
            case 157 -> 218;
            case 158 -> 189;
            case 159 -> 130;
            case 160 -> 149;
            case 161 -> 228;
            case 162 -> 242;
            case 163 -> 232;
            case 164 -> 199;
            case 165 -> 160;
            case 166 -> 127;
            case 167 -> 148;
            case 168 -> 253;
            case 169 -> 60;
            case 170 -> 76;
            case 171 -> 165;
            case 172 -> 75;
            case 173 -> 64;
            case 174 -> 162;
            case 175 -> 239;
            case 176 -> 108;
            case 177 -> 79;
            case 178 -> 174;
            case 179 -> 34;
            case 180 -> 69;
            case 181 -> 28;
            case 182 -> 170;
            case 183 -> 56;
            case 184 -> 99;
            case 185 -> 241;
            case 186 -> 53;
            case 187 -> 167;
            case 188 -> 26;
            case 189 -> 183;
            case 190 -> 138;
            case 191 -> 230;
            case 192 -> 153;
            case 193 -> 156;
            case 194 -> 52;
            case 195 -> 207;
            case 196 -> 37;
            case 197 -> 146;
            case 198 -> 107;
            case 199 -> 66;
            case 200 -> 112;
            case 201 -> 12;
            case 202 -> 126;
            case 203 -> 31;
            case 204 -> 166;
            case 205 -> 25;
            case 206 -> 62;
            case 207 -> 123;
            case 208 -> 219;
            case 209 -> 211;
            case 210 -> 58;
            case 211 -> 231;
            case 212 -> 226;
            case 213 -> 97;
            case 214 -> 81;
            case 215 -> 55;
            case 216 -> 47;
            case 217 -> 237;
            case 218 -> 212;
            case 219 -> 234;
            case 220 -> 124;
            case 221 -> 41;
            case 222 -> 204;
            case 223 -> 188;
            case 224 -> 147;
            case 225 -> 178;
            case 226 -> 141;
            case 227 -> 46;
            case 228 -> 187;
            case 229 -> 98;
            case 230 -> 129;
            case 231 -> 243;
            case 232 -> 13;
            case 233 -> 244;
            case 234 -> 154;
            case 235 -> 63;
            case 236 -> 181;
            case 237 -> 229;
            case 238 -> 16;
            case 239 -> 179;
            case 240 -> 223;
            case 241 -> 224;
            case 242 -> 158;
            case 243 -> 176;
            case 244 -> 236;
            case 245 -> 121;
            case 246 -> 0;
            case 247 -> 251;
            case 248 -> 128;
            case 249 -> 142;
            case 250 -> 196;
            case 251 -> 173;
            case 252 -> 105;
            case 253 -> 186;
            case 254 -> 50;
            default -> 77;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         g[var3] = new String(var4).intern();
      }

      return g[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21105;
      if (k[var3] == null) {
         k[var3] = (int)(h[var3] ^ var1);
      }

      return k[var3];
   }

   private static record Inner_g(long[] c, class_2680[] l, byte[] p, byte[] i) {
      static final PlaceDrawn.Inner_g u = new PlaceDrawn.Inner_g(new long[0], new class_2680[0], new byte[0], new byte[0]);

      public long[] positions() {
         return this.c;
      }

      public class_2680[] replacements() {
         return this.l;
      }

      public byte[] sky() {
         return this.p;
      }

      public byte[] block() {
         return this.i;
      }
   }

   private static enum o {
      s(),
      i;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[2];
         int var4 = 0;
         String var3 = "\r\u0000=\u0000S\u001d\u0013\u0007\u0002\u0013<\u0013U\u0015\u0012";
         int var5 = "\r\u0000=\u0000S\u001d\u0013\u0007\u0002\u0013<\u0013U\u0015\u0012".length();
         char var2 = 7;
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
                     case 0 -> 69;
                     case 1 -> 65;
                     case 2 -> 115;
                     case 3 -> 68;
                     case 4 -> 28;
                     case 5 -> 91;
                     default -> 85;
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

   private static final class p {
      final List<PlaceDrawn.Inner_u> V;
      final class_243 W;
      final class_2350 C;
      final PlaceMotion.Style R;
      final float L;
      final float N;
      final boolean T;
      final long B;
      PlaceDrawn.o n = PlaceDrawn.o.s;
      long j;

      p(List<PlaceDrawn.Inner_u> var1, class_243 var2, class_2350 var3, PlaceMotion.Style var4, float var5, float var6, boolean var7, long var8) {
         this.V = new ArrayList<>(var1);
         this.W = var2;
         this.C = var3;
         this.R = var4;
         this.L = var5;
         this.N = Math.max(var6, 0.05F);
         this.T = var7;
         this.B = var8;
      }

      float age(long var1) {
         return dev.purxiy.features.place.PlaceDrawn.C >= 0.0F ? dev.purxiy.features.place.PlaceDrawn.C : (float)(var1 - this.B) / 1.0E9F / this.N;
      }
   }

   private static record Inner_r(class_2338 w, class_2680 Y) {
      public class_2338 pos() {
         return this.w;
      }

      public class_2680 state() {
         return this.Y;
      }
   }

   private static final class Inner_u {
      final class_2338 Q;
      class_2680 j;
      class_2680 g;
      final PlaceHelper_Q c;
      boolean T;
      boolean r;
      @Nullable
      private List<class_10889> y;
      @Nullable
      private Boolean I;
      boolean M;
      boolean t;
      int x;
      private static final String[] a;
      private static final String[] b;

      Inner_u(class_2338 var1, class_2680 var2, class_638 var3) {
         this.Q = var1;
         this.c = new PlaceHelper_Q(var1, var2, var3);
         this.restate(var2);
      }

      boolean restate(class_2680 var1) {
         this.j = var1;
         this.c.field_62247 = var1;
         this.T = var1.method_26217() == class_2464.field_11458;
         this.r = var1.method_31709();
         this.y = null;
         this.I = null;
         class_2680 var2 = this.g;
         this.g = var1.method_26227().method_15759();
         return var2 != this.g;
      }

      boolean seeThrough(List<class_10889> var1) {
         long var2 = 112028102552230L;
         long var4 = var2 ^ 62302840151257L;
         if (this.I == null) {
            boolean var6 = false;

            for (class_10889 var8 : var1) {
               for (class_2350 var12 : dev.purxiy.features.place.PlaceDrawn.J) {
                  for (class_777 var14 : var8.method_68509(var12)) {
                     var6 |= !dev.purxiy.features.place.PlaceDrawn.n(var4, var14.comp_3724());
                  }
               }
            }

            this.I = var6;
         }

         return this.I;
      }

      List<class_10889> parts(class_310 var1) {
         if (this.y == null) {
            this.y = var1.method_1541().method_3349(this.j).method_68512(class_5819.method_43049(this.j.method_26190(this.Q)));
         }

         return this.y;
      }

      boolean in(int var1, int var2, int var3) {
         return class_4076.method_18675(this.Q.method_10263()) == var1
            && class_4076.method_18675(this.Q.method_10264()) == var2
            && class_4076.method_18675(this.Q.method_10260()) == var3;
      }

      @Override
      public String toString() {
         long var1 = 3542576785298L;
         String var10000 = this.Q.method_23854();
         String var10001 = this.j.method_26204().method_9518().getString();
         String var3;
         if (this.M) {
            int var10002 = 771215880 + (char)-29830;
            int var10003 = 771215880 + 20362;
            int var10004 = (int)var1;
            var3 = " copied";
         } else {
            var3 = "";
         }

         String var5;
         if (this.t) {
            int var4 = 771215880 + (char)-29829;
            int var6 = -771215880 + -((char)-32486);
            var5 = " meshed";
         } else {
            var5 = "";
         }

         return var10000 + " " + var10001 + var3 + var5;
      }
      static {
         _vf_static: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "Ò\u0086ê\u009d¾ôµ\u0007GTR\u000bãE?";
         int var4 = "Ò\u0086ê\u009d¾ôµ\u0007GTR\u000bãE?".length();
         char var1 = 7;
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var16 = var10001;
               int var10 = var10003;
               char[] var23;
               int var10004;
               if (var10003 <= 1) {
                  var23 = var10001;
                  var10004 = var6;
               } else {
                  var16 = var10001;
                  var10 = var10003;
                  if (var10003 <= var6) {
                     break label38;
                  }

                  var23 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                     case 0 -> 5;
                     case 1 -> 88;
                     case 2 -> 91;
                     case 3 -> 57;
                     case 4 -> 99;
                     case 5 -> 123;
                     default -> 46;
                  });
                  var6++;
                  if (var10 == 0) {
                     var10004 = var10;
                     var23 = var16;
                  } else {
                     if (var10 <= var6) {
                        break;
                     }

                     var23 = var16;
                     var10004 = var6;
                  }
               }
            }

            String var30 = new String(var16).intern();
            byte var14 = -1;
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[2];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -17904) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 85;
               case 1 -> 198;
               case 2 -> 137;
               case 3 -> 125;
               case 4 -> 75;
               case 5 -> 49;
               case 6 -> 65;
               case 7 -> 134;
               case 8 -> 199;
               case 9 -> 219;
               case 10 -> 55;
               case 11 -> 154;
               case 12 -> 238;
               case 13 -> 177;
               case 14 -> 17;
               case 15 -> 191;
               case 16 -> 93;
               case 17 -> 51;
               case 18 -> 58;
               case 19 -> 190;
               case 20 -> 162;
               case 21 -> 172;
               case 22 -> 69;
               case 23 -> 8;
               case 24 -> 230;
               case 25 -> 149;
               case 26 -> 105;
               case 27 -> 204;
               case 28 -> 150;
               case 29 -> 10;
               case 30 -> 70;
               case 31 -> 142;
               case 32 -> 179;
               case 33 -> 20;
               case 34 -> 99;
               case 35 -> 3;
               case 36 -> 245;
               case 37 -> 211;
               case 38 -> 48;
               case 39 -> 187;
               case 40 -> 233;
               case 41 -> 36;
               case 42 -> 61;
               case 43 -> 185;
               case 44 -> 102;
               case 45 -> 141;
               case 46 -> 213;
               case 47 -> 221;
               case 48 -> 112;
               case 49 -> 26;
               case 50 -> 19;
               case 51 -> 123;
               case 52 -> 107;
               case 53 -> 174;
               case 54 -> 14;
               case 55 -> 242;
               case 56 -> 78;
               case 57 -> 106;
               case 58 -> 220;
               case 59 -> 135;
               case 60 -> 208;
               case 61 -> 140;
               case 62 -> 84;
               case 63 -> 151;
               case 64 -> 67;
               case 65 -> 103;
               case 66 -> 234;
               case 67 -> 194;
               case 68 -> 21;
               case 69 -> 45;
               case 70 -> 131;
               case 71 -> 128;
               case 72 -> 139;
               case 73 -> 212;
               case 74 -> 1;
               case 75 -> 6;
               case 76 -> 114;
               case 77 -> 145;
               case 78 -> 127;
               case 79 -> 243;
               case 80 -> 4;
               case 81 -> 189;
               case 82 -> 82;
               case 83 -> 42;
               case 84 -> 109;
               case 85 -> 152;
               case 86 -> 15;
               case 87 -> 202;
               case 88 -> 77;
               case 89 -> 39;
               case 90 -> 40;
               case 91 -> 28;
               case 92 -> 171;
               case 93 -> 196;
               case 94 -> 62;
               case 95 -> 95;
               case 96 -> 229;
               case 97 -> 117;
               case 98 -> 25;
               case 99 -> 35;
               case 100 -> 248;
               case 101 -> 7;
               case 102 -> 13;
               case 103 -> 57;
               case 104 -> 226;
               case 105 -> 30;
               case 106 -> 130;
               case 107 -> 193;
               case 108 -> 232;
               case 109 -> 2;
               case 110 -> 110;
               case 111 -> 63;
               case 112 -> 247;
               case 113 -> 155;
               case 114 -> 34;
               case 115 -> 50;
               case 116 -> 167;
               case 117 -> 98;
               case 118 -> 166;
               case 119 -> 184;
               case 120 -> 163;
               case 121 -> 227;
               case 122 -> 236;
               case 123 -> 237;
               case 124 -> 218;
               case 125 -> 72;
               case 126 -> 31;
               case 127 -> 22;
               case 128 -> 56;
               case 129 -> 96;
               case 130 -> 24;
               case 131 -> 138;
               case 132 -> 122;
               case 133 -> 27;
               case 134 -> 0;
               case 135 -> 88;
               case 136 -> 148;
               case 137 -> 129;
               case 138 -> 104;
               case 139 -> 54;
               case 140 -> 66;
               case 141 -> 153;
               case 142 -> 231;
               case 143 -> 146;
               case 144 -> 115;
               case 145 -> 203;
               case 146 -> 235;
               case 147 -> 246;
               case 148 -> 120;
               case 149 -> 52;
               case 150 -> 68;
               case 151 -> 47;
               case 152 -> 251;
               case 153 -> 133;
               case 154 -> 183;
               case 155 -> 249;
               case 156 -> 11;
               case 157 -> 23;
               case 158 -> 116;
               case 159 -> 83;
               case 160 -> 76;
               case 161 -> 175;
               case 162 -> 178;
               case 163 -> 201;
               case 164 -> 180;
               case 165 -> 126;
               case 166 -> 205;
               case 167 -> 41;
               case 168 -> 156;
               case 169 -> 159;
               case 170 -> 169;
               case 171 -> 207;
               case 172 -> 46;
               case 173 -> 164;
               case 174 -> 121;
               case 175 -> 254;
               case 176 -> 170;
               case 177 -> 252;
               case 178 -> 160;
               case 179 -> 215;
               case 180 -> 90;
               case 181 -> 86;
               case 182 -> 181;
               case 183 -> 32;
               case 184 -> 124;
               case 185 -> 94;
               case 186 -> 12;
               case 187 -> 111;
               case 188 -> 173;
               case 189 -> 60;
               case 190 -> 244;
               case 191 -> 157;
               case 192 -> 29;
               case 193 -> 214;
               case 194 -> 165;
               case 195 -> 182;
               case 196 -> 89;
               case 197 -> 113;
               case 198 -> 71;
               case 199 -> 216;
               case 200 -> 158;
               case 201 -> 143;
               case 202 -> 206;
               case 203 -> 144;
               case 204 -> 224;
               case 205 -> 200;
               case 206 -> 5;
               case 207 -> 168;
               case 208 -> 176;
               case 209 -> 188;
               case 210 -> 92;
               case 211 -> 228;
               case 212 -> 225;
               case 213 -> 222;
               case 214 -> 147;
               case 215 -> 9;
               case 216 -> 44;
               case 217 -> 59;
               case 218 -> 33;
               case 219 -> 18;
               case 220 -> 119;
               case 221 -> 192;
               case 222 -> 43;
               case 223 -> 81;
               case 224 -> 241;
               case 225 -> 209;
               case 226 -> 97;
               case 227 -> 118;
               case 228 -> 74;
               case 229 -> 73;
               case 230 -> 239;
               case 231 -> 255;
               case 232 -> 186;
               case 233 -> 217;
               case 234 -> 197;
               case 235 -> 53;
               case 236 -> 16;
               case 237 -> 91;
               case 238 -> 38;
               case 239 -> 64;
               case 240 -> 80;
               case 241 -> 253;
               case 242 -> 37;
               case 243 -> 210;
               case 244 -> 100;
               case 245 -> 250;
               case 246 -> 108;
               case 247 -> 161;
               case 248 -> 195;
               case 249 -> 132;
               case 250 -> 101;
               case 251 -> 240;
               case 252 -> 87;
               case 253 -> 136;
               case 254 -> 223;
               default -> 79;
            };
            int var10;
            int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
            if (var6 < 0) {
               var6 += 256;
            }

            int var7 = ((var10 & 65535) >>> 8) - var5;
            if (var7 < 0) {
               var7 += 256;
            }

            for (int var8 = 0; var8 < var4.length; var8++) {
               int var9 = var8 % 2;
               char var10002 = var4[var8];
               if (var9 == 0) {
                  var4[var8] = (char)(var10002 ^ var6);
                  var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
               } else {
                  var4[var8] = (char)(var10002 ^ var7);
                  var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
               }
            }

            b[var3] = new String(var4).intern();
         }

         return b[var3];
      }
   }
}
