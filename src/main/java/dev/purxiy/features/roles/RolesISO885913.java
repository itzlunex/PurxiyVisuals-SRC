package dev.purxiy.features.roles;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.font.FontResource;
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

public final class RolesISO885913 {
   private static final String J;
   private static final float o = 0.8F;
   private static class_2960 m;
   private static Matrix4f r;
   private static int Y;
   public final float S;
   private final float g;
   private final List<RolesISO885913.Inner_c> a;
   public final float U;
   public final boolean Q;
   public static boolean y;
   private static final String[] b;
   private static final String[] c;
   private static long[] d;
   private static Integer[] e;

   private RolesISO885913(float var1, float var2, List<RolesISO885913.Inner_c> var3, float var4, boolean var5) {
      this.S = var1;
      this.g = var2;
      this.a = var3;
      this.U = var4;
      this.Q = var5;
   }

   public static RolesISO885913 of(class_2561 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      return of(var0.method_30937(), var1, var2, var3, var4, var5, var6);
   }

   public static RolesISO885913 of(class_5481 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      long var7 = 136512678907795L;
      long var9 = var7 ^ 64188016899180L;
      RolesISO885913.Inner_y var11 = new RolesISO885913.Inner_y(var9);
      dev.purxiy.loader.fabric.bridge.MixinListener_F.sequence(var0).accept(var11);
      return new RolesISO885913.n(var11, var1, var2, var3, var4, var5, var6).build();
   }

   public RolesISO885913 truncated(float var1, FontResource var2) {
      if (this.U <= var1) {
         return this;
      } else {
         String var3 = "…";
         float var4 = Math.max(0.0F, var1 - var2.measure(var3, this.S, 0.0F));
         ArrayList var5 = new ArrayList();
         float var6 = 0.0F;
         int var7 = -1;

         for (RolesISO885913.Inner_c var9 : this.a) {
            if (!(var9.I <= var4)) {
               if (var9.K != null) {
                  float var10 = this.S * var9.F;
                  int var11 = var9.i.length();

                  while (var11 > 0 && var9.l + var9.K.measure(var9.i.substring(0, var11), var10, 0.0F) > var4) {
                     var11 = var9.i.offsetByCodePoints(var11, -1);
                  }

                  String var12 = var9.i.substring(0, var11).stripTrailing();
                  if (!var12.isEmpty()) {
                     var6 = var9.l + var9.K.measure(var12, var10, 0.0F);
                     var5.add(RolesISO885913.Inner_c.inter(var9.K, var12, var9.l, var6, var9.F, var9.E, var9.C, var9.U));
                  }

                  var7 = var9.E;
               } else if (var9.e != null) {
                  ArrayList var14 = new ArrayList();

                  for (RolesISO885913.p var16 : var9.e) {
                     if (var16.w <= var4) {
                        var14.add(var16);
                        var6 = Math.max(var6, var16.w);
                     }
                  }

                  if (!var14.isEmpty()) {
                     var5.add(RolesISO885913.Inner_c.glyphs(var14, var9.l, var6));
                  }
               }
               break;
            }

            var5.add(var9);
            var6 = var9.I;
            var7 = var9.E;
         }

         float var13 = var6 + var2.measure(var3, this.S, 0.0F);
         var5.add(RolesISO885913.Inner_c.inter(var2, var3, var6, var13, 1.0F, var7, false, false));
         return new RolesISO885913(this.S, this.g, var5, var13, this.Q);
      }
   }

   private float w() {
      return this.S * this.g / 7.0F;
   }

