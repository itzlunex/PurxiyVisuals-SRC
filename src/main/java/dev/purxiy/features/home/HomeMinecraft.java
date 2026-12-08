package dev.purxiy.features.home;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.font.FontMode;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_4280;
import net.minecraft.class_437;
import net.minecraft.class_8021;
import org.joml.Matrix3x2fStack;
import javax.annotation.Nullable;

public final class HomeMinecraft {
   private static Map<Object, HomeMinecraft.z> F = new java.util.IdentityHashMap<>();
   private static ArrayDeque<HomeMinecraft.Inner_h> n = new ArrayDeque<>();
   private static ArrayDeque<float[]> K = new ArrayDeque<>();
   @Nullable
   private static class_437 B;
   @Nullable
   private static class_437 d;
   @Nullable
   private static class_332 X;
   private static int Z;
   private static int C;
   private static double y;
   private static float v;
   @Nullable
   private static Object o;
   @Nullable
   private static Object x;
   @Nullable
   private static Object h;
   private static float D;
   private static float L;
   private static float s;
   private static float a;
   static final float H = 0.45F;
   public static boolean S;
   private static String[] b;
   private static String[] c;
   private static long[] e;
   private static Integer[] f;

   private HomeMinecraft() {
   }

   public static boolean skins(@Nullable class_437 var0) {
      if (var0 != null && HomeSounds.z.Q.enabled() && class_310.method_1551().field_1687 == null) {
         String var3 = var0.getClass().getName();
         if (!var3.startsWith("net.minecraft.")) {
            if (!var3.startsWith("com.mojang.realmsclient.")) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean active() {
      return B != null;
   }

   public static void begin(class_437 var0, class_332 var1, int var2, int var3) {
      n.clear();
      K.clear();
      x = null;
      if (!skins(var0)) {
         B = null;
      } else {
         float var4 = dev.purxiy.features.home.HomeDrippyloadingscreen.screenClock();
         if (!Float.isNaN(var4)) {
            d = var0;
            y = i() - (double)var4;
            v = 0.0F;
         } else if (var0 != d) {
            d = var0;
            y = i();
            v = 0.0F;
         }

         B = var0;
         X = var1;
         Z = var2;
         C = var3;
      }
   }

   public static void end(class_437 var0) {
      if (B != null) {
         if (x != null && x != o) {
            HomeSounds.play(HomeMode.L);
         }

         o = x;
      }

      B = null;
      X = null;
      n.clear();
      K.clear();
   }

   static float shown() {
      return (float)(i() - y) - v;
   }

   static void replayEntrance(float var0) {
      y = i();
      v = var0;
   }

   private static double i() {
      return (double)System.nanoTime() / 1.0E9;
   }

   private static dev.purxiy.gfx.GfxAlphaDepth n() {
      return GfxPurxiyHUD.get().menuCanvas();
   }

   private static float v() {
      return GfxPurxiyHUD.get().delta();
   }

   public static void widgetBegin(class_339 var0, class_332 var1) {
      long var2 = 113280395122060L;
      long var4 = var2 ^ 3319402089397L;
      if (B != null) {
         float var6 = F((float)var0.method_46427(), var4);
         float var7 = (1.0F - var6) * 7.0F;
         boolean var8 = var7 > 0.01F;
         if (var8) {
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(0.0F, var7);
         }

         float var9 = var0.method_75798();
         var0.method_25350(var9 * var6);
         n.push(new HomeMinecraft.Inner_h(var0, var7, var9, var8));
      }
   }

   public static void widgetEnd(class_339 var0, class_332 var1) {
      if (B != null && !n.isEmpty() && n.peek().j == var0) {
         HomeMinecraft.Inner_h var2 = n.pop();
         var0.method_25350(var2.K);
         if (var2.R) {
            var1.method_51448().popMatrix();
         }
      }
   }

   private static float F(float var0, long var1) {
      if (dev.purxiy.core.asset.AssetMode.reduced()) {
         return Math.min(1.0F, Math.max(0.0F, shown() / 0.2F));
      } else {
         class_437 var3 = B;
         float var4 = var3 != null ? (float)Math.max(1, var3.field_22790) : 240.0F;
         float var5 = 0.02F + Math.max(0.0F, Math.min(1.0F, var0 / var4)) * dev.purxiy.core.asset.AssetMode.stagger(0.26F);
         float var6 = (shown() - var5) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.46F;
         return dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, var6)));
      }
   }

   @Nullable
   private static class_339 F(long var0) {
      HomeMinecraft.Inner_h var3 = n.peek();
      boolean var2 = false;
      HomeMinecraft.Inner_h var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var10000 = var3;
      }

