package dev.purxiy.features.spotify;

import dev.purxiy.loader.fabric.mixin.BossHealthOverlayAccessor;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_12206;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_266;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4063;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class SpotifyMove {
   private static final float G = 0.45F;
   private static final float C = 0.9F;
   private static final float eV = 0.25F;
   private static final float u = 0.03F;
   private static final float U = 0.078F;
   private static final float b = 0.074F;
   private static final float f = 0.075F;
   private static final float c = 0.75F;
   private static final float ee = 9.0F;
   private static final float eT = 2.2F;
   private static final float Q = 0.3F;
   private static final float[] I;
   private static final float W = 0.8F;
   private static final float k = 1.1F;
   private static final float a = 1.2F;
   private static final float e9 = 2.6F;
   private static final float eG = 4.0F;
   private static final float M = 0.6F;
   private static final float s = 0.9F;
   private static final float j = 0.74F;
   private static final float J = 3.5F;
   private static final float eX = 0.3F;
   private static final float ex = 0.45F;
   private static final float X = 0.12F;
   private static final float m = 0.2F;
   private static final float e1 = 0.12F;
   private static final float ei = 0.6F;
   private static final float eB = 1.6F;
   private static final float n = 28.0F;
   private static final float x = 80.0F;
   private static final float e6 = 8.0F;
   private static final float[] ed;
   private static final float[] ey;
   private static final float eW = 3.0F;
   private static final float eK = 256.0F;
   private static final float h = 14.0F;
   private static final float V = 0.25F;
   private static final float r = 0.35F;
   private static final float eo = 6.0F;
   private static final float e2 = 0.35F;
   private static final double w = 6.0;
   private static final double A = 14.0;
   private static final Matrix4f e4;
   private static final Matrix4f eJ;
   private static final Matrix4f H;
   private static final Matrix4f ej;
   private static final Vector4f eO;
   private static final Vector3f eI;
   private static final Vector3f eD;
   private static final Vector3f o;
   private static double ec;
   private static double D;
   private static double eP;
   private static float es;
   private static float Y;
   private static boolean Z;
   private static boolean eN;
   private static boolean eQ;
   private static float P;
   private static boolean K;
   private static float ek;
   private static final SpotifyInstrumental<SpotifyMove.Inner_l> F;
   private static final dev.purxiy.features.spotify.SpotifyISO885912 ev;
   private static final SpotifyISO88591.Inner_o eR;
   private static final SpotifyMove.Inner_d eZ;
   @Nullable
   private static SpotifyMove.Inner_n O;
   private static long e;
   @Nullable
   private static class_638 S;
   private static int eH;
   private static boolean d;
   private static boolean eg;
   private static boolean en;
   private static float N;
   private static float e0;
   private static final SpotifyHelper_GY<SpotifyMove.Inner_l> eE;
   private static final SpotifyMove.Inner_p B;
   private static boolean eb;
   private static int E;
   @Nullable
   private static class_1309 el;
   private static float eU;
   @Nullable
   private static class_1309 t;
   private static float l;
   @Nullable
   private static class_1297 y;
   private static float eA;
   @Nullable
   private static class_1309 ef;
   private static float ea;
   private static final dev.purxiy.features.spotify.SpotifyISO885912.Inner_u e_;
   private static final float[] R;
   private static final float[] e8;
   private static final Vector3f z;
   private static final Vector3f v;
   private static final Vector3f et;
   private static final Vector3f T;
   private static final Matrix4f e3;
   private static float q;
   private static double eC;
   private static double L;
   private static float eS;
   private static int i;
   private static boolean e7;
   private static boolean eY;
   private static boolean g;
   private static boolean eq;
   private static boolean p;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] fb;
   private static final Long[] gb;

   private SpotifyMove() {
   }

   private static SpotifyModule e() {
      return dev.purxiy.features.spotify.SpotifySample.y;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      eQ = true;
      e4.set(var2);
      eJ.set(var2).mul(var1);
      class_243 var3 = var0.method_71156();
      ec = var3.field_1352;
      D = var3.field_1351;
      eP = var3.field_1350;
      es = var0.method_19330();
      Y = var0.method_19329();
      Vector3fc var4 = var0.method_19335();
      Vector3fc var5 = var0.method_19336();
      Vector3fc var6 = var0.method_35689();
      eI.set(var4);
      eD.set(var5);
      o.set(var6).negate();
      Z = var0.method_19333();
      class_5636 var7 = var0.method_19334();
      eN = var7 == class_5636.field_27886 || var7 == class_5636.field_27885;
      P = Float.MAX_VALUE;
      class_310 var8 = class_310.method_1551();
      if (var8.field_1690.method_1632() != class_4063.field_18162) {
         try {
            P = (Float)var0.method_75756().method_75689(class_12206.field_63748, E()) - 0.5F;
         } catch (RuntimeException var10) {
            P = 191.5F;
         }
      }
   }

   public static void render() {
      long var0 = 80190985338172L;
      long var10001 = var0 ^ 49437834628779L;
      int var2 = (int)((var0 ^ 49437834628779L) >>> 48);
      int var3 = (int)((var0 ^ 49437834628779L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      boolean var5 = eQ;
      eQ = false;
      long var6 = System.nanoTime();
      float var8 = e == 0L ? 0.0F : Math.min(0.1F, (float)(var6 - e) / 1.0E9F);
      e = var6;
      ea += var8;

      try {
         Q((short)var2, var3, var5, var8, var4);
         eC = eC + ((double)(System.nanoTime() - var6) / 1000000.0 - eC) * 0.05;
      } catch (RuntimeException var10) {
         int var11 = 349039410 + 26219;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Spotify Player: the lyrics in the world failed", var10);
         F.clear();
      }
   }
   private static void Q(short var0, int var1, boolean var2, float var3, int var4) {
      float var50 = 0.0F;
      byte var53 = 0;
      byte var54 = 0;
      SpotifyISO88591.Inner_o var56 = null;
      byte var59 = 0;
      Object var60 = null;
      Object var61 = null;
      byte var63 = 0;
      long var5;
      long var7;
      long var9;
      long var11;
      long var13;
      int var15;
      int var16;
      int var17;
      long var18;
      byte var20;
      class_310 var21;
      SpotifyModule var22;
      class_638 var23;
      class_746 var24;
      label556: {
         var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48;
         var7 = var5 ^ 40734408659853L;
         var9 = var5 ^ 18036909732938L;
         var11 = var5 ^ 30214658133695L;
         var13 = var5 ^ 38769074314965L;
         long var10001 = var5 ^ 93118167704407L;
         var15 = (int)((var5 ^ 93118167704407L) >>> 48);
         var16 = (int)((var5 ^ 93118167704407L) << 16 >>> 48);
         var17 = (int)(var10001 << 32 >>> 32);
         var18 = var5 ^ 119112604753372L;
         var21 = class_310.method_1551();
         var22 = e();
         var20 = 0;
         var23 = var21.field_1687;
         var24 = var21.field_1724;
         if (var20 == 0) {
            class_638 var10000 = var23;
            if (var1 >= 0) {
               if (var23 == S) {
                  break label556;
               }

               var10000 = var23;
            }

            S = var10000;
         }

         i();
      }

      int var43 = 0;
      label548: {
         label547: {
            SpotifyModule var42 = var22;
            if (var20 == 0) {
               if (!var22.enabled()) {
                  break label547;
               }

               var42 = var22;
            }

            if (var42.inWorld() && var23 != null && var24 != null) {
               var43 = (1);
               break label548;
            }
         }

         var43 = (0);
      }

      boolean var25;
      List<?> var45 = null;
      label537: {
         label559: {
            var25 = ((var43) != 0);
            var43 = ((var25) ? 1 : 0);
            if (var20 == 0) {
               if (var25) {
                  break label537;
               }

               var45 = F.X;
               if (var20 != 0) {
                  break label559;
               }

               var43 = ((F.X.isEmpty()) ? 1 : 0);
            }

            if ((var43 == 0)) {
               break label537;
            }

            var45 = eE.h;
         }

         if (var45.isEmpty()) {
            return;
         }
      }

      if (var23 != null && var24 != null) {
         var43 = ((var2) ? 1 : 0);
         if (var20 == 0) {
            if (!var2) {
               return;
            }

            var43 = ((var25) ? 1 : 0);
         }

         if ((var43) != 0) {
            var22.frame(var3);
         }

         SpotifyHelper_A var26;
         label513: {
            label562: {
               var26 = dev.purxiy.features.spotify.SpotifySample.get().pick(false);
               var43 = ((var25) ? 1 : 0);
               byte var64 = var20;
               if (var4 > 0) {
                  if (var20 == 0) {
                     if (!var25) {
                        break label562;
                     }

                     var43 = ((var22.visible(var26)) ? 1 : 0);
                  }

                  var64 = var20;
               }

               if (var4 >= 0) {
                  if (var64 == 0) {
                     if ((var43 == 0)) {
                        break label562;
                     }

                     var43 = ((var21.field_1690.field_1842) ? 1 : 0);
                  }

                  var64 = var20;
               }

               if (var0 >= 0) {
                  if (var64 == 0) {
                     if ((var43) != 0) {
                        break label562;
                     }

                     var43 = ((MixinListener_YN.active()) ? 1 : 0);
                  }

                  var64 = var20;
               }

               if (var64 != 0) {
                  break label513;
               }

               if ((var43 == 0)) {
                  var43 = ((true) ? 1 : 0);
                  break label513;
               }
            }

            var43 = ((false) ? 1 : 0);
         }

         boolean var27;
         SpotifyMove.Inner_n var28;
         byte var29;
         var27 = ((var43) != 0);
         var28 = SpotifyMove.Inner_n.of(var21);
         O = var28;
         var29 = ((G(var24, var18)) ? (byte)1 : (byte)0);
         var43 = ((var22.inSky()) ? 1 : 0);
         label486:
         if (var20 == 0) {
            label475:
            if ((var43 == 0)) {
               label564: {
                  var43 = ((var22.groundAndSky()) ? 1 : 0);
                  byte var65 = var20;
                  if (var1 >= 0) {
                     if (var20 == 0) {
                        if ((var43 == 0)) {
                           break label564;
                        }

                        var43 = (var29);
                     }

                     var65 = var20;
                  }

                  if (var65 != 0) {
                     break label486;
                  }

                  if ((var43) != 0) {
                     break label475;
                  }

                  var43 = ((O(var9, var24, var28)) ? 1 : 0);
                  if (var20 != 0) {
                     break label486;
                  }

                  if ((var43 == 0)) {
                     break label475;
                  }
               }

               var43 = (((((byte)0) != 0)) ? 1 : 0);
               break label486;
            }

            var43 = (((((byte)1) != 0)) ? 1 : 0);
         }

         byte var30;
         label464: {
            label463: {
               var30 = (byte)(var43);
               var43 = ((var22.groundAndSky()) ? 1 : 0);
               byte var66 = var20;
               if (var1 > 0) {
                  if (var20 == 0) {
                     if ((var43 == 0)) {
                        break label463;
                     }

                     var43 = (var30);
                  }

                  var66 = ((eg) ? (byte)1 : (byte)0);
               }

               if (var43 != var66) {
                  var50 = N + var3;
                  break label464;
               }
            }

            var50 = 0.0F;
         }

         byte var67;
         label453: {
            label452: {
               label451: {
                  label565: {
                     N = var50;
                     byte var51 = var20;
                     if (var1 > 0) {
                        if (var20 != 0) {
                           break label565;
                        }

                        var51 = ((var22.groundAndSky()) ? (byte)1 : (byte)0);
                     }

                     if (var0 >= 0) {
                        if (var51 != 0) {
                           float var72;
                           var43 = (((((var72 = N - (var30 != 0 ? 0.3F : 0.45F)) == 0.0F ? 0 : (var72 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                           var67 = var20;
                           if (var1 <= 0) {
                              break label453;
                           }

                           if (var20 != 0) {
                              break label452;
                           }

                           if (var43 < 0) {
                              break label451;
                           }
                        }

                        var51 = var30;
                     }

                     eg = ((var51) != 0);
                  }

                  N = 0.0F;
               }

               var43 = ((eg) ? 1 : 0);
            }

            var67 = var20;
         }

         label431: {
            label567: {
               if (var1 >= 0) {
                  if (var67 == 0) {
                     if ((var43) != 0) {
                        break label567;
                     }

                     var43 = (var29);
                  }

                  var67 = var20;
               }

               if (var67 != 0) {
                  break label431;
               }

               if ((var43 == 0)) {
                  var43 = (1);
                  break label431;
               }
            }

            var43 = (0);
         }

         byte var31;
         label568: {
            en = ((var43) != 0);
            var31 = ((eg) ? (byte)1 : (byte)0);
            var53 = var31;
            var67 = var20;
            if (var0 >= 0) {
               if (var20 != 0) {
                  break label568;
               }

               var67 = ((d) ? (byte)1 : (byte)0);
            }

            if (var31 != var67) {
               d = ((var31) != 0);
               var27 = false;
            }

            var53 = ((var22.F.is(a(-1336127580 + -12389, -1336127580 + -14846, (int)var5))) ? (byte)1 : (byte)0);
         }

         byte var32;
         label412: {
            label569: {
               var32 = var53;
               var54 = var31;
               var67 = var20;
               if (var4 > 0) {
                  if (var20 == 0) {
                     if (var31 != 0) {
                        break label569;
                     }

                     var54 = var32;
                  }

                  var67 = var20;
               }

               if (var67 != 0) {
                  break label412;
               }

               if (var54 == 0) {
                  var54 = 1;
                  break label412;
               }
            }

            var54 = 0;
         }

         double var33;
         label398: {
            label595: {
               eb = ((var54) != 0);
               F.update(var26, var27, e7 ? 0.0F : dev.purxiy.core.asset.AssetMode.MENU.dt(var3), var22.p.intValue(), (var32 != 0), v(var7, var22), eZ);
               byte var55 = var20;
               var33 = var26.lyricsTime();
               if (var0 >= 0) {
                  if (var20 != 0) {
                     break label595;
                  }

                  var55 = ((e7) ? (byte)1 : (byte)0);
               }

               if (var55 == 0) {
                  boolean var10003;
                  label389: {
                     label572: {
                        var10003 = var27;
                        byte var10004 = var20;
                        if (var0 >= 0) {
                           if (var20 == 0) {
                              if (!var27) {
                                 break label572;
                              }

                              var10003 = eb;
                           }

                           var10004 = var20;
                        }

                        if (var0 >= 0) {
                           if (var10004 == 0) {
                              if (!var10003) {
                                 break label572;
                              }

                              var10003 = en;
                           }

                           var10004 = var20;
                        }

                        if (var10004 != 0) {
                           break label389;
                        }

                        if (var10003) {
                           var10003 = true;
                           break label389;
                        }
                     }

                     var10003 = false;
                  }

                  eE.update(F, var33, var10003, B);
               }

               eR.B = var22.F.is(a(-1336127580 + -12404, -1336127580 - -12272, (int)var5));
               if (var1 > 0) {
                  var56 = eR;
                  var67 = ((var22.e.enabled()) ? (byte)1 : (byte)0);
                  if (var20 != 0) {
                     break label398;
                  }

                  var56.J = ((var67) != 0);
               }
            }

            var56 = eR;
            var67 = (byte)(var22.G.is(a(-1336127580 + -12416, -1336127580 - -4818, (int)var5)) ? var26.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE);
         }

         var56.g = var67;
         eR.o = var22.pausedAlpha(var26);
         eR.r = var26.level();
         eR.p = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
         float var35 = F.clock();
         Iterator var36 = F.X.iterator();

         label361: {
            while (true) {
               if (var36.hasNext()) {
                  Object var57 = var36;
                  if (var1 >= 0) {
                     if (var20 != 0) {
                        var36 = var36;
                        break;
                     }

                     var57 = var36.next();
                  }

                  label242: {
                     label575: {
                        SpotifyInstrumental.Inner_m var37 = (SpotifyInstrumental.Inner_m)var57;
                        Object var58 = var37;
                        byte var71 = var20;
                        if (var0 >= 0) {
                           if (var20 == 0) {
                              if (var37.Z == null) {
                                 break label575;
                              }

                              var58 = var37.Z;
                           }

                           var71 = var20;
                        }

                        label576: {
                           if (var71 == 0) {
                              var59 = ((((SpotifyMove.Inner_l)var58).X) ? (byte)1 : (byte)0);
                              if (var4 <= 0) {
                                 break label242;
                              }

                              if (((SpotifyMove.Inner_l)var58).X) {
                                 break label575;
                              }

                              var60 = var37;
                              if (var20 != 0) {
                                 break label576;
                              }

                              var58 = var37.Z;
                           }

                           if (((SpotifyMove.Inner_l)var58).N != SpotifyMove.Inner_t.j) {
                              break label575;
                           }

                           var60 = var37.Z;
                        }

                        S((SpotifyMove.Inner_l)var60, var13, var37.t.c * 64.0F, eR.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var37, var33, var35, eR));
                     }

                     var59 = var20;
                  }

                  if (var59 == 0) {
                     continue;
                  }
               }

               if (var1 < 0) {
                  var36 = eE.h.iterator();
                  if (!var36.hasNext()) {
                     return;
                  }

                  var61 = var36.next();
                  break label361;
               }

               var36 = eE.h.iterator();
               break;
            }

            label352:
            while (true) {
               if (var36.hasNext()) {
                  var61 = var36.next();
                  if (var20 != 0) {
                     break;
                  }

                  SpotifyHelper_GY.Inner_h var39 = (SpotifyHelper_GY.Inner_h)var61;
                  if (var1 >= 0) {
                     if (var20 == 0) {
                        if (var39.Y != null) {
                           S((SpotifyMove.Inner_l)var39.Y, var13, var39.width(), eR.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var39, var35));
                        }
                     } else {
                        S((SpotifyMove.Inner_l)(Object)var39, var13, var39.width(), eR.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var39, var35));
                     }
                  } else if (var39 != null) {
                     S((SpotifyMove.Inner_l)var39.Y, var13, var39.width(), eR.o * dev.purxiy.features.spotify.SpotifyISO88591.presence(var39, var35));
                  }

                  if (var20 == 0) {
                     continue;
                  }
               }

               if (var1 > 0) {
                  var36 = F.X.iterator();

                  while (var36.hasNext()) {
                     var61 = (SpotifyInstrumental.Inner_m)var36.next();
                     if (var20 != 0) {
                        break label352;
                     }

                     label336: {
                        Object var40 = var61;
                        Object var62 = var40;
                        if (var4 > 0) {
                           if (var20 != 0) {
                              var63 = ((((SpotifyMove.Inner_l)var40).X) ? (byte)1 : (byte)0);
                              if (var0 >= 0) {
                                 if (!((SpotifyMove.Inner_l)var40).X) {
                                    c((SpotifyInstrumental.Inner_m)var40, var33, var28, var11, var3);
                                    var63 = var20;
                                 } else {
                                    var63 = var20;
                                 }
                              }
                              break label336;
                           }

                           var62 = ((SpotifyInstrumental.Inner_m)var40).Z;
                        }

                        if (var62 != null) {
                           if (var20 == 0) {
                              var63 = ((((SpotifyMove.Inner_l)((SpotifyInstrumental.Inner_m)var40).Z).X) ? (byte)1 : (byte)0);
                              if (var0 >= 0) {
                                 if (!((SpotifyMove.Inner_l)((SpotifyInstrumental.Inner_m)var40).Z).X) {
                                    c((SpotifyInstrumental.Inner_m)var40, var33, var28, var11, var3);
                                    var63 = var20;
                                 } else {
                                    var63 = var20;
                                 }
                              }
                           } else {
                              c((SpotifyInstrumental.Inner_m)var40, var33, var28, var11, var3);
                              var63 = var20;
                           }
                        } else {
                           var63 = var20;
                        }
                     }

                     if (var63 != 0) {
                        if (var1 > 0) {
                           var36 = eE.h.iterator();
                        }

                        if (!var36.hasNext()) {
                           return;
                        }

                        var61 = var36.next();
                        break label352;
                     }
                  }

                  if (var1 > 0) {
                     var36 = eE.h.iterator();
                  }

                  if (!var36.hasNext()) {
                     return;
                  }

                  var61 = var36.next();
               } else {
                  if (!var36.hasNext()) {
                     return;
                  }

                  var61 = var36.next();
               }
               break;
            }
         }

         while (true) {
            SpotifyHelper_GY.Inner_h var41 = (SpotifyHelper_GY.Inner_h)var61;
            if (var1 >= 0) {
               if (var20 == 0) {
                  if (var41.Y != null) {
                     q(var41, (short)var15, var28, (char)var16, var3, var17);
                     if (var20 != 0) {
                        break;
                     }
                  } else if (var20 != 0) {
                     break;
                  }
               } else {
                  q(var41, (short)var15, var28, (char)var16, var3, var17);
                  if (var20 != 0) {
                     break;
                  }
               }
            } else {
               q(var41, var20, var28, (char)var16, var3, var17);
               if (var20 != 0) {
                  break;
               }
            }

            if (!var36.hasNext()) {
               break;
            }

            var61 = var36.next();
         }
      }
   }

   private static float v(long var0, SpotifyModule var2) {
      int var10000;
      String var4 = var2.c.get();
      boolean var3 = false;
      byte var5 = -1;
      var10000 = var4.hashCode();
      label39:
      if (!var3) {
         label42: {
            switch (var10000) {
               case -1968802693:
                  var10000 = ((var4.equals(a(-2019002280 - -((char)-11179), -2019002280 - -((char)-8951), (int)var0))) ? 1 : 0);
                  if (var3) {
                     break label39;
                  }

                  if (var10000 == 0) {
                     break label42;
                  }

                  var10000 = 0;
                  if (var0 < 0L) {
                     break;
                  }

                  var5 = 0;
                  if (!var3) {
                     break label42;
                  }
               case 2695923:
                  var10000 = ((var4.equals(a(-2019002280 - -((char)-11180), 2019002280 - (char)-16719, (int)var0))) ? 1 : 0);
                  break;
               default:
                  break label42;
            }

            if (var3) {
               break label39;
            }

            if (var10000 != 0) {
               var5 = 1;
            }
         }

         var10000 = var5;
      }
      return switch (var10000) {
         case 0 -> 9.5F;
         case 1 -> 16.0F;
         default -> 12.5F;
      };
   }

   private static float T() {
      return e().L.floatValue();
   }

   private static void i() {
      F.clear();
      eE.clear();
      ev.forgetLast();
      E = 1;
      el = null;
      t = null;
      y = null;
      ef = null;
   }

   private static void R(long var0, SpotifyMove.Inner_l var2, SpotifyInstrumental.Inner_n var3, SpotifyMove.Inner_n var4) {
      long var5 = var0 ^ 82820136735203L;
      Z(var2, var3.C, var4, var5);
   }

   private static void Z(SpotifyMove.Inner_l var0, float var1, SpotifyMove.Inner_n var2, long var3) {
      boolean var5 = false;
      float var6;
      switch (var0.N) {
         case j:
            V();
            var6 = var1 > 0.0F ? (0.12F + var1 / 2.0F) * var0.i : 0.0F;
            if (var3 <= 1L) {
               break;
            }

            T.set((float)(var0.H - ec) + z.x * var6, (float)(var0.j - D) + z.y * var6, (float)(var0.y - eP) + z.z * var6);
            q = 1.0F;
            if (true) {
               return;
            }
         case T:
            var6 = (float)Math.toRadians((double)var0.O);
            break;
         default:
            return;
      }

      float var7 = (float)Math.toRadians((double)var0.l);
      Vector3f var8 = new Vector3f(
         (float)(-Math.sin((double)var6) * Math.cos((double)var7)), (float)Math.sin((double)var7), (float)(Math.cos((double)var6) * Math.cos((double)var7))
      );
      Vector3f var9 = new Vector3f(-var8.z, 0.0F, var8.x).normalize();
      Vector3f var10 = var9.cross(var8, new Vector3f()).normalize();
      float var11 = (float)Math.cos((double)var0.u);
      float var12 = (float)Math.sin((double)var0.u);
      v.set(var9).mul(var11).add(var10.x * var12, var10.y * var12, var10.z * var12);
      z.set(var10).mul(var11).sub(var9.x * var12, var9.y * var12, var9.z * var12);
      et.set(var8).negate();
      T.set(var8).mul(var0.f);
      q = var0.f / 80.0F;
   }

   private static void V() {
      v.set(o);
      z.set(eD);
      et.set(eI).negate();
   }

   private static void R(SpotifyMove.Inner_l var0) {
      double var1 = Math.toRadians((double)es);
      float var3 = (float)(-Math.sin(var1));
      float var4 = (float)Math.cos(var1);
      v.set(-var4, 0.0F, var3);
      z.set(var3, 0.0F, var4);
      et.set(0.0F, 1.0F, 0.0F);
      T.set((float)(var0.H - ec), (float)(var0.j + 0.03F - D), (float)(var0.y - eP));
   }

   private static void c(SpotifyInstrumental.Inner_m var0, double var1, SpotifyMove.Inner_n var3, long var4, float var6) {
      SpotifyMove.Inner_l var29 = null;
      long var7;
      int var9;
      int var10;
      int var11;
      int var12;
      int var13;
      int var14;
      boolean var18;
      SpotifyMove.Inner_l var19;
      SpotifyInstrumental.Inner_n var20;
      boolean var10000;
      label70: {
         var7 = var4 ^ 95198999133281L;
         long var10001 = var4 ^ 118987625009200L;
         var9 = (int)((var4 ^ 118987625009200L) >>> 48);
         var10 = (int)((var4 ^ 118987625009200L) << 16 >>> 32);
         var11 = (int)(var10001 << 48 >>> 48);
         var10001 = var4 ^ 57171023825418L;
         var12 = (int)((var4 ^ 57171023825418L) >>> 32);
         var13 = (int)((var4 ^ 57171023825418L) << 32 >>> 48);
         var14 = (int)(var10001 << 48 >>> 48);
         var19 = (SpotifyMove.Inner_l)var0.Z;
         var20 = var0.t;
         var18 = false;
         eR.L = var19.R;
         eR.Y = var19.N == SpotifyMove.Inner_t.T;
         if (var19.N == SpotifyMove.Inner_t.T) {
            var10000 = e().onlyOpenSky();
            if (var18) {
               break label70;
            }

            if (var10000) {
               var10000 = ((1) != 0);
               break label70;
            }
         }

         var10000 = ((0) != 0);
      }

      boolean var21;
      label74: {
         label62: {
            var21 = (var10000);
            if (!var18) {
               var29 = var19;
               if (var4 >= 0L) {
                  if (var19.N != SpotifyMove.Inner_t.j) {
                     var10000 = var21;
                     if (var18) {
                        break label62;
                     }

                     if (!var21) {
                        k(var19, var20, var3, var12, var13, (char)var14, var6);
                     }
                  }

                  var29 = var19;
               }

               if (var18) {
                  break label74;
               }

               SpotifyMove.Inner_l var17 = var29;
               R(var7, var17, var20, var3);
               var19.P = H(var20, var19, (short)var9, var10, var11, 0.0F, e_);
            }

            var10000 = var19.P;
         }

         if (var10000) {
            var19.U.set(e_);
         }

         var29 = var19;
      }

      float var22 = var29.G * q / 64.0F;
      float var23 = var19.i * q / 64.0F;
      H.set(v.x * var22, v.y * var22, v.z * var22, 0.0F, -z.x * var23, -z.y * var23, -z.z * var23, 0.0F, et.x, et.y, et.z, 0.0F, T.x, T.y, T.z, 1.0F);
      ej.set(eJ).mul(H);
      float var24 = var19.N == SpotifyMove.Inner_t.j ? 0.45F : 0.25F;
      dev.purxiy.gfx.GfxPurxiyHUD var25 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxPurxiyHUD.j var26 = null;
      if (var21) {
         float var27 = l();
         var26 = new dev.purxiy.gfx.GfxPurxiyHUD.j(e3.set(H), (float)D, P, var27 - class_3532.method_15363(var27 / 10.0F, 4.0F, 64.0F), var27);
      }

      dev.purxiy.gfx.GfxPurxiyHUD.w var35;
      float var10002;
      float var10003;
      float var10004;
      label48: {
         var10002 = var20.c * 64.0F;
         var10003 = var20.C * 64.0F;
         var10004 = var19.n / 64.0F;
         SpotifyMove.Inner_l var10008 = var19;
         if (!var18) {
            if (var19.N != SpotifyMove.Inner_t.j) {
               var35 = null;
               break label48;
            }

            var10008 = var19;
         }

         var35 = B(var10008);
      }

      dev.purxiy.gfx.GfxAlphaDepth var28 = var25.beginSheet(ej, var10002, var10003, var10004, e4, var24, var26, var35);
      var10000 = ((1437313620 - (char)-26438) != 0);
      dev.purxiy.features.spotify.SpotifyISO88591.draw(var28, var0, var1, F.clock(), eR);
      int var33 = -1437313620 - -((char)-25677);
      int var34 = (int)var4;
      var25.flushSheet();
      dev.purxiy.features.spotify.SpotifySample.metric(a((var10000 ? 1 : 0), var33, var34));
   }

   private static void q(SpotifyHelper_GY.Inner_h var0, short var1, SpotifyMove.Inner_n var2, char var3, float var4, int var5) {
      long var6;
      long var12;
      SpotifyMove.Inner_l var15;
      float var17;
      boolean var22;
      label35: {
         label38: {
            var6 = (long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var5 << 32 >>> 32;
            long var8 = var6 ^ 98441974459768L;
            long var10 = var6 ^ 8888325618028L;
            var12 = var6 ^ 90211642753130L;
            var15 = (SpotifyMove.Inner_l)var0.Y;
            eR.L = var15.R;
            eR.Y = false;
            float var16 = var0.width() / 64.0F;
            var17 = dev.purxiy.features.spotify.SpotifyISO88591.standHeight(var0);
            boolean var14 = false;
            SpotifyMove.Inner_l var10000 = var15;
            if (!var14) {
               var15.P = m(var15, var16, var17, var8, var15.U);
               if (!var15.P) {
                  break label38;
               }

               var10000 = var15;
            }

            if (!var14) {
               if (!(dev.purxiy.features.spotify.SpotifyISO885912.shown(var10000.U) >= 0.45F)) {
                  break label38;
               }

               var10000 = var15;
            }

            var22 = c(var10000, var16, var10, var17, var4);
            if (var14) {
               break label35;
            }

            if (!var22) {
               var22 = ((1) != 0);
               break label35;
            }
         }

         var22 = ((0) != 0);
      }

      boolean var18 = (var22);
      var15.b = var18 ? Math.max(0.0F, var15.b - var4) : var15.b + var4;
      var22 = ((1930661100 - (char)-28553) != 0);
      Z(var15, 0.0F, var2, var12);
      int var10001 = -1930661100 - -((char)-27372);
      int var10002 = (int)var6;
      float var19 = var15.G / 64.0F;
      H.set(v.x * var19, v.y * var19, v.z * var19, 0.0F, -z.x * var19, -z.y * var19, -z.z * var19, 0.0F, et.x, et.y, et.z, 0.0F, T.x, T.y, T.z, 1.0F);
      ej.set(eJ).mul(H);
      dev.purxiy.gfx.GfxPurxiyHUD var20 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth var21 = var20.beginSheet(ej, var0.width(), var17 * 64.0F, var15.n / 64.0F, e4, 0.45F, null, B(var15));
      dev.purxiy.features.spotify.SpotifyISO88591.stand(var21, var0, F.clock(), eR);
      var20.flushSheet();
      dev.purxiy.features.spotify.SpotifySample.metric(a((var22 ? 1 : 0), var10001, var10002));
   }

   private static dev.purxiy.gfx.GfxPurxiyHUD.w B(SpotifyMove.Inner_l var0) {
      return new dev.purxiy.gfx.GfxPurxiyHUD.w(new Matrix4f(H), (float)(var0.j + 0.9F - D));
   }

   private static boolean c(SpotifyMove.Inner_l var0, float var1, long var2, float var4, float var5) {
      long var6 = var2 ^ 137904966017659L;
      var0.e -= var5;
      byte var8 = 0;
      class_638 var9 = class_310.method_1551().field_1687;
      SpotifyMove.Inner_l var10000 = var0;
      if (var8 == 0) {
         if (!(var0.e > 0.0F) && var9 != null) {
            var0.e = 0.12F;
            V();
            float var10 = var1 * var0.G / 2.0F * 0.7F;
            float var11 = var4 * var0.i;
            class_243 var12 = new class_243(ec, D, eP);
            float[][] var13 = new float[][]{{0.0F, 0.55F}, {-var10, 0.45F}, {var10, 0.45F}};
            int var14 = 0;
            float[][] var15 = var13;
            int var16 = var13.length;
            int var17 = 0;

            while (true) {
               if (var17 < var16) {
                  float[] var18 = var15[var17];
                  if (var2 < 0L) {
                     return var8 != 0;
                  }

                  float var19 = var11 * var18[1];
                  if (var8 != 0) {
                     break;
                  }

                  class_243 var20 = new class_243(
                     var0.H + (double)(v.x * var18[0]) + (double)(z.x * var19),
                     var0.j + (double)(v.y * var18[0]) + (double)(z.y * var19),
                     var0.y + (double)(v.z * var18[0]) + (double)(z.z * var19)
                  );
                  byte var22 = var8;
                  if (var2 > 1L) {
                     if (var8 == 0) {
                        if (!p(var9, var12, var20, var6, class_3960.field_23142)) {
                           var14++;
                        }

                        var17++;
                     }

                     var22 = var8;
                  }

                  if (var22 == 0) {
                     continue;
                  }
               }

               if (var2 > 0L) {
                  int var10001;
                  label45: {
                     var10001 = var14;
                     byte var10002 = var8;
                     if (var2 >= 0L) {
                        if (var8 != 0) {
                           break label45;
                        }

                        var10002 = 2;
                     }

                     var10001 = var14 >= var10002 ? 1 : 0;
                  }

                  var0.Y = ((var10001) != 0);
               }
               break;
            }

            return var0.Y;
         }

         var10000 = var0;
      }

      return var10000.Y;
   }

   private static void S(SpotifyMove.Inner_l var0, long var1, float var3, float var4) {
      boolean var5 = false;
      if (var0.s && !(var4 <= 0.002F)) {
         eR.L = var0.R;
         R(var0);
         float var6 = var0.G / 64.0F;
         int var10000 = 280751940 - (char)-4787;
         H.set(v.x * var6, v.y * var6, v.z * var6, 0.0F, -z.x * var6, -z.y * var6, -z.z * var6, 0.0F, et.x, et.y, et.z, 0.0F, T.x, T.y, T.z, 1.0F);
         int var10001 = -280751940 - -((char)-6930);
         int var10002 = (int)var1;
         ej.set(eJ).mul(H);
         dev.purxiy.gfx.GfxPurxiyHUD var7 = dev.purxiy.gfx.GfxPurxiyHUD.get();
         dev.purxiy.gfx.GfxAlphaDepth var8 = var7.beginSheet(ej, var3, 64.0F, var0.n / 64.0F, e4, 0.0F);
         dev.purxiy.features.spotify.SpotifyISO88591.shadow(var8, var3, var4, eR);
         var7.flushSheet();
         dev.purxiy.features.spotify.SpotifySample.metric(a(var10000, var10001, var10002));
      }
   }
   private static boolean m(SpotifyMove.Inner_l var0, float var1, float var2, long var3, dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var5) {
      long var6 = var3 ^ 34087479406304L;
      V();
      float var9 = var1 * var0.G / 2.0F;
      float var10 = var2 * var0.i;
      float var11 = (float)(var0.H - ec);
      float var12 = (float)(var0.j - D);
      float var13 = (float)(var0.y - eP);
      boolean var8 = false;
      var5.empty();
      int var14 = 0;

      int var10000;
      while (true) {
         float var17;
         if (var14 < 4) {
            var10000 = var14;
            if (var3 > 0L) {
               if (var8) {
                  break;
               }

               var10000 = var14 & 1;
            }

            var17 = var10000 == 0 ? -var9 : var9;
         } else {
            if (var3 >= 1L) {
               var10000 = ((var5.valid()) ? 1 : 0);
               break;
            }

            var17 = var9;
         }

         while (true) {
            float var15 = var17;
            float var16 = (var14 & 2) == 0 ? 0.0F : var10;
            boolean var18 = var8;
            if (var3 > 1L) {
               if (!var8) {
                  var18 = O(var11 + v.x * var15 + z.x * var16, var12 + v.y * var15 + z.y * var16, var6, var13 + v.z * var15 + z.z * var16);
                  if (var3 < 0L) {
                     return var18;
                  }

                  if (!var18) {
                     return false;
                  }

                  var5.add(e8[0], e8[1]);
                  var14++;
               }

               var18 = var8;
            }

            if (!var18) {
               break;
            }

            if (var3 >= 1L) {
               return var5.valid();
            }

            var17 = var9;
         }
      }

      return var10000 != 0;
   }

   private static void k(SpotifyMove.Inner_l var0, SpotifyInstrumental.Inner_n var1, SpotifyMove.Inner_n var2, int var3, int var4, char var5, float var6) {
      boolean var13;
      float var15;
      float var16;
      long var7 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var9 = var7 ^ 111506278037099L;
      long var11 = var7 ^ 37145663993325L;
      class_638 var14 = class_310.method_1551().field_1687;
      var15 = 80.0F;
      var13 = false;
      var16 = 1.0F;
      label41:
      if (var14 != null) {
         long var10000 = var11;
         if (var4 > 0) {
            if (w(var11)) {
               break label41;
            }

            var0.f = var15;
            var10000 = var9;
         }

         R(var10000, var0, var1, var2);
         class_243 var17 = new class_243(ec, D, eP);
         class_242 var18 = eN ? class_242.field_1348 : class_242.field_1347;
         class_243 var19 = var17.method_1031((double)T.x, (double)T.y, (double)T.z);
         class_3965 var20 = var14.method_17742(new class_3959(var17, var19, class_3960.field_23142, var18, class_3726.method_16194()));
         if (var20.method_17783() != class_240.field_1333) {
            var16 = Math.min(var16, (float)(var20.method_17784().method_1022(var17) / Math.max(0.001, var19.method_1022(var17))));
         }
      }

      float var21;
      float var25;
      label34: {
         var21 = class_3532.method_15363(var15 * var16 - 2.0F, 8.0F, var15);
         SpotifyMove.Inner_l var24 = var0;
         if (!var13) {
            if (!var0.Q) {
               var25 = var21;
               break label34;
            }

            var24 = var0;
         }

         var25 = var24.E;
      }

      float var22 = var25;
      var25 = var21;
      if (!var13) {
         var25 = var21 < var22 ? 30.0F : 3.0F;
      }

      float var23 = var25;
      var0.E = var22 + (var21 - var22) * (1.0F - (float)Math.exp((double)(-var23 * var6)));
      var0.Q = true;
      var0.f = var0.E;
   }
   private static boolean H(SpotifyInstrumental.Inner_n var0, SpotifyMove.Inner_l var1, short var2, int var3, int var4, float var5, dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var6) {
      long var7 = (long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var9 = var7 ^ 111553241431616L;
      float var12 = var0.c * var1.G * q / 2.0F + var5;
      float var13 = var0.C * var1.i * q / 2.0F + var5;
      var6.empty();
      int var14 = 0;
      boolean var11 = false;

      int var10000;
      while (true) {
         float var20;
         if (var14 < 4) {
            var10000 = var14;
            if (var4 > 0) {
               if (var11) {
                  break;
               }

               var10000 = var14 & 1;
            }

            var20 = var10000 == 0 ? -var12 : var12;
         } else {
            if (var3 >= 0) {
               var10000 = ((var6.valid()) ? 1 : 0);
               break;
            }

            var20 = var12;
         }

         while (true) {
            float var15 = var20;
            float var16 = (var14 & 2) == 0 ? -var13 : var13;
            boolean var21 = var11;
            float var17 = T.x + v.x * var15 + z.x * var16;
            float var18 = T.y + v.y * var15 + z.y * var16;
            float var19 = T.z + v.z * var15 + z.z * var16;
            if (var4 >= 0) {
               if (!var11) {
                  var21 = O(var17, var18, var9, var19);
                  if (var3 < 0) {
                     return var21;
                  }

                  if (!var21) {
                     return false;
                  }

                  var6.add(e8[0], e8[1]);
                  var14++;
               }

               var21 = var11;
            }

            if (!var21) {
               break;
            }

            if (var3 >= 0) {
               return var6.valid();
            }

            var20 = var12;
         }
      }

      return var10000 != 0;
   }

   private static boolean A(long var0, SpotifyMove.Inner_l var2) {
      double var4 = var2.H - ec;
      boolean var3 = false;
      double var6 = var2.y - eP;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      double var10000 = var8;
      double var10001 = 28.0;
      if (!var3) {
         if (!(var8 < 28.0)) {
            return false;
         }

         var10000 = var8;
         var10001 = (double)Math.max(1.6F, var2.T * 0.6F);
      }

      double var11;
      int var10 = (var11 = var10000 - var10001) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (var3) {
         return var10 != 0;
      } else {
         return (var10 > 0 );
      }
   }

   @Nullable
   private static SpotifyMove.Inner_l L(class_638 var0, long var1, class_746 var3, SpotifyMove.Inner_n var4, SpotifyInstrumental.Inner_m var5) {
      int var14 = 0;
      int var6 = (int)((var1 ^ 38631264719609L) >>> 32);
      long var7 = (var1 ^ 38631264719609L) << 32 >>> 32;
      SpotifyInstrumental.Inner_n var10 = var5.t;
      boolean var9 = false;
      int var11 = 0;
      Object var10000 = var10;
      if (!var9) {
         if (var10.k != SpotifyInstrumental.Inner_a.G) {
            return f(var0, var6, var3, var4, var10.c, 0.12F + var10.C, var7, var11);
         }

         var10000 = var5.Z;
      }

      label43: {
         SpotifyMove.Inner_l var12 = (SpotifyMove.Inner_l)var10000;
         if (!var9) {
            label53: {
               var10000 = var12;
               if (var1 >= 1L) {
                  if (var12 == null) {
                     break label53;
                  }

                  var10000 = var12;
               }

               if (!var9) {
                  if (((SpotifyMove.Inner_l)var10000).N != SpotifyMove.Inner_t.j) {
                     break label53;
                  }

                  var10000 = var12;
               }

               var14 = ((SpotifyMove.Inner_l)var10000).V;
               if (var9) {
                  break label43;
               }

               if (((SpotifyMove.Inner_l)var10000).V != 0) {
                  if (var1 <= 1L) {
                     return var12;
                  }

                  var11 = var12.V;
                  if (!var9) {
                     return f(var0, var6, var3, var4, var10.c, 0.12F + var10.C, var7, var11);
                  }
               }
            }

            E = -E;
         }

         var14 = E;
      }

      var11 = var14;
      return f(var0, var6, var3, var4, var10.c, 0.12F + var10.C, var7, var11);
   }

   @Nullable
   private static SpotifyMove.Inner_l f(class_638 var0, int var1, class_746 var2, SpotifyMove.Inner_n var3, float var4, float var5, long var6, int var8) {
      float var34 = 0.0F;
      float var36 = 0.0F;
      float var38 = 0.0F;
      long var9 = (long)var1 << 32 | var6 << 32 >>> 32;
      long var11 = var9 ^ 45688044364384L;
      long var13 = var9 ^ 96495244133474L;
      double var16 = Math.toRadians((double)es);
      float var18 = (float)(-Math.sin(var16));
      byte var15 = 0;
      float var19 = (float)Math.cos(var16);
      float var20 = T();
      float var21 = Math.max(2.2F, var20 + Math.min(9.0F, l(var11, var2, var18, var19) * 0.75F));
      SpotifyMove.Inner_l var22 = null;
      float var23 = Float.NEGATIVE_INFINITY;
      int var24 = 0;
      int var25 = 0;

      label182: {
         int var41;
         while (true) {
            label179:
            if (var25 < I.length) {
               float var26 = var21 * I[var25];
               var41 = var15;
               if (var1 > 0) {
                  if (var15 != 0) {
                     break label182;
                  }

                  float var51;
                  var41 = (var51 = var26 - 2.2F) == 0.0F ? 0 : (var51 < 0.0F ? -1 : 1);
               }

               label176: {
                  label175: {
                     label188: {
                        label189: {
                           if (var1 > 0) {
                              if (var41 >= 0) {
                                 break label189;
                              }

                              var41 = var15;
                           }

                           if (var1 <= 0) {
                              break label176;
                           }

                           if (var41 == 0) {
                              break label188;
                           }
                        }

                        SpotifyMove.Inner_l var27;
                        label164: {
                           var27 = d(var0, var2, var3, var18, var19, var26, var13, var20, var4, var5, var8);
                           var24++;
                           SpotifyMove.Inner_l var33 = var27;
                           if (var15 == 0) {
                              if (!var27.P) {
                                 var34 = 0.0F;
                                 break label164;
                              }

                              var33 = var27;
                           }

                           var34 = dev.purxiy.features.spotify.SpotifyISO885912.inside(var33.U);
                        }

                        float var28;
                        float var29;
                        label157: {
                           float var10001;
                           float var10002;
                           label156: {
                              float var30;
                              label190: {
                                 var28 = var34;
                                 var29 = var27.P ? ev.covered(var27.U) : 0.0F;
                                 var30 = (float)(var27.j - var2.method_23318());
                                 var41 = ((var27.s) ? 1 : 0);
                                 label154:
                                 if (var15 == 0) {
                                    if (var27.s) {
                                       float var52;
                                       var41 = (var52 = var28 - 0.9F) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1);
                                       if (var15 != 0) {
                                          break label154;
                                       }

                                       if (var41 >= 0) {
                                          float var53;
                                          var41 = (var53 = var27.q - 0.74F) == 0.0F ? 0 : (var53 < 0.0F ? -1 : 1);
                                          if (var15 != 0) {
                                             break label154;
                                          }

                                          if (var41 >= 0) {
                                             float var54;
                                             var41 = (var54 = var30 - 2.6F) == 0.0F ? 0 : (var54 < 0.0F ? -1 : 1);
                                             if (var15 != 0) {
                                                break label154;
                                             }

                                             if (var41 <= 0) {
                                                var36 = -var30;
                                                if (var15 != 0) {
                                                   break label157;
                                                }

                                                var10001 = 4.0F;
                                                var10002 = var26;
                                                if (var1 <= 0) {
                                                   break label156;
                                                }

                                                if (!(var36 > Math.max(4.0F, var26 * 0.6F))) {
                                                   break label190;
                                                }
                                             }
                                          }
                                       }
                                    }

                                    var41 = ((eq) ? 1 : 0);
                                 }

                                 if (var41 == 0) {
                                    break label188;
                                 }

                                 Logger var37 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                                 Locale var43 = Locale.ROOT;
                                 String var48 = a(-2043119160 + -((char)-2490), 2043119160 + (char)-23554, (int)var9);
                                 Object[] var10003 = new Object[a(28565, 5908730657429743686L ^ var9)];
                                 var10003[0] = var26;
                                 var10003[1] = var8;
                                 var10003[2] = var27.s;
                                 var10003[3] = var28;
                                 var10003[4] = var27.q;
                                 var10003[5] = var30;
                                 var37.info(String.format(var43, var48, var10003));
                                 if (var6 < 1L) {
                                    break label175;
                                 }

                                 if (var15 == 0) {
                                    break label188;
                                 }
                              }

                              var36 = 0.0F;
                              var10001 = var30;
                              var10002 = 1.2F;
                           }

                           var36 = Math.max(var36, var10001 - var10002);
                        }

                        float var31;
                        float var44;
                        label127: {
                           var31 = var36;
                           var38 = 1.0F;
                           if (var6 >= 1L) {
                              var44 = 3.0F;
                              if (var15 != 0) {
                                 break label127;
                              }

                              var38 = 1.0F - 3.0F * (1.0F - var28) - var29 - 1.5F * (1.0F - var27.q);
                           }

                           var44 = var26 < var21 ? 0.2F : 0.1F;
                        }

                        var44 *= Math.abs(var26 - var21);
                        if (var15 == 0) {
                           var38 -= var44;
                           var44 = var27.s ? 0.0F : 1.0F;
                        }

                        float var32 = var38 - var44 - 0.3F * var31;
                        var41 = ((eq) ? 1 : 0);
                        byte var46 = var15;
                        if (var6 >= 1L) {
                           if (var15 == 0) {
                              if (eq) {
                                 Logger var40 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                                 Locale var47 = Locale.ROOT;
                                 String var49 = a(-2043119160 + -((char)-2517), 2043119160 + (char)-30946, (int)var9);
                                 Object[] var50 = new Object[a(25422, 5132006849408230554L ^ var9)];
                                 var50[0] = var26;
                                 var50[1] = var8;
                                 var50[2] = var28;
                                 var50[3] = var29;
                                 var50[4] = var27.q;
                                 var50[5] = var27.s;
                                 var50[a(2195, 8121412970948693839L ^ var9)] = var32;
                                 var50[a(20503, 9923140982691790L ^ var9)] = var27.U.b;
                                 var50[a(26792, 8969762927970545533L ^ var9)] = var27.U.E;
                                 var50[a(32434, 4773411091562101091L ^ var9)] = var27.U.T;
                                 var50[a(17150, 4549881516507383080L ^ var9)] = var27.U.G;
                                 var40.info(String.format(var47, var49, var50));
                              }

                              float var55;
                              var41 = (var55 = var32 - var23) == 0.0F ? 0 : (var55 < 0.0F ? -1 : 1);
                           }

                           var46 = var15;
                        }

                        if (var6 >= 1L) {
                           if (var46 == 0) {
                              if (var41 > 0) {
                                 var23 = var32;
                                 var22 = var27;
                              }

                              var41 = var25;
                           }

                           var46 = var15;
                        }

                        if (var46 == 0) {
                           if (var41 != 0) {
                              break label188;
                           }

                           float var56;
                           var41 = (var56 = var32 - 0.8F) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1);
                        }

                        if (var41 >= 0) {
                           var41 = var15;
                           if (var6 <= 1L) {
                              break;
                           }

                           if (var15 == 0) {
                              break label179;
                           }
                        }
                     }

                     var25++;
                  }

                  var41 = var15;
               }

               if (var41 == 0) {
                  continue;
               }
            }

            i = var24;
            if (var6 <= 0L) {
               break label182;
            }

            eS = var23;
            var41 = 0;
            break;
         }

         eq = ((var41) != 0);
      }

      SpotifyMove.Inner_l var42 = var22;
      if (var15 == 0) {
         if (var22 != null) {
            var22.R = u(var0, var22.H, var22.j, var22.y);
         }

         var42 = var22;
      }

      return var42;
   }

   private static SpotifyMove.Inner_l d(
      class_638 var0, class_746 var1, SpotifyMove.Inner_n var2, float var3, float var4, float var5, long var6, float var8, float var9, float var10, int var11
   ) {
      double var46 = 0.0;
      double var54 = 0.0;
      int var49 = 0;
      class_243 var50 = null;
      byte var55 = 0;
      long var12;
      int var14;
      int var15;
      int var16;
      int var17;
      int var18;
      int var19;
      long var20;
      byte var22;
      float var23;
      float var24;
      class_242 var25;
      float var26;
      double var27;
      float var29;
      double var31;
      double var33;
      class_243 var35;
      SpotifyMove.Inner_l var36;
      SpotifyMove.Inner_l var44;
      int var53;
      label133: {
         var12 = var6 ^ 125832734545640L;
         long var10001 = var6 ^ 33853890081886L;
         var14 = (int)((var6 ^ 33853890081886L) >>> 48);
         var15 = (int)((var6 ^ 33853890081886L) << 16 >>> 48);
         var16 = (int)(var10001 << 32 >>> 32);
         long var52 = var6 ^ 59586633485991L;
         var17 = (int)((var6 ^ 59586633485991L) >>> 32);
         var18 = (int)((var6 ^ 59586633485991L) << 32 >>> 48);
         var19 = (int)(var52 << 48 >>> 48);
         var20 = var6 ^ 111157949171191L;
         var23 = -var4;
         var22 = 0;
         var24 = var3;
         var25 = eN ? class_242.field_1348 : class_242.field_1347;
         var26 = l(var17, var2, var18, false, (short)var19) * (float)Math.pow((double)(var8 / var5), 0.3F);
         var27 = var1.method_23318();
         long var56;
         int var10000 = (var56 = var6 - 1L) == 0L ? 0 : (var56 < 0L ? -1 : 1);
         var29 = var2.em(var26, N(var5, (float)(var27 - D)));
         float var30 = (float)var11 * (0.075F * var5 * var2.across() + var9 * var29 / 2.0F);
         var31 = ec + (double)(var3 * var5) + (double)(var23 * var30);
         var33 = eP + (double)(var4 * var5) + (double)(var3 * var30);
         var35 = S(var0, var31, var20, var33, var5, var25);
         var36 = new SpotifyMove.Inner_l();
         var36.N = SpotifyMove.Inner_t.j;
         if (var10000 >= 0) {
            var44 = var36;
            var53 = var11;
            if (var22 != 0) {
               break label133;
            }

            var36.V = var11;
         }

         var44 = var36;
         var53 = var35 != null ? 1 : 0;
      }

      label127: {
         var44.s = ((var53) != 0);
         class_243 var45 = var35;
         if (var22 == 0) {
            if (var35 == null) {
               var46 = var27;
               break label127;
            }

            var45 = var35;
         }

         var46 = var45.field_1351;
      }

      int var39;
      double var37 = var46;
      var39 = 0;
      label121:
      if (var22 == 0) {
         if (var35 != null) {
            var29 = var2.em(var26, N(var5, (float)(var37 - D) + var10 * var29 / 2.0F));
            float var43 = (float)var11 * (0.075F * var5 * var2.across() + var9 * var29 / 2.0F);
            var31 = ec + (double)(var3 * var5) + (double)(var23 * var43);
            var33 = eP + (double)(var4 * var5) + (double)(var3 * var43);
            float var40 = var9 * var29 / 2.0F * 0.85F;
            byte var41 = -1;

            while (var41 <= 1) {
               double var48 = 0.0;
               class_243 var42 = S(var0, var31 + (double)(var23 * var40 * (float)var41), var20, var33 + (double)(var24 * var40 * (float)var41), var5, var25);
               int var47 = var22;
               if (var6 >= 1L) {
                  if (var22 != 0) {
                     break label121;
                  }

                  var47 = var22;
               }

               label114: {
                  label138: {
                     label112: {
                        label139: {
                           label140: {
                              label141: {
                                 if (var6 > 1L) {
                                    if (var47 == 0) {
                                       label104: {
                                          if (var42 != null) {
                                             var48 = var37 - var42.field_1351;
                                             var54 = 1.1F;
                                             if (var22 != 0) {
                                                break label140;
                                             }

                                             double var57;
                                             var49 = (((var57 = var48 - 1.1F) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1)));
                                             if (var6 < 1L) {
                                                break label104;
                                             }

                                             if (var49 <= 0) {
                                                break label141;
                                             }
                                          }

                                          var49 = ((1));
                                       }

                                       var39 = var49;
                                    }

                                    var47 = var22;
                                 }

                                 if (var6 < 0L) {
                                    break label114;
                                 }

                                 if (var47 == 0) {
                                    break label138;
                                 }
                              }

                              var50 = var42;
                              var55 = var22;
                              if (var6 < 1L) {
                                 break label112;
                              }

                              if (var22 != 0) {
                                 break label139;
                              }

                              var48 = var42.field_1351;
                              var54 = var37;
                           }

                           double var58;
                           var47 = (var58 = var48 - var54) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1);
                           if (var6 < 1L) {
                              break label114;
                           }

                           if (var47 <= 0) {
                              break label138;
                           }

                           var50 = var42;
                        }

                        var55 = var22;
                     }

                     if (var55 == 0) {
                        double var59;
                        var47 = (var59 = var50.field_1351 - var37 - 1.1F) == 0.0 ? 0 : (var59 < 0.0 ? -1 : 1);
                        if (var6 <= 0L) {
                           break label114;
                        }

                        if (var47 > 0) {
                           break label138;
                        }

                        var50 = var42;
                     }

                     var37 = var50.field_1351;
                  }

                  var41 += 2;
                  var47 = var22;
               }

               if (var47 != 0) {
                  break;
               }
            }
         }

         var36.H = var31;
         var36.j = var37;
         var36.y = var33;
         long var60;
         int var51 = (var60 = var6 - 1L) == 0L ? 0 : (var60 < 0L ? -1 : 1);
         var36.G = var29;
         var36.i = var29;
         var36.n = l(var17, var2, var18, false, (short)var19);
         var36.T = (float)Math.sqrt((var31 - ec) * (var31 - ec) + (var33 - eP) * (var33 - eP));
         if (var51 >= 0) {
            var36.P = m(var36, var9, var10, var12, var36.U);
         }
      }

      var36.q = J((short)var14, var0, (short)var15, var16, var36, var9, var10) * (var39 != 0 ? 0.6F : 1.0F);
      return var36;
   }

   private static float N(float var0, float var1) {
      float var2 = (float)Math.sqrt((double)(eI.x() * eI.x() + eI.z() * eI.z()));
      return Math.max(0.5F, var0 * var2 + var1 * eI.y());
   }

   private static float J(short var0, class_638 var1, short var2, int var3, SpotifyMove.Inner_l var4, float var5, float var6) {
      long var7 = (long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      long var9 = var7 ^ 70687535633625L;
      V();
      float var12 = var5 * var4.G / 2.0F * 0.8F;
      float var13 = var6 * var4.i;
      class_243 var14 = new class_243(ec, D, eP);
      boolean var11 = false;
      float[][] var15 = new float[][]{{0.0F, 0.5F}, {-var12, 0.3F}, {var12, 0.3F}, {0.0F, 0.9F}};
      float var16 = 0.0F;
      float[][] var17 = var15;
      int var18 = var15.length;
      int var19 = 0;

      float var10000;
      while (true) {
         if (var19 < var18) {
            float[] var20 = var17[var19];
            var10000 = var13;
            if (var0 >= 0) {
               if (var11) {
                  break;
               }

               var10000 = var13 * var20[1];
            }

            float var21 = var10000;
            boolean var23 = var11;
            class_243 var22 = new class_243(
               var4.H + (double)(v.x * var20[0]) + (double)(z.x * var21),
               var4.j + (double)(v.y * var20[0]) + (double)(z.y * var21),
               var4.y + (double)(v.z * var20[0]) + (double)(z.z * var21)
            );
            if (var0 >= 0) {
               if (!var11) {
                  if (p(var1, var14, var22, var9, class_3960.field_23142)) {
                     var16++;
                  }

                  var19++;
               }

               var23 = var11;
            }

            if (!var23) {
               continue;
            }
         }

         var10000 = var16;
         if (var0 >= 0) {
            var10000 = var16 / (float)var15.length;
         }
         break;
      }

      return var10000;
   }

   @Nullable
   private static class_243 S(class_638 var0, double var1, long var3, double var5, float var7, class_242 var8) {
      double[] var10 = new double[]{D - 0.2, D + 2.5};
      boolean var9 = false;
      int var11 = var10.length;
      int var12 = 0;

      while (var12 < var11) {
         double var13 = var10[var12];
         boolean var10000 = var9;
         class_243 var15 = new class_243(var1, var13, var5);
         class_243 var16 = new class_243(var1, var13 - (double)Math.max(12.0F, var7) - 2.7, var5);
         class_3965 var17 = var0.method_17742(new class_3959(var15, var16, class_3960.field_23142, var8, class_3726.method_16194()));
         if (var3 >= 1L) {
            if (!var9) {
               label60: {
                  class_3965 var18 = var17;
                  if (var3 >= 1L) {
                     if (var17.method_17783() == class_240.field_1333) {
                        break label60;
                     }

                     var18 = var17;
                  }

                  boolean var10001 = var9;
                  if (var3 > 0L) {
                     if (!var9) {
                        if (var18.method_17781()) {
                           break label60;
                        }

                        var18 = var17;
                     }

                     var10001 = var9;
                  }

                  if (var10001) {
                     return var18.method_17784();
                  }

                  if (var18.method_17780() == class_2350.field_11036) {
                     return var17.method_17784();
                  }
               }

               var12++;
            }

            var10000 = var9;
         }

         if (var10000) {
            break;
         }
      }

      return null;
   }

   private static boolean p(class_638 var0, class_243 var1, class_243 var2, long var3, class_3960 var5) {
      class_3965 var7 = var0.method_17742(new class_3959(var1, var2, var5, class_242.field_1348, class_3726.method_16194()));
      boolean var6 = false;
      class_3965 var10000 = var7;
      if (!var6) {
         if (var7.method_17783() == class_240.field_1333) {
            return true;
         }

         var10000 = var7;
      }

      double var9;
      int var8 = (var9 = var10000.method_17784().method_1025(var2) - 0.0025000000000000005) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      if (var6) {
         return var8 != 0;
      } else {
         return (((var8 >= 0 ? 0 : 1)) != 0);
      }
   }

   private static float l(long var0, class_746 var2, float var3, float var4) {
      boolean var5 = false;
      Object var10000 = var2;
      if (var0 >= 0L) {
         var10000 = var2.method_5854();
      }

      Object var6 = var10000 != null ? var2.method_5668() : var2;
      return (float)Math.max(
         0.0,
         ((((class_1297)var6).method_23317() - ((class_1297)var6).field_6014) * (double)var3 + (((class_1297)var6).method_23321() - ((class_1297)var6).field_5969) * (double)var4) * 20.0
      );
   }

   private static boolean G(class_746 var0, long var1) {
      boolean var3 = false;
      if (!var0.method_31549().field_7479 && !var0.method_7325() && !var0.method_6128() && !var0.method_6123()) {
         class_1297 var4 = var0.method_5668();
         if (!var4.method_24828() && !var4.method_5799() && !var4.method_5771()) {
            class_638 var5 = class_310.method_1551().field_1687;
            if (var5 == null) {
               return false;
            } else {
               class_243 var6 = var4.method_73189();
               class_3965 var7 = var5.method_17742(
                  new class_3959(var6, var6.method_1031(0.0, -3.5, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
               );
               return var7.method_17783() == class_240.field_1333;
            }
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private static boolean O(long var0, class_746 var2, SpotifyMove.Inner_n var3) {
      byte var6;
      float[] var13;
      byte var15;
      label35: {
         label40: {
            long var4 = var0 ^ 2609631253637L;
            double var7 = Math.toRadians((double)es);
            float var9 = Math.max(2.2F, T());
            float var10 = (float)(-Math.sin(var7) * (double)var9);
            float var11 = (float)(Math.cos(var7) * (double)var9);
            float var12 = (float)(var2.method_23318() - D);
            var6 = 0;
            float var10000 = var10;
            float var10001 = var12;
            if (var6 == 0) {
               if (!O(var10, var12, var4, var11)) {
                  return false;
               }

               var13 = e8;
               var15 = var6;
               if (var0 <= 1L) {
                  break label35;
               }

               if (var6 != 0) {
                  break label40;
               }

               var10000 = e8[1];
               var10001 = -0.92F;
            }

            if (!(var10000 > var10001)) {
               return false;
            }

            var13 = e8;
         }

         var15 = 1;
      }

      float var16;
      int var14 = (var16 = var13[var15] - 1.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
      if (var6 != 0) {
         return var14 != 0;
      } else {
         return (var14 < 0 );
      }
   }

   private static boolean w(long var0) {
      class_746 var3 = class_310.method_1551().field_1724;
      boolean var2 = false;
      class_746 var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      boolean var4 = var10000.method_7325();
      return var2 ? var4 : var4;
   }

   private static float l(int var0, SpotifyMove.Inner_n var1, int var2, boolean var3, short var4) {
      return (var3 ? 0.074F : 0.078F) * var1.height() * e().X.floatValue();
   }

   private static float w(SpotifyInstrumental.Inner_m var0, float var1, long var2) {
      long var4 = var2 ^ 30204893379220L;
      float var6 = (eH & 1) == 0 ? 1.0F : -1.0F;
      return var6
         * (float)Math.toRadians(
            (double)var1 * (0.33 + 0.67 * (double)dev.purxiy.features.spotify.SpotifyISO885912.hash(A(var0, var4) + b(8217, 7552702791810863367L ^ var2)))
         );
   }

   private static long A(SpotifyInstrumental.Inner_m var0, long var1) {
      return (long)var0.t.x * b(17107, 3304980833142802779L ^ var1) + (long)eH * b(4484, 6611632531814406671L ^ var1);
   }

   private static SpotifyMove.Inner_l d(class_638 var0, long var1, SpotifyMove.Inner_n var3, SpotifyInstrumental.Inner_m var4) {
      byte var51 = 0;
      float var58 = 0.0F;
      float var66 = 0.0F;
      float var59 = 0.0F;
      dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var60 = null;
      byte var61 = 0;
      float var63 = 0.0F;
      byte var69 = 0;
      float var70 = 0.0F;
      float var71 = 0.0F;
      long var5 = var1 ^ 29056330035075L;
      long var10001 = var1 ^ 36077685654482L;
      int var7 = (int)((var1 ^ 36077685654482L) >>> 48);
      int var8 = (int)((var1 ^ 36077685654482L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var1 ^ 71224648985234L;
      var10001 = var1 ^ 34060390910781L;
      int var12 = (int)((var1 ^ 34060390910781L) >>> 32);
      int var13 = (int)((var1 ^ 34060390910781L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var1 ^ 136291640914673L;
      long var17 = var1 ^ 100879522222086L;
      SpotifyInstrumental.Inner_n var23 = var4.t;
      long var24 = A(var4, var17);
      byte var26 = ((e().onlyOpenSky()) ? (byte)1 : (byte)0);
      float var27 = l(var12, var3, var13, true, (short)var14);
      float var28 = var3.em(var27, 80.0F);
      byte var22 = 0;
      class_243 var29 = new class_243(ec, D, eP);
      class_242 var30 = eN ? class_242.field_1348 : class_242.field_1347;
      SpotifyMove.Inner_l var31 = null;
      float var32 = Float.NEGATIVE_INFINITY;
      float var33 = 1.0F;
      int var34 = 0;
      int var35 = 0;

      SpotifyMove.Inner_l var64;
      label248: {
         label252: {
            label246: {
               label253: {
                  label244: {
                     label254: {
                        label242: {
                           float var10002;
                           label255: {
                              while (true) {
                                 if (var35 < ey.length) {
                                    byte var10000 = var22;
                                    if (var1 >= 1L) {
                                       if (var22 != 0) {
                                          break;
                                       }

                                       var10000 = 0;
                                    }

                                    int var36 = var10000;

                                    label235: {
                                       while (true) {
                                          if (var36 < ed.length) {
                                             float var37 = ed[var36] / var3.fx();
                                             var51 = var22;
                                             float var38 = ey[var35] / var3.fy();
                                             if (var1 < 1L) {
                                                break label235;
                                             }

                                             Vector3f var39 = new Vector3f(eI)
                                                .add(o.x * var37, o.y * var37, o.z * var37)
                                                .add(eD.x * var38, eD.y * var38, eD.z * var38)
                                                .normalize();
                                             SpotifyMove.Inner_l var40 = new SpotifyMove.Inner_l();
                                             var40.N = SpotifyMove.Inner_t.T;
                                             var40.l = (float)Math.toDegrees(Math.asin((double)class_3532.method_15363(var39.y, -1.0F, 1.0F)));
                                             var40.O = (float)Math.toDegrees(Math.atan2((double)(-var39.x), (double)var39.z));
                                             var40.u = w(var4, 2.5F, var10);
                                             var40.f = 80.0F;
                                             if (var22 != 0) {
                                                break;
                                             }

                                             label229: {
                                                label228: {
                                                   label259: {
                                                      label260: {
                                                         float var41 = Math.max(0.2F, var39.dot(eI));
                                                         byte var52 = var22;
                                                         if (var1 >= 0L) {
                                                            if (var22 == 0) {
                                                               label221: {
                                                                  label262: {
                                                                     var64 = var40;
                                                                     if (var1 >= 0L) {
                                                                        var40.G = var28 * (float)Math.pow((double)var41, 1.5);
                                                                        var40.i = var40.G;
                                                                        if (var26 == 0) {
                                                                           break label262;
                                                                        }

                                                                        var64 = var40;
                                                                     }

                                                                     float var54 = var64.l;
                                                                     if (var22 == 0) {
                                                                        if (var64.l < 5.0F) {
                                                                           break label259;
                                                                        }

                                                                        var64 = var40;
                                                                        if (var22 != 0) {
                                                                           break label221;
                                                                        }

                                                                        var54 = var40.O;
                                                                     }

                                                                     byte var56 = ((X(var54, var15, var40.l)) ? (byte)1 : (byte)0);
                                                                     if (var1 > 0L) {
                                                                        if (var56 != 0) {
                                                                           break label262;
                                                                        }

                                                                        var56 = var22;
                                                                     }

                                                                     if (var56 == 0) {
                                                                        break label259;
                                                                     }
                                                                  }

                                                                  var64 = var40;
                                                               }

                                                               SpotifyMove.Inner_l var21 = var64;
                                                               R(var5, var21, var23, var3);
                                                               if (var22 != 0) {
                                                                  break label260;
                                                               }
                                                            }

                                                            var52 = ((H(var23, var40, (short)var7, var8, var9, 0.0F, e_)) ? (byte)1 : (byte)0);
                                                         }

                                                         label199: {
                                                            if (var1 >= 0L) {
                                                               if (var52 != 0) {
                                                                  break label199;
                                                               }

                                                               var52 = var22;
                                                            }

                                                            if (var52 == 0) {
                                                               break label259;
                                                            }
                                                         }

                                                         var34++;
                                                      }

                                                      dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var42 = new dev.purxiy.features.spotify.SpotifyISO885912.Inner_u().set(e_);
                                                      float var43 = 1.0F;
                                                      float var44 = var23.c * var40.G / 2.0F * 0.8F;
                                                      int var45 = -1;

                                                      while (var45 <= 1) {
                                                         if (var22 != 0) {
                                                            break label228;
                                                         }

                                                         class_243 var46 = var29.method_1031(
                                                            (double)(T.x + v.x * var44 * (float)var45),
                                                            (double)(T.y + v.y * var44 * (float)var45),
                                                            (double)(T.z + v.z * var44 * (float)var45)
                                                         );
                                                         byte var57 = var22;
                                                         class_3965 var47 = var0.method_17742(
                                                            new class_3959(var29, var46, class_3960.field_23142, var30, class_3726.method_16194())
                                                         );
                                                         if (var1 >= 1L) {
                                                            if (var22 == 0) {
                                                               if (var47.method_17783() != class_240.field_1333) {
                                                                  var43 = Math.min(
                                                                     var43, (float)(var47.method_17784().method_1022(var29) / var46.method_1022(var29))
                                                                  );
                                                               }

                                                               var45++;
                                                            }

                                                            var57 = var22;
                                                         }

                                                         if (var57 != 0) {
                                                            break;
                                                         }
                                                      }

                                                      float var49 = (
                                                            dev.purxiy.features.spotify.SpotifyISO885912.hash(
                                                                  var24 * b(4722, 4270443409596418554L ^ var1)
                                                                     + (long)var36 * b(21156, 9007948137318238507L ^ var1)
                                                                     + (long)var35
                                                               )
                                                               - 0.5F
                                                         )
                                                         * 0.2F;
                                                      var58 = var49;
                                                      var66 = 0.25F * Math.max(0.0F, 8.0F - var40.l);
                                                      var10002 = 0.03F;
                                                      if (var1 < 1L) {
                                                         break label255;
                                                      }

                                                      label180: {
                                                         label265: {
                                                            label266: {
                                                               float var67 = var66 + 0.03F * Math.max(0.0F, var40.l - 40.0F);
                                                               if (var1 > 0L) {
                                                                  var59 = var49 - var67;
                                                                  if (var22 != 0) {
                                                                     break label180;
                                                                  }

                                                                  var49 = var59;
                                                                  var60 = var42;
                                                                  if (var1 < 1L) {
                                                                     break label266;
                                                                  }

                                                                  var58 = var42.E;
                                                                  var67 = 0.1F;
                                                               }

                                                               if (!(var58 < var67)) {
                                                                  break label265;
                                                               }

                                                               var60 = var42;
                                                            }

                                                            var59 = var60.b;
                                                            if (var22 != 0) {
                                                               break label180;
                                                            }

                                                            label168:
                                                            if (var60.b < 0.08F) {
                                                               var59 = var42.T;
                                                               if (var22 != 0) {
                                                                  break label180;
                                                               }

                                                               float var68 = -0.08F;
                                                               if (var1 >= 1L) {
                                                                  if (!(var42.T > -0.08F)) {
                                                                     break label168;
                                                                  }

                                                                  var59 = var49;
                                                                  var68 = 1.2F;
                                                               }

                                                               var49 = var59 - var68;
                                                            }
                                                         }

                                                         var59 = ev.score(var42, 1.0F, 1.0F, 1.0F, 1.0F, var43, var49);
                                                      }

                                                      float var50 = var59;
                                                      var61 = var22;
                                                      if (var1 <= 0L) {
                                                         break label229;
                                                      }

                                                      if (var22 != 0) {
                                                         break label228;
                                                      }

                                                      float var62 = var50;
                                                      if (var1 > 0L) {
                                                         if (!(var50 > var32)) {
                                                            break label259;
                                                         }

                                                         var32 = var50;
                                                         var31 = var40;
                                                         var62 = var43;
                                                      }

                                                      var33 = var62;
                                                      ev.last(var42.centerX(), var42.centerY());
                                                   }

                                                   var36++;
                                                }

                                                var61 = var22;
                                             }

                                             if (var61 == 0) {
                                                continue;
                                             }
                                          }

                                          if (var1 > 0L) {
                                             var35++;
                                          }
                                          break;
                                       }

                                       var51 = var22;
                                    }

                                    if (var51 == 0) {
                                       continue;
                                    }
                                 }

                                 i = var34;
                                 var63 = var32;
                                 if (var1 <= 1L) {
                                    break label254;
                                 }

                                 eS = var32;
                                 break;
                              }

                              var64 = var31;
                              var69 = var22;
                              if (var1 <= 1L) {
                                 break label242;
                              }

                              if (var22 == 0) {
                                 if (var31 == null && var26 != 0) {
                                    var58 = -Y;
                                    var66 = 1.0F;
                                    var10002 = var3.fy();
                                    break label255;
                                 }

                                 var64 = var31;
                              }

                              var69 = var22;
                              break label242;
                           }

                           var63 = var58 + (float)Math.toDegrees(Math.atan((double)(var66 / var10002)));
                           break label254;
                        }

                        if (var1 < 1L) {
                           break label246;
                        }

                        if (var69 != 0) {
                           break label253;
                        }

                        if (var64 == null) {
                           var31 = new SpotifyMove.Inner_l();
                           var31.N = SpotifyMove.Inner_t.T;
                           var31.O = es;
                           var31.l = -Y + 10.0F;
                           var31.f = 80.0F;
                           var31.G = var28;
                           var31.i = var28;
                        }
                        break label244;
                     }

                     float var48 = var63;
                     var31 = new SpotifyMove.Inner_l();
                     var31.N = SpotifyMove.Inner_t.T;
                     var31.O = es;
                     var31.l = class_3532.method_15363(var48 + 14.0F, 24.0F, 70.0F);
                     var31.u = w(var4, 2.5F, var10);
                     var31.f = 80.0F;
                     var31.G = var28 * 0.85F;
                     var31.i = var31.G;
                     var31.J = X(var31.O, var15, var31.l);
                  }

                  var64 = var31;
                  var70 = var27;
                  if (var22 != 0) {
                     break label252;
                  }

                  var31.n = var27;
                  var64 = var31;
               }

               var69 = var26;
            }

            if (var69 != 0) {
               var71 = 80.0F;
               break label248;
            }

            var70 = 80.0F * var33 - 2.0F;
         }

         var71 = class_3532.method_15363(var70, 8.0F, 80.0F);
      }

      var64.E = var71;
      var31.f = var31.E;
      var31.Q = true;
      var31.W = 0.25F;
      var31.R = u(var0, ec, D + 2.0, eP);
      return var31;
   }

   private static float l() {
      return (float)class_310.method_1551().field_1690.method_38521() * 16.0F;
   }

   private static boolean X(float var0, long var1, float var3) {
      class_638 var5;
      float var10000;
      label41: {
         var5 = class_310.method_1551().field_1687;
         boolean var4 = false;
         if (var5 != null) {
            var10000 = var3;
            if (var4) {
               break label41;
            }

            float var16;
            int var15 = (var16 = var3 - 3.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
            if (var1 <= 0L) {
               return var15 != 0;
            }

            if (var15 >= 0) {
               var10000 = var0;
               break label41;
            }
         }

         return false;
      }

      double var6 = Math.toRadians((double)var10000);
      double var8 = Math.toRadians((double)var3);
      double var10 = (double)Math.min(256.0F, l());
      class_243 var12 = new class_243(ec, D, eP);
      class_243 var13 = var12.method_1031(-Math.sin(var6) * Math.cos(var8) * var10, Math.sin(var8) * var10, Math.cos(var6) * Math.cos(var8) * var10);
      class_242 var14 = eN ? class_242.field_1348 : class_242.field_1347;
      return var5.method_17742(new class_3959(var12, var13, class_3960.field_23142, var14, class_3726.method_16194())).method_17783() == class_240.field_1333;
   }

   private static boolean F(SpotifyMove.Inner_n var0, long var1) {
      boolean var19 = false;
      long var3 = var1 ^ 111435117354822L;
      boolean var5 = false;
      float var22;
      int var10000 = (var22 = ea - ek - 0.25F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
      if (var1 >= 1L) {
         if (var10000 >= 0) {
            ek = ea;
            K = false;
            float[] var6 = new float[]{0.3F, 0.6F};
            int var7 = var6.length;
            int var8 = 0;

            while (var8 < var7) {
               float var9 = var6[var8];
               float[] var10 = new float[]{-0.45F, 0.0F, 0.45F};
               int var11 = var10.length;
               int var12 = 0;

               label58: {
                  while (true) {
                     if (var12 < var11) {
                        float var13 = var10[var12];
                        var19 = false;
                        if (var1 <= 1L) {
                           break label58;
                        }

                        float var14 = var13 / var0.fx();
                        float var15 = var9 / var0.fy();
                        if (false) {
                           break;
                        }

                        Vector3f var16 = new Vector3f(eI).add(o.x * var14, o.y * var14, o.z * var14).add(eD.x * var15, eD.y * var15, eD.z * var15).normalize();
                        boolean var20 = false;
                        float var17 = (float)Math.toDegrees(Math.asin((double)class_3532.method_15363(var16.y, -1.0F, 1.0F)));
                        float var18 = (float)Math.toDegrees(Math.atan2((double)(-var16.x), (double)var16.z));
                        if (var1 >= 1L) {
                           if (true) {
                              label48: {
                                 float var21 = var17;
                                 if (var1 > 1L) {
                                    if (!(var17 >= 5.0F)) {
                                       break label48;
                                    }

                                    var21 = var18;
                                 }

                                 if (X(var21, var3, var17)) {
                                    K = true;
                                    return true;
                                 }
                              }

                              var12++;
                           }

                           var20 = false;
                        }

                        if (!var20) {
                           continue;
                        }
                     }

                     if (var1 > 0L) {
                        var8++;
                     }
                     break;
                  }

                  var19 = false;
               }

               if (var19) {
                  break;
               }
            }

            return false;
         }

         var10000 = ((K) ? 1 : 0);
      }

      return var10000 != 0;
   }

   private static float u(class_638 var0, double var1, double var3, double var5) {
      int var7 = var0.method_22339(class_2338.method_49637(var1, var3 + 0.5, var5));
      return 1.0F - class_3532.method_15363((float)var7 / 15.0F, 0.0F, 1.0F);
   }

   private static void t(class_310 var0, class_638 var1, class_746 var2, SpotifyMove.Inner_n var3, SpotifyInstrumental.Inner_m var4, long var5, List var7) {
      SpotifyInstrumental.Inner_m var14 = null;
      long var8 = var5 ^ 65614082121449L;
      E(var0, var1, var2, var3, var8);
      Iterator var11 = var7.iterator();
      boolean var10 = false;

      while (true) {
         label52:
         while (true) {
            boolean var10000 = var11.hasNext();

            SpotifyInstrumental.Inner_m var12;
            while (true) {
               if (!var10000) {
                  break label52;
               }

               label58: {
                  var12 = (SpotifyInstrumental.Inner_m)var11.next();
                  Object var13 = var12;
                  if (!var10) {
                     if (var12 == var4) {
                        continue label52;
                     }

                     var14 = var12;
                     if (var10) {
                        break label58;
                     }

                     var13 = var12.Z;
                  }

                  if (var13 == null) {
                     continue label52;
                  }

                  var14 = (SpotifyInstrumental.Inner_m)(Object)var12.Z;
               }

               var10000 = ((SpotifyMove.Inner_l)(Object)var14).P;
               if (var5 > 0L) {
                  if (((SpotifyMove.Inner_l)(Object)var14).P) {
                     break;
                  }

                  var10000 = var10;
               }

               if (var5 > 1L) {
                  if (!var10000) {
                     continue label52;
                  }
                  break;
               }
            }

            ev.written(((SpotifyMove.Inner_l)var12.Z).U, var12.leaving() ? 0.3F : Math.max(0.3F, var12.j));
            if (var10) {
               break;
            }
         }

         if (var5 > 0L) {
            return;
         }
      }
   }

   private static void E(class_310 var0, class_638 var1, class_746 var2, SpotifyMove.Inner_n var3, long var4) {
      long var10001 = var4 ^ 25076325576239L;
      int var6 = (int)((var4 ^ 25076325576239L) >>> 32);
      int var7 = (int)((var4 ^ 25076325576239L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      var10001 = var4 ^ 74726486572744L;
      int var9 = (int)((var4 ^ 74726486572744L) >>> 32);
      int var10 = (int)((var4 ^ 74726486572744L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var4 ^ 39836087536241L;
      ev.clear();
      boolean var18 = false;
      class_310 var10000 = var0;
      if (!var18) {
         ef = k(var0, var1, var12, var2);
         label19:
         if (ef != null) {
            boolean var19 = l(var6, (short)var7, var8, ef, e_);
            if (!var18) {
               if (!var19) {
                  break label19;
               }

               var19 = e_.onScreen();
            }

            if (var19) {
               ev.obstacle(e_.b - 0.03F, e_.E - 0.03F, e_.T + 0.03F, e_.G + 0.03F, 3.0F);
            }
         }

         var10000 = var0;
      }

      class_310 var17 = var10000;
      k(var9, var17, var10, var1, (char)var11, var2, var3);
   }

   private static void k(int var0, class_310 var1, int var2, class_638 var3, char var4, class_746 var5, SpotifyMove.Inner_n var6) {
      dev.purxiy.features.spotify.SpotifyISO885912 var47 = null;
      float var56 = 0.0F;
      class_1297 var52 = null;
      class_1309 var53 = null;
      long var7 = (long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var9 = var7 ^ 20444346245045L;
      long var10001 = var7 ^ 93699356070119L;
      int var11 = (int)((var7 ^ 93699356070119L) >>> 32);
      int var12 = (int)((var7 ^ 93699356070119L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = (var7 ^ 130149147745185L) >>> 32;
      int var16 = (int)((var7 ^ 130149147745185L) << 32 >>> 32);
      dev.purxiy.features.spotify.SpotifyISO885912 var20 = ev;
      byte var19 = 0;
      float var21 = 14.0F * var6.guiX();
      float var22 = 14.0F * var6.guiY();
      var20.obstacle(-var21, -var22, var21, var22, 1.5F);
      float var23 = 91.0F * var6.guiX();
      var20.obstacle(-var23, -1.0F, var23, -1.0F + 56.0F * var6.guiY(), 1.4F);
      int var24 = ((BossHealthOverlayAccessor)(Object)var1.field_1705.method_1740()).purxiy$events().size();
      if (var24 > 0) {
         var20.obstacle(
            -var23 - 10.0F * var6.guiX(),
            1.0F - (float)(a(25612, 1831002674501234046L ^ var7) + a(19403, 6221128014589199029L ^ var7) * Math.min(var24, 4)) * var6.guiY(),
            var23 + 10.0F * var6.guiX(),
            1.0F,
            0.9F
         );
      }

      class_266 var25 = var3.method_8428().method_1189(class_8646.field_45157);
      if (var25 != null) {
         int var26 = Math.min(a(16527, 2207563596480449010L ^ var7), var3.method_8428().method_1184(var25).size()) + 1;
         float var27 = (float)(var26 * a(28369, 7454920597158995882L ^ var7)) * var6.guiY();
         var20.obstacle(1.0F - 130.0F * var6.guiX(), -var27 / 2.0F - 10.0F * var6.guiY(), 1.0F, var27 / 2.0F + 10.0F * var6.guiY(), 0.9F);
      }

      label237: {
         int var10000 = ((Z) ? 1 : 0);
         if (var19 == 0) {
            label234: {
               if (!Z) {
                  label230: {
                     label229: {
                        float var10002;
                        float var10003;
                        float var10004;
                        label244: {
                           boolean var37 = var5.method_6068() == class_1306.field_6183;
                           float var39 = var37 ? 0.28F : -1.0F;
                           float var28 = var37 ? 1.0F : -0.28F;
                           if (var0 >= 0) {
                              var47 = var20;
                              var56 = var39;
                              var10002 = -1.0F;
                              var10003 = var28;
                              var10004 = -0.2F;
                              if (var19 != 0) {
                                 break label244;
                              }

                              var20.obstacle(var39, -1.0F, var28, -0.2F, 2.0F);
                           }

                           var10000 = ((var5.method_6079().method_7960()) ? 1 : 0);
                           if (var4 < 0) {
                              break label230;
                           }

                           if (var10000 != 0) {
                              break label229;
                           }

                           var47 = var20;
                           var56 = -var28;
                           var10002 = -1.0F;
                           var10003 = -var39;
                           var10004 = -0.3F;
                        }

                        var47.obstacle(var56, var10002, var10003, var10004, 0.6F);
                     }

                     var10000 = var19;
                  }

                  if (var0 < 0) {
                     break label234;
                  }

                  if (var10000 == 0) {
                     break label237;
                  }
               }

               var10000 = var11;
            }

            var10000 = ((l(var10000, (short)var12, var13, var5, e_)) ? 1 : 0);
         }

         if ((var10000) != 0) {
            var20.obstacle(e_.b, e_.E, e_.T, e_.G, 2.0F);
         }
      }

      dev.purxiy.gfx.GfxPurxiyHUD var38 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth var40 = var38.hudCanvas();
      float var41 = Math.max(1.0F, var40.width());
      float var29 = Math.max(1.0F, var40.height());
      List var30 = dev.purxiy.hud.HudHelper_P.elements();
      Iterator var31 = var30.iterator();

      label211:
      while (true) {
         int var49 = ((var31.hasNext()) ? 1 : 0);

         while (var49 != 0) {
            dev.purxiy.hud.HudElement var32 = (dev.purxiy.hud.HudElement)var31.next();
            dev.purxiy.hud.HudElement var50 = var32;
            byte var57 = var19;
            if (var0 > 0) {
               if (var19 == 0) {
                  var49 = ((var32.onScreen()) ? 1 : 0);
                  if (var2 < 0) {
                     continue;
                  }

                  if (var49 == 0) {
                     continue label211;
                  }

                  var50 = var32;
               }

               var57 = var19;
            }

            if (var57 == 0) {
               label247: {
                  float var60;
                  var49 = (var60 = var50.screenWidth() - 0.0F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
                  if (var0 > 0) {
                     if (var49 > 0) {
                        break label247;
                     }

                     var49 = var19;
                  }

                  if (var0 < 0) {
                     continue;
                  }

                  if (var49 == 0) {
                     continue label211;
                  }
               }

               var50 = var32;
            }

            float var33 = var50.screenX() / var41 * 2.0F - 1.0F;
            float var34 = (var32.screenX() + var32.screenWidth()) / var41 * 2.0F - 1.0F;
            float var35 = 1.0F - var32.screenY() / var29 * 2.0F;
            float var36 = 1.0F - (var32.screenY() + var32.screenHeight()) / var29 * 2.0F;
            var20.obstacle(var33, var36, var34, var35, 1.2F);
            if (var19 != 0) {
               break;
            }
            continue label211;
         }

         if (var2 >= 0) {
            class_238 var42 = new class_238(ec - 14.0, D - 14.0, eP - 14.0, ec + 14.0, D + 14.0, eP + 14.0);
            int var43 = 0;
            Iterator var44 = var3.method_8333((class_1297)null, var42, var3x -> {
               long var4x = var14 << 32 | (long)var16 << 32 >>> 32;
               boolean var6x = false;
               return var3x instanceof class_1657 || var3x instanceof class_1569;
            }).iterator();

            while (true) {
               label178:
               while (true) {
                  int var51 = ((var44.hasNext()) ? 1 : 0);

                  class_1297 var45;
                  while (true) {
                     while (true) {
                        if (var51 == 0) {
                           break label178;
                        }

                        var45 = (class_1297)var44.next();
                        var52 = var45;
                        byte var58 = var19;
                        if (var0 > 0) {
                           if (var19 == 0) {
                              if (var45 == var5) {
                                 continue label178;
                              }

                              var52 = var45;
                           }

                           var58 = var19;
                        }

                        if (var0 > 0) {
                           if (var58 == 0) {
                              if (var52 == ef) {
                                 continue label178;
                              }

                              var52 = var45;
                           }

                           var58 = var19;
                        }

                        if (var58 != 0) {
                           break;
                        }

                        var51 = ((var52 instanceof class_1309) ? 1 : 0);
                        if (var4 >= 0) {
                           if (var51 == 0) {
                              continue label178;
                           }

                           var52 = var45;
                           break;
                        }
                     }

                     class_1309 var46 = (class_1309)var52;
                     var53 = var46;
                     if (var19 != 0) {
                        break;
                     }

                     label252: {
                        var51 = ((X(var46, var5, var3, var9)) ? 1 : 0);
                        if (var4 >= 0) {
                           if (var51 != 0) {
                              break label252;
                           }

                           var51 = var19;
                        }

                        if (var2 < 0) {
                           continue;
                        }

                        if (var51 == 0) {
                           continue label178;
                        }
                     }

                     var53 = (class_1309)var45;
                     break;
                  }

                  label149: {
                     label253: {
                        dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var17 = e_;
                        Object var18 = var53;
                        var51 = var11;
                        int var59 = var12;
                        if (var0 >= 0) {
                           var51 = ((l(var11, (short)var12, var13, (class_1297)var18, var17)) ? 1 : 0);
                           if (var19 == 0) {
                              if (var51 == 0) {
                                 break label253;
                              }

                              var51 = ((e_.onScreen()) ? 1 : 0);
                           }

                           var59 = var19;
                        }

                        label140: {
                           label254: {
                              if (var59 == 0) {
                                 if (var51 == 0) {
                                    break label253;
                                 }

                                 var20.obstacle(e_.b, e_.E, e_.T, e_.G, 0.8F);
                                 var51 = var19;
                                 if (var2 <= 0) {
                                    break label140;
                                 }

                                 if (var19 != 0) {
                                    break label254;
                                 }

                                 var51 = ((dev.purxiy.loader.fabric.bridge.MixinListener_U.bounds(var45, R)) ? 1 : 0);
                              }

                              if (var51 != 0) {
                                 var20.obstacle(R[0] * 2.0F - 1.0F, 1.0F - R[3] * 2.0F, R[2] * 2.0F - 1.0F, 1.0F - R[1] * 2.0F, 0.4F);
                              }

                              var43++;
                           }

                           var51 = var43;
                        }

                        if (var4 < 0) {
                           break label149;
                        }

                        if (var51 >= a(17898, 4568204938728279184L ^ var7)) {
                           var51 = var19;
                           if (var2 < 0) {
                              break label149;
                           }

                           if (var19 == 0) {
                              break;
                           }
                        }
                     }

                     var51 = var19;
                  }

                  if (var51 != 0) {
                     break;
                  }
               }

               if (var2 >= 0) {
                  return;
               }
            }
         }
      }
   }

   @Nullable
   private static class_1309 k(class_310 var0, class_638 var1, long var2, class_746 var4) {
      float var22 = 0.0F;
      float var30 = 0.0F;
      float var23 = 0.0F;
      float var31 = 0.0F;
      class_1297 var27 = null;
      Object var28 = null;
      long var5 = var2 ^ 129010139523852L;
      long var7 = var2 ^ 35412824996733L;
      boolean var9 = false;
      if (eY) {
         return r(var1, var7, var4);
      } else {
         class_1309 var10 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(dev.purxiy.loader.fabric.module.ModuleHelper_M.l.AURA);
         if (X(var10, var4, var1, var5)) {
            return var10;
         } else {
            class_1309 var11 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(dev.purxiy.loader.fabric.module.ModuleHelper_M.l.MACE);
            if (X(var11, var4, var1, var5)) {
               return var11;
            } else {
               class_1309 var12 = dev.purxiy.loader.fabric.module.ModuleHelper_M.current(dev.purxiy.loader.fabric.module.ModuleHelper_M.l.LANCE);
               if (X(var12, var4, var1, var5)) {
                  return var12;
               } else {
                  class_1309 var13 = dev.purxiy.loader.fabric.bridge.MixinListener_W.target();
                  if (X(var13, var4, var1, var5) && dev.purxiy.gfx.GfxPurxiyHUD.get().time() - dev.purxiy.loader.fabric.bridge.MixinListener_W.fightAt() < 6.0F) {
                     return var13;
                  } else {
                     int var10000;
                     boolean var10001;
                     label205: {
                        label204: {
                           label203: {
                              label202: {
                                 class_1282 var14 = var4.method_6081();
                                 if (var14 != null) {
                                    class_1297 var16 = var14.method_5529();
                                    var10000 = ((var16 instanceof class_1309) ? 1 : 0);
                                    var10001 = false;
                                    if (var2 < 1L) {
                                       break label205;
                                    }

                                    if (false) {
                                       break label204;
                                    }

                                    label199:
                                    if (var10000 != 0) {
                                       class_1309 var15 = (class_1309)var16;
                                       class_1309 var21 = var15;
                                       var10001 = false;
                                       if (var2 >= 1L) {
                                          if (true) {
                                             if (var15 == var4) {
                                                break label199;
                                             }

                                             var21 = var15;
                                          }

                                          var10001 = false;
                                       }

                                       if (!var10001) {
                                          if (var21 == t) {
                                             var22 = ea;
                                             var30 = l;
                                             if (var2 <= 1L) {
                                                break label203;
                                             }

                                             var23 = ea - l;
                                             var31 = 0.5F;
                                             if (var2 <= 0L) {
                                                break label202;
                                             }

                                             if (!(var23 > 0.5F)) {
                                                break label199;
                                             }
                                          }

                                          var21 = var15;
                                       }

                                       t = var21;
                                       l = ea;
                                    }
                                 }

                                 var23 = ea;
                                 var31 = eU;
                              }

                              var22 = var23 - var31;
                              var30 = 6.0F;
                           }

                           float var35;
                           var10000 = (var35 = var22 - var30) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
                        }

                        var10001 = false;
                     }

                     label173: {
                        label218: {
                           if (var2 >= 1L) {
                              if (!var10001) {
                                 if (var10000 >= 0) {
                                    break label218;
                                 }

                                 var10000 = ((X(el, var4, var1, var5)) ? 1 : 0);
                              }

                              var10001 = false;
                           }

                           if (var10001) {
                              break label173;
                           }

                           if (var10000 != 0) {
                              var10000 = 1;
                              break label173;
                           }
                        }

                        var10000 = 0;
                     }

                     int var19;
                     label160: {
                        label219: {
                           var19 = var10000;
                           float var36;
                           var10000 = (var36 = ea - l - 6.0F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
                           var10001 = false;
                           if (var2 > 1L) {
                              if (true) {
                                 if (var10000 >= 0) {
                                    break label219;
                                 }

                                 var10000 = ((X(t, var4, var1, var5)) ? 1 : 0);
                              }

                              var10001 = false;
                           }

                           if (var10001) {
                              break label160;
                           }

                           if (var10000 != 0) {
                              var10000 = 1;
                              break label160;
                           }
                        }

                        var10000 = 0;
                     }

                     label146: {
                        int var20 = var10000;
                        if (var19 != 0) {
                           var10000 = var20;
                           var10001 = false;
                           if (var2 > 1L) {
                              if (true) {
                                 if (var20 == 0) {
                                    return el;
                                 }

                                 float var37;
                                 var10000 = (var37 = eU - l) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                              }

                              var10001 = false;
                           }

                           if (var10001) {
                              break label146;
                           }

                           if (var10000 >= 0) {
                              return el;
                           }
                        }

                        var10000 = var20;
                     }

                     if (var10000 != 0) {
                        return t;
                     } else {
                        class_1297 var17;
                        class_1309 var18;
                        label129: {
                           label240: {
                              label223: {
                                 label224: {
                                    var17 = var0.field_1692;
                                    boolean var26 = false;
                                    if (var2 >= 0L) {
                                       if (false) {
                                          return null;
                                       }

                                       var27 = var17;
                                       if (var2 < 1L) {
                                          break label224;
                                       }

                                       var26 = var17 instanceof class_1309;
                                    }

                                    if (!var26) {
                                       break label223;
                                    }

                                    var27 = var17;
                                 }

                                 var18 = (class_1309)var27;
                                 if ((var18 instanceof class_1657 || var18 instanceof class_1569) && X(var18, var4, var1, var5)) {
                                    var28 = var18;
                                    var10001 = false;
                                    if (var2 <= 0L) {
                                       break label129;
                                    }

                                    if (false) {
                                       break label240;
                                    }

                                    if ((double)var18.method_5739(var4) <= 6.0) {
                                       var28 = var17;
                                       break label240;
                                    }
                                 }
                              }

                              y = null;
                              return null;
                           }

                           var10001 = false;
                        }

                        if (!var10001) {
                           if (var28 == y) {
                              return ea - eA >= 0.35F ? var18 : null;
                           }

                           var28 = var17;
                        }

                        y = (class_1297)var28;
                        eA = ea;
                        return ea - eA >= 0.35F ? var18 : null;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean X(@Nullable class_1309 var0, class_746 var1, class_638 var2, long var3) {
      boolean var5 = false;
      class_1309 var10000 = var0;
      boolean var10001 = false;
      if (var3 >= 0L) {
         if (true) {
            if (var0 == null) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var3 >= 1L) {
         if (!var10001) {
            if (var10000 == var1) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var3 > 1L) {
         if (!var10001) {
            if (!var10000.method_5805()) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var3 > 0L) {
         if (!var10001) {
            if (var10000.method_31481()) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var3 > 1L) {
         if (!var10001) {
            if (var10000.method_73183() != var2) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var3 >= 0L) {
         if (!var10001) {
            if (var10000.method_5756(var1)) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 instanceof class_1531) {
            return false;
         }

         var10000 = var0;
      }

      return var10000.method_5649(ec, D, eP) < 400.0;
   }
   @Nullable
   private static class_1309 r(class_638 var0, long var1, class_746 var3) {
      long var4 = var1 ^ 93873813803121L;
      class_1309 var7 = null;
      double var8 = 576.0;
      byte var6 = 0;
      Iterator var10 = var0.method_18112().iterator();

      label87:
      while (true) {
         Object var10000;
         if (var10.hasNext()) {
            var10000 = (class_1297)var10.next();
         } else {
            var10000 = var7;
            if (var1 > 1L) {
               return var7;
            }
         }

         do {
            label89: {
               Object var11 = var10000;
               var10000 = var11;
               if (var6 == 0) {
                  boolean var16 = var11 instanceof class_1309;
                  if (var1 < 1L) {
                     if (!var16) {
                        continue label87;
                     }
                     break label89;
                  }

                  if (!var16) {
                     if (var6 == 0) {
                        continue label87;
                     }
                     break label89;
                  }

                  var10000 = var11;
               }

               class_1309 var12 = (class_1309)var10000;
               var10000 = var12;
               if (var6 == 0) {
                  boolean var18 = X(var12, var3, var0, var4);
                  if (var1 < 1L) {
                     if (!var18) {
                        continue label87;
                     }
                     break label89;
                  }

                  if (!var18) {
                     if (var6 == 0) {
                        continue label87;
                     }
                     break label89;
                  }

                  var10000 = var12;
               }

               double var13 = ((class_1297)var10000).method_5858(var3);
               byte var19 = var6;
               if (var1 > 1L) {
                  if (var6 == 0) {
                     double var21;
                     int var20 = (var21 = var13 - var8) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
                     if (var1 >= 0L) {
                        if (var20 < 0) {
                           var8 = var13;
                           var7 = var12;
                        }

                        var20 = var6;
                     }

                     if (var20 == 0) {
                        continue label87;
                     }
                  } else {
                     var7 = var12;
                     if (var6 == 0) {
                        continue label87;
                     }
                  }
               } else {
                  if (var1 >= 0L) {
                     if (var6 < 0) {
                        var8 = var13;
                        var7 = var12;
                     }

                     var19 = var6;
                  }

                  if (var19 == 0) {
                     continue label87;
                  }
               }
            }

            var10000 = var7;
         } while (var1 <= 1L);

         return var7;
      }
   }

   private static float E() {
      return class_310.method_1551().method_61966().method_60637(true);
   }
   private static boolean l(int var0, short var1, int var2, class_1297 var3, dev.purxiy.features.spotify.SpotifyISO885912.Inner_u var4) {
      long var5 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var7 = var5 ^ 137554382643757L;
      float var10 = E();
      class_238 var11 = var3.method_5829();
      double var12 = class_3532.method_16436((double)var10, var3.field_6014, var3.method_23317()) - var3.method_23317();
      double var14 = class_3532.method_16436((double)var10, var3.field_6036, var3.method_23318()) - var3.method_23318();
      boolean var9 = false;
      double var16 = class_3532.method_16436((double)var10, var3.field_5969, var3.method_23321()) - var3.method_23321();
      var4.empty();
      int var18 = 0;

      int var10000;
      while (true) {
         double var25;
         if (var18 < a(19341, 5064254865988096538L ^ var5)) {
            var10000 = var18;
            if (var1 <= 0) {
               if (var9) {
                  break;
               }

               var10000 = var18 & 1;
            }

            var25 = var10000 == 0 ? var11.field_1323 : var11.field_1320;
         } else {
            if (var1 <= 0) {
               var10000 = ((var4.valid()) ? 1 : 0);
               break;
            }

            var25 = var11.field_1320;
         }

         while (true) {
            double var19 = var25 + var12;
            double var21 = ((var18 & 2) == 0 ? var11.field_1322 : var11.field_1325) + var14;
            double var23 = ((var18 & 4) == 0 ? var11.field_1321 : var11.field_1324) + var16;
            boolean var26 = var9;
            if (var0 >= 0) {
               if (!var9) {
                  var26 = O((float)(var19 - ec), (float)(var21 - D), var7, (float)(var23 - eP));
                  if (var2 < 0) {
                     return var26;
                  }

                  if (!var26) {
                     return false;
                  }

                  var4.add(e8[0], e8[1]);
                  var18++;
               }

               var26 = var9;
            }

            if (!var26) {
               break;
            }

            if (var1 <= 0) {
               return var4.valid();
            }

            var25 = var11.field_1320;
         }
      }

      return var10000 != 0;
   }

   private static boolean O(float var0, float var1, long var2, float var4) {
      eO.set(var0, var1, var4, 1.0F);
      boolean var5 = false;
      eJ.transform(eO);
      int var10000 = ((var5) ? 1 : 0);
      if (var2 > 1L) {
         if (!var5) {
            float var7;
            var10000 = (var7 = eO.w - 0.05F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
            if (var2 < 1L) {
               return var10000 != 0;
            }

            if (var10000 <= 0) {
               return false;
            }

            e8[0] = eO.x / eO.w;
            e8[1] = eO.y / eO.w;
         }

         var10000 = 1;
      }

      return var10000 != 0;
   }

   private static String c(long var0) {
      boolean var2 = false;
      StringBuilder var10000 = null;
      String var7;
      if (eb) {
         var7 = "on";
      } else {
         int var8 = -654170370 - -((char)-31527);
         int var10 = 654170370 - 27376;
         int var14 = (int)var0;
         var7 = "off";
      }

      var10000 = new StringBuilder(var7);
      StringBuilder var3 = var10000;

      for (SpotifyHelper_GY.Inner_h var5 : eE.h) {
         SpotifyMove.Inner_l var6 = (SpotifyMove.Inner_l)var5.Y;
         Locale var10001 = Locale.ROOT;
         int var9 = -654170370 - -((char)-31533);
         int var11 = -654170370 - -((char)-20449);
         int var15 = (int)var0;
         short var12 = 17898;
         long var16 = 4568288069903444587L ^ var0;
         Object[] var13 = new Object[]{
            var5.W.x,
            var5.g,
            var5.M < 0 ? "L" : "R",
            var6 == null ? -1.0 : Math.sqrt((var6.H - ec) * (var6.H - ec) + (var6.y - eP) * (var6.y - eP)),
            var6 == null ? -1.0F : var6.T,
            var6 == null ? 0.0F : var6.G,
            null,
            null,
            null,
            null,
            null,
            null
         };
         short var10005 = 2195;
         long var10006 = 8121480491339654932L ^ var0;
         var13[6] = var6 == null ? 0.0F : var6.U.b;
         var10005 = 10204;
         var10006 = 6265013409007306832L ^ var0;
         var13[7] = var6 == null ? 0.0F : var6.U.E;
         var10005 = 19341;
         var10006 = 5064256255283717126L ^ var0;
         var13[8] = var6 == null ? 0.0F : var6.U.T;
         var10005 = 28369;
         var10006 = 7454976025924845905L ^ var0;
         var13[9] = var6 == null ? 0.0F : var6.U.G;
         var10005 = 4265;
         var10006 = 6911461920608796458L ^ var0;
         var13[10] = var6 != null && !var6.s ? a(-654170370 - -((char)-31532), 654170370 - 23888, (int)var0) : "";
         var10005 = 32414;
         var10006 = 6652087420515799322L ^ var0;
         var13[11] = var5.leaving() ? a(-654170370 - -((char)-31530), 654170370 - (char)-19811, (int)var0) : "";
         var3.append(String.format(var10001, " [#%d.%d %s %.1f blocks (written %.1f) em %.2f box %.2f,%.2f..%.2f,%.2f%s%s]", var13));
      }

      return var3.toString();
   }

   public static void dev(String[] var0) {
      long var1 = 97277540980743L;
      long var3 = var1 ^ 89610595819374L;
      String var10000;
      if (var0.length > 1) {
         var10000 = "\u00bc\u00f8\u00cc3f";
      } else {
         int var13 = -826658490 + -15496;
         var10000 = "log";
      }

      String var5 = var10000;
      switch (var5) {
         case "move":
            g = true;
            break;
         case "candidates":
            eq = true;
            break;
         case "subject":
            eY = var0.length > 2 && Boolean.parseBoolean("\u008f\u0087vM");
            break;
         case "freeze":
            e7 = var0.length > 2 && Boolean.parseBoolean("\u008f\u0087vM");
            break;
         case "timing":
            p = var0.length < 3 || Boolean.parseBoolean("\u008f\u0087vM");
            break;
         default:
            StringBuilder var7 = new StringBuilder();

            for (SpotifyInstrumental.Inner_m var9 : F.X) {
               SpotifyMove.Inner_l var10 = (SpotifyMove.Inner_l)var9.Z;
               if (var10 == null) {
                  var10000 = "-";
               } else if (var10.X) {
                  int var15 = -826658490 + -15521;
                  int var22 = -826658490 + -((char)-30108);
                  int var32 = (int)var1;
                  var10000 = "spelled word by word";
               } else {
                  switch (var10.N) {
                     case j:
                        int var24 = -826658490 + -15517;
                        int var34 = 826658490 + 26927;
                        int var42 = (int)var1;
                        var10000 = String.format(
                           Locale.ROOT,
                           "standing at %.1f %.2f %.1f (%.1f blocks, side %d)",
                           var10.H,
                           var10.j,
                           var10.y,
                           Math.sqrt((var10.H - ec) * (var10.H - ec) + (var10.y - eP) * (var10.y - eP)),
                           var10.V
                        );
                        break;
                     case T:
                        int var23 = -826658490 + -15523;
                        int var33 = 826658490 + 27401;
                        int var41 = (int)var1;
                        var10000 = String.format(Locale.ROOT, "sky at %.0f/%.0f (%.0f blocks)", var10.O, var10.l, var10.f);
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               }

               String var11 = var10000;
               Locale var25 = Locale.ROOT;
               int var35 = -826658490 + -15516;
               int var43 = -826658490 + -27046;
               Object[] var44 = new Object[]{var9.t.k, var9.t.x, var9.g, null, null, null, null, null, null, null, null, null};
               String var48;
               if (var9.leaving()) {
                  var48 = " leaving";
               } else {
                  var48 = "";
               }

               var44[3] = var48;
               if (var9.U) {
                  int var49 = -826658490 + -15504;
                  int var57 = -826658490 + -19263;
                  int var62 = (int)var1;
                  var48 = " ghost";
               } else {
                  var48 = "";
               }

               var44[4] = var48;
               var44[5] = var11;
               var44[6] = var10 == null ? 0.0F : var10.G;
               var44[7] = var10 == null ? 0.0F : var10.i;
               var44[8] = var10 == null ? 0.0F : var10.U.b;
               var44[9] = var10 == null ? 0.0F : var10.U.E;
               var44[10] = var10 == null ? 0.0F : var10.U.T;
               var44[11] = var10 == null ? 0.0F : var10.U.G;
               var7.append(String.format(var25, " [%s #%d rank %d%s%s %s em %.2f/%.2f box %.2f,%.2f..%.2f,%.2f]", var44));
            }

            class_1309 var12 = ef;
            Logger var16 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            Locale var26 = Locale.ROOT;
            int var36 = -826658490 + -15497;
            int var45 = 826658490 + (char)-29842;
            int var47 = (int)var1;
            Object[] var46 = new Object[]{var7, c(var3), eH, L, i, eS, null, null, null, null};
            String var52;
            if (var12 == null) {
               int var51 = -826658490 + -15519;
               int var58 = -826658490 + -((char)-30367);
               int var63 = (int)var1;
               var52 = "none";
            } else {
               var52 = var12.method_5864().method_35050();
            }

            var46[6] = var52;
            var46[7] = ev.obstacleCount();
            if (eg) {
               int var53 = -826658490 + -15499;
               int var59 = -826658490 + -21912;
               int var64 = (int)var1;
               var52 = "in the sky";
            } else if (en) {
               int var55 = -826658490 + -15524;
               int var60 = -826658490 + -((char)-30916);
               int var65 = (int)var1;
               var52 = "on the ground";
            } else {
               int var56 = -826658490 + -15502;
               int var61 = -826658490 + -19844;
               int var66 = (int)var1;
               var52 = "in the air (nothing new stands)";
            }

            var46[8] = var52;
            var46[9] = eC;
            var16.info(
               String.format(
                  var26,
                  "Spotify dev: world lyrics%s, words %s, written %d, last place %.3f ms from %d candidates (score %.2f), subject %s, %d obstacles, %s, cpu %.3f ms",
                  var46
               )
            );
      }
   }

   static void attacked(class_1657 var0, class_1297 var1) {
      if (var0 == class_310.method_1551().field_1724 && var1 instanceof class_1309 var2) {
         el = var2;
         eU = ea;
      }
   }

   static void closeOwned() {
      el = null;
      t = null;
      eQ = false;
   }
   static {
      String[] var19 = new String[32];
      int var17 = 0;
      String var16 = "Í\u000b)+\u0095sA$ÅRlZ»\u001e¦ç\u0082G\u009b1¨\u001d¤ \u0084á\u0096n\u0087ûÔ`g\u0086ë¹ÐÍÏ\u0004òßÆo\n&\\$\u001f\u009f«àÜ(\u0088\u0002\u0013ò.\u0006\u0081¤§\u0083áûRÂ0þb~ÞØ| ^g\u0007ÿY×&8\u000f¡#\u009a»¶¦µ\u0018¾¬\u0087I5\u0014¡q\u0013´q\u008e\u0004¥\u0085KÊ\u0004ÔX\u001eq\u0014Þø\u0091\u0090k\u001f^îï¤\u008b\u008eäí%\b·×á\u0095>Å\u008a\u008b\u008f,F2\u000f\\IS\u0087ÅÅ\u007fCynw*ù\u0099Ó \u009f¡\u0093g\u009cä,Zö&Û\u00ad\u0094ODC£\u008c\u009a\u0099ìöîÐØsúØ\f\"»\u007fËÛÌUè\n\bÖ;©zvâ®\u009b\u0082\u009dÀ×\u008fíä6òO-êªLí=z\u0001û\u0016pWiÿ\u0015ÒÓä\u00040z¶;VÈIªÖ\u001ef÷©\byh1\u0084\u0090.nXWñ\u009bÈI\"\u0095uJxÌaåd_W»\u001cM¸\u0015&J\u0018Í-æÇmy½\u008b´\t$~ÿ¾¼Ýì\b\u008b\u000e6z=\u0084¤7Jq\u0006*.+µ\u001c}Ýt\u0007ÙÖQÈQ#\u0011Ú\u001d§û»{\u0099\u0004\u000f\u0001ñ1o×£ó¡=\u0004`¸ÔÚ\u000b\rÝõ\u008d»£\u0081N\u000byU\u0017\u0087\u0093NF,p\u0007\u001e+\u0082\u009bõJe¨z¡#\u009d¦ \u0081\u0004ù\u009e\u0006Ê²¤\u0092Ûw\n\u0096 2\u0090]Z¸â#O\n\u009d\u0003àÔ*\u009fÖ\u008bIÊ\u0006íb\u0018üQ5\fhñ¬\u009c6- 8y¼ùH\u0007¡\u0006yì\u0098P\u0018\u0006\u000e×\u0006XoÉ\u0004\"ë¯Á\u0006\u0095(Ì|sðwóï\u001ajTX\u0001e©ß6ô×&N\u0003oÔÛ\u0095îÕÈ\u00824!8Z«±ÅB8ç\u0084Oo¢Q`Oú¥6ªHâWH\u0080÷³Kâ\ta\u0086È\u0006ÍÐ\u008f/Ø\t\u0084\u0081¬ó\u0014P@\u0019]3(cl\u008f5¶\u001b'rés\u0005@ÑÙ\u0006St÷l\u008f3\u008fÊ\u000bé\u0015½\rz\u00131\u0001\u0019eá9(gm0\u009e2\u0085\u0005×ÖÃÓÇ\fÐ\u0006»bÔò|ÃòÃ\u0088§\u0006\u0012B;7wL\nÖ\u000b\u008c+!s×0\u000eP\u001fG\u0086¾\u009agE\u001fä\u0015\u0091[Ú¨¯&¤e\u0002sJ=ìÈFnd8®Ê¾ª\u0003X\u007fÝ\u0003ò4êL¯LÀ\u0001Ç\u0006\u0083«j\u008a\u0087\fA=|\u0091\u008agå$\u0088\u0089Ö%r\u000b\u0098'¿oZä^\u0093w&ØÈ\f\u008cAÎ)h¤\u001d<âzîV½]ø¯ñ\u009e\u0002RPì\u0007åÁ´\u0087S\u0083duåDW±xc";
      int var18 = "Í\u000b)+\u0095sA$ÅRlZ»\u001e¦ç\u0082G\u009b1¨\u001d¤ \u0084á\u0096n\u0087ûÔ`g\u0086ë¹ÐÍÏ\u0004òßÆo\n&\\$\u001f\u009f«àÜ(\u0088\u0002\u0013ò.\u0006\u0081¤§\u0083áûRÂ0þb~ÞØ| ^g\u0007ÿY×&8\u000f¡#\u009a»¶¦µ\u0018¾¬\u0087I5\u0014¡q\u0013´q\u008e\u0004¥\u0085KÊ\u0004ÔX\u001eq\u0014Þø\u0091\u0090k\u001f^îï¤\u008b\u008eäí%\b·×á\u0095>Å\u008a\u008b\u008f,F2\u000f\\IS\u0087ÅÅ\u007fCynw*ù\u0099Ó \u009f¡\u0093g\u009cä,Zö&Û\u00ad\u0094ODC£\u008c\u009a\u0099ìöîÐØsúØ\f\"»\u007fËÛÌUè\n\bÖ;©zvâ®\u009b\u0082\u009dÀ×\u008fíä6òO-êªLí=z\u0001û\u0016pWiÿ\u0015ÒÓä\u00040z¶;VÈIªÖ\u001ef÷©\byh1\u0084\u0090.nXWñ\u009bÈI\"\u0095uJxÌaåd_W»\u001cM¸\u0015&J\u0018Í-æÇmy½\u008b´\t$~ÿ¾¼Ýì\b\u008b\u000e6z=\u0084¤7Jq\u0006*.+µ\u001c}Ýt\u0007ÙÖQÈQ#\u0011Ú\u001d§û»{\u0099\u0004\u000f\u0001ñ1o×£ó¡=\u0004`¸ÔÚ\u000b\rÝõ\u008d»£\u0081N\u000byU\u0017\u0087\u0093NF,p\u0007\u001e+\u0082\u009bõJe¨z¡#\u009d¦ \u0081\u0004ù\u009e\u0006Ê²¤\u0092Ûw\n\u0096 2\u0090]Z¸â#O\n\u009d\u0003àÔ*\u009fÖ\u008bIÊ\u0006íb\u0018üQ5\fhñ¬\u009c6- 8y¼ùH\u0007¡\u0006yì\u0098P\u0018\u0006\u000e×\u0006XoÉ\u0004\"ë¯Á\u0006\u0095(Ì|sðwóï\u001ajTX\u0001e©ß6ô×&N\u0003oÔÛ\u0095îÕÈ\u00824!8Z«±ÅB8ç\u0084Oo¢Q`Oú¥6ªHâWH\u0080÷³Kâ\ta\u0086È\u0006ÍÐ\u008f/Ø\t\u0084\u0081¬ó\u0014P@\u0019]3(cl\u008f5¶\u001b'rés\u0005@ÑÙ\u0006St÷l\u008f3\u008fÊ\u000bé\u0015½\rz\u00131\u0001\u0019eá9(gm0\u009e2\u0085\u0005×ÖÃÓÇ\fÐ\u0006»bÔò|ÃòÃ\u0088§\u0006\u0012B;7wL\nÖ\u000b\u008c+!s×0\u000eP\u001fG\u0086¾\u009agE\u001fä\u0015\u0091[Ú¨¯&¤e\u0002sJ=ìÈFnd8®Ê¾ª\u0003X\u007fÝ\u0003ò4êL¯LÀ\u0001Ç\u0006\u0083«j\u008a\u0087\fA=|\u0091\u008agå$\u0088\u0089Ö%r\u000b\u0098'¿oZä^\u0093w&ØÈ\f\u008cAÎ)h¤\u001d<âzîV½]ø¯ñ\u009e\u0002RPì\u0007åÁ´\u0087S\u0083duåDW±xc"
         .length();
      char var15 = '\r';
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            char[] var44;
            label83: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var20 = 0;
               var44 = var29;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var29;
                  var10004 = var20;
               } else {
                  var44 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label83;
                  }

                  var56 = var29;
                  var10004 = var20;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var20 % 7) {
                     case 0 -> 41;
                     case 1 -> 21;
                     case 2 -> 23;
                     case 3 -> 63;
                     case 4 -> 30;
                     case 5 -> 110;
                     default -> 117;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var44;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var56 = var44;
                     var10004 = var20;
                  }
               }
            }

            String var63 = new String(var44).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var63;
                  if ((var24 += var15) >= var18) {
                     ab = var19;
                     bb = new String[32];
                     long var6 = 68530870506050L;
                     long[] var12 = new long[16];
                     int var9 = 0;
                     String var10 = "ãpnCº\u0081\u0094s\u00946\u0097A\u0086ó¿LA¾¥\u009f\"\u00ad*¹òÉÿZ Jê\u000bý»I\tò|\u0004:&\u008aë¾_41vþ*¢n¯«:-¸\bøÎ\b\\ò9é\u009cjjJv\u00150B \u007fn\u0080\u0089\u009e¢Ý|®Á°\u008e\u0084\u001a{\u001c\u007fì»p1%\u0086\u0019b\u0010´<Ý|\u008cÞU\u0016fp¸R";
                     int var11 = "ãpnCº\u0081\u0094s\u00946\u0097A\u0086ó¿LA¾¥\u009f\"\u00ad*¹òÉÿZ Jê\u000bý»I\tò|\u0004:&\u008aë¾_41vþ*¢n¯«:-¸\bøÎ\b\\ò9é\u009cjjJv\u00150B \u007fn\u0080\u0089\u009e¢Ý|®Á°\u008e\u0084\u001a{\u001c\u007fì»p1%\u0086\u0019b\u0010´<Ý|\u008cÞU\u0016fp¸R"
                        .length();
                     int var8 = 0;

                     label62:
                     while (true) {
                        int var36 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var36, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var12;
                        var36 = var9++;
                        long var50 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var69 = var50 ^ var6;
                           switch (var64) {
                              case 0:
                                 var26[var36] = var69;
                                 if (var8 >= var11) {
                                    cb = var12;
                                    db = new Integer[16];
                                    long[] var4 = new long[5];
                                    int var1 = 0;
                                    String var2 = "hÐÚ%¦Ã\u0087\u001e[Áj°\u0092ù6\u009e-ÝðÿÊ<{:";
                                    int var3 = "hÐÚ%¦Ã\u0087\u001e[Áj°\u0092ù6\u009e-ÝðÿÊ<{:".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var39 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var27 = var4;
                                       var39 = var1++;
                                       long var52 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          var69 = var52 ^ var6;
                                          switch (var66) {
                                             case 0:
                                                var27[var39] = var69;
                                                if (var0 >= var3) {
                                                   fb = var4;
                                                   gb = new Long[5];
                                                   I = new float[]{1.0F, 0.8F, 1.3F, 0.64F, 1.7F, 0.5F, 2.3F};
                                                   ed = new float[]{-0.55F, -0.3F, 0.0F, 0.3F, 0.55F};
                                                   ey = new float[]{0.16F, 0.3F, 0.44F, 0.58F};
                                                   e4 = new Matrix4f();
                                                   eJ = new Matrix4f();
                                                   H = new Matrix4f();
                                                   ej = new Matrix4f();
                                                   eO = new Vector4f();
                                                   eI = new Vector3f(0.0F, 0.0F, 1.0F);
                                                   eD = new Vector3f(0.0F, 1.0F, 0.0F);
                                                   o = new Vector3f(-1.0F, 0.0F, 0.0F);
                                                   P = Float.MAX_VALUE;
                                                   ek = -100.0F;
                                                   F = new SpotifyInstrumental<>();
                                                   ev = new dev.purxiy.features.spotify.SpotifyISO885912();
                                                   eR = new SpotifyISO88591.Inner_o();
                                                   eZ = new SpotifyMove.Inner_d();
                                                   eE = new SpotifyHelper_GY<>();
                                                   B = new SpotifyMove.Inner_p();
                                                   E = 1;
                                                   eU = -100.0F;
                                                   l = -100.0F;
                                                   e_ = new dev.purxiy.features.spotify.SpotifyISO885912.Inner_u();
                                                   R = new float[4];
                                                   e8 = new float[2];
                                                   z = new Vector3f();
                                                   v = new Vector3f();
                                                   et = new Vector3f();
                                                   T = new Vector3f();
                                                   e3 = new Matrix4f();
                                                   q = 1.0F;
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var27[var39] = var69;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "}\u0002¤Ôy'u²;C¤i\b¾µñ";
                                                var3 = "}\u0002¤Ôy'u²;C¤i\b¾µñ".length();
                                                var0 = 0;
                                          }

                                          int var41 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var27 = var4;
                                          var39 = var1++;
                                          var52 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var36] = var69;
                                 if (var8 < var11) {
                                    continue label62;
                                 }

                                 var10 = "ºt`\u009a\u009eß\u0092\u0005\u0007Ðéè\u0094 \u0019á";
                                 var11 = "ºt`\u009a\u009eß\u0092\u0005\u0007Ðéè\u0094 \u0019á".length();
                                 var8 = 0;
                           }

                           int var38 = var8;
                           var8 += 8;
                           var13 = var10.substring(var38, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var12;
                           var36 = var9++;
                           var50 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var19[var17++] = var63;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label88;
                  }

                  var16 = "Z\u00883èMØ\u0080º\u0003(Â\u0090\u0018Pg\u009dû¦ôº\u0017$á\u008b-Í\né\u009dø\u008e\u0012:5ÃËÒ¯½în¸´a\u008cêï\u0081\u0011¯\u0082×\u008f¼]\u001c\u0006\u008aÕ^L\u0082ú§\u0087\u009a@Øfèá\u0002èæG2áùÔ\u0004DÖ\u00177\u0015*ü)i`\u001d{_º¨mÔ\u008a\u0080E\u0005\u0014A(áJF©\u00ad\u0089â\u00073û¶,1\u001e,º\\\u0016-«\u0016cÍ}\u0005\u0087\u0091Rx\"î!uøØA\u00149)\u0003®N:\u0081\u00842\u0013B\u000b\u0086\u0094\u001a";
                  var18 = "Z\u00883èMØ\u0080º\u0003(Â\u0090\u0018Pg\u009dû¦ôº\u0017$á\u008b-Í\né\u009dø\u008e\u0012:5ÃËÒ¯½în¸´a\u008cêï\u0081\u0011¯\u0082×\u008f¼]\u001c\u0006\u008aÕ^L\u0082ú§\u0087\u009a@Øfèá\u0002èæG2áùÔ\u0004DÖ\u00177\u0015*ü)i`\u001d{_º¨mÔ\u008a\u0080E\u0005\u0014A(áJF©\u00ad\u0089â\u00073û¶,1\u001e,º\\\u0016-«\u0016cÍ}\u0005\u0087\u0091Rx\"î!uøØA\u00149)\u0003®N:\u0081\u00842\u0013B\u000b\u0086\u0094\u001a"
                     .length();
                  var15 = 11;
                  var24 = -1;
            }

            var10000 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -21339) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 157;
            case 1 -> 238;
            case 2 -> 15;
            case 3 -> 144;
            case 4 -> 79;
            case 5 -> 107;
            case 6 -> 72;
            case 7 -> 139;
            case 8 -> 134;
            case 9 -> 191;
            case 10 -> 126;
            case 11 -> 145;
            case 12 -> 21;
            case 13 -> 44;
            case 14 -> 88;
            case 15 -> 171;
            case 16 -> 53;
            case 17 -> 152;
            case 18 -> 122;
            case 19 -> 74;
            case 20 -> 77;
            case 21 -> 217;
            case 22 -> 49;
            case 23 -> 87;
            case 24 -> 250;
            case 25 -> 225;
            case 26 -> 129;
            case 27 -> 248;
            case 28 -> 212;
            case 29 -> 249;
            case 30 -> 94;
            case 31 -> 128;
            case 32 -> 162;
            case 33 -> 154;
            case 34 -> 223;
            case 35 -> 210;
            case 36 -> 193;
            case 37 -> 220;
            case 38 -> 104;
            case 39 -> 18;
            case 40 -> 177;
            case 41 -> 108;
            case 42 -> 252;
            case 43 -> 239;
            case 44 -> 127;
            case 45 -> 22;
            case 46 -> 92;
            case 47 -> 186;
            case 48 -> 113;
            case 49 -> 205;
            case 50 -> 209;
            case 51 -> 233;
            case 52 -> 37;
            case 53 -> 198;
            case 54 -> 255;
            case 55 -> 5;
            case 56 -> 55;
            case 57 -> 105;
            case 58 -> 80;
            case 59 -> 241;
            case 60 -> 253;
            case 61 -> 199;
            case 62 -> 17;
            case 63 -> 116;
            case 64 -> 147;
            case 65 -> 187;
            case 66 -> 150;
            case 67 -> 81;
            case 68 -> 163;
            case 69 -> 215;
            case 70 -> 185;
            case 71 -> 71;
            case 72 -> 120;
            case 73 -> 46;
            case 74 -> 204;
            case 75 -> 36;
            case 76 -> 101;
            case 77 -> 12;
            case 78 -> 182;
            case 79 -> 31;
            case 80 -> 178;
            case 81 -> 8;
            case 82 -> 115;
            case 83 -> 1;
            case 84 -> 64;
            case 85 -> 110;
            case 86 -> 232;
            case 87 -> 140;
            case 88 -> 60;
            case 89 -> 29;
            case 90 -> 20;
            case 91 -> 201;
            case 92 -> 42;
            case 93 -> 244;
            case 94 -> 242;
            case 95 -> 70;
            case 96 -> 119;
            case 97 -> 25;
            case 98 -> 247;
            case 99 -> 236;
            case 100 -> 151;
            case 101 -> 3;
            case 102 -> 23;
            case 103 -> 169;
            case 104 -> 246;
            case 105 -> 48;
            case 106 -> 66;
            case 107 -> 235;
            case 108 -> 228;
            case 109 -> 47;
            case 110 -> 190;
            case 111 -> 176;
            case 112 -> 202;
            case 113 -> 93;
            case 114 -> 188;
            case 115 -> 136;
            case 116 -> 69;
            case 117 -> 111;
            case 118 -> 208;
            case 119 -> 52;
            case 120 -> 57;
            case 121 -> 166;
            case 122 -> 83;
            case 123 -> 195;
            case 124 -> 158;
            case 125 -> 224;
            case 126 -> 142;
            case 127 -> 91;
            case 128 -> 62;
            case 129 -> 90;
            case 130 -> 95;
            case 131 -> 75;
            case 132 -> 230;
            case 133 -> 148;
            case 134 -> 206;
            case 135 -> 54;
            case 136 -> 59;
            case 137 -> 85;
            case 138 -> 221;
            case 139 -> 16;
            case 140 -> 0;
            case 141 -> 2;
            case 142 -> 102;
            case 143 -> 200;
            case 144 -> 227;
            case 145 -> 138;
            case 146 -> 155;
            case 147 -> 172;
            case 148 -> 65;
            case 149 -> 245;
            case 150 -> 174;
            case 151 -> 96;
            case 152 -> 179;
            case 153 -> 137;
            case 154 -> 189;
            case 155 -> 7;
            case 156 -> 78;
            case 157 -> 181;
            case 158 -> 243;
            case 159 -> 146;
            case 160 -> 211;
            case 161 -> 240;
            case 162 -> 89;
            case 163 -> 10;
            case 164 -> 216;
            case 165 -> 61;
            case 166 -> 251;
            case 167 -> 112;
            case 168 -> 51;
            case 169 -> 234;
            case 170 -> 117;
            case 171 -> 26;
            case 172 -> 13;
            case 173 -> 214;
            case 174 -> 103;
            case 175 -> 192;
            case 176 -> 213;
            case 177 -> 4;
            case 178 -> 141;
            case 179 -> 175;
            case 180 -> 125;
            case 181 -> 180;
            case 182 -> 229;
            case 183 -> 45;
            case 184 -> 124;
            case 185 -> 254;
            case 186 -> 135;
            case 187 -> 40;
            case 188 -> 100;
            case 189 -> 84;
            case 190 -> 50;
            case 191 -> 73;
            case 192 -> 165;
            case 193 -> 63;
            case 194 -> 170;
            case 195 -> 197;
            case 196 -> 114;
            case 197 -> 132;
            case 198 -> 168;
            case 199 -> 133;
            case 200 -> 58;
            case 201 -> 9;
            case 202 -> 237;
            case 203 -> 164;
            case 204 -> 82;
            case 205 -> 218;
            case 206 -> 67;
            case 207 -> 27;
            case 208 -> 194;
            case 209 -> 56;
            case 210 -> 203;
            case 211 -> 131;
            case 212 -> 160;
            case 213 -> 35;
            case 214 -> 161;
            case 215 -> 43;
            case 216 -> 30;
            case 217 -> 149;
            case 218 -> 123;
            case 219 -> 143;
            case 220 -> 39;
            case 221 -> 76;
            case 222 -> 153;
            case 223 -> 99;
            case 224 -> 98;
            case 225 -> 231;
            case 226 -> 33;
            case 227 -> 167;
            case 228 -> 130;
            case 229 -> 86;
            case 230 -> 207;
            case 231 -> 183;
            case 232 -> 28;
            case 233 -> 24;
            case 234 -> 6;
            case 235 -> 196;
            case 236 -> 219;
            case 237 -> 184;
            case 238 -> 14;
            case 239 -> 156;
            case 240 -> 41;
            case 241 -> 109;
            case 242 -> 106;
            case 243 -> 159;
            case 244 -> 32;
            case 245 -> 68;
            case 246 -> 118;
            case 247 -> 97;
            case 248 -> 173;
            case 249 -> 226;
            case 250 -> 121;
            case 251 -> 11;
            case 252 -> 38;
            case 253 -> 222;
            case 254 -> 34;
            default -> 19;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10473;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30022) & 32767;
      if (gb[var3] == null) {
         gb[var3] = fb[var3] ^ var1;
      }

      return gb[var3];
   }

   private static final class Inner_d implements SpotifyInstrumental.k<SpotifyMove.Inner_l> {
      private static final String a;

      @Nullable
      public SpotifyMove.Inner_l place(SpotifyInstrumental.Inner_m<SpotifyMove.Inner_l> var1, List<SpotifyInstrumental.Inner_m<SpotifyMove.Inner_l>> var2) {
         long var3 = 66277715556685L;
         long var5 = var3 ^ 28723479263486L;
         long var7 = var3 ^ 92322615690374L;
         long var9 = var3 ^ 17445542287239L;
         var1.C = SpotifyMove.eb && var1.t.k == SpotifyInstrumental.Inner_a.G;
         if (var1.C) {
            SpotifyMove.Inner_l var20 = new SpotifyMove.Inner_l();
            var20.X = true;
            SpotifyMove.eH++;
            return var20;
         } else {
            long var11 = System.nanoTime();
            class_310 var13 = class_310.method_1551();
            class_638 var14 = var13.field_1687;
            class_746 var15 = var13.field_1724;
            SpotifyMove.Inner_n var16 = SpotifyMove.O;
            SpotifyMove.Inner_l var17 = null;

            try {
               if (var14 != null && var15 != null && var16 != null && (SpotifyMove.eg || SpotifyMove.en)) {
                  SpotifyMove.t(var13, var14, var15, var16, var1, var5, var2);
                  var17 = SpotifyMove.eg ? SpotifyMove.d(var14, var9, var16, var1) : SpotifyMove.L(var14, var7, var15, var16, var1);
               }
            } catch (RuntimeException var19) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a, var19);
            }

            if (var17 != null) {
               SpotifyMove.eH++;
            }

            SpotifyMove.L = (double)(System.nanoTime() - var11) / 1000000.0;
            return var17;
         }
      }

      @Override
      public boolean keeps(SpotifyInstrumental.Inner_m<SpotifyMove.Inner_l> var1, float var2) {
         long var3 = 13674646844862L;
         long var5 = var3 ^ 36662325098179L;
         long var7 = var3 ^ 41336722273527L;
         long var10001 = var3 ^ 34337143396518L;
         int var9 = (int)((var3 ^ 34337143396518L) >>> 48);
         int var10 = (int)((var3 ^ 34337143396518L) << 16 >>> 32);
         int var11 = (int)(var10001 << 48 >>> 48);
         long var12 = var3 ^ 58076915260434L;
         long var14 = var3 ^ 74773741234565L;
         long var16 = var3 ^ 99953664015112L;
         SpotifyMove.Inner_l var18 = (SpotifyMove.Inner_l)var1.Z;
         if (SpotifyMove.g) {
            SpotifyMove.g = false;
            return false;
         } else if (var18 != null && var18.X) {
            return SpotifyMove.eb || SpotifyMove.e7;
         } else if (var18 == null) {
            if (!SpotifyMove.e7 && (SpotifyMove.eg || SpotifyMove.en) && !(SpotifyMove.ea < SpotifyMove.e0)) {
               SpotifyMove.e0 = SpotifyMove.ea + 0.2F;
               return false;
            } else {
               return true;
            }
         } else if (SpotifyMove.e7) {
            return true;
         } else {
            SpotifyMove.Inner_n var19 = SpotifyMove.O;
            if (var19 == null) {
               return true;
            } else {
               SpotifyMove.R(var7, var18, var1.t, var19);
               float var20 = SpotifyMove.H(var1.t, var18, (short)var9, var10, var11, 0.0F, SpotifyMove.e_) ? dev.purxiy.features.spotify.SpotifyISO885912.shown(SpotifyMove.e_) : 0.0F;
               if (var18.N == SpotifyMove.Inner_t.T && SpotifyMove.e().onlyOpenSky()) {
                  var18.W -= var2;
                  if (var18.W <= 0.0F) {
                     var18.W = 0.25F;
                     var18.J = SpotifyMove.X(var18.O, var14, var18.l);
                  }

                  boolean var22 = var20 >= 0.45F && var18.J;
                  if (!var22 && SpotifyMove.F(var19, var5)) {
                     var18.b += var2;
                     return var18.b < 0.35F;
                  } else {
                     var18.b = Math.max(0.0F, var18.b - var2);
                     return true;
                  }
               } else {
                  boolean var21 = var18.N == SpotifyMove.Inner_t.j && (!SpotifyMove.A(var16, var18) || SpotifyMove.c(var18, var1.t.c, var12, 0.12F + var1.t.C, var2));
                  var18.b = !(var20 < 0.45F) && !var21 ? Math.max(0.0F, var18.b - var2) : var18.b + var2;
                  return var18.b < 0.35F;
               }
            }
         }
      }
      static {
         _vf_static: {
         char[] var10001 = "lh*s\u0010\u0014:\u001fH)f\u0000\u00171\u00058+hY\u0002/^{ '\u001f\u001d1\u001fl-bY\u001e:Mq&tY\u001b-\u001fl-bY\u0005,Mt!"
            .toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 63;
               case 1 -> 24;
               case 2 -> 69;
               case 3 -> 7;
               case 4 -> 121;
               case 5 -> 114;
               default -> 67;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }

   static final class Inner_l {
      SpotifyMove.Inner_t N = SpotifyMove.Inner_t.j;
      double H;
      double j;
      double y;
      int V;
      boolean s = true;
      float u;
      float O;
      float l;
      float f;
      float E;
      boolean Q;
      float G;
      float i;
      float n;
      float R;
      final dev.purxiy.features.spotify.SpotifyISO885912.Inner_u U = new dev.purxiy.features.spotify.SpotifyISO885912.Inner_u();
      boolean P;
      float T;
      float q;
      float b;
      boolean Y;
      float e;
      boolean X;
      boolean J = true;
      float W;
   }

   private static record Inner_n(float D, float S, float g, float x, float h, float F) {
      static SpotifyMove.Inner_n of(class_310 var0) {
         class_276 var1 = var0.method_1522();
         float var2 = (float)(1.0 / Math.tan(Math.toRadians((double)((Integer)var0.field_1690.method_41808().method_41753()).intValue()) / 2.0));
         return new SpotifyMove.Inner_n(
            (float)Math.max(1, var1.field_1482),
            (float)Math.max(1, var1.field_1481),
            Math.abs(SpotifyMove.e4.m00()),
            Math.abs(SpotifyMove.e4.m11()),
            var2,
            (float)var0.method_22683().method_4495()
         );
      }

      float guiX() {
         return this.F * 2.0F / this.D;
      }

      float guiY() {
         return this.F * 2.0F / this.S;
      }

      float em(float var1, float var2) {
         return var1 * 2.0F * var2 / (this.h * this.S);
      }

      float across() {
         return this.D / (this.h * this.S);
      }

      public float width() {
         return this.D;
      }

      public float height() {
         return this.S;
      }

      public float fx() {
         return this.g;
      }

      public float fy() {
         return this.x;
      }

      public float chosen() {
         return this.h;
      }

      public float guiScale() {
         return this.F;
      }
   }

   private static final class Inner_p implements SpotifyHelper_GY.Inner_i<SpotifyMove.Inner_l> {
      private static final String[] a;
      private static final String[] b;

      @Nullable
      public SpotifyMove.Inner_l place(SpotifyHelper_GY.Inner_h<SpotifyMove.Inner_l> var1, List<SpotifyHelper_GY.Inner_h<SpotifyMove.Inner_l>> var2) {
         boolean var27 = false;
         long var3 = 86054046739172L;
         long var5 = var3 ^ 92016245192126L;
         int var7 = (int)((var3 ^ 3120246228438L) >>> 32);
         long var8 = (var3 ^ 3120246228438L) << 32 >>> 32;
         class_310 var10 = class_310.method_1551();
         class_638 var11 = var10.field_1687;
         class_746 var12 = var10.field_1724;
         SpotifyMove.Inner_n var13 = SpotifyMove.O;
         if (var11 != null && var12 != null && var13 != null && SpotifyMove.en) {
            long var14 = System.nanoTime();

            Object var17;
            try {
               SpotifyMove.E(var10, var11, var12, var13, var5);

               for (SpotifyHelper_GY.Inner_h _f_var27 : var2) {
                  if (_f_var27.Y != null && ((SpotifyMove.Inner_l)_f_var27.Y).P && !_f_var27.leaving()) {
                     SpotifyMove.ev.written(((SpotifyMove.Inner_l)_f_var27.Y).U, 1.0F);
                  }
               }

               SpotifyMove.Inner_l var26 = SpotifyMove.f(var11, var7, var12, var13, var1.width() / 64.0F, dev.purxiy.features.spotify.SpotifyISO88591.standHeight(var1), var8, var1.M);
               if (SpotifyMove.p && var26 != null) {
                  double var28 = dev.purxiy.features.spotify.SpotifySample.get().pick(false).lyricsTime();
                  long var19 = var1.W.F[var1.g];
                  Logger var10000 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                  Locale var30 = Locale.ROOT;
                  int var31 = 82049820 - (char)-18045;
                  int var32 = -82049820 - -((char)-16499);
                  int var10004 = (int)var3;
                  Object[] var33 = new Object[]{var1.W.x, var1.g, var28, var19, var28 - (double)var19, null, null, null};
                  String var34;
                  if (var1.M < 0) {
                     var34 = "left";
                  } else {
                     int var35 = 82049820 - (char)-18044;
                     int var36 = -82049820 - -((char)-32732);
                     int var37 = (int)var3;
                     var34 = "right";
                  }

                  var33[5] = var34;
                  var33[6] = var26.T;
                  var33[7] = var26.G;
                  var10000.info(String.format(var30, "Spotify dev: word #%d.%d written at %.0f ms, sung at %d ms (%+.0f ms), %s, %.1f blocks, em %.2f", var33));
               }

               return var26;
            } catch (RuntimeException var24) {
               int var10001 = 82049820 - (char)-18046;
               int var10002 = 82049820 - (char)-12804;
               int var10003 = (int)var3;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Spotify Player: no place for a word in the world", var24);
               var17 = null;
            } finally {
               SpotifyMove.L = (double)(System.nanoTime() - var14) / 1000000.0;
            }

            return (SpotifyMove.Inner_l)var17;
         } else {
            return null;
         }
      }

      @Override
      public boolean keeps(SpotifyHelper_GY.Inner_h<SpotifyMove.Inner_l> var1) {
         long var2 = 12658757767904L;
         long var4 = var2 ^ 102276024114262L;
         SpotifyMove.Inner_l var6 = (SpotifyMove.Inner_l)var1.Y;
         return var6 != null && (SpotifyMove.e7 || SpotifyMove.A(var4, var6) && var6.b < 0.35F);
      }
      static {
         _vf_static: {
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "\u0012Ý|\r\u008e\u0007¤¿!Þ\u0006Âb\u001aÒ/ÔE»\u0093\u001c\bÉæ$©è\u008d\u0080\u0006çèÿåç\u0004¤â\u0099;\u001fèavy¨\u0094\\fÝ¡\u0083åEÆA\u0088ø\u0099\u0096Øîüv\u0095°É«ê\f¤\u008a«@¢¾\u0016²È\tm\u0083Öºæ¬\u009e\u0014õñ\u001f\u000en\u001aü\u0005ÏÞÊKL";
         int var4 = "\u0012Ý|\r\u008e\u0007¤¿!Þ\u0006Âb\u001aÒ/ÔE»\u0093\u001c\bÉæ$©è\u008d\u0080\u0006çèÿåç\u0004¤â\u0099;\u001fèavy¨\u0094\\fÝ¡\u0083åEÆA\u0088ø\u0099\u0096Øîüv\u0095°É«ê\f¤\u008a«@¢¾\u0016²È\tm\u0083Öºæ¬\u009e\u0014õñ\u001f\u000en\u001aü\u0005ÏÞÊKL"
            .length();
         char var1 = '_';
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
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 115;
                        case 1 -> 38;
                        case 2 -> 6;
                        case 3 -> 120;
                        case 4 -> 42;
                        case 5 -> 53;
                        default -> 13;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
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
                        a = var5;
                        b = new String[4];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "ü¡p50gÜÒ-[\u0003\u001e?BÇÏ\u008aë=[<\u0010pkÆm\u0012¨\u0002\u0086\u0005¡0CÜ\u0004\u001d!r\u008a\u0087WÒ2g0;\u0096^ñ\u009c:ñ";
                     var4 = "ü¡p50gÜÒ-[\u0003\u001e?BÇÏ\u008aë=[<\u0010pkÆm\u0012¨\u0002\u0086\u0005¡0CÜ\u0004\u001d!r\u008a\u0087WÒ2g0;\u0096^ñ\u009c:ñ"
                        .length();
                     var1 = 4;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 27517) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 108;
               case 1 -> 164;
               case 2 -> 124;
               case 3 -> 239;
               case 4 -> 126;
               case 5 -> 42;
               case 6 -> 201;
               case 7 -> 112;
               case 8 -> 205;
               case 9 -> 137;
               case 10 -> 58;
               case 11 -> 43;
               case 12 -> 236;
               case 13 -> 132;
               case 14 -> 162;
               case 15 -> 218;
               case 16 -> 232;
               case 17 -> 52;
               case 18 -> 206;
               case 19 -> 14;
               case 20 -> 125;
               case 21 -> 188;
               case 22 -> 9;
               case 23 -> 199;
               case 24 -> 45;
               case 25 -> 85;
               case 26 -> 234;
               case 27 -> 8;
               case 28 -> 222;
               case 29 -> 27;
               case 30 -> 59;
               case 31 -> 194;
               case 32 -> 139;
               case 33 -> 68;
               case 34 -> 37;
               case 35 -> 107;
               case 36 -> 152;
               case 37 -> 240;
               case 38 -> 21;
               case 39 -> 220;
               case 40 -> 195;
               case 41 -> 36;
               case 42 -> 196;
               case 43 -> 157;
               case 44 -> 163;
               case 45 -> 116;
               case 46 -> 242;
               case 47 -> 136;
               case 48 -> 77;
               case 49 -> 121;
               case 50 -> 28;
               case 51 -> 110;
               case 52 -> 3;
               case 53 -> 134;
               case 54 -> 78;
               case 55 -> 149;
               case 56 -> 203;
               case 57 -> 241;
               case 58 -> 50;
               case 59 -> 18;
               case 60 -> 35;
               case 61 -> 214;
               case 62 -> 207;
               case 63 -> 130;
               case 64 -> 39;
               case 65 -> 19;
               case 66 -> 190;
               case 67 -> 106;
               case 68 -> 252;
               case 69 -> 87;
               case 70 -> 141;
               case 71 -> 95;
               case 72 -> 176;
               case 73 -> 80;
               case 74 -> 170;
               case 75 -> 154;
               case 76 -> 22;
               case 77 -> 189;
               case 78 -> 63;
               case 79 -> 13;
               case 80 -> 101;
               case 81 -> 177;
               case 82 -> 155;
               case 83 -> 40;
               case 84 -> 119;
               case 85 -> 74;
               case 86 -> 25;
               case 87 -> 186;
               case 88 -> 243;
               case 89 -> 97;
               case 90 -> 49;
               case 91 -> 4;
               case 92 -> 231;
               case 93 -> 174;
               case 94 -> 41;
               case 95 -> 61;
               case 96 -> 48;
               case 97 -> 99;
               case 98 -> 202;
               case 99 -> 159;
               case 100 -> 145;
               case 101 -> 200;
               case 102 -> 26;
               case 103 -> 38;
               case 104 -> 216;
               case 105 -> 165;
               case 106 -> 92;
               case 107 -> 178;
               case 108 -> 15;
               case 109 -> 245;
               case 110 -> 135;
               case 111 -> 24;
               case 112 -> 198;
               case 113 -> 131;
               case 114 -> 83;
               case 115 -> 217;
               case 116 -> 147;
               case 117 -> 212;
               case 118 -> 57;
               case 119 -> 103;
               case 120 -> 29;
               case 121 -> 73;
               case 122 -> 46;
               case 123 -> 180;
               case 124 -> 105;
               case 125 -> 81;
               case 126 -> 221;
               case 127 -> 179;
               case 128 -> 71;
               case 129 -> 181;
               case 130 -> 89;
               case 131 -> 2;
               case 132 -> 82;
               case 133 -> 148;
               case 134 -> 210;
               case 135 -> 193;
               case 136 -> 133;
               case 137 -> 172;
               case 138 -> 183;
               case 139 -> 122;
               case 140 -> 128;
               case 141 -> 100;
               case 142 -> 228;
               case 143 -> 66;
               case 144 -> 60;
               case 145 -> 235;
               case 146 -> 54;
               case 147 -> 96;
               case 148 -> 233;
               case 149 -> 167;
               case 150 -> 161;
               case 151 -> 175;
               case 152 -> 6;
               case 153 -> 237;
               case 154 -> 62;
               case 155 -> 118;
               case 156 -> 72;
               case 157 -> 191;
               case 158 -> 102;
               case 159 -> 254;
               case 160 -> 65;
               case 161 -> 246;
               case 162 -> 140;
               case 163 -> 182;
               case 164 -> 10;
               case 165 -> 144;
               case 166 -> 192;
               case 167 -> 185;
               case 168 -> 1;
               case 169 -> 250;
               case 170 -> 184;
               case 171 -> 56;
               case 172 -> 244;
               case 173 -> 91;
               case 174 -> 23;
               case 175 -> 11;
               case 176 -> 86;
               case 177 -> 213;
               case 178 -> 79;
               case 179 -> 7;
               case 180 -> 0;
               case 181 -> 114;
               case 182 -> 98;
               case 183 -> 129;
               case 184 -> 76;
               case 185 -> 70;
               case 186 -> 150;
               case 187 -> 64;
               case 188 -> 30;
               case 189 -> 51;
               case 190 -> 32;
               case 191 -> 223;
               case 192 -> 219;
               case 193 -> 127;
               case 194 -> 226;
               case 195 -> 171;
               case 196 -> 17;
               case 197 -> 158;
               case 198 -> 115;
               case 199 -> 225;
               case 200 -> 204;
               case 201 -> 249;
               case 202 -> 224;
               case 203 -> 84;
               case 204 -> 173;
               case 205 -> 113;
               case 206 -> 69;
               case 207 -> 90;
               case 208 -> 93;
               case 209 -> 230;
               case 210 -> 187;
               case 211 -> 16;
               case 212 -> 47;
               case 213 -> 211;
               case 214 -> 67;
               case 215 -> 20;
               case 216 -> 169;
               case 217 -> 53;
               case 218 -> 209;
               case 219 -> 247;
               case 220 -> 151;
               case 221 -> 33;
               case 222 -> 208;
               case 223 -> 248;
               case 224 -> 120;
               case 225 -> 166;
               case 226 -> 142;
               case 227 -> 104;
               case 228 -> 238;
               case 229 -> 88;
               case 230 -> 5;
               case 231 -> 111;
               case 232 -> 197;
               case 233 -> 160;
               case 234 -> 251;
               case 235 -> 138;
               case 236 -> 117;
               case 237 -> 34;
               case 238 -> 253;
               case 239 -> 143;
               case 240 -> 123;
               case 241 -> 146;
               case 242 -> 75;
               case 243 -> 156;
               case 244 -> 255;
               case 245 -> 215;
               case 246 -> 229;
               case 247 -> 153;
               case 248 -> 31;
               case 249 -> 168;
               case 250 -> 227;
               case 251 -> 44;
               case 252 -> 12;
               case 253 -> 55;
               case 254 -> 109;
               default -> 94;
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

   static enum Inner_t {
      j(),
      T;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[2];
         int var4 = 0;
         String var3 = "dDx\u0005d[`+K";
         int var5 = "dDx\u0005d[`+K".length();
         char var2 = 3;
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
                     case 0 -> 55;
                     case 1 -> 15;
                     case 2 -> 33;
                     case 3 -> 101;
                     case 4 -> 15;
                     case 5 -> 95;
                     default -> 124;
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
