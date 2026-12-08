package dev.purxiy.features.hand;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class HandPurxiyHandMaskVertices {
   private static final int d;
   private static boolean U;
   @Nullable
   private static GpuTexture Y;
   @Nullable
   private static GpuTextureView b;
   private static int j;
   private static int T;
   @Nullable
   private static GpuBuffer v;
   @Nullable
   private static GpuBuffer R;
   @Nullable
   private static ByteBuffer W;
   private static final class_9799 K;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;
   private static final long g;

   private HandPurxiyHandMaskVertices() {
   }

   public static void want() {
      U = true;
   }

   static boolean takeWanted() {
      boolean var0 = U;
      U = false;
      return var0;
   }

   @Nullable
   public static GpuTextureView draw() {
      int var0x = 0;
      int var1 = 0;
      long var0 = 59610203900659L;
      long var2 = var0 ^ 99849818317953L;
      long var10001 = var0 ^ 122792638086418L;
      int var4 = (int)((var0 ^ 122792638086418L) >>> 48);
      int var5 = (int)((var0 ^ 122792638086418L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      long var7 = var0 ^ 41891943785921L;
      HandISO885912 var9 = HandPipeline.geometry();
      List var10 = var9.runs();
      if (!var10.isEmpty() && HandPipeline.masked()) {
         GpuDevice var11 = RenderSystem.getDevice();
         if (!var11.precompilePipeline(HandPipeline2.C).isValid()) {
            return null;
         } else {
            class_310 var12 = class_310.method_1551();
            class_276 var13 = var12.method_1522();
            J(var11, var13.field_1482, var7, var13.field_1481);
            CommandEncoder var14 = var11.createCommandEncoder();
            class_287 var15 = new class_287(K, class_5596.field_27382, class_290.field_1577);
            float[] var16 = var9.data();
            int[] var17 = var9.colors();
            int var18 = 0;
            int var19 = 0;

            for (HandISO885912.Inner_e var21 : (List<HandISO885912.Inner_e>)var10) {
               for (int var22 = var21.first(); var22 < var21.first() + var21.count(); var22++) {
                  int var23 = var22 * 8;
                  var15.method_22912(var16[var23], var16[var23 + 1], var16[var23 + 2])
                     .method_22913(var16[var23 + 3], var16[var23 + 4])
                     .method_39415(var17[var22])
                     .method_22914(var16[var23 + 5], var16[var23 + 6], var16[var23 + 7]);
               }

               var18 += var21.count();
               var19 = Math.max(var19, var21.count() / 4);
            }

            if (var18 == 0) {
               return null;
            } else {
               int var34 = class_290.field_1577.getVertexSize();
               class_9801 var35 = var15.method_60800();

               try {
                  if (v == null || v.size() < (long)var18 * (long)var34) {
                     if (v != null) {
                        v.close();
                     }

                     long var37 = 16384L;

                     while (var37 < (long)var18 * (long)var34) {
                        var37 <<= 1;
                     }

                     v = var11.createBuffer(RenderBridge.label(() -> {
                        int var10000x = 234091020 + (char)-5632;
                        int var10001x = 234091020 + (char)-18293;
                        int var10002x = (int)var2;
                        return "Purxiy hand mask vertices";
                     }), 40, var37);
                  }

                  var14.writeToBuffer(v.slice(0L, (long)var18 * (long)var34), var35.method_60818());
               } catch (Throwable var33) {
                  if (var35 != null) {
                     try {
                        var35.close();
                     } catch (Throwable var31) {
                        var33.addSuppressed(var31);
                     }
                  }

                  throw var33;
               }

               if (var35 != null) {
                  var35.close();
               }

               Std140Builder var36 = Std140Builder.intoBuffer(W.clear()).putMat4f(HandPipeline.projection()).putMat4f(HandPipeline.modelView());

               for (int var38 = 0; var38 < 6; var38++) {
                  var36.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }

               ByteBuffer var39 = var36.get();
               MemoryUtil.memSet(MemoryUtil.memAddress(W) + (long)var39.limit(), 0, (long)(13024 - var39.limit()));
               var14.writeToBuffer(R.slice(), W.clear().limit(13024));
               class_5590 var40 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
               GpuBuffer var24 = var40.method_68274(var19 * 6);
               class_12137 var25 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               RenderPass var26 = var14.createRenderPass(() -> {
                  long var3 = (long)var0x << 48 | (long)var1 << 48 >>> 16 | (long)var6 << 32 >>> 32;
                  return a(-157939350 + -((char)-31790), -157939350 + -23947, (int)var3);
               }, b, OptionalInt.of(0));

               try {
                  var26.setPipeline(HandPipeline2.C);
                  int var41 = 352840440 - 29289;
                  var26.setUniform("PurxiyHandTrail", R);
                  int var42 = 352840440 - 29292;
                  var26.bindTexture("Sampler2", var12.field_1773.method_22974().method_71650(), var25);
                  var26.setVertexBuffer(0, v);
                  var26.setIndexBuffer(var24, var40.method_31924());
                  int var27 = 0;

                  for (HandISO885912.Inner_e var29 : (List<HandISO885912.Inner_e>)var10) {
                     int var43 = 352840440 - 29296;
                     var26.bindTexture("Sampler0", var29.texture().comp_5226(), var29.texture().comp_5227());
                     var26.drawIndexed(var27, 0, var29.count() / 4 * 6, 1);
                     int var44 = -352840440 - -((char)-9237);
                     HandSmooth.metric("drawn");
                     var27 += var29.count();
                  }
               } catch (Throwable var32) {
                  if (var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var30) {
                        var32.addSuppressed(var30);
                     }
                  }

                  throw var32;
               }

               if (var26 != null) {
                  var26.close();
               }

               return b;
            }
         }
      } else {
         return null;
      }
   }

   private static void J(GpuDevice var0, int var1, long var2, int var4) {
      long var5 = var2 ^ 69692722933096L;
      long var7 = var2 ^ 9163995263208L;
      boolean var9 = false;
      if (R == null) {
         Supplier var10001 = RenderBridge.label(() -> {
            int var10000x = 130283580 + 30059;
            int var10001x = -130283580 + -((char)-30994);
            int var10002x = (int)var7;
            return "Purxiy hand mask uniforms";
         });
         short var10002 = 12001;
         long var10003 = 1592118332582085809L ^ var2;
         R = var0.createBuffer(var10001, 136, g);
         short var10000 = 15174;
         long var12 = 7988053020809974039L ^ var2;
         W = MemoryUtil.memCalloc(13024);
      }

      GpuTexture var10 = Y;
      int var13 = 0;
      if (var2 >= 0L) {
         if (true) {
            label38:
            if (Y != null) {
               int var11 = j;
               var13 = 0;
               if (var2 >= 1L) {
                  if (true) {
                     if (j != var1) {
                        break label38;
                     }

                     var11 = T;
                  }

                  var13 = var4;
               }

               if (var11 == var13) {
                  return;
               }
            }

            var10 = Y;
         }

         var13 = 0;
      }

      if ((var13 == 0)) {
         if (var10 != null) {
            b.close();
            Y.close();
         }

         Supplier var15 = () -> {
            int var10000x = 915655020 + (char)-6476;
            int var10001x = 915786090 - (char)-13132;
            int var10002x = (int)var5;
            return "Purxiy hand mask";
         };
         short var16 = 24486;
         long var17 = 8521274646341334516L ^ var2;
         var10 = var0.createTexture(var15, 12, TextureFormat.RED8, var1, var4, 1, 1);
      }

      Y = var10;
      b = var0.createTextureView(Y);
      j = var1;
      T = var4;
   }

   public static void releaseResources() {
      int var2 = 0;

      try {
         if (b != null) {
            b.close();
         }
      } catch (Exception var92) {
         var2++;
      } finally {
         b = null;
      }

      try {
         if (v != null) {
            v.close();
         }
      } catch (Exception var90) {
         var2++;
      } finally {
         v = null;
      }

      try {
         if (R != null) {
            R.close();
         }
      } catch (Exception var88) {
         var2++;
      } finally {
         R = null;
      }

      try {
         if (Y != null) {
            Y.close();
         }
      } catch (Exception var86) {
         var2++;
      } finally {
         Y = null;
      }

      try {
         if (W != null) {
            MemoryUtil.memFree(W);
         }
      } catch (Exception var84) {
         var2++;
      } finally {
         W = null;
      }

      try {
         if (K != null) {
            K.close();
         }
      } catch (Exception var82) {
         var2++;
      } finally {
         ;
      }

      if (var2 != 0) {
         throw new IllegalStateException("GPU resources did not close");
      }
   }
   static {
      String[] var13 = new String[9];
      int var11 = 0;
      String var10 = "Ê\u0082\u0096\u009bÍ-©¸ÈÙ\u0086ë?4ì\u0019VÒ\u0005\u0091¿l\u008f\u0099fß\u008d2d\u001f\u0015\u0017xù\u000fÝ8º\r_\u0086\u00196\u0086\t\u001b>=¿³`\u009aM\u009a|\n\u0016µ\u0018®\bO \u0096_\u0014ÿ\bÑ\u0097\u0089§×¿u&\u001boâðNÙØh\u0097·å&¯è\u0000N\u009f¢ÿ\u0098äØ\u0014P-\u0002}÷\u0010\u008eý\u001etÜÐã\u000eë-<lRÔÓn\u00108ûÈ´\u0006È¸\r\u0080MQ`ÿUf^";
      int var12 = "Ê\u0082\u0096\u009bÍ-©¸ÈÙ\u0086ë?4ì\u0019VÒ\u0005\u0091¿l\u008f\u0099fß\u008d2d\u001f\u0015\u0017xù\u000fÝ8º\r_\u0086\u00196\u0086\t\u001b>=¿³`\u009aM\u009a|\n\u0016µ\u0018®\bO \u0096_\u0014ÿ\bÑ\u0097\u0089§×¿u&\u001boâðNÙØh\u0097·å&¯è\u0000N\u009f¢ÿ\u0098äØ\u0014P-\u0002}÷\u0010\u008eý\u001etÜÐã\u000eë-<lRÔÓn\u00108ûÈ´\u0006È¸\r\u0080MQ`ÿUf^"
         .length();
      char var9 = 15;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var14 = 0;
               var36 = var22;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var22;
                  var10004 = var14;
               } else {
                  var36 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var22;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 45;
                     case 1 -> 89;
                     case 2 -> 66;
                     case 3 -> 67;
                     case 4 -> 2;
                     case 5 -> 56;
                     default -> 92;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var36;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var36;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     c = new String[9];
                     long var0 = 2870328316300L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u0093í\u0016m\u0007ÈÙ\bÓêâ\rK;\u000bF";
                     int var5 = "\u0093í\u0016m\u0007ÈÙ\bÓêâ\rK;\u000bF".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var29 = var3++;
                        long var42 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var42 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var29] = var58;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[4];
                                    short var20 = 16133;
                                    d = 13024;
                                    long var44 = 2870328320876L ^ var0;
                                    byte var33 = -1;
                                    g = var44;
                                    K = new class_9799(16384);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "½\u001dX\u0018\u0083ÑÝIß¹ï\u009fÆ}ú\u0087";
                                 var5 = "½\u001dX\u0018\u0083ÑÝIß¹ï\u009fÆ}ú\u0087".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var29 = var3++;
                           var42 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "1'\u0095±T}\u0005|\u0005#\u000f\nÂ(";
                  var12 = "1'\u0095±T}\u0005|\u0005#\u000f\nÂ(".length();
                  var9 = '\b';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 12924) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 234;
            case 1 -> 181;
            case 2 -> 192;
            case 3 -> 148;
            case 4 -> 242;
            case 5 -> 118;
            case 6 -> 147;
            case 7 -> 243;
            case 8 -> 180;
            case 9 -> 189;
            case 10 -> 20;
            case 11 -> 190;
            case 12 -> 160;
            case 13 -> 171;
            case 14 -> 150;
            case 15 -> 233;
            case 16 -> 247;
            case 17 -> 49;
            case 18 -> 97;
            case 19 -> 140;
            case 20 -> 24;
            case 21 -> 167;
            case 22 -> 35;
            case 23 -> 74;
            case 24 -> 82;
            case 25 -> 191;
            case 26 -> 65;
            case 27 -> 154;
            case 28 -> 208;
            case 29 -> 9;
            case 30 -> 48;
            case 31 -> 153;
            case 32 -> 22;
            case 33 -> 217;
            case 34 -> 135;
            case 35 -> 164;
            case 36 -> 248;
            case 37 -> 151;
            case 38 -> 183;
            case 39 -> 206;
            case 40 -> 14;
            case 41 -> 221;
            case 42 -> 94;
            case 43 -> 68;
            case 44 -> 250;
            case 45 -> 173;
            case 46 -> 152;
            case 47 -> 215;
            case 48 -> 141;
            case 49 -> 200;
            case 50 -> 0;
            case 51 -> 43;
            case 52 -> 251;
            case 53 -> 202;
            case 54 -> 62;
            case 55 -> 138;
            case 56 -> 213;
            case 57 -> 114;
            case 58 -> 122;
            case 59 -> 223;
            case 60 -> 127;
            case 61 -> 92;
            case 62 -> 224;
            case 63 -> 26;
            case 64 -> 166;
            case 65 -> 91;
            case 66 -> 84;
            case 67 -> 6;
            case 68 -> 78;
            case 69 -> 216;
            case 70 -> 236;
            case 71 -> 219;
            case 72 -> 145;
            case 73 -> 16;
            case 74 -> 19;
            case 75 -> 100;
            case 76 -> 194;
            case 77 -> 33;
            case 78 -> 36;
            case 79 -> 244;
            case 80 -> 66;
            case 81 -> 73;
            case 82 -> 184;
            case 83 -> 79;
            case 84 -> 195;
            case 85 -> 90;
            case 86 -> 144;
            case 87 -> 130;
            case 88 -> 170;
            case 89 -> 132;
            case 90 -> 185;
            case 91 -> 136;
            case 92 -> 4;
            case 93 -> 80;
            case 94 -> 15;
            case 95 -> 157;
            case 96 -> 12;
            case 97 -> 177;
            case 98 -> 103;
            case 99 -> 227;
            case 100 -> 112;
            case 101 -> 106;
            case 102 -> 41;
            case 103 -> 175;
            case 104 -> 99;
            case 105 -> 108;
            case 106 -> 56;
            case 107 -> 31;
            case 108 -> 37;
            case 109 -> 201;
            case 110 -> 63;
            case 111 -> 209;
            case 112 -> 96;
            case 113 -> 165;
            case 114 -> 109;
            case 115 -> 110;
            case 116 -> 57;
            case 117 -> 205;
            case 118 -> 1;
            case 119 -> 214;
            case 120 -> 197;
            case 121 -> 246;
            case 122 -> 131;
            case 123 -> 225;
            case 124 -> 149;
            case 125 -> 45;
            case 126 -> 61;
            case 127 -> 28;
            case 128 -> 89;
            case 129 -> 69;
            case 130 -> 13;
            case 131 -> 76;
            case 132 -> 196;
            case 133 -> 72;
            case 134 -> 39;
            case 135 -> 40;
            case 136 -> 70;
            case 137 -> 199;
            case 138 -> 30;
            case 139 -> 83;
            case 140 -> 156;
            case 141 -> 21;
            case 142 -> 159;
            case 143 -> 241;
            case 144 -> 238;
            case 145 -> 232;
            case 146 -> 34;
            case 147 -> 143;
            case 148 -> 3;
            case 149 -> 123;
            case 150 -> 193;
            case 151 -> 249;
            case 152 -> 71;
            case 153 -> 188;
            case 154 -> 60;
            case 155 -> 240;
            case 156 -> 129;
            case 157 -> 93;
            case 158 -> 210;
            case 159 -> 119;
            case 160 -> 117;
            case 161 -> 81;
            case 162 -> 11;
            case 163 -> 75;
            case 164 -> 59;
            case 165 -> 98;
            case 166 -> 53;
            case 167 -> 23;
            case 168 -> 182;
            case 169 -> 125;
            case 170 -> 235;
            case 171 -> 198;
            case 172 -> 27;
            case 173 -> 146;
            case 174 -> 155;
            case 175 -> 67;
            case 176 -> 42;
            case 177 -> 8;
            case 178 -> 44;
            case 179 -> 174;
            case 180 -> 85;
            case 181 -> 137;
            case 182 -> 5;
            case 183 -> 101;
            case 184 -> 158;
            case 185 -> 134;
            case 186 -> 222;
            case 187 -> 179;
            case 188 -> 168;
            case 189 -> 86;
            case 190 -> 120;
            case 191 -> 104;
            case 192 -> 228;
            case 193 -> 229;
            case 194 -> 255;
            case 195 -> 32;
            case 196 -> 116;
            case 197 -> 218;
            case 198 -> 252;
            case 199 -> 25;
            case 200 -> 17;
            case 201 -> 178;
            case 202 -> 254;
            case 203 -> 162;
            case 204 -> 187;
            case 205 -> 107;
            case 206 -> 113;
            case 207 -> 230;
            case 208 -> 102;
            case 209 -> 163;
            case 210 -> 231;
            case 211 -> 95;
            case 212 -> 126;
            case 213 -> 46;
            case 214 -> 64;
            case 215 -> 38;
            case 216 -> 133;
            case 217 -> 207;
            case 218 -> 88;
            case 219 -> 124;
            case 220 -> 211;
            case 221 -> 186;
            case 222 -> 245;
            case 223 -> 176;
            case 224 -> 77;
            case 225 -> 2;
            case 226 -> 212;
            case 227 -> 55;
            case 228 -> 7;
            case 229 -> 58;
            case 230 -> 172;
            case 231 -> 121;
            case 232 -> 253;
            case 233 -> 204;
            case 234 -> 18;
            case 235 -> 50;
            case 236 -> 105;
            case 237 -> 54;
            case 238 -> 52;
            case 239 -> 237;
            case 240 -> 51;
            case 241 -> 203;
            case 242 -> 29;
            case 243 -> 161;
            case 244 -> 128;
            case 245 -> 10;
            case 246 -> 220;
            case 247 -> 142;
            case 248 -> 226;
            case 249 -> 115;
            case 250 -> 139;
            case 251 -> 239;
            case 252 -> 47;
            case 253 -> 87;
            case 254 -> 111;
            default -> 169;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1377;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
