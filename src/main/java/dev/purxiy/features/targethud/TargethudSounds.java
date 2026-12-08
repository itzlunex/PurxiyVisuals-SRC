package dev.purxiy.features.targethud;

import dev.purxiy.loader.fabric.module.ModuleHelper_M;
import dev.purxiy.gfx.GfxPurxiyHUD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1531;
import net.minecraft.class_1665;
import net.minecraft.class_1675;
import net.minecraft.class_1676;
import net.minecraft.class_1683;
import net.minecraft.class_1684;
import net.minecraft.class_1686;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_9236;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import javax.annotation.Nullable;

public final class TargethudSounds {
   private static final float Y = 0.25F;
   private static final float N = 0.6F;
   private static final float E = 6.0F;
   public static final float p = 2.4F;
   private static final float S = 0.9F;
   private static final float X = 3.0F;
   private static final int Q;
   private static final float H = 300.0F;
   private static final double I = 32.0;
   private static final Map<UUID, TargethudHelper_P> j;
   private static final List<TargethudSounds.r> s;
   @Nullable
   private static class_1309 F;
   private static float G;
   private static float n;
   private static float t;
   @Nullable
   private static class_1309 M;
   private static float m;
   @Nullable
   private static class_638 J;
   private static float R;
   private static long W;
   private static float U;
   private static float T;
   private static float w;
   private static TargetHud C;
   private static final long[] a;
   private static final Integer[] b;

   private TargethudSounds() {
   }

   @Nullable
   public static class_1309 target() {
      return F;
   }

   public static float acquiredAt() {
      return G;
   }

   public static float fightAt() {
      return t;
   }

   public static TargethudHelper_P stats(class_1309 var0) {
      return j.computeIfAbsent(var0.method_5667(), TargethudHelper_P::new);
   }

   private static TargetHud b() {
      return C;
   }

   private static boolean q(long var0) {
      TargetHud var3 = b();
      boolean var2 = false;
      TargetHud var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      return var10000.enabled() && J != null;
   }

   private static float a() {
      return GfxPurxiyHUD.get().time();
   }

   static void tick(class_310 var0) {
      long var1 = 111590856932527L;
      long var3 = var1 ^ 120443088785798L;
      long var5 = var1 ^ 57698479579932L;
      long var7 = var1 ^ 82411243809898L;
      float var11 = a();
      float var12 = R == 0.0F ? 0.05F : Math.max(0.0F, Math.min(0.25F, var11 - R));
      R = var11;
      W++;
      if (var0.field_1687 != J) {
         a_void();
         J = var0.field_1687;
      }

      class_746 var13 = var0.field_1724;
      TargetHud var14 = b();
      if (var14 != null && var14.enabled() && var13 != null && J != null) {
         z(var13, var3, var11);
         u(var5, var0, var13, var14, var11);
         if (F != null) {
            p(F, var11, var12, var7);
         }

         TargethudHelper_K.tick(var12, var13, F, var14::detects, var11);
         if (var11 - w > 30.0F) {
            w = var11;
            j.values().removeIf(var3x -> {
               boolean var4 = false;
               return var11 - var3x.V > 300.0F && (F == null || !F.method_5667().equals(var3x.h));
            });
         }
      } else {
         F = null;
         M = null;
         s.clear();
      }
   }

   private static void a_void() {
      j.clear();
      s.clear();
      F = null;
      M = null;
      t = -1000.0F;
      TargethudHelper_K.reset();
   }

