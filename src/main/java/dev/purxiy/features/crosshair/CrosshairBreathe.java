package dev.purxiy.features.crosshair;

import dev.purxiy.ui.theme.ThemeUniforms;

public final class CrosshairBreathe {
   public static int s;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private CrosshairBreathe() {
   }

   public static void draw(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      CustomCrosshairModule var1,
      String var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      long var13 = 18725259572577L;
      long var15 = var13 ^ 118509618994447L;
      if (!var1.C.enabled()) {
         var10 = 0.0F;
      }

      float var17 = var1.B.is("Breathe") ? (float)Math.sin((double)(var6 * 2.2F)) * var1.n.floatValue() : 0.0F;
      float var18 = var1.z.floatValue() + var7 * var1.u.floatValue() + var8 * var1.t.floatValue() + var17;
      float var19 = var1.Q.floatValue();
      float var20 = var1.r.floatValue();
      float var21 = var18 + var19;
      int var22 = dev.purxiy.gfx.GfxHelper_L.lerp(var1.primaryColor(), var1.U.get(), var1.T.enabled() ? var9 * 0.85F : 0.0F);
      int var23 = dev.purxiy.gfx.GfxHelper_L.lerp(var1.secondaryColor(), var1.U.get(), var1.T.enabled() ? var9 * 0.7F : 0.0F);
      var22 = dev.purxiy.gfx.GfxHelper_L.lerp(var22, -1, var10 * 0.65F);
      var0.push();
      var0.translate(var3, var4);
      var0.scale(var5 * var1.b.floatValue());
      var0.pushAlpha(var1.i.floatValue());

      for (int var24 = 0; var24 < 3; var24++) {
         float var25 = var20;
         int var26 = var22;
         int var27 = var23;
         if (var24 == 0) {
            if (var1.N.floatValue() <= 0.0F) {
               continue;
            }

            var25 = var20 + 5.0F;
            var26 = var27 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var23, var1.N.floatValue() * 0.13F);
         } else if (var24 == 1) {
            if (var1.s.floatValue() <= 0.0F) {
               continue;
            }

            var25 = var20 + 2.0F * var1.s.floatValue();
            var26 = var27 = ThemeUniforms.tint(-536279277);
         }

         z(var0, var2, var18, var19, var25, var26, var15, var27);
         if (!var1.g.enabled()) {
            if (!var2.equals("Dot")) {
               continue;
            }
         }

         float var28 = var20 * 0.52F + (var24 == 0 ? 2.5F : (var24 == 1 ? var1.s.floatValue() : 0.0F));
         var0.circle(0.0F, 0.0F, var28, var26);
      }

      if (var1.B.is("Orbit")) {
         float var30 = var6 * 42.0F;
         var0.arc(0.0F, 0.0F, var21 + 4.0F, 1.1F, var30, 65.0F, dev.purxiy.gfx.GfxHelper_L.fade(var23, 0.05F), var23, true);
         var0.arc(0.0F, 0.0F, var21 + 4.0F, 1.1F, var30 + 180.0F, 65.0F, dev.purxiy.gfx.GfxHelper_L.fade(var22, 0.05F), var22, true);
      }

      if (var12 && var11 < 0.995F) {
         float var31 = var21 + (float)(var1.B.is("Orbit") ? 8 : 5);
         if (var1.d.is("Bar")) {
            var0.roundRect(-8.0F, var31, 16.0F, 2.2F, 1.1F, ThemeUniforms.tint(-1341585645));
            if (var11 > 0.01F) {
               var0.roundRect(-8.0F, var31, 16.0F * var11, 2.2F, 1.1F, var22);
            }
         } else {
            var0.ring(0.0F, 0.0F, var31, 1.8F, ThemeUniforms.tint(-1610021101));
            var0.arc(0.0F, 0.0F, var31, 1.5F, -90.0F, var11 * 360.0F, var23, var22, true);
         }
      }

      if (var1.C.enabled() && var10 > 0.001F) {
         var0.pushAlpha(var10);
         float var32 = var21 + 4.0F + (1.0F - var10) * 3.0F;

         for (int var33 = 0; var33 < 4; var33++) {
            var0.push();
            var0.rotate((float)Math.toRadians((double)(45 + var33 * 90)));
            var0.line(var32, 0.0F, var32 + 4.0F, 0.0F, 3.0F, ThemeUniforms.tint(-1341585645));
            var0.line(var32, 0.0F, var32 + 4.0F, 0.0F, 1.5F, ThemeUniforms.tint(-4865), var23);
            var0.pop();
         }

         var0.popAlpha();
      }

