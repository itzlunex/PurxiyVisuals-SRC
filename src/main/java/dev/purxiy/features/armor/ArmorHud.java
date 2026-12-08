package dev.purxiy.features.armor;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_R;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_9334;

public final class ArmorHud extends HudElement {
   private static final float Q = 13.0F;
   private static final float e = 5.0F;
   private static final float k = 17.0F;
   private static final float F = 8.5F;
   private static final class_1304[] H;
   private static final int I;
   private static final int K;
   private static final int E;
   private final ModeSetting q;
   private final ModeSetting S;
   private final BooleanSetting G;
   private final List<class_1799> h;
   private List<class_1799> B;
   public static boolean X;
   private static final String[] a;
   private static final String[] b;

   public ArmorHud() {
      super("armor_status", "Armor Status", "Durability of everything you wear", "shield-half", 1.0, 0.72);
      String[] var32 = new String[2];
      var32[0] = "Vertical";
      var32[1] = "Horizontal";
      this.q = this.mode("layout", "Layout", null, "Vertical", var32);
      String[] var34 = new String[3];
      var34[0] = "Value";
      var34[1] = "Percent";
      var34[2] = "Bar only";
      this.S = this.mode("durability", "Durability", null, "Value", var34);
      this.G = this.bool("held", "Held items", "Main and off hand as well", true);
      this.h = new ArrayList<>();
      this.enabledByDefault();
   }

   private List r(long var1) {
      boolean var3 = false;
      if (this.B == null) {
         this.B = List.of(
            new class_1799(class_1802.field_8805),
            new class_1799(class_1802.field_8058),
            new class_1799(class_1802.field_8348),
            new class_1799(class_1802.field_8285),
            new class_1799(class_1802.field_22022)
         );
         int var4 = 0;

         while (var4 < this.B.size()) {
            Object var10000 = this;
            if (var1 > 0L) {
               var10000 = this.B.get(var4);
            }

            class_1799 var5 = (class_1799)var10000;
            var5.method_7974((int)((float)var5.method_7936() * (0.1F + 0.2F * (float)var4)));
            var4++;
            if (false) {
               break;
            }
         }
      }

      return this.B;
   }

   private void p(long var1, HudHelper_W var3) {
      ArmorHud var18 = null;
      long var4 = var1 ^ 129565633583490L;
      this.h.clear();
      boolean var6 = false;
      HudHelper_W var10000 = var3;
      if (!var6) {
         if (var3.live()) {
            class_1304[] var7 = H;
            int var8 = var7.length;
            int var9 = 0;

            label120: {
               label119:
               while (true) {
                  if (var9 < var8) {
                     class_1304 var10 = var7[var9];
                     boolean var16 = var6;
                     class_1799 var11 = var3.player.method_6118(var10);
                     if (var1 > 0L) {
                        if (!var6) {
                           boolean var17 = var6;
                           if (var1 > 0L) {
                              if (var6) {
                                 break;
                              }

                              var17 = var11.method_7960();
                           }

                           if (var1 > 1L && !var17) {
                              this.h.add(var11);
                           }

                           var9++;
                        }

                        var16 = var6;
                     }

                     if (!var16) {
                        continue;
                     }
                  }

                  if (var1 >= 1L) {
                     var18 = this;
                     if (var6) {
                        break label120;
                     }

                     byte var19 = ((this.G.enabled()) ? (byte)1 : (byte)0);
                     if (var1 > 0L) {
                        if (var19 == 0) {
                           break;
                        }

                        var19 = 2;
                     }

                     class_1799[] var20 = new class_1799[var19];
                     var20[0] = var3.player.method_6047();
                     var20[1] = var3.player.method_6079();
                     class_1799[] var12 = var20;
                     var8 = var12.length;
                     var9 = 0;

                     while (var9 < var8) {
                        class_1799 var15 = var12[var9];
                        boolean var21 = var6;
                        if (var1 >= 1L) {
                           if (!var6) {
                              boolean var22 = var6;
                              if (var1 >= 1L) {
                                 if (var6) {
                                    return;
                                 }

                                 var22 = var15.method_7960();
                              }

                              if (var1 > 0L && !var22) {
                                 this.h.add(var15);
                              }

                              var9++;
                           }

                           var21 = var6;
                        }

                        if (var21) {
                           break label119;
                        }
                     }
                  }
                  break;
               }

               var18 = this;
            }

            boolean var23 = var18.h.isEmpty();
            boolean var10001 = var6;
            if (var1 >= 0L) {
               if (!var6) {
                  if (!var23) {
                     return;
                  }

                  var23 = var3.editing;
               }

               var10001 = var6;
            }

            if (!var10001 && var23) {
               this.h.addAll(this.r(var4));
            }

            return;
         }

         var10000 = var3;
      }

      if (!var6 && var10000.editing) {
         this.h.addAll(this.r(var4));
      }
   }

