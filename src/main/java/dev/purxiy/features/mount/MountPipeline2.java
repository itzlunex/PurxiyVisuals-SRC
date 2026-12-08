package dev.purxiy.features.mount;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class MountPipeline2 {
   private static final int q;
   private static final RenderPipeline y;
   private static GpuBuffer o;
   private static GpuBuffer N;
   private static ByteBuffer h;
   private static ByteBuffer u;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

   private MountPipeline2() {
   }

   public static void draw(
      WorldRenderContext var0, GpuTextureView var1, class_12137 var2, Matrix4f var3, float[] var4, float[] var5, float var6, float var7, float var8
   ) {
      long var9 = 6311555657828L;
      long var11 = var9 ^ 59600408387857L;
      if (var4.length == 12 && var5.length == 8) {
         float[] var13 = new float[18];
         float[] var14 = new float[12];
         int[] var15 = new int[]{0, 1, 2, 0, 2, 3};

         for (int var16 = 0; var16 < 6; var16++) {
            System.arraycopy(var4, var15[var16] * 3, var13, var16 * 3, 3);
            System.arraycopy(var5, var15[var16] * 2, var14, var16 * 2, 2);
         }

         float var18 = new Vector3f(var4[3] - var4[0], var4[4] - var4[1], var4[5] - var4[2]).length();
         float var17 = new Vector3f(var4[9] - var4[0], var4[10] - var4[1], var4[11] - var4[2]).length();
         F(var1, var2, var11, var3, var13, var14, var6, var7, var8, var18 / Math.max(0.001F, var17));
      } else {
         throw new IllegalArgumentException("Surface needs four corners");
      }
   }

   public static void drawTriangles(WorldRenderContext var0, GpuTextureView var1, class_12137 var2, Matrix4f var3, float[] var4, float[] var5, float var6) {
      long var7 = 65362945014762L;
      long var9 = var7 ^ 9875006270111L;
      F(var1, var2, var9, var3, var4, var5, 0.0F, var6, 0.0F, 1.0F);
   }

   private static void F(
      GpuTextureView var0, class_12137 var1, long var2, Matrix4f var4, float[] var5, float[] var6, float var7, float var8, float var9, float var10
   ) {
      long var11 = var2 ^ 101671896860742L;
      long var13 = var2 ^ 55788504089347L;
      boolean var15 = false;
      if (var0 != null && var5.length != 0) {
         int var16 = var5.length / 3;
         int var10000 = var5.length;
         short var10001 = 2030;
         long var10002 = 980126620429525667L ^ var2;
         if (var10000 % 9 == 0 && var6.length == var16 * 2) {
            GpuDevice var17 = RenderSystem.getDevice();
            if (!var17.precompilePipeline(y).isValid()) {
               int var36 = 1260631260 + 5831;
               int var41 = -1260631260 - -1785;
               int var47 = (int)var2;
               throw new IllegalStateException("Porsche surface shader failed");
            } else {
               class_276 var18 = class_310.method_1551().method_1522();
               if (var18.method_71639() != null && var18.method_71640() != null) {
                  W(var16 * q, var13);
                  h.clear();

                  for (int var19 = 0; var19 < var16; var19 += 3) {
                     Vector3f var21;
                     label57: {
                        int var20 = var19 * 3;
                        Vector3f var29 = new Vector3f(var5[var20 + 3] - var5[var20], var5[var20 + 4] - var5[var20 + 1], var5[var20 + 5] - var5[var20 + 2]);
                        short var37 = 20889;
                        long var42 = 7778616076954825943L ^ var2;
                        float var30 = var5[var20 + 6] - var5[var20];
                        short var43 = 28836;
                        long var10005 = 2951504814698845678L ^ var2;
                        float var32 = var5[var20 + 7] - var5[var20 + 1];
                        short var48 = 30383;
                        long var10006 = 900027197929575396L ^ var2;
                        var21 = var29.cross(var30, var32, var5[var20 + 8] - var5[var20 + 2]);
                        if (var21.lengthSquared() < 1.0E-14F) {
                           var21.set(0.0F, 0.0F, -1.0F);
                           if (true) {
                              break label57;
                           }
                        }

                        var21.normalize();
                     }

                     int var22 = var19;

                     while (var22 < var19 + 3) {
                        h.putFloat(var5[var22 * 3]).putFloat(var5[var22 * 3 + 1]).putFloat(var5[var22 * 3 + 2]);
                        h.putFloat(var6[var22 * 2]).putFloat(var6[var22 * 2 + 1]).putInt(-1);
                        h.put((byte)Math.round(var21.x * 127.0F)).put((byte)Math.round(var21.y * 127.0F)).put((byte)Math.round(var21.z * 127.0F)).put((byte)0);
                        var22++;
                        if (false) {
                           break;
                        }
                     }
                  }

                  h.flip();
                  CommandEncoder var26 = var17.createCommandEncoder();
                  var26.writeToBuffer(o.slice(0L, (long)h.remaining()), h);
                  var26.writeToBuffer(N.slice(), Std140Builder.intoBuffer(u.clear()).putMat4f(var4).putVec4(var7, var8, var9, var10).get());
                  GpuBufferSlice var27 = RenderSystem.getDynamicUniforms().method_71106(MountPipeline.modelView(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
                  RenderPass var28 = var26.createRenderPass(() -> {
                     int var10000x = 510124440 + 8779;
                     int var10001x = 510124440 + (char)-29344;
                     int var10002x = (int)var11;
                     return "Porsche cabin surface";
                  }, var18.method_71639(), OptionalInt.empty(), var18.method_71640(), OptionalDouble.empty());

                  try {
                     var28.setPipeline(y);
                     RenderSystem.bindDefaultUniforms(var28);
                     int var33 = 1260631260 + 5829;
                     int var38 = 1260631260 - 10387;
                     int var44 = (int)var2;
                     var28.setUniform("DynamicTransforms", var27);
                     int var34 = 1260631260 + 5839;
                     var38 = -1260631260 - -6282;
                     var44 = (int)var2;
                     var28.setUniform("PorscheSurface", N);
                     int var35 = 1260631260 + 5828;
                     var38 = 1260631260 + 1123;
                     var44 = (int)var2;
                     var28.bindTexture("SurfaceSampler", var0, var1);
                     if (false) {
                        return;
                     }

                     var28.setVertexBuffer(0, o);
                     var28.draw(0, var16);
                  } catch (Throwable var25) {
                     if (var28 != null) {
                        try {
                           var28.close();
                        } catch (Throwable var24) {
                           var25.addSuppressed(var24);
                        }
                     }

                     throw var25;
                  }

                  if (var28 != null) {
                     var28.close();
                  }
               }
            }
         } else {
            int var31 = 1260631260 + 5832;
            throw new IllegalArgumentException("Invalid surface triangles");
         }
      }
   }

   private static void W(int var0, long var1) {
      ByteBuffer var14 = null;
      long var5;
      GpuDevice var8;
      label60: {
         long var3 = var1 ^ 40613836622909L;
         var5 = var1 ^ 140332770627100L;
         boolean var7 = false;
         var8 = RenderSystem.getDevice();
         if (true) {
            GpuBuffer var10000 = N;
            if (var1 > 1L) {
               if (N != null) {
                  break label60;
               }

               Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                  int var10000x = 731239530 - 4054;
                  int var10001x = -731239530 - -14136;
                  int var10002x = (int)var3;
                  return "Porsche surface material";
               });
               short var10002 = 2606;
               long var10003 = 2387312213280664674L ^ var1;
               var10000 = var8.createBuffer(var10001, 136, e);
            }

            N = var10000;
         }

         short var10 = 10021;
         long var15 = 5409355141508137327L ^ var1;
         u = MemoryUtil.memAlloc(80);
      }

      int var11;
      label51: {
         int var16;
         label50: {
            if (h != null) {
               var11 = h.capacity();
               var16 = 0;
               if (var1 >= 0L) {
                  if (false) {
                     break label51;
                  }

                  var16 = var0;
               }

               if (var1 <= 0L) {
                  break label50;
               }

               if (var11 >= var16) {
                  return;
               }
            }

            short var12 = 26389;
            long var17 = 2300793709669040474L ^ var1;
            var11 = 4096;
            var16 = Integer.highestOneBit(Math.max(1, var0 - 1)) << 1;
         }

         var11 = Math.max(var11, var16);
      }

      int var9;
      label37: {
         var9 = var11;
         ByteBuffer var13 = h;
         int var18 = 0;
         if (var1 >= 1L) {
            if (true) {
               if (h == null) {
                  var14 = MemoryUtil.memAlloc(var9);
                  break label37;
               }

               var13 = h;
            }

            var18 = var9;
         }

         var14 = MemoryUtil.memRealloc(var13, var18);
      }

      h = var14;
      if (o != null) {
         o.close();
      }

      Supplier var19 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
         int var10000x = -903203370 - -4320;
         int var10001x = -903203370 - -189;
         int var10002x = (int)var5;
         return "Porsche surface triangles";
      });
      short var20 = 23358;
      long var21 = 6683303721376677237L ^ var1;
      o = var8.createBuffer(var19, 40, (long)var9);
   }

   public static void close() {
      if (o != null) {
         o.close();
      }

      if (N != null) {
         N.close();
      }

      if (h != null) {
         MemoryUtil.memFree(h);
      }

      if (u != null) {
         MemoryUtil.memFree(u);
      }

      o = null;
      N = null;
      h = null;
      u = null;
   }

   public static void releasePipelines() {
      dev.purxiy.loader.fabric.bridge.MixinPipeline.release(y);
   }
   static {
      long var13 = 74650042546649L;
      String[] var11 = new String[16];
      int var9 = 0;
      String var8 = "Í\u009bÉmÅL±àä+/ð}[\u008a\r\u008a+êýû\u0098ù\u009bq\u0015¼\u001aÙnL}oç\u000eßp÷\u008b\u0016¬Ú\u009c:æKx\u0014µ¥\u00ad\u008f\u008e\u008dø°§/]§TÂF~\u0013N\u0083$\u0018\u0000»h\u008a74åªy\u008aVuþ}§\u008c¨÷üT®ÚU\u0015\u000eÂ7u\u0087ÛüßÎ\u001aë¢ù\u008a \u0011]®o>\u000b&NÙýâ1J&·\u0011P\u000b\u000e\u0083ê]<Þ\u008b\u007f \u000e6 BÚW\u001d\u000bt/£\u0092Ä´Ðe-\u001f0{CJ\u000e\u0095QæîxJ¯ulEi\u0005¥\nð\u0011M¨f\u0094ýùcs\u001aøÍ2Ø3\u0017ÂÀ¶?Ìbæ\bª\u0003ìLN\u0013\u000e\u0012d}\u0081=\u0014§ôï¥ÆÈñ\u0018\u0086:y\u0005Ð\u0096Öô\u0001\u001fÁ\u000e\u0011Ï\u0083=\u009bA\u0092\u0007OÔ0\u0014\u0010\u0082ü\u00859\u0099\u000e÷0°+aÕÊ\u0081¬\u001dôÖ\u0092~\u0019\u009a9\u001d\nÔñ|v|ù<ª\u001f\u0010Æd\u0003\u0006ÛXÝ,=\ré";
      int var10 = "Í\u009bÉmÅL±àä+/ð}[\u008a\r\u008a+êýû\u0098ù\u009bq\u0015¼\u001aÙnL}oç\u000eßp÷\u008b\u0016¬Ú\u009c:æKx\u0014µ¥\u00ad\u008f\u008e\u008dø°§/]§TÂF~\u0013N\u0083$\u0018\u0000»h\u008a74åªy\u008aVuþ}§\u008c¨÷üT®ÚU\u0015\u000eÂ7u\u0087ÛüßÎ\u001aë¢ù\u008a \u0011]®o>\u000b&NÙýâ1J&·\u0011P\u000b\u000e\u0083ê]<Þ\u008b\u007f \u000e6 BÚW\u001d\u000bt/£\u0092Ä´Ðe-\u001f0{CJ\u000e\u0095QæîxJ¯ulEi\u0005¥\nð\u0011M¨f\u0094ýùcs\u001aøÍ2Ø3\u0017ÂÀ¶?Ìbæ\bª\u0003ìLN\u0013\u000e\u0012d}\u0081=\u0014§ôï¥ÆÈñ\u0018\u0086:y\u0005Ð\u0096Öô\u0001\u001fÁ\u000e\u0011Ï\u0083=\u009bA\u0092\u0007OÔ0\u0014\u0010\u0082ü\u00859\u0099\u000e÷0°+aÕÊ\u0081¬\u001dôÖ\u0092~\u0019\u009a9\u001d\nÔñ|v|ù<ª\u001f\u0010Æd\u0003\u0006ÛXÝ,=\ré"
         .length();
      char var7 = 25;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label65: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var12 = 0;
               var48 = var28;
               int _vf_len_1 = var10003;
               char[] var66;
               int var10004;
               if (var10003 <= 1) {
                  var66 = var28;
                  var10004 = var12;
               } else {
                  var48 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var66 = var28;
                  var10004 = var12;
               }

               while (true) {
                  var66[var10004] = (char)(var66[var10004] ^ switch (var12 % 7) {
                     case 0 -> 96;
                     case 1 -> 77;
                     case 2 -> 106;
                     case 3 -> 117;
                     case 4 -> 101;
                     case 5 -> 107;
                     default -> 32;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var66 = var48;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var66 = var48;
                     var10004 = var12;
                  }
               }
            }

            String var73 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var73;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[16];
                     long[] var4 = new long[8];
                     int var1 = 0;
                     String var2 = "I\u0088{TZ\u009d½EÆ\u0004h_V¯;@kT9¾ñ,\u0096ò\b\u0088Û;\u0086\u0019ê\u0090ù±ÁÕuo\u009c}\u0014\u0096áºç\u0014ÇE";
                     int var3 = "I\u0088{TZ\u009d½EÆ\u0004h_V¯;@kT9¾ñ,\u0096ò\b\u0088Û;\u0086\u0019ê\u0090ù±ÁÕuo\u009c}\u0014\u0096áºç\u0014ÇE".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var35 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var35 = var1++;
                        long var54 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var74 = -1;

                        while (true) {
                           long var84 = var54 ^ var13;
                           switch (var74) {
                              case 0:
                                 var19[var35] = var84;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[8];
                                    long var56 = 74650042546569L ^ var13;
                                    int var38 = -1;
                                    e = var56;
                                    q = class_290.field_1577.getVertexSize();
                                    Builder var20 = RenderPipeline.builder(new Snippet[0]);
                                    var38 = -784060740 - -29775;
                                    int var57 = 784060740 - (char)-23451;
                                    int var76 = (int)var13;
                                    Builder var21 = var20.withLocation(dev.purxiy.loader.fabric.bridge.RenderBridge.id("pipeline/porsche_surface"));
                                    var38 = -784060740 - -29774;
                                    int var58 = 784060740 - (char)-31673;
                                    int var77 = (int)var13;
                                    Builder var22 = var21.withVertexShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/porsche_surface"));
                                    var38 = -784060740 - -29766;
                                    int var59 = -784060740 - -((char)-22745);
                                    int var78 = (int)var13;
                                    Builder var23 = var22.withFragmentShader(dev.purxiy.loader.fabric.bridge.RenderBridge.id("core/porsche_surface"));
                                    var38 = -784060740 - -29767;
                                    int var60 = -784060740 - -((char)-26963);
                                    int var79 = (int)var13;
                                    Builder var24 = var23.withUniform("DynamicTransforms", class_10789.field_60031);
                                    var38 = -784060740 - -29764;
                                    int var61 = 784060740 - 27790;
                                    int var80 = (int)var13;
                                    Builder var25 = var24.withUniform("Projection", class_10789.field_60031);
                                    var38 = -784060740 - -29768;
                                    int var62 = 784060740 - (char)-30523;
                                    int var81 = (int)var13;
                                    Builder var26 = var25.withUniform("PorscheSurface", class_10789.field_60031);
                                    var38 = -784060740 - -29778;
                                    int var63 = 784060740 - (char)-23655;
                                    int var82 = (int)var13;
                                    y = var26.withSampler("SurfaceSampler")
                                       .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                                       .withDepthWrite(true)
                                       .withCull(false)
                                       .withoutBlend()
                                       .withVertexFormat(class_290.field_1577, class_5596.field_27379)
                                       .build();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var84;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "¹\u00146\u008d\u0089Ùºõ?½®o\u007füJ\u0006";
                                 var3 = "¹\u00146\u008d\u0089Ùºõ?½®o\u007füJ\u0006".length();
                                 var0 = 0;
                           }

                           int var37 = var0;
                           var0 += 8;
                           var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var35 = var1++;
                           var54 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var74 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var73;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "3\u0018(.ru¨ææëoèuX\u008bm³4êkYÀ?V\u000eõ¾ðúiïËÆ\u008cõðË\u0012Ý";
                  var10 = "3\u0018(.ru¨ææëoèuX\u008bm³4êkYÀ?V\u000eõ¾ðúiïËÆ\u008cõðË\u0012Ý".length();
                  var7 = 24;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
