package dev.purxiy.features.knife;

import java.util.Arrays;
import net.minecraft.class_10444;
import net.minecraft.class_10515;
import net.minecraft.class_11566;
import net.minecraft.class_11659;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_804;
import net.minecraft.class_811;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_10444.class_10446;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class KnifeSignature {
   private static final class_10515<dev.purxiy.loader.fabric.bridge.MixinListener_J.v> t;
   private static final class_804 l;
   private static final class_804 w;
   static float I;
   static float V;
   static float E;
   static float s;
   static float Q;
   private static int P;
   private static final float[][] p;
   private static final float[][] f;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private KnifeSignature() {
   }

   public static boolean update(class_10444 var0, class_1799 var1, class_811 var2, @Nullable class_11566 var3) {
      long var4 = 30876147592387L;
      long var6 = var4 ^ 80957584482371L;
      if (!shown(var1, var2, var3)) {
         return false;
      } else {
         KnifeModule var8 = KnifeSounds3.Z;
         dev.purxiy.loader.fabric.bridge.MixinListener_J.v var9 = new dev.purxiy.loader.fabric.bridge.MixinListener_J.v(
            KnifeModels.index(var8.U.get()), var8.F.get(), var8.camoSetting().get(), var8.enabled() ? KnifeISO88591.index(var8.z.get()) : -1
         );
         var0.method_70946(t);
         var0.method_70946(var9);
         if (P != 0) {
            var0.method_70946(P);
         }

         class_10446 var10 = var0.method_65601();
         if (var1.method_7958()) {
            var10.method_65615(class_10445.field_55342);
            var0.method_70947();
            var0.method_70946(class_10445.field_55342);
         }

         var10.method_65617(t, var9);
         var10.method_67996(true);
         var10.method_67993(var2 == class_811.field_4323 ? w : (var2 == class_811.field_4320 ? l : class_804.field_4284));
         var10.method_67995(dev.purxiy.loader.fabric.bridge.MixinListener_J.extents(p(var6, var9, var2)));
         return true;
      }
   }

   public static boolean shown(class_1799 var0, class_811 var1, @Nullable class_11566 var2) {
      KnifeModule var3 = KnifeSounds3.Z;
      if (!var3.enabled() || var0.method_7960() || !var0.method_31573(class_3489.field_42611)) {
         return false;
      } else if (var1 == class_811.field_4317) {
         return true;
      } else if (var1 != class_811.field_4323 && var1 != class_811.field_4320) {
         return false;
      } else {
         class_746 var4 = class_310.method_1551().field_1724;
         if (var4 != null && var2 == var4) {
            boolean var5 = var4.method_6079() == var0 && var4.method_6047() != var0;
            return !var5 || var3.d.enabled();
         } else {
            return false;
         }
      }
   }

   static void place(class_4587 var0, dev.purxiy.loader.fabric.bridge.MixinListener_J.v var1, class_811 var2) {
      long var3 = 74619825457191L;
      long var5 = var3 ^ 36566012133274L;
      long var7 = var3 ^ 7479180491490L;
      if (var1.great() >= 0) {
         g(var0, var5, var1.great(), var2);
      } else if (var2 == class_811.field_4317) {
         float[] var9 = G(var7, var1.model());
         var0.method_46416(0.5F, 0.5F, 0.5F);
         var0.method_22905(var9[0], var9[0], var9[0]);
         var0.method_22907(class_7833.field_40718.rotationDegrees(-45.0F));
         var0.method_22907(class_7833.field_40716.rotationDegrees(s));
         var0.method_46416(-var9[1], -var9[2], -var9[3]);
      } else {
         var0.method_46416(I, I, 0.5F);
         var0.method_22907(class_7833.field_40718.rotationDegrees(E));
         var0.method_22905(V, V, V);
         Vector3f var10 = KnifeSignature2.grip(var1.model());
         var0.method_46416(-var10.x, -var10.y, -var10.z);
      }
   }

   private static void g(class_4587 var0, long var1, int var3, class_811 var4) {
      label16: {
         long var5 = var1 ^ 83813344976428L;
         boolean var7 = false;
         if (var4 == class_811.field_4317) {
            float[] var8 = L(var5, var3);
            if (var1 < 0L) {
               break label16;
            }

            var0.method_46416(0.5F, 0.5F, 0.5F);
            var0.method_22905(var8[0], var8[0], var8[0]);
            var0.method_22907(class_7833.field_40718.rotationDegrees(-45.0F));
            var0.method_22907(class_7833.field_40716.rotationDegrees(s));
            var0.method_46416(-var8[1], -var8[2], -var8[3]);
            if (true) {
               return;
            }
         }

         var0.method_46416(I, I, 0.5F);
         var0.method_22907(class_7833.field_40718.rotationDegrees(E));
         var0.method_22905(1.15F, 1.15F, 1.15F);
      }

      var0.method_46416(0.0F, KnifeISO88591.g[var3][0], 0.0F);
   }

   private static float[] L(long var0, int var2) {
      boolean var3 = false;
      if (f[var2] == null) {
         KnifeHelper_V var4 = KnifeISO88591.get(var2, "Signature").blade();
         Matrix4f var5 = new Matrix4f().rotateZ((float)Math.toRadians(-45.0)).rotateY((float)Math.toRadians((double)s));
         Vector3f var6 = new Vector3f(Float.MAX_VALUE);
         Vector3f var7 = new Vector3f(-Float.MAX_VALUE);
         Vector3f var8 = new Vector3f();
         int var9 = 0;

         while (var9 < var4.vertexCount()) {
            var5.transformPosition(var8.set(var4.x(var9), var4.y(var9), var4.z(var9)));
            var6.min(var8);
            var7.max(var8);
            var9++;
            if (false) {
               break;
            }
         }

         Vector3f var10 = new Vector3f(var6).add(var7).mul(0.5F);
         new Matrix4f(var5).invert().transformPosition(var10);
         f[var2] = new float[]{Q / Math.max(var7.x - var6.x, var7.y - var6.y), var10.x, var10.y, var10.z};
      }

      return f[var2];
   }

   private static float[] G(long var0, int var2) {
      boolean var3 = false;
      if (p[var2] == null) {
         KnifeHelper_V var4 = KnifeModels.get(var2, "Signature").posed(var2, dev.purxiy.features.knife.KnifeDraw2.M);
         Matrix4f var5 = new Matrix4f().rotateZ((float)Math.toRadians(-45.0)).rotateY((float)Math.toRadians((double)s));
         Vector3f var6 = new Vector3f(Float.MAX_VALUE);
         Vector3f var7 = new Vector3f(-Float.MAX_VALUE);
         Vector3f var8 = new Vector3f();
         int var9 = 0;

         while (var9 < var4.vertexCount()) {
            var5.transformPosition(var8.set(var4.x(var9), var4.y(var9), var4.z(var9)));
            var6.min(var8);
            if (false) {
               return p[var2];
            }

            var7.max(var8);
            var9++;
            if (false) {
               break;
            }
         }

         Vector3f var10 = new Vector3f(var6).add(var7).mul(0.5F);
         new Matrix4f(var5).invert().transformPosition(var10);
         p[var2] = new float[]{Q / Math.max(var7.x - var6.x, var7.y - var6.y), var10.x, var10.y, var10.z};
      }

      return p[var2];
   }

   private static Vector3fc[] p(long param0, dev.purxiy.loader.fabric.bridge.MixinListener_J.v param2, class_811 param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:62 from source 59_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: lload 0
      // 001: dup2
      // 002: ldc2_w 80089519084751
      // 005: lxor
      // 006: lstore 4
      // 008: pop2
      // 009: bipush 0
      // 00a: istore 6
      // 00c: aload 2
      // 00d: invokevirtual dev/purxiy/loader/fabric/r/j$v.great ()I
      // 010: iflt 01f
      // 013: lload 4
      // 015: aload 2
      // 016: invokestatic dev/purxiy/features/knife/e.I (JLdev/purxiy/loader/fabric/r/j$v;)Ldev/purxiy/features/knife/KnifeModels$Model;
      // 019: invokevirtual dev/purxiy/features/knife/KnifeModels$Model.blade ()Ldev/purxiy/features/knife/v;
      // 01c: goto 031
      // 01f: aload 2
      // 020: lload 4
      // 022: dup2_x1
      // 023: pop2
      // 024: invokestatic dev/purxiy/features/knife/e.I (JLdev/purxiy/loader/fabric/r/j$v;)Ldev/purxiy/features/knife/KnifeModels$Model;
      // 027: aload 2
      // 028: invokevirtual dev/purxiy/loader/fabric/r/j$v.model ()I
      // 02b: getstatic dev/purxiy/features/knife/t.M Ldev/purxiy/features/knife/t$a;
      // 02e: invokevirtual dev/purxiy/features/knife/KnifeModels$Model.posed (ILdev/purxiy/features/knife/t$a;)Ldev/purxiy/features/knife/v;
      // 031: astore 7
      // 033: new net/minecraft/class_4587
      // 036: dup
      // 037: invokespecial net/minecraft/class_4587.<init> ()V
      // 03a: astore 8
      // 03c: aload 8
      // 03e: aload 2
      // 03f: aload 3
      // 040: invokestatic dev/purxiy/features/knife/e.place (Lnet/minecraft/class_4587;Ldev/purxiy/loader/fabric/r/j$v;Lnet/minecraft/class_811;)V
      // 043: aload 8
      // 045: invokevirtual net/minecraft/class_4587.method_23760 ()Lnet/minecraft/class_4587$class_4665;
      // 048: invokevirtual net/minecraft/class_4587$class_4665.method_23761 ()Lorg/joml/Matrix4f;
      // 04b: astore 9
      // 04d: new org/joml/Vector3f
      // 050: dup
      // 051: ldc_w 3.4028235E38
      // 054: invokespecial org/joml/Vector3f.<init> (F)V
      // 057: astore 10
      // 059: new org/joml/Vector3f
      // 05c: dup
      // 05d: ldc_w -3.4028235E38
      // 060: invokespecial org/joml/Vector3f.<init> (F)V
      // 063: astore 11
      // 065: new org/joml/Vector3f
      // 068: dup
      // 069: invokespecial org/joml/Vector3f.<init> ()V
      // 06c: astore 12
      // 06e: bipush 0
      // 06f: istore 13
      // 071: iload 13
      // 073: aload 7
      // 075: invokevirtual dev/purxiy/features/knife/v.vertexCount ()I
      // 078: if_icmpge 0b2
      // 07b: aload 9
      // 07d: aload 12
      // 07f: aload 7
      // 081: iload 13
      // 083: invokevirtual dev/purxiy/features/knife/v.x (I)F
      // 086: aload 7
      // 088: iload 13
      // 08a: invokevirtual dev/purxiy/features/knife/v.y (I)F
      // 08d: aload 7
      // 08f: iload 13
      // 091: invokevirtual dev/purxiy/features/knife/v.z (I)F
      // 094: invokevirtual org/joml/Vector3f.set (FFF)Lorg/joml/Vector3f;
      // 097: invokevirtual org/joml/Matrix4f.transformPosition (Lorg/joml/Vector3f;)Lorg/joml/Vector3f;
      // 09a: pop
      // 09b: bipush 0
      // 09c: aload 10
      // 09e: aload 12
      // 0a0: invokevirtual org/joml/Vector3f.min (Lorg/joml/Vector3fc;)Lorg/joml/Vector3f;
      // 0a3: pop
      // 0a4: aload 11
      // 0a6: aload 12
      // 0a8: invokevirtual org/joml/Vector3f.max (Lorg/joml/Vector3fc;)Lorg/joml/Vector3f;
      // 0ab: pop
      // 0ac: iinc 13 1
      // 0af: ifeq 071
      // 0b2: lload 0
      // 0b3: lconst_0
      // 0b4: lcmp
      // 0b5: iflt 09b
      // 0b8: sipush 13347
      // 0bb: ldc2_w 163474944533674287
      // 0be: lload 0
      // 0bf: lxor
      // 0c0: pop2
      // 0c1: pop
      // 0c2: ldc_w 8
      // 0c5: anewarray 435
      // 0c8: astore 13
      // 0ca: bipush 0
      // 0cb: istore 14
      // 0cd: iload 14
      // 0cf: sipush 3162
      // 0d2: ldc2_w 7296155956100596055
      // 0d5: lload 0
      // 0d6: lxor
      // 0d7: pop2
      // 0d8: pop
      // 0d9: ldc_w 8
      // 0dc: if_icmpge 138
      // 0df: aload 13
      // 0e1: bipush 0
      // 0e2: lload 0
      // 0e3: lconst_0
      // 0e4: lcmp
      // 0e5: ifle 0ed
      // 0e8: ifne 140
      // 0eb: iload 14
      // 0ed: new org/joml/Vector3f
      // 0f0: dup
      // 0f1: iload 14
      // 0f3: bipush 1
      // 0f4: iand
      // 0f5: ifne 100
      // 0f8: aload 10
      // 0fa: getfield org/joml/Vector3f.x F
      // 0fd: goto 105
      // 100: aload 11
      // 102: getfield org/joml/Vector3f.x F
      // 105: iload 14
      // 107: bipush 2
      // 108: iand
      // 109: ifne 114
      // 10c: aload 10
      // 10e: getfield org/joml/Vector3f.y F
      // 111: goto 119
      // 114: aload 11
      // 116: getfield org/joml/Vector3f.y F
      // 119: iload 14
      // 11b: bipush 4
      // 11c: iand
      // 11d: ifne 128
      // 120: aload 10
      // 122: getfield org/joml/Vector3f.z F
      // 125: goto 12d
      // 128: aload 11
      // 12a: getfield org/joml/Vector3f.z F
      // 12d: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 130: aastore
      // 131: bipush 0
      // 132: iinc 14 1
      // 135: ifeq 0cd
      // 138: lload 0
      // 139: lconst_0
      // 13a: lcmp
      // 13b: ifle 131
      // 13e: aload 13
      // 140: areturn
      return null;
   }

   public static void tune(float var0, float var1, float var2, float var3, float var4) {
      I = var0;
      V = var1;
      E = var2;
      s = var3;
      Q = var4;
      Arrays.fill(p, null);
      Arrays.fill(f, null);
      P++;
   }

   private static class_804 Y(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      return new class_804(new Vector3f(var0, var1, var2), new Vector3f(var3 / 16.0F, var4 / 16.0F, var5 / 16.0F), new Vector3f(var6, var6, var6));
   }

   private static KnifeModels.Model I(long var0, dev.purxiy.loader.fabric.bridge.MixinListener_J.v var2) {
      boolean var3 = false;
      int var10000 = var2.great();
      if (var0 >= 1L) {
         if (var10000 < 0) {
            return KnifeModels.get(var2.model(), var2.finish(), var2.camo());
         }

         var10000 = var2.great();
      }

      return KnifeISO88591.get(var10000, var2.finish());
   }

   static void submit(
      @Nullable dev.purxiy.loader.fabric.bridge.MixinListener_J.v var0, class_811 var1, class_4587 var2, class_11659 var3, int var4, int var5, boolean var6, int var7
   ) {
      long var8 = 43363905492726L;
      long var10 = var8 ^ 63852081614521L;
      if (var0 != null) {
         var2.method_22903();

         try {
            place(var2, var0, var1);
            KnifeKnifeDrawn.submit(
               I(var10, var0),
               KnifeHelper_K.atlas(var0.great() >= 0 ? null : KnifeCamos.find(var0.model(), var0.camo())),
               0.0F,
               0.0F,
               var2,
               var3,
               var4,
               var5,
               var6,
               var1 == class_811.field_4317 ? null : class_310.method_1551().field_1773.method_19418().method_23767()
            );
         } finally {
            var2.method_22909();
         }
      }
   }
   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "Ë\u0093\u0004CÚÖ\u001f£\u0001\t¶Q«\u001b/Ý¡ÂÖ";
      int var12 = "Ë\u0093\u0004CÚÖ\u001f£\u0001\t¶Q«\u001b/Ý¡ÂÖ".length();
      char var9 = '\t';
      int var8 = -1;

      while (true) {
         char[] var26;
         label47: {
            char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10003 = var10001.length;
            int var14 = 0;
            var26 = var10001;
            int var18 = var10003;
            char[] var33;
            int var10004;
            if (var10003 <= 1) {
               var33 = var10001;
               var10004 = var14;
            } else {
               var26 = var10001;
               var18 = var10003;
               if (var10003 <= var14) {
                  break label47;
               }

               var33 = var10001;
               var10004 = var14;
            }

            while (true) {
               var33[var10004] = (char)(var33[var10004] ^ switch (var14 % 7) {
                  case 0 -> 57;
                  case 1 -> 19;
                  case 2 -> 4;
                  case 3 -> 121;
                  case 4 -> 48;
                  case 5 -> 70;
                  default -> 122;
               });
               var14++;
               if (var18 == 0) {
                  var10004 = var18;
                  var33 = var26;
               } else {
                  if (var18 <= var14) {
                     break;
                  }

                  var33 = var26;
                  var10004 = var14;
               }
            }
         }

         String var40 = new String(var26).intern();
         int var22 = -1;
         var13[var11++] = var40;
         if ((var8 += var9) >= var12) {
            a = var13;
            b = new String[2];
            long var0 = 139766210657281L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "\u0088ç#±Ô\u0012É¦î\u0098ã«/³ñÞ";
            int var5 = "\u0088ç#±Ô\u0012É¦î\u0098ã«/³ñÞ".length();
            int var2 = 0;

            do {
               var22 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var22, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               var22 = var3++;
               long var42 = (
                     ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L
                  )
                  ^ var0;
               byte var41 = -1;
               var6[var22] = var42;
            } while (var2 < var5);

            c = var6;
            d = new Integer[2];
            t = dev.purxiy.loader.fabric.bridge.MixinListener_J.RENDERER;
            l = Y(0.0F, -90.0F, 55.0F, 0.0F, 4.0F, 0.5F, 0.85F);
            w = Y(0.0F, 90.0F, -55.0F, 0.0F, 4.0F, 0.5F, 0.85F);
            I = 0.225F;
            V = 1.7F;
            E = -65.0F;
            s = 12.0F;
            Q = 1.0F;
            p = new float[KnifeModels.u.length][];
            f = new float[KnifeISO88591.B.length][];
            break;
         }

         var9 = var10.charAt(var8);
      }
   }

}