   @Override
   protected boolean hasContent(HudHelper_W var1) {
      long var2 = 96537112422049L;
      long var4 = var2 ^ 121054901807384L;
      this.p(var4, var1);
      return !this.h.isEmpty();
   }

   private boolean d(long var1) {
      return this.q.is("Horizontal");
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected void renderMiniature(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 105351810363349L;
      long var5 = var3 ^ 29906544265064L;
      long var7 = var3 ^ 70112986267588L;
      this.render(var1, var2);

      for (int var9 = 0; var9 < this.h.size(); var9++) {
         float[] var10 = this.v(var7, var9);
         class_1799 var11 = this.h.get(var9);
         var1.roundRect(var10[0] + 0.5F, var10[1] + 0.5F, 12.0F, 12.0F, 3.0F, 536870911);
         var1.icon(r(var5, var11), var10[0] + 6.5F, var10[1] + 6.5F, 8.06F, ThemePalette.TEXT_2);
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String r(long var0, class_1799 var2) {
      class_10192 var4 = (class_10192)var2.method_58694(class_9334.field_54196);
      boolean var3 = false;
      if (var4 != null) {
         return switch (var4.comp_3174()) {
            case field_6169 -> {
               int var10 = 164230710 - (char)-15596;
               int var13 = 164230710 - (char)-5118;
               int var16 = (int)var0;
               yield "hard-hat";
            }
            case field_6174 -> {
               int var9 = 164230710 - (char)-15622;
               int var12 = -164230710 - -((char)-16303);
               int var15 = (int)var0;
               yield "shirt";
            }
            case field_6166 -> {
               int var8 = 164230710 - (char)-15611;
               int var11 = -164230710 - -((char)-4963);
               int var14 = (int)var0;
               yield "footprints";
            }
            default -> a(164230710 - (char)-15594, -164230710 - -((char)-21627), (int)var0);
         };
      } else {
         class_1799 var10000 = var2;
         if (!var3) {
            if (var2.method_31573(class_3489.field_42611)) {
               return a(164230710 - (char)-15603, 164230710 - (char)-26970, (int)var0);
            }

            var10000 = var2;
         }

         String var6;
         if (var10000.method_31573(class_3489.field_42612)) {
            int var5 = 164230710 - (char)-15620;
            var6 = "axe";
         } else {
            var6 = a(164230710 - (char)-15608, -164230710 - -((char)-23289), (int)var0);
         }

         return var6;
      }
   }

   private String B(long var1, class_1799 var3) {
      boolean var4 = false;
      if (!var3.method_7963()) {
         return var3.method_7947() > 1 ? Integer.toString(var3.method_7947()) : "";
      } else {
         int var5 = var3.method_7936() - var3.method_7919();
         String var6 = this.S.get();
         byte var7 = -1;
         switch (var6.hashCode()) {
            case -1748399175:
               int var9 = -352840440 - -((char)-1418);
               int var10 = -352709370 + -((char)-1757);
               int var11 = (int)var1;
               if (var6.equals("Bar only")) {
                  var7 = 1;
               }
               break;
            case 985725989:
               if (var6.equals("Percent")) {
                  var7 = 0;
               }
         }

         int var10000 = var7;
         if (true) {
            switch (var7) {
               case 0:
                  return Math.round(100.0F * (float)var5 / (float)var3.method_7936()) + "%";
               case 1:
                  return "";
               default:
                  var10000 = var5;
            }
         }

         return Integer.toString(var10000);
      }
   }

   private float r(short var1, int var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      return this.S.is(a(208008090 + (char)-16608, 208008090 + (char)-21116, (int)var4))
         ? 23.0F
         : 19.0F + FontInterRegular.SEMIBOLD.width(a(208008090 + (char)-16609, 208008090 + (char)-1403, (int)var4), 8.5F);
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 95275960731473L;
      long var5 = var3 ^ 131694569203353L;
      long var7 = var3 ^ 122538368370920L;
      long var10001 = var3 ^ 97440555150961L;
      int var9 = (int)((var3 ^ 97440555150961L) >>> 48);
      int var10 = (int)((var3 ^ 97440555150961L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      this.p(var7, var1);
      int var12 = Math.max(1, this.h.size());
      if (this.d(var5)) {
         var2[0] = 10.0F + (float)var12 * this.r((short)var9, var10, var11) + (float)((var12 - 1) * 4);
         var2[1] = 23.0F;
      } else {
         var2[0] = 10.0F + this.r((short)var9, var10, var11);
         var2[1] = 10.0F + (float)var12 * 17.0F - 2.0F;
      }
   }

   private float[] v(long var1, int var3) {
      long var4 = var1 ^ 71970554638809L;
      long var10001 = var1 ^ 121141146351921L;
      int var6 = (int)((var1 ^ 121141146351921L) >>> 48);
      int var7 = (int)((var1 ^ 121141146351921L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var9 = false;
      return this.d(var4)
         ? new float[]{5.0F + (float)var3 * (this.r((short)var6, var7, var8) + 4.0F), 3.0F}
         : new float[]{5.0F, 5.0F + (float)var3 * 17.0F - 1.0F};
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 88386520202039L;
      long var5 = var3 ^ 42468600623071L;
      long var7 = var3 ^ 53284534217510L;
      this.panel(var1, this.contentWidth(), this.contentHeight());

      for (int var9 = 0; var9 < this.h.size(); var9++) {
         class_1799 var10 = this.h.get(var9);
         float[] var11 = this.v(var7, var9);
         float var12 = var11[0];
         float var13 = var11[1];
         String var14 = this.B(var5, var10);
         if (!var14.isEmpty()) {
            this.text(var1, FontInterRegular.SEMIBOLD, var14, var12 + 13.0F + 5.0F, var13 + 8.5F - 1.0F, 8.5F, ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         if (var10.method_7963()) {
            float var15 = 1.0F - (float)var10.method_7919() / (float)var10.method_7936();
            int var16 = var15 > 0.5F ? GfxHelper_L.lerp(-11654, -7670328, (var15 - 0.5F) * 2.0F) : GfxHelper_L.lerp(-41852, -11654, var15 * 2.0F);
            float var17 = this.S.is("Bar only") ? 19.0F : 13.0F;
            float var18 = var13 + 13.0F + 1.5F;
            var1.roundRect(var12, var18, var17, 1.6F, 0.8F, 872415231);
            var1.roundRect(var12, var18, Math.max(1.6F, var17 * var15), 1.6F, 0.8F, var16);
         }
      }
   }

   @Override
   protected void renderVanilla(HudHelper_R var1, HudHelper_W var2) {
      long var3 = 78431161654321L;
      long var5 = var3 ^ 43157964180512L;

      for (int var7 = 0; var7 < this.h.size(); var7++) {
         float[] var8 = this.v(var5, var7);
         var1.item(this.h.get(var7), var8[0], var8[1], 13.0F);
      }
   }
   static {
      String[] var13 = new String[29];
      int var11 = 0;
      String var10 = "äc|üp+)t\u001c\u00138\u0005ÂL<!Ô\u0007ª é.³½ \u0003\u0081åò\u0005¤ùrD\u007f\u0019Åf¡\u007f\u00874Q>yÔý©,\u001cQX\u0097\u0018¬M\u0013Ró+K\b\u0091\u00adÞH_Zî\u0000\u0007¹4\u008b¼ÿï©\nS\u001fÓÞlC6Ø\u00815\u0004JAÛ¾\b\u008cf}1+u`å\f'ûP¼oSI;\u0085}\u0018ñ\f$\u000e\u0014\u0002çûx¾\u0087ÍXç\u000bÐ\u009dú# Ð3\u000b_üP!\u000e)ë\u000fôÜ7'£M>G\u009c¡Í¶\u0081\u008cWÀ?\u001a<ô\u0094»À¿+\u008b°\u0019z\bO.j|\u008b\u0016sB\b2\u0085<\u009d\u00053n\u0094\u0005}¹O°\u000e\u0006FÎàkè\u0082\b\u0086Ðª7×f4>\nâ>víG\u0080A¬m<\u0004Ùä¦¡\n¯@RsÛ\\Ëìk\u009f\u000339Ú\u0006ýÈ³«\u0082\u009a\u0005\u008f\u0013\u0095Êá\n½à\u0010g\u0093ÞÂ¼J\u0095";
      int var12 = "äc|üp+)t\u001c\u00138\u0005ÂL<!Ô\u0007ª é.³½ \u0003\u0081åò\u0005¤ùrD\u007f\u0019Åf¡\u007f\u00874Q>yÔý©,\u001cQX\u0097\u0018¬M\u0013Ró+K\b\u0091\u00adÞH_Zî\u0000\u0007¹4\u008b¼ÿï©\nS\u001fÓÞlC6Ø\u00815\u0004JAÛ¾\b\u008cf}1+u`å\f'ûP¼oSI;\u0085}\u0018ñ\f$\u000e\u0014\u0002çûx¾\u0087ÍXç\u000bÐ\u009dú# Ð3\u000b_üP!\u000e)ë\u000fôÜ7'£M>G\u009c¡Í¶\u0081\u008cWÀ?\u001a<ô\u0094»À¿+\u008b°\u0019z\bO.j|\u008b\u0016sB\b2\u0085<\u009d\u00053n\u0094\u0005}¹O°\u000e\u0006FÎàkè\u0082\b\u0086Ðª7×f4>\nâ>víG\u0080A¬m<\u0004Ùä¦¡\n¯@RsÛ\\Ëìk\u009f\u000339Ú\u0006ýÈ³«\u0082\u009a\u0005\u008f\u0013\u0095Êá\n½à\u0010g\u0093ÞÂ¼J\u0095"
         .length();
      char var9 = 11;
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
                     case 0 -> 94;
                     case 1 -> 93;
                     case 2 -> 95;
                     case 3 -> 59;
                     case 4 -> 60;
                     case 5 -> 126;
                     default -> 108;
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
                     b = new String[29];
                     long var1 = 105437768899308L;
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "°\u009cë\u001aÛ=\u0086häÞÒgÛ=\b\u0096á\u00adXÑÛH/$";
                     int var6 = "°\u009cë\u001aÛ=\u0086häÞÒgÛ=\b\u0096á\u00adXÑÛH/$".length();
                     int var3 = 0;

                     do {
                        int var26 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var26, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var4++;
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
                           ^ var1;
                        byte var46 = -1;
                        var0[var26] = var47;
                     } while (var3 < var6);

                     K = (int)var0[1];
                     E = (int)var0[0];
                     I = (int)var0[2];
                     H = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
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

                  var10 = "z\u000eAë¡@\u009d´ö?\n×Á«^PZö\u0088>U";
                  var12 = "z\u000eAë¡@\u009d´ö?\n×Á«^PZö\u0088>U".length();
                  var9 = '\n';
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 7056) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 182;
            case 1 -> 73;
            case 2 -> 153;
            case 3 -> 59;
            case 4 -> 5;
            case 5 -> 196;
            case 6 -> 22;
            case 7 -> 95;
            case 8 -> 30;
            case 9 -> 170;
            case 10 -> 40;
            case 11 -> 137;
            case 12 -> 154;
            case 13 -> 180;
            case 14 -> 205;
            case 15 -> 191;
            case 16 -> 98;
            case 17 -> 16;
            case 18 -> 168;
            case 19 -> 142;
            case 20 -> 27;
            case 21 -> 103;
            case 22 -> 201;
            case 23 -> 203;
            case 24 -> 109;
            case 25 -> 32;
            case 26 -> 93;
            case 27 -> 122;
            case 28 -> 211;
            case 29 -> 63;
            case 30 -> 216;
            case 31 -> 207;
            case 32 -> 157;
            case 33 -> 190;
            case 34 -> 251;
            case 35 -> 86;
            case 36 -> 49;
            case 37 -> 117;
            case 38 -> 237;
            case 39 -> 212;
            case 40 -> 92;
            case 41 -> 29;
            case 42 -> 62;
            case 43 -> 252;
            case 44 -> 7;
            case 45 -> 1;
            case 46 -> 77;
            case 47 -> 187;
            case 48 -> 10;
            case 49 -> 15;
            case 50 -> 47;
            case 51 -> 83;
            case 52 -> 6;
            case 53 -> 48;
            case 54 -> 41;
            case 55 -> 89;
            case 56 -> 53;
            case 57 -> 233;
            case 58 -> 110;
            case 59 -> 108;
            case 60 -> 38;
            case 61 -> 45;
            case 62 -> 2;
            case 63 -> 178;
            case 64 -> 250;
            case 65 -> 8;
            case 66 -> 254;
            case 67 -> 105;
            case 68 -> 31;
            case 69 -> 253;
            case 70 -> 81;
            case 71 -> 44;
            case 72 -> 215;
            case 73 -> 239;
            case 74 -> 94;
            case 75 -> 228;
            case 76 -> 127;
            case 77 -> 172;
            case 78 -> 155;
            case 79 -> 36;
            case 80 -> 232;
            case 81 -> 87;
            case 82 -> 80;
            case 83 -> 67;
            case 84 -> 236;
            case 85 -> 52;
            case 86 -> 28;
            case 87 -> 188;
            case 88 -> 145;
            case 89 -> 152;
            case 90 -> 227;
            case 91 -> 159;
            case 92 -> 165;
            case 93 -> 101;
            case 94 -> 138;
            case 95 -> 37;
            case 96 -> 204;
            case 97 -> 85;
            case 98 -> 79;
            case 99 -> 60;
            case 100 -> 71;
            case 101 -> 150;
            case 102 -> 132;
            case 103 -> 100;
            case 104 -> 255;
            case 105 -> 246;
            case 106 -> 133;
            case 107 -> 231;
            case 108 -> 129;
            case 109 -> 25;
            case 110 -> 119;
            case 111 -> 96;
            case 112 -> 56;
            case 113 -> 43;
            case 114 -> 210;
            case 115 -> 173;
            case 116 -> 115;
            case 117 -> 149;
            case 118 -> 51;
            case 119 -> 194;
            case 120 -> 167;
            case 121 -> 61;
            case 122 -> 221;
            case 123 -> 58;
            case 124 -> 143;
            case 125 -> 177;
            case 126 -> 0;
            case 127 -> 139;
            case 128 -> 189;
            case 129 -> 192;
            case 130 -> 131;
            case 131 -> 91;
            case 132 -> 202;
            case 133 -> 241;
            case 134 -> 121;
            case 135 -> 206;
            case 136 -> 114;
            case 137 -> 235;
            case 138 -> 9;
            case 139 -> 169;
            case 140 -> 217;
            case 141 -> 185;
            case 142 -> 245;
            case 143 -> 200;
            case 144 -> 23;
            case 145 -> 113;
            case 146 -> 106;
            case 147 -> 209;
            case 148 -> 160;
            case 149 -> 118;
            case 150 -> 238;
            case 151 -> 161;
            case 152 -> 35;
            case 153 -> 78;
            case 154 -> 24;
            case 155 -> 244;
            case 156 -> 163;
            case 157 -> 162;
            case 158 -> 130;
            case 159 -> 66;
            case 160 -> 20;
            case 161 -> 214;
            case 162 -> 107;
            case 163 -> 230;
            case 164 -> 116;
            case 165 -> 68;
            case 166 -> 179;
            case 167 -> 171;
            case 168 -> 240;
            case 169 -> 102;
            case 170 -> 136;
            case 171 -> 84;
            case 172 -> 197;
            case 173 -> 88;
            case 174 -> 34;
            case 175 -> 123;
            case 176 -> 112;
            case 177 -> 46;
            case 178 -> 17;
            case 179 -> 213;
            case 180 -> 3;
            case 181 -> 74;
            case 182 -> 57;
            case 183 -> 11;
            case 184 -> 99;
            case 185 -> 218;
            case 186 -> 223;
            case 187 -> 111;
            case 188 -> 125;
            case 189 -> 229;
            case 190 -> 82;
            case 191 -> 158;
            case 192 -> 141;
            case 193 -> 243;
            case 194 -> 19;
            case 195 -> 184;
            case 196 -> 13;
            case 197 -> 234;
            case 198 -> 156;
            case 199 -> 166;
            case 200 -> 65;
            case 201 -> 151;
            case 202 -> 18;
            case 203 -> 135;
            case 204 -> 104;
            case 205 -> 140;
            case 206 -> 242;
            case 207 -> 126;
            case 208 -> 199;
            case 209 -> 124;
            case 210 -> 174;
            case 211 -> 247;
            case 212 -> 148;
            case 213 -> 222;
            case 214 -> 90;
            case 215 -> 181;
            case 216 -> 220;
            case 217 -> 21;
            case 218 -> 76;
            case 219 -> 198;
            case 220 -> 128;
            case 221 -> 97;
            case 222 -> 208;
            case 223 -> 175;
            case 224 -> 147;
            case 225 -> 50;
            case 226 -> 4;
            case 227 -> 72;
            case 228 -> 249;
            case 229 -> 195;
            case 230 -> 225;
            case 231 -> 120;
            case 232 -> 248;
            case 233 -> 39;
            case 234 -> 54;
            case 235 -> 12;
            case 236 -> 183;
            case 237 -> 55;
            case 238 -> 193;
            case 239 -> 144;
            case 240 -> 186;
            case 241 -> 224;
            case 242 -> 146;
            case 243 -> 219;
            case 244 -> 70;
            case 245 -> 33;
            case 246 -> 226;
            case 247 -> 75;
            case 248 -> 64;
            case 249 -> 176;
            case 250 -> 164;
            case 251 -> 69;
            case 252 -> 14;
            case 253 -> 42;
            case 254 -> 26;
            default -> 134;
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
