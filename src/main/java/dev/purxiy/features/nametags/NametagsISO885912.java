package dev.purxiy.features.nametags;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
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

public final class NametagsISO885912 {
   private static final String R;
   private static final float r = 0.8F;
   private static class_2960 Y;
   private static Matrix4f v;
   private static int u;
   public final float N;
   private final float C;
   private final List<NametagsISO885912.i> n;
   public final float K;
   public final boolean B;
   public static boolean Z;
   private static final String[] a;
   private static final String[] b;
   private static long[] c;
   private static Integer[] d;

   private NametagsISO885912(float var1, float var2, List<NametagsISO885912.i> var3, float var4, boolean var5) {
      this.N = var1;
      this.C = var2;
      this.n = var3;
      this.K = var4;
      this.B = var5;
   }

   public static NametagsISO885912 of(class_2561 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      return of(var0.method_30937(), var1, var2, var3, var4, var5, var6);
   }

   public static NametagsISO885912 of(class_5481 var0, float var1, FontResource var2, FontResource var3, int var4, boolean var5, boolean var6) {
      long var7 = 37557378205288L;
      long var10001 = var7 ^ 138933649241222L;
      int var9 = (int)((var7 ^ 138933649241222L) >>> 32);
      int var10 = (int)((var7 ^ 138933649241222L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      NametagsISO885912.g var12 = new NametagsISO885912.g(var9, var10, (char)var11);
      dev.purxiy.loader.fabric.bridge.MixinListener_F.sequence(var0).accept(var12);
      return new NametagsISO885912.e(var12, var1, var2, var3, var4, var5, var6).build();
   }

   public NametagsISO885912 truncated(float var1, FontResource var2) {
      if (this.K <= var1) {
         return this;
      } else {
         String var3 = "…";
         float var4 = Math.max(0.0F, var1 - var2.measure(var3, this.N, 0.0F));
         ArrayList var5 = new ArrayList();
         float var6 = 0.0F;
         int var7 = -1;

         for (NametagsISO885912.i var9 : this.n) {
            if (!(var9.M <= var4)) {
               if (var9.m != null) {
                  float var10 = this.N * var9.A;
                  int var11 = var9.Q.length();

                  while (var11 > 0 && var9.K + var9.m.measure(var9.Q.substring(0, var11), var10, 0.0F) > var4) {
                     var11 = var9.Q.offsetByCodePoints(var11, -1);
                  }

                  String var12 = var9.Q.substring(0, var11).stripTrailing();
                  if (!var12.isEmpty()) {
                     var6 = var9.K + var9.m.measure(var12, var10, 0.0F);
                     var5.add(NametagsISO885912.i.inter(var9.m, var12, var9.K, var6, var9.A, var9.t, var9.i, var9.D));
                  }

                  var7 = var9.t;
               } else if (var9.U != null) {
                  ArrayList var14 = new ArrayList();

                  for (NametagsISO885912.Inner_d var16 : var9.U) {
                     if (var16.e <= var4) {
                        var14.add(var16);
                        var6 = Math.max(var6, var16.e);
                     }
                  }

                  if (!var14.isEmpty()) {
                     var5.add(NametagsISO885912.i.glyphs(var14, var9.K, var6));
                  }
               }
               break;
            }

            var5.add(var9);
            var6 = var9.M;
            var7 = var9.t;
         }

         float var13 = var6 + var2.measure(var3, this.N, 0.0F);
         var5.add(NametagsISO885912.i.inter(var2, var3, var6, var13, 1.0F, var7, false, false));
         return new NametagsISO885912(this.N, this.C, var5, var13, this.B);
      }
   }

   private float S() {
      return this.N * this.C / 7.0F;
   }

   public boolean stale() {
      for (NametagsISO885912.i var2 : this.n) {
         if (var2.U != null) {
            for (NametagsISO885912.Inner_d var4 : var2.U) {
               if (var4.T.isClosed()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void draw(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3) {
      long var4 = 97851064835145L;
      long var6 = var4 ^ 29798039230308L;
      I18n.pause();

      try {
         this.f(var1, var2, var3, var6);
      } finally {
         I18n.resume();
      }
   }

   private void f(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, long var4) {
      Object var10000 = null;
      byte var17 = 0;
      float var7 = var3 + this.C * this.N * 0.5F;
      byte var6 = 0;
      class_12137 var8 = null;

      label100:
      for (NametagsISO885912.i _f_var10000 : this.n) {
         label105: {
            while (true) {
               label106: {
                  NametagsISO885912.i var10 = _f_var10000;
                  _f_var10000 = var10;
                  if (var6 == 0) {
                     label107: {
                        var17 = (byte)(var10.E);
                        if (var4 > 0L) {
                           if (var10.E == 0) {
                              break label107;
                           }

                           NametagsISO88591.camera(var1, var2 + var10.K, var7, this.S(), var10.t);
                           var17 = var6;
                        }

                        if (var4 <= 1L) {
                           break label105;
                        }

                        if (var17 == 0) {
                           break label106;
                        }
                     }

                     _f_var10000 = var10;
                  }

                  if (((NametagsISO885912.i)_f_var10000).m != null) {
                     float var11 = this.N * var10.A;
                     var1.text(var10.m, var10.Q, var2 + var10.K, var7, var11, var10.t, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.BASELINE);
                     float var12 = var10.M - var10.K;
                     float var13 = Math.max(0.6F, this.N * 0.075F);
                     _f_var10000 = var10;
                     if (var6 == 0) {
                        if (var10.i) {
                           var1.rect(var2 + var10.K, var7 + this.N * 0.13F, var12, var13, var10.t);
                        }

                        _f_var10000 = var10;
                     }

                     var17 = ((_f_var10000.D) ? (byte)1 : (byte)0);
                     if (var4 > 0L) {
                        if (_f_var10000.D) {
                           var1.rect(var2 + var10.K, var7 - this.C * this.N * 0.45F - var13 / 2.0F, var12, var13, var10.t);
                        }

                        var17 = var6;
                     }

                     if (var4 < 0L) {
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

                  Iterator var14 = var10.U.iterator();

                  while (true) {
                     if (!var14.hasNext()) {
                        break label106;
                     }

                     NametagsISO885912.Inner_d var15 = (NametagsISO885912.Inner_d)var14.next();
                     if (var6 != 0) {
                        continue label100;
                     }

                     if (var4 < 1L) {
                        break;
                     }

                     byte var20 = ((var15.T.isClosed()) ? (byte)1 : (byte)0);
                     if (var4 >= 1L) {
                        if (var20 == 0) {
                           var1.image(
                              var15.T,
                              var8,
                              false,
                              var2 + var15.S,
                              var7 + var15.w,
                              var15.e - var15.S,
                              var15.U - var15.w,
                              var15.E,
                              var15.o,
                              var15.G,
                              var15.K,
                              0.0F,
                              var15.m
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
      long var5 = 7446725757569L;
      long var7 = var5 ^ 121395803127256L;
      I18n.pause();

      try {
         this.X(var1, var7, var2, var3, var4);
      } finally {
         I18n.resume();
      }
   }

   private void X(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, float var4, float var5, float var6) {
      boolean var18 = false;
      float var8 = var5 + this.C * this.N * 0.5F;
      short var10001 = 23813;
      long var10002 = 6186879475855258167L ^ var2;
      int var9 = GfxHelper_L.withAlpha(-16777216, 0.75F * var6);
      class_12137 var10 = null;
      Iterator var11 = this.n.iterator();
      boolean var7 = false;

      label78:
      while (var11.hasNext()) {
         Object var10000 = var11.next();

         label83: {
            label74:
            while (true) {
               NametagsISO885912.i var12 = (NametagsISO885912.i)var10000;
               var10000 = var12;
               if (!var7) {
                  if (var12.E != 0) {
                     float var13 = this.N * 0.08F;
                     var18 = var7;
                     if (var2 < 0L) {
                        break label83;
                     }

                     float var21 = var4 + var12.K + var13;
                     float var10003 = var8 + var13;
                     float var10004 = this.S();
                     short var10005 = 13893;
                     long var10006 = 2083490188098541942L ^ var2;
                     NametagsISO88591.cameraShadow(var1, var21, var10003, var10004, GfxHelper_L.withAlpha(-16777216, 0.6F * var6));
                     if (!var7) {
                        break;
                     }
                  }

                  var10000 = var12;
               }

               if (((NametagsISO885912.i)var10000).m != null) {
                  var1.textGlow(
                     var12.m, var12.Q, var4 + var12.K, var8 + this.N * 0.07F, this.N * var12.A, var9, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.BASELINE, 0.0F, 0.6F, 1.6F
                  );
                  var18 = var7;
                  if (var2 < 1L) {
                     break label83;
                  }

                  if (!var7) {
                     break;
                  }
               }

               label60: {
                  var10000 = var10;
                  if (!var7) {
                     if (var10 != null) {
                        break label60;
                     }

                     var10000 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                  }

                  var10 = (class_12137)var10000;
               }

               float var16 = this.N * 0.08F;
               Iterator var14 = var12.U.iterator();

               while (true) {
                  if (!var14.hasNext()) {
                     break label74;
                  }

                  NametagsISO885912.Inner_d var15 = (NametagsISO885912.Inner_d)var14.next();
                  if (var7) {
                     continue label78;
                  }

                  var10000 = var15.T;
                  if (var2 <= 1L) {
                     break;
                  }

                  boolean var20 = var15.T.isClosed();
                  if (var2 > 0L) {
                     if (!var20) {
                        float var22 = var4 + var15.S + var16;
                        float var23 = var8 + var15.w + var16;
                        float var24 = var15.e - var15.S;
                        float var10007 = var15.U - var15.w;
                        short var10013 = 13893;
                        long var10014 = 2083490188098541942L ^ var2;
                        var1.image(
                           var15.T,
                           var10,
                           false,
                           var22,
                           var23,
                           var24,
                           var10007,
                           var15.E,
                           var15.o,
                           var15.G,
                           var15.K,
                           0.0F,
                           GfxHelper_L.withAlpha(-16777216, 0.6F * var6 * (float)GfxHelper_L.alpha(var15.m) / 255.0F)
                        );
                     }

                     var20 = var7;
                  }

                  if (var20) {
                     break label74;
                  }
               }
            }

            if (var2 < 1L) {
               continue;
            }

            var18 = var7;
         }

         if (var18) {
            break;
         }
      }
   }

   private static boolean W(class_11719 var0, long var1) {
      boolean var3 = false;
      if (var0.equals(class_11719.field_61972)) {
         return true;
      } else {
         if (var0 instanceof class_11721 var4 && var4.comp_4590().equals(Y)) {
            return true;
         }

         return false;
      }
   }

   private static boolean H(int var0, long var1) {
      boolean var3 = false;
      int var10000 = var0;
      int var10001 = 0;
      if (var1 >= 1L) {
         if (true) {
            var10001 = 28545;
            long var10002 = 4549037433037205255L;
            if (var1 >= 0L) {
               if (var0 < a(28545, 4549037433037205255L ^ var1)) {
                  return false;
               }

               var10000 = 320990430 + (char)-21444;
               var10001 = 320990430 + (char)-5273;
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

   private static boolean B(long var0, class_2583 var2, class_2583 var3) {
      class_2583 var5;
      boolean var7;
      label43: {
         label48: {
            boolean var4 = false;
            boolean var10000 = var2.method_10984();
            var7 = false;
            if (var0 >= 1L) {
               if (true) {
                  if (var10000 != var3.method_10984()) {
                     return false;
                  }

                  var5 = var2;
                  var7 = false;
                  if (var0 <= 0L) {
                     break label43;
                  }

                  if (false) {
                     break label48;
                  }

                  var10000 = var2.method_10965();
               }

               var7 = var3.method_10965();
            }

            if (var10000 != var7) {
               return false;
            }

            var5 = var2;
         }

         var7 = false;
      }

      if (!var7) {
         if (var5.method_10986() != var3.method_10986()) {
            return false;
         }

         var5 = var2;
      }

      return Objects.equals(var5.method_10973(), var3.method_10973());
   }
   static {
      _vf_static: {
      long var13 = 5367682144230L;
      String[] var11 = new String[3];
      int var9 = 0;
      String var8 = "uÂÎ$Vh3\u001aᵕȴᵼᶐᶨꞳʆɁˏ᷿ᵬʏᷞ˿ᷥᵆū˪Ꝯ᷐ᷢᶙ᷿½ˌᵆ\u001aᷖ˸ᴌᴉᶦꞀɇȧ˷ᴳᵫȖᴾˌ᷹ᴠǨȦꜞᵻᷞᶪᴾÛ˴ᶊ";
      int var10 = "uÂÎ$Vh3\u001aᵕȴᵼᶐᶨꞳʆɁˏ᷿ᵬʏᷞ˿ᷥᵆū˪Ꝯ᷐ᷢᶙ᷿½ˌᵆ\u001aᷖ˸ᴌᴉᶦꞀɇȧ˷ᴳᵫȖᴾˌ᷹ᴠǨȦꜞᵻᷞᶪᴾÛ˴ᶊ".length();
      char var7 = 7;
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
                  case 0 -> 119;
                  case 1 -> 21;
                  case 2 -> 60;
                  case 3 -> 27;
                  case 4 -> 35;
                  case 5 -> 87;
                  default -> 114;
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
            var26 = -1026961262;
            int var39 = (int)var13;
            R = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
            long[] var4 = new long[4];
            int var1 = 0;
            String var2 = "1³Â\fÍ ùÉk\u0017\u0082¯Õ\u0081\u0012\u0088";
            int var3 = "1³Â\fÍ ùÉk\u0017\u0082¯Õ\u0081\u0012\u0088".length();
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
                           int var18 = 25833;
                           u = 15728880;
                           var18 = -1026933450 + -((char)-22748);
                           var28 = -1026933450 + -((char)-30158);
                           int var42 = (int)var13;
                           Y = class_2960.method_60656("uniform");
                           v = new Matrix4f();
                           break _vf_static;
                        }
                        break;
                     default:
                        var17[var28] = var56;
                        if (var0 < var3) {
                           continue label40;
                        }

                        var2 = "\u009d¬þX.\u0080«\u0097\u0002Aà\u0091[È \u008e";
                        var3 = "\u009d¬þX.\u0080«\u0097\u0002Aà\u0091[È \u008e".length();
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
      int var3 = (var0 ^ var2 ^ 500) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 130;
            case 1 -> 191;
            case 2 -> 107;
            case 3 -> 97;
            case 4 -> 142;
            case 5 -> 96;
            case 6 -> 6;
            case 7 -> 82;
            case 8 -> 9;
            case 9 -> 38;
            case 10 -> 144;
            case 11 -> 129;
            case 12 -> 147;
            case 13 -> 185;
            case 14 -> 4;
            case 15 -> 198;
            case 16 -> 219;
            case 17 -> 89;
            case 18 -> 118;
            case 19 -> 33;
            case 20 -> 90;
            case 21 -> 28;
            case 22 -> 76;
            case 23 -> 27;
            case 24 -> 10;
            case 25 -> 237;
            case 26 -> 168;
            case 27 -> 250;
            case 28 -> 123;
            case 29 -> 248;
            case 30 -> 103;
            case 31 -> 231;
            case 32 -> 74;
            case 33 -> 111;
            case 34 -> 136;
            case 35 -> 246;
            case 36 -> 200;
            case 37 -> 36;
            case 38 -> 17;
            case 39 -> 193;
            case 40 -> 190;
            case 41 -> 88;
            case 42 -> 115;
            case 43 -> 22;
            case 44 -> 31;
            case 45 -> 224;
            case 46 -> 132;
            case 47 -> 236;
            case 48 -> 178;
            case 49 -> 83;
            case 50 -> 14;
            case 51 -> 253;
            case 52 -> 109;
            case 53 -> 11;
            case 54 -> 189;
            case 55 -> 175;
            case 56 -> 172;
            case 57 -> 51;
            case 58 -> 131;
            case 59 -> 92;
            case 60 -> 240;
            case 61 -> 104;
            case 62 -> 37;
            case 63 -> 223;
            case 64 -> 157;
            case 65 -> 13;
            case 66 -> 67;
            case 67 -> 75;
            case 68 -> 44;
            case 69 -> 79;
            case 70 -> 139;
            case 71 -> 163;
            case 72 -> 196;
            case 73 -> 5;
            case 74 -> 86;
            case 75 -> 226;
            case 76 -> 121;
            case 77 -> 184;
            case 78 -> 187;
            case 79 -> 222;
            case 80 -> 39;
            case 81 -> 177;
            case 82 -> 106;
            case 83 -> 181;
            case 84 -> 122;
            case 85 -> 34;
            case 86 -> 113;
            case 87 -> 43;
            case 88 -> 173;
            case 89 -> 155;
            case 90 -> 206;
            case 91 -> 183;
            case 92 -> 176;
            case 93 -> 213;
            case 94 -> 71;
            case 95 -> 124;
            case 96 -> 60;
            case 97 -> 204;
            case 98 -> 169;
            case 99 -> 63;
            case 100 -> 84;
            case 101 -> 207;
            case 102 -> 20;
            case 103 -> 228;
            case 104 -> 225;
            case 105 -> 162;
            case 106 -> 137;
            case 107 -> 25;
            case 108 -> 112;
            case 109 -> 245;
            case 110 -> 138;
            case 111 -> 133;
            case 112 -> 165;
            case 113 -> 148;
            case 114 -> 47;
            case 115 -> 65;
            case 116 -> 141;
            case 117 -> 53;
            case 118 -> 127;
            case 119 -> 15;
            case 120 -> 239;
            case 121 -> 208;
            case 122 -> 227;
            case 123 -> 35;
            case 124 -> 42;
            case 125 -> 160;
            case 126 -> 192;
            case 127 -> 30;
            case 128 -> 186;
            case 129 -> 46;
            case 130 -> 209;
            case 131 -> 230;
            case 132 -> 26;
            case 133 -> 125;
            case 134 -> 81;
            case 135 -> 95;
            case 136 -> 166;
            case 137 -> 214;
            case 138 -> 58;
            case 139 -> 41;
            case 140 -> 73;
            case 141 -> 52;
            case 142 -> 110;
            case 143 -> 21;
            case 144 -> 119;
            case 145 -> 102;
            case 146 -> 126;
            case 147 -> 8;
            case 148 -> 3;
            case 149 -> 252;
            case 150 -> 128;
            case 151 -> 249;
            case 152 -> 210;
            case 153 -> 40;
            case 154 -> 243;
            case 155 -> 174;
            case 156 -> 140;
            case 157 -> 233;
            case 158 -> 255;
            case 159 -> 156;
            case 160 -> 93;
            case 161 -> 211;
            case 162 -> 1;
            case 163 -> 254;
            case 164 -> 105;
            case 165 -> 85;
            case 166 -> 159;
            case 167 -> 179;
            case 168 -> 238;
            case 169 -> 220;
            case 170 -> 7;
            case 171 -> 201;
            case 172 -> 78;
            case 173 -> 242;
            case 174 -> 151;
            case 175 -> 153;
            case 176 -> 182;
            case 177 -> 158;
            case 178 -> 55;
            case 179 -> 77;
            case 180 -> 143;
            case 181 -> 150;
            case 182 -> 108;
            case 183 -> 101;
            case 184 -> 61;
            case 185 -> 154;
            case 186 -> 24;
            case 187 -> 197;
            case 188 -> 80;
            case 189 -> 69;
            case 190 -> 94;
            case 191 -> 180;
            case 192 -> 23;
            case 193 -> 59;
            case 194 -> 134;
            case 195 -> 244;
            case 196 -> 164;
            case 197 -> 98;
            case 198 -> 247;
            case 199 -> 70;
            case 200 -> 195;
            case 201 -> 29;
            case 202 -> 99;
            case 203 -> 54;
            case 204 -> 48;
            case 205 -> 194;
            case 206 -> 199;
            case 207 -> 32;
            case 208 -> 217;
            case 209 -> 215;
            case 210 -> 87;
            case 211 -> 232;
            case 212 -> 0;
            case 213 -> 218;
            case 214 -> 188;
            case 215 -> 216;
            case 216 -> 205;
            case 217 -> 19;
            case 218 -> 234;
            case 219 -> 12;
            case 220 -> 18;
            case 221 -> 91;
            case 222 -> 170;
            case 223 -> 251;
            case 224 -> 62;
            case 225 -> 221;
            case 226 -> 229;
            case 227 -> 149;
            case 228 -> 146;
            case 229 -> 161;
            case 230 -> 72;
            case 231 -> 56;
            case 232 -> 212;
            case 233 -> 117;
            case 234 -> 64;
            case 235 -> 167;
            case 236 -> 68;
            case 237 -> 171;
            case 238 -> 66;
            case 239 -> 145;
            case 240 -> 203;
            case 241 -> 116;
            case 242 -> 57;
            case 243 -> 114;
            case 244 -> 152;
            case 245 -> 16;
            case 246 -> 100;
            case 247 -> 235;
            case 248 -> 241;
            case 249 -> 202;
            case 250 -> 2;
            case 251 -> 120;
            case 252 -> 135;
            case 253 -> 49;
            case 254 -> 45;
            default -> 50;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22634;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static final class Inner_d {
      final GpuTextureView T;
      float S;
      final float w;
      float e;
      final float U;
      final float E;
      final float o;
      final float G;
      final float K;
      final int m;

      Inner_d(GpuTextureView var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
         this.T = var1;
         this.S = var2;
         this.w = var3;
         this.e = var4;
         this.U = var5;
         this.E = var6;
         this.o = var7;
         this.G = var8;
         this.K = var9;
         this.m = var10;
      }
   }

   private static final class e {
      private final NametagsISO885912.g R;
      private final float f;
      private final FontResource m;
      private final FontResource D;
      private final int S;
      private final boolean r;
      private final boolean O;
      private final float v;
      private final List<NametagsISO885912.i> z = new ArrayList<>();
      private boolean G;
      private static final String a;
      private static final long b;

      e(NametagsISO885912.g var1, float var2, FontResource var3, FontResource var4, int var5, boolean var6, boolean var7) {
         this.R = var1;
         this.f = var2;
         this.m = var3;
         this.D = var4;
         this.S = var5;
         this.r = var6;
         this.O = var7;
         this.v = var2 * var3.capHeight / 7.0F;
      }

      NametagsISO885912 build() {
         long var1 = 93925303993019L;
         long var3 = var1 ^ 85987429261067L;
         long var5 = var1 ^ 137787612842270L;
         long var7 = var1 ^ 98023286508586L;
         long var9 = var1 ^ 111813240903576L;
         long var11 = var1 ^ 63409625625659L;
         long var13 = var1 ^ 56103601953364L;
         NametagsISO885912.g var15 = this.R;
         float var16 = 0.0F;
         int var17 = 0;

         while (var17 < var15.J) {
            if (this.P(var17, var5)) {
               float var28 = 8.0F * this.v;
               this.z.add(NametagsISO885912.i.symbol(var15.U[var17], var16, var16 + var28, this.S(var9, var15.q[var17])));
               var16 += var28;
               var17++;
            } else if (this.d(var11, var17)) {
               int var27 = var17 + 1;

               while (var27 < var15.J && this.d(var11, var27) && !this.P(var27, var5)) {
                  var27++;
               }

               var16 = this.V(var17, var3, var27, var16);
               var17 = var27;
            } else {
               class_2583 var18 = var15.q[var17];
               boolean var19 = NametagsISO885912.H(var15.U[var17], var13);
               FontResource var20 = var18.method_10984() ? this.D : this.m;
               int var21 = this.S(var9, var18);
               StringBuilder var22 = new StringBuilder();

               int var23;
               for (var23 = var17; var23 < var15.J && !this.d(var11, var23) && NametagsISO885912.H(var15.U[var23], var13) == var19 && NametagsISO885912.B(var7, var18, var15.q[var23]); var23++) {
                  int var24 = var15.U[var23];
                  var22.appendCodePoint(var19 ? 65 + a.indexOf(var24) : var24);
               }

               float var29 = var19 ? 0.8F : 1.0F;
               String var25 = var22.toString();
               float var26 = var20.measure(var25, this.f * var29, 0.0F);
               this.z.add(NametagsISO885912.i.inter(var20, var25, var16, var16 + var26, var29, var21, var18.method_10965(), var18.method_10986()));
               var16 += var26;
               var17 = var23;
            }
         }

         return new NametagsISO885912(this.f, this.m.capHeight, this.z, var16, this.G);
      }

      private boolean P(int var1, long var2) {
         boolean var4 = false;
         return !this.O && NametagsISO88591.drawn(this.R.q[var1], this.R.U[var1]);
      }

      private boolean d(long var1, int var3) {
         long var4 = var1 ^ 101328254765983L;
         long var6 = var1 ^ 11738539241071L;
         class_2583 var9 = this.R.q[var3];
         int var10 = this.R.U[var3];
         boolean var8 = false;
         int var10000 = ((this.O) ? 1 : 0);
         if (!var8) {
            if (!this.O) {
               var10000 = ((var9.method_10987()) ? 1 : 0);
               if (var8) {
                  return ((var10000) != 0);
               }

               label42:
               if ((var10000 == 0)) {
                  var10000 = ((NametagsISO885912.W(var9.method_27708(), var4)) ? 1 : 0);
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

                           var10000 = ((NametagsISO885912.H(var10, var6)) ? 1 : 0);
                        }

                        if (var10000 != 0) {
                           return false;
                        }

                        var10000 = ((var9.method_10984()) ? 1 : 0);
                     }

                     FontResource var11 = var10000 != 0 ? this.D : this.m;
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

      private int S(long var1, class_2583 var3) {
         class_5251 var5 = var3.method_10973();
         boolean var4 = false;
         NametagsISO885912.e var10000 = this;
         if (!var4) {
            if (this.r && var5 != null) {
               return NametagsHelper_W.readable((int)b | var5.method_27716(), this.S);
            }

            var10000 = this;
         }

         return var10000.S;
      }

      private float V(int var1, long var2, int var4, float var5) {
         long var10001 = var2 ^ 127853612282146L;
         int var6 = (int)((var2 ^ 127853612282146L) >>> 48);
         int var7 = (int)((var2 ^ 127853612282146L) << 16 >>> 48);
         int var8 = (int)(var10001 << 32 >>> 32);
         NametagsISO885912.g var10 = this.R;
         this.G = this.G | C((char)var6, var10, (char)var7, var1, var4, var8);
         NametagsISO885912.q var11 = new NametagsISO885912.q(var10, var1, var4);
         class_327 var12 = class_310.method_1551().field_1772;
         class_11465 var13 = var12.method_71795(var11, 0.0F, 0.0F, -1, false, false, 0);
         boolean var9 = false;
         final NametagsISO885912.m var14 = new NametagsISO885912.m(this.v, this.r ? -1 : this.S);
         var13.method_71801(new class_11464() {
            public void method_71797(class_12238 var1) {
               var14.take(var1);
            }

            public void method_71798(class_11767 var1) {
               var14.take(var1);
            }
         });
         float var15 = var12.method_27527().method_30875(var11) * this.v;
         List var10000 = var14.o;
         if (!var9) {
            boolean var18 = var14.o.isEmpty();
            if (var2 >= 1L) {
               if (var18) {
                  return var5 + var15;
               }

               this.z.add(NametagsISO885912.i.glyphs(var14.o, var5, var5 + var15));
            }

            var10000 = var14.o;
         }

         for (NametagsISO885912.Inner_d var17 : (List<Inner_d>)var10000) {
            var17.S += var5;
            var17.e += var5;
            if (var9) {
               break;
            }
         }

         return var5 + var15;
      }
      private static boolean C(char var0, NametagsISO885912.g var1, char var2, int var3, int var4, int var5) {
         long var6 = (long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var5 << 32 >>> 32;
         int var9 = var3;
         boolean var8 = false;

         boolean var10000;
         label38:
         while (true) {
            if (var9 < var4) {
               var10000 = var1.q[var9].method_10987();
               boolean var10001 = var8;
               if (var2 > 0) {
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

            while (var0 < 0) {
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
         char[] var10001 = "ᵥˑᵡᴥᵛꜩɆ˹Ȣᵯᴫ˃ᴔɐᵪᵐƎʠꝭᴂᴸᵅᵩ\u001dʯᵾ".toCharArray();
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
                  var10006 = 101;
                  break;
               case 1:
                  var10006 = 72;
                  break;
               case 2:
                  var10006 = 101;
                  break;
               case 3:
                  var10006 = 32;
                  break;
               case 4:
                  var10006 = 92;
                  break;
               case 5:
                  var10006 = 25;
                  break;
               default:
                  var10006 = 36;
            }
         } else {
            var15 = var10001;
            var6 = var10003;
            if (var10003 <= var2) {
               String var31 = new String(var10001).intern();
               byte var12 = -1;
               a = var31;
               long var3 = 99467559706413L;
               long var20 = 8705764709897346861L ^ var3;
               byte var13 = -1;
               b = var20;
               break _vf_static;
            }

            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 101;
                  break;
               case 1:
                  var10006 = 72;
                  break;
               case 2:
                  var10006 = 101;
                  break;
               case 3:
                  var10006 = 32;
                  break;
               case 4:
                  var10006 = 92;
                  break;
               case 5:
                  var10006 = 25;
                  break;
               default:
                  var10006 = 36;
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
                     var10006 = 101;
                     break;
                  case 1:
                     var10006 = 72;
                     break;
                  case 2:
                     var10006 = 101;
                     break;
                  case 3:
                     var10006 = 32;
                     break;
                  case 4:
                     var10006 = 92;
                     break;
                  case 5:
                     var10006 = 25;
                     break;
                  default:
                     var10006 = 36;
               }
            } else {
               if (var6 <= var2) {
                  String var30 = new String(var15).intern();
                  byte var10 = -1;
                  a = var30;
                  long var0 = 99467559706413L;
                  long var19 = 8705764709897346861L ^ var0;
                  byte var11 = -1;
                  b = var19;
                  break _vf_static;
               }

               var23 = var15;
               var10004 = var2;
               var10005 = var15[var2];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 101;
                     break;
                  case 1:
                     var10006 = 72;
                     break;
                  case 2:
                     var10006 = 101;
                     break;
                  case 3:
                     var10006 = 32;
                     break;
                  case 4:
                     var10006 = 92;
                     break;
                  case 5:
                     var10006 = 25;
                     break;
                  default:
                     var10006 = 36;
               }
            }
         }
      
         }
      }
   }

   private static final class g implements class_5224 {
      int[] U;
      class_2583[] q;
      int J;
      private static final long[] a;
      private static final Integer[] b;

      private g(int var1, int var2, char var3) {
         super();

         long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;

         this.U = new int[a(1689, 5452349951146202274L ^ var4)];
         this.q = new class_2583[a(26946, 4087421255029390200L ^ var4)];
      }

      public boolean accept(int var1, class_2583 var2, int var3) {
         if (!Character.isISOControl(var3) && Character.getType(var3) != 16) {
            if (this.J == this.U.length) {
               this.U = Arrays.copyOf(this.U, this.J * 2);
               this.q = Arrays.copyOf(this.q, this.J * 2);
            }

            this.U[this.J] = var3;
            this.q[this.J++] = var2;
            return true;
         } else {
            return true;
         }
      }

      static {
         long var0 = 11213673008631L;
         long[] var6 = new long[2];
         int var3 = 0;
         String var4 = "I4ÄbÓwÄA;\u0004þ¡ï/«\u009b";
         int var5 = "I4ÄbÓwÄA;\u0004þ¡ï/«\u009b".length();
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
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 8404;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }

   private static final class i {
      @Nullable
      final FontResource m;
      final String Q;
      final float K;
      final float A;
      final int t;
      final boolean i;
      final boolean D;
      @Nullable
      final List<NametagsISO885912.Inner_d> U;
      final int E;
      final float M;

      private i(@Nullable FontResource var1, String var2, float var3, float var4, float var5, int var6, boolean var7, boolean var8, @Nullable List<NametagsISO885912.Inner_d> var9, int var10) {
         this.m = var1;
         this.Q = var2;
         this.K = var3;
         this.M = var4;
         this.A = var5;
         this.t = var6;
         this.i = var7;
         this.D = var8;
         this.U = var9;
         this.E = var10;
      }

      static NametagsISO885912.i inter(FontResource var0, String var1, float var2, float var3, float var4, int var5, boolean var6, boolean var7) {
         return new NametagsISO885912.i(var0, var1, var2, var3, var4, var5, var6, var7, null, 0);
      }

      static NametagsISO885912.i glyphs(List<NametagsISO885912.Inner_d> var0, float var1, float var2) {
         return new NametagsISO885912.i(null, "", var1, var2, 1.0F, var0.isEmpty() ? -1 : ((NametagsISO885912.Inner_d)var0.getFirst()).m, false, false, var0, 0);
      }

      static NametagsISO885912.i symbol(int var0, float var1, float var2, int var3) {
         return new NametagsISO885912.i(null, "", var1, var2, 1.0F, var3, false, false, null, var0);
      }
   }

   private static final class m implements class_4588 {
      final List<NametagsISO885912.Inner_d> o = new ArrayList<>();
      private final float K;
      private final int z;
      private final float[] g = new float[4];
      private final float[] Z = new float[4];
      private final float[] p = new float[4];
      private final float[] C = new float[4];
      private final int[] t = new int[4];
      private int q;
      @Nullable
      private GpuTextureView E;

      m(float var1, int var2) {
         this.K = var1;
         this.z = var2;
      }

      void take(class_11767 var1) {
         long var2 = 44080654711038L;
         long var10001 = var2 ^ 67735835002053L;
         int var4 = (int)((var2 ^ 67735835002053L) >>> 32);
         int var5 = (int)((var2 ^ 67735835002053L) << 32 >>> 56);
         int var6 = (int)(var10001 << 40 >>> 40);
         this.E = var1.comp_4629();
         this.q = 0;
         var1.method_73403(NametagsISO885912.v, this, 15728880, false);
         this.T(var4, (byte)var5, var6);
         this.E = null;
      }

      private void T(int var1, byte var2, int var3) {
         float var17 = 0.0F;
         NametagsISO885912.m var10000;
         byte var10001;
         label65: {
            label64: {
               long var4 = (long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40;
               boolean var6 = false;
               if (this.q == 4) {
                  var10000 = this;
                  var10001 = 0;
                  if (var2 >= 0) {
                     break label65;
                  }

                  if (false) {
                     break label64;
                  }

                  if (this.E != null) {
                     int var7 = 0;
                     int var8 = 0;
                     int var9 = 1;

                     while (true) {
                        if (var9 < 4) {
                           var10000 = this;
                        } else {
                           var10000 = this;
                           if (var1 >= 0) {
                              var17 = Math.min(Math.min(this.g[0], this.g[1]), Math.min(this.g[2], this.g[3]));
                              break;
                           }
                        }

                        var17 = var10000.g[var9];
                        if (var3 < 0) {
                           break;
                        }

                        float[] var19 = this.Z;
                        int var10002 = 0;
                        if (var3 >= 0) {
                           if (true) {
                              var17 += this.Z[var9];
                              NametagsISO885912.m var20 = this;
                              if (var1 > 0) {
                                 if (var17 < this.g[var7] + this.Z[var7]) {
                                    var7 = var9;
                                 }

                                 var17 = this.g[var9] + this.Z[var9];
                                 var20 = this;
                              }

                              var19 = var20.g;
                           }

                           var10002 = var8;
                        }

                        if (var17 > var19[var10002] + this.Z[var8]) {
                           var8 = var9;
                        }

                        var9++;
                     }

                     float var15 = var17;
                     float var10 = Math.max(Math.max(this.g[0], this.g[1]), Math.max(this.g[2], this.g[3]));
                     float var11 = Math.min(Math.min(this.Z[0], this.Z[1]), Math.min(this.Z[2], this.Z[3]));
                     float var12 = Math.max(Math.max(this.Z[0], this.Z[1]), Math.max(this.Z[2], this.Z[3]));
                     int var13 = this.t[var7];
                     int var18 = this.z;
                     if (var2 <= 0) {
                        var18 = this.z == -1 ? NametagsHelper_W.readable(var13, dev.purxiy.ui.theme.ThemePalette.TEXT) : GfxHelper_L.withAlpha(this.z, (float)GfxHelper_L.alpha(var13) / 255.0F);
                     }

                     int var14 = var18;
                     this.o
                        .add(
                           new NametagsISO885912.Inner_d(
                              this.E,
                              var15 * this.K,
                              (var11 - 7.0F) * this.K,
                              var10 * this.K,
                              (var12 - 7.0F) * this.K,
                              this.p[var7],
                              this.C[var7],
                              this.p[var8],
                              this.C[var8],
                              var14
                           )
                        );
                  }
               }

               var10000 = this;
            }

            var10001 = 0;
         }

         var10000.q = var10001;
      }

      public class_4588 method_22912(float var1, float var2, float var3) {
         long var4 = 102636573159906L;
         long var10001 = var4 ^ 80081172712921L;
         int var6 = (int)((var4 ^ 80081172712921L) >>> 32);
         int var7 = (int)((var4 ^ 80081172712921L) << 32 >>> 56);
         int var8 = (int)(var10001 << 40 >>> 40);
         if (this.q == 4) {
            this.T(var6, (byte)var7, var8);
         }

         this.g[this.q] = var1;
         this.Z[this.q] = var2;
         this.t[this.q] = -1;
         this.q++;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this.method_39415(GfxHelper_L.argb(var4, var1, var2, var3));
      }

      public class_4588 method_39415(int var1) {
         if (this.q > 0) {
            this.t[this.q - 1] = var1;
         }

         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         if (this.q > 0) {
            this.p[this.q - 1] = var1;
            this.C[this.q - 1] = var2;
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

   private static record q(NametagsISO885912.g R, int a, int m) implements class_5481, dev.purxiy.loader.fabric.bridge.MixinListener_F.u {
      public boolean accept(class_5224 var1) {
         for (int var2 = this.a; var2 < this.m; var2++) {
            if (!var1.accept(var2 - this.a, this.R.q[var2], this.R.U[var2])) {
               return false;
            }
         }

         return true;
      }

      public NametagsISO885912.g letters() {
         return this.R;
      }

      public int from() {
         return this.a;
      }

      public int to() {
         return this.m;
      }
   }
}
