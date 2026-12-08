package dev.purxiy.features.keystrokes;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import net.minecraft.class_304;
import net.minecraft.class_315;

public final class KeystrokesHud extends HudElement {
   private static final float d = 22.0F;
   private static final float v = 3.0F;
   private static final float b = 11.0F;
   private final BooleanSetting O;
   private final BooleanSetting e;
   private final BooleanSetting G;
   private final ColorSetting y;
   private final AssetHelper_O[] K;
   public static boolean N;
   public static boolean a;
   private static final String[] c;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;

   public KeystrokesHud() {
      super("keystrokes", "Keystrokes", "Your movement keys and clicks, live", "keyboard", 0.0, 0.45);
      this.O = this.bool("mouse", "Mouse buttons", null, true);
      this.e = this.bool("space", "Space bar", null, true);
      this.G = this.bool("cps", "Show CPS", "Clicks per second on the mouse buttons", true);
      this.y = this.color("accent", "Accent", "Colour of pressed keys", -7860231, false).followsAccent();
      this.K = new AssetHelper_O[7];

      for (int var3 = 0; var3 < this.K.length; var3++) {
         this.K[var3] = AssetHelper_O.snappy(0.0F);
      }

      this.background.set(Boolean.valueOf(true));
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      float var3 = 47.0F;
      if (this.O.enabled()) {
         var3 += 25.0F;
      }

      if (this.e.enabled()) {
         var3 += 14.0F;
      }

      var2[0] = 72.0F;
      var2[1] = var3;
   }

