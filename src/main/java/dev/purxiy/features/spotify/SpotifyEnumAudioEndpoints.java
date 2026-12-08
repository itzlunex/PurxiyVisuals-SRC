package dev.purxiy.features.spotify;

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

final class SpotifyEnumAudioEndpoints {
   private static final Memory B;
   private static final Memory P;
   private static final Memory w;
   private static final Memory N;
   private static final Memory J;
   private static final Memory L;
   private static final int H = 0;
   private static final int e = 1;
   private static final int t;
   @Nullable
   private Pointer s;
   private final List<SpotifyEnumAudioEndpoints.h> K = new ArrayList<>();
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long f;

   boolean open() {
      return this.s != null;
   }

   void start() throws SpotifyRoInitialize.Inner_b {
      dev.purxiy.features.spotify.SpotifyRoInitialize.initThread();
      this.s = dev.purxiy.features.spotify.SpotifyRoInitialize.createInstance(B, P);
   }

   void close() {
      long var1 = 78329742193013L;
      long var3 = var1 ^ 101349591351121L;
      this.o(var3);
      dev.purxiy.features.spotify.SpotifyRoInitialize.release(this.s);
      this.s = null;
   }

   boolean found() {
      return !this.K.isEmpty();
   }

   private void o(long var1) {
      Iterator var4 = this.K.iterator();
      boolean var3 = false;

      while (true) {
         if (var4.hasNext()) {
            SpotifyEnumAudioEndpoints.h var5 = (SpotifyEnumAudioEndpoints.h)var4.next();
            boolean var10000 = var3;
            if (var1 > 1L) {
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var5.meter());
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var5.volume());
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var5.control());
               if (var3) {
                  break;
               }

               var10000 = var3;
            }

