package dev.purxiy.features.auras;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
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

public final class AurasDrawFailures {
   private static final double S = 48.0;
   private static final int b;
   private static final int X;
   private static final float n = 0.3F;
   private static final float j = 0.75F;
   static final float N = 1.4F;
   private static final Int2ObjectMap<AurasISO885912> L;
   private static final AurasISO88591 g;
   private static final AurasISO88591.Inner_e T;
   private static final AurasPipeline.t Y;
   @Nullable
   private static AurasPipeline.g c;
   @Nullable
   private static class_638 J;
   @Nullable
   private static String I;
   private static final List<class_1297> F;
   private static double a;
   private static double q;
   private static long W;
   private static float H;
   @Nullable
   private static AuraStyle v;
   @Nullable
   private static AuraStyle C;
   private static float o;
   private static float Q;
   @Nullable
   private static AuraStyle y;
   private static long i;
   private static boolean m;
   private static boolean d;
   private static final Matrix4f A;
   private static final Matrix4f B;
   private static double l;
   private static double x;
   private static double r;
   private static boolean f;
   private static float w;
   @Nullable
   private static GpuBufferSlice V;
   private static boolean s;
   private static boolean p;
   private static double k;
   private static double M;
   private static double O;
   private static double K;
   private static boolean Z;
   private static boolean R;
   @Nullable
   private static GpuQuery D;
   private static double E;
   private static int h;
   private static int P;
   static AuraModule U;
   private static ModuleContext z;
   private static int G;
   private static int t;
   private static final String[] e;
   private static final String[] u;
   private static final long[] ab;
   private static final Integer[] bb;

   private AurasDrawFailures() {
   }

   static void gather() {
      if (H >= 1.0F) {
         H = 0.0F;
      }
   }

   public static void previewGather() {
      H = 0.0F;
      ObjectIterator var0 = L.values().iterator();

      while (var0.hasNext()) {
         AurasISO885912 var1 = (AurasISO885912)var0.next();
         var1.k = 0.0F;
      }
   }

   public static void pulse() {
      Q = 0.0F;
   }

   static void tryOn(AuraStyle var0) {
      y = var0;
      i = System.nanoTime() + 400000000L;
   }

   private static AuraStyle Z(long var0, AuraModule var2) {
      boolean var3 = false;
      if (y != null && System.nanoTime() < i) {
         return y;
      } else {
         y = null;
         return var2.auraStyle();
      }
   }

   static float pulseAt(float var0) {
      if (!(var0 < 0.0F) && !(var0 >= 1.4F)) {
         return var0 < 0.16F
            ? dev.purxiy.features.auras.AurasISO88591.smooth(var0 / 0.16F)
            : (float)Math.exp((double)(-(var0 - 0.16F) * 3.4F)) * (1.0F - dev.purxiy.features.auras.AurasISO88591.smooth((var0 - 1.0F) / 0.4F));
      } else {
         return 0.0F;
      }
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      d = U.enabled() || H > 0.0F || C != null || m;
      if (d) {
         A.set(var2).mul(var1);
         A.invert(B);
         class_243 var4 = var0.method_71156();
         l = var4.field_1352;
         x = var4.field_1351;
         r = var4.field_1350;
         f = var0.method_19333();
         class_276 var5 = class_310.method_1551().method_1522();
         w = var2.m11() * (float)var5.field_1481 * 0.5F;
         V = var3;
      }
   }

