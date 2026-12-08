package dev.purxiy.features.trail;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import javax.annotation.Nullable;

public final class TrailChooseALook {
   private static final int D;
   private static final float J = 8.0F;
   private static final float a = 51.0F;
   private static final float W = 94.0F;
   private static final float T = 121.0F;
   private static final int o;
   public static final float O = 307.0F;
   private static final TrailStyle[] k;
   private static final class_6367[] Q;
   private static final TrailPipeline.Inner_i[] U;
   private static final TrailISO885912 L;
   private final TrailModule K;
   private final Object[] e;
   private final TrailChooseALook.m[] y;
   private final int[] x;
   private float M;
   private float j;
   private float V;
   private boolean p;
   private static final String[] b;
   private static final String[] c;

   public TrailChooseALook(TrailModule var1) {
      this.e = new Object[k.length];
      this.y = new TrailChooseALook.m[k.length];
      this.x = new int[3];
      this.K = var1;

      for (int var2 = 0; var2 < k.length; var2++) {
         this.e[var2] = new Object();
         this.y[var2] = new TrailChooseALook.m(k[var2], var2);
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.M = var2;
      this.j = var3;
      this.V = var4;
      this.p = var5 && !var1.masked();
      dev.purxiy.gfx.GfxAlphaDepth var8 = var1.canvas;
      int var9 = Math.clamp((long)this.K.X.index(), 0, k.length - 1);
      var8.text(FontInterRegular.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var8.text(FontInterRegular.REGULAR, k[var9].p, var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      float var10 = this.x();
      float var11 = Math.min(var1.dt, 0.1F);
      int[] var12 = dev.purxiy.features.trail.TrailDrawFailures.palette(this.K, this.x);

      for (int var13 = 0; var13 < k.length; var13++) {
         float var14 = this.Z(var13);
         float var15 = this.c(var13);
         boolean var16 = var13 == var9;
         boolean var17 = this.p && var1.hover(this.e[var13], var14, var15, var10, 121.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         var8.roundRect(var14, var15, var10, 121.0F, 10.0F, var16 ? ThemeUniforms.tint(-13623231) : (var17 ? ThemeUniforms.tint(-14542287) : ThemeUniforms.tint(-15725540)));
         float var18 = var14 + 3.0F;
         float var19 = var15 + 3.0F;
         float var20 = var10 - 6.0F;
         float var21 = 91.0F;
         var8.pushClip(var18, var19, var20, var21, 8.0F);
         this.y[var13].render(var8, var18, var19, var20, var21, var11, var12, this.K);
         var8.popClip();
         var8.roundRectOutline(var14, var15, var10, 121.0F, 10.0F, 1.0F, var16 ? ThemeUniforms.tint(-4222985) : ThemeUniforms.tint(633708021));
         var8.text(
            FontInterRegular.MEDIUM, k[var13].Z, var14 + var10 / 2.0F, var15 + 94.0F + 12.0F, 10.5F, var16 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2, FontMode2.CENTER, FontMode.MIDDLE
         );
      }
   }

   private float x() {
      return (this.V - 8.0F) / 2.0F;
   }

   private float Z(int var1) {
      return this.M + (float)(var1 % 2) * (this.x() + 8.0F);
   }

   private float c(int var1) {
      return this.j + 51.0F + (float)(var1 / 2) * 129.0F;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.p && var3 == 0) {
         for (int var6 = 0; var6 < k.length; var6++) {
            float var7 = this.Z(var6);
            float var8 = this.c(var6);
            if (var1 >= var7 && var1 < var7 + this.x() && var2 >= var8 && var2 < var8 + 121.0F) {
               if (this.K.X.index() != var6) {
                  this.K.X.select(var6);
                  dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
   static {
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "]¶b\u0011\u0090\rz\f Ê\u0012PærXÄ\u0001á'";
      int var8 = "]¶b\u0011\u0090\rz\f Ê\u0012PærXÄ\u0001á'".length();
      char var5 = 5;
      int var4 = -1;

      while (true) {
         char[] var21;
         label38: {
            char[] var10001 = var6.substring(++var4, var4 + var5).toCharArray();
            int var10003 = var10001.length;
            int var10 = 0;
            var21 = var10001;
            int var14 = var10003;
            char[] var29;
            int var10004;
            if (var10003 <= 1) {
               var29 = var10001;
               var10004 = var10;
            } else {
               var21 = var10001;
               var14 = var10003;
               if (var10003 <= var10) {
                  break label38;
               }

               var29 = var10001;
               var10004 = var10;
            }

            while (true) {
               var29[var10004] = (char)(var29[var10004] ^ switch (var10 % 7) {
                  case 0 -> 61;
                  case 1 -> 106;
                  case 2 -> 12;
                  case 3 -> 12;
                  case 4 -> 118;
                  case 5 -> 111;
                  default -> 87;
               });
               var10++;
               if (var14 == 0) {
                  var10004 = var14;
                  var29 = var21;
               } else {
                  if (var14 <= var10) {
                     break;
                  }

                  var29 = var21;
                  var10004 = var10;
               }
            }
         }

         String var36 = new String(var21).intern();
         byte var18 = -1;
         var9[var7++] = var36;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            long var2 = 102635892992419L;
            long var26 = 4364099509562730913L ^ var2;
            var18 = -1;
            long var0 = var26;
            D = (int)var0;
            o = (int)var0;
            k = TrailStyle.values();
            Q = new class_6367[k.length];
            U = new TrailPipeline.Inner_i[k.length];
            L = new TrailISO885912();
            break;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -21427) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 143;
            case 1 -> 126;
            case 2 -> 216;
            case 3 -> 43;
            case 4 -> 89;
            case 5 -> 14;
            case 6 -> 119;
            case 7 -> 236;
            case 8 -> 27;
            case 9 -> 203;
            case 10 -> 171;
            case 11 -> 117;
            case 12 -> 94;
            case 13 -> 112;
            case 14 -> 84;
            case 15 -> 106;
            case 16 -> 140;
            case 17 -> 76;
            case 18 -> 24;
            case 19 -> 28;
            case 20 -> 37;
            case 21 -> 255;
            case 22 -> 206;
            case 23 -> 132;
            case 24 -> 114;
            case 25 -> 92;
            case 26 -> 204;
            case 27 -> 242;
            case 28 -> 177;
            case 29 -> 190;
            case 30 -> 1;
            case 31 -> 213;
            case 32 -> 29;
            case 33 -> 66;
            case 34 -> 100;
            case 35 -> 196;
            case 36 -> 195;
            case 37 -> 159;
            case 38 -> 183;
            case 39 -> 152;
            case 40 -> 23;
            case 41 -> 246;
            case 42 -> 214;
            case 43 -> 245;
            case 44 -> 10;
            case 45 -> 54;
            case 46 -> 163;
            case 47 -> 231;
            case 48 -> 71;
            case 49 -> 7;
            case 50 -> 188;
            case 51 -> 186;
            case 52 -> 102;
            case 53 -> 176;
            case 54 -> 57;
            case 55 -> 155;
            case 56 -> 55;
            case 57 -> 184;
            case 58 -> 149;
            case 59 -> 64;
            case 60 -> 13;
            case 61 -> 172;
            case 62 -> 109;
            case 63 -> 164;
            case 64 -> 228;
            case 65 -> 161;
            case 66 -> 103;
            case 67 -> 154;
            case 68 -> 116;
            case 69 -> 8;
            case 70 -> 142;
            case 71 -> 169;
            case 72 -> 166;
            case 73 -> 244;
            case 74 -> 178;
            case 75 -> 199;
            case 76 -> 201;
            case 77 -> 198;
            case 78 -> 86;
            case 79 -> 85;
            case 80 -> 9;
            case 81 -> 31;
            case 82 -> 187;
            case 83 -> 151;
            case 84 -> 26;
            case 85 -> 173;
            case 86 -> 251;
            case 87 -> 139;
            case 88 -> 73;
            case 89 -> 124;
            case 90 -> 200;
            case 91 -> 48;
            case 92 -> 18;
            case 93 -> 51;
            case 94 -> 74;
            case 95 -> 15;
            case 96 -> 49;
            case 97 -> 191;
            case 98 -> 134;
            case 99 -> 3;
            case 100 -> 88;
            case 101 -> 170;
            case 102 -> 174;
            case 103 -> 217;
            case 104 -> 212;
            case 105 -> 229;
            case 106 -> 47;
            case 107 -> 221;
            case 108 -> 250;
            case 109 -> 137;
            case 110 -> 39;
            case 111 -> 253;
            case 112 -> 46;
            case 113 -> 12;
            case 114 -> 59;
            case 115 -> 78;
            case 116 -> 148;
            case 117 -> 131;
            case 118 -> 226;
            case 119 -> 252;
            case 120 -> 61;
            case 121 -> 22;
            case 122 -> 153;
            case 123 -> 45;
            case 124 -> 227;
            case 125 -> 62;
            case 126 -> 138;
            case 127 -> 36;
            case 128 -> 70;
            case 129 -> 175;
            case 130 -> 67;
            case 131 -> 160;
            case 132 -> 121;
            case 133 -> 68;
            case 134 -> 96;
            case 135 -> 91;
            case 136 -> 2;
            case 137 -> 11;
            case 138 -> 129;
            case 139 -> 79;
            case 140 -> 111;
            case 141 -> 42;
            case 142 -> 210;
            case 143 -> 243;
            case 144 -> 82;
            case 145 -> 232;
            case 146 -> 65;
            case 147 -> 125;
            case 148 -> 218;
            case 149 -> 77;
            case 150 -> 144;
            case 151 -> 234;
            case 152 -> 34;
            case 153 -> 219;
            case 154 -> 110;
            case 155 -> 0;
            case 156 -> 17;
            case 157 -> 101;
            case 158 -> 97;
            case 159 -> 249;
            case 160 -> 40;
            case 161 -> 241;
            case 162 -> 98;
            case 163 -> 33;
            case 164 -> 19;
            case 165 -> 207;
            case 166 -> 192;
            case 167 -> 5;
            case 168 -> 239;
            case 169 -> 56;
            case 170 -> 20;
            case 171 -> 80;
            case 172 -> 247;
            case 173 -> 233;
            case 174 -> 240;
            case 175 -> 157;
            case 176 -> 53;
            case 177 -> 254;
            case 178 -> 69;
            case 179 -> 181;
            case 180 -> 180;
            case 181 -> 21;
            case 182 -> 120;
            case 183 -> 141;
            case 184 -> 105;
            case 185 -> 25;
            case 186 -> 87;
            case 187 -> 90;
            case 188 -> 222;
            case 189 -> 168;
            case 190 -> 158;
            case 191 -> 32;
            case 192 -> 108;
            case 193 -> 104;
            case 194 -> 235;
            case 195 -> 63;
            case 196 -> 224;
            case 197 -> 185;
            case 198 -> 44;
            case 199 -> 225;
            case 200 -> 215;
            case 201 -> 81;
            case 202 -> 122;
            case 203 -> 211;
            case 204 -> 147;
            case 205 -> 60;
            case 206 -> 50;
            case 207 -> 237;
            case 208 -> 127;
            case 209 -> 202;
            case 210 -> 220;
            case 211 -> 16;
            case 212 -> 6;
            case 213 -> 165;
            case 214 -> 146;
            case 215 -> 115;
            case 216 -> 182;
            case 217 -> 41;
            case 218 -> 248;
            case 219 -> 150;
            case 220 -> 75;
            case 221 -> 113;
            case 222 -> 209;
            case 223 -> 230;
            case 224 -> 193;
            case 225 -> 35;
            case 226 -> 95;
            case 227 -> 208;
            case 228 -> 52;
            case 229 -> 107;
            case 230 -> 99;
            case 231 -> 162;
            case 232 -> 145;
            case 233 -> 238;
            case 234 -> 197;
            case 235 -> 38;
            case 236 -> 189;
            case 237 -> 118;
            case 238 -> 83;
            case 239 -> 156;
            case 240 -> 93;
            case 241 -> 133;
            case 242 -> 4;
            case 243 -> 58;
            case 244 -> 179;
            case 245 -> 128;
            case 246 -> 123;
            case 247 -> 194;
            case 248 -> 223;
            case 249 -> 136;
            case 250 -> 205;
            case 251 -> 72;
            case 252 -> 167;
            case 253 -> 130;
            case 254 -> 135;
            default -> 30;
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

   private static final class m {
      private static final float x = 3.0F;
      private static final float S = 3.7F;
      private static final float E = 0.3F;
      private static final float b;
      private static final float K = 2.5F;
      private static final float v = 2.2F;
      private static final float G = 2.0F;
      private static final float o = 1.3F;
      private static final float Q = 1.3F;
      private final TrailStyle w;
      private final int j;
      private final TrailISO88591 c;
      private final TrailISO885912.Inner_f P = new TrailISO885912.Inner_f();
      private final TrailPipeline.n F = new TrailPipeline.n();
      private final Matrix4f d = new Matrix4f();
      private final Matrix4f t = new Matrix4f();
      private double R;
      private float a;
      private float Z;
      private double I;
      private double z;
      private double s;
      @Nullable
      private String Y;
      private static final String[] e;
      private static final String[] f;
      private static final long[] g;
      private static final Integer[] h;

      m(TrailStyle var1, int var2) {
         this.w = var1;
         this.j = var2;
         this.c = new TrailISO88591(31 + var2 * 17);
         this.Z = 0.4F + (float)var2 * 1.45F;
      }

      void render(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, float var5, float var6, int[] var7, TrailModule var8) {
         long var9 = 133646663436390L;
         long var10001 = var9 ^ 107126287476635L;
         int var11 = (int)((var9 ^ 107126287476635L) >>> 32);
         int var12 = (int)((var9 ^ 107126287476635L) << 32 >>> 48);
         int var13 = (int)(var10001 << 48 >>> 48);
         long var14 = var9 ^ 134754369723811L;
         long var16 = var9 ^ 114145567892546L;
         float var18 = var8.B.floatValue() * 1.3F;
         float var19 = var8.t.floatValue() * 1.3F;
         float var20 = this.R == 0.0 ? Math.min(var18, 1.5F) : var6;
         int var21 = Math.max(1, (int)Math.ceil((double)(var20 / 0.02F)));

         for (int var22 = 0; var22 < var21; var22++) {
            this.U(var20 / (float)var21, var7, var11, var19, var18, var12, (short)var13);
         }

         this.a += var6;
         this.b(var16, var1, var2, var3, var4, var5, var7);

         try {
            this.I(var14, var1, var2, var3, var4, var5, var7, var8, var19, var18);
         } catch (RuntimeException var23) {
            if (!var23.toString().equals(this.Y)) {
               int var24 = -166065690 + -26712;
               int var10002 = -166065690 + -28678;
               int var10003 = (int)var9;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy trail preview could not render", var23);
            }

            this.Y = var23.toString();
         }
      }

      private void b(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, float var6, float var7, int[] var8) {
         float var9 = (float)Math.atan2(2.7F, 3.7F);
         float var10 = var5 + var7 * 0.5F + (float)(Math.tan(Math.atan2(3.0, 3.7F) - (double)var9) / Math.tan((double)(b * 0.5F))) * var7 * 0.5F;
         int var10007 = 19417;
         long var10008 = 6200673263261305378L ^ var1;
         var10007 = ThemeUniforms.tint(-15988201);
         short var12 = 29488;
         long var10009 = 603374164130165449L ^ var1;
         var3.roundRectGradient(var4, var5, var6, var7, 0.0F, 90.0F, var10007, ThemeUniforms.tint(-14936269));
         var3.push();
         var3.translate(var4 + var6 * 0.5F, var10);
         var3.scale(1.0F, 0.34F);
         float var10003 = var6 * 0.32F;
         float var10004 = var6 * 0.26F;
         short var10005 = 10729;
         long var10006 = 8329256135535568913L ^ var1;
         var3.softCircle(0.0F, 0.0F, var10003, var10004, GfxHelper_L.withAlpha(0xFF000000 | var8[1], 0.12F));
         var3.pop();
      }

      private void U(float var1, int[] var2, int var3, float var4, float var5, int var6, short var7) {
         long var8 = (long)var3 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48;
         this.R += (double)var1;
         this.Z += var1 * 2.0F;
         float var11 = (float)Math.sin((double)this.Z);
         boolean var10 = false;
         float var12 = (float)Math.cos((double)this.Z);
         TrailChooseALook.m var10000 = this;
         double var10001 = (double)(2.5F * var11);
         if (!var10) {
            this.I = var10001;
            this.s = (double)(2.2F * var11 * var12);
            var10000 = this;
            var10001 = this.w.atHips() ? 0.85 : 0.0;
         }

         var10000.z = var10001;
         this.c.follow(this.I, this.z, this.s, this.R, var1, this.w, var2, var4, var5);
      }

      private void I(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, float var6, float var7, int[] var8, TrailModule var9, float var10, float var11) {
         boolean var12 = false;
         if (TrailPipeline.ready(TrailPipeline.K)) {
            int var16;
            class_6367 var17;
            label37: {
               float var13 = (float)Math.hypot((double)var3.transform().m00(), (double)var3.transform().m01());
               float var14 = Math.max(0.5F, var3.pixelScale() * var13);
               int var15 = Math.max(1, Math.round(var6 * var14));
               var16 = Math.max(1, Math.round(var7 * var14));
               var17 = TrailChooseALook.Q[this.j];
               if (var17 == null) {
                  int var10003 = 72350640 - 32641;
                  int var10004 = -72350640 - -((char)-5141);
                  int var10005 = (int)var1;
                  var17 = new class_6367("Purxiy trail preview " + this.w.Z, var15, var16, true);
                  TrailChooseALook.Q[this.j] = var17;
                  if (true) {
                     break label37;
                  }
               }

               class_6367 var10000 = var17;
               if (true) {
                  if (var17.field_1482 == var15 && var17.field_1481 == var16) {
                     break label37;
                  }

                  var10000 = var17;
               }

               var10000.method_1234(var15, var16);
            }

            TrailPipeline.Inner_i var18 = TrailChooseALook.U[this.j];
            if (var18 == null) {
               int var22 = 72350640 - 32644;
               int var23 = -72350640 - -((char)-19874);
               int var24 = (int)var1;
               var18 = new TrailPipeline.Inner_i("preview " + this.w.Z);
               TrailChooseALook.U[this.j] = var18;
            }

            this.d.setPerspective(b, var6 / var7, 0.05F, 40.0F);
            this.t.setLookAt(0.0F, 0.0F, 0.0F, 0.0F, -2.7F, -3.7F, 0.0F, 1.0F, 0.0F);
            TrailPipeline.n var19 = this.F;
            var19.n.set(this.d).mul(this.t);
            var19.n.invert(var19.w);
            this.t.positiveX(var19.L);
            this.t.positiveY(var19.e);
            var19.V = this.a;
            var19.r = var9.I.floatValue();
            var19.Z = var10;
            var19.g = this.w;
            var19.B = this.d.m11() * (float)var16 * 0.5F;
            var19.m = Math.max(4.0F, (float)var16 * 0.05F);
            var19.H = Math.max(12.0F, (float)var16 * 0.3F);
            var19.b = 0.7F;
            var19.T = 0.2F;
            System.arraycopy(var8, 0, var19.K, 0, 3);
            TrailISO885912.Inner_f var20 = this.P;
            var20.O = this.w;
            var20.T = var11;
            var20.E = var10;
            var20.z = var9.I.floatValue();
            var20.X = this.a;
            var20.y = 0.0;
            var20.x = 3.0;
            var20.B = 3.7F;
            var20.b = 0.3F;
            var18.reset();
            TrailChooseALook.L.path(this.c.j, this.R, var20, var18);
            TrailChooseALook.L.motes(this.c.b, var20, var18);
            float var21 = this.w.atHips() ? 0.0F : 0.12F;
            TrailChooseALook.L.orb((float)this.I, (float)(this.z + (double)var21 - 3.0), (float)(this.s - 3.7F), 0.1F * var10, var18);
            TrailPipeline.drawPreview(var18, var19, var17);
            var3.image(
               var17.method_71639(),
               RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
               true,
               var4,
               var5,
               var6,
               var7,
               0.0F,
               1.0F,
               1.0F,
               0.0F,
               0.0F,
               -1
            );
         }
      }
      static {
         _vf_static: {
         String[] var13 = new String[3];
         int var11 = 0;
         String var10 = "\u0099\u009a6\u0083oî\u0092á´\u008a°\u008câ\u001b\u0014ÈåÊ\u009dúA»Ó çG\u00aduàÉ\u0093ÂÏ\u009aO\u008bÃ\b\u00901$\u001fØ®3\"\u0015¶cÓ¼Ó\t\u0005\u001dF\u0015î\u007f)em\u0007Ê3xÅý";
         int var12 = "\u0099\u009a6\u0083oî\u0092á´\u008a°\u008câ\u001b\u0014ÈåÊ\u009dúA»Ó çG\u00aduàÉ\u0093ÂÏ\u009aO\u008bÃ\b\u00901$\u001fØ®3\"\u0015¶cÓ¼Ó\t\u0005\u001dF\u0015î\u007f)em\u0007Ê3xÅý"
            .length();
         char var9 = '%';
         int var8 = -1;

         while (true) {
            char[] var26;
            label47: {
               char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
               int var10003 = var10001.length;
               int var14 = 0;
               var26 = var10001;
               int var18 = var10003;
               char[] var33;
               int var10004;
               if (var10003 <= 1) {
                  var33 = var10001;
                  var10004 = var14;
               } else {
                  var26 = var10001;
                  var18 = var10003;
                  if (var10003 <= var14) {
                     break label47;
                  }

                  var33 = var10001;
                  var10004 = var14;
               }

               while (true) {
                  var33[var10004] = (char)(var33[var10004] ^ switch (var14 % 7) {
                     case 0 -> 88;
                     case 1 -> 51;
                     case 2 -> 38;
                     case 3 -> 21;
                     case 4 -> 56;
                     case 5 -> 50;
                     default -> 28;
                  });
                  var14++;
                  if (var18 == 0) {
                     var10004 = var18;
                     var33 = var26;
                  } else {
                     if (var18 <= var14) {
                        break;
                     }

                     var33 = var26;
                     var10004 = var14;
                  }
               }
            }

            String var40 = new String(var26).intern();
            int var22 = -1;
            var13[var11++] = var40;
            if ((var8 += var9) >= var12) {
               e = var13;
               f = new String[3];
               long var0 = 92582675694318L;
               long[] var6 = new long[3];
               int var3 = 0;
               String var4 = "ö5\u0099\u001a\u008a#\u008b0f\u001fj\u0015DHÆÛ\u009b\u0015ãÅ\u008d`.ÿ";
               int var5 = "ö5\u0099\u001a\u008a#\u008b0f\u001fj\u0015DHÆÛ\u009b\u0015ãÅ\u008d`.ÿ".length();
               int var2 = 0;

               do {
                  var22 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var22, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var22 = var3++;
                  long var42 = (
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
                  byte var41 = -1;
                  var6[var22] = var42;
               } while (var2 < var5);

               g = var6;
               h = new Integer[3];
               b = (float)Math.toRadians(34.0);
               break _vf_static;
            }

            var9 = var10.charAt(var8);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -5656) & 65535;
         if (f[var3] == null) {
            char[] var4 = e[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 237;
               case 1 -> 48;
               case 2 -> 23;
               case 3 -> 81;
               case 4 -> 77;
               case 5 -> 193;
               case 6 -> 150;
               case 7 -> 22;
               case 8 -> 100;
               case 9 -> 194;
               case 10 -> 80;
               case 11 -> 221;
               case 12 -> 201;
               case 13 -> 154;
               case 14 -> 73;
               case 15 -> 124;
               case 16 -> 236;
               case 17 -> 13;
               case 18 -> 131;
               case 19 -> 246;
               case 20 -> 32;
               case 21 -> 167;
               case 22 -> 135;
               case 23 -> 19;
               case 24 -> 36;
               case 25 -> 146;
               case 26 -> 148;
               case 27 -> 70;
               case 28 -> 109;
               case 29 -> 215;
               case 30 -> 190;
               case 31 -> 185;
               case 32 -> 149;
               case 33 -> 101;
               case 34 -> 127;
               case 35 -> 158;
               case 36 -> 170;
               case 37 -> 108;
               case 38 -> 159;
               case 39 -> 58;
               case 40 -> 199;
               case 41 -> 34;
               case 42 -> 16;
               case 43 -> 110;
               case 44 -> 230;
               case 45 -> 115;
               case 46 -> 240;
               case 47 -> 163;
               case 48 -> 25;
               case 49 -> 181;
               case 50 -> 10;
               case 51 -> 112;
               case 52 -> 15;
               case 53 -> 11;
               case 54 -> 42;
               case 55 -> 195;
               case 56 -> 138;
               case 57 -> 165;
               case 58 -> 182;
               case 59 -> 151;
               case 60 -> 234;
               case 61 -> 130;
               case 62 -> 94;
               case 63 -> 196;
               case 64 -> 156;
               case 65 -> 47;
               case 66 -> 216;
               case 67 -> 192;
               case 68 -> 63;
               case 69 -> 188;
               case 70 -> 187;
               case 71 -> 191;
               case 72 -> 219;
               case 73 -> 2;
               case 74 -> 205;
               case 75 -> 155;
               case 76 -> 177;
               case 77 -> 43;
               case 78 -> 84;
               case 79 -> 220;
               case 80 -> 6;
               case 81 -> 207;
               case 82 -> 114;
               case 83 -> 28;
               case 84 -> 235;
               case 85 -> 75;
               case 86 -> 132;
               case 87 -> 217;
               case 88 -> 91;
               case 89 -> 56;
               case 90 -> 239;
               case 91 -> 20;
               case 92 -> 92;
               case 93 -> 160;
               case 94 -> 129;
               case 95 -> 107;
               case 96 -> 65;
               case 97 -> 254;
               case 98 -> 37;
               case 99 -> 231;
               case 100 -> 208;
               case 101 -> 76;
               case 102 -> 116;
               case 103 -> 95;
               case 104 -> 248;
               case 105 -> 204;
               case 106 -> 18;
               case 107 -> 162;
               case 108 -> 52;
               case 109 -> 87;
               case 110 -> 145;
               case 111 -> 21;
               case 112 -> 253;
               case 113 -> 90;
               case 114 -> 14;
               case 115 -> 49;
               case 116 -> 140;
               case 117 -> 152;
               case 118 -> 178;
               case 119 -> 222;
               case 120 -> 62;
               case 121 -> 137;
               case 122 -> 161;
               case 123 -> 17;
               case 124 -> 93;
               case 125 -> 45;
               case 126 -> 111;
               case 127 -> 69;
               case 128 -> 228;
               case 129 -> 29;
               case 130 -> 128;
               case 131 -> 233;
               case 132 -> 133;
               case 133 -> 189;
               case 134 -> 9;
               case 135 -> 46;
               case 136 -> 86;
               case 137 -> 176;
               case 138 -> 200;
               case 139 -> 134;
               case 140 -> 244;
               case 141 -> 113;
               case 142 -> 120;
               case 143 -> 243;
               case 144 -> 89;
               case 145 -> 68;
               case 146 -> 173;
               case 147 -> 4;
               case 148 -> 99;
               case 149 -> 103;
               case 150 -> 26;
               case 151 -> 210;
               case 152 -> 213;
               case 153 -> 202;
               case 154 -> 123;
               case 155 -> 85;
               case 156 -> 255;
               case 157 -> 211;
               case 158 -> 88;
               case 159 -> 7;
               case 160 -> 44;
               case 161 -> 51;
               case 162 -> 223;
               case 163 -> 27;
               case 164 -> 203;
               case 165 -> 249;
               case 166 -> 30;
               case 167 -> 166;
               case 168 -> 126;
               case 169 -> 72;
               case 170 -> 226;
               case 171 -> 174;
               case 172 -> 232;
               case 173 -> 121;
               case 174 -> 125;
               case 175 -> 79;
               case 176 -> 66;
               case 177 -> 78;
               case 178 -> 0;
               case 179 -> 83;
               case 180 -> 31;
               case 181 -> 39;
               case 182 -> 250;
               case 183 -> 118;
               case 184 -> 38;
               case 185 -> 59;
               case 186 -> 71;
               case 187 -> 252;
               case 188 -> 197;
               case 189 -> 224;
               case 190 -> 104;
               case 191 -> 206;
               case 192 -> 153;
               case 193 -> 245;
               case 194 -> 238;
               case 195 -> 241;
               case 196 -> 184;
               case 197 -> 33;
               case 198 -> 24;
               case 199 -> 225;
               case 200 -> 179;
               case 201 -> 98;
               case 202 -> 157;
               case 203 -> 198;
               case 204 -> 171;
               case 205 -> 117;
               case 206 -> 214;
               case 207 -> 54;
               case 208 -> 247;
               case 209 -> 141;
               case 210 -> 164;
               case 211 -> 1;
               case 212 -> 106;
               case 213 -> 172;
               case 214 -> 105;
               case 215 -> 60;
               case 216 -> 82;
               case 217 -> 119;
               case 218 -> 142;
               case 219 -> 143;
               case 220 -> 218;
               case 221 -> 35;
               case 222 -> 41;
               case 223 -> 40;
               case 224 -> 55;
               case 225 -> 242;
               case 226 -> 144;
               case 227 -> 61;
               case 228 -> 57;
               case 229 -> 183;
               case 230 -> 50;
               case 231 -> 169;
               case 232 -> 74;
               case 233 -> 96;
               case 234 -> 67;
               case 235 -> 12;
               case 236 -> 5;
               case 237 -> 175;
               case 238 -> 64;
               case 239 -> 251;
               case 240 -> 139;
               case 241 -> 186;
               case 242 -> 122;
               case 243 -> 168;
               case 244 -> 3;
               case 245 -> 147;
               case 246 -> 229;
               case 247 -> 180;
               case 248 -> 53;
               case 249 -> 209;
               case 250 -> 227;
               case 251 -> 8;
               case 252 -> 212;
               case 253 -> 136;
               case 254 -> 97;
               default -> 102;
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
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 11741;
         if (h[var3] == null) {
            h[var3] = (int)(g[var3] ^ var1);
         }

         return h[var3];
      }
   }
}
