package dev.purxiy.features.fire;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.fabric.mixin.SpriteAnimationStateAccessor;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.Objects;
import net.minecraft.class_1011;
import net.minecraft.class_1058;
import net.minecraft.class_1088;
import net.minecraft.class_12253;
import net.minecraft.class_310;
import net.minecraft.class_4722;
import net.minecraft.class_4725;
import net.minecraft.class_4730;
import net.minecraft.class_7764;
import net.minecraft.class_7764.class_12298;

public final class FireDrawFailures2 {
   private static final class_4730[] x;
   private static final double N = Math.PI * 2;
   private static final float Y = -0.11F;
   private static final float L = 1.1F;
   private static final class_1058[] j;
   private static int y;
   private static final class_1058[] K;
   private static int n;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private FireDrawFailures2() {
   }

   public static boolean active() {
      return y != 0;
   }

   static void update() {
      long var0 = 34814606371377L;
      long var2 = var0 ^ 137181319789924L;
      long var4 = var0 ^ 15421875720480L;
      long var10001 = var0 ^ 62480049058739L;
      int var6 = (int)((var0 ^ 62480049058739L) >>> 48);
      int var7 = (int)((var0 ^ 62480049058739L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      LowFireModule var13 = dev.purxiy.features.fire.FireDrawFailures.ak;
      class_310 var14 = class_310.method_1551();
      boolean var15 = var13.enabled() && var13.s.enabled();
      FireCustom var16 = dev.purxiy.features.fire.FireCustom.resolve(var13.R.get(), var13.c.argb());
      float var17 = var13.G.floatValue();
      int var18 = var15 ? Objects.hash(var16.F, var16.c, var16.g, Float.floatToIntBits(var17)) | 1 : 0;
      class_1058[] var19 = new class_1058[x.length];

      for (int var20 = 0; var20 < x.length; var20++) {
         var19[var20] = var14.method_72703().method_73030(x[var20]);
      }

      if (!Arrays.equals((Object[])var19, (Object[])j)) {
         y = 0;
      }

      if (var18 != y && (var18 != n || !Arrays.equals((Object[])var19, (Object[])K))) {
         try {
            if (var15) {
               float[] var26 = FireISO885912.ramp(FireISO885912.colours(var16));
               int[] var27 = W(var26, 0.0F, 1.0F, var4);
               int[] var28 = W(var26, -0.11F, 1.1F, var4);

               for (int var29 = 0; var29 < x.length; var29++) {
                  class_1058 var30 = var19[var29];
                  int[] var33 = var29 < 2 ? var27 : var28;
                  int var9 = var29 + 1;
                  int[] var11 = var33;
                  class_1058 var12 = var30;
                  a((short)var6, var7, var12, var11, var8, var17, var9);
               }
            } else {
               for (class_1058 var23 : var19) {
                  o(var2, var23);
               }
            }

            y = var18;
            System.arraycopy(var19, 0, j, 0, x.length);
         } catch (Throwable var24) {
            int var31 = 398583870 - 30255;
            dev.purxiy.features.fire.FireDrawFailures.metric("draw_failures");
            n = var18;
            System.arraycopy(var19, 0, K, 0, x.length);
            int var32 = -398583870 - -28956;
            RenderBridge.LOGGER.error("Purxiy could not rewrite the fire on the ground", var24);
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(short var0, int var1, class_1058 var2, int[] var3, int var4, float var5, int var6) {
      int var46 = 0;
      long var7 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      long var10001 = var7 ^ 26244625054530L;
      int var9 = (int)((var7 ^ 26244625054530L) >>> 32);
      int var10 = (int)((var7 ^ 26244625054530L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      int var12 = (int)((var7 ^ 134304852708148L) >>> 48);
      long var13 = (var7 ^ 134304852708148L) << 16 >>> 16;
      long var15 = var7 ^ 95979187263465L;
      class_7764 var18 = var2.method_45851();
      dev.purxiy.loader.fabric.bridge.MixinListener_A var19 = (dev.purxiy.loader.fabric.bridge.MixinListener_A)var18;
      boolean var17 = false;
      int var20 = var19.purxiy$images().length;
      int var21 = var18.method_45807();
      int var22 = var18.method_45815();
      CommandEncoder var23 = RenderSystem.getDevice().createCommandEncoder();
      class_12298 var24 = var19.purxiy$animation();
      class_12298 var10000 = var24;
      if (!var17) {
         if (var24 == null) {
            class_1011[] var40 = Y(var18, O(var21, var22, 0, 1, var5, var15, var6, var3), var20);

            try {
               j((char)var12, var23, var2, var40, var13);
            } finally {
               K(var9, (char)var10, (short)var11, var40);
            }

            return;
         }

         var10000 = var24;
      }

      Int2ObjectMap var25 = ((SpriteAnimationStateAccessor)(Object)var10000).purxiy$frames();
      int var26 = var25.keySet().intStream().min().orElse(0);
      ObjectIterator var27 = var25.int2ObjectEntrySet().iterator();

      while (var27.hasNext()) {
         Entry var28 = (Entry)var27.next();
         class_1011[] var29 = Y(var18, O(var21, var22, var28.getIntKey(), var25.size(), var5, var15, var6, var3), var20);
         boolean var35 = false /* VF: Semaphore variable */;

         label175: {
            try {
               var35 = true;
               GpuTexture var30 = ((GpuTextureView)var28.getValue()).texture();

               label167:
               while (true) {

                  do {
                     int var31 = 0;

                     while (var31 < var29.length) {
                        if (var29[var31] != null) {
                           var23.writeToTexture(var30, var29[var31], var31, 0, 0, 0, var29[var31].method_4307(), var29[var31].method_4323(), 0, 0);
                        }
                        if (var0 < 0) {
                           break;
                        }

                        var31++;
                        if (var17) {
                           break;
                        }
                     }
                  } while (var1 < 0);

                  var46 = var28.getIntKey();
                  if (var4 < 0) {
                     var35 = false;
                     break label175;
                  }

                  if (var46 == var26) {
                     j((char)var12, var23, var2, var29, var13);
                     var35 = false;
                  } else {
                     var35 = false;
                  }
                  break;
               }
            } finally {
               if (var35) {
                  K(var9, (char)var10, (short)var11, var29);
               }
            }

            var46 = var9;
         }

         K(var46, (char)var10, (short)var11, var29);
         if (var17) {
            break;
         }
      }
   }

   private static void o(long var0, class_1058 var2) {
      int var3 = (int)((var0 ^ 68380442576355L) >>> 48);
      long var4 = (var0 ^ 68380442576355L) << 16 >>> 16;
      class_7764 var10 = var2.method_45851();
      dev.purxiy.loader.fabric.bridge.MixinListener_A var11 = (dev.purxiy.loader.fabric.bridge.MixinListener_A)var10;
      class_1011[] var12 = var11.purxiy$images();
      int var13 = var10.method_45807();
      int var14 = var10.method_45815();
      byte var9 = 0;
      int var15 = Math.max(1, var12[0].method_4307() / var13);
      CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
      class_12298 var17 = var11.purxiy$animation();
      if (var9 == 0) {
         CommandEncoder var25;
         label57: {
            label58: {
               class_12298 var10000 = var17;
               if (var0 > 0L) {
                  if (var17 == null) {
                     break label58;
                  }

                  var10000 = var17;
               }

               ObjectIterator var18 = ((SpriteAnimationStateAccessor)(Object)var10000).purxiy$frames().int2ObjectEntrySet().iterator();

               while (var18.hasNext()) {
                  Entry var19 = (Entry)var18.next();
                  byte var24 = var9;
                  int var20 = var19.getIntKey();
                  int var21 = var20 % var15 * var13;
                  int var22 = var20 / var15 * var14;
                  if (var0 > 0L) {
                     if (var9 != 0) {
                        return;
                     }

                     var24 = 0;
                  }

                  int var23 = var24;

                  while (var23 < var12.length) {
                     var25 = var16;
                     if (var9 != 0) {
                        break label57;
                     }

                     var16.writeToTexture(
                        ((GpuTextureView)var19.getValue()).texture(),
                        var12[var23],
                        var23,
                        0,
                        0,
                        0,
                        var13 >> var23,
                        var14 >> var23,
                        var21 >> var23,
                        var22 >> var23
                     );
                     var23++;
                     if (var9 != 0) {
                        break;
                     }
                  }

                  if (var0 <= 1L) {
                     return;
                  }

                  if (var9 != 0) {
                     break;
                  }
               }
            }

            if (var0 <= 1L) {
               return;
            }

            var25 = var16;
         }

         CommandEncoder var8 = var25;
         j((char)var3, var8, var2, var12, var4);
      }
   }

   private static void j(char param0, CommandEncoder param1, class_1058 param2, class_1011[] param3, long param4) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 0
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: lload 4
      // 007: bipush 16
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: lstore 6
      // 010: bipush 0
      // 011: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 014: invokevirtual net/minecraft/class_310.method_1531 ()Lnet/minecraft/class_1060;
      // 017: aload 2
      // 018: invokevirtual net/minecraft/class_1058.method_45852 ()Lnet/minecraft/class_2960;
      // 01b: invokevirtual net/minecraft/class_1060.method_4619 (Lnet/minecraft/class_2960;)Lnet/minecraft/class_1044;
      // 01e: invokevirtual net/minecraft/class_1044.method_68004 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 021: astore 9
      // 023: aload 2
      // 024: invokevirtual net/minecraft/class_1058.method_45851 ()Lnet/minecraft/class_7764;
      // 027: astore 10
      // 029: aload 10
      // 02b: invokevirtual net/minecraft/class_7764.method_45807 ()I
      // 02e: istore 11
      // 030: aload 10
      // 032: invokevirtual net/minecraft/class_7764.method_45815 ()I
      // 035: istore 12
      // 037: aload 2
      // 038: invokevirtual net/minecraft/class_1058.method_4594 ()F
      // 03b: aload 9
      // 03d: bipush 0
      // 03e: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getWidth (I)I
      // 041: i2f
      // 042: fmul
      // 043: invokestatic java/lang/Math.round (F)I
      // 046: aload 2
      // 047: invokevirtual net/minecraft/class_1058.method_35806 ()I
      // 04a: isub
      // 04b: istore 13
      // 04d: aload 3
      // 04e: arraylength
      // 04f: aload 9
      // 051: invokevirtual com/mojang/blaze3d/textures/GpuTexture.getMipLevels ()I
      // 054: invokestatic java/lang/Math.min (II)I
      // 057: istore 14
      // 059: istore 8
      // 05b: bipush 0
      // 05c: istore 15
      // 05e: iload 15
      // 060: iload 14
      // 062: if_icmpge 17d
      // 065: bipush 1
      // 066: iload 11
      // 068: iload 15
      // 06a: ishr
      // 06b: invokestatic java/lang/Math.max (II)I
      // 06e: istore 16
      // 070: bipush 1
      // 071: iload 12
      // 073: iload 15
      // 075: ishr
      // 076: invokestatic java/lang/Math.max (II)I
      // 079: istore 17
      // 07b: iload 13
      // 07d: iload 15
      // 07f: ishr
      // 080: istore 18
      // 082: iload 11
      // 084: bipush 2
      // 085: iload 13
      // 087: imul
      // 088: iadd
      // 089: iload 15
      // 08b: ishr
      // 08c: istore 19
      // 08e: iload 12
      // 090: bipush 2
      // 091: iload 13
      // 093: imul
      // 094: iadd
      // 095: iload 15
      // 097: ishr
      // 098: istore 20
      // 09a: iload 19
      // 09c: iload 8
      // 09e: ifne 0a6
      // 0a1: ifle 17d
      // 0a4: iload 20
      // 0a6: ifgt 0ae
      // 0a9: iload 8
      // 0ab: ifeq 17d
      // 0ae: new net/minecraft/class_1011
      // 0b1: dup
      // 0b2: iload 19
      // 0b4: iload 20
      // 0b6: bipush 0
      // 0b7: invokespecial net/minecraft/class_1011.<init> (IIZ)V
      // 0ba: astore 21
      // 0bc: bipush 0
      // 0bd: istore 22
      // 0bf: iload 22
      // 0c1: iload 20
      // 0c3: if_icmpge 12f
      // 0c6: iload 22
      // 0c8: iload 8
      // 0ca: ifne 060
      // 0cd: iload 18
      // 0cf: isub
      // 0d0: lload 4
      // 0d2: lconst_0
      // 0d3: lcmp
      // 0d4: iflt 09c
      // 0d7: i2l
      // 0d8: bipush 0
      // 0d9: iload 17
      // 0db: bipush 1
      // 0dc: isub
      // 0dd: invokestatic java/lang/Math.clamp (JII)I
      // 0e0: istore 23
      // 0e2: bipush 0
      // 0e3: istore 24
      // 0e5: iload 24
      // 0e7: iload 19
      // 0e9: if_icmpge 120
      // 0ec: iload 8
      // 0ee: lload 4
      // 0f0: lconst_1
      // 0f1: lcmp
      // 0f2: ifle 12c
      // 0f5: ifne 12a
      // 0f8: aload 21
      // 0fa: iload 24
      // 0fc: iload 22
      // 0fe: aload 3
      // 0ff: iload 15
      // 101: aaload
      // 102: iload 24
      // 104: iload 18
      // 106: isub
      // 107: i2l
      // 108: bipush 0
      // 109: iload 16
      // 10b: bipush 1
      // 10c: isub
      // 10d: invokestatic java/lang/Math.clamp (JII)I
      // 110: iload 23
      // 112: invokevirtual net/minecraft/class_1011.method_61940 (II)I
      // 115: invokevirtual net/minecraft/class_1011.method_61941 (III)V
      // 118: iload 8
      // 11a: iinc 24 1
      // 11d: ifeq 0e5
      // 120: lload 4
      // 122: lconst_1
      // 123: lcmp
      // 124: iflt 12a
      // 127: iinc 22 1
      // 12a: iload 8
      // 12c: ifeq 0bf
      // 12f: aload 1
      // 130: aload 9
      // 132: aload 21
      // 134: iload 15
      // 136: bipush 0
      // 137: aload 2
      // 138: invokevirtual net/minecraft/class_1058.method_35806 ()I
      // 13b: iload 15
      // 13d: ishr
      // 13e: aload 2
      // 13f: invokevirtual net/minecraft/class_1058.method_35807 ()I
      // 142: iload 15
      // 144: ishr
      // 145: iload 19
      // 147: iload 20
      // 149: bipush 0
      // 14a: bipush 0
      // 14b: invokeinterface com/mojang/blaze3d/systems/CommandEncoder.writeToTexture (Lcom/mojang/blaze3d/textures/GpuTexture;Lnet/minecraft/class_1011;IIIIIIII)V 11
      // 150: lload 4
      // 152: lconst_0
      // 153: lcmp
      // 154: iflt 181
      // 157: aload 21
      // 159: invokevirtual net/minecraft/class_1011.close ()V
      // 15c: goto 175
      // 15f: astore 22
      // 161: aload 21
      // 163: invokevirtual net/minecraft/class_1011.close ()V
      // 166: goto 172
      // 169: astore 23
      // 16b: aload 22
      // 16d: aload 23
      // 16f: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 172: aload 22
      // 174: athrow
      // 175: iinc 15 1
      // 178: iload 8
      // 17a: ifeq 05e
      // 17d: iload 0
      // 17e: iflt 065
      // 181: return
   }

   private static class_1011[] Y(class_7764 var0, class_1011 var1, int var2) {
      if (var0 == null || var1 == null) {
         return new class_1011[0];
      }
      return class_4725.method_24102(var0.method_45816(), new class_1011[]{var1}, Math.max(0, var2 - 1), class_12253.field_64076, 0.0F);
   }

   private static void K(int var0, char var1, short var2, class_1011[] var3) {
      class_1011[] var7 = var3;
      int var8 = var3.length;
      boolean var6 = false;
      int var9 = 0;

      while (var9 < var8) {
         class_1011 var10 = var7[var9];
         var10.close();
         var9++;
         if (var6) {
            break;
         }
      }
   }

   private static class_1011 O(int param0, int param1, int param2, int param3, float param4, long param5, int param7, int[] param8) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: new net/minecraft/class_1011
      // 004: dup
      // 005: iload 0
      // 006: iload 1
      // 007: bipush 1
      // 008: invokespecial net/minecraft/class_1011.<init> (IIZ)V
      // 00b: astore 10
      // 00d: iload 0
      // 00e: i2f
      // 00f: ldc_w 16.0
      // 012: fdiv
      // 013: fstore 11
      // 015: iload 2
      // 016: i2d
      // 017: iload 3
      // 018: i2d
      // 019: ddiv
      // 01a: dstore 12
      // 01c: ldc_w 2.5
      // 01f: fload 11
      // 021: fmul
      // 022: fload 4
      // 024: iload 1
      // 025: i2f
      // 026: fmul
      // 027: invokestatic java/lang/Math.max (FF)F
      // 02a: fstore 14
      // 02c: iload 0
      // 02d: i2f
      // 02e: ldc_w 3.0
      // 031: fdiv
      // 032: fstore 15
      // 034: iload 0
      // 035: iload 1
      // 036: imul
      // 037: newarray 6
      // 039: astore 16
      // 03b: istore 9
      // 03d: aload 16
      // 03f: ldc_w -1.0
      // 042: invokestatic java/util/Arrays.fill ([FF)V
      // 045: bipush 0
      // 046: istore 17
      // 048: iload 17
      // 04a: bipush 3
      // 04b: if_icmpge 212
      // 04e: iload 17
      // 050: iload 7
      // 052: bipush 1
      // 053: invokestatic dev/purxiy/features/fire/b.hash (III)F
      // 056: fstore 18
      // 058: iload 9
      // 05a: iload 17
      // 05c: iload 7
      // 05e: bipush 2
      // 05f: invokestatic dev/purxiy/features/fire/b.hash (III)F
      // 062: fstore 19
      // 064: iload 17
      // 066: lload 5
      // 068: lconst_0
      // 069: lcmp
      // 06a: iflt 226
      // 06d: iload 7
      // 06f: bipush 3
      // 070: invokestatic dev/purxiy/features/fire/b.hash (III)F
      // 073: fstore 20
      // 075: iload 17
      // 077: i2f
      // 078: ldc_w 0.5
      // 07b: fadd
      // 07c: fload 15
      // 07e: fmul
      // 07f: fload 18
      // 081: ldc_w 0.5
      // 084: fsub
      // 085: fload 15
      // 087: fmul
      // 088: ldc_w 0.35
      // 08b: fmul
      // 08c: fadd
      // 08d: fstore 21
      // 08f: bipush 1
      // 090: iload 17
      // 092: iload 7
      // 094: iadd
      // 095: bipush 2
      // 096: irem
      // 097: iadd
      // 098: istore 22
      // 09a: ifne 21c
      // 09d: fload 14
      // 09f: ldc_w 0.68
      // 0a2: ldc_w 0.14
      // 0a5: fload 20
      // 0a7: fmul
      // 0a8: fadd
      // 0a9: ldc_w 0.18
      // 0ac: ldc2_w 6.283185307179586
      // 0af: dload 12
      // 0b1: iload 22
      // 0b3: i2d
      // 0b4: dmul
      // 0b5: fload 19
      // 0b7: f2d
      // 0b8: dadd
      // 0b9: dmul
      // 0ba: invokestatic java/lang/Math.sin (D)D
      // 0bd: d2f
      // 0be: fmul
      // 0bf: fadd
      // 0c0: ldc_w 0.06
      // 0c3: ldc2_w 6.283185307179586
      // 0c6: dload 12
      // 0c8: ldc2_w 3.0
      // 0cb: dmul
      // 0cc: fload 18
      // 0ce: f2d
      // 0cf: dadd
      // 0d0: dmul
      // 0d1: invokestatic java/lang/Math.sin (D)D
      // 0d4: d2f
      // 0d5: fmul
      // 0d6: fadd
      // 0d7: fmul
      // 0d8: fstore 23
      // 0da: fload 15
      // 0dc: ldc_w 0.56
      // 0df: ldc_w 0.12
      // 0e2: fload 19
      // 0e4: fmul
      // 0e5: fadd
      // 0e6: fmul
      // 0e7: fstore 24
      // 0e9: ldc2_w 6.283185307179586
      // 0ec: dload 12
      // 0ee: iload 22
      // 0f0: i2d
      // 0f1: dmul
      // 0f2: fload 18
      // 0f4: f2d
      // 0f5: dadd
      // 0f6: dmul
      // 0f7: invokestatic java/lang/Math.sin (D)D
      // 0fa: d2f
      // 0fb: ldc 1.1
      // 0fd: fmul
      // 0fe: fload 11
      // 100: fmul
      // 101: fstore 25
      // 103: bipush 0
      // 104: istore 26
      // 106: iload 26
      // 108: iload 1
      // 109: if_icmpge 203
      // 10c: iload 1
      // 10d: bipush 1
      // 10e: isub
      // 10f: iload 26
      // 111: isub
      // 112: i2f
      // 113: ldc_w 0.5
      // 116: fadd
      // 117: fstore 27
      // 119: fload 27
      // 11b: fload 23
      // 11d: fdiv
      // 11e: iload 9
      // 120: ifne 233
      // 123: fstore 28
      // 125: fload 28
      // 127: iload 9
      // 129: ifne 153
      // 12c: fconst_1
      // 12d: lload 5
      // 12f: lconst_1
      // 130: lcmp
      // 131: iflt 152
      // 134: fcmpl
      // 135: iflt 144
      // 138: iload 9
      // 13a: lload 5
      // 13c: lconst_0
      // 13d: lcmp
      // 13e: ifle 200
      // 141: ifeq 1f4
      // 144: fload 24
      // 146: fconst_1
      // 147: fload 28
      // 149: fsub
      // 14a: f2d
      // 14b: ldc2_w 0.75
      // 14e: invokestatic java/lang/Math.pow (DD)D
      // 151: d2f
      // 152: fmul
      // 153: fstore 29
      // 155: fload 21
      // 157: fload 25
      // 159: fload 28
      // 15b: fmul
      // 15c: fload 28
      // 15e: fmul
      // 15f: fadd
      // 160: fstore 30
      // 162: bipush 0
      // 163: istore 31
      // 165: iload 31
      // 167: iload 0
      // 168: if_icmpge 1f4
      // 16b: iload 0
      // 16c: iload 9
      // 16e: ifne 108
      // 171: ineg
      // 172: lload 5
      // 174: lconst_1
      // 175: lcmp
      // 176: iflt 112
      // 179: istore 32
      // 17b: iload 32
      // 17d: iload 0
      // 17e: if_icmpgt 1e5
      // 181: fload 29
      // 183: iload 31
      // 185: i2f
      // 186: ldc_w 0.5
      // 189: fadd
      // 18a: iload 32
      // 18c: i2f
      // 18d: fadd
      // 18e: fload 30
      // 190: fsub
      // 191: invokestatic java/lang/Math.abs (F)F
      // 194: fsub
      // 195: fstore 33
      // 197: iload 9
      // 199: lload 5
      // 19b: lconst_0
      // 19c: lcmp
      // 19d: ifle 1e2
      // 1a0: ifne 1e0
      // 1a3: fload 33
      // 1a5: iload 9
      // 1a7: ifne 233
      // 1aa: fconst_0
      // 1ab: fcmpl
      // 1ac: lload 5
      // 1ae: lconst_0
      // 1af: lcmp
      // 1b0: ifle 1de
      // 1b3: ifle 1da
      // 1b6: iload 26
      // 1b8: iload 0
      // 1b9: imul
      // 1ba: iload 31
      // 1bc: iadd
      // 1bd: istore 34
      // 1bf: aload 16
      // 1c1: iload 34
      // 1c3: aload 16
      // 1c5: iload 34
      // 1c7: faload
      // 1c8: fload 33
      // 1ca: fload 23
      // 1cc: fload 27
      // 1ce: fsub
      // 1cf: ldc_w 0.7
      // 1d2: fmul
      // 1d3: invokestatic java/lang/Math.min (FF)F
      // 1d6: invokestatic java/lang/Math.max (FF)F
      // 1d9: fastore
      // 1da: iload 32
      // 1dc: iload 0
      // 1dd: iadd
      // 1de: istore 32
      // 1e0: iload 9
      // 1e2: ifeq 17b
      // 1e5: lload 5
      // 1e7: lconst_1
      // 1e8: lcmp
      // 1e9: iflt 235
      // 1ec: iinc 31 1
      // 1ef: iload 9
      // 1f1: ifeq 165
      // 1f4: iinc 26 1
      // 1f7: lload 5
      // 1f9: lconst_0
      // 1fa: lcmp
      // 1fb: iflt 20d
      // 1fe: iload 9
      // 200: ifeq 106
      // 203: iinc 17 1
      // 206: lload 5
      // 208: lconst_0
      // 209: lcmp
      // 20a: iflt 10c
      // 20d: iload 9
      // 20f: ifeq 048
      // 212: lload 5
      // 214: lconst_1
      // 215: lcmp
      // 216: ifle 21c
      // 219: bipush 0
      // 21a: istore 17
      // 21c: iload 17
      // 21e: lload 5
      // 220: lconst_1
      // 221: lcmp
      // 222: iflt 337
      // 225: iload 1
      // 226: if_icmpge 327
      // 229: iload 1
      // 22a: bipush 1
      // 22b: isub
      // 22c: iload 17
      // 22e: isub
      // 22f: i2f
      // 230: fload 11
      // 232: fdiv
      // 233: fstore 18
      // 235: iload 9
      // 237: lload 5
      // 239: lconst_1
      // 23a: lcmp
      // 23b: iflt 33a
      // 23e: ifne 339
      // 241: bipush 0
      // 242: istore 19
      // 244: iload 19
      // 246: iload 0
      // 247: if_icmpge 318
      // 24a: aload 16
      // 24c: iload 17
      // 24e: iload 0
      // 24f: imul
      // 250: iload 19
      // 252: iadd
      // 253: faload
      // 254: fstore 20
      // 256: iload 9
      // 258: lload 5
      // 25a: lconst_1
      // 25b: lcmp
      // 25c: iflt 2b0
      // 25f: ifne 2aa
      // 262: iload 9
      // 264: lload 5
      // 266: lconst_1
      // 267: lcmp
      // 268: iflt 324
      // 26b: ifne 322
      // 26e: fload 20
      // 270: lload 5
      // 272: lconst_1
      // 273: lcmp
      // 274: iflt 28a
      // 277: fconst_0
      // 278: fcmpg
      // 279: ifge 288
      // 27c: iload 9
      // 27e: lload 5
      // 280: lconst_1
      // 281: lcmp
      // 282: iflt 315
      // 285: ifeq 310
      // 288: fload 20
      // 28a: iload 9
      // 28c: lload 5
      // 28e: lconst_0
      // 28f: lcmp
      // 290: ifle 2c5
      // 293: ifne 2c3
      // 296: fload 11
      // 298: fdiv
      // 299: fconst_0
      // 29a: ldc_w 0.7
      // 29d: fload 18
      // 29f: ldc_w 0.5
      // 2a2: fmul
      // 2a3: fsub
      // 2a4: invokestatic java/lang/Math.max (FF)F
      // 2a7: fadd
      // 2a8: fstore 20
      // 2aa: fload 20
      // 2ac: ldc_w 0.9
      // 2af: fcmpg
      // 2b0: lload 5
      // 2b2: lconst_0
      // 2b3: lcmp
      // 2b4: ifle 2be
      // 2b7: ifge 2c1
      // 2ba: aload 8
      // 2bc: bipush 0
      // 2bd: iaload
      // 2be: goto 2f6
      // 2c1: fload 20
      // 2c3: iload 9
      // 2c5: ifne 2df
      // 2c8: ldc_w 1.9
      // 2cb: fcmpg
      // 2cc: lload 5
      // 2ce: lconst_0
      // 2cf: lcmp
      // 2d0: ifle 2da
      // 2d3: ifge 2dd
      // 2d6: aload 8
      // 2d8: bipush 1
      // 2d9: iaload
      // 2da: goto 2f6
      // 2dd: fload 20
      // 2df: ldc_w 3.1
      // 2e2: fcmpg
      // 2e3: iload 9
      // 2e5: ifne 2ef
      // 2e8: ifge 2f2
      // 2eb: aload 8
      // 2ed: bipush 2
      // 2ee: iaload
      // 2ef: goto 2f6
      // 2f2: aload 8
      // 2f4: bipush 3
      // 2f5: iaload
      // 2f6: istore 21
      // 2f8: aload 10
      // 2fa: iload 19
      // 2fc: iload 17
      // 2fe: sipush 13935
      // 301: ldc2_w 7252522918930585247
      // 304: lload 5
      // 306: lxor
      // 307: invokestatic dev/purxiy/features/fire/y.a (IJ)I
      // 30a: iload 21
      // 30c: ior
      // 30d: invokevirtual net/minecraft/class_1011.method_61941 (III)V
      // 310: iinc 19 1
      // 313: iload 9
      // 315: ifeq 244
      // 318: lload 5
      // 31a: lconst_1
      // 31b: lcmp
      // 31c: ifle 322
      // 31f: iinc 17 1
      // 322: iload 9
      // 324: ifeq 21c
      // 327: bipush 1
      // 328: fload 11
      // 32a: invokestatic java/lang/Math.round (F)I
      // 32d: invokestatic java/lang/Math.max (II)I
      // 330: lload 5
      // 332: lconst_1
      // 333: lcmp
      // 334: ifle 21e
      // 337: istore 17
      // 339: bipush 0
      // 33a: istore 18
      // 33c: iload 18
      // 33e: bipush 2
      // 33f: if_icmpge 4c3
      // 342: dload 12
      // 344: bipush 1
      // 345: iload 18
      // 347: iadd
      // 348: i2d
      // 349: dmul
      // 34a: iload 18
      // 34c: iload 7
      // 34e: sipush 21902
      // 351: ldc2_w 4653895598284469626
      // 354: lload 5
      // 356: lxor
      // 357: invokestatic dev/purxiy/features/fire/y.a (IJ)I
      // 35a: invokestatic dev/purxiy/features/fire/b.hash (III)F
      // 35d: f2d
      // 35e: dadd
      // 35f: invokestatic dev/purxiy/features/fire/b.frac (D)D
      // 362: dstore 19
      // 364: dload 19
      // 366: iload 9
      // 368: ifne 384
      // 36b: ldc2_w 0.35
      // 36e: lload 5
      // 370: lconst_1
      // 371: lcmp
      // 372: ifle 383
      // 375: dcmpl
      // 376: iflt 37e
      // 379: iload 9
      // 37b: ifeq 4b4
      // 37e: dload 19
      // 380: ldc2_w 0.35
      // 383: ddiv
      // 384: dstore 21
      // 386: iload 18
      // 388: i2f
      // 389: ldc_w 0.5
      // 38c: fadd
      // 38d: fload 15
      // 38f: fmul
      // 390: ldc_w 1.5
      // 393: fmul
      // 394: iload 18
      // 396: iload 7
      // 398: sipush 17689
      // 39b: ldc2_w 1968865173827380714
      // 39e: lload 5
      // 3a0: lxor
      // 3a1: invokestatic dev/purxiy/features/fire/y.a (IJ)I
      // 3a4: invokestatic dev/purxiy/features/fire/b.hash (III)F
      // 3a7: fload 15
      // 3a9: fmul
      // 3aa: fadd
      // 3ab: f2i
      // 3ac: iload 0
      // 3ad: invokestatic java/lang/Math.floorMod (II)I
      // 3b0: istore 23
      // 3b2: sipush 5548
      // 3b5: iload 1
      // 3b6: bipush 1
      // 3b7: isub
      // 3b8: i2d
      // 3b9: fload 14
      // 3bb: f2d
      // 3bc: ldc2_w 0.9
      // 3bf: dmul
      // 3c0: dload 21
      // 3c2: fload 14
      // 3c4: f2d
      // 3c5: dmul
      // 3c6: ldc2_w 0.8
      // 3c9: dmul
      // 3ca: dadd
      // 3cb: dsub
      // 3cc: invokestatic java/lang/Math.round (D)J
      // 3cf: l2i
      // 3d0: istore 24
      // 3d2: ldc2_w 1650580706608723293
      // 3d5: lload 5
      // 3d7: lxor
      // 3d8: invokestatic dev/purxiy/features/fire/y.a (IJ)I
      // 3db: dload 21
      // 3dd: ldc2_w 0.5
      // 3e0: dcmpg
      // 3e1: iload 9
      // 3e3: ifne 3ed
      // 3e6: ifge 3f0
      // 3e9: aload 8
      // 3eb: bipush 2
      // 3ec: iaload
      // 3ed: goto 3f4
      // 3f0: aload 8
      // 3f2: bipush 1
      // 3f3: iaload
      // 3f4: ior
      // 3f5: istore 25
      // 3f7: bipush 0
      // 3f8: istore 26
      // 3fa: iload 26
      // 3fc: iload 17
      // 3fe: if_icmpge 4b4
      // 401: iload 9
      // 403: lload 5
      // 405: lconst_1
      // 406: lcmp
      // 407: iflt 4c0
      // 40a: ifne 4be
      // 40d: bipush 0
      // 40e: istore 27
      // 410: iload 27
      // 412: iload 17
      // 414: if_icmpge 4a5
      // 417: iload 23
      // 419: iload 27
      // 41b: iadd
      // 41c: lload 5
      // 41e: lconst_0
      // 41f: lcmp
      // 420: iflt 4b1
      // 423: istore 28
      // 425: iload 9
      // 427: ifne 4af
      // 42a: iload 24
      // 42c: iload 26
      // 42e: isub
      // 42f: istore 29
      // 431: iload 9
      // 433: lload 5
      // 435: lconst_0
      // 436: lcmp
      // 437: ifle 4a2
      // 43a: ifne 4a0
      // 43d: iload 28
      // 43f: lload 5
      // 441: lconst_1
      // 442: lcmp
      // 443: ifle 44c
      // 446: iload 0
      // 447: if_icmpge 49d
      // 44a: iload 29
      // 44c: iload 9
      // 44e: lload 5
      // 450: lconst_1
      // 451: lcmp
      // 452: iflt 45f
      // 455: ifne 45d
      // 458: iflt 49d
      // 45b: iload 29
      // 45d: iload 9
      // 45f: lload 5
      // 461: lconst_1
      // 462: lcmp
      // 463: ifle 46a
      // 466: ifne 48f
      // 469: iload 1
      // 46a: if_icmpge 49d
      // 46d: aload 10
      // 46f: iload 28
      // 471: iload 9
      // 473: lload 5
      // 475: lconst_1
      // 476: lcmp
      // 477: iflt 498
      // 47a: ifne 496
      // 47d: iload 29
      // 47f: invokevirtual net/minecraft/class_1011.method_61940 (II)I
      // 482: sipush 23640
      // 485: ldc2_w 7202066065096735918
      // 488: lload 5
      // 48a: lxor
      // 48b: invokestatic dev/purxiy/features/fire/y.a (IJ)I
      // 48e: iushr
      // 48f: ifne 49d
      // 492: aload 10
      // 494: iload 28
      // 496: iload 29
      // 498: iload 25
      // 49a: invokevirtual net/minecraft/class_1011.method_61941 (III)V
      // 49d: iinc 27 1
      // 4a0: iload 9
      // 4a2: ifeq 410
      // 4a5: lload 5
      // 4a7: lconst_0
      // 4a8: lcmp
      // 4a9: iflt 4af
      // 4ac: iinc 26 1
      // 4af: iload 9
      // 4b1: ifeq 3fa
      // 4b4: lload 5
      // 4b6: lconst_0
      // 4b7: lcmp
      // 4b8: iflt 4be
      // 4bb: iinc 18 1
      // 4be: iload 9
      // 4c0: ifeq 33c
      // 4c3: aload 10
      // 4c5: areturn
      return null;
   }

   private static int[] W(float[] var0, float var1, float var2, long var3) {
      int[] var6 = new int[4];
      boolean var5 = false;
      int var7 = 0;

      while (var7 < 4) {
         int var8;
         label25: {
            int var12;
            var12 = FireISO885912.channel(var0[var7 * 3]);
            int var10001 = 16686;
            long var10002 = 5053785571096040614L ^ var3;
            var12 <<= 16;
            var10001 = FireISO885912.channel(var0[var7 * 3 + 1]);
            short var16 = 30575;
            long var10003 = 9112072545277780704L ^ var3;
            var8 = var12 | var10001 << 8 | FireISO885912.channel(var0[var7 * 3 + 2]);
            float var18;
            var12 = (var18 = var1 - 0.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
            label24:
            if (!var5) {
               if (var12 == 0) {
                  float var19;
                  var12 = (var19 = var2 - 1.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
                  if (var5) {
                     break label24;
                  }

                  if (var12 == 0) {
                     break label25;
                  }
               }

               var12 = var8;
            }

            float[] var9 = MixinHelper_R.rgbToHsv(var12);
            float var10 = var9[0] + var1;
            var12 = MixinHelper_R.hsvToRgb(var10 - (float)Math.floor((double)var10), Math.min(1.0F, var9[1] * var2), var9[2]);
            short var15 = 26444;
            var10002 = 6708677848572539585L ^ var3;
            var8 = var12 & 16777215;
         }

         var6[var7] = var8;
         var7++;
         if (var5) {
            break;
         }
      }

      return var6;
   }

   static void release() {
      long var0 = 16113136816005L;
      long var2 = var0 ^ 120715594488016L;

      for (class_1058 var7 : j) {
         if (var7 != null) {
            o(var2, var7);
         }
      }

      Arrays.fill(j, null);
      Arrays.fill(K, null);
      y = 0;
      n = 0;
   }
   static {
      long var13 = 80113555601378L;
      String[] var11 = new String[4];
      int var9 = 0;
      String var8 = "Qÿ\u009fÊÎ#W\u0097\u0017ÿ\u000fn+\u000bN¼\u009d\u0007\u0018â\u0085´MÉ/";
      int var10 = "Qÿ\u009fÊÎ#W\u0097\u0017ÿ\u000fn+\u000bN¼\u009d\u0007\u0018â\u0085´MÉ/".length();
      char var7 = '\r';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var34 = var22;
               int _vf_len_1 = var10003;
               char[] var44;
               int var10004;
               if (var10003 <= 1) {
                  var44 = var22;
                  var10004 = var12;
               } else {
                  var34 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var44 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                     case 0 -> 112;
                     case 1 -> 18;
                     case 2 -> 50;
                     case 3 -> 60;
                     case 4 -> 105;
                     case 5 -> 2;
                     default -> 118;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var44 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var44 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var51 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var51;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[4];
                     long[] var4 = new long[8];
                     int var1 = 0;
                     String var2 = "J\u0080\u00839\u0001ÀLÔ\u0096<{í\u0007zo\u00169\u00048\u0011\u001cØ\u009ck\b\u001e\u0019ÓË{\u0018E;öQ\u0085\u001f\u0088®\u001b^>\u0092¸\t9\fô";
                     int var3 = "J\u0080\u00839\u0001ÀLÔ\u0096<{í\u0007zo\u00169\u00048\u0011\u001cØ\u009ck\b\u001e\u0019ÓË{\u0018E;öQ\u0085\u001f\u0088®\u001b^>\u0092¸\t9\fô"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var40 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var55 = var40 ^ var13;
                           switch (var52) {
                              case 0:
                                 var19[var29] = var55;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[8];
                                    class_4730[] var20 = new class_4730[]{class_1088.field_5397, class_1088.field_5370, null, null};
                                    int var56 = -469361670 + -((char)-30994);
                                    int var58 = -469361670 + -((char)-32467);
                                    int var60 = (int)var13;
                                    var20[2] = class_4722.field_56356.method_67274("soul_fire_0");
                                    int var57 = -469361670 + -((char)-30996);
                                    var58 = 469361670 + (char)-31035;
                                    var60 = (int)var13;
                                    var20[3] = class_4722.field_56356.method_67274("soul_fire_1");
                                    x = var20;
                                    j = new class_1058[x.length];
                                    K = new class_1058[x.length];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var55;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ÀÆ\u009dô/\u001aÁÍ\u001dÃ÷É>º\u0085?";
                                 var3 = "ÀÆ\u009dô/\u001aÁÍ\u001dÃ÷É>º\u0085?".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var40 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var51;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u001f|÷R\u0084Á¯=báÜ¬ßH\u0080\u0002\u008e¶¿\u0018\u0017Ãvej>\u0084\u0003å\u0013ÍÄ·\u0001\u000bZ\u001f Ñ¤úa9\u0014R\u0010Ú\u000bãc(ü®\u009dS[\u00974u";
                  var10 = "\u001f|÷R\u0084Á¯=báÜ¬ßH\u0080\u0002\u008e¶¿\u0018\u0017Ãvej>\u0084\u0003å\u0013ÍÄ·\u0001\u000bZ\u001f Ñ¤úa9\u0014R\u0010Ú\u000bãc(ü®\u009dS[\u00974u"
                     .length();
                  var7 = '/';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