   private boolean s(HudHelper_W var1, int var2, long var3) {
      class_315 var6 = var1.mc.field_1690;
      boolean var5 = false;
      int var10000 = ((var1.live()) ? 1 : 0);
      if (!var5) {
         if (var10000 == 0) {
            float var8 = var1.time % 4.0F;
            var10000 = var2;
            boolean var10001 = var5;
            if (var3 >= 1L) {
               if (!var5) {
                  switch (var2) {
                     case 0:
                        float var11;
                        var10000 = (var11 = var8 - 1.2F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                        break;
                     case 1:
                        float var12;
                        var10000 = (var12 = var8 - 1.4F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                        if (!var5) {
                           if (var10000 > 0) {
                              float var13;
                              var10000 = (var13 = var8 - 1.9F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                              if (var5) {
                                 return var10000 != 0;
                              }

                              if (var10000 < 0) {
                                 return true;
                              }
                           }

                           var10000 = 0;
                        }

                        return var10000 != 0;
                     case 2:
                     case 3:
                     default:
                        return false;
                     case 4:
                        var10000 = (int)(var1.time * 6.0F);
                        if (var3 >= 1L) {
                           if (var5) {
                              return var10000 != 0;
                           }

                           var10000 %= 4;
                        }

                        if (var3 >= 1L) {
                           var10000 = var10000 == 0 ? 1 : 0;
                        }

                        return var10000 != 0;
                  }
               }

               var10001 = var5;
            }

            if (!var10001) {
               var10000 = var10000 < 0 ? 1 : 0;
            }

            return var10000 != 0;
         }

         var10000 = var2;
      }
      class_304 var7 = switch (var10000) {
         case 0 -> var6.field_1894;
         case 1 -> var6.field_1913;
         case 2 -> var6.field_1881;
         case 3 -> var6.field_1849;
         case 4 -> var6.field_1886;
         case 5 -> var6.field_1904;
         default -> var6.field_1903;
      };
      return var7.method_1434() && var1.mc.field_1755 == null;
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 136231536068608L;
      long var5 = var3 ^ 26536655489593L;
      long var7 = var3 ^ 127851683869137L;

      for (int var14 = 0; var14 < this.K.length; var14++) {
         this.K[var14].target(this.s(var2, var14, var7) ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var2.dt));
      }

      float var21 = 0.0F;
      this.p(var1, 0, 25.0F, var5, var21, 22.0F, 22.0F, "W", null);
      var21 += 25.0F;
      this.p(var1, 1, 0.0F, var5, var21, 22.0F, 22.0F, "A", null);
      this.p(var1, 2, 25.0F, var5, var21, 22.0F, 22.0F, "S", null);
      this.p(var1, 3, 50.0F, var5, var21, 22.0F, 22.0F, "D", null);
      var21 += 25.0F;
      float var15 = 72.0F;
      if (this.O.enabled()) {
         float var16 = (var15 - 3.0F) / 2.0F;
         boolean var17 = this.G.enabled();
         int var10008 = -531619920 - -((char)-28238);
         String var26;
         if (var17) {
            var10008 = var2.live() ? dev.purxiy.hud.HudHelper_C.cps(0) : 7;
            var26 = var10008 + " CPS";
         } else {
            var26 = null;
         }

         String var9 = var26;
         String var10 = "LMB";
         float var11 = 22.0F;
         this.p(var1, 4, 0.0F, var5, var21, var16, var11, var10, var9);
         float var10003 = var16 + 3.0F;
         var10008 = -531619920 - -((char)-10696);
         String var29;
         if (var17) {
            var10008 = var2.live() ? dev.purxiy.hud.HudHelper_C.cps(1) : 2;
            int var33 = 531619920 - (char)-21465;
            int var34 = (int)var3;
            var29 = var10008 + " CPS";
         } else {
            var29 = null;
         }

         var9 = var29;
         var10 = "RMB";
         var11 = 22.0F;
         this.p(var1, 5, var10003, var5, var21, var16, var11, var10, var9);
         var21 += 25.0F;
      }

      if (this.e.enabled()) {
         this.p(var1, 6, 0.0F, var5, var21, var15, 11.0F, null, null);
      }
   }

   private void p(GfxAlphaDepth var1, int var2, float var3, long var4, float var6, float var7, float var8, String var9, String var10) {
      GfxAlphaDepth var17 = null;
      float var12 = Math.max(0.0F, Math.min(1.0F, this.K[var2].value()));
      float var13 = 1.0F - 0.06F * var12;
      var1.push();
      var1.scaleAround(var13, var3 + var7 / 2.0F, var6 + var8 / 2.0F);
      this.panel(var1, var3, var6, var7, var8, 6.0F);
      boolean var11 = false;
      float var25;
      int var10000 = (var25 = var12 - 0.01F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      if (!var11) {
         if (var10000 > 0) {
            int var14 = this.y.argb();
            var1.glow(var3, var6, var7, var8, 6.0F, 10.0F, GfxHelper_L.withAlpha(var14, 0.45F * var12));
            var1.pushAlpha(var12);
            var1.roundRectGradient(var3, var6, var7, var8, 6.0F, 135.0F, GfxHelper_L.shade(var14, -0.15F), GfxHelper_L.lerp(var14, ThemePalette.MAGENTA, 0.5F));
            short var10006 = 30938;
            long var10007 = 2383997370411944498L ^ var4;
            short var19 = 3282;
            long var10008 = 6999512988185263675L ^ var4;
            short var21 = 7573;
            long var10009 = 1258607746886922107L ^ var4;
            short var23 = 13841;
            long var10010 = 6413669237256832251L ^ var4;
            var1.roundRectCorners(var3, var6, var7, var8, 6.0F, 872415231, 452984831, 16777215, 16777215);
            var1.popAlpha();
         }

         var10000 = GfxHelper_L.lerp(ThemePalette.TEXT, -1, var12);
      }

      label39: {
         label44: {
            int var15 = var10000;
            String var16 = var9;
            if (!var11) {
               if (var9 == null) {
                  var17 = var1;
                  if (var4 < 0L) {
                     break label39;
                  }

                  float var10001 = var3 + var7 / 2.0F - 10.0F;
                  float var10002 = var6 + var8 / 2.0F - 1.0F;
                  short var18 = 3147;
                  long var20 = 4644911799806197408L ^ var4;
                  var1.roundRect(var10001, var10002, 20.0F, 2.0F, 1.0F, GfxHelper_L.lerp(-2130706433, -1, var12));
                  if (!var11) {
                     break label44;
                  }
               }

               var16 = var10;
            }

            if (var16 == null) {
               this.text(var1, FontInterRegular.SEMIBOLD, var9, var3 + var7 / 2.0F, var6 + var8 / 2.0F, 9.5F, var15, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
               if (var4 <= 1L) {
                  return;
               }

               if (!var11) {
                  break label44;
               }
            }

            this.text(var1, FontInterRegular.SEMIBOLD, var9, var3 + var7 / 2.0F, var6 + var8 / 2.0F - 3.5F, 8.5F, var15, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
            float var10004 = var3 + var7 / 2.0F;
            float var10005 = var6 + var8 / 2.0F + 5.0F;
            short var22 = 30479;
            long var24 = 7307973656067704288L ^ var4;
            this.text(var1, FontInterRegular.MEDIUM, var10, var10004, var10005, 6.5F, GfxHelper_L.lerp(ThemePalette.TEXT_2, -419430401, var12), dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
         }

         var17 = var1;
      }

      var17.pop();
   }
   static {
      String[] var13 = new String[18];
      int var11 = 0;
      String var10 = "Ìk\u0097\u0004\u009d\nµm\nZ_b\u0005\u0083Ã\u008cg6ë\tÕh\u0090D×«8x\u001b\u00051\u0094(ÛÀ\b¾Êó\u001f15;\u0096\b£¸yèû^æª&Ìò©\u0088÷a±\t7_[I&>*æÑ\u000bP'Á{4\u0082\u0097\u0019µÿ\u000f\u0001®ßi\u00adëh©\u008e#\u0088åd\u0018\u009a^q5\u0089\u0001Éc\u0088\u0086ÈÑ\u0014Ô\u0019ê\u0000<Ã~dD\u0002Ît³Áç\u0098g[\u0006Úù\u0007\u0001l\u0091\rieÎ\t\u008a\u0010\u0093\u001bh¾Ì®d\u0003Ô«o\n\u0081\u0002=®h¶ñÉ\u0099>\u0006\n\u008f9Ï«H\u0004\u008cÇ\u0097Ô\u0005R\u0082\u008dõâ";
      int var12 = "Ìk\u0097\u0004\u009d\nµm\nZ_b\u0005\u0083Ã\u008cg6ë\tÕh\u0090D×«8x\u001b\u00051\u0094(ÛÀ\b¾Êó\u001f15;\u0096\b£¸yèû^æª&Ìò©\u0088÷a±\t7_[I&>*æÑ\u000bP'Á{4\u0082\u0097\u0019µÿ\u000f\u0001®ßi\u00adëh©\u008e#\u0088åd\u0018\u009a^q5\u0089\u0001Éc\u0088\u0086ÈÑ\u0014Ô\u0019ê\u0000<Ã~dD\u0002Ît³Áç\u0098g[\u0006Úù\u0007\u0001l\u0091\rieÎ\t\u008a\u0010\u0093\u001bh¾Ì®d\u0003Ô«o\n\u0081\u0002=®h¶ñÉ\u0099>\u0006\n\u008f9Ï«H\u0004\u008cÇ\u0097Ô\u0005R\u0082\u008dõâ"
         .length();
      char var9 = 3;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 40;
                     case 1 -> 97;
                     case 2 -> 119;
                     case 3 -> 120;
                     case 4 -> 3;
                     case 5 -> 3;
                     default -> 9;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     c = var13;
                     f = new String[18];
                     long var0 = 22159428411753L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\u0014oM\u0013\u009fïâ\u000f)\u0004Aø¾\u0013XTÓá\u0002¶X\u001bâ\u0094\u001eír\u0007\u0004F\u0096\u009d";
                     int var5 = "\u0014oM\u0013\u009fïâ\u000f)\u0004Aø¾\u0013XTÓá\u0002¶X\u001bâ\u0094\u001eír\u0007\u0004F\u0096\u009d".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    g = var6;
                                    h = new Integer[6];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "²ÃÀ\u0015ÌL\u0019OXNaíß'óÔ";
                                 var5 = "²ÃÀ\u0015ÌL\u0019OXNaíß'óÔ".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u0013§WM\u0093Uà±\u001eæMg¾Ê%a¯\u0091\u009b\u007fe\u001d\u0003Á|\u0010";
                  var12 = "\u0013§WM\u0093Uà±\u001eæMg¾Ê%a¯\u0091\u009b\u007fe\u001d\u0003Á|\u0010".length();
                  var9 = 22;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
