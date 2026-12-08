package dev.purxiy.features.spotify;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

final class SpotifyISO885913 {
   static final long B;
   private static final long x;
   private static final long m;
   private static final long S;
   private static final float q = 1.2F;
   private static final dev.purxiy.gfx.font.FontResource h;
   @Nullable
   private SpotifyISO885913.Inner_s b;
   @Nullable
   private SpotifyISO885913.Inner_s t;
   private final dev.purxiy.core.asset.AssetHelper_O k = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private List<SpotifyISO885913.Inner_b> G = List.of();
   private float[] M = new float[0];
   private float r = -1.0F;
   private float s = -1.0F;
   @Nullable
   private SpotifyHelper_GQ w;
   private final dev.purxiy.core.asset.AssetHelper_O N = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 170.0F, 26.0F);
   private boolean H;
   private float C = -1.0F;
   private int O = Integer.MIN_VALUE;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;

   static float lineHeight(float var0) {
      return var0 * 1.2F;
   }

   static float reservedHeight(SpotifyISO885913.Inner_h var0) {
      float var1 = 2.0F * lineHeight(var0.O);
      int var2 = Math.max(0, var0.u - 1);
      return var1 + (float)var2 * (lineHeight(var0.h) + var0.T);
   }

   float contentHeight(SpotifyISO885913.Inner_h var1) {
      return this.C < 0.0F ? reservedHeight(var1) : this.C;
   }

   void render(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, SpotifyISO885913.Inner_h var4, SpotifyHelper_A var5, float var6, float var7) {
      long var8 = 136447538534136L;
      long var10 = var8 ^ 42584041498117L;
      long var12 = var8 ^ 100954499451073L;
      long var10001 = var8 ^ 140669772058944L;
      int var14 = (int)((var8 ^ 140669772058944L) >>> 48);
      int var15 = (int)((var8 ^ 140669772058944L) << 16 >>> 48);
      int var16 = (int)(var10001 << 32 >>> 32);
      SpotifyHelper_A.Inner_u var17 = var5.track();
      SpotifyISO885913.Inner_s var18 = var17 == null
         ? null
         : new SpotifyISO885913.Inner_s(
            var17.key() + "|" + var5.lyricsState() + "|" + var5.lyrics().kind(),
            var5.lyrics(),
            var5.lyricsState(),
            var17.title(),
            var17.artist(),
            var17.durationMs()
         );
      this.z(var10, var18, var6);
      SpotifyISO885913.Inner_s var19 = this.b;
      if (var19 != null) {
         float var20 = reservedHeight(var4);
         float var21 = this.k.value();
         var1.pushAlpha(var21);
         if (var19.lyrics().synced() && var19.state() == SpotifyHelper_A.Inner_f.h) {
            this.z(var1, var2, var3, var20, var4, var19, var5, var12, var6, var7);
         } else {
            this.a(var1, var2, (char)var14, (short)var15, var3, var20, var4, var19, var5, var6, var7, var16);
         }

         var1.popAlpha();
      }
   }

   private void z(@Nullable long var1, SpotifyISO885913.Inner_s var3, float var4) {
      boolean var5;
      float var6;
      boolean var8;
      label76: {
         label79: {
            var6 = dev.purxiy.core.asset.AssetMode.HOVER.dt(var4);
            var5 = false;
            SpotifyISO885913.Inner_s var10000 = var3;
            boolean var10001 = var5;
            if (var1 >= 1L) {
               if (!var5) {
                  if (var3 == null) {
                     break label79;
                  }

                  var10000 = this.b;
               }

               var10001 = var5;
            }

            if (!var10001) {
               if (var10000 == null) {
                  break label79;
               }

               var10000 = var3;
            }

            var8 = var10000.key().equals(this.b.key());
            if (var5) {
               break label76;
            }

            if (var8) {
               var8 = true;
               break label76;
            }
         }

         var8 = false;
      }

      boolean var7 = var8;
      var8 = var5;
      if (var1 >= 0L) {
         if (var5) {
            return;
         }

         var8 = var7;
      }

      if (!var8) {
         SpotifyISO885913 var10 = this;
         if (!var5) {
            if (this.b == null) {
               this.b = var3;
               this.k.snap(0.0F);
               this.k.target(1.0F);
               this.H = false;
               this.C = -1.0F;
               return;
            }

            this.t = var3;
            if (var1 >= 1L) {
               dev.purxiy.core.asset.AssetHelper_O var11 = this.k.target(0.0F);
               if (var5) {
                  return;
               }

               var11.update(var6 * 2.2F);
            }

            var10 = this;
         }

         dev.purxiy.core.asset.AssetHelper_O var12 = var10.k;
         if (var1 >= 1L) {
            if (!(var10.k.value() < 0.03F)) {
               return;
            }

            this.b = this.t;
            this.t = null;
            this.H = false;
            short var13 = 12959;
            long var10002 = 5459816691061574860L ^ var1;
            this.O = Integer.MIN_VALUE;
            this.k.snap(0.0F);
            var12 = this.k;
         }

         var12.target(1.0F);
      } else {
         this.b = var3;
         this.t = null;
         this.k.target(1.0F).update(var6 * 1.4F);
      }
   }

   private void z(dev.purxiy.gfx.GfxAlphaDepth param1, float param2, float param3, float param4, SpotifyISO885913.Inner_h param5, SpotifyISO885913.Inner_s param6, SpotifyHelper_A param7, long param8, float param10, float param11) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:488 from source 478_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: lload 8
      // 002: dup2
      // 003: ldc2_w 12603559404973
      // 006: lxor
      // 007: dup2
      // 008: bipush 32
      // 00a: lushr
      // 00b: lstore 12
      // 00d: dup2
      // 00e: bipush 32
      // 010: lshl
      // 011: bipush 32
      // 013: lushr
      // 014: l2i
      // 015: istore 14
      // 017: pop2
      // 018: dup2
      // 019: ldc2_w 115181104757430
      // 01c: lxor
      // 01d: lstore 15
      // 01f: dup2
      // 020: ldc2_w 63798354503639
      // 023: lxor
      // 024: dup2
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 17
      // 02b: dup2
      // 02c: bipush 16
      // 02e: lshl
      // 02f: bipush 48
      // 031: lushr
      // 032: l2i
      // 033: istore 18
      // 035: dup2
      // 036: bipush 32
      // 038: lshl
      // 039: bipush 32
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 19
      // 03f: pop2
      // 040: dup2
      // 041: ldc2_w 112194194587201
      // 044: lxor
      // 045: dup2
      // 046: bipush 32
      // 048: lushr
      // 049: l2i
      // 04a: istore 20
      // 04c: dup2
      // 04d: bipush 32
      // 04f: lshl
      // 050: bipush 48
      // 052: lushr
      // 053: l2i
      // 054: istore 21
      // 056: dup2
      // 057: bipush 48
      // 059: lshl
      // 05a: bipush 48
      // 05c: lushr
      // 05d: l2i
      // 05e: istore 22
      // 060: pop2
      // 061: dup2
      // 062: ldc2_w 37955582813634
      // 065: lxor
      // 066: dup2
      // 067: bipush 32
      // 069: lushr
      // 06a: l2i
      // 06b: istore 23
      // 06d: dup2
      // 06e: bipush 32
      // 070: lshl
      // 071: bipush 48
      // 073: lushr
      // 074: l2i
      // 075: istore 24
      // 077: dup2
      // 078: bipush 48
      // 07a: lshl
      // 07b: bipush 48
      // 07d: lushr
      // 07e: l2i
      // 07f: istore 25
      // 081: pop2
      // 082: pop2
      // 083: bipush 0
      // 084: aload 0
      // 085: iload 23
      // 087: aload 6
      // 089: iload 24
      // 08b: iload 25
      // 08d: i2c
      // 08e: aload 5
      // 090: invokevirtual dev/purxiy/features/spotify/f.m (ILdev/purxiy/features/spotify/f$s;ICLdev/purxiy/features/spotify/f$h;)V
      // 093: istore 26
      // 095: aload 0
      // 096: getfield dev/purxiy/features/spotify/f.G Ljava/util/List;
      // 099: astore 27
      // 09b: aload 27
      // 09d: invokeinterface java/util/List.isEmpty ()Z 1
      // 0a2: ifeq 0a6
      // 0a5: return
      // 0a6: aload 7
      // 0a8: invokevirtual dev/purxiy/features/spotify/a.lyricsTime ()D
      // 0ab: dstore 28
      // 0ad: aload 0
      // 0ae: dload 28
      // 0b0: ldc2_w 160.0
      // 0b3: dadd
      // 0b4: iload 20
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: iload 21
      // 0ba: iload 22
      // 0bc: i2s
      // 0bd: invokevirtual dev/purxiy/features/spotify/f.U (IDIS)I
      // 0c0: istore 30
      // 0c2: fconst_1
      // 0c3: getstatic dev/purxiy/a/c.MENU Ldev/purxiy/a/c;
      // 0c6: fload 10
      // 0c8: invokevirtual dev/purxiy/a/c.dt (F)F
      // 0cb: fneg
      // 0cc: ldc_w 11.0
      // 0cf: fmul
      // 0d0: f2d
      // 0d1: invokestatic java/lang/Math.exp (D)D
      // 0d4: d2f
      // 0d5: fsub
      // 0d6: fstore 31
      // 0d8: aload 27
      // 0da: invokeinterface java/util/List.size ()I 1
      // 0df: newarray 6
      // 0e1: astore 32
      // 0e3: aload 27
      // 0e5: invokeinterface java/util/List.size ()I 1
      // 0ea: newarray 6
      // 0ec: astore 33
      // 0ee: fconst_0
      // 0ef: fstore 34
      // 0f1: bipush 0
      // 0f2: istore 35
      // 0f4: iload 35
      // 0f6: aload 27
      // 0f8: invokeinterface java/util/List.size ()I 1
      // 0fd: if_icmpge 1e9
      // 100: aload 27
      // 102: iload 35
      // 104: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 109: checkcast dev/purxiy/features/spotify/f$b
      // 10c: astore 36
      // 10e: iload 26
      // 110: lload 8
      // 112: lconst_0
      // 113: lcmp
      // 114: ifle 11c
      // 117: ifne 209
      // 11a: iload 35
      // 11c: iload 30
      // 11e: if_icmpne 125
      // 121: fconst_1
      // 122: goto 126
      // 125: fconst_0
      // 126: fstore 37
      // 128: aload 0
      // 129: iload 26
      // 12b: ifne 151
      // 12e: getfield dev/purxiy/features/spotify/f.H Z
      // 131: lload 8
      // 133: lconst_0
      // 134: lcmp
      // 135: ifle 14d
      // 138: ifne 150
      // 13b: aload 0
      // 13c: lload 8
      // 13e: lconst_1
      // 13f: lcmp
      // 140: iflt 168
      // 143: getfield dev/purxiy/features/spotify/f.M [F
      // 146: iload 35
      // 148: fload 37
      // 14a: fastore
      // 14b: iload 26
      // 14d: ifeq 167
      // 150: aload 0
      // 151: getfield dev/purxiy/features/spotify/f.M [F
      // 154: iload 35
      // 156: dup2
      // 157: faload
      // 158: fload 37
      // 15a: aload 0
      // 15b: getfield dev/purxiy/features/spotify/f.M [F
      // 15e: iload 35
      // 160: faload
      // 161: fsub
      // 162: fload 31
      // 164: fmul
      // 165: fadd
      // 166: fastore
      // 167: aload 0
      // 168: getfield dev/purxiy/features/spotify/f.M [F
      // 16b: iload 35
      // 16d: faload
      // 16e: fstore 38
      // 170: aload 5
      // 172: getfield dev/purxiy/features/spotify/f$h.h F
      // 175: aload 5
      // 177: getfield dev/purxiy/features/spotify/f$h.O F
      // 17a: aload 5
      // 17c: getfield dev/purxiy/features/spotify/f$h.h F
      // 17f: fsub
      // 180: fload 38
      // 182: fmul
      // 183: fadd
      // 184: fstore 39
      // 186: aload 32
      // 188: iload 35
      // 18a: aload 36
      // 18c: iload 26
      // 18e: ifne 1a7
      // 191: invokevirtual dev/purxiy/features/spotify/f$b.isBreak ()Z
      // 194: ifeq 1a5
      // 197: fload 38
      // 199: aload 5
      // 19b: getfield dev/purxiy/features/spotify/f$h.O F
      // 19e: invokestatic dev/purxiy/features/spotify/f.lineHeight (F)F
      // 1a1: fmul
      // 1a2: goto 1b6
      // 1a5: aload 36
      // 1a7: invokevirtual dev/purxiy/features/spotify/f$b.rows ()Ljava/util/List;
      // 1aa: invokeinterface java/util/List.size ()I 1
      // 1af: i2f
      // 1b0: fload 39
      // 1b2: invokestatic dev/purxiy/features/spotify/f.lineHeight (F)F
      // 1b5: fmul
      // 1b6: fastore
      // 1b7: aload 33
      // 1b9: iload 35
      // 1bb: fload 34
      // 1bd: fastore
      // 1be: fload 34
      // 1c0: aload 32
      // 1c2: iload 35
      // 1c4: faload
      // 1c5: aload 36
      // 1c7: invokevirtual dev/purxiy/features/spotify/f$b.isBreak ()Z
      // 1ca: ifeq 1d8
      // 1cd: aload 5
      // 1cf: getfield dev/purxiy/features/spotify/f$h.T F
      // 1d2: fload 38
      // 1d4: fmul
      // 1d5: goto 1dd
      // 1d8: aload 5
      // 1da: getfield dev/purxiy/features/spotify/f$h.T F
      // 1dd: fadd
      // 1de: fadd
      // 1df: fstore 34
      // 1e1: iload 26
      // 1e3: iinc 35 1
      // 1e6: ifeq 0f4
      // 1e9: lload 8
      // 1eb: lconst_1
      // 1ec: lcmp
      // 1ed: ifle 209
      // 1f0: aload 5
      // 1f2: getfield dev/purxiy/features/spotify/f$h.u I
      // 1f5: iload 26
      // 1f7: lload 8
      // 1f9: lconst_0
      // 1fa: lcmp
      // 1fb: iflt 202
      // 1fe: ifne 206
      // 201: bipush 3
      // 202: if_icmplt 209
      // 205: bipush 1
      // 206: goto 20a
      // 209: bipush 0
      // 20a: istore 35
      // 20c: bipush 0
      // 20d: iload 30
      // 20f: invokestatic java/lang/Math.max (II)I
      // 212: istore 36
      // 214: bipush -1
      // 215: istore 37
      // 217: iload 36
      // 219: bipush 1
      // 21a: isub
      // 21b: istore 38
      // 21d: iload 35
      // 21f: ifeq 25f
      // 222: iload 38
      // 224: iload 26
      // 226: lload 8
      // 228: lconst_0
      // 229: lcmp
      // 22a: iflt 232
      // 22d: ifne 26d
      // 230: iload 26
      // 232: ifne 26d
      // 235: iflt 25f
      // 238: iload 37
      // 23a: iload 26
      // 23c: ifne 26d
      // 23f: ifge 25f
      // 242: aload 32
      // 244: iload 38
      // 246: faload
      // 247: ldc_w 0.5
      // 24a: fcmpl
      // 24b: iload 26
      // 24d: ifne 255
      // 250: iflt 257
      // 253: iload 38
      // 255: istore 37
      // 257: iinc 38 -1
      // 25a: iload 26
      // 25c: ifeq 21d
      // 25f: bipush -1
      // 260: istore 38
      // 262: lload 8
      // 264: lconst_1
      // 265: lcmp
      // 266: ifle 242
      // 269: iload 36
      // 26b: bipush 1
      // 26c: iadd
      // 26d: istore 39
      // 26f: iload 39
      // 271: aload 27
      // 273: invokeinterface java/util/List.size ()I 1
      // 278: if_icmpge 2a9
      // 27b: iload 38
      // 27d: iload 26
      // 27f: lload 8
      // 281: lconst_1
      // 282: lcmp
      // 283: ifle 297
      // 286: ifne 295
      // 289: ifge 2a9
      // 28c: aload 32
      // 28e: iload 39
      // 290: faload
      // 291: ldc_w 0.5
      // 294: fcmpl
      // 295: iload 26
      // 297: ifne 29f
      // 29a: iflt 2a1
      // 29d: iload 39
      // 29f: istore 38
      // 2a1: iinc 39 1
      // 2a4: iload 26
      // 2a6: ifeq 26f
      // 2a9: aload 32
      // 2ab: lload 8
      // 2ad: lconst_1
      // 2ae: lcmp
      // 2af: iflt 28e
      // 2b2: iload 36
      // 2b4: faload
      // 2b5: iload 38
      // 2b7: iflt 2c8
      // 2ba: aload 5
      // 2bc: getfield dev/purxiy/features/spotify/f$h.T F
      // 2bf: aload 32
      // 2c1: iload 38
      // 2c3: faload
      // 2c4: fadd
      // 2c5: goto 2c9
      // 2c8: fconst_0
      // 2c9: fadd
      // 2ca: fstore 39
      // 2cc: iload 37
      // 2ce: iload 26
      // 2d0: ifne 2f8
      // 2d3: iflt 2f6
      // 2d6: aload 33
      // 2d8: iload 36
      // 2da: faload
      // 2db: aload 33
      // 2dd: iload 37
      // 2df: faload
      // 2e0: fsub
      // 2e1: fload 39
      // 2e3: fadd
      // 2e4: fload 4
      // 2e6: ldc_w 0.5
      // 2e9: fadd
      // 2ea: fcmpl
      // 2eb: iload 26
      // 2ed: ifne 2f8
      // 2f0: ifle 2f6
      // 2f3: bipush -1
      // 2f4: istore 37
      // 2f6: iload 37
      // 2f8: iflt 309
      // 2fb: aload 33
      // 2fd: iload 36
      // 2ff: faload
      // 300: aload 33
      // 302: iload 37
      // 304: faload
      // 305: fsub
      // 306: goto 30a
      // 309: fconst_0
      // 30a: fstore 40
      // 30c: iload 26
      // 30e: aload 33
      // 310: iload 36
      // 312: faload
      // 313: fload 40
      // 315: fsub
      // 316: fstore 41
      // 318: lload 8
      // 31a: lconst_1
      // 31b: lcmp
      // 31c: ifle 35a
      // 31f: ifne 358
      // 322: aload 0
      // 323: lload 8
      // 325: lconst_0
      // 326: lcmp
      // 327: ifle 354
      // 32a: getfield dev/purxiy/features/spotify/f.H Z
      // 32d: ifeq 349
      // 330: aload 0
      // 331: iload 26
      // 333: ifne 35e
      // 336: getfield dev/purxiy/features/spotify/f.O I
      // 339: sipush 3616
      // 33c: ldc2_w 4709471638384926385
      // 33f: lload 8
      // 341: lxor
      // 342: pop2
      // 343: pop
      // 344: ldc -2147483648
      // 346: if_icmpne 35d
      // 349: aload 0
      // 34a: getfield dev/purxiy/features/spotify/f.N Ldev/purxiy/a/o;
      // 34d: fload 41
      // 34f: invokevirtual dev/purxiy/a/o.snap (F)Ldev/purxiy/a/o;
      // 352: pop
      // 353: aload 0
      // 354: bipush 1
      // 355: putfield dev/purxiy/features/spotify/f.H Z
      // 358: iload 26
      // 35a: ifeq 372
      // 35d: aload 0
      // 35e: getfield dev/purxiy/features/spotify/f.N Ldev/purxiy/a/o;
      // 361: fload 41
      // 363: invokevirtual dev/purxiy/a/o.target (F)Ldev/purxiy/a/o;
      // 366: getstatic dev/purxiy/a/c.MENU Ldev/purxiy/a/c;
      // 369: fload 10
      // 36b: invokevirtual dev/purxiy/a/c.dt (F)F
      // 36e: invokevirtual dev/purxiy/a/o.update (F)F
      // 371: pop
      // 372: aload 0
      // 373: iload 30
      // 375: putfield dev/purxiy/features/spotify/f.O I
      // 378: aload 0
      // 379: getfield dev/purxiy/features/spotify/f.N Ldev/purxiy/a/o;
      // 37c: invokevirtual dev/purxiy/a/o.value ()F
      // 37f: fstore 42
      // 381: fload 40
      // 383: fstore 43
      // 385: iload 37
      // 387: iload 26
      // 389: ifne 390
      // 38c: iflt 393
      // 38f: bipush 1
      // 390: goto 394
      // 393: bipush 0
      // 394: istore 44
      // 396: iload 44
      // 398: istore 45
      // 39a: iload 36
      // 39c: istore 46
      // 39e: iload 46
      // 3a0: aload 27
      // 3a2: invokeinterface java/util/List.size ()I 1
      // 3a7: if_icmpge 40f
      // 3aa: iload 44
      // 3ac: iload 26
      // 3ae: lload 8
      // 3b0: lconst_0
      // 3b1: lcmp
      // 3b2: iflt 3ba
      // 3b5: ifne 45c
      // 3b8: iload 26
      // 3ba: lload 8
      // 3bc: lconst_1
      // 3bd: lcmp
      // 3be: iflt 3c9
      // 3c1: ifne 3da
      // 3c4: aload 5
      // 3c6: getfield dev/purxiy/features/spotify/f$h.u I
      // 3c9: if_icmpge 40f
      // 3cc: aload 32
      // 3ce: iload 46
      // 3d0: faload
      // 3d1: iload 26
      // 3d3: ifne 3eb
      // 3d6: ldc_w 0.5
      // 3d9: fcmpg
      // 3da: ifge 3e9
      // 3dd: iload 26
      // 3df: lload 8
      // 3e1: lconst_0
      // 3e2: lcmp
      // 3e3: iflt 40c
      // 3e6: ifeq 407
      // 3e9: fload 43
      // 3eb: aload 32
      // 3ed: iload 46
      // 3ef: faload
      // 3f0: iload 44
      // 3f2: iload 45
      // 3f4: if_icmple 3ff
      // 3f7: aload 5
      // 3f9: getfield dev/purxiy/features/spotify/f$h.T F
      // 3fc: goto 400
      // 3ff: fconst_0
      // 400: fadd
      // 401: fadd
      // 402: fstore 43
      // 404: iinc 44 1
      // 407: iinc 46 1
      // 40a: iload 26
      // 40c: ifeq 39e
      // 40f: lload 8
      // 411: lconst_0
      // 412: lcmp
      // 413: ifle 46b
      // 416: fload 4
      // 418: aload 5
      // 41a: getfield dev/purxiy/features/spotify/f$h.O F
      // 41d: invokestatic dev/purxiy/features/spotify/f.lineHeight (F)F
      // 420: fload 43
      // 422: invokestatic java/lang/Math.max (FF)F
      // 425: invokestatic java/lang/Math.min (FF)F
      // 428: fstore 43
      // 42a: aload 0
      // 42b: aload 0
      // 42c: iload 26
      // 42e: ifne 446
      // 431: getfield dev/purxiy/features/spotify/f.C F
      // 434: lload 8
      // 436: lconst_1
      // 437: lcmp
      // 438: ifle 442
      // 43b: fconst_0
      // 43c: fcmpg
      // 43d: ifge 445
      // 440: fload 43
      // 442: goto 454
      // 445: aload 0
      // 446: getfield dev/purxiy/features/spotify/f.C F
      // 449: fload 43
      // 44b: aload 0
      // 44c: getfield dev/purxiy/features/spotify/f.C F
      // 44f: fsub
      // 450: fload 31
      // 452: fmul
      // 453: fadd
      // 454: putfield dev/purxiy/features/spotify/f.C F
      // 457: aload 5
      // 459: getfield dev/purxiy/features/spotify/f$h.z Z
      // 45c: ifeq 46b
      // 45f: fload 3
      // 460: fload 4
      // 462: fadd
      // 463: aload 0
      // 464: getfield dev/purxiy/features/spotify/f.C F
      // 467: fsub
      // 468: goto 46c
      // 46b: fload 3
      // 46c: fstore 46
      // 46e: fload 46
      // 470: aload 0
      // 471: getfield dev/purxiy/features/spotify/f.C F
      // 474: fadd
      // 475: fstore 47
      // 477: aload 1
      // 478: fload 2
      // 479: ldc_w 16.0
      // 47c: fsub
      // 47d: fload 46
      // 47f: fconst_2
      // 480: fsub
      // 481: aload 5
      // 483: getfield dev/purxiy/features/spotify/f$h.r F
      // 486: ldc_w 32.0
      // 489: fadd
      // 48a: aload 0
      // 48b: getfield dev/purxiy/features/spotify/f.C F
      // 48e: ldc_w 4.0
      // 491: fadd
      // 492: invokevirtual dev/purxiy/x/p.pushClip (FFFF)V
      // 495: bipush 0
      // 496: istore 48
      // 498: bipush 0
      // 499: istore 49
      // 49b: iload 49
      // 49d: aload 27
      // 49f: invokeinterface java/util/List.size ()I 1
      // 4a4: if_icmpge 6e0
      // 4a7: aload 27
      // 4a9: iload 49
      // 4ab: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 4b0: checkcast dev/purxiy/features/spotify/f$b
      // 4b3: astore 50
      // 4b5: iload 26
      // 4b7: aload 32
      // 4b9: iload 49
      // 4bb: faload
      // 4bc: fstore 51
      // 4be: ifne 6eb
      // 4c1: fload 46
      // 4c3: aload 33
      // 4c5: iload 49
      // 4c7: faload
      // 4c8: fadd
      // 4c9: fload 42
      // 4cb: fsub
      // 4cc: fstore 52
      // 4ce: iload 49
      // 4d0: iload 26
      // 4d2: lload 8
      // 4d4: lconst_0
      // 4d5: lcmp
      // 4d6: iflt 4de
      // 4d9: ifne 50b
      // 4dc: iload 36
      // 4de: if_icmple 4f9
      // 4e1: fload 51
      // 4e3: iload 26
      // 4e5: lload 8
      // 4e7: lconst_0
      // 4e8: lcmp
      // 4e9: iflt 4fd
      // 4ec: ifne 4fb
      // 4ef: ldc_w 0.5
      // 4f2: fcmpl
      // 4f3: ifle 4f9
      // 4f6: iinc 48 1
      // 4f9: fload 51
      // 4fb: iload 26
      // 4fd: lload 8
      // 4ff: lconst_1
      // 500: lcmp
      // 501: iflt 515
      // 504: ifne 513
      // 507: ldc_w 0.5
      // 50a: fcmpg
      // 50b: iflt 6d8
      // 50e: fload 52
      // 510: fload 51
      // 512: fadd
      // 513: iload 26
      // 515: lload 8
      // 517: lconst_0
      // 518: lcmp
      // 519: iflt 532
      // 51c: ifne 530
      // 51f: fload 46
      // 521: fconst_1
      // 522: fsub
      // 523: fcmpg
      // 524: lload 8
      // 526: lconst_0
      // 527: lcmp
      // 528: ifle 6dd
      // 52b: iflt 6d8
      // 52e: fload 52
      // 530: iload 26
      // 532: ifne 557
      // 535: fload 47
      // 537: fconst_1
      // 538: fadd
      // 539: fcmpl
      // 53a: lload 8
      // 53c: lconst_1
      // 53d: lcmp
      // 53e: iflt 546
      // 541: ifle 550
      // 544: iload 26
      // 546: lload 8
      // 548: lconst_0
      // 549: lcmp
      // 54a: ifle 6dd
      // 54d: ifeq 6d8
      // 550: aload 0
      // 551: getfield dev/purxiy/features/spotify/f.M [F
      // 554: iload 49
      // 556: faload
      // 557: fstore 53
      // 559: iload 49
      // 55b: iload 26
      // 55d: lload 8
      // 55f: lconst_1
      // 560: lcmp
      // 561: ifle 570
      // 564: ifne 56e
      // 567: iload 36
      // 569: if_icmplt 587
      // 56c: iload 30
      // 56e: iload 26
      // 570: ifne 593
      // 573: ifge 591
      // 576: iload 49
      // 578: iload 26
      // 57a: lload 8
      // 57c: lconst_1
      // 57d: lcmp
      // 57e: ifle 595
      // 581: ifne 593
      // 584: ifge 591
      // 587: ldc_w 0.34
      // 58a: fstore 54
      // 58c: iload 26
      // 58e: ifeq 5cd
      // 591: iload 49
      // 593: iload 26
      // 595: lload 8
      // 597: lconst_0
      // 598: lcmp
      // 599: ifle 5a1
      // 59c: ifne 5a6
      // 59f: iload 36
      // 5a1: if_icmpne 5b8
      // 5a4: iload 30
      // 5a6: iflt 5b8
      // 5a9: fconst_1
      // 5aa: lload 8
      // 5ac: lconst_0
      // 5ad: lcmp
      // 5ae: ifle 5cb
      // 5b1: fstore 54
      // 5b3: iload 26
      // 5b5: ifeq 5cd
      // 5b8: ldc_w 0.12
      // 5bb: ldc_w 0.6
      // 5be: ldc_w 0.16
      // 5c1: iload 48
      // 5c3: bipush 1
      // 5c4: isub
      // 5c5: i2f
      // 5c6: fmul
      // 5c7: fsub
      // 5c8: invokestatic java/lang/Math.max (FF)F
      // 5cb: fstore 54
      // 5cd: fconst_1
      // 5ce: fload 54
      // 5d0: aload 5
      // 5d2: getfield dev/purxiy/features/spotify/f$h.y F
      // 5d5: fmul
      // 5d6: invokestatic java/lang/Math.min (FF)F
      // 5d9: fconst_1
      // 5da: fconst_1
      // 5db: fload 54
      // 5dd: aload 5
      // 5df: getfield dev/purxiy/features/spotify/f$h.y F
      // 5e2: fmul
      // 5e3: invokestatic java/lang/Math.min (FF)F
      // 5e6: fsub
      // 5e7: fload 53
      // 5e9: fmul
      // 5ea: fadd
      // 5eb: fstore 55
      // 5ed: fload 55
      // 5ef: lload 8
      // 5f1: lconst_0
      // 5f2: lcmp
      // 5f3: iflt 66a
      // 5f6: fload 52
      // 5f8: fload 51
      // 5fa: fadd
      // 5fb: fload 46
      // 5fd: fsub
      // 5fe: iload 26
      // 600: ifne 669
      // 603: fconst_1
      // 604: fload 51
      // 606: ldc_w 0.8
      // 609: fmul
      // 60a: invokestatic java/lang/Math.max (FF)F
      // 60d: fdiv
      // 60e: lload 12
      // 610: dup2_x1
      // 611: pop2
      // 612: iload 14
      // 614: swap
      // 615: invokestatic dev/purxiy/features/spotify/f.F (JIF)F
      // 618: fmul
      // 619: fstore 55
      // 61b: fload 55
      // 61d: fload 47
      // 61f: lload 8
      // 621: lconst_0
      // 622: lcmp
      // 623: iflt 666
      // 626: fload 52
      // 628: fsub
      // 629: fconst_1
      // 62a: fload 51
      // 62c: ldc_w 0.8
      // 62f: fmul
      // 630: invokestatic java/lang/Math.max (FF)F
      // 633: fdiv
      // 634: lload 12
      // 636: dup2_x1
      // 637: pop2
      // 638: iload 14
      // 63a: swap
      // 63b: invokestatic dev/purxiy/features/spotify/f.F (JIF)F
      // 63e: fmul
      // 63f: fstore 55
      // 641: fload 55
      // 643: ldc_w 0.01
      // 646: fcmpg
      // 647: ifgt 656
      // 64a: iload 26
      // 64c: lload 8
      // 64e: lconst_0
      // 64f: lcmp
      // 650: iflt 6dd
      // 653: ifeq 6d8
      // 656: aload 5
      // 658: getfield dev/purxiy/features/spotify/f$h.h F
      // 65b: aload 5
      // 65d: getfield dev/purxiy/features/spotify/f$h.O F
      // 660: aload 5
      // 662: getfield dev/purxiy/features/spotify/f$h.h F
      // 665: fsub
      // 666: fload 53
      // 668: fmul
      // 669: fadd
      // 66a: fstore 56
      // 66c: iload 26
      // 66e: lload 8
      // 670: lconst_1
      // 671: lcmp
      // 672: iflt 69e
      // 675: ifne 69c
      // 678: aload 50
      // 67a: invokevirtual dev/purxiy/features/spotify/f$b.isBreak ()Z
      // 67d: ifeq 6a8
      // 680: aload 0
      // 681: aload 1
      // 682: fload 2
      // 683: iload 17
      // 685: i2s
      // 686: fload 52
      // 688: iload 18
      // 68a: i2s
      // 68b: aload 5
      // 68d: aload 50
      // 68f: aload 7
      // 691: iload 19
      // 693: fload 53
      // 695: fload 55
      // 697: fload 11
      // 699: invokevirtual dev/purxiy/features/spotify/f.X (Ldev/purxiy/x/p;FSFSLdev/purxiy/features/spotify/f$h;Ldev/purxiy/features/spotify/f$b;Ldev/purxiy/features/spotify/a;IFFF)V
      // 69c: iload 26
      // 69e: lload 8
      // 6a0: lconst_1
      // 6a1: lcmp
      // 6a2: ifle 6dd
      // 6a5: ifeq 6d8
      // 6a8: aload 0
      // 6a9: aload 1
      // 6aa: fload 2
      // 6ab: fload 52
      // 6ad: aload 5
      // 6af: aload 50
      // 6b1: fload 56
      // 6b3: fload 53
      // 6b5: fload 55
      // 6b7: iload 49
      // 6b9: iload 26
      // 6bb: lload 8
      // 6bd: lconst_0
      // 6be: lcmp
      // 6bf: iflt 6c7
      // 6c2: ifne 6cb
      // 6c5: iload 30
      // 6c7: if_icmpne 6ce
      // 6ca: bipush 1
      // 6cb: goto 6cf
      // 6ce: bipush 0
      // 6cf: aload 7
      // 6d1: lload 15
      // 6d3: dup2_x2
      // 6d4: pop2
      // 6d5: invokevirtual dev/purxiy/features/spotify/f.D (Ldev/purxiy/x/p;FFLdev/purxiy/features/spotify/f$h;Ldev/purxiy/features/spotify/f$b;FFFJZLdev/purxiy/features/spotify/a;)V
      // 6d8: iinc 49 1
      // 6db: iload 26
      // 6dd: ifeq 49b
      // 6e0: lload 8
      // 6e2: lconst_1
      // 6e3: lcmp
      // 6e4: ifle 6eb
      // 6e7: aload 1
      // 6e8: invokevirtual dev/purxiy/x/p.popClip ()V
      // 6eb: return
   }

   private void D(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, SpotifyISO885913.Inner_h var4, SpotifyISO885913.Inner_b var5, float var6, float var7, float var8, long var9, boolean var11, SpotifyHelper_A var12) {
      long var13 = var9 ^ 1494734701393L;
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.N(var1, var2, var13, var3, var4, var5, var6, var7, var8, var11, var12);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void N(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5, SpotifyISO885913.Inner_h var6, SpotifyISO885913.Inner_b var7, float var8, float var9, float var10, boolean var11, SpotifyHelper_A var12) {
      boolean var31 = false;
      long var13;
      long var15;
      boolean var17;
      float var18;
      float var19;
      int var20;
      float var27;
      label90: {
         label89: {
            var13 = var3 ^ 42324539407832L;
            var15 = var3 ^ 82956012035302L;
            var18 = var2 + var6.r * var6.o.factor;
            var19 = lineHeight(var8);
            short var10001 = 31244;
            long var10002 = 4401971294040511346L ^ var3;
            var20 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-3292180), -1, var9);
            var17 = false;
            boolean var10000 = var11;
            if (!var17) {
               if (!var11) {
                  break label89;
               }

               var10000 = var6.I;
            }

            if (var10000) {
               var27 = dev.purxiy.features.spotify.SpotifyISO885914.position(var7.line(), var7.end(), (long)var12.lyricsTime());
               break label90;
            }
         }

         var27 = -1.0F;
      }

      float var21 = var27;
      int var22 = 0;

      while (var22 < var7.rows().size()) {
         String var23 = var7.rows().get(var22);
         float var24 = var5 + (float)var22 * var19 + (var19 - var8) * 0.5F;
         SpotifyISO885913.Inner_h var28 = var6;
         boolean var32 = var17;
         if (var3 >= 0L) {
            if (!var17) {
               if (var6.U > 0.0F) {
                  a(var1, var18, var24, h.width(var23, var8), var15, var8, var6, var10);
               }

               var28 = var6;
            }

            var32 = var17;
         }

         if (!var32) {
            if (var28.b) {
               float var10004 = var24 + var8 * 0.06F;
               short var10006 = 12662;
               long var10007 = 5672001087617243140L ^ var3;
               var1.textGlow(h, var23, var18, var10004, var8, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.6F * var10), var6.o, dev.purxiy.gfx.font.FontMode.TOP, 0.0F, 0.7F, 2.2F);
            }

            var28 = var6;
         }

         label97: {
            label94: {
               int var29 = ((var28.x) ? 1 : 0);
               if (!var17) {
                  label69: {
                     label68: {
                        if (var28.x) {
                           var27 = var9;
                           var32 = var17;
                           if (var3 <= 1L) {
                              break label69;
                           }

                           if (var17) {
                              break label68;
                           }

                           if (var9 > 0.02F) {
                              var1.textGlow(
                                 h,
                                 var23,
                                 var18,
                                 var24,
                                 var8,
                                 dev.purxiy.gfx.GfxHelper_L.withAlpha(var6.l, 0.34F * var9 * var10),
                                 var6.o,
                                 dev.purxiy.gfx.font.FontMode.TOP,
                                 0.0F,
                                 0.45F,
                                 3.2F
                              );
                           }
                        }

                        var27 = var21;
                     }

                     var32 = var17;
                  }

                  if (var32) {
                     break label94;
                  }

                  float var36;
                  var29 = (var36 = var27 - 0.0F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
               }

               if (var29 >= 0) {
                  float var25 = var18 - h.width(var23, var8) * var6.o.factor;
                  var31 = var17;
                  float var26 = D(var23, var21 - (float)var7.rowStarts()[var22], var13, var25, var8);
                  if (var3 < 0L) {
                     break label97;
                  }

                  dev.purxiy.gfx.font.FontResource var34 = h;
                  int var35 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var10);
                  short var10008 = 12704;
                  long var10009 = 152463767973992669L ^ var3;
                  var1.textSweep(
                     var34,
                     var23,
                     var18,
                     var24,
                     var8,
                     var35,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1647105), Math.min(1.0F, 0.46F * var6.y) * var10),
                     var26,
                     var8 * 0.9F,
                     var6.o,
                     dev.purxiy.gfx.font.FontMode.TOP,
                     0.0F
                  );
                  if (!var17) {
                     break label94;
                  }
               }

               var1.text(h, var23, var18, var24, var8, dev.purxiy.gfx.GfxHelper_L.withAlpha(var20, var10), var6.o, dev.purxiy.gfx.font.FontMode.TOP, 0.0F);
            }

            var22++;
            var31 = var17;
         }

         if (var31) {
            break;
         }
      }
   }

   private static void a(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, long var4, float var6, SpotifyISO885913.Inner_h var7, float var8) {
      float var9 = var1 - var3 * var7.o.factor;
      float var10001 = var9 - var6 * 0.5F;
      float var10002 = var2 - var6 * 0.14F;
      float var10003 = var3 + var6;
      float var10004 = var6 * 1.28F;
      float var10005 = var6 * 0.64F;
      float var10006 = var6 * 1.6F;
      short var10007 = 23275;
      long var10008 = 724469864715775858L ^ var4;
      var0.shadow(var10001, var10002, var10003, var10004, var10005, var10006, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-15857632), 0.5F * var7.U * var8));
   }

   private static float D(String var0, float var1, long var2, float var4, float var5) {
      boolean var6 = false;
      if (var1 <= 0.0F) {
         return var4 - var5 * 2.0F;
      } else {
         float var10000;
         label24: {
            var10000 = var1;
            int var10001 = 0;
            if (var2 > 1L) {
               if (false) {
                  break label24;
               }

               var10001 = var0.length();
            }

            if (var1 >= (float)var10001) {
               return var4 + h.width(var0, var5) + var5 * 2.0F;
            }

            var10000 = var1;
         }

         int var7 = (int)var10000;
         float var8 = h.width(var0.substring(0, var7), var5);
         float var9 = h.width(var0.substring(var7, var7 + 1), var5);
         return var4 + var8 + var9 * (var1 - (float)var7);
      }
   }

   private void X(
      dev.purxiy.gfx.GfxAlphaDepth var1, float var2, short var3, float var4, short var5, SpotifyISO885913.Inner_h var6, SpotifyISO885913.Inner_b var7, SpotifyHelper_A var8, int var9, float var10, float var11, float var12
   ) {
      long var13 = (long)var3 << 48 | (long)var5 << 48 >>> 16 | (long)var9 << 32 >>> 32;
      long var15 = (var13 ^ 54358329754234L) >>> 32;
      int var17 = (int)((var13 ^ 54358329754234L) << 32 >>> 32);
      long var18 = var13 ^ 27389813064406L;
      double var21 = var8.lyricsTime();
      float var23 = F(var15, var17, (float)((var21 - (double)var7.start()) / (double)Math.max(1L, var7.end() - var7.start())));
      float var24 = F(var15, var17, (float)(((double)var7.end() - var21) / 350.0));
      boolean var20 = false;
      float var25 = var6.O;
      float var26 = lineHeight(var25) * var10;
      float var27 = var4 + var26 * 0.5F;
      float var28 = var25 * 0.62F;
      float var29 = var25 * 0.15F;
      float var30 = 1.0F + 0.07F * (float)Math.sin((double)var12 * 2.6) + 0.16F * var8.level();
      float var31 = var28 * 2.0F + var29 * 2.0F;
      float var32 = var2 + var6.r * var6.o.factor - var31 * var6.o.factor + var29;
      float var40;
      int var10000 = (var40 = var6.U - 0.0F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
      if (!var20) {
         if (var10000 > 0) {
            a(var1, var2 + var6.r * var6.o.factor, var27 - var25 * 0.5F, var31, var18, var25, var6, var11 * var10);
         }

         var10000 = 0;
      }

      int var33 = var10000;

      while (var33 < 3) {
         float var35;
         float var36;
         int var37;
         label43: {
            float var34 = F(var15, var17, var23 * 3.0F - (float)var33);
            var35 = var29 * var30 * var10 * (0.55F + 0.45F * var24) * (0.86F + 0.14F * var34);
            long var10001 = 4173990585100838249L ^ var13;
            var36 = var32 + (float)var33 * var28;
            var37 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(4645, var10001)), -1, var34);
            SpotifyISO885913.Inner_h var38 = var6;
            if (!var20) {
               label51: {
                  var10000 = ((var6.x) ? 1 : 0);
                  if (var5 > 0) {
                     if (!var6.x) {
                        break label51;
                     }

                     float var41;
                     var10000 = (var41 = var34 - 0.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                  }

                  if (var20) {
                     break label43;
                  }

                  if (var10000 > 0) {
                     var1.glowCircle(var36, var27, var35, var35 * 2.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var6.l, 0.35F * var34 * var11 * var10));
                  }
               }

               var38 = var6;
            }

            var10000 = ((var38.b) ? 1 : 0);
         }

         if (var10000 != 0) {
            var1.softCircle(
               var36, var27 + var35 * 0.2F, var35 * 1.2F, var35 * 1.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(13716, 2276761634072494800L ^ var13), 0.35F * var11)
            );
         }

         var1.circle(var36, var27, var35, dev.purxiy.gfx.GfxHelper_L.fade(var37, var11 * var24));
         var33++;
         if (var20) {
            break;
         }
      }
   }

   private void a(
      dev.purxiy.gfx.GfxAlphaDepth var1, float var2, char var3, short var4, float var5, float var6, SpotifyISO885913.Inner_h var7, SpotifyISO885913.Inner_s var8, SpotifyHelper_A var9, float var10, float var11, int var12
   ) {
      dev.purxiy.gfx.font.FontResource var45 = null;
      dev.purxiy.gfx.GfxAlphaDepth var44 = null;
      long var13 = (long)var3 << 48 | (long)var4 << 48 >>> 16 | (long)var12 << 32 >>> 32;
      long var15 = var13 ^ 7483721170048L;
      boolean var17 = false;

      String var18;
      String var42;
      label77: {
         var18 = switch (var8.state()) {
            case i -> a(282849060 - 28336, -282849060 - -24539, (int)var13) + ".".repeat(1 + (int)(var11 * 2.5F) % 3);
            case Z -> a(282849060 - 28340, -282849060 - -7019, (int)var13);
            case h -> {
               int var10000 = 0;
               if (var12 >= 0) {
                  switch (var8.lyrics().kind()) {
                     case I:
                        yield a(282849060 - 28326, 282849060 - 766, (int)var13);
                     case g:
                        yield a(282849060 - 28339, -282849060 - -7262, (int)var13);
                     default:
                        var10000 = 282849060 - 28333;
                  }
               }

               yield a(var10000, -282849060 - -6836, (int)var13);
            }
         };
         int var41 = var8.state().ordinal() + 1;
         if (var12 > 0) {
            switch (var8.state()) {
               case i:
                  var42 = a(282849060 - 28325, 282849060 - 7326, (int)var13);
                  break label77;
               case Z:
                  var41 = 282849060 - 28334;
                  break;
               default:
                  var42 = var8.lyrics().kind() == SpotifyHelper_GQ.k.I
                     ? a(282849060 - 28338, 282849060 - 21865, (int)var13)
                     : a(282849060 - 28337, -282849060 - -8826, (int)var13);
                  break label77;
            }
         }

         var42 = a(var41, 282849060 - 15105, (int)var13);
      }

      String var19 = var42;
      SpotifySample var20 = SpotifySample.get();
      String var21 = var20.shown(var8.title());
      String var22 = var20.shown(var8.artist());
      float var23 = var7.O * 0.86F;
      float var24 = Math.max(8.5F, var7.h * 0.78F);
      float var25 = lineHeight(var23) + 3.0F + lineHeight(var24);
      float var26 = 1.0F - (float)Math.exp((double)(-dev.purxiy.core.asset.AssetMode.MENU.dt(var10) * 11.0F));
      this.C = this.C < 0.0F ? var25 : this.C + (var25 - this.C) * var26;
      float var27 = var7.z ? var5 + var6 - this.C : var5;
      float var28 = var27 + (this.C - var25) / 2.0F;
      String var29 = var22.isEmpty() ? var21 : var21 + a(282849060 - 28335, -282849060 - -400, (int)var13) + var22;
      var18 = dev.purxiy.core.i18n.I18n.tr(var18);
      dev.purxiy.core.i18n.I18n.pause();
      var29 = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var29, var23, var7.r - var23 * 1.6F, 0.0F);
      float var30 = var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var29, var23);
      float var31 = var23 * 0.95F;
      float var32 = var31 + var23 * 0.5F + var30;
      float var33 = var2 + (var7.r - var32) * var7.o.factor;
      float var34 = var28 + (lineHeight(var23) - var23) * 0.5F;
      float var35 = var8.state() == SpotifyHelper_A.Inner_f.i ? 0.55F + 0.45F * (float)Math.sin((double)var11 * 3.2) : 1.0F;
      float var36 = var28 + lineHeight(var23) + 3.0F + (lineHeight(var24) - var24) * 0.5F;
      float var37 = var2 + var7.r * var7.o.factor;
      SpotifyISO885913.Inner_h var43 = var7;
      boolean var10001 = false;
      if (var4 >= 0) {
         if (true) {
            if (var7.U > 0.0F) {
               a(var1, var33 + var32 * var7.o.factor, var34, var32, var15, var23, var7, 1.0F);
               a(var1, var37, var36, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var18, var24), var15, var24, var7, 0.8F);
            }

            var43 = var7;
         }

         var10001 = false;
      }

      String var10002;
      float var10003;
      float var10004;
      label86: {
         if (!var10001) {
            if (var43.b) {
               var1.textGlow(
                  dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                  var29,
                  var33 + var31 + var23 * 0.5F,
                  var34 + 1.0F,
                  var23,
                  a(3619, 6776488769380976438L ^ var13),
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.TOP,
                  0.0F,
                  0.7F,
                  2.2F
               );
               var1.softCircle(var33 + var31 / 2.0F, var34 + var23 * 0.55F, var31 * 0.45F, var31, a(25858, 1598644741553450001L ^ var13));
            }

            var1.icon(var19, var33 + var31 / 2.0F, var34 + var23 * 0.55F, var31, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(var7.l, -1, 0.35F), var35));
            var44 = var1;
            var45 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
            var10002 = var29;
            var10003 = var33 + var31;
            var10004 = var23;
            if (var3 < 0) {
               break label86;
            }

            var1.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               var29,
               var10003 + var23 * 0.5F,
               var34,
               var23,
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(9185, 9019800128009513712L ^ var13)),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.TOP
            );
            dev.purxiy.core.i18n.I18n.resume();
            var43 = var7;
         }

         if (var43.b) {
            var1.textGlow(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               var18,
               var37,
               var36 + 1.0F,
               var24,
               a(30587, 615696143287025260L ^ var13),
               var7.o,
               dev.purxiy.gfx.font.FontMode.TOP,
               0.0F,
               0.6F,
               2.0F
            );
         }

         var44 = var1;
         var45 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         var10002 = var18;
         var10003 = var37;
         var10004 = var36;
      }

      var44.text(var45, var10002, var10003, var10004, var24, dev.purxiy.ui.theme.ThemeUniforms.tint(a(18712, 7715532203465818116L ^ var13)), var7.o, dev.purxiy.gfx.font.FontMode.TOP);
   }

   private int U(int var1, double var2, int var4, short var5) {
      int var9 = 0;
      int var10 = this.G.size() - 1;
      byte var8 = 0;
      int var11 = -1;

      int var10000;
      while (true) {
         if (var9 <= var10) {
            var10000 = var9;
            if (var1 >= 0) {
               if (var8 != 0) {
                  break;
               }

               var10000 = var9 + var10 >>> 1;
            }

            label33: {
               label32: {
                  int var12 = var10000;
                  double var15;
                  var10000 = (var15 = (double)this.G.get(var12).start() - var2) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                  if (var8 == 0) {
                     if (var10000 <= 0) {
                        var10000 = var12;
                        if (var5 >= 0) {
                           break label33;
                        }

                        var11 = var12;
                        var9 = var12 + 1;
                        if (var8 == 0) {
                           break label32;
                        }
                     }

                     var10000 = var12 - 1;
                  }

                  var10 = var10000;
               }

               var10000 = var8;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }
   private void m(int var1, SpotifyISO885913.Inner_s var2, int var3, char var4, SpotifyISO885913.Inner_h var5) {
      boolean var33 = false;
      long var6 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      boolean var8 = false;
      if (this.w != var2.lyrics() || this.r != var5.r || this.s != var5.O) {
         this.w = var2.lyrics();
         this.r = var5.r;
         this.s = var5.O;
         SpotifyHelper_GQ var9 = var2.lyrics();
         List var10 = var9.lines();
         long var10000 = var2.duration();
         if (var3 >= 0) {
            var10000 = var10000 > 0L ? var2.duration() : ((SpotifyHelper_GQ.m)var10.getLast()).startMs() + b(32207, 8424243449807084428L ^ var6);
         }

         long var11 = var10000;
         ArrayList var13 = new ArrayList();
         if (((SpotifyHelper_GQ.m)var10.getFirst()).startMs() >= b(25227, 6973960889003902159L ^ var6) && !((SpotifyHelper_GQ.m)var10.getFirst()).isBreak()) {
            var13.add(T(0L, ((SpotifyHelper_GQ.m)var10.getFirst()).startMs()));
         }

         SpotifySample var14 = SpotifySample.get();
         int var15 = 0;

         label155:
         while (true) {
            Object var29;
            if (var15 < var10.size()) {
               var29 = var10.get(var15);
            } else {
               var29 = this;
               if (var3 >= 0) {
                  this.G = var13;
                  this.M = new float[var13.size()];
                  this.H = false;
                  return;
               }
            }

            do {
               label158: {
                  SpotifyHelper_GQ.m var16;
                  long var17;
                  label150: {
                     var16 = (SpotifyHelper_GQ.m)var29;
                     var17 = var9.nextStart(var15, var11);
                     boolean var30 = false;
                     if (var4 > 0) {
                        if (true) {
                           boolean var31 = var16.isBreak();
                           if (var3 > 0) {
                              if (!var31) {
                                 break label150;
                              }

                              var13.add(T(var16.startMs(), var17));
                              var30 = false;
                           } else {
                              var30 = false;
                           }
                        } else {
                           var30 = false;
                        }
                     }

                     if (!var30) {
                        var15++;
                        if (true) {
                           continue label155;
                        }
                        break label158;
                     }
                  }

                  long var19 = dev.purxiy.features.spotify.SpotifyISO885914.sungEnd(var9, var15, var11);
                  String var21 = var14.shown(var16.text());
                  SpotifyHelper_GQ.m var22 = var21.equals(var16.text()) ? var16 : new SpotifyHelper_GQ.m(var16.startMs(), var21, List.of(), var16.endMs());
                  dev.purxiy.core.i18n.I18n.pause();
                  List var23 = dev.purxiy.gfx.font.FontHelper_K.wrap(h, var21, var5.O, var5.r, 0.0F);
                  dev.purxiy.core.i18n.I18n.resume();
                  int[] var24 = new int[var23.size()];
                  int var25 = 0;
                  int var26 = 0;

                  while (true) {
                     if (var26 < var23.size()) {
                        int var32 = var21.indexOf((String)var23.get(var26), var25);
                        if (var3 < 0) {
                           var33 = ((var32 < var10.size() ? (((SpotifyHelper_GQ.m)var10.get(var15 + 1)).isBreak() ? 1 : 0) : 0) != 0);
                           break;
                        }

                        int var27 = var32;
                        var24[var26] = var27 >= 0 ? var27 : var25;
                        var25 = var24[var26] + ((String)var23.get(var26)).length();
                        var26++;
                        if (true) {
                           continue;
                        }
                     }

                     if (var1 > 0) {
                        var13.add(new SpotifyISO885913.Inner_b(var16.startMs(), var19, var22, var21, var23, var24, false));
                     }

                     var33 = ((var15 + 1 < var10.size() ? (((SpotifyHelper_GQ.m)var10.get(var15 + 1)).isBreak() ? 1 : 0) : 0) != 0);
                     break;
                  }

                  var26 = ((var33) ? 1 : 0);
                  if (var3 > 0) {
                     if (true) {
                        if (var1 >= 0) {
                           if (var26 == 0) {
                              if (var17 - var19 >= b(18579, 1153974861056290516L ^ var6)) {
                                 var13.add(T(var19 + b(1324, 9158333289857966953L ^ var6), var17));
                              }

                              var15++;
                              if (true) {
                                 continue label155;
                              }
                           } else {
                              var15++;
                              if (true) {
                                 continue label155;
                              }
                           }
                        } else {
                           if (var26 >= 0) {
                              var13.add(T(var19 + b(1324, 9158333289857966953L ^ var6), var17));
                           }

                           var15++;
                           if (true) {
                              continue label155;
                           }
                        }
                     } else if (true) {
                        continue label155;
                     }
                  } else if (true) {
                     continue label155;
                  }
               }

               var29 = this;
            } while (var3 < 0);

            this.G = var13;
            this.M = new float[var13.size()];
            this.H = false;
            return;
         }
      }
   }

   private static SpotifyISO885913.Inner_b T(long var0, long var2) {
      return new SpotifyISO885913.Inner_b(var0, var2, null, "", List.of(), new int[0], true);
   }

   private static float F(long var0, int var2, float var3) {
      long var4 = var0 << 32 | (long)var2 << 32 >>> 32;
      boolean var6 = false;
      return var3 < 0.0F ? 0.0F : Math.min(1.0F, var3);
   }
   static {
      String[] var19 = new String[10];
      int var17 = 0;
      String var16 = "Â²dÂ¶Ã«\u0080\u008c\u0013Ã¢\u0017Ã°Â½Â¦\u0013X+Ã™\u00ad\u0095\u0085\u0083*r\n\u0091\u0094Â¾ÃŽbmÃªI!\u0012Â°[Â£ÃˆNÂ«\u0007a\u0094x\u0000|\u008a?UAÃªU\u0005=\u001c+ÃÃ•\u000b\u0086\u0015Ã¦Z\u008aÃ¸Ri\\\u0013\u0011\u0005GuDV'\u001c\u0016Ã¯j\u0088ÃƒÃ¼Âºt\u0098Â¹E@0\u0001Wzz$\u001dÃ¥\u0003pÃ•Ã®Âµ\u0098'*&IÂ½\u008dÂ¸Ã…\u0090Ã†Âº\u001e\u007fÂ¦LLÃ†Ã€\r\u0094Ã½'\u000bB\u00854,&\u00026Â±Ã¶Ã¤\u0016t\u009a\tÃ\u0083Ã¦\u0004";
      int var18 = "Â²dÂ¶Ã«\u0080\u008c\u0013Ã¢\u0017Ã°Â½Â¦\u0013X+Ã™\u00ad\u0095\u0085\u0083*r\n\u0091\u0094Â¾ÃŽbmÃªI!\u0012Â°[Â£ÃˆNÂ«\u0007a\u0094x\u0000|\u008a?UAÃªU\u0005=\u001c+ÃÃ•\u000b\u0086\u0015Ã¦Z\u008aÃ¸Ri\\\u0013\u0011\u0005GuDV'\u001c\u0016Ã¯j\u0088ÃƒÃ¼Âºt\u0098Â¹E@0\u0001Wzz$\u001dÃ¥\u0003pÃ•Ã®Âµ\u0098'*&IÂ½\u008dÂ¸Ã…\u0090Ã†Âº\u001e\u007fÂ¦LLÃ†Ã€\r\u0094Ã½'\u000bB\u00854,&\u00026Â±Ã¶Ã¤\u0016t\u009a\tÃ\u0083Ã¦\u0004"
         .length();
      char var15 = '\b';
      int var24 = -1;

      label88:
      while (true) {
         int end = Math.min(var18, var24 + 1 + var15);
         String var10000 = var16.substring(++var24, end);
         int var10001 = -1;

         while (true) {
            char[] var44;
            label83: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var20 = 0;
               var44 = var29;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var29;
                  var10004 = var20;
               } else {
                  var44 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label83;
                  }

                  var56 = var29;
                  var10004 = var20;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var20 % 7) {
                     case 0 -> 89;
                     case 1 -> 121;
                     case 2 -> 52;
                     case 3 -> 101;
                     case 4 -> 87;
                     case 5 -> 118;
                     default -> 7;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var44;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var56 = var44;
                     var10004 = var20;
                  }
               }
            }

            String var63 = new String(var44).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var63;
                  if ((var24 += var15) >= var18) {
                     a = var19;
                     c = new String[10];
                     long var6 = 74382554148030L;
                     long[] var12 = new long[13];
                     int var9 = 0;
                     String var10 = "ÃºÃ›SÃŸÂº\u0006Ã¬6\u0087Â¢\u009bÃ¯\t\u0098/\t\u0006Ã¦cJ\u0093Ã“Ã—\u0080Ã‡]ZÃ§Ã™:\u0087\u0017Â¡U||Â¬IÃ“dM^\u001e_Ã£\fÃ¬0\u0004Ã¹Ã«2\u0095tÃ\u008fÃ½{2|V_\u0015j\u0097\u0092Ã\\\u0019J[Ã¾Â¸NÃ…YÃ¾30Ã”\u001cÂ»;AÃ‘Ã©Â¿ÃŒ";
                     int var11 = "ÃºÃ›SÃŸÂº\u0006Ã¬6\u0087Â¢\u009bÃ¯\t\u0098/\t\u0006Ã¦cJ\u0093Ã“Ã—\u0080Ã‡]ZÃ§Ã™:\u0087\u0017Â¡U||Â¬IÃ“dM^\u001e_Ã£\fÃ¬0\u0004Ã¹Ã«2\u0095tÃ\u008fÃ½{2|V_\u0015j\u0097\u0092Ã\\\u0019J[Ã¾Â¸NÃ…YÃ¾30Ã”\u001cÂ»;AÃ‘Ã©Â¿ÃŒ"
                        .length();
                     int var8 = 0;

                     label62:
                     while (true) {
                        int var36 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var36, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var12;
                        var36 = var9++;
                        long var50 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var69 = var50 ^ var6;
                           switch (var64) {
                              case 0:
                                 var26[var36] = var69;
                                 if (var8 >= var11) {
                                    d = var12;
                                    e = new Integer[13];
                                    long[] var4 = new long[8];
                                    int var1 = 0;
                                    String var2 = "k5(\u0083\u0004Â²\u0018R9Â¾\f\u009f\u0099q\u0099Ã®L\u008c{Ã«MÂª]ctÃ¨Âª#a\u009dS\u0089`Ãˆ:\u0091L?ZN\u007f\u0018Â©qz*Â±T";
                                    int var3 = "k5(\u0083\u0004Â²\u0018R9Â¾\f\u009f\u0099q\u0099Ã®L\u008c{Ã«MÂª]ctÃ¨Âª#a\u009dS\u0089`Ãˆ:\u0091L?ZN\u007f\u0018Â©qz*Â±T"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var39 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var27 = var4;
                                       var39 = var1++;
                                       long var52 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          var69 = var52 ^ var6;
                                          switch (var66) {
                                             case 0:
                                                var27[var39] = var69;
                                                if (var0 >= var3) {
                                                   f = var4;
                                                   g = new Long[8];
                                                   x = b(8494, var6 ^ 4160776985350606890L);
                                                   m = b(12339, var6 ^ 7725125279008555318L);
                                                   B = b(27844, var6 ^ 5515919894172556739L);
                                                   S = b(25585, var6 ^ 7512490871630058226L);
                                                   h = dev.purxiy.gfx.font.FontInterRegular.BOLD;
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var27[var39] = var69;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "hAÂºÂ¥\u0015ÃŸÃ—\u008a\u0010\u0003Ã¸Ã®~I`Ãµ";
                                                var3 = "hAÂºÂ¥\u0015ÃŸÃ—\u008a\u0010\u0003Ã¸Ã®~I`Ãµ".length();
                                                var0 = 0;
                                          }

                                          int var41 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var27 = var4;
                                          var39 = var1++;
                                          var52 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var36] = var69;
                                 if (var8 < var11) {
                                    continue label62;
                                 }

                                 var10 = "Ã–b/\u008e\u009e\u0094\u000eB]Ã¾\u0014\u000eva4Ã†";
                                 var11 = "Ã–b/\u008e\u009e\u0094\u000eB]Ã¾\u0014\u000eva4Ã†".length();
                                 var8 = 0;
                           }

                           int var38 = var8;
                           var8 += 8;
                           var13 = var10.substring(var38, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var12;
                           var36 = var9++;
                           var50 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var19[var17++] = var63;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label88;
                  }

                  var16 = "\u00846\u009c[->\u0019Ã®\u0014\u007f\nÂ¨\u0006\u0083\u009c\u0013b\u009dÃ‚";
                  var18 = "\u00846\u009c[->\u0019Ã®\u0014\u007f\nÂ¨\u0006\u0083\u009c\u0013b\u009dÃ‚".length();
                  var15 = '\f';
                  var24 = -1;
            }

            var10000 = var16.substring(++var24, Math.min(var18, var24 + 1 + var15));
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 18382) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 80;
            case 1 -> 194;
            case 2 -> 199;
            case 3 -> 242;
            case 4 -> 37;
            case 5 -> 126;
            case 6 -> 185;
            case 7 -> 36;
            case 8 -> 5;
            case 9 -> 136;
            case 10 -> 148;
            case 11 -> 197;
            case 12 -> 66;
            case 13 -> 107;
            case 14 -> 177;
            case 15 -> 130;
            case 16 -> 62;
            case 17 -> 115;
            case 18 -> 119;
            case 19 -> 45;
            case 20 -> 196;
            case 21 -> 172;
            case 22 -> 31;
            case 23 -> 195;
            case 24 -> 48;
            case 25 -> 26;
            case 26 -> 246;
            case 27 -> 16;
            case 28 -> 6;
            case 29 -> 99;
            case 30 -> 123;
            case 31 -> 12;
            case 32 -> 49;
            case 33 -> 85;
            case 34 -> 116;
            case 35 -> 98;
            case 36 -> 29;
            case 37 -> 162;
            case 38 -> 22;
            case 39 -> 168;
            case 40 -> 23;
            case 41 -> 76;
            case 42 -> 170;
            case 43 -> 156;
            case 44 -> 213;
            case 45 -> 109;
            case 46 -> 137;
            case 47 -> 103;
            case 48 -> 53;
            case 49 -> 239;
            case 50 -> 17;
            case 51 -> 186;
            case 52 -> 125;
            case 53 -> 151;
            case 54 -> 127;
            case 55 -> 193;
            case 56 -> 52;
            case 57 -> 118;
            case 58 -> 61;
            case 59 -> 192;
            case 60 -> 209;
            case 61 -> 235;
            case 62 -> 145;
            case 63 -> 71;
            case 64 -> 251;
            case 65 -> 11;
            case 66 -> 254;
            case 67 -> 8;
            case 68 -> 218;
            case 69 -> 28;
            case 70 -> 178;
            case 71 -> 120;
            case 72 -> 111;
            case 73 -> 89;
            case 74 -> 83;
            case 75 -> 142;
            case 76 -> 63;
            case 77 -> 169;
            case 78 -> 102;
            case 79 -> 252;
            case 80 -> 152;
            case 81 -> 231;
            case 82 -> 25;
            case 83 -> 32;
            case 84 -> 247;
            case 85 -> 200;
            case 86 -> 214;
            case 87 -> 233;
            case 88 -> 173;
            case 89 -> 241;
            case 90 -> 42;
            case 91 -> 232;
            case 92 -> 174;
            case 93 -> 167;
            case 94 -> 171;
            case 95 -> 245;
            case 96 -> 114;
            case 97 -> 240;
            case 98 -> 224;
            case 99 -> 67;
            case 100 -> 144;
            case 101 -> 165;
            case 102 -> 77;
            case 103 -> 248;
            case 104 -> 153;
            case 105 -> 147;
            case 106 -> 121;
            case 107 -> 131;
            case 108 -> 15;
            case 109 -> 58;
            case 110 -> 207;
            case 111 -> 84;
            case 112 -> 55;
            case 113 -> 244;
            case 114 -> 1;
            case 115 -> 180;
            case 116 -> 250;
            case 117 -> 47;
            case 118 -> 88;
            case 119 -> 129;
            case 120 -> 50;
            case 121 -> 81;
            case 122 -> 206;
            case 123 -> 236;
            case 124 -> 91;
            case 125 -> 20;
            case 126 -> 44;
            case 127 -> 33;
            case 128 -> 210;
            case 129 -> 140;
            case 130 -> 122;
            case 131 -> 230;
            case 132 -> 237;
            case 133 -> 146;
            case 134 -> 2;
            case 135 -> 150;
            case 136 -> 54;
            case 137 -> 34;
            case 138 -> 73;
            case 139 -> 159;
            case 140 -> 87;
            case 141 -> 128;
            case 142 -> 59;
            case 143 -> 93;
            case 144 -> 203;
            case 145 -> 110;
            case 146 -> 161;
            case 147 -> 219;
            case 148 -> 189;
            case 149 -> 0;
            case 150 -> 166;
            case 151 -> 134;
            case 152 -> 135;
            case 153 -> 238;
            case 154 -> 117;
            case 155 -> 211;
            case 156 -> 82;
            case 157 -> 113;
            case 158 -> 155;
            case 159 -> 198;
            case 160 -> 18;
            case 161 -> 229;
            case 162 -> 181;
            case 163 -> 143;
            case 164 -> 228;
            case 165 -> 104;
            case 166 -> 220;
            case 167 -> 221;
            case 168 -> 95;
            case 169 -> 65;
            case 170 -> 101;
            case 171 -> 100;
            case 172 -> 92;
            case 173 -> 176;
            case 174 -> 141;
            case 175 -> 14;
            case 176 -> 191;
            case 177 -> 21;
            case 178 -> 208;
            case 179 -> 187;
            case 180 -> 72;
            case 181 -> 19;
            case 182 -> 158;
            case 183 -> 60;
            case 184 -> 94;
            case 185 -> 226;
            case 186 -> 139;
            case 187 -> 51;
            case 188 -> 75;
            case 189 -> 184;
            case 190 -> 41;
            case 191 -> 157;
            case 192 -> 78;
            case 193 -> 202;
            case 194 -> 179;
            case 195 -> 163;
            case 196 -> 24;
            case 197 -> 227;
            case 198 -> 112;
            case 199 -> 225;
            case 200 -> 243;
            case 201 -> 105;
            case 202 -> 46;
            case 203 -> 249;
            case 204 -> 30;
            case 205 -> 223;
            case 206 -> 201;
            case 207 -> 222;
            case 208 -> 38;
            case 209 -> 68;
            case 210 -> 43;
            case 211 -> 204;
            case 212 -> 39;
            case 213 -> 74;
            case 214 -> 57;
            case 215 -> 183;
            case 216 -> 86;
            case 217 -> 35;
            case 218 -> 149;
            case 219 -> 212;
            case 220 -> 4;
            case 221 -> 10;
            case 222 -> 108;
            case 223 -> 69;
            case 224 -> 217;
            case 225 -> 182;
            case 226 -> 27;
            case 227 -> 3;
            case 228 -> 90;
            case 229 -> 188;
            case 230 -> 13;
            case 231 -> 70;
            case 232 -> 124;
            case 233 -> 106;
            case 234 -> 164;
            case 235 -> 255;
            case 236 -> 175;
            case 237 -> 79;
            case 238 -> 160;
            case 239 -> 205;
            case 240 -> 96;
            case 241 -> 216;
            case 242 -> 215;
            case 243 -> 97;
            case 244 -> 56;
            case 245 -> 7;
            case 246 -> 40;
            case 247 -> 138;
            case 248 -> 133;
            case 249 -> 9;
            case 250 -> 190;
            case 251 -> 132;
            case 252 -> 64;
            case 253 -> 253;
            case 254 -> 154;
            default -> 234;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20136;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7611) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }

   private static record Inner_b(long t, long h, @Nullable SpotifyHelper_GQ.m p, String e, List<String> b, int[] m, boolean K) {
      public long start() {
         return this.t;
      }

      public long end() {
         return this.h;
      }

      @Nullable
      public SpotifyHelper_GQ.m line() {
         return this.p;
      }

      public String text() {
         return this.e;
      }

      public List<String> rows() {
         return this.b;
      }

      public int[] rowStarts() {
         return this.m;
      }

      public boolean isBreak() {
         return this.K;
      }
   }

   static final class Inner_h {
      float r = 380.0F;
      int u = 2;
      float O = 17.0F;
      float h = 12.5F;
      float T = 5.0F;
      dev.purxiy.gfx.font.FontMode2 o = dev.purxiy.gfx.font.FontMode2.CENTER;
      boolean I = true;
      boolean x = true;
      boolean b;
      float U;
      float y = 1.0F;
      boolean z;
      int l = dev.purxiy.ui.theme.ThemePalette.PURPLE;
   }

   private static record Inner_s(String Y, SpotifyHelper_GQ n, SpotifyHelper_A.Inner_f Z, String u, String A, long d) {
      public String key() {
         return this.Y;
      }

      public SpotifyHelper_GQ lyrics() {
         return this.n;
      }

      public SpotifyHelper_A.Inner_f state() {
         return this.Z;
      }

      public String title() {
         return this.u;
      }

      public String artist() {
         return this.A;
      }

      public long duration() {
         return this.d;
      }
   }
}
