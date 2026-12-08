package dev.purxiy.features.afterglow;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.mixin.RenderSetupAccessor;
import dev.purxiy.loader.fabric.mixin.RenderTypeAccessor;
import dev.purxiy.loader.fabric.mixin.TextureBindingAccessor;
import dev.purxiy.gfx.shader.ShaderPipeline;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_10017;
import net.minecraft.class_12247;
import net.minecraft.class_12250;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_630;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_12247.class_12248;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;

final class AfterglowPipeline {
   private static final class_1921 U;
   static final int z;
   private static final int l;
   final class_1309 n;
   final int S;
   final AfterglowHelper_B k;
   float H;
   float D;
   float v;
   float a;
   float b;
   float C;
   @Nullable
   class_10017 V;
   boolean W;
   boolean c;
   float e;
   float i;
   float x;
   float h;
   double O;
   double I;
   double L;
   float o;
   float d;
   float Q;
   final float[] q;
   int K;
   float p;
   private long t;
   private float y;
   private float J;
   private final float[] m;
   private final float[] s;
   private final Vector3f A;
   @Nullable
   float[] Y;
   int F;
   int j;
   private final Map<class_1921, class_1921> M;
   private final class_12250 u;
   private static final String[] f;
   private static final String[] g;
   private static final long[] r;
   private static final Integer[] w;

   AfterglowPipeline(class_1309 var1, int var2, AfterglowHelper_B var3) {
      super();
      this.i = 1.8F;
      this.q = new float[6144];
      this.t = -1L;
      this.m = new float[3];
      this.s = new float[12];
      this.A = new Vector3f();
      this.M = new IdentityHashMap<>();
      this.u = new class_12250("purxiy_afterglow", this::M);
      this.n = var1;
      this.S = var2;
      this.k = var3;
   }

   boolean finished() {
      return this.v >= 1.0F;
   }

   private Matrix4f M() {
      return new Matrix4f(
         this.o,
         this.d,
         this.Q,
         this.a,
         this.i,
         this.x,
         this.h,
         (float)this.S,
         dev.purxiy.features.afterglow.AfterglowSounds2.packedFirst(),
         dev.purxiy.features.afterglow.AfterglowSounds2.packedSecond(),
         dev.purxiy.features.afterglow.AfterglowSounds2.packedAccent(),
         dev.purxiy.features.afterglow.AfterglowSounds2.glow(),
         this.b,
         this.C,
         this.e,
         0.0F
      );
   }

   @Nullable
   class_1921 swap(class_1921 var1) {
      long var2 = 136210033866738L;
      long var4 = var2 ^ 70336678960773L;
      class_1921 var6 = this.M.get(var1);
      if (var6 == null) {
         var6 = this.h(var4, var1);
         this.M.put(var1, var6 == null ? U : var6);
      }

      return var6 == U ? null : var6;
   }

   @Nullable
   private class_1921 h(long var1, class_1921 var3) {
      boolean var4 = false;
      if (var3.method_23031() != dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW.getVertexFormat()) {
         return null;
      } else {
         RenderSetupAccessor var5 = (RenderSetupAccessor)(Object)((RenderTypeAccessor)(Object)var3).purxiy$setup();
         Map var10000 = var5.purxiy$textures();
         Object var6 = var10000.get("Sampler0");
         if (var6 == null) {
            return null;
         } else {
            class_2960 var7 = ((TextureBindingAccessor)(Object)var6).purxiy$location();
            RenderPipeline var8 = var3.method_73243();
            RenderPipeline var9;
            if (var8.getBlendFunction().isEmpty()) {
               var9 = dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW;
            } else {
               if (!((BlendFunction)var8.getBlendFunction().get()).equals(BlendFunction.TRANSLUCENT)) {
                  return null;
               }

               RenderPipeline var11 = var8;
               if (true) {
                  Set var12 = var8.getShaderDefines().comp_3104();
                  var11 = var12.contains("EMISSIVE") ? dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_EMISSIVE : dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_TRANSLUCENT;
               }

               var9 = var11;
            }

            class_12248 var13 = class_12247.method_75927(var9);
            class_12248 var10 = var13.method_75934("Sampler0", var7).method_75933(this.u).method_75930(var5.purxiy$layeringTransform());
            if (var9 != dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW_EMISSIVE) {
               var10.method_75928();
            }

            if (var5.purxiy$sortOnUpload()) {
               var10.method_75937();
            }

            return class_1921.method_75940(a(-1450027410 - -((char)-24315), 1450027410 - 28291, (int)var1), var10.method_75938());
         }
      }
   }

