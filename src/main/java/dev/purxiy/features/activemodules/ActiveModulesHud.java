package dev.purxiy.features.activemodules;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.loader.fabric.FabricCategory;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ActiveModulesHud extends HudElement {
   private static final float J = 14.0F;
   private static final float o = 9.5F;
   private static final float i = 6.0F;
   private static final float O = 2.0F;
   private static final List<String> f;
   private final ModeSetting Y;
   private final BooleanSetting X;
   private final BooleanSetting C;
   private final Map<String, ActiveModulesHud.Inner_o> T;
   private final List<ActiveModulesHud.Inner_o> F;
   private boolean Z;
   private int S;
   private String u;
   private final List<String> W;
   private long R;
   private boolean x;
   private boolean w;
   public static boolean r;
   private static final String[] a;
   private static final String[] b;

   public ActiveModulesHud() {
      super("active_modules", "Active Modules", "Every module you have switched on, as a list", "list", 1.0, 0.0);
      String[] var33 = new String[2];
      var33[0] = "Length";
      var33[1] = "Alphabetical";
      this.Y = this.mode("sort", "Order", null, "Length", var33);
      this.X = this.bool("gradient", "Gradient", "Colour the list with the Purxiy gradient", true);
      this.C = this.bool("hud", "HUD elements", "List enabled HUD elements as well", false);
      this.T = new LinkedHashMap<>();
      this.F = new ArrayList<>();
      this.Z = true;
      this.S = Integer.MIN_VALUE;
      this.u = "";
      this.W = new ArrayList<>();
      this.R = -1L;
      this.enabledByDefault();
   }

   private List E(long var1, HudHelper_W var3) {
      byte var4;
      byte var7;
      label65: {
         long var5 = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
         var4 = 0;
         var7 = ((this.C.enabled()) ? (byte)1 : (byte)0);
         int var10000 = var4;
         if (var1 > 1L) {
            if ((var4) != 0) {
               break label65;
            }

            long var11;
            var10000 = (var11 = var5 - this.R) == 0L ? 0 : (var11 < 0L ? -1 : 1);
         }

         label66: {
            if (var1 >= 1L) {
               if ((var10000) != 0) {
                  break label66;
               }

               var10000 = ((var3.editing) ? 1 : 0);
            }

            ActiveModulesHud var10001 = this;
            if ((var4 == 0)) {
               if (var10000 != (this.x ? 1 : 0)) {
                  break label66;
               }

               var10000 = var7;
               var10001 = this;
            }

            if (var10000 == (var10001.w ? 1 : 0)) {
               return this.W;
            }
         }

         this.R = var5;
         this.x = var3.editing;
         this.w = ((var7) != 0);
      }

      List var8;
      boolean var10;
      label68: {
         var8 = this.W;
         var8.clear();
         if (var1 >= 0L) {
            if ((var4) != 0) {
               return var8;
            }

            var10 = var8.addAll(FabricCategory.names(var7 != 0));
            if (var1 <= 0L) {
               break label68;
            }
         }

         if (!var8.isEmpty()) {
            return var8;
         }

         var10 = var3.editing;
      }

      if ((var4 == 0) && var10) {
         var8.addAll(f);
      }

      return var8;
   }

   @Override
   protected boolean hasContent(HudHelper_W var1) {
      long var2 = 115106226684289L;
      long var4 = var2 ^ 10688927094176L;

      for (ActiveModulesHud.Inner_o var7 : this.T.values()) {
         if (var7.p.value() > 0.01F) {
            return true;
         }
      }

      return !this.E(var4, var1).isEmpty();
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      boolean var3x = false;
      boolean var16 = false;
      long var3 = 40695951416122L;
      long var5 = var3 ^ 74817118752539L;
      long var10001 = var3 ^ 40247652514293L;
      int var7 = (int)((var3 ^ 40247652514293L) >>> 48);
      int var8 = (int)((var3 ^ 40247652514293L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      List var10 = this.E(var5, var1);

      for (ActiveModulesHud.Inner_o var12 : this.T.values()) {
         var12.K = false;
      }

      for (String var19 : (List<String>)var10) {
         ActiveModulesHud.Inner_o var13 = this.T.get(var19);
         if (var13 == null) {
            var13 = new ActiveModulesHud.Inner_o(var19);
            this.T.put(var19, var13);
            this.Z = true;
         }

         var13.K = true;
      }

      int var18 = dev.purxiy.core.i18n.I18n.revision();
      String var20 = this.Y.get();
      if (var18 != this.S || !var20.equals(this.u)) {
         this.S = var18;
         this.u = var20;

         for (ActiveModulesHud.Inner_o var14 : this.T.values()) {
            var14.S = -1.0F;
         }

         this.Z = true;
      }

      for (ActiveModulesHud.Inner_o var24 : this.T.values()) {
         var24.p.target(var24.K ? 1.0F : 0.0F).update(AssetMode.HOVER.dt(var1.dt));
         if (var24.S < 0.0F) {
            var24.S = FontInterRegular.SEMIBOLD.width(var24.b, 9.5F) + 12.0F + 2.0F + 2.0F;
         }
      }

      if (this.T.values().removeIf(_l_var3x -> {
         boolean var6 = false;
         return !_l_var3x.K && _l_var3x.p.value() <= 0.01F;
      })) {
         this.Z = true;
      }

      if (this.Z) {
         this.Z = false;
         this.F.clear();
         this.F.addAll(this.T.values());
         int var26 = 1136245830 + 29385;
         if (this.Y.is("Length")) {
            this.F.sort(Comparator.<ActiveModulesHud.Inner_o>comparingDouble(var0 -> (double)(-var0.S)).thenComparing(var0 -> var0.b));
         } else {
            this.F.sort(Comparator.comparing(var0 -> dev.purxiy.core.i18n.I18n.tr(var0.b)));
         }
      }

      float var23 = 0.0F;
      float var25 = 40.0F;

      for (ActiveModulesHud.Inner_o _f_var16 : this.F) {
         if (!_f_var16.k) {
            _f_var16.O.snap(var23);
            _f_var16.k = true;
         }

         _f_var16.O.target(var23).update(AssetMode.HOVER.dt(var1.dt));
         var23 += 14.0F * Math.max(0.0F, Math.min(1.0F, _f_var16.p.value()));
         var25 = Math.max(var25, _f_var16.S);
      }

      var2[0] = var25;
      var2[1] = Math.max(14.0F, var23);
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      boolean var3 = this.rightSide(var2);
      float var4 = this.contentWidth();
      int var5 = this.F.size();

      for (int var6 = 0; var6 < var5; var6++) {
         ActiveModulesHud.Inner_o var7 = this.F.get(var6);
         float var8 = Math.max(0.0F, Math.min(1.0F, var7.p.value()));
         if (!(var8 <= 0.01F)) {
            float var9 = var7.S;
            float var10 = (1.0F - var8) * (var9 * 0.6F + 10.0F) * (float)(var3 ? 1 : -1);
            float var11 = (var3 ? var4 - var9 : 0.0F) + var10;
            float var12 = var7.O.value();
            int var13 = this.X.enabled()
               ? GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.INDIGO, var5 <= 1 ? 0.0F : (float)var6 / (float)(var5 - 1))
               : dev.purxiy.ui.theme.ThemePalette.TEXT;
            var1.pushAlpha(var8);
            float var14 = 4.0F;
            if (var3) {
               this.panel(var1, var11, var12, var9, 14.0F, var14);
               var1.roundRect(var11 + var9 - 2.0F - 1.0F, var12 + 3.0F, 2.0F, 8.0F, 1.0F, var13);
               this.text(var1, FontInterRegular.SEMIBOLD, var7.b, var11 + var9 - 2.0F - 1.0F - 6.0F, var12 + 7.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            } else {
               this.panel(var1, var11, var12, var9, 14.0F, var14);
               var1.roundRect(var11 + 1.0F, var12 + 3.0F, 2.0F, 8.0F, 1.0F, var13);
               this.text(var1, FontInterRegular.SEMIBOLD, var7.b, var11 + 1.0F + 2.0F + 6.0F, var12 + 7.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            }

            var1.popAlpha();
         }
      }
   }
   static {
      long var7 = 4824069985947L;
      String[] var5 = new String[19];
      int var3 = 0;
      String var2 = "©öçU\u0004\t±\u0011ÌØ\u001bu¿¢ý\u000eß\u0094Ò&´\u0016èÓòÎ{?\"ì\b¦ .\u008e\u0083¯Ãý\bµ³hüKáÚ4\fë\u0010tYóßÏ\u0014m\u000bZ`,ô·\u0006î\u00122à¸\u008cðÇÂÊq§9FFï(L(\u0007FFG\u001cã\\Ir|fÒÖ'¹\u0099\u0099Uá~\u001bË(w$¹»ÁtZs3áñû\u0080t\u0095\u0087/oj2\u000eâ¹Ó \u0081¶\u0081ÀQ\u0006\u009c\u00936\u0001+0øþÀ\u0004z\u0019!\u001e!s.È'F\u0088\u001b\f\u0096°Kñs\u0007ªÑ\u009aAyw:÷ÝS¹Ò¸\u0094ÏÌ¨¾Ò\u0003M\u0007¸\r\rm\u009eV2\u009c\u0094´ASV¦\u0084\u0006g\u0013W\u001e_Ó\bJj²Æ\u0091\u008d%í\u0004.#G\u0086\f'ÎñÔõ!\u008b\u001dé\u001dR\u0011\u0006=ý\u001cÃ6h";
      int var4 = "©öçU\u0004\t±\u0011ÌØ\u001bu¿¢ý\u000eß\u0094Ò&´\u0016èÓòÎ{?\"ì\b¦ .\u008e\u0083¯Ãý\bµ³hüKáÚ4\fë\u0010tYóßÏ\u0014m\u000bZ`,ô·\u0006î\u00122à¸\u008cðÇÂÊq§9FFï(L(\u0007FFG\u001cã\\Ir|fÒÖ'¹\u0099\u0099Uá~\u001bË(w$¹»ÁtZs3áñû\u0080t\u0095\u0087/oj2\u000eâ¹Ó \u0081¶\u0081ÀQ\u0006\u009c\u00936\u0001+0øþÀ\u0004z\u0019!\u001e!s.È'F\u0088\u001b\f\u0096°Kñs\u0007ªÑ\u009aAyw:÷ÝS¹Ò¸\u0094ÏÌ¨¾Ò\u0003M\u0007¸\r\rm\u009eV2\u009c\u0094´ASV¦\u0084\u0006g\u0013W\u001e_Ó\bJj²Æ\u0091\u008d%í\u0004.#G\u0086\f'ÎñÔõ!\u008b\u001dé\u001dR\u0011\u0006=ý\u001cÃ6h"
         .length();
      char var1 = 5;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label47: {
               char[] var14 = var10000.toCharArray();
               int var10003 = var14.length;
               int var6 = 0;
               var25 = var14;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var14;
                  var10004 = var6;
               } else {
                  var25 = var14;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var36 = var14;
                  var10004 = var6;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var6 % 7) {
                     case 0 -> 27;
                     case 1 -> 55;
                     case 2 -> 115;
                     case 3 -> 52;
                     case 4 -> 12;
                     case 5 -> 117;
                     default -> 24;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var25;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var36 = var25;
                     var10004 = var6;
                  }
               }
            }

            String var43 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var43;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[19];
                     int var12 = 821677830 + 21423;
                     var10001 = 821677830 + (char)-26686;
                     int var31 = (int)var7;
                     var10001 = 821677830 + 21433;
                     int var32 = -821677830 + -27471;
                     int var44 = (int)var7;
                     int var33 = 821677830 + 21424;
                     int var45 = 821677830 + 30858;
                     int var47 = (int)var7;
                     int var46 = 821677830 + 21421;
                     var47 = -821677830 + -((char)-31364);
                     int var49 = (int)var7;
                     f = List.of("Hand Movement", "Name Tags", "Zoom", "Freelook");
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var43;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "bpAºÆ\u0085Ù\u0081D \u00adòøU\u0004®)ª\u0001";
                  var4 = "bpAºÆ\u0085Ù\u0081D \u00adòøU\u0004®)ª\u0001".length();
                  var1 = 14;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

   private static final class Inner_o {
      final String b;
      final dev.purxiy.core.asset.AssetHelper_O p = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O O = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 32.0F);
      boolean K;
      boolean k;
      float S = -1.0F;
      public static int n;

      Inner_o(String var1) {
         this.b = var1;
      }
   }
}
