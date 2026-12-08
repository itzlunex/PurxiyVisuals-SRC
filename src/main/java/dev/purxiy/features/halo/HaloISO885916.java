package dev.purxiy.features.halo;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class HaloISO885916 {
   private static final Map<class_2960, Integer> w;
   private static final int a = 0;
   private static final int K = 1;
   private static final int[][] V;
   private static final boolean[] S;
   private static final ExecutorService N;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   private HaloISO885916() {
   }

   static int of(class_2960 var0) {
      long var1 = 109178309095425L;
      long var3 = var1 ^ 93018839104300L;
      int var5 = dev.purxiy.loader.fabric.bridge.MixinListener_P.accent();
      if (var5 != 0) {
         return soften(var5);
      } else {
         Integer var6 = w.get(var0);
         if (var6 != null) {
            return var6 == 1 ? 0 : var6;
         } else {
            w.put(var0, 1);
            u(var3, var0);
            return 0;
         }
      }
   }

   private static void u(long var0, class_2960 var2) {
      long var3 = (var0 ^ 111598948890103L) >>> 32;
      int var5 = (int)((var0 ^ 111598948890103L) << 32 >>> 32);
      long var6 = var0 ^ 110197744887425L;
      boolean var8 = false;

      class_1044 var9;
      try {
         var9 = class_310.method_1551().method_1531().method_4619(var2);
      } catch (RuntimeException var13) {
         w.put(var2, 0);
         return;
      }

      int[] var10;
      var10 = null;
      label47:
      if (var9 instanceof class_1043 var11) {
         class_1011 var12 = var11.method_4525();
         class_1011 var10000 = var12;
         short var10001 = 0;
         if (var0 > 1L) {
            if (true) {
               if (var12 == null) {
                  break label47;
               }

               var10000 = var12;
            }

            var10001 = 0;
         }

         if (var0 >= 0L) {
            if ((var10001 == 0)) {
               int var15 = var10000.method_4307();
               var10001 = 12915;
               long var10002 = 2505496291321464784L ^ var0;
               if (var15 != 64) {
                  break label47;
               }

               var10000 = var12;
            }

            var10001 = 0;
         }

         if ((var10001 == 0)) {
            int var16 = var10000.method_4323();
            var10001 = 12915;
            long var19 = 2505496291321464784L ^ var0;
            if (var16 != 64) {
               break label47;
            }

            var10000 = var12;
         }

         var10 = var10000.method_61942();
      }

      int[] var14 = var10;
      CompletableFuture.<Integer>supplyAsync(() -> {
         long var4 = var6 ^ 10161718784915L;
         boolean var6x = false;
         return analyse(var14 != null ? var14 : h(var4, var2));
      }, N).whenComplete((var4, var5x) -> {
         long var6x = var3 << 32 | (long)var5 << 32 >>> 32;
         boolean var8x = false;
         if (var5x != null) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.debug(a(188478660 + (char)-13113, 188478660 + (char)-29526, (int)var6x), var2, var5x.toString());
         }

         w.put(var2, var4 == null ? 0 : var4);
      });
   }

   @Nullable
   private static int[] h(long param0, class_2960 param2) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 04: invokevirtual net/minecraft/class_310.method_1478 ()Lnet/minecraft/class_3300;
      // 07: aload 2
      // 08: invokeinterface net/minecraft/class_3300.method_14486 (Lnet/minecraft/class_2960;)Ljava/util/Optional; 2
      // 0d: astore 4
      // 0f: istore 3
      // 10: aload 4
      // 12: iload 3
      // 13: ifne 23
      // 16: invokevirtual java/util/Optional.isEmpty ()Z
      // 19: ifeq 1e
      // 1c: aconst_null
      // 1d: areturn
      // 1e: aload 4
      // 20: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 23: checkcast net/minecraft/class_3298
      // 26: invokevirtual net/minecraft/class_3298.method_14482 ()Ljava/io/InputStream;
      // 29: astore 5
      // 2b: aload 5
      // 2d: invokestatic net/minecraft/class_1011.method_4309 (Ljava/io/InputStream;)Lnet/minecraft/class_1011;
      // 30: astore 6
      // 32: aload 6
      // 34: invokevirtual net/minecraft/class_1011.method_4307 ()I
      // 37: iload 3
      // 38: lload 0
      // 39: lconst_1
      // 3a: lcmp
      // 3b: iflt 65
      // 3e: ifne 59
      // 41: sipush 5972
      // 44: ldc2_w 8857480250183612385
      // 47: lload 0
      // 48: lxor
      // 49: pop2
      // 4a: pop
      // 4b: ldc 64
      // 4d: if_icmpne 70
      // 50: aload 6
      // 52: iload 3
      // 53: ifne 6a
      // 56: invokevirtual net/minecraft/class_1011.method_4323 ()I
      // 59: sipush 12915
      // 5c: ldc2_w 2505446832697856706
      // 5f: lload 0
      // 60: lxor
      // 61: pop2
      // 62: pop
      // 63: ldc 64
      // 65: if_icmpne 70
      // 68: aload 6
      // 6a: invokevirtual net/minecraft/class_1011.method_61942 ()[I
      // 6d: goto 71
      // 70: aconst_null
      // 71: astore 7
      // 73: aload 6
      // 75: iload 3
      // 76: ifne 7e
      // 79: ifnull 81
      // 7c: aload 6
      // 7e: invokevirtual net/minecraft/class_1011.close ()V
      // 81: aload 5
      // 83: iload 3
      // 84: ifne 8c
      // 87: ifnull 8f
      // 8a: aload 5
      // 8c: invokevirtual java/io/InputStream.close ()V
      // 8f: aload 7
      // 91: areturn
      // 92: astore 7
      // 94: iload 3
      // 95: ifne a8
      // 98: aload 6
      // 9a: lload 0
      // 9b: lconst_0
      // 9c: lcmp
      // 9d: iflt a5
      // a0: ifnull b4
      // a3: aload 6
      // a5: invokevirtual net/minecraft/class_1011.close ()V
      // a8: goto b4
      // ab: astore 8
      // ad: aload 7
      // af: aload 8
      // b1: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // b4: aload 7
      // b6: athrow
      // b7: astore 6
      // b9: iload 3
      // ba: ifne cd
      // bd: aload 5
      // bf: lload 0
      // c0: lconst_1
      // c1: lcmp
      // c2: ifle ca
      // c5: ifnull d9
      // c8: aload 5
      // ca: invokevirtual java/io/InputStream.close ()V
      // cd: goto d9
      // d0: astore 7
      // d2: aload 6
      // d4: aload 7
      // d6: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // d9: aload 6
      // db: athrow
      // dc: astore 5
      // de: aconst_null
      // df: areturn
      return null;
   }

   static int analyse(@Nullable int[] var0) {
      long var1 = 75929532623725L;
      long var3 = var1 ^ 87027485884340L;
      long var10001 = var1 ^ 124432900297250L;
      int var5 = (int)((var1 ^ 124432900297250L) >>> 32);
      int var6 = (int)((var1 ^ 124432900297250L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      if (var0 != null && var0.length >= 4096) {
         byte var8 = 36;
         float[] var9 = new float[var8];
         float[] var10 = new float[var8];
         float[] var11 = new float[var8];
         float[] var12 = new float[var8];
         float[] var13 = new float[3];

         for (int var14 = 0; var14 < V.length; var14++) {
            int[] var15 = V[var14];
            float var16 = (float)var15[4] / 10.0F;

            for (int var17 = var15[1]; var17 < var15[3]; var17++) {
               for (int var18 = var15[0]; var18 < var15[2]; var18++) {
                  int var19 = var0[var17 * 64 + var18];
                  if (var19 >>> 24 >= 128) {
                     h(var19, var13, var3);
                     float var20 = (float)Math.hypot((double)var13[1], (double)var13[2]);
                     if (!(var20 < 0.035F) && !(var13[0] < 0.2F)) {
                        float var21 = (float)Math.toDegrees(Math.atan2((double)var13[2], (double)var13[1]));
                        if (var21 < 0.0F) {
                           var21 += 360.0F;
                        }

                        float var22 = var16 * Math.min(1.0F, (var20 - 0.035F) / 0.07F) * (var13[0] > 0.97F ? 0.4F : 1.0F);
                        if (S[var14] && var21 > 35.0F && var21 < 85.0F && var20 < 0.13F) {
                           var22 *= 0.15F;
                        }

                        int var23 = Math.min(var8 - 1, (int)(var21 / (360.0F / (float)var8)));
                        var9[var23] += var22;
                        var10[var23] += var13[1] * var22;
                        var11[var23] += var13[2] * var22;
                        var12[var23] += var20 * var22;
                     }
                  }
               }
            }
         }

         int var24 = -1;
         float var25 = 0.0F;
         float var26 = 0.0F;

         for (int var27 = 0; var27 < var8; var27++) {
            var26 += var9[var27];
            float var29 = var9[var27] + 0.6F * (var9[(var27 + 1) % var8] + var9[(var27 + var8 - 1) % var8]);
            if (var29 > var25) {
               var25 = var29;
               var24 = var27;
            }
         }

         if (var24 >= 0 && !(var26 < 6.0F)) {
            float var28 = 0.0F;
            float var30 = 0.0F;
            float var31 = 0.0F;
            float var32 = 0.0F;

            for (int var33 = -1; var33 <= 1; var33++) {
               int var35 = (var24 + var33 + var8) % var8;
               var28 += var10[var35];
               var30 += var11[var35];
               var31 += var12[var35];
               var32 += var9[var35];
            }

            float var34 = (float)Math.atan2((double)(var30 / var32), (double)(var28 / var32));
            float var36 = Math.clamp(var31 / var32 * 0.85F, 0.075F, 0.15F);
            return l(0.8F, var5, var6, var36, var34, (short)var7);
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   static int soften(int var0) {
      long var1 = 49973850782325L;
      long var3 = var1 ^ 43273459592876L;
      long var10001 = var1 ^ 27857218454330L;
      int var5 = (int)((var1 ^ 27857218454330L) >>> 32);
      int var6 = (int)((var1 ^ 27857218454330L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      float[] var8 = new float[3];
      h(var0, var8, var3);
      float var9 = (float)Math.hypot((double)var8[1], (double)var8[2]);
      if (var9 < 0.03F) {
         return var0 | 0xFF000000;
      } else {
         float var10 = (float)Math.atan2((double)var8[2], (double)var8[1]);
         return l(Math.clamp(var8[0], 0.74F, 0.84F), var5, var6, Math.clamp(var9 * 0.8F, 0.08F, 0.16F), var10, (short)var7);
      }
   }

   private static void h(int var0, float[] var1, long var2) {
      long var4 = var2 ^ 85324308889475L;
      short var10001 = 15861;
      long var10002 = 8896125833048135588L ^ var2;
      int var10000 = var0 >>> 16;
      var10001 = 1961;
      var10002 = 7479142217847123452L ^ var2;
      double var6 = H(var4, (double)(var10000 & 0xFF) / 255.0);
      var10001 = 13955;
      var10002 = 3653256191164685523L ^ var2;
      var10000 = var0 >>> 8;
      var10001 = 21360;
      var10002 = 4612475082930468L ^ var2;
      double var8 = H(var4, (double)(var10000 & 0xFF) / 255.0);
      var10001 = 21360;
      var10002 = 4612475082930468L ^ var2;
      double var10 = H(var4, (double)(var0 & 0xFF) / 255.0);
      double var12 = Math.cbrt(0.4122214708 * var6 + 0.5363325363 * var8 + 0.0514459929 * var10);
      double var14 = Math.cbrt(0.2119034982 * var6 + 0.6806995451 * var8 + 0.1073969566 * var10);
      double var16 = Math.cbrt(0.0883024619 * var6 + 0.2817188376 * var8 + 0.6299787005 * var10);
      var1[0] = (float)(0.2104542553 * var12 + 0.793617785 * var14 - 0.0040720468 * var16);
      var1[1] = (float)(1.9779984951 * var12 - 2.428592205 * var14 + 0.4505937099 * var16);
      var1[2] = (float)(0.0259040371 * var12 + 0.7827717662 * var14 - 0.808675766 * var16);
   }

   private static int l(float var0, int var1, int var2, float var3, float var4, short var5) {
      long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var8 = var6 ^ 123889523760591L;
      int var11 = 0;
      byte var10 = 0;

      int var10000;
      while (true) {
         label79:
         if (var11 < a(6951, 8882751576595963113L ^ var6)) {
            double var12 = (double)var3 * Math.cos((double)var4);
            double var14 = (double)var3 * Math.sin((double)var4);
            double var16 = (double)var0 + 0.3963377774 * var12 + 0.2158037573 * var14;
            double var18 = (double)var0 - 0.1055613458 * var12 - 0.0638541728 * var14;
            double var20 = (double)var0 - 0.0894841775 * var12 - 1.291485548 * var14;
            var16 = var16 * var16 * var16;
            var18 = var18 * var18 * var18;
            var20 = var20 * var20 * var20;
            double var22 = 4.0767416621 * var16 - 3.3077115913 * var18 + 0.2309699292 * var20;
            double var24 = -1.2684380046 * var16 + 2.6097574011 * var18 - 0.3413193965 * var20;
            double var26 = -0.0041960863 * var16 - 0.7034186147 * var18 + 1.707614701 * var20;
            double var33;
            var10000 = (var33 = var22 - -1.0E-4) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
            int var10001 = var10;
            if (var1 >= 0) {
               if (var10 != 0) {
                  break;
               }

               var10001 = var10;
            }

            label76: {
               label87: {
                  label74: {
                     label73:
                     if (var10001 == 0) {
                        if (var10000 >= 0) {
                           double var34;
                           var10000 = (var34 = var22 - 1.0001) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
                           if (var10 != 0) {
                              break label73;
                           }

                           if (var10000 <= 0) {
                              double var35;
                              var10000 = (var35 = var24 - -1.0E-4) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                              if (var10 != 0) {
                                 break label73;
                              }

                              if (var10000 >= 0) {
                                 double var36;
                                 var10000 = (var36 = var24 - 1.0001) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
                                 if (var10 != 0) {
                                    break label73;
                                 }

                                 if (var10000 <= 0) {
                                    double var37;
                                    var10000 = (var37 = var26 - -1.0E-4) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                                    var10001 = var10;
                                    if (var1 < 0) {
                                       break label74;
                                    }

                                    if (var10 != 0) {
                                       break label73;
                                    }

                                    if (var10000 >= 0) {
                                       double var38;
                                       var10000 = (var38 = var26 - 1.0001) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                                       if (var10 != 0) {
                                          return var10000;
                                       }

                                       if (var10000 <= 0) {
                                          break label87;
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        var10000 = var11;
                     }

                     var10001 = var10;
                  }

                  if (var5 <= 0) {
                     if (var10001 != 0) {
                        return var10000;
                     }

                     var10001 = 6972;
                     if (var1 <= 0) {
                        break label76;
                     }

                     var10001 = a(6972, 1285891927093517564L ^ var6);
                  }

                  if (var10000 != var10001) {
                     var3 *= 0.9F;
                     var11++;
                     if (var10 == 0) {
                        continue;
                     }
                     break label79;
                  }
               }

               var10000 = a(7506, 4644251423190620822L ^ var6)
                  | z(var22, var8) << a(230, 6340370873664210730L ^ var6)
                  | z(var24, var8) << a(30417, 475719327489028382L ^ var6);
               var10001 = z(var26, var8);
            }

            var10000 |= var10001;
            return var10000;
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   private static double H(long var0, double var2) {
      boolean var4 = false;
      double var10000 = var2;
      double var10001 = 0.04045;
      if (var0 > 1L) {
         if (var2 <= 0.04045) {
            return var2 / 12.92;
         }

         var10000 = var2 + 0.055;
         var10001 = 1.055;
      }

      return Math.pow(var10000 / var10001, 2.4);
   }

   private static int z(double var0, long var2) {
      double var9;
      label18: {
         double var5 = Math.clamp(var0, 0.0, 1.0);
         boolean var4 = false;
         var9 = var5;
         if (!var4) {
            double var10001 = 0.0031308;
            if (var2 > 0L) {
               if (var5 <= 0.0031308) {
                  var9 = var5 * 12.92;
                  break label18;
               }

               var9 = 1.055;
               var10001 = Math.pow(var5, 0.4166666666666667);
            }

            var9 *= var10001;
         }

         var9 -= 0.055;
      }

      double var7 = var9;
      return (int)Math.round(Math.clamp(var7, 0.0, 1.0) * 255.0);
   }

   static void release() {
      long var0 = 66817827464989L;
      N.shutdown();

      try {
         if (!N.awaitTermination(5L, TimeUnit.SECONDS)) {
            N.shutdownNow();
            int var4 = 1021166370 + (char)-10964;
            int var5 = 1021166370 + (char)-16246;
            int var6 = (int)var0;
            throw new IllegalStateException("Halo skin worker did not stop");
         }
      } catch (InterruptedException var3) {
         N.shutdownNow();
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Halo skin worker interrupted");
      }

      w.clear();
   }
   static {
      long var13 = 35018876131992L;
      String[] var11 = new String[4];
      int var9 = 0;
      String var8 = "¸N\u0088bjb\u0010720\u001b÷W\u0005¼\u008cÌ@n[»âd9§\u0014{âê\u001c/²zý4\u0091ÛIKÿ4\u000e²:\u0000k[±\u009bÙ§¼\u0017l'\u0098 \u009f";
      int var10 = "¸N\u0088bjb\u0010720\u001b÷W\u0005¼\u008cÌ@n[»âd9§\u0014{âê\u001c/²zý4\u0091ÛIKÿ4\u000e²:\u0000k[±\u009bÙ§¼\u0017l'\u0098 \u009f".length();
      char var7 = 29;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var35 = var22;
               int _vf_len_1 = var10003;
               char[] var46;
               int var10004;
               if (var10003 <= 1) {
                  var46 = var22;
                  var10004 = var12;
               } else {
                  var35 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var46 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var46[var10004] = (char)(var46[var10004] ^ switch (var12 % 7) {
                     case 0 -> 109;
                     case 1 -> 127;
                     case 2 -> 31;
                     case 3 -> 102;
                     case 4 -> 89;
                     case 5 -> 19;
                     default -> 57;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var46 = var35;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var46 = var35;
                     var10004 = var12;
                  }
               }
            }

            String var53 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var53;
                  if ((var17 += var7) >= var10) {
                     b = var11;
                     c = new String[4];
                     long[] var4 = new long[11];
                     int var1 = 0;
                     String var2 = "\u000eGBX\u000eÂR\u009a\u0001]©ÄÙ\u001eÙõfq6£ÜNùA\u009eæÇò\u008aÌs\u00069\r8îïÆ7\u009a\u000bü\n¸ê{ãBóÐXØ\b\\\u007f<£QûFõbV%Ú¡\u009b\u0088ú¤ÿ&";
                     int var3 = "\u000eGBX\u000eÂR\u009a\u0001]©ÄÙ\u001eÙõfq6£ÜNùA\u009eæÇò\u008aÌs\u00069\r8îïÆ7\u009a\u000bü\n¸ê{ãBóÐXØ\b\\\u007f<£QûFõbV%Ú¡\u009b\u0088ú¤ÿ&"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var41 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var54 = -1;

                        while (true) {
                           long var57 = var41 ^ var13;
                           switch (var54) {
                              case 0:
                                 var19[var29] = var57;
                                 if (var0 >= var3) {
                                    d = var4;
                                    e = new Integer[11];
                                    w = new ConcurrentHashMap<>();
                                    V = new int[][]{
                                       {8, 0, 16, 8, 15},
                                       {0, 8, 8, 12, 10},
                                       {16, 8, 24, 12, 10},
                                       {24, 8, 32, 16, 12},
                                       {8, 8, 16, 10, 8},
                                       {32, 0, 64, 16, 16},
                                       {20, 20, 28, 32, 12},
                                       {20, 36, 28, 48, 12},
                                       {44, 20, 48, 32, 6},
                                       {44, 36, 48, 48, 6},
                                       {36, 52, 40, 64, 6},
                                       {52, 52, 56, 64, 6},
                                       {4, 20, 8, 32, 5},
                                       {4, 36, 8, 48, 5},
                                       {20, 52, 24, 64, 5},
                                       {4, 52, 8, 64, 5}
                                    };
                                    S = new boolean[]{
                                       false, false, false, false, true, false, false, false, true, false, true, false, false, false, false, false
                                    };
                                    int var20 = 2007730260 + (char)-8844;
                                    var29 = 2007730260 + (char)-16641;
                                    int var43 = (int)var13;
                                    N = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy halo skin colour");
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var57;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "S\u001e\u0016\u00872j\u0092Á9U(Ù\u0081Räí";
                                 var3 = "S\u001e\u0016\u00872j\u0092Á9U(Ù\u0081Räí".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var41 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var53;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "gÓsÑ\u000fGà¬ÇÆ:\u0001u¦QwÂ1'¨T©\u009dóR M_\u0088A¥ø\u00175\u0090<8hÖ{ërÆå£\u0092))\u0015óë\u008fÁ\u000e£i";
                  var10 = "gÓsÑ\u000fGà¬ÇÆ:\u0001u¦QwÂ1'¨T©\u009dóR M_\u0088A¥ø\u00175\u0090<8hÖ{ërÆå£\u0092))\u0015óë\u008fÁ\u000e£i".length();
                  var7 = ' ';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 32595) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 11;
            case 1 -> 150;
            case 2 -> 169;
            case 3 -> 121;
            case 4 -> 17;
            case 5 -> 230;
            case 6 -> 215;
            case 7 -> 183;
            case 8 -> 32;
            case 9 -> 155;
            case 10 -> 114;
            case 11 -> 101;
            case 12 -> 178;
            case 13 -> 148;
            case 14 -> 122;
            case 15 -> 202;
            case 16 -> 105;
            case 17 -> 66;
            case 18 -> 43;
            case 19 -> 50;
            case 20 -> 154;
            case 21 -> 116;
            case 22 -> 4;
            case 23 -> 217;
            case 24 -> 167;
            case 25 -> 55;
            case 26 -> 74;
            case 27 -> 194;
            case 28 -> 252;
            case 29 -> 18;
            case 30 -> 91;
            case 31 -> 193;
            case 32 -> 92;
            case 33 -> 234;
            case 34 -> 14;
            case 35 -> 83;
            case 36 -> 232;
            case 37 -> 255;
            case 38 -> 138;
            case 39 -> 37;
            case 40 -> 125;
            case 41 -> 238;
            case 42 -> 149;
            case 43 -> 162;
            case 44 -> 130;
            case 45 -> 71;
            case 46 -> 89;
            case 47 -> 224;
            case 48 -> 218;
            case 49 -> 28;
            case 50 -> 137;
            case 51 -> 201;
            case 52 -> 227;
            case 53 -> 69;
            case 54 -> 135;
            case 55 -> 85;
            case 56 -> 146;
            case 57 -> 186;
            case 58 -> 82;
            case 59 -> 60;
            case 60 -> 188;
            case 61 -> 2;
            case 62 -> 49;
            case 63 -> 246;
            case 64 -> 203;
            case 65 -> 235;
            case 66 -> 158;
            case 67 -> 127;
            case 68 -> 141;
            case 69 -> 233;
            case 70 -> 111;
            case 71 -> 205;
            case 72 -> 22;
            case 73 -> 210;
            case 74 -> 165;
            case 75 -> 112;
            case 76 -> 172;
            case 77 -> 145;
            case 78 -> 185;
            case 79 -> 139;
            case 80 -> 6;
            case 81 -> 136;
            case 82 -> 106;
            case 83 -> 126;
            case 84 -> 56;
            case 85 -> 153;
            case 86 -> 103;
            case 87 -> 182;
            case 88 -> 195;
            case 89 -> 57;
            case 90 -> 73;
            case 91 -> 54;
            case 92 -> 3;
            case 93 -> 237;
            case 94 -> 245;
            case 95 -> 187;
            case 96 -> 163;
            case 97 -> 52;
            case 98 -> 142;
            case 99 -> 157;
            case 100 -> 7;
            case 101 -> 173;
            case 102 -> 214;
            case 103 -> 25;
            case 104 -> 33;
            case 105 -> 160;
            case 106 -> 93;
            case 107 -> 16;
            case 108 -> 190;
            case 109 -> 239;
            case 110 -> 47;
            case 111 -> 175;
            case 112 -> 36;
            case 113 -> 68;
            case 114 -> 244;
            case 115 -> 156;
            case 116 -> 140;
            case 117 -> 248;
            case 118 -> 225;
            case 119 -> 226;
            case 120 -> 191;
            case 121 -> 180;
            case 122 -> 220;
            case 123 -> 1;
            case 124 -> 115;
            case 125 -> 62;
            case 126 -> 223;
            case 127 -> 107;
            case 128 -> 231;
            case 129 -> 108;
            case 130 -> 236;
            case 131 -> 70;
            case 132 -> 240;
            case 133 -> 228;
            case 134 -> 63;
            case 135 -> 40;
            case 136 -> 241;
            case 137 -> 164;
            case 138 -> 96;
            case 139 -> 100;
            case 140 -> 113;
            case 141 -> 132;
            case 142 -> 151;
            case 143 -> 10;
            case 144 -> 13;
            case 145 -> 213;
            case 146 -> 253;
            case 147 -> 53;
            case 148 -> 24;
            case 149 -> 206;
            case 150 -> 247;
            case 151 -> 94;
            case 152 -> 44;
            case 153 -> 197;
            case 154 -> 77;
            case 155 -> 134;
            case 156 -> 42;
            case 157 -> 19;
            case 158 -> 21;
            case 159 -> 41;
            case 160 -> 35;
            case 161 -> 59;
            case 162 -> 199;
            case 163 -> 159;
            case 164 -> 86;
            case 165 -> 124;
            case 166 -> 88;
            case 167 -> 120;
            case 168 -> 196;
            case 169 -> 8;
            case 170 -> 78;
            case 171 -> 0;
            case 172 -> 23;
            case 173 -> 30;
            case 174 -> 72;
            case 175 -> 45;
            case 176 -> 143;
            case 177 -> 29;
            case 178 -> 64;
            case 179 -> 177;
            case 180 -> 31;
            case 181 -> 254;
            case 182 -> 208;
            case 183 -> 184;
            case 184 -> 243;
            case 185 -> 133;
            case 186 -> 79;
            case 187 -> 110;
            case 188 -> 84;
            case 189 -> 171;
            case 190 -> 179;
            case 191 -> 12;
            case 192 -> 189;
            case 193 -> 98;
            case 194 -> 174;
            case 195 -> 147;
            case 196 -> 229;
            case 197 -> 144;
            case 198 -> 181;
            case 199 -> 170;
            case 200 -> 168;
            case 201 -> 76;
            case 202 -> 104;
            case 203 -> 39;
            case 204 -> 48;
            case 205 -> 61;
            case 206 -> 249;
            case 207 -> 219;
            case 208 -> 58;
            case 209 -> 51;
            case 210 -> 216;
            case 211 -> 75;
            case 212 -> 27;
            case 213 -> 20;
            case 214 -> 198;
            case 215 -> 65;
            case 216 -> 251;
            case 217 -> 250;
            case 218 -> 34;
            case 219 -> 161;
            case 220 -> 90;
            case 221 -> 87;
            case 222 -> 209;
            case 223 -> 211;
            case 224 -> 26;
            case 225 -> 97;
            case 226 -> 166;
            case 227 -> 80;
            case 228 -> 131;
            case 229 -> 46;
            case 230 -> 221;
            case 231 -> 5;
            case 232 -> 123;
            case 233 -> 176;
            case 234 -> 67;
            case 235 -> 99;
            case 236 -> 242;
            case 237 -> 212;
            case 238 -> 129;
            case 239 -> 9;
            case 240 -> 117;
            case 241 -> 119;
            case 242 -> 38;
            case 243 -> 192;
            case 244 -> 207;
            case 245 -> 118;
            case 246 -> 200;
            case 247 -> 15;
            case 248 -> 222;
            case 249 -> 204;
            case 250 -> 95;
            case 251 -> 152;
            case 252 -> 109;
            case 253 -> 128;
            case 254 -> 102;
            default -> 81;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32393;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
