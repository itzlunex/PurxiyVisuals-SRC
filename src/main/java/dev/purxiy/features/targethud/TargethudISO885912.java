package dev.purxiy.features.targethud;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_11719;
import net.minecraft.class_11767;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4588;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import net.minecraft.class_5481;
import net.minecraft.class_11719.class_11721;
import net.minecraft.class_11767.class_12238;
import net.minecraft.class_327.class_11464;
import net.minecraft.class_327.class_11465;
import org.joml.Matrix4f;
import javax.annotation.Nullable;

public final class TargethudISO885912 {
   private static final String l;
   private static final float q = 0.8F;
   private static class_2960 T;
   private static Matrix4f j;
   private static int I;
   public final float L;
   private final float O;
   private final List<TargethudISO885912.Inner_d> U;
   public final float u;
   public final boolean E;
   public static int h;
   private static final String[] a;
   private static final String[] b;
   private static long[] c;
   private static Integer[] d;

   private TargethudISO885912(float var1, float var2, List<TargethudISO885912.Inner_d> var3, float var4, boolean var5) {
      this.L = var1;
      this.O = var2;
      this.U = var3;
      this.u = var4;
      this.E = var5;
   }

   public static TargethudISO885912 of(class_2561 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      return of(var0.method_30937(), var1, var2, var3, var4, var5, var6);
   }

   public static TargethudISO885912 of(class_5481 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      long var7 = 9505166548255L;
      long var9 = var7 ^ 68107886744473L;
      TargethudISO885912.m var11 = new TargethudISO885912.m(var9);
      dev.purxiy.loader.fabric.bridge.MixinListener_F.sequence(var0).accept(var11);
      return new TargethudISO885912.Inner_c(var11, var1, var2, var3, var4, var5, var6).build();
   }

   public TargethudISO885912 truncated(float var1, FontResource var2) {
      if (this.u <= var1) {
         return this;
      } else {
         String var3 = "…";
         float var4 = Math.max(0.0F, var1 - var2.measure(var3, this.L, 0.0F));
         ArrayList var5 = new ArrayList();
         float var6 = 0.0F;
         int var7 = -1;

         for (TargethudISO885912.Inner_d var9 : this.U) {
            if (!(var9.F <= var4)) {
               if (var9.d != null) {
                  float var10 = this.L * var9.O;
                  int var11 = var9.H.length();

                  while (var11 > 0 && var9.K + var9.d.measure(var9.H.substring(0, var11), var10, 0.0F) > var4) {
                     var11 = var9.H.offsetByCodePoints(var11, -1);
                  }

                  String var12 = var9.H.substring(0, var11).stripTrailing();
                  if (!var12.isEmpty()) {
                     var6 = var9.K + var9.d.measure(var12, var10, 0.0F);
                     var5.add(TargethudISO885912.Inner_d.inter(var9.d, var12, var9.K, var6, var9.O, var9.U, var9.v, var9.M));
                  }

                  var7 = var9.U;
               } else if (var9.k != null) {
                  ArrayList var14 = new ArrayList();

                  for (TargethudISO885912.o var16 : var9.k) {
                     if (var16.a <= var4) {
                        var14.add(var16);
                        var6 = Math.max(var6, var16.a);
                     }
                  }

                  if (!var14.isEmpty()) {
                     var5.add(TargethudISO885912.Inner_d.glyphs(var14, var9.K, var6));
                  }
               }
               break;
            }

            var5.add(var9);
            var6 = var9.F;
            var7 = var9.U;
         }

         float var13 = var6 + var2.measure(var3, this.L, 0.0F);
         var5.add(TargethudISO885912.Inner_d.inter(var2, var3, var6, var13, 1.0F, var7, false, false));
         return new TargethudISO885912(this.L, this.O, var5, var13, this.E);
      }
   }

   private float J() {
      return this.L * this.O / 7.0F;
   }

