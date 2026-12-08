package dev.purxiy.features.notifications;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.NotificationToast;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.BaseHelper_V;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.List;

public final class NotificationsHud extends HudElement {
   private static final float n = 150.0F;
   private static final float G = 240.0F;
   private static final float M = 32.0F;
   private static final float D = 5.0F;
   private static final float v = 0.35F;
   private final NumberSetting O;
   private final List<NotificationToast.p> x;
   private float p;
   public static int w;
   public static boolean B;
   private static final String[] a;
   private static final String[] b;

   public NotificationsHud() {
      super("notifications", "Notifications", "A quiet message when a keybind toggles a module", "bell", 1.0, 1.0);
      this.O = this.number("duration", "Duration", "How long a notification stays", 2.5, 1.5, 6.0, 0.5, NumberSetting.a.unit("s"));
      this.x = new ArrayList<>();
      this.p = 150.0F;
      this.enabledByDefault();
   }

   private void G(HudHelper_W var1, long var2) {
      boolean var4;
      HudHelper_W var10000;
      label30: {
         this.x.clear();
         var4 = false;
         if (var2 > 0L) {
            var10000 = var1;
            if (var4) {
               break label30;
            }

            NotificationToast.prune(var1.time, this.O.floatValue());
            this.x.addAll(NotificationToast.toasts());
         }

         if (!this.x.isEmpty()) {
            return;
         }

         var10000 = var1;
      }

      if (!var4 && var10000.editing) {
         this.x.add(new NotificationToast.p("Freelook", "Enabled", "scan-eye", true, var1.time - 1.0F));
      }
   }

