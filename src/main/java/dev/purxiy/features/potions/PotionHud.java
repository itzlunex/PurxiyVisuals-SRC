package dev.purxiy.features.potions;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.api.HudLayer;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_329;
import net.minecraft.class_4081;
import net.minecraft.class_6880;

public final class PotionHud extends HudElement {
   private static final float Q = 6.0F;
   private static final float z = 21.0F;
   private static final float D = 13.0F;
   private static final String[] b;
   private final BooleanSetting K;
   private final BooleanSetting x;
   private final List<PotionHud.r> J;
   private final Object2IntOpenHashMap<class_6880<class_1291>> P;
   public static boolean W;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   public PotionHud() {
      super("potion_effects", "Potion Effects", "Active effects and their timers", "flask-conical", 1.0, 0.0);
      this.K = this.bool("hide_vanilla", "Hide vanilla icons", "Remove the effect icons in the top right corner", true);
      this.x = this.bool("names", "Names", "Effect names next to the icons", true);
      this.J = new ArrayList<>();
      this.P = new Object2IntOpenHashMap();
      this.enabledByDefault();
   }

   public boolean hidesVanillaIcons() {
      return this.enabled() && this.K.enabled();
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected void renderMiniature(GfxAlphaDepth var1, HudHelper_W var2) {
      this.render(var1, var2);

      for (int var3 = 0; var3 < this.J.size(); var3++) {
         int var4 = ((class_1291)this.J.get(var3).effect().comp_349()).method_5556() | 0xFF000000;
         float var5 = 12.5F;
         float var6 = 6.0F + (float)var3 * 21.0F + 6.5F;
         var1.glowCircle(var5, var6, 2.6000001F, 6.5F, GfxHelper_L.withAlpha(var4, 0.35F));
         var1.circle(var5, var6, 4.6800003F, GfxHelper_L.lerp(var4, -1, 0.15F));
      }
   }

   private void U(HudHelper_W var1, short var2, char var3, int var4) {
      long var5 = (long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32;
      long var7 = var5 ^ 73213639898822L;
      boolean var9 = false;
      this.J.clear();
      if (var1.live()) {
         ArrayList var10 = new ArrayList(var1.player.method_6026());
         var10.sort(Comparator.comparingInt(class_1293::method_5584).reversed());
         Iterator var11 = var10.iterator();

         while (true) {
            Object var10000;
            if (var11.hasNext()) {
               var10000 = var11.next();
            } else {
               var10000 = this;
               if (var2 >= 0) {
                  this.P.keySet().removeIf(var1x -> ((java.util.Collection<class_1293>)var10).stream().noneMatch(var1xx -> var1xx.method_5579().equals(var1x)));
                  break;
               }
            }

            class_1293 var12 = (class_1293)var10000;
            class_6880 var13 = var12.method_5579();
            int var14 = var12.method_5584();
            int var15 = Math.max(var14, this.P.getInt(var13));
            if (var4 < 0) {
               if (false) {
                  break;
               }

               this.P.put(var13, var15);
            }

            this.J
               .add(
                  new PotionHud.r(
                     var13,
                     J(var12, var7),
                     var14,
                     var12.method_48559(),
                     ((class_1291)var13.comp_349()).method_18792() == class_4081.field_18272,
                     var15 <= 0 ? 1.0F : (float)var14 / (float)var15
                  )
               );
         }
      }

      boolean var16 = this.J.isEmpty();
      boolean var10001 = false;
      if (var3 > 0) {
         if (true) {
            if (!var16) {
               return;
            }

            var16 = var1.editing;
         }

         var10001 = false;
      }

      if (!var10001 && var16) {
         this.J
            .add(
               new PotionHud.r(
                  class_1294.field_5904,
                  dev.purxiy.core.i18n.I18n.tr(a(-1231926930 + -((char)-28183), 1231926930 + 30292, (int)var5)),
                  a(25291, 2021674014157699871L ^ var5),
                  false,
                  false,
                  0.7F
               )
            );
         this.J
            .add(
               new PotionHud.r(
                  class_1294.field_5925,
                  dev.purxiy.core.i18n.I18n.tr(a(-1231926930 + -((char)-28190), -1231926930 + -((char)-17764), (int)var5)),
                  a(21325, 7465222776939563678L ^ var5),
                  false,
                  false,
                  0.95F
               )
            );
         this.J
            .add(
               new PotionHud.r(
                  class_1294.field_5899,
                  dev.purxiy.core.i18n.I18n.tr(a(-1231926930 + -((char)-28186), -1231926930 + -((char)-24137), (int)var5)),
                  a(16759, 340212430087411878L ^ var5),
                  false,
                  true,
                  0.2F
               )
            );
      }
   }

   private static String J(class_1293 var0, long var1) {
      String var4 = ((class_1291)var0.method_5579().comp_349()).method_5560().getString();
      byte var3 = 0;
      int var5 = var0.method_5578();
      int var10000 = var5;
      int var10001 = var3;
      if (var1 > 1L) {
         if (var3 == 0) {
            if (var5 <= 0) {
               return var4;
            }

            var10000 = var5;
         }

         var10001 = b.length;
      }

      return var10000 < var10001 ? var4 + " " + b[var5] : var4;
   }

   private static String V(int var0, int var1, PotionHud.r var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 32 >>> 32;
      boolean var5 = false;
      if (var2.infinite()) {
         return "∞";
      } else {
         int var6 = var2.duration() / a(17072, 8227931319416932270L ^ var3);
         return String.format(
            Locale.ROOT,
            a(-1497343680 + -11756, -1497343680 - -9754, (int)var3),
            var6 / a(2603, 3482840448345476912L ^ var3),
            var6 % a(30674, 5576342781913821899L ^ var3)
         );
      }
   }

   @Override
   protected boolean hasContent(HudHelper_W var1) {
      long var2 = 6605862167983L;
      long var10001 = var2 ^ 8167861819046L;
      int var4 = (int)((var2 ^ 8167861819046L) >>> 48);
      int var5 = (int)((var2 ^ 8167861819046L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      this.U(var1, (short)var4, (char)var5, var6);
      return !this.J.isEmpty();
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 137798753650226L;
      int var5 = (int)((var3 ^ 59731771353584L) >>> 32);
      int var6 = (int)((var3 ^ 59731771353584L) << 32 >>> 32);
      long var10001 = var3 ^ 136599074698555L;
      int var7 = (int)((var3 ^ 136599074698555L) >>> 48);
      int var8 = (int)((var3 ^ 136599074698555L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      this.U(var1, (short)var7, (char)var8, var9);
      float var10 = 0.0F;

      for (PotionHud.r var12 : this.J) {
         float var13 = 19.0F + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(dev.purxiy.hud.base.TextHudElement.stable(V(var5, var6, var12)), 8.5F);
         if (this.x.enabled()) {
            var13 += dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var12.name(), 9.0F) + 10.0F;
         }

         var10 = Math.max(var10, var13);
      }

      var2[0] = 12.0F + Math.max(var10, 40.0F);
      var2[1] = 12.0F + (float)Math.max(1, this.J.size()) * 21.0F - 4.0F;
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 26069153082894L;
      int var5 = (int)((var3 ^ 101932800377292L) >>> 32);
      int var6 = (int)((var3 ^ 101932800377292L) << 32 >>> 32);
      float var7 = this.contentWidth();
      this.panel(var1, var7, this.contentHeight());

      for (int var8 = 0; var8 < this.J.size(); var8++) {
         PotionHud.r var9 = this.J.get(var8);
         float var10 = 6.0F + (float)var8 * 21.0F;
         float var11 = var10 + 6.5F + 0.5F;
         boolean var12 = !var9.infinite() && var9.duration() < 200;
         float var13 = var12 ? 0.55F + 0.45F * (float)Math.abs(Math.cos((double)var2.time * 3.2)) : 1.0F;
         var1.pushAlpha(var13);
         float var14 = 25.0F;
         if (this.x.enabled()) {
            dev.purxiy.core.i18n.I18n.pause();
            this.text(var1, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var9.name(), var14, var11, 9.0F, ThemePalette.TEXT, FontMode2.LEFT, FontMode.MIDDLE);
            dev.purxiy.core.i18n.I18n.resume();
         }

         this.text(var1, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, V(var5, var6, var9), var7 - 6.0F, var11, 8.5F, ThemePalette.TEXT_2, FontMode2.RIGHT, FontMode.MIDDLE);
         var1.popAlpha();
         float var15 = var10 + 13.0F + 2.5F;
         float var16 = var7 - 12.0F - 13.0F - 6.0F;
         var1.roundRect(var14, var15, var16, 1.5F, 0.75F, 654311423);
         int var17 = var9.harmful() ? ThemePalette.PINK : ThemePalette.INDIGO;
         int var18 = var9.harmful() ? -30116 : ThemePalette.MAGENTA;
         var1.roundRectGradient(var14, var15, Math.max(1.5F, var16 * Math.max(0.0F, Math.min(1.0F, var9.fraction()))), 1.5F, 0.75F, 0.0F, var17, var18);
      }
   }

   @Override
   protected void renderVanilla(dev.purxiy.hud.HudHelper_R var1, HudHelper_W var2) {
      for (int var3 = 0; var3 < this.J.size(); var3++) {
         PotionHud.r var4 = this.J.get(var3);
         boolean var5 = !var4.infinite() && var4.duration() < 200;
         float var6 = var5 ? 0.55F + 0.45F * (float)Math.abs(Math.cos((double)var2.time * 3.2)) : 1.0F;
         var1.sprite(class_329.method_71644(var4.effect()), 6.0F, 6.0F + (float)var3 * 21.0F, 13.0F, var6);
      }
   }

   @Override
   protected void opened(ModuleContext var1) {
      if (this.K.enabled()) {
         var1.hideHudLayers(Set.of(HudLayer.STATUS_EFFECTS));
      }
   }
   static {
      long var13 = 18980355527678L;
      String[] var11 = new String[21];
      int var9 = 0;
      String var8 = "}ðÅGX\"\u0082\u00883¶aã\u0002Æ´\u001fÝ×,é\u0016\u0093\u007f_!Î\u009e\u000fá¸gç, \u0019\u0007JþÉî(\u008aÇãXB;\u001eèk\u001c×UÈ \fÝÅæ\u0014ºÔ\u0097ÍÅ\u009b)·Ú\u0081\u009b%C\u001b môÐ\u0006ëzÄË¬\u0085/é{Â¼ñÿ\u0083Ã°m&\u001e\tIolÚ××2ô¦ãÝ}îD/Eög\u0016¸Ç\u0090uÓ\u007f#\u000f®]\u001fZ\u0085g~\u0003ÿú\\\u0002÷'\u0004N½\u0096ë\b¯Ø#uÖÈ^õ\u0005c±(k©\u0002°\r\u0002:I\u0012\u0082}ÿû(Oe¾\u0004\u0092ÝÍõ¸x°ä\u0092\u0003Ü¯Ä\f\u0012\u0096É\u0086\u0091àÂKð,C\u001a\u000e\u0017ªFËBÜÏü7\u009e\\\u0005¹ù\r¢\u0015\u0015E\u009b\u00173\u0084\u008bñÄ\u0004t\u0005&Á¤e8";
      int var10 = "}ðÅGX\"\u0082\u00883¶aã\u0002Æ´\u001fÝ×,é\u0016\u0093\u007f_!Î\u009e\u000fá¸gç, \u0019\u0007JþÉî(\u008aÇãXB;\u001eèk\u001c×UÈ \fÝÅæ\u0014ºÔ\u0097ÍÅ\u009b)·Ú\u0081\u009b%C\u001b môÐ\u0006ëzÄË¬\u0085/é{Â¼ñÿ\u0083Ã°m&\u001e\tIolÚ××2ô¦ãÝ}îD/Eög\u0016¸Ç\u0090uÓ\u007f#\u000f®]\u001fZ\u0085g~\u0003ÿú\\\u0002÷'\u0004N½\u0096ë\b¯Ø#uÖÈ^õ\u0005c±(k©\u0002°\r\u0002:I\u0012\u0082}ÿû(Oe¾\u0004\u0092ÝÍõ¸x°ä\u0092\u0003Ü¯Ä\f\u0012\u0096É\u0086\u0091àÂKð,C\u001a\u000e\u0017ªFËBÜÏü7\u009e\\\u0005¹ù\r¢\u0015\u0015E\u009b\u00173\u0084\u008bñÄ\u0004t\u0005&Á¤e8"
         .length();
      char var7 = '\f';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var34 = var22;
               int _vf_len_1 = var10003;
               char[] var44;
               int var10004;
               if (var10003 <= 1) {
                  var44 = var22;
                  var10004 = var12;
               } else {
                  var34 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var44 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                     case 0 -> 5;
                     case 1 -> 65;
                     case 2 -> 42;
                     case 3 -> 93;
                     case 4 -> 90;
                     case 5 -> 36;
                     default -> 110;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var44 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var44 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var51 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var51;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[21];
                     long[] var4 = new long[6];
                     int var1 = 0;
                     String var2 = "xò?+\u0090@øåõ¹\u0001\u0098Çg³0-\\\u001bW¯käyñ\u001a\u0095\n¶PNË";
                     int var3 = "xò?+\u0090@øåõ¹\u0001\u0098Çg³0-\\\u001bW¯käyñ\u001a\u0095\n¶PNË".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var40 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var62 = var40 ^ var13;
                           switch (var52) {
                              case 0:
                                 var19[var29] = var62;
                                 if (var0 >= var3) {
                                    d = var4;
                                    e = new Integer[6];
                                    String[] var20 = new String[]{"", null, null, null, null, null, null, null, null, null};
                                    int var54 = 895077030 - (char)-19658;
                                    int var63 = 895077030 - (char)-27389;
                                    int var70 = (int)var13;
                                    var20[1] = "II";
                                    int var55 = 895077030 - (char)-19671;
                                    int var64 = 895077030 - (char)-30343;
                                    var70 = (int)var13;
                                    var20[2] = "III";
                                    int var56 = 895077030 - (char)-19670;
                                    int var65 = 895077030 - 29493;
                                    var70 = (int)var13;
                                    var20[3] = "IV";
                                    var20[4] = "V";
                                    int var57 = 895077030 - (char)-19665;
                                    int var66 = 895077030 - (char)-28617;
                                    var70 = (int)var13;
                                    var20[5] = "VI";
                                    int var58 = 895077030 - (char)-19663;
                                    int var67 = -895077030 - -31706;
                                    var70 = (int)var13;
                                    var20[6] = "VII";
                                    int var59 = 895077030 - (char)-19661;
                                    int var68 = 895077030 - (char)-23162;
                                    var70 = (int)var13;
                                    var20[7] = "VIII";
                                    int var60 = 895077030 - (char)-19668;
                                    int var69 = -895077030 - -32233;
                                    var70 = (int)var13;
                                    var20[8] = "IX";
                                    var20[9] = "X";
                                    b = var20;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var62;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ïM\f%\u0099±{\u0086Ã±WâzI\\h";
                                 var3 = "ïM\f%\u0099±{\u0086Ã±WâzI\\h".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var40 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var51;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "3®Wm¸\u0091`\u000eì3\u001dø)ºÝ\u0010å'\u00062ò\u001f";
                  var10 = "3®Wm¸\u0091`\u000eì3\u001dø)ºÝ\u0010å'\u00062ò\u001f".length();
                  var7 = 7;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 17541) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 65;
            case 1 -> 197;
            case 2 -> 12;
            case 3 -> 207;
            case 4 -> 86;
            case 5 -> 8;
            case 6 -> 214;
            case 7 -> 10;
            case 8 -> 119;
            case 9 -> 61;
            case 10 -> 245;
            case 11 -> 148;
            case 12 -> 183;
            case 13 -> 112;
            case 14 -> 160;
            case 15 -> 248;
            case 16 -> 168;
            case 17 -> 250;
            case 18 -> 55;
            case 19 -> 73;
            case 20 -> 255;
            case 21 -> 192;
            case 22 -> 91;
            case 23 -> 225;
            case 24 -> 202;
            case 25 -> 41;
            case 26 -> 30;
            case 27 -> 253;
            case 28 -> 81;
            case 29 -> 182;
            case 30 -> 128;
            case 31 -> 173;
            case 32 -> 236;
            case 33 -> 137;
            case 34 -> 47;
            case 35 -> 205;
            case 36 -> 21;
            case 37 -> 227;
            case 38 -> 146;
            case 39 -> 170;
            case 40 -> 229;
            case 41 -> 144;
            case 42 -> 158;
            case 43 -> 71;
            case 44 -> 46;
            case 45 -> 20;
            case 46 -> 243;
            case 47 -> 242;
            case 48 -> 25;
            case 49 -> 52;
            case 50 -> 221;
            case 51 -> 217;
            case 52 -> 179;
            case 53 -> 210;
            case 54 -> 133;
            case 55 -> 64;
            case 56 -> 200;
            case 57 -> 39;
            case 58 -> 4;
            case 59 -> 84;
            case 60 -> 237;
            case 61 -> 17;
            case 62 -> 120;
            case 63 -> 40;
            case 64 -> 163;
            case 65 -> 150;
            case 66 -> 70;
            case 67 -> 151;
            case 68 -> 139;
            case 69 -> 62;
            case 70 -> 67;
            case 71 -> 82;
            case 72 -> 140;
            case 73 -> 178;
            case 74 -> 116;
            case 75 -> 193;
            case 76 -> 145;
            case 77 -> 174;
            case 78 -> 185;
            case 79 -> 23;
            case 80 -> 220;
            case 81 -> 107;
            case 82 -> 249;
            case 83 -> 203;
            case 84 -> 76;
            case 85 -> 209;
            case 86 -> 171;
            case 87 -> 234;
            case 88 -> 131;
            case 89 -> 50;
            case 90 -> 7;
            case 91 -> 124;
            case 92 -> 189;
            case 93 -> 208;
            case 94 -> 126;
            case 95 -> 222;
            case 96 -> 42;
            case 97 -> 159;
            case 98 -> 60;
            case 99 -> 226;
            case 100 -> 13;
            case 101 -> 75;
            case 102 -> 188;
            case 103 -> 201;
            case 104 -> 194;
            case 105 -> 152;
            case 106 -> 63;
            case 107 -> 143;
            case 108 -> 102;
            case 109 -> 87;
            case 110 -> 211;
            case 111 -> 172;
            case 112 -> 184;
            case 113 -> 206;
            case 114 -> 167;
            case 115 -> 11;
            case 116 -> 34;
            case 117 -> 198;
            case 118 -> 125;
            case 119 -> 187;
            case 120 -> 165;
            case 121 -> 28;
            case 122 -> 175;
            case 123 -> 58;
            case 124 -> 251;
            case 125 -> 136;
            case 126 -> 233;
            case 127 -> 111;
            case 128 -> 180;
            case 129 -> 43;
            case 130 -> 166;
            case 131 -> 241;
            case 132 -> 26;
            case 133 -> 161;
            case 134 -> 157;
            case 135 -> 106;
            case 136 -> 247;
            case 137 -> 44;
            case 138 -> 121;
            case 139 -> 244;
            case 140 -> 78;
            case 141 -> 22;
            case 142 -> 129;
            case 143 -> 66;
            case 144 -> 79;
            case 145 -> 191;
            case 146 -> 216;
            case 147 -> 18;
            case 148 -> 69;
            case 149 -> 186;
            case 150 -> 169;
            case 151 -> 138;
            case 152 -> 101;
            case 153 -> 254;
            case 154 -> 37;
            case 155 -> 218;
            case 156 -> 92;
            case 157 -> 100;
            case 158 -> 31;
            case 159 -> 113;
            case 160 -> 196;
            case 161 -> 240;
            case 162 -> 252;
            case 163 -> 154;
            case 164 -> 122;
            case 165 -> 195;
            case 166 -> 109;
            case 167 -> 219;
            case 168 -> 181;
            case 169 -> 24;
            case 170 -> 246;
            case 171 -> 228;
            case 172 -> 142;
            case 173 -> 135;
            case 174 -> 177;
            case 175 -> 224;
            case 176 -> 56;
            case 177 -> 33;
            case 178 -> 215;
            case 179 -> 96;
            case 180 -> 155;
            case 181 -> 97;
            case 182 -> 54;
            case 183 -> 2;
            case 184 -> 89;
            case 185 -> 15;
            case 186 -> 149;
            case 187 -> 85;
            case 188 -> 83;
            case 189 -> 130;
            case 190 -> 3;
            case 191 -> 94;
            case 192 -> 14;
            case 193 -> 162;
            case 194 -> 74;
            case 195 -> 51;
            case 196 -> 114;
            case 197 -> 99;
            case 198 -> 88;
            case 199 -> 35;
            case 200 -> 204;
            case 201 -> 134;
            case 202 -> 141;
            case 203 -> 80;
            case 204 -> 90;
            case 205 -> 49;
            case 206 -> 93;
            case 207 -> 6;
            case 208 -> 38;
            case 209 -> 239;
            case 210 -> 27;
            case 211 -> 105;
            case 212 -> 115;
            case 213 -> 110;
            case 214 -> 103;
            case 215 -> 1;
            case 216 -> 199;
            case 217 -> 59;
            case 218 -> 223;
            case 219 -> 19;
            case 220 -> 147;
            case 221 -> 132;
            case 222 -> 57;
            case 223 -> 117;
            case 224 -> 230;
            case 225 -> 118;
            case 226 -> 72;
            case 227 -> 231;
            case 228 -> 29;
            case 229 -> 48;
            case 230 -> 232;
            case 231 -> 53;
            case 232 -> 164;
            case 233 -> 95;
            case 234 -> 68;
            case 235 -> 5;
            case 236 -> 156;
            case 237 -> 104;
            case 238 -> 0;
            case 239 -> 9;
            case 240 -> 108;
            case 241 -> 16;
            case 242 -> 212;
            case 243 -> 235;
            case 244 -> 213;
            case 245 -> 153;
            case 246 -> 36;
            case 247 -> 98;
            case 248 -> 127;
            case 249 -> 45;
            case 250 -> 32;
            case 251 -> 77;
            case 252 -> 238;
            case 253 -> 123;
            case 254 -> 176;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27352;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static record r(class_6880<class_1291> K, String Q, int d, boolean b, boolean D, float G) {
      public static boolean J;

      public class_6880<class_1291> effect() {
         return this.K;
      }

      public String name() {
         return this.Q;
      }

      public int duration() {
         return this.d;
      }

      public boolean infinite() {
         return this.b;
      }

      public boolean harmful() {
         return this.D;
      }

      public float fraction() {
         return this.G;
      }
   }
}
