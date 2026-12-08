package dev.purxiy.features.radiance;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.mixin.RenderTypeAccessor;
import dev.purxiy.gfx.shader.ShaderPipeline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_1921;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_4588;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import net.minecraft.class_12247.class_12337;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import javax.annotation.Nullable;

final class RadianceSampler0 {
   private final String i;
   private final class_9799 f = new class_9799(65536);
   private final List<RadianceSampler0.m> b = new ArrayList<>();
   @Nullable
   private class_287 L;
   private int u;
   @Nullable
   private class_1921 R;
   private int v;
   private GpuBuffer t;
   private static final String[] a;
   private static final String[] c;
   private static final long d;
   private static final long e;

   RadianceSampler0(String var1) {
      this.i = var1;
   }

   class_4588 consumer(int var1, class_1921 var2) {
      long var3 = 90196248074698L;
      long var5 = var3 ^ 127108513482093L;
      if (this.L != null && this.u == var1 && this.R == var2) {
         return this.L;
      } else {
         this.i(var5);
         this.L = new class_287(this.f, class_5596.field_27382, class_290.field_1585);
         this.u = var1;
         this.R = var2;
         return this.L;
      }
   }

   boolean isEmpty() {
      long var1 = 126186117054713L;
      long var3 = var1 ^ 91608636071006L;
      this.i(var3);
      return this.b.isEmpty();
   }

   boolean has(int var1) {
      long var2 = 14184540830071L;
      long var4 = var2 ^ 49976945976784L;
      this.i(var4);

      for (RadianceSampler0.m var7 : this.b) {
         if (var7.s == var1) {
            return true;
         }
      }

      return false;
   }

   private void i(long var1) {
      boolean var3 = false;
      class_287 var4 = this.L;
      if (true) {
         if (var4 == null) {
            return;
         }

         this.L = null;
      }

      label46: {
         class_9801 var5 = var4.method_60794();
         class_9801 var10000 = var5;
         boolean var10001 = false;
         if (var1 > 1L) {
            if (true) {
               if (var5 != null && this.R != null) {
                  int var6 = var5.method_60822().comp_750();
                  if (var1 <= 1L) {
                     return;
                  }

                  this.b.add(new RadianceSampler0.m(this.u, this.R, this.v, var6, var5));
                  this.v += var6;
                  if (true) {
                     break label46;
                  }
               }

               var10000 = var5;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 == null) {
               break label46;
            }

            var10000 = var5;
         }

         var10000.close();
      }

      this.R = null;
   }

