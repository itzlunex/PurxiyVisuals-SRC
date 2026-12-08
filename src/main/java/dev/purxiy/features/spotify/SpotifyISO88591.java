package dev.purxiy.features.spotify;

import org.joml.Matrix3x2f;

final class SpotifyISO88591 {
   static final float h = 29.44F;
   static final float i = 0.46F;
   static final float t = 0.055F;
   static final float q = 0.5F;
   static final float O = 0.6F;
   static final float H = 0.045F;
   static final float u = 0.34F;
   static final float K = 0.02F;
   static final float I = 0.62F;
   static final float f = 0.06F;
   static final float J = 1.1F;
   static final float N = 0.3F;
   static final float l = 0.52F;
   static final float d = 0.04F;
   static final float E = 0.6F;
   static final float o = 0.72F;
   static final float b = 0.3F;
   static final float M = 0.02F;
   static final int s;
   static final int R;
   static final int g;
   private static final float x = 64.0F;
   private static final long[] a;
   private static final Integer[] c;

   private SpotifyISO88591() {
   }

   static float leaveTime(SpotifyInstrumental.Inner_m<?> var0) {
      int var1 = Math.max(3, var0.t.o.length);
      return var0.U ? 0.3F + (float)var1 * 0.02F : 0.6F + (float)var1 * 0.045F;
   }

   static float breakTime(SpotifyHelper_GY.Inner_h<?> var0) {
      return (0.52F + (float)Math.max(0, var0.letters().length - 1) * 0.04F) * (var0.z ? 0.6F : 1.0F);
   }

   static float standHeight(SpotifyHelper_GY.Inner_h<?> var0) {
      return 0.06F + var0.inkBelow() + var0.inkAbove();
   }

   static float presence(SpotifyInstrumental.Inner_m<?> var0, double var1, float var3, SpotifyISO88591.Inner_o var4) {
      SpotifyInstrumental.Inner_n var5 = var0.t;
      float var6 = Float.isNaN(var0.q) ? var0.K : var0.q;
      boolean var7 = var4.B || var5.k == SpotifyInstrumental.Inner_a.M;
      float var8 = 0.0F;

      for (int var9 = 0; var9 < var5.o.length; var9++) {
         float var10 = reveal(var0, var9, var1, var3, var6, var7);
         var8 = Math.max(var8, ease(var10) * (1.0F - smooth(leave(var0, var9, var3))));
      }

      return var8 * var0.j;
   }

   static float presence(SpotifyHelper_GY.Inner_h<?> var0, float var1) {
      float var2 = ease((var1 - var0.P) / (0.34F + 0.5F * (float)var0.letters().length * 0.02F));
      float var3 = var0.leaving() ? smooth((var1 - var0.e) / (var0.z ? breakTime(var0) : 0.3F)) : 0.0F;
      return var2 * (1.0F - var3) * (0.72F + 0.27999997F * var0.V);
   }