   public boolean stale() {
      for (TargethudISO885912.Inner_d var2 : this.U) {
         if (var2.k != null) {
            for (TargethudISO885912.o var4 : var2.k) {
               if (var4.Q.isClosed()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void draw(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3) {
      long var4 = 81469090061553L;
      long var6 = var4 ^ 2458054761635L;
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.h(var1, var2, var6, var3);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void h(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5) {
      byte var17 = 0;
      float var7 = var5 + this.O * this.L * 0.5F;
      class_12137 var8 = null;
      Iterator var9 = this.U.iterator();
      byte var6 = 0;

      while (var9.hasNext()) {
         Inner_d var10000 = null;

         label101:
         while (true) {
            TargethudISO885912.Inner_d var10 = var10000;

            while (true) {
               label110: {
                  var10000 = var10;
                  if (var6 == 0) {
                     label111: {
                        var17 = (byte)(var10.V);
                        if (var3 > 0L) {
                           if (var10.V == 0) {
                              break label111;
                           }

                           TargethudISO885914.camera(var1, var2 + var10.K, var7, this.J(), var10.U);
                           var17 = var6;
                        }

                        if (var3 <= 0L) {
                           break;
                        }

                        if (var17 == 0) {
                           break label110;
                        }
                     }

                     var10000 = var10;
                  }

                  if (((TargethudISO885912.Inner_d)var10000).d != null) {
                     float var11 = this.L * var10.O;
                     var1.text(var10.d, var10.H, var2 + var10.K, var7, var11, var10.U, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BASELINE);
                     float var12 = var10.F - var10.K;
                     float var13 = Math.max(0.6F, this.L * 0.075F);
                     var10000 = var10;
                     if (var6 == 0) {
                        if (var10.v) {
                           var1.rect(var2 + var10.K, var7 + this.L * 0.13F, var12, var13, var10.U);
                        }

                        var10000 = var10;
                     }

                     var17 = ((var10000.M) ? (byte)1 : (byte)0);
                     if (var3 >= 1L) {
                        if (var10000.M) {
                           var1.rect(var2 + var10.K, var7 - this.O * this.L * 0.45F - var13 / 2.0F, var12, var13, var10.U);
                        }

                        var17 = var6;
                     }

                     if (var3 <= 0L) {
                        break;
                     }

                     if (var17 == 0) {
                        break label110;
                     }
                  }

                  label77: {
                     class_12137 var19 = var8;
                     if (var6 == 0) {
                        if (var8 != null) {
                           break label77;
                        }

                        var19 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                     }

                     var8 = var19;
                  }

                  Iterator var14 = var10.k.iterator();

                  while (var14.hasNext()) {
                     Object var15 = var14.next();
                     if (var6 != 0) {
                        continue label101;
                     }

                     var10000 = (TargethudISO885912.Inner_d)var15;
                     if (var3 < 0L) {
                        continue label101;
                     }

                     byte var20 = ((((TargethudISO885912.o)var15).Q.isClosed()) ? (byte)1 : (byte)0);
                     if (var3 >= 1L) {
                        if (var20 == 0) {
                           var1.image(
                              ((TargethudISO885912.o)var15).Q,
                              var8,
                              false,
                              var2 + ((TargethudISO885912.o)var15).F,
                              var7 + ((TargethudISO885912.o)var15).e,
                              ((TargethudISO885912.o)var15).a - ((TargethudISO885912.o)var15).F,
                              ((TargethudISO885912.o)var15).H - ((TargethudISO885912.o)var15).e,
                              ((TargethudISO885912.o)var15).n,
                              ((TargethudISO885912.o)var15).B,
                              ((TargethudISO885912.o)var15).j,
                              ((TargethudISO885912.o)var15).S,
                              0.0F,
                              ((TargethudISO885912.o)var15).I
                           );
                        }

                        var20 = var6;
                     }

                     if (var20 != 0) {
                        break;
                     }
                  }
               }

               if (var3 > 0L) {
                  var17 = var6;
                  break;
               }
            }

            if (var17 != 0) {
               return;
            }
            break;
         }
      }
   }

   public void drawShadow(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4) {
      long var5 = 65037726762100L;
      long var7 = var5 ^ 122554940777181L;
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.d(var7, var1, var2, var3, var4);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void d(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, float var6) {
      TargethudISO885912.Inner_d var10000 = null;
      boolean var18 = false;
      float var8 = var5 + this.O * this.L * 0.5F;
      short var10001 = 15089;
      long var10002 = 104880450767394586L ^ var1;
      int var9 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.75F * var6);
      boolean var7 = false;
      class_12137 var10 = null;

      for (Object _f_var10000 : this.U) {
         label79:
         while (true) {
            TargethudISO885912.Inner_d var12 = (TargethudISO885912.Inner_d)_f_var10000;

            while (true) {
               label88: {
                  _f_var10000 = var12;
                  if (!var7) {
                     if (var12.V != 0) {
                        float var13 = this.L * 0.08F;
                        var18 = var7;
                        if (var1 < 1L) {
                           break;
                        }

                        float var21 = var4 + var12.K + var13;
                        float var10003 = var8 + var13;
                        float var10004 = this.J();
                        short var10005 = 29744;
                        long var10006 = 18850723290077656L ^ var1;
                        TargethudISO885914.cameraShadow(var3, var21, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.6F * var6));
                        if (!var7) {
                           break label88;
                        }
                     }

                     _f_var10000 = var12;
                  }

                  if (((TargethudISO885912.Inner_d)_f_var10000).d != null) {
                     var3.textGlow(
                        var12.d, var12.H, var4 + var12.K, var8 + this.L * 0.07F, this.L * var12.O, var9, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BASELINE, 0.0F, 0.6F, 1.6F
                     );
                     var18 = var7;
                     if (var1 <= 1L) {
                        break;
                     }

                     if (!var7) {
                        break label88;
                     }
                  }

                  label61: {
                     _f_var10000 = var10;
                     if (!var7) {
                        if (var10 != null) {
                           break label61;
                        }

                        _f_var10000 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                     }

                     var10 = (class_12137)_f_var10000;
                  }

                  float var16 = this.L * 0.08F;

                  for (TargethudISO885912.o var15 : var12.k) {
                     _f_var10000 = var15;
                     if (var7) {
                        continue label79;
                     }

                     _f_var10000 = var15.Q;
                     if (var1 < 1L) {
                        continue label79;
                     }

                     boolean var20 = var15.Q.isClosed();
                     if (var1 > 0L) {
                        if (!var20) {
                           float var22 = var4 + var15.F + var16;
                           float var23 = var8 + var15.e + var16;
                           float var24 = var15.a - var15.F;
                           float var10007 = var15.H - var15.e;
                           short var10013 = 29744;
                           long var10014 = 18850723290077656L ^ var1;
                           var3.image(
                              var15.Q,
                              var10,
                              false,
                              var22,
                              var23,
                              var24,
                              var10007,
                              var15.n,
                              var15.B,
                              var15.j,
                              var15.S,
                              0.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.6F * var6 * (float)dev.purxiy.gfx.GfxHelper_L.alpha(var15.I) / 255.0F)
                           );
                        }

                        var20 = var7;
                     }

                     if (var20) {
                        break;
                     }
                  }
               }

               if (var1 >= 0L) {
                  var18 = var7;
                  break;
               }
            }

            if (var18) {
               return;
            }
            break;
         }
      }
   }

   private static boolean i(class_11719 var0, long var1) {
      boolean var3 = false;
      if (var0.equals(class_11719.field_61972)) {
         return true;
      } else {
         if (var0 instanceof class_11721 var4 && var4.comp_4590().equals(T)) {
            return true;
         }

         return false;
      }
   }

   private static boolean D(int var0, long var1) {
      boolean var3 = false;
      int var10000 = var0;
      int var10001 = 0;
      if (var1 >= 0L) {
         if (true) {
            var10001 = 1336;
            long var10002 = 2043911854645299476L;
            if (var1 >= 1L) {
               if (var0 < a(1336, 2043911854645299476L ^ var1)) {
                  return false;
               }

               var10000 = 2135916720 - 27138;
               var10001 = 2135916720 - 6855;
               var10002 = var1;
            }

            var10000 = a(var10000, var10001, (int)var10002).indexOf(var0);
         }

         var10001 = 0;
      }

      if ((var10001) != 0) {
         return var10000 != 0;
      } else {
         return (var10000 >= 0 );
      }
   }

   private static boolean N(long var0, class_2583 var2, class_2583 var3) {
      boolean var4 = false;
      boolean var10000 = var2.method_10984();
      boolean var10001 = false;
      if (var0 > 0L) {
         if (false) {
            return var10000 == var3.method_10965() && var2.method_10986() == var3.method_10986() && Objects.equals(var2.method_10973(), var3.method_10973());
         }

         var10001 = var3.method_10984();
      }

      return var10000 != var10001
         ? false
         : var2.method_10965() == var3.method_10965() && var2.method_10986() == var3.method_10986() && Objects.equals(var2.method_10973(), var3.method_10973());
   }
   static {
      _vf_static: {
      long var13 = 49982750717989L;
      String[] var11 = new String[3];
      int var9 = 0;
      String var8 = "ᴥʧᶭᶘᵰꞋ˂ȸˀᴏ᷷ɳᶔȿ᷒ᷙŒɣꞫᷪᴷᷦᶄ\u008d˙ᶢ\u001a᷀ȍᴑᷧ᷍꜡ȰɭʞᶥᴼȦᷭʕ᷽ᶌƷˉꜗᶿᶠᵌᵶØʇᴈ\u0007/\u009cZ\u0095&gb";
      int var10 = "ᴥʧᶭᶘᵰꞋ˂ȸˀᴏ᷷ɳᶔȿ᷒ᷙŒɣꞫᷪᴷᷦᶄ\u008d˙ᶢ\u001a᷀ȍᴑᷧ᷍꜡ȰɭʞᶥᴼȦᷭʕ᷽ᶌƷˉꜗᶿᶠᵌᵶØʇᴈ\u0007/\u009cZ\u0095&gb".length();
      char var7 = 26;
      int var6 = -1;

      while (true) {
         char[] var34;
         label56: {
            char[] var10001 = var8.substring(++var6, var6 + var7).toCharArray();
            int var10003 = var10001.length;
            int var12 = 0;
            var34 = var10001;
            int var22 = var10003;
            char[] var45;
            int var10004;
            if (var10003 <= 1) {
               var45 = var10001;
               var10004 = var12;
            } else {
               var34 = var10001;
               var22 = var10003;
               if (var10003 <= var12) {
                  break label56;
               }

               var45 = var10001;
               var10004 = var12;
            }

            while (true) {
               var45[var10004] = (char)(var45[var10004] ^ switch (var12 % 7) {
                  case 0 -> 99;
                  case 1 -> 92;
                  case 2 -> 97;
                  case 3 -> 72;
                  case 4 -> 106;
                  case 5 -> 4;
                  default -> 4;
               });
               var12++;
               if (var22 == 0) {
                  var10004 = var22;
                  var45 = var34;
               } else {
                  if (var22 <= var12) {
                     break;
                  }

                  var45 = var34;
                  var10004 = var12;
               }
            }
         }

         String var52 = new String(var34).intern();
         int var26 = -1;
         var11[var9++] = var52;
         if ((var6 += var7) >= var10) {
            a = var11;
            b = new String[3];
            var26 = 2078695076;
            int var39 = (int)var13;
            l = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
            long[] var4 = new long[4];
            int var1 = 0;
            String var2 = "|¯Ûûè\u008f\fÁ\u009bÝ)Ë?C\u0007T";
            int var3 = "|¯Ûûè\u008f\fÁ\u009bÝ)Ë?C\u0007T".length();
            int var0 = 0;

            label40:
            while (true) {
               int var28 = var0;
               var0 += 8;
               byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var17 = var4;
               var28 = var1++;
               long var40 = ((long)var5[0] & 255L) << 56
                  | ((long)var5[1] & 255L) << 48
                  | ((long)var5[2] & 255L) << 40
                  | ((long)var5[3] & 255L) << 32
                  | ((long)var5[4] & 255L) << 24
                  | ((long)var5[5] & 255L) << 16
                  | ((long)var5[6] & 255L) << 8
                  | (long)var5[7] & 255L;
               byte var53 = -1;

               while (true) {
                  long var56 = var40 ^ var13;
                  switch (var53) {
                     case 0:
                        var17[var28] = var56;
                        if (var0 >= var3) {
                           c = var4;
                           d = new Integer[4];
                           int var18 = 32596;
                           I = 15728880;
                           var18 = 2078639130 + (char)-23092;
                           var28 = 2078639130 + (char)-28349;
                           int var42 = (int)var13;
                           T = class_2960.method_60656("uniform");
                           j = new Matrix4f();
                           break _vf_static;
                        }
                        break;
                     default:
                        var17[var28] = var56;
                        if (var0 < var3) {
                           continue label40;
                        }

                        var2 = "&(q¿íêI\u0096õvÌ×´þöÞ";
                        var3 = "&(q¿íêI\u0096õvÌ×´þöÞ".length();
                        var0 = 0;
                  }

                  int var30 = var0;
                  var0 += 8;
                  var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var17 = var4;
                  var28 = var1++;
                  var40 = ((long)var5[0] & 255L) << 56
                     | ((long)var5[1] & 255L) << 48
                     | ((long)var5[2] & 255L) << 40
                     | ((long)var5[3] & 255L) << 32
                     | ((long)var5[4] & 255L) << 24
                     | ((long)var5[5] & 255L) << 16
                     | ((long)var5[6] & 255L) << 8
                     | (long)var5[7] & 255L;
                  var53 = 0;
               }
            }
         }

         var7 = var8.charAt(var6);
      }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -11839) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 151;
            case 1 -> 70;
            case 2 -> 72;
            case 3 -> 230;
            case 4 -> 77;
            case 5 -> 195;
            case 6 -> 9;
            case 7 -> 203;
            case 8 -> 113;
            case 9 -> 249;
            case 10 -> 94;
            case 11 -> 156;
            case 12 -> 182;
            case 13 -> 74;
            case 14 -> 128;
            case 15 -> 117;
            case 16 -> 159;
            case 17 -> 3;
            case 18 -> 192;
            case 19 -> 86;
            case 20 -> 234;
            case 21 -> 35;
            case 22 -> 194;
            case 23 -> 133;
            case 24 -> 189;
            case 25 -> 180;
            case 26 -> 191;
            case 27 -> 152;
            case 28 -> 75;
            case 29 -> 214;
            case 30 -> 71;
            case 31 -> 44;
            case 32 -> 96;
            case 33 -> 52;
            case 34 -> 99;
            case 35 -> 145;
            case 36 -> 172;
            case 37 -> 190;
            case 38 -> 114;
            case 39 -> 23;
            case 40 -> 62;
            case 41 -> 55;
            case 42 -> 197;
            case 43 -> 198;
            case 44 -> 93;
            case 45 -> 235;
            case 46 -> 218;
            case 47 -> 6;
            case 48 -> 142;
            case 49 -> 124;
            case 50 -> 178;
            case 51 -> 211;
            case 52 -> 89;
            case 53 -> 1;
            case 54 -> 183;
            case 55 -> 144;
            case 56 -> 54;
            case 57 -> 231;
            case 58 -> 24;
            case 59 -> 154;
            case 60 -> 143;
            case 61 -> 92;
            case 62 -> 115;
            case 63 -> 175;
            case 64 -> 217;
            case 65 -> 246;
            case 66 -> 134;
            case 67 -> 227;
            case 68 -> 47;
            case 69 -> 105;
            case 70 -> 64;
            case 71 -> 125;
            case 72 -> 42;
            case 73 -> 50;
            case 74 -> 205;
            case 75 -> 16;
            case 76 -> 63;
            case 77 -> 206;
            case 78 -> 21;
            case 79 -> 141;
            case 80 -> 100;
            case 81 -> 43;
            case 82 -> 68;
            case 83 -> 65;
            case 84 -> 201;
            case 85 -> 245;
            case 86 -> 244;
            case 87 -> 200;
            case 88 -> 155;
            case 89 -> 8;
            case 90 -> 221;
            case 91 -> 31;
            case 92 -> 4;
            case 93 -> 48;
            case 94 -> 147;
            case 95 -> 116;
            case 96 -> 97;
            case 97 -> 149;
            case 98 -> 34;
            case 99 -> 78;
            case 100 -> 247;
            case 101 -> 248;
            case 102 -> 153;
            case 103 -> 104;
            case 104 -> 250;
            case 105 -> 236;
            case 106 -> 132;
            case 107 -> 232;
            case 108 -> 95;
            case 109 -> 161;
            case 110 -> 242;
            case 111 -> 90;
            case 112 -> 85;
            case 113 -> 137;
            case 114 -> 253;
            case 115 -> 66;
            case 116 -> 225;
            case 117 -> 129;
            case 118 -> 17;
            case 119 -> 126;
            case 120 -> 111;
            case 121 -> 39;
            case 122 -> 228;
            case 123 -> 207;
            case 124 -> 56;
            case 125 -> 184;
            case 126 -> 255;
            case 127 -> 120;
            case 128 -> 130;
            case 129 -> 187;
            case 130 -> 28;
            case 131 -> 106;
            case 132 -> 157;
            case 133 -> 215;
            case 134 -> 138;
            case 135 -> 109;
            case 136 -> 12;
            case 137 -> 219;
            case 138 -> 185;
            case 139 -> 241;
            case 140 -> 103;
            case 141 -> 13;
            case 142 -> 123;
            case 143 -> 165;
            case 144 -> 26;
            case 145 -> 163;
            case 146 -> 82;
            case 147 -> 188;
            case 148 -> 148;
            case 149 -> 170;
            case 150 -> 208;
            case 151 -> 233;
            case 152 -> 67;
            case 153 -> 102;
            case 154 -> 252;
            case 155 -> 136;
            case 156 -> 49;
            case 157 -> 38;
            case 158 -> 220;
            case 159 -> 79;
            case 160 -> 30;
            case 161 -> 107;
            case 162 -> 226;
            case 163 -> 222;
            case 164 -> 10;
            case 165 -> 237;
            case 166 -> 158;
            case 167 -> 140;
            case 168 -> 76;
            case 169 -> 11;
            case 170 -> 229;
            case 171 -> 0;
            case 172 -> 32;
            case 173 -> 176;
            case 174 -> 224;
            case 175 -> 127;
            case 176 -> 110;
            case 177 -> 212;
            case 178 -> 160;
            case 179 -> 36;
            case 180 -> 40;
            case 181 -> 25;
            case 182 -> 239;
            case 183 -> 45;
            case 184 -> 243;
            case 185 -> 51;
            case 186 -> 41;
            case 187 -> 179;
            case 188 -> 121;
            case 189 -> 118;
            case 190 -> 112;
            case 191 -> 22;
            case 192 -> 202;
            case 193 -> 81;
            case 194 -> 87;
            case 195 -> 223;
            case 196 -> 57;
            case 197 -> 167;
            case 198 -> 166;
            case 199 -> 240;
            case 200 -> 122;
            case 201 -> 37;
            case 202 -> 101;
            case 203 -> 29;
            case 204 -> 88;
            case 205 -> 150;
            case 206 -> 169;
            case 207 -> 196;
            case 208 -> 168;
            case 209 -> 199;
            case 210 -> 60;
            case 211 -> 5;
            case 212 -> 20;
            case 213 -> 108;
            case 214 -> 131;
            case 215 -> 15;
            case 216 -> 204;
            case 217 -> 164;
            case 218 -> 174;
            case 219 -> 177;
            case 220 -> 27;
            case 221 -> 58;
            case 222 -> 186;
            case 223 -> 146;
            case 224 -> 2;
            case 225 -> 91;
            case 226 -> 59;
            case 227 -> 53;
            case 228 -> 84;
            case 229 -> 213;
            case 230 -> 33;
            case 231 -> 171;
            case 232 -> 251;
            case 233 -> 238;
            case 234 -> 139;
            case 235 -> 119;
            case 236 -> 173;
            case 237 -> 7;
            case 238 -> 69;
            case 239 -> 14;
            case 240 -> 98;
            case 241 -> 181;
            case 242 -> 73;
            case 243 -> 210;
            case 244 -> 162;
            case 245 -> 80;
            case 246 -> 83;
            case 247 -> 135;
            case 248 -> 61;
            case 249 -> 216;
            case 250 -> 19;
            case 251 -> 254;
            case 252 -> 18;
            case 253 -> 46;
            case 254 -> 193;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2880;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static final class Inner_c {
      private final TargethudISO885912.m c;
      private final float G;
      private final FontResource y;
      private final FontResource D;
      private final int Q;
      private final boolean I;
      private final boolean p;
      private final float J;
      private final List<TargethudISO885912.Inner_d> o = new ArrayList<>();
      private boolean g;
      private static final String a;
      private static final long b;

      Inner_c(TargethudISO885912.m var1, float var2, FontResource var3, FontResource var4, int var5, boolean var6, boolean var7) {
         this.c = var1;
         this.G = var2;
         this.y = var3;
         this.D = var4;
         this.Q = var5;
         this.I = var6;
         this.p = var7;
         this.J = var2 * var3.capHeight / 7.0F;
      }

      TargethudISO885912 build() {
         long var1 = 100303130992397L;
         long var3 = var1 ^ 68650625051003L;
         long var10001 = var1 ^ 88776872393384L;
         int var5 = (int)((var1 ^ 88776872393384L) >>> 32);
         int var6 = (int)((var1 ^ 88776872393384L) << 32 >>> 48);
         int var7 = (int)(var10001 << 48 >>> 48);
         long var8 = var1 ^ 76184058895069L;
         long var10 = var1 ^ 80325095905378L;
         long var12 = var1 ^ 21267741388732L;
         long var14 = var1 ^ 131437773060411L;
         TargethudISO885912.m var16 = this.c;
         float var17 = 0.0F;
         int var18 = 0;

         while (var18 < var16.j) {
            if (this.s(var18, var8)) {
               float var29 = 8.0F * this.J;
               this.o.add(TargethudISO885912.Inner_d.symbol(var16.Z[var18], var17, var17 + var29, this.c(var5, var6, var7, var16.J[var18])));
               var17 += var29;
               var18++;
            } else if (this.K(var12, var18)) {
               int var28 = var18 + 1;

               while (var28 < var16.j && this.K(var12, var28) && !this.s(var28, var8)) {
                  var28++;
               }

               var17 = this.H(var14, var18, var28, var17);
               var18 = var28;
            } else {
               class_2583 var19 = var16.J[var18];
               boolean var20 = TargethudISO885912.D(var16.Z[var18], var10);
               FontResource var21 = var19.method_10984() ? this.D : this.y;
               int var22 = this.c(var5, var6, var7, var19);
               StringBuilder var23 = new StringBuilder();

               int var24;
               for (var24 = var18; var24 < var16.j && !this.K(var12, var24) && TargethudISO885912.D(var16.Z[var24], var10) == var20 && TargethudISO885912.N(var3, var19, var16.J[var24]); var24++) {
                  int var25 = var16.Z[var24];
                  var23.appendCodePoint(var20 ? 65 + a.indexOf(var25) : var25);
               }

               float var30 = var20 ? 0.8F : 1.0F;
               String var26 = var23.toString();
               float var27 = var21.measure(var26, this.G * var30, 0.0F);
               this.o.add(TargethudISO885912.Inner_d.inter(var21, var26, var17, var17 + var27, var30, var22, var19.method_10965(), var19.method_10986()));
               var17 += var27;
               var18 = var24;
            }
         }

         return new TargethudISO885912(this.G, this.y.capHeight, this.o, var17, this.g);
      }

      private boolean s(int var1, long var2) {
         boolean var4 = false;
         return !this.p && TargethudISO885914.drawn(this.c.J[var1], this.c.Z[var1]);
      }

      private boolean K(long var1, int var3) {
         long var4 = var1 ^ 95200033304510L;
         long var6 = var1 ^ 99342273050590L;
         class_2583 var9 = this.c.J[var3];
         boolean var8 = false;
         int var10 = this.c.Z[var3];
         int var10000 = ((this.p) ? 1 : 0);
         if (!var8) {
            if (!this.p) {
               var10000 = ((var9.method_10987()) ? 1 : 0);
               if (var8) {
                  return ((var10000) != 0);
               }

               label42:
               if ((var10000 == 0)) {
                  var10000 = ((TargethudISO885912.i(var9.method_27708(), var4)) ? 1 : 0);
                  if (!var8) {
                     if ((var10000 == 0)) {
                        break label42;
                     }

                     if (var8) {
                        return var10 != 0;
                     }

                     var10000 = ((Character.isWhitespace(var10)) ? 1 : 0);
                  }

                  if ((var10000 == 0)) {
                     label76: {
                        var10000 = var10;
                        if (var1 >= 0L) {
                           if (var8) {
                              break label76;
                           }

                           var10000 = ((TargethudISO885912.D(var10, var6)) ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           return false;
                        }

                        var10000 = ((var9.method_10984()) ? 1 : 0);
                     }

                     FontResource var11 = var10000 != 0 ? this.D : this.y;
                     boolean var15 = var11.hasGlyph(var10);
                     if (!var8) {
                        var15 = !var15;
                     }

                     return var15;
                  }

                  return false;
               }
            }

            var10000 = 1;
         }

         return var10000 != 0;
      }

      private int c(int var1, int var2, int var3, class_2583 var4) {
         long var5 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
         class_5251 var8 = var4.method_10973();
         boolean var7 = false;
         TargethudISO885912.Inner_c var10000 = this;
         if (!var7) {
            if (this.I && var8 != null) {
               return dev.purxiy.features.targethud.TargethudHelper_Q.readable((int)b | var8.method_27716(), this.Q);
            }

            var10000 = this;
         }

         return var10000.Q;
      }

      private float H(long var1, int var3, int var4, float var5) {
         boolean var9;
         final TargethudISO885912.y var14;
         float var15;
         label36: {
            List var18;
            label42: {
               long var10001 = var1 ^ 49877046464383L;
               int var6 = (int)((var1 ^ 49877046464383L) >>> 32);
               int var7 = (int)((var1 ^ 49877046464383L) << 32 >>> 48);
               int var8 = (int)(var10001 << 48 >>> 48);
               TargethudISO885912.m var10 = this.c;
               this.g = this.g | c(var10, var6, (short)var7, var3, var4, (char)var8);
               TargethudISO885912.w var11 = new TargethudISO885912.w(var10, var3, var4);
               class_327 var12 = class_310.method_1551().field_1772;
               class_11465 var13 = var12.method_71795(var11, 0.0F, 0.0F, -1, false, false, 0);
               var9 = false;
               var14 = new TargethudISO885912.y(this.J, this.I ? -1 : this.Q);
               boolean var10000 = var9;
               var13.method_71801(new class_11464() {
                  public void method_71797(class_12238 var1) {
                     var14.take(var1);
                  }

                  public void method_71798(class_11767 var1) {
                     var14.take(var1);
                  }
               });
               var15 = var12.method_27527().method_30875(var11) * this.J;
               if (var1 >= 1L) {
                  if (var9) {
                     break label36;
                  }

                  var18 = var14.R;
                  if (var1 <= 0L) {
                     break label42;
                  }

                  var10000 = var14.R.isEmpty();
               }

               if (var10000) {
                  return var5 + var15;
               }

               var18 = this.o;
            }

            var18.add(TargethudISO885912.Inner_d.glyphs(var14.R, var5, var5 + var15));
         }

         for (TargethudISO885912.o var17 : var14.R) {
            var17.F += var5;
            var17.a += var5;
            if (var9) {
               break;
            }
         }

         return var5 + var15;
      }
      private static boolean c(TargethudISO885912.m var0, int var1, short var2, int var3, int var4, char var5) {
         long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
         int var9 = var3;
         boolean var8 = false;

         boolean var10000;
         label38:
         while (true) {
            if (var9 < var4) {
               var10000 = var0.J[var9].method_10987();
               boolean var10001 = var8;
               if (var2 <= 0) {
                  if (var8) {
                     break;
                  }

                  var10001 = var8;
               }

               if (var10001) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               var9++;
               if (!var8) {
                  continue;
               }
            }

            while (var2 >= 0) {
               if (!var8) {
                  continue label38;
               }
            }

            var10000 = false;
            break;
         }

         return var10000;
      }
      static {
         _vf_static: {
         char[] var10001 = "ᴧ˽ᵐᴙᵀꜨȳʻȎᵞᴗ˘ᴕȥᴨᵼƿʜꝶᴃᵍᴇᵅ,ʓᵥ".toCharArray();
         int var10003 = var10001.length;
         int var2 = 0;
         char[] var15 = var10001;
         int var6 = var10003;
         char[] var23;
         int var10004;
         char var10005;
         byte var10006;
         if (var10003 <= 1) {
            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 39;
                  break;
               case 1:
                  var10006 = 100;
                  break;
               case 2:
                  var10006 = 84;
                  break;
               case 3:
                  var10006 = 28;
                  break;
               case 4:
                  var10006 = 71;
                  break;
               case 5:
                  var10006 = 24;
                  break;
               default:
                  var10006 = 81;
            }
         } else {
            var15 = var10001;
            var6 = var10003;
            if (var10003 <= var2) {
               String var31 = new String(var10001).intern();
               byte var12 = -1;
               a = var31;
               long var3 = 43417647943537L;
               long var20 = -2590324952481951887L ^ var3;
               byte var13 = -1;
               b = var20;
               break _vf_static;
            }

            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 39;
                  break;
               case 1:
                  var10006 = 100;
                  break;
               case 2:
                  var10006 = 84;
                  break;
               case 3:
                  var10006 = 28;
                  break;
               case 4:
                  var10006 = 71;
                  break;
               case 5:
                  var10006 = 24;
                  break;
               default:
                  var10006 = 81;
            }
         }

         while (true) {
            var23[var10004] = (char)(var10005 ^ var10006);
            var2++;
            if (var6 == 0) {
               var10004 = var6;
               var23 = var15;
               var10005 = var15[var6];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 39;
                     break;
                  case 1:
                     var10006 = 100;
                     break;
                  case 2:
                     var10006 = 84;
                     break;
                  case 3:
                     var10006 = 28;
                     break;
                  case 4:
                     var10006 = 71;
                     break;
                  case 5:
                     var10006 = 24;
                     break;
                  default:
                     var10006 = 81;
               }
            } else {
               if (var6 <= var2) {
                  String var30 = new String(var15).intern();
                  byte var10 = -1;
                  a = var30;
                  long var0 = 43417647943537L;
                  long var19 = -2590324952481951887L ^ var0;
                  byte var11 = -1;
                  b = var19;
                  break _vf_static;
               }

               var23 = var15;
               var10004 = var2;
               var10005 = var15[var2];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 39;
                     break;
                  case 1:
                     var10006 = 100;
                     break;
                  case 2:
                     var10006 = 84;
                     break;
                  case 3:
                     var10006 = 28;
                     break;
                  case 4:
                     var10006 = 71;
                     break;
                  case 5:
                     var10006 = 24;
                     break;
                  default:
                     var10006 = 81;
               }
            }
         }
      
         }
      }
   }

   private static final class Inner_d {
      @Nullable
      final FontResource d;
      final String H;
      final float K;
      final float O;
      final int U;
      final boolean v;
      final boolean M;
      @Nullable
      final List<TargethudISO885912.o> k;
      final int V;
      final float F;

      private Inner_d(@Nullable FontResource var1, String var2, float var3, float var4, float var5, int var6, boolean var7, boolean var8, @Nullable List<TargethudISO885912.o> var9, int var10) {
         this.d = var1;
         this.H = var2;
         this.K = var3;
         this.F = var4;
         this.O = var5;
         this.U = var6;
         this.v = var7;
         this.M = var8;
         this.k = var9;
         this.V = var10;
      }

      static TargethudISO885912.Inner_d inter(FontResource var0, String var1, float var2, float var3, float var4, int var5, boolean var6, boolean var7) {
         return new TargethudISO885912.Inner_d(var0, var1, var2, var3, var4, var5, var6, var7, null, 0);
      }

      static TargethudISO885912.Inner_d glyphs(List<TargethudISO885912.o> var0, float var1, float var2) {
         return new TargethudISO885912.Inner_d(null, "", var1, var2, 1.0F, var0.isEmpty() ? -1 : ((TargethudISO885912.o)var0.getFirst()).I, false, false, var0, 0);
      }

      static TargethudISO885912.Inner_d symbol(int var0, float var1, float var2, int var3) {
         return new TargethudISO885912.Inner_d(null, "", var1, var2, 1.0F, var3, false, false, null, var0);
      }
   }

   private static final class m implements class_5224 {
      int[] Z;
      class_2583[] J;
      int j;
      private static final long[] a;
      private static final Integer[] b;

      private m(long var1) {
         this.Z = new int[a(26537, 7609250738848053972L ^ var1)];
         this.J = new class_2583[a(17309, 5156858567564599009L ^ var1)];
      }

      public boolean accept(int var1, class_2583 var2, int var3) {
         if (!Character.isISOControl(var3) && Character.getType(var3) != 16) {
            if (this.j == this.Z.length) {
               this.Z = Arrays.copyOf(this.Z, this.j * 2);
               this.J = Arrays.copyOf(this.J, this.j * 2);
            }

            this.Z[this.j] = var3;
            this.J[this.j++] = var2;
            return true;
         } else {
            return true;
         }
      }

      static {
         long var0 = 64697852516238L;
         long[] var6 = new long[2];
         int var3 = 0;
         String var4 = "O\u007fÆ\u0087\u0019\u0018ãüþó\f\u0014¢lGÉ";
         int var5 = "O\u007fÆ\u0087\u0019\u0018ãüþó\f\u0014¢lGÉ".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
            long var10004 = (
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
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         b = new Integer[2];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 21499;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }

   private static final class o {
      final GpuTextureView Q;
      float F;
      final float e;
      float a;
      final float H;
      final float n;
      final float B;
      final float j;
      final float S;
      final int I;

      o(GpuTextureView var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
         this.Q = var1;
         this.F = var2;
         this.e = var3;
         this.a = var4;
         this.H = var5;
         this.n = var6;
         this.B = var7;
         this.j = var8;
         this.S = var9;
         this.I = var10;
      }
   }

   private static record w(TargethudISO885912.m N, int t, int p) implements class_5481, dev.purxiy.loader.fabric.bridge.MixinListener_F.u {
      public boolean accept(class_5224 var1) {
         for (int var2 = this.t; var2 < this.p; var2++) {
            if (!var1.accept(var2 - this.t, this.N.J[var2], this.N.Z[var2])) {
               return false;
            }
         }

         return true;
      }

      public TargethudISO885912.m letters() {
         return this.N;
      }

      public int from() {
         return this.t;
      }

      public int to() {
         return this.p;
      }
   }

   private static final class y implements class_4588 {
      final List<TargethudISO885912.o> R = new ArrayList<>();
      private final float b;
      private final int s;
      private final float[] z = new float[4];
      private final float[] o = new float[4];
      private final float[] H = new float[4];
      private final float[] m = new float[4];
      private final int[] u = new int[4];
      private int L;
      @Nullable
      private GpuTextureView S;

      y(float var1, int var2) {
         this.b = var1;
         this.s = var2;
      }

      void take(class_11767 var1) {
         long var2 = 51346146512649L;
         long var4 = var2 ^ 82007682295257L;
         this.S = var1.comp_4629();
         this.L = 0;
         var1.method_73403(TargethudISO885912.j, this, 15728880, false);
         this.O(var4);
         this.S = null;
      }

      private void O(long var1) {
         int var17 = 0;
         TargethudISO885912.y var10000;
         int var10001;
         label84: {
            label83: {
               boolean var3 = false;
               if (this.L == 4) {
                  var10000 = this;
                  var10001 = 0;
                  if (var1 <= 0L) {
                     break label84;
                  }

                  if (false) {
                     break label83;
                  }

                  if (this.S != null) {
                     float var14 = 0.0F;
                     int var18 = 0;
                     float var12 = 0.0F;
                     int var4 = 0;
                     int var5 = 0;
                     int var6 = 1;

                     while (true) {
                        float var16;
                        float[] var20;
                        if (var6 >= 4) {
                           var16 = this.z[0];
                           var20 = this.z;
                           if (var1 >= 0L) {
                              var14 = Math.min(Math.min(var16, this.z[1]), Math.min(this.z[2], this.z[3]));
                              break;
                           }
                        } else {
                           float[] var13 = this.z;
                           var10001 = 0;
                           if (var1 >= 0L) {
                              if (true) {
                                 var14 = this.z[var6];
                                 if (var1 < 1L) {
                                    break;
                                 }

                                 label69: {
                                    float var23;
                                    int var15 = (var23 = var14 + this.o[var6] - (this.z[var4] + this.o[var4])) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                                    if (var1 >= 0L) {
                                       if (var15 >= 0) {
                                          break label69;
                                       }

                                       var15 = var6;
                                    }

                                    var4 = var15;
                                 }

                                 var13 = this.z;
                              }

                              var10001 = var6;
                           }

                           var16 = var13[var10001] + this.o[var6];
                           var20 = this.z;
                        }

                        if (var16 > var20[var5] + this.o[var5]) {
                           var5 = var6;
                        }

                        var6++;
                     }

                     float var7;
                     float var8;
                     float var9;
                     label55: {
                        label54: {
                           var12 = var14;
                           var7 = Math.max(Math.max(this.z[0], this.z[1]), Math.max(this.z[2], this.z[3]));
                           var8 = Math.min(Math.min(this.o[0], this.o[1]), Math.min(this.o[2], this.o[3]));
                           var9 = Math.max(Math.max(this.o[0], this.o[1]), Math.max(this.o[2], this.o[3]));
                           int var10 = this.u[var4];
                           var17 = this.s;
                           var10001 = 0;
                           if (var1 > 1L) {
                              if (true) {
                                 var10001 = -1;
                                 if (var1 < 0L) {
                                    break label54;
                                 }

                                 if (this.s == -1) {
                                    var17 = var10;
                                    var10001 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                                    break label54;
                                 }

                                 var17 = this.s;
                              }

                              var10001 = dev.purxiy.gfx.GfxHelper_L.alpha(var10);
                           }

                           var18 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var17, (float)var10001 / 255.0F);
                           break label55;
                        }

                        var18 = dev.purxiy.features.targethud.TargethudHelper_Q.readable(var17, var10001);
                     }

                     int var11 = var18;
                     this.R
                        .add(
                           new TargethudISO885912.o(
                              this.S,
                              var12 * this.b,
                              (var8 - 7.0F) * this.b,
                              var7 * this.b,
                              (var9 - 7.0F) * this.b,
                              this.H[var4],
                              this.m[var4],
                              this.H[var5],
                              this.m[var5],
                              var11
                           )
                        );
                  }
               }

               var10000 = this;
            }

            var10001 = 0;
         }

         var10000.L = var10001;
      }

      public class_4588 method_22912(float var1, float var2, float var3) {
         long var4 = 115391713313799L;
         long var6 = var4 ^ 14111786299095L;
         if (this.L == 4) {
            this.O(var6);
         }

         this.z[this.L] = var1;
         this.o[this.L] = var2;
         this.u[this.L] = -1;
         this.L++;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this.method_39415(dev.purxiy.gfx.GfxHelper_L.argb(var4, var1, var2, var3));
      }

      public class_4588 method_39415(int var1) {
         if (this.L > 0) {
            this.u[this.L - 1] = var1;
         }

         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         if (this.L > 0) {
            this.H[this.L - 1] = var1;
            this.m[this.L - 1] = var2;
         }

         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }
   }
}
