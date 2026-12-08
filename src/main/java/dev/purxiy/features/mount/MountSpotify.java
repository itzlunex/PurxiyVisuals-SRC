package dev.purxiy.features.mount;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.MemoryCacheImageInputStream;
import net.minecraft.class_12137;
import net.minecraft.class_156;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_156.class_158;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class MountSpotify {
   public static final float q = 400.0F;
   private static final float T = 3.1F;
   private static final float H = 96.0F;
   private static final float i = 14.0F;
   private static final float d = 12.0F;
   private static final long D;
   private static final DateTimeFormatter c;
   private static final MountISO885915 p;
   private static MountSpotify.Inner_e v;
   private static MountSpotify.Inner_e u;
   private static float k;
   private static long a;
   private static long w;
   private static dev.purxiy.gfx.texture.TextureTexture V;
   private static dev.purxiy.gfx.texture.TextureTexture j;
   private static GpuTexture r;
   private static GpuTexture C;
   private static GpuTextureView E;
   private static GpuTextureView s;
   private static ByteBuffer b;
   private static ByteBuffer L;
   private static long P;
   private static double G;
   private static double N;
   private static int z;
   private static BufferedImage m;
   private static long g;
   private static byte[] x;
   private static CompletableFuture<BufferedImage> W;
   private static CompletableFuture<MountISO885915.i> I;
   private static boolean J;
   private static boolean U;
   private static final Matrix4f n;
   private static final Matrix4f S;
   private static float B;
   private static float h;
   private static boolean F;
   private static final String[] e;
   private static final String[] f;
   private static final long[] l;
   private static final Integer[] o;
   private static final long[] t;
   private static final Long[] y;

   private MountSpotify() {
   }

   public static void boot() {
      F = true;
      v = u = MountSpotify.Inner_e.Z;
      k = 1.0F;
   }

   private static float S(int var0, short var1, int var2) {
      boolean var5 = false;
      long var10000 = a;
      long var10001 = 0L;
      if (var0 > 0) {
         if (a == 0L) {
            return 99.0F;
         }

         var10000 = System.nanoTime();
         var10001 = a;
      }

      return (float)(var10000 - var10001) / 1.0E9F;
   }

   public static void hover(float[] var0) {
      B = var0 == null ? -1.0F : -1.0F;
      h = var0 == null ? -1.0F : -1.0F;
   }

   public static void render(Matrix4f var0, Matrix4f var1, Matrix4f var2) {
      long var3 = 56959504246228L;
      long var5 = var3 ^ 14642662161836L;
      long var7 = var3 ^ 18706405647103L;
      long var9 = var3 ^ 78483118048534L;
      long var11 = var3 ^ 63908245509816L;
      long var10001 = var3 ^ 102070320777573L;
      int var13 = (int)((var3 ^ 102070320777573L) >>> 32);
      int var14 = (int)((var3 ^ 102070320777573L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      var10001 = var3 ^ 13410254126910L;
      int var16 = (int)((var3 ^ 13410254126910L) >>> 32);
      int var17 = (int)((var3 ^ 13410254126910L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      int var19 = (int)((var3 ^ 50057826401186L) >>> 48);
      long var20 = (var3 ^ 50057826401186L) << 16 >>> 16;
      long var22 = var3 ^ 130142809396834L;
      int var24 = (int)((var3 ^ 31105301492503L) >>> 32);
      int var25 = (int)((var3 ^ 31105301492503L) << 32 >>> 32);
      long var26 = var3 ^ 108246981210937L;
      class_310 var32 = class_310.method_1551();
      MountVehicles.w var33 = dev.purxiy.features.mount.MountSounds2.spec();
      MountVehicles.Inner_d var34 = var33.screen();
      if (var34 != null
         && dev.purxiy.features.mount.MountPipeline.cockpitActive()
         && !(dev.purxiy.features.mount.MountSounds2.boarding(dev.purxiy.features.mount.MountPipeline.partialTick()) < 0.6F)) {
         float var35 = var34.width() / var34.height();
         float var36 = 400.0F * var35;
         Vector3f var37 = var34.right();
         Vector3f var38 = var34.down();
         Vector3f var39 = var34.normal();
         Vector3f var40 = var34.topLeft();
         float var41 = var34.width() / var36;
         float var42 = var34.height() / 400.0F;
         S.set(var2)
            .mul(
               new Matrix4f(
                  var37.x * var41,
                  var37.y * var41,
                  var37.z * var41,
                  0.0F,
                  var38.x * var42,
                  var38.y * var42,
                  var38.z * var42,
                  0.0F,
                  var39.x,
                  var39.y,
                  var39.z,
                  0.0F,
                  var40.x + var39.x * 0.002F,
                  var40.y + var39.y * 0.002F,
                  var40.z + var39.z * 0.002F,
                  1.0F
               )
            );
         n.set(var1).mul(var0).mul(S);
         float var43 = D(n, var36, var26, var32.method_1522().field_1482, var32.method_1522().field_1481);
         if (!(var43 <= 0.0F)) {
            long var44 = System.nanoTime();
            if (F) {
               F = false;
               a = var44;
            }

            float var46 = w == 0L ? 0.0F : Math.min(0.1F, (float)(var44 - w) / 1.0E9F);
            w = var44;
            k = Math.min(1.0F, k + var46 / 0.28F);
            MountWindows var47 = MountWindows.get();
            var47.keepAlive(false);
            MountISO885916 var48 = a(var11);
            C(var48, var47.artwork(), var5);
            if (v == MountSpotify.Inner_e.Z || v == MountSpotify.Inner_e.W) {
               W(var22, var32, var44);
            }

            m(var13, var14, var15);
            dev.purxiy.gfx.GfxAlphaDepth var49 = dev.purxiy.gfx.GfxPurxiyHUD.get().beginSheet(n, var36, 400.0F, var43, var1, 0.0F);
            if (var33.kind() != MountVehicles.k.M) {
               float var28 = var33.kind() == MountVehicles.k.b ? 0.05F : 0.13F;
               B(var9, var49, var36, var34, var28);
            }

            var49.pushClip(0.0F, 0.0F, var36, 400.0F, 24.0F);
            float var50 = S(var16, (short)var17, var18);
            q(var49, var36, var33, var50, var24, var25);
            if (var50 < 3.1F) {
               L(var49, var36, var33, var50, var7);
               if (var50 > 2.5F) {
                  var49.pushAlpha((var50 - 2.5F) / 0.6F);
                  m((char)var19, var49, var36, var33, var48, var20, var47, var44, var50);
                  var49.popAlpha();
               }
            } else {
               m((char)var19, var49, var36, var33, var48, var20, var47, var44, var50);
            }

            var49.popClip();
            var49.roundRectOutlineGradient(0.5F, 0.5F, var36 - 1.0F, 399.0F, 24.0F, 1.4F, 90.0F, 1090519039, 285212671);
            dev.purxiy.gfx.GfxPurxiyHUD.get().flushSheet();
         }
      }
   }

   private static void B(long var0, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, MountVehicles.Inner_d var4, float var5) {
      float var6 = 400.0F / var4.height();
      float var7 = var3 / 2.0F;
      float var8 = 0.013F * var6;
      float var9 = var5 * var6;
      float var10001 = var7 - var8 / 2.0F;
      float var10002 = 400.0F - 0.03F * var6;
      float var10004 = var9 + 0.03F * var6;
      float var10005 = var8 / 2.0F;
      short var10007 = 22550;
      long var10008 = 2176473256544650944L ^ var0;
      short var15 = 14487;
      long var10009 = 4861711325493929588L ^ var0;
      var2.roundRectGradient(var10001, var10002, var8, var10004, var10005, 0.0F, -13882317, -16053490);
      var10001 = var7 - 0.05F * var6;
      var10002 = 400.0F - 0.012F * var6;
      float var10003 = 0.1F * var6;
      var10004 = 0.02F * var6;
      var10005 = 0.009F * var6;
      var10007 = 22509;
      var10008 = 8879066878924835126L ^ var0;
      short var17 = 17086;
      var10009 = 135293267239885894L ^ var0;
      var2.roundRectGradient(var10001, var10002, var10003, var10004, var10005, 90.0F, -14935007, -16053490);
   }

   private static float D(Matrix4f var0, float var1, long var2, int var4, int var5) {
      Vector4f var7 = var0.transform(new Vector4f(var1 / 2.0F, 160.0F, 0.0F, 1.0F));
      boolean var6 = false;
      Vector4f var8 = var0.transform(new Vector4f(var1 / 2.0F, 240.0F, 0.0F, 1.0F));
      float var10000 = var7.w;
      if (!var6) {
         label24:
         if (!(var7.w <= 0.01F)) {
            var10000 = var8.w;
            if (!var6) {
               float var10001 = 0.01F;
               if (var2 > 1L) {
                  if (var8.w <= 0.01F) {
                     break label24;
                  }

                  var10000 = (var7.x / var7.w - var8.x / var8.w) * (float)var4;
                  var10001 = 0.5F;
               }

               var10000 *= var10001;
            }

            float var9 = var10000;
            float var10 = (var7.y / var7.w - var8.y / var8.w) * (float)var5 * 0.5F;
            return Math.max(0.25F, (float)Math.hypot((double)var9, (double)var10) / 80.0F);
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   private static void q(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, MountVehicles.w var2, float var3, int var4, int var5) {
      long var6 = (long)var4 << 32 | (long)var5 << 32 >>> 32;
      var0.roundRectGradient(
         0.0F,
         0.0F,
         var1,
         400.0F,
         0.0F,
         135.0F,
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(26182, 1862380978202644121L ^ var6)),
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(29549, 8808936557014424480L ^ var6))
      );
      float var8 = (float)Math.sin((double)(var3 * 0.22F));
      var0.glowCircle(
         var1 * 0.72F + var8 * 40.0F, 376.0F, var1 * 0.22F, 190.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(17691, 4812888000833138131L ^ var6)), 0.42F)
      );
      var0.glowCircle(
         var1 * 0.18F - var8 * 30.0F, 32.0F, var1 * 0.18F, 160.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(15528, 4729788735212049476L ^ var6)), 0.26F)
      );
      var0.glowCircle(var1 * 0.96F, 48.0F, var1 * 0.12F, 120.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(4079, 1109627216140691208L ^ var6), 0.16F));
   }

   private static float J(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   private static void t(long var0) {
      boolean var2 = false;
      if (V == null) {
         try {
            V = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/mark.png");
            j = dev.purxiy.gfx.texture.TextureTexture.load("textures/brand/wordmark.png");
         } catch (RuntimeException var4) {
         }
      }
   }

   private static void L(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, MountVehicles.w var2, float var3, long var4) {
      boolean var8;
      float var11;
      float var12;
      label47: {
         long var6 = var4 ^ 48025543104158L;
         t(var6);
         float var9 = J(var3 / 0.45F);
         float var10 = 1.0F - Math.clamp((var3 - 2.55F) / 0.55F, 0.0F, 1.0F);
         var8 = false;
         var0.pushAlpha(var9 * var10);
         var11 = var1 / 2.0F;
         var12 = 170.0F;
         float var13 = J((var3 - 0.15F) / 0.8F);
         float var14 = 118.0F * (0.84F + 0.16F * var13);
         float var15 = 0.5F + 0.5F * (float)Math.sin((double)(var3 * 3.4F));
         dev.purxiy.gfx.GfxAlphaDepth var10000 = var0;
         if (!var8) {
            float var10001 = var11;
            if (var4 > 1L) {
               var0.glowCircle(var11, var12, 56.0F + var15 * 6.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.MAGENTA), 0.34F * var13));
               if (V == null) {
                  break label47;
               }

               var10000 = var0;
               var10001 = var13;
            }

            var10000.pushAlpha(var10001);
            var0.image(V, var11 - var14 / 2.0F, var12 - var14 / 2.0F, var14, var14);
            var10000 = var0;
         }

         var10000.popAlpha();
      }

      float var23;
      label39: {
         float var25;
         label38: {
            float var16 = J((var3 - 0.75F) / 0.6F);
            if (j != null) {
               var23 = var16;
               if (var8) {
                  break label39;
               }

               var25 = 0.0F;
               if (var4 < 0L) {
                  break label38;
               }

               if (var16 > 0.0F) {
                  float var17 = 30.0F;
                  float var18 = var17 * j.aspect();
                  var0.pushAlpha(var16);
                  var0.image(j, var11 - var18 / 2.0F, var12 + 74.0F + (1.0F - var16) * 10.0F, var18, var17);
                  var0.popAlpha();
               }
            }

            var23 = (var3 - 1.0F) / 1.5F;
            var25 = 0.0F;
         }

         var23 = Math.clamp(var23, var25, 1.0F);
      }

      float var21 = var23;
      float var22 = Math.min(280.0F, var1 * 0.36F);
      float var19 = 346.0F;
      float var26 = var11 - var22 / 2.0F;
      short var10006 = 24602;
      long var10007 = 23555938250610987L ^ var4;
      var0.roundRect(var26, var19, var22, 5.0F, 2.5F, 620756991);
      var23 = var21;
      if (!var8) {
         var26 = 0.0F;
         if (var4 > 1L) {
            if (var21 > 0.0F) {
               var0.roundRectGradient(
                  var11 - var22 / 2.0F,
                  var19,
                  Math.max(5.0F, var22 * J(var21)),
                  5.0F,
                  2.5F,
                  0.0F,
                  dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.VIOLET),
                  dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.PINK)
               );
            }

            var23 = var3 - 1.25F;
            var26 = 0.6F;
         }

         var23 = J(var23 / var26);
      }

      float var20 = var23;
      var0.pushAlpha(var20);
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         var2.name(),
         var11,
         var19 - 26.0F,
         26.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, 0.92F),
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      var0.popAlpha();
      var0.popAlpha();
   }

   private static void m(char var0, dev.purxiy.gfx.GfxAlphaDepth var1, float var2, MountVehicles.w var3, MountISO885916 var4, long var5, MountWindows var7, long var8, float var10) {
      long var11 = (long)var0 << 48 | var5 << 16 >>> 16;
      long var13 = var11 ^ 119558640322664L;
      long var10001 = var11 ^ 119836525899401L;
      int var15 = (int)((var11 ^ 119836525899401L) >>> 32);
      int var16 = (int)((var11 ^ 119836525899401L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      long var18 = var11 ^ 70001011294915L;
      long var20 = var11 ^ 43979383448789L;
      long var22 = var11 ^ 8533698423578L;
      long var24 = var11 ^ 51905859071953L;
      long var26 = var11 ^ 90338084045236L;
      long var28 = var11 ^ 21983200410151L;
      boolean var30 = false;
      boolean var31 = var2 < 640.0F;
      float var32 = var31 ? 0.0F : 96.0F;
      float var33 = var32 + (var31 ? 14.0F : 0.0F);
      float var34 = 14.0F;
      float var35 = var2 - var33 - 14.0F;
      float var36 = 372.0F;
      float var37 = J((var10 - 2.75F) / 0.55F);
      MountSpotify.Inner_c var38 = MountSpotify.Inner_c.of(var4, var7, var8, m);
      if (!var31) {
         W(var1, 11.2F, 14.0F, 80.6F, var36, 26.0F, var20);
      }

      if (var31) {
         W(var1, var33, var34, var35, var36, 22.0F, var20);
         K(var1, var33, var34, var35, var36, var18, var3, var38);
      } else {
         MountSpotify.Inner_e var39 = v;
         MountSpotify.Inner_q[] var40 = k(var26, var39, var33, var34, var35, var36);
         MountSpotify.Inner_q[] var41 = var40;
         int var42 = var40.length;
         int var43 = 0;

         while (true) {
            if (var43 < var42) {
               MountSpotify.Inner_q var44 = var41[var43];
               if (var5 < 0L) {
                  break;
               }

               W(var1, var44.q, var44.H + (1.0F - var37) * 18.0F, var44.i, var44.f, 22.0F, var20);
               var43++;
               if (true) {
                  continue;
               }
            }

            if (var0 >= 0) {
               x(var1, var3, var13);
               var1.pushAlpha(k);
            }
            break;
         }

         dev.purxiy.gfx.GfxAlphaDepth var47;
         label69: {
            label68: {
               label67: {
                  label66: {
                     int var10000 = 0;
                     float var45 = (1.0F - J(k)) * 10.0F;
                     if (var0 >= 0) {
                        var1.push();
                        if (false) {
                           break label67;
                        }

                        var47 = var1;
                        if (var5 <= 0L) {
                           break label66;
                        }

                        var1.translate(0.0F, var45 + (1.0F - var37) * 18.0F);
                        var10000 = var39.ordinal();
                     }

                     switch (var10000) {
                        case 1:
                           var47 = var1;
                           if (var5 < 1L) {
                              break label69;
                           }

                           T(var1, var15, var16, var40[0], true, var17);
                           break label68;
                        case 2:
                           var47 = var1;
                           if (var5 <= 1L) {
                              break label69;
                           }

                           L(var1, var40[0], var28, var38, true);
                           break label68;
                        case 3:
                           var47 = var1;
                           if (var0 < 0) {
                              break label69;
                           }

                           V(var1, var40[0], var24, var40[1], var3);
                           break label68;
                        default:
                           T(var1, var15, var16, var40[0], false, var17);
                           var47 = var1;
                     }
                  }

                  L(var47, var40[1], var28, var38, false);
               }

               w(var1, var40[2], var3, var22);
            }

            var1.pop();
            var47 = var1;
         }

         var47.popAlpha();
      }
   }

   private static MountSpotify.Inner_q[] k(long var0, MountSpotify.Inner_e var2, float var3, float var4, float var5, float var6) {
      boolean var7 = false;
      switch (var2) {
         case W:
         case V:
            return new MountSpotify.Inner_q[]{new MountSpotify.Inner_q(var3, var4, var5, var6)};
         case q:
            float var11 = var5 * 0.62F;
            return new MountSpotify.Inner_q[]{new MountSpotify.Inner_q(var3, var4, var11, var6), new MountSpotify.Inner_q(var3 + var11 + 12.0F, var4, var5 - var11 - 12.0F, var6)};
         default:
            float var8 = var5 * 0.54F;
            float var9 = var5 - var8 - 12.0F;
            float var10 = var6 * 0.62F;
            return new MountSpotify.Inner_q[]{
               new MountSpotify.Inner_q(var3, var4, var8, var6),
               new MountSpotify.Inner_q(var3 + var8 + 12.0F, var4, var9, var10),
               new MountSpotify.Inner_q(var3 + var8 + 12.0F, var4 + var10 + 12.0F, var9, var6 - var10 - 12.0F)
            };
      }
   }

   private static void W(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, long var6) {
      var0.glass(var1, var2, var3, var4, var5, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(22464, 5855153675256714082L ^ var6)), 0.46F), 1.0F, 1.3F, 0.012F);
      var0.roundRectCorners(var1, var2, var3, var4, var5, a(26747, 7716207739774725338L ^ var6), a(18820, 7457944994408615221L ^ var6), 0, 0);
      var0.roundRectOutlineGradient(var1, var2, var3, var4, var5, 1.2F, 90.0F, a(6224, 8711345513230408928L ^ var6), a(13897, 7165663874560635630L ^ var6));
   }

   private static void x(dev.purxiy.gfx.GfxAlphaDepth var0, MountVehicles.w var1, long var2) {
      long var4 = var2 ^ 54665840943237L;
      long var6 = var2 ^ 1558349435010L;
      float var9 = 51.5F;
      byte var8 = 0;
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, LocalTime.now().format(c), var9, 48.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      String[] var10 = new String[]{
         a(-4718520 - -((char)-1710), 4718520 - (char)-19122, (int)var2),
         a(-4718520 - -((char)-1718), -4718520 - -((char)-3395), (int)var2),
         a(-4718520 - -((char)-1729), 4718520 - (char)-12580, (int)var2),
         a(-4718520 - -((char)-1708), 4718520 - (char)-1782, (int)var2)
      };
      MountSpotify.Inner_e[] var11 = MountSpotify.Inner_e.values();
      int var12 = 0;

      while (var12 < 4) {
         float var13;
         int var14;
         byte var15;
         dev.purxiy.gfx.GfxAlphaDepth var16;
         label54: {
            label53: {
               var13 = i(var6, var12);
               var14 = v == var11[var12] ? 1 : 0;
               var15 = ((L(var12, var4)) ? (byte)1 : (byte)0);
               int var10000 = var14;
               if (var8 == 0) {
                  if (var14 != 0) {
                     var16 = var0;
                     if (var2 <= 0L) {
                        break label54;
                     }

                     var0.glowCircle(var9, var13, 22.0F, 26.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.MAGENTA), 0.28F));
                     var0.roundRectGradient(
                        var9 - 28.0F,
                        var13 - 28.0F,
                        56.0F,
                        56.0F,
                        18.0F,
                        135.0F,
                        dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.INDIGO),
                        dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.MAGENTA)
                     );
                     if (var8 == 0) {
                        break label53;
                     }
                  }

                  var10000 = var15;
               }

               if (var10000 != 0) {
                  var0.roundRect(var9 - 28.0F, var13 - 28.0F, 56.0F, 56.0F, 18.0F, a(18756, 3383444735376859463L ^ var2));
               }
            }

            var16 = var0;
         }

         int var17;
         String var10001;
         label62: {
            var10001 = var10[var12];
            var17 = var14;
            int var10006 = var8;
            if (var2 > 1L) {
               if (var8 == 0) {
                  if (var14 != 0) {
                     var17 = -1;
                     break label62;
                  }

                  var17 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
               }

               var10006 = dev.purxiy.ui.theme.ThemePalette.TEXT;
            }

            var17 = dev.purxiy.gfx.GfxHelper_L.lerp(var17, var10006, var15 != 0 ? 1.0F : 0.0F);
         }

         var16.icon(var10001, var9, var13, 30.0F, var17);
         var12++;
         if (var8 != 0) {
            break;
         }
      }
   }

   private static float i(long var0, int var2) {
      short var10000 = 21569;
      long var10001 = 1550356534963301594L ^ var0;
      short var10002 = 11318;
      long var10003 = 7092901295069631622L ^ var0;
      return (float)(104 + var2 * 72);
   }

   private static boolean L(int var0, long var1) {
      boolean var7;
      float var10000;
      float var10001;
      label42: {
         long var3 = var1 ^ 73698311917074L;
         long var5 = var1 ^ 53726666207239L;
         float var8 = h * 400.0F;
         float var9 = B;
         var7 = false;
         var10000 = B;
         if (!var7) {
            var10001 = 0.0F;
            if (var1 >= 0L) {
               if (!(B >= 0.0F)) {
                  return false;
               }

               var10000 = B;
               var10001 = y(var3);
            }

            if (var7) {
               break label42;
            }

            var10000 *= var10001;
         }

         var10001 = 96.0F;
         if (var1 >= 1L) {
            if (!(var10000 < 96.0F)) {
               return false;
            }

            var10000 = var8;
            var10001 = i(var5, var0);
         }

         var10000 = Math.abs(var10000 - var10001);
         var10001 = 34.0F;
      }

      float var12;
      int var10 = (var12 = var10000 - var10001) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (var7) {
         return var10 != 0;
      } else {
         return (var10 < 0 );
      }
   }

   private static float y(long var0) {
      MountVehicles.Inner_d var2 = dev.purxiy.features.mount.MountSounds2.spec().screen();
      return var2 == null ? 960.0F : 400.0F * var2.width() / var2.height();
   }

   private static void T(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, int var2, MountSpotify.Inner_q var3, boolean var4, int var5) {
      dev.purxiy.gfx.font.FontResource var39 = null;
      dev.purxiy.gfx.GfxAlphaDepth var32 = null;
      String var35 = null;
      int var36 = 0;
      long var6;
      long var8;
      boolean var10;
      float var12;
      float var13;
      float var14;
      float var15;
      float var10000;
      float var10001;
      label113: {
         label112: {
            var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
            var8 = var6 ^ 80773853028337L;
            float var11 = 6.0F;
            var12 = var3.q + var11;
            var10 = false;
            var13 = var3.H + var11;
            var14 = var3.i - var11 * 2.0F;
            var15 = var3.f - var11 * 2.0F;
            if (E != null) {
               var10000 = var14;
               var10001 = 160.0F;
               if (var1 < 0) {
                  break label113;
               }

               float var16 = Math.max(var14 / 160.0F, var15 / 112.0F);
               float var17 = var14 / var16 / 160.0F;
               float var18 = var15 / var16 / 112.0F;
               float var19 = 0.5F + (float)G / 160.0F;
               float var20 = 0.5F + (float)N / 112.0F;
               class_12137 var21 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               var0.image(
                  E,
                  var21,
                  false,
                  var12,
                  var13,
                  var14,
                  var15,
                  var19 - var17 / 2.0F,
                  var20 - var18 / 2.0F,
                  var19 + var17 / 2.0F,
                  var20 + var18 / 2.0F,
                  17.0F,
                  -1
               );
               if (!var10) {
                  break label112;
               }
            }

            var0.roundRect(var12, var13, var14, var15, 17.0F, a(3645, 3379391262406607047L ^ var6));
         }

         var0.roundRectCorners(
            var12,
            var13,
            var14,
            var15,
            17.0F,
            a(22218, 1120283071098148917L ^ var6),
            a(8400, 1949566191046241794L ^ var6),
            a(5655, 770909799608129736L ^ var6),
            a(12990, 8138511403373280363L ^ var6)
         );
         var10000 = var12;
         var10001 = var14 / 2.0F;
      }

      class_310 var28;
      String var40;
      label104: {
         float var25 = var10000 + var10001;
         float var26 = var13 + var15 / 2.0F;
         float var27 = dev.purxiy.features.mount.MountSounds2.yaw(dev.purxiy.features.mount.MountPipeline.partialTick());
         var0.glowCircle(var25, var26, 14.0F, 30.0F, a(19779, 5187829291033904049L ^ var6));
         var0.circle(var25, var26, 15.0F, -1);
         var0.circle(var25, var26, 12.5F, a(634, 7188513545309818022L ^ var6));
         D(var0, var25, var26, 8.5F, var27 + 180.0F);
         var28 = class_310.method_1551();
         class_243 var29 = dev.purxiy.features.mount.MountSounds2.renderPosition(1.0F);
         dev.purxiy.gfx.GfxAlphaDepth var31 = var0;
         var10001 = var12 + 12.0F;
         float var10002 = var13 + var15 - 52.0F;
         long var10003 = var8;
         if (var1 >= 0) {
            m(var0, var10001, var8, var10002, 186.0F, 40.0F, 14.0F);
            var32 = var0;
            var39 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
            var40 = Math.round(var29.field_1352) + a(-2004977790 - -((char)-22541), -2004977790 - -((char)-20611), (int)var6) + Math.round(var29.field_1350);
            if (var10) {
               break label104;
            }

            var0.text(var39, var40, var12 + 12.0F + 93.0F, var13 + var15 - 32.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
            var31 = var0;
            var10001 = var12 + var14 - 54.0F;
            var10002 = var13 + 12.0F;
            var10003 = var8;
         }

         m(var31, var10001, var10003, var10002, 42.0F, 42.0F, 21.0F);
         var32 = var0;
         var39 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
         var40 = dev.purxiy.core.i18n.I18n.russian() ? "С" : "N";
      }

      label117: {
         var32.text(var39, var40, var12 + var14 - 33.0F, var13 + 33.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         boolean var33 = var10;
         if (var5 > 0) {
            if (var10) {
               break label117;
            }

            var33 = var4;
         }

         if (!var33) {
            return;
         }

         m(var0, var12 + var14 - 62.0F, var8, var13 + var15 / 2.0F - 62.0F, 50.0F, 124.0F, 18.0F);
         var0.icon(
            a(-2004977790 - -((char)-22561), 2004977790 - (char)-17996, (int)var6),
            var12 + var14 - 37.0F,
            var13 + var15 / 2.0F - 30.0F,
            26.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT
         );
         var0.roundRect(var12 + var14 - 54.0F, var13 + var15 / 2.0F - 1.0F, 34.0F, 1.5F, 0.7F, a(17549, 2362664663220505211L ^ var6));
         var0.icon(
            a(-2004977790 - -((char)-22546), -2004977790 - -((char)-19569), (int)var6),
            var12 + var14 - 37.0F,
            var13 + var15 / 2.0F + 30.0F,
            26.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT
         );
      }

      label88: {
         class_310 var34 = var28;
         if (!var10) {
            if (var28.field_1687 == null) {
               var35 = "";
               break label88;
            }

            var34 = var28;
         }

         var35 = var34.field_1687.method_27983().method_29177().method_12832();
      }

      String var30;
      var30 = var35;
      byte var24 = -1;
      var36 = var30.hashCode();
      label58:
      if (!var10) {
         label119: {
            label79: {
               label120: {
                  switch (var36) {
                     case -1350117363:
                        break label120;
                     case -745159874:
                        var36 = ((var30.equals(a(-2004977790 - -((char)-22592), -2004977790 - -((char)-2662), (int)var6))) ? 1 : 0);
                        if (var10) {
                           break label58;
                        }

                        if (var36 == 0) {
                           break label119;
                        }

                        var36 = 0;
                        if (var1 < 0) {
                           break;
                        }

                        var24 = 0;
                        if (!var10) {
                           break label119;
                        }
                     case 1272296422:
                        var36 = ((var30.equals(a(-2004977790 - -((char)-22587), 2004977790 - (char)-14294, (int)var6))) ? 1 : 0);
                        break;
                     default:
                        break label119;
                  }

                  if (var10) {
                     break label58;
                  }

                  if (var36 == 0) {
                     break label119;
                  }

                  var36 = 1;
                  if (var1 <= 0) {
                     break label79;
                  }

                  var24 = 1;
                  if (!var10) {
                     break label119;
                  }
               }

               var36 = ((var30.equals(a(-2004977790 - -((char)-22552), 2004977790 - (char)-23903, (int)var6))) ? 1 : 0);
            }

            if (var10) {
               break label58;
            }

            if (var36 != 0) {
               var24 = 2;
            }
         }

         var36 = var24;
      }
      String var22 = dev.purxiy.core.i18n.I18n.tr(switch (var36) {
         case 0 -> a(-2004977790 - -((char)-22555), 2004977790 - (char)-22014, (int)var6);
         case 1 -> a(-2004977790 - -((char)-22560), 2004977790 - (char)-4473, (int)var6);
         case 2 -> a(-2004977790 - -((char)-22549), 2004977790 - (char)-6200, (int)var6);
         default -> var30.replace((char)a(24029, 1587746766523159356L ^ var6), (char)a(5888, 1890290802703604161L ^ var6));
      });
      float var23 = var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var22, 26.0F) + 34.0F;
      m(var0, var12 + 12.0F, var8, var13 + 12.0F, var23, 42.0F, 15.0F);
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         var22,
         var12 + 12.0F + var23 / 2.0F,
         var13 + 33.0F,
         26.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private static void D(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4) {
      double var5 = Math.toRadians((double)var4);
      float var7 = (float)Math.sin(var5);
      float var8 = (float)Math.cos(var5);
      float var9 = var1 + var7 * var3;
      float var10 = var2 - var8 * var3;
      float var11 = var1 + (-var7 * var3 * 0.75F - var8 * var3 * 0.69F);
      float var12 = var2 + (var8 * var3 * 0.75F - var7 * var3 * 0.69F);
      float var13 = var1 + -var7 * var3 * 0.75F + var8 * var3 * 0.69F;
      float var14 = var2 + var8 * var3 * 0.75F + var7 * var3 * 0.69F;
      float var15 = var1 - var7 * var3 * 0.3F;
      float var16 = var2 + var8 * var3 * 0.3F;
      var0.triangle(var9, var10, var13, var14, var15, var16, -1, -1, -1);
      var0.triangle(var9, var10, var15, var16, var11, var12, -1, -1, -1);
   }

   private static void m(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, long var2, float var4, float var5, float var6, float var7) {
      var0.roundRect(var1, var4, var5, var6, var7, a(12598, 9079135113008881711L ^ var2));
      var0.roundRectOutline(var1, var4, var5, var6, var7, 1.0F, a(21041, 8837281007835071249L ^ var2));
   }

   private static void L(dev.purxiy.gfx.GfxAlphaDepth var0, MountSpotify.Inner_q var1, long var2, MountSpotify.Inner_c var4, boolean var5) {
      dev.purxiy.gfx.GfxAlphaDepth var24 = null;
      long var6 = var2 ^ 9217693463655L;
      long var8 = var2 ^ 128141717846959L;
      long var10 = var2 ^ 96310617386963L;
      long var12 = var2 ^ 114010420715947L;
      float var15 = var1.q + 18.0F;
      float var16 = var1.H + 16.0F;
      float var17 = var1.i - 36.0F;
      boolean var14 = false;
      float var18 = var1.f - 32.0F;
      boolean var10000 = var4.present();
      if (!var14) {
         if (!var10000) {
            float var23 = var1.q + var1.i / 2.0F;
            r(var0, var23, var1.H + var1.f * 0.3F, 26.0F, var10);
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               a(1227339480 + (char)-27415, -1227339480 + -((char)-24048), (int)var2),
               var23,
               var1.H + var1.f * 0.3F + 48.0F,
               30.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var0.textEllipsized(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.core.i18n.I18n.tr(var4.idle()),
               var23,
               var1.H + var1.f * 0.3F + 84.0F,
               25.0F,
               var17,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            return;
         }

         var10000 = var5;
      }

      float var19;
      float var20;
      float var21;
      float var22;
      String var25;
      dev.purxiy.gfx.font.FontResource var10001;
      label59: {
         var19 = var10000 ? Math.min(var18, 220.0F) : 78.0F;
         O(var0, var15, var12, var16, var19);
         var20 = var15 + var19 + 18.0F;
         var21 = var17 - var19 - 18.0F;
         var22 = var5 ? 42.0F : 30.0F;
         r(var0, var20 + 11.0F, var16 + 13.0F, 11.0F, var10);
         var24 = var0;
         var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         int var10002 = ((var4.playing()) ? 1 : 0);
         if (var2 >= 1L) {
            if (var10002 != 0) {
               var25 = a(1227339480 + (char)-27396, 1227339480 + 25119, (int)var2);
               break label59;
            }

            var10002 = 1227339480 + (char)-27394;
         }

         var25 = a(var10002, 1227339480 + 25521, (int)var2);
      }

      float var10003;
      float var10004;
      label69: {
         var25 = dev.purxiy.core.i18n.I18n.tr(var25);
         var10003 = var20;
         if (var2 >= 1L) {
            var10004 = 30.0F;
            if (var14) {
               break label69;
            }

            var10003 = var20 + 30.0F;
         }

         var10004 = var16 + 14.0F;
         if (var2 >= 1L) {
            label44: {
               var0.text(var10001, var25, var10003, var10004, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               if (var5) {
                  var24 = var0;
                  if (var2 < 0L) {
                     break label44;
                  }

                  var0.textEllipsized(
                     dev.purxiy.gfx.font.FontInterRegular.BOLD,
                     var4.title(),
                     var20,
                     var16 + 74.0F,
                     var22,
                     var21,
                     dev.purxiy.ui.theme.ThemePalette.TEXT,
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.MIDDLE
                  );
                  var0.textEllipsized(
                     dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                     var4.artist(),
                     var20,
                     var16 + 122.0F,
                     28.0F,
                     var21,
                     dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.MIDDLE
                  );
                  w(var0, var20, var16 + 166.0F, var21, var4, var6);
                  a(var0, var20 + var21 / 2.0F, var16 + var18 - 40.0F, var4, 94.0F, var8);
                  if (!var14) {
                     return;
                  }
               }

               var0.textEllipsized(
                  dev.purxiy.gfx.font.FontInterRegular.BOLD, var4.title(), var20, var16 + 50.0F, var22, var21, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               var24 = var0;
            }

            var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
            var25 = var4.artist();
            var10003 = var15;
            var10004 = var16 + var19;
         }

         var10004 += 24.0F;
      }

      var24.textEllipsized(var10001, var25, var10003, var10004, 26.0F, var17, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      a(var0, var1.q + var1.i / 2.0F, var1.H + var1.f - 44.0F, var4, 74.0F, var8);
   }

   private static void w(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, MountSpotify.Inner_c var4, long var5) {
      dev.purxiy.gfx.GfxAlphaDepth var13 = null;
      long var7;
      byte var9;
      float var11;
      label45: {
         var7 = var5 ^ 139873269232537L;
         var0.roundRect(var1, var2, var3, 7.0F, 3.5F, a(32669, 8486681060118860162L ^ var5));
         var9 = 0;
         MountSpotify.Inner_c var10000 = var4;
         if (var9 == 0) {
            if (var4.durationMs() <= 0L) {
               var11 = 0.0F;
               break label45;
            }

            var10000 = var4;
         }

         var11 = Math.clamp((float)var10000.positionMs() / (float)var4.durationMs(), 0.0F, 1.0F);
      }

      String var15;
      dev.purxiy.gfx.font.FontResource var10001;
      label39: {
         label48: {
            label49: {
               float var10 = var11;
               int var12 = var9;
               if (var5 >= 1L) {
                  if (var9 != 0) {
                     break label49;
                  }

                  float var16;
                  var12 = (var16 = var10 - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               }

               if (var12 > 0) {
                  var0.roundRectGradient(
                     var1, var2, Math.max(7.0F, var3 * var10), 7.0F, 3.5F, 0.0F, -1, dev.purxiy.ui.theme.ThemeUniforms.tint(a(20172, 931073223816487137L ^ var5))
                  );
               }

               var13 = var0;
               var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               var15 = R(var4.positionMs(), var7);
               if (var9 != 0) {
                  break label48;
               }

               var0.text(var10001, var15, var1, var2 + 28.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            }

            var13 = var0;
            var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
            long var17;
            int var14 = (var17 = var4.durationMs() - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            if (var5 >= 0L) {
               if (var14 > 0) {
                  var15 = R(var4.durationMs(), var7);
                  break label39;
               }

               var14 = 1617928080 + (char)-8171;
            }

            var15 = a(var14, -1617928080 + -((char)-23628), (int)var5);
         }

         var15 = dev.purxiy.core.i18n.I18n.tr(var15);
      }

      var13.text(var10001, var15, var1 + var3, var2 + 28.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static void a(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, MountSpotify.Inner_c var3, float var4, long var5) {
      boolean var7;
      String var8;
      dev.purxiy.gfx.GfxAlphaDepth var10000;
      label36: {
         var0.circle(var1, var2, 34.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.92F));
         var7 = false;
         var10000 = var0;
         int var10001 = ((var3.playing()) ? 1 : 0);
         if (var5 > 1L) {
            if (var10001 != 0) {
               var8 = a(414967620 - (char)-2334, 414836550 + (char)-25459, (int)var5);
               break label36;
            }

            var10001 = 414967620 - (char)-2336;
         }

         var8 = a(var10001, 414836550 + (char)-10392, (int)var5);
      }

      float var10002;
      float var10003;
      float var10004;
      int var10005;
      label30: {
         var10002 = var1;
         var10003 = var2;
         if (var5 >= 0L) {
            var10004 = 30.0F;
            var10005 = a(30059, 7521357503989421232L ^ var5);
            if (var7) {
               break label30;
            }

            var0.icon(var8, var1, var2, 30.0F, var10005);
            var10000 = var0;
            var8 = a(414967620 - (char)-2305, -414836550 + -((char)-14663), (int)var5);
            var10002 = var1 - var4;
            var10003 = var2;
         }

         var10004 = 34.0F;
         var10005 = var3.previous() ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      }

      var10000.icon(var8, var10002, var10003, var10004, var10005);
      var8 = a(414967620 - (char)-2363, -414836550 + -((char)-8658), (int)var5);
      var10002 = var1 + var4;
      var10005 = ((var3.next()) ? 1 : 0);
      if (!var7) {
         var10005 = var10005 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      }

      var0.icon(var8, var10002, var2, 34.0F, var10005);
   }

   private static void O(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, long var2, float var4, float var5) {
      dev.purxiy.gfx.GfxAlphaDepth var9;
      label25: {
         label24: {
            long var6;
            var6 = var2 ^ 52952895295096L;
            boolean var8 = false;
            label23:
            if (s != null) {
               boolean var10000 = U;
               if (var2 > 1L) {
                  if (!U) {
                     break label23;
                  }

                  var9 = var0;
                  if (var2 <= 1L) {
                     break label25;
                  }

                  var0.image(
                     s, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), false, var1, var4, var5, var5, 0.0F, 0.0F, 1.0F, 1.0F, 14.0F, -1
                  );
                  var10000 = false;
               }

               if (!var10000) {
                  break label24;
               }
            }

            var0.roundRectGradient(
               var1,
               var4,
               var5,
               var5,
               14.0F,
               135.0F,
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(16530, 5145006194461915982L ^ var2)),
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(705, 6473878471739832631L ^ var2))
            );
            r(var0, var1 + var5 / 2.0F, var4 + var5 / 2.0F, var5 * 0.26F, var6);
         }

         var9 = var0;
      }

      var9.roundRectOutline(var1, var4, var5, var5, 14.0F, 1.0F, a(639, 4494114734785100221L ^ var2));
   }

   private static void r(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, long var4) {
      var0.circle(var1, var2, var3, a(24635, 8579756268335371689L ^ var4));
      int var7 = 0;
      boolean var6 = false;

      while (var7 < 3) {
         float var8 = var3 * (0.72F - (float)var7 * 0.12F);
         var0.arc(
            var1,
            var2 + var3 * (0.52F + (float)var7 * 0.22F) * 0.9F - var8 * 0.1F,
            var8 * 1.15F,
            var3 * 0.13F,
            225.0F,
            90.0F,
            a(941, 3795575508818294320L ^ var4)
         );
         var7++;
         if (var6) {
            break;
         }
      }
   }

   private static void w(dev.purxiy.gfx.GfxAlphaDepth var0, MountSpotify.Inner_q var1, MountVehicles.w var2, long var3) {
      long var10001 = var3 ^ 2004516286032L;
      int var5 = (int)((var3 ^ 2004516286032L) >>> 32);
      int var6 = (int)((var3 ^ 2004516286032L) << 32 >>> 40);
      int var7 = (int)(var10001 << 56 >>> 56);
      float var8 = var1.H + var1.f / 2.0F;
      float var9 = dev.purxiy.features.mount.MountSounds2.speedKmh(dev.purxiy.features.mount.MountPipeline.partialTick());
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.BOLD,
         Integer.toString(Math.round(var9)),
         var1.q + 20.0F,
         var8 - 4.0F,
         56.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float var10 = var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.BOLD, Integer.toString(Math.round(var9)), 56.0F);
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         a(-35519970 + -26423, -35519970 + -9268, (int)var3),
         var1.q + 20.0F + var10 + 8.0F,
         var8 + 10.0F,
         25.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      String var11 = w(var5, var6, (byte)var7);
      float var12 = var1.q + var1.i - 46.0F;
      var0.roundRectGradient(
         var12 - 28.0F, var8 - 28.0F, 56.0F, 56.0F, 16.0F, 135.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.INDIGO), dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.MAGENTA)
      );
      var0.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, var11, var12, var8, 34.0F, -1, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static String w(int var0, int var1, byte var2) {
      int var6 = dev.purxiy.features.mount.MountSounds2.dashboardGear();
      boolean var5 = false;
      int var10000 = var6;
      if (!var5) {
         if (var6 < 0) {
            return "R";
         }

         var10000 = var6;
      }

      if (!var5) {
         if (var10000 == 0) {
            return "N";
         }

         var10000 = var6;
      }

      return Integer.toString(var10000);
   }

   private static void V(dev.purxiy.gfx.GfxAlphaDepth var0, MountSpotify.Inner_q var1, long var2, MountSpotify.Inner_q var4, MountVehicles.w var5) {
      dev.purxiy.gfx.font.FontResource var23 = null;
      dev.purxiy.gfx.GfxAlphaDepth var22 = null;
      int var25 = 0;
      long var6 = var2 ^ 64695656384389L;
      long var10001 = var2 ^ 45239295388315L;
      int var8 = (int)((var2 ^ 45239295388315L) >>> 32);
      int var9 = (int)((var2 ^ 45239295388315L) << 32 >>> 40);
      int var10 = (int)(var10001 << 56 >>> 56);
      float var12 = dev.purxiy.features.mount.MountPipeline.partialTick();
      boolean var11 = false;
      float var13 = var1.q + var1.i / 2.0F;
      float var14 = var1.H + var1.f * 0.56F;
      float var15 = Math.min(var1.i, var1.f) * 0.36F;
      float var16 = dev.purxiy.features.mount.MountSounds2.rpm(var12);
      var0.arc(var13, var14, var15, 13.0F, 135.0F, 270.0F, a(20993, 3817970914974719408L ^ var2));
      float var10000 = var16;
      if (!var11) {
         if (var16 > 0.005F) {
            var0.arc(
               var13, var14, var15, 13.0F, 135.0F, 270.0F * var16, dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.VIOLET), dev.purxiy.ui.theme.ThemeUniforms.tint(dev.purxiy.ui.theme.ThemePalette.PINK), true
            );
         }

         var10000 = dev.purxiy.features.mount.MountSounds2.speedKmh(var12);
      }

      float var18;
      float var19;
      float var20;
      String var24;
      label31: {
         int var26;
         label35: {
            float var17 = var10000;
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.BOLD,
               Integer.toString(Math.round(var17)),
               var13,
               var14 - 8.0F,
               78.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               a(1404808260 - (char)-29157, 1404808260 - 22031, (int)var2),
               var13,
               var14 + 44.0F,
               26.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               var5.name(),
               var1.q + 22.0F,
               var1.H + 34.0F,
               28.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var18 = var4.q + 18.0F;
            var19 = var4.H + 18.0F;
            var20 = var4.i - 36.0F;
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               dev.purxiy.core.i18n.I18n.tr(a(1404808260 - (char)-29170, 1404808260 - 24828, (int)var2)),
               var18,
               var19 + 12.0F,
               25.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.BOLD,
               w(var8, var9, (byte)var10),
               var18 + var20,
               var19 + 12.0F,
               34.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.RIGHT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            u(
               var0,
               var18,
               var19 + 62.0F,
               var20,
               a(1404808260 - (char)-29163, 1404808260 - 17112, (int)var2),
               var6,
               dev.purxiy.features.mount.MountSounds2.throttle(var12),
               dev.purxiy.ui.theme.ThemePalette.MAGENTA
            );
            u(
               var0,
               var18,
               var19 + 128.0F,
               var20,
               a(1404808260 - (char)-29172, 1404808260 - 22694, (int)var2),
               var6,
               dev.purxiy.features.mount.MountSounds2.brake(var12),
               a(30730, 6335408172720519083L ^ var2)
            );
            float var21 = dev.purxiy.features.mount.MountSounds2.yaw(var12);
            var22 = var0;
            var23 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
            int var10002 = 1404808260;
            var26 = (char)-29152;
            if (var2 >= 0L) {
               var24 = a(1404808260 - var26, -1404808260 - -26111, (int)var2);
               if (var11) {
                  break label31;
               }

               var0.text(var23, dev.purxiy.core.i18n.I18n.tr(var24), var18, var19 + 212.0F, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var0.text(
                  dev.purxiy.gfx.font.FontInterRegular.BOLD,
                  MountSpotify.Inner_c.heading(var21),
                  var18 + var20,
                  var19 + 212.0F,
                  34.0F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT,
                  dev.purxiy.gfx.font.FontMode2.RIGHT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               var22 = var0;
               var23 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               var25 = 1404808260;
               var26 = -29165;
               if (var2 <= 1L) {
                  break label35;
               }

               var10002 = 1404808260 - (char)-29165;
               var26 = 1404808260 - 20509;
            }

            var22.text(
               var23,
               dev.purxiy.core.i18n.I18n.tr(a(var10002, var26, (int)var2)),
               var18,
               var19 + 268.0F,
               25.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var22 = var0;
            var23 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
            if (dev.purxiy.features.mount.MountHelper_P.headlights() > 0.5F) {
               var24 = a(1404808260 - (char)-29164, -1404808260 - -30646, (int)var2);
               break label31;
            }

            var25 = 1404808260 - (char)-29176;
            var26 = 1404808260 - 30932;
         }

         var24 = a(var25, var26, (int)var2);
      }

      var22.text(var23, dev.purxiy.core.i18n.I18n.tr(var24), var18 + var20, var19 + 268.0F, 28.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static void u(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, String var4, long var5, float var7, int var8) {
      dev.purxiy.gfx.GfxAlphaDepth var10000;
      float var10001;
      float var10002;
      float var10003;
      label24: {
         float var10004;
         label27: {
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM, dev.purxiy.core.i18n.I18n.tr(var4), var1, var2, 25.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            boolean var9 = false;
            if (var5 > 0L) {
               var10000 = var0;
               var10001 = var1;
               var10002 = var2 + 22.0F;
               var10003 = var3;
               if (var9) {
                  break label24;
               }

               var10004 = 8.0F;
               if (var5 <= 1L) {
                  break label27;
               }

               var0.roundRect(var1, var10002, var3, 8.0F, 4.0F, a(32504, 3828295221362915029L ^ var5));
            }

            if (!(var7 > 0.01F)) {
               return;
            }

            var10000 = var0;
            var10001 = var1;
            var10002 = var2 + 22.0F;
            var10003 = 8.0F;
            var10004 = var3 * var7;
         }

         var10003 = Math.max(var10003, var10004);
      }

      var10000.roundRect(var10001, var10002, var10003, 8.0F, 4.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(var8));
   }

   private static void K(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, long var5, MountVehicles.w var7, MountSpotify.Inner_c var8) {
      float var10 = dev.purxiy.features.mount.MountSounds2.speedKmh(dev.purxiy.features.mount.MountPipeline.partialTick());
      float var11 = var1 + var3 / 2.0F;
      boolean var9 = false;
      dev.purxiy.gfx.GfxAlphaDepth var10000 = var0;
      dev.purxiy.gfx.font.FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.BOLD;
      String var10002 = Integer.toString(Math.round(var10));
      float var10003 = var11;
      float var10004 = var2 + var4 * 0.36F;
      float var10005 = 110.0F;
      int var10006 = dev.purxiy.ui.theme.ThemePalette.TEXT;
      if (var5 > 0L) {
         var0.text(var10001, var10002, var11, var10004, 110.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var10000 = var0;
         var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         var10002 = a(1956088680 + (char)-22573, 1956088680 + (char)-4161, (int)var5);
         if (!var9) {
            label28: {
               label27: {
                  var10003 = var11;
                  if (var5 >= 1L) {
                     var0.text(
                        var10001, var10002, var11, var2 + var4 * 0.36F + 72.0F, 30.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
                     );
                     if (!var8.present()) {
                        break label27;
                     }

                     var10000 = var0;
                     if (var5 <= 1L) {
                        break label28;
                     }

                     var10001 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
                     var10002 = var8.title();
                     var10003 = var11;
                  }

                  var10000.textEllipsized(
                     var10001,
                     var10002,
                     var10003,
                     var2 + var4 - 42.0F,
                     30.0F,
                     var3 - 40.0F,
                     dev.purxiy.ui.theme.ThemePalette.TEXT,
                     dev.purxiy.gfx.font.FontMode2.CENTER,
                     dev.purxiy.gfx.font.FontMode.MIDDLE
                  );
                  if (!var9) {
                     return;
                  }
               }

               var10000 = var0;
            }

            var10001 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
            var10002 = LocalTime.now().format(c);
         }

         var10003 = var11;
         var10004 = var2 + var4 - 42.0F;
         var10005 = 32.0F;
         var10006 = dev.purxiy.ui.theme.ThemePalette.TEXT;
      }

      var10000.text(var10001, var10002, var10003, var10004, var10005, var10006, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   public static boolean click(float var0, float var1) {
      long var2 = 69733517270208L;
      long var4 = var2 ^ 87122183738689L;
      long var6 = var2 ^ 60094444631096L;
      long var8 = var2 ^ 60190724943788L;
      long var10 = var2 ^ 12469861330201L;
      long var10001 = var2 ^ 634110346794L;
      int var12 = (int)((var2 ^ 634110346794L) >>> 32);
      int var13 = (int)((var2 ^ 634110346794L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var2 ^ 69454948623433L;
      long var17 = var2 ^ 126505931752194L;
      long var19 = var2 ^ 84598824573532L;
      long var21 = var2 ^ 88249979712254L;
      if (S(var12, (short)var13, var14) < 2.6999998F) {
         return false;
      } else {
         float var23 = y(var15);
         float var24 = var0 * var23;
         float var25 = var1 * 400.0F;
         MountISO885916 var26 = a(var8);
         boolean var27 = var26 != null && !var26.title().isBlank();
         if (var23 < 640.0F) {
            return x(var26, var27, var21);
         } else if (var24 < 96.0F) {
            for (int var39 = 0; var39 < 4; var39++) {
               if (Math.abs(var25 - i(var19, var39)) < 36.0F) {
                  R(MountSpotify.Inner_e.values()[var39], var6);
                  return true;
               }
            }

            return false;
         } else {
            float var28 = 96.0F;
            float var29 = 14.0F;
            float var30 = var23 - 96.0F - 14.0F;
            float var31 = 372.0F;
            MountSpotify.Inner_q[] var32 = k(var17, v, var28, var29, var30, var31);
            switch (v) {
               case Z:
                  if (var32[0].has(var24, var25)) {
                     R(MountSpotify.Inner_e.W, var6);
                     return true;
                  }

                  if (var32[1].has(var24, var25)) {
                     if (!var27) {
                        return r(var10);
                     }

                     float var41 = var32[1].H + var32[1].f - 44.0F;
                     float var42 = var32[1].q + var32[1].i / 2.0F;
                     if (Math.abs(var25 - var41) < 42.0F && U(var24, var4, var42, 74.0F, var26)) {
                        return true;
                     }

                     R(MountSpotify.Inner_e.V, var6);
                     return true;
                  }

                  if (var32[2].has(var24, var25)) {
                     R(MountSpotify.Inner_e.q, var6);
                     return true;
                  }
                  break;
               case W:
                  MountSpotify.Inner_q var40 = var32[0];
                  if (var24 > var40.q + var40.i - 78.0F && Math.abs(var25 - (var40.H + var40.f / 2.0F)) < 66.0F) {
                     p.zoom(var25 < var40.H + var40.f / 2.0F);
                     P = 0L;
                     return true;
                  }
                  break;
               case V:
                  if (!var27) {
                     return r(var10);
                  }

                  MountSpotify.Inner_q var33 = var32[0];
                  float var34 = Math.min(var33.f - 32.0F, 220.0F);
                  float var35 = var33.q + 18.0F + var34 + 18.0F;
                  float var36 = var33.i - 36.0F - var34 - 18.0F;
                  float var37 = var33.H + 16.0F + (var33.f - 32.0F) - 40.0F;
                  float var38 = var35 + var36 / 2.0F;
                  if (Math.abs(var25 - var37) < 42.0F) {
                     return U(var24, var4, var38, 94.0F, var26);
                  }
            }

            return false;
         }
      }
   }

   private static boolean x(MountISO885916 var0, boolean var1, long var2) {
      boolean var4 = false;
      if (var1) {
         short var10001 = 23431;
         long var10002 = 4562399714740751281L ^ var2;
         if (var0.can(128)) {
            MountWindows.get().send(new dev.purxiy.features.mount.MountHelper_C.j());
            return true;
         }
      }

      return false;
   }

   private static boolean U(float var0, long var1, float var3, float var4, MountISO885916 var5) {
      int var12 = 0;
      boolean var6 = false;
      if (var5 == null) {
         return false;
      } else {
         MountWindows var7;
         float var8;
         label116: {
            var7 = MountWindows.get();
            var8 = var0;
            if (var1 > 0L) {
               var8 = var0 - var3;
               if (var1 < 0L) {
                  break label116;
               }

               var8 = Math.abs(var8);
            }

            if (var8 < 42.0F) {
               MountISO885916 var9 = var5;
               short var10001 = 0;
               if (var1 >= 1L) {
                  if (true) {
                     label84: {
                        var10001 = 12429;
                        long var10002 = 4066683198078568207L ^ var1;
                        boolean var10 = var5.can(128);
                        if (var1 >= 1L) {
                           if (!var10) {
                              break label84;
                           }

                           var7.send(new dev.purxiy.features.mount.MountHelper_C.j());
                           var10 = false;
                        }

                        if (!var10) {
                           return true;
                        }
                     }

                     var9 = var5;
                  }

                  var10001 = 0;
               }

               label74:
               if ((var10001 == 0)) {
                  label72:
                  if (var9.playing()) {
                     var9 = var5;
                     byte var14 = 0;
                     if (var1 >= 0L) {
                        if (false) {
                           break label74;
                        }

                        var14 = 2;
                     }

                     boolean var11 = var5.can(var14);
                     if (var1 > 0L) {
                        if (!var11) {
                           break label72;
                        }

                        var7.send(new dev.purxiy.features.mount.MountHelper_C.q());
                        var11 = false;
                     }

                     if (!var11) {
                        return true;
                     }
                  }

                  var9 = var5;
               }

               if (!var9.playing() && var5.can(1)) {
                  var7.send(new dev.purxiy.features.mount.MountHelper_C.n());
               }

               return true;
            }

            var8 = var0;
         }

         if (var1 > 1L) {
            var8 = Math.abs(var8 - (var3 - var4));
         }

         short var16;
         label105: {
            label104: {
               label120: {
                  float var18;
                  var12 = (((var18 = var8 - 40.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1)));
                  if (var1 > 1L) {
                     if (var12 >= 0) {
                        break label120;
                     }

                     var16 = 13546;
                     long var17 = 7000963657318843203L ^ var1;
                     var12 = ((var5.can(8)) ? 1 : 0);
                  }

                  var16 = 0;
                  if (var1 <= 0L) {
                     break label105;
                  }

                  if (false) {
                     break label104;
                  }

                  if ((var12) != 0) {
                     var7.send(new dev.purxiy.features.mount.MountHelper_C.o());
                     return true;
                  }
               }

               float var19;
               var12 = (((var19 = Math.abs(var0 - (var3 + var4)) - 40.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1)));
            }

            var16 = 0;
         }

         if ((var16 == 0)) {
            if (var12 < 0 && var5.can(4)) {
               var7.send(new dev.purxiy.features.mount.MountHelper_C.h());
               return true;
            }

            var12 = ((0));
         }

         return ((var12) != 0);
      }
   }

   private static boolean r(long var0) {
      class_158 var10000 = class_156.method_668();
      var10000.method_670("spotify:");
      return true;
   }

   public static void devPage(String var0) {
      long var1 = 133321451118172L;
      long var3 = var1 ^ 123740629038756L;
      R(MountSpotify.Inner_e.valueOf(var0.toUpperCase(Locale.ROOT)), var3);
   }

   private static void R(MountSpotify.Inner_e var0, long var1) {
      boolean var3 = false;
      if (var1 >= 1L) {
         if (var0 == v) {
            return;
         }

         u = v;
         v = var0;
         k = 0.0F;
      }
   }

   private static MountISO885916 a(long var0) {
      MountISO885916 var3 = MountWindows.get().state();
      boolean var2 = false;
      MountISO885916 var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return null;
         }

         var10000 = var3;
      }

      if (var2) {
         return var10000;
      } else {
         String var4 = var10000.app().toLowerCase(Locale.ROOT);
         return var4.contains("spotify") ? var3 : null;
      }
   }

   private static void W(long var0, class_310 var2, long var3) {
      long var5 = var0 ^ 119537255771122L;
      boolean var7 = false;
      if (I != null && I.isDone()) {
         MountISO885915.i var8 = null;

         try {
            var8 = I.join();
         } catch (RuntimeException var10) {
         }

         I = null;
         if (var8 != null) {
            C(var5, var8);
         }
      }

      if (I == null && var3 >= P && var2.field_1687 != null) {
         P = var3 + b(31011, 6262973020133825377L ^ var0);
         class_243 var11 = dev.purxiy.features.mount.MountSounds2.renderPosition(1.0F);
         class_638 var9 = var2.field_1687;
         I = dev.purxiy.features.mount.MountHelper_U.submit(() -> p.update(var9, var11.field_1352, var11.field_1350, var3));
      }
   }

   private static void C(long var0, MountISO885915.i var2) {
      int var0x = 0;
      int var3 = (int)((var0 ^ 28342336256773L) >>> 48);
      long var4 = (var0 ^ 28342336256773L) << 16 >>> 16;
      G = var2.offsetX();
      N = var2.offsetZ();
      boolean var6 = false;
      z = var2.step();
      BufferedImage var7 = var2.image();
      int var8 = var7.getWidth();
      int var9 = var7.getHeight();
      GpuDevice var10 = RenderSystem.getDevice();
      if (!var6) {
         label51: {
            GpuTexture var10000 = r;
            if (var0 > 1L) {
               if (r != null) {
                  break label51;
               }

               var10000 = var10.createTexture(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  long var3x = (long)var0x << 48 | var4 << 16 >>> 16;
                  return a(-912247200 - -5736, 912247200 - 2842, (int)var3x);
               }), 5, TextureFormat.RGBA8, var8, var9, 1, 1);
            }

            r = var10000;
            E = var10.createTextureView(r);
            b = MemoryUtil.memAlloc(var8 * var9 * 4);
         }

         b.clear();
      }

      int var11 = 0;

      label43:
      while (true) {
         if (var11 < var9) {
            int var12 = 0;

            while (var12 < var8) {
               int var13 = var7.getRGB(var12, var11);
               if (var0 <= 0L) {
                  return;
               }

               short var10002 = 8993;
               long var10003 = 7798062112710264180L ^ var0;
               ByteBuffer var14 = b.put((byte)(var13 >> 16));
               var10002 = 14897;
               var10003 = 1494138671621741695L ^ var0;
               var14.put((byte)(var13 >> 8)).put((byte)var13).put((byte)-1);
               if (var6) {
                  break label43;
               }

               var12++;
               if (var6) {
                  break;
               }
            }

            if (var0 < 0L) {
               return;
            }

            var11++;
            if (!var6) {
               continue;
            }
         }

         if (var0 < 0L) {
            return;
         }

         b.flip();
         break;
      }

      var10.createCommandEncoder().writeToTexture(r, b, class_1012.field_4997, 0, 0, 0, 0, var8, var9);
   }
   private static void C(MountISO885916 var0, MountWindows.Inner_k var1, long var2) {
      int var2x = 0;
      int var4;
      int var5;
      int var6;
      long var8;
      label118: {
         label114: {
            label115: {
               long var10001 = var2 ^ 66712204394654L;
               var4 = (int)((var2 ^ 66712204394654L) >>> 32);
               var5 = (int)((var2 ^ 66712204394654L) << 32 >>> 48);
               var6 = (int)(var10001 << 48 >>> 48);
               boolean var7 = false;
               var8 = var0 == null ? b(25695, 6544165950558678487L ^ var2) : var0.track();
               if (var2 > 1L) {
                  if (var8 == g) {
                     break label118;
                  }

                  g = var8;
                  if (var2 < 0L) {
                     break label115;
                  }
               }

               m = null;
               x = null;
               if (var2 < 1L) {
                  break label114;
               }

               U = false;
            }

            if (W != null) {
               W.cancel(false);
            }
         }

         W = null;
      }

      label116: {
         Object var10000 = W;
         boolean var14 = false;
         if (var2 >= 1L) {
            if (true) {
               if (W == null) {
                  break label116;
               }

               var10000 = W;
            }

            var14 = false;
         }

         label85: {
            label84: {
               if (!var14) {
                  if (!((java.util.concurrent.CompletableFuture<?>)var10000).isDone()) {
                     break label116;
                  }

                  try {
                     var10000 = W.join();
                  } catch (RuntimeException var12) {
                     var14 = false;
                     break label84;
                  }
               }

               try {
                  m = (BufferedImage)var10000;
                  J = m != null;
                  break label85;
               } catch (RuntimeException var11) {
                  var14 = false;
               }
            }

            m = null;
         }

         W = null;
      }

      if (var0 != null) {
         MountWindows.Inner_k var13 = var1;
         boolean var17 = false;
         if (var2 >= 0L) {
            if (true) {
               if (var1 == null) {
                  return;
               }

               var13 = var1;
            }

            var17 = false;
         }

         if (var2 > 1L) {
            if (!var17) {
               if (var13.track() != var8) {
                  return;
               }

               var13 = var1;
            }

            var17 = false;
         }

         if (!var17) {
            if (var13.data() == x) {
               return;
            }

            var13 = var1;
         }

         x = var13.data();
         byte[] var10 = x;
         W = dev.purxiy.features.mount.MountHelper_U.submit(() -> {
            long var4x = (long)var4 << 32 | (long)var2x << 48 >>> 32 | (long)var6 << 48 >>> 48;
            long var6x = var4x ^ 27347913344297L;
            return O(var6x, var10);
         });
      }
   }

   private static void m(int var0, int var1, int var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var5 = var3 ^ 116018026899464L;
      boolean var7 = false;
      if (J && m != null) {
         J = false;
         int var8 = m.getWidth();
         byte var10000 = 0;
         GpuDevice var9 = RenderSystem.getDevice();
         if (var2 >= 0) {
            if (true) {
               label52: {
                  GpuTexture var13 = C;
                  if (var0 >= 0) {
                     if (C != null) {
                        break label52;
                     }

                     var13 = var9.createTexture(
                        dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(2138407050 + 27254, 2138407050 + 16447, (int)var5)),
                        5,
                        TextureFormat.RGBA8,
                        var8,
                        var8,
                        1,
                        1
                     );
                  }

                  C = var13;
                  s = var9.createTextureView(C);
                  L = MemoryUtil.memAlloc(var8 * var8 * 4);
               }

               L.clear();
            }

            var10000 = 0;
         }

         int var10 = var10000;

         while (true) {
            label41:
            if (var10 < var8) {
               int var11 = 0;

               while (var11 < var8) {
                  int var12 = m.getRGB(var11, var10);
                  if (var2 <= 0) {
                     break label41;
                  }

                  L.put((byte)(var12 >> a(5234, 7644699156247578362L ^ var3)))
                     .put((byte)(var12 >> a(13546, 7000973245072287347L ^ var3)))
                     .put((byte)var12)
                     .put((byte)-1);
                  var11++;
                  if (false) {
                     break;
                  }
               }

               var10++;
               if (var0 >= 0) {
                  continue;
               }
            } else {
               if (var1 < 0) {
                  break;
               }

               L.flip();
               var9.createCommandEncoder().writeToTexture(C, L, class_1012.field_4997, 0, 0, 0, 0, var8, var8);
            }

            U = true;
            break;
         }
      }
   }

   private static BufferedImage O(long var0, byte[] var2) {
      boolean var3 = false;
      byte[] var10000 = var2;
      int var10001 = 0;
      if (var0 > 1L) {
         if (true) {
            if (var2 == null) {
               return null;
            }

            var10000 = var2;
         }

         var10001 = 0;
      }

      if ((var10001 == 0)) {
         if (var10000.length == 0) {
            return null;
         }

         var10000 = var2;
      }

      if (var10000.length <= a(392, 6321103684467827301L ^ var0)) {
         try (MemoryCacheImageInputStream var4 = new MemoryCacheImageInputStream(new ByteArrayInputStream(var2))) {
            Iterator var5 = ImageIO.getImageReaders(var4);
            if (!var5.hasNext()) {
               return null;
            } else {
               ImageReader var6 = (ImageReader)var5.next();

               try {
                  var6.setInput(var4, true, true);
                  int var7 = var6.getWidth(0);
                  int var8 = var6.getHeight(0);
                  int var29 = var7;
                  var10001 = 0;
                  if (var0 > 1L) {
                     if (true) {
                        if (var7 < 1) {
                           return null;
                        }

                        var29 = var8;
                     }

                     var10001 = 0;
                  }

                  if (var0 >= 0L) {
                     if (var10001 == 0) {
                        if (var29 < 1) {
                           return null;
                        }

                        var29 = var7;
                     }

                     var10001 = 0;
                  }

                  if (var0 >= 1L) {
                     if (var10001 == 0) {
                        if (var29 > a(28771, 8054276156030145465L ^ var0)) {
                           return null;
                        }

                        var29 = var8;
                     }

                     var10001 = a(19973, 2388820795219570130L ^ var0);
                  }

                  if (var29 <= var10001) {
                     ImageReadParam var9 = var6.getDefaultReadParam();
                     int var10 = Math.max(1, Math.min(var7, var8) / a(27479, 5599504847490369727L ^ var0));
                     var9.setSourceSubsampling(var10, var10, 0, 0);
                     BufferedImage var11 = var6.read(0, var9);
                     int var12 = Math.min(var11.getWidth(), var11.getHeight());
                     int var13 = (var11.getWidth() - var12) / 2;
                     int var14 = (var11.getHeight() - var12) / 2;
                     BufferedImage var15 = new BufferedImage(a(2375, 1317041042450360995L ^ var0), a(12817, 4927702111386014181L ^ var0), 1);
                     Graphics2D var16 = var15.createGraphics();
                     var16.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                     var16.drawImage(
                        var11,
                        0,
                        0,
                        a(12817, 4927702111386014181L ^ var0),
                        a(12817, 4927702111386014181L ^ var0),
                        var13,
                        var14,
                        var13 + var12,
                        var14 + var12,
                        null
                     );
                     var16.dispose();
                     return var15;
                  } else {
                     return null;
                  }
               } finally {
                  var6.dispose();
               }
            }
         } catch (Exception var26) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String R(long var0, long var2) {
      long var4 = Math.max(0L, var0) / b(19390, 3817160397909408231L ^ var2);
      return var4 / b(31780, 5649792797243903610L ^ var2)
         + ":"
         + (var4 % b(8585, 7713093862977885141L ^ var2) < b(18938, 2411670563219880871L ^ var2) ? "0" : "")
         + var4 % b(8585, 7713093862977885141L ^ var2);
   }

   public static void close() {
      if (E != null) {
         E.close();
      }

      if (r != null) {
         r.close();
      }

      if (s != null) {
         s.close();
      }

      if (C != null) {
         C.close();
      }

      if (b != null) {
         MemoryUtil.memFree(b);
      }

      if (L != null) {
         MemoryUtil.memFree(L);
      }

      s = null;
      E = null;
      C = null;
      r = null;
      L = null;
      b = null;
      if (W != null) {
         W.cancel(false);
      }

      W = null;
      m = null;
      x = null;
      g = Long.MIN_VALUE;
      U = false;
      if (I != null) {
         I.cancel(false);
      }

      I = null;
      p.clear();
   }
   static {
      long var19 = 93922896573139L;
      String[] var17 = new String[37];
      int var15 = 0;
      String var14 = "-1&\u009c\u009e\t\u0094ðaÜ¶7\f¼ \u0004÷\bÓ½\u0004\u0081ª\u001fÅ\u0006\u0083W³CÍ\u0080\u0005Ê\u0004b¶Ö\u0005Ùò`\u0001\u0000\u0004W Ñ\u009e\u0004\u0086\t.\u0092\u0007péh?Â\u0084T\u0004Å\u0006\u001bí\u0007Z¹Àz°ú®\u0007\u0011ð\u008d,9 »\u0007êð\u001f\u001c,à\u0089\u00024R\u0006\u009fua\u008a÷¸\u0011\u0007\u001cø(nô\u0098\u000f\u00ad¾×ª¢\u008d.\rE\bvçRþ&Öcñ\u0004ù½&\u0017\u0005ñË\u009duö\bGÊª[\u009a\b_%\u0003\u0084Ö\u0010\u0005¨ß\u008bÂ\u0085\u0004FKÑÉ\fQún!\u0080ÃÆ\u0014Ôïyð\u001bhs¿ÛÑ\fµz©\u0000\u0085k\u001du\u009bÈæú\u001eñ{8°%h\u0005ë\u0007\u0018y\u0013\u008ab(^\u0005K\u008d§\u0093n\u000bòÙ\u009e\u0091\u001e\u0085í\u009c`\u009b'\u0005\u008bÄQa°\u0006\u0093$m²7Ð\u0005î]\u0096\u008fæ\u0011ÞwÃE\tYtº0\bd|ÔWìE\u0094\nv\u008faÃ¯V\u0013ß\u0004Ü\t¼2Ó87ä>e\u0018";
      int var16 = "-1&\u009c\u009e\t\u0094ðaÜ¶7\f¼ \u0004÷\bÓ½\u0004\u0081ª\u001fÅ\u0006\u0083W³CÍ\u0080\u0005Ê\u0004b¶Ö\u0005Ùò`\u0001\u0000\u0004W Ñ\u009e\u0004\u0086\t.\u0092\u0007péh?Â\u0084T\u0004Å\u0006\u001bí\u0007Z¹Àz°ú®\u0007\u0011ð\u008d,9 »\u0007êð\u001f\u001c,à\u0089\u00024R\u0006\u009fua\u008a÷¸\u0011\u0007\u001cø(nô\u0098\u000f\u00ad¾×ª¢\u008d.\rE\bvçRþ&Öcñ\u0004ù½&\u0017\u0005ñË\u009duö\bGÊª[\u009a\b_%\u0003\u0084Ö\u0010\u0005¨ß\u008bÂ\u0085\u0004FKÑÉ\fQún!\u0080ÃÆ\u0014Ôïyð\u001bhs¿ÛÑ\fµz©\u0000\u0085k\u001du\u009bÈæú\u001eñ{8°%h\u0005ë\u0007\u0018y\u0013\u008ab(^\u0005K\u008d§\u0093n\u000bòÙ\u009e\u0091\u001e\u0085í\u009c`\u009b'\u0005\u008bÄQa°\u0006\u0093$m²7Ð\u0005î]\u0096\u008fæ\u0011ÞwÃE\tYtº0\bd|ÔWìE\u0094\nv\u008faÃ¯V\u0013ß\u0004Ü\t¼2Ó87ä>e\u0018"
         .length();
      char var13 = 5;
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var24, var24 + var13);
         int var10001 = -1;

         while (true) {
            char[] var46;
            label83: {
               char[] var30 = var10000.toCharArray();
               int var10003 = var30.length;
               int var18 = 0;
               var46 = var30;
               int _vf_len_1 = var10003;
               char[] var59;
               int var10004;
               if (var10003 <= 1) {
                  var59 = var30;
                  var10004 = var18;
               } else {
                  var46 = var30;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var59 = var30;
                  var10004 = var18;
               }

               while (true) {
                  var59[var10004] = (char)(var59[var10004] ^ switch (var18 % 7) {
                     case 0 -> 82;
                     case 1 -> 114;
                     case 2 -> 122;
                     case 3 -> 70;
                     case 4 -> 107;
                     case 5 -> 55;
                     default -> 92;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var59 = var46;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var59 = var46;
                     var10004 = var18;
                  }
               }
            }

            String var66 = new String(var46).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var66;
                  if ((var24 += var13) >= var16) {
                     e = var17;
                     f = new String[37];
                     long[] var10 = new long[53];
                     int var7 = 0;
                     String var8 = "¢(7X\u0080\u0090öà\n\u0018Ìµa\u008eÄ<á\u009bObE¢\u0017ÜÙ\u008f£2®Âw¨²\u0093\u00ad\u001d\t^¹½«a@J\n\u0091MÛ*{\u000f\n\u000baâ*\u0012Gª%\u0002Ç\rb#Ñ\u000e\u001c\u0000\u000fÛU`/ì\u000e\u00041üÝ¢vk`8+\u009c\r\u009e<á\u0095\u0093e\u0091\u000eGr\u009c\u001c&ºn\u0085s\u009a´Ðæ6\u0018ýÓ)\u0085b\u0098b\u0085a|MqäS¬=\u0014Í\u0011-#ÀwÓ,1äí\u009fB\u0004Êû9âBO\u0011ü\u0092Î\u0003A\u008a6\u0005å\u0087\u0006\u000bÏeÅ3~\u0091OBÁJxGªÃm¶©*V\u0092µ%»VÒ$Ø|èzuã\u0095A'àKzºÖÌ}J]¡+o*®]ïßxû\u0098¦;ªqë'ïóvË¦\\ùqa;!¤ëN\u009eìwäQ\rçÅEî¸â\u0012j\u009a6ÑÏ,¥m\u0086\u001a\u0096¶\u001cxSÙ=/Uã\u0001D§³a\u001a\u0018\b\\ø\u0019MT\u001aèÆ\u0006Ì\u0098\u0010dv\u0099\u001eãá3dAÙ)à°Ù¡Ç\u009f~\u001eì\u000fà\u0081\u0083Ø¤e§÷ê:ÉF¾Û7\u0002My\u0096d)\füÑÊuÊ@ßÔ\u000f\u0019\\ðûÙ0Ý^=ÿkô@À»TH$;î[È}\u008aa¥£Y ñø\u0083\u0094õçà:\u0093ï\tH7½<h#º\fç\u0005Y\u009a\u0097ïÖ\u0016Ç\u007fá¯í\u0004å\u000b#1k";
                     int var9 = "¢(7X\u0080\u0090öà\n\u0018Ìµa\u008eÄ<á\u009bObE¢\u0017ÜÙ\u008f£2®Âw¨²\u0093\u00ad\u001d\t^¹½«a@J\n\u0091MÛ*{\u000f\n\u000baâ*\u0012Gª%\u0002Ç\rb#Ñ\u000e\u001c\u0000\u000fÛU`/ì\u000e\u00041üÝ¢vk`8+\u009c\r\u009e<á\u0095\u0093e\u0091\u000eGr\u009c\u001c&ºn\u0085s\u009a´Ðæ6\u0018ýÓ)\u0085b\u0098b\u0085a|MqäS¬=\u0014Í\u0011-#ÀwÓ,1äí\u009fB\u0004Êû9âBO\u0011ü\u0092Î\u0003A\u008a6\u0005å\u0087\u0006\u000bÏeÅ3~\u0091OBÁJxGªÃm¶©*V\u0092µ%»VÒ$Ø|èzuã\u0095A'àKzºÖÌ}J]¡+o*®]ïßxû\u0098¦;ªqë'ïóvË¦\\ùqa;!¤ëN\u009eìwäQ\rçÅEî¸â\u0012j\u009a6ÑÏ,¥m\u0086\u001a\u0096¶\u001cxSÙ=/Uã\u0001D§³a\u001a\u0018\b\\ø\u0019MT\u001aèÆ\u0006Ì\u0098\u0010dv\u0099\u001eãá3dAÙ)à°Ù¡Ç\u009f~\u001eì\u000fà\u0081\u0083Ø¤e§÷ê:ÉF¾Û7\u0002My\u0096d)\füÑÊuÊ@ßÔ\u000f\u0019\\ðûÙ0Ý^=ÿkô@À»TH$;î[È}\u008aa¥£Y ñø\u0083\u0094õçà:\u0093ï\tH7½<h#º\fç\u0005Y\u009a\u0097ïÖ\u0016Ç\u007fá¯í\u0004å\u000b#1k"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var37 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var37, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var10;
                        var37 = var7++;
                        long var52 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var67 = -1;

                        while (true) {
                           long var72 = var52 ^ var19;
                           switch (var67) {
                              case 0:
                                 var26[var37] = var72;
                                 if (var6 >= var9) {
                                    l = var10;
                                    o = new Integer[53];
                                    long[] var4 = new long[7];
                                    int var1 = 0;
                                    String var2 = "ÚÑç²û\n\u0007|Nh7\u0010ö\\\u009f:!wÖ\u0014\u000bèªÑk\nE\u008d&\u001eÂ\u0095Vê\u009c;\u00928\t\u0084";
                                    int var3 = "ÚÑç²û\n\u0007|Nh7\u0010ö\\\u009f:!wÖ\u0014\u000bèªÑk\nE\u008d&\u001eÂ\u0095Vê\u009c;\u00928\t\u0084".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var40 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var27 = var4;
                                       var40 = var1++;
                                       long var54 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var69 = -1;

                                       while (true) {
                                          var72 = var54 ^ var19;
                                          switch (var69) {
                                             case 0:
                                                var27[var40] = var72;
                                                if (var0 >= var3) {
                                                   t = var4;
                                                   y = new Long[7];
                                                   D = b(28145, var19 ^ 8120020575305993943L);
                                                   int var28 = 551673630 + (char)-457;
                                                   var40 = -551673630 + -((char)-974);
                                                   int var56 = (int)var19;
                                                   c = DateTimeFormatter.ofPattern("HH:mm");
                                                   p = new MountISO885915();
                                                   v = MountSpotify.Inner_e.Z;
                                                   u = MountSpotify.Inner_e.Z;
                                                   k = 1.0F;
                                                   z = 2;
                                                   g = Long.MIN_VALUE;
                                                   n = new Matrix4f();
                                                   S = new Matrix4f();
                                                   B = -1.0F;
                                                   h = -1.0F;
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var27[var40] = var72;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "p°\u001b±\u0013&\u009dW4ùh¥è\u0000+s";
                                                var3 = "p°\u001b±\u0013&\u009dW4ùh¥è\u0000+s".length();
                                                var0 = 0;
                                          }

                                          int var42 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var42, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var27 = var4;
                                          var40 = var1++;
                                          var54 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var69 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var37] = var72;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "NÀÙ Ä\rX\u0088¼\u0087ÖkáËÛÍ";
                                 var9 = "NÀÙ Ä\rX\u0088¼\u0087ÖkáËÛÍ".length();
                                 var6 = 0;
                           }

                           int var39 = var6;
                           var6 += 8;
                           var11 = var8.substring(var39, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var10;
                           var37 = var7++;
                           var52 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var67 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var24);
                  break;
               default:
                  var17[var15++] = var66;
                  if ((var24 += var13) < var16) {
                     var13 = var14.charAt(var24);
                     continue label88;
                  }

                  var14 = "£\u0092Æçþ\u008bP\u008a\u0015\u001e\u0012¨ï\rÅÝ#\u0001fÍ\u008b\u0088\u0091\t¼ÿ@=\u0092\u000b\u0088;°";
                  var16 = "£\u0092Æçþ\u008bP\u008a\u0015\u001e\u0012¨ï\rÅÝ#\u0001fÍ\u008b\u0088\u0091\t¼ÿ@=\u0092\u000b\u0088;°".length();
                  var13 = 23;
                  var24 = -1;
            }

            var10000 = var14.substring(++var24, var24 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 12185) & 65535;
      if (f[var3] == null) {
         char[] var4 = e[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 204;
            case 1 -> 227;
            case 2 -> 212;
            case 3 -> 2;
            case 4 -> 120;
            case 5 -> 192;
            case 6 -> 27;
            case 7 -> 77;
            case 8 -> 237;
            case 9 -> 159;
            case 10 -> 48;
            case 11 -> 40;
            case 12 -> 178;
            case 13 -> 81;
            case 14 -> 136;
            case 15 -> 35;
            case 16 -> 72;
            case 17 -> 130;
            case 18 -> 102;
            case 19 -> 88;
            case 20 -> 19;
            case 21 -> 142;
            case 22 -> 38;
            case 23 -> 177;
            case 24 -> 22;
            case 25 -> 50;
            case 26 -> 161;
            case 27 -> 200;
            case 28 -> 59;
            case 29 -> 106;
            case 30 -> 4;
            case 31 -> 108;
            case 32 -> 15;
            case 33 -> 30;
            case 34 -> 216;
            case 35 -> 187;
            case 36 -> 91;
            case 37 -> 99;
            case 38 -> 205;
            case 39 -> 193;
            case 40 -> 9;
            case 41 -> 146;
            case 42 -> 1;
            case 43 -> 238;
            case 44 -> 150;
            case 45 -> 86;
            case 46 -> 244;
            case 47 -> 110;
            case 48 -> 12;
            case 49 -> 6;
            case 50 -> 118;
            case 51 -> 188;
            case 52 -> 127;
            case 53 -> 121;
            case 54 -> 217;
            case 55 -> 174;
            case 56 -> 124;
            case 57 -> 43;
            case 58 -> 253;
            case 59 -> 78;
            case 60 -> 93;
            case 61 -> 52;
            case 62 -> 114;
            case 63 -> 25;
            case 64 -> 74;
            case 65 -> 213;
            case 66 -> 232;
            case 67 -> 235;
            case 68 -> 42;
            case 69 -> 28;
            case 70 -> 46;
            case 71 -> 21;
            case 72 -> 89;
            case 73 -> 197;
            case 74 -> 26;
            case 75 -> 66;
            case 76 -> 57;
            case 77 -> 51;
            case 78 -> 196;
            case 79 -> 3;
            case 80 -> 230;
            case 81 -> 221;
            case 82 -> 100;
            case 83 -> 233;
            case 84 -> 144;
            case 85 -> 194;
            case 86 -> 211;
            case 87 -> 85;
            case 88 -> 145;
            case 89 -> 115;
            case 90 -> 240;
            case 91 -> 58;
            case 92 -> 236;
            case 93 -> 68;
            case 94 -> 82;
            case 95 -> 225;
            case 96 -> 155;
            case 97 -> 11;
            case 98 -> 41;
            case 99 -> 248;
            case 100 -> 95;
            case 101 -> 183;
            case 102 -> 172;
            case 103 -> 23;
            case 104 -> 169;
            case 105 -> 219;
            case 106 -> 49;
            case 107 -> 218;
            case 108 -> 165;
            case 109 -> 132;
            case 110 -> 231;
            case 111 -> 214;
            case 112 -> 84;
            case 113 -> 97;
            case 114 -> 0;
            case 115 -> 249;
            case 116 -> 181;
            case 117 -> 45;
            case 118 -> 223;
            case 119 -> 16;
            case 120 -> 152;
            case 121 -> 182;
            case 122 -> 24;
            case 123 -> 229;
            case 124 -> 137;
            case 125 -> 109;
            case 126 -> 164;
            case 127 -> 176;
            case 128 -> 34;
            case 129 -> 61;
            case 130 -> 13;
            case 131 -> 7;
            case 132 -> 222;
            case 133 -> 138;
            case 134 -> 234;
            case 135 -> 247;
            case 136 -> 163;
            case 137 -> 65;
            case 138 -> 62;
            case 139 -> 112;
            case 140 -> 148;
            case 141 -> 180;
            case 142 -> 117;
            case 143 -> 158;
            case 144 -> 191;
            case 145 -> 119;
            case 146 -> 76;
            case 147 -> 210;
            case 148 -> 157;
            case 149 -> 129;
            case 150 -> 14;
            case 151 -> 175;
            case 152 -> 69;
            case 153 -> 168;
            case 154 -> 47;
            case 155 -> 18;
            case 156 -> 101;
            case 157 -> 139;
            case 158 -> 94;
            case 159 -> 153;
            case 160 -> 184;
            case 161 -> 107;
            case 162 -> 83;
            case 163 -> 125;
            case 164 -> 17;
            case 165 -> 243;
            case 166 -> 67;
            case 167 -> 202;
            case 168 -> 128;
            case 169 -> 185;
            case 170 -> 215;
            case 171 -> 198;
            case 172 -> 134;
            case 173 -> 254;
            case 174 -> 116;
            case 175 -> 206;
            case 176 -> 36;
            case 177 -> 54;
            case 178 -> 135;
            case 179 -> 104;
            case 180 -> 170;
            case 181 -> 64;
            case 182 -> 147;
            case 183 -> 53;
            case 184 -> 37;
            case 185 -> 60;
            case 186 -> 56;
            case 187 -> 122;
            case 188 -> 111;
            case 189 -> 242;
            case 190 -> 189;
            case 191 -> 166;
            case 192 -> 246;
            case 193 -> 71;
            case 194 -> 123;
            case 195 -> 133;
            case 196 -> 207;
            case 197 -> 149;
            case 198 -> 250;
            case 199 -> 143;
            case 200 -> 208;
            case 201 -> 55;
            case 202 -> 228;
            case 203 -> 79;
            case 204 -> 90;
            case 205 -> 255;
            case 206 -> 245;
            case 207 -> 190;
            case 208 -> 75;
            case 209 -> 105;
            case 210 -> 252;
            case 211 -> 173;
            case 212 -> 92;
            case 213 -> 226;
            case 214 -> 96;
            case 215 -> 154;
            case 216 -> 220;
            case 217 -> 195;
            case 218 -> 20;
            case 219 -> 126;
            case 220 -> 141;
            case 221 -> 73;
            case 222 -> 171;
            case 223 -> 103;
            case 224 -> 32;
            case 225 -> 239;
            case 226 -> 167;
            case 227 -> 31;
            case 228 -> 113;
            case 229 -> 5;
            case 230 -> 10;
            case 231 -> 33;
            case 232 -> 39;
            case 233 -> 186;
            case 234 -> 8;
            case 235 -> 70;
            case 236 -> 140;
            case 237 -> 80;
            case 238 -> 98;
            case 239 -> 201;
            case 240 -> 162;
            case 241 -> 224;
            case 242 -> 131;
            case 243 -> 199;
            case 244 -> 29;
            case 245 -> 156;
            case 246 -> 151;
            case 247 -> 251;
            case 248 -> 63;
            case 249 -> 160;
            case 250 -> 87;
            case 251 -> 179;
            case 252 -> 44;
            case 253 -> 203;
            case 254 -> 241;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15882;
      if (o[var3] == null) {
         o[var3] = (int)(l[var3] ^ var1);
      }

      return o[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4592) & 32767;
      if (y[var3] == null) {
         y[var3] = t[var3] ^ var1;
      }

      return y[var3];
   }

   static record Inner_c(String p, String X, boolean n, long g, long I, boolean U, boolean J, String N) {
      private static final String[] a;
      private static final String[] b;

      boolean present() {
         return this.p != null && !this.p.isBlank();
      }

      static MountSpotify.Inner_c of(MountISO885916 var0, MountWindows var1, long var2, BufferedImage var4) {
         long var5 = 123370754236622L;
         if (var0 != null && !var0.title().isBlank()) {
            return new MountSpotify.Inner_c(
               dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(var0.title()),
               dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(var0.artist()),
               var0.playing(),
               var0.positionAt(var2),
               var0.durationMs(),
               var0.can(8),
               var0.can(4),
               ""
            );
         } else {
            String var8;
            switch (var1.health()) {
               case n:
                  int var10 = -2113634820 - -21743;
                  int var12 = -2113634820 - -2835;
                  int var14 = (int)var5;
                  var8 = "Windows player unavailable";
                  break;
               case F:
                  int var9 = -2113634820 - -21733;
                  int var11 = 2113634820 - 27463;
                  int var13 = (int)var5;
                  var8 = "Player not connected";
                  break;
               default:
                  int var10000 = -2113634820 - -21741;
                  int var10001 = 2113634820 - 27923;
                  int var10002 = (int)var5;
                  var8 = "Nothing playing";
            }

            String var7 = var8;
            return new MountSpotify.Inner_c("", "", false, 0L, 0L, false, false, var7);
         }
      }

      static String heading(float var0) {
         long var1 = 72844589726721L;
         String[] var10000;
         if (dev.purxiy.core.i18n.I18n.russian()) {
            var10000 = new String[]{"Ю", null, null, null, null, null, null, null};
            int var10003 = -1944423450 - -((char)-9663);
            int var10004 = -1944423450 - -((char)-4379);
            var10000[1] = "ЮЗ";
            var10000[2] = "З";
            var10003 = -1944423450 - -((char)-9668);
            var10004 = 1944423450 - (char)-10088;
            var10000[3] = "СЗ";
            var10000[4] = "С";
            var10003 = -1944423450 - -((char)-9670);
            var10004 = 1944423450 - (char)-19257;
            var10000[5] = "СВ";
            var10000[6] = "В";
            var10003 = -1944423450 - -((char)-9667);
            var10004 = -1944423450 - -((char)-10428);
            var10000[7] = "ЮВ";
         } else {
            var10000 = new String[]{"S", null, null, null, null, null, null, null};
            int var7 = -1944423450 - -((char)-9655);
            int var14 = 1944423450 - (char)-9107;
            int var21 = (int)var1;
            var10000[1] = "SW";
            var10000[2] = "W";
            var7 = -1944423450 - -((char)-9657);
            var14 = 1944423450 - (char)-27643;
            var21 = (int)var1;
            var10000[3] = "NW";
            var10000[4] = "N";
            var7 = -1944423450 - -((char)-9665);
            var14 = -1944423450 - -((char)-21437);
            var21 = (int)var1;
            var10000[5] = "NE";
            var10000[6] = "E";
            var7 = -1944423450 - -((char)-9669);
            var14 = 1944423450 - (char)-7076;
            var21 = (int)var1;
            var10000[7] = "SE";
         }

         String[] var3 = var10000;
         return var3[Math.floorMod(Math.round(var0 / 45.0F), 8)];
      }

      public String title() {
         return this.p;
      }

      public String artist() {
         return this.X;
      }

      public boolean playing() {
         return this.n;
      }

      public long positionMs() {
         return this.g;
      }

      public long durationMs() {
         return this.I;
      }

      public boolean previous() {
         return this.U;
      }

      public boolean next() {
         return this.J;
      }

      public String idle() {
         return this.N;
      }
      static {
         _vf_static: {
         String[] var5 = new String[11];
         int var3 = 0;
         String var2 = "Зќ\u000fC\u0019îTã\u0014Û\u000b\u0087\\r¾ÿkÖ\u0002ih\u001a\u0094Ô4'çî\u0089n[ðé+\u0080ÅóöAùP\u0086_ûÉ\u0089\u0085×\u0002ӋХ\u0002ӔҐ\u0002'\u0093\u0002ҼҰ\u0002¶\u000b";
         int var4 = "Зќ\u000fC\u0019îTã\u0014Û\u000b\u0087\\r¾ÿkÖ\u0002ih\u001a\u0094Ô4'çî\u0089n[ðé+\u0080ÅóöAùP\u0086_ûÉ\u0089\u0085×\u0002ӋХ\u0002ӔҐ\u0002'\u0093\u0002ҼҰ\u0002¶\u000b"
            .length();
         char var1 = 2;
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
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 73;
                        case 1 -> 15;
                        case 2 -> 92;
                        case 3 -> 124;
                        case 4 -> 38;
                        case 5 -> 26;
                        default -> 64;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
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
                        b = new String[11];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "®Ù\u009b>öv³\u0096:px:Ñ¢Ü\u0095.\u0092\u0002Y\u00028w";
                     var4 = "®Ù\u009b>öv³\u0096:px:Ñ¢Ü\u0095.\u0092\u0002Y\u00028w".length();
                     var1 = 20;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -19930) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 14;
               case 1 -> 32;
               case 2 -> 40;
               case 3 -> 52;
               case 4 -> 249;
               case 5 -> 236;
               case 6 -> 155;
               case 7 -> 61;
               case 8 -> 48;
               case 9 -> 241;
               case 10 -> 251;
               case 11 -> 105;
               case 12 -> 157;
               case 13 -> 74;
               case 14 -> 239;
               case 15 -> 57;
               case 16 -> 227;
               case 17 -> 10;
               case 18 -> 21;
               case 19 -> 214;
               case 20 -> 165;
               case 21 -> 67;
               case 22 -> 201;
               case 23 -> 235;
               case 24 -> 128;
               case 25 -> 164;
               case 26 -> 53;
               case 27 -> 110;
               case 28 -> 76;
               case 29 -> 193;
               case 30 -> 11;
               case 31 -> 219;
               case 32 -> 186;
               case 33 -> 116;
               case 34 -> 123;
               case 35 -> 92;
               case 36 -> 72;
               case 37 -> 245;
               case 38 -> 160;
               case 39 -> 171;
               case 40 -> 202;
               case 41 -> 34;
               case 42 -> 243;
               case 43 -> 113;
               case 44 -> 28;
               case 45 -> 97;
               case 46 -> 20;
               case 47 -> 161;
               case 48 -> 64;
               case 49 -> 83;
               case 50 -> 115;
               case 51 -> 42;
               case 52 -> 62;
               case 53 -> 95;
               case 54 -> 134;
               case 55 -> 49;
               case 56 -> 170;
               case 57 -> 248;
               case 58 -> 192;
               case 59 -> 223;
               case 60 -> 58;
               case 61 -> 84;
               case 62 -> 68;
               case 63 -> 47;
               case 64 -> 73;
               case 65 -> 209;
               case 66 -> 183;
               case 67 -> 211;
               case 68 -> 149;
               case 69 -> 244;
               case 70 -> 17;
               case 71 -> 216;
               case 72 -> 18;
               case 73 -> 237;
               case 74 -> 118;
               case 75 -> 228;
               case 76 -> 152;
               case 77 -> 25;
               case 78 -> 75;
               case 79 -> 122;
               case 80 -> 146;
               case 81 -> 162;
               case 82 -> 138;
               case 83 -> 210;
               case 84 -> 229;
               case 85 -> 196;
               case 86 -> 29;
               case 87 -> 137;
               case 88 -> 205;
               case 89 -> 242;
               case 90 -> 112;
               case 91 -> 190;
               case 92 -> 50;
               case 93 -> 45;
               case 94 -> 90;
               case 95 -> 13;
               case 96 -> 173;
               case 97 -> 136;
               case 98 -> 172;
               case 99 -> 141;
               case 100 -> 3;
               case 101 -> 220;
               case 102 -> 6;
               case 103 -> 253;
               case 104 -> 255;
               case 105 -> 65;
               case 106 -> 169;
               case 107 -> 208;
               case 108 -> 212;
               case 109 -> 148;
               case 110 -> 130;
               case 111 -> 156;
               case 112 -> 31;
               case 113 -> 213;
               case 114 -> 194;
               case 115 -> 56;
               case 116 -> 81;
               case 117 -> 180;
               case 118 -> 145;
               case 119 -> 119;
               case 120 -> 217;
               case 121 -> 46;
               case 122 -> 131;
               case 123 -> 4;
               case 124 -> 114;
               case 125 -> 38;
               case 126 -> 246;
               case 127 -> 5;
               case 128 -> 144;
               case 129 -> 121;
               case 130 -> 127;
               case 131 -> 79;
               case 132 -> 9;
               case 133 -> 2;
               case 134 -> 133;
               case 135 -> 104;
               case 136 -> 27;
               case 137 -> 71;
               case 138 -> 140;
               case 139 -> 147;
               case 140 -> 221;
               case 141 -> 252;
               case 142 -> 129;
               case 143 -> 30;
               case 144 -> 254;
               case 145 -> 100;
               case 146 -> 108;
               case 147 -> 139;
               case 148 -> 77;
               case 149 -> 232;
               case 150 -> 189;
               case 151 -> 197;
               case 152 -> 142;
               case 153 -> 200;
               case 154 -> 69;
               case 155 -> 117;
               case 156 -> 59;
               case 157 -> 199;
               case 158 -> 111;
               case 159 -> 238;
               case 160 -> 177;
               case 161 -> 158;
               case 162 -> 218;
               case 163 -> 198;
               case 164 -> 225;
               case 165 -> 154;
               case 166 -> 44;
               case 167 -> 93;
               case 168 -> 206;
               case 169 -> 178;
               case 170 -> 102;
               case 171 -> 66;
               case 172 -> 224;
               case 173 -> 33;
               case 174 -> 182;
               case 175 -> 153;
               case 176 -> 184;
               case 177 -> 22;
               case 178 -> 167;
               case 179 -> 203;
               case 180 -> 179;
               case 181 -> 233;
               case 182 -> 91;
               case 183 -> 96;
               case 184 -> 89;
               case 185 -> 250;
               case 186 -> 163;
               case 187 -> 23;
               case 188 -> 24;
               case 189 -> 234;
               case 190 -> 26;
               case 191 -> 54;
               case 192 -> 35;
               case 193 -> 37;
               case 194 -> 191;
               case 195 -> 51;
               case 196 -> 70;
               case 197 -> 230;
               case 198 -> 175;
               case 199 -> 204;
               case 200 -> 41;
               case 201 -> 16;
               case 202 -> 94;
               case 203 -> 240;
               case 204 -> 132;
               case 205 -> 19;
               case 206 -> 7;
               case 207 -> 78;
               case 208 -> 181;
               case 209 -> 125;
               case 210 -> 63;
               case 211 -> 88;
               case 212 -> 87;
               case 213 -> 247;
               case 214 -> 106;
               case 215 -> 151;
               case 216 -> 101;
               case 217 -> 174;
               case 218 -> 15;
               case 219 -> 82;
               case 220 -> 150;
               case 221 -> 55;
               case 222 -> 143;
               case 223 -> 60;
               case 224 -> 166;
               case 225 -> 120;
               case 226 -> 12;
               case 227 -> 99;
               case 228 -> 195;
               case 229 -> 226;
               case 230 -> 86;
               case 231 -> 188;
               case 232 -> 103;
               case 233 -> 36;
               case 234 -> 222;
               case 235 -> 98;
               case 236 -> 124;
               case 237 -> 215;
               case 238 -> 231;
               case 239 -> 135;
               case 240 -> 1;
               case 241 -> 109;
               case 242 -> 207;
               case 243 -> 159;
               case 244 -> 39;
               case 245 -> 126;
               case 246 -> 185;
               case 247 -> 85;
               case 248 -> 107;
               case 249 -> 80;
               case 250 -> 8;
               case 251 -> 176;
               case 252 -> 43;
               case 253 -> 168;
               case 254 -> 187;
               default -> 0;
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

   private static enum Inner_e {
      Z(),
      W(),
      V(),
      q;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "&\"Yak\u0004*?]r";
         int var5 = "&\"Yak\u0004*?]r".length();
         char var2 = 5;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_3 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_3 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 98;
                        case 1 -> 112;
                        case 2 -> 16;
                        case 3 -> 55;
                        case 4 -> 46;
                        case 5 -> 67;
                        default -> 18;
                     });
                     var6++;
                     if (_vf_len_3 == 0) {
                        var10004 = _vf_len_3;
                        var30 = var22;
                     } else {
                        if (_vf_len_3 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "/1@\u0005/%C~m";
                     var5 = "/1@\u0005/%C~m".length();
                     var2 = 3;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   private static record Inner_q(float q, float H, float i, float f) {
      boolean has(float var1, float var2) {
         return var1 >= this.q && var2 >= this.H && var1 <= this.q + this.i && var2 <= this.H + this.f;
      }

      public float x() {
         return this.q;
      }

      public float y() {
         return this.H;
      }

      public float w() {
         return this.i;
      }

      public float h() {
         return this.f;
      }
   }
}