   @Override
   protected boolean hasContent(HudHelper_W var1) {
      long var2 = 137930309389101L;
      long var4 = var2 ^ 138357331355674L;
      this.G(var1, var4);
      return !this.x.isEmpty();
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 67310310281663L;
      long var5 = var3 ^ 67690088395400L;
      this.G(var1, var5);
      int var7 = Math.max(1, this.x.size());
      float var8 = 0.0F;

      for (NotificationToast.p var10 : this.x) {
         var8 = Math.max(var8, Math.max(FontInterRegular.SEMIBOLD.width(var10.title(), 9.5F), FontInterRegular.MEDIUM.width(var10.message(), 8.5F)));
      }

      this.p = Math.clamp(32.0F + var8 + 10.0F, 150.0F, 240.0F);
      var2[0] = this.p;
      var2[1] = (float)var7 * 32.0F + (float)(var7 - 1) * 5.0F;
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 116831985691848L;
      long var5 = var3 ^ 131322856889928L;
      boolean var7 = this.rightSide(var2);
      boolean var8 = this.bottomSide(var2);
      float var9 = this.contentHeight();
      float var10 = this.O.floatValue();

      for (int var11 = 0; var11 < this.x.size(); var11++) {
         NotificationToast.p var12 = this.x.get(var11);
         float var13 = var12.lifetime(var10);
         float var14 = (var2.time - var12.createdAt()) * AssetMode.MENU.speed();
         boolean var15 = var2.editing && NotificationToast.toasts().isEmpty();
         float var16 = var15 ? 1.0F : AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, var14 / 0.35F));
         float var17 = var15 ? 1.0F : 1.0F - AssetListener_U.ACCELERATE.apply(Math.max(0.0F, Math.min(1.0F, (var14 - var13) / 0.35F)));
         float var18 = var16 * var17;
         if (!(var18 <= 0.01F)) {
            float var19 = var8 ? var9 - 32.0F - (float)var11 * 37.0F : (float)var11 * 37.0F;
            float var20 = (1.0F - var16) * 36.0F * (float)(var7 ? 1 : -1) + (1.0F - var17) * 12.0F * (float)(var7 ? 1 : -1);
            var1.push();
            var1.translate(var20, 0.0F);
            var1.pushAlpha(var18);
            this.Z(var1, var12, var19, var15 ? 0.6F : Math.max(0.0F, 1.0F - var14 / var13), var5);
            var1.popAlpha();
            var1.pop();
         }
      }
   }

   private void Z(GfxAlphaDepth var1, NotificationToast.p var2, float var3, float var4, long var5) {
      NotificationsHud var10000;
      GfxAlphaDepth var10001;
      FontResource var10002;
      String var10003;
      float var10004;
      float var10005;
      float var10006;
      int var10007;
      label25: {
         this.panel(var1, 0.0F, var3, this.p, 32.0F, 9.0F);
         boolean var7 = false;
         dev.purxiy.hud.base.BaseHelper_V.iconTile(var1, 7.0F, var3 + 7.0F, 18.0F, 6.0F, var2.icon(), var2.positive() ? 1.0F : 0.0F, 0.0F);
         if (var5 >= 1L) {
            var10000 = this;
            var10001 = var1;
            var10002 = FontInterRegular.SEMIBOLD;
            var10003 = var2.title();
            var10004 = 32.0F;
            var10005 = var3 + 12.0F;
            var10006 = 9.5F;
            var10007 = ThemePalette.TEXT;
            if (var7) {
               break label25;
            }

            this.text(var1, var10002, var10003, 32.0F, var10005, 9.5F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
         }

         var10000 = this;
         var10001 = var1;
         var10002 = FontInterRegular.MEDIUM;
         var10003 = var2.message();
         var10004 = 32.0F;
         var10005 = var3 + 22.5F;
         var10006 = 8.5F;
         var10007 = var2.positive() ? ThemePalette.PURPLE : ThemePalette.TEXT_2;
      }

      var10000.text(var10001, var10002, var10003, var10004, var10005, var10006, var10007, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      float var8 = (this.p - 18.0F) * var4;
      if (var8 > 1.0F) {
         var1.roundRectGradient(9.0F, var3 + 32.0F - 3.0F, var8, 1.4F, 0.7F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
      }
   }

   @Override
   protected void closeContent() {
      this.x.clear();
      NotificationToast.clear();
   }
   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "\u008bF5+½v0\u0014\rÍý\u0094\r]»p¢è®Ñ¬ü\r'\u0014í0r\u001c\u0095VT0F\u007f\u000e\u001d`Öä!:XÚ\u001eE÷õ\u008eÂ\u0014C\u0083\u009bà\u0005P\u0096oe\u0091%1ï·3\u0007Ãë*å7Àq\bÛ\u007f\u001b\fx\u0092\u0088\u0088\bþ!}\u001c\u009crp\u0012/µ\u0004p\u0088k\u0098O\nãÞ\u00962\u0099.ëó\u001dk\fQz\u0018ÖûÂSÄG(UXo\u0013G\u0095ÿÁ³\u0088Y\"\u0019ÿ\u001aÖ\u009e7";
      int var4 = "\u008bF5+½v0\u0014\rÍý\u0094\r]»p¢è®Ñ¬ü\r'\u0014í0r\u001c\u0095VT0F\u007f\u000e\u001d`Öä!:XÚ\u001eE÷õ\u008eÂ\u0014C\u0083\u009bà\u0005P\u0096oe\u0091%1ï·3\u0007Ãë*å7Àq\bÛ\u007f\u001b\fx\u0092\u0088\u0088\bþ!}\u001c\u009crp\u0012/µ\u0004p\u0088k\u0098O\nãÞ\u00962\u0099.ëó\u001dk\fQz\u0018ÖûÂSÄG(UXo\u0013G\u0095ÿÁ³\u0088Y\"\u0019ÿ\u001aÖ\u009e7"
         .length();
      char var1 = '\b';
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
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 126;
                     case 1 -> 26;
                     case 2 -> 17;
                     case 3 -> 26;
                     case 4 -> 113;
                     case 5 -> 116;
                     default -> 60;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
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
                     b = new String[10];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "Ä»\u0004\u008b\bÖ\nïA\u000b¹ý.";
                  var4 = "Ä»\u0004\u008b\bÖ\nïA\u000b¹ý.".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