      var0.popAlpha();
      var0.pop();
   }

   private static void z(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, float var2, float var3, float var4, int var5, long var6, int var8) {
      boolean var9;
      float var10;
      int var10000;
      var10 = var2 + var3;
      var9 = false;
      byte var12 = -1;
      var10000 = var1.hashCode();
      label145:
      if (!var9) {
         switch (var10000) {
            case -1736047847:
               var10000 = ((var1.equals("Vesper")) ? 1 : 0);
               if (var9) {
                  break label145;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 0;
               if (!var9) {
                  break;
               }
            case 65382432:
               int var18 = -2077197360 + -26139;
               int var22 = -2077197360 + -22503;
               int var29 = (int)var6;
               var10000 = ((var1.equals("Cross")) ? 1 : 0);
               if (var9) {
                  break label145;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 1;
               if (!var9) {
                  break;
               }
            case 2241628:
               int var19 = -2077197360 + -26143;
               int var23 = -2077197360 + -22141;
               int var30 = (int)var6;
               var10000 = ((var1.equals("Halo")) ? 1 : 0);
               if (var9) {
                  break label145;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 2;
               if (!var9) {
                  break;
               }
            case -975259340:
               int var20 = -2077197360 + -26144;
               int var24 = -2077197360 + -29504;
               int var31 = (int)var6;
               var10000 = ((var1.equals("Diamond")) ? 1 : 0);
               if (var9) {
                  break label145;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 3;
               if (!var9) {
                  break;
               }
            case 29314283:
               int var21 = -2077197360 + -26142;
               int var25 = -2077197360 + -3084;
               int var32 = (int)var6;
               var10000 = ((var1.equals("Brackets")) ? 1 : 0);
               if (var9) {
                  break label145;
               }

               if (var10000 != 0) {
                  var12 = 4;
               }
         }

         var10000 = var12;
      }

      label153: {
         label154: {
            label155: {
               label156: {
                  if (!var9) {
                     switch (var10000) {
                        case 0:
                           var10000 = 0;
                           break;
                        case 1:
                           break label156;
                        case 2:
                           break label155;
                        case 3:
                           break label154;
                        case 4:
                           break label153;
                        default:
                           return;
                     }
                  }

                  int var13 = var10000;

                  while (var13 < 4) {
                     var0.push();
                     short var33 = 8588;
                     long var10004 = 1099971409634180803L ^ var6;
                     var0.rotate((float)Math.toRadians((double)(var13 * 90)));
                     if (var9) {
                        return;
                     }

                     var0.line(var2, 0.0F, var10, -var3 * 0.52F, var4, var5, var8);
                     var0.pop();
                     var13++;
                     if (var9) {
                        break;
                     }
                  }

                  if (!var9) {
                     return;
                  }
               }

               int var14 = 0;

               while (var14 < 4) {
                  var0.push();
                  if (var9) {
                     return;
                  }

                  short var26 = 13983;
                  long var34 = 6136383109058865619L ^ var6;
                  var0.rotate((float)Math.toRadians((double)(var14 * 90)));
                  var0.line(var2 + 1.0F, 0.0F, var2 + var3, 0.0F, var4, var5, var8);
                  var0.pop();
                  var14++;
                  if (var9) {
                     break;
                  }
               }

               if (!var9) {
                  return;
               }
            }

            int var15 = 0;

            while (var15 < 4) {
               float var35 = var2 + var3 * 0.7F;
               short var10006 = 13983;
               long var10007 = 6136383109058865619L ^ var6;
               int var10005 = var15 * 90;
               var10006 = 5240;
               var10007 = 5562807049327119157L ^ var6;
               var0.arc(0.0F, 0.0F, var35, var4, (float)(var10005 + 15), 60.0F, var5, var8, true);
               if (var9) {
                  return;
               }

               var15++;
               if (var9) {
                  break;
               }
            }

            if (!var9) {
               return;
            }
         }

         int var16 = 0;

         while (var16 < 4) {
            var0.push();
            if (var9) {
               return;
            }

            short var27 = 13983;
            long var36 = 6136383109058865619L ^ var6;
            var0.rotate((float)Math.toRadians((double)(var16 * 90)));
            var0.line(0.0F, -var10, var10, 0.0F, var4, var5, var8);
            var0.pop();
            var16++;
            if (var9) {
               break;
            }
         }

         if (!var9) {
            return;
         }
      }

      int var17 = 0;

      while (var17 < 4) {
         var0.push();
         if (var9) {
            break;
         }

         short var28 = 13983;
         long var37 = 6136383109058865619L ^ var6;
         var0.rotate((float)Math.toRadians((double)(var17 * 90)));
         var0.line(var2, -var10, var10, -var10, var4, var5, var8);
         var0.line(var10, -var10, var10, -var2, var4, var8, var5);
         var0.pop();
         var17++;
         if (var9) {
            break;
         }
      }
   }
   static {
      String[] var13 = new String[10];
      int var11 = 0;
      String var10 = "ºêáhý'ð·\u0007 \r¶\u0096\u008c·3\u0007\u0002\u008e0\u0092Ã¼£\u0004\u0091OÂ¡\u0006\"\u0007v3Q*\u0003¡¹\u0091\u0005\u009e§ÊËä\u0005PÚ\u0093~d";
      int var12 = "ºêáhý'ð·\u0007 \r¶\u0096\u008c·3\u0007\u0002\u008e0\u0092Ã¼£\u0004\u0091OÂ¡\u0006\"\u0007v3Q*\u0003¡¹\u0091\u0005\u009e§ÊËä\u0005PÚ\u0093~d"
         .length();
      char var9 = '\b';
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 77;
                     case 1 -> 10;
                     case 2 -> 116;
                     case 3 -> 43;
                     case 4 -> 105;
                     case 5 -> 37;
                     default -> 16;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     b = new String[10];
                     long var0 = 8015163044282L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0015uW²\u0086\u0013Rî{\u0096\u0084\u009bª\u0014ð]\u0083å\u0016\u007f\u0019igM";
                     int var5 = "\u0015uW²\u0086\u0013Rî{\u0096\u0084\u009bª\u0014ð]\u0083å\u0016\u007f\u0019igM".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var47 = (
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
                        byte var46 = -1;
                        var6[var26] = var47;
                     } while (var2 < var5);

                     c = var6;
                     d = new Integer[3];
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "î\u001aÄ|%\u0003è\\x";
                  var12 = "î\u001aÄ|%\u0003è\\x".length();
                  var9 = 5;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

}