   static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, SpotifyInstrumental.Inner_m<?> var1, double var2, float var4, SpotifyISO88591.Inner_o var5) {
      long var6 = 117080994534010L;
      long var10001 = var6 ^ 22448238154953L;
      int var8 = (int)((var6 ^ 22448238154953L) >>> 48);
      int var9 = (int)((var6 ^ 22448238154953L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      dev.purxiy.core.i18n.I18n.pause();

      try {
         l(var0, (char)var8, var1, var2, var9, var4, (char)var10, var5);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void l(dev.purxiy.gfx.GfxAlphaDepth var0, char var1, SpotifyInstrumental.Inner_m var2, double var3, int var5, float var6, char var7, SpotifyISO88591.Inner_o var8) {
      float var76 = 0.0F;
      float var80 = 0.0F;
      boolean var78 = false;
      SpotifyInstrumental.Inner_n var79 = null;
      byte var83 = 0;
      float var84 = 0.0F;
      byte var86 = 0;
      float var88 = 0.0F;
      long var9;
      long var11;
      long var13;
      byte var15;
      SpotifyInstrumental.Inner_n var16;
      int var17;
      int var10000;
      var9 = (long)var1 << 48 | (long)var5 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      var11 = var9 ^ 40044224678216L;
      var13 = var9 ^ 9498333214388L;
      var16 = var2.t;
      var15 = 0;
      var17 = var16.k == SpotifyInstrumental.Inner_a.M ? 1 : 0;
      var10000 = ((var8.B) ? 1 : 0);
      label777:
      if (var15 == 0) {
         if (!var8.B) {
            var10000 = var17;
            if (var15 != 0) {
               break label777;
            }

            if (var17 == 0) {
               var10000 = 0;
               break label777;
            }
         }

         var10000 = 1;
      }

      int var18;
      float var19;
      float var20;
      label769: {
         var18 = var10000;
         var19 = -var16.C * 64.0F / 2.0F;
         var20 = 69.12F;
         SpotifyInstrumental.Inner_m var75 = var2;
         if (var15 == 0) {
            var76 = var2.q;
            if (var5 < 0) {
               break label769;
            }

            if (Float.isNaN(var2.q)) {
               var76 = var2.K;
               break label769;
            }

            var75 = var2;
         }

         var76 = var75.q;
      }

      float var21;
      label761: {
         label782: {
            var21 = var76;
            SpotifyInstrumental.Inner_m var77 = var2;
            if (var15 == 0) {
               if (var2.g != 0) {
                  break label782;
               }

               var77 = var2;
            }

            var78 = var77.leaving();
            if (var15 != 0) {
               break label761;
            }

            if (!var78) {
               var78 = true;
               break label761;
            }
         }

         var78 = false;
      }

      boolean var22;
      label750: {
         label749: {
            var22 = var78;
            if (var8.B) {
               var79 = var16;
               if (var15 != 0) {
                  break label749;
               }

               if (var16.h != null) {
                  var79 = var16;
                  break label749;
               }
            }

            var80 = Float.MAX_VALUE;
            break label750;
         }

         var80 = dev.purxiy.features.spotify.SpotifyISO885914.position(var79.h, var16.s, (long)var3);
      }

      float var23 = var80;
      float var24 = U(var0);
      float var25 = 0.01F * var24;
      float var26 = 0.1F * var24;
      float var27 = 0.02F * var24;
      float var28 = 0.09F * var24;
      int var29 = dev.purxiy.gfx.GfxHelper_L.lerp(var8.g, -1, 0.4F);
      int var30 = 0;

      while (true) {
         if (var30 < var16.U.length) {
            float var31 = 0.0F;
            var10000 = var15;
            if (var7 <= 0) {
               break;
            }

            float var32 = 0.0F;
            float var33 = 0.0F;
            if (var15 != 0) {
               var10000 = var30;
               break;
            }

            int var34 = 0;

            label785: {
               label786: {
                  label732: {
                     label731: {
                        while (true) {
                           if (var34 < var16.o.length) {
                              var10000 = var15;
                              if (var7 >= 0) {
                                 if (var15 != 0) {
                                    break;
                                 }

                                 var10000 = var16.Q[var34];
                              }

                              label789: {
                                 label790: {
                                    label723: {
                                       if (var1 >= 0) {
                                          if (var10000 == var30) {
                                             break label723;
                                          }

                                          var10000 = var15;
                                       }

                                       if (var10000 == 0) {
                                          break label790;
                                       }
                                    }

                                    float var35 = ease(reveal(var2, var34, var3, var6, var21, (var18 != 0)));
                                    var83 = var15;
                                    if (var7 <= 0) {
                                       break label789;
                                    }

                                    float var36 = smooth(leave(var2, var34, var6));
                                    if (var15 != 0) {
                                       var83 = var15;
                                       break label789;
                                    }

                                    float var37 = var35 * (1.0F - var36);
                                    if (var5 > 0) {
                                       if (var37 > 0.002F) {
                                          var31 = Math.max(var31, var16.E[var34] + var16.W[var34] * var35);
                                          var32 = Math.max(var32, var37);
                                          var33 = Math.max(var33, var37 * w(var16, var34, var23, var13));
                                       }
                                    } else {
                                       var33 = var37;
                                    }
                                 }

                                 var34++;
                                 var83 = var15;
                              }

                              if (var83 == 0) {
                                 continue;
                              }
                           }

                           var84 = var32;
                           if (var1 < 0) {
                              break label731;
                           }

                           if (var15 != 0) {
                              break label732;
                           }

                           float var95;
                           var10000 = (var95 = var32 - 0.002F) == 0.0F ? 0 : (var95 < 0.0F ? -1 : 1);
                           if (var5 > 0) {
                              if (var10000 > 0) {
                                 break;
                              }

                              var10000 = var15;
                           }

                           if (var10000 == 0) {
                              break label786;
                           }
                           break;
                        }

                        var84 = -var16.i[var30];
                     }

                     var84 /= 2.0F;
                  }

                  float var54 = var84;
                  var86 = var15;
                  if (var7 < 0) {
                     break label785;
                  }

                  float var56 = var19 + ((float)var30 + 0.5F) * var20;
                  if (var15 != 0) {
                     var86 = var15;
                     break label785;
                  }

                  float var60 = var8.o * var2.j * var32;
                  var0.shadow(
                     var54 - 11.52F,
                     var56 - 32.0F,
                     var31 + 23.04F,
                     64.0F,
                     32.0F,
                     44.8F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(7307, 6793744336242743691L ^ var9)), 0.2F * var8.k * (1.0F - 0.6F * var8.L) * var60)
                  );
                  boolean var87 = var8.J;
                  if (var5 > 0) {
                     if (!var8.J) {
                        break label786;
                     }

                     var87 = var22;
                  }

                  if (var87) {
                     var0.glow(
                        var54 - 6.4F,
                        var56 - 21.76F,
                        var31 + 12.8F,
                        43.52F,
                        21.76F,
                        57.6F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(var8.g, (0.1F + 0.22F * var8.L) * var60 * var33)
                     );
                  }
               }

               var30++;
               var86 = var15;
            }

            if (var86 == 0) {
               continue;
            }
         }

         if (var7 >= 0) {
            var30 = 0;
         }

         var10000 = var30;
         break;
      }

      while (true) {
         float var47;
         if (var10000 < var16.o.length) {
            var47 = reveal(var2, var30, var3, var6, var21, (var18 != 0));
            if (var15 != 0) {
               break;
            }
         } else {
            if (var7 > 0) {
               if (var16.l != null) {
                  float var46 = clamp01((var6 - var21 - ((float)var16.o.length * 0.055F + 0.2F)) / 0.46F);
                  var47 = var8.o * var2.j * ease(var46) * (1.0F - smooth(leave(var2, var16.o.length, var6)));
                  float var93 = var47;
                  if (var15 == 0) {
                     float var94 = 0.002F;
                     if (var7 > 0) {
                        if (!(var47 > 0.002F)) {
                           break;
                        }

                        var93 = var19 + (float)var16.U.length * var20 + 21.76F;
                        var94 = (1.0F - ease(var46)) * 0.08F * 64.0F;
                     }

                     var93 -= var94;
                  }

                  float var52 = var93;
                  var0.textGlow(
                     dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                     var16.l,
                     -(1.0F - ease(var46)) * 0.2F * 64.0F,
                     var52 + 1.92F,
                     29.44F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4876, 8998275397927835149L ^ var9)), 0.6F * var8.k * var47),
                     dev.purxiy.gfx.font.FontMode2.CENTER,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F,
                     var25 * 0.6F,
                     var26 * 0.6F
                  );
                  var0.text(
                     dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                     var16.l,
                     -(1.0F - ease(var46)) * 0.2F * 64.0F,
                     var52,
                     29.44F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(16049, 663150066629819314L ^ var9)), var47),
                     dev.purxiy.gfx.font.FontMode2.CENTER,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F
                  );
               }
               break;
            }

            var47 = reveal(var2, var30, var3, var6, var21, (var18 != 0));
            if (var15 != 0) {
               break;
            }
         }

         while (true) {
            label793: {
               var88 = var47;
               label672:
               if (var15 == 0) {
                  float var96;
                  var10000 = (var96 = var47 - 0.0F) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1);
                  if (var5 > 0) {
                     if (var10000 > 0) {
                        var88 = ease(var47);
                        break label672;
                     }

                     var10000 = var15;
                  }

                  if (var7 <= 0) {
                     if (var10000 == 0) {
                        break;
                     }
                     break label793;
                  }

                  if (var10000 == 0) {
                     var30++;
                     if (var15 == 0) {
                        break;
                     }
                     break label793;
                  }

                  var88 = ease(var47);
               }

               float var50 = var88;
               float var53 = smooth(leave(var2, var30, var6));
               float var55 = var8.o * var2.j * var50 * (1.0F - var53);
               float var97;
               var10000 = (var97 = var55 - 0.002F) == 0.0F ? 0 : (var97 < 0.0F ? -1 : 1);
               String var38;
               float var39;
               float var41;
               float var61;
               float var62;
               if (var15 == 0) {
                  if (var10000 <= 0) {
                     if (var1 < 0) {
                        if (var15 == 0) {
                           break;
                        }
                        break label793;
                     }

                     if (var15 == 0) {
                        var30++;
                        if (var15 == 0) {
                           break;
                        }
                        break label793;
                     }

                     int var57 = var16.Q[var30];
                     var61 = -var16.i[var57] / 2.0F + var16.E[var30] - (1.0F - var50) * 0.32F * 64.0F + var53 * 0.16F * 64.0F;
                     var62 = var19 + ((float)var57 + 0.5F) * var20 - (1.0F - var50) * 0.1F * 64.0F - var53 * 0.06F * 64.0F;
                     var38 = var16.o[var30];
                     var39 = w(var16, var30, var23, var13);
                     float var40 = var47 * 0.46F;
                     var41 = var18 != 0 ? 0.0F : (float)Math.exp((double)(-var40 / 0.5F * 2.2F)) * (1.0F - var53);
                     float var42 = (var8.Y ? 0.3F : 0.42F) * var8.k * (1.0F - 0.5F * var8.L) * var55;
                     var0.textGlow(
                        SpotifyInstrumental.T,
                        var38,
                        var61,
                        var62 + (var8.Y ? 0.02F : 0.04F) * 64.0F,
                        64.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4876, 8998275397927835149L ^ var9)), var42),
                        dev.purxiy.gfx.font.FontMode2.LEFT,
                        dev.purxiy.gfx.font.FontMode.MIDDLE,
                        0.0F,
                        var25,
                        var26
                     );
                     var10000 = ((var8.J) ? 1 : 0);
                     if (var15 == 0) {
                        if (var8.J) {
                           float var43 = (var22 ? 0.3F + 0.25F * var8.L + 0.55F * var41 : 0.1F) * Math.max(var39, var41);
                           float var98;
                           var10000 = (var98 = var43 - 0.01F) == 0.0F ? 0 : (var98 < 0.0F ? -1 : 1);
                           if (var15 == 0) {
                              if (var10000 > 0) {
                                 var0.textGlow(
                                    SpotifyInstrumental.T,
                                    var38,
                                    var61,
                                    var62,
                                    64.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(var29, var43 * var55),
                                    dev.purxiy.gfx.font.FontMode2.LEFT,
                                    dev.purxiy.gfx.font.FontMode.MIDDLE,
                                    0.0F,
                                    var27,
                                    var28
                                 );
                              }

                              var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                                 dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                                 dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                                 Math.min(1.0F, 0.25F + var2.j)
                              );
                           }
                        } else {
                           var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                              Math.min(1.0F, 0.25F + var2.j)
                           );
                        }
                     }
                  } else {
                     int var58 = var16.Q[var30];
                     var61 = -var16.i[var58] / 2.0F + var16.E[var30] - (1.0F - var50) * 0.32F * 64.0F + var53 * 0.16F * 64.0F;
                     var62 = var19 + ((float)var58 + 0.5F) * var20 - (1.0F - var50) * 0.1F * 64.0F - var53 * 0.06F * 64.0F;
                     var38 = var16.o[var30];
                     var39 = w(var16, var30, var23, var13);
                     float var63 = var47 * 0.46F;
                     var41 = var18 != 0 ? 0.0F : (float)Math.exp((double)(-var63 / 0.5F * 2.2F)) * (1.0F - var53);
                     float var65 = (var8.Y ? 0.3F : 0.42F) * var8.k * (1.0F - 0.5F * var8.L) * var55;
                     var0.textGlow(
                        SpotifyInstrumental.T,
                        var38,
                        var61,
                        var62 + (var8.Y ? 0.02F : 0.04F) * 64.0F,
                        64.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4876, 8998275397927835149L ^ var9)), var65),
                        dev.purxiy.gfx.font.FontMode2.LEFT,
                        dev.purxiy.gfx.font.FontMode.MIDDLE,
                        0.0F,
                        var25,
                        var26
                     );
                     var10000 = ((var8.J) ? 1 : 0);
                     if (var15 == 0) {
                        if (var8.J) {
                           float var67 = (var22 ? 0.3F + 0.25F * var8.L + 0.55F * var41 : 0.1F) * Math.max(var39, var41);
                           float var99;
                           var10000 = (var99 = var67 - 0.01F) == 0.0F ? 0 : (var99 < 0.0F ? -1 : 1);
                           if (var15 == 0) {
                              if (var10000 > 0) {
                                 var0.textGlow(
                                    SpotifyInstrumental.T,
                                    var38,
                                    var61,
                                    var62,
                                    64.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(var29, var67 * var55),
                                    dev.purxiy.gfx.font.FontMode2.LEFT,
                                    dev.purxiy.gfx.font.FontMode.MIDDLE,
                                    0.0F,
                                    var27,
                                    var28
                                 );
                              }

                              var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                                 dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                                 dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                                 Math.min(1.0F, 0.25F + var2.j)
                              );
                           }
                        } else {
                           var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                              Math.min(1.0F, 0.25F + var2.j)
                           );
                        }
                     }
                  }
               } else {
                  int var59 = var10000;
                  var61 = -var16.i[var59] / 2.0F + var16.E[var30] - (1.0F - var50) * 0.32F * 64.0F + var53 * 0.16F * 64.0F;
                  var62 = var19 + ((float)var59 + 0.5F) * var20 - (1.0F - var50) * 0.1F * 64.0F - var53 * 0.06F * 64.0F;
                  var38 = var16.o[var30];
                  var39 = w(var16, var30, var23, var13);
                  float var64 = var47 * 0.46F;
                  var41 = var18 != 0 ? 0.0F : (float)Math.exp((double)(-var64 / 0.5F * 2.2F)) * (1.0F - var53);
                  float var66 = (var8.Y ? 0.3F : 0.42F) * var8.k * (1.0F - 0.5F * var8.L) * var55;
                  var0.textGlow(
                     SpotifyInstrumental.T,
                     var38,
                     var61,
                     var62 + (var8.Y ? 0.02F : 0.04F) * 64.0F,
                     64.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4876, 8998275397927835149L ^ var9)), var66),
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F,
                     var25,
                     var26
                  );
                  var10000 = ((var8.J) ? 1 : 0);
                  if (var15 == 0) {
                     if (var8.J) {
                        float var68 = (var22 ? 0.3F + 0.25F * var8.L + 0.55F * var41 : 0.1F) * Math.max(var39, var41);
                        float var100;
                        var10000 = (var100 = var68 - 0.01F) == 0.0F ? 0 : (var100 < 0.0F ? -1 : 1);
                        if (var15 == 0) {
                           if (var10000 > 0) {
                              var0.textGlow(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(var29, var68 * var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F,
                                 var27,
                                 var28
                              );
                           }

                           var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                              dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                              Math.min(1.0F, 0.25F + var2.j)
                           );
                        }
                     } else {
                        var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(
                           dev.purxiy.ui.theme.ThemeUniforms.tint(a(13981, 4169926143716111259L ^ var9)),
                           dev.purxiy.ui.theme.ThemeUniforms.tint(a(2550, 7953658874444123379L ^ var9)),
                           Math.min(1.0F, 0.25F + var2.j)
                        );
                     }
                  }
               }

               int var69 = var10000;
               if (var1 >= 0) {
                  if (var15 == 0) {
                     if (var8.B) {
                        if (var15 == 0) {
                           if (var17 == 0) {
                              if (var15 == 0) {
                                 if (var39 < 1.0F) {
                                    if (var16.h != null) {
                                       float var44 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                                       if (var1 >= 0) {
                                          var0.textSweep(
                                             SpotifyInstrumental.T,
                                             var38,
                                             var61,
                                             var62,
                                             64.0F,
                                             dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                                             dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                                             var44,
                                             32.0F,
                                             dev.purxiy.gfx.font.FontMode2.LEFT,
                                             dev.purxiy.gfx.font.FontMode.MIDDLE,
                                             0.0F
                                          );
                                          if (var15 != 0) {
                                             var0.text(
                                                SpotifyInstrumental.T,
                                                var38,
                                                var61,
                                                var62,
                                                64.0F,
                                                dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                                dev.purxiy.gfx.font.FontMode2.LEFT,
                                                dev.purxiy.gfx.font.FontMode.MIDDLE,
                                                0.0F
                                             );
                                             var30++;
                                             if (var15 == 0) {
                                                break;
                                             }
                                          } else {
                                             var30++;
                                             if (var15 == 0) {
                                                break;
                                             }
                                          }
                                       } else if (var15 == 0) {
                                          break;
                                       }
                                    } else {
                                       var0.text(
                                          SpotifyInstrumental.T,
                                          var38,
                                          var61,
                                          var62,
                                          64.0F,
                                          dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                          dev.purxiy.gfx.font.FontMode2.LEFT,
                                          dev.purxiy.gfx.font.FontMode.MIDDLE,
                                          0.0F
                                       );
                                       var30++;
                                       if (var15 == 0) {
                                          break;
                                       }
                                    }
                                 } else {
                                    var0.text(
                                       SpotifyInstrumental.T,
                                       var38,
                                       var61,
                                       var62,
                                       64.0F,
                                       dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                       dev.purxiy.gfx.font.FontMode2.LEFT,
                                       dev.purxiy.gfx.font.FontMode.MIDDLE,
                                       0.0F
                                    );
                                    var30++;
                                    if (var15 == 0) {
                                       break;
                                    }
                                 }
                              } else {
                                 var30++;
                                 if (var15 == 0) {
                                    break;
                                 }
                              }
                           } else {
                              var0.text(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F
                              );
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           }
                        } else if (var17 < 0) {
                           if (var16.h != null) {
                              float var70 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                              if (var1 >= 0) {
                                 var0.textSweep(
                                    SpotifyInstrumental.T,
                                    var38,
                                    var61,
                                    var62,
                                    64.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                                    var70,
                                    32.0F,
                                    dev.purxiy.gfx.font.FontMode2.LEFT,
                                    dev.purxiy.gfx.font.FontMode.MIDDLE,
                                    0.0F
                                 );
                                 if (var15 != 0) {
                                    var0.text(
                                       SpotifyInstrumental.T,
                                       var38,
                                       var61,
                                       var62,
                                       64.0F,
                                       dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                       dev.purxiy.gfx.font.FontMode2.LEFT,
                                       dev.purxiy.gfx.font.FontMode.MIDDLE,
                                       0.0F
                                    );
                                    var30++;
                                    if (var15 == 0) {
                                       break;
                                    }
                                 } else {
                                    var30++;
                                    if (var15 == 0) {
                                       break;
                                    }
                                 }
                              } else if (var15 == 0) {
                                 break;
                              }
                           } else {
                              var0.text(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F
                              );
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           }
                        } else {
                           var0.text(
                              SpotifyInstrumental.T,
                              var38,
                              var61,
                              var62,
                              64.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                              dev.purxiy.gfx.font.FontMode2.LEFT,
                              dev.purxiy.gfx.font.FontMode.MIDDLE,
                              0.0F
                           );
                           var30++;
                           if (var15 == 0) {
                              break;
                           }
                        }
                     } else {
                        var0.text(
                           SpotifyInstrumental.T,
                           var38,
                           var61,
                           var62,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.MIDDLE,
                           0.0F
                        );
                        var30++;
                        if (var15 == 0) {
                           break;
                        }
                     }
                  } else if (var15 == 0) {
                     if (!var8.B) {
                        if (var15 == 0) {
                           if (var39 < 1.0F) {
                              if (var16.h != null) {
                                 float var71 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                                 if (var1 >= 0) {
                                    var0.textSweep(
                                       SpotifyInstrumental.T,
                                       var38,
                                       var61,
                                       var62,
                                       64.0F,
                                       dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                                       dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                                       var71,
                                       32.0F,
                                       dev.purxiy.gfx.font.FontMode2.LEFT,
                                       dev.purxiy.gfx.font.FontMode.MIDDLE,
                                       0.0F
                                    );
                                    if (var15 != 0) {
                                       var0.text(
                                          SpotifyInstrumental.T,
                                          var38,
                                          var61,
                                          var62,
                                          64.0F,
                                          dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                          dev.purxiy.gfx.font.FontMode2.LEFT,
                                          dev.purxiy.gfx.font.FontMode.MIDDLE,
                                          0.0F
                                       );
                                       var30++;
                                       if (var15 == 0) {
                                          break;
                                       }
                                    } else {
                                       var30++;
                                       if (var15 == 0) {
                                          break;
                                       }
                                    }
                                 } else if (var15 == 0) {
                                    break;
                                 }
                              } else {
                                 var0.text(
                                    SpotifyInstrumental.T,
                                    var38,
                                    var61,
                                    var62,
                                    64.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                    dev.purxiy.gfx.font.FontMode2.LEFT,
                                    dev.purxiy.gfx.font.FontMode.MIDDLE,
                                    0.0F
                                 );
                                 var30++;
                                 if (var15 == 0) {
                                    break;
                                 }
                              }
                           } else {
                              var0.text(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F
                              );
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           }
                        } else {
                           var30++;
                           if (var15 == 0) {
                              break;
                           }
                        }
                     } else {
                        var0.text(
                           SpotifyInstrumental.T,
                           var38,
                           var61,
                           var62,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.MIDDLE,
                           0.0F
                        );
                        var30++;
                        if (var15 == 0) {
                           break;
                        }
                     }
                  } else if ((var8.B ? 1 : 0) < 0) {
                     if (var16.h != null) {
                        float var72 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                        if (var1 >= 0) {
                           var0.textSweep(
                              SpotifyInstrumental.T,
                              var38,
                              var61,
                              var62,
                              64.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                              var72,
                              32.0F,
                              dev.purxiy.gfx.font.FontMode2.LEFT,
                              dev.purxiy.gfx.font.FontMode.MIDDLE,
                              0.0F
                           );
                           if (var15 != 0) {
                              var0.text(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F
                              );
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           } else {
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           }
                        } else if (var15 == 0) {
                           break;
                        }
                     } else {
                        var0.text(
                           SpotifyInstrumental.T,
                           var38,
                           var61,
                           var62,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.MIDDLE,
                           0.0F
                        );
                        var30++;
                        if (var15 == 0) {
                           break;
                        }
                     }
                  } else {
                     var0.text(
                        SpotifyInstrumental.T,
                        var38,
                        var61,
                        var62,
                        64.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                        dev.purxiy.gfx.font.FontMode2.LEFT,
                        dev.purxiy.gfx.font.FontMode.MIDDLE,
                        0.0F
                     );
                     var30++;
                     if (var15 == 0) {
                        break;
                     }
                  }
               } else if (var15 == 0) {
                  if (!var8.B) {
                     if (var15 == 0) {
                        if (var39 < 1.0F) {
                           if (var16.h != null) {
                              float var73 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                              if (var1 >= 0) {
                                 var0.textSweep(
                                    SpotifyInstrumental.T,
                                    var38,
                                    var61,
                                    var62,
                                    64.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                                    var73,
                                    32.0F,
                                    dev.purxiy.gfx.font.FontMode2.LEFT,
                                    dev.purxiy.gfx.font.FontMode.MIDDLE,
                                    0.0F
                                 );
                                 if (var15 != 0) {
                                    var0.text(
                                       SpotifyInstrumental.T,
                                       var38,
                                       var61,
                                       var62,
                                       64.0F,
                                       dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                       dev.purxiy.gfx.font.FontMode2.LEFT,
                                       dev.purxiy.gfx.font.FontMode.MIDDLE,
                                       0.0F
                                    );
                                    var30++;
                                    if (var15 == 0) {
                                       break;
                                    }
                                 } else {
                                    var30++;
                                    if (var15 == 0) {
                                       break;
                                    }
                                 }
                              } else if (var15 == 0) {
                                 break;
                              }
                           } else {
                              var0.text(
                                 SpotifyInstrumental.T,
                                 var38,
                                 var61,
                                 var62,
                                 64.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                                 dev.purxiy.gfx.font.FontMode2.LEFT,
                                 dev.purxiy.gfx.font.FontMode.MIDDLE,
                                 0.0F
                              );
                              var30++;
                              if (var15 == 0) {
                                 break;
                              }
                           }
                        } else {
                           var0.text(
                              SpotifyInstrumental.T,
                              var38,
                              var61,
                              var62,
                              64.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                              dev.purxiy.gfx.font.FontMode2.LEFT,
                              dev.purxiy.gfx.font.FontMode.MIDDLE,
                              0.0F
                           );
                           var30++;
                           if (var15 == 0) {
                              break;
                           }
                        }
                     } else {
                        var30++;
                        if (var15 == 0) {
                           break;
                        }
                     }
                  } else {
                     var0.text(
                        SpotifyInstrumental.T,
                        var38,
                        var61,
                        var62,
                        64.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                        dev.purxiy.gfx.font.FontMode2.LEFT,
                        dev.purxiy.gfx.font.FontMode.MIDDLE,
                        0.0F
                     );
                     var30++;
                     if (var15 == 0) {
                        break;
                     }
                  }
               } else if ((var8.B ? 1 : 0) < 0) {
                  if (var16.h != null) {
                     float var74 = g(var38, var11, var23 - (float)var16.A[var30], var61);
                     if (var1 >= 0) {
                        var0.textSweep(
                           SpotifyInstrumental.T,
                           var38,
                           var61,
                           var62,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(var69, var55),
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4245, 5672494926535005597L ^ var9)), 0.62F * var55),
                           var74,
                           32.0F,
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.MIDDLE,
                           0.0F
                        );
                        if (var15 != 0) {
                           var0.text(
                              SpotifyInstrumental.T,
                              var38,
                              var61,
                              var62,
                              64.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                              dev.purxiy.gfx.font.FontMode2.LEFT,
                              dev.purxiy.gfx.font.FontMode.MIDDLE,
                              0.0F
                           );
                           var30++;
                           if (var15 == 0) {
                              break;
                           }
                        } else {
                           var30++;
                           if (var15 == 0) {
                              break;
                           }
                        }
                     } else if (var15 == 0) {
                        break;
                     }
                  } else {
                     var0.text(
                        SpotifyInstrumental.T,
                        var38,
                        var61,
                        var62,
                        64.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                        dev.purxiy.gfx.font.FontMode2.LEFT,
                        dev.purxiy.gfx.font.FontMode.MIDDLE,
                        0.0F
                     );
                     var30++;
                     if (var15 == 0) {
                        break;
                     }
                  }
               } else {
                  var0.text(
                     SpotifyInstrumental.T,
                     var38,
                     var61,
                     var62,
                     64.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var69, -1, var41 * 0.6F), var55),
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F
                  );
                  var30++;
                  if (var15 == 0) {
                     break;
                  }
               }
            }

            if (var7 > 0) {
               if (var16.l != null) {
                  float var45 = clamp01((var6 - var21 - ((float)var16.o.length * 0.055F + 0.2F)) / 0.46F);
                  var47 = var8.o * var2.j * ease(var45) * (1.0F - smooth(leave(var2, var16.o.length, var6)));
                  float var92 = var47;
                  if (var15 == 0) {
                     float var10001 = 0.002F;
                     if (var7 > 0) {
                        if (!(var47 > 0.002F)) {
                           return;
                        }

                        var92 = var19 + (float)var16.U.length * var20 + 21.76F;
                        var10001 = (1.0F - ease(var45)) * 0.08F * 64.0F;
                     }

                     var92 -= var10001;
                  }

                  float var51 = var92;
                  var0.textGlow(
                     dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                     var16.l,
                     -(1.0F - ease(var45)) * 0.2F * 64.0F,
                     var51 + 1.92F,
                     29.44F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4876, 8998275397927835149L ^ var9)), 0.6F * var8.k * var47),
                     dev.purxiy.gfx.font.FontMode2.CENTER,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F,
                     var25 * 0.6F,
                     var26 * 0.6F
                  );
                  var0.text(
                     dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                     var16.l,
                     -(1.0F - ease(var45)) * 0.2F * 64.0F,
                     var51,
                     29.44F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(16049, 663150066629819314L ^ var9)), var47),
                     dev.purxiy.gfx.font.FontMode2.CENTER,
                     dev.purxiy.gfx.font.FontMode.MIDDLE,
                     0.0F
                  );
               }

               return;
            }

            var47 = reveal(var2, var30, var3, var6, var21, (var18 != 0));
            if (var15 != 0) {
               return;
            }
         }

         var10000 = var30;
      }
   }

   static void stand(dev.purxiy.gfx.GfxAlphaDepth var0, SpotifyHelper_GY.Inner_h<?> var1, float var2, SpotifyISO88591.Inner_o var3) {
      dev.purxiy.core.i18n.I18n.pause();

      try {
         String[] var4 = var1.letters();
         int var5 = var4.length;
         float var6 = Math.max(0.0F, var2 - var1.P);
         float var7 = var1.leaving() ? var2 - var1.e : -1.0F;
         float var8 = -var1.width() / 2.0F;
         float var9 = -(0.06F + var1.inkBelow()) * 64.0F;
         float var10 = U(var0);
         float var11 = (float)Math.exp((double)(-var6 / 0.5F * 2.2F));
         int var12 = dev.purxiy.gfx.GfxHelper_L.lerp(var3.g, -1, 0.4F);
         float var13 = var3.o * (0.72F + 0.27999997F * var1.V);
         int var14 = dev.purxiy.gfx.GfxHelper_L.lerp(
            dev.purxiy.ui.theme.ThemeUniforms.tint(-2699789), dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-263681), -1, var11 * 0.6F), 0.3F + 0.7F * var1.V
         );
         int var15 = dev.purxiy.ui.theme.ThemeUniforms.tint(-16317425);
         float var16 = 0.45F * var3.k * (1.0F - 0.5F * var3.L);
         float var17 = var3.J ? (0.3F + 0.25F * var3.L) * (0.45F + 0.55F * var1.V) + 0.55F * var11 : 0.0F;
         var0.pushClip(-4096.0F, -4096.0F, 8192.0F, 4096.0F);
         if (var7 < 0.0F && var6 >= 0.34F + (float)(var5 - 1) * 0.02F) {
            String var39 = var1.text();
            var0.textGlow(
               SpotifyInstrumental.T,
               var39,
               var8,
               var9 + 2.56F,
               64.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(var15, var16 * var13),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.BASELINE,
               0.0F,
               0.01F * var10,
               0.1F * var10
            );
            if (var17 > 0.01F) {
               var0.textGlow(
                  SpotifyInstrumental.T,
                  var39,
                  var8,
                  var9,
                  64.0F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(var12, var17 * var13),
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.BASELINE,
                  0.0F,
                  0.02F * var10,
                  0.09F * var10
               );
            }

            var0.text(SpotifyInstrumental.T, var39, var8, var9, 64.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var14, var13), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BASELINE, 0.0F);
         } else {
            float var18 = SpotifyInstrumental.T.capHeight * 64.0F / 2.0F;
            int var19 = var3.J ? var12 : dev.purxiy.ui.theme.ThemeUniforms.tint(-263681);
            float var20 = !(var7 < 0.0F) && !var1.z ? 70.4F * cubicOut(var7 / 0.3F) : 0.0F;
            float var21 = var1.z ? 0.6F : 1.0F;

            for (int var22 = 0; var22 < var5; var22++) {
               float var23 = clamp01((var6 - (float)var22 * 0.02F) / 0.34F);
               if (!(var23 <= 0.0F)) {
                  int var24 = var1.M < 0 ? var22 : var5 - 1 - var22;
                  float var25 = var7 < 0.0F ? 0.0F : clamp01((var7 - (float)var24 * 0.04F * var21) / (0.52F * var21));
                  float var26 = var13 * smooth(var23 * 2.5F);
                  float var27 = var26 * (1.0F - smooth(var25 * 1.3F));
                  float var28 = var26 * (float)Math.sin(Math.PI * (double)Math.min(1.0F, var25 * 1.15F)) * (var3.J ? 0.42F : 0.26F);
                  if (!(var27 <= 0.002F) || !(var28 <= 0.002F)) {
                     String var29 = var4[var22];
                     float var30 = SpotifyInstrumental.T.measure(var29, 64.0F, 0.0F);
                     float var31 = dev.purxiy.features.spotify.SpotifyISO885912.hash((long)var1.F * 131L + (long)var22);
                     float var32 = var8 + var1.letterX(var22) + var30 / 2.0F + (float)var1.M * 0.5F * 64.0F * (float)Math.pow((double)var25, 1.5);
                     float var33 = var9 - var18 + (1.0F - springOut(var23)) * 0.62F * 64.0F - var20 - 0.35F * var25 * var25 * 64.0F;
                     float var34 = (float)(var1.M * (var31 < 0.25F ? -1 : 1)) * (0.25F + 0.25F * var31) * var25;
                     var0.push();
                     var0.translate(var32, var33);
                     var0.rotate(var34);
                     var0.scale(1.0F - 0.25F * var25);
                     float var35 = -var30 / 2.0F;
                     if (var27 > 0.002F) {
                        var0.textGlow(
                           SpotifyInstrumental.T,
                           var29,
                           var35,
                           var18 + 2.56F,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(var15, var16 * var27),
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.BASELINE,
                           0.0F,
                           0.01F * var10,
                           0.1F * var10
                        );
                     }

                     if (var28 > 0.002F) {
                        var0.textGlow(
                           SpotifyInstrumental.T,
                           var29,
                           var35,
                           var18,
                           64.0F,
                           dev.purxiy.gfx.GfxHelper_L.withAlpha(var19, var28),
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.BASELINE,
                           0.0F,
                           (0.02F + 0.03F * var25) * var10,
                           (0.08F + 0.2F * var25) * var10
                        );
                     }

                     if (var27 > 0.002F) {
                        if (var17 > 0.01F) {
                           var0.textGlow(
                              SpotifyInstrumental.T,
                              var29,
                              var35,
                              var18,
                              64.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(var12, var17 * var27),
                              dev.purxiy.gfx.font.FontMode2.LEFT,
                              dev.purxiy.gfx.font.FontMode.BASELINE,
                              0.0F,
                              0.02F * var10,
                              0.09F * var10
                           );
                        }

                        var0.text(
                           SpotifyInstrumental.T, var29, var35, var18, 64.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var14, var27), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BASELINE, 0.0F
                        );
                     }

                     var0.pop();
                  }
               }
            }
         }

         var0.popClip();
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   static void shadow(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, SpotifyISO88591.Inner_o var3) {
      if (!(var2 <= 0.002F)) {
         var0.shadow(
            -var1 / 2.0F - 12.8F,
            -30.72F,
            var1 + 25.6F,
            61.44F,
            30.72F,
            38.4F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16317425), 0.42F * var3.k * (1.0F - 0.55F * var3.L) * var2)
         );
         if (var3.J) {
            var0.glow(-var1 / 2.0F, -20.48F, var1, 40.96F, 20.48F, 51.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var3.g, (0.05F + 0.25F * var3.L) * var2));
         }
      }
   }

   static float reveal(SpotifyInstrumental.Inner_m<?> var0, int var1, double var2, float var4, float var5, boolean var6) {
      float var7 = (var4 - var5 - (float)var1 * 0.055F) / 0.46F;
      if (var6) {
         return clamp01(var7);
      } else {
         float var8 = (float)(var2 - (double)(var0.t.F[var1] - var0.t.j)) / 1000.0F / 0.46F;
         return clamp01(Math.min(var7, var8));
      }
   }

   static float leave(SpotifyInstrumental.Inner_m<?> var0, int var1, float var2) {
      if (!var0.leaving()) {
         return 0.0F;
      } else {
         float var3 = var0.U ? 0.02F : 0.045F;
         float var4 = var0.U ? 0.3F : 0.6F;
         return clamp01((var2 - var0.D - (float)var1 * var3) / var4);
      }
   }

   private static float w(SpotifyInstrumental.Inner_n var0, int var1, float var2, long var3) {
      boolean var5 = false;
      float var10000 = var2;
      float var10001 = Float.MAX_VALUE;
      if (var3 > 0L) {
         if (var2 == Float.MAX_VALUE) {
            return 1.0F;
         }

         var10000 = var2 - (float)var0.A[var1];
         var10001 = (float)Math.max(1, var0.o[var1].length());
      }

      return clamp01(var10000 / var10001);
   }

   private static float g(String var0, long var1, float var3, float var4) {
      boolean var5 = false;
      if (var3 <= 0.0F) {
         return var4 - 64.0F;
      } else {
         float var10000;
         label24: {
            var10000 = var3;
            int var10001 = 0;
            if (var1 > 0L) {
               if (false) {
                  break label24;
               }

               var10001 = var0.length();
            }

            if (var3 >= (float)var10001) {
               return var4 + SpotifyInstrumental.T.measure(var0, 64.0F, 0.0F) + 64.0F;
            }

            var10000 = var3;
         }

         int var6 = (int)var10000;
         float var7 = SpotifyInstrumental.T.measure(var0.substring(0, var6), 64.0F, 0.0F);
         float var8 = SpotifyInstrumental.T.measure(var0.substring(var6, var6 + 1), 64.0F, 0.0F);
         return var4 + var7 + var8 * (var3 - (float)var6);
      }
   }

   private static float U(dev.purxiy.gfx.GfxAlphaDepth var0) {
      Matrix3x2f var1 = var0.transform();
      return 64.0F * var0.pixelScale() * (float)Math.sqrt((double)Math.abs(var1.m00() * var1.m11() - var1.m01() * var1.m10()));
   }

   static float ease(float var0) {
      float var1 = clamp01(var0);
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2 * var2;
   }

   static float cubicOut(float var0) {
      float var1 = 1.0F - clamp01(var0);
      return 1.0F - var1 * var1 * var1;
   }

   static float springOut(float var0) {
      float var1 = clamp01(var0) - 1.0F;
      return 1.0F + var1 * var1 * (2.0F * var1 + 1.0F);
   }

   static float smooth(float var0) {
      float var1 = clamp01(var0);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   static {
      long var0 = 123013995708938L;
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "t\u008e?ò\u009aEY=Ð]pÐ\u0096wV»Fç\u0091 \u0097ji\u0006óÍZ\u009eà+ÄïïY\u0017úýì?\u009eNÞpÀ\u0019Ë±µ\u0083Æ6\u0011=ÖºÑ";
      int var5 = "t\u008e?ò\u009aEY=Ð]pÐ\u0096wV»Fç\u0091 \u0097ji\u0006óÍZ\u009eà+ÄïïY\u0017úýì?\u009eNÞpÀ\u0019Ë±µ\u0083Æ6\u0011=ÖºÑ".length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var19 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var19;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[9];
                     short var9 = 25934;
                     s = -2699789;
                     short var10 = 31276;
                     g = -16317425;
                     short var11 = 15992;
                     R = -263681;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var19;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "Ó\u0017÷j>|\u00069|\u008d\n\u0094äU\u009c×";
                  var5 = "Ó\u0017÷j>|\u00069|\u008d\n\u0094äU\u009c×".length();
                  var2 = 0;
            }

            int var13 = var2;
            var2 += 8;
            var7 = var4.substring(var13, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 947;
      if (c[var3] == null) {
         c[var3] = (int)(a[var3] ^ var1);
      }

      return c[var3];
   }

   static final class Inner_o {
      boolean B;
      boolean J = true;
      int g = dev.purxiy.ui.theme.ThemeUniforms.tint(-4907020);
      float o = 1.0F;
      float k = 1.0F;
      float r;
      float p;
      float L;
      boolean Y;
   }
}