   public static void render(float var0) {
      long var1 = 130384429331071L;
      long var3 = var1 ^ 58952803017768L;
      long var5 = var1 ^ 57497958152595L;
      long var7 = var1 ^ 19599713237855L;
      boolean var13 = d;
      d = false;
      class_310 var14 = class_310.method_1551();
      class_638 var15 = var14.field_1687;
      if (var15 != J) {
         J = var15;
         L.clear();
      }

      if (var13 && var15 != null) {
         long var16 = System.nanoTime();
         float var18 = W == 0L ? 0.0F : Math.min((float)(var16 - W) / 1.0E9F, 0.1F);
         W = var16;
         if (var14.method_1493()) {
            var18 = 0.0F;
         }

         AuraModule var19 = U;
         a += (double)var18;
         q = q + (double)(var18 * var19.O.floatValue());
         if (Q >= 0.0F) {
            Q += var18;
            if (Q >= 1.4F) {
               Q = -1.0F;
            }
         }

         try {
            boolean var20 = var19.enabled();
            AuraStyle var23 = Z(var5, var19);
            if (v != var23) {
               if (v != null && H > 0.0F && (C == null || H >= o)) {
                  C = v;
                  o = H;
               }

               v = var23;
               H = 0.0F;
            }

            H = var20 ? Math.min(1.0F, H + var18 / 1.1F) : Math.max(0.0F, H - var18 / 0.7F);
            if (C != null) {
               o -= var18 / 0.7F;
               if (o <= 0.0F) {
                  C = null;
               }
            }

            boolean var9 = var20 || H > 0.0F;
            a(var14, var3, var15, var0, var18, var9);
            m = Y(var7, var14, var19);
            if (!m && !var20 && H <= 0.0F && C == null) {
               L.clear();
               dev.purxiy.features.auras.AurasPipeline.closeLayer();
            }
         } catch (Throwable var22) {
            metric("draw_failures");
            String var21 = var22.toString();
            if (!var21.equals(I)) {
               I = var21;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy aura failed", var22);
            }
         }
      } else {
         if (m) {
            m = false;
            dev.purxiy.features.auras.AurasPipeline.closeLayer();
         }

         W = 0L;
      }
   }