   List<class_11680> shadow(List<class_11680> var1) {
      float var2 = 1.0F - dev.purxiy.features.afterglow.AfterglowSounds2.smoothstep(0.1F, 0.75F, this.v);
      return var2 >= 1.0F
         ? var1
         : var1.stream()
            .map(var1x -> new class_11680(var1x.comp_4546(), var1x.comp_4547(), var1x.comp_4548(), var1x.comp_4549(), var1x.comp_4550() * var2))
            .toList();
   }

   <S> void capture(class_3879<? super S> var1, S var2, class_4587 var3, long var4) {
      long var6 = 100903701077099L;
      long var10001 = var6 ^ 125895531537260L;
      int var8 = (int)((var6 ^ 125895531537260L) >>> 48);
      int var9 = (int)((var6 ^ 125895531537260L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      if (this.t != var4) {
         this.t = var4;
         this.K = 0;
         this.p = 0.0F;
         this.y = Float.POSITIVE_INFINITY;
         this.J = Float.NEGATIVE_INFINITY;
      }

      if (this.K < 384) {
         var1.method_2819(var2);
         this.R((char)var8, var1.method_63512(), var3, (char)var9, var10);
      }
   }
   private void R(char var1, class_630 var2, class_4587 var3, char var4, int var5) {
      class_4587 var29 = null;
      Iterator var30 = null;
      long var6 = (long)var1 << 48 | (long)var4 << 48 >>> 16 | (long)var5 << 32 >>> 32;
      long var10001 = var6 ^ 0L;
      int var8 = (int)((var6 ^ 0L) >>> 48);
      int var9 = (int)((var6 ^ 0L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      int var11 = (int)((var6 ^ 54122002325440L) >>> 32);
      long var12 = (var6 ^ 54122002325440L) << 32 >>> 32;
      ModelPartAccessor var15 = (ModelPartAccessor)(Object)var2;
      boolean var14 = false;
      List var16 = var15.purxiy$cubes();
      Map var17 = var15.purxiy$children();
      boolean var10000 = var2.field_3665;
      if (!var14) {
         if (!var2.field_3665) {
            return;
         }

         var10000 = var16.isEmpty();
      }

      label125: {
         label130: {
            label131: {
               label122:
               if (!var14) {
                  if (var10000) {
                     var10000 = var17.isEmpty();
                     if (var14) {
                        break label122;
                     }

                     if (var10000) {
                        return;
                     }
                  }

                  var29 = var3;
                  if (var14) {
                     break label131;
                  }

                  var3.method_22903();
                  var2.method_22703(var3);
                  var10000 = var2.field_38456;
               }

               if (var10000) {
                  break label130;
               }

               var29 = var3;
            }

            Matrix4f var18 = var29.method_23760().method_23761();
            Iterator var19 = var16.iterator();

            label109:
            while (var19.hasNext()) {
               var30 = var19;
               if (var14) {
                  break label125;
               }

               Object var31 = var19.next();

               label106:
               while (true) {
                  class_628 var20 = (class_628)var31;
                  class_593[] var21 = var20.field_3649;
                  int var22 = var21.length;

                  do {
                     int var23 = 0;

                     while (var23 < var22) {
                        class_593 var24 = var21[var23];
                        var31 = var24;
                        if (var14) {
                           continue label106;
                        }

                        var31 = var24.comp_3184();
                        if (var1 < 0) {
                           continue label106;
                        }

                        Object var25 = var31;
                        int var26 = 0;

                        label98: {
                           label97:
                           while (true) {
                              if (var26 < 4) {
                                 var18.transformPosition(
                                    ((net.minecraft.class_630.class_618[])var25)[var26].method_74250(),
                                    ((net.minecraft.class_630.class_618[])var25)[var26].method_74251(),
                                    ((net.minecraft.class_630.class_618[])var25)[var26].method_74252(),
                                    this.A
                                 );
                              } else if (var5 >= 0) {
                                 this.b(var11, var12);
                                 var23++;
                                 break;
                              }

                              do {
                                 var10000 = var14;
                                 if (var4 <= 0) {
                                    break label98;
                                 }

                                 this.s[var26 * 3] = this.A.x - this.o;
                                 this.s[var26 * 3 + 1] = this.A.y - this.d;
                                 this.s[var26 * 3 + 2] = this.A.z - this.Q;
                                 if (var14) {
                                    break label97;
                                 }

                                 var26++;
                                 if (!var14) {
                                    continue label97;
                                 }
                              } while (var5 < 0);

                              this.b(var11, var12);
                              var23++;
                              break;
                           }

                           var10000 = var14;
                        }

                        if (var10000) {
                           break;
                        }
                     }
                  } while (var5 < 0);

                  if (var14) {
                     break label109;
                  }
                  break;
               }
            }
         }

         var30 = var17.values().iterator();
      }

      Iterator var27 = var30;

      while (true) {
         if (var27.hasNext()) {
            class_630 var28 = (class_630)var27.next();
            if (var1 >= 0) {
               if (var14) {
                  break;
               }

               this.R((char)var8, var28, var3, (char)var9, var10);
            }

            if (!var14) {
               continue;
            }
         }

         if (var5 > 0) {
            var3.method_22909();
         }
         break;
      }
   }
   private void b(int var1, long var2) {
      long var4 = (long)var1 << 32 | var2 << 32 >>> 32;
      boolean var6 = false;
      if (this.K < a(2970, 4075526017403746852L ^ var4)) {
         float[] var7 = this.s;
         float var8 = var7[3] - var7[0];
         float var9 = var7[4] - var7[1];
         float var10 = var7[5] - var7[2];
         float var11 = var7[a(776, 6417240268708672189L ^ var4)] - var7[0];
         float var12 = var7[a(19220, 8322652768456194724L ^ var4)] - var7[1];
         float var13 = var7[a(15584, 2584196139415162204L ^ var4)] - var7[2];
         float var14 = var9 * var13 - var10 * var12;
         float var15 = var10 * var11 - var8 * var13;
         float var16 = var8 * var12 - var9 * var11;
         float var17 = (float)Math.sqrt((double)(var14 * var14 + var15 * var15 + var16 * var16));
         if (!(var17 < 1.0E-5F)) {
            int var18 = this.K++ * a(19495, 5601776684493585811L ^ var4);
            System.arraycopy(var7, 0, this.q, var18, a(6818, 8879817051380312863L ^ var4));
            this.q[var18 + a(23508, 7181026034004175463L ^ var4)] = var14 / var17;
            this.q[var18 + a(10445, 6971033306131519871L ^ var4)] = var15 / var17;
            this.q[var18 + a(22087, 1683399476841981936L ^ var4)] = var16 / var17;
            this.q[var18 + a(23509, 8318838785103833699L ^ var4)] = var17;
            this.p += var17;
            byte var19 = 0;

            label32:
            while (true) {
               if (var19 < a(23508, 7181026034004175463L ^ var4)) {
                  dev.purxiy.features.afterglow.AfterglowHelper_K.toBody(var7[var19], var7[var19 + 1], var7[var19 + 2], this.x, this.h, this.m);
                  if (var1 < 0) {
                     break;
                  }

                  this.y = Math.min(this.y, this.m[1]);
                  this.J = Math.max(this.J, this.m[1]);
                  var19 += 3;
                  if (true) {
                     continue;
                  }
               }

               while (var1 < 0) {
                  this.J = Math.max(this.J, this.m[1]);
                  var19 += 3;
                  if (true) {
                     continue label32;
                  }
               }

               this.e = this.y;
               this.i = Math.max(this.J - this.y, 0.2F);
               break;
            }
         }
      }
   }

   void plan(int var1, class_5819 var2) {
      long var3 = 55678907687347L;
      long var5 = var3 ^ 27717434917119L;
      float[] var7 = new float[var1 * 4];
      long[] var8 = new long[var1];
      float var9 = 0.12F;

      for (int var10 = 0; var10 < var1; var10++) {
         int var11 = this.h(var2.method_43057() * this.p, var5);
         float var12 = var2.method_43057();
         float var13 = var2.method_43057();
         this.point(var11, var12, var13, this.A);
         dev.purxiy.features.afterglow.AfterglowHelper_K.toBody(this.A.x, this.A.y, this.A.z, this.x, this.h, this.m);
         float var14 = dev.purxiy.features.afterglow.AfterglowHelper_K.field(this.m[0], this.m[1], this.m[2], this.e, this.i, this.S) * (1.0F - var9)
            + var2.method_43057() * var9;
         var7[var10 * 4] = (float)var11;
         var7[var10 * 4 + 1] = var12;
         var7[var10 * 4 + 2] = var13;
         var7[var10 * 4 + 3] = var14;
         var8[var10] = (long)Float.floatToRawIntBits(var14) << 32 | (long)var10;
      }

      Arrays.sort(var8);
      this.Y = new float[var1 * 4];

      for (int var15 = 0; var15 < var1; var15++) {
         System.arraycopy(var7, (int)var8[var15] * 4, this.Y, var15 * 4, 4);
      }

      this.F = var1;
   }
   private int h(float var1, long var2) {
      int var5 = 0;
      boolean var4 = false;

      int var8;
      label36:
      while (true) {
         if (var5 < this.K) {
            var1 -= this.quadArea(var5);
         } else if (var2 >= 1L) {
            var8 = this.K - 1;
            break;
         }

         do {
            int var10000 = ((var4) ? 1 : 0);
            if (var2 >= 0L) {
               if (!var4) {
                  float var7;
                  var10000 = (var7 = var1 - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
                  if (var4) {
                     return var10000;
                  }

                  if (var10000 <= 0) {
                     return var5;
                  }

                  var5++;
               }

               var10000 = ((var4) ? 1 : 0);
            }

            if ((var10000 == 0)) {
               continue label36;
            }
         } while (var2 < 1L);

         var8 = this.K - 1;
         break;
      }

      return var8;
   }

   void point(int var1, float var2, float var3, Vector3f var4) {
      float var5 = (1.0F - var2) * (1.0F - var3);
      float var6 = var2 * (1.0F - var3);
      float var7 = var2 * var3;
      float var8 = (1.0F - var2) * var3;
      int var9 = var1 * 16;
      float[] var10 = this.q;
      var4.set(
         var10[var9] * var5 + var10[var9 + 3] * var6 + var10[var9 + 6] * var7 + var10[var9 + 9] * var8,
         var10[var9 + 1] * var5 + var10[var9 + 4] * var6 + var10[var9 + 7] * var7 + var10[var9 + 10] * var8,
         var10[var9 + 2] * var5 + var10[var9 + 5] * var6 + var10[var9 + 8] * var7 + var10[var9 + 11] * var8
      );
   }

   float normal(int var1, int var2) {
      return this.q[var1 * 16 + 12 + var2];
   }

   float quadArea(int var1) {
      return this.q[var1 * 16 + 15];
   }
   static {
      long var13 = 74504368267910L;
      String[] var11 = new String[6];
      int var9 = 0;
      String var8 = "\u000fÆy0ÿ»Ey\u0010ªô\u0095è\u009bµAv9;=\u0093¯\u000bæ4\b;äÿt/3_h\u0010\u0005\u0003`\u0016%j\u0096\u008dÃDb|Dö\u009b\u008b";
      int var10 = "\u000fÆy0ÿ»Ey\u0010ªô\u0095è\u009bµAv9;=\u0093¯\u000bæ4\b;äÿt/3_h\u0010\u0005\u0003`\u0016%j\u0096\u008dÃDb|Dö\u009b\u008b".length();
      char var7 = '\b';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var39 = var24;
               int _vf_len_1 = var10003;
               char[] var50;
               int var10004;
               if (var10003 <= 1) {
                  var50 = var24;
                  var10004 = var12;
               } else {
                  var39 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var50 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var50[var10004] = (char)(var50[var10004] ^ switch (var12 % 7) {
                     case 0 -> 119;
                     case 1 -> 6;
                     case 2 -> 34;
                     case 3 -> 21;
                     case 4 -> 56;
                     case 5 -> 4;
                     default -> 46;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var50 = var39;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var50 = var39;
                     var10004 = var12;
                  }
               }
            }

            String var57 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var57;
                  if ((var17 += var7) >= var10) {
                     f = var11;
                     g = new String[6];
                     long[] var4 = new long[12];
                     int var1 = 0;
                     String var2 = "V\u0094ì\u00813Íå¿\tÝ¿øB(h-£ßc\u008bµE0õÀ?\u0086Ü\u0085½\u007fÂ^\u0088\u001aü\u001cUè*^ä\u0083â\u0012\u0091\u009b3)AnËÞöúÃþ\u0083ë4w3øï7Þ\u008dsrâ\u001b\u008b\u0094¤\u0014ûWÅ9å";
                     int var3 = "V\u0094ì\u00813Íå¿\tÝ¿øB(h-£ßc\u008bµE0õÀ?\u0086Ü\u0085½\u007fÂ^\u0088\u001aü\u001cUè*^ä\u0083â\u0012\u0091\u009b3)AnËÞöúÃþ\u0083ë4w3øï7Þ\u008dsrâ\u001b\u008b\u0094¤\u0014ûWÅ9å"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var31 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var31 = var1++;
                        long var45 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var61 = var45 ^ var13;
                           switch (var58) {
                              case 0:
                                 var19[var31] = var61;
                                 if (var0 >= var3) {
                                    r = var4;
                                    w = new Integer[12];
                                    short var20 = 18723;
                                    l = 16;
                                    short var21 = 10741;
                                    z = 384;
                                    int var22 = 429385320 + 22047;
                                    var31 = 429385320 + 30435;
                                    int var47 = (int)var13;
                                    U = class_1921.method_75940("purxiy_afterglow_hidden", class_12247.method_75927(dev.purxiy.gfx.shader.ShaderPipeline.AFTERGLOW).method_75938());
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var31] = var61;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ü\u0019Û×\u0012\t©R\u008d\u0091\u0014ýü5\u008f\u0016";
                                 var3 = "ü\u0019Û×\u0012\t©R\u008d\u0091\u0014ýü5\u008f\u0016".length();
                                 var0 = 0;
                           }

                           int var33 = var0;
                           var0 += 8;
                           var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var31 = var1++;
                           var45 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var57;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "À\u008aØ'2LtI\u009fÜéo5\u0094µÇ§ÜU<£ý1\b¸y\u007fM \u007fR=";
                  var10 = "À\u008aØ'2LtI\u009fÜéo5\u0094µÇ§ÜU<£ý1\b¸y\u007fM \u007fR=".length();
                  var7 = 23;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -25083) & 65535;
      if (g[var3] == null) {
         char[] var4 = f[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 1;
            case 1 -> 122;
            case 2 -> 63;
            case 3 -> 124;
            case 4 -> 138;
            case 5 -> 237;
            case 6 -> 20;
            case 7 -> 9;
            case 8 -> 130;
            case 9 -> 128;
            case 10 -> 150;
            case 11 -> 252;
            case 12 -> 200;
            case 13 -> 251;
            case 14 -> 38;
            case 15 -> 101;
            case 16 -> 88;
            case 17 -> 182;
            case 18 -> 76;
            case 19 -> 89;
            case 20 -> 172;
            case 21 -> 217;
            case 22 -> 140;
            case 23 -> 123;
            case 24 -> 81;
            case 25 -> 105;
            case 26 -> 132;
            case 27 -> 50;
            case 28 -> 206;
            case 29 -> 207;
            case 30 -> 8;
            case 31 -> 43;
            case 32 -> 198;
            case 33 -> 210;
            case 34 -> 222;
            case 35 -> 57;
            case 36 -> 47;
            case 37 -> 96;
            case 38 -> 165;
            case 39 -> 239;
            case 40 -> 11;
            case 41 -> 231;
            case 42 -> 223;
            case 43 -> 250;
            case 44 -> 49;
            case 45 -> 248;
            case 46 -> 183;
            case 47 -> 60;
            case 48 -> 255;
            case 49 -> 118;
            case 50 -> 84;
            case 51 -> 148;
            case 52 -> 219;
            case 53 -> 218;
            case 54 -> 139;
            case 55 -> 51;
            case 56 -> 188;
            case 57 -> 106;
            case 58 -> 151;
            case 59 -> 25;
            case 60 -> 68;
            case 61 -> 67;
            case 62 -> 228;
            case 63 -> 87;
            case 64 -> 177;
            case 65 -> 125;
            case 66 -> 28;
            case 67 -> 211;
            case 68 -> 134;
            case 69 -> 245;
            case 70 -> 100;
            case 71 -> 194;
            case 72 -> 98;
            case 73 -> 35;
            case 74 -> 131;
            case 75 -> 199;
            case 76 -> 94;
            case 77 -> 85;
            case 78 -> 52;
            case 79 -> 161;
            case 80 -> 189;
            case 81 -> 33;
            case 82 -> 30;
            case 83 -> 14;
            case 84 -> 75;
            case 85 -> 36;
            case 86 -> 15;
            case 87 -> 213;
            case 88 -> 254;
            case 89 -> 227;
            case 90 -> 83;
            case 91 -> 214;
            case 92 -> 205;
            case 93 -> 109;
            case 94 -> 235;
            case 95 -> 114;
            case 96 -> 216;
            case 97 -> 238;
            case 98 -> 18;
            case 99 -> 164;
            case 100 -> 73;
            case 101 -> 19;
            case 102 -> 119;
            case 103 -> 62;
            case 104 -> 91;
            case 105 -> 39;
            case 106 -> 23;
            case 107 -> 65;
            case 108 -> 136;
            case 109 -> 61;
            case 110 -> 17;
            case 111 -> 126;
            case 112 -> 142;
            case 113 -> 208;
            case 114 -> 191;
            case 115 -> 104;
            case 116 -> 44;
            case 117 -> 137;
            case 118 -> 21;
            case 119 -> 116;
            case 120 -> 242;
            case 121 -> 229;
            case 122 -> 169;
            case 123 -> 202;
            case 124 -> 29;
            case 125 -> 180;
            case 126 -> 0;
            case 127 -> 121;
            case 128 -> 82;
            case 129 -> 233;
            case 130 -> 236;
            case 131 -> 153;
            case 132 -> 31;
            case 133 -> 163;
            case 134 -> 155;
            case 135 -> 129;
            case 136 -> 187;
            case 137 -> 244;
            case 138 -> 220;
            case 139 -> 146;
            case 140 -> 193;
            case 141 -> 59;
            case 142 -> 201;
            case 143 -> 113;
            case 144 -> 186;
            case 145 -> 175;
            case 146 -> 195;
            case 147 -> 178;
            case 148 -> 158;
            case 149 -> 152;
            case 150 -> 5;
            case 151 -> 2;
            case 152 -> 74;
            case 153 -> 171;
            case 154 -> 102;
            case 155 -> 144;
            case 156 -> 55;
            case 157 -> 58;
            case 158 -> 79;
            case 159 -> 162;
            case 160 -> 41;
            case 161 -> 37;
            case 162 -> 3;
            case 163 -> 166;
            case 164 -> 108;
            case 165 -> 181;
            case 166 -> 66;
            case 167 -> 141;
            case 168 -> 80;
            case 169 -> 241;
            case 170 -> 93;
            case 171 -> 24;
            case 172 -> 247;
            case 173 -> 168;
            case 174 -> 176;
            case 175 -> 13;
            case 176 -> 45;
            case 177 -> 240;
            case 178 -> 127;
            case 179 -> 209;
            case 180 -> 133;
            case 181 -> 160;
            case 182 -> 77;
            case 183 -> 6;
            case 184 -> 234;
            case 185 -> 107;
            case 186 -> 64;
            case 187 -> 111;
            case 188 -> 215;
            case 189 -> 167;
            case 190 -> 78;
            case 191 -> 135;
            case 192 -> 69;
            case 193 -> 179;
            case 194 -> 154;
            case 195 -> 156;
            case 196 -> 170;
            case 197 -> 7;
            case 198 -> 97;
            case 199 -> 34;
            case 200 -> 246;
            case 201 -> 149;
            case 202 -> 249;
            case 203 -> 185;
            case 204 -> 32;
            case 205 -> 40;
            case 206 -> 53;
            case 207 -> 173;
            case 208 -> 184;
            case 209 -> 197;
            case 210 -> 221;
            case 211 -> 230;
            case 212 -> 92;
            case 213 -> 90;
            case 214 -> 46;
            case 215 -> 159;
            case 216 -> 26;
            case 217 -> 117;
            case 218 -> 224;
            case 219 -> 190;
            case 220 -> 225;
            case 221 -> 203;
            case 222 -> 27;
            case 223 -> 48;
            case 224 -> 95;
            case 225 -> 54;
            case 226 -> 196;
            case 227 -> 232;
            case 228 -> 174;
            case 229 -> 103;
            case 230 -> 70;
            case 231 -> 120;
            case 232 -> 192;
            case 233 -> 157;
            case 234 -> 226;
            case 235 -> 72;
            case 236 -> 147;
            case 237 -> 12;
            case 238 -> 16;
            case 239 -> 204;
            case 240 -> 143;
            case 241 -> 56;
            case 242 -> 145;
            case 243 -> 112;
            case 244 -> 71;
            case 245 -> 212;
            case 246 -> 253;
            case 247 -> 115;
            case 248 -> 86;
            case 249 -> 99;
            case 250 -> 243;
            case 251 -> 22;
            case 252 -> 42;
            case 253 -> 4;
            case 254 -> 10;
            default -> 110;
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

         g[var3] = new String(var4).intern();
      }

      return g[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4464;
      if (w[var3] == null) {
         w[var3] = (int)(r[var3] ^ var1);
      }

      return w[var3];
   }
}
