package dev.purxiy.features.knife;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_1011;
import net.minecraft.class_11902;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifeDraw {
   private static final float y = 0.004166667F;
   private static final float pv = 1.15F;
   private static final float p7 = 0.06F;
   private static final float p4 = 0.12F;
   private static final float H = 0.09F;
   private static final float st = 0.2F;
   private static final float r = 0.32F;
   private static final float o = 0.17F;
   private static final float K = 2.5F;
   private static final float pG = 1.1F;
   private static final float B = 2.0F;
   private static final double Z = 0.0016;
   @Nullable
   private static Object pr;
   @Nullable
   private static String ph;
   @Nullable
   private static KnifeClip.h b;
   @Nullable
   private static KnifeListener_H g;
   private static long x;
   private static float O;
   private static Random m;
   @Nullable
   private static KnifeClip.u pq;
   private static KnifeDraw.Inner_s pD;
   private static float pZ;
   private static float T;
   private static int sC;
   private static boolean pa;
   private static boolean V;
   private static boolean pk;
   private static float pd;
   private static float pi;
   @Nullable
   private static class_1297 pW;
   @Nullable
   private static class_243 pt;
   private static final KnifeISO885912 N;
   private static final KnifeISO885912 pe;
   private static final KnifeISO885912 M;
   private static final KnifeISO885912 sR;
   private static final KnifeISO885912 a;
   private static final KnifeISO885912 sg;
   private static final KnifeISO885912 p3;
   private static final Quaternionf pM;
   private static final Quaternionf pJ;
   private static final Quaternionf sf;
   private static final Quaternionf E;
   private static final Quaternionf s3;
   private static final Vector3f w;
   private static final Vector3f sG;
   private static final Vector3f p6;
   private static final Vector3f pL;
   private static final Vector3f sZ;
   private static final Vector3f S;
   private static final Vector3f ps;
   private static final Vector3f sw;
   private static final Quaternionf R;
   private static final Quaternionf pl;
   private static float sp;
   private static float pp;
   private static final Vector3f U;
   private static final Vector3f sK;
   private static final Vector3f pz;
   private static float p9;
   private static float pg;
   private static float sJ;
   private static float h;
   private static float pB;
   private static float sU;
   private static boolean sl;
   private static final dev.purxiy.core.asset.AssetHelper_O pY;
   private static final dev.purxiy.core.asset.AssetHelper_O A;
   private static final dev.purxiy.core.asset.AssetHelper_O C;
   private static final dev.purxiy.core.asset.AssetHelper_O s_;
   private static final dev.purxiy.core.asset.AssetHelper_O pI;
   private static final dev.purxiy.core.asset.AssetHelper_O sE;
   private static final dev.purxiy.core.asset.AssetHelper_O pR;
   private static final dev.purxiy.core.asset.AssetHelper_O se;
   private static final dev.purxiy.core.asset.AssetHelper_O z;
   private static final dev.purxiy.core.asset.AssetHelper_O l;
   private static final dev.purxiy.core.asset.AssetHelper_O po;
   private static final dev.purxiy.core.asset.AssetHelper_O pV;
   private static final dev.purxiy.core.asset.AssetHelper_O pu;
   private static boolean u;
   private static float f;
   private static float pA;
   private static float p_;
   private static float v;
   private static float P;
   private static boolean c;
   private static float sk;
   private static float p8;
   private static float Q;
   private static float pb;
   private static float pU;
   private static float pO;
   private static float F;
   private static final KnifeCircle.m sD;
   private static final KnifeCircle.m W;
   private static float L;
   private static int sv;
   private static int pC;
   private static int t;
   private static long pX;
   private static boolean n;
   private static boolean sM;
   private static boolean p5;
   private static boolean I;
   private static boolean J;
   private static boolean s2;
   private static boolean p1;
   private static boolean D;
   @Nullable
   private static class_1297 pc;
   @Nullable
   private static class_243 k;
   private static boolean pT;
   private static boolean s;
   private static boolean p;
   private static boolean pm;
   @Nullable
   private static class_1297 pw;
   @Nullable
   private static class_243 pF;
   private static float pj;
   private static float py;
   public static final int G;
   private static final int sV;
   private static final float[] pf;
   private static int X;
   private static int s1;
   private static int p0;
   private static int sx;
   private static final Vector3f d;
   private static final Vector3f p2;
   private static final Quaternionf pH;
   private static float q;
   private static float Y;
   private static boolean px;
   @Nullable
   private static KnifeClip.u pS;
   @Nullable
   private static String pN;
   private static float pP;
   private static float pK;
   @Nullable
   private static Path i;
   @Nullable
   private static String j;
   private static float sS;
   private static int e;
   private static int pE;
   private static volatile int pn;
   private static String pQ;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   private KnifeDraw() {
   }

   public static void attackStarts() {
      s2 = false;
      J = false;
      pc = null;
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      if (var0 == class_310.method_1551().field_1724) {
         float var2;
         class_243 var10000;
         label52: {
            var2 = var0.method_7261(0.5F);
            J = true;
            pc = var1;
            if (class_310.method_1551().field_1765 instanceof class_3966 var3 && var3.method_17782() == var1) {
               var10000 = var3.method_17784();
               break label52;
            }

            var10000 = null;
         }

         k = var10000;
         p1 = var2 > 0.9F;
         D = p1 && var0.method_5624();
         s2 = p1
            && var0.field_6017 > 0.0
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && var1 instanceof class_1309
            && !var0.method_5624();
      }
   }

   public static void attackSwings() {
      n = true;
      sM = false;
   }

   public static void onSwing() {
      sM = true;
   }

   public static boolean inspect() {
      if (g != null && b != null) {
         p5 = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean slash() {
      if (g != null && b != null) {
         n = true;
         D = false;
         s2 = false;
         J = false;
         pc = null;
         return true;
      } else {
         return false;
      }
   }

   public static boolean holding() {
      return g != null && x != 0L && System.nanoTime() - x < 250000000L;
   }

   public static boolean attacking() {
      return pq != null && pD == KnifeDraw.Inner_s.O;
   }

   @Nullable
   public static KnifeListener_H item() {
      return holding() ? g : null;
   }

   public static KnifeISO885912 frame(KnifeListener_H var0, class_746 var1, float var2, boolean var3, boolean var4) {
      long var5 = 102845466035798L;
      long var7 = var5 ^ 78584003530469L;
      long var9 = var5 ^ 74847116236174L;
      long var11 = var5 ^ 41041569491675L;
      long var10001 = var5 ^ 19179977901435L;
      int var13 = (int)((var5 ^ 19179977901435L) >>> 32);
      int var14 = (int)((var5 ^ 19179977901435L) << 32 >>> 40);
      int var15 = (int)(var10001 << 56 >>> 56);
      var10001 = var5 ^ 66149449295950L;
      int var16 = (int)((var5 ^ 66149449295950L) >>> 48);
      int var17 = (int)((var5 ^ 66149449295950L) << 16 >>> 32);
      int var18 = (int)(var10001 << 48 >>> 48);
      long var19 = var5 ^ 58068435762420L;
      long var21 = var5 ^ 83548464140952L;
      long var23 = var5 ^ 13243572220852L;
      long var25 = var5 ^ 119972061411952L;
      class_310 var27 = class_310.method_1551();
      long var28 = System.nanoTime();
      float var30 = x != 0L && var28 - x <= 500000000L ? Math.min(0.1F, (float)(var28 - x) / 1.0E9F) : 0.0F;
      x = var28;
      if (var27.method_1493()) {
         var30 = 0.0F;
      }

      if (!var0.sheet().equals(ph) || var0.identity() != pr && !var0.identity().equals(pr)) {
         boolean var31 = ph != null;
         g = var0;
         pr = var0.identity();
         ph = var0.sheet();
         b = dev.purxiy.features.knife.KnifeClip.sheet(ph);
         J(b, var7);
         pq = null;
         pT = false;
         p0 = 0;
         if (sl || !var31) {
            pY.snap(0.0F);
            A.snap(0.0F);
            r(var1, var2, 0.0F, var23);
            sZ.set(w);
            R.set(E);
            sp = sR.R[6];
            ps.zero();
            sw.zero();
            U.zero();
            sK.zero();
            h = 0.0F;
            sJ = 0.0F;
            pg = 0.0F;
            p9 = 0.0F;
            pB = 99.0F;
            sl = false;
         }

         int var38 = -1820824440 + -25085;
         KnifeClip.u var32 = b.clip("draw");
         if (var4 && var32 != null) {
            A(var32, KnifeDraw.Inner_s.r, 0.09F, var9, 0.0F, var0.tempo());
            pB = 99.0F;
         }
      }

      g = var0;
      po.target(var3 ? 1.0F : 0.0F);
      if (i != null && b != null) {
         return d(var11, var0);
      } else if (pN != null && b != null) {
         pq = null;
         p0 = 0;
         int var39 = -1820824440 + -25083;
         int var40 = 1820824440 + 18069;
         int var41 = (int)var5;
         KnifeClip.u var35 = pN.startsWith("gen:") ? pS : b.clip(pN);
         if (var35 != null) {
            var35.at(pP, sg);
         } else {
            b.pose(pN, sg);
         }

         c((char)var16, var17, (char)var18, var0);
         return sg;
      } else {
         v(var1, var2, var13, var30, var14, (byte)var15);
         E(var1, var19);
         float var34 = var30;
         int var36 = 0;

         do {
            float var33 = Math.min(var34, 0.004166667F);
            c(var21, var1, var2, var33);
            var34 -= var33;
         } while (var34 > 1.0E-6F && ++var36 < 48);

         e(var25);
         return sg;
      }
   }

   private static void J(KnifeClip.h var0, long var1) {
      boolean var3 = false;
      var0.pose("ready", N);
      String var5;
      if (var0.has("carry")) {
         var5 = "carry";
      } else {
         var5 = a(1357229850 - 10956, 1357229850 - 10160, (int)var1);
      }

      var0.pose(var5, pe);
      if (var0.has("run")) {
         var0.pose(a(1357229850 - 10949, 1357229850 - 6455, (int)var1), M);
      } else {
         label34: {
            KnifeClip.h var10000 = var0;
            if (true) {
               if (!var0.has("sprint")) {
                  M.set(pe);
                  break label34;
               }

               var10000 = var0;
            }

            var10000.pose(a(1357229850 - 10957, 1357229850 + 3688, (int)var1), M);
         }
      }

      N.rotation(pM);
      pe.rotation(pJ);
      M.rotation(sf);
      if (pM.dot(pJ) < 0.0F) {
         pJ.mul(-1.0F);
      }

      if (true && pJ.dot(sf) < 0.0F) {
         sf.mul(-1.0F);
      }
   }

   private static void v(class_746 var0, float var1, int var2, float var3, int var4, byte var5) {
      float var9;
      float var10;
      float var10000;
      boolean var10001;
      label41: {
         boolean var8;
         label40: {
            label39: {
               var9 = var0.method_5705(var1);
               var8 = false;
               var10 = var0.method_5695(var1);
               if (!var8) {
                  if (c) {
                     var10000 = Math.abs(var9 - pA);
                     var10001 = var8;
                     if (var4 <= 0) {
                        break label41;
                     }

                     if (var8) {
                        break label40;
                     }

                     if (!(var10000 > 90.0F)) {
                        break label39;
                     }
                  }

                  pA = var9;
                  p_ = var10;
               }

               c = true;
            }

            var10000 = var3;
         }

         var10001 = var8;
      }

      if (!var10001) {
         label24: {
            float var11 = 0.0F;
            if (var4 > 0) {
               if (!(var10000 > 0.0F)) {
                  break label24;
               }

               v = (var9 - pA) / var3;
               var10000 = var10 - p_;
               var11 = var3;
            }

            P = var10000 / var11;
         }

         pA = var9;
         var10000 = var10;
      }

      p_ = var10000;
   }

   private static void E(class_746 var0, long var1) {
      boolean var17 = false;
      boolean var18 = false;
      boolean var19 = false;
      long var3 = var1 ^ 123981474228602L;
      long var5 = var1 ^ 47690760853183L;
      KnifeClip.h var8 = b;
      boolean var7 = false;
      if (var8 != null) {
         class_310 var9 = class_310.method_1551();
         int var10000 = ((n) ? 1 : 0);
         if (!var7) {
            if (n) {
               n = false;
               sM = false;
               float var11 = O - pj;
               pj = O;
               float var16 = var11;
               if (!var7) {
                  var16 = var11 < 0.6F ? Math.clamp(0.52F / Math.max(0.05F, var11), 1.0F, 1.7F) : 1.0F;
               }

               label127: {
                  label197: {
                     py = var16;
                     var17 = pT;
                     if (!var7) {
                        if (pT) {
                           var17 = s;
                           if (var7) {
                              break label127;
                           }

                           if (s) {
                              break label197;
                           }
                        }

                        var17 = J;
                     }

                     if (var7) {
                        break label127;
                     }

                     if (!var17) {
                        var17 = false;
                        break label127;
                     }
                  }

                  var17 = true;
               }

               label113: {
                  label198: {
                     s = var17;
                     var18 = pT;
                     if (!var7) {
                        if (pT) {
                           var18 = p;
                           if (var7) {
                              break label113;
                           }

                           if (p) {
                              break label198;
                           }
                        }

                        var18 = s2;
                     }

                     if (var7) {
                        break label113;
                     }

                     if (!var18) {
                        var18 = false;
                        break label113;
                     }
                  }

                  var18 = true;
               }

               label99: {
                  label98: {
                     p = var18;
                     pm = D;
                     if (!var7) {
                        if (pc == null) {
                           var19 = pT;
                           if (var7) {
                              break label99;
                           }

                           if (pT) {
                              break label98;
                           }
                        }

                        pw = pc;
                     }

                     pF = k;
                  }

                  pT = true;
                  s2 = false;
                  J = false;
                  pc = null;
                  var19 = s;
               }

               u(var19 ? 2.5F : 1.1F);
               pU = 0.0F;
               return;
            }

            var10000 = ((sM) ? 1 : 0);
         }

         label192:
         if (!var7) {
            if (var10000 != 0) {
               var10000 = 0;
               if (var7) {
                  break label192;
               }

               sM = false;
               if (var0.field_6266 == class_1268.field_5808) {
                  var10000 = ((var9.field_1690.field_1886.method_1434()) ? 1 : 0);
                  if (var7) {
                     break label192;
                  }

                  label186:
                  if (var10000 != 0) {
                     KnifeClip.u var10 = var8.clip("chop");
                     KnifeClip.u var12 = var10;
                     if (!var7) {
                        if (var10 == null) {
                           break label186;
                        }

                        var12 = pq;
                     }

                     if (!var7) {
                        if (var12 != null && pD == KnifeDraw.Inner_s.O) {
                           float var21;
                           var10000 = (var21 = pZ - var10.E * 0.55F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                           if (var7) {
                              break label192;
                           }

                           if (var10000 <= 0) {
                              break label186;
                           }
                        }

                        var12 = var10;
                     }

                     float var20;
                     label171: {
                        KnifeListener_H var10004 = g;
                        if (!var7) {
                           if (g == null) {
                              var20 = 1.0F;
                              break label171;
                           }

                           var10004 = g;
                        }

                        var20 = var10004.tempo();
                     }

                     A(var12, KnifeDraw.Inner_s.L, 0.09F, var3, 0.0F, var20);
                     u(1.1F);
                  }
               }
            }

            var10000 = ((p5) ? 1 : 0);
         }

         if (!var7) {
            if (var10000 == 0) {
               return;
            }

            var10000 = 0;
         }

         p5 = ((var10000) != 0);
         KnifeClip.u var13 = pq;
         if (!var7) {
            label146:
            if (pq != null) {
               label151: {
                  KnifeDraw.Inner_s var14 = pD;
                  if (!var7) {
                     if (pD == KnifeDraw.Inner_s.p) {
                        break label151;
                     }

                     var14 = pD;
                  }

                  if (var14 != KnifeDraw.Inner_s.r) {
                     break label146;
                  }
               }

               I = true;
               if (!var7) {
                  return;
               }
            }

            var13 = pq;
         }

         if (var13 != null) {
            KnifeDraw.Inner_s var15 = pD;
            if (!var7) {
               if (pD == KnifeDraw.Inner_s.O) {
                  return;
               }

               var15 = pD;
            }

            if (var15 == KnifeDraw.Inner_s.L) {
               return;
            }
         }

         i(var5, false);
      }
   }

   private static void u(float var0) {
      L = Math.max(L, O + var0);
   }

   private static void c(long var0, class_746 var2, float var3, float var4) {
      float var34 = 0.0F;
      KnifeClip.u var39 = null;
      boolean var40 = false;
      long var10001 = var0 ^ 75501944437642L;
      int var5 = (int)((var0 ^ 75501944437642L) >>> 48);
      int var6 = (int)((var0 ^ 75501944437642L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var0 ^ 14440744825740L;
      long var10 = var0 ^ 98227562351682L;
      long var12 = var0 ^ 92953560999014L;
      long var14 = var0 ^ 79788661778373L;
      var10001 = var0 ^ 131757700266710L;
      int var16 = (int)((var0 ^ 131757700266710L) >>> 48);
      int var17 = (int)((var0 ^ 131757700266710L) << 16 >>> 32);
      int var18 = (int)(var10001 << 48 >>> 48);
      long var19 = var0 ^ 82546634108988L;
      long var21 = var0 ^ 79126835503404L;
      long var23 = var0 ^ 9506033451493L;
      KnifeListener_H var26 = g;
      KnifeClip.h var27 = b;
      boolean var25 = false;
      if (var26 != null && var27 != null) {
         O += var4;
         if (var0 > 1L) {
            class_746 var10000 = var2;
            float var37 = var3;
            if (!var25) {
               r(var2, var3, var4, var21);
               if (pT && (pq == null || pD != KnifeDraw.Inner_s.O || pZ >= pq.y)) {
                  n(var2, var12);
               }

               var10000 = var2;
               var37 = var4;
            }

            N(var10000, var37, var23);
         }

         KnifeClip.u var28 = pq;
         KnifeClip.u var32 = var28;
         if (!var25) {
            label56:
            if (var28 != null) {
               float var29 = T;
               float var33 = pd;
               if (!var25) {
                  label102: {
                     float var38 = 0.0F;
                     if (var0 >= 1L) {
                        if (!(pd > 0.0F)) {
                           break label102;
                        }

                        pd -= var4;
                        var33 = var29;
                        var38 = 0.12F;
                     }

                     var29 = var33 * var38;
                  }

                  var33 = pZ;
               }

               label96: {
                  label129: {
                     label130: {
                        label93: {
                           label92: {
                              label131: {
                                 float var30;
                                 label132: {
                                    var30 = var33;
                                    if (var0 > 0L) {
                                       var34 = pZ;
                                       if (var25) {
                                          break label92;
                                       }

                                       var34 = pZ + var4 * var29;
                                       if (var0 <= 1L) {
                                          break label132;
                                       }

                                       pZ = var34;
                                       M(var10, var28, var30, pZ);
                                    }

                                    if (pD != KnifeDraw.Inner_s.O) {
                                       break label131;
                                    }

                                    var34 = var28.T;
                                 }

                                 if (var25) {
                                    break label92;
                                 }

                                 if (var34 >= 0.0F) {
                                    var34 = var30;
                                    var39 = var28;
                                    if (var25) {
                                       break label130;
                                    }

                                    label78:
                                    if (var30 < var28.T) {
                                       var34 = pZ;
                                       var40 = var25;
                                       if (var0 <= 1L) {
                                          break label93;
                                       }

                                       if (var25) {
                                          break label92;
                                       }

                                       float var42;
                                       int var35 = (var42 = pZ - var28.T) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                                       if (var0 > 1L) {
                                          if (var35 < 0) {
                                             break label78;
                                          }

                                          var35 = (char)var5;
                                       }

                                       B((char)var35, var26, var6, (short)var7, var28);
                                    }
                                 }
                              }

                              var34 = pZ;
                           }

                           var40 = var25;
                        }

                        if (var40) {
                           break label129;
                        }

                        var39 = var28;
                     }

                     if (!(var34 >= var39.E)) {
                        break label96;
                     }

                     pq = null;
                     var34 = 0.0F;
                  }

                  pb = var34;
                  u(sR, w, E, p6, pL, var8, 0.32F);
                  if (!var25) {
                     break label56;
                  }
               }

               var28.at(pZ, a);
            }

            var32 = pq;
         }

         if (var32 == null) {
            a.set(sR);
         }

         float var31 = po.update(var4);
         short var41 = 30721;
         long var10002 = 8461525993900649092L ^ var0;
         short var10003 = 30721;
         long var10004 = 8461525993900649092L ^ var0;
         a.R[6] = Math.min(a.R[6], 1.0F - var31);
         L(var14, var4);
         Y(var2, var3, var19, var4);
         c((char)var16, var17, (char)var18, var26);
      }
   }

   private static void r(class_746 var0, float var1, float var2, long var3) {
      float var17 = 0.0F;
      int var24 = 0;
      float var20 = 0.0F;
      KnifeISO885912 var21 = null;
      byte var5;
      class_310 var6;
      boolean var7;
      int var10000;
      var6 = class_310.method_1551();
      var7 = var0.method_31549().field_7479;
      var5 = 0;
      var10000 = ((px) ? 1 : 0);
      label154:
      if (var5 == 0) {
         if (!px) {
            double var37;
            var10000 = (var37 = var0.method_18798().method_37268() - 0.0016) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
            if (var5 != 0) {
               break label154;
            }

            if (var10000 < 0) {
               var10000 = 0;
               break label154;
            }
         }

         var10000 = 1;
      }

      int var8 = var10000;
      float var38;
      var10000 = (var38 = O - L) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      int var9;
      label145: {
         label144: {
            var9 = var10000;
            boolean var16 = var0.method_5624();
            if (var5 == 0) {
               if (!var16) {
                  break label144;
               }

               var16 = var7;
            }

            if (!var16) {
               var17 = p8 + var2;
               break label145;
            }
         }

         var17 = 0.0F;
      }

      label135: {
         label157: {
            p8 = var17;
            Q = var8 != 0 ? Q + var2 : 0.0F;
            float var39;
            var10000 = (var39 = p8 - 0.35F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
            byte var10001 = var5;
            if (var3 >= 1L) {
               if (var5 == 0) {
                  if (var10000 <= 0) {
                     break label157;
                  }

                  var10000 = var9;
               }

               var10001 = var5;
            }

            if (var10001 != 0) {
               break label135;
            }

            if (var10000 == 0) {
               var10000 = 1;
               break label135;
            }
         }

         var10000 = 0;
      }

      int var10;
      float var25;
      label122: {
         label121: {
            var10 = var10000;
            float var40;
            var24 = (((var40 = Q - 0.2F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1)));
            label120:
            if (var5 == 0) {
               if (var24 > 0) {
                  var24 = ((var9));
                  if (var5 != 0) {
                     break label120;
                  }

                  if (var9 == 0) {
                     break label121;
                  }
               }

               var24 = ((var10));
            }

            if ((var24 == 0)) {
               var25 = 0.0F;
               break label122;
            }
         }

         var25 = 1.0F;
      }

      label108: {
         label162: {
            label106: {
               label159: {
                  float var14;
                  label160: {
                     float var11 = pY.target(var25).update(var2);
                     float var12 = A.target(var10 != 0 ? 1.0F : 0.0F).update(var2);
                     float var13 = C.target(var0.method_18276() ? 1.0F : 0.0F).update(var2);
                     sG.set(w);
                     s3.set(E);
                     long var41;
                     var10000 = (var41 = var3 - 1L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
                     w.set(N.position(new Vector3f())).lerp(pe.position(new Vector3f()), var11).lerp(M.position(new Vector3f()), var12);
                     E.set(pM).slerp(pJ, var11).slerp(sf, var12);
                     short var10002 = 30721;
                     long var10003 = 8461462122881256360L ^ var3;
                     var25 = N.R[6];
                     short var33 = 30721;
                     long var10004 = 8461462122881256360L ^ var3;
                     float var29 = pe.R[6];
                     short var36 = 30721;
                     long var10005 = 8461462122881256360L ^ var3;
                     var14 = var25 + (var29 - N.R[6]) * var11;
                     if (var10000 > 0) {
                        var20 = var14;
                        var10002 = 30721;
                        var10003 = 8461462122881256360L ^ var3;
                        var25 = M.R[6] - var14;
                        if (var5 != 0) {
                           break label106;
                        }

                        var14 += var25 * var12;
                        if (var3 < 0L) {
                           break label160;
                        }
                     }

                     if (var13 > 0.001F) {
                        w.add(0.0F, -0.03F * var13, 0.02F * var13);
                        E.premul(new Quaternionf().rotationX((float)Math.toRadians((double)(4.0F * var13))));
                     }

                     var21 = sR;
                     if (var3 <= 1L) {
                        break label159;
                     }

                     sR.R[0] = w.x;
                  }

                  sR.R[1] = w.y;
                  sR.R[2] = w.z;
                  dev.purxiy.features.knife.KnifeISO885912.angles(E, sR.R[3], sR.R[5], sR.R);
                  short var31 = 30721;
                  long var35 = 8461462122881256360L ^ var3;
                  sR.R[6] = var14;
                  if (var5 != 0) {
                     break label162;
                  }

                  var21 = sR;
               }

               short var28 = 32444;
               long var32 = 7861009235530124573L ^ var3;
               var21.R[7] = 0.0F;
               var20 = var2;
               var25 = 0.0F;
            }

            label88: {
               float var42;
               var10000 = (var42 = var20 - var25) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
               if (var3 > 1L) {
                  if (var10000 <= 0) {
                     break label88;
                  }

                  p6.set(w).sub(sG).div(var2);
                  if (var3 < 0L) {
                     break label162;
                  }

                  var10000 = var5;
                  spin(s3, E, var2, pL);
               }

               if (var10000 == 0) {
                  break label108;
               }
            }

            p6.zero();
         }

         pL.zero();
      }

      if (var6.field_1755 != null) {
         pU = 0.0F;
      }
   }

   private static void N(class_746 var0, float var1, long var2) {
      KnifeClip.u var30 = null;
      Object var35 = null;
      KnifeClip.u var36 = null;
      long var4 = var2 ^ 102074957822262L;
      long var6 = var2 ^ 8020264158963L;
      long var8 = var2 ^ 53888903228624L;
      KnifeListener_H var11 = g;
      KnifeClip.h var12 = b;
      boolean var10 = false;
      if (var11 != null && var12 != null) {
         class_310 var13;
         int var10000;
         label295: {
            var13 = class_310.method_1551();
            if (!var10) {
               if (var0.field_6235 > sv) {
                  u(2.0F);
               }

               var10000 = var0.field_6235;
               if (var10) {
                  break label295;
               }

               sv = var0.field_6235;
            }

            label256:
            if (!px) {
               label279: {
                  class_746 var26 = var0;
                  if (!var10) {
                     if (!(var0.method_18798().method_37268() >= 0.0016)) {
                        break label279;
                     }

                     var26 = var0;
                  }

                  var10000 = ((var26.method_5765()) ? 1 : 0);
                  if (var10) {
                     break label295;
                  }

                  if (var10000 == 0) {
                     break label256;
                  }
               }

               var10000 = 0;
               break label295;
            }

            var10000 = 1;
         }

         int var14;
         label248: {
            label280: {
               var14 = var10000;
               sk = var14 != 0 ? sk + var1 : 0.0F;
               var10000 = var14;
               if (!var10) {
                  if (var14 != 0) {
                     break label280;
                  }

                  var10000 = ((var0.method_24828()) ? 1 : 0);
               }

               if (var10) {
                  break label248;
               }

               if (var10000 != 0) {
                  var10000 = 1;
                  break label248;
               }
            }

            var10000 = 0;
         }

         int var15;
         label237: {
            label281: {
               var15 = var10000;
               float var40;
               var10000 = (var40 = O - L) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
               label235:
               if (!var10) {
                  if (var10000 >= 0 && var13.field_1755 == null) {
                     var10000 = ((var0.method_6115()) ? 1 : 0);
                     if (var10) {
                        break label235;
                     }

                     if (var10000 == 0) {
                        var10000 = ((var13.field_1690.field_1886.method_1434()) ? 1 : 0);
                        if (var10) {
                           break label235;
                        }

                        if (var10000 == 0) {
                           var10000 = ((var13.field_1690.method_31044().method_31034()) ? 1 : 0);
                           if (var10) {
                              break label237;
                           }

                           if (var10000 != 0) {
                              break label281;
                           }
                        }
                     }
                  }

                  var10000 = ((px) ? 1 : 0);
               }

               if (var10) {
                  break label237;
               }

               if (var10000 == 0) {
                  var10000 = 0;
                  break label237;
               }
            }

            var10000 = 1;
         }

         int var16 = var10000;
         if (pq == null) {
            pb += var1;
         }

         label306: {
            var10000 = ((I) ? 1 : 0);
            label201:
            if (!var10) {
               label211: {
                  if (I) {
                     var30 = pq;
                     if (var10) {
                        break label306;
                     }

                     if (pq == null) {
                        break label211;
                     }

                     if (pD == KnifeDraw.Inner_s.p) {
                        float var41;
                        var10000 = (var41 = pZ - pq.t) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                        if (var10) {
                           break label201;
                        }

                        if (var10000 >= 0) {
                           break label211;
                        }
                     }
                  }

                  var10000 = var16;
                  break label201;
               }

               var30 = pq;
               break label306;
            }

            if (!var10) {
               if (var10000 == 0) {
                  pU = 0.0F;
                  return;
               }

               var10000 = var14;
            }

            label193:
            if (!var10) {
               if (var10000 != 0) {
                  var10000 = ((var11.flows()) ? 1 : 0);
                  if (var10) {
                     break label193;
                  }

                  if (var10000 != 0) {
                     float var42;
                     var10000 = (var42 = sk - 0.12F) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                     if (var10) {
                        break label193;
                     }

                     if (var10000 > 0) {
                        pU = 0.0F;
                        KnifeCircle.x var17 = A.value() > 0.5F ? KnifeCircle.x.q : KnifeCircle.x.X;
                        KnifeISO885912 var18 = var17 == KnifeCircle.x.q ? M : pe;
                        float var19 = var11.flowPause();
                        if (pq == null) {
                           if (!(pb >= F)) {
                              return;
                           }

                           KnifeClip.u var20 = dev.purxiy.features.knife.KnifeCircle.flow(var12, m, var17, var18, sD, var11.airCuts());
                           A(var20, KnifeDraw.Inner_s.W, 0.2F, var6, 0.0F, var11.tempo() * var11.flowTempo());
                           F = 0.12F + var19 * (0.6F + 0.8F * m.nextFloat());
                           if (!var10) {
                              return;
                           }
                        }

                        label138: {
                           KnifeDraw.Inner_s var31 = pD;
                           if (!var10) {
                              if (pD == KnifeDraw.Inner_s.W) {
                                 break label138;
                              }

                              var31 = pD;
                           }

                           if (var31 != KnifeDraw.Inner_s.x) {
                              return;
                           }
                        }

                        float var32 = var19;
                        float var10001 = 0.05F;
                        if (!var10) {
                           if (!(var19 < 0.05F)) {
                              return;
                           }

                           var32 = pZ;
                           var10001 = pq.t;
                        }

                        if (var32 >= var10001) {
                           KnifeClip.u var24 = dev.purxiy.features.knife.KnifeCircle.flow(var12, m, var17, var18, sD, var11.airCuts());
                           A(var24, KnifeDraw.Inner_s.W, 0.17F, var6, var24.J, var11.tempo() * var11.flowTempo());
                        }

                        return;
                     }
                  }
               }

               var10000 = var15;
            }

            pU = var10000 != 0 && pq == null ? pU + var1 : 0.0F;
            float var21 = var11.idleEvery();
            float var33 = var21;
            if (!var10) {
               if (!(var21 > 0.0F)) {
                  return;
               }

               var33 = pU;
            }

            if (!var10) {
               if (!(var33 > var21 * pO)) {
                  return;
               }

               pU = 0.0F;
               var33 = 0.8F + m.nextFloat() * 0.5F;
            }

            label167: {
               label166: {
                  label288: {
                     pO = var33;
                     List var22 = n(var8, var12, "idle");
                     int var37 = 2084668350 + 5662;
                     byte var23 = ((var12.q.containsKey("moves.tempo")) ? (byte)1 : (byte)0);
                     var10000 = ((var22.isEmpty()) ? 1 : 0);
                     if (!var10) {
                        if (var10000 != 0) {
                           break label288;
                        }

                        var10000 = var23;
                     }

                     label163: {
                        if (!var10) {
                           if (var10000 == 0) {
                              break label163;
                           }

                           var35 = m;
                           if (var10) {
                              break label166;
                           }

                           float var43;
                           var10000 = (var43 = m.nextFloat() - 0.25F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                        }

                        if (var10000 >= 0) {
                           break label288;
                        }
                     }

                     var35 = var22.get(m.nextInt(var22.size()));
                     break label166;
                  }

                  var36 = dev.purxiy.features.knife.KnifeCircle.flow(var12, m, KnifeCircle.x.i, N, sD, var11.airCuts());
                  break label167;
               }

               var36 = (KnifeClip.u)(Object)var35;
            }

            KnifeClip.u var25 = var36;
            A(var25, KnifeDraw.Inner_s.x, 0.2F, var6, 0.0F, var11.tempo());
            return;
         }

         i(var4, var30 != null);
      }
   }

   private static void i(long var0, boolean var2) {
      long var3 = var0 ^ 120760814720486L;
      long var5 = var0 ^ 100731770568645L;
      KnifeClip.h var8 = b;
      boolean var7 = false;
      KnifeListener_H var9 = g;
      if (var8 != null && var9 != null) {
         List var10;
         byte var11;
         int var13;
         label66: {
            I = false;
            var10 = n(var3, var8, "inspect");
            var11 = ((var8.q.containsKey("moves.tempo")) ? (byte)1 : (byte)0);
            List var10000 = var10;
            if (!var7) {
               if (var10.isEmpty()) {
                  var13 = var11;
                  if (var7) {
                     break label66;
                  }

                  if (var11 == 0) {
                     return;
                  }
               }

               var10000 = var10;
            }

            var13 = ((var10000.isEmpty()) ? 1 : 0);
         }

         KnifeClip.u var12;
         label58: {
            label72: {
               if (!var7) {
                  if (var13 != 0) {
                     break label72;
                  }

                  var13 = var11;
               }

               label51: {
                  if (!var7) {
                     if (var13 == 0) {
                        break label51;
                     }

                     var13 = t % 3;
                  }

                  if (var13 != 0) {
                     break label72;
                  }
               }

               int var15 = var11;
               if (!var7) {
                  var15 = var11 != 0 ? 3 : 1;
               }

               var12 = (KnifeClip.u)var10.get(t / var15 % var10.size());
               if (!var7) {
                  break label58;
               }
            }

            var12 = dev.purxiy.features.knife.KnifeCircle.flow(var8, m, KnifeCircle.x.a, N, sD, true);
         }

         t++;
         A(var12, KnifeDraw.Inner_s.p, var2 ? 0.17F : 0.2F, var5, var2 ? var12.J : 0.0F, var9.tempo());
         pU = 0.0F;
      }
   }

   private static void n(class_746 var0, long var1) {
      KnifeClip.u var17 = null;
      float var22 = 0.0F;
      long var3 = var1 ^ 100487080420208L;
      KnifeClip.h var6 = b;
      KnifeListener_H var7 = g;
      boolean var5 = false;
      pT = false;
      if (var6 != null && var7 != null) {
         long var8;
         int var15;
         label126: {
            label132: {
               var8 = System.nanoTime();
               long var10000 = pX;
               long var10001 = 0L;
               if (!var5) {
                  if (pX == 0L) {
                     break label132;
                  }

                  var10000 = var8;
                  var10001 = pX;
               }

               float var37;
               var15 = (var37 = (float)(var10000 - var10001) / 1.0E9F - 1.15F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
               if (var5) {
                  break label126;
               }

               if (var15 < 0) {
                  var15 = 1;
                  break label126;
               }
            }

            var15 = 0;
         }

         KnifeClip.u var11;
         label115: {
            label133: {
               int var10 = var15;
               pX = var8;
               var11 = null;
               int var23 = 1476765690 - 27521;
               float var38;
               var15 = (var38 = var6.number("cuts", 0.0F) - 0.0F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
               if (!var5) {
                  if (var15 > 0) {
                     KnifeCircle.p var20;
                     label108: {
                        boolean var19 = p;
                        if (!var5) {
                           if (p) {
                              var20 = KnifeCircle.p.H;
                              break label108;
                           }

                           var19 = pm;
                        }

                        var20 = var19 ? KnifeCircle.p.T : KnifeCircle.p.v;
                     }

                     KnifeCircle.p var14 = var20;
                     KnifeISO885912 var13 = new KnifeISO885912();
                     var13.R[0] = sZ.x;
                     var13.R[1] = sZ.y;
                     var13.R[2] = sZ.z;
                     dev.purxiy.features.knife.KnifeISO885912.angles(R, 0.0F, 0.0F, var13.R);
                     var11 = dev.purxiy.features.knife.KnifeCircle.attack(var6, m, var14, var13, N, W);
                     break label133;
                  }

                  var15 = ((p) ? 1 : 0);
               }

               label102: {
                  if (!var5) {
                     if (var15 != 0) {
                        var23 = 1476765690 - 27575;
                        var11 = var6.clip("crit");
                        break label102;
                     }

                     var15 = ((pm) ? 1 : 0);
                  }

                  if (var15 != 0) {
                     var23 = 1476765690 - 27548;
                     var11 = var6.clip("thrust");
                  }
               }

               var17 = var11;
               if (var5) {
                  break label115;
               }

               if (var11 == null) {
                  int var12 = 0;

                  label93: {
                     while (true) {
                        var23 = var12 + 1;
                        if (var6.clip("slash" + var23) != null) {
                           if (var5) {
                              break;
                           }

                           var12++;
                           if (!var5) {
                              continue;
                           }
                        }

                        var15 = var10;
                        if (!var5) {
                           if (var10 == 0) {
                              break;
                           }

                           var15 = var12;
                        }

                        if (var5) {
                           break label93;
                        }

                        if (var15 > 0) {
                           var15 = (pC + 1) % var12;
                           break label93;
                        }
                        break;
                     }

                     var15 = 0;
                  }

                  pC = var15;
                  var23 = pC + 1;
                  int var36 = (int)var1;
                  var11 = var6.clip("slash" + var23);
               }
            }

            var17 = var11;
         }

         label136: {
            if (!var5) {
               if (var17 == null) {
                  break label136;
               }

               var17 = var11;
            }

            label67: {
               A(var17, KnifeDraw.Inner_s.O, 0.09F, var3, 0.0F, var7.tempo() * py);
               boolean var21 = s;
               if (!var5) {
                  pa = s;
                  pW = pw;
                  pt = pF;
                  if (p) {
                     var22 = 1.35F;
                     break label67;
                  }

                  var21 = s;
               }

               var22 = var21 ? 1.1F : 0.9F;
            }

            pi = var22;
            pk = p;
         }

         pm = false;
         p = false;
         s = false;
         pw = null;
         pF = null;
         pU = 0.0F;
      }
   }
   private static List n(long var0, KnifeClip.h var2, String var3) {
      ArrayList var5 = new ArrayList();
      boolean var4 = false;
      KnifeClip.u var6 = var2.clip(var3);
      if (var6 != null) {
         var5.add(var6);
      }

      int var7 = 2;

      ArrayList var10000;
      label28:
      while (true) {
         if (var2.clip(var3 + var7) != null) {
            var10000 = var5;
            if (var4) {
               break;
            }

            var5.add(var2.clip(var3 + var7));
            var7++;
            if (!var4) {
               continue;
            }
         }

         while (var0 <= 0L) {
            var7++;
            if (!var4) {
               continue label28;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }
   private static void A(KnifeClip.u var0, KnifeDraw.Inner_s var1, float var2, long var3, float var5, float var6) {
      float var16 = 0.0F;
      long var7 = var3 ^ 3075871306906L;
      s1 = ++X;
      boolean var9 = false;
      pi = var1 == KnifeDraw.Inner_s.O ? 1.0F : 0.7F * var0.g;
      pq = var0;
      pD = var1;
      pZ = var5;
      T = var6;
      sC = 0;

      Object var10000;
      label45: {
         label44:
         while (true) {
            int var17;
            if (sC < var0.U.size()) {
               var10000 = var0;
               if (var3 >= 1L) {
                  if (var9) {
                     break label45;
                  }

                  var10000 = var0.U.get(sC);
               }

               var16 = ((KnifeClip.f)var10000).time();
               if (var9) {
                  break;
               }

               float var18;
               var17 = (var18 = var16 - (var5 - 1.0E-4F)) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
            } else {
               pa = false;
               V = false;
               var17 = 0;
               if (var3 >= 0L) {
                  pk = false;
                  pd = 0.0F;
                  var16 = 0.0F;
                  break;
               }
            }

            while (var3 > 1L) {
               if (var17 < 0) {
                  sC++;
                  if (!var9) {
                     continue label44;
                  }
               }

               pa = false;
               V = false;
               var17 = 0;
               if (var3 >= 0L) {
                  pk = false;
                  pd = 0.0F;
                  var16 = 0.0F;
                  break label44;
               }
            }

            pk = ((var17) != 0);
            pd = 0.0F;
            var16 = 0.0F;
            break;
         }

         pb = var16;
         var0.at(var5, a);
         var10000 = var0;
      }

      ((KnifeClip.u)var10000).at(var5 + 0.004166667F, p3);
      Vector3f var10 = a.position(new Vector3f());
      Vector3f var11 = p3.position(new Vector3f());
      Quaternionf var12 = a.rotation(new Quaternionf());
      Quaternionf var13 = p3.rotation(new Quaternionf());
      Vector3f var14 = var11.sub(var10).div(0.004166667F / var6);
      Vector3f var15 = spin(var12, var13, 0.004166667F / var6, new Vector3f());
      u(a, var10, var12, var14, var15, var7, var2);
   }

   private static void u(KnifeISO885912 var0, Vector3f var1, Quaternionf var2, Vector3f var3, Vector3f var4, long var5, float var7) {
      Vector3f var14 = null;
      U.set(sZ).sub(var1);
      sK.set(ps).sub(var3);
      byte var8 = 0;
      Quaternionf var9 = new Quaternionf(R).mul(new Quaternionf(var2).conjugate());
      Quaternionf var10000 = var9;
      if (var8 == 0) {
         if (var9.w < 0.0F) {
            var9.set(-var9.x, -var9.y, -var9.z, -var9.w);
         }

         var10000 = var9;
      }

      label34: {
         label33: {
            float var10 = (float)Math.acos((double)Math.clamp(var10000.w, -1.0F, 1.0F));
            float var11 = (float)Math.sin((double)var10);
            float var12 = var11;
            if (var8 == 0) {
               label30: {
                  float var17;
                  int var13 = (var17 = var11 - 1.0E-5F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                  if (var5 >= 0L) {
                     if (var13 <= 0) {
                        break label30;
                     }

                     var14 = pz;
                     if (var5 <= 0L) {
                        break label34;
                     }

                     pz.set(var9.x / var11, var9.y / var11, var9.z / var11);
                     var13 = var8;
                     p9 = 2.0F * var10;
                  }

                  if (var13 == 0) {
                     break label33;
                  }
               }

               var12 = 0.0F;
            }

            p9 = var12;
         }

         var14 = new Vector3f(sw).sub(var4);
      }

      pg = var14.dot(pz);
      short var10002 = 1165;
      long var10003 = 7998747920850969986L ^ var5;
      sJ = sp - var0.R[6];
      var10002 = 708;
      var10003 = 6668711940988396486L ^ var5;
      h = pp - var0.R[7];
      pB = 0.0F;
      sU = var7;
   }

   private static void L(long var0, float var2) {
      float var7 = 0.0F;
      S.set(sZ);
      pl.set(R);
      pB += var2;
      byte var3 = 0;
      float var10;
      int var10000 = (var10 = pB - sU) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      if (var3 == 0) {
         var10000 = var10000 < 0 ? 1 : 0;
      }

      label62: {
         int var4 = var10000;
         var10000 = var3;
         sZ.set(a.R[0], a.R[1], a.R[2]);
         if (var0 >= 0L) {
            a.rotation(R);
            if (var3 == 0) {
               short var10001 = 30721;
               long var10002 = 8461465034738437441L ^ var0;
               sp = a.R[6];
               if (var0 >= 0L) {
                  var10001 = 32444;
                  var10002 = 7861003626170092532L ^ var0;
                  pp = a.R[7];
                  if (var4 != 0) {
                     label65: {
                        sZ.add(decay(U.x, sK.x, sU, pB), decay(U.y, sK.y, sU, pB), decay(U.z, sK.z, sU, pB));
                        float var5 = decay(p9, pg, sU, pB);
                        var7 = var5;
                        if (var0 >= 1L) {
                           if (var3 != 0) {
                              break label65;
                           }

                           var7 = Math.abs(var5);
                        }

                        if (var0 > 0L) {
                           if (var7 > 1.0E-6F) {
                              R.premul(new Quaternionf().rotationAxis(var5, pz));
                           }

                           sp = sp + decay(sJ, 0.0F, sU, pB);
                           var7 = pp;
                        }

                        var7 += decay(h, 0.0F, sU, pB);
                     }

                     pp = var7;
                  }

                  sp = Math.clamp(sp, 0.0F, 1.0F);
               }

               if (var3 != 0) {
                  break label62;
               }
            }

            float var11;
            var10000 = (var11 = var2 - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         ps.set(sZ).sub(S).div(var2);
      }

      spin(pl, R, var2, sw);
   }

   private static void Y(class_746 var0, float var1, long var2, float var4) {
      int var43 = 0;
      float var44 = 0.0F;
      float var47 = 0.0F;
      float var48 = 0.0F;
      float var50 = 0.0F;
      boolean var5;
      boolean var6;
      float var51;
      dev.purxiy.core.asset.AssetHelper_O var10000;
      label177: {
         label176: {
            var6 = var0.method_31549().field_7479;
            var5 = false;
            var10000 = s_;
            boolean var10001 = var0.method_5624();
            if (!var5) {
               if (!var10001) {
                  break label176;
               }

               var10001 = var6;
            }

            if (!var10001) {
               var51 = 1.0F;
               break label177;
            }
         }

         var51 = 0.0F;
      }

      float var7;
      float var9;
      label168: {
         float var10;
         label167: {
            var7 = var10000.target(var51).update(var4);
            class_11902 var8 = var0.method_74192();
            var9 = var8.method_74205(var1);
            var10 = var8.method_74204(var1);
            var10000 = pV;
            boolean var52 = var0.method_24828();
            if (!var5) {
               if (var52) {
                  break label167;
               }

               var52 = var6;
            }

            if (!var52) {
               var51 = 0.0F;
               break label168;
            }
         }

         var51 = Math.clamp(var10 / 0.1F, 0.0F, 1.0F);
      }

      float var11;
      float var15;
      float var17;
      float var18;
      float var19;
      float var20;
      float var21;
      class_243 var22;
      label154: {
         label180: {
            var11 = var10000.target(var51).update(var4);
            float var12 = var9 * (float) Math.PI;
            float var13 = (float)Math.sin((double)var12);
            float var14 = Math.abs((float)Math.cos((double)var12));
            var15 = 1.0F - 0.6F * pu.target(pq != null && pD == KnifeDraw.Inner_s.O ? 1.0F : 0.0F).update(var4);
            float var16 = (1.0F + var7 * 0.8F) * var15;
            var17 = 0.008F * var11 * var13 * var16;
            var18 = (-0.011F * var14 + 0.005F) * var11 * var16;
            var19 = -0.012F * var11 * (var14 - 0.5F) * var16;
            var20 = 2.8F * var11 * var13 * var16;
            var21 = 2.6F * var11 * (Math.abs((float)Math.cos((double)(var12 - 0.35F))) - 0.6F) * var16;
            var22 = var0.method_18798();
            double var58;
            var43 = (((var58 = var22.method_37268() - 4.0E-4) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1)));
            boolean var54 = var5;
            if (var2 >= 1L) {
               if (!var5) {
                  if (var43 >= 0) {
                     break label180;
                  }

                  var43 = ((var0.method_24828()) ? 1 : 0);
               }

               var54 = var5;
            }

            if (var2 > 0L) {
               if (!var54) {
                  if ((var43 == 0)) {
                     break label180;
                  }

                  var43 = ((px) ? 1 : 0);
               }

               var54 = var5;
            }

            if (var54) {
               break label154;
            }

            if ((var43 == 0)) {
               var43 = ((1));
               break label154;
            }
         }

         var43 = ((0));
      }

      label181: {
         int var23 = var43;
         float var24 = l.target(var23 != 0 ? 1.0F : 0.0F).update(var4 * 0.6F);
         if (var2 > 0L) {
            var44 = var18;
            if (var5) {
               break label181;
            }

            var18 += 0.0035F * var24 * (float)Math.sin((double)(O * 1.7F));
            var21 += 0.8F * var24 * (float)Math.sin((double)(O * 1.7F - 0.8F));
            var20 += 0.45F * var24 * (float)Math.sin((double)(O * 0.85F + 0.4F));
         }

         label127: {
            boolean var45 = var6;
            if (var2 >= 0L) {
               if (var6) {
                  break label127;
               }

               var45 = var0.method_24828();
            }

            if (!var45) {
               var44 = (float)var22.field_1351;
               break label181;
            }
         }

         var44 = 0.0F;
      }

      float var26;
      label119: {
         label182: {
            float var25 = var44;
            boolean var46 = var5;
            var26 = pI.target(Math.clamp(var25, -1.0F, 0.6F)).update(var4);
            boolean var27 = var0.method_24828();
            if (var2 >= 0L) {
               if (var5) {
                  break label182;
               }

               var46 = var27;
            }

            label112: {
               label183: {
                  if (var2 >= 1L) {
                     if (!var46) {
                        break label183;
                     }

                     var46 = u;
                  }

                  if (var5) {
                     break label112;
                  }

                  if (!var46) {
                     var47 = f;
                     if (var5) {
                        break label119;
                     }

                     if (f < -0.2F) {
                        sE.impulse(-Math.min(1.8F, -f * 1.6F));
                     }
                  }
               }

               var46 = var27;
            }

            u = var46;
            f = (float)var22.field_1351;
         }

         var47 = sE.target(0.0F).update(var4);
      }

      float var28 = var47;
      var18 += (-0.035F * var26 + 0.03F * var28) * var15;
      var21 += (5.0F * var26 - 4.0F * var28) * var15;
      var20 += pR.target(Math.clamp(v * 0.012F, -8.0F, 8.0F)).update(var4);
      var21 += se.target(Math.clamp(-P * 0.008F, -6.0F, 6.0F)).update(var4);
      float var29 = z.update(var4);
      var21 += var29 * 6.0F;
      var19 += var29 * 0.012F;
      label98:
      if (var11 > 0.5F && pq == null) {
         label184: {
            var48 = O;
            if (var2 >= 0L) {
               if (var5) {
                  break label184;
               }

               var48 = O - q;
            }

            if (var2 >= 0L) {
               if (!(var48 > Y)) {
                  break label98;
               }

               q = O;
               var48 = 2.4F;
            }

            var48 += m.nextFloat() * 2.8F;
         }

         Y = var48;
         dev.purxiy.features.knife.KnifePipeline3.glintQuietly();
      }

      label84: {
         KnifeClip.h var30 = b;
         KnifeClip.h var49 = var30;
         if (!var5) {
            if (var30 == null) {
               var50 = 0.0F;
               break label84;
            }

            var49 = var30;
         }

         var50 = var49.k * var30.M;
      }

      float var31 = var50;
      Vector3f var32 = R.transform(new Vector3f(0.0F, -var31, 0.0F)).add(sZ);
      Quaternionf var33 = new Quaternionf().rotationZ((float)Math.toRadians((double)var20)).rotateX((float)Math.toRadians((double)(-var21)));
      Vector3f var34 = var33.transform(new Vector3f(sZ).sub(var32)).add(var32).add(var17, var18, var19);
      Quaternionf var35 = new Quaternionf(var33).mul(R);
      sg.R[0] = var34.x;
      sg.R[1] = var34.y;
      sg.R[2] = var34.z;
      dev.purxiy.features.knife.KnifeISO885912.angles(var35, sg.R[3], sg.R[5], sg.R);
      short var55 = 30721;
      long var10002 = 8461465575030463160L ^ var2;
      sg.R[6] = sp;
      short var56 = 32444;
      var10002 = 7861005268123327501L ^ var2;
      sg.R[7] = pp;
   }

   private static void B(char var0, KnifeListener_H var1, int var2, short var3, KnifeClip.u var4) {
      long var5 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      boolean var7 = false;
      if (pa) {
         boolean var10000;
         boolean var10001;
         label41: {
            label40: {
               pd = 0.06F;
               z.impulse(-2.2F);
               if (var1.hitSounds()) {
                  dev.purxiy.features.knife.KnifeSounds.play(
                     var1, a(493740690 - (char)-16674, 493740690 - (char)-8544, (int)var5), pk ? 1.0F : 0.85F, pk ? 0.94F : 1.0F, true
                  );
                  var10000 = pk;
                  var10001 = false;
                  if (var0 < 0) {
                     break label41;
                  }

                  if (false) {
                     break label40;
                  }

                  if (pk) {
                     dev.purxiy.features.knife.KnifeSounds.play(var1, a(493740690 - (char)-16676, 493740690 - (char)-22757, (int)var5), 0.8F, 1.0F, true);
                  }
               }

               var10000 = V;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000) {
               return;
            }

            var10000 = true;
         }

         V = var10000;
         dev.purxiy.features.knife.KnifePipeline3.hit(var1, pW, pt, pk);
      }
   }

   private static void M(long var0, KnifeClip.u var2, float var3, float var4) {
      KnifeListener_H var10 = null;
      List var6 = var2.U;
      boolean var5 = false;

      while (true) {
         int var10000 = sC;

         KnifeClip.f var7;
         do {
            if (var10000 >= var6.size()) {
               return;
            }

            Object var8 = var6.get(sC);
            if (!var5) {
               if (!(((KnifeClip.f)var8).time() <= var4)) {
                  return;
               }

               var8 = var6.get(sC++);
            }

            var7 = (KnifeClip.f)var8;
            float var15;
            var10000 = (var15 = var7.time() - (var3 - 0.05F)) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
         } while (var5);

         if (var10000 >= 0 && (g != null || var5)) {
            label48: {
               String var9 = var7.kind();
               if (var9.equals("sound")) {
                  float var13 = 0.0F;
                  float var12 = 0.0F;
                  String var11 = null;
                  boolean var14;
                  label45: {
                     label44: {
                        var10 = g;
                        var11 = var7.name();
                        var12 = var7.volume();
                        var13 = var7.pitch();
                        KnifeDraw.Inner_s var10004 = pD;
                        if (!var5) {
                           if (pD == KnifeDraw.Inner_s.O) {
                              break label44;
                           }

                           var10004 = pD;
                        }

                        if (var10004 != KnifeDraw.Inner_s.L) {
                           var14 = false;
                           break label45;
                        }
                     }

                     var14 = true;
                  }

                  dev.purxiy.features.knife.KnifeSounds.play(var10, var11, var12, var13, var14);
                  if (!var5) {
                     break label48;
                  }
               }

               dev.purxiy.features.knife.KnifePipeline3.event(g, var7.name());
            }

            if (var5) {
               return;
            }
         }
      }
   }

   static Vector3f spin(Quaternionf var0, Quaternionf var1, float var2, Vector3f var3) {
      Quaternionf var4 = new Quaternionf(var1).mul(new Quaternionf(var0).conjugate());
      if (var4.w < 0.0F) {
         var4.set(-var4.x, -var4.y, -var4.z, -var4.w);
      }

      float var5 = (float)Math.acos((double)Math.clamp(var4.w, -1.0F, 1.0F));
      float var6 = (float)Math.sin((double)var5);
      return !(var6 < 1.0E-6F) && !(var2 <= 0.0F) ? var3.set(var4.x, var4.y, var4.z).mul(2.0F * var5 / (var6 * var2)) : var3.zero();
   }

   private static void c(char var0, int var1, char var2, KnifeListener_H var3) {
      int var16 = 0;
      int var10002 = 0;
      int var21 = 0;
      long var4;
      boolean var6;
      Vector3f var7;
      float var13;
      label111: {
         var4 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48;
         sg.rotation(pH);
         var7 = sg.position(new Vector3f());
         var6 = false;
         KnifeClip.h var10000 = b;
         if (!var6) {
            if (b == null) {
               var13 = 1.0F;
               break label111;
            }

            var10000 = b;
         }

         var13 = var10000.M;
      }

      int var9;
      label105: {
         label114: {
            float var8 = var13;
            var3.blade(d, p2);
            pH.transform(d.mul(var8)).add(var7);
            pH.transform(p2.mul(var8)).add(var7);
            var9 = sx * a(22886, 7893873419902366004L ^ var4);
            pf[var9] = O;
            pf[var9 + 1] = d.x;
            pf[var9 + 2] = d.y;
            pf[var9 + 3] = d.z;
            pf[var9 + 4] = p2.x;
            pf[var9 + 5] = p2.y;
            pf[var9 + a(30721, 8461444401779249234L ^ var4)] = p2.z;
            KnifeClip.u var10 = pq;
            KnifeClip.u var14 = var10;
            if (!var6) {
               if (var10 == null) {
                  break label114;
               }

               var14 = var10;
            }

            var13 = var14.R;
            if (!var6) {
               if (!(var14.R >= 0.0F)) {
                  break label114;
               }

               var13 = pZ;
            }

            float var10001 = var10.R;
            if (!var6) {
               if (!(var13 >= var10.R)) {
                  break label114;
               }

               var13 = pZ;
               var10001 = var10.v;
            }

            float var23;
            var16 = (((var23 = var13 - var10001) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1)));
            boolean var19 = var6;
            if (var2 > 0) {
               if (!var6) {
                  if (var16 > 0) {
                     break label114;
                  }

                  var16 = ((var3.slashFx()) ? 1 : 0);
               }

               var19 = var6;
            }

            if (var19) {
               break label105;
            }

            if ((var16) != 0) {
               var16 = ((1));
               break label105;
            }
         }

         var16 = ((0));
      }

      int var11;
      label77: {
         label76: {
            var11 = var16;
            int var17 = ((var3.ambientFx()) ? 1 : 0);
            if (!var6) {
               if (var17 == 0) {
                  break label76;
               }

               var17 = var11;
            }

            if (var17 == 0) {
               var13 = pV.value() * (0.22F + 0.2F * s_.value());
               break label77;
            }
         }

         var13 = 0.0F;
      }

      float var12;
      int var20;
      float var22;
      label68: {
         label67: {
            label115: {
               var12 = var13;
               var20 = var9;
               var10002 = 32444;
               if (var1 > 0) {
                  var21 = ((a(32444, 7860991789305501415L ^ var4)));
                  if (var6) {
                     break label115;
                  }

                  var20 = var9 + var21;
                  var10002 = var11;
               }

               if (var1 <= 0) {
                  break label67;
               }

               if (var10002 != 0) {
                  var10002 = s1;
                  break label67;
               }

               var22 = var12;
               if (var6) {
                  break label68;
               }

               float var24;
               var21 = (((var24 = var12 - 0.02F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1)));
            }

            var22 = var21 > 0 ? -1.0F : 0.0F;
            break label68;
         }

         var22 = (float)var10002;
      }

      pf[var20] = var22;
      pf[var9 + a(12400, 2950824552311150625L ^ var4)] = var11 != 0 ? pi : var12;
      sx = (sx + 1) % a(24201, 4263649485879686870L ^ var4);
      p0 = Math.min(a(19995, 4950846128881149517L ^ var4), p0 + 1);
   }

   public static float clock() {
      return O;
   }

   public static int pathCount() {
      return p0;
   }

   public static float moment(int var0, Vector3f var1, Vector3f var2) {
      int var3 = Math.floorMod(sx - 1 - var0, 240) * 9;
      var1.set(pf[var3 + 1], pf[var3 + 2], pf[var3 + 3]);
      var2.set(pf[var3 + 4], pf[var3 + 5], pf[var3 + 6]);
      return pf[var3];
   }

   public static int arcOf(int var0) {
      return (int)pf[Math.floorMod(sx - 1 - var0, 240) * 9 + 7];
   }

   public static float arcStrengthOf(int var0) {
      return pf[Math.floorMod(sx - 1 - var0, 240) * 9 + 8];
   }

   public static boolean actionCrit() {
      return pk;
   }

   @Nullable
   public static KnifeClip.u action() {
      return pq;
   }

   public static float actionTime() {
      return pZ;
   }

   public static boolean actionStruck() {
      return pa;
   }

   public static void reset() {
      pr = null;
      ph = null;
      b = null;
      g = null;
      pq = null;
      pT = false;
      x = 0L;
      sl = true;
      p0 = 0;
      c = false;
   }

   static float decay(float var0, float var1, float var2, float var3) {
      if (var0 < 0.0F) {
         return -decay(-var0, -var1, var2, var3);
      } else if (!(var0 < 1.0E-6F) && !(var3 >= var2)) {
         float var4 = Math.min(var1, 0.0F);
         float var5 = var4 < 0.0F ? Math.min(var2, -5.0F * var0 / var4) : var2;
         if (var3 >= var5) {
            return 0.0F;
         } else {
            float var6 = var5 * var5;
            float var7 = var6 * var5;
            float var8 = var7 * var5;
            float var9 = var8 * var5;
            float var10 = (-8.0F * var4 * var5 - 20.0F * var0) / var6;
            float var11 = -(var10 * var6 + 6.0F * var4 * var5 + 12.0F * var0) / (2.0F * var9);
            float var12 = (3.0F * var10 * var6 + 16.0F * var4 * var5 + 30.0F * var0) / (2.0F * var8);
            float var13 = -(3.0F * var10 * var6 + 12.0F * var4 * var5 + 20.0F * var0) / (2.0F * var7);
            return ((((var11 * var3 + var12) * var3 + var13) * var3 + var10 * 0.5F) * var3 + var4) * var3 + var0;
         }
      } else {
         return 0.0F;
      }
   }

   public static void devPlay(String var0) {
      long var1 = 8760747798507L;
      long var3 = var1 ^ 116717387616915L;
      long var5 = var1 ^ 33453063830579L;
      KnifeClip.u var7 = X(var3, var0);
      if (var7 != null) {
         boolean var10000;
         label31: {
            if (!var0.startsWith("slash")) {
               if (!var0.equals("crit")) {
                  if (!var0.equals("thrust")) {
                     if (!var0.startsWith("gen:attack")) {
                        var10000 = false;
                        break label31;
                     }
                  }
               }
            }

            var10000 = true;
         }

         boolean var8 = var10000;
         KnifeDraw.Inner_s var12;
         if (var8) {
            var12 = KnifeDraw.Inner_s.O;
         } else {
            int var16 = -985515330 - -((char)-22431);
            int var20 = 985515330 - 20787;
            var12 = var0.equals("chop") ? KnifeDraw.Inner_s.L : KnifeDraw.Inner_s.G;
         }

         A(var7, var12, 0.2F, var5, 0.0F, g != null ? g.tempo() : 1.0F);
      }
   }

   @Nullable
   private static KnifeClip.u X(long var0, String var2) {
      int var12 = 0;
      KnifeClip.h var4 = b;
      boolean var3 = false;
      if (var4 == null) {
         return null;
      } else {
         String var10000 = var2;
         if (!var3) {
            if (!var2.startsWith(a(-1490003760 + -((char)-6356), 1490003760 + (char)-9526, (int)var0))) {
               return var4.clip(var2);
            }

            var10000 = var2;
         }

         String[] var5;
         Random var6;
         KnifeCircle.m var7;
         var5 = var10000.split(":");
         var6 = var5.length > 2 ? new Random(Long.parseLong(var5[2])) : m;
         var7 = new KnifeCircle.m();
         String var8 = var5[1];
         byte var9 = -1;
         var12 = var8.hashCode();
         label100:
         if (!var3) {
            switch (var12) {
               case -1407259064:
                  var12 = ((var8.equals("attack")) ? (byte)1 : (byte)0);
                  if (var3) {
                     break label100;
                  }

                  if (var12 == 0) {
                     break;
                  }

                  var9 = 0;
                  if (!var3) {
                     break;
                  }
               case 3062234:
                  int var14 = -1490003760 + -((char)-6339);
                  int var19 = 1490134830 - (char)-8883;
                  int var24 = (int)var0;
                  var12 = ((var8.equals("crit")) ? (byte)1 : (byte)0);
                  if (var3) {
                     break label100;
                  }

                  if (var12 == 0) {
                     break;
                  }

                  var9 = 1;
                  if (!var3) {
                     break;
                  }
               case 3146030:
                  int var15 = -1490003760 + -((char)-6351);
                  int var20 = -1490134830 - -((char)-20265);
                  int var25 = (int)var0;
                  var12 = ((var8.equals("flow")) ? (byte)1 : (byte)0);
                  if (var3) {
                     break label100;
                  }

                  if (var12 == 0) {
                     break;
                  }

                  var9 = 2;
                  if (!var3) {
                     break;
                  }
               case 113291:
                  int var16 = -1490003760 + -((char)-6350);
                  int var21 = -1490003760 + -((char)-1880);
                  int var26 = (int)var0;
                  var12 = ((var8.equals("run")) ? (byte)1 : (byte)0);
                  if (var3) {
                     break label100;
                  }

                  if (var12 == 0) {
                     break;
                  }

                  var9 = 3;
                  if (!var3) {
                     break;
                  }
               case 3227604:
                  int var17 = -1490003760 + -((char)-6336);
                  int var22 = 1490134830 - (char)-14062;
                  int var27 = (int)var0;
                  var12 = ((var8.equals("idle")) ? (byte)1 : (byte)0);
                  if (var3) {
                     break label100;
                  }

                  if (var12 != 0) {
                     var9 = 4;
                  }
            }

            var12 = var9;
         }

         if (!var3) {
            switch (var12) {
               case 0:
                  return dev.purxiy.features.knife.KnifeCircle.attack(var4, var6, KnifeCircle.p.v, N, N, var7);
               case 1:
                  return dev.purxiy.features.knife.KnifeCircle.attack(var4, var6, KnifeCircle.p.H, N, N, var7);
               case 2:
                  return dev.purxiy.features.knife.KnifeCircle.flow(var4, var6, KnifeCircle.x.X, pe, var7, true);
               case 3:
                  return dev.purxiy.features.knife.KnifeCircle.flow(var4, var6, KnifeCircle.x.q, M, var7, true);
               case 4:
                  return dev.purxiy.features.knife.KnifeCircle.flow(var4, var6, KnifeCircle.x.i, N, var7, true);
               default:
                  var12 = 0;
            }
         }

         int var10 = var12;

         do {
            short var18 = 11611;
            long var23 = 5211016220431996523L ^ var0;
            if (var10 >= 500) {
               break;
            }

            KnifeClip.u var13 = dev.purxiy.features.knife.KnifeCircle.flow(var4, var6, KnifeCircle.x.a, pe, new KnifeCircle.m(), true);
            if (var3) {
               return var13;
            }

            KnifeClip.u var11 = var13;
            if (!var3) {
               if (var11.o.equals(var5[1])) {
                  return var11;
               }

               var10++;
            }
         } while (!var3);

         return null;
      }
   }

   public static void devHold(@Nullable String var0, float var1) {
      KnifeClip.u var10000;
      label12: {
         long var2 = 113826457037158L;
         long var4 = var2 ^ 11368487359518L;
         pN = var0;
         pP = var1;
         if (var0 != null) {
            if (var0.startsWith("gen:")) {
               var10000 = X(var4, var0);
               break label12;
            }
         }

         var10000 = null;
      }

      pS = var10000;
   }

   public static void devFlow(boolean var0, long var1) {
      px = var0;
      if (var1 != 0L) {
         m = new Random(var1);
      }
   }

   public static void devTrace(float var0) {
      pK = O + var0;
   }

   private static void e(long var0) {
      if (!(O > pK) && b != null && g != null) {
         Vector3f var2 = new Vector3f();
         Vector3f var3 = new Vector3f();
         moment(0, var2, var3);
         Locale var10000 = Locale.ROOT;
         short var4 = 1820;
         long var6 = 2059757558657842555L ^ var0;
         Object[] var5 = new Object[]{O, var3.x, var3.y, var3.z, sg.R[0], sg.R[1], null, null, null, null};
         short var10004 = 30721;
         long var10005 = 8461498366666343020L ^ var0;
         var5[6] = sg.R[2];
         var10004 = 32444;
         var10005 = 7860904879263712473L ^ var0;
         short var10006 = 30721;
         long var10007 = 8461498366666343020L ^ var0;
         var5[7] = sg.R[6];
         var10004 = 3916;
         var10005 = 3426188563331904812L ^ var0;
         var5[8] = pq == null ? "-" : pD + ":" + pq.o;
         var10004 = 5157;
         var10005 = 4334187513522908737L ^ var0;
         var5[9] = pZ;
         log(String.format(var10000, "trace %.4f tip %.4f %.4f %.4f hand %.4f %.4f %.4f left %.2f %s %.3f", var5));
      }
   }

   public static void film(Path var0, String var1, float var2, String var3) {
      pQ = var3;
      i = var0;
      j = var1;
      sS = 1.0F / var2;
      e = 0;
      pn = 0;
      pE = -1;
   }

   private static KnifeISO885912 d(long var0, KnifeListener_H var2) {
      long var3 = var0 ^ 23134983737845L;
      long var5 = var0 ^ 106932067974997L;
      long var7 = var0 ^ 108186202230018L;
      long var9 = var0 ^ 121698312353859L;
      boolean var14 = false;
      if (e > pn) {
         return sg;
      } else {
         class_746 var15 = class_310.method_1551().field_1724;
         if (pE < 0) {
            boolean var16 = j.startsWith("flow:");
            KnifeClip.u var17 = var16 ? null : X(var3, j);
            if (var17 == null && !var16) {
               log("no clip " + j);
               i = null;
               return sg;
            }

            label118: {
               sZ.set(N.position(new Vector3f()));
               R.set(pM);
               ps.zero();
               sw.zero();
               pB = 99.0F;
               pq = null;
               boolean var10000 = var16;
               if (true) {
                  if (var16) {
                     px = true;
                     pE = Math.round(Float.parseFloat(j.substring(5)) / sS);
                     if (true) {
                        break label118;
                     }
                  }

                  var10000 = j.startsWith("slash");
               }

               label100:
               if (true) {
                  if (!var10000) {
                     if (!j.equals("crit")) {
                        if (!j.equals("thrust")) {
                           if (!j.startsWith("gen:attack")) {
                              var10000 = false;
                              break label100;
                           }
                        }
                     }
                  }

                  var10000 = true;
               }

               boolean var18 = var10000;
               A(var17, var18 ? KnifeDraw.Inner_s.O : KnifeDraw.Inner_s.G, 0.2F, var5, 0.0F, var2.tempo());
               if (j.equals(a(794022060 - 12344, 794022060 - 14696, (int)var0))) {
                  pB = 99.0F;
               }

               if (!pQ.isEmpty()) {
                  label120: {
                     class_310 var19 = class_310.method_1551();
                     pa = true;
                     pk = pQ.equals("crit");
                     class_239 var21 = var19.field_1765;
                     if (true) {
                        if (var21 instanceof class_3966 var20) {
                           pW = var20.method_17782();
                           pt = var20.method_17784();
                           if (true) {
                              break label120;
                           }
                        }

                        pW = null;
                     }

                     pt = var19.field_1765 != null ? var19.field_1765.method_17784() : null;
                  }

                  pi = pk ? 1.35F : 1.1F;
               }

               pE = Math.round((var17.E / T + 0.25F) / sS);
            }

            int var55 = (int)var0;
            var55 = 794022060 - 7574;
            var55 = 794022060 - 12365;
            log("film " + j + ": " + pE + " frames");
            if (var15 != null) {
               float var11 = 1.0E-4F;
               float var12 = 1.0F;
               c(var9, var15, var12, var11);
            }
         } else {
            float var22 = sS;

            while (var22 > 1.0E-6F && var15 != null) {
               float var24 = Math.min(var22, 0.004166667F);
               c(var9, var15, 1.0F, var24);
               var22 -= var24;
               if (false) {
                  break;
               }
            }
         }

         if (e < pE) {
            int var42 = 794022060 - 12336;
            int var54 = 794022060 - 14257;
            int var60 = (int)var0;
            Path var23 = i.resolve(String.format(Locale.ROOT, "f%04d.png", e++));
            dev.purxiy.gfx.GfxPurxiyHUD.get().requestScreenshot(var3x -> {
               boolean var4 = false;

               try {
                  class_1011 var5x = var3x;

                  try {
                     Files.createDirectories(var23.getParent());
                     var3x.method_4314(var23);
                  } catch (Throwable var9x) {
                     if (var3x != null) {
                        try {
                           var5x.close();
                        } catch (Throwable var8) {
                           var9x.addSuppressed(var8);
                        }
                     }

                     throw var9x;
                  }

                  if (var3x != null) {
                     var3x.close();
                  }
               } catch (Exception var10) {
                  int var10001x = 1064681610 - (char)-11484;
                  int var10002x = 1064681610 - (char)-2602;
                  int var10003x = (int)var7;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not save wield film frame {}", var23, var10);
               }

               pn++;
            });
            return sg;
         } else {
            int var25 = e;
            if (true) {
               String var31 = String.valueOf(i);
               int var40 = 794022060 - 12349;
               int var51 = 794022060 - 1678;
               int var58 = (int)var0;
               var51 = 794022060 - 12361;
               var58 = -794022060 - -5037;
               int var62 = (int)var0;
               log("film done: " + var25 + " frames in " + var31);
               i = null;
               int var32 = 794022060 - 12373;
               var40 = 794022060 + 10383;
               var51 = (int)var0;
               if (!j.startsWith("flow:")) {
                  return sg;
               }

               var25 = 0;
            }

            px = ((var25) != 0);
            return sg;
         }
      }
   }

   public static void devReload() {
      dev.purxiy.features.knife.KnifeClip.clear();
      pr = null;
      ph = null;
   }

   public static String describe() {
      return String.format(
         Locale.ROOT,
         "held %s sheet %s action %s %s %.3f shown %.3f %.3f %.3f %.1f %.1f %.1f left %.2f",
         g == null ? "-" : g.identity(),
         ph,
         pD,
         pq == null ? "-" : pq.o,
         pZ,
         sg.R[0],
         sg.R[1],
         sg.R[2],
         sg.R[3],
         sg.R[4],
         sg.R[5],
         sg.R[6]
      );
   }

   static void log(String var0) {
      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Wield: {}", var0);
   }
   static {
      String[] var13 = new String[45];
      int var11 = 0;
      String var10 = "\u001bz\u008a/Ä*·ü\u0006b\u000bI÷¦g\u0004^¨(ß\u0004Ä×Úö\t =¦\u000e¤³â\u00ad(\u0006+:`Ñ\u0083£\u0005¡j\u0003a\u0089\u0005Ô[\u00adG\\\u0006£]\u0096:@A\u0004û_s\"\tÍÚIo¦ØòCj\u0003³\u001e\r\u000bM\u009euµ¸øÀL¢Zz\u0006â¯¾dE\u008a\u0007$YÙy\u009e\u009bÐ\u0004Ö\u0084Ð\u0004\u0004ñ\u001b2ª\u0005E4\u0007\u0091\u0085\"\u0010\u001a6,¤í¬+o\u00adå-~3\u008aõvÃ;|\u0018Üc7Äú\u0097·ä\u008aÞ0´ö\u0004õ/üé\u0005^HÝ\u001aC\u000b\u008c±\u00ad|9\u000e*õ\u001c\u009ef\n\u0082\u001cßñä\u009e\u001b\u0095×þ\u0005Ê\tN\u009fQ\u0005s\u009aÂûD\u000b\u0018Ü¯3ékÈ6Ó5\u0012\u0005ÕÀ¸uu\u0004Qq º\u0004\u009a«üb\u0003j4uCâ\u0010\u00adÜ@\u001dZtÓii.Éñ\u0080Hp=^\u009cúDÇoë¿Þü\u008b ÙÀí\u0098\u0080\u00037¿ê¸{£\u0007Ô\u0018\u0094Ô\u008e©\u009eÞøÝ\u007f\u0098\u008eÄO\u007f<½y¨Ê2\u0081J\u0005ÒÛMÅ1\u0004öcQ\u001e\u0005®Sz}*\u000b\u008e}\rÉ·w!½\u009edý\u0005lv\u009bÝ\u008bPM\u0094Ê¾E³A\nkg\u00941\u0086qÒT\u0091w¨~Í\u0087¾8Ð\u008d\u00127ÈjKÆ\u0006ü\u000b\u009b\u0000k\u0093\\b³\u009bé\u0094ÉÀ\u009a\u0014\u0003Ú\u0085Ðß>0\u0095!h(ç#H\t©|;X~8%ì\u008f\u009b\u0091PSÝô\\\u0003\u0017äÚ\u00049ØÄÑ\u0004ä~\u0013½\u0006\u0088ÌB\u0083\fÿ\u0007\u001b\u008d_ûgþá\u0004W`û%";
      int var12 = "\u001bz\u008a/Ä*·ü\u0006b\u000bI÷¦g\u0004^¨(ß\u0004Ä×Úö\t =¦\u000e¤³â\u00ad(\u0006+:`Ñ\u0083£\u0005¡j\u0003a\u0089\u0005Ô[\u00adG\\\u0006£]\u0096:@A\u0004û_s\"\tÍÚIo¦ØòCj\u0003³\u001e\r\u000bM\u009euµ¸øÀL¢Zz\u0006â¯¾dE\u008a\u0007$YÙy\u009e\u009bÐ\u0004Ö\u0084Ð\u0004\u0004ñ\u001b2ª\u0005E4\u0007\u0091\u0085\"\u0010\u001a6,¤í¬+o\u00adå-~3\u008aõvÃ;|\u0018Üc7Äú\u0097·ä\u008aÞ0´ö\u0004õ/üé\u0005^HÝ\u001aC\u000b\u008c±\u00ad|9\u000e*õ\u001c\u009ef\n\u0082\u001cßñä\u009e\u001b\u0095×þ\u0005Ê\tN\u009fQ\u0005s\u009aÂûD\u000b\u0018Ü¯3ékÈ6Ó5\u0012\u0005ÕÀ¸uu\u0004Qq º\u0004\u009a«üb\u0003j4uCâ\u0010\u00adÜ@\u001dZtÓii.Éñ\u0080Hp=^\u009cúDÇoë¿Þü\u008b ÙÀí\u0098\u0080\u00037¿ê¸{£\u0007Ô\u0018\u0094Ô\u008e©\u009eÞøÝ\u007f\u0098\u008eÄO\u007f<½y¨Ê2\u0081J\u0005ÒÛMÅ1\u0004öcQ\u001e\u0005®Sz}*\u000b\u008e}\rÉ·w!½\u009edý\u0005lv\u009bÝ\u008bPM\u0094Ê¾E³A\nkg\u00941\u0086qÒT\u0091w¨~Í\u0087¾8Ð\u008d\u00127ÈjKÆ\u0006ü\u000b\u009b\u0000k\u0093\\b³\u009bé\u0094ÉÀ\u009a\u0014\u0003Ú\u0085Ðß>0\u0095!h(ç#H\t©|;X~8%ì\u008f\u009b\u0091PSÝô\\\u0003\u0017äÚ\u00049ØÄÑ\u0004ä~\u0013½\u0006\u0088ÌB\u0083\fÿ\u0007\u001b\u008d_ûgþá\u0004W`û%"
         .length();
      char var9 = '\b';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var14 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var14;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 121;
                     case 1 -> 47;
                     case 2 -> 69;
                     case 3 -> 100;
                     case 4 -> 117;
                     case 5 -> 37;
                     default -> 16;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var37;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var37;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     ab = var13;
                     bb = new String[45];
                     long var0 = 65114641423461L;
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "¾aÜ\u009dìÂb)¤á\u0010\u0086å*Ã@\u0089h\u0097²q\u0006ªTÆ\u0082rÌ¹\u0098¶\u0082F$²¤°s\u0011\u001d|NÅòs\u0093TÀR\u0084û±q¬\u009e£-4\tÇ¥c\u000eÛ0Âc\u008a\u00adÖd\u009dâ\u00177Ám\u0007\u000e\u000b\u0093yi\u00847I\u009d2©c!G7\u009f\u0018æ";
                     int var5 = "¾aÜ\u009dìÂb)¤á\u0010\u0086å*Ã@\u0089h\u0097²q\u0006ªTÆ\u0082rÌ¹\u0098¶\u0082F$²¤°s\u0011\u001d|NÅòs\u0093TÀR\u0084û±q¬\u009e£-4\tÇ¥c\u000eÛ0Âc\u008a\u00adÖd\u009dâ\u00177Ám\u0007\u000e\u000b\u0093yi\u00847I\u009d2©c!G7\u009f\u0018æ"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var30 = var3++;
                        long var43 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var43 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var30] = var58;
                                 if (var2 >= var5) {
                                    cb = var6;
                                    db = new Integer[14];
                                    short var20 = 2878;
                                    sV = 9;
                                    short var21 = 5122;
                                    G = 240;
                                    m = new Random();
                                    pD = KnifeDraw.Inner_s.G;
                                    T = 1.0F;
                                    pi = 1.0F;
                                    N = new KnifeISO885912();
                                    pe = new KnifeISO885912();
                                    M = new KnifeISO885912();
                                    sR = new KnifeISO885912();
                                    a = new KnifeISO885912();
                                    sg = new KnifeISO885912();
                                    p3 = new KnifeISO885912();
                                    pM = new Quaternionf();
                                    pJ = new Quaternionf();
                                    sf = new Quaternionf();
                                    E = new Quaternionf();
                                    s3 = new Quaternionf();
                                    w = new Vector3f();
                                    sG = new Vector3f();
                                    p6 = new Vector3f();
                                    pL = new Vector3f();
                                    sZ = new Vector3f();
                                    S = new Vector3f();
                                    ps = new Vector3f();
                                    sw = new Vector3f();
                                    R = new Quaternionf();
                                    pl = new Quaternionf();
                                    sp = 1.0F;
                                    U = new Vector3f();
                                    sK = new Vector3f();
                                    pz = new Vector3f(1.0F, 0.0F, 0.0F);
                                    pB = 99.0F;
                                    sU = 0.2F;
                                    sl = true;
                                    pY = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 30.0F, 10.0F);
                                    A = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 34.0F, 11.0F);
                                    C = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 90.0F, 17.0F);
                                    s_ = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 55.0F, 13.0F);
                                    pI = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 70.0F, 13.0F);
                                    sE = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 160.0F, 11.0F);
                                    pR = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 120.0F, 15.0F);
                                    se = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 120.0F, 15.0F);
                                    z = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 13.0F);
                                    l = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                                    po = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 140.0F, 22.0F);
                                    pV = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 90.0F, 18.0F);
                                    pu = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 160.0F, 24.0F);
                                    u = true;
                                    pb = 99.0F;
                                    pO = 1.0F;
                                    sD = new KnifeCircle.m();
                                    W = new KnifeCircle.m();
                                    pj = -99.0F;
                                    py = 1.0F;
                                    pf = new float[2160];
                                    d = new Vector3f();
                                    p2 = new Vector3f();
                                    pH = new Quaternionf();
                                    Y = 3.0F;
                                    pK = -1.0F;
                                    pQ = "";
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "¯zàÂ¾¥Ä[-öôhj\u0097\u0015g";
                                 var5 = "¯zàÂ¾¥Ä[-öôhj\u0097\u0015g".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var30 = var3++;
                           var43 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "FÆ\n\u0005ä/îú}Øé¯q";
                  var12 = "FÆ\n\u0005ä/îú}Øé¯q".length();
                  var9 = 2;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 19707) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 246;
            case 1 -> 54;
            case 2 -> 215;
            case 3 -> 69;
            case 4 -> 151;
            case 5 -> 71;
            case 6 -> 67;
            case 7 -> 231;
            case 8 -> 13;
            case 9 -> 139;
            case 10 -> 73;
            case 11 -> 230;
            case 12 -> 120;
            case 13 -> 169;
            case 14 -> 242;
            case 15 -> 149;
            case 16 -> 70;
            case 17 -> 32;
            case 18 -> 25;
            case 19 -> 239;
            case 20 -> 61;
            case 21 -> 100;
            case 22 -> 217;
            case 23 -> 227;
            case 24 -> 181;
            case 25 -> 83;
            case 26 -> 126;
            case 27 -> 87;
            case 28 -> 187;
            case 29 -> 158;
            case 30 -> 225;
            case 31 -> 162;
            case 32 -> 133;
            case 33 -> 255;
            case 34 -> 63;
            case 35 -> 118;
            case 36 -> 161;
            case 37 -> 191;
            case 38 -> 189;
            case 39 -> 134;
            case 40 -> 249;
            case 41 -> 205;
            case 42 -> 201;
            case 43 -> 167;
            case 44 -> 144;
            case 45 -> 62;
            case 46 -> 93;
            case 47 -> 4;
            case 48 -> 103;
            case 49 -> 38;
            case 50 -> 143;
            case 51 -> 148;
            case 52 -> 202;
            case 53 -> 251;
            case 54 -> 235;
            case 55 -> 72;
            case 56 -> 156;
            case 57 -> 124;
            case 58 -> 92;
            case 59 -> 248;
            case 60 -> 166;
            case 61 -> 121;
            case 62 -> 77;
            case 63 -> 150;
            case 64 -> 33;
            case 65 -> 41;
            case 66 -> 84;
            case 67 -> 236;
            case 68 -> 131;
            case 69 -> 212;
            case 70 -> 178;
            case 71 -> 7;
            case 72 -> 60;
            case 73 -> 55;
            case 74 -> 119;
            case 75 -> 192;
            case 76 -> 220;
            case 77 -> 222;
            case 78 -> 28;
            case 79 -> 97;
            case 80 -> 160;
            case 81 -> 128;
            case 82 -> 16;
            case 83 -> 58;
            case 84 -> 52;
            case 85 -> 112;
            case 86 -> 21;
            case 87 -> 228;
            case 88 -> 214;
            case 89 -> 209;
            case 90 -> 3;
            case 91 -> 157;
            case 92 -> 85;
            case 93 -> 2;
            case 94 -> 66;
            case 95 -> 12;
            case 96 -> 99;
            case 97 -> 140;
            case 98 -> 177;
            case 99 -> 104;
            case 100 -> 175;
            case 101 -> 137;
            case 102 -> 31;
            case 103 -> 176;
            case 104 -> 216;
            case 105 -> 17;
            case 106 -> 117;
            case 107 -> 23;
            case 108 -> 135;
            case 109 -> 107;
            case 110 -> 111;
            case 111 -> 195;
            case 112 -> 15;
            case 113 -> 123;
            case 114 -> 219;
            case 115 -> 8;
            case 116 -> 146;
            case 117 -> 182;
            case 118 -> 208;
            case 119 -> 172;
            case 120 -> 204;
            case 121 -> 247;
            case 122 -> 10;
            case 123 -> 238;
            case 124 -> 130;
            case 125 -> 86;
            case 126 -> 207;
            case 127 -> 213;
            case 128 -> 141;
            case 129 -> 129;
            case 130 -> 82;
            case 131 -> 132;
            case 132 -> 194;
            case 133 -> 14;
            case 134 -> 106;
            case 135 -> 88;
            case 136 -> 174;
            case 137 -> 170;
            case 138 -> 57;
            case 139 -> 113;
            case 140 -> 127;
            case 141 -> 80;
            case 142 -> 125;
            case 143 -> 115;
            case 144 -> 45;
            case 145 -> 241;
            case 146 -> 155;
            case 147 -> 173;
            case 148 -> 234;
            case 149 -> 59;
            case 150 -> 152;
            case 151 -> 46;
            case 152 -> 81;
            case 153 -> 68;
            case 154 -> 89;
            case 155 -> 180;
            case 156 -> 18;
            case 157 -> 136;
            case 158 -> 159;
            case 159 -> 142;
            case 160 -> 75;
            case 161 -> 19;
            case 162 -> 65;
            case 163 -> 34;
            case 164 -> 40;
            case 165 -> 245;
            case 166 -> 44;
            case 167 -> 37;
            case 168 -> 78;
            case 169 -> 193;
            case 170 -> 42;
            case 171 -> 91;
            case 172 -> 35;
            case 173 -> 165;
            case 174 -> 90;
            case 175 -> 24;
            case 176 -> 6;
            case 177 -> 237;
            case 178 -> 253;
            case 179 -> 250;
            case 180 -> 164;
            case 181 -> 95;
            case 182 -> 116;
            case 183 -> 223;
            case 184 -> 0;
            case 185 -> 153;
            case 186 -> 26;
            case 187 -> 199;
            case 188 -> 36;
            case 189 -> 203;
            case 190 -> 184;
            case 191 -> 1;
            case 192 -> 29;
            case 193 -> 11;
            case 194 -> 138;
            case 195 -> 50;
            case 196 -> 102;
            case 197 -> 27;
            case 198 -> 244;
            case 199 -> 56;
            case 200 -> 224;
            case 201 -> 74;
            case 202 -> 20;
            case 203 -> 232;
            case 204 -> 110;
            case 205 -> 218;
            case 206 -> 94;
            case 207 -> 198;
            case 208 -> 206;
            case 209 -> 51;
            case 210 -> 9;
            case 211 -> 98;
            case 212 -> 186;
            case 213 -> 154;
            case 214 -> 240;
            case 215 -> 5;
            case 216 -> 47;
            case 217 -> 30;
            case 218 -> 43;
            case 219 -> 196;
            case 220 -> 96;
            case 221 -> 252;
            case 222 -> 53;
            case 223 -> 64;
            case 224 -> 48;
            case 225 -> 185;
            case 226 -> 49;
            case 227 -> 76;
            case 228 -> 226;
            case 229 -> 168;
            case 230 -> 163;
            case 231 -> 254;
            case 232 -> 243;
            case 233 -> 39;
            case 234 -> 101;
            case 235 -> 79;
            case 236 -> 114;
            case 237 -> 233;
            case 238 -> 145;
            case 239 -> 188;
            case 240 -> 211;
            case 241 -> 200;
            case 242 -> 179;
            case 243 -> 122;
            case 244 -> 171;
            case 245 -> 183;
            case 246 -> 105;
            case 247 -> 229;
            case 248 -> 147;
            case 249 -> 108;
            case 250 -> 22;
            case 251 -> 221;
            case 252 -> 197;
            case 253 -> 109;
            case 254 -> 210;
            default -> 190;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17995;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static enum Inner_s {
      r(),
      O(),
      L(),
      W(),
      x(),
      p(),
      G;

      private static final long[] a;
      private static final Integer[] b;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var13 = 67343466182879L;
         String[] var6 = new String[7];
         int var10 = 0;
         String var9 = "\f\nP\u0004\u001b\u0007Iz\u0004\f\u001dGz\u0004\u000e\u0003Iz\u0006\t\u001bRlpL";
         int var11 = "\f\nP\u0004\u001b\u0007Iz\u0004\f\u001dGz\u0004\u000e\u0003Iz\u0006\t\u001bRlpL".length();
         char var8 = 3;
         int var18 = -1;

         label61:
         while (true) {
            String var10000 = var9.substring(++var18, var18 + var8);
            int var10001 = -1;

            while (true) {
               char[] var32;
               label56: {
                  char[] var21 = var10000.toCharArray();
                  int var10003 = var21.length;
                  int var12 = 0;
                  var32 = var21;
                  int _vf_len_2 = var10003;
                  char[] var40;
                  int var10004;
                  if (var10003 <= 1) {
                     var40 = var21;
                     var10004 = var12;
                  } else {
                     var32 = var21;
                     _vf_len_2 = var10003;
                     if (var10003 <= var12) {
                        break label56;
                     }

                     var40 = var21;
                     var10004 = var12;
                  }

                  while (true) {
                     var40[var10004] = (char)(var40[var10004] ^ switch (var12 % 7) {
                        case 0 -> 72;
                        case 1 -> 79;
                        case 2 -> 6;
                        case 3 -> 45;
                        case 4 -> 51;
                        case 5 -> 7;
                        default -> 65;
                     });
                     var12++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var40 = var32;
                     } else {
                        if (_vf_len_2 <= var12) {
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
                     var6[var10++] = var47;
                     if ((var18 += var8) >= var11) {
                        long[] var4 = new long[2];
                        int var1 = 0;
                        String var2 = "xfóºÛ¡8\u009aåÆ:\u0088MòåE";
                        int var3 = "xfóºÛ¡8\u009aåÆ:\u0088MòåE".length();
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

                        a = var4;
                        b = new Integer[2];







                        break _vf_static;
                     }

                     var8 = var9.charAt(var18);
                     break;
                  default:
                     var6[var10++] = var47;
                     if ((var18 += var8) < var11) {
                        var8 = var9.charAt(var18);
                        continue label61;
                     }

                     var9 = "\u0001\u000bJh\u0004\u000b\u0007I}";
                     var11 = "\u0001\u000bJh\u0004\u000b\u0007I}".length();
                     var8 = 4;
                     var18 = -1;
               }

               var10000 = var9.substring(++var18, var18 + var8);
               var10001 = 0;
            }
         }
      
         }
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 3788;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
