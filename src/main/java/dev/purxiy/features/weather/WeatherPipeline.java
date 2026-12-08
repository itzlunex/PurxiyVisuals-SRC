package dev.purxiy.features.weather;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class WeatherPipeline {
   private static final RenderPipeline Z;
   private static final Matrix4f q;
   private static GpuBuffer t;
   private static ByteBuffer H;
   private static long D;
   private static float p;
   private static float n;
   private static float o;
   private static float i;
   private static float E;
   private static class_638 h;
   private static String W;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

   private WeatherPipeline() {
   }

   public static void capture(Matrix4f var0, Matrix4f var1) {
      q.set(var1).mul(var0).invert();
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      int var16 = 0;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      long var3 = 121927153026013L;
      long var5 = var3 ^ 119237759255153L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") && !dev.purxiy.core.iris.IrisCompat.inUse()) {
         class_310 var7 = class_310.method_1551();
         long var8 = System.nanoTime();
         float var10 = D == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - D) * 1.0E-9F);
         D = var8;
         if (h != var7.field_1687) {
            E = 0.0F;
            i = 0.0F;
            o = 0.0F;
            n = 0.0F;
            h = var7.field_1687;
         }

         if (h != null) {
            if (var7.method_1493()) {
               var10 = 0.0F;
            }

            WeatherModule var11;
            boolean var12;
            float var13;
            label65: {
               p += var10;
               var11 = WeatherPipeline4.K;
               var12 = var11.enabled() && var7.field_1773.method_19418().method_19334() == class_5636.field_27888;
               var13 = 1.0F - (float)Math.exp((double)(-var10) * 1.6);
               if (var12) {
                  if (var11.t.is("Rain")) {
                     var16 = 1;
                     break label65;
                  }
               }

               var16 = 0;
            }

            label60: {
               n = n + ((float)var16 - n) * var13;
               if (var12) {
                  int var26 = 1621466970 - 16721;
                  int var30 = (int)var3;
                  if (var11.t.is("Snow")) {
                     var17 = 1;
                     break label60;
                  }
               }

               var17 = 0;
            }

            label55: {
               o = o + ((float)var17 - o) * var13;
               if (var12) {
                  int var27 = 1621466970 - 15324;
                  int var31 = (int)var3;
                  if (var11.t.is("Fire")) {
                     var18 = 1;
                     break label55;
                  }
               }

               var18 = 0;
            }

            label50: {
               i = i + ((float)var18 - i) * var13;
               if (var12) {
                  int var28 = -1621466970 - -26563;
                  int var32 = (int)var3;
                  if (var11.t.is("Rain") && var11.j.enabled()) {
                     var19 = 1;
                     break label50;
                  }
               }

               var19 = 0;
            }

            E = E + ((float)var19 - E) * var13;
            if (!((double)(n + o + i) < 0.001)) {
               int var29 = (int)var3;
               class_9916 var14 = var0.method_61911("purxiy_weather_atmosphere");
               var1.field_53091 = var14.method_61933(var1.field_53091);
               class_9925 var15 = var1.field_53091;
               var14.method_61929(
                  () -> {
                     long var6 = var5 ^ 43151018180257L;
                     long var8x = (var5 ^ 51938597139639L) >>> 16;
                     int var10x = (int)((var5 ^ 51938597139639L) << 48 >>> 48);
                     boolean var11x = false;

                     try {
                        class_276 var12x = (class_276)var15.get();
                        GpuTextureView var13x = var12x.method_71639();
                        GpuTextureView var14x = var12x.method_71640();
                        if (var13x == null || var14x == null) {
                           return;
                        }

                        GpuDevice var15x = RenderSystem.getDevice();
                        if (!var15x.precompilePipeline(Z).isValid()) {
                           W = a(-1424861970 + -10002, 1424861970 + 8948, (int)var5);
                           return;
                        }

                        if (t == null) {
                           Supplier var25x = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                              long var3xx = var8x << 16 | (long)var10x << 48 >>> 48;
                              return a(1320399180 + 10272, -1320399180 - -6519, (int)var3xx);
                           });
                           short var30x = 6929;
                           long var34 = 1755619152522460727L ^ var5;
                           t = var15x.createBuffer(var25x, 136, e);
                           short var10000x = 16706;
                           long var26x = 1641920561995474021L ^ var5;
                           H = MemoryUtil.memAlloc(128);
                        }

                        class_243 var16x = var7.field_1773.method_19418().method_71156();
                        ByteBuffer var17x = Std140Builder.intoBuffer(H.clear())
                           .putMat4f(q)
                           .putVec4((float)var13x.getWidth(0), (float)var13x.getHeight(0), p, WeatherPipeline4.flash())
                           .putVec4(n, o, i, E)
                           .putVec4(
                              (float)(var16x.field_1352 % 4096.0),
                              (float)var16x.field_1351,
                              (float)(var16x.field_1350 % 4096.0),
                              Math.max(196.0F, (float)var16x.field_1351 + 45.0F)
                           )
                           .putVec4(Math.max(0.18F, 1.0F - (float)h.method_8594() / 15.0F), var11.O.floatValue(), MixinListener_Y1.skyPresence(), 0.0F)
                           .get();
                        CommandEncoder var18x = var15x.createCommandEncoder();
                        var18x.writeToBuffer(t.slice(), var17x);
                        RenderPass var19x = var18x.createRenderPass(() -> {
                           int var10000xx = 1242412530 + 23927;
                           int var10001xx = -1242412530 + -25370;
                           int var10002xx = (int)var6;
                           return "Purxiy weather atmosphere";
                        }, var13x, OptionalInt.empty());

                        try {
                           var19x.setPipeline(Z);
                           int var27x = -1424861970 + -10001;
                           int var31x = -1424861970 + -9396;
                           int var35 = (int)var5;
                           var19x.setUniform("Fog", var2);
                           var27x = -1424861970 + -10011;
                           var31x = 1424861970 - 10645;
                           var35 = (int)var5;
                           var19x.setUniform("WeatherAtmosphere", t);
                           var27x = -1424861970 + -10019;
                           var31x = 1424861970 + 3822;
                           var35 = (int)var5;
                           var19x.bindTexture("DepthSampler", var14x, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                           var19x.draw(0, 3);
                        } catch (Throwable var23x) {
                           if (var19x != null) {
                              try {
                                 var19x.close();
                              } catch (Throwable var22x) {
                                 var23x.addSuppressed(var22x);
                              }
                           }

                           throw var23x;
                        }

                        if (var19x != null) {
                           var19x.close();
                        }
                     } catch (Exception var24x) {
                        if (!var24x.toString().equals(W)) {
                           int var10001x = -1424861970 + -10013;
                           int var10002x = 1424861970 + 18856;
                           int var10003x = (int)var5;
                           dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Weather atmosphere rendering failed", var24x);
                        }

                        W = var24x.toString();
                     }
                  }
               );
            }
         }
      }
   }

   public static String lastError() {
      return W;
   }

   public static float storminess() {
      return E * (1.0F - MixinListener_Y1.skyPresence());
   }

   public static boolean hideVanillaClouds() {
      return storminess() > 0.02F && W == null;
   }

   public static void close() {
      if (t != null) {
         t.close();
         t = null;
      }

      if (H != null) {
         MemoryUtil.memFree(H);
         H = null;
      }

      h = null;
      E = 0.0F;
      i = 0.0F;
      o = 0.0F;
      n = 0.0F;
      D = 0L;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (Z != null) {
            dev.purxiy.loader.fabric.bridge.MixinPipeline.release(Z);
         }
      } catch (Exception var29) {
         var2++;
      } finally {
         ;
      }

      try {
         if (t != null) {
            t.close();
         }
      } catch (Exception var27) {
         var2++;
      } finally {
         t = null;
      }

      try {
         if (H != null) {
            MemoryUtil.memFree(H);
         }
      } catch (Exception var25) {
         var2++;
      } finally {
         H = null;
      }

      close();
      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      long var13 = 23696350354154L;
      String[] var11 = new String[20];
      int var9 = 0;
      String var8 = ":ÝD\u0001K;MA/\u009bÑZ<Å\u001f¥xr\u001eÕý\u000eG¹hñ\u001a\u0012p\r+\u0099á\u0086óö5+\u0080\u00914\u008eh\u0094Om\f÷$O¢.Fj\u009bzÒÏ\u0018\u001b¡sÃ\u008f$\u000b`Ànåî4\u001aÄ=ß&\u0004\u0093p\u000e«R0±Ej\u000e\u009c<,*\u0007°äN\u007f»M\u00ad\u009a \u0004Ì_Â¤$µ8¿\t\u0095hl\u0011\u0090\u0083\u0095\u001bE´®´BäÆl\u0011x\u0081\u0010\u008eFNöävT\u0010\u0098\u0098\u0099\u0091\u0003È£ý\u0017fX¼wUë®\u0082bxHÉ$ÏCÓðR=\u0084\u0017\u0080D\u0011\u0003\u0087±ÖÂþäPÞ\u0003Õ\u0002ó\u009ebÎí\u0017\u008b\u0018\u0001\u007fâêX¢¼|\u0093I_ß,Ñ\u001d\u0012\u0080\u008c \u0081²#o\u001b<Es\u008cÒ\u007f\r²\u001a\u0012K\u001b\u001bryyâ/¶°qÝ/Ê\fÑ\u0005Ýèãíæ\u0093\u0003,ùa\u0004\f^ýs\u0004\u0014_sQ\u0004ÅúÄç\u0011Â8\u0089!Å\u0000\u0004\u008fÂøV}\u0083ql3,\fN\u0099x\u0015È°¶Eá\t¼c";
      int var10 = ":ÝD\u0001K;MA/\u009bÑZ<Å\u001f¥xr\u001eÕý\u000eG¹hñ\u001a\u0012p\r+\u0099á\u0086óö5+\u0080\u00914\u008eh\u0094Om\f÷$O¢.Fj\u009bzÒÏ\u0018\u001b¡sÃ\u008f$\u000b`Ànåî4\u001aÄ=ß&\u0004\u0093p\u000e«R0±Ej\u000e\u009c<,*\u0007°äN\u007f»M\u00ad\u009a \u0004Ì_Â¤$µ8¿\t\u0095hl\u0011\u0090\u0083\u0095\u001bE´®´BäÆl\u0011x\u0081\u0010\u008eFNöävT\u0010\u0098\u0098\u0099\u0091\u0003È£ý\u0017fX¼wUë®\u0082bxHÉ$ÏCÓðR=\u0084\u0017\u0080D\u0011\u0003\u0087±ÖÂþäPÞ\u0003Õ\u0002ó\u009ebÎí\u0017\u008b\u0018\u0001\u007fâêX¢¼|\u0093I_ß,Ñ\u001d\u0012\u0080\u008c \u0081²#o\u001b<Es\u008cÒ\u007f\r²\u001a\u0012K\u001b\u001bryyâ/¶°qÝ/Ê\fÑ\u0005Ýèãíæ\u0093\u0003,ùa\u0004\f^ýs\u0004\u0014_sQ\u0004ÅúÄç\u0011Â8\u0089!Å\u0000\u0004\u008fÂøV}\u0083ql3,\fN\u0099x\u0015È°¶Eá\t¼c"
         .length();
      char var7 = 27;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var43;
            label56: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var12 = 0;
               var43 = var25;
               int _vf_len_1 = var10003;
               char[] var58;
               int var10004;
               if (var10003 <= 1) {
                  var58 = var25;
                  var10004 = var12;
               } else {
                  var43 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var58 = var25;
                  var10004 = var12;
               }

               while (true) {
                  var58[var10004] = (char)(var58[var10004] ^ switch (var12 % 7) {
                     case 0 -> 9;
                     case 1 -> 46;
                     case 2 -> 44;
                     case 3 -> 94;
                     case 4 -> 84;
                     case 5 -> 112;
                     default -> 33;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var58 = var43;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var58 = var43;
                     var10004 = var12;
                  }
               }
            }

            String var65 = new String(var43).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var65;
                  if ((var16 += var7) >= var10) {
                     a = var11;
                     b = new String[20];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "Ù\u001fT\u0083\"\u009feù33\u0010ú/@?£";
                     int var3 = "Ù\u001fT\u0083\"\u009feù33\u0010ú/@?£".length();
                     int var0 = 0;

                     do {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var32 = var1++;
                        long var73 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var66 = -1;
                        var4[var32] = var73;
                     } while (var0 < var3);

                     c = var4;
                     d = new Integer[2];
                     long var49 = 23696350354026L ^ var13;
                     int var34 = -1;
                     e = var49;
                     Builder var18 = RenderPipeline.builder(new Snippet[0]);
                     var34 = -1015792500 - -14864;
                     int var50 = -1015792500 + -10673;
                     int var67 = (int)var13;
                     Builder var19 = var18.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/weather_atmosphere"));
                     var34 = -1015792500 - -14856;
                     int var51 = -1015792500 + -12835;
                     int var68 = (int)var13;
                     Builder var20 = var19.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_atmosphere"));
                     var34 = -1015792500 - -14858;
                     int var52 = 1015792500 + 8054;
                     int var69 = (int)var13;
                     Builder var21 = var20.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/weather_atmosphere"));
                     var34 = -1015792500 - -14852;
                     int var53 = -1015792500 + -14819;
                     int var70 = (int)var13;
                     Builder var22 = var21.withUniform("Fog", class_10789.field_60031);
                     var34 = -1015792500 - -14848;
                     int var54 = -1015792500 - -8057;
                     int var71 = (int)var13;
                     Builder var23 = var22.withUniform("WeatherAtmosphere", class_10789.field_60031);
                     var34 = -1015792500 - -14866;
                     int var55 = 1015792500 + 7861;
                     int var72 = (int)var13;
                     Z = var23.withSampler("DepthSampler")
                        .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
                        .withDepthWrite(false)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .withVertexFormat(class_290.field_60033, class_5596.field_27379)
                        .build();
                     q = new Matrix4f();
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var65;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "Ñó\u001fFg}#\u0089/ÄÃl\\1eqñ\u0095zº\u0016%Ó¾M\u0019Ìè\u0098%\u0097\u0011B\u0004\u0093uTZ®÷D©E\u008eìÙÄI\u00893\u0006";
                  var10 = "Ñó\u001fFg}#\u0089/ÄÃl\\1eqñ\u0095zº\u0016%Ó¾M\u0019Ìè\u0098%\u0097\u0011B\u0004\u0093uTZ®÷D©E\u008eìÙÄI\u00893\u0006".length();
                  var7 = 25;
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -5002) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 232;
            case 1 -> 211;
            case 2 -> 176;
            case 3 -> 244;
            case 4 -> 186;
            case 5 -> 213;
            case 6 -> 191;
            case 7 -> 146;
            case 8 -> 73;
            case 9 -> 190;
            case 10 -> 116;
            case 11 -> 67;
            case 12 -> 185;
            case 13 -> 145;
            case 14 -> 17;
            case 15 -> 136;
            case 16 -> 226;
            case 17 -> 66;
            case 18 -> 141;
            case 19 -> 79;
            case 20 -> 35;
            case 21 -> 200;
            case 22 -> 236;
            case 23 -> 139;
            case 24 -> 251;
            case 25 -> 147;
            case 26 -> 133;
            case 27 -> 138;
            case 28 -> 54;
            case 29 -> 72;
            case 30 -> 84;
            case 31 -> 69;
            case 32 -> 241;
            case 33 -> 171;
            case 34 -> 162;
            case 35 -> 120;
            case 36 -> 227;
            case 37 -> 224;
            case 38 -> 202;
            case 39 -> 105;
            case 40 -> 78;
            case 41 -> 121;
            case 42 -> 175;
            case 43 -> 41;
            case 44 -> 209;
            case 45 -> 219;
            case 46 -> 1;
            case 47 -> 102;
            case 48 -> 10;
            case 49 -> 114;
            case 50 -> 255;
            case 51 -> 238;
            case 52 -> 153;
            case 53 -> 206;
            case 54 -> 129;
            case 55 -> 97;
            case 56 -> 36;
            case 57 -> 198;
            case 58 -> 14;
            case 59 -> 181;
            case 60 -> 99;
            case 61 -> 55;
            case 62 -> 91;
            case 63 -> 172;
            case 64 -> 110;
            case 65 -> 21;
            case 66 -> 231;
            case 67 -> 182;
            case 68 -> 123;
            case 69 -> 77;
            case 70 -> 156;
            case 71 -> 169;
            case 72 -> 178;
            case 73 -> 125;
            case 74 -> 11;
            case 75 -> 239;
            case 76 -> 164;
            case 77 -> 250;
            case 78 -> 163;
            case 79 -> 128;
            case 80 -> 170;
            case 81 -> 47;
            case 82 -> 61;
            case 83 -> 210;
            case 84 -> 237;
            case 85 -> 32;
            case 86 -> 34;
            case 87 -> 233;
            case 88 -> 5;
            case 89 -> 18;
            case 90 -> 134;
            case 91 -> 65;
            case 92 -> 16;
            case 93 -> 43;
            case 94 -> 92;
            case 95 -> 37;
            case 96 -> 154;
            case 97 -> 24;
            case 98 -> 27;
            case 99 -> 212;
            case 100 -> 252;
            case 101 -> 3;
            case 102 -> 229;
            case 103 -> 95;
            case 104 -> 249;
            case 105 -> 179;
            case 106 -> 132;
            case 107 -> 23;
            case 108 -> 6;
            case 109 -> 64;
            case 110 -> 155;
            case 111 -> 119;
            case 112 -> 25;
            case 113 -> 158;
            case 114 -> 107;
            case 115 -> 195;
            case 116 -> 93;
            case 117 -> 208;
            case 118 -> 135;
            case 119 -> 221;
            case 120 -> 201;
            case 121 -> 7;
            case 122 -> 112;
            case 123 -> 4;
            case 124 -> 53;
            case 125 -> 152;
            case 126 -> 253;
            case 127 -> 207;
            case 128 -> 89;
            case 129 -> 243;
            case 130 -> 31;
            case 131 -> 160;
            case 132 -> 94;
            case 133 -> 57;
            case 134 -> 51;
            case 135 -> 71;
            case 136 -> 100;
            case 137 -> 174;
            case 138 -> 42;
            case 139 -> 196;
            case 140 -> 246;
            case 141 -> 19;
            case 142 -> 44;
            case 143 -> 217;
            case 144 -> 59;
            case 145 -> 90;
            case 146 -> 80;
            case 147 -> 88;
            case 148 -> 234;
            case 149 -> 254;
            case 150 -> 137;
            case 151 -> 150;
            case 152 -> 180;
            case 153 -> 124;
            case 154 -> 157;
            case 155 -> 106;
            case 156 -> 222;
            case 157 -> 215;
            case 158 -> 70;
            case 159 -> 218;
            case 160 -> 63;
            case 161 -> 166;
            case 162 -> 149;
            case 163 -> 0;
            case 164 -> 20;
            case 165 -> 144;
            case 166 -> 203;
            case 167 -> 223;
            case 168 -> 2;
            case 169 -> 109;
            case 170 -> 33;
            case 171 -> 12;
            case 172 -> 58;
            case 173 -> 52;
            case 174 -> 205;
            case 175 -> 75;
            case 176 -> 118;
            case 177 -> 214;
            case 178 -> 228;
            case 179 -> 142;
            case 180 -> 161;
            case 181 -> 60;
            case 182 -> 130;
            case 183 -> 82;
            case 184 -> 188;
            case 185 -> 40;
            case 186 -> 86;
            case 187 -> 131;
            case 188 -> 173;
            case 189 -> 38;
            case 190 -> 49;
            case 191 -> 29;
            case 192 -> 111;
            case 193 -> 15;
            case 194 -> 104;
            case 195 -> 87;
            case 196 -> 26;
            case 197 -> 62;
            case 198 -> 46;
            case 199 -> 199;
            case 200 -> 68;
            case 201 -> 245;
            case 202 -> 39;
            case 203 -> 83;
            case 204 -> 22;
            case 205 -> 117;
            case 206 -> 183;
            case 207 -> 143;
            case 208 -> 159;
            case 209 -> 122;
            case 210 -> 192;
            case 211 -> 108;
            case 212 -> 151;
            case 213 -> 235;
            case 214 -> 81;
            case 215 -> 98;
            case 216 -> 113;
            case 217 -> 48;
            case 218 -> 103;
            case 219 -> 74;
            case 220 -> 189;
            case 221 -> 216;
            case 222 -> 127;
            case 223 -> 96;
            case 224 -> 148;
            case 225 -> 45;
            case 226 -> 177;
            case 227 -> 140;
            case 228 -> 85;
            case 229 -> 168;
            case 230 -> 76;
            case 231 -> 115;
            case 232 -> 204;
            case 233 -> 126;
            case 234 -> 247;
            case 235 -> 28;
            case 236 -> 193;
            case 237 -> 242;
            case 238 -> 240;
            case 239 -> 167;
            case 240 -> 225;
            case 241 -> 101;
            case 242 -> 56;
            case 243 -> 184;
            case 244 -> 248;
            case 245 -> 194;
            case 246 -> 187;
            case 247 -> 13;
            case 248 -> 165;
            case 249 -> 50;
            case 250 -> 197;
            case 251 -> 8;
            case 252 -> 30;
            case 253 -> 230;
            case 254 -> 9;
            default -> 220;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25738;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