      return var10000.j;
   }

   private static HomeMinecraft.z r(Object var0) {
      return F.computeIfAbsent(var0, var0x -> new HomeMinecraft.z());
   }

   public static void scissor(class_332 var0, int var1, int var2, int var3, int var4) {
      if (B != null) {
         Matrix3x2fStack var5 = var0.method_51448();
         float var6 = var5.m00() * (float)var1 + var5.m10() * (float)var2 + var5.m20();
         float var7 = var5.m01() * (float)var1 + var5.m11() * (float)var2 + var5.m21();
         float var8 = var5.m00() * (float)var3 + var5.m10() * (float)var4 + var5.m20();
         float var9 = var5.m01() * (float)var3 + var5.m11() * (float)var4 + var5.m21();
         float[] var10 = new float[]{Math.min(var6, var8), Math.min(var7, var9), Math.max(var6, var8), Math.max(var7, var9)};
         float[] var11 = K.peek();
         if (var11 != null) {
            var10[0] = Math.max(var10[0], var11[0]);
            var10[1] = Math.max(var10[1], var11[1]);
            var10[2] = Math.min(var10[2], var11[2]);
            var10[3] = Math.min(var10[3], var11[3]);
         }

         K.push(var10);
      }
   }

   public static void unscissor() {
      if (B != null && !K.isEmpty()) {
         K.pop();
      }
   }

   private static void o(long var0, dev.purxiy.gfx.GfxAlphaDepth var2) {
      boolean var3 = false;
      float[] var4 = K.peek();
      if (true) {
         if (var4 != null) {
            var2.pushClip(var4[0], var4[1], var4[2] - var4[0], var4[3] - var4[1]);
         }

         var2.push();
      }

      class_332 var5 = X;
      if (var5 != null) {
         Matrix3x2fStack var6 = var5.method_51448();
         if (var0 > 1L) {
            var2.translate(var6.m20(), var6.m21());
         }

         label27: {
            float var10000 = var6.m00() - 1.0F;
            if (var0 >= 0L) {
               if (Math.abs(var10000) > 1.0E-4F) {
                  break label27;
               }

               var10000 = Math.abs(var6.m11() - 1.0F);
            }

            if (!(var10000 > 1.0E-4F)) {
               return;
            }
         }

         var2.scale(var6.m00(), var6.m11());
      }
   }

   private static void l(char var0, short var1, int var2, dev.purxiy.gfx.GfxAlphaDepth var3) {
      boolean var6 = false;
      var3.pop();
      if (K.peek() != null) {
         var3.popClip();
      }
   }

   public static boolean sprite(class_2960 var0, int var1, int var2, int var3, int var4, int var5) {
      long var6 = 89851334404996L;
      long var8 = var6 ^ 84466743120760L;
      int var10 = (int)((var6 ^ 117637110048759L) >>> 56);
      long var11 = (var6 ^ 117637110048759L) << 8 >>> 8;
      long var13 = var6 ^ 8485849768396L;
      long var15 = var6 ^ 140131364131711L;
      long var10001 = var6 ^ 21012336096848L;
      int var17 = (int)((var6 ^ 21012336096848L) >>> 48);
      int var18 = (int)((var6 ^ 21012336096848L) << 16 >>> 48);
      int var19 = (int)(var10001 << 32 >>> 32);
      long var20 = var6 ^ 75097287458269L;
      long var22 = var6 ^ 132274826147204L;
      long var24 = var6 ^ 90992606276442L;
      long var26 = var6 ^ 54276470574131L;
      if (B != null) {
         int var33 = 618650400 - (char)-1308;
         if ("minecraft".equals(var0.method_12836())) {
            String var28 = var0.method_12832();
            float var29 = (float)(var5 >>> 24) / 255.0F;
            dev.purxiy.gfx.GfxAlphaDepth var30 = n();
            switch (var28) {
               case "widget/button":
               case "widget/button_highlighted":
               case "widget/button_disabled":
                  o(var20, var30);
                  int var110 = -618519330 + -((char)-12487);
                  int var117 = -618519330 + -((char)-19313);
                  int var123 = (int)var6;
                  boolean var104 = var28.endsWith("_highlighted");
                  var117 = -618519330 + -((char)-12502);
                  var123 = -618650400 - -((char)-6563);
                  int var126 = (int)var6;
                  Q(var30, var1, var2, var8, var3, var4, var104, var28.endsWith("_disabled"), var29);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/text_field":
               case "widget/text_field_highlighted":
                  o(var20, var30);
                  int var109 = -618519330 + -((char)-12472);
                  int var116 = -618519330 + -((char)-14602);
                  int var122 = (int)var6;
                  W(var30, var1, var24, var2, var3, var4, var28.endsWith("_highlighted"), var29);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/slider":
               case "widget/slider_highlighted":
                  o(var20, var30);
                  int var103 = -618519330 + -((char)-12472);
                  int var108 = -618519330 + -((char)-14602);
                  int var115 = (int)var6;
                  i(var30, var1, var2, var3, var4, var28.endsWith("_highlighted"), var29, var15);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/slider_handle":
               case "widget/slider_handle_highlighted":
                  o(var20, var30);
                  int var107 = -618519330 + -((char)-12472);
                  int var114 = -618519330 + -((char)-14602);
                  int var121 = (int)var6;
                  Q(var30, var1, var2, var13, var3, var4, var28.endsWith("_highlighted"), var29);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/checkbox":
               case "widget/checkbox_highlighted":
               case "widget/checkbox_selected":
               case "widget/checkbox_selected_highlighted":
                  o(var20, var30);
                  int var102 = -618519330 + -((char)-12482);
                  int var105 = 618650400 - (char)-2855;
                  int var112 = (int)var6;
                  boolean var10005 = var28.contains("_selected");
                  byte var106 = (byte)var10;
                  var112 = -618519330 + -((char)-12472);
                  int var120 = -618519330 + -((char)-14602);
                  int var125 = (int)var6;
                  F(var30, var1, var2, var3, var4, var106, var10005, var11, var28.endsWith("_highlighted"), var29);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/tab":
               case "widget/tab_highlighted":
               case "widget/tab_selected":
               case "widget/tab_selected_highlighted":
                  o(var20, var30);
                  boolean var10006 = var28.contains("_selected");
                  m(var30, var1, var26, var2, var3, var4, var10006, var28.endsWith("_highlighted"), var29);
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/scroller":
                  o(var20, var30);
                  var30.roundRect(
                     (float)var1 + (float)var3 / 2.0F - 1.5F,
                     (float)(var2 + 1),
                     3.0F,
                     (float)(var4 - 2),
                     1.5F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1449217), 0.42F * var29)
                  );
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "widget/scroller_background":
                  o(var20, var30);
                  var30.roundRect(
                     (float)var1 + (float)var3 / 2.0F - 1.5F, (float)(var2 + 1), 3.0F, (float)(var4 - 2), 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * var29)
                  );
                  l((char)var17, (short)var18, var19, var30);
                  break;
               case "icon/language":
                  int var56 = -618519330 + -((char)-12478);
                  int var101 = (int)var6;
                  o(var30, "languages", var1, var2, var22, var3, var4, var29);
                  break;
               case "icon/accessibility":
                  int var55 = -618519330 + -((char)-12494);
                  int var100 = (int)var6;
                  o(var30, "accessibility", var1, var2, var22, var3, var4, var29);
                  break;
               default:
                  return false;
            }

            return true;
         }
      }

      return false;
   }

   public static boolean texture(class_2960 var0, int var1, int var2, int var3, int var4) {
      long var5 = 79444361665539L;
      long var10001 = var5 ^ 11980291064279L;
      int var7 = (int)((var5 ^ 11980291064279L) >>> 48);
      int var8 = (int)((var5 ^ 11980291064279L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var5 ^ 103035242941018L;
      if (B != null) {
         int var17 = 351529740 + (char)-17939;
         if ("minecraft".equals(var0.method_12836())) {
            String var12 = var0.method_12832();
            switch (var12) {
               case "textures/gui/menu_background.png":
               case "textures/gui/menu_list_background.png":
               case "textures/gui/inworld_menu_background.png":
               case "textures/gui/inworld_menu_list_background.png":
               case "textures/gui/tab_header_background.png":
                  return true;
               case "textures/gui/header_separator.png":
               case "textures/gui/footer_separator.png":
               case "textures/gui/inworld_header_separator.png":
               case "textures/gui/inworld_footer_separator.png":
                  dev.purxiy.gfx.GfxAlphaDepth var14 = n();
                  o(var10, var14);
                  float var15 = (float)var2 + (float)var4 / 2.0F - 0.5F;
                  float var16 = (float)var3 / 2.0F;
                  var14.rect((float)var1, var15, var16, 1.0F, 0);
                  var14.roundRectCorners((float)var1, var15, var16, 1.0F, 0.0F, 16777215, 620756991, 620756991, 16777215);
                  var14.roundRectCorners((float)var1 + var16, var15, var16, 1.0F, 0.0F, 620756991, 16777215, 16777215, 620756991);
                  l((char)var7, (short)var8, var9, var14);
                  return true;
               default:
                  return false;
            }
         }
      }

      return false;
   }

   public static boolean fill(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      if (B != null && var5 == -1601138544) {
         var0.method_25296(var1, var2, var3, var4, dev.purxiy.ui.theme.ThemeUniforms.tint(-1204148104), dev.purxiy.ui.theme.ThemeUniforms.tint(-1201000806));
         return true;
      } else {
         return false;
      }
   }

   private static void o(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, int var2, int var3, long var4, int var6, int var7, float var8) {
      int var9;
      int var10;
      int var11;
      long var14;
      float var19;
      label14: {
         long var10001 = var4 ^ 117999710389204L;
         var9 = (int)((var4 ^ 117999710389204L) >>> 48);
         var10 = (int)((var4 ^ 117999710389204L) << 16 >>> 48);
         var11 = (int)(var10001 << 32 >>> 32);
         long var12 = var4 ^ 128770142592767L;
         var14 = var4 ^ 65976353818713L;
         class_339 var17 = F(var12);
         boolean var16 = false;
         class_339 var10000 = var17;
         if (!var16) {
            if (var17 == null) {
               var19 = 0.0F;
               break label14;
            }

            var10000 = var17;
         }

         var19 = r(var10000).L.value();
      }

      float var18 = var19;
      o(var14, var0);
      float var10002 = (float)var2 + (float)var6 / 2.0F;
      float var10003 = (float)var3 + (float)var7 / 2.0F;
      float var10004 = (float)Math.min(var6, var7) * 0.86F;
      short var10005 = 24853;
      long var10006 = 6832473750811035585L ^ var4;
      var0.icon(var1, var10002, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-1580553), -1, var18), var8));
      l((char)var9, (short)var10, var11, var0);
   }

   private static void Q(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, int var2, long var3, int var5, int var6, boolean var7, boolean var8, float var9) {
      boolean var27 = false;
      boolean var29 = false;
      byte var32 = 0;
      HomeMinecraft.z var34 = null;
      long var10 = var3 ^ 72028524984323L;
      long var12 = var3 ^ 86451755533295L;
      class_339 var15 = F(var10);
      byte var14 = 0;
      class_339 var10000 = var15;
      if (var14 == 0) {
         var10000 = (class_339)(var15 != null ? var15 : new HomeMinecraft.u(var1, var2, var5, var6));
      }

      HomeMinecraft.z var17;
      label162: {
         Object var16 = var10000;
         var17 = r(var16);
         var10000 = var15;
         if (var14 == 0) {
            if (var15 == null) {
               var27 = var7;
               break label162;
            }

            var10000 = var15;
         }

         var27 = var10000.method_49606();
         label157:
         if (var14 == 0) {
            if (var27) {
               var27 = var15.field_22763;
               if (var14 != 0) {
                  break label157;
               }

               if (var15.field_22763) {
                  var27 = ((1) != 0);
                  break label157;
               }
            }

            var27 = ((0) != 0);
         }
      }

      byte var18;
      label149: {
         label166: {
            var18 = ((var27) ? (byte)1 : (byte)0);
            var10000 = var15;
            if (var14 == 0) {
               if (var15 == null) {
                  break label166;
               }

               var10000 = var15;
            }

            var29 = var10000.method_25370();
            byte var10001 = var14;
            if (var3 >= 0L) {
               if (var14 == 0) {
                  if (!var29) {
                     break label166;
                  }

                  var29 = a();
               }

               var10001 = var14;
            }

            if (var10001 != 0) {
               break label149;
            }

            if (var29) {
               var29 = true;
               break label149;
            }
         }

         var29 = false;
      }

      boolean var19 = var29;
      byte var30 = ((var8) ? (byte)1 : (byte)0);
      if (var14 == 0) {
         if (var8) {
            var18 = 0;
         }

         var30 = var18;
      }

      label130:
      if (var30 != 0) {
         var10000 = var15;
         if (var14 == 0) {
            if (var15 == null) {
               break label130;
            }

            var10000 = var15;
         }

         x = var10000;
      }

      float var20;
      float var21;
      label122: {
         label167: {
            var20 = v();
            var21 = var17.L.target(var18 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var20));
            var32 = var18;
            byte var36 = var14;
            if (var3 >= 0L) {
               if (var14 == 0) {
                  if (var18 == 0) {
                     break label167;
                  }

                  var32 = ((class_310.method_1551().field_1729.method_1608()) ? (byte)1 : (byte)0);
               }

               var36 = var14;
            }

            if (var36 != 0) {
               break label122;
            }

            if (var32 != 0) {
               var32 = 1;
               break label122;
            }
         }

         var32 = 0;
      }

      byte var22;
      label109: {
         label168: {
            var22 = var32;
            byte var33 = var14;
            if (var3 >= 0L) {
               if (var14 != 0) {
                  break label168;
               }

               var33 = var22;
            }

            if (var33 != 0) {
               var34 = var17;
               if (var14 != 0) {
                  break label109;
               }

               if (!var17.Z) {
                  var17.r = (float)(Z - var1);
                  var17.O = (float)(C - var2);
                  var17.T = i();
               }
            }

            var17.Z = ((var22) != 0);
         }

         var34 = var17;
      }

      float var23 = var34.F.target(var22 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var20));
      float var24 = var17.N.target(var19 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var20));
      float var25 = Math.min((float)var6 / 2.0F, 10.0F);
      dev.purxiy.gfx.GfxAlphaDepth var35 = var0;
      float var37 = var9 * (var8 ? 0.5F : 1.0F);
      int var10002 = var14;
      if (var3 >= 1L) {
         if (var14 == 0) {
            var0.pushAlpha(var37);
            if (var23 > 0.001F) {
               var0.scaleAround(1.0F - 0.025F * var23, (float)var1 + (float)var5 / 2.0F, (float)var2 + (float)var6 / 2.0F);
            }

            var35 = var0;
            var37 = (float)var1;
         }

         var10002 = var2;
      }

      glassPill(var35, var37, (float)var10002, (float)var5, (float)var6, var25, var21, var24, (var8));
      w(var0, var12, var17, (float)var1, (float)var2, (float)var5, (float)var6, var25);
      var0.popAlpha();
   }

   static void glassPill(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      var0.shadow(var1, var2 + 1.5F, var3, var4, var5, 9.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(1075054642));
      if (var6 > 0.01F) {
         var0.glow(var1, var2, var3, var4, var5, 12.0F + 6.0F * var6, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F * var6));
      }

      var0.glass(
         var1, var2, var3, var4, var5, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-2058471274), dev.purxiy.ui.theme.ThemeUniforms.tint(-1805106492), var6), 1.0F, 0.45F, 0.012F
      );
      var0.roundRectGradient(var1, var2, var3, var4, var5, 0.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(543837183), dev.purxiy.ui.theme.ThemeUniforms.tint(449070576));
      if (var6 > 0.01F) {
         var0.pushAlpha(var6);
         var0.roundRectGradient(var1, var2, var3, var4, var5, 0.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(1029637355), dev.purxiy.ui.theme.ThemeUniforms.tint(869345781));
         var0.popAlpha();
      }

      var0.roundRectCorners(var1, var2, var3, var4, var5, 754974719, 503316479, 16777215, 83886079);
      int var9 = var8 ? 452984831 : dev.purxiy.gfx.GfxHelper_L.lerp(1627389951, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-3695617), 0.95F), var6);
      int var10 = var8 ? 150994943 : dev.purxiy.gfx.GfxHelper_L.lerp(385875967, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.6F), var6);
      var0.roundRectOutlineGradient(var1, var2, var3, var4, var5, 1.0F, 90.0F, var9, var10);
      if (var7 > 0.01F) {
         var0.roundRectOutline(
            var1 - 2.0F, var2 - 2.0F, var3 + 4.0F, var4 + 4.0F, var5 + 2.0F, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1586945), 0.85F * var7)
         );
      }
   }

   private static void w(dev.purxiy.gfx.GfxAlphaDepth var0, long var1, HomeMinecraft.z var3, float var4, float var5, float var6, float var7, float var8) {
      float var10 = (float)(i() - var3.T);
      boolean var9 = false;
      float var10000 = var10;
      if (!var9) {
         if (var10 < 0.0F) {
            return;
         }

         var10000 = var10;
      }

      float var17;
      int var14 = (var17 = var10000 - 0.7F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
      if (!var9) {
         if (var14 > 0) {
            return;
         }

         var14 = ((dev.purxiy.core.asset.AssetMode.reduced()) ? 1 : 0);
      }

      if (var14 == 0) {
         float var11 = var10 / 0.7F;
         float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
         float var13 = 4.0F + Math.max(var6, var7) * 1.1F * var12;
         var0.pushClip(var4, var5, var6, var7, var8);
         float var10001 = var4 + var3.r;
         float var10002 = var5 + var3.O;
         int var10004 = 1132;
         long var10005 = 2366385087554553770L ^ var1;
         var10004 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1453313), 0.0F);
         short var16 = 18054;
         long var10006 = 3824889442758542686L ^ var1;
         var0.circleRadial(var10001, var10002, var13, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1453313), 0.28F * (1.0F - var11)));
         var0.popClip();
      }
   }

   private static boolean a() {
      return class_310.method_1551().method_48186().method_48183();
   }

   public static boolean label(class_339 var0, class_2561 var1, int var2) {
      long var3 = 111497908656775L;
      long var10001 = var3 ^ 43758556514131L;
      int var5 = (int)((var3 ^ 43758556514131L) >>> 48);
      int var6 = (int)((var3 ^ 43758556514131L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var3 ^ 123819457498334L;
      if (B == null) {
         return false;
      } else {
         String var10 = var1.getString();
         if (!supported(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var10)) {
            return false;
         } else {
            dev.purxiy.gfx.GfxAlphaDepth var11 = n();
            HomeMinecraft.z var12 = r(var0);
            float var13 = var12.L.value();
            float var14 = var0.method_75798();
            boolean var15 = var0.field_22763;
            int var16 = var15 ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-286003457), -1, var13) : dev.purxiy.ui.theme.ThemeUniforms.tint(-5923398);
            float var17 = (float)var0.method_46426();
            float var18 = (float)var0.method_46427();
            float var19 = (float)var0.method_25368();
            float var20 = (float)var0.method_25364();
            o(var8, var11);
            var11.pushAlpha(var14);
            float var21 = var12.F.value();
            if (var21 > 0.001F) {
               var11.scaleAround(1.0F - 0.025F * var21, var17 + var19 / 2.0F, var18 + var20 / 2.0F);
            }

            fitText(var11, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var10, var17 + (float)var2, var18, var19 - (float)(var2 * 2), var20, Math.min(9.2F, var20 * 0.46F), var16);
            var11.popAlpha();
            l((char)var5, (short)var6, var7, var11);
            return true;
         }
      }
   }

   static void fitText(dev.purxiy.gfx.GfxAlphaDepth var0, dev.purxiy.gfx.font.FontResource var1, String var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      dev.purxiy.core.i18n.I18n.pause();

      try {
         float var9 = var0.textWidth(var1, var2, var7);
         if (var9 > var5 && var9 > 0.0F) {
            var7 = Math.max(var7 * 0.82F, var7 * var5 / var9);
            var9 = var0.textWidth(var1, var2, var7);
         }

         float var10 = var4 + var6 / 2.0F;
         if (!(var9 <= var5)) {
            float var11 = var9 - var5;
            float var12 = Math.max(3.0F, var11 * 0.5F);
            double var13 = (double)(GfxPurxiyHUD.get().time() / var12);
            float var15 = (float)(Math.sin(var13 * Math.PI * 2.0) * 0.5 + 0.5);
            var0.pushClip(var3, var4, var5, var6);
            var0.text(var1, var2, var3 - var11 * var15, var10, var7, var8, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            var0.popClip();
            return;
         }

         var0.text(var1, var2, var3 + var5 / 2.0F, var10, var7, var8, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   static boolean supported(dev.purxiy.gfx.font.FontResource var0, String var1) {
      int var2 = 0;

      while (var2 < var1.length()) {
         int var3 = var1.codePointAt(var2);
         var2 += Character.charCount(var3);
         if (var3 > 32 && !var0.hasGlyph(var3)) {
            return false;
         }
      }

      return true;
   }

   public static boolean link(class_339 var0, class_2561 var1) {
      long var2 = 117615817228742L;
      long var10001 = var2 ^ 44379444812818L;
      int var4 = (int)((var2 ^ 44379444812818L) >>> 48);
      int var5 = (int)((var2 ^ 44379444812818L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      long var7 = var2 ^ 139690707212191L;
      if (B == null) {
         return false;
      } else {
         String var9 = var1.getString();
         if (!supported(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var9)) {
            return false;
         } else {
            dev.purxiy.gfx.GfxAlphaDepth var10 = n();
            HomeMinecraft.z var11 = r(var0);
            boolean var12 = var0.method_25367();
            if (var0.method_49606()) {
               x = var0;
            }

            float var13 = var11.L.target(var12 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(v()));
            float var14 = 7.2F;
            float var15 = (float)(var0.method_46426() + var0.method_25368());
            float var16 = (float)var0.method_46427() + (float)var0.method_25364() / 2.0F;
            o(var7, var10);
            var10.pushAlpha(var0.method_75798());
            dev.purxiy.core.i18n.I18n.pause();
            float var17 = var10.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var9, var14);
            float var18 = Math.min((float)var0.method_46426(), var15 - var17);
            var10.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               var9,
               var18,
               var16,
               var14,
               dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-1712724993), -1, var13),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            dev.purxiy.core.i18n.I18n.resume();
            if (var13 > 0.01F) {
               var10.rect(var18, var16 + 4.6F, var17 * var13, 0.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1586945), 0.8F * var13));
            }

            var10.popAlpha();
            l((char)var4, (short)var5, var6, var10);
            return true;
         }
      }
   }

   public static boolean title(class_339 var0, class_2561 var1) {
      long var2 = 5966870848702L;
      long var10001 = var2 ^ 78929440094570L;
      int var4 = (int)((var2 ^ 78929440094570L) >>> 48);
      int var5 = (int)((var2 ^ 78929440094570L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      long var7 = var2 ^ 18251778978535L;
      class_437 var9 = B;
      if (var9 != null && var1.getString().equals(var9.method_25440().getString())) {
         String var10 = var1.getString();
         if (!var10.isEmpty() && supported(dev.purxiy.gfx.font.FontInterRegular.BOLD, var10)) {
            dev.purxiy.gfx.GfxAlphaDepth var11 = n();
            o(var7, var11);
            var11.pushAlpha(var0.method_75798());
            float var12 = (float)var0.method_46426() + (float)var0.method_25368() / 2.0F;
            float var13 = (float)var0.method_46427() + (float)var0.method_25364() / 2.0F;
            dev.purxiy.core.i18n.I18n.pause();
            var11.textGlow(
               dev.purxiy.gfx.font.FontInterRegular.BOLD,
               var10,
               var12,
               var13,
               11.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16120300), 0.55F),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.0F,
               1.5F,
               6.0F
            );
            var11.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, var10, var12, var13, 11.0F, -1, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE, -0.01F);
            dev.purxiy.core.i18n.I18n.resume();
            var11.popAlpha();
            l((char)var4, (short)var5, var6, var11);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void W(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, long var2, int var4, int var5, int var6, boolean var7, float var8) {
      boolean var20 = false;
      int var22 = 0;
      long var9 = var2 ^ 105080089231393L;
      class_339 var12 = F(var9);
      boolean var11 = false;
      class_339 var10000 = var12;
      if (!var11) {
         var10000 = (class_339)(var12 != null ? var12 : new HomeMinecraft.u(var1, var4, var5, var6));
      }

      HomeMinecraft.z var13;
      label74: {
         label78: {
            var13 = r(var10000);
            var10000 = var12;
            if (!var11) {
               if (var12 == null) {
                  break label78;
               }

               var10000 = var12;
            }

            var20 = var10000.method_49606();
            if (var11) {
               break label74;
            }

            if (var20) {
               var20 = true;
               break label74;
            }
         }

         var20 = false;
      }

      boolean var14 = var20;
      float var15 = v();
      float var16 = var13.L.target(var14 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var15));
      float var17 = var13.N.target(var7 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var15));
      float var18 = Math.min((float)var6 / 2.0F, 6.0F);
      if (var2 > 1L) {
         var0.pushAlpha(var8);
         dev.purxiy.gfx.GfxAlphaDepth var21 = var0;
         float var10001 = (float)var1;
         int var10002 = var4 + 1;
         if (!var11) {
            label81: {
               float var23 = (float)var10002;
               float var10003 = (float)var5;
               int var10004 = var6;
               if (var2 > 1L) {
                  float var28 = (float)var6;
                  short var10007 = 13139;
                  long var10008 = 4350118274471103296L ^ var2;
                  var0.shadow(var10001, var23, var10003, var28, var18, 8.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(805634832));
                  if (var17 > 0.01F) {
                     var0.glow((float)var1, (float)var4, (float)var5, (float)var6, var18, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.18F * var17));
                  }

                  var21 = var0;
                  var22 = var1;
                  if (var2 <= 0L) {
                     break label81;
                  }

                  var10001 = (float)var1;
                  var23 = (float)var4;
                  var10003 = (float)var5;
                  var10004 = var6;
               }

               float var29 = (float)var10004;
               int var10006 = 12441;
               long var33 = 6764542513057564829L ^ var2;
               var10006 = dev.purxiy.ui.theme.ThemeUniforms.tint(-1609298384);
               short var34 = 17711;
               long var37 = 7964950092697992492L ^ var2;
               var21.glass(var10001, var23, var10003, var29, var18, dev.purxiy.gfx.GfxHelper_L.lerp(var10006, dev.purxiy.ui.theme.ThemeUniforms.tint(-1675881406), var16), 1.0F, 0.45F, 0.01F);
               float var24 = (float)var1;
               var10003 = (float)var4;
               float var30 = (float)var5;
               float var10005 = (float)var6;
               short var35 = 32475;
               var37 = 2739882380187420371L ^ var2;
               short var39 = 4349;
               long var10009 = 3107588600711948529L ^ var2;
               var0.roundRectCorners(var24, var10003, var30, var10005, var18, 402653184, 402653184, 0, 0);
               if (var11) {
                  return;
               }

               var21 = var0;
               var22 = var1;
            }

            var10001 = (float)var22;
            var10002 = var4;
         }

         float var25 = (float)var10002;
         float var27 = (float)var5;
         float var31 = (float)var6;
         short var36 = 14936;
         long var40 = 6044284192921748056L ^ var2;
         short var41 = 27805;
         long var42 = 5211913645718754452L ^ var2;
         var21.roundRectOutline(var10001, var25, var27, var31, var18, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(520093695, 822083583, var16));
         if (var2 <= 1L) {
            return;
         }
      }

      if (var17 > 0.01F) {
         var0.pushAlpha(var17);
         var0.roundRectOutlineGradient(
            (float)var1,
            (float)var4,
            (float)var5,
            (float)var6,
            var18,
            1.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.85F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.PINK, 0.7F)
         );
         var0.popAlpha();
      }

      var0.popAlpha();
   }

   private static void i(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, int var2, int var3, int var4, boolean var5, float var6, long var7) {
      boolean var19 = false;
      long var9 = var7 ^ 125494124312580L;
      class_339 var12 = F(var9);
      boolean var11 = false;
      class_339 var10000 = var12;
      if (!var11) {
         var10000 = (class_339)(var12 != null ? var12 : new HomeMinecraft.u(var1, var2, var3, var4));
      }

      HomeMinecraft.z var13;
      label61: {
         var13 = r(var10000);
         var10000 = var12;
         if (!var11) {
            if (var12 == null) {
               var19 = var5;
               break label61;
            }

            var10000 = var12;
         }

         var19 = var10000.method_49606();
      }

      boolean var14;
      var14 = var19;
      label55:
      if (var14) {
         var10000 = var12;
         if (!var11) {
            if (var12 == null) {
               break label55;
            }

            var10000 = var12;
         }

         x = var10000;
      }

      float var15;
      float var22;
      label47: {
         label65: {
            var15 = var13.L.target(var14 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(v()));
            class_339 var10001 = var12;
            if (!var11) {
               if (var12 == null) {
                  break label65;
               }

               var10001 = var12;
            }

            boolean var21 = var10001.method_25370();
            if (!var11) {
               if (!var21) {
                  break label65;
               }

               var21 = a();
            }

            if (var21) {
               var22 = 1.0F;
               break label47;
            }
         }

         var22 = 0.0F;
      }

      float var16 = var13.N.target(var22).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(v()));
      float var17 = Math.min((float)var4 / 2.0F, 10.0F);
      var0.pushAlpha(var6);
      glassPill(var0, (float)var1, (float)var2, (float)var3, (float)var4, var17, var15 * 0.6F, var16, false);
      var0.popAlpha();
      h = var12;
      D = (float)var1;
      L = (float)var2;
      s = (float)var3;
      a = (float)var4;
   }

   private static void Q(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, int var2, long var3, int var5, int var6, boolean var7, float var8) {
      long var9 = var3 ^ 11990551661239L;
      class_339 var12 = F(var9);
      float var13 = Math.min(a / 2.0F, 10.0F);
      float var14 = (float)var1 + (float)var5 / 2.0F;
      boolean var11 = false;
      var0.pushAlpha(var8);
      if (h == var12 && s > 0.0F) {
         var0.pushClip(D, L, s, a, var13);
         float var10001 = D;
         float var10002 = L;
         float var10003 = Math.max(0.0F, var14 - D);
         float var10004 = a;
         int var10007 = 16946;
         long var10008 = 3752252917430890657L ^ var3;
         var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(861865195);
         short var28 = 30678;
         long var10009 = 1585273971937609040L ^ var3;
         var0.roundRectGradient(var10001, var10002, var10003, var10004, 0.0F, 0.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(1555374068));
         var0.popClip();
      }

      Object var10000 = var12;
      if (!var11) {
         var10000 = var12 != null ? var12 : new HomeMinecraft.u(var1, var2, var5, var6);
      }

      HomeMinecraft.z var15 = r(var10000);
      float var16 = var15.L.value();
      float var17 = 2.4F + var16 * 0.6F;
      float var18 = 3.2F + var16 * 0.8F;
      var0.glow(
         var14 - var17 / 2.0F, (float)(var2 + 2), var17, (float)(var6 - 4), var17 / 2.0F, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.3F + 0.25F * var16)
      );
      float var19 = var14 - var17 / 2.0F;
      float var21 = (float)var2 + 1.5F;
      float var10005 = var17 / 2.0F;
      short var10006 = 6296;
      long var26 = 920189269226777089L ^ var3;
      var0.roundRect(var19, var21, var17, var18, var10005, dev.purxiy.ui.theme.ThemeUniforms.tint(-218367745));
      var19 = var14 - var17 / 2.0F;
      var21 = (float)(var2 + var6) - 1.5F - var18;
      var10005 = var17 / 2.0F;
      var10006 = 26464;
      var26 = 7698458855894128098L ^ var3;
      var0.roundRect(var19, var21, var17, var18, var10005, dev.purxiy.ui.theme.ThemeUniforms.tint(-218367745));
      var0.popAlpha();
   }

   public static boolean sliderLabel(class_339 var0, class_2561 var1) {
      long var2 = 38397009588913L;
      long var10001 = var2 ^ 105864301604709L;
      int var4 = (int)((var2 ^ 105864301604709L) >>> 48);
      int var5 = (int)((var2 ^ 105864301604709L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      long var7 = var2 ^ 60579840992488L;
      if (B == null) {
         return false;
      } else {
         String var9 = var1.getString();
         if (!supported(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var9)) {
            return false;
         } else {
            dev.purxiy.gfx.GfxAlphaDepth var10 = n();
            float var11 = (float)var0.method_46426();
            float var12 = (float)var0.method_46427();
            float var13 = (float)var0.method_25368();
            float var14 = (float)var0.method_25364();
            float var15 = Math.min(9.2F, var14 * 0.46F);
            o(var7, var10);
            var10.pushAlpha(var0.method_75798());
            dev.purxiy.core.i18n.I18n.pause();
            if (var10.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var9, var15) <= var13 - 8.0F) {
               var10.textGlow(
                  dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                  var9,
                  var11 + var13 / 2.0F,
                  var12 + var14 / 2.0F,
                  var15,
                  dev.purxiy.ui.theme.ThemeUniforms.tint(-1945500140),
                  dev.purxiy.gfx.font.FontMode2.CENTER,
                  dev.purxiy.gfx.font.FontMode.MIDDLE,
                  0.0F,
                  1.0F,
                  3.0F
               );
            }

            dev.purxiy.core.i18n.I18n.resume();
            fitText(
               var10, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var9, var11 + 4.0F, var12, var13 - 8.0F, var14, var15, var0.field_22763 ? -1 : dev.purxiy.ui.theme.ThemeUniforms.tint(-5923398)
            );
            var10.popAlpha();
            l((char)var4, (short)var5, var6, var10);
            return true;
         }
      }
   }

   private static void F(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, int var2, int var3, int var4, byte var5, boolean var6, long var7, boolean var9, float var10) {
      boolean var24 = false;
      long var11 = (long)var5 << 56 | var7 << 8 >>> 8;
      long var13 = var11 ^ 113994987015308L;
      class_339 var16 = F(var13);
      boolean var15 = false;
      class_339 var10000 = var16;
      if (!var15) {
         var10000 = (class_339)(var16 != null ? var16 : new HomeMinecraft.u(var1, var2, var3, var4));
      }

      HomeMinecraft.z var17;
      label59: {
         var17 = r(var10000);
         var10000 = var16;
         if (!var15) {
            if (var16 == null) {
               var24 = var9;
               break label59;
            }

            var10000 = var16;
         }

         var24 = var10000.method_49606();
      }

      boolean var18;
      var18 = var24;
      label53:
      if (var18) {
         var10000 = var16;
         if (!var15) {
            if (var16 == null) {
               break label53;
            }

            var10000 = var16;
         }

         x = var10000;
      }

      float var19 = v();
      float var20 = var17.L.target(var18 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var19));
      float var21 = var17.n.target(var6 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var19));
      float var22 = (float)Math.min(var3, var4) * 0.28F;
      if (var7 > 1L) {
         dev.purxiy.gfx.GfxAlphaDepth var26 = var0;
         float var10001 = var10;
         if (!var15) {
            var0.pushAlpha(var10);
            var26 = var0;
            if (var7 >= 1L) {
               var0.shadow((float)var1, (float)(var2 + 1), (float)var3, (float)var4, var22, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(27615, 6119931594520960880L ^ var11)));
               var0.glass(
                  (float)var1,
                  (float)var2,
                  (float)var3,
                  (float)var4,
                  var22,
                  dev.purxiy.gfx.GfxHelper_L.lerp(
                     dev.purxiy.ui.theme.ThemeUniforms.tint(a(28671, 6543291971659406163L ^ var11)), dev.purxiy.ui.theme.ThemeUniforms.tint(a(3920, 801409040190274544L ^ var11)), var20
                  ),
                  1.0F,
                  0.45F,
                  0.01F
               );
               if (var21 > 0.01F) {
                  var0.pushAlpha(var21);
                  var0.glow((float)var1, (float)var2, (float)var3, (float)var4, var22, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F));
                  var0.roundRectGradient((float)var1, (float)var2, (float)var3, (float)var4, var22, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
                  var0.roundRectCorners(
                     (float)var1,
                     (float)var2,
                     (float)var3,
                     (float)var4,
                     var22,
                     a(21585, 2749943028924850418L ^ var11),
                     a(13024, 3813816863715345994L ^ var11),
                     a(25618, 6512335328349327529L ^ var11),
                     a(16374, 976612022970141516L ^ var11)
                  );
                  var0.popAlpha();
                  var0.icon(
                     a(1560912630 - 12469, 1560912630 - 29181, (int)var11),
                     (float)var1 + (float)var3 / 2.0F,
                     (float)var2 + (float)var4 / 2.0F,
                     (float)Math.min(var3, var4) * (0.55F + 0.15F * var21),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var21)
                  );
               }

               var26 = var0;
            }

            var10001 = (float)var1;
         }

         var26.roundRectOutline(
            var10001,
            (float)var2,
            (float)var3,
            (float)var4,
            var22,
            1.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(
               a(22204, 2381460832691954199L ^ var11),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(6515, 4455540029583060431L ^ var11)), 0.9F),
               Math.max(var20, var21 * 0.6F)
            )
         );
         var0.popAlpha();
      }
   }

   private static void m(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, long var2, int var4, int var5, int var6, boolean var7, boolean var8, float var9) {
      boolean var26 = false;
      float var27 = 0.0F;
      long var10 = var2 ^ 66027490813768L;
      class_339 var13 = F(var10);
      boolean var12 = false;
      class_339 var10000 = var13;
      if (!var12) {
         var10000 = (class_339)(var13 != null ? var13 : new HomeMinecraft.u(var1, var4, var5, var6));
      }

      HomeMinecraft.z var14;
      label57: {
         var14 = r(var10000);
         var10000 = var13;
         if (!var12) {
            if (var13 == null) {
               var26 = var8;
               break label57;
            }

            var10000 = var13;
         }

         var26 = var10000.method_49606();
      }

      boolean var15 = var26;
      if (var15 && var13 != null && !var7) {
         x = var13;
      }

      float var18;
      float var20;
      float var21;
      float var22;
      float var23;
      float var24;
      float var10001;
      float var16 = v();
      float var17 = var14.L.target(var15 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var16));
      var18 = var14.n.target(var7 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var16));
      float var19 = 3.0F;
      var20 = (float)var1 + var19;
      var21 = (float)var4 + var19;
      var22 = (float)var5 - var19 * 2.0F;
      var23 = (float)var6 - var19 * 2.0F;
      var24 = var23 / 2.0F;
      var0.pushAlpha(var9);
      var27 = var17;
      var10001 = 0.01F;
      label48:
      if (!var12) {
         if (var17 > 0.01F) {
            var27 = var18;
            var10001 = 0.99F;
            if (var12) {
               break label48;
            }

            if (var18 < 0.99F) {
               var0.roundRect(var20, var21, var22, var23, var24, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * var17 * (1.0F - var18)));
            }
         }

         var27 = var18;
         var10001 = 0.01F;
      }

      if (var27 > var10001) {
         var0.pushAlpha(var18);
         glassPill(var0, var20, var21, var22, var23, var24, 0.85F, 0.0F, false);
         var0.popAlpha();
      }

      var0.popAlpha();
   }

   public static boolean tabLabel(class_339 var0, class_2561 var1, boolean var2) {
      long var3 = 87137676689328L;
      long var10001 = var3 ^ 15273546048100L;
      int var5 = (int)((var3 ^ 15273546048100L) >>> 48);
      int var6 = (int)((var3 ^ 15273546048100L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var3 ^ 99731384117737L;
      if (B == null) {
         return false;
      } else {
         String var10 = var1.getString();
         if (!supported(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var10)) {
            return false;
         } else {
            dev.purxiy.gfx.GfxAlphaDepth var11 = n();
            HomeMinecraft.z var12 = r(var0);
            int var13 = !var0.field_22763
               ? dev.purxiy.ui.theme.ThemeUniforms.tint(-7568218)
               : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4607530), -1, var12.L.value() * 0.6F), -1, var12.n.value());
            o(var8, var11);
            var11.pushAlpha(var0.method_75798());
            fitText(
               var11,
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               var10,
               (float)(var0.method_46426() + 4),
               (float)var0.method_46427(),
               (float)(var0.method_25368() - 8),
               (float)var0.method_25364(),
               8.6F,
               var13
            );
            var11.popAlpha();
            l((char)var5, (short)var6, var7, var11);
            return true;
         }
      }
   }

   public static void listRow(class_350<?> var0, class_8021 var1, boolean var2, boolean var3) {
      long var4 = 80337538614505L;
      long var10001 = var4 ^ 12874138851645L;
      int var6 = (int)((var4 ^ 12874138851645L) >>> 48);
      int var7 = (int)((var4 ^ 12874138851645L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = var4 ^ 102142334030512L;
      if (B != null && var0 instanceof class_4280) {
         String var11 = var1.getClass().getSimpleName();
         int var24 = -175371660 - -28767;
         if (!var11.contains("Header")) {
            int var25 = -175371660 - -28765;
            if (!var11.contains("NoWorlds")) {
               dev.purxiy.gfx.GfxAlphaDepth var12 = n();
               HomeMinecraft.z var13 = r(var1);
               float var14 = v();
               float var15 = var13.L.target(var3 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var14));
               float var16 = var13.n.target(var2 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var14));
               if (var3 && !var2) {
                  x = var1;
               }

               float var17 = (float)(var1.method_46426() - 3);
               float var18 = (float)var1.method_46427() + 0.5F;
               float var19 = (float)(var1.method_25368() + 6);
               float var20 = (float)(var1.method_25364() - 1);
               float var21 = 7.0F;
               o(var9, var12);
               var12.pushClip((float)var0.method_46426(), (float)var0.method_46427(), (float)var0.method_25368(), (float)var0.method_25364());
               var12.pushAlpha(var0.method_75798());
               var12.shadow(var17, var18 + 1.5F, var19, var20, var21, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(738525968));
               if (var16 > 0.01F) {
                  var12.glow(var17, var18, var19, var20, var21, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.26F * var16));
               }

               var12.glass(
                  var17,
                  var18,
                  var19,
                  var20,
                  var21,
                  dev.purxiy.gfx.GfxHelper_L.lerp(
                     dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-1809047972), dev.purxiy.ui.theme.ThemeUniforms.tint(-1808259984), var15), dev.purxiy.ui.theme.ThemeUniforms.tint(-1706809212), var16
                  ),
                  1.0F,
                  0.45F,
                  0.012F
               );
               if (var16 > 0.01F) {
                  var12.pushAlpha(var16);
                  var12.roundRectGradient(var17, var18, var19, var20, var21, 0.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(643761387), dev.purxiy.ui.theme.ThemeUniforms.tint(349252085));
                  var12.popAlpha();
               }

               var12.roundRectCorners(var17, var18, var19, var20, var21, 352321535, 218103807, 16777215, 50331647);
               int var22 = dev.purxiy.gfx.GfxHelper_L.lerp(
                  dev.purxiy.gfx.GfxHelper_L.lerp(486539263, 822083583, var15), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-3695617), 0.95F), var16
               );
               int var23 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(150994943, 352321535, var15), dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.55F), var16);
               var12.roundRectOutlineGradient(var17, var18, var19, var20, var21, 1.0F, 90.0F, var22, var23);
               var12.popAlpha();
               var12.popClip();
               l((char)var6, (short)var7, var8, var12);
               return;
            }
         }
      }
   }

   public static boolean hidesSelection(class_350<?> var0) {
      return B != null && var0 instanceof class_4280;
   }

   public static boolean click() {
      class_310 var0 = class_310.method_1551();
      if (skins(var0.field_1755) && dev.purxiy.loader.fabric.FabricListener_W.active()) {
         HomeSounds.play(HomeMode.a);
         return true;
      } else {
         return false;
      }
   }
   static {
      String[] var13 = new String[44];
      int var11 = 0;
      String var10 = "d}\u0092\u0097_\u009f\u008aâ\u0091'\b\u0018$0rI2öK&YªJóËd@\\\u0085\u0012\u0014 ä³¨\u0085äíÍ+\u0093Ò\u0083/5°y·Øé\u001coïÀ÷\u001f\u0010\u0019\u0006ã,¿3_n\u0016\u001f¸ý/²\u00887\u00162{òzX\u0015S\u0014\u0012¼½${\u009e\u001a9\n9y*B$^FG³8\n\u0004M}\u0014aO\u0098\u0006øOµ\u001e\u0089(gz\u008dé3'_4f\u001fh\u0081k\u009aV\u000bå\u0091Òøc\u0005Öí}Á\u0084jB\u0000Ão\u001c6èæû§ám\t\u0015e\u0090Æ>ÈýìJ\u001d¨½\u000b\u008fl\u009cì\u0082Y1\u008d\u008e¿\u008b§2ºãW3oÕaU±\u0006[Gj\tÍÂ\u0087ØUö\f\no!\u0081hQ«¨o,=\b>¥¥Ò\u0011`\u008c\u0019m+©\u00ad{³$a(ö ÉÓ\u0096äK\u0005ÿ\u0099v.ì$×ÛäC\u0091\u0005S¦£]i\u0089Òß\u0093M\u0095cCRmh¬p\u0018\u000eLD:\u0004¨\u001d¹Î°Ø\u0019¬Y\u008b\u0013|\u000fîæ\te\u0095¹´mÂ\u001b¹TP\u0014\u000b1õÅ;\tÄYÕ\u0011ú\u000b¶¤\u0084\u00129ÙïAÐx4¾\u0087HQýÇ\u0015%äÒº\u0014\u0095\b¬9\u0098Jr_\u0083|î.ÕÔq$Æ¶\u0097É\r9àêm¡\u0085ÇP¾«á`\u0093)ÅúÙù¹%\u000etL\u0017-\u0080ÃºC\u000fG\u0011\u0086èé\u0002\u0087§F\\À\u009aÈé\u0097\u008e~o\u0000PãE+\u00adî\u0011+Ï{ÁbU-»a\u0016\u008aj_\u0017»¡9\t?»ªM\u0015\u0080KÕ;\u0013uØ°#\u001b\t\u00020\u0080}\u0019r`¸?þ¹®) Ëz\u0018é\u0081'\t4¬\u001f1\u0081@\u009e8\u0016X%2ã\u008cÅ\u0092/\u00ad,Ë½kD\u000b\u008a\u0019³öhæ\u0000±a á\u0093¢Ó\\k@ÛéLZ\u0017JQÝÉ>\fvnðÔ²ïÝäü\u0080\u0084\u000e\u00165û¸G\u001a\u0085\"¡\u0084O\u0099/|`<\u0080h\u008d¡Ü³\u009a\r%\u0099º\u000bZ\f*\u0097\u0088e\u008f\rù\u0018á\u001d\"\u009bI\u001eHÅÀ1\u0005\u0004_n\"{£¥\u0085\u008aµs·\u0013\u000fîËÃAuEÏ®0\\\u001b©\u009cÛZ\t¥\u0000\u0086jü]¥^A\r\u0095Ðz`bQ`:MrXr±-\u0082E1\u000e¤Û\u00ad«8ì£ÿ\u0012Uyò\u0000®n\u001fôù$r#2A\u001c%Ø\u0005\u0098õÌ\u001fnüÊÍ5\u0094¬\u0095{H\u001f¬\u001b\u008b[|\u0006îÑ\u001dAªõ\u0016Hñà`m\u0012©EwÁ!Ä¨\u008c¾ñ¼C\t¿\r\u009b\u0090%j\u009fú`\rw?ðß\u0013\u0096\u0003Õ´\u0003\"uB%VÜ«=÷½Çguu\nÌ'7Ô#Å\u0083\u008f?äHµrx\u0083»\u009f\u009c|9x\u0018\u0010\u001c\u0018ñ\u001bä\u0082\u0082h]`Ê\n\u0090È\u000f;\u001e\u0089\n\u0087½65xÆ\u009c5\\B\u000bD\u000fç\u0081â\bQlK\u009b«ÿ\u000e/½æ»)\u0090æszìU¤z\u0019Ö\u0087¸\u0096½éï\u0012\r,k¼|'©\tR;[·Ñx\u0089\u0083\u008f¿L\u0014ÆÕÝ1!ÅPÙ¬¹\u008f\u000e!L½-ÕÃ\u0011HMG\u009aòW\u0096¤Ôß\u008dWkOz.à[\u0085\u0018¸Ç\u0096OÿÿÒ\u0083x¹\u0099N/\u0013ß)\u008a\u009d G\u0017]4Å\u000e\u007f\u0092Û®lÅ¤\u0006?\u0098\u0092Éù:";
      int var12 = "d}\u0092\u0097_\u009f\u008aâ\u0091'\b\u0018$0rI2öK&YªJóËd@\\\u0085\u0012\u0014 ä³¨\u0085äíÍ+\u0093Ò\u0083/5°y·Øé\u001coïÀ÷\u001f\u0010\u0019\u0006ã,¿3_n\u0016\u001f¸ý/²\u00887\u00162{òzX\u0015S\u0014\u0012¼½${\u009e\u001a9\n9y*B$^FG³8\n\u0004M}\u0014aO\u0098\u0006øOµ\u001e\u0089(gz\u008dé3'_4f\u001fh\u0081k\u009aV\u000bå\u0091Òøc\u0005Öí}Á\u0084jB\u0000Ão\u001c6èæû§ám\t\u0015e\u0090Æ>ÈýìJ\u001d¨½\u000b\u008fl\u009cì\u0082Y1\u008d\u008e¿\u008b§2ºãW3oÕaU±\u0006[Gj\tÍÂ\u0087ØUö\f\no!\u0081hQ«¨o,=\b>¥¥Ò\u0011`\u008c\u0019m+©\u00ad{³$a(ö ÉÓ\u0096äK\u0005ÿ\u0099v.ì$×ÛäC\u0091\u0005S¦£]i\u0089Òß\u0093M\u0095cCRmh¬p\u0018\u000eLD:\u0004¨\u001d¹Î°Ø\u0019¬Y\u008b\u0013|\u000fîæ\te\u0095¹´mÂ\u001b¹TP\u0014\u000b1õÅ;\tÄYÕ\u0011ú\u000b¶¤\u0084\u00129ÙïAÐx4¾\u0087HQýÇ\u0015%äÒº\u0014\u0095\b¬9\u0098Jr_\u0083|î.ÕÔq$Æ¶\u0097É\r9àêm¡\u0085ÇP¾«á`\u0093)ÅúÙù¹%\u000etL\u0017-\u0080ÃºC\u000fG\u0011\u0086èé\u0002\u0087§F\\À\u009aÈé\u0097\u008e~o\u0000PãE+\u00adî\u0011+Ï{ÁbU-»a\u0016\u008aj_\u0017»¡9\t?»ªM\u0015\u0080KÕ;\u0013uØ°#\u001b\t\u00020\u0080}\u0019r`¸?þ¹®) Ëz\u0018é\u0081'\t4¬\u001f1\u0081@\u009e8\u0016X%2ã\u008cÅ\u0092/\u00ad,Ë½kD\u000b\u008a\u0019³öhæ\u0000±a á\u0093¢Ó\\k@ÛéLZ\u0017JQÝÉ>\fvnðÔ²ïÝäü\u0080\u0084\u000e\u00165û¸G\u001a\u0085\"¡\u0084O\u0099/|`<\u0080h\u008d¡Ü³\u009a\r%\u0099º\u000bZ\f*\u0097\u0088e\u008f\rù\u0018á\u001d\"\u009bI\u001eHÅÀ1\u0005\u0004_n\"{£¥\u0085\u008aµs·\u0013\u000fîËÃAuEÏ®0\\\u001b©\u009cÛZ\t¥\u0000\u0086jü]¥^A\r\u0095Ðz`bQ`:MrXr±-\u0082E1\u000e¤Û\u00ad«8ì£ÿ\u0012Uyò\u0000®n\u001fôù$r#2A\u001c%Ø\u0005\u0098õÌ\u001fnüÊÍ5\u0094¬\u0095{H\u001f¬\u001b\u008b[|\u0006îÑ\u001dAªõ\u0016Hñà`m\u0012©EwÁ!Ä¨\u008c¾ñ¼C\t¿\r\u009b\u0090%j\u009fú`\rw?ðß\u0013\u0096\u0003Õ´\u0003\"uB%VÜ«=÷½Çguu\nÌ'7Ô#Å\u0083\u008f?äHµrx\u0083»\u009f\u009c|9x\u0018\u0010\u001c\u0018ñ\u001bä\u0082\u0082h]`Ê\n\u0090È\u000f;\u001e\u0089\n\u0087½65xÆ\u009c5\\B\u000bD\u000fç\u0081â\bQlK\u009b«ÿ\u000e/½æ»)\u0090æszìU¤z\u0019Ö\u0087¸\u0096½éï\u0012\r,k¼|'©\tR;[·Ñx\u0089\u0083\u008f¿L\u0014ÆÕÝ1!ÅPÙ¬¹\u008f\u000e!L½-ÕÃ\u0011HMG\u009aòW\u0096¤Ôß\u008dWkOz.à[\u0085\u0018¸Ç\u0096OÿÿÒ\u0083x¹\u0099N/\u0013ß)\u008a\u009d G\u0017]4Å\u000e\u007f\u0092Û®lÅ¤\u0006?\u0098\u0092Éù:"
         .length();
      char var9 = '\n';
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
                     case 0 -> 52;
                     case 1 -> 43;
                     case 2 -> 101;
                     case 3 -> 126;
                     case 4 -> 44;
                     case 5 -> 93;
                     default -> 2;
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
                     b = var13;
                     c = new String[44];
                     long var0 = 32764046969677L;
                     long[] var6 = new long[23];
                     int var3 = 0;
                     String var4 = "pý8\u001e@\u000bµO\u007f-Ò\u0004v\u0081M>ãÛ\u0085\u0010ëM>\u008bbÉ¬\u000bttÚÖBÌ«f!Ñ\u00827\nâ\u008a\u0098\u008e%¶4:\u008aÍ\u0010Ü \"ý&\u008b\f½\u00ad\u008e\u009b^û¾+ééþÔ¶\u001cDÉí\u0085;cb\u0004<Õê½(\u0013û\u001af+â\u0087ÈX3¾Úmò}ª`øÃ\tòÃ\u0085*\r@;\u009a¹ù_;¥\u000be¬¤-&\u001bs{Ö^Æî\u0092\u0080çÿýÿ\u0099áäÌì\u0018\bp\u00ad23ê3\u008d3Ô#kë\u0015èh{\u001aÑDÍ\u0084q\u000e";
                     int var5 = "pý8\u001e@\u000bµO\u007f-Ò\u0004v\u0081M>ãÛ\u0085\u0010ëM>\u008bbÉ¬\u000bttÚÖBÌ«f!Ñ\u00827\nâ\u008a\u0098\u008e%¶4:\u008aÍ\u0010Ü \"ý&\u008b\f½\u00ad\u008e\u009b^û¾+ééþÔ¶\u001cDÉí\u0085;cb\u0004<Õê½(\u0013û\u001af+â\u0087ÈX3¾Úmò}ª`øÃ\tòÃ\u0085*\r@;\u009a¹ù_;¥\u000be¬¤-&\u001bs{Ö^Æî\u0092\u0080çÿýÿ\u0099áäÌì\u0018\bp\u00ad23ê3\u008d3Ô#kë\u0015èh{\u001aÑDÍ\u0084q\u000e"
                        .length();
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
                                    e = var6;
                                    f = new Integer[23];
                                    F = new WeakHashMap<>();
                                    n = new ArrayDeque<>();
                                    K = new ArrayDeque<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0092 {\u0080\u0084\u0006\u001b¡)¼ßÔ`\u008aCÃ";
                                 var5 = "\u0092 {\u0080\u0084\u0006\u001b¡)¼ßÔ`\u008aCÃ".length();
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
                  if (var11 >= var13.length) {
                     break label70;
                  }
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "~âÑd7á\u0087*=Ò9û/n.s-\\ê\u0094d¬:tpé\u0090<¡\u0013×ç\f\u008b)O<Eò#G#ô\u007f\u0080";
                  var12 = "~âÑd7á\u0087*=Ò9û/n.s-\\ê\u0094d¬:tpé\u0090<¡\u0013×ç\f\u008b)O<Eò#G#ô\u007f\u0080".length();
                  var9 = ' ';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -455) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 22;
            case 1 -> 143;
            case 2 -> 102;
            case 3 -> 67;
            case 4 -> 0;
            case 5 -> 160;
            case 6 -> 227;
            case 7 -> 64;
            case 8 -> 54;
            case 9 -> 100;
            case 10 -> 27;
            case 11 -> 82;
            case 12 -> 45;
            case 13 -> 39;
            case 14 -> 128;
            case 15 -> 15;
            case 16 -> 9;
            case 17 -> 114;
            case 18 -> 28;
            case 19 -> 104;
            case 20 -> 231;
            case 21 -> 123;
            case 22 -> 207;
            case 23 -> 149;
            case 24 -> 124;
            case 25 -> 86;
            case 26 -> 56;
            case 27 -> 44;
            case 28 -> 18;
            case 29 -> 223;
            case 30 -> 97;
            case 31 -> 99;
            case 32 -> 109;
            case 33 -> 35;
            case 34 -> 159;
            case 35 -> 92;
            case 36 -> 106;
            case 37 -> 59;
            case 38 -> 249;
            case 39 -> 182;
            case 40 -> 195;
            case 41 -> 66;
            case 42 -> 38;
            case 43 -> 172;
            case 44 -> 62;
            case 45 -> 16;
            case 46 -> 208;
            case 47 -> 29;
            case 48 -> 236;
            case 49 -> 188;
            case 50 -> 101;
            case 51 -> 150;
            case 52 -> 239;
            case 53 -> 238;
            case 54 -> 191;
            case 55 -> 55;
            case 56 -> 218;
            case 57 -> 153;
            case 58 -> 216;
            case 59 -> 139;
            case 60 -> 246;
            case 61 -> 98;
            case 62 -> 141;
            case 63 -> 136;
            case 64 -> 235;
            case 65 -> 111;
            case 66 -> 174;
            case 67 -> 83;
            case 68 -> 113;
            case 69 -> 37;
            case 70 -> 4;
            case 71 -> 31;
            case 72 -> 234;
            case 73 -> 131;
            case 74 -> 33;
            case 75 -> 85;
            case 76 -> 103;
            case 77 -> 70;
            case 78 -> 32;
            case 79 -> 61;
            case 80 -> 176;
            case 81 -> 170;
            case 82 -> 75;
            case 83 -> 7;
            case 84 -> 194;
            case 85 -> 224;
            case 86 -> 162;
            case 87 -> 79;
            case 88 -> 200;
            case 89 -> 71;
            case 90 -> 110;
            case 91 -> 133;
            case 92 -> 171;
            case 93 -> 161;
            case 94 -> 96;
            case 95 -> 129;
            case 96 -> 137;
            case 97 -> 50;
            case 98 -> 77;
            case 99 -> 89;
            case 100 -> 12;
            case 101 -> 232;
            case 102 -> 248;
            case 103 -> 210;
            case 104 -> 240;
            case 105 -> 26;
            case 106 -> 63;
            case 107 -> 51;
            case 108 -> 197;
            case 109 -> 146;
            case 110 -> 166;
            case 111 -> 94;
            case 112 -> 175;
            case 113 -> 255;
            case 114 -> 247;
            case 115 -> 186;
            case 116 -> 252;
            case 117 -> 30;
            case 118 -> 205;
            case 119 -> 1;
            case 120 -> 244;
            case 121 -> 21;
            case 122 -> 125;
            case 123 -> 221;
            case 124 -> 112;
            case 125 -> 201;
            case 126 -> 69;
            case 127 -> 78;
            case 128 -> 253;
            case 129 -> 203;
            case 130 -> 13;
            case 131 -> 119;
            case 132 -> 192;
            case 133 -> 49;
            case 134 -> 193;
            case 135 -> 14;
            case 136 -> 154;
            case 137 -> 190;
            case 138 -> 219;
            case 139 -> 118;
            case 140 -> 225;
            case 141 -> 165;
            case 142 -> 17;
            case 143 -> 6;
            case 144 -> 58;
            case 145 -> 245;
            case 146 -> 57;
            case 147 -> 145;
            case 148 -> 148;
            case 149 -> 43;
            case 150 -> 178;
            case 151 -> 127;
            case 152 -> 8;
            case 153 -> 108;
            case 154 -> 179;
            case 155 -> 241;
            case 156 -> 243;
            case 157 -> 229;
            case 158 -> 84;
            case 159 -> 41;
            case 160 -> 151;
            case 161 -> 52;
            case 162 -> 204;
            case 163 -> 126;
            case 164 -> 53;
            case 165 -> 230;
            case 166 -> 3;
            case 167 -> 91;
            case 168 -> 88;
            case 169 -> 155;
            case 170 -> 189;
            case 171 -> 2;
            case 172 -> 206;
            case 173 -> 251;
            case 174 -> 168;
            case 175 -> 47;
            case 176 -> 202;
            case 177 -> 142;
            case 178 -> 46;
            case 179 -> 5;
            case 180 -> 242;
            case 181 -> 36;
            case 182 -> 181;
            case 183 -> 116;
            case 184 -> 183;
            case 185 -> 184;
            case 186 -> 163;
            case 187 -> 95;
            case 188 -> 130;
            case 189 -> 209;
            case 190 -> 237;
            case 191 -> 140;
            case 192 -> 90;
            case 193 -> 250;
            case 194 -> 135;
            case 195 -> 196;
            case 196 -> 180;
            case 197 -> 122;
            case 198 -> 48;
            case 199 -> 134;
            case 200 -> 138;
            case 201 -> 72;
            case 202 -> 65;
            case 203 -> 226;
            case 204 -> 80;
            case 205 -> 121;
            case 206 -> 167;
            case 207 -> 185;
            case 208 -> 73;
            case 209 -> 169;
            case 210 -> 157;
            case 211 -> 233;
            case 212 -> 105;
            case 213 -> 120;
            case 214 -> 211;
            case 215 -> 76;
            case 216 -> 177;
            case 217 -> 117;
            case 218 -> 213;
            case 219 -> 158;
            case 220 -> 187;
            case 221 -> 228;
            case 222 -> 198;
            case 223 -> 147;
            case 224 -> 25;
            case 225 -> 107;
            case 226 -> 34;
            case 227 -> 215;
            case 228 -> 10;
            case 229 -> 199;
            case 230 -> 222;
            case 231 -> 42;
            case 232 -> 220;
            case 233 -> 144;
            case 234 -> 152;
            case 235 -> 254;
            case 236 -> 11;
            case 237 -> 212;
            case 238 -> 173;
            case 239 -> 214;
            case 240 -> 93;
            case 241 -> 40;
            case 242 -> 156;
            case 243 -> 60;
            case 244 -> 115;
            case 245 -> 68;
            case 246 -> 87;
            case 247 -> 24;
            case 248 -> 23;
            case 249 -> 19;
            case 250 -> 217;
            case 251 -> 81;
            case 252 -> 164;
            case 253 -> 20;
            case 254 -> 132;
            default -> 74;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30939;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   private static record Inner_h(class_339 j, float D, float K, boolean R) {
      public class_339 widget() {
         return this.j;
      }

      public float offset() {
         return this.D;
      }

      public float alpha() {
         return this.K;
      }

      public boolean pushed() {
         return this.R;
      }
   }

   private static record u(int z, int x, int G, int t) {
      public int x() {
         return this.z;
      }

      public int y() {
         return this.x;
      }

      public int w() {
         return this.G;
      }

      public int h() {
         return this.t;
      }
   }

   private static final class z {
      final dev.purxiy.core.asset.AssetHelper_O L = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O F = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O n = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      float r;
      float O;
      double T = -10.0;
      boolean Z;
   }
}
