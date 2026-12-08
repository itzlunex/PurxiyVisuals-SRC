package dev.purxiy.features.fire;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinPipeline;
import dev.purxiy.gfx.shader.ShaderPipeline;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Supplier;
import net.minecraft.class_10017;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_12249;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8103;
import net.minecraft.class_4587.class_4665;
import org.joml.Quaternionf;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class FireDrawFailures {
   static final int A;
   static final int L;
   private static final int W;
   private static final int p;
   private static final float j = 0.085F;
   private static final float T = 0.115F;
   private static final float s = 0.92F;
   private static final float n = 1.2F;
   private static final float r = 0.23F;
   private static final float I = 0.34F;
   private static final double S = Math.PI * 2;
   private static final float ax = 140.0F;
   private static final float D = 13.0F;
   private static final float X = 30.0F;
   private static final float C = 300.0F;
   private static final float x = 1.9F;
   private static final float Y = 0.3F;
   private static final float aJ = 16.0F;
   private static long P;
   @Nullable
   private static class_638 G;
   private static boolean q;
   private static boolean R;
   private static float v;
   private static float a;
   private static float z;
   private static float N;
   private static float k;
   private static float O;
   private static float ao;
   private static float aF;
   private static float J;
   private static float aP;
   private static int aA;
   private static float a3;
   private static float B;
   private static boolean c;
   private static final FireISO88591 ar;
   private static final float[] aE;
   private static float K;
   private static float y;
   private static float f;
   private static final float[] au;
   private static final float[] aS;
   private static boolean l;
   private static GpuBuffer U;
   private static ByteBuffer M;
   private static GpuTexture h;
   private static GpuTexture aY;
   private static GpuTextureView F;
   private static GpuTextureView H;
   private static int b;
   private static int g;
   private static final float[] w;
   private static final float[] o;
   private static final float[] u;
   private static final int[] ag;
   private static float e;
   private static float aD;
   @Nullable
   private static String i;
   @Nullable
   private static String V;
   private static boolean E;
   private static GpuQuery d;
   private static double Q;
   private static double an;
   private static int t;
   static LowFireModule ak;
   private static ModuleContext m;
   private static int ai;
   private static int Z;
   public static boolean aT;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long eb;

   private FireDrawFailures() {
   }

   public static boolean replacesOverlay() {
      return ak.enabled() && F();
   }

   public static float vanillaDrop() {
      LowFireModule var0 = ak;
      if (!var0.enabled()) {
         return 0.0F;
      } else {
         float var1 = (float)((Integer)class_310.method_1551().field_1690.method_41808().method_41753()).intValue() * (float) (Math.PI / 180.0);
         float var2 = (2.0F * var0.g.floatValue() - 1.0F) * 0.5F * (float)Math.tan((double)(var1 * 0.5F));
         return Math.max(0.0F, 0.2F - var2);
      }
   }

   public static void render(boolean var0) {
      long var1 = 63969979368792L;
      long var3 = var1 ^ 94806113764042L;
      int var5 = (int)((var1 ^ 86980688067562L) >>> 32);
      int var6 = (int)((var1 ^ 86980688067562L) << 32 >>> 32);
      long var7 = var1 ^ 78280199287720L;
      long var9 = var1 ^ 28101409271251L;
      dev.purxiy.features.fire.FireDrawFailures2.update();
      long var11 = System.nanoTime();
      boolean var13 = P != 0L && var11 - P < 500000000L;
      float var14 = var13 ? Math.min((float)(var11 - P) / 1.0E9F, 0.1F) : 0.0F;
      P = var11;
      LowFireModule var15 = ak;
      class_310 var16 = class_310.method_1551();
      class_746 var17 = var16.field_1724;
      if (!var15.enabled() || var17 == null || var16.field_1687 == null || var16.field_1687 != G) {
         G = var16.field_1687;
         Y();
         if (!var15.enabled() || var17 == null) {
            return;
         }
      }

      long var18 = System.nanoTime();

      try {
         e(var15, var3, var16, var17, var14);
         if (var16.field_1690.method_31044().method_31034() && !var0 && !var17.method_7325() && F() && p(var5, var6)) {
            F(var9, var15, var16);
            if (E) {
               an = an + (double)(System.nanoTime() - var18) / 1000000.0;
            }
         }
      } catch (Throwable var21) {
         metric("draw_failures");
         c(var7, var21);
      }
   }

   private static void Y() {
      q = false;
      R = false;
      v = 0.0F;
      a = 0.0F;
      z = 0.0F;
      N = 0.0F;
      k = 1.0F;
      aF = 0.0F;
      J = 0.0F;
      c = false;
      l = false;
      ar.clear();
   }

   private static boolean p(int var0, int var1) {
      boolean var4 = false;
      return v > 0.002F || k < 1.0F || ar.count() > 0 || N > 0.01F;
   }

   private static void e(LowFireModule var0, long var1, class_310 var3, class_746 var4, float var5) {
      float var45 = 0.0F;
      boolean var46 = false;
      boolean var48 = false;
      float var49 = 0.0F;
      float var51 = 0.0F;
      long var6;
      int var8;
      int var9;
      int var10;
      boolean var11;
      byte var12;
      String var13;
      byte var41;
      label275: {
         label274: {
            label278: {
               var6 = var1 ^ 138439864673182L;
               long var10001 = var1 ^ 11217696860919L;
               var8 = (int)((var1 ^ 11217696860919L) >>> 32);
               var9 = (int)((var1 ^ 11217696860919L) << 32 >>> 48);
               var10 = (int)(var10001 << 48 >>> 48);
               var12 = ((var4.method_6059(class_1294.field_5918)) ? (byte)1 : (byte)0);
               var13 = var0.W.get();
               var11 = false;
               class_746 var10000 = var4;
               if (!var11) {
                  if (!var4.method_5809()) {
                     break label278;
                  }

                  var10000 = var4;
               }

               var41 = ((var10000.method_7325()) ? (byte)1 : (byte)0);
               if (!var11) {
                  if (var41 != 0) {
                     break label278;
                  }

                  var41 = var12;
               }

               if (var11) {
                  break label275;
               }

               if (var41 == 0) {
                  break label274;
               }

               int var54 = -279048030 - -22120;
               var41 = ((var13.equals("Hide")) ? (byte)1 : (byte)0);
               if (var11) {
                  break label275;
               }

               if (var41 == 0) {
                  break label274;
               }
            }

            var41 = 0;
            break label275;
         }

         var41 = 1;
      }

      byte var14 = (byte)var41;
      if (!var11) {
         if (V != null) {
            label250: {
               label280: {
                  String var42 = V;
                  int var55 = -279048030 - -22135;
                  int var61 = -279048030 - -7507;
                  int var65 = (int)var1;
                  String var56 = "off";
                  if (!var11) {
                     if (V.equals("off")) {
                        break label280;
                     }

                     var42 = V;
                     var55 = -279048030 - -22125;
                     var61 = 279048030 - 3681;
                     var65 = (int)var1;
                     var56 = "water";
                  }

                  var41 = ((var42.equals(var56)) ? (byte)1 : (byte)0);
                  if (var11) {
                     break label250;
                  }

                  if (var41 == 0) {
                     var41 = (byte)1;
                     break label250;
                  }
               }

               var41 = (byte)0;
            }

            var14 = var41;
         }

         O(var6, var0, var5);
      }

      float var16;
      label237: {
         float var58;
         label236: {
            label281: {
               float var15;
               var15 = K * Math.max(v, 0.0F);
               var16 = (float)var3.method_22683().method_4489() / (float)Math.max(1, var3.method_22683().method_4506());
               var41 = var14;
               label234:
               if (!var11) {
                  if (var14 != 0) {
                     var41 = ((q) ? (byte)1 : (byte)0);
                     if (var11) {
                        break label234;
                     }

                     if (!q) {
                        R = false;
                        k = 1.0F;
                        var45 = v;
                        var58 = 0.25F;
                        if (var11) {
                           break label236;
                        }

                        if (!(v < 0.25F)) {
                           break label281;
                        }

                        N = 1.0F;
                        z = Math.max(z, 0.45F);
                        ar.burst(Math.round(20.0F * var0.r.floatValue()), var16, K, 1.0F);
                        if (!var11) {
                           break label281;
                        }
                     }
                  }

                  var41 = var14;
               }

               if (var11) {
                  break label237;
               }

               if (var41 == 0) {
                  var41 = ((q) ? (byte)1 : (byte)0);
                  if (var11) {
                     break label237;
                  }

                  label219:
                  if (q) {
                     var46 = var4.method_5721();
                     label216:
                     if (!var11) {
                        if (!var46) {
                           var46 = var4.field_27857;
                           if (var11) {
                              break label216;
                           }

                           if (!var4.field_27857) {
                              var46 = var4.field_28628;
                              if (var11) {
                                 break label216;
                              }

                              if (!var4.field_28628) {
                                 var41 = (byte)(-279048030 - -22129);
                                 int var59 = -279048030 - -26029;
                                 int var63 = (int)var1;
                                 var46 = "water".equals(V);
                                 if (var11) {
                                    break label216;
                                 }

                                 if (!var46) {
                                    var46 = false;
                                    break label216;
                                 }
                              }
                           }
                        }

                        var46 = true;
                     }

                     label202: {
                        R = var46;
                        if (!var11) {
                           if (!R) {
                              break label202;
                           }

                           k = 0.0F;
                           ar.quench();
                        }

                        if (!var11) {
                           break label219;
                        }
                     }

                     ar.burst(Math.round(6.0F * var0.r.floatValue()), var16, var15, 0.4F);
                  }
               }
            }

            q = ((var14) != 0);
            var45 = aP;
            var58 = var5;
         }

         aP = var45 + var58;
         var41 = (byte)(var4.field_6235);
      }

      label189: {
         label285: {
            label286: {
               label186: {
                  int var17 = var41;
                  label185:
                  if (!var11) {
                     label287: {
                        if (var17 > aA) {
                           var48 = q;
                           if (var11) {
                              break label186;
                           }

                           if (q) {
                              var48 = var0.d.enabled();
                              if (var11) {
                                 break label186;
                              }

                              if (var48) {
                                 var49 = aP;
                                 if (var11) {
                                    break label287;
                                 }

                                 if (aP > 0.3F) {
                                    class_1282 var18 = var4.method_6081();
                                    if (var11) {
                                       break label185;
                                    }

                                    if (var18 != null) {
                                       var48 = var18.method_48789(class_8103.field_42246);
                                       if (var11) {
                                          break label186;
                                       }

                                       if (var48) {
                                          G();
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        var41 = (byte)(var17);
                        if (var11) {
                           break label286;
                        }

                        aA = var17;
                        J(var8, (char)var9, var10, var5);
                        z = z * (float)Math.exp((double)(-var5 * 3.2F));
                        N = N * (float)Math.exp((double)(-var5 * 2.2F));
                        var49 = Math.min(1.0F, k + var5 / 1.9F);
                     }

                     k = var49;
                  }

                  var48 = q;
               }

               if (!var48) {
                  break label285;
               }

               var41 = var12;
            }

            if (!var11) {
               if (var41 == 0) {
                  break label285;
               }

               int var60 = -279048030 - -22123;
               int var64 = 279048030 - 2111;
               int var67 = (int)var1;
               var41 = ((var13.equals("Calm")) ? (byte)1 : (byte)0);
            }

            if (var41 != 0) {
               var51 = 1.0F;
               break label189;
            }
         }

         var51 = 0.0F;
      }

      float var40 = var51;
      O = O + (var40 - O) * (1.0F - (float)Math.exp((double)(-var5 * 3.0F)));
      class_4184 var19 = var3.field_1773.method_19418();
      float var20 = var19.method_19330();
      float var21 = var19.method_19329();
      float var22 = c ? class_3532.method_15393(var20 - a3) : 0.0F;
      float var23 = c ? var21 - B : 0.0F;
      a3 = var20;
      B = var21;
      c = true;
      class_243 var24 = var4.method_18798().method_1021(20.0);
      float var25 = var20 * (float) (Math.PI / 180.0);
      float var26 = (float)(-var24.field_1352 * Math.cos((double)var25) - var24.field_1350 * Math.sin((double)var25));
      float var27 = (float)(-var24.field_1352 * Math.sin((double)var25) + var24.field_1350 * Math.cos((double)var25));
      float var28 = var4.method_24828() ? 0.0F : (float)(-var24.field_1351);
      boolean var29 = var0.V.enabled();
      float var52 = var5;
      if (!var11) {
         var52 = var5 > 0.0F ? var22 / var5 : 0.0F;
      }

      float var30 = var52;
      float var31 = var29 ? Math.clamp(-var30 / 420.0F - var26 / 9.0F, -1.0F, 1.0F) : 0.0F;
      float var32 = var29 ? Math.clamp(var28 / 24.0F, -0.25F, 0.6F) - Math.clamp(var27 / 40.0F, 0.0F, 0.15F) : 0.0F;
      aF = aF + (var31 - aF) * (1.0F - (float)Math.exp((double)(-var5 * 5.0F)));
      J = J + (var32 - J) * (1.0F - (float)Math.exp((double)(-var5 * 4.0F)));
      float var33 = var0.I.floatValue();
      ao = ao + var5 * var33 * (1.0F - 0.45F * O) * (1.0F + 0.5F * z + 0.25F * Math.abs(J));
      float var68;
      var41 = (byte)((var68 = ao - 3600.0F) == 0.0F ? 0 : (var68 < 0.0F ? -1 : 1));
      if (!var11) {
         if (var41 > 0) {
            ao -= 3600.0F;
         }

         var41 = ((q) ? (byte)1 : (byte)0);
      }

      float var34 = var41 != 0 ? 16.0F * var0.r.floatValue() * (1.0F - 0.6F * O) * (1.0F + 1.5F * z) : 0.0F;
      float var35 = (float)((Integer)var3.field_1690.method_41808().method_41753()).intValue();
      float var36 = var29 ? -var22 / var35 * 0.6F : 0.0F;
      float var37 = var29 ? var23 / var35 * 0.6F : 0.0F;
      float var38 = var29 ? -var26 * 0.03F : 0.0F;
      float var39 = var29 ? var28 * 0.025F : 0.0F;
      ar.update(var5 * var33, var34, var16, j(), var38, var39, var36, var37);
   }

   private static void G() {
      z = 1.0F;
      aP = 0.0F;
      class_310 var0 = class_310.method_1551();
      float var1 = (float)var0.method_22683().method_4489() / (float)Math.max(1, var0.method_22683().method_4506());
      ar.burst(Math.round(9.0F * ak.r.floatValue()), var1, j(), 0.8F);
   }

   private static void J(int var0, char var1, int var2, float var3) {
      boolean var6 = false;
      float var7 = q ? 1.0F : 0.0F;
      float var8 = q ? 140.0F : (R ? 300.0F : 30.0F);
      float var9 = q ? 13.0F : 2.0F * (float)Math.sqrt((double)var8);

      while (var3 > 0.0F) {
         float var10 = Math.min(var3, 0.004166667F);
         float var10000 = a;
         if (var1 > 0) {
            var10000 = a + (-var8 * (v - var7) - var9 * a) * var10;
         }

         a = var10000;
         v = v + a * var10;
         var3 -= var10;
         if (false) {
            break;
         }
      }

      if (var1 > 0 && !q && v < 0.002F) {
         v = 0.0F;
         a = 0.0F;
      }
   }

   private static float j() {
      return K * Math.max(v, 0.0F) * (1.0F + 0.3F * z) * (1.0F - 0.45F * O) * (1.0F + 0.35F * J);
   }

   private static void O(long var0, LowFireModule var2, float var3) {
      float var12 = 0.0F;
      float var14 = 0.0F;
      long var4 = var0 ^ 55003305338498L;
      FireCustom var7 = dev.purxiy.features.fire.FireCustom.resolve(var2.R.get(), var2.c.argb());
      D(var4, aS, 0, var7.F);
      D(var4, aS, 3, var7.c);
      boolean var6 = false;
      long var10003 = 7489716420563662746L ^ var0;
      D(var4, aS, 6, var7.g);
      float var8 = l ? 1.0F - (float)Math.exp((double)(-var3) * 6.0) : 1.0F;
      int var9 = 0;

      Object var10000;
      while (true) {
         if (var9 < au.length) {
            var10000 = au;
            if (var6) {
               break;
            }

            au[var9] = au[var9] + (aS[var9] - au[var9]) * var8;
            var9++;
            if (!var6) {
               continue;
            }
         }

         var10000 = var2.E.get();
         break;
      }

      String var10 = (String)var10000;
      var10000 = aE;
      byte var10001 = 0;
      float var15 = aE[0];
      float var17 = (var10.equals("Flames") ? 1.0F : 0.0F) - aE[0];
      if (!var6) {
         aE[0] = var15 + var17 * var8;
         var10000 = aE;
         var10001 = 1;
         var15 = aE[1];
         var17 = var10.equals("Pixel") ? 1.0F : 0.0F;
      }

      float var18 = var17 - aE[1];
      if (!var6) {
         aE[var10001] = var15 + var18 * var8;
         var10000 = aE;
         var10001 = 2;
         var15 = aE[2];
         var18 = var10.equals("Glow") ? 1.0F : 0.0F;
      }

      label45: {
         label44: {
            aE[var10001] = var15 + (var18 - aE[2]) * var8;
            K = K + (var2.g.floatValue() - K) * var8;
            y = y + (var2.y.floatValue() - y) * var8;
            var12 = f;
            boolean var13 = var2.B.enabled();
            if (!var6) {
               if (!var13) {
                  break label44;
               }

               int var19 = 441836970 - (char)-11127;
               var13 = var10.equals("Glow");
            }

            if (!var13) {
               var14 = 1.0F;
               break label45;
            }
         }

         var14 = 0.0F;
      }

      f = var12 + (var14 - f) * var8;
      l = true;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void F(long var0, LowFireModule var2, class_310 var3) {
      CommandEncoder var72 = null;
      long var10001 = var0 ^ 49714578804432L;
      int var4 = (int)((var0 ^ 49714578804432L) >>> 32);
      int var5 = (int)((var0 ^ 49714578804432L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var0 ^ 132833394888123L;
      long var9 = var0 ^ 29334623976957L;
      var10001 = var0 ^ 89608565408159L;
      int var11 = (int)((var0 ^ 89608565408159L) >>> 32);
      int var12 = (int)((var0 ^ 89608565408159L) << 32 >>> 56);
      int var13 = (int)(var10001 << 40 >>> 40);
      long var14 = var0 ^ 89983253838866L;
      long var16 = var0 ^ 95645024178928L;
      class_276 var20 = var3.method_1522();
      GpuTextureView var21 = var20.method_71639();
      GpuTexture var22 = var20.method_30277();
      boolean var19 = false;
      if (var21 != null && var22 != null) {
         GpuQuery var73 = null;
         int var23 = var20.field_1482;
         int var24 = var20.field_1481;
         float var25 = Math.max(0.75F, (float)var24 / 1080.0F);
         float var26 = (float)var23 / (float)var24;
         float var27 = j() * (1.0F - 0.4F * aE[2]);
         float var28 = Math.clamp(K / 0.3F, 0.5F, 1.6F);
         x(var27, var26, var16, var28);
         float var29 = aD * 1.3F + 0.03F;
         float var30 = f * Math.min(1.0F, v * 2.0F) * (1.0F - 0.5F * O);
         float var31 = e + 3.0F * (0.028F + 0.04F * aE[2]) * var28 + 0.02F;
         var31 = Math.max(var31, 7.0F * (0.022F + 0.05F * Math.max(K, 0.1F)) * (1.0F + 0.8F * aE[2]) + 0.01F);
         float var10000 = var30;
         if (!var19) {
            if (var30 > 0.001F) {
               var31 = Math.max(var31, var29 + 0.01F);
            }

            var10000 = k;
         }

         if (!var19) {
            if (var10000 < 1.0F) {
               float var32 = Math.max(K, 0.12F);
               var31 = Math.max(var31, var32 * (1.1F + 1.9F * k) + 0.02F);
            }

            var10000 = N;
         }

         if (!var19) {
            if (var10000 > 0.001F) {
               var31 = Math.max(var31, (Math.max(K, 0.1F) * 1.6F + 0.05F) * 1.35F + 0.02F);
            }

            var10000 = Math.min(var31, 1.0F);
         }

         var31 = var10000;
         GpuDevice var57 = RenderSystem.getDevice();
         CommandEncoder var33 = var57.createCommandEncoder();
         A(var9, var57);
         GpuTextureView var34 = H;
         float var35 = aE[0];
         float var36 = aE[1];
         int var37 = 0;
         float var115;
         int var66 = (var115 = var36 - 0.001F) == 0.0F ? 0 : (var115 < 0.0F ? -1 : 1);
         if (!var19) {
            label231:
            if (var66 > 0) {
               class_1043 var68 = null;
               FireISO885912 var38;
               label236: {
                  var38 = dev.purxiy.features.fire.FireISO885912.Q;
                  FireISO885912 var67 = var38;
                  if (!var19) {
                     if (!var38.ensure(dev.purxiy.features.fire.FireCustom.resolve(var2.R.get(), var2.c.argb()))) {
                        var68 = null;
                        var68 = null;
                        break label236;
                     }

                     var67 = var38;
                  }

                  var68 = var67.texture();
               }

               class_1043 var39 = var68;
               if (!var19) {
                  if (var39 != null) {
                     var34 = var39.method_71659();
                     var37 = var38.sprite(1, a(var3, var14), w);
                     if (!var19) {
                        break label231;
                     }
                  }

                  var35 += var36;
               }

               var36 = 0.0F;
            }

            var66 = Math.max(2, (int)Math.ceil((double)(var26 / 0.34F)) + 1);
         }

         GpuTextureView var40;
         int var58;
         float var59;
         label223: {
            var58 = var66;
            var59 = var26 / (float)(var58 - 1) * 1.02F;
            var40 = H;
            if (!var19) {
               if (!(var30 > 0.001F)) {
                  break label223;
               }

               v(var4, var5, var57, var23, var24, (short)var6);
            }

            int var77 = (int)Math.ceil((double)((var29 + 0.02F) * (float)var24));
            short var10002 = 21145;
            long var10003 = 6938906811425421129L ^ var0;
            int var41 = Math.min(var24, var77 + 8);
            var33.copyTextureToTexture(var22, h, 0, 0, 0, 0, 0, var23, var41);
            var40 = F;
         }

         float[] var60 = dev.purxiy.features.fire.FireISO885912.ramp(au);
         Std140Builder var69 = Std140Builder.intoBuffer(M.clear())
            .putVec4((float)var23, (float)var24, var25, ao)
            .putVec4(-1.0F, -1.0F, 1.0F, var31 * 2.0F - 1.0F)
            .putVec4(var27, y, aF, e)
            .putVec4(var35, var36, aE[2], O)
            .putVec4(z, N, k, Math.max(v, 0.0F))
            .putVec4(var30, var29, var28, K)
            .putVec4(w[0], w[1], w[2], w[3])
            .putVec4((float)var37, var59, (float)var58, 0.0F)
            .putVec4(0.085F, 0.115F, (float)ag[0], (float)ag[1])
            .putVec4(var60[0], var60[1], var60[2], 0.0F)
            .putVec4(var60[3], var60[4], var60[5], 0.0F);
         int var83 = 5844;
         long var93 = 6859523518829376277L ^ var0;
         float var78 = var60[6];
         short var94 = 13901;
         long var10004 = 3834889060622373760L ^ var0;
         float var84 = var60[7];
         short var103 = 32071;
         long var10005 = 3395296507944982683L ^ var0;
         Std140Builder var70 = var69.putVec4(var78, var84, var60[8], 0.0F);
         var83 = (short)9954;
         var93 = 8469693489028596519L ^ var0;
         float var79 = var60[9];
         short var96 = 9938;
         var10004 = 3391055924006159128L ^ var0;
         float var86 = var60[10];
         short var105 = 4180;
         var10005 = 3992657289001481600L ^ var0;
         Std140Builder var71 = var70.putVec4(var79, var86, var60[11], 0.0F);
         var83 = (short)7889;
         var93 = 7489736013947878173L ^ var0;
         float var80 = au[6];
         short var98 = 13901;
         var10004 = 3834889060622373760L ^ var0;
         float var88 = au[7];
         short var107 = 32071;
         var10005 = 3395296507944982683L ^ var0;
         Std140Builder var42 = var71.putVec4(var80, var88, au[8], 0.0F);
         byte var43 = 0;

         label216: {
            label251: {
               while (true) {
                  if (var43 < u.length) {
                     var42.putVec4(u[var43], u[var43 + 1], u[var43 + 2], u[var43 + 3]);
                     if (var19) {
                        break;
                     }

                     var43 += 4;
                     if (!var19) {
                        continue;
                     }
                  }

                  ar.write(var42, (float)var24, var25);
                  var72 = var33;
                  if (var19) {
                     break label251;
                  }

                  var33.writeToBuffer(U.slice(), var42.get());
                  break;
               }

               if (!E) {
                  var73 = null;
                  var73 = null;
                  break label216;
               }

               var72 = var33;
            }

            CommandEncoder var18 = var72;
            var73 = j(var11, (byte)var12, var13, var18);
         }

         GpuQuery var61 = var73;
         boolean var51 = false /* VF: Semaphore variable */;

         try {
            label253: {
               var51 = true;
               RenderPass var44 = var33.createRenderPass(() -> {
                  int var10000x = 1513203150 - (char)-8146;
                  int var10001x = -1513072080 + -((char)-8424);
                  int var10002x = (int)var7;
                  return "Purxiy low fire";
               }, var21, OptionalInt.empty());

               try {
                  var44.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.FIRE);
                  var83 = -178124130 + -17049;
                  int var99 = -178124130 + -20770;
                  int var108 = (int)var0;
                  var44.setUniform("PurxiyFire", U);
                  var83 = -178124130 + -17037;
                  int var100 = 178124130 + 8686;
                  int var109 = (int)var0;
                  var44.bindTexture("PixelSampler", var34, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  if (var19) {
                     var51 = false;
                     break label253;
                  }

                  int var81 = -178124130 + -17028;
                  var83 = 178124130 + 30690;
                  int var101 = (int)var0;
                  var44.bindTexture("SceneSampler", var40, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                  int var74 = -178124130 + -17045;
                  short var102 = 7889;
                  var10004 = 7489736013947878173L ^ var0;
                  int var111 = ar.count();
                  short var114 = 7889;
                  long var10006 = 7489736013947878173L ^ var0;
                  var44.draw(0, 6 + var111 * 6);
                  int var82 = -178124130 + -20161;
                  var83 = (int)var0;
                  metric("drawn");
               } catch (Throwable var53) {
                  if (!var19 && var44 != null) {
                     try {
                        var44.close();
                     } catch (Throwable var52) {
                        var53.addSuppressed(var52);
                     }
                  }

                  throw var53;
               }

               if (var44 != null) {
                  var44.close();
                  var51 = false;
               } else {
                  var51 = false;
               }
            }
         } finally {
            if (var51) {
               label179: {
                  if (!var19) {
                     if (var61 == null) {
                        break label179;
                     }

                     var33.timerQueryEnd(var61);
                  }

                  d = var61;
               }
            }
         }

         GpuQuery var75 = var61;
         if (!var19) {
            if (var61 == null) {
               return;
            }

            var33.timerQueryEnd(var61);
            var75 = var61;
         }

         d = var75;
      }
   }
   private static void x(float var0, float var1, long var2, float var4) {
      byte var32 = 0;
      long var5 = var2 ^ 133918852555264L;
      double var8 = (double)ao;
      e = 0.0F;
      byte var7 = 0;
      aD = 0.0F;
      float var10 = 3.0F * (0.028F + 0.04F * aE[2]) * var4;
      int var11 = 0;

      while (true) {
         float var10000;
         if (var11 < 2) {
            var10000 = var11 == 0 ? 0.085F : 0.115F;
         } else {
            if (var2 > 0L) {
               return;
            }

            var10000 = 0.115F;
         }

         label103:
         while (true) {
            float var12 = var10000;
            float var13 = var11 == 0 ? 0.92F : 1.2F;
            float var14 = 0.5F * var12 * (float)var11;
            float var15 = 0.0F;
            int var16 = 0;

            label99:
            while (true) {
               short var10001 = 22560;
               long var10002 = 554019823024582403L ^ var2;
               if (var16 < 48) {
                  var32 = (byte)(var16 - 2);
               } else {
                  int[] var33 = ag;
                  var10002 = (long)((int)Math.floor((double)((var15 + 0.012F * var4 + var10) / var12 + 0.75F)));
                  short var10004 = 7889;
                  long var10005 = 7489686042247752173L ^ var2;
                  var33[var11] = Math.clamp(var10002, 1, 6);
                  var32 = var7;
                  if (var2 >= 1L) {
                     break;
                  }
               }

               while (true) {
                  int var17 = var32;
                  float var18 = hash(var17, var11, 1);
                  float var19 = hash(var17, var11, 2);
                  float var20 = hash(var17, var11, 3);
                  var10000 = var14;
                  if (var7 != 0) {
                     continue label103;
                  }

                  float var21 = var14 + ((float)var17 + 0.5F) * var12 + (var18 - 0.5F) * var12 * 0.5F;
                  float var22 = 0.6F + 0.5F * var20;
                  float var45 = 0.78F + 0.22F * z(var8 * (0.8 + 0.7 * (double)var18) + (double)var18 * 17.0, var5, var17);
                  double var56 = var8 * 6.0 + (double)var19 * 9.0;
                  short var10006 = 8493;
                  long var10007 = 884144057219175962L ^ var2;
                  float var23 = var45 + 0.05F * z(var56, var5, var17 + 1000);
                  long var61;
                  int var34 = (var61 = var2 - 0L) == 0L ? 0 : (var61 < 0L ? -1 : 1);
                  float var24 = var0 * var13 * d(var21 / var1) * var22 * var23;
                  float var25 = var24 * 0.23F * (0.85F + 0.3F * var19);
                  if (var34 < 0) {
                     var16 = 0;
                     break;
                  }

                  double var35 = var8 * 0.6 + (double)var18 * 11.0;
                  short var46 = 7226;
                  long var10003 = 4249552457315347202L ^ var2;
                  float var26 = (z(var35, var5, var17 + 2000) - 0.5F) * 1.2F * var25;
                  float var27 = -1.0F;
                  double var36;
                  if (var11 == 0) {
                     var36 = var8;
                     if (var2 > 0L) {
                        double var37 = var8 * (0.7 + 0.6 * (double)var19);
                        double var42 = (double)var18 * 3.0;
                        if (var7 == 0) {
                           double var38 = var37 + var42;
                           if (var2 > 0L) {
                              double var28 = frac(var38);
                              if (var28 < 0.55) {
                                 var27 = (float)(var28 / 0.55);
                              }

                              var36 = ((Math.PI * 2) * var8 * (1.1 + 0.7 * (double)var19) - (double)var18 * 6.0) % (Math.PI * 2);
                           } else {
                              var36 = var38 % (Math.PI * 2);
                           }
                        } else {
                           var36 = var37 % var42;
                        }
                     }
                  } else {
                     var36 = ((Math.PI * 2) * var8 * (1.1 + 0.7 * (double)var19) - (double)var18 * 6.0) % (Math.PI * 2);
                  }

                  float var31 = (float)var36;
                  float var29 = 0.55F * var25;
                  short var52 = 2371;
                  long var57 = 7926353772201803365L ^ var2;
                  int var47 = var11 * 48 + var16;
                  short var53 = 32071;
                  long var58 = 3395382969553095275L ^ var2;
                  int var30 = var47 * 8;
                  long var62;
                  int var39 = (var62 = var2 - 0L) == 0L ? 0 : (var62 < 0L ? -1 : 1);
                  u[var30] = var21;
                  u[var30 + 1] = var24;
                  u[var30 + 2] = var25;
                  u[var30 + 3] = var26;
                  u[var30 + 4] = var31;
                  u[var30 + 5] = var29;
                  float var43;
                  float var50;
                  if (var39 > 0) {
                     short var48 = 7889;
                     var10003 = 7489686042247752173L ^ var2;
                     u[var30 + 6] = var27;
                     short var49 = 13901;
                     var10003 = 3834838950994592112L ^ var2;
                     u[var30 + 7] = var21
                        + var26
                        + (float)Math.sin((Math.PI * 5.0 / 2.0) - (double)var31) * var29
                        + (var20 - 0.5F) * var25 * 0.8F * Math.max(var27, 0.0F);
                     var10000 = var15;
                     var43 = 1.8F;
                     var50 = var25;
                     if (var7 == 0) {
                        var15 = Math.max(var15, 1.8F * var25);
                        var10000 = e;
                        var43 = var24;
                        var50 = var27 >= 0.0F ? 1.45F : 1.0F;
                     }
                  } else {
                     var10000 = e;
                     var43 = var24;
                     var50 = var27 >= 0.0F ? 1.45F : 1.0F;
                  }

                  e = Math.max(var10000, var43 * var50);
                  aD = Math.max(aD, var24);
                  var16++;
                  if (var7 == 0) {
                     break;
                  }

                  int[] var41 = ag;
                  var10002 = (long)((int)Math.floor((double)((var15 + 0.012F * var4 + var10) / var12 + 0.75F)));
                  short var59 = 7889;
                  long var60 = 7489686042247752173L ^ var2;
                  var41[var11] = Math.clamp(var10002, 1, 6);
                  var32 = var7;
                  if (var2 >= 1L) {
                     break label99;
                  }
               }
            }

            var11++;
            if (var32 == 0) {
               break;
            }

            if (var2 > 0L) {
               return;
            }

            var10000 = 0.115F;
         }
      }
   }

   private static float d(float var0) {
      float var1 = Math.abs(var0 - 0.5F) * 2.0F;
      float var2 = Math.clamp((var1 - 0.1F) / 0.85F, 0.0F, 1.0F);
      return 0.55F + 0.45F * var2 * var2 * (3.0F - 2.0F * var2);
   }

   private static long a(class_310 var0, long var1) {
      boolean var3 = false;
      return var0.field_1687 == null ? 0L : var0.field_1687.method_75260();
   }

   private static boolean F() {
      return RenderSystem.getDevice().precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.FIRE).isValid();
   }

   private static void A(long var0, GpuDevice var2) {
      long var3 = var0 ^ 88619768049680L;
      long var5 = var0 ^ 91235997074555L;
      boolean var7 = false;
      if (U == null) {
         Supplier var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
            int var10000x = 1870499970 + 13672;
            int var10001x = -1870499970 + -25272;
            int var10002x = (int)var3;
            return "Purxiy low fire";
         });
         short var10002 = 12751;
         long var10003 = 2149055599297620451L ^ var0;
         U = var2.createBuffer(var10001, 136, eb);
         short var10000 = 12637;
         long var13 = 1372896268234549600L ^ var0;
         M = MemoryUtil.memAlloc(6368);
         aY = var2.createTexture(() -> {
            int var10000x = -2088469380 - -29973;
            int var10001x = -2088469380 - -((char)-32159);
            int var10002x = (int)var5;
            return "Purxiy low fire blank";
         }, 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         H = var2.createTextureView(aY);
         class_1011 var8 = new class_1011(1, 1, true);

         try {
            var2.createCommandEncoder().writeToTexture(aY, var8);
         } catch (Throwable var12) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }

            throw var12;
         }

         var8.close();
      }
   }

   private static void v(int var0, int var1, GpuDevice var2, int var3, int var4, short var5) {
      long var8;
      int var10;
      long var6 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      var8 = (var6 ^ 74302767833680L) >>> 32;
      var10 = (int)((var6 ^ 74302767833680L) << 32 >>> 32);
      boolean var11 = false;
      label25:
      if (h != null) {
         int var10000 = b;
         int var10001 = 0;
         if (var1 >= 0) {
            if (true) {
               if (b != var3) {
                  break label25;
               }

               var10000 = g;
            }

            var10001 = var4;
         }

         if (var10000 == var10001) {
            return;
         }
      }

      if (h != null) {
         F.close();
         h.close();
      }

      h = var2.createTexture(() -> {
         long var3x = var8 << 32 | (long)var10 << 32 >>> 32;
         return a(280751940 - 19124, 280751940 - 20294, (int)var3x);
      }, 5, TextureFormat.RGBA8, var3, var4, 1, 1);
      F = var2.createTextureView(h);
      b = var3;
      g = var4;
   }

   public static boolean renderEntityFlame(class_4665 var0, class_4597 var1, class_10017 var2, Quaternionf var3) {
      long var4 = 125389103138764L;
      long var6 = var4 ^ 71800738927677L;
      long var8 = var4 ^ 16588244693308L;
      long var10 = var4 ^ 533690782549L;
      LowFireModule var12 = ak;
      boolean var13 = var12.enabled() && var12.o.enabled();
      if (!var13 && !dev.purxiy.features.fire.FireDrawFailures2.active()) {
         return false;
      } else {
         try {
            FireISO885912 var14 = var13 ? dev.purxiy.features.fire.FireISO885912.Q : dev.purxiy.features.fire.FireISO885912.j;
            if (!var14.ensure(dev.purxiy.features.fire.FireCustom.resolve(var12.R.get(), var12.c.argb()))) {
               return false;
            } else {
               long var15 = a(class_310.method_1551(), var10);
               float var17 = var2.field_53329 * 1.4F;
               var0.method_67800(var17, var17, var17);
               float var18 = 0.5F;
               float var19 = var2.field_53330 / var17;
               float var20 = 0.0F;
               var0.method_67798(var3);
               var0.method_67796(0.0F, 0.0F, 0.3F - (float)((int)var19) * 0.02F);
               float var21 = 0.0F;
               int var22 = 0;

               for (class_4588 var23 = var1.method_73477(class_12249.method_75990(var14.id())); var19 > 0.0F; var22++) {
                  var14.frame(var22 % 2, var15, o);
                  float var24 = o[0];
                  float var25 = o[1];
                  float var26 = o[2];
                  float var27 = o[3];
                  if (var22 / 2 % 2 == 0) {
                     float var28 = var26;
                     var26 = var24;
                     var24 = var28;
                  }

                  d(var6, var0, var23, -var18, -var20, var21, var26, var27);
                  d(var6, var0, var23, var18, -var20, var21, var24, var27);
                  d(var6, var0, var23, var18, 1.4F - var20, var21, var24, var25);
                  d(var6, var0, var23, -var18, 1.4F - var20, var21, var26, var25);
                  var19 -= 0.45F;
                  var20 -= 0.45F;
                  var18 *= 0.9F;
                  var21 -= 0.03F;
               }

               return true;
            }
         } catch (Throwable var29) {
            metric("draw_failures");
            c(var8, var29);
            return false;
         }
      }
   }

   private static void d(long var0, class_4665 var2, class_4588 var3, float var4, float var5, float var6, float var7, float var8) {
      class_4588 var10000 = var3.method_56824(var2, var4, var5, var6).method_39415(-1).method_22913(var7, var8);
      short var10002 = 13774;
      long var10003 = 6677182187573816186L ^ var0;
      var10000 = var10000.method_60796(0, 10);
      short var10001 = 9210;
      long var10 = 7751525967667739986L ^ var0;
      var10000.method_60803(240).method_60831(var2, 0.0F, 1.0F, 0.0F);
   }

   public static void devForce(String var0) {
      String var10000;
      if (var0.equals("end")) {
         var10000 = null;
      } else {
         if (var0.equals("flare")) {
            int var3 = -1643879940 - -26490;
            var10000 = "on";
         } else {
            var10000 = var0;
         }
      }

      V = var10000;
      if (var0.equals("flare") && q) {
         G();
      }
   }

   public static void setTiming(boolean var0) {
      E = var0;
      Q = 0.0;
      an = 0.0;
      t = 0;
   }

   @Nullable
   private static GpuQuery j(int var0, byte var1, int var2, CommandEncoder var3) {
      long var4 = (long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var2 << 40 >>> 40;
      boolean var6 = false;
      if (d != null) {
         int var10000;
         label31: {
            OptionalLong var7 = d.getValue();
            var10000 = 0;
            if (var0 >= 0) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  d.close();
                  d = null;
                  Q = Q + (double)var7.getAsLong() / 1000000.0;
               }

               var10000 = t + 1;
               if (var1 <= 0) {
                  break label31;
               }

               t = var10000;
            }

            if (var10000 != a(87, 3684198490427810847L ^ var4)) {
               return var3.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(1809028140 + 30056, -1809028140 + -31304, (int)var4),
                  new Object[]{
                     String.format(Locale.ROOT, a(1809028140 + 30065, -1809028140 + -((char)-18608), (int)var4), an / (double)t),
                     String.format(Locale.ROOT, a(1809028140 + 30061, -1809028140 + -((char)-29942), (int)var4), Q / (double)t),
                     ar.count(),
                     ak.E.get()
                  }
               );
            Q = 0.0;
            an = 0.0;
            var10000 = 0;
         }

         t = var10000;
      }

      return var3.timerQueryBegin();
   }

   private static void c(long var0, Throwable var2) {
      boolean var3 = false;
      String var4 = var2.toString();
      if (true) {
         if (var4.equals(i)) {
            return;
         }

         i = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy low fire failed", var2);
   }

   static float hash(int var0, int var1, int var2) {
      int var3 = var0 * -1640531527 + var1 * -2048144789 + var2 * -1028477387;
      var3 ^= var3 >>> 15;
      var3 *= 739982445;
      var3 ^= var3 >>> 12;
      var3 *= 695872825;
      var3 ^= var3 >>> 15;
      return (float)(var3 >>> 8) / 1.6777216E7F;
   }

   private static float z(double var0, long var2, int var4) {
      double var5 = Math.floor(var0);
      int var7 = (int)var5;
      float var8 = (float)(var0 - var5);
      float var9 = var8 * var8 * (3.0F - 2.0F * var8);
      short var10002 = 24870;
      long var10003 = 952749752949257232L ^ var2;
      float var10 = hash(var7, var4, 7);
      int var10000 = var7 + 1;
      var10002 = 13901;
      var10003 = 3834934350416175984L ^ var2;
      float var11 = hash(var10000, var4, 7);
      return var10 + (var11 - var10) * var9;
   }

   static double frac(double var0) {
      return var0 - Math.floor(var0);
   }

   private static void D(long var0, float[] var2, int var3, int var4) {
      short var10003 = 1762;
      long var10004 = 8784496054258895144L ^ var0;
      int var10002 = var4 >> 16;
      var10003 = 24488;
      var10004 = 234470709261291622L ^ var0;
      var2[var3] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var3 + 1;
      var10003 = 32071;
      var10004 = 3395296816585896606L ^ var0;
      var10002 = var4 >> 8;
      var10003 = 22893;
      var10004 = 3535842650900354731L ^ var0;
      var2[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var3 + 2;
      var10003 = 22893;
      var10004 = 3535842650900354731L ^ var0;
      var2[var10001] = (float)(var4 & 0xFF) / 255.0F;
   }

   public static void install(LowFireModule var0, ModuleContext var1) {
      ak = var0;
      m = var1;
   }

   public static void metric(String var0) {
      if (m != null) {
         m.metric(var0, var0.equals("drawn") ? (double)(++ai) : (double)(++Z));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.FIRE);
      } catch (Exception var130) {
         var2++;
      }

      try {
         if (F != null) {
            F.close();
         }
      } catch (Exception var128) {
         var2++;
      } finally {
         F = null;
      }

      try {
         if (H != null) {
            H.close();
         }
      } catch (Exception var126) {
         var2++;
      } finally {
         H = null;
      }

      try {
         if (d != null) {
            d.close();
         }
      } catch (Exception var124) {
         var2++;
      } finally {
         d = null;
      }

      try {
         if (U != null) {
            U.close();
         }
      } catch (Exception var122) {
         var2++;
      } finally {
         U = null;
      }

      try {
         if (h != null) {
            h.close();
         }
      } catch (Exception var120) {
         var2++;
      } finally {
         h = null;
      }

      try {
         if (aY != null) {
            aY.close();
         }
      } catch (Exception var118) {
         var2++;
      } finally {
         aY = null;
      }

      try {
         if (M != null) {
            MemoryUtil.memFree(M);
         }
      } catch (Exception var116) {
         var2++;
      } finally {
         M = null;
      }

      dev.purxiy.features.fire.FireDrawFailures2.release();
      dev.purxiy.features.fire.FireISO885912.release();
      Y();
      G = null;
      ak = null;
      m = null;
      P = 0L;
      l = false;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var13 = new String[29];
      int var11 = 0;
      String var10 = "Á{½P\u0094È[I\u008a\"Tï\u0015/sjÓ ,)»²Fê\u000fHp,Î\u0098\u0080S)\u008f\u0004§\u0016vý\u0005Ó@\u0016\u0085Ò\u001fÿ\u008e\u0097!\u0092½\u0085þ§I\u0096¦ç;\u008cALªùgöO:\u009d¢\u0093Iø\fâ£\u0004ÓC\u009aV\u0015\tÐ®§¸¢:jÐ|¦HÁ\u0098\u001dÓ¯,\u0082R?\u0005\u0082\u0083\u001aFó\u0005¢lÑ²\u0019\u0005-\u001d\u008böj\u000f.ÂJå$ê©c¢]èl\b\u001c$\f\t¸ÚhÏ¥\u0018äâ\u0097YY\u0002Yç\u0004r¾)_\u0005\u0012Æ.UÕ\u0004´\u0007ñh\r\u001a{m:\u0087àlÛpí\u0083;g\u00035nå\r\u0003uNûãØàÜá\r±'!\u0004\u0085Â¥Ë\n£³ûË\u0012/\tÞ\u0001]\u00061fn^Ý \u000f\u008c¹\u001e\u008a®\u0007øÞ\u0088ê\u00ad\u009a Â1\u0004\u0015T·\u0019\u0005Ò\u0094tÇ\u0095\u0016ºIØ\u0094vÄã¦ëåÁ{-þ\u0080\u001f\u0018¸ønwL?\u0099£¼ÉúorÓÙK\u0087®åD\u0099R}RÎ&/\u0097Ù\u000bQ'\u0004rVËYØD£\u009b\u0004U];Ò3ú8Õkõ}\u0006\u0007\u009blà$mwA¶NaêÆ\\¬";
      int var12 = "Á{½P\u0094È[I\u008a\"Tï\u0015/sjÓ ,)»²Fê\u000fHp,Î\u0098\u0080S)\u008f\u0004§\u0016vý\u0005Ó@\u0016\u0085Ò\u001fÿ\u008e\u0097!\u0092½\u0085þ§I\u0096¦ç;\u008cALªùgöO:\u009d¢\u0093Iø\fâ£\u0004ÓC\u009aV\u0015\tÐ®§¸¢:jÐ|¦HÁ\u0098\u001dÓ¯,\u0082R?\u0005\u0082\u0083\u001aFó\u0005¢lÑ²\u0019\u0005-\u001d\u008böj\u000f.ÂJå$ê©c¢]èl\b\u001c$\f\t¸ÚhÏ¥\u0018äâ\u0097YY\u0002Yç\u0004r¾)_\u0005\u0012Æ.UÕ\u0004´\u0007ñh\r\u001a{m:\u0087àlÛpí\u0083;g\u00035nå\r\u0003uNûãØàÜá\r±'!\u0004\u0085Â¥Ë\n£³ûË\u0012/\tÞ\u0001]\u00061fn^Ý \u000f\u008c¹\u001e\u008a®\u0007øÞ\u0088ê\u00ad\u009a Â1\u0004\u0015T·\u0019\u0005Ò\u0094tÇ\u0095\u0016ºIØ\u0094vÄã¦ëåÁ{-þ\u0080\u001f\u0018¸ønwL?\u0099£¼ÉúorÓÙK\u0087®åD\u0099R}RÎ&/\u0097Ù\u000bQ'\u0004rVËYØD£\u009b\u0004U];Ò3ú8Õkõ}\u0006\u0007\u009blà$mwA¶NaêÆ\\¬"
         .length();
      char var9 = '\f';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var42;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var14 = 0;
               var42 = var25;
               int _vf_len_1 = var10003;
               char[] var53;
               int var10004;
               if (var10003 <= 1) {
                  var53 = var25;
                  var10004 = var14;
               } else {
                  var42 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var53 = var25;
                  var10004 = var14;
               }

               while (true) {
                  var53[var10004] = (char)(var53[var10004] ^ switch (var14 % 7) {
                     case 0 -> 111;
                     case 1 -> 48;
                     case 2 -> 74;
                     case 3 -> 24;
                     case 4 -> 113;
                     case 5 -> 91;
                     default -> 103;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var53 = var42;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var53 = var42;
                     var10004 = var14;
                  }
               }
            }

            String var60 = new String(var42).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var60;
                  if ((var17 += var9) >= var12) {
                     ab = var13;
                     bb = new String[29];
                     long var0 = 81485419873126L;
                     long[] var6 = new long[25];
                     int var3 = 0;
                     String var4 = "ÇÂõ\u007fN\u009eÑÈ:\u0098\u0095\u0017!\u001dhÃÔ¥'>þ\u0093¯\n\u001ft\u0089\u0018C\u0082ìïg£\u009cD\u008a£g\u00904Áh%´£XþØ®%\rÐãÝ±Ïn±\u0005\u0098Å\u0097¼\u0017.\u0011±T0Pö\u0094±ÌÅë\u008døj\u000fx\u0091ÁÎ\u001cûçÃ6\nU ¾ÈÐûÈïÇOûÕÏþ³\u0019E}*Ç/4\u0086SuË?hÿ\u001e«ã\u0011û\u0092\u0011q\u0097k¥·Ä.Þf\u000f:Z\u0095\u0095\u000fÙ\u0014z¼\u001dj3zÇHÝúL!ù¯N\u009d\u001fñ¹ß\u0090l\u009c¬¨½g\u008d)\u0085ÿ{\n WF\u0012öí5";
                     int var5 = "ÇÂõ\u007fN\u009eÑÈ:\u0098\u0095\u0017!\u001dhÃÔ¥'>þ\u0093¯\n\u001ft\u0089\u0018C\u0082ìïg£\u009cD\u008a£g\u00904Áh%´£XþØ®%\rÐãÝ±Ïn±\u0005\u0098Å\u0097¼\u0017.\u0011±T0Pö\u0094±ÌÅë\u008døj\u000fx\u0091ÁÎ\u001cûçÃ6\nU ¾ÈÐûÈïÇOûÕÏþ³\u0019E}*Ç/4\u0086SuË?hÿ\u001e«ã\u0011û\u0092\u0011q\u0097k¥·Ä.Þf\u000f:Z\u0095\u0095\u000fÙ\u0014z¼\u001dj3zÇHÝúL!ù¯N\u009d\u001fñ¹ß\u0090l\u009c¬¨½g\u008d)\u0085ÿ{\n WF\u0012öí5"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var32 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var32 = var3++;
                        long var48 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var61 = -1;

                        while (true) {
                           long var64 = var48 ^ var0;
                           switch (var61) {
                              case 0:
                                 var19[var32] = var64;
                                 if (var2 >= var5) {
                                    cb = var6;
                                    db = new Integer[25];
                                    short var20 = 5038;
                                    A = 48;
                                    short var21 = 2411;
                                    L = 96;
                                    short var22 = 4044;
                                    p = 6368;
                                    short var23 = 8175;
                                    W = 14;
                                    long var50 = 81485419879302L ^ var0;
                                    byte var39 = -1;
                                    eb = var50;
                                    k = 1.0F;
                                    aP = 10.0F;
                                    ar = new FireISO88591();
                                    aE = new float[3];
                                    au = new float[9];
                                    aS = new float[9];
                                    w = new float[4];
                                    o = new float[4];
                                    u = new float[768];
                                    ag = new int[2];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var32] = var64;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "xË\reR·\u0016.Q`éÈïÏ3~";
                                 var5 = "xË\reR·\u0016.Q`éÈïÏ3~".length();
                                 var2 = 0;
                           }

                           int var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var32 = var3++;
                           var48 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var61 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var60;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "÷\u0012´t&\u00038k\r";
                  var12 = "÷\u0012´t&\u00038k\r".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8346) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 250;
            case 1 -> 196;
            case 2 -> 214;
            case 3 -> 201;
            case 4 -> 215;
            case 5 -> 41;
            case 6 -> 90;
            case 7 -> 79;
            case 8 -> 198;
            case 9 -> 81;
            case 10 -> 29;
            case 11 -> 137;
            case 12 -> 88;
            case 13 -> 131;
            case 14 -> 122;
            case 15 -> 52;
            case 16 -> 247;
            case 17 -> 100;
            case 18 -> 86;
            case 19 -> 48;
            case 20 -> 234;
            case 21 -> 114;
            case 22 -> 1;
            case 23 -> 38;
            case 24 -> 67;
            case 25 -> 144;
            case 26 -> 208;
            case 27 -> 20;
            case 28 -> 85;
            case 29 -> 211;
            case 30 -> 87;
            case 31 -> 30;
            case 32 -> 108;
            case 33 -> 138;
            case 34 -> 147;
            case 35 -> 115;
            case 36 -> 230;
            case 37 -> 56;
            case 38 -> 223;
            case 39 -> 209;
            case 40 -> 254;
            case 41 -> 39;
            case 42 -> 188;
            case 43 -> 94;
            case 44 -> 170;
            case 45 -> 158;
            case 46 -> 255;
            case 47 -> 119;
            case 48 -> 35;
            case 49 -> 233;
            case 50 -> 180;
            case 51 -> 163;
            case 52 -> 40;
            case 53 -> 66;
            case 54 -> 219;
            case 55 -> 47;
            case 56 -> 82;
            case 57 -> 54;
            case 58 -> 204;
            case 59 -> 241;
            case 60 -> 64;
            case 61 -> 98;
            case 62 -> 248;
            case 63 -> 181;
            case 64 -> 229;
            case 65 -> 23;
            case 66 -> 16;
            case 67 -> 203;
            case 68 -> 99;
            case 69 -> 118;
            case 70 -> 9;
            case 71 -> 93;
            case 72 -> 227;
            case 73 -> 6;
            case 74 -> 71;
            case 75 -> 141;
            case 76 -> 45;
            case 77 -> 202;
            case 78 -> 14;
            case 79 -> 217;
            case 80 -> 246;
            case 81 -> 253;
            case 82 -> 116;
            case 83 -> 210;
            case 84 -> 128;
            case 85 -> 63;
            case 86 -> 159;
            case 87 -> 178;
            case 88 -> 4;
            case 89 -> 49;
            case 90 -> 50;
            case 91 -> 15;
            case 92 -> 133;
            case 93 -> 121;
            case 94 -> 31;
            case 95 -> 171;
            case 96 -> 160;
            case 97 -> 150;
            case 98 -> 117;
            case 99 -> 132;
            case 100 -> 225;
            case 101 -> 7;
            case 102 -> 154;
            case 103 -> 101;
            case 104 -> 231;
            case 105 -> 37;
            case 106 -> 109;
            case 107 -> 11;
            case 108 -> 97;
            case 109 -> 3;
            case 110 -> 22;
            case 111 -> 112;
            case 112 -> 207;
            case 113 -> 252;
            case 114 -> 148;
            case 115 -> 143;
            case 116 -> 139;
            case 117 -> 13;
            case 118 -> 226;
            case 119 -> 169;
            case 120 -> 84;
            case 121 -> 192;
            case 122 -> 127;
            case 123 -> 123;
            case 124 -> 60;
            case 125 -> 194;
            case 126 -> 12;
            case 127 -> 51;
            case 128 -> 124;
            case 129 -> 156;
            case 130 -> 199;
            case 131 -> 177;
            case 132 -> 216;
            case 133 -> 145;
            case 134 -> 190;
            case 135 -> 166;
            case 136 -> 55;
            case 137 -> 179;
            case 138 -> 69;
            case 139 -> 111;
            case 140 -> 80;
            case 141 -> 107;
            case 142 -> 228;
            case 143 -> 129;
            case 144 -> 18;
            case 145 -> 17;
            case 146 -> 92;
            case 147 -> 157;
            case 148 -> 58;
            case 149 -> 42;
            case 150 -> 206;
            case 151 -> 10;
            case 152 -> 238;
            case 153 -> 182;
            case 154 -> 189;
            case 155 -> 173;
            case 156 -> 72;
            case 157 -> 103;
            case 158 -> 240;
            case 159 -> 126;
            case 160 -> 95;
            case 161 -> 191;
            case 162 -> 130;
            case 163 -> 105;
            case 164 -> 183;
            case 165 -> 187;
            case 166 -> 59;
            case 167 -> 152;
            case 168 -> 53;
            case 169 -> 212;
            case 170 -> 244;
            case 171 -> 165;
            case 172 -> 28;
            case 173 -> 46;
            case 174 -> 221;
            case 175 -> 155;
            case 176 -> 162;
            case 177 -> 176;
            case 178 -> 61;
            case 179 -> 96;
            case 180 -> 149;
            case 181 -> 57;
            case 182 -> 21;
            case 183 -> 78;
            case 184 -> 135;
            case 185 -> 197;
            case 186 -> 224;
            case 187 -> 205;
            case 188 -> 142;
            case 189 -> 125;
            case 190 -> 140;
            case 191 -> 33;
            case 192 -> 62;
            case 193 -> 34;
            case 194 -> 83;
            case 195 -> 161;
            case 196 -> 251;
            case 197 -> 27;
            case 198 -> 136;
            case 199 -> 25;
            case 200 -> 153;
            case 201 -> 245;
            case 202 -> 36;
            case 203 -> 102;
            case 204 -> 91;
            case 205 -> 243;
            case 206 -> 74;
            case 207 -> 186;
            case 208 -> 104;
            case 209 -> 19;
            case 210 -> 249;
            case 211 -> 76;
            case 212 -> 174;
            case 213 -> 146;
            case 214 -> 195;
            case 215 -> 5;
            case 216 -> 89;
            case 217 -> 232;
            case 218 -> 73;
            case 219 -> 32;
            case 220 -> 175;
            case 221 -> 235;
            case 222 -> 222;
            case 223 -> 26;
            case 224 -> 184;
            case 225 -> 2;
            case 226 -> 239;
            case 227 -> 237;
            case 228 -> 110;
            case 229 -> 218;
            case 230 -> 44;
            case 231 -> 164;
            case 232 -> 77;
            case 233 -> 70;
            case 234 -> 193;
            case 235 -> 236;
            case 236 -> 106;
            case 237 -> 213;
            case 238 -> 220;
            case 239 -> 75;
            case 240 -> 65;
            case 241 -> 168;
            case 242 -> 185;
            case 243 -> 0;
            case 244 -> 24;
            case 245 -> 151;
            case 246 -> 242;
            case 247 -> 134;
            case 248 -> 8;
            case 249 -> 43;
            case 250 -> 68;
            case 251 -> 167;
            case 252 -> 113;
            case 253 -> 200;
            case 254 -> 172;
            default -> 120;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19791;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }
}