   private static void a(class_310 param0, long param1, class_638 param3, float param4, float param5, boolean param6) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:153 from source 150_tail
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
      // 002: ldc2_w 78350737566808
      // 005: lxor
      // 006: lstore 7
      // 008: dup2
      // 009: ldc2_w 126121119593835
      // 00c: lxor
      // 00d: lstore 9
      // 00f: dup2
      // 010: ldc2_w 14384056779251
      // 013: lxor
      // 014: lstore 11
      // 016: dup2
      // 017: ldc2_w 97310257380305
      // 01a: lxor
      // 01b: lstore 13
      // 01d: pop2
      // 01e: getstatic dev/purxiy/features/auras/s.U Ldev/purxiy/features/auras/AuraModule;
      // 021: astore 16
      // 023: bipush 0
      // 024: getstatic dev/purxiy/features/auras/s.L Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 027: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 02c: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 031: astore 17
      // 033: istore 15
      // 035: aload 17
      // 037: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03c: ifeq 056
      // 03f: aload 17
      // 041: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 046: checkcast dev/purxiy/features/auras/t
      // 049: astore 18
      // 04b: iload 15
      // 04d: aload 18
      // 04f: bipush 0
      // 050: putfield dev/purxiy/features/auras/t.N Z
      // 053: ifeq 035
      // 056: aload 0
      // 057: lload 1
      // 058: lconst_0
      // 059: lcmp
      // 05a: iflt 046
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: astore 17
      // 062: aload 17
      // 064: iload 15
      // 066: ifne 09d
      // 069: ifnull 09b
      // 06c: aload 17
      // 06e: iload 15
      // 070: ifne 09d
      // 073: aload 17
      // 075: lload 7
      // 077: invokestatic dev/purxiy/features/auras/s.q (Lnet/minecraft/class_746;Lnet/minecraft/class_1297;J)Z
      // 07a: lload 1
      // 07b: lconst_0
      // 07c: lcmp
      // 07d: ifle 088
      // 080: ifeq 09b
      // 083: aload 17
      // 085: invokevirtual net/minecraft/class_746.method_5628 ()I
      // 088: aload 17
      // 08a: lload 9
      // 08c: fload 4
      // 08e: fload 5
      // 090: invokestatic dev/purxiy/features/auras/s.T (ILnet/minecraft/class_1297;JFF)Ldev/purxiy/features/auras/t;
      // 093: astore 18
      // 095: aload 18
      // 097: fconst_1
      // 098: putfield dev/purxiy/features/auras/t.k F
      // 09b: aload 17
      // 09d: ifnull 1c9
      // 0a0: iload 6
      // 0a2: iload 15
      // 0a4: ifne 1ca
      // 0a7: ifeq 1c9
      // 0aa: aload 16
      // 0ac: getfield dev/purxiy/features/auras/AuraModule.f Ldev/purxiy/d/d/q;
      // 0af: invokevirtual dev/purxiy/d/d/q.enabled ()Z
      // 0b2: iload 15
      // 0b4: lload 1
      // 0b5: lconst_0
      // 0b6: lcmp
      // 0b7: ifle 0c3
      // 0ba: ifne 0c1
      // 0bd: ifne 0cf
      // 0c0: bipush 0
      // 0c1: iload 15
      // 0c3: lload 1
      // 0c4: lconst_0
      // 0c5: lcmp
      // 0c6: ifle 1cc
      // 0c9: ifne 1ca
      // 0cc: ifeq 1c9
      // 0cf: getstatic dev/purxiy/features/auras/s.F Ljava/util/List;
      // 0d2: astore 18
      // 0d4: lload 1
      // 0d5: lconst_1
      // 0d6: lcmp
      // 0d7: ifle 0e6
      // 0da: aload 18
      // 0dc: iload 15
      // 0de: ifne 0ed
      // 0e1: invokeinterface java/util/List.clear ()V 1
      // 0e6: goto 0e9
      // 0e9: aload 3
      // 0ea: invokevirtual net/minecraft/class_638.method_18456 ()Ljava/util/List;
      // 0ed: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0f2: astore 19
      // 0f4: aload 19
      // 0f6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0fb: ifeq 136
      // 0fe: aload 19
      // 100: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 105: checkcast net/minecraft/class_742
      // 108: astore 20
      // 10a: iload 15
      // 10c: ifne 166
      // 10f: aload 20
      // 111: aload 17
      // 113: if_acmpeq 131
      // 116: aload 17
      // 118: aload 20
      // 11a: lload 7
      // 11c: invokestatic dev/purxiy/features/auras/s.q (Lnet/minecraft/class_746;Lnet/minecraft/class_1297;J)Z
      // 11f: iload 15
      // 121: ifne 130
      // 124: ifeq 131
      // 127: aload 18
      // 129: aload 20
      // 12b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 130: pop
      // 131: iload 15
      // 133: ifeq 0f4
      // 136: aload 18
      // 138: invokeinterface java/util/List.size ()I 1
      // 13d: iload 15
      // 13f: lload 1
      // 140: lconst_0
      // 141: lcmp
      // 142: iflt 155
      // 145: ifne 167
      // 148: sipush 7078
      // 14b: ldc2_w 5757207745584156260
      // 14e: lload 1
      // 14f: lxor
      // 150: pop2
      // 151: pop
      // 152: ldc_w 16
      // 155: if_icmple 166
      // 158: aload 18
      // 15a: aload 17
      // 15c: invokedynamic compare (Lnet/minecraft/class_746;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, dev/purxiy/features/auras/s.N (Lnet/minecraft/class_746;Lnet/minecraft/class_1297;Lnet/minecraft/class_1297;)I, (Lnet/minecraft/class_1297;Lnet/minecraft/class_1297;)I ]
      // 161: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 166: bipush 0
      // 167: istore 19
      // 169: iload 19
      // 16b: aload 18
      // 16d: invokeinterface java/util/List.size ()I 1
      // 172: sipush 174
      // 175: ldc2_w 2195518195326047599
      // 178: lload 1
      // 179: lxor
      // 17a: pop2
      // 17b: pop
      // 17c: ldc_w 16
      // 17f: invokestatic java/lang/Math.min (II)I
      // 182: if_icmpge 1bc
      // 185: aload 18
      // 187: iload 19
      // 189: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 18e: checkcast net/minecraft/class_1297
      // 191: astore 20
      // 193: iload 15
      // 195: lload 1
      // 196: lconst_0
      // 197: lcmp
      // 198: ifle 1b9
      // 19b: aload 20
      // 19d: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 1a0: aload 20
      // 1a2: lload 9
      // 1a4: fload 4
      // 1a6: fload 5
      // 1a8: invokestatic dev/purxiy/features/auras/s.T (ILnet/minecraft/class_1297;JFF)Ldev/purxiy/features/auras/t;
      // 1ab: bipush 1
      // 1ac: fload 5
      // 1ae: invokevirtual dev/purxiy/features/auras/t.come (ZF)V
      // 1b1: ifne 1c9
      // 1b4: iinc 19 1
      // 1b7: iload 15
      // 1b9: ifeq 169
      // 1bc: lload 1
      // 1bd: lconst_0
      // 1be: lcmp
      // 1bf: iflt 1c9
      // 1c2: aload 18
      // 1c4: invokeinterface java/util/List.clear ()V 1
      // 1c9: bipush 0
      // 1ca: iload 15
      // 1cc: ifne 1f4
      // 1cf: ifeq 1de
      // 1d2: aload 17
      // 1d4: ifnull 1de
      // 1d7: fload 5
      // 1d9: lload 13
      // 1db: invokestatic dev/purxiy/features/auras/s.F (FJ)V
      // 1de: getstatic dev/purxiy/features/auras/s.L Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 1e1: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 1e6: lload 11
      // 1e8: fload 5
      // 1ea: invokedynamic test (JF)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/purxiy/features/auras/s.j (JFLdev/purxiy/features/auras/t;)Z, (Ldev/purxiy/features/auras/t;)Z ]
      // 1ef: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 1f4: pop
      // 1f5: return
   }

   private static boolean q(class_746 var0, class_1297 var1, long var2) {
      boolean var4 = false;
      if (!var1.method_7325() && !var1.method_5756(var0)) {
         class_1297 var10000 = var1;
         boolean var10001 = false;
         if (var2 >= 1L) {
            if (true) {
               if (!var1.method_5805()) {
                  return false;
               }

               var10000 = var1;
            }

            var10001 = false;
         }

         label52: {
            label51:
            if (!var10001) {
               if (var10000 instanceof class_1309) {
                  var10000 = var1;
                  var10001 = false;
                  if (var2 <= 1L) {
                     break label52;
                  }

                  if (false) {
                     break label51;
                  }

                  class_1309 var5 = (class_1309)var1;
                  boolean var6 = var5.method_6113();
                  if (var2 <= 0L) {
                     return var6;
                  }

                  if (var6) {
                     return false;
                  }
               }

               var10000 = var1;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 == var0) {
               return true;
            }

            var10000 = var1;
         }

         return var10000.method_5858(var0) < 2304.0;
      } else {
         return false;
      }
   }

   private static AurasISO885912 T(int var0, class_1297 var1, long var2, float var4, float var5) {
      boolean var6 = false;
      AurasISO885912 var7 = (AurasISO885912)L.get(var0);
      if (true) {
         AurasISO885912 var10000 = var7;
         if (var2 > 1L) {
            if (var7 == null) {
               var7 = new AurasISO885912();
               L.put(var0, var7);
            }

            var10000 = var7;
         }

         var10000.N = true;
      }

      class_243 var8 = var1.method_30950(var4);
      float var9 = var1.method_17682() * MixinListener_Y1.bodyHeight(var1);
      float var10 = var1.method_17681() / 0.6F;
      var7.follow(a, var8.field_1352, var8.field_1351, var8.field_1350, var9, var10, var5);
      return var7;
   }

   private static void F(float var0, long var1) {
      boolean var3 = false;
      short var10002 = 20537;
      long var10003 = 6902671276200295979L ^ var1;
      AurasISO885912 var4 = (AurasISO885912)L.get(Integer.MIN_VALUE);
      if (true) {
         AurasISO885912 var10000 = var4;
         if (var1 > 0L) {
            if (var4 == null) {
               var4 = new AurasISO885912();
               short var10001 = 24588;
               long var7 = 869221267250597403L ^ var1;
               L.put(Integer.MIN_VALUE, var4);
            }

            var10000 = var4;
         }

         var10000.N = true;
         K += (double)var0 * 4.3 / 2.6;
      }

      double var5 = Math.max(0.0, Math.sin(K * 2.2)) * 0.9;
      var4.follow(a, k + Math.cos(K) * 2.6, M + var5, O + Math.sin(K) * 2.6, 1.8F, 1.0F, var0);
      var4.come(true, var0);
   }

   static int[] palette(AuraModule var0, int[] var1) {
      AurasCustom var2 = dev.purxiy.features.auras.AurasCustom.resolve(var0.H.get(), var0.z.argb());
      var1[0] = var2.A;
      var1[1] = var2.R;
      var1[2] = var2.n;
      return var1;
   }

   private static boolean Y(long var0, class_310 var2, AuraModule var3) {
      AurasPipeline.t var17 = null;
      boolean var6 = false;
      if (!L.isEmpty() && V != null && dev.purxiy.features.auras.AurasPipeline.ready(dev.purxiy.features.auras.AurasPipeline.H)) {
         class_276 var7 = var2.method_1522();
         GpuTextureView var8 = var7.method_71639();
         GpuTextureView var9 = var7.method_71640();
         if (var8 != null && var9 != null) {
            AurasISO88591.Inner_e var10 = T;
            var10.T = var3.R.floatValue();
            var10.y = var3.O.floatValue();
            var10.b = q;
            var10.k = pulseAt(Q);
            var10.F = 1.0F;
            palette(var3, var10.d);
            if (c == null) {
               c = new AurasPipeline.g("world");
            }

            c.reset();
            boolean var11 = !f;
            AurasISO885912 var12 = var2.field_1724 != null ? (AurasISO885912)L.get(var2.field_1724.method_5628()) : null;
            boolean var13 = var12 != null && (!var11 || var3.J.enabled());
            ObjectIterator var14 = L.int2ObjectEntrySet().iterator();

            while (true) {
               if (!var14.hasNext()) {
                  if (c.quads() == 0) {
                     return false;
                  }
                  break;
               }

               Entry var15 = (Entry)var14.next();
               AurasISO885912 var16 = (AurasISO885912)var15.getValue();
               if (false) {
                  break;
               }

               if (true) {
                  if (var16 == var12 && !var13 && true) {
                     continue;
                  }

                  var16.from(l, x, r);
               }

               var10.v = var16 == var12 && var11 ? 0.0F : 1.0F;
               if (C != null) {
                  var10.f = C;
                  var10.n = o * var16.k;
                  g.draw(var16, var10, c);
               }

               if (v != null) {
                  var10.f = v;
                  var10.n = H * var16.k;
                  g.draw(var16, var10, c);
               }
            }

            boolean var10000;
            label77: {
               var17 = Y;
               var17.d.set(A);
               var17.X.set(B);
               var17.Y = (float)(q % 3600.0);
               var17.F = var3.A.floatValue();
               var17.R = w;
               var17.I = Math.max(6.0F, (float)var7.field_1481 * 0.011F);
               var17.u = Math.max(30.0F, (float)var7.field_1481 * 0.065F);
               var17.x = 0.7F;
               if (var11) {
                  var10000 = var13;
                  if (false) {
                     break label77;
                  }

                  if (var13) {
                     var10000 = true;
                     break label77;
                  }
               }

               var10000 = false;
            }

            boolean var18 = var10000;
            var17.Z = var18 ? 0.3F : 0.05F;
            var17.W = var18 ? 0.75F : 0.25F;
            var17.p = 0.0F;
            Object var19 = null;
            dev.purxiy.features.auras.AurasPipeline.drawWorld(c, var17, var8, var9, V, (GpuQuery)var19);
            if (var19 != null) {
               D = (GpuQuery)var19;
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Nullable
   private static GpuQuery u(CommandEncoder var0, long var1, int var3) {
      boolean var4 = false;
      if (D != null) {
         OptionalLong var5 = D.getValue();
         if (var5.isEmpty()) {
            return null;
         }

         D.close();
         D = null;
         E = E + (double)var5.getAsLong() / 1000000.0;
         P += var3;
         int var10000 = ++h;
         long var10002 = 7352911060967525776L ^ var1;
         if (var10000 == 240) {
            Logger var6 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
            int var8 = 268824570 + (char)-4284;
            Object[] var9 = new Object[3];
            var9[0] = String.format(Locale.ROOT, "%.3f", E / (double)h);
            var9[1] = P / h;
            var9[2] = L.size();
            var6.info("Purxiy aura: {} ms GPU per frame ({} quads, {} auras)", var9);
            E = 0.0;
            h = 0;
            P = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void install(AuraModule var0, ModuleContext var1) {
      U = var0;
      z = var1;
   }

   public static void metric(String var0) {
      if (z != null) {
         z.metric(var0, var0.equals("drawn") ? (double)(++G) : (double)(++t));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         if (c != null) {
            c.dispose();
         }
      } catch (Exception var16) {
         var2++;
      } finally {
         c = null;
      }

      try {
         if (D != null) {
            D.close();
         }
      } catch (Exception var14) {
         var2++;
      } finally {
         D = null;
      }

      L.clear();
      F.clear();
      J = null;
      v = null;
      C = null;
      y = null;
      V = null;
      d = false;
      m = false;
      H = 0.0F;
      U = null;
      z = null;
      W = 0L;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "\u0095\u0086¬©\u001f3\u0010\u0005\u0018¦g\u009fqû³÷\u009f6\u0080b)\u009aMEfý»D\b\u0087G\u0010þó=W5Ý/?²ìý,X\u0017\u0098¬K]º\" W·T\t+\u000bÜB.\u001a\u0089Ì·\u0091\u000bîß\u0099q³Ùy\u009eOÉ\u0002-¾Ûz\u0011Y¦Ä\u00ad{%\u0005\tZfQÊ\u0012ÞÅ_ïàV\u00ad-'6ª\u0084Û\u0000hâ\u0080-";
      int var12 = "\u0095\u0086¬©\u001f3\u0010\u0005\u0018¦g\u009fqû³÷\u009f6\u0080b)\u009aMEfý»D\b\u0087G\u0010þó=W5Ý/?²ìý,X\u0017\u0098¬K]º\" W·T\t+\u000bÜB.\u001a\u0089Ì·\u0091\u000bîß\u0099q³Ùy\u009eOÉ\u0002-¾Ûz\u0011Y¦Ä\u00ad{%\u0005\tZfQÊ\u0012ÞÅ_ïàV\u00ad-'6ª\u0084Û\u0000hâ\u0080-"
         .length();
      char var9 = 4;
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
                     case 0 -> 53;
                     case 1 -> 5;
                     case 2 -> 10;
                     case 3 -> 84;
                     case 4 -> 31;
                     case 5 -> 47;
                     default -> 54;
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
                     e = var13;
                     u = new String[7];
                     long var0 = 13397772388630L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "AB\u000b¤\u001d¤Ñ5Æa´¨th\u001a»VRG\u001a¡\u0082ýýâ\u009d\u0083ó\u0082_Ê>\u0006qT\u0003~ò*\u008b";
                     int var5 = "AB\u000b¤\u001d¤Ñ5Æa´¨th\u001a»VRG\u001a¡\u0082ýýâ\u009d\u0083ó\u0082_Ê>\u0006qT\u0003~ò*\u008b".length();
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
                                    ab = var6;
                                    bb = new Integer[7];
                                    short var20 = 14204;
                                    X = Integer.MIN_VALUE;
                                    short var21 = 16491;
                                    b = 16;
                                    L = new Int2ObjectOpenHashMap();
                                    g = new AurasISO88591();
                                    T = new AurasISO88591.Inner_e();
                                    Y = new AurasPipeline.t();
                                    F = new ArrayList<>();
                                    Q = -1.0F;
                                    A = new Matrix4f();
                                    B = new Matrix4f();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "Á\u0093Ûò\u0088\u008d\u0004°lø¯\u008fú\u0002\u008aþ";
                                 var5 = "Á\u0093Ûò\u0088\u008d\u0004°lø¯\u008fú\u0002\u008aþ".length();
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

                  var10 = "?`Â³%\rài9\u0092k\bm\u0012Oß\u008e\u001b;";
                  var12 = "?`Â³%\rài9\u0092k\bm\u0012Oß\u008e\u001b;".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
