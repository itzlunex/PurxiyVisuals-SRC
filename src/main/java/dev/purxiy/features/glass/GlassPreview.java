package dev.purxiy.features.glass;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import java.util.Set;
import net.minecraft.class_10444;
import net.minecraft.class_1068;
import net.minecraft.class_12249;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_6367;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class GlassPreview {
   private static final float n = 38.0F;
   private static final float g = 196.0F;
   public static final float x = 242.0F;
   private static final int y;
   private static final int L = -1;
   private static final float X;
   private static final GlassPurxiyGlass z;
   private static final GlassISO88591 J;
   private static final GlassHelper_N N;
   private static final class_10444 W;
   private static final Matrix4f l;
   private static final Matrix4f m;
   @Nullable
   private static class_6367 b;
   @Nullable
   private static GpuBuffer Y;
   @Nullable
   private static ByteBuffer r;
   @Nullable
   private static class_591 Q;
   private static Set<class_630> q;
   @Nullable
   private static class_1799 d;
   @Nullable
   private static String v;
   private final AssetHelper_O O = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private float w;
   private float a;
   private float o;
   private boolean i;
   private double h;
   private float U = -0.45F;
   private boolean H;
   private float K;
   private float t;
   private static final String[] c;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] j;
   private static final long k;

   public GlassPreview(GlassModule var1) {
      N.r = new float[24];
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 132387511753351L;
      long var10001 = var6 ^ 109092354758636L;
      int var8 = (int)((var6 ^ 109092354758636L) >>> 48);
      int var9 = (int)((var6 ^ 109092354758636L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      this.w = var2;
      this.a = var3;
      this.o = var4;
      this.i = var5 && !var1.masked();
      GfxAlphaDepth var11 = var1.canvas;
      var11.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Preview", var2, var3 + 13.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var11.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "Drag to turn", var2 + var4, var3 + 15.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, FontMode.TOP);
      float var12 = var3 + 38.0F;
      boolean var13 = this.i && var1.hover(this.O, var2, var12, var4, 196.0F, this.H ? dev.purxiy.ui.canvas.UiCanvas.e.MOVE : dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float var14 = this.O.target(!var13 && !this.H ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
      float var15 = Math.min(var1.dt, 0.1F);
      this.h += (double)var15;
      this.t = this.H ? 0.0F : this.t + var15;
      if (this.t > 1.2F) {
         this.U = this.U + var15 * 0.38F * Math.min(1.0F, (this.t - 1.2F) / 0.8F);
      }

      var11.roundRect(var2, var12, var4, 196.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031));
      float var16 = var2 + 3.0F;
      float var17 = var12 + 3.0F;
      float var18 = var4 - 6.0F;
      float var19 = 190.0F;
      var11.pushClip(var16, var17, var18, var19, 9.0F);
      this.O((short)var8, var11, var16, var17, var9, var18, (char)var10, var19);
      var11.popClip();
      var11.roundRectOutline(var2, var12, var4, 196.0F, 12.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.14F + var14 * 0.22F));
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      float var4 = this.a + 38.0F;
      if (this.i && var3 == 0 && !(var1 < this.w) && !(var1 >= this.w + this.o) && !(var2 < var4) && !(var2 >= var4 + 196.0F)) {
         this.H = true;
         this.K = var1;
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.H) {
         this.U = this.U + (var1 - this.K) * 0.013F;
         this.K = var1;
      }
   }

   public void mouseUp() {
      this.H = false;
   }
   private void O(short var1, GfxAlphaDepth var2, float var3, float var4, int var5, float var6, char var7, float var8) {
      int var45 = 0;
      long var9 = (long)var1 << 48 | (long)var5 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      long var11 = var9 ^ 94758183708643L;
      long var10001 = var9 ^ 89713230140055L;
      int var13 = (int)((var9 ^ 89713230140055L) >>> 32);
      int var14 = (int)((var9 ^ 89713230140055L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var9 ^ 45782084699324L;
      long var18 = var9 ^ 73666398077368L;
      boolean var20 = false;

      Throwable var10000 = null;
      label116: {
         GpuDevice var21;
         try {
            label111: {
               label110: {
                  var21 = RenderSystem.getDevice();
                  boolean var37 = dev.purxiy.features.glass.GlassPurxiyGlass.ready();
                  if (var5 > 0) {
                     if (!var37) {
                        break label110;
                     }

                     var37 = var21.precompilePipeline(dev.purxiy.features.glass.GlassPipeline.I).isValid();
                  }

                  if (var37 && this.U(var11)) {
                     break label111;
                  }
               }

               var2.roundRectGradient(
                  var3,
                  var4,
                  var6,
                  var8,
                  9.0F,
                  90.0F,
                  dev.purxiy.ui.theme.ThemeUniforms.tint(a(16799, 215120853573793475L ^ var9)),
                  dev.purxiy.ui.theme.ThemeUniforms.tint(a(19600, 6064692927278840781L ^ var9))
               );
               return;
            }
         } catch (RuntimeException var35) {
            var10000 = var35;
            boolean var42 = false;
            break label116;
         }

         try {
            int var24;
            int var25;
            label123: {
               float var22 = (float)Math.hypot((double)var2.transform().m00(), (double)var2.transform().m01());
               float var23 = Math.max(0.5F, var2.pixelScale() * var22);
               var24 = Math.max(1, Math.round(var6 * var23));
               var25 = Math.max(1, Math.round(var8 * var23));
               class_6367 var38 = b;
               boolean var44 = false;
               if (var7 > 0) {
                  if (true) {
                     if (b == null) {
                        b = new class_6367(a(711841170 + 29343, -711841170 + -24574, (int)var9), var24, var25, false);
                        break label123;
                     }

                     var38 = b;
                  }

                  var44 = false;
               }

               label97: {
                  label96:
                  if (!var44) {
                     if (var38.field_1482 == var24) {
                        var38 = b;
                        var45 = 0;
                        if (var5 <= 0) {
                           break label97;
                        }

                        if (false) {
                           break label96;
                        }

                        if (b.field_1481 == var25) {
                           break label123;
                        }
                     }

                     var38 = b;
                  }

                  var45 = var24;
               }

               var38.method_1234(var45, var25);
            }

            if (Y == null) {
               Y = var21.createBuffer(
                  dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1384885620 - (char)-24344, 1384885620 - 20129, (int)var16)),
                  a(19587, 2894936852799126491L ^ var9),
                  k
               );
               r = MemoryUtil.memAlloc(a(17531, 4976330408056648482L ^ var9));
            }

            CommandEncoder var26 = var21.createCommandEncoder();
            var26.writeToBuffer(Y.slice(), Std140Builder.intoBuffer(r.clear()).putVec4((float)var24, (float)var25, (float)(this.h % 3600.0), 0.0F).get());
            GpuBuffer var27 = dev.purxiy.ui.theme.ThemeUniforms.uniforms();
            RenderPass var28 = var26.createRenderPass(
               () -> a(-518906130 - -((char)-5472), 518906130 - (char)-3254, (int)var18),
               b.method_71639(),
               OptionalInt.of(a(14541, 7547201076001771415L ^ var9))
            );
            if (var7 >= 0) {
               try {
                  var28.setPipeline(dev.purxiy.features.glass.GlassPipeline.I);
                  var28.setUniform(a(711841170 + 29349, -711841170 + -((char)-23648), (int)var9), Y);
                  if (false) {
                     return;
                  }

                  var28.setUniform(a(711841170 + 29356, 711841170 + 22233, (int)var9), var27);
                  if (var1 < 0) {
                     return;
                  }

                  int var41 = 711841170 + 29347;
                  var28.draw(0, 3);
                  dev.purxiy.features.glass.GlassMirrorCapture.metric(a(var41, 711841170 + (char)-31930, (int)var9));
               } catch (Throwable var33) {
                  label69: {
                     RenderPass var39 = var28;
                     if (var1 >= 0) {
                        if (var28 == null) {
                           throw var33;
                        }

                        try {
                           var39 = var28;
                        } catch (Throwable var32) {
                           var10000 = var32;
                           boolean var46 = false;
                           break label69;
                        }
                     }

                     try {
                        var39.close();
                        throw var33;
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var47 = false;
                     }
                  }

                  Throwable var30 = var10000;
                  var33.addSuppressed(var30);
                  throw var33;
               }
            }

            if (var28 != null) {
               var28.close();
            }

            this.A(var13, (short)var14, var6 / var8, (char)var15);
            z.draw(J, b.method_30277(), b.method_71639(), var24, var25, N, null, null);
            var2.image(
               b.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, var3, var4, var6, var8, 0.0F, 1.0F, 1.0F, 0.0F, 9.0F, -1
            );
            v = null;
            return;
         } catch (RuntimeException var34) {
            var10000 = var34;
            boolean var43 = false;
         }
      }

      RuntimeException var36 = (RuntimeException)var10000;
      if (!var36.toString().equals(v)) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(711841170 + 29345, -711841170 + -20378, (int)var9), var36);
      }

      v = var36.toString();
   }

   private boolean U(long var1) {
      class_310 var4;
      label22: {
         boolean var3 = false;
         var4 = class_310.method_1551();
         if (true) {
            class_591 var10000 = Q;
            if (var1 >= 1L) {
               if (Q != null) {
                  break label22;
               }

               Q = new class_591(var4.method_31974().method_32072(class_5602.field_27577), false);
               var10000 = Q;
            }

            q = Set.of(var10000.field_3394, Q.field_3483, Q.field_3484, Q.field_3486, Q.field_3482, Q.field_3479);
         }

         d = new class_1799(class_1802.field_8802);
      }

      float var5 = (float)this.h;
      J.reset();
      class_591 var6 = Q;
      var6.method_63514();
      var6.field_3398.field_3675 = 0.22F * (float)Math.sin((double)(var5 * 0.43F));
      var6.field_3398.field_3654 = 0.06F + 0.05F * (float)Math.sin((double)(var5 * 0.61F));
      float var7 = 0.05F * (float)Math.sin((double)(var5 * 1.3F));
      var6.field_3401.field_3674 = 0.07F + var7;
      var6.field_27433.field_3674 = -0.07F - var7;
      var6.field_3401.field_3654 = 0.04F * (float)Math.sin((double)(var5 * 0.9F));
      var6.field_27433.field_3654 = -0.04F * (float)Math.sin((double)(var5 * 0.9F));
      class_4587 var8 = new class_4587();
      var8.method_22907(class_7833.field_40716.rotation(this.U + (float) Math.PI));
      var8.method_22905(-1.0F, -1.0F, 1.0F);
      var8.method_46416(0.0F, -1.501F, 0.0F);
      class_1921 var9 = class_12249.method_76000(class_1068.method_4649());
      J.part(var6.method_63512(), var8, var9, null, -1, 1, 0, q);
      var4.method_65386().method_65598(W, d, class_811.field_4318, var4.field_1687, null, 0);
      var8 = new class_4587();
      var8.method_46416(1.32F, 0.86F + 0.07F * (float)Math.sin((double)(var5 * 1.4F)), 0.1F);
      var8.method_22907(class_7833.field_40716.rotation(var5 * 0.8F));
      var8.method_22907(class_7833.field_40718.rotationDegrees(-35.0F));
      var8.method_22905(2.1F, 2.1F, 2.1F);
      W.method_65604(var8, dev.purxiy.features.glass.GlassArmor.into(J, 2), -1, class_4608.field_21444, 0);
      return !J.isEmpty();
   }

   private void A(int var1, short var2, float var3, char var4) {
      long var5 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var7 = var5 ^ 138116578052995L;
      m.setPerspective(X, var3, 0.1F, 40.0F);
      l.setLookAt(0.1F, 1.25F, 5.6F, 0.52F, 0.95F, 0.0F, 0.0F, 1.0F, 0.0F);
      GlassHelper_N var9 = N;
      var9.y = true;
      var9.E.set(l);
      var9.k.set(m);
      var9.k.invert(var9.X);
      l.transformDirection(var9.n.set(0.0F, 1.0F, 0.0F)).normalize();
      var9.q.set(1.0F, 0.0F, 0.0F);
      var9.v.set(-2.6F, 3.1F, 0.8F);
      var9.N.set(3.2F, 0.7F, 0.2F);
      l.transformDirection(var9.B.set(0.9F, 0.85F, 0.75F)).normalize();
      var9.U = 0.55F;
      var9.w[0] = 0.93F;
      var9.w[1] = 0.86F;
      var9.w[2] = 1.0F;
      var9.I[0] = 0.09F;
      var9.I[1] = 0.07F;
      var9.I[2] = 0.17F;
      var9.e[0] = 0.42F;
      var9.e[1] = 0.31F;
      var9.e[2] = 0.66F;
      var9.Q = 0.0F;
      var9.o = 0.55F;
      var9.V = 0.36F;
      var9.b = (float)(this.h % 3600.0);
      dev.purxiy.features.glass.GlassMirrorCapture.look(var9);
      float[] var10 = var9.r;
      i(var10, 1, 0.0F, var7, 0.95F, 0.0F, 1.0F, 0.13F);
      i(var10, 2, 1.32F, var7, 0.86F, 0.1F, 0.45F, 0.61F);
      var9.T = a(13837, 1031450515348607937L ^ var5);
   }

   private static void i(float[] var0, int var1, float var2, long var3, float var5, float var6, float var7, float var8) {
      int var11;
      float[] var10000;
      int var10001;
      float var10002;
      label17: {
         Vector3f var10 = l.transformPosition(new Vector3f(var2, var5, var6));
         var11 = var1 * a(12027, 6873115325876191421L ^ var3);
         var0[var11] = var10.x;
         boolean var9 = false;
         var10000 = var0;
         if (var3 > 1L) {
            var10001 = var11 + 1;
            var10002 = var10.y;
            if (var9) {
               break label17;
            }

            var0[var10001] = var10.y;
            var0[var11 + 2] = var10.z;
            var0[var11 + 3] = var7;
            var0[var11 + 4] = 0.0F;
            var0[var11 + 5] = var8;
            var10000 = var0;
         }

         var10001 = var11 + a(27116, 5654558133495990183L ^ var3);
         var10002 = var1 == 2 ? 1.0F : 0.0F;
      }

      var10000[var10001] = var10002;
      var0[var11 + a(28038, 7872212514110374860L ^ var3)] = 0.0F;
   }
   static {
      long var13 = 46841948095772L;
      String[] var11 = new String[10];
      int var9 = 0;
      String var8 = "\"rt6ê.A¤UfãÃ§mò\u0083\f\u000bm´<,âá\u001a%\n\f¢W\u001då\u000b\u00adi\u001d\u001d\u0007¤k³üç¤·\u0005÷¨o\u0085ÿ\fë!È¤E\u008d\u009b;°.EA%Á#\b\u001cek°\fks$a_9í\tïZ\u0011\u009e³y\bM4'¡\u001a/¡_g\u009bX¦\u009d{\u001a½\u008a\u0087)\u0094Í\u008eØ¬éÜ2@S\u000eD\u0093ó\u009e«BÏ-\u009dãª\u0014\"\u0014túê·A\u0097U\u0000ã\u000f§ôò°\fmmx";
      int var10 = "\"rt6ê.A¤UfãÃ§mò\u0083\f\u000bm´<,âá\u001a%\n\f¢W\u001då\u000b\u00adi\u001d\u001d\u0007¤k³üç¤·\u0005÷¨o\u0085ÿ\fë!È¤E\u008d\u009b;°.EA%Á#\b\u001cek°\fks$a_9í\tïZ\u0011\u009e³y\bM4'¡\u001a/¡_g\u009bX¦\u009d{\u001a½\u008a\u0087)\u0094Í\u008eØ¬éÜ2@S\u000eD\u0093ó\u009e«BÏ-\u009dãª\u0014\"\u0014túê·A\u0097U\u0000ã\u000f§ôò°\fmmx"
         .length();
      char var7 = 26;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var36 = var22;
               int _vf_len_1 = var10003;
               char[] var48;
               int var10004;
               if (var10003 <= 1) {
                  var48 = var22;
                  var10004 = var12;
               } else {
                  var36 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var48 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var48[var10004] = (char)(var48[var10004] ^ switch (var12 % 7) {
                     case 0 -> 88;
                     case 1 -> 119;
                     case 2 -> 19;
                     case 3 -> 53;
                     case 4 -> 83;
                     case 5 -> 64;
                     default -> 18;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var48 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var48 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var55 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var55;
                  if ((var17 += var7) >= var10) {
                     break label70;
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  }
                  var11[var9++] = var55;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u009cw£\u0096\u0010:j)Ã5\u000f\u0007\u0096\u0003Ññ«\u0005>";
                  var10 = "\u009cw£\u0096\u0010:j)Ã5\u000f\u0007\u0096\u0003Ññ«\u0005>".length();
                  var7 = 11;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }

                     c = var11;
                     e = new String[10];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "ÙÀ\u0098Òwµ\t\"ÏFàgX´\u0087à\\nÌ\"\u0019\f{EOEy\u0014.{ó$ÞÑO§\u001cKÖÂyr8\u001bswÒ¨\\x\u0091\u008aÅpú¯Âò¤¹Ú*è\u0085";
                     int var3 = "ÙÀ\u0098Òwµ\t\"ÏFàgX´\u0087à\\nÌ\"\u0019\f{EOEy\u0014.{ó$ÞÑO§\u001cKÖÂyr8\u001bswÒ¨\\x\u0091\u008aÅpú¯Âò¤¹Ú*è\u0085".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var42 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var56 = -1;

                        while (true) {
                           long var60 = var42 ^ var13;
                           switch (var56) {
                              case 0:
                                 var19[var29] = var60;
                                 if (var0 >= var3) {
                                    f = var4;
                                    j = new Integer[10];
                                    short var20 = 26775;
                                    y = -4222985;
                                    long var44 = 46841948095756L ^ var13;
                                    byte var33 = -1;
                                    k = var44;
                                    X = (float)Math.toRadians(24.0);
                                    int var45 = -1034797650 - -((char)-32102);
                                    int var58 = -1034797650 - -((char)-15936);
                                    int var61 = (int)var13;
                                    z = new GlassPurxiyGlass("preview");
                                    J = new GlassISO88591();
                                    N = new GlassHelper_N();
                                    W = new class_10444();
                                    l = new Matrix4f();
                                    m = new Matrix4f();
                                    q = Set.of();
                                    break label44;
                                 }
                                 break;
                              default:
                                 var19[var29] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "hðØ¯\u001dÉØDPC\u008b\u0089ë¼\u0011Ö";
                                 var3 = "hðØ¯\u001dÉØDPC\u008b\u0089ë¼\u0011Ö".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var42 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var56 = 0;
                        }
                     }
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31395) & 65535;
      if (e[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 73;
            case 1 -> 89;
            case 2 -> 42;
            case 3 -> 39;
            case 4 -> 181;
            case 5 -> 120;
            case 6 -> 2;
            case 7 -> 199;
            case 8 -> 107;
            case 9 -> 165;
            case 10 -> 57;
            case 11 -> 182;
            case 12 -> 223;
            case 13 -> 103;
            case 14 -> 46;
            case 15 -> 33;
            case 16 -> 35;
            case 17 -> 98;
            case 18 -> 111;
            case 19 -> 76;
            case 20 -> 198;
            case 21 -> 190;
            case 22 -> 70;
            case 23 -> 64;
            case 24 -> 65;
            case 25 -> 63;
            case 26 -> 11;
            case 27 -> 228;
            case 28 -> 200;
            case 29 -> 161;
            case 30 -> 18;
            case 31 -> 47;
            case 32 -> 194;
            case 33 -> 113;
            case 34 -> 53;
            case 35 -> 247;
            case 36 -> 72;
            case 37 -> 68;
            case 38 -> 119;
            case 39 -> 177;
            case 40 -> 225;
            case 41 -> 204;
            case 42 -> 245;
            case 43 -> 127;
            case 44 -> 240;
            case 45 -> 23;
            case 46 -> 21;
            case 47 -> 144;
            case 48 -> 175;
            case 49 -> 160;
            case 50 -> 218;
            case 51 -> 5;
            case 52 -> 149;
            case 53 -> 141;
            case 54 -> 132;
            case 55 -> 226;
            case 56 -> 45;
            case 57 -> 40;
            case 58 -> 158;
            case 59 -> 26;
            case 60 -> 30;
            case 61 -> 38;
            case 62 -> 87;
            case 63 -> 10;
            case 64 -> 126;
            case 65 -> 16;
            case 66 -> 163;
            case 67 -> 9;
            case 68 -> 171;
            case 69 -> 36;
            case 70 -> 61;
            case 71 -> 176;
            case 72 -> 236;
            case 73 -> 217;
            case 74 -> 215;
            case 75 -> 156;
            case 76 -> 24;
            case 77 -> 25;
            case 78 -> 3;
            case 79 -> 74;
            case 80 -> 142;
            case 81 -> 150;
            case 82 -> 14;
            case 83 -> 213;
            case 84 -> 146;
            case 85 -> 193;
            case 86 -> 27;
            case 87 -> 50;
            case 88 -> 184;
            case 89 -> 91;
            case 90 -> 117;
            case 91 -> 112;
            case 92 -> 140;
            case 93 -> 99;
            case 94 -> 105;
            case 95 -> 56;
            case 96 -> 114;
            case 97 -> 20;
            case 98 -> 205;
            case 99 -> 174;
            case 100 -> 125;
            case 101 -> 221;
            case 102 -> 43;
            case 103 -> 145;
            case 104 -> 135;
            case 105 -> 169;
            case 106 -> 216;
            case 107 -> 189;
            case 108 -> 179;
            case 109 -> 86;
            case 110 -> 155;
            case 111 -> 19;
            case 112 -> 230;
            case 113 -> 159;
            case 114 -> 172;
            case 115 -> 93;
            case 116 -> 234;
            case 117 -> 80;
            case 118 -> 37;
            case 119 -> 81;
            case 120 -> 153;
            case 121 -> 192;
            case 122 -> 241;
            case 123 -> 49;
            case 124 -> 102;
            case 125 -> 6;
            case 126 -> 88;
            case 127 -> 227;
            case 128 -> 170;
            case 129 -> 71;
            case 130 -> 222;
            case 131 -> 13;
            case 132 -> 244;
            case 133 -> 22;
            case 134 -> 235;
            case 135 -> 220;
            case 136 -> 67;
            case 137 -> 239;
            case 138 -> 137;
            case 139 -> 115;
            case 140 -> 196;
            case 141 -> 58;
            case 142 -> 143;
            case 143 -> 4;
            case 144 -> 15;
            case 145 -> 96;
            case 146 -> 224;
            case 147 -> 123;
            case 148 -> 55;
            case 149 -> 249;
            case 150 -> 85;
            case 151 -> 248;
            case 152 -> 206;
            case 153 -> 246;
            case 154 -> 59;
            case 155 -> 106;
            case 156 -> 229;
            case 157 -> 122;
            case 158 -> 219;
            case 159 -> 124;
            case 160 -> 166;
            case 161 -> 238;
            case 162 -> 75;
            case 163 -> 185;
            case 164 -> 1;
            case 165 -> 129;
            case 166 -> 12;
            case 167 -> 41;
            case 168 -> 191;
            case 169 -> 54;
            case 170 -> 251;
            case 171 -> 243;
            case 172 -> 48;
            case 173 -> 128;
            case 174 -> 201;
            case 175 -> 232;
            case 176 -> 134;
            case 177 -> 118;
            case 178 -> 157;
            case 179 -> 34;
            case 180 -> 133;
            case 181 -> 28;
            case 182 -> 211;
            case 183 -> 109;
            case 184 -> 195;
            case 185 -> 95;
            case 186 -> 173;
            case 187 -> 104;
            case 188 -> 151;
            case 189 -> 29;
            case 190 -> 51;
            case 191 -> 209;
            case 192 -> 203;
            case 193 -> 131;
            case 194 -> 242;
            case 195 -> 77;
            case 196 -> 108;
            case 197 -> 136;
            case 198 -> 100;
            case 199 -> 138;
            case 200 -> 82;
            case 201 -> 130;
            case 202 -> 110;
            case 203 -> 164;
            case 204 -> 231;
            case 205 -> 0;
            case 206 -> 180;
            case 207 -> 69;
            case 208 -> 168;
            case 209 -> 8;
            case 210 -> 31;
            case 211 -> 197;
            case 212 -> 62;
            case 213 -> 17;
            case 214 -> 32;
            case 215 -> 237;
            case 216 -> 210;
            case 217 -> 183;
            case 218 -> 212;
            case 219 -> 207;
            case 220 -> 90;
            case 221 -> 148;
            case 222 -> 139;
            case 223 -> 83;
            case 224 -> 97;
            case 225 -> 255;
            case 226 -> 52;
            case 227 -> 188;
            case 228 -> 233;
            case 229 -> 79;
            case 230 -> 178;
            case 231 -> 116;
            case 232 -> 162;
            case 233 -> 7;
            case 234 -> 202;
            case 235 -> 66;
            case 236 -> 101;
            case 237 -> 78;
            case 238 -> 254;
            case 239 -> 92;
            case 240 -> 152;
            case 241 -> 253;
            case 242 -> 154;
            case 243 -> 60;
            case 244 -> 147;
            case 245 -> 94;
            case 246 -> 214;
            case 247 -> 121;
            case 248 -> 186;
            case 249 -> 250;
            case 250 -> 84;
            case 251 -> 252;
            case 252 -> 208;
            case 253 -> 44;
            case 254 -> 187;
            default -> 167;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31280;
      if (j[var3] == null) {
         j[var3] = (int)(f[var3] ^ var1);
      }

      return j[var3];
   }
}
