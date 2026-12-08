package dev.purxiy.features.mount;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public final class MountWindows {
   private static final long H;
   private static final MountWindows W;
   private final boolean i;
   private final ConcurrentLinkedQueue<MountHelper_C> j;
   private final ConcurrentLinkedQueue<MountHelper_C> Q;
   private final Object b;
   @Nullable
   private volatile MountISO885916 w;
   @Nullable
   private volatile MountWindows.Inner_k M;
   private volatile MountWindows.Inner_b t;
   private volatile boolean x;
   private volatile long s;
   private volatile long Z;
   private volatile float G;
   private volatile boolean l;
   private volatile float d;
   @Nullable
   private volatile String p;
   @Nullable
   private Consumer<String> k;
   private Thread X;
   private Thread r;
   private volatile boolean h;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Long[] f;

   private MountWindows(long var1) {
      String var3 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      this.i = var3.startsWith("windows");
      this.j = new ConcurrentLinkedQueue<>();
      this.Q = new ConcurrentLinkedQueue<>();
      this.b = new Object();
      this.t = MountWindows.Inner_b.s;
      this.x = true;
      this.G = -1.0F;
   }

   public static MountWindows get() {
      return W;
   }

   public boolean supported() {
      return this.i;
   }

   public MountWindows.Inner_b health() {
      return this.i ? this.t : MountWindows.Inner_b.n;
   }

   public void logTo(Consumer<String> var1) {
      this.k = var1;
   }

   public void spotifyOnly(boolean var1) {
      this.x = var1;
   }

   public void keepAlive(boolean var1) {
      long var2 = 53581395319353L;
      long var4 = var2 ^ 81269352161365L;
      if (!this.h && this.i) {
         long var6 = System.nanoTime();
         boolean var8 = var6 > this.s;
         this.s = var6 + 4000000000L;
         if (var1) {
            this.Z = var6 + 4000000000L;
         }

         if (this.X == null) {
            this.b(var4);
         } else if (var8) {
            synchronized (this.b) {
               this.b.notifyAll();
            }
         }
      }
   }

   @Nullable
   public MountISO885916 state() {
      return this.w;
   }

   @Nullable
   public MountWindows.Inner_k artwork() {
      return this.M;
   }

   public float volume() {
      return this.G;
   }

   public boolean muted() {
      return this.l;
   }

   public float peak() {
      return this.d;
   }

   @Nullable
   public String lastError() {
      return this.p;
   }

   public void send(MountHelper_C var1) {
      if (!this.h && this.i) {
         if (!(var1 instanceof MountHelper_C.u) && !(var1 instanceof MountHelper_C.z)) {
            this.j.add(var1);
         } else {
            this.Q.add(var1);
         }

         synchronized (this.b) {
            this.b.notifyAll();
         }
      }
   }

   private synchronized void b(long var1) {
      boolean var7 = false;
      if (this.X == null) {
         Runnable var10001 = () -> this.p(var1);
         this.X = dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var10001, "Purxiy Media");
         this.X.setDaemon(true);
         this.X.start();
         var10001 = () -> this.d(var1);
         this.r = dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var10001, "Purxiy Audio");
         this.r.setDaemon(true);
         this.r.start();
      }
   }

   private boolean i(long var1) {
      boolean var3 = false;
      return System.nanoTime() < this.s;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void K(long var1, long var3) {
      long var5 = var3 ^ 28076254697214L;
      Object var8 = this.b;
      synchronized (this.b){} // $VF: monitorenter 
      boolean var7 = false;

      try {
         try {
            label58: {
               MountWindows var10000;
               var10000 = this;
               label52:
               if (!var7) {
                  if (!this.j.isEmpty()) {
                     var10000 = this;
                     if (var7) {
                        break label52;
                     }

                     if (this.i(var5)) {
                        break label58;
                     }
                  }

                  var10000 = this;
               }

               var10000.b.wait(this.i(var5) ? var1 : a(22638, 9127280440706112109L ^ var3));
            }
         } catch (InterruptedException var13) {
            Thread.currentThread().interrupt();
         }
      } finally {
      }
   }

   private void p(long param1) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 1
      // 001: dup2
      // 002: ldc2_w 99247247098290
      // 005: lxor
      // 006: lstore 3
      // 007: dup2
      // 008: ldc2_w 113752927325891
      // 00b: lxor
      // 00c: dup2
      // 00d: bipush 32
      // 00f: lushr
      // 010: lstore 5
      // 012: dup2
      // 013: bipush 32
      // 015: lshl
      // 016: bipush 32
      // 018: lushr
      // 019: l2i
      // 01a: istore 7
      // 01c: pop2
      // 01d: dup2
      // 01e: ldc2_w 74538349533004
      // 021: lxor
      // 022: lstore 8
      // 024: pop2
      // 025: bipush 0
      // 026: new dev/purxiy/features/mount/w
      // 029: dup
      // 02a: invokespecial dev/purxiy/features/mount/w.<init> ()V
      // 02d: astore 11
      // 02f: istore 10
      // 031: lconst_0
      // 032: lstore 12
      // 034: lconst_0
      // 035: lstore 14
      // 037: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 03a: invokevirtual java/lang/Thread.isInterrupted ()Z
      // 03d: ifne 213
      // 040: iload 10
      // 042: ifne 221
      // 045: aload 0
      // 046: iload 10
      // 048: lload 1
      // 049: lconst_0
      // 04a: lcmp
      // 04b: ifle 05b
      // 04e: ifne 059
      // 051: lload 3
      // 052: invokevirtual dev/purxiy/features/mount/qq.i (J)Z
      // 055: ifne 097
      // 058: aload 0
      // 059: iload 10
      // 05b: lload 1
      // 05c: lconst_0
      // 05d: lcmp
      // 05e: ifle 07f
      // 061: ifne 07c
      // 064: aconst_null
      // 065: putfield dev/purxiy/features/mount/qq.w Ldev/purxiy/features/mount/s;
      // 068: aload 11
      // 06a: lload 1
      // 06b: lconst_1
      // 06c: lcmp
      // 06d: ifle 078
      // 070: invokevirtual dev/purxiy/features/mount/w.open ()Z
      // 073: ifeq 07b
      // 076: aload 11
      // 078: invokevirtual dev/purxiy/features/mount/w.close ()V
      // 07b: aload 0
      // 07c: sipush 383
      // 07f: ldc2_w 7425155016229901371
      // 082: lload 1
      // 083: lxor
      // 084: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 087: lload 8
      // 089: invokevirtual dev/purxiy/features/mount/qq.K (JJ)V
      // 08c: iload 10
      // 08e: lload 1
      // 08f: lconst_0
      // 090: lcmp
      // 091: iflt 03d
      // 094: ifeq 037
      // 097: invokestatic java/lang/System.nanoTime ()J
      // 09a: lstore 16
      // 09c: aload 11
      // 09e: invokevirtual dev/purxiy/features/mount/w.open ()Z
      // 0a1: iload 10
      // 0a3: ifne 0e0
      // 0a6: ifne 0df
      // 0a9: lload 16
      // 0ab: lload 14
      // 0ad: lcmp
      // 0ae: lload 1
      // 0af: lconst_1
      // 0b0: lcmp
      // 0b1: iflt 0d0
      // 0b4: ifge 0d3
      // 0b7: aload 0
      // 0b8: lload 1
      // 0b9: lconst_1
      // 0ba: lcmp
      // 0bb: ifle 0d9
      // 0be: sipush 14884
      // 0c1: ldc2_w 2675631564922646372
      // 0c4: lload 1
      // 0c5: lxor
      // 0c6: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 0c9: lload 8
      // 0cb: invokevirtual dev/purxiy/features/mount/qq.K (JJ)V
      // 0ce: iload 10
      // 0d0: ifeq 037
      // 0d3: aload 11
      // 0d5: invokevirtual dev/purxiy/features/mount/w.start ()V
      // 0d8: aload 0
      // 0d9: getstatic dev/purxiy/features/mount/qq$b.i Ldev/purxiy/features/mount/qq$b;
      // 0dc: putfield dev/purxiy/features/mount/qq.t Ldev/purxiy/features/mount/qq$b;
      // 0df: bipush 0
      // 0e0: istore 18
      // 0e2: aload 0
      // 0e3: getfield dev/purxiy/features/mount/qq.j Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 0e6: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.poll ()Ljava/lang/Object;
      // 0e9: checkcast dev/purxiy/features/mount/c
      // 0ec: dup
      // 0ed: astore 19
      // 0ef: ifnull 10d
      // 0f2: aload 11
      // 0f4: aload 19
      // 0f6: invokevirtual dev/purxiy/features/mount/w.send (Ldev/purxiy/features/mount/c;)Z
      // 0f9: lload 1
      // 0fa: lconst_1
      // 0fb: lcmp
      // 0fc: ifle 10a
      // 0ff: pop
      // 100: bipush 1
      // 101: iload 10
      // 103: ifne 115
      // 106: istore 18
      // 108: iload 10
      // 10a: ifeq 0e2
      // 10d: lload 1
      // 10e: lconst_1
      // 10f: lcmp
      // 110: iflt 100
      // 113: iload 18
      // 115: ifeq 128
      // 118: lload 16
      // 11a: sipush 8972
      // 11d: ldc2_w 4029577804256474692
      // 120: lload 1
      // 121: lxor
      // 122: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 125: ladd
      // 126: lstore 12
      // 128: aload 11
      // 12a: aload 0
      // 12b: getfield dev/purxiy/features/mount/qq.x Z
      // 12e: iload 18
      // 130: invokevirtual dev/purxiy/features/mount/w.poll (ZZ)Ldev/purxiy/features/mount/s;
      // 133: astore 20
      // 135: iload 10
      // 137: aload 11
      // 139: getfield dev/purxiy/features/mount/w.G [B
      // 13c: astore 21
      // 13e: ifne 179
      // 141: aload 21
      // 143: ifnull 163
      // 146: aload 20
      // 148: ifnull 163
      // 14b: aload 11
      // 14d: aconst_null
      // 14e: putfield dev/purxiy/features/mount/w.G [B
      // 151: aload 0
      // 152: new dev/purxiy/features/mount/qq$k
      // 155: dup
      // 156: aload 20
      // 158: invokevirtual dev/purxiy/features/mount/s.track ()J
      // 15b: aload 21
      // 15d: invokespecial dev/purxiy/features/mount/qq$k.<init> (J[B)V
      // 160: putfield dev/purxiy/features/mount/qq.M Ldev/purxiy/features/mount/qq$k;
      // 163: aload 0
      // 164: lload 1
      // 165: lconst_0
      // 166: lcmp
      // 167: ifle 175
      // 16a: aload 20
      // 16c: iload 10
      // 16e: ifne 198
      // 171: putfield dev/purxiy/features/mount/qq.w Ldev/purxiy/features/mount/s;
      // 174: aload 0
      // 175: aconst_null
      // 176: putfield dev/purxiy/features/mount/qq.p Ljava/lang/String;
      // 179: aload 0
      // 17a: lload 16
      // 17c: lload 1
      // 17d: lconst_1
      // 17e: lcmp
      // 17f: ifle 193
      // 182: lload 12
      // 184: lcmp
      // 185: ifge 196
      // 188: sipush 7134
      // 18b: ldc2_w 1945699653710040722
      // 18e: lload 1
      // 18f: lxor
      // 190: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 193: goto 1b4
      // 196: aload 20
      // 198: ifnonnull 1a9
      // 19b: sipush 7286
      // 19e: ldc2_w 2734963645162801469
      // 1a1: lload 1
      // 1a2: lxor
      // 1a3: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 1a6: goto 1b4
      // 1a9: sipush 2661
      // 1ac: ldc2_w 5211105852072451884
      // 1af: lload 1
      // 1b0: lxor
      // 1b1: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 1b4: lload 8
      // 1b6: invokevirtual dev/purxiy/features/mount/qq.K (JJ)V
      // 1b9: goto 20e
      // 1bc: astore 18
      // 1be: aload 0
      // 1bf: lload 5
      // 1c1: ldc_w 620616450
      // 1c4: sipush 19922
      // 1c7: iadd
      // 1c8: ldc_w 620616450
      // 1cb: sipush 23162
      // 1ce: iadd
      // 1cf: lload 1
      // 1d0: l2i
      // 1d1: invokestatic dev/purxiy/features/mount/qq.a (III)Ljava/lang/String;
      // 1d4: aload 18
      // 1d6: iload 7
      // 1d8: invokevirtual dev/purxiy/features/mount/qq.X (JLjava/lang/String;Ljava/lang/Throwable;I)V
      // 1db: aload 0
      // 1dc: aconst_null
      // 1dd: putfield dev/purxiy/features/mount/qq.w Ldev/purxiy/features/mount/s;
      // 1e0: aload 11
      // 1e2: invokevirtual dev/purxiy/features/mount/w.close ()V
      // 1e5: aload 0
      // 1e6: getstatic dev/purxiy/features/mount/qq$b.F Ldev/purxiy/features/mount/qq$b;
      // 1e9: putfield dev/purxiy/features/mount/qq.t Ldev/purxiy/features/mount/qq$b;
      // 1ec: invokestatic java/lang/System.nanoTime ()J
      // 1ef: sipush 2106
      // 1f2: ldc2_w 5183215101440777596
      // 1f5: lload 1
      // 1f6: lxor
      // 1f7: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 1fa: ladd
      // 1fb: lstore 14
      // 1fd: aload 0
      // 1fe: sipush 22638
      // 201: ldc2_w 9127352756358614305
      // 204: lload 1
      // 205: lxor
      // 206: invokestatic dev/purxiy/features/mount/qq.a (IJ)J
      // 209: lload 8
      // 20b: invokevirtual dev/purxiy/features/mount/qq.K (JJ)V
      // 20e: iload 10
      // 210: ifeq 037
      // 213: aload 11
      // 215: lload 1
      // 216: lconst_0
      // 217: lcmp
      // 218: iflt 06a
      // 21b: invokevirtual dev/purxiy/features/mount/w.close ()V
      // 21e: invokestatic dev/purxiy/features/mount/z.endThread ()V
      // 221: goto 231
      // 224: astore 22
      // 226: aload 11
      // 228: invokevirtual dev/purxiy/features/mount/w.close ()V
      // 22b: invokestatic dev/purxiy/features/mount/z.endThread ()V
      // 22e: aload 22
      // 230: athrow
      // 231: return
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d(long var1) {
      MountWindows var35 = null;
      String var39 = null;
      long var41 = 0L;
      byte var47 = 0;
      long var42 = 0L;
      long var3 = var1 ^ 21926000329052L;
      long var5 = (var1 ^ 51436214668845L) >>> 32;
      int var7 = (int)((var1 ^ 51436214668845L) << 32 >>> 32);
      MountEnumAudioEndpoints var9 = new MountEnumAudioEndpoints();
      byte var8 = 0;
      boolean var25 = false /* VF: Semaphore variable */;

      try {
         var25 = true;
         long var10 = 0L;
         long var12 = 0L;
         String var14 = "";

         label580:
         while (true) {
            byte var10000 = ((Thread.currentThread().isInterrupted()) ? (byte)1 : (byte)0);

            while (true) {
               if (var10000 == 0) {
                  if (var8 != 0) {
                     var25 = false;
                     return;
                  }

                  label588: {
                     short var10001;
                     label572: {
                        label589: {
                           MountWindows var34 = this;
                           if (var8 == 0) {
                              if (this.i(var3)) {
                                 break label588;
                              }

                              var35 = this;
                              var10001 = var8;
                              if (var1 <= 1L) {
                                 break label572;
                              }

                              if (var8 != 0) {
                                 break label589;
                              }

                              this.G = -1.0F;
                              var34 = this;
                           }

                           label564: {
                              var34.d = 0.0F;
                              MountEnumAudioEndpoints var36 = var9;
                              if (var1 > 1L) {
                                 if (!var9.open()) {
                                    break label564;
                                 }

                                 var36 = var9;
                              }

                              var36.close();
                           }

                           var35 = this;
                        }

                        var10001 = 22638;
                     }

                     var35.l(a(var10001, 9127273946854362575L ^ var1));
                     var10000 = var8;
                     if (var1 <= 0L) {
                        continue;
                     }

                     if (var8 == 0) {
                        break;
                     }
                  }

                  long var15 = System.nanoTime();

                  try {
                     label547: {
                        MountEnumAudioEndpoints var37 = var9;
                        if (var8 == 0) {
                           if (var9.open()) {
                              break label547;
                           }

                           var37 = var9;
                        }

                        var37.start();
                     }

                     MountISO885916 var17;
                     label541: {
                        var17 = this.w;
                        MountISO885916 var38 = var17;
                        if (var8 == 0) {
                           if (var17 == null) {
                              var39 = "";
                              break label541;
                           }

                           var38 = var17;
                        }

                        var39 = var38.app();
                     }

                     long var50;
                     label535: {
                        label592: {
                           label533: {
                              MountHelper_C var19;
                              label593: {
                                 label531: {
                                    String var18 = var39;
                                    var10000 = var8;
                                    if (var1 >= 1L) {
                                       if (var8 != 0) {
                                          var41 = var15;
                                          var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                          break label531;
                                       }

                                       if (var1 < 1L) {
                                          var14 = var18;
                                          var9.find(executables(var18));
                                          var41 = var15;
                                          var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                          break label531;
                                       }

                                       var10000 = ((var18.equals(var14)) ? (byte)1 : (byte)0);
                                    }

                                    if (var10000 != 0) {
                                       var41 = var15;
                                       var47 = var8;
                                       if (var1 > 1L) {
                                          if (var8 == 0) {
                                             if (var15 <= var10) {
                                                if (var8 != 0) {
                                                   if ((var19 = (MountHelper_C)(Object)var9) == null) {
                                                      break label533;
                                                   }

                                                   if (var8 != 0) {
                                                      var42 = var15;
                                                      break label592;
                                                   }
                                                   break label593;
                                                }

                                                if (!var9.found()) {
                                                   if ((var19 = this.Q.poll()) == null) {
                                                      break label533;
                                                   }

                                                   if (var8 != 0) {
                                                      var42 = var15;
                                                      break label592;
                                                   }
                                                   break label593;
                                                }

                                                if (var8 != 0) {
                                                   if ((var19 = (MountHelper_C)(Object)var9) == null) {
                                                      break label533;
                                                   }

                                                   if (var8 != 0) {
                                                      var42 = var15;
                                                      break label592;
                                                   }
                                                   break label593;
                                                }

                                                if (var9.alive()) {
                                                   if ((var19 = this.Q.poll()) == null) {
                                                      break label533;
                                                   }

                                                   if (var8 != 0) {
                                                      var42 = var15;
                                                      break label592;
                                                   }
                                                   break label593;
                                                }

                                                var14 = var18;
                                                var9.find(executables(var18));
                                                var41 = var15;
                                                var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                             } else {
                                                var14 = var18;
                                                var9.find(executables(var18));
                                                var41 = var15;
                                                var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                             }
                                          } else {
                                             var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                          }
                                       }
                                    } else {
                                       var14 = var18;
                                       var9.find(executables(var18));
                                       var41 = var15;
                                       var47 = ((var9.found()) ? (byte)1 : (byte)0);
                                    }
                                 }

                                 label405: {
                                    if (var1 > 1L) {
                                       if (var47 != 0) {
                                          var50 = a(427, 7201691017454277632L ^ var1);
                                          break label405;
                                       }

                                       var47 = (byte)(2091);
                                    }

                                    var50 = a(var47, 6824024134654549383L ^ var1);
                                 }

                                 var10 = var41 + var50;
                                 var12 = 0L;
                                 if ((var19 = this.Q.poll()) == null) {
                                    break label533;
                                 }

                                 if (var8 != 0) {
                                    var42 = var15;
                                    break label592;
                                 }
                              }

                              while (true) {
                                 label509: {
                                    MountHelper_C var43 = var19;
                                    byte var49 = var8;
                                    if (var1 >= 0L) {
                                       if (var8 == 0) {
                                          if (var19 instanceof MountHelper_C.u var20) {
                                             if (var1 < 0L) {
                                                if (var8 != 0) {
                                                   break;
                                                }
                                                break label509;
                                             }

                                             var9.setVolume(var20.level());
                                             this.G = Math.max(0.0F, Math.min(1.0F, var20.level()));
                                             if (var8 == 0) {
                                                var12 = var15 + a(14568, 3748851217162825025L ^ var1);
                                                if (var8 != 0) {
                                                   break;
                                                }
                                                break label509;
                                             }

                                             var43 = var19;
                                             var49 = var8;
                                          } else {
                                             var43 = var19;
                                             var49 = var8;
                                          }
                                       } else {
                                          var49 = var8;
                                       }
                                    }

                                    if (var49 == 0) {
                                       boolean var44 = var43 instanceof MountHelper_C.z;
                                       if (var1 >= 1L) {
                                          if (var44) {
                                             MountHelper_C.z var21 = (MountHelper_C.z)var19;
                                             var9.setMuted(var21.muted());
                                             this.l = var21.muted();
                                          }

                                          var12 = var15 + a(14568, 3748851217162825025L ^ var1);
                                          if (var8 != 0) {
                                             break;
                                          }
                                       } else if (var44) {
                                          break;
                                       }
                                    } else {
                                       MountHelper_C.z var29 = (MountHelper_C.z)var43;
                                       var9.setMuted(var29.muted());
                                       this.l = var29.muted();
                                       var12 = var15 + a(14568, 3748851217162825025L ^ var1);
                                       if (var8 != 0) {
                                          break;
                                       }
                                    }
                                 }

                                 if ((var19 = this.Q.poll()) == null) {
                                    break;
                                 }

                                 if (var8 != 0) {
                                    var42 = var15;
                                    break label592;
                                 }
                              }
                           }

                           var42 = var15;
                           if (var1 > 1L) {
                              var50 = var12;
                              if (var8 != 0) {
                                 break label535;
                              }

                              if (var15 > var12) {
                                 var12 = var15 + a(18859, 5764406787042057231L ^ var1);
                                 this.G = var9.volume();
                                 this.l = var9.muted();
                              }

                              var42 = var15;
                           }
                        }

                        var50 = this.Z;
                     }

                     label384: {
                        label383:
                        if (var42 < var50) {
                           MountISO885916 var45 = var17;
                           if (var8 == 0) {
                              if (var17 == null) {
                                 break label383;
                              }

                              var45 = var17;
                           }

                           var10000 = ((var45.playing()) ? (byte)1 : (byte)0);
                           if (var8 != 0) {
                              break label384;
                           }

                           if (var10000 != 0) {
                              var10000 = 1;
                              break label384;
                           }
                        }

                        var10000 = 0;
                     }

                     label371: {
                        byte var28 = var10000;
                        this.d = var28 != 0 ? var9.peak() : 0.0F;
                        short var51 = var28;
                        if (var1 >= 0L) {
                           if (var28 != 0) {
                              var50 = a(20905, 9075209577869247492L ^ var1);
                              break label371;
                           }

                           var51 = 271;
                        }

                        var50 = a(var51, 2183025934457033900L ^ var1);
                     }

                     this.l(var50);
                  } catch (Throwable var26) {
                     this.X(var5, a(-480240480 - -((char)-29799), 480240480 - (char)-18708, (int)var1), var26, var7);
                     var9.close();
                     this.G = -1.0F;
                     this.d = 0.0F;
                     this.l(a(27025, 41748489386441790L ^ var1));
                  }

                  if (var8 == 0) {
                     break;
                  }

                  var25 = false;
                  break label580;
               }

               var25 = false;
               break label580;
            }
         }
      } finally {
         if (var25) {
            var9.close();
            MountRoInitialize.endThread();
         }
      }

      if (var1 > 0L) {
         var9.close();
         MountRoInitialize.endThread();
      }
   }

   static Set<String> executables(String var0) {
      long var1 = 108379027995565L;
      HashSet var3 = new HashSet();
      if (var0.isEmpty()) {
         return var3;
      } else {
         String var4 = var0.toLowerCase(Locale.ROOT);
         if (dev.purxiy.features.mount.MountRequestAsync.isSpotify(var4)) {
            var3.add("spotify.exe");
         }

         int var6 = 176813430 - (char)-3430;
         int var8 = 176813430 - (char)-11743;
         int var10 = (int)var1;
         if (var4.endsWith(".exe")) {
            var3.add(var4.substring(Math.max(var4.lastIndexOf(92), var4.lastIndexOf(47)) + 1));
         }

         int var5 = var4.lastIndexOf(33);
         String var7 = var5 >= 0 ? var4.substring(var5 + 1) : var4;
         var8 = 176813430 - (char)-3429;
         var10 = -176813430 - -((char)-7736);
         var3.add(var7 + ".exe");
         return var3;
      }
   }

   private void l(long var1) {
      try {
         Thread.sleep(var1);
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
      }
   }

   private void X(long var1, String var3, Throwable var4, int var5) {
      long var6 = var1 << 32 | (long)var5 << 32 >>> 32;
      boolean var8 = false;
      String var9 = var3 + a(237892050 - (char)-29772, -237892050 - -((char)-24123), (int)var6) + var4;
      if (true) {
         if (var9.equals(this.p)) {
            return;
         }

         this.p = var9;
      }

      if (this.k != null) {
         this.k.accept(var9);
      }
   }

   void closeOwned() {
      long var1 = 89692230243109L;
      this.h = true;
      this.s = this.Z = 0L;
      this.j.clear();
      this.Q.clear();
      if (this.X != null) {
         this.X.interrupt();
      }

      if (this.r != null) {
         this.r.interrupt();
      }

      synchronized (this.b) {
         this.b.notifyAll();
      }

      for (Thread var6 : new Thread[]{this.X, this.r}) {
         if (var6 != null) {
            try {
               var6.join(6000L);
            } catch (InterruptedException var8) {
               Thread.currentThread().interrupt();
               throw new IllegalStateException("Media shutdown interrupted");
            }

            if (var6.isAlive()) {
               int var11 = -428205690 - -4300;
               int var12 = 428205690 - 20586;
               int var13 = (int)var1;
               throw new IllegalStateException("Media worker did not stop");
            }
         }
      }

      this.X = this.r = null;
      this.w = null;
      this.M = null;
      this.k = null;
   }
   static {
      long var13 = 53770157625987L;
      long var15 = var13 ^ 138269394019342L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "\u0084æ \u0006\u0019\u000f\u0006B\u0016\u0011\u001f\u001a`\u0092Æ}|ÿÕz\f\bq\u009a@óI\u0014x~\u0007\u001e¼L\u0092Ó%P\u00022\u0081\f\u0004=\u008brôùøìd>Z\u009e\u000bÍ\u0091èN&ìûÑv\u008a\u0014\u0007ö\f\n×]ÜX\u0004HR¹\u0090\f\u0098_\u0018>\u0086p¶Ñ½\u0014sÕ\u0005á\u00996÷\u0091";
      int var10 = "\u0084æ \u0006\u0019\u000f\u0006B\u0016\u0011\u001f\u001a`\u0092Æ}|ÿÕz\f\bq\u009a@óI\u0014x~\u0007\u001e¼L\u0092Ó%P\u00022\u0081\f\u0004=\u008brôùøìd>Z\u009e\u000bÍ\u0091èN&ìûÑv\u008a\u0014\u0007ö\f\n×]ÜX\u0004HR¹\u0090\f\u0098_\u0018>\u0086p¶Ñ½\u0014sÕ\u0005á\u00996÷\u0091"
         .length();
      char var7 = 4;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var35 = var23;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var23;
                  var10004 = var12;
               } else {
                  var35 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var45 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var12 % 7) {
                     case 0 -> 43;
                     case 1 -> 26;
                     case 2 -> 70;
                     case 3 -> 53;
                     case 4 -> 24;
                     case 5 -> 31;
                     default -> 1;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var35;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var45 = var35;
                     var10004 = var12;
                  }
               }
            }

            String var52 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var52;
                  if ((var19 += var7) >= var10) {
                     a = var11;
                     c = new String[12];
                     long[] var4 = new long[16];
                     int var1 = 0;
                     String var2 = "%!Ë\u0017ý-¬µ\u0000\u0094\u0010\u0019ìsìs^³\u008fÕ¨I\nB}ñÝ\u0019\u0004¤ÇÑg\u000bx\u0089$³\u0014øcñÉÎâÊsÅGîq\u0001åðlW4\u0006ÚO\u0080\u009c\r\u00847ëä\u0005\u0004Í\u009aoHQ\u009a\u0085#\u0098\u001c5Oÿ\u000bpÇ\"íJ%ô\u0081]S\u00ad\u008bâ\u001b\u0000\u0088*6Ø\r§\u001eKè\u009b%|\u0097\r";
                     int var3 = "%!Ë\u0017ý-¬µ\u0000\u0094\u0010\u0019ìsìs^³\u008fÕ¨I\nB}ñÝ\u0019\u0004¤ÇÑg\u000bx\u0089$³\u0014øcñÉÎâÊsÅGîq\u0001åðlW4\u0006ÚO\u0080\u009c\r\u00847ëä\u0005\u0004Í\u009aoHQ\u009a\u0085#\u0098\u001c5Oÿ\u000bpÇ\"íJ%ô\u0081]S\u00ad\u008bâ\u001b\u0000\u0088*6Ø\r§\u001eKè\u009b%|\u0097\r"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var30 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var30 = var1++;
                        long var41 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var41 ^ var13;
                           switch (var53) {
                              case 0:
                                 var21[var30] = var56;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Long[16];
                                    H = a(14738, var13 ^ 4323936237202190327L);
                                    W = new MountWindows(var15);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "<\u0001µ\u0019×\u008b\u0007÷~ªÕU\u0092TÍâ";
                                 var3 = "<\u0001µ\u0019×\u008b\u0007÷~ªÕU\u0092TÍâ".length();
                                 var0 = 0;
                           }

                           int var32 = var0;
                           var0 += 8;
                           var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var30 = var1++;
                           var41 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var52;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "ëÂú\u008e\u0006\u001aB¢ë\u0082$\u008d¸5E\u0094a×\n\u00140ro\bû0Æ\u0087®|¸Á";
                  var10 = "ëÂú\u008e\u0006\u001aB¢ë\u0082$\u008d¸5E\u0094a×\n\u00140ro\bû0Æ\u0087®|¸Á".length();
                  var7 = 5;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -1674) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 61;
            case 1 -> 37;
            case 2 -> 110;
            case 3 -> 174;
            case 4 -> 1;
            case 5 -> 8;
            case 6 -> 70;
            case 7 -> 172;
            case 8 -> 45;
            case 9 -> 89;
            case 10 -> 12;
            case 11 -> 160;
            case 12 -> 130;
            case 13 -> 197;
            case 14 -> 18;
            case 15 -> 93;
            case 16 -> 190;
            case 17 -> 53;
            case 18 -> 14;
            case 19 -> 151;
            case 20 -> 76;
            case 21 -> 44;
            case 22 -> 170;
            case 23 -> 73;
            case 24 -> 128;
            case 25 -> 117;
            case 26 -> 238;
            case 27 -> 224;
            case 28 -> 235;
            case 29 -> 31;
            case 30 -> 187;
            case 31 -> 232;
            case 32 -> 48;
            case 33 -> 121;
            case 34 -> 41;
            case 35 -> 136;
            case 36 -> 204;
            case 37 -> 176;
            case 38 -> 141;
            case 39 -> 65;
            case 40 -> 153;
            case 41 -> 147;
            case 42 -> 183;
            case 43 -> 139;
            case 44 -> 22;
            case 45 -> 7;
            case 46 -> 50;
            case 47 -> 111;
            case 48 -> 223;
            case 49 -> 175;
            case 50 -> 249;
            case 51 -> 3;
            case 52 -> 59;
            case 53 -> 67;
            case 54 -> 196;
            case 55 -> 97;
            case 56 -> 58;
            case 57 -> 195;
            case 58 -> 218;
            case 59 -> 118;
            case 60 -> 209;
            case 61 -> 216;
            case 62 -> 32;
            case 63 -> 207;
            case 64 -> 250;
            case 65 -> 6;
            case 66 -> 20;
            case 67 -> 114;
            case 68 -> 251;
            case 69 -> 17;
            case 70 -> 62;
            case 71 -> 211;
            case 72 -> 4;
            case 73 -> 82;
            case 74 -> 221;
            case 75 -> 112;
            case 76 -> 166;
            case 77 -> 163;
            case 78 -> 133;
            case 79 -> 158;
            case 80 -> 186;
            case 81 -> 181;
            case 82 -> 92;
            case 83 -> 252;
            case 84 -> 199;
            case 85 -> 178;
            case 86 -> 154;
            case 87 -> 189;
            case 88 -> 103;
            case 89 -> 66;
            case 90 -> 94;
            case 91 -> 68;
            case 92 -> 193;
            case 93 -> 194;
            case 94 -> 156;
            case 95 -> 219;
            case 96 -> 131;
            case 97 -> 19;
            case 98 -> 52;
            case 99 -> 171;
            case 100 -> 148;
            case 101 -> 9;
            case 102 -> 64;
            case 103 -> 95;
            case 104 -> 80;
            case 105 -> 49;
            case 106 -> 96;
            case 107 -> 10;
            case 108 -> 60;
            case 109 -> 0;
            case 110 -> 236;
            case 111 -> 34;
            case 112 -> 142;
            case 113 -> 2;
            case 114 -> 248;
            case 115 -> 35;
            case 116 -> 63;
            case 117 -> 28;
            case 118 -> 253;
            case 119 -> 213;
            case 120 -> 208;
            case 121 -> 5;
            case 122 -> 124;
            case 123 -> 247;
            case 124 -> 33;
            case 125 -> 81;
            case 126 -> 152;
            case 127 -> 83;
            case 128 -> 157;
            case 129 -> 231;
            case 130 -> 26;
            case 131 -> 212;
            case 132 -> 69;
            case 133 -> 205;
            case 134 -> 101;
            case 135 -> 245;
            case 136 -> 30;
            case 137 -> 159;
            case 138 -> 104;
            case 139 -> 24;
            case 140 -> 105;
            case 141 -> 15;
            case 142 -> 225;
            case 143 -> 23;
            case 144 -> 127;
            case 145 -> 27;
            case 146 -> 134;
            case 147 -> 88;
            case 148 -> 51;
            case 149 -> 21;
            case 150 -> 100;
            case 151 -> 120;
            case 152 -> 13;
            case 153 -> 36;
            case 154 -> 16;
            case 155 -> 102;
            case 156 -> 184;
            case 157 -> 227;
            case 158 -> 75;
            case 159 -> 243;
            case 160 -> 132;
            case 161 -> 109;
            case 162 -> 98;
            case 163 -> 240;
            case 164 -> 239;
            case 165 -> 86;
            case 166 -> 192;
            case 167 -> 179;
            case 168 -> 228;
            case 169 -> 74;
            case 170 -> 71;
            case 171 -> 169;
            case 172 -> 79;
            case 173 -> 244;
            case 174 -> 222;
            case 175 -> 126;
            case 176 -> 254;
            case 177 -> 143;
            case 178 -> 145;
            case 179 -> 182;
            case 180 -> 85;
            case 181 -> 200;
            case 182 -> 150;
            case 183 -> 115;
            case 184 -> 72;
            case 185 -> 220;
            case 186 -> 25;
            case 187 -> 29;
            case 188 -> 177;
            case 189 -> 123;
            case 190 -> 140;
            case 191 -> 78;
            case 192 -> 39;
            case 193 -> 201;
            case 194 -> 57;
            case 195 -> 168;
            case 196 -> 106;
            case 197 -> 77;
            case 198 -> 203;
            case 199 -> 202;
            case 200 -> 149;
            case 201 -> 90;
            case 202 -> 135;
            case 203 -> 122;
            case 204 -> 46;
            case 205 -> 55;
            case 206 -> 54;
            case 207 -> 11;
            case 208 -> 40;
            case 209 -> 107;
            case 210 -> 230;
            case 211 -> 91;
            case 212 -> 217;
            case 213 -> 162;
            case 214 -> 180;
            case 215 -> 137;
            case 216 -> 155;
            case 217 -> 43;
            case 218 -> 226;
            case 219 -> 138;
            case 220 -> 237;
            case 221 -> 144;
            case 222 -> 188;
            case 223 -> 161;
            case 224 -> 229;
            case 225 -> 87;
            case 226 -> 84;
            case 227 -> 246;
            case 228 -> 167;
            case 229 -> 99;
            case 230 -> 198;
            case 231 -> 125;
            case 232 -> 215;
            case 233 -> 165;
            case 234 -> 255;
            case 235 -> 206;
            case 236 -> 210;
            case 237 -> 214;
            case 238 -> 38;
            case 239 -> 47;
            case 240 -> 119;
            case 241 -> 146;
            case 242 -> 129;
            case 243 -> 56;
            case 244 -> 241;
            case 245 -> 108;
            case 246 -> 164;
            case 247 -> 116;
            case 248 -> 191;
            case 249 -> 173;
            case 250 -> 233;
            case 251 -> 185;
            case 252 -> 113;
            case 253 -> 242;
            case 254 -> 234;
            default -> 42;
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

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1256) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   public static enum Inner_b {
      s(),
      i(),
      F(),
      n;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "!IV:\u0006.LS3\u001dL";
         int var5 = "!IV:\u0006.LS3\u001dL".length();
         char var2 = 4;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_2 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 104;
                        case 1 -> 13;
                        case 2 -> 26;
                        case 3 -> 127;
                        case 4 -> 88;
                        case 5 -> 8;
                        default -> 8;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var30 = var22;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "=CI*\bXG:Y_;\u0005:H[;\u0001";
                     var5 = "=CI*\bXG:Y_;\u0005:H[;\u0001".length();
                     var2 = 11;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static record Inner_k(long z, byte[] m) {
      public long track() {
         return this.z;
      }

      public byte[] data() {
         return this.m;
      }
   }
}
