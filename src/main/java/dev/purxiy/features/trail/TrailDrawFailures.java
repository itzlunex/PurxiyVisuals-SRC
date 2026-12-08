package dev.purxiy.features.trail;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.OptionalLong;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class TrailDrawFailures {
   private static final double B = 48.0;
   private static final int G;
   private static final int p;
   private static final float z = 1.1F;
   private static final Int2ObjectMap<TrailISO88591> O;
   private static final TrailISO885912 I;
   private static final TrailISO885912.Inner_f y;
   private static final TrailPipeline.n w;
   private static final double[] m;
   @Nullable
   private static TrailPipeline.Inner_i i;
   @Nullable
   private static class_638 l;
   @Nullable
   private static TrailStyle d;
   @Nullable
   private static String j;
   private static final List<class_1297> g;
   private static final int[] f;
   private static double P;
   private static float k;
   private static long D;
   private static boolean K;
   private static final Matrix4f Z;
   private static final Matrix4f n;
   private static double Y;
   private static double x;
   private static double M;
   private static float t;
   @Nullable
   private static GpuBufferSlice R;
   private static boolean H;
   private static boolean r;
   private static double V;
   private static double h;
   private static double U;
   private static double a;
   private static boolean S;
   private static boolean N;
   @Nullable
   private static GpuQuery C;
   private static double Q;
   private static int c;
   private static int b;
   static TrailModule F;
   private static ModuleContext e;
   private static int q;
   private static int X;
   public static boolean o;
   private static final String[] s;
   private static final String[] u;
   private static final long[] v;
   private static final Integer[] A;

   private TrailDrawFailures() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      K = F.enabled();
      if (K) {
         Z.set(var2).mul(var1);
         Z.invert(n);
         var1.positiveX(new org.joml.Vector3f(1.0F, 0.0F, 0.0F));
         var1.positiveY(w.e);
         class_243 var4 = var0.method_71156();
         Y = var4.field_1352;
         x = var4.field_1351;
         M = var4.field_1350;
         class_276 var5 = class_310.method_1551().method_1522();
         t = var2.m11() * (float)var5.field_1481 * 0.5F;
         R = var3;
      }
   }

   public static void render(float var0) {
      long var1 = 130254391437036L;
      long var3 = var1 ^ 35528769979033L;
      long var5 = var1 ^ 92669788020098L;
      boolean var7 = K;
      K = false;
      class_310 var8 = class_310.method_1551();
      class_638 var9 = var8.field_1687;
      if (var9 != l) {
         l = var9;
         clear();
      }

      TrailModule var10 = F;
      if (var7 && var9 != null) {
         TrailStyle var11 = var10.trailStyle();
         if (var11 != d) {
            d = var11;
            clear();
         }

         long var12 = System.nanoTime();
         float var14 = D == 0L ? 0.0F : Math.min((float)(var12 - D) / 1.0E9F, 0.1F);
         D = var12;
         if (var8.method_1493()) {
            var14 = 0.0F;
         }

         P += (double)var14;
         k += var14;

         try {
            b(var8, var5, var9, var0, var11, var14);
            J(var8, var3, var11);
         } catch (Throwable var17) {
            metric("draw_failures");
            String var16 = var17.toString();
            if (!var16.equals(j)) {
               j = var16;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy trail failed", var17);
            }
         }
      } else {
         if (!O.isEmpty()) {
            clear();
         }

         D = 0L;
      }
   }

   public static void clear() {
      O.clear();
   }

   private static void b(class_310 param0, long param1, class_638 param3, float param4, TrailStyle param5, float param6) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:150 from source 147_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: lload 1
      // 001: dup2
      // 002: ldc2_w 80124448901265
      // 005: lxor
      // 006: dup2
      // 007: bipush 48
      // 009: lushr
      // 00a: l2i
      // 00b: istore 7
      // 00d: dup2
      // 00e: bipush 16
      // 010: lshl
      // 011: bipush 48
      // 013: lushr
      // 014: l2i
      // 015: istore 8
      // 017: dup2
      // 018: bipush 32
      // 01a: lshl
      // 01b: bipush 32
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 9
      // 021: pop2
      // 022: dup2
      // 023: ldc2_w 51544421584599
      // 026: lxor
      // 027: lstore 10
      // 029: dup2
      // 02a: ldc2_w 129537978738328
      // 02d: lxor
      // 02e: dup2
      // 02f: bipush 32
      // 031: lushr
      // 032: l2i
      // 033: istore 12
      // 035: dup2
      // 036: bipush 32
      // 038: lshl
      // 039: bipush 48
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 13
      // 03f: dup2
      // 040: bipush 48
      // 042: lshl
      // 043: bipush 48
      // 045: lushr
      // 046: l2i
      // 047: istore 14
      // 049: pop2
      // 04a: dup2
      // 04b: ldc2_w 18783359705129
      // 04e: lxor
      // 04f: dup2
      // 050: bipush 32
      // 052: lushr
      // 053: l2i
      // 054: istore 15
      // 056: dup2
      // 057: bipush 32
      // 059: lshl
      // 05a: bipush 48
      // 05c: lushr
      // 05d: l2i
      // 05e: istore 16
      // 060: dup2
      // 061: bipush 48
      // 063: lshl
      // 064: bipush 48
      // 066: lushr
      // 067: l2i
      // 068: istore 17
      // 06a: pop2
      // 06b: pop2
      // 06c: getstatic dev/purxiy/features/trail/a.F Ldev/purxiy/features/trail/TrailModule;
      // 06f: astore 21
      // 071: bipush 0
      // 072: aload 21
      // 074: getfield dev/purxiy/features/trail/TrailModule.B Ldev/purxiy/d/d/e;
      // 077: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 07a: fstore 22
      // 07c: istore 20
      // 07e: aload 21
      // 080: getfield dev/purxiy/features/trail/TrailModule.t Ldev/purxiy/d/d/e;
      // 083: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 086: fstore 23
      // 088: aload 21
      // 08a: getstatic dev/purxiy/features/trail/a.f [I
      // 08d: invokestatic dev/purxiy/features/trail/a.palette (Ldev/purxiy/features/trail/TrailModule;[I)[I
      // 090: astore 24
      // 092: getstatic dev/purxiy/features/trail/a.O Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 095: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 09a: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 09f: astore 25
      // 0a1: aload 25
      // 0a3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a8: ifeq 0c2
      // 0ab: aload 25
      // 0ad: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b2: checkcast dev/purxiy/features/trail/c
      // 0b5: astore 26
      // 0b7: iload 20
      // 0b9: aload 26
      // 0bb: bipush 0
      // 0bc: putfield dev/purxiy/features/trail/c.T Z
      // 0bf: ifeq 0a1
      // 0c2: aload 0
      // 0c3: lload 1
      // 0c4: lconst_1
      // 0c5: lcmp
      // 0c6: ifle 0b2
      // 0c9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0cc: astore 25
      // 0ce: aload 25
      // 0d0: iload 20
      // 0d2: ifne 11c
      // 0d5: ifnull 11a
      // 0d8: aload 25
      // 0da: iload 20
      // 0dc: ifne 11c
      // 0df: aload 25
      // 0e1: astore 18
      // 0e3: astore 19
      // 0e5: iload 7
      // 0e7: lload 1
      // 0e8: lconst_0
      // 0e9: lcmp
      // 0ea: iflt 102
      // 0ed: i2s
      // 0ee: iload 8
      // 0f0: i2c
      // 0f1: iload 9
      // 0f3: aload 19
      // 0f5: aload 18
      // 0f7: invokestatic dev/purxiy/features/trail/a.u (SCILnet/minecraft/class_746;Lnet/minecraft/class_1297;)Z
      // 0fa: ifeq 11a
      // 0fd: aload 25
      // 0ff: invokevirtual net/minecraft/class_746.method_5628 ()I
      // 102: aload 25
      // 104: fload 4
      // 106: iload 15
      // 108: aload 5
      // 10a: fload 6
      // 10c: aload 24
      // 10e: fload 23
      // 110: iload 16
      // 112: fload 22
      // 114: iload 17
      // 116: i2c
      // 117: invokestatic dev/purxiy/features/trail/a.w (ILnet/minecraft/class_1297;FILdev/purxiy/features/trail/TrailStyle;F[IFIFC)V
      // 11a: aload 25
      // 11c: ifnull 24b
      // 11f: aload 21
      // 121: getfield dev/purxiy/features/trail/TrailModule.k Ldev/purxiy/d/d/q;
      // 124: invokevirtual dev/purxiy/d/d/q.enabled ()Z
      // 127: iload 20
      // 129: lload 1
      // 12a: lconst_0
      // 12b: lcmp
      // 12c: iflt 138
      // 12f: ifne 136
      // 132: ifne 144
      // 135: bipush 0
      // 136: iload 20
      // 138: lload 1
      // 139: lconst_1
      // 13a: lcmp
      // 13b: iflt 24e
      // 13e: ifne 24c
      // 141: ifeq 24b
      // 144: getstatic dev/purxiy/features/trail/a.g Ljava/util/List;
      // 147: astore 26
      // 149: lload 1
      // 14a: lconst_0
      // 14b: lcmp
      // 14c: ifle 15b
      // 14f: aload 26
      // 151: iload 20
      // 153: ifne 162
      // 156: invokeinterface java/util/List.clear ()V 1
      // 15b: goto 15e
      // 15e: aload 3
      // 15f: invokevirtual net/minecraft/class_638.method_18456 ()Ljava/util/List;
      // 162: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 167: astore 27
      // 169: aload 27
      // 16b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 170: ifeq 1b1
      // 173: aload 27
      // 175: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 17a: checkcast net/minecraft/class_742
      // 17d: astore 28
      // 17f: iload 20
      // 181: ifne 1e1
      // 184: aload 28
      // 186: aload 25
      // 188: if_acmpeq 1ac
      // 18b: iload 7
      // 18d: i2s
      // 18e: iload 8
      // 190: i2c
      // 191: iload 9
      // 193: aload 25
      // 195: aload 28
      // 197: invokestatic dev/purxiy/features/trail/a.u (SCILnet/minecraft/class_746;Lnet/minecraft/class_1297;)Z
      // 19a: iload 20
      // 19c: ifne 1ab
      // 19f: ifeq 1ac
      // 1a2: aload 26
      // 1a4: aload 28
      // 1a6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ab: pop
      // 1ac: iload 20
      // 1ae: ifeq 169
      // 1b1: aload 26
      // 1b3: invokeinterface java/util/List.size ()I 1
      // 1b8: iload 20
      // 1ba: lload 1
      // 1bb: lconst_0
      // 1bc: lcmp
      // 1bd: ifle 1d0
      // 1c0: ifne 1e2
      // 1c3: sipush 9854
      // 1c6: ldc2_w 7615915651920102079
      // 1c9: lload 1
      // 1ca: lxor
      // 1cb: pop2
      // 1cc: pop
      // 1cd: ldc_w 16
      // 1d0: if_icmple 1e1
      // 1d3: aload 26
      // 1d5: aload 25
      // 1d7: invokedynamic compare (Lnet/minecraft/class_746;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, dev/purxiy/features/trail/a.F (Lnet/minecraft/class_746;Lnet/minecraft/class_1297;Lnet/minecraft/class_1297;)I, (Lnet/minecraft/class_1297;Lnet/minecraft/class_1297;)I ]
      // 1dc: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 1e1: bipush 0
      // 1e2: istore 27
      // 1e4: iload 27
      // 1e6: aload 26
      // 1e8: invokeinterface java/util/List.size ()I 1
      // 1ed: sipush 9854
      // 1f0: ldc2_w 7615915651920102079
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: pop2
      // 1f6: pop
      // 1f7: ldc_w 16
      // 1fa: invokestatic java/lang/Math.min (II)I
      // 1fd: if_icmpge 23e
      // 200: aload 26
      // 202: lload 1
      // 203: lconst_1
      // 204: lcmp
      // 205: iflt 214
      // 208: iload 20
      // 20a: ifne 246
      // 20d: iload 27
      // 20f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 214: checkcast net/minecraft/class_1297
      // 217: astore 28
      // 219: iload 20
      // 21b: aload 28
      // 21d: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 220: aload 28
      // 222: fload 4
      // 224: iload 15
      // 226: aload 5
      // 228: fload 6
      // 22a: aload 24
      // 22c: fload 23
      // 22e: iload 16
      // 230: fload 22
      // 232: iload 17
      // 234: i2c
      // 235: invokestatic dev/purxiy/features/trail/a.w (ILnet/minecraft/class_1297;FILdev/purxiy/features/trail/TrailStyle;F[IFIFC)V
      // 238: iinc 27 1
      // 23b: ifeq 1e4
      // 23e: lload 1
      // 23f: lconst_1
      // 240: lcmp
      // 241: iflt 24b
      // 244: aload 26
      // 246: invokeinterface java/util/List.clear ()V 1
      // 24b: bipush 0
      // 24c: iload 20
      // 24e: ifne 285
      // 251: ifeq 26d
      // 254: aload 25
      // 256: ifnull 26d
      // 259: aload 5
      // 25b: fload 6
      // 25d: iload 12
      // 25f: aload 24
      // 261: iload 13
      // 263: i2s
      // 264: fload 23
      // 266: iload 14
      // 268: fload 22
      // 26a: invokestatic dev/purxiy/features/trail/a.r (Ldev/purxiy/features/trail/TrailStyle;FI[ISFIF)V
      // 26d: getstatic dev/purxiy/features/trail/a.O Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 270: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 275: lload 10
      // 277: fload 6
      // 279: fload 22
      // 27b: invokedynamic test (JFF)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/purxiy/features/trail/a.H (JFFLdev/purxiy/features/trail/c;)Z, (Ldev/purxiy/features/trail/c;)Z ]
      // 280: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 285: pop
      // 286: return
   }

   private static boolean u(short var0, char var1, int var2, class_746 var3, class_1297 var4) {
      boolean var7 = false;
      if (!var4.method_7325() && !var4.method_5756(var3) && !var4.method_5765()) {
         class_1297 var10000 = var4;
         boolean var10001 = false;
         if (var1 >= 0) {
            if (true) {
               if (!var4.method_5805()) {
                  return false;
               }

               var10000 = var4;
            }

            var10001 = false;
         }

         label53: {
            label52:
            if (!var10001) {
               if (var10000 instanceof class_1309) {
                  var10000 = var4;
                  var10001 = false;
                  if (var1 < 0) {
                     break label53;
                  }

                  if (false) {
                     break label52;
                  }

                  class_1309 var8 = (class_1309)var4;
                  boolean var9 = var8.method_6113();
                  if (var0 < 0) {
                     return var9;
                  }

                  if (var9) {
                     return false;
                  }
               }

               var10000 = var4;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 == var3) {
               return true;
            }

            var10000 = var4;
         }

         return var10000.method_5858(var3) < 2304.0;
      } else {
         return false;
      }
   }

   private static void w(int var0, class_1297 var1, float var2, int var3, TrailStyle var4, float var5, int[] var6, float var7, int var8, float var9, char var10) {
      TrailISO88591 var10000;
      label31: {
         boolean var13 = false;
         TrailISO88591 var14 = (TrailISO88591)O.get(var0);
         if (true) {
            var10000 = var14;
            if (var10 >= 0) {
               if (var14 == null) {
                  var14 = new TrailISO88591(var0);
                  O.put(var0, var14);
               }

               var10000 = var14;
            }

            boolean var10001 = false;
            if (var3 > 0) {
               if (false) {
                  break label31;
               }

               var10001 = true;
            }

            var10000.T = var10001;
            anchor(var1, var2, var4, m);
         }

         if (var4 == TrailStyle.D) {
            m[1] = var14.ground(var1.method_24828(), var1.method_23318(), m[1]);
         }

         var10000 = var14;
      }

      var10000.follow(m[0], m[1], m[2], P, var5, var4, var6, var7, var9);
   }

   static void anchor(class_1297 var0, float var1, TrailStyle var2, double[] var3) {
      class_243 var4 = var0.method_30950(var1);
      double var5 = (double)(var0.method_17682() * MixinListener_Y1.bodyHeight(var0));
      double var7 = var4.field_1351;
      if (var2.atHips()) {
         var7 += var5 * (var5 < 1.0 ? 0.5 : 0.47);
      }

      var3[0] = var4.field_1352;
      var3[1] = var7;
      var3[2] = var4.field_1350;
   }

   private static void r(TrailStyle var0, float var1, int var2, int[] var3, short var4, float var5, int var6, float var7) {
      long var8 = (long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      boolean var10 = false;
      TrailISO88591 var11 = (TrailISO88591)O.get(a(27930, 1654573554406485828L ^ var8));
      if (true) {
         TrailISO88591 var10000 = var11;
         if (var2 > 0) {
            if (var11 == null) {
               var11 = new TrailISO88591(a(20292, 6232505455122861329L ^ var8));
               O.put(a(18960, 7022328887299557453L ^ var8), var11);
            }

            var10000 = var11;
         }

         var10000.T = true;
         a += (double)var1 * 5.6 / 2.6;
      }

      double var12 = Math.max(0.0, Math.sin(a * 2.2)) * 0.9;
      double var14 = V + Math.cos(a) * 2.6;
      double var16 = U + Math.sin(a) * 2.6;
      double var18 = h + (var0 == TrailStyle.D ? 0.0 : var12) + (var0.atHips() ? 0.85 : 0.0);
      var11.follow(var14, var18, var16, P, var1, var0, var3, var5, var7);
   }

   static int[] palette(TrailModule var0, int[] var1) {
      TrailCustom var2 = dev.purxiy.features.trail.TrailCustom.resolve(var0.f.get(), var0.Q.argb());
      var1[0] = var2.y;
      var1[1] = var2.l;
      var1[2] = var2.N;
      return var1;
   }

   private static void J(class_310 var0, long var1, TrailStyle var3) {
      boolean var6 = false;
      if (!O.isEmpty() && R != null && dev.purxiy.features.trail.TrailPipeline.ready(dev.purxiy.features.trail.TrailPipeline.U)) {
         class_276 var7 = var0.method_1522();
         GpuTextureView var8 = var7.method_71639();
         GpuTextureView var9 = var7.method_71640();
         if (var8 != null && var9 != null) {
            TrailModule var10 = F;
            y.O = var3;
            y.T = var10.B.floatValue();
            y.E = var10.t.floatValue();
            y.z = var10.I.floatValue();
            y.X = k;
            y.y = Y;
            if (true) {
               y.x = x;
               y.B = M;
               if (var1 > 1L) {
                  if (i == null) {
                     i = new TrailPipeline.Inner_i("world");
                  }

                  i.reset();
               }
            }

            TrailISO88591 var16 = null;
            label58: {
               label57: {
                  if (var0.field_1724 != null) {
                     if (var0.field_1690.method_31044().method_31034()) {
                        var16 = (TrailISO88591)O.get(var0.field_1724.method_5628());
                        break label57;
                     }
                  }

                  var16 = null;
                  break label58;
               }

               var16 = var16;
            }

            TrailISO88591 var11 = var16;
            ObjectIterator var12 = O.values().iterator();

            while (var12.hasNext()) {
               TrailISO88591 var13 = (TrailISO88591)var12.next();
               y.b = var13 == var11 ? 1.1F : 0.3F;
               I.path(var13.j, P, y, i);
               I.motes(var13.b, y, i);
               if (false) {
                  break;
               }
            }

            if (i.quads() != 0) {
               TrailPipeline.n var14 = w;
               var14.n.set(Z);
               var14.w.set(n);
               var14.V = k;
               var14.r = y.z;
               var14.Z = y.E;
               var14.g = var3;
               var14.B = t;
               var14.m = Math.max(6.0F, (float)var7.field_1481 * 0.011F);
               var14.H = Math.max(30.0F, (float)var7.field_1481 * 0.065F);
               var14.b = 0.7F;
               var14.T = 1.2F;
               palette(var10, var14.K);
               Object var15 = null;
               dev.purxiy.features.trail.TrailPipeline.drawWorld(i, var14, var8, var9, R, (GpuQuery)var15);
               if (var15 != null) {
                  C = (GpuQuery)var15;
               }
            }
         }
      }
   }

   @Nullable
   private static GpuQuery x(CommandEncoder var0, int var1, long var2) {
      boolean var4 = false;
      if (C != null) {
         OptionalLong var5 = C.getValue();
         if (var5.isEmpty()) {
            return null;
         }

         C.close();
         C = null;
         Q = Q + (double)var5.getAsLong() / 1000000.0;
         b += var1;
         int var10000 = ++c;
         long var10002 = 974467330349057971L ^ var2;
         if (var10000 == 240) {
            Logger var6 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var8 = 1957137240 - 20669;
            Object[] var9 = new Object[3];
            var9[0] = String.format(Locale.ROOT, "%.3f", Q / (double)c);
            var9[1] = b / c;
            var9[2] = O.size();
            var6.info("Purxiy trail: {} ms GPU per frame ({} quads, {} trails)", var9);
            Q = 0.0;
            c = 0;
            b = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void G(long var0) {
      boolean var2 = false;
      if (i != null) {
         StringBuilder var3 = new StringBuilder();
         float[] var4 = new float[a(20752, 6897965216399026306L ^ var0)];
         Z.get(var4);
         float[] var5 = var4;
         int var6 = var4.length;
         int var7 = 0;

         while (true) {
            if (var7 < var6) {
               float var8 = var5[var7];
               boolean var10000 = false;
               if (var0 >= 0L) {
                  var3.append(var8).append((char)a(32375, 1983730283786651622L ^ var0));
                  if (false) {
                     break;
                  }

                  var7++;
                  var10000 = false;
               }

               if (!var10000) {
                  continue;
               }
            }

            var3.append((char)a(22447, 8130454011473718833L ^ var0)).append(i.dump());

            try {
               Files.writeString(Path.of(a(655350 + (char)-21300, 655350 + (char)-29643, (int)var0)), var3);
               if (var0 > 0L) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info(a(655350 + (char)-21302, -655350 + -((char)-5625), (int)var0), i.quads());
               }
            } catch (IOException var9) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(655350 + (char)-21296, 655350 + (char)-1488, (int)var0), var9);
            }
            break;
         }
      }
   }

   public static void install(TrailModule var0, ModuleContext var1) {
      F = var0;
      e = var1;
   }

   public static void metric(String var0) {
      if (e != null) {
         e.metric(var0, var0.equals("drawn") ? (double)(++q) : (double)(++X));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         if (i != null) {
            i.dispose();
         }
      } catch (Exception var16) {
         var2++;
      } finally {
         i = null;
      }

      try {
         if (C != null) {
            C.close();
         }
      } catch (Exception var14) {
         var2++;
      } finally {
         C = null;
      }

      clear();
      g.clear();
      l = null;
      d = null;
      R = null;
      K = false;
      F = null;
      e = null;
      D = 0L;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var13 = new String[10];
      int var11 = 0;
      String var10 = "}l:îº\u0005o3\u001a Å\u0012Î\u0086\u0018\b\u0087_[\u00ad\u0085N\u0096\u008cê¾ÁIg!\u0004\u0086l\u001c\u008d\u0016\u008cwP6\u008e\u0098zU¡Q\u0012*xÆÃ>2é²#\u0083\u0005\u001f\u0083þÁ¼ÅvLÜýÔN\u0088\u0084Ý»þsÎ\u0083\u0093\u009a\u008aÔüì\"øía#×\u000e6¯#-àìó?D2ëéÎÙ7êi\u000b\u0003\u0091N<´ns\u0015êüöÆ8\u00925 f$çÁø:ûkühv¸\u0012\u009a\u0082ØPô@°ü\bJ`2O\u0019\u00157nïéÖ\u0091HÚ";
      int var12 = "}l:îº\u0005o3\u001a Å\u0012Î\u0086\u0018\b\u0087_[\u00ad\u0085N\u0096\u008cê¾ÁIg!\u0004\u0086l\u001c\u008d\u0016\u008cwP6\u008e\u0098zU¡Q\u0012*xÆÃ>2é²#\u0083\u0005\u001f\u0083þÁ¼ÅvLÜýÔN\u0088\u0084Ý»þsÎ\u0083\u0093\u009a\u008aÔüì\"øía#×\u000e6¯#-àìó?D2ëéÎÙ7êi\u000b\u0003\u0091N<´ns\u0015êüöÆ8\u00925 f$çÁø:ûkühv¸\u0012\u009a\u0082ØPô@°ü\bJ`2O\u0019\u00157nïéÖ\u0091HÚ"
         .length();
      char var9 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var14 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var14;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 82;
                     case 1 -> 126;
                     case 2 -> 52;
                     case 3 -> 66;
                     case 4 -> 35;
                     case 5 -> 104;
                     default -> 14;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var37;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var37;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     s = var13;
                     u = new String[10];
                     long var0 = 16986850089759L;
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "¤¡ }J\u001b\u008e¤zÆjýÜqS\u0090nÍÕr:ßH³ÅH\fÑ(H©\u00adý½1¾$SâÞïYÖuÌ©\u0095±\rÕ.|?\u0096ºåÕ0´{%1\u0080g";
                     int var5 = "¤¡ }J\u001b\u008e¤zÆjýÜqS\u0090nÍÕr:ßH³ÅH\fÑ(H©\u00adý½1¾$SâÞïYÖuÌ©\u0095±\rÕ.|?\u0096ºåÕ0´{%1\u0080g".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var30 = var3++;
                        long var43 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var43 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var30] = var58;
                                 if (var2 >= var5) {
                                    v = var6;
                                    A = new Integer[10];
                                    short var20 = 17604;
                                    G = 16;
                                    short var21 = 5925;
                                    p = Integer.MIN_VALUE;
                                    O = new Int2ObjectOpenHashMap();
                                    I = new TrailISO885912();
                                    y = new TrailISO885912.Inner_f();
                                    w = new TrailPipeline.n();
                                    m = new double[3];
                                    g = new ArrayList<>();
                                    f = new int[3];
                                    Z = new Matrix4f();
                                    n = new Matrix4f();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0094§êq¼'\u008bÿçï\u0015Á@U\u0013\u0018";
                                 var5 = "\u0094§êq¼'\u008bÿçï\u0015Á@U\u0013\u0018".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var30 = var3++;
                           var43 = ((long)var7[0] & 255L) << 56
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

                  var10 = "8\u0016ð\u0004©_\u008awÏ¡ç/\u0093\u00135\u0095ð\u009cî½ÓÊ\u0093¼ª\u0013\u0011\u008f8\u008dX\u001d+";
                  var12 = "8\u0016ð\u0004©_\u008awÏ¡ç/\u0093\u00135\u0095ð\u009cî½ÓÊ\u0093¼ª\u0013\u0011\u008f8\u008dX\u001d+".length();
                  var9 = '\r';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -29960) & 65535;
      if (u[var3] == null) {
         char[] var4 = s[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 16;
            case 1 -> 8;
            case 2 -> 223;
            case 3 -> 156;
            case 4 -> 137;
            case 5 -> 186;
            case 6 -> 166;
            case 7 -> 30;
            case 8 -> 66;
            case 9 -> 187;
            case 10 -> 108;
            case 11 -> 226;
            case 12 -> 92;
            case 13 -> 69;
            case 14 -> 142;
            case 15 -> 195;
            case 16 -> 138;
            case 17 -> 252;
            case 18 -> 148;
            case 19 -> 91;
            case 20 -> 23;
            case 21 -> 43;
            case 22 -> 101;
            case 23 -> 171;
            case 24 -> 1;
            case 25 -> 233;
            case 26 -> 13;
            case 27 -> 160;
            case 28 -> 225;
            case 29 -> 14;
            case 30 -> 53;
            case 31 -> 189;
            case 32 -> 37;
            case 33 -> 98;
            case 34 -> 35;
            case 35 -> 144;
            case 36 -> 75;
            case 37 -> 34;
            case 38 -> 123;
            case 39 -> 84;
            case 40 -> 196;
            case 41 -> 219;
            case 42 -> 151;
            case 43 -> 94;
            case 44 -> 175;
            case 45 -> 208;
            case 46 -> 182;
            case 47 -> 38;
            case 48 -> 47;
            case 49 -> 251;
            case 50 -> 153;
            case 51 -> 52;
            case 52 -> 162;
            case 53 -> 4;
            case 54 -> 157;
            case 55 -> 62;
            case 56 -> 90;
            case 57 -> 12;
            case 58 -> 110;
            case 59 -> 227;
            case 60 -> 128;
            case 61 -> 74;
            case 62 -> 254;
            case 63 -> 173;
            case 64 -> 234;
            case 65 -> 68;
            case 66 -> 77;
            case 67 -> 192;
            case 68 -> 197;
            case 69 -> 255;
            case 70 -> 185;
            case 71 -> 79;
            case 72 -> 21;
            case 73 -> 228;
            case 74 -> 54;
            case 75 -> 97;
            case 76 -> 158;
            case 77 -> 0;
            case 78 -> 26;
            case 79 -> 9;
            case 80 -> 22;
            case 81 -> 17;
            case 82 -> 139;
            case 83 -> 45;
            case 84 -> 170;
            case 85 -> 199;
            case 86 -> 11;
            case 87 -> 246;
            case 88 -> 220;
            case 89 -> 19;
            case 90 -> 217;
            case 91 -> 57;
            case 92 -> 159;
            case 93 -> 176;
            case 94 -> 42;
            case 95 -> 231;
            case 96 -> 56;
            case 97 -> 145;
            case 98 -> 150;
            case 99 -> 32;
            case 100 -> 7;
            case 101 -> 238;
            case 102 -> 31;
            case 103 -> 93;
            case 104 -> 214;
            case 105 -> 73;
            case 106 -> 41;
            case 107 -> 115;
            case 108 -> 232;
            case 109 -> 116;
            case 110 -> 203;
            case 111 -> 204;
            case 112 -> 163;
            case 113 -> 169;
            case 114 -> 213;
            case 115 -> 212;
            case 116 -> 241;
            case 117 -> 167;
            case 118 -> 78;
            case 119 -> 198;
            case 120 -> 207;
            case 121 -> 183;
            case 122 -> 206;
            case 123 -> 51;
            case 124 -> 127;
            case 125 -> 5;
            case 126 -> 129;
            case 127 -> 209;
            case 128 -> 39;
            case 129 -> 71;
            case 130 -> 240;
            case 131 -> 224;
            case 132 -> 100;
            case 133 -> 125;
            case 134 -> 154;
            case 135 -> 177;
            case 136 -> 95;
            case 137 -> 24;
            case 138 -> 126;
            case 139 -> 83;
            case 140 -> 221;
            case 141 -> 222;
            case 142 -> 174;
            case 143 -> 230;
            case 144 -> 70;
            case 145 -> 33;
            case 146 -> 81;
            case 147 -> 50;
            case 148 -> 250;
            case 149 -> 248;
            case 150 -> 179;
            case 151 -> 191;
            case 152 -> 44;
            case 153 -> 143;
            case 154 -> 205;
            case 155 -> 165;
            case 156 -> 82;
            case 157 -> 244;
            case 158 -> 178;
            case 159 -> 121;
            case 160 -> 188;
            case 161 -> 201;
            case 162 -> 2;
            case 163 -> 194;
            case 164 -> 216;
            case 165 -> 111;
            case 166 -> 132;
            case 167 -> 215;
            case 168 -> 211;
            case 169 -> 242;
            case 170 -> 152;
            case 171 -> 85;
            case 172 -> 63;
            case 173 -> 147;
            case 174 -> 190;
            case 175 -> 46;
            case 176 -> 114;
            case 177 -> 25;
            case 178 -> 40;
            case 179 -> 15;
            case 180 -> 48;
            case 181 -> 80;
            case 182 -> 18;
            case 183 -> 210;
            case 184 -> 140;
            case 185 -> 245;
            case 186 -> 193;
            case 187 -> 99;
            case 188 -> 237;
            case 189 -> 67;
            case 190 -> 141;
            case 191 -> 102;
            case 192 -> 107;
            case 193 -> 122;
            case 194 -> 20;
            case 195 -> 172;
            case 196 -> 235;
            case 197 -> 164;
            case 198 -> 155;
            case 199 -> 135;
            case 200 -> 76;
            case 201 -> 161;
            case 202 -> 113;
            case 203 -> 58;
            case 204 -> 243;
            case 205 -> 59;
            case 206 -> 29;
            case 207 -> 27;
            case 208 -> 6;
            case 209 -> 64;
            case 210 -> 87;
            case 211 -> 88;
            case 212 -> 103;
            case 213 -> 3;
            case 214 -> 49;
            case 215 -> 106;
            case 216 -> 180;
            case 217 -> 124;
            case 218 -> 130;
            case 219 -> 86;
            case 220 -> 146;
            case 221 -> 202;
            case 222 -> 181;
            case 223 -> 168;
            case 224 -> 61;
            case 225 -> 112;
            case 226 -> 136;
            case 227 -> 117;
            case 228 -> 131;
            case 229 -> 65;
            case 230 -> 109;
            case 231 -> 133;
            case 232 -> 134;
            case 233 -> 104;
            case 234 -> 60;
            case 235 -> 229;
            case 236 -> 119;
            case 237 -> 184;
            case 238 -> 105;
            case 239 -> 120;
            case 240 -> 249;
            case 241 -> 218;
            case 242 -> 239;
            case 243 -> 149;
            case 244 -> 10;
            case 245 -> 28;
            case 246 -> 96;
            case 247 -> 236;
            case 248 -> 72;
            case 249 -> 36;
            case 250 -> 253;
            case 251 -> 89;
            case 252 -> 200;
            case 253 -> 118;
            case 254 -> 55;
            default -> 247;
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

         u[var3] = new String(var4).intern();
      }

      return u[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8107;
      if (A[var3] == null) {
         A[var3] = (int)(v[var3] ^ var1);
      }

      return A[var3];
   }
}