   void draw(GpuTextureView var1, GpuTextureView var2, boolean var3) {
      long var4 = 12002907408949L;
      long var6 = var4 ^ 47794791421586L;
      long var8 = var4 ^ 98189868914960L;
      long var10 = var4 ^ 97973867141863L;
      this.i(var6);

      try {
         if (!this.b.isEmpty()) {
            GpuDevice var12 = RenderSystem.getDevice();
            CommandEncoder var13 = var12.createCommandEncoder();
            int var14 = class_290.field_1585.getVertexSize();
            this.E(var8, var12, (long)this.v * (long)var14);
            int var15 = 0;

            for (RadianceSampler0.m var17 : this.b) {
               var13.writeToBuffer(this.t.slice((long)var17.r * (long)var14, (long)var17.m * (long)var14), var17.T.method_60818());
               var15 = Math.max(var15, var17.m / 4);
            }

            class_5590 var32 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var33 = var32.method_68274(var15 * 6);
            Matrix4f var18 = new Matrix4f(RenderSystem.getModelViewMatrix());
            GpuBufferSlice[] var19 = new GpuBufferSlice[128];
            class_12337[] var20 = new class_12337[this.b.size()];

            for (int var21 = 0; var21 < this.b.size(); var21++) {
               RadianceSampler0.m var22 = this.b.get(var21);
               if (var19[var22.s] == null) {
                  var19[var22.s] = RenderSystem.getDynamicUniforms()
                     .method_71106(var18, new Vector4f((float)var22.s / 255.0F, 0.0F, 0.0F, 1.0F), new Vector3f(), new Matrix4f());
               }

               Map var10002 = ((RenderTypeAccessor)(Object)var22.j).purxiy$setup().method_75926();
               var20[var21] = (class_12337)var10002.get("Sampler0");
            }

            RenderPass var34 = var13.createRenderPass(() -> {
               String var10000x = this.i;
               return a(-192672900 - -7458, 192672900 - 19771, (int)var10) + var10000x + ")";
            }, var1, var3 ? OptionalInt.of(0) : OptionalInt.empty(), var2, OptionalDouble.empty());

            try {
               var34.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.RADIANCE_MASK);
               RenderSystem.bindDefaultUniforms(var34);
               var34.setVertexBuffer(0, this.t);
               var34.setIndexBuffer(var33, var32.method_31924());

               for (int var35 = 0; var35 < this.b.size(); var35++) {
                  RadianceSampler0.m var23 = this.b.get(var35);
                  class_12337 var24 = var20[var35];
                  if (var24 != null) {
                     int var38 = 1526179080 - 3982;
                     int var41 = (int)var4;
                     var34.setUniform("DynamicTransforms", var19[var23.s]);
                     var38 = -1526179080 + -7646;
                     var41 = (int)var4;
                     var34.bindTexture("Sampler0", var24.comp_5226(), var24.comp_5227());
                     var34.drawIndexed(var23.r, 0, var23.m / 4 * 6, 1);
                     var38 = (int)var4;
                     RadiancePipeline.metric("drawn");
                  }
               }
            } catch (Throwable var30) {
               if (var34 != null) {
                  try {
                     var34.close();
                  } catch (Throwable var29) {
                     var30.addSuppressed(var29);
                  }
               }

               throw var30;
            }

            if (var34 != null) {
               var34.close();
            }

            return;
         }

         if (var3) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var1.texture(), 0);
         }
      } finally {
         this.reset();
      }
   }

   void reset() {
      long var1 = 65997226558255L;
      long var3 = var1 ^ 32524170829704L;
      this.i(var3);

      for (RadianceSampler0.m var6 : this.b) {
         var6.T.close();
      }

      this.b.clear();
      this.v = 0;
   }

   private void E(long var1, GpuDevice var3, long var4) {
      long var10001 = var1 ^ 10947682735836L;
      int var6 = (int)((var1 ^ 10947682735836L) >>> 32);
      int var7 = (int)((var1 ^ 10947682735836L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var9 = false;
      if (this.t == null || this.t.size() < var4) {
         long var10 = e;

         while (true) {
            if (var10 < var4) {
               boolean var10000 = false;
               if (var1 >= 1L) {
                  if (false) {
                     break;
                  }

                  var10 <<= 1;
                  var10000 = false;
               }

               if (!var10000) {
                  continue;
               }
            }

            if (var1 > 1L) {
               label27: {
                  GpuBuffer var12 = this.t;
                  if (var1 > 0L) {
                     if (this.t == null) {
                        break label27;
                     }

                     var12 = this.t;
                  }

                  var12.close();
               }

               this.t = var3.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  long var4x = (long)var6 << 32 | (long)var7 << 48 >>> 32 | (long)var8 << 48 >>> 48;
                  String var10000x = this.i;
                  return a(-839634420 - -2981, 839634420 - 8139, (int)var4x) + var10000x + ")";
               }), (int)d, var10);
            }
            break;
         }
      }
   }

   public void releaseInstanceResources() {
      int var3 = 0;
      this.reset();

      try {
         if (this.t != null) {
            this.t.close();
         }
      } catch (Exception var17) {
         var3++;
      } finally {
         this.t = null;
      }

      try {
         if (this.f != null) {
            this.f.close();
         }
      } catch (Exception var15) {
         var3++;
      } finally {
         ;
      }

      if (var3 != 0) {
         throw new IllegalStateException("Private visual instance GPU cleanup failed");
      }
   }
   static {
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "m\u009fÔH£Ë\u0088])¢\u0019±Å\u0080~B:\u0015\u0098H¶'\u0011\u0005\u009bS\\Èc\"|DaÂ~Q%ò6@*À\u001fz±\u00066p\u001cÌ\u009fJ®ùúRªQz\u0091ÿ>Ñ|D\u0019\u0090\u0015ð>+üýTKÁ\u0092]Fp\u0085ã\u00ad\bÔû\u009fZ3\u009cmj\u001f|Aö\u0093ç°\u000028O;\f\u00817ö´+Ëº\u0093ò\u0002bÛéBhñqªJ";
      int var6 = "m\u009fÔH£Ë\u0088])¢\u0019±Å\u0080~B:\u0015\u0098H¶'\u0011\u0005\u009bS\\Èc\"|DaÂ~Q%ò6@*À\u001fz±\u00066p\u001cÌ\u009fJ®ùúRªQz\u0091ÿ>Ñ|D\u0019\u0090\u0015ð>+üýTKÁ\u0092]Fp\u0085ã\u00ad\bÔû\u009fZ3\u009cmj\u001f|Aö\u0093ç°\u000028O;\f\u00817ö´+Ëº\u0093ò\u0002bÛéBhñqªJ"
         .length();
      char var3 = 22;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var24;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var24 = var13;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var13;
                  var10004 = var8;
               } else {
                  var24 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var34 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var8 % 7) {
                     case 0 -> 64;
                     case 1 -> 115;
                     case 2 -> 89;
                     case 3 -> 118;
                     case 4 -> 71;
                     case 5 -> 2;
                     default -> 112;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var24;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var34 = var24;
                     var10004 = var8;
                  }
               }
            }

            String var41 = new String(var24).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var41;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     c = new String[7];
                     long var0 = 63643685975475L;
                     long var30 = -4172770274362821221L ^ var0;
                     byte var20 = -1;
                     d = var30;
                     long var31 = 63643685909939L ^ var0;
                     var20 = -1;
                     e = var31;
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var41;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "ß\u0006þå\u001fkè\u0094\u0005?\u0089?b¨";
                  var6 = "ß\u0006þå\u001fkè\u0094\u0005?\u0089?b¨".length();
                  var3 = '\b';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 14412) & 65535;
      if (var3 < 0 || var3 >= c.length) {
         return "";
      }
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 180;
            case 1 -> 68;
            case 2 -> 135;
            case 3 -> 168;
            case 4 -> 113;
            case 5 -> 46;
            case 6 -> 74;
            case 7 -> 203;
            case 8 -> 18;
            case 9 -> 253;
            case 10 -> 219;
            case 11 -> 28;
            case 12 -> 192;
            case 13 -> 80;
            case 14 -> 132;
            case 15 -> 138;
            case 16 -> 215;
            case 17 -> 149;
            case 18 -> 61;
            case 19 -> 92;
            case 20 -> 24;
            case 21 -> 75;
            case 22 -> 255;
            case 23 -> 212;
            case 24 -> 73;
            case 25 -> 104;
            case 26 -> 86;
            case 27 -> 34;
            case 28 -> 199;
            case 29 -> 133;
            case 30 -> 179;
            case 31 -> 165;
            case 32 -> 214;
            case 33 -> 33;
            case 34 -> 167;
            case 35 -> 26;
            case 36 -> 181;
            case 37 -> 238;
            case 38 -> 13;
            case 39 -> 70;
            case 40 -> 187;
            case 41 -> 20;
            case 42 -> 25;
            case 43 -> 172;
            case 44 -> 9;
            case 45 -> 30;
            case 46 -> 143;
            case 47 -> 49;
            case 48 -> 48;
            case 49 -> 125;
            case 50 -> 47;
            case 51 -> 124;
            case 52 -> 139;
            case 53 -> 230;
            case 54 -> 4;
            case 55 -> 51;
            case 56 -> 8;
            case 57 -> 134;
            case 58 -> 227;
            case 59 -> 236;
            case 60 -> 100;
            case 61 -> 200;
            case 62 -> 157;
            case 63 -> 32;
            case 64 -> 128;
            case 65 -> 231;
            case 66 -> 40;
            case 67 -> 146;
            case 68 -> 152;
            case 69 -> 78;
            case 70 -> 228;
            case 71 -> 154;
            case 72 -> 14;
            case 73 -> 21;
            case 74 -> 85;
            case 75 -> 42;
            case 76 -> 169;
            case 77 -> 82;
            case 78 -> 57;
            case 79 -> 137;
            case 80 -> 188;
            case 81 -> 94;
            case 82 -> 140;
            case 83 -> 206;
            case 84 -> 182;
            case 85 -> 175;
            case 86 -> 233;
            case 87 -> 22;
            case 88 -> 209;
            case 89 -> 119;
            case 90 -> 55;
            case 91 -> 120;
            case 92 -> 3;
            case 93 -> 76;
            case 94 -> 201;
            case 95 -> 151;
            case 96 -> 10;
            case 97 -> 102;
            case 98 -> 115;
            case 99 -> 196;
            case 100 -> 130;
            case 101 -> 142;
            case 102 -> 147;
            case 103 -> 195;
            case 104 -> 56;
            case 105 -> 105;
            case 106 -> 44;
            case 107 -> 114;
            case 108 -> 131;
            case 109 -> 58;
            case 110 -> 103;
            case 111 -> 84;
            case 112 -> 98;
            case 113 -> 129;
            case 114 -> 31;
            case 115 -> 54;
            case 116 -> 220;
            case 117 -> 248;
            case 118 -> 50;
            case 119 -> 65;
            case 120 -> 121;
            case 121 -> 63;
            case 122 -> 161;
            case 123 -> 155;
            case 124 -> 101;
            case 125 -> 207;
            case 126 -> 247;
            case 127 -> 235;
            case 128 -> 53;
            case 129 -> 225;
            case 130 -> 244;
            case 131 -> 229;
            case 132 -> 218;
            case 133 -> 6;
            case 134 -> 183;
            case 135 -> 27;
            case 136 -> 189;
            case 137 -> 245;
            case 138 -> 217;
            case 139 -> 170;
            case 140 -> 11;
            case 141 -> 39;
            case 142 -> 250;
            case 143 -> 241;
            case 144 -> 71;
            case 145 -> 123;
            case 146 -> 251;
            case 147 -> 87;
            case 148 -> 12;
            case 149 -> 43;
            case 150 -> 186;
            case 151 -> 216;
            case 152 -> 223;
            case 153 -> 19;
            case 154 -> 221;
            case 155 -> 141;
            case 156 -> 97;
            case 157 -> 67;
            case 158 -> 52;
            case 159 -> 99;
            case 160 -> 16;
            case 161 -> 242;
            case 162 -> 29;
            case 163 -> 126;
            case 164 -> 23;
            case 165 -> 210;
            case 166 -> 173;
            case 167 -> 148;
            case 168 -> 91;
            case 169 -> 190;
            case 170 -> 246;
            case 171 -> 64;
            case 172 -> 116;
            case 173 -> 234;
            case 174 -> 90;
            case 175 -> 177;
            case 176 -> 69;
            case 177 -> 108;
            case 178 -> 117;
            case 179 -> 252;
            case 180 -> 0;
            case 181 -> 213;
            case 182 -> 162;
            case 183 -> 163;
            case 184 -> 83;
            case 185 -> 17;
            case 186 -> 110;
            case 187 -> 176;
            case 188 -> 193;
            case 189 -> 158;
            case 190 -> 62;
            case 191 -> 171;
            case 192 -> 36;
            case 193 -> 38;
            case 194 -> 122;
            case 195 -> 156;
            case 196 -> 208;
            case 197 -> 197;
            case 198 -> 1;
            case 199 -> 205;
            case 200 -> 204;
            case 201 -> 249;
            case 202 -> 118;
            case 203 -> 164;
            case 204 -> 239;
            case 205 -> 160;
            case 206 -> 184;
            case 207 -> 194;
            case 208 -> 81;
            case 209 -> 153;
            case 210 -> 144;
            case 211 -> 178;
            case 212 -> 111;
            case 213 -> 224;
            case 214 -> 106;
            case 215 -> 66;
            case 216 -> 127;
            case 217 -> 35;
            case 218 -> 243;
            case 219 -> 185;
            case 220 -> 88;
            case 221 -> 72;
            case 222 -> 15;
            case 223 -> 237;
            case 224 -> 77;
            case 225 -> 222;
            case 226 -> 109;
            case 227 -> 174;
            case 228 -> 150;
            case 229 -> 93;
            case 230 -> 198;
            case 231 -> 136;
            case 232 -> 59;
            case 233 -> 232;
            case 234 -> 2;
            case 235 -> 145;
            case 236 -> 226;
            case 237 -> 89;
            case 238 -> 37;
            case 239 -> 254;
            case 240 -> 112;
            case 241 -> 41;
            case 242 -> 107;
            case 243 -> 60;
            case 244 -> 95;
            case 245 -> 45;
            case 246 -> 159;
            case 247 -> 166;
            case 248 -> 79;
            case 249 -> 202;
            case 250 -> 96;
            case 251 -> 240;
            case 252 -> 211;
            case 253 -> 7;
            case 254 -> 191;
            default -> 5;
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

   private static record m(int s, class_1921 j, int r, int m, class_9801 T) {
      public int slot() {
         return this.s;
      }

      public class_1921 outline() {
         return this.j;
      }

      public int firstVertex() {
         return this.r;
      }

      public int vertexCount() {
         return this.m;
      }

      public class_9801 mesh() {
         return this.T;
      }
   }
}
