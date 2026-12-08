package dev.purxiy.features.hand;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1058;
import net.minecraft.class_7764;

final class HandISO88591 {
   static final int d = 0;
   private static final Map<class_7764, Integer> N;
   private static final long[] a;
   private static final Integer[] b;

   private HandISO88591() {
   }

   static int of(class_1058 var0) {
      long var1 = 88210263759318L;
      long var10001 = var1 ^ 120819163609571L;
      int var3 = (int)((var1 ^ 120819163609571L) >>> 32);
      int var4 = (int)((var1 ^ 120819163609571L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      class_7764 var6 = var0.method_45851();
      Integer var7 = N.get(var6);
      if (var7 == null) {
         var7 = S(var3, (char)var4, (short)var5, var6);
         N.put(var6, var7);
      }

      return var7;
   }

   private static int S(int param0, char param1, short param2, class_7764 param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 0
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 1
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 2
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: lstore 4
      // 019: lload 4
      // 01b: dup2
      // 01c: ldc2_w 96068111943409
      // 01f: lxor
      // 020: lstore 6
      // 022: pop2
      // 023: bipush 0
      // 024: istore 8
      // 026: aload 3
      // 027: instanceof dev/purxiy/loader/fabric/r/a
      // 02a: ifeq 03d
      // 02d: aload 3
      // 02e: checkcast dev/purxiy/loader/fabric/r/a
      // 031: astore 10
      // 033: aload 10
      // 035: invokeinterface dev/purxiy/loader/fabric/r/a.purxiy$images ()[Lnet/minecraft/class_1011; 1
      // 03a: goto 03e
      // 03d: aconst_null
      // 03e: astore 9
      // 040: aload 9
      // 042: ifnull 052
      // 045: aload 9
      // 047: arraylength
      // 048: ifeq 052
      // 04b: aload 9
      // 04d: bipush 0
      // 04e: aaload
      // 04f: ifnonnull 054
      // 052: bipush 0
      // 053: ireturn
      // 054: aload 9
      // 056: bipush 0
      // 057: aaload
      // 058: astore 10
      // 05a: aload 3
      // 05b: invokevirtual net/minecraft/class_7764.method_45807 ()I
      // 05e: aload 10
      // 060: invokevirtual net/minecraft/class_1011.method_4307 ()I
      // 063: invokestatic java/lang/Math.min (II)I
      // 066: istore 11
      // 068: aload 3
      // 069: invokevirtual net/minecraft/class_7764.method_45815 ()I
      // 06c: aload 10
      // 06e: invokevirtual net/minecraft/class_1011.method_4323 ()I
      // 071: invokestatic java/lang/Math.min (II)I
      // 074: istore 12
      // 076: dconst_0
      // 077: dstore 13
      // 079: dconst_0
      // 07a: dstore 15
      // 07c: dconst_0
      // 07d: dstore 17
      // 07f: dconst_0
      // 080: dstore 19
      // 082: dconst_0
      // 083: dstore 21
      // 085: bipush 0
      // 086: istore 23
      // 088: iload 23
      // 08a: iload 12
      // 08c: if_icmpge 0fe
      // 08f: bipush 0
      // 090: iload 1
      // 091: ifle 107
      // 094: ifne 105
      // 097: bipush 0
      // 098: istore 24
      // 09a: iload 24
      // 09c: iload 11
      // 09e: if_icmpge 0f4
      // 0a1: aload 10
      // 0a3: iload 24
      // 0a5: bipush 0
      // 0a6: iload 0
      // 0a7: ifle 128
      // 0aa: ifne 126
      // 0ad: iload 23
      // 0af: invokevirtual net/minecraft/class_1011.method_61940 (II)I
      // 0b2: istore 25
      // 0b4: iload 25
      // 0b6: sipush 24347
      // 0b9: ldc2_w 1021066580665884094
      // 0bc: lload 4
      // 0be: lxor
      // 0bf: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 0c2: iushr
      // 0c3: i2d
      // 0c4: ldc2_w 255.0
      // 0c7: ddiv
      // 0c8: dstore 26
      // 0ca: dload 26
      // 0cc: ldc2_w 0.1
      // 0cf: iload 2
      // 0d0: ifgt 0e8
      // 0d3: dcmpg
      // 0d4: ifge 0df
      // 0d7: bipush 0
      // 0d8: iload 0
      // 0d9: iflt 0f1
      // 0dc: ifeq 0ed
      // 0df: dload 21
      // 0e1: iload 25
      // 0e3: lload 6
      // 0e5: invokestatic dev/purxiy/features/hand/d.y (IJ)D
      // 0e8: invokestatic java/lang/Math.max (DD)D
      // 0eb: dstore 21
      // 0ed: iinc 24 1
      // 0f0: bipush 0
      // 0f1: ifeq 09a
      // 0f4: iload 1
      // 0f5: iflt 22f
      // 0f8: iinc 23 1
      // 0fb: goto 088
      // 0fe: iload 2
      // 0ff: ifge 105
      // 102: bipush 0
      // 103: istore 23
      // 105: iload 23
      // 107: iload 0
      // 108: iflt 111
      // 10b: iload 12
      // 10d: if_icmpge 1fd
      // 110: bipush 0
      // 111: iload 0
      // 112: iflt 119
      // 115: ifne 208
      // 118: bipush 0
      // 119: istore 24
      // 11b: iload 24
      // 11d: iload 11
      // 11f: if_icmpge 1f3
      // 122: aload 10
      // 124: iload 24
      // 126: iload 23
      // 128: invokevirtual net/minecraft/class_1011.method_61940 (II)I
      // 12b: istore 25
      // 12d: iload 25
      // 12f: sipush 29127
      // 132: ldc2_w 6681492789500146532
      // 135: lload 4
      // 137: lxor
      // 138: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 13b: iushr
      // 13c: i2d
      // 13d: ldc2_w 255.0
      // 140: ddiv
      // 141: dstore 26
      // 143: dload 26
      // 145: bipush 0
      // 146: iload 0
      // 147: iflt 20b
      // 14a: ifne 20a
      // 14d: ldc2_w 0.1
      // 150: dcmpg
      // 151: iload 2
      // 152: ifge 162
      // 155: ifge 160
      // 158: bipush 0
      // 159: iload 0
      // 15a: iflt 1f0
      // 15d: ifeq 1ec
      // 160: iload 25
      // 162: lload 6
      // 164: invokestatic dev/purxiy/features/hand/d.y (IJ)D
      // 167: dstore 28
      // 169: dload 26
      // 16b: ldc2_w 0.15
      // 16e: dload 28
      // 170: dload 21
      // 172: ldc2_w 0.001
      // 175: invokestatic java/lang/Math.max (DD)D
      // 178: ddiv
      // 179: ldc2_w 2.0
      // 17c: invokestatic java/lang/Math.pow (DD)D
      // 17f: dadd
      // 180: dmul
      // 181: dstore 30
      // 183: dload 13
      // 185: iload 25
      // 187: sipush 7899
      // 18a: ldc2_w 9192201299334863994
      // 18d: lload 4
      // 18f: lxor
      // 190: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 193: ishr
      // 194: sipush 3884
      // 197: ldc2_w 3980138449885072771
      // 19a: lload 4
      // 19c: lxor
      // 19d: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 1a0: iand
      // 1a1: i2d
      // 1a2: dload 30
      // 1a4: dmul
      // 1a5: dadd
      // 1a6: dstore 13
      // 1a8: dload 15
      // 1aa: iload 25
      // 1ac: sipush 14387
      // 1af: ldc2_w 297514602830707348
      // 1b2: lload 4
      // 1b4: lxor
      // 1b5: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 1b8: ishr
      // 1b9: sipush 3884
      // 1bc: ldc2_w 3980138449885072771
      // 1bf: lload 4
      // 1c1: lxor
      // 1c2: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 1c5: iand
      // 1c6: i2d
      // 1c7: dload 30
      // 1c9: dmul
      // 1ca: dadd
      // 1cb: dstore 15
      // 1cd: dload 17
      // 1cf: iload 25
      // 1d1: sipush 3884
      // 1d4: ldc2_w 3980138449885072771
      // 1d7: lload 4
      // 1d9: lxor
      // 1da: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 1dd: iand
      // 1de: i2d
      // 1df: dload 30
      // 1e1: dmul
      // 1e2: dadd
      // 1e3: dstore 17
      // 1e5: dload 19
      // 1e7: dload 30
      // 1e9: dadd
      // 1ea: dstore 19
      // 1ec: iinc 24 1
      // 1ef: bipush 0
      // 1f0: ifeq 11b
      // 1f3: iinc 23 1
      // 1f6: iload 2
      // 1f7: ifge 22f
      // 1fa: goto 105
      // 1fd: iload 0
      // 1fe: ifle 110
      // 201: goto 208
      // 204: astore 23
      // 206: bipush 0
      // 207: ireturn
      // 208: dload 19
      // 20a: bipush 0
      // 20b: ifne 229
      // 20e: dconst_0
      // 20f: iload 2
      // 210: ifgt 228
      // 213: dcmpg
      // 214: ifgt 219
      // 217: bipush 0
      // 218: ireturn
      // 219: dload 13
      // 21b: dload 19
      // 21d: ddiv
      // 21e: invokestatic java/lang/Math.round (D)J
      // 221: l2i
      // 222: istore 23
      // 224: dload 15
      // 226: dload 19
      // 228: ddiv
      // 229: invokestatic java/lang/Math.round (D)J
      // 22c: l2i
      // 22d: istore 24
      // 22f: sipush 16458
      // 232: dload 17
      // 234: dload 19
      // 236: ddiv
      // 237: invokestatic java/lang/Math.round (D)J
      // 23a: l2i
      // 23b: istore 25
      // 23d: ldc2_w 5121477734518571754
      // 240: lload 4
      // 242: lxor
      // 243: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 246: sipush 3884
      // 249: ldc2_w 3980138449885072771
      // 24c: lload 4
      // 24e: lxor
      // 24f: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 252: iload 23
      // 254: invokestatic java/lang/Math.min (II)I
      // 257: sipush 7899
      // 25a: ldc2_w 9192201299334863994
      // 25d: lload 4
      // 25f: lxor
      // 260: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 263: ishl
      // 264: ior
      // 265: sipush 3884
      // 268: ldc2_w 3980138449885072771
      // 26b: lload 4
      // 26d: lxor
      // 26e: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 271: iload 24
      // 273: invokestatic java/lang/Math.min (II)I
      // 276: sipush 14387
      // 279: ldc2_w 297514602830707348
      // 27c: lload 4
      // 27e: lxor
      // 27f: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 282: ishl
      // 283: ior
      // 284: sipush 3884
      // 287: ldc2_w 3980138449885072771
      // 28a: lload 4
      // 28c: lxor
      // 28d: invokestatic dev/purxiy/features/hand/d.a (IJ)I
      // 290: iload 25
      // 292: invokestatic java/lang/Math.min (II)I
      // 295: ior
      // 296: ireturn
      return 0;
   }

   private static double y(int var0, long var1) {
      return 0.299 * (double)(var0 >> a(14716, 1878785430544776495L ^ var1) & a(12253, 5350332088556907400L ^ var1))
         + 0.587 * (double)(var0 >> a(7950, 3056663057454095193L ^ var1) & a(3884, 3980088651511614322L ^ var1))
         + 0.114 * (double)(var0 & a(3884, 3980088651511614322L ^ var1));
   }

   static int multiply(int var0, int var1) {
      int var2 = (var0 >> 16 & 0xFF) * (var1 >> 16 & 0xFF) / 255;
      int var3 = (var0 >> 8 & 0xFF) * (var1 >> 8 & 0xFF) / 255;
      int var4 = (var0 & 0xFF) * (var1 & 0xFF) / 255;
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   static {
      long var0 = 75252589665244L;
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "©pkF\bìÁu\u008b´]ÕñèfIÃ7\u0001ÐAG&Oº\u0011²\u0096\u0018ºÖo\u0091ÿ\u0081<Î¦\u0088\u0095ÈAÙ%ü¸À'\u0099ûµ\u0007ofç\u0083";
      int var5 = "©pkF\bìÁu\u008b´]ÕñèfIÃ7\u0001ÐAG&Oº\u0011²\u0096\u0018ºÖo\u0091ÿ\u0081<Î¦\u0088\u0095ÈAÙ%ü¸À'\u0099ûµ\u0007ofç\u0083".length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[9];
                     N = new WeakHashMap<>();
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "×$zvíÖ¹\u0003*úë¹o\u009dö\u0095";
                  var5 = "×$zvíÖ¹\u0003*úë¹o\u009dö\u0095".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25234;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }
}
