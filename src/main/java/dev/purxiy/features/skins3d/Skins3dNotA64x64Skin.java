package dev.purxiy.features.skins3d;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class Skins3dNotA64x64Skin {
   private static final int v;
   private static final Map<Skins3dNotA64x64Skin.h, Skins3dNotA64x64Skin.f> a;
   private static final AtomicInteger M;
   private static final AtomicInteger g;
   private static final ExecutorService n;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   private Skins3dNotA64x64Skin() {
   }

   @Nullable
   static Skins3dISO885912.Inner_r get(class_2960 var0, boolean var1) {
      long var2 = 129512096553081L;
      long var4 = var2 ^ 49276458926432L;
      Skins3dNotA64x64Skin.h var6 = new Skins3dNotA64x64Skin.h(var0, var1);
      Skins3dNotA64x64Skin.f var7 = a.get(var6);
      if (var7 == null) {
         var7 = new Skins3dNotA64x64Skin.f();
         a.put(var6, var7);
         B(var0, var1, var4, var7);
      }

      return var7.C;
   }

   @Nullable
   static Skins3dISO885912.Inner_r model(class_2960 var0) {
      long var1 = 107576816862609L;
      long var3 = var1 ^ 82228682899265L;
      long var5 = var1 ^ 66649846105865L;
      Skins3dNotA64x64Skin.h var7 = new Skins3dNotA64x64Skin.h(var0, false);
      Skins3dNotA64x64Skin.f var8 = a.get(var7);
      if (var8 == null) {
         var8 = new Skins3dNotA64x64Skin.f();
         a.put(var7, var8);
         final Skins3dNotA64x64Skin.f _l_var8 = var8;
         CompletableFuture.<Skins3dISO885912.Inner_r>supplyAsync(() -> {
            long var3x = var5 ^ 125558710376239L;
            return n(var0, false, var3x);
         }, n).whenComplete((var4, var5x) -> {
            long var6 = var3 ^ 8229480465369L;
            q(_l_var8, var6, var0, var4, var5x);
         });
      }

      return var8.C;
   }

   static void clear() {
      a.clear();
   }

   static String stats() {
      long var0 = 128466316084955L;
      int var2 = 0;
      int var3 = 0;

      for (Skins3dNotA64x64Skin.f var5 : a.values()) {
         Skins3dISO885912.Inner_r var6 = var5.C;
         if (var6 != null) {
            var2++;
            var3 += var6.quads();
         }
      }

      int var10000 = a.size();
      int var10003 = M.get();
      int var7 = g.get();
      int var8 = var10003;
      var10003 = (int)var0;
      var10003 = 450749730 - (char)-13514;
      return var10000 + " skins (" + var2 + " ready, " + var3 + " quads), " + var8 + " built, " + var7 + " unreadable";
   }

   private static void B(class_2960 var0, boolean var1, long var2, Skins3dNotA64x64Skin.f var4) {
      long var5x = 0L;
      long var6 = 0L;
      int var1x = 0;
      int var3 = 0;
      int var2x = 0;
      long var5 = var2 ^ 5022425465752L;
      long var7 = var2 ^ 20889566988204L;
      long var9 = var2 ^ 117055549673263L;
      long var10001 = var2 ^ 122503546034592L;
      int var11 = (int)((var2 ^ 122503546034592L) >>> 56);
      int var12 = (int)((var2 ^ 122503546034592L) << 8 >>> 32);
      int var13 = (int)(var10001 << 40 >>> 40);
      var10001 = var2 ^ 55068529918635L;
      int var14 = (int)((var2 ^ 55068529918635L) >>> 32);
      int var15 = (int)((var2 ^ 55068529918635L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      boolean var17 = false;
      class_2960 var18 = SkinPreset.voxelModel(var0);
      if (true) {
         if (var18 == null) {
            class_1044 var19;
            try {
               var19 = class_310.method_1551().method_1531().method_4619(var0);
            } catch (RuntimeException var23) {
               var4.P = true;
               return;
            }

            label60: {
               if (var19 instanceof class_1043 var20) {
                  class_1011 var21 = var20.method_4525();
                  if (false) {
                     return;
                  }

                  if (var21 == null) {
                     break label60;
                  }

                  int var10000 = var21.method_4307();
                  short var27 = 30718;
                  long var10002 = 8329292629471045872L ^ var2;
                  if (var10000 != 64) {
                     break label60;
                  }

                  class_1011 var24 = var21;
                  if (true) {
                     var10000 = var21.method_4323();
                     short var28 = 27456;
                     var10002 = 3367726109110744143L ^ var2;
                     if (var10000 != 64) {
                        break label60;
                     }

                     var24 = var21;
                  }

                  int[] var22 = var24.method_61942();
                  CompletableFuture.<Skins3dISO885912.Inner_r>supplyAsync(() -> Skins3dISO885912.build(var22, var1), n).whenComplete((var4x, _l_var5x) -> {
                     long _l_var6 = var7 ^ 113828137772988L;
                     q(var4, _l_var6, var0, var4x, _l_var5x);
                  });
                  if (true) {
                     return;
                  }
               }

               CompletableFuture.<Skins3dISO885912.Inner_r>supplyAsync(() -> {
                  long _l_var5x = (long)var14 << 32 | (long)var1x << 48 >>> 32 | (long)var3 << 48 >>> 48;
                  long var7x = _l_var5x ^ 91173690790551L;
                  return Skins3dISO885912.build(J(var0, var7x), var1);
               }, n).whenComplete((var4x, _l_var5x) -> {
                  long _l_var6 = var9 ^ 34149435633471L;
                  q(var4, _l_var6, var0, var4x, _l_var5x);
               });
               return;
            }

            int var30 = -1935117480 - -((char)-27945);
            j(var4, var0, "not a 64x64 skin");
            return;
         }

         CompletableFuture.<Skins3dISO885912.Inner_r>supplyAsync(() -> {
            long var4x = var5 ^ 126387120951094L;
            return n(var18, var1, var4x);
         }, n).whenComplete((_l_var5x, _l_var6) -> {
            long var7x = (long)var2x << 56 | (long)var12 << 32 >>> 8 | (long)var13 << 40 >>> 40;
            long var9x = var7x ^ 28671101876656L;
            q(var4, var9x, var0, _l_var5x, _l_var6);
         });
      }
   }

   private static int[] J(class_2960 param0, long param1) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: lload 1
      // 01: dup2
      // 02: ldc2_w 84905108460866
      // 05: lxor
      // 06: lstore 3
      // 07: pop2
      // 08: bipush 0
      // 09: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 0c: invokevirtual net/minecraft/class_310.method_1478 ()Lnet/minecraft/class_3300;
      // 0f: aload 0
      // 10: invokeinterface net/minecraft/class_3300.method_14486 (Lnet/minecraft/class_2960;)Ljava/util/Optional; 2
      // 15: lload 3
      // 16: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/features/skins3d/n.M (J)Ljava/lang/IllegalStateException;, ()Ljava/lang/IllegalStateException; ]
      // 1b: invokevirtual java/util/Optional.orElseThrow (Ljava/util/function/Supplier;)Ljava/lang/Object;
      // 1e: checkcast net/minecraft/class_3298
      // 21: astore 6
      // 23: istore 5
      // 25: aload 6
      // 27: invokevirtual net/minecraft/class_3298.method_14482 ()Ljava/io/InputStream;
      // 2a: astore 7
      // 2c: aload 7
      // 2e: invokestatic net/minecraft/class_1011.method_4309 (Ljava/io/InputStream;)Lnet/minecraft/class_1011;
      // 31: astore 8
      // 33: aload 8
      // 35: invokevirtual net/minecraft/class_1011.method_4307 ()I
      // 38: iload 5
      // 3a: ifne 55
      // 3d: sipush 27456
      // 40: ldc2_w 3367832651657602163
      // 43: lload 1
      // 44: lxor
      // 45: invokestatic dev/purxiy/features/skins3d/n.a (IJ)I
      // 48: if_icmpne 63
      // 4b: aload 8
      // 4d: iload 5
      // 4f: ifne 82
      // 52: invokevirtual net/minecraft/class_1011.method_4323 ()I
      // 55: sipush 27456
      // 58: ldc2_w 3367832651657602163
      // 5b: lload 1
      // 5c: lxor
      // 5d: invokestatic dev/purxiy/features/skins3d/n.a (IJ)I
      // 60: if_icmpeq 80
      // 63: new java/lang/IllegalStateException
      // 66: dup
      // 67: ldc_w 804376590
      // 6a: sipush -1538
      // 6d: i2c
      // 6e: isub
      // 6f: ldc_w 804245520
      // 72: sipush -2410
      // 75: i2c
      // 76: iadd
      // 77: lload 1
      // 78: l2i
      // 79: invokestatic dev/purxiy/features/skins3d/n.a (III)Ljava/lang/String;
      // 7c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 7f: athrow
      // 80: aload 8
      // 82: invokevirtual net/minecraft/class_1011.method_61942 ()[I
      // 85: astore 9
      // 87: aload 8
      // 89: iload 5
      // 8b: ifne 93
      // 8e: ifnull 96
      // 91: aload 8
      // 93: invokevirtual net/minecraft/class_1011.close ()V
      // 96: aload 7
      // 98: iload 5
      // 9a: ifne a2
      // 9d: ifnull a5
      // a0: aload 7
      // a2: invokevirtual java/io/InputStream.close ()V
      // a5: aload 9
      // a7: areturn
      // a8: astore 9
      // aa: iload 5
      // ac: ifne bf
      // af: aload 8
      // b1: lload 1
      // b2: lconst_1
      // b3: lcmp
      // b4: iflt bc
      // b7: ifnull cb
      // ba: aload 8
      // bc: invokevirtual net/minecraft/class_1011.close ()V
      // bf: goto cb
      // c2: astore 10
      // c4: aload 9
      // c6: aload 10
      // c8: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // cb: aload 9
      // cd: athrow
      // ce: astore 8
      // d0: iload 5
      // d2: ifne e5
      // d5: aload 7
      // d7: lload 1
      // d8: lconst_1
      // d9: lcmp
      // da: ifle e2
      // dd: ifnull f1
      // e0: aload 7
      // e2: invokevirtual java/io/InputStream.close ()V
      // e5: goto f1
      // e8: astore 9
      // ea: aload 8
      // ec: aload 9
      // ee: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // f1: aload 8
      // f3: athrow
      // f4: astore 7
      // f6: new java/io/UncheckedIOException
      // f9: dup
      // fa: aload 7
      // fc: invokespecial java/io/UncheckedIOException.<init> (Ljava/io/IOException;)V
      // ff: athrow
      return null;
   }

   private static Skins3dISO885912.Inner_r n(class_2960 param0, boolean param1, long param2) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: lload 2
      // 01: dup2
      // 02: ldc2_w 94407284947756
      // 05: lxor
      // 06: lstore 4
      // 08: pop2
      // 09: bipush 0
      // 0a: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 0d: invokevirtual net/minecraft/class_310.method_1478 ()Lnet/minecraft/class_3300;
      // 10: aload 0
      // 11: invokeinterface net/minecraft/class_3300.method_14486 (Lnet/minecraft/class_2960;)Ljava/util/Optional; 2
      // 16: lload 4
      // 18: aload 0
      // 19: invokedynamic get (JLnet/minecraft/class_2960;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, dev/purxiy/features/skins3d/n.k (JLnet/minecraft/class_2960;)Ljava/lang/IllegalStateException;, ()Ljava/lang/IllegalStateException; ]
      // 1e: invokevirtual java/util/Optional.orElseThrow (Ljava/util/function/Supplier;)Ljava/lang/Object;
      // 21: checkcast net/minecraft/class_3298
      // 24: astore 7
      // 26: istore 6
      // 28: aload 7
      // 2a: invokevirtual net/minecraft/class_3298.method_14482 ()Ljava/io/InputStream;
      // 2d: astore 8
      // 2f: aload 8
      // 31: iload 1
      // 32: invokestatic dev/purxiy/features/skins3d/j.readModel (Ljava/io/InputStream;Z)Ldev/purxiy/features/skins3d/j$r;
      // 35: astore 9
      // 37: aload 8
      // 39: iload 6
      // 3b: ifne 43
      // 3e: ifnull 46
      // 41: aload 8
      // 43: invokevirtual java/io/InputStream.close ()V
      // 46: aload 9
      // 48: areturn
      // 49: astore 9
      // 4b: iload 6
      // 4d: ifne 60
      // 50: aload 8
      // 52: lload 2
      // 53: lconst_1
      // 54: lcmp
      // 55: iflt 5d
      // 58: ifnull 6c
      // 5b: aload 8
      // 5d: invokevirtual java/io/InputStream.close ()V
      // 60: goto 6c
      // 63: astore 10
      // 65: aload 9
      // 67: aload 10
      // 69: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 6c: aload 9
      // 6e: athrow
      // 6f: astore 8
      // 71: new java/io/UncheckedIOException
      // 74: dup
      // 75: aload 8
      // 77: invokespecial java/io/UncheckedIOException.<init> (Ljava/io/IOException;)V
      // 7a: athrow
      return null;
   }

   private static void q(Skins3dNotA64x64Skin.f var0, long var1, @Nullable class_2960 var3, @Nullable Skins3dISO885912.Inner_r var4, Throwable var5) {
      label26: {
         boolean var6 = false;
         if (var1 >= 1L) {
            if (var4 == null) {
               break label26;
            }

            var0.C = var4;
         }

         M.incrementAndGet();
         if (true) {
            return;
         }
      }

      String var7;
      if (var5 == null) {
         var7 = "unknown";
      } else {
         var7 = String.valueOf(var5.getCause() != null ? var5.getCause().getMessage() : var5.getMessage());
      }

      j(var0, var3, var7);
   }

   private static void j(Skins3dNotA64x64Skin.f var0, class_2960 var1, String var2) {
      var0.P = true;
      g.incrementAndGet();
   }

   static void shutdown() {
      n.shutdownNow();
      clear();
   }
   static {
      long var13 = 86922866772036L;
      String[] var11 = new String[11];
      int var9 = 0;
      String var8 = "G¢»\u008fç\u0000?![$Q_\u001e\u001c\u0086ß\bFÕ\r\u009e\u0007\u0012\u009c\u0005\u000bò}\u0090\u007fßGîõc\u001b^\u0010ÑAió½\u008ftÐ2\u001a|\u0098»ä2À\u0012_rG\u0094¶i\n<>ÃYh7'\u0098¤ÿÚ\u000f<©\u0080½J<B\u0099möVh==(\b¨\u0095Þ¿¸5,¢\u0014\u001a8PIu¯5Go'T\bdP1u\u00060O\u001a\u0007ä}¨\u001bwBº";
      int var10 = "G¢»\u008fç\u0000?![$Q_\u001e\u001c\u0086ß\bFÕ\r\u009e\u0007\u0012\u009c\u0005\u000bò}\u0090\u007fßGîõc\u001b^\u0010ÑAió½\u008ftÐ2\u001a|\u0098»ä2À\u0012_rG\u0094¶i\n<>ÃYh7'\u0098¤ÿÚ\u000f<©\u0080½J<B\u0099möVh==(\b¨\u0095Þ¿¸5,¢\u0014\u001a8PIu¯5Go'T\bdP1u\u00060O\u001a\u0007ä}¨\u001bwBº"
         .length();
      char var7 = 16;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label56: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var34 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var12;
               } else {
                  var34 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var43 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var12 % 7) {
                     case 0 -> 119;
                     case 1 -> 58;
                     case 2 -> 106;
                     case 3 -> 62;
                     case 4 -> 70;
                     case 5 -> 50;
                     default -> 112;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var43 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var50 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var50;
                  if ((var16 += var7) >= var10) {
                     b = var11;
                     c = new String[11];
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "Nc?²\u009f\u0094¥Rêâæ¹$(¹í\u007f64O\u0087;\u008aý";
                     int var3 = "Nc?²\u009f\u0094¥Rêâæ¹$(¹í\u007f64O\u0087;\u008aý".length();
                     int var0 = 0;

                     do {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var52 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var51 = -1;
                        var4[var28] = var52;
                     } while (var0 < var3);

                     d = var4;
                     e = new Integer[3];
                     short var18 = 17613;
                     v = 96;
                     a = new LinkedHashMap<Skins3dNotA64x64Skin.h, Skins3dNotA64x64Skin.f>(32, 0.75F, true) {
                        @Override
                        protected boolean removeEldestEntry(Entry<Skins3dNotA64x64Skin.h, Skins3dNotA64x64Skin.f> var1) {
                           return this.size() > 96;
                        }
                     };
                     M = new AtomicInteger();
                     g = new AtomicInteger();
                     int var19 = -1318695270 - -((char)-14116);
                     var10001 = -1318564200 + -((char)-3836);
                     int var40 = (int)var13;
                     n = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy voxel skins");
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var50;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "\u0098ôÆ dÑùÑ\t\u0095ög\u0099Xør\u001fV";
                  var10 = "\u0098ôÆ dÑùÑ\t\u0095ög\u0099Xør\u001fV".length();
                  var7 = '\b';
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static final class f {
      @Nullable
      volatile Skins3dISO885912.Inner_r C;
      volatile boolean P;
   }

   private static record h(class_2960 L, boolean d) {
      public class_2960 texture() {
         return this.L;
      }

      public boolean slim() {
         return this.d;
      }
   }
}