            if (!var10000) {
               continue;
            }
         }

         if (var1 > 1L) {
            this.K.clear();
         }
         break;
      }
   }

   void find(Set<String> var1) throws SpotifyRoInitialize.Inner_b {
      long var2 = 54845714840850L;
      long var4 = var2 ^ 69308053302940L;
      long var6 = var2 ^ 47215000105782L;
      this.o(var6);
      Pointer var8 = this.s;
      if (var8 != null && !var1.isEmpty()) {
         PointerByReference var9 = new PointerByReference();
         int var10000 = dev.purxiy.features.spotify.SpotifyRoInitialize.call(var8, 3, 0, 1, var9);
         dev.purxiy.features.spotify.SpotifyRoInitialize.check(var10000, "EnumAudioEndpoints");
         Pointer var10 = var9.getValue();
         if (var10 != null) {
            try {
               int var11 = dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(var10, 3, "Devices.Count");

               for (int var12 = 0; var12 < var11; var12++) {
                  PointerByReference var13 = new PointerByReference();
                  if (dev.purxiy.features.spotify.SpotifyRoInitialize.call(var10, 4, var12, var13) >= 0 && var13.getValue() != null) {
                     try {
                        this.N(var4, var13.getValue(), var1);
                     } finally {
                        dev.purxiy.features.spotify.SpotifyRoInitialize.release(var13.getValue());
                     }
                  }
               }
            } finally {
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var10);
            }
         }
      }
   }

   private void N(long param1, Pointer param3, Set param4) throws SpotifyRoInitialize.Inner_b {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 1
      // 001: dup2
      // 002: ldc2_w 92731341964300
      // 005: lxor
      // 006: dup2
      // 007: bipush 48
      // 009: lushr
      // 00a: l2i
      // 00b: istore 5
      // 00d: dup2
      // 00e: bipush 16
      // 010: lshl
      // 011: bipush 16
      // 013: lushr
      // 014: lstore 6
      // 016: pop2
      // 017: pop2
      // 018: bipush 0
      // 019: new com/sun/jna/ptr/PointerByReference
      // 01c: dup
      // 01d: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 020: astore 9
      // 022: istore 8
      // 024: aload 3
      // 025: iload 8
      // 027: ifne 060
      // 02a: bipush 3
      // 02b: bipush 4
      // 02c: anewarray 4
      // 02f: dup
      // 030: bipush 0
      // 031: getstatic dev/purxiy/features/spotify/s.w Lcom/sun/jna/Memory;
      // 034: aastore
      // 035: dup
      // 036: bipush 1
      // 037: sipush 22533
      // 03a: ldc2_w 7583522832456923104
      // 03d: lload 1
      // 03e: lxor
      // 03f: pop2
      // 040: pop
      // 041: ldc 23
      // 043: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 046: aastore
      // 047: dup
      // 048: bipush 2
      // 049: aconst_null
      // 04a: aastore
      // 04b: dup
      // 04c: bipush 3
      // 04d: aload 9
      // 04f: aastore
      // 050: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 053: iflt 063
      // 056: aload 9
      // 058: iload 8
      // 05a: ifne 066
      // 05d: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 060: ifnonnull 064
      // 063: return
      // 064: aload 9
      // 066: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 069: astore 10
      // 06b: aload 10
      // 06d: bipush 5
      // 06e: ldc -893635260
      // 070: sipush -7591
      // 073: isub
      // 074: ldc 893635260
      // 076: sipush 15011
      // 079: isub
      // 07a: lload 1
      // 07b: l2i
      // 07c: pop
      // 07d: pop
      // 07e: pop
      // 07f: ldc "GetSessionEnumerator"
      // 081: invokestatic dev/purxiy/features/spotify/w.getObject (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 084: astore 11
      // 086: aload 11
      // 088: iload 8
      // 08a: ifne 098
      // 08d: ifnonnull 096
      // 090: aload 10
      // 092: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 095: return
      // 096: aload 11
      // 098: bipush 3
      // 099: ldc -893635260
      // 09b: sipush -7594
      // 09e: isub
      // 09f: ldc -893635260
      // 0a1: sipush -2700
      // 0a4: iadd
      // 0a5: lload 1
      // 0a6: l2i
      // 0a7: pop
      // 0a8: pop
      // 0a9: pop
      // 0aa: ldc "Sessions.Count"
      // 0ac: invokestatic dev/purxiy/features/spotify/w.getInt (Lcom/sun/jna/Pointer;ILjava/lang/String;)I
      // 0af: istore 12
      // 0b1: bipush 0
      // 0b2: istore 13
      // 0b4: iload 13
      // 0b6: iload 12
      // 0b8: if_icmpge 12d
      // 0bb: new com/sun/jna/ptr/PointerByReference
      // 0be: dup
      // 0bf: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 0c2: astore 14
      // 0c4: iload 8
      // 0c6: ifne 132
      // 0c9: iload 8
      // 0cb: ifne 128
      // 0ce: aload 11
      // 0d0: bipush 4
      // 0d1: bipush 2
      // 0d2: anewarray 4
      // 0d5: dup
      // 0d6: bipush 0
      // 0d7: iload 13
      // 0d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dc: aastore
      // 0dd: dup
      // 0de: bipush 1
      // 0df: aload 14
      // 0e1: aastore
      // 0e2: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0e5: iflt 125
      // 0e8: aload 14
      // 0ea: iload 8
      // 0ec: ifne 10f
      // 0ef: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 0f2: ifnonnull 0fa
      // 0f5: iload 8
      // 0f7: ifeq 125
      // 0fa: aload 0
      // 0fb: aload 14
      // 0fd: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 100: iload 5
      // 102: i2s
      // 103: swap
      // 104: lload 6
      // 106: dup2_x1
      // 107: pop2
      // 108: aload 4
      // 10a: invokevirtual dev/purxiy/features/spotify/s.T (SJLcom/sun/jna/Pointer;Ljava/util/Set;)V
      // 10d: aload 14
      // 10f: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 112: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 115: goto 125
      // 118: astore 15
      // 11a: aload 14
      // 11c: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 11f: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 122: aload 15
      // 124: athrow
      // 125: iinc 13 1
      // 128: iload 8
      // 12a: ifeq 0b4
      // 12d: aload 11
      // 12f: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 132: goto 13f
      // 135: astore 16
      // 137: aload 11
      // 139: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 13c: aload 16
      // 13e: athrow
      // 13f: aload 10
      // 141: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 144: goto 151
      // 147: astore 17
      // 149: aload 10
      // 14b: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 14e: aload 17
      // 150: athrow
      // 151: return
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void T(short var1, long var2, Pointer var4, Set var5) throws SpotifyRoInitialize.Inner_b {
      byte var30 = 0;
      long var6 = (long)var1 << 48 | var2 << 16 >>> 16;
      long var8 = var6 ^ 85145095390529L;
      Pointer var11 = dev.purxiy.features.spotify.SpotifyRoInitialize.queryInterface(var4, N);
      byte var10 = 0;
      byte var12 = 0;
      boolean var19 = false /* VF: Semaphore variable */;

      int var10000;
      label116: {
         label130: {
            label114: {
               try {
                  var19 = true;
                  var10000 = dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(var11, 3, a(2014283760 - (char)-20216, 2014283760 - (char)-14493, (int)var6));
                  if (var10 != 0) {
                     var19 = false;
                     break label116;
                  }

                  byte var10001 = 2;
                  if (var2 > 1L) {
                     if (var10000 == 2) {
                        var19 = false;
                        break label130;
                     }

                     var10000 = ((var5.contains(A(var8, var11))) ? 1 : 0);
                     var10001 = var10;
                  }

                  if (var10001 != 0) {
                     var19 = false;
                     break label116;
                  }

                  if (var10000 == 0) {
                     var19 = false;
                     break label130;
                  }

                  Pointer var13 = dev.purxiy.features.spotify.SpotifyRoInitialize.queryInterface(var11, J);
                  Pointer var14 = null;

                  try {
                     var14 = dev.purxiy.features.spotify.SpotifyRoInitialize.queryInterface(var11, L);
                  } catch (SpotifyRoInitialize.Inner_b var20) {
                  }

                  var30 = ((this.K.add(new SpotifyEnumAudioEndpoints.h(var11, var13, var14))) ? (byte)1 : (byte)0);
                  if (var1 < 0) {
                     var19 = false;
                     break label114;
                  }

                  if (var10 != 0) {
                     var19 = false;
                     return;
                  }

                  var12 = 1;
                  var19 = false;
               } finally {
                  if (var19) {
                     if (var12 == 0) {
                        dev.purxiy.features.spotify.SpotifyRoInitialize.release(var11);
                     }
                  }
               }

               var30 = var12;
            }

            if (var30 == 0) {
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var11);
            }

            return;
         }

         var10000 = var12;
      }

      if (var10000 == 0) {
         dev.purxiy.features.spotify.SpotifyRoInitialize.release(var11);
      }
   }

   private static String A(long var0, Pointer var2) {
      String var7;
      int var8;
      int var11;
      label49: {
         long var3;
         boolean var5;
         label43: {
            var3 = var0 ^ 54772114904021L;
            PointerByReference var6 = new PointerByReference();
            var5 = false;
            Pointer var10000 = var2;
            if (!var5) {
               if (dev.purxiy.features.spotify.SpotifyRoInitialize.call(var2, a(3539, 1710294228543808382L ^ var0), var6) < 0) {
                  break label43;
               }

               var10000 = var6.getValue();
            }

            var7 = dev.purxiy.features.spotify.SpotifyRoInitialize.taskString(var10000).toLowerCase(Locale.ROOT);
            var8 = var7.lastIndexOf(a(455337180 + (char)-20782, -455337180 + -((char)-20987), (int)var0));
            var11 = var8;
            if (var5) {
               break label49;
            }

            if (var8 > 0) {
               var11 = Math.max(var7.lastIndexOf(a(2642, 514072766702462206L ^ var0), var8), var7.lastIndexOf(a(30283, 5282610320147175648L ^ var0), var8)) + 1;
               break label49;
            }
         }

         IntByReference var10 = new IntByReference();
         var11 = dev.purxiy.features.spotify.SpotifyRoInitialize.call(var2, a(26792, 6336735865877972481L ^ var0), var10);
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
            return ProcessHandle.of((long)var10.getValue() & f)
               .flatMap(var0x -> var0x.info().command())
               .map(
                  var2x -> var2x.substring(
                           Math.max(var2x.lastIndexOf(a(8629, 7006039681160600778L ^ var3)), var2x.lastIndexOf(a(456, 7983333336750521523L ^ var3))) + 1
                        )
                        .toLowerCase(Locale.ROOT)
               )
               .orElse("");
         }

         return "";
      }

      int var9 = var11;
      return var7.substring(var9, var8 + 4);
   }

   boolean alive() throws SpotifyRoInitialize.Inner_b {

      for (SpotifyEnumAudioEndpoints.h var4 : this.K) {
         Pointer var10000 = var4.control();
         if (dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(var10000, 3, "Session.State") == 2) {
            return false;
         }
      }

      return true;
   }

   float volume() throws SpotifyRoInitialize.Inner_b {
      if (this.K.isEmpty()) {
         return -1.0F;
      } else {
         FloatByReference var3 = new FloatByReference();
         int var10000 = dev.purxiy.features.spotify.SpotifyRoInitialize.call(this.K.getFirst().volume(), 4, var3);
         dev.purxiy.features.spotify.SpotifyRoInitialize.check(var10000, "GetMasterVolume");
         return var3.getValue();
      }
   }

   boolean muted() throws SpotifyRoInitialize.Inner_b {
      if (this.K.isEmpty()) {
         return false;
      } else {
         Pointer var10000 = this.K.getFirst().volume();
         return dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(var10000, 6, "GetMute") != 0;
      }
   }

   void setVolume(float var1) throws SpotifyRoInitialize.Inner_b {
      float var4 = Math.max(0.0F, Math.min(1.0F, var1));

      for (SpotifyEnumAudioEndpoints.h var6 : this.K) {
         int var10000 = dev.purxiy.features.spotify.SpotifyRoInitialize.call(var6.volume(), 3, var4, null);
         dev.purxiy.features.spotify.SpotifyRoInitialize.check(var10000, "SetMasterVolume");
      }
   }

   void setMuted(boolean var1) throws SpotifyRoInitialize.Inner_b {

      for (SpotifyEnumAudioEndpoints.h var5 : this.K) {
         int var10000 = dev.purxiy.features.spotify.SpotifyRoInitialize.call(var5.volume(), 5, var1 ? 1 : 0, null);
         dev.purxiy.features.spotify.SpotifyRoInitialize.check(var10000, "SetMute");
      }
   }

   float peak() throws SpotifyRoInitialize.Inner_b {
      float var1 = 0.0F;
      FloatByReference var2 = new FloatByReference();

      for (SpotifyEnumAudioEndpoints.h var4 : this.K) {
         if (var4.meter() != null && dev.purxiy.features.spotify.SpotifyRoInitialize.call(var4.meter(), 3, var2) >= 0) {
            var1 = Math.max(var1, var2.getValue());
         }
      }

      return var1;
   }
   static {
      long var13 = 79464197499314L;
      String[] var11 = new String[17];
      int var9 = 0;
      String var8 = "F\u0006Aù:Èä\u0091:¯@Ía\u009f\u00074G\u009eï:èp\u000fwlö\u008a#CÔi9q÷¸\u008c\u0012V\u000fè.\u0093Â\u008fJAH\u008bU¡<F\u0082\u000f$\u0092,Í.z\u0084ri\u0084£\u00ad=ô\u0014agnÔÓÍL\u009dEï\u009fV\u0082êT\u008cpÔ\fØZ\u0085\u0014¸Õ\u000f£\u0018»0z_¦¯\u007fè¨Ú\u008c0ZBF$ý®28Ü\\\u001d\u0092»GIQyúìÊÛiá»x\u0002\u008dû½¥,¸Vß.=\u008b\f:£$.;N]ã¹CøQÔ\u0013\u001eª2\u0006£ò@>«\u0080r\u0087É7à\u0016}¥ª¦¥\u0081\u009f\u0091å$é\u00adç2ß\u0081#\u008fìúÕ0#Rø«[¾³a3{±·Ç(\u0081\u0082:sZyHw\u0080\u0095$ëDÂ\u009f ¯'\u0006ü\n¬\u0093\u0019\u001a\u009eÔç\u009eZüxÉeÀ\u008a²e'\u008b8%Qt£|`\r\u0086\u008bYH9þ\u0084\nK\u001d²Kû\u0007\u009a6ÝÁR-}\rûXö2Ì±:ã\u009c Hì¤\u0004§\u0082¤\u007f\rÍòÀ}¥\u000bAÿ]¸v\u009dä";
      int var10 = "F\u0006Aù:Èä\u0091:¯@Ía\u009f\u00074G\u009eï:èp\u000fwlö\u008a#CÔi9q÷¸\u008c\u0012V\u000fè.\u0093Â\u008fJAH\u008bU¡<F\u0082\u000f$\u0092,Í.z\u0084ri\u0084£\u00ad=ô\u0014agnÔÓÍL\u009dEï\u009fV\u0082êT\u008cpÔ\fØZ\u0085\u0014¸Õ\u000f£\u0018»0z_¦¯\u007fè¨Ú\u008c0ZBF$ý®28Ü\\\u001d\u0092»GIQyúìÊÛiá»x\u0002\u008dû½¥,¸Vß.=\u008b\f:£$.;N]ã¹CøQÔ\u0013\u001eª2\u0006£ò@>«\u0080r\u0087É7à\u0016}¥ª¦¥\u0081\u009f\u0091å$é\u00adç2ß\u0081#\u008fìúÕ0#Rø«[¾³a3{±·Ç(\u0081\u0082:sZyHw\u0080\u0095$ëDÂ\u009f ¯'\u0006ü\n¬\u0093\u0019\u001a\u009eÔç\u009eZüxÉeÀ\u008a²e'\u008b8%Qt£|`\r\u0086\u008bYH9þ\u0084\nK\u001d²Kû\u0007\u009a6ÝÁR-}\rûXö2Ì±:ã\u009c Hì¤\u0004§\u0082¤\u007f\rÍòÀ}¥\u000bAÿ]¸v\u009dä"
         .length();
      char var7 = 14;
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
                     case 0 -> 84;
                     case 1 -> 39;
                     case 2 -> 73;
                     case 3 -> 103;
                     case 4 -> 79;
                     case 5 -> 105;
                     default -> 96;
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
                     String var2 = "ë\u009ea¤¹¦X\u0003/\u0086\u001fY\u0080gßÓÖz\u001d\u009aVÄ0\u0092ppÞUD\u0098Ô8{Æ9µùE=~â\u0013ÿ®GW\rË";
                     int var3 = "ë\u009ea¤¹¦X\u0003/\u0086\u001fY\u0080gßÓÖz\u001d\u009aVÄ0\u0092ppÞUD\u0098Ô8{Æ9µùE=~â\u0013ÿ®GW\rË".length();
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
                                    d = new Integer[8];
                                    short var20 = 25934;
                                    t = 2;
                                    long var56 = 79462477354573L ^ var13;
                                    int var39 = -1;
                                    f = var56;
                                    int var21 = -1287369540 + -25576;
                                    var39 = 1287369540 + (char)-17391;
                                    int var57 = (int)var13;
                                    B = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("BCDE0395-E52F-467C-8E3D-C4579291692E");
                                    int var22 = -1287369540 + -25574;
                                    var39 = 1287369540 + (char)-13227;
                                    int var58 = (int)var13;
                                    P = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("A95664D2-9614-4F35-A746-DE8DB63617E6");
                                    int var23 = -1287369540 + -25594;
                                    var39 = 1287369540 + (char)-28034;
                                    int var59 = (int)var13;
                                    w = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F");
                                    int var24 = -1287369540 + -25575;
                                    var39 = 1287369540 + 26590;
                                    int var60 = (int)var13;
                                    N = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("BFB7FF88-7239-4FC9-8FA2-07C950BE9C6D");
                                    int var25 = -1287369540 + -25569;
                                    var39 = -1287369540 + -((char)-30833);
                                    int var61 = (int)var13;
                                    J = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("87CE5498-68D6-44E5-9215-6DA47EF883D8");
                                    int var26 = -1287369540 + -25570;
                                    var39 = 1287369540 + (char)-24759;
                                    int var62 = (int)var13;
                                    L = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("C02216F6-8C67-4B5B-9D00-D008E73E0064");
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var76;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ÞDk¤«H#íþj{\u0014eÊô2";
                                 var3 = "ÞDk¤«H#íþj{\u0014eÊô2".length();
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

                  var8 = "X\u008bP<ö·Z=çe\u0093C$fê\u000b®2$\u0087p£\u001dBv\u009e\u0099¼÷ÞËb\u0011ñ¹{Í\u0096\u008a\u0091T$OäD[\u001fÖ\u0018\u0092ê\u0013óÃK";
                  var10 = "X\u008bP<ö·Z=çe\u0093C$fê\u000b®2$\u0087p£\u001dBv\u009e\u0099¼÷ÞËb\u0011ñ¹{Í\u0096\u008a\u0091T$OäD[\u001fÖ\u0018\u0092ê\u0013óÃK"
                     .length();
                  var7 = 18;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 16736) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 84;
            case 1 -> 203;
            case 2 -> 132;
            case 3 -> 15;
            case 4 -> 251;
            case 5 -> 92;
            case 6 -> 183;
            case 7 -> 240;
            case 8 -> 224;
            case 9 -> 215;
            case 10 -> 81;
            case 11 -> 131;
            case 12 -> 22;
            case 13 -> 189;
            case 14 -> 193;
            case 15 -> 211;
            case 16 -> 0;
            case 17 -> 194;
            case 18 -> 245;
            case 19 -> 235;
            case 20 -> 157;
            case 21 -> 191;
            case 22 -> 187;
            case 23 -> 2;
            case 24 -> 110;
            case 25 -> 159;
            case 26 -> 212;
            case 27 -> 220;
            case 28 -> 195;
            case 29 -> 41;
            case 30 -> 253;
            case 31 -> 196;
            case 32 -> 17;
            case 33 -> 55;
            case 34 -> 172;
            case 35 -> 9;
            case 36 -> 186;
            case 37 -> 12;
            case 38 -> 201;
            case 39 -> 145;
            case 40 -> 68;
            case 41 -> 47;
            case 42 -> 176;
            case 43 -> 96;
            case 44 -> 42;
            case 45 -> 77;
            case 46 -> 58;
            case 47 -> 204;
            case 48 -> 112;
            case 49 -> 209;
            case 50 -> 158;
            case 51 -> 248;
            case 52 -> 229;
            case 53 -> 120;
            case 54 -> 59;
            case 55 -> 198;
            case 56 -> 102;
            case 57 -> 129;
            case 58 -> 175;
            case 59 -> 71;
            case 60 -> 16;
            case 61 -> 171;
            case 62 -> 11;
            case 63 -> 135;
            case 64 -> 166;
            case 65 -> 52;
            case 66 -> 244;
            case 67 -> 54;
            case 68 -> 219;
            case 69 -> 122;
            case 70 -> 64;
            case 71 -> 137;
            case 72 -> 249;
            case 73 -> 91;
            case 74 -> 32;
            case 75 -> 225;
            case 76 -> 234;
            case 77 -> 23;
            case 78 -> 100;
            case 79 -> 202;
            case 80 -> 178;
            case 81 -> 94;
            case 82 -> 95;
            case 83 -> 118;
            case 84 -> 188;
            case 85 -> 51;
            case 86 -> 35;
            case 87 -> 39;
            case 88 -> 150;
            case 89 -> 148;
            case 90 -> 165;
            case 91 -> 63;
            case 92 -> 227;
            case 93 -> 56;
            case 94 -> 232;
            case 95 -> 143;
            case 96 -> 79;
            case 97 -> 177;
            case 98 -> 116;
            case 99 -> 37;
            case 100 -> 154;
            case 101 -> 33;
            case 102 -> 241;
            case 103 -> 86;
            case 104 -> 237;
            case 105 -> 238;
            case 106 -> 167;
            case 107 -> 48;
            case 108 -> 66;
            case 109 -> 83;
            case 110 -> 210;
            case 111 -> 218;
            case 112 -> 125;
            case 113 -> 50;
            case 114 -> 144;
            case 115 -> 169;
            case 116 -> 213;
            case 117 -> 31;
            case 118 -> 121;
            case 119 -> 69;
            case 120 -> 128;
            case 121 -> 126;
            case 122 -> 88;
            case 123 -> 231;
            case 124 -> 108;
            case 125 -> 233;
            case 126 -> 190;
            case 127 -> 49;
            case 128 -> 97;
            case 129 -> 124;
            case 130 -> 247;
            case 131 -> 45;
            case 132 -> 242;
            case 133 -> 53;
            case 134 -> 168;
            case 135 -> 10;
            case 136 -> 28;
            case 137 -> 173;
            case 138 -> 104;
            case 139 -> 3;
            case 140 -> 103;
            case 141 -> 174;
            case 142 -> 1;
            case 143 -> 61;
            case 144 -> 13;
            case 145 -> 105;
            case 146 -> 40;
            case 147 -> 197;
            case 148 -> 199;
            case 149 -> 250;
            case 150 -> 89;
            case 151 -> 134;
            case 152 -> 67;
            case 153 -> 90;
            case 154 -> 114;
            case 155 -> 20;
            case 156 -> 62;
            case 157 -> 246;
            case 158 -> 70;
            case 159 -> 99;
            case 160 -> 136;
            case 161 -> 127;
            case 162 -> 38;
            case 163 -> 8;
            case 164 -> 34;
            case 165 -> 14;
            case 166 -> 138;
            case 167 -> 78;
            case 168 -> 179;
            case 169 -> 252;
            case 170 -> 130;
            case 171 -> 239;
            case 172 -> 6;
            case 173 -> 109;
            case 174 -> 205;
            case 175 -> 117;
            case 176 -> 214;
            case 177 -> 192;
            case 178 -> 182;
            case 179 -> 217;
            case 180 -> 30;
            case 181 -> 111;
            case 182 -> 106;
            case 183 -> 170;
            case 184 -> 184;
            case 185 -> 147;
            case 186 -> 25;
            case 187 -> 149;
            case 188 -> 107;
            case 189 -> 65;
            case 190 -> 72;
            case 191 -> 24;
            case 192 -> 119;
            case 193 -> 185;
            case 194 -> 80;
            case 195 -> 5;
            case 196 -> 101;
            case 197 -> 75;
            case 198 -> 164;
            case 199 -> 161;
            case 200 -> 216;
            case 201 -> 155;
            case 202 -> 153;
            case 203 -> 206;
            case 204 -> 228;
            case 205 -> 46;
            case 206 -> 73;
            case 207 -> 221;
            case 208 -> 151;
            case 209 -> 74;
            case 210 -> 142;
            case 211 -> 140;
            case 212 -> 43;
            case 213 -> 57;
            case 214 -> 156;
            case 215 -> 85;
            case 216 -> 152;
            case 217 -> 60;
            case 218 -> 113;
            case 219 -> 76;
            case 220 -> 208;
            case 221 -> 4;
            case 222 -> 18;
            case 223 -> 254;
            case 224 -> 200;
            case 225 -> 19;
            case 226 -> 162;
            case 227 -> 133;
            case 228 -> 146;
            case 229 -> 230;
            case 230 -> 26;
            case 231 -> 123;
            case 232 -> 222;
            case 233 -> 27;
            case 234 -> 180;
            case 235 -> 160;
            case 236 -> 236;
            case 237 -> 21;
            case 238 -> 207;
            case 239 -> 98;
            case 240 -> 29;
            case 241 -> 163;
            case 242 -> 36;
            case 243 -> 255;
            case 244 -> 181;
            case 245 -> 243;
            case 246 -> 223;
            case 247 -> 139;
            case 248 -> 44;
            case 249 -> 7;
            case 250 -> 115;
            case 251 -> 82;
            case 252 -> 93;
            case 253 -> 87;
            case 254 -> 226;
            default -> 141;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31854;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static record h(Pointer a, Pointer R, @Nullable Pointer D) {
      public Pointer control() {
         return this.a;
      }

      public Pointer volume() {
         return this.R;
      }

      @Nullable
      public Pointer meter() {
         return this.D;
      }
   }
}