   private static void u(long var0, class_310 var2, class_746 var3, TargetHud var4, float var5) {
      byte var32 = 0;
      float var24 = 0.0F;
      float var33 = 0.0F;
      float var29 = 0.0F;
      int var6;
      int var7;
      int var8;
      byte var18;
      class_1309 var22;
      label179: {
         label182: {
            long var10001 = var0 ^ 72012209855173L;
            var6 = (int)((var0 ^ 72012209855173L) >>> 48);
            var7 = (int)((var0 ^ 72012209855173L) << 16 >>> 48);
            var8 = (int)(var10001 << 32 >>> 32);
            int var9 = (int)((var0 ^ 47053758822234L) >>> 48);
            long var10 = (var0 ^ 47053758822234L) << 16 >>> 16;
            long var12 = var0 ^ 120086985056622L;
            long var14 = var0 ^ 101939679809241L;
            long var16 = var0 ^ 46920184835999L;
            class_1309 var19 = o(var2, var3, (short)var9, var4, var10);
            var18 = 0;
            var22 = var19;
            if (var18 == 0) {
               if (var19 == null) {
                  M = null;
                  if (var18 == 0) {
                     break label182;
                  }
               }

               var22 = var19;
            }

            byte var31 = var18;
            if (var0 > 0L) {
               if (var18 == 0) {
                  if (var22 == F) {
                     n = var5;
                     M = null;
                     if (var18 == 0) {
                        break label182;
                     }
                  }

                  var22 = F;
               }

               var31 = var18;
            }

            label163: {
               label162: {
                  label161: {
                     if (var31 == 0) {
                        if (var22 != null) {
                           var22 = F;
                           var32 = var18;
                           if (var0 < 0L) {
                              break label163;
                           }

                           if (var18 != 0) {
                              break label162;
                           }

                           if (!o(var12, F, var5)) {
                              break label161;
                           }
                        }

                        var22 = var19;
                     }

                     l(var22, var5, var16);
                     if (var18 == 0) {
                        break label182;
                     }
                  }

                  var22 = F;
               }

               var32 = var18;
            }

            if (var32 != 0) {
               break label179;
            }

            if (!z(var14, var22, var5)) {
               label144: {
                  var22 = M;
                  if (var18 == 0) {
                     if (M == var19) {
                        break label144;
                     }

                     var22 = var19;
                  }

                  M = var22;
                  m = var5;
               }

               label138: {
                  var24 = var5;
                  if (var0 >= 1L) {
                     var33 = m;
                     if (var18 != 0) {
                        break label138;
                     }

                     var24 = var5 - m;
                  }

                  var33 = j(var5, (char)var6, (char)var7, var8) ? 0.6F : 0.25F;
               }

               if (var24 >= var33) {
                  l(var19, var5, var16);
               }
            }
         }

         var22 = F;
      }

      class_1309 var20 = var22;
      var22 = var20;
      if (var18 == 0) {
         if (var20 == null) {
            return;
         }

         var22 = var20;
      }

      label128: {
         label127: {
            label186: {
               TargethudHelper_P var21 = stats(var22);
               float var37;
               int var26 = (var37 = var21.O - G) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
               if (var18 == 0) {
                  if (var26 >= 0) {
                     float var38;
                     int var27 = (var38 = var5 - var21.O - 2.4F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                     if (var0 > 1L) {
                        if (var27 <= 0) {
                           return;
                        }

                        T();
                        var27 = var18;
                     }

                     if (var27 == 0) {
                        return;
                     }
                  }

                  var22 = var20;
                  if (var18 != 0) {
                     break label186;
                  }

                  var26 = ((var20.method_31481()) ? 1 : 0);
               }

               if (var26 != 0) {
                  break label127;
               }

               var22 = var20;
            }

            if (var22.method_73183() == var2.field_1687) {
               break label128;
            }
         }

         T();
         if (var18 == 0) {
            return;
         }
      }

      float var34;
      label106: {
         label188: {
            var29 = var3.method_5739(var20);
            var34 = var4.range();
            if (var0 >= 1L) {
               if (var18 != 0) {
                  break label106;
               }

               var34 *= 1.5F;
               if (var0 <= 1L) {
                  break label188;
               }

               var34 += 4.0F;
            }

            if (var29 > var34) {
               T();
               if (var18 == 0) {
                  return;
               }
            }

            var29 = var5;
            var34 = n;
         }

         var29 -= var34;
         var34 = var4.holdSeconds();
      }

      float var39;
      int var30 = (var39 = var29 - var34) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
      byte var36 = var18;
      if (var0 >= 0L) {
         if (var18 == 0) {
            if (var30 <= 0) {
               return;
            }

            var30 = ((var4.locksInFights()) ? 1 : 0);
         }

         var36 = var18;
      }

      label85: {
         if (var36 == 0) {
            if (var30 == 0) {
               break label85;
            }

            var30 = ((j(var5, (char)var6, (char)var7, var8)) ? 1 : 0);
         }

         if (var30 != 0) {
            return;
         }
      }

      T();
   }

   private static boolean o(long var0, class_1309 var2, float var3) {
      TargethudHelper_P var5 = stats(var2);
      boolean var4 = false;
      float var10000 = var5.O;
      float var10001 = G;
      if (!var4) {
         if (!(var5.O >= G)) {
            return var2.method_31481();
         }

         var10000 = var3 - var5.O;
         var10001 = 0.9F;
      }

      float var7;
      int var6 = (var7 = var10000 - var10001) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      if (!var4) {
         var6 = var6 > 0 ? 1 : 0;
      }

      return var6 != 0;
   }

   private static boolean z(long var0, class_1309 var2, float var3) {
      TargethudHelper_P var5 = stats(var2);
      boolean var4 = false;
      float var10000 = var5.O;
      if (!var4) {
         float var10001 = G;
         if (var0 > 1L) {
            if (!(var5.O >= G)) {
               return false;
            }

            var10000 = var3;
            var10001 = var5.O;
         }

         var10000 -= var10001;
      }

      float var7;
      int var6 = (var7 = var10000 - 0.9F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      if (var4) {
         return var6 != 0;
      } else {
         return (var6 <= 0 );
      }
   }

   private static boolean j(float var0, char var1, char var2, int var3) {
      boolean var6 = false;
      return var0 - t < 6.0F;
   }

   private static void l(class_1309 var0, float var1, long var2) {
      boolean var4 = false;
      if (var2 >= 0L) {
         if (var0 != F) {
            F = var0;
            G = var1;
            t = -1000.0F;
         }

         n = var1;
         M = null;
         stats(var0).V = var1;
      }
   }

   private static void T() {
      F = null;
      M = null;
      t = -1000.0F;
   }

   @Nullable
   private static class_1309 o(class_310 var0, class_746 var1, short var2, TargetHud var3, long var4) {
      long var6 = (long)var2 << 48 | var4 << 16 >>> 16;
      long var8 = var6 ^ 98882009610461L;
      long var10 = (var6 ^ 50609404624518L) >>> 16;
      int var12 = (int)((var6 ^ 50609404624518L) << 48 >>> 48);
      class_1297 var17 = var0.method_1560();
      boolean var16 = false;
      if (var17 != null && J != null) {
         double var36 = 0.0;
         Object var10000;
         class_1309 var18 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(ModuleHelper_M.l.MACE);
         var10000 = var18;
         label79:
         if (!var16) {
            if (var18 != null) {
               var10000 = var1;
               if (var16) {
                  break label79;
               }

               if (L(var10, (short)var12, var1, var3, var18)) {
                  return var18;
               }
            }

            var10000 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(ModuleHelper_M.l.LANCE);
         }

         Object var19 = var10000;
         var10000 = var19;
         label72:
         if (!var16) {
            if (var19 != null) {
               var10000 = var1;
               if (var16) {
                  break label72;
               }

               if (L(var10, (short)var12, var1, var3, (class_1297)var19)) {
                  return (class_1309)var19;
               }
            }

            var10000 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(ModuleHelper_M.l.AURA);
         }

         Object var20 = var10000;
         if (var20 != null) {
            if (var16) {
               return var1;
            }

            if (L(var10, (short)var12, var1, var3, (class_1297)var20)) {
               return (class_1309)var20;
            }
         }

         double var21;
         class_243 var23;
         class_243 var24;
         class_243 var25;
         label57: {
            var21 = (double)var3.range();
            var23 = var17.method_5836(1.0F);
            var24 = var17.method_5828(1.0F);
            var25 = var23.method_1031(var24.field_1352 * var21, var24.field_1351 * var21, var24.field_1350 * var21);
            class_3965 var26 = J.method_17742(new class_3959(var23, var25, class_3960.field_17558, class_242.field_1348, var17));
            var10000 = var26;
            if (!var16) {
               if (var26.method_17783() == class_240.field_1333) {
                  var36 = var21 * var21;
                  break label57;
               }

               var10000 = var26;
            }

            var36 = ((net.minecraft.class_239)var10000).method_17784().method_1025(var23);
         }

         double var27 = var36;
         class_238 var29 = var17.method_5829().method_18804(var24.method_1021(var21)).method_1014(1.0);
         class_3966 var30 = class_1675.method_18075(var17, var23, var25, var29, var4x -> {
            long var5 = (var8 ^ 131845439817307L) >>> 16;
            int var7 = (int)((var8 ^ 131845439817307L) << 48 >>> 48);
            return L(var5, (short)var7, var1, var3, var4x);
         }, var27);
         var10000 = var30;
         if (!var16) {
            if (var30 == null) {
               return null;
            }

            var10000 = var30;
         }

         class_1297 var32 = ((class_3966)var10000).method_17782();
         if (var16) {
            return (class_1309)var32;
         } else {
            return var32 instanceof class_1309 ? (class_1309)var32 : null;
         }
      } else {
         return null;
      }
   }

   private static boolean L(long var0, short var2, class_746 var3, TargetHud var4, class_1297 var5) {
      long var6 = var0 << 16 | (long)var2 << 48 >>> 48;
      boolean var8 = false;
      if (var5 instanceof class_1309 var9) {
         class_1309 var10000 = var9;
         boolean var10001 = false;
         if (var0 > 0L) {
            if (true) {
               if (var9 == var3) {
                  return false;
               }

               var10000 = var9;
            }

            var10001 = false;
         }

         if (var0 > 1L) {
            if (!var10001) {
               if (!var10000.method_5805()) {
                  return false;
               }

               var10000 = var9;
            }

            var10001 = false;
         }

         if (var2 <= 0) {
            if (!var10001) {
               if (var10000.method_7325()) {
                  return false;
               }

               var10000 = var9;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 instanceof class_1531) {
               return false;
            }

            var10000 = var9;
         }

         boolean var10 = var10000.method_5756(var3);
         var10001 = false;
         if (var0 >= 0L) {
            if (true) {
               if (var10) {
                  return false;
               }

               var10 = var4.includesMobs();
            }

            var10001 = false;
         }

         if (var10001) {
            return var10;
         }

         if (var10 || var9 instanceof class_11890) {
            return true;
         }
      }

      return false;
   }

   private static void p(class_1309 var0, float var1, float var2, long var3) {
      class_1799 var10 = null;
      byte var11 = 0;
      int var13 = 0;
      TargethudHelper_P var14 = null;
      long var5 = var3 ^ 101728247249533L;
      TargethudHelper_P var8 = stats(var0);
      byte var7 = 0;
      var8.V = var1;
      class_1309 var10000 = var0;
      if (var7 == 0) {
         if (var0.method_29504()) {
            v(var5, var0, var1);
            return;
         }

         var10000 = var0;
      }

      label87: {
         if (var7 == 0) {
            if (!var10000.method_6115()) {
               var10 = class_1799.field_8037;
               break label87;
            }

            var10000 = var0;
         }

         var10 = var10000.method_6030();
      }

      label81: {
         label80: {
            short var15;
            label79: {
               label91: {
                  label77: {
                     label92: {
                        label93: {
                           class_1799 var9 = var10;
                           var11 = var7;
                           if (var3 > 0L) {
                              if (var7 == 0) {
                                 label95: {
                                    class_1799 var12 = var9;
                                    if (var3 > 1L) {
                                       if (var9.method_31574(class_1802.field_8463)) {
                                          break label95;
                                       }

                                       var12 = var9;
                                    }

                                    var13 = ((var12.method_31574(class_1802.field_8367)) ? 1 : 0);
                                    var15 = var7;
                                    if (var3 < 0L) {
                                       break label77;
                                    }

                                    if (var7 != 0) {
                                       break label92;
                                    }

                                    if (var13 == 0) {
                                       break label93;
                                    }
                                 }

                                 var8.k++;
                              }

                              var11 = var7;
                           }

                           if (var3 < 0L) {
                              break label81;
                           }

                           if (var11 == 0) {
                              break label80;
                           }
                        }

                        var14 = var8;
                        var15 = var7;
                        if (var3 < 0L) {
                           break label79;
                        }

                        if (var7 != 0) {
                           break label91;
                        }

                        var13 = var8.k;
                     }

                     var15 = 13652;
                     long var10002 = 1375981632786419780L ^ var3;
                     var15 = (byte)28;
                  }

                  if (var13 >= var15) {
                     var8.z++;
                     var8.l = var1;
                     TargethudHelper_K.gapple();
                  }

                  var14 = var8;
               }

               var15 = 0;
            }

            var14.k = var15;
         }

         var11 = ((var0.method_6039()) ? (byte)1 : (byte)0);
      }

      if (var11 != 0) {
         TargethudHelper_K.blocking(var2);
      }
   }

   private static void v(long var0, class_1309 var2, float var3) {
      TargethudHelper_P var4 = stats(var2);
      if (var3 - var4.O > 3.4F) {
         var4.died(var3);
      }
   }

   private static void z(class_746 var0, long var1, float var3) {
      class_1297 var14 = null;
      Iterator var5 = s.iterator();
      byte var4 = 0;

      while (true) {
         label224:
         while (true) {
            int var10000 = ((var5.hasNext()) ? 1 : 0);

            class_1676 var7;
            while (true) {
               TargethudSounds.r var6;
               while (true) {
                  if (var10000 == 0) {
                     break label224;
                  }

                  var6 = (TargethudSounds.r)var5.next();
                  var10000 = var4;
                  if (var1 >= 0L) {
                     if (var4 != 0) {
                        break;
                     }

                     long var20;
                     var10000 = (var20 = var6.tick() - W) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                  }

                  label231: {
                     if (var1 >= 1L) {
                        if (var10000 < 0) {
                           break label231;
                        }

                        var10000 = var4;
                     }

                     if (var1 < 1L) {
                        continue;
                     }

                     if (var10000 == 0) {
                        continue label224;
                     }
                  }

                  var5.remove();
                  break;
               }

               var7 = var6.projectile();
               class_1297 var9 = var7.method_24921();
               var14 = var9;
               if (var4 != 0) {
                  break;
               }

               var10000 = ((var9 instanceof class_1309) ? 1 : 0);
               if (var1 >= 0L) {
                  if (var10000 == 0) {
                     continue label224;
                  }

                  var14 = var9;
                  break;
               }
            }

            class_1309 var8 = (class_1309)var14;
            double var21;
            var10000 = (var21 = var8.method_5858(var0) - 1024.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
            if (var4 == 0) {
               var10000 = var10000 < 0 ? 1 : 0;
            }

            label197: {
               label232: {
                  int var13 = var10000;
                  TargethudHelper_P var10 = stats(var8);
                  var10.V = var3;
                  class_1676 var16 = var7;
                  byte var10001 = var4;
                  if (var1 > 0L) {
                     if (var4 == 0) {
                        if (var7 instanceof class_1686 var11) {
                           byte var12 = ((TargethudHelper_K.healing(var11.method_7495())) ? (byte)1 : (byte)0);
                           var10.C++;
                           var10.v = var3;
                           var10000 = var12;
                           var10001 = var4;
                           if (var1 >= 0L) {
                              if (var4 == 0) {
                                 if (var12 != 0) {
                                    var10.m++;
                                 }

                                 var10000 = var13;
                              }

                              var10001 = var4;
                           }

                           label188: {
                              if (var10001 == 0) {
                                 if (var10000 == 0) {
                                    break label188;
                                 }

                                 var10000 = var12;
                              }

                              TargethudHelper_K.potion((var10000) != 0);
                           }

                           var10000 = var4;
                           if (var1 < 1L) {
                              break label197;
                           }

                           if (var4 == 0) {
                              break label232;
                           }
                        }

                        var16 = var7;
                     }

                     var10001 = var4;
                  }

                  if (var1 >= 0L) {
                     if (var10001 == 0) {
                        label236: {
                           var10000 = ((var16 instanceof class_1683) ? 1 : 0);
                           if (var1 >= 0L) {
                              if (var10000 == 0) {
                                 break label236;
                              }

                              var10.J++;
                              var10000 = var4;
                           }

                           if (var1 > 1L) {
                              if (var10000 == 0) {
                                 var10.v = var3;
                                 var10000 = var13;
                                 if (var1 <= 1L) {
                                    break label197;
                                 }

                                 if (var13 == 0) {
                                    break label232;
                                 }

                                 TargethudHelper_K.xpBottle();
                              }

                              var10000 = var4;
                           }

                           if (var1 <= 0L) {
                              break label197;
                           }

                           if (var10000 == 0) {
                              break label232;
                           }
                        }

                        var16 = var7;
                     }

                     var10001 = var4;
                  }

                  if (var1 > 0L) {
                     if (var10001 == 0) {
                        label239: {
                           var10000 = ((var16 instanceof class_1684) ? 1 : 0);
                           if (var1 > 1L) {
                              if (var10000 == 0) {
                                 break label239;
                              }

                              var10.M++;
                              var10000 = var4;
                           }

                           if (var1 > 1L) {
                              if (var10000 == 0) {
                                 var10.v = var3;
                                 var10000 = var13;
                                 if (var1 < 1L) {
                                    break label197;
                                 }

                                 if (var13 == 0) {
                                    break label232;
                                 }

                                 TargethudHelper_K.pearl();
                              }

                              var10000 = var4;
                           }

                           if (var1 <= 1L) {
                              break label197;
                           }

                           if (var10000 == 0) {
                              break label232;
                           }
                        }

                        var16 = var7;
                     }

                     var10001 = var4;
                  }

                  if (var10001 == 0) {
                     label241: {
                        var10000 = ((var16 instanceof class_9236) ? 1 : 0);
                        if (var1 > 1L) {
                           if (var10000 == 0) {
                              break label241;
                           }

                           var10.F++;
                           var10000 = var4;
                        }

                        if (var1 > 1L) {
                           if (var10000 == 0) {
                              var10.v = var3;
                              var10000 = var13;
                              if (var1 <= 0L) {
                                 break label197;
                              }

                              if (var13 == 0) {
                                 break label232;
                              }

                              TargethudHelper_K.windCharge();
                           }

                           var10000 = var4;
                        }

                        if (var1 <= 1L) {
                           break label197;
                        }

                        if (var10000 == 0) {
                           break label232;
                        }
                     }

                     var16 = var7;
                  }

                  var10000 = ((var16 instanceof class_1665) ? 1 : 0);
                  if (var1 < 1L) {
                     break label197;
                  }

                  if (var10000 != 0) {
                     var10.Y++;
                  }
               }

               var10000 = var4;
            }

            if (var10000 != 0) {
               break;
            }
         }

         if (var1 > 1L) {
            return;
         }
      }
   }

   static void onEntityLoad(class_1297 var0) {
      long var1 = 60971787241183L;
      long var3 = var1 ^ 116686266686758L;
      class_746 var5 = class_310.method_1551().field_1724;
      if (q(var3) && var5 != null) {
         if (var0 instanceof class_1676 var6) {
            s.add(new TargethudSounds.r(var6, W));
         } else if (var0 instanceof class_1511 && var0.method_5858(var5) < 256.0) {
            TargethudHelper_K.crystalPlaced();
         }
      }
   }

   static void onAttack(class_1297 var0) {
      long var1 = 134016008764171L;
      long var3 = var1 ^ 2522226461479L;
      long var5 = var1 ^ 40369242317042L;
      long var7 = (var1 ^ 48566711840100L) >>> 16;
      int var9 = (int)((var1 ^ 48566711840100L) << 48 >>> 48);
      class_310 var10 = class_310.method_1551();
      class_746 var11 = var10.field_1724;
      TargetHud var12 = b();
      if (q(var5) && var11 != null && var0 instanceof class_1309 var13 && L(var7, (short)var9, var11, var12, var13)) {
         float var14 = a();
         U = var14;
         class_10590 var15 = (class_10590)var11.method_6047().method_58694(class_9334.field_55878);
         T = var15 != null ? var15.comp_3602() : 0.0F;
         if (var13 == F) {
            n = var14;
         } else if (var12.locksInFights()) {
            l(var13, var14, var3);
         }

         return;
      }
   }

   public static void onEntityEvent(@Nullable class_1297 var0, byte var1) {
      long var2 = 111948095127576L;
      long var4 = var2 ^ 51125647049577L;
      long var6 = var2 ^ 25132537047712L;
      long var8 = var2 ^ 62142953823201L;
      if (q(var8) && var0 instanceof class_1309 var10) {
         float var11 = a();
         switch (var1) {
            case 2:
               if (K(var10, var4)) {
                  TargethudHelper_K.spearHit();
               }
               break;
            case 3:
               v(var6, var10, var11);
               break;
            case 35:
               TargethudHelper_P var12 = stats(var10);
               var12.s++;
               var12.q = var11;
               var12.V = var11;
               if (K(var10, var4)) {
                  TargethudHelper_K.totemPop();
               }
               break;
            case 49:
            case 50:
            case 51:
            case 52:
               stats(var10).S[var1 - 49] = var11;
         }
      }
   }

   public static void onDamage(@Nullable class_1297 var0, class_6880<class_8110> var1, int var2) {
      long var3 = 119368937693365L;
      long var5 = var3 ^ 43155082273732L;
      long var7 = var3 ^ 54720129497932L;
      long var9 = var3 ^ 31665535850373L;
      class_310 var11 = class_310.method_1551();
      class_746 var12 = var11.field_1724;
      if (q(var7) && var12 != null && J != null && var0 instanceof class_1309 var13) {
         float var14 = a();
         if (var13 == var12 || K(var13, var5)) {
            if (var1.method_40225(class_8111.field_42332) || var1.method_40225(class_8111.field_42331) || var1.method_40225(class_8111.field_42334)) {
               TargethudHelper_K.explosion();
            } else if (var1.method_40225(class_8111.field_52431)) {
               TargethudHelper_K.maceSmash();
            } else if (var1.method_40225(class_8111.field_63287)) {
               TargethudHelper_K.spearHit();
            } else if (var1.method_40225(class_8111.field_42321) || var1.method_40225(class_8111.field_42322)) {
               TargethudHelper_K.arrowHit();
            } else if (var1.method_40225(class_8111.field_42320)) {
               TargethudHelper_K.melee();
            }
         }

         class_1297 var15 = var2 >= 0 ? J.method_8469(var2) : null;
         boolean var16 = var1.method_40225(class_8111.field_42321) || var1.method_40225(class_8111.field_42322);
         if (var15 == var12 && var13 != var12) {
            TargethudHelper_P var19 = stats(var13);
            var19.n++;
            if (var16) {
               var19.R++;
            } else {
               var19.U = var14 - var19.a > 3.0F ? 1 : var19.U + 1;
               var19.d = Math.max(var19.d, var19.U);
            }

            var19.a = var14;
            var19.V = var14;
            V(var12, var13, var14, var9);
         } else if (var13 == var12 && var15 instanceof class_1309 var17 && var17 != var12) {
            TargethudHelper_P var18 = stats(var17);
            var18.w++;
            var18.U = 0;
            var18.o = var14;
            var18.V = var14;
            V(var12, var17, var14, var9);
         }
      }
   }

   public static void onSound(class_6880<class_3414> var0, double var1, double var3, double var5) {
      long var7 = 46517173241750L;
      long var9 = var7 ^ 69439655886761L;
      long var11 = var7 ^ 130956326853743L;
      class_1309 var13 = F;
      if (q(var11) && var13 != null && var0.comp_349() == class_3417.field_15239.comp_349() && !(var13.method_5649(var1, var3, var5) > 2.5)) {
         float var14 = a();
         float var15 = var14 - U < 1.5F && T > 0.0F ? T : 5.0F;
         class_10707 var16 = shield(var13);
         if (var16 != null) {
            var15 *= var16.comp_3587();
         }

         TargethudHelper_P var17 = stats(var13);
         var17.B = var14;
         var17.e = var14 + var15 + M(var9);
         TargethudHelper_K.shieldDisabled();
      }
   }

   private static void V(class_746 var0, class_1309 var1, float var2, long var3) {
      float var19 = 0.0F;
      int var5;
      int var6;
      int var7;
      long var8;
      long var10;
      int var12;
      TargetHud var17;
      boolean var10000;
      label56: {
         label59: {
            long var10001 = var3 ^ 105718742446662L;
            var5 = (int)((var3 ^ 105718742446662L) >>> 48);
            var6 = (int)((var3 ^ 105718742446662L) << 16 >>> 48);
            var7 = (int)(var10001 << 32 >>> 32);
            var8 = var3 ^ 13143721232156L;
            var10 = (var3 ^ 41321127944543L) >>> 16;
            var12 = (int)((var3 ^ 41321127944543L) << 48 >>> 48);
            boolean var16 = false;
            var17 = b();
            if (true) {
               if (var1 != F) {
                  break label59;
               }

               t = var2;
            }

            var10000 = false;
            if (var3 < 1L) {
               break label56;
            }

            if (true) {
               return;
            }
         }

         var10000 = var17.locksInFights();
      }

      if (var10000) {
         Object var18 = var0;
         char var20 = '\u0000';
         if (var3 >= 1L) {
            if (true) {
               if (!L(var10, (short)var12, var0, var17, var1)) {
                  return;
               }

               var18 = F;
            }

            var20 = '\u0000';
         }

         label36: {
            if (var20 == 0) {
               if (var18 != null) {
                  var19 = var2;
                  var20 = '\u0000';
                  if (var3 > 0L) {
                     if (false) {
                        break label36;
                     }

                     var20 = (char)var5;
                  }

                  if (j(var2, var20, (char)var6, var7)) {
                     return;
                  }
               }

               var18 = var1;
            }

            l((class_1309)var18, var2, var8);
            var19 = var2;
         }

         t = var19;
      }
   }

   private static boolean K(class_1297 var0, long var1) {
      class_746 var4 = class_310.method_1551().field_1724;
      boolean var3 = false;
      Object var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var10000 = var0;
      }

      double var6;
      int var5 = (var6 = ((class_1297)var10000).method_5858(var4) - 1024.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var3) {
         return var5 != 0;
      } else {
         return (var5 < 0 );
      }
   }

   @Nullable
   public static class_10707 shield(class_1309 var0) {
      class_10707 var1 = (class_10707)var0.method_6079().method_58694(class_9334.field_56396);
      return var1 != null ? var1 : (class_10707)var0.method_6047().method_58694(class_9334.field_56396);
   }

   private static float M(long var0) {
      class_310 var3 = class_310.method_1551();
      boolean var2 = false;
      class_310 var10000 = var3;
      boolean var10001 = var2;
      if (var0 >= 1L) {
         if (!var2) {
            if (var3.method_1562() == null) {
               return 0.0F;
            }

            var10000 = var3;
         }

         var10001 = var2;
      }

      if (var0 >= 0L) {
         if (!var10001) {
            if (var10000.field_1724 == null) {
               return 0.0F;
            }

            var10000 = var3;
         }

         var10001 = var2;
      }

      if (!var10001) {
         if (var10000.method_1496()) {
            return 0.0F;
         }

         var10000 = var3;
      }

      class_640 var4 = var10000.method_1562().method_2871(var3.field_1724.method_5667());
      return var4 == null ? 0.0F : Math.min(0.5F, (float)var4.method_2959() / 2000.0F);
   }

   static void install(TargetHud var0) {
      C = var0;
   }

   static void disposeOwnedState() {
      a();
      C = null;
      J = null;
      R = 0.0F;
   }

   static {
      long var0 = 62420620158009L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "hÆÚõæÞS\u000e¬GÎm@Üä¤";
      int var5 = "hÆÚõæÞS\u000e¬GÎm@Üä¤".length();
      int var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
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
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      a = var6;
      b = new Integer[2];
      short var10000 = 767;
      Q = 28;
      j = new HashMap<>();
      s = new ArrayList<>();
      G = -1000.0F;
      n = -1000.0F;
      t = -1000.0F;
      U = -1000.0F;
   }

   private static record r(class_1676 w, long L) {
      public class_1676 projectile() {
         return this.w;
      }

      public long tick() {
         return this.L;
      }
   }
}
