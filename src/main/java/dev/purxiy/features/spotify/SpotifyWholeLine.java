package dev.purxiy.features.spotify;

import dev.purxiy.loader.fabric.bridge.MixinListener_YF;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_364;
import net.minecraft.class_403;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8030;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class SpotifyWholeLine {
   public static final int aw = 0;
   public static final int S = 1;
   public static final int aR;
   private static final float n = 0.066F;
   private static final float ax = 0.072F;
   private static final float x = 0.7F;
   private static final float[] A;
   private static final float[] Z;
   private static final float[] w;
   private static final int t;
   private static final float a0 = 1.9F;
   private static final float i = 0.5F;
   private static final float[] a;
   private static final float z = 0.3F;
   private static final float p = 0.97F;
   private static final float T = 0.14F;
   private static final float aP = 0.86F;
   private static final float H = 14.0F;
   private static final float G = 12.0F;
   private static final float ap = 260.0F;
   private static final float M = 72.0F;
   private static final float I = 0.9F;
   private static final float aT = 5.0F;
   private static final float r = 56.0F;
   private static final float D = 1.1F;
   private static final float B = 0.75F;
   private static final float aG = 0.9F;
   private static final float E = 0.03F;
   private static final float ac = 0.12F;
   private static final float f = 0.3F;
   private static final float Y = 0.8F;
   private static final float at = 0.55F;
   private static final float k = 0.35F;
   private static final float J = 0.12F;
   private static final float al = 0.2F;
   private static final long g;
   private static final float j = 64.0F;
   private static final SpotifyInstrumental<SpotifyWholeLine.Inner_x> O;
   private static final SpotifyHelper_GY<SpotifyWholeLine.Inner_x> au;
   private static final SpotifyISO88591.Inner_o a3;
   private static final SpotifyWholeLine.Inner_g a2;
   private static final SpotifyWholeLine.Inner_z o;
   private static SpotifyWholeLine.Inner_f U;
   private static boolean s;
   private static long m;
   private static long ao;
   private static float C;
   private static float b;
   private static int P;
   private static int aD;
   private static final int[] v;
   @Nullable
   private static SpotifyInstrumental.Inner_n ar;
   private static int c;
   private static int aH;
   private static float F;
   @Nullable
   private static MixinListener_YF.z K;
   private static float d;
   private static float aq;
   private static float V;
   private static float L;
   private static final float[] ay;
   private static float[] N;
   private static int ae;
   private static float[] h;
   private static int aQ;
   private static final Matrix4f y;
   private static final Matrix4f aB;
   private static final Matrix4f aa;
   private static final Vector3f aK;
   private static final Vector3f aZ;
   private static final Vector3f Q;
   private static final Vector3f a9;
   private static final Vector3f X;
   private static final Vector4f q;
   private static float R;
   private static float l;
   private static final float[] a5;
   private static final int[] W;
   private static boolean e;
   private static String u;
   private static double aS;
   private static int av;
   private static int aI;
   private static final float[][] aE;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   private SpotifyWholeLine() {
   }

   public static void draw(class_437 var0, MixinListener_YF.z var1) {
      long var2 = 83944764776753L;
      long var4 = var2 ^ 32945476675118L;

      try {
         long var6 = System.nanoTime();
         long var8 = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
         if (var8 - ao > 3L) {
            K();
            m = 0L;
         }

         ao = var8;
         float var10 = m == 0L ? 0.0F : Math.min(0.1F, (float)(var6 - m) / 1.0E9F);
         m = var6;

         try {
            N(var4, var0, var1, var10);
            aS = aS + ((double)(System.nanoTime() - var6) / 1000000.0 - aS) * 0.05;
         } catch (RuntimeException var16) {
            String var12 = var16.toString();
            if (!var12.equals(u)) {
               u = var12;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Spotify Player: the lyrics behind the menus failed", var16);
            }

            K();
         }
      } finally {
         K = null;
      }
   }
   private static void N(long var0, class_437 var2, MixinListener_YF.z var3, float var4) {
      boolean var48 = false;
      Object var41 = null;
      Iterator var42 = null;
      Object var44 = null;
      SpotifyInstrumental.Inner_m var45 = null;
      long var5;
      long var7;
      int var9;
      long var10;
      long var12;
      long var14;
      boolean var19;
      SpotifyModule var20;
      boolean var35;
      label225: {
         label228: {
            var5 = var0 ^ 66596542097194L;
            var7 = var0 ^ 37786120792514L;
            var9 = (int)((var0 ^ 4058619288268L) >>> 32);
            var10 = (var0 ^ 4058619288268L) << 32 >>> 32;
            var12 = var0 ^ 130823283691437L;
            var14 = var0 ^ 133424810449759L;
            var20 = dev.purxiy.features.spotify.SpotifySample.y;
            var19 = false;
            SpotifyModule var10000 = var20;
            if (!var19) {
               if (!var20.enabled()) {
                  break label228;
               }

               var10000 = var20;
            }

            var35 = var10000.inMenus();
            if (var19) {
               break label225;
            }

            if (var35) {
               var35 = true;
               break label225;
            }
         }

         var35 = false;
      }

      boolean var21;
      var21 = var35;
      var35 = var21;
      label214:
      if (!var19) {
         if (!var21) {
            var35 = O.X.isEmpty();
            if (var19) {
               break label214;
            }

            if (var35) {
               var35 = au.h.isEmpty();
               if (var19) {
                  break label214;
               }

               if (var35) {
                  U = SpotifyWholeLine.Inner_f.g;
                  return;
               }
            }
         }

         var35 = var21;
      }

      if (!var19) {
         if (var35) {
            var20.frame(var4);
         }

         K = var3;
         C = var4;
         D(var3);
         var35 = var21;
      }

      SpotifyWholeLine.Inner_f var22;
      SpotifyHelper_A var23;
      label201: {
         var22 = var35 ? H(var2, var3, var5) : SpotifyWholeLine.Inner_f.g;
         var23 = dev.purxiy.features.spotify.SpotifySample.get().pick(false);
         if (var22 != SpotifyWholeLine.Inner_f.g) {
            var35 = var20.visible(var23);
            if (var19) {
               break label201;
            }

            if (var35) {
               var35 = true;
               break label201;
            }
         }

         var35 = false;
      }

      boolean var24;
      label194: {
         var24 = var35;
         if (!var19) {
            if (var22 == U) {
               break label194;
            }

            U = var22;
         }

         var24 = false;
      }

      int var10001 = 1586340210 - 5485;
      boolean var25 = var20.F.is("Whole line");
      var35 = var25;
      if (!var19) {
         var35 = !var25;
      }

      double var26;
      label187: {
         label229: {
            s = var35;
            O.update(var23, var24, dev.purxiy.core.asset.AssetMode.MENU.dt(var4), var20.p.intValue(), var25, Z(var20, var9, var25, var10), a2);
            var26 = var23.lyricsTime();
            var48 = var24;
            if (!var19) {
               if (!var24) {
                  break label229;
               }

               var48 = s;
            }

            if (var19) {
               break label187;
            }

            if (var48) {
               var48 = true;
               break label187;
            }
         }

         var48 = false;
      }

      au.update(O, var26, var48, o);
      a3.B = var25;
      SpotifyISO88591.Inner_o var39 = a3;
      var10001 = ((var20.e.enabled()) ? 1 : 0);
      if (!var19) {
         var39.J = ((var10001) != 0);
         var39 = a3;
         var10001 = var20.G.is("Album") ? var23.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE;
      }

      var39.g = var10001;
      a3.o = var20.pausedAlpha(var23);
      a3.r = var23.level();
      a3.p = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
      a3.Y = false;
      float var28 = O.clock();
      Iterator var29 = O.X.iterator();

      while (true) {
         if (var29.hasNext()) {
            SpotifyInstrumental.Inner_m var30 = (SpotifyInstrumental.Inner_m)var29.next();
            if (var19) {
               break;
            }

            label170: {
               label231: {
                  Object var40 = var30;
                  if (!var19) {
                     if (var30.Z == null) {
                        break label170;
                     }

                     var41 = var30;
                     if (var19) {
                        break label231;
                     }

                     var40 = var30.Z;
                  }

                  if (((SpotifyWholeLine.Inner_x)var40).x) {
                     break label170;
                  }

                  var41 = var30.Z;
               }

               o((SpotifyWholeLine.Inner_x)var41, var30.t.c * 64.0F, var14, a3.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var30, var26, var28, a3));
            }

            if (!var19) {
               continue;
            }
         }

         var29 = au.h.iterator();
         break;
      }

      while (true) {
         if (var29.hasNext()) {
            var42 = var29;
            if (var19) {
               break;
            }

            label150: {
               SpotifyHelper_GY.Inner_h var32 = (SpotifyHelper_GY.Inner_h)var29.next();
               Object var43 = var32;
               if (!var19) {
                  if (var32.Y == null) {
                     break label150;
                  }

                  var43 = var32.Y;
               }

               o((SpotifyWholeLine.Inner_x)var43, var32.width(), var14, a3.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var32, var28));
            }

            if (!var19) {
               continue;
            }
         }

         var42 = O.X.iterator();
         break;
      }

      var29 = var42;

      while (true) {
         if (var29.hasNext()) {
            SpotifyInstrumental.Inner_m var33 = (SpotifyInstrumental.Inner_m)var29.next();
            var44 = var33;
            if (var19) {
               break;
            }

            label126: {
               label236: {
                  if (!var19) {
                     if (var33.Z == null) {
                        break label126;
                     }

                     var45 = var33;
                     if (var19) {
                        break label236;
                     }

                     var44 = var33.Z;
                  }

                  if (((SpotifyWholeLine.Inner_x)var44).x) {
                     break label126;
                  }

                  var45 = var33;
               }

               SpotifyInstrumental.Inner_m var18 = var45;
               f(var12, var18, var26);
            }

            if (!var19) {
               continue;
            }

            var29 = au.h.iterator();
         } else {
            var29 = au.h.iterator();
         }

         if (!var29.hasNext()) {
            return;
         }

         var44 = var29.next();
         break;
      }

      while (true) {
         SpotifyHelper_GY.Inner_h var34 = (SpotifyHelper_GY.Inner_h)var44;
         if (!var19) {
            if (var34.Y != null) {
               q(var34, var7);
            }
         } else {
            q(var34, var7);
         }

         if (var19 || !var29.hasNext()) {
            return;
         }

         var44 = var29.next();
      }
   }

   private static void K() {
      O.clear();
      au.clear();
      U = SpotifyWholeLine.Inner_f.g;
      P = 1;
      aD = 1;
      v[0] = v[1] = -1;
      ar = null;
   }

   private static SpotifyWholeLine.Inner_f H(class_437 var0, MixinListener_YF.z var1, long var2) {
      long var4 = var2 ^ 130762618908990L;
      boolean var6 = false;
      boolean var10000 = var0 instanceof class_442;
      if (var2 > 0L) {
         if (!var10000) {
            class_437 var7 = var0;
            boolean var10001 = false;
            if (var2 >= 1L) {
               if (true) {
                  if (!MixinListener_YM.skins(var0)) {
                     return SpotifyWholeLine.Inner_f.g;
                  }

                  var7 = var0;
               }

               var10001 = false;
            }

            if (var2 >= 0L) {
               if (!var10001) {
                  if (var7 instanceof class_403) {
                     return SpotifyWholeLine.Inner_f.g;
                  }

                  var7 = var0;
               }

               var10001 = false;
            }

            return T(var7, var10001, var4) ? SpotifyWholeLine.Inner_f.b : SpotifyWholeLine.Inner_f.g;
         }

         var10000 = var1.settled();
      }

      return var10000 && T(var0, true, var4) ? SpotifyWholeLine.Inner_f.j : SpotifyWholeLine.Inner_f.g;
   }

   private static float Z(SpotifyModule var0, int var1, boolean var2, long var3) {
      float var17 = 0.0F;
      boolean var7;
      int var10000;
      long var5 = (long)var1 << 32 | var3 << 32 >>> 32;
      String var9 = var0.c.get();
      var7 = false;
      byte var10 = -1;
      var10000 = var9.hashCode();
      label91:
      if (!var7) {
         label94: {
            switch (var10000) {
               case -1968802693:
                  var10000 = ((var9.equals(a(-1509795330 + -17208, 1509795330 + 15972, (int)var5))) ? 1 : 0);
                  if (var7) {
                     break label91;
                  }

                  if (var10000 == 0) {
                     break label94;
                  }

                  var10000 = 0;
                  if (var3 <= 1L) {
                     break;
                  }

                  var10 = 0;
                  if (!var7) {
                     break label94;
                  }
               case 2695923:
                  var10000 = ((var9.equals(a(-1509795330 + -17214, 1509795330 - 3832, (int)var5))) ? 1 : 0);
                  break;
               default:
                  break label94;
            }

            if (var7) {
               break label91;
            }

            if (var10000 != 0) {
               var10 = 1;
            }
         }

         var10000 = var10;
      }
      float var8 = switch (var10000) {
         case 0 -> 9.5F;
         case 1 -> 16.0F;
         default -> 12.5F;
      };
      if (!var2) {
         return var8;
      } else {
         boolean var19;
         label72: {
            label71: {
               label70:
               if (U != SpotifyWholeLine.Inner_f.g) {
                  float var13 = 0.7F * (U == SpotifyWholeLine.Inner_f.j ? V * 0.066F * L() / L : aq * 0.072F * L());
                  float var14 = Math.min(Math.min(ay[1] - ay[0], 260.0F), Math.min(ay[3] - ay[2], 260.0F));
                  float var11 = Math.max(4.0F, (float)Math.floor((double)(var14 * 0.9F / Math.max(1.0F, var13) * 2.0F)) / 2.0F);
                  float var12 = Math.min(var8, var11);
                  float var16 = F;
                  if (!var7) {
                     label97: {
                        float var10001 = 0.0F;
                        if (var1 > 0) {
                           if (F < 0.0F) {
                              break label97;
                           }

                           var16 = var12;
                           var10001 = F;
                        }

                        var17 = var16 - var10001;
                        var19 = var7;
                        if (var3 <= 1L) {
                           break label72;
                        }

                        if (var7) {
                           break label71;
                        }

                        if (!(Math.abs(var17) >= 1.0F)) {
                           break label70;
                        }
                     }

                     var16 = var12;
                  }

                  F = var16;
               }

               var17 = F;
            }

            var19 = var7;
         }

         if (!var19) {
            if (var17 < 0.0F) {
               return var8;
            }

            var17 = F;
         }

         return Math.min(var17, var8);
      }
   }

   private static float L() {
      return dev.purxiy.features.spotify.SpotifySample.y.X.floatValue();
   }

   private static boolean T(class_437 var0, boolean var1, long var2) {
      int var23 = 0;
      int var24 = 0;
      float[] var31 = null;
      int var27 = 0;
      long var4 = var2 ^ 18425156311161L;
      long var6 = (var2 ^ 77623891238727L) >>> 16;
      int var8 = (int)((var2 ^ 77623891238727L) << 48 >>> 48);
      d = (float)Math.max(1, var0.field_22789);
      byte var13 = 0;
      aq = (float)Math.max(1, var0.field_22790);
      V = (float)Math.max(1, class_310.method_1551().method_1522().field_1481);
      float var10000 = V;
      float var10001 = aq;
      if (var13 == 0) {
         L = V / aq;
         var10000 = aq;
         var10001 = var1 ? 0.3F : 0.14F;
      }

      float var14 = var10000 * var10001;
      float var15 = aq * (var1 ? 0.97F : 0.86F);
      float var16 = Float.MAX_VALUE;
      float var17 = -Float.MAX_VALUE;
      ae = 0;
      Iterator var18 = var0.method_25396().iterator();

      label185:
      while (true) {
         byte var21 = ((var18.hasNext()) ? (byte)1 : (byte)0);

         label190: {
            label181: {
               label191: {
                  label192: {
                     label178: {
                        label193: {
                           while (true) {
                              if (var21 != 0) {
                                 label195: {
                                    class_364 var19 = (class_364)var18.next();
                                    var21 = var13;
                                    if (var2 >= 1L) {
                                       if (var13 != 0) {
                                          break label195;
                                       }

                                       var21 = var13;
                                    }

                                    if (var2 > 1L) {
                                       if (var21 != 0) {
                                          break;
                                       }

                                       var21 = ((w(var4, var19)) ? (byte)1 : (byte)0);
                                    }

                                    label196: {
                                       if (var2 >= 0L) {
                                          if (var21 != 0) {
                                             break label196;
                                          }

                                          var21 = var13;
                                       }

                                       if (var2 < 1L) {
                                          continue;
                                       }

                                       if (var21 == 0) {
                                          continue label185;
                                       }
                                    }

                                    u(var6, a5[0], a5[1], a5[2], (char)var8, a5[3]);
                                 }

                                 label166: {
                                    label197: {
                                       float var20 = (a5[0] + a5[2]) / 2.0F;
                                       var10000 = a5[3];
                                       if (var13 == 0) {
                                          float var33;
                                          var23 = (((var33 = var10000 - var14) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1)));
                                          if (var2 < 0L) {
                                             break label166;
                                          }

                                          if (var23 <= 0) {
                                             break label197;
                                          }

                                          var10000 = a5[1];
                                       }

                                       var10001 = var15;
                                       byte var10002 = var13;
                                       if (var2 > 1L) {
                                          if (var13 == 0) {
                                             float var34;
                                             var23 = (((var34 = var10000 - var15) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1)));
                                             if (var2 <= 0L) {
                                                break label166;
                                             }

                                             if (var23 >= 0) {
                                                break label197;
                                             }

                                             var10000 = var20;
                                             var10001 = d * 0.2F;
                                          }

                                          var10002 = var13;
                                       }

                                       label150: {
                                          label200: {
                                             if (var10002 == 0) {
                                                float var35;
                                                var23 = (((var35 = var10000 - var10001) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1)));
                                                if (var2 < 0L) {
                                                   break label166;
                                                }

                                                if (var23 <= 0) {
                                                   break label197;
                                                }

                                                var10000 = var20;
                                                if (var2 <= 1L) {
                                                   break label150;
                                                }

                                                var10001 = d;
                                                if (var13 != 0) {
                                                   break label200;
                                                }

                                                var10001 = d * 0.8F;
                                             }

                                             float var36;
                                             var23 = (((var36 = var10000 - var10001) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1)));
                                             if (var2 <= 1L) {
                                                break label166;
                                             }

                                             if (var23 >= 0) {
                                                break label197;
                                             }

                                             var16 = Math.min(var16, a5[0]);
                                             var10000 = var17;
                                             var10001 = a5[2];
                                          }

                                          var10000 = Math.max(var10000, var10001);
                                       }

                                       var17 = var10000;
                                    }

                                    var23 = ((var13));
                                 }

                                 if ((var23 == 0)) {
                                    continue label185;
                                 }
                              }

                              if (var2 >= 1L) {
                                 var24 = ((var1) ? 1 : 0);
                                 if (var13 != 0) {
                                    break label178;
                                 }

                                 if (var1) {
                                    var10000 = d - 64.0F;
                                    var10001 = aq;
                                    float var32 = 34.0F;
                                    if (var2 >= 1L) {
                                       var10001 = aq - 34.0F;
                                       if (var13 != 0) {
                                          break label193;
                                       }

                                       var32 = d;
                                    }

                                    float var9 = aq;
                                    float var10 = var32;
                                    float var11 = var10001;
                                    float var12 = var10000;
                                    if (var2 >= 1L) {
                                       u(var6, var12, var11, var10, (char)var8, var9);
                                       if (!(var16 > var17)) {
                                          break;
                                       }

                                       var16 = d / 2.0F - 100.0F;
                                    }

                                    var17 = d / 2.0F + 100.0F;
                                 }
                              }
                              break;
                           }

                           var10000 = var16;
                           if (var13 != 0) {
                              break label192;
                           }

                           var10001 = var17;
                        }

                        float var37;
                        var24 = (((((var37 = var10000 - var10001) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                     }

                     if (var24 > 0) {
                        return false;
                     }

                     ay[0] = Math.max(12.0F, var16 - 14.0F - 260.0F);
                     ay[1] = var16 - 14.0F;
                     ay[2] = var17 + 14.0F;
                     ay[3] = Math.min(d - 12.0F, var17 + 14.0F + 260.0F);
                     var10000 = ay[1];
                     if (var2 < 0L) {
                        break label181;
                     }

                     var31 = ay;
                     if (var13 != 0) {
                        break label191;
                     }

                     var10000 -= ay[0];
                  }

                  if (!(var10000 >= 72.0F)) {
                     break label190;
                  }

                  var10000 = ay[3];
                  var31 = ay;
               }

               var10000 -= var31[2];
            }

            float var38;
            var27 = (((var38 = var10000 - 72.0F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1)));
            if (var13 != 0) {
               break;
            }

            if (var27 >= 0) {
               var27 = ((1));
               break;
            }
         }

         var27 = ((0));
         break;
      }

      return ((var27) != 0);
   }

   private static boolean w(long var0, class_364 var2) {
      boolean var3 = false;
      class_364 var10000 = var2;
      boolean var10001 = false;
      if (var0 > 0L) {
         if (true) {
            if (var2 instanceof class_350 var4) {
               boolean var7 = false;
               if (var0 > 1L) {
                  if (true) {
                     if (var0 < 0L) {
                        return var4.field_22764;
                     }

                     if (!var4.field_22764) {
                        return false;
                     }

                     a5[0] = (float)(var4.method_25342() - 2);
                     a5[1] = (float)var4.method_46427();
                     float[] var9 = a5;
                     int var10002 = var4.method_31383();
                     short var10003 = 24471;
                     long var10004 = 3574274121060402164L ^ var0;
                     var9[2] = (float)(var10002 + 16);
                     a5[3] = (float)(var4.method_46427() + var4.method_25364());
                  }

                  var7 = false;
               }

               if (!var7) {
                  return a5[2] > a5[0] && a5[3] > a5[1];
               }
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 instanceof class_339) {
            class_339 var5 = (class_339)var2;
            boolean var10 = false;
            if (var0 > 0L) {
               if (true) {
                  if (var0 <= 0L) {
                     return var5.field_22764;
                  }

                  if (!var5.field_22764) {
                     return false;
                  }

                  a5[0] = (float)var5.method_46426();
                  a5[1] = (float)var5.method_46427();
                  a5[2] = (float)(var5.method_46426() + var5.method_25368());
                  a5[3] = (float)(var5.method_46427() + var5.method_25364());
               }

               var10 = false;
            }

            if (!var10) {
               return a5[2] > a5[0] && a5[3] > a5[1];
            }
         }

         var10000 = var2;
      }

      class_8030 var6 = var10000.method_48202();
      a5[0] = (float)var6.method_49620();
      a5[1] = (float)var6.method_49618();
      a5[2] = (float)var6.method_49621();
      a5[3] = (float)var6.method_49619();
      return a5[2] > a5[0] && a5[3] > a5[1];
   }

   private static void u(long var0, float var2, float var3, float var4, char var5, float var6) {
      long var7 = var0 << 16 | (long)var5 << 48 >>> 48;
      boolean var9 = false;
      int var10000 = ae * 4;
      int var10001 = N.length;
      if (var5 >= 0) {
         if (var10000 >= var10001) {
            N = Arrays.copyOf(N, N.length * 2);
         }

         var10000 = ae++;
         var10001 = 4;
      }

      int var10 = var10000 * var10001;
      N[var10] = var2;
      N[var10 + 1] = var3;
      N[var10 + 2] = var4;
      N[var10 + 3] = var6;
   }
   private static boolean o(long var0, float[] var2, float var3) {
      boolean var13 = false;
      long var4 = var0 ^ 8427644973846L;
      byte var10 = 0;
      boolean var9 = false;

      float[] var10000;
      float[] var10001;
      byte var10002;
      while (true) {
         if (var10 < ae * 4) {
            var10000 = var2;
            var10001 = N;
            var10002 = var10;
            if (var9) {
               break;
            }

            float[] var8 = N;
            boolean var12 = V(var2, var4, var8, var10, var3);
            if (var9) {
               return var12;
            }

            if (var12) {
               return false;
            }

            var10 += 4;
            if (!var9) {
               continue;
            }

            if (var0 > 0L) {
               var10 = 0;
            }
         } else if (var0 > 0L) {
            var10 = 0;
         }

         if (var10 >= aQ * 4) {
            return true;
         }

         var10000 = var2;
         var10001 = h;
         var10002 = var10;
         break;
      }

      while (true) {
         byte var7 = var10002;
         float[] var11 = var10001;
         var13 = V(var10000, var4, var11, var7, var3);
         boolean var14 = var9;
         if (var0 >= 0L) {
            if (var9) {
               break;
            }

            var14 = var9;
         }

         if (var14) {
            // hoisted var13
         }

         if (var13) {
            return false;
         }

         var10 += 4;
         if (var9) {
            var13 = true;
            break;
         }

         if (var10 >= aQ * 4) {
            var13 = true;
            break;
         }

         var10000 = var2;
         var10001 = h;
         var10002 = var10;
      }

      // hoisted var13
      return var13;
   }

   private static boolean V(float[] var0, long var1, float[] var3, int var4, float var5) {
      float[] var7;
      byte var10;
      label43: {
         label48: {
            boolean var6 = false;
            float var10000 = var0[var4];
            float var10001 = var5;
            if (var1 >= 0L) {
               if (!(var10000 - var5 < var3[var4 + 2])) {
                  return false;
               }

               var7 = var0;
               var10 = 0;
               if (var1 < 1L) {
                  break label43;
               }

               if (false) {
                  break label48;
               }

               var10000 = var0[var4 + 2];
               var10001 = var3[var4];
            }

            if (!(var10000 > var10001)) {
               return false;
            }

            var7 = var0;
         }

         var10 = 1;
      }

      float var8 = var7[var10];
      float var11 = var5;
      if (var1 >= 1L) {
         var8 -= var5;
         float[] var12 = var3;
         int var10002 = var4 + 3;
         if (var1 >= 1L) {
            if (!(var8 < var3[var10002])) {
               return false;
            }

            var8 = var0[3] + var5;
            var12 = var3;
            var10002 = var4;
         }

         var11 = var12[var10002 + 1];
      }

      return var8 > var11;
   }

   private static boolean V(long var0, float[] var2) {
      boolean var3 = false;
      float[] var10000 = var2;
      byte var10001 = 1;
      boolean var10002 = false;
      if (var0 >= 0L) {
         if (true) {
            if (!(var2[1] >= 0.0F)) {
               return false;
            }

            var10000 = var2;
            var10001 = 3;
         }

         var10002 = false;
      }

      if (!var10002) {
         if (!(var10000[var10001] <= aq)) {
            return false;
         }

         var10000 = var2;
         if (var0 < 0L) {
            return var2[0] >= ay[2] - 1.0F && var2[2] <= ay[3] + 1.0F;
         }

         if (false) {
            return var2[0] >= ay[2] - 1.0F && var2[2] <= ay[3] + 1.0F;
         }

         var10001 = 0;
      }

      float var4 = var10000[var10001];
      if (var0 > 1L) {
         if (!(var4 >= ay[0] - 1.0F)) {
            return var2[0] >= ay[2] - 1.0F && var2[2] <= ay[3] + 1.0F;
         }

         var4 = var2[2];
      }

      return var4 <= ay[1] + 1.0F ? true : var2[0] >= ay[2] - 1.0F && var2[2] <= ay[3] + 1.0F;
   }

   private static void M(long param0) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 0
      // 001: dup2
      // 002: ldc2_w 90573573334157
      // 005: lxor
      // 006: lstore 2
      // 007: dup2
      // 008: ldc2_w 28232543022338
      // 00b: lxor
      // 00c: dup2
      // 00d: bipush 32
      // 00f: lushr
      // 010: l2i
      // 011: istore 4
      // 013: dup2
      // 014: bipush 32
      // 016: lshl
      // 017: bipush 48
      // 019: lushr
      // 01a: l2i
      // 01b: istore 5
      // 01d: dup2
      // 01e: bipush 48
      // 020: lshl
      // 021: bipush 48
      // 023: lushr
      // 024: l2i
      // 025: istore 6
      // 027: pop2
      // 028: pop2
      // 029: bipush 0
      // 02a: bipush 0
      // 02b: putstatic dev/purxiy/features/spotify/t.aQ I
      // 02e: istore 7
      // 030: getstatic dev/purxiy/features/spotify/t.O Ldev/purxiy/features/spotify/v;
      // 033: getfield dev/purxiy/features/spotify/v.X Ljava/util/List;
      // 036: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 03b: astore 8
      // 03d: aload 8
      // 03f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 044: ifeq 13e
      // 047: aload 8
      // 049: lload 0
      // 04a: lconst_0
      // 04b: lcmp
      // 04c: ifle 153
      // 04f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 054: checkcast dev/purxiy/features/spotify/v$m
      // 057: astore 9
      // 059: iload 7
      // 05b: ifne 151
      // 05e: aload 9
      // 060: lload 0
      // 061: lconst_0
      // 062: lcmp
      // 063: ifle 06e
      // 066: iload 7
      // 068: ifne 081
      // 06b: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 06e: ifnull 139
      // 071: aload 9
      // 073: iload 7
      // 075: lload 0
      // 076: lconst_1
      // 077: lcmp
      // 078: ifle 094
      // 07b: ifne 092
      // 07e: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 081: checkcast dev/purxiy/features/spotify/t$x
      // 084: getfield dev/purxiy/features/spotify/t$x.x Z
      // 087: lload 0
      // 088: lconst_0
      // 089: lcmp
      // 08a: iflt 13b
      // 08d: ifne 139
      // 090: aload 9
      // 092: iload 7
      // 094: ifne 0a8
      // 097: invokevirtual dev/purxiy/features/spotify/v$m.leaving ()Z
      // 09a: lload 0
      // 09b: lconst_0
      // 09c: lcmp
      // 09d: ifle 13b
      // 0a0: ifne 139
      // 0a3: aload 9
      // 0a5: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 0a8: checkcast dev/purxiy/features/spotify/t$x
      // 0ab: getfield dev/purxiy/features/spotify/t$x.t Z
      // 0ae: getstatic dev/purxiy/features/spotify/t.U Ldev/purxiy/features/spotify/t$f;
      // 0b1: getstatic dev/purxiy/features/spotify/t$f.j Ldev/purxiy/features/spotify/t$f;
      // 0b4: if_acmpne 0bb
      // 0b7: bipush 1
      // 0b8: goto 0bc
      // 0bb: bipush 0
      // 0bc: if_icmpne 139
      // 0bf: aload 9
      // 0c1: lload 0
      // 0c2: lconst_1
      // 0c3: lcmp
      // 0c4: ifle 0cf
      // 0c7: iload 7
      // 0c9: ifne 10e
      // 0cc: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 0cf: checkcast dev/purxiy/features/spotify/t$x
      // 0d2: lload 0
      // 0d3: lconst_1
      // 0d4: lcmp
      // 0d5: iflt 0e6
      // 0d8: getfield dev/purxiy/features/spotify/t$x.t Z
      // 0db: ifeq 109
      // 0de: aload 9
      // 0e0: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 0e3: checkcast dev/purxiy/features/spotify/t$x
      // 0e6: aload 9
      // 0e8: getfield dev/purxiy/features/spotify/v$m.t Ldev/purxiy/features/spotify/v$n;
      // 0eb: getfield dev/purxiy/features/spotify/v$n.c F
      // 0ee: ldc 0.12
      // 0f0: aload 9
      // 0f2: getfield dev/purxiy/features/spotify/v$m.t Ldev/purxiy/features/spotify/v$n;
      // 0f5: getfield dev/purxiy/features/spotify/v$n.C F
      // 0f8: fadd
      // 0f9: lload 2
      // 0fa: invokestatic dev/purxiy/features/spotify/t.Q (Ldev/purxiy/features/spotify/t$x;FFJ)Z
      // 0fd: lload 0
      // 0fe: lconst_1
      // 0ff: lcmp
      // 100: ifle 13b
      // 103: ifeq 139
      // 106: goto 130
      // 109: aload 9
      // 10b: getfield dev/purxiy/features/spotify/v$m.Z Ljava/lang/Object;
      // 10e: checkcast dev/purxiy/features/spotify/t$x
      // 111: aload 9
      // 113: getfield dev/purxiy/features/spotify/v$m.t Ldev/purxiy/features/spotify/v$n;
      // 116: getfield dev/purxiy/features/spotify/v$n.c F
      // 119: ldc 0.12
      // 11b: aload 9
      // 11d: getfield dev/purxiy/features/spotify/v$m.t Ldev/purxiy/features/spotify/v$n;
      // 120: getfield dev/purxiy/features/spotify/v$n.C F
      // 123: fadd
      // 124: invokestatic dev/purxiy/features/spotify/t.M (Ldev/purxiy/features/spotify/t$x;FF)Z
      // 127: lload 0
      // 128: lconst_0
      // 129: lcmp
      // 12a: iflt 13b
      // 12d: ifeq 139
      // 130: iload 4
      // 132: iload 5
      // 134: iload 6
      // 136: invokestatic dev/purxiy/features/spotify/t.g (III)V
      // 139: iload 7
      // 13b: ifeq 03d
      // 13e: getstatic dev/purxiy/features/spotify/t.au Ldev/purxiy/features/spotify/gy;
      // 141: lload 0
      // 142: lconst_0
      // 143: lcmp
      // 144: ifle 054
      // 147: getfield dev/purxiy/features/spotify/gy.h Ljava/util/List;
      // 14a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14f: astore 8
      // 151: aload 8
      // 153: lload 0
      // 154: lconst_1
      // 155: lcmp
      // 156: ifle 168
      // 159: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 15e: ifeq 1f9
      // 161: aload 8
      // 163: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 168: checkcast dev/purxiy/features/spotify/gy$h
      // 16b: astore 9
      // 16d: aload 9
      // 16f: getfield dev/purxiy/features/spotify/gy$h.Y Ljava/lang/Object;
      // 172: checkcast dev/purxiy/features/spotify/t$x
      // 175: astore 10
      // 177: aload 10
      // 179: ifnull 1f4
      // 17c: aload 9
      // 17e: invokevirtual dev/purxiy/features/spotify/gy$h.leaving ()Z
      // 181: iload 7
      // 183: ifne 18e
      // 186: ifne 1f4
      // 189: aload 10
      // 18b: getfield dev/purxiy/features/spotify/t$x.t Z
      // 18e: getstatic dev/purxiy/features/spotify/t.U Ldev/purxiy/features/spotify/t$f;
      // 191: getstatic dev/purxiy/features/spotify/t$f.j Ldev/purxiy/features/spotify/t$f;
      // 194: if_acmpne 19b
      // 197: bipush 1
      // 198: goto 19c
      // 19b: bipush 0
      // 19c: if_icmpne 1f4
      // 19f: aload 9
      // 1a1: invokevirtual dev/purxiy/features/spotify/gy$h.width ()F
      // 1a4: ldc 64.0
      // 1a6: fdiv
      // 1a7: fstore 11
      // 1a9: aload 9
      // 1ab: invokestatic dev/purxiy/features/spotify/b.standHeight (Ldev/purxiy/features/spotify/gy$h;)F
      // 1ae: fstore 12
      // 1b0: aload 10
      // 1b2: iload 7
      // 1b4: ifne 1db
      // 1b7: getfield dev/purxiy/features/spotify/t$x.t Z
      // 1ba: lload 0
      // 1bb: lconst_1
      // 1bc: lcmp
      // 1bd: ifle 1cd
      // 1c0: ifeq 1d9
      // 1c3: aload 10
      // 1c5: fload 11
      // 1c7: fload 12
      // 1c9: lload 2
      // 1ca: invokestatic dev/purxiy/features/spotify/t.Q (Ldev/purxiy/features/spotify/t$x;FFJ)Z
      // 1cd: lload 0
      // 1ce: lconst_0
      // 1cf: lcmp
      // 1d0: ifle 1f6
      // 1d3: ifeq 1f4
      // 1d6: goto 1eb
      // 1d9: aload 10
      // 1db: fload 11
      // 1dd: fload 12
      // 1df: invokestatic dev/purxiy/features/spotify/t.M (Ldev/purxiy/features/spotify/t$x;FF)Z
      // 1e2: lload 0
      // 1e3: lconst_0
      // 1e4: lcmp
      // 1e5: ifle 1f6
      // 1e8: ifeq 1f4
      // 1eb: iload 4
      // 1ed: iload 5
      // 1ef: iload 6
      // 1f1: invokestatic dev/purxiy/features/spotify/t.g (III)V
      // 1f4: iload 7
      // 1f6: ifeq 151
      // 1f9: return
   }

   private static void g(int var0, int var1, int var2) {
      if (aQ * 4 >= h.length) {
         h = Arrays.copyOf(h, h.length * 2);
      }

      System.arraycopy(a5, 0, h, aQ++ * 4, 4);
   }

   private static boolean K(List var0, short var1, int var2, char var3, int var4, int var5) {
      Iterator var9 = var0.iterator();
      byte var8 = 0;

      while (var9.hasNext()) {
         SpotifyHelper_GY.Inner_h var10 = (SpotifyHelper_GY.Inner_h)var9.next();
         SpotifyWholeLine.Inner_x var11 = (SpotifyWholeLine.Inner_x)var10.Y;
         label48:
         if (var11 != null) {
            SpotifyWholeLine.Inner_x var12;
            label70: {
               int var10000 = var10.M;
               int var10001 = var8;
               if (var3 > 0) {
                  if (var8 == 0) {
                     if (var10.M != var4) {
                        break label48;
                     }

                     var12 = var11;
                     if (var8 != 0) {
                        break label70;
                     }

                     var10000 = var11.i;
                  }

                  var10001 = var5;
               }

               if (var10000 != var10001) {
                  break label48;
               }

               var12 = var11;
            }

            if (var12.t == (U == SpotifyWholeLine.Inner_f.j)) {
               byte var13 = ((var10.leaving()) ? (byte)1 : (byte)0);
               if (var8 != 0) {
                  return var13 != 0;
               }

               if (var13 == 0) {
                  return true;
               }

               float var14;
               int var15 = (var14 = O.clock() - var10.e - 0.4F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
               if (var8 != 0) {
                  return var15 != 0;
               }

               if (var15 < 0) {
                  return true;
               }
            }
         }

         if (var8 != 0) {
            break;
         }
      }

      return false;
   }

   private static float f(int var0) {
      float var1 = aq * 0.072F * L();
      return aq * 0.5F + 0.45F * var1 + ((float)var0 - 1.0F) * 1.9F * var1;
   }

   @Nullable
   private static SpotifyWholeLine.Inner_x m(@Nullable SpotifyWholeLine.Inner_x var0, float var1, int var2, int var3, long var4) {
      int var10000;
      label33: {
         label32: {
            boolean var6 = false;
            if (var4 >= 0L) {
               aQ = 0;
               if (var4 <= 1L) {
                  break label32;
               }
            }

            if (var0 != null) {
               var10000 = av + 1;
               if (var4 < 0L) {
                  break label33;
               }

               av = var10000;
            } else {
               aI++;
            }
         }

         var10000 = ((e) ? 1 : 0);
      }

      if (var10000 != 0) {
         Logger var7 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
         String var10001;
         if (var0 == null) {
            var10001 = String.format(Locale.ROOT, a(919849260 - 19055, 919849260 - 21181, (int)var4), U, var2, var3, var1);
         } else if (var0.t) {
            Locale var8 = Locale.ROOT;
            String var10002 = a(919849260 - 19053, -919849260 - -21411, (int)var4);
            Object[] var10003 = new Object[a(7471, 1909180353324678554L ^ var4)];
            var10003[0] = var2;
            var10003[1] = var0.i;
            var10003[2] = var1;
            var10003[3] = Math.sqrt((double)(N(var0.Y - aK.x) + N(var0.p - aK.y) + N(var0.l - aK.z)));
            var10003[4] = var0.E;
            var10003[5] = var0.b;
            var10001 = String.format(var8, var10002, var10003);
         } else {
            Locale var9 = Locale.ROOT;
            String var10 = a(919849260 - 19054, -919849260 - -((char)-20595), (int)var4);
            Object[] var11 = new Object[a(25694, 1920015982311441640L ^ var4)];
            var11[0] = var2;
            var11[1] = var0.i;
            var11[2] = var1;
            var11[3] = var0.z;
            var11[4] = var0.P;
            var11[5] = var0.y;
            var10001 = String.format(var9, var10, var11);
         }

         var7.info(var10001);
      }

      return var0;
   }

   private static void h(int var0, long var1, float[] var3) {
      var3[0] = var0 < 0 ? ay[0] : ay[2];
      var3[1] = var0 < 0 ? ay[1] : ay[3];
   }

   @Nullable
   private static SpotifyWholeLine.Inner_x p(int var0, float var1, float var2, short var3, int var4, int var5, float var6, float var7, short var8) {
      long var11;
      SpotifyWholeLine.Inner_x var18;
      float var19;
      float var10001;
      label47: {
         long var9 = (long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var8 << 48 >>> 48;
         var11 = var9 ^ 130179440964073L;
         long var13 = var9 ^ 125631320086425L;
         float[] var16 = new float[2];
         h(var4, var13, var16);
         float var17 = var16[1] - var16[0];
         var18 = new SpotifyWholeLine.Inner_x();
         var18.O = var4;
         var18.i = var5;
         var18.z = (var16[0] + var16[1]) / 2.0F;
         var18.P = var6;
         var18.y = Math.min(aq * 0.072F * L() * var7, var17 * 0.9F / Math.max(0.5F, var1));
         var18.D = 0.55F + 0.27F * K.dark();
         byte var15 = 0;
         int var10000 = ((M(var18, var1, var2)) ? 1 : 0);
         if (var15 == 0) {
            if (var10000 == 0) {
               return null;
            }

            var19 = a5[1];
            var10001 = aq;
            if (var0 >= 0) {
               if (var15 != 0) {
                  break label47;
               }

               var10001 = aq * 0.14F;
            }

            float var23;
            var10000 = (var23 = var19 - var10001) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
         }

         if (var10000 < 0) {
            return null;
         }

         byte var22 = var15;
         if (var3 > 0) {
            if (var15 != 0) {
               return o(var11, a5, 3.0F) ? var18 : null;
            }

            var22 = 3;
         }

         var19 = a5[var22];
         var10001 = aq * 0.86F;
      }

      if (!(var19 <= var10001)) {
         return null;
      } else {
         return o(var11, a5, 3.0F) ? var18 : null;
      }
   }

   private static boolean M(SpotifyWholeLine.Inner_x var0, float var1, float var2) {
      float var3 = var1 * var0.y / 2.0F;
      a5[0] = var0.z - var3;
      a5[1] = var0.P - var2 * var0.y;
      a5[2] = var0.z + var3;
      a5[3] = var0.P;
      return true;
   }

   @Nullable
   private static SpotifyWholeLine.Inner_x W(float var0, float var1, int var2, int var3, long var4, float var6) {
      float[] var38 = null;
      byte var39 = 0;
      byte var43 = 0;
      int var44 = 0;
      long var7 = var4 ^ 102414269823664L;
      long var9 = var4 ^ 62759340954476L;
      long var11 = var4 ^ 96322526685410L;
      long var13 = var4 ^ 97866186824896L;
      MixinListener_YF.z var16 = K;
      byte var15 = 0;
      if (var16 == null) {
         return null;
      } else {
         float[] var17 = new float[2];
         h(var2, var13, var17);
         float var18 = var17[1] - var17[0];
         float var19 = Math.min(V * 0.066F * L() * var6, var18 * L * 0.9F / Math.max(0.5F, var0));
         float var20 = var19 / L;
         float var21 = var0 * var20 / 2.0F;
         float[] var22 = Z;
         int var23 = var22.length;
         int var24 = 0;

         while (var24 < var23) {
            float var10000 = var22[var24];

            label179:
            while (true) {
               float var25 = var10000;
               float[] var26 = w;
               int var27 = var26.length;

               do {
                  int var28 = 0;

                  label174:
                  do {
                     int var37 = var28;

                     float var30;
                     do {
                        if (var37 >= var27) {
                           break label174;
                        }

                        float var29 = var26[var28];
                        var10000 = var17[0];
                        if (var15 != 0) {
                           continue label179;
                        }

                        var30 = Math.clamp(
                           (var10000 + var17[1]) / 2.0F + var29 * var18 * (float)var2, var17[0] + var21, Math.max(var17[0] + var21, var17[1] - var21)
                        );
                        var37 = var15;
                     } while (var4 <= 0L);

                     label170: {
                        label190: {
                           float var31;
                           label191: {
                              var31 = aq * (A[var3] + var25);
                              if (var4 >= 1L) {
                                 a5[0] = var30 - var21;
                                 if (var15 != 0) {
                                    break label170;
                                 }

                                 a5[1] = var31 - var1 * var20;
                                 a5[2] = var30 + var21;
                                 var38 = a5;
                                 if (var4 < 1L) {
                                    break label191;
                                 }

                                 a5[3] = var31;
                                 float var47;
                                 var37 = (var47 = a5[1] - aq * 0.3F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                              }

                              if (var37 < 0) {
                                 break label190;
                              }

                              var38 = a5;
                           }

                           label193: {
                              byte var10001 = var15;
                              if (var4 > 0L) {
                                 if (var15 != 0) {
                                    break label193;
                                 }

                                 var10001 = 3;
                              }

                              if (var38[var10001] > aq * 0.95F) {
                                 break label190;
                              }

                              var38 = a5;
                           }

                           label194: {
                              var39 = ((o(var7, var38, 3.0F)) ? (byte)1 : (byte)0);
                              label148:
                              if (var4 > 0L) {
                                 if (var39 == 0) {
                                    var39 = var15;
                                    if (var4 <= 1L) {
                                       break label148;
                                    }

                                    if (var15 == 0) {
                                       break label190;
                                    }
                                 }

                                 var10000 = var30 / d * 2.0F;
                                 if (var4 <= 1L) {
                                    break label194;
                                 }

                                 o(var10000 - 1.0F, 1.0F - var31 / aq * 2.0F);
                                 var39 = var15;
                              }

                              if (var39 != 0) {
                                 break label170;
                              }

                              var10000 = var16.trace(X.x, X.y, X.z, 56.0F, W);
                           }

                           float var32 = var10000;
                           var10000 = var32;
                           if (var4 >= 1L) {
                              if (var32 < 5.0F) {
                                 break label190;
                              }

                              var10000 = var32;
                           }

                           float var48;
                           int var42 = (var48 = var10000 - 56.0F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
                           byte var46 = var15;
                           if (var4 >= 1L) {
                              if (var15 == 0) {
                                 if (var42 > 0) {
                                    break label190;
                                 }

                                 var42 = W[0];
                              }

                              var46 = 2;
                           }

                           if (var42 != var46 || var15 != 0) {
                              SpotifyWholeLine.Inner_x var33;
                              label120: {
                                 label196: {
                                    var33 = new SpotifyWholeLine.Inner_x();
                                    var43 = var15;
                                    var33.t = true;
                                    var33.O = var2;
                                    var33.i = var3;
                                    var33.Y = aK.x + X.x * var32;
                                    var33.p = aK.y + X.y * var32;
                                    var33.l = aK.z + X.z * var32;
                                    float var34 = X.dot(a9) * var32;
                                    var33.b = var19;
                                    var33.E = var19 * 2.0F * var34 * l / V;
                                    float var35 = var0 * var33.E / 2.0F;
                                    float var36 = Math.max(
                                       var16.ground(var33.Y - aZ.x * var35, var33.l - aZ.z * var35),
                                       var16.ground(var33.Y + aZ.x * var35, var33.l + aZ.z * var35)
                                    );
                                    if (var4 > 0L) {
                                       if (var15 != 0) {
                                          break label196;
                                       }

                                       float var49;
                                       var43 = (byte)((var49 = var36 - var33.p) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1));
                                    }

                                    if (var4 > 0L) {
                                       if (var43 > 0) {
                                          float var50;
                                          var44 = (((var50 = var36 - var33.p - 1.1F) == 0.0F ? 0 : (var50 < 0.0F ? -1 : 1)));
                                          if (var15 != 0) {
                                             break label120;
                                          }

                                          if (var44 < 0) {
                                             var33.p = var36;
                                          }
                                       }

                                       var33.D = var16.dark();
                                       var43 = var15;
                                    }

                                    if (var4 < 1L) {
                                       continue;
                                    }

                                    if (var43 != 0) {
                                       break label170;
                                    }
                                 }

                                 var44 = ((P(var33, var0, var1, true, var11)) ? 1 : 0);
                              }

                              label107:
                              if ((var44) != 0) {
                                 boolean var45 = Q(var33, var0, var1, var9);
                                 if (var15 == 0) {
                                    if (!var45) {
                                       break label107;
                                    }

                                    var45 = o(var7, a5, 2.0F);
                                 }

                                 if (var45 || var15 != 0) {
                                    return var33;
                                 }
                              }
                           }
                        }

                        var28++;
                     }

                     var43 = var15;
                  } while (var43 == 0);

                  var24++;
               } while (var4 < 1L);

               if (var15 == 0) {
                  break;
               }

               return null;
            }
         }

         return null;
      }
   }

   private static void o(float var0, float var1) {
      X.set(a9).fma(var0 * R, aZ).fma(var1 * l, Q).normalize();
   }

   private static boolean P(SpotifyWholeLine.Inner_x var0, float var1, float var2, boolean var3, long var4) {
      byte var23 = 0;
      MixinListener_YF.z var7 = K;
      float var8 = var1 * var0.E / 2.0F;
      float var9 = var2 * var0.E;
      int var10 = 0;
      float[][] var11 = aE;
      byte var6 = 0;
      int var12 = var11.length;
      int var13 = 0;

      int var24;
      int var10001;
      label85: {
         label84: {
            while (true) {
               if (var13 < var12) {
                  float[] var14 = var11[var13];
                  float var15 = var14[0] * var8;
                  float var16 = var14[1] * var9;
                  if (var6 != 0) {
                     break;
                  }

                  label78: {
                     label77: {
                        label93: {
                           float var17 = var0.Y + aZ.x * var15 + Q.x * var16 - aK.x;
                           float var18 = var0.p + aZ.y * var15 + Q.y * var16 - aK.y;
                           float var19 = var0.l + aZ.z * var15 + Q.z * var16 - aK.z;
                           float var20 = (float)Math.sqrt((double)(var17 * var17 + var18 * var18 + var19 * var19));
                           float var10000 = var20;
                           if (var6 == 0) {
                              label73: {
                                 float var25;
                                 var24 = (var25 = var20 - 0.001F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                                 if (var4 >= 1L) {
                                    if (var24 >= 0) {
                                       break label73;
                                    }

                                    var24 = var6;
                                 }

                                 if (var24 == 0) {
                                    break label93;
                                 }
                              }

                              var10000 = var7.trace(var17 / var20, var18 / var20, var19 / var20, var20, W);
                           }

                           float var21 = var10000;
                           var23 = var6;
                           if (var4 < 1L) {
                              break label78;
                           }

                           if (var6 != 0) {
                              break label77;
                           }

                           if (var21 < var20 - 0.35F) {
                              var10++;
                           }
                        }

                        var13++;
                     }

                     var23 = var6;
                  }

                  if (var23 == 0) {
                     continue;
                  }
               }

               var24 = ((var3) ? 1 : 0);
               if (var4 < 0L) {
                  break label84;
               }

               var10001 = var6;
               if (var4 <= 0L) {
                  break label85;
               }

               if (var6 != 0) {
                  break label84;
               }

               if (var3) {
                  var24 = var10;
                  if (var6 == 0) {
                     var24 = var10 == 0 ? 1 : 0;
                  }

                  return var24 != 0;
               }
               break;
            }

            var24 = var10;
         }

         var10001 = var6;
      }

      if (var4 > 0L) {
         if (var10001 != 0) {
            return var24 != 0;
         }

         var10001 = aE.length / 3;
      }

      return (var24 <= var10001 );
   }
   private static boolean Q(SpotifyWholeLine.Inner_x var0, float var1, float var2, long var3) {
      float var6 = var1 * var0.E / 2.0F;
      float var7 = var2 * var0.E;
      float var8 = Float.MAX_VALUE;
      float var9 = Float.MAX_VALUE;
      float var10 = -Float.MAX_VALUE;
      float var11 = -Float.MAX_VALUE;
      int var12 = 0;
      boolean var5 = false;

      int var10000;
      while (true) {
         float var17;
         if (var12 < 4) {
            var10000 = var12;
            if (var3 > 1L) {
               if (var5) {
                  break;
               }

               var10000 = var12 & 1;
            }

            var17 = var10000 == 0 ? -var6 : var6;
         } else {
            a5[0] = var8;
            if (var3 >= 1L) {
               a5[1] = var9;
               a5[2] = var10;
               a5[3] = var11;
               var10000 = 1;
               break;
            }

            var17 = var6;
         }

         while (true) {
            float var13 = var17;
            float var14 = (var12 & 2) == 0 ? 0.0F : var7;
            q.set(var0.Y - aK.x + aZ.x * var13 + Q.x * var14, var0.p - aK.y + aZ.y * var13 + Q.y * var14, var0.l - aK.z + aZ.z * var13 + Q.z * var14, 1.0F);
            y.transform(q);
            Vector4f var18 = q;
            if (!var5) {
               float var20;
               var10000 = (var20 = q.w - 1.0E-4F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               if (var3 <= 0L) {
                  return var10000 != 0;
               }

               if (var10000 <= 0) {
                  return false;
               }

               var18 = q;
            }

            float var15 = (var18.x / q.w + 1.0F) / 2.0F * d;
            float var16 = (1.0F - q.y / q.w) / 2.0F * aq;
            var8 = Math.min(var8, var15);
            var9 = Math.min(var9, var16);
            var10 = Math.max(var10, var15);
            var11 = Math.max(var11, var16);
            var12++;
            if (!var5) {
               break;
            }

            a5[0] = var8;
            if (var3 >= 1L) {
               a5[1] = var9;
               a5[2] = var10;
               a5[3] = var11;
               return true;
            }

            var17 = var6;
         }
      }

      return var10000 != 0;
   }

   private static boolean L(SpotifyWholeLine.Inner_x var0, float var1, float var2, long var3, float var5) {
      boolean var17 = false;
      long var6 = var3 ^ 133810300078025L;
      long var8 = var3 ^ 32445280955925L;
      long var10 = var3 ^ 126499012728219L;
      long var12 = var3 ^ 15805389581602L;
      boolean var14 = false;
      if (U != SpotifyWholeLine.Inner_f.g && var0.t == (U == SpotifyWholeLine.Inner_f.j)) {
         boolean var15;
         if (var0.t) {
            SpotifyWholeLine.Inner_x var10000 = var0;
            byte var10001 = 0;
            if (var3 > 0L) {
               if (true) {
                  label115: {
                     float var18 = var0.V - var5;
                     if (var3 >= 1L) {
                        var0.V = var18;
                        if (!(var0.V <= 0.0F)) {
                           break label115;
                        }

                        var10000 = var0;
                        var18 = 0.12F;
                     }

                     var10000.V = var18;
                     var0.S = !P(var0, var1, var2, false, var10);
                  }

                  var10000 = var0;
               }

               var10001 = 0;
            }

            label92: {
               label91: {
                  if ((var10001 == 0)) {
                     if (var10000.S) {
                        break label91;
                     }

                     var10000 = var0;
                  }

                  label86:
                  if (Q(var10000, var1, var2, var8) && a5[0] >= 0.0F) {
                     float[] var16 = a5;
                     var10001 = 0;
                     if (var3 >= 0L) {
                        if (true) {
                           if (!(a5[2] <= d)) {
                              break label86;
                           }

                           var16 = a5;
                        }

                        var10001 = 0;
                     }

                     label117: {
                        if (var3 >= 1L) {
                           if (var10001 != 0) {
                              break label117;
                           }

                           var10001 = 3;
                        }

                        if (!(var16[var10001] <= aq)) {
                           break label86;
                        }

                        var16 = a5;
                     }

                     if (o(var6, var16, 0.0F)) {
                        var17 = true;
                        break label92;
                     }
                  }
               }

               var17 = false;
            }

            var15 = var17;
         } else {
            var15 = M(var0, var1, var2) && V(var12, a5) && o(var6, a5, 0.0F);
         }

         var0.m = var15 ? Math.max(0.0F, var0.m - var5) : var0.m + var5;
         return var0.m < 0.35F;
      } else {
         return false;
      }
   }

   private static void D(MixinListener_YF.z var0) {
      aK.set(var0.eye());
      aZ.set(var0.right());
      Q.set(var0.up());
      a9.set(var0.forward());
      y.set(var0.viewProj()).translate(aK.x, aK.y, aK.z);
      Matrix4fc var1 = var0.projection();
      R = 1.0F / Math.max(1.0E-4F, Math.abs(var1.m00()));
      l = 1.0F / Math.max(1.0E-4F, Math.abs(var1.m11()));
   }

   private static void f(long var0, SpotifyInstrumental.Inner_m var2, double var3) {
      long var10001 = var0 ^ 6038525025975L;
      int var5 = (int)((var0 ^ 6038525025975L) >>> 32);
      int var6 = (int)((var0 ^ 6038525025975L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      SpotifyWholeLine.Inner_x var9 = (SpotifyWholeLine.Inner_x)var2.Z;
      SpotifyInstrumental.Inner_n var10 = var2.t;
      a3.L = var9.D;
      boolean var8 = false;
      float var11 = 0.12F + var10.C / 2.0F;
      if (!var8) {
         label37: {
            boolean var10000 = var9.t;
            if (var0 >= 1L) {
               if (!var9.t) {
                  break label37;
               }

               a3.k = 1.0F;
               var10000 = var8;
            }

            label30: {
               dev.purxiy.gfx.GfxAlphaDepth var12 = e(var5, var9, (char)var6, var10.c * 64.0F, (char)var7, var10.C * 64.0F, var11 * var9.E);
               if (!var10000) {
                  dev.purxiy.gfx.GfxAlphaDepth var14 = var12;
                  if (var0 >= 1L) {
                     if (var12 == null) {
                        break label30;
                     }

                     var14 = var12;
                  }

                  dev.purxiy.features.spotify.SpotifyISO88591.draw(var14, var2, var3, O.clock(), a3);
               }

               dev.purxiy.gfx.GfxPurxiyHUD.get().flushSheet();
            }

            if (!var8) {
               return;
            }
         }

         a3.k = 0.8F;
      }

      dev.purxiy.gfx.GfxAlphaDepth var13 = dev.purxiy.gfx.GfxPurxiyHUD.get().menuCanvas();
      var13.push();
      var13.translate(var9.z, var9.P - var11 * var9.y);
      var13.scale(var9.y / 64.0F);
      dev.purxiy.features.spotify.SpotifyISO88591.draw(var13, var2, var3, O.clock(), a3);
      var13.pop();
   }

   private static void q(SpotifyHelper_GY.Inner_h var0, long var1) {
      long var10001 = var1 ^ 90003643791576L;
      int var3 = (int)((var1 ^ 90003643791576L) >>> 32);
      int var4 = (int)((var1 ^ 90003643791576L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      SpotifyWholeLine.Inner_x var7 = (SpotifyWholeLine.Inner_x)var0.Y;
      boolean var6 = false;
      SpotifyISO88591.Inner_o var10000 = a3;
      float var11 = var7.D;
      if (!var6) {
         label37: {
            a3.L = var7.D;
            if (var1 > 0L) {
               if (!var7.t) {
                  break label37;
               }

               a3.k = 1.0F;
            }

            label30: {
               dev.purxiy.gfx.GfxAlphaDepth var8 = e(var3, var7, (char)var4, var0.width(), (char)var5, dev.purxiy.features.spotify.SpotifyISO88591.standHeight(var0) * 64.0F, 0.0F);
               if (!var6) {
                  dev.purxiy.gfx.GfxAlphaDepth var10 = var8;
                  if (var1 > 0L) {
                     if (var8 == null) {
                        break label30;
                     }

                     var10 = var8;
                  }

                  dev.purxiy.features.spotify.SpotifyISO88591.stand(var10, var0, O.clock(), a3);
               }

               dev.purxiy.gfx.GfxPurxiyHUD.get().flushSheet();
            }

            if (!var6) {
               return;
            }
         }

         var10000 = a3;
         var11 = 0.8F;
      }

      var10000.k = var11;
      dev.purxiy.gfx.GfxAlphaDepth var9 = dev.purxiy.gfx.GfxPurxiyHUD.get().menuCanvas();
      var9.push();
      var9.translate(var7.z, var7.P);
      var9.scale(var7.y / 64.0F);
      dev.purxiy.features.spotify.SpotifyISO88591.stand(var9, var0, O.clock(), a3);
      var9.pop();
   }

   @Nullable
   private static dev.purxiy.gfx.GfxAlphaDepth e(int var0, SpotifyWholeLine.Inner_x var1, char var2, float var3, char var4, float var5, float var6) {
      MixinListener_YF.z var9 = K;
      if (var9 == null) {
         return null;
      } else {
         float var10 = var1.E / 64.0F;
         aB.set(
            aZ.x * var10,
            aZ.y * var10,
            aZ.z * var10,
            0.0F,
            -Q.x * var10,
            -Q.y * var10,
            -Q.z * var10,
            0.0F,
            -a9.x,
            -a9.y,
            -a9.z,
            0.0F,
            var1.Y - aK.x + Q.x * var6,
            var1.p - aK.y + Q.y * var6,
            var1.l - aK.z + Q.z * var6,
            1.0F
         );
         aa.set(y).mul(aB);
         dev.purxiy.gfx.GfxPurxiyHUD.w var11 = new dev.purxiy.gfx.GfxPurxiyHUD.w(new Matrix4f(aB), var1.p + 0.9F - aK.y);
         return dev.purxiy.gfx.GfxPurxiyHUD.get().beginSheet(aa, var3, var5, var1.b / 64.0F, var9.projection(), 0.75F, null, var11, var9.depth());
      }
   }

   private static void o(SpotifyWholeLine.Inner_x var0, float var1, long var2, float var4) {
      boolean var5 = false;
      if (!(var4 <= 0.002F)) {
         a3.L = var0.D;
         if (var0.t) {
            MixinListener_YF.z var6 = K;
            if (var6 == null) {
               return;
            }

            float var7;
            float var14;
            label36: {
               a3.k = 1.0F;
               var7 = (float)Math.sqrt((double)(a9.x * a9.x + a9.z * a9.z));
               var14 = var7;
               float var10001 = 1.0E-4F;
               if (var2 > 1L) {
                  if (!(var7 > 1.0E-4F)) {
                     var14 = 0.0F;
                     break label36;
                  }

                  var14 = a9.x;
                  var10001 = var7;
               }

               var14 /= var10001;
            }

            float var8;
            label30: {
               var8 = var14;
               var14 = var7;
               float var17 = 1.0E-4F;
               if (var2 > 1L) {
                  if (!(var7 > 1.0E-4F)) {
                     var14 = 1.0F;
                     break label30;
                  }

                  var14 = a9.z;
                  var17 = var7;
               }

               var14 /= var17;
            }

            float var9 = var14;
            float var10 = var0.E / 64.0F;
            aB.set(
               -var9 * var10,
               0.0F,
               var8 * var10,
               0.0F,
               -var8 * var10,
               0.0F,
               -var9 * var10,
               0.0F,
               0.0F,
               1.0F,
               0.0F,
               0.0F,
               var0.Y - aK.x,
               var0.p + 0.03F - aK.y,
               var0.l - aK.z,
               1.0F
            );
            aa.set(y).mul(aB);
            dev.purxiy.gfx.GfxAlphaDepth var11 = dev.purxiy.gfx.GfxPurxiyHUD.get().beginSheet(aa, var1, 64.0F, var0.b / 64.0F, var6.projection(), 0.0F, null, null, var6.depth());
            dev.purxiy.features.spotify.SpotifyISO88591.shadow(var11, var1, var4, a3);
            dev.purxiy.gfx.GfxPurxiyHUD.get().flushSheet();
            if (true) {
               return;
            }
         }

         a3.k = 0.8F;
         dev.purxiy.gfx.GfxAlphaDepth var12 = dev.purxiy.gfx.GfxPurxiyHUD.get().menuCanvas();
         float var13 = var0.y / 64.0F;
         var12.push();
         var12.translate(var0.z, var0.P);
         var12.scale(var13, var13 * 0.3F);
         dev.purxiy.features.spotify.SpotifyISO88591.shadow(var12, var1, var4, a3);
         var12.pop();
      }
   }

   private static float N(float var0) {
      return var0 * var0;
   }

   public static void dev(String[] var0) {
      long var1 = 122532899284970L;
      String var10000;
      if (var0.length > 1) {
         var10000 = "LANES";
      } else {
         int var6 = 1777309200 - 10524;
         var10000 = "log";
      }

      String var3 = var10000;
      switch (var3) {
         case "places":
            e = var0.length < 3 || Boolean.parseBoolean("WORLD");
            break;
         case "log":
            int var13 = 1777309200 - 10514;
            int var16 = -1777309200 - -23571;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Spotify dev: menu lyrics %s, room %.0f..%.0f and %.0f..%.0f of %.0f GUI, %d lines, %d words, %d placed, %d without a place, %.3f ms",
                     U,
                     ay[0],
                     ay[1],
                     ay[2],
                     ay[3],
                     d,
                     O.X.size(),
                     au.h.size(),
                     av,
                     aI,
                     aS
                  )
               );
            break;
         default:
            int var9 = 1777309200 - 10520;
            int var12 = 1777309200 - 6857;
            int var15 = (int)var1;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Dev step spotify=menu: unknown action {}", var3);
      }
   }

   static void closeOwned() {
      K();
      K = null;
   }
   static {
      String[] var15 = new String[13];
      int var13 = 0;
      String var12 = ",Â) \r¤\u0086\u001bLxL\u009esg÷¤\u007f>ó\u0099\u009d¯=ë|.²ó\u0087ç_¯O<Ð\u0017EVáp\u0004yJàù\u0006\u0092ò[M %\u0003â\rÌ\u0005¥e©©\u00952ÐæZGC\u0084\n\u001f2½ìÌEâ^5Ô{æÚ&\u0003\"I\u008aý\u008e\u009f\u0095À\u0004\u0082C#«-\u009föÆ|\u0086l\u0005\u0003Í´\u0099GMh\u0083NY\u0089°9zEÀïOòù6p\u0082Õú¨\u000b¸\u00ad-\u009f\u0084MK\u000e\u009bùÝby@}² \u0092\u008fÛ\u0096EH\u001cñ\u0083dÙUçb\u0083ël\u0086ùAÿìd\u001aªñ¨´j1QÓ7T\u0005,ö\u0098}Bt\u0000t7Ïà4ÏÃ-ñ\u007f6ùÖþ\u0092E\u0083ê\u0018J\u0019¾\u001d-¥\u009dgö8WÛä§VáIÑ#Ý©¬/bÛþq£{Ã\u0097\u001b¤×\u0006\u0007\u0010\u0003¬Ð.\nG\\,\u0013\u0081SÊ\"£s>øm_6ãª\u001eÚ\u0084\f\u009f\u0091\u009b}7tL\u009c\u00944`¾£\u008c\u009cS«Ù0ãØ&½tÁ\b\u0080W,Áùm\u008aUpô¤\u0087|¸\u0007 £\u000e\u0097Õt=Ð){ýYê\u0089\u001dª«9\u0017¨¥B»X\u001fK§ABÀ\u008a ³M\u009cú¦ý\u008a\\Û\u0005·|l^\u001a\"vÿ\u0097×GåÄJC\u0098&+\u0017j'ÖBöñh\u008c5z\u0016~Û\u008b5ÁF\u000bô\u009bpûaæ:\u008e:\u0094È+F\u001dÎY6£\u0084\u008fpô";
      int var14 = ",Â) \r¤\u0086\u001bLxL\u009esg÷¤\u007f>ó\u0099\u009d¯=ë|.²ó\u0087ç_¯O<Ð\u0017EVáp\u0004yJàù\u0006\u0092ò[M %\u0003â\rÌ\u0005¥e©©\u00952ÐæZGC\u0084\n\u001f2½ìÌEâ^5Ô{æÚ&\u0003\"I\u008aý\u008e\u009f\u0095À\u0004\u0082C#«-\u009föÆ|\u0086l\u0005\u0003Í´\u0099GMh\u0083NY\u0089°9zEÀïOòù6p\u0082Õú¨\u000b¸\u00ad-\u009f\u0084MK\u000e\u009bùÝby@}² \u0092\u008fÛ\u0096EH\u001cñ\u0083dÙUçb\u0083ël\u0086ùAÿìd\u001aªñ¨´j1QÓ7T\u0005,ö\u0098}Bt\u0000t7Ïà4ÏÃ-ñ\u007f6ùÖþ\u0092E\u0083ê\u0018J\u0019¾\u001d-¥\u009dgö8WÛä§VáIÑ#Ý©¬/bÛþq£{Ã\u0097\u001b¤×\u0006\u0007\u0010\u0003¬Ð.\nG\\,\u0013\u0081SÊ\"£s>øm_6ãª\u001eÚ\u0084\f\u009f\u0091\u009b}7tL\u009c\u00944`¾£\u008c\u009cS«Ù0ãØ&½tÁ\b\u0080W,Áùm\u008aUpô¤\u0087|¸\u0007 £\u000e\u0097Õt=Ð){ýYê\u0089\u001dª«9\u0017¨¥B»X\u001fK§ABÀ\u008a ³M\u009cú¦ý\u008a\\Û\u0005·|l^\u001a\"vÿ\u0097×GåÄJC\u0098&+\u0017j'ÖBöñh\u008c5z\u0016~Û\u008b5ÁF\u000bô\u009bpûaæ:\u008e:\u0094È+F\u001dÎY6£\u0084\u008fpô"
         .length();
      char var11 = '(';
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
                     case 0 -> 66;
                     case 1 -> 62;
                     case 2 -> 94;
                     case 3 -> 86;
                     case 4 -> 40;
                     case 5 -> 58;
                     default -> 90;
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
                     ab = var15;
                     bb = new String[13];
                     long var2 = 8271835318521L;
                     long[] var8 = new long[5];
                     int var5 = 0;
                     String var6 = "I\u0003µÖ]\u000f@Ã·\u0096\u008bNÖ\u0006)â Ë¬öND\u0002o";
                     int var7 = "I\u0003µÖ]\u000f@Ã·\u0096\u008bNÖ\u0006)â Ë¬öND\u0002o".length();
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
                                    cb = var8;
                                    db = new Integer[5];
                                    short var22 = 28165;
                                    t = 3;
                                    short var23 = 29707;
                                    aR = 2;
                                    long var48 = 8271835318522L ^ var2;
                                    byte var37 = -1;
                                    long var0 = var48;
                                    g = var0;
                                    A = new float[]{0.84F, 0.65F};
                                    Z = new float[]{0.0F, -0.035F, 0.035F, -0.07F, 0.06F};
                                    w = new float[]{0.0F, -0.2F, 0.2F, -0.38F, 0.38F};
                                    a = new float[]{0.43F, 0.72F};
                                    O = new SpotifyInstrumental<>();
                                    au = new SpotifyHelper_GY<>();
                                    a3 = new SpotifyISO88591.Inner_o();
                                    a2 = new SpotifyWholeLine.Inner_g();
                                    o = new SpotifyWholeLine.Inner_z();
                                    U = SpotifyWholeLine.Inner_f.g;
                                    ao = -4611686018427387904L;
                                    P = 1;
                                    aD = 1;
                                    v = new int[]{-1, -1};
                                    F = -1.0F;
                                    d = 1.0F;
                                    aq = 1.0F;
                                    V = 1.0F;
                                    L = 1.0F;
                                    ay = new float[4];
                                    N = new float[128];
                                    h = new float[64];
                                    y = new Matrix4f();
                                    aB = new Matrix4f();
                                    aa = new Matrix4f();
                                    aK = new Vector3f();
                                    aZ = new Vector3f();
                                    Q = new Vector3f();
                                    a9 = new Vector3f();
                                    X = new Vector3f();
                                    q = new Vector4f();
                                    R = 1.0F;
                                    l = 1.0F;
                                    a5 = new float[4];
                                    W = new int[1];
                                    u = "";
                                    aE = new float[][]{
                                       {0.0F, 0.45F}, {-1.02F, 0.3F}, {-0.5F, 0.3F}, {0.5F, 0.3F}, {1.02F, 0.3F}, {-0.7F, 0.8F}, {0.0F, 0.85F}, {0.7F, 0.8F}
                                    };
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var32] = var62;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "\u0083Ú\u0092\u009a%¢9±IÝ\u001bekE3è";
                                 var7 = "\u0083Ú\u0092\u009a%¢9±IÝ\u001bekE3è".length();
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

                  var12 = "*'\u0005\u007f¨\u0083wÿ©¨:\u0005/ï¡&\u009eÖ\u008c|*ÃÜÑ\u0085\u0011\u009a0/R;7Ä»\u000f¹Ña\u0082Lm\u0096\u0005o:v\u0014³ê¼ah\n£L\n^Ý\u0085 ãy\u0014â¿\u000bäk\u0010\u0014{¤Uå(:\u0096\u000bN\u0092R\u00027K+T2\u0099L¿ðÀoávn³\u0084©¹\u0003Ð5\u008a";
                  var14 = "*'\u0005\u007f¨\u0083wÿ©¨:\u0005/ï¡&\u009eÖ\u008c|*ÃÜÑ\u0085\u0011\u009a0/R;7Ä»\u000f¹Ña\u0082Lm\u0096\u0005o:v\u0014³ê¼ah\n£L\n^Ý\u0085 ãy\u0014â¿\u000bäk\u0010\u0014{¤Uå(:\u0096\u000bN\u0092R\u00027K+T2\u0099L¿ðÀoávn³\u0084©¹\u0003Ð5\u008a"
                     .length();
                  var11 = 'd';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 2834) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 191;
            case 1 -> 79;
            case 2 -> 197;
            case 3 -> 92;
            case 4 -> 161;
            case 5 -> 217;
            case 6 -> 199;
            case 7 -> 251;
            case 8 -> 88;
            case 9 -> 43;
            case 10 -> 203;
            case 11 -> 237;
            case 12 -> 138;
            case 13 -> 106;
            case 14 -> 47;
            case 15 -> 99;
            case 16 -> 53;
            case 17 -> 18;
            case 18 -> 126;
            case 19 -> 140;
            case 20 -> 20;
            case 21 -> 221;
            case 22 -> 10;
            case 23 -> 142;
            case 24 -> 155;
            case 25 -> 11;
            case 26 -> 171;
            case 27 -> 98;
            case 28 -> 215;
            case 29 -> 128;
            case 30 -> 102;
            case 31 -> 117;
            case 32 -> 201;
            case 33 -> 24;
            case 34 -> 4;
            case 35 -> 187;
            case 36 -> 139;
            case 37 -> 226;
            case 38 -> 66;
            case 39 -> 63;
            case 40 -> 185;
            case 41 -> 101;
            case 42 -> 200;
            case 43 -> 60;
            case 44 -> 87;
            case 45 -> 165;
            case 46 -> 166;
            case 47 -> 154;
            case 48 -> 51;
            case 49 -> 208;
            case 50 -> 39;
            case 51 -> 119;
            case 52 -> 151;
            case 53 -> 223;
            case 54 -> 70;
            case 55 -> 71;
            case 56 -> 207;
            case 57 -> 174;
            case 58 -> 7;
            case 59 -> 109;
            case 60 -> 239;
            case 61 -> 19;
            case 62 -> 35;
            case 63 -> 125;
            case 64 -> 37;
            case 65 -> 5;
            case 66 -> 116;
            case 67 -> 135;
            case 68 -> 107;
            case 69 -> 170;
            case 70 -> 234;
            case 71 -> 230;
            case 72 -> 212;
            case 73 -> 195;
            case 74 -> 68;
            case 75 -> 59;
            case 76 -> 73;
            case 77 -> 72;
            case 78 -> 22;
            case 79 -> 145;
            case 80 -> 238;
            case 81 -> 75;
            case 82 -> 52;
            case 83 -> 202;
            case 84 -> 32;
            case 85 -> 118;
            case 86 -> 194;
            case 87 -> 108;
            case 88 -> 77;
            case 89 -> 210;
            case 90 -> 112;
            case 91 -> 48;
            case 92 -> 113;
            case 93 -> 82;
            case 94 -> 64;
            case 95 -> 252;
            case 96 -> 45;
            case 97 -> 16;
            case 98 -> 103;
            case 99 -> 218;
            case 100 -> 15;
            case 101 -> 115;
            case 102 -> 206;
            case 103 -> 42;
            case 104 -> 150;
            case 105 -> 36;
            case 106 -> 253;
            case 107 -> 50;
            case 108 -> 213;
            case 109 -> 17;
            case 110 -> 131;
            case 111 -> 0;
            case 112 -> 124;
            case 113 -> 100;
            case 114 -> 175;
            case 115 -> 14;
            case 116 -> 196;
            case 117 -> 94;
            case 118 -> 209;
            case 119 -> 137;
            case 120 -> 27;
            case 121 -> 49;
            case 122 -> 231;
            case 123 -> 21;
            case 124 -> 8;
            case 125 -> 247;
            case 126 -> 46;
            case 127 -> 222;
            case 128 -> 57;
            case 129 -> 34;
            case 130 -> 156;
            case 131 -> 85;
            case 132 -> 186;
            case 133 -> 30;
            case 134 -> 86;
            case 135 -> 254;
            case 136 -> 193;
            case 137 -> 67;
            case 138 -> 89;
            case 139 -> 236;
            case 140 -> 44;
            case 141 -> 146;
            case 142 -> 148;
            case 143 -> 1;
            case 144 -> 6;
            case 145 -> 249;
            case 146 -> 81;
            case 147 -> 152;
            case 148 -> 111;
            case 149 -> 227;
            case 150 -> 129;
            case 151 -> 176;
            case 152 -> 114;
            case 153 -> 90;
            case 154 -> 133;
            case 155 -> 58;
            case 156 -> 242;
            case 157 -> 97;
            case 158 -> 2;
            case 159 -> 153;
            case 160 -> 110;
            case 161 -> 12;
            case 162 -> 219;
            case 163 -> 229;
            case 164 -> 127;
            case 165 -> 143;
            case 166 -> 56;
            case 167 -> 78;
            case 168 -> 204;
            case 169 -> 159;
            case 170 -> 9;
            case 171 -> 180;
            case 172 -> 130;
            case 173 -> 61;
            case 174 -> 65;
            case 175 -> 28;
            case 176 -> 190;
            case 177 -> 31;
            case 178 -> 84;
            case 179 -> 132;
            case 180 -> 26;
            case 181 -> 162;
            case 182 -> 188;
            case 183 -> 233;
            case 184 -> 141;
            case 185 -> 96;
            case 186 -> 224;
            case 187 -> 104;
            case 188 -> 172;
            case 189 -> 41;
            case 190 -> 248;
            case 191 -> 192;
            case 192 -> 38;
            case 193 -> 136;
            case 194 -> 184;
            case 195 -> 144;
            case 196 -> 220;
            case 197 -> 54;
            case 198 -> 216;
            case 199 -> 62;
            case 200 -> 120;
            case 201 -> 121;
            case 202 -> 76;
            case 203 -> 160;
            case 204 -> 147;
            case 205 -> 3;
            case 206 -> 91;
            case 207 -> 177;
            case 208 -> 55;
            case 209 -> 181;
            case 210 -> 246;
            case 211 -> 164;
            case 212 -> 25;
            case 213 -> 189;
            case 214 -> 40;
            case 215 -> 235;
            case 216 -> 122;
            case 217 -> 255;
            case 218 -> 13;
            case 219 -> 83;
            case 220 -> 241;
            case 221 -> 93;
            case 222 -> 250;
            case 223 -> 228;
            case 224 -> 157;
            case 225 -> 178;
            case 226 -> 182;
            case 227 -> 173;
            case 228 -> 74;
            case 229 -> 105;
            case 230 -> 225;
            case 231 -> 23;
            case 232 -> 245;
            case 233 -> 179;
            case 234 -> 167;
            case 235 -> 243;
            case 236 -> 163;
            case 237 -> 232;
            case 238 -> 244;
            case 239 -> 168;
            case 240 -> 169;
            case 241 -> 198;
            case 242 -> 95;
            case 243 -> 29;
            case 244 -> 33;
            case 245 -> 69;
            case 246 -> 183;
            case 247 -> 205;
            case 248 -> 149;
            case 249 -> 158;
            case 250 -> 214;
            case 251 -> 134;
            case 252 -> 211;
            case 253 -> 123;
            case 254 -> 240;
            default -> 80;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5395;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static enum Inner_f {
      g,
      j,
      b;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "\u001e`,Z\u0005\u001cn,Z\u000e\u0005\u0007`0S\u0019";
         int var5 = "\u001e`,Z\u0005\u001cn,Z\u000e\u0005\u0007`0S\u0019".length();
         char var2 = 4;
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
                     case 0 -> 80;
                     case 1 -> 47;
                     case 2 -> 98;
                     case 3 -> 31;
                     case 4 -> 93;
                     case 5 -> 47;
                     default -> 48;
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

   private static final class Inner_g implements SpotifyInstrumental.k<SpotifyWholeLine.Inner_x> {
      @Nullable
      public SpotifyWholeLine.Inner_x place(SpotifyInstrumental.Inner_m<SpotifyWholeLine.Inner_x> var1, List<SpotifyInstrumental.Inner_m<SpotifyWholeLine.Inner_x>> var2) {
         long var3 = 122358570555409L;
         long var5 = var3 ^ 16687801911458L;
         long var7 = var3 ^ 110335278333763L;
         long var9 = var3 ^ 104088095255991L;
         long var10001 = var3 ^ 40052784137211L;
         int var11 = (int)((var3 ^ 40052784137211L) >>> 32);
         int var12 = (int)((var3 ^ 40052784137211L) << 32 >>> 48);
         int var13 = (int)(var10001 << 48 >>> 48);
         var1.C = dev.purxiy.features.spotify.SpotifyWholeLine.s && var1.t.k == SpotifyInstrumental.Inner_a.G;
         if (var1.C) {
            SpotifyWholeLine.Inner_x var21 = new SpotifyWholeLine.Inner_x();
            var21.x = true;
            return var21;
         } else if (dev.purxiy.features.spotify.SpotifyWholeLine.U == SpotifyWholeLine.Inner_f.g) {
            return null;
         } else {
            int var14 = -1;
            int var15 = 0;
            if (var1.t.k == SpotifyInstrumental.Inner_a.G) {
               SpotifyWholeLine.Inner_x var16 = (SpotifyWholeLine.Inner_x)var1.Z;
               if (var16 != null && var16.O != 0) {
                  var14 = var16.O;
                  var15 = var16.i;
               } else {
                  dev.purxiy.features.spotify.SpotifyWholeLine.P = -dev.purxiy.features.spotify.SpotifyWholeLine.P;
                  if (dev.purxiy.features.spotify.SpotifyWholeLine.P < 0) {
                     dev.purxiy.features.spotify.SpotifyWholeLine.aD ^= 1;
                  }

                  var14 = dev.purxiy.features.spotify.SpotifyWholeLine.P;
                  var15 = dev.purxiy.features.spotify.SpotifyWholeLine.aD;
               }
            }

            dev.purxiy.features.spotify.SpotifyWholeLine.M(var7);
            float var22 = var1.t.c;
            float var17 = 0.12F + var1.t.C;
            SpotifyWholeLine.Inner_x var18 = null;

            for (int var19 = 0; var19 < 2 && var18 == null; var19++) {
               int var20 = (var15 + var19) % 2;
               var18 = dev.purxiy.features.spotify.SpotifyWholeLine.U == SpotifyWholeLine.Inner_f.j
                  ? dev.purxiy.features.spotify.SpotifyWholeLine.W(var22, var17, var14, var20, var5, 0.7F)
                  : dev.purxiy.features.spotify.SpotifyWholeLine.p(
                     var11,
                     var22,
                     var17,
                     (short)var12,
                     var14,
                     var20,
                     dev.purxiy.features.spotify.SpotifyWholeLine.aq * dev.purxiy.features.spotify.SpotifyWholeLine.a[var20],
                     0.7F,
                     (short)var13
                  );
            }

            return dev.purxiy.features.spotify.SpotifyWholeLine.m(var18, var22, var14, var15, var9);
         }
      }

      @Override
      public boolean keeps(SpotifyInstrumental.Inner_m<SpotifyWholeLine.Inner_x> var1, float var2) {
         long var3 = 13674646844862L;
         long var5 = var3 ^ 79836204734580L;
         SpotifyWholeLine.Inner_x var7 = (SpotifyWholeLine.Inner_x)var1.Z;
         if (var7 != null && var7.x) {
            return dev.purxiy.features.spotify.SpotifyWholeLine.s;
         } else if (var7 == null) {
            if (dev.purxiy.features.spotify.SpotifyWholeLine.U != SpotifyWholeLine.Inner_f.g && !(dev.purxiy.features.spotify.SpotifyWholeLine.O.clock() < dev.purxiy.features.spotify.SpotifyWholeLine.b)) {
               dev.purxiy.features.spotify.SpotifyWholeLine.b = dev.purxiy.features.spotify.SpotifyWholeLine.O.clock() + 0.2F;
               return false;
            } else {
               return true;
            }
         } else {
            return dev.purxiy.features.spotify.SpotifyWholeLine.L(var7, var1.t.c, 0.12F + var1.t.C, var5, var2);
         }
      }
   }

   static final class Inner_x {
      boolean t;
      boolean x;
      int O;
      int i;
      float Y;
      float p;
      float l;
      float E;
      float b;
      float z;
      float P;
      float y;
      float D;
      float m;
      boolean S;
      float V;
   }

   private static final class Inner_z implements SpotifyHelper_GY.Inner_i<SpotifyWholeLine.Inner_x> {
      @Nullable
      public SpotifyWholeLine.Inner_x place(SpotifyHelper_GY.Inner_h<SpotifyWholeLine.Inner_x> var1, List<SpotifyHelper_GY.Inner_h<SpotifyWholeLine.Inner_x>> var2) {
         long var3 = 42013185213267L;
         long var5 = var3 ^ 77310641853408L;
         long var7 = var3 ^ 49633863345153L;
         long var9 = var3 ^ 26215442839285L;
         long var10001 = var3 ^ 119918240569529L;
         int var11 = (int)((var3 ^ 119918240569529L) >>> 32);
         int var12 = (int)((var3 ^ 119918240569529L) << 32 >>> 48);
         int var13 = (int)(var10001 << 48 >>> 48);
         var10001 = var3 ^ 95674295645641L;
         int var14 = (int)((var3 ^ 95674295645641L) >>> 48);
         int var15 = (int)((var3 ^ 95674295645641L) << 16 >>> 32);
         int var16 = (int)(var10001 << 48 >>> 48);
         if (dev.purxiy.features.spotify.SpotifyWholeLine.U == SpotifyWholeLine.Inner_f.g) {
            return null;
         } else {
            dev.purxiy.features.spotify.SpotifyWholeLine.M(var7);
            int var17 = dev.purxiy.features.spotify.SpotifyWholeLine.U == SpotifyWholeLine.Inner_f.j ? dev.purxiy.features.spotify.SpotifyWholeLine.A.length : 3;
            int var18 = var1.M < 0 ? 0 : 1;
            boolean var19 = var1.M > 0 && dev.purxiy.features.spotify.SpotifyWholeLine.ar == var1.W && dev.purxiy.features.spotify.SpotifyWholeLine.c == var1.g - 1;
            int var20 = var19 ? dev.purxiy.features.spotify.SpotifyWholeLine.aH : (dev.purxiy.features.spotify.SpotifyWholeLine.v[var18] + 1) % var17;
            float var21 = var1.width() / 64.0F;
            float var22 = dev.purxiy.features.spotify.SpotifyISO88591.standHeight(var1);
            SpotifyWholeLine.Inner_x var23 = null;

            for (int var24 = 0; var24 < 2 && var23 == null; var24++) {
               for (int var25 = 0; var25 < var17 && var23 == null; var25++) {
                  int var26 = (var20 + var25) % var17;
                  if (var24 != 0 || !dev.purxiy.features.spotify.SpotifyWholeLine.K(var2, (short)var14, var15, (char)var16, var1.M, var26)) {
                     var23 = dev.purxiy.features.spotify.SpotifyWholeLine.U == SpotifyWholeLine.Inner_f.j
                        ? dev.purxiy.features.spotify.SpotifyWholeLine.W(var21, var22, var1.M, var26, var5, 1.0F)
                        : dev.purxiy.features.spotify.SpotifyWholeLine.p(
                           var11, var21, var22, (short)var12, var1.M, var26, dev.purxiy.features.spotify.SpotifyWholeLine.f(var26), 1.0F, (short)var13
                        );
                  }
               }
            }

            if (var23 != null) {
               dev.purxiy.features.spotify.SpotifyWholeLine.v[var18] = var23.i;
               if (var1.M < 0) {
                  dev.purxiy.features.spotify.SpotifyWholeLine.ar = var1.W;
                  dev.purxiy.features.spotify.SpotifyWholeLine.c = var1.g;
                  dev.purxiy.features.spotify.SpotifyWholeLine.aH = var23.i;
               }
            }

            return dev.purxiy.features.spotify.SpotifyWholeLine.m(var23, var21, var1.M, var20, var9);
         }
      }

      @Override
      public boolean keeps(SpotifyHelper_GY.Inner_h<SpotifyWholeLine.Inner_x> var1) {
         long var2 = 12658757767904L;
         long var4 = var2 ^ 87346350047018L;
         SpotifyWholeLine.Inner_x var6 = (SpotifyWholeLine.Inner_x)var1.Y;
         return var6 != null
            && dev.purxiy.features.spotify.SpotifyWholeLine.L(
               var6, var1.width() / 64.0F, dev.purxiy.features.spotify.SpotifyISO88591.standHeight(var1), var4, dev.purxiy.features.spotify.SpotifyWholeLine.C
            );
      }
   }
}
