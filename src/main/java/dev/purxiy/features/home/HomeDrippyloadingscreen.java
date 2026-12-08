package dev.purxiy.features.home;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxPurxiyHUD;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_425;
import net.minecraft.class_437;
import net.minecraft.class_442;
import javax.annotation.Nullable;

public final class HomeDrippyloadingscreen {
   private static final float U = 0.05F;
   private static final float s = 1.7F;
   private static final float H = 0.85F;
   private static final float Y = 1.45F;
   private static final float G = 1.35F;
   private static final float A = 0.5F;
   private static final float d = 1.6F;
   private static final float R = 1.3F;
   private static final float b = 3.4F;
   private static final float t = 3.0F;
   private static int W;
   private static int Z;
   private static boolean w;
   @Nullable
   private static Boolean k;
   @Nullable
   private static class_425 Q;
   private static HomeDrippyloadingscreen.Inner_b C;
   private static boolean g;
   private static float z;
   private static float c;
   private static float o;
   private static float J;
   private static int y;
   private static int f;
   private static boolean X;
   private static float r;
   private static float N;
   private static float i;
   private static dev.purxiy.core.asset.AssetHelper_O O;
   private static float[] m;
   private static float[] V;
   private static float[] E;
   private static float[] n;
   private static float x;
   private static float[] j;
   private static float[] B;
   private static int u;
   private static int e;
   private static String[] a;
   private static String[] h;
   private static long[] l;
   private static Integer[] p;

   private HomeDrippyloadingscreen() {
   }

   public static boolean takesOver() {
      if (k == null) {
         boolean var10000;
         label25: {
            FabricLoader var2 = FabricLoader.getInstance();
            if (!var2.isModLoaded("drippyloadingscreen")) {
               if (!var2.isModLoaded("fancymenu")) {
                  var10000 = false;
                  break label25;
               }
            }

            var10000 = true;
         }

         k = var10000;
      }

      return !w && !k && HomeSounds.z.J.enabled();
   }