   public boolean stale() {
      for (RolesISO885913.Inner_c var2 : this.a) {
         if (var2.e != null) {
            for (RolesISO885913.p var4 : var2.e) {
               if (var4.J.isClosed()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void draw(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3) {
      long var4 = 130897633702221L;
      long var6 = var4 ^ 37666518931131L;
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.k(var1, var2, var6, var3);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void k(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5) {
      Object var10000 = null;
      byte var17 = 0;
      float var7 = var5 + this.g * this.S * 0.5F;
      class_12137 var8 = null;
      byte var6 = 0;

      label100:
      for (RolesISO885913.Inner_c _f_var10000 : this.a) {
         label105: {
            while (true) {
               label106: {
                  RolesISO885913.Inner_c var10 = _f_var10000;
                  _f_var10000 = var10;
                  if (var6 == 0) {
                     label107: {
                        var17 = (byte)(var10.m);
                        if (var3 > 0L) {
                           if (var10.m == 0) {
                              break label107;
                           }

                           dev.purxiy.features.roles.RolesISO88591.camera(var1, var2 + var10.l, var7, this.w(), var10.E);
                           var17 = var6;
                        }

                        if (var3 < 1L) {
                           break label105;
                        }

                        if (var17 == 0) {
                           break label106;
                        }
                     }

                     _f_var10000 = var10;
                  }

                  if (((RolesISO885913.Inner_c)_f_var10000).K != null) {
                     float var11 = this.S * var10.F;
                     var1.text(var10.K, var10.i, var2 + var10.l, var7, var11, var10.E, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.BASELINE);
                     float var12 = var10.I - var10.l;
                     float var13 = Math.max(0.6F, this.S * 0.075F);
                     _f_var10000 = var10;
                     if (var6 == 0) {
                        if (var10.C) {
                           var1.rect(var2 + var10.l, var7 + this.S * 0.13F, var12, var13, var10.E);
                        }

                        _f_var10000 = var10;
                     }

                     var17 = ((_f_var10000.U) ? (byte)1 : (byte)0);
                     if (var3 >= 0L) {
                        if (_f_var10000.U) {
                           var1.rect(var2 + var10.l, var7 - this.g * this.S * 0.45F - var13 / 2.0F, var12, var13, var10.E);
                        }

                        var17 = var6;
                     }

                     if (var3 < 0L) {
                        break label105;
                     }

                     if (var17 == 0) {
                        break label106;
                     }
                  }

                  label76: {
                     class_12137 var19 = var8;
                     if (var6 == 0) {
                        if (var8 != null) {
                           break label76;
                        }

                        var19 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                     }

                     var8 = var19;
                  }

                  Iterator var14 = var10.e.iterator();

                  while (true) {
                     if (!var14.hasNext()) {
                        break label106;
                     }

                     RolesISO885913.p var15 = (RolesISO885913.p)var14.next();
                     if (var6 != 0) {
                        continue label100;
                     }

                     if (var3 <= 1L) {
                        break;
                     }

                     byte var20 = ((var15.J.isClosed()) ? (byte)1 : (byte)0);
                     if (var3 > 0L) {
                        if (var20 == 0) {
                           var1.image(
                              var15.J,
                              var8,
                              false,
                              var2 + var15.K,
                              var7 + var15.r,
                              var15.w - var15.K,
                              var15.Z - var15.r,
                              var15.V,
                              var15.d,
                              var15.n,
                              var15.S,
                              0.0F,
                              var15.D
                           );
                        }

                        var20 = var6;
                     }

                     if (var20 != 0) {
                        break label106;
                     }
                  }
               }
               break;
            }
         }

         if (var17 != 0) {
            break;
         }
      }
   }

   public void drawShadow(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4) {
      long var5 = 117769238271480L;
      int var7 = (int)((var5 ^ 109109475667229L) >>> 32);
      int var8 = (int)((var5 ^ 109109475667229L) << 32 >>> 32);
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.F(var7, var1, var2, var8, var3, var4);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }
   private void F(int var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, int var4, float var5, float var6) {
      RolesISO885913.Inner_c var10000 = null;
      boolean var20 = false;
      long var7 = (long)var1 << 32 | (long)var4 << 32 >>> 32;
      float var10 = var5 + this.g * this.S * 0.5F;
      boolean var9 = false;
      int var11 = dev.purxiy.gfx.GfxHelper_L.withAlpha(a(10790, 5505157266204407794L ^ var7), 0.75F * var6);
      class_12137 var12 = null;

      for (Object _f_var10000 : this.a) {
         label81:
         while (true) {
            RolesISO885913.Inner_c var14 = (RolesISO885913.Inner_c)_f_var10000;

            label78:
            while (true) {
               label76: {
                  _f_var10000 = var14;
                  if (!var9) {
                     if (var14.m != 0) {
                        float var15 = this.S * 0.08F;
                        var20 = var9;
                        if (var4 <= 0) {
                           break;
                        }

                        dev.purxiy.features.roles.RolesISO88591.cameraShadow(
                           var2, var3 + var14.l + var15, var10 + var15, this.w(), dev.purxiy.gfx.GfxHelper_L.withAlpha(a(15441, 664915714158764423L ^ var7), 0.6F * var6)
                        );
                        if (!var9) {
                           break label76;
                        }
                     }

                     _f_var10000 = var14;
                  }

                  label75:
                  while (true) {
                     if (((RolesISO885913.Inner_c)_f_var10000).K != null) {
                        var2.textGlow(
                           var14.K,
                           var14.i,
                           var3 + var14.l,
                           var10 + this.S * 0.07F,
                           this.S * var14.F,
                           var11,
                           dev.purxiy.gfx.font.FontMode2.LEFT,
                           dev.purxiy.gfx.font.FontMode.BASELINE,
                           0.0F,
                           0.6F,
                           1.6F
                        );
                        var20 = var9;
                        if (var4 <= 0) {
                           break label78;
                        }

                        if (!var9) {
                           break;
                        }
                     }

                     label62: {
                        _f_var10000 = var12;
                        if (!var9) {
                           if (var12 != null) {
                              break label62;
                           }

                           _f_var10000 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                        }

                        var12 = (class_12137)_f_var10000;
                     }

                     float var18 = this.S * 0.08F;
                     Iterator var16 = var14.e.iterator();

                     while (true) {
                        if (!var16.hasNext()) {
                           break label75;
                        }

                        _f_var10000 = (RolesISO885913.p)var16.next();
                        if (var9) {
                           continue label81;
                        }

                        Object var17 = _f_var10000;
                        if (var4 < 0) {
                           _f_var10000 = var14;
                           break;
                        }

                        boolean var22 = ((RolesISO885913.p)var17).J.isClosed();
                        if (var1 >= 0) {
                           if (!var22) {
                              var2.image(
                                 ((RolesISO885913.p)var17).J,
                                 var12,
                                 false,
                                 var3 + ((RolesISO885913.p)var17).K + var18,
                                 var10 + ((RolesISO885913.p)var17).r + var18,
                                 ((RolesISO885913.p)var17).w - ((RolesISO885913.p)var17).K,
                                 ((RolesISO885913.p)var17).Z - ((RolesISO885913.p)var17).r,
                                 ((RolesISO885913.p)var17).V,
                                 ((RolesISO885913.p)var17).d,
                                 ((RolesISO885913.p)var17).n,
                                 ((RolesISO885913.p)var17).S,
                                 0.0F,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(
                                    a(15441, 664915714158764423L ^ var7), 0.6F * var6 * (float)dev.purxiy.gfx.GfxHelper_L.alpha(((RolesISO885913.p)var17).D) / 255.0F
                                 )
                              );
                           }

                           var22 = var9;
                        }

                        if (var22) {
                           break label75;
                        }
                     }
                  }
               }

               if (var4 >= 0) {
                  var20 = var9;
                  break;
               }
            }

            if (var20) {
               return;
            }
            break;
         }
      }
   }

   private static boolean u(class_11719 var0, long var1) {
      boolean var3 = false;
      if (var0.equals(class_11719.field_61972)) {
         return true;
      } else {
         if (var0 instanceof class_11721 var4 && var4.comp_4590().equals(m)) {
            return true;
         }

         return false;
      }
   }

   private static boolean s(long var0, int var2) {
      boolean var3 = false;
      int var10000 = var2;
      int var10001 = 0;
      if (var0 > 0L) {
         if (true) {
            var10001 = 11740;
            long var10002 = 6987155935484936993L;
            if (var0 >= 1L) {
               if (var2 < a(11740, 6987155935484936993L ^ var0)) {
                  return false;
               }

               var10000 = -433448490 - -18111;
               var10001 = -433448490 - -19124;
               var10002 = var0;
            }

            var10000 = a(var10000, var10001, (int)var10002).indexOf(var2);
         }

         var10001 = 0;
      }

      if ((var10001) != 0) {
         return var10000 != 0;
      } else {
         return (var10000 >= 0 );
      }
   }

   private static boolean k(class_2583 var0, class_2583 var1, long var2) {
      boolean var4 = false;
      boolean var10000 = var0.method_10984();
      boolean var10001 = var1.method_10984();
      if (var2 >= 0L) {
         if (var10000 != var10001) {
            return false;
         }

         var10000 = var0.method_10965();
         var10001 = false;
      }

      if (var2 >= 0L) {
         if (!var10001) {
            if (var10000 != var1.method_10965()) {
               return false;
            }

            var10000 = var0.method_10986();
         }

         var10001 = var1.method_10986();
      }

      return var10000 == var10001 && Objects.equals(var0.method_10973(), var1.method_10973());
   }
   static {
      _vf_static: {
      long var13 = 48817978223287L;
      String[] var11 = new String[3];
      int var9 = 0;
      String var8 = "᷍ˣᵊᴃᶹꜮɻʺˤᶥᵠȓᶰʳᵠᵛǾȠ꜋ᵔᶣᴇᴅK˺ᵏ\u001aᶴˏᵥᶆᵜꞞˇʬɳᵧᶒɋᷮʸᶫᴺƇȌꜤ᷑ᵆᶷᶹ]ɭᶍ\u0007Ùc~y\u0097,Ô";
      int var10 = "᷍ˣᵊᴃᶹꜮɻʺˤᶥᵠȓᶰʳᵠᵛǾȠ꜋ᵔᶣᴇᴅK˺ᵏ\u001aᶴˏᵥᶆᵜꞞˇʬɳᵧᶒɋᷮʸᶫᴺƇȌꜤ᷑ᵆᶷᶹ]ɭᶍ\u0007Ùc~y\u0097,Ô".length();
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
                  case 0 -> 126;
                  case 1 -> 39;
                  case 2 -> 56;
                  case 3 -> 52;
                  case 4 -> 116;
                  case 5 -> 93;
                  default -> 71;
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
            b = var11;
            c = new String[3];
            var26 = 1379953704;
            int var39 = (int)var13;
            J = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
            long[] var4 = new long[4];
            int var1 = 0;
            String var2 = "ðg\u0089B\u008fB\"Ùz&EËWW3Õ";
            int var3 = "ðg\u0089B\u008fB\"Ùz&EËWW3Õ".length();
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
                           d = var4;
                           e = new Integer[4];
                           int var18 = 8542;
                           Y = 15728880;
                           var18 = -1379904960 + -((char)-28591);
                           var28 = 1379904960 + (char)-26397;
                           int var42 = (int)var13;
                           m = class_2960.method_60656("uniform");
                           r = new Matrix4f();
                           break _vf_static;
                        }
                        break;
                     default:
                        var17[var28] = var56;
                        if (var0 < var3) {
                           continue label40;
                        }

                        var2 = "±«0¼17.)ò@\u0098\u008bW\u0093% ";
                        var3 = "±«0¼17.)ò@\u0098\u008bW\u0093% ".length();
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
      int var3 = (var0 ^ var2 ^ -5286) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 144;
            case 1 -> 37;
            case 2 -> 138;
            case 3 -> 93;
            case 4 -> 147;
            case 5 -> 13;
            case 6 -> 27;
            case 7 -> 33;
            case 8 -> 175;
            case 9 -> 46;
            case 10 -> 89;
            case 11 -> 248;
            case 12 -> 62;
            case 13 -> 28;
            case 14 -> 83;
            case 15 -> 69;
            case 16 -> 43;
            case 17 -> 199;
            case 18 -> 118;
            case 19 -> 254;
            case 20 -> 232;
            case 21 -> 59;
            case 22 -> 85;
            case 23 -> 73;
            case 24 -> 81;
            case 25 -> 64;
            case 26 -> 214;
            case 27 -> 96;
            case 28 -> 165;
            case 29 -> 0;
            case 30 -> 26;
            case 31 -> 203;
            case 32 -> 243;
            case 33 -> 218;
            case 34 -> 228;
            case 35 -> 122;
            case 36 -> 236;
            case 37 -> 4;
            case 38 -> 71;
            case 39 -> 183;
            case 40 -> 167;
            case 41 -> 239;
            case 42 -> 154;
            case 43 -> 123;
            case 44 -> 72;
            case 45 -> 141;
            case 46 -> 50;
            case 47 -> 209;
            case 48 -> 98;
            case 49 -> 184;
            case 50 -> 77;
            case 51 -> 94;
            case 52 -> 100;
            case 53 -> 178;
            case 54 -> 252;
            case 55 -> 7;
            case 56 -> 99;
            case 57 -> 188;
            case 58 -> 60;
            case 59 -> 10;
            case 60 -> 177;
            case 61 -> 20;
            case 62 -> 95;
            case 63 -> 242;
            case 64 -> 23;
            case 65 -> 174;
            case 66 -> 255;
            case 67 -> 150;
            case 68 -> 9;
            case 69 -> 22;
            case 70 -> 112;
            case 71 -> 38;
            case 72 -> 241;
            case 73 -> 74;
            case 74 -> 163;
            case 75 -> 153;
            case 76 -> 176;
            case 77 -> 235;
            case 78 -> 145;
            case 79 -> 42;
            case 80 -> 227;
            case 81 -> 143;
            case 82 -> 137;
            case 83 -> 45;
            case 84 -> 220;
            case 85 -> 31;
            case 86 -> 205;
            case 87 -> 55;
            case 88 -> 63;
            case 89 -> 210;
            case 90 -> 192;
            case 91 -> 132;
            case 92 -> 126;
            case 93 -> 187;
            case 94 -> 185;
            case 95 -> 29;
            case 96 -> 155;
            case 97 -> 191;
            case 98 -> 233;
            case 99 -> 226;
            case 100 -> 130;
            case 101 -> 127;
            case 102 -> 202;
            case 103 -> 30;
            case 104 -> 18;
            case 105 -> 222;
            case 106 -> 129;
            case 107 -> 231;
            case 108 -> 108;
            case 109 -> 216;
            case 110 -> 208;
            case 111 -> 49;
            case 112 -> 47;
            case 113 -> 249;
            case 114 -> 105;
            case 115 -> 244;
            case 116 -> 109;
            case 117 -> 162;
            case 118 -> 90;
            case 119 -> 24;
            case 120 -> 114;
            case 121 -> 79;
            case 122 -> 181;
            case 123 -> 221;
            case 124 -> 52;
            case 125 -> 198;
            case 126 -> 253;
            case 127 -> 65;
            case 128 -> 53;
            case 129 -> 36;
            case 130 -> 117;
            case 131 -> 224;
            case 132 -> 166;
            case 133 -> 78;
            case 134 -> 1;
            case 135 -> 54;
            case 136 -> 158;
            case 137 -> 230;
            case 138 -> 11;
            case 139 -> 15;
            case 140 -> 97;
            case 141 -> 6;
            case 142 -> 133;
            case 143 -> 207;
            case 144 -> 67;
            case 145 -> 169;
            case 146 -> 17;
            case 147 -> 58;
            case 148 -> 51;
            case 149 -> 57;
            case 150 -> 190;
            case 151 -> 12;
            case 152 -> 200;
            case 153 -> 152;
            case 154 -> 179;
            case 155 -> 101;
            case 156 -> 217;
            case 157 -> 194;
            case 158 -> 75;
            case 159 -> 2;
            case 160 -> 32;
            case 161 -> 168;
            case 162 -> 215;
            case 163 -> 251;
            case 164 -> 136;
            case 165 -> 170;
            case 166 -> 5;
            case 167 -> 66;
            case 168 -> 149;
            case 169 -> 229;
            case 170 -> 16;
            case 171 -> 157;
            case 172 -> 193;
            case 173 -> 250;
            case 174 -> 35;
            case 175 -> 91;
            case 176 -> 19;
            case 177 -> 103;
            case 178 -> 164;
            case 179 -> 146;
            case 180 -> 212;
            case 181 -> 48;
            case 182 -> 197;
            case 183 -> 240;
            case 184 -> 106;
            case 185 -> 204;
            case 186 -> 41;
            case 187 -> 120;
            case 188 -> 86;
            case 189 -> 173;
            case 190 -> 148;
            case 191 -> 134;
            case 192 -> 21;
            case 193 -> 76;
            case 194 -> 140;
            case 195 -> 84;
            case 196 -> 195;
            case 197 -> 125;
            case 198 -> 131;
            case 199 -> 206;
            case 200 -> 211;
            case 201 -> 61;
            case 202 -> 213;
            case 203 -> 238;
            case 204 -> 82;
            case 205 -> 247;
            case 206 -> 121;
            case 207 -> 196;
            case 208 -> 110;
            case 209 -> 189;
            case 210 -> 142;
            case 211 -> 40;
            case 212 -> 102;
            case 213 -> 135;
            case 214 -> 156;
            case 215 -> 34;
            case 216 -> 201;
            case 217 -> 56;
            case 218 -> 234;
            case 219 -> 128;
            case 220 -> 161;
            case 221 -> 223;
            case 222 -> 171;
            case 223 -> 8;
            case 224 -> 39;
            case 225 -> 113;
            case 226 -> 182;
            case 227 -> 104;
            case 228 -> 3;
            case 229 -> 14;
            case 230 -> 115;
            case 231 -> 70;
            case 232 -> 151;
            case 233 -> 87;
            case 234 -> 25;
            case 235 -> 80;
            case 236 -> 111;
            case 237 -> 107;
            case 238 -> 160;
            case 239 -> 237;
            case 240 -> 44;
            case 241 -> 186;
            case 242 -> 159;
            case 243 -> 225;
            case 244 -> 68;
            case 245 -> 116;
            case 246 -> 119;
            case 247 -> 92;
            case 248 -> 172;
            case 249 -> 245;
            case 250 -> 88;
            case 251 -> 124;
            case 252 -> 246;
            case 253 -> 219;
            case 254 -> 139;
            default -> 180;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9522;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static final class Inner_c {
      @Nullable
      final FontResource K;
      final String i;
      final float l;
      final float F;
      final int E;
      final boolean C;
      final boolean U;
      @Nullable
      final List<RolesISO885913.p> e;
      final int m;
      final float I;

      private Inner_c(@Nullable FontResource var1, String var2, float var3, float var4, float var5, int var6, boolean var7, boolean var8, @Nullable List<RolesISO885913.p> var9, int var10) {
         this.K = var1;
         this.i = var2;
         this.l = var3;
         this.I = var4;
         this.F = var5;
         this.E = var6;
         this.C = var7;
         this.U = var8;
         this.e = var9;
         this.m = var10;
      }

      static RolesISO885913.Inner_c inter(FontResource var0, String var1, float var2, float var3, float var4, int var5, boolean var6, boolean var7) {
         return new RolesISO885913.Inner_c(var0, var1, var2, var3, var4, var5, var6, var7, null, 0);
      }

      static RolesISO885913.Inner_c glyphs(List<RolesISO885913.p> var0, float var1, float var2) {
         return new RolesISO885913.Inner_c(null, "", var1, var2, 1.0F, var0.isEmpty() ? -1 : ((RolesISO885913.p)var0.getFirst()).D, false, false, var0, 0);
      }

      static RolesISO885913.Inner_c symbol(int var0, float var1, float var2, int var3) {
         return new RolesISO885913.Inner_c(null, "", var1, var2, 1.0F, var3, false, false, null, var0);
      }
   }

   private static record i(RolesISO885913.Inner_y x, int F, int q) implements class_5481, dev.purxiy.loader.fabric.bridge.MixinListener_F.u {
      public boolean accept(class_5224 var1) {
         for (int var2 = this.F; var2 < this.q; var2++) {
            if (!var1.accept(var2 - this.F, this.x.a[var2], this.x.e[var2])) {
               return false;
            }
         }

         return true;
      }

      public RolesISO885913.Inner_y letters() {
         return this.x;
      }

      public int from() {
         return this.F;
      }

      public int to() {
         return this.q;
      }
   }

   private static final class k implements class_4588 {
      final List<RolesISO885913.p> i = new ArrayList<>();
      private final float r;
      private final int N;
      private final float[] u = new float[4];
      private final float[] t = new float[4];
      private final float[] f = new float[4];
      private final float[] K = new float[4];
      private final int[] q = new int[4];
      private int P;
      @Nullable
      private GpuTextureView L;

      k(float var1, int var2) {
         this.r = var1;
         this.N = var2;
      }

      void take(class_11767 var1) {
         long var2 = 80599083005136L;
         long var4 = (var2 ^ 67738667526390L) >>> 16;
         int var6 = (int)((var2 ^ 67738667526390L) << 48 >>> 48);
         this.L = var1.comp_4629();
         this.P = 0;
         var1.method_73403(RolesISO885913.r, this, 15728880, false);
         this.f(var4, (short)var6);
         this.L = null;
      }

      private void f(long var1, short var3) {
         int var18 = 0;
         RolesISO885913.k var10000;
         int var10001;
         label70: {
            label69: {
               long var4 = var1 << 16 | (long)var3 << 48 >>> 48;
               boolean var6 = false;
               if (this.P == 4) {
                  var10000 = this;
                  var10001 = 0;
                  if (var3 < 0) {
                     break label70;
                  }

                  if (false) {
                     break label69;
                  }

                  if (this.L != null) {
                     float var16 = 0.0F;
                     int var19 = 0;
                     float var15 = 0.0F;
                     int var7 = 0;
                     int var8 = 0;
                     int var9 = 1;

                     while (true) {
                        float var17;
                        float var20;
                        if (var9 < 4) {
                           var16 = this.u[var9];
                           if (var3 <= 0) {
                              break;
                           }

                           var17 = var16 + this.t[var9];
                           var20 = this.u[var7];
                        } else {
                           var17 = this.u[0];
                           var20 = this.u[1];
                           if (var1 > 0L) {
                              var16 = Math.min(Math.min(var17, var20), Math.min(this.u[2], this.u[3]));
                              break;
                           }
                        }

                        float var21 = var20 + this.t[var7];
                        if (var3 >= 0) {
                           if (var17 < var21) {
                              var7 = var9;
                           }

                           var17 = this.u[var9] + this.t[var9];
                           var21 = this.u[var8];
                        }

                        if (var17 > var21 + this.t[var8]) {
                           var8 = var9;
                        }

                        var9++;
                     }

                     float var10;
                     float var11;
                     float var12;
                     label55: {
                        label54: {
                           var15 = var16;
                           var10 = Math.max(Math.max(this.u[0], this.u[1]), Math.max(this.u[2], this.u[3]));
                           var11 = Math.min(Math.min(this.t[0], this.t[1]), Math.min(this.t[2], this.t[3]));
                           var12 = Math.max(Math.max(this.t[0], this.t[1]), Math.max(this.t[2], this.t[3]));
                           int var13 = this.q[var7];
                           var18 = this.N;
                           var10001 = 0;
                           if (var3 >= 0) {
                              if (true) {
                                 var10001 = -1;
                                 if (var3 <= 0) {
                                    break label54;
                                 }

                                 if (this.N == -1) {
                                    var18 = var13;
                                    var10001 = ThemePalette.TEXT;
                                    break label54;
                                 }

                                 var18 = this.N;
                              }

                              var10001 = dev.purxiy.gfx.GfxHelper_L.alpha(var13);
                           }

                           var19 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var18, (float)var10001 / 255.0F);
                           break label55;
                        }

                        var19 = dev.purxiy.features.roles.RolesHelper_G.readable(var18, var10001);
                     }

                     int var14 = var19;
                     this.i
                        .add(
                           new RolesISO885913.p(
                              this.L,
                              var15 * this.r,
                              (var11 - 7.0F) * this.r,
                              var10 * this.r,
                              (var12 - 7.0F) * this.r,
                              this.f[var7],
                              this.K[var7],
                              this.f[var8],
                              this.K[var8],
                              var14
                           )
                        );
                  }
               }

               var10000 = this;
            }

            var10001 = 0;
         }

         var10000.P = var10001;
      }

      public class_4588 method_22912(float var1, float var2, float var3) {
         long var4 = 57550772618943L;
         long var6 = (var4 ^ 70926449957529L) >>> 16;
         int var8 = (int)((var4 ^ 70926449957529L) << 48 >>> 48);
         if (this.P == 4) {
            this.f(var6, (short)var8);
         }

         this.u[this.P] = var1;
         this.t[this.P] = var2;
         this.q[this.P] = -1;
         this.P++;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this.method_39415(dev.purxiy.gfx.GfxHelper_L.argb(var4, var1, var2, var3));
      }

      public class_4588 method_39415(int var1) {
         if (this.P > 0) {
            this.q[this.P - 1] = var1;
         }

         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         if (this.P > 0) {
            this.f[this.P - 1] = var1;
            this.K[this.P - 1] = var2;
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

   private static final class n {
      private final RolesISO885913.Inner_y Z;
      private final float x;
      private final FontResource o;
      private final FontResource e;
      private final int A;
      private final boolean s;
      private final boolean P;
      private final float D;
      private final List<RolesISO885913.Inner_c> I = new ArrayList<>();
      private boolean c;
      private static final String a;
      private static final long b;

      n(RolesISO885913.Inner_y var1, float var2, FontResource var3, FontResource var4, int var5, boolean var6, boolean var7) {
         this.Z = var1;
         this.x = var2;
         this.o = var3;
         this.e = var4;
         this.A = var5;
         this.s = var6;
         this.P = var7;
         this.D = var2 * var3.capHeight / 7.0F;
      }

      RolesISO885913 build() {
         long var1 = 30966098103461L;
         long var3 = var1 ^ 135573907081066L;
         long var5 = var1 ^ 44290821177017L;
         long var7 = var1 ^ 107644267626398L;
         long var9 = var1 ^ 131006001050468L;
         long var10001 = var1 ^ 49385680670887L;
         int var11 = (int)((var1 ^ 49385680670887L) >>> 48);
         int var12 = (int)((var1 ^ 49385680670887L) << 16 >>> 32);
         int var13 = (int)(var10001 << 48 >>> 48);
         long var14 = var1 ^ 135026125543318L;
         RolesISO885913.Inner_y var16 = this.Z;
         float var17 = 0.0F;
         int var18 = 0;

         while (var18 < var16.A) {
            if (this.S(var18, (short)var11, var12, (char)var13)) {
               float var29 = 8.0F * this.D;
               this.I.add(RolesISO885913.Inner_c.symbol(var16.e[var18], var17, var17 + var29, this.a(var5, var16.a[var18])));
               var17 += var29;
               var18++;
            } else if (this.x(var18, var9)) {
               int var28 = var18 + 1;

               while (var28 < var16.A && this.x(var28, var9) && !this.S(var28, (short)var11, var12, (char)var13)) {
                  var28++;
               }

               var17 = this.O(var18, var28, var7, var17);
               var18 = var28;
            } else {
               class_2583 var19 = var16.a[var18];
               boolean var20 = RolesISO885913.s(var3, var16.e[var18]);
               FontResource var21 = var19.method_10984() ? this.e : this.o;
               int var22 = this.a(var5, var19);
               StringBuilder var23 = new StringBuilder();

               int var24;
               for (var24 = var18; var24 < var16.A && !this.x(var24, var9) && RolesISO885913.s(var3, var16.e[var24]) == var20 && RolesISO885913.k(var19, var16.a[var24], var14); var24++) {
                  int var25 = var16.e[var24];
                  var23.appendCodePoint(var20 ? 65 + a.indexOf(var25) : var25);
               }

               float var30 = var20 ? 0.8F : 1.0F;
               String var26 = var23.toString();
               float var27 = var21.measure(var26, this.x * var30, 0.0F);
               this.I.add(RolesISO885913.Inner_c.inter(var21, var26, var17, var17 + var27, var30, var22, var19.method_10965(), var19.method_10986()));
               var17 += var27;
               var18 = var24;
            }
         }

         return new RolesISO885913(this.x, this.o.capHeight, this.I, var17, this.c);
      }

      private boolean S(int var1, short var2, int var3, char var4) {
         long var5 = (long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
         boolean var7 = false;
         return !this.P && dev.purxiy.features.roles.RolesISO88591.drawn(this.Z.a[var1], this.Z.e[var1]);
      }

      private boolean x(int var1, long var2) {
         long var4 = var2 ^ 13657806566414L;
         long var6 = var2 ^ 110592057535398L;
         class_2583 var9 = this.Z.a[var1];
         int var10 = this.Z.e[var1];
         boolean var8 = false;
         int var10000 = ((this.P) ? 1 : 0);
         if (!var8) {
            if (!this.P) {
               var10000 = ((var9.method_10987()) ? 1 : 0);
               if (var8) {
                  return ((var10000) != 0);
               }

               label42:
               if ((var10000 == 0)) {
                  var10000 = ((RolesISO885913.u(var9.method_27708(), var6)) ? 1 : 0);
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
                        if (var2 >= 1L) {
                           if (var8) {
                              break label76;
                           }

                           var10000 = ((RolesISO885913.s(var4, var10)) ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           return false;
                        }

                        var10000 = ((var9.method_10984()) ? 1 : 0);
                     }

                     FontResource var11 = var10000 != 0 ? this.e : this.o;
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

      private int a(long var1, class_2583 var3) {
         class_5251 var5 = var3.method_10973();
         boolean var4 = false;
         RolesISO885913.n var10000 = this;
         if (!var4) {
            if (this.s && var5 != null) {
               return dev.purxiy.features.roles.RolesHelper_G.readable((int)b | var5.method_27716(), this.A);
            }

            var10000 = this;
         }

         return var10000.A;
      }

      private float O(int var1, int var2, long var3, float var5) {
         boolean var8;
         final RolesISO885913.k var13;
         float var14;
         label36: {
            List var17;
            label42: {
               long var6 = var3 ^ 4009958744688L;
               RolesISO885913.Inner_y var9 = this.Z;
               this.c = this.c | K(var9, var1, var2, var6);
               RolesISO885913.i var10 = new RolesISO885913.i(var9, var1, var2);
               var8 = false;
               class_327 var11 = class_310.method_1551().field_1772;
               class_11465 var12 = var11.method_71795(var10, 0.0F, 0.0F, -1, false, false, 0);
               var13 = new RolesISO885913.k(this.D, this.s ? -1 : this.A);
               boolean var10000 = var8;
               var12.method_71801(new class_11464() {
                  public void method_71797(class_12238 var1) {
                     var13.take(var1);
                  }

                  public void method_71798(class_11767 var1) {
                     var13.take(var1);
                  }
               });
               var14 = var11.method_27527().method_30875(var10) * this.D;
               if (var3 > 1L) {
                  if (var8) {
                     break label36;
                  }

                  var17 = var13.i;
                  if (var3 < 1L) {
                     break label42;
                  }

                  var10000 = var13.i.isEmpty();
               }

               if (var10000) {
                  return var5 + var14;
               }

               var17 = this.I;
            }

            var17.add(RolesISO885913.Inner_c.glyphs(var13.i, var5, var5 + var14));
         }

         for (RolesISO885913.p var16 : var13.i) {
            var16.K += var5;
            var16.w += var5;
            if (var8) {
               break;
            }
         }

         return var5 + var14;
      }
      private static boolean K(RolesISO885913.Inner_y var0, int var1, int var2, long var3) {
         int var6 = var1;
         boolean var5 = false;

         boolean var10000;
         label38:
         while (true) {
            if (var6 < var2) {
               var10000 = var0.a[var6].method_10987();
               boolean var10001 = var5;
               if (var3 >= 0L) {
                  if (var5) {
                     break;
                  }

                  var10001 = var5;
               }

               if (var10001) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               var6++;
               if (!var5) {
                  continue;
               }
            }

            while (var3 <= 1L) {
               if (!var5) {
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
         char[] var10001 = "ᴐʱᴵᵨᴩꜶɇʌɂᴻᵦʱᴋɑᴟᴰǚ˭ꜟᴝᴹᴰᴉIˢᴌ".toCharArray();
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
                  var10006 = 16;
                  break;
               case 1:
                  var10006 = 40;
                  break;
               case 2:
                  var10006 = 49;
                  break;
               case 3:
                  var10006 = 109;
                  break;
               case 4:
                  var10006 = 46;
                  break;
               case 5:
                  var10006 = 6;
                  break;
               default:
                  var10006 = 37;
            }
         } else {
            var15 = var10001;
            var6 = var10003;
            if (var10003 <= var2) {
               String var31 = new String(var10001).intern();
               byte var12 = -1;
               a = var31;
               long var3 = 133195384582063L;
               long var20 = -1057545304614277201L ^ var3;
               byte var13 = -1;
               b = var20;
               break _vf_static;
            }

            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 16;
                  break;
               case 1:
                  var10006 = 40;
                  break;
               case 2:
                  var10006 = 49;
                  break;
               case 3:
                  var10006 = 109;
                  break;
               case 4:
                  var10006 = 46;
                  break;
               case 5:
                  var10006 = 6;
                  break;
               default:
                  var10006 = 37;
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
                     var10006 = 16;
                     break;
                  case 1:
                     var10006 = 40;
                     break;
                  case 2:
                     var10006 = 49;
                     break;
                  case 3:
                     var10006 = 109;
                     break;
                  case 4:
                     var10006 = 46;
                     break;
                  case 5:
                     var10006 = 6;
                     break;
                  default:
                     var10006 = 37;
               }
            } else {
               if (var6 <= var2) {
                  String var30 = new String(var15).intern();
                  byte var10 = -1;
                  a = var30;
                  long var0 = 133195384582063L;
                  long var19 = -1057545304614277201L ^ var0;
                  byte var11 = -1;
                  b = var19;
                  break _vf_static;
               }

               var23 = var15;
               var10004 = var2;
               var10005 = var15[var2];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 16;
                     break;
                  case 1:
                     var10006 = 40;
                     break;
                  case 2:
                     var10006 = 49;
                     break;
                  case 3:
                     var10006 = 109;
                     break;
                  case 4:
                     var10006 = 46;
                     break;
                  case 5:
                     var10006 = 6;
                     break;
                  default:
                     var10006 = 37;
               }
            }
         }
      
         }
      }
   }

   private static final class p {
      final GpuTextureView J;
      float K;
      final float r;
      float w;
      final float Z;
      final float V;
      final float d;
      final float n;
      final float S;
      final int D;

      p(GpuTextureView var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
         this.J = var1;
         this.K = var2;
         this.r = var3;
         this.w = var4;
         this.Z = var5;
         this.V = var6;
         this.d = var7;
         this.n = var8;
         this.S = var9;
         this.D = var10;
      }
   }

   private static final class Inner_y implements class_5224 {
      int[] e;
      class_2583[] a;
      int A;
      private static final long[] b;
      private static final Integer[] c;

      private Inner_y(long var1) {
         this.e = new int[a(24865, 3764984974501497938L ^ var1)];
         this.a = new class_2583[a(19616, 7684739603960685010L ^ var1)];
      }

      public boolean accept(int var1, class_2583 var2, int var3) {
         if (!Character.isISOControl(var3) && Character.getType(var3) != 16) {
            if (this.A == this.e.length) {
               this.e = Arrays.copyOf(this.e, this.A * 2);
               this.a = Arrays.copyOf(this.a, this.A * 2);
            }

            this.e[this.A] = var3;
            this.a[this.A++] = var2;
            return true;
         } else {
            return true;
         }
      }

      static {
         long var0 = 34074147306368L;
         long[] var6 = new long[2];
         int var3 = 0;
         String var4 = "P\u008a=\u007fÎã\u008c\rÔX´üvH!\u008d";
         int var5 = "P\u008a=\u007fÎã\u008c\rÔX´üvH!\u008d".length();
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

         b = var6;
         c = new Integer[2];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 22156;
         if (c[var3] == null) {
            c[var3] = (int)(b[var3] ^ var1);
         }

         return c[var3];
      }
   }
}
