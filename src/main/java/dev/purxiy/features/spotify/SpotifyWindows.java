package dev.purxiy.features.spotify;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public final class SpotifyWindows {
   private static final long V;
   private static final SpotifyWindows r;
   private final boolean d;
   private final ConcurrentLinkedQueue<SpotifyHelper_R> M;
   private final ConcurrentLinkedQueue<SpotifyHelper_R> E;
   private final Object J;
   @Nullable
   private volatile SpotifyISO885916 e;
   @Nullable
   private volatile SpotifyWindows.z s;
   private volatile SpotifyWindows.q F;
   private volatile boolean X;
   private volatile long n;
   private volatile long C;
   private volatile float o;
   private volatile boolean R;
   private volatile float h;
   @Nullable
   private volatile String W;
   @Nullable
   private Consumer<String> b;
   private Thread p;
   private Thread U;
   private volatile boolean G;
   private static final String[] a;
   private static final String[] c;
   private static final long[] f;
   private static final Long[] g;

   private SpotifyWindows(long var1) {
      String var3 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      this.d = var3.startsWith("windows");
      this.M = new ConcurrentLinkedQueue<>();
      this.E = new ConcurrentLinkedQueue<>();
      this.J = new Object();
      this.F = SpotifyWindows.q.o;
      this.X = true;
      this.o = -1.0F;
   }

   public static SpotifyWindows get() {
      return r;
   }

   public boolean supported() {
      return this.d;
   }

   public SpotifyWindows.q health() {
      return this.d ? this.F : SpotifyWindows.q.E;
   }

   public void logTo(Consumer<String> var1) {
      this.b = var1;
   }

   public void spotifyOnly(boolean var1) {
      this.X = var1;
   }

   public void keepAlive(boolean var1) {
      long var2 = 134734521107203L;
      long var4 = var2 ^ 113837512434593L;
      if (!this.G && this.d) {
         long var6 = System.nanoTime();
         boolean var8 = var6 > this.n;
         this.n = var6 + 4000000000L;
         if (var1) {
            this.C = var6 + 4000000000L;
         }

         if (this.p == null) {
            this.q(var4);
         } else if (var8) {
            synchronized (this.J) {
               this.J.notifyAll();
            }
         }
      }
   }

   @Nullable
   public SpotifyISO885916 state() {
      return this.e;
   }

   @Nullable
   public SpotifyWindows.z artwork() {
      return this.s;
   }

   public float volume() {
      return this.o;
   }

   public boolean muted() {
      return this.R;
   }

   public float peak() {
      return this.h;
   }

   @Nullable
   public String lastError() {
      return this.W;
   }

   public void send(SpotifyHelper_R var1) {
      if (!this.G && this.d) {
         if (!(var1 instanceof SpotifyHelper_R.e) && !(var1 instanceof SpotifyHelper_R.x)) {
            this.M.add(var1);
         } else {
            this.E.add(var1);
         }

         synchronized (this.J) {
            this.J.notifyAll();
         }
      }
   }

   private synchronized void q(long var1) {
      long var10001 = var1 ^ 20996846390945L;
      int var3 = (int)((var1 ^ 20996846390945L) >>> 32);
      int var4 = (int)((var1 ^ 20996846390945L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      boolean var8 = false;
      if (this.p == null) {
         Runnable var9 = () -> this.j(var1);
         this.p = dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var9, "Purxiy Media");
         this.p.setDaemon(true);
         this.p.start();
         Runnable var10 = () -> this.s(var3, var4, (short)var5);
         this.U = dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var10, "Purxiy Audio");
         this.U.setDaemon(true);
         this.U.start();
      }
   }

   private boolean v(long var1) {
      boolean var3 = false;
      return System.nanoTime() < this.n;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void y(long var1, long var3) {
      long var5 = var3 ^ 96776456083058L;
      Object var8 = this.J;
      synchronized (this.J){} // $VF: monitorenter 
      boolean var7 = false;

      try {
         try {
            label58: {
               SpotifyWindows var10000;
               var10000 = this;
               label52:
               if (!var7) {
                  if (!this.M.isEmpty()) {
                     var10000 = this;
                     if (var7) {
                        break label52;
                     }

                     if (this.v(var5)) {
                        break label58;
                     }
                  }

                  var10000 = this;
               }

               var10000.J.wait(this.v(var5) ? var1 : a(18740, 7256884414964503123L ^ var3));
            }
         } catch (InterruptedException var13) {
            Thread.currentThread().interrupt();
         }
      } finally {
      }
   }

   private void j(long param1) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 1
      // 001: dup2
      // 002: ldc2_w 132011320668195
      // 005: lxor
      // 006: lstore 3
      // 007: dup2
      // 008: ldc2_w 98839324742480
      // 00b: lxor
      // 00c: lstore 5
      // 00e: dup2
      // 00f: ldc2_w 35273519294033
      // 012: lxor
      // 013: lstore 7
      // 015: pop2
      // 016: bipush 0
      // 017: new dev/purxiy/features/spotify/i
      // 01a: dup
      // 01b: invokespecial dev/purxiy/features/spotify/i.<init> ()V
      // 01e: astore 10
      // 020: istore 9
      // 022: lconst_0
      // 023: lstore 11
      // 025: lconst_0
      // 026: lstore 13
      // 028: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 02b: invokevirtual java/lang/Thread.isInterrupted ()Z
      // 02e: ifne 201
      // 031: iload 9
      // 033: ifne 20f
      // 036: aload 0
      // 037: iload 9
      // 039: lload 1
      // 03a: lconst_0
      // 03b: lcmp
      // 03c: iflt 04d
      // 03f: ifne 04b
      // 042: lload 7
      // 044: invokevirtual dev/purxiy/features/spotify/o.v (J)Z
      // 047: ifne 088
      // 04a: aload 0
      // 04b: iload 9
      // 04d: lload 1
      // 04e: lconst_1
      // 04f: lcmp
      // 050: iflt 071
      // 053: ifne 06e
      // 056: aconst_null
      // 057: putfield dev/purxiy/features/spotify/o.e Ldev/purxiy/features/spotify/k;
      // 05a: aload 10
      // 05c: lload 1
      // 05d: lconst_0
      // 05e: lcmp
      // 05f: ifle 06a
      // 062: invokevirtual dev/purxiy/features/spotify/i.open ()Z
      // 065: ifeq 06d
      // 068: aload 10
      // 06a: invokevirtual dev/purxiy/features/spotify/i.close ()V
      // 06d: aload 0
      // 06e: sipush 3597
      // 071: ldc2_w 7751100486502950223
      // 074: lload 1
      // 075: lxor
      // 076: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 079: lload 3
      // 07a: invokevirtual dev/purxiy/features/spotify/o.y (JJ)V
      // 07d: iload 9
      // 07f: lload 1
      // 080: lconst_0
      // 081: lcmp
      // 082: ifle 02e
      // 085: ifeq 028
      // 088: invokestatic java/lang/System.nanoTime ()J
      // 08b: lstore 15
      // 08d: aload 10
      // 08f: invokevirtual dev/purxiy/features/spotify/i.open ()Z
      // 092: iload 9
      // 094: ifne 0d0
      // 097: ifne 0cf
      // 09a: lload 15
      // 09c: lload 13
      // 09e: lcmp
      // 09f: lload 1
      // 0a0: lconst_1
      // 0a1: lcmp
      // 0a2: ifle 0c0
      // 0a5: ifge 0c3
      // 0a8: aload 0
      // 0a9: lload 1
      // 0aa: lconst_1
      // 0ab: lcmp
      // 0ac: iflt 0c9
      // 0af: sipush 7224
      // 0b2: ldc2_w 7281282104302843765
      // 0b5: lload 1
      // 0b6: lxor
      // 0b7: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 0ba: lload 3
      // 0bb: invokevirtual dev/purxiy/features/spotify/o.y (JJ)V
      // 0be: iload 9
      // 0c0: ifeq 028
      // 0c3: aload 10
      // 0c5: invokevirtual dev/purxiy/features/spotify/i.start ()V
      // 0c8: aload 0
      // 0c9: getstatic dev/purxiy/features/spotify/o$q.I Ldev/purxiy/features/spotify/o$q;
      // 0cc: putfield dev/purxiy/features/spotify/o.F Ldev/purxiy/features/spotify/o$q;
      // 0cf: bipush 0
      // 0d0: istore 17
      // 0d2: aload 0
      // 0d3: getfield dev/purxiy/features/spotify/o.M Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 0d6: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.poll ()Ljava/lang/Object;
      // 0d9: checkcast dev/purxiy/features/spotify/r
      // 0dc: dup
      // 0dd: astore 18
      // 0df: ifnull 0fd
      // 0e2: iload 9
      // 0e4: lload 1
      // 0e5: lconst_1
      // 0e6: lcmp
      // 0e7: iflt 0fa
      // 0ea: ifne 118
      // 0ed: aload 10
      // 0ef: aload 18
      // 0f1: invokevirtual dev/purxiy/features/spotify/i.send (Ldev/purxiy/features/spotify/r;)Z
      // 0f4: pop
      // 0f5: iload 9
      // 0f7: bipush 1
      // 0f8: istore 17
      // 0fa: ifeq 0d2
      // 0fd: lload 1
      // 0fe: lconst_1
      // 0ff: lcmp
      // 100: ifle 118
      // 103: iload 17
      // 105: ifeq 118
      // 108: lload 15
      // 10a: sipush 13838
      // 10d: ldc2_w 6425450356487298370
      // 110: lload 1
      // 111: lxor
      // 112: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 115: ladd
      // 116: lstore 11
      // 118: aload 10
      // 11a: aload 0
      // 11b: getfield dev/purxiy/features/spotify/o.X Z
      // 11e: iload 17
      // 120: invokevirtual dev/purxiy/features/spotify/i.poll (ZZ)Ldev/purxiy/features/spotify/k;
      // 123: astore 19
      // 125: iload 9
      // 127: aload 10
      // 129: getfield dev/purxiy/features/spotify/i.U [B
      // 12c: astore 20
      // 12e: ifne 169
      // 131: aload 20
      // 133: ifnull 153
      // 136: aload 19
      // 138: ifnull 153
      // 13b: aload 10
      // 13d: aconst_null
      // 13e: putfield dev/purxiy/features/spotify/i.U [B
      // 141: aload 0
      // 142: new dev/purxiy/features/spotify/o$z
      // 145: dup
      // 146: aload 19
      // 148: invokevirtual dev/purxiy/features/spotify/k.track ()J
      // 14b: aload 20
      // 14d: invokespecial dev/purxiy/features/spotify/o$z.<init> (J[B)V
      // 150: putfield dev/purxiy/features/spotify/o.s Ldev/purxiy/features/spotify/o$z;
      // 153: aload 0
      // 154: lload 1
      // 155: lconst_0
      // 156: lcmp
      // 157: ifle 165
      // 15a: aload 19
      // 15c: iload 9
      // 15e: ifne 188
      // 161: putfield dev/purxiy/features/spotify/o.e Ldev/purxiy/features/spotify/k;
      // 164: aload 0
      // 165: aconst_null
      // 166: putfield dev/purxiy/features/spotify/o.W Ljava/lang/String;
      // 169: aload 0
      // 16a: lload 15
      // 16c: lload 1
      // 16d: lconst_0
      // 16e: lcmp
      // 16f: iflt 183
      // 172: lload 11
      // 174: lcmp
      // 175: ifge 186
      // 178: sipush 7444
      // 17b: ldc2_w 4980348805797787223
      // 17e: lload 1
      // 17f: lxor
      // 180: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 183: goto 1a4
      // 186: aload 19
      // 188: ifnonnull 199
      // 18b: sipush 10515
      // 18e: ldc2_w 1165606200518672979
      // 191: lload 1
      // 192: lxor
      // 193: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 196: goto 1a4
      // 199: sipush 19313
      // 19c: ldc2_w 4115370796304326708
      // 19f: lload 1
      // 1a0: lxor
      // 1a1: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 1a4: lload 3
      // 1a5: invokevirtual dev/purxiy/features/spotify/o.y (JJ)V
      // 1a8: goto 1fc
      // 1ab: astore 17
      // 1ad: aload 0
      // 1ae: ldc_w 582868290
      // 1b1: sipush -8548
      // 1b4: i2c
      // 1b5: isub
      // 1b6: ldc_w 582737220
      // 1b9: sipush -3588
      // 1bc: i2c
      // 1bd: iadd
      // 1be: lload 1
      // 1bf: l2i
      // 1c0: invokestatic dev/purxiy/features/spotify/o.a (III)Ljava/lang/String;
      // 1c3: lload 5
      // 1c5: aload 17
      // 1c7: invokevirtual dev/purxiy/features/spotify/o.L (Ljava/lang/String;JLjava/lang/Throwable;)V
      // 1ca: aload 0
      // 1cb: aconst_null
      // 1cc: putfield dev/purxiy/features/spotify/o.e Ldev/purxiy/features/spotify/k;
      // 1cf: aload 10
      // 1d1: invokevirtual dev/purxiy/features/spotify/i.close ()V
      // 1d4: aload 0
      // 1d5: getstatic dev/purxiy/features/spotify/o$q.u Ldev/purxiy/features/spotify/o$q;
      // 1d8: putfield dev/purxiy/features/spotify/o.F Ldev/purxiy/features/spotify/o$q;
      // 1db: invokestatic java/lang/System.nanoTime ()J
      // 1de: sipush 30652
      // 1e1: ldc2_w 3797544305667398899
      // 1e4: lload 1
      // 1e5: lxor
      // 1e6: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 1e9: ladd
      // 1ea: lstore 13
      // 1ec: aload 0
      // 1ed: sipush 3597
      // 1f0: ldc2_w 7751100486502950223
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 1f8: lload 3
      // 1f9: invokevirtual dev/purxiy/features/spotify/o.y (JJ)V
      // 1fc: iload 9
      // 1fe: ifeq 028
      // 201: aload 10
      // 203: lload 1
      // 204: lconst_0
      // 205: lcmp
      // 206: ifle 05c
      // 209: invokevirtual dev/purxiy/features/spotify/i.close ()V
      // 20c: invokestatic dev/purxiy/features/spotify/w.endThread ()V
      // 20f: goto 21f
      // 212: astore 21
      // 214: aload 10
      // 216: invokevirtual dev/purxiy/features/spotify/i.close ()V
      // 219: invokestatic dev/purxiy/features/spotify/w.endThread ()V
      // 21c: aload 21
      // 21e: athrow
      // 21f: return
   }

   private void s(int param1, int param2, short param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: lstore 4
      // 019: lload 4
      // 01b: dup2
      // 01c: ldc2_w 67131232141571
      // 01f: lxor
      // 020: lstore 6
      // 022: dup2
      // 023: ldc2_w 75858358301698
      // 026: lxor
      // 027: lstore 8
      // 029: pop2
      // 02a: bipush 0
      // 02b: new dev/purxiy/features/spotify/s
      // 02e: dup
      // 02f: invokespecial dev/purxiy/features/spotify/s.<init> ()V
      // 032: astore 11
      // 034: istore 10
      // 036: lconst_0
      // 037: lstore 12
      // 039: lconst_0
      // 03a: lstore 14
      // 03c: ldc ""
      // 03e: astore 16
      // 040: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 043: invokevirtual java/lang/Thread.isInterrupted ()Z
      // 046: ifne 2c5
      // 049: iload 10
      // 04b: ifne 2d1
      // 04e: aload 0
      // 04f: iload 10
      // 051: iload 1
      // 052: iflt 069
      // 055: ifne 067
      // 058: lload 8
      // 05a: invokevirtual dev/purxiy/features/spotify/o.v (J)Z
      // 05d: ifne 09e
      // 060: aload 0
      // 061: ldc -1.0
      // 063: putfield dev/purxiy/features/spotify/o.o F
      // 066: aload 0
      // 067: iload 10
      // 069: iload 2
      // 06a: ifle 089
      // 06d: ifne 086
      // 070: fconst_0
      // 071: putfield dev/purxiy/features/spotify/o.h F
      // 074: aload 11
      // 076: iload 3
      // 077: ifgt 082
      // 07a: invokevirtual dev/purxiy/features/spotify/s.open ()Z
      // 07d: ifeq 085
      // 080: aload 11
      // 082: invokevirtual dev/purxiy/features/spotify/s.close ()V
      // 085: aload 0
      // 086: sipush 3597
      // 089: ldc2_w 7750998671607740188
      // 08c: lload 4
      // 08e: lxor
      // 08f: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 092: invokevirtual dev/purxiy/features/spotify/o.Y (J)V
      // 095: iload 10
      // 097: iload 3
      // 098: ifgt 046
      // 09b: ifeq 040
      // 09e: invokestatic java/lang/System.nanoTime ()J
      // 0a1: lstore 17
      // 0a3: aload 11
      // 0a5: iload 10
      // 0a7: ifne 0b2
      // 0aa: invokevirtual dev/purxiy/features/spotify/s.open ()Z
      // 0ad: ifne 0b5
      // 0b0: aload 11
      // 0b2: invokevirtual dev/purxiy/features/spotify/s.start ()V
      // 0b5: aload 0
      // 0b6: getfield dev/purxiy/features/spotify/o.e Ldev/purxiy/features/spotify/k;
      // 0b9: astore 19
      // 0bb: aload 19
      // 0bd: iload 10
      // 0bf: ifne 0cc
      // 0c2: ifnonnull 0ca
      // 0c5: ldc ""
      // 0c7: goto 0cf
      // 0ca: aload 19
      // 0cc: invokevirtual dev/purxiy/features/spotify/k.app ()Ljava/lang/String;
      // 0cf: astore 20
      // 0d1: iload 10
      // 0d3: iload 3
      // 0d4: ifgt 0e5
      // 0d7: ifne 121
      // 0da: aload 20
      // 0dc: iload 2
      // 0dd: iflt 115
      // 0e0: aload 16
      // 0e2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e5: ifeq 113
      // 0e8: lload 17
      // 0ea: iload 10
      // 0ec: iload 2
      // 0ed: iflt 128
      // 0f0: ifne 123
      // 0f3: lload 12
      // 0f5: lcmp
      // 0f6: ifgt 113
      // 0f9: aload 11
      // 0fb: iload 10
      // 0fd: ifne 157
      // 100: invokevirtual dev/purxiy/features/spotify/s.found ()Z
      // 103: ifeq 150
      // 106: aload 11
      // 108: iload 10
      // 10a: ifne 157
      // 10d: invokevirtual dev/purxiy/features/spotify/s.alive ()Z
      // 110: ifne 150
      // 113: aload 20
      // 115: astore 16
      // 117: aload 11
      // 119: aload 20
      // 11b: invokestatic dev/purxiy/features/spotify/o.executables (Ljava/lang/String;)Ljava/util/Set;
      // 11e: invokevirtual dev/purxiy/features/spotify/s.find (Ljava/util/Set;)V
      // 121: lload 17
      // 123: aload 11
      // 125: invokevirtual dev/purxiy/features/spotify/s.found ()Z
      // 128: iload 3
      // 129: ifge 141
      // 12c: ifeq 13e
      // 12f: sipush 11480
      // 132: ldc2_w 2796101150748087745
      // 135: lload 4
      // 137: lxor
      // 138: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 13b: goto 14a
      // 13e: sipush 29445
      // 141: ldc2_w 7668117365903477265
      // 144: lload 4
      // 146: lxor
      // 147: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 14a: ladd
      // 14b: lstore 12
      // 14d: lconst_0
      // 14e: lstore 14
      // 150: aload 0
      // 151: getfield dev/purxiy/features/spotify/o.E Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 154: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.poll ()Ljava/lang/Object;
      // 157: checkcast dev/purxiy/features/spotify/r
      // 15a: dup
      // 15b: astore 21
      // 15d: ifnull 1e6
      // 160: aload 21
      // 162: iload 10
      // 164: ifne 15d
      // 167: iload 10
      // 169: iload 3
      // 16a: ifge 164
      // 16d: iload 2
      // 16e: ifle 1a9
      // 171: ifne 1a7
      // 174: instanceof dev/purxiy/features/spotify/r$e
      // 177: ifeq 1a5
      // 17a: aload 21
      // 17c: checkcast dev/purxiy/features/spotify/r$e
      // 17f: astore 22
      // 181: iload 2
      // 182: ifle 1e1
      // 185: iload 10
      // 187: aload 11
      // 189: aload 22
      // 18b: invokevirtual dev/purxiy/features/spotify/r$e.level ()F
      // 18e: invokevirtual dev/purxiy/features/spotify/s.setVolume (F)V
      // 191: aload 0
      // 192: fconst_0
      // 193: fconst_1
      // 194: aload 22
      // 196: invokevirtual dev/purxiy/features/spotify/r$e.level ()F
      // 199: invokestatic java/lang/Math.min (FF)F
      // 19c: invokestatic java/lang/Math.max (FF)F
      // 19f: putfield dev/purxiy/features/spotify/o.o F
      // 1a2: ifeq 1d0
      // 1a5: aload 21
      // 1a7: iload 10
      // 1a9: ifne 1b8
      // 1ac: instanceof dev/purxiy/features/spotify/r$x
      // 1af: iload 3
      // 1b0: ifgt 1e3
      // 1b3: ifeq 1d0
      // 1b6: aload 21
      // 1b8: checkcast dev/purxiy/features/spotify/r$x
      // 1bb: astore 23
      // 1bd: aload 11
      // 1bf: aload 23
      // 1c1: invokevirtual dev/purxiy/features/spotify/r$x.muted ()Z
      // 1c4: invokevirtual dev/purxiy/features/spotify/s.setMuted (Z)V
      // 1c7: aload 0
      // 1c8: aload 23
      // 1ca: invokevirtual dev/purxiy/features/spotify/r$x.muted ()Z
      // 1cd: putfield dev/purxiy/features/spotify/o.R Z
      // 1d0: lload 17
      // 1d2: sipush 10462
      // 1d5: ldc2_w 3498678447391609291
      // 1d8: lload 4
      // 1da: lxor
      // 1db: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 1de: ladd
      // 1df: lstore 14
      // 1e1: iload 10
      // 1e3: ifeq 150
      // 1e6: iload 2
      // 1e7: ifle 160
      // 1ea: lload 17
      // 1ec: lload 14
      // 1ee: iload 10
      // 1f0: ifne 220
      // 1f3: lcmp
      // 1f4: ifle 21a
      // 1f7: lload 17
      // 1f9: sipush 786
      // 1fc: ldc2_w 7759548360783608320
      // 1ff: lload 4
      // 201: lxor
      // 202: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 205: ladd
      // 206: lstore 14
      // 208: aload 0
      // 209: aload 11
      // 20b: invokevirtual dev/purxiy/features/spotify/s.volume ()F
      // 20e: putfield dev/purxiy/features/spotify/o.o F
      // 211: aload 0
      // 212: aload 11
      // 214: invokevirtual dev/purxiy/features/spotify/s.muted ()Z
      // 217: putfield dev/purxiy/features/spotify/o.R Z
      // 21a: lload 17
      // 21c: aload 0
      // 21d: getfield dev/purxiy/features/spotify/o.C J
      // 220: lcmp
      // 221: ifge 23f
      // 224: aload 19
      // 226: iload 10
      // 228: ifne 230
      // 22b: ifnull 23f
      // 22e: aload 19
      // 230: invokevirtual dev/purxiy/features/spotify/k.playing ()Z
      // 233: iload 10
      // 235: ifne 23c
      // 238: ifeq 23f
      // 23b: bipush 1
      // 23c: goto 240
      // 23f: bipush 0
      // 240: istore 22
      // 242: aload 0
      // 243: iload 22
      // 245: ifeq 250
      // 248: aload 11
      // 24a: invokevirtual dev/purxiy/features/spotify/s.peak ()F
      // 24d: goto 251
      // 250: fconst_0
      // 251: putfield dev/purxiy/features/spotify/o.h F
      // 254: aload 0
      // 255: iload 22
      // 257: iload 3
      // 258: ifgt 270
      // 25b: ifeq 26d
      // 25e: sipush 22820
      // 261: ldc2_w 7542102963719594046
      // 264: lload 4
      // 266: lxor
      // 267: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 26a: goto 279
      // 26d: sipush 11817
      // 270: ldc2_w 4446265005543888690
      // 273: lload 4
      // 275: lxor
      // 276: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 279: invokevirtual dev/purxiy/features/spotify/o.Y (J)V
      // 27c: goto 2c0
      // 27f: astore 19
      // 281: aload 0
      // 282: ldc_w -984204630
      // 285: sipush -12877
      // 288: i2c
      // 289: ineg
      // 28a: iadd
      // 28b: ldc_w 984204630
      // 28e: sipush -6197
      // 291: i2c
      // 292: iadd
      // 293: lload 4
      // 295: l2i
      // 296: invokestatic dev/purxiy/features/spotify/o.a (III)Ljava/lang/String;
      // 299: lload 6
      // 29b: aload 19
      // 29d: invokevirtual dev/purxiy/features/spotify/o.L (Ljava/lang/String;JLjava/lang/Throwable;)V
      // 2a0: aload 11
      // 2a2: invokevirtual dev/purxiy/features/spotify/s.close ()V
      // 2a5: aload 0
      // 2a6: ldc -1.0
      // 2a8: putfield dev/purxiy/features/spotify/o.o F
      // 2ab: aload 0
      // 2ac: fconst_0
      // 2ad: putfield dev/purxiy/features/spotify/o.h F
      // 2b0: aload 0
      // 2b1: sipush 26747
      // 2b4: ldc2_w 2947492600960766310
      // 2b7: lload 4
      // 2b9: lxor
      // 2ba: invokestatic dev/purxiy/features/spotify/o.a (IJ)J
      // 2bd: invokevirtual dev/purxiy/features/spotify/o.Y (J)V
      // 2c0: iload 10
      // 2c2: ifeq 040
      // 2c5: aload 11
      // 2c7: iload 3
      // 2c8: ifgt 076
      // 2cb: invokevirtual dev/purxiy/features/spotify/s.close ()V
      // 2ce: invokestatic dev/purxiy/features/spotify/w.endThread ()V
      // 2d1: goto 2e1
      // 2d4: astore 24
      // 2d6: aload 11
      // 2d8: invokevirtual dev/purxiy/features/spotify/s.close ()V
      // 2db: invokestatic dev/purxiy/features/spotify/w.endThread ()V
      // 2de: aload 24
      // 2e0: athrow
      // 2e1: return
   }

   static Set<String> executables(String var0) {
      long var1 = 102883182167569L;
      HashSet var3 = new HashSet();
      if (var0.isEmpty()) {
         return var3;
      } else {
         String var4 = var0.toLowerCase(Locale.ROOT);
         if (SpotifyRequestAsync.isSpotify(var4)) {
            var3.add("spotify.exe");
         }

         int var6 = -1535616120 - -((char)-22173);
         int var8 = 1535616120 - (char)-18228;
         int var10 = (int)var1;
         if (var4.endsWith(".exe")) {
            var3.add(var4.substring(Math.max(var4.lastIndexOf(92), var4.lastIndexOf(47)) + 1));
         }

         int var5 = var4.lastIndexOf(33);
         String var7 = var5 >= 0 ? var4.substring(var5 + 1) : var4;
         var8 = -1535616120 - -((char)-22178);
         var10 = -1535616120 - -((char)-3296);
         var3.add(var7 + ".exe");
         return var3;
      }
   }

   private void Y(long var1) {
      try {
         Thread.sleep(var1);
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
      }
   }

   private void L(String var1, long var2, Throwable var4) {
      String var6;
      label23: {
         boolean var5 = false;
         boolean var10000 = false;
         var6 = var1 + a(-261353580 + -24981, 261353580 + (char)-30360, (int)var2) + var4;
         if (var2 > 0L) {
            if (false) {
               break label23;
            }

            var10000 = var6.equals(this.W);
         }

         if (var10000) {
            return;
         }

         this.W = var6;
      }

      if (this.b != null) {
         this.b.accept(var6);
      }
   }

   void closeOwned() {
      long var1 = 74127671435162L;
      this.G = true;
      this.n = this.C = 0L;
      this.M.clear();
      this.E.clear();
      if (this.p != null) {
         this.p.interrupt();
      }

      if (this.U != null) {
         this.U.interrupt();
      }

      synchronized (this.J) {
         this.J.notifyAll();
      }

      for (Thread var6 : new Thread[]{this.p, this.U}) {
         if (var6 != null) {
            try {
               var6.join(6000L);
            } catch (InterruptedException var8) {
               Thread.currentThread().interrupt();
               throw new IllegalStateException("Media shutdown interrupted");
            }

            if (var6.isAlive()) {
               int var11 = -830852730 + -21536;
               int var12 = -830852730 + -19116;
               int var13 = (int)var1;
               throw new IllegalStateException("Media worker did not stop");
            }
         }
      }

      this.p = this.U = null;
      this.e = null;
      this.s = null;
      this.b = null;
   }
   static {
      long var13 = 57166979821075L;
      long var15 = var13 ^ 14302244352815L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "+}¼z\u008bÎ\u0005Úúës\u009cb\u0085I\u008d\u0014B\\zg\u008e\rú^\f\u009fÃ\u0082®\u0090>8\u0094÷K+u\u001aÞJ\u0002\u009c\\\u0012ûF¦\u0080\u001e\u0010¹ ÆoË¨*x°\u000eë7\u0013í\u0002|\u0081\u000b\u007f0ÄyæV¯\u0006w\n7\u0007Ë´\u008c\u0090\u008e9·\u0004¹[ý²\fý\u009aÎ\u0085\u0019[\t4ÁÒÿH\u0005p|~HÝ\u0007¹¸\u0099Bj2ò";
      int var10 = "+}¼z\u008bÎ\u0005Úúës\u009cb\u0085I\u008d\u0014B\\zg\u008e\rú^\f\u009fÃ\u0082®\u0090>8\u0094÷K+u\u001aÞJ\u0002\u009c\\\u0012ûF¦\u0080\u001e\u0010¹ ÆoË¨*x°\u000eë7\u0013í\u0002|\u0081\u000b\u007f0ÄyæV¯\u0006w\n7\u0007Ë´\u008c\u0090\u008e9·\u0004¹[ý²\fý\u009aÎ\u0085\u0019[\t4ÁÒÿH\u0005p|~HÝ\u0007¹¸\u0099Bj2ò"
         .length();
      char var7 = 25;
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
                     case 0 -> 41;
                     case 1 -> 16;
                     case 2 -> 124;
                     case 3 -> 119;
                     case 4 -> 26;
                     case 5 -> 11;
                     default -> 13;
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
                     String var2 = "e\f\u0016p\u001c¤eÌY+\u0090\u0000ùø`\u00014³Ïc0Ü|°(ç¥\u0003qw\u0002þhªÓK\u0088Á >=´s\u0093\u001b\u009dWF?6ßKêÏÍI&Í\u0082ÈñA±Ñ9\u001câá\u0084y2Edµ\u0080óá\u001d³Ûjj\u009dù\u009e·\u001e\u00010\u008dðfÊÚòÛk¯Iû@2È\u0090\u0010-I§\r-Ñä";
                     int var3 = "e\f\u0016p\u001c¤eÌY+\u0090\u0000ùø`\u00014³Ïc0Ü|°(ç¥\u0003qw\u0002þhªÓK\u0088Á >=´s\u0093\u001b\u009dWF?6ßKêÏÍI&Í\u0082ÈñA±Ñ9\u001câá\u0084y2Edµ\u0080óá\u001d³Ûjj\u009dù\u009e·\u001e\u00010\u008dðfÊÚòÛk¯Iû@2È\u0090\u0010-I§\r-Ñä"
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
                                    f = var4;
                                    g = new Long[16];
                                    V = a(7233, var13 ^ 4555073586425292105L);
                                    r = new SpotifyWindows(var15);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "E\u001d\u0099Ô÷Ûd\nk\u0091)Ý¨\u0098ôä";
                                 var3 = "E\u001d\u0099Ô÷Ûd\nk\u0091)Ý¨\u0098ôä".length();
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

                  var8 = "Å\u0011E÷´\u0004$\u0087N)";
                  var10 = "Å\u0011E÷´\u0004$\u0087N)".length();
                  var7 = 5;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -15620) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 119;
            case 1 -> 85;
            case 2 -> 241;
            case 3 -> 254;
            case 4 -> 44;
            case 5 -> 242;
            case 6 -> 58;
            case 7 -> 64;
            case 8 -> 47;
            case 9 -> 248;
            case 10 -> 195;
            case 11 -> 13;
            case 12 -> 137;
            case 13 -> 150;
            case 14 -> 68;
            case 15 -> 217;
            case 16 -> 229;
            case 17 -> 194;
            case 18 -> 11;
            case 19 -> 172;
            case 20 -> 126;
            case 21 -> 180;
            case 22 -> 206;
            case 23 -> 74;
            case 24 -> 105;
            case 25 -> 106;
            case 26 -> 226;
            case 27 -> 193;
            case 28 -> 83;
            case 29 -> 249;
            case 30 -> 152;
            case 31 -> 87;
            case 32 -> 2;
            case 33 -> 52;
            case 34 -> 71;
            case 35 -> 130;
            case 36 -> 98;
            case 37 -> 51;
            case 38 -> 232;
            case 39 -> 62;
            case 40 -> 16;
            case 41 -> 76;
            case 42 -> 162;
            case 43 -> 50;
            case 44 -> 223;
            case 45 -> 153;
            case 46 -> 167;
            case 47 -> 102;
            case 48 -> 205;
            case 49 -> 219;
            case 50 -> 231;
            case 51 -> 90;
            case 52 -> 253;
            case 53 -> 59;
            case 54 -> 4;
            case 55 -> 112;
            case 56 -> 237;
            case 57 -> 122;
            case 58 -> 156;
            case 59 -> 21;
            case 60 -> 18;
            case 61 -> 118;
            case 62 -> 25;
            case 63 -> 78;
            case 64 -> 61;
            case 65 -> 176;
            case 66 -> 233;
            case 67 -> 96;
            case 68 -> 197;
            case 69 -> 39;
            case 70 -> 174;
            case 71 -> 169;
            case 72 -> 178;
            case 73 -> 165;
            case 74 -> 187;
            case 75 -> 72;
            case 76 -> 95;
            case 77 -> 160;
            case 78 -> 5;
            case 79 -> 24;
            case 80 -> 186;
            case 81 -> 109;
            case 82 -> 157;
            case 83 -> 82;
            case 84 -> 20;
            case 85 -> 101;
            case 86 -> 147;
            case 87 -> 55;
            case 88 -> 103;
            case 89 -> 234;
            case 90 -> 189;
            case 91 -> 252;
            case 92 -> 7;
            case 93 -> 1;
            case 94 -> 10;
            case 95 -> 170;
            case 96 -> 100;
            case 97 -> 89;
            case 98 -> 75;
            case 99 -> 57;
            case 100 -> 210;
            case 101 -> 244;
            case 102 -> 91;
            case 103 -> 146;
            case 104 -> 188;
            case 105 -> 70;
            case 106 -> 88;
            case 107 -> 113;
            case 108 -> 38;
            case 109 -> 54;
            case 110 -> 3;
            case 111 -> 246;
            case 112 -> 67;
            case 113 -> 211;
            case 114 -> 81;
            case 115 -> 79;
            case 116 -> 212;
            case 117 -> 30;
            case 118 -> 23;
            case 119 -> 92;
            case 120 -> 40;
            case 121 -> 200;
            case 122 -> 214;
            case 123 -> 151;
            case 124 -> 84;
            case 125 -> 34;
            case 126 -> 228;
            case 127 -> 28;
            case 128 -> 63;
            case 129 -> 238;
            case 130 -> 236;
            case 131 -> 66;
            case 132 -> 227;
            case 133 -> 199;
            case 134 -> 207;
            case 135 -> 185;
            case 136 -> 198;
            case 137 -> 142;
            case 138 -> 0;
            case 139 -> 209;
            case 140 -> 29;
            case 141 -> 131;
            case 142 -> 117;
            case 143 -> 230;
            case 144 -> 255;
            case 145 -> 166;
            case 146 -> 168;
            case 147 -> 69;
            case 148 -> 110;
            case 149 -> 65;
            case 150 -> 60;
            case 151 -> 73;
            case 152 -> 138;
            case 153 -> 36;
            case 154 -> 182;
            case 155 -> 94;
            case 156 -> 235;
            case 157 -> 15;
            case 158 -> 171;
            case 159 -> 134;
            case 160 -> 43;
            case 161 -> 93;
            case 162 -> 133;
            case 163 -> 183;
            case 164 -> 245;
            case 165 -> 127;
            case 166 -> 132;
            case 167 -> 144;
            case 168 -> 107;
            case 169 -> 42;
            case 170 -> 31;
            case 171 -> 149;
            case 172 -> 136;
            case 173 -> 53;
            case 174 -> 56;
            case 175 -> 104;
            case 176 -> 177;
            case 177 -> 17;
            case 178 -> 240;
            case 179 -> 32;
            case 180 -> 250;
            case 181 -> 37;
            case 182 -> 120;
            case 183 -> 19;
            case 184 -> 27;
            case 185 -> 14;
            case 186 -> 225;
            case 187 -> 161;
            case 188 -> 33;
            case 189 -> 181;
            case 190 -> 116;
            case 191 -> 163;
            case 192 -> 108;
            case 193 -> 129;
            case 194 -> 139;
            case 195 -> 140;
            case 196 -> 192;
            case 197 -> 218;
            case 198 -> 128;
            case 199 -> 145;
            case 200 -> 80;
            case 201 -> 49;
            case 202 -> 41;
            case 203 -> 97;
            case 204 -> 125;
            case 205 -> 35;
            case 206 -> 99;
            case 207 -> 159;
            case 208 -> 220;
            case 209 -> 123;
            case 210 -> 6;
            case 211 -> 48;
            case 212 -> 184;
            case 213 -> 203;
            case 214 -> 124;
            case 215 -> 111;
            case 216 -> 45;
            case 217 -> 215;
            case 218 -> 221;
            case 219 -> 115;
            case 220 -> 12;
            case 221 -> 175;
            case 222 -> 191;
            case 223 -> 179;
            case 224 -> 135;
            case 225 -> 154;
            case 226 -> 141;
            case 227 -> 201;
            case 228 -> 202;
            case 229 -> 213;
            case 230 -> 155;
            case 231 -> 216;
            case 232 -> 121;
            case 233 -> 222;
            case 234 -> 196;
            case 235 -> 247;
            case 236 -> 143;
            case 237 -> 164;
            case 238 -> 86;
            case 239 -> 204;
            case 240 -> 22;
            case 241 -> 251;
            case 242 -> 114;
            case 243 -> 190;
            case 244 -> 9;
            case 245 -> 77;
            case 246 -> 46;
            case 247 -> 243;
            case 248 -> 8;
            case 249 -> 158;
            case 250 -> 148;
            case 251 -> 208;
            case 252 -> 224;
            case 253 -> 173;
            case 254 -> 239;
            default -> 26;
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
      int var3 = (var0 ^ (int)var1 ^ 5917) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }

   public static enum q {
      o(),
      I(),
      u(),
      E;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "F{y\u0006\u001c\u0004]zt\u0007";
         int var5 = "F{y\u0006\u001c\u0004]zt\u0007".length();
         char var2 = 5;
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
                        case 0 -> 20;
                        case 1 -> 62;
                        case 2 -> 56;
                        case 3 -> 66;
                        case 4 -> 69;
                        case 5 -> 74;
                        default -> 63;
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

                     var3 = "Apk\u0017\u0015\u001apFj}\u0006\u0006R\u007fq\u000e\u0000\u000e";
                     var5 = "Apk\u0017\u0015\u001apFj}\u0006\u0006R\u007fq\u000e\u0000\u000e".length();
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

   public static record z(long Y, byte[] v) {
      public long track() {
         return this.Y;
      }

      public byte[] data() {
         return this.v;
      }
   }
}
