package dev.purxiy.features.mount;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;
import java.util.Locale;
import javax.annotation.Nullable;

final class MountRequestAsync {
   private static final String u;
   private static final Memory a;
   private static final long Y;
   private static final long l;
   private static final long B;
   private static final long f;
   private static final int p;
   @Nullable
   private Pointer q;
   @Nullable
   private Pointer v;
   private String o = "";
   private boolean X = true;
   private long n;
   private long t;
   private long E;
   private int y;
   private String C = "";
   private String i = "";
   private String c = "";
   private long T;
   private boolean J;
   private int L;
   private long z = -1L;
   private long r = -1L;
   private MountISO885916.n d = MountISO885916.n.k;
   @Nullable
   byte[] G;
   private static final String[] b;
   private static final String[] e;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] j;
   private static final Long[] k;

   boolean open() {
      return this.q != null;
   }

   void start() throws MountRoInitialize.Inner_d {
      dev.purxiy.features.mount.MountRoInitialize.initThread();
      Pointer var3 = dev.purxiy.features.mount.MountRoInitialize.activationFactory("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager", a);

      try {
         Pointer var4 = dev.purxiy.features.mount.MountRoInitialize.getRequired(var3, 6, "RequestAsync");
         Pointer var5 = dev.purxiy.features.mount.MountRoInitialize.awaitObject(var4, 5000L, "RequestAsync");
         if (var5 == null) {
            throw new MountRoInitialize.Inner_d("RequestAsync returned null", -2147467259);
         }

         this.q = var5;
      } finally {
         dev.purxiy.features.mount.MountRoInitialize.release(var3);
      }
   }

   void close() {
      long var1 = 55349369078629L;
      long var3 = var1 ^ 135695560362093L;
      this.s(var3);
      dev.purxiy.features.mount.MountRoInitialize.release(this.q);
      this.q = null;
   }

   private void s(long var1) {
      dev.purxiy.features.mount.MountRoInitialize.release(this.v);
      this.v = null;
      this.o = "";
      this.C = this.i = this.c = "";
      this.z = b(10756, 1745842917613758278L ^ var1);
      this.y = 0;
      this.J = false;
   }

   @Nullable
   MountISO885916 poll(boolean var1, boolean var2) throws MountRoInitialize.Inner_d {
      long var3 = 8740359266511L;
      long var10001 = var3 ^ 74261450767733L;
      int var5 = (int)((var3 ^ 74261450767733L) >>> 48);
      int var6 = (int)((var3 ^ 74261450767733L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var3 ^ 482439869320L;
      long var10 = var3 ^ 85824427328327L;
      Pointer var12 = this.q;
      if (var12 == null) {
         return null;
      } else {
         long var13 = System.nanoTime();
         if (var1 != this.X) {
            this.X = var1;
            this.n = 0L;
         }

         if (this.v == null || var2 || var13 - this.n > 1000000000L) {
            this.n = var13;
            this.C(var12, var8);
         }

         Pointer var15 = this.v;
         if (var15 == null) {
            return null;
         } else {
            Pointer var16 = dev.purxiy.features.mount.MountRoInitialize.getRequired(var15, 8, a(-100792830 + -21614, -100792830 + -24827, (int)var3));

            long var17;
            long var19;
            long var21;
            long var23;
            try {
               var17 = dev.purxiy.features.mount.MountRoInitialize.getLong(var16, 6, a(-100792830 + -21618, -100792830 + -26080, (int)var3));
               var19 = dev.purxiy.features.mount.MountRoInitialize.getLong(var16, 7, a(-100792830 + -21611, 100792830 + 12194, (int)var3));
               var21 = dev.purxiy.features.mount.MountRoInitialize.getLong(var16, 10, a(-100792830 + -21620, -100792830 + -12693, (int)var3));
               var23 = dev.purxiy.features.mount.MountRoInitialize.getLong(var16, 11, a(-100792830 + -21573, 100792830 + 28765, (int)var3));
            } finally {
               dev.purxiy.features.mount.MountRoInitialize.release(var16);
            }

            long var25 = dev.purxiy.features.mount.MountRoInitialize.preciseFileTime();
            long var27 = System.nanoTime();
            Pointer var29 = dev.purxiy.features.mount.MountRoInitialize.getRequired(var15, 9, a(-100792830 + -21606, 100792830 + 31059, (int)var3));

            MountISO885916.n var30;
            int var31;
            int var32;
            try {
               var30 = MountISO885916.n.of(dev.purxiy.features.mount.MountRoInitialize.getInt(var29, 7, a(-100792830 + -21621, 100792830 + 18087, (int)var3)));
               var31 = dev.purxiy.features.mount.MountRoInitialize.getReferenceInt(var29, 9, a(-100792830 + -21625, 100792830 + 21695, (int)var3), -1);
               var32 = dev.purxiy.features.mount.MountRoInitialize.getReferenceBoolean(var29, 11, a(-100792830 + -21576, 100792830 + 8906, (int)var3));
               if (var2 || var13 - this.t > 500000000L) {
                  this.t = var13;
                  this.y = C(var10, var29);
               }
            } finally {
               dev.purxiy.features.mount.MountRoInitialize.release(var29);
            }

            long var33 = var19 - var17;
            long var35 = (var21 - var17) / 10000L;
            if (var30 == MountISO885916.n.w && var23 > 0L) {
               long var37 = var25 - var23;
               if (var37 > 0L && var37 < 36000000000L) {
                  var35 += var37 / 10000L;
               }
            }

            boolean var46 = var33 != this.z || var30 != this.d || this.r > 3000L && var35 < 1500L;
            this.z = var33;
            this.d = var30;
            this.r = var35;
            if (var2 || var46 || this.J || var13 - this.E > 250000000L) {
               this.E = var13;
               this.k(var15, (short)var5, (char)var6, var7);
            }

            long var38 = Math.max(0L, var33 / 10000L);
            return new MountISO885916(this.o, this.T, this.C, this.i, this.c, var38, Math.max(0L, var35), var27, var30, var32, MountISO885916.Inner_q.of(var31), this.y);
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void C(Pointer var1, long var2) throws MountRoInitialize.Inner_d {
      byte var33 = 0;
      String var34 = null;
      MountRequestAsync var35 = null;
      byte var38 = 0;
      long var4;
      byte var10;
      Pointer var11;
      String var12;
      Pointer var30;
      byte var10001;
      label330: {
         label329: {
            var4 = var2 ^ 86579150166095L;
            long var6 = var2 ^ 86492887762461L;
            long var8 = var2 ^ 2878183116592L;
            var11 = null;
            var10 = 0;
            var12 = "";
            if (!this.X) {
               label326: {
                  label325: {
                     label334: {
                        var11 = dev.purxiy.features.mount.MountRoInitialize.getObject(
                           var1, a(25589, 6982715179793333346L ^ var2), a(-1437182550 + -((char)-11364), -1437182550 + -((char)-31288), (int)var2)
                        );
                        var30 = var11;
                        if (var10 == 0) {
                           if (var11 != null) {
                              var30 = var11;
                              if (var10 != 0) {
                                 break label325;
                              }

                              if (t(var8, var11)) {
                                 break label334;
                              }
                           }

                           var30 = var1;
                           var10001 = var10;
                           if (var2 < 1L) {
                              break label326;
                           }

                           if (var10 != 0) {
                              break label325;
                           }

                           var30 = L(var1, var6);
                        }

                        Pointer var13 = var30;
                        if (var2 >= 0L) {
                           if (var13 == null) {
                              break label334;
                           }

                           dev.purxiy.features.mount.MountRoInitialize.release(var11);
                        }

                        var11 = var13;
                     }

                     var30 = var11;
                  }

                  var10001 = var10;
               }

               if (var2 < 1L) {
                  break label330;
               }

               if (var10001 != 0) {
                  break label329;
               }

               if (var30 != null) {
                  var12 = dev.purxiy.features.mount.MountRoInitialize.getString(
                     var11, a(25589, 6982715179793333346L ^ var2), a(-1437182550 + -((char)-11398), 1437182550 + (char)-23187, (int)var2)
                  );
               }
            }

            var30 = var11;
         }

         var10001 = var10;
      }

      if (var2 >= 0L) {
         if (var10001 == 0) {
            label294:
            if (var30 == null) {
               Pointer var23 = dev.purxiy.features.mount.MountRoInitialize.getRequired(
                  var1, a(28647, 6166385678255665260L ^ var2), a(-1437182550 + -((char)-11375), 1437182550 + 26508, (int)var2)
               );
               boolean var21 = false /* VF: Semaphore variable */;

               label338: {
                  try {
                     var21 = true;
                     int var14 = dev.purxiy.features.mount.MountRoInitialize.getInt(
                        var23, a(28647, 6166385678255665260L ^ var2), a(-1437182550 + -((char)-11369), -1437182550 + -((char)-10870), (int)var2)
                     );
                     int var15 = 0;

                     while (true) {
                        if (var15 >= var14) {
                           var21 = false;
                           break;
                        }

                        var30 = var11;
                        var10001 = var10;
                        if (var2 >= 1L) {
                           if (var10 != 0) {
                              var21 = false;
                              break label338;
                           }

                           var10001 = var10;
                        }

                        if (var10001 != 0) {
                           var21 = false;
                           break label338;
                        }

                        if (var11 != null) {
                           var21 = false;
                           break;
                        }

                        label282: {
                           label340: {
                              PointerByReference var16 = new PointerByReference();
                              dev.purxiy.features.mount.MountRoInitialize.check(
                                 dev.purxiy.features.mount.MountRoInitialize.call(var23, a(25589, 6982715179793333346L ^ var2), var15, var16),
                                 a(-1437182550 + -((char)-11365), 1437182550 + (char)-20815, (int)var2)
                              );
                              Pointer var17 = var16.getValue();
                              var30 = var17;
                              var10001 = var10;
                              if (var2 >= 0L) {
                                 if (var10 == 0) {
                                    if (var17 == null) {
                                       var33 = var10;
                                       if (var2 <= 1L) {
                                          break label282;
                                       }

                                       if (var10 == 0) {
                                          break label340;
                                       }
                                    }

                                    var30 = var17;
                                 }

                                 var10001 = (byte)(a(25589, 6982715179793333346L ^ var2));
                              }

                              label341: {
                                 String var18 = dev.purxiy.features.mount.MountRoInitialize.getString(
                                    var30, var10001, a(-1437182550 + -((char)-11398), 1437182550 + (char)-23187, (int)var2)
                                 );
                                 var33 = var10;
                                 if (var2 >= 0L) {
                                    if (var10 == 0) {
                                       label266: {
                                          if (this.X) {
                                             var34 = var18;
                                             if (var10 != 0) {
                                                break label266;
                                             }

                                             if (!isSpotify(var18)) {
                                                break label341;
                                             }
                                          }

                                          var11 = var17;
                                          var34 = var18;
                                       }

                                       var12 = var34;
                                    }

                                    var33 = var10;
                                 }

                                 if (var2 <= 1L) {
                                    break label282;
                                 }

                                 if (var33 == 0) {
                                    break label340;
                                 }
                              }

                              dev.purxiy.features.mount.MountRoInitialize.release(var17);
                           }

                           var15++;
                           var33 = var10;
                        }

                        if (var33 != 0) {
                           var21 = false;
                           break;
                        }
                     }
                  } finally {
                     if (var21) {
                        dev.purxiy.features.mount.MountRoInitialize.release(var23);
                     }
                  }

                  if (var2 < 0L) {
                     break label294;
                  }

                  var30 = var23;
               }

               dev.purxiy.features.mount.MountRoInitialize.release(var30);
            }

            var30 = var11;
         }

         var10001 = var10;
      }

      label343: {
         if (var10001 == 0) {
            label231: {
               label230: {
                  if (var30 != null) {
                     var35 = this;
                     var38 = var10;
                     if (var2 < 0L) {
                        break label231;
                     }

                     if (var10 != 0) {
                        break label230;
                     }

                     if (this.v != null && var12.equals(this.o)) {
                        dev.purxiy.features.mount.MountRoInitialize.release(this.v);
                        this.v = var11;
                        return;
                     }
                  }

                  this.s(var4);
                  this.v = var11;
                  var35 = this;
               }

               var38 = var10;
            }

            if (var38 != 0) {
               break label343;
            }

            var35.o = var12;
            var30 = var11;
         }

         if (var30 == null) {
            return;
         }

         this.E = 0L;
         var35 = this;
      }

      var35.t = 0L;
   }

   static boolean isSpotify(String var0) {
      String var10000 = var0.toLowerCase(Locale.ROOT);
      return var10000.contains("spotify");
   }

   private static boolean t(long var0, Pointer var2) {
      boolean var3 = false;

      try {
         Pointer var4 = dev.purxiy.features.mount.MountRoInitialize.getRequired(
            var2, a(22942, 2172518597538482467L ^ var0), a(-1958710080 - -6254, 1958710080 - 9034, (int)var0)
         );

         boolean var5;
         try {
            var5 = MountISO885916.n.of(dev.purxiy.features.mount.MountRoInitialize.getInt(var4, a(28647, 6166383933977608028L ^ var0), a(-1958710080 - -6259, 1958710080 - 4494, (int)var0)))
               == MountISO885916.n.w;
         } finally {
            dev.purxiy.features.mount.MountRoInitialize.release(var4);
         }

         return var5;
      } catch (MountRoInitialize.Inner_d var10) {
         return false;
      }
   }

   @Nullable
   private static Pointer L(Pointer param0, long param1) throws MountRoInitialize.Inner_d {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 1
      // 001: dup2
      // 002: ldc2_w 83786503866669
      // 005: lxor
      // 006: lstore 3
      // 007: pop2
      // 008: bipush 0
      // 009: aload 0
      // 00a: sipush 18173
      // 00d: ldc2_w 9068686669069016943
      // 010: lload 1
      // 011: lxor
      // 012: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 015: ldc_w -1685298060
      // 018: sipush -8258
      // 01b: iadd
      // 01c: ldc_w -1685298060
      // 01f: sipush -4024
      // 022: isub
      // 023: lload 1
      // 024: l2i
      // 025: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 028: invokestatic dev/purxiy/features/mount/z.getRequired (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 02b: astore 6
      // 02d: aconst_null
      // 02e: astore 7
      // 030: istore 5
      // 032: bipush 0
      // 033: istore 8
      // 035: bipush 0
      // 036: istore 9
      // 038: aload 6
      // 03a: sipush 28647
      // 03d: ldc2_w 6166318151994046065
      // 040: lload 1
      // 041: lxor
      // 042: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 045: ldc_w -1685298060
      // 048: sipush -8282
      // 04b: iadd
      // 04c: ldc_w 1685298060
      // 04f: sipush 1399
      // 052: iadd
      // 053: lload 1
      // 054: l2i
      // 055: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 058: invokestatic dev/purxiy/features/mount/z.getInt (Lcom/sun/jna/Pointer;ILjava/lang/String;)I
      // 05b: istore 10
      // 05d: bipush 0
      // 05e: istore 11
      // 060: iload 11
      // 062: iload 10
      // 064: if_icmpge 186
      // 067: iload 8
      // 069: iload 5
      // 06b: lload 1
      // 06c: lconst_1
      // 06d: lcmp
      // 06e: iflt 076
      // 071: ifne 1a1
      // 074: iload 5
      // 076: lload 1
      // 077: lconst_0
      // 078: lcmp
      // 079: iflt 080
      // 07c: ifne 1a1
      // 07f: bipush 3
      // 080: if_icmpge 186
      // 083: new com/sun/jna/ptr/PointerByReference
      // 086: dup
      // 087: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 08a: astore 12
      // 08c: aload 6
      // 08e: sipush 25589
      // 091: ldc2_w 6982788203620530815
      // 094: lload 1
      // 095: lxor
      // 096: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 099: bipush 2
      // 09a: anewarray 4
      // 09d: dup
      // 09e: bipush 0
      // 09f: iload 11
      // 0a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a4: aastore
      // 0a5: dup
      // 0a6: bipush 1
      // 0a7: aload 12
      // 0a9: aastore
      // 0aa: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0ad: ldc_w -1685298060
      // 0b0: sipush -8298
      // 0b3: iadd
      // 0b4: ldc_w -1685298060
      // 0b7: sipush -16024
      // 0ba: iadd
      // 0bb: lload 1
      // 0bc: l2i
      // 0bd: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 0c0: invokestatic dev/purxiy/features/mount/z.check (ILjava/lang/String;)V
      // 0c3: aload 12
      // 0c5: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 0c8: astore 13
      // 0ca: aload 13
      // 0cc: ifnonnull 0da
      // 0cf: iload 5
      // 0d1: lload 1
      // 0d2: lconst_1
      // 0d3: lcmp
      // 0d4: iflt 183
      // 0d7: ifeq 17e
      // 0da: bipush 0
      // 0db: istore 14
      // 0dd: aload 13
      // 0df: sipush 25589
      // 0e2: ldc2_w 6982788203620530815
      // 0e5: lload 1
      // 0e6: lxor
      // 0e7: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 0ea: ldc_w -1685298060
      // 0ed: sipush -8257
      // 0f0: iadd
      // 0f1: ldc_w 1685298060
      // 0f4: sipush 8486
      // 0f7: iadd
      // 0f8: lload 1
      // 0f9: l2i
      // 0fa: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 0fd: invokestatic dev/purxiy/features/mount/z.getString (Lcom/sun/jna/Pointer;ILjava/lang/String;)Ljava/lang/String;
      // 100: invokestatic dev/purxiy/features/mount/w.isSpotify (Ljava/lang/String;)Z
      // 103: istore 15
      // 105: lload 3
      // 106: aload 13
      // 108: invokestatic dev/purxiy/features/mount/w.t (JLcom/sun/jna/Pointer;)Z
      // 10b: istore 16
      // 10d: iload 16
      // 10f: iload 5
      // 111: lload 1
      // 112: lconst_0
      // 113: lcmp
      // 114: ifle 133
      // 117: ifne 131
      // 11a: ifeq 12f
      // 11d: iload 15
      // 11f: iload 5
      // 121: ifne 12c
      // 124: ifeq 12b
      // 127: bipush 3
      // 128: goto 13e
      // 12b: bipush 2
      // 12c: goto 13e
      // 12f: iload 15
      // 131: iload 5
      // 133: ifne 13a
      // 136: ifeq 13d
      // 139: bipush 1
      // 13a: goto 13e
      // 13d: bipush 0
      // 13e: istore 17
      // 140: iload 17
      // 142: iload 5
      // 144: lload 1
      // 145: lconst_1
      // 146: lcmp
      // 147: ifle 14f
      // 14a: ifne 164
      // 14d: iload 8
      // 14f: if_icmple 162
      // 152: aload 7
      // 154: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 157: aload 13
      // 159: astore 7
      // 15b: iload 17
      // 15d: istore 8
      // 15f: bipush 1
      // 160: istore 14
      // 162: iload 14
      // 164: ifne 17e
      // 167: aload 13
      // 169: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 16c: goto 17e
      // 16f: astore 18
      // 171: iload 14
      // 173: ifne 17b
      // 176: aload 13
      // 178: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 17b: aload 18
      // 17d: athrow
      // 17e: iinc 11 1
      // 181: iload 5
      // 183: ifeq 060
      // 186: bipush 1
      // 187: lload 1
      // 188: lconst_1
      // 189: lcmp
      // 18a: ifle 069
      // 18d: istore 9
      // 18f: lload 1
      // 190: lconst_0
      // 191: lcmp
      // 192: iflt 19f
      // 195: aload 6
      // 197: iload 5
      // 199: ifne 1cd
      // 19c: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 19f: iload 9
      // 1a1: ifne 1cb
      // 1a4: aload 7
      // 1a6: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 1a9: goto 1cb
      // 1ac: astore 19
      // 1ae: lload 1
      // 1af: lconst_1
      // 1b0: lcmp
      // 1b1: ifle 1be
      // 1b4: aload 6
      // 1b6: iload 5
      // 1b8: ifne 1c5
      // 1bb: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 1be: iload 9
      // 1c0: ifne 1c8
      // 1c3: aload 7
      // 1c5: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 1c8: aload 19
      // 1ca: athrow
      // 1cb: aload 7
      // 1cd: areturn
      return null;
   }

   private static int C(long var0, Pointer var2) throws MountRoInitialize.Inner_d {
      Pointer var4 = dev.purxiy.features.mount.MountRoInitialize.getObject(
         var2, a(25589, 6982787289527487661L ^ var0), a(2004715650 - (char)-10827, -2004715650 - -((char)-23483), (int)var0)
      );
      boolean var3 = false;
      if (var4 == null) {
         return 0;
      } else {
         int var6;
         try {
            int var5 = 0;
            int var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(25589, 6982787289527487661L ^ var0), a(2004715650 - (char)-10851, 2004715650 - (char)-28469, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 1 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(28647, 6166317826980511907L ^ var0), a(2004715650 - (char)-10859, -2004715650 - -((char)-941), (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 2 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(3967, 5562591135860842540L ^ var0), a(2004715650 - (char)-10854, -2004715650 - -((char)-9159), (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 4 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(7749, 3406420248712212756L ^ var0), a(2004715650 - (char)-10853, 2004584580 + (char)-1851, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(6199, 5022421229095876456L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(30334, 3656755701888915754L ^ var0), a(2004715650 - (char)-10856, -2004584580 + -((char)-485), (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(20497, 5403169930658365249L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(21936, 6340655715557260023L ^ var0), a(2004715650 - (char)-10858, -2004715650 - -((char)-17858), (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(19982, 8902956666314957136L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(4023, 4524859686190145777L ^ var0), a(2004715650 - (char)-10818, 2004715650 - (char)-27395, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(573, 1163727043700059489L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.mount.MountRoInitialize.getBoolean(
               var4, a(25057, 8787630031653932708L ^ var0), a(2004715650 - (char)-10817, 2004715650 - (char)-24231, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(28848, 814242272052617189L ^ var0) : 0;
            }

            var5 |= var10001;
            var6 = var5;
         } finally {
            dev.purxiy.features.mount.MountRoInitialize.release(var4);
         }

         return var6;
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void k(Pointer var1, short var2, char var3, int var4) throws MountRoInitialize.Inner_d {
      boolean var25 = false;
      int var27 = 0;
      MountRequestAsync var28 = null;
      Pointer var11;
      Throwable var23;
      label308: {
         long var5 = (long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32;
         long var7 = var5 ^ 90894292990821L;
         Pointer var10 = dev.purxiy.features.mount.MountRoInitialize.getRequired(
            var1, a(28647, 6166312861316464273L ^ var5), a(-1365749400 - -((char)-17560), 1365749400 - (char)-16903, (int)var5)
         );
         var11 = dev.purxiy.features.mount.MountRoInitialize.awaitObject(
            var10, b(12638, 5619229598102448811L ^ var5), a(-1365749400 - -((char)-17554), 1365749400 - (char)-6253, (int)var5)
         );
         byte var9 = 0;
         Pointer var10000 = var11;
         if (var9 == 0) {
            if (var11 == null) {
               return;
            }

            try {
               var10000 = var11;
            } catch (Throwable var22) {
               var23 = var22;
               boolean var10001 = false;
               break label308;
            }
         }

         try {
            String var12 = dev.purxiy.features.mount.MountRoInitialize.getString(
               var10000, a(25589, 6982784560765579935L ^ var5), a(-1365749400 - -((char)-17528), 1365749400 - (char)-9840, (int)var5)
            );
            String var13 = dev.purxiy.features.mount.MountRoInitialize.getString(
               var11, a(5827, 2219095290187106216L ^ var5), a(-1365749400 - -((char)-17536), 1365749400 - (char)-13447, (int)var5)
            );
            String var14 = dev.purxiy.features.mount.MountRoInitialize.getString(
               var11, a(17293, 7174334405971317485L ^ var5), a(-1365749400 - -((char)-17524), 1365749400 - (char)-4818, (int)var5)
            );
            String var24 = var13;
            int var30 = var9;
            if (var3 > 0) {
               if (var9 == 0) {
                  if (var13.isEmpty()) {
                     var13 = dev.purxiy.features.mount.MountRoInitialize.getString(
                        var11, a(13585, 3141920824169817204L ^ var5), a(-1365749400 - -((char)-17556), -1365618330 + -((char)-7750), (int)var5)
                     );
                  }

                  var24 = var12;
               }

               var30 = var9;
            }

            label249: {
               label298: {
                  label299: {
                     if (var2 >= 0) {
                        if (var30 == 0) {
                           if (!var24.equals(this.C)) {
                              break label299;
                           }

                           var24 = var13;
                        }

                        var30 = var9;
                     }

                     if (var30 == 0) {
                        if (!var24.equals(this.i)) {
                           break label299;
                        }

                        var24 = var14;
                     }

                     var25 = var24.equals(this.c);
                     if (var9 != 0) {
                        break label249;
                     }

                     if (var25) {
                        break label298;
                     }
                  }

                  this.C = var12;
                  this.i = var13;
                  this.c = var14;
                  this.T++;
                  this.G = null;
                  boolean var31 = var12.isEmpty();
                  if (var9 == 0) {
                     var31 = !var31;
                  }

                  this.J = var31;
                  this.L = 0;
               }

               var25 = this.J;
            }

            label281:
            if (var25) {
               label300: {
                  label277: {
                     label301: {
                        label302: {
                           byte[] var15 = p(var11, var7);
                           byte[] var26 = var15;
                           if (var9 == 0) {
                              if (var15 == null) {
                                 break label302;
                              }

                              var26 = var15;
                           }

                           var27 = var26.length;
                           var30 = var9;
                           if (var2 < 0) {
                              break label277;
                           }

                           if (var9 != 0) {
                              break label301;
                           }

                           if (var27 > 0) {
                              this.G = var15;
                              if (var3 < 0) {
                                 return;
                              }

                              this.J = false;
                              if (var9 == 0) {
                                 break label281;
                              }
                           }
                        }

                        var28 = this;
                        var30 = this.L;
                        if (var3 > 0) {
                           if (var9 != 0) {
                              break label300;
                           }

                           var30 = this.L + 1;
                        }

                        var27 = this.L = var30;
                     }

                     var30 = a(12205, 4809384705701412574L ^ var5);
                  }

                  if (var27 <= var30) {
                     break label281;
                  }

                  var28 = this;
                  var30 = 0;
               }

               var28.J = ((var30) != 0);
            }
         } catch (Throwable var21) {
            var23 = var21;
            boolean var29 = false;
            break label308;
         }

         dev.purxiy.features.mount.MountRoInitialize.release(var11);
         return;
      }

      Throwable var16 = var23;
      dev.purxiy.features.mount.MountRoInitialize.release(var11);
      if (var16 instanceof RuntimeException) throw (RuntimeException) var16;
      if (var16 instanceof Error) throw (Error) var16;
      throw new RuntimeException(var16);
   }

   @Nullable
   private static byte[] p(Pointer param0, long param1) throws MountRoInitialize.Inner_d {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: aload 0
      // 002: sipush 11964
      // 005: ldc2_w 4648700612779590838
      // 008: lload 1
      // 009: lxor
      // 00a: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 00d: ldc_w 1418963820
      // 010: sipush -3144
      // 013: i2c
      // 014: isub
      // 015: ldc_w 1418963820
      // 018: sipush -4004
      // 01b: i2c
      // 01c: isub
      // 01d: lload 1
      // 01e: l2i
      // 01f: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 022: invokestatic dev/purxiy/features/mount/z.getObject (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 025: astore 4
      // 027: istore 3
      // 028: aload 4
      // 02a: iload 3
      // 02b: ifne 059
      // 02e: ifnonnull 033
      // 031: aconst_null
      // 032: areturn
      // 033: aload 4
      // 035: sipush 6987
      // 038: ldc2_w 5585005531450896714
      // 03b: lload 1
      // 03c: lxor
      // 03d: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 040: ldc_w 1418963820
      // 043: sipush -3110
      // 046: i2c
      // 047: isub
      // 048: ldc_w -1418963820
      // 04b: sipush -10483
      // 04e: i2c
      // 04f: ineg
      // 050: isub
      // 051: lload 1
      // 052: l2i
      // 053: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 056: invokestatic dev/purxiy/features/mount/z.getRequired (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 059: astore 5
      // 05b: aload 5
      // 05d: sipush 9507
      // 060: ldc2_w 779330823879083445
      // 063: lload 1
      // 064: lxor
      // 065: invokestatic dev/purxiy/features/mount/w.b (IJ)J
      // 068: ldc_w 1418963820
      // 06b: sipush -3102
      // 06e: i2c
      // 06f: isub
      // 070: ldc_w 1418832750
      // 073: sipush -1841
      // 076: i2c
      // 077: iadd
      // 078: lload 1
      // 079: l2i
      // 07a: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 07d: invokestatic dev/purxiy/features/mount/z.awaitObject (Lcom/sun/jna/Pointer;JLjava/lang/String;)Lcom/sun/jna/Pointer;
      // 080: astore 6
      // 082: aload 6
      // 084: iload 3
      // 085: ifne 09b
      // 088: ifnonnull 096
      // 08b: aconst_null
      // 08c: astore 7
      // 08e: aload 4
      // 090: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 093: aload 7
      // 095: areturn
      // 096: aload 6
      // 098: invokestatic dev/purxiy/features/mount/z.streamOver (Lcom/sun/jna/Pointer;)Lcom/sun/jna/Pointer;
      // 09b: astore 7
      // 09d: new java/io/ByteArrayOutputStream
      // 0a0: dup
      // 0a1: sipush 15448
      // 0a4: ldc2_w 9193321500018890325
      // 0a7: lload 1
      // 0a8: lxor
      // 0a9: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 0ac: invokespecial java/io/ByteArrayOutputStream.<init> (I)V
      // 0af: astore 8
      // 0b1: new com/sun/jna/Memory
      // 0b4: dup
      // 0b5: sipush 808
      // 0b8: ldc2_w 8738889630359511994
      // 0bb: lload 1
      // 0bc: lxor
      // 0bd: invokestatic dev/purxiy/features/mount/w.b (IJ)J
      // 0c0: invokespecial com/sun/jna/Memory.<init> (J)V
      // 0c3: astore 9
      // 0c5: new com/sun/jna/ptr/IntByReference
      // 0c8: dup
      // 0c9: invokespecial com/sun/jna/ptr/IntByReference.<init> ()V
      // 0cc: astore 10
      // 0ce: aload 8
      // 0d0: invokevirtual java/io/ByteArrayOutputStream.size ()I
      // 0d3: sipush 4069
      // 0d6: ldc2_w 6157004489028462065
      // 0d9: lload 1
      // 0da: lxor
      // 0db: invokestatic dev/purxiy/features/mount/w.a (IJ)I
      // 0de: if_icmpge 166
      // 0e1: aload 7
      // 0e3: bipush 3
      // 0e4: bipush 3
      // 0e5: anewarray 4
      // 0e8: dup
      // 0e9: bipush 0
      // 0ea: aload 9
      // 0ec: aastore
      // 0ed: dup
      // 0ee: bipush 1
      // 0ef: aload 9
      // 0f1: invokevirtual com/sun/jna/Memory.size ()J
      // 0f4: l2i
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: aastore
      // 0f9: dup
      // 0fa: bipush 2
      // 0fb: aload 10
      // 0fd: aastore
      // 0fe: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 101: istore 11
      // 103: iload 11
      // 105: ldc_w 1418963820
      // 108: sipush -3135
      // 10b: i2c
      // 10c: isub
      // 10d: ldc_w 1418963820
      // 110: sipush -4666
      // 113: i2c
      // 114: isub
      // 115: lload 1
      // 116: l2i
      // 117: invokestatic dev/purxiy/features/mount/w.a (III)Ljava/lang/String;
      // 11a: invokestatic dev/purxiy/features/mount/z.check (ILjava/lang/String;)V
      // 11d: aload 10
      // 11f: invokevirtual com/sun/jna/ptr/IntByReference.getValue ()I
      // 122: istore 12
      // 124: iload 12
      // 126: iload 3
      // 127: lload 1
      // 128: lconst_1
      // 129: lcmp
      // 12a: ifle 146
      // 12d: ifne 145
      // 130: ifle 143
      // 133: aload 8
      // 135: aload 9
      // 137: lconst_0
      // 138: iload 12
      // 13a: invokevirtual com/sun/jna/Memory.getByteArray (JI)[B
      // 13d: bipush 0
      // 13e: iload 12
      // 140: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 143: iload 11
      // 145: iload 3
      // 146: lload 1
      // 147: lconst_1
      // 148: lcmp
      // 149: iflt 150
      // 14c: ifne 155
      // 14f: bipush 1
      // 150: if_icmpeq 166
      // 153: iload 12
      // 155: ifgt 162
      // 158: iload 3
      // 159: lload 1
      // 15a: lconst_0
      // 15b: lcmp
      // 15c: iflt 163
      // 15f: ifeq 166
      // 162: iload 3
      // 163: ifeq 0ce
      // 166: aload 8
      // 168: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 16b: astore 11
      // 16d: aload 7
      // 16f: lload 1
      // 170: lconst_1
      // 171: lcmp
      // 172: iflt 0e3
      // 175: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 178: aload 6
      // 17a: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 17d: aload 4
      // 17f: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 182: aload 11
      // 184: areturn
      // 185: astore 13
      // 187: aload 7
      // 189: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 18c: aload 13
      // 18e: athrow
      // 18f: astore 14
      // 191: aload 6
      // 193: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 196: aload 14
      // 198: athrow
      // 199: astore 15
      // 19b: aload 4
      // 19d: invokestatic dev/purxiy/features/mount/z.release (Lcom/sun/jna/Pointer;)V
      // 1a0: aload 15
      // 1a2: athrow
      return null;
   }

   boolean send(MountHelper_C param1) throws MountRoInitialize.Inner_d {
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
      // 000: ldc2_w 46059634188780
      // 003: lstore 2
      // 004: aload 0
      // 005: getfield dev/purxiy/features/mount/w.v Lcom/sun/jna/Pointer;
      // 008: astore 4
      // 00a: aload 4
      // 00c: ifnonnull 011
      // 00f: bipush 0
      // 010: ireturn
      // 011: new com/sun/jna/ptr/PointerByReference
      // 014: dup
      // 015: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 018: astore 5
      // 01a: aload 1
      // 01b: dup
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: astore 8
      // 022: bipush 0
      // 023: istore 9
      // 025: aload 8
      // 027: bipush 0
      // 028: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ dev/purxiy/features/mount/c$n, dev/purxiy/features/mount/c$q, dev/purxiy/features/mount/c$j, dev/purxiy/features/mount/c$h, dev/purxiy/features/mount/c$o, dev/purxiy/features/mount/c$y, dev/purxiy/features/mount/c$v, dev/purxiy/features/mount/c$b ]
      // 02d: tableswitch 521 0 7 47 100 154 206 258 310 381 455
      // 05c: aload 8
      // 05e: checkcast dev/purxiy/features/mount/c$n
      // 061: astore 10
      // 063: ldc_w -404875230
      // 066: sipush -26504
      // 069: iadd
      // 06a: ldc_w 404875230
      // 06d: sipush -28486
      // 070: i2c
      // 071: iadd
      // 072: lload 2
      // 073: l2i
      // 074: pop
      // 075: pop
      // 076: pop
      // 077: ldc_w "TryPlayAsync"
      // 07a: astore 6
      // 07c: aload 4
      // 07e: bipush 10
      // 080: bipush 1
      // 081: anewarray 4
      // 084: dup
      // 085: bipush 0
      // 086: aload 5
      // 088: aastore
      // 089: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 08c: istore 7
      // 08e: goto 238
      // 091: aload 8
      // 093: checkcast dev/purxiy/features/mount/c$q
      // 096: astore 11
      // 098: ldc_w -404875230
      // 09b: sipush -26469
      // 09e: iadd
      // 09f: ldc_w -404875230
      // 0a2: sipush -30231
      // 0a5: i2c
      // 0a6: ineg
      // 0a7: iadd
      // 0a8: lload 2
      // 0a9: l2i
      // 0aa: pop
      // 0ab: pop
      // 0ac: pop
      // 0ad: ldc_w "TryPauseAsync"
      // 0b0: astore 6
      // 0b2: aload 4
      // 0b4: bipush 11
      // 0b6: bipush 1
      // 0b7: anewarray 4
      // 0ba: dup
      // 0bb: bipush 0
      // 0bc: aload 5
      // 0be: aastore
      // 0bf: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0c2: istore 7
      // 0c4: goto 238
      // 0c7: aload 8
      // 0c9: checkcast dev/purxiy/features/mount/c$j
      // 0cc: astore 12
      // 0ce: ldc_w -404875230
      // 0d1: sipush -26481
      // 0d4: iadd
      // 0d5: ldc_w -404875230
      // 0d8: sipush -24768
      // 0db: iadd
      // 0dc: lload 2
      // 0dd: l2i
      // 0de: pop
      // 0df: pop
      // 0e0: pop
      // 0e1: ldc_w "TryTogglePlayPauseAsync"
      // 0e4: astore 6
      // 0e6: aload 4
      // 0e8: bipush 20
      // 0ea: bipush 1
      // 0eb: anewarray 4
      // 0ee: dup
      // 0ef: bipush 0
      // 0f0: aload 5
      // 0f2: aastore
      // 0f3: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0f6: istore 7
      // 0f8: goto 238
      // 0fb: aload 8
      // 0fd: checkcast dev/purxiy/features/mount/c$h
      // 100: astore 13
      // 102: ldc_w -404875230
      // 105: sipush -26482
      // 108: iadd
      // 109: ldc_w -404875230
      // 10c: sipush -19606
      // 10f: iadd
      // 110: lload 2
      // 111: l2i
      // 112: pop
      // 113: pop
      // 114: pop
      // 115: ldc_w "TrySkipNextAsync"
      // 118: astore 6
      // 11a: aload 4
      // 11c: bipush 16
      // 11e: bipush 1
      // 11f: anewarray 4
      // 122: dup
      // 123: bipush 0
      // 124: aload 5
      // 126: aastore
      // 127: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 12a: istore 7
      // 12c: goto 238
      // 12f: aload 8
      // 131: checkcast dev/purxiy/features/mount/c$o
      // 134: astore 14
      // 136: ldc_w -404875230
      // 139: sipush -26519
      // 13c: iadd
      // 13d: ldc_w 404875230
      // 140: sipush 19246
      // 143: iadd
      // 144: lload 2
      // 145: l2i
      // 146: pop
      // 147: pop
      // 148: pop
      // 149: ldc_w "TrySkipPreviousAsync"
      // 14c: astore 6
      // 14e: aload 4
      // 150: bipush 17
      // 152: bipush 1
      // 153: anewarray 4
      // 156: dup
      // 157: bipush 0
      // 158: aload 5
      // 15a: aastore
      // 15b: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 15e: istore 7
      // 160: goto 238
      // 163: aload 8
      // 165: checkcast dev/purxiy/features/mount/c$y
      // 168: astore 15
      // 16a: ldc_w -404875230
      // 16d: sipush -26499
      // 170: iadd
      // 171: ldc_w -404875230
      // 174: sipush -19306
      // 177: iadd
      // 178: lload 2
      // 179: l2i
      // 17a: pop
      // 17b: pop
      // 17c: pop
      // 17d: ldc_w "TryChangePlaybackPositionAsync"
      // 180: astore 6
      // 182: aload 4
      // 184: bipush 24
      // 186: bipush 2
      // 187: anewarray 4
      // 18a: dup
      // 18b: bipush 0
      // 18c: lconst_0
      // 18d: aload 15
      // 18f: invokevirtual dev/purxiy/features/mount/c$y.positionMs ()J
      // 192: invokestatic java/lang/Math.max (JJ)J
      // 195: ldc2_w 10000
      // 198: lmul
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: aastore
      // 19d: dup
      // 19e: bipush 1
      // 19f: aload 5
      // 1a1: aastore
      // 1a2: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 1a5: istore 7
      // 1a7: goto 238
      // 1aa: aload 8
      // 1ac: checkcast dev/purxiy/features/mount/c$v
      // 1af: astore 16
      // 1b1: ldc_w -404875230
      // 1b4: sipush -26515
      // 1b7: iadd
      // 1b8: ldc_w -404875230
      // 1bb: sipush -32098
      // 1be: i2c
      // 1bf: ineg
      // 1c0: iadd
      // 1c1: lload 2
      // 1c2: l2i
      // 1c3: pop
      // 1c4: pop
      // 1c5: pop
      // 1c6: ldc_w "TryChangeShuffleActiveAsync"
      // 1c9: astore 6
      // 1cb: aload 4
      // 1cd: bipush 23
      // 1cf: bipush 2
      // 1d0: anewarray 4
      // 1d3: dup
      // 1d4: bipush 0
      // 1d5: aload 16
      // 1d7: invokevirtual dev/purxiy/features/mount/c$v.on ()Z
      // 1da: ifeq 1e1
      // 1dd: bipush 1
      // 1de: goto 1e2
      // 1e1: bipush 0
      // 1e2: i2b
      // 1e3: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 1e6: aastore
      // 1e7: dup
      // 1e8: bipush 1
      // 1e9: aload 5
      // 1eb: aastore
      // 1ec: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 1ef: istore 7
      // 1f1: goto 238
      // 1f4: aload 8
      // 1f6: checkcast dev/purxiy/features/mount/c$b
      // 1f9: astore 17
      // 1fb: ldc_w -404875230
      // 1fe: sipush -26476
      // 201: iadd
      // 202: ldc_w 404875230
      // 205: sipush 29660
      // 208: iadd
      // 209: lload 2
      // 20a: l2i
      // 20b: pop
      // 20c: pop
      // 20d: pop
      // 20e: ldc_w "TryChangeAutoRepeatModeAsync"
      // 211: astore 6
      // 213: aload 4
      // 215: bipush 21
      // 217: bipush 2
      // 218: anewarray 4
      // 21b: dup
      // 21c: bipush 0
      // 21d: aload 17
      // 21f: invokevirtual dev/purxiy/features/mount/c$b.mode ()Ldev/purxiy/features/mount/s$q;
      // 222: invokevirtual dev/purxiy/features/mount/s$q.winrt ()I
      // 225: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 228: aastore
      // 229: dup
      // 22a: bipush 1
      // 22b: aload 5
      // 22d: aastore
      // 22e: invokestatic dev/purxiy/features/mount/z.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 231: istore 7
      // 233: goto 238
      // 236: bipush 0
      // 237: ireturn
      // 238: iload 7
      // 23a: aload 6
      // 23c: invokestatic dev/purxiy/features/mount/z.check (ILjava/lang/String;)V
      // 23f: aload 5
      // 241: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 244: astore 8
      // 246: aload 8
      // 248: ifnull 25c
      // 24b: aload 8
      // 24d: ldc2_w 2000
      // 250: aload 6
      // 252: invokestatic dev/purxiy/features/mount/z.awaitBoolean (Lcom/sun/jna/Pointer;JLjava/lang/String;)Z
      // 255: ifeq 25c
      // 258: bipush 1
      // 259: goto 25d
      // 25c: bipush 0
      // 25d: ireturn
      return false;
   }
   static {
      long var19 = 122360603939425L;
      String[] var17 = new String[54];
      int var15 = 0;
      String var14 = "\u001f\u0087zö6p¼X 2¶\u0002\u001fµ\u0007¿\u001a\u0001û\u001aªl\u000eoãRV´´ÉJÍ¿S¨\u001b\u008e\bü¯^±Ëê;V\u000e]«\u0014_|\u0095Ðnî;78\u0097\u009cF\u008f?¦uÉxÚB£BF9\b_õÇ\u007f¼ïK¿?ùäMÎ\u0003\u0089\u0084\u0001^°bÈÚFsìU\\Ü&3R1\u008aûî\u0012²¯$\u0096ÀËû1¯èý¸\u0084/¥\u008fºoB\u008c£\r`cÂdý·\u0087ýÕu\u008a<9\b¯\u0092X\u000b³\u0005ñp\n¹P¸,\u0085C\u000b8á\u001c$/} \u001b\u0005(Ü\bóYu¬ÀÃáooËÝ\u009cdDþíÿÝªôI-O\u0012Ul³6\u000fÑt\u008cD(m\bê¡M\n¹)nZ\r\u0098æT~À@s_Êôû<\u0003\u0005\u0099N\u001dSí\u0019Ý\u0010\u000fÁ\u000bé\\ðn¼ /d\u001c\u001f\u0006òXH\u008f\u0097Ê{\u0096X\u000ej\u009a\u0083[ÕP\u0082\u0001uþ\u0092Õ\u0093&\u0011\u008e¥\u008e\u008c\u008f\u0081J\u0093³K4'\u0085L>Si\f\u0099þÞÑ0Û©Ý\u0014/C\u0001\fó%\u0093ª\u0099´\u009c0²\u0092\u0097¶\rÒ`\u0094\u00047»Þ|þEï:\u0095\ro`ª®\u001fZ\u0088\u001cµ\u009c\u00141þ\u0006Yã²\u009b\u000e\n\u000f¡\u0006kë*\u000fÏ4fOX~*Ûs\u000eK[§cQW\u0012ágâÐVÛV\rTD©VÓ¬VÑ>\u0004e\"Ð\u000b®ÿ\u008a×\u001fùK±³\u00985\t(BÙrÓoû¤ö\u0010\u0000è#À\u0088\u0001uÐ\u001da¬ËU{#ò\u0017í\u0093\u009e¨;å\u0090¡T\u0001\u009dÊbV\u0081M\u008a¥ÜG\u0099a®\u001c`r/\u0083\nsX¾e\u0099¢ÿ©E(h- É]¾Ñ\u0098\u0017\u001b#YC\u0015Sl5¢ä®¯\u0083ý{,Mw\u008eX\u009e\u0083ÜôM»\u0007?^ê\u008e\r+\u0092\u000fºö\bõFÌBL×@n\u009fìç«F\u0000yW½÷a\u001da[&YµëÎ\u0089õðú\u001e\u0083\u0081&>Çµª\u001c\u0005g\u0090\"\u0082í\u008e+\u008eMõ\u0092\u007f$B,ÞÒ\u001b\u0087Ü\u009dô^ì¨Ù\fØÉË÷q[\u0015S\u0097\u0000ü\u009e\u008a²º\u0014Üt¸Sûs\u001b\u0080Ç«\u0000\u0004\u009e£ØFñj\u009c1\u0010\\T<M\u001aãì@ú(JXÁ8\u0089*\u000e±à\u0082Ò®-y\u0007 èwíì*\u0018\fñ5ýLn\u0086\u0000WºæÏ3Ry\u0005E¶Þ\u0013\b¹â6\u001bCéKð\u0086\u001dÉsW2ùÛuÔ\u0092ýv§\u0002ÛÞ \u008a*óç\u0002\r\u009fÄYR\u0005¾\u0080¹4r\u0015Ôn\u001a\u0005òMPBëçÛÝïz\u0019\u0085L\u000biY\u0017Oò<M©|Hé\u000b\u009b\u0002üf\r\u001f\u0001\u0004Ý\u008d9\u0011¸m£p\u009a\rá\u008c¥ä\u0098>Ö\u0014\u0001a!\u001aI\"\n\u008d£#â\u0001t\u0004µEÀ\u008f®¾]Ø/ÍÀËÞí\u001aY\rÚ\u009fï0\u0017×ø8;BôÒR\u001a\u0094\u009a±\u009aÔÁ\f]©\u008f\u000e4·¡@{\u0080`\u0094Ú·)0±ÇÒ\t\u0014\n\u00adûÝ\u0098æ#U\u000bª5\n\u008e\u000fÒIÔó4=\u0014õ\u0098vQ§:¨\u0004¤/+®CCÁ@[>:\u000b\f} \u008cÊz+Å\u00935æg8\u0014\u001f\u008b+3\fvÝ\u008d\n\u001eþ\u0088ù\u0087\u0096Ø±-gi\f\u0012úÒ¦\u0014À4\u0081¼:\\;\u000fXù¼ø\nUî\u0096ºöO\u0012ÆÜ\u0003";
      int var16 = "\u001f\u0087zö6p¼X 2¶\u0002\u001fµ\u0007¿\u001a\u0001û\u001aªl\u000eoãRV´´ÉJÍ¿S¨\u001b\u008e\bü¯^±Ëê;V\u000e]«\u0014_|\u0095Ðnî;78\u0097\u009cF\u008f?¦uÉxÚB£BF9\b_õÇ\u007f¼ïK¿?ùäMÎ\u0003\u0089\u0084\u0001^°bÈÚFsìU\\Ü&3R1\u008aûî\u0012²¯$\u0096ÀËû1¯èý¸\u0084/¥\u008fºoB\u008c£\r`cÂdý·\u0087ýÕu\u008a<9\b¯\u0092X\u000b³\u0005ñp\n¹P¸,\u0085C\u000b8á\u001c$/} \u001b\u0005(Ü\bóYu¬ÀÃáooËÝ\u009cdDþíÿÝªôI-O\u0012Ul³6\u000fÑt\u008cD(m\bê¡M\n¹)nZ\r\u0098æT~À@s_Êôû<\u0003\u0005\u0099N\u001dSí\u0019Ý\u0010\u000fÁ\u000bé\\ðn¼ /d\u001c\u001f\u0006òXH\u008f\u0097Ê{\u0096X\u000ej\u009a\u0083[ÕP\u0082\u0001uþ\u0092Õ\u0093&\u0011\u008e¥\u008e\u008c\u008f\u0081J\u0093³K4'\u0085L>Si\f\u0099þÞÑ0Û©Ý\u0014/C\u0001\fó%\u0093ª\u0099´\u009c0²\u0092\u0097¶\rÒ`\u0094\u00047»Þ|þEï:\u0095\ro`ª®\u001fZ\u0088\u001cµ\u009c\u00141þ\u0006Yã²\u009b\u000e\n\u000f¡\u0006kë*\u000fÏ4fOX~*Ûs\u000eK[§cQW\u0012ágâÐVÛV\rTD©VÓ¬VÑ>\u0004e\"Ð\u000b®ÿ\u008a×\u001fùK±³\u00985\t(BÙrÓoû¤ö\u0010\u0000è#À\u0088\u0001uÐ\u001da¬ËU{#ò\u0017í\u0093\u009e¨;å\u0090¡T\u0001\u009dÊbV\u0081M\u008a¥ÜG\u0099a®\u001c`r/\u0083\nsX¾e\u0099¢ÿ©E(h- É]¾Ñ\u0098\u0017\u001b#YC\u0015Sl5¢ä®¯\u0083ý{,Mw\u008eX\u009e\u0083ÜôM»\u0007?^ê\u008e\r+\u0092\u000fºö\bõFÌBL×@n\u009fìç«F\u0000yW½÷a\u001da[&YµëÎ\u0089õðú\u001e\u0083\u0081&>Çµª\u001c\u0005g\u0090\"\u0082í\u008e+\u008eMõ\u0092\u007f$B,ÞÒ\u001b\u0087Ü\u009dô^ì¨Ù\fØÉË÷q[\u0015S\u0097\u0000ü\u009e\u008a²º\u0014Üt¸Sûs\u001b\u0080Ç«\u0000\u0004\u009e£ØFñj\u009c1\u0010\\T<M\u001aãì@ú(JXÁ8\u0089*\u000e±à\u0082Ò®-y\u0007 èwíì*\u0018\fñ5ýLn\u0086\u0000WºæÏ3Ry\u0005E¶Þ\u0013\b¹â6\u001bCéKð\u0086\u001dÉsW2ùÛuÔ\u0092ýv§\u0002ÛÞ \u008a*óç\u0002\r\u009fÄYR\u0005¾\u0080¹4r\u0015Ôn\u001a\u0005òMPBëçÛÝïz\u0019\u0085L\u000biY\u0017Oò<M©|Hé\u000b\u009b\u0002üf\r\u001f\u0001\u0004Ý\u008d9\u0011¸m£p\u009a\rá\u008c¥ä\u0098>Ö\u0014\u0001a!\u001aI\"\n\u008d£#â\u0001t\u0004µEÀ\u008f®¾]Ø/ÍÀËÞí\u001aY\rÚ\u009fï0\u0017×ø8;BôÒR\u001a\u0094\u009a±\u009aÔÁ\f]©\u008f\u000e4·¡@{\u0080`\u0094Ú·)0±ÇÒ\t\u0014\n\u00adûÝ\u0098æ#U\u000bª5\n\u008e\u000fÒIÔó4=\u0014õ\u0098vQ§:¨\u0004¤/+®CCÁ@[>:\u000b\f} \u008cÊz+Å\u00935æg8\u0014\u001f\u008b+3\fvÝ\u008d\n\u001eþ\u0088ù\u0087\u0096Ø±-gi\f\u0012úÒ¦\u0014À4\u0081¼:\\;\u000fXù¼ø\nUî\u0096ºöO\u0012ÆÜ\u0003"
         .length();
      char var13 = 14;
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var24, var24 + var13);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label83: {
               char[] var32 = var10000.toCharArray();
               int var10003 = var32.length;
               int var18 = 0;
               var50 = var32;
               int _vf_len_1 = var10003;
               char[] var64;
               int var10004;
               if (var10003 <= 1) {
                  var64 = var32;
                  var10004 = var18;
               } else {
                  var50 = var32;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var64 = var32;
                  var10004 = var18;
               }

               while (true) {
                  var64[var10004] = (char)(var64[var10004] ^ switch (var18 % 7) {
                     case 0 -> 30;
                     case 1 -> 14;
                     case 2 -> 71;
                     case 3 -> 115;
                     case 4 -> 57;
                     case 5 -> 39;
                     default -> 53;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var64 = var50;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var64 = var50;
                     var10004 = var18;
                  }
               }
            }

            String var71 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var71;
                  if ((var24 += var13) >= var16) {
                     b = var17;
                     e = new String[54];
                     int var26 = -1280654558;
                     var10001 = -1280667503;
                     int var56 = (int)var19;
                     u = "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager";
                     long[] var10 = new long[24];
                     int var7 = 0;
                     String var8 = "¹$é\r} Î(öFh)Ôæ\u0000ðáò¤Q\u009aû]<\u009f%pÇOn\u0091É\u0084º\u0095e\u0005¯hÓ®ì71\u008e\u001bî\u001c\u0081MâEU\u0080\u0085ò)ÇÖÄÐ8«§0ÔìTÚ°}B{}`\u0080£k\u0088z\u0003ß¨þÍ¯\"ëDJ9ûåé~À»sÏ\u001b[\u0097\u009cÈÔv¿å4æ0\u0007Fw±sÎ°P\u0099®\u009fÛ0¼u\u0086\u0089\u0013ã¬ti\u000bXS\t»\u0088²\u0086´±\u001d/Ë,ªRÜG<ãÔm-Î¾\u0091Oá¹\b7e\u0083qMÕ\u0084\u0002\t²\u009fÿY";
                     int var9 = "¹$é\r} Î(öFh)Ôæ\u0000ðáò¤Q\u009aû]<\u009f%pÇOn\u0091É\u0084º\u0095e\u0005¯hÓ®ì71\u008e\u001bî\u001c\u0081MâEU\u0080\u0085ò)ÇÖÄÐ8«§0ÔìTÚ°}B{}`\u0080£k\u0088z\u0003ß¨þÍ¯\"ëDJ9ûåé~À»sÏ\u001b[\u0097\u009cÈÔv¿å4æ0\u0007Fw±sÎ°P\u0099®\u009fÛ0¼u\u0086\u0089\u0013ã¬ti\u000bXS\t»\u0088²\u0086´±\u001d/Ë,ªRÜG<ãÔm-Î¾\u0091Oá¹\b7e\u0083qMÕ\u0084\u0002\t²\u009fÿY"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var40 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var40, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var40 = var7++;
                        long var57 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var72 = -1;

                        while (true) {
                           long var77 = var57 ^ var19;
                           switch (var72) {
                              case 0:
                                 var27[var40] = var77;
                                 if (var6 >= var9) {
                                    g = var10;
                                    h = new Integer[24];
                                    short var28 = 24690;
                                    p = 8388608;
                                    long[] var4 = new long[8];
                                    int var1 = 0;
                                    String var2 = "$\u001d\n¹Å>\u009aðyF¼K\u0093Õ\u0017\u0004ik®\u0013·\u008c\u0015äMû¨¼7r ¬^3þ\u0004ç\u007f\u009aÁ\nÐÄÛ°ë:³";
                                    int var3 = "$\u001d\n¹Å>\u009aðyF¼K\u0093Õ\u0017\u0004ik®\u0013·\u008c\u0015äMû¨¼7r ¬^3þ\u0004ç\u007f\u009aÁ\nÐÄÛ°ë:³"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var44 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var44, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var4;
                                       var44 = var1++;
                                       long var59 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var74 = -1;

                                       while (true) {
                                          var77 = var59 ^ var19;
                                          switch (var74) {
                                             case 0:
                                                var29[var44] = var77;
                                                if (var0 >= var3) {
                                                   j = var4;
                                                   k = new Long[8];
                                                   f = b(11320, var19 ^ 7104852205118109714L);
                                                   l = b(17640, var19 ^ 6788048360216809665L);
                                                   Y = b(9947, var19 ^ 7596356596197503732L);
                                                   B = b(27613, var19 ^ 2602247953015111664L);
                                                   int var30 = -1280684970 - -30424;
                                                   var44 = 1280684970 - (char)-24056;
                                                   int var61 = (int)var19;
                                                   a = dev.purxiy.features.mount.MountRoInitialize.guid("2050C4EE-11A0-57DE-AED7-C97C70338245");
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var29[var44] = var77;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "çÅ£i\u0098\u0082ÁÐb\u0099\u0081oõQ\u008a\u0092";
                                                var3 = "çÅ£i\u0098\u0082ÁÐb\u0099\u0081oõQ\u008a\u0092".length();
                                                var0 = 0;
                                          }

                                          int var46 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var46, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var4;
                                          var44 = var1++;
                                          var59 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var74 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var27[var40] = var77;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "(®À\u0087é\u000f\u0011\n\u0002\nàà´\u0001K\u000f";
                                 var9 = "(®À\u0087é\u000f\u0011\n\u0002\nàà´\u0001K\u000f".length();
                                 var6 = 0;
                           }

                           int var42 = var6;
                           var6 += 8;
                           var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var40 = var7++;
                           var57 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var72 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var24);
                  break;
               default:
                  var17[var15++] = var71;
                  if ((var24 += var13) < var16) {
                     var13 = var14.charAt(var24);
                     continue label88;
                  }

                  var14 = "Ì{«äì_\u0014\u000e¶múá\u0097\u009d)\u001e\u001bÖ@\u0017çáåìÒÂM²xkÂ\u0088úüçÿ\u0005l%\u009c<\u0081\u001e2JÛ";
                  var16 = "Ì{«äì_\u0014\u000e¶múá\u0097\u009d)\u001e\u001bÖ@\u0017çáåìÒÂM²xkÂ\u0088úüçÿ\u0005l%\u009c<\u0081\u001e2JÛ".length();
                  var13 = 15;
                  var24 = -1;
            }

            var10000 = var14.substring(++var24, var24 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -11962) & 65535;
      if (e[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 73;
            case 1 -> 50;
            case 2 -> 155;
            case 3 -> 252;
            case 4 -> 33;
            case 5 -> 3;
            case 6 -> 222;
            case 7 -> 236;
            case 8 -> 186;
            case 9 -> 213;
            case 10 -> 113;
            case 11 -> 28;
            case 12 -> 52;
            case 13 -> 130;
            case 14 -> 245;
            case 15 -> 133;
            case 16 -> 197;
            case 17 -> 211;
            case 18 -> 142;
            case 19 -> 51;
            case 20 -> 204;
            case 21 -> 182;
            case 22 -> 123;
            case 23 -> 36;
            case 24 -> 127;
            case 25 -> 110;
            case 26 -> 88;
            case 27 -> 162;
            case 28 -> 216;
            case 29 -> 220;
            case 30 -> 22;
            case 31 -> 86;
            case 32 -> 96;
            case 33 -> 11;
            case 34 -> 168;
            case 35 -> 14;
            case 36 -> 17;
            case 37 -> 34;
            case 38 -> 255;
            case 39 -> 118;
            case 40 -> 235;
            case 41 -> 203;
            case 42 -> 253;
            case 43 -> 98;
            case 44 -> 163;
            case 45 -> 15;
            case 46 -> 39;
            case 47 -> 219;
            case 48 -> 99;
            case 49 -> 192;
            case 50 -> 125;
            case 51 -> 187;
            case 52 -> 67;
            case 53 -> 8;
            case 54 -> 136;
            case 55 -> 43;
            case 56 -> 251;
            case 57 -> 138;
            case 58 -> 199;
            case 59 -> 46;
            case 60 -> 4;
            case 61 -> 167;
            case 62 -> 175;
            case 63 -> 134;
            case 64 -> 154;
            case 65 -> 157;
            case 66 -> 41;
            case 67 -> 87;
            case 68 -> 18;
            case 69 -> 215;
            case 70 -> 248;
            case 71 -> 159;
            case 72 -> 27;
            case 73 -> 108;
            case 74 -> 183;
            case 75 -> 224;
            case 76 -> 243;
            case 77 -> 190;
            case 78 -> 238;
            case 79 -> 65;
            case 80 -> 84;
            case 81 -> 151;
            case 82 -> 16;
            case 83 -> 153;
            case 84 -> 100;
            case 85 -> 128;
            case 86 -> 6;
            case 87 -> 188;
            case 88 -> 161;
            case 89 -> 212;
            case 90 -> 184;
            case 91 -> 56;
            case 92 -> 105;
            case 93 -> 95;
            case 94 -> 179;
            case 95 -> 68;
            case 96 -> 205;
            case 97 -> 79;
            case 98 -> 152;
            case 99 -> 61;
            case 100 -> 5;
            case 101 -> 49;
            case 102 -> 126;
            case 103 -> 247;
            case 104 -> 31;
            case 105 -> 94;
            case 106 -> 91;
            case 107 -> 57;
            case 108 -> 214;
            case 109 -> 107;
            case 110 -> 92;
            case 111 -> 122;
            case 112 -> 124;
            case 113 -> 164;
            case 114 -> 19;
            case 115 -> 240;
            case 116 -> 25;
            case 117 -> 90;
            case 118 -> 81;
            case 119 -> 30;
            case 120 -> 148;
            case 121 -> 35;
            case 122 -> 121;
            case 123 -> 177;
            case 124 -> 237;
            case 125 -> 70;
            case 126 -> 44;
            case 127 -> 228;
            case 128 -> 149;
            case 129 -> 119;
            case 130 -> 137;
            case 131 -> 218;
            case 132 -> 139;
            case 133 -> 82;
            case 134 -> 181;
            case 135 -> 223;
            case 136 -> 1;
            case 137 -> 72;
            case 138 -> 71;
            case 139 -> 112;
            case 140 -> 0;
            case 141 -> 117;
            case 142 -> 26;
            case 143 -> 198;
            case 144 -> 206;
            case 145 -> 42;
            case 146 -> 144;
            case 147 -> 132;
            case 148 -> 13;
            case 149 -> 156;
            case 150 -> 239;
            case 151 -> 59;
            case 152 -> 227;
            case 153 -> 45;
            case 154 -> 83;
            case 155 -> 189;
            case 156 -> 160;
            case 157 -> 12;
            case 158 -> 173;
            case 159 -> 180;
            case 160 -> 150;
            case 161 -> 78;
            case 162 -> 194;
            case 163 -> 40;
            case 164 -> 158;
            case 165 -> 53;
            case 166 -> 210;
            case 167 -> 234;
            case 168 -> 80;
            case 169 -> 93;
            case 170 -> 21;
            case 171 -> 64;
            case 172 -> 60;
            case 173 -> 69;
            case 174 -> 244;
            case 175 -> 115;
            case 176 -> 174;
            case 177 -> 193;
            case 178 -> 77;
            case 179 -> 249;
            case 180 -> 131;
            case 181 -> 101;
            case 182 -> 140;
            case 183 -> 229;
            case 184 -> 58;
            case 185 -> 24;
            case 186 -> 104;
            case 187 -> 129;
            case 188 -> 54;
            case 189 -> 102;
            case 190 -> 233;
            case 191 -> 166;
            case 192 -> 145;
            case 193 -> 55;
            case 194 -> 74;
            case 195 -> 23;
            case 196 -> 178;
            case 197 -> 75;
            case 198 -> 254;
            case 199 -> 111;
            case 200 -> 196;
            case 201 -> 242;
            case 202 -> 9;
            case 203 -> 20;
            case 204 -> 200;
            case 205 -> 221;
            case 206 -> 191;
            case 207 -> 135;
            case 208 -> 106;
            case 209 -> 202;
            case 210 -> 246;
            case 211 -> 208;
            case 212 -> 230;
            case 213 -> 116;
            case 214 -> 62;
            case 215 -> 146;
            case 216 -> 209;
            case 217 -> 76;
            case 218 -> 66;
            case 219 -> 185;
            case 220 -> 176;
            case 221 -> 32;
            case 222 -> 103;
            case 223 -> 165;
            case 224 -> 29;
            case 225 -> 10;
            case 226 -> 170;
            case 227 -> 97;
            case 228 -> 120;
            case 229 -> 89;
            case 230 -> 143;
            case 231 -> 141;
            case 232 -> 250;
            case 233 -> 109;
            case 234 -> 63;
            case 235 -> 48;
            case 236 -> 172;
            case 237 -> 169;
            case 238 -> 225;
            case 239 -> 47;
            case 240 -> 147;
            case 241 -> 171;
            case 242 -> 37;
            case 243 -> 231;
            case 244 -> 217;
            case 245 -> 85;
            case 246 -> 195;
            case 247 -> 226;
            case 248 -> 38;
            case 249 -> 7;
            case 250 -> 114;
            case 251 -> 241;
            case 252 -> 232;
            case 253 -> 2;
            case 254 -> 201;
            default -> 207;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3288;
      if (h[var3] == null) {
         h[var3] = (int)(g[var3] ^ var1);
      }

      return h[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1612) & 32767;
      if (k[var3] == null) {
         k[var3] = j[var3] ^ var1;
      }

      return k[var3];
   }
}
