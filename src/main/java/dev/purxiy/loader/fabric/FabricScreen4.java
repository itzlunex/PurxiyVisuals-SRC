package dev.purxiy.loader.fabric;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_357;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public class FabricScreen4 extends class_437 {
   private final dev.purxiy.loader.fabric.module.FeatureModule module;
   private final dev.purxiy.ui.screen.ScreenListener_T studio;
   private final dev.purxiy.ui.canvas.UiCanvas frame = new dev.purxiy.ui.canvas.UiCanvas();
   private final List<Runnable> refresh = new ArrayList<>();
   private List<dev.purxiy.core.setting.Setting<?>> visible = List.of();
   private List<dev.purxiy.core.setting.Setting<?>> rows = List.of();
   private dev.purxiy.core.setting.IntSetting keyTarget;
   private int page;
   private int left;
   private int panelWidth;
   private int panelBottom;
   private boolean dockRight;
   private boolean open;
   private boolean pressed;

   public FabricScreen4(dev.purxiy.loader.fabric.module.FeatureModule module, dev.purxiy.ui.screen.ScreenListener_T studio) {
      super(class_2561.method_43470(studio.title()));
      this.module = module;
      this.studio = studio;
   }

   protected void method_25426() {
      if (!this.open) {
         this.studio.setOpen(true);
         this.open = true;
      }

      this.rebuildSettings();
   }

   private List<dev.purxiy.core.setting.Setting<?>> visibleSettings() {
      return this.module.settings().stream().filter(dev.purxiy.core.setting.Setting::visible).toList();
   }

   private void rebuildSettings() {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processStatement(SwitchPatternMatchProcessor.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:40)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatching(SwitchPatternMatchProcessor.java:21)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:318)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual dev/purxiy/loader/fabric/l.method_37067 ()V
      // 004: aload 0
      // 005: getfield dev/purxiy/loader/fabric/l.refresh Ljava/util/List;
      // 008: invokeinterface java/util/List.clear ()V 1
      // 00d: aload 0
      // 00e: aconst_null
      // 00f: putfield dev/purxiy/loader/fabric/l.keyTarget Ldev/purxiy/d/d/i;
      // 012: aload 0
      // 013: aload 0
      // 014: invokevirtual dev/purxiy/loader/fabric/l.visibleSettings ()Ljava/util/List;
      // 017: putfield dev/purxiy/loader/fabric/l.visible Ljava/util/List;
      // 01a: aload 0
      // 01b: aload 0
      // 01c: getfield dev/purxiy/loader/fabric/l.studio Ldev/purxiy/l/q/t;
      // 01f: invokeinterface dev/purxiy/l/q/t.dock ()Ldev/purxiy/l/q/t$q; 1
      // 024: invokevirtual dev/purxiy/l/q/t$q.right ()Z
      // 027: putfield dev/purxiy/loader/fabric/l.dockRight Z
      // 02a: aload 0
      // 02b: sipush 200
      // 02e: bipush 84
      // 030: aload 0
      // 031: getfield dev/purxiy/loader/fabric/l.field_22789 I
      // 034: bipush 3
      // 035: idiv
      // 036: invokestatic java/lang/Math.max (II)I
      // 039: invokestatic java/lang/Math.min (II)I
      // 03c: putfield dev/purxiy/loader/fabric/l.panelWidth I
      // 03f: aload 0
      // 040: aload 0
      // 041: getfield dev/purxiy/loader/fabric/l.dockRight Z
      // 044: ifeq 056
      // 047: aload 0
      // 048: getfield dev/purxiy/loader/fabric/l.field_22789 I
      // 04b: aload 0
      // 04c: getfield dev/purxiy/loader/fabric/l.panelWidth I
      // 04f: isub
      // 050: bipush 8
      // 052: isub
      // 053: goto 058
      // 056: bipush 8
      // 058: putfield dev/purxiy/loader/fabric/l.left I
      // 05b: bipush 1
      // 05c: bipush 11
      // 05e: aload 0
      // 05f: getfield dev/purxiy/loader/fabric/l.field_22790 I
      // 062: bipush 61
      // 064: isub
      // 065: bipush 22
      // 067: idiv
      // 068: invokestatic java/lang/Math.min (II)I
      // 06b: invokestatic java/lang/Math.max (II)I
      // 06e: istore 1
      // 06f: bipush 0
      // 070: aload 0
      // 071: getfield dev/purxiy/loader/fabric/l.visible Ljava/util/List;
      // 074: invokeinterface java/util/List.size ()I 1
      // 079: bipush 1
      // 07a: isub
      // 07b: iload 1
      // 07c: idiv
      // 07d: invokestatic java/lang/Math.max (II)I
      // 080: istore 2
      // 081: aload 0
      // 082: aload 0
      // 083: getfield dev/purxiy/loader/fabric/l.page I
      // 086: i2l
      // 087: bipush 0
      // 088: iload 2
      // 089: invokestatic java/lang/Math.clamp (JII)I
      // 08c: putfield dev/purxiy/loader/fabric/l.page I
      // 08f: aload 0
      // 090: aload 0
      // 091: getfield dev/purxiy/loader/fabric/l.visible Ljava/util/List;
      // 094: aload 0
      // 095: getfield dev/purxiy/loader/fabric/l.page I
      // 098: iload 1
      // 099: imul
      // 09a: aload 0
      // 09b: getfield dev/purxiy/loader/fabric/l.visible Ljava/util/List;
      // 09e: invokeinterface java/util/List.size ()I 1
      // 0a3: aload 0
      // 0a4: getfield dev/purxiy/loader/fabric/l.page I
      // 0a7: bipush 1
      // 0a8: iadd
      // 0a9: iload 1
      // 0aa: imul
      // 0ab: invokestatic java/lang/Math.min (II)I
      // 0ae: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 0b3: putfield dev/purxiy/loader/fabric/l.rows Ljava/util/List;
      // 0b6: bipush 38
      // 0b8: aload 0
      // 0b9: getfield dev/purxiy/loader/fabric/l.panelWidth I
      // 0bc: bipush 2
      // 0bd: idiv
      // 0be: bipush 6
      // 0c0: isub
      // 0c1: invokestatic java/lang/Math.max (II)I
      // 0c4: istore 3
      // 0c5: aload 0
      // 0c6: getfield dev/purxiy/loader/fabric/l.left I
      // 0c9: aload 0
      // 0ca: getfield dev/purxiy/loader/fabric/l.panelWidth I
      // 0cd: iadd
      // 0ce: iload 3
      // 0cf: isub
      // 0d0: bipush 5
      // 0d1: isub
      // 0d2: istore 4
      // 0d4: bipush 0
      // 0d5: istore 5
      // 0d7: iload 5
      // 0d9: aload 0
      // 0da: getfield dev/purxiy/loader/fabric/l.rows Ljava/util/List;
      // 0dd: invokeinterface java/util/List.size ()I 1
      // 0e2: if_icmpge 296
      // 0e5: aload 0
      // 0e6: getfield dev/purxiy/loader/fabric/l.rows Ljava/util/List;
      // 0e9: iload 5
      // 0eb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f0: checkcast dev/purxiy/d/d/k
      // 0f3: astore 6
      // 0f5: bipush 29
      // 0f7: bipush 22
      // 0f9: iload 5
      // 0fb: imul
      // 0fc: iadd
      // 0fd: istore 7
      // 0ff: aload 6
      // 101: dup
      // 102: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 105: pop
      // 106: astore 8
      // 108: bipush 0
      // 109: istore 9
      // 10b: aload 8
      // 10d: bipush 0
      // 10e: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ dev/purxiy/d/d/e, dev/purxiy/d/d/q, dev/purxiy/d/d/s, dev/purxiy/d/d/i, dev/purxiy/d/d/a, dev/purxiy/d/d/j ]
      // 113: tableswitch 363 0 5 37 92 130 165 200 280
      // 138: aload 8
      // 13a: checkcast dev/purxiy/d/d/e
      // 13d: astore 10
      // 13f: new dev/purxiy/loader/fabric/l$z
      // 142: dup
      // 143: iload 4
      // 145: iload 7
      // 147: iload 3
      // 148: aload 10
      // 14a: invokespecial dev/purxiy/loader/fabric/l$z.<init> (IIILdev/purxiy/d/d/e;)V
      // 14d: astore 11
      // 14f: aload 0
      // 150: aload 11
      // 152: invokevirtual dev/purxiy/loader/fabric/l.method_37063 (Lnet/minecraft/class_364;)Lnet/minecraft/class_364;
      // 155: pop
      // 156: aload 0
      // 157: getfield dev/purxiy/loader/fabric/l.refresh Ljava/util/List;
      // 15a: aload 11
      // 15c: dup
      // 15d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 160: pop
      // 161: invokedynamic run (Ldev/purxiy/loader/fabric/l$z;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/purxiy/loader/fabric/l$z.refresh ()V, ()V ]
      // 166: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 16b: pop
      // 16c: goto 290
      // 16f: aload 8
      // 171: checkcast dev/purxiy/d/d/q
      // 174: astore 11
      // 176: aload 0
      // 177: iload 4
      // 179: iload 7
      // 17b: iload 3
      // 17c: aload 11
      // 17e: invokedynamic get (Ldev/purxiy/d/d/q;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$0 (Ldev/purxiy/d/d/q;)Lnet/minecraft/class_2561;, ()Lnet/minecraft/class_2561; ]
      // 183: aload 11
      // 185: dup
      // 186: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 189: pop
      // 18a: invokedynamic run (Ldev/purxiy/d/d/q;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/purxiy/d/d/q.toggle ()V, ()V ]
      // 18f: invokevirtual dev/purxiy/loader/fabric/l.addChoice (IIILjava/util/function/Supplier;Ljava/lang/Runnable;)V
      // 192: goto 290
      // 195: aload 8
      // 197: checkcast dev/purxiy/d/d/s
      // 19a: astore 12
      // 19c: aload 0
      // 19d: iload 4
      // 19f: iload 7
      // 1a1: iload 3
      // 1a2: aload 0
      // 1a3: aload 12
      // 1a5: iload 3
      // 1a6: invokedynamic get (Ldev/purxiy/loader/fabric/l;Ldev/purxiy/d/d/s;I)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$1 (Ldev/purxiy/d/d/s;I)Lnet/minecraft/class_2561;, ()Lnet/minecraft/class_2561; ]
      // 1ab: aload 12
      // 1ad: invokedynamic run (Ldev/purxiy/d/d/s;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$2 (Ldev/purxiy/d/d/s;)V, ()V ]
      // 1b2: invokevirtual dev/purxiy/loader/fabric/l.addChoice (IIILjava/util/function/Supplier;Ljava/lang/Runnable;)V
      // 1b5: goto 290
      // 1b8: aload 8
      // 1ba: checkcast dev/purxiy/d/d/i
      // 1bd: astore 13
      // 1bf: aload 0
      // 1c0: iload 4
      // 1c2: iload 7
      // 1c4: iload 3
      // 1c5: aload 0
      // 1c6: aload 13
      // 1c8: invokedynamic get (Ldev/purxiy/loader/fabric/l;Ldev/purxiy/d/d/i;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$3 (Ldev/purxiy/d/d/i;)Lnet/minecraft/class_2561;, ()Lnet/minecraft/class_2561; ]
      // 1cd: aload 0
      // 1ce: aload 13
      // 1d0: invokedynamic run (Ldev/purxiy/loader/fabric/l;Ldev/purxiy/d/d/i;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$4 (Ldev/purxiy/d/d/i;)V, ()V ]
      // 1d5: invokevirtual dev/purxiy/loader/fabric/l.addChoice (IIILjava/util/function/Supplier;Ljava/lang/Runnable;)V
      // 1d8: goto 290
      // 1db: aload 8
      // 1dd: checkcast dev/purxiy/d/d/a
      // 1e0: astore 14
      // 1e2: new net/minecraft/class_342
      // 1e5: dup
      // 1e6: aload 0
      // 1e7: getfield dev/purxiy/loader/fabric/l.field_22793 Lnet/minecraft/class_327;
      // 1ea: iload 4
      // 1ec: iload 7
      // 1ee: iload 3
      // 1ef: bipush 20
      // 1f1: aload 14
      // 1f3: invokevirtual dev/purxiy/d/d/a.name ()Ljava/lang/String;
      // 1f6: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1f9: invokespecial net/minecraft/class_342.<init> (Lnet/minecraft/class_327;IIIILnet/minecraft/class_2561;)V
      // 1fc: astore 15
      // 1fe: aload 15
      // 200: bipush 8
      // 202: invokevirtual net/minecraft/class_342.method_1880 (I)V
      // 205: aload 15
      // 207: aload 14
      // 209: invokevirtual dev/purxiy/d/d/a.get ()Ljava/lang/Integer;
      // 20c: invokevirtual java/lang/Integer.intValue ()I
      // 20f: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 212: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 215: aload 15
      // 217: aload 14
      // 219: invokedynamic accept (Ldev/purxiy/d/d/a;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$5 (Ldev/purxiy/d/d/a;Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 21e: invokevirtual net/minecraft/class_342.method_1863 (Ljava/util/function/Consumer;)V
      // 221: aload 0
      // 222: aload 15
      // 224: invokevirtual dev/purxiy/loader/fabric/l.method_37063 (Lnet/minecraft/class_364;)Lnet/minecraft/class_364;
      // 227: pop
      // 228: goto 290
      // 22b: aload 8
      // 22d: checkcast dev/purxiy/d/d/j
      // 230: astore 15
      // 232: new net/minecraft/class_342
      // 235: dup
      // 236: aload 0
      // 237: getfield dev/purxiy/loader/fabric/l.field_22793 Lnet/minecraft/class_327;
      // 23a: iload 4
      // 23c: iload 7
      // 23e: iload 3
      // 23f: bipush 20
      // 241: aload 15
      // 243: invokevirtual dev/purxiy/d/d/j.name ()Ljava/lang/String;
      // 246: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 249: invokespecial net/minecraft/class_342.<init> (Lnet/minecraft/class_327;IIIILnet/minecraft/class_2561;)V
      // 24c: astore 16
      // 24e: aload 16
      // 250: sipush 1024
      // 253: invokevirtual net/minecraft/class_342.method_1880 (I)V
      // 256: aload 16
      // 258: aload 15
      // 25a: invokevirtual dev/purxiy/d/d/j.get ()Ljava/lang/Object;
      // 25d: checkcast java/lang/String
      // 260: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 263: aload 16
      // 265: aload 15
      // 267: dup
      // 268: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 26b: pop
      // 26c: invokedynamic accept (Ldev/purxiy/d/d/j;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/purxiy/d/d/k.set (Ljava/lang/Object;)V, (Ljava/lang/String;)V ]
      // 271: invokevirtual net/minecraft/class_342.method_1863 (Ljava/util/function/Consumer;)V
      // 274: aload 0
      // 275: aload 16
      // 277: invokevirtual dev/purxiy/loader/fabric/l.method_37063 (Lnet/minecraft/class_364;)Lnet/minecraft/class_364;
      // 27a: pop
      // 27b: goto 290
      // 27e: new java/lang/IllegalStateException
      // 281: dup
      // 282: aload 6
      // 284: invokevirtual dev/purxiy/d/d/k.id ()Ljava/lang/String;
      // 287: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Unsupported studio setting: \u0001" ]
      // 28c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 28f: athrow
      // 290: iinc 5 1
      // 293: goto 0d7
      // 296: bipush 29
      // 298: bipush 22
      // 29a: aload 0
      // 29b: getfield dev/purxiy/loader/fabric/l.rows Ljava/util/List;
      // 29e: invokeinterface java/util/List.size ()I 1
      // 2a3: imul
      // 2a4: iadd
      // 2a5: istore 5
      // 2a7: aload 0
      // 2a8: getfield dev/purxiy/loader/fabric/l.panelWidth I
      // 2ab: bipush 14
      // 2ad: isub
      // 2ae: bipush 2
      // 2af: idiv
      // 2b0: istore 6
      // 2b2: aload 0
      // 2b3: ldc_w "Previous"
      // 2b6: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2b9: aload 0
      // 2ba: invokedynamic onPress (Ldev/purxiy/loader/fabric/l;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$6 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 2bf: invokestatic dev/purxiy/loader/fabric/n.builder (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 2c2: aload 0
      // 2c3: getfield dev/purxiy/loader/fabric/l.left I
      // 2c6: bipush 5
      // 2c7: iadd
      // 2c8: iload 5
      // 2ca: iload 6
      // 2cc: bipush 20
      // 2ce: invokevirtual net/minecraft/class_4185$class_7840.method_46434 (IIII)Lnet/minecraft/class_4185$class_7840;
      // 2d1: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 2d4: invokevirtual dev/purxiy/loader/fabric/l.method_37063 (Lnet/minecraft/class_364;)Lnet/minecraft/class_364;
      // 2d7: checkcast net/minecraft/class_4185
      // 2da: aload 0
      // 2db: getfield dev/purxiy/loader/fabric/l.page I
      // 2de: ifle 2e5
      // 2e1: bipush 1
      // 2e2: goto 2e6
      // 2e5: bipush 0
      // 2e6: putfield net/minecraft/class_4185.field_22763 Z
      // 2e9: aload 0
      // 2ea: ldc_w "Next"
      // 2ed: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2f0: aload 0
      // 2f1: invokedynamic onPress (Ldev/purxiy/loader/fabric/l;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, dev/purxiy/loader/fabric/l.lambda$rebuildSettings$7 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 2f6: invokestatic dev/purxiy/loader/fabric/n.builder (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 2f9: aload 0
      // 2fa: getfield dev/purxiy/loader/fabric/l.left I
      // 2fd: bipush 9
      // 2ff: iadd
      // 300: iload 6
      // 302: iadd
      // 303: iload 5
      // 305: iload 6
      // 307: bipush 20
      // 309: invokevirtual net/minecraft/class_4185$class_7840.method_46434 (IIII)Lnet/minecraft/class_4185$class_7840;
      // 30c: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 30f: invokevirtual dev/purxiy/loader/fabric/l.method_37063 (Lnet/minecraft/class_364;)Lnet/minecraft/class_364;
      // 312: checkcast net/minecraft/class_4185
      // 315: aload 0
      // 316: getfield dev/purxiy/loader/fabric/l.page I
      // 319: iload 2
      // 31a: if_icmpge 321
      // 31d: bipush 1
      // 31e: goto 322
      // 321: bipush 0
      // 322: putfield net/minecraft/class_4185.field_22763 Z
      // 325: aload 0
      // 326: iload 5
      // 328: bipush 25
      // 32a: iadd
      // 32b: putfield dev/purxiy/loader/fabric/l.panelBottom I
      // 32e: return
   }

   private void addChoice(int x, int y, int width, Supplier<class_2561> label, Runnable action) {
      class_4185 widget = FabricCLICK.builder(label.get(), button -> action.run()).method_46434(x, y, width, 20).method_46431();
      this.method_37063(widget);
      this.refresh.add(() -> widget.method_25355(label.get()));
   }

   private void movePage(int offset) {
      this.page += offset;
      this.rebuildSettings();
   }

   public void method_25420(class_332 graphics, int mouseX, int mouseY, float delta) {
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float delta) {
      if (this.dockRight != this.studio.dock().right() || !this.visible.equals(this.visibleSettings())) {
         this.rebuildSettings();
      }

      this.refresh.forEach(Runnable::run);
      dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth canvas = renderer.menuCanvas();
      boolean inPanel = this.inPanel((double)mouseX, (double)mouseY);
      this.frame
         .begin(
            canvas,
            renderer.time(),
            renderer.delta(),
            renderer.fromGui(inPanel ? -100.0 : (double)mouseX),
            renderer.fromGui(inPanel ? -100.0 : (double)mouseY),
            this.pressed
         );
      this.studio.render(this.frame, 1.0F, renderer.fromGui(this.dockRight ? (double)this.left : (double)(this.left + this.panelWidth)));
      graphics.method_25294(this.left, 8, this.left + this.panelWidth, this.panelBottom, -535292893);
      graphics.method_25303(this.field_22793, this.module.name(), this.left + 5, 16, -1385217);

      for (int index = 0; index < this.rows.size(); index++) {
         graphics.method_25303(
            this.field_22793, this.field_22793.method_27523(this.rows.get(index).name(), this.panelWidth / 2 - 8), this.left + 5, 35 + 22 * index, -1976338
         );
      }

      super.method_25394(graphics, mouseX, mouseY, delta);
      if (this.studio.consumeCloseRequest()) {
         this.method_25419();
      }
   }

   private boolean inPanel(double x, double y) {
      return x >= (double)this.left && x < (double)(this.left + this.panelWidth) && y >= 8.0 && y < (double)this.panelBottom;
   }

   private float coordinate(double position) {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(position);
   }

   public boolean method_25402(class_11909 event, boolean repeated) {
      if (this.inPanel(event.comp_4798(), event.comp_4799())) {
         super.method_25402(event, repeated);
         return true;
      } else {
         this.pressed = event.method_74245() == 0;
         return this.studio.mouseDown(this.coordinate(event.comp_4798()), this.coordinate(event.comp_4799()), event.method_74245())
            || super.method_25402(event, repeated);
      }
   }

   public boolean method_25403(class_11909 event, double dx, double dy) {
      if (super.method_25403(event, dx, dy)) {
         return true;
      } else {
         this.studio.mouseDrag(this.coordinate(event.comp_4798()), this.coordinate(event.comp_4799()));
         return this.pressed;
      }
   }

   public boolean method_25406(class_11909 event) {
      super.method_25406(event);
      this.studio.mouseUp(this.coordinate(event.comp_4798()), this.coordinate(event.comp_4799()), event.method_74245());
      this.pressed = false;
      return true;
   }

   public boolean method_25401(double x, double y, double horizontal, double vertical) {
      return this.inPanel(x, y) || this.studio.scroll(this.coordinate(x), this.coordinate(y), vertical);
   }

   public boolean method_25404(class_11908 event) {
      if (this.keyTarget != null) {
         if (event.comp_4795() == 259 || event.comp_4795() == 261) {
            this.keyTarget.set(Integer.valueOf(-1));
         } else if (event.comp_4795() >= 32 && event.comp_4795() <= 348 && event.comp_4795() != 256) {
            this.keyTarget.set(Integer.valueOf(event.comp_4795()));
         }

         this.keyTarget = null;
         return true;
      } else {
         return this.method_25399() instanceof class_342 && event.comp_4795() != 256
            ? super.method_25404(event)
            : this.studio.keyPressed(event.comp_4795()) || super.method_25404(event);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      try {
         ModuleBridge.storeSettings(this.module.id(), this.module.values());
      } catch (IllegalArgumentException | IOException var2) {
         if (this.field_22787.field_1724 != null) {
            this.field_22787.field_1724.method_7353(class_2561.method_43470("Studio settings could not be saved."), false);
         }

         return;
      }

      this.field_22787.method_1507(ModuleBridge.menu());
   }

   public void method_25432() {
      if (this.open) {
         this.open = false;
         this.pressed = false;
         this.studio.setOpen(false);
      }
   }

   private static final class z extends class_357 {
      private final dev.purxiy.core.setting.NumberSetting setting;

      z(int x, int y, int width, dev.purxiy.core.setting.NumberSetting setting) {
         super(x, y, width, 20, class_2561.method_43473(), setting.normalized());
         this.setting = setting;
         this.method_25346();
      }

      void refresh() {
         this.field_22753 = this.setting.normalized();
         this.method_25346();
      }

      protected void method_25346() {
         this.method_25355(class_2561.method_43470(this.setting.display()));
      }

      protected void method_25344() {
         this.setting.setNormalized(this.field_22753);
      }
   }
}