   public static boolean render(class_425 var0, class_332 var1, int var2, int var3, float var4, boolean var5, long var6, float var8) {
      long var9 = 84277783335656L;
      long var10001 = var9 ^ 54623737020261L;
      int var11 = (int)((var9 ^ 54623737020261L) >>> 48);
      int var12 = (int)((var9 ^ 54623737020261L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var9 ^ 34918994551877L;
      long var16 = (var9 ^ 64679698609611L) >>> 16;
      int var18 = (int)((var9 ^ 64679698609611L) << 48 >>> 48);
      long var19 = var9 ^ 75824619688305L;
      class_310 var21 = class_310.method_1551();
      if (var0 != Q) {
         Q = var0;
         C = HomeDrippyloadingscreen.Inner_b.A;
         g = var5;
         J = 0.0F;
         o = 0.0F;
         c = 0.0F;
         z = 0.0F;
         f = 0;
         y = 0;
         O.snap(0.0F);
         e = 0;
         u = 0;
      }

      float var22 = dev.purxiy.gfx.GfxPurxiyHUD.get().delta();
      if (C == HomeDrippyloadingscreen.Inner_b.F) {
         var22 = Math.min(var22, 0.05F);
      }

      z += var22;
      class_437 var23 = var21.field_1755;
      boolean var24 = dev.purxiy.core.asset.AssetMode.reduced();
      if (C == HomeDrippyloadingscreen.Inner_b.A && var6 > -1L) {
         C = HomeDrippyloadingscreen.Inner_b.w;
         c = 0.0F;
         f = 0;
         y = 0;
      }

      if (C != HomeDrippyloadingscreen.Inner_b.F) {
         X = var23 instanceof class_442 && dev.purxiy.features.home.HomeMinecraft.skins(var23) && !var24;
      }

      if (C == HomeDrippyloadingscreen.Inner_b.w) {
         c += var22;
         y = P(var21, var23, var14) ? y + 1 : 0;
         f++;
         if (f(var19) && (y >= 3 || c >= 3.0F)) {
            dev.purxiy.gfx.GfxAlphaDepth var25 = dev.purxiy.gfx.GfxPurxiyHUD.get().canvas();
            float[] var26 = s(var25.height());
            r = var25.width() / 2.0F;
            N = var26[0] + o((short)var11, var12, var13, var26[1]);
            i = var26[1];
            C = HomeDrippyloadingscreen.Inner_b.F;
            o = 0.0F;
            HomeSounds.get().beginIntro();
         }
      } else if (C == HomeDrippyloadingscreen.Inner_b.F) {
         o += var22;
      }

      boolean var28 = C != HomeDrippyloadingscreen.Inner_b.A || g && z < 0.95000005F;
      if (var23 != null && var28) {
         var23.method_47413(var1, var2, var3, var4);
      } else {
         var21.field_1705.method_72738();
      }

      try {
         M(dev.purxiy.gfx.GfxPurxiyHUD.get().canvas(), var16, var8, var24, var22, (short)var18);
      } catch (Throwable var27) {
         int var29 = -1935117480 - -((char)-9052);
         HomeSounds.metric("draw_failures");
         w = true;
         int var30 = 1935117480 - (char)-3345;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy loading screen failed; Minecraft's takes over", var27);
      }

      if (C == HomeDrippyloadingscreen.Inner_b.F && o >= 1.6F) {
         Q = null;
         return true;
      } else {
         return false;
      }
   }

   private static boolean P(class_310 var0, @Nullable class_437 var1, long var2) {
      boolean var4 = false;
      if (var1 == null) {
         return false;
      } else if (HomeSounds.z.worldEnabled() && var0.field_1687 == null) {
         HomeSounds var5 = HomeSounds.get();
         if (!var5.readyForIntro()) {
            int var10000 = f;
            boolean var10001 = false;
            if (var2 > 1L) {
               if (true) {
                  if (f <= 4) {
                     return false;
                  }

                  var10000 = ((var5.drawnLately()) ? 1 : 0);
               }

               var10001 = false;
            }

            if (var10001) {
               return var10000 != 0;
            } else {
               return (var10000 == 0 );
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static boolean f(long var0) {
      boolean var2 = false;
      return z >= (g ? 1.35F : 1.7F) + x;
   }

   private static float[] s(float var0) {
      float var1 = var0 * 0.24F;
      return new float[]{var0 * 0.46F - dev.purxiy.features.home.HomeISO885914.height(var1) / 2.0F, var1};
   }

   private static float o(short var0, int var1, int var2, float var3) {
      return dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : (float)Math.sin((double)(z * 1.45F)) * var3 * 0.013F;
   }

   private static void M(dev.purxiy.gfx.GfxAlphaDepth var0, long var1, float var3, boolean var4, float var5, short var6) {
      int var10000 = 0;
      byte var67 = 0;
      int var71 = 0;
      int var72 = 0;
      long var7;
      int var9;
      int var10;
      int var11;
      int var15;
      long var16;
      byte var18;
      float var19;
      float var20;
      float var21;
      GfxPurxiyHUD var22;
      int var23;
      float var25;
      float var26;
      float var69;
      label308: {
         int var12;
         int var13;
         int var14;
         float var24;
         float var27;
         label309: {
            label302: {
               label310: {
                  byte var82;
                  label300: {
                     var7 = var1 << 16 | (long)var6 << 48 >>> 48;
                     long var10001 = var7 ^ 12633613093550L;
                     var9 = (int)((var7 ^ 12633613093550L) >>> 48);
                     var10 = (int)((var7 ^ 12633613093550L) << 16 >>> 32);
                     var11 = (int)(var10001 << 48 >>> 48);
                     long var81 = var7 ^ 56490288312713L;
                     var12 = (int)((var7 ^ 56490288312713L) >>> 56);
                     var13 = (int)((var7 ^ 56490288312713L) << 8 >>> 32);
                     var14 = (int)(var81 << 40 >>> 40);
                     var15 = (int)((var7 ^ 137240998393370L) >>> 48);
                     var16 = (var7 ^ 137240998393370L) << 16 >>> 16;
                     var19 = var0.width();
                     var20 = var0.height();
                     var21 = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
                     var18 = 0;
                     var22 = dev.purxiy.gfx.GfxPurxiyHUD.get();
                     var23 = C == HomeDrippyloadingscreen.Inner_b.F ? 1 : 0;
                     var24 = var20 * 1.32F;
                     var25 = 0.0F;
                     var26 = 1.0F;
                     var27 = 1.0F;
                     var10000 = var23;
                     label299:
                     if (var18 == 0) {
                        if (var23 == 0) {
                           var10000 = ((g) ? 1 : 0);
                           var82 = var18;
                           if (var6 <= 0) {
                              break label300;
                           }

                           if (var18 != 0) {
                              break label299;
                           }

                           if (g) {
                              label293: {
                                 label292: {
                                    label291: {
                                       float var28;
                                       label312: {
                                          var28 = Math.min(1.0F, z / 0.85F);
                                          if (var6 > 0) {
                                             var69 = var28;
                                             if (var18 != 0) {
                                                break label291;
                                             }

                                             var69 = S(var28);
                                             if (var6 < 0) {
                                                break label312;
                                             }

                                             var27 = var69;
                                          }

                                          if (var4) {
                                             var26 = S(var28);
                                             var67 = var18;
                                             if (var1 < 1L) {
                                                break label293;
                                             }

                                             if (var18 == 0) {
                                                break label292;
                                             }
                                          }

                                          var69 = -var24;
                                       }

                                       var69 *= 1.0F - dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(var28);
                                    }

                                    var25 = var69;
                                 }

                                 var67 = var18;
                              }

                              if (var67 == 0) {
                                 break label310;
                              }
                           }
                        }

                        var10000 = var23;
                     }

                     var82 = var18;
                  }

                  if (var82 != 0) {
                     break label309;
                  }

                  label267:
                  if (var10000 != 0) {
                     float var55 = Math.min(1.0F, o / 1.45F);
                     var69 = 1.0F;
                     if (var6 >= 0) {
                        float var83 = var55;
                        if (var18 == 0) {
                           float var84 = S(var55 / 0.3F);
                           if (var6 > 0) {
                              var27 = 1.0F - var84;
                              if (var4) {
                                 var69 = 1.0F;
                                 if (var6 < 0) {
                                    break label302;
                                 }

                                 var26 = 1.0F - S(var55);
                                 if (var18 == 0) {
                                    break label267;
                                 }
                              }

                              var69 = -var24;
                              var84 = 0.62F;
                           }

                           var83 = dev.purxiy.core.asset.AssetListener_U.bezier(var84, 0.0F, 0.32F, 1.0F).apply(var55);
                        }

                        var69 *= var83;
                     }

                     var25 = var69;
                  }
               }

               var69 = var26;
            }

            if (var18 != 0) {
               break label308;
            }

            float var87;
            var10000 = (var87 = var69 - 0.003F) == 0.0F ? 0 : (var87 < 0.0F ? -1 : 1);
         }

         label247:
         if (var10000 > 0) {
            var69 = var25;
            if (var18 != 0) {
               break label308;
            }

            float var88;
            int var70 = (var88 = var25 - -var24) == 0.0F ? 0 : (var88 < 0.0F ? -1 : 1);
            if (var1 > 1L) {
               if (var70 <= 0) {
                  break label247;
               }

               var70 = (byte)var12;
            }

            D((byte)var70, var0, var19, var20, var13, var14, var25, var24, var26, var27, var21, var4);
         }

         var69 = var20;
      }

      float var29;
      float var30;
      float var32;
      float var33;
      float var34;
      float var35;
      float var36;
      float var37;
      float var38;
      float var39;
      float var40;
      float var41;
      float var42;
      label236: {
         label235: {
            label315: {
               float var31;
               float[] var56 = s(var69);
               var29 = var56[0];
               var30 = var56[1];
               var31 = o((short)var9, var10, var11, var30);
               var32 = var19 / 2.0F;
               var33 = var29 + var31;
               var34 = var30;
               var35 = 1.0F;
               var36 = 1.0F;
               var37 = var4 ? 0.2F : 0.22F + 0.2F * (float)Math.sin((double)(z * 1.6F));
               var38 = 0.0F;
               var39 = 0.0F;
               var40 = 0.0F;
               var41 = T((short)var15, var16, z);
               var71 = var23;
               label233:
               if (var18 == 0) {
                  if (var23 == 0) {
                     var71 = ((g) ? 1 : 0);
                     if (var18 != 0) {
                        break label233;
                     }

                     if (!g) {
                        var42 = S(z / 0.8F) * (1.0F - S((z - 0.9F) / 0.8F));
                        float var43 = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (z - 0.12F) / 0.9F)));
                        var35 = Math.min(1.0F, var43 * 1.25F);
                        var34 = var30 * (0.9F + 0.1F * var43);
                        var33 = var29 + var31 + (1.0F - var43) * var30 * 0.16F + (var30 - var34) * 0.5F;
                        var36 = S((z - 0.55F) / 0.7F);
                        var40 = S((z - 0.95F) / 0.6F);
                        var39 = R(z, 1.15F, 0.22F);
                        float var89;
                        var72 = (((var89 = var42 - 0.003F) == 0.0F ? 0 : (var89 < 0.0F ? -1 : 1)));
                        if (var6 > 0) {
                           if (var72 > 0) {
                              var0.glowCircle(
                                 var32,
                                 var29 + var30 * 0.55F,
                                 var30 * 0.3F * var42,
                                 var30 * (0.6F + 0.5F * var42),
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F * var42)
                              );
                           }

                           var72 = ((var18));
                        }

                        if (var1 < 0L) {
                           break label236;
                        }

                        if ((var72 == 0)) {
                           break label315;
                        }
                     }
                  }

                  var71 = var23;
               }

               if (var71 == 0) {
                  label317: {
                     label219: {
                        var42 = Math.min(1.0F, z / 0.85F);
                        class_437 var57 = class_310.method_1551().field_1755;
                        label218:
                        if (X) {
                           class_437 var73 = var57;
                           if (var18 == 0) {
                              if (var57 == null) {
                                 break label218;
                              }

                              var73 = var57;
                           }

                           float[] var44 = dev.purxiy.features.home.HomeTimeOfDay.logoSlot(var73);
                           if (var1 < 1L) {
                              break label317;
                           }

                           float var45 = dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(Math.max(0.0F, (var42 - 0.25F) / 0.75F));
                           var32 = h(var22.fromGui((double)var44[0]), var32, var45);
                           var33 = h(var22.fromGui((double)var44[1]), var29 + var31, var45);
                           var34 = h(var22.fromGui((double)var44[2]), var30, var45);
                           var38 = 1.0F - var45;
                           if (var18 == 0) {
                              break label219;
                           }
                        }

                        float var60 = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(var42);
                        var35 = var60;
                        var33 += (1.0F - var60) * var30 * 0.12F;
                     }

                     var69 = (z - 0.85F) / 0.5F;
                     if (var6 < 0) {
                        break label235;
                     }

                     var40 = S(var69);
                  }

                  if (var18 == 0) {
                     break label315;
                  }
               }

               label327: {
                  var42 = Math.min(1.0F, o / 1.35F);
                  byte var75 = var18;
                  var40 = 1.0F - S(o / 0.7F);
                  var37 *= 1.0F - S(var42);
                  class_437 var58 = class_310.method_1551().field_1755;
                  if (var1 > 1L) {
                     if (var18 != 0) {
                        break label327;
                     }

                     var75 = ((X) ? (byte)1 : (byte)0);
                  }

                  label182:
                  if (var75 != 0) {
                     class_437 var76 = var58;
                     if (var18 == 0) {
                        if (var58 == null) {
                           break label182;
                        }

                        var76 = var58;
                     }

                     label196: {
                        label195: {
                           label321: {
                              float[] var61 = dev.purxiy.features.home.HomeTimeOfDay.logoSlot(var76);
                              float var63 = dev.purxiy.core.asset.AssetListener_U.bezier(0.55F, 0.0F, 0.12F, 1.0F).apply(var42);
                              var32 = h(r, var22.fromGui((double)var61[0]), var63);
                              var33 = h(N, var22.fromGui((double)var61[1]), var63);
                              var69 = i;
                              if (var1 > 0L) {
                                 var34 = h(i, var22.fromGui((double)var61[2]), var63);
                                 var69 = S(o / 0.8F);
                                 if (var18 != 0) {
                                    break label321;
                                 }

                                 var38 = var69;
                                 var69 = var42;
                              }

                              float var90;
                              var72 = (((var90 = var69 - 1.0F) == 0.0F ? 0 : (var90 < 0.0F ? -1 : 1)));
                              if (var6 <= 0) {
                                 break label196;
                              }

                              if (var72 < 0) {
                                 break label195;
                              }

                              var69 = 0.0F;
                           }

                           var35 = var69;
                        }

                        var72 = ((var18));
                     }

                     if (var1 < 1L) {
                        break label236;
                     }

                     if ((var72 == 0)) {
                        break label315;
                     }
                  }

                  var32 = r;
                  var33 = N + var25 * 0.6F;
                  var34 = i;
               }

               var35 = 1.0F - S(o / 0.9F);
            }

            var69 = var35;
         }

         float var91;
         var72 = (((var91 = var69 - 0.003F) == 0.0F ? 0 : (var91 < 0.0F ? -1 : 1)));
      }

      byte var85 = var18;
      if (var6 > 0) {
         if (var18 == 0) {
            if (var72 > 0) {
               dev.purxiy.features.home.HomeISO885914.draw(var0, var32, var33, var34, var35, var36, var37, 0.9F, var21, var38, var41, var40, var39);
            }

            var72 = ((var23));
         }

         var85 = var18;
      }

      label165: {
         label322: {
            if (var85 == 0) {
               if ((var72) != 0) {
                  var69 = 1.0F;
                  if (var1 < 0L) {
                     break label165;
                  }

                  var42 = 1.0F - S(o / 0.32F);
                  if (var18 == 0) {
                     break label322;
                  }
               }

               var72 = ((g) ? 1 : 0);
            }

            var42 = (var72 != 0) ? S((z - 0.595F) / 0.4F) : S((z - 0.75F) / 0.5F);
         }

         var69 = 1.0F;
      }

      J = Math.min(var69, C == HomeDrippyloadingscreen.Inner_b.A ? 0.0F : J + var5 * 2.5F);
      if (var42 > 0.003F) {
         label150: {
            float var59 = C == HomeDrippyloadingscreen.Inner_b.A ? var3 : 1.0F;
            float var62 = Math.max(0.0F, Math.min(1.0F, O.target(var59).update(var5)));
            float var64 = Math.max(120.0F, Math.min(220.0F, var19 * 0.16F));
            float var46 = 3.0F;
            float var47 = var29 + dev.purxiy.features.home.HomeISO885914.height(var30) + var20 * 0.07F + var25;
            float var48 = C == HomeDrippyloadingscreen.Inner_b.F ? S(o / 0.32F) : 0.0F;
            float var49 = var64 * (1.0F - var48);
            float var50 = var19 / 2.0F - var49 / 2.0F;
            var0.pushAlpha(var42 * var26);
            var0.roundRect(var50, var47, var49, var46, var46 / 2.0F, a(28374, 3087283442765525515L ^ var7));
            float var51 = var49 * var62;
            var69 = var51;
            if (var18 == 0) {
               float var86 = 0.5F;
               if (var6 >= 0) {
                  if (!(var51 > 0.5F)) {
                     break label150;
                  }

                  var69 = 1.0F;
                  var86 = S(J) * 0.25F * (1.0F - (float)Math.sin((double)(z * 5.0F)));
               }

               var69 -= var86;
            }

            float var52 = var69;
            var0.glow(var50, var47, var51, var46, var46 / 2.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.38F * var52));
            var0.roundRectGradient(var50, var47, var51, var46, var46 / 2.0F, 0.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.PINK);
            float var53 = z * 0.55F % 1.4F - 0.2F;
            float var54 = var50 + var51 * var53;
            var0.pushClip(var50, var47, var51, var46, var46 / 2.0F);
            var0.roundRectGradient(var54 - 18.0F, var47, 18.0F, var46, 0.0F, 0.0F, a(5591, 2633617455693596940L ^ var7), a(3700, 385485971567678120L ^ var7));
            var0.roundRectGradient(var54, var47, 18.0F, var46, 0.0F, 0.0F, a(17706, 7203703478868433394L ^ var7), a(26643, 4807329267725366473L ^ var7));
            var0.popClip();
            var0.glowCircle(
               var50 + var51, var47 + var46 / 2.0F, 1.6F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(26906, 7321303976987456964L ^ var7)), 0.55F)
            );
         }

         var0.popAlpha();
      }
   }

   private static float T(short var0, long var1, float var3) {
      float var7 = var3 - 0.9F;
      boolean var6 = false;
      float var10000 = var7;
      if (!var6) {
         float var10001 = 0.0F;
         if (var0 >= 0) {
            if (var7 < 0.0F) {
               return -1.75F;
            }

            var10000 = var7 % 3.4F;
            var10001 = 1.3F;
         }

         var10000 /= var10001;
      }

      float var8 = var10000;
      var10000 = var8;
      if (!var6) {
         if (var8 >= 1.0F) {
            return -1.75F;
         }

         var10000 = S(var8);
      }

      return dev.purxiy.features.home.HomeISO885914.sweepAt(var10000);
   }

   private static void D(
      byte var0, dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, int var4, int var5, float var6, float var7, float var8, float var9, float var10, boolean var11
   ) {
      float var26 = 0.0F;
      long var12 = (long)var0 << 56 | (long)var4 << 32 >>> 8 | (long)var5 << 40 >>> 40;
      float var15 = var3;
      float var16 = var7 - var3;
      var1.push();
      var1.translate(0.0F, var6);
      boolean var14 = false;
      var1.pushAlpha(var8);
      g(var1, var2, 0.0F, var3, dev.purxiy.ui.theme.ThemeUniforms.tint(a(276, 6247546002925022274L ^ var12)), dev.purxiy.ui.theme.ThemeUniforms.tint(a(26053, 2641997411752806552L ^ var12)));
      int var17 = 0;

      label75: {
         dev.purxiy.gfx.GfxAlphaDepth var10000;
         float var10001;
         float var10002;
         float var10003;
         while (true) {
            if (var17 < a(8873, 4591358994832281591L ^ var12)) {
               float var18 = 1.0F - S((float)var17 / 10.0F);
               if (var0 < 0) {
                  break label75;
               }

               float var19 = 1.0F - S((float)(var17 + 1) / 10.0F);
               var10000 = var1;
               var10001 = var2;
               var10002 = var15;
               var10003 = var16;
               if (var14) {
                  break;
               }

               g(
                  var1,
                  var2,
                  var15 + var16 * (float)var17 / 10.0F,
                  var15 + var16 * (float)(var17 + 1) / 10.0F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(19119, 4703572171484440567L ^ var12)), var18),
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(19119, 4703572171484440567L ^ var12)), var19)
               );
               var17++;
               if (!var14) {
                  continue;
               }
            }

            var10000 = var1;
            var10001 = var2 * 0.5F;
            var10002 = var15 + var16 * 0.15F;
            var10003 = var2;
            if (var5 >= 0) {
               var10003 = var2 * 0.34F;
            }
            break;
         }

         var10000.glowCircle(var10001, var10002, var10003, var16 * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.12F));
      }

      float var23 = var11 ? 0.0F : 1.0F;
      var1.glowCircle(
         var2 * 0.18F + (float)Math.sin((double)var10 * 0.11) * 40.0F * var23,
         var3 * 0.22F + (float)Math.cos((double)var10 * 0.09) * 24.0F * var23,
         var3 * 0.26F,
         var3 * 0.46F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.3F)
      );
      var1.glowCircle(
         var2 * 0.84F + (float)Math.cos((double)var10 * 0.08) * 46.0F * var23,
         var3 * 0.82F + (float)Math.sin((double)var10 * 0.1) * 28.0F * var23,
         var3 * 0.28F,
         var3 * 0.46F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.15F)
      );
      var1.glowCircle(var2 * 0.5F, var3 * 0.46F, var3 * 0.2F, var3 * 0.42F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.16F));
      int var24 = 0;

      dev.purxiy.gfx.GfxAlphaDepth var27;
      label80: {
         float var28;
         while (true) {
            if (var24 < a(21387, 7761052150612147922L ^ var12)) {
               float var25 = E[var24];
               float var20 = V[var24] * var3;
               var26 = var20;
               if (!var14) {
                  var28 = var15;
                  if (var14) {
                     break;
                  }

                  var26 = var20 > var15 ? 1.0F - Math.min(1.0F, (var20 - var15) / (var16 * 0.6F)) : 1.0F;
               }

               float var21 = var26;
               float var22 = var11 ? 0.7F : 0.5F + 0.5F * (float)Math.sin((double)(var10 * (0.5F + var25 * 1.6F) + n[var24]));
               var1.circle(m[var24] * var2, var20, 0.4F + var25 * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, (0.06F + 0.45F * var22 * var25) * var21));
               var24++;
               if (!var14) {
                  continue;
               }
            }

            if (var0 < 0) {
               return;
            }

            var27 = var1;
            if (var4 >= 0) {
               if (var14) {
                  break label80;
               }

               var1.popAlpha();
               var27 = var1;
            }

            var27.pop();
            var26 = var9;
            var28 = 0.003F;
            break;
         }

         if (!(var26 > var28)) {
            return;
         }

         var27 = var1;
      }

      var27.roundRectRadial(
         -var2 * 0.15F, -var3 * 0.15F, var2 * 1.3F, var3 * 1.3F, 0.0F, 0, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(31900, 3074932102294671820L ^ var12), 0.42F * var8 * var9)
      );
   }

   private static void g(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, int var4, int var5) {
      var0.triangle(0.0F, var2, var1, var2, var1, var3, var4, var4, var5);
      var0.triangle(0.0F, var2, var1, var3, 0.0F, var3, var4, var5, var5);
   }

   public static boolean ownsLogo() {
      return Q != null && class_310.method_1551().method_18506() == Q && X && (C != HomeDrippyloadingscreen.Inner_b.F || !(o >= 1.35F));
   }

   public static float screenClock() {
      if (Q != null && !g && class_310.method_1551().method_18506() == Q) {
         return C == HomeDrippyloadingscreen.Inner_b.F ? o - 0.5F : -100.0F;
      } else {
         return Float.NaN;
      }
   }

   public static boolean holdsIntro() {
      return Q != null && !g && C != HomeDrippyloadingscreen.Inner_b.F && class_310.method_1551().method_18506() == Q;
   }

   static float sinceLanding() {
      if (Q != null && class_310.method_1551().method_18506() == Q) {
         return C == HomeDrippyloadingscreen.Inner_b.F ? o - 1.35F : -10.0F;
      } else {
         return Float.NaN;
      }
   }

   private static float S(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float R(float var0, float var1, float var2) {
      float var3 = (var0 - var1) / var2;
      return (float)Math.exp((double)(-var3 * var3));
   }

   private static float h(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "f¿¥ë\u001c\u0095\u00ad*\u0005\u0084ùI_@Ê\u000b_±|\u0089bzrK2µ\u0081y`\u001c\\qüé\u0015$7\u009f`\u0083cÙ§\u0085$'\fë¹\u008d+:\t\u0086xU\u009e\u008dWÈæ^";
      int var12 = "f¿¥ë\u001c\u0095\u00ad*\u0005\u0084ùI_@Ê\u000b_±|\u0089bzrK2µ\u0081y`\u001c\\qüé\u0015$7\u009f`\u0083cÙ§\u0085$'\fë¹\u008d+:\t\u0086xU\u009e\u008dWÈæ^"
         .length();
      char var9 = '4';
      int var19 = -1;

      label80:
      while (true) {
         String var10000 = var10.substring(++var19, var19 + var9);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label75: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var14 = 0;
               var39 = var25;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var25;
                  var10004 = var14;
               } else {
                  var39 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label75;
                  }

                  var49 = var25;
                  var10004 = var14;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var14 % 7) {
                     case 0 -> 43;
                     case 1 -> 87;
                     case 2 -> 36;
                     case 3 -> 85;
                     case 4 -> 121;
                     case 5 -> 76;
                     default -> 101;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var14;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var56;
                  if ((var19 += var9) >= var12) {
                     a = var13;
                     h = new String[4];
                     long var0 = 130574414914606L;
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "\u0095~)ÿ¢¹\u000eù\u0088\u0097ñ¾'rîZÛ½LKêf\u0096Þ®%NÁ\u0007¿\u001f6\u008fn\u009a®e\u0094cH\u008b~\u0011xkp%\u0000_\u009c5§ø uþ¨\u007f\n\u0092\tY\b;õ\u0005\u000f%\u000ep8À7tlb\u001d-~\f¾\u0015Ñr\bi½y\u009ay#óú\u0007¾Ý";
                     int var5 = "\u0095~)ÿ¢¹\u000eù\u0088\u0097ñ¾'rîZÛ½LKêf\u0096Þ®%NÁ\u0007¿\u001f6\u008fn\u009a®e\u0094cH\u008b~\u0011xkp%\u0000_\u009c5§ø uþ¨\u007f\n\u0092\tY\b;õ\u0005\u000f%\u000ep8À7tlb\u001d-~\f¾\u0015Ñr\bi½y\u009ay#óú\u0007¾Ý"
                        .length();
                     int var2 = 0;

                     label54:
                     while (true) {
                        int var32 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var6;
                        var32 = var3++;
                        long var45 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var0;
                           switch (var57) {
                              case 0:
                                 var21[var32] = var60;
                                 if (var2 >= var5) {
                                    l = var6;
                                    p = new Integer[14];
                                    short var22 = 8580;
                                    W = 130;
                                    short var23 = 10002;
                                    Z = 10;
                                    C = HomeDrippyloadingscreen.Inner_b.A;
                                    O = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 90.0F, 19.0F);
                                    m = new float[130];
                                    V = new float[130];
                                    E = new float[130];
                                    n = new float[130];

                                    for (int var15 = 0; var15 < 130; var15++) {
                                       m[var15] = dev.purxiy.features.home.HomeHelper_R.unit((long)var15 * 4L + 1L);
                                       V[var15] = dev.purxiy.features.home.HomeHelper_R.unit((long)var15 * 4L + 2L) * 1.12F;
                                       float var16 = dev.purxiy.features.home.HomeHelper_R.unit((long)var15 * 4L + 3L);
                                       E[var15] = 0.2F + 0.8F * var16 * var16;
                                       n[var15] = dev.purxiy.features.home.HomeHelper_R.unit((long)var15 * 4L + 4L) * (float) (Math.PI * 2);
                                    }

                                    x = 0.0F;
                                    j = new float[]{0.3F, 0.6F, 1.0F, 1.6F, 2.6F, 3.0F, 3.4F, 3.8F, 4.2F};
                                    B = new float[]{0.0F, 0.25F, 0.5F, 0.75F, 1.0F, 1.2F, 1.5F};
                                    break label80;
                                 }
                                 break;
                              default:
                                 var21[var32] = var60;
                                 if (var2 < var5) {
                                    continue label54;
                                 }

                                 var4 = "\u0003&[¦Ü\u0094Qc9Õ\u0016K£¨ÌÔ";
                                 var5 = "\u0003&[¦Ü\u0094Qc9Õ\u0016K£¨ÌÔ".length();
                                 var2 = 0;
                           }

                           int var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var6;
                           var32 = var3++;
                           var45 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  if (var11 >= var13.length) {
                     break label80;
                  }
                  var13[var11++] = var56;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label80;
                  }

                  var10 = "ïL5}I¶¶·\f\u0086\u00ad\u0093\u001c\u0013\n6\u00815ùGgs\u0097ÉiBèÒWÎÁ?b";
                  var12 = "ïL5}I¶¶·\f\u0086\u00ad\u0093\u001c\u0013\n6\u00815ùGgs\u0097ÉiBèÒWÎÁ?b".length();
                  var9 = '\r';
                  var19 = -1;
            }

            var10000 = var10.substring(++var19, var19 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 2897) & 65535;
      if (h[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 164;
            case 1 -> 217;
            case 2 -> 232;
            case 3 -> 13;
            case 4 -> 66;
            case 5 -> 142;
            case 6 -> 4;
            case 7 -> 53;
            case 8 -> 82;
            case 9 -> 153;
            case 10 -> 238;
            case 11 -> 157;
            case 12 -> 24;
            case 13 -> 124;
            case 14 -> 137;
            case 15 -> 102;
            case 16 -> 45;
            case 17 -> 3;
            case 18 -> 42;
            case 19 -> 99;
            case 20 -> 246;
            case 21 -> 118;
            case 22 -> 61;
            case 23 -> 37;
            case 24 -> 81;
            case 25 -> 180;
            case 26 -> 242;
            case 27 -> 69;
            case 28 -> 224;
            case 29 -> 177;
            case 30 -> 255;
            case 31 -> 107;
            case 32 -> 229;
            case 33 -> 165;
            case 34 -> 119;
            case 35 -> 241;
            case 36 -> 162;
            case 37 -> 22;
            case 38 -> 18;
            case 39 -> 76;
            case 40 -> 9;
            case 41 -> 28;
            case 42 -> 133;
            case 43 -> 197;
            case 44 -> 143;
            case 45 -> 150;
            case 46 -> 16;
            case 47 -> 129;
            case 48 -> 189;
            case 49 -> 252;
            case 50 -> 96;
            case 51 -> 216;
            case 52 -> 212;
            case 53 -> 14;
            case 54 -> 250;
            case 55 -> 209;
            case 56 -> 214;
            case 57 -> 183;
            case 58 -> 188;
            case 59 -> 222;
            case 60 -> 7;
            case 61 -> 2;
            case 62 -> 21;
            case 63 -> 110;
            case 64 -> 89;
            case 65 -> 145;
            case 66 -> 106;
            case 67 -> 199;
            case 68 -> 48;
            case 69 -> 93;
            case 70 -> 208;
            case 71 -> 237;
            case 72 -> 185;
            case 73 -> 240;
            case 74 -> 182;
            case 75 -> 47;
            case 76 -> 40;
            case 77 -> 105;
            case 78 -> 223;
            case 79 -> 228;
            case 80 -> 158;
            case 81 -> 20;
            case 82 -> 151;
            case 83 -> 15;
            case 84 -> 226;
            case 85 -> 235;
            case 86 -> 236;
            case 87 -> 11;
            case 88 -> 103;
            case 89 -> 104;
            case 90 -> 36;
            case 91 -> 231;
            case 92 -> 196;
            case 93 -> 70;
            case 94 -> 97;
            case 95 -> 72;
            case 96 -> 0;
            case 97 -> 98;
            case 98 -> 55;
            case 99 -> 206;
            case 100 -> 87;
            case 101 -> 75;
            case 102 -> 123;
            case 103 -> 154;
            case 104 -> 218;
            case 105 -> 121;
            case 106 -> 191;
            case 107 -> 17;
            case 108 -> 58;
            case 109 -> 126;
            case 110 -> 244;
            case 111 -> 19;
            case 112 -> 91;
            case 113 -> 169;
            case 114 -> 120;
            case 115 -> 62;
            case 116 -> 175;
            case 117 -> 192;
            case 118 -> 111;
            case 119 -> 152;
            case 120 -> 213;
            case 121 -> 233;
            case 122 -> 234;
            case 123 -> 33;
            case 124 -> 130;
            case 125 -> 12;
            case 126 -> 136;
            case 127 -> 140;
            case 128 -> 31;
            case 129 -> 128;
            case 130 -> 251;
            case 131 -> 253;
            case 132 -> 248;
            case 133 -> 56;
            case 134 -> 29;
            case 135 -> 243;
            case 136 -> 50;
            case 137 -> 219;
            case 138 -> 59;
            case 139 -> 125;
            case 140 -> 156;
            case 141 -> 132;
            case 142 -> 108;
            case 143 -> 249;
            case 144 -> 139;
            case 145 -> 220;
            case 146 -> 74;
            case 147 -> 190;
            case 148 -> 161;
            case 149 -> 168;
            case 150 -> 5;
            case 151 -> 203;
            case 152 -> 187;
            case 153 -> 186;
            case 154 -> 83;
            case 155 -> 239;
            case 156 -> 71;
            case 157 -> 10;
            case 158 -> 84;
            case 159 -> 79;
            case 160 -> 27;
            case 161 -> 149;
            case 162 -> 112;
            case 163 -> 122;
            case 164 -> 90;
            case 165 -> 204;
            case 166 -> 101;
            case 167 -> 141;
            case 168 -> 67;
            case 169 -> 172;
            case 170 -> 173;
            case 171 -> 49;
            case 172 -> 247;
            case 173 -> 198;
            case 174 -> 146;
            case 175 -> 68;
            case 176 -> 160;
            case 177 -> 245;
            case 178 -> 1;
            case 179 -> 73;
            case 180 -> 195;
            case 181 -> 51;
            case 182 -> 44;
            case 183 -> 6;
            case 184 -> 64;
            case 185 -> 215;
            case 186 -> 26;
            case 187 -> 147;
            case 188 -> 35;
            case 189 -> 211;
            case 190 -> 144;
            case 191 -> 23;
            case 192 -> 30;
            case 193 -> 230;
            case 194 -> 163;
            case 195 -> 60;
            case 196 -> 116;
            case 197 -> 194;
            case 198 -> 127;
            case 199 -> 135;
            case 200 -> 117;
            case 201 -> 34;
            case 202 -> 179;
            case 203 -> 43;
            case 204 -> 202;
            case 205 -> 171;
            case 206 -> 85;
            case 207 -> 174;
            case 208 -> 115;
            case 209 -> 200;
            case 210 -> 78;
            case 211 -> 167;
            case 212 -> 92;
            case 213 -> 88;
            case 214 -> 155;
            case 215 -> 184;
            case 216 -> 205;
            case 217 -> 54;
            case 218 -> 80;
            case 219 -> 41;
            case 220 -> 57;
            case 221 -> 225;
            case 222 -> 114;
            case 223 -> 63;
            case 224 -> 8;
            case 225 -> 131;
            case 226 -> 193;
            case 227 -> 166;
            case 228 -> 100;
            case 229 -> 207;
            case 230 -> 86;
            case 231 -> 221;
            case 232 -> 210;
            case 233 -> 138;
            case 234 -> 65;
            case 235 -> 94;
            case 236 -> 254;
            case 237 -> 181;
            case 238 -> 134;
            case 239 -> 176;
            case 240 -> 32;
            case 241 -> 201;
            case 242 -> 39;
            case 243 -> 95;
            case 244 -> 148;
            case 245 -> 77;
            case 246 -> 159;
            case 247 -> 52;
            case 248 -> 25;
            case 249 -> 38;
            case 250 -> 113;
            case 251 -> 109;
            case 252 -> 170;
            case 253 -> 227;
            case 254 -> 46;
            default -> 178;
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

         h[var3] = new String(var4).intern();
      }

      return h[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15358;
      if (p[var3] == null) {
         p[var3] = (int)(l[var3] ^ var1);
      }

      return p[var3];
   }

   private static enum Inner_b {
      A(),
      w(),
      F;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "!g\n\u000b\u001d:b\u0007!m\n\u0019\u001d:b\t+k\u0005\u0014\u0007<l#e";
         int var5 = "!g\n\u000b\u001d:b\u0007!m\n\u0019\u001d:b\t+k\u0005\u0014\u0007<l#e".length();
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
                     case 0 -> 109;
                     case 1 -> 34;
                     case 2 -> 75;
                     case 3 -> 93;
                     case 4 -> 84;
                     case 5 -> 116;
                     default -> 37;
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
