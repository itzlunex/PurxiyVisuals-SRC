package dev.purxiy.features.shockwave;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricListener_W;

public final class ShockwaveCLICKTOLAND {
   public static final float w = 214.0F;
   private static final float s = 51.0F;
   private static final float I = 8.0F;
   private static final int d;
   private static final float Q = 0.34F;
   private static final float v = 3.4F;
   private static final float C = 5.2F;
   private static final float T = 0.4F;
   private final ShockwaveModule N;
   private final Object V = new Object();
   private final float[] i = new float[625];
   private final float[] l = new float[625];
   private float a = 1.4F;
   private float p;
   private float S;
   private float r;
   private boolean o;
   private static final String[] b;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;

   public ShockwaveCLICKTOLAND(ShockwaveModule var1) {
      this.N = var1;
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 11754000680271L;
      long var8 = var6 ^ 55345584842490L;
      this.p = var2;
      this.S = var3;
      this.r = var4;
      this.o = var5;
      dev.purxiy.gfx.GfxAlphaDepth var10 = var1.canvas;
      var10.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Land, and the ground answers", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var10.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "A wave runs through the blocks around you", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      float var11 = var3 + 51.0F;
      float var12 = 155.0F;
      boolean var13 = var5 && var1.hover(this.V, var2, var11, var4, var12, UiCanvas.e.HAND);
      this.a = this.a + var1.dt;
      if (this.a > 3.4F) {
         this.a -= 3.4F;
      }

      var10.roundRectGradient(var2, var11, var4, var12, 12.0F, 90.0F, ThemeUniforms.tint(-15396828), ThemeUniforms.tint(-16317171));
      var10.pushClip(var2, var11, var4, var12, 12.0F);
      this.L(var10, var2 + var4 * 0.5F, var11 + var12 * 0.47F, var4, var8, var12);
      var10.popClip();
      var10.roundRectOutline(var2, var11, var4, var12, 12.0F, 1.0F, var13 ? ThemeUniforms.tint(1086692853) : ThemeUniforms.tint(633708021));
      var10.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "CLICK TO LAND", var2 + 14.0F, var11 + 12.0F, 8.5F, var13 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT_3);
   }

   private void L(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, long var5, float var7) {
      byte var53 = 0;
      byte var58 = 0;
      int var85 = 0;
      byte var60 = 0;
      float var62 = 0.0F;
      float var89 = 0.0F;
      long var8 = (var5 ^ 12986238808490L) >>> 16;
      int var10 = (int)((var5 ^ 12986238808490L) << 48 >>> 48);
      long var11 = var5 ^ 28919986038002L;
      long var10001 = var5 ^ 134957689052687L;
      int var13 = (int)((var5 ^ 134957689052687L) >>> 32);
      int var14 = (int)((var5 ^ 134957689052687L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      ShockwaveCustom var17 = ShockwaveCustom.resolve(this.N.I.get(), this.N.U.argb());
      byte var16 = 0;
      float var18 = this.N.f.floatValue();
      float var19 = this.N.N.floatValue();
      float var20 = this.N.j.floatValue();
      ShockwaveHelper_V.Inner_s var21 = new ShockwaveHelper_V.Inner_s(0.0, 0.0, 0.0, 0.34F, 5.2F * (0.6F + 0.4F * var19), 0.4F * (0.5F + 0.5F * var18), 0.15F, 0);
      int var10000 = 23631;
      var10001 = 2187236419686827288L ^ var5;
      byte var22 = 25;
      var10000 = (short)22308;
      var10001 = 1843643408898035326L ^ var5;
      int var23 = -12;

      label190:
      do {
         short var75 = 311;
         long var10002 = 1146952969707870335L ^ var5;
         if (var23 > 12) {
            break;
         }

         var10000 = (short)17023;
         var10001 = 7666425660256262962L ^ var5;
         int var24 = -12;

         while (true) {
            short var77 = 2948;
            var10002 = 769120913700901578L ^ var5;
            if (var24 <= 12) {
               var53 = var16;
               if (var5 < 1L) {
                  continue label190;
               }

               if (var16 != 0) {
                  break;
               }

               short var78 = 2948;
               var10002 = 769120913700901578L ^ var5;
               var10000 = (var23 + 12) * var22;
               short var102 = 2948;
               long var10003 = 769120913700901578L ^ var5;
               int var25 = var10000 + var24 + 12;
               this.i[var25] = -dev.purxiy.features.shockwave.ShockwaveHelper_V.sink(var21, (double)var24, (double)var23, 0.0, (double)this.a);
               this.l[var25] = dev.purxiy.features.shockwave.ShockwaveHelper_V.shine(var21, (double)var24, (double)var23, 0.0, (double)this.a);
               var24++;
               if (var16 == 0) {
                  continue;
               }
            }

            if (var5 >= 0L) {
               var23++;
            }
            break;
         }

         var53 = var16;
      } while (var53 == 0);

      float var47 = Math.clamp(var4 / 22.0F, 20.0F, 34.0F);
      short var55 = 20576;
      float var48 = var47 * 0.42F;
      var10001 = 6297474395289651498L ^ var5;
      float var49 = var47 * 1.35F;
      int var26 = R(var13, (char)var14, var17.o, (char)var15);
      int var27 = R(var13, (char)var14, var17.B, (char)var15);
      int var28 = dev.purxiy.gfx.GfxHelper_L.lerp(var26, -1, 0.5F);
      int var29 = -24;

      while (true) {
         short var80 = 10277;
         long var103 = 8747776549357482348L ^ var5;
         if (var29 <= 24) {
            int var56 = var16;
            if (var5 >= 0L) {
               if (var16 != 0) {
                  break;
               }

               var56 = (short)17023;
               var10001 = 7666425660256262962L ^ var5;
               var56 = -12;
            }

            int var30 = var56;

            label164: {
               while (true) {
                  short var82 = 2948;
                  var103 = 769120913700901578L ^ var5;
                  if (var30 <= 12) {
                     float var63 = 0.0F;
                     var58 = var16;
                     if (var5 < 1L) {
                        break label164;
                     }

                     if (var16 != 0) {
                        break;
                     }

                     label158: {
                        label198: {
                           int var31 = var29 - var30;
                           var56 = var16;
                           if (var5 >= 0L) {
                              if (var16 != 0) {
                                 break label198;
                              }

                              var56 = var31;
                           }

                           label199: {
                              if (var5 >= 0L) {
                                 short var83 = 17023;
                                 var103 = 7666425660256262962L ^ var5;
                                 if (var56 < -12) {
                                    break label199;
                                 }

                                 var56 = var31;
                              }

                              label145: {
                                 label200: {
                                    byte var84 = var16;
                                    if (var5 >= 1L) {
                                       if (var16 != 0) {
                                          break label145;
                                       }

                                       var85 = 2948;
                                       if (var5 <= 0L) {
                                          break label200;
                                       }

                                       var103 = 769120913700901578L ^ var5;
                                       var84 = 12;
                                    }

                                    label137: {
                                       if (var56 > var84) {
                                          var56 = var16;
                                          if (var5 < 1L) {
                                             break label137;
                                          }

                                          if (var16 == 0) {
                                             break label199;
                                          }
                                       }

                                       short var86 = 2948;
                                       var103 = 769120913700901578L ^ var5;
                                       var56 = (var31 + 12) * var22;
                                    }

                                    short var108 = 2948;
                                    long var121 = 769120913700901578L ^ var5;
                                    var85 = var30 + 12;
                                 }

                                 var56 += var85;
                              }

                              int var32 = var56;
                              var60 = var16;
                              if (var5 <= 1L) {
                                 break label158;
                              }

                              float var33 = var2 + (float)(var30 - var31) * var47;
                              if (var16 != 0) {
                                 break label198;
                              }

                              float var34 = var3 + (float)(var30 + var31) * var48 - this.i[var32] * var49;
                              float var61 = var33 + var47;
                              if (var5 > 0L) {
                                 if (var61 < var2 - var4 * 0.5F) {
                                    break label199;
                                 }

                                 var61 = var33;
                              }

                              float var87 = var47;
                              byte var109 = var16;
                              if (var5 >= 0L) {
                                 if (var16 == 0) {
                                    var61 -= var47;
                                    float var88 = var2;
                                    float var110 = var4 * 0.5F;
                                    if (var5 > 0L) {
                                       if (var61 > var2 + var110) {
                                          break label199;
                                       }

                                       var61 = var34 + var48;
                                       var88 = var3;
                                       var110 = var7 * 0.5F;
                                    }

                                    var87 = var88 - var110;
                                 }

                                 var109 = var16;
                              }

                              label112: {
                                 label202: {
                                    if (var109 == 0) {
                                       if (var61 < var87) {
                                          break label199;
                                       }

                                       var62 = var34;
                                       if (var5 <= 0L) {
                                          break label112;
                                       }

                                       var63 = var34 - var48;
                                       var89 = var49;
                                       if (var16 != 0) {
                                          break label202;
                                       }

                                       var61 = var63 - var49;
                                       var87 = var3 + var7 * 0.6F;
                                    }

                                    label104: {
                                       float var125;
                                       var56 = (var125 = var61 - var87) == 0.0F ? 0 : (var125 < 0.0F ? -1 : 1);
                                       if (var5 > 0L) {
                                          if (var56 <= 0) {
                                             break label104;
                                          }

                                          var56 = var16;
                                       }

                                       if (var56 == 0) {
                                          break label199;
                                       }
                                    }

                                    var63 = var33 - var2;
                                    var89 = var4 * 0.5F;
                                 }

                                 var62 = var63 / var89;
                              }

                              float var35 = var62;
                              float var36 = (var34 - var3) / (var7 * 0.62F);
                              float var37 = Math.clamp(1.25F - (float)Math.sqrt((double)(var35 * var35 + var36 * var36)), 0.0F, 1.0F);
                              float var38 = this.l[var32];
                              short var90 = 29351;
                              var103 = 9134749550278716396L ^ var5;
                              var56 = var30 * 73;
                              short var112 = 29680;
                              long var122 = 7463314607198415525L ^ var5;
                              var56 += var31 * 151;
                              short var91 = 20013;
                              var103 = 1312579855652525940L ^ var5;
                              float var39 = (float)(var56 & 7) / 7.0F;
                              int var67 = 27384;
                              var10001 = 3537773221914850208L ^ var5;
                              var67 = ThemeUniforms.tint(-14279107);
                              short var93 = 10844;
                              var103 = 2677583645182161674L ^ var5;
                              int var40 = dev.purxiy.gfx.GfxHelper_L.lerp(var67, ThemeUniforms.tint(-13753271), var39);
                              short var94 = 2479;
                              var103 = 6578931472200782077L ^ var5;
                              int var41 = dev.purxiy.gfx.GfxHelper_L.lerp(var40, ThemeUniforms.tint(-12372629), Math.min(var38, 1.0F) * 0.85F);
                              int var69 = 12196;
                              var10001 = 8264721102520448757L ^ var5;
                              var41 = dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(-16054252), var41, var37);
                              short var96 = 14481;
                              var103 = 7671347897281733069L ^ var5;
                              int var42 = dev.purxiy.gfx.GfxHelper_L.lerp(var41, ThemeUniforms.tint(-11451527), 0.18F * var37);
                              var1.triangle(var33, var34 - var48, var33 + var47, var34, var33, var34 + var48, var42, var41, var41);
                              var1.triangle(var33, var34 - var48, var33, var34 + var48, var33 - var47, var34, var42, var41, var41);
                              int var43 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * var37);
                              var1.line(var33 - var47, var34, var33, var34 - var48, 0.8F, var43);
                              var1.line(var33, var34 - var48, var33 + var47, var34, 0.8F, var43);
                              short var97 = 2948;
                              var103 = 769120913700901578L ^ var5;
                              var69 = (var31 + 12) * var22;
                              int var98 = var30 + 1;
                              short var118 = 2948;
                              var122 = 769120913700901578L ^ var5;
                              int var44 = var69 + Math.min(var98 + 12, var22 - 1);
                              var69 = var31 + 1;
                              short var99 = 2948;
                              var103 = 769120913700901578L ^ var5;
                              var69 = Math.min(var69 + 12, var22 - 1) * var22;
                              short var120 = 2948;
                              var122 = 769120913700901578L ^ var5;
                              int var45 = var69 + var30 + 12;
                              float var46 = var20 * var37 * (0.55F + 0.45F * var38);
                              this.X(
                                 var1,
                                 var33 + var47,
                                 var34,
                                 var33,
                                 var34 + var48,
                                 this.i[var32] * var49,
                                 this.i[var44] * var49,
                                 var46,
                                 var8,
                                 (char)var10,
                                 var41,
                                 var28,
                                 var26,
                                 var27
                              );
                              this.X(
                                 var1,
                                 var33 - var47,
                                 var34,
                                 var33,
                                 var34 + var48,
                                 this.i[var32] * var49,
                                 this.i[var45] * var49,
                                 var46,
                                 var8,
                                 (char)var10,
                                 var41,
                                 var28,
                                 var26,
                                 var27
                              );
                           }

                           var30++;
                        }

                        var60 = var16;
                     }

                     if (var60 == 0) {
                        continue;
                     }
                  }

                  if (var5 > 0L) {
                     var29++;
                  }
                  break;
               }

               var58 = var16;
            }

            if (var58 == 0) {
               continue;
            }
         }

         if (var5 >= 0L) {
            this.x(var1, var2, var3, var47, var11, var48, var49, var28, var26);
         }
         break;
      }
   }

   private void X(
      dev.purxiy.gfx.GfxAlphaDepth var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      long var9,
      char var11,
      int var12,
      int var13,
      int var14,
      int var15
   ) {
      long var16 = var9 << 16 | (long)var11 << 48 >>> 48;
      float var19 = var6 - var7;
      boolean var18 = false;
      float var10000 = var19;
      if (!var18) {
         float var10001 = 0.4F;
         if (var11 >= 0) {
            if (var19 < 0.4F) {
               return;
            }

            var10000 = Math.min(var6, var19);
            var10001 = 0.0F;
         }

         var10000 = Math.max(var10000, var10001);
      }

      float var20 = var10000;
      var10000 = var20;
      if (!var18) {
         float var31 = 0.4F;
         if (var9 > 0L) {
            if (var20 > 0.4F) {
               int var21 = dev.purxiy.gfx.GfxHelper_L.lerp(var12, a(13479, 4257195104876616769L ^ var16), 0.35F);
               var1.triangle(var2, var3, var4, var5, var4, var5 + var20, var21, var21, var21);
               var1.triangle(var2, var3, var4, var5 + var20, var2, var3 + var20, var21, var21, var21);
            }

            var10000 = var19;
            var31 = var20;
         }

         var10000 -= var31;
      }

      float var26 = var10000;
      float var22 = Math.min(var19 / 7.0F, 1.0F) * var8;
      var10000 = var26;
      float var32 = 0.4F;
      if (!var18) {
         if (var26 > 0.4F) {
            int var24 = dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(a(8367, 8774179286676195422L ^ var16)), var13, Math.min(var22 * 1.3F, 1.0F));
            int var25 = dev.purxiy.gfx.GfxHelper_L.lerp(ThemeUniforms.tint(a(26614, 5597165511111708424L ^ var16)), var15, var22 * 0.45F);
            var1.triangle(var2, var3 + var20, var4, var5 + var20, var4, var5 + var19, var25, var25, var24);
            var1.triangle(var2, var3 + var20, var4, var5 + var19, var2, var3 + var19, var25, var24, var24);
         }

         var10000 = var22;
         var32 = 0.02F;
      }

      float var33;
      int var30 = (var33 = var10000 - var32) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
      if (!var18) {
         if (var30 <= 0) {
            return;
         }

         var30 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var14, 0.16F * var22);
      }

      int var23 = var30;
      var1.line(var2, var3 + var19, var4, var5 + var19, 7.0F, var23, var23);
      int var27 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var13, Math.min(var22 * 1.4F, 1.0F));
      var1.line(var2, var3 + var19, var4, var5 + var19, 1.6F, var27, var27);
   }

   private void x(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, long var5, float var7, float var8, int var9, int var10) {
      float var12 = Math.min(this.a / 0.34F, 1.0F);
      boolean var11 = false;
      float var13 = (1.0F - var12 * var12) * var8 * 3.2F;
      long var22;
      int var10000 = (var22 = var5 - 1L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
      float var14 = var4 * 0.3F;
      float var15 = var3 - var14 * 0.7F;
      float var16 = this.a - 0.34F;
      if (var10000 > 0) {
         dev.purxiy.gfx.GfxAlphaDepth var18 = var1;
         float var10001 = var2;
         float var10002 = var3;
         float var10003 = var14;
         float var10004 = 1.6F - 0.5F * var12;
         if (!var11) {
            var10003 = var14 * var10004;
            if (var5 > 0L) {
               var10004 = var14 * 0.9F;
               short var10005 = 8757;
               long var10006 = 6706656978832842644L ^ var5;
               var1.softCircle(var2, var3, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.2F + 0.3F * var12));
               label27:
               if (var16 >= 0.0F) {
                  float var19 = var16;
                  if (!var11) {
                     var10001 = 0.5F;
                     if (var5 > 1L) {
                        if (!(var16 < 0.5F)) {
                           break label27;
                        }

                        var19 = var16;
                        var10001 = 0.5F;
                     }

                     var19 /= var10001;
                  }

                  float var17 = var19;
                  var1.softCircle(
                     var2, var3, var4 * (0.7F + 2.8F * var17), var4 * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var10, 0.4F * (1.0F - var17) * (1.0F - var17))
                  );
               }

               var18 = var1;
               var10001 = var2;
               var10002 = var15 - var13;
               var10003 = var14 * 2.4F;
            }

            var10004 = var14 * 1.8F;
         }

         var18.softCircle(var10001, var10002, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(var10, 0.3F));
         var1.circle(var2, var15 - var13, var14, var9);
      }
   }

   private static int R(int var0, char var1, int var2, char var3) {
      long var4 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      float var6 = (float)(var2 >> a(30528, 6581346902046912512L ^ var4) & a(23137, 7501309950047755582L ^ var4)) / 255.0F;
      float var7 = (float)(var2 >> a(31722, 3157684341969239226L ^ var4) & a(13596, 2264458052915589709L ^ var4)) / 255.0F;
      float var8 = (float)(var2 & a(13596, 2264458052915589709L ^ var4)) / 255.0F;
      float var9 = 0.299F * var6 + 0.587F * var7 + 0.114F * var8;
      return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, E(var9 + (var6 - var9) * 1.45F), E(var9 + (var7 - var9) * 1.45F), E(var9 + (var8 - var9) * 1.45F));
   }

   private static float E(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.o && var3 == 0 && !(var1 < this.p) && !(var1 >= this.p + this.r) && !(var2 < this.S + 51.0F) && !(var2 >= this.S + 214.0F - 8.0F)) {
         this.a = 0.0F;
         dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
         return true;
      } else {
         return false;
      }
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "x\u0013°\u001c\u0093\u007f½\u001eW0yï\u0092æ\u0090gú2\u00869\u0096!üÀ\u000f:t\u0092-\u009f\"´x`\u0011ª,w/Ï\u0012\u001c\u0000\t\n3¤z\u000bOùË\u0098_XùïØ¸i\u0091Fæ\u000b'þ\u000bÍ^T";
      int var12 = "x\u0013°\u001c\u0093\u007f½\u001eW0yï\u0092æ\u0090gú2\u00869\u0096!üÀ\u000f:t\u0092-\u009f\"´x`\u0011ª,w/Ï\u0012\u001c\u0000\t\n3¤z\u000bOùË\u0098_XùïØ¸i\u0091Fæ\u000b'þ\u000bÍ^T"
         .length();
      char var9 = ')';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var14 = 0;
               var35 = var22;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var22;
                  var10004 = var14;
               } else {
                  var35 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var45 = var22;
                  var10004 = var14;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var14 % 7) {
                     case 0 -> 5;
                     case 1 -> 114;
                     case 2 -> 1;
                     case 3 -> 117;
                     case 4 -> 74;
                     case 5 -> 122;
                     default -> 30;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var35;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var45 = var35;
                     var10004 = var14;
                  }
               }
            }

            String var52 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     b = var13;
                     c = new String[4];
                     long var0 = 32834007972170L;
                     long[] var6 = new long[24];
                     int var3 = 0;
                     String var4 = "èYÏ<é\\n+Üì$ú' kuè.¶\u0018ô\u0004\u008d\u008ckÄÇbô½·bÔ\u0088ïÜÕz8BÂa÷OâWöBõÜ;©\n6|®\u0001É^!5?¸K\u0013=®?øCa\u0099\u008b~\u000e\u0087\u0092í\u007fiMñå\u0091Cèä\u001er\u009e\u008a\rô*\u00991\u0012ÏËâ<¿\u001fþ<é%é#ÐM¼&\u0006¹\u0095\u009e\u008f°ÍB$÷\u0083¦N-KBWnL?\u0001±Z>\u0093V\u009bq l=Ë:7ýÑuë\u008b×àæûz\u0000B\u008cJ\u0016v}N\u00864àÌp\u0000I5óH9";
                     int var5 = "èYÏ<é\\n+Üì$ú' kuè.¶\u0018ô\u0004\u008d\u008ckÄÇbô½·bÔ\u0088ïÜÕz8BÂa÷OâWöBõÜ;©\n6|®\u0001É^!5?¸K\u0013=®?øCa\u0099\u008b~\u000e\u0087\u0092í\u007fiMñå\u0091Cèä\u001er\u009e\u008a\rô*\u00991\u0012ÏËâ<¿\u001fþ<é%é#ÐM¼&\u0006¹\u0095\u009e\u008f°ÍB$÷\u0083¦N-KBWnL?\u0001±Z>\u0093V\u009bq l=Ë:7ýÑuë\u008b×àæûz\u0000B\u008cJ\u0016v}N\u00864àÌp\u0000I5óH9"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var29 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var41 ^ var0;
                           switch (var53) {
                              case 0:
                                 var19[var29] = var56;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[24];
                                    short var20 = 16128;
                                    d = 12;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var56;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "H°\b¸¨ø~9+|ßs]\u0011w\u0014";
                                 var5 = "H°\b¸¨ø~9+|ßs]\u0011w\u0014".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var29 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "Þ¬\u0018(B\r\u0016,\u00018aØ\r:î\f\u0083`\u0089";
                  var12 = "Þ¬\u0018(B\r\u0016,\u00018aØ\r:î\f\u0083`\u0089".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 29227) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 63;
            case 1 -> 141;
            case 2 -> 92;
            case 3 -> 103;
            case 4 -> 211;
            case 5 -> 106;
            case 6 -> 34;
            case 7 -> 147;
            case 8 -> 18;
            case 9 -> 100;
            case 10 -> 23;
            case 11 -> 233;
            case 12 -> 145;
            case 13 -> 203;
            case 14 -> 78;
            case 15 -> 136;
            case 16 -> 229;
            case 17 -> 155;
            case 18 -> 52;
            case 19 -> 7;
            case 20 -> 195;
            case 21 -> 59;
            case 22 -> 95;
            case 23 -> 108;
            case 24 -> 179;
            case 25 -> 207;
            case 26 -> 247;
            case 27 -> 116;
            case 28 -> 140;
            case 29 -> 215;
            case 30 -> 83;
            case 31 -> 121;
            case 32 -> 2;
            case 33 -> 85;
            case 34 -> 152;
            case 35 -> 142;
            case 36 -> 187;
            case 37 -> 41;
            case 38 -> 251;
            case 39 -> 17;
            case 40 -> 255;
            case 41 -> 213;
            case 42 -> 248;
            case 43 -> 198;
            case 44 -> 62;
            case 45 -> 84;
            case 46 -> 202;
            case 47 -> 182;
            case 48 -> 131;
            case 49 -> 46;
            case 50 -> 217;
            case 51 -> 90;
            case 52 -> 158;
            case 53 -> 227;
            case 54 -> 149;
            case 55 -> 249;
            case 56 -> 110;
            case 57 -> 30;
            case 58 -> 254;
            case 59 -> 162;
            case 60 -> 143;
            case 61 -> 214;
            case 62 -> 37;
            case 63 -> 242;
            case 64 -> 146;
            case 65 -> 205;
            case 66 -> 253;
            case 67 -> 21;
            case 68 -> 137;
            case 69 -> 244;
            case 70 -> 224;
            case 71 -> 98;
            case 72 -> 42;
            case 73 -> 60;
            case 74 -> 70;
            case 75 -> 1;
            case 76 -> 239;
            case 77 -> 123;
            case 78 -> 134;
            case 79 -> 166;
            case 80 -> 51;
            case 81 -> 218;
            case 82 -> 49;
            case 83 -> 175;
            case 84 -> 79;
            case 85 -> 31;
            case 86 -> 93;
            case 87 -> 172;
            case 88 -> 55;
            case 89 -> 117;
            case 90 -> 200;
            case 91 -> 189;
            case 92 -> 9;
            case 93 -> 206;
            case 94 -> 99;
            case 95 -> 184;
            case 96 -> 161;
            case 97 -> 14;
            case 98 -> 88;
            case 99 -> 77;
            case 100 -> 112;
            case 101 -> 94;
            case 102 -> 199;
            case 103 -> 24;
            case 104 -> 165;
            case 105 -> 174;
            case 106 -> 167;
            case 107 -> 238;
            case 108 -> 15;
            case 109 -> 67;
            case 110 -> 171;
            case 111 -> 245;
            case 112 -> 210;
            case 113 -> 0;
            case 114 -> 80;
            case 115 -> 252;
            case 116 -> 169;
            case 117 -> 191;
            case 118 -> 45;
            case 119 -> 226;
            case 120 -> 186;
            case 121 -> 119;
            case 122 -> 135;
            case 123 -> 27;
            case 124 -> 159;
            case 125 -> 96;
            case 126 -> 109;
            case 127 -> 48;
            case 128 -> 101;
            case 129 -> 111;
            case 130 -> 178;
            case 131 -> 102;
            case 132 -> 197;
            case 133 -> 25;
            case 134 -> 250;
            case 135 -> 148;
            case 136 -> 201;
            case 137 -> 44;
            case 138 -> 87;
            case 139 -> 181;
            case 140 -> 115;
            case 141 -> 66;
            case 142 -> 243;
            case 143 -> 107;
            case 144 -> 20;
            case 145 -> 219;
            case 146 -> 185;
            case 147 -> 173;
            case 148 -> 232;
            case 149 -> 234;
            case 150 -> 118;
            case 151 -> 38;
            case 152 -> 133;
            case 153 -> 154;
            case 154 -> 151;
            case 155 -> 82;
            case 156 -> 113;
            case 157 -> 5;
            case 158 -> 28;
            case 159 -> 4;
            case 160 -> 124;
            case 161 -> 36;
            case 162 -> 32;
            case 163 -> 222;
            case 164 -> 53;
            case 165 -> 57;
            case 166 -> 128;
            case 167 -> 212;
            case 168 -> 11;
            case 169 -> 3;
            case 170 -> 163;
            case 171 -> 43;
            case 172 -> 208;
            case 173 -> 71;
            case 174 -> 122;
            case 175 -> 58;
            case 176 -> 120;
            case 177 -> 190;
            case 178 -> 177;
            case 179 -> 192;
            case 180 -> 235;
            case 181 -> 216;
            case 182 -> 231;
            case 183 -> 56;
            case 184 -> 8;
            case 185 -> 19;
            case 186 -> 196;
            case 187 -> 50;
            case 188 -> 64;
            case 189 -> 76;
            case 190 -> 225;
            case 191 -> 241;
            case 192 -> 16;
            case 193 -> 73;
            case 194 -> 139;
            case 195 -> 228;
            case 196 -> 74;
            case 197 -> 183;
            case 198 -> 138;
            case 199 -> 22;
            case 200 -> 157;
            case 201 -> 33;
            case 202 -> 221;
            case 203 -> 68;
            case 204 -> 237;
            case 205 -> 69;
            case 206 -> 75;
            case 207 -> 246;
            case 208 -> 114;
            case 209 -> 156;
            case 210 -> 65;
            case 211 -> 168;
            case 212 -> 236;
            case 213 -> 86;
            case 214 -> 6;
            case 215 -> 89;
            case 216 -> 130;
            case 217 -> 223;
            case 218 -> 97;
            case 219 -> 180;
            case 220 -> 220;
            case 221 -> 164;
            case 222 -> 125;
            case 223 -> 150;
            case 224 -> 61;
            case 225 -> 13;
            case 226 -> 47;
            case 227 -> 194;
            case 228 -> 230;
            case 229 -> 160;
            case 230 -> 104;
            case 231 -> 240;
            case 232 -> 129;
            case 233 -> 35;
            case 234 -> 170;
            case 235 -> 26;
            case 236 -> 72;
            case 237 -> 40;
            case 238 -> 81;
            case 239 -> 126;
            case 240 -> 132;
            case 241 -> 188;
            case 242 -> 54;
            case 243 -> 153;
            case 244 -> 193;
            case 245 -> 39;
            case 246 -> 10;
            case 247 -> 12;
            case 248 -> 29;
            case 249 -> 204;
            case 250 -> 127;
            case 251 -> 91;
            case 252 -> 105;
            case 253 -> 144;
            case 254 -> 176;
            default -> 209;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31470;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
