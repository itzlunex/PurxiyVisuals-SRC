package dev.purxiy.features.mount;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.FloatByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;

final class MountEnumAudioEndpoints {
   private static final Memory H;
   private static final Memory e;
   private static final Memory Z;
   private static final Memory o;
   private static final Memory T;
   private static final Memory p;
   private static final int G = 0;
   private static final int P = 1;
   private static final int d;
   @Nullable
   private Pointer y;
   private final List<MountEnumAudioEndpoints.z> x = new ArrayList<>();
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] f;
   private static final long g;

   boolean open() {
      return this.y != null;
   }

   void start() throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      dev.purxiy.features.mount.MountRoInitialize.initThread();
      this.y = dev.purxiy.features.mount.MountRoInitialize.createInstance(H, e);
   }

   void close() {
      long var1 = 139741694258319L;
      long var3 = var1 ^ 60872944047147L;
      this.s(var3);
      dev.purxiy.features.mount.MountRoInitialize.release(this.y);
      this.y = null;
   }

   boolean found() {
      return !this.x.isEmpty();
   }

   private void s(long var1) {
      Iterator var4 = this.x.iterator();
      boolean var3 = false;

      while (true) {
         if (var4.hasNext()) {
            MountEnumAudioEndpoints.z var5 = (MountEnumAudioEndpoints.z)var4.next();
            boolean var10000 = var3;
            Pointer var10001 = var5.meter();
            if (var1 > 1L) {
               dev.purxiy.features.mount.MountRoInitialize.release(var10001);
               if (var3) {
                  break;
               }

               dev.purxiy.features.mount.MountRoInitialize.release(var5.volume());
               var10000 = var3;
               var10001 = var5.control();
            }

            dev.purxiy.features.mount.MountRoInitialize.release(var10001);
            if (!var10000) {
               continue;
            }
         }

         if (var1 >= 0L) {
            this.x.clear();
         }
         break;
      }
   }

   void find(Set<String> var1) throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      long var2 = 131762992366309L;
      long var4 = var2 ^ 69901773830721L;
      long var6 = var2 ^ 20732085792458L;
      this.s(var4);
      Pointer var8 = this.y;
      if (var8 != null && !var1.isEmpty()) {
         PointerByReference var9 = new PointerByReference();
         int var10000 = dev.purxiy.features.mount.MountRoInitialize.call(var8, 3, 0, 1, var9);
         dev.purxiy.features.mount.MountRoInitialize.check(var10000, "EnumAudioEndpoints");
         Pointer var10 = var9.getValue();
         if (var10 != null) {
            try {
               int var11 = dev.purxiy.features.mount.MountRoInitialize.getInt(var10, 3, "Devices.Count");

               for (int var12 = 0; var12 < var11; var12++) {
                  PointerByReference var13 = new PointerByReference();
                  if (dev.purxiy.features.mount.MountRoInitialize.call(var10, 4, var12, var13) >= 0 && var13.getValue() != null) {
                     try {
                        this.m(var13.getValue(), var6, var1);
                     } finally {
                        dev.purxiy.features.mount.MountRoInitialize.release(var13.getValue());
                     }
                  }
               }
            } finally {
               dev.purxiy.features.mount.MountRoInitialize.release(var10);
            }
         }
      }
   }

   private void m(Pointer param1, long param2, Set param4) throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 2
      // 001: dup2
      // 002: ldc2_w 134813457228225
      // 005: lxor
      // 006: lstore 5
      // 008: pop2
      // 009: bipush 0
      // 00a: new com/sun/jna/ptr/PointerByReference
      // 00d: dup
      // 00e: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 011: astore 8
      // 013: istore 7
      // 015: aload 1
      // 016: iload 7
      // 018: ifne 051
      // 01b: bipush 3
      // 01c: bipush 4
      // 01d: anewarray 4
      // 020: dup
      // 021: bipush 0
      // 022: getstatic dev/purxiy/features/mount/i.Z Lcom/sun/jna/Memory;
      // 025: aastore
      // 026: dup
      // 027: bipush 1
      // 028: sipush 26014
      // 02b: ldc2_w 397619265460812175
      // 02e: lload 2
      // 02f: lxor
      // 030: pop2
      // 031: pop
      // 032: ldc 23
      // 034: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 037: aastore
      // 038: dup
      // 039: bipush 2
      // 03a: aconst_null
      // 03b: aastore
      // 03c: dup
      // 03d: bipush 3
      // 03e: aload 8
      // 040: aastore
      // 041: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 044: iflt 054
      // 047: aload 8
      // 049: iload 7
      // 04b: ifne 057
      // 04e: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 051: ifnonnull 055
      // 054: return
      // 055: aload 8
      // 057: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 05a: astore 9
      // 05c: aload 9
      // 05e: bipush 5
      // 05f: ldc 1723963710
      // 061: sipush 7112
      // 064: isub
      // 065: ldc -1723963710
      // 067: sipush -11226
      // 06a: isub
      // 06b: lload 2
      // 06c: l2i
      // 06d: pop
      // 06e: pop
      // 06f: pop
      // 070: ldc "GetSessionEnumerator"
      // 072: invokestatic dev/purxiy/features/mount/z.getObject (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 075: astore 10
      // 077: aload 10
      // 079: iload 7
      // 07b: ifne 089
      // 07e: ifnonnull 087
      // 081: aload 9
      // 083: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 086: return
      // 087: aload 10
      // 089: bipush 3
      // 08a: ldc 1723963710
      // 08c: sipush 7103
      // 08f: isub
      // 090: ldc -1723963710
      // 092: sipush -30874
      // 095: i2c
      // 096: ineg
      // 097: isub
      // 098: lload 2
      // 099: l2i
      // 09a: pop
      // 09b: pop
      // 09c: pop
      // 09d: ldc "Sessions.Count"
      // 09f: invokestatic dev/purxiy/features/mount/z.getInt (Lcom/sun/jna/Pointer;ILjava/lang/String;)I
      // 0a2: istore 11
      // 0a4: bipush 0
      // 0a5: istore 12
      // 0a7: iload 12
      // 0a9: iload 11
      // 0ab: if_icmpge 11a
      // 0ae: new com/sun/jna/ptr/PointerByReference
      // 0b1: dup
      // 0b2: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 0b5: astore 13
      // 0b7: iload 7
      // 0b9: ifne 11f
      // 0bc: iload 7
      // 0be: ifne 115
      // 0c1: aload 10
      // 0c3: bipush 4
      // 0c4: bipush 2
      // 0c5: anewarray 4
      // 0c8: dup
      // 0c9: bipush 0
      // 0ca: iload 12
      // 0cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cf: aastore
      // 0d0: dup
      // 0d1: bipush 1
      // 0d2: aload 13
      // 0d4: aastore
      // 0d5: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0d8: iflt 112
      // 0db: aload 13
      // 0dd: iload 7
      // 0df: ifne 0fc
      // 0e2: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 0e5: ifnonnull 0ed
      // 0e8: iload 7
      // 0ea: ifeq 112
      // 0ed: aload 0
      // 0ee: aload 13
      // 0f0: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 0f3: aload 4
      // 0f5: lload 5
      // 0f7: invokevirtual dev/purxiy/features/mount/i.T (Lcom/sun/jna/Pointer;Ljava/util/Set;J)V
      // 0fa: aload 13
      // 0fc: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 0ff: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 102: goto 112
      // 105: astore 14
      // 107: aload 13
      // 109: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 10c: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 10f: aload 14
      // 111: athrow
      // 112: iinc 12 1
      // 115: iload 7
      // 117: ifeq 0a7
      // 11a: aload 10
      // 11c: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 11f: goto 12c
      // 122: astore 15
      // 124: aload 10
      // 126: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 129: aload 15
      // 12b: athrow
      // 12c: aload 9
      // 12e: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 131: goto 13e
      // 134: astore 16
      // 136: aload 9
      // 138: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 13b: aload 16
      // 13d: athrow
      // 13e: return
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void T(Pointer var1, Set var2, long var3) throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      long var5 = var3 ^ 56683508210678L;
      Pointer var8 = dev.purxiy.features.mount.MountRoInitialize.queryInterface(var1, o);
      boolean var7 = false;
      byte var9 = 0;
      boolean var16 = false /* VF: Semaphore variable */;

      int var10000;
      label97: {
         label112: {
            try {
               var16 = true;
               var10000 = dev.purxiy.features.mount.MountRoInitialize.getInt(var8, 3, "Session.State");
               if (var7) {
                  var16 = false;
                  break label97;
               }

               if (var10000 == 2) {
                  var16 = false;
                  break label112;
               }

               var10000 = ((var2.contains(t(var8, var5))) ? 1 : 0);
               if (var7) {
                  var16 = false;
                  break label97;
               }

               if (var10000 == 0) {
                  var16 = false;
                  break label112;
               }

               Pointer var10 = dev.purxiy.features.mount.MountRoInitialize.queryInterface(var8, T);
               Pointer var11 = null;

               try {
                  var11 = dev.purxiy.features.mount.MountRoInitialize.queryInterface(var8, p);
               } catch (dev.purxiy.features.mount.MountRoInitialize.Inner_d var17) {
               }

               this.x.add(new MountEnumAudioEndpoints.z(var8, var10, var11));
               if (var7) {
                  var16 = false;
                  return;
               }

               var9 = 1;
               var16 = false;
            } finally {
               if (var16) {
                  if (var9 == 0) {
                     dev.purxiy.features.mount.MountRoInitialize.release(var8);
                  }
               }
            }

            if (var9 == 0) {
               dev.purxiy.features.mount.MountRoInitialize.release(var8);
            }

            return;
         }

         var10000 = var9;
      }

      if (var10000 == 0) {
         dev.purxiy.features.mount.MountRoInitialize.release(var8);
      }
   }

   private static String t(Pointer var0, long var1) {
      String var7;
      int var8;
      int var11;
      label49: {
         long var3;
         boolean var5;
         label43: {
            var3 = var1 ^ 113049062560414L;
            PointerByReference var6 = new PointerByReference();
            var5 = false;
            Pointer var10000 = var0;
            if (!var5) {
               short var10001 = 13333;
               long var10002 = 8906544785569468982L ^ var1;
               if (dev.purxiy.features.mount.MountRoInitialize.call(var0, 12, var6) < 0) {
                  break label43;
               }

               var10000 = var6.getValue();
            }

            var7 = dev.purxiy.features.mount.MountRoInitialize.taskString(var10000).toLowerCase(Locale.ROOT);
            int var15 = 2057667930 - (char)-16884;
            int var18 = 2057667930 - (char)-21120;
            var8 = var7.lastIndexOf(".exe");
            var11 = var8;
            if (var5) {
               break label49;
            }

            if (var8 > 0) {
               short var16 = 18656;
               long var19 = 8362719600345263808L ^ var1;
               var11 = var7.lastIndexOf(92, var8);
               short var20 = 23162;
               long var22 = 1678877260373277789L ^ var1;
               var11 = Math.max(var11, var7.lastIndexOf(124, var8)) + 1;
               break label49;
            }
         }

         IntByReference var10 = new IntByReference();
         short var17 = 12912;
         long var21 = 3951050533082846289L ^ var1;
         var11 = dev.purxiy.features.mount.MountRoInitialize.call(var0, 14, var10);
         if (!var5) {
            if (var11 < 0) {
               return "";
            }

            if (var5) {
               return (String)(Object)var10;
            }

            var11 = var10.getValue();
         }

         if (var11 != 0) {
            return ProcessHandle.of((long)var10.getValue() & g).flatMap(var0x -> var0x.info().command()).map(var2 -> {
               short var10002x = 19316;
               long var10003x = 8891647424269942734L ^ var3;
               int var10001x = var2.lastIndexOf(92);
               short var3x = 32585;
               long var10004 = 7710118427763493877L ^ var3;
               return var2.substring(Math.max(var10001x, var2.lastIndexOf(47)) + 1).toLowerCase(Locale.ROOT);
            }).orElse("");
         }

         return "";
      }

      int var9 = var11;
      return var7.substring(var9, var8 + 4);
   }

   boolean alive() throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {

      for (MountEnumAudioEndpoints.z var4 : this.x) {
         Pointer var10000 = var4.control();
         if (dev.purxiy.features.mount.MountRoInitialize.getInt(var10000, 3, "Session.State") == 2) {
            return false;
         }
      }

      return true;
   }

   float volume() throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      if (this.x.isEmpty()) {
         return -1.0F;
      } else {
         FloatByReference var3 = new FloatByReference();
         int var10000 = dev.purxiy.features.mount.MountRoInitialize.call(this.x.getFirst().volume(), 4, var3);
         dev.purxiy.features.mount.MountRoInitialize.check(var10000, "GetMasterVolume");
         return var3.getValue();
      }
   }

   boolean muted() throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      if (this.x.isEmpty()) {
         return false;
      } else {
         Pointer var10000 = this.x.getFirst().volume();
         return dev.purxiy.features.mount.MountRoInitialize.getInt(var10000, 6, "GetMute") != 0;
      }
   }

   void setVolume(float var1) throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      float var4 = Math.max(0.0F, Math.min(1.0F, var1));

      for (MountEnumAudioEndpoints.z var6 : this.x) {
         int var10000 = dev.purxiy.features.mount.MountRoInitialize.call(var6.volume(), 3, var4, null);
         dev.purxiy.features.mount.MountRoInitialize.check(var10000, "SetMasterVolume");
      }
   }

   void setMuted(boolean var1) throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {

      for (MountEnumAudioEndpoints.z var5 : this.x) {
         int var10000 = dev.purxiy.features.mount.MountRoInitialize.call(var5.volume(), 5, var1 ? 1 : 0, null);
         dev.purxiy.features.mount.MountRoInitialize.check(var10000, "SetMute");
      }
   }

   float peak() throws dev.purxiy.features.mount.MountRoInitialize.Inner_d {
      float var1 = 0.0F;
      FloatByReference var2 = new FloatByReference();

      for (MountEnumAudioEndpoints.z var4 : this.x) {
         if (var4.meter() != null && dev.purxiy.features.mount.MountRoInitialize.call(var4.meter(), 3, var2) >= 0) {
            var1 = Math.max(var1, var2.getValue());
         }
      }

      return var1;
   }
   static {
      long var13 = 51096964766219L;
      String[] var11 = new String[17];
      int var9 = 0;
      String var8 = "A\u009d¤÷hÍ²g¬$\u0006\u0013\u0093hj\u0014\u0018Ó\u008f \tê\u001d\u008f£\u008cs;R/R%µ,ó©$âºw\u0003\u0097\u001dÞ\u008f\u009a¯#&É£[ºË\u0010Þ\fç\bÏl\u009c&\u0086º(ÒÅOiAÐã$C\u0084&Tæl\u000bí°\"\u001d*\u001b\u001e {ÔçCk\"åÊðëÁ%°ql§ÙöBXì$5§¹\u008d\u001c\u0082³@\u0016W¸oþ\u0013SÞÌ¬ø\u0017W:$T\u0000RÑ$\u0082ØÖ¨\u008e\u001f\u007f*\u000fvQÔnfþs\u0001\u0094è\u0001\u008as[v$\u0099Å8PÅj\u008akÂw&¦¤h´±@M\u0017ßÛ\u0000îÈ©³eYw£\u0080r\u0013-¶ä\u0007Úë×9\u0012\u0013z\u000eþ\u0011ÂXKÝÅìG\u0094¬«Ý\\\rD]\u0095Ñ¡ì\u0098\u0097\u0091:ª®Ù\u0007\u0089\u001d+ç\u008dÈ\u0089\r\u0086ËÍ\u0003ª¶ùÜ½S/\u0083i\u0012t¾AÙÕ*1QÓ|Va½-\u0006;§w\rY\u0011ÆBdÍvøâÌÂ\u0012S\u0004B\u0096\u008c¾";
      int var10 = "A\u009d¤÷hÍ²g¬$\u0006\u0013\u0093hj\u0014\u0018Ó\u008f \tê\u001d\u008f£\u008cs;R/R%µ,ó©$âºw\u0003\u0097\u001dÞ\u008f\u009a¯#&É£[ºË\u0010Þ\fç\bÏl\u009c&\u0086º(ÒÅOiAÐã$C\u0084&Tæl\u000bí°\"\u001d*\u001b\u001e {ÔçCk\"åÊðëÁ%°ql§ÙöBXì$5§¹\u008d\u001c\u0082³@\u0016W¸oþ\u0013SÞÌ¬ø\u0017W:$T\u0000RÑ$\u0082ØÖ¨\u008e\u001f\u007f*\u000fvQÔnfþs\u0001\u0094è\u0001\u008as[v$\u0099Å8PÅj\u008akÂw&¦¤h´±@M\u0017ßÛ\u0000îÈ©³eYw£\u0080r\u0013-¶ä\u0007Úë×9\u0012\u0013z\u000eþ\u0011ÂXKÝÅìG\u0094¬«Ý\\\rD]\u0095Ñ¡ì\u0098\u0097\u0091:ª®Ù\u0007\u0089\u001d+ç\u008dÈ\u0089\r\u0086ËÍ\u0003ª¶ùÜ½S/\u0083i\u0012t¾AÙÕ*1QÓ|Va½-\u0006;§w\rY\u0011ÆBdÍvøâÌÂ\u0012S\u0004B\u0096\u008c¾"
         .length();
      char var7 = 15;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label65: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var12 = 0;
               var48 = var28;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var28;
                  var10004 = var12;
               } else {
                  var48 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var65 = var28;
                  var10004 = var12;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var12 % 7) {
                     case 0 -> 42;
                     case 1 -> 54;
                     case 2 -> 18;
                     case 3 -> 6;
                     case 4 -> 37;
                     case 5 -> 100;
                     default -> 34;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var48;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var65 = var48;
                     var10004 = var12;
                  }
               }
            }

            String var72 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var72;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[17];
                     long[] var4 = new long[8];
                     int var1 = 0;
                     String var2 = "\u0082º\u0018n0ÎØL\u008dz\rµ´\r\"\u008f9µ\u009bÎ\u00ad2^)³¢\u000b^ìõ\u0095WÆ6q¹\u0085x¹¨yÅ\u0097\u0087,\\¡\u001f";
                     int var3 = "\u0082º\u0018n0ÎØL\u008dz\rµ´\r\"\u008f9µ\u009bÎ\u00ad2^)³¢\u000b^ìõ\u0095WÆ6q¹\u0085x¹¨yÅ\u0097\u0087,\\¡\u001f".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var35 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var35 = var1++;
                        long var54 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var73 = -1;

                        while (true) {
                           long var76 = var54 ^ var13;
                           switch (var73) {
                              case 0:
                                 var19[var35] = var76;
                                 if (var0 >= var3) {
                                    c = var4;
                                    f = new Integer[8];
                                    short var20 = 21404;
                                    d = 2;
                                    long var56 = 51093192107508L ^ var13;
                                    int var39 = -1;
                                    g = var56;
                                    int var21 = -261091440 + -((char)-15308);
                                    var39 = 261091440 + (char)-26171;
                                    int var57 = (int)var13;
                                    H = dev.purxiy.features.mount.MountRoInitialize.guid("BCDE0395-E52F-467C-8E3D-C4579291692E");
                                    int var22 = -261091440 + -((char)-15301);
                                    var39 = 261091440 + (char)-10849;
                                    int var58 = (int)var13;
                                    e = dev.purxiy.features.mount.MountRoInitialize.guid("A95664D2-9614-4F35-A746-DE8DB63617E6");
                                    int var23 = -261091440 + -((char)-15283);
                                    var39 = 261091440 + (char)-3901;
                                    int var59 = (int)var13;
                                    Z = dev.purxiy.features.mount.MountRoInitialize.guid("77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F");
                                    int var24 = -261091440 + -((char)-15303);
                                    var39 = 261091440 + (char)-17210;
                                    int var60 = (int)var13;
                                    o = dev.purxiy.features.mount.MountRoInitialize.guid("BFB7FF88-7239-4FC9-8FA2-07C950BE9C6D");
                                    int var25 = -261091440 + -((char)-15297);
                                    var39 = -261091440 + -((char)-10958);
                                    int var61 = (int)var13;
                                    T = dev.purxiy.features.mount.MountRoInitialize.guid("87CE5498-68D6-44E5-9215-6DA47EF883D8");
                                    int var26 = -261091440 + -((char)-15296);
                                    var39 = -261091440 + -((char)-9035);
                                    int var62 = (int)var13;
                                    p = dev.purxiy.features.mount.MountRoInitialize.guid("C02216F6-8C67-4B5B-9D00-D008E73E0064");
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var76;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u00967¬É¬Ì02VÁ½(\u0017\n\u008f¼";
                                 var3 = "\u00967¬É¬Ì02VÁ½(\u0017\n\u008f¼".length();
                                 var0 = 0;
                           }

                           int var37 = var0;
                           var0 += 8;
                           var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var35 = var1++;
                           var54 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var73 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var72;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u008eMÈ\u0007\u0082\u009aÙ\u0095z32Þ7\u0004úL\u008dú*è\u000e·\u001aÙ\fà;\u001fkr\u001dËìóÙ\u0083$#\u0000£PCþ±W\u0000º\ncÙ\u000bY£úÍ§«¸¯X¤(8ã\u009f\u001eQ\u001f\u0080£\u009fÚ\u0019";
                  var10 = "\u008eMÈ\u0007\u0082\u009aÙ\u0095z32Þ7\u0004úL\u008dú*è\u000e·\u001aÙ\fà;\u001fkr\u001dËìóÙ\u0083$#\u0000£PCþ±W\u0000º\ncÙ\u000bY£úÍ§«¸¯X¤(8ã\u009f\u001eQ\u001f\u0080£\u009fÚ\u0019"
                     .length();
                  var7 = '$';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static record z(Pointer s, Pointer r, @Nullable Pointer m) {
      public Pointer control() {
         return this.s;
      }

      public Pointer volume() {
         return this.r;
      }

      @Nullable
      public Pointer meter() {
         return this.m;
      }
   }
}
