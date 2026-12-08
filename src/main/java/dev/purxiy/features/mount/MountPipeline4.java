package dev.purxiy.features.mount;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

final class MountPipeline4 {
   private static final int b;
   private static final RenderPipeline y;
   private static final RenderPipeline U;
   private static GpuBuffer G;
   private static ByteBuffer L;
   private static final Matrix4f E;
   private static final Matrix4f X;
   private static final Matrix4f o;
   private static final Matrix4f h;
   private static boolean g;
   private static final String[] a;
   private static final String[] c;

   private static RenderPipeline k(String var0, BlendFunction var1, String var2, long var3) {
      Builder var10000 = RenderPipeline.builder(new Snippet[0]);
      var10000 = var10000.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/garage_decal_" + var0));
      var10000 = var10000.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage_composite"));
      var10000 = var10000.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/garage_decal")).withShaderDefine(var2);
      var10000 = var10000.withUniform("GarageDecal", class_10789.field_60031);
      Builder var5 = var10000.withSampler("SceneDepth")
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(var1)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var2.equals("SHADOW")) {
         var5.withSampler("GroundMap");
      }

      return var5.build();
   }

   private MountPipeline4() {
   }

   static void frame(Matrix4f var0, Matrix4f var1) {
      o.set(var0);
      h.set(var1);
      g = true;
   }

   static Matrix4f view() {
      return o;
   }

   static Matrix4f projection() {
      return h;
   }

   static void render(WorldRenderContext var0, class_310 var1, float var2, MountVehicles.w var3, MountPipeline3.Inner_k var4, class_243 var5, class_243 var6, MountPipeline3.v var7) {
      int var2x = 0;
      long var8 = 83236094455487L;
      long var10 = var8 ^ 90324712370400L;
      long var12 = (var8 ^ 57368599423074L) >>> 8;
      int var14 = (int)((var8 ^ 57368599423074L) << 56 >>> 56);
      if (g) {
         GpuDevice var15 = RenderSystem.getDevice();
         if (var15.precompilePipeline(y).isValid() && var15.precompilePipeline(U).isValid()) {
            class_276 var16 = var1.method_1522();
            if (var16.method_71639() != null && var16.method_71640() != null) {
               if (G == null) {
                  G = var15.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     int var10001x = 1246606770 - 24472;
                     int var10002x = (int)var10;
                     return "Purxiy garage decals";
                  }), 136, 272L);
                  L = MemoryUtil.memAlloc(272);
               }

               E.set(h).mul(o).invert();
               float var17 = (float)Math.toRadians((double)(-MountSounds2.yaw(var2)));
               X.identity()
                  .rotateY(-var17)
                  .translate((float)(var6.field_1352 - var5.field_1352), (float)(var6.field_1351 - var5.field_1351), (float)(var6.field_1350 - var5.field_1350));
               Vector3f var18 = new Vector3f(var7.T);
               new Matrix4f().rotateY(-var17).transformDirection(var18);
               Std140Builder var19 = Std140Builder.intoBuffer(L.clear()).putMat4f(E).putMat4f(X);
               float var20 = var3.bike()
                  ? var3.wheels()[0].halfWidth() + 0.12F
                  : Math.min(var3.halfWidth(), var3.track() / 2.0F + var3.wheels()[0].halfWidth() + 0.03F);
               float var21 = (var3.hi().z - var3.lo().z) / 2.0F * (var3.bike() ? 0.9F : 0.97F);
               float var22 = (var3.hi().z + var3.lo().z) / 2.0F;
               float var23 = Math.clamp(var7.E / 0.62F, 0.0F, 1.0F);
               var23 *= var23;
               float var24 = Math.min(1.0F, 0.35F + 0.65F * var7.N) * (0.5F + 0.5F * var7.z) * var23;
               var19.putVec4(var20, var21, var22, var24);
               var19.putVec4(var18.x, var18.y, var18.z, var7.z * (1.0F - 0.7F * var7.y) * var7.N * var7.N * var23);
               float[] var25 = var4.g.q;
               float[] var26 = var4.g.D;
               var19.putVec4(var25[0], var25[1], 1.0F / (var26[0] - var25[0]), 1.0F / (var26[1] - var25[1]));
               int var27 = Math.min(2, var3.headlights().size());

               for (int var28 = 0; var28 < 2; var28++) {
                  if (var28 < var27) {
                     MountVehicles.q var29 = var3.headlights().get(var28);
                     var19.putVec4(var29.position().x, var29.position().y, var29.position().z, var7.q);
                     var19.putVec4(var29.direction().x, var29.direction().y, var29.direction().z, var7.S * 0.0F);
                  } else {
                     var19.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                     var19.putVec4(0.0F, 0.0F, 1.0F, 0.0F);
                  }
               }

               var19.putVec4(var3.hi().z, var3.lo().z, var7.j, var7.m);
               var19.putVec4(var7.f, var3.height(), 0.0F, 0.0F);
               CommandEncoder var35 = var15.createCommandEncoder();
               var35.writeToBuffer(G.slice(), var19.get());
               RenderPass var36 = var35.createRenderPass(() -> {
                  long var3x = var12 << 8 | (long)var2x << 56 >>> 56;
                  return a(1020642090 - 27844, 1020642090 - 27495, (int)var3x);
               }, var16.method_71639(), OptionalInt.empty());

               try {
                  var36.setPipeline(y);
                  var36.setUniform("GarageDecal", G);
                  var36.bindTexture("GroundMap", var4.groundView(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                  var36.bindTexture("SceneDepth", var16.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  var36.draw(0, 3);
                  MountDrawn.drawn(false);
                  if (var7.q > 0.01F || var7.m > 0.01F || var7.f > 0.01F || var7.j > 0.01F) {
                     var36.setPipeline(U);
                     var36.setUniform("GarageDecal", G);
                     var36.bindTexture("SceneDepth", var16.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     var36.draw(0, 3);
                     MountDrawn.drawn(false);
                  }
               } catch (Throwable var33) {
                  if (var36 != null) {
                     try {
                        var36.close();
                     } catch (Throwable var32) {
                        var33.addSuppressed(var32);
                     }
                  }

                  throw var33;
               }

               if (var36 != null) {
                  var36.close();
               }
            }
         }
      }
   }

   static void close() {
      if (G != null) {
         G.close();
      }

      if (L != null) {
         MemoryUtil.memFree(L);
      }

      G = null;
      L = null;
      g = false;
   }

   public static void releasePipelines() {
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(y);
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(U);
   }
   static {
      long var9 = 20734382406761L;
      long var11 = var9 ^ 11809181434134L;
      String[] var7 = new String[16];
      int var5 = 0;
      String var4 = "ÕE'0'×Ôñ\b\u0085V´\u0018Üz\u008dÌ\u0006ÜÅ\u0003Â\u0096¼\t+%E\u0092\u0094\u0092ç)Ö\u0005dNî\u009eö\n\u00ad\u0099\t-]=\u009cé\u0090Ë\u00065\"::µ§\u0014Ö1\u0012úÇ.\u0007\u0006\u001bÙ0°Q&u;Å°\u000bW\u000b\u0089Ï\fª\n\u0002\u0015\u001e³\u008bj\u0006ý½'Í\u0012]\u0015\"\u0095Ù*ø\u0094/\u0099w\u0088¹\u0015ââÌ\u0010Öpá\u0018\u0086\u0016^\u0092%\ff^Ø\u0018)Mñ\u0080mÐwp£ /Ã\u001d\u0098\u0005Ók\u001c>¬\u0014Û&³\u0018ór\u0081\u008dË¨*\u009e\u0012ã\u001e\u0094Ç¤ÄT\tIt\t¸\u001d×Ö\u0081ð";
      int var6 = "ÕE'0'×Ôñ\b\u0085V´\u0018Üz\u008dÌ\u0006ÜÅ\u0003Â\u0096¼\t+%E\u0092\u0094\u0092ç)Ö\u0005dNî\u009eö\n\u00ad\u0099\t-]=\u009cé\u0090Ë\u00065\"::µ§\u0014Ö1\u0012úÇ.\u0007\u0006\u001bÙ0°Q&u;Å°\u000bW\u000b\u0089Ï\fª\n\u0002\u0015\u001e³\u008bj\u0006ý½'Í\u0012]\u0015\"\u0095Ù*ø\u0094/\u0099w\u0088¹\u0015ââÌ\u0010Öpá\u0018\u0086\u0016^\u0092%\ff^Ø\u0018)Mñ\u0080mÐwp£ /Ã\u001d\u0098\u0005Ók\u001c>¬\u0014Û&³\u0018ór\u0081\u008dË¨*\u009e\u0012ã\u001e\u0094Ç¤ÄT\tIt\t¸\u001d×Ö\u0081ð"
         .length();
      char var3 = 17;
      int var14 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var14, var14 + var3);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label47: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var8 = 0;
               var32 = var19;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var19;
                  var10004 = var8;
               } else {
                  var32 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var45 = var19;
                  var10004 = var8;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var8 % 7) {
                     case 0 -> 124;
                     case 1 -> 57;
                     case 2 -> 111;
                     case 3 -> 88;
                     case 4 -> 61;
                     case 5 -> 116;
                     default -> 60;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var32;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var45 = var32;
                     var10004 = var8;
                  }
               }
            }

            String var52 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var52;
                  if ((var14 += var3) >= var6) {
                     a = var7;
                     c = new String[16];
                     long var38 = 6105632451512466809L ^ var9;
                     int var26 = -1;
                     long var0 = var38;
                     b = (int)var0;
                     int var16 = 1719769470 - (char)-21341;
                     var26 = -1719769470 - -((char)-15374);
                     int var39 = (int)var9;
                     int var40 = 1719769470 - (char)-21336;
                     int var53 = 1719769470 - (char)-11097;
                     int var55 = (int)var9;
                     y = k("shadow", BlendFunction.TRANSLUCENT, "SHADOW", var11);
                     int var17 = 1719769470 - (char)-21335;
                     var26 = 1719769470 - (char)-18127;
                     int var41 = (int)var9;
                     BlendFunction var29 = new BlendFunction(SourceFactor.ONE, DestFactor.ONE);
                     int var42 = 1719769470 - (char)-21343;
                     int var54 = -1719769470 - -((char)-13688);
                     var55 = (int)var9;
                     U = k("light", var29, "LIGHT", var11);
                     E = new Matrix4f();
                     X = new Matrix4f();
                     o = new Matrix4f();
                     h = new Matrix4f();
                     break label52;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var52;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label52;
                  }

                  var4 = "zDó\u0096\u0002Jw\u0007í\u0016\u000b·bË\u001fò´\nÈPQ\u0016";
                  var6 = "zDó\u0096\u0002Jw\u0007í\u0016\u000b·bË\u001fò´\nÈPQ\u0016".length();
                  var3 = '\n';
                  var14 = -1;
            }

            var10000 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -28489) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 232;
            case 1 -> 94;
            case 2 -> 48;
            case 3 -> 19;
            case 4 -> 109;
            case 5 -> 218;
            case 6 -> 82;
            case 7 -> 179;
            case 8 -> 35;
            case 9 -> 224;
            case 10 -> 157;
            case 11 -> 129;
            case 12 -> 112;
            case 13 -> 164;
            case 14 -> 108;
            case 15 -> 123;
            case 16 -> 78;
            case 17 -> 158;
            case 18 -> 194;
            case 19 -> 107;
            case 20 -> 212;
            case 21 -> 51;
            case 22 -> 111;
            case 23 -> 83;
            case 24 -> 15;
            case 25 -> 135;
            case 26 -> 3;
            case 27 -> 192;
            case 28 -> 90;
            case 29 -> 85;
            case 30 -> 20;
            case 31 -> 74;
            case 32 -> 104;
            case 33 -> 243;
            case 34 -> 34;
            case 35 -> 196;
            case 36 -> 91;
            case 37 -> 114;
            case 38 -> 156;
            case 39 -> 29;
            case 40 -> 242;
            case 41 -> 172;
            case 42 -> 221;
            case 43 -> 182;
            case 44 -> 149;
            case 45 -> 47;
            case 46 -> 193;
            case 47 -> 138;
            case 48 -> 203;
            case 49 -> 70;
            case 50 -> 246;
            case 51 -> 159;
            case 52 -> 68;
            case 53 -> 189;
            case 54 -> 103;
            case 55 -> 4;
            case 56 -> 69;
            case 57 -> 201;
            case 58 -> 235;
            case 59 -> 125;
            case 60 -> 18;
            case 61 -> 133;
            case 62 -> 217;
            case 63 -> 40;
            case 64 -> 101;
            case 65 -> 188;
            case 66 -> 191;
            case 67 -> 87;
            case 68 -> 130;
            case 69 -> 160;
            case 70 -> 120;
            case 71 -> 131;
            case 72 -> 148;
            case 73 -> 227;
            case 74 -> 81;
            case 75 -> 165;
            case 76 -> 142;
            case 77 -> 126;
            case 78 -> 86;
            case 79 -> 102;
            case 80 -> 72;
            case 81 -> 100;
            case 82 -> 245;
            case 83 -> 61;
            case 84 -> 42;
            case 85 -> 44;
            case 86 -> 230;
            case 87 -> 190;
            case 88 -> 41;
            case 89 -> 57;
            case 90 -> 228;
            case 91 -> 229;
            case 92 -> 204;
            case 93 -> 219;
            case 94 -> 200;
            case 95 -> 128;
            case 96 -> 84;
            case 97 -> 143;
            case 98 -> 214;
            case 99 -> 119;
            case 100 -> 161;
            case 101 -> 96;
            case 102 -> 92;
            case 103 -> 231;
            case 104 -> 32;
            case 105 -> 205;
            case 106 -> 59;
            case 107 -> 171;
            case 108 -> 65;
            case 109 -> 121;
            case 110 -> 46;
            case 111 -> 180;
            case 112 -> 247;
            case 113 -> 151;
            case 114 -> 99;
            case 115 -> 56;
            case 116 -> 251;
            case 117 -> 210;
            case 118 -> 28;
            case 119 -> 234;
            case 120 -> 163;
            case 121 -> 255;
            case 122 -> 13;
            case 123 -> 211;
            case 124 -> 64;
            case 125 -> 144;
            case 126 -> 213;
            case 127 -> 117;
            case 128 -> 254;
            case 129 -> 236;
            case 130 -> 31;
            case 131 -> 106;
            case 132 -> 152;
            case 133 -> 184;
            case 134 -> 71;
            case 135 -> 187;
            case 136 -> 73;
            case 137 -> 195;
            case 138 -> 12;
            case 139 -> 239;
            case 140 -> 8;
            case 141 -> 202;
            case 142 -> 222;
            case 143 -> 54;
            case 144 -> 167;
            case 145 -> 185;
            case 146 -> 154;
            case 147 -> 79;
            case 148 -> 95;
            case 149 -> 183;
            case 150 -> 89;
            case 151 -> 136;
            case 152 -> 17;
            case 153 -> 49;
            case 154 -> 26;
            case 155 -> 220;
            case 156 -> 250;
            case 157 -> 145;
            case 158 -> 7;
            case 159 -> 25;
            case 160 -> 16;
            case 161 -> 146;
            case 162 -> 233;
            case 163 -> 80;
            case 164 -> 198;
            case 165 -> 10;
            case 166 -> 225;
            case 167 -> 39;
            case 168 -> 122;
            case 169 -> 45;
            case 170 -> 75;
            case 171 -> 177;
            case 172 -> 173;
            case 173 -> 43;
            case 174 -> 175;
            case 175 -> 97;
            case 176 -> 58;
            case 177 -> 110;
            case 178 -> 223;
            case 179 -> 115;
            case 180 -> 249;
            case 181 -> 23;
            case 182 -> 197;
            case 183 -> 66;
            case 184 -> 77;
            case 185 -> 238;
            case 186 -> 226;
            case 187 -> 181;
            case 188 -> 38;
            case 189 -> 132;
            case 190 -> 137;
            case 191 -> 36;
            case 192 -> 22;
            case 193 -> 150;
            case 194 -> 62;
            case 195 -> 113;
            case 196 -> 33;
            case 197 -> 216;
            case 198 -> 53;
            case 199 -> 253;
            case 200 -> 37;
            case 201 -> 240;
            case 202 -> 208;
            case 203 -> 21;
            case 204 -> 199;
            case 205 -> 98;
            case 206 -> 134;
            case 207 -> 14;
            case 208 -> 241;
            case 209 -> 5;
            case 210 -> 30;
            case 211 -> 176;
            case 212 -> 0;
            case 213 -> 11;
            case 214 -> 209;
            case 215 -> 55;
            case 216 -> 93;
            case 217 -> 170;
            case 218 -> 63;
            case 219 -> 207;
            case 220 -> 88;
            case 221 -> 118;
            case 222 -> 153;
            case 223 -> 147;
            case 224 -> 168;
            case 225 -> 27;
            case 226 -> 244;
            case 227 -> 127;
            case 228 -> 1;
            case 229 -> 252;
            case 230 -> 139;
            case 231 -> 2;
            case 232 -> 105;
            case 233 -> 206;
            case 234 -> 248;
            case 235 -> 124;
            case 236 -> 50;
            case 237 -> 60;
            case 238 -> 141;
            case 239 -> 166;
            case 240 -> 174;
            case 241 -> 52;
            case 242 -> 186;
            case 243 -> 140;
            case 244 -> 178;
            case 245 -> 162;
            case 246 -> 76;
            case 247 -> 169;
            case 248 -> 24;
            case 249 -> 237;
            case 250 -> 215;
            case 251 -> 116;
            case 252 -> 9;
            case 253 -> 155;
            case 254 -> 6;
            default -> 67;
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
}
